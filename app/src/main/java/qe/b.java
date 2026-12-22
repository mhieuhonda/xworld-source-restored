package qe;

import java.io.IOException;
import java.util.concurrent.atomic.AtomicMarkableReference;
import org.apache.http.ProtocolVersion;
import org.apache.http.message.HeaderGroup;
import org.apache.http.v;

/* JADX INFO: loaded from: classes7.dex */
public abstract class b extends org.apache.http.message.a implements g, qe.a, Cloneable, org.apache.http.o {
    private final AtomicMarkableReference<ue.a> cancellableRef = new AtomicMarkableReference<>(null, false);

    public class a implements ue.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ org.apache.http.conn.d f43466a;

        public a(org.apache.http.conn.d dVar) {
            this.f43466a = dVar;
        }

        @Override // ue.a
        public boolean cancel() {
            this.f43466a.abortRequest();
            return true;
        }
    }

    /* JADX INFO: renamed from: qe.b$b, reason: collision with other inner class name */
    public class C0638b implements ue.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ org.apache.http.conn.f f43468a;

        public C0638b(org.apache.http.conn.f fVar) {
            this.f43468a = fVar;
        }

        @Override // ue.a
        public boolean cancel() {
            try {
                this.f43468a.abortConnection();
                return true;
            } catch (IOException unused) {
                return false;
            }
        }
    }

    @Override // qe.a
    public void abort() {
        while (!this.cancellableRef.isMarked()) {
            ue.a reference = this.cancellableRef.getReference();
            if (this.cancellableRef.compareAndSet(reference, reference, false, true) && reference != null) {
                reference.cancel();
            }
        }
    }

    public Object clone() throws CloneNotSupportedException {
        b bVar = (b) super.clone();
        bVar.headergroup = (HeaderGroup) te.a.cloneObject(this.headergroup);
        bVar.params = (ff.d) te.a.cloneObject(this.params);
        return bVar;
    }

    @Deprecated
    public void completed() {
        this.cancellableRef.set(null, false);
    }

    @Override // org.apache.http.message.a, org.apache.http.n
    public abstract /* synthetic */ ProtocolVersion getProtocolVersion();

    @Override // org.apache.http.o
    public abstract /* synthetic */ v getRequestLine();

    @Override // qe.g
    public boolean isAborted() {
        return this.cancellableRef.isMarked();
    }

    public void reset() {
        boolean zIsMarked;
        ue.a reference;
        do {
            zIsMarked = this.cancellableRef.isMarked();
            reference = this.cancellableRef.getReference();
            if (reference != null) {
                reference.cancel();
            }
        } while (!this.cancellableRef.compareAndSet(reference, null, zIsMarked, false));
    }

    @Override // qe.g
    public void setCancellable(ue.a aVar) {
        if (this.cancellableRef.compareAndSet(this.cancellableRef.getReference(), aVar, false, false)) {
            return;
        }
        aVar.cancel();
    }

    @Override // qe.a
    @Deprecated
    public void setConnectionRequest(org.apache.http.conn.d dVar) {
        setCancellable(new a(dVar));
    }

    @Override // qe.a
    @Deprecated
    public void setReleaseTrigger(org.apache.http.conn.f fVar) {
        setCancellable(new C0638b(fVar));
    }
}
