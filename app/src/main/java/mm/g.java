package mm;

import org.web3j.abi.datatypes.n;
import org.web3j.abi.datatypes.r;

/* JADX INFO: loaded from: classes7.dex */
public abstract class g extends h {
    public g(Number number) {
        super(number);
    }

    @Override // mm.h, org.web3j.abi.datatypes.s
    public /* bridge */ /* synthetic */ int bytes32PaddedLength() {
        return r.a(this);
    }

    @Override // mm.h
    public abstract n toSolidityType();
}
