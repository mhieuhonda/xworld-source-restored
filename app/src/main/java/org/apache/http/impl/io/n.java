package org.apache.http.impl.io;

import java.io.IOException;

/* JADX INFO: loaded from: classes7.dex */
public class n extends b {
    public n(ef.i iVar, org.apache.http.message.o oVar, ff.d dVar) {
        super(iVar, oVar, dVar);
    }

    @Override // org.apache.http.impl.io.b
    public void writeHeadLine(org.apache.http.o oVar) throws IOException {
        this.lineFormatter.formatRequestLine(this.lineBuf, oVar.getRequestLine());
        this.sessionBuffer.writeLine(this.lineBuf);
    }
}
