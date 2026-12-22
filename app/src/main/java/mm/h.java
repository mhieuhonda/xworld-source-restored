package mm;

import j$.util.Objects;
import java.io.Serializable;
import org.web3j.abi.datatypes.r;
import org.web3j.abi.datatypes.s;

/* JADX INFO: loaded from: classes7.dex */
public abstract class h implements s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f33250a = getClass().getSimpleName().toLowerCase();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Serializable f33251b;

    public h(Serializable serializable) {
        this.f33251b = serializable;
    }

    @Override // org.web3j.abi.datatypes.s
    public /* bridge */ /* synthetic */ int bytes32PaddedLength() {
        return r.a(this);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            h hVar = (h) obj;
            if (this.f33250a.equals(hVar.f33250a) && this.f33251b.equals(hVar.f33251b)) {
                return true;
            }
        }
        return false;
    }

    @Override // org.web3j.abi.datatypes.s
    public String getTypeAsString() {
        return this.f33250a;
    }

    public int hashCode() {
        return Objects.hash(this.f33250a, this.f33251b);
    }

    public abstract s toSolidityType();

    @Override // org.web3j.abi.datatypes.s
    public Serializable getValue() {
        return this.f33251b;
    }
}
