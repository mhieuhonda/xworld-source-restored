package androidx.compose.ui.text.input;

import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class o0 {
    public static final int BUF_SIZE = 255;
    public static final int NOWHERE = -1;
    public static final int SURROUNDING_SIZE = 64;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f10562a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public t f10563b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f10564c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f10565d = -1;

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

    public o0(@NotNull String str) {
        this.f10562a = str;
    }

    public final char get(int i10) {
        t tVar = this.f10563b;
        if (tVar == null) {
            return this.f10562a.charAt(i10);
        }
        if (i10 < this.f10564c) {
            return this.f10562a.charAt(i10);
        }
        int length = tVar.length();
        int i11 = this.f10564c;
        return i10 < length + i11 ? tVar.get(i10 - i11) : this.f10562a.charAt(i10 - ((length - this.f10565d) + i11));
    }

    public final int getLength() {
        t tVar = this.f10563b;
        return tVar == null ? this.f10562a.length() : (this.f10562a.length() - (this.f10565d - this.f10564c)) + tVar.length();
    }

    @NotNull
    public final String getText() {
        return this.f10562a;
    }

    public final void replace(int i10, int i11, @NotNull String str) {
        if (i10 > i11) {
            throw new IllegalArgumentException(("start index must be less than or equal to end index: " + i10 + " > " + i11).toString());
        }
        if (i10 < 0) {
            throw new IllegalArgumentException(("start must be non-negative, but was " + i10).toString());
        }
        t tVar = this.f10563b;
        if (tVar != null) {
            int i12 = this.f10564c;
            int i13 = i10 - i12;
            int i14 = i11 - i12;
            if (i13 >= 0 && i14 <= tVar.length()) {
                tVar.replace(i13, i14, str);
                return;
            }
            this.f10562a = toString();
            this.f10563b = null;
            this.f10564c = -1;
            this.f10565d = -1;
            replace(i10, i11, str);
            return;
        }
        int iMax = Math.max(255, str.length() + 128);
        char[] cArr = new char[iMax];
        int iMin = Math.min(i10, 64);
        int iMin2 = Math.min(this.f10562a.length() - i11, 64);
        int i15 = i10 - iMin;
        v.toCharArray(this.f10562a, cArr, 0, i15, i10);
        int i16 = iMax - iMin2;
        int i17 = iMin2 + i11;
        v.toCharArray(this.f10562a, cArr, i16, i11, i17);
        u.a(str, cArr, iMin);
        this.f10563b = new t(cArr, iMin + str.length(), i16);
        this.f10564c = i15;
        this.f10565d = i17;
    }

    public final void setText(@NotNull String str) {
        this.f10562a = str;
    }

    @NotNull
    public String toString() {
        t tVar = this.f10563b;
        if (tVar == null) {
            return this.f10562a;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append((CharSequence) this.f10562a, 0, this.f10564c);
        tVar.append(sb2);
        String str = this.f10562a;
        sb2.append((CharSequence) str, this.f10565d, str.length());
        return sb2.toString();
    }
}
