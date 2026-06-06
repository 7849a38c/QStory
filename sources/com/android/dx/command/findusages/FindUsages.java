package com.android.dx.command.findusages;

import com.android.dx.io.CodeReader;
import com.android.dx.io.OpcodeInfo;
import com.android.dx.io.instructions.DecodedInstruction;
import com.google.protobuf.C3348;
import java.io.PrintWriter;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.regex.Pattern;
import p007.AbstractC6133;
import p292.C8545;
import p292.C8546;
import p292.C8547;
import p292.C8548;
import p292.C8553;
import p292.C8556;
import p292.C8558;
import p292.C8563;
import p292.C8565;

/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class FindUsages {
    private final CodeReader codeReader = new CodeReader();
    private C8545 currentClass;
    private C8547 currentMethod;
    private final C8563 dex;
    private final Set<Integer> fieldIds;
    private final Set<Integer> methodIds;
    private final PrintWriter out;

    public FindUsages(final C8563 c8563, String str, String str2, final PrintWriter printWriter) {
        this.dex = c8563;
        this.out = printWriter;
        HashSet<Integer> hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        Pattern patternCompile = Pattern.compile(str);
        Pattern patternCompile2 = Pattern.compile(str2);
        C8565 c8565 = c8563.f23894;
        for (int i = 0; i < c8565.size(); i++) {
            String str3 = (String) c8565.get(i);
            if (patternCompile.matcher(str3).matches()) {
                hashSet.add(Integer.valueOf(i));
            }
            if (patternCompile2.matcher(str3).matches()) {
                hashSet2.add(Integer.valueOf(i));
            }
        }
        if (hashSet.isEmpty() || hashSet2.isEmpty()) {
            this.fieldIds = null;
            this.methodIds = null;
            return;
        }
        this.methodIds = new HashSet();
        this.fieldIds = new HashSet();
        for (Integer num : hashSet) {
            num.intValue();
            int iBinarySearch = Collections.binarySearch(c8563.f23893, num);
            if (iBinarySearch >= 0) {
                this.methodIds.addAll(getMethodIds(c8563, hashSet2, iBinarySearch));
                this.fieldIds.addAll(getFieldIds(c8563, hashSet2, iBinarySearch));
            }
        }
        this.codeReader.setFieldVisitor(new CodeReader.Visitor(this) { // from class: com.android.dx.command.findusages.FindUsages.1
            final /* synthetic */ FindUsages this$0;

            {
                this.this$0 = this;
            }

            @Override // com.android.dx.io.CodeReader.Visitor
            public void visit(DecodedInstruction[] decodedInstructionArr, DecodedInstruction decodedInstruction) {
                int index = decodedInstruction.getIndex();
                if (this.this$0.fieldIds.contains(Integer.valueOf(index))) {
                    printWriter.println(this.this$0.location() + ": field reference " + c8563.f23898.get(index) + " (" + OpcodeInfo.getName(decodedInstruction.getOpcode()) + ")");
                }
            }
        });
        this.codeReader.setMethodVisitor(new CodeReader.Visitor(this) { // from class: com.android.dx.command.findusages.FindUsages.2
            final /* synthetic */ FindUsages this$0;

            {
                this.this$0 = this;
            }

            @Override // com.android.dx.io.CodeReader.Visitor
            public void visit(DecodedInstruction[] decodedInstructionArr, DecodedInstruction decodedInstruction) {
                int index = decodedInstruction.getIndex();
                if (this.this$0.methodIds.contains(Integer.valueOf(index))) {
                    printWriter.println(this.this$0.location() + ": method reference " + c8563.f23900.get(index) + " (" + OpcodeInfo.getName(decodedInstruction.getOpcode()) + ")");
                }
            }
        });
    }

    private Set<Integer> findAssignableTypes(C8563 c8563, int i) {
        C8553 c8553M14101;
        HashSet hashSet = new HashSet();
        hashSet.add(Integer.valueOf(i));
        c8563.getClass();
        Iterator it = !c8563.f23896.f23846.m14090() ? Collections.EMPTY_SET.iterator() : new C3348(c8563);
        while (it.hasNext()) {
            C8545 c8545 = (C8545) it.next();
            int i2 = c8545.f23799;
            int i3 = c8545.f23801;
            if (hashSet.contains(Integer.valueOf(i2))) {
                hashSet.add(Integer.valueOf(i3));
            } else {
                C8563 c85632 = c8545.f23803;
                int i4 = c8545.f23798;
                if (i4 == 0) {
                    c85632.getClass();
                    c8553M14101 = C8553.f23855;
                } else {
                    c8553M14101 = c85632.m14112(i4).m14101();
                }
                short[] sArr = c8553M14101.f23856;
                int length = sArr.length;
                int i5 = 0;
                while (true) {
                    if (i5 >= length) {
                        break;
                    }
                    if (hashSet.contains(Integer.valueOf(sArr[i5]))) {
                        hashSet.add(Integer.valueOf(i3));
                        break;
                    }
                    i5++;
                }
            }
        }
        return hashSet;
    }

    private Set<Integer> getFieldIds(C8563 c8563, Set<Integer> set, int i) {
        HashSet hashSet = new HashSet();
        int i2 = 0;
        for (C8558 c8558 : c8563.f23898) {
            if (set.contains(Integer.valueOf(c8558.f23871)) && i == c8558.f23872) {
                hashSet.add(Integer.valueOf(i2));
            }
            i2++;
        }
        return hashSet;
    }

    private Set<Integer> getMethodIds(C8563 c8563, Set<Integer> set, int i) {
        Set<Integer> setFindAssignableTypes = findAssignableTypes(c8563, i);
        HashSet hashSet = new HashSet();
        int i2 = 0;
        for (C8556 c8556 : c8563.f23900) {
            if (set.contains(Integer.valueOf(c8556.f23863)) && setFindAssignableTypes.contains(Integer.valueOf(c8556.f23864))) {
                hashSet.add(Integer.valueOf(i2));
            }
            i2++;
        }
        return hashSet;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String location() {
        String str = (String) this.dex.f23892.get(this.currentClass.f23801);
        C8547 c8547 = this.currentMethod;
        if (c8547 == null) {
            return str;
        }
        C8556 c8556 = (C8556) this.dex.f23900.get(c8547.f23814);
        StringBuilder sbM11553 = AbstractC6133.m11553(str, ".");
        sbM11553.append((String) this.dex.f23894.get(c8556.f23863));
        return sbM11553.toString();
    }

    public void findUsages() {
        if (this.fieldIds == null || this.methodIds == null) {
            return;
        }
        C8563 c8563 = this.dex;
        c8563.getClass();
        Iterator it = !c8563.f23896.f23846.m14090() ? Collections.EMPTY_SET.iterator() : new C3348(c8563);
        while (it.hasNext()) {
            C8545 c8545 = (C8545) it.next();
            this.currentClass = c8545;
            this.currentMethod = null;
            if (c8545.f23806 != 0) {
                C8546 c8546M14111 = this.dex.m14111(c8545);
                C8548[] c8548Arr = c8546M14111.f23811;
                int length = c8548Arr.length;
                C8548[] c8548Arr2 = c8546M14111.f23810;
                int length2 = length + c8548Arr2.length;
                C8548[] c8548Arr3 = new C8548[length2];
                System.arraycopy(c8548Arr, 0, c8548Arr3, 0, c8548Arr.length);
                System.arraycopy(c8548Arr2, 0, c8548Arr3, c8548Arr.length, c8548Arr2.length);
                for (int i = 0; i < length2; i++) {
                    int i2 = c8548Arr3[i].f23816;
                    if (this.fieldIds.contains(Integer.valueOf(i2))) {
                        this.out.println(location() + " field declared " + this.dex.f23898.get(i2));
                    }
                }
                C8547[] c8547Arr = c8546M14111.f23809;
                int length3 = c8547Arr.length;
                C8547[] c8547Arr2 = c8546M14111.f23808;
                int length4 = length3 + c8547Arr2.length;
                C8547[] c8547Arr3 = new C8547[length4];
                System.arraycopy(c8547Arr, 0, c8547Arr3, 0, c8547Arr.length);
                System.arraycopy(c8547Arr2, 0, c8547Arr3, c8547Arr.length, c8547Arr2.length);
                for (int i3 = 0; i3 < length4; i3++) {
                    C8547 c8547 = c8547Arr3[i3];
                    this.currentMethod = c8547;
                    int i4 = c8547.f23814;
                    if (this.methodIds.contains(Integer.valueOf(i4))) {
                        this.out.println(location() + " method declared " + this.dex.f23900.get(i4));
                    }
                    if (c8547.f23812 != 0) {
                        this.codeReader.visitAll(this.dex.m14110(c8547).f23902);
                    }
                }
            }
        }
        this.currentClass = null;
        this.currentMethod = null;
    }
}
