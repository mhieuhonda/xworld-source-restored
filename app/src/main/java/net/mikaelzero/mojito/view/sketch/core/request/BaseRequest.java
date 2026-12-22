package net.mikaelzero.mojito.view.sketch.core.request;

import android.content.Context;
import androidx.annotation.NonNull;
import com.facebook.internal.NativeProtocol;
import net.mikaelzero.mojito.view.sketch.core.Sketch;

/* JADX INFO: loaded from: classes7.dex */
public abstract class BaseRequest {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Sketch f33627a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f33628b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public xd.p f33629c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f33630d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f33631e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f33632f = "Request";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Status f33633g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ErrorCause f33634h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public CancelCause f33635i;

    public enum Status {
        WAIT_DISPATCH,
        START_DISPATCH,
        INTERCEPT_LOCAL_TASK,
        WAIT_DOWNLOAD,
        START_DOWNLOAD,
        CHECK_DISK_CACHE,
        CONNECTING,
        READ_DATA,
        WAIT_LOAD,
        START_LOAD,
        CHECK_MEMORY_CACHE,
        DECODING,
        PROCESSING,
        WAIT_DISPLAY,
        COMPLETED,
        FAILED,
        CANCELED
    }

    public BaseRequest(Sketch sketch, String str, xd.p pVar, String str2) {
        this.f33627a = sketch;
        this.f33628b = str;
        this.f33629c = pVar;
        this.f33630d = str2;
    }

    public void a(String str) {
        this.f33632f = str;
    }

    public boolean cancel(@NonNull CancelCause cancelCause) {
        if (isFinished()) {
            return false;
        }
        doCancel(cancelCause);
        return true;
    }

    public void doCancel(@NonNull CancelCause cancelCause) {
        setCancelCause(cancelCause);
        setStatus(Status.CANCELED);
    }

    public void doError(@NonNull ErrorCause errorCause) {
        setErrorCause(errorCause);
        setStatus(Status.FAILED);
    }

    public CancelCause getCancelCause() {
        return this.f33635i;
    }

    public nd.a getConfiguration() {
        return this.f33627a.getConfiguration();
    }

    public Context getContext() {
        return this.f33627a.getConfiguration().getContext();
    }

    public String getDiskCacheKey() {
        if (this.f33631e == null) {
            this.f33631e = this.f33629c.getDiskCacheKey(this.f33628b);
        }
        return this.f33631e;
    }

    public ErrorCause getErrorCause() {
        return this.f33634h;
    }

    @NonNull
    public String getKey() {
        return this.f33630d;
    }

    @NonNull
    public String getLogName() {
        return this.f33632f;
    }

    @NonNull
    public Sketch getSketch() {
        return this.f33627a;
    }

    public Status getStatus() {
        return this.f33633g;
    }

    @NonNull
    public String getThreadName() {
        return Thread.currentThread().getName();
    }

    @NonNull
    public String getUri() {
        return this.f33628b;
    }

    @NonNull
    public xd.p getUriModel() {
        return this.f33629c;
    }

    public boolean isCanceled() {
        return this.f33633g == Status.CANCELED;
    }

    public boolean isFinished() {
        Status status = this.f33633g;
        return status == Status.COMPLETED || status == Status.CANCELED || status == Status.FAILED;
    }

    public void setCancelCause(@NonNull CancelCause cancelCause) {
        if (isFinished()) {
            return;
        }
        this.f33635i = cancelCause;
        if (nd.e.isLoggable(NativeProtocol.MESSAGE_GET_PROTOCOL_VERSIONS_REQUEST)) {
            nd.e.d(getLogName(), "Request cancel. %s. %s. %s", cancelCause.name(), getThreadName(), getKey());
        }
    }

    public void setErrorCause(@NonNull ErrorCause errorCause) {
        if (isFinished()) {
            return;
        }
        this.f33634h = errorCause;
        if (nd.e.isLoggable(NativeProtocol.MESSAGE_GET_PROTOCOL_VERSIONS_REQUEST)) {
            nd.e.d(getLogName(), "Request error. %s. %s. %s", errorCause.name(), getThreadName(), getKey());
        }
    }

    public void setStatus(Status status) {
        if (isFinished()) {
            return;
        }
        this.f33633g = status;
    }
}
