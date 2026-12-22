package z1;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import androidx.camera.core.impl.Config;
import androidx.camera.core.impl.a3;
import androidx.camera.core.impl.h3;
import androidx.camera.core.impl.u2;
import androidx.camera.core.impl.v2;
import androidx.camera.core.r0;
import e2.n;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class a extends e2.n {
    public static final String CAPTURE_REQUEST_ID_STEM = "camera2.captureRequest.option.";
    public static final Config.a TEMPLATE_TYPE_OPTION = Config.a.create("camera2.captureRequest.templateType", Integer.TYPE);
    public static final Config.a STREAM_USE_CASE_OPTION = Config.a.create("camera2.cameraCaptureSession.streamUseCase", Long.TYPE);
    public static final Config.a DEVICE_STATE_CALLBACK_OPTION = Config.a.create("camera2.cameraDevice.stateCallback", CameraDevice.StateCallback.class);
    public static final Config.a SESSION_STATE_CALLBACK_OPTION = Config.a.create("camera2.cameraCaptureSession.stateCallback", CameraCaptureSession.StateCallback.class);
    public static final Config.a SESSION_CAPTURE_CALLBACK_OPTION = Config.a.create("camera2.cameraCaptureSession.captureCallback", CameraCaptureSession.CaptureCallback.class);
    public static final Config.a CAPTURE_REQUEST_TAG_OPTION = Config.a.create("camera2.captureRequest.tag", Object.class);
    public static final Config.a SESSION_PHYSICAL_CAMERA_ID_OPTION = Config.a.create("camera2.cameraCaptureSession.physicalCameraId", String.class);

    /* JADX INFO: renamed from: z1.a$a, reason: collision with other inner class name */
    public static final class C0714a implements r0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final v2 f48058a = v2.create();

        @Override // androidx.camera.core.r0
        public u2 getMutableConfig() {
            return this.f48058a;
        }

        public C0714a insertAllOptions(Config config) {
            insertAllOptions(config, Config.OptionPriority.OPTIONAL);
            return this;
        }

        public <ValueT> C0714a setCaptureRequestOption(CaptureRequest.Key<ValueT> key, ValueT valuet) {
            this.f48058a.insertOption(a.createCaptureRequestOption(key), valuet);
            return this;
        }

        public <ValueT> C0714a setCaptureRequestOptionWithPriority(CaptureRequest.Key<ValueT> key, ValueT valuet, Config.OptionPriority optionPriority) {
            this.f48058a.insertOption(a.createCaptureRequestOption(key), optionPriority, valuet);
            return this;
        }

        @Override // androidx.camera.core.r0
        public a build() {
            return new a(a3.from(this.f48058a));
        }

        public C0714a insertAllOptions(Config config, Config.OptionPriority optionPriority) {
            for (Config.a aVar : config.listOptions()) {
                this.f48058a.insertOption(aVar, optionPriority, config.retrieveOption(aVar));
            }
            return this;
        }
    }

    public a(Config config) {
        super(config);
    }

    public static Config.a createCaptureRequestOption(CaptureRequest.Key<?> key) {
        return Config.a.create(CAPTURE_REQUEST_ID_STEM + key.getName(), Object.class, key);
    }

    @Override // e2.n, androidx.camera.core.impl.i3, androidx.camera.core.impl.Config, androidx.camera.core.impl.e2
    public /* bridge */ /* synthetic */ boolean containsOption(Config.a aVar) {
        return h3.a(this, aVar);
    }

    @Override // e2.n, androidx.camera.core.impl.i3, androidx.camera.core.impl.Config, androidx.camera.core.impl.e2
    public /* bridge */ /* synthetic */ void findOptions(String str, Config.b bVar) {
        h3.b(this, str, bVar);
    }

    public e2.n getCaptureRequestOptions() {
        return n.a.from(getConfig()).build();
    }

    public Object getCaptureRequestTag(Object obj) {
        return getConfig().retrieveOption(CAPTURE_REQUEST_TAG_OPTION, obj);
    }

    public int getCaptureRequestTemplate(int i10) {
        return ((Integer) getConfig().retrieveOption(TEMPLATE_TYPE_OPTION, Integer.valueOf(i10))).intValue();
    }

    public CameraDevice.StateCallback getDeviceStateCallback(CameraDevice.StateCallback stateCallback) {
        return (CameraDevice.StateCallback) getConfig().retrieveOption(DEVICE_STATE_CALLBACK_OPTION, stateCallback);
    }

    @Override // e2.n, androidx.camera.core.impl.i3, androidx.camera.core.impl.Config, androidx.camera.core.impl.e2
    public /* bridge */ /* synthetic */ Config.OptionPriority getOptionPriority(Config.a aVar) {
        return h3.c(this, aVar);
    }

    public String getPhysicalCameraId(String str) {
        return (String) getConfig().retrieveOption(SESSION_PHYSICAL_CAMERA_ID_OPTION, str);
    }

    @Override // e2.n, androidx.camera.core.impl.i3, androidx.camera.core.impl.Config, androidx.camera.core.impl.e2
    public /* bridge */ /* synthetic */ Set getPriorities(Config.a aVar) {
        return h3.d(this, aVar);
    }

    public CameraCaptureSession.CaptureCallback getSessionCaptureCallback(CameraCaptureSession.CaptureCallback captureCallback) {
        return (CameraCaptureSession.CaptureCallback) getConfig().retrieveOption(SESSION_CAPTURE_CALLBACK_OPTION, captureCallback);
    }

    public CameraCaptureSession.StateCallback getSessionStateCallback(CameraCaptureSession.StateCallback stateCallback) {
        return (CameraCaptureSession.StateCallback) getConfig().retrieveOption(SESSION_STATE_CALLBACK_OPTION, stateCallback);
    }

    public long getStreamUseCase(long j10) {
        return ((Long) getConfig().retrieveOption(STREAM_USE_CASE_OPTION, Long.valueOf(j10))).longValue();
    }

    @Override // e2.n, androidx.camera.core.impl.i3, androidx.camera.core.impl.Config, androidx.camera.core.impl.e2
    public /* bridge */ /* synthetic */ Set listOptions() {
        return h3.e(this);
    }

    @Override // e2.n, androidx.camera.core.impl.i3, androidx.camera.core.impl.Config, androidx.camera.core.impl.e2
    public /* bridge */ /* synthetic */ Object retrieveOption(Config.a aVar) {
        return h3.f(this, aVar);
    }

    @Override // e2.n, androidx.camera.core.impl.i3, androidx.camera.core.impl.Config, androidx.camera.core.impl.e2
    public /* bridge */ /* synthetic */ Object retrieveOptionWithPriority(Config.a aVar, Config.OptionPriority optionPriority) {
        return h3.h(this, aVar, optionPriority);
    }

    @Override // e2.n, androidx.camera.core.impl.i3, androidx.camera.core.impl.Config, androidx.camera.core.impl.e2
    public /* bridge */ /* synthetic */ Object retrieveOption(Config.a aVar, Object obj) {
        return h3.g(this, aVar, obj);
    }
}
