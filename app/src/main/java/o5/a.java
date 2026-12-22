package o5;

import android.annotation.SuppressLint;
import android.content.res.AssetManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.location.Location;
import android.media.MediaDataSource;
import android.media.MediaMetadataRetriever;
import android.os.Build;
import android.system.OsConstants;
import android.util.Log;
import android.util.Pair;
import androidx.annotation.NonNull;
import androidx.constraintlayout.core.motion.utils.x;
import androidx.constraintlayout.core.widgets.i;
import com.facebook.appevents.AppEventsConstants;
import com.google.common.base.Ascii;
import j$.util.DesugarTimeZone;
import j$.util.Objects;
import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInput;
import java.io.DataInputStream;
import java.io.EOFException;
import java.io.File;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.text.ParsePosition;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.CRC32;
import o5.b;
import okhttp3.internal.ws.WebSocketProtocol;
import org.apache.commons.sudcompress.archivers.zip.UnixStat;
import org.apache.http.message.r;
import org.msgpack.core.c;
import org.slf4j.Marker;

/* JADX INFO: loaded from: classes3.dex */
public class a {
    public static final short ALTITUDE_ABOVE_SEA_LEVEL = 0;
    public static final short ALTITUDE_BELOW_SEA_LEVEL = 1;
    public static final int COLOR_SPACE_S_RGB = 1;
    public static final int COLOR_SPACE_UNCALIBRATED = 65535;
    public static final short CONTRAST_HARD = 2;
    public static final short CONTRAST_NORMAL = 0;
    public static final short CONTRAST_SOFT = 1;
    public static final int DATA_DEFLATE_ZIP = 8;
    public static final int DATA_HUFFMAN_COMPRESSED = 2;
    public static final int DATA_JPEG = 6;
    public static final int DATA_JPEG_COMPRESSED = 7;
    public static final int DATA_LOSSY_JPEG = 34892;
    public static final int DATA_PACK_BITS_COMPRESSED = 32773;
    public static final int DATA_UNCOMPRESSED = 1;
    public static final short EXPOSURE_MODE_AUTO = 0;
    public static final short EXPOSURE_MODE_AUTO_BRACKET = 2;
    public static final short EXPOSURE_MODE_MANUAL = 1;
    public static final short EXPOSURE_PROGRAM_ACTION = 6;
    public static final short EXPOSURE_PROGRAM_APERTURE_PRIORITY = 3;
    public static final short EXPOSURE_PROGRAM_CREATIVE = 5;
    public static final short EXPOSURE_PROGRAM_LANDSCAPE_MODE = 8;
    public static final short EXPOSURE_PROGRAM_MANUAL = 1;
    public static final short EXPOSURE_PROGRAM_NORMAL = 2;
    public static final short EXPOSURE_PROGRAM_NOT_DEFINED = 0;
    public static final short EXPOSURE_PROGRAM_PORTRAIT_MODE = 7;
    public static final short EXPOSURE_PROGRAM_SHUTTER_PRIORITY = 4;
    public static final short FILE_SOURCE_DSC = 3;
    public static final short FILE_SOURCE_OTHER = 0;
    public static final short FILE_SOURCE_REFLEX_SCANNER = 2;
    public static final short FILE_SOURCE_TRANSPARENT_SCANNER = 1;
    public static final short FLAG_FLASH_FIRED = 1;
    public static final short FLAG_FLASH_MODE_AUTO = 24;
    public static final short FLAG_FLASH_MODE_COMPULSORY_FIRING = 8;
    public static final short FLAG_FLASH_MODE_COMPULSORY_SUPPRESSION = 16;
    public static final short FLAG_FLASH_NO_FLASH_FUNCTION = 32;
    public static final short FLAG_FLASH_RED_EYE_SUPPORTED = 64;
    public static final short FLAG_FLASH_RETURN_LIGHT_DETECTED = 6;
    public static final short FLAG_FLASH_RETURN_LIGHT_NOT_DETECTED = 4;
    public static final short FORMAT_CHUNKY = 1;
    public static final short FORMAT_PLANAR = 2;
    public static final short GAIN_CONTROL_HIGH_GAIN_DOWN = 4;
    public static final short GAIN_CONTROL_HIGH_GAIN_UP = 2;
    public static final short GAIN_CONTROL_LOW_GAIN_DOWN = 3;
    public static final short GAIN_CONTROL_LOW_GAIN_UP = 1;
    public static final short GAIN_CONTROL_NONE = 0;
    public static final String GPS_DIRECTION_MAGNETIC = "M";
    public static final String GPS_DIRECTION_TRUE = "T";
    public static final String GPS_DISTANCE_KILOMETERS = "K";
    public static final String GPS_DISTANCE_MILES = "M";
    public static final String GPS_DISTANCE_NAUTICAL_MILES = "N";
    public static final String GPS_MEASUREMENT_2D = "2";
    public static final String GPS_MEASUREMENT_3D = "3";
    public static final short GPS_MEASUREMENT_DIFFERENTIAL_CORRECTED = 1;
    public static final String GPS_MEASUREMENT_INTERRUPTED = "V";
    public static final String GPS_MEASUREMENT_IN_PROGRESS = "A";
    public static final short GPS_MEASUREMENT_NO_DIFFERENTIAL = 0;
    public static final String GPS_SPEED_KILOMETERS_PER_HOUR = "K";
    public static final String GPS_SPEED_KNOTS = "N";
    public static final String GPS_SPEED_MILES_PER_HOUR = "M";
    public static final String LATITUDE_NORTH = "N";
    public static final String LATITUDE_SOUTH = "S";
    public static final short LIGHT_SOURCE_CLOUDY_WEATHER = 10;
    public static final short LIGHT_SOURCE_COOL_WHITE_FLUORESCENT = 14;
    public static final short LIGHT_SOURCE_D50 = 23;
    public static final short LIGHT_SOURCE_D55 = 20;
    public static final short LIGHT_SOURCE_D65 = 21;
    public static final short LIGHT_SOURCE_D75 = 22;
    public static final short LIGHT_SOURCE_DAYLIGHT = 1;
    public static final short LIGHT_SOURCE_DAYLIGHT_FLUORESCENT = 12;
    public static final short LIGHT_SOURCE_DAY_WHITE_FLUORESCENT = 13;
    public static final short LIGHT_SOURCE_FINE_WEATHER = 9;
    public static final short LIGHT_SOURCE_FLASH = 4;
    public static final short LIGHT_SOURCE_FLUORESCENT = 2;
    public static final short LIGHT_SOURCE_ISO_STUDIO_TUNGSTEN = 24;
    public static final short LIGHT_SOURCE_OTHER = 255;
    public static final short LIGHT_SOURCE_SHADE = 11;
    public static final short LIGHT_SOURCE_STANDARD_LIGHT_A = 17;
    public static final short LIGHT_SOURCE_STANDARD_LIGHT_B = 18;
    public static final short LIGHT_SOURCE_STANDARD_LIGHT_C = 19;
    public static final short LIGHT_SOURCE_TUNGSTEN = 3;
    public static final short LIGHT_SOURCE_UNKNOWN = 0;
    public static final short LIGHT_SOURCE_WARM_WHITE_FLUORESCENT = 16;
    public static final short LIGHT_SOURCE_WHITE_FLUORESCENT = 15;
    public static final String LONGITUDE_EAST = "E";
    public static final String LONGITUDE_WEST = "W";
    public static final short METERING_MODE_AVERAGE = 1;
    public static final short METERING_MODE_CENTER_WEIGHT_AVERAGE = 2;
    public static final short METERING_MODE_MULTI_SPOT = 4;
    public static final short METERING_MODE_OTHER = 255;
    public static final short METERING_MODE_PARTIAL = 6;
    public static final short METERING_MODE_PATTERN = 5;
    public static final short METERING_MODE_SPOT = 3;
    public static final short METERING_MODE_UNKNOWN = 0;
    public static final int ORIENTATION_FLIP_HORIZONTAL = 2;
    public static final int ORIENTATION_FLIP_VERTICAL = 4;
    public static final int ORIENTATION_NORMAL = 1;
    public static final int ORIENTATION_ROTATE_180 = 3;
    public static final int ORIENTATION_ROTATE_270 = 8;
    public static final int ORIENTATION_ROTATE_90 = 6;
    public static final int ORIENTATION_TRANSPOSE = 5;
    public static final int ORIENTATION_TRANSVERSE = 7;
    public static final int ORIENTATION_UNDEFINED = 0;
    public static final int ORIGINAL_RESOLUTION_IMAGE = 0;
    public static final int PHOTOMETRIC_INTERPRETATION_BLACK_IS_ZERO = 1;
    public static final int PHOTOMETRIC_INTERPRETATION_RGB = 2;
    public static final int PHOTOMETRIC_INTERPRETATION_WHITE_IS_ZERO = 0;
    public static final int PHOTOMETRIC_INTERPRETATION_YCBCR = 6;
    public static SimpleDateFormat R = null;
    public static final int REDUCED_RESOLUTION_IMAGE = 1;
    public static final short RENDERED_PROCESS_CUSTOM = 1;
    public static final short RENDERED_PROCESS_NORMAL = 0;
    public static final short RESOLUTION_UNIT_CENTIMETERS = 3;
    public static final short RESOLUTION_UNIT_INCHES = 2;
    public static SimpleDateFormat S = null;
    public static final short SATURATION_HIGH = 0;
    public static final short SATURATION_LOW = 0;
    public static final short SATURATION_NORMAL = 0;
    public static final short SCENE_CAPTURE_TYPE_LANDSCAPE = 1;
    public static final short SCENE_CAPTURE_TYPE_NIGHT = 3;
    public static final short SCENE_CAPTURE_TYPE_PORTRAIT = 2;
    public static final short SCENE_CAPTURE_TYPE_STANDARD = 0;
    public static final short SCENE_TYPE_DIRECTLY_PHOTOGRAPHED = 1;
    public static final short SENSITIVITY_TYPE_ISO_SPEED = 3;
    public static final short SENSITIVITY_TYPE_REI = 2;
    public static final short SENSITIVITY_TYPE_REI_AND_ISO = 6;
    public static final short SENSITIVITY_TYPE_SOS = 1;
    public static final short SENSITIVITY_TYPE_SOS_AND_ISO = 5;
    public static final short SENSITIVITY_TYPE_SOS_AND_REI = 4;
    public static final short SENSITIVITY_TYPE_SOS_AND_REI_AND_ISO = 7;
    public static final short SENSITIVITY_TYPE_UNKNOWN = 0;
    public static final short SENSOR_TYPE_COLOR_SEQUENTIAL = 5;
    public static final short SENSOR_TYPE_COLOR_SEQUENTIAL_LINEAR = 8;
    public static final short SENSOR_TYPE_NOT_DEFINED = 1;
    public static final short SENSOR_TYPE_ONE_CHIP = 2;
    public static final short SENSOR_TYPE_THREE_CHIP = 4;
    public static final short SENSOR_TYPE_TRILINEAR = 7;
    public static final short SENSOR_TYPE_TWO_CHIP = 3;
    public static final short SHARPNESS_HARD = 2;
    public static final short SHARPNESS_NORMAL = 0;
    public static final short SHARPNESS_SOFT = 1;
    public static final int STREAM_TYPE_EXIF_DATA_ONLY = 1;
    public static final int STREAM_TYPE_FULL_IMAGE_DATA = 0;
    public static final short SUBJECT_DISTANCE_RANGE_CLOSE_VIEW = 2;
    public static final short SUBJECT_DISTANCE_RANGE_DISTANT_VIEW = 3;
    public static final short SUBJECT_DISTANCE_RANGE_MACRO = 1;
    public static final short SUBJECT_DISTANCE_RANGE_UNKNOWN = 0;
    public static final String TAG_APERTURE_VALUE = "ApertureValue";
    public static final String TAG_ARTIST = "Artist";
    public static final String TAG_BITS_PER_SAMPLE = "BitsPerSample";
    public static final String TAG_BODY_SERIAL_NUMBER = "BodySerialNumber";
    public static final String TAG_BRIGHTNESS_VALUE = "BrightnessValue";

    @Deprecated
    public static final String TAG_CAMARA_OWNER_NAME = "CameraOwnerName";
    public static final String TAG_CAMERA_OWNER_NAME = "CameraOwnerName";
    public static final String TAG_CFA_PATTERN = "CFAPattern";
    public static final String TAG_COLOR_SPACE = "ColorSpace";
    public static final String TAG_COMPONENTS_CONFIGURATION = "ComponentsConfiguration";
    public static final String TAG_COMPRESSED_BITS_PER_PIXEL = "CompressedBitsPerPixel";
    public static final String TAG_COMPRESSION = "Compression";
    public static final String TAG_CONTRAST = "Contrast";
    public static final String TAG_COPYRIGHT = "Copyright";
    public static final String TAG_CUSTOM_RENDERED = "CustomRendered";
    public static final String TAG_DATETIME = "DateTime";
    public static final String TAG_DATETIME_DIGITIZED = "DateTimeDigitized";
    public static final String TAG_DATETIME_ORIGINAL = "DateTimeOriginal";
    public static final String TAG_DEFAULT_CROP_SIZE = "DefaultCropSize";
    public static final String TAG_DEVICE_SETTING_DESCRIPTION = "DeviceSettingDescription";
    public static final String TAG_DIGITAL_ZOOM_RATIO = "DigitalZoomRatio";
    public static final String TAG_DNG_VERSION = "DNGVersion";
    public static final String TAG_EXIF_VERSION = "ExifVersion";
    public static final String TAG_EXPOSURE_BIAS_VALUE = "ExposureBiasValue";
    public static final String TAG_EXPOSURE_INDEX = "ExposureIndex";
    public static final String TAG_EXPOSURE_MODE = "ExposureMode";
    public static final String TAG_EXPOSURE_PROGRAM = "ExposureProgram";
    public static final String TAG_EXPOSURE_TIME = "ExposureTime";
    public static final String TAG_FILE_SOURCE = "FileSource";
    public static final String TAG_FLASH = "Flash";
    public static final String TAG_FLASHPIX_VERSION = "FlashpixVersion";
    public static final String TAG_FLASH_ENERGY = "FlashEnergy";
    public static final String TAG_FOCAL_LENGTH = "FocalLength";
    public static final String TAG_FOCAL_LENGTH_IN_35MM_FILM = "FocalLengthIn35mmFilm";
    public static final String TAG_FOCAL_PLANE_RESOLUTION_UNIT = "FocalPlaneResolutionUnit";
    public static final String TAG_FOCAL_PLANE_X_RESOLUTION = "FocalPlaneXResolution";
    public static final String TAG_FOCAL_PLANE_Y_RESOLUTION = "FocalPlaneYResolution";
    public static final String TAG_F_NUMBER = "FNumber";
    public static final String TAG_GAIN_CONTROL = "GainControl";
    public static final String TAG_GAMMA = "Gamma";
    public static final String TAG_GPS_ALTITUDE = "GPSAltitude";
    public static final String TAG_GPS_ALTITUDE_REF = "GPSAltitudeRef";
    public static final String TAG_GPS_AREA_INFORMATION = "GPSAreaInformation";
    public static final String TAG_GPS_DATESTAMP = "GPSDateStamp";
    public static final String TAG_GPS_DEST_BEARING = "GPSDestBearing";
    public static final String TAG_GPS_DEST_BEARING_REF = "GPSDestBearingRef";
    public static final String TAG_GPS_DEST_DISTANCE = "GPSDestDistance";
    public static final String TAG_GPS_DEST_DISTANCE_REF = "GPSDestDistanceRef";
    public static final String TAG_GPS_DEST_LATITUDE = "GPSDestLatitude";
    public static final String TAG_GPS_DEST_LATITUDE_REF = "GPSDestLatitudeRef";
    public static final String TAG_GPS_DEST_LONGITUDE = "GPSDestLongitude";
    public static final String TAG_GPS_DEST_LONGITUDE_REF = "GPSDestLongitudeRef";
    public static final String TAG_GPS_DIFFERENTIAL = "GPSDifferential";
    public static final String TAG_GPS_DOP = "GPSDOP";
    public static final String TAG_GPS_H_POSITIONING_ERROR = "GPSHPositioningError";
    public static final String TAG_GPS_IMG_DIRECTION = "GPSImgDirection";
    public static final String TAG_GPS_IMG_DIRECTION_REF = "GPSImgDirectionRef";
    public static final String TAG_GPS_LATITUDE = "GPSLatitude";
    public static final String TAG_GPS_LATITUDE_REF = "GPSLatitudeRef";
    public static final String TAG_GPS_LONGITUDE = "GPSLongitude";
    public static final String TAG_GPS_LONGITUDE_REF = "GPSLongitudeRef";
    public static final String TAG_GPS_MAP_DATUM = "GPSMapDatum";
    public static final String TAG_GPS_MEASURE_MODE = "GPSMeasureMode";
    public static final String TAG_GPS_PROCESSING_METHOD = "GPSProcessingMethod";
    public static final String TAG_GPS_SATELLITES = "GPSSatellites";
    public static final String TAG_GPS_SPEED = "GPSSpeed";
    public static final String TAG_GPS_SPEED_REF = "GPSSpeedRef";
    public static final String TAG_GPS_STATUS = "GPSStatus";
    public static final String TAG_GPS_TIMESTAMP = "GPSTimeStamp";
    public static final String TAG_GPS_TRACK = "GPSTrack";
    public static final String TAG_GPS_TRACK_REF = "GPSTrackRef";
    public static final String TAG_GPS_VERSION_ID = "GPSVersionID";
    public static final String TAG_IMAGE_DESCRIPTION = "ImageDescription";
    public static final String TAG_IMAGE_LENGTH = "ImageLength";
    public static final String TAG_IMAGE_UNIQUE_ID = "ImageUniqueID";
    public static final String TAG_IMAGE_WIDTH = "ImageWidth";
    public static final String TAG_INTEROPERABILITY_INDEX = "InteroperabilityIndex";
    public static final String TAG_ISO_SPEED = "ISOSpeed";
    public static final String TAG_ISO_SPEED_LATITUDE_YYY = "ISOSpeedLatitudeyyy";
    public static final String TAG_ISO_SPEED_LATITUDE_ZZZ = "ISOSpeedLatitudezzz";

    @Deprecated
    public static final String TAG_ISO_SPEED_RATINGS = "ISOSpeedRatings";
    public static final String TAG_JPEG_INTERCHANGE_FORMAT = "JPEGInterchangeFormat";
    public static final String TAG_JPEG_INTERCHANGE_FORMAT_LENGTH = "JPEGInterchangeFormatLength";
    public static final String TAG_LENS_MAKE = "LensMake";
    public static final String TAG_LENS_MODEL = "LensModel";
    public static final String TAG_LENS_SERIAL_NUMBER = "LensSerialNumber";
    public static final String TAG_LENS_SPECIFICATION = "LensSpecification";
    public static final String TAG_LIGHT_SOURCE = "LightSource";
    public static final String TAG_MAKE = "Make";
    public static final String TAG_MAKER_NOTE = "MakerNote";
    public static final String TAG_MAX_APERTURE_VALUE = "MaxApertureValue";
    public static final String TAG_METERING_MODE = "MeteringMode";
    public static final String TAG_MODEL = "Model";
    public static final String TAG_NEW_SUBFILE_TYPE = "NewSubfileType";
    public static final String TAG_OECF = "OECF";
    public static final String TAG_OFFSET_TIME = "OffsetTime";
    public static final String TAG_OFFSET_TIME_DIGITIZED = "OffsetTimeDigitized";
    public static final String TAG_OFFSET_TIME_ORIGINAL = "OffsetTimeOriginal";
    public static final String TAG_ORF_ASPECT_FRAME = "AspectFrame";
    public static final String TAG_ORF_PREVIEW_IMAGE_LENGTH = "PreviewImageLength";
    public static final String TAG_ORF_PREVIEW_IMAGE_START = "PreviewImageStart";
    public static final String TAG_ORF_THUMBNAIL_IMAGE = "ThumbnailImage";
    public static final String TAG_ORIENTATION = "Orientation";
    public static final String TAG_PHOTOGRAPHIC_SENSITIVITY = "PhotographicSensitivity";
    public static final String TAG_PHOTOMETRIC_INTERPRETATION = "PhotometricInterpretation";
    public static final String TAG_PIXEL_X_DIMENSION = "PixelXDimension";
    public static final String TAG_PIXEL_Y_DIMENSION = "PixelYDimension";
    public static final String TAG_PLANAR_CONFIGURATION = "PlanarConfiguration";
    public static final String TAG_PRIMARY_CHROMATICITIES = "PrimaryChromaticities";
    public static final String TAG_RECOMMENDED_EXPOSURE_INDEX = "RecommendedExposureIndex";
    public static final String TAG_REFERENCE_BLACK_WHITE = "ReferenceBlackWhite";
    public static final String TAG_RELATED_SOUND_FILE = "RelatedSoundFile";
    public static final String TAG_RESOLUTION_UNIT = "ResolutionUnit";
    public static final String TAG_ROWS_PER_STRIP = "RowsPerStrip";
    public static final String TAG_RW2_ISO = "ISO";
    public static final String TAG_RW2_JPG_FROM_RAW = "JpgFromRaw";
    public static final String TAG_RW2_SENSOR_BOTTOM_BORDER = "SensorBottomBorder";
    public static final String TAG_RW2_SENSOR_LEFT_BORDER = "SensorLeftBorder";
    public static final String TAG_RW2_SENSOR_RIGHT_BORDER = "SensorRightBorder";
    public static final String TAG_RW2_SENSOR_TOP_BORDER = "SensorTopBorder";
    public static final String TAG_SAMPLES_PER_PIXEL = "SamplesPerPixel";
    public static final String TAG_SATURATION = "Saturation";
    public static final String TAG_SCENE_CAPTURE_TYPE = "SceneCaptureType";
    public static final String TAG_SCENE_TYPE = "SceneType";
    public static final String TAG_SENSING_METHOD = "SensingMethod";
    public static final String TAG_SENSITIVITY_TYPE = "SensitivityType";
    public static final String TAG_SHARPNESS = "Sharpness";
    public static final String TAG_SHUTTER_SPEED_VALUE = "ShutterSpeedValue";
    public static final String TAG_SOFTWARE = "Software";
    public static final String TAG_SPATIAL_FREQUENCY_RESPONSE = "SpatialFrequencyResponse";
    public static final String TAG_SPECTRAL_SENSITIVITY = "SpectralSensitivity";
    public static final String TAG_STANDARD_OUTPUT_SENSITIVITY = "StandardOutputSensitivity";
    public static final String TAG_STRIP_BYTE_COUNTS = "StripByteCounts";
    public static final String TAG_STRIP_OFFSETS = "StripOffsets";
    public static final String TAG_SUBFILE_TYPE = "SubfileType";
    public static final String TAG_SUBJECT_AREA = "SubjectArea";
    public static final String TAG_SUBJECT_DISTANCE = "SubjectDistance";
    public static final String TAG_SUBJECT_DISTANCE_RANGE = "SubjectDistanceRange";
    public static final String TAG_SUBJECT_LOCATION = "SubjectLocation";
    public static final String TAG_SUBSEC_TIME = "SubSecTime";
    public static final String TAG_SUBSEC_TIME_DIGITIZED = "SubSecTimeDigitized";
    public static final String TAG_SUBSEC_TIME_ORIGINAL = "SubSecTimeOriginal";
    public static final String TAG_THUMBNAIL_IMAGE_LENGTH = "ThumbnailImageLength";
    public static final String TAG_THUMBNAIL_IMAGE_WIDTH = "ThumbnailImageWidth";
    public static final String TAG_THUMBNAIL_ORIENTATION = "ThumbnailOrientation";
    public static final String TAG_TRANSFER_FUNCTION = "TransferFunction";
    public static final String TAG_USER_COMMENT = "UserComment";
    public static final String TAG_WHITE_BALANCE = "WhiteBalance";
    public static final String TAG_WHITE_POINT = "WhitePoint";
    public static final String TAG_XMP = "Xmp";
    public static final String TAG_X_RESOLUTION = "XResolution";
    public static final String TAG_Y_CB_CR_COEFFICIENTS = "YCbCrCoefficients";
    public static final String TAG_Y_CB_CR_POSITIONING = "YCbCrPositioning";
    public static final String TAG_Y_CB_CR_SUB_SAMPLING = "YCbCrSubSampling";
    public static final String TAG_Y_RESOLUTION = "YResolution";
    public static final e[] W;

    @Deprecated
    public static final int WHITEBALANCE_AUTO = 0;

    @Deprecated
    public static final int WHITEBALANCE_MANUAL = 1;
    public static final short WHITE_BALANCE_AUTO = 0;
    public static final short WHITE_BALANCE_MANUAL = 1;
    public static final e[] X;
    public static final e[] Y;
    public static final short Y_CB_CR_POSITIONING_CENTERED = 1;
    public static final short Y_CB_CR_POSITIONING_CO_SITED = 2;
    public static final e[] Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public static final e[] f34066a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public static final e f34067b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public static final e[] f34068c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public static final e[] f34069d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public static final e[] f34070e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public static final e[] f34071f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public static final e[][] f34072g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public static final e[] f34073h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public static final HashMap[] f34074i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public static final HashMap[] f34075j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public static final HashSet f34076k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public static final HashMap f34077l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public static final Charset f34078m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public static final byte[] f34079n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public static final byte[] f34080o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public static final Pattern f34081p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public static final Pattern f34082q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public static final Pattern f34083r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public static final Pattern f34084s0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f34090a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public FileDescriptor f34091b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public AssetManager.AssetInputStream f34092c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f34093d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f34094e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final HashMap[] f34095f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Set f34096g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ByteOrder f34097h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f34098i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f34099j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f34100k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f34101l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f34102m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public byte[] f34103n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f34104o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f34105p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f34106q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f34107r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f34108s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f34109t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f34110u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final boolean f34085v = Log.isLoggable("ExifInterface", 3);

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final List f34086w = Arrays.asList(1, 6, 3, 8);

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final List f34087x = Arrays.asList(2, 7, 4, 5);
    public static final int[] BITS_PER_SAMPLE_RGB = {8, 8, 8};
    public static final int[] BITS_PER_SAMPLE_GREYSCALE_1 = {4};
    public static final int[] BITS_PER_SAMPLE_GREYSCALE_2 = {8};

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final byte[] f34088y = {-1, c.a.FIXEXT16, -1};

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final byte[] f34089z = {102, 116, 121, 112};
    public static final byte[] A = {109, 105, 102, 49};

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public static final byte[] f34062B = {104, 101, 105, 99};
    public static final byte[] C = {79, 76, 89, 77, 80, 0};

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public static final byte[] f34063D = {79, 76, 89, 77, 80, 85, 83, 0, 73, 73};

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public static final byte[] f34064E = {-119, 80, 78, 71, Ascii.CR, 10, Ascii.SUB, 10};
    public static final byte[] F = {101, 88, 73, 102};
    public static final byte[] G = {73, 72, 68, 82};

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public static final byte[] f34065H = {73, 69, 78, 68};
    public static final byte[] I = {82, 73, 70, 70};
    public static final byte[] J = {87, 69, 66, 80};
    public static final byte[] K = {69, 88, 73, 70};
    public static final byte[] L = {-99, 1, 42};
    public static final byte[] M = "VP8X".getBytes(Charset.defaultCharset());
    public static final byte[] N = "VP8L".getBytes(Charset.defaultCharset());
    public static final byte[] O = "VP8 ".getBytes(Charset.defaultCharset());
    public static final byte[] P = "ANIM".getBytes(Charset.defaultCharset());
    public static final byte[] Q = "ANMF".getBytes(Charset.defaultCharset());
    public static final String[] T = {"", "BYTE", "STRING", "USHORT", "ULONG", "URATIONAL", "SBYTE", "UNDEFINED", "SSHORT", "SLONG", "SRATIONAL", "SINGLE", "DOUBLE", "IFD"};
    public static final int[] U = {0, 1, 1, 2, 4, 8, 1, 1, 2, 4, 8, 4, 8, 1};
    public static final byte[] V = {65, 83, 67, 73, 73, 0, 0, 0};

    public static class b extends InputStream implements DataInput {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final ByteOrder f34114e = ByteOrder.LITTLE_ENDIAN;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final ByteOrder f34115f = ByteOrder.BIG_ENDIAN;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final DataInputStream f34116a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public ByteOrder f34117b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f34118c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public byte[] f34119d;

        public b(byte[] bArr) {
            this(new ByteArrayInputStream(bArr), ByteOrder.BIG_ENDIAN);
        }

        @Override // java.io.InputStream
        public int available() throws IOException {
            return this.f34116a.available();
        }

        @Override // java.io.InputStream
        public void mark(int i10) {
            throw new UnsupportedOperationException("Mark is currently unsupported");
        }

        public int position() {
            return this.f34118c;
        }

        @Override // java.io.InputStream
        public int read() throws IOException {
            this.f34118c++;
            return this.f34116a.read();
        }

        @Override // java.io.DataInput
        public boolean readBoolean() throws IOException {
            this.f34118c++;
            return this.f34116a.readBoolean();
        }

        @Override // java.io.DataInput
        public byte readByte() throws IOException {
            this.f34118c++;
            int i10 = this.f34116a.read();
            if (i10 >= 0) {
                return (byte) i10;
            }
            throw new EOFException();
        }

        @Override // java.io.DataInput
        public char readChar() throws IOException {
            this.f34118c += 2;
            return this.f34116a.readChar();
        }

        @Override // java.io.DataInput
        public double readDouble() throws IOException {
            return Double.longBitsToDouble(readLong());
        }

        @Override // java.io.DataInput
        public float readFloat() throws IOException {
            return Float.intBitsToFloat(readInt());
        }

        @Override // java.io.DataInput
        public void readFully(byte[] bArr, int i10, int i11) throws IOException {
            this.f34118c += i11;
            this.f34116a.readFully(bArr, i10, i11);
        }

        @Override // java.io.DataInput
        public int readInt() throws IOException {
            this.f34118c += 4;
            int i10 = this.f34116a.read();
            int i11 = this.f34116a.read();
            int i12 = this.f34116a.read();
            int i13 = this.f34116a.read();
            if ((i10 | i11 | i12 | i13) < 0) {
                throw new EOFException();
            }
            ByteOrder byteOrder = this.f34117b;
            if (byteOrder == f34114e) {
                return (i13 << 24) + (i12 << 16) + (i11 << 8) + i10;
            }
            if (byteOrder == f34115f) {
                return (i10 << 24) + (i11 << 16) + (i12 << 8) + i13;
            }
            throw new IOException("Invalid byte order: " + this.f34117b);
        }

        @Override // java.io.DataInput
        public String readLine() throws IOException {
            return null;
        }

        @Override // java.io.DataInput
        public long readLong() throws IOException {
            this.f34118c += 8;
            int i10 = this.f34116a.read();
            int i11 = this.f34116a.read();
            int i12 = this.f34116a.read();
            int i13 = this.f34116a.read();
            int i14 = this.f34116a.read();
            int i15 = this.f34116a.read();
            int i16 = this.f34116a.read();
            int i17 = this.f34116a.read();
            if ((i10 | i11 | i12 | i13 | i14 | i15 | i16 | i17) < 0) {
                throw new EOFException();
            }
            ByteOrder byteOrder = this.f34117b;
            if (byteOrder == f34114e) {
                return (((long) i17) << 56) + (((long) i16) << 48) + (((long) i15) << 40) + (((long) i14) << 32) + (((long) i13) << 24) + (((long) i12) << 16) + (((long) i11) << 8) + ((long) i10);
            }
            if (byteOrder == f34115f) {
                return (((long) i10) << 56) + (((long) i11) << 48) + (((long) i12) << 40) + (((long) i13) << 32) + (((long) i14) << 24) + (((long) i15) << 16) + (((long) i16) << 8) + ((long) i17);
            }
            throw new IOException("Invalid byte order: " + this.f34117b);
        }

        @Override // java.io.DataInput
        public short readShort() throws IOException {
            this.f34118c += 2;
            int i10 = this.f34116a.read();
            int i11 = this.f34116a.read();
            if ((i10 | i11) < 0) {
                throw new EOFException();
            }
            ByteOrder byteOrder = this.f34117b;
            if (byteOrder == f34114e) {
                return (short) ((i11 << 8) + i10);
            }
            if (byteOrder == f34115f) {
                return (short) ((i10 << 8) + i11);
            }
            throw new IOException("Invalid byte order: " + this.f34117b);
        }

        @Override // java.io.DataInput
        public String readUTF() throws IOException {
            this.f34118c += 2;
            return this.f34116a.readUTF();
        }

        @Override // java.io.DataInput
        public int readUnsignedByte() throws IOException {
            this.f34118c++;
            return this.f34116a.readUnsignedByte();
        }

        public long readUnsignedInt() throws IOException {
            return ((long) readInt()) & 4294967295L;
        }

        @Override // java.io.DataInput
        public int readUnsignedShort() throws IOException {
            this.f34118c += 2;
            int i10 = this.f34116a.read();
            int i11 = this.f34116a.read();
            if ((i10 | i11) < 0) {
                throw new EOFException();
            }
            ByteOrder byteOrder = this.f34117b;
            if (byteOrder == f34114e) {
                return (i11 << 8) + i10;
            }
            if (byteOrder == f34115f) {
                return (i10 << 8) + i11;
            }
            throw new IOException("Invalid byte order: " + this.f34117b);
        }

        @Override // java.io.InputStream
        public void reset() {
            throw new UnsupportedOperationException("Reset is currently unsupported");
        }

        public void setByteOrder(ByteOrder byteOrder) {
            this.f34117b = byteOrder;
        }

        @Override // java.io.DataInput
        public int skipBytes(int i10) throws IOException {
            throw new UnsupportedOperationException("skipBytes is currently unsupported");
        }

        public void skipFully(int i10) throws IOException {
            int i11 = 0;
            while (i11 < i10) {
                int i12 = i10 - i11;
                int iSkip = (int) this.f34116a.skip(i12);
                if (iSkip <= 0) {
                    if (this.f34119d == null) {
                        this.f34119d = new byte[8192];
                    }
                    iSkip = this.f34116a.read(this.f34119d, 0, Math.min(8192, i12));
                    if (iSkip == -1) {
                        throw new EOFException("Reached EOF while skipping " + i10 + " bytes.");
                    }
                }
                i11 += iSkip;
            }
            this.f34118c += i11;
        }

        public b(InputStream inputStream) {
            this(inputStream, ByteOrder.BIG_ENDIAN);
        }

        public b(InputStream inputStream, ByteOrder byteOrder) {
            this.f34117b = ByteOrder.BIG_ENDIAN;
            DataInputStream dataInputStream = new DataInputStream(inputStream);
            this.f34116a = dataInputStream;
            dataInputStream.mark(0);
            this.f34118c = 0;
            this.f34117b = byteOrder;
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i10, int i11) throws IOException {
            int i12 = this.f34116a.read(bArr, i10, i11);
            this.f34118c += i12;
            return i12;
        }

        @Override // java.io.DataInput
        public void readFully(byte[] bArr) throws IOException {
            this.f34118c += bArr.length;
            this.f34116a.readFully(bArr);
        }
    }

    public static class c extends FilterOutputStream {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final OutputStream f34120a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public ByteOrder f34121b;

        public c(OutputStream outputStream, ByteOrder byteOrder) {
            super(outputStream);
            this.f34120a = outputStream;
            this.f34121b = byteOrder;
        }

        public void setByteOrder(ByteOrder byteOrder) {
            this.f34121b = byteOrder;
        }

        @Override // java.io.FilterOutputStream, java.io.OutputStream
        public void write(byte[] bArr) throws IOException {
            this.f34120a.write(bArr);
        }

        public void writeByte(int i10) throws IOException {
            this.f34120a.write(i10);
        }

        public void writeInt(int i10) throws IOException {
            ByteOrder byteOrder = this.f34121b;
            if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
                this.f34120a.write(i10 & 255);
                this.f34120a.write((i10 >>> 8) & 255);
                this.f34120a.write((i10 >>> 16) & 255);
                this.f34120a.write((i10 >>> 24) & 255);
                return;
            }
            if (byteOrder == ByteOrder.BIG_ENDIAN) {
                this.f34120a.write((i10 >>> 24) & 255);
                this.f34120a.write((i10 >>> 16) & 255);
                this.f34120a.write((i10 >>> 8) & 255);
                this.f34120a.write(i10 & 255);
            }
        }

        public void writeShort(short s10) throws IOException {
            ByteOrder byteOrder = this.f34121b;
            if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
                this.f34120a.write(s10 & 255);
                this.f34120a.write((s10 >>> 8) & 255);
            } else if (byteOrder == ByteOrder.BIG_ENDIAN) {
                this.f34120a.write((s10 >>> 8) & 255);
                this.f34120a.write(s10 & 255);
            }
        }

        public void writeUnsignedInt(long j10) throws IOException {
            writeInt((int) j10);
        }

        public void writeUnsignedShort(int i10) throws IOException {
            writeShort((short) i10);
        }

        @Override // java.io.FilterOutputStream, java.io.OutputStream
        public void write(byte[] bArr, int i10, int i11) throws IOException {
            this.f34120a.write(bArr, i10, i11);
        }
    }

    public static class d {
        public static final long BYTES_OFFSET_UNKNOWN = -1;
        public final byte[] bytes;
        public final long bytesOffset;
        public final int format;
        public final int numberOfComponents;

        public d(int i10, int i11, byte[] bArr) {
            this(i10, i11, -1L, bArr);
        }

        public static d createByte(String str) {
            if (str.length() == 1 && str.charAt(0) >= '0' && str.charAt(0) <= '1') {
                return new d(1, 1, new byte[]{(byte) (str.charAt(0) - '0')});
            }
            byte[] bytes = str.getBytes(a.f34078m0);
            return new d(1, bytes.length, bytes);
        }

        public static d createDouble(double[] dArr, ByteOrder byteOrder) {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[a.U[12] * dArr.length]);
            byteBufferWrap.order(byteOrder);
            for (double d10 : dArr) {
                byteBufferWrap.putDouble(d10);
            }
            return new d(12, dArr.length, byteBufferWrap.array());
        }

        public static d createSLong(int[] iArr, ByteOrder byteOrder) {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[a.U[9] * iArr.length]);
            byteBufferWrap.order(byteOrder);
            for (int i10 : iArr) {
                byteBufferWrap.putInt(i10);
            }
            return new d(9, iArr.length, byteBufferWrap.array());
        }

        public static d createSRational(f[] fVarArr, ByteOrder byteOrder) {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[a.U[10] * fVarArr.length]);
            byteBufferWrap.order(byteOrder);
            for (f fVar : fVarArr) {
                byteBufferWrap.putInt((int) fVar.numerator);
                byteBufferWrap.putInt((int) fVar.denominator);
            }
            return new d(10, fVarArr.length, byteBufferWrap.array());
        }

        public static d createString(String str) {
            byte[] bytes = (str + (char) 0).getBytes(a.f34078m0);
            return new d(2, bytes.length, bytes);
        }

        public static d createULong(long[] jArr, ByteOrder byteOrder) {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[a.U[4] * jArr.length]);
            byteBufferWrap.order(byteOrder);
            for (long j10 : jArr) {
                byteBufferWrap.putInt((int) j10);
            }
            return new d(4, jArr.length, byteBufferWrap.array());
        }

        public static d createURational(f[] fVarArr, ByteOrder byteOrder) {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[a.U[5] * fVarArr.length]);
            byteBufferWrap.order(byteOrder);
            for (f fVar : fVarArr) {
                byteBufferWrap.putInt((int) fVar.numerator);
                byteBufferWrap.putInt((int) fVar.denominator);
            }
            return new d(5, fVarArr.length, byteBufferWrap.array());
        }

        public static d createUShort(int[] iArr, ByteOrder byteOrder) {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[a.U[3] * iArr.length]);
            byteBufferWrap.order(byteOrder);
            for (int i10 : iArr) {
                byteBufferWrap.putShort((short) i10);
            }
            return new d(3, iArr.length, byteBufferWrap.array());
        }

        /* JADX WARN: Not initialized variable reg: 3, insn: 0x0030: MOVE (r2 I:??[OBJECT, ARRAY]) = (r3 I:??[OBJECT, ARRAY]) (LINE:49), block:B:18:0x0030 */
        /* JADX WARN: Removed duplicated region for block: B:114:0x014c A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public java.lang.Object a(java.nio.ByteOrder r11) throws java.lang.Throwable {
            /*
                Method dump skipped, instruction units count: 370
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: o5.a.d.a(java.nio.ByteOrder):java.lang.Object");
        }

        public double getDoubleValue(ByteOrder byteOrder) throws Throwable {
            Object objA = a(byteOrder);
            if (objA == null) {
                throw new NumberFormatException("NULL can't be converted to a double value");
            }
            if (objA instanceof String) {
                return Double.parseDouble((String) objA);
            }
            if (objA instanceof long[]) {
                if (((long[]) objA).length == 1) {
                    return r5[0];
                }
                throw new NumberFormatException("There are more than one component");
            }
            if (objA instanceof int[]) {
                if (((int[]) objA).length == 1) {
                    return r5[0];
                }
                throw new NumberFormatException("There are more than one component");
            }
            if (objA instanceof double[]) {
                double[] dArr = (double[]) objA;
                if (dArr.length == 1) {
                    return dArr[0];
                }
                throw new NumberFormatException("There are more than one component");
            }
            if (!(objA instanceof f[])) {
                throw new NumberFormatException("Couldn't find a double value");
            }
            f[] fVarArr = (f[]) objA;
            if (fVarArr.length == 1) {
                return fVarArr[0].calculate();
            }
            throw new NumberFormatException("There are more than one component");
        }

        public int getIntValue(ByteOrder byteOrder) throws Throwable {
            Object objA = a(byteOrder);
            if (objA == null) {
                throw new NumberFormatException("NULL can't be converted to a integer value");
            }
            if (objA instanceof String) {
                return Integer.parseInt((String) objA);
            }
            if (objA instanceof long[]) {
                long[] jArr = (long[]) objA;
                if (jArr.length == 1) {
                    return (int) jArr[0];
                }
                throw new NumberFormatException("There are more than one component");
            }
            if (!(objA instanceof int[])) {
                throw new NumberFormatException("Couldn't find a integer value");
            }
            int[] iArr = (int[]) objA;
            if (iArr.length == 1) {
                return iArr[0];
            }
            throw new NumberFormatException("There are more than one component");
        }

        public String getStringValue(ByteOrder byteOrder) throws Throwable {
            Object objA = a(byteOrder);
            if (objA == null) {
                return null;
            }
            if (objA instanceof String) {
                return (String) objA;
            }
            StringBuilder sb2 = new StringBuilder();
            int i10 = 0;
            if (objA instanceof long[]) {
                long[] jArr = (long[]) objA;
                while (i10 < jArr.length) {
                    sb2.append(jArr[i10]);
                    i10++;
                    if (i10 != jArr.length) {
                        sb2.append(",");
                    }
                }
                return sb2.toString();
            }
            if (objA instanceof int[]) {
                int[] iArr = (int[]) objA;
                while (i10 < iArr.length) {
                    sb2.append(iArr[i10]);
                    i10++;
                    if (i10 != iArr.length) {
                        sb2.append(",");
                    }
                }
                return sb2.toString();
            }
            if (objA instanceof double[]) {
                double[] dArr = (double[]) objA;
                while (i10 < dArr.length) {
                    sb2.append(dArr[i10]);
                    i10++;
                    if (i10 != dArr.length) {
                        sb2.append(",");
                    }
                }
                return sb2.toString();
            }
            if (!(objA instanceof f[])) {
                return null;
            }
            f[] fVarArr = (f[]) objA;
            while (i10 < fVarArr.length) {
                sb2.append(fVarArr[i10].numerator);
                sb2.append('/');
                sb2.append(fVarArr[i10].denominator);
                i10++;
                if (i10 != fVarArr.length) {
                    sb2.append(",");
                }
            }
            return sb2.toString();
        }

        public int size() {
            return a.U[this.format] * this.numberOfComponents;
        }

        public String toString() {
            return "(" + a.T[this.format] + ", data length:" + this.bytes.length + ")";
        }

        public d(int i10, int i11, long j10, byte[] bArr) {
            this.format = i10;
            this.numberOfComponents = i11;
            this.bytesOffset = j10;
            this.bytes = bArr;
        }

        public static d createDouble(double d10, ByteOrder byteOrder) {
            return createDouble(new double[]{d10}, byteOrder);
        }

        public static d createSLong(int i10, ByteOrder byteOrder) {
            return createSLong(new int[]{i10}, byteOrder);
        }

        public static d createULong(long j10, ByteOrder byteOrder) {
            return createULong(new long[]{j10}, byteOrder);
        }

        public static d createUShort(int i10, ByteOrder byteOrder) {
            return createUShort(new int[]{i10}, byteOrder);
        }

        public static d createSRational(f fVar, ByteOrder byteOrder) {
            return createSRational(new f[]{fVar}, byteOrder);
        }

        public static d createURational(f fVar, ByteOrder byteOrder) {
            return createURational(new f[]{fVar}, byteOrder);
        }
    }

    public static class f {
        public final long denominator;
        public final long numerator;

        public f(double d10) {
            this((long) (d10 * 10000.0d), 10000L);
        }

        public double calculate() {
            return this.numerator / this.denominator;
        }

        public String toString() {
            return this.numerator + "/" + this.denominator;
        }

        public f(long j10, long j11) {
            if (j11 == 0) {
                this.numerator = 0L;
                this.denominator = 1L;
            } else {
                this.numerator = j10;
                this.denominator = j11;
            }
        }
    }

    static {
        e[] eVarArr = {new e(TAG_NEW_SUBFILE_TYPE, 254, 4), new e(TAG_SUBFILE_TYPE, 255, 4), new e(TAG_IMAGE_WIDTH, 256, 3, 4), new e(TAG_IMAGE_LENGTH, i.OPTIMIZATION_STANDARD, 3, 4), new e(TAG_BITS_PER_SAMPLE, 258, 3), new e(TAG_COMPRESSION, 259, 3), new e(TAG_PHOTOMETRIC_INTERPRETATION, 262, 3), new e(TAG_IMAGE_DESCRIPTION, 270, 2), new e(TAG_MAKE, 271, 2), new e(TAG_MODEL, 272, 2), new e(TAG_STRIP_OFFSETS, 273, 3, 4), new e(TAG_ORIENTATION, 274, 3), new e(TAG_SAMPLES_PER_PIXEL, 277, 3), new e(TAG_ROWS_PER_STRIP, 278, 3, 4), new e(TAG_STRIP_BYTE_COUNTS, 279, 3, 4), new e(TAG_X_RESOLUTION, 282, 5), new e(TAG_Y_RESOLUTION, 283, 5), new e(TAG_PLANAR_CONFIGURATION, 284, 3), new e(TAG_RESOLUTION_UNIT, 296, 3), new e(TAG_TRANSFER_FUNCTION, 301, 3), new e(TAG_SOFTWARE, 305, 2), new e(TAG_DATETIME, 306, 2), new e(TAG_ARTIST, 315, 2), new e(TAG_WHITE_POINT, x.a.TYPE_PIVOT_TARGET, 5), new e(TAG_PRIMARY_CHROMATICITIES, 319, 5), new e("SubIFDPointer", 330, 4), new e(TAG_JPEG_INTERCHANGE_FORMAT, 513, 4), new e(TAG_JPEG_INTERCHANGE_FORMAT_LENGTH, 514, 4), new e(TAG_Y_CB_CR_COEFFICIENTS, 529, 5), new e(TAG_Y_CB_CR_SUB_SAMPLING, 530, 3), new e(TAG_Y_CB_CR_POSITIONING, 531, 3), new e(TAG_REFERENCE_BLACK_WHITE, 532, 5), new e(TAG_COPYRIGHT, 33432, 2), new e("ExifIFDPointer", 34665, 4), new e("GPSInfoIFDPointer", 34853, 4), new e(TAG_RW2_SENSOR_TOP_BORDER, 4, 4), new e(TAG_RW2_SENSOR_LEFT_BORDER, 5, 4), new e(TAG_RW2_SENSOR_BOTTOM_BORDER, 6, 4), new e(TAG_RW2_SENSOR_RIGHT_BORDER, 7, 4), new e(TAG_RW2_ISO, 23, 3), new e(TAG_RW2_JPG_FROM_RAW, 46, 7), new e(TAG_XMP, 700, 1)};
        W = eVarArr;
        e[] eVarArr2 = {new e(TAG_EXPOSURE_TIME, 33434, 5), new e(TAG_F_NUMBER, 33437, 5), new e(TAG_EXPOSURE_PROGRAM, 34850, 3), new e(TAG_SPECTRAL_SENSITIVITY, 34852, 2), new e(TAG_PHOTOGRAPHIC_SENSITIVITY, 34855, 3), new e(TAG_OECF, 34856, 7), new e(TAG_SENSITIVITY_TYPE, 34864, 3), new e(TAG_STANDARD_OUTPUT_SENSITIVITY, 34865, 4), new e(TAG_RECOMMENDED_EXPOSURE_INDEX, 34866, 4), new e(TAG_ISO_SPEED, 34867, 4), new e(TAG_ISO_SPEED_LATITUDE_YYY, 34868, 4), new e(TAG_ISO_SPEED_LATITUDE_ZZZ, 34869, 4), new e(TAG_EXIF_VERSION, 36864, 2), new e(TAG_DATETIME_ORIGINAL, 36867, 2), new e(TAG_DATETIME_DIGITIZED, 36868, 2), new e(TAG_OFFSET_TIME, 36880, 2), new e(TAG_OFFSET_TIME_ORIGINAL, 36881, 2), new e(TAG_OFFSET_TIME_DIGITIZED, 36882, 2), new e(TAG_COMPONENTS_CONFIGURATION, 37121, 7), new e(TAG_COMPRESSED_BITS_PER_PIXEL, 37122, 5), new e(TAG_SHUTTER_SPEED_VALUE, 37377, 10), new e(TAG_APERTURE_VALUE, 37378, 5), new e(TAG_BRIGHTNESS_VALUE, 37379, 10), new e(TAG_EXPOSURE_BIAS_VALUE, 37380, 10), new e(TAG_MAX_APERTURE_VALUE, 37381, 5), new e(TAG_SUBJECT_DISTANCE, 37382, 5), new e(TAG_METERING_MODE, 37383, 3), new e(TAG_LIGHT_SOURCE, 37384, 3), new e(TAG_FLASH, 37385, 3), new e(TAG_FOCAL_LENGTH, 37386, 5), new e(TAG_SUBJECT_AREA, 37396, 3), new e(TAG_MAKER_NOTE, 37500, 7), new e(TAG_USER_COMMENT, 37510, 7), new e(TAG_SUBSEC_TIME, 37520, 2), new e(TAG_SUBSEC_TIME_ORIGINAL, 37521, 2), new e(TAG_SUBSEC_TIME_DIGITIZED, 37522, 2), new e(TAG_FLASHPIX_VERSION, UnixStat.LINK_FLAG, 7), new e(TAG_COLOR_SPACE, 40961, 3), new e(TAG_PIXEL_X_DIMENSION, 40962, 3, 4), new e(TAG_PIXEL_Y_DIMENSION, 40963, 3, 4), new e(TAG_RELATED_SOUND_FILE, 40964, 2), new e("InteroperabilityIFDPointer", 40965, 4), new e(TAG_FLASH_ENERGY, 41483, 5), new e(TAG_SPATIAL_FREQUENCY_RESPONSE, 41484, 7), new e(TAG_FOCAL_PLANE_X_RESOLUTION, 41486, 5), new e(TAG_FOCAL_PLANE_Y_RESOLUTION, 41487, 5), new e(TAG_FOCAL_PLANE_RESOLUTION_UNIT, 41488, 3), new e(TAG_SUBJECT_LOCATION, 41492, 3), new e(TAG_EXPOSURE_INDEX, 41493, 5), new e(TAG_SENSING_METHOD, 41495, 3), new e(TAG_FILE_SOURCE, 41728, 7), new e(TAG_SCENE_TYPE, 41729, 7), new e(TAG_CFA_PATTERN, 41730, 7), new e(TAG_CUSTOM_RENDERED, 41985, 3), new e(TAG_EXPOSURE_MODE, 41986, 3), new e(TAG_WHITE_BALANCE, 41987, 3), new e(TAG_DIGITAL_ZOOM_RATIO, 41988, 5), new e(TAG_FOCAL_LENGTH_IN_35MM_FILM, 41989, 3), new e(TAG_SCENE_CAPTURE_TYPE, 41990, 3), new e(TAG_GAIN_CONTROL, 41991, 3), new e(TAG_CONTRAST, 41992, 3), new e(TAG_SATURATION, 41993, 3), new e(TAG_SHARPNESS, 41994, 3), new e(TAG_DEVICE_SETTING_DESCRIPTION, 41995, 7), new e(TAG_SUBJECT_DISTANCE_RANGE, 41996, 3), new e(TAG_IMAGE_UNIQUE_ID, 42016, 2), new e("CameraOwnerName", 42032, 2), new e(TAG_BODY_SERIAL_NUMBER, 42033, 2), new e(TAG_LENS_SPECIFICATION, 42034, 5), new e(TAG_LENS_MAKE, 42035, 2), new e(TAG_LENS_MODEL, 42036, 2), new e(TAG_GAMMA, 42240, 5), new e(TAG_DNG_VERSION, 50706, 1), new e(TAG_DEFAULT_CROP_SIZE, 50720, 3, 4)};
        X = eVarArr2;
        e[] eVarArr3 = {new e(TAG_GPS_VERSION_ID, 0, 1), new e(TAG_GPS_LATITUDE_REF, 1, 2), new e(TAG_GPS_LATITUDE, 2, 5, 10), new e(TAG_GPS_LONGITUDE_REF, 3, 2), new e(TAG_GPS_LONGITUDE, 4, 5, 10), new e(TAG_GPS_ALTITUDE_REF, 5, 1), new e(TAG_GPS_ALTITUDE, 6, 5), new e(TAG_GPS_TIMESTAMP, 7, 5), new e(TAG_GPS_SATELLITES, 8, 2), new e(TAG_GPS_STATUS, 9, 2), new e(TAG_GPS_MEASURE_MODE, 10, 2), new e(TAG_GPS_DOP, 11, 5), new e(TAG_GPS_SPEED_REF, 12, 2), new e(TAG_GPS_SPEED, 13, 5), new e(TAG_GPS_TRACK_REF, 14, 2), new e(TAG_GPS_TRACK, 15, 5), new e(TAG_GPS_IMG_DIRECTION_REF, 16, 2), new e(TAG_GPS_IMG_DIRECTION, 17, 5), new e(TAG_GPS_MAP_DATUM, 18, 2), new e(TAG_GPS_DEST_LATITUDE_REF, 19, 2), new e(TAG_GPS_DEST_LATITUDE, 20, 5), new e(TAG_GPS_DEST_LONGITUDE_REF, 21, 2), new e(TAG_GPS_DEST_LONGITUDE, 22, 5), new e(TAG_GPS_DEST_BEARING_REF, 23, 2), new e(TAG_GPS_DEST_BEARING, 24, 5), new e(TAG_GPS_DEST_DISTANCE_REF, 25, 2), new e(TAG_GPS_DEST_DISTANCE, 26, 5), new e(TAG_GPS_PROCESSING_METHOD, 27, 7), new e(TAG_GPS_AREA_INFORMATION, 28, 7), new e(TAG_GPS_DATESTAMP, 29, 2), new e(TAG_GPS_DIFFERENTIAL, 30, 3), new e(TAG_GPS_H_POSITIONING_ERROR, 31, 5)};
        Y = eVarArr3;
        e[] eVarArr4 = {new e(TAG_INTEROPERABILITY_INDEX, 1, 2)};
        Z = eVarArr4;
        e[] eVarArr5 = {new e(TAG_NEW_SUBFILE_TYPE, 254, 4), new e(TAG_SUBFILE_TYPE, 255, 4), new e(TAG_THUMBNAIL_IMAGE_WIDTH, 256, 3, 4), new e(TAG_THUMBNAIL_IMAGE_LENGTH, i.OPTIMIZATION_STANDARD, 3, 4), new e(TAG_BITS_PER_SAMPLE, 258, 3), new e(TAG_COMPRESSION, 259, 3), new e(TAG_PHOTOMETRIC_INTERPRETATION, 262, 3), new e(TAG_IMAGE_DESCRIPTION, 270, 2), new e(TAG_MAKE, 271, 2), new e(TAG_MODEL, 272, 2), new e(TAG_STRIP_OFFSETS, 273, 3, 4), new e("ThumbnailOrientation", 274, 3), new e(TAG_SAMPLES_PER_PIXEL, 277, 3), new e(TAG_ROWS_PER_STRIP, 278, 3, 4), new e(TAG_STRIP_BYTE_COUNTS, 279, 3, 4), new e(TAG_X_RESOLUTION, 282, 5), new e(TAG_Y_RESOLUTION, 283, 5), new e(TAG_PLANAR_CONFIGURATION, 284, 3), new e(TAG_RESOLUTION_UNIT, 296, 3), new e(TAG_TRANSFER_FUNCTION, 301, 3), new e(TAG_SOFTWARE, 305, 2), new e(TAG_DATETIME, 306, 2), new e(TAG_ARTIST, 315, 2), new e(TAG_WHITE_POINT, x.a.TYPE_PIVOT_TARGET, 5), new e(TAG_PRIMARY_CHROMATICITIES, 319, 5), new e("SubIFDPointer", 330, 4), new e(TAG_JPEG_INTERCHANGE_FORMAT, 513, 4), new e(TAG_JPEG_INTERCHANGE_FORMAT_LENGTH, 514, 4), new e(TAG_Y_CB_CR_COEFFICIENTS, 529, 5), new e(TAG_Y_CB_CR_SUB_SAMPLING, 530, 3), new e(TAG_Y_CB_CR_POSITIONING, 531, 3), new e(TAG_REFERENCE_BLACK_WHITE, 532, 5), new e(TAG_XMP, 700, 1), new e(TAG_COPYRIGHT, 33432, 2), new e("ExifIFDPointer", 34665, 4), new e("GPSInfoIFDPointer", 34853, 4), new e(TAG_DNG_VERSION, 50706, 1), new e(TAG_DEFAULT_CROP_SIZE, 50720, 3, 4)};
        f34066a0 = eVarArr5;
        f34067b0 = new e(TAG_STRIP_OFFSETS, 273, 3);
        e[] eVarArr6 = {new e(TAG_ORF_THUMBNAIL_IMAGE, 256, 7), new e("CameraSettingsIFDPointer", 8224, 4), new e("ImageProcessingIFDPointer", 8256, 4)};
        f34068c0 = eVarArr6;
        e[] eVarArr7 = {new e(TAG_ORF_PREVIEW_IMAGE_START, i.OPTIMIZATION_STANDARD, 4), new e(TAG_ORF_PREVIEW_IMAGE_LENGTH, 258, 4)};
        f34069d0 = eVarArr7;
        e[] eVarArr8 = {new e(TAG_ORF_ASPECT_FRAME, 4371, 3)};
        f34070e0 = eVarArr8;
        e[] eVarArr9 = {new e(TAG_COLOR_SPACE, 55, 3)};
        f34071f0 = eVarArr9;
        e[][] eVarArr10 = {eVarArr, eVarArr2, eVarArr3, eVarArr4, eVarArr5, eVarArr, eVarArr6, eVarArr7, eVarArr8, eVarArr9};
        f34072g0 = eVarArr10;
        f34073h0 = new e[]{new e("SubIFDPointer", 330, 4), new e("ExifIFDPointer", 34665, 4), new e("GPSInfoIFDPointer", 34853, 4), new e("InteroperabilityIFDPointer", 40965, 4), new e("CameraSettingsIFDPointer", 8224, 1), new e("ImageProcessingIFDPointer", 8256, 1)};
        f34074i0 = new HashMap[eVarArr10.length];
        f34075j0 = new HashMap[eVarArr10.length];
        f34076k0 = new HashSet(Arrays.asList(TAG_F_NUMBER, TAG_DIGITAL_ZOOM_RATIO, TAG_EXPOSURE_TIME, TAG_SUBJECT_DISTANCE, TAG_GPS_TIMESTAMP));
        f34077l0 = new HashMap();
        Charset charsetForName = Charset.forName("US-ASCII");
        f34078m0 = charsetForName;
        f34079n0 = "Exif\u0000\u0000".getBytes(charsetForName);
        f34080o0 = "http://ns.adobe.com/xap/1.0/\u0000".getBytes(charsetForName);
        Locale locale = Locale.US;
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy:MM:dd HH:mm:ss", locale);
        R = simpleDateFormat;
        simpleDateFormat.setTimeZone(DesugarTimeZone.getTimeZone("UTC"));
        SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", locale);
        S = simpleDateFormat2;
        simpleDateFormat2.setTimeZone(DesugarTimeZone.getTimeZone("UTC"));
        int i10 = 0;
        while (true) {
            e[][] eVarArr11 = f34072g0;
            if (i10 >= eVarArr11.length) {
                HashMap map = f34077l0;
                e[] eVarArr12 = f34073h0;
                map.put(Integer.valueOf(eVarArr12[0].number), 5);
                map.put(Integer.valueOf(eVarArr12[1].number), 1);
                map.put(Integer.valueOf(eVarArr12[2].number), 2);
                map.put(Integer.valueOf(eVarArr12[3].number), 3);
                map.put(Integer.valueOf(eVarArr12[4].number), 7);
                map.put(Integer.valueOf(eVarArr12[5].number), 8);
                f34081p0 = Pattern.compile(".*[1-9].*");
                f34082q0 = Pattern.compile("^(\\d{2}):(\\d{2}):(\\d{2})$");
                f34083r0 = Pattern.compile("^(\\d{4}):(\\d{2}):(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");
                f34084s0 = Pattern.compile("^(\\d{4})-(\\d{2})-(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");
                return;
            }
            f34074i0[i10] = new HashMap();
            f34075j0[i10] = new HashMap();
            for (e eVar : eVarArr11[i10]) {
                f34074i0[i10].put(Integer.valueOf(eVar.number), eVar);
                f34075j0[i10].put(eVar.name, eVar);
            }
            i10++;
        }
    }

    public a(@NonNull File file) throws Throwable {
        e[][] eVarArr = f34072g0;
        this.f34095f = new HashMap[eVarArr.length];
        this.f34096g = new HashSet(eVarArr.length);
        this.f34097h = ByteOrder.BIG_ENDIAN;
        if (file == null) {
            throw new NullPointerException("file cannot be null");
        }
        t(file.getAbsolutePath());
    }

    public static boolean B(FileDescriptor fileDescriptor) {
        try {
            b.a.c(fileDescriptor, 0L, OsConstants.SEEK_CUR);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    public static boolean D(int i10) {
        return i10 == 4 || i10 == 13 || i10 == 14 || i10 == 3 || i10 == 0;
    }

    public static Long H(String str, String str2, String str3) {
        if (str != null && f34081p0.matcher(str).matches()) {
            ParsePosition parsePosition = new ParsePosition(0);
            try {
                Date date = R.parse(str, parsePosition);
                if (date == null && (date = S.parse(str, parsePosition)) == null) {
                    return null;
                }
                long time = date.getTime();
                if (str3 != null) {
                    int i10 = 1;
                    String strSubstring = str3.substring(0, 1);
                    int i11 = Integer.parseInt(str3.substring(1, 3));
                    int i12 = Integer.parseInt(str3.substring(4, 6));
                    if ((Marker.ANY_NON_NULL_MARKER.equals(strSubstring) || "-".equals(strSubstring)) && ":".equals(str3.substring(3, 4)) && i11 <= 14) {
                        int i13 = ((i11 * 60) + i12) * 60000;
                        if (!"-".equals(strSubstring)) {
                            i10 = -1;
                        }
                        time += (long) (i13 * i10);
                    }
                }
                if (str2 != null) {
                    time += o5.b.g(str2);
                }
                return Long.valueOf(time);
            } catch (IllegalArgumentException unused) {
            }
        }
        return null;
    }

    public static boolean U(int i10) {
        return (i10 == 4 || i10 == 9 || i10 == 13 || i10 == 14) ? false : true;
    }

    public static double c(String str, String str2) {
        try {
            String[] strArrSplit = str.split(",", -1);
            String[] strArrSplit2 = strArrSplit[0].split("/", -1);
            double d10 = Double.parseDouble(strArrSplit2[0].trim()) / Double.parseDouble(strArrSplit2[1].trim());
            String[] strArrSplit3 = strArrSplit[1].split("/", -1);
            double d11 = Double.parseDouble(strArrSplit3[0].trim()) / Double.parseDouble(strArrSplit3[1].trim());
            String[] strArrSplit4 = strArrSplit[2].split("/", -1);
            double d12 = d10 + (d11 / 60.0d) + ((Double.parseDouble(strArrSplit4[0].trim()) / Double.parseDouble(strArrSplit4[1].trim())) / 3600.0d);
            if (!str2.equals(LATITUDE_SOUTH) && !str2.equals(LONGITUDE_WEST)) {
                if (!str2.equals("N") && !str2.equals(LONGITUDE_EAST)) {
                    throw new IllegalArgumentException();
                }
                return d12;
            }
            return -d12;
        } catch (ArrayIndexOutOfBoundsException | NumberFormatException unused) {
            throw new IllegalArgumentException();
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static boolean isSupportedMimeType(@NonNull String str) {
        if (str == null) {
            throw new NullPointerException("mimeType shouldn't be null");
        }
        String lowerCase = str.toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        byte b10 = -1;
        switch (lowerCase.hashCode()) {
            case -1875291391:
                if (lowerCase.equals("image/x-fuji-raf")) {
                    b10 = 0;
                }
                break;
            case -1635437028:
                if (lowerCase.equals("image/x-samsung-srw")) {
                    b10 = 1;
                }
                break;
            case -1594371159:
                if (lowerCase.equals("image/x-sony-arw")) {
                    b10 = 2;
                }
                break;
            case -1487464693:
                if (lowerCase.equals("image/heic")) {
                    b10 = 3;
                }
                break;
            case -1487464690:
                if (lowerCase.equals("image/heif")) {
                    b10 = 4;
                }
                break;
            case -1487394660:
                if (lowerCase.equals("image/jpeg")) {
                    b10 = 5;
                }
                break;
            case -1487018032:
                if (lowerCase.equals("image/webp")) {
                    b10 = 6;
                }
                break;
            case -1423313290:
                if (lowerCase.equals("image/x-adobe-dng")) {
                    b10 = 7;
                }
                break;
            case -985160897:
                if (lowerCase.equals("image/x-panasonic-rw2")) {
                    b10 = 8;
                }
                break;
            case -879258763:
                if (lowerCase.equals("image/png")) {
                    b10 = 9;
                }
                break;
            case -332763809:
                if (lowerCase.equals("image/x-pentax-pef")) {
                    b10 = 10;
                }
                break;
            case 1378106698:
                if (lowerCase.equals("image/x-olympus-orf")) {
                    b10 = Ascii.VT;
                }
                break;
            case 2099152104:
                if (lowerCase.equals("image/x-nikon-nef")) {
                    b10 = Ascii.FF;
                }
                break;
            case 2099152524:
                if (lowerCase.equals("image/x-nikon-nrw")) {
                    b10 = Ascii.CR;
                }
                break;
            case 2111234748:
                if (lowerCase.equals("image/x-canon-cr2")) {
                    b10 = Ascii.SO;
                }
                break;
        }
        switch (b10) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
                return true;
            default:
                return false;
        }
    }

    public static Pair q(String str) {
        if (str.contains(",")) {
            String[] strArrSplit = str.split(",", -1);
            Pair pairQ = q(strArrSplit[0]);
            if (((Integer) pairQ.first).intValue() == 2) {
                return pairQ;
            }
            for (int i10 = 1; i10 < strArrSplit.length; i10++) {
                Pair pairQ2 = q(strArrSplit[i10]);
                int iIntValue = (((Integer) pairQ2.first).equals(pairQ.first) || ((Integer) pairQ2.second).equals(pairQ.first)) ? ((Integer) pairQ.first).intValue() : -1;
                int iIntValue2 = (((Integer) pairQ.second).intValue() == -1 || !(((Integer) pairQ2.first).equals(pairQ.second) || ((Integer) pairQ2.second).equals(pairQ.second))) ? -1 : ((Integer) pairQ.second).intValue();
                if (iIntValue == -1 && iIntValue2 == -1) {
                    return new Pair(2, -1);
                }
                if (iIntValue == -1) {
                    pairQ = new Pair(Integer.valueOf(iIntValue2), -1);
                } else if (iIntValue2 == -1) {
                    pairQ = new Pair(Integer.valueOf(iIntValue), -1);
                }
            }
            return pairQ;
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

    public static boolean u(BufferedInputStream bufferedInputStream) throws IOException {
        byte[] bArr = f34079n0;
        bufferedInputStream.mark(bArr.length);
        byte[] bArr2 = new byte[bArr.length];
        bufferedInputStream.read(bArr2);
        bufferedInputStream.reset();
        int i10 = 0;
        while (true) {
            byte[] bArr3 = f34079n0;
            if (i10 >= bArr3.length) {
                return true;
            }
            if (bArr2[i10] != bArr3[i10]) {
                return false;
            }
            i10++;
        }
    }

    public static boolean w(byte[] bArr) {
        int i10 = 0;
        while (true) {
            byte[] bArr2 = f34088y;
            if (i10 >= bArr2.length) {
                return true;
            }
            if (bArr[i10] != bArr2[i10]) {
                return false;
            }
            i10++;
        }
    }

    public final boolean A(byte[] bArr) throws Throwable {
        b bVar = null;
        try {
            b bVar2 = new b(bArr);
            try {
                ByteOrder byteOrderK = K(bVar2);
                this.f34097h = byteOrderK;
                bVar2.setByteOrder(byteOrderK);
                boolean z10 = bVar2.readShort() == 85;
                bVar2.close();
                return z10;
            } catch (Exception unused) {
                bVar = bVar2;
                if (bVar != null) {
                    bVar.close();
                }
                return false;
            } catch (Throwable th2) {
                th = th2;
                bVar = bVar2;
                if (bVar != null) {
                    bVar.close();
                }
                throw th;
            }
        } catch (Exception unused2) {
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public final boolean C(HashMap map) throws Throwable {
        d dVar;
        d dVar2 = (d) map.get(TAG_BITS_PER_SAMPLE);
        if (dVar2 == null) {
            return false;
        }
        int[] iArr = (int[]) dVar2.a(this.f34097h);
        int[] iArr2 = BITS_PER_SAMPLE_RGB;
        if (Arrays.equals(iArr2, iArr)) {
            return true;
        }
        if (this.f34093d != 3 || (dVar = (d) map.get(TAG_PHOTOMETRIC_INTERPRETATION)) == null) {
            return false;
        }
        int intValue = dVar.getIntValue(this.f34097h);
        return (intValue == 1 && Arrays.equals(iArr, BITS_PER_SAMPLE_GREYSCALE_2)) || (intValue == 6 && Arrays.equals(iArr, iArr2));
    }

    public final boolean E(HashMap map) {
        d dVar = (d) map.get(TAG_IMAGE_LENGTH);
        d dVar2 = (d) map.get(TAG_IMAGE_WIDTH);
        if (dVar == null || dVar2 == null) {
            return false;
        }
        return dVar.getIntValue(this.f34097h) <= 512 && dVar2.getIntValue(this.f34097h) <= 512;
    }

    public final boolean F(byte[] bArr) {
        int i10 = 0;
        while (true) {
            byte[] bArr2 = I;
            if (i10 >= bArr2.length) {
                int i11 = 0;
                while (true) {
                    byte[] bArr3 = J;
                    if (i11 >= bArr3.length) {
                        return true;
                    }
                    if (bArr[I.length + i11 + 4] != bArr3[i11]) {
                        return false;
                    }
                    i11++;
                }
            } else {
                if (bArr[i10] != bArr2[i10]) {
                    return false;
                }
                i10++;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x009f A[Catch: all -> 0x0015, TRY_LEAVE, TryCatch #0 {all -> 0x0015, blocks: (B:4:0x0004, B:6:0x0009, B:13:0x001e, B:15:0x0022, B:16:0x0030, B:18:0x0038, B:20:0x0041, B:31:0x0061, B:21:0x0045, B:23:0x004b, B:26:0x0052, B:29:0x005a, B:30:0x005e, B:32:0x006b, B:34:0x0075, B:37:0x007d, B:40:0x0085, B:43:0x008d, B:48:0x009b, B:50:0x009f), top: B:61:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:64:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void G(java.io.InputStream r5) throws java.lang.Throwable {
        /*
            r4 = this;
            if (r5 == 0) goto Lba
            r0 = 0
            r1 = r0
        L4:
            o5.a$e[][] r2 = o5.a.f34072g0     // Catch: java.lang.Throwable -> L15 java.lang.UnsupportedOperationException -> L18 java.io.IOException -> L1b
            int r2 = r2.length     // Catch: java.lang.Throwable -> L15 java.lang.UnsupportedOperationException -> L18 java.io.IOException -> L1b
            if (r1 >= r2) goto L1e
            java.util.HashMap[] r2 = r4.f34095f     // Catch: java.lang.Throwable -> L15 java.lang.UnsupportedOperationException -> L18 java.io.IOException -> L1b
            java.util.HashMap r3 = new java.util.HashMap     // Catch: java.lang.Throwable -> L15 java.lang.UnsupportedOperationException -> L18 java.io.IOException -> L1b
            r3.<init>()     // Catch: java.lang.Throwable -> L15 java.lang.UnsupportedOperationException -> L18 java.io.IOException -> L1b
            r2[r1] = r3     // Catch: java.lang.Throwable -> L15 java.lang.UnsupportedOperationException -> L18 java.io.IOException -> L1b
            int r1 = r1 + 1
            goto L4
        L15:
            r5 = move-exception
            goto Laf
        L18:
            r5 = move-exception
            goto L9b
        L1b:
            r5 = move-exception
            goto L9b
        L1e:
            boolean r1 = r4.f34094e     // Catch: java.lang.Throwable -> L15 java.lang.UnsupportedOperationException -> L18 java.io.IOException -> L1b
            if (r1 != 0) goto L30
            java.io.BufferedInputStream r1 = new java.io.BufferedInputStream     // Catch: java.lang.Throwable -> L15 java.lang.UnsupportedOperationException -> L18 java.io.IOException -> L1b
            r2 = 5000(0x1388, float:7.006E-42)
            r1.<init>(r5, r2)     // Catch: java.lang.Throwable -> L15 java.lang.UnsupportedOperationException -> L18 java.io.IOException -> L1b
            int r5 = r4.i(r1)     // Catch: java.lang.Throwable -> L15 java.lang.UnsupportedOperationException -> L18 java.io.IOException -> L1b
            r4.f34093d = r5     // Catch: java.lang.Throwable -> L15 java.lang.UnsupportedOperationException -> L18 java.io.IOException -> L1b
            r5 = r1
        L30:
            int r1 = r4.f34093d     // Catch: java.lang.Throwable -> L15 java.lang.UnsupportedOperationException -> L18 java.io.IOException -> L1b
            boolean r1 = U(r1)     // Catch: java.lang.Throwable -> L15 java.lang.UnsupportedOperationException -> L18 java.io.IOException -> L1b
            if (r1 == 0) goto L6b
            o5.a$g r0 = new o5.a$g     // Catch: java.lang.Throwable -> L15 java.lang.UnsupportedOperationException -> L18 java.io.IOException -> L1b
            r0.<init>(r5)     // Catch: java.lang.Throwable -> L15 java.lang.UnsupportedOperationException -> L18 java.io.IOException -> L1b
            boolean r5 = r4.f34094e     // Catch: java.lang.Throwable -> L15 java.lang.UnsupportedOperationException -> L18 java.io.IOException -> L1b
            if (r5 == 0) goto L45
            r4.o(r0)     // Catch: java.lang.Throwable -> L15 java.lang.UnsupportedOperationException -> L18 java.io.IOException -> L1b
            goto L61
        L45:
            int r5 = r4.f34093d     // Catch: java.lang.Throwable -> L15 java.lang.UnsupportedOperationException -> L18 java.io.IOException -> L1b
            r1 = 12
            if (r5 != r1) goto L4f
            r4.g(r0)     // Catch: java.lang.Throwable -> L15 java.lang.UnsupportedOperationException -> L18 java.io.IOException -> L1b
            goto L61
        L4f:
            r1 = 7
            if (r5 != r1) goto L56
            r4.j(r0)     // Catch: java.lang.Throwable -> L15 java.lang.UnsupportedOperationException -> L18 java.io.IOException -> L1b
            goto L61
        L56:
            r1 = 10
            if (r5 != r1) goto L5e
            r4.n(r0)     // Catch: java.lang.Throwable -> L15 java.lang.UnsupportedOperationException -> L18 java.io.IOException -> L1b
            goto L61
        L5e:
            r4.m(r0)     // Catch: java.lang.Throwable -> L15 java.lang.UnsupportedOperationException -> L18 java.io.IOException -> L1b
        L61:
            int r5 = r4.f34105p     // Catch: java.lang.Throwable -> L15 java.lang.UnsupportedOperationException -> L18 java.io.IOException -> L1b
            long r1 = (long) r5     // Catch: java.lang.Throwable -> L15 java.lang.UnsupportedOperationException -> L18 java.io.IOException -> L1b
            r0.seek(r1)     // Catch: java.lang.Throwable -> L15 java.lang.UnsupportedOperationException -> L18 java.io.IOException -> L1b
            r4.T(r0)     // Catch: java.lang.Throwable -> L15 java.lang.UnsupportedOperationException -> L18 java.io.IOException -> L1b
            goto L90
        L6b:
            o5.a$b r1 = new o5.a$b     // Catch: java.lang.Throwable -> L15 java.lang.UnsupportedOperationException -> L18 java.io.IOException -> L1b
            r1.<init>(r5)     // Catch: java.lang.Throwable -> L15 java.lang.UnsupportedOperationException -> L18 java.io.IOException -> L1b
            int r5 = r4.f34093d     // Catch: java.lang.Throwable -> L15 java.lang.UnsupportedOperationException -> L18 java.io.IOException -> L1b
            r2 = 4
            if (r5 != r2) goto L79
            r4.h(r1, r0, r0)     // Catch: java.lang.Throwable -> L15 java.lang.UnsupportedOperationException -> L18 java.io.IOException -> L1b
            goto L90
        L79:
            r0 = 13
            if (r5 != r0) goto L81
            r4.k(r1)     // Catch: java.lang.Throwable -> L15 java.lang.UnsupportedOperationException -> L18 java.io.IOException -> L1b
            goto L90
        L81:
            r0 = 9
            if (r5 != r0) goto L89
            r4.l(r1)     // Catch: java.lang.Throwable -> L15 java.lang.UnsupportedOperationException -> L18 java.io.IOException -> L1b
            goto L90
        L89:
            r0 = 14
            if (r5 != r0) goto L90
            r4.p(r1)     // Catch: java.lang.Throwable -> L15 java.lang.UnsupportedOperationException -> L18 java.io.IOException -> L1b
        L90:
            r4.a()
            boolean r5 = o5.a.f34085v
            if (r5 == 0) goto Lae
            r4.J()
            return
        L9b:
            boolean r0 = o5.a.f34085v     // Catch: java.lang.Throwable -> L15
            if (r0 == 0) goto La6
            java.lang.String r1 = "ExifInterface"
            java.lang.String r2 = "Invalid image: ExifInterface got an unsupported image format file(ExifInterface supports JPEG and some RAW image formats only) or a corrupted JPEG file to ExifInterface."
            android.util.Log.w(r1, r2, r5)     // Catch: java.lang.Throwable -> L15
        La6:
            r4.a()
            if (r0 == 0) goto Lae
            r4.J()
        Lae:
            return
        Laf:
            r4.a()
            boolean r0 = o5.a.f34085v
            if (r0 == 0) goto Lb9
            r4.J()
        Lb9:
            throw r5
        Lba:
            java.lang.NullPointerException r5 = new java.lang.NullPointerException
            java.lang.String r0 = "inputstream shouldn't be null"
            r5.<init>(r0)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: o5.a.G(java.io.InputStream):void");
    }

    public final void I(b bVar) throws IOException {
        ByteOrder byteOrderK = K(bVar);
        this.f34097h = byteOrderK;
        bVar.setByteOrder(byteOrderK);
        int unsignedShort = bVar.readUnsignedShort();
        int i10 = this.f34093d;
        if (i10 != 7 && i10 != 10 && unsignedShort != 42) {
            throw new IOException("Invalid start code: " + Integer.toHexString(unsignedShort));
        }
        int i11 = bVar.readInt();
        if (i11 < 8) {
            throw new IOException("Invalid first Ifd offset: " + i11);
        }
        int i12 = i11 - 8;
        if (i12 > 0) {
            bVar.skipFully(i12);
        }
    }

    public final void J() throws Throwable {
        for (int i10 = 0; i10 < this.f34095f.length; i10++) {
            this.f34095f[i10].size();
            for (Map.Entry entry : this.f34095f[i10].entrySet()) {
                d dVar = (d) entry.getValue();
                dVar.toString();
                dVar.getStringValue(this.f34097h);
            }
        }
    }

    public final ByteOrder K(b bVar) throws IOException {
        short s10 = bVar.readShort();
        if (s10 == 18761) {
            return ByteOrder.LITTLE_ENDIAN;
        }
        if (s10 == 19789) {
            return ByteOrder.BIG_ENDIAN;
        }
        throw new IOException("Invalid byte order: " + Integer.toHexString(s10));
    }

    public final void L(byte[] bArr, int i10) throws IOException {
        g gVar = new g(bArr);
        I(gVar);
        M(gVar, i10);
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0177  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void M(o5.a.g r29, int r30) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 627
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: o5.a.M(o5.a$g, int):void");
    }

    public final void N(String str) {
        for (int i10 = 0; i10 < f34072g0.length; i10++) {
            this.f34095f[i10].remove(str);
        }
    }

    public final void O(int i10, String str, String str2) {
        if (this.f34095f[i10].isEmpty() || this.f34095f[i10].get(str) == null) {
            return;
        }
        HashMap map = this.f34095f[i10];
        map.put(str2, map.get(str));
        this.f34095f[i10].remove(str);
    }

    public final void P(g gVar, int i10) throws Throwable {
        d dVar = (d) this.f34095f[i10].get(TAG_IMAGE_LENGTH);
        d dVar2 = (d) this.f34095f[i10].get(TAG_IMAGE_WIDTH);
        if (dVar == null || dVar2 == null) {
            d dVar3 = (d) this.f34095f[i10].get(TAG_JPEG_INTERCHANGE_FORMAT);
            d dVar4 = (d) this.f34095f[i10].get(TAG_JPEG_INTERCHANGE_FORMAT_LENGTH);
            if (dVar3 == null || dVar4 == null) {
                return;
            }
            int intValue = dVar3.getIntValue(this.f34097h);
            int intValue2 = dVar3.getIntValue(this.f34097h);
            gVar.seek(intValue);
            byte[] bArr = new byte[intValue2];
            gVar.read(bArr);
            h(new b(bArr), intValue, i10);
        }
    }

    public final void Q(InputStream inputStream, OutputStream outputStream) throws IOException {
        if (f34085v) {
            Objects.toString(inputStream);
            Objects.toString(outputStream);
        }
        b bVar = new b(inputStream);
        c cVar = new c(outputStream, ByteOrder.BIG_ENDIAN);
        if (bVar.readByte() != -1) {
            throw new IOException("Invalid marker");
        }
        cVar.writeByte(-1);
        if (bVar.readByte() != -40) {
            throw new IOException("Invalid marker");
        }
        cVar.writeByte(-40);
        d dVar = (getAttribute(TAG_XMP) == null || !this.f34110u) ? null : (d) this.f34095f[0].remove(TAG_XMP);
        cVar.writeByte(-1);
        cVar.writeByte(-31);
        Y(cVar);
        if (dVar != null) {
            this.f34095f[0].put(TAG_XMP, dVar);
        }
        byte[] bArr = new byte[4096];
        while (bVar.readByte() == -1) {
            byte b10 = bVar.readByte();
            if (b10 == -39 || b10 == -38) {
                cVar.writeByte(-1);
                cVar.writeByte(b10);
                o5.b.e(bVar, cVar);
                return;
            }
            if (b10 != -31) {
                cVar.writeByte(-1);
                cVar.writeByte(b10);
                int unsignedShort = bVar.readUnsignedShort();
                cVar.writeUnsignedShort(unsignedShort);
                int i10 = unsignedShort - 2;
                if (i10 < 0) {
                    throw new IOException("Invalid length");
                }
                while (i10 > 0) {
                    int i11 = bVar.read(bArr, 0, Math.min(i10, 4096));
                    if (i11 >= 0) {
                        cVar.write(bArr, 0, i11);
                        i10 -= i11;
                    }
                }
            } else {
                int unsignedShort2 = bVar.readUnsignedShort();
                int i12 = unsignedShort2 - 2;
                if (i12 < 0) {
                    throw new IOException("Invalid length");
                }
                byte[] bArr2 = new byte[6];
                if (i12 >= 6) {
                    if (bVar.read(bArr2) != 6) {
                        throw new IOException("Invalid exif");
                    }
                    if (Arrays.equals(bArr2, f34079n0)) {
                        bVar.skipFully(unsignedShort2 - 8);
                    }
                }
                cVar.writeByte(-1);
                cVar.writeByte(b10);
                cVar.writeUnsignedShort(unsignedShort2);
                if (i12 >= 6) {
                    i12 = unsignedShort2 - 8;
                    cVar.write(bArr2);
                }
                while (i12 > 0) {
                    int i13 = bVar.read(bArr, 0, Math.min(i12, 4096));
                    if (i13 >= 0) {
                        cVar.write(bArr, 0, i13);
                        i12 -= i13;
                    }
                }
            }
        }
        throw new IOException("Invalid marker");
    }

    public final void R(InputStream inputStream, OutputStream outputStream) throws Throwable {
        if (f34085v) {
            Objects.toString(inputStream);
            Objects.toString(outputStream);
        }
        b bVar = new b(inputStream);
        ByteOrder byteOrder = ByteOrder.BIG_ENDIAN;
        c cVar = new c(outputStream, byteOrder);
        o5.b.f(bVar, cVar, f34064E.length);
        if (this.f34105p == 0) {
            int i10 = bVar.readInt();
            cVar.writeInt(i10);
            o5.b.f(bVar, cVar, i10 + 8);
        } else {
            o5.b.f(bVar, cVar, (r2 - r7.length) - 8);
            bVar.skipFully(bVar.readInt() + 8);
        }
        ByteArrayOutputStream byteArrayOutputStream = null;
        try {
            ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
            try {
                c cVar2 = new c(byteArrayOutputStream2, byteOrder);
                Y(cVar2);
                byte[] byteArray = ((ByteArrayOutputStream) cVar2.f34120a).toByteArray();
                cVar.write(byteArray);
                CRC32 crc32 = new CRC32();
                crc32.update(byteArray, 4, byteArray.length - 4);
                cVar.writeInt((int) crc32.getValue());
                o5.b.c(byteArrayOutputStream2);
                o5.b.e(bVar, cVar);
            } catch (Throwable th2) {
                th = th2;
                byteArrayOutputStream = byteArrayOutputStream2;
                o5.b.c(byteArrayOutputStream);
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public final void S(InputStream inputStream, OutputStream outputStream) throws Throwable {
        ByteArrayOutputStream byteArrayOutputStream;
        char c10;
        int i10;
        int i11;
        int i12;
        int i13;
        if (f34085v) {
            Objects.toString(inputStream);
            Objects.toString(outputStream);
        }
        ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
        b bVar = new b(inputStream, byteOrder);
        c cVar = new c(outputStream, byteOrder);
        byte[] bArr = I;
        o5.b.f(bVar, cVar, bArr.length);
        byte[] bArr2 = J;
        bVar.skipFully(bArr2.length + 4);
        ByteArrayOutputStream byteArrayOutputStream2 = null;
        try {
            try {
                byteArrayOutputStream = new ByteArrayOutputStream();
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception e10) {
            e = e10;
        }
        try {
            c cVar2 = new c(byteArrayOutputStream, byteOrder);
            int i14 = this.f34105p;
            if (i14 != 0) {
                o5.b.f(bVar, cVar2, (i14 - ((bArr.length + 4) + bArr2.length)) - 8);
                bVar.skipFully(4);
                bVar.skipFully(bVar.readInt());
                Y(cVar2);
            } else {
                byte[] bArr3 = new byte[4];
                if (bVar.read(bArr3) != 4) {
                    throw new IOException("Encountered invalid length while parsing WebP chunk type");
                }
                byte[] bArr4 = M;
                if (Arrays.equals(bArr3, bArr4)) {
                    int i15 = bVar.readInt();
                    byte[] bArr5 = new byte[i15 % 2 == 1 ? i15 + 1 : i15];
                    bVar.read(bArr5);
                    byte b10 = (byte) (8 | bArr5[0]);
                    bArr5[0] = b10;
                    boolean z10 = ((b10 >> 1) & 1) == 1;
                    cVar2.write(bArr4);
                    cVar2.writeInt(i15);
                    cVar2.write(bArr5);
                    if (z10) {
                        d(bVar, cVar2, P, null);
                        while (true) {
                            byte[] bArr6 = new byte[4];
                            inputStream.read(bArr6);
                            if (!Arrays.equals(bArr6, Q)) {
                                break;
                            } else {
                                e(bVar, cVar2, bArr6);
                            }
                        }
                        Y(cVar2);
                    } else {
                        d(bVar, cVar2, O, N);
                        Y(cVar2);
                    }
                } else {
                    byte[] bArr7 = O;
                    if (Arrays.equals(bArr3, bArr7) || Arrays.equals(bArr3, N)) {
                        int i16 = bVar.readInt();
                        int i17 = i16 % 2 == 1 ? i16 + 1 : i16;
                        byte[] bArr8 = new byte[3];
                        if (Arrays.equals(bArr3, bArr7)) {
                            bVar.read(bArr8);
                            byte[] bArr9 = new byte[3];
                            c10 = '\b';
                            if (bVar.read(bArr9) != 3 || !Arrays.equals(L, bArr9)) {
                                throw new IOException("Encountered error while checking VP8 signature");
                            }
                            i10 = bVar.readInt();
                            i11 = (i10 << 18) >> 18;
                            i12 = (i10 << 2) >> 18;
                            i17 -= 10;
                            i13 = 0;
                        } else {
                            c10 = '\b';
                            if (!Arrays.equals(bArr3, N)) {
                                i10 = 0;
                                i11 = 0;
                                i12 = 0;
                                i13 = 0;
                            } else {
                                if (bVar.readByte() != 47) {
                                    throw new IOException("Encountered error while checking VP8L signature");
                                }
                                i10 = bVar.readInt();
                                i13 = i10 & 8;
                                i17 -= 5;
                                i12 = ((i10 << 4) >> 18) + 1;
                                i11 = ((i10 << 18) >> 18) + 1;
                            }
                        }
                        cVar2.write(bArr4);
                        cVar2.writeInt(10);
                        byte[] bArr10 = new byte[10];
                        byte b11 = (byte) (bArr10[0] | 8);
                        bArr10[0] = b11;
                        bArr10[0] = (byte) (b11 | (i13 << 4));
                        int i18 = i11 - 1;
                        int i19 = i12 - 1;
                        bArr10[4] = (byte) i18;
                        bArr10[5] = (byte) (i18 >> 8);
                        bArr10[6] = (byte) (i18 >> 16);
                        bArr10[7] = (byte) i19;
                        bArr10[c10] = (byte) (i19 >> 8);
                        bArr10[9] = (byte) (i19 >> 16);
                        cVar2.write(bArr10);
                        cVar2.write(bArr3);
                        cVar2.writeInt(i16);
                        if (Arrays.equals(bArr3, bArr7)) {
                            cVar2.write(bArr8);
                            cVar2.write(L);
                            cVar2.writeInt(i10);
                        } else if (Arrays.equals(bArr3, N)) {
                            cVar2.write(47);
                            cVar2.writeInt(i10);
                        }
                        o5.b.f(bVar, cVar2, i17);
                        Y(cVar2);
                    }
                }
            }
            o5.b.e(bVar, cVar2);
            int size = byteArrayOutputStream.size();
            byte[] bArr11 = J;
            cVar.writeInt(size + bArr11.length);
            cVar.write(bArr11);
            byteArrayOutputStream.writeTo(cVar);
            o5.b.c(byteArrayOutputStream);
        } catch (Exception e11) {
            e = e11;
            throw new IOException("Failed to save WebP file", e);
        } catch (Throwable th3) {
            th = th3;
            byteArrayOutputStream2 = byteArrayOutputStream;
            o5.b.c(byteArrayOutputStream2);
            throw th;
        }
    }

    public final void T(b bVar) throws Throwable {
        HashMap map = this.f34095f[4];
        d dVar = (d) map.get(TAG_COMPRESSION);
        if (dVar == null) {
            this.f34104o = 6;
            r(bVar, map);
            return;
        }
        int intValue = dVar.getIntValue(this.f34097h);
        this.f34104o = intValue;
        if (intValue != 1) {
            if (intValue == 6) {
                r(bVar, map);
                return;
            } else if (intValue != 7) {
                return;
            }
        }
        if (C(map)) {
            s(bVar, map);
        }
    }

    public final void V(int i10, int i11) throws Throwable {
        if (this.f34095f[i10].isEmpty() || this.f34095f[i11].isEmpty()) {
            return;
        }
        d dVar = (d) this.f34095f[i10].get(TAG_IMAGE_LENGTH);
        d dVar2 = (d) this.f34095f[i10].get(TAG_IMAGE_WIDTH);
        d dVar3 = (d) this.f34095f[i11].get(TAG_IMAGE_LENGTH);
        d dVar4 = (d) this.f34095f[i11].get(TAG_IMAGE_WIDTH);
        if (dVar == null || dVar2 == null || dVar3 == null || dVar4 == null) {
            return;
        }
        int intValue = dVar.getIntValue(this.f34097h);
        int intValue2 = dVar2.getIntValue(this.f34097h);
        int intValue3 = dVar3.getIntValue(this.f34097h);
        int intValue4 = dVar4.getIntValue(this.f34097h);
        if (intValue >= intValue3 || intValue2 >= intValue4) {
            return;
        }
        HashMap[] mapArr = this.f34095f;
        HashMap map = mapArr[i10];
        mapArr[i10] = mapArr[i11];
        mapArr[i11] = map;
    }

    public final void W(g gVar, int i10) throws Throwable {
        d dVarCreateUShort;
        d dVarCreateUShort2;
        d dVar = (d) this.f34095f[i10].get(TAG_DEFAULT_CROP_SIZE);
        d dVar2 = (d) this.f34095f[i10].get(TAG_RW2_SENSOR_TOP_BORDER);
        d dVar3 = (d) this.f34095f[i10].get(TAG_RW2_SENSOR_LEFT_BORDER);
        d dVar4 = (d) this.f34095f[i10].get(TAG_RW2_SENSOR_BOTTOM_BORDER);
        d dVar5 = (d) this.f34095f[i10].get(TAG_RW2_SENSOR_RIGHT_BORDER);
        if (dVar == null) {
            if (dVar2 == null || dVar3 == null || dVar4 == null || dVar5 == null) {
                P(gVar, i10);
                return;
            }
            int intValue = dVar2.getIntValue(this.f34097h);
            int intValue2 = dVar4.getIntValue(this.f34097h);
            int intValue3 = dVar5.getIntValue(this.f34097h);
            int intValue4 = dVar3.getIntValue(this.f34097h);
            if (intValue2 <= intValue || intValue3 <= intValue4) {
                return;
            }
            d dVarCreateUShort3 = d.createUShort(intValue2 - intValue, this.f34097h);
            d dVarCreateUShort4 = d.createUShort(intValue3 - intValue4, this.f34097h);
            this.f34095f[i10].put(TAG_IMAGE_LENGTH, dVarCreateUShort3);
            this.f34095f[i10].put(TAG_IMAGE_WIDTH, dVarCreateUShort4);
            return;
        }
        if (dVar.format == 5) {
            f[] fVarArr = (f[]) dVar.a(this.f34097h);
            if (fVarArr == null || fVarArr.length != 2) {
                Log.w("ExifInterface", "Invalid crop size values. cropSize=" + Arrays.toString(fVarArr));
                return;
            }
            dVarCreateUShort = d.createURational(fVarArr[0], this.f34097h);
            dVarCreateUShort2 = d.createURational(fVarArr[1], this.f34097h);
        } else {
            int[] iArr = (int[]) dVar.a(this.f34097h);
            if (iArr == null || iArr.length != 2) {
                Log.w("ExifInterface", "Invalid crop size values. cropSize=" + Arrays.toString(iArr));
                return;
            }
            dVarCreateUShort = d.createUShort(iArr[0], this.f34097h);
            dVarCreateUShort2 = d.createUShort(iArr[1], this.f34097h);
        }
        this.f34095f[i10].put(TAG_IMAGE_WIDTH, dVarCreateUShort);
        this.f34095f[i10].put(TAG_IMAGE_LENGTH, dVarCreateUShort2);
    }

    public final void X() throws Throwable {
        V(0, 5);
        V(0, 4);
        V(5, 4);
        d dVar = (d) this.f34095f[1].get(TAG_PIXEL_X_DIMENSION);
        d dVar2 = (d) this.f34095f[1].get(TAG_PIXEL_Y_DIMENSION);
        if (dVar != null && dVar2 != null) {
            this.f34095f[0].put(TAG_IMAGE_WIDTH, dVar);
            this.f34095f[0].put(TAG_IMAGE_LENGTH, dVar2);
        }
        if (this.f34095f[4].isEmpty() && E(this.f34095f[5])) {
            HashMap[] mapArr = this.f34095f;
            mapArr[4] = mapArr[5];
            mapArr[5] = new HashMap();
        }
        E(this.f34095f[4]);
        O(0, "ThumbnailOrientation", TAG_ORIENTATION);
        O(0, TAG_THUMBNAIL_IMAGE_LENGTH, TAG_IMAGE_LENGTH);
        O(0, TAG_THUMBNAIL_IMAGE_WIDTH, TAG_IMAGE_WIDTH);
        O(5, "ThumbnailOrientation", TAG_ORIENTATION);
        O(5, TAG_THUMBNAIL_IMAGE_LENGTH, TAG_IMAGE_LENGTH);
        O(5, TAG_THUMBNAIL_IMAGE_WIDTH, TAG_IMAGE_WIDTH);
        O(4, TAG_ORIENTATION, "ThumbnailOrientation");
        O(4, TAG_IMAGE_LENGTH, TAG_THUMBNAIL_IMAGE_LENGTH);
        O(4, TAG_IMAGE_WIDTH, TAG_THUMBNAIL_IMAGE_WIDTH);
    }

    public final int Y(c cVar) throws IOException {
        char c10;
        char c11;
        e[][] eVarArr = f34072g0;
        int[] iArr = new int[eVarArr.length];
        int[] iArr2 = new int[eVarArr.length];
        for (e eVar : f34073h0) {
            N(eVar.name);
        }
        if (this.f34098i) {
            if (this.f34099j) {
                N(TAG_STRIP_OFFSETS);
                N(TAG_STRIP_BYTE_COUNTS);
            } else {
                N(TAG_JPEG_INTERCHANGE_FORMAT);
                N(TAG_JPEG_INTERCHANGE_FORMAT_LENGTH);
            }
        }
        for (int i10 = 0; i10 < f34072g0.length; i10++) {
            for (Object obj : this.f34095f[i10].entrySet().toArray()) {
                Map.Entry entry = (Map.Entry) obj;
                if (entry.getValue() == null) {
                    this.f34095f[i10].remove(entry.getKey());
                }
            }
        }
        int i11 = 1;
        if (!this.f34095f[1].isEmpty()) {
            this.f34095f[0].put(f34073h0[1].name, d.createULong(0L, this.f34097h));
        }
        if (!this.f34095f[2].isEmpty()) {
            this.f34095f[0].put(f34073h0[2].name, d.createULong(0L, this.f34097h));
        }
        if (this.f34095f[3].isEmpty()) {
            c10 = 2;
        } else {
            c10 = 2;
            this.f34095f[1].put(f34073h0[3].name, d.createULong(0L, this.f34097h));
        }
        if (!this.f34098i) {
            c11 = 3;
        } else if (this.f34099j) {
            this.f34095f[4].put(TAG_STRIP_OFFSETS, d.createUShort(0, this.f34097h));
            this.f34095f[4].put(TAG_STRIP_BYTE_COUNTS, d.createUShort(this.f34102m, this.f34097h));
            c11 = 3;
        } else {
            this.f34095f[4].put(TAG_JPEG_INTERCHANGE_FORMAT, d.createULong(0L, this.f34097h));
            c11 = 3;
            this.f34095f[4].put(TAG_JPEG_INTERCHANGE_FORMAT_LENGTH, d.createULong(this.f34102m, this.f34097h));
        }
        for (int i12 = 0; i12 < f34072g0.length; i12++) {
            Iterator it = this.f34095f[i12].entrySet().iterator();
            int i13 = 0;
            while (it.hasNext()) {
                int size = ((d) ((Map.Entry) it.next()).getValue()).size();
                if (size > 4) {
                    i13 += size;
                }
            }
            iArr2[i12] = iArr2[i12] + i13;
        }
        int size2 = 8;
        for (int i14 = 0; i14 < f34072g0.length; i14++) {
            if (!this.f34095f[i14].isEmpty()) {
                iArr[i14] = size2;
                size2 += (this.f34095f[i14].size() * 12) + 6 + iArr2[i14];
            }
        }
        if (this.f34098i) {
            if (this.f34099j) {
                this.f34095f[4].put(TAG_STRIP_OFFSETS, d.createUShort(size2, this.f34097h));
            } else {
                this.f34095f[4].put(TAG_JPEG_INTERCHANGE_FORMAT, d.createULong(size2, this.f34097h));
            }
            this.f34101l = size2;
            size2 += this.f34102m;
        }
        if (this.f34093d == 4) {
            size2 += 8;
        }
        if (f34085v) {
            int i15 = 0;
            while (i15 < f34072g0.length) {
                Integer numValueOf = Integer.valueOf(i15);
                Integer numValueOf2 = Integer.valueOf(iArr[i15]);
                Integer numValueOf3 = Integer.valueOf(this.f34095f[i15].size());
                Integer numValueOf4 = Integer.valueOf(iArr2[i15]);
                Integer numValueOf5 = Integer.valueOf(size2);
                int i16 = i11;
                Object[] objArr = new Object[5];
                objArr[0] = numValueOf;
                objArr[i16] = numValueOf2;
                objArr[c10] = numValueOf3;
                objArr[c11] = numValueOf4;
                objArr[4] = numValueOf5;
                String.format("index: %d, offsets: %d, tag count: %d, data sizes: %d, total size: %d", objArr);
                i15++;
                i11 = i16;
            }
        }
        int i17 = i11;
        if (!this.f34095f[i17].isEmpty()) {
            this.f34095f[0].put(f34073h0[i17].name, d.createULong(iArr[i17], this.f34097h));
        }
        if (!this.f34095f[c10].isEmpty()) {
            this.f34095f[0].put(f34073h0[c10].name, d.createULong(iArr[c10], this.f34097h));
        }
        if (!this.f34095f[c11].isEmpty()) {
            this.f34095f[i17].put(f34073h0[c11].name, d.createULong(iArr[c11], this.f34097h));
        }
        int i18 = this.f34093d;
        if (i18 == 4) {
            cVar.writeUnsignedShort(size2);
            cVar.write(f34079n0);
        } else if (i18 == 13) {
            cVar.writeInt(size2);
            cVar.write(F);
        } else if (i18 == 14) {
            cVar.write(K);
            cVar.writeInt(size2);
        }
        cVar.writeShort(this.f34097h == ByteOrder.BIG_ENDIAN ? (short) 19789 : (short) 18761);
        cVar.setByteOrder(this.f34097h);
        cVar.writeUnsignedShort(42);
        cVar.writeUnsignedInt(8L);
        for (int i19 = 0; i19 < f34072g0.length; i19++) {
            if (!this.f34095f[i19].isEmpty()) {
                cVar.writeUnsignedShort(this.f34095f[i19].size());
                int size3 = iArr[i19] + 2 + (this.f34095f[i19].size() * 12) + 4;
                for (Map.Entry entry2 : this.f34095f[i19].entrySet()) {
                    int i20 = ((e) f34075j0[i19].get(entry2.getKey())).number;
                    d dVar = (d) entry2.getValue();
                    int size4 = dVar.size();
                    cVar.writeUnsignedShort(i20);
                    cVar.writeUnsignedShort(dVar.format);
                    cVar.writeInt(dVar.numberOfComponents);
                    if (size4 > 4) {
                        cVar.writeUnsignedInt(size3);
                        size3 += size4;
                    } else {
                        cVar.write(dVar.bytes);
                        if (size4 < 4) {
                            while (size4 < 4) {
                                cVar.writeByte(0);
                                size4++;
                            }
                        }
                    }
                }
                if (i19 != 0 || this.f34095f[4].isEmpty()) {
                    cVar.writeUnsignedInt(0L);
                } else {
                    cVar.writeUnsignedInt(iArr[4]);
                }
                Iterator it2 = this.f34095f[i19].entrySet().iterator();
                while (it2.hasNext()) {
                    byte[] bArr = ((d) ((Map.Entry) it2.next()).getValue()).bytes;
                    if (bArr.length > 4) {
                        cVar.write(bArr, 0, bArr.length);
                    }
                }
            }
        }
        if (this.f34098i) {
            cVar.write(getThumbnailBytes());
        }
        if (this.f34093d == 14 && size2 % 2 == i17) {
            cVar.writeByte(0);
        }
        cVar.setByteOrder(ByteOrder.BIG_ENDIAN);
        return size2;
    }

    public final void a() {
        String attribute = getAttribute(TAG_DATETIME_ORIGINAL);
        if (attribute != null && getAttribute(TAG_DATETIME) == null) {
            this.f34095f[0].put(TAG_DATETIME, d.createString(attribute));
        }
        if (getAttribute(TAG_IMAGE_WIDTH) == null) {
            this.f34095f[0].put(TAG_IMAGE_WIDTH, d.createULong(0L, this.f34097h));
        }
        if (getAttribute(TAG_IMAGE_LENGTH) == null) {
            this.f34095f[0].put(TAG_IMAGE_LENGTH, d.createULong(0L, this.f34097h));
        }
        if (getAttribute(TAG_ORIENTATION) == null) {
            this.f34095f[0].put(TAG_ORIENTATION, d.createULong(0L, this.f34097h));
        }
        if (getAttribute(TAG_LIGHT_SOURCE) == null) {
            this.f34095f[1].put(TAG_LIGHT_SOURCE, d.createULong(0L, this.f34097h));
        }
    }

    public final String b(double d10) {
        long j10 = (long) d10;
        double d11 = d10 - j10;
        long j11 = (long) (d11 * 60.0d);
        return j10 + "/1," + j11 + "/1," + Math.round((d11 - (j11 / 60.0d)) * 3600.0d * 1.0E7d) + "/10000000";
    }

    public final void d(b bVar, c cVar, byte[] bArr, byte[] bArr2) throws IOException {
        String str;
        while (true) {
            byte[] bArr3 = new byte[4];
            if (bVar.read(bArr3) != 4) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("Encountered invalid length while copying WebP chunks up tochunk type ");
                Charset charset = f34078m0;
                sb2.append(new String(bArr, charset));
                if (bArr2 == null) {
                    str = "";
                } else {
                    str = " or " + new String(bArr2, charset);
                }
                sb2.append(str);
                throw new IOException(sb2.toString());
            }
            e(bVar, cVar, bArr3);
            if (Arrays.equals(bArr3, bArr)) {
                return;
            }
            if (bArr2 != null && Arrays.equals(bArr3, bArr2)) {
                return;
            }
        }
    }

    public final void e(b bVar, c cVar, byte[] bArr) throws IOException {
        int i10 = bVar.readInt();
        cVar.write(bArr);
        cVar.writeInt(i10);
        if (i10 % 2 == 1) {
            i10++;
        }
        o5.b.f(bVar, cVar, i10);
    }

    public final d f(String str) {
        if (str == null) {
            throw new NullPointerException("tag shouldn't be null");
        }
        if (TAG_ISO_SPEED_RATINGS.equals(str)) {
            str = TAG_PHOTOGRAPHIC_SENSITIVITY;
        }
        for (int i10 = 0; i10 < f34072g0.length; i10++) {
            d dVar = (d) this.f34095f[i10].get(str);
            if (dVar != null) {
                return dVar;
            }
        }
        return null;
    }

    public void flipHorizontally() {
        int i10 = 1;
        switch (getAttributeInt(TAG_ORIENTATION, 1)) {
            case 1:
                i10 = 2;
                break;
            case 2:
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
                i10 = 0;
                break;
        }
        setAttribute(TAG_ORIENTATION, Integer.toString(i10));
    }

    public void flipVertically() {
        int i10 = 1;
        switch (getAttributeInt(TAG_ORIENTATION, 1)) {
            case 1:
                i10 = 4;
                break;
            case 2:
                i10 = 3;
                break;
            case 3:
                i10 = 2;
                break;
            case 4:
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
                i10 = 0;
                break;
        }
        setAttribute(TAG_ORIENTATION, Integer.toString(i10));
    }

    public final void g(g gVar) throws IOException {
        String strExtractMetadata;
        String strExtractMetadata2;
        String strExtractMetadata3;
        if (Build.VERSION.SDK_INT < 28) {
            throw new UnsupportedOperationException("Reading EXIF from HEIF files is supported from SDK 28 and above");
        }
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        try {
            try {
                b.C0494b.a(mediaMetadataRetriever, new C0493a(gVar));
                String strExtractMetadata4 = mediaMetadataRetriever.extractMetadata(33);
                String strExtractMetadata5 = mediaMetadataRetriever.extractMetadata(34);
                String strExtractMetadata6 = mediaMetadataRetriever.extractMetadata(26);
                String strExtractMetadata7 = mediaMetadataRetriever.extractMetadata(17);
                if ("yes".equals(strExtractMetadata6)) {
                    strExtractMetadata = mediaMetadataRetriever.extractMetadata(29);
                    strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(30);
                    strExtractMetadata3 = mediaMetadataRetriever.extractMetadata(31);
                } else if ("yes".equals(strExtractMetadata7)) {
                    strExtractMetadata = mediaMetadataRetriever.extractMetadata(18);
                    strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(19);
                    strExtractMetadata3 = mediaMetadataRetriever.extractMetadata(24);
                } else {
                    strExtractMetadata = null;
                    strExtractMetadata2 = null;
                    strExtractMetadata3 = null;
                }
                if (strExtractMetadata != null) {
                    this.f34095f[0].put(TAG_IMAGE_WIDTH, d.createUShort(Integer.parseInt(strExtractMetadata), this.f34097h));
                }
                if (strExtractMetadata2 != null) {
                    this.f34095f[0].put(TAG_IMAGE_LENGTH, d.createUShort(Integer.parseInt(strExtractMetadata2), this.f34097h));
                }
                if (strExtractMetadata3 != null) {
                    int i10 = Integer.parseInt(strExtractMetadata3);
                    this.f34095f[0].put(TAG_ORIENTATION, d.createUShort(i10 != 90 ? i10 != 180 ? i10 != 270 ? 1 : 8 : 3 : 6, this.f34097h));
                }
                if (strExtractMetadata4 != null && strExtractMetadata5 != null) {
                    int i11 = Integer.parseInt(strExtractMetadata4);
                    int i12 = Integer.parseInt(strExtractMetadata5);
                    if (i12 <= 6) {
                        throw new IOException("Invalid exif length");
                    }
                    gVar.seek(i11);
                    byte[] bArr = new byte[6];
                    if (gVar.read(bArr) != 6) {
                        throw new IOException("Can't read identifier");
                    }
                    int i13 = i11 + 6;
                    int i14 = i12 - 6;
                    if (!Arrays.equals(bArr, f34079n0)) {
                        throw new IOException("Invalid identifier");
                    }
                    byte[] bArr2 = new byte[i14];
                    if (gVar.read(bArr2) != i14) {
                        throw new IOException("Can't read exif");
                    }
                    this.f34105p = i13;
                    L(bArr2, 0);
                }
                mediaMetadataRetriever.release();
            } catch (RuntimeException unused) {
                throw new UnsupportedOperationException("Failed to read EXIF from HEIF file. Given stream is either malformed or unsupported.");
            }
        } catch (Throwable th2) {
            mediaMetadataRetriever.release();
            throw th2;
        }
    }

    public double getAltitude(double d10) {
        double attributeDouble = getAttributeDouble(TAG_GPS_ALTITUDE, -1.0d);
        int attributeInt = getAttributeInt(TAG_GPS_ALTITUDE_REF, -1);
        if (attributeDouble < androidx.camera.video.b.AUDIO_AMPLITUDE_NONE || attributeInt < 0) {
            return d10;
        }
        return attributeDouble * ((double) (attributeInt != 1 ? 1 : -1));
    }

    public String getAttribute(@NonNull String str) {
        if (str == null) {
            throw new NullPointerException("tag shouldn't be null");
        }
        d dVarF = f(str);
        if (dVarF != null) {
            if (!f34076k0.contains(str)) {
                return dVarF.getStringValue(this.f34097h);
            }
            if (str.equals(TAG_GPS_TIMESTAMP)) {
                int i10 = dVarF.format;
                if (i10 != 5 && i10 != 10) {
                    Log.w("ExifInterface", "GPS Timestamp format is not rational. format=" + dVarF.format);
                    return null;
                }
                f[] fVarArr = (f[]) dVarF.a(this.f34097h);
                if (fVarArr == null || fVarArr.length != 3) {
                    Log.w("ExifInterface", "Invalid GPS Timestamp array. array=" + Arrays.toString(fVarArr));
                    return null;
                }
                f fVar = fVarArr[0];
                Integer numValueOf = Integer.valueOf((int) (fVar.numerator / fVar.denominator));
                f fVar2 = fVarArr[1];
                Integer numValueOf2 = Integer.valueOf((int) (fVar2.numerator / fVar2.denominator));
                f fVar3 = fVarArr[2];
                return String.format("%02d:%02d:%02d", numValueOf, numValueOf2, Integer.valueOf((int) (fVar3.numerator / fVar3.denominator)));
            }
            try {
                return Double.toString(dVarF.getDoubleValue(this.f34097h));
            } catch (NumberFormatException unused) {
            }
        }
        return null;
    }

    public byte[] getAttributeBytes(@NonNull String str) {
        if (str == null) {
            throw new NullPointerException("tag shouldn't be null");
        }
        d dVarF = f(str);
        if (dVarF != null) {
            return dVarF.bytes;
        }
        return null;
    }

    public double getAttributeDouble(@NonNull String str, double d10) {
        if (str == null) {
            throw new NullPointerException("tag shouldn't be null");
        }
        d dVarF = f(str);
        if (dVarF != null) {
            try {
                return dVarF.getDoubleValue(this.f34097h);
            } catch (NumberFormatException unused) {
            }
        }
        return d10;
    }

    public int getAttributeInt(@NonNull String str, int i10) {
        if (str == null) {
            throw new NullPointerException("tag shouldn't be null");
        }
        d dVarF = f(str);
        if (dVarF != null) {
            try {
                return dVarF.getIntValue(this.f34097h);
            } catch (NumberFormatException unused) {
            }
        }
        return i10;
    }

    public long[] getAttributeRange(@NonNull String str) {
        if (str == null) {
            throw new NullPointerException("tag shouldn't be null");
        }
        if (this.f34109t) {
            throw new IllegalStateException("The underlying file has been modified since being parsed");
        }
        d dVarF = f(str);
        if (dVarF != null) {
            return new long[]{dVarF.bytesOffset, dVarF.bytes.length};
        }
        return null;
    }

    public Long getDateTime() {
        return H(getAttribute(TAG_DATETIME), getAttribute(TAG_SUBSEC_TIME), getAttribute(TAG_OFFSET_TIME));
    }

    public Long getDateTimeDigitized() {
        return H(getAttribute(TAG_DATETIME_DIGITIZED), getAttribute(TAG_SUBSEC_TIME_DIGITIZED), getAttribute(TAG_OFFSET_TIME_DIGITIZED));
    }

    public Long getDateTimeOriginal() {
        return H(getAttribute(TAG_DATETIME_ORIGINAL), getAttribute(TAG_SUBSEC_TIME_ORIGINAL), getAttribute(TAG_OFFSET_TIME_ORIGINAL));
    }

    @SuppressLint({"AutoBoxing"})
    public Long getGpsDateTime() {
        String attribute = getAttribute(TAG_GPS_DATESTAMP);
        String attribute2 = getAttribute(TAG_GPS_TIMESTAMP);
        if (attribute != null && attribute2 != null) {
            Pattern pattern = f34081p0;
            if (pattern.matcher(attribute).matches() || pattern.matcher(attribute2).matches()) {
                String str = attribute + r.SP + attribute2;
                ParsePosition parsePosition = new ParsePosition(0);
                try {
                    Date date = R.parse(str, parsePosition);
                    if (date == null && (date = S.parse(str, parsePosition)) == null) {
                        return null;
                    }
                    return Long.valueOf(date.getTime());
                } catch (IllegalArgumentException unused) {
                }
            }
        }
        return null;
    }

    @Deprecated
    public boolean getLatLong(float[] fArr) {
        double[] latLong = getLatLong();
        if (latLong == null) {
            return false;
        }
        fArr[0] = (float) latLong[0];
        fArr[1] = (float) latLong[1];
        return true;
    }

    public int getRotationDegrees() {
        switch (getAttributeInt(TAG_ORIENTATION, 1)) {
            case 3:
            case 4:
                return 180;
            case 5:
            case 8:
                return 270;
            case 6:
            case 7:
                return 90;
            default:
                return 0;
        }
    }

    public byte[] getThumbnail() {
        int i10 = this.f34104o;
        if (i10 == 6 || i10 == 7) {
            return getThumbnailBytes();
        }
        return null;
    }

    public Bitmap getThumbnailBitmap() throws Throwable {
        if (!this.f34098i) {
            return null;
        }
        if (this.f34103n == null) {
            this.f34103n = getThumbnailBytes();
        }
        int i10 = this.f34104o;
        if (i10 == 6 || i10 == 7) {
            return BitmapFactory.decodeByteArray(this.f34103n, 0, this.f34102m);
        }
        if (i10 == 1) {
            int length = this.f34103n.length / 3;
            int[] iArr = new int[length];
            for (int i11 = 0; i11 < length; i11++) {
                byte[] bArr = this.f34103n;
                int i12 = i11 * 3;
                iArr[i11] = (bArr[i12] << 16) + (bArr[i12 + 1] << 8) + bArr[i12 + 2];
            }
            d dVar = (d) this.f34095f[4].get(TAG_THUMBNAIL_IMAGE_LENGTH);
            d dVar2 = (d) this.f34095f[4].get(TAG_THUMBNAIL_IMAGE_WIDTH);
            if (dVar != null && dVar2 != null) {
                return Bitmap.createBitmap(iArr, dVar2.getIntValue(this.f34097h), dVar.getIntValue(this.f34097h), Bitmap.Config.ARGB_8888);
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:63:? A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public byte[] getThumbnailBytes() throws java.lang.Throwable {
        /*
            r8 = this;
            boolean r0 = r8.f34098i
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            byte[] r0 = r8.f34103n
            if (r0 == 0) goto Lb
            return r0
        Lb:
            android.content.res.AssetManager$AssetInputStream r0 = r8.f34092c     // Catch: java.lang.Throwable -> L34 java.lang.Exception -> L39
            if (r0 == 0) goto L28
            boolean r2 = r0.markSupported()     // Catch: java.lang.Throwable -> L1a java.lang.Exception -> L21
            if (r2 == 0) goto L24
            r0.reset()     // Catch: java.lang.Throwable -> L1a java.lang.Exception -> L21
        L18:
            r2 = r1
            goto L52
        L1a:
            r2 = move-exception
            r7 = r1
            r1 = r0
            r0 = r2
            r2 = r7
            goto L97
        L21:
            r2 = r1
            goto La0
        L24:
            o5.b.c(r0)
            return r1
        L28:
            java.lang.String r0 = r8.f34090a     // Catch: java.lang.Throwable -> L34 java.lang.Exception -> L39
            if (r0 == 0) goto L3d
            java.io.FileInputStream r0 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L34 java.lang.Exception -> L39
            java.lang.String r2 = r8.f34090a     // Catch: java.lang.Throwable -> L34 java.lang.Exception -> L39
            r0.<init>(r2)     // Catch: java.lang.Throwable -> L34 java.lang.Exception -> L39
            goto L18
        L34:
            r2 = move-exception
            r0 = r2
            r2 = r1
            goto L97
        L39:
            r0 = r1
            r2 = r0
            goto La0
        L3d:
            java.io.FileDescriptor r0 = r8.f34091b     // Catch: java.lang.Throwable -> L34 java.lang.Exception -> L39
            java.io.FileDescriptor r0 = o5.b.a.b(r0)     // Catch: java.lang.Throwable -> L34 java.lang.Exception -> L39
            int r2 = android.system.OsConstants.SEEK_SET     // Catch: java.lang.Throwable -> L90 java.lang.Exception -> L94
            r3 = 0
            o5.b.a.c(r0, r3, r2)     // Catch: java.lang.Throwable -> L90 java.lang.Exception -> L94
            java.io.FileInputStream r2 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L90 java.lang.Exception -> L94
            r2.<init>(r0)     // Catch: java.lang.Throwable -> L90 java.lang.Exception -> L94
            r7 = r2
            r2 = r0
            r0 = r7
        L52:
            int r3 = r8.f34101l     // Catch: java.lang.Throwable -> L7f java.lang.Exception -> La0
            int r4 = r8.f34105p     // Catch: java.lang.Throwable -> L7f java.lang.Exception -> La0
            int r3 = r3 + r4
            long r3 = (long) r3     // Catch: java.lang.Throwable -> L7f java.lang.Exception -> La0
            long r3 = r0.skip(r3)     // Catch: java.lang.Throwable -> L7f java.lang.Exception -> La0
            int r5 = r8.f34101l     // Catch: java.lang.Throwable -> L7f java.lang.Exception -> La0
            int r6 = r8.f34105p     // Catch: java.lang.Throwable -> L7f java.lang.Exception -> La0
            int r5 = r5 + r6
            long r5 = (long) r5
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            java.lang.String r4 = "Corrupted image"
            if (r3 != 0) goto L8a
            int r3 = r8.f34102m     // Catch: java.lang.Throwable -> L7f java.lang.Exception -> La0
            byte[] r3 = new byte[r3]     // Catch: java.lang.Throwable -> L7f java.lang.Exception -> La0
            int r5 = r0.read(r3)     // Catch: java.lang.Throwable -> L7f java.lang.Exception -> La0
            int r6 = r8.f34102m     // Catch: java.lang.Throwable -> L7f java.lang.Exception -> La0
            if (r5 != r6) goto L84
            r8.f34103n = r3     // Catch: java.lang.Throwable -> L7f java.lang.Exception -> La0
            o5.b.c(r0)
            if (r2 == 0) goto L7e
            o5.b.b(r2)
        L7e:
            return r3
        L7f:
            r1 = move-exception
            r7 = r1
            r1 = r0
        L82:
            r0 = r7
            goto L97
        L84:
            java.io.IOException r3 = new java.io.IOException     // Catch: java.lang.Throwable -> L7f java.lang.Exception -> La0
            r3.<init>(r4)     // Catch: java.lang.Throwable -> L7f java.lang.Exception -> La0
            throw r3     // Catch: java.lang.Throwable -> L7f java.lang.Exception -> La0
        L8a:
            java.io.IOException r3 = new java.io.IOException     // Catch: java.lang.Throwable -> L7f java.lang.Exception -> La0
            r3.<init>(r4)     // Catch: java.lang.Throwable -> L7f java.lang.Exception -> La0
            throw r3     // Catch: java.lang.Throwable -> L7f java.lang.Exception -> La0
        L90:
            r2 = move-exception
            r7 = r2
            r2 = r0
            goto L82
        L94:
            r2 = r0
            r0 = r1
            goto La0
        L97:
            o5.b.c(r1)
            if (r2 == 0) goto L9f
            o5.b.b(r2)
        L9f:
            throw r0
        La0:
            o5.b.c(r0)
            if (r2 == 0) goto La8
            o5.b.b(r2)
        La8:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: o5.a.getThumbnailBytes():byte[]");
    }

    public long[] getThumbnailRange() {
        if (this.f34109t) {
            throw new IllegalStateException("The underlying file has been modified since being parsed");
        }
        if (!this.f34098i) {
            return null;
        }
        if (!this.f34099j || this.f34100k) {
            return new long[]{this.f34101l + this.f34105p, this.f34102m};
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x006b A[FALL_THROUGH] */
    /*  JADX ERROR: UnsupportedOperationException in pass: RegionMakerVisitor
        java.lang.UnsupportedOperationException
        	at java.base/java.util.Collections$UnmodifiableCollection.add(Collections.java:1092)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker$1.leaveRegion(SwitchRegionMaker.java:390)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:70)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:23)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaksForCase(SwitchRegionMaker.java:370)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaks(SwitchRegionMaker.java:85)
        	at jadx.core.dex.visitors.regions.PostProcessRegions.leaveRegion(PostProcessRegions.java:33)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:70)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1117)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1117)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1117)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1117)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1117)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1117)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1117)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1117)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1117)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:19)
        	at jadx.core.dex.visitors.regions.PostProcessRegions.process(PostProcessRegions.java:23)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:31)
        */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void h(o5.a.b r20, int r21, int r22) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 446
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: o5.a.h(o5.a$b, int, int):void");
    }

    public boolean hasAttribute(@NonNull String str) {
        return f(str) != null;
    }

    public boolean hasThumbnail() {
        return this.f34098i;
    }

    public final int i(BufferedInputStream bufferedInputStream) throws IOException {
        bufferedInputStream.mark(5000);
        byte[] bArr = new byte[5000];
        bufferedInputStream.read(bArr);
        bufferedInputStream.reset();
        if (w(bArr)) {
            return 4;
        }
        if (z(bArr)) {
            return 9;
        }
        if (v(bArr)) {
            return 12;
        }
        if (x(bArr)) {
            return 7;
        }
        if (A(bArr)) {
            return 10;
        }
        if (y(bArr)) {
            return 13;
        }
        return F(bArr) ? 14 : 0;
    }

    public boolean isFlipped() {
        int attributeInt = getAttributeInt(TAG_ORIENTATION, 1);
        return attributeInt == 2 || attributeInt == 7 || attributeInt == 4 || attributeInt == 5;
    }

    public boolean isThumbnailCompressed() {
        if (!this.f34098i) {
            return false;
        }
        int i10 = this.f34104o;
        return i10 == 6 || i10 == 7;
    }

    public final void j(g gVar) throws Throwable {
        int i10;
        int i11;
        m(gVar);
        d dVar = (d) this.f34095f[1].get(TAG_MAKER_NOTE);
        if (dVar != null) {
            g gVar2 = new g(dVar.bytes);
            gVar2.setByteOrder(this.f34097h);
            byte[] bArr = C;
            byte[] bArr2 = new byte[bArr.length];
            gVar2.readFully(bArr2);
            gVar2.seek(0L);
            byte[] bArr3 = f34063D;
            byte[] bArr4 = new byte[bArr3.length];
            gVar2.readFully(bArr4);
            if (Arrays.equals(bArr2, bArr)) {
                gVar2.seek(8L);
            } else if (Arrays.equals(bArr4, bArr3)) {
                gVar2.seek(12L);
            }
            M(gVar2, 6);
            d dVar2 = (d) this.f34095f[7].get(TAG_ORF_PREVIEW_IMAGE_START);
            d dVar3 = (d) this.f34095f[7].get(TAG_ORF_PREVIEW_IMAGE_LENGTH);
            if (dVar2 != null && dVar3 != null) {
                this.f34095f[5].put(TAG_JPEG_INTERCHANGE_FORMAT, dVar2);
                this.f34095f[5].put(TAG_JPEG_INTERCHANGE_FORMAT_LENGTH, dVar3);
            }
            d dVar4 = (d) this.f34095f[8].get(TAG_ORF_ASPECT_FRAME);
            if (dVar4 != null) {
                int[] iArr = (int[]) dVar4.a(this.f34097h);
                if (iArr == null || iArr.length != 4) {
                    Log.w("ExifInterface", "Invalid aspect frame values. frame=" + Arrays.toString(iArr));
                    return;
                }
                int i12 = iArr[2];
                int i13 = iArr[0];
                if (i12 <= i13 || (i10 = iArr[3]) <= (i11 = iArr[1])) {
                    return;
                }
                int i14 = (i12 - i13) + 1;
                int i15 = (i10 - i11) + 1;
                if (i14 < i15) {
                    int i16 = i14 + i15;
                    i15 = i16 - i15;
                    i14 = i16 - i15;
                }
                d dVarCreateUShort = d.createUShort(i14, this.f34097h);
                d dVarCreateUShort2 = d.createUShort(i15, this.f34097h);
                this.f34095f[0].put(TAG_IMAGE_WIDTH, dVarCreateUShort);
                this.f34095f[0].put(TAG_IMAGE_LENGTH, dVarCreateUShort2);
            }
        }
    }

    public final void k(b bVar) throws Throwable {
        if (f34085v) {
            Objects.toString(bVar);
        }
        bVar.setByteOrder(ByteOrder.BIG_ENDIAN);
        byte[] bArr = f34064E;
        bVar.skipFully(bArr.length);
        int length = bArr.length;
        while (true) {
            try {
                int i10 = bVar.readInt();
                byte[] bArr2 = new byte[4];
                if (bVar.read(bArr2) != 4) {
                    throw new IOException("Encountered invalid length while parsing PNG chunktype");
                }
                int i11 = length + 8;
                if (i11 == 16 && !Arrays.equals(bArr2, G)) {
                    throw new IOException("Encountered invalid PNG file--IHDR chunk should appearas the first chunk");
                }
                if (Arrays.equals(bArr2, f34065H)) {
                    return;
                }
                if (Arrays.equals(bArr2, F)) {
                    byte[] bArr3 = new byte[i10];
                    if (bVar.read(bArr3) != i10) {
                        throw new IOException("Failed to read given length for given PNG chunk type: " + o5.b.a(bArr2));
                    }
                    int i12 = bVar.readInt();
                    CRC32 crc32 = new CRC32();
                    crc32.update(bArr2);
                    crc32.update(bArr3);
                    if (((int) crc32.getValue()) == i12) {
                        this.f34105p = i11;
                        L(bArr3, 0);
                        X();
                        T(new b(bArr3));
                        return;
                    }
                    throw new IOException("Encountered invalid CRC value for PNG-EXIF chunk.\n recorded CRC value: " + i12 + ", calculated CRC value: " + crc32.getValue());
                }
                int i13 = i10 + 4;
                bVar.skipFully(i13);
                length = i11 + i13;
            } catch (EOFException unused) {
                throw new IOException("Encountered corrupt PNG file.");
            }
        }
    }

    public final void l(b bVar) throws Throwable {
        if (f34085v) {
            Objects.toString(bVar);
        }
        bVar.skipFully(84);
        byte[] bArr = new byte[4];
        byte[] bArr2 = new byte[4];
        byte[] bArr3 = new byte[4];
        bVar.read(bArr);
        bVar.read(bArr2);
        bVar.read(bArr3);
        int i10 = ByteBuffer.wrap(bArr).getInt();
        int i11 = ByteBuffer.wrap(bArr2).getInt();
        int i12 = ByteBuffer.wrap(bArr3).getInt();
        byte[] bArr4 = new byte[i11];
        bVar.skipFully(i10 - bVar.position());
        bVar.read(bArr4);
        h(new b(bArr4), i10, 5);
        bVar.skipFully(i12 - bVar.position());
        bVar.setByteOrder(ByteOrder.BIG_ENDIAN);
        int i13 = bVar.readInt();
        for (int i14 = 0; i14 < i13; i14++) {
            int unsignedShort = bVar.readUnsignedShort();
            int unsignedShort2 = bVar.readUnsignedShort();
            if (unsignedShort == f34067b0.number) {
                short s10 = bVar.readShort();
                short s11 = bVar.readShort();
                d dVarCreateUShort = d.createUShort(s10, this.f34097h);
                d dVarCreateUShort2 = d.createUShort(s11, this.f34097h);
                this.f34095f[0].put(TAG_IMAGE_LENGTH, dVarCreateUShort);
                this.f34095f[0].put(TAG_IMAGE_WIDTH, dVarCreateUShort2);
                return;
            }
            bVar.skipFully(unsignedShort2);
        }
    }

    public final void m(g gVar) throws Throwable {
        d dVar;
        I(gVar);
        M(gVar, 0);
        W(gVar, 0);
        W(gVar, 5);
        W(gVar, 4);
        X();
        if (this.f34093d != 8 || (dVar = (d) this.f34095f[1].get(TAG_MAKER_NOTE)) == null) {
            return;
        }
        g gVar2 = new g(dVar.bytes);
        gVar2.setByteOrder(this.f34097h);
        gVar2.skipFully(6);
        M(gVar2, 9);
        d dVar2 = (d) this.f34095f[9].get(TAG_COLOR_SPACE);
        if (dVar2 != null) {
            this.f34095f[1].put(TAG_COLOR_SPACE, dVar2);
        }
    }

    public final void n(g gVar) throws Throwable {
        if (f34085v) {
            Objects.toString(gVar);
        }
        m(gVar);
        d dVar = (d) this.f34095f[0].get(TAG_RW2_JPG_FROM_RAW);
        if (dVar != null) {
            h(new b(dVar.bytes), (int) dVar.bytesOffset, 5);
        }
        d dVar2 = (d) this.f34095f[0].get(TAG_RW2_ISO);
        d dVar3 = (d) this.f34095f[1].get(TAG_PHOTOGRAPHIC_SENSITIVITY);
        if (dVar2 == null || dVar3 != null) {
            return;
        }
        this.f34095f[1].put(TAG_PHOTOGRAPHIC_SENSITIVITY, dVar2);
    }

    public final void o(g gVar) throws IOException {
        byte[] bArr = f34079n0;
        gVar.skipFully(bArr.length);
        byte[] bArr2 = new byte[gVar.available()];
        gVar.readFully(bArr2);
        this.f34105p = bArr.length;
        L(bArr2, 0);
    }

    public final void p(b bVar) throws Throwable {
        if (f34085v) {
            Objects.toString(bVar);
        }
        bVar.setByteOrder(ByteOrder.LITTLE_ENDIAN);
        bVar.skipFully(I.length);
        int i10 = bVar.readInt() + 8;
        byte[] bArr = J;
        bVar.skipFully(bArr.length);
        int length = bArr.length + 8;
        while (true) {
            try {
                byte[] bArr2 = new byte[4];
                if (bVar.read(bArr2) != 4) {
                    throw new IOException("Encountered invalid length while parsing WebP chunktype");
                }
                int i11 = bVar.readInt();
                int i12 = length + 8;
                if (Arrays.equals(K, bArr2)) {
                    byte[] bArr3 = new byte[i11];
                    if (bVar.read(bArr3) == i11) {
                        this.f34105p = i12;
                        L(bArr3, 0);
                        T(new b(bArr3));
                        return;
                    } else {
                        throw new IOException("Failed to read given length for given PNG chunk type: " + o5.b.a(bArr2));
                    }
                }
                if (i11 % 2 == 1) {
                    i11++;
                }
                length = i12 + i11;
                if (length == i10) {
                    return;
                }
                if (length > i10) {
                    throw new IOException("Encountered WebP file with invalid chunk size");
                }
                bVar.skipFully(i11);
            } catch (EOFException unused) {
                throw new IOException("Encountered corrupt WebP file.");
            }
        }
    }

    public final void r(b bVar, HashMap map) throws Throwable {
        d dVar = (d) map.get(TAG_JPEG_INTERCHANGE_FORMAT);
        d dVar2 = (d) map.get(TAG_JPEG_INTERCHANGE_FORMAT_LENGTH);
        if (dVar == null || dVar2 == null) {
            return;
        }
        int intValue = dVar.getIntValue(this.f34097h);
        int intValue2 = dVar2.getIntValue(this.f34097h);
        if (this.f34093d == 7) {
            intValue += this.f34106q;
        }
        if (intValue <= 0 || intValue2 <= 0) {
            return;
        }
        this.f34098i = true;
        if (this.f34090a == null && this.f34092c == null && this.f34091b == null) {
            byte[] bArr = new byte[intValue2];
            bVar.skip(intValue);
            bVar.read(bArr);
            this.f34103n = bArr;
        }
        this.f34101l = intValue;
        this.f34102m = intValue2;
    }

    public void resetOrientation() {
        setAttribute(TAG_ORIENTATION, Integer.toString(1));
    }

    public void rotate(int i10) {
        if (i10 % 90 != 0) {
            throw new IllegalArgumentException("degree should be a multiple of 90");
        }
        int attributeInt = getAttributeInt(TAG_ORIENTATION, 1);
        List list = f34086w;
        if (list.contains(Integer.valueOf(attributeInt))) {
            int iIndexOf = (list.indexOf(Integer.valueOf(attributeInt)) + (i10 / 90)) % 4;
            iIntValue = ((Integer) list.get(iIndexOf + (iIndexOf < 0 ? 4 : 0))).intValue();
        } else {
            List list2 = f34087x;
            if (list2.contains(Integer.valueOf(attributeInt))) {
                int iIndexOf2 = (list2.indexOf(Integer.valueOf(attributeInt)) + (i10 / 90)) % 4;
                iIntValue = ((Integer) list2.get(iIndexOf2 + (iIndexOf2 < 0 ? 4 : 0))).intValue();
            }
        }
        setAttribute(TAG_ORIENTATION, Integer.toString(iIntValue));
    }

    public final void s(b bVar, HashMap map) {
        d dVar = (d) map.get(TAG_STRIP_OFFSETS);
        d dVar2 = (d) map.get(TAG_STRIP_BYTE_COUNTS);
        if (dVar == null || dVar2 == null) {
            return;
        }
        long[] jArrD = o5.b.d(dVar.a(this.f34097h));
        long[] jArrD2 = o5.b.d(dVar2.a(this.f34097h));
        if (jArrD == null || jArrD.length == 0) {
            Log.w("ExifInterface", "stripOffsets should not be null or have zero length.");
            return;
        }
        if (jArrD2 == null || jArrD2.length == 0) {
            Log.w("ExifInterface", "stripByteCounts should not be null or have zero length.");
            return;
        }
        if (jArrD.length != jArrD2.length) {
            Log.w("ExifInterface", "stripOffsets and stripByteCounts should have same length.");
            return;
        }
        long j10 = 0;
        for (long j11 : jArrD2) {
            j10 += j11;
        }
        int i10 = (int) j10;
        byte[] bArr = new byte[i10];
        this.f34100k = true;
        this.f34099j = true;
        this.f34098i = true;
        int i11 = 0;
        int i12 = 0;
        for (int i13 = 0; i13 < jArrD.length; i13++) {
            int i14 = (int) jArrD[i13];
            int i15 = (int) jArrD2[i13];
            if (i13 < jArrD.length - 1 && i14 + i15 != jArrD[i13 + 1]) {
                this.f34100k = false;
            }
            int i16 = i14 - i11;
            if (i16 < 0) {
                return;
            }
            long j12 = i16;
            if (bVar.skip(j12) != j12) {
                return;
            }
            int i17 = i11 + i16;
            byte[] bArr2 = new byte[i15];
            if (bVar.read(bArr2) != i15) {
                return;
            }
            i11 = i17 + i15;
            System.arraycopy(bArr2, 0, bArr, i12, i15);
            i12 += i15;
        }
        this.f34103n = bArr;
        if (this.f34100k) {
            this.f34101l = (int) jArrD[0];
            this.f34102m = i10;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:74:0x0101 A[Catch: all -> 0x0111, Exception -> 0x0114, TryCatch #17 {Exception -> 0x0114, all -> 0x0111, blocks: (B:72:0x00fd, B:74:0x0101, B:81:0x011e, B:80:0x0116), top: B:130:0x00fd }] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0116 A[Catch: all -> 0x0111, Exception -> 0x0114, TryCatch #17 {Exception -> 0x0114, all -> 0x0111, blocks: (B:72:0x00fd, B:74:0x0101, B:81:0x011e, B:80:0x0116), top: B:130:0x00fd }] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0162  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void saveAttributes() throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 394
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: o5.a.saveAttributes():void");
    }

    public void setAltitude(double d10) {
        String str = d10 >= androidx.camera.video.b.AUDIO_AMPLITUDE_NONE ? AppEventsConstants.EVENT_PARAM_VALUE_NO : "1";
        setAttribute(TAG_GPS_ALTITUDE, new f(Math.abs(d10)).toString());
        setAttribute(TAG_GPS_ALTITUDE_REF, str);
    }

    public void setAttribute(@NonNull String str, String str2) {
        e eVar;
        int i10;
        int i11;
        String str3 = str;
        String strReplaceAll = str2;
        if (str3 == null) {
            throw new NullPointerException("tag shouldn't be null");
        }
        if ((TAG_DATETIME.equals(str3) || TAG_DATETIME_ORIGINAL.equals(str3) || TAG_DATETIME_DIGITIZED.equals(str3)) && strReplaceAll != null) {
            boolean zFind = f34083r0.matcher(strReplaceAll).find();
            boolean zFind2 = f34084s0.matcher(strReplaceAll).find();
            if (strReplaceAll.length() != 19 || (!zFind && !zFind2)) {
                Log.w("ExifInterface", "Invalid value for " + str3 + " : " + strReplaceAll);
                return;
            }
            if (zFind2) {
                strReplaceAll = strReplaceAll.replaceAll("-", ":");
            }
        }
        if (TAG_ISO_SPEED_RATINGS.equals(str3)) {
            str3 = TAG_PHOTOGRAPHIC_SENSITIVITY;
        }
        int i12 = 2;
        if (strReplaceAll != null && f34076k0.contains(str3)) {
            if (str3.equals(TAG_GPS_TIMESTAMP)) {
                Matcher matcher = f34082q0.matcher(strReplaceAll);
                if (!matcher.find()) {
                    Log.w("ExifInterface", "Invalid value for " + str3 + " : " + strReplaceAll);
                    return;
                }
                strReplaceAll = Integer.parseInt(matcher.group(1)) + "/1," + Integer.parseInt(matcher.group(2)) + "/1," + Integer.parseInt(matcher.group(3)) + "/1";
            } else {
                try {
                    strReplaceAll = new f(Double.parseDouble(strReplaceAll)).toString();
                } catch (NumberFormatException unused) {
                    Log.w("ExifInterface", "Invalid value for " + str3 + " : " + strReplaceAll);
                    return;
                }
            }
        }
        int i13 = 0;
        int i14 = 0;
        while (i14 < f34072g0.length) {
            if ((i14 != 4 || this.f34098i) && (eVar = (e) f34075j0[i14].get(str3)) != null) {
                if (strReplaceAll != null) {
                    Pair pairQ = q(strReplaceAll);
                    if (eVar.primaryFormat == ((Integer) pairQ.first).intValue() || eVar.primaryFormat == ((Integer) pairQ.second).intValue()) {
                        i10 = eVar.primaryFormat;
                    } else {
                        int i15 = eVar.secondaryFormat;
                        if (i15 == -1 || !(i15 == ((Integer) pairQ.first).intValue() || eVar.secondaryFormat == ((Integer) pairQ.second).intValue())) {
                            int i16 = eVar.primaryFormat;
                            if (i16 == 1 || i16 == 7 || i16 == i12) {
                                i10 = i16;
                            } else if (f34085v) {
                                String[] strArr = T;
                                String str4 = strArr[eVar.primaryFormat];
                                if (eVar.secondaryFormat != -1) {
                                    StringBuilder sb2 = new StringBuilder();
                                    sb2.append(", ");
                                    sb2.append(strArr[eVar.secondaryFormat]);
                                }
                                String str5 = strArr[((Integer) pairQ.first).intValue()];
                                if (((Integer) pairQ.second).intValue() != -1) {
                                    StringBuilder sb3 = new StringBuilder();
                                    sb3.append(", ");
                                    sb3.append(strArr[((Integer) pairQ.second).intValue()]);
                                }
                            }
                        } else {
                            i10 = eVar.secondaryFormat;
                        }
                    }
                    switch (i10) {
                        case 1:
                            i11 = i13;
                            this.f34095f[i14].put(str3, d.createByte(strReplaceAll));
                            continue;
                        case 2:
                        case 7:
                            i11 = i13;
                            this.f34095f[i14].put(str3, d.createString(strReplaceAll));
                            continue;
                        case 3:
                            i11 = i13;
                            String[] strArrSplit = strReplaceAll.split(",", -1);
                            int[] iArr = new int[strArrSplit.length];
                            for (int i17 = i11; i17 < strArrSplit.length; i17++) {
                                iArr[i17] = Integer.parseInt(strArrSplit[i17]);
                            }
                            this.f34095f[i14].put(str3, d.createUShort(iArr, this.f34097h));
                            continue;
                        case 4:
                            i11 = i13;
                            String[] strArrSplit2 = strReplaceAll.split(",", -1);
                            long[] jArr = new long[strArrSplit2.length];
                            for (int i18 = i11; i18 < strArrSplit2.length; i18++) {
                                jArr[i18] = Long.parseLong(strArrSplit2[i18]);
                            }
                            this.f34095f[i14].put(str3, d.createULong(jArr, this.f34097h));
                            continue;
                        case 5:
                            i11 = i13;
                            String[] strArrSplit3 = strReplaceAll.split(",", -1);
                            f[] fVarArr = new f[strArrSplit3.length];
                            for (int i19 = i11; i19 < strArrSplit3.length; i19++) {
                                String[] strArrSplit4 = strArrSplit3[i19].split("/", -1);
                                fVarArr[i19] = new f((long) Double.parseDouble(strArrSplit4[i11]), (long) Double.parseDouble(strArrSplit4[1]));
                            }
                            this.f34095f[i14].put(str3, d.createURational(fVarArr, this.f34097h));
                            continue;
                        case 9:
                            i11 = i13;
                            String[] strArrSplit5 = strReplaceAll.split(",", -1);
                            int[] iArr2 = new int[strArrSplit5.length];
                            for (int i20 = i11; i20 < strArrSplit5.length; i20++) {
                                iArr2[i20] = Integer.parseInt(strArrSplit5[i20]);
                            }
                            this.f34095f[i14].put(str3, d.createSLong(iArr2, this.f34097h));
                            continue;
                        case 10:
                            String[] strArrSplit6 = strReplaceAll.split(",", -1);
                            f[] fVarArr2 = new f[strArrSplit6.length];
                            int i21 = i13;
                            while (i21 < strArrSplit6.length) {
                                String[] strArrSplit7 = strArrSplit6[i21].split("/", -1);
                                fVarArr2[i21] = new f((long) Double.parseDouble(strArrSplit7[i13]), (long) Double.parseDouble(strArrSplit7[1]));
                                i21++;
                                i13 = i13;
                            }
                            i11 = i13;
                            this.f34095f[i14].put(str3, d.createSRational(fVarArr2, this.f34097h));
                            continue;
                        case 12:
                            String[] strArrSplit8 = strReplaceAll.split(",", -1);
                            double[] dArr = new double[strArrSplit8.length];
                            for (int i22 = i13; i22 < strArrSplit8.length; i22++) {
                                dArr[i22] = Double.parseDouble(strArrSplit8[i22]);
                            }
                            this.f34095f[i14].put(str3, d.createDouble(dArr, this.f34097h));
                            break;
                    }
                } else {
                    this.f34095f[i14].remove(str3);
                }
                i11 = i13;
            } else {
                i11 = i13;
            }
            i14++;
            i13 = i11;
            i12 = 2;
        }
    }

    public void setDateTime(@NonNull Long l10) {
        if (l10 == null) {
            throw new NullPointerException("Timestamp should not be null.");
        }
        if (l10.longValue() < 0) {
            throw new IllegalArgumentException("Timestamp should a positive value.");
        }
        String string = Long.toString(l10.longValue() % 1000);
        for (int length = string.length(); length < 3; length++) {
            string = AppEventsConstants.EVENT_PARAM_VALUE_NO + string;
        }
        setAttribute(TAG_DATETIME, R.format(new Date(l10.longValue())));
        setAttribute(TAG_SUBSEC_TIME, string);
    }

    public void setGpsInfo(Location location) {
        if (location == null) {
            return;
        }
        setAttribute(TAG_GPS_PROCESSING_METHOD, location.getProvider());
        setLatLong(location.getLatitude(), location.getLongitude());
        setAltitude(location.getAltitude());
        setAttribute(TAG_GPS_SPEED_REF, "K");
        setAttribute(TAG_GPS_SPEED, new f((location.getSpeed() * TimeUnit.HOURS.toSeconds(1L)) / 1000.0f).toString());
        String[] strArrSplit = R.format(new Date(location.getTime())).split("\\s+", -1);
        setAttribute(TAG_GPS_DATESTAMP, strArrSplit[0]);
        setAttribute(TAG_GPS_TIMESTAMP, strArrSplit[1]);
    }

    public void setLatLong(double d10, double d11) {
        if (d10 < -90.0d || d10 > 90.0d || Double.isNaN(d10)) {
            throw new IllegalArgumentException("Latitude value " + d10 + " is not valid.");
        }
        if (d11 < -180.0d || d11 > 180.0d || Double.isNaN(d11)) {
            throw new IllegalArgumentException("Longitude value " + d11 + " is not valid.");
        }
        setAttribute(TAG_GPS_LATITUDE_REF, d10 >= androidx.camera.video.b.AUDIO_AMPLITUDE_NONE ? "N" : LATITUDE_SOUTH);
        setAttribute(TAG_GPS_LATITUDE, b(Math.abs(d10)));
        setAttribute(TAG_GPS_LONGITUDE_REF, d11 >= androidx.camera.video.b.AUDIO_AMPLITUDE_NONE ? LONGITUDE_EAST : LONGITUDE_WEST);
        setAttribute(TAG_GPS_LONGITUDE, b(Math.abs(d11)));
    }

    public final void t(String str) throws Throwable {
        FileInputStream fileInputStream;
        if (str == null) {
            throw new NullPointerException("filename cannot be null");
        }
        FileInputStream fileInputStream2 = null;
        this.f34092c = null;
        this.f34090a = str;
        try {
            fileInputStream = new FileInputStream(str);
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            if (B(fileInputStream.getFD())) {
                this.f34091b = fileInputStream.getFD();
            } else {
                this.f34091b = null;
            }
            G(fileInputStream);
            o5.b.c(fileInputStream);
        } catch (Throwable th3) {
            th = th3;
            fileInputStream2 = fileInputStream;
            o5.b.c(fileInputStream2);
            throw th;
        }
    }

    public final boolean v(byte[] bArr) throws Throwable {
        long j10;
        b bVar = null;
        try {
            b bVar2 = new b(bArr);
            try {
                long length = bVar2.readInt();
                byte[] bArr2 = new byte[4];
                bVar2.read(bArr2);
                if (!Arrays.equals(bArr2, f34089z)) {
                    bVar2.close();
                    return false;
                }
                if (length == 1) {
                    length = bVar2.readLong();
                    j10 = 16;
                    if (length < 16) {
                        bVar2.close();
                        return false;
                    }
                } else {
                    j10 = 8;
                }
                if (length > bArr.length) {
                    length = bArr.length;
                }
                long j11 = length - j10;
                if (j11 < 8) {
                    bVar2.close();
                    return false;
                }
                byte[] bArr3 = new byte[4];
                boolean z10 = false;
                boolean z11 = false;
                for (long j12 = 0; j12 < j11 / 4; j12++) {
                    if (bVar2.read(bArr3) != 4) {
                        bVar2.close();
                        return false;
                    }
                    if (j12 != 1) {
                        if (Arrays.equals(bArr3, A)) {
                            z10 = true;
                        } else if (Arrays.equals(bArr3, f34062B)) {
                            z11 = true;
                        }
                        if (z10 && z11) {
                            bVar2.close();
                            return true;
                        }
                    }
                }
                bVar2.close();
            } catch (Exception unused) {
                bVar = bVar2;
                if (bVar != null) {
                    bVar.close();
                }
            } catch (Throwable th2) {
                th = th2;
                bVar = bVar2;
                if (bVar != null) {
                    bVar.close();
                }
                throw th;
            }
        } catch (Exception unused2) {
        } catch (Throwable th3) {
            th = th3;
        }
        return false;
    }

    public final boolean x(byte[] bArr) throws Throwable {
        b bVar = null;
        try {
            b bVar2 = new b(bArr);
            try {
                ByteOrder byteOrderK = K(bVar2);
                this.f34097h = byteOrderK;
                bVar2.setByteOrder(byteOrderK);
                short s10 = bVar2.readShort();
                boolean z10 = s10 == 20306 || s10 == 21330;
                bVar2.close();
                return z10;
            } catch (Exception unused) {
                bVar = bVar2;
                if (bVar != null) {
                    bVar.close();
                }
                return false;
            } catch (Throwable th2) {
                th = th2;
                bVar = bVar2;
                if (bVar != null) {
                    bVar.close();
                }
                throw th;
            }
        } catch (Exception unused2) {
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public final boolean y(byte[] bArr) {
        int i10 = 0;
        while (true) {
            byte[] bArr2 = f34064E;
            if (i10 >= bArr2.length) {
                return true;
            }
            if (bArr[i10] != bArr2[i10]) {
                return false;
            }
            i10++;
        }
    }

    public final boolean z(byte[] bArr) {
        byte[] bytes = "FUJIFILMCCD-RAW".getBytes(Charset.defaultCharset());
        for (int i10 = 0; i10 < bytes.length; i10++) {
            if (bArr[i10] != bytes[i10]) {
                return false;
            }
        }
        return true;
    }

    public static class g extends b {
        public g(byte[] bArr) {
            super(bArr);
            this.f34116a.mark(Integer.MAX_VALUE);
        }

        public void seek(long j10) throws IOException {
            int i10 = this.f34118c;
            if (i10 > j10) {
                this.f34118c = 0;
                this.f34116a.reset();
            } else {
                j10 -= (long) i10;
            }
            skipFully((int) j10);
        }

        public g(InputStream inputStream) {
            super(inputStream);
            if (inputStream.markSupported()) {
                this.f34116a.mark(Integer.MAX_VALUE);
                return;
            }
            throw new IllegalArgumentException("Cannot create SeekableByteOrderedDataInputStream with stream that does not support mark/reset");
        }
    }

    public double[] getLatLong() {
        String attribute = getAttribute(TAG_GPS_LATITUDE);
        String attribute2 = getAttribute(TAG_GPS_LATITUDE_REF);
        String attribute3 = getAttribute(TAG_GPS_LONGITUDE);
        String attribute4 = getAttribute(TAG_GPS_LONGITUDE_REF);
        if (attribute == null || attribute2 == null || attribute3 == null || attribute4 == null) {
            return null;
        }
        try {
            return new double[]{c(attribute, attribute2), c(attribute3, attribute4)};
        } catch (IllegalArgumentException unused) {
            Log.w("ExifInterface", "Latitude/longitude values are not parsable. " + String.format("latValue=%s, latRef=%s, lngValue=%s, lngRef=%s", attribute, attribute2, attribute3, attribute4));
            return null;
        }
    }

    public static class e {
        public final String name;
        public final int number;
        public final int primaryFormat;
        public final int secondaryFormat;

        public e(String str, int i10, int i11) {
            this.name = str;
            this.number = i10;
            this.primaryFormat = i11;
            this.secondaryFormat = -1;
        }

        public boolean a(int i10) {
            int i11;
            int i12 = this.primaryFormat;
            if (i12 == 7 || i10 == 7 || i12 == i10 || (i11 = this.secondaryFormat) == i10) {
                return true;
            }
            if ((i12 == 4 || i11 == 4) && i10 == 3) {
                return true;
            }
            if ((i12 == 9 || i11 == 9) && i10 == 8) {
                return true;
            }
            return (i12 == 12 || i11 == 12) && i10 == 11;
        }

        public e(String str, int i10, int i11, int i12) {
            this.name = str;
            this.number = i10;
            this.primaryFormat = i11;
            this.secondaryFormat = i12;
        }
    }

    public a(@NonNull String str) throws Throwable {
        e[][] eVarArr = f34072g0;
        this.f34095f = new HashMap[eVarArr.length];
        this.f34096g = new HashSet(eVarArr.length);
        this.f34097h = ByteOrder.BIG_ENDIAN;
        if (str != null) {
            t(str);
            return;
        }
        throw new NullPointerException("filename cannot be null");
    }

    public a(@NonNull FileDescriptor fileDescriptor) throws Throwable {
        boolean z10;
        FileInputStream fileInputStream;
        Throwable th2;
        e[][] eVarArr = f34072g0;
        this.f34095f = new HashMap[eVarArr.length];
        this.f34096g = new HashSet(eVarArr.length);
        this.f34097h = ByteOrder.BIG_ENDIAN;
        if (fileDescriptor != null) {
            this.f34092c = null;
            this.f34090a = null;
            if (B(fileDescriptor)) {
                this.f34091b = fileDescriptor;
                try {
                    fileDescriptor = b.a.b(fileDescriptor);
                    z10 = true;
                } catch (Exception e10) {
                    throw new IOException("Failed to duplicate file descriptor", e10);
                }
            } else {
                this.f34091b = null;
                z10 = false;
            }
            try {
                fileInputStream = new FileInputStream(fileDescriptor);
                try {
                    G(fileInputStream);
                    o5.b.c(fileInputStream);
                    if (z10) {
                        o5.b.b(fileDescriptor);
                    }
                } catch (Throwable th3) {
                    th2 = th3;
                    o5.b.c(fileInputStream);
                    if (z10) {
                        o5.b.b(fileDescriptor);
                    }
                    throw th2;
                }
            } catch (Throwable th4) {
                fileInputStream = null;
                th2 = th4;
            }
        } else {
            throw new NullPointerException("fileDescriptor cannot be null");
        }
    }

    /* JADX INFO: renamed from: o5.a$a, reason: collision with other inner class name */
    public class C0493a extends MediaDataSource {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public long f34111a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ g f34112b;

        public C0493a(g gVar) {
            this.f34112b = gVar;
        }

        @Override // android.media.MediaDataSource
        public long getSize() throws IOException {
            return -1L;
        }

        @Override // android.media.MediaDataSource
        public int readAt(long j10, byte[] bArr, int i10, int i11) throws IOException {
            if (i11 == 0) {
                return 0;
            }
            if (j10 < 0) {
                return -1;
            }
            try {
                long j11 = this.f34111a;
                if (j11 != j10) {
                    if (j11 >= 0 && j10 >= j11 + ((long) this.f34112b.available())) {
                        return -1;
                    }
                    this.f34112b.seek(j10);
                    this.f34111a = j10;
                }
                if (i11 > this.f34112b.available()) {
                    i11 = this.f34112b.available();
                }
                int i12 = this.f34112b.read(bArr, i10, i11);
                if (i12 >= 0) {
                    this.f34111a += (long) i12;
                    return i12;
                }
            } catch (IOException unused) {
            }
            this.f34111a = -1L;
            return -1;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
        }
    }

    public a(@NonNull InputStream inputStream) throws IOException {
        this(inputStream, 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0062  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public a(@androidx.annotation.NonNull java.io.InputStream r4, int r5) throws java.lang.Throwable {
        /*
            r3 = this;
            r3.<init>()
            o5.a$e[][] r0 = o5.a.f34072g0
            int r1 = r0.length
            java.util.HashMap[] r1 = new java.util.HashMap[r1]
            r3.f34095f = r1
            java.util.HashSet r1 = new java.util.HashSet
            int r0 = r0.length
            r1.<init>(r0)
            r3.f34096g = r1
            java.nio.ByteOrder r0 = java.nio.ByteOrder.BIG_ENDIAN
            r3.f34097h = r0
            if (r4 == 0) goto L6a
            r0 = 0
            r3.f34090a = r0
            r1 = 1
            if (r5 != r1) goto L3c
            java.io.BufferedInputStream r5 = new java.io.BufferedInputStream
            byte[] r2 = o5.a.f34079n0
            int r2 = r2.length
            r5.<init>(r4, r2)
            boolean r4 = u(r5)
            if (r4 != 0) goto L34
            java.lang.String r4 = "ExifInterface"
            java.lang.String r5 = "Given data does not follow the structure of an Exif-only data."
            android.util.Log.w(r4, r5)
            return
        L34:
            r3.f34094e = r1
            r3.f34092c = r0
            r3.f34091b = r0
            r4 = r5
            goto L66
        L3c:
            boolean r5 = r4 instanceof android.content.res.AssetManager.AssetInputStream
            if (r5 == 0) goto L48
            r5 = r4
            android.content.res.AssetManager$AssetInputStream r5 = (android.content.res.AssetManager.AssetInputStream) r5
            r3.f34092c = r5
            r3.f34091b = r0
            goto L66
        L48:
            boolean r5 = r4 instanceof java.io.FileInputStream
            if (r5 == 0) goto L62
            r5 = r4
            java.io.FileInputStream r5 = (java.io.FileInputStream) r5
            java.io.FileDescriptor r1 = r5.getFD()
            boolean r1 = B(r1)
            if (r1 == 0) goto L62
            r3.f34092c = r0
            java.io.FileDescriptor r5 = r5.getFD()
            r3.f34091b = r5
            goto L66
        L62:
            r3.f34092c = r0
            r3.f34091b = r0
        L66:
            r3.G(r4)
            return
        L6a:
            java.lang.NullPointerException r4 = new java.lang.NullPointerException
            java.lang.String r5 = "inputStream cannot be null"
            r4.<init>(r5)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: o5.a.<init>(java.io.InputStream, int):void");
    }
}
