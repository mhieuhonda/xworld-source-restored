package c0;

import b0.i0;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public abstract class c implements a {

    /* JADX INFO: renamed from: Sudif, reason: collision with root package name */
    public final int f16371Sudif;
    public ByteBuffer Sudfor = ByteBuffer.allocate(0);

    /* JADX INFO: renamed from: Suddo, reason: collision with root package name */
    public boolean f16370Suddo = true;
    public boolean Sudint = false;
    public boolean Sudnew = false;
    public boolean Sudtry = false;
    public boolean Sudbyte = false;

    public c(int i10) {
        this.f16371Sudif = i10;
    }

    public abstract void Suddo();

    public void Suddo(ByteBuffer byteBuffer) {
        this.Sudfor = byteBuffer;
    }

    @Override // c0.a
    public ByteBuffer d() {
        return this.Sudfor;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            c cVar = (c) obj;
            if (this.f16370Suddo != cVar.f16370Suddo || this.Sudint != cVar.Sudint || this.Sudnew != cVar.Sudnew || this.Sudtry != cVar.Sudtry || this.Sudbyte != cVar.Sudbyte || this.f16371Sudif != cVar.f16371Sudif) {
                return false;
            }
            ByteBuffer byteBuffer = this.Sudfor;
            ByteBuffer byteBuffer2 = cVar.Sudfor;
            if (byteBuffer != null) {
                return byteBuffer.equals(byteBuffer2);
            }
            if (byteBuffer2 == null) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iSuddo = (i0.Suddo(this.f16371Sudif) + ((this.f16370Suddo ? 1 : 0) * 31)) * 31;
        ByteBuffer byteBuffer = this.Sudfor;
        return ((((((((iSuddo + (byteBuffer != null ? byteBuffer.hashCode() : 0)) * 31) + (this.Sudint ? 1 : 0)) * 31) + (this.Sudnew ? 1 : 0)) * 31) + (this.Sudtry ? 1 : 0)) * 31) + (this.Sudbyte ? 1 : 0);
    }

    public String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder("Framedata{ optcode:");
        switch (this.f16371Sudif) {
            case 1:
                str = "CONTINUOUS";
                break;
            case 2:
                str = "TEXT";
                break;
            case 3:
                str = "BINARY";
                break;
            case 4:
                str = "PING";
                break;
            case 5:
                str = "PONG";
                break;
            case 6:
                str = "CLOSING";
                break;
            default:
                str = kotlinx.serialization.json.internal.b.NULL;
                break;
        }
        sb2.append(str);
        sb2.append(", fin:");
        sb2.append(this.f16370Suddo);
        sb2.append(", rsv1:");
        sb2.append(this.Sudnew);
        sb2.append(", rsv2:");
        sb2.append(this.Sudtry);
        sb2.append(", rsv3:");
        sb2.append(this.Sudbyte);
        sb2.append(", payloadlength:[pos:");
        sb2.append(this.Sudfor.position());
        sb2.append(", len:");
        sb2.append(this.Sudfor.remaining());
        sb2.append("], payload:");
        sb2.append(this.Sudfor.remaining() > 1000 ? "(too big to display)" : new String(this.Sudfor.array()));
        sb2.append(kotlinx.serialization.json.internal.b.END_OBJ);
        return sb2.toString();
    }
}
