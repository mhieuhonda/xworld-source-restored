package com.reown.sign.engine.use_case.calls;

import com.reown.android.Core;
import com.reown.android.pairing.client.PairingInterface;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public PairingInterface f21487a;

    public s(@NotNull PairingInterface pairingProtocol) {
        Intrinsics.checkNotNullParameter(pairingProtocol, "pairingProtocol");
        this.f21487a = pairingProtocol;
    }

    public static final Unit b(Core.Model.Error error) throws Throwable {
        Intrinsics.checkNotNullParameter(error, "error");
        throw error.getThrowable();
    }

    @NotNull
    public final Core.Model.Pairing invoke(String str) throws Exception {
        Core.Model.Pairing pairingCreate;
        Object next;
        if (str != null) {
            Iterator<T> it = this.f21487a.getPairings().iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (Intrinsics.areEqual(((Core.Model.Pairing) next).getTopic(), str)) {
                    break;
                }
            }
            pairingCreate = (Core.Model.Pairing) next;
            if (pairingCreate == null) {
                throw new Exception("Pairing does not exist");
            }
        } else {
            pairingCreate = this.f21487a.create(new Function1() { // from class: com.reown.sign.engine.use_case.calls.r
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return s.b((Core.Model.Error) obj);
                }
            }, "wc_sessionAuthenticate");
            if (pairingCreate == null) {
                throw new Exception("Cannot create a pairing");
            }
        }
        if (kotlin.text.e0.contains$default((CharSequence) pairingCreate.getRegisteredMethods(), (CharSequence) "wc_sessionAuthenticate", false, 2, (Object) null)) {
            return pairingCreate;
        }
        throw new Exception("Pairing does not support wc_sessionAuthenticate");
    }
}
