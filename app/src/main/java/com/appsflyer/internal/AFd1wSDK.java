package com.appsflyer.internal;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public interface AFd1wSDK {

    public static final class AFa1uSDK {
        public final float AFInAppEventParameterName;
        public final String values;

        public AFa1uSDK(float f10, String str) {
            this.AFInAppEventParameterName = f10;
            this.values = str;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof AFa1uSDK)) {
                return false;
            }
            AFa1uSDK aFa1uSDK = (AFa1uSDK) obj;
            return Intrinsics.areEqual((Object) Float.valueOf(this.AFInAppEventParameterName), (Object) Float.valueOf(aFa1uSDK.AFInAppEventParameterName)) && Intrinsics.areEqual(this.values, aFa1uSDK.values);
        }

        public final int hashCode() {
            int iFloatToIntBits = Float.floatToIntBits(this.AFInAppEventParameterName) * 31;
            String str = this.values;
            return iFloatToIntBits + (str == null ? 0 : str.hashCode());
        }

        @NotNull
        public final String toString() {
            StringBuilder sb2 = new StringBuilder("BatteryData(level=");
            sb2.append(this.AFInAppEventParameterName);
            sb2.append(", charging=");
            sb2.append(this.values);
            sb2.append(')');
            return sb2.toString();
        }
    }

    @NotNull
    AFa1uSDK values(@NotNull Context context);
}
