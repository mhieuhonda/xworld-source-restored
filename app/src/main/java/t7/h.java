package t7;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes4.dex */
public class h extends d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i f45918a;

    public h(boolean z10, i iVar) throws IOException {
        this.bigEndian = z10;
        this.f45918a = iVar;
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
        byteBufferAllocate.order(z10 ? ByteOrder.BIG_ENDIAN : ByteOrder.LITTLE_ENDIAN);
        this.type = iVar.readHalf(byteBufferAllocate, 16L);
        this.phoff = iVar.readLong(byteBufferAllocate, 32L);
        this.shoff = iVar.readLong(byteBufferAllocate, 40L);
        this.phentsize = iVar.readHalf(byteBufferAllocate, 54L);
        this.phnum = iVar.readHalf(byteBufferAllocate, 56L);
        this.shentsize = iVar.readHalf(byteBufferAllocate, 58L);
        this.shnum = iVar.readHalf(byteBufferAllocate, 60L);
        this.shstrndx = iVar.readHalf(byteBufferAllocate, 62L);
    }

    @Override // t7.d
    public c getDynamicStructure(long j10, int i10) throws IOException {
        return new b(this.f45918a, this, j10, i10);
    }

    @Override // t7.d
    public e getProgramHeader(long j10) throws IOException {
        return new k(this.f45918a, this, j10);
    }

    @Override // t7.d
    public f getSectionHeader(int i10) throws IOException {
        return new m(this.f45918a, this, i10);
    }
}
