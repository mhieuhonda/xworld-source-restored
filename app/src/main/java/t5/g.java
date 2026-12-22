package t5;

import androidx.lifecycle.m1;
import androidx.lifecycle.q;
import androidx.lifecycle.q1;
import androidx.lifecycle.t1;
import java.util.Arrays;
import java.util.Collection;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import s5.a;

/* JADX INFO: loaded from: classes3.dex */
public final class g {

    @NotNull
    public static final g INSTANCE = new g();

    @NotNull
    public final q1.c createInitializerFactory$lifecycle_viewmodel_release(@NotNull Collection<? extends s5.d> initializers) {
        Intrinsics.checkNotNullParameter(initializers, "initializers");
        s5.d[] dVarArr = (s5.d[]) initializers.toArray(new s5.d[0]);
        return new s5.b((s5.d[]) Arrays.copyOf(dVarArr, dVarArr.length));
    }

    @NotNull
    public final <VM extends m1> VM createViewModelFromInitializers$lifecycle_viewmodel_release(@NotNull kotlin.reflect.d modelClass, @NotNull s5.a extras, @NotNull s5.d... initializers) {
        VM vm2;
        s5.d dVar;
        Function1<s5.a, m1> initializer$lifecycle_viewmodel_release;
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        Intrinsics.checkNotNullParameter(extras, "extras");
        Intrinsics.checkNotNullParameter(initializers, "initializers");
        int length = initializers.length;
        int i10 = 0;
        while (true) {
            vm2 = null;
            if (i10 >= length) {
                dVar = null;
                break;
            }
            dVar = initializers[i10];
            if (Intrinsics.areEqual(dVar.getClazz$lifecycle_viewmodel_release(), modelClass)) {
                break;
            }
            i10++;
        }
        if (dVar != null && (initializer$lifecycle_viewmodel_release = dVar.getInitializer$lifecycle_viewmodel_release()) != null) {
            vm2 = (VM) initializer$lifecycle_viewmodel_release.invoke(extras);
        }
        if (vm2 != null) {
            return vm2;
        }
        throw new IllegalArgumentException(("No initializer set for given class " + h.getCanonicalName(modelClass)).toString());
    }

    @NotNull
    public final s5.a getDefaultCreationExtras$lifecycle_viewmodel_release(@NotNull t1 owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        return owner instanceof q ? ((q) owner).getDefaultViewModelCreationExtras() : a.b.INSTANCE;
    }

    @NotNull
    public final q1.c getDefaultFactory$lifecycle_viewmodel_release(@NotNull t1 owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        return owner instanceof q ? ((q) owner).getDefaultViewModelProviderFactory() : c.INSTANCE;
    }

    @NotNull
    public final <T extends m1> String getDefaultKey$lifecycle_viewmodel_release(@NotNull kotlin.reflect.d modelClass) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        String canonicalName = h.getCanonicalName(modelClass);
        if (canonicalName == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        return "androidx.lifecycle.ViewModelProvider.DefaultKey:" + canonicalName;
    }

    @NotNull
    public final <VM extends m1> VM unsupportedCreateViewModel$lifecycle_viewmodel_release() {
        throw new UnsupportedOperationException("`Factory.create(String, CreationExtras)` is not implemented. You may need to override the method and provide a custom implementation. Note that using `Factory.create(String)` is not supported and considered an error.");
    }

    @NotNull
    public final q1.c createInitializerFactory$lifecycle_viewmodel_release(@NotNull s5.d... initializers) {
        Intrinsics.checkNotNullParameter(initializers, "initializers");
        return new s5.b((s5.d[]) Arrays.copyOf(initializers, initializers.length));
    }
}
