package com.google.api.client.testing.util;

import com.fasterxml.jackson.core.json.a;
import com.google.api.client.util.Beta;
import com.google.api.client.util.SecurityUtils;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import fe.f1;
import java.security.GeneralSecurityException;
import java.security.interfaces.RSAPrivateKey;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import org.msgpack.core.c;

/* JADX INFO: loaded from: classes4.dex */
@Beta
public final class SecurityTestUtils {
    private static final byte[] ENCODED_PRIVATE_KEY = {48, -126, 2, 118, 2, 1, 0, 48, Ascii.CR, 6, 9, 42, -122, 72, -122, -9, Ascii.CR, 1, 1, 1, 5, 0, 4, -126, 2, 96, 48, -126, 2, 92, 2, 1, 0, 2, -127, -127, 0, -89, 33, 8, -124, 110, c.a.BIN8, 89, 8, c.a.FALSE, 69, 120, 95, c.a.BIN16, c.a.FIXEXT2, Ascii.CR, -18, 123, Ascii.GS, -31, Ascii.CR, -80, -76, 109, c.a.FALSE, -79, 2, 104, -94, 76, 59, -73, -26, 99, 123, c.a.EXT8, -92, -100, 116, 50, -25, 96, 53, 124, 95, 76, c.a.BIN16, -84, 70, Ascii.ESC, 0, 72, c.a.NEVER_USED, 84, -77, -2, -107, -66, c.a.NEGFIXINT_PREFIX, -119, Ascii.ESC, -95, 54, c.a.FIXEXT1, -89, 1, 71, 44, 7, c.a.EXT32, 126, 5, -78, 87, -105, -114, 65, -19, 58, -78, -95, 0, 118, 83, 76, -88, 2, -21, 127, SignedBytes.MAX_POWER_OF_TWO, 74, -103, -114, -127, -70, -81, -127, 125, c.a.STR32, Ascii.NAK, 113, Ascii.DC4, -102, 46, c.a.STR32, -111, -97, 97, -127, 32, 87, -80, 105, Ascii.DC2, -19, 107, -73, c.a.UINT32, -97, Ascii.VT, -23, c.a.BIN16, -107, -107, 83, -25, Ascii.SI, -93, -21, 2, 3, 1, 0, 1, 2, -127, -128, 45, c.a.MAP16, -104, Ascii.SUB, c.a.FIXEXT16, c.a.FIXEXT8, c.a.FIXEXT1, -29, c.a.ARRAY32, -123, -7, -110, -73, -106, 80, -5, -118, Ascii.CAN, c.a.STR16, 66, c.a.FLOAT32, -93, c.a.FLOAT32, -104, 43, c.a.FALSE, c.a.INT8, 122, -14, c.a.FIXEXT8, 85, Ascii.DC2, c.a.FLOAT64, 109, Ascii.SYN, -113, 44, 77, -116, 7, 10, c.a.FIXEXT2, c.a.TRUE, 43, c.a.FIXEXT16, c.a.TRUE, 76, 19, -11, -89, 47, 80, -72, 113, -86, 70, -23, Ascii.ESC, 113, 37, -1, 42, 48, 84, -80, Ascii.RS, 86, 36, -124, -22, 79, c.a.FIXEXT1, 87, c.a.FIXEXT16, Ascii.US, c.a.FIXEXT8, c.a.FIXEXT1, -16, -74, 85, 61, -122, -22, 10, -31, 78, 92, -123, -77, Ascii.FF, -80, 62, c.a.UINT8, 68, c.a.INT32, a.UTF8_BOM_1, 67, 124, -78, -23, -105, -77, -2, 89, -16, -12, c.a.EXT16, c.a.UINT16, Ascii.SUB, 102, 46, 39, c.a.TRUE, -13, -79, a.UTF8_BOM_3, -5, 126, 70, Ascii.GS, Ascii.US, 104, -109, 65, -23, a.UTF8_BOM_2, Ascii.ETB, -7, 2, 65, 0, c.a.FIXEXT4, Ascii.DC2, 101, 10, -21, 37, 107, -3, -114, -29, c.a.FIXEXT16, 76, 107, -122, 40, 8, c.a.BIN32, c.a.NEGFIXINT_PREFIX, -12, 55, -4, c.a.TRUE, -66, 91, c.a.EXT16, c.a.UINT32, 78, -124, Ascii.VT, c.a.UINT64, c.a.FALSE, -121, c.a.EXT16, 70, -92, 90, 32, c.a.FIXARRAY_PREFIX, 49, Ascii.SUB, -99, 113, 44, Ascii.SUB, 42, -99, c.a.FIXEXT16, -123, 17, 93, 114, 125, 35, -118, c.a.NEGFIXINT_PREFIX, 125, c.a.NIL, 61, 58, c.a.BIN32, -105, -105, c.a.STR8, 93, 2, 65, 0, c.a.EXT8, c.a.ARRAY16, -22, -107, c.a.FIXEXT4, -79, 0, -118, 121, -76, 120, 52, 110, 127, 115, 68, -86, -4, 96, c.a.UINT32, 72, c.a.BIN8, c.a.EXT8, 125, 57, Ascii.NAK, -81, c.a.FIXEXT1, Ascii.EM, 112, -75, 83, 57, c.a.EXT32, 61, Ascii.CAN, Ascii.FS, c.a.FIXARRAY_PREFIX, -103, -8, 120, 110, c.a.UINT8, -108, c.a.FIXEXT8, -76, c.a.FIXSTR_PREFIX, 87, -117, 69, 0, SignedBytes.MAX_POWER_OF_TWO, Ascii.SUB, 4, 122, Ascii.CR, 6, -106, 112, c.a.UINT16, -1, 79, 117, -25, 2, SignedBytes.MAX_POWER_OF_TWO, 127, 68, 60, 81, -5, 110, 41, -1, 122, 93, -74, -113, -24, 52, a.UTF8_BOM_3, c.a.BIN8, 72, 8, 32, -24, c.a.INT8, Ascii.SUB, c.a.EXT8, 38, -26, 0, c.a.INT8, -24, -21, -28, -66, 47, c.a.MAP32, f1.REPLACEMENT_BYTE, 48, 34, 108, c.a.UINT16, -116, -125, c.a.FIXEXT16, 42, Ascii.SUB, 32, Ascii.FF, 73, -1, Ascii.EM, 77, 51, -109, 7, Ascii.SYN, -124, 79, -26, 50, c.a.UINT16, -76, Ascii.CR, -80, -66, 19, -7, 2, 65, 0, -90, 99, -20, 68, -4, -84, -11, -105, 83, -123, -124, c.a.NEVER_USED, -103, -16, -81, 101, 78, -72, -72, 91, 100, c.a.EXT8, -74, -111, 49, Ascii.DC2, 54, 4, -19, 125, 32, -24, 125, -26, 100, c.a.MAP32, -117, 0, 115, a.UTF8_BOM_3, 33, 124, -107, 3, -95, -91, 118, Ascii.FF, Ascii.FF, Ascii.GS, 80, -3, Ascii.FF, -20, 7, 52, -118, -12, 122, 75, 117, -81, c.a.FIXARRAY_PREFIX, -89, 2, SignedBytes.MAX_POWER_OF_TWO, 93, -21, c.a.UINT8, -110, c.a.FLOAT32, -9, 79, -123, 105, 125, c.a.EXT16, 75, -77, -26, 125, -123, a.UTF8_BOM_2, 62, -2, 79, 8, 72, -76, -67, 5, 33, -121, 1, c.a.FIXEXT4, a.UTF8_BOM_1, Ascii.GS, 69, -20, -68, -26, -23, 95, -7, -70, c.a.UINT32, -10, 58, 16, -15, -89, -24, -121, -14, -72, -127, -89, c.a.NEVER_USED, 66, 7, 77, -89, c.a.FLOAT32, -95, -90, 45, c.a.FIXEXT1, -118, 69, -1};
    private static final byte[] ENCODED_PUBLIC_KEY = {48, -127, -97, 48, Ascii.CR, 6, 9, 42, -122, 72, -122, -9, Ascii.CR, 1, 1, 1, 5, 0, 3, -127, -115, 0, 48, -127, -119, 2, -127, -127, 0, -89, 33, 8, -124, 110, c.a.BIN8, 89, 8, c.a.FALSE, 69, 120, 95, c.a.BIN16, c.a.FIXEXT2, Ascii.CR, -18, 123, Ascii.GS, -31, Ascii.CR, -80, -76, 109, c.a.FALSE, -79, 2, 104, -94, 76, 59, -73, -26, 99, 123, c.a.EXT8, -92, -100, 116, 50, -25, 96, 53, 124, 95, 76, c.a.BIN16, -84, 70, Ascii.ESC, 0, 72, c.a.NEVER_USED, 84, -77, -2, -107, -66, c.a.NEGFIXINT_PREFIX, -119, Ascii.ESC, -95, 54, c.a.FIXEXT1, -89, 1, 71, 44, 7, c.a.EXT32, 126, 5, -78, 87, -105, -114, 65, -19, 58, -78, -95, 0, 118, 83, 76, -88, 2, -21, 127, SignedBytes.MAX_POWER_OF_TWO, 74, -103, -114, -127, -70, -81, -127, 125, c.a.STR32, Ascii.NAK, 113, Ascii.DC4, -102, 46, c.a.STR32, -111, -97, 97, -127, 32, 87, -80, 105, Ascii.DC2, -19, 107, -73, c.a.UINT32, -97, Ascii.VT, -23, c.a.BIN16, -107, -107, 83, -25, Ascii.SI, -93, -21, 2, 3, 1, 0, 1};

    private SecurityTestUtils() {
    }

    public static byte[] newEncodedRsaPrivateKeyBytes() {
        return (byte[]) ENCODED_PRIVATE_KEY.clone();
    }

    public static byte[] newEncodedRsaPublicKeyBytes() {
        return (byte[]) ENCODED_PUBLIC_KEY.clone();
    }

    public static RSAPrivateKey newRsaPrivateKey() throws GeneralSecurityException {
        return (RSAPrivateKey) SecurityUtils.getRsaKeyFactory().generatePrivate(new PKCS8EncodedKeySpec(ENCODED_PRIVATE_KEY));
    }

    public static RSAPublicKey newRsaPublicKey() throws GeneralSecurityException {
        return (RSAPublicKey) SecurityUtils.getRsaKeyFactory().generatePublic(new X509EncodedKeySpec(ENCODED_PUBLIC_KEY));
    }
}
