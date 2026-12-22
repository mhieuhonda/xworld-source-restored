package pro.xworld.app.views.strategy;

import com.bumptech.glide.RequestManager;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RequestManager f42770a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f42771b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f42772c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f42773d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f42774e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f42775f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f42776g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f42777h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f42778i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f42779j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f42780k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f42781l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f42782m;

    public s(@NotNull RequestManager glide, @NotNull String strategy, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19, int i20) {
        Intrinsics.checkNotNullParameter(glide, "glide");
        Intrinsics.checkNotNullParameter(strategy, "strategy");
        this.f42770a = glide;
        this.f42771b = strategy;
        this.f42772c = i10;
        this.f42773d = i11;
        this.f42774e = i12;
        this.f42775f = i13;
        this.f42776g = i14;
        this.f42777h = i15;
        this.f42778i = i16;
        this.f42779j = i17;
        this.f42780k = i18;
        this.f42781l = i19;
        this.f42782m = i20;
    }

    public static /* synthetic */ s copy$default(s sVar, RequestManager requestManager, String str, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19, int i20, int i21, Object obj) {
        if ((i21 & 1) != 0) {
            requestManager = sVar.f42770a;
        }
        return sVar.copy(requestManager, (i21 & 2) != 0 ? sVar.f42771b : str, (i21 & 4) != 0 ? sVar.f42772c : i10, (i21 & 8) != 0 ? sVar.f42773d : i11, (i21 & 16) != 0 ? sVar.f42774e : i12, (i21 & 32) != 0 ? sVar.f42775f : i13, (i21 & 64) != 0 ? sVar.f42776g : i14, (i21 & 128) != 0 ? sVar.f42777h : i15, (i21 & 256) != 0 ? sVar.f42778i : i16, (i21 & 512) != 0 ? sVar.f42779j : i17, (i21 & 1024) != 0 ? sVar.f42780k : i18, (i21 & 2048) != 0 ? sVar.f42781l : i19, (i21 & 4096) != 0 ? sVar.f42782m : i20);
    }

    @NotNull
    public final RequestManager component1() {
        return this.f42770a;
    }

    public final int component10() {
        return this.f42779j;
    }

    public final int component11() {
        return this.f42780k;
    }

    public final int component12() {
        return this.f42781l;
    }

    public final int component13() {
        return this.f42782m;
    }

    @NotNull
    public final String component2() {
        return this.f42771b;
    }

    public final int component3() {
        return this.f42772c;
    }

    public final int component4() {
        return this.f42773d;
    }

    public final int component5() {
        return this.f42774e;
    }

    public final int component6() {
        return this.f42775f;
    }

    public final int component7() {
        return this.f42776g;
    }

    public final int component8() {
        return this.f42777h;
    }

    public final int component9() {
        return this.f42778i;
    }

    @NotNull
    public final s copy(@NotNull RequestManager glide, @NotNull String strategy, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19, int i20) {
        Intrinsics.checkNotNullParameter(glide, "glide");
        Intrinsics.checkNotNullParameter(strategy, "strategy");
        return new s(glide, strategy, i10, i11, i12, i13, i14, i15, i16, i17, i18, i19, i20);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s)) {
            return false;
        }
        s sVar = (s) obj;
        return Intrinsics.areEqual(this.f42770a, sVar.f42770a) && Intrinsics.areEqual(this.f42771b, sVar.f42771b) && this.f42772c == sVar.f42772c && this.f42773d == sVar.f42773d && this.f42774e == sVar.f42774e && this.f42775f == sVar.f42775f && this.f42776g == sVar.f42776g && this.f42777h == sVar.f42777h && this.f42778i == sVar.f42778i && this.f42779j == sVar.f42779j && this.f42780k == sVar.f42780k && this.f42781l == sVar.f42781l && this.f42782m == sVar.f42782m;
    }

    public final int getEndMargin() {
        return this.f42782m;
    }

    @NotNull
    public final RequestManager getGlide() {
        return this.f42770a;
    }

    public final int getMoreWidth() {
        return this.f42781l;
    }

    public final int getMulImgWidth2() {
        return this.f42780k;
    }

    public final int getMulItemHeight() {
        return this.f42779j;
    }

    public final int getMulItemWidth() {
        return this.f42778i;
    }

    public final int getSinImgHeight() {
        return this.f42776g;
    }

    public final int getSinImgRadius() {
        return this.f42774e;
    }

    public final int getSinImgWidth() {
        return this.f42775f;
    }

    public final int getSinImgWidth2() {
        return this.f42777h;
    }

    public final int getSinItemHeight() {
        return this.f42773d;
    }

    public final int getSinItemWidth() {
        return this.f42772c;
    }

    @NotNull
    public final String getStrategy() {
        return this.f42771b;
    }

    public int hashCode() {
        return (((((((((((((((((((((((this.f42770a.hashCode() * 31) + this.f42771b.hashCode()) * 31) + this.f42772c) * 31) + this.f42773d) * 31) + this.f42774e) * 31) + this.f42775f) * 31) + this.f42776g) * 31) + this.f42777h) * 31) + this.f42778i) * 31) + this.f42779j) * 31) + this.f42780k) * 31) + this.f42781l) * 31) + this.f42782m;
    }

    @NotNull
    public String toString() {
        return "RecentlyHolderData(glide=" + this.f42770a + ", strategy=" + this.f42771b + ", sinItemWidth=" + this.f42772c + ", sinItemHeight=" + this.f42773d + ", sinImgRadius=" + this.f42774e + ", sinImgWidth=" + this.f42775f + ", sinImgHeight=" + this.f42776g + ", sinImgWidth2=" + this.f42777h + ", mulItemWidth=" + this.f42778i + ", mulItemHeight=" + this.f42779j + ", mulImgWidth2=" + this.f42780k + ", moreWidth=" + this.f42781l + ", endMargin=" + this.f42782m + ')';
    }
}
