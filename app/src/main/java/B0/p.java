package B0;

import android.text.Layout;
import android.text.TextUtils;
import android.util.Base64;
import java.io.Serializable;
import java.text.Bidi;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class p implements s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f۴۹۶a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Serializable f۴۹۷b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f۴۹۸c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f۴۹۹d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f۵۰۰e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f۵۰۱f;

    public p(C۰۰۳۴f r38, J j3, List list, N0.b bVar, G0.o oVar) {
        t tVar;
        String strSubstring;
        int i3;
        int i4;
        C۰۰۳۴f r3 = r38;
        this.f۴۹۸c = r3;
        this.f۴۹۹d = list;
        Y1.e[] eVarArr = Y1.e.f۶۷۶۰h;
        this.f۵۰۰e = X.k.D(new o(this, 1));
        this.f۵۰۱f = X.k.D(new o(this, 0));
        C۰۰۳۴f r5 = AbstractC۰۰۳۵g.f۴۶۷a;
        int length = r3.f۴۶۳a.length();
        List list2 = r3.f۴۶۵c;
        list2 = list2 == null ? Z1.w.f۶۸۷۷h : list2;
        ArrayList arrayList = new ArrayList();
        int size = list2.size();
        int i5 = 0;
        int i6 = 0;
        while (true) {
            tVar = j3.f۴۴۱b;
            if (i5 >= size) {
                break;
            }
            C۰۰۳۲d r12 = (C۰۰۳۲d) list2.get(i5);
            t tVar2 = (t) r12.f۴۵۹a;
            int i7 = r12.f۴۶۰b;
            if (i7 != i6) {
                arrayList.add(new C۰۰۳۲d(i6, i7, tVar));
            }
            t tVarA = tVar.a(tVar2);
            int i8 = r12.f۴۶۱c;
            arrayList.add(new C۰۰۳۲d(i7, i8, tVarA));
            i5++;
            i6 = i8;
        }
        if (i6 != length) {
            arrayList.add(new C۰۰۳۲d(i6, length, tVar));
        }
        if (arrayList.isEmpty()) {
            arrayList.add(new C۰۰۳۲d(0, 0, tVar));
        }
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size2 = arrayList.size();
        int i9 = 0;
        while (i9 < size2) {
            C۰۰۳۲d r9 = (C۰۰۳۲d) arrayList.get(i9);
            int i10 = r9.f۴۶۰b;
            int i11 = r9.f۴۶۱c;
            if (i10 != i11) {
                strSubstring = r3.f۴۶۳a.substring(i10, i11);
                p۰۴۵m2.j.e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
            } else {
                strSubstring = "";
            }
            C۰۰۳۴f r13 = new C۰۰۳۴f(strSubstring, AbstractC۰۰۳۵g.b(r3, i10, i11), null, null);
            t tVar3 = (t) r9.f۴۵۹a;
            if (M0.k.a(tVar3.f۵۱۳b, Integer.MIN_VALUE)) {
                tVar3 = new t(tVar3.f۵۱۲a, tVar.f۵۱۳b, tVar3.f۵۱۴c, tVar3.f۵۱۵d, tVar3.f۵۱۶e, tVar3.f۵۱۷f, tVar3.f۵۱۸g, tVar3.f۵۱۹h, tVar3.f۵۲۰i);
            }
            J j4 = new J(j3.f۴۴۰a, tVar.a(tVar3));
            List listA = r13.a();
            List list3 = this.f۴۹۹d;
            ArrayList arrayList3 = new ArrayList(list3.size());
            int size3 = list3.size();
            int i12 = 0;
            while (true) {
                i3 = r9.f۴۶۰b;
                if (i12 >= size3) {
                    break;
                }
                Object obj = list3.get(i12);
                C۰۰۳۲d r14 = (C۰۰۳۲d) obj;
                int i13 = i11;
                if (AbstractC۰۰۳۵g.c(i3, i13, r14.f۴۶۰b, r14.f۴۶۱c)) {
                    arrayList3.add(obj);
                }
                i12++;
                i11 = i13;
            }
            int i14 = i11;
            ArrayList arrayList4 = new ArrayList(arrayList3.size());
            int size4 = arrayList3.size();
            for (int i15 = 0; i15 < size4; i15++) {
                C۰۰۳۲d r10 = (C۰۰۳۲d) arrayList3.get(i15);
                int i16 = r10.f۴۶۰b;
                if (i3 > i16 || (i4 = r10.f۴۶۱c) > i14) {
                    throw new IllegalArgumentException("placeholder can not overlap with paragraph.".toString());
                }
                arrayList4.add(new C۰۰۳۲d(i16 - i3, i4 - i3, r10.f۴۵۹a));
            }
            r rVar = new r(new J0.d(strSubstring, j4, listA, arrayList4, oVar, bVar), i3, i14);
            ArrayList arrayList5 = arrayList2;
            arrayList5.add(rVar);
            i9++;
            size2 = size2;
            arrayList2 = arrayList5;
            arrayList = arrayList;
            r3 = r38;
        }
        this.f۴۹۷b = arrayList2;
    }

    @Override // B0.s
    public float a() {
        return ((Number) ((Y1.d) this.f۵۰۰e).getValue()).floatValue();
    }

    @Override // B0.s
    public boolean b() {
        ArrayList arrayList = (ArrayList) this.f۴۹۷b;
        int size = arrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            if (((r) arrayList.get(i3)).f۵۰۹a.b()) {
                return true;
            }
        }
        return false;
    }

    @Override // B0.s
    public float c() {
        return ((Number) ((Y1.d) this.f۵۰۱f).getValue()).floatValue();
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0078  */
    public Bidi d(int i3) {
        Bidi bidi;
        boolean[] zArr = (boolean[]) this.f۵۰۰e;
        boolean z3 = zArr[i3];
        ArrayList arrayList = (ArrayList) this.f۴۹۹d;
        if (z3) {
            return (Bidi) arrayList.get(i3);
        }
        ArrayList arrayList2 = (ArrayList) this.f۴۹۷b;
        int iIntValue = i3 == 0 ? 0 : ((Number) arrayList2.get(i3 - 1)).intValue();
        int iIntValue2 = ((Number) arrayList2.get(i3)).intValue();
        int i4 = iIntValue2 - iIntValue;
        char[] cArr = (char[]) this.f۵۰۱f;
        if (cArr == null || cArr.length < i4) {
            cArr = new char[i4];
        }
        char[] cArr2 = cArr;
        Layout layout = (Layout) this.f۴۹۸c;
        TextUtils.getChars(layout.getText(), iIntValue, iIntValue2, cArr2, 0);
        if (Bidi.requiresBidi(cArr2, 0, i4)) {
            bidi = new Bidi(cArr2, 0, null, 0, i4, layout.getParagraphDirection(layout.getLineForOffset(h(i3))) == -1 ? 1 : 0);
            if (bidi.getRunCount() == 1) {
                bidi = null;
            }
        } else {
            bidi = null;
        }
        arrayList.set(i3, bidi);
        zArr[i3] = true;
        if (bidi != null) {
            char[] cArr3 = (char[]) this.f۵۰۱f;
            cArr2 = cArr2 == cArr3 ? null : cArr3;
        }
        this.f۵۰۱f = cArr2;
        return bidi;
    }

    public float e(int i3, boolean z3) {
        Layout layout = (Layout) this.f۴۹۸c;
        int lineEnd = layout.getLineEnd(layout.getLineForOffset(i3));
        if (i3 > lineEnd) {
            i3 = lineEnd;
        }
        return z3 ? layout.getPrimaryHorizontal(i3) : layout.getSecondaryHorizontal(i3);
    }

    public float f(int i3, boolean z3, boolean z4) {
        int i4;
        int i5;
        int i6 = i3;
        if (!z4) {
            return e(i3, z3);
        }
        Layout layout = (Layout) this.f۴۹۸c;
        int iC = C0.B.c(layout, i6, z4);
        int lineStart = layout.getLineStart(iC);
        int lineEnd = layout.getLineEnd(iC);
        if (i6 != lineStart && i6 != lineEnd) {
            return e(i3, z3);
        }
        if (i6 == 0 || i6 == layout.getText().length()) {
            return e(i3, z3);
        }
        int iG = g(i6, z4);
        boolean z5 = layout.getParagraphDirection(layout.getLineForOffset(h(iG))) == -1;
        int i7 = i(lineEnd, lineStart);
        int iH = h(iG);
        int i8 = lineStart - iH;
        int i9 = i7 - iH;
        Bidi bidiD = d(iG);
        Bidi bidiCreateLineBidi = bidiD != null ? bidiD.createLineBidi(i8, i9) : null;
        if (bidiCreateLineBidi == null || bidiCreateLineBidi.getRunCount() == 1) {
            boolean zIsRtlCharAt = layout.isRtlCharAt(lineStart);
            if (z3 || z5 == zIsRtlCharAt) {
                z5 = !z5;
            }
            return i6 == lineStart ? z5 : !z5 ? layout.getLineLeft(iC) : layout.getLineRight(iC);
        }
        int runCount = bidiCreateLineBidi.getRunCount();
        C0.s[] sVarArr = new C0.s[runCount];
        for (int i10 = 0; i10 < runCount; i10++) {
            sVarArr[i10] = new C0.s(bidiCreateLineBidi.getRunStart(i10) + lineStart, bidiCreateLineBidi.getRunLimit(i10) + lineStart, bidiCreateLineBidi.getRunLevel(i10) % 2 == 1);
        }
        int runCount2 = bidiCreateLineBidi.getRunCount();
        byte[] bArr = new byte[runCount2];
        for (int i11 = 0; i11 < runCount2; i11++) {
            bArr[i11] = (byte) bidiCreateLineBidi.getRunLevel(i11);
        }
        Bidi.reorderVisually(bArr, 0, sVarArr, 0, runCount);
        if (i6 == lineStart) {
            int i12 = 0;
            while (true) {
                if (i12 >= runCount) {
                    i5 = -1;
                    break;
                }
                if (sVarArr[i12].f۷۰۴a == i6) {
                    i5 = i12;
                    break;
                }
                i12++;
            }
            boolean z6 = (z3 || z5 == sVarArr[i5].f۷۰۶c) ? !z5 : z5;
            if (i5 == 0 && z6) {
                return layout.getLineLeft(iC);
            }
            if (i5 != runCount - 1 || z6) {
                return z6 ? layout.getPrimaryHorizontal(sVarArr[i5 - 1].f۷۰۴a) : layout.getPrimaryHorizontal(sVarArr[i5 + 1].f۷۰۴a);
            }
            return layout.getLineRight(iC);
        }
        if (i6 > i7) {
            i6 = i(i6, lineStart);
        }
        int i13 = 0;
        while (true) {
            if (i13 >= runCount) {
                i4 = -1;
                break;
            }
            if (sVarArr[i13].f۷۰۵b == i6) {
                i4 = i13;
                break;
            }
            i13++;
        }
        boolean z7 = (z3 || z5 == sVarArr[i4].f۷۰۶c) ? z5 : !z5;
        if (i4 == 0 && z7) {
            return layout.getLineLeft(iC);
        }
        if (i4 != runCount - 1 || z7) {
            return z7 ? layout.getPrimaryHorizontal(sVarArr[i4 - 1].f۷۰۵b) : layout.getPrimaryHorizontal(sVarArr[i4 + 1].f۷۰۵b);
        }
        return layout.getLineRight(iC);
    }

    public int g(int i3, boolean z3) {
        int i4;
        ArrayList arrayList = (ArrayList) this.f۴۹۷b;
        Integer numValueOf = Integer.valueOf(i3);
        int size = arrayList.size();
        p۰۴۵m2.j.f(arrayList, "<this>");
        int size2 = arrayList.size();
        if (size < 0) {
            throw new IllegalArgumentException(A.k.e(size, "fromIndex (0) is greater than toIndex (", ")."));
        }
        if (size > size2) {
            throw new IndexOutOfBoundsException("toIndex (" + size + ") is greater than size (" + size2 + ").");
        }
        int i5 = size - 1;
        int i6 = 0;
        while (true) {
            if (i6 > i5) {
                i4 = -(i6 + 1);
                break;
            }
            i4 = (i6 + i5) >>> 1;
            int iV = X.k.v((Comparable) arrayList.get(i4), numValueOf);
            if (iV >= 0) {
                if (iV <= 0) {
                    break;
                }
                i5 = i4 - 1;
            } else {
                i6 = i4 + 1;
            }
        }
        int i7 = i4 < 0 ? -(i4 + 1) : i4 + 1;
        if (z3 && i7 > 0) {
            int i8 = i7 - 1;
            if (i3 == ((Number) arrayList.get(i8)).intValue()) {
                return i8;
            }
        }
        return i7;
    }

    public int h(int i3) {
        if (i3 == 0) {
            return 0;
        }
        return ((Number) ((ArrayList) this.f۴۹۷b).get(i3 - 1)).intValue();
    }

    public int i(int i3, int i4) {
        while (i3 > i4) {
            char cCharAt = ((Layout) this.f۴۹۸c).getText().charAt(i3 - 1);
            if (cCharAt != ' ' && cCharAt != '\n' && cCharAt != 5760 && ((p۰۴۵m2.j.g(cCharAt, 8192) < 0 || p۰۴۵m2.j.g(cCharAt, 8202) > 0 || cCharAt == 8199) && cCharAt != 8287 && cCharAt != 12288)) {
                break;
            }
            i3--;
        }
        return i3;
    }

    public String toString() {
        switch (this.f۴۹۶a) {
            case 2:
                StringBuilder sb = new StringBuilder();
                sb.append("FontRequest {mProviderAuthority: " + ((String) this.f۴۹۸c) + ", mProviderPackage: " + ((String) this.f۵۰۰e) + ", mQuery: " + ((String) this.f۵۰۱f) + ", mCertificates:");
                int i3 = 0;
                while (true) {
                    List list = this.f۴۹۹d;
                    if (i3 >= list.size()) {
                        sb.append("}mCertificatesArray: 0");
                        return sb.toString();
                    }
                    sb.append(" [");
                    List list2 = (List) list.get(i3);
                    for (int i4 = 0; i4 < list2.size(); i4++) {
                        sb.append(" \"");
                        sb.append(Base64.encodeToString((byte[]) list2.get(i4), 0));
                        sb.append("\"");
                    }
                    sb.append(" ]");
                    i3++;
                }
                break;
            default:
                return super.toString();
        }
    }

    public p(Layout layout) {
        this.f۴۹۸c = layout;
        ArrayList arrayList = new ArrayList();
        int length = 0;
        do {
            int iE = p۰۷۱u2.g.E(((Layout) this.f۴۹۸c).getText(), '\n', length, false, 4);
            length = iE < 0 ? ((Layout) this.f۴۹۸c).getText().length() : iE + 1;
            arrayList.add(Integer.valueOf(length));
        } while (length < ((Layout) this.f۴۹۸c).getText().length());
        this.f۴۹۷b = arrayList;
        int size = arrayList.size();
        ArrayList arrayList2 = new ArrayList(size);
        for (int i3 = 0; i3 < size; i3++) {
            arrayList2.add(null);
        }
        this.f۴۹۹d = arrayList2;
        this.f۵۰۰e = new boolean[((ArrayList) this.f۴۹۷b).size()];
        ((ArrayList) this.f۴۹۷b).size();
    }

    public p(String str, String str2, String str3, List list) {
        str.getClass();
        this.f۴۹۸c = str;
        str2.getClass();
        this.f۵۰۰e = str2;
        this.f۵۰۱f = str3;
        list.getClass();
        this.f۴۹۹d = list;
        this.f۴۹۷b = str + "-" + str2 + "-" + str3;
    }
}
