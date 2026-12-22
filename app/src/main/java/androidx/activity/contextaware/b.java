package androidx.activity.contextaware;

import android.content.Context;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Set f542a = new CopyOnWriteArraySet();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile Context f543b;

    public final void addOnContextAvailableListener(@NotNull d listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        Context context = this.f543b;
        if (context != null) {
            listener.onContextAvailable(context);
        }
        this.f542a.add(listener);
    }

    public final void clearAvailableContext() {
        this.f543b = null;
    }

    public final void dispatchOnContextAvailable(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f543b = context;
        Iterator it = this.f542a.iterator();
        while (it.hasNext()) {
            ((d) it.next()).onContextAvailable(context);
        }
    }

    public final Context peekAvailableContext() {
        return this.f543b;
    }

    public final void removeOnContextAvailableListener(@NotNull d listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.f542a.remove(listener);
    }
}
