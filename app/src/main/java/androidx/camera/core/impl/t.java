package androidx.camera.core.impl;

import android.hardware.camera2.CaptureResult;
import androidx.camera.core.impl.utils.ExifData;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class t {
    public static CaptureResult a(u uVar) {
        return null;
    }

    public static void b(u uVar, ExifData.b bVar) {
        bVar.setFlashState(uVar.getFlashState());
    }
}
