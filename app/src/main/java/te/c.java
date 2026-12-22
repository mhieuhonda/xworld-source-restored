package te;

import java.net.URI;
import java.net.URISyntaxException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import jf.h;
import org.apache.http.message.BasicNameValuePair;
import org.apache.http.t;

/* JADX INFO: loaded from: classes7.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f46054a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f46055b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f46056c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f46057d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f46058e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f46059f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f46060g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f46061h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public List f46062i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f46063j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public List f46064k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public String f46065l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Charset f46066m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public String f46067n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public String f46068o;

    public c() {
        this.f46060g = -1;
    }

    public static String g(String str, boolean z10) {
        if (h.isBlank(str)) {
            return "";
        }
        if (z10 || str.startsWith("/")) {
            return str;
        }
        return "/" + str;
    }

    public final String a() {
        StringBuilder sb2 = new StringBuilder();
        String str = this.f46054a;
        if (str != null) {
            sb2.append(str);
            sb2.append(kotlinx.serialization.json.internal.b.COLON);
        }
        String str2 = this.f46055b;
        if (str2 != null) {
            sb2.append(str2);
        } else {
            if (this.f46056c != null) {
                sb2.append("//");
                sb2.append(this.f46056c);
            } else if (this.f46059f != null) {
                sb2.append("//");
                String str3 = this.f46058e;
                if (str3 != null) {
                    sb2.append(str3);
                    sb2.append("@");
                } else {
                    String str4 = this.f46057d;
                    if (str4 != null) {
                        sb2.append(f(str4));
                        sb2.append("@");
                    }
                }
                if (af.b.isIPv6Address(this.f46059f)) {
                    sb2.append("[");
                    sb2.append(this.f46059f);
                    sb2.append("]");
                } else {
                    sb2.append(this.f46059f);
                }
                if (this.f46060g >= 0) {
                    sb2.append(":");
                    sb2.append(this.f46060g);
                }
            }
            String str5 = this.f46061h;
            if (str5 != null) {
                sb2.append(g(str5, sb2.length() == 0));
            } else {
                List list = this.f46062i;
                if (list != null) {
                    sb2.append(c(list));
                }
            }
            if (this.f46063j != null) {
                sb2.append("?");
                sb2.append(this.f46063j);
            } else {
                List list2 = this.f46064k;
                if (list2 != null && !list2.isEmpty()) {
                    sb2.append("?");
                    sb2.append(e(this.f46064k));
                } else if (this.f46065l != null) {
                    sb2.append("?");
                    sb2.append(d(this.f46065l));
                }
            }
        }
        if (this.f46068o != null) {
            sb2.append("#");
            sb2.append(this.f46068o);
        } else if (this.f46067n != null) {
            sb2.append("#");
            sb2.append(d(this.f46067n));
        }
        return sb2.toString();
    }

    public c addParameter(String str, String str2) {
        if (this.f46064k == null) {
            this.f46064k = new ArrayList();
        }
        this.f46064k.add(new BasicNameValuePair(str, str2));
        this.f46063j = null;
        this.f46055b = null;
        this.f46065l = null;
        return this;
    }

    public c addParameters(List<t> list) {
        if (this.f46064k == null) {
            this.f46064k = new ArrayList();
        }
        this.f46064k.addAll(list);
        this.f46063j = null;
        this.f46055b = null;
        this.f46065l = null;
        return this;
    }

    public final void b(URI uri) {
        this.f46054a = uri.getScheme();
        this.f46055b = uri.getRawSchemeSpecificPart();
        this.f46056c = uri.getRawAuthority();
        this.f46059f = uri.getHost();
        this.f46060g = uri.getPort();
        this.f46058e = uri.getRawUserInfo();
        this.f46057d = uri.getUserInfo();
        this.f46061h = uri.getRawPath();
        String rawPath = uri.getRawPath();
        Charset charset = this.f46066m;
        if (charset == null) {
            charset = org.apache.http.b.UTF_8;
        }
        this.f46062i = h(rawPath, charset);
        this.f46063j = uri.getRawQuery();
        String rawQuery = uri.getRawQuery();
        Charset charset2 = this.f46066m;
        if (charset2 == null) {
            charset2 = org.apache.http.b.UTF_8;
        }
        this.f46064k = i(rawQuery, charset2);
        this.f46068o = uri.getRawFragment();
        this.f46067n = uri.getFragment();
    }

    public URI build() throws URISyntaxException {
        return new URI(a());
    }

    public final String c(List list) {
        Charset charset = this.f46066m;
        if (charset == null) {
            charset = org.apache.http.b.UTF_8;
        }
        return d.formatSegments(list, charset);
    }

    public c clearParameters() {
        this.f46064k = null;
        this.f46063j = null;
        this.f46055b = null;
        return this;
    }

    public final String d(String str) {
        Charset charset = this.f46066m;
        if (charset == null) {
            charset = org.apache.http.b.UTF_8;
        }
        return d.d(str, charset);
    }

    public final String e(List list) {
        Charset charset = this.f46066m;
        if (charset == null) {
            charset = org.apache.http.b.UTF_8;
        }
        return d.format(list, charset);
    }

    public final String f(String str) {
        Charset charset = this.f46066m;
        if (charset == null) {
            charset = org.apache.http.b.UTF_8;
        }
        return d.e(str, charset);
    }

    public Charset getCharset() {
        return this.f46066m;
    }

    public String getFragment() {
        return this.f46067n;
    }

    public String getHost() {
        return this.f46059f;
    }

    public String getPath() {
        if (this.f46062i == null) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder();
        for (String str : this.f46062i) {
            sb2.append('/');
            sb2.append(str);
        }
        return sb2.toString();
    }

    public List<String> getPathSegments() {
        return this.f46062i != null ? new ArrayList(this.f46062i) : new ArrayList();
    }

    public int getPort() {
        return this.f46060g;
    }

    public List<t> getQueryParams() {
        return this.f46064k != null ? new ArrayList(this.f46064k) : new ArrayList();
    }

    public String getScheme() {
        return this.f46054a;
    }

    public String getUserInfo() {
        return this.f46057d;
    }

    public final List h(String str, Charset charset) {
        if (str == null || str.isEmpty()) {
            return null;
        }
        return d.parsePathSegments(str, charset);
    }

    public final List i(String str, Charset charset) {
        if (str == null || str.isEmpty()) {
            return null;
        }
        return d.parse(str, charset);
    }

    public boolean isAbsolute() {
        return this.f46054a != null;
    }

    public boolean isOpaque() {
        return this.f46062i == null && this.f46061h == null;
    }

    public boolean isPathEmpty() {
        List list = this.f46062i;
        if (list != null && !list.isEmpty()) {
            return false;
        }
        String str = this.f46061h;
        return str == null || str.isEmpty();
    }

    public boolean isQueryEmpty() {
        List list = this.f46064k;
        return (list == null || list.isEmpty()) && this.f46063j == null;
    }

    public c removeQuery() {
        this.f46064k = null;
        this.f46065l = null;
        this.f46063j = null;
        this.f46055b = null;
        return this;
    }

    public c setCharset(Charset charset) {
        this.f46066m = charset;
        return this;
    }

    public c setCustomQuery(String str) {
        this.f46065l = str;
        this.f46063j = null;
        this.f46055b = null;
        this.f46064k = null;
        return this;
    }

    public c setFragment(String str) {
        this.f46067n = str;
        this.f46068o = null;
        return this;
    }

    public c setHost(String str) {
        this.f46059f = str;
        this.f46055b = null;
        this.f46056c = null;
        return this;
    }

    public c setParameter(String str, String str2) {
        if (this.f46064k == null) {
            this.f46064k = new ArrayList();
        }
        if (!this.f46064k.isEmpty()) {
            Iterator it = this.f46064k.iterator();
            while (it.hasNext()) {
                if (((t) it.next()).getName().equals(str)) {
                    it.remove();
                }
            }
        }
        this.f46064k.add(new BasicNameValuePair(str, str2));
        this.f46063j = null;
        this.f46055b = null;
        this.f46065l = null;
        return this;
    }

    public c setParameters(List<t> list) {
        List list2 = this.f46064k;
        if (list2 == null) {
            this.f46064k = new ArrayList();
        } else {
            list2.clear();
        }
        this.f46064k.addAll(list);
        this.f46063j = null;
        this.f46055b = null;
        this.f46065l = null;
        return this;
    }

    public c setPath(String str) {
        return setPathSegments(str != null ? d.h(str) : null);
    }

    public c setPathSegments(String... strArr) {
        this.f46062i = strArr.length > 0 ? Arrays.asList(strArr) : null;
        this.f46055b = null;
        this.f46061h = null;
        return this;
    }

    public c setPort(int i10) {
        if (i10 < 0) {
            i10 = -1;
        }
        this.f46060g = i10;
        this.f46055b = null;
        this.f46056c = null;
        return this;
    }

    @Deprecated
    public c setQuery(String str) {
        Charset charset = this.f46066m;
        if (charset == null) {
            charset = org.apache.http.b.UTF_8;
        }
        this.f46064k = i(str, charset);
        this.f46065l = null;
        this.f46063j = null;
        this.f46055b = null;
        return this;
    }

    public c setScheme(String str) {
        this.f46054a = str;
        return this;
    }

    public c setUserInfo(String str) {
        this.f46057d = str;
        this.f46055b = null;
        this.f46056c = null;
        this.f46058e = null;
        return this;
    }

    public String toString() {
        return a();
    }

    public c(String str) throws URISyntaxException {
        this(new URI(str), (Charset) null);
    }

    public c(URI uri) {
        this(uri, (Charset) null);
    }

    public c setPathSegments(List<String> list) {
        this.f46062i = (list == null || list.size() <= 0) ? null : new ArrayList(list);
        this.f46055b = null;
        this.f46061h = null;
        return this;
    }

    public c(String str, Charset charset) throws URISyntaxException {
        this(new URI(str), charset);
    }

    public c setUserInfo(String str, String str2) {
        return setUserInfo(str + kotlinx.serialization.json.internal.b.COLON + str2);
    }

    public c(URI uri, Charset charset) {
        setCharset(charset);
        b(uri);
    }

    public c setParameters(t... tVarArr) {
        List list = this.f46064k;
        if (list == null) {
            this.f46064k = new ArrayList();
        } else {
            list.clear();
        }
        Collections.addAll(this.f46064k, tVarArr);
        this.f46063j = null;
        this.f46055b = null;
        this.f46065l = null;
        return this;
    }
}
