package xd;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import net.mikaelzero.mojito.view.sketch.core.uri.GetDataSourceException;

/* JADX INFO: loaded from: classes7.dex */
public class g extends p {
    public static final String SCHEME = "asset://";

    @NonNull
    public static String makeUri(@NonNull String str) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("Param assetResName is null or empty");
        }
        if (str.startsWith(SCHEME)) {
            return str;
        }
        return SCHEME + str;
    }

    @Override // xd.p
    @NonNull
    public qd.d getDataSource(@NonNull Context context, @NonNull String str, net.mikaelzero.mojito.view.sketch.core.request.l lVar) throws GetDataSourceException {
        return new qd.a(context, getUriContent(str));
    }

    @Override // xd.p
    @NonNull
    public String getUriContent(@NonNull String str) {
        return match(str) ? str.substring(8) : str;
    }

    @Override // xd.p
    public boolean match(@NonNull String str) {
        return !TextUtils.isEmpty(str) && str.startsWith(SCHEME);
    }
}
