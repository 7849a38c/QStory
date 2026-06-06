package io.ktor.server.application;

import io.ktor.util.pipeline.AbstractC4193;
import kotlin.Metadata;
import kotlin.jvm.internal.FunctionReferenceImpl;
import net.bytebuddy.description.method.MethodDescription;
import p052.InterfaceC6550;

/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class PluginBuilder$onCallRespond$1 extends FunctionReferenceImpl implements InterfaceC6550 {
    public static final PluginBuilder$onCallRespond$1 INSTANCE = new PluginBuilder$onCallRespond$1();

    public PluginBuilder$onCallRespond$1() {
        super(2, C4060.class, MethodDescription.CONSTRUCTOR_INTERNAL_NAME, "<init>(Ljava/lang/Object;Lio/ktor/util/pipeline/PipelineContext;)V", 0);
    }

    @Override // p052.InterfaceC6550
    public final C4060 invoke(Object obj, AbstractC4193 abstractC4193) {
        obj.getClass();
        abstractC4193.getClass();
        return new C4060(obj, abstractC4193);
    }
}
