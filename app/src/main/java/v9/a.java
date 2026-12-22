package v9;

import androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat;
import java.security.SecureRandom;
import java.util.Iterator;
import kotlin.collections.w0;
import kotlin.collections.z;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.random.Random;
import kotlin.ranges.IntRange;
import kotlin.ranges.f;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public abstract class a {
    public static final /* synthetic */ String addUserAgent(String str, String sdkVersion) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(sdkVersion, "sdkVersion");
        return str + "&ua=wc-2/kotlin-" + sdkVersion;
    }

    @NotNull
    public static final String bytesToHex(@NotNull byte[] bArr) {
        Intrinsics.checkNotNullParameter(bArr, "<this>");
        StringBuilder sb2 = new StringBuilder(bArr.length * 2);
        Iterator<Integer> it = z.getIndices(bArr).iterator();
        while (it.hasNext()) {
            String hexString = Integer.toHexString(bArr[((w0) it).nextInt()] & 255);
            if (hexString.length() == 1) {
                sb2.append('0');
            }
            sb2.append(hexString);
        }
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public static final int bytesToInt(@NotNull byte[] bArr, int i10) {
        Intrinsics.checkNotNullParameter(bArr, "<this>");
        if (bArr.length > 4) {
            throw new IllegalArgumentException("Byte array size must be less than 5");
        }
        int i11 = 0;
        Iterator<Integer> it = f.until(0, i10).iterator();
        while (it.hasNext()) {
            int iNextInt = ((w0) it).nextInt();
            i11 |= bArr[iNextInt] << (((i10 - 1) - iNextInt) * 8);
        }
        return i11;
    }

    public static final long generateClientToServerId() {
        return (long) ((System.currentTimeMillis() * Math.pow(10.0d, 6.0d)) + ((double) f.random(new IntRange(AndroidComposeViewAccessibilityDelegateCompat.ParcelSafeTextLength, 999999), Random.INSTANCE)));
    }

    public static final long generateId() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        int iRandom = f.random(new IntRange(100, 999), Random.INSTANCE);
        StringBuilder sb2 = new StringBuilder();
        sb2.append(jCurrentTimeMillis);
        sb2.append(iRandom);
        return Long.parseLong(sb2.toString());
    }

    public static final /* synthetic */ String getEmpty(StringCompanionObject stringCompanionObject) {
        Intrinsics.checkNotNullParameter(stringCompanionObject, "<this>");
        return "";
    }

    @NotNull
    public static final byte[] hexToBytes(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        int length = str.length();
        byte[] bArr = new byte[length / 2];
        for (int i10 = 0; i10 < length; i10 += 2) {
            bArr[i10 / 2] = (byte) ((Character.digit(str.charAt(i10), 16) << 4) + Character.digit(str.charAt(i10 + 1), 16));
        }
        return bArr;
    }

    @NotNull
    public static final byte[] randomBytes(int i10) {
        byte[] bArr = new byte[i10];
        new SecureRandom().nextBytes(bArr);
        return bArr;
    }
}
