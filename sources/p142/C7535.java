package p142;

import android.os.Bundle;
import androidx.appcompat.app.C0105;
import androidx.lifecycle.C2406;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import kotlin.jvm.internal.AbstractC4394;
import p130.C7498;
import p253.AbstractC8186;
import top.suzhelan.qstory.hook.item.C5880;

/* JADX INFO: renamed from: 飘花落叶言子兰楪哲苏世.飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C7535 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public C0105 f20424;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final C7498 f20425;

    public C7535(C7498 c7498) {
        this.f20425 = c7498;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final void m12732() {
        if (!this.f20425.f20370) {
            C5880.m11233("Can not perform this action after onSaveInstanceState");
            return;
        }
        C0105 c0105 = this.f20424;
        if (c0105 == null) {
            c0105 = new C0105(this);
        }
        this.f20424 = c0105;
        try {
            C2406.class.getDeclaredConstructor(null);
            C0105 c01052 = this.f20424;
            if (c01052 != null) {
                ((LinkedHashSet) c01052.f289).add(C2406.class.getName());
            }
        } catch (NoSuchMethodException e) {
            throw new IllegalArgumentException("Class " + C2406.class.getSimpleName() + " must have default constructor in order to be automatically recreated", e);
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final void m12733(String str, InterfaceC7536 interfaceC7536) {
        interfaceC7536.getClass();
        C7498 c7498 = this.f20425;
        synchronized (c7498.f20367) {
            if (c7498.f20366.containsKey(str)) {
                throw new IllegalArgumentException("SavedStateProvider with the given key is already registered");
            }
            c7498.f20366.put(str, interfaceC7536);
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final InterfaceC7536 m12734(String str) {
        InterfaceC7536 interfaceC7536;
        C7498 c7498 = this.f20425;
        synchronized (c7498.f20367) {
            Iterator it = c7498.f20366.entrySet().iterator();
            do {
                interfaceC7536 = null;
                if (!it.hasNext()) {
                    break;
                }
                Map.Entry entry = (Map.Entry) it.next();
                String str2 = (String) entry.getKey();
                InterfaceC7536 interfaceC75362 = (InterfaceC7536) entry.getValue();
                if (AbstractC4394.m8917(str2, str)) {
                    interfaceC7536 = interfaceC75362;
                }
            } while (interfaceC7536 == null);
        }
        return interfaceC7536;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final Bundle m12735(String str) {
        C7498 c7498 = this.f20425;
        if (!c7498.f20371) {
            C5880.m11233("You can 'consumeRestoredStateForKey' only after the corresponding component has moved to the 'CREATED' state");
            return null;
        }
        Bundle bundle = c7498.f20364;
        if (bundle == null) {
            return null;
        }
        Bundle bundleM13675 = bundle.containsKey(str) ? AbstractC8186.m13675(str, bundle) : null;
        bundle.remove(str);
        if (bundle.isEmpty()) {
            c7498.f20364 = null;
        }
        return bundleM13675;
    }
}
