package p128;

import android.view.ViewGroup;
import androidx.collection.C0257;
import com.alibaba.fastjson2.C2941;
import com.davemorrissey.labs.subscaleview.R;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: renamed from: 飘花落叶言子兰世哲楪苏.飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC7475 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static final C7463 f20239 = new C7463();

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public static final ThreadLocal f20238 = new ThreadLocal();

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public static final ArrayList f20237 = new ArrayList();

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public static C0257 m12668() {
        C0257 c0257;
        ThreadLocal threadLocal = f20238;
        WeakReference weakReference = (WeakReference) threadLocal.get();
        if (weakReference != null && (c0257 = (C0257) weakReference.get()) != null) {
            return c0257;
        }
        C0257 c02572 = new C0257(0);
        threadLocal.set(new WeakReference(c02572));
        return c02572;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static void m12669(ViewGroup viewGroup, AbstractC7479 abstractC7479) {
        ArrayList arrayList = f20237;
        if (arrayList.contains(viewGroup) || !viewGroup.isLaidOut()) {
            return;
        }
        arrayList.add(viewGroup);
        if (abstractC7479 == null) {
            abstractC7479 = f20239;
        }
        AbstractC7479 abstractC7479Clone = abstractC7479.clone();
        ArrayList arrayList2 = (ArrayList) m12668().get(viewGroup);
        if (arrayList2 != null && arrayList2.size() > 0) {
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                ((AbstractC7479) it.next()).mo12650(viewGroup);
            }
        }
        abstractC7479Clone.m12688(viewGroup, true);
        if (viewGroup.getTag(R.id.transition_current_scene) != null) {
            C2941.m6336();
            return;
        }
        viewGroup.setTag(R.id.transition_current_scene, null);
        ViewTreeObserverOnPreDrawListenerC7474 viewTreeObserverOnPreDrawListenerC7474 = new ViewTreeObserverOnPreDrawListenerC7474();
        viewTreeObserverOnPreDrawListenerC7474.f20236 = abstractC7479Clone;
        viewTreeObserverOnPreDrawListenerC7474.f20235 = viewGroup;
        viewGroup.addOnAttachStateChangeListener(viewTreeObserverOnPreDrawListenerC7474);
        viewGroup.getViewTreeObserver().addOnPreDrawListener(viewTreeObserverOnPreDrawListenerC7474);
    }
}
