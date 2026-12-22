package s5;

import androidx.lifecycle.m1;
import androidx.lifecycle.q1;
import androidx.lifecycle.s1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import t5.g;

/* JADX INFO: loaded from: classes3.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final s1 f45474a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final q1.c f45475b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a f45476c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final t5.e f45477d;

    public e(@NotNull s1 store, @NotNull q1.c factory, @NotNull a defaultExtras) {
        Intrinsics.checkNotNullParameter(store, "store");
        Intrinsics.checkNotNullParameter(factory, "factory");
        Intrinsics.checkNotNullParameter(defaultExtras, "defaultExtras");
        this.f45474a = store;
        this.f45475b = factory;
        this.f45476c = defaultExtras;
        this.f45477d = new t5.e();
    }

    public static /* synthetic */ m1 getViewModel$lifecycle_viewmodel_release$default(e eVar, kotlin.reflect.d dVar, String str, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str = g.INSTANCE.getDefaultKey$lifecycle_viewmodel_release(dVar);
        }
        return eVar.getViewModel$lifecycle_viewmodel_release(dVar, str);
    }

    @NotNull
    public final <T extends m1> T getViewModel$lifecycle_viewmodel_release(@NotNull kotlin.reflect.d modelClass, @NotNull String key) {
        T t10;
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        Intrinsics.checkNotNullParameter(key, "key");
        synchronized (this.f45477d) {
            try {
                t10 = (T) this.f45474a.get(key);
                if (modelClass.isInstance(t10)) {
                    if (this.f45475b instanceof q1.e) {
                        q1.e eVar = (q1.e) this.f45475b;
                        Intrinsics.checkNotNull(t10);
                        eVar.onRequery(t10);
                    }
                    Intrinsics.checkNotNull(t10, "null cannot be cast to non-null type T of androidx.lifecycle.viewmodel.ViewModelProviderImpl.getViewModel");
                } else {
                    c cVar = new c(this.f45476c);
                    cVar.set(q1.VIEW_MODEL_KEY, key);
                    t10 = (T) f.createViewModel(this.f45475b, modelClass, cVar);
                    this.f45474a.put(key, t10);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return t10;
    }
}
