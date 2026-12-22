package b4;

import android.view.View;
import b4.b;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class c implements a {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f16079a;

    public c(@NotNull View view) {
        this.f16079a = view;
    }

    @Override // b4.a
    /* JADX INFO: renamed from: performHapticFeedback-CdsT49E */
    public void mo3817performHapticFeedbackCdsT49E(int i10) {
        b.a aVar = b.Companion;
        if (b.m3821equalsimpl0(i10, aVar.m3825getLongPress5zf0vsI())) {
            this.f16079a.performHapticFeedback(0);
        } else if (b.m3821equalsimpl0(i10, aVar.m3826getTextHandleMove5zf0vsI())) {
            this.f16079a.performHapticFeedback(9);
        }
    }
}
