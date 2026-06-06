package org.apache.commons.compress.archivers.zip;

import java.io.Serializable;
import java.nio.file.Path;
import java.util.Comparator;
import p361.AbstractC8927;
import p377.AbstractC8977;

/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
final class ZipSplitReadOnlySeekableByteChannel$ZipSplitSegmentComparator implements Comparator<Path>, Serializable {
    private static final long serialVersionUID = 20200123;

    private ZipSplitReadOnlySeekableByteChannel$ZipSplitSegmentComparator() {
    }

    @Override // java.util.Comparator
    public int compare(Path path, Path path2) {
        String strM14533 = AbstractC8927.m14533(path);
        String strM14567 = strM14533 != null ? AbstractC8977.m14567(strM14533) : null;
        String strM145332 = AbstractC8927.m14533(path2);
        String strM145672 = strM145332 != null ? AbstractC8977.m14567(strM145332) : null;
        if (!strM14567.startsWith("z")) {
            return -1;
        }
        if (strM145672.startsWith("z")) {
            return Integer.valueOf(Integer.parseInt(strM14567.substring(1))).compareTo(Integer.valueOf(Integer.parseInt(strM145672.substring(1))));
        }
        return 1;
    }
}
