package androidx.work;

import android.net.Uri;
import android.os.Build;
import androidx.annotation.NonNull;
import j$.time.Duration;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes3.dex */
public final class b {
    public static final b NONE = new a().build();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public NetworkType f15764a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f15765b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f15766c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f15767d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f15768e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f15769f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f15770g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public c f15771h;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f15772a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f15773b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public NetworkType f15774c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f15775d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f15776e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public long f15777f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public long f15778g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public c f15779h;

        public a() {
            this.f15772a = false;
            this.f15773b = false;
            this.f15774c = NetworkType.NOT_REQUIRED;
            this.f15775d = false;
            this.f15776e = false;
            this.f15777f = -1L;
            this.f15778g = -1L;
            this.f15779h = new c();
        }

        @NonNull
        public a addContentUriTrigger(@NonNull Uri uri, boolean z10) {
            this.f15779h.add(uri, z10);
            return this;
        }

        @NonNull
        public b build() {
            return new b(this);
        }

        @NonNull
        public a setRequiredNetworkType(@NonNull NetworkType networkType) {
            this.f15774c = networkType;
            return this;
        }

        @NonNull
        public a setRequiresBatteryNotLow(boolean z10) {
            this.f15775d = z10;
            return this;
        }

        @NonNull
        public a setRequiresCharging(boolean z10) {
            this.f15772a = z10;
            return this;
        }

        @NonNull
        public a setRequiresDeviceIdle(boolean z10) {
            this.f15773b = z10;
            return this;
        }

        @NonNull
        public a setRequiresStorageNotLow(boolean z10) {
            this.f15776e = z10;
            return this;
        }

        @NonNull
        public a setTriggerContentMaxDelay(long j10, @NonNull TimeUnit timeUnit) {
            this.f15778g = timeUnit.toMillis(j10);
            return this;
        }

        @NonNull
        public a setTriggerContentUpdateDelay(long j10, @NonNull TimeUnit timeUnit) {
            this.f15777f = timeUnit.toMillis(j10);
            return this;
        }

        @NonNull
        public a setTriggerContentMaxDelay(Duration duration) {
            this.f15778g = duration.toMillis();
            return this;
        }

        @NonNull
        public a setTriggerContentUpdateDelay(Duration duration) {
            this.f15777f = duration.toMillis();
            return this;
        }

        public a(@NonNull b bVar) {
            this.f15772a = false;
            this.f15773b = false;
            this.f15774c = NetworkType.NOT_REQUIRED;
            this.f15775d = false;
            this.f15776e = false;
            this.f15777f = -1L;
            this.f15778g = -1L;
            this.f15779h = new c();
            this.f15772a = bVar.requiresCharging();
            int i10 = Build.VERSION.SDK_INT;
            this.f15773b = bVar.requiresDeviceIdle();
            this.f15774c = bVar.getRequiredNetworkType();
            this.f15775d = bVar.requiresBatteryNotLow();
            this.f15776e = bVar.requiresStorageNotLow();
            if (i10 >= 24) {
                this.f15777f = bVar.getTriggerContentUpdateDelay();
                this.f15778g = bVar.getTriggerMaxContentDelay();
                this.f15779h = bVar.getContentUriTriggers();
            }
        }
    }

    public b() {
        this.f15764a = NetworkType.NOT_REQUIRED;
        this.f15769f = -1L;
        this.f15770g = -1L;
        this.f15771h = new c();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || b.class != obj.getClass()) {
            return false;
        }
        b bVar = (b) obj;
        if (this.f15765b == bVar.f15765b && this.f15766c == bVar.f15766c && this.f15767d == bVar.f15767d && this.f15768e == bVar.f15768e && this.f15769f == bVar.f15769f && this.f15770g == bVar.f15770g && this.f15764a == bVar.f15764a) {
            return this.f15771h.equals(bVar.f15771h);
        }
        return false;
    }

    @NonNull
    public c getContentUriTriggers() {
        return this.f15771h;
    }

    @NonNull
    public NetworkType getRequiredNetworkType() {
        return this.f15764a;
    }

    public long getTriggerContentUpdateDelay() {
        return this.f15769f;
    }

    public long getTriggerMaxContentDelay() {
        return this.f15770g;
    }

    public boolean hasContentUriTriggers() {
        return this.f15771h.size() > 0;
    }

    public int hashCode() {
        int iHashCode = ((((((((this.f15764a.hashCode() * 31) + (this.f15765b ? 1 : 0)) * 31) + (this.f15766c ? 1 : 0)) * 31) + (this.f15767d ? 1 : 0)) * 31) + (this.f15768e ? 1 : 0)) * 31;
        long j10 = this.f15769f;
        int i10 = (iHashCode + ((int) (j10 ^ (j10 >>> 32)))) * 31;
        long j11 = this.f15770g;
        return ((i10 + ((int) (j11 ^ (j11 >>> 32)))) * 31) + this.f15771h.hashCode();
    }

    public boolean requiresBatteryNotLow() {
        return this.f15767d;
    }

    public boolean requiresCharging() {
        return this.f15765b;
    }

    public boolean requiresDeviceIdle() {
        return this.f15766c;
    }

    public boolean requiresStorageNotLow() {
        return this.f15768e;
    }

    public void setContentUriTriggers(c cVar) {
        this.f15771h = cVar;
    }

    public void setRequiredNetworkType(@NonNull NetworkType networkType) {
        this.f15764a = networkType;
    }

    public void setRequiresBatteryNotLow(boolean z10) {
        this.f15767d = z10;
    }

    public void setRequiresCharging(boolean z10) {
        this.f15765b = z10;
    }

    public void setRequiresDeviceIdle(boolean z10) {
        this.f15766c = z10;
    }

    public void setRequiresStorageNotLow(boolean z10) {
        this.f15768e = z10;
    }

    public void setTriggerContentUpdateDelay(long j10) {
        this.f15769f = j10;
    }

    public void setTriggerMaxContentDelay(long j10) {
        this.f15770g = j10;
    }

    public b(a aVar) {
        this.f15764a = NetworkType.NOT_REQUIRED;
        this.f15769f = -1L;
        this.f15770g = -1L;
        this.f15771h = new c();
        this.f15765b = aVar.f15772a;
        int i10 = Build.VERSION.SDK_INT;
        this.f15766c = aVar.f15773b;
        this.f15764a = aVar.f15774c;
        this.f15767d = aVar.f15775d;
        this.f15768e = aVar.f15776e;
        if (i10 >= 24) {
            this.f15771h = aVar.f15779h;
            this.f15769f = aVar.f15777f;
            this.f15770g = aVar.f15778g;
        }
    }

    public b(@NonNull b bVar) {
        this.f15764a = NetworkType.NOT_REQUIRED;
        this.f15769f = -1L;
        this.f15770g = -1L;
        this.f15771h = new c();
        this.f15765b = bVar.f15765b;
        this.f15766c = bVar.f15766c;
        this.f15764a = bVar.f15764a;
        this.f15767d = bVar.f15767d;
        this.f15768e = bVar.f15768e;
        this.f15771h = bVar.f15771h;
    }
}
