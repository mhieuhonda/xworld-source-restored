package pm;

import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public class d1 extends org.web3j.protocol.core.m {
    public Integer getPending() {
        return Integer.valueOf(um.j.decodeQuantity((String) ((Map) getResult()).get("pending")).intValue());
    }

    public Integer getQueued() {
        return Integer.valueOf(um.j.decodeQuantity((String) ((Map) getResult()).get("queued")).intValue());
    }
}
