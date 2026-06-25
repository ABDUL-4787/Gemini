package com.example.geminichat.assistant

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class CommandProcessorTest {

    private val commandProcessor = CommandProcessor()

    @Test
    fun testOpenYouTube() {
        val action1 = commandProcessor.process("open youtube")
        assertNotNull(action1)
        assertTrue(action1 is AssistantAction.OpenYouTube)

        val action2 = commandProcessor.process("OPEN YOUTUBE")
        assertNotNull(action2)
        assertTrue(action2 is AssistantAction.OpenYouTube)

        val action3 = commandProcessor.process("  Open YouTube  ")
        assertNotNull(action3)
        assertTrue(action3 is AssistantAction.OpenYouTube)
    }

    @Test
    fun testSearchYouTube() {
        val action1 = commandProcessor.process("search youtube for machine learning")
        assertNotNull(action1)
        assertTrue(action1 is AssistantAction.SearchYouTube)
        assertEquals("machine learning", (action1 as AssistantAction.SearchYouTube).query)

        val action2 = commandProcessor.process("open youtube and search for AI agents")
        assertNotNull(action2)
        assertTrue(action2 is AssistantAction.SearchYouTube)
        assertEquals("AI agents", (action2 as AssistantAction.SearchYouTube).query)

        val action3 = commandProcessor.process("SEARCH YOUTUBE FOR Kotlin programming")
        assertNotNull(action3)
        assertTrue(action3 is AssistantAction.SearchYouTube)
        assertEquals("Kotlin programming", (action3 as AssistantAction.SearchYouTube).query)

        val action4 = commandProcessor.process("Search for ai agents in youtube")
        assertNotNull(action4)
        assertTrue(action4 is AssistantAction.SearchYouTube)
        assertEquals("ai agents", (action4 as AssistantAction.SearchYouTube).query)

        val action5 = commandProcessor.process("search Kotlin on YouTube")
        assertNotNull(action5)
        assertTrue(action5 is AssistantAction.SearchYouTube)
        assertEquals("Kotlin", (action5 as AssistantAction.SearchYouTube).query)
    }

    @Test
    fun testSearchGoogle() {
        val action1 = commandProcessor.process("search google for tensorflow roadmap")
        assertNotNull(action1)
        assertTrue(action1 is AssistantAction.SearchGoogle)
        assertEquals("tensorflow roadmap", (action1 as AssistantAction.SearchGoogle).query)

        val action2 = commandProcessor.process("google latest AI news")
        assertNotNull(action2)
        assertTrue(action2 is AssistantAction.SearchGoogle)
        assertEquals("latest AI news", (action2 as AssistantAction.SearchGoogle).query)

        val action3 = commandProcessor.process("GOOGLE Android Studio features")
        assertNotNull(action3)
        assertTrue(action3 is AssistantAction.SearchGoogle)
        assertEquals("Android Studio features", (action3 as AssistantAction.SearchGoogle).query)

        val action4 = commandProcessor.process("Search for recipes on Google")
        assertNotNull(action4)
        assertTrue(action4 is AssistantAction.SearchGoogle)
        assertEquals("recipes", (action4 as AssistantAction.SearchGoogle).query)

        val action5 = commandProcessor.process("search weather in google")
        assertNotNull(action5)
        assertTrue(action5 is AssistantAction.SearchGoogle)
        assertEquals("weather", (action5 as AssistantAction.SearchGoogle).query)

        val action6 = commandProcessor.process("open google and search for AI News")
        assertNotNull(action6)
        assertTrue(action6 is AssistantAction.SearchGoogle)
        assertEquals("AI News", (action6 as AssistantAction.SearchGoogle).query)
    }

    @Test
    fun testOpenChrome() {
        val action1 = commandProcessor.process("open chrome")
        assertNotNull(action1)
        assertTrue(action1 is AssistantAction.OpenChrome)

        val action2 = commandProcessor.process("OPEN CHROME")
        assertNotNull(action2)
        assertTrue(action2 is AssistantAction.OpenChrome)
    }

    @Test
    fun testOpenSettings() {
        val action1 = commandProcessor.process("open settings")
        assertNotNull(action1)
        assertTrue(action1 is AssistantAction.OpenSettings)

        val action2 = commandProcessor.process("OPEN SETTINGS")
        assertNotNull(action2)
        assertTrue(action2 is AssistantAction.OpenSettings)
    }

    @Test
    fun testNonCommands() {
        assertNull(commandProcessor.process("what is the capital of France"))
        assertNull(commandProcessor.process("hello chatbot"))
        assertNull(commandProcessor.process("google"))
        assertNull(commandProcessor.process("search youtube for"))
        assertNull(commandProcessor.process(""))
        assertNull(commandProcessor.process("    "))
    }
}
