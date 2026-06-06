package p363;

import androidx.activity.AbstractC0053;
import com.esotericsoftware.kryo.util.DefaultClassResolver;
import org.luckypray.dexkit.query.enums.AnnotationEncodeValueType;
import top.suzhelan.qstory.hook.item.C5880;

/* JADX INFO: renamed from: 飘花落叶言苏子兰世哲楪.飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C8938 {
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static AnnotationEncodeValueType m14534(byte b) {
        if (b == 1) {
            return AnnotationEncodeValueType.ByteValue;
        }
        if (b == 2) {
            return AnnotationEncodeValueType.ShortValue;
        }
        if (b == 3) {
            return AnnotationEncodeValueType.CharValue;
        }
        if (b == 4) {
            return AnnotationEncodeValueType.IntValue;
        }
        if (b == 5) {
            return AnnotationEncodeValueType.LongValue;
        }
        if (b == 6) {
            return AnnotationEncodeValueType.FloatValue;
        }
        if (b == 7) {
            return AnnotationEncodeValueType.DoubleValue;
        }
        if (b == 8) {
            return AnnotationEncodeValueType.StringValue;
        }
        if (b == 9) {
            return AnnotationEncodeValueType.TypeValue;
        }
        if (b == 10) {
            return AnnotationEncodeValueType.MethodValue;
        }
        if (b == 11) {
            return AnnotationEncodeValueType.EnumValue;
        }
        if (b == 12) {
            return AnnotationEncodeValueType.ArrayValue;
        }
        if (b == 13) {
            return AnnotationEncodeValueType.AnnotationValue;
        }
        if (b == 14) {
            return AnnotationEncodeValueType.NullValue;
        }
        if (b == 15) {
            return AnnotationEncodeValueType.BoolValue;
        }
        C5880.m11230(AbstractC0053.m152("Unknown AnnotationEncodeValueType: ", String.valueOf(b & DefaultClassResolver.NAME)));
        return null;
    }
}
