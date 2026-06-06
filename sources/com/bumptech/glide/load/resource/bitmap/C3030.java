package com.bumptech.glide.load.resource.bitmap;

import com.bumptech.glide.load.ImageHeaderParser$ImageType;
import com.bumptech.glide.load.engine.bitmap_recycle.C2973;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicReference;
import p158.C7623;
import p158.C7627;
import p222.AbstractC7979;
import p222.C7980;
import p286.InterfaceC8390;

/* JADX INFO: renamed from: com.bumptech.glide.load.resource.bitmap.飘花落叶言子楪兰世苏哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C3030 implements InterfaceC8390 {
    @Override // p286.InterfaceC8390
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public final int mo6478(InputStream inputStream, C2973 c2973) throws Throwable {
        int iM12821;
        C7627 c7627 = new C7627(inputStream);
        C7623 c7623M12833 = c7627.m12833("Orientation");
        if (c7623M12833 == null) {
            iM12821 = 1;
        } else {
            try {
                iM12821 = c7623M12833.m12821(c7627.f20720);
            } catch (NumberFormatException unused) {
                iM12821 = 1;
            }
        }
        if (iM12821 == 0) {
            return -1;
        }
        return iM12821;
    }

    @Override // p286.InterfaceC8390
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public final ImageHeaderParser$ImageType mo6479(InputStream inputStream) {
        return ImageHeaderParser$ImageType.UNKNOWN;
    }

    @Override // p286.InterfaceC8390
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final boolean mo6480(InputStream inputStream, C2973 c2973) {
        return false;
    }

    @Override // p286.InterfaceC8390
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final boolean mo6481(ByteBuffer byteBuffer, C2973 c2973) {
        return false;
    }

    @Override // p286.InterfaceC8390
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final int mo6482(ByteBuffer byteBuffer, C2973 c2973) {
        AtomicReference atomicReference = AbstractC7979.f22062;
        return mo6478(new C7980(byteBuffer), c2973);
    }

    @Override // p286.InterfaceC8390
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final ImageHeaderParser$ImageType mo6483(ByteBuffer byteBuffer) {
        return ImageHeaderParser$ImageType.UNKNOWN;
    }
}
