package androidx.compose.foundation.text2.input;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class j implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final char f6632a;

    public j(char c10) {
        this.f6632a = c10;
    }

    public static /* synthetic */ j copy$default(j jVar, char c10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            c10 = jVar.f6632a;
        }
        return jVar.copy(c10);
    }

    public final char component1() {
        return this.f6632a;
    }

    @NotNull
    public final j copy(char c10) {
        return new j(c10);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof j) && this.f6632a == ((j) obj).f6632a;
    }

    public final char getCharacter() {
        return this.f6632a;
    }

    public int hashCode() {
        return this.f6632a;
    }

    @NotNull
    public String toString() {
        return "MaskCodepointTransformation(character=" + this.f6632a + ')';
    }

    @Override // androidx.compose.foundation.text2.input.a
    public int transform(int i10, int i11) {
        return this.f6632a;
    }
}
