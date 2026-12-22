package f6;

import android.content.Context;
import android.database.sqlite.SQLiteException;
import android.util.Log;
import android.util.Pair;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.z;
import net.zetetic.database.sqlcipher.SQLiteDatabaseConfiguration;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public interface f extends Closeable {

    public static abstract class a {

        @NotNull
        public static final C0360a Companion = new C0360a(null);
        public final int version;

        /* JADX INFO: renamed from: f6.f$a$a, reason: collision with other inner class name */
        public static final class C0360a {
            public /* synthetic */ C0360a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public C0360a() {
            }
        }

        public a(int i10) {
            this.version = i10;
        }

        public final void a(String str) {
            if (z.equals(str, SQLiteDatabaseConfiguration.MEMORY_DB_PATH, true)) {
                return;
            }
            int length = str.length() - 1;
            int i10 = 0;
            boolean z10 = false;
            while (i10 <= length) {
                boolean z11 = Intrinsics.compare((int) str.charAt(!z10 ? i10 : length), 32) <= 0;
                if (z10) {
                    if (!z11) {
                        break;
                    } else {
                        length--;
                    }
                } else if (z11) {
                    i10++;
                } else {
                    z10 = true;
                }
            }
            if (str.subSequence(i10, length + 1).toString().length() == 0) {
                return;
            }
            Log.w("SupportSQLite", "deleting the database file: " + str);
            try {
                f6.b.deleteDatabase(new File(str));
            } catch (Exception e10) {
                Log.w("SupportSQLite", "delete failed: ", e10);
            }
        }

        public void onConfigure(@NotNull e db2) {
            Intrinsics.checkNotNullParameter(db2, "db");
        }

        public void onCorruption(@NotNull e db2) {
            Intrinsics.checkNotNullParameter(db2, "db");
            Log.e("SupportSQLite", "Corruption reported by sqlite on database: " + db2 + ".path");
            if (!db2.isOpen()) {
                String path = db2.getPath();
                if (path != null) {
                    a(path);
                    return;
                }
                return;
            }
            List<Pair<String, String>> attachedDbs = null;
            try {
                try {
                    attachedDbs = db2.getAttachedDbs();
                } catch (SQLiteException unused) {
                }
                try {
                    db2.close();
                } catch (IOException unused2) {
                }
                if (attachedDbs != null) {
                    return;
                }
            } finally {
                if (attachedDbs != null) {
                    Iterator<T> it = attachedDbs.iterator();
                    while (it.hasNext()) {
                        Object obj = ((Pair) it.next()).second;
                        Intrinsics.checkNotNullExpressionValue(obj, "p.second");
                        a((String) obj);
                    }
                } else {
                    String path2 = db2.getPath();
                    if (path2 != null) {
                        a(path2);
                    }
                }
            }
        }

        public abstract void onCreate(@NotNull e eVar);

        public void onDowngrade(@NotNull e db2, int i10, int i11) {
            Intrinsics.checkNotNullParameter(db2, "db");
            throw new SQLiteException("Can't downgrade database from version " + i10 + " to " + i11);
        }

        public void onOpen(@NotNull e db2) {
            Intrinsics.checkNotNullParameter(db2, "db");
        }

        public abstract void onUpgrade(@NotNull e eVar, int i10, int i11);
    }

    public interface c {
        @NotNull
        f create(@NotNull b bVar);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    void close();

    String getDatabaseName();

    @NotNull
    e getReadableDatabase();

    @NotNull
    e getWritableDatabase();

    void setWriteAheadLoggingEnabled(boolean z10);

    public static final class b {

        @NotNull
        public static final C0361b Companion = new C0361b(null);
        public final boolean allowDataLossOnRecovery;

        @NotNull
        public final a callback;

        @NotNull
        public final Context context;
        public final String name;
        public final boolean useNoBackupDirectory;

        public static class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final Context f24672a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public String f24673b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public a f24674c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public boolean f24675d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public boolean f24676e;

            public a(@NotNull Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
                this.f24672a = context;
            }

            @NotNull
            public a allowDataLossOnRecovery(boolean z10) {
                this.f24676e = z10;
                return this;
            }

            @NotNull
            public b build() {
                String str;
                a aVar = this.f24674c;
                if (aVar == null) {
                    throw new IllegalArgumentException("Must set a callback to create the configuration.");
                }
                if (this.f24675d && ((str = this.f24673b) == null || str.length() == 0)) {
                    throw new IllegalArgumentException("Must set a non-null database name to a configuration that uses the no backup directory.");
                }
                return new b(this.f24672a, this.f24673b, aVar, this.f24675d, this.f24676e);
            }

            @NotNull
            public a callback(@NotNull a callback) {
                Intrinsics.checkNotNullParameter(callback, "callback");
                this.f24674c = callback;
                return this;
            }

            @NotNull
            public a name(String str) {
                this.f24673b = str;
                return this;
            }

            @NotNull
            public a noBackupDirectory(boolean z10) {
                this.f24675d = z10;
                return this;
            }
        }

        /* JADX INFO: renamed from: f6.f$b$b, reason: collision with other inner class name */
        public static final class C0361b {
            public /* synthetic */ C0361b(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @NotNull
            public final a builder(@NotNull Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return new a(context);
            }

            public C0361b() {
            }
        }

        public b(@NotNull Context context, String str, @NotNull a callback, boolean z10, boolean z11) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(callback, "callback");
            this.context = context;
            this.name = str;
            this.callback = callback;
            this.useNoBackupDirectory = z10;
            this.allowDataLossOnRecovery = z11;
        }

        @NotNull
        public static final a builder(@NotNull Context context) {
            return Companion.builder(context);
        }

        public /* synthetic */ b(Context context, String str, a aVar, boolean z10, boolean z11, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(context, str, aVar, (i10 & 8) != 0 ? false : z10, (i10 & 16) != 0 ? false : z11);
        }
    }
}
