package xd;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import java.io.File;

/* JADX INFO: loaded from: classes7.dex */
public class m extends l {
    public static final String SCHEME = "file://";

    @NonNull
    public static String makeUri(@NonNull String str) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("Param filePath is null or empty");
        }
        if (str.startsWith(SCHEME)) {
            return str;
        }
        return SCHEME + str;
    }

    @Override // xd.l, xd.p
    @NonNull
    public qd.d getDataSource(@NonNull Context context, @NonNull String str, net.mikaelzero.mojito.view.sketch.core.request.l lVar) {
        return new qd.g(new File(getUriContent(str)));
    }

    @Override // xd.p
    @NonNull
    public String getDiskCacheKey(@NonNull String str) {
        return getUriContent(str);
    }

    @Override // xd.p
    @NonNull
    public String getUriContent(@NonNull String str) {
        return match(str) ? str.substring(7) : str;
    }

    @Override // xd.l, xd.p
    public boolean match(@NonNull String str) {
        return !TextUtils.isEmpty(str) && str.startsWith(SCHEME);
    }
}
