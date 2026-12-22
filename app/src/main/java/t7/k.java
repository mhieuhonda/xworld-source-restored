package t7;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes4.dex */
public class k extends e {
    public k(i iVar, d dVar, long j10) throws IOException {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
        byteBufferAllocate.order(dVar.bigEndian ? ByteOrder.BIG_ENDIAN : ByteOrder.LITTLE_ENDIAN);
        long j11 = dVar.phoff + (j10 * ((long) dVar.phentsize));
        this.type = iVar.readWord(byteBufferAllocate, j11);
        this.offset = iVar.readLong(byteBufferAllocate, 8 + j11);
        this.vaddr = iVar.readLong(byteBufferAllocate, 16 + j11);
        this.memsz = iVar.readLong(byteBufferAllocate, j11 + 40);
    }
}
