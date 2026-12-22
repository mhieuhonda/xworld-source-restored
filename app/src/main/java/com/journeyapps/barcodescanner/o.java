package com.journeyapps.barcodescanner;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.DecodeHintType;
import com.google.zxing.MultiFormatReader;
import java.util.Collection;
import java.util.EnumMap;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class o implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Collection f19606a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Map f19607b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f19608c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f19609d;

    public o() {
    }

    @Override // com.journeyapps.barcodescanner.l
    public k createDecoder(Map<DecodeHintType, ?> map) {
        EnumMap enumMap = new EnumMap(DecodeHintType.class);
        enumMap.putAll(map);
        Map map2 = this.f19607b;
        if (map2 != null) {
            enumMap.putAll(map2);
        }
        Collection collection = this.f19606a;
        if (collection != null) {
            enumMap.put(DecodeHintType.POSSIBLE_FORMATS, collection);
        }
        String str = this.f19608c;
        if (str != null) {
            enumMap.put(DecodeHintType.CHARACTER_SET, str);
        }
        MultiFormatReader multiFormatReader = new MultiFormatReader();
        multiFormatReader.setHints(enumMap);
        int i10 = this.f19609d;
        return i10 != 0 ? i10 != 1 ? i10 != 2 ? new k(multiFormatReader) : new q(multiFormatReader) : new p(multiFormatReader) : new k(multiFormatReader);
    }

    public o(Collection<BarcodeFormat> collection) {
        this.f19606a = collection;
    }

    public o(Collection<BarcodeFormat> collection, Map<DecodeHintType, ?> map, String str, int i10) {
        this.f19606a = collection;
        this.f19607b = map;
        this.f19608c = str;
        this.f19609d = i10;
    }
}
