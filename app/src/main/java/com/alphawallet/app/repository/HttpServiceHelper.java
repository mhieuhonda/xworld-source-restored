package com.alphawallet.app.repository;

import android.text.TextUtils;
import okhttp3.Request;
import rm.b;

/* JADX INFO: loaded from: classes3.dex */
public class HttpServiceHelper {
    public static void addRequiredCredentials(long j10, b bVar, String str, String str2, boolean z10) {
        String url = bVar.getUrl();
        if ((j10 == com.alphawallet.ethereum.EthereumNetworkBase.KLAYTN_BAOBAB_ID || j10 == com.alphawallet.ethereum.EthereumNetworkBase.KLAYTN_ID) && z10) {
            bVar.addHeader("x-chain-id", Long.toString(j10));
            bVar.addHeader("Authorization", "Basic " + str);
            return;
        }
        if (url == null || !z10 || !url.contains(EthereumNetworkBase.INFURA_DOMAIN) || TextUtils.isEmpty(str2)) {
            return;
        }
        bVar.addHeader("Authorization", "Basic " + str2);
    }

    public static void addRequiredCredentials(long j10, Request.Builder builder, String str, String str2, boolean z10, boolean z11) {
        if ((j10 == com.alphawallet.ethereum.EthereumNetworkBase.KLAYTN_BAOBAB_ID || j10 == com.alphawallet.ethereum.EthereumNetworkBase.KLAYTN_ID) && z10) {
            builder.addHeader("x-chain-id", Long.toString(j10));
            builder.addHeader("Authorization", "Basic " + str);
            return;
        }
        if (z11 && z10 && !TextUtils.isEmpty(str2)) {
            builder.addHeader("Authorization", "Basic " + str2);
        }
    }
}
