package m5;

import android.content.res.AssetManager;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import kotlin.u;

/* JADX INFO: loaded from: classes3.dex */
public abstract class j {

    public static class a implements d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ByteBuffer f33079a;

        public a(ByteBuffer byteBuffer) {
            this.f33079a = byteBuffer;
            byteBuffer.order(ByteOrder.BIG_ENDIAN);
        }

        @Override // m5.j.d
        public long getPosition() {
            return this.f33079a.position();
        }

        @Override // m5.j.d
        public int readTag() throws IOException {
            return this.f33079a.getInt();
        }

        @Override // m5.j.d
        public long readUnsignedInt() throws IOException {
            return j.e(this.f33079a.getInt());
        }

        @Override // m5.j.d
        public int readUnsignedShort() throws IOException {
            return j.f(this.f33079a.getShort());
        }

        @Override // m5.j.d
        public void skip(int i10) throws IOException {
            ByteBuffer byteBuffer = this.f33079a;
            byteBuffer.position(byteBuffer.position() + i10);
        }
    }

    public static class b implements d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final byte[] f33080a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final ByteBuffer f33081b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final InputStream f33082c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public long f33083d = 0;

        public b(InputStream inputStream) {
            this.f33082c = inputStream;
            byte[] bArr = new byte[4];
            this.f33080a = bArr;
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
            this.f33081b = byteBufferWrap;
            byteBufferWrap.order(ByteOrder.BIG_ENDIAN);
        }

        public final void a(int i10) throws IOException {
            if (this.f33082c.read(this.f33080a, 0, i10) != i10) {
                throw new IOException("read failed");
            }
            this.f33083d += (long) i10;
        }

        @Override // m5.j.d
        public long getPosition() {
            return this.f33083d;
        }

        @Override // m5.j.d
        public int readTag() throws IOException {
            this.f33081b.position(0);
            a(4);
            return this.f33081b.getInt();
        }

        @Override // m5.j.d
        public long readUnsignedInt() throws IOException {
            this.f33081b.position(0);
            a(4);
            return j.e(this.f33081b.getInt());
        }

        @Override // m5.j.d
        public int readUnsignedShort() throws IOException {
            this.f33081b.position(0);
            a(2);
            return j.f(this.f33081b.getShort());
        }

        @Override // m5.j.d
        public void skip(int i10) throws IOException {
            while (i10 > 0) {
                int iSkip = (int) this.f33082c.skip(i10);
                if (iSkip < 1) {
                    throw new IOException("Skip didn't move at least 1 byte forward");
                }
                i10 -= iSkip;
                this.f33083d += (long) iSkip;
            }
        }
    }

    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f33084a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f33085b;

        public c(long j10, long j11) {
            this.f33084a = j10;
            this.f33085b = j11;
        }

        public long a() {
            return this.f33085b;
        }

        public long b() {
            return this.f33084a;
        }
    }

    public interface d {
        public static final int UINT16_BYTE_COUNT = 2;
        public static final int UINT32_BYTE_COUNT = 4;

        long getPosition();

        int readTag() throws IOException;

        long readUnsignedInt() throws IOException;

        int readUnsignedShort() throws IOException;

        void skip(int i10) throws IOException;
    }

    public static c a(d dVar) throws IOException {
        long unsignedInt;
        dVar.skip(4);
        int unsignedShort = dVar.readUnsignedShort();
        if (unsignedShort > 100) {
            throw new IOException("Cannot read metadata.");
        }
        dVar.skip(6);
        int i10 = 0;
        while (true) {
            if (i10 >= unsignedShort) {
                unsignedInt = -1;
                break;
            }
            int tag = dVar.readTag();
            dVar.skip(4);
            unsignedInt = dVar.readUnsignedInt();
            dVar.skip(4);
            if (1835365473 == tag) {
                break;
            }
            i10++;
        }
        if (unsignedInt != -1) {
            dVar.skip((int) (unsignedInt - dVar.getPosition()));
            dVar.skip(12);
            long unsignedInt2 = dVar.readUnsignedInt();
            for (int i11 = 0; i11 < unsignedInt2; i11++) {
                int tag2 = dVar.readTag();
                long unsignedInt3 = dVar.readUnsignedInt();
                long unsignedInt4 = dVar.readUnsignedInt();
                if (1164798569 == tag2 || 1701669481 == tag2) {
                    return new c(unsignedInt3 + unsignedInt, unsignedInt4);
                }
            }
        }
        throw new IOException("Cannot read metadata.");
    }

    public static androidx.emoji2.text.flatbuffer.f b(AssetManager assetManager, String str) throws IOException {
        InputStream inputStreamOpen = assetManager.open(str);
        try {
            androidx.emoji2.text.flatbuffer.f fVarC = c(inputStreamOpen);
            if (inputStreamOpen != null) {
                inputStreamOpen.close();
            }
            return fVarC;
        } catch (Throwable th2) {
            if (inputStreamOpen != null) {
                try {
                    inputStreamOpen.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
            }
            throw th2;
        }
    }

    public static androidx.emoji2.text.flatbuffer.f c(InputStream inputStream) throws IOException {
        b bVar = new b(inputStream);
        c cVarA = a(bVar);
        bVar.skip((int) (cVarA.b() - bVar.getPosition()));
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate((int) cVarA.a());
        int i10 = inputStream.read(byteBufferAllocate.array());
        if (i10 == cVarA.a()) {
            return androidx.emoji2.text.flatbuffer.f.getRootAsMetadataList(byteBufferAllocate);
        }
        throw new IOException("Needed " + cVarA.a() + " bytes, got " + i10);
    }

    public static androidx.emoji2.text.flatbuffer.f d(ByteBuffer byteBuffer) {
        ByteBuffer byteBufferDuplicate = byteBuffer.duplicate();
        byteBufferDuplicate.position((int) a(new a(byteBufferDuplicate)).b());
        return androidx.emoji2.text.flatbuffer.f.getRootAsMetadataList(byteBufferDuplicate);
    }

    public static long e(int i10) {
        return ((long) i10) & 4294967295L;
    }

    public static int f(short s10) {
        return s10 & u.MAX_VALUE;
    }
}
