package ru.ok.android.sdk;

import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public interface d {
    public static final String API_URL = "http://api.ok.ru/fb.do";
    public static final String APP_PLATFORM = "ANDROID";
    public static final String LOG_TAG = "ok_android_sdk";
    public static final String OAUTH_GET_TOKEN_URL = "https://ok.ru/oauth/authorize?client_id=%s&response_type=token&redirect_uri=%s&layout=m";
    public static final int OK_AUTH_REQUEST_CODE = 22890;
    public static final int OK_INVITING_REQUEST_CODE = 22892;
    public static final int OK_POSTING_REQUEST_CODE = 22891;
    public static final int OK_SUGGESTING_REQUEST_CODE = 22893;
    public static final String PARAM_ACCESS_TOKEN = "access_token";
    public static final String PARAM_ACTIVITY_RESULT = "activity_result";
    public static final String PARAM_ALLOW_DEBUG_OK_SSO = "allowDebugOkSso";
    public static final String PARAM_APP_ID = "appId";
    public static final String PARAM_APP_KEY = "application_key";
    public static final String PARAM_ATTACHMENT = "attachment";
    public static final String PARAM_AUTH_TYPE = "auth_type";
    public static final String PARAM_CLIENT_ID = "client_id";
    public static final String PARAM_CLIENT_SECRET = "client_secret";
    public static final String PARAM_CODE = "code";
    public static final String PARAM_ERROR = "error";
    public static final String PARAM_ERROR_MSG = "error_msg";
    public static final String PARAM_EXPIRES_IN = "expires_in";
    public static final String PARAM_LOGGED_IN_USER = "logged_in_user";
    public static final String PARAM_MESSAGE = "message";
    public static final String PARAM_METHOD = "method";
    public static final String PARAM_PLATFORM = "platform";
    public static final String PARAM_REDIRECT_URI = "redirect_uri";
    public static final String PARAM_REFRESH_TOKEN = "refresh_token";
    public static final String PARAM_RESULT = "result";
    public static final String PARAM_SCOPES = "scopes";
    public static final String PARAM_SDK_TOKEN = "sdkToken";
    public static final String PARAM_SESSION_SECRET_KEY = "session_secret_key";
    public static final String PARAM_SIGN = "sig";
    public static final String PARAM_TYPE = "type";
    public static final String PARAM_USER_TEXT_ENABLE = "utext";
    public static final String PARAM_WIDGET_ARGS = "widget_args";
    public static final String PREFERENCES_FILE = "oksdkprefs";
    public static final String REMOTE_API = "http://api.ok.ru/";
    public static final String REMOTE_PORTAL = "https://ok.ru/";
    public static final String REMOTE_WIDGETS = "https://connect.ok.ru/";
    public static final List<String> WIDGET_SIGNED_ARGS = Arrays.asList("st.attachment", "st.return", "st.redirect_uri", "st.state");
}
