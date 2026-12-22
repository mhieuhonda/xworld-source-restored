package androidx.camera.core;

import android.media.ImageReader;

/* JADX INFO: loaded from: classes.dex */
public abstract class b2 {
    public static androidx.camera.core.impl.h2 createIsolatedReader(int i10, int i11, int i12, int i13) {
        return new d(ImageReader.newInstance(i10, i11, i12, i13));
    }
}
