package p166;

import android.text.InputFilter;
import android.text.method.PasswordTransformationMethod;
import android.text.method.TransformationMethod;
import android.util.SparseArray;
import android.widget.TextView;
import p053.AbstractC6557;

/* JADX INFO: renamed from: 飘花落叶言子哲苏兰世楪.飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C7674 extends AbstractC6557 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public boolean f20855 = true;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final C7676 f20856;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final TextView f20857;

    public C7674(TextView textView) {
        this.f20857 = textView;
        this.f20856 = new C7676(textView);
    }

    @Override // p053.AbstractC6557
    /* JADX INFO: renamed from: 飘花落叶言子世哲兰楪苏 */
    public final void mo12044(boolean z) {
        if (z) {
            m12944();
        }
    }

    @Override // p053.AbstractC6557
    /* JADX INFO: renamed from: 飘花落叶言子世哲兰苏楪 */
    public final void mo12045(boolean z) {
        this.f20855 = z;
        m12944();
        TextView textView = this.f20857;
        textView.setFilters(mo12046(textView.getFilters()));
    }

    @Override // p053.AbstractC6557
    /* JADX INFO: renamed from: 飘花落叶言子楪兰世哲苏 */
    public final InputFilter[] mo12046(InputFilter[] inputFilterArr) {
        if (!this.f20855) {
            SparseArray sparseArray = new SparseArray(1);
            for (int i = 0; i < inputFilterArr.length; i++) {
                InputFilter inputFilter = inputFilterArr[i];
                if (inputFilter instanceof C7676) {
                    sparseArray.put(i, inputFilter);
                }
            }
            if (sparseArray.size() == 0) {
                return inputFilterArr;
            }
            int length = inputFilterArr.length;
            InputFilter[] inputFilterArr2 = new InputFilter[inputFilterArr.length - sparseArray.size()];
            int i2 = 0;
            for (int i3 = 0; i3 < length; i3++) {
                if (sparseArray.indexOfKey(i3) < 0) {
                    inputFilterArr2[i2] = inputFilterArr[i3];
                    i2++;
                }
            }
            return inputFilterArr2;
        }
        int length2 = inputFilterArr.length;
        int i4 = 0;
        while (true) {
            C7676 c7676 = this.f20856;
            if (i4 >= length2) {
                InputFilter[] inputFilterArr3 = new InputFilter[inputFilterArr.length + 1];
                System.arraycopy(inputFilterArr, 0, inputFilterArr3, 0, length2);
                inputFilterArr3[length2] = c7676;
                return inputFilterArr3;
            }
            if (inputFilterArr[i4] == c7676) {
                return inputFilterArr;
            }
            i4++;
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子苏楪世兰哲, reason: contains not printable characters */
    public final void m12944() {
        TextView textView = this.f20857;
        TransformationMethod transformationMethod = textView.getTransformationMethod();
        if (this.f20855) {
            if (!(transformationMethod instanceof C7683) && !(transformationMethod instanceof PasswordTransformationMethod)) {
                transformationMethod = new C7683(transformationMethod);
            }
        } else if (transformationMethod instanceof C7683) {
            transformationMethod = ((C7683) transformationMethod).f20873;
        }
        textView.setTransformationMethod(transformationMethod);
    }
}
