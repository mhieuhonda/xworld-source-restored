package org.apache.http.impl.client;

import com.google.firebase.analytics.FirebaseAnalytics;
import java.net.URI;
import java.net.URISyntaxException;
import org.apache.http.HttpHost;
import org.apache.http.ProtocolException;
import org.apache.http.client.CircularRedirectException;
import org.apache.http.client.utils.URIUtils;

/* JADX INFO: loaded from: classes7.dex */
public class p implements ne.j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final org.apache.commons.logging.a f34590a = org.apache.commons.logging.h.getLog(getClass());

    @Override // ne.j
    public URI getLocationURI(org.apache.http.q qVar, org.apache.http.protocol.f fVar) throws ProtocolException {
        URI uriRewriteURI;
        jf.a.notNull(qVar, "HTTP response");
        org.apache.http.d firstHeader = qVar.getFirstHeader(FirebaseAnalytics.Param.LOCATION);
        if (firstHeader == null) {
            throw new ProtocolException("Received redirect response " + qVar.getStatusLine() + " but no location header");
        }
        String value = firstHeader.getValue();
        if (this.f34590a.isDebugEnabled()) {
            this.f34590a.debug("Redirect requested to location '" + value + "'");
        }
        try {
            URI uri = new URI(value);
            ff.d params = qVar.getParams();
            if (!uri.isAbsolute()) {
                if (params.isParameterTrue("http.protocol.reject-relative-redirect")) {
                    throw new ProtocolException("Relative redirect location '" + uri + "' not allowed");
                }
                HttpHost httpHost = (HttpHost) fVar.getAttribute(org.apache.http.protocol.g.HTTP_TARGET_HOST);
                jf.b.notNull(httpHost, "Target host");
                try {
                    uri = URIUtils.resolve(URIUtils.rewriteURI(new URI(((org.apache.http.o) fVar.getAttribute(org.apache.http.protocol.g.HTTP_REQUEST)).getRequestLine().getUri()), httpHost, URIUtils.DROP_FRAGMENT_AND_NORMALIZE), uri);
                } catch (URISyntaxException e10) {
                    throw new ProtocolException(e10.getMessage(), e10);
                }
            }
            if (!params.isParameterFalse("http.protocol.allow-circular-redirects")) {
                return uri;
            }
            c0 c0Var = (c0) fVar.getAttribute("http.protocol.redirect-locations");
            if (c0Var == null) {
                c0Var = new c0();
                fVar.setAttribute("http.protocol.redirect-locations", c0Var);
            }
            if (uri.getFragment() != null) {
                try {
                    uriRewriteURI = URIUtils.rewriteURI(uri, new HttpHost(uri.getHost(), uri.getPort(), uri.getScheme()), URIUtils.DROP_FRAGMENT_AND_NORMALIZE);
                } catch (URISyntaxException e11) {
                    throw new ProtocolException(e11.getMessage(), e11);
                }
            } else {
                uriRewriteURI = uri;
            }
            if (!c0Var.contains(uriRewriteURI)) {
                c0Var.add(uriRewriteURI);
                return uri;
            }
            throw new CircularRedirectException("Circular redirect to '" + uriRewriteURI + "'");
        } catch (URISyntaxException e12) {
            throw new ProtocolException("Invalid redirect URI: " + value, e12);
        }
    }

    @Override // ne.j
    public boolean isRedirectRequested(org.apache.http.q qVar, org.apache.http.protocol.f fVar) {
        jf.a.notNull(qVar, "HTTP response");
        int statusCode = qVar.getStatusLine().getStatusCode();
        if (statusCode != 307) {
            switch (statusCode) {
                case 301:
                case 302:
                    break;
                case 303:
                    return true;
                default:
                    return false;
            }
        }
        String method = ((org.apache.http.o) fVar.getAttribute(org.apache.http.protocol.g.HTTP_REQUEST)).getRequestLine().getMethod();
        return method.equalsIgnoreCase("GET") || method.equalsIgnoreCase("HEAD");
    }
}
