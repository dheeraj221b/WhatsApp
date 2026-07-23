package com.android.whatsapp.core.platform

/**
 * Global container for the application.
 * Responsible for initializing the platform and all feature modules.
 */
object AppContainer {

    /**
     * Initializes the platform and all feature modules.
     * This method is thread-safe and can be called multiple times, but will only initialize once.
     * 
     * @param modules A list of [PlatformModule]s to be registered.
     */
    fun init(modules: List<PlatformModule>) {
        if (internalRegistry != null) return

        synchronized(this) {
            if (internalRegistry != null) return

            val newRegistry = Registry()
            modules.forEach { module ->
                module.onCreate(newRegistry)
            }
            internalRegistry = newRegistry
        }
    }
}
