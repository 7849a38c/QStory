package p391;

import androidx.compose.foundation.draganddrop.AbstractC0455;
import bsh.C2632;
import com.bumptech.glide.AbstractC3056;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.AbstractC4338;
import kotlin.collections.AbstractC4343;
import kotlin.collections.AbstractC4344;
import p087.C7084;
import p087.C7099;
import p088.AbstractC7164;
import p088.AbstractC7172;
import p088.C7148;
import p088.C7153;
import p088.C7157;
import p088.C7158;
import p088.C7159;
import p089.C7176;
import p089.InterfaceC7180;
import p251.C8179;
import p251.SharedPreferencesC8171;

/* JADX INFO: renamed from: 飘花落叶言苏楪哲兰世子.飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C9111 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public static String f25479 = "";

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final SharedPreferencesC8171 f25480;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final C7158 f25481;

    public C9111(String str, String str2) {
        this.f25481 = AbstractC0455.m1152(new C7176(25));
        if (f25479.length() != 0) {
            this.f25480 = new C8179(f25479, str).m13648();
        } else {
            C2632.m5294("storePath is empty(请使用KvHelper.initialize(String path)初始化");
            throw null;
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public final void m14638(Object obj, String str) {
        obj.getClass();
        boolean z = obj instanceof String;
        SharedPreferencesC8171 sharedPreferencesC8171 = this.f25480;
        if (z) {
            sharedPreferencesC8171.putString(str, (String) obj);
            return;
        }
        if (obj instanceof Integer) {
            sharedPreferencesC8171.putInt(str, ((Number) obj).intValue());
            return;
        }
        if (obj instanceof Boolean) {
            sharedPreferencesC8171.putBoolean(str, ((Boolean) obj).booleanValue());
            return;
        }
        if (obj instanceof Float) {
            sharedPreferencesC8171.putFloat(str, ((Number) obj).floatValue());
            return;
        }
        if (obj instanceof Long) {
            sharedPreferencesC8171.putLong(str, ((Number) obj).longValue());
            return;
        }
        if (obj instanceof Double) {
            sharedPreferencesC8171.m13632(str, ((Number) obj).doubleValue());
            return;
        }
        if (obj instanceof byte[]) {
            sharedPreferencesC8171.m13628(str, (byte[]) obj);
            return;
        }
        boolean z2 = obj instanceof Collection;
        C7158 c7158 = this.f25481;
        if (z2) {
            AbstractC7172 abstractC7172M14642 = m14642(obj);
            c7158.getClass();
            sharedPreferencesC8171.putString(str, c7158.m12398(AbstractC7172.Companion.serializer(), abstractC7172M14642));
        } else {
            if (!(obj instanceof Map)) {
                sharedPreferencesC8171.putString(str, c7158.m12398(AbstractC3056.m6714(c7158.f19131, obj.getClass()), obj));
                return;
            }
            AbstractC7172 abstractC7172M146422 = m14642(obj);
            c7158.getClass();
            sharedPreferencesC8171.putString(str, c7158.m12398(AbstractC7172.Companion.serializer(), abstractC7172M146422));
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final String m14639(String str, String str2) {
        str2.getClass();
        String string = this.f25480.getString(str, str2);
        return string == null ? "" : string;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final Object m14640(String str, InterfaceC7180 interfaceC7180) {
        String string = this.f25480.getString(str, "");
        if (string == null || string.length() == 0) {
            return null;
        }
        return this.f25481.m12400(string, interfaceC7180);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final ArrayList m14641(Class cls, String str) {
        C7158 c7158 = this.f25481;
        InterfaceC7180 interfaceC7180M6714 = AbstractC3056.m6714(c7158.f19131, cls);
        String string = this.f25480.getString(str, "");
        return (string == null || string.length() == 0) ? new ArrayList() : AbstractC4343.m8799((Collection) c7158.m12400(string, new C7099(interfaceC7180M6714, 0)));
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final AbstractC7172 m14642(Object obj) {
        if (obj == null) {
            return C7159.INSTANCE;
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
        if (obj instanceof List) {
            Iterable iterable = (Iterable) obj;
            ArrayList arrayList = new ArrayList(AbstractC4344.m8832(iterable, 10));
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                arrayList.add(m14642(it.next()));
            }
            return new C7153(arrayList);
        }
        if (!(obj instanceof Map)) {
            C7158 c7158 = this.f25481;
            return c7158.m12399(AbstractC3056.m6714(c7158.f19131, obj.getClass()), obj);
        }
        Set<Map.Entry> setEntrySet = ((Map) obj).entrySet();
        int iM8779 = AbstractC4338.m8779(AbstractC4344.m8832(setEntrySet, 10));
        if (iM8779 < 16) {
            iM8779 = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iM8779);
        for (Map.Entry entry : setEntrySet) {
            Pair pair = new Pair(String.valueOf(entry.getKey()), m14642(entry.getValue()));
            linkedHashMap.put(pair.getFirst(), pair.getSecond());
        }
        return new C7148(linkedHashMap);
    }

    public /* synthetic */ C9111(String str, int i) {
        this(str, "");
    }
}
