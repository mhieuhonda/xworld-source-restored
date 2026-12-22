package mm;

import lm.g1;
import org.web3j.abi.datatypes.n;
import org.web3j.abi.datatypes.r;

/* JADX INFO: loaded from: classes7.dex */
public final class f extends g {
    public f(long j10) {
        super(Long.valueOf(j10));
    }

    @Override // mm.g, mm.h, org.web3j.abi.datatypes.s
    public /* bridge */ /* synthetic */ int bytes32PaddedLength() {
        return r.a(this);
    }

    @Override // mm.g, mm.h
    public n toSolidityType() {
        return new g1(((Long) getValue()).longValue());
    }
}
