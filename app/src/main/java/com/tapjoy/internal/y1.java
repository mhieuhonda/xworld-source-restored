package com.tapjoy.internal;

/* JADX INFO: loaded from: classes6.dex */
public class y1 {
    public float a(int i10, int i11) {
        if (i11 <= 0 || i10 <= 0) {
            return 0.0f;
        }
        float f10 = i10 / i11;
        if (f10 > 1.0f) {
            return 1.0f;
        }
        return f10;
    }
}
