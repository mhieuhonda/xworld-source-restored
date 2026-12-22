package io.adjoe.foundation;

import io.adjoe.logger.JoeLogger;
import io.adjoe.logger.LogConfig;
import io.adjoe.logger.LogTag;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.sequences.SequencesKt___SequencesKt;
import kotlin.text.Charsets;

/* JADX INFO: renamed from: io.adjoe.foundation.n0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C1130n0 extends Lambda implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C1137r0 f27054a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ LinkedHashMap f27055b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C1134p0 f27056c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1130n0(C1137r0 c1137r0, LinkedHashMap linkedHashMap, C1134p0 c1134p0) {
        super(0);
        this.f27054a = c1137r0;
        this.f27055b = linkedHashMap;
        this.f27056c = c1134p0;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        List lines;
        Unit unit;
        char c10;
        Unit unit2;
        BufferedWriter bufferedWriter;
        Throwable th2;
        Throwable th3;
        Set setKeySet;
        C1137r0 c1137r0 = this.f27054a;
        LinkedHashMap linkedHashMap = this.f27055b;
        c1137r0.getClass();
        for (String oldFileName : linkedHashMap.keySet()) {
            c1137r0.f27076d.getClass();
            Intrinsics.checkNotNullParameter(oldFileName, "fileName");
            String newFileName = kotlin.text.z.replace$default(oldFileName, ".bin", ".sent", false, 4, (Object) null);
            Map map = (Map) linkedHashMap.get(oldFileName);
            if (map == null || (setKeySet = map.keySet()) == null || (lines = kotlin.collections.p0.toList(setKeySet)) == null) {
                lines = kotlin.collections.f0.emptyList();
            }
            C0 c02 = c1137r0.f27074b;
            synchronized (c02) {
                try {
                    Intrinsics.checkNotNullParameter(oldFileName, "oldFileName");
                    Intrinsics.checkNotNullParameter(newFileName, "newFileName");
                    Intrinsics.checkNotNullParameter(lines, "lines");
                    String str = (String) c02.f26904f.get(oldFileName);
                    if (str != null && str.length() > 0) {
                        c02.a();
                    }
                    File file = new File(c02.f26899a.getFilesDir(), oldFileName);
                    File file2 = new File(c02.f26899a.getFilesDir(), newFileName);
                    Set set = kotlin.collections.p0.toSet(lines);
                    ArrayList arrayList = new ArrayList();
                    try {
                        Charset charset = Charsets.UTF_8;
                        c10 = 0;
                        try {
                            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file), charset), 8192);
                            try {
                                List list = SequencesKt___SequencesKt.toList(kotlin.io.o.lineSequence(bufferedReader));
                                kotlin.io.b.closeFinally(bufferedReader, null);
                                try {
                                    bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(file2, true), charset), 8192);
                                } catch (Exception e10) {
                                    e = e10;
                                    unit = null;
                                }
                                try {
                                    int i10 = 0;
                                    for (Object obj : list) {
                                        try {
                                            int i11 = i10 + 1;
                                            if (i10 < 0) {
                                                kotlin.collections.f0.throwIndexOverflow();
                                            }
                                            String str2 = (String) obj;
                                            if (set.contains(Integer.valueOf(i10))) {
                                                bufferedWriter.write(str2);
                                                bufferedWriter.newLine();
                                            } else if (!kotlin.text.e0.isBlank(str2)) {
                                                arrayList.add(str2);
                                            }
                                            i10 = i11;
                                        } catch (Throwable th4) {
                                            th2 = th4;
                                            try {
                                                throw th3;
                                            } finally {
                                            }
                                        }
                                    }
                                    Unit unit3 = Unit.INSTANCE;
                                    unit = null;
                                    try {
                                        kotlin.io.b.closeFinally(bufferedWriter, null);
                                        if (arrayList.isEmpty()) {
                                            file.delete();
                                        } else {
                                            bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(file), Charsets.UTF_8), 8192);
                                            try {
                                                Iterator it = arrayList.iterator();
                                                while (it.hasNext()) {
                                                    try {
                                                        bufferedWriter.write((String) it.next());
                                                        bufferedWriter.newLine();
                                                    } catch (Throwable th5) {
                                                        th3 = th5;
                                                        try {
                                                            throw th3;
                                                        } finally {
                                                        }
                                                    }
                                                }
                                                Unit unit4 = Unit.INSTANCE;
                                                kotlin.io.b.closeFinally(bufferedWriter, null);
                                            } catch (Throwable th6) {
                                                th3 = th6;
                                            }
                                        }
                                    } catch (Exception e11) {
                                        e = e11;
                                        LogConfig logConfig = c02.f26902d;
                                        if (logConfig == null || logConfig.getLogger() == null) {
                                            unit2 = unit;
                                        } else {
                                            JoeLogger.Log logError = c02.f26902d.getLogger().error("Failed to merge log files: " + oldFileName + " to " + newFileName + he.e.EXTENSION_SEPARATOR);
                                            LogTag[] logTagArr = new LogTag[1];
                                            logTagArr[c10] = c02.f26902d.getLogTag();
                                            logError.withTag(logTagArr).withError(e).log();
                                            unit2 = Unit.INSTANCE;
                                        }
                                        if (unit2 == null) {
                                            e.printStackTrace();
                                        }
                                    }
                                } catch (Throwable th7) {
                                    th2 = th7;
                                }
                            } finally {
                            }
                        } catch (Exception e12) {
                            e = e12;
                            unit = null;
                        }
                    } catch (Exception e13) {
                        e = e13;
                        unit = null;
                        c10 = 0;
                    }
                } catch (Throwable th8) {
                    throw th8;
                }
            }
        }
        this.f27056c.invoke();
        return Unit.INSTANCE;
    }
}
