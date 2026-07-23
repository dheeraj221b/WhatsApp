package com.android.whatsapp.core.platform

@PublishedApi
internal var internalRegistry: Registry? = null

/**
 * Global function to retrieve a registered API instance.
 * @throws IllegalStateException if the platform hasn't been initialized via [AppContainer.init].
 */
inline fun <reified T> getApi(): T {
    return (internalRegistry ?: throw IllegalStateException("AppContainer must be initialized before use."))
        .getApi()
}

class Registry {

    @PublishedApi
    internal val apiProviders = HashMap<Class<*>, () -> Any>()

    @PublishedApi
    internal val apiInstances = HashMap<Class<*>, Any>()

    inline fun <reified T : Any> registerApi(noinline block: () -> T) {
        apiProviders[T::class.java] = block
    }

    inline fun <reified T : Any> getApi(): T {
        val clazz = T::class.java
        val cachedInstance = apiInstances[clazz]
        if (cachedInstance != null) {
            return cachedInstance as T
        }

        synchronized(apiInstances) {
            val instance = apiInstances[clazz]
            if (instance != null) {
                return instance as T
            }

            val provider = apiProviders[clazz]
                ?: throw IllegalStateException("No provider registered for ${clazz.name}")
            
            val newInstance = provider()
            apiInstances[clazz] = newInstance
            return newInstance as T
        }
    }
}
