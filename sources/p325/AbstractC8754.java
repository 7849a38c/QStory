package p325;

import androidx.activity.AbstractC0053;
import androidx.compose.foundation.draganddrop.AbstractC0455;
import com.bumptech.glide.AbstractC3056;
import com.google.gson.C3252;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.AbstractC5186;
import kotlin.InterfaceC5183;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.AbstractC4338;
import kotlin.collections.AbstractC4344;
import kotlin.text.AbstractC5137;
import kotlinx.serialization.json.JsonDecodingException;
import p052.InterfaceC6554;
import p087.C7084;
import p088.AbstractC7144;
import p088.AbstractC7164;
import p088.AbstractC7172;
import p088.C7148;
import p088.C7153;
import p088.C7157;
import p088.C7158;
import p088.C7159;
import p088.C7163;
import p088.C7167;
import p089.C7176;

/* JADX INFO: renamed from: 飘花落叶言苏世哲兰子楪.飘花落叶言子楪哲世兰苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC8754 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static final C7158 f24675 = AbstractC0455.m1152(new C7176(20));

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public static final InterfaceC5183 f24674 = AbstractC5186.m10210(new C7163(27));

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public static final C7148 m14418(C7148 c7148, String str) {
        AbstractC3056.m6668(-3540424135452937907L);
        c7148.getClass();
        AbstractC3056.m6668(-3540478612818120371L);
        Object obj = c7148.get(str);
        if (obj instanceof C7148) {
            return (C7148) obj;
        }
        return null;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public static final int m14419(C7148 c7148, String str) {
        Long lValueOf;
        AbstractC3056.m6668(-3540424135452937907L);
        c7148.getClass();
        AbstractC3056.m6668(-3540478612818120371L);
        AbstractC7172 abstractC7172 = (AbstractC7172) c7148.get(str);
        if (abstractC7172 != null) {
            Integer numValueOf = null;
            try {
                lValueOf = Long.valueOf(AbstractC7164.m12408(AbstractC7164.m12402(abstractC7172)));
            } catch (JsonDecodingException unused) {
                lValueOf = null;
            }
            if (lValueOf != null) {
                long jLongValue = lValueOf.longValue();
                if (-2147483648L <= jLongValue && jLongValue <= 2147483647L) {
                    numValueOf = Integer.valueOf((int) jLongValue);
                }
            }
            if (numValueOf != null) {
                return numValueOf.intValue();
            }
        }
        return 0;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public static final float m14420(C7148 c7148, String str) {
        AbstractC3056.m6668(-3540424135452937907L);
        c7148.getClass();
        AbstractC3056.m6668(-3540478612818120371L);
        AbstractC7172 abstractC7172 = (AbstractC7172) c7148.get(str);
        if (abstractC7172 != null) {
            String strMo12397 = AbstractC7164.m12402(abstractC7172).mo12397();
            strMo12397.getClass();
            Float fValueOf = AbstractC5137.m10123(strMo12397) ? Float.valueOf(Float.parseFloat(strMo12397)) : null;
            if (fValueOf != null) {
                return fValueOf.floatValue();
            }
        }
        return 0.0f;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public static final double m14421(C7148 c7148, String str) {
        Double dM10122;
        AbstractC3056.m6668(-3540424135452937907L);
        c7148.getClass();
        AbstractC3056.m6668(-3540478612818120371L);
        AbstractC7172 abstractC7172 = (AbstractC7172) c7148.get(str);
        if (abstractC7172 == null || (dM10122 = AbstractC5137.m10122(AbstractC7164.m12402(abstractC7172).mo12397())) == null) {
            return 0.0d;
        }
        return dM10122.doubleValue();
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public static final Boolean m14422(C7148 c7148, String str) {
        AbstractC3056.m6668(-3540424135452937907L);
        c7148.getClass();
        AbstractC3056.m6668(-3540478612818120371L);
        AbstractC7172 abstractC7172 = (AbstractC7172) c7148.get(str);
        if (abstractC7172 != null) {
            return AbstractC7164.m12404(AbstractC7164.m12402(abstractC7172));
        }
        return null;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static final C7148 m14423() {
        return m14431(new C7176(21));
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪哲世兰苏, reason: contains not printable characters */
    public static final Map m14424(C7148 c7148) {
        Map mapM14425 = c7148 != null ? m14425(c7148) : null;
        return mapM14425 == null ? AbstractC4338.m8781() : mapM14425;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪哲世苏兰, reason: contains not printable characters */
    public static final Map m14425(C7148 c7148) {
        AbstractC3056.m6668(-3540424135452937907L);
        c7148.getClass();
        Map map = c7148.f19120;
        if (map.isEmpty()) {
            return AbstractC4338.m8781();
        }
        Set<Map.Entry> setEntrySet = map.entrySet();
        int iM8779 = AbstractC4338.m8779(AbstractC4344.m8832(setEntrySet, 10));
        if (iM8779 < 16) {
            iM8779 = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iM8779);
        for (Map.Entry entry : setEntrySet) {
            String str = (String) entry.getKey();
            AbstractC7172 abstractC7172 = (AbstractC7172) entry.getValue();
            Pair pair = new Pair(str, abstractC7172 instanceof AbstractC7144 ? ((AbstractC7144) abstractC7172).mo12397() : m14428(abstractC7172));
            linkedHashMap.put(pair.getFirst(), pair.getSecond());
        }
        return linkedHashMap;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
    public static final String m14426(C7148 c7148, String str) {
        AbstractC3056.m6668(-3540424135452937907L);
        c7148.getClass();
        AbstractC3056.m6668(-3540478612818120371L);
        AbstractC7172 abstractC7172 = (AbstractC7172) c7148.get(str);
        if (abstractC7172 == null) {
            return null;
        }
        AbstractC7144 abstractC7144M12402 = AbstractC7164.m12402(abstractC7172);
        if (abstractC7144M12402 instanceof C7159) {
            return null;
        }
        return abstractC7144M12402.mo12397();
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
    public static final long m14427(C7148 c7148, String str) {
        Long lValueOf;
        AbstractC3056.m6668(-3540424135452937907L);
        c7148.getClass();
        AbstractC3056.m6668(-3540478612818120371L);
        AbstractC7172 abstractC7172 = (AbstractC7172) c7148.get(str);
        if (abstractC7172 == null) {
            return 0L;
        }
        try {
            lValueOf = Long.valueOf(AbstractC7164.m12408(AbstractC7164.m12402(abstractC7172)));
        } catch (JsonDecodingException unused) {
            lValueOf = null;
        }
        if (lValueOf != null) {
            return lValueOf.longValue();
        }
        return 0L;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰世哲, reason: contains not printable characters */
    public static final String m14428(AbstractC7172 abstractC7172) {
        AbstractC3056.m6668(-3540424135452937907L);
        abstractC7172.getClass();
        return f24675.m12398(AbstractC7172.Companion.serializer(), m14429(abstractC7172));
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰哲世, reason: contains not printable characters */
    public static final AbstractC7172 m14429(Object obj) {
        Object objM162;
        if (obj == null) {
            return C7159.INSTANCE;
        }
        if (obj instanceof AbstractC7172) {
            return (AbstractC7172) obj;
        }
        if (obj instanceof String) {
            return AbstractC7164.m12406((String) obj);
        }
        if (obj instanceof Number) {
            return AbstractC7164.m12407((Number) obj);
        }
        if (obj instanceof Boolean) {
            C7084 c7084 = AbstractC7164.f19141;
            return new C7157((Boolean) obj, false, null);
        }
        if (obj instanceof Map) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : ((Map) obj).entrySet()) {
                Object key = entry.getKey();
                Object value = entry.getValue();
                if (key != null) {
                    String string = key.toString();
                    AbstractC7172 abstractC7172M14429 = m14429(value);
                    string.getClass();
                    abstractC7172M14429.getClass();
                }
            }
            return new C7148(linkedHashMap);
        }
        if (obj instanceof Iterable) {
            ArrayList arrayList = new ArrayList();
            Iterator it = ((Iterable) obj).iterator();
            while (it.hasNext()) {
                AbstractC7172 abstractC7172M144292 = m14429(it.next());
                abstractC7172M144292.getClass();
                arrayList.add(abstractC7172M144292);
            }
            return new C7153(arrayList);
        }
        if (obj instanceof Object[]) {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : (Object[]) obj) {
                AbstractC7172 abstractC7172M144293 = m14429(obj2);
                abstractC7172M144293.getClass();
                arrayList2.add(abstractC7172M144293);
            }
            return new C7153(arrayList2);
        }
        try {
            C7158 c7158 = f24675;
            String strM7351 = ((C3252) f24674.getValue()).m7351(obj);
            AbstractC3056.m6668(-3540548354497072819L);
            strM7351.getClass();
            c7158.getClass();
            objM162 = Result.m8755constructorimpl((AbstractC7172) c7158.m12400(strM7351, C7167.f19143));
        } catch (Throwable th) {
            objM162 = AbstractC0053.m162(th);
        }
        if (Result.m8758exceptionOrNullimpl(objM162) != null) {
            objM162 = AbstractC7164.m12406(obj.toString());
        }
        return (AbstractC7172) objM162;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲世兰, reason: contains not printable characters */
    public static final C7153 m14430(InterfaceC6554 interfaceC6554) {
        AbstractC3056.m6668(-3540547847690931891L);
        C8763 c8763 = new C8763();
        interfaceC6554.invoke(c8763);
        return new C7153(c8763.f24691);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世, reason: contains not printable characters */
    public static final C7148 m14431(InterfaceC6554 interfaceC6554) {
        AbstractC3056.m6668(-3540547847690931891L);
        C8755 c8755 = new C8755();
        interfaceC6554.invoke(c8755);
        return new C7148(c8755.f24676);
    }
}
