package net.mikaelzero.mojito.view.sketch.core.request;

import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import com.facebook.internal.NativeProtocol;
import net.mikaelzero.mojito.view.sketch.core.Sketch;
import net.mikaelzero.mojito.view.sketch.core.request.BaseRequest;

/* JADX INFO: loaded from: classes7.dex */
public class f extends v {
    protected g displayResult;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public d f33675p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public d0 f33676q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public z f33677r;

    public f(@NonNull Sketch sketch, @NonNull String str, @NonNull xd.p pVar, @NonNull String str2, @NonNull e eVar, @NonNull d0 d0Var, @NonNull z zVar, d dVar, j jVar) {
        super(sketch, str, pVar, str2, eVar, null, jVar);
        this.f33676q = d0Var;
        this.f33677r = zVar;
        this.f33675p = dVar;
        zVar.setDisplayRequest(this);
        a("DisplayRequest");
    }

    public void displayCompleted() {
        postRunCompleted();
    }

    @Override // net.mikaelzero.mojito.view.sketch.core.request.v, net.mikaelzero.mojito.view.sketch.core.request.k, net.mikaelzero.mojito.view.sketch.core.request.BaseRequest
    public void doCancel(@NonNull CancelCause cancelCause) {
        super.doCancel(cancelCause);
        if (this.f33675p != null) {
            e();
        }
    }

    @Override // net.mikaelzero.mojito.view.sketch.core.request.v, net.mikaelzero.mojito.view.sketch.core.request.k, net.mikaelzero.mojito.view.sketch.core.request.BaseRequest
    public void doError(@NonNull ErrorCause errorCause) {
        if (this.f33675p == null && getOptions().getErrorImage() == null) {
            super.doError(errorCause);
        } else {
            setErrorCause(errorCause);
            postRunError();
        }
    }

    @NonNull
    public String getMemoryCacheKey() {
        return getKey();
    }

    @NonNull
    public d0 getViewInfo() {
        return this.f33676q;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void h(Drawable drawable) {
        nd.f view = this.f33677r.getView();
        if (isCanceled() || view == null) {
            if (nd.e.isLoggable(NativeProtocol.MESSAGE_GET_PROTOCOL_VERSIONS_REQUEST)) {
                nd.e.d(getLogName(), "Request end before call completed. %s. %s", getThreadName(), getKey());
                return;
            }
            return;
        }
        boolean z10 = drawable instanceof BitmapDrawable;
        if (z10 && ((BitmapDrawable) drawable).getBitmap().isRecycled()) {
            net.mikaelzero.mojito.view.sketch.core.drawable.c cVar = (net.mikaelzero.mojito.view.sketch.core.drawable.c) drawable;
            getConfiguration().getErrorTracker().onBitmapRecycledOnDisplay(this, cVar);
            if (nd.e.isLoggable(NativeProtocol.MESSAGE_GET_PROTOCOL_VERSIONS_REQUEST)) {
                nd.e.d(getLogName(), "Display image exception. bitmap recycled. %s. %s. %s. %s", cVar.getInfo(), this.displayResult.getImageFrom(), getThreadName(), getKey());
            }
            runErrorInMainThread();
            return;
        }
        e options = getOptions();
        Drawable jVar = drawable;
        if (options.getShapeSize() == null) {
            options.getShaper();
            jVar = drawable;
        } else if (z10) {
            c0 shapeSize = options.getShapeSize();
            options.getShaper();
            jVar = new net.mikaelzero.mojito.view.sketch.core.drawable.j(getConfiguration().getContext(), (BitmapDrawable) drawable, shapeSize, null);
        }
        if (nd.e.isLoggable(NativeProtocol.MESSAGE_GET_PROTOCOL_VERSIONS_REQUEST)) {
            nd.e.d(getLogName(), "Display image completed. %s. %s. view(%s). %s. %s", this.displayResult.getImageFrom().name(), jVar instanceof net.mikaelzero.mojito.view.sketch.core.drawable.i ? ((net.mikaelzero.mojito.view.sketch.core.drawable.i) jVar).getInfo() : "unknown", Integer.toHexString(view.hashCode()), getThreadName(), getKey());
        }
        setStatus(BaseRequest.Status.COMPLETED);
        options.getDisplayer().display(view, jVar);
        d dVar = this.f33675p;
        if (dVar != null) {
            dVar.onCompleted(this.displayResult.getDrawable(), this.displayResult.getImageFrom(), this.displayResult.getImageAttrs());
        }
    }

    @Override // net.mikaelzero.mojito.view.sketch.core.request.BaseRequest, net.mikaelzero.mojito.view.sketch.core.request.p.b
    public boolean isCanceled() {
        if (super.isCanceled()) {
            return true;
        }
        if (!this.f33677r.isBroken()) {
            return false;
        }
        if (nd.e.isLoggable(2)) {
            nd.e.d(getLogName(), "The request and the connection to the view are interrupted. %s. %s", getThreadName(), getKey());
        }
        doCancel(CancelCause.BIND_DISCONNECT);
        return true;
    }

    @Override // net.mikaelzero.mojito.view.sketch.core.request.v
    public void loadCompleted() {
        w loadResult = getLoadResult();
        e options = getOptions();
        if (loadResult == null || loadResult.getBitmap() == null) {
            if (loadResult == null || loadResult.getGifDrawable() == null) {
                nd.e.e(getLogName(), "Not found data after load completed. %s. %s", getThreadName(), getKey());
                doError(ErrorCause.DATA_LOST_AFTER_LOAD_COMPLETED);
                return;
            } else {
                this.displayResult = new g((Drawable) loadResult.getGifDrawable(), loadResult.getImageFrom(), loadResult.getImageAttrs());
                displayCompleted();
                return;
            }
        }
        net.mikaelzero.mojito.view.sketch.core.drawable.h hVar = new net.mikaelzero.mojito.view.sketch.core.drawable.h(loadResult.getBitmap(), getKey(), getUri(), loadResult.getImageAttrs(), getConfiguration().getBitmapPool());
        hVar.setIsWaitingUse(String.format("%s:waitingUse:new", getLogName()), true);
        if (!options.isCacheInMemoryDisabled() && getMemoryCacheKey() != null) {
            getConfiguration().getMemoryCache().put(getMemoryCacheKey(), hVar);
        }
        this.displayResult = new g(new net.mikaelzero.mojito.view.sketch.core.drawable.b(hVar, loadResult.getImageFrom()), loadResult.getImageFrom(), loadResult.getImageAttrs());
        displayCompleted();
    }

    @Override // net.mikaelzero.mojito.view.sketch.core.request.AsyncRequest
    public void postRunCompleted() {
        setStatus(BaseRequest.Status.WAIT_DISPLAY);
        super.postRunCompleted();
    }

    @Override // net.mikaelzero.mojito.view.sketch.core.request.AsyncRequest
    public void postRunError() {
        setStatus(BaseRequest.Status.WAIT_DISPLAY);
        super.postRunError();
    }

    @Override // net.mikaelzero.mojito.view.sketch.core.request.v, net.mikaelzero.mojito.view.sketch.core.request.k, net.mikaelzero.mojito.view.sketch.core.request.AsyncRequest
    public void runCanceledInMainThread() {
        if (this.f33675p == null || getCancelCause() == null) {
            return;
        }
        this.f33675p.onCanceled(getCancelCause());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // net.mikaelzero.mojito.view.sketch.core.request.v, net.mikaelzero.mojito.view.sketch.core.request.k, net.mikaelzero.mojito.view.sketch.core.request.AsyncRequest
    public void runCompletedInMainThread() {
        Drawable drawable = this.displayResult.getDrawable();
        if (drawable == 0) {
            if (nd.e.isLoggable(NativeProtocol.MESSAGE_GET_PROTOCOL_VERSIONS_REQUEST)) {
                nd.e.d(getLogName(), "Drawable is null before call completed. %s. %s", getThreadName(), getKey());
            }
        } else {
            h(drawable);
            if (drawable instanceof net.mikaelzero.mojito.view.sketch.core.drawable.i) {
                ((net.mikaelzero.mojito.view.sketch.core.drawable.i) drawable).setIsWaitingUse(String.format("%s:waitingUse:finish", getLogName()), false);
            }
        }
    }

    @Override // net.mikaelzero.mojito.view.sketch.core.request.v, net.mikaelzero.mojito.view.sketch.core.request.k, net.mikaelzero.mojito.view.sketch.core.request.AsyncRequest
    public void runErrorInMainThread() {
        Drawable drawable;
        nd.f view = this.f33677r.getView();
        if (isCanceled() || view == null) {
            if (nd.e.isLoggable(NativeProtocol.MESSAGE_GET_PROTOCOL_VERSIONS_REQUEST)) {
                nd.e.d(getLogName(), "Request end before call error. %s. %s", getThreadName(), getKey());
                return;
            }
            return;
        }
        setStatus(BaseRequest.Status.FAILED);
        e options = getOptions();
        rd.b displayer = options.getDisplayer();
        wd.b errorImage = options.getErrorImage();
        if (displayer != null && errorImage != null && (drawable = errorImage.getDrawable(getContext(), view, options)) != null) {
            displayer.display(view, drawable);
        }
        if (this.f33675p == null || getErrorCause() == null) {
            return;
        }
        this.f33675p.onError(getErrorCause());
    }

    @Override // net.mikaelzero.mojito.view.sketch.core.request.v, net.mikaelzero.mojito.view.sketch.core.request.k, net.mikaelzero.mojito.view.sketch.core.request.AsyncRequest
    public void runLoad() {
        if (isCanceled()) {
            if (nd.e.isLoggable(NativeProtocol.MESSAGE_GET_PROTOCOL_VERSIONS_REQUEST)) {
                nd.e.d(getLogName(), "Request end before decode. %s. %s", getThreadName(), getKey());
                return;
            }
            return;
        }
        if (!getOptions().isCacheInDiskDisabled()) {
            setStatus(BaseRequest.Status.CHECK_MEMORY_CACHE);
            od.g memoryCache = getConfiguration().getMemoryCache();
            net.mikaelzero.mojito.view.sketch.core.drawable.h hVar = memoryCache.get(getMemoryCacheKey());
            if (hVar != null && (!getOptions().isDecodeGifImage() || !"image/gif".equalsIgnoreCase(hVar.getAttrs().getMimeType()))) {
                if (!hVar.isRecycled()) {
                    if (nd.e.isLoggable(NativeProtocol.MESSAGE_GET_PROTOCOL_VERSIONS_REQUEST)) {
                        nd.e.d(getLogName(), "From memory get drawable. bitmap=%s. %s. %s", hVar.getInfo(), getThreadName(), getKey());
                    }
                    hVar.setIsWaitingUse(String.format("%s:waitingUse:fromMemory", getLogName()), true);
                    ImageFrom imageFrom = ImageFrom.MEMORY_CACHE;
                    this.displayResult = new g(new net.mikaelzero.mojito.view.sketch.core.drawable.b(hVar, imageFrom), imageFrom, hVar.getAttrs());
                    displayCompleted();
                    return;
                }
                memoryCache.remove(getMemoryCacheKey());
                nd.e.e(getLogName(), "Memory cache drawable recycled. bitmap=%s. %s. %s", hVar.getInfo(), getThreadName(), getKey());
            }
        }
        super.runLoad();
    }

    @Override // net.mikaelzero.mojito.view.sketch.core.request.v, net.mikaelzero.mojito.view.sketch.core.request.k
    @NonNull
    public e getOptions() {
        return (e) super.getOptions();
    }
}
