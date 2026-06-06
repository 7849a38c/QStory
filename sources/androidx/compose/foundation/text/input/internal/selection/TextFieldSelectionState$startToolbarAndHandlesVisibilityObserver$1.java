package androidx.compose.foundation.text.input.internal.selection;

import kotlin.Metadata;
import kotlin.coroutines.InterfaceC4356;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p063.InterfaceC6858;

/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC6858(c = "androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState", f = "TextFieldSelectionState.kt", l = {537}, m = "startToolbarAndHandlesVisibilityObserver", v = 1)
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class TextFieldSelectionState$startToolbarAndHandlesVisibilityObserver$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ AbstractC0843 this$0;

    public TextFieldSelectionState$startToolbarAndHandlesVisibilityObserver$1(AbstractC0843 abstractC0843, InterfaceC4356<? super TextFieldSelectionState$startToolbarAndHandlesVisibilityObserver$1> interfaceC4356) {
        super(interfaceC4356);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        throw null;
    }
}
