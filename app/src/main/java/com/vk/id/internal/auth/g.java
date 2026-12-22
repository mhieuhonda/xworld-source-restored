package com.vk.id.internal.auth;

import a2.k;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public abstract class g {
    public static final int $stable = 0;

    public static final class a extends g {
        public static final int $stable = 8;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f23698a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Throwable f23699b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(@NotNull String message, Throwable th2) {
            super(null);
            Intrinsics.checkNotNullParameter(message, "message");
            this.f23698a = message;
            this.f23699b = th2;
        }

        public static /* synthetic */ a copy$default(a aVar, String str, Throwable th2, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = aVar.f23698a;
            }
            if ((i10 & 2) != 0) {
                th2 = aVar.f23699b;
            }
            return aVar.copy(str, th2);
        }

        @NotNull
        public final String component1() {
            return this.f23698a;
        }

        public final Throwable component2() {
            return this.f23699b;
        }

        @NotNull
        public final a copy(@NotNull String message, Throwable th2) {
            Intrinsics.checkNotNullParameter(message, "message");
            return new a(message, th2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics.areEqual(this.f23698a, aVar.f23698a) && Intrinsics.areEqual(this.f23699b, aVar.f23699b);
        }

        public final Throwable getError() {
            return this.f23699b;
        }

        @NotNull
        public final String getMessage() {
            return this.f23698a;
        }

        public int hashCode() {
            int iHashCode = this.f23698a.hashCode() * 31;
            Throwable th2 = this.f23699b;
            return iHashCode + (th2 == null ? 0 : th2.hashCode());
        }

        @NotNull
        public String toString() {
            return "AuthActiviyResultFailed(message=" + this.f23698a + ", error=" + this.f23699b + ")";
        }
    }

    public static final class b extends g {
        public static final int $stable = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f23700a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(@NotNull String message) {
            super(null);
            Intrinsics.checkNotNullParameter(message, "message");
            this.f23700a = message;
        }

        public static /* synthetic */ b copy$default(b bVar, String str, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = bVar.f23700a;
            }
            return bVar.copy(str);
        }

        @NotNull
        public final String component1() {
            return this.f23700a;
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
            return (obj instanceof b) && Intrinsics.areEqual(this.f23700a, ((b) obj).f23700a);
        }

        @NotNull
        public final String getMessage() {
            return this.f23700a;
        }

        public int hashCode() {
            return this.f23700a.hashCode();
        }

        @NotNull
        public String toString() {
            return "Canceled(message=" + this.f23700a + ")";
        }
    }

    public static final class c extends g {
        public static final int $stable = 8;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f23701a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Throwable f23702b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(@NotNull String message, Throwable th2) {
            super(null);
            Intrinsics.checkNotNullParameter(message, "message");
            this.f23701a = message;
            this.f23702b = th2;
        }

        public static /* synthetic */ c copy$default(c cVar, String str, Throwable th2, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = cVar.f23701a;
            }
            if ((i10 & 2) != 0) {
                th2 = cVar.f23702b;
            }
            return cVar.copy(str, th2);
        }

        @NotNull
        public final String component1() {
            return this.f23701a;
        }

        public final Throwable component2() {
            return this.f23702b;
        }

        @NotNull
        public final c copy(@NotNull String message, Throwable th2) {
            Intrinsics.checkNotNullParameter(message, "message");
            return new c(message, th2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return Intrinsics.areEqual(this.f23701a, cVar.f23701a) && Intrinsics.areEqual(this.f23702b, cVar.f23702b);
        }

        public final Throwable getError() {
            return this.f23702b;
        }

        @NotNull
        public final String getMessage() {
            return this.f23701a;
        }

        public int hashCode() {
            int iHashCode = this.f23701a.hashCode() * 31;
            Throwable th2 = this.f23702b;
            return iHashCode + (th2 == null ? 0 : th2.hashCode());
        }

        @NotNull
        public String toString() {
            return "NoBrowserAvailable(message=" + this.f23701a + ", error=" + this.f23702b + ")";
        }
    }

    public static final class d {
        public static final int $stable = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f23703a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f23704b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f23705c;

        public d(@NotNull String code, @NotNull String state, @NotNull String codeVerifier) {
            Intrinsics.checkNotNullParameter(code, "code");
            Intrinsics.checkNotNullParameter(state, "state");
            Intrinsics.checkNotNullParameter(codeVerifier, "codeVerifier");
            this.f23703a = code;
            this.f23704b = state;
            this.f23705c = codeVerifier;
        }

        public static /* synthetic */ d copy$default(d dVar, String str, String str2, String str3, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = dVar.f23703a;
            }
            if ((i10 & 2) != 0) {
                str2 = dVar.f23704b;
            }
            if ((i10 & 4) != 0) {
                str3 = dVar.f23705c;
            }
            return dVar.copy(str, str2, str3);
        }

        @NotNull
        public final String component1() {
            return this.f23703a;
        }

        @NotNull
        public final String component2() {
            return this.f23704b;
        }

        @NotNull
        public final String component3() {
            return this.f23705c;
        }

        @NotNull
        public final d copy(@NotNull String code, @NotNull String state, @NotNull String codeVerifier) {
            Intrinsics.checkNotNullParameter(code, "code");
            Intrinsics.checkNotNullParameter(state, "state");
            Intrinsics.checkNotNullParameter(codeVerifier, "codeVerifier");
            return new d(code, state, codeVerifier);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof d)) {
                return false;
            }
            d dVar = (d) obj;
            return Intrinsics.areEqual(this.f23703a, dVar.f23703a) && Intrinsics.areEqual(this.f23704b, dVar.f23704b) && Intrinsics.areEqual(this.f23705c, dVar.f23705c);
        }

        @NotNull
        public final String getCode() {
            return this.f23703a;
        }

        @NotNull
        public final String getCodeVerifier() {
            return this.f23705c;
        }

        @NotNull
        public final String getState() {
            return this.f23704b;
        }

        public int hashCode() {
            return (((this.f23703a.hashCode() * 31) + this.f23704b.hashCode()) * 31) + this.f23705c.hashCode();
        }

        @NotNull
        public String toString() {
            return "OAuth(code=" + this.f23703a + ", state=" + this.f23704b + ", codeVerifier=" + this.f23705c + ")";
        }
    }

    public static final class e extends g {
        public static final int $stable = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f23706a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f23707b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f23708c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final String f23709d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final String f23710e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final String f23711f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final String f23712g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final d f23713h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(@NotNull String uuid, long j10, long j11, @NotNull String firstName, @NotNull String lastName, String str, String str2, d dVar) {
            super(null);
            Intrinsics.checkNotNullParameter(uuid, "uuid");
            Intrinsics.checkNotNullParameter(firstName, "firstName");
            Intrinsics.checkNotNullParameter(lastName, "lastName");
            this.f23706a = uuid;
            this.f23707b = j10;
            this.f23708c = j11;
            this.f23709d = firstName;
            this.f23710e = lastName;
            this.f23711f = str;
            this.f23712g = str2;
            this.f23713h = dVar;
        }

        public static /* synthetic */ e copy$default(e eVar, String str, long j10, long j11, String str2, String str3, String str4, String str5, d dVar, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = eVar.f23706a;
            }
            if ((i10 & 2) != 0) {
                j10 = eVar.f23707b;
            }
            if ((i10 & 4) != 0) {
                j11 = eVar.f23708c;
            }
            if ((i10 & 8) != 0) {
                str2 = eVar.f23709d;
            }
            if ((i10 & 16) != 0) {
                str3 = eVar.f23710e;
            }
            if ((i10 & 32) != 0) {
                str4 = eVar.f23711f;
            }
            if ((i10 & 64) != 0) {
                str5 = eVar.f23712g;
            }
            if ((i10 & 128) != 0) {
                dVar = eVar.f23713h;
            }
            d dVar2 = dVar;
            String str6 = str4;
            String str7 = str2;
            long j12 = j11;
            return eVar.copy(str, j10, j12, str7, str3, str6, str5, dVar2);
        }

        @NotNull
        public final String component1() {
            return this.f23706a;
        }

        public final long component2() {
            return this.f23707b;
        }

        public final long component3() {
            return this.f23708c;
        }

        @NotNull
        public final String component4() {
            return this.f23709d;
        }

        @NotNull
        public final String component5() {
            return this.f23710e;
        }

        public final String component6() {
            return this.f23711f;
        }

        public final String component7() {
            return this.f23712g;
        }

        public final d component8() {
            return this.f23713h;
        }

        @NotNull
        public final e copy(@NotNull String uuid, long j10, long j11, @NotNull String firstName, @NotNull String lastName, String str, String str2, d dVar) {
            Intrinsics.checkNotNullParameter(uuid, "uuid");
            Intrinsics.checkNotNullParameter(firstName, "firstName");
            Intrinsics.checkNotNullParameter(lastName, "lastName");
            return new e(uuid, j10, j11, firstName, lastName, str, str2, dVar);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof e)) {
                return false;
            }
            e eVar = (e) obj;
            return Intrinsics.areEqual(this.f23706a, eVar.f23706a) && this.f23707b == eVar.f23707b && this.f23708c == eVar.f23708c && Intrinsics.areEqual(this.f23709d, eVar.f23709d) && Intrinsics.areEqual(this.f23710e, eVar.f23710e) && Intrinsics.areEqual(this.f23711f, eVar.f23711f) && Intrinsics.areEqual(this.f23712g, eVar.f23712g) && Intrinsics.areEqual(this.f23713h, eVar.f23713h);
        }

        public final String getAvatar() {
            return this.f23711f;
        }

        public final long getExpireTime() {
            return this.f23707b;
        }

        @NotNull
        public final String getFirstName() {
            return this.f23709d;
        }

        @NotNull
        public final String getLastName() {
            return this.f23710e;
        }

        public final d getOauth() {
            return this.f23713h;
        }

        public final String getPhone() {
            return this.f23712g;
        }

        public final long getUserId() {
            return this.f23708c;
        }

        @NotNull
        public final String getUuid() {
            return this.f23706a;
        }

        public int hashCode() {
            int iHashCode = ((((((((this.f23706a.hashCode() * 31) + k.a(this.f23707b)) * 31) + k.a(this.f23708c)) * 31) + this.f23709d.hashCode()) * 31) + this.f23710e.hashCode()) * 31;
            String str = this.f23711f;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.f23712g;
            int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            d dVar = this.f23713h;
            return iHashCode3 + (dVar != null ? dVar.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Success(uuid=" + this.f23706a + ", expireTime=" + this.f23707b + ", userId=" + this.f23708c + ", firstName=" + this.f23709d + ", lastName=" + this.f23710e + ", avatar=" + this.f23711f + ", phone=" + this.f23712g + ", oauth=" + this.f23713h + ")";
        }
    }

    public /* synthetic */ g(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public g() {
    }
}
