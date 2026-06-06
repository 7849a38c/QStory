package p367;

import kotlin.jvm.internal.AbstractC4394;
import org.luckypray.dexkit.exceptions.NoResultException;

/* JADX INFO: renamed from: 飘花落叶言苏子兰楪世哲.飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C8948 implements InterfaceC8952 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final NoResultException f25158;

    public /* synthetic */ C8948() {
        this(new NoResultException("No result found for query"));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C8948) && AbstractC4394.m8917(this.f25158, ((C8948) obj).f25158);
    }

    public final int hashCode() {
        return this.f25158.hashCode();
    }

    public final String toString() {
        return "NoResult(exception=" + this.f25158 + ")";
    }

    public C8948(NoResultException noResultException) {
        this.f25158 = noResultException;
    }
}
