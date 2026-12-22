package androidx.lifecycle;

import android.content.Context;
import androidx.lifecycle.p0;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\u000b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030\u00010\n0\tH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Landroidx/lifecycle/ProcessLifecycleInitializer;", "Lh6/b;", "Landroidx/lifecycle/a0;", "<init>", "()V", "Landroid/content/Context;", "context", "create", "(Landroid/content/Context;)Landroidx/lifecycle/a0;", "", "Ljava/lang/Class;", "dependencies", "()Ljava/util/List;", "lifecycle-process_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ProcessLifecycleInitializer implements h6.b {
    @Override // h6.b
    @NotNull
    public List<Class<? extends h6.b>> dependencies() {
        return kotlin.collections.f0.emptyList();
    }

    @Override // h6.b
    @NotNull
    public a0 create(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        h6.a aVar = h6.a.getInstance(context);
        Intrinsics.checkNotNullExpressionValue(aVar, "getInstance(...)");
        if (!aVar.isEagerlyInitialized(ProcessLifecycleInitializer.class)) {
            throw new IllegalStateException("ProcessLifecycleInitializer cannot be initialized lazily.\n               Please ensure that you have:\n               <meta-data\n                   android:name='androidx.lifecycle.ProcessLifecycleInitializer'\n                   android:value='androidx.startup' />\n               under InitializationProvider in your AndroidManifest.xml");
        }
        v.init(context);
        p0.b bVar = p0.Companion;
        bVar.init$lifecycle_process_release(context);
        return bVar.get();
    }
}
