package com.alphawallet.app.web3j;

import android.os.Build;
import com.alphawallet.app.web3j.StructuredData;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import j$.util.Collection;
import j$.util.stream.Collectors;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.lang.reflect.Type;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import lm.h2;
import org.web3j.abi.datatypes.l;
import org.web3j.abi.datatypes.u;
import org.web3j.abi.datatypes.v;
import org.web3j.crypto.c;
import org.web3j.crypto.e;
import um.j;

/* JADX INFO: loaded from: classes3.dex */
public class StructuredDataEncoder {
    public final StructuredData.EIP712Message jsonMessageObject;
    final String arrayTypeRegex = "^([a-zA-Z_$][a-zA-Z_$0-9]*)((\\[([1-9]\\d*)?\\])+)$";
    final Pattern arrayTypePattern = Pattern.compile("^([a-zA-Z_$][a-zA-Z_$0-9]*)((\\[([1-9]\\d*)?\\])+)$");
    final String bytesTypeRegex = "^bytes[0-9][0-9]?$";
    final Pattern bytesTypePattern = Pattern.compile("^bytes[0-9][0-9]?$");
    final String arrayDimensionRegex = "\\[([1-9]\\d*)?\\]";
    final Pattern arrayDimensionPattern = Pattern.compile("\\[([1-9]\\d*)?\\]");
    final String typeRegex = "^[a-zA-Z_$][a-zA-Z_$0-9]*(\\[([1-9]\\d*)*\\])*$";
    final Pattern typePattern = Pattern.compile("^[a-zA-Z_$][a-zA-Z_$0-9]*(\\[([1-9]\\d*)*\\])*$");
    final String identifierRegex = "^[a-zA-Z_$][a-zA-Z_$0-9]*$";
    final Pattern identifierPattern = Pattern.compile("^[a-zA-Z_$][a-zA-Z_$0-9]*$");

    public StructuredDataEncoder(String str) throws IOException, RuntimeException {
        this.jsonMessageObject = parseJSONMessage(str);
    }

    private static byte[] convertArgToBytes(String str) throws Exception {
        BigInteger bigInteger;
        if (!j.containsHexPrefix(str)) {
            try {
                bigInteger = new BigInteger(str);
            } catch (NumberFormatException unused) {
                bigInteger = new BigInteger(str, 16);
            }
            str = j.toHexStringNoPrefix(bigInteger.toByteArray());
            if (str.length() > 64 && str.startsWith("00")) {
                str = str.substring(2);
            }
        }
        return j.hexStringToByteArray(str);
    }

    private BigInteger convertToBigInt(Object obj) throws NumberFormatException, NullPointerException {
        return obj.toString().startsWith("0x") ? j.toBigInt(obj.toString()) : new BigInteger(obj.toString());
    }

    private byte[] convertToEncodedItem(String str, Object obj) {
        try {
            if (!str.toLowerCase().startsWith(u.TYPE_NAME) && !str.toLowerCase().startsWith(l.TYPE_NAME)) {
                return str.equals(v.TYPE_NAME) ? ((String) obj).getBytes() : str.equals("bytes") ? j.hexStringToByteArray((String) obj) : j.toBytesPadded(new BigInteger(1, convertArgToBytes((String) obj)), 32);
            }
            if (convertToBigInt(obj).signum() >= 0) {
                return j.toBytesPadded(convertToBigInt(obj), 32);
            }
            byte[] byteArray = convertToBigInt(obj).toByteArray();
            byte[] bArr = new byte[32];
            for (int i10 = 0; i10 < 32; i10++) {
                bArr[i10] = -1;
            }
            System.arraycopy(byteArray, 0, bArr, 32 - byteArray.length, byteArray.length);
            return bArr;
        } catch (Exception e10) {
            e10.printStackTrace();
            return new byte[0];
        }
    }

    private List<Object> getArrayItems(StructuredData.Entry entry, Object obj) {
        List<Integer> arrayDimensionsFromDeclaration = getArrayDimensionsFromDeclaration(entry.getType());
        List<Integer> arrayDimensionsFromData = getArrayDimensionsFromData(obj);
        String str = String.format("Array Data %s has dimensions %s, but expected dimensions are %s", obj.toString(), arrayDimensionsFromData.toString(), arrayDimensionsFromDeclaration.toString());
        if (arrayDimensionsFromDeclaration.size() != arrayDimensionsFromData.size()) {
            throw new RuntimeException(str);
        }
        for (int i10 = 0; i10 < arrayDimensionsFromDeclaration.size(); i10++) {
            if (arrayDimensionsFromDeclaration.get(i10).intValue() != -1 && !arrayDimensionsFromDeclaration.get(i10).equals(arrayDimensionsFromData.get(i10))) {
                throw new RuntimeException(str);
            }
        }
        return flattenMultidimensionalArray(obj);
    }

    /* JADX WARN: Code restructure failed: missing block: B:49:0x0199, code lost:
    
        r12 = r12 + 1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public byte[] encodeData(java.lang.String r11, java.util.HashMap<java.lang.String, java.lang.Object> r12) throws java.lang.RuntimeException {
        /*
            Method dump skipped, instruction units count: 440
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alphawallet.app.web3j.StructuredDataEncoder.encodeData(java.lang.String, java.util.HashMap):byte[]");
    }

    public String encodeStruct(String str) {
        HashMap<String, List<StructuredData.Entry>> types = this.jsonMessageObject.getTypes();
        if (!types.containsKey("EIP712Domain")) {
            types.put("EIP712Domain", Arrays.asList(new StructuredData.Entry("name", v.TYPE_NAME), new StructuredData.Entry("version", v.TYPE_NAME), new StructuredData.Entry("verifyingContract", "address")));
        }
        StringBuilder sb2 = new StringBuilder(str + "(");
        for (StructuredData.Entry entry : types.get(str)) {
            sb2.append(String.format("%s %s,", entry.getType(), entry.getName()));
        }
        return sb2.substring(0, sb2.length() - 1) + ")";
    }

    public String encodeType(String str) {
        Set<String> dependencies = getDependencies(str);
        dependencies.remove(str);
        ArrayList arrayList = new ArrayList(dependencies);
        Collections.sort(arrayList);
        arrayList.add(0, str);
        StringBuilder sb2 = new StringBuilder();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            sb2.append(encodeStruct((String) it.next()));
        }
        return sb2.toString();
    }

    public List<Object> flattenMultidimensionalArray(Object obj) {
        if (!(obj instanceof List)) {
            return new ArrayList<Object>(obj) { // from class: com.alphawallet.app.web3j.StructuredDataEncoder.1
                final /* synthetic */ Object val$data;

                {
                    this.val$data = obj;
                    add(obj);
                }
            };
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = ((List) obj).iterator();
        while (it.hasNext()) {
            arrayList.addAll(flattenMultidimensionalArray(it.next()));
        }
        return arrayList;
    }

    public List<Integer> getArrayDimensionsFromData(Object obj) throws RuntimeException {
        List<e> depthsAndDimensions = getDepthsAndDimensions(obj, 0);
        Map map = new HashMap();
        if (Build.VERSION.SDK_INT >= 24) {
            map = (Map) Collection.EL.stream(depthsAndDimensions).collect(Collectors.groupingBy(new a()));
        } else {
            for (e eVar : depthsAndDimensions) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(eVar);
                map.put(eVar.getFirst(), arrayList);
            }
        }
        HashMap map2 = new HashMap();
        for (Map.Entry entry : map.entrySet()) {
            ArrayList arrayList2 = new ArrayList();
            Iterator it = ((List) entry.getValue()).iterator();
            while (it.hasNext()) {
                arrayList2.add((Integer) ((e) it.next()).getSecond());
            }
            map2.put((Integer) entry.getKey(), arrayList2);
        }
        ArrayList arrayList3 = new ArrayList();
        for (Map.Entry entry2 : map2.entrySet()) {
            TreeSet treeSet = new TreeSet((java.util.Collection) entry2.getValue());
            if (treeSet.size() != 1) {
                throw new RuntimeException(String.format("Depth %d of array data has more than one dimensions", entry2.getKey()));
            }
            if (Build.VERSION.SDK_INT >= 24) {
                arrayList3.add((Integer) Collection.EL.stream(treeSet).findFirst().get());
            } else {
                arrayList3.add((Integer) treeSet.iterator().next());
            }
        }
        return arrayList3;
    }

    public List<Integer> getArrayDimensionsFromDeclaration(String str) {
        this.arrayTypePattern.matcher(str).find();
        Matcher matcher = this.arrayDimensionPattern.matcher(str);
        ArrayList arrayList = new ArrayList();
        while (matcher.find()) {
            String strGroup = matcher.group(1);
            if (strGroup == null) {
                arrayList.add(Integer.valueOf(Integer.parseInt("-1")));
            } else {
                arrayList.add(Integer.valueOf(Integer.parseInt(strGroup)));
            }
        }
        return arrayList;
    }

    public Set<String> getDependencies(String str) {
        HashMap<String, List<StructuredData.Entry>> types = this.jsonMessageObject.getTypes();
        HashSet hashSet = new HashSet();
        if (types.containsKey(str)) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(str);
            while (arrayList.size() > 0) {
                String str2 = (String) arrayList.get(arrayList.size() - 1);
                arrayList.remove(arrayList.size() - 1);
                hashSet.add(str2);
                Iterator<StructuredData.Entry> it = types.get(str2).iterator();
                while (it.hasNext()) {
                    String type = it.next().getType();
                    if (this.arrayTypePattern.matcher(type).find()) {
                        type = type.substring(0, type.indexOf(91));
                    }
                    if (types.containsKey(type) && !hashSet.contains(type)) {
                        arrayList.add(type);
                    }
                }
            }
        }
        return hashSet;
    }

    public List<e> getDepthsAndDimensions(Object obj, int i10) {
        if (!(obj instanceof List)) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        List list = (List) obj;
        arrayList.add(new e(Integer.valueOf(i10), Integer.valueOf(list.size())));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.addAll(getDepthsAndDimensions(it.next(), i10 + 1));
        }
        return arrayList;
    }

    public byte[] getStructuredData() throws RuntimeException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bytes = "\u0019\u0001".getBytes();
        byteArrayOutputStream.write(bytes, 0, bytes.length);
        byte[] bArrHashDomain = hashDomain();
        byteArrayOutputStream.write(bArrHashDomain, 0, bArrHashDomain.length);
        byte[] bArrHashMessage = hashMessage(this.jsonMessageObject.getPrimaryType(), (HashMap) this.jsonMessageObject.getMessage());
        byteArrayOutputStream.write(bArrHashMessage, 0, bArrHashMessage.length);
        return byteArrayOutputStream.toByteArray();
    }

    public byte[] hashDomain() throws RuntimeException {
        Type type = new TypeToken<Map<String, Object>>() { // from class: com.alphawallet.app.web3j.StructuredDataEncoder.2
        }.getType();
        Gson gsonCreate = new GsonBuilder().registerTypeAdapter(h2.class, new Uint256JsonAdapter()).create();
        HashMap<String, Object> map = (HashMap) gsonCreate.fromJson(gsonCreate.toJson(this.jsonMessageObject.getDomain()), type);
        if (map.get("chainId") != null) {
            map.put("chainId", ((HashMap) map.get("chainId")).get("value"));
        } else {
            map.remove("chainId");
        }
        if (map.get("verifyingContract") != null) {
            map.put("verifyingContract", ((HashMap) map.get("verifyingContract")).get("value"));
        } else {
            map.remove("verifyingContract");
        }
        if (map.get("salt") == null) {
            map.remove("salt");
        }
        return c.sha3(encodeData("EIP712Domain", map));
    }

    public byte[] hashMessage(String str, HashMap<String, Object> map) throws RuntimeException {
        return c.sha3(encodeData(str, map));
    }

    public byte[] hashStructuredData() throws RuntimeException {
        return c.sha3(getStructuredData());
    }

    public StructuredData.EIP712Message parseJSONMessage(String str) throws IOException, RuntimeException {
        StructuredData.EIP712Message eIP712Message = (StructuredData.EIP712Message) new Gson().fromJson(str, StructuredData.EIP712Message.class);
        validateStructuredData(eIP712Message);
        return eIP712Message;
    }

    public byte[] typeHash(String str) {
        return j.hexStringToByteArray(c.sha3String(encodeType(str)));
    }

    public void validateStructuredData(StructuredData.EIP712Message eIP712Message) throws RuntimeException {
        for (String str : eIP712Message.getTypes().keySet()) {
            for (StructuredData.Entry entry : eIP712Message.getTypes().get(str)) {
                if (!this.identifierPattern.matcher(entry.getName()).find()) {
                    throw new RuntimeException(String.format("Invalid Identifier %s in %s", entry.getName(), str));
                }
                if (!this.typePattern.matcher(entry.getType()).find()) {
                    throw new RuntimeException(String.format("Invalid Type %s in %s", entry.getType(), str));
                }
            }
        }
    }
}
