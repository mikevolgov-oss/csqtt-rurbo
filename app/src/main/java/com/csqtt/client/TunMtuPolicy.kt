package com.csqtt.client

/**
 * Selects the Android TUN MTU for a profile explicitly tagged as RoVS.
 *
 * The current CSQTT TUNCONF format does not carry a core transport identifier.
 * Until that metadata is available, a profile name containing "RoVS" is the
 * explicit opt-in marker. Other profiles use LaLune's regular TUN MTU.
 */
internal object TunMtuPolicy {
    const val DEFAULT_MTU = 1300
    const val ROVS_MTU = 1040

    fun resolve(profileName: String, defaultMtu: Int = DEFAULT_MTU): Int =
        if (profileName.contains("rovs", ignoreCase = true)) ROVS_MTU else defaultMtu
}
