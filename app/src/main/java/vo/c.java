package vo;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import okhttp3.Call;
import okhttp3.Connection;
import okhttp3.EventListener;
import okhttp3.Handshake;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.Response;

/* JADX INFO: loaded from: classes8.dex */
public final class c extends EventListener {
    public long Sudbyte;
    public long Sudcase;

    /* JADX INFO: renamed from: Sudchar, reason: collision with root package name */
    public final EventListener f47223Sudchar;

    /* JADX INFO: renamed from: Suddo, reason: collision with root package name */
    public final b f47224Suddo = new b();
    public final e Sudfor;

    /* JADX INFO: renamed from: Sudif, reason: collision with root package name */
    public long f47225Sudif;
    public long Sudint;
    public long Sudnew;
    public long Sudtry;

    public c(e eVar, EventListener eventListener) {
        this.Sudfor = eVar == null ? new e() : eVar;
        this.f47223Sudchar = eventListener;
    }

    public final void Suddo(String str) {
        long millis = TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - this.f47225Sudif);
        b bVar = this.f47224Suddo;
        Locale.getDefault();
        bVar.Suddo("[" + millis + " ms] " + str);
    }

    @Override // okhttp3.EventListener
    public final void callEnd(Call call) {
        super.callEnd(call);
        Suddo("callEnd");
        e eVar = this.Sudfor;
        TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - this.f47225Sudif);
        eVar.getClass();
        EventListener eventListener = this.f47223Sudchar;
        if (eventListener != null) {
            eventListener.callEnd(call);
        }
    }

    @Override // okhttp3.EventListener
    public final void callFailed(Call call, IOException iOException) {
        super.callFailed(call, iOException);
        Suddo("callFailed: " + iOException);
        e eVar = this.Sudfor;
        TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - this.f47225Sudif);
        eVar.getClass();
        EventListener eventListener = this.f47223Sudchar;
        if (eventListener != null) {
            eventListener.callFailed(call, iOException);
        }
    }

    @Override // okhttp3.EventListener
    public final void callStart(Call call) {
        super.callStart(call);
        this.f47225Sudif = System.nanoTime();
        Suddo("callStart: ${call.request()}");
        EventListener eventListener = this.f47223Sudchar;
        if (eventListener != null) {
            eventListener.callStart(call);
        }
    }

    @Override // okhttp3.EventListener
    public final void connectEnd(Call call, InetSocketAddress inetSocketAddress, Proxy proxy, Protocol protocol) {
        super.connectEnd(call, inetSocketAddress, proxy, protocol);
        Suddo("connectEnd: " + protocol);
        this.Sudfor.f47229Sudif = TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - this.Sudnew);
        EventListener eventListener = this.f47223Sudchar;
        if (eventListener != null) {
            eventListener.connectEnd(call, inetSocketAddress, proxy, protocol);
        }
    }

    @Override // okhttp3.EventListener
    public final void connectFailed(Call call, InetSocketAddress inetSocketAddress, Proxy proxy, Protocol protocol, IOException iOException) {
        super.connectFailed(call, inetSocketAddress, proxy, protocol, iOException);
        Suddo("connectFailed: " + protocol + " " + iOException);
        this.Sudfor.f47229Sudif = TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - this.Sudnew);
        EventListener eventListener = this.f47223Sudchar;
        if (eventListener != null) {
            eventListener.connectFailed(call, inetSocketAddress, proxy, protocol, iOException);
        }
    }

    @Override // okhttp3.EventListener
    public final void connectStart(Call call, InetSocketAddress inetSocketAddress, Proxy proxy) {
        super.connectStart(call, inetSocketAddress, proxy);
        Suddo("connectStart: " + inetSocketAddress + " " + proxy);
        this.Sudnew = System.nanoTime();
        this.Sudfor.Sudbyte = false;
        EventListener eventListener = this.f47223Sudchar;
        if (eventListener != null) {
            eventListener.connectStart(call, inetSocketAddress, proxy);
        }
    }

    @Override // okhttp3.EventListener
    public final void connectionAcquired(Call call, Connection connection) {
        super.connectionAcquired(call, connection);
        Suddo("connectionAcquired: " + connection);
        EventListener eventListener = this.f47223Sudchar;
        if (eventListener != null) {
            eventListener.connectionAcquired(call, connection);
        }
    }

    @Override // okhttp3.EventListener
    public final void connectionReleased(Call call, Connection connection) {
        super.connectionReleased(call, connection);
        Suddo("connectionReleased");
        EventListener eventListener = this.f47223Sudchar;
        if (eventListener != null) {
            eventListener.connectionReleased(call, connection);
        }
    }

    @Override // okhttp3.EventListener
    public final void dnsEnd(Call call, String str, List list) {
        super.dnsEnd(call, str, list);
        Suddo("dnsEnd: " + list);
        this.Sudfor.f47228Suddo = TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - this.Sudint);
        EventListener eventListener = this.f47223Sudchar;
        if (eventListener != null) {
            eventListener.dnsEnd(call, str, list);
        }
    }

    @Override // okhttp3.EventListener
    public final void dnsStart(Call call, String str) {
        super.dnsStart(call, str);
        Suddo("dnsStart: $domainName" + str);
        this.Sudint = System.nanoTime();
        EventListener eventListener = this.f47223Sudchar;
        if (eventListener != null) {
            eventListener.dnsStart(call, str);
        }
    }

    @Override // okhttp3.EventListener
    public final void requestBodyEnd(Call call, long j10) {
        super.requestBodyEnd(call, j10);
        Suddo("requestBodyEnd: byteCount=" + j10);
        this.Sudfor.Sudint = TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - this.Sudbyte);
        EventListener eventListener = this.f47223Sudchar;
        if (eventListener != null) {
            eventListener.requestBodyEnd(call, j10);
        }
    }

    @Override // okhttp3.EventListener
    public final void requestBodyStart(Call call) {
        super.requestBodyStart(call);
        Suddo("requestBodyStart");
        EventListener eventListener = this.f47223Sudchar;
        if (eventListener != null) {
            eventListener.requestBodyStart(call);
        }
    }

    @Override // okhttp3.EventListener
    public final void requestHeadersEnd(Call call, Request request) {
        super.requestHeadersEnd(call, request);
        Suddo("requestHeadersEnd");
        this.Sudfor.Sudint = TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - this.Sudbyte);
        EventListener eventListener = this.f47223Sudchar;
        if (eventListener != null) {
            eventListener.requestHeadersEnd(call, request);
        }
    }

    @Override // okhttp3.EventListener
    public final void requestHeadersStart(Call call) {
        super.requestHeadersStart(call);
        Suddo("requestHeadersStart");
        this.Sudbyte = System.nanoTime();
        EventListener eventListener = this.f47223Sudchar;
        if (eventListener != null) {
            eventListener.requestHeadersStart(call);
        }
    }

    @Override // okhttp3.EventListener
    public final void responseBodyEnd(Call call, long j10) {
        super.responseBodyEnd(call, j10);
        Suddo("responseBodyEnd: byteCount=" + j10);
        e eVar = this.Sudfor;
        TimeUnit timeUnit = TimeUnit.NANOSECONDS;
        eVar.Sudnew = timeUnit.toMillis(System.nanoTime() - this.Sudcase);
        e eVar2 = this.Sudfor;
        eVar2.Sudtry = timeUnit.toMillis(this.Sudcase - (this.Sudbyte + eVar2.Sudint));
        EventListener eventListener = this.f47223Sudchar;
        if (eventListener != null) {
            eventListener.responseBodyEnd(call, j10);
        }
    }

    @Override // okhttp3.EventListener
    public final void responseBodyStart(Call call) {
        super.responseBodyStart(call);
        Suddo("responseBodyStart");
        if (this.Sudcase == 0) {
            this.Sudcase = System.nanoTime();
        }
        EventListener eventListener = this.f47223Sudchar;
        if (eventListener != null) {
            eventListener.responseBodyStart(call);
        }
    }

    @Override // okhttp3.EventListener
    public final void responseHeadersEnd(Call call, Response response) {
        super.responseHeadersEnd(call, response);
        Suddo("responseHeadersEnd: $response");
        this.Sudfor.Sudnew = TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - this.Sudcase);
        EventListener eventListener = this.f47223Sudchar;
        if (eventListener != null) {
            eventListener.responseHeadersEnd(call, response);
        }
    }

    @Override // okhttp3.EventListener
    public final void responseHeadersStart(Call call) {
        super.responseHeadersStart(call);
        Suddo("responseHeadersStart");
        this.Sudcase = System.nanoTime();
        EventListener eventListener = this.f47223Sudchar;
        if (eventListener != null) {
            eventListener.responseHeadersStart(call);
        }
    }

    @Override // okhttp3.EventListener
    public final void secureConnectEnd(Call call, Handshake handshake) {
        super.secureConnectEnd(call, handshake);
        Suddo("secureConnectEnd: " + handshake);
        this.Sudfor.Sudfor = TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - this.Sudtry);
        EventListener eventListener = this.f47223Sudchar;
        if (eventListener != null) {
            eventListener.secureConnectEnd(call, handshake);
        }
    }

    @Override // okhttp3.EventListener
    public final void secureConnectStart(Call call) {
        super.secureConnectStart(call);
        Suddo("secureConnectStart");
        this.Sudtry = System.nanoTime();
        EventListener eventListener = this.f47223Sudchar;
        if (eventListener != null) {
            eventListener.secureConnectStart(call);
        }
    }
}
