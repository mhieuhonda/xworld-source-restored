package androidx.activity.result;

import kotlin.jvm.internal.Intrinsics;
import n1.f;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f612c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f614e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f615f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public f.g f610a = f.c.INSTANCE;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f611b = n1.d.Companion.getMaxItems$activity_release();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public f.b f613d = f.b.a.INSTANCE;

    public static final class a {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f618c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f620e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public long f621f;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public f.g f616a = f.c.INSTANCE;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f617b = n1.d.Companion.getMaxItems$activity_release();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public f.b f619d = f.b.a.INSTANCE;

        @NotNull
        public final f build() {
            f fVar = new f();
            fVar.setMediaType$activity_release(this.f616a);
            fVar.setMaxItems$activity_release(this.f617b);
            fVar.setOrderedSelection$activity_release(this.f618c);
            fVar.setDefaultTab$activity_release(this.f619d);
            fVar.setCustomAccentColorApplied$activity_release(this.f620e);
            fVar.setAccentColor$activity_release(this.f621f);
            return fVar;
        }

        @NotNull
        public final a setAccentColor(long j10) {
            this.f621f = j10;
            this.f620e = true;
            return this;
        }

        @NotNull
        public final a setDefaultTab(@NotNull f.b defaultTab) {
            Intrinsics.checkNotNullParameter(defaultTab, "defaultTab");
            this.f619d = defaultTab;
            return this;
        }

        @NotNull
        public final a setMaxItems(int i10) {
            this.f617b = i10;
            return this;
        }

        @NotNull
        public final a setMediaType(@NotNull f.g mediaType) {
            Intrinsics.checkNotNullParameter(mediaType, "mediaType");
            this.f616a = mediaType;
            return this;
        }

        @NotNull
        public final a setOrderedSelection(boolean z10) {
            this.f618c = z10;
            return this;
        }
    }

    public final long getAccentColor() {
        return this.f615f;
    }

    @NotNull
    public final f.b getDefaultTab() {
        return this.f613d;
    }

    public final int getMaxItems() {
        return this.f611b;
    }

    @NotNull
    public final f.g getMediaType() {
        return this.f610a;
    }

    public final boolean isCustomAccentColorApplied() {
        return this.f614e;
    }

    public final boolean isOrderedSelection() {
        return this.f612c;
    }

    public final void setAccentColor$activity_release(long j10) {
        this.f615f = j10;
    }

    public final void setCustomAccentColorApplied$activity_release(boolean z10) {
        this.f614e = z10;
    }

    public final void setDefaultTab$activity_release(@NotNull f.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "<set-?>");
        this.f613d = bVar;
    }

    public final void setMaxItems$activity_release(int i10) {
        this.f611b = i10;
    }

    public final void setMediaType$activity_release(@NotNull f.g gVar) {
        Intrinsics.checkNotNullParameter(gVar, "<set-?>");
        this.f610a = gVar;
    }

    public final void setOrderedSelection$activity_release(boolean z10) {
        this.f612c = z10;
    }
}
