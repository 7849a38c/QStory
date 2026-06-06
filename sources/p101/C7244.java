package p101;

import java.io.IOException;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.AbstractC4343;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.AbstractC4394;
import p007.AbstractC6133;

/* JADX INFO: renamed from: 飘花落叶言世苏子楪哲兰.飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C7244 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public static final int f19313;

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public static final int f19314;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public static final int f19315;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public static final C7259 f19316 = new C7259();

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世苏哲, reason: contains not printable characters */
    public static final ArrayList f19317;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲世兰苏, reason: contains not printable characters */
    public static final C7244 f19318;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲世苏兰, reason: contains not printable characters */
    public static final C7244 f19319;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public static final C7244 f19320;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public static final ArrayList f19321;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏世兰, reason: contains not printable characters */
    public static final C7244 f19322;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public static final C7244 f19323;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
    public static final int f19324;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
    public static final int f19325;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰世哲, reason: contains not printable characters */
    public static final int f19326;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰哲世, reason: contains not printable characters */
    public static final int f19327;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲世兰, reason: contains not printable characters */
    public static final int f19328;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世, reason: contains not printable characters */
    public static final int f19329;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final int f19330;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final List f19331;

    static {
        C7245 c7245;
        int i = f19315;
        int i2 = i << 1;
        f19314 = i;
        int i3 = i << 2;
        f19313 = i2;
        int i4 = i << 3;
        f19325 = i3;
        int i5 = i << 4;
        f19324 = i4;
        int i6 = i << 5;
        f19328 = i5;
        f19329 = i6;
        f19315 = i << 7;
        int i7 = (i << 6) - 1;
        f19326 = i7;
        int i8 = i | i2 | i3;
        f19327 = i8;
        f19319 = new C7244(i7);
        f19318 = new C7244(i5 | i6);
        new C7244(i);
        new C7244(i2);
        new C7244(i3);
        f19322 = new C7244(i8);
        new C7244(i4);
        f19323 = new C7244(i5);
        f19320 = new C7244(i6);
        new C7244(i2 | i5 | i6);
        Field[] fields = C7244.class.getFields();
        fields.getClass();
        ArrayList arrayList = new ArrayList();
        for (Field field : fields) {
            if (Modifier.isStatic(field.getModifiers())) {
                arrayList.add(field);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (true) {
            C7245 c72452 = null;
            if (!it.hasNext()) {
                break;
            }
            Field field2 = (Field) it.next();
            Object obj = field2.get(null);
            C7244 c7244 = obj instanceof C7244 ? (C7244) obj : null;
            if (c7244 != null) {
                int i9 = c7244.f19330;
                String name = field2.getName();
                name.getClass();
                c72452 = new C7245(i9, name);
            }
            if (c72452 != null) {
                arrayList2.add(c72452);
            }
        }
        f19321 = arrayList2;
        Field[] fields2 = C7244.class.getFields();
        fields2.getClass();
        ArrayList arrayList3 = new ArrayList();
        for (Field field3 : fields2) {
            if (Modifier.isStatic(field3.getModifiers())) {
                arrayList3.add(field3);
            }
        }
        ArrayList<Field> arrayList4 = new ArrayList();
        for (Object obj2 : arrayList3) {
            if (AbstractC4394.m8917(((Field) obj2).getType(), Integer.TYPE)) {
                arrayList4.add(obj2);
            }
        }
        ArrayList arrayList5 = new ArrayList();
        for (Field field4 : arrayList4) {
            Object obj3 = field4.get(null);
            obj3.getClass();
            int iIntValue = ((Integer) obj3).intValue();
            if (iIntValue == ((-iIntValue) & iIntValue)) {
                String name2 = field4.getName();
                name2.getClass();
                c7245 = new C7245(iIntValue, name2);
            } else {
                c7245 = null;
            }
            if (c7245 != null) {
                arrayList5.add(c7245);
            }
        }
        f19317 = arrayList5;
    }

    public C7244(int i, List list) {
        list.getClass();
        this.f19331 = list;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            i &= ~((AbstractC7246) it.next()).mo12449();
        }
        this.f19330 = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!C7244.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        obj.getClass();
        C7244 c7244 = (C7244) obj;
        return AbstractC4394.m8917(this.f19331, c7244.f19331) && this.f19330 == c7244.f19330;
    }

    public final int hashCode() {
        return (this.f19331.hashCode() * 31) + this.f19330;
    }

    public final String toString() throws IOException {
        Object next;
        Iterator it = f19321.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((C7245) next).f19333 == this.f19330) {
                break;
            }
        }
        C7245 c7245 = (C7245) next;
        String strM8813 = c7245 != null ? c7245.f19332 : null;
        if (strM8813 == null) {
            ArrayList arrayList = new ArrayList();
            for (C7245 c72452 : f19317) {
                String str = m12448(c72452.f19333) ? c72452.f19332 : null;
                if (str != null) {
                    arrayList.add(str);
                }
            }
            strM8813 = AbstractC4343.m8813(arrayList, " | ", null, null, null, 62);
        }
        StringBuilder sbM11550 = AbstractC6133.m11550("DescriptorKindFilter(", strM8813, ", ");
        sbM11550.append(this.f19331);
        sbM11550.append(')');
        return sbM11550.toString();
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final boolean m12448(int i) {
        return (this.f19330 & i) != 0;
    }

    public C7244(int i) {
        this(i, EmptyList.INSTANCE);
    }
}
