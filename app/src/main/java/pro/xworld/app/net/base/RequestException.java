package pro.xworld.app.net.base;

import java.io.IOException;

/* JADX INFO: loaded from: classes7.dex */
public class RequestException extends IOException {
    public final int status;

    public RequestException(int i10, String str) {
        super(str);
        this.status = i10;
    }
}
