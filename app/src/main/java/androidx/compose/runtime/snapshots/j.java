package androidx.compose.runtime.snapshots;

import androidx.collection.MutableScatterSet;
import androidx.compose.runtime.snapshots.j;
import androidx.compose.runtime.y1;
import java.util.Collection;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.InlineMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public abstract class j {
    public static final int PreexistingSnapshotId = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public SnapshotIdSet f8291a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f8292b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f8293c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f8294d;

    @NotNull
    public static final a Companion = new a(null);
    public static final int $stable = 8;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static final void c(Function2 function2) {
            synchronized (SnapshotKt.getLock()) {
                SnapshotKt.f8218h = p0.minus(SnapshotKt.f8218h, function2);
                Unit unit = Unit.INSTANCE;
            }
        }

        public static final void d(Function1 function1) {
            synchronized (SnapshotKt.getLock()) {
                SnapshotKt.f8219i = p0.minus(SnapshotKt.f8219i, function1);
                Unit unit = Unit.INSTANCE;
            }
            SnapshotKt.b();
        }

        public static /* synthetic */ void getCurrentThreadSnapshot$annotations() {
        }

        public static /* synthetic */ void getPreexistingSnapshotId$annotations() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Object observe$default(a aVar, Function1 function1, Function1 function12, Function0 function0, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                function1 = null;
            }
            if ((i10 & 2) != 0) {
                function12 = null;
            }
            return aVar.observe(function1, function12, function0);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ b takeMutableSnapshot$default(a aVar, Function1 function1, Function1 function12, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                function1 = null;
            }
            if ((i10 & 2) != 0) {
                function12 = null;
            }
            return aVar.takeMutableSnapshot(function1, function12);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ j takeSnapshot$default(a aVar, Function1 function1, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                function1 = null;
            }
            return aVar.takeSnapshot(function1);
        }

        @NotNull
        public final j createNonObservableSnapshot() {
            return SnapshotKt.e((j) SnapshotKt.f8212b.get(), null, false, 6, null);
        }

        @NotNull
        public final j getCurrent() {
            return SnapshotKt.currentSnapshot();
        }

        public final j getCurrentThreadSnapshot() {
            return (j) SnapshotKt.f8212b.get();
        }

        public final <T> T global(@NotNull Function0<? extends T> function0) {
            j jVarRemoveCurrent = removeCurrent();
            T tInvoke = function0.invoke();
            j.Companion.restoreCurrent(jVarRemoveCurrent);
            return tInvoke;
        }

        public final boolean isApplyObserverNotificationPending() {
            return SnapshotKt.f8222l.get() > 0;
        }

        public final boolean isInSnapshot() {
            return SnapshotKt.f8212b.get() != null;
        }

        @NotNull
        public final j makeCurrentNonObservable(j jVar) {
            if (jVar instanceof g0) {
                g0 g0Var = (g0) jVar;
                if (g0Var.getThreadId$runtime_release() == androidx.compose.runtime.b.currentThreadId()) {
                    g0Var.setReadObserver(null);
                    return jVar;
                }
            }
            if (jVar instanceof h0) {
                h0 h0Var = (h0) jVar;
                if (h0Var.getThreadId$runtime_release() == androidx.compose.runtime.b.currentThreadId()) {
                    h0Var.setReadObserver(null);
                    return jVar;
                }
            }
            j jVarE = SnapshotKt.e(jVar, null, false, 6, null);
            jVarE.makeCurrent();
            return jVarE;
        }

        public final void notifyObjectsInitialized() {
            SnapshotKt.currentSnapshot().notifyObjectsInitialized$runtime_release();
        }

        public final <T> T observe(Function1<Object, Unit> function1, Function1<Object, Unit> function12, @NotNull Function0<? extends T> function0) {
            j g0Var;
            if (function1 == null && function12 == null) {
                return function0.invoke();
            }
            j jVar = (j) SnapshotKt.f8212b.get();
            if (jVar instanceof g0) {
                g0 g0Var2 = (g0) jVar;
                if (g0Var2.getThreadId$runtime_release() == androidx.compose.runtime.b.currentThreadId()) {
                    Function1<Object, Unit> readObserver$runtime_release = g0Var2.getReadObserver();
                    Function1<Object, Unit> writeObserver$runtime_release = g0Var2.getWriteObserver$runtime_release();
                    try {
                        ((g0) jVar).setReadObserver(SnapshotKt.g(function1, readObserver$runtime_release, false, 4, null));
                        ((g0) jVar).setWriteObserver(SnapshotKt.h(function12, writeObserver$runtime_release));
                        return function0.invoke();
                    } finally {
                        g0Var2.setReadObserver(readObserver$runtime_release);
                        g0Var2.setWriteObserver(writeObserver$runtime_release);
                    }
                }
            }
            if (jVar == null || (jVar instanceof b)) {
                g0Var = new g0(jVar instanceof b ? (b) jVar : null, function1, function12, true, false);
            } else {
                if (function1 == null) {
                    return function0.invoke();
                }
                g0Var = jVar.takeNestedSnapshot(function1);
            }
            try {
                j jVarMakeCurrent = g0Var.makeCurrent();
                try {
                    T tInvoke = function0.invoke();
                    g0Var.restoreCurrent(jVarMakeCurrent);
                    g0Var.dispose();
                    return tInvoke;
                } catch (Throwable th2) {
                    g0Var.restoreCurrent(jVarMakeCurrent);
                    throw th2;
                }
            } catch (Throwable th3) {
                g0Var.dispose();
                throw th3;
            }
        }

        public final int openSnapshotCount() {
            return p0.toList(SnapshotKt.f8214d).size();
        }

        @NotNull
        public final e registerApplyObserver(@NotNull final Function2<? super Set<? extends Object>, ? super j, Unit> function2) {
            SnapshotKt.a(SnapshotKt.f8211a);
            synchronized (SnapshotKt.getLock()) {
                SnapshotKt.f8218h = p0.plus((Collection<? extends Function2<? super Set<? extends Object>, ? super j, Unit>>) SnapshotKt.f8218h, function2);
                Unit unit = Unit.INSTANCE;
            }
            return new e() { // from class: androidx.compose.runtime.snapshots.h
                @Override // androidx.compose.runtime.snapshots.e
                public final void dispose() {
                    j.a.c(function2);
                }
            };
        }

        @NotNull
        public final e registerGlobalWriteObserver(@NotNull final Function1<Object, Unit> function1) {
            synchronized (SnapshotKt.getLock()) {
                SnapshotKt.f8219i = p0.plus((Collection<? extends Function1<Object, Unit>>) SnapshotKt.f8219i, function1);
                Unit unit = Unit.INSTANCE;
            }
            SnapshotKt.b();
            return new e() { // from class: androidx.compose.runtime.snapshots.i
                @Override // androidx.compose.runtime.snapshots.e
                public final void dispose() {
                    j.a.d(function1);
                }
            };
        }

        public final j removeCurrent() {
            j jVar = (j) SnapshotKt.f8212b.get();
            if (jVar != null) {
                SnapshotKt.f8212b.set(null);
            }
            return jVar;
        }

        public final void restoreCurrent(j jVar) {
            if (jVar != null) {
                SnapshotKt.f8212b.set(jVar);
            }
        }

        public final void restoreNonObservable(j jVar, @NotNull j jVar2, Function1<Object, Unit> function1) {
            if (jVar != jVar2) {
                jVar2.restoreCurrent(jVar);
                jVar2.dispose();
            } else if (jVar instanceof g0) {
                ((g0) jVar).setReadObserver(function1);
            } else {
                if (jVar instanceof h0) {
                    ((h0) jVar).setReadObserver(function1);
                    return;
                }
                throw new IllegalStateException(("Non-transparent snapshot was reused: " + jVar).toString());
            }
        }

        public final void sendApplyNotifications() {
            boolean z10;
            synchronized (SnapshotKt.getLock()) {
                MutableScatterSet modified$runtime_release = ((GlobalSnapshot) SnapshotKt.f8220j.get()).getModified$runtime_release();
                z10 = false;
                if (modified$runtime_release != null) {
                    if (modified$runtime_release.isNotEmpty()) {
                        z10 = true;
                    }
                }
            }
            if (z10) {
                SnapshotKt.b();
            }
        }

        @NotNull
        public final b takeMutableSnapshot(Function1<Object, Unit> function1, Function1<Object, Unit> function12) {
            b bVarTakeNestedMutableSnapshot;
            j jVarCurrentSnapshot = SnapshotKt.currentSnapshot();
            b bVar = jVarCurrentSnapshot instanceof b ? (b) jVarCurrentSnapshot : null;
            if (bVar == null || (bVarTakeNestedMutableSnapshot = bVar.takeNestedMutableSnapshot(function1, function12)) == null) {
                throw new IllegalStateException("Cannot create a mutable snapshot of an read-only snapshot");
            }
            return bVarTakeNestedMutableSnapshot;
        }

        @NotNull
        public final j takeSnapshot(Function1<Object, Unit> function1) {
            return SnapshotKt.currentSnapshot().takeNestedSnapshot(function1);
        }

        public final <R> R withMutableSnapshot(@NotNull Function0<? extends R> function0) {
            b bVarTakeMutableSnapshot$default = takeMutableSnapshot$default(this, null, null, 3, null);
            try {
                j jVarMakeCurrent = bVarTakeMutableSnapshot$default.makeCurrent();
                try {
                    R rInvoke = function0.invoke();
                    InlineMarker.finallyStart(1);
                    bVarTakeMutableSnapshot$default.restoreCurrent(jVarMakeCurrent);
                    InlineMarker.finallyEnd(1);
                    bVarTakeMutableSnapshot$default.apply().check();
                    return rInvoke;
                } catch (Throwable th2) {
                    InlineMarker.finallyStart(1);
                    bVarTakeMutableSnapshot$default.restoreCurrent(jVarMakeCurrent);
                    InlineMarker.finallyEnd(1);
                    throw th2;
                }
            } finally {
                InlineMarker.finallyStart(1);
                bVarTakeMutableSnapshot$default.dispose();
                InlineMarker.finallyEnd(1);
            }
        }

        public final <T> T withoutReadObservation(@NotNull Function0<? extends T> function0) {
            j currentThreadSnapshot = getCurrentThreadSnapshot();
            Function1<Object, Unit> readObserver = currentThreadSnapshot != null ? currentThreadSnapshot.getReadObserver() : null;
            j jVarMakeCurrentNonObservable = makeCurrentNonObservable(currentThreadSnapshot);
            try {
                return function0.invoke();
            } finally {
                InlineMarker.finallyStart(1);
                restoreNonObservable(currentThreadSnapshot, jVarMakeCurrentNonObservable, readObserver);
                InlineMarker.finallyEnd(1);
            }
        }

        public a() {
        }
    }

    public /* synthetic */ j(int i10, SnapshotIdSet snapshotIdSet, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10, snapshotIdSet);
    }

    public static /* synthetic */ void getReadObserver$annotations() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ j takeNestedSnapshot$default(j jVar, Function1 function1, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: takeNestedSnapshot");
        }
        if ((i10 & 1) != 0) {
            function1 = null;
        }
        return jVar.takeNestedSnapshot(function1);
    }

    public final void closeAndReleasePinning$runtime_release() {
        synchronized (SnapshotKt.getLock()) {
            closeLocked$runtime_release();
            releasePinnedSnapshotsForCloseLocked$runtime_release();
            Unit unit = Unit.INSTANCE;
        }
    }

    public void closeLocked$runtime_release() {
        SnapshotKt.f8214d = SnapshotKt.f8214d.clear(getId());
    }

    public void dispose() {
        this.f8293c = true;
        synchronized (SnapshotKt.getLock()) {
            releasePinnedSnapshotLocked$runtime_release();
            Unit unit = Unit.INSTANCE;
        }
    }

    public final <T> T enter(@NotNull Function0<? extends T> function0) {
        j jVarMakeCurrent = makeCurrent();
        try {
            return function0.invoke();
        } finally {
            InlineMarker.finallyStart(1);
            restoreCurrent(jVarMakeCurrent);
            InlineMarker.finallyEnd(1);
        }
    }

    public final boolean getDisposed$runtime_release() {
        return this.f8293c;
    }

    public int getId() {
        return this.f8292b;
    }

    @NotNull
    public SnapshotIdSet getInvalid$runtime_release() {
        return this.f8291a;
    }

    public abstract MutableScatterSet getModified$runtime_release();

    public abstract Function1<Object, Unit> getReadObserver();

    public abstract boolean getReadOnly();

    @NotNull
    public abstract j getRoot();

    public int getWriteCount$runtime_release() {
        return 0;
    }

    public abstract Function1<Object, Unit> getWriteObserver$runtime_release();

    public abstract boolean hasPendingChanges();

    public final boolean isPinned$runtime_release() {
        return this.f8294d >= 0;
    }

    public j makeCurrent() {
        j jVar = (j) SnapshotKt.f8212b.get();
        SnapshotKt.f8212b.set(this);
        return jVar;
    }

    /* JADX INFO: renamed from: nestedActivated$runtime_release */
    public abstract void mo2177nestedActivated$runtime_release(@NotNull j jVar);

    /* JADX INFO: renamed from: nestedDeactivated$runtime_release */
    public abstract void mo2178nestedDeactivated$runtime_release(@NotNull j jVar);

    public abstract void notifyObjectsInitialized$runtime_release();

    /* JADX INFO: renamed from: recordModified$runtime_release */
    public abstract void mo2179recordModified$runtime_release(@NotNull c0 c0Var);

    public final void releasePinnedSnapshotLocked$runtime_release() {
        int i10 = this.f8294d;
        if (i10 >= 0) {
            SnapshotKt.releasePinningLocked(i10);
            this.f8294d = -1;
        }
    }

    public void releasePinnedSnapshotsForCloseLocked$runtime_release() {
        releasePinnedSnapshotLocked$runtime_release();
    }

    public void restoreCurrent(j jVar) {
        SnapshotKt.f8212b.set(jVar);
    }

    public final void setDisposed$runtime_release(boolean z10) {
        this.f8293c = z10;
    }

    public void setId$runtime_release(int i10) {
        this.f8292b = i10;
    }

    public void setInvalid$runtime_release(@NotNull SnapshotIdSet snapshotIdSet) {
        this.f8291a = snapshotIdSet;
    }

    public void setWriteCount$runtime_release(int i10) {
        throw new IllegalStateException("Updating write count is not supported for this snapshot");
    }

    @NotNull
    public abstract j takeNestedSnapshot(Function1<Object, Unit> function1);

    public final int takeoverPinnedSnapshot$runtime_release() {
        int i10 = this.f8294d;
        this.f8294d = -1;
        return i10;
    }

    public final j unsafeEnter() {
        return makeCurrent();
    }

    public final void unsafeLeave(j jVar) {
        if (!(SnapshotKt.f8212b.get() == this)) {
            y1.throwIllegalStateException("Cannot leave snapshot; " + this + " is not the current snapshot");
        }
        restoreCurrent(jVar);
    }

    public final void validateNotDisposed$runtime_release() {
        if (this.f8293c) {
            y1.throwIllegalArgumentException("Cannot use a disposed snapshot");
        }
    }

    public j(int i10, SnapshotIdSet snapshotIdSet) {
        this.f8291a = snapshotIdSet;
        this.f8292b = i10;
        this.f8294d = i10 != 0 ? SnapshotKt.trackPinning(i10, getInvalid$runtime_release()) : -1;
    }
}
