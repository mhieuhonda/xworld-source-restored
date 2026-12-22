package fa;

import io.reactivex.disposables.Disposable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public abstract class j {

    public static final class a extends j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final h f24715a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(@NotNull h session) {
            super(null);
            Intrinsics.checkNotNullParameter(session, "session");
            this.f24715a = session;
        }

        public static /* synthetic */ a copy$default(a aVar, h hVar, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                hVar = aVar.f24715a;
            }
            return aVar.copy(hVar);
        }

        @NotNull
        public final h component1$scarlet() {
            return this.f24715a;
        }

        @NotNull
        public final a copy(@NotNull h session) {
            Intrinsics.checkNotNullParameter(session, "session");
            return new a(session);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && Intrinsics.areEqual(this.f24715a, ((a) obj).f24715a);
        }

        @NotNull
        public final h getSession$scarlet() {
            return this.f24715a;
        }

        public int hashCode() {
            return this.f24715a.hashCode();
        }

        @NotNull
        public String toString() {
            return "Connected(session=" + this.f24715a + ')';
        }
    }

    public static final class b extends j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final h f24716a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f24717b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(@NotNull h session, int i10) {
            super(null);
            Intrinsics.checkNotNullParameter(session, "session");
            this.f24716a = session;
            this.f24717b = i10;
        }

        public static /* synthetic */ b copy$default(b bVar, h hVar, int i10, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                hVar = bVar.f24716a;
            }
            if ((i11 & 2) != 0) {
                i10 = bVar.f24717b;
            }
            return bVar.copy(hVar, i10);
        }

        @NotNull
        public final h component1$scarlet() {
            return this.f24716a;
        }

        public final int component2() {
            return this.f24717b;
        }

        @NotNull
        public final b copy(@NotNull h session, int i10) {
            Intrinsics.checkNotNullParameter(session, "session");
            return new b(session, i10);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return Intrinsics.areEqual(this.f24716a, bVar.f24716a) && this.f24717b == bVar.f24717b;
        }

        public final int getRetryCount() {
            return this.f24717b;
        }

        @NotNull
        public final h getSession$scarlet() {
            return this.f24716a;
        }

        public int hashCode() {
            return (this.f24716a.hashCode() * 31) + this.f24717b;
        }

        @NotNull
        public String toString() {
            return "Connecting(session=" + this.f24716a + ", retryCount=" + this.f24717b + ')';
        }
    }

    public static final class c extends j {

        @NotNull
        public static final c INSTANCE = new c();

        public c() {
            super(null);
        }
    }

    public static final class d extends j {

        @NotNull
        public static final d INSTANCE = new d();

        public d() {
            super(null);
        }
    }

    public static final class e extends j {

        @NotNull
        public static final e INSTANCE = new e();

        public e() {
            super(null);
        }
    }

    public static final class f extends j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Disposable f24718a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f24719b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f24720c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(@NotNull Disposable timerDisposable, int i10, long j10) {
            super(null);
            Intrinsics.checkNotNullParameter(timerDisposable, "timerDisposable");
            this.f24718a = timerDisposable;
            this.f24719b = i10;
            this.f24720c = j10;
        }

        public static /* synthetic */ f copy$default(f fVar, Disposable disposable, int i10, long j10, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                disposable = fVar.f24718a;
            }
            if ((i11 & 2) != 0) {
                i10 = fVar.f24719b;
            }
            if ((i11 & 4) != 0) {
                j10 = fVar.f24720c;
            }
            return fVar.copy(disposable, i10, j10);
        }

        @NotNull
        public final Disposable component1$scarlet() {
            return this.f24718a;
        }

        public final int component2() {
            return this.f24719b;
        }

        public final long component3() {
            return this.f24720c;
        }

        @NotNull
        public final f copy(@NotNull Disposable timerDisposable, int i10, long j10) {
            Intrinsics.checkNotNullParameter(timerDisposable, "timerDisposable");
            return new f(timerDisposable, i10, j10);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof f)) {
                return false;
            }
            f fVar = (f) obj;
            return Intrinsics.areEqual(this.f24718a, fVar.f24718a) && this.f24719b == fVar.f24719b && this.f24720c == fVar.f24720c;
        }

        public final int getRetryCount() {
            return this.f24719b;
        }

        public final long getRetryInMillis() {
            return this.f24720c;
        }

        @NotNull
        public final Disposable getTimerDisposable$scarlet() {
            return this.f24718a;
        }

        public int hashCode() {
            return (((this.f24718a.hashCode() * 31) + this.f24719b) * 31) + a2.k.a(this.f24720c);
        }

        @NotNull
        public String toString() {
            return "WaitingToRetry(timerDisposable=" + this.f24718a + ", retryCount=" + this.f24719b + ", retryInMillis=" + this.f24720c + ')';
        }
    }

    public /* synthetic */ j(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public j() {
    }
}
