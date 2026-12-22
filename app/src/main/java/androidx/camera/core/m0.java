package androidx.camera.core;

import androidx.camera.core.impl.h1;
import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class m0 {

    public static final class a implements androidx.camera.core.impl.f1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final List f3117a;

        public a(List list) {
            if (list == null || list.isEmpty()) {
                throw new IllegalArgumentException("Cannot set an empty CaptureStage list.");
            }
            this.f3117a = DesugarCollections.unmodifiableList(new ArrayList(list));
        }

        @Override // androidx.camera.core.impl.f1
        public List<androidx.camera.core.impl.h1> getCaptureStages() {
            return this.f3117a;
        }
    }

    public static androidx.camera.core.impl.f1 a(androidx.camera.core.impl.h1... h1VarArr) {
        return new a(Arrays.asList(h1VarArr));
    }

    public static androidx.camera.core.impl.f1 singleDefaultCaptureBundle() {
        return a(new h1.a());
    }
}
