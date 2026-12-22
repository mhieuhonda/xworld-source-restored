package androidx.compose.runtime;

import androidx.compose.runtime.snapshots.SnapshotKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public class SnapshotMutableFloatStateImpl extends androidx.compose.runtime.snapshots.d0 implements m1, androidx.compose.runtime.snapshots.r {
    public static final int $stable = 0;

    @NotNull
    private a next;

    public static final class a extends androidx.compose.runtime.snapshots.e0 {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f7926c;

        public a(float f10) {
            this.f7926c = f10;
        }

        @Override // androidx.compose.runtime.snapshots.e0
        public void assign(@NotNull androidx.compose.runtime.snapshots.e0 e0Var) {
            Intrinsics.checkNotNull(e0Var, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableFloatStateImpl.FloatStateStateRecord");
            this.f7926c = ((a) e0Var).f7926c;
        }

        @Override // androidx.compose.runtime.snapshots.e0
        @NotNull
        public androidx.compose.runtime.snapshots.e0 create() {
            return new a(this.f7926c);
        }

        public final float getValue() {
            return this.f7926c;
        }

        public final void setValue(float f10) {
            this.f7926c = f10;
        }
    }

    public SnapshotMutableFloatStateImpl(float f10) {
        a aVar = new a(f10);
        if (androidx.compose.runtime.snapshots.j.Companion.isInSnapshot()) {
            a aVar2 = new a(f10);
            aVar2.setSnapshotId$runtime_release(1);
            aVar.setNext$runtime_release(aVar2);
        }
        this.next = aVar;
    }

    @Override // androidx.compose.runtime.m1, androidx.compose.runtime.s1
    @NotNull
    public Function1<Float, Unit> component2() {
        return new Function1<Float, Unit>() { // from class: androidx.compose.runtime.SnapshotMutableFloatStateImpl.component2.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Float f10) {
                invoke(f10.floatValue());
                return Unit.INSTANCE;
            }

            public final void invoke(float f10) {
                SnapshotMutableFloatStateImpl.this.setFloatValue(f10);
            }
        };
    }

    @Override // androidx.compose.runtime.snapshots.d0, androidx.compose.runtime.snapshots.c0
    @NotNull
    public androidx.compose.runtime.snapshots.e0 getFirstStateRecord() {
        return this.next;
    }

    @Override // androidx.compose.runtime.m1, androidx.compose.runtime.p0
    public float getFloatValue() {
        return ((a) SnapshotKt.readable(this.next, this)).getValue();
    }

    @Override // androidx.compose.runtime.snapshots.r
    @NotNull
    public f3 getPolicy() {
        return g3.structuralEqualityPolicy();
    }

    @NotNull
    public /* bridge */ /* synthetic */ Float getValue() {
        return l1.a(this);
    }

    @Override // androidx.compose.runtime.snapshots.d0, androidx.compose.runtime.snapshots.c0
    public androidx.compose.runtime.snapshots.e0 mergeRecords(@NotNull androidx.compose.runtime.snapshots.e0 e0Var, @NotNull androidx.compose.runtime.snapshots.e0 e0Var2, @NotNull androidx.compose.runtime.snapshots.e0 e0Var3) {
        Intrinsics.checkNotNull(e0Var2, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableFloatStateImpl.FloatStateStateRecord");
        Intrinsics.checkNotNull(e0Var3, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableFloatStateImpl.FloatStateStateRecord");
        if (((a) e0Var2).getValue() == ((a) e0Var3).getValue()) {
            return e0Var2;
        }
        return null;
    }

    @Override // androidx.compose.runtime.snapshots.d0, androidx.compose.runtime.snapshots.c0
    public void prependStateRecord(@NotNull androidx.compose.runtime.snapshots.e0 e0Var) {
        Intrinsics.checkNotNull(e0Var, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableFloatStateImpl.FloatStateStateRecord");
        this.next = (a) e0Var;
    }

    @Override // androidx.compose.runtime.m1
    public void setFloatValue(float f10) {
        androidx.compose.runtime.snapshots.j current;
        a aVar = (a) SnapshotKt.current(this.next);
        if (aVar.getValue() == f10) {
            return;
        }
        a aVar2 = this.next;
        SnapshotKt.getSnapshotInitializer();
        synchronized (SnapshotKt.getLock()) {
            current = androidx.compose.runtime.snapshots.j.Companion.getCurrent();
            ((a) SnapshotKt.overwritableRecord(aVar2, this, current, aVar)).setValue(f10);
            Unit unit = Unit.INSTANCE;
        }
        SnapshotKt.notifyWrite(current, this);
    }

    public /* bridge */ /* synthetic */ void setValue(float f10) {
        l1.c(this, f10);
    }

    @NotNull
    public String toString() {
        return "MutableFloatState(value=" + ((a) SnapshotKt.current(this.next)).getValue() + ")@" + hashCode();
    }

    @Override // androidx.compose.runtime.m1, androidx.compose.runtime.s1
    @NotNull
    public Float component1() {
        return Float.valueOf(getFloatValue());
    }

    public /* bridge */ /* synthetic */ Object getValue() {
        return getValue();
    }

    public /* bridge */ /* synthetic */ void setValue(Object obj) {
        setValue(((Number) obj).floatValue());
    }
}
