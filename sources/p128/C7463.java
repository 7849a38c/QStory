package p128;

import android.animation.TimeInterpolator;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.animation.core.C0325;
import io.ktor.client.plugins.AbstractC3932;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import p007.AbstractC6133;
import p075.C6954;

/* JADX INFO: renamed from: 飘花落叶言子兰世哲楪苏.飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C7463 extends AbstractC7479 {

    /* JADX INFO: renamed from: 飘花落叶言子世兰哲楪苏, reason: contains not printable characters */
    public AbstractC7479[] f20204;

    /* JADX INFO: renamed from: 飘花落叶言子世兰楪哲苏, reason: contains not printable characters */
    public int f20205;

    /* JADX INFO: renamed from: 飘花落叶言子世哲兰苏楪, reason: contains not printable characters */
    public ArrayList f20209 = new ArrayList();

    /* JADX INFO: renamed from: 飘花落叶言子世兰苏楪哲, reason: contains not printable characters */
    public boolean f20208 = false;

    /* JADX INFO: renamed from: 飘花落叶言子世兰苏哲楪, reason: contains not printable characters */
    public int f20207 = 0;

    /* JADX INFO: renamed from: 飘花落叶言子世兰楪苏哲, reason: contains not printable characters */
    public boolean f20206 = false;

    public C7463() {
        m12643(new C7476(2));
        m12643(new C7458());
        m12643(new C7476(1));
    }

    @Override // p128.AbstractC7479
    public final void cancel() {
        super.cancel();
        AbstractC7479[] abstractC7479Arr = this.f20204;
        this.f20204 = null;
        if (abstractC7479Arr == null) {
            abstractC7479Arr = new AbstractC7479[this.f20209.size()];
        }
        AbstractC7479[] abstractC7479Arr2 = (AbstractC7479[]) this.f20209.toArray(abstractC7479Arr);
        int size = this.f20209.size();
        for (int i = 0; i < size; i++) {
            abstractC7479Arr2[i].cancel();
        }
        Arrays.fill(abstractC7479Arr2, (Object) null);
        this.f20204 = abstractC7479Arr2;
    }

    /* JADX INFO: renamed from: 飘花落叶言子世哲楪兰苏, reason: contains not printable characters */
    public final void m12643(AbstractC7479 abstractC7479) {
        this.f20209.add(abstractC7479);
        abstractC7479.f20269 = this;
        long j = this.f20273;
        if (j >= 0) {
            abstractC7479.mo12646(j);
        }
        if ((this.f20207 & 1) != 0) {
            abstractC7479.mo12654(this.f20267);
        }
        if ((this.f20207 & 2) != 0) {
            abstractC7479.mo12652();
        }
        if ((this.f20207 & 4) != 0) {
            abstractC7479.mo12653(this.f20253);
        }
        if ((this.f20207 & 8) != 0) {
            abstractC7479.mo12655(null);
        }
    }

    @Override // p128.AbstractC7479
    /* JADX INFO: renamed from: 飘花落叶言子世哲楪苏兰, reason: contains not printable characters */
    public final String mo12644(String str) {
        String strMo12644 = super.mo12644(str);
        for (int i = 0; i < this.f20209.size(); i++) {
            StringBuilder sbM11553 = AbstractC6133.m11553(strMo12644, "\n");
            sbM11553.append(((AbstractC7479) this.f20209.get(i)).mo12644(str.concat("  ")));
            strMo12644 = sbM11553.toString();
        }
        return strMo12644;
    }

    @Override // p128.AbstractC7479
    /* JADX INFO: renamed from: 飘花落叶言子世哲苏楪兰, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public final void mo12646(long j) {
        ArrayList arrayList;
        this.f20273 = j;
        if (j < 0 || (arrayList = this.f20209) == null) {
            return;
        }
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((AbstractC7479) this.f20209.get(i)).mo12646(j);
        }
    }

    @Override // p128.AbstractC7479
    /* JADX INFO: renamed from: 飘花落叶言子世楪兰苏哲, reason: contains not printable characters */
    public final void mo12647() {
        ArrayList arrayList;
        if (this.f20209.isEmpty()) {
            m12680();
            m12686();
            return;
        }
        C7472 c7472 = new C7472();
        c7472.f20232 = this;
        Iterator it = this.f20209.iterator();
        while (it.hasNext()) {
            ((AbstractC7479) it.next()).m12682(c7472);
        }
        this.f20205 = this.f20209.size();
        if (this.f20206) {
            Iterator it2 = this.f20209.iterator();
            while (it2.hasNext()) {
                ((AbstractC7479) it2.next()).mo12647();
            }
            return;
        }
        int i = 1;
        while (true) {
            int size = this.f20209.size();
            arrayList = this.f20209;
            if (i >= size) {
                break;
            }
            ((AbstractC7479) arrayList.get(i - 1)).m12682(new C7472((AbstractC7479) this.f20209.get(i)));
            i++;
        }
        AbstractC7479 abstractC7479 = (AbstractC7479) arrayList.get(0);
        if (abstractC7479 != null) {
            abstractC7479.mo12647();
        }
    }

    @Override // p128.AbstractC7479
    /* JADX INFO: renamed from: 飘花落叶言子世楪哲兰苏, reason: contains not printable characters */
    public final void mo12648(View view) {
        super.mo12648(view);
        AbstractC7479[] abstractC7479Arr = this.f20204;
        this.f20204 = null;
        if (abstractC7479Arr == null) {
            abstractC7479Arr = new AbstractC7479[this.f20209.size()];
        }
        AbstractC7479[] abstractC7479Arr2 = (AbstractC7479[]) this.f20209.toArray(abstractC7479Arr);
        int size = this.f20209.size();
        for (int i = 0; i < size; i++) {
            abstractC7479Arr2[i].mo12648(view);
        }
        Arrays.fill(abstractC7479Arr2, (Object) null);
        this.f20204 = abstractC7479Arr2;
    }

    @Override // p128.AbstractC7479
    /* JADX INFO: renamed from: 飘花落叶言子世楪哲苏兰, reason: contains not printable characters */
    public final AbstractC7479 mo12649(InterfaceC7481 interfaceC7481) {
        super.mo12649(interfaceC7481);
        return this;
    }

    @Override // p128.AbstractC7479
    /* JADX INFO: renamed from: 飘花落叶言子世楪苏兰哲, reason: contains not printable characters */
    public final void mo12650(View view) {
        super.mo12650(view);
        int size = this.f20209.size();
        for (int i = 0; i < size; i++) {
            ((AbstractC7479) this.f20209.get(i)).mo12650(view);
        }
    }

    @Override // p128.AbstractC7479
    /* JADX INFO: renamed from: 飘花落叶言子世苏兰楪哲, reason: contains not printable characters */
    public final void mo12651(long j) {
        this.f20272 = j;
    }

    @Override // p128.AbstractC7479
    /* JADX INFO: renamed from: 飘花落叶言子世苏哲兰楪, reason: contains not printable characters */
    public final void mo12652() {
        this.f20207 |= 2;
        int size = this.f20209.size();
        for (int i = 0; i < size; i++) {
            ((AbstractC7479) this.f20209.get(i)).mo12652();
        }
    }

    @Override // p128.AbstractC7479
    /* JADX INFO: renamed from: 飘花落叶言子世苏哲楪兰, reason: contains not printable characters */
    public final void mo12653(C6954 c6954) {
        super.mo12653(c6954);
        this.f20207 |= 4;
        if (this.f20209 != null) {
            for (int i = 0; i < this.f20209.size(); i++) {
                ((AbstractC7479) this.f20209.get(i)).mo12653(c6954);
            }
        }
    }

    @Override // p128.AbstractC7479
    /* JADX INFO: renamed from: 飘花落叶言子世苏楪兰哲, reason: contains not printable characters */
    public final void mo12654(TimeInterpolator timeInterpolator) {
        this.f20207 |= 1;
        ArrayList arrayList = this.f20209;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                ((AbstractC7479) this.f20209.get(i)).mo12654(timeInterpolator);
            }
        }
        this.f20267 = timeInterpolator;
    }

    @Override // p128.AbstractC7479
    /* JADX INFO: renamed from: 飘花落叶言子世苏楪哲兰, reason: contains not printable characters */
    public final void mo12655(AbstractC3932 abstractC3932) {
        this.f20207 |= 8;
        int size = this.f20209.size();
        for (int i = 0; i < size; i++) {
            ((AbstractC7479) this.f20209.get(i)).mo12655(abstractC3932);
        }
    }

    @Override // p128.AbstractC7479
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏 */
    public final void mo12635(C7465 c7465) {
        View view = c7465.f20213;
        if (m12684(view)) {
            for (AbstractC7479 abstractC7479 : this.f20209) {
                if (abstractC7479.m12684(view)) {
                    abstractC7479.mo12635(c7465);
                    c7465.f20212.add(abstractC7479);
                }
            }
        }
    }

    @Override // p128.AbstractC7479
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public final void mo12656(C7465 c7465) {
        int size = this.f20209.size();
        for (int i = 0; i < size; i++) {
            ((AbstractC7479) this.f20209.get(i)).mo12656(c7465);
        }
    }

    @Override // p128.AbstractC7479
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰 */
    public final void mo12636(C7465 c7465) {
        View view = c7465.f20213;
        if (m12684(view)) {
            for (AbstractC7479 abstractC7479 : this.f20209) {
                if (abstractC7479.m12684(view)) {
                    abstractC7479.mo12636(c7465);
                    c7465.f20212.add(abstractC7479);
                }
            }
        }
    }

    @Override // p128.AbstractC7479
    /* JADX INFO: renamed from: 飘花落叶言子楪哲世兰苏, reason: contains not printable characters */
    public final void mo12657(ViewGroup viewGroup, C0325 c0325, C0325 c03252, ArrayList arrayList, ArrayList arrayList2) {
        long j = this.f20272;
        int size = this.f20209.size();
        for (int i = 0; i < size; i++) {
            AbstractC7479 abstractC7479 = (AbstractC7479) this.f20209.get(i);
            if (j > 0 && (this.f20206 || i == 0)) {
                long j2 = abstractC7479.f20272;
                if (j2 > 0) {
                    abstractC7479.mo12651(j2 + j);
                } else {
                    abstractC7479.mo12651(j);
                }
            }
            abstractC7479.mo12657(viewGroup, c0325, c03252, arrayList, arrayList2);
        }
    }

    @Override // p128.AbstractC7479
    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰哲世, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public final AbstractC7479 clone() {
        C7463 c7463 = (C7463) super.clone();
        c7463.f20209 = new ArrayList();
        int size = this.f20209.size();
        for (int i = 0; i < size; i++) {
            AbstractC7479 abstractC7479Clone = ((AbstractC7479) this.f20209.get(i)).clone();
            c7463.f20209.add(abstractC7479Clone);
            abstractC7479Clone.f20269 = c7463;
        }
        return c7463;
    }
}
