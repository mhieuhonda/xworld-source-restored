package com.tapjoy.internal;

import android.content.Context;
import com.tapjoy.TJActionRequest;
import com.tapjoy.TJError;
import com.tapjoy.TJPlacement;
import com.tapjoy.TJPlacementListener;
import com.tapjoy.TapjoyConnectCore;
import com.tapjoy.TapjoyLog;
import com.tapjoy.internal.s5;
import java.util.Observable;
import java.util.Observer;

/* JADX INFO: loaded from: classes6.dex */
public abstract class x5<R> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile x5<R>.a f23385a;

    public abstract TJPlacement a(Context context, TJPlacementListener tJPlacementListener, R r10);

    public x5<R>.a a(R r10) {
        return new a(r10, new j5(10000L));
    }

    public abstract String b(R r10);

    public boolean b() {
        return c(null);
    }

    public boolean c(R r10) {
        x5<R>.a aVarA;
        if (!a()) {
            return false;
        }
        synchronized (this) {
            try {
                if (this.f23385a == null) {
                    aVarA = a(r10);
                    this.f23385a = aVarA;
                } else {
                    aVarA = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (aVarA == null) {
            return false;
        }
        aVarA.a();
        return true;
    }

    public boolean a() {
        return !TapjoyConnectCore.isFullScreenViewOpen();
    }

    public boolean a(Observer observer) {
        if (TapjoyConnectCore.isFullScreenViewOpen()) {
            s5.a aVar = s5.f23175e;
            aVar.addObserver(observer);
            if (TapjoyConnectCore.isFullScreenViewOpen()) {
                return false;
            }
            aVar.deleteObserver(observer);
        }
        if (z6.f23466r.e()) {
            return true;
        }
        s5.a aVar2 = s5.f23173c;
        aVar2.addObserver(observer);
        if (!z6.f23466r.e()) {
            return false;
        }
        aVar2.deleteObserver(observer);
        return true;
    }

    public final void a(x5<R>.a aVar) {
        synchronized (this) {
            try {
                if (this.f23385a == aVar) {
                    this.f23385a = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public class a implements Observer, TJPlacementListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final R f23386a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final j5 f23387b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public volatile boolean f23388c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public TJPlacement f23389d;

        public a(R r10, j5 j5Var) {
            this.f23386a = r10;
            this.f23387b = j5Var;
        }

        public void a() {
            synchronized (this) {
                try {
                    if (this.f23388c) {
                        return;
                    }
                    if (this.f23387b.a()) {
                        a("Timed out");
                        return;
                    }
                    if (!TapjoyConnectCore.isConnected()) {
                        s5.a aVar = s5.f23171a;
                        aVar.addObserver(this);
                        if (!TapjoyConnectCore.isConnected()) {
                            return;
                        } else {
                            aVar.deleteObserver(this);
                        }
                    }
                    TJPlacement tJPlacement = this.f23389d;
                    if (tJPlacement == null) {
                        if (!x5.this.a()) {
                            a("Cannot request");
                            return;
                        }
                        TJPlacement tJPlacementA = x5.this.a(TapjoyConnectCore.getContext(), this, this.f23386a);
                        this.f23389d = tJPlacementA;
                        tJPlacementA.requestContent();
                        return;
                    }
                    if (tJPlacement.isContentReady()) {
                        if (x5.this.a((Observer) this)) {
                            this.f23389d.showContent();
                            a(null);
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // com.tapjoy.TJPlacementListener
        public void onClick(TJPlacement tJPlacement) {
        }

        @Override // com.tapjoy.TJPlacementListener
        public void onContentDismiss(TJPlacement tJPlacement) {
        }

        @Override // com.tapjoy.TJPlacementListener
        public void onContentReady(TJPlacement tJPlacement) {
            a();
        }

        @Override // com.tapjoy.TJPlacementListener
        public void onContentShow(TJPlacement tJPlacement) {
        }

        @Override // com.tapjoy.TJPlacementListener
        public void onPurchaseRequest(TJPlacement tJPlacement, TJActionRequest tJActionRequest, String str) {
        }

        @Override // com.tapjoy.TJPlacementListener
        public void onRequestFailure(TJPlacement tJPlacement, TJError tJError) {
            a(tJError.message);
        }

        @Override // com.tapjoy.TJPlacementListener
        public void onRequestSuccess(TJPlacement tJPlacement) {
        }

        @Override // com.tapjoy.TJPlacementListener
        public void onRewardRequest(TJPlacement tJPlacement, TJActionRequest tJActionRequest, String str, int i10) {
        }

        @Override // java.util.Observer
        public void update(Observable observable, Object obj) {
            a();
        }

        public void a(String str) {
            synchronized (this) {
                String strB = x5.this.b(this.f23386a);
                if (str == null) {
                    TapjoyLog.i("SystemPlacement", "Placement " + strB + " is presented now");
                } else {
                    TapjoyLog.i("SystemPlacement", "Cannot show placement " + strB + " now (" + str + ")");
                }
                this.f23388c = true;
                this.f23389d = null;
                s5.f23171a.deleteObserver(this);
                s5.f23175e.deleteObserver(this);
                s5.f23173c.deleteObserver(this);
            }
            x5.this.a(this);
        }
    }
}
