package com.tinder.scarlet.websocket.okhttp;

import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Request;
import okhttp3.WebSocket;
import okio.ByteString;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class f implements WebSocket {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public WebSocket f23607a;

    @Override // okhttp3.WebSocket
    public void cancel() {
        WebSocket webSocket = this.f23607a;
        if (webSocket != null) {
            webSocket.cancel();
            Unit unit = Unit.INSTANCE;
        }
    }

    @Override // okhttp3.WebSocket
    public boolean close(int i10, String str) {
        WebSocket webSocket = this.f23607a;
        if (webSocket != null) {
            return webSocket.close(i10, str);
        }
        return false;
    }

    public final void initiate(@NotNull WebSocket webSocket) {
        Intrinsics.checkNotNullParameter(webSocket, "webSocket");
        this.f23607a = webSocket;
    }

    @Override // okhttp3.WebSocket
    public /* bridge */ /* synthetic */ long queueSize() {
        return ((Number) m4368queueSize()).longValue();
    }

    @Override // okhttp3.WebSocket
    /* JADX INFO: renamed from: request, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ Request getOriginalRequest() {
        return (Request) request();
    }

    @Override // okhttp3.WebSocket
    public boolean send(@NotNull String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        WebSocket webSocket = this.f23607a;
        if (webSocket != null) {
            return webSocket.send(text);
        }
        return false;
    }

    public final void shutdown() {
        this.f23607a = null;
    }

    @NotNull
    /* JADX INFO: renamed from: queueSize, reason: collision with other method in class */
    public Void m4368queueSize() {
        throw new UnsupportedOperationException();
    }

    @NotNull
    public Void request() {
        throw new UnsupportedOperationException();
    }

    @Override // okhttp3.WebSocket
    public boolean send(@NotNull ByteString bytes) {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        WebSocket webSocket = this.f23607a;
        if (webSocket != null) {
            return webSocket.send(bytes);
        }
        return false;
    }
}
