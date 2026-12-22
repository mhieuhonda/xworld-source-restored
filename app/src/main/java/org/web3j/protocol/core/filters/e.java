package org.web3j.protocol.core.filters;

import j$.util.Optional;
import java.io.IOException;
import java.math.BigInteger;
import java.util.List;
import org.web3j.protocol.core.l;
import pm.d0;
import pm.p;

/* JADX INFO: loaded from: classes7.dex */
public class e extends d {
    protected final om.a ethFilter;

    public e(org.web3j.protocol.f fVar, b bVar, om.a aVar) {
        super(fVar, bVar);
        this.ethFilter = aVar;
    }

    @Override // org.web3j.protocol.core.filters.d
    public Optional<l> getFilterLogs(BigInteger bigInteger) {
        return Optional.of(this.web3j.ethGetFilterLogs(bigInteger));
    }

    @Override // org.web3j.protocol.core.filters.d
    public void process(List<d0.c> list) {
        for (d0.c cVar : list) {
            if (!(cVar instanceof d0.b)) {
                throw new FilterException("Unexpected result type: " + cVar.get() + " required LogObject");
            }
            this.callback.onEvent(((d0.b) cVar).get());
        }
    }

    @Override // org.web3j.protocol.core.filters.d
    public p sendRequest() throws IOException {
        return (p) this.web3j.ethNewFilter(this.ethFilter).send();
    }
}
