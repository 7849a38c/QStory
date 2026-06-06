package p106;

import android.view.KeyEvent;
import kotlin.jvm.internal.AbstractC4394;

/* JADX INFO: renamed from: 飘花落叶言子世兰哲楪苏.飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C7306 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final KeyEvent f19457;

    public final boolean equals(Object obj) {
        if (obj instanceof C7306) {
            return AbstractC4394.m8917(this.f19457, ((C7306) obj).f19457);
        }
        return false;
    }

    public final int hashCode() {
        return this.f19457.hashCode();
    }

    public final String toString() {
        return "KeyEvent(nativeKeyEvent=" + this.f19457 + ')';
    }
}
