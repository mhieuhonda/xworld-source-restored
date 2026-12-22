package androidx.work;

import androidx.annotation.NonNull;
import androidx.work.s;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class k extends s {

    public static final class a extends s.a {
        public a(@NonNull Class<? extends ListenableWorker> cls) {
            super(cls);
            this.f15956c.inputMergerClassName = OverwritingInputMerger.class.getName();
        }

        @Override // androidx.work.s.a
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public k a() {
            if (this.f15954a && this.f15956c.constraints.requiresDeviceIdle()) {
                throw new IllegalArgumentException("Cannot set backoff criteria on an idle mode job");
            }
            return new k(this);
        }

        @Override // androidx.work.s.a
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public a b() {
            return this;
        }

        @NonNull
        public a setInputMerger(@NonNull Class<? extends h> cls) {
            this.f15956c.inputMergerClassName = cls.getName();
            return this;
        }
    }

    public k(a aVar) {
        super(aVar.f15955b, aVar.f15956c, aVar.f15957d);
    }

    @NonNull
    public static k from(@NonNull Class<? extends ListenableWorker> cls) {
        return (k) new a(cls).build();
    }

    @NonNull
    public static List<k> from(@NonNull List<Class<? extends ListenableWorker>> list) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator<Class<? extends ListenableWorker>> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add((k) new a(it.next()).build());
        }
        return arrayList;
    }
}
