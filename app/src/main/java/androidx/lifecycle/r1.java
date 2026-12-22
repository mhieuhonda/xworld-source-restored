package androidx.lifecycle;

import androidx.lifecycle.q1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class r1 {
    static {
        q1.c.a aVar = q1.c.Companion;
    }

    public static m1 a(q1.c cVar, Class modelClass) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        return t5.g.INSTANCE.unsupportedCreateViewModel$lifecycle_viewmodel_release();
    }

    public static m1 b(q1.c cVar, Class modelClass, s5.a extras) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        Intrinsics.checkNotNullParameter(extras, "extras");
        return cVar.create(modelClass);
    }

    public static m1 c(q1.c cVar, kotlin.reflect.d modelClass, s5.a extras) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        Intrinsics.checkNotNullParameter(extras, "extras");
        return cVar.create(tb.a.getJavaClass(modelClass), extras);
    }

    public static q1.c d(s5.d... dVarArr) {
        return q1.c.Companion.from(dVarArr);
    }
}
