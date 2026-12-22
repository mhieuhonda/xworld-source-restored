package xd;

import android.text.TextUtils;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes7.dex */
public class i extends h {
    public static final String SCHEME = "data:img/";

    @Override // xd.h, xd.p
    @NonNull
    public String getUriContent(@NonNull String str) {
        return super.getUriContent(str);
    }

    @Override // xd.h, xd.p
    public boolean match(@NonNull String str) {
        return !TextUtils.isEmpty(str) && str.startsWith(SCHEME);
    }
}
