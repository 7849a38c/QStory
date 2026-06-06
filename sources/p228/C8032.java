package p228;

import android.net.Uri;
import android.text.TextUtils;
import java.net.URL;
import java.security.MessageDigest;
import p222.AbstractC7984;
import p286.InterfaceC8389;
import top.suzhelan.qstory.hook.item.C5880;

/* JADX INFO: renamed from: 飘花落叶言楪世子哲兰苏.飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C8032 implements InterfaceC8389 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public URL f22190;

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public String f22191;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final String f22192;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final URL f22193;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final InterfaceC8036 f22194;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
    public int f22195;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
    public volatile byte[] f22196;

    public C8032(String str) {
        C8035 c8035 = InterfaceC8036.f22204;
        this.f22193 = null;
        if (TextUtils.isEmpty(str)) {
            C5880.m11230("Must not be null or empty");
            throw null;
        }
        this.f22192 = str;
        AbstractC7984.m13429(c8035, "Argument must not be null");
        this.f22194 = c8035;
    }

    @Override // p286.InterfaceC8389
    public final boolean equals(Object obj) {
        if (obj instanceof C8032) {
            C8032 c8032 = (C8032) obj;
            if (m13481().equals(c8032.m13481()) && this.f22194.equals(c8032.f22194)) {
                return true;
            }
        }
        return false;
    }

    @Override // p286.InterfaceC8389
    public final int hashCode() {
        if (this.f22195 == 0) {
            int iHashCode = m13481().hashCode();
            this.f22195 = iHashCode;
            this.f22195 = this.f22194.hashCode() + (iHashCode * 31);
        }
        return this.f22195;
    }

    public final String toString() {
        return m13481();
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final URL m13480() {
        if (this.f22190 == null) {
            if (TextUtils.isEmpty(this.f22191)) {
                String string = this.f22192;
                if (TextUtils.isEmpty(string)) {
                    URL url = this.f22193;
                    AbstractC7984.m13429(url, "Argument must not be null");
                    string = url.toString();
                }
                this.f22191 = Uri.encode(string, "@#&=*+-_.,:!?()/~'%;$[]");
            }
            this.f22190 = new URL(this.f22191);
        }
        return this.f22190;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final String m13481() {
        String str = this.f22192;
        if (str != null) {
            return str;
        }
        URL url = this.f22193;
        AbstractC7984.m13429(url, "Argument must not be null");
        return url.toString();
    }

    @Override // p286.InterfaceC8389
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public final void mo6410(MessageDigest messageDigest) {
        if (this.f22196 == null) {
            this.f22196 = m13481().getBytes(InterfaceC8389.f23269);
        }
        messageDigest.update(this.f22196);
    }

    public C8032(URL url) {
        C8035 c8035 = InterfaceC8036.f22204;
        AbstractC7984.m13429(url, "Argument must not be null");
        this.f22193 = url;
        this.f22192 = null;
        AbstractC7984.m13429(c8035, "Argument must not be null");
        this.f22194 = c8035;
    }
}
