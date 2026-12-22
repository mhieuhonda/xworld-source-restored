package androidx.versionedparcelable;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.SparseIntArray;

/* JADX INFO: loaded from: classes3.dex */
public class a extends VersionedParcel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SparseIntArray f15512a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Parcel f15513b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f15514c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f15515d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f15516e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f15517f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f15518g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f15519h;

    public a(Parcel parcel) {
        this(parcel, parcel.dataPosition(), parcel.dataSize(), "", new androidx.collection.a(), new androidx.collection.a(), new androidx.collection.a());
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public void closeField() {
        int i10 = this.f15517f;
        if (i10 >= 0) {
            int i11 = this.f15512a.get(i10);
            int iDataPosition = this.f15513b.dataPosition();
            this.f15513b.setDataPosition(i11);
            this.f15513b.writeInt(iDataPosition - i11);
            this.f15513b.setDataPosition(iDataPosition);
        }
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public VersionedParcel createSubParcel() {
        Parcel parcel = this.f15513b;
        int iDataPosition = parcel.dataPosition();
        int i10 = this.f15518g;
        if (i10 == this.f15514c) {
            i10 = this.f15515d;
        }
        return new a(parcel, iDataPosition, i10, this.f15516e + "  ", this.mReadCache, this.mWriteCache, this.mParcelizerCache);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public boolean readBoolean() {
        return this.f15513b.readInt() != 0;
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public Bundle readBundle() {
        return this.f15513b.readBundle(getClass().getClassLoader());
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public byte[] readByteArray() {
        int i10 = this.f15513b.readInt();
        if (i10 < 0) {
            return null;
        }
        byte[] bArr = new byte[i10];
        this.f15513b.readByteArray(bArr);
        return bArr;
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public CharSequence readCharSequence() {
        return (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(this.f15513b);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public double readDouble() {
        return this.f15513b.readDouble();
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public boolean readField(int i10) {
        while (this.f15518g < this.f15515d) {
            int i11 = this.f15519h;
            if (i11 == i10) {
                return true;
            }
            if (String.valueOf(i11).compareTo(String.valueOf(i10)) > 0) {
                return false;
            }
            this.f15513b.setDataPosition(this.f15518g);
            int i12 = this.f15513b.readInt();
            this.f15519h = this.f15513b.readInt();
            this.f15518g += i12;
        }
        return this.f15519h == i10;
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public float readFloat() {
        return this.f15513b.readFloat();
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public int readInt() {
        return this.f15513b.readInt();
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public long readLong() {
        return this.f15513b.readLong();
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public <T extends Parcelable> T readParcelable() {
        return (T) this.f15513b.readParcelable(getClass().getClassLoader());
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public String readString() {
        return this.f15513b.readString();
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public IBinder readStrongBinder() {
        return this.f15513b.readStrongBinder();
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public void setOutputField(int i10) {
        closeField();
        this.f15517f = i10;
        this.f15512a.put(i10, this.f15513b.dataPosition());
        writeInt(0);
        writeInt(i10);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public void writeBoolean(boolean z10) {
        this.f15513b.writeInt(z10 ? 1 : 0);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public void writeBundle(Bundle bundle) {
        this.f15513b.writeBundle(bundle);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public void writeByteArray(byte[] bArr) {
        if (bArr == null) {
            this.f15513b.writeInt(-1);
        } else {
            this.f15513b.writeInt(bArr.length);
            this.f15513b.writeByteArray(bArr);
        }
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public void writeCharSequence(CharSequence charSequence) {
        TextUtils.writeToParcel(charSequence, this.f15513b, 0);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public void writeDouble(double d10) {
        this.f15513b.writeDouble(d10);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public void writeFloat(float f10) {
        this.f15513b.writeFloat(f10);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public void writeInt(int i10) {
        this.f15513b.writeInt(i10);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public void writeLong(long j10) {
        this.f15513b.writeLong(j10);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public void writeParcelable(Parcelable parcelable) {
        this.f15513b.writeParcelable(parcelable, 0);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public void writeString(String str) {
        this.f15513b.writeString(str);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public void writeStrongBinder(IBinder iBinder) {
        this.f15513b.writeStrongBinder(iBinder);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public void writeStrongInterface(IInterface iInterface) {
        this.f15513b.writeStrongInterface(iInterface);
    }

    public a(Parcel parcel, int i10, int i11, String str, androidx.collection.a aVar, androidx.collection.a aVar2, androidx.collection.a aVar3) {
        super(aVar, aVar2, aVar3);
        this.f15512a = new SparseIntArray();
        this.f15517f = -1;
        this.f15519h = -1;
        this.f15513b = parcel;
        this.f15514c = i10;
        this.f15515d = i11;
        this.f15518g = i10;
        this.f15516e = str;
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public void writeByteArray(byte[] bArr, int i10, int i11) {
        if (bArr != null) {
            this.f15513b.writeInt(bArr.length);
            this.f15513b.writeByteArray(bArr, i10, i11);
        } else {
            this.f15513b.writeInt(-1);
        }
    }
}
