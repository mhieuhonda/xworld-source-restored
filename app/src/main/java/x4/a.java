package x4;

import android.content.Context;
import android.hardware.fingerprint.FingerprintManager;
import android.os.Build;
import android.os.CancellationSignal;
import android.os.Handler;
import androidx.annotation.NonNull;
import java.security.Signature;
import javax.crypto.Cipher;
import javax.crypto.Mac;

/* JADX INFO: loaded from: classes3.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f47710a;

    /* JADX INFO: renamed from: x4.a$a, reason: collision with other inner class name */
    public class C0708a extends FingerprintManager.AuthenticationCallback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ c f47711a;

        public C0708a(c cVar) {
            this.f47711a = cVar;
        }

        @Override // android.hardware.fingerprint.FingerprintManager.AuthenticationCallback
        public void onAuthenticationError(int i10, CharSequence charSequence) {
            this.f47711a.onAuthenticationError(i10, charSequence);
        }

        @Override // android.hardware.fingerprint.FingerprintManager.AuthenticationCallback
        public void onAuthenticationFailed() {
            this.f47711a.onAuthenticationFailed();
        }

        @Override // android.hardware.fingerprint.FingerprintManager.AuthenticationCallback
        public void onAuthenticationHelp(int i10, CharSequence charSequence) {
            this.f47711a.onAuthenticationHelp(i10, charSequence);
        }

        @Override // android.hardware.fingerprint.FingerprintManager.AuthenticationCallback
        public void onAuthenticationSucceeded(FingerprintManager.AuthenticationResult authenticationResult) {
            this.f47711a.onAuthenticationSucceeded(new d(a.b(b.b(authenticationResult))));
        }
    }

    public static class b {
        public static void a(Object obj, Object obj2, CancellationSignal cancellationSignal, int i10, Object obj3, Handler handler) {
            ((FingerprintManager) obj).authenticate((FingerprintManager.CryptoObject) obj2, cancellationSignal, i10, (FingerprintManager.AuthenticationCallback) obj3, handler);
        }

        public static FingerprintManager.CryptoObject b(Object obj) {
            return ((FingerprintManager.AuthenticationResult) obj).getCryptoObject();
        }

        public static boolean c(Object obj) {
            return ((FingerprintManager) obj).hasEnrolledFingerprints();
        }

        public static boolean d(Object obj) {
            return ((FingerprintManager) obj).isHardwareDetected();
        }

        public static FingerprintManager getFingerprintManagerOrNull(Context context) {
            int i10 = Build.VERSION.SDK_INT;
            if (i10 == 23) {
                return (FingerprintManager) context.getSystemService(FingerprintManager.class);
            }
            if (i10 <= 23 || !context.getPackageManager().hasSystemFeature("android.hardware.fingerprint")) {
                return null;
            }
            return (FingerprintManager) context.getSystemService(FingerprintManager.class);
        }

        public static e unwrapCryptoObject(Object obj) {
            FingerprintManager.CryptoObject cryptoObject = (FingerprintManager.CryptoObject) obj;
            if (cryptoObject == null) {
                return null;
            }
            if (cryptoObject.getCipher() != null) {
                return new e(cryptoObject.getCipher());
            }
            if (cryptoObject.getSignature() != null) {
                return new e(cryptoObject.getSignature());
            }
            if (cryptoObject.getMac() != null) {
                return new e(cryptoObject.getMac());
            }
            return null;
        }

        public static FingerprintManager.CryptoObject wrapCryptoObject(e eVar) {
            if (eVar == null) {
                return null;
            }
            if (eVar.getCipher() != null) {
                return new FingerprintManager.CryptoObject(eVar.getCipher());
            }
            if (eVar.getSignature() != null) {
                return new FingerprintManager.CryptoObject(eVar.getSignature());
            }
            if (eVar.getMac() != null) {
                return new FingerprintManager.CryptoObject(eVar.getMac());
            }
            return null;
        }
    }

    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final e f47712a;

        public d(@NonNull e eVar) {
            this.f47712a = eVar;
        }

        @NonNull
        public e getCryptoObject() {
            return this.f47712a;
        }
    }

    public a(Context context) {
        this.f47710a = context;
    }

    public static FingerprintManager a(Context context) {
        return b.getFingerprintManagerOrNull(context);
    }

    public static e b(FingerprintManager.CryptoObject cryptoObject) {
        return b.unwrapCryptoObject(cryptoObject);
    }

    public static FingerprintManager.AuthenticationCallback c(c cVar) {
        return new C0708a(cVar);
    }

    public static FingerprintManager.CryptoObject d(e eVar) {
        return b.wrapCryptoObject(eVar);
    }

    @NonNull
    public static a from(@NonNull Context context) {
        return new a(context);
    }

    @Deprecated
    public void authenticate(e eVar, int i10, androidx.core.os.e eVar2, @NonNull c cVar, Handler handler) {
        authenticate(eVar, i10, eVar2 != null ? (CancellationSignal) eVar2.getCancellationSignalObject() : null, cVar, handler);
    }

    public boolean hasEnrolledFingerprints() {
        FingerprintManager fingerprintManagerA = a(this.f47710a);
        return fingerprintManagerA != null && b.c(fingerprintManagerA);
    }

    public boolean isHardwareDetected() {
        FingerprintManager fingerprintManagerA = a(this.f47710a);
        return fingerprintManagerA != null && b.d(fingerprintManagerA);
    }

    public void authenticate(e eVar, int i10, CancellationSignal cancellationSignal, @NonNull c cVar, Handler handler) {
        FingerprintManager fingerprintManagerA = a(this.f47710a);
        if (fingerprintManagerA != null) {
            b.a(fingerprintManagerA, d(eVar), cancellationSignal, i10, c(cVar), handler);
        }
    }

    public static class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Signature f47713a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Cipher f47714b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Mac f47715c;

        public e(@NonNull Signature signature) {
            this.f47713a = signature;
            this.f47714b = null;
            this.f47715c = null;
        }

        public Cipher getCipher() {
            return this.f47714b;
        }

        public Mac getMac() {
            return this.f47715c;
        }

        public Signature getSignature() {
            return this.f47713a;
        }

        public e(@NonNull Cipher cipher) {
            this.f47714b = cipher;
            this.f47713a = null;
            this.f47715c = null;
        }

        public e(@NonNull Mac mac) {
            this.f47715c = mac;
            this.f47714b = null;
            this.f47713a = null;
        }
    }

    public static abstract class c {
        public void onAuthenticationFailed() {
        }

        public void onAuthenticationSucceeded(@NonNull d dVar) {
        }

        public void onAuthenticationError(int i10, @NonNull CharSequence charSequence) {
        }

        public void onAuthenticationHelp(int i10, @NonNull CharSequence charSequence) {
        }
    }
}
