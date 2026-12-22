package com.tapjoy.internal;

import java.io.Closeable;
import java.io.File;
import java.io.Flushable;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.LinkedList;

/* JADX INFO: loaded from: classes6.dex */
public class l7 implements Flushable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final File f22893a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f22894b = this;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public l0<w4> f22895c;

    public l7(File file) {
        this.f22893a = file;
        try {
            this.f22895c = new j0(new d(file, new a(this)));
        } catch (Exception unused) {
            b();
        }
    }

    public boolean a() {
        boolean zIsEmpty;
        synchronized (this.f22894b) {
            try {
                try {
                    zIsEmpty = this.f22895c.isEmpty();
                } catch (Exception unused) {
                    b();
                    return true;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return zIsEmpty;
    }

    public final void b() {
        this.f22893a.delete();
        l0<w4> l0Var = this.f22895c;
        if (l0Var instanceof Closeable) {
            try {
                ((Closeable) l0Var).close();
            } catch (Exception unused) {
            }
        }
        this.f22895c = new k0(new LinkedList());
    }

    public int c() {
        int size;
        synchronized (this.f22894b) {
            try {
                try {
                    size = this.f22895c.size();
                } catch (Exception unused) {
                    b();
                    return 0;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return size;
    }

    @Override // java.io.Flushable
    public void flush() {
        synchronized (this.f22894b) {
            l0<w4> l0Var = this.f22895c;
            if (l0Var instanceof Flushable) {
                try {
                    ((Flushable) l0Var).flush();
                } catch (Exception unused) {
                    b();
                }
            }
        }
    }

    public class a implements r0 {
        public a(l7 l7Var) {
        }

        @Override // com.tapjoy.internal.r0
        public void a(OutputStream outputStream, Object obj) {
            w4.f23302B.a(outputStream, (w4) obj);
        }

        @Override // com.tapjoy.internal.r0
        public Object a(InputStream inputStream) {
            return w4.f23302B.a(inputStream);
        }
    }

    public void b(int i10) {
        synchronized (this.f22894b) {
            try {
                this.f22895c.b(i10);
            } catch (Exception unused) {
                b();
            }
        }
    }

    public void a(w4 w4Var) {
        synchronized (this.f22894b) {
            try {
                this.f22895c.add(w4Var);
            } catch (Exception unused) {
                b();
                try {
                    this.f22895c.add(w4Var);
                } catch (Exception unused2) {
                }
            }
        }
    }

    public w4 c(int i10) {
        w4 w4Var;
        synchronized (this.f22894b) {
            try {
                try {
                    w4Var = this.f22895c.get(i10);
                } catch (Exception unused) {
                    b();
                    return null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return w4Var;
    }
}
