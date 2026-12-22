package va;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import com.vk.silentauth.SilentAuthInfo;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public interface a extends IInterface {
    public static final String DESCRIPTOR = "com.vk.silentauth.ISilentAuthInfoProvider";

    public static class b {
        public static Object d(Parcel parcel, Parcelable.Creator creator) {
            if (parcel.readInt() != 0) {
                return creator.createFromParcel(parcel);
            }
            return null;
        }

        public static void e(Parcel parcel, List list, int i10) {
            if (list == null) {
                parcel.writeInt(-1);
                return;
            }
            int size = list.size();
            parcel.writeInt(size);
            for (int i11 = 0; i11 < size; i11++) {
                f(parcel, (Parcelable) list.get(i11), i10);
            }
        }

        public static void f(Parcel parcel, Parcelable parcelable, int i10) {
            if (parcelable == null) {
                parcel.writeInt(0);
            } else {
                parcel.writeInt(1);
                parcelable.writeToParcel(parcel, i10);
            }
        }
    }

    List<SilentAuthInfo> getSilentAuthInfos(int i10, String str, String str2, String str3, String str4, String str5, String str6) throws RemoteException;

    void updateTokenByExtendedHash(Bundle bundle) throws RemoteException;

    /* JADX INFO: renamed from: va.a$a, reason: collision with other inner class name */
    public static abstract class AbstractBinderC0693a extends Binder implements a {

        /* JADX INFO: renamed from: va.a$a$a, reason: collision with other inner class name */
        public static class C0694a implements a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public IBinder f47099a;

            public C0694a(IBinder iBinder) {
                this.f47099a = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f47099a;
            }

            public String getInterfaceDescriptor() {
                return a.DESCRIPTOR;
            }

            @Override // va.a
            public List<SilentAuthInfo> getSilentAuthInfos(int i10, String str, String str2, String str3, String str4, String str5, String str6) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(a.DESCRIPTOR);
                    parcelObtain.writeInt(i10);
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    parcelObtain.writeString(str3);
                    parcelObtain.writeString(str4);
                    parcelObtain.writeString(str5);
                    parcelObtain.writeString(str6);
                    this.f47099a.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.createTypedArrayList(SilentAuthInfo.CREATOR);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // va.a
            public void updateTokenByExtendedHash(Bundle bundle) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(a.DESCRIPTOR);
                    b.f(parcelObtain, bundle, 0);
                    this.f47099a.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public AbstractBinderC0693a() {
            attachInterface(this, a.DESCRIPTOR);
        }

        public static a asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(a.DESCRIPTOR);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof a)) ? new C0694a(iBinder) : (a) iInterfaceQueryLocalInterface;
        }

        @Override // va.a
        public abstract /* synthetic */ List getSilentAuthInfos(int i10, String str, String str2, String str3, String str4, String str5, String str6) throws RemoteException;

        @Override // android.os.Binder
        public boolean onTransact(int i10, Parcel parcel, Parcel parcel2, int i11) throws RemoteException {
            if (i10 >= 1 && i10 <= 16777215) {
                parcel.enforceInterface(a.DESCRIPTOR);
            }
            if (i10 == 1598968902) {
                parcel2.writeString(a.DESCRIPTOR);
                return true;
            }
            if (i10 == 1) {
                List silentAuthInfos = getSilentAuthInfos(parcel.readInt(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
                parcel2.writeNoException();
                b.e(parcel2, silentAuthInfos, 1);
            } else {
                if (i10 != 2) {
                    return super.onTransact(i10, parcel, parcel2, i11);
                }
                updateTokenByExtendedHash((Bundle) b.d(parcel, Bundle.CREATOR));
                parcel2.writeNoException();
            }
            return true;
        }

        @Override // va.a
        public abstract /* synthetic */ void updateTokenByExtendedHash(Bundle bundle) throws RemoteException;

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }
    }
}
