package androidx.camera.core.processing;

import androidx.camera.core.x1;
import androidx.camera.core.z1;

/* JADX INFO: loaded from: classes.dex */
public class v implements x1.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final z1 f3325a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f3326b;

    public v(z1 z1Var, int i10) {
        this.f3325a = z1Var;
        this.f3326b = i10;
    }

    @Override // androidx.camera.core.x1.a
    public z1 getInputImage() {
        return this.f3325a;
    }

    @Override // androidx.camera.core.x1.a
    public int getOutputFormat() {
        return this.f3326b;
    }
}
