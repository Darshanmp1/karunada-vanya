package com.darshanmp.karunadavanya.data.model

data class GeminiRequest(
    val contents: List<Content>,
    val generationConfig: GenerationConfig = GenerationConfig()
)

data class Content(
    val role: String = "user",
    val parts: List<Part>
)

data class Part(val text: String)

data class GenerationConfig(
    val maxOutputTokens: Int = 300,
    val temperature: Float = 0.7f
)

data class GeminiResponse(
    val candidates: List<Candidate>?
)

data class Candidate(
    val content: Content?
)

fun GeminiResponse.extractText(): String {
    return candidates
        ?.firstOrNull()
        ?.content
        ?.parts
        ?.firstOrNull()
        ?.text
        ?: "No response from Vanya. Please try again."
}
