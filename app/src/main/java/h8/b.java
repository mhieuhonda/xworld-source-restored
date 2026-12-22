package h8;

import android.app.Application;
import com.reown.android.Core;
import com.reown.android.CoreInterface;
import com.reown.android.relay.ConnectionType;
import com.reown.android.relay.NetworkClientTimeout;
import com.reown.android.relay.RelayConnectionInterface;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes5.dex */
public abstract /* synthetic */ class b {
    public static /* synthetic */ void a(CoreInterface coreInterface, Application application, String str, Core.Model.AppMetaData appMetaData, ConnectionType connectionType, RelayConnectionInterface relayConnectionInterface, String str2, NetworkClientTimeout networkClientTimeout, boolean z10, Function1 function1, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: initialize");
        }
        coreInterface.initialize(application, str, appMetaData, (i10 & 8) != 0 ? ConnectionType.AUTOMATIC : connectionType, (i10 & 16) != 0 ? null : relayConnectionInterface, (i10 & 32) != 0 ? null : str2, (i10 & 64) != 0 ? null : networkClientTimeout, (i10 & 128) != 0 ? true : z10, (Function1<? super Core.Model.Error, Unit>) function1);
    }

    public static /* synthetic */ void b(CoreInterface coreInterface, Core.Model.AppMetaData appMetaData, String str, ConnectionType connectionType, Application application, RelayConnectionInterface relayConnectionInterface, String str2, NetworkClientTimeout networkClientTimeout, boolean z10, Function1 function1, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: initialize");
        }
        if ((i10 & 4) != 0) {
            connectionType = ConnectionType.AUTOMATIC;
        }
        coreInterface.initialize(appMetaData, str, connectionType, application, (i10 & 16) != 0 ? null : relayConnectionInterface, (i10 & 32) != 0 ? null : str2, (i10 & 64) != 0 ? null : networkClientTimeout, (i10 & 128) != 0 ? true : z10, (Function1<? super Core.Model.Error, Unit>) function1);
    }
}
