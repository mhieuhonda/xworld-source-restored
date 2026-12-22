package io.adjoe.core.net;

import android.util.Pair;
import java.util.List;
import java.util.ListIterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public final class re implements m6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f26542a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f26543b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f26544c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ze f26545d;

    public re(Throwable throwable) {
        List listEmptyList;
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        String fqClassName = throwable.getClass().getName();
        Intrinsics.checkNotNull(fqClassName);
        Intrinsics.checkNotNullParameter(fqClassName, "fqClassName");
        List<String> listSplit = new Regex("\\.").split(fqClassName, 0);
        if (listSplit.isEmpty()) {
            listEmptyList = kotlin.collections.f0.emptyList();
        } else {
            ListIterator<String> listIterator = listSplit.listIterator(listSplit.size());
            while (listIterator.hasPrevious()) {
                if (listIterator.previous().length() != 0) {
                    listEmptyList = kotlin.collections.p0.take(listSplit, listIterator.nextIndex() + 1);
                    break;
                }
            }
            listEmptyList = kotlin.collections.f0.emptyList();
        }
        String[] strArr = (String[]) listEmptyList.toArray(new String[0]);
        String str = strArr[strArr.length - 1];
        StringBuilder sb2 = new StringBuilder();
        int length = strArr.length - 1;
        for (int i10 = 0; i10 < length; i10++) {
            if (i10 > 0) {
                sb2.append(he.e.EXTENSION_SEPARATOR);
            }
            sb2.append(strArr[i10]);
        }
        Pair pair = new Pair(sb2.toString(), str);
        Object first = pair.first;
        Intrinsics.checkNotNullExpressionValue(first, "first");
        this.f26544c = (String) first;
        Object second = pair.second;
        Intrinsics.checkNotNullExpressionValue(second, "second");
        this.f26542a = (String) second;
        this.f26543b = throwable.getMessage();
        this.f26545d = new ze(throwable);
    }

    @Override // io.adjoe.core.net.m6
    public final JSONObject a() throws JSONException {
        JSONObject jSONObjectPut = new JSONObject().put("type", this.f26542a).put("value", this.f26543b).put("stacktrace", this.f26545d.a());
        String str = this.f26544c;
        if (str != null && str.length() != 0) {
            jSONObjectPut.put("module", this.f26544c);
        }
        Intrinsics.checkNotNull(jSONObjectPut);
        return jSONObjectPut;
    }
}
