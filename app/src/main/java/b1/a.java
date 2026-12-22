package b1;

import Sudthrow.Sudif;
import Sudthrow.Sudnew;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.nio.charset.CodingErrorAction;
import m0.c;
import m0.d;
import m0.f;
import org.apache.http.protocol.e;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: Suddo, reason: collision with root package name */
    public int f16074Suddo = 0;

    public static String Suddo(ByteBuffer byteBuffer) {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(byteBuffer.remaining());
        byte b10 = 48;
        while (true) {
            if (!byteBuffer.hasRemaining()) {
                byteBuffer.position(byteBuffer.position() - byteBufferAllocate.position());
                byteBufferAllocate = null;
                break;
            }
            byte b11 = byteBuffer.get();
            byteBufferAllocate.put(b11);
            if (b10 == 13 && b11 == 10) {
                byteBufferAllocate.limit(byteBufferAllocate.position() - 2);
                byteBufferAllocate.position(0);
                break;
            }
            b10 = b11;
        }
        if (byteBufferAllocate == null) {
            return null;
        }
        byte[] bArrArray = byteBufferAllocate.array();
        int iLimit = byteBufferAllocate.limit();
        CodingErrorAction codingErrorAction = w0.b.f47234Suddo;
        try {
            return new String(bArrArray, 0, iLimit, e.ASCII);
        } catch (UnsupportedEncodingException e10) {
            throw new RuntimeException(e10);
        }
    }

    public final f Sudif(ByteBuffer byteBuffer) throws Sudnew {
        f fVar;
        int i10 = this.f16074Suddo;
        String strSuddo = Suddo(byteBuffer);
        if (strSuddo == null) {
            throw new Sudif(byteBuffer.capacity() + 128);
        }
        String[] strArrSplit = strSuddo.split(" ", 3);
        if (strArrSplit.length != 3) {
            throw new Sudnew();
        }
        if (i10 == 1) {
            if (!"101".equals(strArrSplit[1])) {
                throw new Sudnew("Invalid status code received: " + strArrSplit[1] + " Status line: " + strSuddo);
            }
            if (!"HTTP/1.1".equalsIgnoreCase(strArrSplit[0])) {
                throw new Sudnew("Invalid status line received: " + strArrSplit[0] + " Status line: " + strSuddo);
            }
            c cVar = new c();
            Short.parseShort(strArrSplit[1]);
            cVar.f33039Sudif = strArrSplit[2];
            fVar = cVar;
        } else {
            if (!"GET".equalsIgnoreCase(strArrSplit[0])) {
                throw new Sudnew("Invalid request method received: " + strArrSplit[0] + " Status line: " + strSuddo);
            }
            if (!"HTTP/1.1".equalsIgnoreCase(strArrSplit[2])) {
                throw new Sudnew("Invalid status line received: " + strArrSplit[2] + " Status line: " + strSuddo);
            }
            d dVar = new d();
            String str = strArrSplit[1];
            if (str == null) {
                throw new IllegalArgumentException("http resource descriptor must not be null");
            }
            dVar.f33040Sudif = str;
            fVar = dVar;
        }
        String strSuddo2 = Suddo(byteBuffer);
        while (strSuddo2 != null && strSuddo2.length() > 0) {
            String[] strArrSplit2 = strSuddo2.split(":", 2);
            if (strArrSplit2.length != 2) {
                throw new Sudnew("not an http header");
            }
            if (fVar.f33041Suddo.containsKey(strArrSplit2[0])) {
                fVar.f33041Suddo.put(strArrSplit2[0], fVar.Suddo(strArrSplit2[0]) + "; " + strArrSplit2[1].replaceFirst("^ +", ""));
            } else {
                fVar.f33041Suddo.put(strArrSplit2[0], strArrSplit2[1].replaceFirst("^ +", ""));
            }
            strSuddo2 = Suddo(byteBuffer);
        }
        if (strSuddo2 != null) {
            return fVar;
        }
        throw new Sudif();
    }
}
