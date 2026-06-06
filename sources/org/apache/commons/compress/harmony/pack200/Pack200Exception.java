package org.apache.commons.compress.harmony.pack200;

import org.apache.commons.compress.CompressException;

/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public class Pack200Exception extends CompressException {
    private static final long serialVersionUID = 5168177401552611803L;

    public Pack200Exception(String str) {
        super(str);
    }

    public Pack200Exception(String str, Throwable th) {
        super(str, th);
    }
}
