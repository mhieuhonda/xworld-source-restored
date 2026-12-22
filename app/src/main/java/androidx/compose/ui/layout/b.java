package androidx.compose.ui.layout;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public interface b {

    public interface a {
        boolean getHasMoreContent();
    }

    /* JADX INFO: renamed from: androidx.compose.ui.layout.b$b, reason: collision with other inner class name */
    public static final class C0146b {

        @NotNull
        public static final a Companion = new a(null);

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final int f9363b = m2979constructorimpl(1);

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final int f9364c = m2979constructorimpl(2);

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final int f9365d = m2979constructorimpl(3);

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final int f9366e = m2979constructorimpl(4);

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final int f9367f = m2979constructorimpl(5);

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final int f9368g = m2979constructorimpl(6);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f9369a;

        /* JADX INFO: renamed from: androidx.compose.ui.layout.b$b$a */
        public static final class a {
            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* JADX INFO: renamed from: getAbove-hoxUOeE, reason: not valid java name */
            public final int m2985getAbovehoxUOeE() {
                return C0146b.f9367f;
            }

            /* JADX INFO: renamed from: getAfter-hoxUOeE, reason: not valid java name */
            public final int m2986getAfterhoxUOeE() {
                return C0146b.f9364c;
            }

            /* JADX INFO: renamed from: getBefore-hoxUOeE, reason: not valid java name */
            public final int m2987getBeforehoxUOeE() {
                return C0146b.f9363b;
            }

            /* JADX INFO: renamed from: getBelow-hoxUOeE, reason: not valid java name */
            public final int m2988getBelowhoxUOeE() {
                return C0146b.f9368g;
            }

            /* JADX INFO: renamed from: getLeft-hoxUOeE, reason: not valid java name */
            public final int m2989getLefthoxUOeE() {
                return C0146b.f9365d;
            }

            /* JADX INFO: renamed from: getRight-hoxUOeE, reason: not valid java name */
            public final int m2990getRighthoxUOeE() {
                return C0146b.f9366e;
            }

            public a() {
            }
        }

        public /* synthetic */ C0146b(int i10) {
            this.f9369a = i10;
        }

        /* JADX INFO: renamed from: box-impl, reason: not valid java name */
        public static final /* synthetic */ C0146b m2978boximpl(int i10) {
            return new C0146b(i10);
        }

        /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
        public static int m2979constructorimpl(int i10) {
            return i10;
        }

        /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
        public static boolean m2980equalsimpl(int i10, Object obj) {
            return (obj instanceof C0146b) && i10 == ((C0146b) obj).m2984unboximpl();
        }

        /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
        public static final boolean m2981equalsimpl0(int i10, int i11) {
            return i10 == i11;
        }

        /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
        public static int m2982hashCodeimpl(int i10) {
            return i10;
        }

        @NotNull
        /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
        public static String m2983toStringimpl(int i10) {
            return m2981equalsimpl0(i10, f9363b) ? "Before" : m2981equalsimpl0(i10, f9364c) ? "After" : m2981equalsimpl0(i10, f9365d) ? "Left" : m2981equalsimpl0(i10, f9366e) ? "Right" : m2981equalsimpl0(i10, f9367f) ? "Above" : m2981equalsimpl0(i10, f9368g) ? "Below" : "invalid LayoutDirection";
        }

        public boolean equals(Object obj) {
            return m2980equalsimpl(this.f9369a, obj);
        }

        public int hashCode() {
            return m2982hashCodeimpl(this.f9369a);
        }

        @NotNull
        public String toString() {
            return m2983toStringimpl(this.f9369a);
        }

        /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
        public final /* synthetic */ int m2984unboximpl() {
            return this.f9369a;
        }
    }

    /* JADX INFO: renamed from: layout-o7g1Pn8 */
    <T> T mo742layouto7g1Pn8(int i10, @NotNull Function1<? super a, ? extends T> function1);
}
