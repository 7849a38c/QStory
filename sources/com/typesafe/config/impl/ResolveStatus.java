package com.typesafe.config.impl;

import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
enum ResolveStatus {
    UNRESOLVED,
    RESOLVED;

    public static final ResolveStatus fromBoolean(boolean z) {
        return z ? RESOLVED : UNRESOLVED;
    }

    public static final ResolveStatus fromValues(Collection<? extends AbstractC3842> collection) {
        Iterator<? extends AbstractC3842> it = collection.iterator();
        while (it.hasNext()) {
            ResolveStatus resolveStatus = it.next().resolveStatus();
            ResolveStatus resolveStatus2 = UNRESOLVED;
            if (resolveStatus == resolveStatus2) {
                return resolveStatus2;
            }
        }
        return RESOLVED;
    }
}
