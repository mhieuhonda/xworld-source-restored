package yd;

import androidx.annotation.NonNull;
import java.util.LinkedList;
import java.util.Queue;

/* JADX INFO: loaded from: classes7.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f47922a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Queue f47923b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public b f47924c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f47925d;

    public class a implements b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Class f47926a;

        public a(Class cls) {
            this.f47926a = cls;
        }

        @Override // yd.d.b
        @NonNull
        public Object newObject() {
            try {
                return this.f47926a.newInstance();
            } catch (IllegalAccessException e10) {
                throw new RuntimeException(e10);
            } catch (InstantiationException e11) {
                throw new RuntimeException(e11);
            }
        }
    }

    public interface b {
        @NonNull
        Object newObject();
    }

    public d(@NonNull b bVar, int i10) {
        this.f47922a = new Object();
        this.f47924c = bVar;
        this.f47925d = i10;
        this.f47923b = new LinkedList();
    }

    public void clear() {
        synchronized (this.f47922a) {
            this.f47923b.clear();
        }
    }

    @NonNull
    public Object get() {
        Object objPoll;
        synchronized (this.f47922a) {
            try {
                objPoll = !this.f47923b.isEmpty() ? this.f47923b.poll() : this.f47924c.newObject();
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return objPoll;
    }

    public int getMaxPoolSize() {
        return this.f47925d;
    }

    public void put(@NonNull Object obj) {
        synchronized (this.f47922a) {
            try {
                if (this.f47923b.size() < this.f47925d) {
                    this.f47923b.add(obj);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void setMaxPoolSize(int i10) {
        this.f47925d = i10;
        synchronized (this.f47922a) {
            try {
                if (this.f47923b.size() > i10) {
                    int size = i10 - this.f47923b.size();
                    int i11 = 0;
                    while (true) {
                        int i12 = i11 + 1;
                        if (i11 >= size) {
                            break;
                        }
                        this.f47923b.poll();
                        i11 = i12;
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public int size() {
        int size;
        synchronized (this.f47922a) {
            size = this.f47923b.size();
        }
        return size;
    }

    public d(@NonNull b bVar) {
        this(bVar, 10);
    }

    public d(@NonNull Class<Object> cls, int i10) {
        this(new a(cls), i10);
    }

    public d(@NonNull Class<Object> cls) {
        this(cls, 10);
    }
}
