package p6;

import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.List;
import r6.r;

/* JADX INFO: loaded from: classes3.dex */
public abstract class c implements o6.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f37453a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f37454b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public androidx.work.impl.constraints.trackers.d f37455c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public a f37456d;

    public interface a {
        void onConstraintMet(@NonNull List<String> list);

        void onConstraintNotMet(@NonNull List<String> list);
    }

    public c(androidx.work.impl.constraints.trackers.d dVar) {
        this.f37455c = dVar;
    }

    public abstract boolean a(r rVar);

    public abstract boolean b(Object obj);

    public final void c(a aVar, Object obj) {
        if (this.f37453a.isEmpty() || aVar == null) {
            return;
        }
        if (obj == null || b(obj)) {
            aVar.onConstraintNotMet(this.f37453a);
        } else {
            aVar.onConstraintMet(this.f37453a);
        }
    }

    public boolean isWorkSpecConstrained(@NonNull String str) {
        Object obj = this.f37454b;
        return obj != null && b(obj) && this.f37453a.contains(str);
    }

    @Override // o6.a
    public void onConstraintChanged(Object obj) {
        this.f37454b = obj;
        c(this.f37456d, obj);
    }

    public void replace(@NonNull Iterable<r> iterable) {
        this.f37453a.clear();
        for (r rVar : iterable) {
            if (a(rVar)) {
                this.f37453a.add(rVar.f45089id);
            }
        }
        if (this.f37453a.isEmpty()) {
            this.f37455c.removeListener(this);
        } else {
            this.f37455c.addListener(this);
        }
        c(this.f37456d, this.f37454b);
    }

    public void reset() {
        if (this.f37453a.isEmpty()) {
            return;
        }
        this.f37453a.clear();
        this.f37455c.removeListener(this);
    }

    public void setCallback(a aVar) {
        if (this.f37456d != aVar) {
            this.f37456d = aVar;
            c(aVar, this.f37454b);
        }
    }
}
