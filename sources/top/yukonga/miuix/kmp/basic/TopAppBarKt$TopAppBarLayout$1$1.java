package top.yukonga.miuix.kmp.basic;

import androidx.compose.animation.core.C0299;
import androidx.compose.animation.core.C0331;
import kotlin.AbstractC5184;
import kotlin.C5175;
import kotlin.Metadata;
import kotlin.coroutines.InterfaceC4356;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.AbstractC5398;
import kotlinx.coroutines.InterfaceC5400;
import p052.InterfaceC6550;
import p063.InterfaceC6858;
import p340.AbstractC8811;
import top.suzhelan.qstory.hook.item.C5880;

/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC6858(c = "top.yukonga.miuix.kmp.basic.TopAppBarKt$TopAppBarLayout$1$1", f = "TopAppBar.kt", l = {}, m = "invokeSuspend", v = 2)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/飘花落叶言子世楪哲兰苏;", "Lkotlin/飘花落叶言子楪兰苏哲世;", "<anonymous>", "(Lkotlinx/coroutines/飘花落叶言子世楪哲兰苏;)V"}, k = 3, mv = {2, 3, 0})
final class TopAppBarKt$TopAppBarLayout$1$1 extends SuspendLambda implements InterfaceC6550 {
    final /* synthetic */ C0331 $smallTitleAlpha;
    final /* synthetic */ C0331 $smallTitleTranslationY;
    final /* synthetic */ boolean $smallTitleVisible;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX INFO: renamed from: top.yukonga.miuix.kmp.basic.TopAppBarKt$TopAppBarLayout$1$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/飘花落叶言子世楪哲兰苏;", "Lkotlin/飘花落叶言子楪兰苏哲世;", "<anonymous>", "(Lkotlinx/coroutines/飘花落叶言子世楪哲兰苏;)V"}, k = 3, mv = {2, 3, 0})
    @InterfaceC6858(c = "top.yukonga.miuix.kmp.basic.TopAppBarKt$TopAppBarLayout$1$1$1", f = "TopAppBar.kt", l = {632}, m = "invokeSuspend", v = 2)
    public static final class AnonymousClass1 extends SuspendLambda implements InterfaceC6550 {
        final /* synthetic */ C0299 $showSpec;
        final /* synthetic */ C0331 $smallTitleAlpha;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(C0331 c0331, C0299 c0299, InterfaceC4356<? super AnonymousClass1> interfaceC4356) {
            super(2, interfaceC4356);
            this.$smallTitleAlpha = c0331;
            this.$showSpec = c0299;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final InterfaceC4356<C5175> create(Object obj, InterfaceC4356<?> interfaceC4356) {
            return new AnonymousClass1(this.$smallTitleAlpha, this.$showSpec, interfaceC4356);
        }

        @Override // p052.InterfaceC6550
        public final Object invoke(InterfaceC5400 interfaceC5400, InterfaceC4356<? super C5175> interfaceC4356) {
            return ((AnonymousClass1) create(interfaceC5400, interfaceC4356)).invokeSuspend(C5175.f14739);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                AbstractC5184.m10206(obj);
                C0331 c0331 = this.$smallTitleAlpha;
                Float f = new Float(1.0f);
                C0299 c0299 = this.$showSpec;
                this.label = 1;
                if (C0331.m1028(c0331, f, c0299, null, null, this, 12) == coroutineSingletons) {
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

    /* JADX INFO: renamed from: top.yukonga.miuix.kmp.basic.TopAppBarKt$TopAppBarLayout$1$1$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/飘花落叶言子世楪哲兰苏;", "Lkotlin/飘花落叶言子楪兰苏哲世;", "<anonymous>", "(Lkotlinx/coroutines/飘花落叶言子世楪哲兰苏;)V"}, k = 3, mv = {2, 3, 0})
    @InterfaceC6858(c = "top.yukonga.miuix.kmp.basic.TopAppBarKt$TopAppBarLayout$1$1$2", f = "TopAppBar.kt", l = {633}, m = "invokeSuspend", v = 2)
    public static final class AnonymousClass2 extends SuspendLambda implements InterfaceC6550 {
        final /* synthetic */ C0299 $showSpec;
        final /* synthetic */ C0331 $smallTitleTranslationY;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(C0331 c0331, C0299 c0299, InterfaceC4356<? super AnonymousClass2> interfaceC4356) {
            super(2, interfaceC4356);
            this.$smallTitleTranslationY = c0331;
            this.$showSpec = c0299;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final InterfaceC4356<C5175> create(Object obj, InterfaceC4356<?> interfaceC4356) {
            return new AnonymousClass2(this.$smallTitleTranslationY, this.$showSpec, interfaceC4356);
        }

        @Override // p052.InterfaceC6550
        public final Object invoke(InterfaceC5400 interfaceC5400, InterfaceC4356<? super C5175> interfaceC4356) {
            return ((AnonymousClass2) create(interfaceC5400, interfaceC4356)).invokeSuspend(C5175.f14739);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                AbstractC5184.m10206(obj);
                C0331 c0331 = this.$smallTitleTranslationY;
                Float f = new Float(0.0f);
                C0299 c0299 = this.$showSpec;
                this.label = 1;
                if (C0331.m1028(c0331, f, c0299, null, null, this, 12) == coroutineSingletons) {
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

    /* JADX INFO: renamed from: top.yukonga.miuix.kmp.basic.TopAppBarKt$TopAppBarLayout$1$1$3, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/飘花落叶言子世楪哲兰苏;", "Lkotlin/飘花落叶言子楪兰苏哲世;", "<anonymous>", "(Lkotlinx/coroutines/飘花落叶言子世楪哲兰苏;)V"}, k = 3, mv = {2, 3, 0})
    @InterfaceC6858(c = "top.yukonga.miuix.kmp.basic.TopAppBarKt$TopAppBarLayout$1$1$3", f = "TopAppBar.kt", l = {636}, m = "invokeSuspend", v = 2)
    public static final class AnonymousClass3 extends SuspendLambda implements InterfaceC6550 {
        final /* synthetic */ C0299 $hideSpec;
        final /* synthetic */ C0331 $smallTitleAlpha;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(C0331 c0331, C0299 c0299, InterfaceC4356<? super AnonymousClass3> interfaceC4356) {
            super(2, interfaceC4356);
            this.$smallTitleAlpha = c0331;
            this.$hideSpec = c0299;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final InterfaceC4356<C5175> create(Object obj, InterfaceC4356<?> interfaceC4356) {
            return new AnonymousClass3(this.$smallTitleAlpha, this.$hideSpec, interfaceC4356);
        }

        @Override // p052.InterfaceC6550
        public final Object invoke(InterfaceC5400 interfaceC5400, InterfaceC4356<? super C5175> interfaceC4356) {
            return ((AnonymousClass3) create(interfaceC5400, interfaceC4356)).invokeSuspend(C5175.f14739);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                AbstractC5184.m10206(obj);
                C0331 c0331 = this.$smallTitleAlpha;
                Float f = new Float(0.0f);
                C0299 c0299 = this.$hideSpec;
                this.label = 1;
                if (C0331.m1028(c0331, f, c0299, null, null, this, 12) == coroutineSingletons) {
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

    /* JADX INFO: renamed from: top.yukonga.miuix.kmp.basic.TopAppBarKt$TopAppBarLayout$1$1$4, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/飘花落叶言子世楪哲兰苏;", "Lkotlin/飘花落叶言子楪兰苏哲世;", "<anonymous>", "(Lkotlinx/coroutines/飘花落叶言子世楪哲兰苏;)V"}, k = 3, mv = {2, 3, 0})
    @InterfaceC6858(c = "top.yukonga.miuix.kmp.basic.TopAppBarKt$TopAppBarLayout$1$1$4", f = "TopAppBar.kt", l = {637}, m = "invokeSuspend", v = 2)
    public static final class AnonymousClass4 extends SuspendLambda implements InterfaceC6550 {
        final /* synthetic */ C0299 $hideSpec;
        final /* synthetic */ C0331 $smallTitleTranslationY;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass4(C0331 c0331, C0299 c0299, InterfaceC4356<? super AnonymousClass4> interfaceC4356) {
            super(2, interfaceC4356);
            this.$smallTitleTranslationY = c0331;
            this.$hideSpec = c0299;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final InterfaceC4356<C5175> create(Object obj, InterfaceC4356<?> interfaceC4356) {
            return new AnonymousClass4(this.$smallTitleTranslationY, this.$hideSpec, interfaceC4356);
        }

        @Override // p052.InterfaceC6550
        public final Object invoke(InterfaceC5400 interfaceC5400, InterfaceC4356<? super C5175> interfaceC4356) {
            return ((AnonymousClass4) create(interfaceC5400, interfaceC4356)).invokeSuspend(C5175.f14739);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                AbstractC5184.m10206(obj);
                C0331 c0331 = this.$smallTitleTranslationY;
                Float f = new Float(20.0f);
                C0299 c0299 = this.$hideSpec;
                this.label = 1;
                if (C0331.m1028(c0331, f, c0299, null, null, this, 12) == coroutineSingletons) {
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TopAppBarKt$TopAppBarLayout$1$1(boolean z, C0331 c0331, C0331 c03312, InterfaceC4356<? super TopAppBarKt$TopAppBarLayout$1$1> interfaceC4356) {
        super(2, interfaceC4356);
        this.$smallTitleVisible = z;
        this.$smallTitleAlpha = c0331;
        this.$smallTitleTranslationY = c03312;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final InterfaceC4356<C5175> create(Object obj, InterfaceC4356<?> interfaceC4356) {
        TopAppBarKt$TopAppBarLayout$1$1 topAppBarKt$TopAppBarLayout$1$1 = new TopAppBarKt$TopAppBarLayout$1$1(this.$smallTitleVisible, this.$smallTitleAlpha, this.$smallTitleTranslationY, interfaceC4356);
        topAppBarKt$TopAppBarLayout$1$1.L$0 = obj;
        return topAppBarKt$TopAppBarLayout$1$1;
    }

    @Override // p052.InterfaceC6550
    public final Object invoke(InterfaceC5400 interfaceC5400, InterfaceC4356<? super C5175> interfaceC4356) {
        return ((TopAppBarKt$TopAppBarLayout$1$1) create(interfaceC5400, interfaceC4356)).invokeSuspend(C5175.f14739);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        InterfaceC5400 interfaceC5400 = (InterfaceC5400) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            C5880.m11233("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        AbstractC5184.m10206(obj);
        boolean z = this.$smallTitleVisible;
        C0331 c0331 = this.$smallTitleAlpha;
        if (z) {
            C0299 c0299M14456 = AbstractC8811.m14456(1.0f, 0.3f);
            AbstractC5398.m10473(interfaceC5400, null, null, new AnonymousClass1(c0331, c0299M14456, null), 3);
            AbstractC5398.m10473(interfaceC5400, null, null, new AnonymousClass2(this.$smallTitleTranslationY, c0299M14456, null), 3);
        } else {
            C0299 c0299M144562 = AbstractC8811.m14456(1.0f, 0.15f);
            AbstractC5398.m10473(interfaceC5400, null, null, new AnonymousClass3(c0331, c0299M144562, null), 3);
            AbstractC5398.m10473(interfaceC5400, null, null, new AnonymousClass4(this.$smallTitleTranslationY, c0299M144562, null), 3);
        }
        return C5175.f14739;
    }
}
