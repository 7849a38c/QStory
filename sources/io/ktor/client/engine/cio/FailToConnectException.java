package io.ktor.client.engine.cio;

import kotlin.Metadata;
import net.bytebuddy.description.method.MethodDescription;

/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lio/ktor/client/engine/cio/FailToConnectException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", MethodDescription.CONSTRUCTOR_INTERNAL_NAME, "()V", "ktor-client-cio"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class FailToConnectException extends Exception {
    public FailToConnectException() {
        super("Connect timed out or retry attempts exceeded");
    }
}
