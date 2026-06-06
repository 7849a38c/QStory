package p048;

import androidx.compose.foundation.draganddrop.AbstractC0455;
import java.util.Iterator;
import kotlin.jvm.internal.AbstractC4394;
import p054.InterfaceC6563;

/* JADX INFO: renamed from: 飘花落叶言世子兰楪苏哲.飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C6512 implements InterfaceC6509, Iterable, InterfaceC6563 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final char f17822;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public final int f17823 = 1;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final char f17824;

    static {
        new C6512((char) 1, (char) 0);
    }

    public C6512(char c, char c2) {
        this.f17824 = c;
        this.f17822 = (char) AbstractC0455.m1155(c, c2, 1);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C6512)) {
            return false;
        }
        char c = this.f17824;
        char c2 = this.f17822;
        if (AbstractC4394.m8915(c, c2) > 0) {
            C6512 c6512 = (C6512) obj;
            if (AbstractC4394.m8915(c6512.f17824, c6512.f17822) > 0) {
                return true;
            }
        }
        C6512 c65122 = (C6512) obj;
        return c == c65122.f17824 && c2 == c65122.f17822;
    }

    public final int hashCode() {
        char c = this.f17824;
        char c2 = this.f17822;
        if (AbstractC4394.m8915(c, c2) > 0) {
            return -1;
        }
        return (c * 31) + c2;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new C6513(this.f17824, this.f17822, this.f17823);
    }

    public final String toString() {
        return this.f17824 + ".." + this.f17822;
    }
}
