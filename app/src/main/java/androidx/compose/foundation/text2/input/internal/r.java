package androidx.compose.foundation.text2.input.internal;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class r implements CharSequence {
    public static final int BUF_SIZE = 255;
    public static final int NOWHERE = -1;
    public static final int SURROUNDING_SIZE = 64;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public CharSequence f6550a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public o f6551b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f6552c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f6553d = -1;

    @NotNull
    public static final a Companion = new a(null);
    public static final int $stable = 8;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    public r(@NotNull CharSequence charSequence) {
        this.f6550a = charSequence;
    }

    public static /* synthetic */ void replace$default(r rVar, int i10, int i11, CharSequence charSequence, int i12, int i13, int i14, Object obj) {
        if ((i14 & 8) != 0) {
            i12 = 0;
        }
        int i15 = i12;
        if ((i14 & 16) != 0) {
            i13 = charSequence.length();
        }
        rVar.replace(i10, i11, charSequence, i15, i13);
    }

    @Override // java.lang.CharSequence
    public final /* bridge */ char charAt(int i10) {
        return get(i10);
    }

    public final boolean contentEquals(@NotNull CharSequence charSequence) {
        return Intrinsics.areEqual(toString(), charSequence.toString());
    }

    public char get(int i10) {
        o oVar = this.f6551b;
        if (oVar == null) {
            return this.f6550a.charAt(i10);
        }
        if (i10 < this.f6552c) {
            return this.f6550a.charAt(i10);
        }
        int length = oVar.length();
        int i11 = this.f6552c;
        return i10 < length + i11 ? oVar.get(i10 - i11) : this.f6550a.charAt(i10 - ((length - this.f6553d) + i11));
    }

    public int getLength() {
        o oVar = this.f6551b;
        return oVar == null ? this.f6550a.length() : (this.f6550a.length() - (this.f6553d - this.f6552c)) + oVar.length();
    }

    @Override // java.lang.CharSequence
    public final /* bridge */ int length() {
        return getLength();
    }

    public final void replace(int i10, int i11, @NotNull CharSequence charSequence, int i12, int i13) {
        if (i10 > i11) {
            throw new IllegalArgumentException(("start=" + i10 + " > end=" + i11).toString());
        }
        if (i12 > i13) {
            throw new IllegalArgumentException(("textStart=" + i12 + " > textEnd=" + i13).toString());
        }
        if (i10 < 0) {
            throw new IllegalArgumentException(("start must be non-negative, but was " + i10).toString());
        }
        if (i12 < 0) {
            throw new IllegalArgumentException(("textStart must be non-negative, but was " + i12).toString());
        }
        o oVar = this.f6551b;
        int i14 = i13 - i12;
        if (oVar != null) {
            int i15 = this.f6552c;
            int i16 = i10 - i15;
            int i17 = i11 - i15;
            if (i16 >= 0 && i17 <= oVar.length()) {
                oVar.replace(i16, i17, charSequence, i12, i13);
                return;
            }
            this.f6550a = toString();
            this.f6551b = null;
            this.f6552c = -1;
            this.f6553d = -1;
            replace(i10, i11, charSequence, i12, i13);
            return;
        }
        int iMax = Math.max(255, i14 + 128);
        char[] cArr = new char[iMax];
        int iMin = Math.min(i10, 64);
        int iMin2 = Math.min(this.f6550a.length() - i11, 64);
        int i18 = i10 - iMin;
        b0.toCharArray(this.f6550a, cArr, 0, i18, i10);
        int i19 = iMax - iMin2;
        int i20 = iMin2 + i11;
        b0.toCharArray(this.f6550a, cArr, i19, i11, i20);
        b0.toCharArray(charSequence, cArr, iMin, i12, i13);
        this.f6551b = new o(cArr, iMin + i14, i19);
        this.f6552c = i18;
        this.f6553d = i20;
    }

    @Override // java.lang.CharSequence
    @NotNull
    public CharSequence subSequence(int i10, int i11) {
        return toString().subSequence(i10, i11);
    }

    @Override // java.lang.CharSequence
    @NotNull
    public String toString() {
        o oVar = this.f6551b;
        if (oVar == null) {
            return this.f6550a.toString();
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f6550a, 0, this.f6552c);
        oVar.append(sb2);
        CharSequence charSequence = this.f6550a;
        sb2.append(charSequence, this.f6553d, charSequence.length());
        return sb2.toString();
    }
}
