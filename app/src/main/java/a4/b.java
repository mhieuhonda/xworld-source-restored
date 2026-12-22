package a4;

import androidx.compose.ui.graphics.c5;
import androidx.compose.ui.graphics.t1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public abstract class b {

    public static final class a implements l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ f f149a;

        public a(f fVar) {
            this.f149a = fVar;
        }

        @Override // a4.l
        /* JADX INFO: renamed from: clipPath-mtrdD-E, reason: not valid java name */
        public void mo41clipPathmtrdDE(@NotNull c5 c5Var, int i10) {
            this.f149a.getCanvas().mo50clipPathmtrdDE(c5Var, i10);
        }

        @Override // a4.l
        /* JADX INFO: renamed from: clipRect-N_I0leg, reason: not valid java name */
        public void mo42clipRectN_I0leg(float f10, float f11, float f12, float f13, int i10) {
            this.f149a.getCanvas().mo51clipRectN_I0leg(f10, f11, f12, f13, i10);
        }

        @Override // a4.l
        /* JADX INFO: renamed from: getCenter-F1C5BW0, reason: not valid java name */
        public long mo43getCenterF1C5BW0() {
            return z3.m.m6926getCenteruvyYCjk(mo44getSizeNHjbRc());
        }

        @Override // a4.l
        /* JADX INFO: renamed from: getSize-NH-jbRc, reason: not valid java name */
        public long mo44getSizeNHjbRc() {
            return this.f149a.mo39getSizeNHjbRc();
        }

        @Override // a4.l
        public void inset(float f10, float f11, float f12, float f13) {
            t1 canvas = this.f149a.getCanvas();
            f fVar = this.f149a;
            long jSize = z3.m.Size(z3.l.m6916getWidthimpl(mo44getSizeNHjbRc()) - (f12 + f10), z3.l.m6913getHeightimpl(mo44getSizeNHjbRc()) - (f13 + f11));
            if (z3.l.m6916getWidthimpl(jSize) < 0.0f || z3.l.m6913getHeightimpl(jSize) < 0.0f) {
                throw new IllegalArgumentException("Width and height must be greater than or equal to zero");
            }
            fVar.mo40setSizeuvyYCjk(jSize);
            canvas.translate(f10, f11);
        }

        @Override // a4.l
        /* JADX INFO: renamed from: rotate-Uv8p0NA, reason: not valid java name */
        public void mo45rotateUv8p0NA(float f10, long j10) {
            t1 canvas = this.f149a.getCanvas();
            canvas.translate(z3.f.m6847getXimpl(j10), z3.f.m6848getYimpl(j10));
            canvas.rotate(f10);
            canvas.translate(-z3.f.m6847getXimpl(j10), -z3.f.m6848getYimpl(j10));
        }

        @Override // a4.l
        /* JADX INFO: renamed from: scale-0AR0LA0, reason: not valid java name */
        public void mo46scale0AR0LA0(float f10, float f11, long j10) {
            t1 canvas = this.f149a.getCanvas();
            canvas.translate(z3.f.m6847getXimpl(j10), z3.f.m6848getYimpl(j10));
            canvas.scale(f10, f11);
            canvas.translate(-z3.f.m6847getXimpl(j10), -z3.f.m6848getYimpl(j10));
        }

        @Override // a4.l
        /* JADX INFO: renamed from: transform-58bKbWc, reason: not valid java name */
        public void mo47transform58bKbWc(@NotNull float[] fArr) {
            this.f149a.getCanvas().mo53concat58bKbWc(fArr);
        }

        @Override // a4.l
        public void translate(float f10, float f11) {
            this.f149a.getCanvas().translate(f10, f11);
        }
    }

    public static final l a(f fVar) {
        return new a(fVar);
    }
}
