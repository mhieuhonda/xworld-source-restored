package fa;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public interface m {

    public static abstract class a {

        /* JADX INFO: renamed from: fa.m$a$a, reason: collision with other inner class name */
        public static final class C0372a extends a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final i f24721a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0372a(@NotNull i shutdownReason) {
                super(null);
                Intrinsics.checkNotNullParameter(shutdownReason, "shutdownReason");
                this.f24721a = shutdownReason;
            }

            public static /* synthetic */ C0372a copy$default(C0372a c0372a, i iVar, int i10, Object obj) {
                if ((i10 & 1) != 0) {
                    iVar = c0372a.f24721a;
                }
                return c0372a.copy(iVar);
            }

            @NotNull
            public final i component1() {
                return this.f24721a;
            }

            @NotNull
            public final C0372a copy(@NotNull i shutdownReason) {
                Intrinsics.checkNotNullParameter(shutdownReason, "shutdownReason");
                return new C0372a(shutdownReason);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof C0372a) && Intrinsics.areEqual(this.f24721a, ((C0372a) obj).f24721a);
            }

            @NotNull
            public final i getShutdownReason() {
                return this.f24721a;
            }

            public int hashCode() {
                return this.f24721a.hashCode();
            }

            @NotNull
            public String toString() {
                return "OnConnectionClosed(shutdownReason=" + this.f24721a + ')';
            }
        }

        public static final class b extends a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final i f24722a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(@NotNull i shutdownReason) {
                super(null);
                Intrinsics.checkNotNullParameter(shutdownReason, "shutdownReason");
                this.f24722a = shutdownReason;
            }

            public static /* synthetic */ b copy$default(b bVar, i iVar, int i10, Object obj) {
                if ((i10 & 1) != 0) {
                    iVar = bVar.f24722a;
                }
                return bVar.copy(iVar);
            }

            @NotNull
            public final i component1() {
                return this.f24722a;
            }

            @NotNull
            public final b copy(@NotNull i shutdownReason) {
                Intrinsics.checkNotNullParameter(shutdownReason, "shutdownReason");
                return new b(shutdownReason);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof b) && Intrinsics.areEqual(this.f24722a, ((b) obj).f24722a);
            }

            @NotNull
            public final i getShutdownReason() {
                return this.f24722a;
            }

            public int hashCode() {
                return this.f24722a.hashCode();
            }

            @NotNull
            public String toString() {
                return "OnConnectionClosing(shutdownReason=" + this.f24722a + ')';
            }
        }

        public static final class c extends a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final Throwable f24723a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(@NotNull Throwable throwable) {
                super(null);
                Intrinsics.checkNotNullParameter(throwable, "throwable");
                this.f24723a = throwable;
            }

            public static /* synthetic */ c copy$default(c cVar, Throwable th2, int i10, Object obj) {
                if ((i10 & 1) != 0) {
                    th2 = cVar.f24723a;
                }
                return cVar.copy(th2);
            }

            @NotNull
            public final Throwable component1() {
                return this.f24723a;
            }

            @NotNull
            public final c copy(@NotNull Throwable throwable) {
                Intrinsics.checkNotNullParameter(throwable, "throwable");
                return new c(throwable);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof c) && Intrinsics.areEqual(this.f24723a, ((c) obj).f24723a);
            }

            @NotNull
            public final Throwable getThrowable() {
                return this.f24723a;
            }

            public int hashCode() {
                return this.f24723a.hashCode();
            }

            @NotNull
            public String toString() {
                return "OnConnectionFailed(throwable=" + this.f24723a + ')';
            }
        }

        public static final class d extends a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final Object f24724a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d(@NotNull Object webSocket) {
                super(null);
                Intrinsics.checkNotNullParameter(webSocket, "webSocket");
                this.f24724a = webSocket;
            }

            public static /* synthetic */ d copy$default(d dVar, Object obj, int i10, Object obj2) {
                if ((i10 & 1) != 0) {
                    obj = dVar.f24724a;
                }
                return dVar.copy(obj);
            }

            @NotNull
            public final Object component1() {
                return this.f24724a;
            }

            @NotNull
            public final d copy(@NotNull Object webSocket) {
                Intrinsics.checkNotNullParameter(webSocket, "webSocket");
                return new d(webSocket);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof d) && Intrinsics.areEqual(this.f24724a, ((d) obj).f24724a);
            }

            @NotNull
            public final Object getWebSocket() {
                return this.f24724a;
            }

            public int hashCode() {
                return this.f24724a.hashCode();
            }

            @NotNull
            public String toString() {
                return "OnConnectionOpened(webSocket=" + this.f24724a + ')';
            }
        }

        public static final class e extends a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final fa.d f24725a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public e(@NotNull fa.d message) {
                super(null);
                Intrinsics.checkNotNullParameter(message, "message");
                this.f24725a = message;
            }

            public static /* synthetic */ e copy$default(e eVar, fa.d dVar, int i10, Object obj) {
                if ((i10 & 1) != 0) {
                    dVar = eVar.f24725a;
                }
                return eVar.copy(dVar);
            }

            @NotNull
            public final fa.d component1() {
                return this.f24725a;
            }

            @NotNull
            public final e copy(@NotNull fa.d message) {
                Intrinsics.checkNotNullParameter(message, "message");
                return new e(message);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof e) && Intrinsics.areEqual(this.f24725a, ((e) obj).f24725a);
            }

            @NotNull
            public final fa.d getMessage() {
                return this.f24725a;
            }

            public int hashCode() {
                return this.f24725a.hashCode();
            }

            @NotNull
            public String toString() {
                return "OnMessageReceived(message=" + this.f24725a + ')';
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    public interface b {
        @NotNull
        m create();
    }

    void cancel();

    boolean close(@NotNull i iVar);

    @NotNull
    k open();

    boolean send(@NotNull d dVar);
}
