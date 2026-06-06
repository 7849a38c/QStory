package p194;

import java.util.Locale;
import kotlin.jvm.internal.AbstractC4394;

/* JADX INFO: renamed from: 飘花落叶言子苏世哲兰楪.飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C7828 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final Locale f21376;

    public C7828(Locale locale) {
        this.f21376 = locale;
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof C7828)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        return AbstractC4394.m8917(this.f21376.toLanguageTag(), ((C7828) obj).f21376.toLanguageTag());
    }

    public final int hashCode() {
        return this.f21376.toLanguageTag().hashCode();
    }

    public final String toString() {
        return this.f21376.toLanguageTag();
    }
}
