package com.android.dx.merge;

import com.android.dex.MethodHandle$MethodHandleType;
import com.android.dx.util.ByteArrayAnnotatedOutput;
import com.bumptech.glide.AbstractC3054;
import com.bumptech.glide.AbstractC3065;
import java.util.HashMap;
import p251.C8173;
import p283.C8378;
import p284.InterfaceC8381;
import p284.InterfaceC8382;
import p292.C8545;
import p292.C8549;
import p292.C8550;
import p292.C8551;
import p292.C8553;
import p292.C8554;
import p292.C8555;
import p292.C8556;
import p292.C8557;
import p292.C8558;
import p292.C8559;
import p292.C8563;
import top.suzhelan.qstory.hook.item.C5880;

/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class IndexMap {
    private final HashMap<Integer, Integer> annotationDirectoryOffsets;
    private final HashMap<Integer, Integer> annotationOffsets;
    private final HashMap<Integer, Integer> annotationSetOffsets;
    private final HashMap<Integer, Integer> annotationSetRefListOffsets;
    public final int[] callSiteIds;
    private final HashMap<Integer, Integer> encodedArrayValueOffset;
    public final short[] fieldIds;
    public final HashMap<Integer, Integer> methodHandleIds = new HashMap<>();
    public final short[] methodIds;
    public final short[] protoIds;
    public final int[] stringIds;
    private final C8563 target;
    public final short[] typeIds;
    private final HashMap<Integer, Integer> typeListOffsets;

    /* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
    public final class EncodedValueTransformer {
        private final InterfaceC8381 out;

        public EncodedValueTransformer(InterfaceC8381 interfaceC8381) {
            this.out = interfaceC8381;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void transformAnnotation(C8554 c8554) {
            int iM14094 = c8554.m14094();
            AbstractC3065.m6829(this.out, IndexMap.this.adjustType(c8554.f23859));
            AbstractC3065.m6829(this.out, iM14094);
            for (int i = 0; i < iM14094; i++) {
                AbstractC3065.m6829(this.out, IndexMap.this.adjustString(AbstractC3065.m6852(c8554.f23861)));
                transform(c8554);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void transformArray(C8554 c8554) {
            c8554.m14096(28);
            c8554.f23860 = -1;
            int iM6852 = AbstractC3065.m6852(c8554.f23861);
            AbstractC3065.m6829(this.out, iM6852);
            for (int i = 0; i < iM6852; i++) {
                transform(c8554);
            }
        }

        private void writeTypeAndArg(int i, int i2) {
            this.out.writeByte(i | (i2 << 5));
        }

        public void transform(C8554 c8554) {
            int iM14095 = c8554.m14095();
            InterfaceC8382 interfaceC8382 = c8554.f23861;
            if (iM14095 == 0) {
                InterfaceC8381 interfaceC8381 = this.out;
                c8554.m14096(0);
                c8554.f23860 = -1;
                AbstractC3054.m6576(interfaceC8381, 0, (byte) AbstractC3054.m6603(interfaceC8382, c8554.f23858));
                return;
            }
            if (iM14095 == 6) {
                AbstractC3054.m6576(this.out, 6, c8554.m14092());
                return;
            }
            if (iM14095 == 2) {
                InterfaceC8381 interfaceC83812 = this.out;
                c8554.m14096(2);
                c8554.f23860 = -1;
                AbstractC3054.m6576(interfaceC83812, 2, (short) AbstractC3054.m6603(interfaceC8382, c8554.f23858));
                return;
            }
            if (iM14095 == 3) {
                InterfaceC8381 interfaceC83813 = this.out;
                c8554.m14096(3);
                c8554.f23860 = -1;
                AbstractC3054.m6575(interfaceC83813, 3, (char) AbstractC3054.m6604(interfaceC8382, c8554.f23858, false));
                return;
            }
            if (iM14095 == 4) {
                InterfaceC8381 interfaceC83814 = this.out;
                c8554.m14096(4);
                c8554.f23860 = -1;
                AbstractC3054.m6576(interfaceC83814, 4, AbstractC3054.m6603(interfaceC8382, c8554.f23858));
                return;
            }
            if (iM14095 == 16) {
                c8554.m14096(16);
                c8554.f23860 = -1;
                AbstractC3054.m6573(this.out, 16, ((long) Float.floatToIntBits(Float.intBitsToFloat(AbstractC3054.m6604(interfaceC8382, c8554.f23858, true)))) << 32);
                return;
            }
            if (iM14095 == 17) {
                AbstractC3054.m6573(this.out, 17, Double.doubleToLongBits(c8554.m14093()));
                return;
            }
            switch (iM14095) {
                case 21:
                    InterfaceC8381 interfaceC83815 = this.out;
                    IndexMap indexMap = IndexMap.this;
                    c8554.m14096(21);
                    c8554.f23860 = -1;
                    AbstractC3054.m6575(interfaceC83815, 21, indexMap.adjustProto(AbstractC3054.m6604(interfaceC8382, c8554.f23858, false)));
                    break;
                case 22:
                    InterfaceC8381 interfaceC83816 = this.out;
                    IndexMap indexMap2 = IndexMap.this;
                    c8554.m14096(22);
                    c8554.f23860 = -1;
                    AbstractC3054.m6575(interfaceC83816, 22, indexMap2.adjustMethodHandle(AbstractC3054.m6604(interfaceC8382, c8554.f23858, false)));
                    break;
                case 23:
                    AbstractC3054.m6575(this.out, 23, IndexMap.this.adjustString(c8554.m14091()));
                    break;
                case 24:
                    InterfaceC8381 interfaceC83817 = this.out;
                    IndexMap indexMap3 = IndexMap.this;
                    c8554.m14096(24);
                    c8554.f23860 = -1;
                    AbstractC3054.m6575(interfaceC83817, 24, indexMap3.adjustType(AbstractC3054.m6604(interfaceC8382, c8554.f23858, false)));
                    break;
                case 25:
                    InterfaceC8381 interfaceC83818 = this.out;
                    IndexMap indexMap4 = IndexMap.this;
                    c8554.m14096(25);
                    c8554.f23860 = -1;
                    AbstractC3054.m6575(interfaceC83818, 25, indexMap4.adjustField(AbstractC3054.m6604(interfaceC8382, c8554.f23858, false)));
                    break;
                case 26:
                    InterfaceC8381 interfaceC83819 = this.out;
                    IndexMap indexMap5 = IndexMap.this;
                    c8554.m14096(26);
                    c8554.f23860 = -1;
                    AbstractC3054.m6575(interfaceC83819, 26, indexMap5.adjustMethod(AbstractC3054.m6604(interfaceC8382, c8554.f23858, false)));
                    break;
                case 27:
                    InterfaceC8381 interfaceC838110 = this.out;
                    IndexMap indexMap6 = IndexMap.this;
                    c8554.m14096(27);
                    c8554.f23860 = -1;
                    AbstractC3054.m6575(interfaceC838110, 27, indexMap6.adjustField(AbstractC3054.m6604(interfaceC8382, c8554.f23858, false)));
                    break;
                case 28:
                    writeTypeAndArg(28, 0);
                    transformArray(c8554);
                    break;
                case 29:
                    writeTypeAndArg(29, 0);
                    transformAnnotation(c8554);
                    break;
                case 30:
                    c8554.m14096(30);
                    c8554.f23860 = -1;
                    writeTypeAndArg(30, 0);
                    break;
                case 31:
                    c8554.m14096(31);
                    c8554.f23860 = -1;
                    writeTypeAndArg(31, c8554.f23858 != 0 ? 1 : 0);
                    break;
                default:
                    C8173.m13639(Integer.toHexString(c8554.m14095()), "Unexpected type: ");
                    break;
            }
        }
    }

    public IndexMap(C8563 c8563, C8551 c8551) {
        this.target = c8563;
        this.stringIds = new int[c8551.f23831.f23852];
        this.typeIds = new short[c8551.f23830.f23852];
        this.protoIds = new short[c8551.f23829.f23852];
        this.fieldIds = new short[c8551.f23828.f23852];
        this.methodIds = new short[c8551.f23827.f23852];
        this.callSiteIds = new int[c8551.f23845.f23852];
        HashMap<Integer, Integer> map = new HashMap<>();
        this.typeListOffsets = map;
        this.annotationOffsets = new HashMap<>();
        HashMap<Integer, Integer> map2 = new HashMap<>();
        this.annotationSetOffsets = map2;
        this.annotationSetRefListOffsets = new HashMap<>();
        HashMap<Integer, Integer> map3 = new HashMap<>();
        this.annotationDirectoryOffsets = map3;
        HashMap<Integer, Integer> map4 = new HashMap<>();
        this.encodedArrayValueOffset = map4;
        map.put(0, 0);
        map2.put(0, 0);
        map3.put(0, 0);
        map4.put(0, 0);
    }

    public C8550 adjust(C8550 c8550) {
        ByteArrayAnnotatedOutput byteArrayAnnotatedOutput = new ByteArrayAnnotatedOutput(32);
        new EncodedValueTransformer(byteArrayAnnotatedOutput).transformAnnotation(new C8554(c8550.f23820, 29));
        return new C8550(this.target, c8550.f23819, new C8555(byteArrayAnnotatedOutput.toByteArray()));
    }

    public int adjustAnnotation(int i) {
        return this.annotationOffsets.get(Integer.valueOf(i)).intValue();
    }

    public int adjustAnnotationDirectory(int i) {
        return this.annotationDirectoryOffsets.get(Integer.valueOf(i)).intValue();
    }

    public int adjustAnnotationSet(int i) {
        return this.annotationSetOffsets.get(Integer.valueOf(i)).intValue();
    }

    public int adjustAnnotationSetRefList(int i) {
        return this.annotationSetRefListOffsets.get(Integer.valueOf(i)).intValue();
    }

    public int adjustCallSite(int i) {
        return this.callSiteIds[i];
    }

    public C8555 adjustEncodedArray(C8555 c8555) {
        ByteArrayAnnotatedOutput byteArrayAnnotatedOutput = new ByteArrayAnnotatedOutput(32);
        new EncodedValueTransformer(byteArrayAnnotatedOutput).transformArray(new C8554(c8555, 28));
        return new C8555(byteArrayAnnotatedOutput.toByteArray());
    }

    public C8555 adjustEncodedValue(C8555 c8555) {
        ByteArrayAnnotatedOutput byteArrayAnnotatedOutput = new ByteArrayAnnotatedOutput(32);
        new EncodedValueTransformer(byteArrayAnnotatedOutput).transform(new C8554(new C8378(c8555.f23862)));
        return new C8555(byteArrayAnnotatedOutput.toByteArray());
    }

    public int adjustField(int i) {
        return this.fieldIds[i] & 65535;
    }

    public int adjustMethod(int i) {
        return this.methodIds[i] & 65535;
    }

    public int adjustMethodHandle(int i) {
        return this.methodHandleIds.get(Integer.valueOf(i)).intValue();
    }

    public int adjustProto(int i) {
        return this.protoIds[i] & 65535;
    }

    public int adjustString(int i) {
        if (i == -1) {
            return -1;
        }
        return this.stringIds[i];
    }

    public int adjustType(int i) {
        if (i == -1) {
            return -1;
        }
        return this.typeIds[i] & 65535;
    }

    public C8553 adjustTypeList(C8553 c8553) {
        if (c8553 == C8553.f23855) {
            return c8553;
        }
        short[] sArr = (short[]) c8553.f23856.clone();
        for (int i = 0; i < sArr.length; i++) {
            sArr[i] = (short) adjustType(sArr[i]);
        }
        return new C8553(this.target, sArr);
    }

    public int adjustTypeListOffset(int i) {
        return this.typeListOffsets.get(Integer.valueOf(i)).intValue();
    }

    public void putAnnotationDirectoryOffset(int i, int i2) {
        if (i <= 0 || i2 <= 0) {
            C5880.m11226();
        } else {
            this.annotationDirectoryOffsets.put(Integer.valueOf(i), Integer.valueOf(i2));
        }
    }

    public void putAnnotationOffset(int i, int i2) {
        if (i <= 0 || i2 <= 0) {
            C5880.m11226();
        } else {
            this.annotationOffsets.put(Integer.valueOf(i), Integer.valueOf(i2));
        }
    }

    public void putAnnotationSetOffset(int i, int i2) {
        if (i <= 0 || i2 <= 0) {
            C5880.m11226();
        } else {
            this.annotationSetOffsets.put(Integer.valueOf(i), Integer.valueOf(i2));
        }
    }

    public void putAnnotationSetRefListOffset(int i, int i2) {
        if (i <= 0 || i2 <= 0) {
            C5880.m11226();
        } else {
            this.annotationSetRefListOffsets.put(Integer.valueOf(i), Integer.valueOf(i2));
        }
    }

    public void putEncodedArrayValueOffset(int i, int i2) {
        if (i <= 0 || i2 <= 0) {
            C5880.m11226();
        } else {
            this.encodedArrayValueOffset.put(Integer.valueOf(i), Integer.valueOf(i2));
        }
    }

    public void putTypeListOffset(int i, int i2) {
        if (i <= 0 || i2 <= 0) {
            C5880.m11226();
        } else {
            this.typeListOffsets.put(Integer.valueOf(i), Integer.valueOf(i2));
        }
    }

    public int adjustEncodedArray(int i) {
        return this.encodedArrayValueOffset.get(Integer.valueOf(i)).intValue();
    }

    public C8549 adjust(C8549 c8549) {
        return new C8549(this.target, adjustEncodedArray(c8549.f23817));
    }

    public C8559 adjust(C8559 c8559) {
        int iAdjustMethod;
        C8563 c8563 = this.target;
        MethodHandle$MethodHandleType methodHandle$MethodHandleType = c8559.f23877;
        int i = c8559.f23878;
        boolean zIsField = methodHandle$MethodHandleType.isField();
        int i2 = c8559.f23876;
        if (zIsField) {
            iAdjustMethod = adjustField(i2);
        } else {
            iAdjustMethod = adjustMethod(i2);
        }
        return new C8559(c8563, methodHandle$MethodHandleType, i, iAdjustMethod, c8559.f23875);
    }

    public C8558 adjust(C8558 c8558) {
        return new C8558(this.target, adjustType(c8558.f23872), adjustType(c8558.f23873), adjustString(c8558.f23871));
    }

    public C8557 adjust(C8557 c8557) {
        return new C8557(this.target, adjustString(c8557.f23868), adjustType(c8557.f23869), adjustTypeListOffset(c8557.f23867));
    }

    public C8545 adjust(C8545 c8545) {
        return new C8545(this.target, c8545.f23802, adjustType(c8545.f23801), c8545.f23800, adjustType(c8545.f23799), adjustTypeListOffset(c8545.f23798), c8545.f23805, c8545.f23804, c8545.f23806, c8545.f23807);
    }

    public SortableType adjust(SortableType sortableType) {
        return new SortableType(sortableType.getDex(), sortableType.getIndexMap(), adjust(sortableType.getClassDef()));
    }

    public C8556 adjust(C8556 c8556) {
        return new C8556(this.target, adjustType(c8556.f23864), adjustProto(c8556.f23865), adjustString(c8556.f23863));
    }
}
