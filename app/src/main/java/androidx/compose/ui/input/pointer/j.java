package androidx.compose.ui.input.pointer;

import android.os.Build;
import android.util.SparseBooleanArray;
import android.util.SparseLongArray;
import android.view.MotionEvent;
import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class j {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f9193a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final SparseLongArray f9194b = new SparseLongArray();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final SparseBooleanArray f9195c = new SparseBooleanArray();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f9196d = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f9197e = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f9198f = -1;

    public static /* synthetic */ void getMotionEventToComposePointerIdMap$ui_release$annotations() {
    }

    public final void a(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0 && actionMasked != 5) {
            if (actionMasked != 9) {
                return;
            }
            int pointerId = motionEvent.getPointerId(0);
            if (this.f9194b.indexOfKey(pointerId) < 0) {
                SparseLongArray sparseLongArray = this.f9194b;
                long j10 = this.f9193a;
                this.f9193a = 1 + j10;
                sparseLongArray.put(pointerId, j10);
                return;
            }
            return;
        }
        int actionIndex = motionEvent.getActionIndex();
        int pointerId2 = motionEvent.getPointerId(actionIndex);
        if (this.f9194b.indexOfKey(pointerId2) < 0) {
            SparseLongArray sparseLongArray2 = this.f9194b;
            long j11 = this.f9193a;
            this.f9193a = 1 + j11;
            sparseLongArray2.put(pointerId2, j11);
            if (motionEvent.getToolType(actionIndex) == 3) {
                this.f9195c.put(pointerId2, true);
            }
        }
    }

    public final void b(MotionEvent motionEvent) {
        if (motionEvent.getPointerCount() != 1) {
            return;
        }
        int toolType = motionEvent.getToolType(0);
        int source = motionEvent.getSource();
        if (toolType == this.f9197e && source == this.f9198f) {
            return;
        }
        this.f9197e = toolType;
        this.f9198f = source;
        this.f9195c.clear();
        this.f9194b.clear();
    }

    public final c0 c(n0 n0Var, MotionEvent motionEvent, int i10, boolean z10) {
        long jMo2880localToScreenMKHz9U;
        long jD = d(motionEvent.getPointerId(i10));
        float pressure = motionEvent.getPressure(i10);
        long jOffset = z3.g.Offset(motionEvent.getX(i10), motionEvent.getY(i10));
        long jM6841copydBAh8RU$default = z3.f.m6841copydBAh8RU$default(jOffset, 0.0f, 0.0f, 3, null);
        if (i10 == 0) {
            jMo2880localToScreenMKHz9U = z3.g.Offset(motionEvent.getRawX(), motionEvent.getRawY());
            jOffset = n0Var.mo2881screenToLocalMKHz9U(jMo2880localToScreenMKHz9U);
        } else if (Build.VERSION.SDK_INT >= 29) {
            jMo2880localToScreenMKHz9U = m.INSTANCE.m2867toRawOffsetdBAh8RU(motionEvent, i10);
            jOffset = n0Var.mo2881screenToLocalMKHz9U(jMo2880localToScreenMKHz9U);
        } else {
            jMo2880localToScreenMKHz9U = n0Var.mo2880localToScreenMKHz9U(jOffset);
        }
        long j10 = jMo2880localToScreenMKHz9U;
        long j11 = jOffset;
        int toolType = motionEvent.getToolType(i10);
        int iM2878getUnknownT8wyACA = toolType != 0 ? toolType != 1 ? toolType != 2 ? toolType != 3 ? toolType != 4 ? m0.Companion.m2878getUnknownT8wyACA() : m0.Companion.m2874getEraserT8wyACA() : m0.Companion.m2875getMouseT8wyACA() : m0.Companion.m2876getStylusT8wyACA() : m0.Companion.m2877getTouchT8wyACA() : m0.Companion.m2878getUnknownT8wyACA();
        ArrayList arrayList = new ArrayList(motionEvent.getHistorySize());
        int historySize = motionEvent.getHistorySize();
        for (int i11 = 0; i11 < historySize; i11++) {
            float historicalX = motionEvent.getHistoricalX(i10, i11);
            float historicalY = motionEvent.getHistoricalY(i10, i11);
            if (!Float.isInfinite(historicalX) && !Float.isNaN(historicalX) && !Float.isInfinite(historicalY) && !Float.isNaN(historicalY)) {
                long jOffset2 = z3.g.Offset(historicalX, historicalY);
                arrayList.add(new g(motionEvent.getHistoricalEventTime(i11), jOffset2, jOffset2, null));
            }
        }
        return new c0(jD, motionEvent.getEventTime(), j10, j11, z10, pressure, iM2878getUnknownT8wyACA, this.f9195c.get(motionEvent.getPointerId(i10), false), arrayList, motionEvent.getActionMasked() == 8 ? z3.g.Offset(motionEvent.getAxisValue(10), (-motionEvent.getAxisValue(9)) + 0.0f) : z3.f.Companion.m6863getZeroF1C5BW0(), jM6841copydBAh8RU$default, null);
    }

    public final b0 convertToPointerInputEvent$ui_release(@NotNull MotionEvent motionEvent, @NotNull n0 n0Var) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 3) {
            this.f9194b.clear();
            this.f9195c.clear();
            return null;
        }
        b(motionEvent);
        a(motionEvent);
        boolean z10 = actionMasked == 10 || actionMasked == 7 || actionMasked == 9;
        boolean z11 = actionMasked == 8;
        if (z10) {
            this.f9195c.put(motionEvent.getPointerId(motionEvent.getActionIndex()), true);
        }
        int actionIndex = actionMasked != 1 ? actionMasked != 6 ? -1 : motionEvent.getActionIndex() : 0;
        this.f9196d.clear();
        int pointerCount = motionEvent.getPointerCount();
        int i10 = 0;
        while (i10 < pointerCount) {
            this.f9196d.add(c(n0Var, motionEvent, i10, (z10 || i10 == actionIndex || (z11 && motionEvent.getButtonState() == 0)) ? false : true));
            i10++;
        }
        f(motionEvent);
        return new b0(motionEvent.getEventTime(), this.f9196d, motionEvent);
    }

    public final long d(int i10) {
        long jValueAt;
        int iIndexOfKey = this.f9194b.indexOfKey(i10);
        if (iIndexOfKey >= 0) {
            jValueAt = this.f9194b.valueAt(iIndexOfKey);
        } else {
            jValueAt = this.f9193a;
            this.f9193a = 1 + jValueAt;
            this.f9194b.put(i10, jValueAt);
        }
        return y.m2942constructorimpl(jValueAt);
    }

    public final boolean e(MotionEvent motionEvent, int i10) {
        int pointerCount = motionEvent.getPointerCount();
        for (int i11 = 0; i11 < pointerCount; i11++) {
            if (motionEvent.getPointerId(i11) == i10) {
                return true;
            }
        }
        return false;
    }

    public final void endStream(int i10) {
        this.f9195c.delete(i10);
        this.f9194b.delete(i10);
    }

    public final void f(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 1 || actionMasked == 6) {
            int pointerId = motionEvent.getPointerId(motionEvent.getActionIndex());
            if (!this.f9195c.get(pointerId, false)) {
                this.f9194b.delete(pointerId);
                this.f9195c.delete(pointerId);
            }
        }
        if (this.f9194b.size() > motionEvent.getPointerCount()) {
            for (int size = this.f9194b.size() - 1; -1 < size; size--) {
                int iKeyAt = this.f9194b.keyAt(size);
                if (!e(motionEvent, iKeyAt)) {
                    this.f9194b.removeAt(size);
                    this.f9195c.delete(iKeyAt);
                }
            }
        }
    }

    @NotNull
    public final SparseLongArray getMotionEventToComposePointerIdMap$ui_release() {
        return this.f9194b;
    }
}
