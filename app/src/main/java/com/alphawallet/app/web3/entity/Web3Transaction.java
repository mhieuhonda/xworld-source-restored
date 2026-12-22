package com.alphawallet.app.web3.entity;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.alphawallet.app.entity.walletconnect.SignType;
import com.alphawallet.app.repository.EthereumNetworkBase;
import com.alphawallet.app.util.BalanceUtils;
import com.alphawallet.app.util.Hex;
import com.alphawallet.app.walletconnect.entity.WCEthereumTransaction;
import com.facebook.appevents.AppEventsConstants;
import java.math.BigDecimal;
import java.math.BigInteger;
import om.e;

/* JADX INFO: loaded from: classes3.dex */
public class Web3Transaction implements Parcelable {
    public static final Parcelable.Creator<Web3Transaction> CREATOR = new Parcelable.Creator<Web3Transaction>() { // from class: com.alphawallet.app.web3.entity.Web3Transaction.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public Web3Transaction createFromParcel(Parcel parcel) {
            return new Web3Transaction(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public Web3Transaction[] newArray(int i10) {
            return new Web3Transaction[i10];
        }
    };
    public final Address contract;
    public final String description;
    public final BigInteger gas;
    public final BigInteger gasLimit;
    public final BigInteger gasPrice;
    public final long leafPosition;
    public BigInteger maxFeePerGas;
    public BigInteger maxPriorityFeePerGas;
    public final long nonce;
    public final String payload;
    public final Address recipient;
    public final Address sender;
    public final BigInteger value;

    public Web3Transaction(Address address, Address address2, BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, long j10, String str) {
        this.recipient = address2;
        this.sender = address;
        this.contract = address2;
        this.value = bigInteger;
        this.gasPrice = bigInteger2;
        this.gasLimit = bigInteger3;
        BigInteger bigInteger4 = BigInteger.ZERO;
        this.gas = bigInteger4;
        this.nonce = j10;
        this.payload = str;
        this.leafPosition = 0L;
        this.description = null;
        this.maxPriorityFeePerGas = bigInteger4;
        this.maxFeePerGas = bigInteger4;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public SignType getSignType() {
        String str = this.description;
        if (str == null || str.length() != 1 || !Character.isDigit(this.description.charAt(0))) {
            return SignType.SEND_TX;
        }
        return SignType.values()[Integer.parseInt(this.description)];
    }

    public Address getTransactionDestination() {
        Address address = this.contract;
        return address != null ? address : this.recipient;
    }

    public CharSequence getTxDump(long j10) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Recipient: ");
        sb2.append(this.recipient.toString());
        sb2.append(" : ");
        sb2.append("Value: ");
        sb2.append(BalanceUtils.getScaledValueWithLimit(new BigDecimal(this.value), 18L));
        sb2.append(" : ");
        sb2.append("Gas Limit: ");
        sb2.append(this.gasLimit.toString());
        sb2.append(" : ");
        sb2.append("Nonce: ");
        sb2.append(this.nonce);
        sb2.append(" : ");
        if (!TextUtils.isEmpty(this.payload)) {
            sb2.append("Payload: ");
            sb2.append(this.payload);
            sb2.append(" : ");
        }
        sb2.append("Network: ");
        sb2.append(EthereumNetworkBase.getNetworkInfo(j10).getShortName());
        sb2.append(" : ");
        if (isLegacyTransaction()) {
            sb2.append("Gas Price: ");
            sb2.append(BalanceUtils.weiToGwei(this.gasPrice));
            sb2.append(" : ");
            return sb2;
        }
        sb2.append("Max Priority: ");
        sb2.append(BalanceUtils.weiToGwei(this.maxPriorityFeePerGas));
        sb2.append(" : ");
        sb2.append("Max Fee Gas: ");
        sb2.append(BalanceUtils.weiToGwei(this.maxFeePerGas));
        sb2.append(" : ");
        return sb2;
    }

    public e getWeb3jTransaction(String str, long j10) {
        return new e(str, BigInteger.valueOf(j10), this.gasPrice, this.gasLimit, this.recipient.toString(), this.value, this.payload);
    }

    public boolean isBaseTransfer() {
        String str = this.payload;
        return str == null || str.equals("0x");
    }

    public boolean isConstructor() {
        return this.recipient.equals(Address.EMPTY) && this.payload != null;
    }

    public boolean isLegacyTransaction() {
        BigInteger bigInteger = this.gasPrice;
        BigInteger bigInteger2 = BigInteger.ZERO;
        return !bigInteger.equals(bigInteger2) || this.maxFeePerGas.compareTo(bigInteger2) <= 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeParcelable(this.recipient, i10);
        parcel.writeParcelable(this.contract, i10);
        parcel.writeParcelable(this.sender, i10);
        BigInteger bigInteger = this.value;
        if (bigInteger == null) {
            bigInteger = BigInteger.ZERO;
        }
        parcel.writeString(bigInteger.toString());
        BigInteger bigInteger2 = this.gasPrice;
        if (bigInteger2 == null) {
            bigInteger2 = BigInteger.ZERO;
        }
        parcel.writeString(bigInteger2.toString());
        BigInteger bigInteger3 = this.gasLimit;
        if (bigInteger3 == null) {
            bigInteger3 = BigInteger.ZERO;
        }
        parcel.writeString(bigInteger3.toString());
        BigInteger bigInteger4 = this.gas;
        if (bigInteger4 == null) {
            bigInteger4 = BigInteger.ZERO;
        }
        parcel.writeString(bigInteger4.toString());
        BigInteger bigInteger5 = this.maxFeePerGas;
        if (bigInteger5 == null) {
            bigInteger5 = BigInteger.ZERO;
        }
        parcel.writeString(bigInteger5.toString());
        BigInteger bigInteger6 = this.maxPriorityFeePerGas;
        if (bigInteger6 == null) {
            bigInteger6 = BigInteger.ZERO;
        }
        parcel.writeString(bigInteger6.toString());
        parcel.writeLong(this.nonce);
        parcel.writeString(this.payload);
        parcel.writeLong(this.leafPosition);
        parcel.writeString(this.description);
    }

    public Web3Transaction(Address address, Address address2, BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, long j10, String str, String str2) {
        this.sender = null;
        this.recipient = address;
        this.contract = address2;
        this.value = bigInteger;
        this.gasPrice = bigInteger2;
        this.gasLimit = bigInteger3;
        BigInteger bigInteger4 = BigInteger.ZERO;
        this.gas = bigInteger4;
        this.nonce = j10;
        this.payload = str;
        this.leafPosition = 0L;
        this.description = str2;
        this.maxFeePerGas = bigInteger4;
        this.maxPriorityFeePerGas = bigInteger4;
    }

    public Web3Transaction(Address address, Address address2, BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, BigInteger bigInteger4, long j10, String str, String str2) {
        this.recipient = address;
        this.contract = address2;
        this.sender = null;
        this.value = bigInteger;
        BigInteger bigInteger5 = BigInteger.ZERO;
        this.gasPrice = bigInteger5;
        this.gasLimit = bigInteger4;
        this.gas = bigInteger5;
        this.nonce = j10;
        this.payload = str;
        this.leafPosition = 0L;
        this.description = str2;
        this.maxFeePerGas = bigInteger2;
        this.maxPriorityFeePerGas = bigInteger3;
    }

    public Web3Transaction(Address address, Address address2, BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, long j10, String str, long j11) {
        this.recipient = address;
        this.contract = address2;
        this.sender = null;
        this.value = bigInteger;
        this.gasPrice = bigInteger2;
        this.gasLimit = bigInteger3;
        BigInteger bigInteger4 = BigInteger.ZERO;
        this.gas = bigInteger4;
        this.nonce = j10;
        this.payload = str;
        this.leafPosition = j11;
        this.description = null;
        this.maxFeePerGas = bigInteger4;
        this.maxPriorityFeePerGas = bigInteger4;
    }

    public Web3Transaction(Address address, Address address2, Address address3, BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, long j10, String str, long j11) {
        this.recipient = address;
        this.contract = address2;
        this.sender = address3;
        this.value = bigInteger;
        this.gasPrice = bigInteger2;
        this.gasLimit = bigInteger3;
        BigInteger bigInteger4 = BigInteger.ZERO;
        this.gas = bigInteger4;
        this.nonce = j10;
        this.payload = str;
        this.leafPosition = j11;
        this.description = null;
        this.maxFeePerGas = bigInteger4;
        this.maxPriorityFeePerGas = bigInteger4;
    }

    public Web3Transaction(Address address, Address address2, Address address3, BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, BigInteger bigInteger4, long j10, String str, long j11) {
        this.recipient = address;
        this.contract = address2;
        this.sender = address3;
        this.value = bigInteger;
        BigInteger bigInteger5 = BigInteger.ZERO;
        this.gasPrice = bigInteger5;
        this.gasLimit = bigInteger4;
        this.gas = bigInteger5;
        this.nonce = j10;
        this.payload = str;
        this.leafPosition = j11;
        this.description = null;
        this.maxFeePerGas = bigInteger2;
        this.maxPriorityFeePerGas = bigInteger3;
    }

    public Web3Transaction(WCEthereumTransaction wCEthereumTransaction, long j10, SignType signType) {
        String gasPrice = wCEthereumTransaction.getGasPrice();
        String gas = AppEventsConstants.EVENT_PARAM_VALUE_NO;
        String gasPrice2 = gasPrice != null ? wCEthereumTransaction.getGasPrice() : AppEventsConstants.EVENT_PARAM_VALUE_NO;
        String gasLimit = wCEthereumTransaction.getGasLimit() != null ? wCEthereumTransaction.getGasLimit() : AppEventsConstants.EVENT_PARAM_VALUE_NO;
        gas = wCEthereumTransaction.getGas() != null ? wCEthereumTransaction.getGas() : gas;
        String nonce = wCEthereumTransaction.getNonce() != null ? wCEthereumTransaction.getNonce() : "";
        this.recipient = TextUtils.isEmpty(wCEthereumTransaction.getTo()) ? Address.EMPTY : new Address(wCEthereumTransaction.getTo());
        this.contract = null;
        this.sender = TextUtils.isEmpty(wCEthereumTransaction.getFrom()) ? Address.EMPTY : new Address(wCEthereumTransaction.getFrom());
        this.value = wCEthereumTransaction.getValue() == null ? BigInteger.ZERO : Hex.hexToBigInteger(wCEthereumTransaction.getValue(), BigInteger.ZERO);
        BigInteger bigInteger = BigInteger.ZERO;
        this.gasPrice = Hex.hexToBigInteger(gasPrice2, bigInteger);
        this.gasLimit = Hex.hexToBigInteger(gasLimit, bigInteger);
        this.gas = Hex.hexToBigInteger(gas, bigInteger);
        this.maxFeePerGas = Hex.hexToBigInteger(wCEthereumTransaction.getMaxFeePerGas(), bigInteger);
        this.maxPriorityFeePerGas = Hex.hexToBigInteger(wCEthereumTransaction.getMaxPriorityFeePerGas(), bigInteger);
        this.nonce = Hex.hexToLong(nonce, -1);
        this.payload = wCEthereumTransaction.getData();
        this.leafPosition = j10;
        this.description = String.valueOf(signType.ordinal());
    }

    public Web3Transaction(Parcel parcel) {
        this.recipient = (Address) parcel.readParcelable(Address.class.getClassLoader());
        this.contract = (Address) parcel.readParcelable(Address.class.getClassLoader());
        this.sender = (Address) parcel.readParcelable(Address.class.getClassLoader());
        this.value = new BigInteger(parcel.readString());
        this.gasPrice = new BigInteger(parcel.readString());
        this.gasLimit = new BigInteger(parcel.readString());
        this.gas = new BigInteger(parcel.readString());
        this.maxFeePerGas = new BigInteger(parcel.readString());
        this.maxPriorityFeePerGas = new BigInteger(parcel.readString());
        this.nonce = parcel.readLong();
        this.payload = parcel.readString();
        this.leafPosition = parcel.readLong();
        this.description = parcel.readString();
    }
}
