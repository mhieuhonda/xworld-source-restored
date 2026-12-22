package com.alphawallet.app.web3.entity;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.alphawallet.app.util.Hex;

/* JADX INFO: loaded from: classes3.dex */
public class Address implements Parcelable {
    private final String value;
    public static final Address EMPTY = new Address("0000000000000000000000000000000000000000");
    public static final Parcelable.Creator<Address> CREATOR = new Parcelable.Creator<Address>() { // from class: com.alphawallet.app.web3.entity.Address.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public Address createFromParcel(Parcel parcel) {
            return new Address(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public Address[] newArray(int i10) {
            return new Address[i10];
        }
    };

    public Address(@NonNull String str) {
        String lowerCase = str.toLowerCase();
        lowerCase = Hex.containsHexPrefix(lowerCase) ? Hex.cleanHexPrefix(lowerCase) : lowerCase;
        if (TextUtils.isEmpty(lowerCase)) {
            throw new IllegalArgumentException("Address can't null.");
        }
        this.value = lowerCase;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        return (obj instanceof Address) && this.value.equalsIgnoreCase(((Address) obj).value);
    }

    public int hashCode() {
        return this.value.hashCode();
    }

    public String toString() {
        return "0x" + this.value;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.value);
    }

    public Address(Parcel parcel) {
        this.value = parcel.readString();
    }
}
