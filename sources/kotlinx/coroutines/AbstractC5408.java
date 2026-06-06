package kotlinx.coroutines;

import kotlinx.coroutines.internal.AbstractC5358;
import kotlinx.coroutines.internal.AbstractC5364;
import p093.C7197;
import p095.C7203;

/* JADX INFO: renamed from: kotlinx.coroutines.飘花落叶言子世苏楪兰哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC5408 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static final InterfaceC5405 f15048;

    static {
        String property;
        InterfaceC5405 interfaceC5405;
        int i = AbstractC5358.f14941;
        try {
            property = System.getProperty("kotlinx.coroutines.main.delay");
        } catch (SecurityException unused) {
            property = null;
        }
        if (property != null ? Boolean.parseBoolean(property) : false) {
            C7203 c7203 = AbstractC5394.f15030;
            C7197 c7197 = AbstractC5364.f14960;
            C7197 c71972 = c7197.f19217;
            interfaceC5405 = c7197;
            if (c7197 == null) {
                interfaceC5405 = RunnableC5409.f15050;
            }
        } else {
            interfaceC5405 = RunnableC5409.f15050;
        }
        f15048 = interfaceC5405;
    }
}
