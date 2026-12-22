package b4;

import java.util.List;
import kotlin.collections.f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    @NotNull
    public static final a Companion = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f16078a;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: getLongPress-5zf0vsI, reason: not valid java name */
        public final int m3825getLongPress5zf0vsI() {
            return d.INSTANCE.m3827getLongPress5zf0vsI();
        }

        /* JADX INFO: renamed from: getTextHandleMove-5zf0vsI, reason: not valid java name */
        public final int m3826getTextHandleMove5zf0vsI() {
            return d.INSTANCE.m3828getTextHandleMove5zf0vsI();
        }

        @NotNull
        public final List<b> values() {
            return f0.listOf((Object[]) new b[]{b.m3818boximpl(m3825getLongPress5zf0vsI()), b.m3818boximpl(m3826getTextHandleMove5zf0vsI())});
        }

        public a() {
        }
    }

    public /* synthetic */ b(int i10) {
        this.f16078a = i10;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ b m3818boximpl(int i10) {
        return new b(i10);
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m3820equalsimpl(int i10, Object obj) {
        return (obj instanceof b) && i10 == ((b) obj).m3824unboximpl();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m3821equalsimpl0(int i10, int i11) {
        return i10 == i11;
    }

    @NotNull
    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m3823toStringimpl(int i10) {
        a aVar = Companion;
        return m3821equalsimpl0(i10, aVar.m3825getLongPress5zf0vsI()) ? "LongPress" : m3821equalsimpl0(i10, aVar.m3826getTextHandleMove5zf0vsI()) ? "TextHandleMove" : "Invalid";
    }

    public boolean equals(Object obj) {
        return m3820equalsimpl(this.f16078a, obj);
    }

    public int hashCode() {
        return m3822hashCodeimpl(this.f16078a);
    }

    @NotNull
    public String toString() {
        return m3823toStringimpl(this.f16078a);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ int m3824unboximpl() {
        return this.f16078a;
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static int m3819constructorimpl(int i10) {
        return i10;
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m3822hashCodeimpl(int i10) {
        return i10;
    }
}
