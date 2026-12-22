package androidx.compose.ui.graphics.vector;

import androidx.compose.ui.graphics.q1;
import androidx.compose.ui.graphics.vector.c;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public abstract class d {
    public static final Object a(ArrayList arrayList) {
        return arrayList.get(arrayList.size() - 1);
    }

    public static final Object b(ArrayList arrayList) {
        return arrayList.remove(arrayList.size() - 1);
    }

    public static final boolean c(ArrayList arrayList, Object obj) {
        return arrayList.add(obj);
    }

    @NotNull
    public static final c.a group(@NotNull c.a aVar, @NotNull String str, float f10, float f11, float f12, float f13, float f14, float f15, float f16, @NotNull List<? extends f> list, @NotNull Function1<? super c.a, Unit> function1) {
        aVar.addGroup(str, f10, f11, f12, f13, f14, f15, f16, list);
        function1.invoke(aVar);
        aVar.clearGroup();
        return aVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ c.a group$default(c.a aVar, String str, float f10, float f11, float f12, float f13, float f14, float f15, float f16, List list, Function1 function1, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = "";
        }
        String str2 = str;
        if ((i10 & 2) != 0) {
            f10 = 0.0f;
        }
        aVar.addGroup(str2, f10, (i10 & 4) != 0 ? 0.0f : f11, (i10 & 8) != 0 ? 0.0f : f12, (i10 & 16) != 0 ? 1.0f : f13, (i10 & 32) != 0 ? 1.0f : f14, (i10 & 64) != 0 ? 0.0f : f15, (i10 & 128) != 0 ? 0.0f : f16, (i10 & 256) != 0 ? o.getEmptyPath() : list);
        function1.invoke(aVar);
        aVar.clearGroup();
        return aVar;
    }

    @NotNull
    /* JADX INFO: renamed from: path-R_LF-3I, reason: not valid java name */
    public static final c.a m2790pathR_LF3I(@NotNull c.a aVar, @NotNull String str, q1 q1Var, float f10, q1 q1Var2, float f11, float f12, int i10, int i11, float f13, int i12, @NotNull Function1<? super e, Unit> function1) {
        e eVar = new e();
        function1.invoke(eVar);
        return c.a.m2788addPathoIyEayM$default(aVar, eVar.getNodes(), i12, str, q1Var, f10, q1Var2, f11, f12, i10, i11, f13, 0.0f, 0.0f, 0.0f, 14336, null);
    }

    /* JADX INFO: renamed from: path-R_LF-3I$default, reason: not valid java name */
    public static /* synthetic */ c.a m2791pathR_LF3I$default(c.a aVar, String str, q1 q1Var, float f10, q1 q1Var2, float f11, float f12, int i10, int i11, float f13, int i12, Function1 function1, int i13, Object obj) {
        String str2 = (i13 & 1) != 0 ? "" : str;
        q1 q1Var3 = (i13 & 2) != 0 ? null : q1Var;
        float f14 = (i13 & 4) != 0 ? 1.0f : f10;
        q1 q1Var4 = (i13 & 8) != 0 ? null : q1Var2;
        float f15 = (i13 & 16) != 0 ? 1.0f : f11;
        float f16 = (i13 & 32) != 0 ? 0.0f : f12;
        int defaultStrokeLineCap = (i13 & 64) != 0 ? o.getDefaultStrokeLineCap() : i10;
        int defaultStrokeLineJoin = (i13 & 128) != 0 ? o.getDefaultStrokeLineJoin() : i11;
        float f17 = (i13 & 256) != 0 ? 4.0f : f13;
        int defaultFillType = (i13 & 512) != 0 ? o.getDefaultFillType() : i12;
        e eVar = new e();
        function1.invoke(eVar);
        return c.a.m2788addPathoIyEayM$default(aVar, eVar.getNodes(), defaultFillType, str2, q1Var3, f14, q1Var4, f15, f16, defaultStrokeLineCap, defaultStrokeLineJoin, f17, 0.0f, 0.0f, 0.0f, 14336, null);
    }
}
