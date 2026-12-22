package mm;

import lm.p0;
import org.web3j.abi.datatypes.n;
import org.web3j.abi.datatypes.r;

/* JADX INFO: loaded from: classes7.dex */
public final class i extends g {
    public i(short s10) {
        super(Short.valueOf(s10));
    }

    @Override // mm.g, mm.h, org.web3j.abi.datatypes.s
    public /* bridge */ /* synthetic */ int bytes32PaddedLength() {
        return r.a(this);
    }

    @Override // mm.g, mm.h
    public n toSolidityType() {
        return new p0(((Short) getValue()).shortValue());
    }
}
