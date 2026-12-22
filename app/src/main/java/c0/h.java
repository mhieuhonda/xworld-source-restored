package c0;

import Sudthrow.Sudfor;
import Sudthrow.Sudint;
import androidx.core.view.a1;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.nio.charset.CodingErrorAction;
import okhttp3.internal.ws.WebSocketProtocol;

/* JADX INFO: loaded from: classes.dex */
public final class h extends i {
    public int Sudcase;

    /* JADX INFO: renamed from: Sudchar, reason: collision with root package name */
    public String f16372Sudchar;

    public h() {
        super(6);
        this.f16372Sudchar = "";
        CodingErrorAction codingErrorAction = w0.b.f47234Suddo;
        try {
            byte[] bytes = "".getBytes("UTF8");
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
            byteBufferAllocate.putInt(this.Sudcase);
            byteBufferAllocate.position(2);
            ByteBuffer byteBufferAllocate2 = ByteBuffer.allocate(bytes.length + 2);
            byteBufferAllocate2.put(byteBufferAllocate);
            byteBufferAllocate2.put(bytes);
            byteBufferAllocate2.rewind();
            this.Sudfor = byteBufferAllocate2;
            this.Sudcase = 1000;
            try {
                byte[] bytes2 = this.f16372Sudchar.getBytes("UTF8");
                ByteBuffer byteBufferAllocate3 = ByteBuffer.allocate(4);
                byteBufferAllocate3.putInt(this.Sudcase);
                byteBufferAllocate3.position(2);
                ByteBuffer byteBufferAllocate4 = ByteBuffer.allocate(bytes2.length + 2);
                byteBufferAllocate4.put(byteBufferAllocate3);
                byteBufferAllocate4.put(bytes2);
                byteBufferAllocate4.rewind();
                this.Sudfor = byteBufferAllocate4;
            } catch (UnsupportedEncodingException e10) {
                throw new RuntimeException(e10);
            }
        } catch (UnsupportedEncodingException e11) {
            throw new RuntimeException(e11);
        }
    }

    @Override // c0.i, c0.c
    public final void Suddo() throws Sudfor {
        super.Suddo();
        int i10 = this.Sudcase;
        if (i10 == 1007 && this.f16372Sudchar == null) {
            throw new Sudfor(a1.TYPE_CROSSHAIR, "Received text is no valid utf8 string!");
        }
        if (i10 == 1005 && this.f16372Sudchar.length() > 0) {
            throw new Sudfor(1002, "A close frame must have a closecode if it has a reason");
        }
        int i11 = this.Sudcase;
        if (i11 > 1015 && i11 < 3000) {
            throw new Sudfor(1002, "Trying to send an illegal close code!");
        }
        if (i11 == 1006 || i11 == 1015 || i11 == 1005 || i11 > 4999 || i11 < 1000 || i11 == 1004) {
            throw new Sudint("closecode must not be sent over the wire: " + this.Sudcase);
        }
    }

    @Override // c0.c, c0.a
    public final ByteBuffer d() {
        return this.Sudcase == 1005 ? ByteBuffer.allocate(0) : this.Sudfor;
    }

    @Override // c0.c
    public final String toString() {
        return super.toString() + "code: " + this.Sudcase;
    }

    @Override // c0.c
    public final void Suddo(ByteBuffer byteBuffer) {
        this.Sudcase = WebSocketProtocol.CLOSE_NO_STATUS_CODE;
        this.f16372Sudchar = "";
        byteBuffer.mark();
        if (byteBuffer.remaining() == 0) {
            this.Sudcase = 1000;
            return;
        }
        if (byteBuffer.remaining() == 1) {
            this.Sudcase = 1002;
            return;
        }
        if (byteBuffer.remaining() >= 2) {
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
            byteBufferAllocate.position(2);
            byteBufferAllocate.putShort(byteBuffer.getShort());
            byteBufferAllocate.position(0);
            this.Sudcase = byteBufferAllocate.getInt();
        }
        byteBuffer.reset();
        try {
            int iPosition = byteBuffer.position();
            try {
                try {
                    byteBuffer.position(byteBuffer.position() + 2);
                    this.f16372Sudchar = w0.b.Suddo(byteBuffer);
                } catch (IllegalArgumentException unused) {
                    throw new Sudfor(a1.TYPE_CROSSHAIR);
                }
            } finally {
                byteBuffer.position(iPosition);
            }
        } catch (Sudfor unused2) {
            this.Sudcase = a1.TYPE_CROSSHAIR;
            this.f16372Sudchar = null;
        }
    }
}
