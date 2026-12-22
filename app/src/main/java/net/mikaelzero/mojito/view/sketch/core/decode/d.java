package net.mikaelzero.mojito.view.sketch.core.decode;

import androidx.annotation.NonNull;
import java.text.DecimalFormat;
import kotlin.jvm.internal.LongCompanionObject;

/* JADX INFO: loaded from: classes7.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile long f33578a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile long f33579b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static DecimalFormat f33580c;

    public synchronized void decodeEnd(long j10, @NonNull String str, String str2) {
        try {
            long jCurrentTimeMillis = System.currentTimeMillis() - j10;
            if (LongCompanionObject.MAX_VALUE - f33578a < 1 || LongCompanionObject.MAX_VALUE - f33579b < jCurrentTimeMillis) {
                f33578a = 0L;
                f33579b = 0L;
            }
            f33578a++;
            f33579b += jCurrentTimeMillis;
            if (f33580c == null) {
                f33580c = new DecimalFormat("#.##");
            }
            nd.e.d(str, "decode use time %dms, average %sms. %s", Long.valueOf(jCurrentTimeMillis), f33580c.format(f33579b / f33578a), str2);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public long decodeStart() {
        return System.currentTimeMillis();
    }
}
