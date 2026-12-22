package androidx.core.os;

import android.os.CancellationSignal;

/* JADX INFO: loaded from: classes3.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f12487a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public a f12488b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f12489c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f12490d;

    public interface a {
        void onCancel();
    }

    public final void a() {
        while (this.f12490d) {
            try {
                wait();
            } catch (InterruptedException unused) {
            }
        }
    }

    public void cancel() {
        synchronized (this) {
            try {
                if (this.f12487a) {
                    return;
                }
                this.f12487a = true;
                this.f12490d = true;
                a aVar = this.f12488b;
                Object obj = this.f12489c;
                if (aVar != null) {
                    try {
                        aVar.onCancel();
                    } catch (Throwable th2) {
                        synchronized (this) {
                            this.f12490d = false;
                            notifyAll();
                            throw th2;
                        }
                    }
                }
                if (obj != null) {
                    ((CancellationSignal) obj).cancel();
                }
                synchronized (this) {
                    this.f12490d = false;
                    notifyAll();
                }
            } finally {
            }
        }
    }

    public Object getCancellationSignalObject() {
        Object obj;
        synchronized (this) {
            try {
                if (this.f12489c == null) {
                    CancellationSignal cancellationSignal = new CancellationSignal();
                    this.f12489c = cancellationSignal;
                    if (this.f12487a) {
                        cancellationSignal.cancel();
                    }
                }
                obj = this.f12489c;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return obj;
    }

    public boolean isCanceled() {
        boolean z10;
        synchronized (this) {
            z10 = this.f12487a;
        }
        return z10;
    }

    public void setOnCancelListener(a aVar) {
        synchronized (this) {
            try {
                a();
                if (this.f12488b == aVar) {
                    return;
                }
                this.f12488b = aVar;
                if (this.f12487a && aVar != null) {
                    aVar.onCancel();
                }
            } finally {
            }
        }
    }

    public void throwIfCanceled() {
        if (isCanceled()) {
            throw new OperationCanceledException();
        }
    }
}
