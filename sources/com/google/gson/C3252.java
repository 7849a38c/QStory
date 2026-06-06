package com.google.gson;

import com.google.gson.internal.AbstractC3220;
import com.google.gson.internal.C3221;
import com.google.gson.internal.LazilyParsedNumber;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.MalformedJsonException;
import io.ktor.util.C4210;
import java.io.EOFException;
import java.io.IOException;
import java.io.StringReader;
import java.io.StringWriter;
import java.io.Writer;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicLongArray;
import p232.C8060;
import p259.C8240;
import p259.C8241;
import p260.C8242;
import p270.AbstractC8267;
import p271.AbstractC8323;
import p271.C8275;
import p271.C8291;
import p271.C8301;
import p271.C8303;
import p271.C8305;
import p271.C8314;
import p271.C8316;
import p271.C8317;
import p271.C8320;
import p271.C8328;

/* JADX INFO: renamed from: com.google.gson.飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C3252 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public final boolean f10935;

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public final List f10936;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final C8320 f10937;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final C8060 f10938;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final ConcurrentHashMap f10939;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final ThreadLocal f10940;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
    public final Strictness f10941;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
    public final C3244 f10942;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰世哲, reason: contains not printable characters */
    public final List f10943;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲世兰, reason: contains not printable characters */
    public final List f10944;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世, reason: contains not printable characters */
    public final List f10945;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰哲世, reason: contains not printable characters */
    public static final C3244 f10934 = C3244.f10910;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲世苏兰, reason: contains not printable characters */
    public static final FieldNamingPolicy f10932 = FieldNamingPolicy.IDENTITY;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲世兰苏, reason: contains not printable characters */
    public static final ToNumberPolicy f10931 = ToNumberPolicy.DOUBLE;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏世兰, reason: contains not printable characters */
    public static final ToNumberPolicy f10933 = ToNumberPolicy.LAZILY_PARSED_NUMBER;

    public C3252(C3221 c3221, InterfaceC3245 interfaceC3245, Map map, boolean z, C3244 c3244, Strictness strictness, boolean z2, LongSerializationPolicy longSerializationPolicy, List list, List list2, List list3, InterfaceC3246 interfaceC3246, InterfaceC3246 interfaceC32462, List list4) {
        this.f10940 = new ThreadLocal();
        this.f10939 = new ConcurrentHashMap();
        C8060 c8060 = new C8060(map, z2, list4);
        this.f10938 = c8060;
        this.f10935 = z;
        this.f10942 = c3244;
        this.f10941 = strictness;
        this.f10944 = list;
        this.f10945 = list2;
        this.f10943 = list4;
        ArrayList arrayList = new ArrayList();
        arrayList.add(AbstractC8323.f22963);
        C8316 c8316 = C8305.f22921;
        int i = 1;
        arrayList.add(interfaceC3246 == ToNumberPolicy.DOUBLE ? C8305.f22921 : new C8316(interfaceC3246, i));
        arrayList.add(c3221);
        arrayList.addAll(list3);
        arrayList.add(AbstractC8323.f22983);
        arrayList.add(AbstractC8323.f22985);
        arrayList.add(AbstractC8323.f22968);
        arrayList.add(AbstractC8323.f22967);
        arrayList.add(AbstractC8323.f22966);
        AbstractC3250 c3242 = longSerializationPolicy == LongSerializationPolicy.DEFAULT ? AbstractC8323.f22986 : new C3242();
        arrayList.add(new C8328(Long.TYPE, Long.class, c3242));
        int i2 = 0;
        arrayList.add(new C8328(Double.TYPE, Double.class, new C3243(i2)));
        arrayList.add(new C8328(Float.TYPE, Float.class, new C3243(i)));
        C8316 c83162 = C8314.f22942;
        arrayList.add(interfaceC32462 == ToNumberPolicy.LAZILY_PARSED_NUMBER ? C8314.f22942 : new C8316(new C8314(interfaceC32462), i2));
        arrayList.add(AbstractC8323.f22984);
        arrayList.add(AbstractC8323.f22988);
        arrayList.add(new C8275(AtomicLong.class, new C3241(c3242, i2).m7346(), i2));
        arrayList.add(new C8275(AtomicLongArray.class, new C3241(c3242, i).m7346(), i2));
        arrayList.add(AbstractC8323.f22989);
        arrayList.add(AbstractC8323.f22987);
        arrayList.add(AbstractC8323.f22980);
        arrayList.add(AbstractC8323.f22981);
        arrayList.add(new C8275(BigDecimal.class, AbstractC8323.f22979, i2));
        arrayList.add(new C8275(BigInteger.class, AbstractC8323.f22978, i2));
        arrayList.add(new C8275(LazilyParsedNumber.class, AbstractC8323.f22982, i2));
        arrayList.add(AbstractC8323.f22973);
        arrayList.add(AbstractC8323.f22972);
        arrayList.add(AbstractC8323.f22977);
        arrayList.add(AbstractC8323.f22974);
        arrayList.add(AbstractC8323.f22965);
        arrayList.add(AbstractC8323.f22976);
        arrayList.add(AbstractC8323.f22970);
        arrayList.add(C8317.f22950);
        arrayList.add(AbstractC8323.f22975);
        if (AbstractC8267.f22893) {
            arrayList.add(AbstractC8267.f22889);
            arrayList.add(AbstractC8267.f22890);
            arrayList.add(AbstractC8267.f22888);
        }
        arrayList.add(C8303.f22918);
        arrayList.add(AbstractC8323.f22971);
        arrayList.add(new C8301(c8060, i2));
        arrayList.add(new C8301(c8060, i));
        C8320 c8320 = new C8320(c8060);
        this.f10937 = c8320;
        arrayList.add(c8320);
        arrayList.add(AbstractC8323.f22962);
        arrayList.add(new C8291(c8060, interfaceC3245, c3221, c8320, list4));
        this.f10936 = Collections.unmodifiableList(arrayList);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static void m7349(double d) {
        if (Double.isNaN(d) || Double.isInfinite(d)) {
            throw new IllegalArgumentException(d + " is not a valid double value as per JSON specification. To override this behavior, use GsonBuilder.serializeSpecialFloatingPointValues() method.");
        }
    }

    public final String toString() {
        return "{serializeNulls:false,factories:" + this.f10936 + ",instanceCreators:" + this.f10938 + "}";
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public final void m7350(Object obj, Class cls, C8240 c8240) {
        AbstractC3250 abstractC3250M7353 = m7353(new C8242(cls));
        Strictness strictness = c8240.f22789;
        Strictness strictness2 = this.f10941;
        if (strictness2 != null) {
            c8240.f22789 = strictness2;
        } else if (strictness == Strictness.LEGACY_STRICT) {
            c8240.m13759(Strictness.LENIENT);
        }
        boolean z = c8240.f22790;
        boolean z2 = c8240.f22785;
        c8240.f22790 = this.f10935;
        c8240.f22785 = false;
        try {
            try {
                try {
                    abstractC3250M7353.mo7335(c8240, obj);
                } catch (IOException e) {
                    throw new JsonIOException(e);
                }
            } catch (AssertionError e2) {
                throw new AssertionError("AssertionError (GSON 2.13.1): " + e2.getMessage(), e2);
            }
        } finally {
            c8240.m13759(strictness);
            c8240.f22790 = z;
            c8240.f22785 = z2;
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public final String m7351(Object obj) {
        Class cls = obj.getClass();
        StringWriter stringWriter = new StringWriter();
        try {
            m7350(obj, cls, m7352(stringWriter));
            return stringWriter.toString();
        } catch (IOException e) {
            throw new JsonIOException(e);
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final C8240 m7352(Writer writer) {
        C8240 c8240 = new C8240(writer);
        c8240.m13756(this.f10942);
        c8240.f22790 = this.f10935;
        Strictness strictness = this.f10941;
        if (strictness == null) {
            strictness = Strictness.LEGACY_STRICT;
        }
        c8240.m13759(strictness);
        c8240.f22785 = false;
        return c8240;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final AbstractC3250 m7353(C8242 c8242) {
        boolean z;
        ConcurrentHashMap concurrentHashMap = this.f10939;
        AbstractC3250 abstractC3250 = (AbstractC3250) concurrentHashMap.get(c8242);
        if (abstractC3250 != null) {
            return abstractC3250;
        }
        ThreadLocal threadLocal = this.f10940;
        Map map = (Map) threadLocal.get();
        if (map == null) {
            map = new HashMap();
            threadLocal.set(map);
            z = true;
        } else {
            AbstractC3250 abstractC32502 = (AbstractC3250) map.get(c8242);
            if (abstractC32502 != null) {
                return abstractC32502;
            }
            z = false;
        }
        try {
            C3240 c3240 = new C3240();
            map.put(c8242, c3240);
            Iterator it = this.f10936.iterator();
            AbstractC3250 abstractC3250Mo7334 = null;
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                abstractC3250Mo7334 = ((InterfaceC3248) it.next()).mo7334(this, c8242);
                if (abstractC3250Mo7334 != null) {
                    if (c3240.f10906 != null) {
                        throw new AssertionError("Delegate is already set");
                    }
                    c3240.f10906 = abstractC3250Mo7334;
                    map.put(c8242, abstractC3250Mo7334);
                }
            }
            if (z) {
                threadLocal.remove();
            }
            if (abstractC3250Mo7334 == null) {
                C4210.m8614(c8242, "GSON (2.13.1) cannot handle ");
                return null;
            }
            if (z) {
                concurrentHashMap.putAll(map);
            }
            return abstractC3250Mo7334;
        } catch (Throwable th) {
            if (z) {
                threadLocal.remove();
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final Object m7354(String str, Type type) {
        boolean z;
        Object objMo7336;
        C8242 c8242 = new C8242(type);
        C8241 c8241 = new C8241(new StringReader(str));
        Strictness strictness = this.f10941;
        c8241.m13796(strictness == null ? Strictness.LEGACY_STRICT : strictness);
        Strictness strictness2 = c8241.f22809;
        if (strictness != null) {
            c8241.f22809 = strictness;
        } else if (strictness2 == Strictness.LEGACY_STRICT) {
            c8241.m13796(Strictness.LENIENT);
        }
        try {
            try {
                try {
                    try {
                        c8241.m13768();
                        z = false;
                    } catch (EOFException e) {
                        e = e;
                        z = true;
                    }
                    try {
                        AbstractC3250 abstractC3250M7353 = m7353(c8242);
                        Class cls = c8242.f22814;
                        objMo7336 = abstractC3250M7353.mo7336(c8241);
                        Class clsM7330 = AbstractC3220.m7330(cls);
                        if (objMo7336 != null && !clsM7330.isInstance(objMo7336)) {
                            throw new ClassCastException("Type adapter '" + abstractC3250M7353 + "' returned wrong type; requested " + cls + " but got instance of " + objMo7336.getClass() + "\nVerify that the adapter was registered for the correct type.");
                        }
                    } catch (EOFException e2) {
                        e = e2;
                        if (!z) {
                            throw new JsonSyntaxException(e);
                        }
                        c8241.m13796(strictness2);
                        objMo7336 = null;
                    }
                    if (objMo7336 != null) {
                        try {
                            if (c8241.m13768() != JsonToken.END_DOCUMENT) {
                                throw new JsonSyntaxException("JSON document was not fully consumed.");
                            }
                        } catch (MalformedJsonException e3) {
                            throw new JsonSyntaxException(e3);
                        } catch (IOException e4) {
                            throw new JsonIOException(e4);
                        }
                    }
                    return objMo7336;
                } finally {
                    c8241.m13796(strictness2);
                }
            } catch (AssertionError e5) {
                throw new AssertionError("AssertionError (GSON 2.13.1): " + e5.getMessage(), e5);
            }
        } catch (IOException e6) {
            throw new JsonSyntaxException(e6);
        } catch (IllegalStateException e7) {
            throw new JsonSyntaxException(e7);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C3252() {
        C3221 c3221 = C3221.f10867;
        Map map = Collections.EMPTY_MAP;
        LongSerializationPolicy longSerializationPolicy = LongSerializationPolicy.DEFAULT;
        List list = Collections.EMPTY_LIST;
        this(c3221, f10932, map, true, f10934, null, true, longSerializationPolicy, list, list, list, f10931, f10933, list);
    }
}
