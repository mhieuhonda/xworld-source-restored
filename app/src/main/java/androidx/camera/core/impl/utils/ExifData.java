package androidx.camera.core.impl.utils;

import android.os.Build;
import android.util.Pair;
import androidx.camera.core.e2;
import androidx.camera.core.impl.CameraCaptureMetaData$FlashState;
import androidx.camera.core.z1;
import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import okhttp3.internal.ws.WebSocketProtocol;
import org.apache.commons.sudcompress.archivers.zip.UnixStat;

/* JADX INFO: loaded from: classes.dex */
public class ExifData {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String[] f2877c = {"", "BYTE", "STRING", "USHORT", "ULONG", "URATIONAL", "SBYTE", "UNDEFINED", "SSHORT", "SLONG", "SRATIONAL", "SINGLE", "DOUBLE", "IFD"};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final k[] f2878d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final k[] f2879e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final k[] f2880f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final k[] f2881g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final k[] f2882h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final k[][] f2883i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final HashSet f2884j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final String f2885k;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f2886a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ByteOrder f2887b;

    public enum WhiteBalanceMode {
        AUTO,
        MANUAL
    }

    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f2888a;

        static {
            int[] iArr = new int[CameraCaptureMetaData$FlashState.values().length];
            f2888a = iArr;
            try {
                iArr[CameraCaptureMetaData$FlashState.READY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f2888a[CameraCaptureMetaData$FlashState.NONE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f2888a[CameraCaptureMetaData$FlashState.FIRED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final Pattern f2889c = Pattern.compile("^(\\d{2}):(\\d{2}):(\\d{2})$");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final Pattern f2890d = Pattern.compile("^(\\d{4}):(\\d{2}):(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final Pattern f2891e = Pattern.compile("^(\\d{4})-(\\d{2})-(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final List f2892f = Collections.list(new a());

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final List f2893a = Collections.list(new C0020b());

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final ByteOrder f2894b;

        public class a implements Enumeration {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f2895a = 0;

            @Override // java.util.Enumeration
            public boolean hasMoreElements() {
                return this.f2895a < ExifData.f2883i.length;
            }

            @Override // java.util.Enumeration
            public HashMap<String, k> nextElement() {
                HashMap<String, k> map = new HashMap<>();
                for (k kVar : ExifData.f2883i[this.f2895a]) {
                    map.put(kVar.name, kVar);
                }
                this.f2895a++;
                return map;
            }
        }

        /* JADX INFO: renamed from: androidx.camera.core.impl.utils.ExifData$b$b, reason: collision with other inner class name */
        public class C0020b implements Enumeration {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f2896a = 0;

            public C0020b() {
            }

            @Override // java.util.Enumeration
            public boolean hasMoreElements() {
                return this.f2896a < ExifData.f2883i.length;
            }

            @Override // java.util.Enumeration
            public Map<String, i> nextElement() {
                this.f2896a++;
                return new HashMap();
            }
        }

        public class c implements Enumeration {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final Enumeration f2898a;

            public c() {
                this.f2898a = Collections.enumeration(b.this.f2893a);
            }

            @Override // java.util.Enumeration
            public boolean hasMoreElements() {
                return this.f2898a.hasMoreElements();
            }

            @Override // java.util.Enumeration
            public Map<String, i> nextElement() {
                return new HashMap((Map) this.f2898a.nextElement());
            }
        }

        public b(ByteOrder byteOrder) {
            this.f2894b = byteOrder;
        }

        public static Pair a(String str) {
            if (str.contains(",")) {
                String[] strArrSplit = str.split(",", -1);
                Pair pairA = a(strArrSplit[0]);
                if (((Integer) pairA.first).intValue() == 2) {
                    return pairA;
                }
                for (int i10 = 1; i10 < strArrSplit.length; i10++) {
                    Pair pairA2 = a(strArrSplit[i10]);
                    int iIntValue = (((Integer) pairA2.first).equals(pairA.first) || ((Integer) pairA2.second).equals(pairA.first)) ? ((Integer) pairA.first).intValue() : -1;
                    int iIntValue2 = (((Integer) pairA.second).intValue() == -1 || !(((Integer) pairA2.first).equals(pairA.second) || ((Integer) pairA2.second).equals(pairA.second))) ? -1 : ((Integer) pairA.second).intValue();
                    if (iIntValue == -1 && iIntValue2 == -1) {
                        return new Pair(2, -1);
                    }
                    if (iIntValue == -1) {
                        pairA = new Pair(Integer.valueOf(iIntValue2), -1);
                    } else if (iIntValue2 == -1) {
                        pairA = new Pair(Integer.valueOf(iIntValue), -1);
                    }
                }
                return pairA;
            }
            if (!str.contains("/")) {
                try {
                    try {
                        long j10 = Long.parseLong(str);
                        return (j10 < 0 || j10 > WebSocketProtocol.PAYLOAD_SHORT_MAX) ? j10 < 0 ? new Pair(9, -1) : new Pair(4, -1) : new Pair(3, 4);
                    } catch (NumberFormatException unused) {
                        return new Pair(2, -1);
                    }
                } catch (NumberFormatException unused2) {
                    Double.parseDouble(str);
                    return new Pair(12, -1);
                }
            }
            String[] strArrSplit2 = str.split("/", -1);
            if (strArrSplit2.length == 2) {
                try {
                    long j11 = (long) Double.parseDouble(strArrSplit2[0]);
                    long j12 = (long) Double.parseDouble(strArrSplit2[1]);
                    if (j11 >= 0 && j12 >= 0) {
                        if (j11 <= 2147483647L && j12 <= 2147483647L) {
                            return new Pair(10, 5);
                        }
                        return new Pair(5, -1);
                    }
                    return new Pair(10, -1);
                } catch (NumberFormatException unused3) {
                }
            }
            return new Pair(2, -1);
        }

        public final void b(String str, String str2, List list) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (((Map) it.next()).containsKey(str)) {
                    return;
                }
            }
            c(str, str2, list);
        }

        public ExifData build() {
            ArrayList list = Collections.list(new c());
            if (!((Map) list.get(1)).isEmpty()) {
                b(o5.a.TAG_EXPOSURE_PROGRAM, String.valueOf(0), list);
                b(o5.a.TAG_EXIF_VERSION, "0230", list);
                b(o5.a.TAG_COMPONENTS_CONFIGURATION, ExifData.f2885k, list);
                b(o5.a.TAG_METERING_MODE, String.valueOf(0), list);
                b(o5.a.TAG_LIGHT_SOURCE, String.valueOf(0), list);
                b(o5.a.TAG_FLASHPIX_VERSION, "0100", list);
                b(o5.a.TAG_FOCAL_PLANE_RESOLUTION_UNIT, String.valueOf(2), list);
                b(o5.a.TAG_FILE_SOURCE, String.valueOf(3), list);
                b(o5.a.TAG_SCENE_TYPE, String.valueOf(1), list);
                b(o5.a.TAG_CUSTOM_RENDERED, String.valueOf(0), list);
                b(o5.a.TAG_SCENE_CAPTURE_TYPE, String.valueOf(0), list);
                b(o5.a.TAG_CONTRAST, String.valueOf(0), list);
                b(o5.a.TAG_SATURATION, String.valueOf(0), list);
                b(o5.a.TAG_SHARPNESS, String.valueOf(0), list);
            }
            if (!((Map) list.get(2)).isEmpty()) {
                b(o5.a.TAG_GPS_VERSION_ID, "2300", list);
                b(o5.a.TAG_GPS_SPEED_REF, "K", list);
                b(o5.a.TAG_GPS_TRACK_REF, o5.a.GPS_DIRECTION_TRUE, list);
                b(o5.a.TAG_GPS_IMG_DIRECTION_REF, o5.a.GPS_DIRECTION_TRUE, list);
                b(o5.a.TAG_GPS_DEST_BEARING_REF, o5.a.GPS_DIRECTION_TRUE, list);
                b(o5.a.TAG_GPS_DEST_DISTANCE_REF, "K", list);
            }
            return new ExifData(this.f2894b, list);
        }

        /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Failed to find switch 'out' block (already processed)
            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.calcSwitchOut(SwitchRegionMaker.java:217)
            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:68)
            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:112)
            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
            	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:102)
            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
            	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:102)
            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
            	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:125)
            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:89)
            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeMthRegion(RegionMaker.java:48)
            	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:25)
            */
        public final void c(java.lang.String r17, java.lang.String r18, java.util.List r19) {
            /*
                Method dump skipped, instruction units count: 778
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.camera.core.impl.utils.ExifData.b.c(java.lang.String, java.lang.String, java.util.List):void");
        }

        public b removeAttribute(String str) {
            c(str, null, this.f2893a);
            return this;
        }

        public b setAttribute(String str, String str2) {
            c(str, str2, this.f2893a);
            return this;
        }

        public b setExposureTimeNanos(long j10) {
            return setAttribute(o5.a.TAG_EXPOSURE_TIME, String.valueOf(j10 / TimeUnit.SECONDS.toNanos(1L)));
        }

        public b setFlashState(CameraCaptureMetaData$FlashState cameraCaptureMetaData$FlashState) {
            int i10;
            if (cameraCaptureMetaData$FlashState == CameraCaptureMetaData$FlashState.UNKNOWN) {
                return this;
            }
            int i11 = a.f2888a[cameraCaptureMetaData$FlashState.ordinal()];
            if (i11 == 1) {
                i10 = 0;
            } else if (i11 == 2) {
                i10 = 32;
            } else {
                if (i11 != 3) {
                    e2.w("ExifData", "Unknown flash state: " + cameraCaptureMetaData$FlashState);
                    return this;
                }
                i10 = 1;
            }
            if ((i10 & 1) == 1) {
                setAttribute(o5.a.TAG_LIGHT_SOURCE, String.valueOf(4));
            }
            return setAttribute(o5.a.TAG_FLASH, String.valueOf(i10));
        }

        public b setFocalLength(float f10) {
            return setAttribute(o5.a.TAG_FOCAL_LENGTH, new m((long) (f10 * 1000.0f), 1000L).toString());
        }

        public b setImageHeight(int i10) {
            return setAttribute(o5.a.TAG_IMAGE_LENGTH, String.valueOf(i10));
        }

        public b setImageWidth(int i10) {
            return setAttribute(o5.a.TAG_IMAGE_WIDTH, String.valueOf(i10));
        }

        public b setIso(int i10) {
            return setAttribute(o5.a.TAG_SENSITIVITY_TYPE, String.valueOf(3)).setAttribute(o5.a.TAG_PHOTOGRAPHIC_SENSITIVITY, String.valueOf(Math.min(65535, i10)));
        }

        public b setLensFNumber(float f10) {
            return setAttribute(o5.a.TAG_F_NUMBER, String.valueOf(f10));
        }

        public b setOrientationDegrees(int i10) {
            int i11;
            if (i10 == 0) {
                i11 = 1;
            } else if (i10 == 90) {
                i11 = 6;
            } else if (i10 == 180) {
                i11 = 3;
            } else if (i10 != 270) {
                e2.w("ExifData", "Unexpected orientation value: " + i10 + ". Must be one of 0, 90, 180, 270.");
                i11 = 0;
            } else {
                i11 = 8;
            }
            return setAttribute(o5.a.TAG_ORIENTATION, String.valueOf(i11));
        }

        public b setWhiteBalanceMode(WhiteBalanceMode whiteBalanceMode) {
            int iOrdinal = whiteBalanceMode.ordinal();
            return setAttribute(o5.a.TAG_WHITE_BALANCE, iOrdinal != 0 ? iOrdinal != 1 ? null : String.valueOf(1) : String.valueOf(0));
        }
    }

    static {
        k[] kVarArr = {new k(o5.a.TAG_IMAGE_WIDTH, 256, 3, 4), new k(o5.a.TAG_IMAGE_LENGTH, androidx.constraintlayout.core.widgets.i.OPTIMIZATION_STANDARD, 3, 4), new k(o5.a.TAG_MAKE, 271, 2), new k(o5.a.TAG_MODEL, 272, 2), new k(o5.a.TAG_ORIENTATION, 274, 3), new k(o5.a.TAG_X_RESOLUTION, 282, 5), new k(o5.a.TAG_Y_RESOLUTION, 283, 5), new k(o5.a.TAG_RESOLUTION_UNIT, 296, 3), new k(o5.a.TAG_SOFTWARE, 305, 2), new k(o5.a.TAG_DATETIME, 306, 2), new k(o5.a.TAG_Y_CB_CR_POSITIONING, 531, 3), new k("SubIFDPointer", 330, 4), new k("ExifIFDPointer", 34665, 4), new k("GPSInfoIFDPointer", 34853, 4)};
        f2878d = kVarArr;
        k[] kVarArr2 = {new k(o5.a.TAG_EXPOSURE_TIME, 33434, 5), new k(o5.a.TAG_F_NUMBER, 33437, 5), new k(o5.a.TAG_EXPOSURE_PROGRAM, 34850, 3), new k(o5.a.TAG_PHOTOGRAPHIC_SENSITIVITY, 34855, 3), new k(o5.a.TAG_SENSITIVITY_TYPE, 34864, 3), new k(o5.a.TAG_EXIF_VERSION, 36864, 2), new k(o5.a.TAG_DATETIME_ORIGINAL, 36867, 2), new k(o5.a.TAG_DATETIME_DIGITIZED, 36868, 2), new k(o5.a.TAG_COMPONENTS_CONFIGURATION, 37121, 7), new k(o5.a.TAG_SHUTTER_SPEED_VALUE, 37377, 10), new k(o5.a.TAG_APERTURE_VALUE, 37378, 5), new k(o5.a.TAG_BRIGHTNESS_VALUE, 37379, 10), new k(o5.a.TAG_EXPOSURE_BIAS_VALUE, 37380, 10), new k(o5.a.TAG_MAX_APERTURE_VALUE, 37381, 5), new k(o5.a.TAG_METERING_MODE, 37383, 3), new k(o5.a.TAG_LIGHT_SOURCE, 37384, 3), new k(o5.a.TAG_FLASH, 37385, 3), new k(o5.a.TAG_FOCAL_LENGTH, 37386, 5), new k(o5.a.TAG_SUBSEC_TIME, 37520, 2), new k(o5.a.TAG_SUBSEC_TIME_ORIGINAL, 37521, 2), new k(o5.a.TAG_SUBSEC_TIME_DIGITIZED, 37522, 2), new k(o5.a.TAG_FLASHPIX_VERSION, UnixStat.LINK_FLAG, 7), new k(o5.a.TAG_COLOR_SPACE, 40961, 3), new k(o5.a.TAG_PIXEL_X_DIMENSION, 40962, 3, 4), new k(o5.a.TAG_PIXEL_Y_DIMENSION, 40963, 3, 4), new k("InteroperabilityIFDPointer", 40965, 4), new k(o5.a.TAG_FOCAL_PLANE_RESOLUTION_UNIT, 41488, 3), new k(o5.a.TAG_SENSING_METHOD, 41495, 3), new k(o5.a.TAG_FILE_SOURCE, 41728, 7), new k(o5.a.TAG_SCENE_TYPE, 41729, 7), new k(o5.a.TAG_CUSTOM_RENDERED, 41985, 3), new k(o5.a.TAG_EXPOSURE_MODE, 41986, 3), new k(o5.a.TAG_WHITE_BALANCE, 41987, 3), new k(o5.a.TAG_SCENE_CAPTURE_TYPE, 41990, 3), new k(o5.a.TAG_CONTRAST, 41992, 3), new k(o5.a.TAG_SATURATION, 41993, 3), new k(o5.a.TAG_SHARPNESS, 41994, 3)};
        f2879e = kVarArr2;
        k[] kVarArr3 = {new k(o5.a.TAG_GPS_VERSION_ID, 0, 1), new k(o5.a.TAG_GPS_LATITUDE_REF, 1, 2), new k(o5.a.TAG_GPS_LATITUDE, 2, 5, 10), new k(o5.a.TAG_GPS_LONGITUDE_REF, 3, 2), new k(o5.a.TAG_GPS_LONGITUDE, 4, 5, 10), new k(o5.a.TAG_GPS_ALTITUDE_REF, 5, 1), new k(o5.a.TAG_GPS_ALTITUDE, 6, 5), new k(o5.a.TAG_GPS_TIMESTAMP, 7, 5), new k(o5.a.TAG_GPS_SPEED_REF, 12, 2), new k(o5.a.TAG_GPS_TRACK_REF, 14, 2), new k(o5.a.TAG_GPS_IMG_DIRECTION_REF, 16, 2), new k(o5.a.TAG_GPS_DEST_BEARING_REF, 23, 2), new k(o5.a.TAG_GPS_DEST_DISTANCE_REF, 25, 2)};
        f2880f = kVarArr3;
        f2881g = new k[]{new k("SubIFDPointer", 330, 4), new k("ExifIFDPointer", 34665, 4), new k("GPSInfoIFDPointer", 34853, 4), new k("InteroperabilityIFDPointer", 40965, 4)};
        k[] kVarArr4 = {new k(o5.a.TAG_INTEROPERABILITY_INDEX, 1, 2)};
        f2882h = kVarArr4;
        f2883i = new k[][]{kVarArr, kVarArr2, kVarArr3, kVarArr4};
        f2884j = new HashSet(Arrays.asList(o5.a.TAG_F_NUMBER, o5.a.TAG_EXPOSURE_TIME, o5.a.TAG_GPS_TIMESTAMP));
        f2885k = new String(new byte[]{1, 2, 3, 0}, StandardCharsets.UTF_8);
    }

    public ExifData(ByteOrder byteOrder, List list) {
        androidx.core.util.i.checkState(list.size() == f2883i.length, "Malformed attributes list. Number of IFDs mismatch.");
        this.f2887b = byteOrder;
        this.f2886a = list;
    }

    public static b builderForDevice() {
        return new b(ByteOrder.BIG_ENDIAN).setAttribute(o5.a.TAG_ORIENTATION, String.valueOf(1)).setAttribute(o5.a.TAG_X_RESOLUTION, "72/1").setAttribute(o5.a.TAG_Y_RESOLUTION, "72/1").setAttribute(o5.a.TAG_RESOLUTION_UNIT, String.valueOf(2)).setAttribute(o5.a.TAG_Y_CB_CR_POSITIONING, String.valueOf(1)).setAttribute(o5.a.TAG_MAKE, Build.MANUFACTURER).setAttribute(o5.a.TAG_MODEL, Build.MODEL);
    }

    public static ExifData create(z1 z1Var, int i10) {
        b bVarBuilderForDevice = builderForDevice();
        if (z1Var.getImageInfo() != null) {
            z1Var.getImageInfo().populateExifData(bVarBuilderForDevice);
        }
        bVarBuilderForDevice.setOrientationDegrees(i10);
        return bVarBuilderForDevice.setImageWidth(z1Var.getWidth()).setImageHeight(z1Var.getHeight()).build();
    }

    public Map b(int i10) {
        androidx.core.util.i.checkArgumentInRange(i10, 0, f2883i.length, "Invalid IFD index: " + i10 + ". Index should be between [0, EXIF_TAGS.length] ");
        return (Map) this.f2886a.get(i10);
    }

    public final i c(String str) {
        if (o5.a.TAG_ISO_SPEED_RATINGS.equals(str)) {
            str = o5.a.TAG_PHOTOGRAPHIC_SENSITIVITY;
        }
        for (int i10 = 0; i10 < f2883i.length; i10++) {
            i iVar = (i) ((Map) this.f2886a.get(i10)).get(str);
            if (iVar != null) {
                return iVar;
            }
        }
        return null;
    }

    public String getAttribute(String str) {
        i iVarC = c(str);
        if (iVarC != null) {
            if (!f2884j.contains(str)) {
                return iVarC.getStringValue(this.f2887b);
            }
            if (str.equals(o5.a.TAG_GPS_TIMESTAMP)) {
                int i10 = iVarC.format;
                if (i10 != 5 && i10 != 10) {
                    e2.w("ExifData", "GPS Timestamp format is not rational. format=" + iVarC.format);
                    return null;
                }
                m[] mVarArr = (m[]) iVarC.a(this.f2887b);
                if (mVarArr != null && mVarArr.length == 3) {
                    return String.format(Locale.US, "%02d:%02d:%02d", Integer.valueOf((int) (mVarArr[0].b() / mVarArr[0].a())), Integer.valueOf((int) (mVarArr[1].b() / mVarArr[1].a())), Integer.valueOf((int) (mVarArr[2].b() / mVarArr[2].a())));
                }
                e2.w("ExifData", "Invalid GPS Timestamp array. array=" + Arrays.toString(mVarArr));
                return null;
            }
            try {
                return Double.toString(iVarC.getDoubleValue(this.f2887b));
            } catch (NumberFormatException unused) {
            }
        }
        return null;
    }

    public ByteOrder getByteOrder() {
        return this.f2887b;
    }
}
