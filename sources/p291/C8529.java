package p291;

import com.alibaba.fastjson2.AbstractC2896;
import com.alibaba.fastjson2.C2894;
import com.alibaba.fastjson2.InterfaceC2911;
import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONWriter$Feature;
import com.alibaba.fastjson2.util.AbstractC2859;
import com.alibaba.fastjson2.util.AbstractC2866;
import java.io.Serializable;
import java.lang.reflect.Field;
import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;

/* JADX INFO: renamed from: 飘花落叶言楪子哲兰世苏.飘花落叶言子苏兰楪哲世, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public class C8529 implements InterfaceC8528 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public final String f23718;

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public final AbstractC8499[] f23719;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final List f23720;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final Class f23721;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public boolean f23722;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世苏哲, reason: contains not printable characters */
    public final boolean f23723;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲世兰苏, reason: contains not printable characters */
    public final long[] f23724;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲世苏兰, reason: contains not printable characters */
    public final long f23725;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final boolean f23726;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public final boolean f23727;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏世兰, reason: contains not printable characters */
    public final short[] f23728;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final boolean f23729;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
    public final String f23730;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
    public byte[] f23731;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰世哲, reason: contains not printable characters */
    public byte[] f23732;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰哲世, reason: contains not printable characters */
    public char[] f23733;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲世兰, reason: contains not printable characters */
    public final long f23734;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世, reason: contains not printable characters */
    public final byte[] f23735;

    public C8529(Class cls, String str, String str2, long j, List list) {
        if (str2 == null && cls != null) {
            str2 = (!Enum.class.isAssignableFrom(cls) || cls.isEnum()) ? AbstractC2866.m5898(cls) : cls.getSuperclass().getName();
        }
        this.f23721 = cls;
        this.f23718 = (str == null || str.isEmpty()) ? "@type" : str;
        this.f23730 = str2;
        this.f23734 = str2 != null ? AbstractC2859.m5729(str2) : 0L;
        this.f23735 = InterfaceC2911.m6297(str2);
        this.f23725 = j;
        this.f23720 = list;
        this.f23726 = cls == null || Serializable.class.isAssignableFrom(cls);
        this.f23723 = "com.google.common.collect.AbstractMapBasedMultimap$RandomAccessWrappedList".equals(str2) || "com.google.common.collect.AbstractMapBasedMultimap$WrappedSet".equals(str2);
        AbstractC8499[] abstractC8499Arr = new AbstractC8499[list.size()];
        this.f23719 = abstractC8499Arr;
        list.toArray(abstractC8499Arr);
        this.f23729 = abstractC8499Arr.length == 1 && (abstractC8499Arr[0].f23618 & 281474976710656L) != 0;
        int length = abstractC8499Arr.length;
        long[] jArr = new long[length];
        int i = 0;
        boolean z = false;
        while (true) {
            AbstractC8499[] abstractC8499Arr2 = this.f23719;
            if (i >= abstractC8499Arr2.length) {
                break;
            }
            AbstractC8499 abstractC8499 = abstractC8499Arr2[i];
            jArr[i] = AbstractC2859.m5729(abstractC8499.f23625);
            if (abstractC8499.f23610 != null && (abstractC8499.f23618 & 4503599627370496L) == 0) {
                z = true;
            }
            i++;
        }
        this.f23727 = z;
        long[] jArrCopyOf = Arrays.copyOf(jArr, length);
        this.f23724 = jArrCopyOf;
        Arrays.sort(jArrCopyOf);
        this.f23728 = new short[jArrCopyOf.length];
        for (int i2 = 0; i2 < length; i2++) {
            this.f23728[Arrays.binarySearch(this.f23724, jArr[i2])] = (short) i2;
        }
    }

    @Override // p291.InterfaceC8528
    public final long getFeatures() {
        return this.f23725;
    }

    public final String toString() {
        return this.f23721.getName();
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final void m14078(AbstractC2896 abstractC2896, Object obj, Object obj2, Type type, long j) {
        C2894 c2894 = abstractC2896.f9176;
        if (obj == null) {
            abstractC2896.mo5922();
            return;
        }
        if (!abstractC2896.m6043(obj, type, j)) {
            abstractC2896.mo5952();
        } else if (abstractC2896.f9169) {
            abstractC2896.mo5998(this.f23734, this.f23735);
            abstractC2896.mo5952();
        } else {
            abstractC2896.mo5952();
            m14079(abstractC2896);
        }
        long j2 = c2894.f9151 | j;
        long j3 = JSONWriter$Feature.ReferenceDetection.mask;
        int i = 0;
        boolean z = (j2 & JSONWriter$Feature.IgnoreNonFieldGetter.mask) != 0;
        while (true) {
            List list = this.f23720;
            if (i >= list.size()) {
                abstractC2896.mo5949();
                return;
            }
            AbstractC8499 abstractC8499 = (AbstractC8499) list.get(i);
            Field field = abstractC8499.f23620;
            if (!z || abstractC8499.f23610 == null || (abstractC8499.f23618 & 4503599627370496L) != 0) {
                abstractC8499.mo13978(abstractC2896, obj);
            }
            i++;
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final boolean m14079(AbstractC2896 abstractC2896) {
        boolean z = abstractC2896.f9174;
        String str = this.f23730;
        String str2 = this.f23718;
        if (z) {
            if (this.f23732 == null) {
                int length = str2.length();
                int length2 = str.length();
                int i = length + length2;
                byte[] bArr = new byte[i + 5];
                bArr[0] = 34;
                str2.getBytes(0, length, bArr, 1);
                bArr[length + 1] = 34;
                bArr[length + 2] = 58;
                bArr[length + 3] = 34;
                str.getBytes(0, length2, bArr, length + 4);
                bArr[i + 4] = 34;
                this.f23732 = bArr;
            }
            abstractC2896.mo5929(this.f23732);
            return true;
        }
        if (!abstractC2896.f9175) {
            if (!abstractC2896.f9169) {
                abstractC2896.mo5972(str2);
                abstractC2896.mo5934();
                abstractC2896.mo5972(str);
                return true;
            }
            if (this.f23731 == null) {
                this.f23731 = InterfaceC2911.m6297(str2);
            }
            abstractC2896.mo5963(this.f23731);
            abstractC2896.mo5963(this.f23735);
            return true;
        }
        if (this.f23733 == null) {
            int length3 = str2.length();
            int length4 = str.length();
            int i2 = length3 + length4;
            char[] cArr = new char[i2 + 5];
            cArr[0] = '\"';
            str2.getChars(0, length3, cArr, 1);
            cArr[length3 + 1] = '\"';
            cArr[length3 + 2] = ':';
            cArr[length3 + 3] = '\"';
            str.getChars(0, length4, cArr, length3 + 4);
            cArr[i2 + 4] = '\"';
            this.f23733 = cArr;
        }
        abstractC2896.mo5921(this.f23733);
        return true;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:251:0x057b  */
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.alibaba.fastjson2.JSONObject mo14071(java.lang.Object r57, long r58) {
        /*
            Method dump skipped, instruction units count: 1664
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p291.C8529.mo14071(java.lang.Object, long):com.alibaba.fastjson2.JSONObject");
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final void m14080() {
        throw new JSONException("not support none serializable class ".concat(this.f23721.getName()));
    }

    @Override // p291.InterfaceC8528
    /* JADX INFO: renamed from: 飘花落叶言子楪兰世哲苏 */
    public AbstractC8499 mo14070(long j) {
        int iBinarySearch = Arrays.binarySearch(this.f23724, j);
        if (iBinarySearch < 0) {
            return null;
        }
        return this.f23719[this.f23728[iBinarySearch]];
    }

    @Override // p291.InterfaceC8528
    /* JADX INFO: renamed from: 飘花落叶言子楪兰哲世苏 */
    public final boolean mo14076(AbstractC2896 abstractC2896) {
        return (this.f23727 && (abstractC2896.f9176.f9151 & JSONWriter$Feature.IgnoreNonFieldGetter.mask) != 0) | this.f23722;
    }

    @Override // p291.InterfaceC8528
    /* JADX INFO: renamed from: 飘花落叶言子楪兰苏世哲 */
    public void mo5633(AbstractC2896 abstractC2896, Object obj, Object obj2, Type type, long j) {
        long j2 = this.f23725 | j | abstractC2896.f9176.f9151;
        if (!this.f23726) {
            if ((JSONWriter$Feature.ErrorOnNoneSerializable.mask & j2) != 0) {
                m14080();
                throw null;
            }
            if ((JSONWriter$Feature.IgnoreNoneSerializable.mask & j2) != 0) {
                abstractC2896.mo5922();
                return;
            }
        }
        if ((j2 & JSONWriter$Feature.IgnoreNoneSerializable.mask) != 0) {
            m14078(abstractC2896, obj, obj2, type, j);
            return;
        }
        int length = this.f23719.length;
        if (abstractC2896.m6043(obj, type, j)) {
            abstractC2896.mo5998(this.f23734, this.f23735);
        }
        abstractC2896.mo5952();
        for (int i = 0; i < length; i++) {
            ((AbstractC8499) this.f23720.get(i)).mo13978(abstractC2896, obj);
        }
        abstractC2896.mo5949();
    }

    @Override // p291.InterfaceC8528
    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏 */
    public final void mo13997(AbstractC2896 abstractC2896, Object obj, Type type, long j) {
        if (abstractC2896.m6043(obj, type, j)) {
            abstractC2896.mo5998(this.f23734, this.f23735);
        }
        List list = this.f23720;
        int size = list.size();
        abstractC2896.mo5995(size);
        for (int i = 0; i < size; i++) {
            ((AbstractC8499) list.get(i)).mo13977(abstractC2896, obj);
        }
    }

    @Override // p291.InterfaceC8528
    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏世兰 */
    public void mo5634(AbstractC2896 abstractC2896, Object obj, Object obj2, Type type, long j) {
        if (this.f23729) {
            this.f23719[0].mo13977(abstractC2896, obj);
            return;
        }
        long j2 = j | this.f23725;
        long j3 = abstractC2896.f9176.f9151 | j2;
        boolean z = (JSONWriter$Feature.BeanToArray.mask & j3) != 0;
        if (abstractC2896.f9169) {
            if (z) {
                mo13997(abstractC2896, obj, type, j);
                return;
            } else {
                mo5633(abstractC2896, obj, obj2, type, j);
                return;
            }
        }
        if (this.f23723) {
            C8476.f23508.mo5634(abstractC2896, (Collection) obj, obj2, type, j);
            return;
        }
        if (z) {
            mo13998(abstractC2896, obj, obj2, type, j);
            return;
        }
        if (!this.f23726) {
            if ((JSONWriter$Feature.ErrorOnNoneSerializable.mask & j3) != 0) {
                m14080();
                throw null;
            }
            if ((j3 & JSONWriter$Feature.IgnoreNoneSerializable.mask) != 0) {
                abstractC2896.mo5922();
                return;
            }
        }
        if (mo14076(abstractC2896)) {
            m14078(abstractC2896, obj, obj2, type, j);
            return;
        }
        abstractC2896.mo5952();
        if ((j2 & JSONWriter$Feature.WriteClassName.mask) != 0 || abstractC2896.m6013(obj, j)) {
            m14079(abstractC2896);
        }
        List list = this.f23720;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            ((AbstractC8499) list.get(i)).mo13978(abstractC2896, obj);
        }
        abstractC2896.mo5949();
    }

    @Override // p291.InterfaceC8528
    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲世兰 */
    public final List mo14077() {
        return this.f23720;
    }
}
