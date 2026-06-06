package p129;

import android.graphics.Matrix;
import android.graphics.Paint;
import androidx.collection.C0257;
import java.util.ArrayList;
import top.suzhelan.qstory.hook.item.C5880;

/* JADX INFO: renamed from: 飘花落叶言子兰世哲苏楪.飘花落叶言子楪苏哲兰世, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C7497 extends AbstractC7494 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public float f20353;

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public float f20354;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public float f20355;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public float f20356;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final ArrayList f20357;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final Matrix f20358;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
    public float f20359;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
    public float f20360;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰世哲, reason: contains not printable characters */
    public String f20361;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲世兰, reason: contains not printable characters */
    public float f20362;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世, reason: contains not printable characters */
    public final Matrix f20363;

    public C7497(C7497 c7497, C0257 c0257) {
        AbstractC7495 c7492;
        this.f20358 = new Matrix();
        this.f20357 = new ArrayList();
        this.f20356 = 0.0f;
        this.f20355 = 0.0f;
        this.f20354 = 0.0f;
        this.f20353 = 1.0f;
        this.f20360 = 1.0f;
        this.f20359 = 0.0f;
        this.f20362 = 0.0f;
        Matrix matrix = new Matrix();
        this.f20363 = matrix;
        this.f20361 = null;
        this.f20356 = c7497.f20356;
        this.f20355 = c7497.f20355;
        this.f20354 = c7497.f20354;
        this.f20353 = c7497.f20353;
        this.f20360 = c7497.f20360;
        this.f20359 = c7497.f20359;
        this.f20362 = c7497.f20362;
        String str = c7497.f20361;
        this.f20361 = str;
        if (str != null) {
            c0257.put(str, this);
        }
        matrix.set(c7497.f20363);
        ArrayList arrayList = c7497.f20357;
        for (int i = 0; i < arrayList.size(); i++) {
            Object obj = arrayList.get(i);
            if (obj instanceof C7497) {
                this.f20357.add(new C7497((C7497) obj, c0257));
            } else {
                if (obj instanceof C7496) {
                    C7496 c7496 = (C7496) obj;
                    C7496 c74962 = new C7496(c7496);
                    c74962.f20343 = 0.0f;
                    c74962.f20348 = 1.0f;
                    c74962.f20347 = 1.0f;
                    c74962.f20351 = 0.0f;
                    c74962.f20352 = 1.0f;
                    c74962.f20349 = 0.0f;
                    c74962.f20350 = Paint.Cap.BUTT;
                    c74962.f20346 = Paint.Join.MITER;
                    c74962.f20345 = 4.0f;
                    c74962.f20344 = c7496.f20344;
                    c74962.f20343 = c7496.f20343;
                    c74962.f20348 = c7496.f20348;
                    c74962.f20342 = c7496.f20342;
                    c74962.f20339 = c7496.f20339;
                    c74962.f20347 = c7496.f20347;
                    c74962.f20351 = c7496.f20351;
                    c74962.f20352 = c7496.f20352;
                    c74962.f20349 = c7496.f20349;
                    c74962.f20350 = c7496.f20350;
                    c74962.f20346 = c7496.f20346;
                    c74962.f20345 = c7496.f20345;
                    c7492 = c74962;
                } else {
                    if (!(obj instanceof C7492)) {
                        C5880.m11233("Unknown object in the tree!");
                        throw null;
                    }
                    c7492 = new C7492((C7492) obj);
                }
                this.f20357.add(c7492);
                Object obj2 = c7492.f20340;
                if (obj2 != null) {
                    c0257.put(obj2, c7492);
                }
            }
        }
    }

    public String getGroupName() {
        return this.f20361;
    }

    public Matrix getLocalMatrix() {
        return this.f20363;
    }

    public float getPivotX() {
        return this.f20355;
    }

    public float getPivotY() {
        return this.f20354;
    }

    public float getRotation() {
        return this.f20356;
    }

    public float getScaleX() {
        return this.f20353;
    }

    public float getScaleY() {
        return this.f20360;
    }

    public float getTranslateX() {
        return this.f20359;
    }

    public float getTranslateY() {
        return this.f20362;
    }

    public void setPivotX(float f) {
        if (f != this.f20355) {
            this.f20355 = f;
            m12694();
        }
    }

    public void setPivotY(float f) {
        if (f != this.f20354) {
            this.f20354 = f;
            m12694();
        }
    }

    public void setRotation(float f) {
        if (f != this.f20356) {
            this.f20356 = f;
            m12694();
        }
    }

    public void setScaleX(float f) {
        if (f != this.f20353) {
            this.f20353 = f;
            m12694();
        }
    }

    public void setScaleY(float f) {
        if (f != this.f20360) {
            this.f20360 = f;
            m12694();
        }
    }

    public void setTranslateX(float f) {
        if (f != this.f20359) {
            this.f20359 = f;
            m12694();
        }
    }

    public void setTranslateY(float f) {
        if (f != this.f20362) {
            this.f20362 = f;
            m12694();
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final void m12694() {
        Matrix matrix = this.f20363;
        matrix.reset();
        matrix.postTranslate(-this.f20355, -this.f20354);
        matrix.postScale(this.f20353, this.f20360);
        matrix.postRotate(this.f20356, 0.0f, 0.0f);
        matrix.postTranslate(this.f20359 + this.f20355, this.f20362 + this.f20354);
    }

    @Override // p129.AbstractC7494
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲 */
    public final boolean mo12692(int[] iArr) {
        int i = 0;
        boolean zMo12692 = false;
        while (true) {
            ArrayList arrayList = this.f20357;
            if (i >= arrayList.size()) {
                return zMo12692;
            }
            zMo12692 |= ((AbstractC7494) arrayList.get(i)).mo12692(iArr);
            i++;
        }
    }

    @Override // p129.AbstractC7494
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public final boolean mo12693() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.f20357;
            if (i >= arrayList.size()) {
                return false;
            }
            if (((AbstractC7494) arrayList.get(i)).mo12693()) {
                return true;
            }
            i++;
        }
    }

    public C7497() {
        this.f20358 = new Matrix();
        this.f20357 = new ArrayList();
        this.f20356 = 0.0f;
        this.f20355 = 0.0f;
        this.f20354 = 0.0f;
        this.f20353 = 1.0f;
        this.f20360 = 1.0f;
        this.f20359 = 0.0f;
        this.f20362 = 0.0f;
        this.f20363 = new Matrix();
        this.f20361 = null;
    }
}
