package androidx.window.layout;

import android.app.Activity;
import android.content.Context;
import androidx.window.extensions.layout.WindowLayoutComponent;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.flow.Flow;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public interface x {

    @NotNull
    public static final a Companion = a.f15716a;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ a f15716a = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final String f15717b = Reflection.getOrCreateKotlinClass(x.class).getSimpleName();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static y f15718c = n.INSTANCE;

        @NotNull
        public final x getOrCreate(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return f15718c.decorate(new WindowInfoTrackerImpl(f0.INSTANCE, windowBackend$window_release(context)));
        }

        public final void overrideDecorator(@NotNull y overridingDecorator) {
            Intrinsics.checkNotNullParameter(overridingDecorator, "overridingDecorator");
            f15718c = overridingDecorator;
        }

        public final void reset() {
            f15718c = n.INSTANCE;
        }

        @NotNull
        public final v windowBackend$window_release(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            p pVar = null;
            try {
                WindowLayoutComponent windowLayoutComponent = SafeWindowLayoutComponentProvider.INSTANCE.getWindowLayoutComponent();
                if (windowLayoutComponent != null) {
                    pVar = new p(windowLayoutComponent);
                }
            } catch (Throwable unused) {
            }
            return pVar == null ? t.Companion.getInstance(context) : pVar;
        }
    }

    @NotNull
    Flow<a0> windowLayoutInfo(@NotNull Activity activity);
}
