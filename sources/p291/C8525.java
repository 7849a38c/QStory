package p291;

import com.alibaba.fastjson2.AbstractC2896;
import com.alibaba.fastjson2.InterfaceC2911;
import com.alibaba.fastjson2.util.AbstractC2859;
import com.alibaba.fastjson2.util.AbstractC2866;
import java.lang.reflect.Type;
import java.nio.charset.StandardCharsets;

/* JADX INFO: renamed from: 飘花落叶言楪子哲兰世苏.飘花落叶言子苏兰世楪哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C8525 extends AbstractC8456 {

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
    public static final C8525 f23706 = new C8525(Object.class);

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public final byte[] f23707;

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public final char[] f23708;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final Class f23709;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final long f23710;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final byte[] f23711;

    public C8525(Class cls) {
        String strConcat;
        this.f23709 = cls;
        if (cls == Object.class) {
            this.f23711 = InterfaceC2911.m6297("[O");
            this.f23710 = AbstractC2859.m5729("[0");
            strConcat = "{\"@type\":\"[O";
        } else {
            String str = "[" + AbstractC2866.m5898(cls);
            this.f23711 = InterfaceC2911.m6297(str);
            this.f23710 = AbstractC2859.m5729(str);
            strConcat = "{\"@type\":\"".concat(str);
        }
        String strConcat2 = strConcat.concat("\",\"@value\":[");
        this.f23708 = strConcat2.toCharArray();
        this.f23707 = strConcat2.getBytes(StandardCharsets.UTF_8);
    }

    @Override // p291.InterfaceC8528
    /* JADX INFO: renamed from: 飘花落叶言子楪兰苏世哲 */
    public final void mo5633(AbstractC2896 abstractC2896, Object obj, Object obj2, Type type, long j) {
        InterfaceC8528 interfaceC8528;
        AbstractC2896 abstractC28962;
        String strM6035;
        if (obj == null) {
            abstractC2896.mo5994();
            return;
        }
        boolean zM6028 = abstractC2896.m6028();
        Object[] objArr = (Object[]) obj;
        if (abstractC2896.m6014(obj, type)) {
            abstractC2896.mo5998(this.f23710, this.f23711);
        }
        abstractC2896.mo5995(objArr.length);
        Class<?> cls = null;
        int i = 0;
        boolean zM60282 = zM6028;
        InterfaceC8528 interfaceC85282 = null;
        while (i < objArr.length) {
            Object obj3 = objArr[i];
            if (obj3 == null) {
                abstractC2896.mo5922();
                abstractC28962 = abstractC2896;
            } else {
                Class<?> cls2 = obj3.getClass();
                if (cls2 == cls) {
                    interfaceC8528 = interfaceC85282;
                } else {
                    zM60282 = abstractC2896.m6028();
                    InterfaceC8528 interfaceC8528M6031 = abstractC2896.m6031(cls2);
                    if (zM60282) {
                        zM60282 = !C8544.m14084(cls2);
                    }
                    interfaceC8528 = interfaceC8528M6031;
                    cls = cls2;
                }
                if (!zM60282 || (strM6035 = abstractC2896.m6035(i, obj3)) == null) {
                    abstractC28962 = abstractC2896;
                    interfaceC8528.mo5633(abstractC28962, obj3, Integer.valueOf(i), this.f23709, 0L);
                    if (zM60282) {
                        abstractC28962.m6037(obj3);
                    }
                } else {
                    abstractC2896.mo5975(strM6035);
                    abstractC2896.m6037(obj3);
                    abstractC28962 = abstractC2896;
                }
                interfaceC85282 = interfaceC8528;
            }
            i++;
            abstractC2896 = abstractC28962;
        }
    }

    @Override // p291.InterfaceC8528
    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏世兰 */
    public final void mo5634(AbstractC2896 abstractC2896, Object obj, Object obj2, Type type, long j) {
        InterfaceC8528 interfaceC8528;
        Class<?> cls;
        String strM6035;
        if (abstractC2896.f9169) {
            mo5633(abstractC2896, obj, obj2, type, j);
            return;
        }
        if (obj == null) {
            abstractC2896.mo5994();
            return;
        }
        boolean zM6014 = abstractC2896.m6014(obj, type);
        if (!zM6014) {
            abstractC2896.mo5954();
        } else if (abstractC2896.f9175) {
            char[] cArr = this.f23708;
            abstractC2896.mo5965(cArr.length, cArr);
        } else {
            abstractC2896.mo5963(this.f23707);
        }
        boolean zM6028 = abstractC2896.m6028();
        Object[] objArr = (Object[]) obj;
        Class<?> cls2 = null;
        InterfaceC8528 interfaceC85282 = null;
        for (int i = 0; i < objArr.length; i++) {
            if (i != 0) {
                abstractC2896.mo5937();
            }
            Object obj3 = objArr[i];
            if (obj3 == null) {
                abstractC2896.mo5922();
            } else {
                Class<?> cls3 = obj3.getClass();
                if (cls3 == cls2) {
                    cls = cls2;
                    interfaceC8528 = interfaceC85282;
                } else {
                    zM6028 = abstractC2896.m6028();
                    InterfaceC8528 interfaceC8528M6031 = abstractC2896.m6031(cls3);
                    if (zM6028) {
                        zM6028 = !C8544.m14084(cls3);
                    }
                    interfaceC8528 = interfaceC8528M6031;
                    cls = cls3;
                }
                if (!zM6028 || (strM6035 = abstractC2896.m6035(i, obj3)) == null) {
                    interfaceC8528.mo5634(abstractC2896, obj3, Integer.valueOf(i), this.f23709, j);
                    if (zM6028) {
                        abstractC2896.m6037(obj3);
                    }
                } else {
                    abstractC2896.mo5975(strM6035);
                    abstractC2896.m6037(obj3);
                }
                interfaceC85282 = interfaceC8528;
                cls2 = cls;
            }
        }
        abstractC2896.mo5950();
        if (zM6014) {
            abstractC2896.mo5949();
        }
    }
}
