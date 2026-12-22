package androidx.compose.material3;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class s1 implements Comparable {

    @NotNull
    public static final a Companion = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f7697b = a(1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f7698c = a(2);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f7699d = a(3);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f7700a;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: getListItemType-Z-LSjz4$material3_release, reason: not valid java name */
        public final int m1951getListItemTypeZLSjz4$material3_release(boolean z10, boolean z11, boolean z12) {
            return ((z10 && z11) || z12) ? m1953getThreeLineAlXitO8() : (z10 || z11) ? m1954getTwoLineAlXitO8() : m1952getOneLineAlXitO8();
        }

        /* JADX INFO: renamed from: getOneLine-AlXitO8, reason: not valid java name */
        public final int m1952getOneLineAlXitO8() {
            return s1.f7697b;
        }

        /* JADX INFO: renamed from: getThreeLine-AlXitO8, reason: not valid java name */
        public final int m1953getThreeLineAlXitO8() {
            return s1.f7699d;
        }

        /* JADX INFO: renamed from: getTwoLine-AlXitO8, reason: not valid java name */
        public final int m1954getTwoLineAlXitO8() {
            return s1.f7698c;
        }

        public a() {
        }
    }

    public /* synthetic */ s1(int i10) {
        this.f7700a = i10;
    }

    public static int a(int i10) {
        return i10;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ s1 m1943boximpl(int i10) {
        return new s1(i10);
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m1945equalsimpl(int i10, Object obj) {
        return (obj instanceof s1) && i10 == ((s1) obj).m1950unboximpl();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m1946equalsimpl0(int i10, int i11) {
        return i10 == i11;
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m1947hashCodeimpl(int i10) {
        return i10;
    }

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m1948toStringimpl(int i10) {
        return "ListItemType(lines=" + i10 + ')';
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return m1949compareToyh95HIg(((s1) obj).m1950unboximpl());
    }

    /* JADX INFO: renamed from: compareTo-yh95HIg, reason: not valid java name */
    public int m1949compareToyh95HIg(int i10) {
        return m1944compareToyh95HIg(this.f7700a, i10);
    }

    public boolean equals(Object obj) {
        return m1945equalsimpl(this.f7700a, obj);
    }

    public int hashCode() {
        return m1947hashCodeimpl(this.f7700a);
    }

    public String toString() {
        return m1948toStringimpl(this.f7700a);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ int m1950unboximpl() {
        return this.f7700a;
    }

    /* JADX INFO: renamed from: compareTo-yh95HIg, reason: not valid java name */
    public static int m1944compareToyh95HIg(int i10, int i11) {
        return Intrinsics.compare(i10, i11);
    }
}
