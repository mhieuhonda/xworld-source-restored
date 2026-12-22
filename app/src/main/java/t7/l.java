package t7;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes4.dex */
public class l extends f {
    public l(i iVar, d dVar, int i10) throws IOException {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
        byteBufferAllocate.order(dVar.bigEndian ? ByteOrder.BIG_ENDIAN : ByteOrder.LITTLE_ENDIAN);
        this.info = iVar.readWord(byteBufferAllocate, dVar.shoff + ((long) (i10 * dVar.shentsize)) + 28);
    }
}
