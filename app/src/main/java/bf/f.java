package bf;

import java.util.Comparator;
import java.util.Date;
import org.apache.http.impl.cookie.BasicClientCookie;

/* JADX INFO: loaded from: classes7.dex */
public class f implements Comparator {
    public static final f INSTANCE = new f();

    public final int a(c cVar) {
        String path = cVar.getPath();
        if (path != null) {
            return path.length();
        }
        return 1;
    }

    @Override // java.util.Comparator
    public int compare(c cVar, c cVar2) {
        int iA = a(cVar2) - a(cVar);
        if (iA == 0 && (cVar instanceof BasicClientCookie) && (cVar2 instanceof BasicClientCookie)) {
            Date creationDate = ((BasicClientCookie) cVar).getCreationDate();
            Date creationDate2 = ((BasicClientCookie) cVar2).getCreationDate();
            if (creationDate != null && creationDate2 != null) {
                return (int) (creationDate.getTime() - creationDate2.getTime());
            }
        }
        return iA;
    }
}
