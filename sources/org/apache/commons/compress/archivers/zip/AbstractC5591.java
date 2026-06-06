package org.apache.commons.compress.archivers.zip;

import java.io.FilterOutputStream;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;

/* JADX INFO: renamed from: org.apache.commons.compress.archivers.zip.飘花落叶言子世苏哲楪兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC5591 extends FilterOutputStream {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public static final byte[] f15381;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public static final byte[] f15382;

    static {
        Charset charset = StandardCharsets.UTF_8;
        ZipLong.getBytes(1L);
        ZipLong.LFH_SIG.getBytes();
        ZipLong.DD_SIG.getBytes();
        f15382 = ZipLong.CFH_SIG.getBytes();
        f15381 = ZipLong.getBytes(101010256L);
        ZipLong.getBytes(101075792L);
        ZipLong.getBytes(117853008L);
    }
}
