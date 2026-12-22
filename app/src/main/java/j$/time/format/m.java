package j$.time.format;

import java.text.ParsePosition;
import kotlin.jvm.internal.CharCompanionObject;

/* JADX INFO: loaded from: classes2.dex */
public class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f28828a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f28829b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final char f28830c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public m f28831d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public m f28832e;

    public boolean b(char c10, char c11) {
        return c10 == c11;
    }

    public m(String str, String str2, m mVar) {
        this.f28828a = str;
        this.f28829b = str2;
        this.f28831d = mVar;
        if (str.isEmpty()) {
            this.f28830c = CharCompanionObject.MAX_VALUE;
        } else {
            this.f28830c = this.f28828a.charAt(0);
        }
    }

    public final String c(CharSequence charSequence, ParsePosition parsePosition) {
        int index = parsePosition.getIndex();
        int length = charSequence.length();
        if (!e(charSequence, index, length)) {
            return null;
        }
        int length2 = this.f28828a.length() + index;
        m mVar = this.f28831d;
        if (mVar != null && length2 != length) {
            while (true) {
                if (b(mVar.f28830c, charSequence.charAt(length2))) {
                    parsePosition.setIndex(length2);
                    String strC = mVar.c(charSequence, parsePosition);
                    if (strC != null) {
                        return strC;
                    }
                } else {
                    mVar = mVar.f28832e;
                    if (mVar == null) {
                        break;
                    }
                }
            }
        }
        parsePosition.setIndex(length2);
        return this.f28829b;
    }

    public m d(String str, String str2, m mVar) {
        return new m(str, str2, mVar);
    }

    public boolean e(CharSequence charSequence, int i10, int i11) {
        if (charSequence instanceof String) {
            return ((String) charSequence).startsWith(this.f28828a, i10);
        }
        int length = this.f28828a.length();
        if (length > i11 - i10) {
            return false;
        }
        int i12 = 0;
        while (true) {
            int i13 = length - 1;
            if (length <= 0) {
                return true;
            }
            int i14 = i12 + 1;
            int i15 = i10 + 1;
            if (!b(this.f28828a.charAt(i12), charSequence.charAt(i10))) {
                return false;
            }
            i10 = i15;
            length = i13;
            i12 = i14;
        }
    }

    public final boolean a(String str, String str2) {
        int i10 = 0;
        while (i10 < str.length() && i10 < this.f28828a.length() && b(str.charAt(i10), this.f28828a.charAt(i10))) {
            i10++;
        }
        if (i10 == this.f28828a.length()) {
            if (i10 < str.length()) {
                String strSubstring = str.substring(i10);
                for (m mVar = this.f28831d; mVar != null; mVar = mVar.f28832e) {
                    if (b(mVar.f28830c, strSubstring.charAt(0))) {
                        return mVar.a(strSubstring, str2);
                    }
                }
                m mVarD = d(strSubstring, str2, null);
                mVarD.f28832e = this.f28831d;
                this.f28831d = mVarD;
                return true;
            }
            this.f28829b = str2;
            return true;
        }
        m mVarD2 = d(this.f28828a.substring(i10), this.f28829b, this.f28831d);
        this.f28828a = str.substring(0, i10);
        this.f28831d = mVarD2;
        if (i10 < str.length()) {
            this.f28831d.f28832e = d(str.substring(i10), str2, null);
            this.f28829b = null;
            return true;
        }
        this.f28829b = str2;
        return true;
    }
}
