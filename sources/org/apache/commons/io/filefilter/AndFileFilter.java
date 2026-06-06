package org.apache.commons.io.filefilter;

import bsh.C2663;
import java.io.File;
import java.io.Serializable;
import java.nio.file.FileVisitResult;
import java.nio.file.Path;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.stream.Stream;
import p359.AbstractC8922;
import p359.C8919;
import p359.C8920;
import p359.C8921;
import p359.InterfaceC8918;

/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public class AndFileFilter extends AbstractC8922 implements Serializable {
    private static final long serialVersionUID = 7215974688563965257L;
    private final List<InterfaceC8918> fileFilters;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AndFileFilter(InterfaceC8918... interfaceC8918Arr) {
        this(interfaceC8918Arr.length);
        Objects.requireNonNull(interfaceC8918Arr, "fileFilters");
        addFileFilter(interfaceC8918Arr);
    }

    private boolean isEmpty() {
        return this.fileFilters.isEmpty();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$accept$0(File file, InterfaceC8918 interfaceC8918) {
        return interfaceC8918.accept(file);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$accept$1(File file, String str, InterfaceC8918 interfaceC8918) {
        return interfaceC8918.accept(file, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$accept$2(Path path, BasicFileAttributes basicFileAttributes, InterfaceC8918 interfaceC8918) {
        return interfaceC8918.accept(path, basicFileAttributes) == FileVisitResult.CONTINUE;
    }

    @Override // p359.InterfaceC8918
    public FileVisitResult accept(Path path, BasicFileAttributes basicFileAttributes) {
        return isEmpty() ? FileVisitResult.TERMINATE : AbstractC8922.toDefaultFileVisitResult(this.fileFilters.stream().allMatch(new C8921(path, basicFileAttributes, 0)));
    }

    public void addFileFilter(InterfaceC8918... interfaceC8918Arr) {
        Objects.requireNonNull(interfaceC8918Arr, "fileFilters");
        Stream.of((Object[]) interfaceC8918Arr).forEach(new C2663(this, 5));
    }

    @Override // p359.InterfaceC8918
    public InterfaceC8918 and(InterfaceC8918 interfaceC8918) {
        return new AndFileFilter(this, interfaceC8918);
    }

    public List<InterfaceC8918> getFileFilters() {
        return Collections.unmodifiableList(this.fileFilters);
    }

    @Override // p359.InterfaceC8918, java.nio.file.PathMatcher
    public /* bridge */ /* synthetic */ boolean matches(Path path) {
        return super.matches(path);
    }

    @Override // p359.InterfaceC8918
    public InterfaceC8918 negate() {
        return new NotFileFilter(this);
    }

    public InterfaceC8918 or(InterfaceC8918 interfaceC8918) {
        return new OrFileFilter(this, interfaceC8918);
    }

    public boolean removeFileFilter(InterfaceC8918 interfaceC8918) {
        return this.fileFilters.remove(interfaceC8918);
    }

    public void setFileFilters(List<InterfaceC8918> list) {
        this.fileFilters.clear();
        this.fileFilters.addAll(list);
    }

    @Override // p359.AbstractC8922
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("(");
        append(this.fileFilters, sb);
        sb.append(")");
        return sb.toString();
    }

    private AndFileFilter(ArrayList<InterfaceC8918> arrayList) {
        Objects.requireNonNull(arrayList, "initialList");
        this.fileFilters = arrayList;
    }

    private AndFileFilter(int i) {
        this((ArrayList<InterfaceC8918>) new ArrayList(i));
    }

    public AndFileFilter() {
        this(0);
    }

    public AndFileFilter(InterfaceC8918 interfaceC8918, InterfaceC8918 interfaceC89182) {
        this(2);
        addFileFilter(interfaceC8918);
        addFileFilter(interfaceC89182);
    }

    public void addFileFilter(InterfaceC8918 interfaceC8918) {
        List<InterfaceC8918> list = this.fileFilters;
        Objects.requireNonNull(interfaceC8918, "fileFilter");
        list.add(interfaceC8918);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AndFileFilter(List<InterfaceC8918> list) {
        this((ArrayList<InterfaceC8918>) new ArrayList(list));
        Objects.requireNonNull(list, "fileFilters");
    }

    @Override // p359.AbstractC8922, p359.InterfaceC8918, java.io.FilenameFilter
    public boolean accept(File file, String str) {
        return !isEmpty() && this.fileFilters.stream().allMatch(new C8919(str, file, 0));
    }

    @Override // p359.AbstractC8922, p359.InterfaceC8918, java.io.FileFilter
    public boolean accept(File file) {
        return !isEmpty() && this.fileFilters.stream().allMatch(new C8920(file, 0));
    }
}
