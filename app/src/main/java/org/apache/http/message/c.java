package org.apache.http.message;

import java.util.NoSuchElementException;
import org.apache.http.util.CharArrayBuffer;

/* JADX INFO: loaded from: classes7.dex */
public class c implements org.apache.http.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final org.apache.http.g f34921a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final n f34922b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public org.apache.http.e f34923c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public CharArrayBuffer f34924d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public q f34925e;

    public c(org.apache.http.g gVar, n nVar) {
        this.f34923c = null;
        this.f34924d = null;
        this.f34925e = null;
        this.f34921a = (org.apache.http.g) jf.a.notNull(gVar, "Header iterator");
        this.f34922b = (n) jf.a.notNull(nVar, "Parser");
    }

    public final void a() {
        this.f34925e = null;
        this.f34924d = null;
        while (this.f34921a.hasNext()) {
            org.apache.http.d dVarNextHeader = this.f34921a.nextHeader();
            if (dVarNextHeader instanceof org.apache.http.c) {
                org.apache.http.c cVar = (org.apache.http.c) dVarNextHeader;
                CharArrayBuffer buffer = cVar.getBuffer();
                this.f34924d = buffer;
                q qVar = new q(0, buffer.length());
                this.f34925e = qVar;
                qVar.updatePos(cVar.getValuePos());
                return;
            }
            String value = dVarNextHeader.getValue();
            if (value != null) {
                CharArrayBuffer charArrayBuffer = new CharArrayBuffer(value.length());
                this.f34924d = charArrayBuffer;
                charArrayBuffer.append(value);
                this.f34925e = new q(0, this.f34924d.length());
                return;
            }
        }
    }

    public final void b() {
        org.apache.http.e headerElement;
        loop0: while (true) {
            if (!this.f34921a.hasNext() && this.f34925e == null) {
                return;
            }
            q qVar = this.f34925e;
            if (qVar == null || qVar.atEnd()) {
                a();
            }
            if (this.f34925e != null) {
                while (!this.f34925e.atEnd()) {
                    headerElement = this.f34922b.parseHeaderElement(this.f34924d, this.f34925e);
                    if (!headerElement.getName().isEmpty() || headerElement.getValue() != null) {
                        break loop0;
                    }
                }
                if (this.f34925e.atEnd()) {
                    this.f34925e = null;
                    this.f34924d = null;
                }
            }
        }
        this.f34923c = headerElement;
    }

    @Override // org.apache.http.f, java.util.Iterator
    public boolean hasNext() {
        if (this.f34923c == null) {
            b();
        }
        return this.f34923c != null;
    }

    @Override // java.util.Iterator
    public final Object next() throws NoSuchElementException {
        return nextElement();
    }

    @Override // org.apache.http.f
    public org.apache.http.e nextElement() throws NoSuchElementException {
        if (this.f34923c == null) {
            b();
        }
        org.apache.http.e eVar = this.f34923c;
        if (eVar == null) {
            throw new NoSuchElementException("No more header elements available");
        }
        this.f34923c = null;
        return eVar;
    }

    @Override // java.util.Iterator
    public void remove() throws UnsupportedOperationException {
        throw new UnsupportedOperationException("Remove not supported");
    }

    public c(org.apache.http.g gVar) {
        this(gVar, f.INSTANCE);
    }
}
