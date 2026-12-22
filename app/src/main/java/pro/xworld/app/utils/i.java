package pro.xworld.app.utils;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f41458a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f41459b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f41460c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f41461d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f41462e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f41463f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f41464g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f41465h;

    public i() {
        this(null, null, 0.0f, 0L, 0L, 0L, 0L, 0, 255, null);
    }

    public static /* synthetic */ i copy$default(i iVar, String str, String str2, float f10, long j10, long j11, long j12, long j13, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = iVar.f41458a;
        }
        if ((i11 & 2) != 0) {
            str2 = iVar.f41459b;
        }
        if ((i11 & 4) != 0) {
            f10 = iVar.f41460c;
        }
        if ((i11 & 8) != 0) {
            j10 = iVar.f41461d;
        }
        if ((i11 & 16) != 0) {
            j11 = iVar.f41462e;
        }
        if ((i11 & 32) != 0) {
            j12 = iVar.f41463f;
        }
        if ((i11 & 64) != 0) {
            j13 = iVar.f41464g;
        }
        if ((i11 & 128) != 0) {
            i10 = iVar.f41465h;
        }
        int i12 = i10;
        long j14 = j13;
        long j15 = j12;
        long j16 = j11;
        float f11 = f10;
        return iVar.copy(str, str2, f11, j10, j16, j15, j14, i12);
    }

    @NotNull
    public final String component1() {
        return this.f41458a;
    }

    @NotNull
    public final String component2() {
        return this.f41459b;
    }

    public final float component3() {
        return this.f41460c;
    }

    public final long component4() {
        return this.f41461d;
    }

    public final long component5() {
        return this.f41462e;
    }

    public final long component6() {
        return this.f41463f;
    }

    public final long component7() {
        return this.f41464g;
    }

    public final int component8() {
        return this.f41465h;
    }

    @NotNull
    public final i copy(@NotNull String url, @NotNull String localPath, float f10, long j10, long j11, long j12, long j13, int i10) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(localPath, "localPath");
        return new i(url, localPath, f10, j10, j11, j12, j13, i10);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !Intrinsics.areEqual(i.class, obj.getClass())) {
            return false;
        }
        return Intrinsics.areEqual(this.f41458a, ((i) obj).f41458a);
    }

    public final long getCurrentSize() {
        return this.f41461d;
    }

    @NotNull
    public final String getLocalPath() {
        return this.f41459b;
    }

    public final float getProgress() {
        return this.f41460c;
    }

    public final long getRemainingTime() {
        return this.f41464g;
    }

    public final long getSpeed() {
        return this.f41463f;
    }

    public final int getState() {
        return this.f41465h;
    }

    public final long getTotalSize() {
        return this.f41462e;
    }

    @NotNull
    public final String getUrl() {
        return this.f41458a;
    }

    public int hashCode() {
        return this.f41458a.hashCode();
    }

    public final void setCurrentSize(long j10) {
        this.f41461d = j10;
    }

    public final void setLocalPath(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.f41459b = str;
    }

    public final void setProgress(float f10) {
        this.f41460c = f10;
    }

    public final void setRemainingTime(long j10) {
        this.f41464g = j10;
    }

    public final void setSpeed(long j10) {
        this.f41463f = j10;
    }

    public final void setState(int i10) {
        this.f41465h = i10;
    }

    public final void setTotalSize(long j10) {
        this.f41462e = j10;
    }

    public final void setUrl(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.f41458a = str;
    }

    @NotNull
    public String toString() {
        return "DownloadTask(url=" + this.f41458a + ", localPath=" + this.f41459b + ", progress=" + this.f41460c + ", currentSize=" + this.f41461d + ", totalSize=" + this.f41462e + ", speed=" + this.f41463f + ", remainingTime=" + this.f41464g + ", state=" + this.f41465h + ')';
    }

    public i(@NotNull String url, @NotNull String localPath, float f10, long j10, long j11, long j12, long j13, int i10) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(localPath, "localPath");
        this.f41458a = url;
        this.f41459b = localPath;
        this.f41460c = f10;
        this.f41461d = j10;
        this.f41462e = j11;
        this.f41463f = j12;
        this.f41464g = j13;
        this.f41465h = i10;
    }

    public /* synthetic */ i(String str, String str2, float f10, long j10, long j11, long j12, long j13, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? "" : str, (i11 & 2) != 0 ? "" : str2, (i11 & 4) != 0 ? 0.0f : f10, (i11 & 8) != 0 ? 0L : j10, (i11 & 16) != 0 ? 0L : j11, (i11 & 32) != 0 ? 0L : j12, (i11 & 64) == 0 ? j13 : 0L, (i11 & 128) != 0 ? -1 : i10);
    }
}
