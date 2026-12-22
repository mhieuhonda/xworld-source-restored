package org.spongycastle.i18n;

import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;
import java.text.DateFormat;
import java.text.Format;
import java.text.MessageFormat;
import java.util.Locale;
import java.util.MissingResourceException;
import java.util.ResourceBundle;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes7.dex */
public class c {
    public static final String DEFAULT_ENCODING = "ISO-8859-1";
    protected a arguments;
    protected String encoding;
    protected a extraArgs;
    protected org.spongycastle.i18n.filter.a filter;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    protected final String f36830id;
    protected ClassLoader loader;
    protected final String resource;

    public class a {
        protected static final int FILTER = 1;
        protected static final int FILTER_URL = 2;
        protected static final int NO_FILTER = 0;
        protected int[] argFilterType;
        protected Object[] arguments;
        protected org.spongycastle.i18n.filter.a filter;
        protected Object[] filteredArgs;
        protected boolean[] isLocaleSpecific;
        protected Object[] unpackedArgs;

        public a(c cVar) {
            this(new Object[0]);
        }

        public final Object a(int i10, Object obj) {
            return obj;
        }

        public Object[] getArguments() {
            return this.arguments;
        }

        public org.spongycastle.i18n.filter.a getFilter() {
            return null;
        }

        public Object[] getFilteredArgs(Locale locale) {
            Object[] objArr = new Object[this.unpackedArgs.length];
            int i10 = 0;
            while (true) {
                Object[] objArr2 = this.unpackedArgs;
                if (i10 >= objArr2.length) {
                    return objArr;
                }
                Object objA = this.filteredArgs[i10];
                if (objA == null) {
                    Object obj = objArr2[i10];
                    if (this.isLocaleSpecific[i10]) {
                        objA = a(this.argFilterType[i10], ((b) obj).getLocaleString(locale));
                    } else {
                        objA = a(this.argFilterType[i10], obj);
                        this.filteredArgs[i10] = objA;
                    }
                }
                objArr[i10] = objA;
                i10++;
            }
        }

        public boolean isEmpty() {
            return this.unpackedArgs.length == 0;
        }

        public void setFilter(org.spongycastle.i18n.filter.a aVar) {
            if (aVar != null) {
                for (int i10 = 0; i10 < this.unpackedArgs.length; i10++) {
                    this.filteredArgs[i10] = null;
                }
            }
        }

        public a(Object[] objArr) {
            this.arguments = objArr;
            this.unpackedArgs = new Object[objArr.length];
            this.filteredArgs = new Object[objArr.length];
            this.isLocaleSpecific = new boolean[objArr.length];
            this.argFilterType = new int[objArr.length];
            for (int i10 = 0; i10 < objArr.length; i10++) {
                Object obj = objArr[i10];
                if (obj instanceof org.spongycastle.i18n.filter.b) {
                    this.unpackedArgs[i10] = ((org.spongycastle.i18n.filter.b) obj).getInput();
                    this.argFilterType[i10] = 0;
                } else if (obj instanceof org.spongycastle.i18n.filter.c) {
                    this.unpackedArgs[i10] = ((org.spongycastle.i18n.filter.c) obj).getInput();
                    if (objArr[i10] instanceof org.spongycastle.i18n.filter.d) {
                        this.argFilterType[i10] = 2;
                    } else {
                        this.argFilterType[i10] = 1;
                    }
                } else {
                    this.unpackedArgs[i10] = obj;
                    this.argFilterType[i10] = 1;
                }
                this.isLocaleSpecific[i10] = this.unpackedArgs[i10] instanceof b;
            }
        }
    }

    public c(String str, String str2) throws NullPointerException {
        this.encoding = "ISO-8859-1";
        this.extraArgs = null;
        this.loader = null;
        if (str == null || str2 == null) {
            throw null;
        }
        this.f36830id = str2;
        this.resource = str;
        this.arguments = new a(this);
    }

    public String addExtraArgs(String str, Locale locale) {
        if (this.extraArgs == null) {
            return str;
        }
        StringBuffer stringBuffer = new StringBuffer(str);
        Object[] filteredArgs = this.extraArgs.getFilteredArgs(locale);
        for (Object obj : filteredArgs) {
            stringBuffer.append(obj);
        }
        return stringBuffer.toString();
    }

    public String formatWithTimeZone(String str, Object[] objArr, Locale locale, TimeZone timeZone) {
        MessageFormat messageFormat = new MessageFormat(" ");
        messageFormat.setLocale(locale);
        messageFormat.applyPattern(str);
        if (!timeZone.equals(TimeZone.getDefault())) {
            Format[] formats = messageFormat.getFormats();
            for (int i10 = 0; i10 < formats.length; i10++) {
                Format format = formats[i10];
                if (format instanceof DateFormat) {
                    DateFormat dateFormat = (DateFormat) format;
                    dateFormat.setTimeZone(timeZone);
                    messageFormat.setFormat(i10, dateFormat);
                }
            }
        }
        return messageFormat.format(objArr);
    }

    public Object[] getArguments() {
        return this.arguments.getArguments();
    }

    public ClassLoader getClassLoader() {
        return this.loader;
    }

    public String getEntry(String str, Locale locale, TimeZone timeZone) throws MissingEntryException {
        String str2 = this.f36830id;
        if (str != null) {
            str2 = str2 + v8.a.JWT_DELIMITER + str;
        }
        String str3 = str2;
        try {
            ClassLoader classLoader = this.loader;
            String string = (classLoader == null ? ResourceBundle.getBundle(this.resource, locale) : ResourceBundle.getBundle(this.resource, locale, classLoader)).getString(str3);
            if (!this.encoding.equals("ISO-8859-1")) {
                string = new String(string.getBytes("ISO-8859-1"), this.encoding);
            }
            if (!this.arguments.isEmpty()) {
                string = formatWithTimeZone(string, this.arguments.getFilteredArgs(locale), locale, timeZone);
            }
            return addExtraArgs(string, locale);
        } catch (UnsupportedEncodingException e10) {
            throw new RuntimeException(e10);
        } catch (MissingResourceException unused) {
            String str4 = "Can't find entry " + str3 + " in resource file " + this.resource + v8.a.JWT_DELIMITER;
            String str5 = this.resource;
            ClassLoader classLoader2 = this.loader;
            if (classLoader2 == null) {
                classLoader2 = getClassLoader();
            }
            throw new MissingEntryException(str4, str5, str3, locale, classLoader2);
        }
    }

    public Object[] getExtraArgs() {
        a aVar = this.extraArgs;
        if (aVar == null) {
            return null;
        }
        return aVar.getArguments();
    }

    public org.spongycastle.i18n.filter.a getFilter() {
        return null;
    }

    public String getId() {
        return this.f36830id;
    }

    public String getResource() {
        return this.resource;
    }

    public void setClassLoader(ClassLoader classLoader) {
        this.loader = classLoader;
    }

    public void setExtraArgument(Object obj) {
        setExtraArguments(new Object[]{obj});
    }

    public void setExtraArguments(Object[] objArr) {
        if (objArr == null) {
            this.extraArgs = null;
            return;
        }
        a aVar = new a(objArr);
        this.extraArgs = aVar;
        aVar.setFilter(null);
    }

    public void setFilter(org.spongycastle.i18n.filter.a aVar) {
        this.arguments.setFilter(aVar);
        a aVar2 = this.extraArgs;
        if (aVar2 != null) {
            aVar2.setFilter(aVar);
        }
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("Resource: \"");
        stringBuffer.append(this.resource);
        stringBuffer.append("\" Id: \"");
        stringBuffer.append(this.f36830id);
        stringBuffer.append("\"");
        stringBuffer.append(" Arguments: ");
        stringBuffer.append(this.arguments.getArguments().length);
        stringBuffer.append(" normal");
        a aVar = this.extraArgs;
        if (aVar != null && aVar.getArguments().length > 0) {
            stringBuffer.append(", ");
            stringBuffer.append(this.extraArgs.getArguments().length);
            stringBuffer.append(" extra");
        }
        stringBuffer.append(" Encoding: ");
        stringBuffer.append(this.encoding);
        stringBuffer.append(" ClassLoader: ");
        stringBuffer.append(this.loader);
        return stringBuffer.toString();
    }

    public c(String str, String str2, String str3) throws UnsupportedEncodingException, NullPointerException {
        this.encoding = "ISO-8859-1";
        this.extraArgs = null;
        this.loader = null;
        if (str != null && str2 != null) {
            this.f36830id = str2;
            this.resource = str;
            this.arguments = new a(this);
            if (Charset.isSupported(str3)) {
                this.encoding = str3;
                return;
            }
            throw new UnsupportedEncodingException("The encoding \"" + str3 + "\" is not supported.");
        }
        throw null;
    }

    public c(String str, String str2, Object[] objArr) throws NullPointerException {
        this.encoding = "ISO-8859-1";
        this.extraArgs = null;
        this.loader = null;
        if (str != null && str2 != null && objArr != null) {
            this.f36830id = str2;
            this.resource = str;
            this.arguments = new a(objArr);
            return;
        }
        throw null;
    }

    public c(String str, String str2, String str3, Object[] objArr) throws UnsupportedEncodingException, NullPointerException {
        this.encoding = "ISO-8859-1";
        this.extraArgs = null;
        this.loader = null;
        if (str != null && str2 != null && objArr != null) {
            this.f36830id = str2;
            this.resource = str;
            this.arguments = new a(objArr);
            if (Charset.isSupported(str3)) {
                this.encoding = str3;
                return;
            }
            throw new UnsupportedEncodingException("The encoding \"" + str3 + "\" is not supported.");
        }
        throw null;
    }
}
