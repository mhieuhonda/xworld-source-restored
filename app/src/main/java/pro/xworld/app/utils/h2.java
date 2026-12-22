package pro.xworld.app.utils;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class h2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f41455a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f41456b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f41457c;

    public h2() {
        this(null, null, 0, 7, null);
    }

    public static /* synthetic */ h2 copy$default(h2 h2Var, String str, String str2, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = h2Var.f41455a;
        }
        if ((i11 & 2) != 0) {
            str2 = h2Var.f41456b;
        }
        if ((i11 & 4) != 0) {
            i10 = h2Var.f41457c;
        }
        return h2Var.copy(str, str2, i10);
    }

    @NotNull
    public final String component1() {
        return this.f41455a;
    }

    @NotNull
    public final String component2() {
        return this.f41456b;
    }

    public final int component3() {
        return this.f41457c;
    }

    @NotNull
    public final h2 copy(@NotNull String gamePid, @NotNull String taskStr, int i10) {
        Intrinsics.checkNotNullParameter(gamePid, "gamePid");
        Intrinsics.checkNotNullParameter(taskStr, "taskStr");
        return new h2(gamePid, taskStr, i10);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h2)) {
            return false;
        }
        h2 h2Var = (h2) obj;
        return Intrinsics.areEqual(this.f41455a, h2Var.f41455a) && Intrinsics.areEqual(this.f41456b, h2Var.f41456b) && this.f41457c == h2Var.f41457c;
    }

    @NotNull
    public final String getGamePid() {
        return this.f41455a;
    }

    public final int getTaskId() {
        return this.f41457c;
    }

    @NotNull
    public final String getTaskStr() {
        return this.f41456b;
    }

    public int hashCode() {
        return (((this.f41455a.hashCode() * 31) + this.f41456b.hashCode()) * 31) + this.f41457c;
    }

    public final void setGamePid(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.f41455a = str;
    }

    public final void setTaskId(int i10) {
        this.f41457c = i10;
    }

    public final void setTaskStr(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.f41456b = str;
    }

    @NotNull
    public String toString() {
        return "TaskData(gamePid=" + this.f41455a + ", taskStr=" + this.f41456b + ", taskId=" + this.f41457c + ')';
    }

    public h2(@NotNull String gamePid, @NotNull String taskStr, int i10) {
        Intrinsics.checkNotNullParameter(gamePid, "gamePid");
        Intrinsics.checkNotNullParameter(taskStr, "taskStr");
        this.f41455a = gamePid;
        this.f41456b = taskStr;
        this.f41457c = i10;
    }

    public /* synthetic */ h2(String str, String str2, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? "" : str, (i11 & 2) != 0 ? "" : str2, (i11 & 4) != 0 ? 0 : i10);
    }
}
