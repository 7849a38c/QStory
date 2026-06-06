package lin.xposed.hook.javaplugin.bean;

import android.graphics.Point;
import com.alibaba.fastjson2.InterfaceC2915;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public class OcrText {
    public Float confidence;
    public int orientation;
    public List<Point> points;
    public String text;
    public List<OcrTextResult> textList;

    /* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
    public static class OcrTextResult {
        public Float confidence;
        public int id;
        public String text;
    }

    public String toString() {
        return InterfaceC2915.m6317(this);
    }
}
