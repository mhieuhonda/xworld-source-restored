package androidx.compose.foundation.draganddrop;

import a4.d;
import a4.f;
import a4.i;
import android.graphics.Picture;
import androidx.compose.ui.draw.CacheDrawScope;
import androidx.compose.ui.draw.j;
import androidx.compose.ui.graphics.h0;
import androidx.compose.ui.graphics.t1;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import o4.e;
import org.jetbrains.annotations.NotNull;
import z3.l;

/* JADX INFO: loaded from: classes.dex */
public final class CacheDrawScopeDragShadowCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Picture f4783a;

    @NotNull
    public final j cachePicture(@NotNull CacheDrawScope cacheDrawScope) {
        final Picture picture = new Picture();
        this.f4783a = picture;
        final int iM6916getWidthimpl = (int) l.m6916getWidthimpl(cacheDrawScope.m2217getSizeNHjbRc());
        final int iM6913getHeightimpl = (int) l.m6913getHeightimpl(cacheDrawScope.m2217getSizeNHjbRc());
        return cacheDrawScope.onDrawWithContent(new Function1<d, Unit>() { // from class: androidx.compose.foundation.draganddrop.CacheDrawScopeDragShadowCallback$cachePicture$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(d dVar) {
                invoke2(dVar);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull d dVar) {
                t1 t1VarCanvas = h0.Canvas(picture.beginRecording(iM6916getWidthimpl, iM6913getHeightimpl));
                LayoutDirection layoutDirection = dVar.getLayoutDirection();
                long jMo21getSizeNHjbRc = dVar.mo21getSizeNHjbRc();
                e density = dVar.getDrawContext().getDensity();
                LayoutDirection layoutDirection2 = dVar.getDrawContext().getLayoutDirection();
                t1 canvas = dVar.getDrawContext().getCanvas();
                long jMo39getSizeNHjbRc = dVar.getDrawContext().mo39getSizeNHjbRc();
                f drawContext = dVar.getDrawContext();
                drawContext.setDensity(dVar);
                drawContext.setLayoutDirection(layoutDirection);
                drawContext.setCanvas(t1VarCanvas);
                drawContext.mo40setSizeuvyYCjk(jMo21getSizeNHjbRc);
                t1VarCanvas.save();
                dVar.drawContent();
                t1VarCanvas.restore();
                f drawContext2 = dVar.getDrawContext();
                drawContext2.setDensity(density);
                drawContext2.setLayoutDirection(layoutDirection2);
                drawContext2.setCanvas(canvas);
                drawContext2.mo40setSizeuvyYCjk(jMo39getSizeNHjbRc);
                picture.endRecording();
                h0.getNativeCanvas(dVar.getDrawContext().getCanvas()).drawPicture(picture);
            }
        });
    }

    public final void drawDragShadow(@NotNull i iVar) {
        Picture picture = this.f4783a;
        if (picture == null) {
            throw new IllegalArgumentException("No cached drag shadow. Check if Modifier.cacheDragShadow(painter) was called.");
        }
        h0.getNativeCanvas(iVar.getDrawContext().getCanvas()).drawPicture(picture);
    }
}
