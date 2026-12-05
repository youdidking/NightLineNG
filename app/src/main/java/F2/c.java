package F2;

import java.io.Serializable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class c implements Serializable, Comparable {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final c f۲۰۹۹k = new c(new byte[0]);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final byte[] f۲۱۰۰h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public transient int f۲۱۰۱i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public transient String f۲۱۰۲j;

    public c(byte[] bArr) {
        p۰۴۵m2.j.f(bArr, "data");
        this.f۲۱۰۰h = bArr;
    }

    public static int e(c cVar, c cVar2) {
        cVar.getClass();
        p۰۴۵m2.j.f(cVar2, "other");
        return cVar.d(0, cVar2.f۲۱۰۰h);
    }

    public static int i(c cVar, c cVar2) {
        cVar.getClass();
        p۰۴۵m2.j.f(cVar2, "other");
        return cVar.h(-1234567890, cVar2.f۲۱۰۰h);
    }

    public static /* synthetic */ c m(c cVar, int i3, int i4, int i5) {
        if ((i5 & 1) != 0) {
            i3 = 0;
        }
        if ((i5 & 2) != 0) {
            i4 = -1234567890;
        }
        return cVar.l(i3, i4);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0031, code lost:
    
        if (r0 < r1) goto L۹;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0034, code lost:
    
        return -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:?, code lost:
    
        return 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0028, code lost:
    
        if (r7 < r8) goto L۹;
     */
    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int compareTo(F2.c r10) {
        /*
            r9 = this;
            java.lang.String r0 = "other"
            p۰۴۵m2.j.f(r10, r0)
            int r0 = r9.b()
            int r1 = r10.b()
            int r2 = java.lang.Math.min(r0, r1)
            r3 = 0
            r4 = r3
        L13:
            r5 = -1
            r6 = 1
            if (r4 >= r2) goto L2e
            byte r7 = r9.g(r4)
            r7 = r7 & 255(0xff, float:3.57E-43)
            byte r8 = r10.g(r4)
            r8 = r8 & 255(0xff, float:3.57E-43)
            if (r7 != r8) goto L28
            int r4 = r4 + 1
            goto L13
        L28:
            if (r7 >= r8) goto L2c
        L2a:
            r3 = r5
            goto L34
        L2c:
            r3 = r6
            goto L34
        L2e:
            if (r0 != r1) goto L31
            goto L34
        L31:
            if (r0 >= r1) goto L2c
            goto L2a
        L34:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: F2.c.compareTo(F2.c):int");
    }

    public int b() {
        return this.f۲۱۰۰h.length;
    }

    public String c() {
        byte[] bArr = this.f۲۱۰۰h;
        char[] cArr = new char[bArr.length * 2];
        int i3 = 0;
        for (byte b3 : bArr) {
            int i4 = i3 + 1;
            char[] cArr2 = G2.a.f۲۵۱۸a;
            cArr[i3] = cArr2[(b3 >> 4) & 15];
            i3 += 2;
            cArr[i4] = cArr2[b3 & 15];
        }
        return new String(cArr);
    }

    public int d(int i3, byte[] bArr) {
        p۰۴۵m2.j.f(bArr, "other");
        byte[] bArr2 = this.f۲۱۰۰h;
        int length = bArr2.length - bArr.length;
        int iMax = Math.max(i3, 0);
        if (iMax <= length) {
            while (!p۰۳۶k0.c.G(iMax, 0, bArr.length, bArr2, bArr)) {
                if (iMax != length) {
                    iMax++;
                }
            }
            return iMax;
        }
        return -1;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof c) {
            c cVar = (c) obj;
            int iB = cVar.b();
            byte[] bArr = this.f۲۱۰۰h;
            if (iB == bArr.length && cVar.k(0, bArr, 0, bArr.length)) {
                return true;
            }
        }
        return false;
    }

    public byte[] f() {
        return this.f۲۱۰۰h;
    }

    public byte g(int i3) {
        return this.f۲۱۰۰h[i3];
    }

    public int h(int i3, byte[] bArr) {
        p۰۴۵m2.j.f(bArr, "other");
        if (i3 == -1234567890) {
            i3 = b();
        }
        byte[] bArr2 = this.f۲۱۰۰h;
        for (int iMin = Math.min(i3, bArr2.length - bArr.length); -1 < iMin; iMin--) {
            if (p۰۳۶k0.c.G(iMin, 0, bArr.length, bArr2, bArr)) {
                return iMin;
            }
        }
        return -1;
    }

    public int hashCode() {
        int i3 = this.f۲۱۰۱i;
        if (i3 != 0) {
            return i3;
        }
        int iHashCode = Arrays.hashCode(this.f۲۱۰۰h);
        this.f۲۱۰۱i = iHashCode;
        return iHashCode;
    }

    public boolean j(int i3, c cVar, int i4) {
        p۰۴۵m2.j.f(cVar, "other");
        return cVar.k(0, this.f۲۱۰۰h, i3, i4);
    }

    public boolean k(int i3, byte[] bArr, int i4, int i5) {
        p۰۴۵m2.j.f(bArr, "other");
        if (i3 >= 0) {
            byte[] bArr2 = this.f۲۱۰۰h;
            if (i3 <= bArr2.length - i5 && i4 >= 0 && i4 <= bArr.length - i5 && p۰۳۶k0.c.G(i3, i4, i5, bArr2, bArr)) {
                return true;
            }
        }
        return false;
    }

    public c l(int i3, int i4) {
        if (i4 == -1234567890) {
            i4 = b();
        }
        if (i3 < 0) {
            throw new IllegalArgumentException("beginIndex < 0".toString());
        }
        byte[] bArr = this.f۲۱۰۰h;
        if (i4 > bArr.length) {
            throw new IllegalArgumentException(A.k.j(new StringBuilder("endIndex > length("), bArr.length, ')').toString());
        }
        if (i4 - i3 >= 0) {
            return (i3 == 0 && i4 == bArr.length) ? this : new c(Z1.m.d0(bArr, i3, i4));
        }
        throw new IllegalArgumentException("endIndex < beginIndex".toString());
    }

    public final String n() {
        String str = this.f۲۱۰۲j;
        if (str != null) {
            return str;
        }
        byte[] bArrF = f();
        p۰۴۵m2.j.f(bArrF, "<this>");
        String str2 = new String(bArrF, p۰۷۱u2.a.f۱۱۶۰۰a);
        this.f۲۱۰۲j = str2;
        return str2;
    }

    public void o(a aVar, int i3) {
        p۰۴۵m2.j.f(aVar, "buffer");
        aVar.C(this.f۲۱۰۰h, 0, i3);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x003c A[EDGE_INSN: B:22:0x003c->B:180:0x01a6 BREAK  A[LOOP:0: B:6:0x000f->B:240:0x000f]] */
    public String toString() {
        StringBuilder sb;
        StringBuilder sb2;
        byte b3;
        int i3;
        byte[] bArr = this.f۲۱۰۰h;
        if (bArr.length == 0) {
            return "[size=0]";
        }
        int length = bArr.length;
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        loop0: while (i4 < length) {
            byte b4 = bArr[i4];
            if (b4 < 0) {
                if ((b4 >> 5) != -2) {
                    if ((b4 >> 4) != -2) {
                        if ((b4 >> 3) != -2) {
                            if (i6 == 64) {
                                break;
                            }
                            i5 = -1;
                            break;
                        }
                        int i7 = i4 + 3;
                        if (length > i7) {
                            byte b5 = bArr[i4 + 1];
                            if ((b5 & 192) != 128) {
                                if (i6 == 64) {
                                    break;
                                }
                                i5 = -1;
                                break;
                            }
                            byte b6 = bArr[i4 + 2];
                            if ((b6 & 192) != 128) {
                                if (i6 == 64) {
                                    break;
                                }
                                i5 = -1;
                                break;
                            }
                            byte b7 = bArr[i7];
                            if ((b7 & 192) != 128) {
                                if (i6 == 64) {
                                    break;
                                }
                                i5 = -1;
                                break;
                            }
                            int i8 = (((b7 ^ 3678080) ^ (b6 << 6)) ^ (b5 << 12)) ^ (b4 << 18);
                            if (i8 <= 1114111) {
                                if (55296 <= i8 && i8 < 57344) {
                                    if (i6 == 64) {
                                        break;
                                    }
                                    i5 = -1;
                                    break;
                                }
                                if (i8 >= 65536) {
                                    i3 = i6 + 1;
                                    if (i6 == 64) {
                                        break;
                                    }
                                    if ((i8 != 10 && i8 != 13 && ((i8 >= 0 && i8 < 32) || (127 <= i8 && i8 < 160))) || i8 == 65533) {
                                        i5 = -1;
                                        break;
                                    }
                                    i5 += i8 < 65536 ? 1 : 2;
                                    i4 += 4;
                                    i6 = i3;
                                } else {
                                    if (i6 == 64) {
                                        break;
                                    }
                                    i5 = -1;
                                    break;
                                }
                            } else {
                                if (i6 == 64) {
                                    break;
                                }
                                i5 = -1;
                                break;
                            }
                        } else {
                            if (i6 == 64) {
                                break;
                            }
                            i5 = -1;
                            break;
                        }
                    } else {
                        int i9 = i4 + 2;
                        if (length > i9) {
                            byte b8 = bArr[i4 + 1];
                            if ((b8 & 192) != 128) {
                                if (i6 == 64) {
                                    break;
                                }
                                i5 = -1;
                                break;
                            }
                            byte b9 = bArr[i9];
                            if ((b9 & 192) != 128) {
                                if (i6 == 64) {
                                    break;
                                }
                                i5 = -1;
                                break;
                            }
                            int i10 = ((b9 ^ (-123008)) ^ (b8 << 6)) ^ (b4 << 12);
                            if (i10 >= 2048) {
                                if (55296 <= i10 && i10 < 57344) {
                                    if (i6 == 64) {
                                        break;
                                    }
                                    i5 = -1;
                                    break;
                                }
                                i3 = i6 + 1;
                                if (i6 == 64) {
                                    break;
                                }
                                if ((i10 != 10 && i10 != 13 && ((i10 >= 0 && i10 < 32) || (127 <= i10 && i10 < 160))) || i10 == 65533) {
                                    i5 = -1;
                                    break;
                                }
                                i5 += i10 < 65536 ? 1 : 2;
                                i4 += 3;
                                i6 = i3;
                            } else {
                                if (i6 == 64) {
                                    break;
                                }
                                i5 = -1;
                                break;
                            }
                        } else {
                            if (i6 == 64) {
                                break;
                            }
                            i5 = -1;
                            break;
                        }
                    }
                } else {
                    int i11 = i4 + 1;
                    if (length > i11) {
                        byte b10 = bArr[i11];
                        if ((b10 & 192) != 128) {
                            if (i6 == 64) {
                                break;
                            }
                            i5 = -1;
                            break;
                        }
                        int i12 = (b10 ^ 3968) ^ (b4 << 6);
                        if (i12 >= 128) {
                            i3 = i6 + 1;
                            if (i6 == 64) {
                                break;
                            }
                            if ((i12 != 10 && i12 != 13 && ((i12 >= 0 && i12 < 32) || (127 <= i12 && i12 < 160))) || i12 == 65533) {
                                i5 = -1;
                                break;
                            }
                            i5 += i12 < 65536 ? 1 : 2;
                            i4 += 2;
                            i6 = i3;
                        } else {
                            if (i6 == 64) {
                                break;
                            }
                            i5 = -1;
                            break;
                        }
                    } else {
                        if (i6 == 64) {
                            break;
                        }
                        i5 = -1;
                        break;
                    }
                }
            } else {
                int i13 = i6 + 1;
                if (i6 == 64) {
                    break;
                }
                if ((b4 == 10 || b4 == 13 || ((b4 < 0 || b4 >= 32) && (127 > b4 || b4 >= 160))) && b4 != 65533) {
                    i5 += b4 < 65536 ? 1 : 2;
                    i4++;
                    while (true) {
                        i6 = i13;
                        if (i4 < length && (b3 = bArr[i4]) >= 0) {
                            i4++;
                            i13 = i6 + 1;
                            if (i6 == 64) {
                                break loop0;
                            }
                            if ((b3 == 10 || b3 == 13 || ((b3 < 0 || b3 >= 32) && (127 > b3 || b3 >= 160))) && b3 != 65533) {
                                i5 += b3 < 65536 ? 1 : 2;
                            }
                        }
                    }
                }
                i5 = -1;
                break;
            }
        }
        if (i5 == -1) {
            if (bArr.length <= 64) {
                sb = new StringBuilder("[hex=");
                sb.append(c());
                sb.append(']');
                return sb.toString();
            }
            sb2 = new StringBuilder("[size=");
            sb2.append(bArr.length);
            sb2.append(" hex=");
            if (64 > bArr.length) {
                throw new IllegalArgumentException(A.k.j(new StringBuilder("endIndex > length("), bArr.length, ')').toString());
            }
            sb2.append((64 == bArr.length ? this : new c(Z1.m.d0(bArr, 0, 64))).c());
            sb2.append("…]");
            return sb2.toString();
        }
        String strN = n();
        String strSubstring = strN.substring(0, i5);
        p۰۴۵m2.j.e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        String strT = p۰۷۱u2.n.t(p۰۷۱u2.n.t(p۰۷۱u2.n.t(strSubstring, "\\", "\\\\"), "\n", "\\n"), "\r", "\\r");
        if (i5 >= strN.length()) {
            sb = new StringBuilder("[text=");
            sb.append(strT);
            sb.append(']');
            return sb.toString();
        }
        sb2 = new StringBuilder("[size=");
        sb2.append(bArr.length);
        sb2.append(" text=");
        sb2.append(strT);
        sb2.append("…]");
        return sb2.toString();
    }
}
