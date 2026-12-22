package s2;

import java.util.ArrayDeque;
import s2.b;

/* JADX INFO: loaded from: classes.dex */
public class a implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f45460a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayDeque f45461b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f45462c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final b.a f45463d;

    public a(int i10) {
        this(i10, null);
    }

    @Override // s2.b
    public Object dequeue() {
        Object objRemoveLast;
        synchronized (this.f45462c) {
            objRemoveLast = this.f45461b.removeLast();
        }
        return objRemoveLast;
    }

    @Override // s2.b
    public void enqueue(Object obj) {
        Object objDequeue;
        synchronized (this.f45462c) {
            try {
                objDequeue = this.f45461b.size() >= this.f45460a ? dequeue() : null;
                this.f45461b.addFirst(obj);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        b.a aVar = this.f45463d;
        if (aVar == null || objDequeue == null) {
            return;
        }
        aVar.onRemove(objDequeue);
    }

    @Override // s2.b
    public int getMaxCapacity() {
        return this.f45460a;
    }

    @Override // s2.b
    public boolean isEmpty() {
        boolean zIsEmpty;
        synchronized (this.f45462c) {
            zIsEmpty = this.f45461b.isEmpty();
        }
        return zIsEmpty;
    }

    public a(int i10, b.a aVar) {
        this.f45462c = new Object();
        this.f45460a = i10;
        this.f45461b = new ArrayDeque(i10);
        this.f45463d = aVar;
    }
}
