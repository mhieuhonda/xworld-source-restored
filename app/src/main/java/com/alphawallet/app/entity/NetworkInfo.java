package com.alphawallet.app.entity;

/* JADX INFO: loaded from: classes3.dex */
public class NetworkInfo extends com.alphawallet.ethereum.NetworkInfo {
    private final String BLOCKSCOUT_API;
    private final String ETHERSCAN_API;
    private final String MATIC_API;
    private final String OKX_API;
    private final String PALM_API;
    public String backupNodeUrl;
    public String etherscanAPI;

    public NetworkInfo(String str, String str2, String str3, String str4, long j10, String str5, String str6, boolean z10) {
        super(str, str2, str3, str4, j10, z10);
        this.ETHERSCAN_API = ".etherscan.";
        this.BLOCKSCOUT_API = "blockscout";
        this.MATIC_API = "polygonscan";
        this.OKX_API = "oklink";
        this.PALM_API = "explorer.palm";
        this.backupNodeUrl = str5;
        this.etherscanAPI = str6;
    }

    public String getShortName() {
        int iIndexOf = this.name.indexOf(" (Test)");
        return iIndexOf > 0 ? this.name.substring(0, iIndexOf) : this.name.length() > 10 ? this.symbol : this.name;
    }

    public NetworkInfo(String str, String str2, String str3, String str4, long j10, String str5, String str6) {
        super(str, str2, str3, str4, j10, false);
        this.ETHERSCAN_API = ".etherscan.";
        this.BLOCKSCOUT_API = "blockscout";
        this.MATIC_API = "polygonscan";
        this.OKX_API = "oklink";
        this.PALM_API = "explorer.palm";
        this.backupNodeUrl = str5;
        this.etherscanAPI = str6;
    }
}
