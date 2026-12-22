package v8;

import com.reown.foundation.util.jwt.JwtClaims;
import com.reown.foundation.util.jwt.JwtHeader;
import com.squareup.moshi.JsonAdapter;
import com.squareup.moshi.Moshi;
import com.squareup.moshi.kotlin.reflect.KotlinJsonAdapterFactory;
import eg.w;
import eg.x;
import io.ipfs.multibase.Base58;
import io.ipfs.multibase.Multibase;
import io.ipfs.multibase.binary.Base64;
import java.lang.reflect.Type;
import java.net.URI;
import java.nio.charset.Charset;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Triple;
import kotlin.collections.f0;
import kotlin.collections.p;
import kotlin.collections.p0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.l;
import kotlin.m;
import kotlin.text.Charsets;
import kotlin.text.e0;
import kotlin.text.z;
import org.jetbrains.annotations.NotNull;
import q8.b;
import q8.c;

/* JADX INFO: loaded from: classes5.dex */
public abstract /* synthetic */ class a {

    @NotNull
    public static final String DID_DELIMITER = ":";

    @NotNull
    public static final String DID_METHOD_KEY = "key";

    @NotNull
    public static final String DID_METHOD_PKH = "pkh";

    @NotNull
    public static final String DID_METHOD_WEB = "web";

    @NotNull
    public static final String DID_PREFIX = "did";

    @NotNull
    public static final String JWT_DELIMITER = ".";

    @NotNull
    public static final String MULTICODEC_ED25519_HEADER = "K36";

    @NotNull
    public static final String MULTICODEC_X25519_HEADER = "Jxg";

    @NotNull
    public static final String decodeBase64(@NotNull byte[] value) {
        Intrinsics.checkNotNullParameter(value, "value");
        byte[] bArrDecodeBase64 = Base64.decodeBase64(value);
        Intrinsics.checkNotNullExpressionValue(bArrDecodeBase64, "decodeBase64(...)");
        String str = new String(bArrDecodeBase64, Charsets.ISO_8859_1);
        Charset charset = Charsets.UTF_8;
        byte[] bytes = str.getBytes(charset);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        return new String(bytes, charset);
    }

    @NotNull
    public static final String decodeDidPkh(@NotNull String didPkh) {
        Intrinsics.checkNotNullParameter(didPkh, "didPkh");
        return p0.joinToString$default(p0.takeLast(e0.split$default((CharSequence) didPkh, new String[]{":"}, false, 0, 6, (Object) null), 3), ":", null, null, 0, null, null, 62, null);
    }

    @NotNull
    public static final String decodeDidWeb(@NotNull String didWeb) {
        Intrinsics.checkNotNullParameter(didWeb, "didWeb");
        return e0.removePrefix(didWeb, (CharSequence) p0.joinToString$default(f0.listOf((Object[]) new String[]{DID_PREFIX, "web"}), ":", null, ":", 0, null, null, 58, null));
    }

    @NotNull
    public static final String decodeEd25519DidKey(@NotNull String didKey) throws Throwable {
        Intrinsics.checkNotNullParameter(didKey, "didKey");
        byte[] bArrDecode = Multibase.decode((String) p0.last(e0.split$default((CharSequence) didKey, new String[]{":"}, false, 0, 6, (Object) null)));
        Intrinsics.checkNotNullExpressionValue(bArrDecode, "decode(...)");
        String strBytesToHex = v9.a.bytesToHex(bArrDecode);
        if (z.startsWith$default(strBytesToHex, "ed01", false, 2, null)) {
            return c.m6002constructorimpl(e0.removePrefix(strBytesToHex, (CharSequence) "ed01"));
        }
        throw new Throwable("Invalid key: " + strBytesToHex);
    }

    public static final /* synthetic */ <C extends JwtClaims> Object decodeJwt(String jwt) {
        Intrinsics.checkNotNullParameter(jwt, "jwt");
        try {
            Result.Companion companion = Result.INSTANCE;
            List listSplit$default = e0.split$default((CharSequence) jwt, new String[]{JWT_DELIMITER}, false, 0, 6, (Object) null);
            if (listSplit$default.size() != 3) {
                throw new Throwable("Unable to split jwt: " + jwt);
            }
            List list = listSplit$default;
            String str = (String) list.get(0);
            String str2 = (String) list.get(1);
            String str3 = (String) list.get(2);
            Charset charset = Charsets.UTF_8;
            byte[] bytes = str2.getBytes(charset);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            String strDecodeBase64 = decodeBase64(bytes);
            byte[] bytes2 = str.getBytes(charset);
            Intrinsics.checkNotNullExpressionValue(bytes2, "getBytes(...)");
            String strDecodeBase642 = decodeBase64(bytes2);
            byte[] bytes3 = str3.getBytes(charset);
            Intrinsics.checkNotNullExpressionValue(bytes3, "getBytes(...)");
            String strDecodeBase643 = decodeBase64(bytes3);
            Moshi moshiBuild = new Moshi.Builder().addLast((JsonAdapter.Factory) new KotlinJsonAdapterFactory()).build();
            Intrinsics.reifiedOperationMarker(4, "C");
            JwtClaims jwtClaims = (JwtClaims) moshiBuild.adapter(JwtClaims.class).fromJson(strDecodeBase64);
            if (jwtClaims == null) {
                throw new Throwable("Invalid claims: " + str2);
            }
            Intrinsics.checkNotNull(jwtClaims);
            JwtHeader jwtHeader = (JwtHeader) moshiBuild.adapter(JwtHeader.class).fromJson(strDecodeBase642);
            if (jwtHeader != null) {
                return Result.m4919constructorimpl(new Triple(jwtHeader, jwtClaims, strDecodeBase643));
            }
            throw new Throwable("Invalid header: " + str);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            return Result.m4919constructorimpl(l.createFailure(th2));
        }
    }

    @NotNull
    public static final String decodeX25519DidKey(@NotNull String didKey) throws Throwable {
        Intrinsics.checkNotNullParameter(didKey, "didKey");
        byte[] bArrDecode = Multibase.decode((String) p0.last(e0.split$default((CharSequence) didKey, new String[]{":"}, false, 0, 6, (Object) null)));
        Intrinsics.checkNotNullExpressionValue(bArrDecode, "decode(...)");
        String strBytesToHex = v9.a.bytesToHex(bArrDecode);
        if (z.startsWith$default(strBytesToHex, "ec01", false, 2, null)) {
            return c.m6002constructorimpl(e0.removePrefix(strBytesToHex, (CharSequence) "ec01"));
        }
        throw new Throwable("Invalid key: " + strBytesToHex);
    }

    @NotNull
    public static final String encodeBase64(@NotNull byte[] bytes) {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        byte[] bArrEncodeBase64URLSafe = Base64.encodeBase64URLSafe(bytes);
        Intrinsics.checkNotNullExpressionValue(bArrEncodeBase64URLSafe, "encodeBase64URLSafe(...)");
        return new String(bArrEncodeBase64URLSafe, Charsets.UTF_8);
    }

    @NotNull
    public static final String encodeData(@NotNull String encodedHeader, @NotNull JwtClaims claims) {
        Intrinsics.checkNotNullParameter(encodedHeader, "encodedHeader");
        Intrinsics.checkNotNullParameter(claims, "claims");
        return p0.joinToString$default(f0.listOf((Object[]) new String[]{encodedHeader, encodeJSON(claims)}), JWT_DELIMITER, null, null, 0, null, null, 62, null);
    }

    @NotNull
    public static final String encodeDidPkh(@NotNull String caip10Account) {
        Intrinsics.checkNotNullParameter(caip10Account, "caip10Account");
        return p0.joinToString$default(f0.listOf((Object[]) new String[]{DID_PREFIX, DID_METHOD_PKH, caip10Account}), ":", null, null, 0, null, null, 62, null);
    }

    @NotNull
    public static final String encodeDidWeb(@NotNull String appDomain) {
        Intrinsics.checkNotNullParameter(appDomain, "appDomain");
        return p0.joinToString$default(f0.listOf((Object[]) new String[]{DID_PREFIX, "web", new URI(appDomain).getHost()}), ":", null, null, 0, null, null, 62, null);
    }

    @NotNull
    public static final String encodeEd25519DidKey(@NotNull byte[] publicKey) {
        Intrinsics.checkNotNullParameter(publicKey, "publicKey");
        byte[] bArrDecode = Base58.decode(MULTICODEC_ED25519_HEADER);
        Intrinsics.checkNotNullExpressionValue(bArrDecode, "decode(...)");
        return p0.joinToString$default(f0.listOf((Object[]) new String[]{DID_PREFIX, DID_METHOD_KEY, Multibase.encode(Multibase.Base.Base58BTC, p.plus(bArrDecode, publicKey))}), ":", null, null, 0, null, null, 62, null);
    }

    @NotNull
    public static final <T> String encodeJSON(T t10) {
        Moshi moshiBuild = new Moshi.Builder().addLast((JsonAdapter.Factory) new KotlinJsonAdapterFactory()).build();
        Intrinsics.checkNotNull(t10);
        String json = moshiBuild.adapter((Type) t10.getClass()).toJson(t10);
        Intrinsics.checkNotNull(json);
        byte[] bytes = json.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        return encodeBase64(bytes);
    }

    @NotNull
    public static final String encodeJWT(@NotNull String encodedHeader, @NotNull JwtClaims claims, @NotNull byte[] signature) {
        Intrinsics.checkNotNullParameter(encodedHeader, "encodedHeader");
        Intrinsics.checkNotNullParameter(claims, "claims");
        Intrinsics.checkNotNullParameter(signature, "signature");
        return p0.joinToString$default(f0.listOf((Object[]) new String[]{encodedHeader, encodeJSON(claims), encodeBase64(signature)}), JWT_DELIMITER, null, null, 0, null, null, 62, null);
    }

    @NotNull
    public static final String encodeX25519DidKey(@NotNull byte[] publicKey) {
        Intrinsics.checkNotNullParameter(publicKey, "publicKey");
        byte[] bArrDecode = Base58.decode(MULTICODEC_X25519_HEADER);
        Intrinsics.checkNotNullExpressionValue(bArrDecode, "decode(...)");
        return p0.joinToString$default(f0.listOf((Object[]) new String[]{DID_PREFIX, DID_METHOD_KEY, Multibase.encode(Multibase.Base.Base58BTC, p.plus(bArrDecode, publicKey))}), ":", null, null, 0, null, null, 62, null);
    }

    @NotNull
    public static final String extractData(@NotNull String jwt) throws Throwable {
        Intrinsics.checkNotNullParameter(jwt, "jwt");
        List listSplit$default = e0.split$default((CharSequence) jwt, new String[]{JWT_DELIMITER}, false, 0, 6, (Object) null);
        if (listSplit$default.size() == 3) {
            return p0.joinToString$default(f0.listOf((Object[]) new String[]{(String) listSplit$default.get(0), (String) listSplit$default.get(1)}), JWT_DELIMITER, null, null, 0, null, null, 62, null);
        }
        throw new Throwable("Unable to split jwt: " + jwt);
    }

    @NotNull
    public static final Pair<Long, Long> jwtIatAndExp(@NotNull TimeUnit timeunit, long j10, @NotNull TimeUnit expiryTimeUnit, long j11) {
        Intrinsics.checkNotNullParameter(timeunit, "timeunit");
        Intrinsics.checkNotNullParameter(expiryTimeUnit, "expiryTimeUnit");
        long jConvert = timeunit.convert(j11, TimeUnit.MILLISECONDS);
        return m.to(Long.valueOf(jConvert), Long.valueOf(timeunit.convert(j10, expiryTimeUnit) + jConvert));
    }

    public static /* synthetic */ Pair jwtIatAndExp$default(TimeUnit timeUnit, long j10, TimeUnit timeUnit2, long j11, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            j11 = System.currentTimeMillis();
        }
        return jwtIatAndExp(timeUnit, j10, timeUnit2, j11);
    }

    @NotNull
    /* JADX INFO: renamed from: signJwt-FH9GnLg, reason: not valid java name */
    public static final Object m6803signJwtFH9GnLg(@NotNull String privateKey, @NotNull byte[] data) {
        Intrinsics.checkNotNullParameter(privateKey, "privateKey");
        Intrinsics.checkNotNullParameter(data, "data");
        try {
            Result.Companion companion = Result.INSTANCE;
            w wVar = new w(b.m5997getKeyAsBytesimpl(privateKey));
            hg.c cVar = new hg.c();
            cVar.init(true, wVar);
            cVar.update(data, 0, data.length);
            return Result.m4919constructorimpl(cVar.generateSignature());
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            return Result.m4919constructorimpl(l.createFailure(th2));
        }
    }

    @NotNull
    /* JADX INFO: renamed from: verifySignature-dKHZaD0, reason: not valid java name */
    public static final Object m6804verifySignaturedKHZaD0(@NotNull String publicKey, @NotNull byte[] data, @NotNull String signature) {
        Intrinsics.checkNotNullParameter(publicKey, "publicKey");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(signature, "signature");
        try {
            Result.Companion companion = Result.INSTANCE;
            x xVar = new x(c.m6005getKeyAsBytesimpl(publicKey));
            hg.c cVar = new hg.c();
            cVar.init(false, xVar);
            cVar.update(data, 0, data.length);
            byte[] bytes = signature.getBytes(Charsets.ISO_8859_1);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            return Result.m4919constructorimpl(Boolean.valueOf(cVar.verifySignature(bytes)));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            return Result.m4919constructorimpl(l.createFailure(th2));
        }
    }
}
