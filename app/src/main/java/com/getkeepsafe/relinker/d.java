package com.getkeepsafe.relinker;

import android.annotation.SuppressLint;
import android.os.Build;
import com.getkeepsafe.relinker.b;
import com.sensorsdata.analytics.android.sdk.plugin.property.beans.SAPropertyFilter;

/* JADX INFO: loaded from: classes4.dex */
public final class d implements b.InterfaceC0267b {
    @Override // com.getkeepsafe.relinker.b.InterfaceC0267b
    public void loadLibrary(String str) {
        System.loadLibrary(str);
    }

    @Override // com.getkeepsafe.relinker.b.InterfaceC0267b
    @SuppressLint({"UnsafeDynamicallyLoadedCode"})
    public void loadPath(String str) {
        System.load(str);
    }

    @Override // com.getkeepsafe.relinker.b.InterfaceC0267b
    public String mapLibraryName(String str) {
        return (str.startsWith(SAPropertyFilter.LIB) && str.endsWith(".so")) ? str : System.mapLibraryName(str);
    }

    @Override // com.getkeepsafe.relinker.b.InterfaceC0267b
    public String[] supportedAbis() {
        String[] strArr = Build.SUPPORTED_ABIS;
        if (strArr.length > 0) {
            return strArr;
        }
        String str = Build.CPU_ABI2;
        return !e.isEmpty(str) ? new String[]{Build.CPU_ABI, str} : new String[]{Build.CPU_ABI};
    }

    @Override // com.getkeepsafe.relinker.b.InterfaceC0267b
    public String unmapLibraryName(String str) {
        return str.substring(3, str.length() - 3);
    }
}
