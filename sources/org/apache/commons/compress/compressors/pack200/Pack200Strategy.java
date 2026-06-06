package org.apache.commons.compress.compressors.pack200;

import java.io.ByteArrayOutputStream;

/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public enum Pack200Strategy {
    IN_MEMORY { // from class: org.apache.commons.compress.compressors.pack200.Pack200Strategy.1
        @Override // org.apache.commons.compress.compressors.pack200.Pack200Strategy
        public AbstractC5624 newStreamBridge() {
            return new C5623(new ByteArrayOutputStream());
        }
    },
    TEMP_FILE { // from class: org.apache.commons.compress.compressors.pack200.Pack200Strategy.2
        @Override // org.apache.commons.compress.compressors.pack200.Pack200Strategy
        public AbstractC5624 newStreamBridge() {
            return new C5623();
        }
    };

    public abstract AbstractC5624 newStreamBridge();
}
