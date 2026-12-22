package tech.sud.a.a;

import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes8.dex */
public final class a implements Runnable {

    /* JADX INFO: renamed from: Suddo, reason: collision with root package name */
    public final /* synthetic */ e f46078Suddo;

    public a(e eVar) {
        this.f46078Suddo = eVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Thread.currentThread().setName("WebSocketWriteThread-" + Thread.currentThread().getId());
        while (true) {
            try {
                try {
                    if (Thread.interrupted()) {
                        break;
                    }
                    ByteBuffer byteBuffer = (ByteBuffer) this.f46078Suddo.f46081c.f47807Suddo.take();
                    this.f46078Suddo.f46083e.write(byteBuffer.array(), 0, byteBuffer.limit());
                    this.f46078Suddo.f46083e.flush();
                } catch (InterruptedException unused) {
                    for (ByteBuffer byteBuffer2 : this.f46078Suddo.f46081c.f47807Suddo) {
                        this.f46078Suddo.f46083e.write(byteBuffer2.array(), 0, byteBuffer2.limit());
                        this.f46078Suddo.f46083e.flush();
                    }
                }
            } catch (IOException e10) {
                e.a(this.f46078Suddo, e10);
                return;
            } finally {
                e.c(this.f46078Suddo);
                this.f46078Suddo.f46085g = null;
            }
        }
    }
}
