package org.apache.http.impl.io;

import java.io.IOException;

/* JADX INFO: loaded from: classes7.dex */
public class i extends b {
    public i(ef.i iVar, org.apache.http.message.o oVar) {
        super(iVar, oVar);
    }

    public i(ef.i iVar) {
        this(iVar, null);
    }

    @Override // org.apache.http.impl.io.b
    public void writeHeadLine(org.apache.http.o oVar) throws IOException {
        this.lineFormatter.formatRequestLine(this.lineBuf, oVar.getRequestLine());
        this.sessionBuffer.writeLine(this.lineBuf);
    }
}
