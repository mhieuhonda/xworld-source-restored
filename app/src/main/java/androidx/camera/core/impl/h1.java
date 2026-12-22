package androidx.camera.core.impl;

import androidx.camera.core.impl.g1;

/* JADX INFO: loaded from: classes.dex */
public interface h1 {

    public static final class a implements h1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final g1 f2742a = new g1.a().build();

        @Override // androidx.camera.core.impl.h1
        public g1 getCaptureConfig() {
            return this.f2742a;
        }

        @Override // androidx.camera.core.impl.h1
        public int getId() {
            return 0;
        }
    }

    g1 getCaptureConfig();

    int getId();
}
