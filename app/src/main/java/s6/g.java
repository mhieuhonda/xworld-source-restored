package s6;

import androidx.annotation.NonNull;
import androidx.lifecycle.g0;
import androidx.lifecycle.i0;
import androidx.lifecycle.l0;

/* JADX INFO: loaded from: classes3.dex */
public abstract class g {

    public class a implements l0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f45491a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ t6.a f45492b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Object f45493c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ v1.a f45494d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ i0 f45495e;

        /* JADX INFO: renamed from: s6.g$a$a, reason: collision with other inner class name */
        public class RunnableC0660a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ Object f45496a;

            public RunnableC0660a(Object obj) {
                this.f45496a = obj;
            }

            @Override // java.lang.Runnable
            public void run() {
                synchronized (a.this.f45493c) {
                    try {
                        Object objApply = a.this.f45494d.apply(this.f45496a);
                        a aVar = a.this;
                        Object obj = aVar.f45491a;
                        if (obj == null && objApply != null) {
                            aVar.f45491a = objApply;
                            aVar.f45495e.postValue(objApply);
                        } else if (obj != null && !obj.equals(objApply)) {
                            a aVar2 = a.this;
                            aVar2.f45491a = objApply;
                            aVar2.f45495e.postValue(objApply);
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
        }

        public a(t6.a aVar, Object obj, v1.a aVar2, i0 i0Var) {
            this.f45492b = aVar;
            this.f45493c = obj;
            this.f45494d = aVar2;
            this.f45495e = i0Var;
        }

        @Override // androidx.lifecycle.l0
        public void onChanged(In in2) {
            this.f45492b.executeOnBackgroundThread(new RunnableC0660a(in2));
        }
    }

    public static <In, Out> g0 dedupedMappedLiveDataFor(@NonNull g0 g0Var, @NonNull v1.a aVar, @NonNull t6.a aVar2) {
        Object obj = new Object();
        i0 i0Var = new i0();
        i0Var.addSource(g0Var, new a(aVar2, obj, aVar, i0Var));
        return i0Var;
    }
}
