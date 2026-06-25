package com.example.geminichat.assistant

import android.content.Context
import android.content.Intent
import android.net.Uri
import android.provider.Settings
import android.widget.Toast
import android.util.Log
import java.net.URLEncoder

class ActionExecutor(private val context: Context) {

    fun execute(action: AssistantAction): Boolean {
        return try {
            val intent = when (action) {
                is AssistantAction.OpenYouTube -> {
                    showToast("Opening YouTube...")
                    getLaunchIntent("com.google.android.youtube") ?: Intent(
                        Intent.ACTION_VIEW,
                        Uri.parse("https://www.youtube.com")
                    )
                }
                is AssistantAction.SearchYouTube -> {
                    showToast("Searching YouTube for \"${action.query}\"...")
                    Log.d("ASSISTANT", "YouTube Query: ${action.query}")
                    
                    val encodedQuery = Uri.encode(action.query)
                    val searchIntent = Intent(
                        Intent.ACTION_VIEW,
                        Uri.parse("https://www.youtube.com/results?search_query=$encodedQuery")
                    ).apply {
                        setPackage("com.google.android.youtube")
                    }
                    
                    if (canResolve(searchIntent)) {
                        searchIntent
                    } else {
                        // Fallback to web browser search
                        Intent(
                            Intent.ACTION_VIEW,
                            Uri.parse("https://www.youtube.com/results?search_query=$encodedQuery")
                        )
                    }
                }
                is AssistantAction.SearchGoogle -> {
                    showToast("Searching Google for \"${action.query}\"...")
                    Log.d("ASSISTANT", "Google Query: ${action.query}")
                    // Requirement: For Google search, always open the search results page in the browser.
                    val encodedQuery = URLEncoder.encode(action.query, "UTF-8")
                    Intent(
                        Intent.ACTION_VIEW,
                        Uri.parse("https://www.google.com/search?q=$encodedQuery")
                    )
                }
                is AssistantAction.OpenChrome -> {
                    showToast("Opening Chrome...")
                    getLaunchIntent("com.android.chrome") ?: run {
                        // Fallback: use default browser if Chrome is not installed
                        Intent(Intent.ACTION_VIEW, Uri.parse("https://www.google.com"))
                    }
                }
                is AssistantAction.OpenSettings -> {
                    showToast("Opening Settings...")
                    Intent(Settings.ACTION_SETTINGS)
                }
            }

            intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            context.startActivity(intent)
            true
        } catch (e: Exception) {
            showToast("Failed to execute action: ${e.localizedMessage}")
            false
        }
    }

    private fun getLaunchIntent(packageName: String): Intent? {
        return context.packageManager.getLaunchIntentForPackage(packageName)
    }

    private fun canResolve(intent: Intent): Boolean {
        return intent.resolveActivity(context.packageManager) != null
    }

    private fun showToast(message: String) {
        Toast.makeText(context, message, Toast.LENGTH_SHORT).show()
    }
}
