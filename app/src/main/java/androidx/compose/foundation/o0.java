package androidx.compose.foundation;

import android.os.Build;
import android.view.View;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public interface o0 {

    @NotNull
    public static final a Companion = a.f5858a;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ a f5858a = new a();

        @NotNull
        public final o0 getForCurrentPlatform() {
            if (Magnifier_androidKt.isPlatformMagnifierSupported$default(0, 1, null)) {
                return Build.VERSION.SDK_INT == 28 ? p0.INSTANCE : q0.INSTANCE;
            }
            throw new UnsupportedOperationException("Magnifier is only supported on API level 28 and higher.");
        }
    }

    @NotNull
    /* JADX INFO: renamed from: create-nHHXs2Y, reason: not valid java name */
    n0 mo784createnHHXs2Y(@NotNull View view, boolean z10, long j10, float f10, float f11, boolean z11, @NotNull o4.e eVar, float f12);

    boolean getCanUpdateZoom();
}
