package c2;

import android.hardware.camera2.CaptureRequest;
import androidx.camera.camera2.internal.compat.quirk.TorchIsClosedAfterImageCapturingQuirk;
import androidx.camera.core.impl.DeferrableSurface;
import androidx.camera.core.impl.g1;
import java.util.Iterator;
import java.util.List;
import z1.a;

/* JADX INFO: loaded from: classes.dex */
public class a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f16380a;

    public a0() {
        this.f16380a = b2.f.get(TorchIsClosedAfterImageCapturingQuirk.class) != null;
    }

    public g1 createTorchResetRequest(g1 g1Var) {
        g1.a aVar = new g1.a();
        aVar.setTemplateType(g1Var.getTemplateType());
        Iterator<DeferrableSurface> it = g1Var.getSurfaces().iterator();
        while (it.hasNext()) {
            aVar.addSurface(it.next());
        }
        aVar.addImplementationOptions(g1Var.getImplementationOptions());
        a.C0714a c0714a = new a.C0714a();
        c0714a.setCaptureRequestOption(CaptureRequest.FLASH_MODE, 0);
        aVar.addImplementationOptions(c0714a.build());
        return aVar.build();
    }

    public boolean isTorchResetRequired(List<CaptureRequest> list, boolean z10) {
        if (!this.f16380a || !z10) {
            return false;
        }
        Iterator<CaptureRequest> it = list.iterator();
        while (it.hasNext()) {
            Integer num = (Integer) it.next().get(CaptureRequest.FLASH_MODE);
            if (num != null && num.intValue() == 2) {
                return true;
            }
        }
        return false;
    }
}
