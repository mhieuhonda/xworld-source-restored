package z8;

import androidx.core.view.a1;
import com.google.android.gms.auth.api.proxy.AuthApiStatusCodes;
import com.reown.android.internal.common.model.type.Error;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public abstract class a implements Error {

    /* JADX INFO: renamed from: z8.a$a, reason: collision with other inner class name */
    public static abstract class AbstractC0719a extends a {

        /* JADX INFO: renamed from: z8.a$a$a, reason: collision with other inner class name */
        public static final class C0720a extends AbstractC0719a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final String f48106a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final int f48107b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0720a(@NotNull String message) {
                super(null);
                Intrinsics.checkNotNullParameter(message, "message");
                this.f48106a = message;
                this.f48107b = 5201;
            }

            public static /* synthetic */ C0720a copy$default(C0720a c0720a, String str, int i10, Object obj) {
                if ((i10 & 1) != 0) {
                    str = c0720a.f48106a;
                }
                return c0720a.copy(str);
            }

            @NotNull
            public final String component1() {
                return this.f48106a;
            }

            @NotNull
            public final C0720a copy(@NotNull String message) {
                Intrinsics.checkNotNullParameter(message, "message");
                return new C0720a(message);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof C0720a) && Intrinsics.areEqual(this.f48106a, ((C0720a) obj).f48106a);
            }

            @Override // com.reown.android.internal.common.model.type.Error
            public int getCode() {
                return this.f48107b;
            }

            @Override // com.reown.android.internal.common.model.type.Error
            @NotNull
            public String getMessage() {
                return this.f48106a;
            }

            public int hashCode() {
                return this.f48106a.hashCode();
            }

            @NotNull
            public String toString() {
                return "EmptySessionNamespaces(message=" + this.f48106a + ")";
            }
        }

        /* JADX INFO: renamed from: z8.a$a$b */
        public static final class b extends AbstractC0719a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final String f48108a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final int f48109b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(@NotNull String message) {
                super(null);
                Intrinsics.checkNotNullParameter(message, "message");
                this.f48108a = message;
                this.f48109b = 5200;
            }

            public static /* synthetic */ b copy$default(b bVar, String str, int i10, Object obj) {
                if ((i10 & 1) != 0) {
                    str = bVar.f48108a;
                }
                return bVar.copy(str);
            }

            @NotNull
            public final String component1() {
                return this.f48108a;
            }

            @NotNull
            public final b copy(@NotNull String message) {
                Intrinsics.checkNotNullParameter(message, "message");
                return new b(message);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof b) && Intrinsics.areEqual(this.f48108a, ((b) obj).f48108a);
            }

            @Override // com.reown.android.internal.common.model.type.Error
            public int getCode() {
                return this.f48109b;
            }

            @Override // com.reown.android.internal.common.model.type.Error
            @NotNull
            public String getMessage() {
                return this.f48108a;
            }

            public int hashCode() {
                return this.f48108a.hashCode();
            }

            @NotNull
            public String toString() {
                return "InvalidSessionPropertiesObject(message=" + this.f48108a + ")";
            }
        }

        /* JADX INFO: renamed from: z8.a$a$c */
        public static final class c extends AbstractC0719a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final String f48110a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final int f48111b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(@NotNull String message) {
                super(null);
                Intrinsics.checkNotNullParameter(message, "message");
                this.f48110a = message;
                this.f48111b = 5100;
            }

            public static /* synthetic */ c copy$default(c cVar, String str, int i10, Object obj) {
                if ((i10 & 1) != 0) {
                    str = cVar.f48110a;
                }
                return cVar.copy(str);
            }

            @NotNull
            public final String component1() {
                return this.f48110a;
            }

            @NotNull
            public final c copy(@NotNull String message) {
                Intrinsics.checkNotNullParameter(message, "message");
                return new c(message);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof c) && Intrinsics.areEqual(this.f48110a, ((c) obj).f48110a);
            }

            @Override // com.reown.android.internal.common.model.type.Error
            public int getCode() {
                return this.f48111b;
            }

            @Override // com.reown.android.internal.common.model.type.Error
            @NotNull
            public String getMessage() {
                return this.f48110a;
            }

            public int hashCode() {
                return this.f48110a.hashCode();
            }

            @NotNull
            public String toString() {
                return "UnsupportedChains(message=" + this.f48110a + ")";
            }
        }

        /* JADX INFO: renamed from: z8.a$a$d */
        public static final class d extends AbstractC0719a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final String f48112a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final int f48113b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d(@NotNull String message) {
                super(null);
                Intrinsics.checkNotNullParameter(message, "message");
                this.f48112a = message;
                this.f48113b = 5104;
            }

            public static /* synthetic */ d copy$default(d dVar, String str, int i10, Object obj) {
                if ((i10 & 1) != 0) {
                    str = dVar.f48112a;
                }
                return dVar.copy(str);
            }

            @NotNull
            public final String component1() {
                return this.f48112a;
            }

            @NotNull
            public final d copy(@NotNull String message) {
                Intrinsics.checkNotNullParameter(message, "message");
                return new d(message);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof d) && Intrinsics.areEqual(this.f48112a, ((d) obj).f48112a);
            }

            @Override // com.reown.android.internal.common.model.type.Error
            public int getCode() {
                return this.f48113b;
            }

            @Override // com.reown.android.internal.common.model.type.Error
            @NotNull
            public String getMessage() {
                return this.f48112a;
            }

            public int hashCode() {
                return this.f48112a.hashCode();
            }

            @NotNull
            public String toString() {
                return "UnsupportedNamespaceKey(message=" + this.f48112a + ")";
            }
        }

        /* JADX INFO: renamed from: z8.a$a$e */
        public static final class e extends AbstractC0719a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final String f48114a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final int f48115b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public e(@NotNull String message) {
                super(null);
                Intrinsics.checkNotNullParameter(message, "message");
                this.f48114a = message;
                this.f48115b = 5000;
            }

            public static /* synthetic */ e copy$default(e eVar, String str, int i10, Object obj) {
                if ((i10 & 1) != 0) {
                    str = eVar.f48114a;
                }
                return eVar.copy(str);
            }

            @NotNull
            public final String component1() {
                return this.f48114a;
            }

            @NotNull
            public final e copy(@NotNull String message) {
                Intrinsics.checkNotNullParameter(message, "message");
                return new e(message);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof e) && Intrinsics.areEqual(this.f48114a, ((e) obj).f48114a);
            }

            @Override // com.reown.android.internal.common.model.type.Error
            public int getCode() {
                return this.f48115b;
            }

            @Override // com.reown.android.internal.common.model.type.Error
            @NotNull
            public String getMessage() {
                return this.f48114a;
            }

            public int hashCode() {
                return this.f48114a.hashCode();
            }

            @NotNull
            public String toString() {
                return "UserRejected(message=" + this.f48114a + ")";
            }
        }

        /* JADX INFO: renamed from: z8.a$a$f */
        public static final class f extends AbstractC0719a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final String f48116a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final int f48117b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public f(@NotNull String message) {
                super(null);
                Intrinsics.checkNotNullParameter(message, "message");
                this.f48116a = message;
                this.f48117b = 5001;
            }

            public static /* synthetic */ f copy$default(f fVar, String str, int i10, Object obj) {
                if ((i10 & 1) != 0) {
                    str = fVar.f48116a;
                }
                return fVar.copy(str);
            }

            @NotNull
            public final String component1() {
                return this.f48116a;
            }

            @NotNull
            public final f copy(@NotNull String message) {
                Intrinsics.checkNotNullParameter(message, "message");
                return new f(message);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof f) && Intrinsics.areEqual(this.f48116a, ((f) obj).f48116a);
            }

            @Override // com.reown.android.internal.common.model.type.Error
            public int getCode() {
                return this.f48117b;
            }

            @Override // com.reown.android.internal.common.model.type.Error
            @NotNull
            public String getMessage() {
                return this.f48116a;
            }

            public int hashCode() {
                return this.f48116a.hashCode();
            }

            @NotNull
            public String toString() {
                return "UserRejectedChains(message=" + this.f48116a + ")";
            }
        }

        /* JADX INFO: renamed from: z8.a$a$g */
        public static final class g extends AbstractC0719a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final String f48118a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final int f48119b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public g(@NotNull String message) {
                super(null);
                Intrinsics.checkNotNullParameter(message, "message");
                this.f48118a = message;
                this.f48119b = 5003;
            }

            public static /* synthetic */ g copy$default(g gVar, String str, int i10, Object obj) {
                if ((i10 & 1) != 0) {
                    str = gVar.f48118a;
                }
                return gVar.copy(str);
            }

            @NotNull
            public final String component1() {
                return this.f48118a;
            }

            @NotNull
            public final g copy(@NotNull String message) {
                Intrinsics.checkNotNullParameter(message, "message");
                return new g(message);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof g) && Intrinsics.areEqual(this.f48118a, ((g) obj).f48118a);
            }

            @Override // com.reown.android.internal.common.model.type.Error
            public int getCode() {
                return this.f48119b;
            }

            @Override // com.reown.android.internal.common.model.type.Error
            @NotNull
            public String getMessage() {
                return this.f48118a;
            }

            public int hashCode() {
                return this.f48118a.hashCode();
            }

            @NotNull
            public String toString() {
                return "UserRejectedEvents(message=" + this.f48118a + ")";
            }
        }

        /* JADX INFO: renamed from: z8.a$a$h */
        public static final class h extends AbstractC0719a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final String f48120a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final int f48121b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public h(@NotNull String message) {
                super(null);
                Intrinsics.checkNotNullParameter(message, "message");
                this.f48120a = message;
                this.f48121b = 5002;
            }

            public static /* synthetic */ h copy$default(h hVar, String str, int i10, Object obj) {
                if ((i10 & 1) != 0) {
                    str = hVar.f48120a;
                }
                return hVar.copy(str);
            }

            @NotNull
            public final String component1() {
                return this.f48120a;
            }

            @NotNull
            public final h copy(@NotNull String message) {
                Intrinsics.checkNotNullParameter(message, "message");
                return new h(message);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof h) && Intrinsics.areEqual(this.f48120a, ((h) obj).f48120a);
            }

            @Override // com.reown.android.internal.common.model.type.Error
            public int getCode() {
                return this.f48121b;
            }

            @Override // com.reown.android.internal.common.model.type.Error
            @NotNull
            public String getMessage() {
                return this.f48120a;
            }

            public int hashCode() {
                return this.f48120a.hashCode();
            }

            @NotNull
            public String toString() {
                return "UserRejectedMethods(message=" + this.f48120a + ")";
            }
        }

        public /* synthetic */ AbstractC0719a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public AbstractC0719a() {
            super(null);
        }
    }

    public static abstract class b extends a {

        /* JADX INFO: renamed from: z8.a$b$a, reason: collision with other inner class name */
        public static final class C0721a extends b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final String f48122a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final int f48123b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0721a(@NotNull String message) {
                super(null);
                Intrinsics.checkNotNullParameter(message, "message");
                this.f48122a = message;
                this.f48123b = 4001;
            }

            public static /* synthetic */ C0721a copy$default(C0721a c0721a, String str, int i10, Object obj) {
                if ((i10 & 1) != 0) {
                    str = c0721a.f48122a;
                }
                return c0721a.copy(str);
            }

            @NotNull
            public final String component1() {
                return this.f48122a;
            }

            @NotNull
            public final C0721a copy(@NotNull String message) {
                Intrinsics.checkNotNullParameter(message, "message");
                return new C0721a(message);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof C0721a) && Intrinsics.areEqual(this.f48122a, ((C0721a) obj).f48122a);
            }

            @Override // com.reown.android.internal.common.model.type.Error
            public int getCode() {
                return this.f48123b;
            }

            @Override // com.reown.android.internal.common.model.type.Error
            @NotNull
            public String getMessage() {
                return this.f48122a;
            }

            public int hashCode() {
                return this.f48122a.hashCode();
            }

            @NotNull
            public String toString() {
                return "UserRejectedRequest(message=" + this.f48122a + ")";
            }
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public b() {
            super(null);
        }
    }

    public static abstract class c extends a {

        /* JADX INFO: renamed from: z8.a$c$a, reason: collision with other inner class name */
        public static final class C0722a extends c {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final String f48124a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final String f48125b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final int f48126c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0722a(@NotNull String reason) {
                super(null);
                Intrinsics.checkNotNullParameter(reason, "reason");
                this.f48124a = reason;
                this.f48125b = "Invalid Session Settle Request: " + reason;
                this.f48126c = 7000;
            }

            public static /* synthetic */ C0722a copy$default(C0722a c0722a, String str, int i10, Object obj) {
                if ((i10 & 1) != 0) {
                    str = c0722a.f48124a;
                }
                return c0722a.copy(str);
            }

            @NotNull
            public final String component1() {
                return this.f48124a;
            }

            @NotNull
            public final C0722a copy(@NotNull String reason) {
                Intrinsics.checkNotNullParameter(reason, "reason");
                return new C0722a(reason);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof C0722a) && Intrinsics.areEqual(this.f48124a, ((C0722a) obj).f48124a);
            }

            @Override // com.reown.android.internal.common.model.type.Error
            public int getCode() {
                return this.f48126c;
            }

            @Override // com.reown.android.internal.common.model.type.Error
            @NotNull
            public String getMessage() {
                return this.f48125b;
            }

            @NotNull
            public final String getReason() {
                return this.f48124a;
            }

            public int hashCode() {
                return this.f48124a.hashCode();
            }

            @NotNull
            public String toString() {
                return "SessionSettlementFailed(reason=" + this.f48124a + ")";
            }
        }

        public /* synthetic */ c(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public c() {
            super(null);
        }
    }

    public static abstract class d extends a {

        /* JADX INFO: renamed from: z8.a$d$a, reason: collision with other inner class name */
        public static final class C0723a extends d {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final String f48127a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final String f48128b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final int f48129c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0723a(@NotNull String reason) {
                super(null);
                Intrinsics.checkNotNullParameter(reason, "reason");
                this.f48127a = reason;
                this.f48128b = "Invalid event request: " + reason;
                this.f48129c = 1002;
            }

            public static /* synthetic */ C0723a copy$default(C0723a c0723a, String str, int i10, Object obj) {
                if ((i10 & 1) != 0) {
                    str = c0723a.f48127a;
                }
                return c0723a.copy(str);
            }

            @NotNull
            public final String component1() {
                return this.f48127a;
            }

            @NotNull
            public final C0723a copy(@NotNull String reason) {
                Intrinsics.checkNotNullParameter(reason, "reason");
                return new C0723a(reason);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof C0723a) && Intrinsics.areEqual(this.f48127a, ((C0723a) obj).f48127a);
            }

            @Override // com.reown.android.internal.common.model.type.Error
            public int getCode() {
                return this.f48129c;
            }

            @Override // com.reown.android.internal.common.model.type.Error
            @NotNull
            public String getMessage() {
                return this.f48128b;
            }

            @NotNull
            public final String getReason() {
                return this.f48127a;
            }

            public int hashCode() {
                return this.f48127a.hashCode();
            }

            @NotNull
            public String toString() {
                return "Event(reason=" + this.f48127a + ")";
            }
        }

        public static final class b extends d {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final String f48130a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final String f48131b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final int f48132c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(@NotNull String reason) {
                super(null);
                Intrinsics.checkNotNullParameter(reason, "reason");
                this.f48130a = reason;
                this.f48131b = "Invalid session extend request: " + reason;
                this.f48132c = a1.TYPE_WAIT;
            }

            public static /* synthetic */ b copy$default(b bVar, String str, int i10, Object obj) {
                if ((i10 & 1) != 0) {
                    str = bVar.f48130a;
                }
                return bVar.copy(str);
            }

            @NotNull
            public final String component1() {
                return this.f48130a;
            }

            @NotNull
            public final b copy(@NotNull String reason) {
                Intrinsics.checkNotNullParameter(reason, "reason");
                return new b(reason);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof b) && Intrinsics.areEqual(this.f48130a, ((b) obj).f48130a);
            }

            @Override // com.reown.android.internal.common.model.type.Error
            public int getCode() {
                return this.f48132c;
            }

            @Override // com.reown.android.internal.common.model.type.Error
            @NotNull
            public String getMessage() {
                return this.f48131b;
            }

            @NotNull
            public final String getReason() {
                return this.f48130a;
            }

            public int hashCode() {
                return this.f48130a.hashCode();
            }

            @NotNull
            public String toString() {
                return "ExtendRequest(reason=" + this.f48130a + ")";
            }
        }

        public static final class c extends d {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final String f48133a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final String f48134b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final int f48135c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(@NotNull String reason) {
                super(null);
                Intrinsics.checkNotNullParameter(reason, "reason");
                this.f48133a = reason;
                this.f48134b = "Invalid session request: " + reason;
                this.f48135c = 1001;
            }

            public static /* synthetic */ c copy$default(c cVar, String str, int i10, Object obj) {
                if ((i10 & 1) != 0) {
                    str = cVar.f48133a;
                }
                return cVar.copy(str);
            }

            @NotNull
            public final String component1() {
                return this.f48133a;
            }

            @NotNull
            public final c copy(@NotNull String reason) {
                Intrinsics.checkNotNullParameter(reason, "reason");
                return new c(reason);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof c) && Intrinsics.areEqual(this.f48133a, ((c) obj).f48133a);
            }

            @Override // com.reown.android.internal.common.model.type.Error
            public int getCode() {
                return this.f48135c;
            }

            @Override // com.reown.android.internal.common.model.type.Error
            @NotNull
            public String getMessage() {
                return this.f48134b;
            }

            @NotNull
            public final String getReason() {
                return this.f48133a;
            }

            public int hashCode() {
                return this.f48133a.hashCode();
            }

            @NotNull
            public String toString() {
                return "Method(reason=" + this.f48133a + ")";
            }
        }

        /* JADX INFO: renamed from: z8.a$d$d, reason: collision with other inner class name */
        public static final class C0724d extends d {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final String f48136a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final String f48137b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final int f48138c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0724d(@NotNull String reason) {
                super(null);
                Intrinsics.checkNotNullParameter(reason, "reason");
                this.f48136a = reason;
                this.f48137b = "Invalid update namespace request: " + reason;
                this.f48138c = 1003;
            }

            public static /* synthetic */ C0724d copy$default(C0724d c0724d, String str, int i10, Object obj) {
                if ((i10 & 1) != 0) {
                    str = c0724d.f48136a;
                }
                return c0724d.copy(str);
            }

            @NotNull
            public final String component1() {
                return this.f48136a;
            }

            @NotNull
            public final C0724d copy(@NotNull String reason) {
                Intrinsics.checkNotNullParameter(reason, "reason");
                return new C0724d(reason);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof C0724d) && Intrinsics.areEqual(this.f48136a, ((C0724d) obj).f48136a);
            }

            @Override // com.reown.android.internal.common.model.type.Error
            public int getCode() {
                return this.f48138c;
            }

            @Override // com.reown.android.internal.common.model.type.Error
            @NotNull
            public String getMessage() {
                return this.f48137b;
            }

            @NotNull
            public final String getReason() {
                return this.f48136a;
            }

            public int hashCode() {
                return this.f48136a.hashCode();
            }

            @NotNull
            public String toString() {
                return "UpdateRequest(reason=" + this.f48136a + ")";
            }
        }

        public /* synthetic */ d(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public d() {
            super(null);
        }
    }

    public static abstract class e extends a {

        /* JADX INFO: renamed from: z8.a$e$a, reason: collision with other inner class name */
        public static final class C0725a extends e {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final String f48139a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final String f48140b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final int f48141c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0725a(@NotNull String reason) {
                super(null);
                Intrinsics.checkNotNullParameter(reason, "reason");
                this.f48139a = reason;
                this.f48140b = "Unauthorized event request: " + reason;
                this.f48141c = AuthApiStatusCodes.AUTH_API_CLIENT_ERROR;
            }

            public static /* synthetic */ C0725a copy$default(C0725a c0725a, String str, int i10, Object obj) {
                if ((i10 & 1) != 0) {
                    str = c0725a.f48139a;
                }
                return c0725a.copy(str);
            }

            @NotNull
            public final String component1() {
                return this.f48139a;
            }

            @NotNull
            public final C0725a copy(@NotNull String reason) {
                Intrinsics.checkNotNullParameter(reason, "reason");
                return new C0725a(reason);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof C0725a) && Intrinsics.areEqual(this.f48139a, ((C0725a) obj).f48139a);
            }

            @Override // com.reown.android.internal.common.model.type.Error
            public int getCode() {
                return this.f48141c;
            }

            @Override // com.reown.android.internal.common.model.type.Error
            @NotNull
            public String getMessage() {
                return this.f48140b;
            }

            @NotNull
            public final String getReason() {
                return this.f48139a;
            }

            public int hashCode() {
                return this.f48139a.hashCode();
            }

            @NotNull
            public String toString() {
                return "Event(reason=" + this.f48139a + ")";
            }
        }

        public static final class b extends e {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final String f48142a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final String f48143b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final int f48144c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(@NotNull String reason) {
                super(null);
                Intrinsics.checkNotNullParameter(reason, "reason");
                this.f48142a = reason;
                this.f48143b = "Unauthorized session request: " + reason;
                this.f48144c = AuthApiStatusCodes.AUTH_API_ACCESS_FORBIDDEN;
            }

            public static /* synthetic */ b copy$default(b bVar, String str, int i10, Object obj) {
                if ((i10 & 1) != 0) {
                    str = bVar.f48142a;
                }
                return bVar.copy(str);
            }

            @NotNull
            public final String component1() {
                return this.f48142a;
            }

            @NotNull
            public final b copy(@NotNull String reason) {
                Intrinsics.checkNotNullParameter(reason, "reason");
                return new b(reason);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof b) && Intrinsics.areEqual(this.f48142a, ((b) obj).f48142a);
            }

            @Override // com.reown.android.internal.common.model.type.Error
            public int getCode() {
                return this.f48144c;
            }

            @Override // com.reown.android.internal.common.model.type.Error
            @NotNull
            public String getMessage() {
                return this.f48143b;
            }

            @NotNull
            public final String getReason() {
                return this.f48142a;
            }

            public int hashCode() {
                return this.f48142a.hashCode();
            }

            @NotNull
            public String toString() {
                return "Method(reason=" + this.f48142a + ")";
            }
        }

        public static final class c extends e {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final String f48145a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final String f48146b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final int f48147c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(@NotNull String sequence) {
                super(null);
                Intrinsics.checkNotNullParameter(sequence, "sequence");
                this.f48145a = sequence;
                this.f48146b = "Unauthorized update " + sequence + " namespace request";
                this.f48147c = AuthApiStatusCodes.AUTH_API_SERVER_ERROR;
            }

            public static /* synthetic */ c copy$default(c cVar, String str, int i10, Object obj) {
                if ((i10 & 1) != 0) {
                    str = cVar.f48145a;
                }
                return cVar.copy(str);
            }

            @NotNull
            public final String component1() {
                return this.f48145a;
            }

            @NotNull
            public final c copy(@NotNull String sequence) {
                Intrinsics.checkNotNullParameter(sequence, "sequence");
                return new c(sequence);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof c) && Intrinsics.areEqual(this.f48145a, ((c) obj).f48145a);
            }

            @Override // com.reown.android.internal.common.model.type.Error
            public int getCode() {
                return this.f48147c;
            }

            @Override // com.reown.android.internal.common.model.type.Error
            @NotNull
            public String getMessage() {
                return this.f48146b;
            }

            @NotNull
            public final String getSequence() {
                return this.f48145a;
            }

            public int hashCode() {
                return this.f48145a.hashCode();
            }

            @NotNull
            public String toString() {
                return "UpdateRequest(sequence=" + this.f48145a + ")";
            }
        }

        public /* synthetic */ e(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public e() {
            super(null);
        }
    }

    public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public a() {
    }
}
