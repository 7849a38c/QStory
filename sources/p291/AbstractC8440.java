package p291;

import com.alibaba.fastjson2.AbstractC2896;
import com.alibaba.fastjson2.C2893;
import com.alibaba.fastjson2.JSONWriter$Feature;
import com.alibaba.fastjson2.util.AbstractC2866;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.OffsetDateTime;
import java.time.ZonedDateTime;
import java.util.Collections;
import java.util.Date;
import java.util.IdentityHashMap;
import java.util.List;

/* JADX INFO: renamed from: 飘花落叶言楪子哲兰世苏.飘花落叶言子世苏兰哲楪, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC8440 extends AbstractC8499 {

    /* JADX INFO: renamed from: 飘花落叶言子世兰哲楪苏, reason: contains not printable characters */
    public InterfaceC8528 f23350;

    /* JADX INFO: renamed from: 飘花落叶言子世兰哲苏楪, reason: contains not printable characters */
    public final boolean f23351;

    /* JADX INFO: renamed from: 飘花落叶言子世兰楪哲苏, reason: contains not printable characters */
    public final Class f23352;

    /* JADX INFO: renamed from: 飘花落叶言子世兰楪苏哲, reason: contains not printable characters */
    public final Type f23353;

    /* JADX INFO: renamed from: 飘花落叶言子世兰苏哲楪, reason: contains not printable characters */
    public InterfaceC8528 f23354;

    /* JADX INFO: renamed from: 飘花落叶言子世兰苏楪哲, reason: contains not printable characters */
    public final boolean f23355;

    /* JADX INFO: renamed from: 飘花落叶言子苏楪世哲兰, reason: contains not printable characters */
    public final Class f23356;

    static {
        Collections.EMPTY_LIST.getClass();
        Collections.EMPTY_SET.getClass();
    }

    public AbstractC8440(String str, Type type, int i, long j, String str2, String str3, Type type2, Class cls, Field field, Method method, Class cls2) {
        super(str, i, j, str2, null, str3, type2, cls, field, method);
        this.f23356 = cls2;
        boolean z = false;
        this.f23351 = (JSONWriter$Feature.WriteNonStringValueAsString.mask & j) != 0;
        Type type3 = type == null ? Object.class : type;
        this.f23353 = type3;
        if (type3 instanceof Class) {
            Class cls3 = (Class) type;
            this.f23352 = cls3;
            if (cls3 != null) {
                if (Enum.class.isAssignableFrom(cls3)) {
                    this.f23354 = new C8468(cls, cls3, j);
                } else if (cls3 == String.class) {
                    this.f23354 = C8493.f23586;
                } else {
                    this.f23354 = new C8447(type2, cls3, type, j);
                }
            }
        } else {
            this.f23352 = AbstractC2866.m5897(type);
        }
        Class cls4 = this.f23352;
        if (cls4 != null && C8544.m14084(cls4)) {
            z = true;
        }
        this.f23355 = z;
        if (str2 == null || this.f23352 != Date.class) {
            return;
        }
        this.f23350 = new C8481(str2, null);
    }

    @Override // p291.AbstractC8499
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲 */
    public final InterfaceC8528 mo13973(AbstractC2896 abstractC2896, Class cls) {
        InterfaceC8528 interfaceC8528 = this.f23354;
        Class cls2 = this.f23624;
        if (interfaceC8528 != null && cls2.isAssignableFrom(cls)) {
            return interfaceC8528;
        }
        if (interfaceC8528 != null || cls != cls2) {
            return abstractC2896.m6031(cls);
        }
        InterfaceC8528 interfaceC8528M6031 = abstractC2896.m6031(cls);
        this.f23354 = interfaceC8528M6031;
        return interfaceC8528M6031;
    }

    @Override // p291.AbstractC8499
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final Class mo13989() {
        return this.f23352;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世哲苏, reason: contains not printable characters */
    public final void m13990(AbstractC2896 abstractC2896, List list) {
        Class<?> cls;
        boolean z;
        Class<?> cls2;
        InterfaceC8528 interfaceC8528M13992;
        AbstractC2896 abstractC28962 = abstractC2896;
        boolean z2 = abstractC28962.f9169;
        long j = this.f23618;
        if (!z2) {
            long jM6032 = abstractC28962.m6032(j);
            boolean z3 = (JSONWriter$Feature.ReferenceDetection.mask & jM6032) != 0;
            abstractC28962.mo5954();
            int i = 0;
            InterfaceC8528 interfaceC8528M139922 = null;
            Class<?> cls3 = null;
            while (i < list.size()) {
                if (i != 0) {
                    abstractC28962.mo5937();
                }
                long j2 = jM6032;
                Object obj = list.get(i);
                if (obj == null) {
                    abstractC28962.mo5922();
                } else {
                    Class<?> cls4 = obj.getClass();
                    if (cls4 == String.class) {
                        abstractC28962.mo5972((String) obj);
                    } else if (this.f23351) {
                        abstractC28962.mo5972(obj.toString());
                    } else {
                        if (cls4 == cls3) {
                            cls = cls3;
                        } else {
                            z3 = (JSONWriter$Feature.ReferenceDetection.mask & j2) != 0;
                            interfaceC8528M139922 = m13992(abstractC28962, cls4);
                            if (z3) {
                                z3 = !C8544.m14084(cls4);
                            }
                            cls = cls4;
                        }
                        boolean z4 = z3;
                        InterfaceC8528 interfaceC8528 = interfaceC8528M139922;
                        if (!z4 || !abstractC28962.m6045(i, obj)) {
                            if (this.f23602) {
                                if (abstractC28962.f9165 == null) {
                                    abstractC28962.f9165 = new IdentityHashMap(8);
                                }
                                abstractC28962.f9165.putIfAbsent(obj, C2893.f9140);
                            }
                            interfaceC8528.mo5634(abstractC28962, obj, null, this.f23353, j2);
                            if (z4) {
                                abstractC28962.m6037(obj);
                            }
                        }
                        interfaceC8528M139922 = interfaceC8528;
                        z3 = z4;
                        cls3 = cls;
                    }
                }
                i++;
                jM6032 = j2;
            }
            abstractC28962.mo5950();
            return;
        }
        long jM60322 = abstractC28962.m6032(j);
        boolean z5 = (JSONWriter$Feature.BeanToArray.mask & jM60322) != 0;
        int size = list.size();
        boolean z6 = (JSONWriter$Feature.ReferenceDetection.mask & jM60322) != 0;
        if (abstractC28962.m6016(this.f23624, list)) {
            abstractC28962.mo5997(AbstractC2866.m5898(list.getClass()));
        }
        abstractC28962.mo5995(size);
        Class<?> cls5 = null;
        InterfaceC8528 interfaceC85282 = null;
        for (int i2 = 0; i2 < size; i2++) {
            Object obj2 = list.get(i2);
            if (obj2 == null) {
                abstractC28962.mo5922();
            } else {
                Class<?> cls6 = obj2.getClass();
                if (cls6 != cls5) {
                    boolean zM6028 = abstractC28962.m6028();
                    if (cls6 != this.f23353 || (interfaceC8528M13992 = this.f23350) == null) {
                        interfaceC8528M13992 = m13992(abstractC28962, cls6);
                    }
                    interfaceC85282 = interfaceC8528M13992;
                    if (zM6028) {
                        zM6028 = !(cls6 == this.f23352 ? this.f23355 : C8544.m14084(cls6));
                    }
                    cls2 = cls6;
                    z = zM6028;
                } else {
                    z = z6;
                    cls2 = cls5;
                }
                InterfaceC8528 interfaceC85283 = interfaceC85282;
                if (!z || !abstractC28962.m6045(i2, obj2)) {
                    Type type = this.f23353;
                    if (z5) {
                        interfaceC85283.mo13997(abstractC28962, obj2, type, jM60322);
                        abstractC28962 = abstractC2896;
                    } else {
                        long j3 = jM60322;
                        abstractC28962 = abstractC2896;
                        interfaceC85283.mo5633(abstractC28962, obj2, Integer.valueOf(i2), type, j3);
                        jM60322 = j3;
                    }
                    if (z) {
                        abstractC28962.m6037(obj2);
                    }
                }
                interfaceC85282 = interfaceC85283;
                z6 = z;
                cls5 = cls2;
            }
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世苏哲, reason: contains not printable characters */
    public final void m13991(AbstractC2896 abstractC2896, List list) {
        m14057(abstractC2896);
        if (abstractC2896.f9169 && abstractC2896.m6016(this.f23624, list)) {
            abstractC2896.mo5997(AbstractC2866.m5898(list.getClass()));
        }
        abstractC2896.mo5971(list);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final InterfaceC8528 m13992(AbstractC2896 abstractC2896, Class cls) {
        Class cls2 = this.f23356;
        if (cls2 != null) {
            InterfaceC8528 interfaceC8528 = this.f23350;
            if (interfaceC8528 != null) {
                return interfaceC8528;
            }
            InterfaceC8528 interfaceC8528M6034 = abstractC2896.m6034(cls2, cls2);
            this.f23350 = interfaceC8528M6034;
            return interfaceC8528M6034;
        }
        Type type = this.f23353;
        if (cls != type) {
            return abstractC2896.m6034(AbstractC2866.m5899(cls), cls);
        }
        InterfaceC8528 interfaceC85282 = this.f23350;
        if (interfaceC85282 != null) {
            return interfaceC85282;
        }
        String str = this.f23621;
        if (str != null) {
            C8544 c8544 = abstractC2896.f9176.f9152;
            c8544.getClass();
            return cls == Double.class ? new C8480(new DecimalFormat(str), 0) : cls == Float.class ? new C8480(new DecimalFormat(str), 1) : cls == BigDecimal.class ? new C8491(new DecimalFormat(str), 0, null) : cls == LocalDate.class ? new C8469(str, null) : cls == LocalDateTime.class ? new C8465(str, null) : cls == LocalTime.class ? new C8464(str, null) : cls == Date.class ? new C8481(str, null) : cls == OffsetDateTime.class ? new C8466(str, null) : cls == ZonedDateTime.class ? new C8457(str, null, null) : c8544.m14085(cls, AbstractC2866.m5899(cls), false);
        }
        InterfaceC8528 interfaceC8528M60342 = abstractC2896.m6034(this.f23352, type);
        this.f23350 = interfaceC8528M60342;
        return interfaceC8528M60342;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public final void m13993(AbstractC2896 abstractC2896, List list) {
        boolean z;
        long j;
        InterfaceC8528 interfaceC8528;
        boolean z2;
        InterfaceC8528 interfaceC8528M13992;
        AbstractC2896 abstractC28962 = abstractC2896;
        boolean z3 = abstractC28962.f9169;
        long j2 = this.f23618;
        if (z3) {
            Class<?> cls = null;
            long jM6032 = abstractC2896.m6032(j2);
            boolean z4 = (JSONWriter$Feature.BeanToArray.mask & jM6032) != 0;
            int size = list.size();
            if ((JSONWriter$Feature.NotWriteEmptyArray.mask & jM6032) == 0 || size != 0) {
                m14057(abstractC2896);
                boolean z5 = (JSONWriter$Feature.ReferenceDetection.mask & jM6032) != 0;
                if (abstractC2896.m6016(this.f23624, list)) {
                    abstractC2896.mo5997(AbstractC2866.m5898(list.getClass()));
                }
                abstractC2896.mo5995(size);
                InterfaceC8528 interfaceC85282 = null;
                for (int i = 0; i < size; i++) {
                    boolean z6 = z5;
                    Object obj = list.get(i);
                    if (obj == null) {
                        abstractC2896.mo5922();
                        z5 = z6;
                    } else {
                        Class<?> cls2 = obj.getClass();
                        if (cls2 != cls) {
                            boolean zM6028 = abstractC2896.m6028();
                            if (cls2 != this.f23353 || (interfaceC8528M13992 = this.f23350) == null) {
                                interfaceC8528M13992 = m13992(abstractC2896, cls2);
                            }
                            if (zM6028) {
                                zM6028 = !(cls2 == this.f23352 ? this.f23355 : C8544.m14084(cls2));
                            }
                            z2 = zM6028;
                            interfaceC8528 = interfaceC8528M13992;
                        } else {
                            cls2 = cls;
                            interfaceC8528 = interfaceC85282;
                            z2 = z6;
                        }
                        if (!z2 || !abstractC2896.m6045(i, obj)) {
                            Type type = this.f23353;
                            if (z4) {
                                interfaceC8528.mo13997(abstractC28962, obj, type, jM6032);
                                abstractC28962 = abstractC2896;
                            } else {
                                long j3 = jM6032;
                                abstractC28962 = abstractC2896;
                                interfaceC8528.mo5633(abstractC28962, obj, Integer.valueOf(i), type, j3);
                                jM6032 = j3;
                            }
                            if (z2) {
                                abstractC2896.m6037(obj);
                            }
                        }
                        interfaceC85282 = interfaceC8528;
                        cls = cls2;
                        z5 = z2;
                    }
                }
                return;
            }
            return;
        }
        Class<?> cls3 = null;
        long jM60322 = abstractC2896.m6032(j2);
        if ((JSONWriter$Feature.NotWriteEmptyArray.mask & jM60322) == 0 || !list.isEmpty()) {
            m14057(abstractC2896);
            boolean z7 = (JSONWriter$Feature.ReferenceDetection.mask & jM60322) != 0;
            abstractC2896.mo5954();
            InterfaceC8528 interfaceC8528M139922 = null;
            int i2 = 0;
            while (i2 < list.size()) {
                if (i2 != 0) {
                    abstractC2896.mo5937();
                }
                boolean z8 = z7;
                Object obj2 = list.get(i2);
                if (obj2 == null) {
                    abstractC2896.mo5922();
                } else {
                    Class<?> cls4 = obj2.getClass();
                    if (cls4 == String.class) {
                        abstractC2896.mo5972((String) obj2);
                    } else {
                        if (cls4 == cls3) {
                            cls4 = cls3;
                            z = z8;
                        } else {
                            boolean zM60282 = abstractC2896.m6028();
                            interfaceC8528M139922 = m13992(abstractC2896, cls4);
                            if (zM60282) {
                                zM60282 = !C8544.m14084(cls4);
                            }
                            z = zM60282;
                        }
                        InterfaceC8528 interfaceC85283 = interfaceC8528M139922;
                        if (z) {
                            if (abstractC2896.m6045(i2, obj2)) {
                                j = jM60322;
                            }
                            interfaceC8528M139922 = interfaceC85283;
                            cls3 = cls4;
                            z7 = z;
                            i2++;
                            jM60322 = j;
                        } else if (this.f23602) {
                            if (abstractC28962.f9165 == null) {
                                abstractC28962.f9165 = new IdentityHashMap(8);
                            }
                            abstractC28962.f9165.putIfAbsent(obj2, C2893.f9140);
                        }
                        j = jM60322;
                        interfaceC85283.mo5634(abstractC28962, obj2, null, this.f23353, j);
                        if (z) {
                            abstractC2896.m6037(obj2);
                        }
                        interfaceC8528M139922 = interfaceC85283;
                        cls3 = cls4;
                        z7 = z;
                        i2++;
                        jM60322 = j;
                    }
                }
                z7 = z8;
                j = jM60322;
                i2++;
                jM60322 = j;
            }
            abstractC2896.mo5950();
        }
    }
}
