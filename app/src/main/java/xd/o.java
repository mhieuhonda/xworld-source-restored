package xd;

import android.text.TextUtils;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes7.dex */
public class o extends n {
    public static final String SCHEME = "https://";

    @Override // xd.n, xd.p
    public boolean match(@NonNull String str) {
        return !TextUtils.isEmpty(str) && str.startsWith("https://");
    }
}
