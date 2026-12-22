package pro.xworld.app.net.base;

import io.reactivex.disposables.Disposable;

/* JADX INFO: loaded from: classes7.dex */
class RxHttpRequest implements HttpRequest {
    private Disposable disposable;

    public RxHttpRequest(Disposable disposable) {
        this.disposable = disposable;
    }

    @Override // pro.xworld.app.net.base.HttpRequest
    public void cancel() {
        this.disposable.dispose();
    }
}
