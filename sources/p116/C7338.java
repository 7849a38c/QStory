package p116;

import android.os.Bundle;
import androidx.compose.runtime.AbstractC1347;
import androidx.compose.runtime.InterfaceC1395;
import androidx.compose.ui.node.AbstractC1785;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.C5175;
import kotlin.Pair;
import kotlin.collections.AbstractC4338;
import kotlin.collections.AbstractC4344;
import kotlin.jvm.internal.AbstractC4394;
import p000.AbstractC6084;
import p052.InterfaceC6539;
import p112.C7322;
import p119.C7372;
import p119.C7377;
import p142.C7534;
import p142.C7538;
import p142.InterfaceC7533;
import p145.C7556;
import p147.C7567;
import p208.C7910;
import p217.AbstractC7964;
import p257.C8208;
import p341.C8812;
import p385.C9085;
import top.suzhelan.plugin.sdk.online.entity.Message;
import top.suzhelan.qstory.hook.item.C5880;

/* JADX INFO: renamed from: 飘花落叶言子世哲苏兰楪.飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C7338 implements InterfaceC6539 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final /* synthetic */ Object f19566;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ int f19567;

    public /* synthetic */ C7338(Object obj, int i) {
        this.f19567 = i;
        this.f19566 = obj;
    }

    @Override // p052.InterfaceC6539
    public final Object invoke() {
        Pair[] pairArr;
        int i = this.f19567;
        C5175 c5175 = C5175.f14739;
        boolean z = false;
        z = false;
        Object obj = this.f19566;
        switch (i) {
            case 0:
                C7337 c7337 = (C7337) obj;
                InterfaceC7342 interfaceC7342 = c7337.f19565;
                Object obj2 = c7337.f19560;
                if (obj2 != null) {
                    return interfaceC7342.mo3751(c7337, obj2);
                }
                C5880.m11230("Value should be initialized");
                return null;
            case 1:
                C7534 c7534 = ((C7345) obj).f19580;
                if (c7534 == null) {
                    return null;
                }
                Map mapM8781 = AbstractC4338.m8781();
                if (mapM8781.isEmpty()) {
                    pairArr = new Pair[0];
                } else {
                    ArrayList arrayList = new ArrayList(mapM8781.size());
                    for (Map.Entry entry : mapM8781.entrySet()) {
                        arrayList.add(new Pair((String) entry.getKey(), entry.getValue()));
                    }
                    pairArr = (Pair[]) arrayList.toArray(new Pair[0]);
                }
                Bundle bundleM11400 = AbstractC6084.m11400((Pair[]) Arrays.copyOf(pairArr, pairArr.length));
                c7534.m12729(bundleM11400);
                if (bundleM11400.isEmpty()) {
                    return null;
                }
                return bundleM11400;
            case 2:
                C7377 c7377 = (C7377) obj;
                c7377.f20009 = null;
                AbstractC1785.m3344(c7377);
                AbstractC1785.m3340(c7377);
                AbstractC1785.m3341(c7377);
                return Boolean.TRUE;
            case 3:
                C7372 c7372 = (C7372) obj;
                c7372.f19985 = null;
                AbstractC1785.m3344(c7372);
                AbstractC1785.m3340(c7372);
                AbstractC1785.m3341(c7372);
                return Boolean.TRUE;
            case 4:
                InterfaceC7533 interfaceC7533 = (InterfaceC7533) obj;
                interfaceC7533.getLifecycle().mo4493(new C7538(interfaceC7533, z ? 1 : 0));
                return c5175;
            case 5:
                ClassLoader classLoader = ((C7556) obj).f20473;
                Class<?> clsLoadClass = classLoader.loadClass("androidx.window.extensions.WindowExtensionsProvider");
                clsLoadClass.getClass();
                Method declaredMethod = clsLoadClass.getDeclaredMethod("getWindowExtensions", null);
                Class<?> clsLoadClass2 = classLoader.loadClass("androidx.window.extensions.WindowExtensions");
                clsLoadClass2.getClass();
                declaredMethod.getClass();
                if (declaredMethod.getReturnType().equals(clsLoadClass2) && Modifier.isPublic(declaredMethod.getModifiers())) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 6:
                C7567 c7567 = (C7567) obj;
                return BigInteger.valueOf(c7567.f20500).shiftLeft(32).or(BigInteger.valueOf(c7567.f20498)).shiftLeft(32).or(BigInteger.valueOf(c7567.f20499));
            case 7:
                C7910 c7910 = (C7910) obj;
                InterfaceC1395 interfaceC1395 = c7910.f21932;
                if (((C7322) ((AbstractC1347) interfaceC1395).getValue()).f19531 == 9205357640488583168L || C7322.m12487(((C7322) ((AbstractC1347) interfaceC1395).getValue()).f19531)) {
                    return null;
                }
                return c7910.f21933.mo2858(((C7322) ((AbstractC1347) interfaceC1395).getValue()).f19531);
            default:
                C9085 c9085 = (C9085) obj;
                C8812 c8812 = c9085.f25388;
                if (c8812 == null) {
                    AbstractC4394.m8918("adapter");
                    throw null;
                }
                List list = c8812.f22043;
                ArrayList arrayList2 = new ArrayList(AbstractC4344.m8832(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList2.add(Message.m11147((Message) it.next()));
                }
                C8812 c88122 = c9085.f25388;
                if (c88122 == null) {
                    AbstractC4394.m8918("adapter");
                    throw null;
                }
                AbstractC7964.m13418(c88122, arrayList2);
                C8208.m13719("已标记全部为已读");
                return c5175;
        }
    }
}
