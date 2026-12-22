package k6;

import androidx.annotation.NonNull;
import androidx.lifecycle.g0;
import androidx.lifecycle.k0;
import androidx.work.l;
import com.google.common.util.concurrent.ListenableFuture;

/* JADX INFO: loaded from: classes3.dex */
public class c implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k0 f29999a = new k0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final androidx.work.impl.utils.futures.a f30000b = androidx.work.impl.utils.futures.a.create();

    public c() {
        setState(l.IN_PROGRESS);
    }

    @Override // androidx.work.l
    @NonNull
    public ListenableFuture<l.b.c> getResult() {
        return this.f30000b;
    }

    @Override // androidx.work.l
    @NonNull
    public g0 getState() {
        return this.f29999a;
    }

    public void setState(@NonNull l.b bVar) {
        this.f29999a.postValue(bVar);
        if (bVar instanceof l.b.c) {
            this.f30000b.set((l.b.c) bVar);
        } else if (bVar instanceof l.b.a) {
            this.f30000b.setException(((l.b.a) bVar).getThrowable());
        }
    }
}
