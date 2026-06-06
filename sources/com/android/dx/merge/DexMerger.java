package com.android.dx.merge;

import com.android.dex.DexException;
import com.android.dex.DexIndexOverflowException;
import com.android.dex.MethodHandle$MethodHandleType;
import com.android.dx.command.dexer.DxContext;
import com.bumptech.glide.AbstractC3055;
import com.bumptech.glide.AbstractC3064;
import com.bumptech.glide.AbstractC3065;
import com.google.protobuf.C3348;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.PrintStream;
import java.io.UTFDataFormatException;
import java.nio.ByteBuffer;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.zip.Adler32;
import lin.xposed.hook.javaplugin.C5553;
import p007.AbstractC6133;
import p292.C8545;
import p292.C8546;
import p292.C8547;
import p292.C8548;
import p292.C8549;
import p292.C8550;
import p292.C8551;
import p292.C8552;
import p292.C8553;
import p292.C8554;
import p292.C8555;
import p292.C8556;
import p292.C8557;
import p292.C8558;
import p292.C8559;
import p292.C8560;
import p292.C8561;
import p292.C8562;
import p292.C8563;
import p292.C8564;
import top.suzhelan.qstory.hook.item.C5880;

/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class DexMerger {
    private static final byte DBG_ADVANCE_LINE = 2;
    private static final byte DBG_ADVANCE_PC = 1;
    private static final byte DBG_END_LOCAL = 5;
    private static final byte DBG_END_SEQUENCE = 0;
    private static final byte DBG_RESTART_LOCAL = 6;
    private static final byte DBG_SET_EPILOGUE_BEGIN = 8;
    private static final byte DBG_SET_FILE = 9;
    private static final byte DBG_SET_PROLOGUE_END = 7;
    private static final byte DBG_START_LOCAL = 3;
    private static final byte DBG_START_LOCAL_EXTENDED = 4;
    private final C8562 annotationOut;
    private final C8562 annotationSetOut;
    private final C8562 annotationSetRefListOut;
    private final C8562 annotationsDirectoryOut;
    private final C8562 classDataOut;
    private final C8562 codeOut;
    private final CollisionPolicy collisionPolicy;
    private int compactWasteThreshold;
    private final C8551 contentsOut;
    private final DxContext context;
    private final C8562 debugInfoOut;
    private final C8563 dexOut;
    private final C8563[] dexes;
    private final C8562 encodedArrayOut;
    private final C8562 headerOut;
    private final C8562 idsDefsOut;
    private final IndexMap[] indexMaps;
    private final InstructionTransformer instructionTransformer;
    private final C8562 mapListOut;
    private final C8562 stringDataOut;
    private final C8562 typeListOut;
    private final WriterSizes writerSizes;

    /* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
    public abstract class IdMerger<T extends Comparable<T>> {
        private final C8562 out;

        /* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
        public class UnsortedValue implements Comparable<IdMerger<T>.UnsortedValue> {
            final int index;
            final IndexMap indexMap;
            final int offset;
            final C8563 source;
            final T value;

            public UnsortedValue(C8563 c8563, IndexMap indexMap, T t, int i, int i2) {
                this.source = c8563;
                this.indexMap = indexMap;
                this.value = t;
                this.index = i;
                this.offset = i2;
            }

            @Override // java.lang.Comparable
            public int compareTo(IdMerger<T>.UnsortedValue unsortedValue) {
                return this.value.compareTo(unsortedValue.value);
            }
        }

        public IdMerger(C8562 c8562) {
            this.out = c8562;
        }

        /* JADX WARN: Multi-variable type inference failed */
        private int readIntoMap(C8562 c8562, C8552 c8552, IndexMap indexMap, int i, TreeMap<T, List<Integer>> treeMap, int i2) {
            int iPosition = c8562 != null ? c8562.f23889.position() : -1;
            if (i < c8552.f23852) {
                Comparable comparable = read(c8562, indexMap, i);
                List arrayList = (List) treeMap.get(comparable);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    treeMap.put(comparable, arrayList);
                }
                arrayList.add(Integer.valueOf(i2));
            }
            return iPosition;
        }

        private List<IdMerger<T>.UnsortedValue> readUnsortedValues(C8563 c8563, IndexMap indexMap) {
            C8552 section = getSection(c8563.f23896);
            if (!section.m14090()) {
                return Collections.EMPTY_LIST;
            }
            ArrayList arrayList = new ArrayList();
            C8562 c8562M14112 = c8563.m14112(section.f23853);
            for (int i = 0; i < section.f23852; i++) {
                arrayList.add(new UnsortedValue(c8563, indexMap, read(c8562M14112, indexMap, 0), i, c8562M14112.f23889.position()));
            }
            return arrayList;
        }

        public abstract C8552 getSection(C8551 c8551);

        public final void mergeSorted() {
            C8552[] c8552Arr = new C8552[DexMerger.this.dexes.length];
            C8562[] c8562Arr = new C8562[DexMerger.this.dexes.length];
            int[] iArr = new int[DexMerger.this.dexes.length];
            int[] iArr2 = new int[DexMerger.this.dexes.length];
            TreeMap<T, List<Integer>> treeMap = new TreeMap<>();
            int i = 0;
            int i2 = 0;
            while (i2 < DexMerger.this.dexes.length) {
                C8552 section = this.getSection(DexMerger.this.dexes[i2].f23896);
                c8552Arr[i2] = section;
                C8562 c8562M14112 = section.m14090() ? DexMerger.this.dexes[i2].m14112(c8552Arr[i2].f23853) : null;
                c8562Arr[i2] = c8562M14112;
                IdMerger<T> idMerger = this;
                iArr[i2] = idMerger.readIntoMap(c8562M14112, c8552Arr[i2], DexMerger.this.indexMaps[i2], iArr2[i2], treeMap, i2);
                i2++;
                this = idMerger;
            }
            IdMerger<T> idMerger2 = this;
            boolean zIsEmpty = treeMap.isEmpty();
            DexMerger dexMerger = DexMerger.this;
            if (zIsEmpty) {
                idMerger2.getSection(dexMerger.contentsOut).f23853 = 0;
                idMerger2.getSection(DexMerger.this.contentsOut).f23852 = 0;
                return;
            }
            idMerger2.getSection(dexMerger.contentsOut).f23853 = idMerger2.out.f23889.position();
            while (!treeMap.isEmpty()) {
                Map.Entry<T, List<Integer>> entryPollFirstEntry = treeMap.pollFirstEntry();
                for (Integer num : entryPollFirstEntry.getValue()) {
                    int i3 = iArr[num.intValue()];
                    IndexMap indexMap = DexMerger.this.indexMaps[num.intValue()];
                    int iIntValue = num.intValue();
                    int i4 = iArr2[iIntValue];
                    iArr2[iIntValue] = i4 + 1;
                    idMerger2.updateIndex(i3, indexMap, i4, i);
                    iArr[num.intValue()] = idMerger2.readIntoMap(c8562Arr[num.intValue()], c8552Arr[num.intValue()], DexMerger.this.indexMaps[num.intValue()], iArr2[num.intValue()], treeMap, num.intValue());
                }
                idMerger2.write(entryPollFirstEntry.getKey());
                i++;
            }
            idMerger2.getSection(DexMerger.this.contentsOut).f23852 = i;
        }

        public final void mergeUnsorted() {
            int i;
            getSection(DexMerger.this.contentsOut).f23853 = this.out.f23889.position();
            ArrayList arrayList = new ArrayList();
            for (int i2 = 0; i2 < DexMerger.this.dexes.length; i2++) {
                arrayList.addAll(readUnsortedValues(DexMerger.this.dexes[i2], DexMerger.this.indexMaps[i2]));
            }
            if (arrayList.isEmpty()) {
                getSection(DexMerger.this.contentsOut).f23853 = 0;
                getSection(DexMerger.this.contentsOut).f23852 = 0;
                return;
            }
            Collections.sort(arrayList);
            int i3 = 0;
            for (int i4 = 0; i4 < arrayList.size(); i4 = i) {
                i = i4 + 1;
                UnsortedValue unsortedValue = (UnsortedValue) arrayList.get(i4);
                int i5 = i3 - 1;
                updateIndex(unsortedValue.offset, unsortedValue.indexMap, unsortedValue.index, i5);
                while (i < arrayList.size() && unsortedValue.compareTo((UnsortedValue) arrayList.get(i)) == 0) {
                    int i6 = i + 1;
                    UnsortedValue unsortedValue2 = (UnsortedValue) arrayList.get(i);
                    updateIndex(unsortedValue2.offset, unsortedValue2.indexMap, unsortedValue2.index, i5);
                    i = i6;
                }
                write(unsortedValue.value);
                i3++;
            }
            getSection(DexMerger.this.contentsOut).f23852 = i3;
        }

        public abstract T read(C8562 c8562, IndexMap indexMap, int i);

        public abstract void updateIndex(int i, IndexMap indexMap, int i2, int i3);

        public abstract void write(T t);
    }

    private DexMerger(C8563[] c8563Arr, CollisionPolicy collisionPolicy, DxContext dxContext, WriterSizes writerSizes) {
        this.compactWasteThreshold = 1048576;
        this.dexes = c8563Arr;
        this.collisionPolicy = collisionPolicy;
        this.context = dxContext;
        this.writerSizes = writerSizes;
        this.dexOut = new C8563(writerSizes.size());
        this.indexMaps = new IndexMap[c8563Arr.length];
        for (int i = 0; i < c8563Arr.length; i++) {
            this.indexMaps[i] = new IndexMap(this.dexOut, c8563Arr[i].f23896);
        }
        this.instructionTransformer = new InstructionTransformer();
        this.headerOut = this.dexOut.m14114(writerSizes.header, "header");
        this.idsDefsOut = this.dexOut.m14114(writerSizes.idsDefs, "ids defs");
        C8563 c8563 = this.dexOut;
        C8551 c8551 = c8563.f23896;
        this.contentsOut = c8551;
        int i2 = c8563.f23895;
        c8551.f23822 = i2;
        C8552 c8552 = c8551.f23850;
        c8552.f23853 = i2;
        c8552.f23852 = 1;
        this.mapListOut = c8563.m14114(writerSizes.mapList, "map list");
        C8552 c85522 = c8551.f23847;
        C8563 c85632 = this.dexOut;
        c85522.f23853 = c85632.f23895;
        this.typeListOut = c85632.m14114(writerSizes.typeList, "type list");
        C8552 c85523 = c8551.f23848;
        C8563 c85633 = this.dexOut;
        c85523.f23853 = c85633.f23895;
        this.annotationSetRefListOut = c85633.m14114(writerSizes.annotationsSetRefList, "annotation set ref list");
        C8552 c85524 = c8551.f23840;
        C8563 c85634 = this.dexOut;
        c85524.f23853 = c85634.f23895;
        this.annotationSetOut = c85634.m14114(writerSizes.annotationsSet, "annotation sets");
        C8552 c85525 = c8551.f23839;
        C8563 c85635 = this.dexOut;
        c85525.f23853 = c85635.f23895;
        this.classDataOut = c85635.m14114(writerSizes.classData, "class data");
        C8552 c85526 = c8551.f23843;
        C8563 c85636 = this.dexOut;
        c85526.f23853 = c85636.f23895;
        this.codeOut = c85636.m14114(writerSizes.code, "code");
        C8552 c85527 = c8551.f23844;
        C8563 c85637 = this.dexOut;
        c85527.f23853 = c85637.f23895;
        this.stringDataOut = c85637.m14114(writerSizes.stringData, "string data");
        C8552 c85528 = c8551.f23841;
        C8563 c85638 = this.dexOut;
        c85528.f23853 = c85638.f23895;
        this.debugInfoOut = c85638.m14114(writerSizes.debugInfo, "debug info");
        C8552 c85529 = c8551.f23842;
        C8563 c85639 = this.dexOut;
        c85529.f23853 = c85639.f23895;
        this.annotationOut = c85639.m14114(writerSizes.annotation, "annotation");
        C8552 c855210 = c8551.f23834;
        C8563 c856310 = this.dexOut;
        c855210.f23853 = c856310.f23895;
        this.encodedArrayOut = c856310.m14114(writerSizes.encodedArray, "encoded array");
        C8552 c855211 = c8551.f23833;
        C8563 c856311 = this.dexOut;
        c855211.f23853 = c856311.f23895;
        this.annotationsDirectoryOut = c856311.m14114(writerSizes.annotationsDirectory, "annotations directory");
        c8551.f23823 = this.dexOut.f23895 - c8551.f23822;
    }

    private SortableType[] getSortedTypes() {
        boolean zTryAssignDepth;
        int i = this.contentsOut.f23830.f23852;
        SortableType[] sortableTypeArr = new SortableType[i];
        int i2 = 0;
        while (true) {
            C8563[] c8563Arr = this.dexes;
            if (i2 >= c8563Arr.length) {
                break;
            }
            readSortableTypes(sortableTypeArr, c8563Arr[i2], this.indexMaps[i2]);
            i2++;
        }
        do {
            zTryAssignDepth = true;
            for (int i3 = 0; i3 < i; i3++) {
                SortableType sortableType = sortableTypeArr[i3];
                if (sortableType != null && !sortableType.isDepthAssigned()) {
                    zTryAssignDepth &= sortableType.tryAssignDepth(sortableTypeArr);
                }
            }
        } while (!zTryAssignDepth);
        Arrays.sort(sortableTypeArr, SortableType.NULLS_LAST_ORDER);
        int iIndexOf = Arrays.asList(sortableTypeArr).indexOf(null);
        return iIndexOf != -1 ? (SortableType[]) Arrays.copyOfRange(sortableTypeArr, 0, iIndexOf) : sortableTypeArr;
    }

    public static void main(String[] strArr) throws IOException {
        if (strArr.length < 2) {
            printUsage();
            return;
        }
        C8563[] c8563Arr = new C8563[strArr.length - 1];
        for (int i = 1; i < strArr.length; i++) {
            c8563Arr[i - 1] = new C8563(new File(strArr[i]));
        }
        C8563 c8563Merge = new DexMerger(c8563Arr, CollisionPolicy.KEEP_FIRST, new DxContext()).merge();
        File file = new File(strArr[0]);
        c8563Merge.getClass();
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        try {
            c8563Merge.m14115(fileOutputStream);
            fileOutputStream.close();
        } catch (Throwable th) {
            try {
                fileOutputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    private void mergeAnnotations() {
        new IdMerger<C8550>(this.annotationOut) { // from class: com.android.dx.merge.DexMerger.9
            @Override // com.android.dx.merge.DexMerger.IdMerger
            public C8552 getSection(C8551 c8551) {
                return c8551.f23842;
            }

            @Override // com.android.dx.merge.DexMerger.IdMerger
            public C8550 read(C8562 c8562, IndexMap indexMap, int i) {
                ByteBuffer byteBuffer = c8562.f23889;
                byte b = byteBuffer.get();
                int iPosition = byteBuffer.position();
                new C8554(c8562, 29).m14097();
                C8563 c8563 = c8562.f23887;
                ByteBuffer byteBuffer2 = c8562.f23889;
                byte[] bArr = new byte[byteBuffer2.position() - iPosition];
                byteBuffer2.get(bArr);
                return indexMap.adjust(new C8550(c8563, b, new C8555(bArr)));
            }

            @Override // com.android.dx.merge.DexMerger.IdMerger
            public void updateIndex(int i, IndexMap indexMap, int i2, int i3) {
                indexMap.putAnnotationOffset(i, DexMerger.this.annotationOut.f23889.position());
            }

            @Override // com.android.dx.merge.DexMerger.IdMerger
            public void write(C8550 c8550) {
                C8562 c8562 = DexMerger.this.annotationOut;
                c8562.writeByte(c8550.f23819);
                c8562.write(c8550.f23820.f23862);
            }
        }.mergeUnsorted();
    }

    private int mergeApiLevels() {
        int i = -1;
        int i2 = 0;
        while (true) {
            C8563[] c8563Arr = this.dexes;
            if (i2 >= c8563Arr.length) {
                return i;
            }
            int i3 = c8563Arr[i2].f23896.f23838;
            if (i < i3) {
                i = i3;
            }
            i2++;
        }
    }

    private void mergeCallSiteIds() {
        new IdMerger<C8549>(this.idsDefsOut) { // from class: com.android.dx.merge.DexMerger.5
            @Override // com.android.dx.merge.DexMerger.IdMerger
            public C8552 getSection(C8551 c8551) {
                return c8551.f23845;
            }

            @Override // com.android.dx.merge.DexMerger.IdMerger
            public C8549 read(C8562 c8562, IndexMap indexMap, int i) {
                return indexMap.adjust(new C8549(c8562.f23887, c8562.f23889.getInt()));
            }

            @Override // com.android.dx.merge.DexMerger.IdMerger
            public void updateIndex(int i, IndexMap indexMap, int i2, int i3) {
                indexMap.callSiteIds[i2] = i3;
            }

            @Override // com.android.dx.merge.DexMerger.IdMerger
            public void write(C8549 c8549) {
                DexMerger.this.idsDefsOut.writeInt(c8549.f23817);
            }
        }.mergeSorted();
    }

    private void mergeClassDefs() {
        SortableType[] sortedTypes = getSortedTypes();
        this.contentsOut.f23846.f23853 = this.idsDefsOut.f23889.position();
        this.contentsOut.f23846.f23852 = sortedTypes.length;
        for (SortableType sortableType : sortedTypes) {
            transformClassDef(sortableType.getDex(), sortableType.getClassDef(), sortableType.getIndexMap());
        }
    }

    private C8563 mergeDexes() {
        mergeStringIds();
        mergeTypeIds();
        mergeTypeLists();
        mergeProtoIds();
        mergeFieldIds();
        mergeMethodIds();
        mergeMethodHandles();
        mergeAnnotations();
        unionAnnotationSetsAndDirectories();
        mergeCallSiteIds();
        mergeClassDefs();
        Arrays.sort(this.contentsOut.f23837);
        C8551 c8551 = this.contentsOut;
        C8552 c8552 = c8551.f23832;
        c8552.f23853 = 0;
        c8552.f23852 = 1;
        c8551.f23826 = this.dexOut.f23897.capacity();
        this.contentsOut.m14089();
        C8551 c85512 = this.contentsOut;
        C8562 c8562 = this.headerOut;
        int iMergeApiLevels = mergeApiLevels();
        c85512.getClass();
        c8562.write(AbstractC3055.m6632(iMergeApiLevels).getBytes("UTF-8"));
        c8562.writeInt(c85512.f23835);
        c8562.write(c85512.f23836);
        c8562.writeInt(c85512.f23826);
        c8562.writeInt(112);
        c8562.writeInt(305419896);
        c8562.writeInt(c85512.f23825);
        c8562.writeInt(c85512.f23824);
        c8562.writeInt(c85512.f23850.f23853);
        C8552 c85522 = c85512.f23831;
        c8562.writeInt(c85522.f23852);
        c8562.writeInt(c85522.f23853);
        C8552 c85523 = c85512.f23830;
        c8562.writeInt(c85523.f23852);
        c8562.writeInt(c85523.f23853);
        C8552 c85524 = c85512.f23829;
        c8562.writeInt(c85524.f23852);
        c8562.writeInt(c85524.f23853);
        C8552 c85525 = c85512.f23828;
        c8562.writeInt(c85525.f23852);
        c8562.writeInt(c85525.f23853);
        C8552 c85526 = c85512.f23827;
        c8562.writeInt(c85526.f23852);
        c8562.writeInt(c85526.f23853);
        C8552 c85527 = c85512.f23846;
        c8562.writeInt(c85527.f23852);
        c8562.writeInt(c85527.f23853);
        c8562.writeInt(c85512.f23823);
        c8562.writeInt(c85512.f23822);
        C8551 c85513 = this.contentsOut;
        C8562 c85622 = this.mapListOut;
        C8552[] c8552Arr = c85513.f23837;
        int i = 0;
        for (C8552 c85528 : c8552Arr) {
            if (c85528.m14090()) {
                i++;
            }
        }
        c85622.writeInt(i);
        for (C8552 c85529 : c8552Arr) {
            if (c85529.m14090()) {
                c85622.m14106(c85529.f23854);
                c85622.m14106((short) 0);
                c85622.writeInt(c85529.f23852);
                c85622.writeInt(c85529.f23853);
            }
        }
        C8563 c8563 = this.dexOut;
        C8562 c8562M14112 = c8563.m14112(12);
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-1");
            byte[] bArr = new byte[8192];
            ByteBuffer byteBufferDuplicate = c8563.f23897.duplicate();
            while (byteBufferDuplicate.hasRemaining()) {
                int iMin = Math.min(8192, byteBufferDuplicate.remaining());
                byteBufferDuplicate.get(bArr, 0, iMin);
                messageDigest.update(bArr, 0, iMin);
            }
            c8562M14112.write(messageDigest.digest());
            C8562 c8562M141122 = c8563.m14112(8);
            Adler32 adler32 = new Adler32();
            byte[] bArr2 = new byte[8192];
            ByteBuffer byteBufferDuplicate2 = c8563.f23897.duplicate();
            while (byteBufferDuplicate2.hasRemaining()) {
                int iMin2 = Math.min(8192, byteBufferDuplicate2.remaining());
                byteBufferDuplicate2.get(bArr2, 0, iMin2);
                adler32.update(bArr2, 0, iMin2);
            }
            c8562M141122.writeInt((int) adler32.getValue());
            return this.dexOut;
        } catch (NoSuchAlgorithmException unused) {
            C5553.m10812();
            return null;
        }
    }

    private void mergeFieldIds() {
        new IdMerger<C8558>(this.idsDefsOut) { // from class: com.android.dx.merge.DexMerger.7
            @Override // com.android.dx.merge.DexMerger.IdMerger
            public C8552 getSection(C8551 c8551) {
                return c8551.f23828;
            }

            @Override // com.android.dx.merge.DexMerger.IdMerger
            public C8558 read(C8562 c8562, IndexMap indexMap, int i) {
                return indexMap.adjust(new C8558(c8562.f23887, c8562.m14100(), c8562.m14100(), c8562.f23889.getInt()));
            }

            @Override // com.android.dx.merge.DexMerger.IdMerger
            public void updateIndex(int i, IndexMap indexMap, int i2, int i3) {
                if (i3 < 0 || i3 > 65535) {
                    throw new DexIndexOverflowException(AbstractC6133.m11556(i3, "field ID not in [0, 0xffff]: "));
                }
                indexMap.fieldIds[i2] = (short) i3;
            }

            @Override // com.android.dx.merge.DexMerger.IdMerger
            public void write(C8558 c8558) {
                C8562 c8562 = DexMerger.this.idsDefsOut;
                c8562.m14108(c8558.f23872);
                c8562.m14108(c8558.f23873);
                c8562.writeInt(c8558.f23871);
            }
        }.mergeSorted();
    }

    private void mergeMethodHandles() {
        new IdMerger<C8559>(this.idsDefsOut) { // from class: com.android.dx.merge.DexMerger.6
            @Override // com.android.dx.merge.DexMerger.IdMerger
            public C8552 getSection(C8551 c8551) {
                return c8551.f23849;
            }

            @Override // com.android.dx.merge.DexMerger.IdMerger
            public C8559 read(C8562 c8562, IndexMap indexMap, int i) {
                return indexMap.adjust(new C8559(c8562.f23887, MethodHandle$MethodHandleType.fromValue(c8562.m14100()), c8562.m14100(), c8562.m14100(), c8562.m14100()));
            }

            @Override // com.android.dx.merge.DexMerger.IdMerger
            public void updateIndex(int i, IndexMap indexMap, int i2, int i3) {
                indexMap.methodHandleIds.put(Integer.valueOf(i2), Integer.valueOf(indexMap.methodHandleIds.size()));
            }

            @Override // com.android.dx.merge.DexMerger.IdMerger
            public void write(C8559 c8559) {
                C8562 c8562 = DexMerger.this.idsDefsOut;
                c8562.m14108(c8559.f23877.value);
                c8562.m14108(c8559.f23878);
                c8562.m14108(c8559.f23876);
                c8562.m14108(c8559.f23875);
            }
        }.mergeUnsorted();
    }

    private void mergeMethodIds() {
        new IdMerger<C8556>(this.idsDefsOut) { // from class: com.android.dx.merge.DexMerger.8
            @Override // com.android.dx.merge.DexMerger.IdMerger
            public C8552 getSection(C8551 c8551) {
                return c8551.f23827;
            }

            @Override // com.android.dx.merge.DexMerger.IdMerger
            public C8556 read(C8562 c8562, IndexMap indexMap, int i) {
                return indexMap.adjust(new C8556(c8562.f23887, c8562.m14100(), c8562.m14100(), c8562.f23889.getInt()));
            }

            @Override // com.android.dx.merge.DexMerger.IdMerger
            public void updateIndex(int i, IndexMap indexMap, int i2, int i3) {
                if (i3 < 0 || i3 > 65535) {
                    throw new DexIndexOverflowException(AbstractC6133.m11556(i3, "method ID not in [0, 0xffff]: "));
                }
                indexMap.methodIds[i2] = (short) i3;
            }

            @Override // com.android.dx.merge.DexMerger.IdMerger
            public void write(C8556 c8556) {
                C8562 c8562 = DexMerger.this.idsDefsOut;
                c8562.m14108(c8556.f23864);
                c8562.m14108(c8556.f23865);
                c8562.writeInt(c8556.f23863);
            }
        }.mergeSorted();
    }

    private void mergeProtoIds() {
        new IdMerger<C8557>(this.idsDefsOut) { // from class: com.android.dx.merge.DexMerger.4
            @Override // com.android.dx.merge.DexMerger.IdMerger
            public C8552 getSection(C8551 c8551) {
                return c8551.f23829;
            }

            @Override // com.android.dx.merge.DexMerger.IdMerger
            public C8557 read(C8562 c8562, IndexMap indexMap, int i) {
                ByteBuffer byteBuffer = c8562.f23889;
                return indexMap.adjust(new C8557(c8562.f23887, byteBuffer.getInt(), byteBuffer.getInt(), byteBuffer.getInt()));
            }

            @Override // com.android.dx.merge.DexMerger.IdMerger
            public void updateIndex(int i, IndexMap indexMap, int i2, int i3) {
                if (i3 < 0 || i3 > 65535) {
                    throw new DexIndexOverflowException(AbstractC6133.m11556(i3, "proto ID not in [0, 0xffff]: "));
                }
                indexMap.protoIds[i2] = (short) i3;
            }

            @Override // com.android.dx.merge.DexMerger.IdMerger
            public void write(C8557 c8557) {
                C8562 c8562 = DexMerger.this.idsDefsOut;
                c8562.writeInt(c8557.f23868);
                c8562.writeInt(c8557.f23869);
                c8562.writeInt(c8557.f23867);
            }
        }.mergeSorted();
    }

    private void mergeStringIds() {
        new IdMerger<String>(this.idsDefsOut) { // from class: com.android.dx.merge.DexMerger.1
            @Override // com.android.dx.merge.DexMerger.IdMerger
            public C8552 getSection(C8551 c8551) {
                return c8551.f23831;
            }

            @Override // com.android.dx.merge.DexMerger.IdMerger
            public void updateIndex(int i, IndexMap indexMap, int i2, int i3) {
                indexMap.stringIds[i2] = i3;
            }

            @Override // com.android.dx.merge.DexMerger.IdMerger
            public void write(String str) {
                DexMerger.this.contentsOut.f23844.f23852++;
                DexMerger.this.idsDefsOut.writeInt(DexMerger.this.stringDataOut.f23889.position());
                C8562 c8562 = DexMerger.this.stringDataOut;
                c8562.getClass();
                try {
                    c8562.m14107(str.length());
                    c8562.write(AbstractC3064.m6764(str));
                    c8562.writeByte(0);
                } catch (UTFDataFormatException unused) {
                    C5553.m10812();
                }
            }

            @Override // com.android.dx.merge.DexMerger.IdMerger
            public String read(C8562 c8562, IndexMap indexMap, int i) {
                return c8562.m14102();
            }
        }.mergeSorted();
    }

    private void mergeTypeIds() {
        new IdMerger<Integer>(this.idsDefsOut) { // from class: com.android.dx.merge.DexMerger.2
            @Override // com.android.dx.merge.DexMerger.IdMerger
            public C8552 getSection(C8551 c8551) {
                return c8551.f23830;
            }

            @Override // com.android.dx.merge.DexMerger.IdMerger
            public Integer read(C8562 c8562, IndexMap indexMap, int i) {
                return Integer.valueOf(indexMap.adjustString(c8562.f23889.getInt()));
            }

            @Override // com.android.dx.merge.DexMerger.IdMerger
            public void updateIndex(int i, IndexMap indexMap, int i2, int i3) {
                if (i3 < 0 || i3 > 65535) {
                    throw new DexIndexOverflowException(AbstractC6133.m11556(i3, "type ID not in [0, 0xffff]: "));
                }
                indexMap.typeIds[i2] = (short) i3;
            }

            @Override // com.android.dx.merge.DexMerger.IdMerger
            public void write(Integer num) {
                DexMerger.this.idsDefsOut.writeInt(num.intValue());
            }
        }.mergeSorted();
    }

    private void mergeTypeLists() {
        new IdMerger<C8553>(this.typeListOut) { // from class: com.android.dx.merge.DexMerger.3
            @Override // com.android.dx.merge.DexMerger.IdMerger
            public C8552 getSection(C8551 c8551) {
                return c8551.f23847;
            }

            @Override // com.android.dx.merge.DexMerger.IdMerger
            public C8553 read(C8562 c8562, IndexMap indexMap, int i) {
                return indexMap.adjustTypeList(c8562.m14101());
            }

            @Override // com.android.dx.merge.DexMerger.IdMerger
            public void updateIndex(int i, IndexMap indexMap, int i2, int i3) {
                indexMap.putTypeListOffset(i, DexMerger.this.typeListOut.f23889.position());
            }

            @Override // com.android.dx.merge.DexMerger.IdMerger
            public void write(C8553 c8553) {
                C8562 c8562 = DexMerger.this.typeListOut;
                c8562.getClass();
                short[] sArr = c8553.f23856;
                c8562.writeInt(sArr.length);
                for (short s : sArr) {
                    c8562.m14106(s);
                }
                ByteBuffer byteBuffer = c8562.f23889;
                while ((byteBuffer.position() & 3) != 0) {
                    byteBuffer.put((byte) 0);
                }
            }
        }.mergeUnsorted();
    }

    private static void printUsage() {
        System.out.println("Usage: DexMerger <out.dex> <a.dex> <b.dex> ...");
        System.out.println();
        System.out.println("If a class is defined in several dex, the class found in the first dex will be used.");
    }

    private void readSortableTypes(SortableType[] sortableTypeArr, C8563 c8563, IndexMap indexMap) {
        c8563.getClass();
        Iterator it = !c8563.f23896.f23846.m14090() ? Collections.EMPTY_SET.iterator() : new C3348(c8563);
        while (it.hasNext()) {
            C8545 c8545 = (C8545) it.next();
            SortableType sortableTypeAdjust = indexMap.adjust(new SortableType(c8563, indexMap, c8545));
            int typeIndex = sortableTypeAdjust.getTypeIndex();
            if (sortableTypeArr[typeIndex] == null) {
                sortableTypeArr[typeIndex] = sortableTypeAdjust;
            } else if (this.collisionPolicy != CollisionPolicy.KEEP_FIRST) {
                throw new DexException("Multiple dex files define ".concat((String) c8563.f23892.get(c8545.f23801)));
            }
        }
    }

    private void transformAnnotationDirectories(C8563 c8563, IndexMap indexMap) {
        C8552 c8552 = c8563.f23896.f23833;
        if (c8552.m14090()) {
            C8562 c8562M14112 = c8563.m14112(c8552.f23853);
            for (int i = 0; i < c8552.f23852; i++) {
                transformAnnotationDirectory(c8562M14112, indexMap);
            }
        }
    }

    private void transformAnnotationDirectory(C8562 c8562, IndexMap indexMap) {
        this.contentsOut.f23833.f23852++;
        this.annotationsDirectoryOut.m14104();
        indexMap.putAnnotationDirectoryOffset(c8562.f23889.position(), this.annotationsDirectoryOut.f23889.position());
        ByteBuffer byteBuffer = c8562.f23889;
        this.annotationsDirectoryOut.writeInt(indexMap.adjustAnnotationSet(byteBuffer.getInt()));
        int i = byteBuffer.getInt();
        this.annotationsDirectoryOut.writeInt(i);
        int i2 = byteBuffer.getInt();
        this.annotationsDirectoryOut.writeInt(i2);
        int i3 = byteBuffer.getInt();
        this.annotationsDirectoryOut.writeInt(i3);
        for (int i4 = 0; i4 < i; i4++) {
            this.annotationsDirectoryOut.writeInt(indexMap.adjustField(byteBuffer.getInt()));
            this.annotationsDirectoryOut.writeInt(indexMap.adjustAnnotationSet(byteBuffer.getInt()));
        }
        for (int i5 = 0; i5 < i2; i5++) {
            this.annotationsDirectoryOut.writeInt(indexMap.adjustMethod(byteBuffer.getInt()));
            this.annotationsDirectoryOut.writeInt(indexMap.adjustAnnotationSet(byteBuffer.getInt()));
        }
        for (int i6 = 0; i6 < i3; i6++) {
            this.annotationsDirectoryOut.writeInt(indexMap.adjustMethod(byteBuffer.getInt()));
            this.annotationsDirectoryOut.writeInt(indexMap.adjustAnnotationSetRefList(byteBuffer.getInt()));
        }
    }

    private void transformAnnotationSet(IndexMap indexMap, C8562 c8562) {
        this.contentsOut.f23840.f23852++;
        this.annotationSetOut.m14104();
        indexMap.putAnnotationSetOffset(c8562.f23889.position(), this.annotationSetOut.f23889.position());
        ByteBuffer byteBuffer = c8562.f23889;
        int i = byteBuffer.getInt();
        this.annotationSetOut.writeInt(i);
        for (int i2 = 0; i2 < i; i2++) {
            this.annotationSetOut.writeInt(indexMap.adjustAnnotation(byteBuffer.getInt()));
        }
    }

    private void transformAnnotationSetRefList(IndexMap indexMap, C8562 c8562) {
        this.contentsOut.f23848.f23852++;
        this.annotationSetRefListOut.m14104();
        indexMap.putAnnotationSetRefListOffset(c8562.f23889.position(), this.annotationSetRefListOut.f23889.position());
        ByteBuffer byteBuffer = c8562.f23889;
        int i = byteBuffer.getInt();
        this.annotationSetRefListOut.writeInt(i);
        for (int i2 = 0; i2 < i; i2++) {
            this.annotationSetRefListOut.writeInt(indexMap.adjustAnnotationSet(byteBuffer.getInt()));
        }
    }

    private void transformAnnotationSetRefLists(C8563 c8563, IndexMap indexMap) {
        C8552 c8552 = c8563.f23896.f23848;
        if (c8552.m14090()) {
            C8562 c8562M14112 = c8563.m14112(c8552.f23853);
            for (int i = 0; i < c8552.f23852; i++) {
                transformAnnotationSetRefList(indexMap, c8562M14112);
            }
        }
    }

    private void transformAnnotationSets(C8563 c8563, IndexMap indexMap) {
        C8552 c8552 = c8563.f23896.f23840;
        if (c8552.m14090()) {
            C8562 c8562M14112 = c8563.m14112(c8552.f23853);
            for (int i = 0; i < c8552.f23852; i++) {
                transformAnnotationSet(indexMap, c8562M14112);
            }
        }
    }

    private int[] transformCatchHandlers(IndexMap indexMap, C8561[] c8561Arr) {
        int iPosition = this.codeOut.f23889.position();
        this.codeOut.m14107(c8561Arr.length);
        int[] iArr = new int[c8561Arr.length];
        for (int i = 0; i < c8561Arr.length; i++) {
            iArr[i] = this.codeOut.f23889.position() - iPosition;
            transformEncodedCatchHandler(c8561Arr[i], indexMap);
        }
        return iArr;
    }

    private void transformClassData(C8563 c8563, C8546 c8546, IndexMap indexMap) {
        this.contentsOut.f23839.f23852++;
        C8548[] c8548Arr = c8546.f23811;
        C8548[] c8548Arr2 = c8546.f23810;
        C8547[] c8547Arr = c8546.f23809;
        C8547[] c8547Arr2 = c8546.f23808;
        this.classDataOut.m14107(c8548Arr.length);
        this.classDataOut.m14107(c8548Arr2.length);
        this.classDataOut.m14107(c8547Arr.length);
        this.classDataOut.m14107(c8547Arr2.length);
        transformFields(indexMap, c8548Arr);
        transformFields(indexMap, c8548Arr2);
        transformMethods(c8563, indexMap, c8547Arr);
        transformMethods(c8563, indexMap, c8547Arr2);
    }

    private void transformClassDef(C8563 c8563, C8545 c8545, IndexMap indexMap) {
        this.idsDefsOut.m14104();
        this.idsDefsOut.writeInt(c8545.f23801);
        this.idsDefsOut.writeInt(c8545.f23800);
        this.idsDefsOut.writeInt(c8545.f23799);
        this.idsDefsOut.writeInt(c8545.f23798);
        this.idsDefsOut.writeInt(indexMap.adjustString(c8545.f23805));
        this.idsDefsOut.writeInt(indexMap.adjustAnnotationDirectory(c8545.f23804));
        int i = c8545.f23806;
        C8562 c8562 = this.idsDefsOut;
        if (i == 0) {
            c8562.writeInt(0);
        } else {
            c8562.writeInt(this.classDataOut.f23889.position());
            transformClassData(c8563, c8563.m14111(c8545), indexMap);
        }
        this.idsDefsOut.writeInt(indexMap.adjustEncodedArray(c8545.f23807));
    }

    private void transformCode(C8563 c8563, C8564 c8564, IndexMap indexMap) {
        this.contentsOut.f23843.f23852++;
        this.codeOut.m14104();
        this.codeOut.m14108(c8564.f23906);
        this.codeOut.m14108(c8564.f23905);
        this.codeOut.m14108(c8564.f23904);
        C8560[] c8560Arr = c8564.f23901;
        C8561[] c8561Arr = c8564.f23907;
        this.codeOut.m14108(c8560Arr.length);
        int i = c8564.f23903;
        C8562 c8562 = this.codeOut;
        if (i != 0) {
            c8562.writeInt(this.debugInfoOut.f23889.position());
            transformDebugInfoItem(c8563.m14112(i), indexMap);
        } else {
            c8562.writeInt(0);
        }
        short[] sArrTransform = this.instructionTransformer.transform(indexMap, c8564.f23902);
        this.codeOut.writeInt(sArrTransform.length);
        C8562 c85622 = this.codeOut;
        c85622.getClass();
        for (short s : sArrTransform) {
            c85622.m14106(s);
        }
        if (c8560Arr.length > 0) {
            if (sArrTransform.length % 2 == 1) {
                this.codeOut.m14106((short) 0);
            }
            C8562 c8562M14112 = this.dexOut.m14112(this.codeOut.f23889.position());
            C8562 c85623 = this.codeOut;
            int length = c8560Arr.length * 8;
            if (length < 0) {
                c85623.getClass();
                C5880.m11226();
            } else {
                ByteBuffer byteBuffer = c85623.f23889;
                transformTries(c8562M14112, c8560Arr, transformCatchHandlers(indexMap, c8561Arr));
            }
        }
    }

    private void transformDebugInfoItem(C8562 c8562, IndexMap indexMap) {
        this.contentsOut.f23841.f23852++;
        c8562.getClass();
        this.debugInfoOut.m14107(AbstractC3065.m6852(c8562));
        int iM6852 = AbstractC3065.m6852(c8562);
        this.debugInfoOut.m14107(iM6852);
        for (int i = 0; i < iM6852; i++) {
            this.debugInfoOut.m14107(indexMap.adjustString(AbstractC3065.m6852(c8562) - 1) + 1);
        }
        while (true) {
            byte b = c8562.f23889.get();
            this.debugInfoOut.writeByte(b);
            if (b != 9) {
                switch (b) {
                    case 0:
                        return;
                    case 1:
                        this.debugInfoOut.m14107(AbstractC3065.m6852(c8562));
                        break;
                    case 2:
                        this.debugInfoOut.m14105(AbstractC3065.m6856(c8562));
                        break;
                    case 3:
                    case 4:
                        this.debugInfoOut.m14107(AbstractC3065.m6852(c8562));
                        this.debugInfoOut.m14107(indexMap.adjustString(AbstractC3065.m6852(c8562) - 1) + 1);
                        this.debugInfoOut.m14107(indexMap.adjustType(AbstractC3065.m6852(c8562) - 1) + 1);
                        if (b == 4) {
                            this.debugInfoOut.m14107(indexMap.adjustString(AbstractC3065.m6852(c8562) - 1) + 1);
                        }
                        break;
                    case 5:
                    case 6:
                        this.debugInfoOut.m14107(AbstractC3065.m6852(c8562));
                        break;
                }
            } else {
                this.debugInfoOut.m14107(indexMap.adjustString(AbstractC3065.m6852(c8562) - 1) + 1);
            }
        }
    }

    private void transformEncodedCatchHandler(C8561 c8561, IndexMap indexMap) {
        int i = c8561.f23884;
        int[] iArr = c8561.f23886;
        int[] iArr2 = c8561.f23885;
        C8562 c8562 = this.codeOut;
        if (i != -1) {
            c8562.m14105(-iArr.length);
        } else {
            c8562.m14105(iArr.length);
        }
        for (int i2 = 0; i2 < iArr.length; i2++) {
            this.codeOut.m14107(indexMap.adjustType(iArr[i2]));
            this.codeOut.m14107(iArr2[i2]);
        }
        if (i != -1) {
            this.codeOut.m14107(i);
        }
    }

    private void transformFields(IndexMap indexMap, C8548[] c8548Arr) {
        int length = c8548Arr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            C8548 c8548 = c8548Arr[i];
            int iAdjustField = indexMap.adjustField(c8548.f23816);
            this.classDataOut.m14107(iAdjustField - i2);
            this.classDataOut.m14107(c8548.f23815);
            i++;
            i2 = iAdjustField;
        }
    }

    private void transformMethods(C8563 c8563, IndexMap indexMap, C8547[] c8547Arr) {
        int length = c8547Arr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            C8547 c8547 = c8547Arr[i];
            int iAdjustMethod = indexMap.adjustMethod(c8547.f23814);
            this.classDataOut.m14107(iAdjustMethod - i2);
            this.classDataOut.m14107(c8547.f23813);
            if (c8547.f23812 == 0) {
                this.classDataOut.m14107(0);
            } else {
                ByteBuffer byteBuffer = this.codeOut.f23889;
                while ((byteBuffer.position() & 3) != 0) {
                    byteBuffer.put((byte) 0);
                }
                this.classDataOut.m14107(this.codeOut.f23889.position());
                transformCode(c8563, c8563.m14110(c8547), indexMap);
            }
            i++;
            i2 = iAdjustMethod;
        }
    }

    private void transformStaticValues(C8562 c8562, IndexMap indexMap) {
        this.contentsOut.f23834.f23852++;
        indexMap.putEncodedArrayValueOffset(c8562.f23889.position(), this.encodedArrayOut.f23889.position());
        ByteBuffer byteBuffer = c8562.f23889;
        int iPosition = byteBuffer.position();
        new C8554(c8562, 28).m14097();
        byte[] bArr = new byte[byteBuffer.position() - iPosition];
        byteBuffer.get(bArr);
        this.encodedArrayOut.write(indexMap.adjustEncodedArray(new C8555(bArr)).f23862);
    }

    private void transformTries(C8562 c8562, C8560[] c8560Arr, int[] iArr) {
        for (C8560 c8560 : c8560Arr) {
            c8562.writeInt(c8560.f23882);
            c8562.m14108(c8560.f23881);
            c8562.m14108(iArr[c8560.f23880]);
        }
    }

    private void unionAnnotationSetsAndDirectories() {
        int i = 0;
        int i2 = 0;
        while (true) {
            C8563[] c8563Arr = this.dexes;
            if (i2 >= c8563Arr.length) {
                break;
            }
            transformAnnotationSets(c8563Arr[i2], this.indexMaps[i2]);
            i2++;
        }
        int i3 = 0;
        while (true) {
            C8563[] c8563Arr2 = this.dexes;
            if (i3 >= c8563Arr2.length) {
                break;
            }
            transformAnnotationSetRefLists(c8563Arr2[i3], this.indexMaps[i3]);
            i3++;
        }
        int i4 = 0;
        while (true) {
            C8563[] c8563Arr3 = this.dexes;
            if (i4 >= c8563Arr3.length) {
                break;
            }
            transformAnnotationDirectories(c8563Arr3[i4], this.indexMaps[i4]);
            i4++;
        }
        while (true) {
            C8563[] c8563Arr4 = this.dexes;
            if (i >= c8563Arr4.length) {
                return;
            }
            transformStaticValues(c8563Arr4[i], this.indexMaps[i]);
            i++;
        }
    }

    public C8563 merge() {
        C8563[] c8563Arr = this.dexes;
        int i = 0;
        if (c8563Arr.length == 1) {
            return c8563Arr[0];
        }
        if (c8563Arr.length == 0) {
            return null;
        }
        long jNanoTime = System.nanoTime();
        C8563 c8563MergeDexes = mergeDexes();
        WriterSizes writerSizes = new WriterSizes(this);
        int size = this.writerSizes.size() - writerSizes.size();
        if (size > this.compactWasteThreshold) {
            c8563MergeDexes = new DexMerger(new C8563[]{this.dexOut, new C8563(0)}, CollisionPolicy.FAIL, this.context, writerSizes).mergeDexes();
            this.context.out.printf("Result compacted from %.1fKiB to %.1fKiB to save %.1fKiB%n", Float.valueOf(this.dexOut.f23897.capacity() / 1024.0f), Float.valueOf(c8563MergeDexes.f23897.capacity() / 1024.0f), Float.valueOf(size / 1024.0f));
        }
        long jNanoTime2 = System.nanoTime() - jNanoTime;
        while (true) {
            int length = this.dexes.length;
            DxContext dxContext = this.context;
            if (i >= length) {
                dxContext.out.printf("Result is %d defs/%.1fKiB. Took %.1fs%n", Integer.valueOf(c8563MergeDexes.f23896.f23846.f23852), Float.valueOf(c8563MergeDexes.f23897.capacity() / 1024.0f), Float.valueOf(jNanoTime2 / 1.0E9f));
                return c8563MergeDexes;
            }
            PrintStream printStream = dxContext.out;
            int i2 = i + 1;
            printStream.printf("Merged dex #%d (%d defs/%.1fKiB)%n", Integer.valueOf(i2), Integer.valueOf(this.dexes[i].f23896.f23846.f23852), Float.valueOf(this.dexes[i].f23897.capacity() / 1024.0f));
            i = i2;
        }
    }

    public void setCompactWasteThreshold(int i) {
        this.compactWasteThreshold = i;
    }

    private void transformStaticValues(C8563 c8563, IndexMap indexMap) {
        C8552 c8552 = c8563.f23896.f23834;
        if (c8552.m14090()) {
            C8562 c8562M14112 = c8563.m14112(c8552.f23853);
            for (int i = 0; i < c8552.f23852; i++) {
                transformStaticValues(c8562M14112, indexMap);
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
    public static class WriterSizes {
        private int annotation;
        private int annotationsDirectory;
        private int annotationsSet;
        private int annotationsSetRefList;
        private int classData;
        private int code;
        private int debugInfo;
        private int encodedArray;
        private int header;
        private int idsDefs;
        private int mapList;
        private int stringData;
        private int typeList;

        public WriterSizes(DexMerger dexMerger) {
            this.header = 112;
            this.header = dexMerger.headerOut.m14099();
            this.idsDefs = dexMerger.idsDefsOut.m14099();
            this.mapList = dexMerger.mapListOut.m14099();
            this.typeList = dexMerger.typeListOut.m14099();
            this.classData = dexMerger.classDataOut.m14099();
            this.code = dexMerger.codeOut.m14099();
            this.stringData = dexMerger.stringDataOut.m14099();
            this.debugInfo = dexMerger.debugInfoOut.m14099();
            this.encodedArray = dexMerger.encodedArrayOut.m14099();
            this.annotationsDirectory = dexMerger.annotationsDirectoryOut.m14099();
            this.annotationsSet = dexMerger.annotationSetOut.m14099();
            this.annotationsSetRefList = dexMerger.annotationSetRefListOut.m14099();
            this.annotation = dexMerger.annotationOut.m14099();
            fourByteAlign();
        }

        private void fourByteAlign() {
            this.header = fourByteAlign(this.header);
            this.idsDefs = fourByteAlign(this.idsDefs);
            this.mapList = fourByteAlign(this.mapList);
            this.typeList = fourByteAlign(this.typeList);
            this.classData = fourByteAlign(this.classData);
            this.code = fourByteAlign(this.code);
            this.stringData = fourByteAlign(this.stringData);
            this.debugInfo = fourByteAlign(this.debugInfo);
            this.encodedArray = fourByteAlign(this.encodedArray);
            this.annotationsDirectory = fourByteAlign(this.annotationsDirectory);
            this.annotationsSet = fourByteAlign(this.annotationsSet);
            this.annotationsSetRefList = fourByteAlign(this.annotationsSetRefList);
            this.annotation = fourByteAlign(this.annotation);
        }

        private void plus(C8551 c8551, boolean z) {
            int i = this.idsDefs;
            C8552 c8552 = c8551.f23831;
            C8552 c85522 = c8551.f23841;
            C8552 c85523 = c8551.f23842;
            C8552 c85524 = c8551.f23834;
            C8552 c85525 = c8551.f23839;
            C8552 c85526 = c8551.f23843;
            this.idsDefs = AbstractC6133.m11541(c8551.f23846.f23852, 32, (c8551.f23827.f23852 * 8) + (c8551.f23828.f23852 * 8) + (c8551.f23829.f23852 * 12) + (c8551.f23830.f23852 * 4) + (c8552.f23852 * 4), i);
            this.mapList = (c8551.f23837.length * 12) + 4;
            this.typeList += fourByteAlign(c8551.f23847.f23851);
            this.stringData += c8551.f23844.f23851;
            this.annotationsDirectory += c8551.f23833.f23851;
            this.annotationsSet += c8551.f23840.f23851;
            this.annotationsSetRefList += c8551.f23848.f23851;
            int i2 = this.code;
            if (z) {
                this.code = i2 + c85526.f23851;
                this.classData += c85525.f23851;
                this.encodedArray += c85524.f23851;
                this.annotation += c85523.f23851;
                this.debugInfo += c85522.f23851;
                return;
            }
            this.code = i2 + ((int) Math.ceil(((double) c85526.f23851) * 1.25d));
            this.classData += (int) Math.ceil(((double) c85525.f23851) * 1.67d);
            this.encodedArray = (c85524.f23851 * 2) + this.encodedArray;
            this.annotation += (int) Math.ceil(c85523.f23851 * 2);
            this.debugInfo = AbstractC6133.m11541(c85522.f23851, 2, 8, this.debugInfo);
        }

        public int size() {
            return this.header + this.idsDefs + this.mapList + this.typeList + this.classData + this.code + this.stringData + this.debugInfo + this.encodedArray + this.annotationsDirectory + this.annotationsSet + this.annotationsSetRefList + this.annotation;
        }

        private static int fourByteAlign(int i) {
            return (i + 3) & (-4);
        }

        public WriterSizes(C8563[] c8563Arr) {
            this.header = 112;
            for (C8563 c8563 : c8563Arr) {
                plus(c8563.f23896, false);
            }
            fourByteAlign();
        }
    }

    public DexMerger(C8563[] c8563Arr, CollisionPolicy collisionPolicy, DxContext dxContext) {
        this(c8563Arr, collisionPolicy, dxContext, new WriterSizes(c8563Arr));
    }
}
