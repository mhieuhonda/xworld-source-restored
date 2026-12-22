package kotlin.reflect.jvm.internal.impl.load.kotlin.header;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.b1;
import kotlin.collections.f0;
import kotlin.collections.p;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.f;
import mc.e;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class KotlinClassHeader {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Kind f31406a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final e f31407b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String[] f31408c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String[] f31409d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String[] f31410e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f31411f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f31412g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f31413h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final byte[] f31414i;

    @SourceDebugExtension({"SMAP\nKotlinClassHeader.kt\nKotlin\n*S Kotlin\n*F\n+ 1 KotlinClassHeader.kt\norg/jetbrains/kotlin/load/kotlin/header/KotlinClassHeader$Kind\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,78:1\n8811#2,2:79\n9071#2,4:81\n*S KotlinDebug\n*F\n+ 1 KotlinClassHeader.kt\norg/jetbrains/kotlin/load/kotlin/header/KotlinClassHeader$Kind\n*L\n34#1:79,2\n34#1:81,4\n*E\n"})
    public enum Kind {
        UNKNOWN(0),
        CLASS(1),
        FILE_FACADE(2),
        SYNTHETIC_CLASS(3),
        MULTIFILE_CLASS(4),
        MULTIFILE_CLASS_PART(5);


        @NotNull
        public static final a Companion = new a(null);

        @NotNull
        private static final Map<Integer, Kind> entryById;

        /* JADX INFO: renamed from: id, reason: collision with root package name */
        private final int f31415id;

        public static final class a {
            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @NotNull
            public final Kind getById(int i10) {
                Kind kind = (Kind) Kind.entryById.get(Integer.valueOf(i10));
                return kind == null ? Kind.UNKNOWN : kind;
            }

            public a() {
            }
        }

        static {
            Kind[] kindArrValues = values();
            LinkedHashMap linkedHashMap = new LinkedHashMap(f.coerceAtLeast(b1.mapCapacity(kindArrValues.length), 16));
            for (Kind kind : kindArrValues) {
                linkedHashMap.put(Integer.valueOf(kind.f31415id), kind);
            }
            entryById = linkedHashMap;
        }

        Kind(int i10) {
            this.f31415id = i10;
        }

        @NotNull
        public static final Kind getById(int i10) {
            return Companion.getById(i10);
        }
    }

    public KotlinClassHeader(@NotNull Kind kind, @NotNull e metadataVersion, String[] strArr, String[] strArr2, String[] strArr3, String str, int i10, String str2, byte[] bArr) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(metadataVersion, "metadataVersion");
        this.f31406a = kind;
        this.f31407b = metadataVersion;
        this.f31408c = strArr;
        this.f31409d = strArr2;
        this.f31410e = strArr3;
        this.f31411f = str;
        this.f31412g = i10;
        this.f31413h = str2;
        this.f31414i = bArr;
    }

    public final boolean a(int i10, int i11) {
        return (i10 & i11) != 0;
    }

    public final String[] getData() {
        return this.f31408c;
    }

    public final String[] getIncompatibleData() {
        return this.f31409d;
    }

    @NotNull
    public final Kind getKind() {
        return this.f31406a;
    }

    @NotNull
    public final e getMetadataVersion() {
        return this.f31407b;
    }

    public final String getMultifileClassName() {
        String str = this.f31411f;
        if (this.f31406a == Kind.MULTIFILE_CLASS_PART) {
            return str;
        }
        return null;
    }

    @NotNull
    public final List<String> getMultifilePartNames() {
        String[] strArr = this.f31408c;
        if (this.f31406a != Kind.MULTIFILE_CLASS) {
            strArr = null;
        }
        List<String> listAsList = strArr != null ? p.asList(strArr) : null;
        return listAsList == null ? f0.emptyList() : listAsList;
    }

    public final String[] getStrings() {
        return this.f31410e;
    }

    public final boolean isPreRelease() {
        return a(this.f31412g, 2);
    }

    public final boolean isUnstableFirBinary() {
        return a(this.f31412g, 64) && !a(this.f31412g, 32);
    }

    public final boolean isUnstableJvmIrBinary() {
        return a(this.f31412g, 16) && !a(this.f31412g, 32);
    }

    @NotNull
    public String toString() {
        return this.f31406a + " version=" + this.f31407b;
    }
}
