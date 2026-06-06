package io.ktor.util.debug;

import androidx.window.area.C2558;
import java.lang.management.ManagementFactory;
import kotlin.AbstractC5186;
import kotlin.InterfaceC5183;
import kotlin.text.AbstractC5143;

/* JADX INFO: renamed from: io.ktor.util.debug.飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC4186 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static final InterfaceC5183 f12651 = AbstractC5186.m10210(new C2558(7));

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public static final boolean m8563() {
        try {
            return AbstractC5143.m10171(ManagementFactory.getRuntimeMXBean().getInputArguments().toString(), "jdwp", false);
        } catch (Throwable unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static boolean m8564() {
        return ((Boolean) f12651.getValue()).booleanValue();
    }
}
