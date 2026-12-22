package com.alphawallet.app.web3;

import com.alphawallet.app.web3.entity.WalletAddEthereumChainObject;

/* JADX INFO: loaded from: classes3.dex */
public interface OnWalletActionListener {
    void onRequestAccounts(long j10);

    void onWalletSwitchEthereumChain(long j10, WalletAddEthereumChainObject walletAddEthereumChainObject);
}
