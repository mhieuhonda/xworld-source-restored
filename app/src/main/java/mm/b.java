package mm;

import org.web3j.abi.datatypes.r;
import org.web3j.abi.datatypes.s;
import org.web3j.abi.datatypes.v;

/* JADX INFO: loaded from: classes7.dex */
public final class b extends h {
    public b(char c10) {
        super(Character.valueOf(c10));
    }

    @Override // mm.h, org.web3j.abi.datatypes.s
    public /* bridge */ /* synthetic */ int bytes32PaddedLength() {
        return r.a(this);
    }

    @Override // mm.h
    public s toSolidityType() {
        return new v(String.valueOf(getValue()));
    }
}
