package okio.internal;

import java.util.GregorianCalendar;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public abstract class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f34349a = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final byte[] f34350b = new byte[0];

    public static final long datePartsToEpochMillis(int i10, int i11, int i12, int i13, int i14, int i15) {
        GregorianCalendar gregorianCalendar = new GregorianCalendar();
        gregorianCalendar.set(14, 0);
        gregorianCalendar.set(i10, i11 - 1, i12, i13, i14, i15);
        return gregorianCalendar.getTime().getTime();
    }

    public static final int getDEFAULT_COMPRESSION() {
        return f34349a;
    }

    @NotNull
    public static final byte[] getEMPTY_BYTE_ARRAY() {
        return f34350b;
    }
}
