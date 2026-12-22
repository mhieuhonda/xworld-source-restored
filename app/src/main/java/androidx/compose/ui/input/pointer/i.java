package androidx.compose.ui.input.pointer;

import android.view.MotionEvent;
import java.util.List;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class i {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.collection.r f9190a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b0 f9191b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f9192c;

    public i(@NotNull androidx.collection.r rVar, @NotNull b0 b0Var) {
        this.f9190a = rVar;
        this.f9191b = b0Var;
    }

    @NotNull
    public final androidx.collection.r getChanges() {
        return this.f9190a;
    }

    @NotNull
    public final MotionEvent getMotionEvent() {
        return this.f9191b.getMotionEvent();
    }

    @NotNull
    public final b0 getPointerInputEvent() {
        return this.f9191b;
    }

    public final boolean getSuppressMovementConsumption() {
        return this.f9192c;
    }

    /* JADX INFO: renamed from: issuesEnterExitEvent-0FcD4WY, reason: not valid java name */
    public final boolean m2857issuesEnterExitEvent0FcD4WY(long j10) {
        c0 c0Var;
        List<c0> pointers = this.f9191b.getPointers();
        int size = pointers.size();
        int i10 = 0;
        while (true) {
            if (i10 >= size) {
                c0Var = null;
                break;
            }
            c0Var = pointers.get(i10);
            if (y.m2944equalsimpl0(c0Var.m2845getIdJ3iCeTQ(), j10)) {
                break;
            }
            i10++;
        }
        c0 c0Var2 = c0Var;
        if (c0Var2 != null) {
            return c0Var2.getIssuesEnterExit();
        }
        return false;
    }

    public final void setSuppressMovementConsumption(boolean z10) {
        this.f9192c = z10;
    }
}
