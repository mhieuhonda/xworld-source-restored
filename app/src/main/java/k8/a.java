package k8;

import com.reown.android.internal.common.modal.data.network.AppKitService;
import kotlin.coroutines.e;

/* JADX INFO: loaded from: classes5.dex */
public abstract /* synthetic */ class a {
    public static /* synthetic */ Object a(AppKitService appKitService, String str, int i10, String str2, String str3, String str4, int i11, String str5, e eVar, int i12, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getWallets");
        }
        if ((i12 & 4) != 0) {
            str2 = null;
        }
        if ((i12 & 8) != 0) {
            str3 = null;
        }
        if ((i12 & 16) != 0) {
            str4 = null;
        }
        if ((i12 & 32) != 0) {
            i11 = 100;
        }
        if ((i12 & 64) != 0) {
            str5 = "android";
        }
        return appKitService.getWallets(str, i10, str2, str3, str4, i11, str5, eVar);
    }
}
