package com.appsflyer.internal;

import androidx.annotation.NonNull;
import com.appsflyer.internal.components.network.http.ResponseNetwork;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class AFe1qSDK<Body> implements ResponseNetwork<Body> {

    @NonNull
    public final AFe1ySDK AFInAppEventParameterName;
    final int AFInAppEventType;
    final boolean AFKeystoreWrapper;

    @NonNull
    final Map<String, List<String>> valueOf;

    @NonNull
    private final Body values;

    public AFe1qSDK(@NonNull Body body, int i10, boolean z10, Map<String, List<String>> map, @NonNull AFe1ySDK aFe1ySDK) {
        this.values = body;
        this.AFInAppEventType = i10;
        this.AFKeystoreWrapper = z10;
        this.valueOf = new HashMap(map);
        this.AFInAppEventParameterName = aFe1ySDK;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        AFe1qSDK aFe1qSDK = (AFe1qSDK) obj;
        if (this.AFInAppEventType == aFe1qSDK.AFInAppEventType && this.AFKeystoreWrapper == aFe1qSDK.AFKeystoreWrapper && this.values.equals(aFe1qSDK.values) && this.valueOf.equals(aFe1qSDK.valueOf)) {
            return this.AFInAppEventParameterName.equals(aFe1qSDK.AFInAppEventParameterName);
        }
        return false;
    }

    @Override // com.appsflyer.internal.components.network.http.ResponseNetwork
    @NonNull
    public Body getBody() {
        return this.values;
    }

    @Override // com.appsflyer.internal.components.network.http.ResponseNetwork
    public List<String> getHeaderField(@NonNull String str) {
        for (String str2 : this.valueOf.keySet()) {
            if (str2 != null && str2.equalsIgnoreCase(str)) {
                return this.valueOf.get(str2);
            }
        }
        return null;
    }

    @Override // com.appsflyer.internal.components.network.http.ResponseNetwork
    public int getStatusCode() {
        return this.AFInAppEventType;
    }

    public int hashCode() {
        return (((((((this.values.hashCode() * 31) + this.AFInAppEventType) * 31) + (this.AFKeystoreWrapper ? 1 : 0)) * 31) + this.valueOf.hashCode()) * 31) + this.AFInAppEventParameterName.hashCode();
    }

    @Override // com.appsflyer.internal.components.network.http.ResponseNetwork
    public boolean isSuccessful() {
        return this.AFKeystoreWrapper;
    }

    public final String valueOf(@NonNull String str) {
        List<String> headerField = getHeaderField(str);
        if (headerField == null || headerField.isEmpty()) {
            return null;
        }
        Iterator<String> it = headerField.iterator();
        StringBuilder sb2 = new StringBuilder(it.next());
        while (it.hasNext()) {
            sb2.append(", ");
            sb2.append(it.next());
        }
        return sb2.toString();
    }
}
