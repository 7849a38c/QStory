package p158;

import androidx.activity.AbstractC0053;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: renamed from: 飘花落叶言子哲兰楪世苏.飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C7623 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final byte[] f20670;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final long f20671;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final int f20672;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final int f20673;

    public C7623(long j, byte[] bArr, int i, int i2) {
        this.f20673 = i;
        this.f20672 = i2;
        this.f20671 = j;
        this.f20670 = bArr;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public static C7623 m12817(int i, ByteOrder byteOrder) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[C7627.f20699[3]]);
        byteBufferWrap.order(byteOrder);
        byteBufferWrap.putShort((short) new int[]{i}[0]);
        return new C7623(3, byteBufferWrap.array(), 1);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public static C7623 m12818(C7621 c7621, ByteOrder byteOrder) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[C7627.f20699[5]]);
        byteBufferWrap.order(byteOrder);
        C7621 c76212 = new C7621[]{c7621}[0];
        byteBufferWrap.putInt((int) c76212.f20665);
        byteBufferWrap.putInt((int) c76212.f20664);
        return new C7623(5, byteBufferWrap.array(), 1);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static C7623 m12819(long j, ByteOrder byteOrder) {
        long[] jArr = {j};
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[C7627.f20699[4]]);
        byteBufferWrap.order(byteOrder);
        byteBufferWrap.putInt((int) jArr[0]);
        return new C7623(4, byteBufferWrap.array(), 1);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("(");
        sb.append(C7627.f20700[this.f20673]);
        sb.append(", data length:");
        return AbstractC0053.m147(sb, ")", this.f20670.length);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public final String m12820(ByteOrder byteOrder) throws Throwable {
        Object objM12823 = m12823(byteOrder);
        if (objM12823 == null) {
            return null;
        }
        if (objM12823 instanceof String) {
            return (String) objM12823;
        }
        StringBuilder sb = new StringBuilder();
        int i = 0;
        if (objM12823 instanceof long[]) {
            long[] jArr = (long[]) objM12823;
            while (i < jArr.length) {
                sb.append(jArr[i]);
                i++;
                if (i != jArr.length) {
                    sb.append(",");
                }
            }
            return sb.toString();
        }
        if (objM12823 instanceof int[]) {
            int[] iArr = (int[]) objM12823;
            while (i < iArr.length) {
                sb.append(iArr[i]);
                i++;
                if (i != iArr.length) {
                    sb.append(",");
                }
            }
            return sb.toString();
        }
        if (objM12823 instanceof double[]) {
            double[] dArr = (double[]) objM12823;
            while (i < dArr.length) {
                sb.append(dArr[i]);
                i++;
                if (i != dArr.length) {
                    sb.append(",");
                }
            }
            return sb.toString();
        }
        if (!(objM12823 instanceof C7621[])) {
            return null;
        }
        C7621[] c7621Arr = (C7621[]) objM12823;
        while (i < c7621Arr.length) {
            sb.append(c7621Arr[i].f20665);
            sb.append('/');
            sb.append(c7621Arr[i].f20664);
            i++;
            if (i != c7621Arr.length) {
                sb.append(",");
            }
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public final int m12821(ByteOrder byteOrder) throws Throwable {
        Object objM12823 = m12823(byteOrder);
        if (objM12823 == null) {
            throw new NumberFormatException("NULL can't be converted to a integer value");
        }
        if (objM12823 instanceof String) {
            return Integer.parseInt((String) objM12823);
        }
        if (objM12823 instanceof long[]) {
            long[] jArr = (long[]) objM12823;
            if (jArr.length == 1) {
                return (int) jArr[0];
            }
            throw new NumberFormatException("There are more than one component");
        }
        if (!(objM12823 instanceof int[])) {
            throw new NumberFormatException("Couldn't find a integer value");
        }
        int[] iArr = (int[]) objM12823;
        if (iArr.length == 1) {
            return iArr[0];
        }
        throw new NumberFormatException("There are more than one component");
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final double m12822(ByteOrder byteOrder) throws Throwable {
        Object objM12823 = m12823(byteOrder);
        if (objM12823 == null) {
            throw new NumberFormatException("NULL can't be converted to a double value");
        }
        if (objM12823 instanceof String) {
            return Double.parseDouble((String) objM12823);
        }
        if (objM12823 instanceof long[]) {
            if (((long[]) objM12823).length == 1) {
                return r3[0];
            }
            throw new NumberFormatException("There are more than one component");
        }
        if (objM12823 instanceof int[]) {
            if (((int[]) objM12823).length == 1) {
                return r3[0];
            }
            throw new NumberFormatException("There are more than one component");
        }
        if (objM12823 instanceof double[]) {
            double[] dArr = (double[]) objM12823;
            if (dArr.length == 1) {
                return dArr[0];
            }
            throw new NumberFormatException("There are more than one component");
        }
        if (!(objM12823 instanceof C7621[])) {
            throw new NumberFormatException("Couldn't find a double value");
        }
        C7621[] c7621Arr = (C7621[]) objM12823;
        if (c7621Arr.length != 1) {
            throw new NumberFormatException("There are more than one component");
        }
        C7621 c7621 = c7621Arr[0];
        return c7621.f20665 / c7621.f20664;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 4, insn: 0x0032: MOVE (r3 I:??[OBJECT, ARRAY]) = (r4 I:??[OBJECT, ARRAY]) (LINE:51), block:B:17:0x0032 */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0134 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r13v14, types: [int[]] */
    /* JADX WARN: Type inference failed for: r13v15, types: [long[]] */
    /* JADX WARN: Type inference failed for: r13v16, types: [飘花落叶言子哲兰楪世苏.飘花落叶言子楪世兰苏哲[]] */
    /* JADX WARN: Type inference failed for: r13v17, types: [int[]] */
    /* JADX WARN: Type inference failed for: r13v18, types: [int[]] */
    /* JADX WARN: Type inference failed for: r13v19, types: [飘花落叶言子哲兰楪世苏.飘花落叶言子楪世兰苏哲[]] */
    /* JADX WARN: Type inference failed for: r13v20, types: [double[]] */
    /* JADX WARN: Type inference failed for: r13v21, types: [java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r13v22, types: [double[]] */
    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.io.Serializable m12823(java.nio.ByteOrder r13) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 346
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p158.C7623.m12823(java.nio.ByteOrder):java.io.Serializable");
    }

    public C7623(int i, byte[] bArr, int i2) {
        this(-1L, bArr, i, i2);
    }
}
