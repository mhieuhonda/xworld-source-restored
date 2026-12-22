package org.apache.http.client.utils;

import java.net.URI;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.EnumSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Stack;
import jf.h;
import kotlinx.serialization.json.internal.b;
import org.apache.http.HttpHost;
import org.apache.http.conn.routing.RouteInfo;
import te.c;
import v8.a;

/* JADX INFO: loaded from: classes7.dex */
public abstract class URIUtils {
    public static final EnumSet<UriFlag> DROP_FRAGMENT;
    public static final EnumSet<UriFlag> DROP_FRAGMENT_AND_NORMALIZE;
    public static final EnumSet<UriFlag> NORMALIZE;
    public static final EnumSet<UriFlag> NO_FLAGS = EnumSet.noneOf(UriFlag.class);

    public enum UriFlag {
        DROP_FRAGMENT,
        NORMALIZE
    }

    static {
        UriFlag uriFlag = UriFlag.DROP_FRAGMENT;
        DROP_FRAGMENT = EnumSet.of(uriFlag);
        UriFlag uriFlag2 = UriFlag.NORMALIZE;
        NORMALIZE = EnumSet.of(uriFlag2);
        DROP_FRAGMENT_AND_NORMALIZE = EnumSet.of(uriFlag, uriFlag2);
    }

    @Deprecated
    public static URI createURI(String str, String str2, int i10, String str3, String str4, String str5) throws URISyntaxException {
        StringBuilder sb2 = new StringBuilder();
        if (str2 != null) {
            if (str != null) {
                sb2.append(str);
                sb2.append("://");
            }
            sb2.append(str2);
            if (i10 > 0) {
                sb2.append(b.COLON);
                sb2.append(i10);
            }
        }
        if (str3 == null || !str3.startsWith("/")) {
            sb2.append('/');
        }
        if (str3 != null) {
            sb2.append(str3);
        }
        if (str4 != null) {
            sb2.append('?');
            sb2.append(str4);
        }
        if (str5 != null) {
            sb2.append('#');
            sb2.append(str5);
        }
        return new URI(sb2.toString());
    }

    public static HttpHost extractHost(URI uri) {
        if (uri == null || !uri.isAbsolute()) {
            return null;
        }
        if (uri.getHost() != null) {
            return new HttpHost(uri.getHost(), uri.getPort(), uri.getScheme());
        }
        if (uri.getAuthority() == null) {
            return null;
        }
        String authority = uri.getAuthority();
        int iIndexOf = authority.indexOf(64);
        if (iIndexOf != -1) {
            authority = authority.substring(iIndexOf + 1);
        }
        String scheme = uri.getScheme();
        int iIndexOf2 = authority.indexOf(":");
        if (iIndexOf2 != -1) {
            String strSubstring = authority.substring(0, iIndexOf2);
            try {
                String strSubstring2 = authority.substring(iIndexOf2 + 1);
                i = h.isEmpty(strSubstring2) ? -1 : Integer.parseInt(strSubstring2);
                authority = strSubstring;
            } catch (NumberFormatException unused) {
                return null;
            }
        }
        try {
            return new HttpHost(authority, i, scheme);
        } catch (IllegalArgumentException unused2) {
            return null;
        }
    }

    public static URI normalizeSyntax(URI uri) throws URISyntaxException {
        if (uri.isOpaque() || uri.getAuthority() == null) {
            return uri;
        }
        c cVar = new c(uri);
        List<String> pathSegments = cVar.getPathSegments();
        Stack stack = new Stack();
        for (String str : pathSegments) {
            if (!a.JWT_DELIMITER.equals(str)) {
                if (!"..".equals(str)) {
                    stack.push(str);
                } else if (!stack.isEmpty()) {
                    stack.pop();
                }
            }
        }
        if (stack.size() == 0) {
            stack.add("");
        }
        cVar.setPathSegments(stack);
        if (cVar.getScheme() != null) {
            cVar.setScheme(cVar.getScheme().toLowerCase(Locale.ROOT));
        }
        if (cVar.getHost() != null) {
            cVar.setHost(cVar.getHost().toLowerCase(Locale.ROOT));
        }
        return cVar.build();
    }

    public static URI resolve(URI uri, String str) {
        return resolve(uri, URI.create(str));
    }

    @Deprecated
    public static URI rewriteURI(URI uri, HttpHost httpHost, boolean z10) throws URISyntaxException {
        return rewriteURI(uri, httpHost, z10 ? DROP_FRAGMENT : NO_FLAGS);
    }

    public static URI rewriteURIForRoute(URI uri, RouteInfo routeInfo) throws URISyntaxException {
        return rewriteURIForRoute(uri, routeInfo, true);
    }

    public static URI resolve(URI uri, URI uri2) {
        URI uriResolve;
        jf.a.notNull(uri, "Base URI");
        jf.a.notNull(uri2, "Reference URI");
        String aSCIIString = uri2.toASCIIString();
        if (!aSCIIString.startsWith("?")) {
            if (aSCIIString.isEmpty()) {
                String aSCIIString2 = uri.resolve(URI.create("#")).toASCIIString();
                uriResolve = URI.create(aSCIIString2.substring(0, aSCIIString2.indexOf(35)));
            } else {
                uriResolve = uri.resolve(uri2);
            }
            try {
                return normalizeSyntax(uriResolve);
            } catch (URISyntaxException e10) {
                throw new IllegalArgumentException(e10);
            }
        }
        String aSCIIString3 = uri.toASCIIString();
        int iIndexOf = aSCIIString3.indexOf(63);
        if (iIndexOf > -1) {
            aSCIIString3 = aSCIIString3.substring(0, iIndexOf);
        }
        return URI.create(aSCIIString3 + aSCIIString);
    }

    public static URI rewriteURI(URI uri, HttpHost httpHost, EnumSet<UriFlag> enumSet) throws URISyntaxException {
        jf.a.notNull(uri, "URI");
        jf.a.notNull(enumSet, "URI flags");
        if (uri.isOpaque()) {
            return uri;
        }
        c cVar = new c(uri);
        if (httpHost != null) {
            cVar.setScheme(httpHost.getSchemeName());
            cVar.setHost(httpHost.getHostName());
            cVar.setPort(httpHost.getPort());
        } else {
            cVar.setScheme(null);
            cVar.setHost(null);
            cVar.setPort(-1);
        }
        if (enumSet.contains(UriFlag.DROP_FRAGMENT)) {
            cVar.setFragment(null);
        }
        if (enumSet.contains(UriFlag.NORMALIZE)) {
            List<String> pathSegments = cVar.getPathSegments();
            ArrayList arrayList = new ArrayList(pathSegments);
            Iterator<String> it = arrayList.iterator();
            while (it.hasNext()) {
                if (it.next().isEmpty() && it.hasNext()) {
                    it.remove();
                }
            }
            if (arrayList.size() != pathSegments.size()) {
                cVar.setPathSegments(arrayList);
            }
        }
        if (cVar.isPathEmpty()) {
            cVar.setPathSegments("");
        }
        return cVar.build();
    }

    public static URI rewriteURIForRoute(URI uri, RouteInfo routeInfo, boolean z10) throws URISyntaxException {
        if (uri == null) {
            return null;
        }
        if (routeInfo.getProxyHost() == null || routeInfo.isTunnelled()) {
            if (uri.isAbsolute()) {
                return rewriteURI(uri, (HttpHost) null, z10 ? DROP_FRAGMENT_AND_NORMALIZE : DROP_FRAGMENT);
            }
            return rewriteURI(uri);
        }
        if (uri.isAbsolute()) {
            return rewriteURI(uri);
        }
        return rewriteURI(uri, routeInfo.getTargetHost(), z10 ? DROP_FRAGMENT_AND_NORMALIZE : DROP_FRAGMENT);
    }

    public static URI resolve(URI uri, HttpHost httpHost, List<URI> list) throws URISyntaxException {
        c cVar;
        jf.a.notNull(uri, "Request URI");
        if (list != null && !list.isEmpty()) {
            cVar = new c(list.get(list.size() - 1));
            String fragment = cVar.getFragment();
            for (int size = list.size() - 1; fragment == null && size >= 0; size--) {
                fragment = list.get(size).getFragment();
            }
            cVar.setFragment(fragment);
        } else {
            cVar = new c(uri);
        }
        if (cVar.getFragment() == null) {
            cVar.setFragment(uri.getFragment());
        }
        if (httpHost != null && !cVar.isAbsolute()) {
            cVar.setScheme(httpHost.getSchemeName());
            cVar.setHost(httpHost.getHostName());
            cVar.setPort(httpHost.getPort());
        }
        return cVar.build();
    }

    public static URI rewriteURI(URI uri, HttpHost httpHost) throws URISyntaxException {
        return rewriteURI(uri, httpHost, NORMALIZE);
    }

    public static URI rewriteURI(URI uri) throws URISyntaxException {
        jf.a.notNull(uri, "URI");
        if (uri.isOpaque()) {
            return uri;
        }
        c cVar = new c(uri);
        if (cVar.getUserInfo() != null) {
            cVar.setUserInfo(null);
        }
        if (cVar.getPathSegments().isEmpty()) {
            cVar.setPathSegments("");
        }
        if (h.isEmpty(cVar.getPath())) {
            cVar.setPath("/");
        }
        if (cVar.getHost() != null) {
            cVar.setHost(cVar.getHost().toLowerCase(Locale.ROOT));
        }
        cVar.setFragment(null);
        return cVar.build();
    }
}
