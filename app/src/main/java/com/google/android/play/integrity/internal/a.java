package com.google.android.play.integrity.internal;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes4.dex */
public class a implements IInterface {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final IBinder f18698a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f18699b;

    public a(IBinder iBinder, String str) {
        this.f18698a = iBinder;
        this.f18699b = str;
    }

    public final Parcel a() {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken(this.f18699b);
        return parcelObtain;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f18698a;
    }

    public final void b(int i10, Parcel parcel) throws RemoteException {
        try {
            this.f18698a.transact(i10, parcel, null, 1);
        } finally {
            parcel.recycle();
        }
    }
}
