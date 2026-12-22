package org.web3j.protocol.core.filters;

import j$.util.Optional;
import java.io.IOException;
import java.math.BigInteger;
import java.util.List;
import org.web3j.protocol.core.l;
import pm.d0;
import pm.p;

/* JADX INFO: loaded from: classes7.dex */
public class f extends d {
    public f(org.web3j.protocol.f fVar, b bVar) {
        super(fVar, bVar);
    }

    @Override // org.web3j.protocol.core.filters.d
    public Optional<l> getFilterLogs(BigInteger bigInteger) {
        return Optional.empty();
    }

    @Override // org.web3j.protocol.core.filters.d
    public void process(List<d0.c> list) {
        for (d0.c cVar : list) {
            if (!(cVar instanceof d0.a)) {
                throw new FilterException("Unexpected result type: " + cVar.get() + ", required Hash");
            }
            this.callback.onEvent(((d0.a) cVar).get());
        }
    }

    @Override // org.web3j.protocol.core.filters.d
    public p sendRequest() throws IOException {
        return (p) this.web3j.ethNewPendingTransactionFilter().send();
    }
}
