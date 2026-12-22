package com.appsflyer.internal;

import com.appsflyer.internal.platform_extension.Plugin;
import com.appsflyer.internal.platform_extension.PluginInfo;
import com.facebook.bolts.AppLinks;
import java.util.Map;
import kotlin.collections.c1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class AFh1rSDK implements AFh1oSDK {

    @NotNull
    private PluginInfo valueOf = new PluginInfo(Plugin.NATIVE, "6.12.5", null, 4, null);

    @Override // com.appsflyer.internal.AFh1oSDK
    @NotNull
    public final Map<String, Object> valueOf() {
        Map<String, Object> mapMutableMapOf = c1.mutableMapOf(kotlin.m.to("platform", this.valueOf.getPlugin().getPluginName()), kotlin.m.to("version", this.valueOf.getVersion()));
        if (!this.valueOf.getAdditionalParams().isEmpty()) {
            mapMutableMapOf.put(AppLinks.KEY_NAME_EXTRAS, this.valueOf.getAdditionalParams());
        }
        return mapMutableMapOf;
    }

    @Override // com.appsflyer.internal.AFh1oSDK
    public final void values(@NotNull PluginInfo pluginInfo) {
        Intrinsics.checkNotNullParameter(pluginInfo, "");
        this.valueOf = pluginInfo;
    }
}
