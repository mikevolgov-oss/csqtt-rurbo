package com.csqtt.client

import org.junit.Assert.assertEquals
import org.junit.Test

class TunMtuPolicyTest {
    @Test
    fun rovsProfileUsesReducedMtu() {
        assertEquals(1040, TunMtuPolicy.resolve("RoVS · VK Workspace"))
    }

    @Test
    fun rovsMatchIsCaseInsensitive() {
        assertEquals(1040, TunMtuPolicy.resolve("my rovs profile"))
    }

    @Test
    fun otherProfilesUseLaLuneDefaultMtu() {
        assertEquals(1300, TunMtuPolicy.resolve("VK Workspace"))
    }

    @Test
    fun customDefaultIsPreservedForOtherProfiles() {
        assertEquals(1380, TunMtuPolicy.resolve("ordinary profile", 1380))
    }
}
