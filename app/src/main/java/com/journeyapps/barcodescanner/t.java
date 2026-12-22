package com.journeyapps.barcodescanner;

import android.content.Context;
import android.view.OrientationEventListener;
import android.view.WindowManager;

/* JADX INFO: loaded from: classes5.dex */
public class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f19614a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public WindowManager f19615b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public OrientationEventListener f19616c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public s f19617d;

    public class a extends OrientationEventListener {
        public a(Context context, int i10) {
            super(context, i10);
        }

        @Override // android.view.OrientationEventListener
        public void onOrientationChanged(int i10) {
            int rotation;
            WindowManager windowManager = t.this.f19615b;
            s sVar = t.this.f19617d;
            if (t.this.f19615b == null || sVar == null || (rotation = windowManager.getDefaultDisplay().getRotation()) == t.this.f19614a) {
                return;
            }
            t.this.f19614a = rotation;
            sVar.onRotationChanged(rotation);
        }
    }

    public void listen(Context context, s sVar) {
        stop();
        Context applicationContext = context.getApplicationContext();
        this.f19617d = sVar;
        this.f19615b = (WindowManager) applicationContext.getSystemService("window");
        a aVar = new a(applicationContext, 3);
        this.f19616c = aVar;
        aVar.enable();
        this.f19614a = this.f19615b.getDefaultDisplay().getRotation();
    }

    public void stop() {
        OrientationEventListener orientationEventListener = this.f19616c;
        if (orientationEventListener != null) {
            orientationEventListener.disable();
        }
        this.f19616c = null;
        this.f19615b = null;
        this.f19617d = null;
    }
}
