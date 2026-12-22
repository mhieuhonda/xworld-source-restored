package mm;

import lm.c1;
import org.web3j.abi.datatypes.n;
import org.web3j.abi.datatypes.r;

/* JADX INFO: loaded from: classes7.dex */
public final class e extends g {
    public e(int i10) {
        super(Integer.valueOf(i10));
    }

    @Override // mm.g, mm.h, org.web3j.abi.datatypes.s
    public /* bridge */ /* synthetic */ int bytes32PaddedLength() {
        return r.a(this);
    }

    @Override // mm.g, mm.h
    public n toSolidityType() {
        return new c1(((Integer) getValue()).intValue());
    }
}
