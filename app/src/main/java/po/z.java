package po;

import java.net.Inet4Address;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.List;
import okhttp3.Dns;
import tech.sud.logger.LogUtils;

/* JADX INFO: loaded from: classes8.dex */
public final class z implements Dns {

    /* JADX INFO: renamed from: Suddo, reason: collision with root package name */
    public final String f37843Suddo;

    public z() {
        this.f37843Suddo = "Ipv4PreferredDns";
    }

    @Override // okhttp3.Dns
    public final List lookup(String str) throws UnknownHostException {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        InetAddress[] allByName = InetAddress.getAllByName(str);
        if (allByName != null) {
            for (int i10 = 0; i10 < allByName.length; i10++) {
                InetAddress inetAddress = allByName[i10];
                if (i10 == 0) {
                    LogUtils.file(this.f37843Suddo, "okhttp dns 原本应该连的地址:" + inetAddress.toString());
                }
                if (inetAddress instanceof Inet4Address) {
                    arrayList2.add(inetAddress);
                } else {
                    arrayList3.add(inetAddress);
                }
            }
        }
        arrayList.addAll(arrayList2);
        arrayList.addAll(arrayList3);
        if (arrayList.isEmpty()) {
            throw new UnknownHostException("No IP addresses found for " + str);
        }
        LogUtils.file(this.f37843Suddo, "okhttp dns 调整后要连接的地址:" + ((InetAddress) arrayList.get(0)).toString());
        return arrayList;
    }

    public z(String str) {
        this.f37843Suddo = str;
    }
}
