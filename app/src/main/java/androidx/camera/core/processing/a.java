package androidx.camera.core.processing;

import androidx.camera.core.processing.t;
import androidx.concurrent.futures.CallbackToFutureAdapter;

/* JADX INFO: loaded from: classes.dex */
public final class a extends t.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f3173a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f3174b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final CallbackToFutureAdapter.a f3175c;

    public a(int i10, int i11, CallbackToFutureAdapter.a aVar) {
        this.f3173a = i10;
        this.f3174b = i11;
        if (aVar == null) {
            throw new NullPointerException("Null completer");
        }
        this.f3175c = aVar;
    }

    @Override // androidx.camera.core.processing.t.b
    public CallbackToFutureAdapter.a a() {
        return this.f3175c;
    }

    @Override // androidx.camera.core.processing.t.b
    public int b() {
        return this.f3173a;
    }

    @Override // androidx.camera.core.processing.t.b
    public int c() {
        return this.f3174b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof t.b) {
            t.b bVar = (t.b) obj;
            if (this.f3173a == bVar.b() && this.f3174b == bVar.c() && this.f3175c.equals(bVar.a())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((this.f3173a ^ 1000003) * 1000003) ^ this.f3174b) * 1000003) ^ this.f3175c.hashCode();
    }

    public String toString() {
        return "PendingSnapshot{jpegQuality=" + this.f3173a + ", rotationDegrees=" + this.f3174b + ", completer=" + this.f3175c + "}";
    }
}
