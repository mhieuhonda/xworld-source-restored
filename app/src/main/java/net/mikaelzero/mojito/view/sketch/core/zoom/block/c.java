package net.mikaelzero.mojito.view.sketch.core.zoom.block;

import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.annotation.NonNull;
import java.lang.ref.WeakReference;
import nd.e;
import net.mikaelzero.mojito.view.sketch.core.Sketch;
import net.mikaelzero.mojito.view.sketch.core.zoom.block.DecodeHandler;

/* JADX INFO: loaded from: classes7.dex */
public class c extends Handler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public od.a f33787a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public WeakReference f33788b;

    public static final class a {

        @NonNull
        public be.a block;

        @NonNull
        public DecodeHandler.DecodeErrorException exception;

        public a(be.a aVar, DecodeHandler.DecodeErrorException decodeErrorException) {
            this.block = aVar;
            this.exception = decodeErrorException;
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f33789a;

        @NonNull
        public Bitmap bitmap;

        @NonNull
        public be.a block;

        public b(Bitmap bitmap, be.a aVar, int i10) {
            this.bitmap = bitmap;
            this.block = aVar;
            this.f33789a = i10;
        }
    }

    /* JADX INFO: renamed from: net.mikaelzero.mojito.view.sketch.core.zoom.block.c$c, reason: collision with other inner class name */
    public static final class C0489c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f33790a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public yd.b f33791b;

        @NonNull
        public Exception exception;

        public C0489c(Exception exc, String str, yd.b bVar) {
            this.exception = exc;
            this.f33790a = str;
            this.f33791b = bVar;
        }
    }

    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f33792a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public be.c f33793b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public yd.b f33794c;

        public d(be.c cVar, String str, yd.b bVar) {
            this.f33793b = cVar;
            this.f33792a = str;
            this.f33794c = bVar;
        }
    }

    public c(Looper looper, net.mikaelzero.mojito.view.sketch.core.zoom.block.a aVar) {
        super(looper);
        this.f33788b = new WeakReference(aVar);
        this.f33787a = Sketch.with(aVar.f33773b.getContext()).getConfiguration().getBitmapPool();
    }

    public void a() {
        removeMessages(2001);
    }

    public final void b(int i10, be.a aVar, Bitmap bitmap, int i11) {
        net.mikaelzero.mojito.view.sketch.core.zoom.block.a aVar2 = (net.mikaelzero.mojito.view.sketch.core.zoom.block.a) this.f33788b.get();
        if (aVar2 == null) {
            e.w("CallbackHandler", "weak reference break. decodeCompleted. key: %d, block=%s", Integer.valueOf(i10), aVar.getInfo());
            od.b.freeBitmapToPoolForRegionDecoder(bitmap, this.f33787a);
        } else if (!aVar.isExpired(i10)) {
            aVar2.f33773b.onDecodeCompleted(aVar, bitmap, i11);
        } else {
            od.b.freeBitmapToPoolForRegionDecoder(bitmap, this.f33787a);
            aVar2.f33773b.onDecodeError(aVar, new DecodeHandler.DecodeErrorException(DecodeHandler.DecodeErrorException.CAUSE_CALLBACK_KEY_EXPIRED));
        }
    }

    public final void c(int i10, be.a aVar, DecodeHandler.DecodeErrorException decodeErrorException) {
        net.mikaelzero.mojito.view.sketch.core.zoom.block.a aVar2 = (net.mikaelzero.mojito.view.sketch.core.zoom.block.a) this.f33788b.get();
        if (aVar2 == null) {
            e.w("CallbackHandler", "weak reference break. decodeError. key: %d, block=%s", Integer.valueOf(i10), aVar.getInfo());
        } else {
            aVar2.f33773b.onDecodeError(aVar, decodeErrorException);
        }
    }

    public final void d(be.c cVar, String str, int i10, yd.b bVar) {
        net.mikaelzero.mojito.view.sketch.core.zoom.block.a aVar = (net.mikaelzero.mojito.view.sketch.core.zoom.block.a) this.f33788b.get();
        if (aVar == null) {
            e.w("CallbackHandler", "weak reference break. initCompleted. key: %d, imageUri: %s", Integer.valueOf(i10), cVar.getImageUri());
            cVar.recycle();
            return;
        }
        int key = bVar.getKey();
        if (i10 == key) {
            aVar.f33773b.onInitCompleted(str, cVar);
        } else {
            e.w("CallbackHandler", "init key expired. initCompleted. key: %d. newKey: %d, imageUri: %s", Integer.valueOf(i10), Integer.valueOf(key), cVar.getImageUri());
            cVar.recycle();
        }
    }

    public final void e(Exception exc, String str, int i10, yd.b bVar) {
        net.mikaelzero.mojito.view.sketch.core.zoom.block.a aVar = (net.mikaelzero.mojito.view.sketch.core.zoom.block.a) this.f33788b.get();
        if (aVar == null) {
            e.w("CallbackHandler", "weak reference break. initError. key: %d, imageUri: %s", Integer.valueOf(i10), str);
            return;
        }
        int key = bVar.getKey();
        if (i10 != key) {
            e.w("CallbackHandler", "key expire. initError. key: %d. newKey: %d, imageUri: %s", Integer.valueOf(i10), Integer.valueOf(key), str);
        } else {
            aVar.f33773b.onInitError(str, exc);
        }
    }

    public void f(int i10, be.a aVar, Bitmap bitmap, int i11) {
        Message messageObtainMessage = obtainMessage(2004);
        messageObtainMessage.arg1 = i10;
        messageObtainMessage.obj = new b(bitmap, aVar, i11);
        messageObtainMessage.sendToTarget();
    }

    public void g(int i10, be.a aVar, DecodeHandler.DecodeErrorException decodeErrorException) {
        Message messageObtainMessage = obtainMessage(2005);
        messageObtainMessage.arg1 = i10;
        messageObtainMessage.obj = new a(aVar, decodeErrorException);
        messageObtainMessage.sendToTarget();
    }

    public void h() {
        a();
        sendMessageDelayed(obtainMessage(2001), 30000L);
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        switch (message.what) {
            case 2001:
                k();
                break;
            case 2002:
                d dVar = (d) message.obj;
                d(dVar.f33793b, dVar.f33792a, message.arg1, dVar.f33794c);
                break;
            case 2003:
                C0489c c0489c = (C0489c) message.obj;
                e(c0489c.exception, c0489c.f33790a, message.arg1, c0489c.f33791b);
                break;
            case 2004:
                b bVar = (b) message.obj;
                b(message.arg1, bVar.block, bVar.bitmap, bVar.f33789a);
                break;
            case 2005:
                a aVar = (a) message.obj;
                c(message.arg1, aVar.block, aVar.exception);
                break;
        }
    }

    public void i(be.c cVar, String str, int i10, yd.b bVar) {
        Message messageObtainMessage = obtainMessage(2002);
        messageObtainMessage.arg1 = i10;
        messageObtainMessage.obj = new d(cVar, str, bVar);
        messageObtainMessage.sendToTarget();
    }

    public void j(Exception exc, String str, int i10, yd.b bVar) {
        Message messageObtainMessage = obtainMessage(2003);
        messageObtainMessage.arg1 = i10;
        messageObtainMessage.obj = new C0489c(exc, str, bVar);
        messageObtainMessage.sendToTarget();
    }

    public final void k() {
        net.mikaelzero.mojito.view.sketch.core.zoom.block.a aVar = (net.mikaelzero.mojito.view.sketch.core.zoom.block.a) this.f33788b.get();
        if (aVar != null) {
            aVar.b();
        }
    }
}
