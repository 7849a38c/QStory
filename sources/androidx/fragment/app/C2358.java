package androidx.fragment.app;

import android.view.View;
import androidx.appcompat.app.RunnableC0099;
import androidx.collection.C0276;
import androidx.core.os.InterfaceC2170;
import androidx.core.view.C2225;
import androidx.core.view.C2238;
import androidx.core.view.InterfaceC2205;
import com.bumptech.glide.AbstractC3054;
import com.bumptech.glide.AbstractC3056;
import com.bumptech.glide.C3058;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.internal.InterfaceC3151;
import com.google.android.material.textfield.C3185;
import com.google.gson.internal.InterfaceC3237;
import com.kongzue.dialogx.interfaces.InterfaceC3742;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.List;
import lin.xposed.hook.javaplugin.view.PluginItemView;
import p010.AbstractC6151;
import p010.InterfaceC6156;
import p026.InterfaceC6290;
import p151.C7580;
import p151.C7582;
import p164.C7660;
import p175.AbstractC7734;
import p222.InterfaceC7982;
import p257.C8201;
import p269.AbstractC8264;
import p305.InterfaceC8650;
import p320.C8705;
import p320.C8707;
import p320.C8709;
import p352.InterfaceC8876;

/* JADX INFO: renamed from: androidx.fragment.app.飘花落叶言子苏楪兰哲世, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C2358 implements InterfaceC2170, InterfaceC7982, InterfaceC8650, InterfaceC3151, InterfaceC3237, InterfaceC3742, InterfaceC6290, InterfaceC2205, InterfaceC8876, InterfaceC6156 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final /* synthetic */ Object f6985;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ int f6986;

    public /* synthetic */ C2358(Object obj, int i) {
        this.f6986 = i;
        this.f6985 = obj;
    }

    @Override // p222.InterfaceC7982
    public Object get() {
        return new C3058();
    }

    @Override // androidx.core.os.InterfaceC2170
    public void onCancel() {
        ((C2357) this.f6985).m4471();
    }

    @Override // com.google.gson.internal.InterfaceC3237
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public Object mo4472() {
        Constructor constructor = (Constructor) this.f6985;
        try {
            return constructor.newInstance(null);
        } catch (IllegalAccessException e) {
            AbstractC7734 abstractC7734 = AbstractC8264.f22883;
            C0276.m847("Unexpected IllegalAccessException occurred (Gson 2.13.1). Certain ReflectionAccessFilter features require Java >= 9 to work correctly. If you are not using ReflectionAccessFilter, report this to the Gson maintainers.", e);
            return null;
        } catch (InstantiationException e2) {
            throw new RuntimeException("Failed to invoke constructor '" + AbstractC8264.m13816(constructor) + "' with no args", e2);
        } catch (InvocationTargetException e3) {
            C0276.m847("Failed to invoke constructor '" + AbstractC8264.m13816(constructor) + "' with no args", e3.getCause());
            return null;
        }
    }

    @Override // com.google.android.material.internal.InterfaceC3151
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public void mo4473() {
        CheckableImageButton checkableImageButton = ((C3185) this.f6985).f10718;
        AbstractC3054.m6578(checkableImageButton, checkableImageButton.getContentDescription());
    }

    @Override // p352.InterfaceC8876
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public void mo4474(List list) {
        int i = this.f6986;
        Object obj = this.f6985;
        switch (i) {
            case 23:
                C8709 c8709 = (C8709) obj;
                c8709.f24573.m14638(list, AbstractC3056.m6668(-3540414342927503027L));
                AbstractC6151.m11561(AbstractC3056.m6668(-3540414269913058995L) + list.size() + AbstractC3056.m6668(-3540414248438222515L));
                c8709.f24572.execute(new RunnableC0099(c8709, 24, list));
                break;
            case 24:
                C8707 c8707 = (C8707) obj;
                c8707.f24567.m14638(list, AbstractC3056.m6668(-3540414342927503027L));
                AbstractC6151.m11561(AbstractC3056.m6668(-3540414269913058995L) + list.size() + AbstractC3056.m6668(-3540414248438222515L));
                new Thread(new RunnableC0099(c8707, 25, list)).start();
                break;
            default:
                C8705 c8705 = (C8705) obj;
                c8705.f24563.m14638(list, AbstractC3056.m6668(-3540414342927503027L));
                AbstractC6151.m11561(AbstractC3056.m6668(-3540414269913058995L) + list.size() + AbstractC3056.m6668(-3540414248438222515L));
                new Thread(new RunnableC0099(c8705, 26, list)).start();
                break;
        }
    }

    @Override // com.kongzue.dialogx.interfaces.InterfaceC3742
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public boolean mo4475(CharSequence charSequence, Object obj, int i) {
        return ((PluginItemView) this.f6985).lambda$onLongClick$11((C8201) obj, charSequence, i);
    }

    /* JADX WARN: Removed duplicated region for block: B:179:0x05df  */
    @Override // p026.InterfaceC6290
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void mo1469(de.robv.android.xposed.XC_MethodHook.MethodHookParam r27) throws java.lang.IllegalAccessException, java.lang.ClassNotFoundException, java.lang.reflect.InvocationTargetException {
        /*
            Method dump skipped, instruction units count: 2348
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.C2358.mo1469(de.robv.android.xposed.XC_MethodHook$MethodHookParam):void");
    }

    @Override // androidx.core.view.InterfaceC2205
    /* JADX INFO: renamed from: 飘花落叶言子苏哲楪兰世 */
    public C2225 mo302(View view, C2225 c2225) {
        C7580 c7580 = (C7580) this.f6985;
        ArrayList arrayList = c7580.f20555;
        C2238 c2238 = c2225.f6520;
        C7660 c7660M12898 = C7660.m12898(c2238.mo4042(519), c2238.mo4042(64));
        C7660 c7660M128982 = C7660.m12898(c2238.mo4043(519), c2238.mo4043(64));
        if (!c7660M12898.equals(c7580.f20554) || !c7660M128982.equals(c7580.f20553)) {
            c7580.f20554 = c7660M12898;
            c7580.f20553 = c7660M128982;
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                C7582 c7582 = (C7582) arrayList.get(size);
                c7582.f20562 = c7660M12898;
                c7582.f20561 = c7660M128982;
                c7582.m12774();
            }
        }
        return c2225;
    }
}
