package com.csqtt.client

/**
 * Selects the Android TUN MTU for a profile explicitly tagged as RoVS.
 *
 * CSQTT's current TUNCONF wire format does not carry a transport identifier,
 * so profile naming is the only explicit marker available without changing
 * the server/client wire protocol. Profiles not tagged RoVS keep the default.
 */
internal object TunMtuPolicy {
    const val DEFAULT_MTU = 1500
    const val ROVS_MTU = 1040

    fun resolve(profileName: String, defaultMtu: Int = DEFAULT_MTU): Int =
        if (profileName.contains("rovs", ignoreCase = true)) ROVS_MTU else defaultMtu
}
