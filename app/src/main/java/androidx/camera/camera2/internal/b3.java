package androidx.camera.camera2.internal;

import androidx.camera.core.CameraState;
import androidx.camera.core.impl.CameraInternal;
import j$.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class b3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.camera.core.impl.d1 f1744a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final androidx.lifecycle.k0 f1745b;

    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f1746a;

        static {
            int[] iArr = new int[CameraInternal.State.values().length];
            f1746a = iArr;
            try {
                iArr[CameraInternal.State.PENDING_OPEN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f1746a[CameraInternal.State.OPENING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f1746a[CameraInternal.State.OPEN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f1746a[CameraInternal.State.CONFIGURED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f1746a[CameraInternal.State.CLOSING.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f1746a[CameraInternal.State.RELEASING.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f1746a[CameraInternal.State.CLOSED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f1746a[CameraInternal.State.RELEASED.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    public b3(androidx.camera.core.impl.d1 d1Var) {
        this.f1744a = d1Var;
        androidx.lifecycle.k0 k0Var = new androidx.lifecycle.k0();
        this.f1745b = k0Var;
        k0Var.postValue(CameraState.create(CameraState.Type.CLOSED));
    }

    public final CameraState a() {
        return this.f1744a.isCameraClosing() ? CameraState.create(CameraState.Type.OPENING) : CameraState.create(CameraState.Type.PENDING_OPEN);
    }

    public androidx.lifecycle.g0 getStateLiveData() {
        return this.f1745b;
    }

    public void updateState(CameraInternal.State state, CameraState.a aVar) {
        CameraState cameraStateA;
        if (aVar == null || aVar.getCode() != 8) {
            switch (a.f1746a[state.ordinal()]) {
                case 1:
                    cameraStateA = a();
                    break;
                case 2:
                    cameraStateA = CameraState.create(CameraState.Type.OPENING, aVar);
                    break;
                case 3:
                case 4:
                    cameraStateA = CameraState.create(CameraState.Type.OPEN, aVar);
                    break;
                case 5:
                case 6:
                    cameraStateA = CameraState.create(CameraState.Type.CLOSING, aVar);
                    break;
                case 7:
                case 8:
                    cameraStateA = CameraState.create(CameraState.Type.CLOSED, aVar);
                    break;
                default:
                    throw new IllegalStateException("Unknown internal camera state: " + state);
            }
        } else {
            cameraStateA = CameraState.create(CameraState.Type.CLOSED, aVar);
        }
        androidx.camera.core.e2.d("CameraStateMachine", "New public camera state " + cameraStateA + " from " + state + " and " + aVar);
        if (Objects.equals((CameraState) this.f1745b.getValue(), cameraStateA)) {
            return;
        }
        androidx.camera.core.e2.d("CameraStateMachine", "Publishing new public camera state " + cameraStateA);
        this.f1745b.postValue(cameraStateA);
    }
}
