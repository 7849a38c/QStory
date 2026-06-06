package kotlin.reflect.jvm.internal.impl.utils;

/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public class WrappedValues$WrappedProcessCanceledException extends RuntimeException {
    public WrappedValues$WrappedProcessCanceledException(Throwable th) {
        super("Rethrow stored exception", th);
    }
}
