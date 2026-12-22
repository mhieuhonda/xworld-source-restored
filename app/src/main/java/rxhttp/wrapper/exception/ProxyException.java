package rxhttp.wrapper.exception;

import java.io.IOException;
import okhttp3.Request;

/* JADX INFO: loaded from: classes8.dex */
public class ProxyException extends IOException {
    private final Throwable proxyCause;

    public ProxyException(Request request, Throwable th2) {
        this(request.url().getUrl(), th2);
    }

    @Override // java.lang.Throwable
    public String toString() {
        return this.proxyCause.toString() + ", " + getMessage();
    }

    public ProxyException(String str, Throwable th2) {
        super(str);
        this.proxyCause = th2;
        setStackTrace(th2.getStackTrace());
    }
}
