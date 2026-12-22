package org.apache.http.message;

import java.util.BitSet;
import org.apache.http.util.CharArrayBuffer;

/* JADX INFO: loaded from: classes7.dex */
public class r {
    public static final char CR = '\r';
    public static final char DQUOTE = '\"';
    public static final char ESCAPE = '\\';
    public static final char HT = '\t';
    public static final r INSTANCE = new r();
    public static final char LF = '\n';
    public static final char SP = ' ';

    public static BitSet INIT_BITSET(int... iArr) {
        BitSet bitSet = new BitSet();
        for (int i10 : iArr) {
            bitSet.set(i10);
        }
        return bitSet;
    }

    public static boolean isWhitespace(char c10) {
        return c10 == ' ' || c10 == '\t' || c10 == '\r' || c10 == '\n';
    }

    public void copyContent(CharArrayBuffer charArrayBuffer, q qVar, BitSet bitSet, StringBuilder sb2) {
        int pos = qVar.getPos();
        int upperBound = qVar.getUpperBound();
        for (int pos2 = qVar.getPos(); pos2 < upperBound; pos2++) {
            char cCharAt = charArrayBuffer.charAt(pos2);
            if ((bitSet != null && bitSet.get(cCharAt)) || isWhitespace(cCharAt)) {
                break;
            }
            pos++;
            sb2.append(cCharAt);
        }
        qVar.updatePos(pos);
    }

    public void copyQuotedContent(CharArrayBuffer charArrayBuffer, q qVar, StringBuilder sb2) {
        if (qVar.atEnd()) {
            return;
        }
        int pos = qVar.getPos();
        int pos2 = qVar.getPos();
        int upperBound = qVar.getUpperBound();
        if (charArrayBuffer.charAt(pos) != '\"') {
            return;
        }
        int i10 = pos + 1;
        int i11 = pos2 + 1;
        boolean z10 = false;
        while (true) {
            if (i11 >= upperBound) {
                break;
            }
            char cCharAt = charArrayBuffer.charAt(i11);
            if (z10) {
                if (cCharAt != '\"' && cCharAt != '\\') {
                    sb2.append('\\');
                }
                sb2.append(cCharAt);
                z10 = false;
            } else if (cCharAt == '\"') {
                i10++;
                break;
            } else if (cCharAt == '\\') {
                z10 = true;
            } else if (cCharAt != '\r' && cCharAt != '\n') {
                sb2.append(cCharAt);
            }
            i11++;
            i10++;
        }
        qVar.updatePos(i10);
    }

    public void copyUnquotedContent(CharArrayBuffer charArrayBuffer, q qVar, BitSet bitSet, StringBuilder sb2) {
        int pos = qVar.getPos();
        int upperBound = qVar.getUpperBound();
        for (int pos2 = qVar.getPos(); pos2 < upperBound; pos2++) {
            char cCharAt = charArrayBuffer.charAt(pos2);
            if ((bitSet != null && bitSet.get(cCharAt)) || isWhitespace(cCharAt) || cCharAt == '\"') {
                break;
            }
            pos++;
            sb2.append(cCharAt);
        }
        qVar.updatePos(pos);
    }

    public String parseToken(CharArrayBuffer charArrayBuffer, q qVar, BitSet bitSet) {
        StringBuilder sb2 = new StringBuilder();
        loop0: while (true) {
            boolean z10 = false;
            while (!qVar.atEnd()) {
                char cCharAt = charArrayBuffer.charAt(qVar.getPos());
                if (bitSet != null && bitSet.get(cCharAt)) {
                    break loop0;
                }
                if (isWhitespace(cCharAt)) {
                    skipWhiteSpace(charArrayBuffer, qVar);
                    z10 = true;
                } else {
                    if (z10 && sb2.length() > 0) {
                        sb2.append(SP);
                    }
                    copyContent(charArrayBuffer, qVar, bitSet, sb2);
                }
            }
            break loop0;
        }
        return sb2.toString();
    }

    public String parseValue(CharArrayBuffer charArrayBuffer, q qVar, BitSet bitSet) {
        StringBuilder sb2 = new StringBuilder();
        loop0: while (true) {
            boolean z10 = false;
            while (!qVar.atEnd()) {
                char cCharAt = charArrayBuffer.charAt(qVar.getPos());
                if (bitSet != null && bitSet.get(cCharAt)) {
                    break loop0;
                }
                if (isWhitespace(cCharAt)) {
                    skipWhiteSpace(charArrayBuffer, qVar);
                    z10 = true;
                } else if (cCharAt == '\"') {
                    if (z10 && sb2.length() > 0) {
                        sb2.append(SP);
                    }
                    copyQuotedContent(charArrayBuffer, qVar, sb2);
                } else {
                    if (z10 && sb2.length() > 0) {
                        sb2.append(SP);
                    }
                    copyUnquotedContent(charArrayBuffer, qVar, bitSet, sb2);
                }
            }
            break loop0;
        }
        return sb2.toString();
    }

    public void skipWhiteSpace(CharArrayBuffer charArrayBuffer, q qVar) {
        int pos = qVar.getPos();
        int upperBound = qVar.getUpperBound();
        for (int pos2 = qVar.getPos(); pos2 < upperBound && isWhitespace(charArrayBuffer.charAt(pos2)); pos2++) {
            pos++;
        }
        qVar.updatePos(pos);
    }
}
