package androidx.room;

import androidx.lifecycle.g0;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes3.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Set f14998a = Collections.newSetFromMap(new IdentityHashMap());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final RoomDatabase f14999b;

    public e(RoomDatabase roomDatabase) {
        this.f14999b = roomDatabase;
    }

    public g0 a(String[] strArr, boolean z10, Callable callable) {
        return new l(this.f14999b, this, z10, callable, strArr);
    }

    public void b(g0 g0Var) {
        this.f14998a.add(g0Var);
    }

    public void c(g0 g0Var) {
        this.f14998a.remove(g0Var);
    }
}
