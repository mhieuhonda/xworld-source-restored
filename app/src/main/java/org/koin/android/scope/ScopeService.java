package org.koin.android.scope;

import android.app.Service;
import kotlin.Metadata;
import kotlin.i;
import lj.b;
import org.jetbrains.annotations.NotNull;
import org.koin.android.scope.a;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b&\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\u0004R\u001b\u0010\r\u001a\u00020\b8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f¨\u0006\u000e"}, d2 = {"Lorg/koin/android/scope/ScopeService;", "Landroid/app/Service;", "Lorg/koin/android/scope/a;", "<init>", "()V", "", "onCreate", "onDestroy", "Lyj/b;", "a", "Lkotlin/i;", "getScope", "()Lyj/b;", "scope", "koin-android_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class ScopeService extends Service implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public final i scope = b.serviceScope(this);

    @Override // org.koin.android.scope.a
    @NotNull
    public yj.b getScope() {
        return (yj.b) this.scope.getValue();
    }

    @Override // org.koin.android.scope.a
    public void onCloseScope() {
        a.C0513a.onCloseScope(this);
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        if (getScope() == null) {
            throw new IllegalStateException("Required value was null.");
        }
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        b.destroyServiceScope(this);
    }
}
