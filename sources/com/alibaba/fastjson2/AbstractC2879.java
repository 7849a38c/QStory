package com.alibaba.fastjson2;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import p291.AbstractC8499;
import p291.C8529;
import p291.InterfaceC8528;

/* JADX INFO: renamed from: com.alibaba.fastjson2.飘花落叶言子世楪兰哲苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2879 extends AbstractC2877 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public final Function f9103;

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public final long[] f9104;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final String[] f9105;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final long f9106;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final String f9107;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
    public boolean f9108;

    public AbstractC2879(String str, long j) {
        this.f9108 = true;
        this.f9107 = str;
        this.f9106 = j;
        this.f9105 = null;
        this.f9104 = null;
        this.f9103 = null;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public boolean mo5911() {
        return this instanceof C2887;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public abstract boolean mo5912(Object obj);

    @Override // com.alibaba.fastjson2.AbstractC2877
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰 */
    public boolean mo5910(C2925 c2925, Object obj) {
        AbstractC8499 abstractC8499Mo14070;
        AbstractC8499 abstractC8499Mo140702;
        if (obj != null) {
            C2894 c2894M6321 = c2925.f9272.m6321();
            boolean z = obj instanceof Map;
            long[] jArr = this.f9104;
            String str = this.f9107;
            Function function = this.f9103;
            String[] strArr = this.f9105;
            if (z) {
                if (str != null) {
                    obj = ((Map) obj).get(str);
                }
                if (obj == null) {
                    return mo5911();
                }
                if (strArr != null) {
                    for (int i = 0; i < strArr.length; i++) {
                        String str2 = strArr[i];
                        if (obj instanceof Map) {
                            obj = ((Map) obj).get(str2);
                        } else {
                            InterfaceC8528 interfaceC8528M5982 = c2894M6321.m5982(obj.getClass());
                            if ((interfaceC8528M5982 instanceof C8529) && (abstractC8499Mo140702 = interfaceC8528M5982.mo14070(jArr[i])) != null) {
                                obj = abstractC8499Mo140702.mo13974(obj);
                            }
                        }
                        if (obj == null) {
                            return this instanceof C2887;
                        }
                    }
                }
                if (function != null) {
                    obj = function.apply(obj);
                }
                return mo5912(obj);
            }
            InterfaceC8528 interfaceC8528M59822 = c2894M6321.m5982(obj.getClass());
            if (interfaceC8528M59822 instanceof C8529) {
                Object objMo13974 = interfaceC8528M59822.mo14070(this.f9106).mo13974(obj);
                if (objMo13974 != null) {
                    if (strArr != null) {
                        for (int i2 = 0; i2 < strArr.length; i2++) {
                            String str3 = strArr[i2];
                            if (objMo13974 instanceof Map) {
                                objMo13974 = ((Map) objMo13974).get(str3);
                            } else {
                                InterfaceC8528 interfaceC8528M59823 = c2894M6321.m5982(objMo13974.getClass());
                                if ((interfaceC8528M59823 instanceof C8529) && (abstractC8499Mo14070 = interfaceC8528M59823.mo14070(jArr[i2])) != null) {
                                    objMo13974 = abstractC8499Mo14070.mo13974(objMo13974);
                                }
                            }
                            if (objMo13974 != null) {
                            }
                        }
                    }
                    if (function != null) {
                        objMo13974 = function.apply(objMo13974);
                    }
                    return mo5912(objMo13974);
                }
            } else {
                if (function != null) {
                    return mo5912(function.apply(obj));
                }
                if (str == null) {
                    return mo5912(obj);
                }
            }
        }
        return false;
    }

    @Override // com.alibaba.fastjson2.AbstractC2951
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲 */
    public final void mo5908(C2925 c2925) {
        C2925 c29252 = c2925.f9271;
        Object obj = c29252 == null ? c2925.f9268 : c29252.f9267;
        int i = 0;
        if (obj instanceof List) {
            List list = (List) obj;
            JSONArray jSONArray = new JSONArray(list.size());
            while (i < list.size()) {
                Object obj2 = list.get(i);
                if (mo5910(c2925, obj2)) {
                    jSONArray.add(obj2);
                }
                i++;
            }
            c2925.f9267 = jSONArray;
            c2925.f9273 = true;
            return;
        }
        if (obj instanceof Object[]) {
            Object[] objArr = (Object[]) obj;
            JSONArray jSONArray2 = new JSONArray(objArr.length);
            int length = objArr.length;
            while (i < length) {
                Object obj3 = objArr[i];
                if (mo5910(c2925, obj3)) {
                    jSONArray2.add(obj3);
                }
                i++;
            }
            c2925.f9267 = jSONArray2;
            c2925.f9273 = true;
            return;
        }
        if (!(obj instanceof C2920)) {
            if (mo5910(c2925, obj)) {
                c2925.f9267 = obj;
                c2925.f9273 = true;
                return;
            }
            return;
        }
        JSONArray jSONArray3 = new JSONArray();
        for (Object obj4 : ((C2920) obj).f9258) {
            if (this.f9108 && (obj4 instanceof Collection)) {
                for (Object obj5 : (Collection) obj4) {
                    if (mo5910(c2925, obj5)) {
                        jSONArray3.add(obj5);
                    }
                }
            } else if (mo5910(c2925, obj4)) {
                jSONArray3.add(obj4);
            }
        }
        c2925.f9267 = jSONArray3;
        c2925.f9273 = true;
    }

    @Override // com.alibaba.fastjson2.AbstractC2951
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public final void mo5909(AbstractC2898 abstractC2898, C2925 c2925) {
        if (c2925.f9271 == null) {
            c2925.f9268 = abstractC2898.mo6078();
        }
        mo5908(c2925);
    }

    public AbstractC2879(String str, long j, String[] strArr, long[] jArr, Function function) {
        this.f9108 = true;
        this.f9107 = str;
        this.f9106 = j;
        this.f9105 = strArr;
        this.f9104 = jArr;
        this.f9103 = function;
    }
}
