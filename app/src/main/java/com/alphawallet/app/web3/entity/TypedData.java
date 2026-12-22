package com.alphawallet.app.web3.entity;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes3.dex */
public class TypedData implements Parcelable {
    public static final Parcelable.Creator<TypedData> CREATOR = new Parcelable.Creator<TypedData>() { // from class: com.alphawallet.app.web3.entity.TypedData.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public TypedData createFromParcel(Parcel parcel) {
            return new TypedData(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public TypedData[] newArray(int i10) {
            return new TypedData[i10];
        }
    };
    public final Object data;
    public final String name;
    public final String type;

    public TypedData(String str, String str2, Object obj) {
        this.name = str;
        this.type = str2;
        this.data = obj;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.name);
        parcel.writeString(this.type);
        parcel.writeSerializable(this.data.getClass());
        parcel.writeValue(this.data);
    }

    public TypedData(Parcel parcel) {
        this.name = parcel.readString();
        this.type = parcel.readString();
        this.data = parcel.readValue(((Class) parcel.readSerializable()).getClassLoader());
    }
}
