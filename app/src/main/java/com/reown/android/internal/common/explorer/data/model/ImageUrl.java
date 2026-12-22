package com.reown.android.internal.common.explorer.data.model;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/reown/android/internal/common/explorer/data/model/ImageUrl;", "", "sm", "", "md", "lg", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getSm", "()Ljava/lang/String;", "getMd", "getLg", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ImageUrl {

    @NotNull
    private final String lg;

    @NotNull
    private final String md;

    @NotNull
    private final String sm;

    public ImageUrl(@NotNull String sm2, @NotNull String md2, @NotNull String lg2) {
        Intrinsics.checkNotNullParameter(sm2, "sm");
        Intrinsics.checkNotNullParameter(md2, "md");
        Intrinsics.checkNotNullParameter(lg2, "lg");
        this.sm = sm2;
        this.md = md2;
        this.lg = lg2;
    }

    public static /* synthetic */ ImageUrl copy$default(ImageUrl imageUrl, String str, String str2, String str3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = imageUrl.sm;
        }
        if ((i10 & 2) != 0) {
            str2 = imageUrl.md;
        }
        if ((i10 & 4) != 0) {
            str3 = imageUrl.lg;
        }
        return imageUrl.copy(str, str2, str3);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getSm() {
        return this.sm;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getMd() {
        return this.md;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getLg() {
        return this.lg;
    }

    @NotNull
    public final ImageUrl copy(@NotNull String sm2, @NotNull String md2, @NotNull String lg2) {
        Intrinsics.checkNotNullParameter(sm2, "sm");
        Intrinsics.checkNotNullParameter(md2, "md");
        Intrinsics.checkNotNullParameter(lg2, "lg");
        return new ImageUrl(sm2, md2, lg2);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ImageUrl)) {
            return false;
        }
        ImageUrl imageUrl = (ImageUrl) other;
        return Intrinsics.areEqual(this.sm, imageUrl.sm) && Intrinsics.areEqual(this.md, imageUrl.md) && Intrinsics.areEqual(this.lg, imageUrl.lg);
    }

    @NotNull
    public final String getLg() {
        return this.lg;
    }

    @NotNull
    public final String getMd() {
        return this.md;
    }

    @NotNull
    public final String getSm() {
        return this.sm;
    }

    public int hashCode() {
        return (((this.sm.hashCode() * 31) + this.md.hashCode()) * 31) + this.lg.hashCode();
    }

    @NotNull
    public String toString() {
        return "ImageUrl(sm=" + this.sm + ", md=" + this.md + ", lg=" + this.lg + ")";
    }
}
