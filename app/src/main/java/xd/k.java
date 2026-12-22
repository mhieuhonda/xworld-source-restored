package xd;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import net.mikaelzero.mojito.view.sketch.core.uri.GetDataSourceException;

/* JADX INFO: loaded from: classes7.dex */
public class k extends p {
    public static final String SCHEME = "drawable://";

    @NonNull
    public static String makeUri(int i10) {
        return SCHEME + i10;
    }

    @Override // xd.p
    @NonNull
    public qd.d getDataSource(@NonNull Context context, @NonNull String str, net.mikaelzero.mojito.view.sketch.core.request.l lVar) throws GetDataSourceException {
        try {
            return new qd.f(context, Integer.valueOf(getUriContent(str)).intValue());
        } catch (NumberFormatException e10) {
            String str2 = String.format("Conversion resId failed. %s", str);
            nd.e.e("DrawableUriModel", e10, str2);
            throw new GetDataSourceException(str2, e10);
        }
    }

    public int getResId(String str) {
        return Integer.parseInt(getUriContent(str));
    }

    @Override // xd.p
    @NonNull
    public String getUriContent(@NonNull String str) {
        return match(str) ? str.substring(11) : str;
    }

    @Override // xd.p
    public boolean match(@NonNull String str) {
        return !TextUtils.isEmpty(str) && str.startsWith(SCHEME);
    }
}
