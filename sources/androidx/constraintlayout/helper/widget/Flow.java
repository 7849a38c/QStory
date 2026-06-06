package androidx.constraintlayout.helper.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.constraintlayout.core.widgets.analyzer.C2149;
import java.util.ArrayList;
import java.util.HashMap;
import p199.AbstractC7852;
import p199.AbstractC7857;
import p203.C7874;
import p203.C7879;

/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public class Flow extends AbstractC7852 {

    /* JADX INFO: renamed from: 飘花落叶言子世楪苏哲兰, reason: contains not printable characters */
    public final C7879 f6378;

    public Flow(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f21489 = new int[32];
        this.f21486 = new HashMap();
        this.f21488 = context;
        super.mo13168(attributeSet);
        C7879 c7879 = new C7879();
        c7879.f21826 = 0;
        c7879.f21825 = 0;
        c7879.f21814 = 0;
        c7879.f21813 = 0;
        c7879.f21817 = 0;
        c7879.f21818 = 0;
        c7879.f21815 = false;
        c7879.f21816 = 0;
        c7879.f21804 = 0;
        c7879.f21803 = new C2149();
        c7879.f21806 = null;
        c7879.f21805 = -1;
        c7879.f21801 = -1;
        c7879.f21802 = -1;
        c7879.f21823 = -1;
        c7879.f21824 = -1;
        c7879.f21820 = -1;
        c7879.f21819 = 0.5f;
        c7879.f21822 = 0.5f;
        c7879.f21821 = 0.5f;
        c7879.f21809 = 0.5f;
        c7879.f21810 = 0.5f;
        c7879.f21807 = 0.5f;
        c7879.f21808 = 0;
        c7879.f21812 = 0;
        c7879.f21811 = 2;
        c7879.f21796 = 2;
        c7879.f21795 = 0;
        c7879.f21799 = -1;
        c7879.f21800 = 0;
        c7879.f21797 = new ArrayList();
        c7879.f21798 = null;
        c7879.f21792 = null;
        c7879.f21791 = null;
        c7879.f21793 = 0;
        this.f6378 = c7879;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, AbstractC7857.f21524);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i);
                if (index == 0) {
                    this.f6378.f21800 = typedArrayObtainStyledAttributes.getInt(index, 0);
                } else if (index == 1) {
                    C7879 c78792 = this.f6378;
                    int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                    c78792.f21826 = dimensionPixelSize;
                    c78792.f21825 = dimensionPixelSize;
                    c78792.f21814 = dimensionPixelSize;
                    c78792.f21813 = dimensionPixelSize;
                } else if (index == 18) {
                    C7879 c78793 = this.f6378;
                    int dimensionPixelSize2 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                    c78793.f21814 = dimensionPixelSize2;
                    c78793.f21817 = dimensionPixelSize2;
                    c78793.f21818 = dimensionPixelSize2;
                } else if (index == 19) {
                    this.f6378.f21813 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 2) {
                    this.f6378.f21817 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 3) {
                    this.f6378.f21826 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 4) {
                    this.f6378.f21818 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 5) {
                    this.f6378.f21825 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 54) {
                    this.f6378.f21795 = typedArrayObtainStyledAttributes.getInt(index, 0);
                } else if (index == 44) {
                    this.f6378.f21805 = typedArrayObtainStyledAttributes.getInt(index, 0);
                } else if (index == 53) {
                    this.f6378.f21801 = typedArrayObtainStyledAttributes.getInt(index, 0);
                } else if (index == 38) {
                    this.f6378.f21802 = typedArrayObtainStyledAttributes.getInt(index, 0);
                } else if (index == 46) {
                    this.f6378.f21824 = typedArrayObtainStyledAttributes.getInt(index, 0);
                } else if (index == 40) {
                    this.f6378.f21823 = typedArrayObtainStyledAttributes.getInt(index, 0);
                } else if (index == 48) {
                    this.f6378.f21820 = typedArrayObtainStyledAttributes.getInt(index, 0);
                } else if (index == 42) {
                    this.f6378.f21819 = typedArrayObtainStyledAttributes.getFloat(index, 0.5f);
                } else if (index == 37) {
                    this.f6378.f21821 = typedArrayObtainStyledAttributes.getFloat(index, 0.5f);
                } else if (index == 45) {
                    this.f6378.f21810 = typedArrayObtainStyledAttributes.getFloat(index, 0.5f);
                } else if (index == 39) {
                    this.f6378.f21809 = typedArrayObtainStyledAttributes.getFloat(index, 0.5f);
                } else if (index == 47) {
                    this.f6378.f21807 = typedArrayObtainStyledAttributes.getFloat(index, 0.5f);
                } else if (index == 51) {
                    this.f6378.f21822 = typedArrayObtainStyledAttributes.getFloat(index, 0.5f);
                } else if (index == 41) {
                    this.f6378.f21811 = typedArrayObtainStyledAttributes.getInt(index, 2);
                } else if (index == 50) {
                    this.f6378.f21796 = typedArrayObtainStyledAttributes.getInt(index, 2);
                } else if (index == 43) {
                    this.f6378.f21808 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 52) {
                    this.f6378.f21812 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 49) {
                    this.f6378.f21799 = typedArrayObtainStyledAttributes.getInt(index, -1);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        this.f21484 = this.f6378;
        m13169();
    }

    @Override // p199.AbstractC7849, android.view.View
    public final void onMeasure(int i, int i2) {
        mo3912(this.f6378, i, i2);
    }

    public void setFirstHorizontalBias(float f) {
        this.f6378.f21821 = f;
        requestLayout();
    }

    public void setFirstHorizontalStyle(int i) {
        this.f6378.f21802 = i;
        requestLayout();
    }

    public void setFirstVerticalBias(float f) {
        this.f6378.f21809 = f;
        requestLayout();
    }

    public void setFirstVerticalStyle(int i) {
        this.f6378.f21823 = i;
        requestLayout();
    }

    public void setHorizontalAlign(int i) {
        this.f6378.f21811 = i;
        requestLayout();
    }

    public void setHorizontalBias(float f) {
        this.f6378.f21819 = f;
        requestLayout();
    }

    public void setHorizontalGap(int i) {
        this.f6378.f21808 = i;
        requestLayout();
    }

    public void setHorizontalStyle(int i) {
        this.f6378.f21805 = i;
        requestLayout();
    }

    public void setLastHorizontalBias(float f) {
        this.f6378.f21810 = f;
        requestLayout();
    }

    public void setLastHorizontalStyle(int i) {
        this.f6378.f21824 = i;
        requestLayout();
    }

    public void setLastVerticalBias(float f) {
        this.f6378.f21807 = f;
        requestLayout();
    }

    public void setLastVerticalStyle(int i) {
        this.f6378.f21820 = i;
        requestLayout();
    }

    public void setMaxElementsWrap(int i) {
        this.f6378.f21799 = i;
        requestLayout();
    }

    public void setOrientation(int i) {
        this.f6378.f21800 = i;
        requestLayout();
    }

    public void setPadding(int i) {
        C7879 c7879 = this.f6378;
        c7879.f21826 = i;
        c7879.f21825 = i;
        c7879.f21814 = i;
        c7879.f21813 = i;
        requestLayout();
    }

    public void setPaddingBottom(int i) {
        this.f6378.f21825 = i;
        requestLayout();
    }

    public void setPaddingLeft(int i) {
        this.f6378.f21817 = i;
        requestLayout();
    }

    public void setPaddingRight(int i) {
        this.f6378.f21818 = i;
        requestLayout();
    }

    public void setPaddingTop(int i) {
        this.f6378.f21826 = i;
        requestLayout();
    }

    public void setVerticalAlign(int i) {
        this.f6378.f21796 = i;
        requestLayout();
    }

    public void setVerticalBias(float f) {
        this.f6378.f21822 = f;
        requestLayout();
    }

    public void setVerticalGap(int i) {
        this.f6378.f21812 = i;
        requestLayout();
    }

    public void setVerticalStyle(int i) {
        this.f6378.f21801 = i;
        requestLayout();
    }

    public void setWrapMode(int i) {
        this.f6378.f21795 = i;
        requestLayout();
    }

    @Override // p199.AbstractC7849
    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
    public final void mo3911(C7874 c7874, boolean z) {
        C7879 c7879 = this.f6378;
        int i = c7879.f21814;
        if (i > 0 || c7879.f21813 > 0) {
            if (z) {
                c7879.f21817 = c7879.f21813;
                c7879.f21818 = i;
            } else {
                c7879.f21817 = i;
                c7879.f21818 = c7879.f21813;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:385:0x0689  */
    /* JADX WARN: Removed duplicated region for block: B:399:0x0726  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:405:0x0734  */
    /* JADX WARN: Removed duplicated region for block: B:406:0x0737  */
    /* JADX WARN: Removed duplicated region for block: B:413:0x0753  */
    /* JADX WARN: Removed duplicated region for block: B:414:0x0755  */
    /* JADX WARN: Removed duplicated region for block: B:424:0x010b A[EDGE_INSN: B:424:0x010b->B:61:0x010b BREAK  A[LOOP:1: B:55:0x00f4->B:60:0x0106], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0131  */
    @Override // p199.AbstractC7852
    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void mo3912(p203.C7879 r39, int r40, int r41) {
        /*
            Method dump skipped, instruction units count: 1897
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.helper.widget.Flow.mo3912(飘花落叶言子苏兰楪哲世.飘花落叶言子楪苏世兰哲, int, int):void");
    }
}
