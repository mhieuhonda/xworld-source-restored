package mm;

import org.web3j.abi.datatypes.n;
import org.web3j.abi.datatypes.r;

/* JADX INFO: loaded from: classes7.dex */
public class d extends g {
    public d(float f10) {
        super(Float.valueOf(f10));
    }

    @Override // mm.g, mm.h, org.web3j.abi.datatypes.s
    public /* bridge */ /* synthetic */ int bytes32PaddedLength() {
        return r.a(this);
    }

    @Override // mm.g, mm.h
    public n toSolidityType() {
        throw new UnsupportedOperationException("Fixed types are not supported");
    }
}
