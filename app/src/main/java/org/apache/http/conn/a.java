package org.apache.http.conn;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.SocketException;

/* JADX INFO: loaded from: classes7.dex */
public class a extends org.apache.http.entity.e implements f, j {
    protected final boolean attemptReuse;
    protected o managedConn;

    public a(org.apache.http.k kVar, o oVar, boolean z10) {
        super(kVar);
        jf.a.notNull(oVar, "Connection");
        this.managedConn = oVar;
        this.attemptReuse = z10;
    }

    public final void a() throws IOException {
        o oVar = this.managedConn;
        if (oVar == null) {
            return;
        }
        try {
            if (this.attemptReuse) {
                jf.e.consume(this.wrappedEntity);
                this.managedConn.markReusable();
            } else {
                oVar.unmarkReusable();
            }
            releaseManagedConnection();
        } catch (Throwable th2) {
            releaseManagedConnection();
            throw th2;
        }
    }

    @Override // org.apache.http.conn.f
    public void abortConnection() throws IOException {
        o oVar = this.managedConn;
        if (oVar != null) {
            try {
                oVar.abortConnection();
            } finally {
                this.managedConn = null;
            }
        }
    }

    @Override // org.apache.http.entity.e, org.apache.http.k
    @Deprecated
    public void consumeContent() throws IOException {
        a();
    }

    @Override // org.apache.http.conn.j
    public boolean eofDetected(InputStream inputStream) throws IOException {
        try {
            o oVar = this.managedConn;
            if (oVar != null) {
                if (this.attemptReuse) {
                    inputStream.close();
                    this.managedConn.markReusable();
                } else {
                    oVar.unmarkReusable();
                }
            }
            releaseManagedConnection();
            return false;
        } catch (Throwable th2) {
            releaseManagedConnection();
            throw th2;
        }
    }

    @Override // org.apache.http.entity.e, org.apache.http.k
    public InputStream getContent() throws IOException {
        return new i(this.wrappedEntity.getContent(), this);
    }

    @Override // org.apache.http.entity.e, org.apache.http.k
    public boolean isRepeatable() {
        return false;
    }

    @Override // org.apache.http.conn.f
    public void releaseConnection() throws IOException {
        a();
    }

    public void releaseManagedConnection() throws IOException {
        o oVar = this.managedConn;
        if (oVar != null) {
            try {
                oVar.releaseConnection();
            } finally {
                this.managedConn = null;
            }
        }
    }

    @Override // org.apache.http.conn.j
    public boolean streamAbort(InputStream inputStream) throws IOException {
        o oVar = this.managedConn;
        if (oVar == null) {
            return false;
        }
        oVar.abortConnection();
        return false;
    }

    @Override // org.apache.http.conn.j
    public boolean streamClosed(InputStream inputStream) throws IOException {
        try {
            o oVar = this.managedConn;
            if (oVar != null) {
                if (this.attemptReuse) {
                    boolean zIsOpen = oVar.isOpen();
                    try {
                        inputStream.close();
                        this.managedConn.markReusable();
                    } catch (SocketException e10) {
                        if (zIsOpen) {
                            throw e10;
                        }
                    }
                } else {
                    oVar.unmarkReusable();
                }
            }
            releaseManagedConnection();
            return false;
        } catch (Throwable th2) {
            releaseManagedConnection();
            throw th2;
        }
    }

    @Override // org.apache.http.entity.e, org.apache.http.k
    public void writeTo(OutputStream outputStream) throws IOException {
        super.writeTo(outputStream);
        a();
    }
}
