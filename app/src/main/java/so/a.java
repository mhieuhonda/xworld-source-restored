package so;

import android.os.Build;
import android.util.Log;
import he.e;
import j$.util.DesugarCollections;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.io.Writer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Unit;
import kotlin.collections.f0;
import kotlin.collections.p0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.e0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public abstract class a {

    @NotNull
    public static final b Forest = new b(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ArrayList f45801a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile c[] f45802b = new c[0];

    /* JADX INFO: renamed from: so.a$a, reason: collision with other inner class name */
    public static class C0663a extends c {
        private static final int MAX_LOG_LENGTH = 4000;
        private static final int MAX_TAG_LENGTH = 23;

        @NotNull
        private final List<String> fqcnIgnore = f0.listOf((Object[]) new String[]{a.class.getName(), b.class.getName(), c.class.getName(), C0663a.class.getName()});

        @NotNull
        public static final C0664a Companion = new C0664a(null);
        private static final Pattern ANONYMOUS_CLASS = Pattern.compile("(\\$\\d+)+$");

        /* JADX INFO: renamed from: so.a$a$a, reason: collision with other inner class name */
        public static final class C0664a {
            public /* synthetic */ C0664a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public C0664a() {
            }
        }

        public String createStackElementTag(@NotNull StackTraceElement element) {
            Intrinsics.checkNotNullParameter(element, "element");
            String className = element.getClassName();
            Intrinsics.checkNotNullExpressionValue(className, "element.className");
            String strSubstringAfterLast$default = e0.substringAfterLast$default(className, e.EXTENSION_SEPARATOR, (String) null, 2, (Object) null);
            Matcher matcher = ANONYMOUS_CLASS.matcher(strSubstringAfterLast$default);
            if (matcher.find()) {
                strSubstringAfterLast$default = matcher.replaceAll("");
                Intrinsics.checkNotNullExpressionValue(strSubstringAfterLast$default, "m.replaceAll(\"\")");
            }
            if (strSubstringAfterLast$default.length() <= 23 || Build.VERSION.SDK_INT >= 26) {
                return strSubstringAfterLast$default;
            }
            String strSubstring = strSubstringAfterLast$default.substring(0, 23);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            return strSubstring;
        }

        @Override // so.a.c
        public String getTag$timber_release() {
            String tag$timber_release = super.getTag$timber_release();
            if (tag$timber_release != null) {
                return tag$timber_release;
            }
            StackTraceElement[] stackTrace = new Throwable().getStackTrace();
            Intrinsics.checkNotNullExpressionValue(stackTrace, "Throwable().stackTrace");
            for (StackTraceElement stackTraceElement : stackTrace) {
                if (!this.fqcnIgnore.contains(stackTraceElement.getClassName())) {
                    return createStackElementTag(stackTraceElement);
                }
            }
            throw new NoSuchElementException("Array contains no element matching the predicate.");
        }

        @Override // so.a.c
        public void log(int i10, String str, @NotNull String message, Throwable th2) {
            int iMin;
            Intrinsics.checkNotNullParameter(message, "message");
            if (message.length() < MAX_LOG_LENGTH) {
                if (i10 == 7) {
                    Log.wtf(str, message);
                    return;
                } else {
                    Log.println(i10, str, message);
                    return;
                }
            }
            int length = message.length();
            int i11 = 0;
            while (i11 < length) {
                String str2 = message;
                int iIndexOf$default = e0.indexOf$default((CharSequence) str2, '\n', i11, false, 4, (Object) null);
                if (iIndexOf$default == -1) {
                    iIndexOf$default = length;
                }
                while (true) {
                    iMin = Math.min(iIndexOf$default, i11 + MAX_LOG_LENGTH);
                    String strSubstring = str2.substring(i11, iMin);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                    if (i10 == 7) {
                        Log.wtf(str, strSubstring);
                    } else {
                        Log.println(i10, str, strSubstring);
                    }
                    if (iMin >= iIndexOf$default) {
                        break;
                    } else {
                        i11 = iMin;
                    }
                }
                i11 = iMin + 1;
                message = str2;
            }
        }
    }

    public static final class b extends c {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Override // so.a.c
        public void d(String str, @NotNull Object... args) {
            Intrinsics.checkNotNullParameter(args, "args");
            for (c cVar : a.f45802b) {
                cVar.d(str, Arrays.copyOf(args, args.length));
            }
        }

        @Override // so.a.c
        public void e(String str, @NotNull Object... args) {
            Intrinsics.checkNotNullParameter(args, "args");
            for (c cVar : a.f45802b) {
                cVar.e(str, Arrays.copyOf(args, args.length));
            }
        }

        @NotNull
        public final List<c> forest() {
            List<c> listUnmodifiableList;
            synchronized (a.f45801a) {
                listUnmodifiableList = DesugarCollections.unmodifiableList(p0.toList(a.f45801a));
                Intrinsics.checkNotNullExpressionValue(listUnmodifiableList, "unmodifiableList(trees.toList())");
            }
            return listUnmodifiableList;
        }

        @Override // so.a.c
        public void i(String str, @NotNull Object... args) {
            Intrinsics.checkNotNullParameter(args, "args");
            for (c cVar : a.f45802b) {
                cVar.i(str, Arrays.copyOf(args, args.length));
            }
        }

        @Override // so.a.c
        public void log(int i10, String str, @NotNull Object... args) {
            Intrinsics.checkNotNullParameter(args, "args");
            for (c cVar : a.f45802b) {
                cVar.log(i10, str, Arrays.copyOf(args, args.length));
            }
        }

        public final void plant(@NotNull c tree) {
            Intrinsics.checkNotNullParameter(tree, "tree");
            if (!(tree != this)) {
                throw new IllegalArgumentException("Cannot plant Timber into itself.");
            }
            synchronized (a.f45801a) {
                a.f45801a.add(tree);
                Object[] array = a.f45801a.toArray(new c[0]);
                if (array == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
                }
                a.f45802b = (c[]) array;
                Unit unit = Unit.INSTANCE;
            }
        }

        @NotNull
        public final c tag(@NotNull String tag) {
            Intrinsics.checkNotNullParameter(tag, "tag");
            c[] cVarArr = a.f45802b;
            int length = cVarArr.length;
            int i10 = 0;
            while (i10 < length) {
                c cVar = cVarArr[i10];
                i10++;
                cVar.getExplicitTag$timber_release().set(tag);
            }
            return this;
        }

        public final int treeCount() {
            return a.f45802b.length;
        }

        public final void uproot(@NotNull c tree) {
            Intrinsics.checkNotNullParameter(tree, "tree");
            synchronized (a.f45801a) {
                if (!a.f45801a.remove(tree)) {
                    throw new IllegalArgumentException(Intrinsics.stringPlus("Cannot uproot tree which is not planted: ", tree).toString());
                }
                Object[] array = a.f45801a.toArray(new c[0]);
                if (array == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
                }
                a.f45802b = (c[]) array;
                Unit unit = Unit.INSTANCE;
            }
        }

        public final void uprootAll() {
            synchronized (a.f45801a) {
                a.f45801a.clear();
                a.f45802b = new c[0];
                Unit unit = Unit.INSTANCE;
            }
        }

        @Override // so.a.c
        public void v(String str, @NotNull Object... args) {
            Intrinsics.checkNotNullParameter(args, "args");
            for (c cVar : a.f45802b) {
                cVar.v(str, Arrays.copyOf(args, args.length));
            }
        }

        @Override // so.a.c
        public void w(String str, @NotNull Object... args) {
            Intrinsics.checkNotNullParameter(args, "args");
            for (c cVar : a.f45802b) {
                cVar.w(str, Arrays.copyOf(args, args.length));
            }
        }

        @Override // so.a.c
        public void wtf(String str, @NotNull Object... args) {
            Intrinsics.checkNotNullParameter(args, "args");
            for (c cVar : a.f45802b) {
                cVar.wtf(str, Arrays.copyOf(args, args.length));
            }
        }

        public b() {
        }

        @Override // so.a.c
        public void d(Throwable th2, String str, @NotNull Object... args) {
            Intrinsics.checkNotNullParameter(args, "args");
            for (c cVar : a.f45802b) {
                cVar.d(th2, str, Arrays.copyOf(args, args.length));
            }
        }

        @Override // so.a.c
        public void e(Throwable th2, String str, @NotNull Object... args) {
            Intrinsics.checkNotNullParameter(args, "args");
            for (c cVar : a.f45802b) {
                cVar.e(th2, str, Arrays.copyOf(args, args.length));
            }
        }

        @Override // so.a.c
        public void i(Throwable th2, String str, @NotNull Object... args) {
            Intrinsics.checkNotNullParameter(args, "args");
            for (c cVar : a.f45802b) {
                cVar.i(th2, str, Arrays.copyOf(args, args.length));
            }
        }

        @Override // so.a.c
        public void log(int i10, Throwable th2, String str, @NotNull Object... args) {
            Intrinsics.checkNotNullParameter(args, "args");
            for (c cVar : a.f45802b) {
                cVar.log(i10, th2, str, Arrays.copyOf(args, args.length));
            }
        }

        @Override // so.a.c
        public void v(Throwable th2, String str, @NotNull Object... args) {
            Intrinsics.checkNotNullParameter(args, "args");
            for (c cVar : a.f45802b) {
                cVar.v(th2, str, Arrays.copyOf(args, args.length));
            }
        }

        @Override // so.a.c
        public void w(Throwable th2, String str, @NotNull Object... args) {
            Intrinsics.checkNotNullParameter(args, "args");
            for (c cVar : a.f45802b) {
                cVar.w(th2, str, Arrays.copyOf(args, args.length));
            }
        }

        @Override // so.a.c
        public void wtf(Throwable th2, String str, @NotNull Object... args) {
            Intrinsics.checkNotNullParameter(args, "args");
            for (c cVar : a.f45802b) {
                cVar.wtf(th2, str, Arrays.copyOf(args, args.length));
            }
        }

        @Override // so.a.c
        public void d(Throwable th2) {
            for (c cVar : a.f45802b) {
                cVar.d(th2);
            }
        }

        @Override // so.a.c
        public void e(Throwable th2) {
            for (c cVar : a.f45802b) {
                cVar.e(th2);
            }
        }

        @Override // so.a.c
        public void i(Throwable th2) {
            for (c cVar : a.f45802b) {
                cVar.i(th2);
            }
        }

        @Override // so.a.c
        public void log(int i10, Throwable th2) {
            for (c cVar : a.f45802b) {
                cVar.log(i10, th2);
            }
        }

        @Override // so.a.c
        public void v(Throwable th2) {
            for (c cVar : a.f45802b) {
                cVar.v(th2);
            }
        }

        @Override // so.a.c
        public void w(Throwable th2) {
            for (c cVar : a.f45802b) {
                cVar.w(th2);
            }
        }

        @Override // so.a.c
        public void wtf(Throwable th2) {
            for (c cVar : a.f45802b) {
                cVar.wtf(th2);
            }
        }

        @Override // so.a.c
        public void log(int i10, String str, @NotNull String message, Throwable th2) {
            Intrinsics.checkNotNullParameter(message, "message");
            throw new AssertionError();
        }

        public final void plant(@NotNull c... trees) {
            Intrinsics.checkNotNullParameter(trees, "trees");
            int length = trees.length;
            int i10 = 0;
            while (i10 < length) {
                c cVar = trees[i10];
                i10++;
                if (cVar == null) {
                    throw new IllegalArgumentException("trees contained null");
                }
                if (!(cVar != this)) {
                    throw new IllegalArgumentException("Cannot plant Timber into itself.");
                }
            }
            synchronized (a.f45801a) {
                Collections.addAll(a.f45801a, Arrays.copyOf(trees, trees.length));
                Object[] array = a.f45801a.toArray(new c[0]);
                if (array != null) {
                    a.f45802b = (c[]) array;
                    Unit unit = Unit.INSTANCE;
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
                }
            }
        }

        @NotNull
        public c asTree() {
            return this;
        }
    }

    public static abstract class c {

        @NotNull
        private final ThreadLocal<String> explicitTag = new ThreadLocal<>();

        public final String a(Throwable th2) {
            StringWriter stringWriter = new StringWriter(256);
            PrintWriter printWriter = new PrintWriter((Writer) stringWriter, false);
            th2.printStackTrace(printWriter);
            printWriter.flush();
            String string = stringWriter.toString();
            Intrinsics.checkNotNullExpressionValue(string, "sw.toString()");
            return string;
        }

        public final void b(int i10, Throwable th2, String str, Object... objArr) {
            String tag$timber_release = getTag$timber_release();
            if (isLoggable(tag$timber_release, i10)) {
                if (str != null && str.length() != 0) {
                    if (!(objArr.length == 0)) {
                        str = formatMessage(str, objArr);
                    }
                    if (th2 != null) {
                        str = ((Object) str) + '\n' + a(th2);
                    }
                } else if (th2 == null) {
                    return;
                } else {
                    str = a(th2);
                }
                log(i10, tag$timber_release, str, th2);
            }
        }

        public void d(String str, @NotNull Object... args) {
            Intrinsics.checkNotNullParameter(args, "args");
            b(3, null, str, Arrays.copyOf(args, args.length));
        }

        public void e(String str, @NotNull Object... args) {
            Intrinsics.checkNotNullParameter(args, "args");
            b(6, null, str, Arrays.copyOf(args, args.length));
        }

        @NotNull
        public String formatMessage(@NotNull String message, @NotNull Object[] args) {
            Intrinsics.checkNotNullParameter(message, "message");
            Intrinsics.checkNotNullParameter(args, "args");
            Object[] objArrCopyOf = Arrays.copyOf(args, args.length);
            String str = String.format(message, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
            Intrinsics.checkNotNullExpressionValue(str, "java.lang.String.format(this, *args)");
            return str;
        }

        public final /* synthetic */ ThreadLocal getExplicitTag$timber_release() {
            return this.explicitTag;
        }

        public /* synthetic */ String getTag$timber_release() {
            String str = this.explicitTag.get();
            if (str != null) {
                this.explicitTag.remove();
            }
            return str;
        }

        public void i(String str, @NotNull Object... args) {
            Intrinsics.checkNotNullParameter(args, "args");
            b(4, null, str, Arrays.copyOf(args, args.length));
        }

        public boolean isLoggable(int i10) {
            return true;
        }

        public abstract void log(int i10, String str, @NotNull String str2, Throwable th2);

        public void log(int i10, String str, @NotNull Object... args) {
            Intrinsics.checkNotNullParameter(args, "args");
            b(i10, null, str, Arrays.copyOf(args, args.length));
        }

        public void v(String str, @NotNull Object... args) {
            Intrinsics.checkNotNullParameter(args, "args");
            b(2, null, str, Arrays.copyOf(args, args.length));
        }

        public void w(String str, @NotNull Object... args) {
            Intrinsics.checkNotNullParameter(args, "args");
            b(5, null, str, Arrays.copyOf(args, args.length));
        }

        public void wtf(String str, @NotNull Object... args) {
            Intrinsics.checkNotNullParameter(args, "args");
            b(7, null, str, Arrays.copyOf(args, args.length));
        }

        public void d(Throwable th2, String str, @NotNull Object... args) {
            Intrinsics.checkNotNullParameter(args, "args");
            b(3, th2, str, Arrays.copyOf(args, args.length));
        }

        public void e(Throwable th2, String str, @NotNull Object... args) {
            Intrinsics.checkNotNullParameter(args, "args");
            b(6, th2, str, Arrays.copyOf(args, args.length));
        }

        public void i(Throwable th2, String str, @NotNull Object... args) {
            Intrinsics.checkNotNullParameter(args, "args");
            b(4, th2, str, Arrays.copyOf(args, args.length));
        }

        public boolean isLoggable(String str, int i10) {
            return isLoggable(i10);
        }

        public void log(int i10, Throwable th2, String str, @NotNull Object... args) {
            Intrinsics.checkNotNullParameter(args, "args");
            b(i10, th2, str, Arrays.copyOf(args, args.length));
        }

        public void v(Throwable th2, String str, @NotNull Object... args) {
            Intrinsics.checkNotNullParameter(args, "args");
            b(2, th2, str, Arrays.copyOf(args, args.length));
        }

        public void w(Throwable th2, String str, @NotNull Object... args) {
            Intrinsics.checkNotNullParameter(args, "args");
            b(5, th2, str, Arrays.copyOf(args, args.length));
        }

        public void wtf(Throwable th2, String str, @NotNull Object... args) {
            Intrinsics.checkNotNullParameter(args, "args");
            b(7, th2, str, Arrays.copyOf(args, args.length));
        }

        public void d(Throwable th2) {
            b(3, th2, null, new Object[0]);
        }

        public void e(Throwable th2) {
            b(6, th2, null, new Object[0]);
        }

        public void i(Throwable th2) {
            b(4, th2, null, new Object[0]);
        }

        public void log(int i10, Throwable th2) {
            b(i10, th2, null, new Object[0]);
        }

        public void v(Throwable th2) {
            b(2, th2, null, new Object[0]);
        }

        public void w(Throwable th2) {
            b(5, th2, null, new Object[0]);
        }

        public void wtf(Throwable th2) {
            b(7, th2, null, new Object[0]);
        }
    }

    @NotNull
    public static c asTree() {
        return Forest.asTree();
    }

    public static void d(String str, @NotNull Object... objArr) {
        Forest.d(str, objArr);
    }

    public static void e(String str, @NotNull Object... objArr) {
        Forest.e(str, objArr);
    }

    @NotNull
    public static final List<c> forest() {
        return Forest.forest();
    }

    public static void i(String str, @NotNull Object... objArr) {
        Forest.i(str, objArr);
    }

    public static void log(int i10, String str, @NotNull Object... objArr) {
        Forest.log(i10, str, objArr);
    }

    public static final void plant(@NotNull c cVar) {
        Forest.plant(cVar);
    }

    @NotNull
    public static final c tag(@NotNull String str) {
        return Forest.tag(str);
    }

    public static final int treeCount() {
        return Forest.treeCount();
    }

    public static final void uproot(@NotNull c cVar) {
        Forest.uproot(cVar);
    }

    public static final void uprootAll() {
        Forest.uprootAll();
    }

    public static void v(String str, @NotNull Object... objArr) {
        Forest.v(str, objArr);
    }

    public static void w(String str, @NotNull Object... objArr) {
        Forest.w(str, objArr);
    }

    public static void wtf(String str, @NotNull Object... objArr) {
        Forest.wtf(str, objArr);
    }

    public static void d(Throwable th2) {
        Forest.d(th2);
    }

    public static void e(Throwable th2) {
        Forest.e(th2);
    }

    public static void i(Throwable th2) {
        Forest.i(th2);
    }

    public static void log(int i10, Throwable th2) {
        Forest.log(i10, th2);
    }

    public static final void plant(@NotNull c... cVarArr) {
        Forest.plant(cVarArr);
    }

    public static void v(Throwable th2) {
        Forest.v(th2);
    }

    public static void w(Throwable th2) {
        Forest.w(th2);
    }

    public static void wtf(Throwable th2) {
        Forest.wtf(th2);
    }

    public static void d(Throwable th2, String str, @NotNull Object... objArr) {
        Forest.d(th2, str, objArr);
    }

    public static void e(Throwable th2, String str, @NotNull Object... objArr) {
        Forest.e(th2, str, objArr);
    }

    public static void i(Throwable th2, String str, @NotNull Object... objArr) {
        Forest.i(th2, str, objArr);
    }

    public static void log(int i10, Throwable th2, String str, @NotNull Object... objArr) {
        Forest.log(i10, th2, str, objArr);
    }

    public static void v(Throwable th2, String str, @NotNull Object... objArr) {
        Forest.v(th2, str, objArr);
    }

    public static void w(Throwable th2, String str, @NotNull Object... objArr) {
        Forest.w(th2, str, objArr);
    }

    public static void wtf(Throwable th2, String str, @NotNull Object... objArr) {
        Forest.wtf(th2, str, objArr);
    }
}
