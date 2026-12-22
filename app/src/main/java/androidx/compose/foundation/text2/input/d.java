package androidx.compose.foundation.text2.input;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class d implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g f6430a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final g f6431b;

    public d(@NotNull g gVar, @NotNull g gVar2) {
        this.f6430a = gVar;
        this.f6431b = gVar2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || d.class != obj.getClass()) {
            return false;
        }
        d dVar = (d) obj;
        return Intrinsics.areEqual(this.f6430a, dVar.f6430a) && Intrinsics.areEqual(this.f6431b, dVar.f6431b) && Intrinsics.areEqual(getKeyboardOptions(), dVar.getKeyboardOptions());
    }

    @Override // androidx.compose.foundation.text2.input.g
    public androidx.compose.foundation.text.k getKeyboardOptions() {
        androidx.compose.foundation.text.k keyboardOptions = this.f6431b.getKeyboardOptions();
        return keyboardOptions == null ? this.f6430a.getKeyboardOptions() : keyboardOptions;
    }

    public int hashCode() {
        int iHashCode = ((this.f6430a.hashCode() * 31) + this.f6431b.hashCode()) * 32;
        androidx.compose.foundation.text.k keyboardOptions = getKeyboardOptions();
        return iHashCode + (keyboardOptions != null ? keyboardOptions.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return this.f6430a + ".then(" + this.f6431b + ')';
    }

    @Override // androidx.compose.foundation.text2.input.g
    public void transformInput(@NotNull n nVar, @NotNull l lVar) {
        this.f6430a.transformInput(nVar, lVar);
        this.f6431b.transformInput(nVar, lVar);
    }
}
