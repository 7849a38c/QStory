package p128;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowId;
import android.widget.ListView;
import androidx.appcompat.widget.C0188;
import androidx.collection.C0257;
import androidx.collection.C0263;
import androidx.compose.animation.core.C0325;
import androidx.core.view.AbstractC2270;
import androidx.core.view.C2281;
import io.ktor.client.plugins.AbstractC3932;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;
import p075.C6954;
import top.suzhelan.qstory.hook.item.C5880;

/* JADX INFO: renamed from: 飘花落叶言子兰世哲楪苏.飘花落叶言子楪苏兰哲世, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC7479 implements Cloneable {

    /* JADX INFO: renamed from: 飘花落叶言子世楪哲兰苏, reason: contains not printable characters */
    public InterfaceC7481[] f20256;

    /* JADX INFO: renamed from: 飘花落叶言子世楪哲苏兰, reason: contains not printable characters */
    public ArrayList f20257;

    /* JADX INFO: renamed from: 飘花落叶言子世楪苏兰哲, reason: contains not printable characters */
    public ArrayList f20258;

    /* JADX INFO: renamed from: 飘花落叶言子世哲楪兰苏, reason: contains not printable characters */
    public static final Animator[] f20250 = new Animator[0];

    /* JADX INFO: renamed from: 飘花落叶言子世哲苏楪兰, reason: contains not printable characters */
    public static final int[] f20252 = {2, 1, 3, 4};

    /* JADX INFO: renamed from: 飘花落叶言子世哲苏兰楪, reason: contains not printable characters */
    public static final C6954 f20251 = new C6954(3);

    /* JADX INFO: renamed from: 飘花落叶言子世哲兰楪苏, reason: contains not printable characters */
    public static final ThreadLocal f20249 = new ThreadLocal();

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final String f20274 = getClass().getName();

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public long f20272 = -1;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public long f20273 = -1;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世苏哲, reason: contains not printable characters */
    public TimeInterpolator f20267 = null;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世哲苏, reason: contains not printable characters */
    public final ArrayList f20266 = new ArrayList();

    /* JADX INFO: renamed from: 飘花落叶言子楪兰苏世哲, reason: contains not printable characters */
    public final ArrayList f20270 = new ArrayList();

    /* JADX INFO: renamed from: 飘花落叶言子楪兰苏哲世, reason: contains not printable characters */
    public C0325 f20271 = new C0325(23);

    /* JADX INFO: renamed from: 飘花落叶言子楪兰哲世苏, reason: contains not printable characters */
    public C0325 f20268 = new C0325(23);

    /* JADX INFO: renamed from: 飘花落叶言子楪兰哲苏世, reason: contains not printable characters */
    public C7463 f20269 = null;

    /* JADX INFO: renamed from: 飘花落叶言子世楪苏哲兰, reason: contains not printable characters */
    public final int[] f20259 = f20252;

    /* JADX INFO: renamed from: 飘花落叶言子世楪兰苏哲, reason: contains not printable characters */
    public final ArrayList f20255 = new ArrayList();

    /* JADX INFO: renamed from: 飘花落叶言子世楪兰哲苏, reason: contains not printable characters */
    public Animator[] f20254 = f20250;

    /* JADX INFO: renamed from: 飘花落叶言子世苏楪哲兰, reason: contains not printable characters */
    public int f20265 = 0;

    /* JADX INFO: renamed from: 飘花落叶言子世苏楪兰哲, reason: contains not printable characters */
    public boolean f20264 = false;

    /* JADX INFO: renamed from: 飘花落叶言子世苏哲楪兰, reason: contains not printable characters */
    public boolean f20263 = false;

    /* JADX INFO: renamed from: 飘花落叶言子世苏哲兰楪, reason: contains not printable characters */
    public AbstractC7479 f20262 = null;

    /* JADX INFO: renamed from: 飘花落叶言子世苏兰楪哲, reason: contains not printable characters */
    public ArrayList f20261 = null;

    /* JADX INFO: renamed from: 飘花落叶言子世苏兰哲楪, reason: contains not printable characters */
    public ArrayList f20260 = new ArrayList();

    /* JADX INFO: renamed from: 飘花落叶言子世哲楪苏兰, reason: contains not printable characters */
    public C6954 f20253 = f20251;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public static void m12676(C0325 c0325, View view, C7465 c7465) {
        C0257 c0257 = (C0257) c0325.f1095;
        C0257 c02572 = (C0257) c0325.f1093;
        SparseArray sparseArray = (SparseArray) c0325.f1096;
        C0263 c0263 = (C0263) c0325.f1094;
        c0257.put(view, c7465);
        int id = view.getId();
        if (id >= 0) {
            if (sparseArray.indexOfKey(id) >= 0) {
                sparseArray.put(id, null);
            } else {
                sparseArray.put(id, view);
            }
        }
        WeakHashMap weakHashMap = AbstractC2270.f6593;
        String transitionName = view.getTransitionName();
        if (transitionName != null) {
            if (c02572.containsKey(transitionName)) {
                c02572.put(transitionName, null);
            } else {
                c02572.put(transitionName, view);
            }
        }
        if (view.getParent() instanceof ListView) {
            ListView listView = (ListView) view.getParent();
            if (listView.getAdapter().hasStableIds()) {
                long itemIdAtPosition = listView.getItemIdAtPosition(listView.getPositionForView(view));
                if (c0263.m824(itemIdAtPosition) < 0) {
                    view.setHasTransientState(true);
                    c0263.m822(view, itemIdAtPosition);
                    return;
                }
                View view2 = (View) c0263.m825(itemIdAtPosition);
                if (view2 != null) {
                    view2.setHasTransientState(false);
                    c0263.m822(null, itemIdAtPosition);
                }
            }
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪兰哲苏世, reason: contains not printable characters */
    public static boolean m12677(C7465 c7465, C7465 c74652, String str) {
        Object obj = c7465.f20214.get(str);
        Object obj2 = c74652.f20214.get(str);
        if (obj == null && obj2 == null) {
            return false;
        }
        if (obj == null || obj2 == null) {
            return true;
        }
        return !obj.equals(obj2);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public static C0257 m12678() {
        ThreadLocal threadLocal = f20249;
        C0257 c0257 = (C0257) threadLocal.get();
        if (c0257 != null) {
            return c0257;
        }
        C0257 c02572 = new C0257(0);
        threadLocal.set(c02572);
        return c02572;
    }

    public void cancel() {
        ArrayList arrayList = this.f20255;
        int size = arrayList.size();
        Animator[] animatorArr = (Animator[]) arrayList.toArray(this.f20254);
        this.f20254 = f20250;
        for (int i = size - 1; i >= 0; i--) {
            Animator animator = animatorArr[i];
            animatorArr[i] = null;
            animator.cancel();
        }
        this.f20254 = animatorArr;
        m12679(this, InterfaceC7478.f20247);
    }

    public final String toString() {
        return mo12644("");
    }

    /* JADX INFO: renamed from: 飘花落叶言子世哲楪苏兰 */
    public String mo12644(String str) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(getClass().getSimpleName());
        sb.append("@");
        sb.append(Integer.toHexString(hashCode()));
        sb.append(": ");
        if (this.f20273 != -1) {
            sb.append("dur(");
            sb.append(this.f20273);
            sb.append(") ");
        }
        if (this.f20272 != -1) {
            sb.append("dly(");
            sb.append(this.f20272);
            sb.append(") ");
        }
        if (this.f20267 != null) {
            sb.append("interp(");
            sb.append(this.f20267);
            sb.append(") ");
        }
        ArrayList arrayList = this.f20266;
        int size = arrayList.size();
        ArrayList arrayList2 = this.f20270;
        if (size > 0 || arrayList2.size() > 0) {
            sb.append("tgts(");
            if (arrayList.size() > 0) {
                for (int i = 0; i < arrayList.size(); i++) {
                    if (i > 0) {
                        sb.append(", ");
                    }
                    sb.append(arrayList.get(i));
                }
            }
            if (arrayList2.size() > 0) {
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    if (i2 > 0) {
                        sb.append(", ");
                    }
                    sb.append(arrayList2.get(i2));
                }
            }
            sb.append(")");
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: 飘花落叶言子世楪兰哲苏 */
    public void mo12646(long j) {
        this.f20273 = j;
    }

    /* JADX INFO: renamed from: 飘花落叶言子世楪兰苏哲 */
    public void mo12647() {
        m12680();
        C0257 c0257M12678 = m12678();
        for (Animator animator : this.f20260) {
            if (c0257M12678.containsKey(animator)) {
                m12680();
                if (animator != null) {
                    animator.addListener(new C2281(this, c0257M12678));
                    long j = this.f20273;
                    if (j >= 0) {
                        animator.setDuration(j);
                    }
                    long j2 = this.f20272;
                    if (j2 >= 0) {
                        animator.setStartDelay(animator.getStartDelay() + j2);
                    }
                    TimeInterpolator timeInterpolator = this.f20267;
                    if (timeInterpolator != null) {
                        animator.setInterpolator(timeInterpolator);
                    }
                    animator.addListener(new C0188(this, 3));
                    animator.start();
                }
            }
        }
        this.f20260.clear();
        m12686();
    }

    /* JADX INFO: renamed from: 飘花落叶言子世楪哲兰苏 */
    public void mo12648(View view) {
        if (this.f20264) {
            if (!this.f20263) {
                ArrayList arrayList = this.f20255;
                int size = arrayList.size();
                Animator[] animatorArr = (Animator[]) arrayList.toArray(this.f20254);
                this.f20254 = f20250;
                for (int i = size - 1; i >= 0; i--) {
                    Animator animator = animatorArr[i];
                    animatorArr[i] = null;
                    animator.resume();
                }
                this.f20254 = animatorArr;
                m12679(this, InterfaceC7478.f20244);
            }
            this.f20264 = false;
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子世楪哲苏兰 */
    public AbstractC7479 mo12649(InterfaceC7481 interfaceC7481) {
        AbstractC7479 abstractC7479;
        ArrayList arrayList = this.f20261;
        if (arrayList != null) {
            if (!arrayList.remove(interfaceC7481) && (abstractC7479 = this.f20262) != null) {
                abstractC7479.mo12649(interfaceC7481);
            }
            if (this.f20261.size() == 0) {
                this.f20261 = null;
            }
        }
        return this;
    }

    /* JADX INFO: renamed from: 飘花落叶言子世楪苏兰哲 */
    public void mo12650(View view) {
        if (this.f20263) {
            return;
        }
        ArrayList arrayList = this.f20255;
        int size = arrayList.size();
        Animator[] animatorArr = (Animator[]) arrayList.toArray(this.f20254);
        this.f20254 = f20250;
        for (int i = size - 1; i >= 0; i--) {
            Animator animator = animatorArr[i];
            animatorArr[i] = null;
            animator.pause();
        }
        this.f20254 = animatorArr;
        m12679(this, InterfaceC7478.f20245);
        this.f20264 = true;
    }

    /* JADX INFO: renamed from: 飘花落叶言子世楪苏哲兰, reason: contains not printable characters */
    public final void m12679(AbstractC7479 abstractC7479, InterfaceC7478 interfaceC7478) {
        AbstractC7479 abstractC74792 = this.f20262;
        if (abstractC74792 != null) {
            abstractC74792.m12679(abstractC7479, interfaceC7478);
        }
        ArrayList arrayList = this.f20261;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        int size = this.f20261.size();
        InterfaceC7481[] interfaceC7481Arr = this.f20256;
        if (interfaceC7481Arr == null) {
            interfaceC7481Arr = new InterfaceC7481[size];
        }
        this.f20256 = null;
        InterfaceC7481[] interfaceC7481Arr2 = (InterfaceC7481[]) this.f20261.toArray(interfaceC7481Arr);
        for (int i = 0; i < size; i++) {
            interfaceC7478.mo11895(interfaceC7481Arr2[i], abstractC7479);
            interfaceC7481Arr2[i] = null;
        }
        this.f20256 = interfaceC7481Arr2;
    }

    /* JADX INFO: renamed from: 飘花落叶言子世苏兰哲楪, reason: contains not printable characters */
    public final void m12680() {
        if (this.f20265 == 0) {
            m12679(this, InterfaceC7478.f20248);
            this.f20263 = false;
        }
        this.f20265++;
    }

    /* JADX INFO: renamed from: 飘花落叶言子世苏兰楪哲 */
    public void mo12651(long j) {
        this.f20272 = j;
    }

    /* JADX INFO: renamed from: 飘花落叶言子世苏哲楪兰 */
    public void mo12653(C6954 c6954) {
        if (c6954 == null) {
            this.f20253 = f20251;
        } else {
            this.f20253 = c6954;
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子世苏楪兰哲 */
    public void mo12654(TimeInterpolator timeInterpolator) {
        this.f20267 = timeInterpolator;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏 */
    public abstract void mo12635(C7465 c7465);

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final void m12681(View view, boolean z) {
        if (view == null) {
            return;
        }
        view.getId();
        if (view.getParent() instanceof ViewGroup) {
            C7465 c7465 = new C7465(view);
            if (z) {
                mo12635(c7465);
            } else {
                mo12636(c7465);
            }
            c7465.f20212.add(this);
            mo12656(c7465);
            if (z) {
                m12676(this.f20271, view, c7465);
            } else {
                m12676(this.f20268, view, c7465);
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                m12681(viewGroup.getChildAt(i), z);
            }
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰 */
    public abstract void mo12636(C7465 c7465);

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public void m12682(InterfaceC7481 interfaceC7481) {
        if (this.f20261 == null) {
            this.f20261 = new ArrayList();
        }
        this.f20261.add(interfaceC7481);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世哲苏, reason: contains not printable characters */
    public final C7465 m12683(View view, boolean z) {
        C7463 c7463 = this.f20269;
        if (c7463 != null) {
            return c7463.m12683(view, z);
        }
        return (C7465) ((C0257) (z ? this.f20271 : this.f20268).f1095).get(view);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世苏哲 */
    public String[] mo12637() {
        return null;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪兰哲世苏, reason: contains not printable characters */
    public final boolean m12684(View view) {
        int id = view.getId();
        ArrayList arrayList = this.f20266;
        int size = arrayList.size();
        ArrayList arrayList2 = this.f20270;
        return (size == 0 && arrayList2.size() == 0) || arrayList.contains(Integer.valueOf(id)) || arrayList2.contains(view);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪兰苏哲世 */
    public boolean mo12674(C7465 c7465, C7465 c74652) {
        if (c7465 != null && c74652 != null) {
            String[] strArrMo12637 = mo12637();
            if (strArrMo12637 != null) {
                for (String str : strArrMo12637) {
                    if (m12677(c7465, c74652, str)) {
                        return true;
                    }
                }
            } else {
                Iterator it = c7465.f20214.keySet().iterator();
                while (it.hasNext()) {
                    if (m12677(c7465, c74652, (String) it.next())) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪哲世兰苏 */
    public void mo12657(ViewGroup viewGroup, C0325 c0325, C0325 c03252, ArrayList arrayList, ArrayList arrayList2) {
        int i;
        int i2;
        View view;
        C7465 c7465;
        Animator animator;
        C7465 c74652;
        C0257 c0257M12678 = m12678();
        SparseIntArray sparseIntArray = new SparseIntArray();
        int size = arrayList.size();
        m12685().getClass();
        int i3 = 0;
        while (i3 < size) {
            C7465 c74653 = (C7465) arrayList.get(i3);
            C7465 c74654 = (C7465) arrayList2.get(i3);
            if (c74653 != null && !c74653.f20212.contains(this)) {
                c74653 = null;
            }
            if (c74654 != null && !c74654.f20212.contains(this)) {
                c74654 = null;
            }
            if ((c74653 != null || c74654 != null) && (c74653 == null || c74654 == null || mo12674(c74653, c74654))) {
                Animator animatorMo12638 = mo12638(viewGroup, c74653, c74654);
                if (animatorMo12638 != null) {
                    String str = this.f20274;
                    if (c74654 != null) {
                        view = c74654.f20213;
                        String[] strArrMo12637 = mo12637();
                        if (strArrMo12637 != null && strArrMo12637.length > 0) {
                            c74652 = new C7465(view);
                            C7465 c74655 = (C7465) ((C0257) c03252.f1095).get(view);
                            i = size;
                            if (c74655 != null) {
                                int i4 = 0;
                                while (i4 < strArrMo12637.length) {
                                    String str2 = strArrMo12637[i4];
                                    int i5 = i3;
                                    c74652.f20214.put(str2, c74655.f20214.get(str2));
                                    i4++;
                                    i3 = i5;
                                    c74655 = c74655;
                                }
                            }
                            i2 = i3;
                            int i6 = c0257M12678.f994;
                            int i7 = 0;
                            while (true) {
                                if (i7 >= i6) {
                                    animator = animatorMo12638;
                                    break;
                                }
                                C7480 c7480 = (C7480) c0257M12678.get((Animator) c0257M12678.m861(i7));
                                if (c7480.f20278 != null && c7480.f20280 == view && c7480.f20279.equals(str) && c7480.f20278.equals(c74652)) {
                                    animator = null;
                                    break;
                                }
                                i7++;
                            }
                        } else {
                            i = size;
                            i2 = i3;
                            animator = animatorMo12638;
                            c74652 = null;
                        }
                        animatorMo12638 = animator;
                        c7465 = c74652;
                    } else {
                        i = size;
                        i2 = i3;
                        view = c74653.f20213;
                        c7465 = null;
                    }
                    if (animatorMo12638 != null) {
                        WindowId windowId = viewGroup.getWindowId();
                        C7480 c74802 = new C7480();
                        c74802.f20280 = view;
                        c74802.f20279 = str;
                        c74802.f20278 = c7465;
                        c74802.f20277 = windowId;
                        c74802.f20276 = this;
                        c74802.f20275 = animatorMo12638;
                        c0257M12678.put(animatorMo12638, c74802);
                        this.f20260.add(animatorMo12638);
                    }
                }
                i3 = i2 + 1;
                size = i;
            }
            i = size;
            i2 = i3;
            i3 = i2 + 1;
            size = i;
        }
        if (sparseIntArray.size() != 0) {
            for (int i8 = 0; i8 < sparseIntArray.size(); i8++) {
                C7480 c74803 = (C7480) c0257M12678.get((Animator) this.f20260.get(sparseIntArray.keyAt(i8)));
                c74803.f20275.setStartDelay(c74803.f20275.getStartDelay() + (((long) sparseIntArray.valueAt(i8)) - Long.MAX_VALUE));
            }
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪哲世苏兰 */
    public Animator mo12638(ViewGroup viewGroup, C7465 c7465, C7465 c74652) {
        return null;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final AbstractC7479 m12685() {
        C7463 c7463 = this.f20269;
        return c7463 != null ? c7463.m12685() : this;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏世兰, reason: contains not printable characters */
    public final void m12686() {
        int i = this.f20265 - 1;
        this.f20265 = i;
        if (i == 0) {
            m12679(this, InterfaceC7478.f20246);
            for (int i2 = 0; i2 < ((C0263) this.f20271.f1094).m827(); i2++) {
                View view = (View) ((C0263) this.f20271.f1094).m828(i2);
                if (view != null) {
                    view.setHasTransientState(false);
                }
            }
            for (int i3 = 0; i3 < ((C0263) this.f20268.f1094).m827(); i3++) {
                View view2 = (View) ((C0263) this.f20268.f1094).m828(i3);
                if (view2 != null) {
                    view2.setHasTransientState(false);
                }
            }
            this.f20263 = true;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x002c, code lost:
    
        if (r2 < 0) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x002e, code lost:
    
        if (r6 == false) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0030, code lost:
    
        r4 = r4.f20257;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0033, code lost:
    
        r4 = r4.f20258;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x003b, code lost:
    
        return (p128.C7465) r4.get(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x003c, code lost:
    
        return null;
     */
    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final p128.C7465 m12687(android.view.View r5, boolean r6) {
        /*
            r4 = this;
            飘花落叶言子兰世哲楪苏.飘花落叶言子楪世苏哲兰 r0 = r4.f20269
            if (r0 == 0) goto L9
            飘花落叶言子兰世哲楪苏.飘花落叶言子楪兰世苏哲 r4 = r0.m12687(r5, r6)
            return r4
        L9:
            if (r6 == 0) goto Le
            java.util.ArrayList r0 = r4.f20258
            goto L10
        Le:
            java.util.ArrayList r0 = r4.f20257
        L10:
            if (r0 != 0) goto L13
            goto L3c
        L13:
            int r1 = r0.size()
            r2 = 0
        L18:
            if (r2 >= r1) goto L2b
            java.lang.Object r3 = r0.get(r2)
            飘花落叶言子兰世哲楪苏.飘花落叶言子楪兰世苏哲 r3 = (p128.C7465) r3
            if (r3 != 0) goto L23
            goto L3c
        L23:
            android.view.View r3 = r3.f20213
            if (r3 != r5) goto L28
            goto L2c
        L28:
            int r2 = r2 + 1
            goto L18
        L2b:
            r2 = -1
        L2c:
            if (r2 < 0) goto L3c
            if (r6 == 0) goto L33
            java.util.ArrayList r4 = r4.f20257
            goto L35
        L33:
            java.util.ArrayList r4 = r4.f20258
        L35:
            java.lang.Object r4 = r4.get(r2)
            飘花落叶言子兰世哲楪苏.飘花落叶言子楪兰世苏哲 r4 = (p128.C7465) r4
            return r4
        L3c:
            r4 = 0
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: p128.AbstractC7479.m12687(android.view.View, boolean):飘花落叶言子兰世哲楪苏.飘花落叶言子楪兰世苏哲");
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
    public final void m12688(ViewGroup viewGroup, boolean z) {
        m12689(z);
        ArrayList arrayList = this.f20266;
        int size = arrayList.size();
        ArrayList arrayList2 = this.f20270;
        if (size <= 0 && arrayList2.size() <= 0) {
            m12681(viewGroup, z);
            return;
        }
        for (int i = 0; i < arrayList.size(); i++) {
            View viewFindViewById = viewGroup.findViewById(((Integer) arrayList.get(i)).intValue());
            if (viewFindViewById != null) {
                C7465 c7465 = new C7465(viewFindViewById);
                if (z) {
                    mo12635(c7465);
                } else {
                    mo12636(c7465);
                }
                c7465.f20212.add(this);
                mo12656(c7465);
                if (z) {
                    m12676(this.f20271, viewFindViewById, c7465);
                } else {
                    m12676(this.f20268, viewFindViewById, c7465);
                }
            }
        }
        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
            View view = (View) arrayList2.get(i2);
            C7465 c74652 = new C7465(view);
            if (z) {
                mo12635(c74652);
            } else {
                mo12636(c74652);
            }
            c74652.f20212.add(this);
            mo12656(c74652);
            if (z) {
                m12676(this.f20271, view, c74652);
            } else {
                m12676(this.f20268, view, c74652);
            }
        }
    }

    @Override // 
    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰哲世 */
    public AbstractC7479 clone() {
        try {
            AbstractC7479 abstractC7479 = (AbstractC7479) super.clone();
            abstractC7479.f20260 = new ArrayList();
            abstractC7479.f20271 = new C0325(23);
            abstractC7479.f20268 = new C0325(23);
            abstractC7479.f20258 = null;
            abstractC7479.f20257 = null;
            abstractC7479.f20262 = this;
            abstractC7479.f20261 = null;
            return abstractC7479;
        } catch (CloneNotSupportedException e) {
            C5880.m11235(e);
            return null;
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲世兰, reason: contains not printable characters */
    public final void m12689(boolean z) {
        if (z) {
            ((C0257) this.f20271.f1095).clear();
            ((SparseArray) this.f20271.f1096).clear();
            ((C0263) this.f20271.f1094).m826();
        } else {
            ((C0257) this.f20268.f1095).clear();
            ((SparseArray) this.f20268.f1096).clear();
            ((C0263) this.f20268.f1094).m826();
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子世苏哲兰楪 */
    public void mo12652() {
    }

    /* JADX INFO: renamed from: 飘花落叶言子世苏楪哲兰 */
    public void mo12655(AbstractC3932 abstractC3932) {
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲 */
    public void mo12656(C7465 c7465) {
    }
}
