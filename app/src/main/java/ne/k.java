package ne;

import org.apache.http.ProtocolException;
import qe.q;

/* JADX INFO: loaded from: classes7.dex */
public interface k {
    q getRedirect(org.apache.http.o oVar, org.apache.http.q qVar, org.apache.http.protocol.f fVar) throws ProtocolException;

    boolean isRedirected(org.apache.http.o oVar, org.apache.http.q qVar, org.apache.http.protocol.f fVar) throws ProtocolException;
}
