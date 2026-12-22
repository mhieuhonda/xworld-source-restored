package androidx.camera.core;

import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class w {

    @NotNull
    public static final a Companion = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f3399a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final androidx.camera.core.impl.a2 f3400b;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ w create$default(a aVar, List list, androidx.camera.core.impl.a2 a2Var, int i10, Object obj) {
            if ((i10 & 2) != 0) {
                a2Var = null;
            }
            return aVar.create((List<String>) list, a2Var);
        }

        @NotNull
        public final w create(@NotNull String primaryCameraId) {
            Intrinsics.checkNotNullParameter(primaryCameraId, "primaryCameraId");
            return create$default(this, primaryCameraId, null, null, 6, null);
        }

        @NotNull
        public final w fromAdapterInfos(@NotNull androidx.camera.core.impl.d primaryInfo, androidx.camera.core.impl.d dVar) {
            Intrinsics.checkNotNullParameter(primaryInfo, "primaryInfo");
            String cameraId = dVar != null ? dVar.getCameraId() : null;
            androidx.camera.core.impl.a2 compatibilityId = primaryInfo.getCameraConfig().getCompatibilityId();
            Intrinsics.checkNotNullExpressionValue(compatibilityId, "getCompatibilityId(...)");
            String cameraId2 = primaryInfo.getCameraId();
            Intrinsics.checkNotNullExpressionValue(cameraId2, "getCameraId(...)");
            return create(cameraId2, cameraId, compatibilityId);
        }

        public a() {
        }

        public static /* synthetic */ w create$default(a aVar, String str, String str2, androidx.camera.core.impl.a2 a2Var, int i10, Object obj) {
            if ((i10 & 2) != 0) {
                str2 = null;
            }
            if ((i10 & 4) != 0) {
                a2Var = null;
            }
            return aVar.create(str, str2, a2Var);
        }

        @NotNull
        public final w create(@NotNull String primaryCameraId, String str) {
            Intrinsics.checkNotNullParameter(primaryCameraId, "primaryCameraId");
            return create$default(this, primaryCameraId, str, null, 4, null);
        }

        @NotNull
        public final w create(@NotNull List<String> cameraIds) {
            Intrinsics.checkNotNullParameter(cameraIds, "cameraIds");
            return create$default(this, cameraIds, null, 2, null);
        }

        @NotNull
        public final w create(@NotNull List<String> cameraIds, androidx.camera.core.impl.a2 a2Var) {
            Intrinsics.checkNotNullParameter(cameraIds, "cameraIds");
            return new w(cameraIds, a2Var, null);
        }

        @NotNull
        public final w create(@NotNull String primaryCameraId, String str, androidx.camera.core.impl.a2 a2Var) {
            Intrinsics.checkNotNullParameter(primaryCameraId, "primaryCameraId");
            List<String> listMutableListOf = kotlin.collections.f0.mutableListOf(primaryCameraId);
            if (str != null) {
                listMutableListOf.add(str);
            }
            return create(listMutableListOf, a2Var);
        }
    }

    public /* synthetic */ w(List list, androidx.camera.core.impl.a2 a2Var, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, a2Var);
    }

    @NotNull
    public static final w create(@NotNull String str) {
        return Companion.create(str);
    }

    @NotNull
    public static final w fromAdapterInfos(@NotNull androidx.camera.core.impl.d dVar, androidx.camera.core.impl.d dVar2) {
        return Companion.fromAdapterInfos(dVar, dVar2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w)) {
            return false;
        }
        w wVar = (w) obj;
        return Intrinsics.areEqual(this.f3399a, wVar.f3399a) && Intrinsics.areEqual(this.f3400b, wVar.f3400b);
    }

    @NotNull
    public final List<String> getCameraIds() {
        return this.f3399a;
    }

    public final androidx.camera.core.impl.a2 getCompatibilityId() {
        return this.f3400b;
    }

    @NotNull
    public final String getInternalId() {
        androidx.core.util.i.checkState(this.f3399a.size() == 1, "getInternalId() is only available for single-camera identifiers.");
        return (String) kotlin.collections.p0.first(this.f3399a);
    }

    public int hashCode() {
        int iHashCode = this.f3399a.hashCode() * 31;
        androidx.camera.core.impl.a2 a2Var = this.f3400b;
        return iHashCode + (a2Var != null ? a2Var.hashCode() : 0);
    }

    public final boolean isOf(@NotNull o camera) {
        Intrinsics.checkNotNullParameter(camera, "camera");
        androidx.core.util.i.checkNotNull(camera);
        return Intrinsics.areEqual(this, camera.getCameraInfo().getCameraIdentifier());
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0037  */
    @org.jetbrains.annotations.NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String toString() {
        /*
            r11 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "CameraIdentifier{cameraIds="
            r0.append(r1)
            java.util.List r1 = r11.f3399a
            r2 = r1
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            r9 = 62
            r10 = 0
            java.lang.String r3 = ","
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            java.lang.String r1 = kotlin.collections.p0.joinToString$default(r2, r3, r4, r5, r6, r7, r8, r9, r10)
            r0.append(r1)
            androidx.camera.core.impl.a2 r1 = r11.f3400b
            if (r1 == 0) goto L37
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = ", compatId="
            r2.append(r3)
            r2.append(r1)
            java.lang.String r1 = r2.toString()
            if (r1 != 0) goto L39
        L37:
            java.lang.String r1 = ""
        L39:
            r0.append(r1)
            r1 = 125(0x7d, float:1.75E-43)
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.camera.core.w.toString():java.lang.String");
    }

    public w(List list, androidx.camera.core.impl.a2 a2Var) {
        this.f3399a = list;
        this.f3400b = a2Var;
        androidx.core.util.i.checkArgument(!list.isEmpty(), "Camera ID set cannot be empty.");
    }

    @NotNull
    public static final w create(@NotNull String str, String str2) {
        return Companion.create(str, str2);
    }

    @NotNull
    public static final w create(@NotNull String str, String str2, androidx.camera.core.impl.a2 a2Var) {
        return Companion.create(str, str2, a2Var);
    }

    public final boolean isOf(@NotNull y cameraInfo) {
        Intrinsics.checkNotNullParameter(cameraInfo, "cameraInfo");
        androidx.core.util.i.checkNotNull(cameraInfo);
        return Intrinsics.areEqual(this, cameraInfo.getCameraIdentifier());
    }

    @NotNull
    public static final w create(@NotNull List<String> list) {
        return Companion.create(list);
    }

    @NotNull
    public static final w create(@NotNull List<String> list, androidx.camera.core.impl.a2 a2Var) {
        return Companion.create(list, a2Var);
    }
}
