package com.alphawallet.app.ui;

import android.graphics.Bitmap;
import com.alphawallet.app.C;
import com.alphawallet.app.web3.entity.Web3Transaction;
import com.alphawallet.token.entity.EthereumMessage;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import pro.xworld.app.net.bean.ChainInfo;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\b\u0010\u0005\u001a\u00020\u0006H&J\b\u0010\u0007\u001a\u00020\u0006H&J\b\u0010\b\u001a\u00020\u0006H&J\u0018\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH&J\u0018\u0010\u000e\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH&J\u0018\u0010\t\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\f\u001a\u00020\rH&J\u0018\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\f\u001a\u00020\rH&J\u0010\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u0013H&J\b\u0010\u0014\u001a\u00020\rH&J\n\u0010\u0015\u001a\u0004\u0018\u00010\u0013H&J\n\u0010\u0016\u001a\u0004\u0018\u00010\u0017H&¨\u0006\u0018À\u0006\u0003"}, d2 = {"Lcom/alphawallet/app/ui/DappBrowser;", "", "canGoBack", "", "canGoForward", "goBack", "", "goForward", "reload", "signReject", C.Key.TRANSACTION, "Lcom/alphawallet/app/web3/entity/Web3Transaction;", "dappUrl", "", "signConfirm", "message", "Lcom/alphawallet/token/entity/EthereumMessage;", "switchChain", "chainInfo", "Lpro/xworld/app/net/bean/ChainInfo;", "getUrl", "getChain", "getIcon", "Landroid/graphics/Bitmap;", "app_prodGpRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface DappBrowser {
    boolean canGoBack();

    boolean canGoForward();

    ChainInfo getChain();

    Bitmap getIcon();

    @NotNull
    String getUrl();

    void goBack();

    void goForward();

    void reload();

    void signConfirm(@NotNull Web3Transaction transaction, @NotNull String dappUrl);

    void signConfirm(@NotNull EthereumMessage message, @NotNull String dappUrl);

    void signReject(@NotNull Web3Transaction transaction, @NotNull String dappUrl);

    void signReject(@NotNull EthereumMessage message, @NotNull String dappUrl);

    void switchChain(@NotNull ChainInfo chainInfo);
}
