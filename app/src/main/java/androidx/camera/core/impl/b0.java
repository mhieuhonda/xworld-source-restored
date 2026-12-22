package androidx.camera.core.impl;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public interface b0 {
    public static final b0 EMPTY = new b0() { // from class: androidx.camera.core.impl.z
        @Override // androidx.camera.core.impl.b0
        public final y getConfig(androidx.camera.core.y yVar, Context context) {
            return a0.a(yVar, context);
        }
    };

    y getConfig(androidx.camera.core.y yVar, Context context);
}
