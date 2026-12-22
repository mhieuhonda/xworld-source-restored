package tech.sud.runtime.component.websocket;

import com.tapjoy.TJAdUnitConstants;
import java.nio.ByteBuffer;
import m0.g;
import tech.sud.a.a.e;
import tech.sud.runtime.component.h.f;

/* JADX INFO: loaded from: classes8.dex */
public class WebSocket {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f46402a = "SudNative WebSocket";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private a f46403b;

    /* JADX INFO: Access modifiers changed from: private */
    public static native void onbinarymessage(long j10, byte[] bArr);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void onclose(long j10, int i10, String str);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void onerror(long j10, String str);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void onopen(long j10);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void ontextmessage(long j10, String str);

    public void close() {
        f.c("SudNative WebSocket", TJAdUnitConstants.String.CLOSE);
        this.f46403b.g();
    }

    public void destroy() {
        this.f46403b.j();
    }

    public void open(String str, long j10) {
        f.c("SudNative WebSocket", "open uri:" + str + " cPtr:" + j10);
        try {
            a aVar = new a(str, j10);
            this.f46403b = aVar;
            aVar.f();
        } catch (Exception e10) {
            e10.printStackTrace();
            f.b("WebSocket", "cPtr:" + j10 + " open fail:", e10);
        }
    }

    public void send(String str) {
        this.f46403b.a(str);
    }

    public void send(byte[] bArr) {
        this.f46403b.a(bArr);
    }

    public static class a extends e {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private long f46404c;

        public a(String str, long j10) {
            super(new tech.sud.runtime.component.websocket.a(str));
            this.f46404c = j10;
        }

        @Override // tech.sud.a.a.e
        public void a(g gVar) {
            f.c("SudNative WebSocketClient", TJAdUnitConstants.String.ANIMATION_EVENT_ON_OPEN);
            synchronized (this) {
                try {
                    long j10 = this.f46404c;
                    if (j10 != 0) {
                        WebSocket.onopen(j10);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // tech.sud.a.a.e
        public void b(int i10, String str, boolean z10) {
            synchronized (this) {
                try {
                    long j10 = this.f46404c;
                    if (j10 != 0) {
                        WebSocket.onclose(j10, i10, str);
                    }
                    f.b("SudNative WebSocketClient", "J: WS: closed (code:" + i10 + "reason: " + str + ")");
                    this.f46404c = 0L;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // tech.sud.a.a.e
        public void c(String str) {
            synchronized (this) {
                try {
                    long j10 = this.f46404c;
                    if (j10 != 0) {
                        WebSocket.ontextmessage(j10, str);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        public void j() {
            f.c("SudNative WebSocketClient", "destroy:" + this.f46404c);
            synchronized (this) {
                this.f46404c = 0L;
            }
            g();
        }

        @Override // tech.sud.a.a.e
        public void a(ByteBuffer byteBuffer) {
            synchronized (this) {
                try {
                    long j10 = this.f46404c;
                    if (j10 != 0) {
                        WebSocket.onbinarymessage(j10, byteBuffer.array());
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // tech.sud.a.a.e
        public void a(Exception exc) {
            synchronized (this) {
                try {
                    if (exc != null) {
                        f.e("SudNative WebSocketClient", "J: WS: error (exception: " + exc.getMessage() + ")");
                        long j10 = this.f46404c;
                        if (j10 != 0) {
                            WebSocket.onerror(j10, exc.getMessage());
                        }
                    } else {
                        f.e("SudNative WebSocketClient", "J: WS: error (unknown reason)");
                        long j11 = this.f46404c;
                        if (j11 != 0) {
                            WebSocket.onerror(j11, "");
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }
}
