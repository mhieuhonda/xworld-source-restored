package w2;

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.params.SessionConfiguration;
import java.util.Iterator;
import java.util.List;
import w2.e;

/* JADX INFO: loaded from: classes.dex */
public final class a implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f47317a;

    public a(List list) {
        this.f47317a = list;
    }

    @Override // w2.e
    public e.a isSessionConfigurationSupported(SessionConfiguration sessionConfiguration) throws CameraAccessException {
        Iterator it = this.f47317a.iterator();
        while (it.hasNext()) {
            e.a aVarIsSessionConfigurationSupported = ((e) it.next()).isSessionConfigurationSupported(sessionConfiguration);
            if (aVarIsSessionConfigurationSupported.getSupported() != 0) {
                return aVarIsSessionConfigurationSupported;
            }
        }
        return new e.a(0, 0, 0L);
    }

    @Override // w2.e
    public e.a isSessionConfigurationSupportedLegacy(h hVar) {
        Iterator it = this.f47317a.iterator();
        while (it.hasNext()) {
            if (((e) it.next()) instanceof c) {
                throw new IllegalStateException("This device supports CameraDeviceSetup. Please use Camera2 SessionConfiguration for querying instead.");
            }
        }
        Iterator it2 = this.f47317a.iterator();
        while (it2.hasNext()) {
            e.a aVarIsSessionConfigurationSupportedLegacy = ((e) it2.next()).isSessionConfigurationSupportedLegacy(hVar);
            if (aVarIsSessionConfigurationSupportedLegacy.getSupported() != 0) {
                return aVarIsSessionConfigurationSupportedLegacy;
            }
        }
        return new e.a(0, 0, 0L);
    }
}
