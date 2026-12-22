package pro.xworld.app.ui.wc;

import android.os.Build;
import com.reown.walletkit.client.Wallet;
import j$.util.Collection;
import j$.util.function.Function$CC;
import j$.util.stream.Collectors;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.function.Function;

/* JADX INFO: loaded from: classes8.dex */
public class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f41262a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f41263b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f41264c = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f41265d = new ArrayList();

    public final List c(List list) {
        if (Build.VERSION.SDK_INT >= 24) {
            return (List) Collection.EL.stream(list).map(new Function() { // from class: pro.xworld.app.ui.wc.l
                @Override // java.util.function.Function
                /* JADX INFO: renamed from: andThen */
                public /* synthetic */ Function mo4908andThen(Function function) {
                    return Function$CC.$default$andThen(this, function);
                }

                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    String str = (String) obj;
                    return str.substring(0, str.lastIndexOf(":"));
                }

                public /* synthetic */ Function compose(Function function) {
                    return Function$CC.$default$compose(this, function);
                }
            }).collect(Collectors.toList());
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            arrayList.add(str.substring(0, str.lastIndexOf(":")));
        }
        return arrayList;
    }

    public final List d(List list) {
        if (Build.VERSION.SDK_INT >= 24) {
            return (List) Collection.EL.stream(list).map(new Function() { // from class: pro.xworld.app.ui.wc.m
                @Override // java.util.function.Function
                /* JADX INFO: renamed from: andThen */
                public /* synthetic */ Function mo4908andThen(Function function) {
                    return Function$CC.$default$andThen(this, function);
                }

                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    String str = (String) obj;
                    return str.substring(str.lastIndexOf(":") + 1);
                }

                public /* synthetic */ Function compose(Function function) {
                    return Function$CC.$default$compose(this, function);
                }
            }).collect(Collectors.toList());
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            arrayList.add(str.substring(str.lastIndexOf(":") + 1));
        }
        return arrayList;
    }

    public List<String> getChains() {
        return this.f41262a;
    }

    public List<String> getEvents() {
        return this.f41264c;
    }

    public List<String> getMethods() {
        return this.f41263b;
    }

    public List<String> getWallets() {
        return new ArrayList(new HashSet(this.f41265d));
    }

    public void parseProposal(Map<String, Wallet.Model.h.a> map) {
        for (Map.Entry<String, Wallet.Model.h.a> entry : map.entrySet()) {
            List<String> chains = entry.getValue().getChains();
            if (chains != null) {
                this.f41262a.addAll(chains);
            }
            this.f41263b.addAll(entry.getValue().getMethods());
            this.f41264c.addAll(entry.getValue().getEvents());
        }
    }

    public void parseSession(Map<String, Wallet.Model.h.b> map) {
        for (Map.Entry<String, Wallet.Model.h.b> entry : map.entrySet()) {
            this.f41262a.addAll(c(entry.getValue().getAccounts()));
            this.f41263b.addAll(entry.getValue().getMethods());
            this.f41264c.addAll(entry.getValue().getEvents());
            this.f41265d.addAll(d(entry.getValue().getAccounts()));
        }
    }
}
