package app.documents.core.model.cloud

import kotlinx.serialization.Serializable

@Serializable
sealed class PortalProvider: java.io.Serializable {

    @Serializable
    sealed class Cloud : PortalProvider() {

        @Serializable
        data object Workspace : Cloud() {
            private fun readResolve(): Any = Workspace
        }

        @Serializable
        data object DocSpace : Cloud() {
            private fun readResolve(): Any = DocSpace
        }

        @Serializable
        data object Personal : Cloud() {
            private fun readResolve(): Any = Personal
        }
    }

    @Serializable
    sealed class Storage : PortalProvider()

    @Serializable
    data class Webdav(val provider: WebdavProvider, val path: String = "") : PortalProvider()

    companion object {

        val default: PortalProvider = Cloud.Workspace
    }
}