package org.apache.commons.sudcompress.compressors.gzip;

import java.util.LinkedHashMap;
import java.util.Locale;
import w.b;

/* JADX INFO: loaded from: classes7.dex */
public class GzipUtils {
    private static final b fileNameUtil;

    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(".tgz", ".tar");
        linkedHashMap.put(".taz", ".tar");
        linkedHashMap.put(".svgz", ".svg");
        linkedHashMap.put(".cpgz", ".cpio");
        linkedHashMap.put(".wmz", ".wmf");
        linkedHashMap.put(".emz", ".emf");
        linkedHashMap.put(".gz", "");
        linkedHashMap.put(".z", "");
        linkedHashMap.put("-gz", "");
        linkedHashMap.put("-z", "");
        linkedHashMap.put("_z", "");
        fileNameUtil = new b(linkedHashMap);
    }

    private GzipUtils() {
    }

    public static String getCompressedFilename(String str) {
        b bVar = fileNameUtil;
        bVar.getClass();
        String lowerCase = str.toLowerCase(Locale.ENGLISH);
        int length = lowerCase.length();
        for (int i10 = bVar.Sudtry; i10 <= bVar.Sudnew && i10 < length; i10++) {
            int i11 = length - i10;
            String str2 = (String) bVar.f47230Suddo.get(lowerCase.substring(i11));
            if (str2 != null) {
                return str.substring(0, i11) + str2;
            }
        }
        return str + bVar.Sudbyte;
    }

    public static String getUncompressedFilename(String str) {
        b bVar = fileNameUtil;
        bVar.getClass();
        String lowerCase = str.toLowerCase(Locale.ENGLISH);
        int length = lowerCase.length();
        for (int i10 = bVar.Sudint; i10 <= bVar.Sudfor && i10 < length; i10++) {
            int i11 = length - i10;
            String str2 = (String) bVar.f47231Sudif.get(lowerCase.substring(i11));
            if (str2 != null) {
                return str.substring(0, i11) + str2;
            }
        }
        return str;
    }

    public static boolean isCompressedFilename(String str) {
        b bVar = fileNameUtil;
        bVar.getClass();
        String lowerCase = str.toLowerCase(Locale.ENGLISH);
        int length = lowerCase.length();
        for (int i10 = bVar.Sudint; i10 <= bVar.Sudfor && i10 < length; i10++) {
            if (bVar.f47231Sudif.containsKey(lowerCase.substring(length - i10))) {
                return true;
            }
        }
        return false;
    }
}
