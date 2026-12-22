package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.f0;
import kotlin.reflect.jvm.internal.impl.descriptors.g0;
import kotlin.reflect.jvm.internal.impl.descriptors.h0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class k implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g0 f32146a;

    public k(@NotNull g0 packageFragmentProvider) {
        Intrinsics.checkNotNullParameter(packageFragmentProvider, "packageFragmentProvider");
        this.f32146a = packageFragmentProvider;
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.f
    public e findClassData(@NotNull kotlin.reflect.jvm.internal.impl.name.b classId) {
        e eVarFindClassData;
        Intrinsics.checkNotNullParameter(classId, "classId");
        g0 g0Var = this.f32146a;
        kotlin.reflect.jvm.internal.impl.name.c packageFqName = classId.getPackageFqName();
        Intrinsics.checkNotNullExpressionValue(packageFqName, "classId.packageFqName");
        for (f0 f0Var : h0.packageFragments(g0Var, packageFqName)) {
            if ((f0Var instanceof l) && (eVarFindClassData = ((l) f0Var).getClassDataFinder().findClassData(classId)) != null) {
                return eVarFindClassData;
            }
        }
        return null;
    }
}
