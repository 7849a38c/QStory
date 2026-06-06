package io.ktor.server.application;

import kotlin.Metadata;
import net.bytebuddy.description.method.MethodDescription;

/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lio/ktor/server/application/DuplicatePluginException;", "Lio/ktor/server/application/DuplicateApplicationPluginException;", "", "message", MethodDescription.CONSTRUCTOR_INTERNAL_NAME, "(Ljava/lang/String;)V", "ktor-server-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class DuplicatePluginException extends DuplicateApplicationPluginException {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DuplicatePluginException(String str) {
        super(str);
        str.getClass();
    }
}
