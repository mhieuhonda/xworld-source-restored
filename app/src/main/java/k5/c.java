package k5;

import java.util.ArrayList;
import kotlin.collections.f0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f29997a = new ArrayList();

    public final void addListener(@NotNull b listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.f29997a.add(listener);
    }

    public final void onRelease() {
        for (int lastIndex = f0.getLastIndex(this.f29997a); -1 < lastIndex; lastIndex--) {
            ((b) this.f29997a.get(lastIndex)).onRelease();
        }
    }

    public final void removeListener(@NotNull b listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.f29997a.remove(listener);
    }
}
