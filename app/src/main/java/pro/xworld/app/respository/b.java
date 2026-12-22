package pro.xworld.app.respository;

import android.text.TextUtils;
import androidx.core.app.v;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import pro.xworld.app.net.base.HttpResult;
import pro.xworld.app.net.base.JsonResponseParser;
import pro.xworld.app.net.base.ResponseParser;

/* JADX INFO: loaded from: classes7.dex */
public final class b extends ResponseParser {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final JsonResponseParser f38403a;

    public b(@NotNull JsonResponseParser<Object> dataParse) {
        Intrinsics.checkNotNullParameter(dataParse, "dataParse");
        this.f38403a = dataParse;
    }

    @NotNull
    public final JsonResponseParser<Object> getDataParse() {
        return this.f38403a;
    }

    @Override // pro.xworld.app.net.base.ResponseParser
    @NotNull
    public HttpResult<Object> parse(@NotNull String response) throws Exception {
        String asString;
        Object obj;
        Intrinsics.checkNotNullParameter(response, "response");
        int asInt = 0;
        try {
            JsonObject asJsonObject = new JsonParser().parse(response).getAsJsonObject();
            if (asJsonObject.has(ru.ok.android.sdk.d.PARAM_CODE)) {
                asInt = asJsonObject.get(ru.ok.android.sdk.d.PARAM_CODE).getAsInt();
            } else if (asJsonObject.has("ret")) {
                asInt = asJsonObject.get("ret").getAsInt();
            }
            asString = asJsonObject.has("user_msg") ? asJsonObject.get("user_msg").getAsString() : null;
            try {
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
        } catch (Exception unused2) {
            asString = null;
        }
        try {
            obj = this.f38403a.parse(response);
        } catch (Exception e10) {
            e10.printStackTrace();
            asInt = -1000;
            obj = null;
        }
        return new HttpResult<>(obj, asInt, asString, null);
    }
}
