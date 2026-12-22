package af;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.Reader;
import java.util.ArrayList;
import java.util.List;
import org.apache.http.conn.util.DomainType;

/* JADX INFO: loaded from: classes7.dex */
public final class d {
    public c parse(Reader reader) throws IOException {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        BufferedReader bufferedReader = new BufferedReader(reader);
        while (true) {
            String line = bufferedReader.readLine();
            if (line == null) {
                return new c(DomainType.UNKNOWN, arrayList, arrayList2);
            }
            if (!line.isEmpty() && !line.startsWith("//")) {
                if (line.startsWith(v8.a.JWT_DELIMITER)) {
                    line = line.substring(1);
                }
                boolean zStartsWith = line.startsWith("!");
                if (zStartsWith) {
                    line = line.substring(1);
                }
                if (zStartsWith) {
                    arrayList2.add(line);
                } else {
                    arrayList.add(line);
                }
            }
        }
    }

    public List<c> parseByType(Reader reader) throws IOException {
        ArrayList arrayList = new ArrayList(2);
        BufferedReader bufferedReader = new BufferedReader(reader);
        while (true) {
            DomainType domainType = null;
            ArrayList arrayList2 = null;
            ArrayList arrayList3 = null;
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    return arrayList;
                }
                if (!line.isEmpty()) {
                    if (line.startsWith("//")) {
                        if (domainType == null) {
                            if (line.contains("===BEGIN ICANN DOMAINS===")) {
                                domainType = DomainType.ICANN;
                            } else if (line.contains("===BEGIN PRIVATE DOMAINS===")) {
                                domainType = DomainType.PRIVATE;
                            }
                        } else if (line.contains("===END ICANN DOMAINS===") || line.contains("===END PRIVATE DOMAINS===")) {
                            break;
                        }
                    } else if (domainType != null) {
                        if (line.startsWith(v8.a.JWT_DELIMITER)) {
                            line = line.substring(1);
                        }
                        boolean zStartsWith = line.startsWith("!");
                        if (zStartsWith) {
                            line = line.substring(1);
                        }
                        if (zStartsWith) {
                            if (arrayList3 == null) {
                                arrayList3 = new ArrayList();
                            }
                            arrayList3.add(line);
                        } else {
                            if (arrayList2 == null) {
                                arrayList2 = new ArrayList();
                            }
                            arrayList2.add(line);
                        }
                    }
                }
            }
            if (arrayList2 != null) {
                arrayList.add(new c(domainType, arrayList2, arrayList3));
            }
        }
    }
}
