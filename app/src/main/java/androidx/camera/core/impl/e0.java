package androidx.camera.core.impl;

import android.content.Context;
import android.util.Size;
import androidx.camera.core.InitializationException;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public interface e0 extends j2 {

    public interface a {
        e0 newInstance(Context context, Object obj, Set<String> set) throws InitializationException;
    }

    r3 getSuggestedStreamSpecs(int i10, String str, List<f> list, Map<b4, List<Size>> map, boolean z10, boolean z11, boolean z12, boolean z13);

    @Override // androidx.camera.core.impl.j2
    /* synthetic */ void onCamerasUpdated(List list) throws CameraUpdateException;

    SurfaceConfig transformSurfaceConfig(int i10, String str, int i11, Size size, StreamUseCase streamUseCase);
}
