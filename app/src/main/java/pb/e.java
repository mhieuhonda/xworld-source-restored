package pb;

import java.lang.reflect.Field;
import java.util.ArrayList;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public abstract class e {
    public static final d a(BaseContinuationImpl baseContinuationImpl) {
        return (d) baseContinuationImpl.getClass().getAnnotation(d.class);
    }

    public static final int b(BaseContinuationImpl baseContinuationImpl) {
        try {
            Field declaredField = baseContinuationImpl.getClass().getDeclaredField("label");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(baseContinuationImpl);
            Integer num = obj instanceof Integer ? (Integer) obj : null;
            return (num != null ? num.intValue() : 0) - 1;
        } catch (Exception unused) {
            return -1;
        }
    }

    public static final int getNextLineNumber(@NotNull BaseContinuationImpl baseContinuationImpl) {
        int iB;
        Intrinsics.checkNotNullParameter(baseContinuationImpl, "<this>");
        d dVarA = a(baseContinuationImpl);
        if (dVarA != null && dVarA.v() >= 2 && (iB = b(baseContinuationImpl)) >= 0 && iB < dVarA.nl().length) {
            return dVarA.nl()[iB];
        }
        return -1;
    }

    public static final String[] getSpilledVariableFieldMapping(@NotNull BaseContinuationImpl baseContinuationImpl) {
        Intrinsics.checkNotNullParameter(baseContinuationImpl, "<this>");
        d dVarA = a(baseContinuationImpl);
        if (dVarA == null || dVarA.v() < 1) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        int iB = b(baseContinuationImpl);
        int[] iArrI = dVarA.i();
        int length = iArrI.length;
        for (int i10 = 0; i10 < length; i10++) {
            if (iArrI[i10] == iB) {
                arrayList.add(dVarA.s()[i10]);
                arrayList.add(dVarA.n()[i10]);
            }
        }
        return (String[]) arrayList.toArray(new String[0]);
    }

    public static final StackTraceElement getStackTraceElement(@NotNull BaseContinuationImpl baseContinuationImpl) {
        String strC;
        Intrinsics.checkNotNullParameter(baseContinuationImpl, "<this>");
        d dVarA = a(baseContinuationImpl);
        if (dVarA == null || dVarA.v() < 1) {
            return null;
        }
        int iB = b(baseContinuationImpl);
        int i10 = iB < 0 ? -1 : dVarA.l()[iB];
        String moduleName = g.INSTANCE.getModuleName(baseContinuationImpl);
        if (moduleName == null) {
            strC = dVarA.c();
        } else {
            strC = moduleName + '/' + dVarA.c();
        }
        return new StackTraceElement(strC, dVarA.m(), dVarA.f(), i10);
    }
}
