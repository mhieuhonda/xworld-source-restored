package net.mikaelzero.mojito.view.sketch.core.request;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import com.facebook.internal.NativeProtocol;
import net.mikaelzero.mojito.view.sketch.core.Sketch;
import net.mikaelzero.mojito.view.sketch.core.decode.DecodeException;
import net.mikaelzero.mojito.view.sketch.core.request.BaseRequest;
import net.mikaelzero.mojito.view.sketch.core.uri.GetDataSourceException;

/* JADX INFO: loaded from: classes7.dex */
public class v extends o {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public w f33715o;

    public v(@NonNull Sketch sketch, @NonNull String str, @NonNull xd.p pVar, @NonNull String str2, @NonNull u uVar, t tVar, j jVar) {
        super(sketch, str, pVar, str2, uVar, null, jVar);
        a("LoadRequest");
    }

    @Override // net.mikaelzero.mojito.view.sketch.core.request.k, net.mikaelzero.mojito.view.sketch.core.request.BaseRequest
    public void doCancel(@NonNull CancelCause cancelCause) {
        super.doCancel(cancelCause);
    }

    @Override // net.mikaelzero.mojito.view.sketch.core.request.k, net.mikaelzero.mojito.view.sketch.core.request.BaseRequest
    public void doError(@NonNull ErrorCause errorCause) {
        super.doError(errorCause);
    }

    @Override // net.mikaelzero.mojito.view.sketch.core.request.k
    public void downloadCompleted() {
        l downloadResult = getDownloadResult();
        if (downloadResult != null && downloadResult.hasData()) {
            submitRunLoad();
        } else {
            nd.e.e(getLogName(), "Not found data after download completed. %s. %s", getThreadName(), getKey());
            doError(ErrorCause.DATA_LOST_AFTER_DOWNLOAD_COMPLETED);
        }
    }

    @NonNull
    public qd.d getDataSource() throws GetDataSourceException {
        return getUriModel().getDataSource(getContext(), getUri(), getUriModel().isFromNet() ? getDownloadResult() : null);
    }

    @NonNull
    public qd.d getDataSourceWithPressedCache() throws GetDataSourceException {
        qd.e diskCache;
        net.mikaelzero.mojito.view.sketch.core.decode.o processedImageCache = getConfiguration().getProcessedImageCache();
        return (!processedImageCache.canUse(getOptions()) || (diskCache = processedImageCache.getDiskCache(this)) == null) ? getDataSource() : diskCache;
    }

    public w getLoadResult() {
        return this.f33715o;
    }

    @NonNull
    public String getProcessedDiskCacheKey() {
        return getKey();
    }

    public void loadCompleted() {
        postRunCompleted();
    }

    @Override // net.mikaelzero.mojito.view.sketch.core.request.k, net.mikaelzero.mojito.view.sketch.core.request.AsyncRequest
    public void runCanceledInMainThread() {
    }

    @Override // net.mikaelzero.mojito.view.sketch.core.request.k, net.mikaelzero.mojito.view.sketch.core.request.AsyncRequest
    public void runCompletedInMainThread() {
        if (!isCanceled()) {
            setStatus(BaseRequest.Status.COMPLETED);
            return;
        }
        w wVar = this.f33715o;
        if (wVar == null || wVar.getBitmap() == null) {
            w wVar2 = this.f33715o;
            if (wVar2 != null && wVar2.getGifDrawable() != null) {
                this.f33715o.getGifDrawable().recycle();
            }
        } else {
            od.b.freeBitmapToPool(this.f33715o.getBitmap(), getConfiguration().getBitmapPool());
        }
        if (nd.e.isLoggable(NativeProtocol.MESSAGE_GET_PROTOCOL_VERSIONS_REQUEST)) {
            nd.e.d(getLogName(), "Request end before call completed. %s. %s", getThreadName(), getKey());
        }
    }

    @Override // net.mikaelzero.mojito.view.sketch.core.request.k, net.mikaelzero.mojito.view.sketch.core.request.AsyncRequest
    public void runDispatch() {
        if (isCanceled()) {
            if (nd.e.isLoggable(NativeProtocol.MESSAGE_GET_PROTOCOL_VERSIONS_REQUEST)) {
                nd.e.d(getLogName(), "Request end before dispatch. %s. %s", getThreadName(), getKey());
                return;
            }
            return;
        }
        setStatus(BaseRequest.Status.INTERCEPT_LOCAL_TASK);
        if (!getUriModel().isFromNet()) {
            if (nd.e.isLoggable(NativeProtocol.MESSAGE_GET_PROTOCOL_VERSIONS_REQUEST)) {
                nd.e.d(getLogName(), "Dispatch. Local image. %s. %s", getThreadName(), getKey());
            }
            submitRunLoad();
            return;
        }
        net.mikaelzero.mojito.view.sketch.core.decode.o processedImageCache = getConfiguration().getProcessedImageCache();
        if (!processedImageCache.canUse(getOptions()) || !processedImageCache.checkDiskCache(this)) {
            super.runDispatch();
            return;
        }
        if (nd.e.isLoggable(NativeProtocol.MESSAGE_GET_PROTOCOL_VERSIONS_REQUEST)) {
            nd.e.d(getLogName(), "Dispatch. Processed disk cache. %s. %s", getThreadName(), getKey());
        }
        submitRunLoad();
    }

    @Override // net.mikaelzero.mojito.view.sketch.core.request.k, net.mikaelzero.mojito.view.sketch.core.request.AsyncRequest
    public void runErrorInMainThread() {
        if (isCanceled() && nd.e.isLoggable(NativeProtocol.MESSAGE_GET_PROTOCOL_VERSIONS_REQUEST)) {
            nd.e.d(getLogName(), "Request end before call err. %s. %s", getThreadName(), getKey());
        }
    }

    @Override // net.mikaelzero.mojito.view.sketch.core.request.k, net.mikaelzero.mojito.view.sketch.core.request.AsyncRequest
    public void runLoad() {
        char c10;
        char c11;
        if (isCanceled()) {
            if (nd.e.isLoggable(NativeProtocol.MESSAGE_GET_PROTOCOL_VERSIONS_REQUEST)) {
                nd.e.d(getLogName(), "Request end before decode. %s. %s", getThreadName(), getKey());
                return;
            }
            return;
        }
        setStatus(BaseRequest.Status.DECODING);
        try {
            net.mikaelzero.mojito.view.sketch.core.decode.c cVarDecode = getConfiguration().getDecoder().decode(this);
            if (!(cVarDecode instanceof net.mikaelzero.mojito.view.sketch.core.decode.a)) {
                if (!(cVarDecode instanceof net.mikaelzero.mojito.view.sketch.core.decode.f)) {
                    nd.e.e(getLogName(), "Unknown DecodeResult type. %S. %s. %s", cVarDecode.getClass().getName(), getThreadName(), getKey());
                    doError(ErrorCause.DECODE_UNKNOWN_RESULT_TYPE);
                    return;
                }
                net.mikaelzero.mojito.view.sketch.core.drawable.d gifDrawable = ((net.mikaelzero.mojito.view.sketch.core.decode.f) cVarDecode).getGifDrawable();
                if (gifDrawable.isRecycled()) {
                    nd.e.e(getLogName(), "Decode failed because gif drawable recycled. gifInfo: %s. %s. %s", gifDrawable.getInfo(), getThreadName(), getKey());
                    doError(ErrorCause.GIF_DRAWABLE_RECYCLED);
                    return;
                }
                if (nd.e.isLoggable(NativeProtocol.MESSAGE_GET_PROTOCOL_VERSIONS_REQUEST)) {
                    nd.e.d(getLogName(), "Decode gif success. gifInfo: %s. %s. %s", gifDrawable.getInfo(), getThreadName(), getKey());
                }
                if (!isCanceled()) {
                    this.f33715o = new w(gifDrawable, cVarDecode);
                    loadCompleted();
                    return;
                } else {
                    gifDrawable.recycle();
                    if (nd.e.isLoggable(NativeProtocol.MESSAGE_GET_PROTOCOL_VERSIONS_REQUEST)) {
                        nd.e.d(getLogName(), "Request end after decode. %s. %s", getThreadName(), getKey());
                        return;
                    }
                    return;
                }
            }
            Bitmap bitmap = ((net.mikaelzero.mojito.view.sketch.core.decode.a) cVarDecode).getBitmap();
            if (bitmap.isRecycled()) {
                net.mikaelzero.mojito.view.sketch.core.decode.g imageAttrs = cVarDecode.getImageAttrs();
                nd.e.e(getLogName(), "Decode failed because bitmap recycled. bitmapInfo: %s. %s. %s", yd.f.makeImageInfo(null, imageAttrs.getWidth(), imageAttrs.getHeight(), imageAttrs.getMimeType(), imageAttrs.getExifOrientation(), bitmap, yd.f.getByteCount(bitmap), null), getThreadName(), getKey());
                doError(ErrorCause.BITMAP_RECYCLED);
                return;
            }
            if (nd.e.isLoggable(NativeProtocol.MESSAGE_GET_PROTOCOL_VERSIONS_REQUEST)) {
                net.mikaelzero.mojito.view.sketch.core.decode.g imageAttrs2 = cVarDecode.getImageAttrs();
                c10 = 1;
                c11 = 0;
                nd.e.d(getLogName(), "Decode success. bitmapInfo: %s. %s. %s", yd.f.makeImageInfo(null, imageAttrs2.getWidth(), imageAttrs2.getHeight(), imageAttrs2.getMimeType(), imageAttrs2.getExifOrientation(), bitmap, yd.f.getByteCount(bitmap), null), getThreadName(), getKey());
            } else {
                c10 = 1;
                c11 = 0;
            }
            if (!isCanceled()) {
                this.f33715o = new w(bitmap, cVarDecode);
                loadCompleted();
                return;
            }
            od.b.freeBitmapToPool(bitmap, getConfiguration().getBitmapPool());
            if (nd.e.isLoggable(NativeProtocol.MESSAGE_GET_PROTOCOL_VERSIONS_REQUEST)) {
                String logName = getLogName();
                String threadName = getThreadName();
                String key = getKey();
                Object[] objArr = new Object[2];
                objArr[c11] = threadName;
                objArr[c10] = key;
                nd.e.d(logName, "Request end after decode. %s. %s", objArr);
            }
        } catch (DecodeException e10) {
            e10.printStackTrace();
            doError(e10.getErrorCause());
        }
    }

    @Override // net.mikaelzero.mojito.view.sketch.core.request.k
    @NonNull
    public u getOptions() {
        return (u) super.getOptions();
    }
}
