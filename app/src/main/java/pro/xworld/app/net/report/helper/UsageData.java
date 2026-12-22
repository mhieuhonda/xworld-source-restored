package pro.xworld.app.net.report.helper;

import a2.k;
import androidx.annotation.Keep;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.sudcompress.archivers.zip.UnixStat;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b)\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001Ba\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\f\u001a\u00020\u0007\u0012\b\b\u0002\u0010\r\u001a\u00020\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\t\u0010+\u001a\u00020\u0007HÆ\u0003J\t\u0010,\u001a\u00020\tHÆ\u0003J\t\u0010-\u001a\u00020\u0003HÆ\u0003J\t\u0010.\u001a\u00020\u0007HÆ\u0003J\t\u0010/\u001a\u00020\u0007HÆ\u0003J\t\u00100\u001a\u00020\u0007HÆ\u0003Jc\u00101\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00072\b\b\u0002\u0010\f\u001a\u00020\u00072\b\b\u0002\u0010\r\u001a\u00020\u0007HÆ\u0001J\u0013\u00102\u001a\u0002032\b\u00104\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00105\u001a\u00020\tHÖ\u0001J\t\u00106\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0011\"\u0004\b\u0015\u0010\u0013R\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0011\"\u0004\b\u0017\u0010\u0013R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001a\u0010\n\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0011\"\u0004\b!\u0010\u0013R\u001a\u0010\u000b\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u0019\"\u0004\b#\u0010\u001bR\u001a\u0010\f\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u0019\"\u0004\b%\u0010\u001bR\u001a\u0010\r\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u0019\"\u0004\b'\u0010\u001b¨\u00067"}, d2 = {"Lpro/xworld/app/net/report/helper/UsageData;", "", "package_name", "", "beg_time", "end_time", "foreground_time", "", "launched_count", "", "last_time_used", "luts", "beg_utc", "end_utc", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JILjava/lang/String;JJJ)V", "getPackage_name", "()Ljava/lang/String;", "setPackage_name", "(Ljava/lang/String;)V", "getBeg_time", "setBeg_time", "getEnd_time", "setEnd_time", "getForeground_time", "()J", "setForeground_time", "(J)V", "getLaunched_count", "()I", "setLaunched_count", "(I)V", "getLast_time_used", "setLast_time_used", "getLuts", "setLuts", "getBeg_utc", "setBeg_utc", "getEnd_utc", "setEnd_utc", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "toString", "net_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class UsageData {

    @NotNull
    private String beg_time;
    private long beg_utc;

    @NotNull
    private String end_time;
    private long end_utc;
    private long foreground_time;

    @NotNull
    private String last_time_used;
    private int launched_count;
    private long luts;

    @NotNull
    private String package_name;

    public UsageData() {
        this(null, null, null, 0L, 0, null, 0L, 0L, 0L, UnixStat.DEFAULT_LINK_PERM, null);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPackage_name() {
        return this.package_name;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getBeg_time() {
        return this.beg_time;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getEnd_time() {
        return this.end_time;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final long getForeground_time() {
        return this.foreground_time;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getLaunched_count() {
        return this.launched_count;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getLast_time_used() {
        return this.last_time_used;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final long getLuts() {
        return this.luts;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final long getBeg_utc() {
        return this.beg_utc;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final long getEnd_utc() {
        return this.end_utc;
    }

    @NotNull
    public final UsageData copy(@NotNull String package_name, @NotNull String beg_time, @NotNull String end_time, long foreground_time, int launched_count, @NotNull String last_time_used, long luts, long beg_utc, long end_utc) {
        Intrinsics.checkNotNullParameter(package_name, "package_name");
        Intrinsics.checkNotNullParameter(beg_time, "beg_time");
        Intrinsics.checkNotNullParameter(end_time, "end_time");
        Intrinsics.checkNotNullParameter(last_time_used, "last_time_used");
        return new UsageData(package_name, beg_time, end_time, foreground_time, launched_count, last_time_used, luts, beg_utc, end_utc);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UsageData)) {
            return false;
        }
        UsageData usageData = (UsageData) other;
        return Intrinsics.areEqual(this.package_name, usageData.package_name) && Intrinsics.areEqual(this.beg_time, usageData.beg_time) && Intrinsics.areEqual(this.end_time, usageData.end_time) && this.foreground_time == usageData.foreground_time && this.launched_count == usageData.launched_count && Intrinsics.areEqual(this.last_time_used, usageData.last_time_used) && this.luts == usageData.luts && this.beg_utc == usageData.beg_utc && this.end_utc == usageData.end_utc;
    }

    @NotNull
    public final String getBeg_time() {
        return this.beg_time;
    }

    public final long getBeg_utc() {
        return this.beg_utc;
    }

    @NotNull
    public final String getEnd_time() {
        return this.end_time;
    }

    public final long getEnd_utc() {
        return this.end_utc;
    }

    public final long getForeground_time() {
        return this.foreground_time;
    }

    @NotNull
    public final String getLast_time_used() {
        return this.last_time_used;
    }

    public final int getLaunched_count() {
        return this.launched_count;
    }

    public final long getLuts() {
        return this.luts;
    }

    @NotNull
    public final String getPackage_name() {
        return this.package_name;
    }

    public int hashCode() {
        return (((((((((((((((this.package_name.hashCode() * 31) + this.beg_time.hashCode()) * 31) + this.end_time.hashCode()) * 31) + k.a(this.foreground_time)) * 31) + this.launched_count) * 31) + this.last_time_used.hashCode()) * 31) + k.a(this.luts)) * 31) + k.a(this.beg_utc)) * 31) + k.a(this.end_utc);
    }

    public final void setBeg_time(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.beg_time = str;
    }

    public final void setBeg_utc(long j10) {
        this.beg_utc = j10;
    }

    public final void setEnd_time(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.end_time = str;
    }

    public final void setEnd_utc(long j10) {
        this.end_utc = j10;
    }

    public final void setForeground_time(long j10) {
        this.foreground_time = j10;
    }

    public final void setLast_time_used(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.last_time_used = str;
    }

    public final void setLaunched_count(int i10) {
        this.launched_count = i10;
    }

    public final void setLuts(long j10) {
        this.luts = j10;
    }

    public final void setPackage_name(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.package_name = str;
    }

    @NotNull
    public String toString() {
        return "UsageData(package_name=" + this.package_name + ", beg_time=" + this.beg_time + ", end_time=" + this.end_time + ", foreground_time=" + this.foreground_time + ", launched_count=" + this.launched_count + ", last_time_used=" + this.last_time_used + ", luts=" + this.luts + ", beg_utc=" + this.beg_utc + ", end_utc=" + this.end_utc + ')';
    }

    public UsageData(@NotNull String package_name, @NotNull String beg_time, @NotNull String end_time, long j10, int i10, @NotNull String last_time_used, long j11, long j12, long j13) {
        Intrinsics.checkNotNullParameter(package_name, "package_name");
        Intrinsics.checkNotNullParameter(beg_time, "beg_time");
        Intrinsics.checkNotNullParameter(end_time, "end_time");
        Intrinsics.checkNotNullParameter(last_time_used, "last_time_used");
        this.package_name = package_name;
        this.beg_time = beg_time;
        this.end_time = end_time;
        this.foreground_time = j10;
        this.launched_count = i10;
        this.last_time_used = last_time_used;
        this.luts = j11;
        this.beg_utc = j12;
        this.end_utc = j13;
    }

    public /* synthetic */ UsageData(String str, String str2, String str3, long j10, int i10, String str4, long j11, long j12, long j13, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? "" : str, (i11 & 2) != 0 ? "" : str2, (i11 & 4) != 0 ? "" : str3, (i11 & 8) != 0 ? 0L : j10, (i11 & 16) != 0 ? 0 : i10, (i11 & 32) == 0 ? str4 : "", (i11 & 64) != 0 ? 0L : j11, (i11 & 128) != 0 ? 0L : j12, (i11 & 256) != 0 ? 0L : j13);
    }
}
