package androidx.compose.ui.graphics;

import android.graphics.RenderEffect;
import android.os.Build;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public abstract class n5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public RenderEffect f8824a;

    public /* synthetic */ n5(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    @NotNull
    public final RenderEffect asAndroidRenderEffect() {
        RenderEffect renderEffect = this.f8824a;
        if (renderEffect != null) {
            return renderEffect;
        }
        RenderEffect renderEffectCreateRenderEffect = createRenderEffect();
        this.f8824a = renderEffectCreateRenderEffect;
        return renderEffectCreateRenderEffect;
    }

    @NotNull
    public abstract RenderEffect createRenderEffect();

    public boolean isSupported() {
        return Build.VERSION.SDK_INT >= 31;
    }

    public n5() {
    }
}
