package me;

import java.util.Locale;
import org.apache.http.HttpHost;
import org.apache.http.message.r;

/* JADX INFO: loaded from: classes7.dex */
public class f {
    public static final f ANY = new f(null, -1, null, null);
    public static final String ANY_HOST = null;
    public static final int ANY_PORT = -1;
    public static final String ANY_REALM = null;
    public static final String ANY_SCHEME = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f33144a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f33145b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f33146c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f33147d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final HttpHost f33148e;

    public f(String str, int i10, String str2, String str3) {
        this.f33146c = str == null ? ANY_HOST : str.toLowerCase(Locale.ROOT);
        this.f33147d = i10 < 0 ? -1 : i10;
        this.f33145b = str2 == null ? ANY_REALM : str2;
        this.f33144a = str3 == null ? ANY_SCHEME : str3.toUpperCase(Locale.ROOT);
        this.f33148e = null;
    }

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof f)) {
            return super.equals(obj);
        }
        f fVar = (f) obj;
        return jf.f.equals(this.f33146c, fVar.f33146c) && this.f33147d == fVar.f33147d && jf.f.equals(this.f33145b, fVar.f33145b) && jf.f.equals(this.f33144a, fVar.f33144a);
    }

    public String getHost() {
        return this.f33146c;
    }

    public HttpHost getOrigin() {
        return this.f33148e;
    }

    public int getPort() {
        return this.f33147d;
    }

    public String getRealm() {
        return this.f33145b;
    }

    public String getScheme() {
        return this.f33144a;
    }

    public int hashCode() {
        return jf.f.hashCode(jf.f.hashCode(jf.f.hashCode(jf.f.hashCode(17, this.f33146c), this.f33147d), this.f33145b), this.f33144a);
    }

    public int match(f fVar) {
        int i10;
        if (jf.f.equals(this.f33144a, fVar.f33144a)) {
            i10 = 1;
        } else {
            String str = this.f33144a;
            String str2 = ANY_SCHEME;
            if (str != str2 && fVar.f33144a != str2) {
                return -1;
            }
            i10 = 0;
        }
        if (jf.f.equals(this.f33145b, fVar.f33145b)) {
            i10 += 2;
        } else {
            String str3 = this.f33145b;
            String str4 = ANY_REALM;
            if (str3 != str4 && fVar.f33145b != str4) {
                return -1;
            }
        }
        int i11 = this.f33147d;
        int i12 = fVar.f33147d;
        if (i11 == i12) {
            i10 += 4;
        } else if (i11 != -1 && i12 != -1) {
            return -1;
        }
        if (jf.f.equals(this.f33146c, fVar.f33146c)) {
            return i10 + 8;
        }
        String str5 = this.f33146c;
        String str6 = ANY_HOST;
        if (str5 == str6 || fVar.f33146c == str6) {
            return i10;
        }
        return -1;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        String str = this.f33144a;
        if (str != null) {
            sb2.append(str.toUpperCase(Locale.ROOT));
            sb2.append(r.SP);
        }
        if (this.f33145b != null) {
            sb2.append('\'');
            sb2.append(this.f33145b);
            sb2.append('\'');
        } else {
            sb2.append("<any realm>");
        }
        if (this.f33146c != null) {
            sb2.append('@');
            sb2.append(this.f33146c);
            if (this.f33147d >= 0) {
                sb2.append(kotlinx.serialization.json.internal.b.COLON);
                sb2.append(this.f33147d);
            }
        }
        return sb2.toString();
    }

    public f(HttpHost httpHost, String str, String str2) {
        jf.a.notNull(httpHost, "Host");
        String hostName = httpHost.getHostName();
        Locale locale = Locale.ROOT;
        this.f33146c = hostName.toLowerCase(locale);
        this.f33147d = httpHost.getPort() < 0 ? -1 : httpHost.getPort();
        this.f33145b = str == null ? ANY_REALM : str;
        this.f33144a = str2 == null ? ANY_SCHEME : str2.toUpperCase(locale);
        this.f33148e = httpHost;
    }

    public f(HttpHost httpHost) {
        this(httpHost, ANY_REALM, ANY_SCHEME);
    }

    public f(String str, int i10, String str2) {
        this(str, i10, str2, ANY_SCHEME);
    }

    public f(String str, int i10) {
        this(str, i10, ANY_REALM, ANY_SCHEME);
    }

    public f(f fVar) {
        jf.a.notNull(fVar, "Scope");
        this.f33146c = fVar.getHost();
        this.f33147d = fVar.getPort();
        this.f33145b = fVar.getRealm();
        this.f33144a = fVar.getScheme();
        this.f33148e = fVar.getOrigin();
    }
}
