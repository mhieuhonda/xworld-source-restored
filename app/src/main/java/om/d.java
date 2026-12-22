package om;

import java.math.BigInteger;
import java.util.List;
import um.j;

/* JADX INFO: loaded from: classes7.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f34373a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f34374b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public List f34375c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f34376d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public BigInteger f34377e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public BigInteger f34378f;

    public d(List<String> list, String str, BigInteger bigInteger, BigInteger bigInteger2) {
        this.f34375c = list;
        this.f34376d = str;
        this.f34377e = bigInteger;
        this.f34378f = bigInteger2;
    }

    public final String a(BigInteger bigInteger) {
        if (bigInteger != null) {
            return j.encodeQuantity(bigInteger);
        }
        return null;
    }

    public String getFrom() {
        return this.f34373a;
    }

    public String getPayload() {
        return this.f34376d;
    }

    public String getPriority() {
        return a(this.f34377e);
    }

    public String getTo() {
        return this.f34374b;
    }

    public List<String> getTopics() {
        return this.f34375c;
    }

    public String getTtl() {
        return a(this.f34378f);
    }

    public d(String str, String str2, List<String> list, String str3, BigInteger bigInteger, BigInteger bigInteger2) {
        this.f34373a = str;
        this.f34374b = str2;
        this.f34375c = list;
        this.f34376d = str3;
        this.f34377e = bigInteger;
        this.f34378f = bigInteger2;
    }
}
