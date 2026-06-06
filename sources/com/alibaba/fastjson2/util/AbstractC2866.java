package com.alibaba.fastjson2.util;

import androidx.activity.AbstractC0053;
import androidx.collection.C0276;
import androidx.profileinstaller.AbstractC2442;
import com.alibaba.fastjson2.AbstractC2898;
import com.alibaba.fastjson2.AbstractC2932;
import com.alibaba.fastjson2.C2942;
import com.alibaba.fastjson2.InterfaceC2915;
import com.alibaba.fastjson2.JSONArray;
import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONObject;
import com.alibaba.fastjson2.JSONReader$Feature;
import com.alibaba.fastjson2.reader.C2724;
import com.alibaba.fastjson2.reader.C2801;
import com.alibaba.fastjson2.reader.InterfaceC2787;
import java.io.IOException;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Proxy;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.text.NumberFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Calendar;
import java.util.Collection;
import java.util.Collections;
import java.util.Currency;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Hashtable;
import java.util.IdentityHashMap;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.OptionalDouble;
import java.util.OptionalInt;
import java.util.OptionalLong;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.UUID;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedDeque;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ConcurrentSkipListMap;
import java.util.concurrent.ConcurrentSkipListSet;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.Function;
import java.util.function.IntFunction;
import java.util.function.LongFunction;
import java.util.function.ObjIntConsumer;
import java.util.function.Supplier;
import java.util.function.ToIntFunction;
import java.util.function.ToLongFunction;
import p383.AbstractC9029;

/* JADX INFO: renamed from: com.alibaba.fastjson2.util.飘花落叶言子苏楪世哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2866 {

    /* JADX INFO: renamed from: 飘花落叶言子世哲楪苏兰, reason: contains not printable characters */
    public static final ConcurrentHashMap f9031;

    /* JADX INFO: renamed from: 飘花落叶言子世楪兰哲苏, reason: contains not printable characters */
    public static final BigInteger f9032;

    /* JADX INFO: renamed from: 飘花落叶言子世楪兰苏哲, reason: contains not printable characters */
    public static final BigInteger f9033;

    /* JADX INFO: renamed from: 飘花落叶言子世楪哲兰苏, reason: contains not printable characters */
    public static final BigInteger f9034;

    /* JADX INFO: renamed from: 飘花落叶言子世楪哲苏兰, reason: contains not printable characters */
    public static final BigInteger f9035;

    /* JADX INFO: renamed from: 飘花落叶言子世楪苏兰哲, reason: contains not printable characters */
    public static final MethodType f9036;

    /* JADX INFO: renamed from: 飘花落叶言子世楪苏哲兰, reason: contains not printable characters */
    public static final MethodType f9037;

    /* JADX INFO: renamed from: 飘花落叶言子世苏兰哲楪, reason: contains not printable characters */
    public static final IdentityHashMap f9038;

    /* JADX INFO: renamed from: 飘花落叶言子世苏兰楪哲, reason: contains not printable characters */
    public static final AtomicReferenceFieldUpdater f9039;

    /* JADX INFO: renamed from: 飘花落叶言子世苏哲兰楪, reason: contains not printable characters */
    public static final C2823 f9040;

    /* JADX INFO: renamed from: 飘花落叶言子世苏哲楪兰, reason: contains not printable characters */
    public static volatile MethodHandle f9041;

    /* JADX INFO: renamed from: 飘花落叶言子世苏楪兰哲, reason: contains not printable characters */
    public static final BigInteger f9042;

    /* JADX INFO: renamed from: 飘花落叶言子世苏楪哲兰, reason: contains not printable characters */
    public static final BigInteger f9043;

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public static final C2829 f9044;

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public static final Class f9045;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public static final Class f9048;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static final Class f9049;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世哲苏, reason: contains not printable characters */
    public static final MethodType f9050;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世苏哲, reason: contains not printable characters */
    public static final MethodType f9051;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰哲世苏, reason: contains not printable characters */
    public static final MethodType f9052;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰哲苏世, reason: contains not printable characters */
    public static final MethodType f9053;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰苏世哲, reason: contains not printable characters */
    public static final MethodType f9054;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰苏哲世, reason: contains not printable characters */
    public static final MethodType f9055;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲世兰苏, reason: contains not printable characters */
    public static final MethodType f9056;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲世苏兰, reason: contains not printable characters */
    public static final MethodType f9057;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public static final MethodType f9058;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public static final MethodType f9059;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏世兰, reason: contains not printable characters */
    public static final MethodType f9060;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public static final MethodType f9061;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
    public static final MethodType f9062;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
    public static final MethodType f9063;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰世哲, reason: contains not printable characters */
    public static final MethodType f9064;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰哲世, reason: contains not printable characters */
    public static final MethodType f9065;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲世兰, reason: contains not printable characters */
    public static final MethodType f9066;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世, reason: contains not printable characters */
    public static final MethodType f9067;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public static final Class f9047 = Collections.singleton(1).getClass();

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public static final Class f9046 = Collections.singletonList(1).getClass();

    static {
        Collections.unmodifiableCollection(new ArrayList()).getClass();
        f9045 = Collections.unmodifiableList(new ArrayList()).getClass();
        Collections.unmodifiableSet(new HashSet()).getClass();
        Collections.unmodifiableSortedSet(new TreeSet()).getClass();
        Collections.unmodifiableNavigableSet(new TreeSet()).getClass();
        f9044 = new C2829(List.class, String.class);
        f9063 = MethodType.methodType(Supplier.class);
        f9062 = MethodType.methodType(Function.class);
        f9066 = MethodType.methodType(ToIntFunction.class);
        f9067 = MethodType.methodType(ToLongFunction.class);
        MethodType.methodType(ObjIntConsumer.class);
        f9064 = MethodType.methodType(IntFunction.class);
        f9065 = MethodType.methodType(LongFunction.class);
        f9057 = MethodType.methodType(BiFunction.class);
        f9056 = MethodType.methodType(BiConsumer.class);
        Class cls = Void.TYPE;
        f9060 = MethodType.methodType(cls, Object.class, Object.class);
        f9061 = MethodType.methodType(Object.class);
        f9058 = MethodType.methodType((Class<?>) Object.class, (Class<?>) Object.class);
        Class cls2 = Integer.TYPE;
        f9059 = MethodType.methodType((Class<?>) cls2, (Class<?>) Object.class);
        Class cls3 = Long.TYPE;
        f9051 = MethodType.methodType((Class<?>) cls3, (Class<?>) Object.class);
        MethodType.methodType(cls, Object.class, cls2);
        f9050 = MethodType.methodType((Class<?>) Object.class, (Class<?>) cls3);
        f9054 = MethodType.methodType((Class<?>) cls, (Class<?>) cls3);
        f9055 = MethodType.methodType(Object.class, Object.class, Object.class);
        f9052 = MethodType.methodType(cls);
        f9053 = MethodType.methodType((Class<?>) cls, (Class<?>) cls2);
        f9037 = MethodType.methodType((Class<?>) cls, (Class<?>) String.class);
        f9036 = MethodType.methodType((Class<?>) Object.class, (Class<?>) cls2);
        f9035 = BigInteger.valueOf(-2147483648L);
        f9034 = BigInteger.valueOf(2147483647L);
        f9033 = BigInteger.valueOf(Long.MIN_VALUE);
        f9032 = BigInteger.valueOf(Long.MAX_VALUE);
        f9043 = BigInteger.valueOf(-9007199254740991L);
        f9042 = BigInteger.valueOf(9007199254740991L);
        f9040 = new C2823();
        f9039 = AtomicReferenceFieldUpdater.newUpdater(C2823.class, char[].class, "飘花落叶言子楪世苏哲兰");
        f9038 = new IdentityHashMap();
        f9031 = new ConcurrentHashMap();
        Class clsM5884 = m5884("com.alibaba.fastjson.JSONObject");
        f9049 = clsM5884;
        if (clsM5884 != null) {
            try {
                clsM5884.getDeclaredField("map").setAccessible(true);
            } catch (Throwable unused) {
            }
        }
        f9048 = m5884("com.alibaba.fastjson.JSONArray");
        IdentityHashMap identityHashMap = f9038;
        identityHashMap.put(Byte.TYPE, "B");
        identityHashMap.put(Short.TYPE, "S");
        identityHashMap.put(cls2, "I");
        identityHashMap.put(cls3, "J");
        identityHashMap.put(Float.TYPE, "F");
        identityHashMap.put(Double.TYPE, "D");
        identityHashMap.put(Character.TYPE, "C");
        identityHashMap.put(Boolean.TYPE, "Z");
        identityHashMap.put(Object[].class, "[O");
        identityHashMap.put(Object[][].class, "[[O");
        identityHashMap.put(byte[].class, "[B");
        identityHashMap.put(byte[][].class, "[[B");
        identityHashMap.put(short[].class, "[S");
        identityHashMap.put(short[][].class, "[[S");
        identityHashMap.put(int[].class, "[I");
        identityHashMap.put(int[][].class, "[[I");
        identityHashMap.put(long[].class, "[J");
        identityHashMap.put(long[][].class, "[[J");
        identityHashMap.put(float[].class, "[F");
        identityHashMap.put(float[][].class, "[[F");
        identityHashMap.put(double[].class, "[D");
        identityHashMap.put(double[][].class, "[[D");
        identityHashMap.put(char[].class, "[C");
        identityHashMap.put(char[][].class, "[[C");
        identityHashMap.put(boolean[].class, "[Z");
        identityHashMap.put(boolean[][].class, "[[Z");
        identityHashMap.put(Byte[].class, "[Byte");
        identityHashMap.put(Byte[][].class, "[[Byte");
        identityHashMap.put(Short[].class, "[Short");
        identityHashMap.put(Short[][].class, "[[Short");
        identityHashMap.put(Integer[].class, "[Integer");
        identityHashMap.put(Integer[][].class, "[[Integer");
        identityHashMap.put(Long[].class, "[Long");
        identityHashMap.put(Long[][].class, "[[Long");
        identityHashMap.put(Float[].class, "[Float");
        identityHashMap.put(Float[][].class, "[[Float");
        identityHashMap.put(Double[].class, "[Double");
        identityHashMap.put(Double[][].class, "[[Double");
        identityHashMap.put(Character[].class, "[Character");
        identityHashMap.put(Character[][].class, "[[Character");
        identityHashMap.put(Boolean[].class, "[Boolean");
        identityHashMap.put(Boolean[][].class, "[[Boolean");
        identityHashMap.put(String[].class, "[String");
        identityHashMap.put(String[][].class, "[[String");
        identityHashMap.put(BigDecimal[].class, "[BigDecimal");
        identityHashMap.put(BigDecimal[][].class, "[[BigDecimal");
        identityHashMap.put(BigInteger[].class, "[BigInteger");
        identityHashMap.put(BigInteger[][].class, "[[BigInteger");
        identityHashMap.put(UUID[].class, "[UUID");
        identityHashMap.put(UUID[][].class, "[[UUID");
        identityHashMap.put(Object.class, "Object");
        identityHashMap.put(HashMap.class, "M");
        ConcurrentHashMap concurrentHashMap = f9031;
        concurrentHashMap.put("HashMap", HashMap.class);
        concurrentHashMap.put("java.util.HashMap", HashMap.class);
        identityHashMap.put(LinkedHashMap.class, "LM");
        concurrentHashMap.put("LinkedHashMap", LinkedHashMap.class);
        concurrentHashMap.put("java.util.LinkedHashMap", LinkedHashMap.class);
        identityHashMap.put(TreeMap.class, "TM");
        concurrentHashMap.put("TreeMap", TreeMap.class);
        identityHashMap.put(ArrayList.class, "A");
        concurrentHashMap.put("ArrayList", ArrayList.class);
        concurrentHashMap.put("java.util.ArrayList", ArrayList.class);
        identityHashMap.put(LinkedList.class, "LA");
        concurrentHashMap.put("LA", LinkedList.class);
        concurrentHashMap.put("LinkedList", LinkedList.class);
        concurrentHashMap.put("java.util.LinkedList", LinkedList.class);
        concurrentHashMap.put("java.util.concurrent.ConcurrentLinkedQueue", ConcurrentLinkedQueue.class);
        concurrentHashMap.put("java.util.concurrent.ConcurrentLinkedDeque", ConcurrentLinkedDeque.class);
        identityHashMap.put(HashSet.class, "HashSet");
        identityHashMap.put(TreeSet.class, "TreeSet");
        identityHashMap.put(LinkedHashSet.class, "LinkedHashSet");
        identityHashMap.put(ConcurrentHashMap.class, "ConcurrentHashMap");
        identityHashMap.put(ConcurrentLinkedQueue.class, "ConcurrentLinkedQueue");
        identityHashMap.put(ConcurrentLinkedDeque.class, "ConcurrentLinkedDeque");
        identityHashMap.put(JSONObject.class, "JSONObject");
        identityHashMap.put(JSONArray.class, "JSONArray");
        identityHashMap.put(Currency.class, "Currency");
        identityHashMap.put(TimeUnit.class, "TimeUnit");
        Class[] clsArr = {Object.class, Cloneable.class, AutoCloseable.class, Exception.class, RuntimeException.class, IllegalAccessError.class, IllegalAccessException.class, IllegalArgumentException.class, IllegalMonitorStateException.class, IllegalStateException.class, IllegalThreadStateException.class, IndexOutOfBoundsException.class, InstantiationError.class, InstantiationException.class, InternalError.class, InterruptedException.class, LinkageError.class, NegativeArraySizeException.class, NoClassDefFoundError.class, NoSuchFieldError.class, NoSuchFieldException.class, NoSuchMethodError.class, NoSuchMethodException.class, NullPointerException.class, NumberFormatException.class, OutOfMemoryError.class, SecurityException.class, StackOverflowError.class, StringIndexOutOfBoundsException.class, TypeNotPresentException.class, VerifyError.class, StackTraceElement.class, Hashtable.class, TreeMap.class, IdentityHashMap.class, WeakHashMap.class, HashSet.class, LinkedHashSet.class, TreeSet.class, LinkedList.class, TimeUnit.class, ConcurrentHashMap.class, AtomicInteger.class, AtomicLong.class, Collections.EMPTY_MAP.getClass(), Boolean.class, Character.class, Byte.class, Short.class, Integer.class, Long.class, Float.class, Double.class, Number.class, String.class, BigDecimal.class, BigInteger.class, BitSet.class, Calendar.class, Date.class, Locale.class, UUID.class, Currency.class, SimpleDateFormat.class, JSONObject.class, JSONArray.class, ConcurrentSkipListMap.class, ConcurrentSkipListSet.class};
        for (int i = 0; i < 68; i++) {
            Class cls4 = clsArr[i];
            ConcurrentHashMap concurrentHashMap2 = f9031;
            concurrentHashMap2.put(cls4.getSimpleName(), cls4);
            concurrentHashMap2.put(cls4.getName(), cls4);
            f9038.put(cls4, cls4.getSimpleName());
        }
        ConcurrentHashMap concurrentHashMap3 = f9031;
        concurrentHashMap3.put("JO10", JSONObject1O.class);
        concurrentHashMap3.put("[O", Object[].class);
        concurrentHashMap3.put("[Ljava.lang.Object;", Object[].class);
        concurrentHashMap3.put("[java.lang.Object", Object[].class);
        concurrentHashMap3.put("[Object", Object[].class);
        concurrentHashMap3.put("StackTraceElement", StackTraceElement.class);
        concurrentHashMap3.put("[StackTraceElement", StackTraceElement[].class);
        String[] strArr = {"java.util.Collections$UnmodifiableMap", "java.util.Collections$UnmodifiableCollection"};
        for (int i2 = 0; i2 < 2; i2++) {
            Class clsM58842 = m5884(strArr[i2]);
            f9031.put(clsM58842.getName(), clsM58842);
        }
        Class cls5 = f9049;
        if (cls5 != null) {
            ConcurrentHashMap concurrentHashMap4 = f9031;
            concurrentHashMap4.putIfAbsent("JO1", cls5);
            concurrentHashMap4.putIfAbsent(cls5.getName(), cls5);
        }
        Class cls6 = f9048;
        if (cls6 != null) {
            ConcurrentHashMap concurrentHashMap5 = f9031;
            concurrentHashMap5.putIfAbsent("JA1", cls6);
            concurrentHashMap5.putIfAbsent(cls6.getName(), cls6);
        }
        IdentityHashMap identityHashMap2 = f9038;
        identityHashMap2.put(new HashMap().keySet().getClass(), "Set");
        identityHashMap2.put(new LinkedHashMap().keySet().getClass(), "Set");
        identityHashMap2.put(new TreeMap().keySet().getClass(), "Set");
        identityHashMap2.put(new ConcurrentHashMap().keySet().getClass(), "Set");
        identityHashMap2.put(new ConcurrentSkipListMap().keySet().getClass(), "Set");
        ConcurrentHashMap concurrentHashMap6 = f9031;
        concurrentHashMap6.put("Set", HashSet.class);
        identityHashMap2.put(new HashMap().values().getClass(), "List");
        identityHashMap2.put(new LinkedHashMap().values().getClass(), "List");
        identityHashMap2.put(new TreeMap().values().getClass(), "List");
        identityHashMap2.put(new ConcurrentHashMap().values().getClass(), "List");
        identityHashMap2.put(new ConcurrentSkipListMap().values().getClass(), "List");
        concurrentHashMap6.put("List", ArrayList.class);
        concurrentHashMap6.put("java.util.ImmutableCollections$Map1", HashMap.class);
        concurrentHashMap6.put("java.util.ImmutableCollections$MapN", LinkedHashMap.class);
        concurrentHashMap6.put("java.util.ImmutableCollections$Set12", LinkedHashSet.class);
        concurrentHashMap6.put("java.util.ImmutableCollections$SetN", LinkedHashSet.class);
        concurrentHashMap6.put("java.util.ImmutableCollections$List12", ArrayList.class);
        concurrentHashMap6.put("java.util.ImmutableCollections$ListN", ArrayList.class);
        concurrentHashMap6.put("java.util.ImmutableCollections$SubList", ArrayList.class);
        for (Map.Entry entry : identityHashMap2.entrySet()) {
            f9031.putIfAbsent((String) entry.getValue(), (Class) entry.getKey());
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子世兰哲楪苏, reason: contains not printable characters */
    public static boolean m5853(int i, String str) {
        int length;
        int length2;
        if (str != null && (length2 = (length = str.length()) - i) >= 7 && length2 <= 25) {
            int i2 = i;
            int i3 = 0;
            while (i < length) {
                char cCharAt = str.charAt(i);
                if (cCharAt == '.' || i == length - 1) {
                    int i4 = cCharAt == '.' ? i : i + 1;
                    int i5 = i4 - i2;
                    if (i5 == 1) {
                        char cCharAt2 = str.charAt(i4 - 1);
                        if (cCharAt2 < '0' || cCharAt2 > '9') {
                            return false;
                        }
                    } else {
                        if (i5 != 2) {
                            if (i5 != 3) {
                                return false;
                            }
                            char cCharAt3 = str.charAt(i4 - 3);
                            char cCharAt4 = str.charAt(i4 - 2);
                            char cCharAt5 = str.charAt(i4 - 1);
                            if (cCharAt3 >= '0' && cCharAt3 <= '2' && cCharAt4 >= '0' && cCharAt4 <= '9' && cCharAt5 >= '0' && cCharAt5 <= '9') {
                                if ((cCharAt5 - '0') + AbstractC0053.m142(cCharAt4, 48, 10, (cCharAt3 - '0') * 100) > 255) {
                                }
                            }
                            return false;
                        }
                        char cCharAt6 = str.charAt(i4 - 2);
                        char cCharAt7 = str.charAt(i4 - 1);
                        if (cCharAt6 < '0' || cCharAt6 > '9' || cCharAt7 < '0' || cCharAt7 > '9') {
                            return false;
                        }
                    }
                    if (cCharAt == '.') {
                        i3++;
                        i2 = i + 1;
                    }
                }
                i++;
            }
            if (i3 == 3) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:105:0x010d, code lost:
    
        return r16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x0131, code lost:
    
        if (r6 <= 0) goto L149;
     */
    /* JADX WARN: Code restructure failed: missing block: B:120:0x0135, code lost:
    
        if (r6 >= 8) goto L150;
     */
    /* JADX WARN: Code restructure failed: missing block: B:121:0x0137, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:149:?, code lost:
    
        return r16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:150:?, code lost:
    
        return r16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x002a, code lost:
    
        r16 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x00ae, code lost:
    
        return r16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x00e7, code lost:
    
        return r16;
     */
    /* JADX INFO: renamed from: 飘花落叶言子世兰哲苏楪, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean m5854(java.lang.String r17) {
        /*
            Method dump skipped, instruction units count: 313
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson2.util.AbstractC2866.m5854(java.lang.String):boolean");
    }

    /* JADX INFO: renamed from: 飘花落叶言子世兰楪哲苏, reason: contains not printable characters */
    public static short m5855(Object obj) {
        if (obj == null) {
            return (short) 0;
        }
        if (obj instanceof Short) {
            return ((Short) obj).shortValue();
        }
        if (obj instanceof Number) {
            return (byte) ((Number) obj).shortValue();
        }
        if (!(obj instanceof String)) {
            C0276.m849("can not cast to byte");
            return (short) 0;
        }
        String str = (String) obj;
        if (str.isEmpty() || "null".equals(str)) {
            return (short) 0;
        }
        return Short.parseShort(str);
    }

    /* JADX INFO: renamed from: 飘花落叶言子世兰楪苏哲, reason: contains not printable characters */
    public static Short m5856(Object obj) {
        if (obj == null || (obj instanceof Short)) {
            return (Short) obj;
        }
        if (obj instanceof Number) {
            return Short.valueOf(((Number) obj).shortValue());
        }
        if (!(obj instanceof String)) {
            C0276.m849("can not cast to byte");
            return null;
        }
        String str = (String) obj;
        if (str.isEmpty() || "null".equals(str)) {
            return null;
        }
        return Short.valueOf(Short.parseShort(str));
    }

    /* JADX INFO: renamed from: 飘花落叶言子世兰苏哲楪, reason: contains not printable characters */
    public static String m5857(char c, char c2) {
        return (c < ' ' || c > '~' || c2 < ' ' || c2 > '~') ? new String(new char[]{c, c2}) : AbstractC2819.f8779[(c2 - ' ') + ((c - ' ') * 95)];
    }

    /* JADX INFO: renamed from: 飘花落叶言子世兰苏楪哲, reason: contains not printable characters */
    public static String m5858(char c) {
        String[] strArr = AbstractC2819.f8780;
        return c < strArr.length ? strArr[c] : Character.toString(c);
    }

    /* JADX INFO: renamed from: 飘花落叶言子世哲兰楪苏, reason: contains not printable characters */
    public static Long m5859(Object obj) {
        if (obj == null || (obj instanceof Long)) {
            return (Long) obj;
        }
        if (obj instanceof String) {
            String str = (String) obj;
            if (str.isEmpty() || "null".equals(str)) {
                return null;
            }
        }
        return Long.valueOf(m5860(obj));
    }

    /* JADX INFO: renamed from: 飘花落叶言子世哲兰苏楪, reason: contains not printable characters */
    public static long m5860(Object obj) {
        if (obj == null) {
            return 0L;
        }
        if (obj instanceof Long) {
            return ((Long) obj).longValue();
        }
        if (obj instanceof Number) {
            return ((Number) obj).longValue();
        }
        if (!(obj instanceof String)) {
            C0276.m849(AbstractC2442.m4571(obj, new StringBuilder("can not cast to long from ")));
            return 0L;
        }
        String str = (String) obj;
        if (!str.isEmpty() && !"null".equals(str)) {
            try {
                if (str.lastIndexOf(44) == str.length() - 4 && str.indexOf(46) == -1) {
                    return NumberFormat.getNumberInstance().parse(str).longValue();
                }
            } catch (ParseException unused) {
            }
            if (AbstractC2848.m5643(str)) {
                return Long.parseLong(str);
            }
            C0276.m849("parseLong error ".concat(str));
        }
        return 0L;
    }

    /* JADX INFO: renamed from: 飘花落叶言子世哲楪兰苏, reason: contains not printable characters */
    public static Instant m5861(Object obj) {
        AbstractC2898 abstractC2898M6046;
        if (obj == null) {
            return null;
        }
        if (obj instanceof Instant) {
            return (Instant) obj;
        }
        if (obj instanceof Date) {
            return ((Date) obj).toInstant();
        }
        if (obj instanceof ZonedDateTime) {
            return ((ZonedDateTime) obj).toInstant();
        }
        if (!(obj instanceof String)) {
            if (obj instanceof Map) {
                return (Instant) C2724.f8291.mo5462((Map) obj, 0L);
            }
            C0276.m849(AbstractC2442.m4571(obj, new StringBuilder("can not cast to Date from ")));
            return null;
        }
        String str = (String) obj;
        if (str.isEmpty() || "null".equals(str)) {
            return null;
        }
        if (str.charAt(0) != '\"') {
            abstractC2898M6046 = AbstractC2898.m6046("\"" + str + '\"');
        } else {
            abstractC2898M6046 = AbstractC2898.m6046(str);
        }
        return (Instant) abstractC2898M6046.mo6094(Instant.class);
    }

    /* JADX INFO: renamed from: 飘花落叶言子世哲楪苏兰, reason: contains not printable characters */
    public static float m5862(Object obj) {
        if (obj == null) {
            return 0.0f;
        }
        if (obj instanceof Float) {
            return ((Float) obj).floatValue();
        }
        if (obj instanceof Number) {
            return ((Number) obj).floatValue();
        }
        if (!(obj instanceof String)) {
            C0276.m849("can not cast to decimal");
            return 0.0f;
        }
        String str = (String) obj;
        if (str.isEmpty() || "null".equals(str)) {
            return 0.0f;
        }
        return Float.parseFloat(str);
    }

    /* JADX INFO: renamed from: 飘花落叶言子世哲苏兰楪, reason: contains not printable characters */
    public static Integer m5863(Object obj) {
        if (obj == null || (obj instanceof Integer)) {
            return (Integer) obj;
        }
        if (obj instanceof Number) {
            return Integer.valueOf(((Number) obj).intValue());
        }
        if (obj instanceof String) {
            String str = (String) obj;
            if (str.isEmpty() || "null".equals(str)) {
                return null;
            }
            return Integer.valueOf(Integer.parseInt(str));
        }
        if ((obj instanceof Map) && ((Map) obj).isEmpty()) {
            return null;
        }
        if (obj instanceof Boolean) {
            return Integer.valueOf(((Boolean) obj).booleanValue() ? 1 : 0);
        }
        C0276.m849("can not cast to integer");
        return null;
    }

    /* JADX INFO: renamed from: 飘花落叶言子世哲苏楪兰, reason: contains not printable characters */
    public static int m5864(Object obj) {
        if (obj == null) {
            return 0;
        }
        if (obj instanceof Integer) {
            return ((Integer) obj).intValue();
        }
        if (obj instanceof Number) {
            return ((Number) obj).intValue();
        }
        if (!(obj instanceof String)) {
            C0276.m849("can not cast to int");
            return 0;
        }
        String str = (String) obj;
        if (!str.isEmpty() && !"null".equals(str)) {
            try {
                if (str.lastIndexOf(44) == str.length() - 4 && str.indexOf(46) == -1) {
                    return NumberFormat.getNumberInstance().parse(str).intValue();
                }
            } catch (ParseException unused) {
            }
            if (AbstractC2848.m5643(str)) {
                return Integer.parseInt(str);
            }
            C0276.m849("parseInt error, ".concat(str));
        }
        return 0;
    }

    /* JADX INFO: renamed from: 飘花落叶言子世楪兰哲苏, reason: contains not printable characters */
    public static boolean m5865(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof Boolean) {
            return ((Boolean) obj).booleanValue();
        }
        if (obj instanceof String) {
            String str = (String) obj;
            if (str.isEmpty() || "null".equals(str)) {
                return false;
            }
            return Boolean.parseBoolean(str);
        }
        if (obj instanceof Number) {
            int iIntValue = ((Number) obj).intValue();
            if (iIntValue == 1) {
                return true;
            }
            if (iIntValue == 0) {
                return false;
            }
        }
        C0276.m849("can not cast to boolean");
        return false;
    }

    /* JADX INFO: renamed from: 飘花落叶言子世楪兰苏哲, reason: contains not printable characters */
    public static Boolean m5866(Object obj) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof Boolean) {
            return (Boolean) obj;
        }
        if (obj instanceof String) {
            String str = (String) obj;
            if (str.isEmpty() || "null".equals(str)) {
                return null;
            }
            return Boolean.valueOf(Boolean.parseBoolean(str));
        }
        if (obj instanceof Number) {
            int iIntValue = ((Number) obj).intValue();
            if (iIntValue == 1) {
                return Boolean.TRUE;
            }
            if (iIntValue == 0) {
                return Boolean.FALSE;
            }
        }
        C0276.m849("can not cast to boolean");
        return null;
    }

    /* JADX INFO: renamed from: 飘花落叶言子世楪哲兰苏, reason: contains not printable characters */
    public static BigInteger m5867(Object obj) {
        if (obj == null || (obj instanceof BigInteger)) {
            return (BigInteger) obj;
        }
        if ((obj instanceof Byte) || (obj instanceof Short) || (obj instanceof Integer) || (obj instanceof Long)) {
            return BigInteger.valueOf(((Number) obj).longValue());
        }
        if (!(obj instanceof String)) {
            C0276.m849("can not cast to bigint");
            return null;
        }
        String str = (String) obj;
        if (str.isEmpty() || "null".equals(str)) {
            return null;
        }
        return new BigInteger(str);
    }

    /* JADX INFO: renamed from: 飘花落叶言子世楪哲苏兰, reason: contains not printable characters */
    public static BigDecimal m5868(String str) {
        Function function;
        if (str == null || str.isEmpty() || "null".equals(str)) {
            return null;
        }
        ToIntFunction toIntFunction = AbstractC2853.f8924;
        if (toIntFunction == null || toIntFunction.applyAsInt(str) != 0 || (function = AbstractC2853.f8925) == null) {
            char[] cArrM5725 = AbstractC2853.m5725(str);
            return m5887(0, cArrM5725.length, cArrM5725);
        }
        byte[] bArr = (byte[]) function.apply(str);
        return m5888(0, bArr, bArr.length);
    }

    /* JADX INFO: renamed from: 飘花落叶言子世楪苏兰哲, reason: contains not printable characters */
    public static BigDecimal m5869(Object obj) {
        if (obj == null || (obj instanceof BigDecimal)) {
            return (BigDecimal) obj;
        }
        if ((obj instanceof Byte) || (obj instanceof Short) || (obj instanceof Integer) || (obj instanceof Long)) {
            return BigDecimal.valueOf(((Number) obj).longValue());
        }
        if (!(obj instanceof String)) {
            return (BigDecimal) m5882(BigDecimal.class, obj);
        }
        String str = (String) obj;
        if (str.isEmpty() || "null".equals(str)) {
            return null;
        }
        return new BigDecimal(str);
    }

    /* JADX INFO: renamed from: 飘花落叶言子世楪苏哲兰, reason: contains not printable characters */
    public static BigDecimal m5870(double d) {
        byte[] bArr = new byte[24];
        return m5888(0, bArr, AbstractC2826.m5629(bArr, 0, d));
    }

    /* JADX INFO: renamed from: 飘花落叶言子世苏兰哲楪, reason: contains not printable characters */
    public static Float m5871(Object obj) {
        if (obj == null || (obj instanceof Float)) {
            return (Float) obj;
        }
        if (obj instanceof Number) {
            return Float.valueOf(((Number) obj).floatValue());
        }
        if (!(obj instanceof String)) {
            C0276.m849("can not cast to decimal");
            return null;
        }
        String str = (String) obj;
        if (str.isEmpty() || "null".equals(str)) {
            return null;
        }
        return Float.valueOf(Float.parseFloat(str));
    }

    /* JADX INFO: renamed from: 飘花落叶言子世苏兰楪哲, reason: contains not printable characters */
    public static double m5872(Object obj) {
        if (obj == null) {
            return 0.0d;
        }
        if (obj instanceof Double) {
            return ((Double) obj).doubleValue();
        }
        if (obj instanceof Number) {
            return ((Number) obj).doubleValue();
        }
        if (obj instanceof String) {
            String str = (String) obj;
            if (str.isEmpty() || "null".equals(str)) {
                return 0.0d;
            }
            return Double.parseDouble(str);
        }
        boolean z = obj instanceof Collection;
        if ((z && ((Collection) obj).isEmpty()) || ((obj instanceof Map) && ((Map) obj).isEmpty())) {
            return 0.0d;
        }
        if (z) {
            Collection collection = (Collection) obj;
            if (collection.size() == 1) {
                Object next = collection.iterator().next();
                if (next instanceof Number) {
                    return ((Number) next).doubleValue();
                }
                if (next instanceof String) {
                    return Double.parseDouble((String) next);
                }
            }
        }
        C0276.m849("can not cast to double");
        return 0.0d;
    }

    /* JADX INFO: renamed from: 飘花落叶言子世苏哲兰楪, reason: contains not printable characters */
    public static Double m5873(Object obj) {
        if (obj == null || (obj instanceof Double)) {
            return (Double) obj;
        }
        if (obj instanceof Number) {
            return Double.valueOf(((Number) obj).doubleValue());
        }
        if (!(obj instanceof String)) {
            C0276.m849("can not cast to double");
            return null;
        }
        String str = (String) obj;
        if (str.isEmpty() || "null".equals(str)) {
            return null;
        }
        return Double.valueOf(Double.parseDouble(str));
    }

    /* JADX INFO: renamed from: 飘花落叶言子世苏哲楪兰, reason: contains not printable characters */
    public static Date m5874(Object obj) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof Date) {
            return (Date) obj;
        }
        if (obj instanceof Instant) {
            return new Date(((Instant) obj).toEpochMilli());
        }
        if (obj instanceof ZonedDateTime) {
            return new Date(((ZonedDateTime) obj).toInstant().toEpochMilli());
        }
        if (obj instanceof LocalDate) {
            return new Date(((LocalDate) obj).atStartOfDay(ZoneId.systemDefault()).toInstant().toEpochMilli());
        }
        if (obj instanceof LocalDateTime) {
            return new Date(((LocalDateTime) obj).atZone(ZoneId.systemDefault()).toInstant().toEpochMilli());
        }
        if (obj instanceof String) {
            return AbstractC2865.m5823((String) obj);
        }
        if ((obj instanceof Long) || (obj instanceof Integer)) {
            return new Date(((Number) obj).longValue());
        }
        if (obj instanceof Map) {
            Object obj2 = ((Map) obj).get("$date");
            if (obj2 instanceof String) {
                return AbstractC2865.m5823((String) obj2);
            }
        }
        C0276.m849(AbstractC2442.m4571(obj, new StringBuilder("can not cast to Date from ")));
        return null;
    }

    /* JADX INFO: renamed from: 飘花落叶言子世苏楪兰哲, reason: contains not printable characters */
    public static byte m5875(Object obj) {
        if (obj == null) {
            return (byte) 0;
        }
        if (obj instanceof Byte) {
            return ((Byte) obj).byteValue();
        }
        if (obj instanceof Number) {
            return ((Number) obj).byteValue();
        }
        if (!(obj instanceof String)) {
            C0276.m849("can not cast to byte");
            return (byte) 0;
        }
        String str = (String) obj;
        if (str.isEmpty() || "null".equals(str)) {
            return (byte) 0;
        }
        return Byte.parseByte(str);
    }

    /* JADX INFO: renamed from: 飘花落叶言子世苏楪哲兰, reason: contains not printable characters */
    public static Byte m5876(Object obj) {
        if (obj == null || (obj instanceof Byte)) {
            return (Byte) obj;
        }
        if (obj instanceof Number) {
            return Byte.valueOf(((Number) obj).byteValue());
        }
        if (!(obj instanceof String)) {
            C0276.m849("can not cast to byte");
            return null;
        }
        String str = (String) obj;
        if (str.isEmpty() || "null".equals(str)) {
            return null;
        }
        return Byte.valueOf(Byte.parseByte(str));
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public static double m5877(int i, int i2, long j) {
        long jNumberOfLeadingZeros = ((long) (64 - Long.numberOfLeadingZeros(j))) - ((long) Math.ceil(((double) i2) * 3.321928094887362d));
        if (jNumberOfLeadingZeros < -1076) {
            return ((double) i) * 0.0d;
        }
        if (jNumberOfLeadingZeros > 1025) {
            return ((double) i) * Double.POSITIVE_INFINITY;
        }
        if (i2 == 0) {
            return ((double) i) * j;
        }
        int i3 = ((int) jNumberOfLeadingZeros) - 56;
        if (9 - Long.numberOfLeadingZeros(AbstractC2859.m5732(i3, i2, j)) >= (-1076) - i3) {
            return Math.scalb(r7 | 1, i3) * ((double) i);
        }
        return Math.scalb(((long) Long.signum(r7 & ((1 << r1) - 1))) | (r7 >> r1) | 1, -1076) * ((double) i);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public static int m5878(Object obj, Object obj2) {
        BigDecimal bigDecimal;
        BigDecimal bigDecimal2;
        Class<?> cls = obj.getClass();
        Class<?> cls2 = obj2.getClass();
        if (cls == cls2) {
            return ((Comparable) obj).compareTo(obj2);
        }
        if (cls == BigDecimal.class) {
            if (cls2 == Integer.class || cls2 == Long.class) {
                obj2 = BigDecimal.valueOf(((Number) obj2).longValue());
            } else if (cls2 == Float.class || cls2 == Double.class) {
                obj2 = BigDecimal.valueOf(((Number) obj2).doubleValue());
            } else if (cls2 == BigInteger.class) {
                bigDecimal = new BigDecimal((BigInteger) obj2);
                obj2 = bigDecimal;
            }
        } else if (cls == BigInteger.class) {
            if (cls2 == Integer.class || cls2 == Long.class) {
                obj2 = BigInteger.valueOf(((Number) obj2).longValue());
            } else {
                if (cls2 == Float.class || cls2 == Double.class) {
                    obj2 = BigDecimal.valueOf(((Number) obj2).doubleValue());
                    bigDecimal2 = new BigDecimal((BigInteger) obj);
                } else if (cls2 == BigDecimal.class) {
                    bigDecimal2 = new BigDecimal((BigInteger) obj);
                }
                obj = bigDecimal2;
            }
        } else if (cls == Long.class) {
            if (cls2 == Integer.class) {
                return Long.compare(((Long) obj).longValue(), ((Integer) obj2).intValue());
            }
            if (cls2 == BigDecimal.class) {
                obj = BigDecimal.valueOf(((Long) obj).longValue());
            } else {
                if (cls2 == Float.class || cls2 == Double.class) {
                    return Double.compare(((Long) obj).longValue(), ((Number) obj2).doubleValue());
                }
                if (cls2 == BigInteger.class) {
                    obj = BigInteger.valueOf(((Long) obj).longValue());
                } else if (cls2 == String.class) {
                    obj = BigDecimal.valueOf(((Long) obj).longValue());
                    bigDecimal = new BigDecimal((String) obj2);
                    obj2 = bigDecimal;
                }
            }
        } else if (cls == Integer.class) {
            if (cls2 == Long.class) {
                return Long.compare(((Integer) obj).intValue(), ((Long) obj2).longValue());
            }
            if (cls2 == BigDecimal.class) {
                obj = BigDecimal.valueOf(((Integer) obj).intValue());
            } else if (cls2 == BigInteger.class) {
                obj = BigInteger.valueOf(((Integer) obj).intValue());
            } else {
                if (cls2 == Float.class || cls2 == Double.class) {
                    return Double.compare(((Integer) obj).intValue(), ((Number) obj2).doubleValue());
                }
                if (cls2 == String.class) {
                    obj = BigDecimal.valueOf(((Integer) obj).intValue());
                    bigDecimal = new BigDecimal((String) obj2);
                    obj2 = bigDecimal;
                }
            }
        } else if (cls == Double.class) {
            if (cls2 == Integer.class || cls2 == Long.class || cls2 == Float.class) {
                return Double.compare(((Double) obj).doubleValue(), ((Number) obj2).doubleValue());
            }
            if (cls2 == BigDecimal.class) {
                obj = BigDecimal.valueOf(((Double) obj).doubleValue());
            } else {
                if (cls2 == String.class) {
                    obj = BigDecimal.valueOf(((Double) obj).doubleValue());
                    bigDecimal = new BigDecimal((String) obj2);
                } else if (cls2 == BigInteger.class) {
                    obj = BigDecimal.valueOf(((Double) obj).doubleValue());
                    bigDecimal = new BigDecimal((BigInteger) obj2);
                }
                obj2 = bigDecimal;
            }
        } else if (cls == Float.class) {
            if (cls2 == Integer.class || cls2 == Long.class || cls2 == Double.class) {
                return Double.compare(((Float) obj).floatValue(), ((Number) obj2).doubleValue());
            }
            if (cls2 == BigDecimal.class) {
                obj = BigDecimal.valueOf(((Float) obj).floatValue());
            } else {
                if (cls2 == String.class) {
                    obj = BigDecimal.valueOf(((Float) obj).floatValue());
                    bigDecimal = new BigDecimal((String) obj2);
                } else if (cls2 == BigInteger.class) {
                    obj = BigDecimal.valueOf(((Float) obj).floatValue());
                    bigDecimal = new BigDecimal((BigInteger) obj2);
                }
                obj2 = bigDecimal;
            }
        } else if (cls == String.class) {
            String str = (String) obj;
            if (cls2 == Integer.class || cls2 == Long.class) {
                try {
                    return Long.compare(Long.parseLong(str), ((Number) obj2).longValue());
                } catch (NumberFormatException unused) {
                    obj = new BigDecimal(str);
                    obj2 = BigDecimal.valueOf(((Number) obj2).longValue());
                }
            } else {
                if (cls2 == Float.class || cls2 == Double.class) {
                    return Double.compare(Double.parseDouble(str), ((Number) obj2).doubleValue());
                }
                if (cls2 == BigInteger.class) {
                    obj = new BigInteger(str);
                } else if (cls2 == BigDecimal.class) {
                    obj = new BigDecimal(str);
                }
            }
        }
        return ((Comparable) obj).compareTo(obj2);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public static Object m5879(Object obj, Type type, C2801 c2801) throws IOException {
        if (type instanceof Class) {
            return m5881(obj, (Class) type, c2801);
        }
        if (obj instanceof Collection) {
            return c2801.m5588(type, false).mo5424((Collection) obj, 0L);
        }
        if (obj instanceof Map) {
            return c2801.m5588(type, false).mo5462((Map) obj, 0L);
        }
        String strM6317 = InterfaceC2915.m6317(obj);
        if (strM6317 == null || strM6317.isEmpty()) {
            return null;
        }
        C2801 c2801M6329 = AbstractC2932.m6329();
        C2942 c2942 = new C2942(c2801M6329);
        long j = JSONReader$Feature.FieldBased.mask;
        InterfaceC2787 interfaceC2787M5588 = c2801M6329.m5588(type, false);
        AbstractC2898 abstractC2898M6047 = AbstractC2898.m6047(strM6317, c2942);
        try {
            Object objMo5418 = interfaceC2787M5588.mo5418(abstractC2898M6047, type, null, 0L);
            if (abstractC2898M6047.f9198 != null) {
                abstractC2898M6047.m6137(objMo5418);
            }
            if (abstractC2898M6047.f9191 != 26 && (c2942.f9318 & JSONReader$Feature.IgnoreCheckClose.mask) == 0) {
                throw new JSONException(abstractC2898M6047.mo6124("input not end"));
            }
            abstractC2898M6047.close();
            return objMo5418;
        } finally {
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public static Object m5880(Object obj, Type type) {
        return m5879(obj, type, AbstractC2932.m6329());
    }

    /* JADX WARN: Removed duplicated region for block: B:93:0x013d  */
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object m5881(java.lang.Object r11, java.lang.Class r12, com.alibaba.fastjson2.reader.C2801 r13) {
        /*
            Method dump skipped, instruction units count: 616
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson2.util.AbstractC2866.m5881(java.lang.Object, java.lang.Class, com.alibaba.fastjson2.reader.飘花落叶言楪子苏哲兰世):java.lang.Object");
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static Object m5882(Class cls, Object obj) {
        return m5881(obj, cls, AbstractC2932.m6329());
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世哲苏, reason: contains not printable characters */
    public static Object m5883(JSONObject jSONObject, Class cls) {
        MethodHandle methodHandleFindStatic = f9041;
        if (methodHandleFindStatic == null) {
            try {
                Class<?> cls2 = Class.forName("java.lang.reflect.Proxy");
                methodHandleFindStatic = AbstractC2853.m5723(cls2).findStatic(cls2, "newProxyInstance", MethodType.methodType(Object.class, ClassLoader.class, Class[].class, InvocationHandler.class));
                f9041 = methodHandleFindStatic;
            } catch (Throwable unused) {
            }
        }
        try {
            return (Object) methodHandleFindStatic.invokeExact(cls.getClassLoader(), new Class[]{cls}, jSONObject);
        } catch (Throwable th) {
            C0276.m842(AbstractC9029.m14588(cls, "create proxy error : "), th);
            return null;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: 飘花落叶言子楪兰世苏哲, reason: contains not printable characters */
    public static Class m5884(String str) {
        if (str.length() >= 192) {
            return null;
        }
        byte b = -1;
        switch (str.hashCode()) {
            case -2073921873:
                if (str.equals("java.util.OptionalInt")) {
                    b = 0;
                }
                break;
            case -2056817302:
                if (str.equals("java.lang.Integer")) {
                    b = 1;
                }
                break;
            case -2010664371:
                if (str.equals("java.io.IOException")) {
                    b = 2;
                }
                break;
            case -1939501217:
                if (str.equals("Object")) {
                    b = 3;
                }
                break;
            case -1932803762:
                if (str.equals("HashMap")) {
                    b = 4;
                }
                break;
            case -1932797868:
                if (str.equals("HashSet")) {
                    b = 5;
                }
                break;
            case -1899270121:
                if (str.equals("java.util.LinkedList")) {
                    b = 6;
                }
                break;
            case -1808118735:
                if (str.equals("String")) {
                    b = 7;
                }
                break;
            case -1671476816:
                if (str.equals("ConcurrentLinkedDeque")) {
                    b = 8;
                }
                break;
            case -1659005919:
                if (str.equals("ConcurrentLinkedQueue")) {
                    b = 9;
                }
                break;
            case -1418007307:
                if (str.equals("LinkedHashMap")) {
                    b = 10;
                }
                break;
            case -1418001413:
                if (str.equals("LinkedHashSet")) {
                    b = 11;
                }
                break;
            case -1402722386:
                if (str.equals("java.util.HashMap")) {
                    b = 12;
                }
                break;
            case -1402716492:
                if (str.equals("java.util.HashSet")) {
                    b = 13;
                }
                break;
            case -1383349348:
                if (str.equals("java.util.Map")) {
                    b = 14;
                }
                break;
            case -1383343454:
                if (str.equals("java.util.Set")) {
                    b = 15;
                }
                break;
            case -1374008726:
                if (str.equals("byte[]")) {
                    b = 16;
                }
                break;
            case -1361632968:
                if (str.equals("char[]")) {
                    b = 17;
                }
                break;
            case -1325958191:
                if (str.equals("double")) {
                    b = 18;
                }
                break;
            case -1114099497:
                if (str.equals("java.util.ArrayList")) {
                    b = 19;
                }
                break;
            case -1097129250:
                if (str.equals("long[]")) {
                    b = 20;
                }
                break;
            case -1074506598:
                if (str.equals("java.util.Collections$SingletonList")) {
                    b = 21;
                }
                break;
            case -958795145:
                if (str.equals("LinkedList")) {
                    b = 22;
                }
                break;
            case -766441794:
                if (str.equals("float[]")) {
                    b = 23;
                }
                break;
            case -761719520:
                if (str.equals("java.util.Optional")) {
                    b = 24;
                }
                break;
            case -530663260:
                if (str.equals("java.lang.Class")) {
                    b = 25;
                }
                break;
            case -413661986:
                if (str.equals("java.util.Collections$EmptyMap")) {
                    b = 26;
                }
                break;
            case -413656092:
                if (str.equals("java.util.Collections$EmptySet")) {
                    b = 27;
                }
                break;
            case -113680546:
                if (str.equals("Calendar")) {
                    b = 28;
                }
                break;
            case 65:
                if (str.equals("A")) {
                    b = 29;
                }
                break;
            case 66:
                if (str.equals("B")) {
                    b = 30;
                }
                break;
            case 67:
                if (str.equals("C")) {
                    b = 31;
                }
                break;
            case 68:
                if (str.equals("D")) {
                    b = 32;
                }
                break;
            case 70:
                if (str.equals("F")) {
                    b = 33;
                }
                break;
            case 73:
                if (str.equals("I")) {
                    b = 34;
                }
                break;
            case 74:
                if (str.equals("J")) {
                    b = 35;
                }
                break;
            case 77:
                if (str.equals("M")) {
                    b = 36;
                }
                break;
            case 79:
                if (str.equals("O")) {
                    b = 37;
                }
                break;
            case 83:
                if (str.equals("S")) {
                    b = 38;
                }
                break;
            case 90:
                if (str.equals("Z")) {
                    b = 39;
                }
                break;
            case 2421:
                if (str.equals("LA")) {
                    b = 40;
                }
                break;
            case 2433:
                if (str.equals("LM")) {
                    b = 41;
                }
                break;
            case 2887:
                if (str.equals("[B")) {
                    b = 42;
                }
                break;
            case 2888:
                if (str.equals("[C")) {
                    b = 43;
                }
                break;
            case 2889:
                if (str.equals("[D")) {
                    b = 44;
                }
                break;
            case 2891:
                if (str.equals("[F")) {
                    b = 45;
                }
                break;
            case 2894:
                if (str.equals("[I")) {
                    b = 46;
                }
                break;
            case 2895:
                if (str.equals("[J")) {
                    b = 47;
                }
                break;
            case 2900:
                if (str.equals("[O")) {
                    b = 48;
                }
                break;
            case 2904:
                if (str.equals("[S")) {
                    b = 49;
                }
                break;
            case 2911:
                if (str.equals("[Z")) {
                    b = 50;
                }
                break;
            case 73612:
                if (str.equals("JO1")) {
                    b = 51;
                }
                break;
            case 77116:
                if (str.equals("Map")) {
                    b = 52;
                }
                break;
            case 83010:
                if (str.equals("Set")) {
                    b = 53;
                }
                break;
            case 104431:
                if (str.equals("int")) {
                    b = 54;
                }
                break;
            case 2122702:
                if (str.equals("Date")) {
                    b = 55;
                }
                break;
            case 2368702:
                if (str.equals("List")) {
                    b = 56;
                }
                break;
            case 2616251:
                if (str.equals("UUID")) {
                    b = 57;
                }
                break;
            case 3039496:
                if (str.equals("byte")) {
                    b = 58;
                }
                break;
            case 3052374:
                if (str.equals("char")) {
                    b = 59;
                }
                break;
            case 3327612:
                if (str.equals("long")) {
                    b = 60;
                }
                break;
            case 61358428:
                if (str.equals("java.util.Collections$EmptyList")) {
                    b = 61;
                }
                break;
            case 64711720:
                if (str.equals("boolean")) {
                    b = 62;
                }
                break;
            case 65821278:
                if (str.equals("java.util.List")) {
                    b = 63;
                }
                break;
            case 97526364:
                if (str.equals("float")) {
                    b = 64;
                }
                break;
            case 100361105:
                if (str.equals("int[]")) {
                    b = 65;
                }
                break;
            case 109413500:
                if (str.equals("short")) {
                    b = 66;
                }
                break;
            case 133021628:
                if (str.equals("java.util.OptionalLong")) {
                    b = 67;
                }
                break;
            case 179563853:
                if (str.equals("java.util.Arrays$ArrayList")) {
                    b = 68;
                }
                break;
            case 398795216:
                if (str.equals("java.lang.Long")) {
                    b = 69;
                }
                break;
            case 578806391:
                if (str.equals("ArrayList")) {
                    b = 70;
                }
                break;
            case 600988612:
                if (str.equals("TreeSet")) {
                    b = 71;
                }
                break;
            case 889669201:
                if (str.equals("java.util.Collections$UnmodifiableRandomAccessList")) {
                    b = 72;
                }
                break;
            case 935176422:
                if (str.equals("java.util.Collections$SingletonSet")) {
                    b = 73;
                }
                break;
            case 1063877011:
                if (str.equals("java.lang.Object")) {
                    b = 74;
                }
                break;
            case 1131069988:
                if (str.equals("java.util.TreeSet")) {
                    b = 75;
                }
                break;
            case 1195259493:
                if (str.equals("java.lang.String")) {
                    b = 76;
                }
                break;
            case 1258621781:
                if (str.equals("java.util.LinkedHashMap")) {
                    b = 77;
                }
                break;
            case 1258627675:
                if (str.equals("java.util.LinkedHashSet")) {
                    b = 78;
                }
                break;
            case 1359468275:
                if (str.equals("double[]")) {
                    b = 79;
                }
                break;
            case 1372295063:
                if (str.equals("ConcurrentHashMap")) {
                    b = 80;
                }
                break;
            case 1645304908:
                if (str.equals("[String")) {
                    b = 81;
                }
                break;
            case 1752376903:
                if (str.equals("JSONObject")) {
                    b = 82;
                }
                break;
            case 2058423690:
                if (str.equals("boolean[]")) {
                    b = 83;
                }
                break;
            case 2067161310:
                if (str.equals("short[]")) {
                    b = 84;
                }
                break;
        }
        Class cls = f9045;
        switch (b) {
            case 0:
                return OptionalInt.class;
            case 1:
                return Integer.class;
            case 2:
                return IOException.class;
            case 3:
            case 37:
            case 74:
                return Object.class;
            case 4:
            case 12:
            case 36:
                return HashMap.class;
            case 5:
            case 13:
                return HashSet.class;
            case 6:
            case 22:
            case 40:
                return LinkedList.class;
            case 7:
            case 76:
                return String.class;
            case 8:
                return ConcurrentLinkedDeque.class;
            case 9:
                return ConcurrentLinkedQueue.class;
            case 10:
            case 41:
            case 77:
                return LinkedHashMap.class;
            case 11:
            case 78:
                return LinkedHashSet.class;
            case 14:
            case 52:
                return Map.class;
            case 15:
            case 53:
                return Set.class;
            case 16:
            case 42:
                return byte[].class;
            case 17:
            case 43:
                return char[].class;
            case 18:
            case 32:
                return Double.TYPE;
            case 19:
            case 29:
            case 70:
                return ArrayList.class;
            case 20:
            case 47:
                return long[].class;
            case 21:
                return f9046;
            case 23:
            case 45:
                return float[].class;
            case 24:
                return Optional.class;
            case 25:
                return Class.class;
            case 26:
                return Collections.EMPTY_MAP.getClass();
            case 27:
                return Collections.EMPTY_SET.getClass();
            case 28:
                return Calendar.class;
            case 30:
            case 58:
                return Byte.TYPE;
            case 31:
            case 59:
                return Character.TYPE;
            case 33:
            case 64:
                return Float.TYPE;
            case 34:
            case 54:
                return Integer.TYPE;
            case 35:
            case 60:
                return Long.TYPE;
            case 38:
            case 66:
                return Short.TYPE;
            case 39:
            case 62:
                return Boolean.TYPE;
            case 44:
            case 79:
                return double[].class;
            case 46:
            case 65:
                return int[].class;
            case 48:
                return Object[].class;
            case 49:
            case 84:
                return short[].class;
            case 50:
            case 83:
                return boolean[].class;
            case 51:
                str = "com.alibaba.fastjson.JSONObject";
                break;
            case 55:
                return Date.class;
            case 56:
            case 63:
                return List.class;
            case 57:
                return UUID.class;
            case 61:
                return Collections.EMPTY_LIST.getClass();
            case 67:
                return OptionalLong.class;
            case 68:
                return Arrays.asList(1).getClass();
            case 69:
                return Long.class;
            case 71:
            case 75:
                return TreeSet.class;
            case 72:
                return cls;
            case 73:
                return f9047;
            case 80:
                return ConcurrentHashMap.class;
            case 81:
                return String[].class;
            case 82:
                return JSONObject.class;
        }
        Class cls2 = (Class) f9031.get(str);
        if (cls2 != null) {
            return cls2;
        }
        if (str.startsWith("java.util.ImmutableCollections$")) {
            try {
                return Class.forName(str);
            } catch (ClassNotFoundException unused) {
                return cls;
            }
        }
        if (str.charAt(0) == 'L' && str.charAt(str.length() - 1) == ';') {
            str = AbstractC0053.m160(1, 1, str);
        }
        if (str.charAt(0) == '[' || str.endsWith("[]")) {
            Class clsM5884 = m5884(str.charAt(0) == '[' ? str.substring(1) : AbstractC0053.m160(2, 0, str));
            if (clsM5884 != null) {
                return Array.newInstance((Class<?>) clsM5884, 0).getClass();
            }
            C0276.m849("load class error ".concat(str));
            return null;
        }
        ClassLoader contextClassLoader = Thread.currentThread().getContextClassLoader();
        if (contextClassLoader != null) {
            try {
                return contextClassLoader.loadClass(str);
            } catch (ClassNotFoundException unused2) {
            }
        }
        try {
            try {
                return InterfaceC2915.class.getClassLoader().loadClass(str);
            } catch (ClassNotFoundException unused3) {
                return null;
            }
        } catch (ClassNotFoundException unused4) {
            return Class.forName(str);
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪兰哲世苏, reason: contains not printable characters */
    public static int m5885(int i, int i2, char[] cArr) {
        int i3;
        int iM5676;
        int i4 = i + i2;
        int i5 = i + 1;
        char c = cArr[i];
        int i6 = AbstractC2848.m5645(c) ? '0' - c : (i2 == 1 || !(c == '-' || c == '+')) ? 1 : 0;
        while (true) {
            i3 = i5 + 1;
            if (i3 < i4 && (iM5676 = AbstractC2848.m5676(i5, cArr)) != -1) {
                if (!(-21474836 <= i6) || !(i6 <= 0)) {
                    break;
                }
                i6 = (i6 * 100) - iM5676;
                i5 += 2;
            } else {
                break;
            }
        }
        if (i5 < i4) {
            char c2 = cArr[i5];
            if (AbstractC2848.m5645(c2)) {
                if ((-214748364 <= i6) & (i6 <= 0)) {
                    i6 = ((i6 * 10) + 48) - c2;
                    i5 = i3;
                }
            }
        }
        if (((i5 == i4) & (i6 <= 0)) && (Integer.MIN_VALUE < i6 || c == '-')) {
            return c == '-' ? i6 : -i6;
        }
        throw new NumberFormatException("parseInt error ".concat(new String(cArr, i5, i2)));
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪兰哲苏世, reason: contains not printable characters */
    public static int m5886(int i, byte[] bArr, int i2) {
        int i3;
        int iM5675;
        int i4 = i + i2;
        int i5 = i + 1;
        byte b = bArr[i];
        int i6 = AbstractC2848.m5645(b) ? 48 - b : (i2 == 1 || !(b == 45 || b == 43)) ? 1 : 0;
        while (true) {
            i3 = i5 + 1;
            if (i3 < i4 && (iM5675 = AbstractC2848.m5675(bArr, i5)) != -1) {
                if (!(-21474836 <= i6) || !(i6 <= 0)) {
                    break;
                }
                i6 = (i6 * 100) - iM5675;
                i5 += 2;
            } else {
                break;
            }
        }
        if (i5 < i4) {
            byte b2 = bArr[i5];
            if (AbstractC2848.m5645(b2)) {
                if ((-214748364 <= i6) & (i6 <= 0)) {
                    i6 = ((i6 * 10) + 48) - b2;
                    i5 = i3;
                }
            }
        }
        if (((i5 == i4) & (i6 <= 0)) && (Integer.MIN_VALUE < i6 || b == 45)) {
            return b == 45 ? i6 : -i6;
        }
        throw new NumberFormatException("parseInt error ".concat(new String(bArr, i5, i2)));
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪兰苏世哲, reason: contains not printable characters */
    public static BigDecimal m5887(int i, int i2, char[] cArr) {
        int i3;
        boolean z;
        if (cArr == null || i2 == 0) {
            return null;
        }
        if (cArr[i] == '-') {
            i3 = i + 1;
            z = true;
        } else {
            i3 = i;
            z = false;
        }
        if (i2 <= 20 || (z && i2 == 21)) {
            int i4 = i + i2;
            int i5 = -1;
            long j = 0;
            int i6 = 0;
            while (i3 < i4) {
                char c = cArr[i3];
                if (c != '.') {
                    if (c >= '0' && c <= '9') {
                        long j2 = j * 10;
                        if (((j | 10) >>> 31) == 0 || j2 / 10 == j) {
                            j = j2 + ((long) (c - '0'));
                            i3++;
                        }
                    }
                    j = -1;
                    break;
                }
                i6++;
                if (i6 > 1) {
                    break;
                }
                i5 = i3;
                i3++;
            }
            if (j >= 0 && i6 <= 1) {
                if (z) {
                    j = -j;
                }
                return BigDecimal.valueOf(j, i5 != -1 ? (i2 - (i5 - i)) - 1 : 0);
            }
        }
        return new BigDecimal(cArr, i, i2);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪兰苏哲世, reason: contains not printable characters */
    public static BigDecimal m5888(int i, byte[] bArr, int i2) {
        int i3;
        boolean z;
        long j;
        char[] cArr;
        if (bArr == null || i2 == 0) {
            return null;
        }
        if (bArr[i] == 45) {
            i3 = i + 1;
            z = true;
        } else {
            i3 = i;
            z = false;
        }
        if (i2 <= 20 || (z && i2 == 21)) {
            int i4 = i + i2;
            int i5 = 0;
            int i6 = -1;
            long j2 = 0;
            while (i3 < i4) {
                byte b = bArr[i3];
                if (b != 46) {
                    j = 0;
                    if (b >= 48 && b <= 57) {
                        long j3 = j2 * 10;
                        if (((j2 | 10) >>> 31) == 0 || j3 / 10 == j2) {
                            j2 = j3 + ((long) (b - 48));
                        }
                    }
                    j2 = -1;
                    break;
                }
                i5++;
                if (i5 > 1) {
                    break;
                }
                i6 = i3;
                i3++;
            }
            j = 0;
            if (j2 >= j && i5 <= 1) {
                if (z) {
                    j2 = -j2;
                }
                return BigDecimal.valueOf(j2, i6 != -1 ? (i2 - (i6 - i)) - 1 : 0);
            }
        }
        if (i == 0 && i2 == bArr.length) {
            cArr = (char[]) AbstractC2818.f8778.apply(bArr);
        } else {
            char[] cArr2 = new char[i2];
            for (int i7 = 0; i7 < i2; i7++) {
                cArr2[i7] = (char) bArr[i + i7];
            }
            cArr = cArr2;
        }
        return new BigDecimal(cArr, 0, cArr.length);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪哲世兰苏, reason: contains not printable characters */
    public static boolean m5889(BigInteger bigInteger) {
        int i;
        long j = AbstractC2853.f8936;
        if (j == -1) {
            return bigInteger.compareTo(f9035) >= 0 && bigInteger.compareTo(f9034) <= 0;
        }
        int[] iArr = (int[]) AbstractC2853.f8919.getObject(bigInteger, j);
        return iArr.length == 0 || (iArr.length == 1 && ((i = iArr[0]) >= 0 || (i == Integer.MIN_VALUE && bigInteger.signum() == -1)));
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪哲世苏兰, reason: contains not printable characters */
    public static boolean m5890(Class cls) {
        if (!cls.isInterface()) {
            return false;
        }
        if (cls.getName().startsWith("java.util.function.")) {
            return true;
        }
        return cls.isAnnotationPresent(FunctionalInterface.class);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public static boolean m5891(BigDecimal bigDecimal) {
        int iScale = bigDecimal.scale();
        if (iScale == 0) {
            return true;
        }
        if (bigDecimal.precision() < 20) {
            long j = AbstractC2853.f8932;
            if (j != -1) {
                long j2 = AbstractC2853.f8919.getLong(bigDecimal, j);
                switch (iScale) {
                    case 1:
                        if (j2 % 10 == 0) {
                        }
                        break;
                    case 2:
                        if (j2 % 100 == 0) {
                        }
                        break;
                    case 3:
                        if (j2 % 1000 == 0) {
                        }
                        break;
                    case 4:
                        if (j2 % 10000 == 0) {
                        }
                        break;
                    case 5:
                        if (j2 % 100000 == 0) {
                        }
                        break;
                    case 6:
                        if (j2 % 1000000 == 0) {
                        }
                        break;
                    case 7:
                        if (j2 % 10000000 == 0) {
                        }
                        break;
                    case 8:
                        if (j2 % 100000000 == 0) {
                        }
                        break;
                    case 9:
                        if (j2 % 1000000000 == 0) {
                        }
                        break;
                }
                return true;
            }
        }
        return (bigDecimal.signum() == 0 ? new BigDecimal(BigInteger.ZERO, 0) : bigDecimal.stripTrailingZeros()).scale() == 0;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public static boolean m5892(Class cls) {
        String name = cls.getName();
        if (name.indexOf(36) != -1 && (name.contains("$EnhancerBySpringCGLIB$") || name.contains("$EnhancerByCGLIB$") || name.contains("$FastClassBySpringCGLIB$") || name.contains("$FastClassByCGLIB$") || name.contains("$EnhancerBySpringCGLIB$") || name.contains("$EnhancerByCGLIB$"))) {
            return true;
        }
        for (Class<?> cls2 : cls.getInterfaces()) {
            String name2 = cls2.getName();
            if (name2.equals("javassist.util.proxy.ProxyObject") || name2.equals("org.springframework.cglib.proxy.Factory") || name2.equals("org.springframework.context.annotation.ConfigurationClassEnhancer$EnhancedConfiguration") || name2.equals("org.springframework.cloud.context.config.annotation.RefreshScope") || name2.equals("org.mockito.cglib.proxy.Factory") || name2.equals("org.apache.ibatis.javassist.util.proxy.ProxyObject") || name2.equals("net.sf.cglib.proxy.Factory") || name2.equals("org.hibernate.proxy.HibernateProxy")) {
                return true;
            }
            if (name2.startsWith("org.springframework.cloud.context.config.annotation.") && name2.endsWith("RefreshScope")) {
                return true;
            }
        }
        return name.contains("$SpringCGLIB$") || name.contains("$SpringCGLIB$") || name.contains("$EnhancerBySpringCGLIB$");
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏世兰, reason: contains not printable characters */
    public static boolean m5893(BigInteger bigInteger) {
        long j = AbstractC2853.f8936;
        if (j != -1) {
            int[] iArr = (int[]) AbstractC2853.f8919.getObject(bigInteger, j);
            if (iArr.length <= 1) {
                return true;
            }
            if (iArr.length == 2) {
                int i = iArr[0];
                return i >= 0 || (i == Integer.MIN_VALUE && iArr[1] == 0 && bigInteger.signum() == -1);
            }
        }
        return bigInteger.compareTo(f9033) >= 0 && bigInteger.compareTo(f9032) <= 0;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public static boolean m5894(String str) {
        if (str == null || str.isEmpty()) {
            return false;
        }
        char cCharAt = str.charAt(0);
        if (cCharAt == '-' || cCharAt == '+') {
            if (str.length() == 1) {
                return false;
            }
        } else if (cCharAt < '0' || cCharAt > '9') {
            return false;
        }
        for (int i = 1; i < str.length(); i++) {
            char cCharAt2 = str.charAt(i);
            if (cCharAt2 < '0' || cCharAt2 > '9') {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
    public static Class m5895(Class cls) {
        return cls == Integer.TYPE ? int[].class : cls == Byte.TYPE ? byte[].class : cls == Short.TYPE ? short[].class : cls == Long.TYPE ? long[].class : cls == String.class ? String[].class : cls == Object.class ? Object[].class : Array.newInstance((Class<?>) cls, 1).getClass();
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
    public static float m5896(int i, int i2, long j) {
        float f;
        float fScalb;
        float f2;
        float f3;
        long jNumberOfLeadingZeros = ((long) (64 - Long.numberOfLeadingZeros(j))) - ((long) Math.ceil(((double) i2) * 3.321928094887362d));
        if (jNumberOfLeadingZeros < -151) {
            f2 = i;
            f3 = 0.0f;
        } else if (jNumberOfLeadingZeros > 129) {
            f2 = i;
            f3 = Float.POSITIVE_INFINITY;
        } else {
            if (i2 != 0) {
                int i3 = ((int) jNumberOfLeadingZeros) - 27;
                int iM5732 = (int) AbstractC2859.m5732(i3, i2, j);
                int i4 = j == 0 ? 0 : 1;
                if (6 - Integer.numberOfLeadingZeros(iM5732) >= (-151) - i3) {
                    f = i;
                    fScalb = Math.scalb(iM5732 | i4, i3);
                } else {
                    f = i;
                    fScalb = Math.scalb(Integer.signum(iM5732 & ((1 << r2) - 1)) | (iM5732 >> r2) | i4, -151);
                }
                return fScalb * f;
            }
            f2 = i;
            f3 = j;
        }
        return f2 * f3;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰世哲, reason: contains not printable characters */
    public static Class m5897(Type type) {
        if (type == null) {
            return null;
        }
        if (type.getClass() == Class.class) {
            return (Class) type;
        }
        if (type instanceof ParameterizedType) {
            return m5897(((ParameterizedType) type).getRawType());
        }
        if (type instanceof TypeVariable) {
            Type type2 = ((TypeVariable) type).getBounds()[0];
            return type2 instanceof Class ? (Class) type2 : m5897(type2);
        }
        if (type instanceof WildcardType) {
            Type[] upperBounds = ((WildcardType) type).getUpperBounds();
            if (upperBounds.length == 1) {
                return m5897(upperBounds[0]);
            }
        }
        return type instanceof GenericArrayType ? m5895(m5899(((GenericArrayType) type).getGenericComponentType())) : Object.class;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰哲世, reason: contains not printable characters */
    public static String m5898(Class cls) {
        IdentityHashMap identityHashMap = f9038;
        String str = (String) identityHashMap.get(cls);
        if (str != null) {
            return str;
        }
        if (Proxy.isProxyClass(cls)) {
            Class<?>[] interfaces = cls.getInterfaces();
            if (interfaces.length > 0) {
                cls = interfaces[0];
            }
        }
        String typeName = cls.getTypeName();
        typeName.getClass();
        if (typeName.equals("com.alibaba.fastjson.JSONObject")) {
            identityHashMap.putIfAbsent(cls, "JO1");
            return (String) identityHashMap.get(cls);
        }
        if (typeName.equals("com.alibaba.fastjson.JSONArray")) {
            identityHashMap.putIfAbsent(cls, "JA1");
            return (String) identityHashMap.get(cls);
        }
        int iIndexOf = typeName.indexOf(36);
        if (iIndexOf != -1 && m5894(typeName.substring(iIndexOf + 1))) {
            Class superclass = cls.getSuperclass();
            if (Map.class.isAssignableFrom(superclass)) {
                return m5898(superclass);
            }
        }
        return typeName;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲世兰, reason: contains not printable characters */
    public static Class m5899(Type type) {
        if (type == null) {
            return null;
        }
        if (type.getClass() == Class.class) {
            return (Class) type;
        }
        if (type instanceof ParameterizedType) {
            return m5899(((ParameterizedType) type).getRawType());
        }
        if (type instanceof TypeVariable) {
            Type type2 = ((TypeVariable) type).getBounds()[0];
            return type2 instanceof Class ? (Class) type2 : m5899(type2);
        }
        if (type instanceof WildcardType) {
            Type[] upperBounds = ((WildcardType) type).getUpperBounds();
            if (upperBounds.length == 1) {
                return m5899(upperBounds[0]);
            }
        }
        return type instanceof GenericArrayType ? m5895(m5899(((GenericArrayType) type).getGenericComponentType())) : Object.class;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世, reason: contains not printable characters */
    public static Object m5900(Type type) {
        if (type == Integer.TYPE) {
            return 0;
        }
        if (type == Long.TYPE) {
            return 0L;
        }
        if (type == Float.TYPE) {
            return Float.valueOf(0.0f);
        }
        if (type == Double.TYPE) {
            return Double.valueOf(0.0d);
        }
        if (type == Boolean.TYPE) {
            return Boolean.FALSE;
        }
        if (type == Short.TYPE) {
            return (short) 0;
        }
        if (type == Byte.TYPE) {
            return (byte) 0;
        }
        if (type == Character.TYPE) {
            return (char) 0;
        }
        if (type == Optional.class) {
            return Optional.empty();
        }
        if (type == OptionalInt.class) {
            return OptionalInt.empty();
        }
        if (type == OptionalLong.class) {
            return OptionalLong.empty();
        }
        if (type == OptionalDouble.class) {
            return OptionalDouble.empty();
        }
        return null;
    }
}
