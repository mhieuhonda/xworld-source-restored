package com.reown.sign.client;

import androidx.annotation.Keep;
import com.reown.android.Core;
import com.reown.android.cacao.SignatureInterface;
import com.reown.android.internal.common.signing.cacao.Issuer;
import java.net.URI;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public abstract class Sign$Model {

    public static final class Cacao extends Sign$Model {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final a f20399a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final b f20400b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Signature f20401c;

        @Keep
        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002B#\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0004HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0004HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0004HÆ\u0003J)\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0004HÖ\u0001R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0014\u0010\u0005\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\n¨\u0006\u0018"}, d2 = {"Lcom/reown/sign/client/Sign$Model$Cacao$Signature;", "Lcom/reown/sign/client/Sign$Model;", "Lcom/reown/android/cacao/SignatureInterface;", "t", "", "s", "m", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getT", "()Ljava/lang/String;", "getS", "getM", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "sign_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class Signature extends Sign$Model implements SignatureInterface {
            private final String m;

            @NotNull
            private final String s;

            @NotNull
            private final String t;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Signature(@NotNull String t10, @NotNull String s10, String str) {
                super(null);
                Intrinsics.checkNotNullParameter(t10, "t");
                Intrinsics.checkNotNullParameter(s10, "s");
                this.t = t10;
                this.s = s10;
                this.m = str;
            }

            public static /* synthetic */ Signature copy$default(Signature signature, String str, String str2, String str3, int i10, Object obj) {
                if ((i10 & 1) != 0) {
                    str = signature.t;
                }
                if ((i10 & 2) != 0) {
                    str2 = signature.s;
                }
                if ((i10 & 4) != 0) {
                    str3 = signature.m;
                }
                return signature.copy(str, str2, str3);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getT() {
                return this.t;
            }

            @NotNull
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getS() {
                return this.s;
            }

            /* JADX INFO: renamed from: component3, reason: from getter */
            public final String getM() {
                return this.m;
            }

            @NotNull
            public final Signature copy(@NotNull String t10, @NotNull String s10, String m10) {
                Intrinsics.checkNotNullParameter(t10, "t");
                Intrinsics.checkNotNullParameter(s10, "s");
                return new Signature(t10, s10, m10);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Signature)) {
                    return false;
                }
                Signature signature = (Signature) other;
                return Intrinsics.areEqual(this.t, signature.t) && Intrinsics.areEqual(this.s, signature.s) && Intrinsics.areEqual(this.m, signature.m);
            }

            @Override // com.reown.android.cacao.SignatureInterface
            public String getM() {
                return this.m;
            }

            @Override // com.reown.android.cacao.SignatureInterface
            @NotNull
            public String getS() {
                return this.s;
            }

            @Override // com.reown.android.cacao.SignatureInterface
            @NotNull
            public String getT() {
                return this.t;
            }

            public int hashCode() {
                int iHashCode = ((this.t.hashCode() * 31) + this.s.hashCode()) * 31;
                String str = this.m;
                return iHashCode + (str == null ? 0 : str.hashCode());
            }

            @NotNull
            public String toString() {
                return "Signature(t=" + this.t + ", s=" + this.s + ", m=" + this.m + ")";
            }

            public /* synthetic */ Signature(String str, String str2, String str3, int i10, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, str2, (i10 & 4) != 0 ? null : str3);
            }
        }

        public static final class a extends Sign$Model {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final String f20405a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(@NotNull String t10) {
                super(null);
                Intrinsics.checkNotNullParameter(t10, "t");
                this.f20405a = t10;
            }

            public static /* synthetic */ a copy$default(a aVar, String str, int i10, Object obj) {
                if ((i10 & 1) != 0) {
                    str = aVar.f20405a;
                }
                return aVar.copy(str);
            }

            @NotNull
            public final String component1() {
                return this.f20405a;
            }

            @NotNull
            public final a copy(@NotNull String t10) {
                Intrinsics.checkNotNullParameter(t10, "t");
                return new a(t10);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof a) && Intrinsics.areEqual(this.f20405a, ((a) obj).f20405a);
            }

            @NotNull
            public final String getT() {
                return this.f20405a;
            }

            public int hashCode() {
                return this.f20405a.hashCode();
            }

            @NotNull
            public String toString() {
                return "Header(t=" + this.f20405a + ")";
            }
        }

        public static final class b extends Sign$Model {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final String f20406a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final String f20407b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final String f20408c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final String f20409d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public final String f20410e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public final String f20411f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            public final String f20412g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            public final String f20413h;

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            public final String f20414i;

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            public final String f20415j;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            public final List f20416k;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(@NotNull String iss, @NotNull String domain, @NotNull String aud, @NotNull String version, @NotNull String nonce, @NotNull String iat, String str, String str2, String str3, String str4, List<String> list) {
                super(null);
                Intrinsics.checkNotNullParameter(iss, "iss");
                Intrinsics.checkNotNullParameter(domain, "domain");
                Intrinsics.checkNotNullParameter(aud, "aud");
                Intrinsics.checkNotNullParameter(version, "version");
                Intrinsics.checkNotNullParameter(nonce, "nonce");
                Intrinsics.checkNotNullParameter(iat, "iat");
                this.f20406a = iss;
                this.f20407b = domain;
                this.f20408c = aud;
                this.f20409d = version;
                this.f20410e = nonce;
                this.f20411f = iat;
                this.f20412g = str;
                this.f20413h = str2;
                this.f20414i = str3;
                this.f20415j = str4;
                this.f20416k = list;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ b copy$default(b bVar, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, List list, int i10, Object obj) {
                if ((i10 & 1) != 0) {
                    str = bVar.f20406a;
                }
                if ((i10 & 2) != 0) {
                    str2 = bVar.f20407b;
                }
                if ((i10 & 4) != 0) {
                    str3 = bVar.f20408c;
                }
                if ((i10 & 8) != 0) {
                    str4 = bVar.f20409d;
                }
                if ((i10 & 16) != 0) {
                    str5 = bVar.f20410e;
                }
                if ((i10 & 32) != 0) {
                    str6 = bVar.f20411f;
                }
                if ((i10 & 64) != 0) {
                    str7 = bVar.f20412g;
                }
                if ((i10 & 128) != 0) {
                    str8 = bVar.f20413h;
                }
                if ((i10 & 256) != 0) {
                    str9 = bVar.f20414i;
                }
                if ((i10 & 512) != 0) {
                    str10 = bVar.f20415j;
                }
                if ((i10 & 1024) != 0) {
                    list = bVar.f20416k;
                }
                String str11 = str10;
                List list2 = list;
                String str12 = str8;
                String str13 = str9;
                String str14 = str6;
                String str15 = str7;
                String str16 = str5;
                String str17 = str3;
                return bVar.copy(str, str2, str17, str4, str16, str14, str15, str12, str13, str11, list2);
            }

            @NotNull
            public final String component1() {
                return this.f20406a;
            }

            public final String component10() {
                return this.f20415j;
            }

            public final List<String> component11() {
                return this.f20416k;
            }

            @NotNull
            public final String component2() {
                return this.f20407b;
            }

            @NotNull
            public final String component3() {
                return this.f20408c;
            }

            @NotNull
            public final String component4() {
                return this.f20409d;
            }

            @NotNull
            public final String component5() {
                return this.f20410e;
            }

            @NotNull
            public final String component6() {
                return this.f20411f;
            }

            public final String component7() {
                return this.f20412g;
            }

            public final String component8() {
                return this.f20413h;
            }

            public final String component9() {
                return this.f20414i;
            }

            @NotNull
            public final b copy(@NotNull String iss, @NotNull String domain, @NotNull String aud, @NotNull String version, @NotNull String nonce, @NotNull String iat, String str, String str2, String str3, String str4, List<String> list) {
                Intrinsics.checkNotNullParameter(iss, "iss");
                Intrinsics.checkNotNullParameter(domain, "domain");
                Intrinsics.checkNotNullParameter(aud, "aud");
                Intrinsics.checkNotNullParameter(version, "version");
                Intrinsics.checkNotNullParameter(nonce, "nonce");
                Intrinsics.checkNotNullParameter(iat, "iat");
                return new b(iss, domain, aud, version, nonce, iat, str, str2, str3, str4, list);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof b)) {
                    return false;
                }
                b bVar = (b) obj;
                return Intrinsics.areEqual(this.f20406a, bVar.f20406a) && Intrinsics.areEqual(this.f20407b, bVar.f20407b) && Intrinsics.areEqual(this.f20408c, bVar.f20408c) && Intrinsics.areEqual(this.f20409d, bVar.f20409d) && Intrinsics.areEqual(this.f20410e, bVar.f20410e) && Intrinsics.areEqual(this.f20411f, bVar.f20411f) && Intrinsics.areEqual(this.f20412g, bVar.f20412g) && Intrinsics.areEqual(this.f20413h, bVar.f20413h) && Intrinsics.areEqual(this.f20414i, bVar.f20414i) && Intrinsics.areEqual(this.f20415j, bVar.f20415j) && Intrinsics.areEqual(this.f20416k, bVar.f20416k);
            }

            @NotNull
            public final String getAddress() {
                return new Issuer(this.f20406a).getAddress();
            }

            @NotNull
            public final String getAud() {
                return this.f20408c;
            }

            @NotNull
            public final String getDomain() {
                return this.f20407b;
            }

            public final String getExp() {
                return this.f20413h;
            }

            @NotNull
            public final String getIat() {
                return this.f20411f;
            }

            @NotNull
            public final String getIss() {
                return this.f20406a;
            }

            public final String getNbf() {
                return this.f20412g;
            }

            @NotNull
            public final String getNonce() {
                return this.f20410e;
            }

            public final String getRequestId() {
                return this.f20415j;
            }

            public final List<String> getResources() {
                return this.f20416k;
            }

            public final String getStatement() {
                return this.f20414i;
            }

            @NotNull
            public final String getVersion() {
                return this.f20409d;
            }

            public int hashCode() {
                int iHashCode = ((((((((((this.f20406a.hashCode() * 31) + this.f20407b.hashCode()) * 31) + this.f20408c.hashCode()) * 31) + this.f20409d.hashCode()) * 31) + this.f20410e.hashCode()) * 31) + this.f20411f.hashCode()) * 31;
                String str = this.f20412g;
                int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
                String str2 = this.f20413h;
                int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
                String str3 = this.f20414i;
                int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
                String str4 = this.f20415j;
                int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
                List list = this.f20416k;
                return iHashCode5 + (list != null ? list.hashCode() : 0);
            }

            @NotNull
            public String toString() {
                return "Payload(iss=" + this.f20406a + ", domain=" + this.f20407b + ", aud=" + this.f20408c + ", version=" + this.f20409d + ", nonce=" + this.f20410e + ", iat=" + this.f20411f + ", nbf=" + this.f20412g + ", exp=" + this.f20413h + ", statement=" + this.f20414i + ", requestId=" + this.f20415j + ", resources=" + this.f20416k + ")";
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Cacao(@NotNull a header, @NotNull b payload, @NotNull Signature signature) {
            super(null);
            Intrinsics.checkNotNullParameter(header, "header");
            Intrinsics.checkNotNullParameter(payload, "payload");
            Intrinsics.checkNotNullParameter(signature, "signature");
            this.f20399a = header;
            this.f20400b = payload;
            this.f20401c = signature;
        }

        public static /* synthetic */ Cacao copy$default(Cacao cacao, a aVar, b bVar, Signature signature, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                aVar = cacao.f20399a;
            }
            if ((i10 & 2) != 0) {
                bVar = cacao.f20400b;
            }
            if ((i10 & 4) != 0) {
                signature = cacao.f20401c;
            }
            return cacao.copy(aVar, bVar, signature);
        }

        @NotNull
        public final a component1() {
            return this.f20399a;
        }

        @NotNull
        public final b component2() {
            return this.f20400b;
        }

        @NotNull
        public final Signature component3() {
            return this.f20401c;
        }

        @NotNull
        public final Cacao copy(@NotNull a header, @NotNull b payload, @NotNull Signature signature) {
            Intrinsics.checkNotNullParameter(header, "header");
            Intrinsics.checkNotNullParameter(payload, "payload");
            Intrinsics.checkNotNullParameter(signature, "signature");
            return new Cacao(header, payload, signature);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Cacao)) {
                return false;
            }
            Cacao cacao = (Cacao) obj;
            return Intrinsics.areEqual(this.f20399a, cacao.f20399a) && Intrinsics.areEqual(this.f20400b, cacao.f20400b) && Intrinsics.areEqual(this.f20401c, cacao.f20401c);
        }

        @NotNull
        public final a getHeader() {
            return this.f20399a;
        }

        @NotNull
        public final b getPayload() {
            return this.f20400b;
        }

        @NotNull
        public final Signature getSignature() {
            return this.f20401c;
        }

        public int hashCode() {
            return (((this.f20399a.hashCode() * 31) + this.f20400b.hashCode()) * 31) + this.f20401c.hashCode();
        }

        @NotNull
        public String toString() {
            return "Cacao(header=" + this.f20399a + ", payload=" + this.f20400b + ", signature=" + this.f20401c + ")";
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/reown/sign/client/Sign$Model$Validation;", "", "<init>", "(Ljava/lang/String;I)V", "VALID", "INVALID", "UNKNOWN", "sign_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Validation {
        private static final /* synthetic */ kotlin.enums.a $ENTRIES;
        private static final /* synthetic */ Validation[] $VALUES;
        public static final Validation VALID = new Validation("VALID", 0);
        public static final Validation INVALID = new Validation("INVALID", 1);
        public static final Validation UNKNOWN = new Validation("UNKNOWN", 2);

        private static final /* synthetic */ Validation[] $values() {
            return new Validation[]{VALID, INVALID, UNKNOWN};
        }

        static {
            Validation[] validationArr$values = $values();
            $VALUES = validationArr$values;
            $ENTRIES = kotlin.enums.b.enumEntries(validationArr$values);
        }

        private Validation(String str, int i10) {
        }

        @NotNull
        public static kotlin.enums.a getEntries() {
            return $ENTRIES;
        }

        public static Validation valueOf(String str) {
            return (Validation) Enum.valueOf(Validation.class, str);
        }

        public static Validation[] values() {
            return (Validation[]) $VALUES.clone();
        }
    }

    public static final class a extends Sign$Model {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f20417a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Core.Model.AppMetaData f20418b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Map f20419c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final List f20420d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(@NotNull String topic, Core.Model.AppMetaData appMetaData, @NotNull Map<String, j.b> namespaces, @NotNull List<String> accounts) {
            super(null);
            Intrinsics.checkNotNullParameter(topic, "topic");
            Intrinsics.checkNotNullParameter(namespaces, "namespaces");
            Intrinsics.checkNotNullParameter(accounts, "accounts");
            this.f20417a = topic;
            this.f20418b = appMetaData;
            this.f20419c = namespaces;
            this.f20420d = accounts;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ a copy$default(a aVar, String str, Core.Model.AppMetaData appMetaData, Map map, List list, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = aVar.f20417a;
            }
            if ((i10 & 2) != 0) {
                appMetaData = aVar.f20418b;
            }
            if ((i10 & 4) != 0) {
                map = aVar.f20419c;
            }
            if ((i10 & 8) != 0) {
                list = aVar.f20420d;
            }
            return aVar.copy(str, appMetaData, map, list);
        }

        @NotNull
        public final String component1() {
            return this.f20417a;
        }

        public final Core.Model.AppMetaData component2() {
            return this.f20418b;
        }

        @NotNull
        public final Map<String, j.b> component3() {
            return this.f20419c;
        }

        @NotNull
        public final List<String> component4() {
            return this.f20420d;
        }

        @NotNull
        public final a copy(@NotNull String topic, Core.Model.AppMetaData appMetaData, @NotNull Map<String, j.b> namespaces, @NotNull List<String> accounts) {
            Intrinsics.checkNotNullParameter(topic, "topic");
            Intrinsics.checkNotNullParameter(namespaces, "namespaces");
            Intrinsics.checkNotNullParameter(accounts, "accounts");
            return new a(topic, appMetaData, namespaces, accounts);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics.areEqual(this.f20417a, aVar.f20417a) && Intrinsics.areEqual(this.f20418b, aVar.f20418b) && Intrinsics.areEqual(this.f20419c, aVar.f20419c) && Intrinsics.areEqual(this.f20420d, aVar.f20420d);
        }

        @NotNull
        public final List<String> getAccounts() {
            return this.f20420d;
        }

        public final Core.Model.AppMetaData getMetaData() {
            return this.f20418b;
        }

        @NotNull
        public final Map<String, j.b> getNamespaces() {
            return this.f20419c;
        }

        @NotNull
        public final String getTopic() {
            return this.f20417a;
        }

        public int hashCode() {
            int iHashCode = this.f20417a.hashCode() * 31;
            Core.Model.AppMetaData appMetaData = this.f20418b;
            return ((((iHashCode + (appMetaData == null ? 0 : appMetaData.hashCode())) * 31) + this.f20419c.hashCode()) * 31) + this.f20420d.hashCode();
        }

        @NotNull
        public String toString() {
            return "ApprovedSession(topic=" + this.f20417a + ", metaData=" + this.f20418b + ", namespaces=" + this.f20419c + ", accounts=" + this.f20420d + ")";
        }
    }

    public static final class a0 extends Sign$Model {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f20421a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f20422b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Validation f20423c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final String f20424d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final Boolean f20425e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a0(long j10, @NotNull String origin, @NotNull Validation validation, @NotNull String verifyUrl, Boolean bool) {
            super(null);
            Intrinsics.checkNotNullParameter(origin, "origin");
            Intrinsics.checkNotNullParameter(validation, "validation");
            Intrinsics.checkNotNullParameter(verifyUrl, "verifyUrl");
            this.f20421a = j10;
            this.f20422b = origin;
            this.f20423c = validation;
            this.f20424d = verifyUrl;
            this.f20425e = bool;
        }

        public static /* synthetic */ a0 copy$default(a0 a0Var, long j10, String str, Validation validation, String str2, Boolean bool, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                j10 = a0Var.f20421a;
            }
            long j11 = j10;
            if ((i10 & 2) != 0) {
                str = a0Var.f20422b;
            }
            String str3 = str;
            if ((i10 & 4) != 0) {
                validation = a0Var.f20423c;
            }
            Validation validation2 = validation;
            if ((i10 & 8) != 0) {
                str2 = a0Var.f20424d;
            }
            String str4 = str2;
            if ((i10 & 16) != 0) {
                bool = a0Var.f20425e;
            }
            return a0Var.copy(j11, str3, validation2, str4, bool);
        }

        public final long component1() {
            return this.f20421a;
        }

        @NotNull
        public final String component2() {
            return this.f20422b;
        }

        @NotNull
        public final Validation component3() {
            return this.f20423c;
        }

        @NotNull
        public final String component4() {
            return this.f20424d;
        }

        public final Boolean component5() {
            return this.f20425e;
        }

        @NotNull
        public final a0 copy(long j10, @NotNull String origin, @NotNull Validation validation, @NotNull String verifyUrl, Boolean bool) {
            Intrinsics.checkNotNullParameter(origin, "origin");
            Intrinsics.checkNotNullParameter(validation, "validation");
            Intrinsics.checkNotNullParameter(verifyUrl, "verifyUrl");
            return new a0(j10, origin, validation, verifyUrl, bool);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a0)) {
                return false;
            }
            a0 a0Var = (a0) obj;
            return this.f20421a == a0Var.f20421a && Intrinsics.areEqual(this.f20422b, a0Var.f20422b) && this.f20423c == a0Var.f20423c && Intrinsics.areEqual(this.f20424d, a0Var.f20424d) && Intrinsics.areEqual(this.f20425e, a0Var.f20425e);
        }

        public final long getId() {
            return this.f20421a;
        }

        @NotNull
        public final String getOrigin() {
            return this.f20422b;
        }

        @NotNull
        public final Validation getValidation() {
            return this.f20423c;
        }

        @NotNull
        public final String getVerifyUrl() {
            return this.f20424d;
        }

        public int hashCode() {
            int iA = ((((((a2.k.a(this.f20421a) * 31) + this.f20422b.hashCode()) * 31) + this.f20423c.hashCode()) * 31) + this.f20424d.hashCode()) * 31;
            Boolean bool = this.f20425e;
            return iA + (bool == null ? 0 : bool.hashCode());
        }

        public final Boolean isScam() {
            return this.f20425e;
        }

        @NotNull
        public String toString() {
            return "VerifyContext(id=" + this.f20421a + ", origin=" + this.f20422b + ", validation=" + this.f20423c + ", verifyUrl=" + this.f20424d + ", isScam=" + this.f20425e + ")";
        }
    }

    public static final class b extends Sign$Model {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final boolean f20426a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final a f20427b;

        public static abstract class a extends Sign$Model {

            /* JADX INFO: renamed from: com.reown.sign.client.Sign$Model$b$a$a, reason: collision with other inner class name */
            public static final class C0321a extends a {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final String f20428a;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C0321a(@NotNull String message) {
                    super(null);
                    Intrinsics.checkNotNullParameter(message, "message");
                    this.f20428a = message;
                }

                public static /* synthetic */ C0321a copy$default(C0321a c0321a, String str, int i10, Object obj) {
                    if ((i10 & 1) != 0) {
                        str = c0321a.f20428a;
                    }
                    return c0321a.copy(str);
                }

                @NotNull
                public final String component1() {
                    return this.f20428a;
                }

                @NotNull
                public final C0321a copy(@NotNull String message) {
                    Intrinsics.checkNotNullParameter(message, "message");
                    return new C0321a(message);
                }

                public boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    return (obj instanceof C0321a) && Intrinsics.areEqual(this.f20428a, ((C0321a) obj).f20428a);
                }

                @NotNull
                public final String getMessage() {
                    return this.f20428a;
                }

                public int hashCode() {
                    return this.f20428a.hashCode();
                }

                @NotNull
                public String toString() {
                    return "ConnectionClosed(message=" + this.f20428a + ")";
                }
            }

            /* JADX INFO: renamed from: com.reown.sign.client.Sign$Model$b$a$b, reason: collision with other inner class name */
            public static final class C0322b extends a {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final Throwable f20429a;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C0322b(@NotNull Throwable throwable) {
                    super(null);
                    Intrinsics.checkNotNullParameter(throwable, "throwable");
                    this.f20429a = throwable;
                }

                public static /* synthetic */ C0322b copy$default(C0322b c0322b, Throwable th2, int i10, Object obj) {
                    if ((i10 & 1) != 0) {
                        th2 = c0322b.f20429a;
                    }
                    return c0322b.copy(th2);
                }

                @NotNull
                public final Throwable component1() {
                    return this.f20429a;
                }

                @NotNull
                public final C0322b copy(@NotNull Throwable throwable) {
                    Intrinsics.checkNotNullParameter(throwable, "throwable");
                    return new C0322b(throwable);
                }

                public boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    return (obj instanceof C0322b) && Intrinsics.areEqual(this.f20429a, ((C0322b) obj).f20429a);
                }

                @NotNull
                public final Throwable getThrowable() {
                    return this.f20429a;
                }

                public int hashCode() {
                    return this.f20429a.hashCode();
                }

                @NotNull
                public String toString() {
                    return "ConnectionFailed(throwable=" + this.f20429a + ")";
                }
            }

            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public a() {
                super(null);
            }
        }

        public /* synthetic */ b(boolean z10, a aVar, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(z10, (i10 & 2) != 0 ? null : aVar);
        }

        public static /* synthetic */ b copy$default(b bVar, boolean z10, a aVar, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                z10 = bVar.f20426a;
            }
            if ((i10 & 2) != 0) {
                aVar = bVar.f20427b;
            }
            return bVar.copy(z10, aVar);
        }

        public final boolean component1() {
            return this.f20426a;
        }

        public final a component2() {
            return this.f20427b;
        }

        @NotNull
        public final b copy(boolean z10, a aVar) {
            return new b(z10, aVar);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.f20426a == bVar.f20426a && Intrinsics.areEqual(this.f20427b, bVar.f20427b);
        }

        public final a getReason() {
            return this.f20427b;
        }

        public int hashCode() {
            int iA = androidx.compose.animation.f.a(this.f20426a) * 31;
            a aVar = this.f20427b;
            return iA + (aVar == null ? 0 : aVar.hashCode());
        }

        public final boolean isAvailable() {
            return this.f20426a;
        }

        @NotNull
        public String toString() {
            return "ConnectionState(isAvailable=" + this.f20426a + ", reason=" + this.f20427b + ")";
        }

        public b(boolean z10, a aVar) {
            super(null);
            this.f20426a = z10;
            this.f20427b = aVar;
        }
    }

    public static abstract class c extends Sign$Model {

        public static final class a extends c {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final Throwable f20430a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(@NotNull Throwable error) {
                super(null);
                Intrinsics.checkNotNullParameter(error, "error");
                this.f20430a = error;
            }

            public static /* synthetic */ a copy$default(a aVar, Throwable th2, int i10, Object obj) {
                if ((i10 & 1) != 0) {
                    th2 = aVar.f20430a;
                }
                return aVar.copy(th2);
            }

            @NotNull
            public final Throwable component1() {
                return this.f20430a;
            }

            @NotNull
            public final a copy(@NotNull Throwable error) {
                Intrinsics.checkNotNullParameter(error, "error");
                return new a(error);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof a) && Intrinsics.areEqual(this.f20430a, ((a) obj).f20430a);
            }

            @NotNull
            public final Throwable getError() {
                return this.f20430a;
            }

            public int hashCode() {
                return this.f20430a.hashCode();
            }

            @NotNull
            public String toString() {
                return "Error(error=" + this.f20430a + ")";
            }
        }

        public static final class b extends c {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final String f20431a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final String f20432b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(@NotNull String topic, @NotNull String reason) {
                super(null);
                Intrinsics.checkNotNullParameter(topic, "topic");
                Intrinsics.checkNotNullParameter(reason, "reason");
                this.f20431a = topic;
                this.f20432b = reason;
            }

            public static /* synthetic */ b copy$default(b bVar, String str, String str2, int i10, Object obj) {
                if ((i10 & 1) != 0) {
                    str = bVar.f20431a;
                }
                if ((i10 & 2) != 0) {
                    str2 = bVar.f20432b;
                }
                return bVar.copy(str, str2);
            }

            @NotNull
            public final String component1() {
                return this.f20431a;
            }

            @NotNull
            public final String component2() {
                return this.f20432b;
            }

            @NotNull
            public final b copy(@NotNull String topic, @NotNull String reason) {
                Intrinsics.checkNotNullParameter(topic, "topic");
                Intrinsics.checkNotNullParameter(reason, "reason");
                return new b(topic, reason);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof b)) {
                    return false;
                }
                b bVar = (b) obj;
                return Intrinsics.areEqual(this.f20431a, bVar.f20431a) && Intrinsics.areEqual(this.f20432b, bVar.f20432b);
            }

            @NotNull
            public final String getReason() {
                return this.f20432b;
            }

            @NotNull
            public final String getTopic() {
                return this.f20431a;
            }

            public int hashCode() {
                return (this.f20431a.hashCode() * 31) + this.f20432b.hashCode();
            }

            @NotNull
            public String toString() {
                return "Success(topic=" + this.f20431a + ", reason=" + this.f20432b + ")";
            }
        }

        public /* synthetic */ c(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public c() {
            super(null);
        }
    }

    public static final class d extends Sign$Model {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Throwable f20433a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(@NotNull Throwable throwable) {
            super(null);
            Intrinsics.checkNotNullParameter(throwable, "throwable");
            this.f20433a = throwable;
        }

        public static /* synthetic */ d copy$default(d dVar, Throwable th2, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                th2 = dVar.f20433a;
            }
            return dVar.copy(th2);
        }

        @NotNull
        public final Throwable component1() {
            return this.f20433a;
        }

        @NotNull
        public final d copy(@NotNull Throwable throwable) {
            Intrinsics.checkNotNullParameter(throwable, "throwable");
            return new d(throwable);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof d) && Intrinsics.areEqual(this.f20433a, ((d) obj).f20433a);
        }

        @NotNull
        public final Throwable getThrowable() {
            return this.f20433a;
        }

        public int hashCode() {
            return this.f20433a.hashCode();
        }

        @NotNull
        public String toString() {
            return "Error(throwable=" + this.f20433a + ")";
        }
    }

    public static final class e extends Sign$Model {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f20434a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f20435b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f20436c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final String f20437d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(@NotNull String topic, @NotNull String name, @NotNull String data, @NotNull String chainId) {
            super(null);
            Intrinsics.checkNotNullParameter(topic, "topic");
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(data, "data");
            Intrinsics.checkNotNullParameter(chainId, "chainId");
            this.f20434a = topic;
            this.f20435b = name;
            this.f20436c = data;
            this.f20437d = chainId;
        }

        public static /* synthetic */ e copy$default(e eVar, String str, String str2, String str3, String str4, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = eVar.f20434a;
            }
            if ((i10 & 2) != 0) {
                str2 = eVar.f20435b;
            }
            if ((i10 & 4) != 0) {
                str3 = eVar.f20436c;
            }
            if ((i10 & 8) != 0) {
                str4 = eVar.f20437d;
            }
            return eVar.copy(str, str2, str3, str4);
        }

        @NotNull
        public final String component1() {
            return this.f20434a;
        }

        @NotNull
        public final String component2() {
            return this.f20435b;
        }

        @NotNull
        public final String component3() {
            return this.f20436c;
        }

        @NotNull
        public final String component4() {
            return this.f20437d;
        }

        @NotNull
        public final e copy(@NotNull String topic, @NotNull String name, @NotNull String data, @NotNull String chainId) {
            Intrinsics.checkNotNullParameter(topic, "topic");
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(data, "data");
            Intrinsics.checkNotNullParameter(chainId, "chainId");
            return new e(topic, name, data, chainId);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof e)) {
                return false;
            }
            e eVar = (e) obj;
            return Intrinsics.areEqual(this.f20434a, eVar.f20434a) && Intrinsics.areEqual(this.f20435b, eVar.f20435b) && Intrinsics.areEqual(this.f20436c, eVar.f20436c) && Intrinsics.areEqual(this.f20437d, eVar.f20437d);
        }

        @NotNull
        public final String getChainId() {
            return this.f20437d;
        }

        @NotNull
        public final String getData() {
            return this.f20436c;
        }

        @NotNull
        public final String getName() {
            return this.f20435b;
        }

        @NotNull
        public final String getTopic() {
            return this.f20434a;
        }

        public int hashCode() {
            return (((((this.f20434a.hashCode() * 31) + this.f20435b.hashCode()) * 31) + this.f20436c.hashCode()) * 31) + this.f20437d.hashCode();
        }

        @NotNull
        public String toString() {
            return "Event(topic=" + this.f20434a + ", name=" + this.f20435b + ", data=" + this.f20436c + ", chainId=" + this.f20437d + ")";
        }
    }

    public static final class f extends Sign$Model {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f20438a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f20439b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(@NotNull String pairingTopic, @NotNull String proposerPublicKey) {
            super(null);
            Intrinsics.checkNotNullParameter(pairingTopic, "pairingTopic");
            Intrinsics.checkNotNullParameter(proposerPublicKey, "proposerPublicKey");
            this.f20438a = pairingTopic;
            this.f20439b = proposerPublicKey;
        }

        public static /* synthetic */ f copy$default(f fVar, String str, String str2, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = fVar.f20438a;
            }
            if ((i10 & 2) != 0) {
                str2 = fVar.f20439b;
            }
            return fVar.copy(str, str2);
        }

        @NotNull
        public final String component1() {
            return this.f20438a;
        }

        @NotNull
        public final String component2() {
            return this.f20439b;
        }

        @NotNull
        public final f copy(@NotNull String pairingTopic, @NotNull String proposerPublicKey) {
            Intrinsics.checkNotNullParameter(pairingTopic, "pairingTopic");
            Intrinsics.checkNotNullParameter(proposerPublicKey, "proposerPublicKey");
            return new f(pairingTopic, proposerPublicKey);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof f)) {
                return false;
            }
            f fVar = (f) obj;
            return Intrinsics.areEqual(this.f20438a, fVar.f20438a) && Intrinsics.areEqual(this.f20439b, fVar.f20439b);
        }

        @NotNull
        public final String getPairingTopic() {
            return this.f20438a;
        }

        @NotNull
        public final String getProposerPublicKey() {
            return this.f20439b;
        }

        public int hashCode() {
            return (this.f20438a.hashCode() * 31) + this.f20439b.hashCode();
        }

        @NotNull
        public String toString() {
            return "ExpiredProposal(pairingTopic=" + this.f20438a + ", proposerPublicKey=" + this.f20439b + ")";
        }
    }

    public static final class g extends Sign$Model {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f20440a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f20441b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(@NotNull String topic, long j10) {
            super(null);
            Intrinsics.checkNotNullParameter(topic, "topic");
            this.f20440a = topic;
            this.f20441b = j10;
        }

        public static /* synthetic */ g copy$default(g gVar, String str, long j10, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = gVar.f20440a;
            }
            if ((i10 & 2) != 0) {
                j10 = gVar.f20441b;
            }
            return gVar.copy(str, j10);
        }

        @NotNull
        public final String component1() {
            return this.f20440a;
        }

        public final long component2() {
            return this.f20441b;
        }

        @NotNull
        public final g copy(@NotNull String topic, long j10) {
            Intrinsics.checkNotNullParameter(topic, "topic");
            return new g(topic, j10);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof g)) {
                return false;
            }
            g gVar = (g) obj;
            return Intrinsics.areEqual(this.f20440a, gVar.f20440a) && this.f20441b == gVar.f20441b;
        }

        public final long getId() {
            return this.f20441b;
        }

        @NotNull
        public final String getTopic() {
            return this.f20440a;
        }

        public int hashCode() {
            return (this.f20440a.hashCode() * 31) + a2.k.a(this.f20441b);
        }

        @NotNull
        public String toString() {
            return "ExpiredRequest(topic=" + this.f20440a + ", id=" + this.f20441b + ")";
        }
    }

    public static abstract class h extends Sign$Model {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f20442a;

        public static final class a extends h {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final long f20443b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final int f20444c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final String f20445d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(long j10, int i10, @NotNull String message) {
                super(null);
                Intrinsics.checkNotNullParameter(message, "message");
                this.f20443b = j10;
                this.f20444c = i10;
                this.f20445d = message;
            }

            public static /* synthetic */ a copy$default(a aVar, long j10, int i10, String str, int i11, Object obj) {
                if ((i11 & 1) != 0) {
                    j10 = aVar.f20443b;
                }
                if ((i11 & 2) != 0) {
                    i10 = aVar.f20444c;
                }
                if ((i11 & 4) != 0) {
                    str = aVar.f20445d;
                }
                return aVar.copy(j10, i10, str);
            }

            public final long component1() {
                return this.f20443b;
            }

            public final int component2() {
                return this.f20444c;
            }

            @NotNull
            public final String component3() {
                return this.f20445d;
            }

            @NotNull
            public final a copy(long j10, int i10, @NotNull String message) {
                Intrinsics.checkNotNullParameter(message, "message");
                return new a(j10, i10, message);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof a)) {
                    return false;
                }
                a aVar = (a) obj;
                return this.f20443b == aVar.f20443b && this.f20444c == aVar.f20444c && Intrinsics.areEqual(this.f20445d, aVar.f20445d);
            }

            public final int getCode() {
                return this.f20444c;
            }

            @Override // com.reown.sign.client.Sign$Model.h
            public long getId() {
                return this.f20443b;
            }

            @NotNull
            public final String getMessage() {
                return this.f20445d;
            }

            public int hashCode() {
                return (((a2.k.a(this.f20443b) * 31) + this.f20444c) * 31) + this.f20445d.hashCode();
            }

            @NotNull
            public String toString() {
                return "JsonRpcError(id=" + this.f20443b + ", code=" + this.f20444c + ", message=" + this.f20445d + ")";
            }
        }

        public static final class b extends h {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final long f20446b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final String f20447c;

            public b(long j10, String str) {
                super(null);
                this.f20446b = j10;
                this.f20447c = str;
            }

            public static /* synthetic */ b copy$default(b bVar, long j10, String str, int i10, Object obj) {
                if ((i10 & 1) != 0) {
                    j10 = bVar.f20446b;
                }
                if ((i10 & 2) != 0) {
                    str = bVar.f20447c;
                }
                return bVar.copy(j10, str);
            }

            public final long component1() {
                return this.f20446b;
            }

            public final String component2() {
                return this.f20447c;
            }

            @NotNull
            public final b copy(long j10, String str) {
                return new b(j10, str);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof b)) {
                    return false;
                }
                b bVar = (b) obj;
                return this.f20446b == bVar.f20446b && Intrinsics.areEqual(this.f20447c, bVar.f20447c);
            }

            @Override // com.reown.sign.client.Sign$Model.h
            public long getId() {
                return this.f20446b;
            }

            public final String getResult() {
                return this.f20447c;
            }

            public int hashCode() {
                int iA = a2.k.a(this.f20446b) * 31;
                String str = this.f20447c;
                return iA + (str == null ? 0 : str.hashCode());
            }

            @NotNull
            public String toString() {
                return "JsonRpcResult(id=" + this.f20446b + ", result=" + this.f20447c + ")";
            }
        }

        public /* synthetic */ h(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public abstract long getId();

        @NotNull
        public final String getJsonrpc() {
            return this.f20442a;
        }

        public h() {
            super(null);
            this.f20442a = "2.0";
        }
    }

    public static abstract class i extends Sign$Model {

        public static final class a extends i {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final long f20448a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final String f20449b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final Core.Model.AppMetaData f20450c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final l f20451d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public final long f20452e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(long j10, @NotNull String topic, @NotNull Core.Model.AppMetaData metadata, @NotNull l payloadParams, long j11) {
                super(null);
                Intrinsics.checkNotNullParameter(topic, "topic");
                Intrinsics.checkNotNullParameter(metadata, "metadata");
                Intrinsics.checkNotNullParameter(payloadParams, "payloadParams");
                this.f20448a = j10;
                this.f20449b = topic;
                this.f20450c = metadata;
                this.f20451d = payloadParams;
                this.f20452e = j11;
            }

            public static /* synthetic */ a copy$default(a aVar, long j10, String str, Core.Model.AppMetaData appMetaData, l lVar, long j11, int i10, Object obj) {
                if ((i10 & 1) != 0) {
                    j10 = aVar.f20448a;
                }
                long j12 = j10;
                if ((i10 & 2) != 0) {
                    str = aVar.f20449b;
                }
                String str2 = str;
                if ((i10 & 4) != 0) {
                    appMetaData = aVar.f20450c;
                }
                Core.Model.AppMetaData appMetaData2 = appMetaData;
                if ((i10 & 8) != 0) {
                    lVar = aVar.f20451d;
                }
                l lVar2 = lVar;
                if ((i10 & 16) != 0) {
                    j11 = aVar.f20452e;
                }
                return aVar.copy(j12, str2, appMetaData2, lVar2, j11);
            }

            public final long component1() {
                return this.f20448a;
            }

            @NotNull
            public final String component2() {
                return this.f20449b;
            }

            @NotNull
            public final Core.Model.AppMetaData component3() {
                return this.f20450c;
            }

            @NotNull
            public final l component4() {
                return this.f20451d;
            }

            public final long component5() {
                return this.f20452e;
            }

            @NotNull
            public final a copy(long j10, @NotNull String topic, @NotNull Core.Model.AppMetaData metadata, @NotNull l payloadParams, long j11) {
                Intrinsics.checkNotNullParameter(topic, "topic");
                Intrinsics.checkNotNullParameter(metadata, "metadata");
                Intrinsics.checkNotNullParameter(payloadParams, "payloadParams");
                return new a(j10, topic, metadata, payloadParams, j11);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof a)) {
                    return false;
                }
                a aVar = (a) obj;
                return this.f20448a == aVar.f20448a && Intrinsics.areEqual(this.f20449b, aVar.f20449b) && Intrinsics.areEqual(this.f20450c, aVar.f20450c) && Intrinsics.areEqual(this.f20451d, aVar.f20451d) && this.f20452e == aVar.f20452e;
            }

            public final long getExpiry() {
                return this.f20452e;
            }

            public final long getId() {
                return this.f20448a;
            }

            @NotNull
            public final Core.Model.AppMetaData getMetadata() {
                return this.f20450c;
            }

            @NotNull
            public final l getPayloadParams() {
                return this.f20451d;
            }

            @NotNull
            public final String getTopic() {
                return this.f20449b;
            }

            public int hashCode() {
                return (((((((a2.k.a(this.f20448a) * 31) + this.f20449b.hashCode()) * 31) + this.f20450c.hashCode()) * 31) + this.f20451d.hashCode()) * 31) + a2.k.a(this.f20452e);
            }

            @NotNull
            public String toString() {
                return "SessionAuthenticate(id=" + this.f20448a + ", topic=" + this.f20449b + ", metadata=" + this.f20450c + ", payloadParams=" + this.f20451d + ", expiry=" + this.f20452e + ")";
            }
        }

        public static final class b extends i {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final long f20453a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final String f20454b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final String f20455c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final String f20456d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public final String f20457e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public final List f20458f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            public final String f20459g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            public final Map f20460h;

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            public final Map f20461i;

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            public final Map f20462j;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            public final String f20463k;

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            public final String f20464l;

            /* JADX INFO: renamed from: n, reason: collision with root package name */
            public final String f20465n;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(long j10, @NotNull String pairingTopic, @NotNull String name, @NotNull String description, @NotNull String url, @NotNull List<String> icons, @NotNull String redirect, @NotNull Map<String, j.a> requiredNamespaces, @NotNull Map<String, j.a> optionalNamespaces, Map<String, String> map, @NotNull String proposerPublicKey, @NotNull String relayProtocol, String str) {
                super(null);
                Intrinsics.checkNotNullParameter(pairingTopic, "pairingTopic");
                Intrinsics.checkNotNullParameter(name, "name");
                Intrinsics.checkNotNullParameter(description, "description");
                Intrinsics.checkNotNullParameter(url, "url");
                Intrinsics.checkNotNullParameter(icons, "icons");
                Intrinsics.checkNotNullParameter(redirect, "redirect");
                Intrinsics.checkNotNullParameter(requiredNamespaces, "requiredNamespaces");
                Intrinsics.checkNotNullParameter(optionalNamespaces, "optionalNamespaces");
                Intrinsics.checkNotNullParameter(proposerPublicKey, "proposerPublicKey");
                Intrinsics.checkNotNullParameter(relayProtocol, "relayProtocol");
                this.f20453a = j10;
                this.f20454b = pairingTopic;
                this.f20455c = name;
                this.f20456d = description;
                this.f20457e = url;
                this.f20458f = icons;
                this.f20459g = redirect;
                this.f20460h = requiredNamespaces;
                this.f20461i = optionalNamespaces;
                this.f20462j = map;
                this.f20463k = proposerPublicKey;
                this.f20464l = relayProtocol;
                this.f20465n = str;
            }

            public final long component1() {
                return this.f20453a;
            }

            public final Map<String, String> component10() {
                return this.f20462j;
            }

            @NotNull
            public final String component11() {
                return this.f20463k;
            }

            @NotNull
            public final String component12() {
                return this.f20464l;
            }

            public final String component13() {
                return this.f20465n;
            }

            @NotNull
            public final String component2() {
                return this.f20454b;
            }

            @NotNull
            public final String component3() {
                return this.f20455c;
            }

            @NotNull
            public final String component4() {
                return this.f20456d;
            }

            @NotNull
            public final String component5() {
                return this.f20457e;
            }

            @NotNull
            public final List<String> component6() {
                return this.f20458f;
            }

            @NotNull
            public final String component7() {
                return this.f20459g;
            }

            @NotNull
            public final Map<String, j.a> component8() {
                return this.f20460h;
            }

            @NotNull
            public final Map<String, j.a> component9() {
                return this.f20461i;
            }

            @NotNull
            public final b copy(long j10, @NotNull String pairingTopic, @NotNull String name, @NotNull String description, @NotNull String url, @NotNull List<String> icons, @NotNull String redirect, @NotNull Map<String, j.a> requiredNamespaces, @NotNull Map<String, j.a> optionalNamespaces, Map<String, String> map, @NotNull String proposerPublicKey, @NotNull String relayProtocol, String str) {
                Intrinsics.checkNotNullParameter(pairingTopic, "pairingTopic");
                Intrinsics.checkNotNullParameter(name, "name");
                Intrinsics.checkNotNullParameter(description, "description");
                Intrinsics.checkNotNullParameter(url, "url");
                Intrinsics.checkNotNullParameter(icons, "icons");
                Intrinsics.checkNotNullParameter(redirect, "redirect");
                Intrinsics.checkNotNullParameter(requiredNamespaces, "requiredNamespaces");
                Intrinsics.checkNotNullParameter(optionalNamespaces, "optionalNamespaces");
                Intrinsics.checkNotNullParameter(proposerPublicKey, "proposerPublicKey");
                Intrinsics.checkNotNullParameter(relayProtocol, "relayProtocol");
                return new b(j10, pairingTopic, name, description, url, icons, redirect, requiredNamespaces, optionalNamespaces, map, proposerPublicKey, relayProtocol, str);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof b)) {
                    return false;
                }
                b bVar = (b) obj;
                return this.f20453a == bVar.f20453a && Intrinsics.areEqual(this.f20454b, bVar.f20454b) && Intrinsics.areEqual(this.f20455c, bVar.f20455c) && Intrinsics.areEqual(this.f20456d, bVar.f20456d) && Intrinsics.areEqual(this.f20457e, bVar.f20457e) && Intrinsics.areEqual(this.f20458f, bVar.f20458f) && Intrinsics.areEqual(this.f20459g, bVar.f20459g) && Intrinsics.areEqual(this.f20460h, bVar.f20460h) && Intrinsics.areEqual(this.f20461i, bVar.f20461i) && Intrinsics.areEqual(this.f20462j, bVar.f20462j) && Intrinsics.areEqual(this.f20463k, bVar.f20463k) && Intrinsics.areEqual(this.f20464l, bVar.f20464l) && Intrinsics.areEqual(this.f20465n, bVar.f20465n);
            }

            @NotNull
            public final String getDescription() {
                return this.f20456d;
            }

            @NotNull
            public final List<String> getIcons() {
                return this.f20458f;
            }

            public final long getId() {
                return this.f20453a;
            }

            @NotNull
            public final String getName() {
                return this.f20455c;
            }

            @NotNull
            public final Map<String, j.a> getOptionalNamespaces() {
                return this.f20461i;
            }

            @NotNull
            public final String getPairingTopic() {
                return this.f20454b;
            }

            public final Map<String, String> getProperties() {
                return this.f20462j;
            }

            @NotNull
            public final String getProposerPublicKey() {
                return this.f20463k;
            }

            @NotNull
            public final String getRedirect() {
                return this.f20459g;
            }

            public final String getRelayData() {
                return this.f20465n;
            }

            @NotNull
            public final String getRelayProtocol() {
                return this.f20464l;
            }

            @NotNull
            public final Map<String, j.a> getRequiredNamespaces() {
                return this.f20460h;
            }

            @NotNull
            public final String getUrl() {
                return this.f20457e;
            }

            public int hashCode() {
                int iA = ((((((((((((((((a2.k.a(this.f20453a) * 31) + this.f20454b.hashCode()) * 31) + this.f20455c.hashCode()) * 31) + this.f20456d.hashCode()) * 31) + this.f20457e.hashCode()) * 31) + this.f20458f.hashCode()) * 31) + this.f20459g.hashCode()) * 31) + this.f20460h.hashCode()) * 31) + this.f20461i.hashCode()) * 31;
                Map map = this.f20462j;
                int iHashCode = (((((iA + (map == null ? 0 : map.hashCode())) * 31) + this.f20463k.hashCode()) * 31) + this.f20464l.hashCode()) * 31;
                String str = this.f20465n;
                return iHashCode + (str != null ? str.hashCode() : 0);
            }

            @NotNull
            public String toString() {
                return "SessionProposal(id=" + this.f20453a + ", pairingTopic=" + this.f20454b + ", name=" + this.f20455c + ", description=" + this.f20456d + ", url=" + this.f20457e + ", icons=" + this.f20458f + ", redirect=" + this.f20459g + ", requiredNamespaces=" + this.f20460h + ", optionalNamespaces=" + this.f20461i + ", properties=" + this.f20462j + ", proposerPublicKey=" + this.f20463k + ", relayProtocol=" + this.f20464l + ", relayData=" + this.f20465n + ")";
            }
        }

        public static final class c extends i {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final String f20466a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final String f20467b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final Core.Model.AppMetaData f20468c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final a f20469d;

            public static final class a extends i {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final long f20470a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final String f20471b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final String f20472c;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(long j10, @NotNull String method, @NotNull String params) {
                    super(null);
                    Intrinsics.checkNotNullParameter(method, "method");
                    Intrinsics.checkNotNullParameter(params, "params");
                    this.f20470a = j10;
                    this.f20471b = method;
                    this.f20472c = params;
                }

                public static /* synthetic */ a copy$default(a aVar, long j10, String str, String str2, int i10, Object obj) {
                    if ((i10 & 1) != 0) {
                        j10 = aVar.f20470a;
                    }
                    if ((i10 & 2) != 0) {
                        str = aVar.f20471b;
                    }
                    if ((i10 & 4) != 0) {
                        str2 = aVar.f20472c;
                    }
                    return aVar.copy(j10, str, str2);
                }

                public final long component1() {
                    return this.f20470a;
                }

                @NotNull
                public final String component2() {
                    return this.f20471b;
                }

                @NotNull
                public final String component3() {
                    return this.f20472c;
                }

                @NotNull
                public final a copy(long j10, @NotNull String method, @NotNull String params) {
                    Intrinsics.checkNotNullParameter(method, "method");
                    Intrinsics.checkNotNullParameter(params, "params");
                    return new a(j10, method, params);
                }

                public boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    if (!(obj instanceof a)) {
                        return false;
                    }
                    a aVar = (a) obj;
                    return this.f20470a == aVar.f20470a && Intrinsics.areEqual(this.f20471b, aVar.f20471b) && Intrinsics.areEqual(this.f20472c, aVar.f20472c);
                }

                public final long getId() {
                    return this.f20470a;
                }

                @NotNull
                public final String getMethod() {
                    return this.f20471b;
                }

                @NotNull
                public final String getParams() {
                    return this.f20472c;
                }

                public int hashCode() {
                    return (((a2.k.a(this.f20470a) * 31) + this.f20471b.hashCode()) * 31) + this.f20472c.hashCode();
                }

                @NotNull
                public String toString() {
                    return "JSONRPCRequest(id=" + this.f20470a + ", method=" + this.f20471b + ", params=" + this.f20472c + ")";
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(@NotNull String topic, String str, Core.Model.AppMetaData appMetaData, @NotNull a request) {
                super(null);
                Intrinsics.checkNotNullParameter(topic, "topic");
                Intrinsics.checkNotNullParameter(request, "request");
                this.f20466a = topic;
                this.f20467b = str;
                this.f20468c = appMetaData;
                this.f20469d = request;
            }

            public static /* synthetic */ c copy$default(c cVar, String str, String str2, Core.Model.AppMetaData appMetaData, a aVar, int i10, Object obj) {
                if ((i10 & 1) != 0) {
                    str = cVar.f20466a;
                }
                if ((i10 & 2) != 0) {
                    str2 = cVar.f20467b;
                }
                if ((i10 & 4) != 0) {
                    appMetaData = cVar.f20468c;
                }
                if ((i10 & 8) != 0) {
                    aVar = cVar.f20469d;
                }
                return cVar.copy(str, str2, appMetaData, aVar);
            }

            @NotNull
            public final String component1() {
                return this.f20466a;
            }

            public final String component2() {
                return this.f20467b;
            }

            public final Core.Model.AppMetaData component3() {
                return this.f20468c;
            }

            @NotNull
            public final a component4() {
                return this.f20469d;
            }

            @NotNull
            public final c copy(@NotNull String topic, String str, Core.Model.AppMetaData appMetaData, @NotNull a request) {
                Intrinsics.checkNotNullParameter(topic, "topic");
                Intrinsics.checkNotNullParameter(request, "request");
                return new c(topic, str, appMetaData, request);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof c)) {
                    return false;
                }
                c cVar = (c) obj;
                return Intrinsics.areEqual(this.f20466a, cVar.f20466a) && Intrinsics.areEqual(this.f20467b, cVar.f20467b) && Intrinsics.areEqual(this.f20468c, cVar.f20468c) && Intrinsics.areEqual(this.f20469d, cVar.f20469d);
            }

            public final String getChainId() {
                return this.f20467b;
            }

            public final Core.Model.AppMetaData getPeerMetaData() {
                return this.f20468c;
            }

            @NotNull
            public final a getRequest() {
                return this.f20469d;
            }

            @NotNull
            public final String getTopic() {
                return this.f20466a;
            }

            public int hashCode() {
                int iHashCode = this.f20466a.hashCode() * 31;
                String str = this.f20467b;
                int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
                Core.Model.AppMetaData appMetaData = this.f20468c;
                return ((iHashCode2 + (appMetaData != null ? appMetaData.hashCode() : 0)) * 31) + this.f20469d.hashCode();
            }

            @NotNull
            public String toString() {
                return "SessionRequest(topic=" + this.f20466a + ", chainId=" + this.f20467b + ", peerMetaData=" + this.f20468c + ", request=" + this.f20469d + ")";
            }
        }

        public /* synthetic */ i(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public i() {
            super(null);
        }
    }

    public static abstract class j extends Sign$Model {

        public static final class a extends j {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final List f20473a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final List f20474b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final List f20475c;

            public /* synthetic */ a(List list, List list2, List list3, int i10, DefaultConstructorMarker defaultConstructorMarker) {
                this((i10 & 1) != 0 ? null : list, list2, list3);
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ a copy$default(a aVar, List list, List list2, List list3, int i10, Object obj) {
                if ((i10 & 1) != 0) {
                    list = aVar.f20473a;
                }
                if ((i10 & 2) != 0) {
                    list2 = aVar.f20474b;
                }
                if ((i10 & 4) != 0) {
                    list3 = aVar.f20475c;
                }
                return aVar.copy(list, list2, list3);
            }

            public final List<String> component1() {
                return this.f20473a;
            }

            @NotNull
            public final List<String> component2() {
                return this.f20474b;
            }

            @NotNull
            public final List<String> component3() {
                return this.f20475c;
            }

            @NotNull
            public final a copy(List<String> list, @NotNull List<String> methods, @NotNull List<String> events) {
                Intrinsics.checkNotNullParameter(methods, "methods");
                Intrinsics.checkNotNullParameter(events, "events");
                return new a(list, methods, events);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof a)) {
                    return false;
                }
                a aVar = (a) obj;
                return Intrinsics.areEqual(this.f20473a, aVar.f20473a) && Intrinsics.areEqual(this.f20474b, aVar.f20474b) && Intrinsics.areEqual(this.f20475c, aVar.f20475c);
            }

            public final List<String> getChains() {
                return this.f20473a;
            }

            @NotNull
            public final List<String> getEvents() {
                return this.f20475c;
            }

            @NotNull
            public final List<String> getMethods() {
                return this.f20474b;
            }

            public int hashCode() {
                List list = this.f20473a;
                return ((((list == null ? 0 : list.hashCode()) * 31) + this.f20474b.hashCode()) * 31) + this.f20475c.hashCode();
            }

            @NotNull
            public String toString() {
                return "Proposal(chains=" + this.f20473a + ", methods=" + this.f20474b + ", events=" + this.f20475c + ")";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(List<String> list, @NotNull List<String> methods, @NotNull List<String> events) {
                super(null);
                Intrinsics.checkNotNullParameter(methods, "methods");
                Intrinsics.checkNotNullParameter(events, "events");
                this.f20473a = list;
                this.f20474b = methods;
                this.f20475c = events;
            }
        }

        public static final class b extends j {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final List f20476a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final List f20477b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final List f20478c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final List f20479d;

            public /* synthetic */ b(List list, List list2, List list3, List list4, int i10, DefaultConstructorMarker defaultConstructorMarker) {
                this((i10 & 1) != 0 ? null : list, list2, list3, list4);
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ b copy$default(b bVar, List list, List list2, List list3, List list4, int i10, Object obj) {
                if ((i10 & 1) != 0) {
                    list = bVar.f20476a;
                }
                if ((i10 & 2) != 0) {
                    list2 = bVar.f20477b;
                }
                if ((i10 & 4) != 0) {
                    list3 = bVar.f20478c;
                }
                if ((i10 & 8) != 0) {
                    list4 = bVar.f20479d;
                }
                return bVar.copy(list, list2, list3, list4);
            }

            public final List<String> component1() {
                return this.f20476a;
            }

            @NotNull
            public final List<String> component2() {
                return this.f20477b;
            }

            @NotNull
            public final List<String> component3() {
                return this.f20478c;
            }

            @NotNull
            public final List<String> component4() {
                return this.f20479d;
            }

            @NotNull
            public final b copy(List<String> list, @NotNull List<String> accounts, @NotNull List<String> methods, @NotNull List<String> events) {
                Intrinsics.checkNotNullParameter(accounts, "accounts");
                Intrinsics.checkNotNullParameter(methods, "methods");
                Intrinsics.checkNotNullParameter(events, "events");
                return new b(list, accounts, methods, events);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof b)) {
                    return false;
                }
                b bVar = (b) obj;
                return Intrinsics.areEqual(this.f20476a, bVar.f20476a) && Intrinsics.areEqual(this.f20477b, bVar.f20477b) && Intrinsics.areEqual(this.f20478c, bVar.f20478c) && Intrinsics.areEqual(this.f20479d, bVar.f20479d);
            }

            @NotNull
            public final List<String> getAccounts() {
                return this.f20477b;
            }

            public final List<String> getChains() {
                return this.f20476a;
            }

            @NotNull
            public final List<String> getEvents() {
                return this.f20479d;
            }

            @NotNull
            public final List<String> getMethods() {
                return this.f20478c;
            }

            public int hashCode() {
                List list = this.f20476a;
                return ((((((list == null ? 0 : list.hashCode()) * 31) + this.f20477b.hashCode()) * 31) + this.f20478c.hashCode()) * 31) + this.f20479d.hashCode();
            }

            @NotNull
            public String toString() {
                return "Session(chains=" + this.f20476a + ", accounts=" + this.f20477b + ", methods=" + this.f20478c + ", events=" + this.f20479d + ")";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(List<String> list, @NotNull List<String> accounts, @NotNull List<String> methods, @NotNull List<String> events) {
                super(null);
                Intrinsics.checkNotNullParameter(accounts, "accounts");
                Intrinsics.checkNotNullParameter(methods, "methods");
                Intrinsics.checkNotNullParameter(events, "events");
                this.f20476a = list;
                this.f20477b = accounts;
                this.f20478c = methods;
                this.f20479d = events;
            }
        }

        public /* synthetic */ j(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public j() {
            super(null);
        }
    }

    public static final class k extends Sign$Model {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f20480a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Core.Model.AppMetaData f20481b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(@NotNull String topic, Core.Model.AppMetaData appMetaData) {
            super(null);
            Intrinsics.checkNotNullParameter(topic, "topic");
            this.f20480a = topic;
            this.f20481b = appMetaData;
        }

        public static /* synthetic */ k copy$default(k kVar, String str, Core.Model.AppMetaData appMetaData, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = kVar.f20480a;
            }
            if ((i10 & 2) != 0) {
                appMetaData = kVar.f20481b;
            }
            return kVar.copy(str, appMetaData);
        }

        @NotNull
        public final String component1() {
            return this.f20480a;
        }

        public final Core.Model.AppMetaData component2() {
            return this.f20481b;
        }

        @NotNull
        public final k copy(@NotNull String topic, Core.Model.AppMetaData appMetaData) {
            Intrinsics.checkNotNullParameter(topic, "topic");
            return new k(topic, appMetaData);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof k)) {
                return false;
            }
            k kVar = (k) obj;
            return Intrinsics.areEqual(this.f20480a, kVar.f20480a) && Intrinsics.areEqual(this.f20481b, kVar.f20481b);
        }

        public final Core.Model.AppMetaData getMetaData() {
            return this.f20481b;
        }

        @NotNull
        public final String getTopic() {
            return this.f20480a;
        }

        public int hashCode() {
            int iHashCode = this.f20480a.hashCode() * 31;
            Core.Model.AppMetaData appMetaData = this.f20481b;
            return iHashCode + (appMetaData == null ? 0 : appMetaData.hashCode());
        }

        @NotNull
        public String toString() {
            return "Pairing(topic=" + this.f20480a + ", metaData=" + this.f20481b + ")";
        }
    }

    public static final class l extends Sign$Model {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final List f20482a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f20483b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f20484c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final String f20485d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final String f20486e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final String f20487f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final String f20488g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final String f20489h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final String f20490i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final String f20491j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public List f20492k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(@NotNull List<String> chains, @NotNull String domain, @NotNull String nonce, @NotNull String aud, String str, String str2, String str3, @NotNull String iat, String str4, String str5, List<String> list) {
            super(null);
            Intrinsics.checkNotNullParameter(chains, "chains");
            Intrinsics.checkNotNullParameter(domain, "domain");
            Intrinsics.checkNotNullParameter(nonce, "nonce");
            Intrinsics.checkNotNullParameter(aud, "aud");
            Intrinsics.checkNotNullParameter(iat, "iat");
            this.f20482a = chains;
            this.f20483b = domain;
            this.f20484c = nonce;
            this.f20485d = aud;
            this.f20486e = str;
            this.f20487f = str2;
            this.f20488g = str3;
            this.f20489h = iat;
            this.f20490i = str4;
            this.f20491j = str5;
            this.f20492k = list;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ l copy$default(l lVar, List list, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, List list2, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                list = lVar.f20482a;
            }
            if ((i10 & 2) != 0) {
                str = lVar.f20483b;
            }
            if ((i10 & 4) != 0) {
                str2 = lVar.f20484c;
            }
            if ((i10 & 8) != 0) {
                str3 = lVar.f20485d;
            }
            if ((i10 & 16) != 0) {
                str4 = lVar.f20486e;
            }
            if ((i10 & 32) != 0) {
                str5 = lVar.f20487f;
            }
            if ((i10 & 64) != 0) {
                str6 = lVar.f20488g;
            }
            if ((i10 & 128) != 0) {
                str7 = lVar.f20489h;
            }
            if ((i10 & 256) != 0) {
                str8 = lVar.f20490i;
            }
            if ((i10 & 512) != 0) {
                str9 = lVar.f20491j;
            }
            if ((i10 & 1024) != 0) {
                list2 = lVar.f20492k;
            }
            String str10 = str9;
            List list3 = list2;
            String str11 = str7;
            String str12 = str8;
            String str13 = str5;
            String str14 = str6;
            String str15 = str4;
            String str16 = str2;
            return lVar.copy(list, str, str16, str3, str15, str13, str14, str11, str12, str10, list3);
        }

        @NotNull
        public final List<String> component1() {
            return this.f20482a;
        }

        public final String component10() {
            return this.f20491j;
        }

        public final List<String> component11() {
            return this.f20492k;
        }

        @NotNull
        public final String component2() {
            return this.f20483b;
        }

        @NotNull
        public final String component3() {
            return this.f20484c;
        }

        @NotNull
        public final String component4() {
            return this.f20485d;
        }

        public final String component5() {
            return this.f20486e;
        }

        public final String component6() {
            return this.f20487f;
        }

        public final String component7() {
            return this.f20488g;
        }

        @NotNull
        public final String component8() {
            return this.f20489h;
        }

        public final String component9() {
            return this.f20490i;
        }

        @NotNull
        public final l copy(@NotNull List<String> chains, @NotNull String domain, @NotNull String nonce, @NotNull String aud, String str, String str2, String str3, @NotNull String iat, String str4, String str5, List<String> list) {
            Intrinsics.checkNotNullParameter(chains, "chains");
            Intrinsics.checkNotNullParameter(domain, "domain");
            Intrinsics.checkNotNullParameter(nonce, "nonce");
            Intrinsics.checkNotNullParameter(aud, "aud");
            Intrinsics.checkNotNullParameter(iat, "iat");
            return new l(chains, domain, nonce, aud, str, str2, str3, iat, str4, str5, list);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof l)) {
                return false;
            }
            l lVar = (l) obj;
            return Intrinsics.areEqual(this.f20482a, lVar.f20482a) && Intrinsics.areEqual(this.f20483b, lVar.f20483b) && Intrinsics.areEqual(this.f20484c, lVar.f20484c) && Intrinsics.areEqual(this.f20485d, lVar.f20485d) && Intrinsics.areEqual(this.f20486e, lVar.f20486e) && Intrinsics.areEqual(this.f20487f, lVar.f20487f) && Intrinsics.areEqual(this.f20488g, lVar.f20488g) && Intrinsics.areEqual(this.f20489h, lVar.f20489h) && Intrinsics.areEqual(this.f20490i, lVar.f20490i) && Intrinsics.areEqual(this.f20491j, lVar.f20491j) && Intrinsics.areEqual(this.f20492k, lVar.f20492k);
        }

        @NotNull
        public final String getAud() {
            return this.f20485d;
        }

        @NotNull
        public final List<String> getChains() {
            return this.f20482a;
        }

        @NotNull
        public final String getDomain() {
            return this.f20483b;
        }

        public final String getExp() {
            return this.f20488g;
        }

        @NotNull
        public final String getIat() {
            return this.f20489h;
        }

        public final String getNbf() {
            return this.f20487f;
        }

        @NotNull
        public final String getNonce() {
            return this.f20484c;
        }

        public final String getRequestId() {
            return this.f20491j;
        }

        public final List<String> getResources() {
            return this.f20492k;
        }

        public final String getStatement() {
            return this.f20490i;
        }

        public final String getType() {
            return this.f20486e;
        }

        public int hashCode() {
            int iHashCode = ((((((this.f20482a.hashCode() * 31) + this.f20483b.hashCode()) * 31) + this.f20484c.hashCode()) * 31) + this.f20485d.hashCode()) * 31;
            String str = this.f20486e;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.f20487f;
            int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.f20488g;
            int iHashCode4 = (((iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.f20489h.hashCode()) * 31;
            String str4 = this.f20490i;
            int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.f20491j;
            int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
            List list = this.f20492k;
            return iHashCode6 + (list != null ? list.hashCode() : 0);
        }

        public final void setResources(List<String> list) {
            this.f20492k = list;
        }

        @NotNull
        public String toString() {
            return "PayloadParams(chains=" + this.f20482a + ", domain=" + this.f20483b + ", nonce=" + this.f20484c + ", aud=" + this.f20485d + ", type=" + this.f20486e + ", nbf=" + this.f20487f + ", exp=" + this.f20488g + ", iat=" + this.f20489h + ", statement=" + this.f20490i + ", requestId=" + this.f20491j + ", resources=" + this.f20492k + ")";
        }
    }

    public static final class m extends Sign$Model {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f20493a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f20494b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f20495c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final String f20496d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final String f20497e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m(long j10, @NotNull String topic, @NotNull String method, String str, @NotNull String params) {
            super(null);
            Intrinsics.checkNotNullParameter(topic, "topic");
            Intrinsics.checkNotNullParameter(method, "method");
            Intrinsics.checkNotNullParameter(params, "params");
            this.f20493a = j10;
            this.f20494b = topic;
            this.f20495c = method;
            this.f20496d = str;
            this.f20497e = params;
        }

        public static /* synthetic */ m copy$default(m mVar, long j10, String str, String str2, String str3, String str4, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                j10 = mVar.f20493a;
            }
            long j11 = j10;
            if ((i10 & 2) != 0) {
                str = mVar.f20494b;
            }
            String str5 = str;
            if ((i10 & 4) != 0) {
                str2 = mVar.f20495c;
            }
            String str6 = str2;
            if ((i10 & 8) != 0) {
                str3 = mVar.f20496d;
            }
            String str7 = str3;
            if ((i10 & 16) != 0) {
                str4 = mVar.f20497e;
            }
            return mVar.copy(j11, str5, str6, str7, str4);
        }

        public final long component1() {
            return this.f20493a;
        }

        @NotNull
        public final String component2() {
            return this.f20494b;
        }

        @NotNull
        public final String component3() {
            return this.f20495c;
        }

        public final String component4() {
            return this.f20496d;
        }

        @NotNull
        public final String component5() {
            return this.f20497e;
        }

        @NotNull
        public final m copy(long j10, @NotNull String topic, @NotNull String method, String str, @NotNull String params) {
            Intrinsics.checkNotNullParameter(topic, "topic");
            Intrinsics.checkNotNullParameter(method, "method");
            Intrinsics.checkNotNullParameter(params, "params");
            return new m(j10, topic, method, str, params);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof m)) {
                return false;
            }
            m mVar = (m) obj;
            return this.f20493a == mVar.f20493a && Intrinsics.areEqual(this.f20494b, mVar.f20494b) && Intrinsics.areEqual(this.f20495c, mVar.f20495c) && Intrinsics.areEqual(this.f20496d, mVar.f20496d) && Intrinsics.areEqual(this.f20497e, mVar.f20497e);
        }

        public final String getChainId() {
            return this.f20496d;
        }

        @NotNull
        public final String getMethod() {
            return this.f20495c;
        }

        @NotNull
        public final String getParams() {
            return this.f20497e;
        }

        public final long getRequestId() {
            return this.f20493a;
        }

        @NotNull
        public final String getTopic() {
            return this.f20494b;
        }

        public int hashCode() {
            int iA = ((((a2.k.a(this.f20493a) * 31) + this.f20494b.hashCode()) * 31) + this.f20495c.hashCode()) * 31;
            String str = this.f20496d;
            return ((iA + (str == null ? 0 : str.hashCode())) * 31) + this.f20497e.hashCode();
        }

        @NotNull
        public String toString() {
            return "PendingRequest(requestId=" + this.f20493a + ", topic=" + this.f20494b + ", method=" + this.f20495c + ", chainId=" + this.f20496d + ", params=" + this.f20497e + ")";
        }
    }

    public static abstract class n extends Sign$Model {

        public static final class a extends n {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final Throwable f20498a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(@NotNull Throwable error) {
                super(null);
                Intrinsics.checkNotNullParameter(error, "error");
                this.f20498a = error;
            }

            public static /* synthetic */ a copy$default(a aVar, Throwable th2, int i10, Object obj) {
                if ((i10 & 1) != 0) {
                    th2 = aVar.f20498a;
                }
                return aVar.copy(th2);
            }

            @NotNull
            public final Throwable component1() {
                return this.f20498a;
            }

            @NotNull
            public final a copy(@NotNull Throwable error) {
                Intrinsics.checkNotNullParameter(error, "error");
                return new a(error);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof a) && Intrinsics.areEqual(this.f20498a, ((a) obj).f20498a);
            }

            @NotNull
            public final Throwable getError() {
                return this.f20498a;
            }

            public int hashCode() {
                return this.f20498a.hashCode();
            }

            @NotNull
            public String toString() {
                return "Error(error=" + this.f20498a + ")";
            }
        }

        public static final class b extends n {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final String f20499a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(@NotNull String topic) {
                super(null);
                Intrinsics.checkNotNullParameter(topic, "topic");
                this.f20499a = topic;
            }

            public static /* synthetic */ b copy$default(b bVar, String str, int i10, Object obj) {
                if ((i10 & 1) != 0) {
                    str = bVar.f20499a;
                }
                return bVar.copy(str);
            }

            @NotNull
            public final String component1() {
                return this.f20499a;
            }

            @NotNull
            public final b copy(@NotNull String topic) {
                Intrinsics.checkNotNullParameter(topic, "topic");
                return new b(topic);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof b) && Intrinsics.areEqual(this.f20499a, ((b) obj).f20499a);
            }

            @NotNull
            public final String getTopic() {
                return this.f20499a;
            }

            public int hashCode() {
                return this.f20499a.hashCode();
            }

            @NotNull
            public String toString() {
                return "Success(topic=" + this.f20499a + ")";
            }
        }

        public /* synthetic */ n(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public n() {
            super(null);
        }
    }

    public static final class o extends Sign$Model {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f20500a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f20501b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public o(@NotNull String topic, @NotNull String reason) {
            super(null);
            Intrinsics.checkNotNullParameter(topic, "topic");
            Intrinsics.checkNotNullParameter(reason, "reason");
            this.f20500a = topic;
            this.f20501b = reason;
        }

        public static /* synthetic */ o copy$default(o oVar, String str, String str2, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = oVar.f20500a;
            }
            if ((i10 & 2) != 0) {
                str2 = oVar.f20501b;
            }
            return oVar.copy(str, str2);
        }

        @NotNull
        public final String component1() {
            return this.f20500a;
        }

        @NotNull
        public final String component2() {
            return this.f20501b;
        }

        @NotNull
        public final o copy(@NotNull String topic, @NotNull String reason) {
            Intrinsics.checkNotNullParameter(topic, "topic");
            Intrinsics.checkNotNullParameter(reason, "reason");
            return new o(topic, reason);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof o)) {
                return false;
            }
            o oVar = (o) obj;
            return Intrinsics.areEqual(this.f20500a, oVar.f20500a) && Intrinsics.areEqual(this.f20501b, oVar.f20501b);
        }

        @NotNull
        public final String getReason() {
            return this.f20501b;
        }

        @NotNull
        public final String getTopic() {
            return this.f20500a;
        }

        public int hashCode() {
            return (this.f20500a.hashCode() * 31) + this.f20501b.hashCode();
        }

        @NotNull
        public String toString() {
            return "RejectedSession(topic=" + this.f20500a + ", reason=" + this.f20501b + ")";
        }
    }

    public static final class p extends com.reown.sign.client.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f20502a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f20503b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f20504c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final String f20505d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final String f20506e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public p(long j10, @NotNull String sessionTopic, @NotNull String method, @NotNull String params, @NotNull String chainId) {
            super(null);
            Intrinsics.checkNotNullParameter(sessionTopic, "sessionTopic");
            Intrinsics.checkNotNullParameter(method, "method");
            Intrinsics.checkNotNullParameter(params, "params");
            Intrinsics.checkNotNullParameter(chainId, "chainId");
            this.f20502a = j10;
            this.f20503b = sessionTopic;
            this.f20504c = method;
            this.f20505d = params;
            this.f20506e = chainId;
        }

        public static /* synthetic */ p copy$default(p pVar, long j10, String str, String str2, String str3, String str4, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                j10 = pVar.f20502a;
            }
            long j11 = j10;
            if ((i10 & 2) != 0) {
                str = pVar.f20503b;
            }
            String str5 = str;
            if ((i10 & 4) != 0) {
                str2 = pVar.f20504c;
            }
            String str6 = str2;
            if ((i10 & 8) != 0) {
                str3 = pVar.f20505d;
            }
            String str7 = str3;
            if ((i10 & 16) != 0) {
                str4 = pVar.f20506e;
            }
            return pVar.copy(j11, str5, str6, str7, str4);
        }

        public final long component1() {
            return this.f20502a;
        }

        @NotNull
        public final String component2() {
            return this.f20503b;
        }

        @NotNull
        public final String component3() {
            return this.f20504c;
        }

        @NotNull
        public final String component4() {
            return this.f20505d;
        }

        @NotNull
        public final String component5() {
            return this.f20506e;
        }

        @NotNull
        public final p copy(long j10, @NotNull String sessionTopic, @NotNull String method, @NotNull String params, @NotNull String chainId) {
            Intrinsics.checkNotNullParameter(sessionTopic, "sessionTopic");
            Intrinsics.checkNotNullParameter(method, "method");
            Intrinsics.checkNotNullParameter(params, "params");
            Intrinsics.checkNotNullParameter(chainId, "chainId");
            return new p(j10, sessionTopic, method, params, chainId);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof p)) {
                return false;
            }
            p pVar = (p) obj;
            return this.f20502a == pVar.f20502a && Intrinsics.areEqual(this.f20503b, pVar.f20503b) && Intrinsics.areEqual(this.f20504c, pVar.f20504c) && Intrinsics.areEqual(this.f20505d, pVar.f20505d) && Intrinsics.areEqual(this.f20506e, pVar.f20506e);
        }

        @NotNull
        public final String getChainId() {
            return this.f20506e;
        }

        @NotNull
        public final String getMethod() {
            return this.f20504c;
        }

        @NotNull
        public final String getParams() {
            return this.f20505d;
        }

        public final long getRequestId() {
            return this.f20502a;
        }

        @NotNull
        public final String getSessionTopic() {
            return this.f20503b;
        }

        public int hashCode() {
            return (((((((a2.k.a(this.f20502a) * 31) + this.f20503b.hashCode()) * 31) + this.f20504c.hashCode()) * 31) + this.f20505d.hashCode()) * 31) + this.f20506e.hashCode();
        }

        @NotNull
        public String toString() {
            return "SentRequest(requestId=" + this.f20502a + ", sessionTopic=" + this.f20503b + ", method=" + this.f20504c + ", params=" + this.f20505d + ", chainId=" + this.f20506e + ")";
        }
    }

    public static final class q extends Sign$Model {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f20507a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f20508b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f20509c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Map f20510d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final Map f20511e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final Map f20512f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final Core.Model.AppMetaData f20513g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final String f20514h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public q(@NotNull String pairingTopic, @NotNull String topic, long j10, @NotNull Map<String, j.a> requiredNamespaces, Map<String, j.a> map, @NotNull Map<String, j.b> namespaces, Core.Model.AppMetaData appMetaData) {
            super(0 == true ? 1 : 0);
            Intrinsics.checkNotNullParameter(pairingTopic, "pairingTopic");
            Intrinsics.checkNotNullParameter(topic, "topic");
            Intrinsics.checkNotNullParameter(requiredNamespaces, "requiredNamespaces");
            Intrinsics.checkNotNullParameter(namespaces, "namespaces");
            this.f20507a = pairingTopic;
            this.f20508b = topic;
            this.f20509c = j10;
            this.f20510d = requiredNamespaces;
            this.f20511e = map;
            this.f20512f = namespaces;
            this.f20513g = appMetaData;
            this.f20514h = appMetaData != null ? appMetaData.getRedirect() : null;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ q copy$default(q qVar, String str, String str2, long j10, Map map, Map map2, Map map3, Core.Model.AppMetaData appMetaData, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = qVar.f20507a;
            }
            if ((i10 & 2) != 0) {
                str2 = qVar.f20508b;
            }
            if ((i10 & 4) != 0) {
                j10 = qVar.f20509c;
            }
            if ((i10 & 8) != 0) {
                map = qVar.f20510d;
            }
            if ((i10 & 16) != 0) {
                map2 = qVar.f20511e;
            }
            if ((i10 & 32) != 0) {
                map3 = qVar.f20512f;
            }
            if ((i10 & 64) != 0) {
                appMetaData = qVar.f20513g;
            }
            long j11 = j10;
            return qVar.copy(str, str2, j11, map, map2, map3, appMetaData);
        }

        @NotNull
        public final String component1() {
            return this.f20507a;
        }

        @NotNull
        public final String component2() {
            return this.f20508b;
        }

        public final long component3() {
            return this.f20509c;
        }

        @NotNull
        public final Map<String, j.a> component4() {
            return this.f20510d;
        }

        public final Map<String, j.a> component5() {
            return this.f20511e;
        }

        @NotNull
        public final Map<String, j.b> component6() {
            return this.f20512f;
        }

        public final Core.Model.AppMetaData component7() {
            return this.f20513g;
        }

        @NotNull
        public final q copy(@NotNull String pairingTopic, @NotNull String topic, long j10, @NotNull Map<String, j.a> requiredNamespaces, Map<String, j.a> map, @NotNull Map<String, j.b> namespaces, Core.Model.AppMetaData appMetaData) {
            Intrinsics.checkNotNullParameter(pairingTopic, "pairingTopic");
            Intrinsics.checkNotNullParameter(topic, "topic");
            Intrinsics.checkNotNullParameter(requiredNamespaces, "requiredNamespaces");
            Intrinsics.checkNotNullParameter(namespaces, "namespaces");
            return new q(pairingTopic, topic, j10, requiredNamespaces, map, namespaces, appMetaData);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof q)) {
                return false;
            }
            q qVar = (q) obj;
            return Intrinsics.areEqual(this.f20507a, qVar.f20507a) && Intrinsics.areEqual(this.f20508b, qVar.f20508b) && this.f20509c == qVar.f20509c && Intrinsics.areEqual(this.f20510d, qVar.f20510d) && Intrinsics.areEqual(this.f20511e, qVar.f20511e) && Intrinsics.areEqual(this.f20512f, qVar.f20512f) && Intrinsics.areEqual(this.f20513g, qVar.f20513g);
        }

        public final long getExpiry() {
            return this.f20509c;
        }

        public final Core.Model.AppMetaData getMetaData() {
            return this.f20513g;
        }

        @NotNull
        public final Map<String, j.b> getNamespaces() {
            return this.f20512f;
        }

        public final Map<String, j.a> getOptionalNamespaces() {
            return this.f20511e;
        }

        @NotNull
        public final String getPairingTopic() {
            return this.f20507a;
        }

        public final String getRedirect() {
            return this.f20514h;
        }

        @NotNull
        public final Map<String, j.a> getRequiredNamespaces() {
            return this.f20510d;
        }

        @NotNull
        public final String getTopic() {
            return this.f20508b;
        }

        public int hashCode() {
            int iHashCode = ((((((this.f20507a.hashCode() * 31) + this.f20508b.hashCode()) * 31) + a2.k.a(this.f20509c)) * 31) + this.f20510d.hashCode()) * 31;
            Map map = this.f20511e;
            int iHashCode2 = (((iHashCode + (map == null ? 0 : map.hashCode())) * 31) + this.f20512f.hashCode()) * 31;
            Core.Model.AppMetaData appMetaData = this.f20513g;
            return iHashCode2 + (appMetaData != null ? appMetaData.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Session(pairingTopic=" + this.f20507a + ", topic=" + this.f20508b + ", expiry=" + this.f20509c + ", requiredNamespaces=" + this.f20510d + ", optionalNamespaces=" + this.f20511e + ", namespaces=" + this.f20512f + ", metaData=" + this.f20513g + ")";
        }
    }

    public static final class r {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f20515a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f20516b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final a f20517c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final l f20518d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final long f20519e;

        public static final class a extends Sign$Model {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final String f20520a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final Core.Model.AppMetaData f20521b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(@NotNull String publicKey, Core.Model.AppMetaData appMetaData) {
                super(null);
                Intrinsics.checkNotNullParameter(publicKey, "publicKey");
                this.f20520a = publicKey;
                this.f20521b = appMetaData;
            }

            public static /* synthetic */ a copy$default(a aVar, String str, Core.Model.AppMetaData appMetaData, int i10, Object obj) {
                if ((i10 & 1) != 0) {
                    str = aVar.f20520a;
                }
                if ((i10 & 2) != 0) {
                    appMetaData = aVar.f20521b;
                }
                return aVar.copy(str, appMetaData);
            }

            @NotNull
            public final String component1() {
                return this.f20520a;
            }

            public final Core.Model.AppMetaData component2() {
                return this.f20521b;
            }

            @NotNull
            public final a copy(@NotNull String publicKey, Core.Model.AppMetaData appMetaData) {
                Intrinsics.checkNotNullParameter(publicKey, "publicKey");
                return new a(publicKey, appMetaData);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof a)) {
                    return false;
                }
                a aVar = (a) obj;
                return Intrinsics.areEqual(this.f20520a, aVar.f20520a) && Intrinsics.areEqual(this.f20521b, aVar.f20521b);
            }

            public final Core.Model.AppMetaData getMetadata() {
                return this.f20521b;
            }

            @NotNull
            public final String getPublicKey() {
                return this.f20520a;
            }

            public int hashCode() {
                int iHashCode = this.f20520a.hashCode() * 31;
                Core.Model.AppMetaData appMetaData = this.f20521b;
                return iHashCode + (appMetaData == null ? 0 : appMetaData.hashCode());
            }

            @NotNull
            public String toString() {
                return "Participant(publicKey=" + this.f20520a + ", metadata=" + this.f20521b + ")";
            }
        }

        public r(long j10, @NotNull String topic, @NotNull a participant, @NotNull l payloadParams, long j11) {
            Intrinsics.checkNotNullParameter(topic, "topic");
            Intrinsics.checkNotNullParameter(participant, "participant");
            Intrinsics.checkNotNullParameter(payloadParams, "payloadParams");
            this.f20515a = j10;
            this.f20516b = topic;
            this.f20517c = participant;
            this.f20518d = payloadParams;
            this.f20519e = j11;
        }

        public static /* synthetic */ r copy$default(r rVar, long j10, String str, a aVar, l lVar, long j11, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                j10 = rVar.f20515a;
            }
            long j12 = j10;
            if ((i10 & 2) != 0) {
                str = rVar.f20516b;
            }
            String str2 = str;
            if ((i10 & 4) != 0) {
                aVar = rVar.f20517c;
            }
            a aVar2 = aVar;
            if ((i10 & 8) != 0) {
                lVar = rVar.f20518d;
            }
            l lVar2 = lVar;
            if ((i10 & 16) != 0) {
                j11 = rVar.f20519e;
            }
            return rVar.copy(j12, str2, aVar2, lVar2, j11);
        }

        public final long component1() {
            return this.f20515a;
        }

        @NotNull
        public final String component2() {
            return this.f20516b;
        }

        @NotNull
        public final a component3() {
            return this.f20517c;
        }

        @NotNull
        public final l component4() {
            return this.f20518d;
        }

        public final long component5() {
            return this.f20519e;
        }

        @NotNull
        public final r copy(long j10, @NotNull String topic, @NotNull a participant, @NotNull l payloadParams, long j11) {
            Intrinsics.checkNotNullParameter(topic, "topic");
            Intrinsics.checkNotNullParameter(participant, "participant");
            Intrinsics.checkNotNullParameter(payloadParams, "payloadParams");
            return new r(j10, topic, participant, payloadParams, j11);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof r)) {
                return false;
            }
            r rVar = (r) obj;
            return this.f20515a == rVar.f20515a && Intrinsics.areEqual(this.f20516b, rVar.f20516b) && Intrinsics.areEqual(this.f20517c, rVar.f20517c) && Intrinsics.areEqual(this.f20518d, rVar.f20518d) && this.f20519e == rVar.f20519e;
        }

        public final long getExpiry() {
            return this.f20519e;
        }

        public final long getId() {
            return this.f20515a;
        }

        @NotNull
        public final a getParticipant() {
            return this.f20517c;
        }

        @NotNull
        public final l getPayloadParams() {
            return this.f20518d;
        }

        @NotNull
        public final String getTopic() {
            return this.f20516b;
        }

        public int hashCode() {
            return (((((((a2.k.a(this.f20515a) * 31) + this.f20516b.hashCode()) * 31) + this.f20517c.hashCode()) * 31) + this.f20518d.hashCode()) * 31) + a2.k.a(this.f20519e);
        }

        @NotNull
        public String toString() {
            return "SessionAuthenticate(id=" + this.f20515a + ", topic=" + this.f20516b + ", participant=" + this.f20517c + ", payloadParams=" + this.f20518d + ", expiry=" + this.f20519e + ")";
        }
    }

    public static abstract class s extends Sign$Model {

        public static final class a extends s {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final long f20522a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final int f20523b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final String f20524c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(long j10, int i10, @NotNull String message) {
                super(null);
                Intrinsics.checkNotNullParameter(message, "message");
                this.f20522a = j10;
                this.f20523b = i10;
                this.f20524c = message;
            }

            public static /* synthetic */ a copy$default(a aVar, long j10, int i10, String str, int i11, Object obj) {
                if ((i11 & 1) != 0) {
                    j10 = aVar.f20522a;
                }
                if ((i11 & 2) != 0) {
                    i10 = aVar.f20523b;
                }
                if ((i11 & 4) != 0) {
                    str = aVar.f20524c;
                }
                return aVar.copy(j10, i10, str);
            }

            public final long component1() {
                return this.f20522a;
            }

            public final int component2() {
                return this.f20523b;
            }

            @NotNull
            public final String component3() {
                return this.f20524c;
            }

            @NotNull
            public final a copy(long j10, int i10, @NotNull String message) {
                Intrinsics.checkNotNullParameter(message, "message");
                return new a(j10, i10, message);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof a)) {
                    return false;
                }
                a aVar = (a) obj;
                return this.f20522a == aVar.f20522a && this.f20523b == aVar.f20523b && Intrinsics.areEqual(this.f20524c, aVar.f20524c);
            }

            public final int getCode() {
                return this.f20523b;
            }

            public final long getId() {
                return this.f20522a;
            }

            @NotNull
            public final String getMessage() {
                return this.f20524c;
            }

            public int hashCode() {
                return (((a2.k.a(this.f20522a) * 31) + this.f20523b) * 31) + this.f20524c.hashCode();
            }

            @NotNull
            public String toString() {
                return "Error(id=" + this.f20522a + ", code=" + this.f20523b + ", message=" + this.f20524c + ")";
            }
        }

        public static final class b extends s {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final long f20525a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final List f20526b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final q f20527c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(long j10, @NotNull List<Cacao> cacaos, q qVar) {
                super(null);
                Intrinsics.checkNotNullParameter(cacaos, "cacaos");
                this.f20525a = j10;
                this.f20526b = cacaos;
                this.f20527c = qVar;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ b copy$default(b bVar, long j10, List list, q qVar, int i10, Object obj) {
                if ((i10 & 1) != 0) {
                    j10 = bVar.f20525a;
                }
                if ((i10 & 2) != 0) {
                    list = bVar.f20526b;
                }
                if ((i10 & 4) != 0) {
                    qVar = bVar.f20527c;
                }
                return bVar.copy(j10, list, qVar);
            }

            public final long component1() {
                return this.f20525a;
            }

            @NotNull
            public final List<Cacao> component2() {
                return this.f20526b;
            }

            public final q component3() {
                return this.f20527c;
            }

            @NotNull
            public final b copy(long j10, @NotNull List<Cacao> cacaos, q qVar) {
                Intrinsics.checkNotNullParameter(cacaos, "cacaos");
                return new b(j10, cacaos, qVar);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof b)) {
                    return false;
                }
                b bVar = (b) obj;
                return this.f20525a == bVar.f20525a && Intrinsics.areEqual(this.f20526b, bVar.f20526b) && Intrinsics.areEqual(this.f20527c, bVar.f20527c);
            }

            @NotNull
            public final List<Cacao> getCacaos() {
                return this.f20526b;
            }

            public final long getId() {
                return this.f20525a;
            }

            public final q getSession() {
                return this.f20527c;
            }

            public int hashCode() {
                int iA = ((a2.k.a(this.f20525a) * 31) + this.f20526b.hashCode()) * 31;
                q qVar = this.f20527c;
                return iA + (qVar == null ? 0 : qVar.hashCode());
            }

            @NotNull
            public String toString() {
                return "Result(id=" + this.f20525a + ", cacaos=" + this.f20526b + ", session=" + this.f20527c + ")";
            }
        }

        public /* synthetic */ s(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public s() {
            super(null);
        }
    }

    public static final class t extends Sign$Model {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f20528a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f20529b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public t(@NotNull String name, @NotNull String data) {
            super(null);
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(data, "data");
            this.f20528a = name;
            this.f20529b = data;
        }

        public static /* synthetic */ t copy$default(t tVar, String str, String str2, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = tVar.f20528a;
            }
            if ((i10 & 2) != 0) {
                str2 = tVar.f20529b;
            }
            return tVar.copy(str, str2);
        }

        @NotNull
        public final String component1() {
            return this.f20528a;
        }

        @NotNull
        public final String component2() {
            return this.f20529b;
        }

        @NotNull
        public final t copy(@NotNull String name, @NotNull String data) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(data, "data");
            return new t(name, data);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof t)) {
                return false;
            }
            t tVar = (t) obj;
            return Intrinsics.areEqual(this.f20528a, tVar.f20528a) && Intrinsics.areEqual(this.f20529b, tVar.f20529b);
        }

        @NotNull
        public final String getData() {
            return this.f20529b;
        }

        @NotNull
        public final String getName() {
            return this.f20528a;
        }

        public int hashCode() {
            return (this.f20528a.hashCode() * 31) + this.f20529b.hashCode();
        }

        @NotNull
        public String toString() {
            return "SessionEvent(name=" + this.f20528a + ", data=" + this.f20529b + ")";
        }
    }

    public static final class u extends Sign$Model {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f20530a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f20531b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f20532c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final String f20533d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final List f20534e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final String f20535f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final Map f20536g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final Map f20537h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final Map f20538i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final String f20539j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final String f20540k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public final String f20541l;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public final Map f20542n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public u(@NotNull String pairingTopic, @NotNull String name, @NotNull String description, @NotNull String url, @NotNull List<URI> icons, @NotNull String redirect, @NotNull Map<String, j.a> requiredNamespaces, @NotNull Map<String, j.a> optionalNamespaces, Map<String, String> map, @NotNull String proposerPublicKey, @NotNull String relayProtocol, String str, Map<String, String> map2) {
            super(null);
            Intrinsics.checkNotNullParameter(pairingTopic, "pairingTopic");
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(description, "description");
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(icons, "icons");
            Intrinsics.checkNotNullParameter(redirect, "redirect");
            Intrinsics.checkNotNullParameter(requiredNamespaces, "requiredNamespaces");
            Intrinsics.checkNotNullParameter(optionalNamespaces, "optionalNamespaces");
            Intrinsics.checkNotNullParameter(proposerPublicKey, "proposerPublicKey");
            Intrinsics.checkNotNullParameter(relayProtocol, "relayProtocol");
            this.f20530a = pairingTopic;
            this.f20531b = name;
            this.f20532c = description;
            this.f20533d = url;
            this.f20534e = icons;
            this.f20535f = redirect;
            this.f20536g = requiredNamespaces;
            this.f20537h = optionalNamespaces;
            this.f20538i = map;
            this.f20539j = proposerPublicKey;
            this.f20540k = relayProtocol;
            this.f20541l = str;
            this.f20542n = map2;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ u copy$default(u uVar, String str, String str2, String str3, String str4, List list, String str5, Map map, Map map2, Map map3, String str6, String str7, String str8, Map map4, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = uVar.f20530a;
            }
            return uVar.copy(str, (i10 & 2) != 0 ? uVar.f20531b : str2, (i10 & 4) != 0 ? uVar.f20532c : str3, (i10 & 8) != 0 ? uVar.f20533d : str4, (i10 & 16) != 0 ? uVar.f20534e : list, (i10 & 32) != 0 ? uVar.f20535f : str5, (i10 & 64) != 0 ? uVar.f20536g : map, (i10 & 128) != 0 ? uVar.f20537h : map2, (i10 & 256) != 0 ? uVar.f20538i : map3, (i10 & 512) != 0 ? uVar.f20539j : str6, (i10 & 1024) != 0 ? uVar.f20540k : str7, (i10 & 2048) != 0 ? uVar.f20541l : str8, (i10 & 4096) != 0 ? uVar.f20542n : map4);
        }

        @NotNull
        public final String component1() {
            return this.f20530a;
        }

        @NotNull
        public final String component10() {
            return this.f20539j;
        }

        @NotNull
        public final String component11() {
            return this.f20540k;
        }

        public final String component12() {
            return this.f20541l;
        }

        public final Map<String, String> component13() {
            return this.f20542n;
        }

        @NotNull
        public final String component2() {
            return this.f20531b;
        }

        @NotNull
        public final String component3() {
            return this.f20532c;
        }

        @NotNull
        public final String component4() {
            return this.f20533d;
        }

        @NotNull
        public final List<URI> component5() {
            return this.f20534e;
        }

        @NotNull
        public final String component6() {
            return this.f20535f;
        }

        @NotNull
        public final Map<String, j.a> component7() {
            return this.f20536g;
        }

        @NotNull
        public final Map<String, j.a> component8() {
            return this.f20537h;
        }

        public final Map<String, String> component9() {
            return this.f20538i;
        }

        @NotNull
        public final u copy(@NotNull String pairingTopic, @NotNull String name, @NotNull String description, @NotNull String url, @NotNull List<URI> icons, @NotNull String redirect, @NotNull Map<String, j.a> requiredNamespaces, @NotNull Map<String, j.a> optionalNamespaces, Map<String, String> map, @NotNull String proposerPublicKey, @NotNull String relayProtocol, String str, Map<String, String> map2) {
            Intrinsics.checkNotNullParameter(pairingTopic, "pairingTopic");
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(description, "description");
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(icons, "icons");
            Intrinsics.checkNotNullParameter(redirect, "redirect");
            Intrinsics.checkNotNullParameter(requiredNamespaces, "requiredNamespaces");
            Intrinsics.checkNotNullParameter(optionalNamespaces, "optionalNamespaces");
            Intrinsics.checkNotNullParameter(proposerPublicKey, "proposerPublicKey");
            Intrinsics.checkNotNullParameter(relayProtocol, "relayProtocol");
            return new u(pairingTopic, name, description, url, icons, redirect, requiredNamespaces, optionalNamespaces, map, proposerPublicKey, relayProtocol, str, map2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof u)) {
                return false;
            }
            u uVar = (u) obj;
            return Intrinsics.areEqual(this.f20530a, uVar.f20530a) && Intrinsics.areEqual(this.f20531b, uVar.f20531b) && Intrinsics.areEqual(this.f20532c, uVar.f20532c) && Intrinsics.areEqual(this.f20533d, uVar.f20533d) && Intrinsics.areEqual(this.f20534e, uVar.f20534e) && Intrinsics.areEqual(this.f20535f, uVar.f20535f) && Intrinsics.areEqual(this.f20536g, uVar.f20536g) && Intrinsics.areEqual(this.f20537h, uVar.f20537h) && Intrinsics.areEqual(this.f20538i, uVar.f20538i) && Intrinsics.areEqual(this.f20539j, uVar.f20539j) && Intrinsics.areEqual(this.f20540k, uVar.f20540k) && Intrinsics.areEqual(this.f20541l, uVar.f20541l) && Intrinsics.areEqual(this.f20542n, uVar.f20542n);
        }

        @NotNull
        public final String getDescription() {
            return this.f20532c;
        }

        @NotNull
        public final List<URI> getIcons() {
            return this.f20534e;
        }

        @NotNull
        public final String getName() {
            return this.f20531b;
        }

        @NotNull
        public final Map<String, j.a> getOptionalNamespaces() {
            return this.f20537h;
        }

        @NotNull
        public final String getPairingTopic() {
            return this.f20530a;
        }

        public final Map<String, String> getProperties() {
            return this.f20538i;
        }

        @NotNull
        public final String getProposerPublicKey() {
            return this.f20539j;
        }

        @NotNull
        public final String getRedirect() {
            return this.f20535f;
        }

        public final String getRelayData() {
            return this.f20541l;
        }

        @NotNull
        public final String getRelayProtocol() {
            return this.f20540k;
        }

        @NotNull
        public final Map<String, j.a> getRequiredNamespaces() {
            return this.f20536g;
        }

        public final Map<String, String> getScopedProperties() {
            return this.f20542n;
        }

        @NotNull
        public final String getUrl() {
            return this.f20533d;
        }

        public int hashCode() {
            int iHashCode = ((((((((((((((this.f20530a.hashCode() * 31) + this.f20531b.hashCode()) * 31) + this.f20532c.hashCode()) * 31) + this.f20533d.hashCode()) * 31) + this.f20534e.hashCode()) * 31) + this.f20535f.hashCode()) * 31) + this.f20536g.hashCode()) * 31) + this.f20537h.hashCode()) * 31;
            Map map = this.f20538i;
            int iHashCode2 = (((((iHashCode + (map == null ? 0 : map.hashCode())) * 31) + this.f20539j.hashCode()) * 31) + this.f20540k.hashCode()) * 31;
            String str = this.f20541l;
            int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
            Map map2 = this.f20542n;
            return iHashCode3 + (map2 != null ? map2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "SessionProposal(pairingTopic=" + this.f20530a + ", name=" + this.f20531b + ", description=" + this.f20532c + ", url=" + this.f20533d + ", icons=" + this.f20534e + ", redirect=" + this.f20535f + ", requiredNamespaces=" + this.f20536g + ", optionalNamespaces=" + this.f20537h + ", properties=" + this.f20538i + ", proposerPublicKey=" + this.f20539j + ", relayProtocol=" + this.f20540k + ", relayData=" + this.f20541l + ", scopedProperties=" + this.f20542n + ")";
        }
    }

    public static final class v extends Sign$Model {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f20543a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f20544b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Core.Model.AppMetaData f20545c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final a f20546d;

        public static final class a extends Sign$Model {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final long f20547a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final String f20548b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final String f20549c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(long j10, @NotNull String method, @NotNull String params) {
                super(null);
                Intrinsics.checkNotNullParameter(method, "method");
                Intrinsics.checkNotNullParameter(params, "params");
                this.f20547a = j10;
                this.f20548b = method;
                this.f20549c = params;
            }

            public static /* synthetic */ a copy$default(a aVar, long j10, String str, String str2, int i10, Object obj) {
                if ((i10 & 1) != 0) {
                    j10 = aVar.f20547a;
                }
                if ((i10 & 2) != 0) {
                    str = aVar.f20548b;
                }
                if ((i10 & 4) != 0) {
                    str2 = aVar.f20549c;
                }
                return aVar.copy(j10, str, str2);
            }

            public final long component1() {
                return this.f20547a;
            }

            @NotNull
            public final String component2() {
                return this.f20548b;
            }

            @NotNull
            public final String component3() {
                return this.f20549c;
            }

            @NotNull
            public final a copy(long j10, @NotNull String method, @NotNull String params) {
                Intrinsics.checkNotNullParameter(method, "method");
                Intrinsics.checkNotNullParameter(params, "params");
                return new a(j10, method, params);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof a)) {
                    return false;
                }
                a aVar = (a) obj;
                return this.f20547a == aVar.f20547a && Intrinsics.areEqual(this.f20548b, aVar.f20548b) && Intrinsics.areEqual(this.f20549c, aVar.f20549c);
            }

            public final long getId() {
                return this.f20547a;
            }

            @NotNull
            public final String getMethod() {
                return this.f20548b;
            }

            @NotNull
            public final String getParams() {
                return this.f20549c;
            }

            public int hashCode() {
                return (((a2.k.a(this.f20547a) * 31) + this.f20548b.hashCode()) * 31) + this.f20549c.hashCode();
            }

            @NotNull
            public String toString() {
                return "JSONRPCRequest(id=" + this.f20547a + ", method=" + this.f20548b + ", params=" + this.f20549c + ")";
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public v(@NotNull String topic, String str, Core.Model.AppMetaData appMetaData, @NotNull a request) {
            super(null);
            Intrinsics.checkNotNullParameter(topic, "topic");
            Intrinsics.checkNotNullParameter(request, "request");
            this.f20543a = topic;
            this.f20544b = str;
            this.f20545c = appMetaData;
            this.f20546d = request;
        }

        public static /* synthetic */ v copy$default(v vVar, String str, String str2, Core.Model.AppMetaData appMetaData, a aVar, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = vVar.f20543a;
            }
            if ((i10 & 2) != 0) {
                str2 = vVar.f20544b;
            }
            if ((i10 & 4) != 0) {
                appMetaData = vVar.f20545c;
            }
            if ((i10 & 8) != 0) {
                aVar = vVar.f20546d;
            }
            return vVar.copy(str, str2, appMetaData, aVar);
        }

        @NotNull
        public final String component1() {
            return this.f20543a;
        }

        public final String component2() {
            return this.f20544b;
        }

        public final Core.Model.AppMetaData component3() {
            return this.f20545c;
        }

        @NotNull
        public final a component4() {
            return this.f20546d;
        }

        @NotNull
        public final v copy(@NotNull String topic, String str, Core.Model.AppMetaData appMetaData, @NotNull a request) {
            Intrinsics.checkNotNullParameter(topic, "topic");
            Intrinsics.checkNotNullParameter(request, "request");
            return new v(topic, str, appMetaData, request);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof v)) {
                return false;
            }
            v vVar = (v) obj;
            return Intrinsics.areEqual(this.f20543a, vVar.f20543a) && Intrinsics.areEqual(this.f20544b, vVar.f20544b) && Intrinsics.areEqual(this.f20545c, vVar.f20545c) && Intrinsics.areEqual(this.f20546d, vVar.f20546d);
        }

        public final String getChainId() {
            return this.f20544b;
        }

        public final Core.Model.AppMetaData getPeerMetaData() {
            return this.f20545c;
        }

        @NotNull
        public final a getRequest() {
            return this.f20546d;
        }

        @NotNull
        public final String getTopic() {
            return this.f20543a;
        }

        public int hashCode() {
            int iHashCode = this.f20543a.hashCode() * 31;
            String str = this.f20544b;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            Core.Model.AppMetaData appMetaData = this.f20545c;
            return ((iHashCode2 + (appMetaData != null ? appMetaData.hashCode() : 0)) * 31) + this.f20546d.hashCode();
        }

        @NotNull
        public String toString() {
            return "SessionRequest(topic=" + this.f20543a + ", chainId=" + this.f20544b + ", peerMetaData=" + this.f20545c + ", request=" + this.f20546d + ")";
        }
    }

    public static final class w extends Sign$Model {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f20550a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f20551b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f20552c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final h f20553d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public w(@NotNull String topic, String str, @NotNull String method, @NotNull h result) {
            super(null);
            Intrinsics.checkNotNullParameter(topic, "topic");
            Intrinsics.checkNotNullParameter(method, "method");
            Intrinsics.checkNotNullParameter(result, "result");
            this.f20550a = topic;
            this.f20551b = str;
            this.f20552c = method;
            this.f20553d = result;
        }

        public static /* synthetic */ w copy$default(w wVar, String str, String str2, String str3, h hVar, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = wVar.f20550a;
            }
            if ((i10 & 2) != 0) {
                str2 = wVar.f20551b;
            }
            if ((i10 & 4) != 0) {
                str3 = wVar.f20552c;
            }
            if ((i10 & 8) != 0) {
                hVar = wVar.f20553d;
            }
            return wVar.copy(str, str2, str3, hVar);
        }

        @NotNull
        public final String component1() {
            return this.f20550a;
        }

        public final String component2() {
            return this.f20551b;
        }

        @NotNull
        public final String component3() {
            return this.f20552c;
        }

        @NotNull
        public final h component4() {
            return this.f20553d;
        }

        @NotNull
        public final w copy(@NotNull String topic, String str, @NotNull String method, @NotNull h result) {
            Intrinsics.checkNotNullParameter(topic, "topic");
            Intrinsics.checkNotNullParameter(method, "method");
            Intrinsics.checkNotNullParameter(result, "result");
            return new w(topic, str, method, result);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof w)) {
                return false;
            }
            w wVar = (w) obj;
            return Intrinsics.areEqual(this.f20550a, wVar.f20550a) && Intrinsics.areEqual(this.f20551b, wVar.f20551b) && Intrinsics.areEqual(this.f20552c, wVar.f20552c) && Intrinsics.areEqual(this.f20553d, wVar.f20553d);
        }

        public final String getChainId() {
            return this.f20551b;
        }

        @NotNull
        public final String getMethod() {
            return this.f20552c;
        }

        @NotNull
        public final h getResult() {
            return this.f20553d;
        }

        @NotNull
        public final String getTopic() {
            return this.f20550a;
        }

        public int hashCode() {
            int iHashCode = this.f20550a.hashCode() * 31;
            String str = this.f20551b;
            return ((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.f20552c.hashCode()) * 31) + this.f20553d.hashCode();
        }

        @NotNull
        public String toString() {
            return "SessionRequestResponse(topic=" + this.f20550a + ", chainId=" + this.f20551b + ", method=" + this.f20552c + ", result=" + this.f20553d + ")";
        }
    }

    public static abstract class x extends Sign$Model {

        public static final class a extends x {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final String f20554a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(@NotNull String errorMessage) {
                super(null);
                Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
                this.f20554a = errorMessage;
            }

            public static /* synthetic */ a copy$default(a aVar, String str, int i10, Object obj) {
                if ((i10 & 1) != 0) {
                    str = aVar.f20554a;
                }
                return aVar.copy(str);
            }

            @NotNull
            public final String component1() {
                return this.f20554a;
            }

            @NotNull
            public final a copy(@NotNull String errorMessage) {
                Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
                return new a(errorMessage);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof a) && Intrinsics.areEqual(this.f20554a, ((a) obj).f20554a);
            }

            @NotNull
            public final String getErrorMessage() {
                return this.f20554a;
            }

            public int hashCode() {
                return this.f20554a.hashCode();
            }

            @NotNull
            public String toString() {
                return "Error(errorMessage=" + this.f20554a + ")";
            }
        }

        public static final class b extends x {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final String f20555a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final Map f20556b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(@NotNull String topic, @NotNull Map<String, j.b> namespaces) {
                super(null);
                Intrinsics.checkNotNullParameter(topic, "topic");
                Intrinsics.checkNotNullParameter(namespaces, "namespaces");
                this.f20555a = topic;
                this.f20556b = namespaces;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ b copy$default(b bVar, String str, Map map, int i10, Object obj) {
                if ((i10 & 1) != 0) {
                    str = bVar.f20555a;
                }
                if ((i10 & 2) != 0) {
                    map = bVar.f20556b;
                }
                return bVar.copy(str, map);
            }

            @NotNull
            public final String component1() {
                return this.f20555a;
            }

            @NotNull
            public final Map<String, j.b> component2() {
                return this.f20556b;
            }

            @NotNull
            public final b copy(@NotNull String topic, @NotNull Map<String, j.b> namespaces) {
                Intrinsics.checkNotNullParameter(topic, "topic");
                Intrinsics.checkNotNullParameter(namespaces, "namespaces");
                return new b(topic, namespaces);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof b)) {
                    return false;
                }
                b bVar = (b) obj;
                return Intrinsics.areEqual(this.f20555a, bVar.f20555a) && Intrinsics.areEqual(this.f20556b, bVar.f20556b);
            }

            @NotNull
            public final Map<String, j.b> getNamespaces() {
                return this.f20556b;
            }

            @NotNull
            public final String getTopic() {
                return this.f20555a;
            }

            public int hashCode() {
                return (this.f20555a.hashCode() * 31) + this.f20556b.hashCode();
            }

            @NotNull
            public String toString() {
                return "Result(topic=" + this.f20555a + ", namespaces=" + this.f20556b + ")";
            }
        }

        public /* synthetic */ x(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public x() {
            super(null);
        }
    }

    public static abstract class y extends Sign$Model {

        public static final class a extends y {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final String f20557a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(@NotNull String errorMessage) {
                super(null);
                Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
                this.f20557a = errorMessage;
            }

            public static /* synthetic */ a copy$default(a aVar, String str, int i10, Object obj) {
                if ((i10 & 1) != 0) {
                    str = aVar.f20557a;
                }
                return aVar.copy(str);
            }

            @NotNull
            public final String component1() {
                return this.f20557a;
            }

            @NotNull
            public final a copy(@NotNull String errorMessage) {
                Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
                return new a(errorMessage);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof a) && Intrinsics.areEqual(this.f20557a, ((a) obj).f20557a);
            }

            @NotNull
            public final String getErrorMessage() {
                return this.f20557a;
            }

            public int hashCode() {
                return this.f20557a.hashCode();
            }

            @NotNull
            public String toString() {
                return "Error(errorMessage=" + this.f20557a + ")";
            }
        }

        public static final class b extends y {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final q f20558a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(@NotNull q session) {
                super(null);
                Intrinsics.checkNotNullParameter(session, "session");
                this.f20558a = session;
            }

            public static /* synthetic */ b copy$default(b bVar, q qVar, int i10, Object obj) {
                if ((i10 & 1) != 0) {
                    qVar = bVar.f20558a;
                }
                return bVar.copy(qVar);
            }

            @NotNull
            public final q component1() {
                return this.f20558a;
            }

            @NotNull
            public final b copy(@NotNull q session) {
                Intrinsics.checkNotNullParameter(session, "session");
                return new b(session);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof b) && Intrinsics.areEqual(this.f20558a, ((b) obj).f20558a);
            }

            @NotNull
            public final q getSession() {
                return this.f20558a;
            }

            public int hashCode() {
                return this.f20558a.hashCode();
            }

            @NotNull
            public String toString() {
                return "Result(session=" + this.f20558a + ")";
            }
        }

        public /* synthetic */ y(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public y() {
            super(null);
        }
    }

    public static final class z extends Sign$Model {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f20559a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Map f20560b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public z(@NotNull String topic, @NotNull Map<String, j.b> namespaces) {
            super(null);
            Intrinsics.checkNotNullParameter(topic, "topic");
            Intrinsics.checkNotNullParameter(namespaces, "namespaces");
            this.f20559a = topic;
            this.f20560b = namespaces;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ z copy$default(z zVar, String str, Map map, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = zVar.f20559a;
            }
            if ((i10 & 2) != 0) {
                map = zVar.f20560b;
            }
            return zVar.copy(str, map);
        }

        @NotNull
        public final String component1() {
            return this.f20559a;
        }

        @NotNull
        public final Map<String, j.b> component2() {
            return this.f20560b;
        }

        @NotNull
        public final z copy(@NotNull String topic, @NotNull Map<String, j.b> namespaces) {
            Intrinsics.checkNotNullParameter(topic, "topic");
            Intrinsics.checkNotNullParameter(namespaces, "namespaces");
            return new z(topic, namespaces);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof z)) {
                return false;
            }
            z zVar = (z) obj;
            return Intrinsics.areEqual(this.f20559a, zVar.f20559a) && Intrinsics.areEqual(this.f20560b, zVar.f20560b);
        }

        @NotNull
        public final Map<String, j.b> getNamespaces() {
            return this.f20560b;
        }

        @NotNull
        public final String getTopic() {
            return this.f20559a;
        }

        public int hashCode() {
            return (this.f20559a.hashCode() * 31) + this.f20560b.hashCode();
        }

        @NotNull
        public String toString() {
            return "UpdatedSession(topic=" + this.f20559a + ", namespaces=" + this.f20560b + ")";
        }
    }

    public /* synthetic */ Sign$Model(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public Sign$Model() {
    }
}
