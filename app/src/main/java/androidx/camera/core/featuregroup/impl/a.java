package androidx.camera.core.featuregroup.impl;

import android.util.Size;
import android.view.Surface;
import androidx.camera.core.impl.DeferrableSurface;
import androidx.camera.core.impl.SessionConfig;
import androidx.camera.core.impl.b4;
import androidx.camera.core.p0;
import com.google.common.util.concurrent.ListenableFuture;
import kotlin.jvm.internal.Intrinsics;
import n2.n;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public interface a {

    @NotNull
    public static final b Companion = b.f2551a;

    @NotNull
    public static final a NO_OP_FEATURE_COMBINATION_QUERY = new C0018a();

    /* JADX INFO: renamed from: androidx.camera.core.featuregroup.impl.a$a, reason: collision with other inner class name */
    public static final class C0018a implements a {
        @Override // androidx.camera.core.featuregroup.impl.a
        public boolean isSupported(SessionConfig sessionConfig) {
            Intrinsics.checkNotNullParameter(sessionConfig, "sessionConfig");
            return false;
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ b f2551a = new b();

        /* JADX INFO: renamed from: androidx.camera.core.featuregroup.impl.a$b$a, reason: collision with other inner class name */
        public static final class C0019a extends DeferrableSurface {
            public C0019a(Size size, int i10) {
                super(size, i10);
            }

            @Override // androidx.camera.core.impl.DeferrableSurface
            public ListenableFuture<Surface> provideSurface() {
                ListenableFuture<Surface> listenableFutureImmediateFuture = n.immediateFuture(null);
                Intrinsics.checkNotNullExpressionValue(listenableFutureImmediateFuture, "immediateFuture(...)");
                return listenableFutureImmediateFuture;
            }
        }

        @NotNull
        public final SessionConfig.b createSessionConfigBuilder(@NotNull b4 b4Var, @NotNull Size resolution, @NotNull p0 dynamicRange) {
            Intrinsics.checkNotNullParameter(b4Var, "<this>");
            Intrinsics.checkNotNullParameter(resolution, "resolution");
            Intrinsics.checkNotNullParameter(dynamicRange, "dynamicRange");
            C0019a c0019a = new C0019a(resolution, b4Var.getInputFormat());
            Class<?> surfaceClass = UseCaseType.INSTANCE.getFeatureGroupUseCaseType(b4Var).getSurfaceClass();
            if (surfaceClass != null) {
                c0019a.setContainerClass(surfaceClass);
            }
            SessionConfig.b bVarAddSurface = SessionConfig.b.createFrom(b4Var, resolution).addSurface(c0019a, dynamicRange);
            Intrinsics.checkNotNullExpressionValue(bVarAddSurface, "addSurface(...)");
            return bVarAddSurface;
        }
    }

    boolean isSupported(@NotNull SessionConfig sessionConfig);
}
