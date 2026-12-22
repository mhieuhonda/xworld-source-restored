package com.google.zxing.oned.rss.expanded.decoders;

import com.google.zxing.NotFoundException;
import com.sensorsdata.analytics.android.sdk.data.adapter.DbParams;
import java.util.HashMap;
import java.util.Map;
import kh.a;

/* JADX INFO: loaded from: classes5.dex */
final class FieldParser {
    private static final Map<String, DataLength> FOUR_DIGIT_DATA_LENGTH;
    private static final Map<String, DataLength> THREE_DIGIT_DATA_LENGTH;
    private static final Map<String, DataLength> THREE_DIGIT_PLUS_DIGIT_DATA_LENGTH;
    private static final Map<String, DataLength> TWO_DIGIT_DATA_LENGTH;

    public static final class DataLength {
        final int length;
        final boolean variable;

        private DataLength(boolean z10, int i10) {
            this.variable = z10;
            this.length = i10;
        }

        public static DataLength fixed(int i10) {
            return new DataLength(false, i10);
        }

        public static DataLength variable(int i10) {
            return new DataLength(true, i10);
        }
    }

    static {
        HashMap map = new HashMap();
        TWO_DIGIT_DATA_LENGTH = map;
        map.put("00", DataLength.fixed(18));
        map.put("01", DataLength.fixed(14));
        map.put("02", DataLength.fixed(14));
        map.put("10", DataLength.variable(20));
        map.put("11", DataLength.fixed(6));
        map.put("12", DataLength.fixed(6));
        map.put(DbParams.GZIP_TRANSPORT_ENCRYPT, DataLength.fixed(6));
        map.put("15", DataLength.fixed(6));
        map.put("17", DataLength.fixed(6));
        map.put("20", DataLength.fixed(2));
        map.put("21", DataLength.variable(20));
        map.put("22", DataLength.variable(29));
        map.put("30", DataLength.variable(8));
        map.put("37", DataLength.variable(8));
        for (int i10 = 90; i10 <= 99; i10++) {
            TWO_DIGIT_DATA_LENGTH.put(String.valueOf(i10), DataLength.variable(30));
        }
        HashMap map2 = new HashMap();
        THREE_DIGIT_DATA_LENGTH = map2;
        map2.put("240", DataLength.variable(30));
        map2.put("241", DataLength.variable(30));
        map2.put("242", DataLength.variable(6));
        map2.put("250", DataLength.variable(30));
        map2.put("251", DataLength.variable(30));
        map2.put("253", DataLength.variable(17));
        map2.put("254", DataLength.variable(20));
        map2.put("400", DataLength.variable(30));
        map2.put("401", DataLength.variable(30));
        map2.put("402", DataLength.fixed(17));
        map2.put("403", DataLength.variable(30));
        map2.put("410", DataLength.fixed(13));
        map2.put("411", DataLength.fixed(13));
        map2.put("412", DataLength.fixed(13));
        map2.put("413", DataLength.fixed(13));
        map2.put("414", DataLength.fixed(13));
        map2.put("420", DataLength.variable(20));
        map2.put("421", DataLength.variable(15));
        map2.put("422", DataLength.fixed(3));
        map2.put("423", DataLength.variable(15));
        map2.put("424", DataLength.fixed(3));
        map2.put("425", DataLength.fixed(3));
        map2.put("426", DataLength.fixed(3));
        THREE_DIGIT_PLUS_DIGIT_DATA_LENGTH = new HashMap();
        for (int i11 = 310; i11 <= 316; i11++) {
            THREE_DIGIT_PLUS_DIGIT_DATA_LENGTH.put(String.valueOf(i11), DataLength.fixed(6));
        }
        for (int i12 = a.DilithiumPolyT1PackedBytes; i12 <= 336; i12++) {
            THREE_DIGIT_PLUS_DIGIT_DATA_LENGTH.put(String.valueOf(i12), DataLength.fixed(6));
        }
        for (int i13 = 340; i13 <= 357; i13++) {
            THREE_DIGIT_PLUS_DIGIT_DATA_LENGTH.put(String.valueOf(i13), DataLength.fixed(6));
        }
        for (int i14 = 360; i14 <= 369; i14++) {
            THREE_DIGIT_PLUS_DIGIT_DATA_LENGTH.put(String.valueOf(i14), DataLength.fixed(6));
        }
        Map<String, DataLength> map3 = THREE_DIGIT_PLUS_DIGIT_DATA_LENGTH;
        map3.put("390", DataLength.variable(15));
        map3.put("391", DataLength.variable(18));
        map3.put("392", DataLength.variable(15));
        map3.put("393", DataLength.variable(18));
        map3.put("703", DataLength.variable(30));
        HashMap map4 = new HashMap();
        FOUR_DIGIT_DATA_LENGTH = map4;
        map4.put("7001", DataLength.fixed(13));
        map4.put("7002", DataLength.variable(30));
        map4.put("7003", DataLength.fixed(10));
        map4.put("8001", DataLength.fixed(14));
        map4.put("8002", DataLength.variable(20));
        map4.put("8003", DataLength.variable(30));
        map4.put("8004", DataLength.variable(30));
        map4.put("8005", DataLength.fixed(6));
        map4.put("8006", DataLength.fixed(18));
        map4.put("8007", DataLength.variable(30));
        map4.put("8008", DataLength.variable(12));
        map4.put("8018", DataLength.fixed(18));
        map4.put("8020", DataLength.variable(25));
        map4.put("8100", DataLength.fixed(6));
        map4.put("8101", DataLength.fixed(10));
        map4.put("8102", DataLength.fixed(2));
        map4.put("8110", DataLength.variable(70));
        map4.put("8200", DataLength.variable(70));
    }

    private FieldParser() {
    }

    public static String parseFieldsInGeneralPurpose(String str) throws NotFoundException {
        if (str.isEmpty()) {
            return null;
        }
        if (str.length() < 2) {
            throw NotFoundException.getNotFoundInstance();
        }
        DataLength dataLength = TWO_DIGIT_DATA_LENGTH.get(str.substring(0, 2));
        if (dataLength != null) {
            return dataLength.variable ? processVariableAI(2, dataLength.length, str) : processFixedAI(2, dataLength.length, str);
        }
        if (str.length() < 3) {
            throw NotFoundException.getNotFoundInstance();
        }
        String strSubstring = str.substring(0, 3);
        DataLength dataLength2 = THREE_DIGIT_DATA_LENGTH.get(strSubstring);
        if (dataLength2 != null) {
            return dataLength2.variable ? processVariableAI(3, dataLength2.length, str) : processFixedAI(3, dataLength2.length, str);
        }
        if (str.length() < 4) {
            throw NotFoundException.getNotFoundInstance();
        }
        DataLength dataLength3 = THREE_DIGIT_PLUS_DIGIT_DATA_LENGTH.get(strSubstring);
        if (dataLength3 != null) {
            return dataLength3.variable ? processVariableAI(4, dataLength3.length, str) : processFixedAI(4, dataLength3.length, str);
        }
        DataLength dataLength4 = FOUR_DIGIT_DATA_LENGTH.get(str.substring(0, 4));
        if (dataLength4 != null) {
            return dataLength4.variable ? processVariableAI(4, dataLength4.length, str) : processFixedAI(4, dataLength4.length, str);
        }
        throw NotFoundException.getNotFoundInstance();
    }

    private static String processFixedAI(int i10, int i11, String str) throws NotFoundException {
        if (str.length() < i10) {
            throw NotFoundException.getNotFoundInstance();
        }
        String strSubstring = str.substring(0, i10);
        int i12 = i11 + i10;
        if (str.length() < i12) {
            throw NotFoundException.getNotFoundInstance();
        }
        String strSubstring2 = str.substring(i10, i12);
        String str2 = '(' + strSubstring + ')' + strSubstring2;
        String fieldsInGeneralPurpose = parseFieldsInGeneralPurpose(str.substring(i12));
        if (fieldsInGeneralPurpose == null) {
            return str2;
        }
        return str2 + fieldsInGeneralPurpose;
    }

    private static String processVariableAI(int i10, int i11, String str) throws NotFoundException {
        String strSubstring = str.substring(0, i10);
        int iMin = Math.min(str.length(), i11 + i10);
        String strSubstring2 = str.substring(i10, iMin);
        String str2 = '(' + strSubstring + ')' + strSubstring2;
        String fieldsInGeneralPurpose = parseFieldsInGeneralPurpose(str.substring(iMin));
        if (fieldsInGeneralPurpose == null) {
            return str2;
        }
        return str2 + fieldsInGeneralPurpose;
    }
}
