package androidx.compose.ui.input.pointer;

import android.view.MotionEvent;
import java.util.List;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class b0 {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f9161a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f9162b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final MotionEvent f9163c;

    public b0(long j10, @NotNull List<c0> list, @NotNull MotionEvent motionEvent) {
        this.f9161a = j10;
        this.f9162b = list;
        this.f9163c = motionEvent;
    }

    @NotNull
    public final MotionEvent getMotionEvent() {
        return this.f9163c;
    }

    @NotNull
    public final List<c0> getPointers() {
        return this.f9162b;
    }

    public final long getUptime() {
        return this.f9161a;
    }
}
