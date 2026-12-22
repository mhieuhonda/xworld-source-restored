package h0;

import java.lang.Character;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public abstract class j {
    public static String Suddo(String str) {
        Character.UnicodeBlock unicodeBlockOf;
        char[] charArray = str.toCharArray();
        char[] cArrCopyOf = charArray.length <= 255 ? charArray : Arrays.copyOf(charArray, 255);
        if (charArray.length > 255) {
            for (int i10 = 252; i10 < 255; i10++) {
                cArrCopyOf[i10] = he.e.EXTENSION_SEPARATOR;
            }
        }
        StringBuilder sb2 = new StringBuilder();
        for (char c10 : cArrCopyOf) {
            if (Character.isISOControl(c10) || (unicodeBlockOf = Character.UnicodeBlock.of(c10)) == null || unicodeBlockOf == Character.UnicodeBlock.SPECIALS) {
                sb2.append('?');
            } else {
                sb2.append(c10);
            }
        }
        return sb2.toString();
    }
}
