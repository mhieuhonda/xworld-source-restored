package androidx.camera.video;

import android.net.Uri;

/* JADX INFO: loaded from: classes.dex */
public abstract class u {
    public static u a(Uri uri) {
        androidx.core.util.i.checkNotNull(uri, "OutputUri cannot be null.");
        return new g(uri);
    }

    public abstract Uri getOutputUri();
}
