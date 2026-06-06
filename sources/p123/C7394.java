package p123;

import androidx.collection.C0276;
import bsh.C2632;
import com.alibaba.fastjson2.AbstractC2904;
import kotlin.jvm.internal.AbstractC4387;
import kotlin.jvm.internal.AbstractC4394;

/* JADX INFO: renamed from: 飘花落叶言子世苏兰楪哲.飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public class C7394 extends AbstractC7396 {

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世哲苏, reason: contains not printable characters */
    public Object f20059;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世苏哲, reason: contains not printable characters */
    public final C7395 f20060;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰苏世哲, reason: contains not printable characters */
    public boolean f20061;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰苏哲世, reason: contains not printable characters */
    public int f20062;

    public C7394(C7395 c7395, AbstractC7404[] abstractC7404Arr) {
        super(c7395.f20067, abstractC7404Arr);
        this.f20060 = c7395;
        this.f20062 = c7395.f20063;
    }

    @Override // p123.AbstractC7396, java.util.Iterator
    public final Object next() {
        if (this.f20060.f20063 != this.f20062) {
            C0276.m839();
            return null;
        }
        if (!this.f20070) {
            C2632.m5291();
            return null;
        }
        AbstractC7404 abstractC7404 = this.f20071[this.f20069];
        this.f20059 = abstractC7404.f20087[abstractC7404.f20086];
        this.f20061 = true;
        return super.next();
    }

    @Override // p123.AbstractC7396, java.util.Iterator
    public final void remove() {
        if (!this.f20061) {
            C2632.m5296();
            return;
        }
        boolean z = this.f20070;
        C7395 c7395 = this.f20060;
        if (!z) {
            AbstractC4387.m8900(c7395).remove(this.f20059);
        } else {
            if (!z) {
                C2632.m5291();
                return;
            }
            AbstractC7404 abstractC7404 = this.f20071[this.f20069];
            Object obj = abstractC7404.f20087[abstractC7404.f20086];
            AbstractC4387.m8900(c7395).remove(this.f20059);
            m12542(obj != null ? obj.hashCode() : 0, c7395.f20067, obj, 0);
        }
        this.f20059 = null;
        this.f20061 = false;
        this.f20062 = c7395.f20063;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final void m12542(int i, C7403 c7403, Object obj, int i2) {
        int i3 = i2 * 5;
        AbstractC7404[] abstractC7404Arr = this.f20071;
        if (i3 <= 30) {
            int iM6243 = 1 << AbstractC2904.m6243(i, i3);
            if (c7403.m12566(iM6243)) {
                abstractC7404Arr[i2].m12571(c7403.f20081, Integer.bitCount(c7403.f20084) * 2, c7403.m12548(iM6243));
                this.f20069 = i2;
                return;
            } else {
                int iM12554 = c7403.m12554(iM6243);
                C7403 c7403M12555 = c7403.m12555(iM12554);
                abstractC7404Arr[i2].m12571(c7403.f20081, Integer.bitCount(c7403.f20084) * 2, iM12554);
                m12542(i, c7403M12555, obj, i2 + 1);
                return;
            }
        }
        AbstractC7404 abstractC7404 = abstractC7404Arr[i2];
        Object[] objArr = c7403.f20081;
        abstractC7404.m12571(objArr, objArr.length, 0);
        while (true) {
            AbstractC7404 abstractC74042 = abstractC7404Arr[i2];
            if (AbstractC4394.m8917(abstractC74042.f20087[abstractC74042.f20086], obj)) {
                this.f20069 = i2;
                return;
            } else {
                abstractC7404Arr[i2].f20086 += 2;
            }
        }
    }
}
