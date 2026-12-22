package com.tapjoy.internal;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import com.tapjoy.internal.d8;

/* JADX INFO: loaded from: classes6.dex */
public final class i8 implements d8.a {
    @NonNull
    public Bitmap a(int i10, int i11, Bitmap.Config config) {
        return Bitmap.createBitmap(i10, i11, config);
    }

    public int[] b(int i10) {
        return new int[i10];
    }

    public byte[] a(int i10) {
        return new byte[i10];
    }
}
