package androidx.compose.ui.draganddrop;

import a4.a;
import android.graphics.Canvas;
import android.graphics.Point;
import android.view.View;
import androidx.compose.ui.graphics.h0;
import androidx.compose.ui.graphics.t1;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import z3.l;

/* JADX INFO: loaded from: classes.dex */
public final class a extends View.DragShadowBuilder {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final o4.e f8449a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f8450b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Function1 f8451c;

    public /* synthetic */ a(o4.e eVar, long j10, Function1 function1, DefaultConstructorMarker defaultConstructorMarker) {
        this(eVar, j10, function1);
    }

    @Override // android.view.View.DragShadowBuilder
    public void onDrawShadow(@NotNull Canvas canvas) {
        a4.a aVar = new a4.a();
        o4.e eVar = this.f8449a;
        long j10 = this.f8450b;
        LayoutDirection layoutDirection = LayoutDirection.Ltr;
        t1 t1VarCanvas = h0.Canvas(canvas);
        Function1 function1 = this.f8451c;
        a.C0000a drawParams = aVar.getDrawParams();
        o4.e eVarComponent1 = drawParams.component1();
        LayoutDirection layoutDirectionComponent2 = drawParams.component2();
        t1 t1VarComponent3 = drawParams.component3();
        long jM35component4NHjbRc = drawParams.m35component4NHjbRc();
        a.C0000a drawParams2 = aVar.getDrawParams();
        drawParams2.setDensity(eVar);
        drawParams2.setLayoutDirection(layoutDirection);
        drawParams2.setCanvas(t1VarCanvas);
        drawParams2.m38setSizeuvyYCjk(j10);
        t1VarCanvas.save();
        function1.invoke(aVar);
        t1VarCanvas.restore();
        a.C0000a drawParams3 = aVar.getDrawParams();
        drawParams3.setDensity(eVarComponent1);
        drawParams3.setLayoutDirection(layoutDirectionComponent2);
        drawParams3.setCanvas(t1VarComponent3);
        drawParams3.m38setSizeuvyYCjk(jM35component4NHjbRc);
    }

    @Override // android.view.View.DragShadowBuilder
    public void onProvideShadowMetrics(@NotNull Point point, @NotNull Point point2) {
        o4.e eVar = this.f8449a;
        point.set(eVar.mo23roundToPx0680j_4(eVar.mo25toDpu2uoSUM(l.m6916getWidthimpl(this.f8450b))), eVar.mo23roundToPx0680j_4(eVar.mo25toDpu2uoSUM(l.m6913getHeightimpl(this.f8450b))));
        point2.set(point.x / 2, point.y / 2);
    }

    public a(o4.e eVar, long j10, Function1 function1) {
        this.f8449a = eVar;
        this.f8450b = j10;
        this.f8451c = function1;
    }
}
