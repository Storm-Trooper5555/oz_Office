package app.editors.manager.managers.utils

import app.documents.core.network.common.contracts.ApiContract
import app.documents.core.network.common.contracts.StorageContract
import app.editors.manager.R
import kotlinx.serialization.Serializable
import lib.toolkit.base.managers.utils.StringUtils.getEncodedString
import java.util.TreeMap

@Serializable
sealed class Storage(
    val providerKey: String?,
    val icon: Int,
    val iconLarge: Int,
    val title: Int,
    val filterValue: String
) {

    override fun hashCode(): Int {
        return providerKey?.hashCode() ?: super.hashCode()
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (javaClass != other?.javaClass) return false

        other as Storage

        return providerKey == other.providerKey
    }

    @Serializable
    data object OwnCloud : Storage(
        providerKey = ApiContract.Storage.OWNCLOUD,
        icon = R.drawable.ic_storage_owncloud,
        iconLarge = R.drawable.ic_storage_owncloud_logo,
        title = R.string.storage_select_own_cloud,
        filterValue = "OwnCloud"
    )

    @Serializable
    data object Nextcloud : Storage(
        providerKey = ApiContract.Storage.NEXTCLOUD,
        icon = R.drawable.ic_storage_nextcloud,
        iconLarge = R.drawable.ic_storage_nextcloud_logo,
        title = R.string.storage_select_next_cloud,
        filterValue = "NextCloud"
    )

    @Serializable
    data object KDrive : Storage(
        providerKey = ApiContract.Storage.KDRIVE,
        icon = R.drawable.ic_storage_kdrive,
        iconLarge = R.drawable.ic_storage_kdrive_logo,
        title = R.string.storage_select_kdrive,
        filterValue = "kDrive"
    )

    @Serializable
    data object WebDav : Storage(
        providerKey = ApiContract.Storage.WEBDAV,
        icon = R.drawable.ic_storage_webdav,
        iconLarge = R.drawable.ic_storage_webdav_text_logo,
        title = R.string.storage_select_web_dav,
        filterValue = "WebDav"
    )

    companion object {

        fun get(providerKey: String?): Storage? {
            return when (providerKey) {
                ApiContract.Storage.OWNCLOUD -> OwnCloud
                ApiContract.Storage.NEXTCLOUD -> Nextcloud
                ApiContract.Storage.KDRIVE -> KDrive
                ApiContract.Storage.WEBDAV -> WebDav
                else -> null
            }
        }
    }
}

object StorageUtils {

    fun getStorageUrl(providerKey: String?, clientId: String?, redirectUrl: String?, authUrl: String? = null): String? {
        if (clientId == null || redirectUrl == null) {
            return null
        }

        return when (providerKey) {
            ApiContract.Storage.OWNCLOUD -> getOwnCloudUrl(authUrl.orEmpty(), clientId, redirectUrl)
            else -> null
        }
    }

    fun getStorageTitle(providerKey: String?): Int? {
        return Storage.get(providerKey)?.title
    }

    fun getStorageIcon(providerKey: String?): Int {
        return Storage.get(providerKey)?.icon ?: R.drawable.ic_type_folder
    }

    fun getStorageIconLarge(providerKey: String?): Int? {
        return Storage.get(providerKey)?.iconLarge
    }

    fun getStorageFilterValue(providerKey: String?): String {
        return Storage.get(providerKey)?.filterValue.orEmpty()
    }

    /*
     * Get OwnCloud oCIS instance for request code
     * */
    private fun getOwnCloudUrl(authUrl: String, clientId: String, redirectUrl: String): String {
        val uriMap = TreeMap<String, String>()
        uriMap[StorageContract.ARG_CLIENT_ID] = clientId
        uriMap[StorageContract.ARG_REDIRECT_URI] = redirectUrl
        uriMap[StorageContract.ARG_RESPONSE_TYPE] = StorageContract.OwnCloud.VALUE_RESPONSE_TYPE
        uriMap[StorageContract.ARG_SCOPE] = StorageContract.OwnCloud.VALUE_SCOPE
        return getUrl(authUrl, uriMap)
    }

    fun getUrl(
        requestUrl: String,
        requestArgs: TreeMap<String, String>
    ): String {
        val stringBuilder = StringBuilder()
        stringBuilder.append(requestUrl)
        for ((key, value) in requestArgs) {
            stringBuilder.append(key)
                .append("=")
                .append(value)
                .append("&")
        }
        stringBuilder.deleteCharAt(stringBuilder.length - 1)
        return getEncodedString(stringBuilder.toString()).orEmpty()
    }
}
