package org.apache.http.impl.io;

import java.io.IOException;
import org.apache.http.HttpException;
import org.apache.http.util.CharArrayBuffer;

/* JADX INFO: loaded from: classes7.dex */
public abstract class b implements ef.e {
    protected final CharArrayBuffer lineBuf;
    protected final org.apache.http.message.o lineFormatter;
    protected final ef.i sessionBuffer;

    @Deprecated
    public b(ef.i iVar, org.apache.http.message.o oVar, ff.d dVar) {
        jf.a.notNull(iVar, "Session input buffer");
        this.sessionBuffer = iVar;
        this.lineBuf = new CharArrayBuffer(128);
        this.lineFormatter = oVar == null ? org.apache.http.message.i.INSTANCE : oVar;
    }

    @Override // ef.e
    public void write(org.apache.http.n nVar) throws HttpException, IOException {
        jf.a.notNull(nVar, "HTTP message");
        writeHeadLine(nVar);
        org.apache.http.g gVarHeaderIterator = nVar.headerIterator();
        while (gVarHeaderIterator.hasNext()) {
            this.sessionBuffer.writeLine(this.lineFormatter.formatHeader(this.lineBuf, gVarHeaderIterator.nextHeader()));
        }
        this.lineBuf.clear();
        this.sessionBuffer.writeLine(this.lineBuf);
    }

    public abstract void writeHeadLine(org.apache.http.n nVar) throws IOException;

    public b(ef.i iVar, org.apache.http.message.o oVar) {
        this.sessionBuffer = (ef.i) jf.a.notNull(iVar, "Session input buffer");
        this.lineFormatter = oVar == null ? org.apache.http.message.i.INSTANCE : oVar;
        this.lineBuf = new CharArrayBuffer(128);
    }
}
