package io.opencensus.resource;

import io.opencensus.internal.StringUtils;
import io.opencensus.internal.Utils;
import j$.util.DesugarCollections;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public abstract class Resource {
    private static final String ERROR_MESSAGE_INVALID_CHARS = " should be a ASCII string with a length greater than 0 and not exceed 255 characters.";
    private static final String ERROR_MESSAGE_INVALID_VALUE = " should be a ASCII string with a length not exceed 255 characters.";
    private static final String LABEL_KEY_VALUE_SPLITTER = "=";
    private static final String LABEL_LIST_SPLITTER = ",";
    static final int MAX_LENGTH = 255;
    private static final String OC_RESOURCE_TYPE_ENV = "OC_RESOURCE_TYPE";
    private static final String ENV_TYPE = parseResourceType(System.getenv(OC_RESOURCE_TYPE_ENV));
    private static final String OC_RESOURCE_LABELS_ENV = "OC_RESOURCE_LABELS";
    private static final Map<String, String> ENV_LABEL_MAP = parseResourceLabels(System.getenv(OC_RESOURCE_LABELS_ENV));

    public static Resource create(String str, Map<String, String> map) {
        return createInternal(str, DesugarCollections.unmodifiableMap(new LinkedHashMap((Map) Utils.checkNotNull(map, "labels"))));
    }

    public static Resource createFromEnvironmentVariables() {
        return createInternal(ENV_TYPE, ENV_LABEL_MAP);
    }

    private static Resource createInternal(String str, Map<String, String> map) {
        return new AutoValue_Resource(str, map);
    }

    private static boolean isValid(String str) {
        return str.length() <= 255 && StringUtils.isPrintableString(str);
    }

    private static boolean isValidAndNotEmpty(String str) {
        return !str.isEmpty() && isValid(str);
    }

    private static Resource merge(Resource resource, Resource resource2) {
        if (resource2 == null) {
            return resource;
        }
        if (resource == null) {
            return resource2;
        }
        String type = resource.getType() != null ? resource.getType() : resource2.getType();
        LinkedHashMap linkedHashMap = new LinkedHashMap(resource2.getLabels());
        for (Map.Entry<String, String> entry : resource.getLabels().entrySet()) {
            linkedHashMap.put(entry.getKey(), entry.getValue());
        }
        return createInternal(type, DesugarCollections.unmodifiableMap(linkedHashMap));
    }

    public static Resource mergeResources(List<Resource> list) {
        Iterator<Resource> it = list.iterator();
        Resource resourceMerge = null;
        while (it.hasNext()) {
            resourceMerge = merge(resourceMerge, it.next());
        }
        return resourceMerge;
    }

    public static Map<String, String> parseResourceLabels(String str) {
        if (str == null) {
            return Collections.EMPTY_MAP;
        }
        HashMap map = new HashMap();
        for (String str2 : str.split(LABEL_LIST_SPLITTER, -1)) {
            String[] strArrSplit = str2.split(LABEL_KEY_VALUE_SPLITTER, -1);
            if (strArrSplit.length == 2) {
                String strTrim = strArrSplit[0].trim();
                String strReplaceAll = strArrSplit[1].trim().replaceAll("^\"|\"$", "");
                Utils.checkArgument(isValidAndNotEmpty(strTrim), "Label key should be a ASCII string with a length greater than 0 and not exceed 255 characters.");
                Utils.checkArgument(isValid(strReplaceAll), "Label value should be a ASCII string with a length not exceed 255 characters.");
                map.put(strTrim, strReplaceAll);
            }
        }
        return DesugarCollections.unmodifiableMap(map);
    }

    public static String parseResourceType(String str) {
        if (str == null || str.isEmpty()) {
            return str;
        }
        Utils.checkArgument(isValidAndNotEmpty(str), "Type should be a ASCII string with a length greater than 0 and not exceed 255 characters.");
        return str.trim();
    }

    public abstract Map<String, String> getLabels();

    public abstract String getType();
}
