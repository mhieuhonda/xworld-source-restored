package jn;

import pro.xworld.app.net.normal.RetrofitClient;
import pro.xworld.app.notify.SAUtils;

/* JADX INFO: loaded from: classes7.dex */
public abstract class d extends RetrofitClient {
    @Override // pro.xworld.app.net.normal.RetrofitClient
    public void call(String str, Integer num, Long l10, String str2) {
        SAUtils.INSTANCE.reportApi(str, num, l10, str2);
    }
}
