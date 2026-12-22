package io.reactivex.rxjava3.internal.util;

import gk.c;
import io.reactivex.rxjava3.core.CompletableObserver;
import io.reactivex.rxjava3.core.Emitter;
import io.reactivex.rxjava3.core.MaybeObserver;
import io.reactivex.rxjava3.core.Observer;
import io.reactivex.rxjava3.core.SingleObserver;
import io.reactivex.rxjava3.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class AtomicThrowable extends AtomicReference<Throwable> {
    private static final long serialVersionUID = 3949248817947090603L;

    public boolean isTerminated() {
        return get() == ExceptionHelper.TERMINATED;
    }

    public Throwable terminate() {
        return ExceptionHelper.terminate(this);
    }

    public boolean tryAddThrowable(Throwable th2) {
        return ExceptionHelper.addThrowable(this, th2);
    }

    public boolean tryAddThrowableOrReport(Throwable th2) {
        if (tryAddThrowable(th2)) {
            return true;
        }
        RxJavaPlugins.onError(th2);
        return false;
    }

    public void tryTerminateAndReport() {
        Throwable thTerminate = terminate();
        if (thTerminate == null || thTerminate == ExceptionHelper.TERMINATED) {
            return;
        }
        RxJavaPlugins.onError(thTerminate);
    }

    public void tryTerminateConsumer(c cVar) {
        Throwable thTerminate = terminate();
        if (thTerminate == null) {
            cVar.onComplete();
        } else if (thTerminate != ExceptionHelper.TERMINATED) {
            cVar.mo4856onError(thTerminate);
        }
    }

    public void tryTerminateConsumer(Observer<?> observer) {
        Throwable thTerminate = terminate();
        if (thTerminate == null) {
            observer.onComplete();
        } else if (thTerminate != ExceptionHelper.TERMINATED) {
            observer.onError(thTerminate);
        }
    }

    public void tryTerminateConsumer(MaybeObserver<?> maybeObserver) {
        Throwable thTerminate = terminate();
        if (thTerminate == null) {
            maybeObserver.onComplete();
        } else if (thTerminate != ExceptionHelper.TERMINATED) {
            maybeObserver.onError(thTerminate);
        }
    }

    public void tryTerminateConsumer(SingleObserver<?> singleObserver) {
        Throwable thTerminate = terminate();
        if (thTerminate == null || thTerminate == ExceptionHelper.TERMINATED) {
            return;
        }
        singleObserver.onError(thTerminate);
    }

    public void tryTerminateConsumer(CompletableObserver completableObserver) {
        Throwable thTerminate = terminate();
        if (thTerminate == null) {
            completableObserver.onComplete();
        } else if (thTerminate != ExceptionHelper.TERMINATED) {
            completableObserver.onError(thTerminate);
        }
    }

    public void tryTerminateConsumer(Emitter<?> emitter) {
        Throwable thTerminate = terminate();
        if (thTerminate == null) {
            emitter.onComplete();
        } else if (thTerminate != ExceptionHelper.TERMINATED) {
            emitter.onError(thTerminate);
        }
    }
}
