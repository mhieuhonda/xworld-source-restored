package org.web3j.protocol;

/* JADX INFO: loaded from: classes7.dex */
public enum Network {
    MAINNET("mainnet"),
    ROPSTEN("ropsten"),
    KOVAN("kovan"),
    GORLI("gorli"),
    RINKEBY("rinkeby");

    String network;

    Network(String str) {
        this.network = str;
    }

    public String getNetworkName() {
        return this.network;
    }
}
