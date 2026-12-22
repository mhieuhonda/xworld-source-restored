package com.vk.id.internal.ipc;

import android.content.ServiceConnection;
import java.util.concurrent.CountDownLatch;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class a {
    public static final int CONNECTION_STATE_CONNECTED = 1;
    public static final int CONNECTION_STATE_DISCONNECTED = 2;
    public static final int CONNECTION_STATE_UNKNOWN = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public CountDownLatch f23747a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ServiceConnection f23748b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f23749c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f23750d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final a f23751e;

    @NotNull
    public static final C0343a Companion = new C0343a(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.vk.id.internal.ipc.a$a, reason: collision with other inner class name */
    public static final class C0343a {
        public /* synthetic */ C0343a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C0343a() {
        }
    }

    public a(@NotNull CountDownLatch latch, @NotNull ServiceConnection connection) {
        Intrinsics.checkNotNullParameter(latch, "latch");
        Intrinsics.checkNotNullParameter(connection, "connection");
        this.f23747a = latch;
        this.f23748b = connection;
        this.f23751e = this;
    }

    @NotNull
    public final ServiceConnection getConnection() {
        return this.f23748b;
    }

    public final int getConnectionState() {
        return this.f23749c;
    }

    @NotNull
    public final CountDownLatch getLatch() {
        return this.f23747a;
    }

    @NotNull
    public final a getLock() {
        return this.f23751e;
    }

    public final Object getProvider() {
        return this.f23750d;
    }

    public final void setConnectionState(int i10) {
        this.f23749c = i10;
    }

    public final void setLatch(@NotNull CountDownLatch countDownLatch) {
        Intrinsics.checkNotNullParameter(countDownLatch, "<set-?>");
        this.f23747a = countDownLatch;
    }

    public final void setProvider(Object obj) {
        this.f23750d = obj;
    }
}
