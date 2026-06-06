package p394;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.AbstractC4346;
import kotlin.jvm.internal.AbstractC4394;
import kotlin.reflect.jvm.internal.types.AbstractC4921;
import net.bytebuddy.description.method.MethodDescription;
import org.luckypray.dexkit.query.enums.MatchType;
import org.luckypray.dexkit.query.enums.StringMatchType;
import org.luckypray.dexkit.query.enums.UsingType;
import org.luckypray.dexkit.query.matchers.C5708;
import org.luckypray.dexkit.query.matchers.C5709;
import org.luckypray.dexkit.query.matchers.C5713;
import org.luckypray.dexkit.query.matchers.C5714;
import org.luckypray.dexkit.query.matchers.C5715;
import org.luckypray.dexkit.query.matchers.C5716;
import org.luckypray.dexkit.result.C5727;
import org.luckypray.dexkit.result.MethodDataList;
import org.luckypray.dexkit.util.AbstractC5730;
import p033.AbstractC6321;
import p035.C6337;
import p053.AbstractC6557;
import p366.C8942;
import p366.C8943;
import p366.C8944;
import p366.C8945;
import p368.C8953;
import p391.C9111;
import p392.AbstractC9118;

/* JADX INFO: renamed from: 飘花落叶言苏楪哲子兰世.飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C9124 extends AbstractC6557 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public Class f25511;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public Class f25513;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final ArrayList f25512 = new ArrayList();

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public final ArrayList f25510 = new ArrayList();

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
    public final ArrayList f25518 = new ArrayList();

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
    public final ArrayList f25517 = new ArrayList();

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲世兰, reason: contains not printable characters */
    public final ArrayList f25521 = new ArrayList();

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世, reason: contains not printable characters */
    public int f25522 = -1;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰世哲, reason: contains not printable characters */
    public final int f25519 = -1;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰哲世, reason: contains not printable characters */
    public final MatchType f25520 = MatchType.Contains;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲世苏兰, reason: contains not printable characters */
    public final ArrayList f25515 = new ArrayList();

    /* JADX INFO: renamed from: 飘花落叶言子楪哲世兰苏, reason: contains not printable characters */
    public final ArrayList f25514 = new ArrayList();

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏世兰, reason: contains not printable characters */
    public final ArrayList f25516 = new ArrayList();

    public final String toString() {
        StringBuilder sb = new StringBuilder("mf");
        Class cls = this.f25513;
        if (cls != null) {
            sb.append(cls.getName());
        }
        Class cls2 = this.f25511;
        if (cls2 != null) {
            sb.append(cls2.getName());
        }
        ArrayList arrayList = this.f25512;
        if (!arrayList.isEmpty()) {
            sb.append(arrayList);
        }
        ArrayList arrayList2 = this.f25518;
        if (!arrayList2.isEmpty()) {
            sb.append(arrayList2);
        }
        ArrayList arrayList3 = this.f25517;
        if (!arrayList3.isEmpty()) {
            sb.append(arrayList3);
        }
        ArrayList arrayList4 = this.f25516;
        if (!arrayList4.isEmpty()) {
            sb.append(arrayList4);
        }
        ArrayList arrayList5 = this.f25521;
        if (!arrayList5.isEmpty()) {
            sb.append(arrayList5);
        }
        int i = this.f25522;
        if (i != -1) {
            sb.append(i);
        }
        int i2 = this.f25519;
        if (i2 != -1) {
            sb.append(i2);
        }
        ArrayList arrayList6 = this.f25510;
        if (!arrayList6.isEmpty()) {
            sb.append(arrayList6);
        }
        ArrayList arrayList7 = this.f25515;
        if (!arrayList7.isEmpty()) {
            sb.append(arrayList7);
        }
        ArrayList arrayList8 = this.f25514;
        if (!arrayList8.isEmpty()) {
            sb.append(arrayList8);
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: 飘花落叶言子苏世哲楪兰, reason: contains not printable characters */
    public final void m14685(String... strArr) {
        this.f25510.addAll(Arrays.asList(strArr));
    }

    /* JADX INFO: renamed from: 飘花落叶言子苏世楪兰哲, reason: contains not printable characters */
    public final void m14686(String... strArr) {
        this.f25515.addAll(Arrays.asList(strArr));
    }

    /* JADX INFO: renamed from: 飘花落叶言子苏世楪哲兰, reason: contains not printable characters */
    public final void m14687(Class... clsArr) {
        this.f25512.addAll(Arrays.asList(clsArr));
    }

    /* JADX INFO: renamed from: 飘花落叶言子苏楪世兰哲, reason: contains not printable characters */
    public final C8953 m14688() {
        C8953 c8953 = new C8953();
        ArrayList arrayList = this.f25515;
        if (!arrayList.isEmpty()) {
            String[] strArr = (String[]) arrayList.toArray(new String[0]);
            strArr.getClass();
            c8953.f25181 = AbstractC4346.m8850(strArr);
        }
        ArrayList arrayList2 = this.f25514;
        if (!arrayList2.isEmpty()) {
            String[] strArr2 = (String[]) arrayList2.toArray(new String[0]);
            strArr2.getClass();
            c8953.f25180 = AbstractC4346.m8850(strArr2);
        }
        c8953.f25177 = m14691();
        return c8953;
    }

    /* JADX INFO: renamed from: 飘花落叶言子苏楪兰世哲, reason: contains not printable characters */
    public final Method m14689() throws NoSuchMethodException {
        ArrayList arrayListM14692 = m14692();
        if (!arrayListM14692.isEmpty()) {
            return (Method) arrayListM14692.get(0);
        }
        throw new NoSuchMethodException("No method found :" + this);
    }

    /* JADX INFO: renamed from: 飘花落叶言子苏楪兰哲世, reason: contains not printable characters */
    public final Method m14690() {
        ArrayList arrayListM14692 = m14692();
        if (arrayListM14692.isEmpty()) {
            return null;
        }
        return (Method) arrayListM14692.get(0);
    }

    /* JADX INFO: renamed from: 飘花落叶言子苏楪哲世兰, reason: contains not printable characters */
    public final C5713 m14691() {
        C5714 c5714;
        C5713 c5713 = new C5713();
        Class cls = this.f25513;
        if (cls != null) {
            C5708 c5708 = new C5708();
            c5708.m11063(AbstractC5730.m11074(cls), StringMatchType.Equals, false);
            c5713.f15663 = c5708;
        }
        Class cls2 = this.f25511;
        if (cls2 != null) {
            C5708 c57082 = new C5708();
            c57082.m11063(AbstractC5730.m11074(cls2), StringMatchType.Equals, false);
            c5713.f15662 = c57082;
        }
        ArrayList arrayList = this.f25510;
        if (!arrayList.isEmpty()) {
            String[] strArr = (String[]) arrayList.toArray(new String[0]);
            strArr.getClass();
            ArrayList arrayList2 = new ArrayList(strArr.length);
            for (String str : strArr) {
                arrayList2.add(new C8942(str, StringMatchType.Contains, false));
            }
            c5713.f15660 = new ArrayList(arrayList2);
        }
        ArrayList<Class> arrayList3 = this.f25512;
        int i = 3;
        if (!arrayList3.isEmpty()) {
            for (Class cls3 : arrayList3) {
                C5716 c5716 = c5713.f15661;
                if (c5716 == null) {
                    c5716 = new C5716(i);
                }
                c5713.f15661 = c5716;
                if (cls3 != null) {
                    c5714 = new C5714();
                    C5708 c57083 = new C5708();
                    c57083.m11063(AbstractC5730.m11074(cls3), StringMatchType.Equals, false);
                    c5714.f15670 = c57083;
                } else {
                    c5714 = null;
                }
                List arrayList4 = c5716.f15678;
                if (arrayList4 == null) {
                    arrayList4 = new ArrayList();
                }
                c5716.f15678 = arrayList4;
                arrayList4.add(c5714);
            }
        }
        ArrayList arrayList5 = this.f25516;
        if (!arrayList5.isEmpty()) {
            Iterator it = arrayList5.iterator();
            while (it.hasNext()) {
                C5715 c5715M14693 = ((C9125) it.next()).m14693();
                UsingType usingType = UsingType.Any;
                usingType.getClass();
                List arrayList6 = c5713.f15667;
                if (arrayList6 == null) {
                    arrayList6 = new ArrayList();
                }
                c5713.f15667 = arrayList6;
                C5709 c5709 = new C5709();
                c5709.f15655 = c5715M14693;
                c5709.f15654 = usingType;
                arrayList6.add(c5709);
            }
        }
        ArrayList arrayList7 = this.f25518;
        if (!arrayList7.isEmpty()) {
            Iterator it2 = arrayList7.iterator();
            while (it2.hasNext()) {
                C5713 c5713M11064 = C5713.m11064((Method) it2.next());
                C5716 c57162 = c5713.f15668;
                if (c57162 == null) {
                    c57162 = new C5716();
                }
                c5713.f15668 = c57162;
                c57162.m11065(c5713M11064);
            }
        }
        ArrayList arrayList8 = this.f25517;
        if (!arrayList8.isEmpty()) {
            Iterator it3 = arrayList8.iterator();
            while (it3.hasNext()) {
                C5713 c5713M110642 = C5713.m11064((Method) it3.next());
                C5716 c57163 = c5713.f15669;
                if (c57163 == null) {
                    c57163 = new C5716();
                }
                c5713.f15669 = c57163;
                c57163.m11065(c5713M110642);
            }
        }
        ArrayList<Long> arrayList9 = this.f25521;
        if (!arrayList9.isEmpty()) {
            for (Long l : arrayList9) {
                l.getClass();
                List arrayList10 = c5713.f15666;
                if (arrayList10 == null) {
                    arrayList10 = new ArrayList();
                }
                c5713.f15666 = arrayList10;
                C8943 c8943 = new C8943();
                c8943.m14538(l);
                arrayList10.add(c8943);
            }
        }
        int i2 = this.f25522;
        if (i2 != -1) {
            if (c5713.f15661 == null) {
                c5713.f15661 = new C5716(i);
            }
            C5716 c57164 = c5713.f15661;
            c57164.getClass();
            C8944 c8944 = new C8944();
            c8944.f25153 = i2;
            c8944.f25152 = i2;
            c57164.f15677 = c8944;
        }
        int i3 = this.f25519;
        if (i3 != -1) {
            MatchType matchType = this.f25520;
            matchType.getClass();
            c5713.f15664 = new C8945(i3, matchType);
        }
        return c5713;
    }

    /* JADX INFO: renamed from: 飘花落叶言子苏楪哲兰世, reason: contains not printable characters */
    public final ArrayList m14692() {
        try {
            String strM11849 = AbstractC6321.m11849(toString());
            C6337 c6337 = new C6337(1);
            c6337.f17464 = new C9111("DexKitCache", 0);
            ArrayList arrayListM11897 = c6337.m11897(strM11849);
            if (arrayListM11897 != null) {
                return arrayListM11897;
            }
            ArrayList arrayList = new ArrayList();
            MethodDataList methodDataListM11037 = C9126.m14694().m11037(m14688());
            if (methodDataListM11037.isEmpty()) {
                AbstractC4921.m9874(toString(), arrayList);
                return arrayList;
            }
            for (C5727 c5727 : methodDataListM11037) {
                String str = c5727.m11069().f15721;
                if ((AbstractC4394.m8917(str, MethodDescription.TYPE_INITIALIZER_INTERNAL_NAME) || AbstractC4394.m8917(str, MethodDescription.CONSTRUCTOR_INTERNAL_NAME)) ? false : true) {
                    Method methodM11068 = c5727.m11068(AbstractC9118.f25492);
                    methodM11068.setAccessible(true);
                    arrayList.add(methodM11068);
                }
            }
            AbstractC4921.m9874(toString(), arrayList);
            return arrayList;
        } catch (NoSuchMethodException unused) {
            return new ArrayList();
        }
    }
}
