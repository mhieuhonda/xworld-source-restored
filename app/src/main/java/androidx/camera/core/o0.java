package androidx.camera.core;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class o0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public List f3132a;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public d0 f3133a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public androidx.lifecycle.a0 f3134b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public o3 f3135c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public n0 f3136d;

        public a(d0 d0Var, o3 o3Var, androidx.lifecycle.a0 a0Var) {
            this(d0Var, o3Var, n0.DEFAULT, a0Var);
        }

        public d0 getCameraSelector() {
            return this.f3133a;
        }

        public n0 getCompositionSettings() {
            return this.f3136d;
        }

        public androidx.lifecycle.a0 getLifecycleOwner() {
            return this.f3134b;
        }

        public o3 getUseCaseGroup() {
            return this.f3135c;
        }

        public a(d0 d0Var, o3 o3Var, n0 n0Var, androidx.lifecycle.a0 a0Var) {
            this.f3133a = d0Var;
            this.f3135c = o3Var;
            this.f3136d = n0Var;
            this.f3134b = a0Var;
        }
    }

    public o0(List<o> list) {
        this.f3132a = list;
    }

    public List<o> getCameras() {
        return this.f3132a;
    }
}
