package s4;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import he.e;

/* JADX INFO: loaded from: classes3.dex */
public interface a extends IInterface {
    public static final String DESCRIPTOR = "androidx$core$app$unusedapprestrictions$IUnusedAppRestrictionsBackportCallback".replace('$', e.EXTENSION_SEPARATOR);

    void onIsPermissionRevocationEnabledForAppResult(boolean z10, boolean z11) throws RemoteException;

    /* JADX INFO: renamed from: s4.a$a, reason: collision with other inner class name */
    public static abstract class AbstractBinderC0654a extends Binder implements a {

        /* JADX INFO: renamed from: s4.a$a$a, reason: collision with other inner class name */
        public static class C0655a implements a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public IBinder f45468a;

            public C0655a(IBinder iBinder) {
                this.f45468a = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f45468a;
            }

            public String getInterfaceDescriptor() {
                return a.DESCRIPTOR;
            }

            @Override // s4.a
            public void onIsPermissionRevocationEnabledForAppResult(boolean z10, boolean z11) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(a.DESCRIPTOR);
                    parcelObtain.writeInt(z10 ? 1 : 0);
                    parcelObtain.writeInt(z11 ? 1 : 0);
                    this.f45468a.transact(1, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }
        }

        public AbstractBinderC0654a() {
            attachInterface(this, a.DESCRIPTOR);
        }

        public static a asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(a.DESCRIPTOR);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof a)) ? new C0655a(iBinder) : (a) iInterfaceQueryLocalInterface;
        }

        @Override // s4.a
        public abstract /* synthetic */ void onIsPermissionRevocationEnabledForAppResult(boolean z10, boolean z11) throws RemoteException;

        @Override // android.os.Binder
        public boolean onTransact(int i10, Parcel parcel, Parcel parcel2, int i11) throws RemoteException {
            String str = a.DESCRIPTOR;
            if (i10 >= 1 && i10 <= 16777215) {
                parcel.enforceInterface(str);
            }
            if (i10 == 1598968902) {
                parcel2.writeString(str);
                return true;
            }
            if (i10 != 1) {
                return super.onTransact(i10, parcel, parcel2, i11);
            }
            onIsPermissionRevocationEnabledForAppResult(parcel.readInt() != 0, parcel.readInt() != 0);
            return true;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }
    }
}
