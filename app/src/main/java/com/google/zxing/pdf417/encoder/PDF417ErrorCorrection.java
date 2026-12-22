package com.google.zxing.pdf417.encoder;

import androidx.appcompat.app.f;
import androidx.constraintlayout.core.motion.utils.x;
import androidx.constraintlayout.core.widgets.i;
import com.facebook.internal.FacebookRequestErrorClassification;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import com.google.android.material.internal.ViewUtils;
import com.google.api.client.http.HttpStatusCodes;
import com.google.zxing.WriterException;
import com.google.zxing.pdf417.PDF417Common;
import com.xiao.nicevideoplayer.NiceVideoPlayer;
import kh.a;
import lh.b;
import okhttp3.internal.http.HttpStatusCodesKt;
import okhttp3.internal.ws.WebSocketProtocol;
import org.apache.commons.sudcompress.archivers.zip.UnixStat;
import tv.danmaku.ijk.media.player.IMediaPlayer;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* JADX INFO: loaded from: classes5.dex */
final class PDF417ErrorCorrection {
    private static final int[][] EC_COEFFICIENTS = {new int[]{27, 917}, new int[]{522, 568, 723, 809}, new int[]{237, 308, 436, 284, 646, 653, 428, 379}, new int[]{274, 562, 232, 755, 599, 524, IMediaPlayer.MEDIA_INFO_NOT_SEEKABLE, 132, 295, 116, 442, 428, 295, 42, 176, 65}, new int[]{361, 575, 922, 525, 176, 586, 640, 321, 536, 742, 677, 742, 687, 284, 193, 517, 273, 494, 263, 147, 593, 800, 571, a.DilithiumPolyT1PackedBytes, 803, 133, 231, 390, 685, 330, 63, 410}, new int[]{539, 422, 6, 93, 862, 771, 453, 106, x.c.TYPE_QUANTIZE_MOTIONSTEPS, 287, 107, x.d.TYPE_SIZE_PERCENT, 733, 877, 381, x.c.TYPE_QUANTIZE_INTERPOLATOR_ID, 723, 476, 462, 172, 430, x.c.TYPE_POLAR_RELATIVETO, 858, 822, 543, 376, UnixStat.DEFAULT_LINK_PERM, 400, 672, 762, 283, 184, 440, 35, 519, 31, 460, 594, 225, 535, 517, 352, x.c.TYPE_ANIMATE_RELATIVE_TO, 158, 651, 201, 488, 502, 648, 733, 717, 83, HttpStatusCodes.STATUS_CODE_NOT_FOUND, 97, 280, 771, 840, 629, 4, 381, 843, 623, 264, 543}, new int[]{521, 310, 864, 547, 858, 580, 296, 379, 53, 779, 897, 444, 400, 925, 749, 415, 822, 93, 217, 208, PDF417Common.MAX_CODEWORDS_IN_BARCODE, IjkMediaMeta.FF_PROFILE_H264_HIGH_444_PREDICTIVE, 583, 620, 246, 148, 447, 631, 292, 908, 490, 704, 516, 258, 457, 907, 594, 723, 674, 292, 272, 96, 684, 432, 686, x.c.TYPE_ANIMATE_CIRCLEANGLE_TO, 860, 569, 193, 219, 129, 186, 236, 287, 192, 775, 278, 173, 40, 379, 712, 463, 646, 776, 171, 491, 297, 763, 156, 732, 95, 270, 447, 90, x.d.TYPE_PERCENT_Y, 48, 228, 821, 808, 898, 784, 663, 627, 378, 382, 262, 380, x.c.TYPE_QUANTIZE_MOTION_PHASE, 754, 336, 89, 614, 87, 432, 670, 616, 157, 374, 242, 726, 600, 269, 375, 898, 845, 454, 354, 130, 814, 587, 804, 34, eh.a.SMALL_FACTOR_LIMIT, 330, 539, 297, 827, 865, 37, 517, 834, 315, 550, 86, IMediaPlayer.MEDIA_INFO_NOT_SEEKABLE, 4, f.FEATURE_SUPPORT_ACTION_BAR, 539}, new int[]{524, 894, 75, 766, 882, 857, 74, 204, 82, 586, 708, 250, 905, 786, 138, 720, 858, 194, 311, 913, 275, FacebookRequestErrorClassification.EC_INVALID_TOKEN, 375, 850, 438, 733, 194, 280, 201, 280, 828, 757, 710, 814, 919, 89, 68, 569, 11, 204, 796, x.c.TYPE_ANIMATE_RELATIVE_TO, 540, 913, IMediaPlayer.MEDIA_INFO_NOT_SEEKABLE, 700, 799, 137, 439, 418, 592, 668, 353, 859, 370, 694, 325, 240, 216, i.OPTIMIZATION_STANDARD, 284, 549, 209, 884, 315, 70, 329, 793, 490, 274, 877, 162, 749, 812, 684, 461, 334, 376, 849, 521, 307, 291, 803, 712, 19, 358, 399, 908, HttpStatusCodesKt.HTTP_EARLY_HINTS, UnixStat.DEFAULT_LINK_PERM, 51, 8, 517, 225, 289, 470, 637, 731, 66, 255, 917, 269, 463, 830, 730, 433, 848, 585, 136, 538, 906, 90, 2, 290, 743, 199, 655, 903, 329, 49, IMediaPlayer.MEDIA_INFO_METADATA_UPDATE, 580, 355, 588, 188, 462, 10, 134, 628, a.DilithiumPolyT1PackedBytes, 479, 130, 739, 71, 263, x.a.TYPE_PIVOT_TARGET, 374, x.c.TYPE_PATH_ROTATE, 192, x.c.TYPE_ANIMATE_RELATIVE_TO, 142, 673, 687, 234, 722, b.KyberPolyBytes, 177, 752, x.c.TYPE_PATHMOTION_ARC, 640, 455, 193, 689, 707, 805, 641, 48, 60, 732, 621, 895, 544, 261, 852, 655, 309, 697, 755, 756, 60, 231, 773, 434, 421, 726, 528, 503, 118, 49, 795, 32, IjkMediaMeta.FF_PROFILE_H264_HIGH_444, 500, 238, 836, 394, 280, 566, 319, 9, 647, 550, 73, 914, 342, WebSocketProtocol.PAYLOAD_SHORT, 32, 681, 331, 792, 620, 60, x.c.TYPE_POLAR_RELATIVETO, 441, 180, 791, 893, 754, x.c.TYPE_ANIMATE_RELATIVE_TO, 383, 228, 749, 760, 213, 54, 297, 134, 54, 834, 299, 922, 191, 910, 532, x.c.TYPE_POLAR_RELATIVETO, 829, 189, 20, 167, 29, 872, 449, 83, x.b.TYPE_VISIBILITY, 41, 656, x.d.TYPE_SIZE_PERCENT, 579, 481, 173, HttpStatusCodes.STATUS_CODE_NOT_FOUND, 251, 688, 95, 497, 555, 642, 543, 307, 159, 924, 558, 648, 55, 497, 10}, new int[]{352, 77, 373, x.d.TYPE_PERCENT_HEIGHT, 35, 599, 428, 207, HttpStatusCodes.STATUS_CODE_CONFLICT, 574, 118, 498, 285, 380, 350, 492, 197, 265, 920, ModuleDescriptor.MODULE_VERSION, 914, 299, 229, 643, 294, 871, 306, 88, 87, 193, 352, 781, 846, 75, 327, 520, 435, 543, 203, 666, 249, 346, 781, 621, 640, 268, 794, 534, 539, 781, 408, 390, 644, 102, 476, 499, 290, 632, 545, 37, 858, 916, 552, 41, 542, 289, IjkMediaMeta.FF_PROFILE_H264_HIGH_422, 272, 383, 800, 485, 98, 752, 472, 761, 107, 784, 860, 658, 741, 290, 204, 681, 407, 855, 85, 99, 62, 482, 180, 20, 297, 451, 593, 913, 142, 808, 684, 287, 536, 561, 76, 653, 899, 729, 567, 744, 390, 513, 192, 516, 258, 240, 518, 794, 395, ViewUtils.EDGE_TO_EDGE_FLAGS, 848, 51, x.c.TYPE_QUANTIZE_MOTIONSTEPS, b.KyberPolyBytes, 168, FacebookRequestErrorClassification.EC_INVALID_TOKEN, 826, 328, 596, 786, 303, 570, 381, 415, 641, 156, 237, 151, 429, 531, 207, 676, 710, 89, 168, 304, x.b.TYPE_VISIBILITY, 40, 708, 575, 162, 864, 229, 65, 861, 841, 512, 164, 477, 221, 92, 358, 785, 288, 357, 850, 836, 827, 736, 707, 94, 8, 494, 114, 521, 2, 499, 851, 543, 152, 729, 771, 95, 248, 361, IjkMediaMeta.FF_PROFILE_H264_CONSTRAINED_BASELINE, 323, 856, 797, 289, 51, 684, 466, 533, 820, 669, 45, IMediaPlayer.MEDIA_INFO_SUBTITLE_TIMED_OUT, 452, 167, 342, IjkMediaMeta.FF_PROFILE_H264_HIGH_444_PREDICTIVE, 173, 35, 463, 651, 51, 699, 591, 452, IjkMediaMeta.FF_PROFILE_H264_CONSTRAINED_BASELINE, 37, 124, 298, 332, 552, 43, 427, 119, 662, 777, 475, 850, 764, 364, IjkMediaMeta.FF_PROFILE_H264_CONSTRAINED_BASELINE, 911, 283, 711, 472, 420, 245, 288, 594, 394, UnixStat.DEFAULT_LINK_PERM, 327, 589, 777, 699, 688, 43, 408, 842, 383, 721, 521, 560, 644, 714, 559, 62, 145, 873, 663, 713, 159, 672, 729, 624, 59, 193, 417, 158, 209, 563, 564, 343, 693, f.FEATURE_SUPPORT_ACTION_BAR_OVERLAY, x.c.TYPE_DRAW_PATH, 563, 365, 181, 772, 677, 310, 248, 353, 708, 410, 579, 870, 617, 841, 632, 860, 289, 536, 35, 777, 618, 586, x.b.TYPE_WAVE_OFFSET, 833, 77, 597, 346, 269, 757, 632, 695, 751, 331, 247, 184, 45, 787, 680, 18, 66, 407, 369, 54, 492, 228, 613, 830, 922, 437, 519, 644, 905, 789, 420, 305, 441, 207, 300, 892, 827, 141, 537, 381, 662, 513, 56, 252, FacebookRequestErrorClassification.EC_TOO_MANY_USER_ACTION_CALLS, 242, 797, 838, 837, 720, 224, 307, 631, 61, 87, 560, 310, 756, 665, 397, 808, 851, 309, 473, 795, 378, 31, 647, 915, 459, 806, 590, 731, x.b.TYPE_WAVE_PHASE, 216, 548, 249, 321, 881, 699, 535, 673, 782, 210, 815, 905, 303, 843, 922, 281, 73, 469, 791, 660, 162, 498, 308, ModuleDescriptor.MODULE_VERSION, 422, 907, 817, 187, 62, 16, x.b.TYPE_WAVE_PHASE, 535, 336, 286, 437, 375, 273, x.c.TYPE_QUANTIZE_MOTIONSTEPS, 296, 183, 923, 116, 667, 751, 353, 62, 366, 691, 379, 687, 842, 37, 357, 720, 742, 330, 5, 39, 923, 311, x.b.TYPE_WAVE_OFFSET, 242, 749, 321, 54, 669, x.a.TYPE_PATH_ROTATE, 342, 299, 534, 105, 667, 488, 640, 672, 576, 540, x.a.TYPE_PATH_ROTATE, 486, 721, x.c.TYPE_QUANTIZE_MOTIONSTEPS, 46, 656, 447, 171, 616, 464, FacebookRequestErrorClassification.EC_INVALID_TOKEN, 531, 297, 321, 762, 752, 533, 175, 134, 14, 381, 433, 717, 45, NiceVideoPlayer.TYPE_IJK, 20, 596, 284, 736, 138, 646, 411, 877, 669, 141, 919, 45, 780, 407, 164, 332, 899, 165, 726, 600, 325, 498, 655, 357, 752, ViewUtils.EDGE_TO_EDGE_FLAGS, 223, 849, 647, 63, 310, 863, 251, 366, 304, 282, 738, 675, 410, 389, IjkMediaMeta.FF_PROFILE_H264_HIGH_444_PREDICTIVE, 31, 121, 303, 263}};

    private PDF417ErrorCorrection() {
    }

    public static String generateErrorCorrection(CharSequence charSequence, int i10) {
        int errorCorrectionCodewordCount = getErrorCorrectionCodewordCount(i10);
        char[] cArr = new char[errorCorrectionCodewordCount];
        int length = charSequence.length();
        for (int i11 = 0; i11 < length; i11++) {
            int i12 = errorCorrectionCodewordCount - 1;
            int iCharAt = (charSequence.charAt(i11) + cArr[i12]) % PDF417Common.NUMBER_OF_CODEWORDS;
            while (i12 >= 1) {
                cArr[i12] = (char) ((cArr[i12 - 1] + (929 - ((EC_COEFFICIENTS[i10][i12] * iCharAt) % PDF417Common.NUMBER_OF_CODEWORDS))) % PDF417Common.NUMBER_OF_CODEWORDS);
                i12--;
            }
            cArr[0] = (char) ((929 - ((iCharAt * EC_COEFFICIENTS[i10][0]) % PDF417Common.NUMBER_OF_CODEWORDS)) % PDF417Common.NUMBER_OF_CODEWORDS);
        }
        StringBuilder sb2 = new StringBuilder(errorCorrectionCodewordCount);
        for (int i13 = errorCorrectionCodewordCount - 1; i13 >= 0; i13--) {
            char c10 = cArr[i13];
            if (c10 != 0) {
                cArr[i13] = (char) (929 - c10);
            }
            sb2.append(cArr[i13]);
        }
        return sb2.toString();
    }

    public static int getErrorCorrectionCodewordCount(int i10) {
        if (i10 < 0 || i10 > 8) {
            throw new IllegalArgumentException("Error correction level must be between 0 and 8!");
        }
        return 1 << (i10 + 1);
    }

    public static int getRecommendedMinimumErrorCorrectionLevel(int i10) throws WriterException {
        if (i10 <= 0) {
            throw new IllegalArgumentException("n must be > 0");
        }
        if (i10 <= 40) {
            return 2;
        }
        if (i10 <= 160) {
            return 3;
        }
        if (i10 <= 320) {
            return 4;
        }
        if (i10 <= 863) {
            return 5;
        }
        throw new WriterException("No recommendation possible");
    }
}
