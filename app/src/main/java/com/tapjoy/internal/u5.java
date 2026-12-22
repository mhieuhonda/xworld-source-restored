package com.tapjoy.internal;

import android.content.Context;
import com.tapjoy.TJPlacement;
import com.tapjoy.TJPlacementListener;
import com.tapjoy.TJPlacementManager;
import com.tapjoy.TapjoyConnectCore;
import com.tapjoy.internal.k7;
import com.tapjoy.internal.x5;
import java.util.Observer;

/* JADX INFO: loaded from: classes6.dex */
public class u5 extends k7 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final x5<k7.a> f23220c = new a(this);

    public class a extends x5<k7.a> {
        public a(u5 u5Var) {
        }

        @Override // com.tapjoy.internal.x5
        public boolean a() {
            return true;
        }

        @Override // com.tapjoy.internal.x5
        public String b(k7.a aVar) {
            k7.a aVar2 = aVar;
            if (aVar2 != null) {
                return aVar2.f22872b;
            }
            return null;
        }

        @Override // com.tapjoy.internal.x5
        public x5<k7.a>.a a(k7.a aVar) {
            k7.a aVar2 = aVar;
            return new x5.a(aVar2, aVar2.f22873c);
        }

        @Override // com.tapjoy.internal.x5
        public TJPlacement a(Context context, TJPlacementListener tJPlacementListener, k7.a aVar) {
            k7.a aVar2 = aVar;
            TJPlacement tJPlacementCreatePlacement = TJPlacementManager.createPlacement(TapjoyConnectCore.getContext(), aVar2.f22872b, false, tJPlacementListener);
            tJPlacementCreatePlacement.pushId = aVar2.f22871a;
            return tJPlacementCreatePlacement;
        }

        @Override // com.tapjoy.internal.x5
        public boolean a(Observer observer) {
            if (TapjoyConnectCore.isViewOpen()) {
                TJPlacementManager.dismissContentShowing(true);
            }
            return super.a(observer);
        }
    }

    static {
        k7.a(new u5());
    }

    public static void b() {
    }

    @Override // com.tapjoy.internal.k7
    public boolean a() {
        return this.f23220c.f23385a != null;
    }
}
