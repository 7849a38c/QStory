package p124;

import androidx.compose.runtime.AbstractC1392;
import androidx.compose.runtime.snapshots.C1284;
import com.bumptech.glide.AbstractC3056;
import java.util.Arrays;
import java.util.ListIterator;
import kotlin.collections.AbstractC4346;
import p033.AbstractC6321;

/* JADX INFO: renamed from: 飘花落叶言子世苏哲兰楪.飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C7408 extends AbstractC7411 {

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世苏哲, reason: contains not printable characters */
    public final int f20098;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final Object[] f20099;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public final int f20100;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final Object[] f20101;

    public C7408(Object[] objArr, Object[] objArr2, int i, int i2) {
        this.f20101 = objArr;
        this.f20099 = objArr2;
        this.f20100 = i;
        this.f20098 = i2;
        if (!(size() > 32)) {
            AbstractC1392.m2528("Trie-based persistent vector should have at least 33 elements, got " + size());
        }
        size();
        size();
        int length = objArr2.length;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世哲苏, reason: contains not printable characters */
    public static Object[] m12601(int i, int i2, Object obj, Object[] objArr) {
        int iM6665 = AbstractC3056.m6665(i2, i);
        Object[] objArrCopyOf = Arrays.copyOf(objArr, 32);
        if (i == 0) {
            objArrCopyOf[iM6665] = obj;
            return objArrCopyOf;
        }
        Object obj2 = objArrCopyOf[iM6665];
        obj2.getClass();
        objArrCopyOf[iM6665] = m12601(i - 5, i2, obj, (Object[]) obj2);
        return objArrCopyOf;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪哲世兰苏, reason: contains not printable characters */
    public static Object[] m12602(Object[] objArr, int i, int i2, C7409 c7409) {
        Object[] objArrM12602;
        int iM6665 = AbstractC3056.m6665(i2, i);
        if (i == 5) {
            c7409.f20103 = objArr[iM6665];
            objArrM12602 = null;
        } else {
            Object obj = objArr[iM6665];
            obj.getClass();
            objArrM12602 = m12602((Object[]) obj, i - 5, i2, c7409);
        }
        if (objArrM12602 == null && iM6665 == 0) {
            return null;
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr, 32);
        objArrCopyOf[iM6665] = objArrM12602;
        return objArrCopyOf;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世, reason: contains not printable characters */
    public static Object[] m12603(Object[] objArr, int i, int i2, Object obj, C7409 c7409) {
        int iM6665 = AbstractC3056.m6665(i2, i);
        if (i == 0) {
            Object[] objArrCopyOf = iM6665 == 0 ? new Object[32] : Arrays.copyOf(objArr, 32);
            AbstractC4346.m8839(iM6665 + 1, iM6665, objArr, 31, objArrCopyOf);
            c7409.f20103 = objArr[31];
            objArrCopyOf[iM6665] = obj;
            return objArrCopyOf;
        }
        Object[] objArrCopyOf2 = Arrays.copyOf(objArr, 32);
        int i3 = i - 5;
        Object obj2 = objArr[iM6665];
        obj2.getClass();
        objArrCopyOf2[iM6665] = m12603((Object[]) obj2, i3, i2, obj, c7409);
        while (true) {
            iM6665++;
            if (iM6665 >= 32 || objArrCopyOf2[iM6665] == null) {
                break;
            }
            Object obj3 = objArr[iM6665];
            obj3.getClass();
            objArrCopyOf2[iM6665] = m12603((Object[]) obj3, i3, 0, c7409.f20103, c7409);
        }
        return objArrCopyOf2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        Object[] objArr;
        AbstractC6321.m11852(i, size());
        if (m12607() <= i) {
            objArr = this.f20099;
        } else {
            Object[] objArr2 = this.f20101;
            for (int i2 = this.f20098; i2 > 0; i2 -= 5) {
                Object[] objArr3 = objArr2[AbstractC3056.m6665(i, i2)];
                objArr3.getClass();
                objArr2 = objArr3;
            }
            objArr = objArr2;
        }
        return objArr[i & 31];
    }

    @Override // kotlin.collections.AbstractC4334
    public final int getSize() {
        return this.f20100;
    }

    @Override // kotlin.collections.AbstractC4329, java.util.List
    public final ListIterator listIterator(int i) {
        AbstractC6321.m11851(i, size());
        return new C7414(i, size(), this.f20101, (this.f20098 / 5) + 1, this.f20099);
    }

    @Override // p124.AbstractC7411
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public final C7407 mo12604() {
        return new C7407(this, this.f20101, this.f20099, this.f20098);
    }

    @Override // p124.AbstractC7411
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final AbstractC7411 mo12605(Object obj) {
        int size = size() - m12607();
        Object[] objArr = this.f20101;
        Object[] objArr2 = this.f20099;
        if (size < 32) {
            Object[] objArrCopyOf = Arrays.copyOf(objArr2, 32);
            objArrCopyOf[size] = obj;
            return new C7408(objArr, objArrCopyOf, size() + 1, this.f20098);
        }
        Object[] objArr3 = new Object[32];
        objArr3[0] = obj;
        return m12610(objArr, objArr2, objArr3);
    }

    @Override // p124.AbstractC7411
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final AbstractC7411 mo12606(int i, Object obj) {
        AbstractC6321.m11851(i, size());
        if (i == size()) {
            return mo12605(obj);
        }
        int iM12607 = m12607();
        Object[] objArr = this.f20101;
        if (i >= iM12607) {
            return m12614(obj, i - iM12607, objArr);
        }
        C7409 c7409 = new C7409(null);
        return m12614(c7409.f20103, 0, m12603(objArr, this.f20098, i, obj, c7409));
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世苏哲, reason: contains not printable characters */
    public final int m12607() {
        return (size() - 1) & (-32);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final Object[] m12608(Object[] objArr, int i, int i2, C7409 c7409) {
        int iM6665 = AbstractC3056.m6665(i2, i);
        if (i == 0) {
            Object[] objArrCopyOf = iM6665 == 0 ? new Object[32] : Arrays.copyOf(objArr, 32);
            AbstractC4346.m8839(iM6665, iM6665 + 1, objArr, 32, objArrCopyOf);
            objArrCopyOf[31] = c7409.f20103;
            c7409.f20103 = objArr[iM6665];
            return objArrCopyOf;
        }
        int iM66652 = objArr[31] == null ? AbstractC3056.m6665(m12607() - 1, i) : 31;
        Object[] objArrCopyOf2 = Arrays.copyOf(objArr, 32);
        int i3 = i - 5;
        int i4 = iM6665 + 1;
        if (i4 <= iM66652) {
            while (true) {
                Object obj = objArrCopyOf2[iM66652];
                obj.getClass();
                objArrCopyOf2[iM66652] = m12608((Object[]) obj, i3, 0, c7409);
                if (iM66652 == i4) {
                    break;
                }
                iM66652--;
            }
        }
        Object obj2 = objArrCopyOf2[iM6665];
        obj2.getClass();
        objArrCopyOf2[iM6665] = m12608((Object[]) obj2, i3, i2, c7409);
        return objArrCopyOf2;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public final AbstractC7411 m12609(Object[] objArr, int i, int i2, int i3) {
        int size = size() - i;
        if (size != 1) {
            Object[] objArr2 = this.f20099;
            Object[] objArrCopyOf = Arrays.copyOf(objArr2, 32);
            int i4 = size - 1;
            if (i3 < i4) {
                AbstractC4346.m8839(i3, i3 + 1, objArr2, size, objArrCopyOf);
            }
            objArrCopyOf[i4] = null;
            return new C7408(objArr, objArrCopyOf, (i + size) - 1, i2);
        }
        if (i2 == 0) {
            if (objArr.length == 33) {
                objArr = Arrays.copyOf(objArr, 32);
            }
            return new C7415(objArr);
        }
        C7409 c7409 = new C7409(null);
        Object[] objArrM12602 = m12602(objArr, i2, i - 1, c7409);
        objArrM12602.getClass();
        Object obj = c7409.f20103;
        obj.getClass();
        Object[] objArr3 = (Object[]) obj;
        if (objArrM12602[1] != null) {
            return new C7408(objArrM12602, objArr3, i, i2);
        }
        Object obj2 = objArrM12602[0];
        obj2.getClass();
        return new C7408((Object[]) obj2, objArr3, i, i2 - 5);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏世兰, reason: contains not printable characters */
    public final C7408 m12610(Object[] objArr, Object[] objArr2, Object[] objArr3) {
        int size = size() >> 5;
        int i = this.f20098;
        if (size <= (1 << i)) {
            return new C7408(m12611(i, objArr, objArr2), objArr3, size() + 1, i);
        }
        Object[] objArr4 = new Object[32];
        objArr4[0] = objArr;
        int i2 = i + 5;
        return new C7408(m12611(i2, objArr4, objArr2), objArr3, size() + 1, i2);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final Object[] m12611(int i, Object[] objArr, Object[] objArr2) {
        int iM6665 = AbstractC3056.m6665(size() - 1, i);
        Object[] objArrCopyOf = objArr != null ? Arrays.copyOf(objArr, 32) : new Object[32];
        if (i == 5) {
            objArrCopyOf[iM6665] = objArr2;
            return objArrCopyOf;
        }
        objArrCopyOf[iM6665] = m12611(i - 5, (Object[]) objArrCopyOf[iM6665], objArr2);
        return objArrCopyOf;
    }

    @Override // p124.AbstractC7411
    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
    public final AbstractC7411 mo12612(int i) {
        AbstractC6321.m11852(i, size());
        int iM12607 = m12607();
        int i2 = this.f20098;
        Object[] objArr = this.f20101;
        return i >= iM12607 ? m12609(objArr, iM12607, i2, i - iM12607) : m12609(m12608(objArr, i2, i, new C7409(this.f20099[0])), iM12607, i2, 0);
    }

    @Override // p124.AbstractC7411
    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
    public final AbstractC7411 mo12613(C1284 c1284) {
        C7407 c7407 = new C7407(this, this.f20101, this.f20099, this.f20098);
        c7407.m12575(c1284);
        return c7407.m12585();
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰世哲, reason: contains not printable characters */
    public final C7408 m12614(Object obj, int i, Object[] objArr) {
        int size = size() - m12607();
        Object[] objArr2 = this.f20099;
        Object[] objArrCopyOf = Arrays.copyOf(objArr2, 32);
        if (size < 32) {
            AbstractC4346.m8839(i + 1, i, objArr2, size, objArrCopyOf);
            objArrCopyOf[i] = obj;
            return new C7408(objArr, objArrCopyOf, size() + 1, this.f20098);
        }
        Object obj2 = objArr2[31];
        AbstractC4346.m8839(i + 1, i, objArr2, size - 1, objArrCopyOf);
        objArrCopyOf[i] = obj;
        Object[] objArr3 = new Object[32];
        objArr3[0] = obj2;
        return m12610(objArr, objArrCopyOf, objArr3);
    }

    @Override // p124.AbstractC7411
    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲世兰, reason: contains not printable characters */
    public final AbstractC7411 mo12615(int i, Object obj) {
        AbstractC6321.m11852(i, size());
        int iM12607 = m12607();
        Object[] objArr = this.f20101;
        Object[] objArr2 = this.f20099;
        int i2 = this.f20098;
        if (iM12607 > i) {
            return new C7408(m12601(i2, i, obj, objArr), objArr2, size(), i2);
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr2, 32);
        objArrCopyOf[i & 31] = obj;
        return new C7408(objArr, objArrCopyOf, size(), i2);
    }
}
