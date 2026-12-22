package xm;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes7.dex */
public class j extends e {
    public j(i iVar, d dVar, long j10) throws IOException {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
        byteBufferAllocate.order(dVar.bigEndian ? ByteOrder.BIG_ENDIAN : ByteOrder.LITTLE_ENDIAN);
        long j11 = dVar.phoff + (j10 * ((long) dVar.phentsize));
        this.type = iVar.readWord(byteBufferAllocate, j11);
        this.offset = iVar.readWord(byteBufferAllocate, 4 + j11);
        this.vaddr = iVar.readWord(byteBufferAllocate, 8 + j11);
        this.memsz = iVar.readWord(byteBufferAllocate, j11 + 20);
    }
}
