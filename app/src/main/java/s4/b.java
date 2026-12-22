package s4;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import he.e;
import s4.a;

/* JADX INFO: loaded from: classes3.dex */
public interface b extends IInterface {
    public static final String DESCRIPTOR = "androidx$core$app$unusedapprestrictions$IUnusedAppRestrictionsBackportService".replace('$', e.EXTENSION_SEPARATOR);

    void isPermissionRevocationEnabledForApp(s4.a aVar) throws RemoteException;

    public static abstract class a extends Binder implements b {

        /* JADX INFO: renamed from: s4.b$a$a, reason: collision with other inner class name */
        public static class C0656a implements b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public IBinder f45469a;

            public C0656a(IBinder iBinder) {
                this.f45469a = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f45469a;
            }

            public String getInterfaceDescriptor() {
                return b.DESCRIPTOR;
            }

            @Override // s4.b
            public void isPermissionRevocationEnabledForApp(s4.a aVar) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(b.DESCRIPTOR);
                    parcelObtain.writeStrongInterface(aVar);
                    this.f45469a.transact(1, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }
        }

        public a() {
            attachInterface(this, b.DESCRIPTOR);
        }

        public static b asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(b.DESCRIPTOR);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof b)) ? new C0656a(iBinder) : (b) iInterfaceQueryLocalInterface;
        }

        public abstract /* synthetic */ void isPermissionRevocationEnabledForApp(s4.a aVar) throws RemoteException;

        @Override // android.os.Binder
        public boolean onTransact(int i10, Parcel parcel, Parcel parcel2, int i11) throws RemoteException {
            String str = b.DESCRIPTOR;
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
            isPermissionRevocationEnabledForApp(a.AbstractBinderC0654a.asInterface(parcel.readStrongBinder()));
            return true;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }
    }
}
