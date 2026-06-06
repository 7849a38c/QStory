package io.ktor.server.engine;

import java.io.File;
import java.io.FileNotFoundException;
import p075.C6957;
import p092.AbstractC7195;

/* JADX INFO: renamed from: io.ktor.server.engine.飘花落叶言子楪兰世哲苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC4094 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static final String f12435;

    static {
        C6957 c6957 = AbstractC7195.f19215;
        File file = new File(".");
        c6957.getClass();
        if (!file.exists()) {
            throw new FileNotFoundException(file.getAbsolutePath());
        }
        File canonicalFile = file.getCanonicalFile();
        canonicalFile.getClass();
        String string = canonicalFile.toString();
        string.getClass();
        f12435 = string;
    }
}
