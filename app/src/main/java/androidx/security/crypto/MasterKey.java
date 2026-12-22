package androidx.security.crypto;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Build;
import android.security.keystore.KeyGenParameterSpec;
import androidx.annotation.NonNull;
import com.google.android.gms.stats.CodePackage;
import java.io.IOException;
import java.security.GeneralSecurityException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateException;

/* JADX INFO: loaded from: classes3.dex */
public final class MasterKey {
    public static final int DEFAULT_AES_GCM_MASTER_KEY_SIZE = 256;
    public static final String DEFAULT_MASTER_KEY_ALIAS = "_androidx_security_master_key_";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f15103a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final KeyGenParameterSpec f15104b;

    public enum KeyScheme {
        AES256_GCM
    }

    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f15105a;

        static {
            int[] iArr = new int[KeyScheme.values().length];
            f15105a = iArr;
            try {
                iArr[KeyScheme.AES256_GCM.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    public static class b {
        public static int a(KeyGenParameterSpec keyGenParameterSpec) {
            return keyGenParameterSpec.getUserAuthenticationValidityDurationSeconds();
        }

        public static boolean b(KeyGenParameterSpec keyGenParameterSpec) {
            return keyGenParameterSpec.isUserAuthenticationRequired();
        }
    }

    public static class c {
        public static boolean a(KeyGenParameterSpec keyGenParameterSpec) {
            return keyGenParameterSpec.isStrongBoxBacked();
        }
    }

    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f15106a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public KeyGenParameterSpec f15107b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public KeyScheme f15108c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f15109d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f15110e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f15111f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final Context f15112g;

        public static class a {

            /* JADX INFO: renamed from: androidx.security.crypto.MasterKey$d$a$a, reason: collision with other inner class name */
            public static class C0224a {
                public static void a(KeyGenParameterSpec.Builder builder) {
                    builder.setIsStrongBoxBacked(true);
                }
            }

            public static class b {
                public static void a(KeyGenParameterSpec.Builder builder, int i10, int i11) {
                    builder.setUserAuthenticationParameters(i10, i11);
                }
            }

            public static MasterKey a(d dVar) {
                KeyScheme keyScheme = dVar.f15108c;
                if (keyScheme == null && dVar.f15107b == null) {
                    throw new IllegalArgumentException("build() called before setKeyGenParameterSpec or setKeyScheme.");
                }
                if (keyScheme == KeyScheme.AES256_GCM) {
                    KeyGenParameterSpec.Builder keySize = new KeyGenParameterSpec.Builder(dVar.f15106a, 3).setBlockModes(CodePackage.GCM).setEncryptionPaddings("NoPadding").setKeySize(256);
                    if (dVar.f15109d) {
                        keySize.setUserAuthenticationRequired(true);
                        if (Build.VERSION.SDK_INT >= 30) {
                            b.a(keySize, dVar.f15110e, 3);
                        } else {
                            keySize.setUserAuthenticationValidityDurationSeconds(dVar.f15110e);
                        }
                    }
                    if (Build.VERSION.SDK_INT >= 28 && dVar.f15111f && dVar.f15112g.getPackageManager().hasSystemFeature("android.hardware.strongbox_keystore")) {
                        C0224a.a(keySize);
                    }
                    dVar.f15107b = keySize.build();
                }
                KeyGenParameterSpec keyGenParameterSpec = dVar.f15107b;
                if (keyGenParameterSpec != null) {
                    return new MasterKey(androidx.security.crypto.c.getOrCreate(keyGenParameterSpec), dVar.f15107b);
                }
                throw new NullPointerException("KeyGenParameterSpec was null after build() check");
            }

            public static String b(KeyGenParameterSpec keyGenParameterSpec) {
                return keyGenParameterSpec.getKeystoreAlias();
            }
        }

        public d(@NonNull Context context) {
            this(context, MasterKey.DEFAULT_MASTER_KEY_ALIAS);
        }

        @NonNull
        public MasterKey build() throws GeneralSecurityException, IOException {
            return a.a(this);
        }

        @NonNull
        public d setKeyGenParameterSpec(@NonNull KeyGenParameterSpec keyGenParameterSpec) {
            if (this.f15108c != null) {
                throw new IllegalArgumentException("KeyGenParamSpec set after setting a KeyScheme");
            }
            if (this.f15106a.equals(a.b(keyGenParameterSpec))) {
                this.f15107b = keyGenParameterSpec;
                return this;
            }
            throw new IllegalArgumentException("KeyGenParamSpec's key alias does not match provided alias (" + this.f15106a + " vs " + a.b(keyGenParameterSpec));
        }

        @NonNull
        public d setKeyScheme(@NonNull KeyScheme keyScheme) {
            if (a.f15105a[keyScheme.ordinal()] == 1) {
                if (this.f15107b != null) {
                    throw new IllegalArgumentException("KeyScheme set after setting a KeyGenParamSpec");
                }
                this.f15108c = keyScheme;
                return this;
            }
            throw new IllegalArgumentException("Unsupported scheme: " + keyScheme);
        }

        @NonNull
        public d setRequestStrongBoxBacked(boolean z10) {
            this.f15111f = z10;
            return this;
        }

        @NonNull
        public d setUserAuthenticationRequired(boolean z10) {
            return setUserAuthenticationRequired(z10, MasterKey.getDefaultAuthenticationValidityDurationSeconds());
        }

        public d(@NonNull Context context, @NonNull String str) {
            this.f15112g = context.getApplicationContext();
            this.f15106a = str;
        }

        @NonNull
        public d setUserAuthenticationRequired(boolean z10, int i10) {
            this.f15109d = z10;
            this.f15110e = i10;
            return this;
        }
    }

    public MasterKey(String str, Object obj) {
        this.f15103a = str;
        this.f15104b = (KeyGenParameterSpec) obj;
    }

    @SuppressLint({"MethodNameUnits"})
    public static int getDefaultAuthenticationValidityDurationSeconds() {
        return 300;
    }

    public String a() {
        return this.f15103a;
    }

    @SuppressLint({"MethodNameUnits"})
    public int getUserAuthenticationValidityDurationSeconds() {
        KeyGenParameterSpec keyGenParameterSpec = this.f15104b;
        if (keyGenParameterSpec == null) {
            return 0;
        }
        return b.a(keyGenParameterSpec);
    }

    public boolean isKeyStoreBacked() {
        try {
            KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
            keyStore.load(null);
            return keyStore.containsAlias(this.f15103a);
        } catch (IOException | KeyStoreException | NoSuchAlgorithmException | CertificateException unused) {
            return false;
        }
    }

    public boolean isStrongBoxBacked() {
        KeyGenParameterSpec keyGenParameterSpec;
        if (Build.VERSION.SDK_INT < 28 || (keyGenParameterSpec = this.f15104b) == null) {
            return false;
        }
        return c.a(keyGenParameterSpec);
    }

    public boolean isUserAuthenticationRequired() {
        KeyGenParameterSpec keyGenParameterSpec = this.f15104b;
        return keyGenParameterSpec != null && b.b(keyGenParameterSpec);
    }

    @NonNull
    public String toString() {
        return "MasterKey{keyAlias=" + this.f15103a + ", isKeyStoreBacked=" + isKeyStoreBacked() + "}";
    }
}
