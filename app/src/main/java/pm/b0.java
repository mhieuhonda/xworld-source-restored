package pm;

import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class b0 extends org.web3j.protocol.core.m {
    public String getBoundaryCondition() {
        return (String) ((List) getResult()).get(2);
    }

    public String getCurrentBlockHeaderPowHash() {
        return (String) ((List) getResult()).get(0);
    }

    public String getSeedHashForDag() {
        return (String) ((List) getResult()).get(1);
    }
}
