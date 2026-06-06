package androidx.compose.foundation.gestures;

import androidx.compose.ui.input.pointer.C1643;
import kotlin.jvm.internal.Ref$FloatRef;
import p052.InterfaceC6550;

/* JADX INFO: renamed from: androidx.compose.foundation.gestures.飘花落叶言子世哲兰楪苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0467 implements InterfaceC6550 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final /* synthetic */ Ref$FloatRef f1427;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ int f1428;

    public /* synthetic */ C0467(Ref$FloatRef ref$FloatRef, int i) {
        this.f1428 = i;
        this.f1427 = ref$FloatRef;
    }

    @Override // p052.InterfaceC6550
    public final Object invoke(Object obj, Object obj2) {
        int i = this.f1428;
        Ref$FloatRef ref$FloatRef = this.f1427;
        C1643 c1643 = (C1643) obj;
        float fFloatValue = ((Float) obj2).floatValue();
        switch (i) {
            case 0:
                return DragGestureDetectorKt$detectHorizontalDragGestures$5.invokeSuspend$lambda$0(ref$FloatRef, c1643, fFloatValue);
            default:
                return DragGestureDetectorKt$detectVerticalDragGestures$5.invokeSuspend$lambda$0(ref$FloatRef, c1643, fFloatValue);
        }
    }
}
