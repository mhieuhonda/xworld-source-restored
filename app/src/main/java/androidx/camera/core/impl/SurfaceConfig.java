package androidx.camera.core.impl;

import android.util.Size;
import com.google.android.material.internal.ViewUtils;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class SurfaceConfig {

    @NotNull
    public static final a Companion = new a(null);

    @NotNull
    public static final StreamUseCase DEFAULT_STREAM_USE_CASE = StreamUseCase.DEFAULT;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final ConfigSize[] f2649e = {ConfigSize.S720P_16_9, ConfigSize.S1080P_4_3, ConfigSize.S1080P_16_9, ConfigSize.S1440P_16_9, ConfigSize.UHD, ConfigSize.X_VGA};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Map f2650f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Map f2651g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConfigType f2652a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ConfigSize f2653b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final StreamUseCase f2654c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f2655d;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u001d\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001a¨\u0006\u001b"}, d2 = {"Landroidx/camera/core/impl/SurfaceConfig$ConfigSize;", "", "id", "", "relatedFixedSize", "Landroid/util/Size;", "<init>", "(Ljava/lang/String;IILandroid/util/Size;)V", "getId", "()I", "getRelatedFixedSize", "()Landroid/util/Size;", "VGA", "X_VGA", "S720P_16_9", "PREVIEW", "S1080P_4_3", "S1080P_16_9", "S1440P_4_3", "S1440P_16_9", "UHD", "RECORD", "MAXIMUM", "MAXIMUM_4_3", "MAXIMUM_16_9", "ULTRA_MAXIMUM", "NOT_SUPPORT", "camera-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class ConfigSize {
        private static final /* synthetic */ kotlin.enums.a $ENTRIES;
        private static final /* synthetic */ ConfigSize[] $VALUES;
        public static final ConfigSize PREVIEW;
        public static final ConfigSize RECORD;
        private final int id;
        private final Size relatedFixedSize;
        public static final ConfigSize VGA = new ConfigSize("VGA", 0, 0, new Size(640, 480));
        public static final ConfigSize X_VGA = new ConfigSize("X_VGA", 1, 1, new Size(1024, ViewUtils.EDGE_TO_EDGE_FLAGS));
        public static final ConfigSize S720P_16_9 = new ConfigSize("S720P_16_9", 2, 2, new Size(1280, 720));
        public static final ConfigSize S1080P_4_3 = new ConfigSize("S1080P_4_3", 4, 4, new Size(1440, 1080));
        public static final ConfigSize S1080P_16_9 = new ConfigSize("S1080P_16_9", 5, 5, new Size(1920, 1080));
        public static final ConfigSize S1440P_4_3 = new ConfigSize("S1440P_4_3", 6, 6, new Size(1920, 1440));
        public static final ConfigSize S1440P_16_9 = new ConfigSize("S1440P_16_9", 7, 7, new Size(2560, 1440));
        public static final ConfigSize UHD = new ConfigSize("UHD", 8, 8, new Size(3840, 2160));
        public static final ConfigSize MAXIMUM = new ConfigSize("MAXIMUM", 10, 10, null, 2, null);
        public static final ConfigSize MAXIMUM_4_3 = new ConfigSize("MAXIMUM_4_3", 11, 11, null, 2, null);
        public static final ConfigSize MAXIMUM_16_9 = new ConfigSize("MAXIMUM_16_9", 12, 12, null, 2, null);
        public static final ConfigSize ULTRA_MAXIMUM = new ConfigSize("ULTRA_MAXIMUM", 13, 13, null, 2, null);
        public static final ConfigSize NOT_SUPPORT = new ConfigSize("NOT_SUPPORT", 14, 14, null, 2, null);

        private static final /* synthetic */ ConfigSize[] $values() {
            return new ConfigSize[]{VGA, X_VGA, S720P_16_9, PREVIEW, S1080P_4_3, S1080P_16_9, S1440P_4_3, S1440P_16_9, UHD, RECORD, MAXIMUM, MAXIMUM_4_3, MAXIMUM_16_9, ULTRA_MAXIMUM, NOT_SUPPORT};
        }

        static {
            int i10 = 2;
            DefaultConstructorMarker defaultConstructorMarker = null;
            Size size = null;
            PREVIEW = new ConfigSize("PREVIEW", 3, 3, size, i10, defaultConstructorMarker);
            RECORD = new ConfigSize("RECORD", 9, 9, size, i10, defaultConstructorMarker);
            ConfigSize[] configSizeArr$values = $values();
            $VALUES = configSizeArr$values;
            $ENTRIES = kotlin.enums.b.enumEntries(configSizeArr$values);
        }

        private ConfigSize(String str, int i10, int i11, Size size) {
            this.id = i11;
            this.relatedFixedSize = size;
        }

        @NotNull
        public static kotlin.enums.a getEntries() {
            return $ENTRIES;
        }

        public static ConfigSize valueOf(String str) {
            return (ConfigSize) Enum.valueOf(ConfigSize.class, str);
        }

        public static ConfigSize[] values() {
            return (ConfigSize[]) $VALUES.clone();
        }

        public final int getId() {
            return this.id;
        }

        public final Size getRelatedFixedSize() {
            return this.relatedFixedSize;
        }

        public /* synthetic */ ConfigSize(String str, int i10, int i11, Size size, int i12, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, i10, i11, (i12 & 2) != 0 ? null : size);
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Landroidx/camera/core/impl/SurfaceConfig$ConfigSource;", "", "<init>", "(Ljava/lang/String;I)V", "FEATURE_COMBINATION_TABLE", "CAPTURE_SESSION_TABLES", "camera-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class ConfigSource {
        private static final /* synthetic */ kotlin.enums.a $ENTRIES;
        private static final /* synthetic */ ConfigSource[] $VALUES;
        public static final ConfigSource FEATURE_COMBINATION_TABLE = new ConfigSource("FEATURE_COMBINATION_TABLE", 0);
        public static final ConfigSource CAPTURE_SESSION_TABLES = new ConfigSource("CAPTURE_SESSION_TABLES", 1);

        private static final /* synthetic */ ConfigSource[] $values() {
            return new ConfigSource[]{FEATURE_COMBINATION_TABLE, CAPTURE_SESSION_TABLES};
        }

        static {
            ConfigSource[] configSourceArr$values = $values();
            $VALUES = configSourceArr$values;
            $ENTRIES = kotlin.enums.b.enumEntries(configSourceArr$values);
        }

        private ConfigSource(String str, int i10) {
        }

        @NotNull
        public static kotlin.enums.a getEntries() {
            return $ENTRIES;
        }

        public static ConfigSource valueOf(String str) {
            return (ConfigSource) Enum.valueOf(ConfigSource.class, str);
        }

        public static ConfigSource[] values() {
            return (ConfigSource[]) $VALUES.clone();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Landroidx/camera/core/impl/SurfaceConfig$ConfigType;", "", "<init>", "(Ljava/lang/String;I)V", "PRIV", "YUV", "JPEG", "JPEG_R", "RAW", "camera-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class ConfigType {
        private static final /* synthetic */ kotlin.enums.a $ENTRIES;
        private static final /* synthetic */ ConfigType[] $VALUES;
        public static final ConfigType PRIV = new ConfigType("PRIV", 0);
        public static final ConfigType YUV = new ConfigType("YUV", 1);
        public static final ConfigType JPEG = new ConfigType("JPEG", 2);
        public static final ConfigType JPEG_R = new ConfigType("JPEG_R", 3);
        public static final ConfigType RAW = new ConfigType("RAW", 4);

        private static final /* synthetic */ ConfigType[] $values() {
            return new ConfigType[]{PRIV, YUV, JPEG, JPEG_R, RAW};
        }

        static {
            ConfigType[] configTypeArr$values = $values();
            $VALUES = configTypeArr$values;
            $ENTRIES = kotlin.enums.b.enumEntries(configTypeArr$values);
        }

        private ConfigType(String str, int i10) {
        }

        @NotNull
        public static kotlin.enums.a getEntries() {
            return $ENTRIES;
        }

        public static ConfigType valueOf(String str) {
            return (ConfigType) Enum.valueOf(ConfigType.class, str);
        }

        public static ConfigType[] values() {
            return (ConfigType[]) $VALUES.clone();
        }
    }

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ SurfaceConfig create$default(a aVar, ConfigType configType, ConfigSize configSize, StreamUseCase streamUseCase, int i10, Object obj) {
            if ((i10 & 4) != 0) {
                streamUseCase = SurfaceConfig.DEFAULT_STREAM_USE_CASE;
            }
            return aVar.create(configType, configSize, streamUseCase);
        }

        public static /* synthetic */ SurfaceConfig transformSurfaceConfig$default(a aVar, int i10, Size size, q3 q3Var, int i11, ConfigSource configSource, StreamUseCase streamUseCase, int i12, Object obj) {
            if ((i12 & 8) != 0) {
                i11 = 0;
            }
            int i13 = i11;
            if ((i12 & 16) != 0) {
                configSource = ConfigSource.CAPTURE_SESSION_TABLES;
            }
            ConfigSource configSource2 = configSource;
            if ((i12 & 32) != 0) {
                streamUseCase = SurfaceConfig.DEFAULT_STREAM_USE_CASE;
            }
            return aVar.transformSurfaceConfig(i10, size, q3Var, i13, configSource2, streamUseCase);
        }

        @NotNull
        public final SurfaceConfig create(@NotNull ConfigType type, @NotNull ConfigSize size) {
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(size, "size");
            return create$default(this, type, size, null, 4, null);
        }

        @NotNull
        public final ConfigType getConfigType(int i10) {
            ConfigType configType = (ConfigType) SurfaceConfig.f2651g.get(Integer.valueOf(i10));
            return configType == null ? ConfigType.PRIV : configType;
        }

        @NotNull
        public final SurfaceConfig transformSurfaceConfig(int i10, @NotNull Size size, @NotNull q3 surfaceSizeDefinition) {
            Intrinsics.checkNotNullParameter(size, "size");
            Intrinsics.checkNotNullParameter(surfaceSizeDefinition, "surfaceSizeDefinition");
            return transformSurfaceConfig$default(this, i10, size, surfaceSizeDefinition, 0, null, null, 56, null);
        }

        public a() {
        }

        @NotNull
        public final SurfaceConfig create(@NotNull ConfigType type, @NotNull ConfigSize size, @NotNull StreamUseCase streamUseCase) {
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(size, "size");
            Intrinsics.checkNotNullParameter(streamUseCase, "streamUseCase");
            return new SurfaceConfig(type, size, streamUseCase);
        }

        @NotNull
        public final SurfaceConfig transformSurfaceConfig(int i10, @NotNull Size size, @NotNull q3 surfaceSizeDefinition, int i11) {
            Intrinsics.checkNotNullParameter(size, "size");
            Intrinsics.checkNotNullParameter(surfaceSizeDefinition, "surfaceSizeDefinition");
            return transformSurfaceConfig$default(this, i10, size, surfaceSizeDefinition, i11, null, null, 48, null);
        }

        @NotNull
        public final SurfaceConfig transformSurfaceConfig(int i10, @NotNull Size size, @NotNull q3 surfaceSizeDefinition, int i11, @NotNull ConfigSource configSource) {
            Intrinsics.checkNotNullParameter(size, "size");
            Intrinsics.checkNotNullParameter(surfaceSizeDefinition, "surfaceSizeDefinition");
            Intrinsics.checkNotNullParameter(configSource, "configSource");
            return transformSurfaceConfig$default(this, i10, size, surfaceSizeDefinition, i11, configSource, null, 32, null);
        }

        @NotNull
        public final SurfaceConfig transformSurfaceConfig(int i10, @NotNull Size size, @NotNull q3 surfaceSizeDefinition, int i11, @NotNull ConfigSource configSource, @NotNull StreamUseCase streamUseCase) {
            Intrinsics.checkNotNullParameter(size, "size");
            Intrinsics.checkNotNullParameter(surfaceSizeDefinition, "surfaceSizeDefinition");
            Intrinsics.checkNotNullParameter(configSource, "configSource");
            Intrinsics.checkNotNullParameter(streamUseCase, "streamUseCase");
            ConfigType configType = getConfigType(i10);
            ConfigSize configSize = ConfigSize.NOT_SUPPORT;
            int area = s2.c.getArea(size);
            if (i11 == 1) {
                if (area <= s2.c.getArea(surfaceSizeDefinition.getS720pSize(i10))) {
                    configSize = ConfigSize.S720P_16_9;
                } else if (area <= s2.c.getArea(surfaceSizeDefinition.getS1440pSize(i10))) {
                    configSize = ConfigSize.S1440P_4_3;
                }
            } else if (configSource == ConfigSource.FEATURE_COMBINATION_TABLE) {
                Size maximumSize = surfaceSizeDefinition.getMaximumSize(i10);
                ConfigSize[] configSizeArr = SurfaceConfig.f2649e;
                int length = configSizeArr.length;
                int i12 = 0;
                while (true) {
                    if (i12 >= length) {
                        break;
                    }
                    ConfigSize configSize2 = configSizeArr[i12];
                    if (Intrinsics.areEqual(size, configSize2.getRelatedFixedSize())) {
                        configSize = configSize2;
                        break;
                    }
                    i12++;
                }
                if (configSize == ConfigSize.NOT_SUPPORT && Intrinsics.areEqual(size, maximumSize)) {
                    configSize = ConfigSize.MAXIMUM;
                }
            } else if (area <= s2.c.getArea(surfaceSizeDefinition.getAnalysisSize())) {
                configSize = ConfigSize.VGA;
            } else if (area <= s2.c.getArea(surfaceSizeDefinition.getPreviewSize())) {
                configSize = ConfigSize.PREVIEW;
            } else if (area <= s2.c.getArea(surfaceSizeDefinition.getRecordSize())) {
                configSize = ConfigSize.RECORD;
            } else {
                Size maximumSize2 = surfaceSizeDefinition.getMaximumSize(i10);
                Size ultraMaximumSize = surfaceSizeDefinition.getUltraMaximumSize(i10);
                if ((maximumSize2 == null || area <= s2.c.getArea(maximumSize2)) && i11 != 2) {
                    configSize = ConfigSize.MAXIMUM;
                } else if (ultraMaximumSize != null && area <= s2.c.getArea(ultraMaximumSize)) {
                    configSize = ConfigSize.ULTRA_MAXIMUM;
                }
            }
            return create(configType, configSize, streamUseCase);
        }
    }

    public /* synthetic */ class b {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ConfigSize.values().length];
            try {
                iArr[ConfigSize.PREVIEW.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ConfigSize.RECORD.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ConfigSize.MAXIMUM.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ConfigSize.MAXIMUM_4_3.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[ConfigSize.MAXIMUM_16_9.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[ConfigSize.ULTRA_MAXIMUM.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[ConfigSize.NOT_SUPPORT.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    static {
        Map mapMapOf = kotlin.collections.c1.mapOf(kotlin.m.to(ConfigType.YUV, 35), kotlin.m.to(ConfigType.JPEG, 256), kotlin.m.to(ConfigType.JPEG_R, 4101), kotlin.m.to(ConfigType.RAW, 32), kotlin.m.to(ConfigType.PRIV, 34));
        f2650f = mapMapOf;
        Set<Map.Entry> setEntrySet = mapMapOf.entrySet();
        LinkedHashMap linkedHashMap = new LinkedHashMap(kotlin.ranges.f.coerceAtLeast(kotlin.collections.b1.mapCapacity(kotlin.collections.g0.collectionSizeOrDefault(setEntrySet, 10)), 16));
        for (Map.Entry entry : setEntrySet) {
            linkedHashMap.put(Integer.valueOf(((Number) entry.getValue()).intValue()), (ConfigType) entry.getKey());
        }
        f2651g = linkedHashMap;
    }

    public SurfaceConfig(@NotNull ConfigType configType, @NotNull ConfigSize configSize, @NotNull StreamUseCase streamUseCase) {
        Intrinsics.checkNotNullParameter(configType, "configType");
        Intrinsics.checkNotNullParameter(configSize, "configSize");
        Intrinsics.checkNotNullParameter(streamUseCase, "streamUseCase");
        this.f2652a = configType;
        this.f2653b = configSize;
        this.f2654c = streamUseCase;
        Integer num = (Integer) f2650f.get(configType);
        this.f2655d = num != null ? num.intValue() : 0;
    }

    public static /* synthetic */ SurfaceConfig copy$default(SurfaceConfig surfaceConfig, ConfigType configType, ConfigSize configSize, StreamUseCase streamUseCase, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            configType = surfaceConfig.f2652a;
        }
        if ((i10 & 2) != 0) {
            configSize = surfaceConfig.f2653b;
        }
        if ((i10 & 4) != 0) {
            streamUseCase = surfaceConfig.f2654c;
        }
        return surfaceConfig.copy(configType, configSize, streamUseCase);
    }

    @NotNull
    public static final SurfaceConfig create(@NotNull ConfigType configType, @NotNull ConfigSize configSize) {
        return Companion.create(configType, configSize);
    }

    @NotNull
    public static final ConfigType getConfigType(int i10) {
        return Companion.getConfigType(i10);
    }

    @NotNull
    public static final SurfaceConfig transformSurfaceConfig(int i10, @NotNull Size size, @NotNull q3 q3Var) {
        return Companion.transformSurfaceConfig(i10, size, q3Var);
    }

    @NotNull
    public final ConfigType component1() {
        return this.f2652a;
    }

    @NotNull
    public final ConfigSize component2() {
        return this.f2653b;
    }

    @NotNull
    public final StreamUseCase component3() {
        return this.f2654c;
    }

    @NotNull
    public final SurfaceConfig copy(@NotNull ConfigType configType, @NotNull ConfigSize configSize, @NotNull StreamUseCase streamUseCase) {
        Intrinsics.checkNotNullParameter(configType, "configType");
        Intrinsics.checkNotNullParameter(configSize, "configSize");
        Intrinsics.checkNotNullParameter(streamUseCase, "streamUseCase");
        return new SurfaceConfig(configType, configSize, streamUseCase);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SurfaceConfig)) {
            return false;
        }
        SurfaceConfig surfaceConfig = (SurfaceConfig) obj;
        return this.f2652a == surfaceConfig.f2652a && this.f2653b == surfaceConfig.f2653b && this.f2654c == surfaceConfig.f2654c;
    }

    @NotNull
    public final ConfigSize getConfigSize() {
        return this.f2653b;
    }

    public final int getImageFormat() {
        return this.f2655d;
    }

    @NotNull
    public final Size getResolution(@NotNull q3 definition) {
        Size previewSize;
        Intrinsics.checkNotNullParameter(definition, "definition");
        switch (b.$EnumSwitchMapping$0[this.f2653b.ordinal()]) {
            case 1:
                previewSize = definition.getPreviewSize();
                break;
            case 2:
                previewSize = definition.getRecordSize();
                break;
            case 3:
                previewSize = definition.getMaximumSize(this.f2655d);
                break;
            case 4:
                previewSize = definition.getMaximum4x3Size(this.f2655d);
                break;
            case 5:
                previewSize = definition.getMaximum16x9Size(this.f2655d);
                break;
            case 6:
                previewSize = definition.getUltraMaximumSize(this.f2655d);
                break;
            case 7:
                throw new IllegalStateException("Not supported config size");
            default:
                previewSize = this.f2653b.getRelatedFixedSize();
                break;
        }
        Intrinsics.checkNotNull(previewSize);
        return previewSize;
    }

    @NotNull
    public final StreamUseCase getStreamUseCase() {
        return this.f2654c;
    }

    public int hashCode() {
        return (((this.f2652a.hashCode() * 31) + this.f2653b.hashCode()) * 31) + this.f2654c.hashCode();
    }

    public final boolean isSupported(@NotNull SurfaceConfig other) {
        StreamUseCase streamUseCase;
        Intrinsics.checkNotNullParameter(other, "other");
        if (other.f2653b.getId() > this.f2653b.getId() || other.f2652a != this.f2652a) {
            return false;
        }
        StreamUseCase streamUseCase2 = this.f2654c;
        StreamUseCase streamUseCase3 = StreamUseCase.DEFAULT;
        return streamUseCase2 == streamUseCase3 || (streamUseCase = other.f2654c) == streamUseCase3 || streamUseCase == streamUseCase2;
    }

    @NotNull
    public String toString() {
        return "SurfaceConfig(configType=" + this.f2652a + ", configSize=" + this.f2653b + ", streamUseCase=" + this.f2654c + ')';
    }

    @NotNull
    public static final SurfaceConfig create(@NotNull ConfigType configType, @NotNull ConfigSize configSize, @NotNull StreamUseCase streamUseCase) {
        return Companion.create(configType, configSize, streamUseCase);
    }

    @NotNull
    public static final SurfaceConfig transformSurfaceConfig(int i10, @NotNull Size size, @NotNull q3 q3Var, int i11) {
        return Companion.transformSurfaceConfig(i10, size, q3Var, i11);
    }

    @NotNull
    public final ConfigType getConfigType() {
        return this.f2652a;
    }

    @NotNull
    public static final SurfaceConfig transformSurfaceConfig(int i10, @NotNull Size size, @NotNull q3 q3Var, int i11, @NotNull ConfigSource configSource) {
        return Companion.transformSurfaceConfig(i10, size, q3Var, i11, configSource);
    }

    @NotNull
    public static final SurfaceConfig transformSurfaceConfig(int i10, @NotNull Size size, @NotNull q3 q3Var, int i11, @NotNull ConfigSource configSource, @NotNull StreamUseCase streamUseCase) {
        return Companion.transformSurfaceConfig(i10, size, q3Var, i11, configSource, streamUseCase);
    }

    public /* synthetic */ SurfaceConfig(ConfigType configType, ConfigSize configSize, StreamUseCase streamUseCase, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(configType, configSize, (i10 & 4) != 0 ? DEFAULT_STREAM_USE_CASE : streamUseCase);
    }
}
