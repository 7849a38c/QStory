package kotlinx.coroutines.internal;

import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.ServiceConfigurationError;
import kotlin.collections.C4345;
import kotlin.sequences.AbstractC5121;
import kotlin.sequences.C5119;
import p093.C7199;

/* JADX INFO: renamed from: kotlinx.coroutines.internal.飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC5349 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static final List f14920;

    static {
        try {
            Iterator it = Arrays.asList(new C7199()).iterator();
            it.getClass();
            f14920 = AbstractC5121.m10106(new C5119(new C4345(it, 3)));
        } catch (Throwable th) {
            throw new ServiceConfigurationError(th.getMessage(), th);
        }
    }
}
