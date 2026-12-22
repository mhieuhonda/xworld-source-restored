package net.mikaelzero.mojito.view.sketch.core.zoom.block;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.annotation.NonNull;
import java.lang.ref.WeakReference;
import nd.e;

/* JADX INFO: loaded from: classes7.dex */
public class d extends Handler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public WeakReference f33795a;

    public static class a {
        public boolean correctImageOrientationDisabled;

        @NonNull
        public String imageUri;

        @NonNull
        public yd.b keyCounter;

        public a(@NonNull String str, boolean z10, @NonNull yd.b bVar) {
            this.imageUri = str;
            this.correctImageOrientationDisabled = z10;
            this.keyCounter = bVar;
        }
    }

    public d(Looper looper, net.mikaelzero.mojito.view.sketch.core.zoom.block.a aVar) {
        super(looper);
        this.f33795a = new WeakReference(aVar);
    }

    public final void a(net.mikaelzero.mojito.view.sketch.core.zoom.block.a aVar, String str, boolean z10, int i10, yd.b bVar) throws Throwable {
        if (aVar == null) {
            e.w("InitHandler", "weak reference break. key: %d, imageUri: %s", Integer.valueOf(i10), str);
            return;
        }
        int key = bVar.getKey();
        if (i10 != key) {
            e.w("InitHandler", "init key expired. before init. key: %d, newKey: %d, imageUri: %s", Integer.valueOf(i10), Integer.valueOf(key), str);
            return;
        }
        try {
            be.c cVarBuild = be.c.build(aVar.f33773b.getContext(), str, z10);
            if (!cVarBuild.isReady()) {
                aVar.f33774c.j(new Exception("decoder is null or not ready"), str, i10, bVar);
                return;
            }
            int key2 = bVar.getKey();
            if (i10 == key2) {
                aVar.f33774c.i(cVarBuild, str, i10, bVar);
            } else {
                e.w("InitHandler", "init key expired. after init. key: %d, newKey: %d, imageUri: %s", Integer.valueOf(i10), Integer.valueOf(key2), str);
                cVarBuild.recycle();
            }
        } catch (Exception e10) {
            e10.printStackTrace();
            aVar.f33774c.j(e10, str, i10, bVar);
        }
    }

    public void b(String str, boolean z10, int i10, yd.b bVar) {
        removeMessages(1002);
        Message messageObtainMessage = obtainMessage(1002);
        messageObtainMessage.arg1 = i10;
        messageObtainMessage.obj = new a(str, z10, bVar);
        messageObtainMessage.sendToTarget();
    }

    public void clean(String str) {
        if (e.isLoggable(1048578)) {
            e.d("InitHandler", "clean. %s", str);
        }
        removeMessages(1002);
    }

    @Override // android.os.Handler
    public void handleMessage(@NonNull Message message) throws Throwable {
        net.mikaelzero.mojito.view.sketch.core.zoom.block.a aVar = (net.mikaelzero.mojito.view.sketch.core.zoom.block.a) this.f33795a.get();
        if (aVar != null) {
            aVar.f33774c.a();
        }
        if (message.what == 1002) {
            a aVar2 = (a) message.obj;
            a(aVar, aVar2.imageUri, aVar2.correctImageOrientationDisabled, message.arg1, aVar2.keyCounter);
        }
        if (aVar != null) {
            aVar.f33774c.h();
        }
    }
}
