package androidx.camera.core.impl.utils;

import android.location.Location;
import androidx.camera.core.e2;
import androidx.camera.core.z1;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class h {
    public static final long INVALID_TIMESTAMP = -1;
    public static final String TAG_THUMBNAIL_ORIENTATION = "ThumbnailOrientation";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String f2948c = "h";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final ThreadLocal f2949d = new a();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final ThreadLocal f2950e = new b();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final ThreadLocal f2951f = new c();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final List f2952g = getAllExifTags();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final List f2953h = Arrays.asList(o5.a.TAG_IMAGE_WIDTH, o5.a.TAG_IMAGE_LENGTH, o5.a.TAG_PIXEL_X_DIMENSION, o5.a.TAG_PIXEL_Y_DIMENSION, o5.a.TAG_COMPRESSION, o5.a.TAG_JPEG_INTERCHANGE_FORMAT, o5.a.TAG_JPEG_INTERCHANGE_FORMAT_LENGTH, o5.a.TAG_THUMBNAIL_IMAGE_LENGTH, o5.a.TAG_THUMBNAIL_IMAGE_WIDTH, "ThumbnailOrientation");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final o5.a f2954a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f2955b = false;

    public class a extends ThreadLocal {
        @Override // java.lang.ThreadLocal
        public SimpleDateFormat initialValue() {
            return new SimpleDateFormat("yyyy:MM:dd", Locale.US);
        }
    }

    public class b extends ThreadLocal {
        @Override // java.lang.ThreadLocal
        public SimpleDateFormat initialValue() {
            return new SimpleDateFormat("HH:mm:ss", Locale.US);
        }
    }

    public class c extends ThreadLocal {
        @Override // java.lang.ThreadLocal
        public SimpleDateFormat initialValue() {
            return new SimpleDateFormat("yyyy:MM:dd HH:mm:ss", Locale.US);
        }
    }

    public static final class d {

        public static final class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final double f2956a;

            public a(double d10) {
                this.f2956a = d10;
            }

            public double a() {
                return this.f2956a / 2.23694d;
            }
        }

        public static a a(double d10) {
            return new a(d10 * 0.621371d);
        }

        public static a b(double d10) {
            return new a(d10 * 1.15078d);
        }

        public static a c(double d10) {
            return new a(d10);
        }
    }

    public h(o5.a aVar) {
        this.f2954a = aVar;
    }

    public static Date b(String str) {
        return ((SimpleDateFormat) f2949d.get()).parse(str);
    }

    public static Date c(String str) {
        return ((SimpleDateFormat) f2951f.get()).parse(str);
    }

    public static h createFromFile(File file) throws IOException {
        return createFromFileString(file.toString());
    }

    public static h createFromFileString(String str) throws IOException {
        return new h(new o5.a(str));
    }

    public static h createFromImageProxy(z1 z1Var) throws IOException {
        ByteBuffer buffer = z1Var.getPlanes()[0].getBuffer();
        buffer.rewind();
        byte[] bArr = new byte[buffer.capacity()];
        buffer.get(bArr);
        return createFromInputStream(new ByteArrayInputStream(bArr));
    }

    public static h createFromInputStream(InputStream inputStream) throws IOException {
        return new h(new o5.a(inputStream));
    }

    public static Date d(String str) {
        return ((SimpleDateFormat) f2950e.get()).parse(str);
    }

    public static String e(long j10) {
        return ((SimpleDateFormat) f2951f.get()).format(new Date(j10));
    }

    public static List<String> getAllExifTags() {
        return Arrays.asList(o5.a.TAG_IMAGE_WIDTH, o5.a.TAG_IMAGE_LENGTH, o5.a.TAG_BITS_PER_SAMPLE, o5.a.TAG_COMPRESSION, o5.a.TAG_PHOTOMETRIC_INTERPRETATION, o5.a.TAG_ORIENTATION, o5.a.TAG_SAMPLES_PER_PIXEL, o5.a.TAG_PLANAR_CONFIGURATION, o5.a.TAG_Y_CB_CR_SUB_SAMPLING, o5.a.TAG_Y_CB_CR_POSITIONING, o5.a.TAG_X_RESOLUTION, o5.a.TAG_Y_RESOLUTION, o5.a.TAG_RESOLUTION_UNIT, o5.a.TAG_STRIP_OFFSETS, o5.a.TAG_ROWS_PER_STRIP, o5.a.TAG_STRIP_BYTE_COUNTS, o5.a.TAG_JPEG_INTERCHANGE_FORMAT, o5.a.TAG_JPEG_INTERCHANGE_FORMAT_LENGTH, o5.a.TAG_TRANSFER_FUNCTION, o5.a.TAG_WHITE_POINT, o5.a.TAG_PRIMARY_CHROMATICITIES, o5.a.TAG_Y_CB_CR_COEFFICIENTS, o5.a.TAG_REFERENCE_BLACK_WHITE, o5.a.TAG_DATETIME, o5.a.TAG_IMAGE_DESCRIPTION, o5.a.TAG_MAKE, o5.a.TAG_MODEL, o5.a.TAG_SOFTWARE, o5.a.TAG_ARTIST, o5.a.TAG_COPYRIGHT, o5.a.TAG_EXIF_VERSION, o5.a.TAG_FLASHPIX_VERSION, o5.a.TAG_COLOR_SPACE, o5.a.TAG_GAMMA, o5.a.TAG_PIXEL_X_DIMENSION, o5.a.TAG_PIXEL_Y_DIMENSION, o5.a.TAG_COMPONENTS_CONFIGURATION, o5.a.TAG_COMPRESSED_BITS_PER_PIXEL, o5.a.TAG_MAKER_NOTE, o5.a.TAG_USER_COMMENT, o5.a.TAG_RELATED_SOUND_FILE, o5.a.TAG_DATETIME_ORIGINAL, o5.a.TAG_DATETIME_DIGITIZED, o5.a.TAG_OFFSET_TIME, o5.a.TAG_OFFSET_TIME_ORIGINAL, o5.a.TAG_OFFSET_TIME_DIGITIZED, o5.a.TAG_SUBSEC_TIME, o5.a.TAG_SUBSEC_TIME_ORIGINAL, o5.a.TAG_SUBSEC_TIME_DIGITIZED, o5.a.TAG_EXPOSURE_TIME, o5.a.TAG_F_NUMBER, o5.a.TAG_EXPOSURE_PROGRAM, o5.a.TAG_SPECTRAL_SENSITIVITY, o5.a.TAG_PHOTOGRAPHIC_SENSITIVITY, o5.a.TAG_OECF, o5.a.TAG_SENSITIVITY_TYPE, o5.a.TAG_STANDARD_OUTPUT_SENSITIVITY, o5.a.TAG_RECOMMENDED_EXPOSURE_INDEX, o5.a.TAG_ISO_SPEED, o5.a.TAG_ISO_SPEED_LATITUDE_YYY, o5.a.TAG_ISO_SPEED_LATITUDE_ZZZ, o5.a.TAG_SHUTTER_SPEED_VALUE, o5.a.TAG_APERTURE_VALUE, o5.a.TAG_BRIGHTNESS_VALUE, o5.a.TAG_EXPOSURE_BIAS_VALUE, o5.a.TAG_MAX_APERTURE_VALUE, o5.a.TAG_SUBJECT_DISTANCE, o5.a.TAG_METERING_MODE, o5.a.TAG_LIGHT_SOURCE, o5.a.TAG_FLASH, o5.a.TAG_SUBJECT_AREA, o5.a.TAG_FOCAL_LENGTH, o5.a.TAG_FLASH_ENERGY, o5.a.TAG_SPATIAL_FREQUENCY_RESPONSE, o5.a.TAG_FOCAL_PLANE_X_RESOLUTION, o5.a.TAG_FOCAL_PLANE_Y_RESOLUTION, o5.a.TAG_FOCAL_PLANE_RESOLUTION_UNIT, o5.a.TAG_SUBJECT_LOCATION, o5.a.TAG_EXPOSURE_INDEX, o5.a.TAG_SENSING_METHOD, o5.a.TAG_FILE_SOURCE, o5.a.TAG_SCENE_TYPE, o5.a.TAG_CFA_PATTERN, o5.a.TAG_CUSTOM_RENDERED, o5.a.TAG_EXPOSURE_MODE, o5.a.TAG_WHITE_BALANCE, o5.a.TAG_DIGITAL_ZOOM_RATIO, o5.a.TAG_FOCAL_LENGTH_IN_35MM_FILM, o5.a.TAG_SCENE_CAPTURE_TYPE, o5.a.TAG_GAIN_CONTROL, o5.a.TAG_CONTRAST, o5.a.TAG_SATURATION, o5.a.TAG_SHARPNESS, o5.a.TAG_DEVICE_SETTING_DESCRIPTION, o5.a.TAG_SUBJECT_DISTANCE_RANGE, o5.a.TAG_IMAGE_UNIQUE_ID, "CameraOwnerName", o5.a.TAG_BODY_SERIAL_NUMBER, o5.a.TAG_LENS_SPECIFICATION, o5.a.TAG_LENS_MAKE, o5.a.TAG_LENS_MODEL, o5.a.TAG_LENS_SERIAL_NUMBER, o5.a.TAG_GPS_VERSION_ID, o5.a.TAG_GPS_LATITUDE_REF, o5.a.TAG_GPS_LATITUDE, o5.a.TAG_GPS_LONGITUDE_REF, o5.a.TAG_GPS_LONGITUDE, o5.a.TAG_GPS_ALTITUDE_REF, o5.a.TAG_GPS_ALTITUDE, o5.a.TAG_GPS_TIMESTAMP, o5.a.TAG_GPS_SATELLITES, o5.a.TAG_GPS_STATUS, o5.a.TAG_GPS_MEASURE_MODE, o5.a.TAG_GPS_DOP, o5.a.TAG_GPS_SPEED_REF, o5.a.TAG_GPS_SPEED, o5.a.TAG_GPS_TRACK_REF, o5.a.TAG_GPS_TRACK, o5.a.TAG_GPS_IMG_DIRECTION_REF, o5.a.TAG_GPS_IMG_DIRECTION, o5.a.TAG_GPS_MAP_DATUM, o5.a.TAG_GPS_DEST_LATITUDE_REF, o5.a.TAG_GPS_DEST_LATITUDE, o5.a.TAG_GPS_DEST_LONGITUDE_REF, o5.a.TAG_GPS_DEST_LONGITUDE, o5.a.TAG_GPS_DEST_BEARING_REF, o5.a.TAG_GPS_DEST_BEARING, o5.a.TAG_GPS_DEST_DISTANCE_REF, o5.a.TAG_GPS_DEST_DISTANCE, o5.a.TAG_GPS_PROCESSING_METHOD, o5.a.TAG_GPS_AREA_INFORMATION, o5.a.TAG_GPS_DATESTAMP, o5.a.TAG_GPS_DIFFERENTIAL, o5.a.TAG_GPS_H_POSITIONING_ERROR, o5.a.TAG_INTEROPERABILITY_INDEX, o5.a.TAG_THUMBNAIL_IMAGE_LENGTH, o5.a.TAG_THUMBNAIL_IMAGE_WIDTH, "ThumbnailOrientation", o5.a.TAG_DNG_VERSION, o5.a.TAG_DEFAULT_CROP_SIZE, o5.a.TAG_ORF_THUMBNAIL_IMAGE, o5.a.TAG_ORF_PREVIEW_IMAGE_START, o5.a.TAG_ORF_PREVIEW_IMAGE_LENGTH, o5.a.TAG_ORF_ASPECT_FRAME, o5.a.TAG_RW2_SENSOR_BOTTOM_BORDER, o5.a.TAG_RW2_SENSOR_LEFT_BORDER, o5.a.TAG_RW2_SENSOR_RIGHT_BORDER, o5.a.TAG_RW2_SENSOR_TOP_BORDER, o5.a.TAG_RW2_ISO, o5.a.TAG_RW2_JPG_FROM_RAW, o5.a.TAG_XMP, o5.a.TAG_NEW_SUBFILE_TYPE, o5.a.TAG_SUBFILE_TYPE);
    }

    public final void a() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        String strE = e(jCurrentTimeMillis);
        this.f2954a.setAttribute(o5.a.TAG_DATETIME, strE);
        try {
            this.f2954a.setAttribute(o5.a.TAG_SUBSEC_TIME, Long.toString(jCurrentTimeMillis - c(strE).getTime()));
        } catch (ParseException unused) {
        }
    }

    public void attachLocation(Location location) {
        this.f2954a.setGpsInfo(location);
    }

    public void attachTimestamp() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        String strE = e(jCurrentTimeMillis);
        this.f2954a.setAttribute(o5.a.TAG_DATETIME_ORIGINAL, strE);
        this.f2954a.setAttribute(o5.a.TAG_DATETIME_DIGITIZED, strE);
        try {
            String string = Long.toString(jCurrentTimeMillis - c(strE).getTime());
            this.f2954a.setAttribute(o5.a.TAG_SUBSEC_TIME_ORIGINAL, string);
            this.f2954a.setAttribute(o5.a.TAG_SUBSEC_TIME_DIGITIZED, string);
        } catch (ParseException unused) {
        }
        this.f2955b = false;
    }

    public void copyToCroppedImage(h hVar) {
        ArrayList<String> arrayList = new ArrayList(f2952g);
        arrayList.removeAll(f2953h);
        for (String str : arrayList) {
            String attribute = this.f2954a.getAttribute(str);
            String attribute2 = hVar.f2954a.getAttribute(str);
            if (attribute != null && !attribute.equals(attribute2)) {
                hVar.f2954a.setAttribute(str, attribute);
            }
        }
    }

    public final long f(String str) {
        if (str == null) {
            return -1L;
        }
        try {
            return c(str).getTime();
        } catch (ParseException unused) {
            return -1L;
        }
    }

    public void flipHorizontally() {
        int i10;
        switch (getOrientation()) {
            case 2:
                i10 = 1;
                break;
            case 3:
                i10 = 4;
                break;
            case 4:
                i10 = 3;
                break;
            case 5:
                i10 = 6;
                break;
            case 6:
                i10 = 5;
                break;
            case 7:
                i10 = 8;
                break;
            case 8:
                i10 = 7;
                break;
            default:
                i10 = 2;
                break;
        }
        this.f2954a.setAttribute(o5.a.TAG_ORIENTATION, String.valueOf(i10));
    }

    public void flipVertically() {
        int i10;
        switch (getOrientation()) {
            case 2:
                i10 = 3;
                break;
            case 3:
                i10 = 2;
                break;
            case 4:
                i10 = 1;
                break;
            case 5:
                i10 = 8;
                break;
            case 6:
                i10 = 7;
                break;
            case 7:
                i10 = 6;
                break;
            case 8:
                i10 = 5;
                break;
            default:
                i10 = 4;
                break;
        }
        this.f2954a.setAttribute(o5.a.TAG_ORIENTATION, String.valueOf(i10));
    }

    public final long g(String str, String str2) {
        if (str == null && str2 == null) {
            return -1L;
        }
        if (str2 == null) {
            try {
                return b(str).getTime();
            } catch (ParseException unused) {
                return -1L;
            }
        }
        if (str == null) {
            try {
                return d(str2).getTime();
            } catch (ParseException unused2) {
                return -1L;
            }
        }
        return f(str + " " + str2);
    }

    public String getDescription() {
        return this.f2954a.getAttribute(o5.a.TAG_IMAGE_DESCRIPTION);
    }

    public o5.a getExifInterface() {
        return this.f2954a;
    }

    public int getHeight() {
        return this.f2954a.getAttributeInt(o5.a.TAG_IMAGE_LENGTH, 0);
    }

    public long getLastModifiedTimestamp() {
        long jF = f(this.f2954a.getAttribute(o5.a.TAG_DATETIME));
        if (jF == -1) {
            return -1L;
        }
        String attribute = this.f2954a.getAttribute(o5.a.TAG_SUBSEC_TIME);
        if (attribute == null) {
            return jF;
        }
        try {
            long j10 = Long.parseLong(attribute);
            while (j10 > 1000) {
                j10 /= 10;
            }
            return jF + j10;
        } catch (NumberFormatException unused) {
            return jF;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00a9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public android.location.Location getLocation() {
        /*
            r16 = this;
            r0 = r16
            o5.a r1 = r0.f2954a
            java.lang.String r2 = "GPSProcessingMethod"
            java.lang.String r1 = r1.getAttribute(r2)
            o5.a r2 = r0.f2954a
            double[] r2 = r2.getLatLong()
            o5.a r3 = r0.f2954a
            r4 = 0
            double r6 = r3.getAltitude(r4)
            o5.a r3 = r0.f2954a
            java.lang.String r8 = "GPSSpeed"
            double r8 = r3.getAttributeDouble(r8, r4)
            o5.a r3 = r0.f2954a
            java.lang.String r10 = "GPSSpeedRef"
            java.lang.String r3 = r3.getAttribute(r10)
            java.lang.String r10 = "K"
            if (r3 != 0) goto L2d
            r3 = r10
        L2d:
            o5.a r11 = r0.f2954a
            java.lang.String r12 = "GPSDateStamp"
            java.lang.String r11 = r11.getAttribute(r12)
            o5.a r12 = r0.f2954a
            java.lang.String r13 = "GPSTimeStamp"
            java.lang.String r12 = r12.getAttribute(r13)
            long r11 = r0.g(r11, r12)
            if (r2 != 0) goto L45
            r1 = 0
            return r1
        L45:
            if (r1 != 0) goto L49
            java.lang.String r1 = androidx.camera.core.impl.utils.h.f2948c
        L49:
            android.location.Location r13 = new android.location.Location
            r13.<init>(r1)
            r1 = 0
            r14 = r2[r1]
            r13.setLatitude(r14)
            r14 = 1
            r1 = r2[r14]
            r13.setLongitude(r1)
            int r1 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r1 == 0) goto L61
            r13.setAltitude(r6)
        L61:
            int r1 = (r8 > r4 ? 1 : (r8 == r4 ? 0 : -1))
            if (r1 == 0) goto Lb5
            int r1 = r3.hashCode()
            r2 = 75
            if (r1 == r2) goto L8a
            r2 = 77
            if (r1 == r2) goto L80
            r2 = 78
            if (r1 == r2) goto L76
            goto L92
        L76:
            java.lang.String r1 = "N"
            boolean r1 = r3.equals(r1)
            if (r1 == 0) goto L92
            r1 = r14
            goto L93
        L80:
            java.lang.String r1 = "M"
            boolean r1 = r3.equals(r1)
            if (r1 == 0) goto L92
            r1 = 0
            goto L93
        L8a:
            boolean r1 = r3.equals(r10)
            if (r1 == 0) goto L92
            r1 = 2
            goto L93
        L92:
            r1 = -1
        L93:
            if (r1 == 0) goto La9
            if (r1 == r14) goto La0
            androidx.camera.core.impl.utils.h$d$a r1 = androidx.camera.core.impl.utils.h.d.a(r8)
            double r1 = r1.a()
            goto Lb1
        La0:
            androidx.camera.core.impl.utils.h$d$a r1 = androidx.camera.core.impl.utils.h.d.b(r8)
            double r1 = r1.a()
            goto Lb1
        La9:
            androidx.camera.core.impl.utils.h$d$a r1 = androidx.camera.core.impl.utils.h.d.c(r8)
            double r1 = r1.a()
        Lb1:
            float r1 = (float) r1
            r13.setSpeed(r1)
        Lb5:
            r1 = -1
            int r1 = (r11 > r1 ? 1 : (r11 == r1 ? 0 : -1))
            if (r1 == 0) goto Lbe
            r13.setTime(r11)
        Lbe:
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.camera.core.impl.utils.h.getLocation():android.location.Location");
    }

    public String getMetadata() {
        return this.f2954a.getAttribute(o5.a.TAG_XMP);
    }

    public int getOrientation() {
        return this.f2954a.getAttributeInt(o5.a.TAG_ORIENTATION, 0);
    }

    public int getRotation() {
        switch (getOrientation()) {
            case 3:
            case 4:
                return 180;
            case 5:
                return 270;
            case 6:
            case 7:
                return 90;
            case 8:
                return 270;
            default:
                return 0;
        }
    }

    public long getTimestamp() {
        long jF = f(this.f2954a.getAttribute(o5.a.TAG_DATETIME_ORIGINAL));
        if (jF == -1) {
            return -1L;
        }
        String attribute = this.f2954a.getAttribute(o5.a.TAG_SUBSEC_TIME_ORIGINAL);
        if (attribute == null) {
            return jF;
        }
        try {
            long j10 = Long.parseLong(attribute);
            while (j10 > 1000) {
                j10 /= 10;
            }
            return jF + j10;
        } catch (NumberFormatException unused) {
            return jF;
        }
    }

    public int getWidth() {
        return this.f2954a.getAttributeInt(o5.a.TAG_IMAGE_WIDTH, 0);
    }

    public boolean isFlippedHorizontally() {
        return getOrientation() == 2;
    }

    public boolean isFlippedVertically() {
        int orientation = getOrientation();
        return orientation == 4 || orientation == 5 || orientation == 7;
    }

    public void removeLocation() {
        this.f2954a.setAttribute(o5.a.TAG_GPS_PROCESSING_METHOD, null);
        this.f2954a.setAttribute(o5.a.TAG_GPS_LATITUDE, null);
        this.f2954a.setAttribute(o5.a.TAG_GPS_LATITUDE_REF, null);
        this.f2954a.setAttribute(o5.a.TAG_GPS_LONGITUDE, null);
        this.f2954a.setAttribute(o5.a.TAG_GPS_LONGITUDE_REF, null);
        this.f2954a.setAttribute(o5.a.TAG_GPS_ALTITUDE, null);
        this.f2954a.setAttribute(o5.a.TAG_GPS_ALTITUDE_REF, null);
        this.f2954a.setAttribute(o5.a.TAG_GPS_SPEED, null);
        this.f2954a.setAttribute(o5.a.TAG_GPS_SPEED_REF, null);
        this.f2954a.setAttribute(o5.a.TAG_GPS_DATESTAMP, null);
        this.f2954a.setAttribute(o5.a.TAG_GPS_TIMESTAMP, null);
    }

    public void removeTimestamp() {
        this.f2954a.setAttribute(o5.a.TAG_DATETIME, null);
        this.f2954a.setAttribute(o5.a.TAG_DATETIME_ORIGINAL, null);
        this.f2954a.setAttribute(o5.a.TAG_DATETIME_DIGITIZED, null);
        this.f2954a.setAttribute(o5.a.TAG_SUBSEC_TIME, null);
        this.f2954a.setAttribute(o5.a.TAG_SUBSEC_TIME_ORIGINAL, null);
        this.f2954a.setAttribute(o5.a.TAG_SUBSEC_TIME_DIGITIZED, null);
        this.f2955b = true;
    }

    public void rotate(int i10) {
        if (i10 % 90 != 0) {
            e2.w(f2948c, String.format(Locale.US, "Can only rotate in right angles (eg. 0, 90, 180, 270). %d is unsupported.", Integer.valueOf(i10)));
            this.f2954a.setAttribute(o5.a.TAG_ORIENTATION, String.valueOf(0));
            return;
        }
        int i11 = i10 % 360;
        int orientation = getOrientation();
        while (i11 < 0) {
            i11 += 90;
            switch (orientation) {
                case 2:
                    orientation = 5;
                    break;
                case 3:
                case 8:
                    orientation = 6;
                    break;
                case 4:
                    orientation = 7;
                    break;
                case 5:
                    orientation = 4;
                    break;
                case 6:
                    orientation = 1;
                    break;
                case 7:
                    orientation = 2;
                    break;
                default:
                    orientation = 8;
                    break;
            }
        }
        while (i11 > 0) {
            i11 -= 90;
            switch (orientation) {
                case 2:
                    orientation = 7;
                    break;
                case 3:
                    orientation = 8;
                    break;
                case 4:
                    orientation = 5;
                    break;
                case 5:
                    orientation = 2;
                    break;
                case 6:
                    orientation = 3;
                    break;
                case 7:
                    orientation = 4;
                    break;
                case 8:
                    orientation = 1;
                    break;
                default:
                    orientation = 6;
                    break;
            }
        }
        this.f2954a.setAttribute(o5.a.TAG_ORIENTATION, String.valueOf(orientation));
    }

    public void save() throws Throwable {
        if (!this.f2955b) {
            a();
        }
        this.f2954a.saveAttributes();
    }

    public void setDescription(String str) {
        this.f2954a.setAttribute(o5.a.TAG_IMAGE_DESCRIPTION, str);
    }

    public void setOrientation(int i10) {
        this.f2954a.setAttribute(o5.a.TAG_ORIENTATION, String.valueOf(i10));
    }

    public String toString() {
        return String.format(Locale.ENGLISH, "Exif{width=%s, height=%s, rotation=%d, isFlippedVertically=%s, isFlippedHorizontally=%s, location=%s, timestamp=%s, description=%s}", Integer.valueOf(getWidth()), Integer.valueOf(getHeight()), Integer.valueOf(getRotation()), Boolean.valueOf(isFlippedVertically()), Boolean.valueOf(isFlippedHorizontally()), getLocation(), Long.valueOf(getTimestamp()), getDescription());
    }
}
