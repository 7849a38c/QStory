package io.modelcontextprotocol.kotlin.sdk.shared;

import androidx.window.area.C2558;
import kotlin.AbstractC5186;
import kotlin.C5175;
import kotlin.InterfaceC5183;
import kotlin.reflect.jvm.internal.impl.descriptors.C4484;
import kotlin.text.AbstractC5143;
import kotlin.time.AbstractC5159;
import kotlin.time.C5156;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.C5437;
import p056.AbstractC6599;
import p088.AbstractC7155;
import p230.C8044;
import p249.InterfaceC8155;
import p305.C8628;
import p400.AbstractC9151;
import p400.InterfaceC9153;

/* JADX INFO: renamed from: io.modelcontextprotocol.kotlin.sdk.shared.飘花落叶言子楪苏哲世兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC4310 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public static final C5437 f12884;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public static final long f12885;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public static final InterfaceC5183 f12886;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static final InterfaceC8155 f12887;

    static {
        InterfaceC8155 c8044;
        String name = AbstractC6599.class.getName();
        if (AbstractC5143.m10171(name, "Kt$", false)) {
            name = AbstractC5143.m10138(name, "Kt$");
        } else if (AbstractC5143.m10171(name, "$", false)) {
            name = AbstractC5143.m10138(name, "$");
        }
        if (System.getProperty("kotlin-logging-to-android-native") != null) {
            c8044 = new C4484(name, 5);
        } else {
            InterfaceC9153 interfaceC9153M14709 = AbstractC9151.m14709(name);
            interfaceC9153M14709.getClass();
            c8044 = new C8044(interfaceC9153M14709, 2);
        }
        f12887 = c8044;
        f12886 = AbstractC5186.m10210(new C2558(15));
        C8628 c8628 = C5156.f14712;
        f12885 = AbstractC5159.m10202(60000, DurationUnit.MILLISECONDS);
        C5437 c5437 = new C5437(null);
        C5175 c5175 = C5175.f14739;
        c5437.m10585(c5175);
        c5437.m10585(c5175);
        f12884 = c5437;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static final AbstractC7155 m8753() {
        return (AbstractC7155) f12886.getValue();
    }
}
