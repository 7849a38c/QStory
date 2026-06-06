package p142;

import android.os.Bundle;
import androidx.lifecycle.C2386;
import androidx.lifecycle.Lifecycle$State;
import io.ktor.util.C4210;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.AbstractC4338;
import p000.AbstractC6084;
import p130.C7498;
import p253.AbstractC8186;
import top.suzhelan.qstory.hook.item.C5880;

/* JADX INFO: renamed from: 飘花落叶言子兰楪哲苏世.飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C7534 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final C7535 f20422;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final C7498 f20423;

    public C7534(C7498 c7498) {
        this.f20423 = c7498;
        this.f20422 = new C7535(c7498);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final void m12729(Bundle bundle) {
        Pair[] pairArr;
        C7498 c7498 = this.f20423;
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
        Bundle bundle2 = c7498.f20364;
        if (bundle2 != null) {
            bundleM11400.putAll(bundle2);
        }
        synchronized (c7498.f20367) {
            for (Map.Entry entry2 : c7498.f20366.entrySet()) {
                String str = (String) entry2.getKey();
                Bundle bundleMo164 = ((InterfaceC7536) entry2.getValue()).mo164();
                str.getClass();
                bundleMo164.getClass();
                bundleM11400.putBundle(str, bundleMo164);
            }
        }
        if (bundleM11400.isEmpty()) {
            return;
        }
        bundle.putBundle("androidx.lifecycle.BundlableSavedStateRegistry.key", bundleM11400);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final void m12730(Bundle bundle) {
        C7498 c7498 = this.f20423;
        InterfaceC7533 interfaceC7533 = c7498.f20369;
        if (!c7498.f20365) {
            c7498.m12695();
        }
        if (((C2386) interfaceC7533.getLifecycle()).f7018.isAtLeast(Lifecycle$State.STARTED)) {
            C4210.m8625(((C2386) interfaceC7533.getLifecycle()).f7018, "performRestore cannot be called when owner is ");
            return;
        }
        if (c7498.f20371) {
            C5880.m11233("SavedStateRegistry was already restored.");
            return;
        }
        Bundle bundleM13675 = null;
        if (bundle != null && bundle.containsKey("androidx.lifecycle.BundlableSavedStateRegistry.key")) {
            bundleM13675 = AbstractC8186.m13675("androidx.lifecycle.BundlableSavedStateRegistry.key", bundle);
        }
        c7498.f20364 = bundleM13675;
        c7498.f20371 = true;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final void m12731() {
        this.f20423.m12695();
    }
}
