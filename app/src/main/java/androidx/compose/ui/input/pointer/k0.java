package androidx.compose.ui.input.pointer;

import android.os.SystemClock;
import android.view.MotionEvent;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public abstract class k0 {
    public static final void a(q qVar, long j10, Function1 function1, boolean z10) {
        MotionEvent motionEvent$ui_release = qVar.getMotionEvent$ui_release();
        if (motionEvent$ui_release == null) {
            throw new IllegalArgumentException("The PointerEvent receiver cannot have a null MotionEvent.");
        }
        int action = motionEvent$ui_release.getAction();
        if (z10) {
            motionEvent$ui_release.setAction(3);
        }
        motionEvent$ui_release.offsetLocation(-z3.f.m6847getXimpl(j10), -z3.f.m6848getYimpl(j10));
        function1.invoke(motionEvent$ui_release);
        motionEvent$ui_release.offsetLocation(z3.f.m6847getXimpl(j10), z3.f.m6848getYimpl(j10));
        motionEvent$ui_release.setAction(action);
    }

    public static final void emptyCancelMotionEventScope(long j10, @NotNull Function1<? super MotionEvent, Unit> function1) {
        MotionEvent motionEventObtain = MotionEvent.obtain(j10, j10, 3, 0.0f, 0.0f, 0);
        motionEventObtain.setSource(0);
        function1.invoke(motionEventObtain);
        motionEventObtain.recycle();
    }

    public static /* synthetic */ void emptyCancelMotionEventScope$default(long j10, Function1 function1, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            j10 = SystemClock.uptimeMillis();
        }
        emptyCancelMotionEventScope(j10, function1);
    }

    /* JADX INFO: renamed from: toCancelMotionEventScope-d-4ec7I, reason: not valid java name */
    public static final void m2858toCancelMotionEventScoped4ec7I(@NotNull q qVar, long j10, @NotNull Function1<? super MotionEvent, Unit> function1) {
        a(qVar, j10, function1, true);
    }

    /* JADX INFO: renamed from: toMotionEventScope-d-4ec7I, reason: not valid java name */
    public static final void m2859toMotionEventScoped4ec7I(@NotNull q qVar, long j10, @NotNull Function1<? super MotionEvent, Unit> function1) {
        a(qVar, j10, function1, false);
    }
}
