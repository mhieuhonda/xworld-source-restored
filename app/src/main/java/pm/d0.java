package pm;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.ObjectReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class d0 extends org.web3j.protocol.core.m {

    public static class a implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f37706a;

        public a() {
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            String str = this.f37706a;
            String str2 = ((a) obj).f37706a;
            return str != null ? str.equals(str2) : str2 == null;
        }

        public int hashCode() {
            String str = this.f37706a;
            if (str != null) {
                return str.hashCode();
            }
            return 0;
        }

        public void setValue(String str) {
            this.f37706a = str;
        }

        public a(String str) {
            this.f37706a = str;
        }

        @Override // pm.d0.c
        public String get() {
            return this.f37706a;
        }
    }

    public static class b extends o0 implements c {
        public b() {
        }

        public b(boolean z10, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, List<String> list) {
            super(z10, str, str2, str3, str4, str5, str6, str7, str8, list);
        }

        @Override // pm.d0.c
        public o0 get() {
            return this;
        }
    }

    public interface c {
        Object get();
    }

    public static class d extends com.fasterxml.jackson.databind.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public ObjectReader f37707a = org.web3j.protocol.a.getObjectReader();

        @Override // com.fasterxml.jackson.databind.d
        public List<c> deserialize(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
            ArrayList arrayList = new ArrayList();
            JsonToken jsonTokenNextToken = jsonParser.nextToken();
            if (jsonTokenNextToken == JsonToken.START_OBJECT) {
                Iterator values = this.f37707a.readValues(jsonParser, b.class);
                while (values.hasNext()) {
                    arrayList.add(values.next());
                }
            } else if (jsonTokenNextToken == JsonToken.VALUE_STRING) {
                jsonParser.getValueAsString();
                Iterator values2 = this.f37707a.readValues(jsonParser, a.class);
                while (values2.hasNext()) {
                    arrayList.add(values2.next());
                }
            }
            return arrayList;
        }
    }

    public List<c> getLogs() {
        return (List) getResult();
    }

    @Override // org.web3j.protocol.core.m
    @r7.c(using = d.class)
    public void setResult(List<c> list) {
        super.setResult((Object) list);
    }
}
