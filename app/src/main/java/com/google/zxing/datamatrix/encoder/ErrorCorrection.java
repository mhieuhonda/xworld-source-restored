package com.google.zxing.datamatrix.encoder;

import androidx.appcompat.app.f;
import com.facebook.internal.FacebookRequestErrorClassification;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import com.google.mlkit.common.MlKitException;
import com.xiao.nicevideoplayer.NiceVideoPlayer;
import eh.a;
import io.adjoe.utils.widget.bottomsheet.AdjoeBottomSheetConstant;
import okhttp3.internal.http.HttpStatusCodesKt;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* JADX INFO: loaded from: classes5.dex */
public final class ErrorCorrection {
    private static final int MODULO_VALUE = 301;
    private static final int[] FACTOR_SETS = {5, 7, 10, 11, 12, 14, 18, 20, 24, 28, 36, 42, 48, 56, 62, 68};
    private static final int[][] FACTORS = {new int[]{228, 48, 15, NiceVideoPlayer.TYPE_IJK, 62}, new int[]{23, 68, IjkMediaMeta.FF_PROFILE_H264_HIGH_444, 134, 240, 92, 254}, new int[]{28, 24, 185, 166, 223, 248, 116, 255, IjkMediaMeta.FF_PROFILE_H264_HIGH_10, 61}, new int[]{175, 138, MlKitException.CODE_SCANNER_PIPELINE_INITIALIZATION_ERROR, 12, 194, 168, 39, 245, 60, 97, 120}, new int[]{41, AdjoeBottomSheetConstant.WINDOW_BACKGROUND_ALPHA, 158, 91, 61, 42, 142, 213, 97, 178, 100, 242}, new int[]{156, 97, 192, 252, 95, 9, 157, 119, 138, 45, 18, 186, 83, 185}, new int[]{83, 195, 100, 39, 188, 75, 66, 61, 241, 213, f.FEATURE_SUPPORT_ACTION_BAR_OVERLAY, 129, 94, 254, 225, 48, 90, 188}, new int[]{15, 195, IjkMediaMeta.FF_PROFILE_H264_HIGH_444_PREDICTIVE, 9, 233, 71, 168, 2, 188, 160, AdjoeBottomSheetConstant.WINDOW_BACKGROUND_ALPHA, 145, 253, 79, f.FEATURE_SUPPORT_ACTION_BAR, 82, 27, 174, 186, 172}, new int[]{52, FacebookRequestErrorClassification.EC_INVALID_TOKEN, 88, MlKitException.CODE_SCANNER_PIPELINE_INITIALIZATION_ERROR, f.FEATURE_SUPPORT_ACTION_BAR_OVERLAY, 39, 176, 21, ModuleDescriptor.MODULE_VERSION, 197, 251, 223, ModuleDescriptor.MODULE_VERSION, 21, 5, 172, 254, 124, 12, 181, 184, 96, 50, 193}, new int[]{a.SMALL_FACTOR_LIMIT, 231, 43, 97, 71, 96, HttpStatusCodesKt.HTTP_EARLY_HINTS, 174, 37, 151, 170, 53, 75, 34, 249, 121, 17, 138, IjkMediaMeta.FF_PROFILE_H264_HIGH_10, 213, 141, 136, 120, 151, 233, 168, 93, 255}, new int[]{245, 127, 242, 218, 130, 250, 162, 181, 102, 120, 84, 179, 220, 251, 80, 182, 229, 18, 2, 4, 68, 33, 101, 137, 95, 119, 115, 44, 175, 184, 59, 25, 225, 98, 81, 112}, new int[]{77, 193, 137, 31, 19, 38, 22, AdjoeBottomSheetConstant.WINDOW_BACKGROUND_ALPHA, 247, 105, IjkMediaMeta.FF_PROFILE_H264_HIGH_422, 2, 245, 133, 242, 8, 175, 95, 100, 9, 167, 105, 214, NiceVideoPlayer.TYPE_IJK, 57, 121, 21, 1, 253, 57, 54, 101, 248, 202, 69, 50, 150, 177, 226, 5, 9, 5}, new int[]{245, 132, 172, 223, 96, 32, 117, 22, 238, 133, 238, 231, MlKitException.CODE_SCANNER_PIPELINE_INITIALIZATION_ERROR, 188, 237, 87, 191, 106, 16, 147, 118, 23, 37, 90, 170, MlKitException.CODE_SCANNER_PIPELINE_INITIALIZATION_ERROR, 131, 88, 120, 100, 66, 138, 186, 240, 82, 44, 176, 87, 187, 147, 160, 175, 69, 213, 92, 253, 225, 19}, new int[]{175, 9, 223, 238, 12, 17, 220, 208, 100, 29, 175, 170, 230, 192, 215, 235, 150, 159, 36, 223, 38, 200, 132, 54, 228, 146, 218, 234, 117, 203, 29, 232, IjkMediaMeta.FF_PROFILE_H264_HIGH_444, 238, 22, 150, 201, 117, 62, 207, 164, 13, 137, 245, 127, 67, 247, 28, ModuleDescriptor.MODULE_VERSION, 43, 203, 107, 233, 53, 143, 46}, new int[]{242, 93, 169, 50, IjkMediaMeta.FF_PROFILE_H264_HIGH_444, 210, 39, 118, 202, 188, 201, 189, 143, f.FEATURE_SUPPORT_ACTION_BAR, 196, 37, 185, 112, 134, 230, 245, 63, 197, FacebookRequestErrorClassification.EC_INVALID_TOKEN, 250, 106, 185, 221, 175, 64, 114, 71, 161, 44, 147, 6, 27, 218, 51, 63, 87, 10, 40, 130, 188, 17, 163, 31, 176, 170, 4, 107, 232, 7, 94, 166, 224, 124, 86, 47, 11, 204}, new int[]{220, 228, 173, 89, 251, 149, 159, 56, 89, 33, 147, IjkMediaMeta.FF_PROFILE_H264_HIGH_444_PREDICTIVE, 154, 36, 73, 127, 213, 136, 248, 180, 234, 197, 158, 177, 68, IjkMediaMeta.FF_PROFILE_H264_HIGH_422, 93, 213, 15, 160, 227, 236, 66, 139, AdjoeBottomSheetConstant.WINDOW_BACKGROUND_ALPHA, 185, 202, 167, 179, 25, 220, 232, 96, 210, 231, 136, 223, 239, 181, 241, 59, 52, 172, 25, 49, 232, a.SMALL_FACTOR_LIMIT, 189, 64, 54, f.FEATURE_SUPPORT_ACTION_BAR, AdjoeBottomSheetConstant.WINDOW_BACKGROUND_ALPHA, 132, 63, 96, HttpStatusCodesKt.HTTP_EARLY_HINTS, 82, 186}};
    private static final int[] LOG = new int[256];
    private static final int[] ALOG = new int[255];

    static {
        int i10 = 1;
        for (int i11 = 0; i11 < 255; i11++) {
            ALOG[i11] = i10;
            LOG[i10] = i11;
            i10 *= 2;
            if (i10 >= 256) {
                i10 ^= 301;
            }
        }
    }

    private ErrorCorrection() {
    }

    private static String createECCBlock(CharSequence charSequence, int i10) {
        int i11;
        int i12;
        int i13 = 0;
        while (true) {
            int[] iArr = FACTOR_SETS;
            if (i13 >= iArr.length) {
                i13 = -1;
                break;
            }
            if (iArr[i13] == i10) {
                break;
            }
            i13++;
        }
        if (i13 < 0) {
            throw new IllegalArgumentException("Illegal number of error correction codewords specified: " + i10);
        }
        int[] iArr2 = FACTORS[i13];
        char[] cArr = new char[i10];
        for (int i14 = 0; i14 < i10; i14++) {
            cArr[i14] = 0;
        }
        for (int i15 = 0; i15 < charSequence.length(); i15++) {
            int i16 = i10 - 1;
            int iCharAt = cArr[i16] ^ charSequence.charAt(i15);
            while (i16 > 0) {
                if (iCharAt == 0 || (i12 = iArr2[i16]) == 0) {
                    cArr[i16] = cArr[i16 - 1];
                } else {
                    char c10 = cArr[i16 - 1];
                    int[] iArr3 = ALOG;
                    int[] iArr4 = LOG;
                    cArr[i16] = (char) (iArr3[(iArr4[iCharAt] + iArr4[i12]) % 255] ^ c10);
                }
                i16--;
            }
            if (iCharAt == 0 || (i11 = iArr2[0]) == 0) {
                cArr[0] = 0;
            } else {
                int[] iArr5 = ALOG;
                int[] iArr6 = LOG;
                cArr[0] = (char) iArr5[(iArr6[iCharAt] + iArr6[i11]) % 255];
            }
        }
        char[] cArr2 = new char[i10];
        for (int i17 = 0; i17 < i10; i17++) {
            cArr2[i17] = cArr[(i10 - i17) - 1];
        }
        return String.valueOf(cArr2);
    }

    public static String encodeECC200(String str, SymbolInfo symbolInfo) {
        if (str.length() != symbolInfo.getDataCapacity()) {
            throw new IllegalArgumentException("The number of codewords does not match the selected symbol");
        }
        StringBuilder sb2 = new StringBuilder(symbolInfo.getDataCapacity() + symbolInfo.getErrorCodewords());
        sb2.append(str);
        int interleavedBlockCount = symbolInfo.getInterleavedBlockCount();
        if (interleavedBlockCount == 1) {
            sb2.append(createECCBlock(str, symbolInfo.getErrorCodewords()));
        } else {
            sb2.setLength(sb2.capacity());
            int[] iArr = new int[interleavedBlockCount];
            int[] iArr2 = new int[interleavedBlockCount];
            int i10 = 0;
            while (i10 < interleavedBlockCount) {
                int i11 = i10 + 1;
                iArr[i10] = symbolInfo.getDataLengthForInterleavedBlock(i11);
                iArr2[i10] = symbolInfo.getErrorLengthForInterleavedBlock(i11);
                i10 = i11;
            }
            for (int i12 = 0; i12 < interleavedBlockCount; i12++) {
                StringBuilder sb3 = new StringBuilder(iArr[i12]);
                for (int i13 = i12; i13 < symbolInfo.getDataCapacity(); i13 += interleavedBlockCount) {
                    sb3.append(str.charAt(i13));
                }
                String strCreateECCBlock = createECCBlock(sb3.toString(), iArr2[i12]);
                int i14 = 0;
                int i15 = i12;
                while (i15 < iArr2[i12] * interleavedBlockCount) {
                    sb2.setCharAt(symbolInfo.getDataCapacity() + i15, strCreateECCBlock.charAt(i14));
                    i15 += interleavedBlockCount;
                    i14++;
                }
            }
        }
        return sb2.toString();
    }
}
