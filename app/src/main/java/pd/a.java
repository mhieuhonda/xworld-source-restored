package pd;

import java.util.ArrayDeque;
import java.util.Queue;

/* JADX INFO: loaded from: classes7.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Queue f37506a = new ArrayDeque(20);

    public abstract d create();

    public d get() {
        d dVar = (d) this.f37506a.poll();
        return dVar == null ? create() : dVar;
    }

    public void offer(d dVar) {
        if (this.f37506a.size() < 20) {
            this.f37506a.offer(dVar);
        }
    }
}
