package vg;

import java.security.cert.CRL;
import java.util.Collection;
import org.bouncycastle.util.StoreException;
import org.bouncycastle.util.p;
import org.bouncycastle.util.q;

/* JADX INFO: loaded from: classes7.dex */
public interface a extends q {
    @Override // org.bouncycastle.util.q
    Collection<CRL> getMatches(p pVar) throws StoreException;
}
