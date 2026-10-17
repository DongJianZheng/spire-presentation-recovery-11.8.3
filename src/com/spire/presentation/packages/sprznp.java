/*
 * Decompiled with CFR 0.152.
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprbhja;
import com.spire.presentation.packages.spreen;
import com.spire.presentation.packages.sprezh;
import com.spire.presentation.packages.sprgfja;
import com.spire.presentation.packages.sprghha;
import com.spire.presentation.packages.sprjgga;
import com.spire.presentation.packages.sprmbka;
import com.spire.presentation.packages.sprmxe;
import com.spire.presentation.packages.sprraia;
import com.spire.presentation.packages.sprrgga;
import com.spire.presentation.packages.sprriia;
import com.spire.presentation.packages.sprtea;
import com.spire.presentation.packages.sprzxp;
import java.lang.reflect.Field;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
@sprtea
public class sprznp {
    private static char[] spr_u2031_;

    public static boolean spr_u2158__u252A_(String arg0) {
        int n;
        int n2 = n = 0;
        while (n2 < arg0.length()) {
            if (sprmbka.spr_u215B__u2446__uFEFF__u2014_((char)arg0.charAt(n))) {
                return true;
            }
            n2 = ++n;
        }
        return false;
    }

    public static int spr_u222B__u252A_(String arg0) {
        if (arg0 != null) {
            int n;
            int n2 = n = 0;
            while (n2 < arg0.length()) {
                if (!sprmbka.spr_u215B__u2446__uFEFF__u2014_((char)arg0.charAt(n))) {
                    return n;
                }
                n2 = ++n;
            }
        }
        return -1;
    }

    public static byte[] spr_u232E__u252A_(String arg0) {
        int n;
        int n2 = arg0.length() / 2;
        byte[] byArray = new byte[n2];
        char c = '\u0000';
        int n3 = 0;
        int n4 = n = 0;
        while (n4 < arg0.length()) {
            char c2 = arg0.charAt(n);
            if (sprznp.spr_u2512__u21C7_(c2)) {
                if (c == '\u0000') {
                    c = c2;
                } else {
                    char c3 = c2;
                    int n5 = sprznp.spr_u2551__u252A_(c);
                    int n6 = sprznp.spr_u2551__u252A_(c3);
                    byArray[n3++] = (byte)(n5 << 4 | n6);
                    c = '\u0000';
                }
            }
            n4 = ++n;
        }
        if (n3 < n2) {
            byte[] byArray2 = new byte[n3];
            System.arraycopy(byArray, 0, byArray2, 0, n3);
            return byArray2;
        }
        return byArray;
    }

    public static boolean spr_uFEFF__u2014__u252A_(String arg0, String arg1, boolean arg2) {
        if (arg2) {
            return sprznp.spr_u258C__u252A_(arg0, arg1) >= 0;
        }
        return arg0.indexOf(arg1) >= 0;
    }

    public static String spr_u251E__u252A_(String arg0) {
        char[] cArray = arg0.toCharArray();
        sprjgga.spr_u322D__u20DF__u2042__uFEFF__u2014_((char[])cArray);
        return new String(cArray);
    }

    public static java.lang.String spr_u257E__u252A_(byte[] arg0) {
      int recoveredValue0 = arg0.length;
      java.lang.String recoveredValue1 = com.spire.presentation.packages.sprznp.spr_u3181__u252A_((byte[])(arg0), (int)(0), (int)(recoveredValue0), (boolean)(((0 & 1) != 0)));
      return (java.lang.String)(recoveredValue1);
   }

    public static String spr_u2447__u252A_(String arg0, int arg1) {
        if (arg0 == null) {
            return null;
        }
        if (arg0.length() <= arg1) {
            return arg0;
        }
        return arg0.substring(0, 0 + arg1);
    }

    private static /* synthetic */ boolean spr_u250A__u252A_(char arg0) {
        return !Character.isLetterOrDigit(arg0);
    }

    private static /* synthetic */ String spr_u2521__u252A_(String arg0) {
        int n;
        if (!sprznp.spr_u2589__u252A_(arg0)) {
            return "";
        }
        StringBuilder stringBuilder = new StringBuilder();
        int n2 = n = 0;
        while (n2 < arg0.length()) {
            char c = arg0.charAt(n);
            if (c > ' ' && c < '\u007f') {
                stringBuilder.append((char)(0xFF00 | c - 32));
            } else if (c == ' ') {
                stringBuilder.append('\u3000');
            } else {
                stringBuilder.append(c);
            }
            n2 = ++n;
        }
        return stringBuilder.toString();
    }

    public static boolean spr_u21AE__u2523_(String arg0) {
        int n;
        int n2 = n = 0;
        while (n2 < arg0.length()) {
            if (!sprznp.spr_u2512__u21C7_(arg0.charAt(n))) {
                return false;
            }
            n2 = ++n;
        }
        return true;
    }

    public static boolean spr_u2022__u252A_(String arg0) {
        int n;
        int n2 = n = 0;
        while (n2 < arg0.length()) {
            if (!sprznp.spr_u25CF__u2502_(arg0.charAt(n))) {
                return false;
            }
            n2 = ++n;
        }
        return true;
    }

    public static boolean spr_u2121__u2522_(String arg0, String arg1) {
        return sprznp.spr_u2019__u252A_(arg0, arg1, false);
    }

    /*
     * Enabled aggressive block sorting
     */
    public static String spr_u2579__u252A_(String arg0, int arg1) {
        switch (arg1) {
            case 1: {
                return arg0.toUpperCase();
            }
            case 2: {
                return arg0.toLowerCase();
            }
            case 3: {
                return sprznp.spr_u222C__u2523_(arg0);
            }
            case 4: {
                return sprznp.spr_u2102__u252A_(arg0);
            }
            case 5: {
                return sprznp.spr_u2521__u252A_(arg0);
            }
            case 0: {
                return arg0;
            }
        }
        throw new IllegalStateException(sprmxe.spr_u2156__u201C_((String)"=}\u0003}\u0007d\u00063\u000b{\taHp\t`\r3\u001bc\rp\u0001u\u0001v\f="));
    }

    public static boolean spr_u2538__u252A_(char arg0) {
        return sprzxp.spr_u2538__u252A_((char)arg0);
    }

    public static boolean spr_u2512__u21C7_(char arg0) {
        return arg0 >= '0' && arg0 <= '9' || arg0 >= 'A' && arg0 <= 'F' || arg0 >= 'a' && arg0 <= 'f';
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void spr_u232B__u251A_(String arg0, spreen arg1) {
        block3: {
            sprgfja sprgfja2 = sprbhja.spr_u203C__u2326__uFEFF__u2014_((String)arg0);
            try {
                sprznp.spr_u25A5__u2516_((spreen)sprgfja2, arg1);
                if (sprgfja2 == null) break block3;
            }
            catch (Throwable throwable) {
                if (sprgfja2 != null) {
                    sprgfja2.spr_u222C__uFEFF__u2014_();
                }
                throw throwable;
            }
            sprgfja2.spr_u222C__uFEFF__u2014_();
            return;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static String spr_uFE3C__u252A_(Object arg0, String arg1) {
        int n;
        StringBuilder stringBuilder = new StringBuilder();
        Object[] objectArray = new Object[1];
        objectArray[0] = arg1;
        sprghha.spr_u252B__u21C7__uFEFF__u2014_((StringBuilder)stringBuilder, (String)sprezh.spr_u2156__u201C_((String)"u7s']souz\r"), (Object[])objectArray);
        Field[] fieldArray = arg0.getClass().getFields();
        int n2 = fieldArray.length;
        int n3 = n = 0;
        while (true) {
            if (n3 >= n2) {
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = arg1;
                sprghha.spr_u252B__u21C7__uFEFF__u2014_((StringBuilder)stringBuilder, (String)sprezh.spr_u2156__u201C_((String)"|>z.B`c"), (Object[])objectArray2);
                return stringBuilder.toString();
            }
            Field field = fieldArray[n];
            try {
                Object[] objectArray3 = new Object[3];
                objectArray3[0] = field.getName();
                objectArray3[1] = field.get(arg0);
                objectArray3[2] = field.get(arg0);
                sprghha.spr_u252B__u21C7__uFEFF__u2014_((StringBuilder)stringBuilder, (String)sprmxe.spr_u2156__u201C_((String)"hXnRhYnD3Xk\u0013!RK\u0015\u0019"), (Object[])objectArray3);
            }
            catch (IllegalAccessException illegalAccessException) {
                illegalAccessException.printStackTrace();
            }
            n3 = ++n;
        }
    }

    public static int spr_u2026__u2523_(String arg0) {
        if (arg0 != null) {
            int n;
            int n2 = n = 0;
            while (n2 < arg0.length()) {
                if (sprmbka.spr_u215B__u2446__uFEFF__u2014_((char)arg0.charAt(n))) {
                    return n;
                }
                n2 = ++n;
            }
        }
        return -1;
    }

    public static char[] spr_u2546__u252A_(byte arg0) {
        char[] cArray;
        char[] cArray2 = cArray = new char[2];
        cArray2[0] = spr_u2031_[(arg0 & 0xFF) >> 4 & 0xF];
        cArray[1] = spr_u2031_[arg0 & 0xFF & 0xF];
        return cArray2;
    }

    public static void spr_u25A5__u2516_(spreen arg0, spreen arg1) {
        if (arg0 == null) {
            throw new NullPointerException(sprmxe.spr_u2156__u201C_((String)"`\u001ap;g\u001av\t~"));
        }
        if (arg1 == null) {
            throw new NullPointerException(sprezh.spr_u2156__u201C_((String)"c}s]s|boj"));
        }
        byte[] byArray = new byte[4096];
        spreen spreen2 = arg0;
        int n;
        while ((n = spreen2.spr_u2586__u00AC_(byArray, 0, byArray.length)) > 0) {
            arg1.spr_u215F__u00A9_(byArray, 0, n);
            spreen2 = arg0;
        }
        return;
    }

    private /* synthetic */ sprznp() {
    }

    public static boolean spr_u25CF__u2502_(int arg0) {
        return arg0 >= 48 && arg0 <= 57;
    }

    public static boolean spr_u00B6__u252A_(int arg0) {
        return arg0 >= 97 && arg0 <= 122 || arg0 >= 65 && arg0 <= 90;
    }

    public static boolean spr_u2542__u252A_(String arg0) {
        return sprznp.spr_u222B__u252A_(arg0) == -1;
    }

    public static String spr_u2532__u252A_(String arg0, String arg1) {
        return arg0.replace(arg1, "");
    }

    public static String spr_u2527__u252A_(String arg0, String arg1) {
        if (!sprznp.spr_u2589__u252A_(arg0)) {
            return arg1;
        }
        if (!sprznp.spr_u2589__u252A_(arg1)) {
            return arg0;
        }
        Object[] objectArray = new Object[2];
        objectArray[0] = arg0;
        objectArray[1] = arg1;
        return sprraia.spr_u215C__u2031__uFEFF__u2014_((String)sprmxe.spr_u2156__u201C_((String)"hXnDhYn"), (Object[])objectArray);
    }

    /*
     * Enabled aggressive block sorting
     */
    public static boolean spr_u21C6__u252A_(char arg0) {
        switch (arg0) {
            case '\"': 
            case '\u00ab': 
            case '\u00bb': 
            case '\u201c': 
            case '\u201d': 
            case '\u201e': 
            case '\u201f': {
                return true;
            }
        }
        return false;
    }

    public static int spr_u2122__u252A_(Object arg0, Object arg1) {
        int n;
        if (sprriia.spr_u250F__u2242__uFEFF__u2014_((Object)arg0, (Object)arg1)) {
            return 0;
        }
        if (arg0 == null) {
            return -1;
        }
        if (arg1 == null) {
            return 1;
        }
        String string = (String)arg0;
        String string2 = (String)arg1;
        String string3 = string;
        int n2 = string3.length();
        int n3 = sprznp.spr_u2500__u252A_(string3, string2, sprrgga.spr_u2023__u2042__uFEFF__u2014_((int)n2, (int)(n = string2.length())));
        if (n3 != 0) {
            return n3;
        }
        return n2 - n;
    }

    private static /* synthetic */ boolean spr_u2019__u252A_(String arg0, String arg1, boolean arg2) {
        if (sprriia.spr_u250F__u2242__uFEFF__u2014_((Object)arg0, (Object)arg1)) {
            return true;
        }
        if (arg0 == null || arg1 == null) {
            return false;
        }
        int n = arg0.length();
        int n2 = arg1.length();
        if (arg2 && n < n2 || !arg2 && n != n2) {
            return false;
        }
        return sprznp.spr_u2500__u252A_(arg0, arg1, n2) == 0;
    }

    public static int spr_u2551__u252A_(char arg0) {
        int n;
        int n2 = n = arg0 > '9' ? sprznp.spr_u224B__u252A_(arg0) + 10 : arg0 - 48;
        if (n < 0 || n > 15) {
            throw new IllegalArgumentException(sprezh.spr_u2156__u201C_((String)"Wouojksku.iojk=.cg`gs"));
        }
        return n;
    }

    public static String spr_u21AE__u252A_(String arg0, int arg1) {
        String string = sprmxe.spr_u2156__u201C_((String)"=F=");
        if (arg1 <= 0 || !sprznp.spr_u2589__u252A_(arg0)) {
            return "";
        }
        if (arg1 >= arg0.length()) {
            return arg0;
        }
        if (arg1 <= string.length()) {
            return arg0.substring(0, 0 + arg1);
        }
        return new StringBuilder().insert(0, arg0.substring(0, 0 + (arg1 - string.length()))).append(string).toString();
    }

    public static boolean spr_u00A9__u252A_(String arg0, String arg1) {
        return sprzxp.spr_u00A9__u252A_((String)arg0, (String)arg1);
    }

    public static boolean spr_uFE3B__u2523_(String arg0, String arg1) {
        return sprznp.spr_u2019__u252A_(arg0, arg1, true);
    }

    /*
     * Enabled aggressive block sorting
     */
    public static boolean spr_u322C__u20DD__u252A_(char arg0) {
        switch (arg0) {
            case '\u2012': 
            case '\u2013': 
            case '\u2014': 
            case '\u2015': {
                return true;
            }
        }
        return false;
    }

    public static String spr_u222C__u2523_(String arg0) {
        int n;
        if (arg0 == null) {
            throw new NullPointerException("s");
        }
        boolean bl = false;
        StringBuilder stringBuilder = new StringBuilder(arg0);
        int n2 = n = 0;
        while (n2 < stringBuilder.length()) {
            char c = stringBuilder.charAt(n);
            if (sprznp.spr_u250A__u252A_(c)) {
                bl = false;
            } else if (!bl) {
                stringBuilder.setCharAt(n, Character.toUpperCase(c));
                bl = true;
            } else {
                stringBuilder.setCharAt(n, Character.toLowerCase(c));
            }
            n2 = ++n;
        }
        return stringBuilder.toString();
    }

    public static String spr_u224C__u252A_(String arg0) {
        if (arg0 != null) {
            return arg0;
        }
        return "";
    }

    public static String spr_u2102__u252A_(String arg0) {
        StringBuilder stringBuilder;
        block3: {
            int n;
            if (arg0 == null) {
                throw new NullPointerException("s");
            }
            StringBuilder stringBuilder2 = new StringBuilder(arg0);
            int n2 = n = 0;
            while (n2 < stringBuilder2.length()) {
                char c = stringBuilder2.charAt(n);
                if (!sprznp.spr_u250A__u252A_(c)) {
                    StringBuilder stringBuilder3 = stringBuilder2;
                    stringBuilder = stringBuilder3;
                    stringBuilder3.setCharAt(n, Character.toUpperCase(c));
                    break block3;
                }
                n2 = ++n;
            }
            stringBuilder = stringBuilder2;
        }
        return stringBuilder.toString();
    }

    public static int spr_u258C__u252A_(String arg0, String arg1) {
        return sprzxp.spr_u258C__u252A_((String)arg0, (String)arg1);
    }

    public static char spr_u2584__u252A_(char arg0) {
        return sprzxp.spr_u2584__u252A_((char)arg0);
    }

    /*
     * Enabled aggressive block sorting
     */
    public static boolean spr_u322C__u20DD__u2522_(int arg0) {
        switch (arg0) {
            case 9: 
            case 10: 
            case 13: 
            case 32: {
                return true;
            }
        }
        return false;
    }

    public static boolean spr_u2589__u252A_(String arg0) {
        return !sprraia.spr_u2551__u2540_((String)arg0);
    }

    public static int spr_u2583__u252A_(String arg0, String arg1) {
        return sprzxp.spr_u2583__u252A_((String)arg0, (String)arg1);
    }

    public static String spr_u322D__u20DF__u252A_(String arg0) {
        int n;
        int n2 = n = arg0.length() - 1;
        while (n2 >= 0) {
            if (Character.isDigit(arg0.charAt(n))) {
                return arg0.substring(0, 0 + (n + 1));
            }
            n2 = --n;
        }
        return arg0;
    }

    public static boolean spr_u2154__u2522_(int arg0) {
        return sprznp.spr_u00B6__u252A_(arg0) || sprznp.spr_u25CF__u2502_(arg0);
    }

    public static boolean spr_u2509__u252A_(String arg0) {
        int n;
        int n2 = n = 0;
        while (n2 < arg0.length()) {
            if (arg0.charAt(n) != ' ') {
                return false;
            }
            n2 = ++n;
        }
        return true;
    }

    public static boolean spr_u258E__u252A_(String arg0, int arg1, String arg2, int arg3, int arg4) {
        return sprzxp.spr_u258E__u252A_((String)arg0, (int)arg1, (String)arg2, (int)arg3, (int)arg4);
    }

    static {
        char[] cArray = new char[16];
        cArray[0] = 48;
        cArray[1] = 49;
        cArray[2] = 50;
        cArray[3] = 51;
        cArray[4] = 52;
        cArray[5] = 53;
        cArray[6] = 54;
        cArray[7] = 55;
        cArray[8] = 56;
        cArray[9] = 57;
        cArray[10] = 65;
        cArray[11] = 66;
        cArray[12] = 67;
        cArray[13] = 68;
        cArray[14] = 69;
        cArray[15] = 70;
        spr_u2031_ = cArray;
    }

    public static String spr_u3181__u252A_(byte[] arg0, int arg1, int arg2, boolean arg3) {
        int n;
        int n2;
        StringBuilder stringBuilder = new StringBuilder(arg2 * 2);
        int n3 = n2 = arg3 ? -1 : 1;
        if (arg3) {
            arg1 += arg2 - 1;
        }
        int n4 = n = 0;
        while (n4 < arg2) {
            stringBuilder.append(sprznp.spr_u2546__u252A_(arg0[arg1]));
            arg1 += n2;
            n4 = ++n;
        }
        return stringBuilder.toString();
    }

    private static /* synthetic */ int spr_u2500__u252A_(String arg0, String arg1, int arg2) {
        int n;
        int n2 = n = 0;
        while (n2 < arg2) {
            int n3;
            int n4 = arg0.charAt(n);
            if (n4 != (n3 = arg1.charAt(n))) {
                if ((n4 | n3) <= 127) {
                    if (n4 >= 97 && n4 <= 122) {
                        n4 ^= 0x20;
                    }
                    if (n3 >= 97 && n3 <= 122) {
                        n3 ^= 0x20;
                    }
                    if (n4 != n3) {
                        return n4 - n3;
                    }
                } else if ((n4 = sprzxp.spr_u2584__u252A_((char)((char)n4))) != (n3 = sprzxp.spr_u2584__u252A_((char)((char)n3))) && (n4 = (int)sprzxp.spr_u3004__u252A_((char)((char)n4))) != (n3 = (int)sprzxp.spr_u3004__u252A_((char)((char)n3)))) {
                    return n4 - n3;
                }
            }
            n2 = ++n;
        }
        return 0;
    }

    public static char spr_u3004__u252A_(char arg0) {
        return sprzxp.spr_u3004__u252A_((char)arg0);
    }

    public static int spr_u224B__u252A_(char arg0) {
        char c = arg0;
        int n = c - (c <= 'Z' ? 65 : 97);
        if (n < 0 || n > 25) {
            throw new IllegalArgumentException(sprezh.spr_u2156__u201C_((String)"^f|fcbzb|'`fcb4'bbzsku"));
        }
        return n;
    }
}

