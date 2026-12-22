package io.adjoe.core.net;

/* JADX INFO: loaded from: classes6.dex */
public final class g7 extends i1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f26121a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f26122b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f26123c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f26124d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f26125e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f26126f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f26127g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f26128h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f26129i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f26130j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public String f26131k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public String f26132l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f26133m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public long f26134n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public long f26135o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f26136p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f26137q;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || g7.class != obj.getClass()) {
            return false;
        }
        g7 g7Var = (g7) obj;
        if (this.f26124d == g7Var.f26124d && this.f26125e == g7Var.f26125e && this.f26133m == g7Var.f26133m && this.f26134n == g7Var.f26134n && this.f26121a.equals(g7Var.f26121a) && io.adjoe.sdk.internal.o.a(this.f26126f, g7Var.f26126f)) {
            return io.adjoe.sdk.internal.o.a(this.f26127g, g7Var.f26127g);
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = this.f26121a.hashCode() * 31;
        long j10 = this.f26124d;
        int i10 = (((iHashCode + ((int) (j10 ^ (j10 >>> 32)))) * 31) + (this.f26125e ? 1 : 0)) * 31;
        String str = this.f26126f;
        int iHashCode2 = (i10 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f26127g;
        int iHashCode3 = str2 != null ? str2.hashCode() : 0;
        long j11 = this.f26133m;
        int i11 = (((iHashCode2 + iHashCode3) * 31) + ((int) (j11 ^ (j11 >>> 32)))) * 31;
        long j12 = this.f26134n;
        return i11 + ((int) (j12 ^ (j12 >>> 32)));
    }

    public final String toString() {
        return "PartnerApp{packageName='" + this.f26121a + "', installClicked=" + this.f26124d + ", installed=" + this.f26125e + ", clickUUID='" + this.f26126f + "', viewUUID='" + this.f26127g + "', creativeSetUUID='" + this.f26128h + "', targetingGroupUUID='" + this.f26129i + "', clickURL='" + this.f26130j + "', viewURL='" + this.f26131k + "', campaignUUID='" + this.f26132l + "', usage=" + this.f26133m + ", lastRewardTime=" + this.f26134n + ", postInstallRewardCoins=" + this.f26136p + ", CampaignType=" + this.f26123c + kotlinx.serialization.json.internal.b.END_OBJ;
    }
}
