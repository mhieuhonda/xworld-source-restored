package androidx.compose.ui.input.pointer;

import android.view.MotionEvent;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class q {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f9219a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final i f9220b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f9221c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f9222d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f9223e;

    public q(@NotNull List<z> list, i iVar) {
        this.f9219a = list;
        this.f9220b = iVar;
        MotionEvent motionEvent$ui_release = getMotionEvent$ui_release();
        this.f9221c = p.m2892constructorimpl(motionEvent$ui_release != null ? motionEvent$ui_release.getButtonState() : 0);
        MotionEvent motionEvent$ui_release2 = getMotionEvent$ui_release();
        this.f9222d = l0.m2861constructorimpl(motionEvent$ui_release2 != null ? motionEvent$ui_release2.getMetaState() : 0);
        this.f9223e = a();
    }

    public final int a() {
        MotionEvent motionEvent$ui_release = getMotionEvent$ui_release();
        if (motionEvent$ui_release == null) {
            List list = this.f9219a;
            int size = list.size();
            for (int i10 = 0; i10 < size; i10++) {
                z zVar = (z) list.get(i10);
                if (r.changedToUpIgnoreConsumed(zVar)) {
                    return s.Companion.m2914getRelease7fucELk();
                }
                if (r.changedToDownIgnoreConsumed(zVar)) {
                    return s.Companion.m2913getPress7fucELk();
                }
            }
            return s.Companion.m2912getMove7fucELk();
        }
        int actionMasked = motionEvent$ui_release.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked != 2) {
                    switch (actionMasked) {
                        case 5:
                            break;
                        case 6:
                            break;
                        case 7:
                            break;
                        case 8:
                            return s.Companion.m2915getScroll7fucELk();
                        case 9:
                            return s.Companion.m2910getEnter7fucELk();
                        case 10:
                            return s.Companion.m2911getExit7fucELk();
                        default:
                            return s.Companion.m2916getUnknown7fucELk();
                    }
                }
                return s.Companion.m2912getMove7fucELk();
            }
            return s.Companion.m2914getRelease7fucELk();
        }
        return s.Companion.m2913getPress7fucELk();
    }

    @NotNull
    public final List<z> component1() {
        return this.f9219a;
    }

    @NotNull
    public final q copy(@NotNull List<z> list, MotionEvent motionEvent) {
        if (motionEvent == null) {
            return new q(list, null);
        }
        if (Intrinsics.areEqual(motionEvent, getMotionEvent$ui_release())) {
            return new q(list, this.f9220b);
        }
        androidx.collection.r rVar = new androidx.collection.r(list.size());
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        int i10 = 0;
        while (i10 < size) {
            z zVar = list.get(i10);
            rVar.put(zVar.m2960getIdJ3iCeTQ(), zVar);
            long jM2960getIdJ3iCeTQ = zVar.m2960getIdJ3iCeTQ();
            long uptimeMillis = zVar.getUptimeMillis();
            long jM2962getPositionF1C5BW0 = zVar.m2962getPositionF1C5BW0();
            long jM2962getPositionF1C5BW02 = zVar.m2962getPositionF1C5BW0();
            boolean pressed = zVar.getPressed();
            float pressure = zVar.getPressure();
            int iM2965getTypeT8wyACA = zVar.m2965getTypeT8wyACA();
            i iVar = this.f9220b;
            int i11 = i10;
            arrayList.add(new c0(jM2960getIdJ3iCeTQ, uptimeMillis, jM2962getPositionF1C5BW0, jM2962getPositionF1C5BW02, pressed, pressure, iM2965getTypeT8wyACA, iVar != null && iVar.m2857issuesEnterExitEvent0FcD4WY(zVar.m2960getIdJ3iCeTQ()), null, 0L, 0L, 1792, null));
            i10 = i11 + 1;
        }
        return new q(list, new i(rVar, new b0(motionEvent.getEventTime(), arrayList, motionEvent)));
    }

    /* JADX INFO: renamed from: getButtons-ry648PA, reason: not valid java name */
    public final int m2898getButtonsry648PA() {
        return this.f9221c;
    }

    @NotNull
    public final List<z> getChanges() {
        return this.f9219a;
    }

    public final i getInternalPointerEvent$ui_release() {
        return this.f9220b;
    }

    /* JADX INFO: renamed from: getKeyboardModifiers-k7X9c1A, reason: not valid java name */
    public final int m2899getKeyboardModifiersk7X9c1A() {
        return this.f9222d;
    }

    public final MotionEvent getMotionEvent$ui_release() {
        i iVar = this.f9220b;
        if (iVar != null) {
            return iVar.getMotionEvent();
        }
        return null;
    }

    /* JADX INFO: renamed from: getType-7fucELk, reason: not valid java name */
    public final int m2900getType7fucELk() {
        return this.f9223e;
    }

    /* JADX INFO: renamed from: setType-EhbLWgg$ui_release, reason: not valid java name */
    public final void m2901setTypeEhbLWgg$ui_release(int i10) {
        this.f9223e = i10;
    }

    public q(@NotNull List<z> list) {
        this(list, null);
    }
}
