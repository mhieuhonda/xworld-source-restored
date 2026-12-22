package androidx.compose.runtime.snapshots;

import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public abstract class k {
    public static final int $stable = 0;

    public static final class a extends k {
        public static final int $stable = 8;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final j f8295a;

        public a(@NotNull j jVar) {
            super(null);
            this.f8295a = jVar;
        }

        @Override // androidx.compose.runtime.snapshots.k
        public void check() throws SnapshotApplyConflictException {
            this.f8295a.dispose();
            throw new SnapshotApplyConflictException(this.f8295a);
        }

        @NotNull
        public final j getSnapshot() {
            return this.f8295a;
        }

        @Override // androidx.compose.runtime.snapshots.k
        public boolean getSucceeded() {
            return false;
        }
    }

    public static final class b extends k {
        public static final int $stable = 0;

        @NotNull
        public static final b INSTANCE = new b();

        public b() {
            super(null);
        }

        @Override // androidx.compose.runtime.snapshots.k
        public void check() {
        }

        @Override // androidx.compose.runtime.snapshots.k
        public boolean getSucceeded() {
            return true;
        }
    }

    public /* synthetic */ k(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public abstract void check();

    public abstract boolean getSucceeded();

    public k() {
    }
}
