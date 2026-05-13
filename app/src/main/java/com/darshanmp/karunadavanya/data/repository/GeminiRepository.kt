package com.darshanmp.karunadavanya.data.repository

import com.darshanmp.karunadavanya.BuildConfig
import com.darshanmp.karunadavanya.data.model.*
import com.darshanmp.karunadavanya.data.remote.GeminiApiService
import kotlinx.coroutines.delay
import timber.log.Timber
import java.io.IOException
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class GeminiRepository @Inject constructor(
    private val apiService: GeminiApiService
) {
    private fun stripMarkdown(text: String): String {
        return text
            .replace(Regex("\\*\\*(.+?)\\*\\*"), "$1")
            .replace(Regex("\\*(.+?)\\*"), "$1")
            .replace(Regex("^#{1,6}\\s+", RegexOption.MULTILINE), "")
            .replace(Regex("^[\\-\\*]\\s+", RegexOption.MULTILINE), "- ")
            .trim()
    }

    private fun mapHttpError(code: Int): String = when (code) {
        400 -> "Bad Request: AI format mismatch"
        401 -> "Auth Error: Invalid API Key"
        403 -> "Forbidden: API Key not allowed"
        404 -> "Model Error: AI model not found"
        429 -> "Rate Limit: Too many requests. Wait a moment."
        500 -> "Server Error: Gemini is having trouble"
        503 -> "Service Unavailable: Gemini is down"
        else -> "AI error (Code: $code). Please try again later."
    }

    suspend fun generateContent(prompt: String): Result<String> {
        Timber.d("Gemini: Requesting with key prefix: ${BuildConfig.GEMINI_API_KEY.take(8)}...")
        val request = GeminiRequest(contents = listOf(Content(role = "user", parts = listOf(Part(text = prompt)))))
        return executeWithRetry { apiService.generateContent(BuildConfig.GEMINI_API_KEY, request) }
    }

    suspend fun chat(
        history: List<Content>,
        newMessage: String,
        systemPrompt: String
    ): Result<String> {
        val allContents = mutableListOf<Content>()
        allContents.add(Content(role = "user", parts = listOf(Part(text = systemPrompt))))
        allContents.add(Content(role = "model", parts = listOf(Part(text = "Understood! I am Vanya, your Karnataka wildlife guide. Ask me anything!"))))
        allContents.addAll(history)
        allContents.add(Content(role = "user", parts = listOf(Part(text = newMessage))))

        val request = GeminiRequest(contents = allContents)
        return executeWithRetry { apiService.generateContent(BuildConfig.GEMINI_API_KEY, request) }
    }

    private suspend fun executeWithRetry(
        maxRetries: Int = 3,
        initialDelay: Long = 2000,
        call: suspend () -> retrofit2.Response<GeminiResponse>
    ): Result<String> {
        var currentDelay = initialDelay
        repeat(maxRetries) { attempt ->
            try {
                val response = call()
                if (response.isSuccessful) {
                    val rawText = response.body()?.extractText() ?: "Empty response."
                    return Result.success(stripMarkdown(rawText))
                } else {
                    val code = response.code()
                    val errorBody = response.errorBody()?.string()
                    Timber.e("Gemini Error: HTTP $code | Body: $errorBody")

                    if (code == 429 && attempt < maxRetries - 1) {
                        Timber.w("Rate limit hit. Retrying in $currentDelay ms (Attempt ${attempt + 1})")
                        delay(currentDelay)
                        currentDelay *= 2
                    } else {
                        return Result.failure(Exception(mapHttpError(code)))
                    }
                }
            } catch (e: IOException) {
                return Result.failure(Exception("No internet connection"))
            } catch (e: Exception) {
                return Result.failure(e)
            }
        }
        return Result.failure(Exception("Maximum retries reached. Please wait a minute."))
    }
}
