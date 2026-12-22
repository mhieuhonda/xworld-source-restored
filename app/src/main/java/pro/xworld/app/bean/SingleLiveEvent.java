package pro.xworld.app.bean;

import android.util.Log;
import androidx.annotation.NonNull;
import androidx.lifecycle.a0;
import androidx.lifecycle.k0;
import androidx.lifecycle.l0;
import java.util.concurrent.atomic.AtomicBoolean;
import pro.xworld.app.bean.SingleLiveEvent;

/* JADX INFO: loaded from: classes7.dex */
public class SingleLiveEvent<T> extends k0 {
    private static final String TAG = "SingleLiveEvent";
    private final AtomicBoolean mPending = new AtomicBoolean(false);

    public static /* synthetic */ void b(SingleLiveEvent singleLiveEvent, l0 l0Var, Object obj) {
        if (singleLiveEvent.mPending.compareAndSet(true, false)) {
            l0Var.onChanged(obj);
        }
    }

    public void call() {
        setValue(null);
    }

    @Override // androidx.lifecycle.g0
    public void observe(@NonNull a0 a0Var, @NonNull final l0 l0Var) {
        if (hasActiveObservers()) {
            Log.w(TAG, "Multiple observers registered but only one will be notified of changes.");
        }
        super.observe(a0Var, new l0() { // from class: zm.a
            @Override // androidx.lifecycle.l0
            public final void onChanged(Object obj) {
                SingleLiveEvent.b(this.f48191a, l0Var, obj);
            }
        });
    }

    @Override // androidx.lifecycle.k0, androidx.lifecycle.g0
    public void setValue(T t10) {
        this.mPending.set(true);
        super.setValue(t10);
    }
}
