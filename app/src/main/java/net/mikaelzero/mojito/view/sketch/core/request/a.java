package net.mikaelzero.mojito.view.sketch.core.request;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* JADX INFO: loaded from: classes7.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Handler f33642a = new Handler(Looper.getMainLooper(), new C0486a());

    /* JADX INFO: renamed from: net.mikaelzero.mojito.view.sketch.core.request.a$a, reason: collision with other inner class name */
    public static class C0486a implements Handler.Callback {
        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i10 = message.what;
            switch (i10) {
                case 33001:
                    ((AsyncRequest) message.obj).runCompletedInMainThread();
                    break;
                case 33002:
                    ((AsyncRequest) message.obj).runErrorInMainThread();
                    break;
                case 33003:
                    ((AsyncRequest) message.obj).runCanceledInMainThread();
                    break;
                case 33004:
                    ((AsyncRequest) message.obj).runUpdateProgressInMainThread(message.arg1, message.arg2);
                    break;
                default:
                    switch (i10) {
                        case 44001:
                            ((r) message.obj).onStarted();
                            break;
                        case 44002:
                            ((r) message.obj).onError(ErrorCause.valueOf(message.getData().getString("failedCause")));
                            break;
                        case 44003:
                            ((r) message.obj).onCanceled(CancelCause.valueOf(message.getData().getString("canceledCause")));
                            break;
                    }
                    break;
            }
            return true;
        }
    }

    public static void a(r rVar, CancelCause cancelCause, boolean z10) {
        if (rVar != null) {
            if (z10 || yd.f.isMainThread()) {
                rVar.onCanceled(cancelCause);
                return;
            }
            Message messageObtainMessage = f33642a.obtainMessage(44003, rVar);
            Bundle bundle = new Bundle();
            bundle.putString("canceledCause", cancelCause.name());
            messageObtainMessage.setData(bundle);
            messageObtainMessage.sendToTarget();
        }
    }

    public static void b(r rVar, ErrorCause errorCause, boolean z10) {
        if (rVar != null) {
            if (z10 || yd.f.isMainThread()) {
                rVar.onError(errorCause);
                return;
            }
            Message messageObtainMessage = f33642a.obtainMessage(44002, rVar);
            Bundle bundle = new Bundle();
            bundle.putString("failedCause", errorCause.name());
            messageObtainMessage.setData(bundle);
            messageObtainMessage.sendToTarget();
        }
    }

    public static void c(r rVar, boolean z10) {
        if (rVar != null) {
            if (z10 || yd.f.isMainThread()) {
                rVar.onStarted();
            } else {
                f33642a.obtainMessage(44001, rVar).sendToTarget();
            }
        }
    }

    public static void d(AsyncRequest asyncRequest) {
        if (asyncRequest.isSync()) {
            asyncRequest.runCanceledInMainThread();
        } else {
            f33642a.obtainMessage(33003, asyncRequest).sendToTarget();
        }
    }

    public static void e(AsyncRequest asyncRequest) {
        if (asyncRequest.isSync()) {
            asyncRequest.runCompletedInMainThread();
        } else {
            f33642a.obtainMessage(33001, asyncRequest).sendToTarget();
        }
    }

    public static void f(AsyncRequest asyncRequest) {
        if (asyncRequest.isSync()) {
            asyncRequest.runErrorInMainThread();
        } else {
            f33642a.obtainMessage(33002, asyncRequest).sendToTarget();
        }
    }

    public static void g(AsyncRequest asyncRequest, int i10, int i11) {
        if (asyncRequest.isSync()) {
            asyncRequest.runUpdateProgressInMainThread(i10, i11);
        } else {
            f33642a.obtainMessage(33004, i10, i11, asyncRequest).sendToTarget();
        }
    }
}
