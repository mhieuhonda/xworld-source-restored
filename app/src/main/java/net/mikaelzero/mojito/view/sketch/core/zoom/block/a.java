package net.mikaelzero.mojito.view.sketch.core.zoom.block;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.HandlerThread;
import android.os.Looper;
import androidx.annotation.NonNull;
import java.util.concurrent.atomic.AtomicInteger;
import nd.e;
import net.mikaelzero.mojito.view.sketch.core.zoom.block.DecodeHandler;

/* JADX INFO: loaded from: classes7.dex */
public class a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final AtomicInteger f33771g = new AtomicInteger();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public InterfaceC0487a f33773b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public HandlerThread f33775d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public d f33776e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public DecodeHandler f33777f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f33772a = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public c f33774c = new c(Looper.getMainLooper(), this);

    /* JADX INFO: renamed from: net.mikaelzero.mojito.view.sketch.core.zoom.block.a$a, reason: collision with other inner class name */
    public interface InterfaceC0487a {
        @NonNull
        Context getContext();

        void onDecodeCompleted(@NonNull be.a aVar, @NonNull Bitmap bitmap, int i10);

        void onDecodeError(@NonNull be.a aVar, @NonNull DecodeHandler.DecodeErrorException decodeErrorException);

        void onInitCompleted(@NonNull String str, @NonNull be.c cVar);

        void onInitError(@NonNull String str, @NonNull Exception exc);
    }

    public a(@NonNull InterfaceC0487a interfaceC0487a) {
        this.f33773b = interfaceC0487a;
    }

    public final void a() {
        if (this.f33775d == null) {
            synchronized (this.f33772a) {
                try {
                    if (this.f33775d == null) {
                        AtomicInteger atomicInteger = f33771g;
                        if (atomicInteger.get() >= Integer.MAX_VALUE) {
                            atomicInteger.set(0);
                        }
                        HandlerThread handlerThread = new HandlerThread("ImageRegionDecodeThread" + atomicInteger.addAndGet(1));
                        this.f33775d = handlerThread;
                        handlerThread.start();
                        if (e.isLoggable(1048578)) {
                            e.d("BlockExecutor", "image region decode thread %s started", this.f33775d.getName());
                        }
                        this.f33777f = new DecodeHandler(this.f33775d.getLooper(), this);
                        this.f33776e = new d(this.f33775d.getLooper(), this);
                        this.f33774c.h();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    public void b() {
        d dVar = this.f33776e;
        if (dVar != null) {
            dVar.clean("recycleDecodeThread");
        }
        DecodeHandler decodeHandler = this.f33777f;
        if (decodeHandler != null) {
            decodeHandler.clean("recycleDecodeThread");
        }
        synchronized (this.f33772a) {
            try {
                HandlerThread handlerThread = this.f33775d;
                if (handlerThread != null) {
                    handlerThread.quitSafely();
                    if (e.isLoggable(1048578)) {
                        e.d("BlockExecutor", "image region decode thread %s quit", this.f33775d.getName());
                    }
                    this.f33775d = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void cleanDecode(@NonNull String str) {
        DecodeHandler decodeHandler = this.f33777f;
        if (decodeHandler != null) {
            decodeHandler.clean(str);
        }
    }

    public void recycle(@NonNull String str) {
        d dVar = this.f33776e;
        if (dVar != null) {
            dVar.clean(str);
        }
        DecodeHandler decodeHandler = this.f33777f;
        if (decodeHandler != null) {
            decodeHandler.clean(str);
        }
        b();
    }

    public void submitDecodeBlock(int i10, @NonNull be.a aVar) {
        a();
        DecodeHandler decodeHandler = this.f33777f;
        if (decodeHandler != null) {
            decodeHandler.postDecode(i10, aVar);
        }
    }

    public void submitInit(@NonNull String str, @NonNull yd.b bVar, boolean z10) {
        a();
        d dVar = this.f33776e;
        if (dVar != null) {
            dVar.b(str, z10, bVar.getKey(), bVar);
        }
    }
}
