package kotlinx.serialization.json.internal;

import androidx.activity.AbstractC0053;
import androidx.activity.compose.C0004;
import androidx.compose.foundation.draganddrop.AbstractC0455;
import androidx.core.view.C2242;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.AbstractC4338;
import kotlin.collections.EmptySet;
import kotlin.jvm.internal.AbstractC4394;
import kotlin.jvm.internal.AbstractC4395;
import kotlin.jvm.internal.C4396;
import kotlinx.serialization.json.JsonDecodingException;
import p007.AbstractC6133;
import p087.AbstractC7140;
import p088.AbstractC7155;
import p088.AbstractC7172;
import p088.C7148;
import p090.InterfaceC7185;
import p091.C7189;
import p091.InterfaceC7187;

/* JADX INFO: renamed from: kotlinx.serialization.json.internal.飘花落叶言子楪哲苏世兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public class C5502 extends AbstractC5491 {

    /* JADX INFO: renamed from: 飘花落叶言子楪兰哲世苏, reason: contains not printable characters */
    public int f15220;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰哲苏世, reason: contains not printable characters */
    public boolean f15221;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰苏世哲, reason: contains not printable characters */
    public final C7148 f15222;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰苏哲世, reason: contains not printable characters */
    public final InterfaceC7187 f15223;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5502(AbstractC7155 abstractC7155, C7148 c7148, String str, InterfaceC7187 interfaceC7187) {
        super(abstractC7155, str);
        abstractC7155.getClass();
        c7148.getClass();
        this.f15222 = c7148;
        this.f15223 = interfaceC7187;
    }

    @Override // kotlinx.serialization.json.internal.AbstractC5491, p090.InterfaceC7183
    /* JADX INFO: renamed from: 飘花落叶言子世哲楪兰苏 */
    public final boolean mo6865() {
        return !this.f15221 && super.mo6865();
    }

    @Override // kotlinx.serialization.json.internal.AbstractC5491
    /* JADX INFO: renamed from: 飘花落叶言子世哲苏楪兰, reason: merged with bridge method [inline-methods] */
    public C7148 mo10648() {
        return this.f15222;
    }

    @Override // kotlinx.serialization.json.internal.AbstractC5491
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏 */
    public AbstractC7172 mo10651(String str) {
        str.getClass();
        return (AbstractC7172) AbstractC4338.m8780(str, mo10648());
    }

    @Override // kotlinx.serialization.json.internal.AbstractC5491, p090.InterfaceC7183
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰 */
    public final InterfaceC7185 mo6876(InterfaceC7187 interfaceC7187) {
        interfaceC7187.getClass();
        InterfaceC7187 interfaceC71872 = this.f15223;
        if (interfaceC7187 != interfaceC71872) {
            return super.mo6876(interfaceC7187);
        }
        AbstractC7172 abstractC7172M10664 = m10664();
        String strMo12356 = interfaceC71872.mo12356();
        boolean z = abstractC7172M10664 instanceof C7148;
        AbstractC7155 abstractC7155 = this.f15180;
        if (z) {
            return new C5502(abstractC7155, (C7148) abstractC7172M10664, this.f15178, interfaceC71872);
        }
        StringBuilder sb = new StringBuilder("Expected ");
        C4396 c4396 = AbstractC4395.f12971;
        sb.append(c4396.mo8927(C7148.class).getSimpleName());
        sb.append(", but had ");
        sb.append(c4396.mo8927(abstractC7172M10664.getClass()).getSimpleName());
        String strM146 = AbstractC0053.m146(sb, " as the serialized body of ", strMo12356);
        String strM10646 = m10646();
        String string = abstractC7155.f19132.f19165 ? AbstractC5506.m10694(-1, abstractC7172M10664.toString()).toString() : null;
        throw new JsonDecodingException(AbstractC5506.m10701(strM146, strM10646, null, -1, string), strM146, -1, strM10646, string, null);
    }

    @Override // kotlinx.serialization.json.internal.AbstractC5491, p090.InterfaceC7185
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public void mo6877(InterfaceC7187 interfaceC7187) {
        Set setM1156;
        interfaceC7187.getClass();
        AbstractC7155 abstractC7155 = this.f15180;
        if (AbstractC5506.m10691(abstractC7155, interfaceC7187) || (interfaceC7187.getKind() instanceof C7189)) {
            return;
        }
        AbstractC5506.m10695(abstractC7155, interfaceC7187);
        if (this.f15177.f19162) {
            Set setM12389 = AbstractC7140.m12389(interfaceC7187);
            C2242 c2242 = abstractC7155.f19130;
            c2242.getClass();
            Map map = (Map) ((ConcurrentHashMap) c2242.f6536).get(interfaceC7187);
            Object obj = map != null ? map.get(AbstractC5506.f15230) : null;
            if (obj == null) {
                obj = null;
            }
            Map map2 = (Map) obj;
            Set setKeySet = map2 != null ? map2.keySet() : null;
            if (setKeySet == null) {
                setKeySet = EmptySet.INSTANCE;
            }
            setM1156 = AbstractC0455.m1156(setM12389, setKeySet);
        } else {
            setM1156 = AbstractC7140.m12389(interfaceC7187);
        }
        for (String str : mo10648().f19120.keySet()) {
            if (!setM1156.contains(str) && !AbstractC4394.m8917(str, this.f15178)) {
                String strM11558 = AbstractC6133.m11558('\'', "Encountered an unknown key '", str);
                String strM10646 = m10646();
                String string = abstractC7155.f19132.f19165 ? AbstractC5506.m10694(-1, mo10648().toString()).toString() : null;
                throw new JsonDecodingException(AbstractC5506.m10701(strM11558, strM10646, "Use 'ignoreUnknownKeys = true' in 'Json {}' builder or '@JsonIgnoreUnknownKeys' annotation to ignore unknown keys.", -1, string), strM11558, -1, strM10646, string, "Use 'ignoreUnknownKeys = true' in 'Json {}' builder or '@JsonIgnoreUnknownKeys' annotation to ignore unknown keys.");
            }
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪兰哲世苏 */
    public int mo10672(InterfaceC7187 interfaceC7187) {
        interfaceC7187.getClass();
        while (this.f15220 < interfaceC7187.mo12354()) {
            int i = this.f15220;
            this.f15220 = i + 1;
            String strM10649 = m10649(interfaceC7187, i);
            int i2 = this.f15220 - 1;
            this.f15221 = false;
            if (!mo10648().containsKey(strM10649)) {
                boolean z = (this.f15180.f19132.f19157 || interfaceC7187.mo12359(i2) || !interfaceC7187.mo12357(i2).mo12384()) ? false : true;
                this.f15221 = z;
                if (z) {
                }
            }
            this.f15177.getClass();
            return i2;
        }
        return -1;
    }

    @Override // kotlinx.serialization.json.internal.AbstractC5491
    /* JADX INFO: renamed from: 飘花落叶言子楪兰苏哲世 */
    public String mo10657(InterfaceC7187 interfaceC7187, int i) throws NoSuchMethodException {
        interfaceC7187.getClass();
        AbstractC7155 abstractC7155 = this.f15180;
        AbstractC5506.m10695(abstractC7155, interfaceC7187);
        String strMo12353 = interfaceC7187.mo12353(i);
        if (this.f15177.f19162 && !mo10648().f19120.keySet().contains(strMo12353)) {
            C2242 c2242 = abstractC7155.f19130;
            C0004 c0004 = new C0004(interfaceC7187, 9, abstractC7155);
            c2242.getClass();
            ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) c2242.f6536;
            Map map = (Map) concurrentHashMap.get(interfaceC7187);
            Object obj = null;
            C5507 c5507 = AbstractC5506.f15230;
            Object objInvoke = map != null ? map.get(c5507) : null;
            if (objInvoke == null) {
                objInvoke = null;
            }
            if (objInvoke == null) {
                objInvoke = c0004.invoke();
                Object concurrentHashMap2 = concurrentHashMap.get(interfaceC7187);
                if (concurrentHashMap2 == null) {
                    concurrentHashMap2 = new ConcurrentHashMap(2);
                    concurrentHashMap.put(interfaceC7187, concurrentHashMap2);
                }
                ((Map) concurrentHashMap2).put(c5507, objInvoke);
            }
            Map map2 = (Map) objInvoke;
            Iterator it = mo10648().f19120.keySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                Integer num = (Integer) map2.get((String) next);
                if (num != null && num.intValue() == i) {
                    obj = next;
                    break;
                }
            }
            String str = (String) obj;
            if (str != null) {
                return str;
            }
        }
        return strMo12353;
    }

    public /* synthetic */ C5502(AbstractC7155 abstractC7155, C7148 c7148, String str, int i) {
        this(abstractC7155, c7148, (i & 4) != 0 ? null : str, (InterfaceC7187) null);
    }
}
