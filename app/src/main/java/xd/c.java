package xd;

import android.content.Context;
import androidx.annotation.NonNull;
import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes7.dex */
public abstract class c extends b {
    @Override // xd.b
    public final void closeContent(@NonNull InputStream inputStream, @NonNull Context context) {
        yd.f.close(inputStream);
    }

    @Override // xd.b
    public final void outContent(@NonNull InputStream inputStream, @NonNull OutputStream outputStream) throws Exception {
        byte[] bArr = new byte[8192];
        while (true) {
            int i10 = inputStream.read(bArr);
            if (i10 < 0) {
                return;
            } else {
                outputStream.write(bArr, 0, i10);
            }
        }
    }
}
