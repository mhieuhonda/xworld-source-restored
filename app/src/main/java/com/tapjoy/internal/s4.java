package com.tapjoy.internal;

import com.tapjoy.TJAppSetId;
import com.tapjoy.TJTaskHandler;
import com.tapjoy.TapjoyConnectCore;

/* JADX INFO: loaded from: classes6.dex */
public class s4 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ TapjoyConnectCore f23169a;

    public class a implements TJTaskHandler<String> {
        public a() {
        }

        @Override // com.tapjoy.TJTaskHandler
        public void onComplete(String str) {
            TapjoyConnectCore.f22233f0 = str;
            new Thread(new r4(this)).start();
        }
    }

    public s4(TapjoyConnectCore tapjoyConnectCore) {
        this.f23169a = tapjoyConnectCore;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f23169a.a();
        new TJAppSetId().fetch(TapjoyConnectCore.f22226c, new a());
    }
}
