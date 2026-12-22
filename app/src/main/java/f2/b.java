package f2;

import androidx.camera.core.d0;
import androidx.camera.core.impl.CameraUpdateException;
import androidx.camera.core.impl.a1;
import androidx.camera.core.impl.j2;
import androidx.camera.core.y;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public interface b extends j2 {
    public static final int CAMERA_OPERATING_MODE_CONCURRENT = 2;
    public static final int CAMERA_OPERATING_MODE_SINGLE = 1;
    public static final int CAMERA_OPERATING_MODE_UNSPECIFIED = 0;

    public interface a {
        void onCameraOperatingModeUpdated(int i10, int i11);
    }

    void addListener(a aVar);

    List<y> getActiveConcurrentCameraInfos();

    int getCameraOperatingMode();

    List<List<d0>> getConcurrentCameraSelectors();

    String getPairedConcurrentCameraId(String str);

    void init(a1 a1Var);

    @Override // androidx.camera.core.impl.j2
    /* synthetic */ void onCamerasUpdated(List list) throws CameraUpdateException;

    void removeListener(a aVar);

    void setActiveConcurrentCameraInfos(List<y> list);

    void setCameraOperatingMode(int i10);

    void shutdown();
}
