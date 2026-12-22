package af;

import j$.util.DesugarCollections;
import java.util.Collections;
import java.util.List;
import org.apache.http.conn.util.DomainType;

/* JADX INFO: loaded from: classes7.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final DomainType f331a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f332b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f333c;

    public c(DomainType domainType, List<String> list, List<String> list2) {
        this.f331a = (DomainType) jf.a.notNull(domainType, "Domain type");
        this.f332b = DesugarCollections.unmodifiableList((List) jf.a.notNull(list, "Domain suffix rules"));
        this.f333c = DesugarCollections.unmodifiableList(list2 == null ? Collections.EMPTY_LIST : list2);
    }

    public List<String> getExceptions() {
        return this.f333c;
    }

    public List<String> getRules() {
        return this.f332b;
    }

    public DomainType getType() {
        return this.f331a;
    }

    public c(List<String> list, List<String> list2) {
        this(DomainType.UNKNOWN, list, list2);
    }
}
