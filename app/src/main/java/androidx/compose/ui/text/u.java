package androidx.compose.ui.text;

import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class u {
    public static final int $stable = 0;

    @NotNull
    public static final a Companion = new a(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final u f10757c = new u();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f10758a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f10759b;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final u getDefault() {
            return u.f10757c;
        }

        public a() {
        }
    }

    public /* synthetic */ u(int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10);
    }

    public static /* synthetic */ void getIncludeFontPadding$annotations() {
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u)) {
            return false;
        }
        u uVar = (u) obj;
        return this.f10758a == uVar.f10758a && e.m3336equalsimpl0(this.f10759b, uVar.f10759b);
    }

    /* JADX INFO: renamed from: getEmojiSupportMatch-_3YsG6Y, reason: not valid java name */
    public final int m3778getEmojiSupportMatch_3YsG6Y() {
        return this.f10759b;
    }

    public final boolean getIncludeFontPadding() {
        return this.f10758a;
    }

    public int hashCode() {
        return (androidx.compose.animation.f.a(this.f10758a) * 31) + e.m3337hashCodeimpl(this.f10759b);
    }

    @NotNull
    public final u merge(u uVar) {
        return uVar == null ? this : uVar;
    }

    @NotNull
    public String toString() {
        return "PlatformParagraphStyle(includeFontPadding=" + this.f10758a + ", emojiSupportMatch=" + ((Object) e.m3338toStringimpl(this.f10759b)) + ')';
    }

    public /* synthetic */ u(int i10, boolean z10, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10, z10);
    }

    public u(boolean z10) {
        this.f10758a = z10;
        this.f10759b = e.Companion.m3340getDefault_3YsG6Y();
    }

    public /* synthetic */ u(boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? false : z10);
    }

    public /* synthetic */ u(int i10, boolean z10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? e.Companion.m3340getDefault_3YsG6Y() : i10, (i11 & 2) != 0 ? false : z10, (DefaultConstructorMarker) null);
    }

    public u(int i10, boolean z10) {
        this.f10758a = z10;
        this.f10759b = i10;
    }

    public u(int i10) {
        this.f10758a = false;
        this.f10759b = i10;
    }

    public /* synthetic */ u(int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? e.Companion.m3340getDefault_3YsG6Y() : i10, (DefaultConstructorMarker) null);
    }

    public u() {
        this(e.Companion.m3340getDefault_3YsG6Y(), false, (DefaultConstructorMarker) null);
    }
}
