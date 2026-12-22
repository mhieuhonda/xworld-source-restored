package pro.xworld.app.net.base;

import android.text.TextUtils;
import androidx.annotation.Keep;
import androidx.core.app.v;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u00020\u0003B\u001b\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\t2\u0006\u0010\n\u001a\u00020\u000bR\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lpro/xworld/app/net/base/OddResponse1;", "T1", "T2", "", "dataParse", "Lpro/xworld/app/net/base/OddResponseParser1;", "<init>", "(Lpro/xworld/app/net/base/OddResponseParser1;)V", "parse", "Lpro/xworld/app/net/base/OddResult1;", "response", "", "net_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OddResponse1<T1, T2> {

    @NotNull
    private final OddResponseParser1<T1, T2> dataParse;

    public OddResponse1(@NotNull OddResponseParser1<T1, T2> dataParse) {
        Intrinsics.checkNotNullParameter(dataParse, "dataParse");
        this.dataParse = dataParse;
    }

    @NotNull
    public final OddResult1<T1, T2> parse(@NotNull String response) throws Exception {
        String asString;
        OddData1<T1, T2> oddData1;
        Intrinsics.checkNotNullParameter(response, "response");
        int asInt = 0;
        try {
            JsonObject asJsonObject = JsonParser.parseString(response).getAsJsonObject();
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
            oddData1 = this.dataParse.parse(response);
        } catch (Exception e10) {
            e10.printStackTrace();
            asInt = -1000;
            oddData1 = null;
        }
        return new OddResult1<>(oddData1 != null ? oddData1.getData1() : null, oddData1 != null ? oddData1.getData2() : null, asInt, asString);
    }
}
