package androidx.compose.ui.text.platform.style;

import android.graphics.Shader;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;
import androidx.compose.runtime.g3;
import androidx.compose.runtime.j3;
import androidx.compose.runtime.r3;
import androidx.compose.runtime.s1;
import androidx.compose.ui.graphics.v5;
import androidx.compose.ui.text.platform.i;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;
import z3.l;

/* JADX INFO: loaded from: classes3.dex */
public final class ShaderBrushSpan extends CharacterStyle implements UpdateAppearance {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final v5 f10648a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f10649b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final s1 f10650c = j3.mutableStateOf$default(l.m6904boximpl(l.Companion.m6924getUnspecifiedNHjbRc()), null, 2, null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final r3 f10651d = g3.derivedStateOf(new Function0<Shader>() { // from class: androidx.compose.ui.text.platform.style.ShaderBrushSpan$shaderState$1
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final Shader invoke() {
            if (this.this$0.m3569getSizeNHjbRc() == l.Companion.m6924getUnspecifiedNHjbRc() || l.m6918isEmptyimpl(this.this$0.m3569getSizeNHjbRc())) {
                return null;
            }
            return this.this$0.getShaderBrush().mo2467createShaderuvyYCjk(this.this$0.m3569getSizeNHjbRc());
        }
    });

    public ShaderBrushSpan(@NotNull v5 v5Var, float f10) {
        this.f10648a = v5Var;
        this.f10649b = f10;
    }

    public final float getAlpha() {
        return this.f10649b;
    }

    @NotNull
    public final v5 getShaderBrush() {
        return this.f10648a;
    }

    /* JADX INFO: renamed from: getSize-NH-jbRc, reason: not valid java name */
    public final long m3569getSizeNHjbRc() {
        return ((l) this.f10650c.getValue()).m6921unboximpl();
    }

    /* JADX INFO: renamed from: setSize-uvyYCjk, reason: not valid java name */
    public final void m3570setSizeuvyYCjk(long j10) {
        this.f10650c.setValue(l.m6904boximpl(j10));
    }

    @Override // android.text.style.CharacterStyle
    public void updateDrawState(@NotNull TextPaint textPaint) {
        i.setAlpha(textPaint, this.f10649b);
        textPaint.setShader((Shader) this.f10651d.getValue());
    }
}
