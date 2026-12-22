package pl.droidsonroids.relinker;

import android.os.Build;
import com.sensorsdata.analytics.android.sdk.plugin.property.beans.SAPropertyFilter;
import pl.droidsonroids.relinker.b;

/* JADX INFO: loaded from: classes7.dex */
public final class d implements b.InterfaceC0526b {
    @Override // pl.droidsonroids.relinker.b.InterfaceC0526b
    public void loadLibrary(String str) {
        System.loadLibrary(str);
    }

    @Override // pl.droidsonroids.relinker.b.InterfaceC0526b
    public void loadPath(String str) {
        System.load(str);
    }

    @Override // pl.droidsonroids.relinker.b.InterfaceC0526b
    public String mapLibraryName(String str) {
        return (str.startsWith(SAPropertyFilter.LIB) && str.endsWith(".so")) ? str : System.mapLibraryName(str);
    }

    @Override // pl.droidsonroids.relinker.b.InterfaceC0526b
    public String[] supportedAbis() {
        String[] strArr = Build.SUPPORTED_ABIS;
        if (strArr.length > 0) {
            return strArr;
        }
        String str = Build.CPU_ABI2;
        return !e.isEmpty(str) ? new String[]{Build.CPU_ABI, str} : new String[]{Build.CPU_ABI};
    }

    @Override // pl.droidsonroids.relinker.b.InterfaceC0526b
    public String unmapLibraryName(String str) {
        return str.substring(3, str.length() - 3);
    }
}
