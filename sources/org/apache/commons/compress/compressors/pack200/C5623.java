package org.apache.commons.compress.compressors.pack200;

import java.io.FilterOutputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.nio.file.attribute.FileAttribute;

/* JADX INFO: renamed from: org.apache.commons.compress.compressors.pack200.飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C5623 extends AbstractC5624 {
    public C5623() throws IOException {
        super(null);
        Path pathCreateTempFile = Files.createTempFile("commons-compress", "packtemp", new FileAttribute[0]);
        pathCreateTempFile.toFile().deleteOnExit();
        ((FilterOutputStream) this).out = Files.newOutputStream(pathCreateTempFile, new OpenOption[0]);
    }
}
