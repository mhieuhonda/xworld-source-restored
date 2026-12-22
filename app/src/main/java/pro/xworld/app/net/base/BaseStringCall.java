package pro.xworld.app.net.base;

import android.text.TextUtils;
import androidx.core.app.v;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

/* JADX INFO: loaded from: classes7.dex */
public class BaseStringCall<T> {
    private final RequestCallback<T> callback;
    private final ResultParse<T> parse;

    public BaseStringCall(ResultParse<T> resultParse, RequestCallback<T> requestCallback) {
        this.parse = resultParse;
        this.callback = requestCallback;
    }

    public void onError(HttpResult<String> httpResult, Throwable th2) {
        RequestCallback<T> requestCallback = this.callback;
        if (requestCallback != null) {
            int i10 = httpResult != null ? httpResult.code : -1;
            String str = httpResult != null ? httpResult.data : null;
            if (i10 >= 400 && i10 < 500) {
                requestCallback.onFailed(ErrorCode.CLIENT_ERROR, "", str);
                return;
            }
            if (i10 >= 500 && i10 < 600) {
                requestCallback.onFailed(ErrorCode.SERVER_ERROR, "", str);
            } else if (th2 == null || th2.getMessage() == null || !th2.getMessage().toLowerCase().contains("timeout")) {
                this.callback.onFailed(ErrorCode.REQUEST_ERROR, th2 != null ? th2.getMessage() : "", str);
            } else {
                this.callback.onFailed(ErrorCode.CONNECT_TIMEOUT, "", str);
            }
        }
    }

    public void onResponse(String str) {
        try {
            JsonElement jsonElement = new JsonParser().parse(str);
            JsonObject asJsonObject = jsonElement.getAsJsonObject();
            int asInt = asJsonObject.has(ru.ok.android.sdk.d.PARAM_CODE) ? asJsonObject.get(ru.ok.android.sdk.d.PARAM_CODE).getAsInt() : asJsonObject.has("ret") ? asJsonObject.get("ret").getAsInt() : -1000;
            if (asInt == 200) {
                if (this.callback != null) {
                    this.callback.onSuccessed(this.parse.parse(jsonElement));
                    return;
                }
                return;
            }
            try {
                asString = asJsonObject.has("user_msg") ? asJsonObject.get("user_msg").getAsString() : null;
                if (TextUtils.isEmpty(asString) && asJsonObject.has("message")) {
                    asString = asJsonObject.get("message").getAsString();
                }
                if (TextUtils.isEmpty(asString) && asJsonObject.has(v.CATEGORY_MESSAGE)) {
                    asString = asJsonObject.get(v.CATEGORY_MESSAGE).getAsString();
                }
                if (TextUtils.isEmpty(asString) && asJsonObject.has("error")) {
                    asString = asJsonObject.get("error").getAsString();
                }
            } catch (Exception unused) {
            }
            RequestCallback<T> requestCallback = this.callback;
            if (requestCallback != null) {
                requestCallback.onFailed(asInt, asString, str);
            }
        } catch (Exception unused2) {
            RequestCallback<T> requestCallback2 = this.callback;
            if (requestCallback2 != null) {
                requestCallback2.onFailed(-1000, "Gửi yêu cầu thất bại", str);
            }
        }
    }

    public void onResponse1(String str) {
        try {
            JsonElement jsonElement = new JsonParser().parse(str);
            JsonObject asJsonObject = jsonElement.getAsJsonObject();
            int asInt = asJsonObject.has(ru.ok.android.sdk.d.PARAM_CODE) ? asJsonObject.get(ru.ok.android.sdk.d.PARAM_CODE).getAsInt() : asJsonObject.has("ret") ? asJsonObject.get("ret").getAsInt() : -1000;
            if (asInt == 0) {
                if (this.callback != null) {
                    this.callback.onSuccessed(this.parse.parse(jsonElement));
                    return;
                }
                return;
            }
            try {
                asString = asJsonObject.has("user_msg") ? asJsonObject.get("user_msg").getAsString() : null;
                if (TextUtils.isEmpty(asString) && asJsonObject.has("message")) {
                    asString = asJsonObject.get("message").getAsString();
                }
                if (TextUtils.isEmpty(asString) && asJsonObject.has(v.CATEGORY_MESSAGE)) {
                    asString = asJsonObject.get(v.CATEGORY_MESSAGE).getAsString();
                }
                if (TextUtils.isEmpty(asString) && asJsonObject.has("error")) {
                    asString = asJsonObject.get("error").getAsString();
                }
            } catch (Exception unused) {
            }
            RequestCallback<T> requestCallback = this.callback;
            if (requestCallback != null) {
                requestCallback.onFailed(asInt, asString, str);
            }
        } catch (Exception unused2) {
            RequestCallback<T> requestCallback2 = this.callback;
            if (requestCallback2 != null) {
                requestCallback2.onFailed(-1000, "Gửi yêu cầu thất bại", str);
            }
        }
    }

    public T parseResponse(String str) throws Exception {
        try {
            JsonElement jsonElement = new JsonParser().parse(str);
            JsonObject asJsonObject = jsonElement.getAsJsonObject();
            int asInt = asJsonObject.has(ru.ok.android.sdk.d.PARAM_CODE) ? asJsonObject.get(ru.ok.android.sdk.d.PARAM_CODE).getAsInt() : asJsonObject.has("ret") ? asJsonObject.get("ret").getAsInt() : -1000;
            if (asInt == 0) {
                return this.parse.parse(jsonElement);
            }
            try {
                asString = asJsonObject.has("user_msg") ? asJsonObject.get("user_msg").getAsString() : null;
                if (TextUtils.isEmpty(asString) && asJsonObject.has("message")) {
                    asString = asJsonObject.get("message").getAsString();
                }
                if (TextUtils.isEmpty(asString) && asJsonObject.has(v.CATEGORY_MESSAGE)) {
                    asString = asJsonObject.get(v.CATEGORY_MESSAGE).getAsString();
                }
                if (TextUtils.isEmpty(asString) && asJsonObject.has("error")) {
                    asString = asJsonObject.get("error").getAsString();
                }
            } catch (Exception unused) {
            }
            throw new RequestException(asInt, asString);
        } catch (Exception unused2) {
            throw new RequestException(-1000, "Gửi yêu cầu thất bại");
        }
    }
}
