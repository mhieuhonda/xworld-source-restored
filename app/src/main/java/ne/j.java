package ne;

import java.net.URI;
import org.apache.http.ProtocolException;
import org.apache.http.q;

/* JADX INFO: loaded from: classes7.dex */
public interface j {
    URI getLocationURI(q qVar, org.apache.http.protocol.f fVar) throws ProtocolException;

    boolean isRedirectRequested(q qVar, org.apache.http.protocol.f fVar);
}
