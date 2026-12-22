package androidx.compose.ui.text.platform.style;

import a4.j;
import a4.n;
import a4.o;
import android.graphics.Paint;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;
import androidx.compose.ui.graphics.c6;
import androidx.compose.ui.graphics.d5;
import androidx.compose.ui.graphics.d6;
import androidx.compose.ui.graphics.x0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class a extends CharacterStyle implements UpdateAppearance {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j f10652a;

    public a(@NotNull j jVar) {
        this.f10652a = jVar;
    }

    public final Paint.Cap a(int i10) {
        c6.a aVar = c6.Companion;
        return c6.m2378equalsimpl0(i10, aVar.m2382getButtKaPHkGw()) ? Paint.Cap.BUTT : c6.m2378equalsimpl0(i10, aVar.m2383getRoundKaPHkGw()) ? Paint.Cap.ROUND : c6.m2378equalsimpl0(i10, aVar.m2384getSquareKaPHkGw()) ? Paint.Cap.SQUARE : Paint.Cap.BUTT;
    }

    public final Paint.Join b(int i10) {
        d6.a aVar = d6.Companion;
        return d6.m2430equalsimpl0(i10, aVar.m2435getMiterLxFBmk8()) ? Paint.Join.MITER : d6.m2430equalsimpl0(i10, aVar.m2436getRoundLxFBmk8()) ? Paint.Join.ROUND : d6.m2430equalsimpl0(i10, aVar.m2434getBevelLxFBmk8()) ? Paint.Join.BEVEL : Paint.Join.MITER;
    }

    @NotNull
    public final j getDrawStyle() {
        return this.f10652a;
    }

    @Override // android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        if (textPaint != null) {
            j jVar = this.f10652a;
            if (Intrinsics.areEqual(jVar, n.INSTANCE)) {
                textPaint.setStyle(Paint.Style.FILL);
                return;
            }
            if (jVar instanceof o) {
                textPaint.setStyle(Paint.Style.STROKE);
                textPaint.setStrokeWidth(((o) this.f10652a).getWidth());
                textPaint.setStrokeMiter(((o) this.f10652a).getMiter());
                textPaint.setStrokeJoin(b(((o) this.f10652a).m62getJoinLxFBmk8()));
                textPaint.setStrokeCap(a(((o) this.f10652a).m61getCapKaPHkGw()));
                d5 pathEffect = ((o) this.f10652a).getPathEffect();
                textPaint.setPathEffect(pathEffect != null ? x0.asAndroidPathEffect(pathEffect) : null);
            }
        }
    }
}
