package com.fasterxml.jackson.core;

/* JADX INFO: loaded from: classes3.dex */
public class e {
    protected static final e EMPTY = new e();
    public static final char SEPARATOR = '/';
    protected final String _asString;
    protected volatile e _head;
    protected final int _matchingElementIndex;
    protected final String _matchingPropertyName;
    protected final e _nextSegment;

    public e() {
        this._nextSegment = null;
        this._matchingPropertyName = "";
        this._matchingElementIndex = -1;
        this._asString = "";
    }

    public static e _parseQuotedTail(String str, int i10) {
        int length = str.length();
        StringBuilder sb2 = new StringBuilder(Math.max(16, length));
        if (i10 > 2) {
            sb2.append((CharSequence) str, 1, i10 - 1);
        }
        int i11 = i10 + 1;
        a(sb2, str.charAt(i10));
        while (i11 < length) {
            char cCharAt = str.charAt(i11);
            if (cCharAt == '/') {
                return new e(str, sb2.toString(), _parseTail(str.substring(i11)));
            }
            int i12 = i11 + 1;
            if (cCharAt != '~' || i12 >= length) {
                sb2.append(cCharAt);
                i11 = i12;
            } else {
                i11 += 2;
                a(sb2, str.charAt(i12));
            }
        }
        return new e(str, sb2.toString(), EMPTY);
    }

    public static e _parseTail(String str) {
        int length = str.length();
        int i10 = 1;
        while (i10 < length) {
            char cCharAt = str.charAt(i10);
            if (cCharAt == '/') {
                return new e(str, str.substring(1, i10), _parseTail(str.substring(i10)));
            }
            i10++;
            if (cCharAt == '~' && i10 < length) {
                return _parseQuotedTail(str, i10);
            }
        }
        return new e(str, str.substring(1), EMPTY);
    }

    public static void a(StringBuilder sb2, char c10) {
        if (c10 == '0') {
            c10 = '~';
        } else if (c10 == '1') {
            c10 = '/';
        } else {
            sb2.append('~');
        }
        sb2.append(c10);
    }

    public static void b(StringBuilder sb2, String str) {
        int length = str.length();
        for (int i10 = 0; i10 < length; i10++) {
            char cCharAt = str.charAt(i10);
            if (cCharAt == '/') {
                sb2.append("~1");
            } else if (cCharAt == '~') {
                sb2.append("~0");
            } else {
                sb2.append(cCharAt);
            }
        }
    }

    public static String c(e eVar, String str) {
        if (eVar == null) {
            StringBuilder sb2 = new StringBuilder(str.length() + 1);
            sb2.append('/');
            b(sb2, str);
            return sb2.toString();
        }
        String str2 = eVar._asString;
        StringBuilder sb3 = new StringBuilder(str.length() + 1 + str2.length());
        sb3.append('/');
        b(sb3, str);
        sb3.append(str2);
        return sb3.toString();
    }

    public static e compile(String str) throws IllegalArgumentException {
        if (str == null || str.length() == 0) {
            return EMPTY;
        }
        if (str.charAt(0) == '/') {
            return _parseTail(str);
        }
        throw new IllegalArgumentException("Invalid input: JSON Pointer expression must start with '/': \"" + str + "\"");
    }

    public static final int d(String str) {
        int length = str.length();
        if (length == 0 || length > 10) {
            return -1;
        }
        char cCharAt = str.charAt(0);
        if (cCharAt <= '0') {
            return (length == 1 && cCharAt == '0') ? 0 : -1;
        }
        if (cCharAt > '9') {
            return -1;
        }
        for (int i10 = 1; i10 < length; i10++) {
            char cCharAt2 = str.charAt(i10);
            if (cCharAt2 > '9' || cCharAt2 < '0') {
                return -1;
            }
        }
        if (length != 10 || com.fasterxml.jackson.core.io.g.parseLong(str) <= 2147483647L) {
            return com.fasterxml.jackson.core.io.g.parseInt(str);
        }
        return -1;
    }

    public static e empty() {
        return EMPTY;
    }

    public static e forPath(f fVar, boolean z10) {
        if (fVar == null) {
            return EMPTY;
        }
        if (!fVar.hasPathSegment() && (!z10 || !fVar.inRoot() || !fVar.hasCurrentIndex())) {
            fVar = fVar.getParent();
        }
        e eVar = null;
        while (fVar != null) {
            if (fVar.inObject()) {
                String currentName = fVar.getCurrentName();
                if (currentName == null) {
                    currentName = "";
                }
                eVar = new e(c(eVar, currentName), currentName, eVar);
            } else if (fVar.inArray() || z10) {
                int currentIndex = fVar.getCurrentIndex();
                String strValueOf = String.valueOf(currentIndex);
                eVar = new e(c(eVar, strValueOf), strValueOf, currentIndex, eVar);
            }
            fVar = fVar.getParent();
        }
        return eVar == null ? EMPTY : eVar;
    }

    public static e valueOf(String str) {
        return compile(str);
    }

    public e _constructHead() {
        e eVarLast = last();
        if (eVarLast == this) {
            return EMPTY;
        }
        int length = eVarLast._asString.length();
        e eVar = this._nextSegment;
        String str = this._asString;
        return new e(str.substring(0, str.length() - length), this._matchingPropertyName, this._matchingElementIndex, eVar._constructHead(length, eVarLast));
    }

    public e append(e eVar) {
        e eVar2 = EMPTY;
        if (this == eVar2) {
            return eVar;
        }
        if (eVar == eVar2) {
            return this;
        }
        String strSubstring = this._asString;
        if (strSubstring.endsWith("/")) {
            strSubstring = strSubstring.substring(0, strSubstring.length() - 1);
        }
        return compile(strSubstring + eVar._asString);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && (obj instanceof e)) {
            return this._asString.equals(((e) obj)._asString);
        }
        return false;
    }

    public int getMatchingIndex() {
        return this._matchingElementIndex;
    }

    public String getMatchingProperty() {
        return this._matchingPropertyName;
    }

    public int hashCode() {
        return this._asString.hashCode();
    }

    public e head() {
        e eVar_constructHead = this._head;
        if (eVar_constructHead == null) {
            if (this != EMPTY) {
                eVar_constructHead = _constructHead();
            }
            this._head = eVar_constructHead;
        }
        return eVar_constructHead;
    }

    public e last() {
        if (this == EMPTY) {
            return null;
        }
        e eVar = this;
        while (true) {
            e eVar2 = eVar._nextSegment;
            if (eVar2 == EMPTY) {
                return eVar;
            }
            eVar = eVar2;
        }
    }

    public e matchElement(int i10) {
        if (i10 != this._matchingElementIndex || i10 < 0) {
            return null;
        }
        return this._nextSegment;
    }

    public e matchProperty(String str) {
        if (this._nextSegment == null || !this._matchingPropertyName.equals(str)) {
            return null;
        }
        return this._nextSegment;
    }

    public boolean matches() {
        return this._nextSegment == null;
    }

    public boolean matchesElement(int i10) {
        return i10 == this._matchingElementIndex && i10 >= 0;
    }

    public boolean matchesProperty(String str) {
        return this._nextSegment != null && this._matchingPropertyName.equals(str);
    }

    public boolean mayMatchElement() {
        return this._matchingElementIndex >= 0;
    }

    public boolean mayMatchProperty() {
        return this._matchingPropertyName != null;
    }

    public e tail() {
        return this._nextSegment;
    }

    public String toString() {
        return this._asString;
    }

    public e(String str, String str2, e eVar) {
        this._asString = str;
        this._nextSegment = eVar;
        this._matchingPropertyName = str2;
        this._matchingElementIndex = d(str2);
    }

    public e _constructHead(int i10, e eVar) {
        if (this == eVar) {
            return EMPTY;
        }
        e eVar2 = this._nextSegment;
        String str = this._asString;
        return new e(str.substring(0, str.length() - i10), this._matchingPropertyName, this._matchingElementIndex, eVar2._constructHead(i10, eVar));
    }

    public e(String str, String str2, int i10, e eVar) {
        this._asString = str;
        this._nextSegment = eVar;
        this._matchingPropertyName = str2;
        this._matchingElementIndex = i10;
    }
}
