package io.adjoe.core.net;

import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public abstract class w4 {
    public static final v4 a(byte[] data) {
        Intrinsics.checkNotNullParameter(data, "data");
        int length = data.length;
        int i10 = 0;
        while (i10 < length && (data[i10] & 255) <= 31) {
            i10++;
        }
        while (length > i10 && (data[length - 1] & 255) <= 31) {
            length--;
        }
        String str = new String(kotlin.collections.p.copyOfRange(data, i10, length), Charsets.UTF_8);
        int iIndexOf$default = kotlin.text.e0.indexOf$default((CharSequence) str, kotlinx.serialization.json.internal.b.BEGIN_OBJ, 0, false, 6, (Object) null);
        if (iIndexOf$default == -1) {
            throw new IllegalArgumentException("No JSON object found");
        }
        int iLastIndexOf$default = kotlin.text.e0.lastIndexOf$default((CharSequence) str, kotlinx.serialization.json.internal.b.END_OBJ, 0, false, 6, (Object) null);
        if (iLastIndexOf$default == -1 || iLastIndexOf$default < iIndexOf$default) {
            throw new IllegalArgumentException("Malformed JSON payload");
        }
        String json = str.substring(iIndexOf$default, iLastIndexOf$default + 1);
        Intrinsics.checkNotNullExpressionValue(json, "substring(...)");
        Intrinsics.checkNotNullParameter(json, "json");
        String strOptString = new JSONObject(json).optString("error", "Unknown error");
        Intrinsics.checkNotNull(strOptString);
        return new v4(strOptString);
    }
}
