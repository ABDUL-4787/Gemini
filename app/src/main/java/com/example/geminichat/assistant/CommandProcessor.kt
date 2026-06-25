package com.example.geminichat.assistant

sealed class AssistantAction {
    object OpenYouTube : AssistantAction()
    data class SearchYouTube(val query: String) : AssistantAction()
    data class SearchGoogle(val query: String) : AssistantAction()
    object OpenChrome : AssistantAction()
    object OpenSettings : AssistantAction()
}

class CommandProcessor {
    private val openYouTubeSearch1 = Regex("^open youtube and search for (.+)$", RegexOption.IGNORE_CASE)
    private val openYouTubeSearch2 = Regex("^search youtube for (.+)$", RegexOption.IGNORE_CASE)
    private val youtubeSearchSuffix1 = Regex("^search for (.+) (on|in) youtube$", RegexOption.IGNORE_CASE)
    private val youtubeSearchSuffix2 = Regex("^search (.+) (on|in) youtube$", RegexOption.IGNORE_CASE)
    private val searchGoogle = Regex("^search google for (.+)$", RegexOption.IGNORE_CASE)
    private val openGoogleSearch1 = Regex("^open google and search for (.+)$", RegexOption.IGNORE_CASE)
    private val googlePrefix = Regex("^google (.+)$", RegexOption.IGNORE_CASE)
    private val googleSearchSuffix1 = Regex("^search for (.+) (on|in) google$", RegexOption.IGNORE_CASE)
    private val googleSearchSuffix2 = Regex("^search (.+) (on|in) google$", RegexOption.IGNORE_CASE)

    fun process(input: String): AssistantAction? {
        val trimmed = input.trim()
        if (trimmed.isEmpty()) return null

        openYouTubeSearch1.matchEntire(trimmed)?.let {
            val query = it.groupValues[1].trim()
            if (query.isNotEmpty()) return AssistantAction.SearchYouTube(query)
        }

        openYouTubeSearch2.matchEntire(trimmed)?.let {
            val query = it.groupValues[1].trim()
            if (query.isNotEmpty()) return AssistantAction.SearchYouTube(query)
        }

        youtubeSearchSuffix1.matchEntire(trimmed)?.let {
            val query = it.groupValues[1].trim()
            if (query.isNotEmpty()) return AssistantAction.SearchYouTube(query)
        }

        youtubeSearchSuffix2.matchEntire(trimmed)?.let {
            val query = it.groupValues[1].trim()
            if (query.isNotEmpty()) return AssistantAction.SearchYouTube(query)
        }

        searchGoogle.matchEntire(trimmed)?.let {
            val query = it.groupValues[1].trim()
            if (query.isNotEmpty()) return AssistantAction.SearchGoogle(query)
        }

        openGoogleSearch1.matchEntire(trimmed)?.let {
            val query = it.groupValues[1].trim()
            if (query.isNotEmpty()) return AssistantAction.SearchGoogle(query)
        }

        googlePrefix.matchEntire(trimmed)?.let {
            val query = it.groupValues[1].trim()
            if (query.isNotEmpty()) return AssistantAction.SearchGoogle(query)
        }

        googleSearchSuffix1.matchEntire(trimmed)?.let {
            val query = it.groupValues[1].trim()
            if (query.isNotEmpty()) return AssistantAction.SearchGoogle(query)
        }

        googleSearchSuffix2.matchEntire(trimmed)?.let {
            val query = it.groupValues[1].trim()
            if (query.isNotEmpty()) return AssistantAction.SearchGoogle(query)
        }

        return when {
            trimmed.equals("open youtube", ignoreCase = true) -> AssistantAction.OpenYouTube
            trimmed.equals("open chrome", ignoreCase = true) -> AssistantAction.OpenChrome
            trimmed.equals("open settings", ignoreCase = true) -> AssistantAction.OpenSettings
            else -> null
        }
    }
}
