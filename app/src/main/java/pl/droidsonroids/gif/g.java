package pl.droidsonroids.gif;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.annotation.NonNull;
import java.lang.ref.WeakReference;
import java.util.Iterator;

/* JADX INFO: loaded from: classes7.dex */
public class g extends Handler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WeakReference f37660a;

    public g(GifDrawable gifDrawable) {
        super(Looper.getMainLooper());
        this.f37660a = new WeakReference(gifDrawable);
    }

    @Override // android.os.Handler
    public void handleMessage(@NonNull Message message) {
        GifDrawable gifDrawable = (GifDrawable) this.f37660a.get();
        if (gifDrawable == null) {
            return;
        }
        if (message.what == -1) {
            gifDrawable.invalidateSelf();
            return;
        }
        Iterator it = gifDrawable.f37611f.iterator();
        while (it.hasNext()) {
            ((a) it.next()).onAnimationCompleted(message.what);
        }
    }
}
