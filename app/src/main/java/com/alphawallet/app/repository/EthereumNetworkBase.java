package com.alphawallet.app.repository;

import android.util.LongSparseArray;
import com.alphawallet.app.entity.NetworkInfo;

/* JADX INFO: loaded from: classes3.dex */
public abstract class EthereumNetworkBase implements EthereumNetworkRepositoryType {
    public static final String INFURA_DOMAIN = "infura.io";
    private static final LongSparseArray<NetworkInfo> networkMap = new LongSparseArray<>();

    public static String getDefaultNodeURL(long j10) {
        NetworkInfo networkInfo = networkMap.get(j10);
        return networkInfo != null ? networkInfo.rpcServerUrl : "";
    }

    public static NetworkInfo getNetworkInfo(long j10) {
        return networkMap.get(j10);
    }

    public static String getNodeURLByNetworkId(long j10) {
        NetworkInfo networkInfo = networkMap.get(j10);
        return networkInfo != null ? networkInfo.rpcServerUrl : "";
    }

    public static String getSecondaryNodeURL(long j10) {
        NetworkInfo networkInfo = networkMap.get(j10);
        return networkInfo != null ? networkInfo.backupNodeUrl : "";
    }
}
