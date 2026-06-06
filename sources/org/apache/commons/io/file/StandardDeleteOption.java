package org.apache.commons.io.file;

import bsh.classpath.C2602;
import java.util.stream.Stream;
import p361.InterfaceC8928;
import p377.AbstractC8982;

/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public enum StandardDeleteOption implements InterfaceC8928 {
    OVERRIDE_READ_ONLY;

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$overrideReadOnly$0(InterfaceC8928 interfaceC8928) {
        return OVERRIDE_READ_ONLY == interfaceC8928;
    }

    public static boolean overrideReadOnly(InterfaceC8928[] interfaceC8928Arr) {
        byte[] bArr = AbstractC8982.f25234;
        if ((interfaceC8928Arr == null ? 0 : interfaceC8928Arr.length) == 0) {
            return false;
        }
        return Stream.of((Object[]) interfaceC8928Arr).anyMatch(new C2602(15));
    }
}
