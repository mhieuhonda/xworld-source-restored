package io.adjoe.logging.dto;

import io.adjoe.foundation.AbstractC1104a0;
import io.adjoe.joshi.JsonClass;
import io.adjoe.utils.Time;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@JsonClass
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lio/adjoe/logging/dto/DiskStorageItem;", "", "foundation_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class DiskStorageItem {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Time f27284a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f27285b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f27286c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f27287d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f27288e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f27289f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f27290g;

    public DiskStorageItem(Time timestamp, int i10, String message, List tags, String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(timestamp, "timestamp");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(tags, "tags");
        this.f27284a = timestamp;
        this.f27285b = i10;
        this.f27286c = message;
        this.f27287d = tags;
        this.f27288e = str;
        this.f27289f = str2;
        this.f27290g = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DiskStorageItem)) {
            return false;
        }
        DiskStorageItem diskStorageItem = (DiskStorageItem) obj;
        return Intrinsics.areEqual(this.f27284a, diskStorageItem.f27284a) && this.f27285b == diskStorageItem.f27285b && Intrinsics.areEqual(this.f27286c, diskStorageItem.f27286c) && Intrinsics.areEqual(this.f27287d, diskStorageItem.f27287d) && Intrinsics.areEqual(this.f27288e, diskStorageItem.f27288e) && Intrinsics.areEqual(this.f27289f, diskStorageItem.f27289f) && Intrinsics.areEqual(this.f27290g, diskStorageItem.f27290g);
    }

    public final int hashCode() {
        int iHashCode = (this.f27287d.hashCode() + AbstractC1104a0.a(this.f27286c, (this.f27285b + (this.f27284a.hashCode() * 31)) * 31, 31)) * 31;
        String str = this.f27288e;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f27289f;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f27290g;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        return "DiskStorageItem(timestamp=" + this.f27284a + ", level=" + this.f27285b + ", message=" + this.f27286c + ", tags=" + this.f27287d + ", data=" + this.f27288e + ", errorMessage=" + this.f27289f + ", errorStackTrace=" + this.f27290g + ')';
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public /* synthetic */ DiskStorageItem(io.adjoe.utils.Time r2, int r3, java.lang.String r4, java.util.List r5, java.lang.String r6, java.lang.String r7, java.lang.String r8, int r9, kotlin.jvm.internal.DefaultConstructorMarker r10) {
        /*
            r1 = this;
            r10 = r9 & 1
            if (r10 == 0) goto L8
            io.adjoe.utils.Time r2 = io.adjoe.utils.TimeKt.now()
        L8:
            r10 = r9 & 8
            if (r10 == 0) goto L10
            java.util.List r5 = kotlin.collections.f0.emptyList()
        L10:
            r10 = r9 & 16
            r0 = 0
            if (r10 == 0) goto L16
            r6 = r0
        L16:
            r10 = r9 & 32
            if (r10 == 0) goto L1b
            r7 = r0
        L1b:
            r9 = r9 & 64
            if (r9 == 0) goto L28
            r10 = r0
            r8 = r6
            r9 = r7
            r6 = r4
            r7 = r5
            r4 = r2
            r5 = r3
            r3 = r1
            goto L30
        L28:
            r10 = r8
            r9 = r7
            r7 = r5
            r8 = r6
            r5 = r3
            r6 = r4
            r3 = r1
            r4 = r2
        L30:
            r3.<init>(r4, r5, r6, r7, r8, r9, r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.adjoe.logging.dto.DiskStorageItem.<init>(io.adjoe.utils.Time, int, java.lang.String, java.util.List, java.lang.String, java.lang.String, java.lang.String, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
