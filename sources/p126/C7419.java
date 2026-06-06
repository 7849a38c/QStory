package p126;

import androidx.compose.foundation.text.selection.C0920;
import androidx.compose.runtime.InterfaceC1356;
import androidx.compose.runtime.composer.gapbuffer.C1230;
import androidx.compose.runtime.composer.gapbuffer.C1235;
import androidx.compose.runtime.internal.C1251;
import com.bumptech.glide.AbstractC3065;
import java.util.Arrays;
import kotlin.collections.AbstractC4346;
import p070.AbstractC6896;

/* JADX INFO: renamed from: 飘花落叶言子世苏楪兰哲.飘花落叶言子世哲楪苏兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C7419 extends AbstractC3065 {

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世哲苏, reason: contains not printable characters */
    public int f20122;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰哲苏世, reason: contains not printable characters */
    public int f20125;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰苏哲世, reason: contains not printable characters */
    public int f20127;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世苏哲, reason: contains not printable characters */
    public AbstractC6896[] f20123 = new AbstractC6896[16];

    /* JADX INFO: renamed from: 飘花落叶言子楪兰苏世哲, reason: contains not printable characters */
    public int[] f20126 = new int[16];

    /* JADX INFO: renamed from: 飘花落叶言子楪兰哲世苏, reason: contains not printable characters */
    public Object[] f20124 = new Object[16];

    /* JADX INFO: renamed from: 飘花落叶言子哲世楪苏兰, reason: contains not printable characters */
    public final void m12624(AbstractC6896 abstractC6896) {
        int i = this.f20122;
        AbstractC6896[] abstractC6896Arr = this.f20123;
        if (i == abstractC6896Arr.length) {
            AbstractC6896[] abstractC6896Arr2 = new AbstractC6896[(i > 1024 ? 1024 : i) + i];
            System.arraycopy(abstractC6896Arr, 0, abstractC6896Arr2, 0, i);
            this.f20123 = abstractC6896Arr2;
        }
        int i2 = this.f20127;
        int i3 = abstractC6896.f18408;
        int i4 = abstractC6896.f18407;
        int i5 = i2 + i3;
        int[] iArr = this.f20126;
        int length = iArr.length;
        if (i5 > length) {
            int i6 = (length > 1024 ? 1024 : length) + length;
            if (i6 >= i5) {
                i5 = i6;
            }
            int[] iArr2 = new int[i5];
            AbstractC4346.m8842(0, 0, length, iArr, iArr2);
            this.f20126 = iArr2;
        }
        int i7 = this.f20125 + i4;
        Object[] objArr = this.f20124;
        int length2 = objArr.length;
        if (i7 > length2) {
            int i8 = (length2 <= 1024 ? length2 : 1024) + length2;
            if (i8 >= i7) {
                i7 = i8;
            }
            Object[] objArr2 = new Object[i7];
            System.arraycopy(objArr, 0, objArr2, 0, length2);
            this.f20124 = objArr2;
        }
        AbstractC6896[] abstractC6896Arr3 = this.f20123;
        int i9 = this.f20122;
        this.f20122 = i9 + 1;
        abstractC6896Arr3[i9] = abstractC6896;
        this.f20127 += abstractC6896.f18408;
        this.f20125 += i4;
    }

    /* JADX INFO: renamed from: 飘花落叶言子哲楪兰世苏, reason: contains not printable characters */
    public final void m12625(InterfaceC1356 interfaceC1356, C1235 c1235, C1251 c1251, InterfaceC7426 interfaceC7426) {
        if (this.f20122 != 0) {
            C0920 c0920 = new C0920(this);
            C7419 c7419 = (C7419) c0920.f2609;
            while (true) {
                AbstractC6896 abstractC6896 = c7419.f20123[c0920.f2612];
                C1230 c1230Mo12153 = abstractC6896.mo12153(c0920);
                InterfaceC1356 interfaceC13562 = interfaceC1356;
                C1235 c12352 = c1235;
                C1251 c12512 = c1251;
                InterfaceC7426 interfaceC74262 = interfaceC7426;
                try {
                    abstractC6896.mo12155(c0920, interfaceC13562, c12352, c12512, interfaceC74262);
                    int i = c0920.f2612;
                    int i2 = c7419.f20122;
                    if (i < i2) {
                        AbstractC6896 abstractC68962 = c7419.f20123[i];
                        c0920.f2611 += abstractC68962.f18408;
                        c0920.f2610 += abstractC68962.f18407;
                        int i3 = i + 1;
                        c0920.f2612 = i3;
                        if (i3 >= i2) {
                            break;
                        }
                        interfaceC1356 = interfaceC13562;
                        c1235 = c12352;
                        c1251 = c12512;
                        interfaceC7426 = interfaceC74262;
                    } else {
                        break;
                    }
                } finally {
                }
            }
        }
        m12627();
    }

    /* JADX INFO: renamed from: 飘花落叶言子哲楪兰苏世, reason: contains not printable characters */
    public final boolean m12626() {
        return this.f20122 == 0;
    }

    /* JADX INFO: renamed from: 飘花落叶言子哲楪苏兰世, reason: contains not printable characters */
    public final void m12627() {
        this.f20122 = 0;
        this.f20127 = 0;
        Arrays.fill(this.f20124, 0, this.f20125, (Object) null);
        this.f20125 = 0;
    }
}
