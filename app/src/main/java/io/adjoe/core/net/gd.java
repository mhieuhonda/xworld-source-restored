package io.adjoe.core.net;

import io.adjoe.logger.LogTag;

/* JADX INFO: loaded from: classes6.dex */
public final class gd extends i1 implements Comparable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f26142a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f26143b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f26144c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f26145d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f26146e;

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        int i10 = this.f26142a;
        int i11 = ((gd) obj).f26142a;
        LogTag logTag = io.adjoe.sdk.internal.o.f27854a;
        if (i10 < i11) {
            return -1;
        }
        return i10 == i11 ? 0 : 1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || gd.class != obj.getClass()) {
            return false;
        }
        gd gdVar = (gd) obj;
        if (this.f26142a == gdVar.f26142a && this.f26144c == gdVar.f26144c && this.f26145d == gdVar.f26145d && io.adjoe.sdk.internal.o.a(this.f26143b, gdVar.f26143b)) {
            return io.adjoe.sdk.internal.o.a(this.f26146e, gdVar.f26146e);
        }
        return false;
    }

    public final int hashCode() {
        int i10 = this.f26142a * 31;
        String str = this.f26143b;
        int iHashCode = str != null ? str.hashCode() : 0;
        long j10 = this.f26144c;
        int i11 = (((i10 + iHashCode) * 31) + ((int) (j10 ^ (j10 >>> 32)))) * 31;
        long j11 = this.f26145d;
        int i12 = (i11 + ((int) (j11 ^ (j11 >>> 32)))) * 31;
        String str2 = this.f26146e;
        return i12 + (str2 != null ? str2.hashCode() : 0);
    }
}
