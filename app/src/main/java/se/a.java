package se;

import java.net.URI;
import java.util.List;
import org.apache.http.conn.routing.RouteInfo;

/* JADX INFO: loaded from: classes7.dex */
public class a extends org.apache.http.protocol.g {
    public static final String AUTHSCHEME_REGISTRY = "http.authscheme-registry";
    public static final String AUTH_CACHE = "http.auth.auth-cache";
    public static final String COOKIESPEC_REGISTRY = "http.cookiespec-registry";
    public static final String COOKIE_ORIGIN = "http.cookie-origin";
    public static final String COOKIE_SPEC = "http.cookie-spec";
    public static final String COOKIE_STORE = "http.cookie-store";
    public static final String CREDS_PROVIDER = "http.auth.credentials-provider";
    public static final String HTTP_ROUTE = "http.route";
    public static final String PROXY_AUTH_STATE = "http.auth.proxy-scope";
    public static final String REDIRECT_LOCATIONS = "http.protocol.redirect-locations";
    public static final String REQUEST_CONFIG = "http.request-config";
    public static final String TARGET_AUTH_STATE = "http.auth.target-scope";
    public static final String USER_TOKEN = "http.user-token";

    public a(org.apache.http.protocol.f fVar) {
        super(fVar);
    }

    public static a adapt(org.apache.http.protocol.f fVar) {
        return fVar instanceof a ? (a) fVar : new a(fVar);
    }

    public static a create() {
        return new a(new org.apache.http.protocol.a());
    }

    public final ve.b a(String str, Class cls) {
        return (ve.b) getAttribute(str, ve.b.class);
    }

    public ne.a getAuthCache() {
        return (ne.a) getAttribute(AUTH_CACHE, ne.a.class);
    }

    public ve.b getAuthSchemeRegistry() {
        return a(AUTHSCHEME_REGISTRY, me.d.class);
    }

    public bf.e getCookieOrigin() {
        return (bf.e) getAttribute(COOKIE_ORIGIN, bf.e.class);
    }

    public bf.g getCookieSpec() {
        return (bf.g) getAttribute(COOKIE_SPEC, bf.g.class);
    }

    public ve.b getCookieSpecRegistry() {
        return a(COOKIESPEC_REGISTRY, bf.i.class);
    }

    public ne.f getCookieStore() {
        return (ne.f) getAttribute(COOKIE_STORE, ne.f.class);
    }

    public ne.g getCredentialsProvider() {
        return (ne.g) getAttribute(CREDS_PROVIDER, ne.g.class);
    }

    public RouteInfo getHttpRoute() {
        return (RouteInfo) getAttribute("http.route", org.apache.http.conn.routing.a.class);
    }

    public me.g getProxyAuthState() {
        return (me.g) getAttribute(PROXY_AUTH_STATE, me.g.class);
    }

    public List<URI> getRedirectLocations() {
        return (List) getAttribute("http.protocol.redirect-locations", List.class);
    }

    public oe.a getRequestConfig() {
        oe.a aVar = (oe.a) getAttribute(REQUEST_CONFIG, oe.a.class);
        return aVar != null ? aVar : oe.a.DEFAULT;
    }

    public me.g getTargetAuthState() {
        return (me.g) getAttribute(TARGET_AUTH_STATE, me.g.class);
    }

    public <T> T getUserToken(Class<T> cls) {
        return (T) getAttribute(USER_TOKEN, cls);
    }

    public void setAuthCache(ne.a aVar) {
        setAttribute(AUTH_CACHE, aVar);
    }

    public void setAuthSchemeRegistry(ve.b bVar) {
        setAttribute(AUTHSCHEME_REGISTRY, bVar);
    }

    public void setCookieSpecRegistry(ve.b bVar) {
        setAttribute(COOKIESPEC_REGISTRY, bVar);
    }

    public void setCookieStore(ne.f fVar) {
        setAttribute(COOKIE_STORE, fVar);
    }

    public void setCredentialsProvider(ne.g gVar) {
        setAttribute(CREDS_PROVIDER, gVar);
    }

    public void setRequestConfig(oe.a aVar) {
        setAttribute(REQUEST_CONFIG, aVar);
    }

    public void setUserToken(Object obj) {
        setAttribute(USER_TOKEN, obj);
    }

    public a() {
    }

    public Object getUserToken() {
        return getAttribute(USER_TOKEN);
    }
}
