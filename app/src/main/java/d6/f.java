package d6;

import android.os.Bundle;
import d6.a;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e6.c f24030a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public a.b f24031b;

    public interface a {
        void onRecreated(@NotNull i iVar);
    }

    public interface b {
        @NotNull
        Bundle saveState();
    }

    public f(@NotNull e6.c impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        this.f24030a = impl;
    }

    public final Bundle consumeRestoredStateForKey(@NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.f24030a.consumeRestoredStateForKey(key);
    }

    public final b getSavedStateProvider(@NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.f24030a.getSavedStateProvider(key);
    }

    public final boolean isRestored() {
        return this.f24030a.isRestored();
    }

    public final void registerSavedStateProvider(@NotNull String key, @NotNull b provider) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.f24030a.registerSavedStateProvider(key, provider);
    }

    public final void runOnNextRecreation(@NotNull Class<? extends a> clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        if (!this.f24030a.isAllowingSavingState$savedstate_release()) {
            throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
        }
        a.b bVar = this.f24031b;
        if (bVar == null) {
            bVar = new a.b(this);
        }
        this.f24031b = bVar;
        try {
            clazz.getDeclaredConstructor(null);
            a.b bVar2 = this.f24031b;
            if (bVar2 != null) {
                String name = clazz.getName();
                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                bVar2.add(name);
            }
        } catch (NoSuchMethodException e10) {
            throw new IllegalArgumentException("Class " + clazz.getSimpleName() + " must have default constructor in order to be automatically recreated", e10);
        }
    }

    public final void unregisterSavedStateProvider(@NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.f24030a.unregisterSavedStateProvider(key);
    }
}
