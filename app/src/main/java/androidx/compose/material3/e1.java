package androidx.compose.material3;

import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class e1 {

    @NotNull
    public static final a Companion = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f7415b = m1601constructorimpl(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f7416c = m1601constructorimpl(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f7417d = m1601constructorimpl(2);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f7418e = m1601constructorimpl(3);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f7419a;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: getCenter-ERTFSPs, reason: not valid java name */
        public final int m1607getCenterERTFSPs() {
            return e1.f7416c;
        }

        /* JADX INFO: renamed from: getEnd-ERTFSPs, reason: not valid java name */
        public final int m1608getEndERTFSPs() {
            return e1.f7417d;
        }

        /* JADX INFO: renamed from: getEndOverlay-ERTFSPs, reason: not valid java name */
        public final int m1609getEndOverlayERTFSPs() {
            return e1.f7418e;
        }

        /* JADX INFO: renamed from: getStart-ERTFSPs, reason: not valid java name */
        public final int m1610getStartERTFSPs() {
            return e1.f7415b;
        }

        public a() {
        }
    }

    public /* synthetic */ e1(int i10) {
        this.f7419a = i10;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ e1 m1600boximpl(int i10) {
        return new e1(i10);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static int m1601constructorimpl(int i10) {
        return i10;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m1602equalsimpl(int i10, Object obj) {
        return (obj instanceof e1) && i10 == ((e1) obj).m1606unboximpl();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m1603equalsimpl0(int i10, int i11) {
        return i10 == i11;
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m1604hashCodeimpl(int i10) {
        return i10;
    }

    @NotNull
    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m1605toStringimpl(int i10) {
        return m1603equalsimpl0(i10, f7415b) ? "FabPosition.Start" : m1603equalsimpl0(i10, f7416c) ? "FabPosition.Center" : m1603equalsimpl0(i10, f7417d) ? "FabPosition.End" : "FabPosition.EndOverlay";
    }

    public boolean equals(Object obj) {
        return m1602equalsimpl(this.f7419a, obj);
    }

    public int hashCode() {
        return m1604hashCodeimpl(this.f7419a);
    }

    @NotNull
    public String toString() {
        return m1605toStringimpl(this.f7419a);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ int m1606unboximpl() {
        return this.f7419a;
    }
}
