package bn;

import io.reactivex.annotations.Nullable;
import java.lang.ref.WeakReference;
import w1.k;

/* JADX INFO: loaded from: classes7.dex */
public abstract class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static WeakReference f16333a;

    @Nullable
    public static k getCurrentSession() {
        WeakReference weakReference = f16333a;
        if (weakReference == null) {
            return null;
        }
        return (k) weakReference.get();
    }

    public static void setCurrentSession(k kVar) {
        f16333a = new WeakReference(kVar);
    }
}
