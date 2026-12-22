package tech.sud.a.a;

import Sudthrow.Sudbyte;
import Sudthrow.Sudfor;
import Sudthrow.Sudnew;
import android.os.Build;
import androidx.core.view.a1;
import b0.a0;
import b0.m;
import c0.j;
import com.google.common.net.HttpHeaders;
import com.sensorsdata.analytics.android.sdk.data.adapter.DbParams;
import j$.util.DesugarCollections;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.net.Inet4Address;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.Socket;
import java.net.UnknownHostException;
import java.nio.ByteBuffer;
import java.nio.charset.CodingErrorAction;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLParameters;
import javax.net.ssl.SSLSocket;
import m0.g;
import tech.sud.runtime.component.h.f;

/* JADX INFO: loaded from: classes8.dex */
public abstract class e extends y0.c implements Runnable, y0.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f46079a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected tech.sud.runtime.component.websocket.a f46080b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private y0.e f46081c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Socket f46082d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private OutputStream f46083e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Proxy f46084f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Thread f46085g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Thread f46086h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private b1.a f46087i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Map<String, String> f46088j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private CountDownLatch f46089k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private CountDownLatch f46090l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f46091m;

    public e(tech.sud.runtime.component.websocket.a aVar) {
        b1.b bVar = new b1.b(Collections.EMPTY_LIST, Collections.singletonList(new r0.a()));
        this.f46079a = "SudNative WebSocketClient";
        this.f46080b = null;
        this.f46081c = null;
        this.f46082d = null;
        this.f46084f = Proxy.NO_PROXY;
        this.f46089k = new CountDownLatch(1);
        this.f46090l = new CountDownLatch(1);
        this.f46080b = aVar;
        this.f46087i = bVar;
        this.f46088j = null;
        this.f46091m = 15000;
        a(false);
        b(false);
        this.f46081c = new y0.e(this, bVar);
        f.c("SudNative WebSocketClient", "created WebSocketClient");
    }

    public static void c(e eVar) {
        eVar.getClass();
        try {
            Socket socket = eVar.f46082d;
            if (socket != null) {
                socket.close();
            }
        } catch (IOException e10) {
            eVar.a((y0.b) eVar, (Exception) e10);
        }
    }

    public final int Suddo() {
        int iE = this.f46080b.e();
        if (iE != -1) {
            return iE;
        }
        String strA = this.f46080b.a();
        if ("wss".equals(strA)) {
            return 443;
        }
        if ("ws".equals(strA)) {
            return 80;
        }
        throw new IllegalArgumentException("unknown scheme: " + strA);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void Sudif() throws Sudnew {
        String strC = this.f46080b.c();
        String strD = this.f46080b.d();
        if (strC == null || strC.length() == 0) {
            strC = "/";
        }
        if (strD != null) {
            strC = strC + '?' + strD;
        }
        int iSuddo = Suddo();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f46080b.b());
        sb2.append((iSuddo == 80 || iSuddo == 443) ? "" : m.Suddo(iSuddo, ":"));
        String string = sb2.toString();
        m0.d dVar = new m0.d();
        if (strC == null) {
            throw new IllegalArgumentException("http resource descriptor must not be null");
        }
        dVar.f33040Sudif = strC;
        dVar.f33041Suddo.put("Host", string);
        Map<String, String> map = this.f46088j;
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                dVar.f33041Suddo.put(entry.getKey(), entry.getValue());
            }
        }
        y0.e eVar = this.f46081c;
        b1.b bVar = eVar.Sudnew;
        bVar.getClass();
        dVar.f33041Suddo.put(HttpHeaders.UPGRADE, "websocket");
        dVar.f33041Suddo.put("Connection", HttpHeaders.UPGRADE);
        byte[] bArr = new byte[16];
        bVar.f16075Sudchar.nextBytes(bArr);
        dVar.f33041Suddo.put(HttpHeaders.SEC_WEBSOCKET_KEY, w0.a.Suddo(bArr));
        dVar.f33041Suddo.put(HttpHeaders.SEC_WEBSOCKET_VERSION, DbParams.GZIP_TRANSPORT_ENCRYPT);
        StringBuilder sb3 = new StringBuilder();
        ArrayList arrayList = bVar.Sudfor;
        int size = arrayList.size();
        int i10 = 0;
        int i11 = 0;
        while (i11 < size) {
            Object obj = arrayList.get(i11);
            i11++;
            ((k1.a) obj).getClass();
        }
        if (sb3.length() != 0) {
            dVar.f33041Suddo.put(HttpHeaders.SEC_WEBSOCKET_EXTENSIONS, sb3.toString());
        }
        StringBuilder sb4 = new StringBuilder();
        ArrayList arrayList2 = bVar.Sudnew;
        int size2 = arrayList2.size();
        while (i10 < size2) {
            Object obj2 = arrayList2.get(i10);
            i10++;
            ((r0.a) obj2).getClass();
        }
        if (sb4.length() != 0) {
            dVar.f33041Suddo.put(HttpHeaders.SEC_WEBSOCKET_PROTOCOL, sb4.toString());
        }
        eVar.Sudcase = dVar;
        String str = dVar.f33040Sudif;
        if (!y0.e.f47805Sudbreak && str == null) {
            throw new AssertionError();
        }
        try {
            eVar.f47808Sudif.a((y0.b) eVar, (m0.b) dVar);
            b1.b bVar2 = eVar.Sudnew;
            m0.d dVar2 = eVar.Sudcase;
            bVar2.getClass();
            StringBuilder sb5 = new StringBuilder(100);
            if (a0.a(dVar2)) {
                sb5.append("GET ");
                sb5.append(dVar2.f33040Sudif);
                sb5.append(" HTTP/1.1");
            } else {
                if (!(dVar2 instanceof g)) {
                    throw new IllegalArgumentException("unknown role");
                }
                sb5.append("HTTP/1.1 101 ");
                sb5.append(((m0.c) ((g) dVar2)).f33039Sudif);
            }
            sb5.append(he.f.LINE_SEPARATOR_WINDOWS);
            for (String str2 : DesugarCollections.unmodifiableSet(dVar2.f33041Suddo.keySet())) {
                String strSuddo = dVar2.Suddo(str2);
                sb5.append(str2);
                sb5.append(": ");
                sb5.append(strSuddo);
                sb5.append(he.f.LINE_SEPARATOR_WINDOWS);
            }
            sb5.append(he.f.LINE_SEPARATOR_WINDOWS);
            String string2 = sb5.toString();
            CodingErrorAction codingErrorAction = w0.b.f47234Suddo;
            try {
                byte[] bytes = string2.getBytes(org.apache.http.protocol.e.ASCII);
                ByteBuffer byteBufferAllocate = ByteBuffer.allocate(bytes.length);
                byteBufferAllocate.put(bytes);
                byteBufferAllocate.flip();
                eVar.Sudif(Collections.singletonList(byteBufferAllocate));
            } catch (UnsupportedEncodingException e10) {
                throw new RuntimeException(e10);
            }
        } catch (Sudfor unused) {
            throw new Sudnew("Handshake data rejected by client.");
        } catch (RuntimeException e11) {
            eVar.f47808Sudif.a(eVar, e11);
            throw new Sudnew("rejected because of" + e11);
        }
    }

    public void a(int i10, String str) {
    }

    public abstract void a(Exception exc);

    public abstract void a(ByteBuffer byteBuffer);

    public abstract void a(g gVar);

    public abstract void b(int i10, String str, boolean z10);

    public abstract void c(String str);

    public void f() {
        if (this.f46086h != null) {
            throw new IllegalStateException("WebSocketClient objects are not reuseable");
        }
        Thread thread = new Thread(this);
        this.f46086h = thread;
        thread.setName("WebSocketConnectReadThread-" + this.f46086h.getId());
        this.f46086h.start();
    }

    public void g() {
        if (this.f46085g != null) {
            this.f46081c.Suddo(1000, "", false);
        }
    }

    public boolean h() {
        return this.f46081c.Sudint == 5;
    }

    public boolean i() {
        return this.f46081c.Sudint == 4;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean z10;
        int i10;
        try {
            Socket socket = this.f46082d;
            if (socket == null) {
                this.f46082d = new Socket(this.f46084f);
                z10 = true;
            } else {
                if (socket.isClosed()) {
                    throw new IOException();
                }
                z10 = false;
            }
            this.f46082d.setTcpNoDelay(d());
            this.f46082d.setReuseAddress(e());
            if (!this.f46082d.isBound()) {
                f.c("SudNative WebSocketClient", "connect start host:" + this.f46080b.b() + " port:" + Suddo());
                InetAddress inetAddressB = b(this.f46080b.b());
                this.f46082d.connect(inetAddressB == null ? new InetSocketAddress(this.f46080b.b(), Suddo()) : new InetSocketAddress(inetAddressB, Suddo()), this.f46091m);
                f.c("SudNative WebSocketClient", "connect end host:" + this.f46080b.b() + " port:" + Suddo());
            }
            if (z10 && "wss".equals(this.f46080b.a())) {
                SSLContext sSLContext = SSLContext.getInstance("TLS");
                sSLContext.init(null, null, null);
                Socket socketCreateSocket = sSLContext.getSocketFactory().createSocket(this.f46082d, this.f46080b.b(), Suddo(), true);
                this.f46082d = socketCreateSocket;
                if (socketCreateSocket instanceof SSLSocket) {
                    SSLSocket sSLSocket = (SSLSocket) socketCreateSocket;
                    SSLParameters sSLParameters = sSLSocket.getSSLParameters();
                    if (Build.VERSION.SDK_INT >= 24) {
                        d.a();
                        sSLParameters.setServerNames(Collections.singletonList(c.a(this.f46080b.b())));
                    }
                    sSLSocket.setSSLParameters(sSLParameters);
                }
            }
            InputStream inputStream = this.f46082d.getInputStream();
            this.f46083e = this.f46082d.getOutputStream();
            Sudif();
            Thread thread = new Thread(new a(this));
            this.f46085g = thread;
            thread.start();
            byte[] bArr = new byte[16384];
            while (!i() && !h() && (i10 = inputStream.read(bArr)) != -1) {
                try {
                    this.f46081c.Suddo(ByteBuffer.wrap(bArr, 0, i10));
                } catch (IOException e10) {
                    if (e10 instanceof SSLException) {
                        a(e10);
                    }
                    y0.e eVar = this.f46081c;
                    if (eVar.Sudint == 1) {
                        eVar.Sudif(-1, "", true);
                    } else if (eVar.Sudfor) {
                        eVar.Sudif(eVar.Sudelse.intValue(), eVar.f47806Sudchar, eVar.Sudgoto.booleanValue());
                    } else {
                        eVar.Sudnew.getClass();
                        eVar.Sudnew.getClass();
                        eVar.Sudif(a1.TYPE_CELL, "", true);
                    }
                } catch (RuntimeException e11) {
                    a(e11);
                    this.f46081c.Sudif(a1.TYPE_CELL, e11.getMessage(), false);
                }
            }
            y0.e eVar2 = this.f46081c;
            if (eVar2.Sudint == 1) {
                eVar2.Sudif(-1, "", true);
            } else if (eVar2.Sudfor) {
                eVar2.Sudif(eVar2.Sudelse.intValue(), eVar2.f47806Sudchar, eVar2.Sudgoto.booleanValue());
            } else {
                eVar2.Sudnew.getClass();
                eVar2.Sudnew.getClass();
                eVar2.Sudif(a1.TYPE_CELL, "", true);
            }
            this.f46086h = null;
        } catch (Exception e12) {
            a(this.f46081c, e12);
            this.f46081c.Sudif(-1, e12.getMessage(), false);
        }
    }

    public void a(int i10, String str, boolean z10) {
    }

    public InetAddress b(String str) throws UnknownHostException {
        InetAddress[] allByName = InetAddress.getAllByName(str);
        String string = kotlinx.serialization.json.internal.b.NULL;
        InetAddress inetAddress = null;
        if (allByName != null && allByName.length > 0) {
            int i10 = 0;
            while (true) {
                if (i10 >= allByName.length) {
                    break;
                }
                InetAddress inetAddress2 = allByName[i10];
                if (i10 == 0) {
                    StringBuilder sb2 = new StringBuilder("getInetAddressPriorityIpv4 原本应该连接的第一位InetAddress:");
                    sb2.append(inetAddress2 == null ? kotlinx.serialization.json.internal.b.NULL : inetAddress2.toString());
                    f.c("SudNative WebSocketClient", sb2.toString());
                }
                if (inetAddress2 instanceof Inet4Address) {
                    inetAddress = inetAddress2;
                    break;
                }
                i10++;
            }
            if (inetAddress == null) {
                inetAddress = allByName[0];
            }
        }
        StringBuilder sb3 = new StringBuilder("getInetAddressPriorityIpv4 调整后连接的InetAddress:");
        if (inetAddress != null) {
            string = inetAddress.toString();
        }
        sb3.append(string);
        f.c("SudNative WebSocketClient", sb3.toString());
        return inetAddress;
    }

    public void a(String str) {
        y0.e eVar = this.f46081c;
        if (str != null) {
            b1.b bVar = eVar.Sudnew;
            boolean z10 = eVar.Sudtry == 1;
            bVar.getClass();
            j jVar = new j();
            CodingErrorAction codingErrorAction = w0.b.f47234Suddo;
            try {
                jVar.Sudfor = ByteBuffer.wrap(str.getBytes("UTF8"));
                jVar.Sudint = z10;
                try {
                    jVar.Suddo();
                    eVar.Suddo(Collections.singletonList(jVar));
                    return;
                } catch (Sudfor e10) {
                    throw new Sudbyte(e10);
                }
            } catch (UnsupportedEncodingException e11) {
                throw new RuntimeException(e11);
            }
        }
        eVar.getClass();
        throw new IllegalArgumentException("Cannot send 'null' data to a WebSocketImpl.");
    }

    @Override // y0.c
    public Collection<y0.b> c() {
        return Collections.singletonList(this.f46081c);
    }

    @Override // y0.d
    public void b(y0.b bVar, int i10, String str, boolean z10) {
        a(i10, str, z10);
    }

    public void a(byte[] bArr) {
        y0.e eVar = this.f46081c;
        eVar.getClass();
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        if (byteBufferWrap != null) {
            b1.b bVar = eVar.Sudnew;
            boolean z10 = eVar.Sudtry == 1;
            bVar.getClass();
            c0.d dVar = new c0.d();
            dVar.Sudfor = byteBufferWrap;
            dVar.Sudint = z10;
            eVar.Suddo(Collections.singletonList(dVar));
            return;
        }
        throw new IllegalArgumentException("Cannot send 'null' data to a WebSocketImpl.");
    }

    @Override // y0.d
    public final void a(y0.b bVar, String str) {
        c(str);
    }

    @Override // y0.d
    public final void a(y0.b bVar, ByteBuffer byteBuffer) {
        a(byteBuffer);
    }

    @Override // y0.d
    public final void a(y0.b bVar, m0.e eVar) {
        b();
        a((g) eVar);
        this.f46089k.countDown();
    }

    @Override // y0.d
    public final void a(y0.b bVar, int i10, String str, boolean z10) {
        a();
        Thread thread = this.f46085g;
        if (thread != null) {
            thread.interrupt();
        }
        b(i10, str, z10);
        this.f46089k.countDown();
        this.f46090l.countDown();
    }

    @Override // y0.d
    public final void a(y0.b bVar, Exception exc) {
        a(exc);
    }

    @Override // y0.d
    public final void a(y0.b bVar) {
    }

    @Override // y0.d
    public void a(y0.b bVar, int i10, String str) {
        a(i10, str);
    }

    @Override // y0.b
    public void a(c0.a aVar) {
        y0.e eVar = this.f46081c;
        eVar.getClass();
        eVar.Suddo(Collections.singletonList(aVar));
    }

    public static void a(e eVar, IOException iOException) {
        if (iOException instanceof SSLException) {
            eVar.a(iOException);
        }
        y0.e eVar2 = eVar.f46081c;
        if (eVar2.Sudint == 1) {
            eVar2.Sudif(-1, "", true);
        } else {
            if (eVar2.Sudfor) {
                eVar2.Sudif(eVar2.Sudelse.intValue(), eVar2.f47806Sudchar, eVar2.Sudgoto.booleanValue());
                return;
            }
            eVar2.Sudnew.getClass();
            eVar2.Sudnew.getClass();
            eVar2.Sudif(a1.TYPE_CELL, "", true);
        }
    }
}
