package io.adjoe.johttp;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
public final class x extends Lambda implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Url f27219a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(Url url) {
        super(1);
        this.f27219a = url;
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x003b  */
    @Override // kotlin.jvm.functions.Function1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invoke(java.lang.Object r4) throws java.io.UnsupportedEncodingException {
        /*
            r3 = this;
            java.util.Map$Entry r4 = (java.util.Map.Entry) r4
            java.lang.String r0 = "<name for destructuring parameter 0>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.lang.Object r0 = r4.getKey()
            java.lang.String r0 = (java.lang.String) r0
            java.lang.Object r4 = r4.getValue()
            java.lang.String r4 = (java.lang.String) r4
            io.adjoe.johttp.Url r1 = r3.f27219a
            java.nio.charset.Charset r1 = r1.getCharset()
            java.lang.String r1 = r1.name()
            java.lang.String r0 = java.net.URLEncoder.encode(r0, r1)
            java.lang.String r1 = "encode(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            if (r4 == 0) goto L3b
            io.adjoe.johttp.Url r2 = r3.f27219a
            java.nio.charset.Charset r2 = r2.getCharset()
            java.lang.String r2 = r2.name()
            java.lang.String r4 = java.net.URLEncoder.encode(r4, r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r1)
            if (r4 != 0) goto L3d
        L3b:
            java.lang.String r4 = ""
        L3d:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r0)
            r0 = 61
            r1.append(r0)
            r1.append(r4)
            java.lang.String r4 = r1.toString()
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: io.adjoe.johttp.x.invoke(java.lang.Object):java.lang.Object");
    }
}
