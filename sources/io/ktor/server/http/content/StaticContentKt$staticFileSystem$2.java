package io.ktor.server.http.content;

import io.ktor.server.application.InterfaceC4056;
import java.util.List;
import kotlin.AbstractC5184;
import kotlin.C5175;
import kotlin.Metadata;
import kotlin.coroutines.InterfaceC4356;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import p052.InterfaceC6547;
import p052.InterfaceC6550;
import p052.InterfaceC6554;
import p063.InterfaceC6858;
import top.suzhelan.qstory.hook.item.C5880;

/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC6858(c = "io.ktor.server.http.content.StaticContentKt$staticFileSystem$2", f = "StaticContent.kt", l = {333}, m = "invokeSuspend")
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lio/ktor/server/application/飘花落叶言子楪世苏兰哲;", "Lkotlin/飘花落叶言子楪兰苏哲世;", "<anonymous>", "(Lio/ktor/server/application/飘花落叶言子楪世苏兰哲;)V"}, k = 3, mv = {2, 0, 0})
final class StaticContentKt$staticFileSystem$2 extends SuspendLambda implements InterfaceC6550 {
    final /* synthetic */ String $basePath;
    final /* synthetic */ InterfaceC6554 $cacheControl;
    final /* synthetic */ List<CompressedFileType> $compressedTypes;
    final /* synthetic */ InterfaceC6554 $contentType;
    final /* synthetic */ String $defaultPath;
    final /* synthetic */ InterfaceC6554 $exclude;
    final /* synthetic */ List<String> $extensions;
    final /* synthetic */ InterfaceC4115 $fileSystem;
    final /* synthetic */ String $index;
    final /* synthetic */ InterfaceC6547 $modify;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public StaticContentKt$staticFileSystem$2(InterfaceC4115 interfaceC4115, String str, String str2, List<? extends CompressedFileType> list, InterfaceC6554 interfaceC6554, InterfaceC6554 interfaceC65542, InterfaceC6547 interfaceC6547, InterfaceC6554 interfaceC65543, List<String> list2, String str3, InterfaceC4356<? super StaticContentKt$staticFileSystem$2> interfaceC4356) {
        super(2, interfaceC4356);
        this.$index = str;
        this.$basePath = str2;
        this.$compressedTypes = list;
        this.$contentType = interfaceC6554;
        this.$cacheControl = interfaceC65542;
        this.$modify = interfaceC6547;
        this.$exclude = interfaceC65543;
        this.$extensions = list2;
        this.$defaultPath = str3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final InterfaceC4356<C5175> create(Object obj, InterfaceC4356<?> interfaceC4356) {
        StaticContentKt$staticFileSystem$2 staticContentKt$staticFileSystem$2 = new StaticContentKt$staticFileSystem$2(null, this.$index, this.$basePath, this.$compressedTypes, this.$contentType, this.$cacheControl, this.$modify, this.$exclude, this.$extensions, this.$defaultPath, interfaceC4356);
        staticContentKt$staticFileSystem$2.L$0 = obj;
        return staticContentKt$staticFileSystem$2;
    }

    @Override // p052.InterfaceC6550
    public final Object invoke(InterfaceC4056 interfaceC4056, InterfaceC4356<? super C5175> interfaceC4356) {
        return ((StaticContentKt$staticFileSystem$2) create(interfaceC4056, interfaceC4356)).invokeSuspend(C5175.f14739);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            AbstractC5184.m10206(obj);
            InterfaceC4056 interfaceC4056 = (InterfaceC4056) this.L$0;
            String str = this.$index;
            String str2 = this.$basePath;
            List<CompressedFileType> list = this.$compressedTypes;
            InterfaceC6554 interfaceC6554 = this.$contentType;
            InterfaceC6554 interfaceC65542 = this.$cacheControl;
            InterfaceC6547 interfaceC6547 = this.$modify;
            InterfaceC6554 interfaceC65543 = this.$exclude;
            List<String> list2 = this.$extensions;
            String str3 = this.$defaultPath;
            this.label = 1;
            if (AbstractC4121.m8528(interfaceC4056, str, str2, list, interfaceC6554, interfaceC65542, interfaceC6547, interfaceC65543, list2, str3, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                C5880.m11233("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            AbstractC5184.m10206(obj);
        }
        return C5175.f14739;
    }
}
