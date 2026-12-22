package yd;

import androidx.annotation.NonNull;
import java.text.DecimalFormat;
import kotlin.jvm.internal.LongCompanionObject;

/* JADX INFO: loaded from: classes7.dex */
public class g {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static g f47931h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f47932a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f47933b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f47934c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f47935d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public StringBuilder f47936e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f47937f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public DecimalFormat f47938g = new DecimalFormat("#.##");

    public static g with() {
        if (f47931h == null) {
            synchronized (g.class) {
                try {
                    if (f47931h == null) {
                        f47931h = new g();
                    }
                } finally {
                }
            }
        }
        return f47931h;
    }

    public void print(@NonNull String str) {
        if (this.f47936e != null) {
            long jCurrentTimeMillis = System.currentTimeMillis() - this.f47932a;
            if (this.f47936e.length() > 0) {
                this.f47936e.append(". ");
            }
            StringBuilder sb2 = this.f47936e;
            sb2.append("useTime=");
            sb2.append(jCurrentTimeMillis);
            sb2.append("ms");
            if (LongCompanionObject.MAX_VALUE - this.f47934c < 1 || LongCompanionObject.MAX_VALUE - this.f47935d < jCurrentTimeMillis) {
                this.f47934c = 0L;
                this.f47935d = 0L;
            }
            this.f47934c++;
            this.f47935d += jCurrentTimeMillis;
            if (nd.e.isLoggable(262146)) {
                nd.e.d(this.f47937f, "%s, average=%sms. %s", this.f47936e.toString(), this.f47938g.format(this.f47935d / this.f47934c), str);
            }
            this.f47936e = null;
        }
    }

    public void record(@NonNull String str) {
        if (this.f47936e != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j10 = jCurrentTimeMillis - this.f47933b;
            this.f47933b = jCurrentTimeMillis;
            if (this.f47936e.length() > 0) {
                this.f47936e.append(", ");
            }
            StringBuilder sb2 = this.f47936e;
            sb2.append(str);
            sb2.append(":");
            sb2.append(j10);
            sb2.append("ms");
        }
    }

    public void start(@NonNull String str) {
        this.f47937f = str;
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.f47932a = jCurrentTimeMillis;
        this.f47933b = jCurrentTimeMillis;
        this.f47936e = new StringBuilder();
    }
}
