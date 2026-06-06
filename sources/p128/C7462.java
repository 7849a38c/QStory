package p128;

import android.graphics.PointF;
import android.graphics.Rect;
import android.util.Property;
import android.view.View;

/* JADX INFO: renamed from: 飘花落叶言子兰世哲楪苏.飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C7462 extends Property {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final /* synthetic */ int f20203;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C7462(String str, int i, Class cls) {
        super(cls, str);
        this.f20203 = i;
    }

    @Override // android.util.Property
    public final Object get(Object obj) {
        switch (this.f20203) {
            case 0:
                return null;
            case 1:
                return null;
            case 2:
                return null;
            case 3:
                return null;
            case 4:
                return null;
            case 5:
                return Float.valueOf(AbstractC7464.f20211.mo9908((View) obj));
            default:
                return ((View) obj).getClipBounds();
        }
    }

    @Override // android.util.Property
    public final void set(Object obj, Object obj2) {
        switch (this.f20203) {
            case 0:
                C7459 c7459 = (C7459) obj;
                PointF pointF = (PointF) obj2;
                c7459.getClass();
                c7459.f20199 = Math.round(pointF.x);
                int iRound = Math.round(pointF.y);
                c7459.f20198 = iRound;
                int i = c7459.f20194 + 1;
                c7459.f20194 = i;
                if (i == c7459.f20200) {
                    AbstractC7464.m12660(c7459.f20195, c7459.f20199, iRound, c7459.f20197, c7459.f20196);
                    c7459.f20194 = 0;
                    c7459.f20200 = 0;
                }
                break;
            case 1:
                C7459 c74592 = (C7459) obj;
                PointF pointF2 = (PointF) obj2;
                c74592.getClass();
                c74592.f20197 = Math.round(pointF2.x);
                int iRound2 = Math.round(pointF2.y);
                c74592.f20196 = iRound2;
                int i2 = c74592.f20200 + 1;
                c74592.f20200 = i2;
                if (c74592.f20194 == i2) {
                    AbstractC7464.m12660(c74592.f20195, c74592.f20199, c74592.f20198, c74592.f20197, iRound2);
                    c74592.f20194 = 0;
                    c74592.f20200 = 0;
                }
                break;
            case 2:
                View view = (View) obj;
                PointF pointF3 = (PointF) obj2;
                AbstractC7464.m12660(view, view.getLeft(), view.getTop(), Math.round(pointF3.x), Math.round(pointF3.y));
                break;
            case 3:
                View view2 = (View) obj;
                PointF pointF4 = (PointF) obj2;
                AbstractC7464.m12660(view2, Math.round(pointF4.x), Math.round(pointF4.y), view2.getRight(), view2.getBottom());
                break;
            case 4:
                View view3 = (View) obj;
                PointF pointF5 = (PointF) obj2;
                int iRound3 = Math.round(pointF5.x);
                int iRound4 = Math.round(pointF5.y);
                AbstractC7464.m12660(view3, iRound3, iRound4, view3.getWidth() + iRound3, view3.getHeight() + iRound4);
                break;
            case 5:
                float fFloatValue = ((Float) obj2).floatValue();
                AbstractC7464.f20211.mo9904((View) obj, fFloatValue);
                break;
            default:
                ((View) obj).setClipBounds((Rect) obj2);
                break;
        }
    }
}
