package mm;

import lm.k;
import org.web3j.abi.datatypes.r;
import org.web3j.abi.datatypes.s;

/* JADX INFO: loaded from: classes7.dex */
public final class a extends h {
    public a(byte b10) {
        super(Byte.valueOf(b10));
    }

    @Override // mm.h, org.web3j.abi.datatypes.s
    public /* bridge */ /* synthetic */ int bytes32PaddedLength() {
        return r.a(this);
    }

    @Override // mm.h
    public s toSolidityType() {
        return new k(new byte[]{((Byte) getValue()).byteValue()});
    }
}
