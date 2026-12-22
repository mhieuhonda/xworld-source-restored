package jd;

import android.net.Uri;
import java.io.File;

/* JADX INFO: loaded from: classes7.dex */
public interface d {

    public interface a {
        void onFail(Exception exc);

        void onFinish();

        void onProgress(int i10);

        void onStart();

        void onSuccess(File file);
    }

    void cancel(int i10);

    void cancelAll();

    void cleanCache();

    void loadImage(int i10, Uri uri, boolean z10, a aVar);

    void prefetch(Uri uri);
}
