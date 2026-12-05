package androidx.datastore.preferences.protobuf;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class J {
    /* JADX WARN: Code duplicated, block: B:25:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:42:0x0117  */
    /* JADX WARN: Code duplicated, block: B:47:0x0125  */
    /* JADX WARN: Code duplicated, block: B:48:0x0135  */
    /* JADX WARN: Code duplicated, block: B:49:0x0146  */
    /* JADX WARN: Code duplicated, block: B:51:0x014d  */
    /* JADX WARN: Code duplicated, block: B:53:0x0156  */
    /* JADX WARN: Code duplicated, block: B:54:0x0162  */
    /* JADX WARN: Code duplicated, block: B:55:0x016e  */
    /* JADX WARN: Code duplicated, block: B:57:0x0172  */
    /* JADX WARN: Code duplicated, block: B:58:0x0179  */
    /* JADX WARN: Code duplicated, block: B:60:0x0183  */
    /* JADX WARN: Code duplicated, block: B:61:0x018e  */
    /* JADX WARN: Code duplicated, block: B:62:0x0197  */
    /* JADX WARN: Code duplicated, block: B:65:0x019c  */
    /* JADX WARN: Code duplicated, block: B:66:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:67:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:68:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:69:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:70:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:71:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:76:0x011f A[SYNTHETIC] */
    public static int a(Object obj, int i3, Object obj2) {
        Object obj3;
        Object obj4;
        int iH;
        int iA;
        int iF;
        int i4;
        int iD;
        y0 y0Var;
        Object obj5;
        Object obj6;
        int iA2;
        int iF2;
        I i5 = (I) obj;
        H h3 = (H) obj2;
        int iA3 = 0;
        if (!i5.isEmpty()) {
            for (Map.Entry entry : i5.entrySet()) {
                Object key = entry.getKey();
                Object value = entry.getValue();
                h3.getClass();
                int iD2 = C۰۴۷۳k.D(i3);
                H2.e eVar = h3.f۷۲۸۱a;
                y0 y0Var2 = (y0) eVar.f۳۳۳۵j;
                int i6 = C۰۴۷۸p.f۷۳۹۲c;
                int iD3 = C۰۴۷۳k.D(1);
                v0 v0Var = y0.f۷۴۱۸k;
                if (y0Var2 == v0Var) {
                    iD3 *= 2;
                }
                int iH2 = 8;
                switch (y0Var2.ordinal()) {
                    case 0:
                        obj3 = (Double) key;
                        obj3.getClass();
                        iH = 8;
                        i4 = iH + iD3;
                        iD = C۰۴۷۳k.D(2);
                        y0Var = (y0) eVar.f۳۳۳۶k;
                        if (y0Var == v0Var) {
                            iD *= 2;
                        }
                        switch (y0Var.ordinal()) {
                            case 0:
                                obj5 = (Double) value;
                                obj5.getClass();
                                int i7 = iH2 + iD + i4;
                                iA3 = A.k.a(i7, i7, iD2, iA3);
                                break;
                            case 1:
                                obj6 = (Float) value;
                                obj6.getClass();
                                iH2 = 4;
                                int i8 = iH2 + iD + i4;
                                iA3 = A.k.a(i8, i8, iD2, iA3);
                                break;
                            case 2:
                                iH2 = C۰۴۷۳k.H(((Long) value).longValue());
                                int i9 = iH2 + iD + i4;
                                iA3 = A.k.a(i9, i9, iD2, iA3);
                                break;
                            case 3:
                                iH2 = C۰۴۷۳k.H(((Long) value).longValue());
                                int i10 = iH2 + iD + i4;
                                iA3 = A.k.a(i10, i10, iD2, iA3);
                                break;
                            case 4:
                                iH2 = C۰۴۷۳k.v(((Integer) value).intValue());
                                int i11 = iH2 + iD + i4;
                                iA3 = A.k.a(i11, i11, iD2, iA3);
                                break;
                            case 5:
                            case 15:
                                obj5 = (Long) value;
                                obj5.getClass();
                                int i12 = iH2 + iD + i4;
                                iA3 = A.k.a(i12, i12, iD2, iA3);
                                break;
                            case p۰۳۳j1.i.STRING_SET_FIELD_NUMBER /* 6 */:
                            case 14:
                                obj6 = (Integer) value;
                                obj6.getClass();
                                iH2 = 4;
                                int i13 = iH2 + iD + i4;
                                iA3 = A.k.a(i13, i13, iD2, iA3);
                                break;
                            case p۰۳۳j1.i.DOUBLE_FIELD_NUMBER /* 7 */:
                                ((Boolean) value).getClass();
                                iH2 = 1;
                                int i14 = iH2 + iD + i4;
                                iA3 = A.k.a(i14, i14, iD2, iA3);
                                break;
                            case p۰۳۳j1.i.BYTES_FIELD_NUMBER /* 8 */:
                                if (value instanceof C۰۴۶۹g) {
                                    iH2 = C۰۴۷۳k.n((C۰۴۶۹g) value);
                                } else {
                                    iH2 = C۰۴۷۳k.C((String) value);
                                }
                                int i15 = iH2 + iD + i4;
                                iA3 = A.k.a(i15, i15, iD2, iA3);
                                break;
                            case 9:
                                iH2 = ((AbstractC۰۴۸۲u) ((AbstractC۰۴۶۳a) value)).b(null);
                                int i16 = iH2 + iD + i4;
                                iA3 = A.k.a(i16, i16, iD2, iA3);
                                break;
                            case 10:
                                iA2 = ((AbstractC۰۴۶۳a) value).a();
                                iF2 = C۰۴۷۳k.F(iA2);
                                iH2 = iF2 + iA2;
                                int i17 = iH2 + iD + i4;
                                iA3 = A.k.a(i17, i17, iD2, iA3);
                                break;
                            case 11:
                                if (value instanceof C۰۴۶۹g) {
                                    iH2 = C۰۴۷۳k.n((C۰۴۶۹g) value);
                                } else {
                                    iA2 = ((byte[]) value).length;
                                    iF2 = C۰۴۷۳k.F(iA2);
                                    iH2 = iF2 + iA2;
                                }
                                int i18 = iH2 + iD + i4;
                                iA3 = A.k.a(i18, i18, iD2, iA3);
                                break;
                            case 12:
                                iH2 = C۰۴۷۳k.F(((Integer) value).intValue());
                                int i19 = iH2 + iD + i4;
                                iA3 = A.k.a(i19, i19, iD2, iA3);
                                break;
                            case 13:
                                iH2 = C۰۴۷۳k.v(((Integer) value).intValue());
                                int i110 = iH2 + iD + i4;
                                iA3 = A.k.a(i110, i110, iD2, iA3);
                                break;
                            case 16:
                                int iIntValue = ((Integer) value).intValue();
                                iH2 = C۰۴۷۳k.F((iIntValue >> 31) ^ (iIntValue << 1));
                                int i111 = iH2 + iD + i4;
                                iA3 = A.k.a(i111, i111, iD2, iA3);
                                break;
                            case 17:
                                long jLongValue = ((Long) value).longValue();
                                iH2 = C۰۴۷۳k.H((jLongValue >> 63) ^ (jLongValue << 1));
                                int i112 = iH2 + iD + i4;
                                iA3 = A.k.a(i112, i112, iD2, iA3);
                                break;
                            default:
                                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                        }
                        break;
                    case 1:
                        obj4 = (Float) key;
                        obj4.getClass();
                        iH = 4;
                        i4 = iH + iD3;
                        iD = C۰۴۷۳k.D(2);
                        y0Var = (y0) eVar.f۳۳۳۶k;
                        if (y0Var == v0Var) {
                            iD *= 2;
                        }
                        switch (y0Var.ordinal()) {
                            case 0:
                                obj5 = (Double) value;
                                obj5.getClass();
                                int i113 = iH2 + iD + i4;
                                iA3 = A.k.a(i113, i113, iD2, iA3);
                                break;
                            case 1:
                                obj6 = (Float) value;
                                obj6.getClass();
                                iH2 = 4;
                                int i114 = iH2 + iD + i4;
                                iA3 = A.k.a(i114, i114, iD2, iA3);
                                break;
                            case 2:
                                iH2 = C۰۴۷۳k.H(((Long) value).longValue());
                                int i115 = iH2 + iD + i4;
                                iA3 = A.k.a(i115, i115, iD2, iA3);
                                break;
                            case 3:
                                iH2 = C۰۴۷۳k.H(((Long) value).longValue());
                                int i116 = iH2 + iD + i4;
                                iA3 = A.k.a(i116, i116, iD2, iA3);
                                break;
                            case 4:
                                iH2 = C۰۴۷۳k.v(((Integer) value).intValue());
                                int i117 = iH2 + iD + i4;
                                iA3 = A.k.a(i117, i117, iD2, iA3);
                                break;
                            case 5:
                            case 15:
                                obj5 = (Long) value;
                                obj5.getClass();
                                int i118 = iH2 + iD + i4;
                                iA3 = A.k.a(i118, i118, iD2, iA3);
                                break;
                            case p۰۳۳j1.i.STRING_SET_FIELD_NUMBER /* 6 */:
                            case 14:
                                obj6 = (Integer) value;
                                obj6.getClass();
                                iH2 = 4;
                                int i119 = iH2 + iD + i4;
                                iA3 = A.k.a(i119, i119, iD2, iA3);
                                break;
                            case p۰۳۳j1.i.DOUBLE_FIELD_NUMBER /* 7 */:
                                ((Boolean) value).getClass();
                                iH2 = 1;
                                int i1110 = iH2 + iD + i4;
                                iA3 = A.k.a(i1110, i1110, iD2, iA3);
                                break;
                            case p۰۳۳j1.i.BYTES_FIELD_NUMBER /* 8 */:
                                if (value instanceof C۰۴۶۹g) {
                                    iH2 = C۰۴۷۳k.n((C۰۴۶۹g) value);
                                } else {
                                    iH2 = C۰۴۷۳k.C((String) value);
                                }
                                int i1111 = iH2 + iD + i4;
                                iA3 = A.k.a(i1111, i1111, iD2, iA3);
                                break;
                            case 9:
                                iH2 = ((AbstractC۰۴۸۲u) ((AbstractC۰۴۶۳a) value)).b(null);
                                int i1112 = iH2 + iD + i4;
                                iA3 = A.k.a(i1112, i1112, iD2, iA3);
                                break;
                            case 10:
                                iA2 = ((AbstractC۰۴۶۳a) value).a();
                                iF2 = C۰۴۷۳k.F(iA2);
                                iH2 = iF2 + iA2;
                                int i1113 = iH2 + iD + i4;
                                iA3 = A.k.a(i1113, i1113, iD2, iA3);
                                break;
                            case 11:
                                if (value instanceof C۰۴۶۹g) {
                                    iH2 = C۰۴۷۳k.n((C۰۴۶۹g) value);
                                } else {
                                    iA2 = ((byte[]) value).length;
                                    iF2 = C۰۴۷۳k.F(iA2);
                                    iH2 = iF2 + iA2;
                                }
                                int i1114 = iH2 + iD + i4;
                                iA3 = A.k.a(i1114, i1114, iD2, iA3);
                                break;
                            case 12:
                                iH2 = C۰۴۷۳k.F(((Integer) value).intValue());
                                int i1115 = iH2 + iD + i4;
                                iA3 = A.k.a(i1115, i1115, iD2, iA3);
                                break;
                            case 13:
                                iH2 = C۰۴۷۳k.v(((Integer) value).intValue());
                                int i1116 = iH2 + iD + i4;
                                iA3 = A.k.a(i1116, i1116, iD2, iA3);
                                break;
                            case 16:
                                int iIntValue2 = ((Integer) value).intValue();
                                iH2 = C۰۴۷۳k.F((iIntValue2 >> 31) ^ (iIntValue2 << 1));
                                int i1117 = iH2 + iD + i4;
                                iA3 = A.k.a(i1117, i1117, iD2, iA3);
                                break;
                            case 17:
                                long jLongValue2 = ((Long) value).longValue();
                                iH2 = C۰۴۷۳k.H((jLongValue2 >> 63) ^ (jLongValue2 << 1));
                                int i1118 = iH2 + iD + i4;
                                iA3 = A.k.a(i1118, i1118, iD2, iA3);
                                break;
                            default:
                                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                        }
                        break;
                    case 2:
                        iH = C۰۴۷۳k.H(((Long) key).longValue());
                        i4 = iH + iD3;
                        iD = C۰۴۷۳k.D(2);
                        y0Var = (y0) eVar.f۳۳۳۶k;
                        if (y0Var == v0Var) {
                            iD *= 2;
                        }
                        switch (y0Var.ordinal()) {
                            case 0:
                                obj5 = (Double) value;
                                obj5.getClass();
                                int i1119 = iH2 + iD + i4;
                                iA3 = A.k.a(i1119, i1119, iD2, iA3);
                                break;
                            case 1:
                                obj6 = (Float) value;
                                obj6.getClass();
                                iH2 = 4;
                                int i11110 = iH2 + iD + i4;
                                iA3 = A.k.a(i11110, i11110, iD2, iA3);
                                break;
                            case 2:
                                iH2 = C۰۴۷۳k.H(((Long) value).longValue());
                                int i11111 = iH2 + iD + i4;
                                iA3 = A.k.a(i11111, i11111, iD2, iA3);
                                break;
                            case 3:
                                iH2 = C۰۴۷۳k.H(((Long) value).longValue());
                                int i11112 = iH2 + iD + i4;
                                iA3 = A.k.a(i11112, i11112, iD2, iA3);
                                break;
                            case 4:
                                iH2 = C۰۴۷۳k.v(((Integer) value).intValue());
                                int i11113 = iH2 + iD + i4;
                                iA3 = A.k.a(i11113, i11113, iD2, iA3);
                                break;
                            case 5:
                            case 15:
                                obj5 = (Long) value;
                                obj5.getClass();
                                int i11114 = iH2 + iD + i4;
                                iA3 = A.k.a(i11114, i11114, iD2, iA3);
                                break;
                            case p۰۳۳j1.i.STRING_SET_FIELD_NUMBER /* 6 */:
                            case 14:
                                obj6 = (Integer) value;
                                obj6.getClass();
                                iH2 = 4;
                                int i11115 = iH2 + iD + i4;
                                iA3 = A.k.a(i11115, i11115, iD2, iA3);
                                break;
                            case p۰۳۳j1.i.DOUBLE_FIELD_NUMBER /* 7 */:
                                ((Boolean) value).getClass();
                                iH2 = 1;
                                int i11116 = iH2 + iD + i4;
                                iA3 = A.k.a(i11116, i11116, iD2, iA3);
                                break;
                            case p۰۳۳j1.i.BYTES_FIELD_NUMBER /* 8 */:
                                if (value instanceof C۰۴۶۹g) {
                                    iH2 = C۰۴۷۳k.n((C۰۴۶۹g) value);
                                } else {
                                    iH2 = C۰۴۷۳k.C((String) value);
                                }
                                int i11117 = iH2 + iD + i4;
                                iA3 = A.k.a(i11117, i11117, iD2, iA3);
                                break;
                            case 9:
                                iH2 = ((AbstractC۰۴۸۲u) ((AbstractC۰۴۶۳a) value)).b(null);
                                int i11118 = iH2 + iD + i4;
                                iA3 = A.k.a(i11118, i11118, iD2, iA3);
                                break;
                            case 10:
                                iA2 = ((AbstractC۰۴۶۳a) value).a();
                                iF2 = C۰۴۷۳k.F(iA2);
                                iH2 = iF2 + iA2;
                                int i11119 = iH2 + iD + i4;
                                iA3 = A.k.a(i11119, i11119, iD2, iA3);
                                break;
                            case 11:
                                if (value instanceof C۰۴۶۹g) {
                                    iH2 = C۰۴۷۳k.n((C۰۴۶۹g) value);
                                } else {
                                    iA2 = ((byte[]) value).length;
                                    iF2 = C۰۴۷۳k.F(iA2);
                                    iH2 = iF2 + iA2;
                                }
                                int i111110 = iH2 + iD + i4;
                                iA3 = A.k.a(i111110, i111110, iD2, iA3);
                                break;
                            case 12:
                                iH2 = C۰۴۷۳k.F(((Integer) value).intValue());
                                int i111111 = iH2 + iD + i4;
                                iA3 = A.k.a(i111111, i111111, iD2, iA3);
                                break;
                            case 13:
                                iH2 = C۰۴۷۳k.v(((Integer) value).intValue());
                                int i111112 = iH2 + iD + i4;
                                iA3 = A.k.a(i111112, i111112, iD2, iA3);
                                break;
                            case 16:
                                int iIntValue3 = ((Integer) value).intValue();
                                iH2 = C۰۴۷۳k.F((iIntValue3 >> 31) ^ (iIntValue3 << 1));
                                int i111113 = iH2 + iD + i4;
                                iA3 = A.k.a(i111113, i111113, iD2, iA3);
                                break;
                            case 17:
                                long jLongValue3 = ((Long) value).longValue();
                                iH2 = C۰۴۷۳k.H((jLongValue3 >> 63) ^ (jLongValue3 << 1));
                                int i111114 = iH2 + iD + i4;
                                iA3 = A.k.a(i111114, i111114, iD2, iA3);
                                break;
                            default:
                                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                        }
                        break;
                    case 3:
                        iH = C۰۴۷۳k.H(((Long) key).longValue());
                        i4 = iH + iD3;
                        iD = C۰۴۷۳k.D(2);
                        y0Var = (y0) eVar.f۳۳۳۶k;
                        if (y0Var == v0Var) {
                            iD *= 2;
                        }
                        switch (y0Var.ordinal()) {
                            case 0:
                                obj5 = (Double) value;
                                obj5.getClass();
                                int i111115 = iH2 + iD + i4;
                                iA3 = A.k.a(i111115, i111115, iD2, iA3);
                                break;
                            case 1:
                                obj6 = (Float) value;
                                obj6.getClass();
                                iH2 = 4;
                                int i111116 = iH2 + iD + i4;
                                iA3 = A.k.a(i111116, i111116, iD2, iA3);
                                break;
                            case 2:
                                iH2 = C۰۴۷۳k.H(((Long) value).longValue());
                                int i111117 = iH2 + iD + i4;
                                iA3 = A.k.a(i111117, i111117, iD2, iA3);
                                break;
                            case 3:
                                iH2 = C۰۴۷۳k.H(((Long) value).longValue());
                                int i111118 = iH2 + iD + i4;
                                iA3 = A.k.a(i111118, i111118, iD2, iA3);
                                break;
                            case 4:
                                iH2 = C۰۴۷۳k.v(((Integer) value).intValue());
                                int i111119 = iH2 + iD + i4;
                                iA3 = A.k.a(i111119, i111119, iD2, iA3);
                                break;
                            case 5:
                            case 15:
                                obj5 = (Long) value;
                                obj5.getClass();
                                int i1111110 = iH2 + iD + i4;
                                iA3 = A.k.a(i1111110, i1111110, iD2, iA3);
                                break;
                            case p۰۳۳j1.i.STRING_SET_FIELD_NUMBER /* 6 */:
                            case 14:
                                obj6 = (Integer) value;
                                obj6.getClass();
                                iH2 = 4;
                                int i1111111 = iH2 + iD + i4;
                                iA3 = A.k.a(i1111111, i1111111, iD2, iA3);
                                break;
                            case p۰۳۳j1.i.DOUBLE_FIELD_NUMBER /* 7 */:
                                ((Boolean) value).getClass();
                                iH2 = 1;
                                int i1111112 = iH2 + iD + i4;
                                iA3 = A.k.a(i1111112, i1111112, iD2, iA3);
                                break;
                            case p۰۳۳j1.i.BYTES_FIELD_NUMBER /* 8 */:
                                if (value instanceof C۰۴۶۹g) {
                                    iH2 = C۰۴۷۳k.n((C۰۴۶۹g) value);
                                } else {
                                    iH2 = C۰۴۷۳k.C((String) value);
                                }
                                int i1111113 = iH2 + iD + i4;
                                iA3 = A.k.a(i1111113, i1111113, iD2, iA3);
                                break;
                            case 9:
                                iH2 = ((AbstractC۰۴۸۲u) ((AbstractC۰۴۶۳a) value)).b(null);
                                int i1111114 = iH2 + iD + i4;
                                iA3 = A.k.a(i1111114, i1111114, iD2, iA3);
                                break;
                            case 10:
                                iA2 = ((AbstractC۰۴۶۳a) value).a();
                                iF2 = C۰۴۷۳k.F(iA2);
                                iH2 = iF2 + iA2;
                                int i1111115 = iH2 + iD + i4;
                                iA3 = A.k.a(i1111115, i1111115, iD2, iA3);
                                break;
                            case 11:
                                if (value instanceof C۰۴۶۹g) {
                                    iH2 = C۰۴۷۳k.n((C۰۴۶۹g) value);
                                } else {
                                    iA2 = ((byte[]) value).length;
                                    iF2 = C۰۴۷۳k.F(iA2);
                                    iH2 = iF2 + iA2;
                                }
                                int i1111116 = iH2 + iD + i4;
                                iA3 = A.k.a(i1111116, i1111116, iD2, iA3);
                                break;
                            case 12:
                                iH2 = C۰۴۷۳k.F(((Integer) value).intValue());
                                int i1111117 = iH2 + iD + i4;
                                iA3 = A.k.a(i1111117, i1111117, iD2, iA3);
                                break;
                            case 13:
                                iH2 = C۰۴۷۳k.v(((Integer) value).intValue());
                                int i1111118 = iH2 + iD + i4;
                                iA3 = A.k.a(i1111118, i1111118, iD2, iA3);
                                break;
                            case 16:
                                int iIntValue4 = ((Integer) value).intValue();
                                iH2 = C۰۴۷۳k.F((iIntValue4 >> 31) ^ (iIntValue4 << 1));
                                int i1111119 = iH2 + iD + i4;
                                iA3 = A.k.a(i1111119, i1111119, iD2, iA3);
                                break;
                            case 17:
                                long jLongValue4 = ((Long) value).longValue();
                                iH2 = C۰۴۷۳k.H((jLongValue4 >> 63) ^ (jLongValue4 << 1));
                                int i11111110 = iH2 + iD + i4;
                                iA3 = A.k.a(i11111110, i11111110, iD2, iA3);
                                break;
                            default:
                                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                        }
                        break;
                    case 4:
                        iH = C۰۴۷۳k.v(((Integer) key).intValue());
                        i4 = iH + iD3;
                        iD = C۰۴۷۳k.D(2);
                        y0Var = (y0) eVar.f۳۳۳۶k;
                        if (y0Var == v0Var) {
                            iD *= 2;
                        }
                        switch (y0Var.ordinal()) {
                            case 0:
                                obj5 = (Double) value;
                                obj5.getClass();
                                int i11111111 = iH2 + iD + i4;
                                iA3 = A.k.a(i11111111, i11111111, iD2, iA3);
                                break;
                            case 1:
                                obj6 = (Float) value;
                                obj6.getClass();
                                iH2 = 4;
                                int i11111112 = iH2 + iD + i4;
                                iA3 = A.k.a(i11111112, i11111112, iD2, iA3);
                                break;
                            case 2:
                                iH2 = C۰۴۷۳k.H(((Long) value).longValue());
                                int i11111113 = iH2 + iD + i4;
                                iA3 = A.k.a(i11111113, i11111113, iD2, iA3);
                                break;
                            case 3:
                                iH2 = C۰۴۷۳k.H(((Long) value).longValue());
                                int i11111114 = iH2 + iD + i4;
                                iA3 = A.k.a(i11111114, i11111114, iD2, iA3);
                                break;
                            case 4:
                                iH2 = C۰۴۷۳k.v(((Integer) value).intValue());
                                int i11111115 = iH2 + iD + i4;
                                iA3 = A.k.a(i11111115, i11111115, iD2, iA3);
                                break;
                            case 5:
                            case 15:
                                obj5 = (Long) value;
                                obj5.getClass();
                                int i11111116 = iH2 + iD + i4;
                                iA3 = A.k.a(i11111116, i11111116, iD2, iA3);
                                break;
                            case p۰۳۳j1.i.STRING_SET_FIELD_NUMBER /* 6 */:
                            case 14:
                                obj6 = (Integer) value;
                                obj6.getClass();
                                iH2 = 4;
                                int i11111117 = iH2 + iD + i4;
                                iA3 = A.k.a(i11111117, i11111117, iD2, iA3);
                                break;
                            case p۰۳۳j1.i.DOUBLE_FIELD_NUMBER /* 7 */:
                                ((Boolean) value).getClass();
                                iH2 = 1;
                                int i11111118 = iH2 + iD + i4;
                                iA3 = A.k.a(i11111118, i11111118, iD2, iA3);
                                break;
                            case p۰۳۳j1.i.BYTES_FIELD_NUMBER /* 8 */:
                                if (value instanceof C۰۴۶۹g) {
                                    iH2 = C۰۴۷۳k.n((C۰۴۶۹g) value);
                                } else {
                                    iH2 = C۰۴۷۳k.C((String) value);
                                }
                                int i11111119 = iH2 + iD + i4;
                                iA3 = A.k.a(i11111119, i11111119, iD2, iA3);
                                break;
                            case 9:
                                iH2 = ((AbstractC۰۴۸۲u) ((AbstractC۰۴۶۳a) value)).b(null);
                                int i111111110 = iH2 + iD + i4;
                                iA3 = A.k.a(i111111110, i111111110, iD2, iA3);
                                break;
                            case 10:
                                iA2 = ((AbstractC۰۴۶۳a) value).a();
                                iF2 = C۰۴۷۳k.F(iA2);
                                iH2 = iF2 + iA2;
                                int i111111111 = iH2 + iD + i4;
                                iA3 = A.k.a(i111111111, i111111111, iD2, iA3);
                                break;
                            case 11:
                                if (value instanceof C۰۴۶۹g) {
                                    iH2 = C۰۴۷۳k.n((C۰۴۶۹g) value);
                                } else {
                                    iA2 = ((byte[]) value).length;
                                    iF2 = C۰۴۷۳k.F(iA2);
                                    iH2 = iF2 + iA2;
                                }
                                int i111111112 = iH2 + iD + i4;
                                iA3 = A.k.a(i111111112, i111111112, iD2, iA3);
                                break;
                            case 12:
                                iH2 = C۰۴۷۳k.F(((Integer) value).intValue());
                                int i111111113 = iH2 + iD + i4;
                                iA3 = A.k.a(i111111113, i111111113, iD2, iA3);
                                break;
                            case 13:
                                iH2 = C۰۴۷۳k.v(((Integer) value).intValue());
                                int i111111114 = iH2 + iD + i4;
                                iA3 = A.k.a(i111111114, i111111114, iD2, iA3);
                                break;
                            case 16:
                                int iIntValue5 = ((Integer) value).intValue();
                                iH2 = C۰۴۷۳k.F((iIntValue5 >> 31) ^ (iIntValue5 << 1));
                                int i111111115 = iH2 + iD + i4;
                                iA3 = A.k.a(i111111115, i111111115, iD2, iA3);
                                break;
                            case 17:
                                long jLongValue5 = ((Long) value).longValue();
                                iH2 = C۰۴۷۳k.H((jLongValue5 >> 63) ^ (jLongValue5 << 1));
                                int i111111116 = iH2 + iD + i4;
                                iA3 = A.k.a(i111111116, i111111116, iD2, iA3);
                                break;
                            default:
                                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                        }
                        break;
                    case 5:
                    case 15:
                        obj3 = (Long) key;
                        obj3.getClass();
                        iH = 8;
                        i4 = iH + iD3;
                        iD = C۰۴۷۳k.D(2);
                        y0Var = (y0) eVar.f۳۳۳۶k;
                        if (y0Var == v0Var) {
                            iD *= 2;
                        }
                        switch (y0Var.ordinal()) {
                            case 0:
                                obj5 = (Double) value;
                                obj5.getClass();
                                int i111111117 = iH2 + iD + i4;
                                iA3 = A.k.a(i111111117, i111111117, iD2, iA3);
                                break;
                            case 1:
                                obj6 = (Float) value;
                                obj6.getClass();
                                iH2 = 4;
                                int i111111118 = iH2 + iD + i4;
                                iA3 = A.k.a(i111111118, i111111118, iD2, iA3);
                                break;
                            case 2:
                                iH2 = C۰۴۷۳k.H(((Long) value).longValue());
                                int i111111119 = iH2 + iD + i4;
                                iA3 = A.k.a(i111111119, i111111119, iD2, iA3);
                                break;
                            case 3:
                                iH2 = C۰۴۷۳k.H(((Long) value).longValue());
                                int i1111111110 = iH2 + iD + i4;
                                iA3 = A.k.a(i1111111110, i1111111110, iD2, iA3);
                                break;
                            case 4:
                                iH2 = C۰۴۷۳k.v(((Integer) value).intValue());
                                int i1111111111 = iH2 + iD + i4;
                                iA3 = A.k.a(i1111111111, i1111111111, iD2, iA3);
                                break;
                            case 5:
                            case 15:
                                obj5 = (Long) value;
                                obj5.getClass();
                                int i1111111112 = iH2 + iD + i4;
                                iA3 = A.k.a(i1111111112, i1111111112, iD2, iA3);
                                break;
                            case p۰۳۳j1.i.STRING_SET_FIELD_NUMBER /* 6 */:
                            case 14:
                                obj6 = (Integer) value;
                                obj6.getClass();
                                iH2 = 4;
                                int i1111111113 = iH2 + iD + i4;
                                iA3 = A.k.a(i1111111113, i1111111113, iD2, iA3);
                                break;
                            case p۰۳۳j1.i.DOUBLE_FIELD_NUMBER /* 7 */:
                                ((Boolean) value).getClass();
                                iH2 = 1;
                                int i1111111114 = iH2 + iD + i4;
                                iA3 = A.k.a(i1111111114, i1111111114, iD2, iA3);
                                break;
                            case p۰۳۳j1.i.BYTES_FIELD_NUMBER /* 8 */:
                                if (value instanceof C۰۴۶۹g) {
                                    iH2 = C۰۴۷۳k.n((C۰۴۶۹g) value);
                                } else {
                                    iH2 = C۰۴۷۳k.C((String) value);
                                }
                                int i1111111115 = iH2 + iD + i4;
                                iA3 = A.k.a(i1111111115, i1111111115, iD2, iA3);
                                break;
                            case 9:
                                iH2 = ((AbstractC۰۴۸۲u) ((AbstractC۰۴۶۳a) value)).b(null);
                                int i1111111116 = iH2 + iD + i4;
                                iA3 = A.k.a(i1111111116, i1111111116, iD2, iA3);
                                break;
                            case 10:
                                iA2 = ((AbstractC۰۴۶۳a) value).a();
                                iF2 = C۰۴۷۳k.F(iA2);
                                iH2 = iF2 + iA2;
                                int i1111111117 = iH2 + iD + i4;
                                iA3 = A.k.a(i1111111117, i1111111117, iD2, iA3);
                                break;
                            case 11:
                                if (value instanceof C۰۴۶۹g) {
                                    iH2 = C۰۴۷۳k.n((C۰۴۶۹g) value);
                                } else {
                                    iA2 = ((byte[]) value).length;
                                    iF2 = C۰۴۷۳k.F(iA2);
                                    iH2 = iF2 + iA2;
                                }
                                int i1111111118 = iH2 + iD + i4;
                                iA3 = A.k.a(i1111111118, i1111111118, iD2, iA3);
                                break;
                            case 12:
                                iH2 = C۰۴۷۳k.F(((Integer) value).intValue());
                                int i1111111119 = iH2 + iD + i4;
                                iA3 = A.k.a(i1111111119, i1111111119, iD2, iA3);
                                break;
                            case 13:
                                iH2 = C۰۴۷۳k.v(((Integer) value).intValue());
                                int i11111111110 = iH2 + iD + i4;
                                iA3 = A.k.a(i11111111110, i11111111110, iD2, iA3);
                                break;
                            case 16:
                                int iIntValue6 = ((Integer) value).intValue();
                                iH2 = C۰۴۷۳k.F((iIntValue6 >> 31) ^ (iIntValue6 << 1));
                                int i11111111111 = iH2 + iD + i4;
                                iA3 = A.k.a(i11111111111, i11111111111, iD2, iA3);
                                break;
                            case 17:
                                long jLongValue6 = ((Long) value).longValue();
                                iH2 = C۰۴۷۳k.H((jLongValue6 >> 63) ^ (jLongValue6 << 1));
                                int i11111111112 = iH2 + iD + i4;
                                iA3 = A.k.a(i11111111112, i11111111112, iD2, iA3);
                                break;
                            default:
                                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                        }
                        break;
                    case p۰۳۳j1.i.STRING_SET_FIELD_NUMBER /* 6 */:
                    case 14:
                        obj4 = (Integer) key;
                        obj4.getClass();
                        iH = 4;
                        i4 = iH + iD3;
                        iD = C۰۴۷۳k.D(2);
                        y0Var = (y0) eVar.f۳۳۳۶k;
                        if (y0Var == v0Var) {
                            iD *= 2;
                        }
                        switch (y0Var.ordinal()) {
                            case 0:
                                obj5 = (Double) value;
                                obj5.getClass();
                                int i11111111113 = iH2 + iD + i4;
                                iA3 = A.k.a(i11111111113, i11111111113, iD2, iA3);
                                break;
                            case 1:
                                obj6 = (Float) value;
                                obj6.getClass();
                                iH2 = 4;
                                int i11111111114 = iH2 + iD + i4;
                                iA3 = A.k.a(i11111111114, i11111111114, iD2, iA3);
                                break;
                            case 2:
                                iH2 = C۰۴۷۳k.H(((Long) value).longValue());
                                int i11111111115 = iH2 + iD + i4;
                                iA3 = A.k.a(i11111111115, i11111111115, iD2, iA3);
                                break;
                            case 3:
                                iH2 = C۰۴۷۳k.H(((Long) value).longValue());
                                int i11111111116 = iH2 + iD + i4;
                                iA3 = A.k.a(i11111111116, i11111111116, iD2, iA3);
                                break;
                            case 4:
                                iH2 = C۰۴۷۳k.v(((Integer) value).intValue());
                                int i11111111117 = iH2 + iD + i4;
                                iA3 = A.k.a(i11111111117, i11111111117, iD2, iA3);
                                break;
                            case 5:
                            case 15:
                                obj5 = (Long) value;
                                obj5.getClass();
                                int i11111111118 = iH2 + iD + i4;
                                iA3 = A.k.a(i11111111118, i11111111118, iD2, iA3);
                                break;
                            case p۰۳۳j1.i.STRING_SET_FIELD_NUMBER /* 6 */:
                            case 14:
                                obj6 = (Integer) value;
                                obj6.getClass();
                                iH2 = 4;
                                int i11111111119 = iH2 + iD + i4;
                                iA3 = A.k.a(i11111111119, i11111111119, iD2, iA3);
                                break;
                            case p۰۳۳j1.i.DOUBLE_FIELD_NUMBER /* 7 */:
                                ((Boolean) value).getClass();
                                iH2 = 1;
                                int i111111111110 = iH2 + iD + i4;
                                iA3 = A.k.a(i111111111110, i111111111110, iD2, iA3);
                                break;
                            case p۰۳۳j1.i.BYTES_FIELD_NUMBER /* 8 */:
                                if (value instanceof C۰۴۶۹g) {
                                    iH2 = C۰۴۷۳k.n((C۰۴۶۹g) value);
                                } else {
                                    iH2 = C۰۴۷۳k.C((String) value);
                                }
                                int i111111111111 = iH2 + iD + i4;
                                iA3 = A.k.a(i111111111111, i111111111111, iD2, iA3);
                                break;
                            case 9:
                                iH2 = ((AbstractC۰۴۸۲u) ((AbstractC۰۴۶۳a) value)).b(null);
                                int i111111111112 = iH2 + iD + i4;
                                iA3 = A.k.a(i111111111112, i111111111112, iD2, iA3);
                                break;
                            case 10:
                                iA2 = ((AbstractC۰۴۶۳a) value).a();
                                iF2 = C۰۴۷۳k.F(iA2);
                                iH2 = iF2 + iA2;
                                int i111111111113 = iH2 + iD + i4;
                                iA3 = A.k.a(i111111111113, i111111111113, iD2, iA3);
                                break;
                            case 11:
                                if (value instanceof C۰۴۶۹g) {
                                    iH2 = C۰۴۷۳k.n((C۰۴۶۹g) value);
                                } else {
                                    iA2 = ((byte[]) value).length;
                                    iF2 = C۰۴۷۳k.F(iA2);
                                    iH2 = iF2 + iA2;
                                }
                                int i111111111114 = iH2 + iD + i4;
                                iA3 = A.k.a(i111111111114, i111111111114, iD2, iA3);
                                break;
                            case 12:
                                iH2 = C۰۴۷۳k.F(((Integer) value).intValue());
                                int i111111111115 = iH2 + iD + i4;
                                iA3 = A.k.a(i111111111115, i111111111115, iD2, iA3);
                                break;
                            case 13:
                                iH2 = C۰۴۷۳k.v(((Integer) value).intValue());
                                int i111111111116 = iH2 + iD + i4;
                                iA3 = A.k.a(i111111111116, i111111111116, iD2, iA3);
                                break;
                            case 16:
                                int iIntValue7 = ((Integer) value).intValue();
                                iH2 = C۰۴۷۳k.F((iIntValue7 >> 31) ^ (iIntValue7 << 1));
                                int i111111111117 = iH2 + iD + i4;
                                iA3 = A.k.a(i111111111117, i111111111117, iD2, iA3);
                                break;
                            case 17:
                                long jLongValue7 = ((Long) value).longValue();
                                iH2 = C۰۴۷۳k.H((jLongValue7 >> 63) ^ (jLongValue7 << 1));
                                int i111111111118 = iH2 + iD + i4;
                                iA3 = A.k.a(i111111111118, i111111111118, iD2, iA3);
                                break;
                            default:
                                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                        }
                        break;
                    case p۰۳۳j1.i.DOUBLE_FIELD_NUMBER /* 7 */:
                        ((Boolean) key).getClass();
                        iH = 1;
                        i4 = iH + iD3;
                        iD = C۰۴۷۳k.D(2);
                        y0Var = (y0) eVar.f۳۳۳۶k;
                        if (y0Var == v0Var) {
                            iD *= 2;
                        }
                        switch (y0Var.ordinal()) {
                            case 0:
                                obj5 = (Double) value;
                                obj5.getClass();
                                int i111111111119 = iH2 + iD + i4;
                                iA3 = A.k.a(i111111111119, i111111111119, iD2, iA3);
                                break;
                            case 1:
                                obj6 = (Float) value;
                                obj6.getClass();
                                iH2 = 4;
                                int i1111111111110 = iH2 + iD + i4;
                                iA3 = A.k.a(i1111111111110, i1111111111110, iD2, iA3);
                                break;
                            case 2:
                                iH2 = C۰۴۷۳k.H(((Long) value).longValue());
                                int i1111111111111 = iH2 + iD + i4;
                                iA3 = A.k.a(i1111111111111, i1111111111111, iD2, iA3);
                                break;
                            case 3:
                                iH2 = C۰۴۷۳k.H(((Long) value).longValue());
                                int i1111111111112 = iH2 + iD + i4;
                                iA3 = A.k.a(i1111111111112, i1111111111112, iD2, iA3);
                                break;
                            case 4:
                                iH2 = C۰۴۷۳k.v(((Integer) value).intValue());
                                int i1111111111113 = iH2 + iD + i4;
                                iA3 = A.k.a(i1111111111113, i1111111111113, iD2, iA3);
                                break;
                            case 5:
                            case 15:
                                obj5 = (Long) value;
                                obj5.getClass();
                                int i1111111111114 = iH2 + iD + i4;
                                iA3 = A.k.a(i1111111111114, i1111111111114, iD2, iA3);
                                break;
                            case p۰۳۳j1.i.STRING_SET_FIELD_NUMBER /* 6 */:
                            case 14:
                                obj6 = (Integer) value;
                                obj6.getClass();
                                iH2 = 4;
                                int i1111111111115 = iH2 + iD + i4;
                                iA3 = A.k.a(i1111111111115, i1111111111115, iD2, iA3);
                                break;
                            case p۰۳۳j1.i.DOUBLE_FIELD_NUMBER /* 7 */:
                                ((Boolean) value).getClass();
                                iH2 = 1;
                                int i1111111111116 = iH2 + iD + i4;
                                iA3 = A.k.a(i1111111111116, i1111111111116, iD2, iA3);
                                break;
                            case p۰۳۳j1.i.BYTES_FIELD_NUMBER /* 8 */:
                                if (value instanceof C۰۴۶۹g) {
                                    iH2 = C۰۴۷۳k.n((C۰۴۶۹g) value);
                                } else {
                                    iH2 = C۰۴۷۳k.C((String) value);
                                }
                                int i1111111111117 = iH2 + iD + i4;
                                iA3 = A.k.a(i1111111111117, i1111111111117, iD2, iA3);
                                break;
                            case 9:
                                iH2 = ((AbstractC۰۴۸۲u) ((AbstractC۰۴۶۳a) value)).b(null);
                                int i1111111111118 = iH2 + iD + i4;
                                iA3 = A.k.a(i1111111111118, i1111111111118, iD2, iA3);
                                break;
                            case 10:
                                iA2 = ((AbstractC۰۴۶۳a) value).a();
                                iF2 = C۰۴۷۳k.F(iA2);
                                iH2 = iF2 + iA2;
                                int i1111111111119 = iH2 + iD + i4;
                                iA3 = A.k.a(i1111111111119, i1111111111119, iD2, iA3);
                                break;
                            case 11:
                                if (value instanceof C۰۴۶۹g) {
                                    iH2 = C۰۴۷۳k.n((C۰۴۶۹g) value);
                                } else {
                                    iA2 = ((byte[]) value).length;
                                    iF2 = C۰۴۷۳k.F(iA2);
                                    iH2 = iF2 + iA2;
                                }
                                int i11111111111110 = iH2 + iD + i4;
                                iA3 = A.k.a(i11111111111110, i11111111111110, iD2, iA3);
                                break;
                            case 12:
                                iH2 = C۰۴۷۳k.F(((Integer) value).intValue());
                                int i11111111111111 = iH2 + iD + i4;
                                iA3 = A.k.a(i11111111111111, i11111111111111, iD2, iA3);
                                break;
                            case 13:
                                iH2 = C۰۴۷۳k.v(((Integer) value).intValue());
                                int i11111111111112 = iH2 + iD + i4;
                                iA3 = A.k.a(i11111111111112, i11111111111112, iD2, iA3);
                                break;
                            case 16:
                                int iIntValue8 = ((Integer) value).intValue();
                                iH2 = C۰۴۷۳k.F((iIntValue8 >> 31) ^ (iIntValue8 << 1));
                                int i11111111111113 = iH2 + iD + i4;
                                iA3 = A.k.a(i11111111111113, i11111111111113, iD2, iA3);
                                break;
                            case 17:
                                long jLongValue8 = ((Long) value).longValue();
                                iH2 = C۰۴۷۳k.H((jLongValue8 >> 63) ^ (jLongValue8 << 1));
                                int i11111111111114 = iH2 + iD + i4;
                                iA3 = A.k.a(i11111111111114, i11111111111114, iD2, iA3);
                                break;
                            default:
                                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                        }
                        break;
                    case p۰۳۳j1.i.BYTES_FIELD_NUMBER /* 8 */:
                        if (key instanceof C۰۴۶۹g) {
                            iH = C۰۴۷۳k.n((C۰۴۶۹g) key);
                        } else {
                            iH = C۰۴۷۳k.C((String) key);
                        }
                        i4 = iH + iD3;
                        iD = C۰۴۷۳k.D(2);
                        y0Var = (y0) eVar.f۳۳۳۶k;
                        if (y0Var == v0Var) {
                            iD *= 2;
                        }
                        switch (y0Var.ordinal()) {
                            case 0:
                                obj5 = (Double) value;
                                obj5.getClass();
                                int i11111111111115 = iH2 + iD + i4;
                                iA3 = A.k.a(i11111111111115, i11111111111115, iD2, iA3);
                                break;
                            case 1:
                                obj6 = (Float) value;
                                obj6.getClass();
                                iH2 = 4;
                                int i11111111111116 = iH2 + iD + i4;
                                iA3 = A.k.a(i11111111111116, i11111111111116, iD2, iA3);
                                break;
                            case 2:
                                iH2 = C۰۴۷۳k.H(((Long) value).longValue());
                                int i11111111111117 = iH2 + iD + i4;
                                iA3 = A.k.a(i11111111111117, i11111111111117, iD2, iA3);
                                break;
                            case 3:
                                iH2 = C۰۴۷۳k.H(((Long) value).longValue());
                                int i11111111111118 = iH2 + iD + i4;
                                iA3 = A.k.a(i11111111111118, i11111111111118, iD2, iA3);
                                break;
                            case 4:
                                iH2 = C۰۴۷۳k.v(((Integer) value).intValue());
                                int i11111111111119 = iH2 + iD + i4;
                                iA3 = A.k.a(i11111111111119, i11111111111119, iD2, iA3);
                                break;
                            case 5:
                            case 15:
                                obj5 = (Long) value;
                                obj5.getClass();
                                int i111111111111110 = iH2 + iD + i4;
                                iA3 = A.k.a(i111111111111110, i111111111111110, iD2, iA3);
                                break;
                            case p۰۳۳j1.i.STRING_SET_FIELD_NUMBER /* 6 */:
                            case 14:
                                obj6 = (Integer) value;
                                obj6.getClass();
                                iH2 = 4;
                                int i111111111111111 = iH2 + iD + i4;
                                iA3 = A.k.a(i111111111111111, i111111111111111, iD2, iA3);
                                break;
                            case p۰۳۳j1.i.DOUBLE_FIELD_NUMBER /* 7 */:
                                ((Boolean) value).getClass();
                                iH2 = 1;
                                int i111111111111112 = iH2 + iD + i4;
                                iA3 = A.k.a(i111111111111112, i111111111111112, iD2, iA3);
                                break;
                            case p۰۳۳j1.i.BYTES_FIELD_NUMBER /* 8 */:
                                if (value instanceof C۰۴۶۹g) {
                                    iH2 = C۰۴۷۳k.n((C۰۴۶۹g) value);
                                } else {
                                    iH2 = C۰۴۷۳k.C((String) value);
                                }
                                int i111111111111113 = iH2 + iD + i4;
                                iA3 = A.k.a(i111111111111113, i111111111111113, iD2, iA3);
                                break;
                            case 9:
                                iH2 = ((AbstractC۰۴۸۲u) ((AbstractC۰۴۶۳a) value)).b(null);
                                int i111111111111114 = iH2 + iD + i4;
                                iA3 = A.k.a(i111111111111114, i111111111111114, iD2, iA3);
                                break;
                            case 10:
                                iA2 = ((AbstractC۰۴۶۳a) value).a();
                                iF2 = C۰۴۷۳k.F(iA2);
                                iH2 = iF2 + iA2;
                                int i111111111111115 = iH2 + iD + i4;
                                iA3 = A.k.a(i111111111111115, i111111111111115, iD2, iA3);
                                break;
                            case 11:
                                if (value instanceof C۰۴۶۹g) {
                                    iH2 = C۰۴۷۳k.n((C۰۴۶۹g) value);
                                } else {
                                    iA2 = ((byte[]) value).length;
                                    iF2 = C۰۴۷۳k.F(iA2);
                                    iH2 = iF2 + iA2;
                                }
                                int i111111111111116 = iH2 + iD + i4;
                                iA3 = A.k.a(i111111111111116, i111111111111116, iD2, iA3);
                                break;
                            case 12:
                                iH2 = C۰۴۷۳k.F(((Integer) value).intValue());
                                int i111111111111117 = iH2 + iD + i4;
                                iA3 = A.k.a(i111111111111117, i111111111111117, iD2, iA3);
                                break;
                            case 13:
                                iH2 = C۰۴۷۳k.v(((Integer) value).intValue());
                                int i111111111111118 = iH2 + iD + i4;
                                iA3 = A.k.a(i111111111111118, i111111111111118, iD2, iA3);
                                break;
                            case 16:
                                int iIntValue9 = ((Integer) value).intValue();
                                iH2 = C۰۴۷۳k.F((iIntValue9 >> 31) ^ (iIntValue9 << 1));
                                int i111111111111119 = iH2 + iD + i4;
                                iA3 = A.k.a(i111111111111119, i111111111111119, iD2, iA3);
                                break;
                            case 17:
                                long jLongValue9 = ((Long) value).longValue();
                                iH2 = C۰۴۷۳k.H((jLongValue9 >> 63) ^ (jLongValue9 << 1));
                                int i1111111111111110 = iH2 + iD + i4;
                                iA3 = A.k.a(i1111111111111110, i1111111111111110, iD2, iA3);
                                break;
                            default:
                                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                        }
                        break;
                    case 9:
                        iH = ((AbstractC۰۴۸۲u) ((AbstractC۰۴۶۳a) key)).b(null);
                        i4 = iH + iD3;
                        iD = C۰۴۷۳k.D(2);
                        y0Var = (y0) eVar.f۳۳۳۶k;
                        if (y0Var == v0Var) {
                            iD *= 2;
                        }
                        switch (y0Var.ordinal()) {
                            case 0:
                                obj5 = (Double) value;
                                obj5.getClass();
                                int i1111111111111111 = iH2 + iD + i4;
                                iA3 = A.k.a(i1111111111111111, i1111111111111111, iD2, iA3);
                                break;
                            case 1:
                                obj6 = (Float) value;
                                obj6.getClass();
                                iH2 = 4;
                                int i1111111111111112 = iH2 + iD + i4;
                                iA3 = A.k.a(i1111111111111112, i1111111111111112, iD2, iA3);
                                break;
                            case 2:
                                iH2 = C۰۴۷۳k.H(((Long) value).longValue());
                                int i1111111111111113 = iH2 + iD + i4;
                                iA3 = A.k.a(i1111111111111113, i1111111111111113, iD2, iA3);
                                break;
                            case 3:
                                iH2 = C۰۴۷۳k.H(((Long) value).longValue());
                                int i1111111111111114 = iH2 + iD + i4;
                                iA3 = A.k.a(i1111111111111114, i1111111111111114, iD2, iA3);
                                break;
                            case 4:
                                iH2 = C۰۴۷۳k.v(((Integer) value).intValue());
                                int i1111111111111115 = iH2 + iD + i4;
                                iA3 = A.k.a(i1111111111111115, i1111111111111115, iD2, iA3);
                                break;
                            case 5:
                            case 15:
                                obj5 = (Long) value;
                                obj5.getClass();
                                int i1111111111111116 = iH2 + iD + i4;
                                iA3 = A.k.a(i1111111111111116, i1111111111111116, iD2, iA3);
                                break;
                            case p۰۳۳j1.i.STRING_SET_FIELD_NUMBER /* 6 */:
                            case 14:
                                obj6 = (Integer) value;
                                obj6.getClass();
                                iH2 = 4;
                                int i1111111111111117 = iH2 + iD + i4;
                                iA3 = A.k.a(i1111111111111117, i1111111111111117, iD2, iA3);
                                break;
                            case p۰۳۳j1.i.DOUBLE_FIELD_NUMBER /* 7 */:
                                ((Boolean) value).getClass();
                                iH2 = 1;
                                int i1111111111111118 = iH2 + iD + i4;
                                iA3 = A.k.a(i1111111111111118, i1111111111111118, iD2, iA3);
                                break;
                            case p۰۳۳j1.i.BYTES_FIELD_NUMBER /* 8 */:
                                if (value instanceof C۰۴۶۹g) {
                                    iH2 = C۰۴۷۳k.n((C۰۴۶۹g) value);
                                } else {
                                    iH2 = C۰۴۷۳k.C((String) value);
                                }
                                int i1111111111111119 = iH2 + iD + i4;
                                iA3 = A.k.a(i1111111111111119, i1111111111111119, iD2, iA3);
                                break;
                            case 9:
                                iH2 = ((AbstractC۰۴۸۲u) ((AbstractC۰۴۶۳a) value)).b(null);
                                int i11111111111111110 = iH2 + iD + i4;
                                iA3 = A.k.a(i11111111111111110, i11111111111111110, iD2, iA3);
                                break;
                            case 10:
                                iA2 = ((AbstractC۰۴۶۳a) value).a();
                                iF2 = C۰۴۷۳k.F(iA2);
                                iH2 = iF2 + iA2;
                                int i11111111111111111 = iH2 + iD + i4;
                                iA3 = A.k.a(i11111111111111111, i11111111111111111, iD2, iA3);
                                break;
                            case 11:
                                if (value instanceof C۰۴۶۹g) {
                                    iH2 = C۰۴۷۳k.n((C۰۴۶۹g) value);
                                } else {
                                    iA2 = ((byte[]) value).length;
                                    iF2 = C۰۴۷۳k.F(iA2);
                                    iH2 = iF2 + iA2;
                                }
                                int i11111111111111112 = iH2 + iD + i4;
                                iA3 = A.k.a(i11111111111111112, i11111111111111112, iD2, iA3);
                                break;
                            case 12:
                                iH2 = C۰۴۷۳k.F(((Integer) value).intValue());
                                int i11111111111111113 = iH2 + iD + i4;
                                iA3 = A.k.a(i11111111111111113, i11111111111111113, iD2, iA3);
                                break;
                            case 13:
                                iH2 = C۰۴۷۳k.v(((Integer) value).intValue());
                                int i11111111111111114 = iH2 + iD + i4;
                                iA3 = A.k.a(i11111111111111114, i11111111111111114, iD2, iA3);
                                break;
                            case 16:
                                int iIntValue10 = ((Integer) value).intValue();
                                iH2 = C۰۴۷۳k.F((iIntValue10 >> 31) ^ (iIntValue10 << 1));
                                int i11111111111111115 = iH2 + iD + i4;
                                iA3 = A.k.a(i11111111111111115, i11111111111111115, iD2, iA3);
                                break;
                            case 17:
                                long jLongValue10 = ((Long) value).longValue();
                                iH2 = C۰۴۷۳k.H((jLongValue10 >> 63) ^ (jLongValue10 << 1));
                                int i11111111111111116 = iH2 + iD + i4;
                                iA3 = A.k.a(i11111111111111116, i11111111111111116, iD2, iA3);
                                break;
                            default:
                                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                        }
                        break;
                    case 10:
                        iA = ((AbstractC۰۴۶۳a) key).a();
                        iF = C۰۴۷۳k.F(iA);
                        iH = iA + iF;
                        i4 = iH + iD3;
                        iD = C۰۴۷۳k.D(2);
                        y0Var = (y0) eVar.f۳۳۳۶k;
                        if (y0Var == v0Var) {
                            iD *= 2;
                        }
                        switch (y0Var.ordinal()) {
                            case 0:
                                obj5 = (Double) value;
                                obj5.getClass();
                                int i11111111111111117 = iH2 + iD + i4;
                                iA3 = A.k.a(i11111111111111117, i11111111111111117, iD2, iA3);
                                break;
                            case 1:
                                obj6 = (Float) value;
                                obj6.getClass();
                                iH2 = 4;
                                int i11111111111111118 = iH2 + iD + i4;
                                iA3 = A.k.a(i11111111111111118, i11111111111111118, iD2, iA3);
                                break;
                            case 2:
                                iH2 = C۰۴۷۳k.H(((Long) value).longValue());
                                int i11111111111111119 = iH2 + iD + i4;
                                iA3 = A.k.a(i11111111111111119, i11111111111111119, iD2, iA3);
                                break;
                            case 3:
                                iH2 = C۰۴۷۳k.H(((Long) value).longValue());
                                int i111111111111111110 = iH2 + iD + i4;
                                iA3 = A.k.a(i111111111111111110, i111111111111111110, iD2, iA3);
                                break;
                            case 4:
                                iH2 = C۰۴۷۳k.v(((Integer) value).intValue());
                                int i111111111111111111 = iH2 + iD + i4;
                                iA3 = A.k.a(i111111111111111111, i111111111111111111, iD2, iA3);
                                break;
                            case 5:
                            case 15:
                                obj5 = (Long) value;
                                obj5.getClass();
                                int i111111111111111112 = iH2 + iD + i4;
                                iA3 = A.k.a(i111111111111111112, i111111111111111112, iD2, iA3);
                                break;
                            case p۰۳۳j1.i.STRING_SET_FIELD_NUMBER /* 6 */:
                            case 14:
                                obj6 = (Integer) value;
                                obj6.getClass();
                                iH2 = 4;
                                int i111111111111111113 = iH2 + iD + i4;
                                iA3 = A.k.a(i111111111111111113, i111111111111111113, iD2, iA3);
                                break;
                            case p۰۳۳j1.i.DOUBLE_FIELD_NUMBER /* 7 */:
                                ((Boolean) value).getClass();
                                iH2 = 1;
                                int i111111111111111114 = iH2 + iD + i4;
                                iA3 = A.k.a(i111111111111111114, i111111111111111114, iD2, iA3);
                                break;
                            case p۰۳۳j1.i.BYTES_FIELD_NUMBER /* 8 */:
                                if (value instanceof C۰۴۶۹g) {
                                    iH2 = C۰۴۷۳k.n((C۰۴۶۹g) value);
                                } else {
                                    iH2 = C۰۴۷۳k.C((String) value);
                                }
                                int i111111111111111115 = iH2 + iD + i4;
                                iA3 = A.k.a(i111111111111111115, i111111111111111115, iD2, iA3);
                                break;
                            case 9:
                                iH2 = ((AbstractC۰۴۸۲u) ((AbstractC۰۴۶۳a) value)).b(null);
                                int i111111111111111116 = iH2 + iD + i4;
                                iA3 = A.k.a(i111111111111111116, i111111111111111116, iD2, iA3);
                                break;
                            case 10:
                                iA2 = ((AbstractC۰۴۶۳a) value).a();
                                iF2 = C۰۴۷۳k.F(iA2);
                                iH2 = iF2 + iA2;
                                int i111111111111111117 = iH2 + iD + i4;
                                iA3 = A.k.a(i111111111111111117, i111111111111111117, iD2, iA3);
                                break;
                            case 11:
                                if (value instanceof C۰۴۶۹g) {
                                    iH2 = C۰۴۷۳k.n((C۰۴۶۹g) value);
                                } else {
                                    iA2 = ((byte[]) value).length;
                                    iF2 = C۰۴۷۳k.F(iA2);
                                    iH2 = iF2 + iA2;
                                }
                                int i111111111111111118 = iH2 + iD + i4;
                                iA3 = A.k.a(i111111111111111118, i111111111111111118, iD2, iA3);
                                break;
                            case 12:
                                iH2 = C۰۴۷۳k.F(((Integer) value).intValue());
                                int i111111111111111119 = iH2 + iD + i4;
                                iA3 = A.k.a(i111111111111111119, i111111111111111119, iD2, iA3);
                                break;
                            case 13:
                                iH2 = C۰۴۷۳k.v(((Integer) value).intValue());
                                int i1111111111111111110 = iH2 + iD + i4;
                                iA3 = A.k.a(i1111111111111111110, i1111111111111111110, iD2, iA3);
                                break;
                            case 16:
                                int iIntValue11 = ((Integer) value).intValue();
                                iH2 = C۰۴۷۳k.F((iIntValue11 >> 31) ^ (iIntValue11 << 1));
                                int i1111111111111111111 = iH2 + iD + i4;
                                iA3 = A.k.a(i1111111111111111111, i1111111111111111111, iD2, iA3);
                                break;
                            case 17:
                                long jLongValue11 = ((Long) value).longValue();
                                iH2 = C۰۴۷۳k.H((jLongValue11 >> 63) ^ (jLongValue11 << 1));
                                int i1111111111111111112 = iH2 + iD + i4;
                                iA3 = A.k.a(i1111111111111111112, i1111111111111111112, iD2, iA3);
                                break;
                            default:
                                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                        }
                        break;
                    case 11:
                        if (key instanceof C۰۴۶۹g) {
                            iH = C۰۴۷۳k.n((C۰۴۶۹g) key);
                        } else {
                            iA = ((byte[]) key).length;
                            iF = C۰۴۷۳k.F(iA);
                            iH = iA + iF;
                        }
                        i4 = iH + iD3;
                        iD = C۰۴۷۳k.D(2);
                        y0Var = (y0) eVar.f۳۳۳۶k;
                        if (y0Var == v0Var) {
                            iD *= 2;
                        }
                        switch (y0Var.ordinal()) {
                            case 0:
                                obj5 = (Double) value;
                                obj5.getClass();
                                int i1111111111111111113 = iH2 + iD + i4;
                                iA3 = A.k.a(i1111111111111111113, i1111111111111111113, iD2, iA3);
                                break;
                            case 1:
                                obj6 = (Float) value;
                                obj6.getClass();
                                iH2 = 4;
                                int i1111111111111111114 = iH2 + iD + i4;
                                iA3 = A.k.a(i1111111111111111114, i1111111111111111114, iD2, iA3);
                                break;
                            case 2:
                                iH2 = C۰۴۷۳k.H(((Long) value).longValue());
                                int i1111111111111111115 = iH2 + iD + i4;
                                iA3 = A.k.a(i1111111111111111115, i1111111111111111115, iD2, iA3);
                                break;
                            case 3:
                                iH2 = C۰۴۷۳k.H(((Long) value).longValue());
                                int i1111111111111111116 = iH2 + iD + i4;
                                iA3 = A.k.a(i1111111111111111116, i1111111111111111116, iD2, iA3);
                                break;
                            case 4:
                                iH2 = C۰۴۷۳k.v(((Integer) value).intValue());
                                int i1111111111111111117 = iH2 + iD + i4;
                                iA3 = A.k.a(i1111111111111111117, i1111111111111111117, iD2, iA3);
                                break;
                            case 5:
                            case 15:
                                obj5 = (Long) value;
                                obj5.getClass();
                                int i1111111111111111118 = iH2 + iD + i4;
                                iA3 = A.k.a(i1111111111111111118, i1111111111111111118, iD2, iA3);
                                break;
                            case p۰۳۳j1.i.STRING_SET_FIELD_NUMBER /* 6 */:
                            case 14:
                                obj6 = (Integer) value;
                                obj6.getClass();
                                iH2 = 4;
                                int i1111111111111111119 = iH2 + iD + i4;
                                iA3 = A.k.a(i1111111111111111119, i1111111111111111119, iD2, iA3);
                                break;
                            case p۰۳۳j1.i.DOUBLE_FIELD_NUMBER /* 7 */:
                                ((Boolean) value).getClass();
                                iH2 = 1;
                                int i11111111111111111110 = iH2 + iD + i4;
                                iA3 = A.k.a(i11111111111111111110, i11111111111111111110, iD2, iA3);
                                break;
                            case p۰۳۳j1.i.BYTES_FIELD_NUMBER /* 8 */:
                                if (value instanceof C۰۴۶۹g) {
                                    iH2 = C۰۴۷۳k.n((C۰۴۶۹g) value);
                                } else {
                                    iH2 = C۰۴۷۳k.C((String) value);
                                }
                                int i11111111111111111111 = iH2 + iD + i4;
                                iA3 = A.k.a(i11111111111111111111, i11111111111111111111, iD2, iA3);
                                break;
                            case 9:
                                iH2 = ((AbstractC۰۴۸۲u) ((AbstractC۰۴۶۳a) value)).b(null);
                                int i11111111111111111112 = iH2 + iD + i4;
                                iA3 = A.k.a(i11111111111111111112, i11111111111111111112, iD2, iA3);
                                break;
                            case 10:
                                iA2 = ((AbstractC۰۴۶۳a) value).a();
                                iF2 = C۰۴۷۳k.F(iA2);
                                iH2 = iF2 + iA2;
                                int i11111111111111111113 = iH2 + iD + i4;
                                iA3 = A.k.a(i11111111111111111113, i11111111111111111113, iD2, iA3);
                                break;
                            case 11:
                                if (value instanceof C۰۴۶۹g) {
                                    iH2 = C۰۴۷۳k.n((C۰۴۶۹g) value);
                                } else {
                                    iA2 = ((byte[]) value).length;
                                    iF2 = C۰۴۷۳k.F(iA2);
                                    iH2 = iF2 + iA2;
                                }
                                int i11111111111111111114 = iH2 + iD + i4;
                                iA3 = A.k.a(i11111111111111111114, i11111111111111111114, iD2, iA3);
                                break;
                            case 12:
                                iH2 = C۰۴۷۳k.F(((Integer) value).intValue());
                                int i11111111111111111115 = iH2 + iD + i4;
                                iA3 = A.k.a(i11111111111111111115, i11111111111111111115, iD2, iA3);
                                break;
                            case 13:
                                iH2 = C۰۴۷۳k.v(((Integer) value).intValue());
                                int i11111111111111111116 = iH2 + iD + i4;
                                iA3 = A.k.a(i11111111111111111116, i11111111111111111116, iD2, iA3);
                                break;
                            case 16:
                                int iIntValue12 = ((Integer) value).intValue();
                                iH2 = C۰۴۷۳k.F((iIntValue12 >> 31) ^ (iIntValue12 << 1));
                                int i11111111111111111117 = iH2 + iD + i4;
                                iA3 = A.k.a(i11111111111111111117, i11111111111111111117, iD2, iA3);
                                break;
                            case 17:
                                long jLongValue12 = ((Long) value).longValue();
                                iH2 = C۰۴۷۳k.H((jLongValue12 >> 63) ^ (jLongValue12 << 1));
                                int i11111111111111111118 = iH2 + iD + i4;
                                iA3 = A.k.a(i11111111111111111118, i11111111111111111118, iD2, iA3);
                                break;
                            default:
                                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                        }
                        break;
                    case 12:
                        iH = C۰۴۷۳k.F(((Integer) key).intValue());
                        i4 = iH + iD3;
                        iD = C۰۴۷۳k.D(2);
                        y0Var = (y0) eVar.f۳۳۳۶k;
                        if (y0Var == v0Var) {
                            iD *= 2;
                        }
                        switch (y0Var.ordinal()) {
                            case 0:
                                obj5 = (Double) value;
                                obj5.getClass();
                                int i11111111111111111119 = iH2 + iD + i4;
                                iA3 = A.k.a(i11111111111111111119, i11111111111111111119, iD2, iA3);
                                break;
                            case 1:
                                obj6 = (Float) value;
                                obj6.getClass();
                                iH2 = 4;
                                int i111111111111111111110 = iH2 + iD + i4;
                                iA3 = A.k.a(i111111111111111111110, i111111111111111111110, iD2, iA3);
                                break;
                            case 2:
                                iH2 = C۰۴۷۳k.H(((Long) value).longValue());
                                int i111111111111111111111 = iH2 + iD + i4;
                                iA3 = A.k.a(i111111111111111111111, i111111111111111111111, iD2, iA3);
                                break;
                            case 3:
                                iH2 = C۰۴۷۳k.H(((Long) value).longValue());
                                int i111111111111111111112 = iH2 + iD + i4;
                                iA3 = A.k.a(i111111111111111111112, i111111111111111111112, iD2, iA3);
                                break;
                            case 4:
                                iH2 = C۰۴۷۳k.v(((Integer) value).intValue());
                                int i111111111111111111113 = iH2 + iD + i4;
                                iA3 = A.k.a(i111111111111111111113, i111111111111111111113, iD2, iA3);
                                break;
                            case 5:
                            case 15:
                                obj5 = (Long) value;
                                obj5.getClass();
                                int i111111111111111111114 = iH2 + iD + i4;
                                iA3 = A.k.a(i111111111111111111114, i111111111111111111114, iD2, iA3);
                                break;
                            case p۰۳۳j1.i.STRING_SET_FIELD_NUMBER /* 6 */:
                            case 14:
                                obj6 = (Integer) value;
                                obj6.getClass();
                                iH2 = 4;
                                int i111111111111111111115 = iH2 + iD + i4;
                                iA3 = A.k.a(i111111111111111111115, i111111111111111111115, iD2, iA3);
                                break;
                            case p۰۳۳j1.i.DOUBLE_FIELD_NUMBER /* 7 */:
                                ((Boolean) value).getClass();
                                iH2 = 1;
                                int i111111111111111111116 = iH2 + iD + i4;
                                iA3 = A.k.a(i111111111111111111116, i111111111111111111116, iD2, iA3);
                                break;
                            case p۰۳۳j1.i.BYTES_FIELD_NUMBER /* 8 */:
                                if (value instanceof C۰۴۶۹g) {
                                    iH2 = C۰۴۷۳k.n((C۰۴۶۹g) value);
                                } else {
                                    iH2 = C۰۴۷۳k.C((String) value);
                                }
                                int i111111111111111111117 = iH2 + iD + i4;
                                iA3 = A.k.a(i111111111111111111117, i111111111111111111117, iD2, iA3);
                                break;
                            case 9:
                                iH2 = ((AbstractC۰۴۸۲u) ((AbstractC۰۴۶۳a) value)).b(null);
                                int i111111111111111111118 = iH2 + iD + i4;
                                iA3 = A.k.a(i111111111111111111118, i111111111111111111118, iD2, iA3);
                                break;
                            case 10:
                                iA2 = ((AbstractC۰۴۶۳a) value).a();
                                iF2 = C۰۴۷۳k.F(iA2);
                                iH2 = iF2 + iA2;
                                int i111111111111111111119 = iH2 + iD + i4;
                                iA3 = A.k.a(i111111111111111111119, i111111111111111111119, iD2, iA3);
                                break;
                            case 11:
                                if (value instanceof C۰۴۶۹g) {
                                    iH2 = C۰۴۷۳k.n((C۰۴۶۹g) value);
                                } else {
                                    iA2 = ((byte[]) value).length;
                                    iF2 = C۰۴۷۳k.F(iA2);
                                    iH2 = iF2 + iA2;
                                }
                                int i1111111111111111111110 = iH2 + iD + i4;
                                iA3 = A.k.a(i1111111111111111111110, i1111111111111111111110, iD2, iA3);
                                break;
                            case 12:
                                iH2 = C۰۴۷۳k.F(((Integer) value).intValue());
                                int i1111111111111111111111 = iH2 + iD + i4;
                                iA3 = A.k.a(i1111111111111111111111, i1111111111111111111111, iD2, iA3);
                                break;
                            case 13:
                                iH2 = C۰۴۷۳k.v(((Integer) value).intValue());
                                int i1111111111111111111112 = iH2 + iD + i4;
                                iA3 = A.k.a(i1111111111111111111112, i1111111111111111111112, iD2, iA3);
                                break;
                            case 16:
                                int iIntValue13 = ((Integer) value).intValue();
                                iH2 = C۰۴۷۳k.F((iIntValue13 >> 31) ^ (iIntValue13 << 1));
                                int i1111111111111111111113 = iH2 + iD + i4;
                                iA3 = A.k.a(i1111111111111111111113, i1111111111111111111113, iD2, iA3);
                                break;
                            case 17:
                                long jLongValue13 = ((Long) value).longValue();
                                iH2 = C۰۴۷۳k.H((jLongValue13 >> 63) ^ (jLongValue13 << 1));
                                int i1111111111111111111114 = iH2 + iD + i4;
                                iA3 = A.k.a(i1111111111111111111114, i1111111111111111111114, iD2, iA3);
                                break;
                            default:
                                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                        }
                        break;
                    case 13:
                        iH = C۰۴۷۳k.v(((Integer) key).intValue());
                        i4 = iH + iD3;
                        iD = C۰۴۷۳k.D(2);
                        y0Var = (y0) eVar.f۳۳۳۶k;
                        if (y0Var == v0Var) {
                            iD *= 2;
                        }
                        switch (y0Var.ordinal()) {
                            case 0:
                                obj5 = (Double) value;
                                obj5.getClass();
                                int i1111111111111111111115 = iH2 + iD + i4;
                                iA3 = A.k.a(i1111111111111111111115, i1111111111111111111115, iD2, iA3);
                                break;
                            case 1:
                                obj6 = (Float) value;
                                obj6.getClass();
                                iH2 = 4;
                                int i1111111111111111111116 = iH2 + iD + i4;
                                iA3 = A.k.a(i1111111111111111111116, i1111111111111111111116, iD2, iA3);
                                break;
                            case 2:
                                iH2 = C۰۴۷۳k.H(((Long) value).longValue());
                                int i1111111111111111111117 = iH2 + iD + i4;
                                iA3 = A.k.a(i1111111111111111111117, i1111111111111111111117, iD2, iA3);
                                break;
                            case 3:
                                iH2 = C۰۴۷۳k.H(((Long) value).longValue());
                                int i1111111111111111111118 = iH2 + iD + i4;
                                iA3 = A.k.a(i1111111111111111111118, i1111111111111111111118, iD2, iA3);
                                break;
                            case 4:
                                iH2 = C۰۴۷۳k.v(((Integer) value).intValue());
                                int i1111111111111111111119 = iH2 + iD + i4;
                                iA3 = A.k.a(i1111111111111111111119, i1111111111111111111119, iD2, iA3);
                                break;
                            case 5:
                            case 15:
                                obj5 = (Long) value;
                                obj5.getClass();
                                int i11111111111111111111110 = iH2 + iD + i4;
                                iA3 = A.k.a(i11111111111111111111110, i11111111111111111111110, iD2, iA3);
                                break;
                            case p۰۳۳j1.i.STRING_SET_FIELD_NUMBER /* 6 */:
                            case 14:
                                obj6 = (Integer) value;
                                obj6.getClass();
                                iH2 = 4;
                                int i11111111111111111111111 = iH2 + iD + i4;
                                iA3 = A.k.a(i11111111111111111111111, i11111111111111111111111, iD2, iA3);
                                break;
                            case p۰۳۳j1.i.DOUBLE_FIELD_NUMBER /* 7 */:
                                ((Boolean) value).getClass();
                                iH2 = 1;
                                int i11111111111111111111112 = iH2 + iD + i4;
                                iA3 = A.k.a(i11111111111111111111112, i11111111111111111111112, iD2, iA3);
                                break;
                            case p۰۳۳j1.i.BYTES_FIELD_NUMBER /* 8 */:
                                if (value instanceof C۰۴۶۹g) {
                                    iH2 = C۰۴۷۳k.n((C۰۴۶۹g) value);
                                } else {
                                    iH2 = C۰۴۷۳k.C((String) value);
                                }
                                int i11111111111111111111113 = iH2 + iD + i4;
                                iA3 = A.k.a(i11111111111111111111113, i11111111111111111111113, iD2, iA3);
                                break;
                            case 9:
                                iH2 = ((AbstractC۰۴۸۲u) ((AbstractC۰۴۶۳a) value)).b(null);
                                int i11111111111111111111114 = iH2 + iD + i4;
                                iA3 = A.k.a(i11111111111111111111114, i11111111111111111111114, iD2, iA3);
                                break;
                            case 10:
                                iA2 = ((AbstractC۰۴۶۳a) value).a();
                                iF2 = C۰۴۷۳k.F(iA2);
                                iH2 = iF2 + iA2;
                                int i11111111111111111111115 = iH2 + iD + i4;
                                iA3 = A.k.a(i11111111111111111111115, i11111111111111111111115, iD2, iA3);
                                break;
                            case 11:
                                if (value instanceof C۰۴۶۹g) {
                                    iH2 = C۰۴۷۳k.n((C۰۴۶۹g) value);
                                } else {
                                    iA2 = ((byte[]) value).length;
                                    iF2 = C۰۴۷۳k.F(iA2);
                                    iH2 = iF2 + iA2;
                                }
                                int i11111111111111111111116 = iH2 + iD + i4;
                                iA3 = A.k.a(i11111111111111111111116, i11111111111111111111116, iD2, iA3);
                                break;
                            case 12:
                                iH2 = C۰۴۷۳k.F(((Integer) value).intValue());
                                int i11111111111111111111117 = iH2 + iD + i4;
                                iA3 = A.k.a(i11111111111111111111117, i11111111111111111111117, iD2, iA3);
                                break;
                            case 13:
                                iH2 = C۰۴۷۳k.v(((Integer) value).intValue());
                                int i11111111111111111111118 = iH2 + iD + i4;
                                iA3 = A.k.a(i11111111111111111111118, i11111111111111111111118, iD2, iA3);
                                break;
                            case 16:
                                int iIntValue14 = ((Integer) value).intValue();
                                iH2 = C۰۴۷۳k.F((iIntValue14 >> 31) ^ (iIntValue14 << 1));
                                int i11111111111111111111119 = iH2 + iD + i4;
                                iA3 = A.k.a(i11111111111111111111119, i11111111111111111111119, iD2, iA3);
                                break;
                            case 17:
                                long jLongValue14 = ((Long) value).longValue();
                                iH2 = C۰۴۷۳k.H((jLongValue14 >> 63) ^ (jLongValue14 << 1));
                                int i111111111111111111111110 = iH2 + iD + i4;
                                iA3 = A.k.a(i111111111111111111111110, i111111111111111111111110, iD2, iA3);
                                break;
                            default:
                                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                        }
                        break;
                    case 16:
                        int iIntValue15 = ((Integer) key).intValue();
                        iH = C۰۴۷۳k.F((iIntValue15 >> 31) ^ (iIntValue15 << 1));
                        i4 = iH + iD3;
                        iD = C۰۴۷۳k.D(2);
                        y0Var = (y0) eVar.f۳۳۳۶k;
                        if (y0Var == v0Var) {
                            iD *= 2;
                        }
                        switch (y0Var.ordinal()) {
                            case 0:
                                obj5 = (Double) value;
                                obj5.getClass();
                                int i111111111111111111111111 = iH2 + iD + i4;
                                iA3 = A.k.a(i111111111111111111111111, i111111111111111111111111, iD2, iA3);
                                break;
                            case 1:
                                obj6 = (Float) value;
                                obj6.getClass();
                                iH2 = 4;
                                int i111111111111111111111112 = iH2 + iD + i4;
                                iA3 = A.k.a(i111111111111111111111112, i111111111111111111111112, iD2, iA3);
                                break;
                            case 2:
                                iH2 = C۰۴۷۳k.H(((Long) value).longValue());
                                int i111111111111111111111113 = iH2 + iD + i4;
                                iA3 = A.k.a(i111111111111111111111113, i111111111111111111111113, iD2, iA3);
                                break;
                            case 3:
                                iH2 = C۰۴۷۳k.H(((Long) value).longValue());
                                int i111111111111111111111114 = iH2 + iD + i4;
                                iA3 = A.k.a(i111111111111111111111114, i111111111111111111111114, iD2, iA3);
                                break;
                            case 4:
                                iH2 = C۰۴۷۳k.v(((Integer) value).intValue());
                                int i111111111111111111111115 = iH2 + iD + i4;
                                iA3 = A.k.a(i111111111111111111111115, i111111111111111111111115, iD2, iA3);
                                break;
                            case 5:
                            case 15:
                                obj5 = (Long) value;
                                obj5.getClass();
                                int i111111111111111111111116 = iH2 + iD + i4;
                                iA3 = A.k.a(i111111111111111111111116, i111111111111111111111116, iD2, iA3);
                                break;
                            case p۰۳۳j1.i.STRING_SET_FIELD_NUMBER /* 6 */:
                            case 14:
                                obj6 = (Integer) value;
                                obj6.getClass();
                                iH2 = 4;
                                int i111111111111111111111117 = iH2 + iD + i4;
                                iA3 = A.k.a(i111111111111111111111117, i111111111111111111111117, iD2, iA3);
                                break;
                            case p۰۳۳j1.i.DOUBLE_FIELD_NUMBER /* 7 */:
                                ((Boolean) value).getClass();
                                iH2 = 1;
                                int i111111111111111111111118 = iH2 + iD + i4;
                                iA3 = A.k.a(i111111111111111111111118, i111111111111111111111118, iD2, iA3);
                                break;
                            case p۰۳۳j1.i.BYTES_FIELD_NUMBER /* 8 */:
                                if (value instanceof C۰۴۶۹g) {
                                    iH2 = C۰۴۷۳k.n((C۰۴۶۹g) value);
                                } else {
                                    iH2 = C۰۴۷۳k.C((String) value);
                                }
                                int i111111111111111111111119 = iH2 + iD + i4;
                                iA3 = A.k.a(i111111111111111111111119, i111111111111111111111119, iD2, iA3);
                                break;
                            case 9:
                                iH2 = ((AbstractC۰۴۸۲u) ((AbstractC۰۴۶۳a) value)).b(null);
                                int i1111111111111111111111110 = iH2 + iD + i4;
                                iA3 = A.k.a(i1111111111111111111111110, i1111111111111111111111110, iD2, iA3);
                                break;
                            case 10:
                                iA2 = ((AbstractC۰۴۶۳a) value).a();
                                iF2 = C۰۴۷۳k.F(iA2);
                                iH2 = iF2 + iA2;
                                int i1111111111111111111111111 = iH2 + iD + i4;
                                iA3 = A.k.a(i1111111111111111111111111, i1111111111111111111111111, iD2, iA3);
                                break;
                            case 11:
                                if (value instanceof C۰۴۶۹g) {
                                    iH2 = C۰۴۷۳k.n((C۰۴۶۹g) value);
                                } else {
                                    iA2 = ((byte[]) value).length;
                                    iF2 = C۰۴۷۳k.F(iA2);
                                    iH2 = iF2 + iA2;
                                }
                                int i1111111111111111111111112 = iH2 + iD + i4;
                                iA3 = A.k.a(i1111111111111111111111112, i1111111111111111111111112, iD2, iA3);
                                break;
                            case 12:
                                iH2 = C۰۴۷۳k.F(((Integer) value).intValue());
                                int i1111111111111111111111113 = iH2 + iD + i4;
                                iA3 = A.k.a(i1111111111111111111111113, i1111111111111111111111113, iD2, iA3);
                                break;
                            case 13:
                                iH2 = C۰۴۷۳k.v(((Integer) value).intValue());
                                int i1111111111111111111111114 = iH2 + iD + i4;
                                iA3 = A.k.a(i1111111111111111111111114, i1111111111111111111111114, iD2, iA3);
                                break;
                            case 16:
                                int iIntValue16 = ((Integer) value).intValue();
                                iH2 = C۰۴۷۳k.F((iIntValue16 >> 31) ^ (iIntValue16 << 1));
                                int i1111111111111111111111115 = iH2 + iD + i4;
                                iA3 = A.k.a(i1111111111111111111111115, i1111111111111111111111115, iD2, iA3);
                                break;
                            case 17:
                                long jLongValue15 = ((Long) value).longValue();
                                iH2 = C۰۴۷۳k.H((jLongValue15 >> 63) ^ (jLongValue15 << 1));
                                int i1111111111111111111111116 = iH2 + iD + i4;
                                iA3 = A.k.a(i1111111111111111111111116, i1111111111111111111111116, iD2, iA3);
                                break;
                            default:
                                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                        }
                        break;
                    case 17:
                        long jLongValue16 = ((Long) key).longValue();
                        iH = C۰۴۷۳k.H((jLongValue16 << 1) ^ (jLongValue16 >> 63));
                        i4 = iH + iD3;
                        iD = C۰۴۷۳k.D(2);
                        y0Var = (y0) eVar.f۳۳۳۶k;
                        if (y0Var == v0Var) {
                            iD *= 2;
                        }
                        switch (y0Var.ordinal()) {
                            case 0:
                                obj5 = (Double) value;
                                obj5.getClass();
                                int i1111111111111111111111117 = iH2 + iD + i4;
                                iA3 = A.k.a(i1111111111111111111111117, i1111111111111111111111117, iD2, iA3);
                                break;
                            case 1:
                                obj6 = (Float) value;
                                obj6.getClass();
                                iH2 = 4;
                                int i1111111111111111111111118 = iH2 + iD + i4;
                                iA3 = A.k.a(i1111111111111111111111118, i1111111111111111111111118, iD2, iA3);
                                break;
                            case 2:
                                iH2 = C۰۴۷۳k.H(((Long) value).longValue());
                                int i1111111111111111111111119 = iH2 + iD + i4;
                                iA3 = A.k.a(i1111111111111111111111119, i1111111111111111111111119, iD2, iA3);
                                break;
                            case 3:
                                iH2 = C۰۴۷۳k.H(((Long) value).longValue());
                                int i11111111111111111111111110 = iH2 + iD + i4;
                                iA3 = A.k.a(i11111111111111111111111110, i11111111111111111111111110, iD2, iA3);
                                break;
                            case 4:
                                iH2 = C۰۴۷۳k.v(((Integer) value).intValue());
                                int i11111111111111111111111111 = iH2 + iD + i4;
                                iA3 = A.k.a(i11111111111111111111111111, i11111111111111111111111111, iD2, iA3);
                                break;
                            case 5:
                            case 15:
                                obj5 = (Long) value;
                                obj5.getClass();
                                int i11111111111111111111111112 = iH2 + iD + i4;
                                iA3 = A.k.a(i11111111111111111111111112, i11111111111111111111111112, iD2, iA3);
                                break;
                            case p۰۳۳j1.i.STRING_SET_FIELD_NUMBER /* 6 */:
                            case 14:
                                obj6 = (Integer) value;
                                obj6.getClass();
                                iH2 = 4;
                                int i11111111111111111111111113 = iH2 + iD + i4;
                                iA3 = A.k.a(i11111111111111111111111113, i11111111111111111111111113, iD2, iA3);
                                break;
                            case p۰۳۳j1.i.DOUBLE_FIELD_NUMBER /* 7 */:
                                ((Boolean) value).getClass();
                                iH2 = 1;
                                int i11111111111111111111111114 = iH2 + iD + i4;
                                iA3 = A.k.a(i11111111111111111111111114, i11111111111111111111111114, iD2, iA3);
                                break;
                            case p۰۳۳j1.i.BYTES_FIELD_NUMBER /* 8 */:
                                if (value instanceof C۰۴۶۹g) {
                                    iH2 = C۰۴۷۳k.n((C۰۴۶۹g) value);
                                } else {
                                    iH2 = C۰۴۷۳k.C((String) value);
                                }
                                int i11111111111111111111111115 = iH2 + iD + i4;
                                iA3 = A.k.a(i11111111111111111111111115, i11111111111111111111111115, iD2, iA3);
                                break;
                            case 9:
                                iH2 = ((AbstractC۰۴۸۲u) ((AbstractC۰۴۶۳a) value)).b(null);
                                int i11111111111111111111111116 = iH2 + iD + i4;
                                iA3 = A.k.a(i11111111111111111111111116, i11111111111111111111111116, iD2, iA3);
                                break;
                            case 10:
                                iA2 = ((AbstractC۰۴۶۳a) value).a();
                                iF2 = C۰۴۷۳k.F(iA2);
                                iH2 = iF2 + iA2;
                                int i11111111111111111111111117 = iH2 + iD + i4;
                                iA3 = A.k.a(i11111111111111111111111117, i11111111111111111111111117, iD2, iA3);
                                break;
                            case 11:
                                if (value instanceof C۰۴۶۹g) {
                                    iH2 = C۰۴۷۳k.n((C۰۴۶۹g) value);
                                } else {
                                    iA2 = ((byte[]) value).length;
                                    iF2 = C۰۴۷۳k.F(iA2);
                                    iH2 = iF2 + iA2;
                                }
                                int i11111111111111111111111118 = iH2 + iD + i4;
                                iA3 = A.k.a(i11111111111111111111111118, i11111111111111111111111118, iD2, iA3);
                                break;
                            case 12:
                                iH2 = C۰۴۷۳k.F(((Integer) value).intValue());
                                int i11111111111111111111111119 = iH2 + iD + i4;
                                iA3 = A.k.a(i11111111111111111111111119, i11111111111111111111111119, iD2, iA3);
                                break;
                            case 13:
                                iH2 = C۰۴۷۳k.v(((Integer) value).intValue());
                                int i111111111111111111111111110 = iH2 + iD + i4;
                                iA3 = A.k.a(i111111111111111111111111110, i111111111111111111111111110, iD2, iA3);
                                break;
                            case 16:
                                int iIntValue17 = ((Integer) value).intValue();
                                iH2 = C۰۴۷۳k.F((iIntValue17 >> 31) ^ (iIntValue17 << 1));
                                int i111111111111111111111111111 = iH2 + iD + i4;
                                iA3 = A.k.a(i111111111111111111111111111, i111111111111111111111111111, iD2, iA3);
                                break;
                            case 17:
                                long jLongValue17 = ((Long) value).longValue();
                                iH2 = C۰۴۷۳k.H((jLongValue17 >> 63) ^ (jLongValue17 << 1));
                                int i111111111111111111111111112 = iH2 + iD + i4;
                                iA3 = A.k.a(i111111111111111111111111112, i111111111111111111111111112, iD2, iA3);
                                break;
                            default:
                                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                        }
                        break;
                    default:
                        throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                }
            }
        }
        return iA3;
    }

    public static I b(Object obj, Object obj2) {
        I iB = (I) obj;
        I i3 = (I) obj2;
        if (!i3.isEmpty()) {
            if (!iB.f۷۲۸۵h) {
                iB = iB.b();
            }
            iB.a();
            if (!i3.isEmpty()) {
                iB.putAll(i3);
            }
        }
        return iB;
    }

    public static void c(Object obj) {
        ((I) obj).f۷۲۸۵h = false;
    }
}
