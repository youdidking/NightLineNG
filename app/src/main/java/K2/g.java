package K2;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.LinkedHashMap;
import java.util.TimeZone;
import java.util.regex.Matcher;

/* JADX INFO: loaded from: classes.dex */
public final class g extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f۴۳۶۳a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f۴۳۶۴b;

    @Override // K2.d
    public final Object b(S2.d dVar) {
        char c3;
        int i3;
        double d3;
        int i4;
        String strSubstring;
        TimeZone timeZone;
        int i5 = 8;
        switch (this.f۴۳۶۳a) {
            case 0:
                int i6 = 0;
                ((i) this.f۴۳۶۴b).getClass();
                char[] charArray = ((S2.g) dVar).f۶۴۱۵g.replaceAll("\\s", "").toCharArray();
                char[] cArr = N2.a.f۴۷۰۴a;
                int length = charArray.length;
                if (length % 4 != 0) {
                    throw new IllegalArgumentException("Length of Base64 encoded input string is not a multiple of 4.");
                }
                while (length > 0 && charArray[length - 1] == '=') {
                    length--;
                }
                int i7 = (length * 3) / 4;
                byte[] bArr = new byte[i7];
                int i8 = 0;
                while (i6 < length) {
                    char c4 = charArray[i6];
                    int i9 = i6 + 2;
                    char c5 = charArray[i6 + 1];
                    char c6 = 'A';
                    if (i9 < length) {
                        i6 += 3;
                        c3 = charArray[i9];
                    } else {
                        i6 = i9;
                        c3 = 'A';
                    }
                    if (i6 < length) {
                        c6 = charArray[i6];
                        i6++;
                    }
                    if (c4 > 127 || c5 > 127 || c3 > 127 || c6 > 127) {
                        throw new IllegalArgumentException("Illegal character in Base64 encoded data.");
                    }
                    byte[] bArr2 = N2.a.f۴۷۰۵b;
                    byte b3 = bArr2[c4];
                    byte b4 = bArr2[c5];
                    byte b5 = bArr2[c3];
                    byte b6 = bArr2[c6];
                    if (b3 < 0 || b4 < 0 || b5 < 0 || b6 < 0) {
                        throw new IllegalArgumentException("Illegal character in Base64 encoded data.");
                    }
                    int i10 = (b3 << 2) | (b4 >>> 4);
                    int i11 = ((b4 & 15) << 4) | (b5 >>> 2);
                    int i12 = ((b5 & 3) << 6) | b6;
                    int i13 = i8 + 1;
                    bArr[i8] = (byte) i10;
                    if (i13 < i7) {
                        bArr[i13] = (byte) i11;
                        i13 = i8 + 2;
                    }
                    if (i13 < i7) {
                        i8 = i13 + 1;
                        bArr[i13] = (byte) i12;
                    } else {
                        i8 = i13;
                    }
                }
                return bArr;
            case 1:
                ((i) this.f۴۳۶۴b).getClass();
                return i.f۴۳۶۸p.get(((S2.g) dVar).f۶۴۱۵g.toLowerCase());
            case 2:
                ((i) this.f۴۳۶۴b).getClass();
                String strReplaceAll = ((S2.g) dVar).f۶۴۱۵g.replaceAll("_", "");
                if (strReplaceAll.isEmpty()) {
                    L2.a aVar = dVar.f۶۴۰۳b;
                    throw new J2.b("while constructing a float", aVar, "found empty value", aVar, null);
                }
                char cCharAt = strReplaceAll.charAt(0);
                if (cCharAt == '-') {
                    strReplaceAll = strReplaceAll.substring(1);
                    i3 = -1;
                } else {
                    if (cCharAt == '+') {
                        strReplaceAll = strReplaceAll.substring(1);
                    }
                    i3 = 1;
                }
                String lowerCase = strReplaceAll.toLowerCase();
                if (".inf".equals(lowerCase)) {
                    d3 = i3 == -1 ? Double.NEGATIVE_INFINITY : Double.POSITIVE_INFINITY;
                } else if (".nan".equals(lowerCase)) {
                    d3 = Double.NaN;
                } else {
                    if (strReplaceAll.indexOf(58) == -1) {
                        return Double.valueOf(Double.valueOf(strReplaceAll).doubleValue() * ((double) i3));
                    }
                    String[] strArrSplit = strReplaceAll.split(":");
                    int length2 = strArrSplit.length;
                    double d4 = 0.0d;
                    int i14 = 1;
                    for (int i15 = 0; i15 < length2; i15++) {
                        d4 += Double.parseDouble(strArrSplit[(length2 - i15) - 1]) * ((double) i14);
                        i14 *= 60;
                    }
                    d3 = ((double) i3) * d4;
                }
                return Double.valueOf(d3);
            case 3:
                i iVar = (i) this.f۴۳۶۴b;
                iVar.getClass();
                String strReplaceAll2 = ((S2.g) dVar).f۶۴۱۵g.replaceAll("_", "");
                if (strReplaceAll2.isEmpty()) {
                    L2.a aVar2 = dVar.f۶۴۰۳b;
                    throw new J2.b("while constructing an int", aVar2, "found empty value", aVar2, null);
                }
                char cCharAt2 = strReplaceAll2.charAt(0);
                if (cCharAt2 == '-') {
                    strReplaceAll2 = strReplaceAll2.substring(1);
                    i4 = -1;
                } else {
                    if (cCharAt2 == '+') {
                        strReplaceAll2 = strReplaceAll2.substring(1);
                    }
                    i4 = 1;
                }
                if ("0".equals(strReplaceAll2)) {
                    return 0;
                }
                if (strReplaceAll2.startsWith("0b")) {
                    strSubstring = strReplaceAll2.substring(2);
                    i5 = 2;
                } else if (strReplaceAll2.startsWith("0x")) {
                    strSubstring = strReplaceAll2.substring(2);
                    i5 = 16;
                } else {
                    if (!strReplaceAll2.startsWith("0")) {
                        if (strReplaceAll2.indexOf(58) != -1) {
                            String[] strArrSplit2 = strReplaceAll2.split(":");
                            int length3 = strArrSplit2.length;
                            int i16 = 0;
                            int i17 = 1;
                            for (int i18 = 0; i18 < length3; i18++) {
                                i16 = (int) ((Long.parseLong(strArrSplit2[(length3 - i18) - 1]) * ((long) i17)) + ((long) i16));
                                i17 *= 60;
                            }
                            strReplaceAll2 = String.valueOf(i16);
                        }
                        return i.d(iVar, i4, strReplaceAll2, 10);
                    }
                    strSubstring = strReplaceAll2.substring(1);
                }
                return i.d(iVar, i4, strSubstring, i5);
            case 4:
                if (dVar == null) {
                    return null;
                }
                ((i) this.f۴۳۶۴b).getClass();
                return null;
            case 5:
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                if (!(dVar instanceof S2.h)) {
                    throw new J2.b("while constructing an ordered map", dVar.f۶۴۰۳b, "expected a sequence, but found " + dVar.a(), dVar.f۶۴۰۳b, null);
                }
                for (S2.d dVar2 : ((S2.h) dVar).f۶۴۱۶g) {
                    if (!(dVar2 instanceof S2.c)) {
                        throw new J2.b("while constructing an ordered map", dVar.f۶۴۰۳b, "expected a mapping of length 1, but found " + dVar2.a(), dVar2.f۶۴۰۳b, null);
                    }
                    S2.c cVar = (S2.c) dVar2;
                    if (cVar.f۶۴۰۰g.size() != 1) {
                        throw new J2.b("while constructing an ordered map", dVar.f۶۴۰۳b, "expected a single mapping item, but found " + cVar.f۶۴۰۰g.size() + " items", cVar.f۶۴۰۳b, null);
                    }
                    S2.d dVar3 = ((S2.f) cVar.f۶۴۰۰g.get(0)).f۶۴۱۳a;
                    S2.d dVar4 = ((S2.f) cVar.f۶۴۰۰g.get(0)).f۶۴۱۴b;
                    i iVar2 = (i) this.f۴۳۶۴b;
                    linkedHashMap.put(iVar2.a(dVar3), iVar2.a(dVar4));
                }
                return linkedHashMap;
            case p۰۳۳j1.i.STRING_SET_FIELD_NUMBER /* 6 */:
                if (!(dVar instanceof S2.h)) {
                    throw new J2.b("while constructing pairs", dVar.f۶۴۰۳b, "expected a sequence, but found " + dVar.a(), dVar.f۶۴۰۳b, null);
                }
                S2.h hVar = (S2.h) dVar;
                ArrayList arrayList = new ArrayList(hVar.f۶۴۱۶g.size());
                for (S2.d dVar5 : hVar.f۶۴۱۶g) {
                    if (!(dVar5 instanceof S2.c)) {
                        throw new J2.b("while constructingpairs", dVar.f۶۴۰۳b, "expected a mapping of length 1, but found " + dVar5.a(), dVar5.f۶۴۰۳b, null);
                    }
                    S2.c cVar2 = (S2.c) dVar5;
                    if (cVar2.f۶۴۰۰g.size() != 1) {
                        throw new J2.b("while constructing pairs", dVar.f۶۴۰۳b, "expected a single mapping item, but found " + cVar2.f۶۴۰۰g.size() + " items", cVar2.f۶۴۰۳b, null);
                    }
                    S2.d dVar6 = ((S2.f) cVar2.f۶۴۰۰g.get(0)).f۶۴۱۳a;
                    S2.d dVar7 = ((S2.f) cVar2.f۶۴۰۰g.get(0)).f۶۴۱۴b;
                    i iVar3 = (i) this.f۴۳۶۴b;
                    arrayList.add(new Object[]{iVar3.a(dVar6), iVar3.a(dVar7)});
                }
                return arrayList;
            case p۰۳۳j1.i.DOUBLE_FIELD_NUMBER /* 7 */:
                ((i) this.f۴۳۶۴b).getClass();
                return ((S2.g) dVar).f۶۴۱۵g;
            default:
                String str = ((S2.g) dVar).f۶۴۱۵g;
                Matcher matcher = i.f۴۳۷۱s.matcher(str);
                if (matcher.matches()) {
                    String strGroup = matcher.group(1);
                    String strGroup2 = matcher.group(2);
                    String strGroup3 = matcher.group(3);
                    Calendar calendar = Calendar.getInstance(TimeZone.getTimeZone("UTC"));
                    this.f۴۳۶۴b = calendar;
                    calendar.clear();
                    ((Calendar) this.f۴۳۶۴b).set(1, Integer.parseInt(strGroup));
                    ((Calendar) this.f۴۳۶۴b).set(2, Integer.parseInt(strGroup2) - 1);
                    ((Calendar) this.f۴۳۶۴b).set(5, Integer.parseInt(strGroup3));
                } else {
                    Matcher matcher2 = i.f۴۳۷۰r.matcher(str);
                    if (!matcher2.matches()) {
                        throw new L2.b("Unexpected timestamp: " + str);
                    }
                    String strGroup4 = matcher2.group(1);
                    String strGroup5 = matcher2.group(2);
                    String strGroup6 = matcher2.group(3);
                    String strGroup7 = matcher2.group(4);
                    String strGroup8 = matcher2.group(5);
                    String strGroup9 = matcher2.group(6);
                    String strGroup10 = matcher2.group(7);
                    if (strGroup10 != null) {
                        strGroup9 = strGroup9 + "." + strGroup10;
                    }
                    double d5 = Double.parseDouble(strGroup9);
                    int iRound = (int) Math.round(Math.floor(d5));
                    int iRound2 = (int) Math.round((d5 - ((double) iRound)) * 1000.0d);
                    String strGroup11 = matcher2.group(8);
                    String strGroup12 = matcher2.group(9);
                    if (strGroup11 != null) {
                        timeZone = TimeZone.getTimeZone("GMT" + strGroup11 + (strGroup12 != null ? ":".concat(strGroup12) : "00"));
                    } else {
                        timeZone = TimeZone.getTimeZone("UTC");
                    }
                    Calendar calendar2 = Calendar.getInstance(timeZone);
                    this.f۴۳۶۴b = calendar2;
                    calendar2.set(1, Integer.parseInt(strGroup4));
                    ((Calendar) this.f۴۳۶۴b).set(2, Integer.parseInt(strGroup5) - 1);
                    ((Calendar) this.f۴۳۶۴b).set(5, Integer.parseInt(strGroup6));
                    ((Calendar) this.f۴۳۶۴b).set(11, Integer.parseInt(strGroup7));
                    ((Calendar) this.f۴۳۶۴b).set(12, Integer.parseInt(strGroup8));
                    ((Calendar) this.f۴۳۶۴b).set(13, iRound);
                    ((Calendar) this.f۴۳۶۴b).set(14, iRound2);
                }
                return ((Calendar) this.f۴۳۶۴b).getTime();
        }
    }

    public /* synthetic */ g(i iVar, int i3) {
        this.f۴۳۶۳a = i3;
        this.f۴۳۶۴b = iVar;
    }
}
