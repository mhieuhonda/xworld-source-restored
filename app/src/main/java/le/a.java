package le;

import java.io.InputStream;

/* JADX INFO: loaded from: classes7.dex */
public class a extends InputStream {
    public static final a CLOSED_INPUT_STREAM = new a();

    @Override // java.io.InputStream
    public int read() {
        return -1;
    }
}
