package t8;

import a2.k;
import androidx.compose.animation.f;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public abstract class a {

    /* JADX INFO: renamed from: t8.a$a, reason: collision with other inner class name */
    public static abstract class AbstractC0666a extends a {

        /* JADX INFO: renamed from: t8.a$a$a, reason: collision with other inner class name */
        public static abstract class AbstractC0667a extends AbstractC0666a {
            public /* synthetic */ AbstractC0667a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* JADX INFO: renamed from: t8.a$a$a$a, reason: collision with other inner class name */
            public static final class C0668a extends AbstractC0667a {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final long f45921a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final String f45922b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final boolean f45923c;

                public /* synthetic */ C0668a(long j10, String str, boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
                    this(j10, (i10 & 2) != 0 ? "2.0" : str, z10);
                }

                public static /* synthetic */ C0668a copy$default(C0668a c0668a, long j10, String str, boolean z10, int i10, Object obj) {
                    if ((i10 & 1) != 0) {
                        j10 = c0668a.f45921a;
                    }
                    if ((i10 & 2) != 0) {
                        str = c0668a.f45922b;
                    }
                    if ((i10 & 4) != 0) {
                        z10 = c0668a.f45923c;
                    }
                    return c0668a.copy(j10, str, z10);
                }

                public final long component1() {
                    return this.f45921a;
                }

                @NotNull
                public final String component2() {
                    return this.f45922b;
                }

                public final boolean component3() {
                    return this.f45923c;
                }

                @NotNull
                public final C0668a copy(long j10, @NotNull String jsonrpc, boolean z10) {
                    Intrinsics.checkNotNullParameter(jsonrpc, "jsonrpc");
                    return new C0668a(j10, jsonrpc, z10);
                }

                public boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    if (!(obj instanceof C0668a)) {
                        return false;
                    }
                    C0668a c0668a = (C0668a) obj;
                    return this.f45921a == c0668a.f45921a && Intrinsics.areEqual(this.f45922b, c0668a.f45922b) && this.f45923c == c0668a.f45923c;
                }

                @Override // t8.a.AbstractC0666a
                public long getId() {
                    return this.f45921a;
                }

                @Override // t8.a.AbstractC0666a
                @NotNull
                public String getJsonrpc() {
                    return this.f45922b;
                }

                public final boolean getResult() {
                    return this.f45923c;
                }

                public int hashCode() {
                    return (((k.a(this.f45921a) * 31) + this.f45922b.hashCode()) * 31) + androidx.compose.animation.f.a(this.f45923c);
                }

                @NotNull
                public String toString() {
                    return "Acknowledgement(id=" + this.f45921a + ", jsonrpc=" + this.f45922b + ", result=" + this.f45923c + ")";
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C0668a(long j10, @NotNull String jsonrpc, boolean z10) {
                    super(null);
                    Intrinsics.checkNotNullParameter(jsonrpc, "jsonrpc");
                    this.f45921a = j10;
                    this.f45922b = jsonrpc;
                    this.f45923c = z10;
                }
            }

            public AbstractC0667a() {
                super(null);
            }
        }

        /* JADX INFO: renamed from: t8.a$a$b */
        public static abstract class b extends AbstractC0666a {
            public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* JADX INFO: renamed from: t8.a$a$b$a, reason: collision with other inner class name */
            public static final class C0669a extends b {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final long f45924a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final String f45925b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final boolean f45926c;

                public /* synthetic */ C0669a(long j10, String str, boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
                    this(j10, (i10 & 2) != 0 ? "2.0" : str, z10);
                }

                public static /* synthetic */ C0669a copy$default(C0669a c0669a, long j10, String str, boolean z10, int i10, Object obj) {
                    if ((i10 & 1) != 0) {
                        j10 = c0669a.f45924a;
                    }
                    if ((i10 & 2) != 0) {
                        str = c0669a.f45925b;
                    }
                    if ((i10 & 4) != 0) {
                        z10 = c0669a.f45926c;
                    }
                    return c0669a.copy(j10, str, z10);
                }

                public final long component1() {
                    return this.f45924a;
                }

                @NotNull
                public final String component2() {
                    return this.f45925b;
                }

                public final boolean component3() {
                    return this.f45926c;
                }

                @NotNull
                public final C0669a copy(long j10, @NotNull String jsonrpc, boolean z10) {
                    Intrinsics.checkNotNullParameter(jsonrpc, "jsonrpc");
                    return new C0669a(j10, jsonrpc, z10);
                }

                public boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    if (!(obj instanceof C0669a)) {
                        return false;
                    }
                    C0669a c0669a = (C0669a) obj;
                    return this.f45924a == c0669a.f45924a && Intrinsics.areEqual(this.f45925b, c0669a.f45925b) && this.f45926c == c0669a.f45926c;
                }

                @Override // t8.a.AbstractC0666a
                public long getId() {
                    return this.f45924a;
                }

                @Override // t8.a.AbstractC0666a
                @NotNull
                public String getJsonrpc() {
                    return this.f45925b;
                }

                public final boolean getResult() {
                    return this.f45926c;
                }

                public int hashCode() {
                    return (((k.a(this.f45924a) * 31) + this.f45925b.hashCode()) * 31) + androidx.compose.animation.f.a(this.f45926c);
                }

                @NotNull
                public String toString() {
                    return "Acknowledgement(id=" + this.f45924a + ", jsonrpc=" + this.f45925b + ", result=" + this.f45926c + ")";
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C0669a(long j10, @NotNull String jsonrpc, boolean z10) {
                    super(null);
                    Intrinsics.checkNotNullParameter(jsonrpc, "jsonrpc");
                    this.f45924a = j10;
                    this.f45925b = jsonrpc;
                    this.f45926c = z10;
                }
            }

            public b() {
                super(null);
            }
        }

        /* JADX INFO: renamed from: t8.a$a$c */
        public static abstract class c extends AbstractC0666a {
            public /* synthetic */ c(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* JADX INFO: renamed from: t8.a$a$c$a, reason: collision with other inner class name */
            public static final class C0670a extends c {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final long f45927a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final String f45928b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final boolean f45929c;

                public /* synthetic */ C0670a(long j10, String str, boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
                    this(j10, (i10 & 2) != 0 ? "2.0" : str, z10);
                }

                public static /* synthetic */ C0670a copy$default(C0670a c0670a, long j10, String str, boolean z10, int i10, Object obj) {
                    if ((i10 & 1) != 0) {
                        j10 = c0670a.f45927a;
                    }
                    if ((i10 & 2) != 0) {
                        str = c0670a.f45928b;
                    }
                    if ((i10 & 4) != 0) {
                        z10 = c0670a.f45929c;
                    }
                    return c0670a.copy(j10, str, z10);
                }

                public final long component1() {
                    return this.f45927a;
                }

                @NotNull
                public final String component2() {
                    return this.f45928b;
                }

                public final boolean component3() {
                    return this.f45929c;
                }

                @NotNull
                public final C0670a copy(long j10, @NotNull String jsonrpc, boolean z10) {
                    Intrinsics.checkNotNullParameter(jsonrpc, "jsonrpc");
                    return new C0670a(j10, jsonrpc, z10);
                }

                public boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    if (!(obj instanceof C0670a)) {
                        return false;
                    }
                    C0670a c0670a = (C0670a) obj;
                    return this.f45927a == c0670a.f45927a && Intrinsics.areEqual(this.f45928b, c0670a.f45928b) && this.f45929c == c0670a.f45929c;
                }

                @Override // t8.a.AbstractC0666a
                public long getId() {
                    return this.f45927a;
                }

                @Override // t8.a.AbstractC0666a
                @NotNull
                public String getJsonrpc() {
                    return this.f45928b;
                }

                public final boolean getResult() {
                    return this.f45929c;
                }

                public int hashCode() {
                    return (((k.a(this.f45927a) * 31) + this.f45928b.hashCode()) * 31) + androidx.compose.animation.f.a(this.f45929c);
                }

                @NotNull
                public String toString() {
                    return "Acknowledgement(id=" + this.f45927a + ", jsonrpc=" + this.f45928b + ", result=" + this.f45929c + ")";
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C0670a(long j10, @NotNull String jsonrpc, boolean z10) {
                    super(null);
                    Intrinsics.checkNotNullParameter(jsonrpc, "jsonrpc");
                    this.f45927a = j10;
                    this.f45928b = jsonrpc;
                    this.f45929c = z10;
                }
            }

            public c() {
                super(null);
            }
        }

        /* JADX INFO: renamed from: t8.a$a$d */
        public static abstract class d extends AbstractC0666a {
            public /* synthetic */ d(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* JADX INFO: renamed from: t8.a$a$d$a, reason: collision with other inner class name */
            public static final class C0671a extends d {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final long f45930a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final String f45931b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final String f45932c;

                public /* synthetic */ C0671a(long j10, String str, String str2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
                    this(j10, (i10 & 2) != 0 ? "2.0" : str, str2);
                }

                public static /* synthetic */ C0671a copy$default(C0671a c0671a, long j10, String str, String str2, int i10, Object obj) {
                    if ((i10 & 1) != 0) {
                        j10 = c0671a.f45930a;
                    }
                    if ((i10 & 2) != 0) {
                        str = c0671a.f45931b;
                    }
                    if ((i10 & 4) != 0) {
                        str2 = c0671a.f45932c;
                    }
                    return c0671a.copy(j10, str, str2);
                }

                public final long component1() {
                    return this.f45930a;
                }

                @NotNull
                public final String component2() {
                    return this.f45931b;
                }

                @NotNull
                public final String component3() {
                    return this.f45932c;
                }

                @NotNull
                public final C0671a copy(long j10, @NotNull String jsonrpc, @NotNull String result) {
                    Intrinsics.checkNotNullParameter(jsonrpc, "jsonrpc");
                    Intrinsics.checkNotNullParameter(result, "result");
                    return new C0671a(j10, jsonrpc, result);
                }

                public boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    if (!(obj instanceof C0671a)) {
                        return false;
                    }
                    C0671a c0671a = (C0671a) obj;
                    return this.f45930a == c0671a.f45930a && Intrinsics.areEqual(this.f45931b, c0671a.f45931b) && Intrinsics.areEqual(this.f45932c, c0671a.f45932c);
                }

                @Override // t8.a.AbstractC0666a
                public long getId() {
                    return this.f45930a;
                }

                @Override // t8.a.AbstractC0666a
                @NotNull
                public String getJsonrpc() {
                    return this.f45931b;
                }

                @NotNull
                public final String getResult() {
                    return this.f45932c;
                }

                public int hashCode() {
                    return (((k.a(this.f45930a) * 31) + this.f45931b.hashCode()) * 31) + this.f45932c.hashCode();
                }

                @NotNull
                public String toString() {
                    return "Acknowledgement(id=" + this.f45930a + ", jsonrpc=" + this.f45931b + ", result=" + this.f45932c + ")";
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C0671a(long j10, @NotNull String jsonrpc, @NotNull String result) {
                    super(null);
                    Intrinsics.checkNotNullParameter(jsonrpc, "jsonrpc");
                    Intrinsics.checkNotNullParameter(result, "result");
                    this.f45930a = j10;
                    this.f45931b = jsonrpc;
                    this.f45932c = result;
                }
            }

            public d() {
                super(null);
            }
        }

        /* JADX INFO: renamed from: t8.a$a$e */
        public static abstract class e extends AbstractC0666a {
            public /* synthetic */ e(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public e() {
                super(null);
            }

            /* JADX INFO: renamed from: t8.a$a$e$a, reason: collision with other inner class name */
            public static final class C0672a extends e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final long f45933a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final String f45934b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final String f45935c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final C0673a f45936d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final String f45937e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                public final String f45938f;

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                public final int f45939g;

                /* JADX INFO: renamed from: h, reason: collision with root package name */
                public final long f45940h;

                /* JADX INFO: renamed from: i, reason: collision with root package name */
                public final String f45941i;

                /* JADX INFO: renamed from: t8.a$a$e$a$a, reason: collision with other inner class name */
                public static final class C0673a {

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    public final String f45942a;

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    public final C0674a f45943b;

                    /* JADX INFO: renamed from: t8.a$a$e$a$a$a, reason: collision with other inner class name */
                    public static final class C0674a {

                        /* JADX INFO: renamed from: a, reason: collision with root package name */
                        public final String f45944a;

                        /* JADX INFO: renamed from: b, reason: collision with root package name */
                        public final String f45945b;

                        /* JADX INFO: renamed from: c, reason: collision with root package name */
                        public final long f45946c;

                        /* JADX INFO: renamed from: d, reason: collision with root package name */
                        public final String f45947d;

                        /* JADX INFO: renamed from: e, reason: collision with root package name */
                        public final int f45948e;

                        public C0674a(@NotNull String topic, @NotNull String message, long j10, String str, int i10) {
                            Intrinsics.checkNotNullParameter(topic, "topic");
                            Intrinsics.checkNotNullParameter(message, "message");
                            this.f45944a = topic;
                            this.f45945b = message;
                            this.f45946c = j10;
                            this.f45947d = str;
                            this.f45948e = i10;
                        }

                        public static /* synthetic */ C0674a copy$default(C0674a c0674a, String str, String str2, long j10, String str3, int i10, int i11, Object obj) {
                            if ((i11 & 1) != 0) {
                                str = c0674a.f45944a;
                            }
                            if ((i11 & 2) != 0) {
                                str2 = c0674a.f45945b;
                            }
                            if ((i11 & 4) != 0) {
                                j10 = c0674a.f45946c;
                            }
                            if ((i11 & 8) != 0) {
                                str3 = c0674a.f45947d;
                            }
                            if ((i11 & 16) != 0) {
                                i10 = c0674a.f45948e;
                            }
                            long j11 = j10;
                            return c0674a.copy(str, str2, j11, str3, i10);
                        }

                        @NotNull
                        public final String component1() {
                            return this.f45944a;
                        }

                        @NotNull
                        public final String component2() {
                            return this.f45945b;
                        }

                        public final long component3() {
                            return this.f45946c;
                        }

                        public final String component4() {
                            return this.f45947d;
                        }

                        public final int component5() {
                            return this.f45948e;
                        }

                        @NotNull
                        public final C0674a copy(@NotNull String topic, @NotNull String message, long j10, String str, int i10) {
                            Intrinsics.checkNotNullParameter(topic, "topic");
                            Intrinsics.checkNotNullParameter(message, "message");
                            return new C0674a(topic, message, j10, str, i10);
                        }

                        public boolean equals(Object obj) {
                            if (this == obj) {
                                return true;
                            }
                            if (!(obj instanceof C0674a)) {
                                return false;
                            }
                            C0674a c0674a = (C0674a) obj;
                            return Intrinsics.areEqual(this.f45944a, c0674a.f45944a) && Intrinsics.areEqual(this.f45945b, c0674a.f45945b) && this.f45946c == c0674a.f45946c && Intrinsics.areEqual(this.f45947d, c0674a.f45947d) && this.f45948e == c0674a.f45948e;
                        }

                        public final String getAttestation() {
                            return this.f45947d;
                        }

                        @NotNull
                        public final String getMessage() {
                            return this.f45945b;
                        }

                        public final long getPublishedAt() {
                            return this.f45946c;
                        }

                        public final int getTag() {
                            return this.f45948e;
                        }

                        @NotNull
                        public final String getTopic() {
                            return this.f45944a;
                        }

                        public int hashCode() {
                            int iHashCode = ((((this.f45944a.hashCode() * 31) + this.f45945b.hashCode()) * 31) + k.a(this.f45946c)) * 31;
                            String str = this.f45947d;
                            return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.f45948e;
                        }

                        @NotNull
                        public String toString() {
                            return "SubscriptionData(topic=" + this.f45944a + ", message=" + this.f45945b + ", publishedAt=" + this.f45946c + ", attestation=" + this.f45947d + ", tag=" + this.f45948e + ")";
                        }
                    }

                    public C0673a(@NotNull String subscriptionId, @NotNull C0674a subscriptionData) {
                        Intrinsics.checkNotNullParameter(subscriptionId, "subscriptionId");
                        Intrinsics.checkNotNullParameter(subscriptionData, "subscriptionData");
                        this.f45942a = subscriptionId;
                        this.f45943b = subscriptionData;
                    }

                    public static /* synthetic */ C0673a copy$default(C0673a c0673a, String str, C0674a c0674a, int i10, Object obj) {
                        if ((i10 & 1) != 0) {
                            str = c0673a.f45942a;
                        }
                        if ((i10 & 2) != 0) {
                            c0674a = c0673a.f45943b;
                        }
                        return c0673a.copy(str, c0674a);
                    }

                    @NotNull
                    public final String component1() {
                        return this.f45942a;
                    }

                    @NotNull
                    public final C0674a component2() {
                        return this.f45943b;
                    }

                    @NotNull
                    public final C0673a copy(@NotNull String subscriptionId, @NotNull C0674a subscriptionData) {
                        Intrinsics.checkNotNullParameter(subscriptionId, "subscriptionId");
                        Intrinsics.checkNotNullParameter(subscriptionData, "subscriptionData");
                        return new C0673a(subscriptionId, subscriptionData);
                    }

                    public boolean equals(Object obj) {
                        if (this == obj) {
                            return true;
                        }
                        if (!(obj instanceof C0673a)) {
                            return false;
                        }
                        C0673a c0673a = (C0673a) obj;
                        return Intrinsics.areEqual(this.f45942a, c0673a.f45942a) && Intrinsics.areEqual(this.f45943b, c0673a.f45943b);
                    }

                    @NotNull
                    public final C0674a getSubscriptionData() {
                        return this.f45943b;
                    }

                    @NotNull
                    public final String getSubscriptionId() {
                        return this.f45942a;
                    }

                    public int hashCode() {
                        return (this.f45942a.hashCode() * 31) + this.f45943b.hashCode();
                    }

                    @NotNull
                    public String toString() {
                        return "Params(subscriptionId=" + this.f45942a + ", subscriptionData=" + this.f45943b + ")";
                    }
                }

                public /* synthetic */ C0672a(long j10, String str, String str2, C0673a c0673a, int i10, DefaultConstructorMarker defaultConstructorMarker) {
                    this(j10, (i10 & 2) != 0 ? "2.0" : str, (i10 & 4) != 0 ? "irn_subscription" : str2, c0673a);
                }

                public static /* synthetic */ C0672a copy$default(C0672a c0672a, long j10, String str, String str2, C0673a c0673a, int i10, Object obj) {
                    if ((i10 & 1) != 0) {
                        j10 = c0672a.f45933a;
                    }
                    long j11 = j10;
                    if ((i10 & 2) != 0) {
                        str = c0672a.f45934b;
                    }
                    String str3 = str;
                    if ((i10 & 4) != 0) {
                        str2 = c0672a.f45935c;
                    }
                    String str4 = str2;
                    if ((i10 & 8) != 0) {
                        c0673a = c0672a.f45936d;
                    }
                    return c0672a.copy(j11, str3, str4, c0673a);
                }

                public final long component1() {
                    return this.f45933a;
                }

                @NotNull
                public final String component2() {
                    return this.f45934b;
                }

                @NotNull
                public final String component3() {
                    return this.f45935c;
                }

                @NotNull
                public final C0673a component4() {
                    return this.f45936d;
                }

                @NotNull
                public final C0672a copy(long j10, @NotNull String jsonrpc, @NotNull String method, @NotNull C0673a params) {
                    Intrinsics.checkNotNullParameter(jsonrpc, "jsonrpc");
                    Intrinsics.checkNotNullParameter(method, "method");
                    Intrinsics.checkNotNullParameter(params, "params");
                    return new C0672a(j10, jsonrpc, method, params);
                }

                public boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    if (!(obj instanceof C0672a)) {
                        return false;
                    }
                    C0672a c0672a = (C0672a) obj;
                    return this.f45933a == c0672a.f45933a && Intrinsics.areEqual(this.f45934b, c0672a.f45934b) && Intrinsics.areEqual(this.f45935c, c0672a.f45935c) && Intrinsics.areEqual(this.f45936d, c0672a.f45936d);
                }

                public final String getAttestation() {
                    return this.f45941i;
                }

                @Override // t8.a.AbstractC0666a
                public long getId() {
                    return this.f45933a;
                }

                @Override // t8.a.AbstractC0666a
                @NotNull
                public String getJsonrpc() {
                    return this.f45934b;
                }

                @NotNull
                public final String getMessage() {
                    return this.f45938f;
                }

                @NotNull
                public final String getMethod() {
                    return this.f45935c;
                }

                @NotNull
                public final C0673a getParams() {
                    return this.f45936d;
                }

                public final long getPublishedAt() {
                    return this.f45940h;
                }

                @NotNull
                public final String getSubscriptionTopic() {
                    return this.f45937e;
                }

                public final int getTag() {
                    return this.f45939g;
                }

                public int hashCode() {
                    return (((((k.a(this.f45933a) * 31) + this.f45934b.hashCode()) * 31) + this.f45935c.hashCode()) * 31) + this.f45936d.hashCode();
                }

                @NotNull
                public String toString() {
                    return "Request(id=" + this.f45933a + ", jsonrpc=" + this.f45934b + ", method=" + this.f45935c + ", params=" + this.f45936d + ")";
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C0672a(long j10, @NotNull String jsonrpc, @NotNull String method, @NotNull C0673a params) {
                    super(null);
                    Intrinsics.checkNotNullParameter(jsonrpc, "jsonrpc");
                    Intrinsics.checkNotNullParameter(method, "method");
                    Intrinsics.checkNotNullParameter(params, "params");
                    this.f45933a = j10;
                    this.f45934b = jsonrpc;
                    this.f45935c = method;
                    this.f45936d = params;
                    this.f45937e = params.getSubscriptionData().getTopic();
                    this.f45938f = params.getSubscriptionData().getMessage();
                    this.f45939g = params.getSubscriptionData().getTag();
                    this.f45940h = params.getSubscriptionData().getPublishedAt();
                    this.f45941i = params.getSubscriptionData().getAttestation();
                }
            }
        }

        /* JADX INFO: renamed from: t8.a$a$f */
        public static abstract class f extends AbstractC0666a {
            public /* synthetic */ f(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* JADX INFO: renamed from: t8.a$a$f$a, reason: collision with other inner class name */
            public static final class C0675a extends f {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final long f45949a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final String f45950b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final boolean f45951c;

                public /* synthetic */ C0675a(long j10, String str, boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
                    this(j10, (i10 & 2) != 0 ? "2.0" : str, z10);
                }

                public static /* synthetic */ C0675a copy$default(C0675a c0675a, long j10, String str, boolean z10, int i10, Object obj) {
                    if ((i10 & 1) != 0) {
                        j10 = c0675a.f45949a;
                    }
                    if ((i10 & 2) != 0) {
                        str = c0675a.f45950b;
                    }
                    if ((i10 & 4) != 0) {
                        z10 = c0675a.f45951c;
                    }
                    return c0675a.copy(j10, str, z10);
                }

                public final long component1() {
                    return this.f45949a;
                }

                @NotNull
                public final String component2() {
                    return this.f45950b;
                }

                public final boolean component3() {
                    return this.f45951c;
                }

                @NotNull
                public final C0675a copy(long j10, @NotNull String jsonrpc, boolean z10) {
                    Intrinsics.checkNotNullParameter(jsonrpc, "jsonrpc");
                    return new C0675a(j10, jsonrpc, z10);
                }

                public boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    if (!(obj instanceof C0675a)) {
                        return false;
                    }
                    C0675a c0675a = (C0675a) obj;
                    return this.f45949a == c0675a.f45949a && Intrinsics.areEqual(this.f45950b, c0675a.f45950b) && this.f45951c == c0675a.f45951c;
                }

                @Override // t8.a.AbstractC0666a
                public long getId() {
                    return this.f45949a;
                }

                @Override // t8.a.AbstractC0666a
                @NotNull
                public String getJsonrpc() {
                    return this.f45950b;
                }

                public final boolean getResult() {
                    return this.f45951c;
                }

                public int hashCode() {
                    return (((k.a(this.f45949a) * 31) + this.f45950b.hashCode()) * 31) + androidx.compose.animation.f.a(this.f45951c);
                }

                @NotNull
                public String toString() {
                    return "Acknowledgement(id=" + this.f45949a + ", jsonrpc=" + this.f45950b + ", result=" + this.f45951c + ")";
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C0675a(long j10, @NotNull String jsonrpc, boolean z10) {
                    super(null);
                    Intrinsics.checkNotNullParameter(jsonrpc, "jsonrpc");
                    this.f45949a = j10;
                    this.f45950b = jsonrpc;
                    this.f45951c = z10;
                }
            }

            public f() {
                super(null);
            }
        }

        public /* synthetic */ AbstractC0666a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public abstract long getId();

        @NotNull
        public abstract String getJsonrpc();

        public AbstractC0666a() {
            super(null);
        }
    }

    public static abstract class b extends a {

        /* JADX INFO: renamed from: t8.a$b$a, reason: collision with other inner class name */
        public static final class C0676a extends b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final e f45952a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0676a(@NotNull e shutdownReason) {
                super(null);
                Intrinsics.checkNotNullParameter(shutdownReason, "shutdownReason");
                this.f45952a = shutdownReason;
            }

            public static /* synthetic */ C0676a copy$default(C0676a c0676a, e eVar, int i10, Object obj) {
                if ((i10 & 1) != 0) {
                    eVar = c0676a.f45952a;
                }
                return c0676a.copy(eVar);
            }

            @NotNull
            public final e component1() {
                return this.f45952a;
            }

            @NotNull
            public final C0676a copy(@NotNull e shutdownReason) {
                Intrinsics.checkNotNullParameter(shutdownReason, "shutdownReason");
                return new C0676a(shutdownReason);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof C0676a) && Intrinsics.areEqual(this.f45952a, ((C0676a) obj).f45952a);
            }

            @NotNull
            public final e getShutdownReason() {
                return this.f45952a;
            }

            public int hashCode() {
                return this.f45952a.hashCode();
            }

            @NotNull
            public String toString() {
                return "OnConnectionClosed(shutdownReason=" + this.f45952a + ")";
            }
        }

        /* JADX INFO: renamed from: t8.a$b$b, reason: collision with other inner class name */
        public static final class C0677b extends b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final e f45953a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0677b(@NotNull e shutdownReason) {
                super(null);
                Intrinsics.checkNotNullParameter(shutdownReason, "shutdownReason");
                this.f45953a = shutdownReason;
            }

            public static /* synthetic */ C0677b copy$default(C0677b c0677b, e eVar, int i10, Object obj) {
                if ((i10 & 1) != 0) {
                    eVar = c0677b.f45953a;
                }
                return c0677b.copy(eVar);
            }

            @NotNull
            public final e component1() {
                return this.f45953a;
            }

            @NotNull
            public final C0677b copy(@NotNull e shutdownReason) {
                Intrinsics.checkNotNullParameter(shutdownReason, "shutdownReason");
                return new C0677b(shutdownReason);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof C0677b) && Intrinsics.areEqual(this.f45953a, ((C0677b) obj).f45953a);
            }

            @NotNull
            public final e getShutdownReason() {
                return this.f45953a;
            }

            public int hashCode() {
                return this.f45953a.hashCode();
            }

            @NotNull
            public String toString() {
                return "OnConnectionClosing(shutdownReason=" + this.f45953a + ")";
            }
        }

        public static final class c extends b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final Throwable f45954a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(@NotNull Throwable throwable) {
                super(null);
                Intrinsics.checkNotNullParameter(throwable, "throwable");
                this.f45954a = throwable;
            }

            public static /* synthetic */ c copy$default(c cVar, Throwable th2, int i10, Object obj) {
                if ((i10 & 1) != 0) {
                    th2 = cVar.f45954a;
                }
                return cVar.copy(th2);
            }

            @NotNull
            public final Throwable component1() {
                return this.f45954a;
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
                return (obj instanceof c) && Intrinsics.areEqual(this.f45954a, ((c) obj).f45954a);
            }

            @NotNull
            public final Throwable getThrowable() {
                return this.f45954a;
            }

            public int hashCode() {
                return this.f45954a.hashCode();
            }

            @NotNull
            public String toString() {
                return "OnConnectionFailed(throwable=" + this.f45954a + ")";
            }
        }

        public static final class d extends b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final Object f45955a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d(@NotNull Object webSocket) {
                super(null);
                Intrinsics.checkNotNullParameter(webSocket, "webSocket");
                this.f45955a = webSocket;
            }

            public static /* synthetic */ d copy$default(d dVar, Object obj, int i10, Object obj2) {
                if ((i10 & 1) != 0) {
                    obj = dVar.f45955a;
                }
                return dVar.copy(obj);
            }

            @NotNull
            public final Object component1() {
                return this.f45955a;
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
                return (obj instanceof d) && Intrinsics.areEqual(this.f45955a, ((d) obj).f45955a);
            }

            @NotNull
            public final Object getWebSocket() {
                return this.f45955a;
            }

            public int hashCode() {
                return this.f45955a.hashCode();
            }

            @NotNull
            public String toString() {
                return "OnConnectionOpened(webSocket=" + this.f45955a + ")";
            }
        }

        public static final class e extends b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final d f45956a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public e(@NotNull d message) {
                super(null);
                Intrinsics.checkNotNullParameter(message, "message");
                this.f45956a = message;
            }

            public static /* synthetic */ e copy$default(e eVar, d dVar, int i10, Object obj) {
                if ((i10 & 1) != 0) {
                    dVar = eVar.f45956a;
                }
                return eVar.copy(dVar);
            }

            @NotNull
            public final d component1() {
                return this.f45956a;
            }

            @NotNull
            public final e copy(@NotNull d message) {
                Intrinsics.checkNotNullParameter(message, "message");
                return new e(message);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof e) && Intrinsics.areEqual(this.f45956a, ((e) obj).f45956a);
            }

            @NotNull
            public final d getMessage() {
                return this.f45956a;
            }

            public int hashCode() {
                return this.f45956a.hashCode();
            }

            @NotNull
            public String toString() {
                return "OnMessageReceived(message=" + this.f45956a + ")";
            }
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public b() {
            super(null);
        }
    }

    public static final class c extends a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f45957a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f45958b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Long f45959c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final List f45960d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final String f45961e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final List f45962f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final List f45963g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final boolean f45964h;

        public /* synthetic */ c(int i10, long j10, Long l10, List list, String str, List list2, List list3, boolean z10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this(i10, j10, l10, (i11 & 8) != 0 ? null : list, (i11 & 16) != 0 ? null : str, (i11 & 32) != 0 ? null : list2, (i11 & 64) != 0 ? null : list3, (i11 & 128) != 0 ? false : z10);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ c copy$default(c cVar, int i10, long j10, Long l10, List list, String str, List list2, List list3, boolean z10, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                i10 = cVar.f45957a;
            }
            if ((i11 & 2) != 0) {
                j10 = cVar.f45958b;
            }
            if ((i11 & 4) != 0) {
                l10 = cVar.f45959c;
            }
            if ((i11 & 8) != 0) {
                list = cVar.f45960d;
            }
            if ((i11 & 16) != 0) {
                str = cVar.f45961e;
            }
            if ((i11 & 32) != 0) {
                list2 = cVar.f45962f;
            }
            if ((i11 & 64) != 0) {
                list3 = cVar.f45963g;
            }
            if ((i11 & 128) != 0) {
                z10 = cVar.f45964h;
            }
            List list4 = list3;
            boolean z11 = z10;
            return cVar.copy(i10, j10, l10, list, str, list2, list4, z11);
        }

        public final int component1() {
            return this.f45957a;
        }

        public final long component2() {
            return this.f45958b;
        }

        public final Long component3() {
            return this.f45959c;
        }

        public final List<String> component4() {
            return this.f45960d;
        }

        public final String component5() {
            return this.f45961e;
        }

        public final List<String> component6() {
            return this.f45962f;
        }

        public final List<String> component7() {
            return this.f45963g;
        }

        public final boolean component8() {
            return this.f45964h;
        }

        @NotNull
        public final c copy(int i10, long j10, Long l10, List<String> list, String str, List<String> list2, List<String> list3, boolean z10) {
            return new c(i10, j10, l10, list, str, list2, list3, z10);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return this.f45957a == cVar.f45957a && this.f45958b == cVar.f45958b && Intrinsics.areEqual(this.f45959c, cVar.f45959c) && Intrinsics.areEqual(this.f45960d, cVar.f45960d) && Intrinsics.areEqual(this.f45961e, cVar.f45961e) && Intrinsics.areEqual(this.f45962f, cVar.f45962f) && Intrinsics.areEqual(this.f45963g, cVar.f45963g) && this.f45964h == cVar.f45964h;
        }

        public final String getChainId() {
            return this.f45961e;
        }

        public final List<String> getContractAddresses() {
            return this.f45963g;
        }

        public final Long getCorrelationId() {
            return this.f45959c;
        }

        public final boolean getPrompt() {
            return this.f45964h;
        }

        public final List<String> getRpcMethods() {
            return this.f45960d;
        }

        public final int getTag() {
            return this.f45957a;
        }

        public final long getTtl() {
            return this.f45958b;
        }

        public final List<String> getTxHashes() {
            return this.f45962f;
        }

        public int hashCode() {
            int iA = ((this.f45957a * 31) + k.a(this.f45958b)) * 31;
            Long l10 = this.f45959c;
            int iHashCode = (iA + (l10 == null ? 0 : l10.hashCode())) * 31;
            List list = this.f45960d;
            int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
            String str = this.f45961e;
            int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
            List list2 = this.f45962f;
            int iHashCode4 = (iHashCode3 + (list2 == null ? 0 : list2.hashCode())) * 31;
            List list3 = this.f45963g;
            return ((iHashCode4 + (list3 != null ? list3.hashCode() : 0)) * 31) + f.a(this.f45964h);
        }

        @NotNull
        public String toString() {
            return "IrnParams(tag=" + this.f45957a + ", ttl=" + this.f45958b + ", correlationId=" + this.f45959c + ", rpcMethods=" + this.f45960d + ", chainId=" + this.f45961e + ", txHashes=" + this.f45962f + ", contractAddresses=" + this.f45963g + ", prompt=" + this.f45964h + ")";
        }

        public c(int i10, long j10, Long l10, List<String> list, String str, List<String> list2, List<String> list3, boolean z10) {
            super(null);
            this.f45957a = i10;
            this.f45958b = j10;
            this.f45959c = l10;
            this.f45960d = list;
            this.f45961e = str;
            this.f45962f = list2;
            this.f45963g = list3;
            this.f45964h = z10;
        }
    }

    public static abstract class d extends a {

        /* JADX INFO: renamed from: t8.a$d$a, reason: collision with other inner class name */
        public static final class C0678a extends d {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final byte[] f45965a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0678a(@NotNull byte[] value) {
                super(null);
                Intrinsics.checkNotNullParameter(value, "value");
                this.f45965a = value;
            }

            @NotNull
            public final byte[] getValue() {
                return this.f45965a;
            }
        }

        public static final class b extends d {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final String f45966a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(@NotNull String value) {
                super(null);
                Intrinsics.checkNotNullParameter(value, "value");
                this.f45966a = value;
            }

            public static /* synthetic */ b copy$default(b bVar, String str, int i10, Object obj) {
                if ((i10 & 1) != 0) {
                    str = bVar.f45966a;
                }
                return bVar.copy(str);
            }

            @NotNull
            public final String component1() {
                return this.f45966a;
            }

            @NotNull
            public final b copy(@NotNull String value) {
                Intrinsics.checkNotNullParameter(value, "value");
                return new b(value);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof b) && Intrinsics.areEqual(this.f45966a, ((b) obj).f45966a);
            }

            @NotNull
            public final String getValue() {
                return this.f45966a;
            }

            public int hashCode() {
                return this.f45966a.hashCode();
            }

            @NotNull
            public String toString() {
                return "Text(value=" + this.f45966a + ")";
            }
        }

        public /* synthetic */ d(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public d() {
            super(null);
        }
    }

    public static final class e extends a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f45967a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f45968b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(int i10, @NotNull String reason) {
            super(null);
            Intrinsics.checkNotNullParameter(reason, "reason");
            this.f45967a = i10;
            this.f45968b = reason;
        }

        public static /* synthetic */ e copy$default(e eVar, int i10, String str, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                i10 = eVar.f45967a;
            }
            if ((i11 & 2) != 0) {
                str = eVar.f45968b;
            }
            return eVar.copy(i10, str);
        }

        public final int component1() {
            return this.f45967a;
        }

        @NotNull
        public final String component2() {
            return this.f45968b;
        }

        @NotNull
        public final e copy(int i10, @NotNull String reason) {
            Intrinsics.checkNotNullParameter(reason, "reason");
            return new e(i10, reason);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof e)) {
                return false;
            }
            e eVar = (e) obj;
            return this.f45967a == eVar.f45967a && Intrinsics.areEqual(this.f45968b, eVar.f45968b);
        }

        public final int getCode() {
            return this.f45967a;
        }

        @NotNull
        public final String getReason() {
            return this.f45968b;
        }

        public int hashCode() {
            return (this.f45967a * 31) + this.f45968b.hashCode();
        }

        @NotNull
        public String toString() {
            return "ShutdownReason(code=" + this.f45967a + ", reason=" + this.f45968b + ")";
        }
    }

    public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public a() {
    }
}
