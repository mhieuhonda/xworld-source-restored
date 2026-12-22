package net.mikaelzero.mojito.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.reown.android.push.notifications.PushMessagingService;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b%\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0089\u0001\u0012\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\t\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012$\b\u0002\u0010\u000e\u001a\u001e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\u000fj\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t`\u0010¢\u0006\u0002\u0010\u0011J\u0011\u0010*\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010+\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010,\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0003HÆ\u0003J\t\u0010-\u001a\u00020\tHÆ\u0003J\t\u0010.\u001a\u00020\tHÆ\u0003J\t\u0010/\u001a\u00020\tHÆ\u0003J\t\u00100\u001a\u00020\rHÆ\u0003J%\u00101\u001a\u001e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\u000fj\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t`\u0010HÆ\u0003J\u008d\u0001\u00102\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00032\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\r2$\b\u0002\u0010\u000e\u001a\u001e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\u000fj\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t`\u0010HÆ\u0001J\t\u00103\u001a\u00020\tHÖ\u0001J\u0013\u00104\u001a\u00020\r2\b\u00105\u001a\u0004\u0018\u000106HÖ\u0003J\t\u00107\u001a\u00020\tHÖ\u0001J\t\u00108\u001a\u00020\u0004HÖ\u0001J\u0019\u00109\u001a\u00020:2\u0006\u0010;\u001a\u00020<2\u0006\u0010=\u001a\u00020\tHÖ\u0001R\u001a\u0010\f\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R6\u0010\u000e\u001a\u001e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\u000fj\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t`\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001a\u0010\u000b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001a\u0010\n\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001b\"\u0004\b\u001f\u0010\u001dR\"\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u001b\"\u0004\b%\u0010\u001dR\"\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010!\"\u0004\b'\u0010#R\"\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010!\"\u0004\b)\u0010#¨\u0006>"}, d2 = {"Lnet/mikaelzero/mojito/bean/ActivityConfig;", "Landroid/os/Parcelable;", "originImageUrls", "", "", "targetImageUrls", "viewParams", "Lnet/mikaelzero/mojito/bean/ViewParams;", "position", "", "headerSize", "footerSize", "autoLoadTarget", "", "errorDrawableResIdList", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;IIIZLjava/util/HashMap;)V", "getAutoLoadTarget", "()Z", "setAutoLoadTarget", "(Z)V", "getErrorDrawableResIdList", "()Ljava/util/HashMap;", "setErrorDrawableResIdList", "(Ljava/util/HashMap;)V", "getFooterSize", "()I", "setFooterSize", "(I)V", "getHeaderSize", "setHeaderSize", "getOriginImageUrls", "()Ljava/util/List;", "setOriginImageUrls", "(Ljava/util/List;)V", "getPosition", "setPosition", "getTargetImageUrls", "setTargetImageUrls", "getViewParams", "setViewParams", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "describeContents", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", PushMessagingService.KEY_FLAGS, "mojito_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final /* data */ class ActivityConfig implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<ActivityConfig> CREATOR = new Creator();
    private boolean autoLoadTarget;

    @NotNull
    private HashMap<Integer, Integer> errorDrawableResIdList;
    private int footerSize;
    private int headerSize;
    private List<String> originImageUrls;
    private int position;
    private List<String> targetImageUrls;
    private List<? extends ViewParams> viewParams;

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public static final class Creator implements Parcelable.Creator<ActivityConfig> {
        @Override // android.os.Parcelable.Creator
        @NotNull
        public final ActivityConfig createFromParcel(@NotNull Parcel parcel) {
            ArrayList arrayList;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
            ArrayList<String> arrayListCreateStringArrayList2 = parcel.createStringArrayList();
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i10 = parcel.readInt();
                arrayList = new ArrayList(i10);
                for (int i11 = 0; i11 != i10; i11++) {
                    arrayList.add(parcel.readParcelable(ActivityConfig.class.getClassLoader()));
                }
            }
            int i12 = parcel.readInt();
            int i13 = parcel.readInt();
            int i14 = parcel.readInt();
            boolean z10 = parcel.readInt() != 0;
            int i15 = parcel.readInt();
            HashMap map = new HashMap(i15);
            for (int i16 = 0; i16 != i15; i16++) {
                map.put(Integer.valueOf(parcel.readInt()), Integer.valueOf(parcel.readInt()));
            }
            return new ActivityConfig(arrayListCreateStringArrayList, arrayListCreateStringArrayList2, arrayList, i12, i13, i14, z10, map);
        }

        @Override // android.os.Parcelable.Creator
        @NotNull
        public final ActivityConfig[] newArray(int i10) {
            return new ActivityConfig[i10];
        }
    }

    public ActivityConfig() {
        this(null, null, null, 0, 0, 0, false, null, 255, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ActivityConfig copy$default(ActivityConfig activityConfig, List list, List list2, List list3, int i10, int i11, int i12, boolean z10, HashMap map, int i13, Object obj) {
        if ((i13 & 1) != 0) {
            list = activityConfig.originImageUrls;
        }
        if ((i13 & 2) != 0) {
            list2 = activityConfig.targetImageUrls;
        }
        if ((i13 & 4) != 0) {
            list3 = activityConfig.viewParams;
        }
        if ((i13 & 8) != 0) {
            i10 = activityConfig.position;
        }
        if ((i13 & 16) != 0) {
            i11 = activityConfig.headerSize;
        }
        if ((i13 & 32) != 0) {
            i12 = activityConfig.footerSize;
        }
        if ((i13 & 64) != 0) {
            z10 = activityConfig.autoLoadTarget;
        }
        if ((i13 & 128) != 0) {
            map = activityConfig.errorDrawableResIdList;
        }
        boolean z11 = z10;
        HashMap map2 = map;
        int i14 = i11;
        int i15 = i12;
        return activityConfig.copy(list, list2, list3, i10, i14, i15, z11, map2);
    }

    public final List<String> component1() {
        return this.originImageUrls;
    }

    public final List<String> component2() {
        return this.targetImageUrls;
    }

    public final List<ViewParams> component3() {
        return this.viewParams;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getPosition() {
        return this.position;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getHeaderSize() {
        return this.headerSize;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getFooterSize() {
        return this.footerSize;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getAutoLoadTarget() {
        return this.autoLoadTarget;
    }

    @NotNull
    public final HashMap<Integer, Integer> component8() {
        return this.errorDrawableResIdList;
    }

    @NotNull
    public final ActivityConfig copy(List<String> originImageUrls, List<String> targetImageUrls, List<? extends ViewParams> viewParams, int position, int headerSize, int footerSize, boolean autoLoadTarget, @NotNull HashMap<Integer, Integer> errorDrawableResIdList) {
        Intrinsics.checkNotNullParameter(errorDrawableResIdList, "errorDrawableResIdList");
        return new ActivityConfig(originImageUrls, targetImageUrls, viewParams, position, headerSize, footerSize, autoLoadTarget, errorDrawableResIdList);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ActivityConfig)) {
            return false;
        }
        ActivityConfig activityConfig = (ActivityConfig) other;
        return Intrinsics.areEqual(this.originImageUrls, activityConfig.originImageUrls) && Intrinsics.areEqual(this.targetImageUrls, activityConfig.targetImageUrls) && Intrinsics.areEqual(this.viewParams, activityConfig.viewParams) && this.position == activityConfig.position && this.headerSize == activityConfig.headerSize && this.footerSize == activityConfig.footerSize && this.autoLoadTarget == activityConfig.autoLoadTarget && Intrinsics.areEqual(this.errorDrawableResIdList, activityConfig.errorDrawableResIdList);
    }

    public final boolean getAutoLoadTarget() {
        return this.autoLoadTarget;
    }

    @NotNull
    public final HashMap<Integer, Integer> getErrorDrawableResIdList() {
        return this.errorDrawableResIdList;
    }

    public final int getFooterSize() {
        return this.footerSize;
    }

    public final int getHeaderSize() {
        return this.headerSize;
    }

    public final List<String> getOriginImageUrls() {
        return this.originImageUrls;
    }

    public final int getPosition() {
        return this.position;
    }

    public final List<String> getTargetImageUrls() {
        return this.targetImageUrls;
    }

    public final List<ViewParams> getViewParams() {
        return this.viewParams;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v6, types: [int] */
    /* JADX WARN: Type inference failed for: r1v9 */
    public int hashCode() {
        List<String> list = this.originImageUrls;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<String> list2 = this.targetImageUrls;
        int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<? extends ViewParams> list3 = this.viewParams;
        int iHashCode3 = (((((((iHashCode2 + (list3 != null ? list3.hashCode() : 0)) * 31) + this.position) * 31) + this.headerSize) * 31) + this.footerSize) * 31;
        boolean z10 = this.autoLoadTarget;
        ?? r12 = z10;
        if (z10) {
            r12 = 1;
        }
        return ((iHashCode3 + r12) * 31) + this.errorDrawableResIdList.hashCode();
    }

    public final void setAutoLoadTarget(boolean z10) {
        this.autoLoadTarget = z10;
    }

    public final void setErrorDrawableResIdList(@NotNull HashMap<Integer, Integer> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.errorDrawableResIdList = map;
    }

    public final void setFooterSize(int i10) {
        this.footerSize = i10;
    }

    public final void setHeaderSize(int i10) {
        this.headerSize = i10;
    }

    public final void setOriginImageUrls(List<String> list) {
        this.originImageUrls = list;
    }

    public final void setPosition(int i10) {
        this.position = i10;
    }

    public final void setTargetImageUrls(List<String> list) {
        this.targetImageUrls = list;
    }

    public final void setViewParams(List<? extends ViewParams> list) {
        this.viewParams = list;
    }

    @NotNull
    public String toString() {
        return "ActivityConfig(originImageUrls=" + this.originImageUrls + ", targetImageUrls=" + this.targetImageUrls + ", viewParams=" + this.viewParams + ", position=" + this.position + ", headerSize=" + this.headerSize + ", footerSize=" + this.footerSize + ", autoLoadTarget=" + this.autoLoadTarget + ", errorDrawableResIdList=" + this.errorDrawableResIdList + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel parcel, int flags) {
        Intrinsics.checkNotNullParameter(parcel, "out");
        parcel.writeStringList(this.originImageUrls);
        parcel.writeStringList(this.targetImageUrls);
        List<? extends ViewParams> list = this.viewParams;
        if (list == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(list.size());
            Iterator<? extends ViewParams> it = list.iterator();
            while (it.hasNext()) {
                parcel.writeParcelable(it.next(), flags);
            }
        }
        parcel.writeInt(this.position);
        parcel.writeInt(this.headerSize);
        parcel.writeInt(this.footerSize);
        parcel.writeInt(this.autoLoadTarget ? 1 : 0);
        HashMap<Integer, Integer> map = this.errorDrawableResIdList;
        parcel.writeInt(map.size());
        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
            parcel.writeInt(entry.getKey().intValue());
            parcel.writeInt(entry.getValue().intValue());
        }
    }

    public ActivityConfig(List<String> list, List<String> list2, List<? extends ViewParams> list3, int i10, int i11, int i12, boolean z10, @NotNull HashMap<Integer, Integer> errorDrawableResIdList) {
        Intrinsics.checkNotNullParameter(errorDrawableResIdList, "errorDrawableResIdList");
        this.originImageUrls = list;
        this.targetImageUrls = list2;
        this.viewParams = list3;
        this.position = i10;
        this.headerSize = i11;
        this.footerSize = i12;
        this.autoLoadTarget = z10;
        this.errorDrawableResIdList = errorDrawableResIdList;
    }

    public /* synthetic */ ActivityConfig(List list, List list2, List list3, int i10, int i11, int i12, boolean z10, HashMap map, int i13, DefaultConstructorMarker defaultConstructorMarker) {
        this((i13 & 1) != 0 ? null : list, (i13 & 2) != 0 ? null : list2, (i13 & 4) != 0 ? null : list3, (i13 & 8) != 0 ? 0 : i10, (i13 & 16) != 0 ? 0 : i11, (i13 & 32) != 0 ? 0 : i12, (i13 & 64) != 0 ? true : z10, (i13 & 128) != 0 ? new HashMap() : map);
    }
}
