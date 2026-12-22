package io.adjoe.johttp;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lio/adjoe/johttp/BaseUrl;", "", "", "raw", "<init>", "(Ljava/lang/String;)V", "Lio/adjoe/johttp/Url;", "url", "resolve", "(Lio/adjoe/johttp/Url;)Ljava/lang/String;", bf.a.PATH_ATTR, "(Ljava/lang/String;)Ljava/lang/String;", "toString", "()Ljava/lang/String;", "johttp_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class BaseUrl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f27141a;

    public BaseUrl(String raw) {
        Intrinsics.checkNotNullParameter(raw, "raw");
        this.f27141a = kotlin.text.e0.trimEnd(kotlin.text.e0.trim(raw).toString(), '/');
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String resolve(io.adjoe.johttp.Url r6) {
        /*
            r5 = this;
            java.lang.String r0 = "url"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r0 = r6.getBase()
            if (r0 == 0) goto L22
            java.lang.String r1 = "http://"
            r2 = 0
            r3 = 2
            r4 = 0
            boolean r1 = kotlin.text.z.startsWith$default(r0, r1, r2, r3, r4)
            if (r1 != 0) goto L20
            java.lang.String r1 = "https://"
            boolean r1 = kotlin.text.z.startsWith$default(r0, r1, r2, r3, r4)
            if (r1 == 0) goto L1f
            goto L20
        L1f:
            r0 = r4
        L20:
            if (r0 != 0) goto L24
        L22:
            java.lang.String r0 = r5.f27141a
        L24:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r0 = r6.encodedBaseAndPath$johttp_productionRelease(r0)
            r1.append(r0)
            java.lang.String r6 = r6.encodedQuery$johttp_productionRelease()
            r1.append(r6)
            java.lang.String r6 = r1.toString()
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: io.adjoe.johttp.BaseUrl.resolve(io.adjoe.johttp.Url):java.lang.String");
    }

    /* JADX INFO: renamed from: toString, reason: from getter */
    public String getF27141a() {
        return this.f27141a;
    }

    public final String resolve(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        if (!kotlin.text.z.startsWith$default(path, "/", false, 2, null)) {
            path = "/" + path;
        }
        return this.f27141a + path;
    }
}
