package xm;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes7.dex */
public class g extends d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i f47775a;

    public g(boolean z10, i iVar) throws IOException {
        this.bigEndian = z10;
        this.f47775a = iVar;
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
        byteBufferAllocate.order(z10 ? ByteOrder.BIG_ENDIAN : ByteOrder.LITTLE_ENDIAN);
        this.type = iVar.readHalf(byteBufferAllocate, 16L);
        this.phoff = iVar.readWord(byteBufferAllocate, 28L);
        this.shoff = iVar.readWord(byteBufferAllocate, 32L);
        this.phentsize = iVar.readHalf(byteBufferAllocate, 42L);
        this.phnum = iVar.readHalf(byteBufferAllocate, 44L);
        this.shentsize = iVar.readHalf(byteBufferAllocate, 46L);
        this.shnum = iVar.readHalf(byteBufferAllocate, 48L);
        this.shstrndx = iVar.readHalf(byteBufferAllocate, 50L);
    }

    @Override // xm.d
    public c getDynamicStructure(long j10, int i10) throws IOException {
        return new a(this.f47775a, this, j10, i10);
    }

    @Override // xm.d
    public e getProgramHeader(long j10) throws IOException {
        return new j(this.f47775a, this, j10);
    }

    @Override // xm.d
    public f getSectionHeader(int i10) throws IOException {
        return new l(this.f47775a, this, i10);
    }
}
