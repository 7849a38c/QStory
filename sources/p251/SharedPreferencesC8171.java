package p251;

import android.content.SharedPreferences;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import androidx.appcompat.app.RunnableC0099;
import androidx.appcompat.widget.C0137;
import androidx.fragment.app.RunnableC2346;
import com.bumptech.glide.AbstractC3054;
import com.bumptech.glide.AbstractC3055;
import com.bumptech.glide.AbstractC3056;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.reflect.jvm.internal.impl.descriptors.C4484;
import top.suzhelan.qstory.hook.item.C5880;

/* JADX INFO: renamed from: 飘花落叶言楪兰子苏哲世.飘花落叶言子楪哲世苏兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class SharedPreferencesC8171 implements SharedPreferences, SharedPreferences.Editor {

    /* JADX INFO: renamed from: 飘花落叶言子世楪哲兰苏, reason: contains not printable characters */
    public static final int f22511;

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public long f22515;

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public int f22516;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final C4484 f22517;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final HashMap f22518;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final String f22519;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final String f22520;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世哲苏, reason: contains not printable characters */
    public FileChannel f22521;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世苏哲, reason: contains not printable characters */
    public FileChannel f22522;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰哲世苏, reason: contains not printable characters */
    public int f22523;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰哲苏世, reason: contains not printable characters */
    public int f22524;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰苏世哲, reason: contains not printable characters */
    public MappedByteBuffer f22525;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰苏哲世, reason: contains not printable characters */
    public MappedByteBuffer f22526;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏世兰, reason: contains not printable characters */
    public int f22531;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰世哲, reason: contains not printable characters */
    public int f22535;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲世兰, reason: contains not printable characters */
    public C0137 f22537;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世, reason: contains not printable characters */
    public int f22538;

    /* JADX INFO: renamed from: 飘花落叶言子世楪苏兰哲, reason: contains not printable characters */
    public static final byte[] f22513 = new byte[0];

    /* JADX INFO: renamed from: 飘花落叶言子世楪哲苏兰, reason: contains not printable characters */
    public static final int[] f22512 = {0, 1, 4, 4, 8, 8};

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
    public final HashMap f22534 = new HashMap();

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
    public volatile boolean f22533 = false;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰哲世, reason: contains not printable characters */
    public final ArrayList f22536 = new ArrayList();

    /* JADX INFO: renamed from: 飘花落叶言子楪哲世苏兰, reason: contains not printable characters */
    public boolean f22528 = false;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲世兰苏, reason: contains not printable characters */
    public final ExecutorC8174 f22527 = new ExecutorC8174();

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final ArrayList f22532 = new ArrayList();

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final ArrayList f22529 = new ArrayList();

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public final Handler f22530 = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: 飘花落叶言子世楪苏哲兰, reason: contains not printable characters */
    public boolean f22514 = true;

    static {
        int iIntValue;
        try {
            Class<?> cls = Class.forName("sun.misc.Unsafe");
            Field declaredField = cls.getDeclaredField("theUnsafe");
            declaredField.setAccessible(true);
            Method declaredMethod = cls.getDeclaredMethod("pageSize", null);
            declaredMethod.setAccessible(true);
            iIntValue = ((Integer) declaredMethod.invoke(declaredField.get(null), null)).intValue();
        } catch (Throwable unused) {
            iIntValue = 16384;
        }
        f22511 = iIntValue;
    }

    public SharedPreferencesC8171(String str, String str2, C8172[] c8172Arr, C4484 c4484, int i) {
        int i2 = 1;
        this.f22520 = str;
        this.f22519 = str2;
        this.f22517 = c4484;
        this.f22524 = i;
        HashMap map = new HashMap();
        if (c8172Arr != null) {
            for (C8172 c8172 : c8172Arr) {
                c8172.getClass();
                if (map.containsKey("StringSet")) {
                    AbstractC3054.m6618(this, "duplicate encoder tag:StringSet");
                } else {
                    map.put("StringSet", c8172);
                }
            }
        }
        map.put("StringSet", C8172.f22539);
        this.f22518 = map;
        synchronized (this.f22534) {
            AbstractC8170.m13611().execute(new RunnableC8178(this, i2));
            if (!this.f22533) {
                try {
                    this.f22534.wait();
                } catch (InterruptedException unused) {
                }
            }
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public static void m13616(String str) {
        if (str == null || str.isEmpty()) {
            C5880.m11230("key is empty");
        }
    }

    @Override // android.content.SharedPreferences.Editor
    public final synchronized void apply() {
        this.f22514 = true;
        m13620();
    }

    @Override // android.content.SharedPreferences.Editor
    public final synchronized SharedPreferences.Editor clear() {
        try {
            AbstractC3056.m6694(this);
            if (this.f22524 != 0) {
                AbstractC3056.m6692(this);
            }
            m13617(null);
        } catch (Throwable th) {
            throw th;
        }
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public final synchronized boolean commit() {
        this.f22514 = true;
        return m13620();
    }

    @Override // android.content.SharedPreferences
    public final synchronized boolean contains(String str) {
        return this.f22534.containsKey(str);
    }

    @Override // android.content.SharedPreferences
    public final synchronized Map getAll() {
        Object objValueOf;
        int size = this.f22534.size();
        if (size == 0) {
            return new HashMap();
        }
        HashMap map = new HashMap(((size * 4) / 3) + 1);
        for (Map.Entry entry : this.f22534.entrySet()) {
            String str = (String) entry.getKey();
            AbstractC8168 abstractC8168 = (AbstractC8168) entry.getValue();
            switch (abstractC8168.mo13581()) {
                case 1:
                    objValueOf = Boolean.valueOf(((C8167) abstractC8168).f22507);
                    break;
                case 2:
                    objValueOf = Integer.valueOf(((C8164) abstractC8168).f22504);
                    break;
                case 3:
                    objValueOf = Float.valueOf(((C8165) abstractC8168).f22505);
                    break;
                case 4:
                    objValueOf = Long.valueOf(((C8177) abstractC8168).f22546);
                    break;
                case 5:
                    objValueOf = Double.valueOf(((C8166) abstractC8168).f22506);
                    break;
                case 6:
                    C8180 c8180 = (C8180) abstractC8168;
                    objValueOf = c8180.f22553 ? AbstractC3056.m6667(this, c8180, this.f22517) : c8180.f22556;
                    break;
                case 7:
                    C8169 c8169 = (C8169) abstractC8168;
                    objValueOf = c8169.f22553 ? AbstractC3056.m6691(this, c8169, this.f22517) : c8169.f22556;
                    break;
                case 8:
                    C8176 c8176 = (C8176) abstractC8168;
                    objValueOf = c8176.f22553 ? AbstractC3056.m6669(this, c8176, this.f22517) : ((C8176) abstractC8168).f22556;
                    break;
                default:
                    objValueOf = null;
                    break;
            }
            if (objValueOf != null) {
                map.put(str, objValueOf);
            }
        }
        return map;
    }

    @Override // android.content.SharedPreferences
    public final synchronized boolean getBoolean(String str, boolean z) {
        AbstractC8168 abstractC8168 = (AbstractC8168) this.f22534.get(str);
        if (abstractC8168 != null) {
            z = abstractC8168.mo13580();
        }
        return z;
    }

    @Override // android.content.SharedPreferences
    public final synchronized float getFloat(String str, float f) {
        AbstractC8168 abstractC8168 = (AbstractC8168) this.f22534.get(str);
        if (abstractC8168 != null) {
            f = abstractC8168.mo13579();
        }
        return f;
    }

    @Override // android.content.SharedPreferences
    public final synchronized int getInt(String str, int i) {
        AbstractC8168 abstractC8168 = (AbstractC8168) this.f22534.get(str);
        if (abstractC8168 != null) {
            i = abstractC8168.mo13578();
        }
        return i;
    }

    @Override // android.content.SharedPreferences
    public final synchronized long getLong(String str, long j) {
        AbstractC8168 abstractC8168 = (AbstractC8168) this.f22534.get(str);
        if (abstractC8168 != null) {
            j = abstractC8168.mo13577();
        }
        return j;
    }

    @Override // android.content.SharedPreferences
    public final synchronized String getString(String str, String str2) {
        AbstractC8168 abstractC8168 = (AbstractC8168) this.f22534.get(str);
        if (abstractC8168 == null) {
            return str2;
        }
        if (abstractC8168.mo13581() == 6) {
            C8180 c8180 = (C8180) abstractC8168;
            if (c8180.f22553) {
                String strM6667 = AbstractC3056.m6667(this, c8180, this.f22517);
                if (strM6667 != null && !strM6667.isEmpty()) {
                    c8180.f22556 = strM6667;
                    c8180.f22553 = false;
                    return strM6667;
                }
                remove(str);
                return str2;
            }
        }
        return abstractC8168.mo13576();
    }

    @Override // android.content.SharedPreferences
    public final Set getStringSet(String str, Set set) {
        Set set2;
        synchronized (this) {
            set2 = (Set) m13619(str);
        }
        return set2 != null ? set2 : set;
    }

    @Override // android.content.SharedPreferences.Editor
    public final synchronized SharedPreferences.Editor putBoolean(String str, boolean z) {
        try {
            m13616(str);
            AbstractC8168 abstractC8168 = (AbstractC8168) this.f22534.get(str);
            if (abstractC8168 != null && abstractC8168.mo13581() != 1) {
                remove(str);
                abstractC8168 = null;
            }
            C8167 c8167 = (C8167) abstractC8168;
            if (c8167 == null) {
                m13625(str, f22512[1], (byte) 1);
                C0137 c0137 = this.f22537;
                int i = c0137.f596;
                c0137.m578(z ? (byte) 1 : (byte) 0);
                m13622();
                this.f22534.put(str, new C8167(i, z));
                m13618(str);
            } else if (c8167.f22507 != z) {
                c8167.f22507 = z;
                m13623(z ? (byte) 1 : (byte) 0, c8167.f22508);
                m13618(str);
            }
        } catch (Throwable th) {
            throw th;
        }
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public final synchronized SharedPreferences.Editor putFloat(String str, float f) {
        try {
            m13616(str);
            AbstractC8168 abstractC8168 = (AbstractC8168) this.f22534.get(str);
            if (abstractC8168 != null && abstractC8168.mo13581() != 3) {
                remove(str);
                abstractC8168 = null;
            }
            C8165 c8165 = (C8165) abstractC8168;
            if (c8165 == null) {
                m13625(str, f22512[3], (byte) 3);
                C0137 c0137 = this.f22537;
                int i = c0137.f596;
                int iFloatToRawIntBits = Float.floatToRawIntBits(f);
                C4484 c4484 = this.f22517;
                if (c4484 != null) {
                    c4484.m9062(iFloatToRawIntBits);
                }
                c0137.m569(iFloatToRawIntBits);
                m13622();
                this.f22534.put(str, new C8165(i, f));
                m13618(str);
            } else if (c8165.f22505 != f) {
                int iFloatToRawIntBits2 = Float.floatToRawIntBits(f);
                C4484 c44842 = this.f22517;
                if (c44842 != null) {
                    c44842.m9062(iFloatToRawIntBits2);
                }
                long jM581 = ((long) (this.f22537.m581(c8165.f22508) ^ iFloatToRawIntBits2)) & 4294967295L;
                c8165.f22505 = f;
                m13626(iFloatToRawIntBits2, c8165.f22508, jM581);
                m13618(str);
            }
        } catch (Throwable th) {
            throw th;
        }
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public final synchronized SharedPreferences.Editor putInt(String str, int i) {
        try {
            m13616(str);
            AbstractC8168 abstractC8168 = (AbstractC8168) this.f22534.get(str);
            if (abstractC8168 != null && abstractC8168.mo13581() != 2) {
                remove(str);
                abstractC8168 = null;
            }
            C8164 c8164 = (C8164) abstractC8168;
            if (c8164 == null) {
                m13625(str, f22512[2], (byte) 2);
                C0137 c0137 = this.f22537;
                int i2 = c0137.f596;
                C4484 c4484 = this.f22517;
                if (c4484 != null) {
                    c4484.m9062(i);
                }
                c0137.m569(i);
                m13622();
                this.f22534.put(str, new C8164(i2, i));
                m13618(str);
            } else if (c8164.f22504 != i) {
                C4484 c44842 = this.f22517;
                if (c44842 != null) {
                    c44842.m9062(i);
                }
                int iM581 = this.f22517 != null ? this.f22537.m581(c8164.f22508) : c8164.f22504;
                c8164.f22504 = i;
                m13626(i, c8164.f22508, ((long) (iM581 ^ i)) & 4294967295L);
                m13618(str);
            }
        } catch (Throwable th) {
            throw th;
        }
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public final synchronized SharedPreferences.Editor putLong(String str, long j) {
        Throwable th;
        SharedPreferencesC8171 sharedPreferencesC8171;
        SharedPreferencesC8171 sharedPreferencesC81712;
        try {
            try {
                m13616(str);
                AbstractC8168 abstractC8168 = (AbstractC8168) this.f22534.get(str);
                if (abstractC8168 != null) {
                    try {
                        if (abstractC8168.mo13581() != 4) {
                            remove(str);
                            abstractC8168 = null;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        sharedPreferencesC8171 = this;
                        throw th;
                    }
                }
                C8177 c8177 = (C8177) abstractC8168;
                if (c8177 != null) {
                    if (c8177.f22546 != j) {
                        C4484 c4484 = this.f22517;
                        if (c4484 != null) {
                            c4484.m9061(j);
                        }
                        long jM580 = j ^ (this.f22517 != null ? this.f22537.m580(c8177.f22508) : c8177.f22546);
                        c8177.f22546 = j;
                        sharedPreferencesC81712 = this;
                        sharedPreferencesC81712.m13627(j, jM580, c8177.f22508);
                        sharedPreferencesC81712.m13618(str);
                    }
                    return sharedPreferencesC81712;
                }
                m13625(str, f22512[4], (byte) 4);
                C0137 c0137 = this.f22537;
                int i = c0137.f596;
                C4484 c44842 = this.f22517;
                if (c44842 != null) {
                    c44842.m9061(j);
                }
                c0137.m574(c0137.f596, j);
                c0137.f596 += 8;
                m13622();
                this.f22534.put(str, new C8177(i, j));
                m13618(str);
                sharedPreferencesC81712 = this;
                return sharedPreferencesC81712;
            } catch (Throwable th3) {
                th = th3;
                sharedPreferencesC8171 = this;
                th = th;
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
        }
    }

    @Override // android.content.SharedPreferences.Editor
    public final synchronized SharedPreferences.Editor putString(String str, String str2) {
        Throwable th;
        SharedPreferencesC8171 sharedPreferencesC8171;
        SharedPreferencesC8171 sharedPreferencesC81712;
        try {
            try {
                m13616(str);
                try {
                } catch (Throwable th2) {
                    th = th2;
                    sharedPreferencesC8171 = this;
                }
            } catch (Throwable th3) {
                th = th3;
                sharedPreferencesC8171 = this;
                th = th;
            }
        } catch (Throwable th4) {
            th = th4;
        }
        if (str2 != null) {
            AbstractC8168 abstractC8168 = (AbstractC8168) this.f22534.get(str);
            if (abstractC8168 != null && abstractC8168.mo13581() != 6) {
                remove(str);
                abstractC8168 = null;
            }
            C8180 c8180 = (C8180) abstractC8168;
            if (c8180 != null && !c8180.f22553 && str2.equals(c8180.f22556)) {
                return this;
            }
            byte[] bytes = str2.isEmpty() ? f22513 : str2.getBytes(StandardCharsets.UTF_8);
            C4484 c4484 = this.f22517;
            if (c4484 != null) {
                bytes = c4484.m9063(bytes);
            }
            byte[] bArr = bytes;
            if (bArr == null) {
                Log.e("FastKV", this.f22519, new Exception("Encrypt failed"));
                return this;
            }
            sharedPreferencesC81712 = this;
            sharedPreferencesC81712.m13621(str, str2, bArr, c8180, (byte) 6);
            sharedPreferencesC81712.m13618(str);
            throw th;
        }
        remove(str);
        sharedPreferencesC81712 = this;
        return sharedPreferencesC81712;
    }

    @Override // android.content.SharedPreferences.Editor
    public final synchronized SharedPreferences.Editor putStringSet(String str, Set set) {
        try {
            if (set == null) {
                remove(str);
            } else {
                m13633(str, set, C8172.f22539);
            }
        } catch (Throwable th) {
            throw th;
        }
        return this;
    }

    @Override // android.content.SharedPreferences
    public synchronized void registerOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        if (onSharedPreferenceChangeListener == null) {
            return;
        }
        if (!this.f22529.contains(onSharedPreferenceChangeListener)) {
            this.f22529.add(onSharedPreferenceChangeListener);
        }
    }

    @Override // android.content.SharedPreferences.Editor
    public final synchronized SharedPreferences.Editor remove(String str) {
        try {
            AbstractC8168 abstractC8168 = (AbstractC8168) this.f22534.get(str);
            if (abstractC8168 != null) {
                this.f22534.remove(str);
                byte bMo13581 = abstractC8168.mo13581();
                String str2 = null;
                if (bMo13581 <= 5) {
                    int iM561 = C0137.m561(str);
                    int i = abstractC8168.f22508;
                    m13630(bMo13581, i - (iM561 + 2), i + f22512[bMo13581]);
                } else {
                    AbstractC8181 abstractC8181 = (AbstractC8181) abstractC8168;
                    m13630(bMo13581, abstractC8181.f22555, abstractC8181.f22508 + abstractC8181.f22554);
                    if (abstractC8181.f22553) {
                        str2 = (String) abstractC8181.f22556;
                    }
                }
                byte b = (byte) (bMo13581 | (-128));
                if (this.f22524 == 0) {
                    this.f22525.putLong(4, this.f22515);
                    this.f22525.put(this.f22523, b);
                    this.f22526.putLong(4, this.f22515);
                    this.f22526.put(this.f22523, b);
                } else {
                    this.f22537.m574(4, this.f22515);
                }
                this.f22523 = 0;
                if (str2 != null) {
                    if (this.f22524 == 0) {
                        AbstractC8170.m13611().execute(new RunnableC0099(this, 22, str2));
                    } else {
                        this.f22536.add(str2);
                    }
                }
                if (this.f22531 >= 8192 || this.f22532.size() >= 100) {
                    AbstractC3055.m6646(this, 0);
                }
                if (this.f22524 != 0 && this.f22514) {
                    m13620();
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return this;
    }

    public final String toString() {
        return "FastKV: path:" + this.f22520 + " name:" + this.f22519;
    }

    @Override // android.content.SharedPreferences
    public synchronized void unregisterOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        this.f22529.remove(onSharedPreferenceChangeListener);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public final synchronized void m13617(String str) {
        if (this.f22529.isEmpty()) {
            return;
        }
        Iterator it = this.f22529.iterator();
        while (it.hasNext()) {
            this.f22530.post(new RunnableC2346(this, (SharedPreferences.OnSharedPreferenceChangeListener) it.next(), str, 11));
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public final void m13618(String str) {
        if (this.f22524 != 0 && this.f22514) {
            m13620();
        }
        m13617(str);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final synchronized Object m13619(String str) {
        AbstractC8168 abstractC8168 = (AbstractC8168) this.f22534.get(str);
        if (abstractC8168 != null && abstractC8168.mo13581() == 8) {
            C8176 c8176 = (C8176) abstractC8168;
            if (!c8176.f22553) {
                return c8176.f22556;
            }
            LinkedHashSet linkedHashSetM6669 = AbstractC3056.m6669(this, c8176, this.f22517);
            if (linkedHashSetM6669 == null) {
                remove(str);
                return null;
            }
            c8176.f22556 = linkedHashSetM6669;
            c8176.f22553 = false;
            return linkedHashSetM6669;
        }
        return null;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final boolean m13620() {
        int i = this.f22524;
        if (i == 1) {
            this.f22527.execute(new RunnableC8178(this, 0));
            return true;
        }
        if (i == 2) {
            return AbstractC3056.m6705(this);
        }
        return true;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final void m13621(String str, Object obj, byte[] bArr, AbstractC8181 abstractC8181, byte b) {
        if (abstractC8181 == null) {
            int iM13624 = m13624(str, bArr, b);
            if (iM13624 > 0) {
                int length = bArr.length;
                int i = this.f22538;
                this.f22534.put(str, b == 6 ? new C8180(i, iM13624, (String) obj, length, false) : b == 7 ? new C8169(i, iM13624, obj, length, false) : new C8176(i, iM13624, obj, length, false));
                m13622();
                return;
            }
            return;
        }
        if (abstractC8181.f22553 || abstractC8181.f22554 != bArr.length) {
            int iM136242 = m13624(str, bArr, abstractC8181.mo13581());
            if (iM136242 > 0) {
                String str2 = abstractC8181.f22553 ? (String) abstractC8181.f22556 : null;
                m13630(abstractC8181.mo13581(), abstractC8181.f22555, abstractC8181.f22508 + abstractC8181.f22554);
                abstractC8181.f22555 = this.f22538;
                abstractC8181.f22508 = iM136242;
                abstractC8181.f22553 = false;
                abstractC8181.f22556 = obj;
                abstractC8181.f22554 = bArr.length;
                m13622();
                if (this.f22531 >= 8192 || this.f22532.size() >= 100) {
                    AbstractC3055.m6646(this, 0);
                }
                if (str2 != null) {
                    if (this.f22524 == 0) {
                        AbstractC8170.m13611().execute(new RunnableC0099(this, 22, str2));
                        return;
                    } else {
                        this.f22536.add(str2);
                        return;
                    }
                }
                return;
            }
            return;
        }
        int i2 = abstractC8181.f22508;
        int length2 = bArr.length;
        this.f22515 ^= this.f22537.m565(i2, length2);
        C0137 c0137 = this.f22537;
        c0137.f596 = i2;
        c0137.m570(bArr);
        long jM565 = this.f22515 ^ this.f22537.m565(i2, length2);
        this.f22515 = jM565;
        if (this.f22524 == 0) {
            this.f22525.putInt(0, -1);
            this.f22525.putLong(4, this.f22515);
            this.f22525.position(i2);
            this.f22525.put(bArr);
            MappedByteBuffer mappedByteBuffer = this.f22525;
            int i3 = this.f22516 - 12;
            if (this.f22517 != null) {
                i3 |= 1073741824;
            }
            mappedByteBuffer.putInt(0, i3);
            this.f22526.putLong(4, this.f22515);
            this.f22526.position(i2);
            this.f22526.put(bArr);
        } else {
            this.f22537.m574(4, jM565);
        }
        abstractC8181.f22556 = obj;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪哲世兰苏, reason: contains not printable characters */
    public final void m13622() {
        this.f22515 ^= this.f22537.m565(this.f22538, this.f22535);
        int i = this.f22516 - 12;
        if (this.f22517 != null) {
            i |= 1073741824;
        }
        if (this.f22524 == 0) {
            this.f22525.putInt(0, -1);
            m13631(this.f22525);
            this.f22525.putInt(0, i);
            this.f22526.putInt(0, i);
            m13631(this.f22526);
        } else {
            this.f22537.m573(0, i);
            this.f22537.m574(4, this.f22515);
        }
        this.f22523 = 0;
        this.f22535 = 0;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪哲世苏兰, reason: contains not printable characters */
    public final void m13623(byte b, int i) {
        long jM6701 = this.f22515 ^ AbstractC3056.m6701(i, 1L);
        this.f22515 = jM6701;
        if (this.f22524 == 0) {
            this.f22525.putLong(4, jM6701);
            this.f22525.put(i, b);
            this.f22526.putLong(4, this.f22515);
            this.f22526.put(i, b);
        } else {
            this.f22537.m574(4, jM6701);
        }
        ((byte[]) this.f22537.f594)[i] = b;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final int m13624(String str, byte[] bArr, byte b) {
        boolean z = bArr.length >= 65535;
        if (z) {
            if (b == 6) {
                b = 9;
            } else if (b == 7) {
                b = 10;
            } else if (b == 8) {
                b = 11;
            }
        }
        m13625(str, (z ? 4 : 2) + bArr.length, b);
        C0137 c0137 = this.f22537;
        if (z) {
            c0137.m569(bArr.length);
        } else {
            short length = (short) bArr.length;
            byte[] bArr2 = (byte[]) c0137.f594;
            int i = c0137.f596;
            int i2 = i + 1;
            c0137.f596 = i2;
            bArr2[i] = (byte) length;
            c0137.f596 = i + 2;
            bArr2[i2] = (byte) (length >> 8);
        }
        C0137 c01372 = this.f22537;
        int i3 = c01372.f596;
        c01372.m570(bArr);
        return i3;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public final boolean m13625(String str, int i, byte b) {
        C4484 c4484 = this.f22517;
        if (c4484 != null) {
            byte[] bArrM9063 = c4484.m9063(str.getBytes(StandardCharsets.UTF_8));
            int length = bArrM9063.length;
            m13629(b, length, i);
            this.f22537.m578((byte) length);
            C0137 c0137 = this.f22537;
            System.arraycopy(bArrM9063, 0, (byte[]) c0137.f594, c0137.f596, length);
            this.f22537.f596 += length;
            return true;
        }
        int iM561 = C0137.m561(str);
        m13629(b, iM561, i);
        this.f22537.m578((byte) iM561);
        int length2 = str.length();
        C0137 c01372 = this.f22537;
        if (iM561 != length2) {
            c01372.m571(str);
            return true;
        }
        str.getBytes(0, iM561, (byte[]) c01372.f594, c01372.f596);
        this.f22537.f596 += iM561;
        return true;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏世兰, reason: contains not printable characters */
    public final void m13626(int i, int i2, long j) {
        long jM6701 = AbstractC3056.m6701(i2, j) ^ this.f22515;
        this.f22515 = jM6701;
        if (this.f22524 == 0) {
            this.f22525.putLong(4, jM6701);
            this.f22525.putInt(i2, i);
            this.f22526.putLong(4, this.f22515);
            this.f22526.putInt(i2, i);
        } else {
            this.f22537.m574(4, jM6701);
        }
        this.f22537.m573(i2, i);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final void m13627(long j, long j2, int i) {
        long jM6701 = AbstractC3056.m6701(i, j2) ^ this.f22515;
        this.f22515 = jM6701;
        if (this.f22524 == 0) {
            this.f22525.putLong(4, jM6701);
            this.f22525.putLong(i, j);
            this.f22526.putLong(4, this.f22515);
            this.f22526.putLong(i, j);
        } else {
            this.f22537.m574(4, jM6701);
        }
        this.f22537.m574(i, j);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
    public final synchronized void m13628(String str, byte[] bArr) {
        Throwable th;
        SharedPreferencesC8171 sharedPreferencesC8171;
        SharedPreferencesC8171 sharedPreferencesC81712;
        try {
            try {
                m13616(str);
            } catch (Throwable th2) {
                th = th2;
                sharedPreferencesC8171 = this;
                th = th;
                throw th;
            }
            try {
                if (bArr == null) {
                    remove(str);
                    sharedPreferencesC81712 = this;
                } else {
                    AbstractC8168 abstractC8168 = (AbstractC8168) this.f22534.get(str);
                    if (abstractC8168 != null && abstractC8168.mo13581() != 7) {
                        remove(str);
                        abstractC8168 = null;
                    }
                    C8169 c8169 = (C8169) abstractC8168;
                    C4484 c4484 = this.f22517;
                    sharedPreferencesC81712 = this;
                    sharedPreferencesC81712.m13621(str, bArr, c4484 != null ? c4484.m9063(bArr) : bArr, c8169, (byte) 7);
                    sharedPreferencesC81712.m13618(str);
                }
            } catch (Throwable th3) {
                th = th3;
                sharedPreferencesC8171 = this;
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
    public final void m13629(byte b, int i, int i2) {
        if (i > 255) {
            C5880.m11230("key's length must less than 256");
            return;
        }
        int i3 = i + 2 + i2;
        this.f22535 = i3;
        int length = ((byte[]) this.f22537.f594).length;
        int i4 = this.f22516 + i3;
        if (i4 >= length) {
            int i5 = this.f22531;
            if (i5 <= i3 || i5 <= 8192) {
                int iM6685 = AbstractC3056.m6685(length, i4);
                byte[] bArr = new byte[iM6685];
                System.arraycopy((byte[]) this.f22537.f594, 0, bArr, 0, this.f22516);
                this.f22537.f594 = bArr;
                if (this.f22524 == 0) {
                    MappedByteBuffer mappedByteBufferM6653 = AbstractC3056.m6653(this.f22522, iM6685);
                    MappedByteBuffer mappedByteBufferM66532 = AbstractC3056.m6653(this.f22521, iM6685);
                    if (mappedByteBufferM6653 == null || mappedByteBufferM66532 == null) {
                        Log.e("FastKV", this.f22519, new Exception("map failed"));
                        int i6 = this.f22516 - 12;
                        if (this.f22517 != null) {
                            i6 |= 1073741824;
                        }
                        this.f22537.m573(0, i6);
                        this.f22537.m574(4, this.f22515);
                        AbstractC3056.m6710(this);
                    } else {
                        this.f22525 = mappedByteBufferM6653;
                        this.f22526 = mappedByteBufferM66532;
                    }
                }
            } else {
                AbstractC3055.m6646(this, i3);
            }
        }
        int i7 = this.f22516;
        this.f22538 = i7;
        this.f22516 = this.f22535 + i7;
        C0137 c0137 = this.f22537;
        c0137.f596 = i7;
        c0137.m578(b);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰世哲, reason: contains not printable characters */
    public final void m13630(byte b, int i, int i2) {
        this.f22531 = (i2 - i) + this.f22531;
        C8175 c8175 = new C8175();
        c8175.f22544 = i;
        c8175.f22543 = i2;
        this.f22532.add(c8175);
        byte b2 = (byte) (b | (-128));
        byte[] bArr = (byte[]) this.f22537.f594;
        this.f22515 = ((((long) (bArr[i] ^ b2)) & 255) << ((i & 7) << 3)) ^ this.f22515;
        bArr[i] = b2;
        this.f22523 = i;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰哲世, reason: contains not printable characters */
    public final void m13631(MappedByteBuffer mappedByteBuffer) {
        mappedByteBuffer.putLong(4, this.f22515);
        int i = this.f22523;
        if (i != 0) {
            mappedByteBuffer.put(i, ((byte[]) this.f22537.f594)[i]);
        }
        if (this.f22535 != 0) {
            mappedByteBuffer.position(this.f22538);
            mappedByteBuffer.put((byte[]) this.f22537.f594, this.f22538, this.f22535);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0023 A[Catch: all -> 0x001a, TRY_ENTER, TryCatch #2 {all -> 0x001a, blocks: (B:6:0x000f, B:8:0x0015, B:14:0x0023, B:16:0x0036, B:17:0x0039, B:25:0x0064), top: B:44:0x000f }] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0056 A[Catch: all -> 0x0080, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x0080, blocks: (B:3:0x0001, B:12:0x001f, B:19:0x0056, B:23:0x0060, B:26:0x0067), top: B:40:0x0001 }] */
    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲世兰, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized void m13632(java.lang.String r9, double r10) {
        /*
            r8 = this;
            monitor-enter(r8)
            m13616(r9)     // Catch: java.lang.Throwable -> L80
            java.util.HashMap r0 = r8.f22534     // Catch: java.lang.Throwable -> L80
            java.lang.Object r0 = r0.get(r9)     // Catch: java.lang.Throwable -> L80
            飘花落叶言楪兰子苏哲世.飘花落叶言子楪世苏兰哲 r0 = (p251.AbstractC8168) r0     // Catch: java.lang.Throwable -> L80
            r1 = 5
            if (r0 == 0) goto L1f
            byte r2 = r0.mo13581()     // Catch: java.lang.Throwable -> L1a
            if (r2 == r1) goto L1f
            r8.remove(r9)     // Catch: java.lang.Throwable -> L1a
            r0 = 0
            goto L1f
        L1a:
            r0 = move-exception
            r9 = r0
            r2 = r8
            goto L8a
        L1f:
            飘花落叶言楪兰子苏哲世.飘花落叶言子楪世哲兰苏 r0 = (p251.C8166) r0     // Catch: java.lang.Throwable -> L80
            if (r0 != 0) goto L56
            int[] r0 = p251.SharedPreferencesC8171.f22512     // Catch: java.lang.Throwable -> L1a
            r0 = r0[r1]     // Catch: java.lang.Throwable -> L1a
            r8.m13625(r9, r0, r1)     // Catch: java.lang.Throwable -> L1a
            androidx.appcompat.widget.飘花落叶言子世苏楪哲兰 r0 = r8.f22537     // Catch: java.lang.Throwable -> L1a
            int r1 = r0.f596     // Catch: java.lang.Throwable -> L1a
            long r2 = java.lang.Double.doubleToRawLongBits(r10)     // Catch: java.lang.Throwable -> L1a
            kotlin.reflect.jvm.internal.impl.descriptors.飘花落叶言子楪兰哲世苏 r4 = r8.f22517     // Catch: java.lang.Throwable -> L1a
            if (r4 == 0) goto L39
            r4.m9061(r2)     // Catch: java.lang.Throwable -> L1a
        L39:
            int r4 = r0.f596     // Catch: java.lang.Throwable -> L1a
            r0.m574(r4, r2)     // Catch: java.lang.Throwable -> L1a
            int r2 = r0.f596     // Catch: java.lang.Throwable -> L1a
            int r2 = r2 + 8
            r0.f596 = r2     // Catch: java.lang.Throwable -> L1a
            r8.m13622()     // Catch: java.lang.Throwable -> L1a
            java.util.HashMap r0 = r8.f22534     // Catch: java.lang.Throwable -> L1a
            飘花落叶言楪兰子苏哲世.飘花落叶言子楪世哲兰苏 r2 = new 飘花落叶言楪兰子苏哲世.飘花落叶言子楪世哲兰苏     // Catch: java.lang.Throwable -> L1a
            r2.<init>(r1, r10)     // Catch: java.lang.Throwable -> L1a
            r0.put(r9, r2)     // Catch: java.lang.Throwable -> L1a
            r8.m13618(r9)     // Catch: java.lang.Throwable -> L1a
        L54:
            r2 = r8
            goto L88
        L56:
            double r1 = r0.f22506     // Catch: java.lang.Throwable -> L80
            int r1 = (r1 > r10 ? 1 : (r1 == r10 ? 0 : -1))
            if (r1 == 0) goto L54
            long r3 = java.lang.Double.doubleToRawLongBits(r10)     // Catch: java.lang.Throwable -> L83
            kotlin.reflect.jvm.internal.impl.descriptors.飘花落叶言子楪兰哲世苏 r1 = r8.f22517     // Catch: java.lang.Throwable -> L80
            if (r1 == 0) goto L67
            r1.m9061(r3)     // Catch: java.lang.Throwable -> L1a
        L67:
            androidx.appcompat.widget.飘花落叶言子世苏楪哲兰 r1 = r8.f22537     // Catch: java.lang.Throwable -> L80
            int r2 = r0.f22508     // Catch: java.lang.Throwable -> L80
            long r1 = r1.m580(r2)     // Catch: java.lang.Throwable -> L80
            long r5 = r3 ^ r1
            r0.f22506 = r10     // Catch: java.lang.Throwable -> L80
            int r7 = r0.f22508     // Catch: java.lang.Throwable -> L80
            r2 = r8
            r2.m13627(r3, r5, r7)     // Catch: java.lang.Throwable -> L7d
            r2.m13618(r9)     // Catch: java.lang.Throwable -> L7d
            goto L88
        L7d:
            r0 = move-exception
        L7e:
            r9 = r0
            goto L8a
        L80:
            r0 = move-exception
            r2 = r8
            goto L7e
        L83:
            r0 = move-exception
            r2 = r8
            r8 = r0
            r9 = r8
            goto L8a
        L88:
            monitor-exit(r2)
            return
        L8a:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L7d
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: p251.SharedPreferencesC8171.m13632(java.lang.String, double):void");
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世, reason: contains not printable characters */
    public final synchronized void m13633(String str, Object obj, C8172 c8172) {
        SharedPreferencesC8171 sharedPreferencesC8171;
        Throwable th;
        byte[] bArrM13634;
        try {
            try {
                m13616(str);
                if (c8172 == null) {
                    throw new IllegalArgumentException("Encoder is null");
                }
                if (!this.f22518.containsKey("StringSet")) {
                    throw new IllegalArgumentException("Encoder hasn't been registered");
                }
                try {
                    if (obj == null) {
                        remove(str);
                        return;
                    }
                    AbstractC8168 abstractC8168 = null;
                    try {
                        try {
                            bArrM13634 = C8172.m13634(obj);
                        } catch (Throwable th2) {
                            sharedPreferencesC8171 = this;
                            th = th2;
                        }
                    } catch (Exception e) {
                        Log.e("FastKV", this.f22519, e);
                        bArrM13634 = null;
                    }
                    if (bArrM13634 == null) {
                        remove(str);
                        return;
                    }
                    AbstractC8168 abstractC81682 = (AbstractC8168) this.f22534.get(str);
                    if (abstractC81682 == null || abstractC81682.mo13581() == 8) {
                        abstractC8168 = abstractC81682;
                    } else {
                        remove(str);
                    }
                    C8176 c8176 = (C8176) abstractC8168;
                    int iM561 = C0137.m561("StringSet");
                    C0137 c0137 = new C0137(iM561 + 1 + bArrM13634.length);
                    c0137.m578((byte) iM561);
                    c0137.m571("StringSet");
                    c0137.m570(bArrM13634);
                    byte[] bArrM9063 = (byte[]) c0137.f594;
                    C4484 c4484 = this.f22517;
                    if (c4484 != null) {
                        bArrM9063 = c4484.m9063(bArrM9063);
                    }
                    byte[] bArr = bArrM9063;
                    if (bArr == null) {
                        return;
                    }
                    m13621(str, obj, bArr, c8176, (byte) 8);
                    m13618(str);
                    return;
                } catch (Throwable th3) {
                    th = th3;
                    sharedPreferencesC8171 = this;
                }
            } catch (Throwable th4) {
                th = th4;
            }
        } catch (Throwable th5) {
            th = th5;
            sharedPreferencesC8171 = this;
        }
        th = th;
        throw th;
    }

    @Override // android.content.SharedPreferences
    public final SharedPreferences.Editor edit() {
        return this;
    }
}
