package p291;

import androidx.collection.C0276;
import com.alibaba.fastjson2.AbstractC2896;
import com.alibaba.fastjson2.C2894;
import com.alibaba.fastjson2.JSONWriter$Feature;
import com.alibaba.fastjson2.util.AbstractC2864;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.text.DecimalFormat;
import java.util.Collection;
import java.util.Currency;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.atomic.AtomicIntegerArray;
import java.util.concurrent.atomic.AtomicLongArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p383.AbstractC9029;
import sun.misc.Unsafe;

/* JADX INFO: renamed from: 飘花落叶言楪子哲兰世苏.飘花落叶言子世兰苏哲楪, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public class C8426 extends AbstractC8499 {

    /* JADX INFO: renamed from: 飘花落叶言子世兰哲苏楪, reason: contains not printable characters */
    public static final AtomicReferenceFieldUpdater f23333 = AtomicReferenceFieldUpdater.newUpdater(C8426.class, Class.class, "飘花落叶言子世兰楪苏哲");

    /* JADX INFO: renamed from: 飘花落叶言子苏楪世哲兰, reason: contains not printable characters */
    public static final /* synthetic */ long f23334 = AbstractC8498.f23598.objectFieldOffset(C8426.class.getDeclaredField("飘花落叶言子世兰楪苏哲"));

    /* JADX INFO: renamed from: 飘花落叶言子世兰哲楪苏, reason: contains not printable characters */
    public boolean f23335;

    /* JADX INFO: renamed from: 飘花落叶言子世兰楪哲苏, reason: contains not printable characters */
    public final boolean f23336;

    /* JADX INFO: renamed from: 飘花落叶言子世兰楪苏哲, reason: contains not printable characters */
    public volatile Class f23337;

    /* JADX INFO: renamed from: 飘花落叶言子世兰苏哲楪, reason: contains not printable characters */
    public final boolean f23338;

    /* JADX INFO: renamed from: 飘花落叶言子世兰苏楪哲, reason: contains not printable characters */
    public final boolean f23339;

    public C8426(String str, int i, long j, String str2, Locale locale, String str3, Type type, Class cls, Field field, Method method) {
        super(str, i, j, str2, locale, str3, type, cls, field, method);
        this.f23336 = (562949953421312L & j) != 0;
        if (cls == Currency.class) {
            this.f23337 = cls;
            this.f23603 = C8477.f23511;
        }
        this.f23339 = cls.isArray() || Collection.class.isAssignableFrom(cls) || cls == AtomicLongArray.class || cls == AtomicIntegerArray.class;
        this.f23338 = Number.class.isAssignableFrom(cls);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public static boolean m13980(AbstractC2896 abstractC2896, Object obj, long j, boolean z, InterfaceC8528 interfaceC8528) {
        if (obj instanceof Map) {
            boolean z2 = abstractC2896.f9169;
            for (Map.Entry entry : ((Map) obj).entrySet()) {
                String string = entry.getKey().toString();
                Object value = entry.getValue();
                if (value != null || (JSONWriter$Feature.WriteNulls.mask & j) != 0) {
                    abstractC2896.mo5986(string);
                    if (!z2) {
                        abstractC2896.mo5934();
                    }
                    if (value == null) {
                        abstractC2896.mo5922();
                    } else {
                        abstractC2896.m6031(value.getClass()).m14075(abstractC2896, value);
                    }
                }
            }
            if (z) {
                abstractC2896.m6037(obj);
                return true;
            }
        } else {
            if (!(interfaceC8528 instanceof C8529)) {
                return false;
            }
            Iterator it = ((C8529) interfaceC8528).f23720.iterator();
            while (it.hasNext()) {
                ((AbstractC8499) it.next()).mo13978(abstractC2896, obj);
            }
        }
        return true;
    }

    @Override // p291.AbstractC8499
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲 */
    public InterfaceC8528 mo13973(AbstractC2896 abstractC2896, Class cls) {
        Class cls2 = this.f23337;
        if (cls2 == null || this.f23603 == C8527.f23716) {
            return m13982(abstractC2896, cls);
        }
        boolean z = true;
        boolean z2 = cls2 == cls || (this.f23335 && cls2.isAssignableFrom(cls)) || ((cls2 == Map.class && cls2.isAssignableFrom(cls)) || (cls2 == List.class && cls2.isAssignableFrom(cls)));
        if (!z2 && cls2.isPrimitive()) {
            if ((cls2 != Integer.TYPE || cls != Integer.class) && ((cls2 != Long.TYPE || cls != Long.class) && ((cls2 != Boolean.TYPE || cls != Boolean.class) && ((cls2 != Short.TYPE || cls != Short.class) && ((cls2 != Byte.TYPE || cls != Byte.class) && ((cls2 != Float.TYPE || cls != Float.class) && ((cls2 != Double.TYPE || cls != Double.class) && (cls2 != Character.TYPE || cls != Character.class)))))))) {
                z = false;
            }
            z2 = z;
        }
        if (z2) {
            if (this.f23603 != null) {
                return this.f23603;
            }
            InterfaceC8528 interfaceC8528M14001 = Map.class.isAssignableFrom(cls) ? this.f23624.isAssignableFrom(cls) ? C8467.m14001(this.f23623, null, cls) : C8467.m14002(cls) : abstractC2896.m6031(cls);
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = AbstractC8499.f23599;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, null, interfaceC8528M14001) && atomicReferenceFieldUpdater.get(this) == null) {
            }
            return interfaceC8528M14001;
        }
        Type type = this.f23623;
        Class cls3 = this.f23624;
        if (Map.class.isAssignableFrom(cls)) {
            return cls3.isAssignableFrom(cls) ? C8467.m14001(type, null, cls) : C8467.m14002(cls);
        }
        String str = this.f23621;
        InterfaceC8528 interfaceC8528M14055 = str != null ? AbstractC8499.m14055(type, cls3, str, null, cls) : null;
        return interfaceC8528M14055 == null ? abstractC2896.m6031(cls) : interfaceC8528M14055;
    }

    @Override // p291.AbstractC8499
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final InterfaceC8528 mo13981() {
        return this.f23603;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final InterfaceC8528 m13982(AbstractC2896 abstractC2896, Class cls) {
        InterfaceC8528 c8459;
        if (AbstractC2864.m5755(cls) && "$super$".equals(this.f23625)) {
            C2894 c2894 = abstractC2896.f9176;
            InterfaceC8528 interfaceC8528M14085 = c2894.f9152.m14085(this.f23623, this.f23624, ((this.f23618 | c2894.f9151) & JSONWriter$Feature.FieldBased.mask) != 0);
            if (this.f23603 == null) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f23333;
                while (true) {
                    atomicReferenceFieldUpdater.getClass();
                    Unsafe unsafe = AbstractC8498.f23598;
                    long j = f23334;
                    if (unsafe.compareAndSwapObject(this, j, (Object) null, cls)) {
                        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = AbstractC8499.f23599;
                        while (!atomicReferenceFieldUpdater2.compareAndSet(this, null, interfaceC8528M14085) && atomicReferenceFieldUpdater2.get(this) == null) {
                        }
                    } else if (unsafe.getObjectVolatile(this, j) != null) {
                        break;
                    }
                }
            }
            return interfaceC8528M14085;
        }
        Class cls2 = cls;
        if (this.f23621 == null) {
            C2894 c28942 = abstractC2896.f9176;
            boolean z = ((this.f23618 | c28942.f9151) & JSONWriter$Feature.FieldBased.mask) != 0;
            C8544 c8544 = c28942.f9152;
            c8459 = z ? (InterfaceC8528) c8544.f23791.get(cls) : (InterfaceC8528) c8544.f23792.get(cls);
        } else {
            c8459 = null;
        }
        DecimalFormat decimalFormat = this.f23619;
        if (cls2 == Float[].class) {
            c8459 = decimalFormat != null ? new C8524(Float.class, decimalFormat) : C8524.f23697;
        } else if (cls2 == Double[].class) {
            c8459 = decimalFormat != null ? new C8524(Double.class, decimalFormat) : C8524.f23698;
        } else if (cls2 == float[].class) {
            c8459 = decimalFormat != null ? new C8462(decimalFormat) : C8462.f23425;
        } else if (cls2 == double[].class) {
            c8459 = decimalFormat != null ? new C8459(decimalFormat) : C8459.f23413;
        }
        if (c8459 == null) {
            c8459 = AbstractC8499.m14055(this.f23623, this.f23624, this.f23621, this.f23622, cls);
        }
        InterfaceC8528 interfaceC8528 = c8459;
        if (interfaceC8528 != null) {
            if (this.f23603 == null) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3 = f23333;
                while (true) {
                    atomicReferenceFieldUpdater3.getClass();
                    Unsafe unsafe2 = AbstractC8498.f23598;
                    long j2 = f23334;
                    if (unsafe2.compareAndSwapObject(this, j2, (Object) null, cls)) {
                        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4 = AbstractC8499.f23599;
                        while (!atomicReferenceFieldUpdater4.compareAndSet(this, null, interfaceC8528) && atomicReferenceFieldUpdater4.get(this) == null) {
                        }
                    } else if (unsafe2.getObjectVolatile(this, j2) != null) {
                        break;
                    }
                }
            }
            return interfaceC8528;
        }
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5 = f23333;
        while (true) {
            atomicReferenceFieldUpdater5.getClass();
            Unsafe unsafe3 = AbstractC8498.f23598;
            long j3 = f23334;
            if (unsafe3.compareAndSwapObject(this, j3, (Object) null, cls2)) {
                z = true;
                break;
            }
            if (unsafe3.getObjectVolatile(this, j3) != null) {
                break;
            }
            cls2 = cls;
        }
        InterfaceC8528 interfaceC8528M6031 = abstractC2896.m6031(cls);
        if (z) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater6 = AbstractC8499.f23599;
            while (!atomicReferenceFieldUpdater6.compareAndSet(this, null, interfaceC8528M6031) && atomicReferenceFieldUpdater6.get(this) == null) {
            }
        }
        return interfaceC8528M6031;
    }

    @Override // p291.AbstractC8499
    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世 */
    public void mo13977(AbstractC2896 abstractC2896, Object obj) {
        InterfaceC8528 interfaceC8528M6031;
        AbstractC2896 abstractC28962;
        Object objMo13974 = mo13974(obj);
        if (objMo13974 == null) {
            abstractC2896.mo5922();
            return;
        }
        Class<?> cls = objMo13974.getClass();
        if (this.f23337 == null) {
            this.f23337 = cls;
            interfaceC8528M6031 = abstractC2896.m6031(cls);
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = AbstractC8499.f23599;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, null, interfaceC8528M6031) && atomicReferenceFieldUpdater.get(this) == null) {
            }
        } else {
            interfaceC8528M6031 = this.f23337 == cls ? this.f23603 : abstractC2896.m6031(cls);
        }
        if (interfaceC8528M6031 == null) {
            C0276.m849(AbstractC9029.m14588(cls, "get value writer error, valueType : "));
            return;
        }
        boolean z = abstractC2896.m6028() && !C8544.m14084(cls);
        if (z) {
            if (objMo13974 == obj) {
                abstractC2896.mo5975("..");
                return;
            }
            String strM6041 = abstractC2896.m6041(objMo13974, this.f23625);
            if (strM6041 != null) {
                abstractC2896.mo5975(strM6041);
                abstractC2896.m6037(objMo13974);
                return;
            }
        }
        if (abstractC2896.f9169) {
            boolean zM6033 = abstractC2896.m6033();
            String str = this.f23625;
            Class cls2 = this.f23624;
            if (zM6033) {
                InterfaceC8528 interfaceC8528 = interfaceC8528M6031;
                abstractC28962 = abstractC2896;
                interfaceC8528.mo13997(abstractC28962, objMo13974, cls2, this.f23618);
            } else {
                InterfaceC8528 interfaceC85282 = interfaceC8528M6031;
                abstractC28962 = abstractC2896;
                interfaceC85282.mo5633(abstractC28962, objMo13974, str, cls2, this.f23618);
            }
        } else {
            InterfaceC8528 interfaceC85283 = interfaceC8528M6031;
            abstractC28962 = abstractC2896;
            interfaceC85283.mo5634(abstractC28962, objMo13974, this.f23625, this.f23624, this.f23618);
        }
        if (z) {
            abstractC28962.m6037(objMo13974);
        }
    }

    @Override // p291.AbstractC8499
    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
    public final boolean mo13983() {
        return this.f23336;
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x008e A[PHI: r16
      0x008e: PHI (r16v2 long) = (r16v3 long), (r16v4 long), (r16v4 long) binds: [B:25:0x005e, B:20:0x0050, B:21:0x0052] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0136  */
    @Override // p291.AbstractC8499
    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲世兰 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean mo13978(com.alibaba.fastjson2.AbstractC2896 r24, java.lang.Object r25) {
        /*
            Method dump skipped, instruction units count: 583
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p291.C8426.mo13978(com.alibaba.fastjson2.飘花落叶言子哲世苏楪兰, java.lang.Object):boolean");
    }
}
