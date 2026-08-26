package app.documents.core.network.common.contracts

object StorageContract {

    const val ARG_AUTH_URL = "auth_url"
    const val ARG_CLIENT_ID = "client_id"
    const val ARG_CLIENT_SECRET = "client_secret"
    const val ARG_REDIRECT_URI = "redirect_uri"
    const val ARG_STATE = "state"
    const val ARG_RESPONSE_TYPE = "response_type"
    const val ARG_REFRESH_TOKEN = "refresh_token"
    const val ARG_TOKEN_ACCESS = "token_access_type"
    const val ARG_ACCESS_TYPE = "access_type"
    const val ARG_GRANT_TYPE = "grant_type"
    const val ARG_APPROVAL_PROMPT = "approval_prompt"
    const val ARG_SCOPE = "scope"
    const val ARG_CODE = "code"

    object WevDav {
        const val URL_YANDEX = "https://webdav.yandex.ru"
        const val URL_KDRIVE = "https://connect.drive.infomaniak.com"
    }

    object OwnCloud {
        const val VALUE_RESPONSE_TYPE = "code id_token"
        const val VALUE_SCOPE = "openid profile email offline_access"
    }
}
