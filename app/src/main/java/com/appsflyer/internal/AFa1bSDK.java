package com.appsflyer.internal;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.Parcel;
import android.os.RemoteException;
import com.appsflyer.AFLogger;
import java.io.IOException;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes3.dex */
@Deprecated
final class AFa1bSDK {

    public static final class AFa1ySDK implements IInterface {
        private final IBinder valueOf;

        public AFa1ySDK(IBinder iBinder) {
            this.valueOf = iBinder;
        }

        @Override // android.os.IInterface
        public final IBinder asBinder() {
            return this.valueOf;
        }

        public final boolean valueOf() throws RemoteException {
            Parcel parcelObtain = Parcel.obtain();
            Parcel parcelObtain2 = Parcel.obtain();
            try {
                parcelObtain.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
                parcelObtain.writeInt(1);
                this.valueOf.transact(2, parcelObtain, parcelObtain2, 0);
                parcelObtain2.readException();
                return parcelObtain2.readInt() != 0;
            } finally {
                parcelObtain2.recycle();
                parcelObtain.recycle();
            }
        }

        public final String values() throws RemoteException {
            Parcel parcelObtain = Parcel.obtain();
            Parcel parcelObtain2 = Parcel.obtain();
            try {
                parcelObtain.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
                this.valueOf.transact(1, parcelObtain, parcelObtain2, 0);
                parcelObtain2.readException();
                return parcelObtain2.readString();
            } finally {
                parcelObtain2.recycle();
                parcelObtain.recycle();
            }
        }
    }

    public static final class AFa1zSDK {
        final String AFKeystoreWrapper;
        private final boolean valueOf;

        public AFa1zSDK(String str, boolean z10) {
            this.AFKeystoreWrapper = str;
            this.valueOf = z10;
        }

        public final boolean values() {
            return this.valueOf;
        }
    }

    public static AFa1zSDK AFInAppEventParameterName(Context context) throws Exception {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            throw new IllegalStateException("Cannot be called from the main thread");
        }
        context.getPackageManager().getPackageInfo("com.android.vending", 0);
        AFa1tSDK aFa1tSDK = new AFa1tSDK((byte) 0);
        Intent intent = new Intent("com.google.android.gms.ads.identifier.service.START");
        intent.setPackage("com.google.android.gms");
        try {
            if (!context.bindService(intent, aFa1tSDK, 1)) {
                context.unbindService(aFa1tSDK);
                throw new IOException("Google Play connection failed");
            }
            if (aFa1tSDK.values) {
                throw new IllegalStateException("Cannot call get on this connection more than once");
            }
            aFa1tSDK.values = true;
            IBinder iBinderPoll = aFa1tSDK.AFInAppEventParameterName.poll(10L, TimeUnit.SECONDS);
            if (iBinderPoll == null) {
                throw new TimeoutException("Timed out waiting for the service connection");
            }
            AFa1ySDK aFa1ySDK = new AFa1ySDK(iBinderPoll);
            return new AFa1zSDK(aFa1ySDK.values(), aFa1ySDK.valueOf());
        } finally {
            context.unbindService(aFa1tSDK);
        }
    }

    public static final class AFa1tSDK implements ServiceConnection {
        final LinkedBlockingQueue<IBinder> AFInAppEventParameterName;
        boolean values;

        private AFa1tSDK() {
            this.AFInAppEventParameterName = new LinkedBlockingQueue<>(1);
            this.values = false;
        }

        @Override // android.content.ServiceConnection
        public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            try {
                this.AFInAppEventParameterName.put(iBinder);
            } catch (InterruptedException e10) {
                AFLogger.afErrorLogForExcManagerOnly("onServiceConnected Interrupted", e10);
            }
        }

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName componentName) {
        }

        public /* synthetic */ AFa1tSDK(byte b10) {
            this();
        }
    }
}
