package net.mikaelzero.mojito.view.sketch.core.request;

import net.mikaelzero.mojito.view.sketch.core.Sketch;
import net.mikaelzero.mojito.view.sketch.core.request.BaseRequest;

/* JADX INFO: loaded from: classes7.dex */
public abstract class AsyncRequest extends BaseRequest implements Runnable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public RunStatus f33624j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f33625k;

    public enum RunStatus {
        DISPATCH,
        LOAD,
        DOWNLOAD
    }

    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f33626a;

        static {
            int[] iArr = new int[RunStatus.values().length];
            f33626a = iArr;
            try {
                iArr[RunStatus.DISPATCH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f33626a[RunStatus.DOWNLOAD.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f33626a[RunStatus.LOAD.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public AsyncRequest(Sketch sketch, String str, xd.p pVar, String str2) {
        super(sketch, str, pVar, str2);
    }

    public final void b() {
        setStatus(BaseRequest.Status.START_DISPATCH);
        runDispatch();
    }

    public final void c() {
        setStatus(BaseRequest.Status.START_DOWNLOAD);
        runDownload();
    }

    public final void d() {
        setStatus(BaseRequest.Status.START_LOAD);
        runLoad();
    }

    public void e() {
        net.mikaelzero.mojito.view.sketch.core.request.a.d(this);
    }

    public void f(int i10, int i11) {
        net.mikaelzero.mojito.view.sketch.core.request.a.g(this, i10, i11);
    }

    public final void g() {
        submitRunDispatch();
    }

    public boolean isSync() {
        return this.f33625k;
    }

    public void postRunCompleted() {
        net.mikaelzero.mojito.view.sketch.core.request.a.e(this);
    }

    public void postRunError() {
        net.mikaelzero.mojito.view.sketch.core.request.a.f(this);
    }

    @Override // java.lang.Runnable
    public final void run() {
        RunStatus runStatus = this.f33624j;
        if (runStatus != null) {
            int i10 = a.f33626a[runStatus.ordinal()];
            if (i10 == 1) {
                b();
                return;
            }
            if (i10 == 2) {
                c();
                return;
            }
            if (i10 == 3) {
                d();
                return;
            }
            new IllegalArgumentException("unknown runStatus: " + this.f33624j.name()).printStackTrace();
        }
    }

    public abstract void runCanceledInMainThread();

    public abstract void runCompletedInMainThread();

    public abstract void runDispatch();

    public abstract void runDownload();

    public abstract void runErrorInMainThread();

    public abstract void runLoad();

    public abstract void runUpdateProgressInMainThread(int i10, int i11);

    public void setSync(boolean z10) {
        this.f33625k = z10;
    }

    public void submitRunDispatch() {
        this.f33624j = RunStatus.DISPATCH;
        if (this.f33625k) {
            b();
        } else {
            getConfiguration().getExecutor().submitDispatch(this);
        }
    }

    public void submitRunDownload() {
        this.f33624j = RunStatus.DOWNLOAD;
        if (this.f33625k) {
            c();
        } else {
            getConfiguration().getExecutor().submitDownload(this);
        }
    }

    public void submitRunLoad() {
        this.f33624j = RunStatus.LOAD;
        if (this.f33625k) {
            d();
        } else {
            getConfiguration().getExecutor().submitLoad(this);
        }
    }
}
