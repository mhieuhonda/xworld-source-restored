package androidx.compose.ui.input.pointer;

import android.view.PointerIcon;
import androidx.core.view.a1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public abstract class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final u f9250a = new c(1000);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final u f9251b = new c(a1.TYPE_CROSSHAIR);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final u f9252c = new c(a1.TYPE_TEXT);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final u f9253d = new c(1002);

    @NotNull
    public static final u PointerIcon(@NotNull PointerIcon pointerIcon) {
        return new b(pointerIcon);
    }

    @NotNull
    public static final u getPointerIconCrosshair() {
        return f9251b;
    }

    @NotNull
    public static final u getPointerIconDefault() {
        return f9250a;
    }

    @NotNull
    public static final u getPointerIconHand() {
        return f9253d;
    }

    @NotNull
    public static final u getPointerIconText() {
        return f9252c;
    }

    @NotNull
    public static final u PointerIcon(int i10) {
        return new c(i10);
    }
}
