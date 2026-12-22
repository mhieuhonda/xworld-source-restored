package com.reown.android.sdk.storage.data.dao;

import com.reown.android.internal.common.model.AppMetaDataType;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b!\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u00014Bc\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\f\u001a\u00020\r\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0005HÆ\u0003J\t\u0010%\u001a\u00020\u0005HÆ\u0003J\t\u0010&\u001a\u00020\u0005HÆ\u0003J\t\u0010'\u001a\u00020\u0005HÆ\u0003J\u000f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00050\nHÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010*\u001a\u00020\rHÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010,\u001a\u0004\u0018\u00010\u0010HÆ\u0003¢\u0006\u0002\u0010!J~\u0010-\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\f\u001a\u00020\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÆ\u0001¢\u0006\u0002\u0010.J\u0013\u0010/\u001a\u00020\u00102\b\u00100\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00101\u001a\u000202HÖ\u0001J\t\u00103\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0016R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0016R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\n¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0016R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0016R\u0015\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\n\n\u0002\u0010\"\u001a\u0004\b \u0010!¨\u00065"}, d2 = {"Lcom/reown/android/sdk/storage/data/dao/MetaData;", "", "id", "", "sequence_topic", "", "name", "description", "url", "icons", "", "native", "type", "Lcom/reown/android/internal/common/model/AppMetaDataType;", "app_link", "link_mode", "", "<init>", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Lcom/reown/android/internal/common/model/AppMetaDataType;Ljava/lang/String;Ljava/lang/Boolean;)V", "getId", "()J", "getSequence_topic", "()Ljava/lang/String;", "getName", "getDescription", "getUrl", "getIcons", "()Ljava/util/List;", "getNative", "getType", "()Lcom/reown/android/internal/common/model/AppMetaDataType;", "getApp_link", "getLink_mode", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Lcom/reown/android/internal/common/model/AppMetaDataType;Ljava/lang/String;Ljava/lang/Boolean;)Lcom/reown/android/sdk/storage/data/dao/MetaData;", "equals", "other", "hashCode", "", "toString", "Adapter", "android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MetaData {
    private final String app_link;

    @NotNull
    private final String description;

    @NotNull
    private final List<String> icons;
    private final long id;
    private final Boolean link_mode;

    @NotNull
    private final String name;
    private final String native;

    @NotNull
    private final String sequence_topic;

    @NotNull
    private final AppMetaDataType type;

    @NotNull
    private final String url;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B5\u0012\u0018\u0010\u0005\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0004\u0012\u00020\u00040\u0002\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0004\b\b\u0010\tR)\u0010\u0005\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0004\u0012\u00020\u00040\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\n\u001a\u0004\b\u000b\u0010\fR#\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00040\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\n\u001a\u0004\b\r\u0010\f¨\u0006\u000e"}, d2 = {"Lcom/reown/android/sdk/storage/data/dao/MetaData$Adapter;", "", "Lapp/cash/sqldelight/a;", "", "", "iconsAdapter", "Lcom/reown/android/internal/common/model/AppMetaDataType;", "typeAdapter", "<init>", "(Lapp/cash/sqldelight/a;Lapp/cash/sqldelight/a;)V", "Lapp/cash/sqldelight/a;", "getIconsAdapter", "()Lapp/cash/sqldelight/a;", "getTypeAdapter", "android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Adapter {

        @NotNull
        private final app.cash.sqldelight.a iconsAdapter;

        @NotNull
        private final app.cash.sqldelight.a typeAdapter;

        public Adapter(@NotNull app.cash.sqldelight.a iconsAdapter, @NotNull app.cash.sqldelight.a typeAdapter) {
            Intrinsics.checkNotNullParameter(iconsAdapter, "iconsAdapter");
            Intrinsics.checkNotNullParameter(typeAdapter, "typeAdapter");
            this.iconsAdapter = iconsAdapter;
            this.typeAdapter = typeAdapter;
        }

        @NotNull
        public final app.cash.sqldelight.a getIconsAdapter() {
            return this.iconsAdapter;
        }

        @NotNull
        public final app.cash.sqldelight.a getTypeAdapter() {
            return this.typeAdapter;
        }
    }

    public MetaData(long j10, @NotNull String sequence_topic, @NotNull String name, @NotNull String description, @NotNull String url, @NotNull List<String> icons, String str, @NotNull AppMetaDataType type, String str2, Boolean bool) {
        Intrinsics.checkNotNullParameter(sequence_topic, "sequence_topic");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(icons, "icons");
        Intrinsics.checkNotNullParameter(type, "type");
        this.id = j10;
        this.sequence_topic = sequence_topic;
        this.name = name;
        this.description = description;
        this.url = url;
        this.icons = icons;
        this.native = str;
        this.type = type;
        this.app_link = str2;
        this.link_mode = bool;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MetaData copy$default(MetaData metaData, long j10, String str, String str2, String str3, String str4, List list, String str5, AppMetaDataType appMetaDataType, String str6, Boolean bool, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            j10 = metaData.id;
        }
        long j11 = j10;
        if ((i10 & 2) != 0) {
            str = metaData.sequence_topic;
        }
        return metaData.copy(j11, str, (i10 & 4) != 0 ? metaData.name : str2, (i10 & 8) != 0 ? metaData.description : str3, (i10 & 16) != 0 ? metaData.url : str4, (i10 & 32) != 0 ? metaData.icons : list, (i10 & 64) != 0 ? metaData.native : str5, (i10 & 128) != 0 ? metaData.type : appMetaDataType, (i10 & 256) != 0 ? metaData.app_link : str6, (i10 & 512) != 0 ? metaData.link_mode : bool);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final Boolean getLink_mode() {
        return this.link_mode;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSequence_topic() {
        return this.sequence_topic;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getName() {
        return this.name;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    @NotNull
    public final List<String> component6() {
        return this.icons;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getNative() {
        return this.native;
    }

    @NotNull
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final AppMetaDataType getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getApp_link() {
        return this.app_link;
    }

    @NotNull
    public final MetaData copy(long id2, @NotNull String sequence_topic, @NotNull String name, @NotNull String description, @NotNull String url, @NotNull List<String> icons, String str, @NotNull AppMetaDataType type, String app_link, Boolean link_mode) {
        Intrinsics.checkNotNullParameter(sequence_topic, "sequence_topic");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(icons, "icons");
        Intrinsics.checkNotNullParameter(type, "type");
        return new MetaData(id2, sequence_topic, name, description, url, icons, str, type, app_link, link_mode);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MetaData)) {
            return false;
        }
        MetaData metaData = (MetaData) other;
        return this.id == metaData.id && Intrinsics.areEqual(this.sequence_topic, metaData.sequence_topic) && Intrinsics.areEqual(this.name, metaData.name) && Intrinsics.areEqual(this.description, metaData.description) && Intrinsics.areEqual(this.url, metaData.url) && Intrinsics.areEqual(this.icons, metaData.icons) && Intrinsics.areEqual(this.native, metaData.native) && this.type == metaData.type && Intrinsics.areEqual(this.app_link, metaData.app_link) && Intrinsics.areEqual(this.link_mode, metaData.link_mode);
    }

    public final String getApp_link() {
        return this.app_link;
    }

    @NotNull
    public final String getDescription() {
        return this.description;
    }

    @NotNull
    public final List<String> getIcons() {
        return this.icons;
    }

    public final long getId() {
        return this.id;
    }

    public final Boolean getLink_mode() {
        return this.link_mode;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    public final String getNative() {
        return this.native;
    }

    @NotNull
    public final String getSequence_topic() {
        return this.sequence_topic;
    }

    @NotNull
    public final AppMetaDataType getType() {
        return this.type;
    }

    @NotNull
    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        int iA = ((((((((((a2.k.a(this.id) * 31) + this.sequence_topic.hashCode()) * 31) + this.name.hashCode()) * 31) + this.description.hashCode()) * 31) + this.url.hashCode()) * 31) + this.icons.hashCode()) * 31;
        String str = this.native;
        int iHashCode = (((iA + (str == null ? 0 : str.hashCode())) * 31) + this.type.hashCode()) * 31;
        String str2 = this.app_link;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Boolean bool = this.link_mode;
        return iHashCode2 + (bool != null ? bool.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "MetaData(id=" + this.id + ", sequence_topic=" + this.sequence_topic + ", name=" + this.name + ", description=" + this.description + ", url=" + this.url + ", icons=" + this.icons + ", native=" + this.native + ", type=" + this.type + ", app_link=" + this.app_link + ", link_mode=" + this.link_mode + ")";
    }
}
