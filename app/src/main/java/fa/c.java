package fa;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public interface c extends gk.b {

    public static abstract class a {

        /* JADX INFO: renamed from: fa.c$a$a, reason: collision with other inner class name */
        public static final class C0368a extends a {

            @NotNull
            public static final C0368a INSTANCE = new C0368a();

            public C0368a() {
                super(null);
            }
        }

        public static final class b extends a {

            @NotNull
            public static final b INSTANCE = new b();

            public b() {
                super(null);
            }
        }

        /* JADX INFO: renamed from: fa.c$a$c, reason: collision with other inner class name */
        public static abstract class AbstractC0369c extends a {

            /* JADX INFO: renamed from: fa.c$a$c$a, reason: collision with other inner class name */
            public static final class C0370a extends AbstractC0369c {

                @NotNull
                public static final C0370a INSTANCE = new C0370a();

                public C0370a() {
                    super(null);
                }
            }

            /* JADX INFO: renamed from: fa.c$a$c$b */
            public static final class b extends AbstractC0369c {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final i f24689a;

                /* JADX WARN: Multi-variable type inference failed */
                public b() {
                    this(null, 1, 0 == true ? 1 : 0);
                }

                public static /* synthetic */ b copy$default(b bVar, i iVar, int i10, Object obj) {
                    if ((i10 & 1) != 0) {
                        iVar = bVar.f24689a;
                    }
                    return bVar.copy(iVar);
                }

                @NotNull
                public final i component1() {
                    return this.f24689a;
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
                    return (obj instanceof b) && Intrinsics.areEqual(this.f24689a, ((b) obj).f24689a);
                }

                @NotNull
                public final i getShutdownReason() {
                    return this.f24689a;
                }

                public int hashCode() {
                    return this.f24689a.hashCode();
                }

                @NotNull
                public String toString() {
                    return "WithReason(shutdownReason=" + this.f24689a + ')';
                }

                public /* synthetic */ b(i iVar, int i10, DefaultConstructorMarker defaultConstructorMarker) {
                    this((i10 & 1) != 0 ? i.GRACEFUL : iVar);
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public b(@NotNull i shutdownReason) {
                    super(null);
                    Intrinsics.checkNotNullParameter(shutdownReason, "shutdownReason");
                    this.f24689a = shutdownReason;
                }
            }

            public /* synthetic */ AbstractC0369c(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public AbstractC0369c() {
                super(null);
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    @NotNull
    c combineWith(@NotNull c... cVarArr);

    @Override // gk.b
    /* synthetic */ void subscribe(gk.c cVar);
}
