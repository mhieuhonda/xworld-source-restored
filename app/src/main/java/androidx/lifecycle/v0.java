package androidx.lifecycle;

import androidx.lifecycle.Lifecycle;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class v0 implements w, AutoCloseable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f14263a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final t0 f14264b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f14265c;

    public v0(@NotNull String key, @NotNull t0 handle) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(handle, "handle");
        this.f14263a = key;
        this.f14264b = handle;
    }

    public final void attachToLifecycle(@NotNull d6.f registry, @NotNull Lifecycle lifecycle) {
        Intrinsics.checkNotNullParameter(registry, "registry");
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        if (this.f14265c) {
            throw new IllegalStateException("Already attached to lifecycleOwner");
        }
        this.f14265c = true;
        lifecycle.addObserver(this);
        registry.registerSavedStateProvider(this.f14263a, this.f14264b.savedStateProvider());
    }

    @Override // java.lang.AutoCloseable
    public void close() {
    }

    @NotNull
    public final t0 getHandle() {
        return this.f14264b;
    }

    public final boolean isAttached() {
        return this.f14265c;
    }

    @Override // androidx.lifecycle.w
    public void onStateChanged(@NotNull a0 source, @NotNull Lifecycle.Event event) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(event, "event");
        if (event == Lifecycle.Event.ON_DESTROY) {
            this.f14265c = false;
            source.getLifecycle().removeObserver(this);
        }
    }
}
