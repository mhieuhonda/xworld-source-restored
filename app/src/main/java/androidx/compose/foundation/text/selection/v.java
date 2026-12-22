package androidx.compose.foundation.text.selection;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.p0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class v {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f6386a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f6387b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final androidx.compose.ui.layout.s f6388c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f6389d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final l f6390e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Comparator f6391f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Map f6392g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final List f6393h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f6394i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f6395j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f6396k;

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Direction.values().length];
            try {
                iArr[Direction.BEFORE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Direction.ON.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Direction.AFTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public /* synthetic */ v(long j10, long j11, androidx.compose.ui.layout.s sVar, boolean z10, l lVar, Comparator comparator, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, j11, sVar, z10, lVar, comparator);
    }

    public final int a(int i10, Direction direction, Direction direction2) {
        if (i10 == -1) {
            int i11 = a.$EnumSwitchMapping$0[SelectionLayoutKt.resolve2dDirection(direction, direction2).ordinal()];
            if (i11 == 1) {
                return this.f6396k - 1;
            }
            if (i11 == 2) {
                return this.f6396k;
            }
            if (i11 != 3) {
                throw new NoWhenBranchMatchedException();
            }
        }
        return i10;
    }

    @NotNull
    public final k appendInfo(long j10, int i10, @NotNull Direction direction, @NotNull Direction direction2, int i11, @NotNull Direction direction3, @NotNull Direction direction4, int i12, @NotNull androidx.compose.ui.text.b0 b0Var) {
        this.f6396k += 2;
        k kVar = new k(j10, this.f6396k, i10, i11, i12, b0Var);
        this.f6394i = a(this.f6394i, direction, direction2);
        this.f6395j = a(this.f6395j, direction3, direction4);
        this.f6392g.put(Long.valueOf(j10), Integer.valueOf(this.f6393h.size()));
        this.f6393h.add(kVar);
        return kVar;
    }

    @NotNull
    public final u build() {
        int i10 = this.f6396k + 1;
        int size = this.f6393h.size();
        if (size == 0) {
            throw new IllegalStateException("SelectionLayout must not be empty.");
        }
        if (size == 1) {
            k kVar = (k) p0.single(this.f6393h);
            int i11 = this.f6394i;
            int i12 = i11 == -1 ? i10 : i11;
            int i13 = this.f6395j;
            return new z(this.f6389d, i12, i13 == -1 ? i10 : i13, this.f6390e, kVar);
        }
        Map map = this.f6392g;
        List list = this.f6393h;
        int i14 = this.f6394i;
        int i15 = i14 == -1 ? i10 : i14;
        int i16 = this.f6395j;
        return new MultiSelectionLayout(map, list, i15, i16 == -1 ? i10 : i16, this.f6389d, this.f6390e);
    }

    @NotNull
    public final androidx.compose.ui.layout.s getContainerCoordinates() {
        return this.f6388c;
    }

    /* JADX INFO: renamed from: getCurrentPosition-F1C5BW0, reason: not valid java name */
    public final long m1005getCurrentPositionF1C5BW0() {
        return this.f6386a;
    }

    /* JADX INFO: renamed from: getPreviousHandlePosition-F1C5BW0, reason: not valid java name */
    public final long m1006getPreviousHandlePositionF1C5BW0() {
        return this.f6387b;
    }

    public final l getPreviousSelection() {
        return this.f6390e;
    }

    @NotNull
    public final Comparator<Long> getSelectableIdOrderingComparator() {
        return this.f6391f;
    }

    public final boolean isStartHandle() {
        return this.f6389d;
    }

    public v(long j10, long j11, androidx.compose.ui.layout.s sVar, boolean z10, l lVar, Comparator comparator) {
        this.f6386a = j10;
        this.f6387b = j11;
        this.f6388c = sVar;
        this.f6389d = z10;
        this.f6390e = lVar;
        this.f6391f = comparator;
        this.f6392g = new LinkedHashMap();
        this.f6393h = new ArrayList();
        this.f6394i = -1;
        this.f6395j = -1;
        this.f6396k = -1;
    }
}
