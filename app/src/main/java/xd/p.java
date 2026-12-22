package xd;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import net.mikaelzero.mojito.view.sketch.core.Sketch;
import net.mikaelzero.mojito.view.sketch.core.uri.GetDataSourceException;

/* JADX INFO: loaded from: classes7.dex */
public abstract class p {
    public static p match(@NonNull Sketch sketch, @NonNull String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return sketch.getConfiguration().getUriModelManager().match(str);
    }

    @NonNull
    public abstract qd.d getDataSource(@NonNull Context context, @NonNull String str, net.mikaelzero.mojito.view.sketch.core.request.l lVar) throws GetDataSourceException;

    public boolean isConvertShortUriForKey() {
        return false;
    }

    public boolean isFromNet() {
        return false;
    }

    public abstract boolean match(@NonNull String str);

    public static p match(@NonNull Context context, @NonNull String str) {
        return match(Sketch.with(context), str);
    }

    @NonNull
    public String getDiskCacheKey(@NonNull String str) {
        return str;
    }

    @NonNull
    public String getUriContent(@NonNull String str) {
        return str;
    }
}
