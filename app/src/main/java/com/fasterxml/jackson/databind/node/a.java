package com.fasterxml.jackson.databind.node;

import com.fasterxml.jackson.databind.ObjectReader;
import com.fasterxml.jackson.databind.ObjectWriter;
import com.fasterxml.jackson.databind.e;
import com.fasterxml.jackson.databind.json.JsonMapper;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final JsonMapper f18167a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ObjectWriter f18168b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ObjectWriter f18169c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final ObjectReader f18170d;

    static {
        JsonMapper jsonMapper = new JsonMapper();
        f18167a = jsonMapper;
        f18168b = jsonMapper.writer();
        f18169c = jsonMapper.writer().withDefaultPrettyPrinter();
        f18170d = jsonMapper.readerFor(e.class);
    }

    public static e bytesToNode(byte[] bArr) throws IOException {
        return (e) f18170d.readValue(bArr);
    }

    public static String nodeToPrettyString(e eVar) {
        try {
            return f18169c.writeValueAsString(eVar);
        } catch (IOException e10) {
            throw new RuntimeException(e10);
        }
    }

    public static String nodeToString(e eVar) {
        try {
            return f18168b.writeValueAsString(eVar);
        } catch (IOException e10) {
            throw new RuntimeException(e10);
        }
    }

    public static byte[] valueToBytes(Object obj) throws IOException {
        return f18167a.writeValueAsBytes(obj);
    }
}
