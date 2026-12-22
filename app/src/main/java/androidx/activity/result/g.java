package androidx.activity.result;

import androidx.activity.result.f;
import kotlin.jvm.internal.Intrinsics;
import n1.f;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public abstract class g {
    public static final /* synthetic */ f PickVisualMediaRequest(f.g mediaType) {
        Intrinsics.checkNotNullParameter(mediaType, "mediaType");
        return new f.a().setMediaType(mediaType).build();
    }

    public static /* synthetic */ f PickVisualMediaRequest$default(f.g gVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            gVar = f.c.INSTANCE;
        }
        return PickVisualMediaRequest(gVar);
    }

    public static final /* synthetic */ f PickVisualMediaRequest(f.g mediaType, int i10) {
        Intrinsics.checkNotNullParameter(mediaType, "mediaType");
        return new f.a().setMediaType(mediaType).setMaxItems(i10).build();
    }

    public static /* synthetic */ f PickVisualMediaRequest$default(f.g gVar, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            gVar = f.c.INSTANCE;
        }
        if ((i11 & 2) != 0) {
            i10 = n1.d.Companion.getMaxItems$activity_release();
        }
        return PickVisualMediaRequest(gVar, i10);
    }

    @NotNull
    public static final f PickVisualMediaRequest(@NotNull f.g mediaType, int i10, boolean z10, @NotNull f.b defaultTab) {
        Intrinsics.checkNotNullParameter(mediaType, "mediaType");
        Intrinsics.checkNotNullParameter(defaultTab, "defaultTab");
        return new f.a().setMediaType(mediaType).setMaxItems(i10).setOrderedSelection(z10).setDefaultTab(defaultTab).build();
    }

    public static /* synthetic */ f PickVisualMediaRequest$default(f.g gVar, int i10, boolean z10, f.b bVar, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            gVar = f.c.INSTANCE;
        }
        if ((i11 & 2) != 0) {
            i10 = n1.d.Companion.getMaxItems$activity_release();
        }
        if ((i11 & 4) != 0) {
            z10 = false;
        }
        if ((i11 & 8) != 0) {
            bVar = f.b.a.INSTANCE;
        }
        return PickVisualMediaRequest(gVar, i10, z10, bVar);
    }

    @NotNull
    public static final f PickVisualMediaRequest(long j10, @NotNull f.g mediaType, int i10, boolean z10, @NotNull f.b defaultTab) {
        Intrinsics.checkNotNullParameter(mediaType, "mediaType");
        Intrinsics.checkNotNullParameter(defaultTab, "defaultTab");
        return new f.a().setMediaType(mediaType).setMaxItems(i10).setOrderedSelection(z10).setDefaultTab(defaultTab).setAccentColor(j10).build();
    }

    public static /* synthetic */ f PickVisualMediaRequest$default(long j10, f.g gVar, int i10, boolean z10, f.b bVar, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            gVar = f.c.INSTANCE;
        }
        f.g gVar2 = gVar;
        if ((i11 & 4) != 0) {
            i10 = n1.d.Companion.getMaxItems$activity_release();
        }
        int i12 = i10;
        if ((i11 & 8) != 0) {
            z10 = false;
        }
        boolean z11 = z10;
        if ((i11 & 16) != 0) {
            bVar = f.b.a.INSTANCE;
        }
        return PickVisualMediaRequest(j10, gVar2, i12, z11, bVar);
    }
}
