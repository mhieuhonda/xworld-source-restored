package org.apache.http.conn.routing;

import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import jf.f;
import org.apache.http.HttpHost;
import org.apache.http.conn.routing.RouteInfo;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements RouteInfo, Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HttpHost f34472a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final InetAddress f34473b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f34474c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final RouteInfo.TunnelType f34475d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final RouteInfo.LayerType f34476e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f34477f;

    public a(HttpHost httpHost, InetAddress inetAddress, List list, boolean z10, RouteInfo.TunnelType tunnelType, RouteInfo.LayerType layerType) {
        jf.a.notNull(httpHost, "Target host");
        this.f34472a = b(httpHost);
        this.f34473b = inetAddress;
        if (list == null || list.isEmpty()) {
            this.f34474c = null;
        } else {
            this.f34474c = new ArrayList(list);
        }
        if (tunnelType == RouteInfo.TunnelType.TUNNELLED) {
            jf.a.check(this.f34474c != null, "Proxy required if tunnelled");
        }
        this.f34477f = z10;
        this.f34475d = tunnelType == null ? RouteInfo.TunnelType.PLAIN : tunnelType;
        this.f34476e = layerType == null ? RouteInfo.LayerType.PLAIN : layerType;
    }

    public static int a(String str) {
        if (HttpHost.DEFAULT_SCHEME_NAME.equalsIgnoreCase(str)) {
            return 80;
        }
        return "https".equalsIgnoreCase(str) ? 443 : -1;
    }

    public static HttpHost b(HttpHost httpHost) {
        if (httpHost.getPort() >= 0) {
            return httpHost;
        }
        InetAddress address = httpHost.getAddress();
        String schemeName = httpHost.getSchemeName();
        return address != null ? new HttpHost(address, a(schemeName), schemeName) : new HttpHost(httpHost.getHostName(), a(schemeName), schemeName);
    }

    public Object clone() throws CloneNotSupportedException {
        return super.clone();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof a) {
            a aVar = (a) obj;
            if (this.f34477f == aVar.f34477f && this.f34475d == aVar.f34475d && this.f34476e == aVar.f34476e && f.equals(this.f34472a, aVar.f34472a) && f.equals(this.f34473b, aVar.f34473b) && f.equals(this.f34474c, aVar.f34474c)) {
                return true;
            }
        }
        return false;
    }

    @Override // org.apache.http.conn.routing.RouteInfo
    public int getHopCount() {
        List list = this.f34474c;
        if (list != null) {
            return list.size() + 1;
        }
        return 1;
    }

    @Override // org.apache.http.conn.routing.RouteInfo
    public HttpHost getHopTarget(int i10) {
        jf.a.notNegative(i10, "Hop index");
        int hopCount = getHopCount();
        jf.a.check(i10 < hopCount, "Hop index exceeds tracked route length");
        return i10 < hopCount - 1 ? (HttpHost) this.f34474c.get(i10) : this.f34472a;
    }

    @Override // org.apache.http.conn.routing.RouteInfo
    public RouteInfo.LayerType getLayerType() {
        return this.f34476e;
    }

    @Override // org.apache.http.conn.routing.RouteInfo
    public InetAddress getLocalAddress() {
        return this.f34473b;
    }

    public InetSocketAddress getLocalSocketAddress() {
        if (this.f34473b != null) {
            return new InetSocketAddress(this.f34473b, 0);
        }
        return null;
    }

    @Override // org.apache.http.conn.routing.RouteInfo
    public HttpHost getProxyHost() {
        List list = this.f34474c;
        if (list == null || list.isEmpty()) {
            return null;
        }
        return (HttpHost) this.f34474c.get(0);
    }

    @Override // org.apache.http.conn.routing.RouteInfo
    public HttpHost getTargetHost() {
        return this.f34472a;
    }

    @Override // org.apache.http.conn.routing.RouteInfo
    public RouteInfo.TunnelType getTunnelType() {
        return this.f34475d;
    }

    public int hashCode() {
        int iHashCode = f.hashCode(f.hashCode(17, this.f34472a), this.f34473b);
        List list = this.f34474c;
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                iHashCode = f.hashCode(iHashCode, (HttpHost) it.next());
            }
        }
        return f.hashCode(f.hashCode(f.hashCode(iHashCode, this.f34477f), this.f34475d), this.f34476e);
    }

    @Override // org.apache.http.conn.routing.RouteInfo
    public boolean isLayered() {
        return this.f34476e == RouteInfo.LayerType.LAYERED;
    }

    @Override // org.apache.http.conn.routing.RouteInfo
    public boolean isSecure() {
        return this.f34477f;
    }

    @Override // org.apache.http.conn.routing.RouteInfo
    public boolean isTunnelled() {
        return this.f34475d == RouteInfo.TunnelType.TUNNELLED;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder((getHopCount() * 30) + 50);
        InetAddress inetAddress = this.f34473b;
        if (inetAddress != null) {
            sb2.append(inetAddress);
            sb2.append("->");
        }
        sb2.append(kotlinx.serialization.json.internal.b.BEGIN_OBJ);
        if (this.f34475d == RouteInfo.TunnelType.TUNNELLED) {
            sb2.append('t');
        }
        if (this.f34476e == RouteInfo.LayerType.LAYERED) {
            sb2.append('l');
        }
        if (this.f34477f) {
            sb2.append('s');
        }
        sb2.append("}->");
        List list = this.f34474c;
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                sb2.append((HttpHost) it.next());
                sb2.append("->");
            }
        }
        sb2.append(this.f34472a);
        return sb2.toString();
    }

    public a(HttpHost httpHost, InetAddress inetAddress, HttpHost[] httpHostArr, boolean z10, RouteInfo.TunnelType tunnelType, RouteInfo.LayerType layerType) {
        this(httpHost, inetAddress, httpHostArr != null ? Arrays.asList(httpHostArr) : null, z10, tunnelType, layerType);
    }

    public a(HttpHost httpHost, InetAddress inetAddress, HttpHost httpHost2, boolean z10, RouteInfo.TunnelType tunnelType, RouteInfo.LayerType layerType) {
        this(httpHost, inetAddress, httpHost2 != null ? Collections.singletonList(httpHost2) : null, z10, tunnelType, layerType);
    }

    public a(HttpHost httpHost, InetAddress inetAddress, boolean z10) {
        this(httpHost, inetAddress, Collections.EMPTY_LIST, z10, RouteInfo.TunnelType.PLAIN, RouteInfo.LayerType.PLAIN);
    }

    public a(HttpHost httpHost) {
        this(httpHost, (InetAddress) null, Collections.EMPTY_LIST, false, RouteInfo.TunnelType.PLAIN, RouteInfo.LayerType.PLAIN);
    }

    public a(HttpHost httpHost, InetAddress inetAddress, HttpHost httpHost2, boolean z10) {
        this(httpHost, inetAddress, Collections.singletonList(jf.a.notNull(httpHost2, "Proxy host")), z10, z10 ? RouteInfo.TunnelType.TUNNELLED : RouteInfo.TunnelType.PLAIN, z10 ? RouteInfo.LayerType.LAYERED : RouteInfo.LayerType.PLAIN);
    }

    public a(HttpHost httpHost, HttpHost httpHost2) {
        this(httpHost, null, httpHost2, false);
    }
}
