package fa;

import fa.c;
import fa.m;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public abstract class b {

    public static abstract class a extends b {

        /* JADX INFO: renamed from: fa.b$a$a, reason: collision with other inner class name */
        public static final class C0364a extends a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final c.a f24686a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0364a(@NotNull c.a state) {
                super(null);
                Intrinsics.checkNotNullParameter(state, "state");
                this.f24686a = state;
            }

            public static /* synthetic */ C0364a copy$default(C0364a c0364a, c.a aVar, int i10, Object obj) {
                if ((i10 & 1) != 0) {
                    aVar = c0364a.f24686a;
                }
                return c0364a.copy(aVar);
            }

            @NotNull
            public final c.a component1() {
                return this.f24686a;
            }

            @NotNull
            public final C0364a copy(@NotNull c.a state) {
                Intrinsics.checkNotNullParameter(state, "state");
                return new C0364a(state);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof C0364a) && Intrinsics.areEqual(this.f24686a, ((C0364a) obj).f24686a);
            }

            @NotNull
            public final c.a getState() {
                return this.f24686a;
            }

            public int hashCode() {
                return this.f24686a.hashCode();
            }

            @NotNull
            public String toString() {
                return "StateChange(state=" + this.f24686a + ')';
            }
        }

        /* JADX INFO: renamed from: fa.b$a$b, reason: collision with other inner class name */
        public static final class C0365b extends a {

            @NotNull
            public static final C0365b INSTANCE = new C0365b();

            public C0365b() {
                super(null);
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
            super(null);
        }
    }

    /* JADX INFO: renamed from: fa.b$b, reason: collision with other inner class name */
    public static final class C0366b extends b {

        @NotNull
        public static final C0366b INSTANCE = new C0366b();

        public C0366b() {
            super(null);
        }
    }

    public static final class c extends b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final j f24687a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(@NotNull j state) {
            super(null);
            Intrinsics.checkNotNullParameter(state, "state");
            this.f24687a = state;
        }

        public static /* synthetic */ c copy$default(c cVar, j jVar, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                jVar = cVar.f24687a;
            }
            return cVar.copy(jVar);
        }

        @NotNull
        public final j component1() {
            return this.f24687a;
        }

        @NotNull
        public final c copy(@NotNull j state) {
            Intrinsics.checkNotNullParameter(state, "state");
            return new c(state);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof c) && Intrinsics.areEqual(this.f24687a, ((c) obj).f24687a);
        }

        @NotNull
        public final j getState() {
            return this.f24687a;
        }

        public int hashCode() {
            return this.f24687a.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnStateChange(state=" + this.f24687a + ')';
        }
    }

    public static abstract class d extends b {

        public static final class a extends d {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final m.a f24688a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(@NotNull m.a event) {
                super(null);
                Intrinsics.checkNotNullParameter(event, "event");
                this.f24688a = event;
            }

            public static /* synthetic */ a copy$default(a aVar, m.a aVar2, int i10, Object obj) {
                if ((i10 & 1) != 0) {
                    aVar2 = aVar.f24688a;
                }
                return aVar.copy(aVar2);
            }

            @NotNull
            public final m.a component1() {
                return this.f24688a;
            }

            @NotNull
            public final a copy(@NotNull m.a event) {
                Intrinsics.checkNotNullParameter(event, "event");
                return new a(event);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof a) && Intrinsics.areEqual(this.f24688a, ((a) obj).f24688a);
            }

            @NotNull
            public final m.a getEvent() {
                return this.f24688a;
            }

            public int hashCode() {
                return this.f24688a.hashCode();
            }

            @NotNull
            public String toString() {
                return "Event(event=" + this.f24688a + ')';
            }
        }

        /* JADX INFO: renamed from: fa.b$d$b, reason: collision with other inner class name */
        public static final class C0367b extends d {

            @NotNull
            public static final C0367b INSTANCE = new C0367b();

            public C0367b() {
                super(null);
            }
        }

        public /* synthetic */ d(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public d() {
            super(null);
        }
    }

    public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public b() {
    }
}
