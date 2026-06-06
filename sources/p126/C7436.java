package p126;

import androidx.compose.runtime.AbstractC1374;
import androidx.compose.runtime.C1310;
import androidx.compose.runtime.C1324;
import androidx.compose.runtime.composer.gapbuffer.C1234;
import com.bumptech.glide.AbstractC3054;
import java.util.ArrayList;

/* JADX INFO: renamed from: 飘花落叶言子世苏楪兰哲.飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C7436 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public int f20144;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public boolean f20147;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public C7437 f20148;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final C1324 f20149;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
    public int f20151;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰哲世, reason: contains not printable characters */
    public int f20153;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final C1310 f20146 = new C1310();

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public boolean f20145 = true;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
    public final ArrayList f20150 = new ArrayList();

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲世兰, reason: contains not printable characters */
    public int f20154 = -1;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世, reason: contains not printable characters */
    public int f20155 = -1;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰世哲, reason: contains not printable characters */
    public int f20152 = -1;

    public C7436(C1324 c1324, C7437 c7437) {
        this.f20149 = c1324;
        this.f20148 = c7437;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public final void m12628(int i, int i2) {
        if (i2 > 0) {
            if (!(i >= 0)) {
                AbstractC1374.m2497("Invalid remove index " + i);
            }
            if (this.f20154 == i) {
                this.f20153 += i2;
                return;
            }
            m12630();
            this.f20154 = i;
            this.f20153 = i2;
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final void m12629(boolean z) {
        C1234 c1234 = this.f20149.f3853;
        int i = z ? c1234.f3561 : c1234.f3558;
        int i2 = i - this.f20144;
        if (i2 < 0) {
            AbstractC1374.m2497("Tried to seek backward");
        }
        if (i2 > 0) {
            C7419 c7419 = this.f20148.f20156;
            c7419.m12624(C7434.f20141);
            c7419.f20126[c7419.f20127 - c7419.f20123[c7419.f20122 - 1].f18408] = i2;
            this.f20144 = i;
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final void m12630() {
        int i = this.f20153;
        if (i > 0) {
            int i2 = this.f20154;
            if (i2 >= 0) {
                m12631();
                C7419 c7419 = this.f20148.f20156;
                c7419.m12624(C7424.f20132);
                int i3 = c7419.f20127 - c7419.f20123[c7419.f20122 - 1].f18408;
                int[] iArr = c7419.f20126;
                iArr[i3] = i2;
                iArr[i3 + 1] = i;
                this.f20154 = -1;
            } else {
                int i4 = this.f20152;
                int i5 = this.f20155;
                m12631();
                C7419 c74192 = this.f20148.f20156;
                c74192.m12624(C7443.f20162);
                int i6 = c74192.f20127 - c74192.f20123[c74192.f20122 - 1].f18408;
                int[] iArr2 = c74192.f20126;
                iArr2[i6 + 1] = i4;
                iArr2[i6] = i5;
                iArr2[i6 + 2] = i;
                this.f20155 = -1;
                this.f20152 = -1;
            }
            this.f20153 = 0;
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final void m12631() {
        int i = this.f20151;
        if (i > 0) {
            C7419 c7419 = this.f20148.f20156;
            c7419.m12624(C7428.f20135);
            c7419.f20126[c7419.f20127 - c7419.f20123[c7419.f20122 - 1].f18408] = i;
            this.f20151 = 0;
        }
        ArrayList arrayList = this.f20150;
        if (arrayList.isEmpty()) {
            return;
        }
        C7437 c7437 = this.f20148;
        int size = arrayList.size();
        Object[] objArr = new Object[size];
        for (int i2 = 0; i2 < size; i2++) {
            objArr[i2] = arrayList.get(i2);
        }
        c7437.getClass();
        if (size != 0) {
            C7419 c74192 = c7437.f20156;
            c74192.m12624(C7452.f20175);
            AbstractC3054.m6592(c74192, 0, objArr);
        }
        arrayList.clear();
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final void m12632() {
        m12630();
        ArrayList arrayList = this.f20150;
        if (arrayList.isEmpty()) {
            this.f20151++;
        } else {
            arrayList.remove(arrayList.size() - 1);
        }
    }
}
