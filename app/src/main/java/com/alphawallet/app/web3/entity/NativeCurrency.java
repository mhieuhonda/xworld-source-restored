package com.alphawallet.app.web3.entity;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes3.dex */
public class NativeCurrency implements Parcelable {
    public static final Parcelable.Creator<NativeCurrency> CREATOR = new Parcelable.Creator<NativeCurrency>() { // from class: com.alphawallet.app.web3.entity.NativeCurrency.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public NativeCurrency createFromParcel(Parcel parcel) {
            return new NativeCurrency(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public NativeCurrency[] newArray(int i10) {
            return new NativeCurrency[i10];
        }
    };
    public int decimals;
    public String name;
    public String symbol;

    public NativeCurrency(String str, String str2, int i10) {
        this.name = str;
        this.symbol = str2;
        this.decimals = i10;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.name);
        parcel.writeString(this.symbol);
        parcel.writeInt(this.decimals);
    }

    public NativeCurrency(Parcel parcel) {
        this.name = parcel.readString();
        this.symbol = parcel.readString();
        this.decimals = parcel.readInt();
    }
}
