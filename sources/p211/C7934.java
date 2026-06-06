package p211;

import android.content.res.Resources;
import androidx.activity.AbstractC0053;
import kotlin.jvm.internal.AbstractC4394;

/* JADX INFO: renamed from: 飘花落叶言子苏楪兰世哲.飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C7934 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final int f21973;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final Resources.Theme f21974;

    public C7934(Resources.Theme theme, int i) {
        this.f21974 = theme;
        this.f21973 = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7934)) {
            return false;
        }
        C7934 c7934 = (C7934) obj;
        return AbstractC4394.m8917(this.f21974, c7934.f21974) && this.f21973 == c7934.f21973;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f21973) + (this.f21974.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Key(theme=");
        sb.append(this.f21974);
        sb.append(", id=");
        return AbstractC0053.m154(sb, this.f21973, ')');
    }
}
