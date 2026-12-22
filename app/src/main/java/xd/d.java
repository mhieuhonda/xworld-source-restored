package xd;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes7.dex */
public class d extends p {
    public static final String SCHEME = "android.resource://";

    @NonNull
    public static String makeUriById(@NonNull String str, int i10) {
        return SCHEME + str + "/" + i10;
    }

    @NonNull
    public static String makeUriByName(@NonNull String str, @NonNull String str2, @NonNull String str3) {
        return SCHEME + str + "/" + str2 + "/" + str3;
    }

    @Override // xd.p
    @NonNull
    public qd.d getDataSource(@NonNull Context context, @NonNull String str, net.mikaelzero.mojito.view.sketch.core.request.l lVar) {
        return new qd.c(context, Uri.parse(str));
    }

    @Override // xd.p
    public boolean match(@NonNull String str) {
        return !TextUtils.isEmpty(str) && str.startsWith(SCHEME);
    }
}
