package o4;

import androidx.compose.runtime.j3;
import androidx.compose.runtime.s1;

/* JADX INFO: loaded from: classes3.dex */
public abstract class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final s1 f34044a = j3.mutableStateOf$default(Boolean.FALSE, null, 2, null);

    public static final boolean getDisableNonLinearFontScalingInCompose() {
        return ((Boolean) f34044a.getValue()).booleanValue();
    }

    public static final void setDisableNonLinearFontScalingInCompose(boolean z10) {
        f34044a.setValue(Boolean.valueOf(z10));
    }

    public static /* synthetic */ void getDisableNonLinearFontScalingInCompose$annotations() {
    }
}
