package com.sensorsdata.analytics.android.sdk.plugin.encrypt;

import android.content.Context;
import android.text.TextUtils;
import android.util.LruCache;
import com.sensorsdata.analytics.android.sdk.SALog;
import com.sensorsdata.analytics.android.sdk.util.SASpUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractStoreManager {
    private static final String TAG = "SA.AbstractStoreManager";
    private String mMaxPluginType;
    private StorePlugin mMaxPriorityPlugin;
    protected boolean mDefaultState = true;
    private final List<StorePlugin> mStorePluginList = new ArrayList();
    private final LruCacheData mLruCacheSPData = new LruCacheData(10);
    private final Lock mLock = new ReentrantLock(true);
    private final Set<String> mStoreTypes = new HashSet();

    public class LruCacheData {
        private LruCache<String, Object> mCacheSPData;

        public LruCacheData(int i10) {
            this.mCacheSPData = new LruCache<>(i10);
        }

        public Object get(String str) {
            return this.mCacheSPData.get(AbstractStoreManager.this.mMaxPluginType + str);
        }

        public void put(String str, Object obj) {
            this.mCacheSPData.put(AbstractStoreManager.this.mMaxPluginType + str, obj);
        }

        public void remove(String str) {
            this.mCacheSPData.remove(AbstractStoreManager.this.mMaxPluginType + str);
        }
    }

    private <T> T getValue(String str, String str2, T t10) {
        StorePlugin storePlugin;
        T t11;
        storePlugin = this.mMaxPriorityPlugin;
        Iterator<StorePlugin> it = this.mStorePluginList.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            StorePlugin next = it.next();
            if (next instanceof DefaultStorePlugin) {
                DefaultStorePlugin defaultStorePlugin = (DefaultStorePlugin) next;
                if (defaultStorePlugin.storeKeys() != null && defaultStorePlugin.storeKeys().contains(str)) {
                    storePlugin = next;
                    break;
                }
            }
        }
        str2.getClass();
        switch (str2) {
            case "String":
                t11 = (T) storePlugin.getString(storePlugin.type() + str);
                break;
            case "Integer":
                t11 = (T) storePlugin.getInteger(storePlugin.type() + str);
                break;
            case "Bool":
                t11 = (T) storePlugin.getBool(storePlugin.type() + str);
                break;
            case "Long":
                t11 = (T) storePlugin.getLong(storePlugin.type() + str);
                break;
            case "Float":
                t11 = (T) storePlugin.getFloat(storePlugin.type() + str);
                break;
            default:
                t11 = null;
                break;
        }
        return t11 == null ? t10 : t11;
    }

    private void removeUselessValue(String str) {
        for (StorePlugin storePlugin : this.mStorePluginList) {
            if (storePlugin != this.mMaxPriorityPlugin) {
                storePlugin.remove(storePlugin.type() + str);
            }
        }
    }

    private void storeKeys(String str, Object obj, String str2) {
        StorePlugin storePlugin;
        storePlugin = this.mMaxPriorityPlugin;
        Iterator<StorePlugin> it = this.mStorePluginList.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            StorePlugin next = it.next();
            if (next instanceof DefaultStorePlugin) {
                DefaultStorePlugin defaultStorePlugin = (DefaultStorePlugin) next;
                if (defaultStorePlugin.storeKeys() != null && defaultStorePlugin.storeKeys().contains(str)) {
                    storePlugin = next;
                    break;
                }
            }
        }
        str2.getClass();
        switch (str2) {
            case "String":
                storePlugin.setString(storePlugin.type() + str, (String) obj);
                break;
            case "Integer":
                storePlugin.setInteger(storePlugin.type() + str, ((Integer) obj).intValue());
                break;
            case "Bool":
                storePlugin.setBool(storePlugin.type() + str, ((Boolean) obj).booleanValue());
                break;
            case "Long":
                storePlugin.setLong(storePlugin.type() + str, ((Long) obj).longValue());
                break;
            case "Float":
                storePlugin.setFloat(storePlugin.type() + str, ((Float) obj).floatValue());
                break;
        }
    }

    public boolean getBool(String str, boolean z10) {
        Boolean bool;
        boolean zBooleanValue;
        this.mLock.lock();
        try {
            try {
                bool = (Boolean) this.mLruCacheSPData.get(str);
            } catch (Exception e10) {
                SALog.i(TAG, "get data failed,key = " + str, e10);
            }
            if (bool != null) {
                zBooleanValue = bool.booleanValue();
            } else {
                if (!this.mDefaultState) {
                    Iterator<StorePlugin> it = this.mStorePluginList.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        StorePlugin next = it.next();
                        Boolean bool2 = next.getBool(next.type() + str);
                        if (bool2 != null) {
                            if (next != this.mMaxPriorityPlugin) {
                                next.remove(next.type() + str);
                                this.mMaxPriorityPlugin.setBool(this.mMaxPluginType + str, bool2.booleanValue());
                            }
                            this.mLruCacheSPData.put(str, bool2);
                            bool = bool2;
                        } else {
                            bool = bool2;
                        }
                    }
                    if (bool != null) {
                        z10 = bool.booleanValue();
                    }
                    return z10;
                }
                zBooleanValue = ((Boolean) getValue(str, "Bool", Boolean.valueOf(z10))).booleanValue();
            }
            return zBooleanValue;
        } finally {
            this.mLock.unlock();
        }
    }

    public float getFloat(String str, float f10) {
        Float f11;
        float fFloatValue;
        this.mLock.lock();
        try {
            try {
                f11 = (Float) this.mLruCacheSPData.get(str);
            } catch (Exception e10) {
                SALog.i(TAG, "get data failed,key = " + str, e10);
            }
            if (f11 != null) {
                fFloatValue = f11.floatValue();
            } else {
                if (!this.mDefaultState) {
                    Iterator<StorePlugin> it = this.mStorePluginList.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        StorePlugin next = it.next();
                        Float f12 = next.getFloat(next.type() + str);
                        if (f12 != null) {
                            if (next != this.mMaxPriorityPlugin) {
                                next.remove(next.type() + str);
                                this.mMaxPriorityPlugin.setFloat(this.mMaxPluginType + str, f12.floatValue());
                            }
                            this.mLruCacheSPData.put(str, f12);
                            f11 = f12;
                        } else {
                            f11 = f12;
                        }
                    }
                    if (f11 != null) {
                        f10 = f11.floatValue();
                    }
                    return f10;
                }
                fFloatValue = ((Float) getValue(str, "Float", Float.valueOf(f10))).floatValue();
            }
            return fFloatValue;
        } finally {
            this.mLock.unlock();
        }
    }

    public int getInteger(String str, int i10) {
        Integer num;
        int iIntValue;
        this.mLock.lock();
        try {
            try {
                num = (Integer) this.mLruCacheSPData.get(str);
            } catch (Exception e10) {
                SALog.i(TAG, "get data failed,key = " + str, e10);
            }
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                if (!this.mDefaultState) {
                    Iterator<StorePlugin> it = this.mStorePluginList.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        StorePlugin next = it.next();
                        Integer integer = next.getInteger(next.type() + str);
                        if (integer != null) {
                            if (next != this.mMaxPriorityPlugin) {
                                next.remove(next.type() + str);
                                this.mMaxPriorityPlugin.setInteger(this.mMaxPluginType + str, integer.intValue());
                            }
                            this.mLruCacheSPData.put(str, integer);
                            num = integer;
                        } else {
                            num = integer;
                        }
                    }
                    if (num != null) {
                        i10 = num.intValue();
                    }
                    return i10;
                }
                iIntValue = ((Integer) getValue(str, "Integer", Integer.valueOf(i10))).intValue();
            }
            return iIntValue;
        } finally {
            this.mLock.unlock();
        }
    }

    public Long getLong(String str, long j10) {
        this.mLock.lock();
        try {
            try {
                Long l10 = (Long) this.mLruCacheSPData.get(str);
                if (l10 == null) {
                    if (!this.mDefaultState) {
                        Iterator<StorePlugin> it = this.mStorePluginList.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            StorePlugin next = it.next();
                            Long l11 = next.getLong(next.type() + str);
                            if (l11 != null) {
                                if (next != this.mMaxPriorityPlugin) {
                                    next.remove(next.type() + str);
                                    this.mMaxPriorityPlugin.setLong(this.mMaxPluginType + str, l11.longValue());
                                }
                                this.mLruCacheSPData.put(str, l11);
                                l10 = l11;
                            } else {
                                l10 = l11;
                            }
                        }
                        Long lValueOf = Long.valueOf(l10 == null ? j10 : l10.longValue());
                        this.mLock.unlock();
                        return lValueOf;
                    }
                    l10 = (Long) getValue(str, "Long", Long.valueOf(j10));
                }
                this.mLock.unlock();
                return l10;
            } catch (Exception e10) {
                SALog.i(TAG, "get data failed,key = " + str, e10);
                this.mLock.unlock();
                return Long.valueOf(j10);
            }
        } catch (Throwable th2) {
            this.mLock.unlock();
            throw th2;
        }
    }

    public String getString(String str, String str2) {
        String str3;
        this.mLock.lock();
        try {
            try {
                str3 = (String) this.mLruCacheSPData.get(str);
            } catch (Exception e10) {
                SALog.i(TAG, "get data failed,key = " + str, e10);
            }
            if (str3 == null) {
                if (!this.mDefaultState) {
                    Iterator<StorePlugin> it = this.mStorePluginList.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        StorePlugin next = it.next();
                        String string = next.getString(next.type() + str);
                        if (TextUtils.isEmpty(string)) {
                            str3 = string;
                        } else {
                            if (next != this.mMaxPriorityPlugin) {
                                next.remove(next.type() + str);
                                this.mMaxPriorityPlugin.setString(this.mMaxPluginType + str, string);
                            }
                            this.mLruCacheSPData.put(str, string);
                            str3 = string;
                        }
                    }
                    if (str3 != null) {
                        str2 = str3;
                    }
                    this.mLock.unlock();
                    return str2;
                }
                str3 = (String) getValue(str, "String", str2);
            }
            this.mLock.unlock();
            return str3;
        } catch (Throwable th2) {
            this.mLock.unlock();
            throw th2;
        }
    }

    public boolean isExists(String str) {
        this.mLock.lock();
        try {
            try {
            } catch (Exception e10) {
                SALog.i(TAG, "isExists failed,key = " + str, e10);
            }
            if (TextUtils.isEmpty(str)) {
                return false;
            }
            for (StorePlugin storePlugin : this.mStorePluginList) {
                if (storePlugin.isExists(storePlugin.type() + str)) {
                    this.mLock.unlock();
                    return true;
                }
            }
            return false;
        } finally {
            this.mLock.unlock();
        }
    }

    public boolean isRegisterPlugin(Context context, String str) {
        try {
            if (!new File("data/data/" + context.getPackageName() + "/shared_prefs", str + ".xml").exists()) {
                return false;
            }
            if (SASpUtils.getSharedPreferences(context, str, 0).getAll().size() == 0) {
                SALog.i(TAG, "delete sp: " + str);
                return !r1.delete();
            }
        } catch (Exception e10) {
            SALog.printStackTrace(e10);
        }
        return true;
    }

    public void registerPlugin(StorePlugin storePlugin) {
        if (storePlugin == null) {
            return;
        }
        String strType = storePlugin.type();
        if (TextUtils.isEmpty(strType)) {
            SALog.i(TAG, "PluginType is null");
            return;
        }
        if (this.mStoreTypes.contains(strType)) {
            Iterator<StorePlugin> it = this.mStorePluginList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                StorePlugin next = it.next();
                if (TextUtils.equals(strType, next.type())) {
                    this.mStorePluginList.remove(next);
                    break;
                }
            }
        } else {
            this.mStoreTypes.add(strType);
        }
        this.mStorePluginList.add(0, storePlugin);
        this.mMaxPriorityPlugin = storePlugin;
        this.mMaxPluginType = storePlugin.type();
    }

    public void remove(String str) {
        this.mLock.lock();
        try {
            try {
                if (this.mDefaultState) {
                    StorePlugin storePlugin = this.mMaxPriorityPlugin;
                    Iterator<StorePlugin> it = this.mStorePluginList.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        StorePlugin next = it.next();
                        if ((next instanceof DefaultStorePlugin) && ((DefaultStorePlugin) next).storeKeys() != null && ((DefaultStorePlugin) next).storeKeys().contains(str)) {
                            storePlugin = next;
                            break;
                        }
                    }
                    storePlugin.remove(storePlugin.type() + str);
                } else {
                    for (StorePlugin storePlugin2 : this.mStorePluginList) {
                        storePlugin2.remove(storePlugin2.type() + str);
                    }
                }
                this.mLruCacheSPData.remove(str);
            } catch (Exception e10) {
                SALog.i(TAG, "remove failed,key = " + str, e10);
            }
            this.mLock.unlock();
        } catch (Throwable th2) {
            this.mLock.unlock();
            throw th2;
        }
    }

    public void setBool(String str, boolean z10) {
        this.mLock.lock();
        try {
            try {
                if (this.mDefaultState) {
                    storeKeys(str, Boolean.valueOf(z10), "Bool");
                } else {
                    removeUselessValue(str);
                    this.mMaxPriorityPlugin.setBool(this.mMaxPluginType + str, z10);
                    this.mLruCacheSPData.put(str, Boolean.valueOf(z10));
                }
            } catch (Exception e10) {
                SALog.i(TAG, "save data failed,key = " + str + "value = " + z10, e10);
            }
        } finally {
            this.mLock.unlock();
        }
    }

    public void setFloat(String str, float f10) {
        this.mLock.lock();
        try {
            try {
                if (this.mDefaultState) {
                    storeKeys(str, Float.valueOf(f10), "Float");
                } else {
                    removeUselessValue(str);
                    this.mMaxPriorityPlugin.setFloat(this.mMaxPluginType + str, f10);
                    this.mLruCacheSPData.put(str, Float.valueOf(f10));
                }
            } catch (Exception e10) {
                SALog.i(TAG, "save data failed,key = " + str + "value = " + f10, e10);
            }
        } finally {
            this.mLock.unlock();
        }
    }

    public void setInteger(String str, int i10) {
        this.mLock.lock();
        try {
            try {
                if (this.mDefaultState) {
                    storeKeys(str, Integer.valueOf(i10), "Integer");
                } else {
                    removeUselessValue(str);
                    this.mMaxPriorityPlugin.setInteger(this.mMaxPluginType + str, i10);
                    this.mLruCacheSPData.put(str, Integer.valueOf(i10));
                }
            } catch (Exception e10) {
                SALog.i(TAG, "save data failed,key = " + str + "value = " + i10, e10);
            }
        } finally {
            this.mLock.unlock();
        }
    }

    public void setLong(String str, long j10) {
        this.mLock.lock();
        try {
            try {
                if (this.mDefaultState) {
                    storeKeys(str, Long.valueOf(j10), "Long");
                } else {
                    removeUselessValue(str);
                    this.mMaxPriorityPlugin.setLong(this.mMaxPluginType + str, j10);
                    this.mLruCacheSPData.put(str, Long.valueOf(j10));
                }
            } catch (Exception e10) {
                SALog.i(TAG, "save data failed,key = " + str + "value = " + j10, e10);
            }
        } finally {
            this.mLock.unlock();
        }
    }

    public void setString(String str, String str2) {
        this.mLock.lock();
        try {
            try {
                if (this.mDefaultState) {
                    storeKeys(str, str2, "String");
                } else if (str2 == null) {
                    for (StorePlugin storePlugin : this.mStorePluginList) {
                        storePlugin.remove(storePlugin.type() + str);
                    }
                    this.mLruCacheSPData.remove(str);
                } else {
                    removeUselessValue(str);
                    this.mMaxPriorityPlugin.setString(this.mMaxPluginType + str, str2);
                    this.mLruCacheSPData.put(str, str2);
                }
            } catch (Exception e10) {
                SALog.i(TAG, "save data failed,key = " + str + "value = " + str2, e10);
            }
        } finally {
            this.mLock.unlock();
        }
    }

    public void upgrade() {
        this.mLock.lock();
        try {
            try {
                for (int size = this.mStorePluginList.size() - 1; size >= 0; size--) {
                    StorePlugin storePlugin = this.mStorePluginList.get(size);
                    int i10 = size - 1;
                    StorePlugin storePlugin2 = i10 >= 0 ? this.mStorePluginList.get(i10) : null;
                    if (storePlugin2 != null) {
                        storePlugin2.upgrade(storePlugin);
                    }
                }
            } catch (Exception e10) {
                SALog.i(TAG, "upgrade failed", e10);
            }
            this.mLock.unlock();
        } catch (Throwable th2) {
            this.mLock.unlock();
            throw th2;
        }
    }
}
