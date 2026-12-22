package androidx.compose.ui.draw;

import androidx.compose.ui.unit.LayoutDirection;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class CacheDrawScope implements o4.e {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public b f8459a = l.INSTANCE;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public j f8460b;

    @NotNull
    public final b getCacheParams$ui_release() {
        return this.f8459a;
    }

    @Override // o4.e
    public float getDensity() {
        return this.f8459a.getDensity().getDensity();
    }

    public final j getDrawResult$ui_release() {
        return this.f8460b;
    }

    @Override // o4.e, o4.o
    public float getFontScale() {
        return this.f8459a.getDensity().getFontScale();
    }

    @NotNull
    public final LayoutDirection getLayoutDirection() {
        return this.f8459a.getLayoutDirection();
    }

    /* JADX INFO: renamed from: getSize-NH-jbRc, reason: not valid java name */
    public final long m2217getSizeNHjbRc() {
        return this.f8459a.mo2216getSizeNHjbRc();
    }

    @NotNull
    public final j onDrawBehind(@NotNull final Function1<? super a4.i, Unit> function1) {
        return onDrawWithContent(new Function1<a4.d, Unit>() { // from class: androidx.compose.ui.draw.CacheDrawScope.onDrawBehind.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(a4.d dVar) {
                invoke2(dVar);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull a4.d dVar) {
                function1.invoke(dVar);
                dVar.drawContent();
            }
        });
    }

    @NotNull
    public final j onDrawWithContent(@NotNull Function1<? super a4.d, Unit> function1) {
        j jVar = new j(function1);
        this.f8460b = jVar;
        return jVar;
    }

    @Override // o4.e
    /* JADX INFO: renamed from: roundToPx--R2X_6o */
    public /* bridge */ /* synthetic */ int mo22roundToPxR2X_6o(long j10) {
        return o4.d.a(this, j10);
    }

    @Override // o4.e
    /* JADX INFO: renamed from: roundToPx-0680j_4 */
    public /* bridge */ /* synthetic */ int mo23roundToPx0680j_4(float f10) {
        return o4.d.b(this, f10);
    }

    public final void setCacheParams$ui_release(@NotNull b bVar) {
        this.f8459a = bVar;
    }

    public final void setDrawResult$ui_release(j jVar) {
        this.f8460b = jVar;
    }

    @Override // o4.e, o4.o
    /* JADX INFO: renamed from: toDp-GaN1DYA */
    public /* bridge */ /* synthetic */ float mo24toDpGaN1DYA(long j10) {
        return o4.n.a(this, j10);
    }

    @Override // o4.e
    /* JADX INFO: renamed from: toDp-u2uoSUM */
    public /* bridge */ /* synthetic */ float mo25toDpu2uoSUM(float f10) {
        return o4.d.d(this, f10);
    }

    @Override // o4.e
    /* JADX INFO: renamed from: toDpSize-k-rfVVM */
    public /* bridge */ /* synthetic */ long mo27toDpSizekrfVVM(long j10) {
        return o4.d.f(this, j10);
    }

    @Override // o4.e
    /* JADX INFO: renamed from: toPx--R2X_6o */
    public /* bridge */ /* synthetic */ float mo28toPxR2X_6o(long j10) {
        return o4.d.g(this, j10);
    }

    @Override // o4.e
    /* JADX INFO: renamed from: toPx-0680j_4 */
    public /* bridge */ /* synthetic */ float mo29toPx0680j_4(float f10) {
        return o4.d.h(this, f10);
    }

    @Override // o4.e
    @NotNull
    public /* bridge */ /* synthetic */ z3.h toRect(@NotNull o4.l lVar) {
        return o4.d.i(this, lVar);
    }

    @Override // o4.e
    /* JADX INFO: renamed from: toSize-XkaWNTQ */
    public /* bridge */ /* synthetic */ long mo30toSizeXkaWNTQ(long j10) {
        return o4.d.j(this, j10);
    }

    @Override // o4.e, o4.o
    /* JADX INFO: renamed from: toSp-0xMU5do */
    public /* bridge */ /* synthetic */ long mo31toSp0xMU5do(float f10) {
        return o4.n.b(this, f10);
    }

    @Override // o4.e
    /* JADX INFO: renamed from: toSp-kPz2Gy4 */
    public /* bridge */ /* synthetic */ long mo32toSpkPz2Gy4(float f10) {
        return o4.d.l(this, f10);
    }

    @Override // o4.e
    /* JADX INFO: renamed from: toDp-u2uoSUM */
    public /* bridge */ /* synthetic */ float mo26toDpu2uoSUM(int i10) {
        return o4.d.e(this, i10);
    }

    @Override // o4.e
    /* JADX INFO: renamed from: toSp-kPz2Gy4 */
    public /* bridge */ /* synthetic */ long mo33toSpkPz2Gy4(int i10) {
        return o4.d.m(this, i10);
    }
}
