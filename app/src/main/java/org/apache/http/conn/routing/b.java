package org.apache.http.conn.routing;

import java.net.InetAddress;
import jf.f;
import org.apache.http.HttpHost;
import org.apache.http.conn.routing.RouteInfo;

/* JADX INFO: loaded from: classes7.dex */
public final class b implements RouteInfo, Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HttpHost f34478a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final InetAddress f34479b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f34480c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public HttpHost[] f34481d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public RouteInfo.TunnelType f34482e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public RouteInfo.LayerType f34483f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f34484g;

    public b(HttpHost httpHost, InetAddress inetAddress) {
        jf.a.notNull(httpHost, "Target host");
        this.f34478a = httpHost;
        this.f34479b = inetAddress;
        this.f34482e = RouteInfo.TunnelType.PLAIN;
        this.f34483f = RouteInfo.LayerType.PLAIN;
    }

    public Object clone() throws CloneNotSupportedException {
        return super.clone();
    }

    public void connectProxy(HttpHost httpHost, boolean z10) {
        jf.a.notNull(httpHost, "Proxy host");
        jf.b.check(!this.f34480c, "Already connected");
        this.f34480c = true;
        this.f34481d = new HttpHost[]{httpHost};
        this.f34484g = z10;
    }

    public void connectTarget(boolean z10) {
        jf.b.check(!this.f34480c, "Already connected");
        this.f34480c = true;
        this.f34484g = z10;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f34480c == bVar.f34480c && this.f34484g == bVar.f34484g && this.f34482e == bVar.f34482e && this.f34483f == bVar.f34483f && f.equals(this.f34478a, bVar.f34478a) && f.equals(this.f34479b, bVar.f34479b) && f.equals((Object[]) this.f34481d, (Object[]) bVar.f34481d);
    }

    @Override // org.apache.http.conn.routing.RouteInfo
    public int getHopCount() {
        if (!this.f34480c) {
            return 0;
        }
        HttpHost[] httpHostArr = this.f34481d;
        if (httpHostArr == null) {
            return 1;
        }
        return httpHostArr.length + 1;
    }

    @Override // org.apache.http.conn.routing.RouteInfo
    public HttpHost getHopTarget(int i10) {
        jf.a.notNegative(i10, "Hop index");
        int hopCount = getHopCount();
        jf.a.check(i10 < hopCount, "Hop index exceeds tracked route length");
        return i10 < hopCount - 1 ? this.f34481d[i10] : this.f34478a;
    }

    @Override // org.apache.http.conn.routing.RouteInfo
    public RouteInfo.LayerType getLayerType() {
        return this.f34483f;
    }

    @Override // org.apache.http.conn.routing.RouteInfo
    public InetAddress getLocalAddress() {
        return this.f34479b;
    }

    @Override // org.apache.http.conn.routing.RouteInfo
    public HttpHost getProxyHost() {
        HttpHost[] httpHostArr = this.f34481d;
        if (httpHostArr == null) {
            return null;
        }
        return httpHostArr[0];
    }

    @Override // org.apache.http.conn.routing.RouteInfo
    public HttpHost getTargetHost() {
        return this.f34478a;
    }

    @Override // org.apache.http.conn.routing.RouteInfo
    public RouteInfo.TunnelType getTunnelType() {
        return this.f34482e;
    }

    public int hashCode() {
        int iHashCode = f.hashCode(f.hashCode(17, this.f34478a), this.f34479b);
        HttpHost[] httpHostArr = this.f34481d;
        if (httpHostArr != null) {
            for (HttpHost httpHost : httpHostArr) {
                iHashCode = f.hashCode(iHashCode, httpHost);
            }
        }
        return f.hashCode(f.hashCode(f.hashCode(f.hashCode(iHashCode, this.f34480c), this.f34484g), this.f34482e), this.f34483f);
    }

    public boolean isConnected() {
        return this.f34480c;
    }

    @Override // org.apache.http.conn.routing.RouteInfo
    public boolean isLayered() {
        return this.f34483f == RouteInfo.LayerType.LAYERED;
    }

    @Override // org.apache.http.conn.routing.RouteInfo
    public boolean isSecure() {
        return this.f34484g;
    }

    @Override // org.apache.http.conn.routing.RouteInfo
    public boolean isTunnelled() {
        return this.f34482e == RouteInfo.TunnelType.TUNNELLED;
    }

    public void layerProtocol(boolean z10) {
        jf.b.check(this.f34480c, "No layered protocol unless connected");
        this.f34483f = RouteInfo.LayerType.LAYERED;
        this.f34484g = z10;
    }

    public void reset() {
        this.f34480c = false;
        this.f34481d = null;
        this.f34482e = RouteInfo.TunnelType.PLAIN;
        this.f34483f = RouteInfo.LayerType.PLAIN;
        this.f34484g = false;
    }

    public a toRoute() {
        if (this.f34480c) {
            return new a(this.f34478a, this.f34479b, this.f34481d, this.f34484g, this.f34482e, this.f34483f);
        }
        return null;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder((getHopCount() * 30) + 50);
        sb2.append("RouteTracker[");
        InetAddress inetAddress = this.f34479b;
        if (inetAddress != null) {
            sb2.append(inetAddress);
            sb2.append("->");
        }
        sb2.append(kotlinx.serialization.json.internal.b.BEGIN_OBJ);
        if (this.f34480c) {
            sb2.append('c');
        }
        if (this.f34482e == RouteInfo.TunnelType.TUNNELLED) {
            sb2.append('t');
        }
        if (this.f34483f == RouteInfo.LayerType.LAYERED) {
            sb2.append('l');
        }
        if (this.f34484g) {
            sb2.append('s');
        }
        sb2.append("}->");
        HttpHost[] httpHostArr = this.f34481d;
        if (httpHostArr != null) {
            for (HttpHost httpHost : httpHostArr) {
                sb2.append(httpHost);
                sb2.append("->");
            }
        }
        sb2.append(this.f34478a);
        sb2.append(kotlinx.serialization.json.internal.b.END_LIST);
        return sb2.toString();
    }

    public void tunnelProxy(HttpHost httpHost, boolean z10) {
        jf.a.notNull(httpHost, "Proxy host");
        jf.b.check(this.f34480c, "No tunnel unless connected");
        jf.b.notNull(this.f34481d, "No tunnel without proxy");
        HttpHost[] httpHostArr = this.f34481d;
        int length = httpHostArr.length;
        HttpHost[] httpHostArr2 = new HttpHost[length + 1];
        System.arraycopy(httpHostArr, 0, httpHostArr2, 0, httpHostArr.length);
        httpHostArr2[length] = httpHost;
        this.f34481d = httpHostArr2;
        this.f34484g = z10;
    }

    public void tunnelTarget(boolean z10) {
        jf.b.check(this.f34480c, "No tunnel unless connected");
        jf.b.notNull(this.f34481d, "No tunnel without proxy");
        this.f34482e = RouteInfo.TunnelType.TUNNELLED;
        this.f34484g = z10;
    }

    public b(a aVar) {
        this(aVar.getTargetHost(), aVar.getLocalAddress());
    }
}
