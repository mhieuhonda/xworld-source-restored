package kotlinx.serialization.json.internal;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class g implements CharSequence {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final char[] f32714a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f32715b;

    public g(@NotNull char[] buffer) {
        Intrinsics.checkNotNullParameter(buffer, "buffer");
        this.f32714a = buffer;
        this.f32715b = buffer.length;
    }

    @Override // java.lang.CharSequence
    public final /* bridge */ char charAt(int i10) {
        return get(i10);
    }

    public char get(int i10) {
        return this.f32714a[i10];
    }

    @NotNull
    public final char[] getBuffer$kotlinx_serialization_json() {
        return this.f32714a;
    }

    public int getLength() {
        return this.f32715b;
    }

    @Override // java.lang.CharSequence
    public final /* bridge */ int length() {
        return getLength();
    }

    public void setLength(int i10) {
        this.f32715b = i10;
    }

    @Override // java.lang.CharSequence
    @NotNull
    public CharSequence subSequence(int i10, int i11) {
        return kotlin.text.z.concatToString(this.f32714a, i10, Math.min(i11, length()));
    }

    @NotNull
    public final String substring(int i10, int i11) {
        return kotlin.text.z.concatToString(this.f32714a, i10, Math.min(i11, length()));
    }

    @Override // java.lang.CharSequence
    @NotNull
    public String toString() {
        return substring(0, length());
    }

    public final void trim(int i10) {
        setLength(Math.min(this.f32714a.length, i10));
    }
}
