package p153;

import android.net.Uri;

/* JADX INFO: renamed from: 飘花落叶言子哲世楪苏兰.飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C7597 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public final int f20616;

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public final String f20617;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final boolean f20618;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final int f20619;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final int f20620;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final Uri f20621;

    public C7597(String str, String str2) {
        this.f20621 = new Uri.Builder().scheme("systemfont").authority(str).build();
        this.f20620 = 0;
        this.f20619 = 400;
        this.f20618 = false;
        this.f20617 = str2;
        this.f20616 = 0;
    }

    public C7597(Uri uri, int i, int i2, boolean z, String str, int i3) {
        uri.getClass();
        this.f20621 = uri;
        this.f20620 = i;
        this.f20619 = i2;
        this.f20618 = z;
        this.f20617 = str;
        this.f20616 = i3;
    }
}
