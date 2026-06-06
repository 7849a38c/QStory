package kotlin.reflect.jvm.internal.impl.km;

import androidx.activity.AbstractC0053;
import kotlin.jvm.internal.AbstractC4394;
import p000.AbstractC6084;

/* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.km.飘花落叶言子世楪苏兰哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C4531 extends AbstractC6084 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final String f13197;

    public C4531(String str) {
        str.getClass();
        this.f13197 = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C4531) && AbstractC4394.m8917(this.f13197, ((C4531) obj).f13197);
    }

    public final int hashCode() {
        return this.f13197.hashCode();
    }

    public final String toString() {
        return AbstractC0053.m155(new StringBuilder("TypeAlias(name="), this.f13197, ')');
    }
}
