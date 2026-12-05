package androidx.datastore.preferences.protobuf;

import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class M {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final char[] f۷۲۸۸a;

    static {
        char[] cArr = new char[80];
        f۷۲۸۸a = cArr;
        Arrays.fill(cArr, ' ');
    }

    public static void a(int i3, StringBuilder sb) {
        while (i3 > 0) {
            int i4 = 80;
            if (i3 <= 80) {
                i4 = i3;
            }
            sb.append(f۷۲۸۸a, 0, i4);
            i3 -= i4;
        }
    }

    public static void b(StringBuilder sb, int i3, String str, Object obj) {
        String strC;
        if (obj instanceof List) {
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                b(sb, i3, str, it.next());
            }
            return;
        }
        if (obj instanceof Map) {
            Iterator it2 = ((Map) obj).entrySet().iterator();
            while (it2.hasNext()) {
                b(sb, i3, str, (Map.Entry) it2.next());
            }
            return;
        }
        sb.append('\n');
        a(i3, sb);
        if (!str.isEmpty()) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(Character.toLowerCase(str.charAt(0)));
            for (int i4 = 1; i4 < str.length(); i4++) {
                char cCharAt = str.charAt(i4);
                if (Character.isUpperCase(cCharAt)) {
                    sb2.append("_");
                }
                sb2.append(Character.toLowerCase(cCharAt));
            }
            str = sb2.toString();
        }
        sb.append(str);
        if (obj instanceof String) {
            sb.append(": \"");
            C۰۴۶۹g r6 = C۰۴۶۹g.f۷۳۵۱j;
            strC = c0.c(new C۰۴۶۹g(((String) obj).getBytes(AbstractC۰۴۸۴w.f۷۴۱۴a)));
        } else {
            if (!(obj instanceof C۰۴۶۹g)) {
                if (obj instanceof AbstractC۰۴۸۲u) {
                    sb.append(" {");
                    c((AbstractC۰۴۸۲u) obj, sb, i3 + 2);
                } else if (!(obj instanceof Map.Entry)) {
                    sb.append(": ");
                    sb.append(obj);
                    return;
                } else {
                    sb.append(" {");
                    Map.Entry entry = (Map.Entry) obj;
                    int i5 = i3 + 2;
                    b(sb, i5, "key", entry.getKey());
                    b(sb, i5, "value", entry.getValue());
                }
                sb.append("\n");
                a(i3, sb);
                sb.append("}");
                return;
            }
            sb.append(": \"");
            strC = c0.c((C۰۴۶۹g) obj);
        }
        sb.append(strC);
        sb.append('\"');
    }

    /* JADX WARN: Code duplicated, block: B:103:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:106:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:107:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:109:0x0205  */
    /* JADX WARN: Code duplicated, block: B:127:0x00e7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:128:0x00e7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:64:0x015e  */
    /* JADX WARN: Code duplicated, block: B:66:0x0170  */
    /* JADX WARN: Code duplicated, block: B:68:0x0178  */
    /* JADX WARN: Code duplicated, block: B:70:0x017d  */
    /* JADX WARN: Code duplicated, block: B:71:0x0187  */
    /* JADX WARN: Code duplicated, block: B:73:0x018b  */
    /* JADX WARN: Code duplicated, block: B:75:0x0194  */
    /* JADX WARN: Code duplicated, block: B:76:0x0196  */
    /* JADX WARN: Code duplicated, block: B:78:0x019a  */
    /* JADX WARN: Code duplicated, block: B:81:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:83:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:86:0x01be  */
    /* JADX WARN: Code duplicated, block: B:88:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:90:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:92:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:93:0x01d0  */
    public static void c(AbstractC۰۴۶۳a r20, StringBuilder sb, int i3) {
        int i4;
        Method method;
        Method method2;
        Object objH;
        boolean zBooleanValue;
        Object obj;
        boolean zEquals;
        Method method3;
        String strSubstring;
        Object objH2;
        Method method4;
        HashSet hashSet = new HashSet();
        HashMap map = new HashMap();
        TreeMap treeMap = new TreeMap();
        Method[] declaredMethods = r20.getClass().getDeclaredMethods();
        int length = declaredMethods.length;
        int i5 = 0;
        while (true) {
            i4 = 3;
            if (i5 >= length) {
                break;
            }
            Method method5 = declaredMethods[i5];
            if (!Modifier.isStatic(method5.getModifiers()) && method5.getName().length() >= 3) {
                if (method5.getName().startsWith("set")) {
                    hashSet.add(method5.getName());
                } else if (Modifier.isPublic(method5.getModifiers()) && method5.getParameterTypes().length == 0) {
                    if (method5.getName().startsWith("has")) {
                        map.put(method5.getName(), method5);
                    } else if (method5.getName().startsWith("get")) {
                        treeMap.put(method5.getName(), method5);
                    }
                }
            }
            i5++;
        }
        for (Map.Entry entry : treeMap.entrySet()) {
            String strSubstring2 = ((String) entry.getKey()).substring(i4);
            if (!strSubstring2.endsWith("List") || strSubstring2.endsWith("OrBuilderList") || strSubstring2.equals("List") || (method4 = (Method) entry.getValue()) == null || !method4.getReturnType().equals(List.class)) {
                if (strSubstring2.endsWith("Map") && !strSubstring2.equals("Map") && (method3 = (Method) entry.getValue()) != null && method3.getReturnType().equals(Map.class) && !method3.isAnnotationPresent(Deprecated.class) && Modifier.isPublic(method3.getModifiers())) {
                    strSubstring = strSubstring2.substring(0, strSubstring2.length() - 3);
                    objH2 = AbstractC۰۴۸۲u.h(method3, r20, new Object[0]);
                } else if (hashSet.contains("set".concat(strSubstring2))) {
                    if (strSubstring2.endsWith("Bytes")) {
                        if (!treeMap.containsKey("get" + strSubstring2.substring(0, strSubstring2.length() - 5))) {
                            method = (Method) entry.getValue();
                            method2 = (Method) map.get("has".concat(strSubstring2));
                            if (method != null) {
                                objH = AbstractC۰۴۸۲u.h(method, r20, new Object[0]);
                                if (method2 == null) {
                                    zBooleanValue = true;
                                    if (objH instanceof Boolean) {
                                        zEquals = !((Boolean) objH).booleanValue();
                                    } else if (objH instanceof Integer) {
                                        if (((Integer) objH).intValue() == 0) {
                                            zEquals = true;
                                        } else {
                                            zEquals = false;
                                        }
                                    } else if (objH instanceof Float) {
                                        if (Float.floatToRawIntBits(((Float) objH).floatValue()) == 0) {
                                            zEquals = true;
                                        } else {
                                            zEquals = false;
                                        }
                                    } else if (objH instanceof Double) {
                                        if (objH instanceof String) {
                                            obj = "";
                                        } else if (objH instanceof C۰۴۶۹g) {
                                            obj = C۰۴۶۹g.f۷۳۵۱j;
                                        } else if ((objH instanceof AbstractC۰۴۶۳a) ? !((objH instanceof Enum) && ((Enum) objH).ordinal() == 0) : objH != ((AbstractC۰۴۸۲u) ((AbstractC۰۴۸۲u) ((AbstractC۰۴۶۳a) objH)).f(6))) {
                                            zEquals = false;
                                        } else {
                                            zEquals = true;
                                        }
                                        zEquals = objH.equals(obj);
                                    } else if (Double.doubleToRawLongBits(((Double) objH).doubleValue()) == 0) {
                                        zEquals = true;
                                    } else {
                                        zEquals = false;
                                    }
                                    if (zEquals) {
                                        zBooleanValue = false;
                                    }
                                } else {
                                    zBooleanValue = ((Boolean) AbstractC۰۴۸۲u.h(method2, r20, new Object[0])).booleanValue();
                                }
                                if (zBooleanValue) {
                                    b(sb, i3, strSubstring2, objH);
                                }
                            }
                        }
                    } else {
                        method = (Method) entry.getValue();
                        method2 = (Method) map.get("has".concat(strSubstring2));
                        if (method != null) {
                            objH = AbstractC۰۴۸۲u.h(method, r20, new Object[0]);
                            if (method2 == null) {
                                zBooleanValue = true;
                                if (objH instanceof Boolean) {
                                    zEquals = !((Boolean) objH).booleanValue();
                                } else if (objH instanceof Integer) {
                                    if (((Integer) objH).intValue() == 0) {
                                        zEquals = true;
                                    } else {
                                        zEquals = false;
                                    }
                                } else if (objH instanceof Float) {
                                    if (Float.floatToRawIntBits(((Float) objH).floatValue()) == 0) {
                                        zEquals = true;
                                    } else {
                                        zEquals = false;
                                    }
                                } else if (objH instanceof Double) {
                                    if (objH instanceof String) {
                                        obj = "";
                                    } else if (objH instanceof C۰۴۶۹g) {
                                        obj = C۰۴۶۹g.f۷۳۵۱j;
                                    } else if (objH instanceof AbstractC۰۴۶۳a) {
                                        zEquals = false;
                                    } else {
                                        zEquals = false;
                                    }
                                    zEquals = objH.equals(obj);
                                } else if (Double.doubleToRawLongBits(((Double) objH).doubleValue()) == 0) {
                                    zEquals = true;
                                } else {
                                    zEquals = false;
                                }
                                if (zEquals) {
                                    zBooleanValue = false;
                                }
                            } else {
                                zBooleanValue = ((Boolean) AbstractC۰۴۸۲u.h(method2, r20, new Object[0])).booleanValue();
                            }
                            if (zBooleanValue) {
                                b(sb, i3, strSubstring2, objH);
                            }
                        }
                    }
                }
                i4 = 3;
            } else {
                strSubstring = strSubstring2.substring(0, strSubstring2.length() - 4);
                objH2 = AbstractC۰۴۸۲u.h(method4, r20, new Object[0]);
            }
            b(sb, i3, strSubstring, objH2);
            i4 = 3;
        }
        h0 h0Var = ((AbstractC۰۴۸۲u) r20).unknownFields;
        if (h0Var != null) {
            for (int i6 = 0; i6 < h0Var.f۷۳۶۳a; i6++) {
                b(sb, i3, String.valueOf(h0Var.f۷۳۶۴b[i6] >>> 3), h0Var.f۷۳۶۵c[i6]);
            }
        }
    }
}
