package pro.xworld.app.ui.wc;

import android.os.Parcel;
import android.os.Parcelable;
import com.reown.android.Core;
import com.reown.walletkit.client.Wallet;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public class WalletConnectV2SessionItem extends p1 implements Parcelable {
    public static final Parcelable.Creator<WalletConnectV2SessionItem> CREATOR = new a();
    public List<String> chains;
    public List<String> events;
    public List<String> methods;
    public boolean settled;
    public List<String> wallets;

    public class a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public WalletConnectV2SessionItem createFromParcel(Parcel parcel) {
            return new WalletConnectV2SessionItem(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public WalletConnectV2SessionItem[] newArray(int i10) {
            return new WalletConnectV2SessionItem[0];
        }
    }

    public WalletConnectV2SessionItem(Wallet.Model.l lVar) {
        this.chains = new ArrayList();
        this.wallets = new ArrayList();
        this.methods = new ArrayList();
        this.events = new ArrayList();
        Core.Model.AppMetaData metaData = lVar.getMetaData();
        Objects.requireNonNull(metaData);
        this.name = metaData.getName();
        Core.Model.AppMetaData metaData2 = lVar.getMetaData();
        Objects.requireNonNull(metaData2);
        this.des = metaData2.getDescription();
        Core.Model.AppMetaData metaData3 = lVar.getMetaData();
        Objects.requireNonNull(metaData3);
        this.url = metaData3.getUrl();
        this.icon = lVar.getMetaData().getIcons().isEmpty() ? null : lVar.getMetaData().getIcons().get(0);
        this.sessionId = lVar.getTopic();
        this.localSessionId = lVar.getTopic();
        this.settled = true;
        n nVar = new n();
        nVar.parseSession(lVar.getNamespaces());
        this.chains = nVar.getChains();
        this.wallets = nVar.getWallets();
        this.methods = nVar.getMethods();
        this.events = nVar.getEvents();
    }

    public static WalletConnectV2SessionItem from(Wallet.Model.p pVar) {
        WalletConnectV2SessionItem walletConnectV2SessionItem = new WalletConnectV2SessionItem();
        walletConnectV2SessionItem.name = pVar.getName();
        walletConnectV2SessionItem.des = pVar.getDescription();
        walletConnectV2SessionItem.url = pVar.getUrl();
        walletConnectV2SessionItem.icon = pVar.getIcons().isEmpty() ? null : pVar.getIcons().get(0).toString();
        walletConnectV2SessionItem.sessionId = pVar.getProposerPublicKey();
        walletConnectV2SessionItem.settled = false;
        n nVar = new n();
        nVar.parseProposal(pVar.getRequiredNamespaces());
        walletConnectV2SessionItem.chains.addAll(nVar.getChains());
        walletConnectV2SessionItem.methods.addAll(nVar.getMethods());
        walletConnectV2SessionItem.events.addAll(nVar.getEvents());
        return walletConnectV2SessionItem;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.name);
        parcel.writeString(this.des);
        parcel.writeString(this.url);
        parcel.writeString(this.icon);
        parcel.writeString(this.sessionId);
        parcel.writeString(this.localSessionId);
        parcel.writeInt(this.settled ? 1 : 0);
        parcel.writeStringList(this.chains);
        parcel.writeStringList(this.wallets);
        parcel.writeStringList(this.methods);
        parcel.writeStringList(this.events);
    }

    public WalletConnectV2SessionItem(Parcel parcel) {
        this.chains = new ArrayList();
        this.wallets = new ArrayList();
        this.methods = new ArrayList();
        this.events = new ArrayList();
        this.name = parcel.readString();
        this.des = parcel.readString();
        this.url = parcel.readString();
        this.icon = parcel.readString();
        this.sessionId = parcel.readString();
        this.localSessionId = parcel.readString();
        this.settled = parcel.readInt() == 1;
        parcel.readStringList(this.chains);
        parcel.readStringList(this.wallets);
        parcel.readStringList(this.methods);
        parcel.readStringList(this.events);
    }

    public WalletConnectV2SessionItem() {
        this.chains = new ArrayList();
        this.wallets = new ArrayList();
        this.methods = new ArrayList();
        this.events = new ArrayList();
    }
}
