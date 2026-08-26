package app.documents.core.model.cloud

import kotlinx.serialization.Serializable

@Serializable
data class CloudAccount(
    val id: String,
    val login: String = "",
    val name: String = "",
    val avatarUrl: String = "",
    val socialProvider: String = "",
    val isAdmin: Boolean = false,
    val isVisitor: Boolean = false,
    val portalUrl: String = "",
    val portal: CloudPortal = CloudPortal()
) {

    var unsubToken: String = ""

    val isWebDav: Boolean
        get() = portal.provider is PortalProvider.Webdav

    val isStorage: Boolean
        get() = isWebDav

    val accountName: String
        get() = "$login@${portal.url}"

    val portalSdkVersion: String
        get() = portal
            .version
            .documentServerVersion
            .replace(".", "")

    fun isPersonal(): Boolean = portal.isPersonal
}

val CloudAccount?.isDocSpace: Boolean
    get() = this?.portal?.provider is PortalProvider.Cloud.DocSpace