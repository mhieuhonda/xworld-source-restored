package androidx.work;

import android.app.Notification;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes3.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f15786a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f15787b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Notification f15788c;

    public e(int i10, @NonNull Notification notification) {
        this(i10, notification, 0);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || e.class != obj.getClass()) {
            return false;
        }
        e eVar = (e) obj;
        if (this.f15786a == eVar.f15786a && this.f15787b == eVar.f15787b) {
            return this.f15788c.equals(eVar.f15788c);
        }
        return false;
    }

    public int getForegroundServiceType() {
        return this.f15787b;
    }

    @NonNull
    public Notification getNotification() {
        return this.f15788c;
    }

    public int getNotificationId() {
        return this.f15786a;
    }

    public int hashCode() {
        return (((this.f15786a * 31) + this.f15787b) * 31) + this.f15788c.hashCode();
    }

    public String toString() {
        return "ForegroundInfo{mNotificationId=" + this.f15786a + ", mForegroundServiceType=" + this.f15787b + ", mNotification=" + this.f15788c + kotlinx.serialization.json.internal.b.END_OBJ;
    }

    public e(int i10, @NonNull Notification notification, int i11) {
        this.f15786a = i10;
        this.f15788c = notification;
        this.f15787b = i11;
    }
}
