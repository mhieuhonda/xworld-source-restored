package com.alphawallet.ethereum;

/* JADX INFO: loaded from: classes3.dex */
public class NetworkInfo {
    public final long chainId;
    public final String etherscanUrl;
    public final boolean isCustom;
    public final String name;
    public final String rpcServerUrl;
    public final String symbol;

    public NetworkInfo(String str, String str2, String str3, String str4, long j10, boolean z10) {
        this.name = str;
        this.symbol = str2;
        this.rpcServerUrl = str3;
        this.etherscanUrl = str4;
        this.chainId = j10;
        this.isCustom = z10;
    }
}
