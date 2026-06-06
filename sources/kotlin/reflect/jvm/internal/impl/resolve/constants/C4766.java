package kotlin.reflect.jvm.internal.impl.resolve.constants;

import androidx.compose.foundation.text.C1012;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.AbstractC4343;
import kotlin.collections.AbstractC4346;
import kotlin.collections.EmptyList;
import kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC4485;
import p079.C6984;
import p253.AbstractC8186;

/* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.resolve.constants.飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C4766 {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v18, types: [kotlin.collections.EmptyList] */
    /* JADX WARN: Type inference failed for: r0v19, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v20, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v21, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v23, types: [kotlin.collections.EmptyList] */
    /* JADX WARN: Type inference failed for: r0v24, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v26, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v27, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v29, types: [kotlin.collections.EmptyList] */
    /* JADX WARN: Type inference failed for: r0v30, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v31, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v32, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v34, types: [kotlin.collections.EmptyList] */
    /* JADX WARN: Type inference failed for: r0v35, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v36, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v37, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v39, types: [kotlin.collections.EmptyList] */
    /* JADX WARN: Type inference failed for: r0v40, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v42, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v43, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v46, types: [kotlin.collections.EmptyList] */
    /* JADX WARN: Type inference failed for: r0v47, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v48, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v49, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v51, types: [kotlin.collections.EmptyList] */
    /* JADX WARN: Type inference failed for: r0v52, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v53, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v54, types: [java.util.ArrayList] */
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public static AbstractC4767 m9505(Object obj, C6984 c6984) {
        ?? M13659;
        ?? M136592;
        ?? M136593;
        ?? M136594;
        ?? M136595;
        ?? M136596;
        ?? M136597;
        if (obj instanceof Byte) {
            return new C4750(((Number) obj).byteValue());
        }
        if (obj instanceof Short) {
            return new C4757(((Number) obj).shortValue());
        }
        if (obj instanceof Integer) {
            return new C4768(((Number) obj).intValue());
        }
        if (obj instanceof Long) {
            return new C4759(((Number) obj).longValue());
        }
        if (obj instanceof Character) {
            return new C4749((Character) obj);
        }
        if (obj instanceof Float) {
            return new C4751(((Number) obj).floatValue());
        }
        if (obj instanceof Double) {
            return new C4751(((Number) obj).doubleValue());
        }
        if (obj instanceof Boolean) {
            return new C4751((Boolean) obj);
        }
        if (obj instanceof String) {
            return new C4747((String) obj);
        }
        int i = 0;
        if (obj instanceof byte[]) {
            byte[] bArr = (byte[]) obj;
            int length = bArr.length;
            if (length == 0) {
                M136597 = EmptyList.INSTANCE;
            } else if (length != 1) {
                M136597 = new ArrayList(bArr.length);
                int length2 = bArr.length;
                while (i < length2) {
                    M136597.add(Byte.valueOf(bArr[i]));
                    i++;
                }
            } else {
                M136597 = AbstractC8186.m13659(Byte.valueOf(bArr[0]));
            }
            return m9506(M136597, c6984, PrimitiveType.BYTE);
        }
        if (obj instanceof short[]) {
            short[] sArr = (short[]) obj;
            int length3 = sArr.length;
            if (length3 == 0) {
                M136596 = EmptyList.INSTANCE;
            } else if (length3 != 1) {
                M136596 = new ArrayList(sArr.length);
                int length4 = sArr.length;
                while (i < length4) {
                    M136596.add(Short.valueOf(sArr[i]));
                    i++;
                }
            } else {
                M136596 = AbstractC8186.m13659(Short.valueOf(sArr[0]));
            }
            return m9506(M136596, c6984, PrimitiveType.SHORT);
        }
        if (obj instanceof int[]) {
            return m9506(AbstractC4346.m8851((int[]) obj), c6984, PrimitiveType.INT);
        }
        if (obj instanceof long[]) {
            long[] jArr = (long[]) obj;
            int length5 = jArr.length;
            if (length5 == 0) {
                M136595 = EmptyList.INSTANCE;
            } else if (length5 != 1) {
                M136595 = new ArrayList(jArr.length);
                int length6 = jArr.length;
                while (i < length6) {
                    M136595.add(Long.valueOf(jArr[i]));
                    i++;
                }
            } else {
                M136595 = AbstractC8186.m13659(Long.valueOf(jArr[0]));
            }
            return m9506(M136595, c6984, PrimitiveType.LONG);
        }
        if (obj instanceof char[]) {
            char[] cArr = (char[]) obj;
            int length7 = cArr.length;
            if (length7 == 0) {
                M136594 = EmptyList.INSTANCE;
            } else if (length7 != 1) {
                M136594 = new ArrayList(cArr.length);
                int length8 = cArr.length;
                while (i < length8) {
                    M136594.add(Character.valueOf(cArr[i]));
                    i++;
                }
            } else {
                M136594 = AbstractC8186.m13659(Character.valueOf(cArr[0]));
            }
            return m9506(M136594, c6984, PrimitiveType.CHAR);
        }
        if (obj instanceof float[]) {
            float[] fArr = (float[]) obj;
            int length9 = fArr.length;
            if (length9 == 0) {
                M136593 = EmptyList.INSTANCE;
            } else if (length9 != 1) {
                M136593 = new ArrayList(fArr.length);
                int length10 = fArr.length;
                while (i < length10) {
                    M136593.add(Float.valueOf(fArr[i]));
                    i++;
                }
            } else {
                M136593 = AbstractC8186.m13659(Float.valueOf(fArr[0]));
            }
            return m9506(M136593, c6984, PrimitiveType.FLOAT);
        }
        if (obj instanceof double[]) {
            double[] dArr = (double[]) obj;
            int length11 = dArr.length;
            if (length11 == 0) {
                M136592 = EmptyList.INSTANCE;
            } else if (length11 != 1) {
                M136592 = new ArrayList(dArr.length);
                int length12 = dArr.length;
                while (i < length12) {
                    M136592.add(Double.valueOf(dArr[i]));
                    i++;
                }
            } else {
                M136592 = AbstractC8186.m13659(Double.valueOf(dArr[0]));
            }
            return m9506(M136592, c6984, PrimitiveType.DOUBLE);
        }
        if (!(obj instanceof boolean[])) {
            if (obj == null) {
                return new C4756(null);
            }
            return null;
        }
        boolean[] zArr = (boolean[]) obj;
        int length13 = zArr.length;
        if (length13 == 0) {
            M13659 = EmptyList.INSTANCE;
        } else if (length13 != 1) {
            M13659 = new ArrayList(zArr.length);
            int length14 = zArr.length;
            while (i < length14) {
                M13659.add(Boolean.valueOf(zArr[i]));
                i++;
            }
        } else {
            M13659 = AbstractC8186.m13659(Boolean.valueOf(zArr[0]));
        }
        return m9506(M13659, c6984, PrimitiveType.BOOLEAN);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static C4752 m9506(List list, InterfaceC4485 interfaceC4485, PrimitiveType primitiveType) {
        List listM8804 = AbstractC4343.m8804(list);
        ArrayList arrayList = new ArrayList();
        Iterator it = listM8804.iterator();
        while (it.hasNext()) {
            AbstractC4767 abstractC4767M9505 = m9505(it.next(), null);
            if (abstractC4767M9505 != null) {
                arrayList.add(abstractC4767M9505);
            }
        }
        return interfaceC4485 != null ? new C4746(arrayList, interfaceC4485.mo9071().m11990(primitiveType)) : new C4752(arrayList, new C1012(primitiveType, 12));
    }
}
