package androidx.compose.material.ripple;

import java.util.LinkedHashMap;
import java.util.Map;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map f6723a = new LinkedHashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map f6724b = new LinkedHashMap();

    public final RippleHostView get(@NotNull AndroidRippleIndicationInstance androidRippleIndicationInstance) {
        return (RippleHostView) this.f6723a.get(androidRippleIndicationInstance);
    }

    public final void remove(@NotNull AndroidRippleIndicationInstance androidRippleIndicationInstance) {
        RippleHostView rippleHostView = (RippleHostView) this.f6723a.get(androidRippleIndicationInstance);
        if (rippleHostView != null) {
        }
        this.f6723a.remove(androidRippleIndicationInstance);
    }

    public final void set(@NotNull AndroidRippleIndicationInstance androidRippleIndicationInstance, @NotNull RippleHostView rippleHostView) {
        this.f6723a.put(androidRippleIndicationInstance, rippleHostView);
        this.f6724b.put(rippleHostView, androidRippleIndicationInstance);
    }

    public final AndroidRippleIndicationInstance get(@NotNull RippleHostView rippleHostView) {
        return (AndroidRippleIndicationInstance) this.f6724b.get(rippleHostView);
    }
}
