package net.zetetic.database.sqlcipher;

import android.database.Cursor;
import android.database.DatabaseUtils;
import android.os.CancellationSignal;
import android.text.TextUtils;
import android.util.Log;
import java.util.Map;
import java.util.Set;
import java.util.regex.Pattern;
import net.zetetic.database.sqlcipher.SQLiteDatabase;
import org.apache.http.message.r;

/* JADX INFO: loaded from: classes7.dex */
public class SQLiteQueryBuilder {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Pattern f33897g = Pattern.compile("\\s*\\d+\\s*(,\\s*\\d+\\s*)?");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Map f33898a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f33899b = "";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public StringBuilder f33900c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f33901d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public SQLiteDatabase.CursorFactory f33902e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f33903f;

    public static void a(StringBuilder sb2, String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        sb2.append(str);
        sb2.append(str2);
    }

    public static void appendColumns(StringBuilder sb2, String[] strArr) {
        int length = strArr.length;
        for (int i10 = 0; i10 < length; i10++) {
            String str = strArr[i10];
            if (str != null) {
                if (i10 > 0) {
                    sb2.append(", ");
                }
                sb2.append(str);
            }
        }
        sb2.append(r.SP);
    }

    public static String buildQueryString(boolean z10, String str, String[] strArr, String str2, String str3, String str4, String str5, String str6) {
        if (TextUtils.isEmpty(str3) && !TextUtils.isEmpty(str4)) {
            throw new IllegalArgumentException("HAVING clauses are only permitted when using a groupBy clause");
        }
        if (!TextUtils.isEmpty(str6) && !f33897g.matcher(str6).matches()) {
            throw new IllegalArgumentException("invalid LIMIT clauses:" + str6);
        }
        StringBuilder sb2 = new StringBuilder(120);
        sb2.append("SELECT ");
        if (z10) {
            sb2.append("DISTINCT ");
        }
        if (strArr == null || strArr.length == 0) {
            sb2.append("* ");
        } else {
            appendColumns(sb2, strArr);
        }
        sb2.append("FROM ");
        sb2.append(str);
        a(sb2, " WHERE ", str2);
        a(sb2, " GROUP BY ", str3);
        a(sb2, " HAVING ", str4);
        a(sb2, " ORDER BY ", str5);
        a(sb2, " LIMIT ", str6);
        return sb2.toString();
    }

    public void appendWhere(CharSequence charSequence) {
        if (this.f33900c == null) {
            this.f33900c = new StringBuilder(charSequence.length() + 16);
        }
        if (this.f33900c.length() == 0) {
            this.f33900c.append('(');
        }
        this.f33900c.append(charSequence);
    }

    public void appendWhereEscapeString(String str) {
        if (this.f33900c == null) {
            this.f33900c = new StringBuilder(str.length() + 16);
        }
        if (this.f33900c.length() == 0) {
            this.f33900c.append('(');
        }
        DatabaseUtils.appendEscapedSQLString(this.f33900c, str);
    }

    public final String[] b(String[] strArr) {
        int i10 = 0;
        if (strArr == null || strArr.length <= 0) {
            Map map = this.f33898a;
            if (map == null) {
                return null;
            }
            Set<Map.Entry> setEntrySet = map.entrySet();
            String[] strArr2 = new String[setEntrySet.size()];
            for (Map.Entry entry : setEntrySet) {
                if (!((String) entry.getKey()).equals("_count")) {
                    strArr2[i10] = (String) entry.getValue();
                    i10++;
                }
            }
            return strArr2;
        }
        if (this.f33898a == null) {
            return strArr;
        }
        String[] strArr3 = new String[strArr.length];
        int length = strArr.length;
        while (i10 < length) {
            String str = strArr[i10];
            String str2 = (String) this.f33898a.get(str);
            if (str2 != null) {
                strArr3[i10] = str2;
            } else {
                if (this.f33903f || !(str.contains(" AS ") || str.contains(" as "))) {
                    throw new IllegalArgumentException("Invalid column " + strArr[i10]);
                }
                strArr3[i10] = str;
            }
            i10++;
        }
        return strArr3;
    }

    public String buildQuery(String[] strArr, String str, String str2, String str3, String str4, String str5) {
        String[] strArrB = b(strArr);
        StringBuilder sb2 = new StringBuilder();
        StringBuilder sb3 = this.f33900c;
        boolean z10 = sb3 != null && sb3.length() > 0;
        if (z10) {
            sb2.append(this.f33900c.toString());
            sb2.append(')');
        }
        if (str != null && str.length() > 0) {
            if (z10) {
                sb2.append(" AND ");
            }
            sb2.append('(');
            sb2.append(str);
            sb2.append(')');
        }
        return buildQueryString(this.f33901d, this.f33899b, strArrB, sb2.toString(), str2, str3, str4, str5);
    }

    public String buildUnionQuery(String[] strArr, String str, String str2) {
        StringBuilder sb2 = new StringBuilder(128);
        int length = strArr.length;
        String str3 = this.f33901d ? " UNION " : " UNION ALL ";
        for (int i10 = 0; i10 < length; i10++) {
            if (i10 > 0) {
                sb2.append(str3);
            }
            sb2.append(strArr[i10]);
        }
        a(sb2, " ORDER BY ", str);
        a(sb2, " LIMIT ", str2);
        return sb2.toString();
    }

    public String buildUnionSubQuery(String str, String[] strArr, Set<String> set, int i10, String str2, String str3, String str4, String str5) {
        int length = strArr.length;
        String[] strArr2 = new String[length];
        for (int i11 = 0; i11 < length; i11++) {
            String str6 = strArr[i11];
            if (str6.equals(str)) {
                strArr2[i11] = "'" + str2 + "' AS " + str;
            } else if (i11 <= i10 || set.contains(str6)) {
                strArr2[i11] = str6;
            } else {
                strArr2[i11] = "NULL AS " + str6;
            }
        }
        return buildQuery(strArr2, str3, str4, str5, null, null);
    }

    public String getTables() {
        return this.f33899b;
    }

    public Cursor query(SQLiteDatabase sQLiteDatabase, String[] strArr, String str, String[] strArr2, String str2, String str3, String str4) {
        return query(sQLiteDatabase, strArr, str, strArr2, str2, str3, str4, null, null);
    }

    public void setCursorFactory(SQLiteDatabase.CursorFactory cursorFactory) {
        this.f33902e = cursorFactory;
    }

    public void setDistinct(boolean z10) {
        this.f33901d = z10;
    }

    public void setProjectionMap(Map<String, String> map) {
        this.f33898a = map;
    }

    public void setStrict(boolean z10) {
        this.f33903f = z10;
    }

    public void setTables(String str) {
        this.f33899b = str;
    }

    public Cursor query(SQLiteDatabase sQLiteDatabase, String[] strArr, String str, String[] strArr2, String str2, String str3, String str4, String str5) {
        return query(sQLiteDatabase, strArr, str, strArr2, str2, str3, str4, str5, null);
    }

    public Cursor query(SQLiteDatabase sQLiteDatabase, String[] strArr, String str, String[] strArr2, String str2, String str3, String str4, String str5, CancellationSignal cancellationSignal) {
        CancellationSignal cancellationSignal2;
        if (this.f33899b == null) {
            return null;
        }
        if (!this.f33903f || str == null || str.length() <= 0) {
            cancellationSignal2 = cancellationSignal;
        } else {
            cancellationSignal2 = cancellationSignal;
            sQLiteDatabase.validateSql(buildQuery(strArr, "(" + str + ")", str2, str3, str4, str5), cancellationSignal2);
        }
        String strBuildQuery = buildQuery(strArr, str, str2, str3, str4, str5);
        Log.isLoggable("SQLiteQueryBuilder", 3);
        return sQLiteDatabase.rawQueryWithFactory(this.f33902e, strBuildQuery, strArr2, SQLiteDatabase.findEditTable(this.f33899b), cancellationSignal2);
    }

    @Deprecated
    public String buildUnionSubQuery(String str, String[] strArr, Set<String> set, int i10, String str2, String str3, String[] strArr2, String str4, String str5) {
        return buildUnionSubQuery(str, strArr, set, i10, str2, str3, str4, str5);
    }

    @Deprecated
    public String buildQuery(String[] strArr, String str, String[] strArr2, String str2, String str3, String str4, String str5) {
        return buildQuery(strArr, str, str2, str3, str4, str5);
    }
}
