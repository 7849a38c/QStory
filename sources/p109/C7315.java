package p109;

import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import androidx.activity.AbstractC0053;
import androidx.appcompat.app.C0113;
import kotlin.jvm.internal.AbstractC4394;
import org.xmlpull.v1.XmlPullParser;
import p161.AbstractC7637;

/* JADX INFO: renamed from: 飘花落叶言子世兰楪苏哲.飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C7315 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final C0113 f19516;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public int f19517 = 0;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final XmlPullParser f19518;

    public C7315(XmlResourceParser xmlResourceParser) {
        this.f19518 = xmlResourceParser;
        C0113 c0113 = new C0113(22, false);
        c0113.f357 = new float[64];
        this.f19516 = c0113;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7315)) {
            return false;
        }
        C7315 c7315 = (C7315) obj;
        return AbstractC4394.m8917(this.f19518, c7315.f19518) && this.f19517 == c7315.f19517;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f19517) + (this.f19518.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AndroidVectorParser(xmlParser=");
        sb.append(this.f19518);
        sb.append(", config=");
        return AbstractC0053.m154(sb, this.f19517, ')');
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final void m12484(int i) {
        this.f19517 = i | this.f19517;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final float m12485(TypedArray typedArray, String str, int i, float f) {
        if (AbstractC7637.m12858(this.f19518, str)) {
            f = typedArray.getFloat(i, f);
        }
        m12484(typedArray.getChangingConfigurations());
        return f;
    }
}
