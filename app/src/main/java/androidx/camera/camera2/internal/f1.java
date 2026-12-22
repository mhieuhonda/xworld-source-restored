package androidx.camera.camera2.internal;

import androidx.camera.core.impl.Config;
import androidx.camera.core.impl.g1;

/* JADX INFO: loaded from: classes.dex */
public class f1 implements g1.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f1 f1976a = new f1();

    @Override // androidx.camera.core.impl.g1.b
    public void unpack(androidx.camera.core.impl.b4 b4Var, g1.a aVar) {
        androidx.camera.core.impl.g1 defaultCaptureConfig = b4Var.getDefaultCaptureConfig(null);
        Config configEmptyBundle = androidx.camera.core.impl.a3.emptyBundle();
        int templateType = androidx.camera.core.impl.g1.defaultEmptyCaptureConfig().getTemplateType();
        if (defaultCaptureConfig != null) {
            templateType = defaultCaptureConfig.getTemplateType();
            aVar.addAllCameraCaptureCallbacks(defaultCaptureConfig.getCameraCaptureCallbacks());
            configEmptyBundle = defaultCaptureConfig.getImplementationOptions();
        }
        aVar.setImplementationOptions(configEmptyBundle);
        z1.a aVar2 = new z1.a(b4Var);
        aVar.setTemplateType(aVar2.getCaptureRequestTemplate(templateType));
        aVar.addCameraCaptureCallback(e3.a(aVar2.getSessionCaptureCallback(e1.createNoOpCallback())));
        aVar.addImplementationOptions(aVar2.getCaptureRequestOptions());
    }
}
