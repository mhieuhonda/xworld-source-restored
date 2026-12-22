package ne;

import java.util.Date;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public interface f {
    void addCookie(bf.c cVar);

    void clear();

    boolean clearExpired(Date date);

    List<bf.c> getCookies();
}
