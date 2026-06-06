package p056;

import androidx.activity.AbstractC0053;
import kotlin.jvm.internal.AbstractC4394;
import kotlin.text.AbstractC5138;
import p087.AbstractC7140;
import p089.InterfaceC7177;
import top.suzhelan.qstory.hook.item.C5880;

/* JADX INFO: renamed from: 飘花落叶言世子楪兰苏哲.飘花落叶言楪兰子苏世哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC7177
public final class C6767 {
    public static final C6763 Companion = new C6763();

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final String f18211;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final String f18212;

    public /* synthetic */ C6767(int i, String str, String str2) {
        if (3 != (i & 3)) {
            AbstractC7140.m12394(i, 3, C6764.f18209.getDescriptor());
            throw null;
        }
        this.f18212 = str;
        this.f18211 = str2;
        if (AbstractC5138.m10125(str, "file://", false)) {
            return;
        }
        C5880.m11230("'uri' param must start with 'file://'");
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6767)) {
            return false;
        }
        C6767 c6767 = (C6767) obj;
        return AbstractC4394.m8917(this.f18212, c6767.f18212) && AbstractC4394.m8917(this.f18211, c6767.f18211);
    }

    public final int hashCode() {
        int iHashCode = this.f18212.hashCode() * 31;
        String str = this.f18211;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Root(uri=");
        sb.append(this.f18212);
        sb.append(", name=");
        return AbstractC0053.m155(sb, this.f18211, ')');
    }
}
