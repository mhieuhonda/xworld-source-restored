package com.reown.walletkit.client;

import androidx.annotation.Keep;
import com.reown.android.Core;
import com.reown.android.CoreInterface;
import com.reown.android.cacao.SignatureInterface;
import java.net.URI;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.DurationUnit;
import kotlin.time.e;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0007"}, d2 = {"Lcom/reown/walletkit/client/Wallet;", "", "<init>", "()V", "Listeners", "a", o5.a.TAG_MODEL, "walletkit_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class Wallet {

    @NotNull
    public static final Wallet INSTANCE = new Wallet();

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0001\u0002\u0082\u0001\u0001\u0003¨\u0006\u0004À\u0006\u0003"}, d2 = {"Lcom/reown/walletkit/client/Wallet$Listeners;", "", "SessionPing", "Lcom/reown/walletkit/client/Wallet$Listeners$SessionPing;", "walletkit_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface Listeners {

        @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\t\u0010\n¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lcom/reown/walletkit/client/Wallet$Listeners$SessionPing;", "Lcom/reown/walletkit/client/Wallet$Listeners;", "Lcom/reown/walletkit/client/Wallet$Model$k$b;", "pingSuccess", "", "onSuccess", "(Lcom/reown/walletkit/client/Wallet$Model$k$b;)V", "Lcom/reown/walletkit/client/Wallet$Model$k$a;", "pingError", "onError", "(Lcom/reown/walletkit/client/Wallet$Model$k$a;)V", "walletkit_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public interface SessionPing extends Listeners {
            void onError(@NotNull Model.k.a pingError);

            void onSuccess(@NotNull Model.k.b pingSuccess);
        }
    }

    @Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0016\u0004\u0005\u0006\u0007\b\t\n\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u001b\u001a\u001b\u001c\u001d\u001e\u001f !\"#$%&'()*+,-./01234¨\u00065"}, d2 = {"Lcom/reown/walletkit/client/Wallet$Model;", "", "<init>", "()V", "k", "b", "a", "d", "e", "p", "m", "t", "Validation", "q", "s", "r", "n", "h", "f", "i", "o", "c", "Cacao", "l", "j", "g", "Lcom/reown/walletkit/client/Wallet$Model$Cacao;", "Lcom/reown/walletkit/client/Wallet$Model$Cacao$a;", "Lcom/reown/walletkit/client/Wallet$Model$Cacao$b;", "Lcom/reown/walletkit/client/Wallet$Model$Cacao$Signature;", "Lcom/reown/walletkit/client/Wallet$Model$a;", "Lcom/reown/walletkit/client/Wallet$Model$a$a;", "Lcom/reown/walletkit/client/Wallet$Model$b;", "Lcom/reown/walletkit/client/Wallet$Model$c;", "Lcom/reown/walletkit/client/Wallet$Model$d;", "Lcom/reown/walletkit/client/Wallet$Model$e;", "Lcom/reown/walletkit/client/Wallet$Model$f;", "Lcom/reown/walletkit/client/Wallet$Model$g;", "Lcom/reown/walletkit/client/Wallet$Model$h;", "Lcom/reown/walletkit/client/Wallet$Model$i;", "Lcom/reown/walletkit/client/Wallet$Model$j;", "Lcom/reown/walletkit/client/Wallet$Model$k;", "Lcom/reown/walletkit/client/Wallet$Model$l;", "Lcom/reown/walletkit/client/Wallet$Model$m;", "Lcom/reown/walletkit/client/Wallet$Model$m$a;", "Lcom/reown/walletkit/client/Wallet$Model$n;", "Lcom/reown/walletkit/client/Wallet$Model$o;", "Lcom/reown/walletkit/client/Wallet$Model$p;", "Lcom/reown/walletkit/client/Wallet$Model$q;", "Lcom/reown/walletkit/client/Wallet$Model$q$a;", "Lcom/reown/walletkit/client/Wallet$Model$r;", "Lcom/reown/walletkit/client/Wallet$Model$s;", "Lcom/reown/walletkit/client/Wallet$Model$t;", "walletkit_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class Model {

        public static final class Cacao extends Model {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final a f21671a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final b f21672b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final Signature f21673c;

            @Keep
            @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002B#\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0004HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0004HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0004HÆ\u0003J)\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0004HÖ\u0001R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0014\u0010\u0005\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\n¨\u0006\u0018"}, d2 = {"Lcom/reown/walletkit/client/Wallet$Model$Cacao$Signature;", "Lcom/reown/walletkit/client/Wallet$Model;", "Lcom/reown/android/cacao/SignatureInterface;", "t", "", "s", "m", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getT", "()Ljava/lang/String;", "getS", "getM", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "walletkit_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
            public static final /* data */ class Signature extends Model implements SignatureInterface {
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

            public static final class a extends Model {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final String f21677a;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(@NotNull String t10) {
                    super(null);
                    Intrinsics.checkNotNullParameter(t10, "t");
                    this.f21677a = t10;
                }

                public static /* synthetic */ a copy$default(a aVar, String str, int i10, Object obj) {
                    if ((i10 & 1) != 0) {
                        str = aVar.f21677a;
                    }
                    return aVar.copy(str);
                }

                @NotNull
                public final String component1() {
                    return this.f21677a;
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
                    return (obj instanceof a) && Intrinsics.areEqual(this.f21677a, ((a) obj).f21677a);
                }

                @NotNull
                public final String getT() {
                    return this.f21677a;
                }

                public int hashCode() {
                    return this.f21677a.hashCode();
                }

                @NotNull
                public String toString() {
                    return "Header(t=" + this.f21677a + ")";
                }
            }

            public static final class b extends Model {

                @Deprecated
                @NotNull
                public static final String ISS_DELIMITER = ":";

                @Deprecated
                public static final int ISS_POSITION_OF_ADDRESS = 4;

                /* JADX INFO: renamed from: l, reason: collision with root package name */
                public static final a f21678l = new a(null);

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final String f21679a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final String f21680b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final String f21681c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final String f21682d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final String f21683e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                public final String f21684f;

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                public final String f21685g;

                /* JADX INFO: renamed from: h, reason: collision with root package name */
                public final String f21686h;

                /* JADX INFO: renamed from: i, reason: collision with root package name */
                public final String f21687i;

                /* JADX INFO: renamed from: j, reason: collision with root package name */
                public final String f21688j;

                /* JADX INFO: renamed from: k, reason: collision with root package name */
                public final List f21689k;

                public static final class a {
                    public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                        this();
                    }

                    public a() {
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public b(@NotNull String iss, @NotNull String domain, @NotNull String aud, @NotNull String version, @NotNull String nonce, @NotNull String iat, String str, String str2, String str3, String str4, List<String> list) {
                    super(null);
                    Intrinsics.checkNotNullParameter(iss, "iss");
                    Intrinsics.checkNotNullParameter(domain, "domain");
                    Intrinsics.checkNotNullParameter(aud, "aud");
                    Intrinsics.checkNotNullParameter(version, "version");
                    Intrinsics.checkNotNullParameter(nonce, "nonce");
                    Intrinsics.checkNotNullParameter(iat, "iat");
                    this.f21679a = iss;
                    this.f21680b = domain;
                    this.f21681c = aud;
                    this.f21682d = version;
                    this.f21683e = nonce;
                    this.f21684f = iat;
                    this.f21685g = str;
                    this.f21686h = str2;
                    this.f21687i = str3;
                    this.f21688j = str4;
                    this.f21689k = list;
                }

                /* JADX WARN: Multi-variable type inference failed */
                public static /* synthetic */ b copy$default(b bVar, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, List list, int i10, Object obj) {
                    if ((i10 & 1) != 0) {
                        str = bVar.f21679a;
                    }
                    if ((i10 & 2) != 0) {
                        str2 = bVar.f21680b;
                    }
                    if ((i10 & 4) != 0) {
                        str3 = bVar.f21681c;
                    }
                    if ((i10 & 8) != 0) {
                        str4 = bVar.f21682d;
                    }
                    if ((i10 & 16) != 0) {
                        str5 = bVar.f21683e;
                    }
                    if ((i10 & 32) != 0) {
                        str6 = bVar.f21684f;
                    }
                    if ((i10 & 64) != 0) {
                        str7 = bVar.f21685g;
                    }
                    if ((i10 & 128) != 0) {
                        str8 = bVar.f21686h;
                    }
                    if ((i10 & 256) != 0) {
                        str9 = bVar.f21687i;
                    }
                    if ((i10 & 512) != 0) {
                        str10 = bVar.f21688j;
                    }
                    if ((i10 & 1024) != 0) {
                        list = bVar.f21689k;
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
                    return this.f21679a;
                }

                public final String component10() {
                    return this.f21688j;
                }

                public final List<String> component11() {
                    return this.f21689k;
                }

                @NotNull
                public final String component2() {
                    return this.f21680b;
                }

                @NotNull
                public final String component3() {
                    return this.f21681c;
                }

                @NotNull
                public final String component4() {
                    return this.f21682d;
                }

                @NotNull
                public final String component5() {
                    return this.f21683e;
                }

                @NotNull
                public final String component6() {
                    return this.f21684f;
                }

                public final String component7() {
                    return this.f21685g;
                }

                public final String component8() {
                    return this.f21686h;
                }

                public final String component9() {
                    return this.f21687i;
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
                    return Intrinsics.areEqual(this.f21679a, bVar.f21679a) && Intrinsics.areEqual(this.f21680b, bVar.f21680b) && Intrinsics.areEqual(this.f21681c, bVar.f21681c) && Intrinsics.areEqual(this.f21682d, bVar.f21682d) && Intrinsics.areEqual(this.f21683e, bVar.f21683e) && Intrinsics.areEqual(this.f21684f, bVar.f21684f) && Intrinsics.areEqual(this.f21685g, bVar.f21685g) && Intrinsics.areEqual(this.f21686h, bVar.f21686h) && Intrinsics.areEqual(this.f21687i, bVar.f21687i) && Intrinsics.areEqual(this.f21688j, bVar.f21688j) && Intrinsics.areEqual(this.f21689k, bVar.f21689k);
                }

                @NotNull
                public final String getAddress() {
                    return (String) kotlin.text.e0.split$default((CharSequence) this.f21679a, new String[]{":"}, false, 0, 6, (Object) null).get(4);
                }

                @NotNull
                public final String getAud() {
                    return this.f21681c;
                }

                @NotNull
                public final String getDomain() {
                    return this.f21680b;
                }

                public final String getExp() {
                    return this.f21686h;
                }

                @NotNull
                public final String getIat() {
                    return this.f21684f;
                }

                @NotNull
                public final String getIss() {
                    return this.f21679a;
                }

                public final String getNbf() {
                    return this.f21685g;
                }

                @NotNull
                public final String getNonce() {
                    return this.f21683e;
                }

                public final String getRequestId() {
                    return this.f21688j;
                }

                public final List<String> getResources() {
                    return this.f21689k;
                }

                public final String getStatement() {
                    return this.f21687i;
                }

                @NotNull
                public final String getVersion() {
                    return this.f21682d;
                }

                public int hashCode() {
                    int iHashCode = ((((((((((this.f21679a.hashCode() * 31) + this.f21680b.hashCode()) * 31) + this.f21681c.hashCode()) * 31) + this.f21682d.hashCode()) * 31) + this.f21683e.hashCode()) * 31) + this.f21684f.hashCode()) * 31;
                    String str = this.f21685g;
                    int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
                    String str2 = this.f21686h;
                    int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
                    String str3 = this.f21687i;
                    int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
                    String str4 = this.f21688j;
                    int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
                    List list = this.f21689k;
                    return iHashCode5 + (list != null ? list.hashCode() : 0);
                }

                @NotNull
                public String toString() {
                    return "Payload(iss=" + this.f21679a + ", domain=" + this.f21680b + ", aud=" + this.f21681c + ", version=" + this.f21682d + ", nonce=" + this.f21683e + ", iat=" + this.f21684f + ", nbf=" + this.f21685g + ", exp=" + this.f21686h + ", statement=" + this.f21687i + ", requestId=" + this.f21688j + ", resources=" + this.f21689k + ")";
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Cacao(@NotNull a header, @NotNull b payload, @NotNull Signature signature) {
                super(null);
                Intrinsics.checkNotNullParameter(header, "header");
                Intrinsics.checkNotNullParameter(payload, "payload");
                Intrinsics.checkNotNullParameter(signature, "signature");
                this.f21671a = header;
                this.f21672b = payload;
                this.f21673c = signature;
            }

            public static /* synthetic */ Cacao copy$default(Cacao cacao, a aVar, b bVar, Signature signature, int i10, Object obj) {
                if ((i10 & 1) != 0) {
                    aVar = cacao.f21671a;
                }
                if ((i10 & 2) != 0) {
                    bVar = cacao.f21672b;
                }
                if ((i10 & 4) != 0) {
                    signature = cacao.f21673c;
                }
                return cacao.copy(aVar, bVar, signature);
            }

            @NotNull
            public final a component1() {
                return this.f21671a;
            }

            @NotNull
            public final b component2() {
                return this.f21672b;
            }

            @NotNull
            public final Signature component3() {
                return this.f21673c;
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
                return Intrinsics.areEqual(this.f21671a, cacao.f21671a) && Intrinsics.areEqual(this.f21672b, cacao.f21672b) && Intrinsics.areEqual(this.f21673c, cacao.f21673c);
            }

            @NotNull
            public final a getHeader() {
                return this.f21671a;
            }

            @NotNull
            public final b getPayload() {
                return this.f21672b;
            }

            @NotNull
            public final Signature getSignature() {
                return this.f21673c;
            }

            public int hashCode() {
                return (((this.f21671a.hashCode() * 31) + this.f21672b.hashCode()) * 31) + this.f21673c.hashCode();
            }

            @NotNull
            public String toString() {
                return "Cacao(header=" + this.f21671a + ", payload=" + this.f21672b + ", signature=" + this.f21673c + ")";
            }
        }

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/reown/walletkit/client/Wallet$Model$Validation;", "", "<init>", "(Ljava/lang/String;I)V", "VALID", "INVALID", "UNKNOWN", "walletkit_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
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

        public static final class a extends Model {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final boolean f21690a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final AbstractC0327a f21691b;

            /* JADX INFO: renamed from: com.reown.walletkit.client.Wallet$Model$a$a, reason: collision with other inner class name */
            public static abstract class AbstractC0327a extends Model {

                /* JADX INFO: renamed from: com.reown.walletkit.client.Wallet$Model$a$a$a, reason: collision with other inner class name */
                public static final class C0328a extends AbstractC0327a {

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    public final String f21692a;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C0328a(@NotNull String message) {
                        super(null);
                        Intrinsics.checkNotNullParameter(message, "message");
                        this.f21692a = message;
                    }

                    public static /* synthetic */ C0328a copy$default(C0328a c0328a, String str, int i10, Object obj) {
                        if ((i10 & 1) != 0) {
                            str = c0328a.f21692a;
                        }
                        return c0328a.copy(str);
                    }

                    @NotNull
                    public final String component1() {
                        return this.f21692a;
                    }

                    @NotNull
                    public final C0328a copy(@NotNull String message) {
                        Intrinsics.checkNotNullParameter(message, "message");
                        return new C0328a(message);
                    }

                    public boolean equals(Object obj) {
                        if (this == obj) {
                            return true;
                        }
                        return (obj instanceof C0328a) && Intrinsics.areEqual(this.f21692a, ((C0328a) obj).f21692a);
                    }

                    @NotNull
                    public final String getMessage() {
                        return this.f21692a;
                    }

                    public int hashCode() {
                        return this.f21692a.hashCode();
                    }

                    @NotNull
                    public String toString() {
                        return "ConnectionClosed(message=" + this.f21692a + ")";
                    }
                }

                /* JADX INFO: renamed from: com.reown.walletkit.client.Wallet$Model$a$a$b */
                public static final class b extends AbstractC0327a {

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    public final Throwable f21693a;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public b(@NotNull Throwable throwable) {
                        super(null);
                        Intrinsics.checkNotNullParameter(throwable, "throwable");
                        this.f21693a = throwable;
                    }

                    public static /* synthetic */ b copy$default(b bVar, Throwable th2, int i10, Object obj) {
                        if ((i10 & 1) != 0) {
                            th2 = bVar.f21693a;
                        }
                        return bVar.copy(th2);
                    }

                    @NotNull
                    public final Throwable component1() {
                        return this.f21693a;
                    }

                    @NotNull
                    public final b copy(@NotNull Throwable throwable) {
                        Intrinsics.checkNotNullParameter(throwable, "throwable");
                        return new b(throwable);
                    }

                    public boolean equals(Object obj) {
                        if (this == obj) {
                            return true;
                        }
                        return (obj instanceof b) && Intrinsics.areEqual(this.f21693a, ((b) obj).f21693a);
                    }

                    @NotNull
                    public final Throwable getThrowable() {
                        return this.f21693a;
                    }

                    public int hashCode() {
                        return this.f21693a.hashCode();
                    }

                    @NotNull
                    public String toString() {
                        return "ConnectionFailed(throwable=" + this.f21693a + ")";
                    }
                }

                public /* synthetic */ AbstractC0327a(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                public AbstractC0327a() {
                    super(null);
                }
            }

            public a(boolean z10, AbstractC0327a abstractC0327a) {
                super(null);
                this.f21690a = z10;
                this.f21691b = abstractC0327a;
            }

            public static /* synthetic */ a copy$default(a aVar, boolean z10, AbstractC0327a abstractC0327a, int i10, Object obj) {
                if ((i10 & 1) != 0) {
                    z10 = aVar.f21690a;
                }
                if ((i10 & 2) != 0) {
                    abstractC0327a = aVar.f21691b;
                }
                return aVar.copy(z10, abstractC0327a);
            }

            public final boolean component1() {
                return this.f21690a;
            }

            public final AbstractC0327a component2() {
                return this.f21691b;
            }

            @NotNull
            public final a copy(boolean z10, AbstractC0327a abstractC0327a) {
                return new a(z10, abstractC0327a);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof a)) {
                    return false;
                }
                a aVar = (a) obj;
                return this.f21690a == aVar.f21690a && Intrinsics.areEqual(this.f21691b, aVar.f21691b);
            }

            public final AbstractC0327a getReason() {
                return this.f21691b;
            }

            public int hashCode() {
                int iA = androidx.compose.animation.f.a(this.f21690a) * 31;
                AbstractC0327a abstractC0327a = this.f21691b;
                return iA + (abstractC0327a == null ? 0 : abstractC0327a.hashCode());
            }

            public final boolean isAvailable() {
                return this.f21690a;
            }

            @NotNull
            public String toString() {
                return "ConnectionState(isAvailable=" + this.f21690a + ", reason=" + this.f21691b + ")";
            }

            public /* synthetic */ a(boolean z10, AbstractC0327a abstractC0327a, int i10, DefaultConstructorMarker defaultConstructorMarker) {
                this(z10, (i10 & 2) != 0 ? null : abstractC0327a);
            }
        }

        public static final class b extends Model {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final Throwable f21694a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(@NotNull Throwable throwable) {
                super(null);
                Intrinsics.checkNotNullParameter(throwable, "throwable");
                this.f21694a = throwable;
            }

            public static /* synthetic */ b copy$default(b bVar, Throwable th2, int i10, Object obj) {
                if ((i10 & 1) != 0) {
                    th2 = bVar.f21694a;
                }
                return bVar.copy(th2);
            }

            @NotNull
            public final Throwable component1() {
                return this.f21694a;
            }

            @NotNull
            public final b copy(@NotNull Throwable throwable) {
                Intrinsics.checkNotNullParameter(throwable, "throwable");
                return new b(throwable);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof b) && Intrinsics.areEqual(this.f21694a, ((b) obj).f21694a);
            }

            @NotNull
            public final Throwable getThrowable() {
                return this.f21694a;
            }

            public int hashCode() {
                return this.f21694a.hashCode();
            }

            @NotNull
            public String toString() {
                return "Error(throwable=" + this.f21694a + ")";
            }
        }

        public static final class c extends Model {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final String f21695a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final String f21696b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final String f21697c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final String f21698d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(@NotNull String topic, @NotNull String name, @NotNull String data, @NotNull String chainId) {
                super(null);
                Intrinsics.checkNotNullParameter(topic, "topic");
                Intrinsics.checkNotNullParameter(name, "name");
                Intrinsics.checkNotNullParameter(data, "data");
                Intrinsics.checkNotNullParameter(chainId, "chainId");
                this.f21695a = topic;
                this.f21696b = name;
                this.f21697c = data;
                this.f21698d = chainId;
            }

            public static /* synthetic */ c copy$default(c cVar, String str, String str2, String str3, String str4, int i10, Object obj) {
                if ((i10 & 1) != 0) {
                    str = cVar.f21695a;
                }
                if ((i10 & 2) != 0) {
                    str2 = cVar.f21696b;
                }
                if ((i10 & 4) != 0) {
                    str3 = cVar.f21697c;
                }
                if ((i10 & 8) != 0) {
                    str4 = cVar.f21698d;
                }
                return cVar.copy(str, str2, str3, str4);
            }

            @NotNull
            public final String component1() {
                return this.f21695a;
            }

            @NotNull
            public final String component2() {
                return this.f21696b;
            }

            @NotNull
            public final String component3() {
                return this.f21697c;
            }

            @NotNull
            public final String component4() {
                return this.f21698d;
            }

            @NotNull
            public final c copy(@NotNull String topic, @NotNull String name, @NotNull String data, @NotNull String chainId) {
                Intrinsics.checkNotNullParameter(topic, "topic");
                Intrinsics.checkNotNullParameter(name, "name");
                Intrinsics.checkNotNullParameter(data, "data");
                Intrinsics.checkNotNullParameter(chainId, "chainId");
                return new c(topic, name, data, chainId);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof c)) {
                    return false;
                }
                c cVar = (c) obj;
                return Intrinsics.areEqual(this.f21695a, cVar.f21695a) && Intrinsics.areEqual(this.f21696b, cVar.f21696b) && Intrinsics.areEqual(this.f21697c, cVar.f21697c) && Intrinsics.areEqual(this.f21698d, cVar.f21698d);
            }

            @NotNull
            public final String getChainId() {
                return this.f21698d;
            }

            @NotNull
            public final String getData() {
                return this.f21697c;
            }

            @NotNull
            public final String getName() {
                return this.f21696b;
            }

            @NotNull
            public final String getTopic() {
                return this.f21695a;
            }

            public int hashCode() {
                return (((((this.f21695a.hashCode() * 31) + this.f21696b.hashCode()) * 31) + this.f21697c.hashCode()) * 31) + this.f21698d.hashCode();
            }

            @NotNull
            public String toString() {
                return "Event(topic=" + this.f21695a + ", name=" + this.f21696b + ", data=" + this.f21697c + ", chainId=" + this.f21698d + ")";
            }
        }

        public static final class d extends Model {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final String f21699a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final String f21700b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d(@NotNull String pairingTopic, @NotNull String proposerPublicKey) {
                super(null);
                Intrinsics.checkNotNullParameter(pairingTopic, "pairingTopic");
                Intrinsics.checkNotNullParameter(proposerPublicKey, "proposerPublicKey");
                this.f21699a = pairingTopic;
                this.f21700b = proposerPublicKey;
            }

            public static /* synthetic */ d copy$default(d dVar, String str, String str2, int i10, Object obj) {
                if ((i10 & 1) != 0) {
                    str = dVar.f21699a;
                }
                if ((i10 & 2) != 0) {
                    str2 = dVar.f21700b;
                }
                return dVar.copy(str, str2);
            }

            @NotNull
            public final String component1() {
                return this.f21699a;
            }

            @NotNull
            public final String component2() {
                return this.f21700b;
            }

            @NotNull
            public final d copy(@NotNull String pairingTopic, @NotNull String proposerPublicKey) {
                Intrinsics.checkNotNullParameter(pairingTopic, "pairingTopic");
                Intrinsics.checkNotNullParameter(proposerPublicKey, "proposerPublicKey");
                return new d(pairingTopic, proposerPublicKey);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof d)) {
                    return false;
                }
                d dVar = (d) obj;
                return Intrinsics.areEqual(this.f21699a, dVar.f21699a) && Intrinsics.areEqual(this.f21700b, dVar.f21700b);
            }

            @NotNull
            public final String getPairingTopic() {
                return this.f21699a;
            }

            @NotNull
            public final String getProposerPublicKey() {
                return this.f21700b;
            }

            public int hashCode() {
                return (this.f21699a.hashCode() * 31) + this.f21700b.hashCode();
            }

            @NotNull
            public String toString() {
                return "ExpiredProposal(pairingTopic=" + this.f21699a + ", proposerPublicKey=" + this.f21700b + ")";
            }
        }

        public static final class e extends Model {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final String f21701a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final long f21702b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public e(@NotNull String topic, long j10) {
                super(null);
                Intrinsics.checkNotNullParameter(topic, "topic");
                this.f21701a = topic;
                this.f21702b = j10;
            }

            public static /* synthetic */ e copy$default(e eVar, String str, long j10, int i10, Object obj) {
                if ((i10 & 1) != 0) {
                    str = eVar.f21701a;
                }
                if ((i10 & 2) != 0) {
                    j10 = eVar.f21702b;
                }
                return eVar.copy(str, j10);
            }

            @NotNull
            public final String component1() {
                return this.f21701a;
            }

            public final long component2() {
                return this.f21702b;
            }

            @NotNull
            public final e copy(@NotNull String topic, long j10) {
                Intrinsics.checkNotNullParameter(topic, "topic");
                return new e(topic, j10);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof e)) {
                    return false;
                }
                e eVar = (e) obj;
                return Intrinsics.areEqual(this.f21701a, eVar.f21701a) && this.f21702b == eVar.f21702b;
            }

            public final long getId() {
                return this.f21702b;
            }

            @NotNull
            public final String getTopic() {
                return this.f21701a;
            }

            public int hashCode() {
                return (this.f21701a.hashCode() * 31) + a2.k.a(this.f21702b);
            }

            @NotNull
            public String toString() {
                return "ExpiredRequest(topic=" + this.f21701a + ", id=" + this.f21702b + ")";
            }
        }

        public static abstract class f extends Model {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final String f21703a;

            public static final class a extends f {

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final long f21704b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final int f21705c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final String f21706d;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(long j10, int i10, @NotNull String message) {
                    super(null);
                    Intrinsics.checkNotNullParameter(message, "message");
                    this.f21704b = j10;
                    this.f21705c = i10;
                    this.f21706d = message;
                }

                public static /* synthetic */ a copy$default(a aVar, long j10, int i10, String str, int i11, Object obj) {
                    if ((i11 & 1) != 0) {
                        j10 = aVar.f21704b;
                    }
                    if ((i11 & 2) != 0) {
                        i10 = aVar.f21705c;
                    }
                    if ((i11 & 4) != 0) {
                        str = aVar.f21706d;
                    }
                    return aVar.copy(j10, i10, str);
                }

                public final long component1() {
                    return this.f21704b;
                }

                public final int component2() {
                    return this.f21705c;
                }

                @NotNull
                public final String component3() {
                    return this.f21706d;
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
                    return this.f21704b == aVar.f21704b && this.f21705c == aVar.f21705c && Intrinsics.areEqual(this.f21706d, aVar.f21706d);
                }

                public final int getCode() {
                    return this.f21705c;
                }

                @Override // com.reown.walletkit.client.Wallet.Model.f
                public long getId() {
                    return this.f21704b;
                }

                @NotNull
                public final String getMessage() {
                    return this.f21706d;
                }

                public int hashCode() {
                    return (((a2.k.a(this.f21704b) * 31) + this.f21705c) * 31) + this.f21706d.hashCode();
                }

                @NotNull
                public String toString() {
                    return "JsonRpcError(id=" + this.f21704b + ", code=" + this.f21705c + ", message=" + this.f21706d + ")";
                }
            }

            public static final class b extends f {

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final long f21707b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final String f21708c;

                public b(long j10, String str) {
                    super(null);
                    this.f21707b = j10;
                    this.f21708c = str;
                }

                public static /* synthetic */ b copy$default(b bVar, long j10, String str, int i10, Object obj) {
                    if ((i10 & 1) != 0) {
                        j10 = bVar.f21707b;
                    }
                    if ((i10 & 2) != 0) {
                        str = bVar.f21708c;
                    }
                    return bVar.copy(j10, str);
                }

                public final long component1() {
                    return this.f21707b;
                }

                public final String component2() {
                    return this.f21708c;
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
                    return this.f21707b == bVar.f21707b && Intrinsics.areEqual(this.f21708c, bVar.f21708c);
                }

                @Override // com.reown.walletkit.client.Wallet.Model.f
                public long getId() {
                    return this.f21707b;
                }

                public final String getResult() {
                    return this.f21708c;
                }

                public int hashCode() {
                    int iA = a2.k.a(this.f21707b) * 31;
                    String str = this.f21708c;
                    return iA + (str == null ? 0 : str.hashCode());
                }

                @NotNull
                public String toString() {
                    return "JsonRpcResult(id=" + this.f21707b + ", result=" + this.f21708c + ")";
                }
            }

            public /* synthetic */ f(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public abstract long getId();

            @NotNull
            public final String getJsonrpc() {
                return this.f21703a;
            }

            public f() {
                super(null);
                this.f21703a = "2.0";
            }
        }

        public static abstract class g extends Model {

            public static final class a extends g {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final long f21709a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final String f21710b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final String f21711c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final String f21712d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final String f21713e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                public final List f21714f;

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                public final String f21715g;

                /* JADX INFO: renamed from: h, reason: collision with root package name */
                public final Map f21716h;

                /* JADX INFO: renamed from: i, reason: collision with root package name */
                public final Map f21717i;

                /* JADX INFO: renamed from: j, reason: collision with root package name */
                public final Map f21718j;

                /* JADX INFO: renamed from: k, reason: collision with root package name */
                public final String f21719k;

                /* JADX INFO: renamed from: l, reason: collision with root package name */
                public final String f21720l;

                /* JADX INFO: renamed from: n, reason: collision with root package name */
                public final String f21721n;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(long j10, @NotNull String pairingTopic, @NotNull String name, @NotNull String description, @NotNull String url, @NotNull List<String> icons, @NotNull String redirect, @NotNull Map<String, h.a> requiredNamespaces, @NotNull Map<String, h.a> optionalNamespaces, Map<String, String> map, @NotNull String proposerPublicKey, @NotNull String relayProtocol, String str) {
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
                    this.f21709a = j10;
                    this.f21710b = pairingTopic;
                    this.f21711c = name;
                    this.f21712d = description;
                    this.f21713e = url;
                    this.f21714f = icons;
                    this.f21715g = redirect;
                    this.f21716h = requiredNamespaces;
                    this.f21717i = optionalNamespaces;
                    this.f21718j = map;
                    this.f21719k = proposerPublicKey;
                    this.f21720l = relayProtocol;
                    this.f21721n = str;
                }

                public final long component1() {
                    return this.f21709a;
                }

                public final Map<String, String> component10() {
                    return this.f21718j;
                }

                @NotNull
                public final String component11() {
                    return this.f21719k;
                }

                @NotNull
                public final String component12() {
                    return this.f21720l;
                }

                public final String component13() {
                    return this.f21721n;
                }

                @NotNull
                public final String component2() {
                    return this.f21710b;
                }

                @NotNull
                public final String component3() {
                    return this.f21711c;
                }

                @NotNull
                public final String component4() {
                    return this.f21712d;
                }

                @NotNull
                public final String component5() {
                    return this.f21713e;
                }

                @NotNull
                public final List<String> component6() {
                    return this.f21714f;
                }

                @NotNull
                public final String component7() {
                    return this.f21715g;
                }

                @NotNull
                public final Map<String, h.a> component8() {
                    return this.f21716h;
                }

                @NotNull
                public final Map<String, h.a> component9() {
                    return this.f21717i;
                }

                @NotNull
                public final a copy(long j10, @NotNull String pairingTopic, @NotNull String name, @NotNull String description, @NotNull String url, @NotNull List<String> icons, @NotNull String redirect, @NotNull Map<String, h.a> requiredNamespaces, @NotNull Map<String, h.a> optionalNamespaces, Map<String, String> map, @NotNull String proposerPublicKey, @NotNull String relayProtocol, String str) {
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
                    return new a(j10, pairingTopic, name, description, url, icons, redirect, requiredNamespaces, optionalNamespaces, map, proposerPublicKey, relayProtocol, str);
                }

                public boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    if (!(obj instanceof a)) {
                        return false;
                    }
                    a aVar = (a) obj;
                    return this.f21709a == aVar.f21709a && Intrinsics.areEqual(this.f21710b, aVar.f21710b) && Intrinsics.areEqual(this.f21711c, aVar.f21711c) && Intrinsics.areEqual(this.f21712d, aVar.f21712d) && Intrinsics.areEqual(this.f21713e, aVar.f21713e) && Intrinsics.areEqual(this.f21714f, aVar.f21714f) && Intrinsics.areEqual(this.f21715g, aVar.f21715g) && Intrinsics.areEqual(this.f21716h, aVar.f21716h) && Intrinsics.areEqual(this.f21717i, aVar.f21717i) && Intrinsics.areEqual(this.f21718j, aVar.f21718j) && Intrinsics.areEqual(this.f21719k, aVar.f21719k) && Intrinsics.areEqual(this.f21720l, aVar.f21720l) && Intrinsics.areEqual(this.f21721n, aVar.f21721n);
                }

                @NotNull
                public final String getDescription() {
                    return this.f21712d;
                }

                @NotNull
                public final List<String> getIcons() {
                    return this.f21714f;
                }

                public final long getId() {
                    return this.f21709a;
                }

                @NotNull
                public final String getName() {
                    return this.f21711c;
                }

                @NotNull
                public final Map<String, h.a> getOptionalNamespaces() {
                    return this.f21717i;
                }

                @NotNull
                public final String getPairingTopic() {
                    return this.f21710b;
                }

                public final Map<String, String> getProperties() {
                    return this.f21718j;
                }

                @NotNull
                public final String getProposerPublicKey() {
                    return this.f21719k;
                }

                @NotNull
                public final String getRedirect() {
                    return this.f21715g;
                }

                public final String getRelayData() {
                    return this.f21721n;
                }

                @NotNull
                public final String getRelayProtocol() {
                    return this.f21720l;
                }

                @NotNull
                public final Map<String, h.a> getRequiredNamespaces() {
                    return this.f21716h;
                }

                @NotNull
                public final String getUrl() {
                    return this.f21713e;
                }

                public int hashCode() {
                    int iA = ((((((((((((((((a2.k.a(this.f21709a) * 31) + this.f21710b.hashCode()) * 31) + this.f21711c.hashCode()) * 31) + this.f21712d.hashCode()) * 31) + this.f21713e.hashCode()) * 31) + this.f21714f.hashCode()) * 31) + this.f21715g.hashCode()) * 31) + this.f21716h.hashCode()) * 31) + this.f21717i.hashCode()) * 31;
                    Map map = this.f21718j;
                    int iHashCode = (((((iA + (map == null ? 0 : map.hashCode())) * 31) + this.f21719k.hashCode()) * 31) + this.f21720l.hashCode()) * 31;
                    String str = this.f21721n;
                    return iHashCode + (str != null ? str.hashCode() : 0);
                }

                @NotNull
                public String toString() {
                    return "SessionProposal(id=" + this.f21709a + ", pairingTopic=" + this.f21710b + ", name=" + this.f21711c + ", description=" + this.f21712d + ", url=" + this.f21713e + ", icons=" + this.f21714f + ", redirect=" + this.f21715g + ", requiredNamespaces=" + this.f21716h + ", optionalNamespaces=" + this.f21717i + ", properties=" + this.f21718j + ", proposerPublicKey=" + this.f21719k + ", relayProtocol=" + this.f21720l + ", relayData=" + this.f21721n + ")";
                }
            }

            public static final class b extends g {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final String f21722a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final String f21723b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final Core.Model.AppMetaData f21724c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final a f21725d;

                public static final class a extends g {

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    public final long f21726a;

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    public final String f21727b;

                    /* JADX INFO: renamed from: c, reason: collision with root package name */
                    public final String f21728c;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public a(long j10, @NotNull String method, @NotNull String params) {
                        super(null);
                        Intrinsics.checkNotNullParameter(method, "method");
                        Intrinsics.checkNotNullParameter(params, "params");
                        this.f21726a = j10;
                        this.f21727b = method;
                        this.f21728c = params;
                    }

                    public static /* synthetic */ a copy$default(a aVar, long j10, String str, String str2, int i10, Object obj) {
                        if ((i10 & 1) != 0) {
                            j10 = aVar.f21726a;
                        }
                        if ((i10 & 2) != 0) {
                            str = aVar.f21727b;
                        }
                        if ((i10 & 4) != 0) {
                            str2 = aVar.f21728c;
                        }
                        return aVar.copy(j10, str, str2);
                    }

                    public final long component1() {
                        return this.f21726a;
                    }

                    @NotNull
                    public final String component2() {
                        return this.f21727b;
                    }

                    @NotNull
                    public final String component3() {
                        return this.f21728c;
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
                        return this.f21726a == aVar.f21726a && Intrinsics.areEqual(this.f21727b, aVar.f21727b) && Intrinsics.areEqual(this.f21728c, aVar.f21728c);
                    }

                    public final long getId() {
                        return this.f21726a;
                    }

                    @NotNull
                    public final String getMethod() {
                        return this.f21727b;
                    }

                    @NotNull
                    public final String getParams() {
                        return this.f21728c;
                    }

                    public int hashCode() {
                        return (((a2.k.a(this.f21726a) * 31) + this.f21727b.hashCode()) * 31) + this.f21728c.hashCode();
                    }

                    @NotNull
                    public String toString() {
                        return "JSONRPCRequest(id=" + this.f21726a + ", method=" + this.f21727b + ", params=" + this.f21728c + ")";
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public b(@NotNull String topic, String str, Core.Model.AppMetaData appMetaData, @NotNull a request) {
                    super(null);
                    Intrinsics.checkNotNullParameter(topic, "topic");
                    Intrinsics.checkNotNullParameter(request, "request");
                    this.f21722a = topic;
                    this.f21723b = str;
                    this.f21724c = appMetaData;
                    this.f21725d = request;
                }

                public static /* synthetic */ b copy$default(b bVar, String str, String str2, Core.Model.AppMetaData appMetaData, a aVar, int i10, Object obj) {
                    if ((i10 & 1) != 0) {
                        str = bVar.f21722a;
                    }
                    if ((i10 & 2) != 0) {
                        str2 = bVar.f21723b;
                    }
                    if ((i10 & 4) != 0) {
                        appMetaData = bVar.f21724c;
                    }
                    if ((i10 & 8) != 0) {
                        aVar = bVar.f21725d;
                    }
                    return bVar.copy(str, str2, appMetaData, aVar);
                }

                @NotNull
                public final String component1() {
                    return this.f21722a;
                }

                public final String component2() {
                    return this.f21723b;
                }

                public final Core.Model.AppMetaData component3() {
                    return this.f21724c;
                }

                @NotNull
                public final a component4() {
                    return this.f21725d;
                }

                @NotNull
                public final b copy(@NotNull String topic, String str, Core.Model.AppMetaData appMetaData, @NotNull a request) {
                    Intrinsics.checkNotNullParameter(topic, "topic");
                    Intrinsics.checkNotNullParameter(request, "request");
                    return new b(topic, str, appMetaData, request);
                }

                public boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    if (!(obj instanceof b)) {
                        return false;
                    }
                    b bVar = (b) obj;
                    return Intrinsics.areEqual(this.f21722a, bVar.f21722a) && Intrinsics.areEqual(this.f21723b, bVar.f21723b) && Intrinsics.areEqual(this.f21724c, bVar.f21724c) && Intrinsics.areEqual(this.f21725d, bVar.f21725d);
                }

                public final String getChainId() {
                    return this.f21723b;
                }

                public final Core.Model.AppMetaData getPeerMetaData() {
                    return this.f21724c;
                }

                @NotNull
                public final a getRequest() {
                    return this.f21725d;
                }

                @NotNull
                public final String getTopic() {
                    return this.f21722a;
                }

                public int hashCode() {
                    int iHashCode = this.f21722a.hashCode() * 31;
                    String str = this.f21723b;
                    int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
                    Core.Model.AppMetaData appMetaData = this.f21724c;
                    return ((iHashCode2 + (appMetaData != null ? appMetaData.hashCode() : 0)) * 31) + this.f21725d.hashCode();
                }

                @NotNull
                public String toString() {
                    return "SessionRequest(topic=" + this.f21722a + ", chainId=" + this.f21723b + ", peerMetaData=" + this.f21724c + ", request=" + this.f21725d + ")";
                }
            }

            public /* synthetic */ g(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public g() {
                super(null);
            }
        }

        public static abstract class h extends Model {

            public static final class a extends h {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final List f21729a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final List f21730b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final List f21731c;

                public /* synthetic */ a(List list, List list2, List list3, int i10, DefaultConstructorMarker defaultConstructorMarker) {
                    this((i10 & 1) != 0 ? null : list, list2, list3);
                }

                /* JADX WARN: Multi-variable type inference failed */
                public static /* synthetic */ a copy$default(a aVar, List list, List list2, List list3, int i10, Object obj) {
                    if ((i10 & 1) != 0) {
                        list = aVar.f21729a;
                    }
                    if ((i10 & 2) != 0) {
                        list2 = aVar.f21730b;
                    }
                    if ((i10 & 4) != 0) {
                        list3 = aVar.f21731c;
                    }
                    return aVar.copy(list, list2, list3);
                }

                public final List<String> component1() {
                    return this.f21729a;
                }

                @NotNull
                public final List<String> component2() {
                    return this.f21730b;
                }

                @NotNull
                public final List<String> component3() {
                    return this.f21731c;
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
                    return Intrinsics.areEqual(this.f21729a, aVar.f21729a) && Intrinsics.areEqual(this.f21730b, aVar.f21730b) && Intrinsics.areEqual(this.f21731c, aVar.f21731c);
                }

                public final List<String> getChains() {
                    return this.f21729a;
                }

                @NotNull
                public final List<String> getEvents() {
                    return this.f21731c;
                }

                @NotNull
                public final List<String> getMethods() {
                    return this.f21730b;
                }

                public int hashCode() {
                    List list = this.f21729a;
                    return ((((list == null ? 0 : list.hashCode()) * 31) + this.f21730b.hashCode()) * 31) + this.f21731c.hashCode();
                }

                @NotNull
                public String toString() {
                    return "Proposal(chains=" + this.f21729a + ", methods=" + this.f21730b + ", events=" + this.f21731c + ")";
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(List<String> list, @NotNull List<String> methods, @NotNull List<String> events) {
                    super(null);
                    Intrinsics.checkNotNullParameter(methods, "methods");
                    Intrinsics.checkNotNullParameter(events, "events");
                    this.f21729a = list;
                    this.f21730b = methods;
                    this.f21731c = events;
                }
            }

            public static final class b extends h {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final List f21732a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final List f21733b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final List f21734c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final List f21735d;

                public /* synthetic */ b(List list, List list2, List list3, List list4, int i10, DefaultConstructorMarker defaultConstructorMarker) {
                    this((i10 & 1) != 0 ? null : list, list2, list3, list4);
                }

                /* JADX WARN: Multi-variable type inference failed */
                public static /* synthetic */ b copy$default(b bVar, List list, List list2, List list3, List list4, int i10, Object obj) {
                    if ((i10 & 1) != 0) {
                        list = bVar.f21732a;
                    }
                    if ((i10 & 2) != 0) {
                        list2 = bVar.f21733b;
                    }
                    if ((i10 & 4) != 0) {
                        list3 = bVar.f21734c;
                    }
                    if ((i10 & 8) != 0) {
                        list4 = bVar.f21735d;
                    }
                    return bVar.copy(list, list2, list3, list4);
                }

                public final List<String> component1() {
                    return this.f21732a;
                }

                @NotNull
                public final List<String> component2() {
                    return this.f21733b;
                }

                @NotNull
                public final List<String> component3() {
                    return this.f21734c;
                }

                @NotNull
                public final List<String> component4() {
                    return this.f21735d;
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
                    return Intrinsics.areEqual(this.f21732a, bVar.f21732a) && Intrinsics.areEqual(this.f21733b, bVar.f21733b) && Intrinsics.areEqual(this.f21734c, bVar.f21734c) && Intrinsics.areEqual(this.f21735d, bVar.f21735d);
                }

                @NotNull
                public final List<String> getAccounts() {
                    return this.f21733b;
                }

                public final List<String> getChains() {
                    return this.f21732a;
                }

                @NotNull
                public final List<String> getEvents() {
                    return this.f21735d;
                }

                @NotNull
                public final List<String> getMethods() {
                    return this.f21734c;
                }

                public int hashCode() {
                    List list = this.f21732a;
                    return ((((((list == null ? 0 : list.hashCode()) * 31) + this.f21733b.hashCode()) * 31) + this.f21734c.hashCode()) * 31) + this.f21735d.hashCode();
                }

                @NotNull
                public String toString() {
                    return "Session(chains=" + this.f21732a + ", accounts=" + this.f21733b + ", methods=" + this.f21734c + ", events=" + this.f21735d + ")";
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public b(List<String> list, @NotNull List<String> accounts, @NotNull List<String> methods, @NotNull List<String> events) {
                    super(null);
                    Intrinsics.checkNotNullParameter(accounts, "accounts");
                    Intrinsics.checkNotNullParameter(methods, "methods");
                    Intrinsics.checkNotNullParameter(events, "events");
                    this.f21732a = list;
                    this.f21733b = accounts;
                    this.f21734c = methods;
                    this.f21735d = events;
                }
            }

            public /* synthetic */ h(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public h() {
                super(null);
            }
        }

        public static final class i extends Model {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final List f21736a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final String f21737b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final String f21738c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final String f21739d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public final String f21740e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public final String f21741f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            public final String f21742g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            public final String f21743h;

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            public final String f21744i;

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            public final String f21745j;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            public final List f21746k;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public i(@NotNull List<String> chains, @NotNull String domain, @NotNull String nonce, @NotNull String aud, String str, @NotNull String iat, String str2, String str3, String str4, String str5, List<String> list) {
                super(null);
                Intrinsics.checkNotNullParameter(chains, "chains");
                Intrinsics.checkNotNullParameter(domain, "domain");
                Intrinsics.checkNotNullParameter(nonce, "nonce");
                Intrinsics.checkNotNullParameter(aud, "aud");
                Intrinsics.checkNotNullParameter(iat, "iat");
                this.f21736a = chains;
                this.f21737b = domain;
                this.f21738c = nonce;
                this.f21739d = aud;
                this.f21740e = str;
                this.f21741f = iat;
                this.f21742g = str2;
                this.f21743h = str3;
                this.f21744i = str4;
                this.f21745j = str5;
                this.f21746k = list;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ i copy$default(i iVar, List list, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, List list2, int i10, Object obj) {
                if ((i10 & 1) != 0) {
                    list = iVar.f21736a;
                }
                if ((i10 & 2) != 0) {
                    str = iVar.f21737b;
                }
                if ((i10 & 4) != 0) {
                    str2 = iVar.f21738c;
                }
                if ((i10 & 8) != 0) {
                    str3 = iVar.f21739d;
                }
                if ((i10 & 16) != 0) {
                    str4 = iVar.f21740e;
                }
                if ((i10 & 32) != 0) {
                    str5 = iVar.f21741f;
                }
                if ((i10 & 64) != 0) {
                    str6 = iVar.f21742g;
                }
                if ((i10 & 128) != 0) {
                    str7 = iVar.f21743h;
                }
                if ((i10 & 256) != 0) {
                    str8 = iVar.f21744i;
                }
                if ((i10 & 512) != 0) {
                    str9 = iVar.f21745j;
                }
                if ((i10 & 1024) != 0) {
                    list2 = iVar.f21746k;
                }
                String str10 = str9;
                List list3 = list2;
                String str11 = str7;
                String str12 = str8;
                String str13 = str5;
                String str14 = str6;
                String str15 = str4;
                String str16 = str2;
                return iVar.copy(list, str, str16, str3, str15, str13, str14, str11, str12, str10, list3);
            }

            @NotNull
            public final List<String> component1() {
                return this.f21736a;
            }

            public final String component10() {
                return this.f21745j;
            }

            public final List<String> component11() {
                return this.f21746k;
            }

            @NotNull
            public final String component2() {
                return this.f21737b;
            }

            @NotNull
            public final String component3() {
                return this.f21738c;
            }

            @NotNull
            public final String component4() {
                return this.f21739d;
            }

            public final String component5() {
                return this.f21740e;
            }

            @NotNull
            public final String component6() {
                return this.f21741f;
            }

            public final String component7() {
                return this.f21742g;
            }

            public final String component8() {
                return this.f21743h;
            }

            public final String component9() {
                return this.f21744i;
            }

            @NotNull
            public final i copy(@NotNull List<String> chains, @NotNull String domain, @NotNull String nonce, @NotNull String aud, String str, @NotNull String iat, String str2, String str3, String str4, String str5, List<String> list) {
                Intrinsics.checkNotNullParameter(chains, "chains");
                Intrinsics.checkNotNullParameter(domain, "domain");
                Intrinsics.checkNotNullParameter(nonce, "nonce");
                Intrinsics.checkNotNullParameter(aud, "aud");
                Intrinsics.checkNotNullParameter(iat, "iat");
                return new i(chains, domain, nonce, aud, str, iat, str2, str3, str4, str5, list);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof i)) {
                    return false;
                }
                i iVar = (i) obj;
                return Intrinsics.areEqual(this.f21736a, iVar.f21736a) && Intrinsics.areEqual(this.f21737b, iVar.f21737b) && Intrinsics.areEqual(this.f21738c, iVar.f21738c) && Intrinsics.areEqual(this.f21739d, iVar.f21739d) && Intrinsics.areEqual(this.f21740e, iVar.f21740e) && Intrinsics.areEqual(this.f21741f, iVar.f21741f) && Intrinsics.areEqual(this.f21742g, iVar.f21742g) && Intrinsics.areEqual(this.f21743h, iVar.f21743h) && Intrinsics.areEqual(this.f21744i, iVar.f21744i) && Intrinsics.areEqual(this.f21745j, iVar.f21745j) && Intrinsics.areEqual(this.f21746k, iVar.f21746k);
            }

            @NotNull
            public final String getAud() {
                return this.f21739d;
            }

            @NotNull
            public final List<String> getChains() {
                return this.f21736a;
            }

            @NotNull
            public final String getDomain() {
                return this.f21737b;
            }

            public final String getExp() {
                return this.f21743h;
            }

            @NotNull
            public final String getIat() {
                return this.f21741f;
            }

            public final String getNbf() {
                return this.f21742g;
            }

            @NotNull
            public final String getNonce() {
                return this.f21738c;
            }

            public final String getRequestId() {
                return this.f21745j;
            }

            public final List<String> getResources() {
                return this.f21746k;
            }

            public final String getStatement() {
                return this.f21744i;
            }

            public final String getType() {
                return this.f21740e;
            }

            public int hashCode() {
                int iHashCode = ((((((this.f21736a.hashCode() * 31) + this.f21737b.hashCode()) * 31) + this.f21738c.hashCode()) * 31) + this.f21739d.hashCode()) * 31;
                String str = this.f21740e;
                int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.f21741f.hashCode()) * 31;
                String str2 = this.f21742g;
                int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
                String str3 = this.f21743h;
                int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
                String str4 = this.f21744i;
                int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
                String str5 = this.f21745j;
                int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
                List list = this.f21746k;
                return iHashCode6 + (list != null ? list.hashCode() : 0);
            }

            @NotNull
            public String toString() {
                return "PayloadAuthRequestParams(chains=" + this.f21736a + ", domain=" + this.f21737b + ", nonce=" + this.f21738c + ", aud=" + this.f21739d + ", type=" + this.f21740e + ", iat=" + this.f21741f + ", nbf=" + this.f21742g + ", exp=" + this.f21743h + ", statement=" + this.f21744i + ", requestId=" + this.f21745j + ", resources=" + this.f21746k + ")";
            }
        }

        public static final class j extends Model {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final long f21747a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final String f21748b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final String f21749c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final String f21750d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public final String f21751e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public j(long j10, @NotNull String topic, @NotNull String method, String str, @NotNull String params) {
                super(null);
                Intrinsics.checkNotNullParameter(topic, "topic");
                Intrinsics.checkNotNullParameter(method, "method");
                Intrinsics.checkNotNullParameter(params, "params");
                this.f21747a = j10;
                this.f21748b = topic;
                this.f21749c = method;
                this.f21750d = str;
                this.f21751e = params;
            }

            public static /* synthetic */ j copy$default(j jVar, long j10, String str, String str2, String str3, String str4, int i10, Object obj) {
                if ((i10 & 1) != 0) {
                    j10 = jVar.f21747a;
                }
                long j11 = j10;
                if ((i10 & 2) != 0) {
                    str = jVar.f21748b;
                }
                String str5 = str;
                if ((i10 & 4) != 0) {
                    str2 = jVar.f21749c;
                }
                String str6 = str2;
                if ((i10 & 8) != 0) {
                    str3 = jVar.f21750d;
                }
                String str7 = str3;
                if ((i10 & 16) != 0) {
                    str4 = jVar.f21751e;
                }
                return jVar.copy(j11, str5, str6, str7, str4);
            }

            public final long component1() {
                return this.f21747a;
            }

            @NotNull
            public final String component2() {
                return this.f21748b;
            }

            @NotNull
            public final String component3() {
                return this.f21749c;
            }

            public final String component4() {
                return this.f21750d;
            }

            @NotNull
            public final String component5() {
                return this.f21751e;
            }

            @NotNull
            public final j copy(long j10, @NotNull String topic, @NotNull String method, String str, @NotNull String params) {
                Intrinsics.checkNotNullParameter(topic, "topic");
                Intrinsics.checkNotNullParameter(method, "method");
                Intrinsics.checkNotNullParameter(params, "params");
                return new j(j10, topic, method, str, params);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof j)) {
                    return false;
                }
                j jVar = (j) obj;
                return this.f21747a == jVar.f21747a && Intrinsics.areEqual(this.f21748b, jVar.f21748b) && Intrinsics.areEqual(this.f21749c, jVar.f21749c) && Intrinsics.areEqual(this.f21750d, jVar.f21750d) && Intrinsics.areEqual(this.f21751e, jVar.f21751e);
            }

            public final String getChainId() {
                return this.f21750d;
            }

            @NotNull
            public final String getMethod() {
                return this.f21749c;
            }

            @NotNull
            public final String getParams() {
                return this.f21751e;
            }

            public final long getRequestId() {
                return this.f21747a;
            }

            @NotNull
            public final String getTopic() {
                return this.f21748b;
            }

            public int hashCode() {
                int iA = ((((a2.k.a(this.f21747a) * 31) + this.f21748b.hashCode()) * 31) + this.f21749c.hashCode()) * 31;
                String str = this.f21750d;
                return ((iA + (str == null ? 0 : str.hashCode())) * 31) + this.f21751e.hashCode();
            }

            @NotNull
            public String toString() {
                return "PendingSessionRequest(requestId=" + this.f21747a + ", topic=" + this.f21748b + ", method=" + this.f21749c + ", chainId=" + this.f21750d + ", params=" + this.f21751e + ")";
            }
        }

        public static abstract class k extends Model {

            public static final class a extends k {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final Throwable f21752a;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(@NotNull Throwable error) {
                    super(null);
                    Intrinsics.checkNotNullParameter(error, "error");
                    this.f21752a = error;
                }

                public static /* synthetic */ a copy$default(a aVar, Throwable th2, int i10, Object obj) {
                    if ((i10 & 1) != 0) {
                        th2 = aVar.f21752a;
                    }
                    return aVar.copy(th2);
                }

                @NotNull
                public final Throwable component1() {
                    return this.f21752a;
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
                    return (obj instanceof a) && Intrinsics.areEqual(this.f21752a, ((a) obj).f21752a);
                }

                @NotNull
                public final Throwable getError() {
                    return this.f21752a;
                }

                public int hashCode() {
                    return this.f21752a.hashCode();
                }

                @NotNull
                public String toString() {
                    return "Error(error=" + this.f21752a + ")";
                }
            }

            public static final class b extends k {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final String f21753a;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public b(@NotNull String topic) {
                    super(null);
                    Intrinsics.checkNotNullParameter(topic, "topic");
                    this.f21753a = topic;
                }

                public static /* synthetic */ b copy$default(b bVar, String str, int i10, Object obj) {
                    if ((i10 & 1) != 0) {
                        str = bVar.f21753a;
                    }
                    return bVar.copy(str);
                }

                @NotNull
                public final String component1() {
                    return this.f21753a;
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
                    return (obj instanceof b) && Intrinsics.areEqual(this.f21753a, ((b) obj).f21753a);
                }

                @NotNull
                public final String getTopic() {
                    return this.f21753a;
                }

                public int hashCode() {
                    return this.f21753a.hashCode();
                }

                @NotNull
                public String toString() {
                    return "Success(topic=" + this.f21753a + ")";
                }
            }

            public /* synthetic */ k(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public k() {
                super(null);
            }
        }

        public static final class l extends Model {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final String f21754a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final String f21755b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final long f21756c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final Map f21757d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public final Map f21758e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public final Map f21759f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            public final Core.Model.AppMetaData f21760g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            public final String f21761h;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public l(@NotNull String pairingTopic, @NotNull String topic, long j10, @NotNull Map<String, h.a> requiredNamespaces, Map<String, h.a> map, @NotNull Map<String, h.b> namespaces, Core.Model.AppMetaData appMetaData) {
                super(0 == true ? 1 : 0);
                Intrinsics.checkNotNullParameter(pairingTopic, "pairingTopic");
                Intrinsics.checkNotNullParameter(topic, "topic");
                Intrinsics.checkNotNullParameter(requiredNamespaces, "requiredNamespaces");
                Intrinsics.checkNotNullParameter(namespaces, "namespaces");
                this.f21754a = pairingTopic;
                this.f21755b = topic;
                this.f21756c = j10;
                this.f21757d = requiredNamespaces;
                this.f21758e = map;
                this.f21759f = namespaces;
                this.f21760g = appMetaData;
                this.f21761h = appMetaData != null ? appMetaData.getRedirect() : null;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ l copy$default(l lVar, String str, String str2, long j10, Map map, Map map2, Map map3, Core.Model.AppMetaData appMetaData, int i10, Object obj) {
                if ((i10 & 1) != 0) {
                    str = lVar.f21754a;
                }
                if ((i10 & 2) != 0) {
                    str2 = lVar.f21755b;
                }
                if ((i10 & 4) != 0) {
                    j10 = lVar.f21756c;
                }
                if ((i10 & 8) != 0) {
                    map = lVar.f21757d;
                }
                if ((i10 & 16) != 0) {
                    map2 = lVar.f21758e;
                }
                if ((i10 & 32) != 0) {
                    map3 = lVar.f21759f;
                }
                if ((i10 & 64) != 0) {
                    appMetaData = lVar.f21760g;
                }
                long j11 = j10;
                return lVar.copy(str, str2, j11, map, map2, map3, appMetaData);
            }

            public static /* synthetic */ void getPairingTopic$annotations() {
            }

            @NotNull
            public final String component1() {
                return this.f21754a;
            }

            @NotNull
            public final String component2() {
                return this.f21755b;
            }

            public final long component3() {
                return this.f21756c;
            }

            @NotNull
            public final Map<String, h.a> component4() {
                return this.f21757d;
            }

            public final Map<String, h.a> component5() {
                return this.f21758e;
            }

            @NotNull
            public final Map<String, h.b> component6() {
                return this.f21759f;
            }

            public final Core.Model.AppMetaData component7() {
                return this.f21760g;
            }

            @NotNull
            public final l copy(@NotNull String pairingTopic, @NotNull String topic, long j10, @NotNull Map<String, h.a> requiredNamespaces, Map<String, h.a> map, @NotNull Map<String, h.b> namespaces, Core.Model.AppMetaData appMetaData) {
                Intrinsics.checkNotNullParameter(pairingTopic, "pairingTopic");
                Intrinsics.checkNotNullParameter(topic, "topic");
                Intrinsics.checkNotNullParameter(requiredNamespaces, "requiredNamespaces");
                Intrinsics.checkNotNullParameter(namespaces, "namespaces");
                return new l(pairingTopic, topic, j10, requiredNamespaces, map, namespaces, appMetaData);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof l)) {
                    return false;
                }
                l lVar = (l) obj;
                return Intrinsics.areEqual(this.f21754a, lVar.f21754a) && Intrinsics.areEqual(this.f21755b, lVar.f21755b) && this.f21756c == lVar.f21756c && Intrinsics.areEqual(this.f21757d, lVar.f21757d) && Intrinsics.areEqual(this.f21758e, lVar.f21758e) && Intrinsics.areEqual(this.f21759f, lVar.f21759f) && Intrinsics.areEqual(this.f21760g, lVar.f21760g);
            }

            public final long getExpiry() {
                return this.f21756c;
            }

            public final Core.Model.AppMetaData getMetaData() {
                return this.f21760g;
            }

            @NotNull
            public final Map<String, h.b> getNamespaces() {
                return this.f21759f;
            }

            public final Map<String, h.a> getOptionalNamespaces() {
                return this.f21758e;
            }

            @NotNull
            public final String getPairingTopic() {
                return this.f21754a;
            }

            public final String getRedirect() {
                return this.f21761h;
            }

            @NotNull
            public final Map<String, h.a> getRequiredNamespaces() {
                return this.f21757d;
            }

            @NotNull
            public final String getTopic() {
                return this.f21755b;
            }

            public int hashCode() {
                int iHashCode = ((((((this.f21754a.hashCode() * 31) + this.f21755b.hashCode()) * 31) + a2.k.a(this.f21756c)) * 31) + this.f21757d.hashCode()) * 31;
                Map map = this.f21758e;
                int iHashCode2 = (((iHashCode + (map == null ? 0 : map.hashCode())) * 31) + this.f21759f.hashCode()) * 31;
                Core.Model.AppMetaData appMetaData = this.f21760g;
                return iHashCode2 + (appMetaData != null ? appMetaData.hashCode() : 0);
            }

            @NotNull
            public String toString() {
                return "Session(pairingTopic=" + this.f21754a + ", topic=" + this.f21755b + ", expiry=" + this.f21756c + ", requiredNamespaces=" + this.f21757d + ", optionalNamespaces=" + this.f21758e + ", namespaces=" + this.f21759f + ", metaData=" + this.f21760g + ")";
            }
        }

        public static final class m extends Model {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final long f21762a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final String f21763b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final a f21764c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final i f21765d;

            public static final class a extends Model {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final String f21766a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final Core.Model.AppMetaData f21767b;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(@NotNull String publicKey, Core.Model.AppMetaData appMetaData) {
                    super(null);
                    Intrinsics.checkNotNullParameter(publicKey, "publicKey");
                    this.f21766a = publicKey;
                    this.f21767b = appMetaData;
                }

                public static /* synthetic */ a copy$default(a aVar, String str, Core.Model.AppMetaData appMetaData, int i10, Object obj) {
                    if ((i10 & 1) != 0) {
                        str = aVar.f21766a;
                    }
                    if ((i10 & 2) != 0) {
                        appMetaData = aVar.f21767b;
                    }
                    return aVar.copy(str, appMetaData);
                }

                @NotNull
                public final String component1() {
                    return this.f21766a;
                }

                public final Core.Model.AppMetaData component2() {
                    return this.f21767b;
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
                    return Intrinsics.areEqual(this.f21766a, aVar.f21766a) && Intrinsics.areEqual(this.f21767b, aVar.f21767b);
                }

                public final Core.Model.AppMetaData getMetadata() {
                    return this.f21767b;
                }

                @NotNull
                public final String getPublicKey() {
                    return this.f21766a;
                }

                public int hashCode() {
                    int iHashCode = this.f21766a.hashCode() * 31;
                    Core.Model.AppMetaData appMetaData = this.f21767b;
                    return iHashCode + (appMetaData == null ? 0 : appMetaData.hashCode());
                }

                @NotNull
                public String toString() {
                    return "Participant(publicKey=" + this.f21766a + ", metadata=" + this.f21767b + ")";
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public m(long j10, @NotNull String pairingTopic, @NotNull a participant, @NotNull i payloadParams) {
                super(null);
                Intrinsics.checkNotNullParameter(pairingTopic, "pairingTopic");
                Intrinsics.checkNotNullParameter(participant, "participant");
                Intrinsics.checkNotNullParameter(payloadParams, "payloadParams");
                this.f21762a = j10;
                this.f21763b = pairingTopic;
                this.f21764c = participant;
                this.f21765d = payloadParams;
            }

            public static /* synthetic */ m copy$default(m mVar, long j10, String str, a aVar, i iVar, int i10, Object obj) {
                if ((i10 & 1) != 0) {
                    j10 = mVar.f21762a;
                }
                long j11 = j10;
                if ((i10 & 2) != 0) {
                    str = mVar.f21763b;
                }
                String str2 = str;
                if ((i10 & 4) != 0) {
                    aVar = mVar.f21764c;
                }
                a aVar2 = aVar;
                if ((i10 & 8) != 0) {
                    iVar = mVar.f21765d;
                }
                return mVar.copy(j11, str2, aVar2, iVar);
            }

            public final long component1() {
                return this.f21762a;
            }

            @NotNull
            public final String component2() {
                return this.f21763b;
            }

            @NotNull
            public final a component3() {
                return this.f21764c;
            }

            @NotNull
            public final i component4() {
                return this.f21765d;
            }

            @NotNull
            public final m copy(long j10, @NotNull String pairingTopic, @NotNull a participant, @NotNull i payloadParams) {
                Intrinsics.checkNotNullParameter(pairingTopic, "pairingTopic");
                Intrinsics.checkNotNullParameter(participant, "participant");
                Intrinsics.checkNotNullParameter(payloadParams, "payloadParams");
                return new m(j10, pairingTopic, participant, payloadParams);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof m)) {
                    return false;
                }
                m mVar = (m) obj;
                return this.f21762a == mVar.f21762a && Intrinsics.areEqual(this.f21763b, mVar.f21763b) && Intrinsics.areEqual(this.f21764c, mVar.f21764c) && Intrinsics.areEqual(this.f21765d, mVar.f21765d);
            }

            public final long getId() {
                return this.f21762a;
            }

            @NotNull
            public final String getPairingTopic() {
                return this.f21763b;
            }

            @NotNull
            public final a getParticipant() {
                return this.f21764c;
            }

            @NotNull
            public final i getPayloadParams() {
                return this.f21765d;
            }

            public int hashCode() {
                return (((((a2.k.a(this.f21762a) * 31) + this.f21763b.hashCode()) * 31) + this.f21764c.hashCode()) * 31) + this.f21765d.hashCode();
            }

            @NotNull
            public String toString() {
                return "SessionAuthenticate(id=" + this.f21762a + ", pairingTopic=" + this.f21763b + ", participant=" + this.f21764c + ", payloadParams=" + this.f21765d + ")";
            }
        }

        public static abstract class n extends Model {

            public static final class a extends n {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final Throwable f21768a;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(@NotNull Throwable error) {
                    super(null);
                    Intrinsics.checkNotNullParameter(error, "error");
                    this.f21768a = error;
                }

                public static /* synthetic */ a copy$default(a aVar, Throwable th2, int i10, Object obj) {
                    if ((i10 & 1) != 0) {
                        th2 = aVar.f21768a;
                    }
                    return aVar.copy(th2);
                }

                @NotNull
                public final Throwable component1() {
                    return this.f21768a;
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
                    return (obj instanceof a) && Intrinsics.areEqual(this.f21768a, ((a) obj).f21768a);
                }

                @NotNull
                public final Throwable getError() {
                    return this.f21768a;
                }

                public int hashCode() {
                    return this.f21768a.hashCode();
                }

                @NotNull
                public String toString() {
                    return "Error(error=" + this.f21768a + ")";
                }
            }

            public static final class b extends n {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final String f21769a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final String f21770b;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public b(@NotNull String topic, @NotNull String reason) {
                    super(null);
                    Intrinsics.checkNotNullParameter(topic, "topic");
                    Intrinsics.checkNotNullParameter(reason, "reason");
                    this.f21769a = topic;
                    this.f21770b = reason;
                }

                public static /* synthetic */ b copy$default(b bVar, String str, String str2, int i10, Object obj) {
                    if ((i10 & 1) != 0) {
                        str = bVar.f21769a;
                    }
                    if ((i10 & 2) != 0) {
                        str2 = bVar.f21770b;
                    }
                    return bVar.copy(str, str2);
                }

                @NotNull
                public final String component1() {
                    return this.f21769a;
                }

                @NotNull
                public final String component2() {
                    return this.f21770b;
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
                    return Intrinsics.areEqual(this.f21769a, bVar.f21769a) && Intrinsics.areEqual(this.f21770b, bVar.f21770b);
                }

                @NotNull
                public final String getReason() {
                    return this.f21770b;
                }

                @NotNull
                public final String getTopic() {
                    return this.f21769a;
                }

                public int hashCode() {
                    return (this.f21769a.hashCode() * 31) + this.f21770b.hashCode();
                }

                @NotNull
                public String toString() {
                    return "Success(topic=" + this.f21769a + ", reason=" + this.f21770b + ")";
                }
            }

            public /* synthetic */ n(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public n() {
                super(null);
            }
        }

        public static final class o extends Model {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final String f21771a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final String f21772b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public o(@NotNull String name, @NotNull String data) {
                super(null);
                Intrinsics.checkNotNullParameter(name, "name");
                Intrinsics.checkNotNullParameter(data, "data");
                this.f21771a = name;
                this.f21772b = data;
            }

            public static /* synthetic */ o copy$default(o oVar, String str, String str2, int i10, Object obj) {
                if ((i10 & 1) != 0) {
                    str = oVar.f21771a;
                }
                if ((i10 & 2) != 0) {
                    str2 = oVar.f21772b;
                }
                return oVar.copy(str, str2);
            }

            @NotNull
            public final String component1() {
                return this.f21771a;
            }

            @NotNull
            public final String component2() {
                return this.f21772b;
            }

            @NotNull
            public final o copy(@NotNull String name, @NotNull String data) {
                Intrinsics.checkNotNullParameter(name, "name");
                Intrinsics.checkNotNullParameter(data, "data");
                return new o(name, data);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof o)) {
                    return false;
                }
                o oVar = (o) obj;
                return Intrinsics.areEqual(this.f21771a, oVar.f21771a) && Intrinsics.areEqual(this.f21772b, oVar.f21772b);
            }

            @NotNull
            public final String getData() {
                return this.f21772b;
            }

            @NotNull
            public final String getName() {
                return this.f21771a;
            }

            public int hashCode() {
                return (this.f21771a.hashCode() * 31) + this.f21772b.hashCode();
            }

            @NotNull
            public String toString() {
                return "SessionEvent(name=" + this.f21771a + ", data=" + this.f21772b + ")";
            }
        }

        public static final class p extends Model {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final String f21773a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final String f21774b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final String f21775c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final String f21776d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public final List f21777e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public final String f21778f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            public final Map f21779g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            public final Map f21780h;

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            public final Map f21781i;

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            public final String f21782j;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            public final String f21783k;

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            public final String f21784l;

            /* JADX INFO: renamed from: n, reason: collision with root package name */
            public final Map f21785n;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public p(@NotNull String pairingTopic, @NotNull String name, @NotNull String description, @NotNull String url, @NotNull List<URI> icons, @NotNull String redirect, @NotNull Map<String, h.a> requiredNamespaces, @NotNull Map<String, h.a> optionalNamespaces, Map<String, String> map, @NotNull String proposerPublicKey, @NotNull String relayProtocol, String str, Map<String, String> map2) {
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
                this.f21773a = pairingTopic;
                this.f21774b = name;
                this.f21775c = description;
                this.f21776d = url;
                this.f21777e = icons;
                this.f21778f = redirect;
                this.f21779g = requiredNamespaces;
                this.f21780h = optionalNamespaces;
                this.f21781i = map;
                this.f21782j = proposerPublicKey;
                this.f21783k = relayProtocol;
                this.f21784l = str;
                this.f21785n = map2;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ p copy$default(p pVar, String str, String str2, String str3, String str4, List list, String str5, Map map, Map map2, Map map3, String str6, String str7, String str8, Map map4, int i10, Object obj) {
                if ((i10 & 1) != 0) {
                    str = pVar.f21773a;
                }
                return pVar.copy(str, (i10 & 2) != 0 ? pVar.f21774b : str2, (i10 & 4) != 0 ? pVar.f21775c : str3, (i10 & 8) != 0 ? pVar.f21776d : str4, (i10 & 16) != 0 ? pVar.f21777e : list, (i10 & 32) != 0 ? pVar.f21778f : str5, (i10 & 64) != 0 ? pVar.f21779g : map, (i10 & 128) != 0 ? pVar.f21780h : map2, (i10 & 256) != 0 ? pVar.f21781i : map3, (i10 & 512) != 0 ? pVar.f21782j : str6, (i10 & 1024) != 0 ? pVar.f21783k : str7, (i10 & 2048) != 0 ? pVar.f21784l : str8, (i10 & 4096) != 0 ? pVar.f21785n : map4);
            }

            @NotNull
            public final String component1() {
                return this.f21773a;
            }

            @NotNull
            public final String component10() {
                return this.f21782j;
            }

            @NotNull
            public final String component11() {
                return this.f21783k;
            }

            public final String component12() {
                return this.f21784l;
            }

            public final Map<String, String> component13() {
                return this.f21785n;
            }

            @NotNull
            public final String component2() {
                return this.f21774b;
            }

            @NotNull
            public final String component3() {
                return this.f21775c;
            }

            @NotNull
            public final String component4() {
                return this.f21776d;
            }

            @NotNull
            public final List<URI> component5() {
                return this.f21777e;
            }

            @NotNull
            public final String component6() {
                return this.f21778f;
            }

            @NotNull
            public final Map<String, h.a> component7() {
                return this.f21779g;
            }

            @NotNull
            public final Map<String, h.a> component8() {
                return this.f21780h;
            }

            public final Map<String, String> component9() {
                return this.f21781i;
            }

            @NotNull
            public final p copy(@NotNull String pairingTopic, @NotNull String name, @NotNull String description, @NotNull String url, @NotNull List<URI> icons, @NotNull String redirect, @NotNull Map<String, h.a> requiredNamespaces, @NotNull Map<String, h.a> optionalNamespaces, Map<String, String> map, @NotNull String proposerPublicKey, @NotNull String relayProtocol, String str, Map<String, String> map2) {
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
                return new p(pairingTopic, name, description, url, icons, redirect, requiredNamespaces, optionalNamespaces, map, proposerPublicKey, relayProtocol, str, map2);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof p)) {
                    return false;
                }
                p pVar = (p) obj;
                return Intrinsics.areEqual(this.f21773a, pVar.f21773a) && Intrinsics.areEqual(this.f21774b, pVar.f21774b) && Intrinsics.areEqual(this.f21775c, pVar.f21775c) && Intrinsics.areEqual(this.f21776d, pVar.f21776d) && Intrinsics.areEqual(this.f21777e, pVar.f21777e) && Intrinsics.areEqual(this.f21778f, pVar.f21778f) && Intrinsics.areEqual(this.f21779g, pVar.f21779g) && Intrinsics.areEqual(this.f21780h, pVar.f21780h) && Intrinsics.areEqual(this.f21781i, pVar.f21781i) && Intrinsics.areEqual(this.f21782j, pVar.f21782j) && Intrinsics.areEqual(this.f21783k, pVar.f21783k) && Intrinsics.areEqual(this.f21784l, pVar.f21784l) && Intrinsics.areEqual(this.f21785n, pVar.f21785n);
            }

            @NotNull
            public final String getDescription() {
                return this.f21775c;
            }

            @NotNull
            public final List<URI> getIcons() {
                return this.f21777e;
            }

            @NotNull
            public final String getName() {
                return this.f21774b;
            }

            @NotNull
            public final Map<String, h.a> getOptionalNamespaces() {
                return this.f21780h;
            }

            @NotNull
            public final String getPairingTopic() {
                return this.f21773a;
            }

            public final Map<String, String> getProperties() {
                return this.f21781i;
            }

            @NotNull
            public final String getProposerPublicKey() {
                return this.f21782j;
            }

            @NotNull
            public final String getRedirect() {
                return this.f21778f;
            }

            public final String getRelayData() {
                return this.f21784l;
            }

            @NotNull
            public final String getRelayProtocol() {
                return this.f21783k;
            }

            @NotNull
            public final Map<String, h.a> getRequiredNamespaces() {
                return this.f21779g;
            }

            public final Map<String, String> getScopedProperties() {
                return this.f21785n;
            }

            @NotNull
            public final String getUrl() {
                return this.f21776d;
            }

            public int hashCode() {
                int iHashCode = ((((((((((((((this.f21773a.hashCode() * 31) + this.f21774b.hashCode()) * 31) + this.f21775c.hashCode()) * 31) + this.f21776d.hashCode()) * 31) + this.f21777e.hashCode()) * 31) + this.f21778f.hashCode()) * 31) + this.f21779g.hashCode()) * 31) + this.f21780h.hashCode()) * 31;
                Map map = this.f21781i;
                int iHashCode2 = (((((iHashCode + (map == null ? 0 : map.hashCode())) * 31) + this.f21782j.hashCode()) * 31) + this.f21783k.hashCode()) * 31;
                String str = this.f21784l;
                int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
                Map map2 = this.f21785n;
                return iHashCode3 + (map2 != null ? map2.hashCode() : 0);
            }

            @NotNull
            public String toString() {
                return "SessionProposal(pairingTopic=" + this.f21773a + ", name=" + this.f21774b + ", description=" + this.f21775c + ", url=" + this.f21776d + ", icons=" + this.f21777e + ", redirect=" + this.f21778f + ", requiredNamespaces=" + this.f21779g + ", optionalNamespaces=" + this.f21780h + ", properties=" + this.f21781i + ", proposerPublicKey=" + this.f21782j + ", relayProtocol=" + this.f21783k + ", relayData=" + this.f21784l + ", scopedProperties=" + this.f21785n + ")";
            }
        }

        public static final class q extends Model {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final String f21786a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final String f21787b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final Core.Model.AppMetaData f21788c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final a f21789d;

            public static final class a extends Model {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final long f21790a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final String f21791b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final String f21792c;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(long j10, @NotNull String method, @NotNull String params) {
                    super(null);
                    Intrinsics.checkNotNullParameter(method, "method");
                    Intrinsics.checkNotNullParameter(params, "params");
                    this.f21790a = j10;
                    this.f21791b = method;
                    this.f21792c = params;
                }

                public static /* synthetic */ a copy$default(a aVar, long j10, String str, String str2, int i10, Object obj) {
                    if ((i10 & 1) != 0) {
                        j10 = aVar.f21790a;
                    }
                    if ((i10 & 2) != 0) {
                        str = aVar.f21791b;
                    }
                    if ((i10 & 4) != 0) {
                        str2 = aVar.f21792c;
                    }
                    return aVar.copy(j10, str, str2);
                }

                public final long component1() {
                    return this.f21790a;
                }

                @NotNull
                public final String component2() {
                    return this.f21791b;
                }

                @NotNull
                public final String component3() {
                    return this.f21792c;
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
                    return this.f21790a == aVar.f21790a && Intrinsics.areEqual(this.f21791b, aVar.f21791b) && Intrinsics.areEqual(this.f21792c, aVar.f21792c);
                }

                public final long getId() {
                    return this.f21790a;
                }

                @NotNull
                public final String getMethod() {
                    return this.f21791b;
                }

                @NotNull
                public final String getParams() {
                    return this.f21792c;
                }

                public int hashCode() {
                    return (((a2.k.a(this.f21790a) * 31) + this.f21791b.hashCode()) * 31) + this.f21792c.hashCode();
                }

                @NotNull
                public String toString() {
                    return "JSONRPCRequest(id=" + this.f21790a + ", method=" + this.f21791b + ", params=" + this.f21792c + ")";
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public q(@NotNull String topic, String str, Core.Model.AppMetaData appMetaData, @NotNull a request) {
                super(null);
                Intrinsics.checkNotNullParameter(topic, "topic");
                Intrinsics.checkNotNullParameter(request, "request");
                this.f21786a = topic;
                this.f21787b = str;
                this.f21788c = appMetaData;
                this.f21789d = request;
            }

            public static /* synthetic */ q copy$default(q qVar, String str, String str2, Core.Model.AppMetaData appMetaData, a aVar, int i10, Object obj) {
                if ((i10 & 1) != 0) {
                    str = qVar.f21786a;
                }
                if ((i10 & 2) != 0) {
                    str2 = qVar.f21787b;
                }
                if ((i10 & 4) != 0) {
                    appMetaData = qVar.f21788c;
                }
                if ((i10 & 8) != 0) {
                    aVar = qVar.f21789d;
                }
                return qVar.copy(str, str2, appMetaData, aVar);
            }

            @NotNull
            public final String component1() {
                return this.f21786a;
            }

            public final String component2() {
                return this.f21787b;
            }

            public final Core.Model.AppMetaData component3() {
                return this.f21788c;
            }

            @NotNull
            public final a component4() {
                return this.f21789d;
            }

            @NotNull
            public final q copy(@NotNull String topic, String str, Core.Model.AppMetaData appMetaData, @NotNull a request) {
                Intrinsics.checkNotNullParameter(topic, "topic");
                Intrinsics.checkNotNullParameter(request, "request");
                return new q(topic, str, appMetaData, request);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof q)) {
                    return false;
                }
                q qVar = (q) obj;
                return Intrinsics.areEqual(this.f21786a, qVar.f21786a) && Intrinsics.areEqual(this.f21787b, qVar.f21787b) && Intrinsics.areEqual(this.f21788c, qVar.f21788c) && Intrinsics.areEqual(this.f21789d, qVar.f21789d);
            }

            public final String getChainId() {
                return this.f21787b;
            }

            public final Core.Model.AppMetaData getPeerMetaData() {
                return this.f21788c;
            }

            @NotNull
            public final a getRequest() {
                return this.f21789d;
            }

            @NotNull
            public final String getTopic() {
                return this.f21786a;
            }

            public int hashCode() {
                int iHashCode = this.f21786a.hashCode() * 31;
                String str = this.f21787b;
                int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
                Core.Model.AppMetaData appMetaData = this.f21788c;
                return ((iHashCode2 + (appMetaData != null ? appMetaData.hashCode() : 0)) * 31) + this.f21789d.hashCode();
            }

            @NotNull
            public String toString() {
                return "SessionRequest(topic=" + this.f21786a + ", chainId=" + this.f21787b + ", peerMetaData=" + this.f21788c + ", request=" + this.f21789d + ")";
            }
        }

        public static abstract class r extends Model {

            public static final class a extends r {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final String f21793a;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(@NotNull String errorMessage) {
                    super(null);
                    Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
                    this.f21793a = errorMessage;
                }

                public static /* synthetic */ a copy$default(a aVar, String str, int i10, Object obj) {
                    if ((i10 & 1) != 0) {
                        str = aVar.f21793a;
                    }
                    return aVar.copy(str);
                }

                @NotNull
                public final String component1() {
                    return this.f21793a;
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
                    return (obj instanceof a) && Intrinsics.areEqual(this.f21793a, ((a) obj).f21793a);
                }

                @NotNull
                public final String getErrorMessage() {
                    return this.f21793a;
                }

                public int hashCode() {
                    return this.f21793a.hashCode();
                }

                @NotNull
                public String toString() {
                    return "Error(errorMessage=" + this.f21793a + ")";
                }
            }

            public static final class b extends r {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final String f21794a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final Map f21795b;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public b(@NotNull String topic, @NotNull Map<String, h.b> namespaces) {
                    super(null);
                    Intrinsics.checkNotNullParameter(topic, "topic");
                    Intrinsics.checkNotNullParameter(namespaces, "namespaces");
                    this.f21794a = topic;
                    this.f21795b = namespaces;
                }

                /* JADX WARN: Multi-variable type inference failed */
                public static /* synthetic */ b copy$default(b bVar, String str, Map map, int i10, Object obj) {
                    if ((i10 & 1) != 0) {
                        str = bVar.f21794a;
                    }
                    if ((i10 & 2) != 0) {
                        map = bVar.f21795b;
                    }
                    return bVar.copy(str, map);
                }

                @NotNull
                public final String component1() {
                    return this.f21794a;
                }

                @NotNull
                public final Map<String, h.b> component2() {
                    return this.f21795b;
                }

                @NotNull
                public final b copy(@NotNull String topic, @NotNull Map<String, h.b> namespaces) {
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
                    return Intrinsics.areEqual(this.f21794a, bVar.f21794a) && Intrinsics.areEqual(this.f21795b, bVar.f21795b);
                }

                @NotNull
                public final Map<String, h.b> getNamespaces() {
                    return this.f21795b;
                }

                @NotNull
                public final String getTopic() {
                    return this.f21794a;
                }

                public int hashCode() {
                    return (this.f21794a.hashCode() * 31) + this.f21795b.hashCode();
                }

                @NotNull
                public String toString() {
                    return "Result(topic=" + this.f21794a + ", namespaces=" + this.f21795b + ")";
                }
            }

            public /* synthetic */ r(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public r() {
                super(null);
            }
        }

        public static abstract class s extends Model {

            public static final class a extends s {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final String f21796a;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(@NotNull String errorMessage) {
                    super(null);
                    Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
                    this.f21796a = errorMessage;
                }

                public static /* synthetic */ a copy$default(a aVar, String str, int i10, Object obj) {
                    if ((i10 & 1) != 0) {
                        str = aVar.f21796a;
                    }
                    return aVar.copy(str);
                }

                @NotNull
                public final String component1() {
                    return this.f21796a;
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
                    return (obj instanceof a) && Intrinsics.areEqual(this.f21796a, ((a) obj).f21796a);
                }

                @NotNull
                public final String getErrorMessage() {
                    return this.f21796a;
                }

                public int hashCode() {
                    return this.f21796a.hashCode();
                }

                @NotNull
                public String toString() {
                    return "Error(errorMessage=" + this.f21796a + ")";
                }
            }

            public static final class b extends s {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final l f21797a;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public b(@NotNull l session) {
                    super(null);
                    Intrinsics.checkNotNullParameter(session, "session");
                    this.f21797a = session;
                }

                public static /* synthetic */ b copy$default(b bVar, l lVar, int i10, Object obj) {
                    if ((i10 & 1) != 0) {
                        lVar = bVar.f21797a;
                    }
                    return bVar.copy(lVar);
                }

                @NotNull
                public final l component1() {
                    return this.f21797a;
                }

                @NotNull
                public final b copy(@NotNull l session) {
                    Intrinsics.checkNotNullParameter(session, "session");
                    return new b(session);
                }

                public boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    return (obj instanceof b) && Intrinsics.areEqual(this.f21797a, ((b) obj).f21797a);
                }

                @NotNull
                public final l getSession() {
                    return this.f21797a;
                }

                public int hashCode() {
                    return this.f21797a.hashCode();
                }

                @NotNull
                public String toString() {
                    return "Result(session=" + this.f21797a + ")";
                }
            }

            public /* synthetic */ s(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public s() {
                super(null);
            }
        }

        public static final class t extends Model {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final long f21798a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final String f21799b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final Validation f21800c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final String f21801d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public final Boolean f21802e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public t(long j10, @NotNull String origin, @NotNull Validation validation, @NotNull String verifyUrl, Boolean bool) {
                super(null);
                Intrinsics.checkNotNullParameter(origin, "origin");
                Intrinsics.checkNotNullParameter(validation, "validation");
                Intrinsics.checkNotNullParameter(verifyUrl, "verifyUrl");
                this.f21798a = j10;
                this.f21799b = origin;
                this.f21800c = validation;
                this.f21801d = verifyUrl;
                this.f21802e = bool;
            }

            public static /* synthetic */ t copy$default(t tVar, long j10, String str, Validation validation, String str2, Boolean bool, int i10, Object obj) {
                if ((i10 & 1) != 0) {
                    j10 = tVar.f21798a;
                }
                long j11 = j10;
                if ((i10 & 2) != 0) {
                    str = tVar.f21799b;
                }
                String str3 = str;
                if ((i10 & 4) != 0) {
                    validation = tVar.f21800c;
                }
                Validation validation2 = validation;
                if ((i10 & 8) != 0) {
                    str2 = tVar.f21801d;
                }
                String str4 = str2;
                if ((i10 & 16) != 0) {
                    bool = tVar.f21802e;
                }
                return tVar.copy(j11, str3, validation2, str4, bool);
            }

            public final long component1() {
                return this.f21798a;
            }

            @NotNull
            public final String component2() {
                return this.f21799b;
            }

            @NotNull
            public final Validation component3() {
                return this.f21800c;
            }

            @NotNull
            public final String component4() {
                return this.f21801d;
            }

            public final Boolean component5() {
                return this.f21802e;
            }

            @NotNull
            public final t copy(long j10, @NotNull String origin, @NotNull Validation validation, @NotNull String verifyUrl, Boolean bool) {
                Intrinsics.checkNotNullParameter(origin, "origin");
                Intrinsics.checkNotNullParameter(validation, "validation");
                Intrinsics.checkNotNullParameter(verifyUrl, "verifyUrl");
                return new t(j10, origin, validation, verifyUrl, bool);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof t)) {
                    return false;
                }
                t tVar = (t) obj;
                return this.f21798a == tVar.f21798a && Intrinsics.areEqual(this.f21799b, tVar.f21799b) && this.f21800c == tVar.f21800c && Intrinsics.areEqual(this.f21801d, tVar.f21801d) && Intrinsics.areEqual(this.f21802e, tVar.f21802e);
            }

            public final long getId() {
                return this.f21798a;
            }

            @NotNull
            public final String getOrigin() {
                return this.f21799b;
            }

            @NotNull
            public final Validation getValidation() {
                return this.f21800c;
            }

            @NotNull
            public final String getVerifyUrl() {
                return this.f21801d;
            }

            public int hashCode() {
                int iA = ((((((a2.k.a(this.f21798a) * 31) + this.f21799b.hashCode()) * 31) + this.f21800c.hashCode()) * 31) + this.f21801d.hashCode()) * 31;
                Boolean bool = this.f21802e;
                return iA + (bool == null ? 0 : bool.hashCode());
            }

            public final Boolean isScam() {
                return this.f21802e;
            }

            @NotNull
            public String toString() {
                return "VerifyContext(id=" + this.f21798a + ", origin=" + this.f21799b + ", validation=" + this.f21800c + ", verifyUrl=" + this.f21801d + ", isScam=" + this.f21802e + ")";
            }
        }

        public /* synthetic */ Model(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Model() {
        }
    }

    public static abstract class a {

        /* JADX INFO: renamed from: com.reown.walletkit.client.Wallet$a$a, reason: collision with other inner class name */
        public static final class C0329a extends a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final long f21803a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final List f21804b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0329a(long j10, @NotNull List<Model.Cacao> auths) {
                super(null);
                Intrinsics.checkNotNullParameter(auths, "auths");
                this.f21803a = j10;
                this.f21804b = auths;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ C0329a copy$default(C0329a c0329a, long j10, List list, int i10, Object obj) {
                if ((i10 & 1) != 0) {
                    j10 = c0329a.f21803a;
                }
                if ((i10 & 2) != 0) {
                    list = c0329a.f21804b;
                }
                return c0329a.copy(j10, list);
            }

            public final long component1() {
                return this.f21803a;
            }

            @NotNull
            public final List<Model.Cacao> component2() {
                return this.f21804b;
            }

            @NotNull
            public final C0329a copy(long j10, @NotNull List<Model.Cacao> auths) {
                Intrinsics.checkNotNullParameter(auths, "auths");
                return new C0329a(j10, auths);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C0329a)) {
                    return false;
                }
                C0329a c0329a = (C0329a) obj;
                return this.f21803a == c0329a.f21803a && Intrinsics.areEqual(this.f21804b, c0329a.f21804b);
            }

            @NotNull
            public final List<Model.Cacao> getAuths() {
                return this.f21804b;
            }

            public final long getId() {
                return this.f21803a;
            }

            public int hashCode() {
                return (a2.k.a(this.f21803a) * 31) + this.f21804b.hashCode();
            }

            @NotNull
            public String toString() {
                return "ApproveSessionAuthenticate(id=" + this.f21803a + ", auths=" + this.f21804b + ")";
            }
        }

        public static final class b extends a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final String f21805a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final String f21806b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(@NotNull String topic, @NotNull String encryptedMessage) {
                super(null);
                Intrinsics.checkNotNullParameter(topic, "topic");
                Intrinsics.checkNotNullParameter(encryptedMessage, "encryptedMessage");
                this.f21805a = topic;
                this.f21806b = encryptedMessage;
            }

            public static /* synthetic */ b copy$default(b bVar, String str, String str2, int i10, Object obj) {
                if ((i10 & 1) != 0) {
                    str = bVar.f21805a;
                }
                if ((i10 & 2) != 0) {
                    str2 = bVar.f21806b;
                }
                return bVar.copy(str, str2);
            }

            @NotNull
            public final String component1() {
                return this.f21805a;
            }

            @NotNull
            public final String component2() {
                return this.f21806b;
            }

            @NotNull
            public final b copy(@NotNull String topic, @NotNull String encryptedMessage) {
                Intrinsics.checkNotNullParameter(topic, "topic");
                Intrinsics.checkNotNullParameter(encryptedMessage, "encryptedMessage");
                return new b(topic, encryptedMessage);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof b)) {
                    return false;
                }
                b bVar = (b) obj;
                return Intrinsics.areEqual(this.f21805a, bVar.f21805a) && Intrinsics.areEqual(this.f21806b, bVar.f21806b);
            }

            @NotNull
            public final String getEncryptedMessage() {
                return this.f21806b;
            }

            @NotNull
            public final String getTopic() {
                return this.f21805a;
            }

            public int hashCode() {
                return (this.f21805a.hashCode() * 31) + this.f21806b.hashCode();
            }

            @NotNull
            public String toString() {
                return "DecryptMessage(topic=" + this.f21805a + ", encryptedMessage=" + this.f21806b + ")";
            }
        }

        public static final class c extends a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final Model.i f21807a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final String f21808b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(@NotNull Model.i payloadParams, @NotNull String issuer) {
                super(null);
                Intrinsics.checkNotNullParameter(payloadParams, "payloadParams");
                Intrinsics.checkNotNullParameter(issuer, "issuer");
                this.f21807a = payloadParams;
                this.f21808b = issuer;
            }

            public static /* synthetic */ c copy$default(c cVar, Model.i iVar, String str, int i10, Object obj) {
                if ((i10 & 1) != 0) {
                    iVar = cVar.f21807a;
                }
                if ((i10 & 2) != 0) {
                    str = cVar.f21808b;
                }
                return cVar.copy(iVar, str);
            }

            @NotNull
            public final Model.i component1() {
                return this.f21807a;
            }

            @NotNull
            public final String component2() {
                return this.f21808b;
            }

            @NotNull
            public final c copy(@NotNull Model.i payloadParams, @NotNull String issuer) {
                Intrinsics.checkNotNullParameter(payloadParams, "payloadParams");
                Intrinsics.checkNotNullParameter(issuer, "issuer");
                return new c(payloadParams, issuer);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof c)) {
                    return false;
                }
                c cVar = (c) obj;
                return Intrinsics.areEqual(this.f21807a, cVar.f21807a) && Intrinsics.areEqual(this.f21808b, cVar.f21808b);
            }

            @NotNull
            public final String getIssuer() {
                return this.f21808b;
            }

            @NotNull
            public final Model.i getPayloadParams() {
                return this.f21807a;
            }

            public int hashCode() {
                return (this.f21807a.hashCode() * 31) + this.f21808b.hashCode();
            }

            @NotNull
            public String toString() {
                return "FormatAuthMessage(payloadParams=" + this.f21807a + ", issuer=" + this.f21808b + ")";
            }
        }

        public static final class d extends a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final CoreInterface f21809a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d(@NotNull CoreInterface core) {
                super(null);
                Intrinsics.checkNotNullParameter(core, "core");
                this.f21809a = core;
            }

            public static /* synthetic */ d copy$default(d dVar, CoreInterface coreInterface, int i10, Object obj) {
                if ((i10 & 1) != 0) {
                    coreInterface = dVar.f21809a;
                }
                return dVar.copy(coreInterface);
            }

            @NotNull
            public final CoreInterface component1() {
                return this.f21809a;
            }

            @NotNull
            public final d copy(@NotNull CoreInterface core) {
                Intrinsics.checkNotNullParameter(core, "core");
                return new d(core);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof d) && Intrinsics.areEqual(this.f21809a, ((d) obj).f21809a);
            }

            @NotNull
            public final CoreInterface getCore() {
                return this.f21809a;
            }

            public int hashCode() {
                return this.f21809a.hashCode();
            }

            @NotNull
            public String toString() {
                return "Init(core=" + this.f21809a + ")";
            }
        }

        public static final class e extends a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final String f21810a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public e(@NotNull String uri) {
                super(null);
                Intrinsics.checkNotNullParameter(uri, "uri");
                this.f21810a = uri;
            }

            public static /* synthetic */ e copy$default(e eVar, String str, int i10, Object obj) {
                if ((i10 & 1) != 0) {
                    str = eVar.f21810a;
                }
                return eVar.copy(str);
            }

            @NotNull
            public final String component1() {
                return this.f21810a;
            }

            @NotNull
            public final e copy(@NotNull String uri) {
                Intrinsics.checkNotNullParameter(uri, "uri");
                return new e(uri);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof e) && Intrinsics.areEqual(this.f21810a, ((e) obj).f21810a);
            }

            @NotNull
            public final String getUri() {
                return this.f21810a;
            }

            public int hashCode() {
                return this.f21810a.hashCode();
            }

            @NotNull
            public String toString() {
                return "Pair(uri=" + this.f21810a + ")";
            }
        }

        public static final class f extends a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final String f21811a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final long f21812b;

            public /* synthetic */ f(String str, long j10, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, j10);
            }

            /* JADX INFO: renamed from: copy-HG0u8IE$default, reason: not valid java name */
            public static /* synthetic */ f m4359copyHG0u8IE$default(f fVar, String str, long j10, int i10, Object obj) {
                if ((i10 & 1) != 0) {
                    str = fVar.f21811a;
                }
                if ((i10 & 2) != 0) {
                    j10 = fVar.f21812b;
                }
                return fVar.m4361copyHG0u8IE(str, j10);
            }

            @NotNull
            public final String component1() {
                return this.f21811a;
            }

            /* JADX INFO: renamed from: component2-UwyO8pc, reason: not valid java name */
            public final long m4360component2UwyO8pc() {
                return this.f21812b;
            }

            @NotNull
            /* JADX INFO: renamed from: copy-HG0u8IE, reason: not valid java name */
            public final f m4361copyHG0u8IE(@NotNull String sessionTopic, long j10) {
                Intrinsics.checkNotNullParameter(sessionTopic, "sessionTopic");
                return new f(sessionTopic, j10, null);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof f)) {
                    return false;
                }
                f fVar = (f) obj;
                return Intrinsics.areEqual(this.f21811a, fVar.f21811a) && kotlin.time.e.m5070equalsimpl0(this.f21812b, fVar.f21812b);
            }

            @NotNull
            public final String getSessionTopic() {
                return this.f21811a;
            }

            /* JADX INFO: renamed from: getTimeout-UwyO8pc, reason: not valid java name */
            public final long m4362getTimeoutUwyO8pc() {
                return this.f21812b;
            }

            public int hashCode() {
                return (this.f21811a.hashCode() * 31) + kotlin.time.e.m5083hashCodeimpl(this.f21812b);
            }

            @NotNull
            public String toString() {
                return "Ping(sessionTopic=" + this.f21811a + ", timeout=" + kotlin.time.e.m5100toStringimpl(this.f21812b) + ")";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public f(String sessionTopic, long j10) {
                super(null);
                Intrinsics.checkNotNullParameter(sessionTopic, "sessionTopic");
                this.f21811a = sessionTopic;
                this.f21812b = j10;
            }

            /* JADX WARN: Illegal instructions before constructor call */
            public /* synthetic */ f(String str, long j10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
                if ((i10 & 2) != 0) {
                    e.Companion companion = kotlin.time.e.INSTANCE;
                    j10 = kotlin.time.g.toDuration(30, DurationUnit.SECONDS);
                }
                this(str, j10, null);
            }
        }

        public static final class g extends a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final long f21813a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final String f21814b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public g(long j10, @NotNull String reason) {
                super(null);
                Intrinsics.checkNotNullParameter(reason, "reason");
                this.f21813a = j10;
                this.f21814b = reason;
            }

            public static /* synthetic */ g copy$default(g gVar, long j10, String str, int i10, Object obj) {
                if ((i10 & 1) != 0) {
                    j10 = gVar.f21813a;
                }
                if ((i10 & 2) != 0) {
                    str = gVar.f21814b;
                }
                return gVar.copy(j10, str);
            }

            public final long component1() {
                return this.f21813a;
            }

            @NotNull
            public final String component2() {
                return this.f21814b;
            }

            @NotNull
            public final g copy(long j10, @NotNull String reason) {
                Intrinsics.checkNotNullParameter(reason, "reason");
                return new g(j10, reason);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof g)) {
                    return false;
                }
                g gVar = (g) obj;
                return this.f21813a == gVar.f21813a && Intrinsics.areEqual(this.f21814b, gVar.f21814b);
            }

            public final long getId() {
                return this.f21813a;
            }

            @NotNull
            public final String getReason() {
                return this.f21814b;
            }

            public int hashCode() {
                return (a2.k.a(this.f21813a) * 31) + this.f21814b.hashCode();
            }

            @NotNull
            public String toString() {
                return "RejectSessionAuthenticate(id=" + this.f21813a + ", reason=" + this.f21814b + ")";
            }
        }

        public static final class h extends a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final String f21815a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final Map f21816b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final Map f21817c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final Map f21818d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public final String f21819e;

            public /* synthetic */ h(String str, Map map, Map map2, Map map3, String str2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, map, (i10 & 4) != 0 ? null : map2, (i10 & 8) != 0 ? null : map3, (i10 & 16) != 0 ? null : str2);
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ h copy$default(h hVar, String str, Map map, Map map2, Map map3, String str2, int i10, Object obj) {
                if ((i10 & 1) != 0) {
                    str = hVar.f21815a;
                }
                if ((i10 & 2) != 0) {
                    map = hVar.f21816b;
                }
                if ((i10 & 4) != 0) {
                    map2 = hVar.f21817c;
                }
                if ((i10 & 8) != 0) {
                    map3 = hVar.f21818d;
                }
                if ((i10 & 16) != 0) {
                    str2 = hVar.f21819e;
                }
                String str3 = str2;
                Map map4 = map2;
                return hVar.copy(str, map, map4, map3, str3);
            }

            @NotNull
            public final String component1() {
                return this.f21815a;
            }

            @NotNull
            public final Map<String, Model.h.b> component2() {
                return this.f21816b;
            }

            public final Map<String, String> component3() {
                return this.f21817c;
            }

            public final Map<String, String> component4() {
                return this.f21818d;
            }

            public final String component5() {
                return this.f21819e;
            }

            @NotNull
            public final h copy(@NotNull String proposerPublicKey, @NotNull Map<String, Model.h.b> namespaces, Map<String, String> map, Map<String, String> map2, String str) {
                Intrinsics.checkNotNullParameter(proposerPublicKey, "proposerPublicKey");
                Intrinsics.checkNotNullParameter(namespaces, "namespaces");
                return new h(proposerPublicKey, namespaces, map, map2, str);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof h)) {
                    return false;
                }
                h hVar = (h) obj;
                return Intrinsics.areEqual(this.f21815a, hVar.f21815a) && Intrinsics.areEqual(this.f21816b, hVar.f21816b) && Intrinsics.areEqual(this.f21817c, hVar.f21817c) && Intrinsics.areEqual(this.f21818d, hVar.f21818d) && Intrinsics.areEqual(this.f21819e, hVar.f21819e);
            }

            @NotNull
            public final Map<String, Model.h.b> getNamespaces() {
                return this.f21816b;
            }

            public final Map<String, String> getProperties() {
                return this.f21817c;
            }

            @NotNull
            public final String getProposerPublicKey() {
                return this.f21815a;
            }

            public final String getRelayProtocol() {
                return this.f21819e;
            }

            public final Map<String, String> getScopedProperties() {
                return this.f21818d;
            }

            public int hashCode() {
                int iHashCode = ((this.f21815a.hashCode() * 31) + this.f21816b.hashCode()) * 31;
                Map map = this.f21817c;
                int iHashCode2 = (iHashCode + (map == null ? 0 : map.hashCode())) * 31;
                Map map2 = this.f21818d;
                int iHashCode3 = (iHashCode2 + (map2 == null ? 0 : map2.hashCode())) * 31;
                String str = this.f21819e;
                return iHashCode3 + (str != null ? str.hashCode() : 0);
            }

            @NotNull
            public String toString() {
                return "SessionApprove(proposerPublicKey=" + this.f21815a + ", namespaces=" + this.f21816b + ", properties=" + this.f21817c + ", scopedProperties=" + this.f21818d + ", relayProtocol=" + this.f21819e + ")";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public h(@NotNull String proposerPublicKey, @NotNull Map<String, Model.h.b> namespaces, Map<String, String> map, Map<String, String> map2, String str) {
                super(null);
                Intrinsics.checkNotNullParameter(proposerPublicKey, "proposerPublicKey");
                Intrinsics.checkNotNullParameter(namespaces, "namespaces");
                this.f21815a = proposerPublicKey;
                this.f21816b = namespaces;
                this.f21817c = map;
                this.f21818d = map2;
                this.f21819e = str;
            }
        }

        public static final class i extends a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final String f21820a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public i(@NotNull String sessionTopic) {
                super(null);
                Intrinsics.checkNotNullParameter(sessionTopic, "sessionTopic");
                this.f21820a = sessionTopic;
            }

            public static /* synthetic */ i copy$default(i iVar, String str, int i10, Object obj) {
                if ((i10 & 1) != 0) {
                    str = iVar.f21820a;
                }
                return iVar.copy(str);
            }

            @NotNull
            public final String component1() {
                return this.f21820a;
            }

            @NotNull
            public final i copy(@NotNull String sessionTopic) {
                Intrinsics.checkNotNullParameter(sessionTopic, "sessionTopic");
                return new i(sessionTopic);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof i) && Intrinsics.areEqual(this.f21820a, ((i) obj).f21820a);
            }

            @NotNull
            public final String getSessionTopic() {
                return this.f21820a;
            }

            public int hashCode() {
                return this.f21820a.hashCode();
            }

            @NotNull
            public String toString() {
                return "SessionDisconnect(sessionTopic=" + this.f21820a + ")";
            }
        }

        public static final class j extends a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final String f21821a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final Model.o f21822b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final String f21823c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public j(@NotNull String topic, @NotNull Model.o event, @NotNull String chainId) {
                super(null);
                Intrinsics.checkNotNullParameter(topic, "topic");
                Intrinsics.checkNotNullParameter(event, "event");
                Intrinsics.checkNotNullParameter(chainId, "chainId");
                this.f21821a = topic;
                this.f21822b = event;
                this.f21823c = chainId;
            }

            public static /* synthetic */ j copy$default(j jVar, String str, Model.o oVar, String str2, int i10, Object obj) {
                if ((i10 & 1) != 0) {
                    str = jVar.f21821a;
                }
                if ((i10 & 2) != 0) {
                    oVar = jVar.f21822b;
                }
                if ((i10 & 4) != 0) {
                    str2 = jVar.f21823c;
                }
                return jVar.copy(str, oVar, str2);
            }

            @NotNull
            public final String component1() {
                return this.f21821a;
            }

            @NotNull
            public final Model.o component2() {
                return this.f21822b;
            }

            @NotNull
            public final String component3() {
                return this.f21823c;
            }

            @NotNull
            public final j copy(@NotNull String topic, @NotNull Model.o event, @NotNull String chainId) {
                Intrinsics.checkNotNullParameter(topic, "topic");
                Intrinsics.checkNotNullParameter(event, "event");
                Intrinsics.checkNotNullParameter(chainId, "chainId");
                return new j(topic, event, chainId);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof j)) {
                    return false;
                }
                j jVar = (j) obj;
                return Intrinsics.areEqual(this.f21821a, jVar.f21821a) && Intrinsics.areEqual(this.f21822b, jVar.f21822b) && Intrinsics.areEqual(this.f21823c, jVar.f21823c);
            }

            @NotNull
            public final String getChainId() {
                return this.f21823c;
            }

            @NotNull
            public final Model.o getEvent() {
                return this.f21822b;
            }

            @NotNull
            public final String getTopic() {
                return this.f21821a;
            }

            public int hashCode() {
                return (((this.f21821a.hashCode() * 31) + this.f21822b.hashCode()) * 31) + this.f21823c.hashCode();
            }

            @NotNull
            public String toString() {
                return "SessionEmit(topic=" + this.f21821a + ", event=" + this.f21822b + ", chainId=" + this.f21823c + ")";
            }
        }

        public static final class k extends a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final String f21824a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public k(@NotNull String topic) {
                super(null);
                Intrinsics.checkNotNullParameter(topic, "topic");
                this.f21824a = topic;
            }

            public static /* synthetic */ k copy$default(k kVar, String str, int i10, Object obj) {
                if ((i10 & 1) != 0) {
                    str = kVar.f21824a;
                }
                return kVar.copy(str);
            }

            @NotNull
            public final String component1() {
                return this.f21824a;
            }

            @NotNull
            public final k copy(@NotNull String topic) {
                Intrinsics.checkNotNullParameter(topic, "topic");
                return new k(topic);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof k) && Intrinsics.areEqual(this.f21824a, ((k) obj).f21824a);
            }

            @NotNull
            public final String getTopic() {
                return this.f21824a;
            }

            public int hashCode() {
                return this.f21824a.hashCode();
            }

            @NotNull
            public String toString() {
                return "SessionExtend(topic=" + this.f21824a + ")";
            }
        }

        public static final class l extends a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final String f21825a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final String f21826b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public l(@NotNull String proposerPublicKey, @NotNull String reason) {
                super(null);
                Intrinsics.checkNotNullParameter(proposerPublicKey, "proposerPublicKey");
                Intrinsics.checkNotNullParameter(reason, "reason");
                this.f21825a = proposerPublicKey;
                this.f21826b = reason;
            }

            public static /* synthetic */ l copy$default(l lVar, String str, String str2, int i10, Object obj) {
                if ((i10 & 1) != 0) {
                    str = lVar.f21825a;
                }
                if ((i10 & 2) != 0) {
                    str2 = lVar.f21826b;
                }
                return lVar.copy(str, str2);
            }

            @NotNull
            public final String component1() {
                return this.f21825a;
            }

            @NotNull
            public final String component2() {
                return this.f21826b;
            }

            @NotNull
            public final l copy(@NotNull String proposerPublicKey, @NotNull String reason) {
                Intrinsics.checkNotNullParameter(proposerPublicKey, "proposerPublicKey");
                Intrinsics.checkNotNullParameter(reason, "reason");
                return new l(proposerPublicKey, reason);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof l)) {
                    return false;
                }
                l lVar = (l) obj;
                return Intrinsics.areEqual(this.f21825a, lVar.f21825a) && Intrinsics.areEqual(this.f21826b, lVar.f21826b);
            }

            @NotNull
            public final String getProposerPublicKey() {
                return this.f21825a;
            }

            @NotNull
            public final String getReason() {
                return this.f21826b;
            }

            public int hashCode() {
                return (this.f21825a.hashCode() * 31) + this.f21826b.hashCode();
            }

            @NotNull
            public String toString() {
                return "SessionReject(proposerPublicKey=" + this.f21825a + ", reason=" + this.f21826b + ")";
            }
        }

        public static final class m extends a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final String f21827a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final Model.f f21828b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public m(@NotNull String sessionTopic, @NotNull Model.f jsonRpcResponse) {
                super(null);
                Intrinsics.checkNotNullParameter(sessionTopic, "sessionTopic");
                Intrinsics.checkNotNullParameter(jsonRpcResponse, "jsonRpcResponse");
                this.f21827a = sessionTopic;
                this.f21828b = jsonRpcResponse;
            }

            public static /* synthetic */ m copy$default(m mVar, String str, Model.f fVar, int i10, Object obj) {
                if ((i10 & 1) != 0) {
                    str = mVar.f21827a;
                }
                if ((i10 & 2) != 0) {
                    fVar = mVar.f21828b;
                }
                return mVar.copy(str, fVar);
            }

            @NotNull
            public final String component1() {
                return this.f21827a;
            }

            @NotNull
            public final Model.f component2() {
                return this.f21828b;
            }

            @NotNull
            public final m copy(@NotNull String sessionTopic, @NotNull Model.f jsonRpcResponse) {
                Intrinsics.checkNotNullParameter(sessionTopic, "sessionTopic");
                Intrinsics.checkNotNullParameter(jsonRpcResponse, "jsonRpcResponse");
                return new m(sessionTopic, jsonRpcResponse);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof m)) {
                    return false;
                }
                m mVar = (m) obj;
                return Intrinsics.areEqual(this.f21827a, mVar.f21827a) && Intrinsics.areEqual(this.f21828b, mVar.f21828b);
            }

            @NotNull
            public final Model.f getJsonRpcResponse() {
                return this.f21828b;
            }

            @NotNull
            public final String getSessionTopic() {
                return this.f21827a;
            }

            public int hashCode() {
                return (this.f21827a.hashCode() * 31) + this.f21828b.hashCode();
            }

            @NotNull
            public String toString() {
                return "SessionRequestResponse(sessionTopic=" + this.f21827a + ", jsonRpcResponse=" + this.f21828b + ")";
            }
        }

        public static final class n extends a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final String f21829a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final Map f21830b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public n(@NotNull String sessionTopic, @NotNull Map<String, Model.h.b> namespaces) {
                super(null);
                Intrinsics.checkNotNullParameter(sessionTopic, "sessionTopic");
                Intrinsics.checkNotNullParameter(namespaces, "namespaces");
                this.f21829a = sessionTopic;
                this.f21830b = namespaces;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ n copy$default(n nVar, String str, Map map, int i10, Object obj) {
                if ((i10 & 1) != 0) {
                    str = nVar.f21829a;
                }
                if ((i10 & 2) != 0) {
                    map = nVar.f21830b;
                }
                return nVar.copy(str, map);
            }

            @NotNull
            public final String component1() {
                return this.f21829a;
            }

            @NotNull
            public final Map<String, Model.h.b> component2() {
                return this.f21830b;
            }

            @NotNull
            public final n copy(@NotNull String sessionTopic, @NotNull Map<String, Model.h.b> namespaces) {
                Intrinsics.checkNotNullParameter(sessionTopic, "sessionTopic");
                Intrinsics.checkNotNullParameter(namespaces, "namespaces");
                return new n(sessionTopic, namespaces);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof n)) {
                    return false;
                }
                n nVar = (n) obj;
                return Intrinsics.areEqual(this.f21829a, nVar.f21829a) && Intrinsics.areEqual(this.f21830b, nVar.f21830b);
            }

            @NotNull
            public final Map<String, Model.h.b> getNamespaces() {
                return this.f21830b;
            }

            @NotNull
            public final String getSessionTopic() {
                return this.f21829a;
            }

            public int hashCode() {
                return (this.f21829a.hashCode() * 31) + this.f21830b.hashCode();
            }

            @NotNull
            public String toString() {
                return "SessionUpdate(sessionTopic=" + this.f21829a + ", namespaces=" + this.f21830b + ")";
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    private Wallet() {
    }
}
