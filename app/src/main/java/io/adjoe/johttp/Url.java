package io.adjoe.johttp;

import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.c1;
import kotlin.collections.p0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010$\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u001e2\u00020\u0001:\u0002\u001f\u001eJ\u0017\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\t\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\bR\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\bR\u0017\u0010\u0011\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\f\u001a\u0004\b\u0010\u0010\bR%\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00128\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u001d\u001a\u00020\u00188\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c¨\u0006 "}, d2 = {"Lio/adjoe/johttp/Url;", "", "", "effectiveBase", "encodedBaseAndPath$johttp_productionRelease", "(Ljava/lang/String;)Ljava/lang/String;", "encodedBaseAndPath", "encodedQuery$johttp_productionRelease", "()Ljava/lang/String;", "encodedQuery", "toString", "a", "Ljava/lang/String;", "getBase", "base", "b", "getPath", bf.a.PATH_ATTR, "", "c", "Ljava/util/Map;", "getQueryParams", "()Ljava/util/Map;", "queryParams", "Ljava/nio/charset/Charset;", "d", "Ljava/nio/charset/Charset;", "getCharset", "()Ljava/nio/charset/Charset;", "charset", "Companion", "Builder", "johttp_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class Url {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public final String base;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    public final String path;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    public final Map queryParams;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    public final Charset charset;

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00020\u00002\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\t\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\u0007J\u001f\u0010\u000e\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u00042\b\u0010\r\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u000e\u0010\u000fJ#\u0010\u0012\u001a\u00020\u00002\u0014\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0016\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lio/adjoe/johttp/Url$Builder;", "", "<init>", "()V", "", "base", "withBase", "(Ljava/lang/String;)Lio/adjoe/johttp/Url$Builder;", bf.a.PATH_ATTR, "withPath", "extra", "appendPath", "name", "value", "withQuery", "(Ljava/lang/String;Ljava/lang/String;)Lio/adjoe/johttp/Url$Builder;", "", "params", "withQueries", "(Ljava/util/Map;)Lio/adjoe/johttp/Url$Builder;", "Ljava/nio/charset/Charset;", "cs", "withCharset", "(Ljava/nio/charset/Charset;)Lio/adjoe/johttp/Url$Builder;", "Lio/adjoe/johttp/Url;", r7.e.DEFAULT_BUILD_METHOD, "()Lio/adjoe/johttp/Url;", "johttp_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f27157a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f27158b = "";

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final LinkedHashMap f27159c = new LinkedHashMap();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Charset f27160d;

        public Builder() {
            Charset UTF_8 = StandardCharsets.UTF_8;
            Intrinsics.checkNotNullExpressionValue(UTF_8, "UTF_8");
            this.f27160d = UTF_8;
        }

        public final Builder appendPath(String extra) {
            Intrinsics.checkNotNullParameter(extra, "extra");
            StringBuilder sb2 = new StringBuilder();
            String str = this.f27158b;
            if (kotlin.text.e0.isBlank(str)) {
                str = "/";
            }
            sb2.append(kotlin.text.e0.trimEnd(str, '/'));
            sb2.append('/');
            sb2.append(kotlin.text.e0.removePrefix(extra, (CharSequence) "/"));
            this.f27158b = sb2.toString();
            return this;
        }

        public final Url build() {
            return new Url(this.f27157a, this.f27158b, c1.toMap(this.f27159c), this.f27160d, null);
        }

        public final Builder withBase(String base) {
            this.f27157a = base != null ? kotlin.text.e0.trimEnd(base, '/') : null;
            return this;
        }

        public final Builder withCharset(Charset cs) {
            Intrinsics.checkNotNullParameter(cs, "cs");
            this.f27160d = cs;
            return this;
        }

        public final Builder withPath(String path) {
            Intrinsics.checkNotNullParameter(path, "path");
            if (!kotlin.text.z.startsWith$default(path, "/", false, 2, null)) {
                path = "/" + path;
            }
            this.f27158b = path;
            return this;
        }

        public final Builder withQueries(Map<String, String> params) {
            Intrinsics.checkNotNullParameter(params, "params");
            this.f27159c.putAll(params);
            return this;
        }

        public final Builder withQuery(String name, String value) {
            Intrinsics.checkNotNullParameter(name, "name");
            this.f27159c.put(name, value);
            return this;
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001J\r\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lio/adjoe/johttp/Url$Companion;", "", "Lio/adjoe/johttp/Url$Builder;", "builder", "()Lio/adjoe/johttp/Url$Builder;", "johttp_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
        }

        public final Builder builder() {
            return new Builder();
        }
    }

    public Url(String str, String str2, Map map, Charset charset, DefaultConstructorMarker defaultConstructorMarker) {
        this.base = str;
        this.path = str2;
        this.queryParams = map;
        this.charset = charset;
    }

    public final String encodedBaseAndPath$johttp_productionRelease(String effectiveBase) {
        String str;
        Intrinsics.checkNotNullParameter(effectiveBase, "effectiveBase");
        String strTrimEnd = kotlin.text.e0.trimEnd(effectiveBase, '/');
        if (kotlin.text.e0.isBlank(this.path)) {
            str = "";
        } else {
            str = this.path;
            if (!kotlin.text.z.startsWith$default(str, "/", false, 2, null)) {
                str = "/" + str;
            }
        }
        return strTrimEnd + str;
    }

    public final String encodedQuery$johttp_productionRelease() {
        if (this.queryParams.isEmpty()) {
            return "";
        }
        return "?" + p0.joinToString$default(this.queryParams.entrySet(), "&", null, null, 0, null, new x(this), 30, null);
    }

    public final String getBase() {
        return this.base;
    }

    public final Charset getCharset() {
        return this.charset;
    }

    public final String getPath() {
        return this.path;
    }

    public final Map<String, String> getQueryParams() {
        return this.queryParams;
    }

    public String toString() {
        String str = this.base;
        if (str == null) {
            str = "";
        }
        if (kotlin.text.e0.isBlank(str)) {
            str = "";
        }
        String strEncodedBaseAndPath$johttp_productionRelease = encodedBaseAndPath$johttp_productionRelease(str);
        if (kotlin.text.e0.isBlank(strEncodedBaseAndPath$johttp_productionRelease)) {
            return "";
        }
        return strEncodedBaseAndPath$johttp_productionRelease + encodedQuery$johttp_productionRelease();
    }
}
