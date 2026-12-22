package an;

import javax.crypto.Cipher;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public interface g0 {

    @NotNull
    public static final a Companion = a.f453a;
    public static final int ERROR_FAILED = 16;
    public static final int ERROR_HARDWARE_UNAVAILABLE = 1;
    public static final int ERROR_LOCKOUT = 7;
    public static final int ERROR_LOCKOUT_PERMANENT = 9;
    public static final int ERROR_NO_BIOMETRICS = 11;
    public static final int ERROR_NO_DEVICE_CREDENTIAL = 14;
    public static final int ERROR_NO_FINGER_DATA = 17;
    public static final int ERROR_UN_SAFE = 15;
    public static final int ERROR_USER_CANCELED = 10;
    public static final int HARDWARE_AVAILABLE = 0;
    public static final int USER_SETTING = 50;

    public static final class a {
        public static final int ERROR_FAILED = 16;
        public static final int ERROR_HARDWARE_UNAVAILABLE = 1;
        public static final int ERROR_LOCKOUT = 7;
        public static final int ERROR_LOCKOUT_PERMANENT = 9;
        public static final int ERROR_NO_BIOMETRICS = 11;
        public static final int ERROR_NO_DEVICE_CREDENTIAL = 14;
        public static final int ERROR_NO_FINGER_DATA = 17;
        public static final int ERROR_UN_SAFE = 15;
        public static final int ERROR_USER_CANCELED = 10;
        public static final int HARDWARE_AVAILABLE = 0;
        public static final int USER_SETTING = 50;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ a f453a = new a();

        public final boolean isSpecifiedCode(int i10) {
            return i10 == 7 || i10 == 9 || i10 == 10 || i10 == 15 || i10 == 17 || i10 == 50;
        }
    }

    void authenticate(@NotNull Function1<? super Cipher, Unit> function1, @NotNull Function2<? super Integer, ? super String, Unit> function2);

    int checkBiometric();

    boolean getEncrypt();

    String getHint();

    byte[] getIvBytes();

    @NotNull
    String getKeyAlias();

    String getNegative();

    String getSubTitle();

    String getTitle();

    @NotNull
    Cipher loadCipher(boolean z10, @NotNull String str, byte[] bArr);

    void setEncrypt(boolean z10);

    void setHint(String str);

    void setIvBytes(byte[] bArr);

    void setKeyAlias(@NotNull String str);

    void setNegative(String str);

    void setSubTitle(String str);

    void setTitle(String str);

    boolean shouldNexTimeLoad(int i10);

    @NotNull
    String supportBiometric();

    boolean supportBiometric1();
}
