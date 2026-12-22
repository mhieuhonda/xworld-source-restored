package om;

import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class a extends b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public org.web3j.protocol.core.e f34364c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public org.web3j.protocol.core.e f34365d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f34366e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public List f34367f;

    public a() {
    }

    public List<String> getAddress() {
        return this.f34367f;
    }

    public String getBlockHash() {
        return this.f34366e;
    }

    public org.web3j.protocol.core.e getFromBlock() {
        return this.f34364c;
    }

    public org.web3j.protocol.core.e getToBlock() {
        return this.f34365d;
    }

    public a(org.web3j.protocol.core.e eVar, org.web3j.protocol.core.e eVar2, List<String> list) {
        this.f34364c = eVar;
        this.f34365d = eVar2;
        this.f34367f = list;
    }

    public a(org.web3j.protocol.core.e eVar, org.web3j.protocol.core.e eVar2, String str) {
        this(eVar, eVar2, (List<String>) Collections.singletonList(str));
    }

    public a(String str) {
        this.f34366e = str;
    }

    public a(String str, String str2) {
        this((org.web3j.protocol.core.e) null, (org.web3j.protocol.core.e) null, (List<String>) Collections.singletonList(str2));
        this.f34366e = str;
    }

    @Override // om.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public a a() {
        return this;
    }
}
