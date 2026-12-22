package rxhttp.wrapper.utils;

import java.util.concurrent.LinkedBlockingQueue;
import kotlin.collections.p0;

/* JADX INFO: loaded from: classes8.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f45379a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f45380b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Long f45381c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final LinkedBlockingQueue f45382d = new LinkedBlockingQueue(5);

    public n(long j10, long j11) {
        this.f45379a = j10;
        this.f45380b = j11;
    }

    public static /* synthetic */ long updateSpeed$default(n nVar, long j10, long j11, boolean z10, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z10 = false;
        }
        return nVar.updateSpeed(j10, j11, z10);
    }

    public final long a() {
        Long l10 = this.f45381c;
        if (l10 != null) {
            return l10.longValue();
        }
        long jAverageOfLong = (long) p0.averageOfLong(this.f45382d);
        this.f45381c = Long.valueOf(jAverageOfLong);
        return jAverageOfLong;
    }

    public final long updateSpeed(long j10, long j11, boolean z10) {
        long j12 = j11 - this.f45380b;
        if (j12 >= 1000 || z10 || this.f45382d.isEmpty()) {
            if (j12 == 0) {
                j12 = 1;
            }
            long j13 = ((j10 - this.f45379a) * ((long) 1000)) / j12;
            while (!this.f45382d.offer(Long.valueOf(j13))) {
                this.f45382d.poll();
            }
            this.f45381c = null;
            this.f45379a = j10;
            this.f45380b = j11;
        }
        return a();
    }
}
