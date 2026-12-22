package androidx.camera.core.impl.utils;

import androidx.camera.core.impl.m3;
import androidx.camera.core.s0;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public abstract class x {
    public static s0 getModifiedFocusMeteringAction(m3 m3Var, s0 s0Var) {
        boolean z10;
        if (m3Var == null) {
            return s0Var;
        }
        s0.a aVar = new s0.a(s0Var);
        boolean z11 = true;
        if (s0Var.getMeteringPointsAf().isEmpty() || isOperationSupported(m3Var, 1, 2)) {
            z10 = false;
        } else {
            aVar.removePoints(1);
            z10 = true;
        }
        if (!s0Var.getMeteringPointsAe().isEmpty() && !isOperationSupported(m3Var, 3)) {
            aVar.removePoints(2);
            z10 = true;
        }
        if (s0Var.getMeteringPointsAwb().isEmpty() || isOperationSupported(m3Var, 4)) {
            z11 = z10;
        } else {
            aVar.removePoints(4);
        }
        if (!z11) {
            return s0Var;
        }
        s0 s0VarBuild = aVar.build();
        if (s0VarBuild.getMeteringPointsAf().isEmpty() && s0VarBuild.getMeteringPointsAe().isEmpty() && s0VarBuild.getMeteringPointsAwb().isEmpty()) {
            return null;
        }
        return aVar.build();
    }

    public static boolean isOperationSupported(m3 m3Var, int... iArr) {
        if (m3Var == null) {
            return true;
        }
        ArrayList arrayList = new ArrayList(iArr.length);
        for (int i10 : iArr) {
            arrayList.add(Integer.valueOf(i10));
        }
        return m3Var.a().containsAll(arrayList);
    }
}
