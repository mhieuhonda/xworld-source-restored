package oe;

import java.net.InetAddress;
import java.util.Collection;
import org.apache.http.HttpHost;

/* JADX INFO: loaded from: classes7.dex */
public class a implements Cloneable {
    public static final a DEFAULT = new C0496a().build();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f34169a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HttpHost f34170b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final InetAddress f34171c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f34172d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f34173e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f34174f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f34175g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f34176h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f34177i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f34178j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Collection f34179k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Collection f34180l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f34181m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f34182n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final int f34183o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final boolean f34184p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final boolean f34185q;

    /* JADX INFO: renamed from: oe.a$a, reason: collision with other inner class name */
    public static class C0496a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f34186a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public HttpHost f34187b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public InetAddress f34188c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public String f34190e;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public boolean f34193h;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public Collection f34196k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public Collection f34197l;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f34189d = false;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f34191f = true;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f34194i = 50;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public boolean f34192g = true;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public boolean f34195j = true;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public int f34198m = -1;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public int f34199n = -1;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public int f34200o = -1;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public boolean f34201p = true;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public boolean f34202q = true;

        public a build() {
            return new a(this.f34186a, this.f34187b, this.f34188c, this.f34189d, this.f34190e, this.f34191f, this.f34192g, this.f34193h, this.f34194i, this.f34195j, this.f34196k, this.f34197l, this.f34198m, this.f34199n, this.f34200o, this.f34201p, this.f34202q);
        }

        public C0496a setAuthenticationEnabled(boolean z10) {
            this.f34195j = z10;
            return this;
        }

        public C0496a setCircularRedirectsAllowed(boolean z10) {
            this.f34193h = z10;
            return this;
        }

        public C0496a setConnectTimeout(int i10) {
            this.f34199n = i10;
            return this;
        }

        public C0496a setConnectionRequestTimeout(int i10) {
            this.f34198m = i10;
            return this;
        }

        public C0496a setContentCompressionEnabled(boolean z10) {
            this.f34201p = z10;
            return this;
        }

        public C0496a setCookieSpec(String str) {
            this.f34190e = str;
            return this;
        }

        @Deprecated
        public C0496a setDecompressionEnabled(boolean z10) {
            this.f34201p = z10;
            return this;
        }

        public C0496a setExpectContinueEnabled(boolean z10) {
            this.f34186a = z10;
            return this;
        }

        public C0496a setLocalAddress(InetAddress inetAddress) {
            this.f34188c = inetAddress;
            return this;
        }

        public C0496a setMaxRedirects(int i10) {
            this.f34194i = i10;
            return this;
        }

        public C0496a setNormalizeUri(boolean z10) {
            this.f34202q = z10;
            return this;
        }

        public C0496a setProxy(HttpHost httpHost) {
            this.f34187b = httpHost;
            return this;
        }

        public C0496a setProxyPreferredAuthSchemes(Collection<String> collection) {
            this.f34197l = collection;
            return this;
        }

        public C0496a setRedirectsEnabled(boolean z10) {
            this.f34191f = z10;
            return this;
        }

        public C0496a setRelativeRedirectsAllowed(boolean z10) {
            this.f34192g = z10;
            return this;
        }

        public C0496a setSocketTimeout(int i10) {
            this.f34200o = i10;
            return this;
        }

        @Deprecated
        public C0496a setStaleConnectionCheckEnabled(boolean z10) {
            this.f34189d = z10;
            return this;
        }

        public C0496a setTargetPreferredAuthSchemes(Collection<String> collection) {
            this.f34196k = collection;
            return this;
        }
    }

    public a() {
        this(false, null, null, false, null, false, false, false, 0, false, null, null, 0, 0, 0, true, true);
    }

    public static C0496a copy(a aVar) {
        return new C0496a().setExpectContinueEnabled(aVar.isExpectContinueEnabled()).setProxy(aVar.getProxy()).setLocalAddress(aVar.getLocalAddress()).setStaleConnectionCheckEnabled(aVar.isStaleConnectionCheckEnabled()).setCookieSpec(aVar.getCookieSpec()).setRedirectsEnabled(aVar.isRedirectsEnabled()).setRelativeRedirectsAllowed(aVar.isRelativeRedirectsAllowed()).setCircularRedirectsAllowed(aVar.isCircularRedirectsAllowed()).setMaxRedirects(aVar.getMaxRedirects()).setAuthenticationEnabled(aVar.isAuthenticationEnabled()).setTargetPreferredAuthSchemes(aVar.getTargetPreferredAuthSchemes()).setProxyPreferredAuthSchemes(aVar.getProxyPreferredAuthSchemes()).setConnectionRequestTimeout(aVar.getConnectionRequestTimeout()).setConnectTimeout(aVar.getConnectTimeout()).setSocketTimeout(aVar.getSocketTimeout()).setDecompressionEnabled(aVar.isDecompressionEnabled()).setContentCompressionEnabled(aVar.isContentCompressionEnabled()).setNormalizeUri(aVar.isNormalizeUri());
    }

    public static C0496a custom() {
        return new C0496a();
    }

    public int getConnectTimeout() {
        return this.f34182n;
    }

    public int getConnectionRequestTimeout() {
        return this.f34181m;
    }

    public String getCookieSpec() {
        return this.f34173e;
    }

    public InetAddress getLocalAddress() {
        return this.f34171c;
    }

    public int getMaxRedirects() {
        return this.f34177i;
    }

    public HttpHost getProxy() {
        return this.f34170b;
    }

    public Collection<String> getProxyPreferredAuthSchemes() {
        return this.f34180l;
    }

    public int getSocketTimeout() {
        return this.f34183o;
    }

    public Collection<String> getTargetPreferredAuthSchemes() {
        return this.f34179k;
    }

    public boolean isAuthenticationEnabled() {
        return this.f34178j;
    }

    public boolean isCircularRedirectsAllowed() {
        return this.f34176h;
    }

    public boolean isContentCompressionEnabled() {
        return this.f34184p;
    }

    @Deprecated
    public boolean isDecompressionEnabled() {
        return this.f34184p;
    }

    public boolean isExpectContinueEnabled() {
        return this.f34169a;
    }

    public boolean isNormalizeUri() {
        return this.f34185q;
    }

    public boolean isRedirectsEnabled() {
        return this.f34174f;
    }

    public boolean isRelativeRedirectsAllowed() {
        return this.f34175g;
    }

    @Deprecated
    public boolean isStaleConnectionCheckEnabled() {
        return this.f34172d;
    }

    public String toString() {
        return "[expectContinueEnabled=" + this.f34169a + ", proxy=" + this.f34170b + ", localAddress=" + this.f34171c + ", cookieSpec=" + this.f34173e + ", redirectsEnabled=" + this.f34174f + ", relativeRedirectsAllowed=" + this.f34175g + ", maxRedirects=" + this.f34177i + ", circularRedirectsAllowed=" + this.f34176h + ", authenticationEnabled=" + this.f34178j + ", targetPreferredAuthSchemes=" + this.f34179k + ", proxyPreferredAuthSchemes=" + this.f34180l + ", connectionRequestTimeout=" + this.f34181m + ", connectTimeout=" + this.f34182n + ", socketTimeout=" + this.f34183o + ", contentCompressionEnabled=" + this.f34184p + ", normalizeUri=" + this.f34185q + "]";
    }

    public a(boolean z10, HttpHost httpHost, InetAddress inetAddress, boolean z11, String str, boolean z12, boolean z13, boolean z14, int i10, boolean z15, Collection collection, Collection collection2, int i11, int i12, int i13, boolean z16, boolean z17) {
        this.f34169a = z10;
        this.f34170b = httpHost;
        this.f34171c = inetAddress;
        this.f34172d = z11;
        this.f34173e = str;
        this.f34174f = z12;
        this.f34175g = z13;
        this.f34176h = z14;
        this.f34177i = i10;
        this.f34178j = z15;
        this.f34179k = collection;
        this.f34180l = collection2;
        this.f34181m = i11;
        this.f34182n = i12;
        this.f34183o = i13;
        this.f34184p = z16;
        this.f34185q = z17;
    }

    public a clone() throws CloneNotSupportedException {
        return (a) super.clone();
    }
}
