package androidx.compose.ui.text;

import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class e {

    @NotNull
    public static final a Companion = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f10368b = a(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f10369c = a(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f10370a;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: getDefault-_3YsG6Y, reason: not valid java name */
        public final int m3340getDefault_3YsG6Y() {
            return e.f10368b;
        }

        /* JADX INFO: renamed from: getNone-_3YsG6Y, reason: not valid java name */
        public final int m3341getNone_3YsG6Y() {
            return e.f10369c;
        }

        public a() {
        }
    }

    public /* synthetic */ e(int i10) {
        this.f10370a = i10;
    }

    public static int a(int i10) {
        return i10;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ e m3334boximpl(int i10) {
        return new e(i10);
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m3335equalsimpl(int i10, Object obj) {
        return (obj instanceof e) && i10 == ((e) obj).m3339unboximpl();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m3336equalsimpl0(int i10, int i11) {
        return i10 == i11;
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m3337hashCodeimpl(int i10) {
        return i10;
    }

    @NotNull
    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m3338toStringimpl(int i10) {
        if (i10 == f10368b) {
            return "EmojiSupportMatch.Default";
        }
        if (i10 == f10369c) {
            return "EmojiSupportMatch.None";
        }
        return "Invalid(value=" + i10 + ')';
    }

    public boolean equals(Object obj) {
        return m3335equalsimpl(this.f10370a, obj);
    }

    public int hashCode() {
        return m3337hashCodeimpl(this.f10370a);
    }

    @NotNull
    public String toString() {
        return m3338toStringimpl(this.f10370a);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ int m3339unboximpl() {
        return this.f10370a;
    }
}
