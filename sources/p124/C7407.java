package p124;

import androidx.compose.runtime.AbstractC1392;
import androidx.compose.runtime.snapshots.C1284;
import androidx.core.view.C2268;
import com.bumptech.glide.AbstractC3056;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.ListIterator;
import kotlin.collections.AbstractC4346;
import kotlin.collections.AbstractC4347;
import p033.AbstractC6321;
import p052.InterfaceC6554;
import p054.InterfaceC6562;
import p115.C7332;
import top.suzhelan.qstory.hook.item.C5880;

/* JADX INFO: renamed from: 飘花落叶言子世苏哲兰楪.飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C7407 extends AbstractC4347 implements Collection, InterfaceC6562 {

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世哲苏, reason: contains not printable characters */
    public C7332 f20090 = new C7332();

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世苏哲, reason: contains not printable characters */
    public int f20091;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰哲世苏, reason: contains not printable characters */
    public int f20092;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰苏世哲, reason: contains not printable characters */
    public Object[] f20093;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰苏哲世, reason: contains not printable characters */
    public Object[] f20094;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public Object[] f20095;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public Object[] f20096;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public AbstractC7411 f20097;

    public C7407(AbstractC7411 abstractC7411, Object[] objArr, Object[] objArr2, int i) {
        this.f20097 = abstractC7411;
        this.f20095 = objArr;
        this.f20096 = objArr2;
        this.f20091 = i;
        this.f20093 = objArr;
        this.f20094 = objArr2;
        this.f20092 = abstractC7411.size();
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public static void m12572(Object[] objArr, int i, Iterator it) {
        while (i < 32 && it.hasNext()) {
            objArr[i] = it.next();
            i++;
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i, Object obj) {
        AbstractC6321.m11851(i, size());
        if (i == size()) {
            add(obj);
            return;
        }
        ((AbstractList) this).modCount++;
        int iM12582 = m12582();
        if (i >= iM12582) {
            m12596(obj, i - iM12582, this.f20093);
            return;
        }
        C7409 c7409 = new C7409(null);
        Object[] objArr = this.f20093;
        objArr.getClass();
        m12596(c7409.f20103, 0, m12597(objArr, this.f20091, i, obj, c7409));
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection collection) {
        Collection collection2;
        Object[] objArrM12594;
        AbstractC6321.m11851(i, size());
        if (i == size()) {
            return addAll(collection);
        }
        if (collection.isEmpty()) {
            return false;
        }
        ((AbstractList) this).modCount++;
        int i2 = (i >> 5) << 5;
        int size = ((collection.size() + (size() - i2)) - 1) / 32;
        if (size == 0) {
            m12582();
            int i3 = i & 31;
            int size2 = ((collection.size() + i) - 1) & 31;
            Object[] objArr = this.f20094;
            Object[] objArrM12598 = m12598(objArr);
            AbstractC4346.m8839(size2 + 1, i3, objArr, m12579(), objArrM12598);
            m12572(objArrM12598, i3, collection.iterator());
            this.f20094 = objArrM12598;
            this.f20092 = collection.size() + size();
            return true;
        }
        Object[][] objArr2 = new Object[size][];
        int iM12579 = m12579();
        int size3 = collection.size() + size();
        if (size3 > 32) {
            size3 -= (size3 - 1) & (-32);
        }
        if (i >= m12582()) {
            objArrM12594 = m12594();
            collection2 = collection;
            m12580(collection2, i, this.f20094, iM12579, objArr2, size, objArrM12594);
            objArr2 = objArr2;
        } else {
            collection2 = collection;
            Object[] objArr3 = this.f20094;
            if (size3 > iM12579) {
                int i4 = size3 - iM12579;
                Object[] objArrM12591 = m12591(i4, objArr3);
                m12583(collection2, i, i4, objArr2, size, objArrM12591);
                objArr2 = objArr2;
                objArrM12594 = objArrM12591;
            } else {
                objArrM12594 = m12594();
                int i5 = iM12579 - size3;
                AbstractC4346.m8839(0, i5, objArr3, iM12579, objArrM12594);
                int i6 = 32 - i5;
                Object[] objArrM125912 = m12591(i6, this.f20094);
                int i7 = size - 1;
                objArr2[i7] = objArrM125912;
                m12583(collection2, i, i6, objArr2, i7, objArrM125912);
                collection2 = collection2;
            }
        }
        this.f20093 = m12589(this.f20093, i2, objArr2);
        this.f20094 = objArrM12594;
        this.f20092 = collection2.size() + size();
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        Object[] objArr;
        AbstractC6321.m11852(i, size());
        if (m12582() <= i) {
            objArr = this.f20094;
        } else {
            Object[] objArr2 = this.f20093;
            objArr2.getClass();
            for (int i2 = this.f20091; i2 > 0; i2 -= 5) {
                Object[] objArr3 = objArr2[AbstractC3056.m6665(i, i2)];
                objArr3.getClass();
                objArr2 = objArr3;
            }
            objArr = objArr2;
        }
        return objArr[i & 31];
    }

    @Override // kotlin.collections.AbstractC4347
    /* JADX INFO: renamed from: getSize */
    public final int getLength() {
        return this.f20092;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return listIterator(0);
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i) {
        AbstractC6321.m11851(i, size());
        return new C7413(this, i);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection collection) {
        return m12575(new C1284(collection, 2));
    }

    @Override // kotlin.collections.AbstractC4347
    public final Object removeAt(int i) {
        AbstractC6321.m11852(i, size());
        ((AbstractList) this).modCount++;
        int iM12582 = m12582();
        if (i >= iM12582) {
            return m12573(this.f20093, iM12582, this.f20091, i - iM12582);
        }
        C7409 c7409 = new C7409(this.f20094[0]);
        Object[] objArr = this.f20093;
        objArr.getClass();
        m12573(m12574(objArr, this.f20091, i, c7409), iM12582, this.f20091, 0);
        return c7409.f20103;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        AbstractC6321.m11852(i, size());
        if (m12582() > i) {
            C7409 c7409 = new C7409(null);
            Object[] objArr = this.f20093;
            objArr.getClass();
            this.f20093 = m12581(objArr, this.f20091, i, obj, c7409);
            return c7409.f20103;
        }
        Object[] objArrM12598 = m12598(this.f20094);
        if (objArrM12598 != this.f20094) {
            ((AbstractList) this).modCount++;
        }
        int i2 = i & 31;
        Object obj2 = objArrM12598[i2];
        objArrM12598[i2] = obj;
        this.f20094 = objArrM12598;
        return obj2;
    }

    /* JADX INFO: renamed from: 飘花落叶言子世楪兰哲苏, reason: contains not printable characters */
    public final Object m12573(Object[] objArr, int i, int i2, int i3) {
        int size = size() - i;
        Object[] objArr2 = this.f20094;
        if (size == 1) {
            Object obj = objArr2[0];
            m12587(objArr, i, i2);
            return obj;
        }
        Object obj2 = objArr2[i3];
        Object[] objArrM12598 = m12598(objArr2);
        AbstractC4346.m8839(i3, i3 + 1, objArr2, size, objArrM12598);
        objArrM12598[size - 1] = null;
        this.f20093 = objArr;
        this.f20094 = objArrM12598;
        this.f20092 = (i + size) - 1;
        this.f20091 = i2;
        return obj2;
    }

    /* JADX INFO: renamed from: 飘花落叶言子世楪兰苏哲, reason: contains not printable characters */
    public final Object[] m12574(Object[] objArr, int i, int i2, C7409 c7409) {
        int iM6665 = AbstractC3056.m6665(i2, i);
        if (i == 0) {
            Object obj = objArr[iM6665];
            Object[] objArrM12598 = m12598(objArr);
            AbstractC4346.m8839(iM6665, iM6665 + 1, objArr, 32, objArrM12598);
            objArrM12598[31] = c7409.f20103;
            c7409.f20103 = obj;
            return objArrM12598;
        }
        int iM66652 = objArr[31] == null ? AbstractC3056.m6665(m12582() - 1, i) : 31;
        Object[] objArrM125982 = m12598(objArr);
        int i3 = i - 5;
        int i4 = iM6665 + 1;
        if (i4 <= iM66652) {
            while (true) {
                Object obj2 = objArrM125982[iM66652];
                obj2.getClass();
                objArrM125982[iM66652] = m12574((Object[]) obj2, i3, 0, c7409);
                if (iM66652 == i4) {
                    break;
                }
                iM66652--;
            }
        }
        Object obj3 = objArrM125982[iM6665];
        obj3.getClass();
        objArrM125982[iM6665] = m12574((Object[]) obj3, i3, i2, c7409);
        return objArrM125982;
    }

    /* JADX INFO: renamed from: 飘花落叶言子世楪哲兰苏, reason: contains not printable characters */
    public final boolean m12575(InterfaceC6554 interfaceC6554) {
        int i;
        InterfaceC6554 interfaceC65542 = interfaceC6554;
        int iM12579 = m12579();
        Object[] objArrM12592 = null;
        C7409 c7409 = new C7409(null);
        boolean z = false;
        if (this.f20093 != null) {
            AbstractC7412 abstractC7412M12600 = m12600(0);
            int iM12577 = 32;
            while (iM12577 == 32 && abstractC7412M12600.hasNext()) {
                iM12577 = m12577(interfaceC65542, (Object[]) abstractC7412M12600.next(), 32, c7409);
            }
            if (iM12577 == 32) {
                int iM12576 = m12576(interfaceC65542, iM12579, c7409);
                if (iM12576 == 0) {
                    m12587(this.f20093, size(), this.f20091);
                }
                if (iM12576 != iM12579) {
                }
            } else {
                int i2 = (abstractC7412M12600.f20107 - 1) << 5;
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                int iM12578 = iM12577;
                while (abstractC7412M12600.hasNext()) {
                    iM12578 = m12578(interfaceC65542, (Object[]) abstractC7412M12600.next(), 32, iM12578, c7409, arrayList2, arrayList);
                    interfaceC65542 = interfaceC6554;
                }
                int iM125782 = m12578(interfaceC6554, this.f20094, iM12579, iM12578, c7409, arrayList2, arrayList);
                Object obj = c7409.f20103;
                obj.getClass();
                Object[] objArr = (Object[]) obj;
                Arrays.fill(objArr, iM125782, 32, (Object) null);
                boolean zIsEmpty = arrayList.isEmpty();
                Object[] objArrM12586 = this.f20093;
                if (zIsEmpty) {
                    objArrM12586.getClass();
                } else {
                    objArrM12586 = m12586(objArrM12586, i2, this.f20091, arrayList.iterator());
                }
                int size = i2 + (arrayList.size() << 5);
                if ((size & 31) != 0) {
                    AbstractC1392.m2528("invalid size");
                }
                if (size == 0) {
                    this.f20091 = 0;
                } else {
                    int i3 = size - 1;
                    while (true) {
                        i = this.f20091;
                        if ((i3 >> i) != 0) {
                            break;
                        }
                        this.f20091 = i - 5;
                        Object[] objArr2 = objArrM12586[0];
                        objArr2.getClass();
                        objArrM12586 = objArr2;
                    }
                    objArrM12592 = m12592(objArrM12586, i3, i);
                }
                this.f20093 = objArrM12592;
                this.f20094 = objArr;
                this.f20092 = size + iM125782;
            }
            z = true;
        } else if (m12576(interfaceC65542, iM12579, c7409) != iM12579) {
            z = true;
        }
        if (z) {
            ((AbstractList) this).modCount++;
        }
        return z;
    }

    /* JADX INFO: renamed from: 飘花落叶言子世楪哲苏兰, reason: contains not printable characters */
    public final int m12576(InterfaceC6554 interfaceC6554, int i, C7409 c7409) {
        int iM12577 = m12577(interfaceC6554, this.f20094, i, c7409);
        Object obj = c7409.f20103;
        if (iM12577 == i) {
            return i;
        }
        obj.getClass();
        Object[] objArr = (Object[]) obj;
        Arrays.fill(objArr, iM12577, i, (Object) null);
        this.f20094 = objArr;
        this.f20092 = size() - (i - iM12577);
        return iM12577;
    }

    /* JADX INFO: renamed from: 飘花落叶言子世楪苏兰哲, reason: contains not printable characters */
    public final int m12577(InterfaceC6554 interfaceC6554, Object[] objArr, int i, C7409 c7409) {
        Object[] objArrM12598 = objArr;
        int i2 = i;
        boolean z = false;
        for (int i3 = 0; i3 < i; i3++) {
            Object obj = objArr[i3];
            if (((Boolean) interfaceC6554.invoke(obj)).booleanValue()) {
                if (!z) {
                    objArrM12598 = m12598(objArr);
                    z = true;
                    i2 = i3;
                }
            } else if (z) {
                objArrM12598[i2] = obj;
                i2++;
            }
        }
        c7409.f20103 = objArrM12598;
        return i2;
    }

    /* JADX INFO: renamed from: 飘花落叶言子世楪苏哲兰, reason: contains not printable characters */
    public final int m12578(InterfaceC6554 interfaceC6554, Object[] objArr, int i, int i2, C7409 c7409, ArrayList arrayList, ArrayList arrayList2) {
        if (m12599(objArr)) {
            arrayList.add(objArr);
        }
        Object obj = c7409.f20103;
        obj.getClass();
        Object[] objArr2 = (Object[]) obj;
        Object[] objArrM12594 = objArr2;
        for (int i3 = 0; i3 < i; i3++) {
            Object obj2 = objArr[i3];
            if (!((Boolean) interfaceC6554.invoke(obj2)).booleanValue()) {
                if (i2 == 32) {
                    objArrM12594 = !arrayList.isEmpty() ? (Object[]) arrayList.remove(arrayList.size() - 1) : m12594();
                    i2 = 0;
                }
                objArrM12594[i2] = obj2;
                i2++;
            }
        }
        c7409.f20103 = objArrM12594;
        if (objArr2 != objArrM12594) {
            arrayList2.add(objArr2);
        }
        return i2;
    }

    /* JADX INFO: renamed from: 飘花落叶言子世苏兰哲楪, reason: contains not printable characters */
    public final int m12579() {
        int size = size();
        return size <= 32 ? size : size - ((size - 1) & (-32));
    }

    /* JADX INFO: renamed from: 飘花落叶言子世苏哲兰楪, reason: contains not printable characters */
    public final void m12580(Collection collection, int i, Object[] objArr, int i2, Object[][] objArr2, int i3, Object[] objArr3) {
        Object[] objArrM12594;
        if (i3 < 1) {
            AbstractC1392.m2528("requires at least one nullBuffer");
        }
        Object[] objArrM12598 = m12598(objArr);
        objArr2[0] = objArrM12598;
        int i4 = i & 31;
        int size = ((collection.size() + i) - 1) & 31;
        int i5 = (i2 - i4) + size;
        if (i5 < 32) {
            AbstractC4346.m8839(size + 1, i4, objArrM12598, i2, objArr3);
        } else {
            int i6 = i5 - 31;
            if (i3 == 1) {
                objArrM12594 = objArrM12598;
            } else {
                objArrM12594 = m12594();
                i3--;
                objArr2[i3] = objArrM12594;
            }
            int i7 = i2 - i6;
            AbstractC4346.m8839(0, i7, objArrM12598, i2, objArr3);
            AbstractC4346.m8839(size + 1, i4, objArrM12598, i7, objArrM12594);
            objArr3 = objArrM12594;
        }
        Iterator it = collection.iterator();
        m12572(objArrM12598, i4, it);
        for (int i8 = 1; i8 < i3; i8++) {
            Object[] objArrM125942 = m12594();
            m12572(objArrM125942, 0, it);
            objArr2[i8] = objArrM125942;
        }
        m12572(objArr3, 0, it);
    }

    /* JADX INFO: renamed from: 飘花落叶言子世苏楪兰哲, reason: contains not printable characters */
    public final Object[] m12581(Object[] objArr, int i, int i2, Object obj, C7409 c7409) {
        int iM6665 = AbstractC3056.m6665(i2, i);
        Object[] objArrM12598 = m12598(objArr);
        if (i != 0) {
            Object obj2 = objArrM12598[iM6665];
            obj2.getClass();
            objArrM12598[iM6665] = m12581((Object[]) obj2, i - 5, i2, obj, c7409);
            return objArrM12598;
        }
        if (objArrM12598 != objArr) {
            ((AbstractList) this).modCount++;
        }
        c7409.f20103 = objArrM12598[iM6665];
        objArrM12598[iM6665] = obj;
        return objArrM12598;
    }

    /* JADX INFO: renamed from: 飘花落叶言子世苏楪哲兰, reason: contains not printable characters */
    public final int m12582() {
        if (size() <= 32) {
            return 0;
        }
        return (size() - 1) & (-32);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public final void m12583(Collection collection, int i, int i2, Object[][] objArr, int i3, Object[] objArr2) {
        if (this.f20093 == null) {
            C5880.m11233("root is null");
            return;
        }
        int i4 = i >> 5;
        AbstractC7412 abstractC7412M12600 = m12600(m12582() >> 5);
        int i5 = i3;
        Object[] objArrM12591 = objArr2;
        while (abstractC7412M12600.f20107 - 1 != i4) {
            Object[] objArr3 = (Object[]) abstractC7412M12600.previous();
            AbstractC4346.m8839(0, 32 - i2, objArr3, 32, objArrM12591);
            objArrM12591 = m12591(i2, objArr3);
            i5--;
            objArr[i5] = objArrM12591;
        }
        Object[] objArr4 = (Object[]) abstractC7412M12600.previous();
        int iM12582 = i3 - (((m12582() >> 5) - 1) - i4);
        if (iM12582 < i3) {
            objArr2 = objArr[iM12582];
            objArr2.getClass();
        }
        m12580(collection, i, objArr4, 32, objArr, iM12582, objArr2);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final int m12584() {
        return ((AbstractList) this).modCount;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final AbstractC7411 m12585() {
        AbstractC7411 c7415;
        Object[] objArr = this.f20093;
        if (objArr == this.f20095 && this.f20094 == this.f20096) {
            c7415 = this.f20097;
        } else {
            this.f20090 = new C7332();
            this.f20095 = objArr;
            Object[] objArr2 = this.f20094;
            this.f20096 = objArr2;
            c7415 = objArr == null ? objArr2.length == 0 ? C7415.f20114 : new C7415(Arrays.copyOf(objArr2, size())) : new C7408(objArr, objArr2, size(), this.f20091);
        }
        this.f20097 = c7415;
        return c7415;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世哲苏, reason: contains not printable characters */
    public final Object[] m12586(Object[] objArr, int i, int i2, Iterator it) {
        if (!it.hasNext()) {
            AbstractC1392.m2528("invalid buffersIterator");
        }
        if (!(i2 >= 0)) {
            AbstractC1392.m2528("negative shift");
        }
        if (i2 == 0) {
            return (Object[]) it.next();
        }
        Object[] objArrM12598 = m12598(objArr);
        int iM6665 = AbstractC3056.m6665(i, i2);
        int i3 = i2 - 5;
        objArrM12598[iM6665] = m12586((Object[]) objArrM12598[iM6665], i, i3, it);
        while (true) {
            iM6665++;
            if (iM6665 >= 32 || !it.hasNext()) {
                break;
            }
            objArrM12598[iM6665] = m12586((Object[]) objArrM12598[iM6665], 0, i3, it);
        }
        return objArrM12598;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世苏哲, reason: contains not printable characters */
    public final void m12587(Object[] objArr, int i, int i2) {
        if (i2 == 0) {
            this.f20093 = null;
            if (objArr == null) {
                objArr = new Object[0];
            }
            this.f20094 = objArr;
            this.f20092 = i;
            this.f20091 = i2;
            return;
        }
        C7409 c7409 = new C7409(null);
        objArr.getClass();
        Object[] objArrM12593 = m12593(objArr, i2, i, c7409);
        objArrM12593.getClass();
        Object obj = c7409.f20103;
        obj.getClass();
        this.f20094 = (Object[]) obj;
        this.f20092 = i;
        if (objArrM12593[1] == null) {
            this.f20093 = (Object[]) objArrM12593[0];
            this.f20091 = i2 - 5;
        } else {
            this.f20093 = objArrM12593;
            this.f20091 = i2;
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪兰哲苏世, reason: contains not printable characters */
    public final Object[] m12588(int i, Object[] objArr, Object[] objArr2) {
        int iM6665 = AbstractC3056.m6665(size() - 1, i);
        Object[] objArrM12598 = m12598(objArr);
        if (i == 5) {
            objArrM12598[iM6665] = objArr2;
            return objArrM12598;
        }
        objArrM12598[iM6665] = m12588(i - 5, (Object[]) objArrM12598[iM6665], objArr2);
        return objArrM12598;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪兰苏世哲, reason: contains not printable characters */
    public final Object[] m12589(Object[] objArr, int i, Object[][] objArr2) {
        C2268 c2268 = new C2268(objArr2);
        int i2 = i >> 5;
        int i3 = this.f20091;
        Object[] objArrM12586 = i2 < (1 << i3) ? m12586(objArr, i, i3, c2268) : m12598(objArr);
        while (c2268.hasNext()) {
            this.f20091 += 5;
            objArrM12586 = m12595(objArrM12586);
            int i4 = this.f20091;
            m12586(objArrM12586, 1 << i4, i4, c2268);
        }
        return objArrM12586;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪兰苏哲世, reason: contains not printable characters */
    public final void m12590(Object[] objArr, Object[] objArr2, Object[] objArr3) {
        int size = size() >> 5;
        int i = this.f20091;
        if (size > (1 << i)) {
            this.f20093 = m12588(this.f20091 + 5, m12595(objArr), objArr2);
            this.f20094 = objArr3;
            this.f20091 += 5;
            this.f20092 = size() + 1;
            return;
        }
        if (objArr == null) {
            this.f20093 = objArr2;
            this.f20094 = objArr3;
            this.f20092 = size() + 1;
        } else {
            this.f20093 = m12588(i, objArr, objArr2);
            this.f20094 = objArr3;
            this.f20092 = size() + 1;
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪哲世兰苏, reason: contains not printable characters */
    public final Object[] m12591(int i, Object[] objArr) {
        if (m12599(objArr)) {
            AbstractC4346.m8839(i, 0, objArr, 32 - i, objArr);
            return objArr;
        }
        Object[] objArrM12594 = m12594();
        AbstractC4346.m8839(i, 0, objArr, 32 - i, objArrM12594);
        return objArrM12594;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final Object[] m12592(Object[] objArr, int i, int i2) {
        if (i2 < 0) {
            AbstractC1392.m2528("shift should be positive");
        }
        if (i2 == 0) {
            return objArr;
        }
        int iM6665 = AbstractC3056.m6665(i, i2);
        Object obj = objArr[iM6665];
        obj.getClass();
        Object objM12592 = m12592((Object[]) obj, i, i2 - 5);
        if (iM6665 < 31) {
            int i3 = iM6665 + 1;
            if (objArr[i3] != null) {
                if (m12599(objArr)) {
                    Arrays.fill(objArr, i3, 32, (Object) null);
                }
                Object[] objArrM12594 = m12594();
                AbstractC4346.m8839(0, 0, objArr, i3, objArrM12594);
                objArr = objArrM12594;
            }
        }
        if (objM12592 == objArr[iM6665]) {
            return objArr;
        }
        Object[] objArrM12598 = m12598(objArr);
        objArrM12598[iM6665] = objM12592;
        return objArrM12598;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public final Object[] m12593(Object[] objArr, int i, int i2, C7409 c7409) {
        Object[] objArrM12593;
        int iM6665 = AbstractC3056.m6665(i2 - 1, i);
        if (i == 5) {
            c7409.f20103 = objArr[iM6665];
            objArrM12593 = null;
        } else {
            Object obj = objArr[iM6665];
            obj.getClass();
            objArrM12593 = m12593((Object[]) obj, i - 5, i2, c7409);
        }
        if (objArrM12593 == null && iM6665 == 0) {
            return null;
        }
        Object[] objArrM12598 = m12598(objArr);
        objArrM12598[iM6665] = objArrM12593;
        return objArrM12598;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏世兰, reason: contains not printable characters */
    public final Object[] m12594() {
        Object[] objArr = new Object[33];
        objArr[32] = this.f20090;
        return objArr;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final Object[] m12595(Object obj) {
        Object[] objArr = new Object[33];
        objArr[0] = obj;
        objArr[32] = this.f20090;
        return objArr;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
    public final void m12596(Object obj, int i, Object[] objArr) {
        int iM12579 = m12579();
        Object[] objArrM12598 = m12598(this.f20094);
        Object[] objArr2 = this.f20094;
        if (iM12579 >= 32) {
            Object obj2 = objArr2[31];
            AbstractC4346.m8839(i + 1, i, objArr2, 31, objArrM12598);
            objArrM12598[i] = obj;
            m12590(objArr, objArrM12598, m12595(obj2));
            return;
        }
        AbstractC4346.m8839(i + 1, i, objArr2, iM12579, objArrM12598);
        objArrM12598[i] = obj;
        this.f20093 = objArr;
        this.f20094 = objArrM12598;
        this.f20092 = size() + 1;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
    public final Object[] m12597(Object[] objArr, int i, int i2, Object obj, C7409 c7409) {
        Object obj2;
        int iM6665 = AbstractC3056.m6665(i2, i);
        if (i == 0) {
            c7409.f20103 = objArr[31];
            Object[] objArrM12598 = m12598(objArr);
            AbstractC4346.m8839(iM6665 + 1, iM6665, objArr, 31, objArrM12598);
            objArrM12598[iM6665] = obj;
            return objArrM12598;
        }
        Object[] objArrM125982 = m12598(objArr);
        int i3 = i - 5;
        Object obj3 = objArrM125982[iM6665];
        obj3.getClass();
        objArrM125982[iM6665] = m12597((Object[]) obj3, i3, i2, obj, c7409);
        while (true) {
            iM6665++;
            if (iM6665 >= 32 || (obj2 = objArrM125982[iM6665]) == null) {
                break;
            }
            objArrM125982[iM6665] = m12597((Object[]) obj2, i3, 0, c7409.f20103, c7409);
        }
        return objArrM125982;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰世哲, reason: contains not printable characters */
    public final Object[] m12598(Object[] objArr) {
        if (objArr == null) {
            return m12594();
        }
        if (m12599(objArr)) {
            return objArr;
        }
        Object[] objArrM12594 = m12594();
        int length = objArr.length;
        if (length > 32) {
            length = 32;
        }
        AbstractC4346.m8837(0, length, objArr, 6, objArrM12594);
        return objArrM12594;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲世兰, reason: contains not printable characters */
    public final boolean m12599(Object[] objArr) {
        return objArr.length == 33 && objArr[32] == this.f20090;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世, reason: contains not printable characters */
    public final AbstractC7412 m12600(int i) {
        Object[] objArr = this.f20093;
        if (objArr == null) {
            C5880.m11233("Invalid root");
            return null;
        }
        int iM12582 = m12582() >> 5;
        AbstractC6321.m11851(i, iM12582);
        int i2 = this.f20091;
        return i2 == 0 ? new C7410(objArr, i) : new C7416(objArr, i, iM12582, i2 / 5);
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        ((AbstractList) this).modCount++;
        int iM12579 = m12579();
        if (iM12579 < 32) {
            Object[] objArrM12598 = m12598(this.f20094);
            objArrM12598[iM12579] = obj;
            this.f20094 = objArrM12598;
            this.f20092 = size() + 1;
        } else {
            m12590(this.f20093, this.f20094, m12595(obj));
        }
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        ((AbstractList) this).modCount++;
        int iM12579 = m12579();
        Iterator it = collection.iterator();
        if (32 - iM12579 >= collection.size()) {
            Object[] objArrM12598 = m12598(this.f20094);
            m12572(objArrM12598, iM12579, it);
            this.f20094 = objArrM12598;
            this.f20092 = collection.size() + size();
            return true;
        }
        int size = ((collection.size() + iM12579) - 1) / 32;
        Object[][] objArr = new Object[size][];
        Object[] objArrM125982 = m12598(this.f20094);
        m12572(objArrM125982, iM12579, it);
        objArr[0] = objArrM125982;
        for (int i = 1; i < size; i++) {
            Object[] objArrM12594 = m12594();
            m12572(objArrM12594, 0, it);
            objArr[i] = objArrM12594;
        }
        this.f20093 = m12589(this.f20093, m12582(), objArr);
        Object[] objArrM125942 = m12594();
        m12572(objArrM125942, 0, it);
        this.f20094 = objArrM125942;
        this.f20092 = collection.size() + size();
        return true;
    }
}
