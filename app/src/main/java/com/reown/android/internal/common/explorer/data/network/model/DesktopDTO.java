package com.reown.android.internal.common.explorer.data.network.model;

import com.squareup.moshi.Json;
import com.squareup.moshi.JsonClass;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@JsonClass(generateAdapter = true)
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0001\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u001f\u0010\f\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/reown/android/internal/common/explorer/data/network/model/DesktopDTO;", "", "native", "", "universal", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getNative", "()Ljava/lang/String;", "getUniversal", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class DesktopDTO {

    @NotNull
    private final String native;
    private final String universal;

    public DesktopDTO(@Json(name = "native") @NotNull String str, @Json(name = "universal") String str2) {
        Intrinsics.checkNotNullParameter(str, "native");
        this.native = str;
        this.universal = str2;
    }

    public static /* synthetic */ DesktopDTO copy$default(DesktopDTO desktopDTO, String str, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = desktopDTO.native;
        }
        if ((i10 & 2) != 0) {
            str2 = desktopDTO.universal;
        }
        return desktopDTO.copy(str, str2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getNative() {
        return this.native;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getUniversal() {
        return this.universal;
    }

    @NotNull
    public final DesktopDTO copy(@Json(name = "native") @NotNull String str, @Json(name = "universal") String universal) {
        Intrinsics.checkNotNullParameter(str, "native");
        return new DesktopDTO(str, universal);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DesktopDTO)) {
            return false;
        }
        DesktopDTO desktopDTO = (DesktopDTO) other;
        return Intrinsics.areEqual(this.native, desktopDTO.native) && Intrinsics.areEqual(this.universal, desktopDTO.universal);
    }

    @NotNull
    public final String getNative() {
        return this.native;
    }

    public final String getUniversal() {
        return this.universal;
    }

    public int hashCode() {
        int iHashCode = this.native.hashCode() * 31;
        String str = this.universal;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    @NotNull
    public String toString() {
        return "DesktopDTO(native=" + this.native + ", universal=" + this.universal + ")";
    }
}
