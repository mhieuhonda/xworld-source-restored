package androidx.compose.ui.graphics;

import android.graphics.Shader;
import androidx.compose.ui.graphics.b2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public abstract class v5 extends q1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Shader f8890b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f8891c;

    public v5() {
        super(null);
        this.f8891c = z3.l.Companion.m6924getUnspecifiedNHjbRc();
    }

    @Override // androidx.compose.ui.graphics.q1
    /* JADX INFO: renamed from: applyTo-Pq9zytI */
    public final void mo2297applyToPq9zytI(long j10, @NotNull z4 z4Var, float f10) {
        Shader shaderMo2467createShaderuvyYCjk = this.f8890b;
        if (shaderMo2467createShaderuvyYCjk == null || !z3.l.m6912equalsimpl0(this.f8891c, j10)) {
            if (z3.l.m6918isEmptyimpl(j10)) {
                shaderMo2467createShaderuvyYCjk = null;
                this.f8890b = null;
                this.f8891c = z3.l.Companion.m6924getUnspecifiedNHjbRc();
            } else {
                shaderMo2467createShaderuvyYCjk = mo2467createShaderuvyYCjk(j10);
                this.f8890b = shaderMo2467createShaderuvyYCjk;
                this.f8891c = j10;
            }
        }
        long jMo2713getColor0d7_KjU = z4Var.mo2713getColor0d7_KjU();
        b2.a aVar = b2.Companion;
        if (!b2.m2314equalsimpl0(jMo2713getColor0d7_KjU, aVar.m2339getBlack0d7_KjU())) {
            z4Var.mo2719setColor8_81llA(aVar.m2339getBlack0d7_KjU());
        }
        if (!Intrinsics.areEqual(z4Var.getShader(), shaderMo2467createShaderuvyYCjk)) {
            z4Var.setShader(shaderMo2467createShaderuvyYCjk);
        }
        if (z4Var.getAlpha() == f10) {
            return;
        }
        z4Var.setAlpha(f10);
    }

    @NotNull
    /* JADX INFO: renamed from: createShader-uvyYCjk */
    public abstract Shader mo2467createShaderuvyYCjk(long j10);
}
