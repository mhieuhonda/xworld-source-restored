package qa;

import android.util.Base64;
import com.vk.id.internal.log.d;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.pqc.crypto.xmss.n;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ta.a f43446a;

    @NotNull
    public static final C0636a Companion = new C0636a(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: qa.a$a, reason: collision with other inner class name */
    public static final class C0636a {
        public /* synthetic */ C0636a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C0636a() {
        }
    }

    public a() {
        d dVar = d.INSTANCE;
        String simpleName = a.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        this.f43446a = dVar.createLoggerForTag$vkid_release(simpleName);
    }

    @NotNull
    public final String deriveCodeVerifierChallenge(@NotNull String codeVerifier) {
        Intrinsics.checkNotNullParameter(codeVerifier, "codeVerifier");
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(n.SHA_256);
            Charset charsetForName = Charset.forName("ISO_8859_1");
            Intrinsics.checkNotNullExpressionValue(charsetForName, "forName(...)");
            byte[] bytes = codeVerifier.getBytes(charsetForName);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            messageDigest.update(bytes);
            String strEncodeToString = Base64.encodeToString(messageDigest.digest(), 11);
            Intrinsics.checkNotNull(strEncodeToString);
            return strEncodeToString;
        } catch (UnsupportedEncodingException e10) {
            this.f43446a.error("Can't encode codeVerifier", e10);
            throw new IllegalStateException("ISO_8859_1 encoding not supported", e10);
        } catch (NoSuchAlgorithmException e11) {
            this.f43446a.error("SHA-256 algorithm not available", e11);
            return codeVerifier;
        }
    }

    @NotNull
    public final String generateRandomCodeVerifier(@NotNull SecureRandom entropySource) {
        Intrinsics.checkNotNullParameter(entropySource, "entropySource");
        byte[] bArr = new byte[32];
        entropySource.nextBytes(bArr);
        String strEncodeToString = Base64.encodeToString(bArr, 11);
        Intrinsics.checkNotNullExpressionValue(strEncodeToString, "encodeToString(...)");
        return strEncodeToString;
    }
}
