package p022;

import com.esotericsoftware.kryo.util.DefaultClassResolver;
import java.io.EOFException;
import java.util.Arrays;
import kotlin.collections.AbstractC4346;
import okio.ByteString;
import p005.C6098;
import p017.AbstractC6230;

/* JADX INFO: renamed from: 飘花落叶言世兰苏楪子哲.飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C6262 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public boolean f17248;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final C6098 f17250;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
    public int f17251;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
    public int f17252;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public int f17249 = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public int f17247 = 4096;

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public C6264[] f17246 = new C6264[8];

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public int f17245 = 7;

    public C6262(C6098 c6098) {
        this.f17250 = c6098;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public final void m11749(int i, int i2, int i3) {
        C6098 c6098 = this.f17250;
        if (i < i2) {
            c6098.m11474(i | i3);
            return;
        }
        c6098.m11474(i3 | i2);
        int i4 = i - i2;
        while (i4 >= 128) {
            c6098.m11474(128 | (i4 & 127));
            i4 >>>= 7;
        }
        c6098.m11474(i4);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0069  */
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m11750(java.util.ArrayList r14) throws java.io.EOFException {
        /*
            Method dump skipped, instruction units count: 242
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p022.C6262.m11750(java.util.ArrayList):void");
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final void m11751(ByteString byteString) throws EOFException {
        byteString.getClass();
        int[] iArr = AbstractC6270.f17288;
        int size = byteString.size();
        long j = 0;
        long j2 = 0;
        for (int i = 0; i < size; i++) {
            byte b = byteString.getByte(i);
            byte[] bArr = AbstractC6230.f17180;
            j2 += (long) AbstractC6270.f17287[b & DefaultClassResolver.NAME];
        }
        int i2 = (int) ((j2 + 7) >> 3);
        int size2 = byteString.size();
        C6098 c6098 = this.f17250;
        if (i2 >= size2) {
            m11749(byteString.size(), 127, 0);
            c6098.m11476(byteString);
            return;
        }
        C6098 c60982 = new C6098();
        int[] iArr2 = AbstractC6270.f17288;
        int size3 = byteString.size();
        int i3 = 0;
        for (int i4 = 0; i4 < size3; i4++) {
            byte b2 = byteString.getByte(i4);
            byte[] bArr2 = AbstractC6230.f17180;
            int i5 = b2 & DefaultClassResolver.NAME;
            int i6 = AbstractC6270.f17288[i5];
            byte b3 = AbstractC6270.f17287[i5];
            j = (j << b3) | ((long) i6);
            i3 += b3;
            while (i3 >= 8) {
                i3 -= 8;
                c60982.m11474((int) (j >> i3));
            }
        }
        if (i3 > 0) {
            c60982.m11474((int) ((j << (8 - i3)) | (255 >>> i3)));
        }
        ByteString byteStringMo11487 = c60982.mo11487(c60982.f16656);
        m11749(byteStringMo11487.size(), 127, 128);
        c6098.m11476(byteStringMo11487);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final void m11752(C6264 c6264) {
        int i = c6264.f17266;
        int i2 = this.f17247;
        if (i > i2) {
            C6264[] c6264Arr = this.f17246;
            AbstractC4346.m8861(0, c6264Arr.length, null, c6264Arr);
            this.f17245 = this.f17246.length - 1;
            this.f17252 = 0;
            this.f17251 = 0;
            return;
        }
        m11753((this.f17251 + i) - i2);
        int i3 = this.f17252 + 1;
        C6264[] c6264Arr2 = this.f17246;
        if (i3 > c6264Arr2.length) {
            C6264[] c6264Arr3 = new C6264[c6264Arr2.length * 2];
            System.arraycopy(c6264Arr2, 0, c6264Arr3, c6264Arr2.length, c6264Arr2.length);
            this.f17245 = this.f17246.length - 1;
            this.f17246 = c6264Arr3;
        }
        int i4 = this.f17245;
        this.f17245 = i4 - 1;
        this.f17246[i4] = c6264;
        this.f17252++;
        this.f17251 += i;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final void m11753(int i) {
        int i2;
        if (i > 0) {
            int length = this.f17246.length - 1;
            int i3 = 0;
            while (true) {
                i2 = this.f17245;
                if (length < i2 || i <= 0) {
                    break;
                }
                C6264 c6264 = this.f17246[length];
                c6264.getClass();
                i -= c6264.f17266;
                int i4 = this.f17251;
                C6264 c62642 = this.f17246[length];
                c62642.getClass();
                this.f17251 = i4 - c62642.f17266;
                this.f17252--;
                i3++;
                length--;
            }
            C6264[] c6264Arr = this.f17246;
            int i5 = i2 + 1;
            System.arraycopy(c6264Arr, i5, c6264Arr, i5 + i3, this.f17252);
            C6264[] c6264Arr2 = this.f17246;
            int i6 = this.f17245 + 1;
            Arrays.fill(c6264Arr2, i6, i6 + i3, (Object) null);
            this.f17245 += i3;
        }
    }
}
