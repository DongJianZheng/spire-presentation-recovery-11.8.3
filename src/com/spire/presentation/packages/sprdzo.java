/*
 * Decompiled with CFR 0.152.
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprebp;
import com.spire.presentation.packages.spreyo;
import com.spire.presentation.packages.sprghha;
import com.spire.presentation.packages.sprjvo;
import com.spire.presentation.packages.sprlto;
import com.spire.presentation.packages.sprlxo;
import com.spire.presentation.packages.sprraia;
import com.spire.presentation.packages.sprrmy;
import com.spire.presentation.packages.sprrwo;
import com.spire.presentation.packages.sprtea;
import com.spire.presentation.packages.sprtkh;
import com.spire.presentation.packages.sprtuo;
import com.spire.presentation.packages.sprtvp;
import com.spire.presentation.packages.sprvfja;
import com.spire.presentation.packages.spryso;
import com.spire.presentation.packages.sprznp;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
@sprtea
public class sprdzo {
    private static String[][] spr_u201C_;
    private static final char spr_u2018_ = 'm';
    private static final int spr_u2020_ = -1;
    private static final String spr_u2026_ = "\u0623\u0628\u062c\u062f\u0647\u0648\u0632\u062d\u0637\u064a\u0643\u0644\u0645\u0646\u0633\u0639\u0641\u0635\u0642\u0631\u0634\u062a\u062b\u062e\u0630\u0636\u063a\u0638";
    private static final int spr_u203C_ = 26;
    private static final int spr_u201D_ = 7;
    private static final String spr_u2031_ = "\u0623\u0628\u062a\u062b\u062c\u062d\u062e\u062f\u0630\u0631\u0632\u0633\u0634\u0635\u0636\u0637\u0638\u0639\u063a\u0641\u0642\u0643\u0644\u0645\u0646\u0647\u0648\u064a";

    private static /* synthetic */ String spr_u222C__u251A_(int arg0) {
        int n;
        sprtvp sprtvp2 = sprlxo.spr_u2587__u2516_((int)arg0, (int)3);
        StringBuilder stringBuilder = new StringBuilder();
        if (sprtvp2.spr_u2593__u00AC_() > 1) {
            int n2;
            int n3 = n2 = 0;
            while (n3 < sprtvp2.spr_u2534_(1)) {
                stringBuilder.append('m');
                n3 = ++n2;
            }
        }
        sprtvp sprtvp3 = sprlxo.spr_u2587__u2516_((int)sprtvp2.spr_u2534_(0), (int)1);
        int n4 = n = sprtvp3.spr_u2593__u00AC_() - 1;
        while (n4 >= 0) {
            String[] stringArray = spr_u201C_[n];
            int n5 = sprtvp3.spr_u2534_(n);
            sprghha.spr_u2018__u21C6__uFEFF__u2014_((StringBuilder)stringBuilder, (String)stringArray[n5]);
            n4 = --n;
        }
        return stringBuilder.toString();
    }

    private /* synthetic */ sprdzo() {
    }

    public static String spr_u21C7__u2516_(int arg0) {
        if (arg0 < 0) {
            return null;
        }
        int n = 7;
        StringBuilder stringBuilder = new StringBuilder(sprtkh.spr_u2156__u201C_((String)"/c:s;c1"));
        int n2 = arg0;
        while (n2 >= 0) {
            stringBuilder.setCharAt(--n, (char)(arg0 % 26 + 65));
            n2 = arg0 / 26 - 1;
        }
        int n3 = n;
        return stringBuilder.substring(n3, n3 + (7 - n3));
    }

    private static /* synthetic */ String spr_u2504__u251A_(int arg0, int arg1, int arg2) {
        int n = arg0 - 1 + arg1;
        if (n >= arg1 && n <= arg2) {
            return Character.toString((char)n);
        }
        return sprdzo.spr_u257A__u2516_(arg0);
    }

    private static /* synthetic */ String spr_u2503__u2516_(int arg0) {
        int n;
        sprtvp sprtvp2 = sprlxo.spr_u2587__u2516_((int)arg0, (int)1);
        StringBuilder stringBuilder = new StringBuilder();
        int n2 = n = sprtvp2.spr_u2593__u00AC_() - 1;
        while (n2 >= 0) {
            int n3 = sprtvp2.spr_u2534_(n);
            stringBuilder.append((char)(65296 + n3));
            n2 = --n;
        }
        return stringBuilder.toString();
    }

    /*
     * Enabled aggressive block sorting
     */
    public static String spr_uFEFF__u2014__u251A_(int arg0, int arg1, boolean arg2, int arg3) {
        switch (arg1) {
            case 21: {
                return sprtuo.spr_u2542__u2516_((int)arg0);
            }
            case 1: {
                return sprdzo.spr_u257A__u2516_(arg0);
            }
            case 15: {
                return sprdzo.spr_u2503__u2516_(arg0);
            }
            case 27: {
                return "";
            }
            case 49: {
                return spreyo.spr_u2536__u2516_((int)arg0);
            }
            case 51: {
                return spreyo.spr_u2578__u2516_((int)arg0);
            }
            case 9: {
                return sprdzo.spr_u2581__u2516_(arg0);
            }
            case 22: {
                return sprtuo.spr_u21A1__u2516_((int)arg0);
            }
            case 11: {
                return sprtuo.spr_u2508__u251A_((int)arg0, (int)0);
            }
            case 12: {
                return sprtuo.spr_u232D__u2516_((int)arg0);
            }
            case 23: {
                return sprebp.spr_u201D__u2528_((int)arg0);
            }
            case 24: {
                return sprebp.spr_u2522__u2528_((int)arg0);
            }
            case 25: {
                return sprebp.spr_u2444__u2521_((int)arg0);
            }
            case 26: {
                return sprebp.spr_u21C6__u2528_((int)arg0);
            }
            case 5: {
                return sprdzo.spr_u203C__u251A_(arg0, arg3);
            }
            case 3: {
                return sprdzo.spr_u222C__u251A_(arg0);
            }
            case 62: {
                return sprdzo.spr_u203C__u251A_(arg0, 1049);
            }
            case 7: {
                return spryso.spr_u2447__u251A_((int)arg0, (boolean)true, (boolean)arg2, (int)arg3);
            }
            case 19: {
                return sprdzo.spr_u2504__u251A_(arg0, 9312, 9331);
            }
            case 61: {
                return sprdzo.spr_u2042__u251A_(arg0);
            }
            case 6: {
                return sprjvo.spr_u2326__u2516_((int)arg0);
            }
            case 8: {
                return spryso.spr_u2447__u251A_((int)arg0, (boolean)false, (boolean)arg2, (int)arg3);
            }
            case 4: {
                return sprdzo.spr_u2327__u251A_(arg0, arg3);
            }
            case 2: {
                return sprdzo.spr_u2504__u2516_(arg0);
            }
            case 63: {
                return sprdzo.spr_u2327__u251A_(arg0, 1049);
            }
            case 10: {
                return sprdzo.spr_u2593__u2516_(arg0, sprrmy.spr_u2156__u201C_((String)"t\u2071\u207f\u00f6"));
            }
            case 38: 
            case 39: 
            case 41: 
            case 43: {
                return sprrwo.spr_u201D__u251A_((int)arg0, (int)arg1);
            }
            case 50: 
            case 52: {
                return sprdzo.spr_u257F__u2516_(arg0, arg1);
            }
            case 34: {
                return sprlto.spr_u2551__u2516_((int)arg0);
            }
            case 35: {
                return sprlto.spr_u253B__u2516_((int)arg0);
            }
            case 36: {
                return sprlto.spr_u2031__u251A_((int)arg0);
            }
            case 30: {
                return sprdzo.spr_u2504__u251A_(arg0, 9352, 9371);
            }
            case 31: {
                return sprdzo.spr_u2504__u251A_(arg0, 9332, 9351);
            }
            case 32: {
                return sprdzo.spr_u2510__u2516_(arg0);
            }
            case 33: {
                return sprdzo.spr_u2504__u251A_(arg0, 12832, 12841);
            }
            case 0: {
                return "";
            }
        }
        return sprdzo.spr_u257A__u2516_(arg0);
    }

    static {
        String[][] stringArrayArray = new String[3][];
        String[] stringArray = new String[10];
        stringArray[0] = "";
        stringArray[1] = "i";
        stringArray[2] = sprrmy.spr_u2156__u201C_((String)"78");
        stringArray[3] = sprtkh.spr_u2156__u201C_((String)"\u0000R\u0000");
        stringArray[4] = sprrmy.spr_u2156__u201C_((String)"7'");
        stringArray[5] = "v";
        stringArray[6] = sprtkh.spr_u2156__u201C_((String)"M\u0000");
        stringArray[7] = sprrmy.spr_u2156__u201C_((String)"'78");
        stringArray[8] = sprtkh.spr_u2156__u201C_((String)"M\u0000R\u0000");
        stringArray[9] = sprrmy.spr_u2156__u201C_((String)"7)");
        stringArrayArray[0] = stringArray;
        String[] stringArray2 = new String[10];
        stringArray2[0] = "";
        stringArray2[1] = "x";
        stringArray2[2] = sprtkh.spr_u2156__u201C_((String)"C\u0011");
        stringArray2[3] = sprrmy.spr_u2156__u201C_((String)")&)");
        stringArray2[4] = sprtkh.spr_u2156__u201C_((String)"C\u0005");
        stringArray2[5] = "l";
        stringArray2[6] = sprrmy.spr_u2156__u201C_((String)"2)");
        stringArray2[7] = sprtkh.spr_u2156__u201C_((String)"\u0005C\u0011");
        stringArray2[8] = sprrmy.spr_u2156__u201C_((String)"2)&)");
        stringArray2[9] = sprtkh.spr_u2156__u201C_((String)"C\n");
        stringArrayArray[1] = stringArray2;
        String[] stringArray3 = new String[10];
        stringArray3[0] = "";
        stringArray3[1] = "c";
        stringArray3[2] = sprrmy.spr_u2156__u201C_((String)"=2");
        stringArray3[3] = sprtkh.spr_u2156__u201C_((String)"\nX\n");
        stringArray3[4] = sprrmy.spr_u2156__u201C_((String)"=5");
        stringArray3[5] = "d";
        stringArray3[6] = sprtkh.spr_u2156__u201C_((String)"_\n");
        stringArray3[7] = sprrmy.spr_u2156__u201C_((String)"5=2");
        stringArray3[8] = sprtkh.spr_u2156__u201C_((String)"_\nX\n");
        stringArray3[9] = "cm";
        stringArrayArray[2] = stringArray3;
        spr_u201C_ = stringArrayArray;
    }

    @sprtea
    public static int spr_u2512__u251A_(int arg0) {
        return (arg0 - 1) % 392 + 1;
    }

    private static /* synthetic */ String spr_u2593__u2516_(int arg0, String arg1) {
        if (arg0 < 1) {
            return "";
        }
        int n = --arg0 / arg1.length();
        int n2 = arg0 - n * arg1.length();
        return sprraia.spr_u203C__u222B__uFEFF__u2014_((char)arg1.charAt(n2), (int)(n + 1));
    }

    private static /* synthetic */ String spr_u257A__u2516_(int arg0) {
        return Integer.toString(arg0);
    }

    private static /* synthetic */ String spr_u203C__u251A_(int arg0, int arg1) {
        String string = sprdzo.spr_u2579__u2516_(arg1, false);
        return sprdzo.spr_u2593__u2516_(arg0, string);
    }

    private static /* synthetic */ String spr_u2042__u251A_(int arg0) {
        Object[] objectArray = new Object[1];
        objectArray[0] = arg0;
        return sprraia.spr_u215C__u2031__uFEFF__u2014_((String)sprtkh.spr_u2156__u201C_((String)"D\u001b\u0012\u000b\u0014\u001bD"), (Object[])objectArray);
    }

    /*
     * Enabled aggressive block sorting
     */
    public static String spr_u2476__u251A_(int arg0, int arg1, boolean arg2, int arg3) {
        switch (arg1) {
            case 6: {
                return sprjvo.spr_u2502__u251A_((int)arg0, (int)arg3);
            }
        }
        return sprdzo.spr_uFEFF__u2014__u251A_(arg0, arg1, arg2, arg3);
    }

    public static int spr_u2518__u2516_(String arg0) {
        int n;
        if (!sprznp.spr_u2589__u252A_((String)arg0) || arg0.length() > 7) {
            return -1;
        }
        long l = 0L;
        int n2 = n = 0;
        while (n2 < arg0.length() - 1) {
            l += (long)(sprznp.spr_u224B__u252A_((char)arg0.charAt(n)) + 1);
            l *= 26L;
            n2 = ++n;
        }
        String string = arg0;
        if ((l += (long)sprznp.spr_u224B__u252A_((char)string.charAt(string.length() - 1))) > Integer.MAX_VALUE) {
            return -1;
        }
        return (int)l;
    }

    private static /* synthetic */ String spr_u2504__u2516_(int arg0) {
        return sprraia.spr_u251E__u222B__uFEFF__u2014_((String)sprdzo.spr_u222C__u251A_(arg0));
    }

    /*
     * Enabled aggressive block sorting
     */
    private static /* synthetic */ String spr_u2579__u2516_(int arg0, boolean arg1) {
        boolean bl;
        String string;
        switch (arg0) {
            case 1049: {
                string = sprrmy.spr_u2156__u201C_((String)"\u0461\u046f\u0463\u046d\u0465\u046b\u0467\u0469\u0469\u0464\u046a\u0462\u046c\u0460\u046e\u041e\u0410\u041c\u0412\u041a\u0414\u0418\u0416\u0416\u0418\u0415\u041c\u0410\u041e");
                bl = arg1;
                break;
            }
            case 1055: {
                string = sprtkh.spr_u2156__u201C_((String)"\bY\n\u00dc\r^\u000f\\\u0176S\u0158R\u0003P\u0005V\u0007T\u009fK\u001bH\u0136O\u001c\u00c7\u001fB\u0013");
                bl = arg1;
                break;
            }
            default: {
                arg0 = 1033;
                string = sprrmy.spr_u2156__u201C_((String)"?3=5;7997;5=3?1!/#-%+'))'+");
                bl = arg1;
            }
        }
        if (bl) {
            return sprraia.spr_u2019__u222B__uFEFF__u2014_((String)string, (sprvfja)new sprvfja(arg0));
        }
        return string;
    }

    private static /* synthetic */ String spr_u2581__u2516_(int arg0) {
        return sprebp.spr_u21A0__u2529_((int)arg0);
    }

    private static /* synthetic */ String spr_u257F__u2516_(int arg0, int arg1) {
        if (arg0 <= 0) {
            return "";
        }
        String string = arg1 == 50 ? spr_u2031_ : spr_u2026_;
        arg0 = sprdzo.spr_u2512__u251A_(arg0) - 1;
        String string2 = string;
        return sprraia.spr_u203C__u222B__uFEFF__u2014_((char)string2.charAt(arg0 % string2.length()), (int)(arg0 / string.length() + 1));
    }

    private static /* synthetic */ String spr_u2327__u251A_(int arg0, int arg1) {
        String string = sprdzo.spr_u2579__u2516_(arg1, true);
        return sprdzo.spr_u2593__u2516_(arg0, string);
    }

   private static java.lang.String spr_u2510__u2516_(int arg0) {
      java.lang.String recoveredValue0 = com.spire.presentation.packages.sprdzo.spr_u2504__u251A_((int)(arg0), (int)(9312), (int)(9331));
      return recoveredValue0;
   }
}
