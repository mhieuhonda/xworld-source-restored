package o4;

import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class l {
    public static final int $stable = 0;

    @NotNull
    public static final a Companion = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f34037a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f34038b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f34039c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f34040d;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    public /* synthetic */ l(float f10, float f11, float f12, float f13, DefaultConstructorMarker defaultConstructorMarker) {
        this(f10, f11, f12, f13);
    }

    /* JADX INFO: renamed from: copy-a9UjIt4$default, reason: not valid java name */
    public static /* synthetic */ l m5674copya9UjIt4$default(l lVar, float f10, float f11, float f12, float f13, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f10 = lVar.f34037a;
        }
        if ((i10 & 2) != 0) {
            f11 = lVar.f34038b;
        }
        if ((i10 & 4) != 0) {
            f12 = lVar.f34039c;
        }
        if ((i10 & 8) != 0) {
            f13 = lVar.f34040d;
        }
        return lVar.m5683copya9UjIt4(f10, f11, f12, f13);
    }

    /* JADX INFO: renamed from: component1-D9Ej5fM, reason: not valid java name */
    public final float m5679component1D9Ej5fM() {
        return this.f34037a;
    }

    /* JADX INFO: renamed from: component2-D9Ej5fM, reason: not valid java name */
    public final float m5680component2D9Ej5fM() {
        return this.f34038b;
    }

    /* JADX INFO: renamed from: component3-D9Ej5fM, reason: not valid java name */
    public final float m5681component3D9Ej5fM() {
        return this.f34039c;
    }

    /* JADX INFO: renamed from: component4-D9Ej5fM, reason: not valid java name */
    public final float m5682component4D9Ej5fM() {
        return this.f34040d;
    }

    @NotNull
    /* JADX INFO: renamed from: copy-a9UjIt4, reason: not valid java name */
    public final l m5683copya9UjIt4(float f10, float f11, float f12, float f13) {
        return new l(f10, f11, f12, f13, null);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return i.m5607equalsimpl0(this.f34037a, lVar.f34037a) && i.m5607equalsimpl0(this.f34038b, lVar.f34038b) && i.m5607equalsimpl0(this.f34039c, lVar.f34039c) && i.m5607equalsimpl0(this.f34040d, lVar.f34040d);
    }

    /* JADX INFO: renamed from: getBottom-D9Ej5fM, reason: not valid java name */
    public final float m5684getBottomD9Ej5fM() {
        return this.f34040d;
    }

    /* JADX INFO: renamed from: getLeft-D9Ej5fM, reason: not valid java name */
    public final float m5685getLeftD9Ej5fM() {
        return this.f34037a;
    }

    /* JADX INFO: renamed from: getRight-D9Ej5fM, reason: not valid java name */
    public final float m5686getRightD9Ej5fM() {
        return this.f34039c;
    }

    /* JADX INFO: renamed from: getTop-D9Ej5fM, reason: not valid java name */
    public final float m5687getTopD9Ej5fM() {
        return this.f34038b;
    }

    public int hashCode() {
        return (((((i.m5608hashCodeimpl(this.f34037a) * 31) + i.m5608hashCodeimpl(this.f34038b)) * 31) + i.m5608hashCodeimpl(this.f34039c)) * 31) + i.m5608hashCodeimpl(this.f34040d);
    }

    @NotNull
    public String toString() {
        return "DpRect(left=" + ((Object) i.m5613toStringimpl(this.f34037a)) + ", top=" + ((Object) i.m5613toStringimpl(this.f34038b)) + ", right=" + ((Object) i.m5613toStringimpl(this.f34039c)) + ", bottom=" + ((Object) i.m5613toStringimpl(this.f34040d)) + ')';
    }

    public /* synthetic */ l(long j10, long j11, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, j11);
    }

    public l(float f10, float f11, float f12, float f13) {
        this.f34037a = f10;
        this.f34038b = f11;
        this.f34039c = f12;
        this.f34040d = f13;
    }

    public l(long j10, long j11) {
        this(k.m5663getXD9Ej5fM(j10), k.m5665getYD9Ej5fM(j10), i.m5602constructorimpl(k.m5663getXD9Ej5fM(j10) + m.m5700getWidthD9Ej5fM(j11)), i.m5602constructorimpl(k.m5665getYD9Ej5fM(j10) + m.m5698getHeightD9Ej5fM(j11)), null);
    }

    /* JADX INFO: renamed from: getBottom-D9Ej5fM$annotations, reason: not valid java name */
    public static /* synthetic */ void m5675getBottomD9Ej5fM$annotations() {
    }

    /* JADX INFO: renamed from: getLeft-D9Ej5fM$annotations, reason: not valid java name */
    public static /* synthetic */ void m5676getLeftD9Ej5fM$annotations() {
    }

    /* JADX INFO: renamed from: getRight-D9Ej5fM$annotations, reason: not valid java name */
    public static /* synthetic */ void m5677getRightD9Ej5fM$annotations() {
    }

    /* JADX INFO: renamed from: getTop-D9Ej5fM$annotations, reason: not valid java name */
    public static /* synthetic */ void m5678getTopD9Ej5fM$annotations() {
    }
}
