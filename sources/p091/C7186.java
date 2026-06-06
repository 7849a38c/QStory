package p091;

import androidx.compose.foundation.C1030;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.AbstractC5186;
import kotlin.InterfaceC5183;
import kotlin.Pair;
import kotlin.collections.AbstractC4338;
import kotlin.collections.AbstractC4343;
import kotlin.collections.AbstractC4344;
import kotlin.collections.C4337;
import kotlin.collections.C4340;
import kotlin.collections.C4341;
import kotlin.jvm.internal.AbstractC4394;
import kotlin.reflect.jvm.internal.types.AbstractC4921;
import p087.AbstractC7140;
import p087.InterfaceC7116;

/* JADX INFO: renamed from: 飘花落叶言世苏兰楪子哲.飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C7186 implements InterfaceC7187, InterfaceC7116 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public final String[] f19176;

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public final HashSet f19177;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final List f19178;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final int f19179;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final AbstractC4921 f19180;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final String f19181;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
    public final List[] f19182;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
    public final InterfaceC7187[] f19183;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰世哲, reason: contains not printable characters */
    public final InterfaceC7187[] f19184;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰哲世, reason: contains not printable characters */
    public final InterfaceC5183 f19185;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲世兰, reason: contains not printable characters */
    public final boolean[] f19186;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世, reason: contains not printable characters */
    public final Map f19187;

    public C7186(String str, AbstractC4921 abstractC4921, int i, List list, C7191 c7191) {
        list.getClass();
        this.f19181 = str;
        this.f19180 = abstractC4921;
        this.f19179 = i;
        this.f19178 = c7191.f19206;
        ArrayList arrayList = c7191.f19205;
        arrayList.getClass();
        HashSet hashSet = new HashSet(AbstractC4338.m8779(AbstractC4344.m8832(arrayList, 12)));
        AbstractC4343.m8806(arrayList, hashSet);
        this.f19177 = hashSet;
        int i2 = 0;
        this.f19176 = (String[]) arrayList.toArray(new String[0]);
        this.f19183 = AbstractC7140.m12388(c7191.f19203);
        this.f19182 = (List[]) c7191.f19202.toArray(new List[0]);
        ArrayList arrayList2 = c7191.f19208;
        arrayList2.getClass();
        boolean[] zArr = new boolean[arrayList2.size()];
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            zArr[i2] = ((Boolean) it.next()).booleanValue();
            i2++;
        }
        this.f19186 = zArr;
        String[] strArr = this.f19176;
        strArr.getClass();
        C4341 c4341 = new C4341(new C1030(strArr, 19), 1);
        ArrayList arrayList3 = new ArrayList(AbstractC4344.m8832(c4341, 10));
        Iterator it2 = c4341.iterator();
        while (true) {
            C4337 c4337 = (C4337) it2;
            if (!c4337.f12915.hasNext()) {
                this.f19187 = AbstractC4338.m8783(arrayList3);
                this.f19184 = AbstractC7140.m12388(list);
                this.f19185 = AbstractC5186.m10210(new C1030(this, 29));
                return;
            }
            C4340 c4340 = (C4340) c4337.next();
            arrayList3.add(new Pair(c4340.f12919, Integer.valueOf(c4340.f12920)));
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C7186) {
            InterfaceC7187 interfaceC7187 = (InterfaceC7187) obj;
            if (this.f19181.equals(interfaceC7187.mo12356()) && Arrays.equals(this.f19184, ((C7186) obj).f19184)) {
                int iMo12354 = interfaceC7187.mo12354();
                int i = this.f19179;
                if (i == iMo12354) {
                    for (int i2 = 0; i2 < i; i2++) {
                        InterfaceC7187[] interfaceC7187Arr = this.f19183;
                        if (AbstractC4394.m8917(interfaceC7187Arr[i2].mo12356(), interfaceC7187.mo12357(i2).mo12356()) && AbstractC4394.m8917(interfaceC7187Arr[i2].getKind(), interfaceC7187.mo12357(i2).getKind())) {
                        }
                    }
                    return true;
                }
            }
        }
        return false;
    }

    @Override // p091.InterfaceC7187
    public final List getAnnotations() {
        return this.f19178;
    }

    @Override // p091.InterfaceC7187
    public final AbstractC4921 getKind() {
        return this.f19180;
    }

    public final int hashCode() {
        return ((Number) this.f19185.getValue()).intValue();
    }

    public final String toString() {
        return AbstractC7140.m12393(this);
    }

    @Override // p091.InterfaceC7187
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏 */
    public final String mo12353(int i) {
        return this.f19176[i];
    }

    @Override // p091.InterfaceC7187
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲 */
    public final int mo12354() {
        return this.f19179;
    }

    @Override // p091.InterfaceC7187
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏 */
    public final int mo12355(String str) {
        str.getClass();
        Integer num = (Integer) this.f19187.get(str);
        if (num != null) {
            return num.intValue();
        }
        return -3;
    }

    @Override // p087.InterfaceC7116
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲 */
    public final Set mo12379() {
        return this.f19177;
    }

    @Override // p091.InterfaceC7187
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public final String mo12356() {
        return this.f19181;
    }

    @Override // p091.InterfaceC7187
    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲 */
    public final InterfaceC7187 mo12357(int i) {
        return this.f19183[i];
    }

    @Override // p091.InterfaceC7187
    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰 */
    public final List mo12358(int i) {
        return this.f19182[i];
    }

    @Override // p091.InterfaceC7187
    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲世兰 */
    public final boolean mo12359(int i) {
        return this.f19186[i];
    }
}
