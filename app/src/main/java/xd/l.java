package xd;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import java.io.File;

/* JADX INFO: loaded from: classes7.dex */
public class l extends p {
    public static final String SCHEME = "/";

    @Override // xd.p
    @NonNull
    public qd.d getDataSource(@NonNull Context context, @NonNull String str, net.mikaelzero.mojito.view.sketch.core.request.l lVar) {
        return new qd.g(new File(str));
    }

    @Override // xd.p
    public boolean match(@NonNull String str) {
        return !TextUtils.isEmpty(str) && str.startsWith("/");
    }
}
