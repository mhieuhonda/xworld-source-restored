package xd;

import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import androidx.annotation.NonNull;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import net.mikaelzero.mojito.view.sketch.core.uri.GetDataSourceException;

/* JADX INFO: loaded from: classes7.dex */
public class h extends c {
    public static final String SCHEME = "data:image/";

    @Override // xd.p
    @NonNull
    public String getDiskCacheKey(@NonNull String str) {
        return getUriContent(str);
    }

    @Override // xd.p
    @NonNull
    public String getUriContent(@NonNull String str) {
        return !TextUtils.isEmpty(str) ? str.substring(str.indexOf(";") + 8) : str;
    }

    @Override // xd.p
    public boolean isConvertShortUriForKey() {
        return true;
    }

    @Override // xd.p
    public boolean match(@NonNull String str) {
        return !TextUtils.isEmpty(str) && str.startsWith(SCHEME);
    }

    @Override // xd.b
    @NonNull
    public InputStream getContent(@NonNull Context context, @NonNull String str) throws GetDataSourceException {
        return new ByteArrayInputStream(Base64.decode(getUriContent(str), 0));
    }
}
