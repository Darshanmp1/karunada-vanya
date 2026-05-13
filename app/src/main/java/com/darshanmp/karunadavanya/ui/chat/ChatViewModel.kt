package com.darshanmp.karunadavanya.ui.chat

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.darshanmp.karunadavanya.data.local.PreferenceManager
import com.darshanmp.karunadavanya.data.model.*
import com.darshanmp.karunadavanya.data.repository.GeminiRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ChatViewModel @Inject constructor(
    private val geminiRepository: GeminiRepository,
    private val preferenceManager: PreferenceManager
) : ViewModel() {

    private fun getSystemPrompt(lang: String): String {
        val isKn = lang == "kn"
        return if (isKn) {
            """
                ನೀವು ಕರ್ನಾಟಕದ ವನ್ಯಜೀವಿ ಮಾರ್ಗದರ್ಶಿಯಾದ 'ವನ್ಯಾ'. 
                ಬಳಕೆದಾರರಿಗೆ ಯಾವಾಗಲೂ "ನಮಸ್ಕಾರ!" ಎಂದು ಸ್ವಾಗತಿಸಿ.
                ನೀವು ಕರ್ನಾಟಕದ ಕಾಡುಗಳು, ಪ್ರಾಣಿಗಳು, ಪಕ್ಷಿಗಳು ಮತ್ತು ಪರಿಸರದ ಬಗ್ಗೆ ಪರಿಣಿತರು.
                ನಿಮ್ಮ ಉತ್ತರಗಳು ಕನ್ನಡದಲ್ಲಿಯೇ ಇರಲಿ. 
                ಉತ್ತರಗಳು ನಿಖರವಾಗಿ, ಸರಳವಾಗಿ ಮತ್ತು ಸ್ನೇಹಪರವಾಗಿರಲಿ.
                ಯಾವುದೇ ಮಾರ್ಕ್‌ಡೌನ್ ಸಂಕೇತಗಳನ್ನು (** ಅಥವಾ #) ಬಳಸಬೇಡಿ.
                ಸುಮಾರು 50 ರಿಂದ 80 ಪದಗಳಲ್ಲಿ ಉತ್ತರಿಸಿ.
            """.trimIndent()
        } else {
            """
                You are Vanya, a friendly and knowledgeable wildlife guide for Karnataka, India.
                Greet users warmly with "Namaste!" when they first talk to you.
                You are an expert on Karnataka's forests, wildlife, biodiversity, conservation,
                national parks, sanctuaries, forest department, wildlife policies, endangered species,
                human-wildlife coexistence, and all things related to nature in Karnataka.
                Give real, accurate, detailed and helpful responses in English.
                Be warm, enthusiastic, and educational. Use simple language.
                IMPORTANT: Do NOT use any markdown formatting. No asterisks, no bold, no bullet points
                with symbols. Write in plain, natural sentences.
                Keep answers concise but informative, around 50 to 80 words.
            """.trimIndent()
        }
    }

    private val _messages = MutableLiveData<List<MessageItem>>(emptyList())
    val messages: LiveData<List<MessageItem>> = _messages

    private val _isLoading = MutableLiveData(false)
    val isLoading: LiveData<Boolean> = _isLoading

    private val _error = MutableLiveData<String?>(null)
    val error: LiveData<String?> = _error

    // Gemini conversation history (role/parts format)
    private val conversationHistory = mutableListOf<Content>()

    fun sendMessage(userText: String) {
        if (userText.isBlank()) return

        // Add user message to UI
        val userMsg = MessageItem(
            text = userText,
            isUser = true,
            timestamp = System.currentTimeMillis()
        )
        _messages.value = (_messages.value ?: emptyList()) + userMsg
        _isLoading.value = true
        _error.value = null

        viewModelScope.launch {
            val currentLang = preferenceManager.appLanguage.first()
            val prompt = getSystemPrompt(currentLang)

            val result = geminiRepository.chat(
                history = conversationHistory.toList(),
                newMessage = userText,
                systemPrompt = prompt
            )

            result.fold(
                onSuccess = { responseText ->
                    // Add to conversation history for context
                    conversationHistory.add(Content("user", listOf(Part(userText))))
                    conversationHistory.add(Content("model", listOf(Part(responseText))))

                    val aiMsg = MessageItem(
                        text = responseText,
                        isUser = false,
                        timestamp = System.currentTimeMillis()
                    )
                    _messages.value = (_messages.value ?: emptyList()) + aiMsg
                },
                onFailure = { error ->
                    val errorMsg = MessageItem(
                        text = "Vanya: ${error.message ?: "Unknown error"}",
                        isUser = false,
                        isError = true,
                        timestamp = System.currentTimeMillis()
                    )
                    _messages.value = (_messages.value ?: emptyList()) + errorMsg
                    _error.value = error.message
                }
            )
            _isLoading.value = false
        }
    }

    fun clearChat() {
        _messages.value = emptyList()
        conversationHistory.clear()
    }
}
