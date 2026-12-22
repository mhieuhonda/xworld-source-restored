package androidx.camera.camera2.internal;

import android.hardware.camera2.CameraCaptureSession;
import androidx.camera.core.impl.s;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class f3 {
    public static CameraCaptureSession.CaptureCallback a(androidx.camera.core.impl.r rVar) {
        if (rVar == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        b(rVar, arrayList);
        return arrayList.size() == 1 ? (CameraCaptureSession.CaptureCallback) arrayList.get(0) : e1.a(arrayList);
    }

    public static void b(androidx.camera.core.impl.r rVar, List list) {
        if (rVar instanceof s.a) {
            Iterator<androidx.camera.core.impl.r> it = ((s.a) rVar).getCallbacks().iterator();
            while (it.hasNext()) {
                b(it.next(), list);
            }
        } else if (rVar instanceof e3) {
            list.add(((e3) rVar).b());
        } else {
            list.add(new d3(rVar));
        }
    }
}
