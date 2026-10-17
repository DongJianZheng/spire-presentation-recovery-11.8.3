/*
 * Decompiled with CFR 0.152.
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprbfc;
import com.spire.presentation.packages.sprbrz;
import com.spire.presentation.packages.sprfzo;
import com.spire.presentation.packages.sprigp;
import com.spire.presentation.packages.sprtea;
import com.spire.presentation.packages.sprznp;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
@sprtea
public class sprcuz {
    private static String[] spr_u2046_;
    private static String[] spr_u2122_;
    private static String[] spr_u2021_;
    private static String[] spr_u2022_;
    private static String[] spr_u00AE_;
    private static String[] spr_u00A9_;
    private static String[] spr_u2019_;
    private static String[] spr_u00B6_;
    private static String[] spr_u201C_;
    private static String[] spr_u2018_;
    private static String[] spr_u2020_;
    private sprigp spr_u2026_;
    private static final String spr_u203C_ = "Arial Unicode MS";
    private static String[] spr_u201D_;
    private static String[] spr_u2031_;

    private static /* synthetic */ boolean spr_u2122__u251F_(int charCode) {
        return charCode >= 57344 && charCode <= 63743 || charCode >= 983040 && charCode <= 1048573 || charCode >= 0x100000 && charCode <= 1114109;
    }

    private static /* synthetic */ boolean spr_u3020__u251E_(int charCode) {
        return charCode >= 40960 && charCode <= 42127;
    }

    private static /* synthetic */ String[] spr_u2512__u251F_(sprfzo font, int charCode) {
        if (sprcuz.spr_u2031__u25D0_(charCode)) {
            if (font.spr_u252B__u2524_()) {
                return new String[0];
            }
            return spr_u2031_;
        }
        if (sprcuz.spr_u2530__u25D1_(charCode)) {
            return spr_u2046_;
        }
        if (sprcuz.spr_u2519__u25D1_(charCode)) {
            if (sprcuz.spr_u2156__u2526_(font.spr_u2543__u250E_())) {
                return spr_u2021_;
            }
            return spr_u2019_;
        }
        if (sprcuz.spr_u2555__u25D1_(charCode)) {
            return spr_u201D_;
        }
        if (sprcuz.spr_u2339__u25D1_(charCode)) {
            return spr_u2018_;
        }
        if (sprcuz.spr_u2551__u25D1_(charCode)) {
            return spr_u2122_;
        }
        if (sprcuz.spr_u232D__u2523_(charCode)) {
            return spr_u201C_;
        }
        if (sprcuz.spr_u2019__u25D0_(charCode)) {
            return spr_u00B6_;
        }
        if (sprcuz.spr_u3020__u251E_(charCode)) {
            return spr_u00AE_;
        }
        if (sprcuz.spr_u2122__u251F_(charCode)) {
            return spr_u2022_;
        }
        return spr_u00A9_;
    }

    @sprtea
    public static sprfzo spr_u2541__u25D1_(sprigp fontProvider, sprfzo font, int charCode) {
        int a;
        String[] a2 = sprcuz.spr_u2512__u251F_(font, charCode);
        int a3 = a2.length;
        int n = a = 0;
        while (n < a3) {
            String a4 = a2[a];
            sprfzo a5 = fontProvider.spr_u253C__u251F_(a4, 0);
            if (a5 != null && a5.spr_u2440__u2506_().spr_u2534_(charCode) != null) {
                return a5;
            }
            n = ++a;
        }
        return null;
    }

    @sprtea
    public sprfzo spr_u244A__u2527_(sprfzo font, int charCode) {
        int a;
        String[] a2 = sprcuz.spr_u2512__u251F_(font, charCode);
        int a3 = a2.length;
        int n = a = 0;
        while (n < a3) {
            String a4 = a2[a];
            sprfzo a5 = this.spr_u2026_.spr_u253C__u251F_(a4, 0);
            if (a5 != null && a5.spr_u2440__u2506_().spr_u2534_(charCode) != null) {
                return a5;
            }
            n = ++a;
        }
        return null;
    }

    private static /* synthetic */ boolean spr_u2019__u25D0_(int charCode) {
        return charCode >= 1536 && charCode <= 1791 || charCode >= 64336 && charCode <= 65023 || charCode >= 65136 && charCode <= 65279;
    }

    private static /* synthetic */ boolean spr_u2339__u25D1_(int charCode) {
        return charCode >= 3072 && charCode <= 3199;
    }

    private static /* synthetic */ boolean spr_u2551__u25D1_(int charCode) {
        return charCode >= 3328 && charCode <= 3455;
    }

    private static /* synthetic */ boolean spr_u2031__u25D0_(int charCode) {
        return charCode < 256;
    }

    public sprcuz(sprigp sprigp2) {
        this.spr_u2026_ = sprigp2;
    }

    private static /* synthetic */ boolean spr_u2156__u2526_(String fontFamily) {
        int a;
        String[] a2 = spr_u2020_;
        int a3 = spr_u2020_.length;
        int n = a = 0;
        while (n < a3) {
            if (sprznp.spr_u00A9__u252A_((String)a2[a], (String)fontFamily)) {
                return true;
            }
            n = ++a;
        }
        return false;
    }

    private static /* synthetic */ boolean spr_u232D__u2523_(int charCode) {
        return charCode >= 3584 && charCode <= 3711;
    }

    private static /* synthetic */ boolean spr_u2555__u25D1_(int charCode) {
        return charCode >= 2944 && charCode <= 3071;
    }

    @sprtea
    public String spr_u2042__u2527_(sprfzo font, int charCode) {
        sprfzo a = this.spr_u244A__u2527_(font, charCode);
        if (a != null) {
            return a.spr_u2543__u250E_();
        }
        return null;
    }

    private static /* synthetic */ boolean spr_u2519__u25D1_(int charCode) {
        return charCode >= 11904 && charCode <= 12031 || charCode >= 12288 && charCode <= 40959 || charCode >= 44032 && charCode <= 55215 || charCode >= 65280 && charCode <= 65519;
    }

    private static /* synthetic */ boolean spr_u2530__u25D1_(int charCode) {
        return charCode >= 8192 && charCode <= 11391;
    }

    static {
        String[] stringArray = new String[1];
        stringArray[0] = spr_u203C_;
        spr_u00A9_ = stringArray;
        String[] stringArray2 = new String[4];
        stringArray2[0] = "Arial";
        stringArray2[1] = "Cambria Math";
        stringArray2[2] = sprbfc.spr_u2156__u201C_((String)"P@=FT3Z|i{tp");
        stringArray2[3] = spr_u203C_;
        spr_u2046_ = stringArray2;
        String[] stringArray3 = new String[7];
        stringArray3[0] = "Cambria Math";
        stringArray3[1] = sprbrz.spr_u2156__u201C_((String)"!hLn%\u001b+T\u0018S\u0005X");
        stringArray3[2] = sprbfc.spr_u2156__u201C_((String)"M^t}z_tF");
        stringArray3[3] = sprbrz.spr_u2156__u201C_((String)"?R\u0001h\u0019U");
        stringArray3[4] = sprbfc.spr_u2156__u201C_((String)"Pz~ar`rui3W{x}z[xz");
        stringArray3[5] = sprbrz.spr_u2156__u201C_((String)".Z\u0018Z\u0002\\");
        stringArray3[6] = spr_u203C_;
        spr_u2021_ = stringArray3;
        String[] stringArray4 = new String[6];
        stringArray4[0] = sprbfc.spr_u2156__u201C_((String)"^N3Pzspu|");
        stringArray4[1] = sprbrz.spr_u2156__u201C_((String)"<v\u0005U\u000bw\u0005n");
        stringArray4[2] = sprbfc.spr_u2156__u201C_((String)"Nzp@h}");
        stringArray4[3] = sprbrz.spr_u2156__u201C_((String)"!R\u000fI\u0003H\u0003]\u0018\u001b&S\tU\u000bs\tR");
        stringArray4[4] = sprbfc.spr_u2156__u201C_((String)"Y|ifpPuv");
        stringArray4[5] = spr_u203C_;
        spr_u2019_ = stringArray4;
        String[] stringArray5 = new String[5];
        stringArray5[0] = "Arial";
        stringArray5[1] = sprbrz.spr_u2156__u201C_((String)"x\u0003N\u001eR\tILu\tL");
        stringArray5[2] = sprbfc.spr_u2156__u201C_((String)"@t~m\u007ftutvy3\\a|qtp=Utkxw");
        stringArray5[3] = sprbrz.spr_u2156__u201C_((String)"(^\u0006Z:NLh\rU\u001f\u001b!T\u0002T");
        stringArray5[4] = spr_u203C_;
        spr_u00B6_ = stringArray5;
        String[] stringArray6 = new String[2];
        stringArray6[0] = sprbfc.spr_u2156__u201C_((String)"Kzwrdr");
        stringArray6[1] = spr_u203C_;
        spr_u201D_ = stringArray6;
        String[] stringArray7 = new String[2];
        stringArray7[0] = sprbrz.spr_u2156__u201C_((String)":Z\u0002R");
        stringArray7[1] = spr_u203C_;
        spr_u2018_ = stringArray7;
        String[] stringArray8 = new String[3];
        stringArray8[0] = sprbfc.spr_u2156__u201C_((String)"X|aizvr");
        stringArray8[1] = sprbrz.spr_u2156__u201C_((String)"\"R\u001eV\rW\r\u001b9r");
        stringArray8[2] = spr_u203C_;
        spr_u2122_ = stringArray8;
        String[] stringArray9 = new String[2];
        stringArray9[0] = sprbfc.spr_u2156__u201C_((String)"Rstnrsr=]xd");
        stringArray9[1] = spr_u203C_;
        spr_u201C_ = stringArray9;
        String[] stringArray10 = new String[2];
        stringArray10[0] = sprbrz.spr_u2156__u201C_((String)"!R\u000fI\u0003H\u0003]\u0018\u001b5RLy\rR\u0018R");
        stringArray10[1] = spr_u203C_;
        spr_u00AE_ = stringArray10;
        String[] stringArray11 = new String[2];
        stringArray11[0] = sprbfc.spr_u2156__u201C_((String)"XFYP");
        stringArray11[1] = spr_u203C_;
        spr_u2022_ = stringArray11;
        String[] stringArray12 = new String[2];
        stringArray12[0] = sprbrz.spr_u2156__u201C_((String)"x\rW\u0005Y\u001eR");
        stringArray12[1] = spr_u203C_;
        spr_u2031_ = stringArray12;
        String[] stringArray13 = new String[22];
        stringArray13[0] = "Times New Roman";
        stringArray13[1] = sprbfc.spr_u2156__u201C_((String)"Wrgh~");
        stringArray13[2] = sprbrz.spr_u2156__u201C_((String)"(T\u0018N\u0001x\u0004^");
        stringArray13[3] = sprbfc.spr_u2156__u201C_((String)"Th\u007ft~");
        stringArray13[4] = sprbrz.spr_u2156__u201C_((String)"+N\u0000R\u0001x\u0004^");
        stringArray13[5] = sprbfc.spr_u2156__u201C_((String)"Nzp@h}");
        stringArray13[6] = sprbrz.spr_u2156__u201C_((String)"h\u0005V?N\u0002\u0016)C\u0018y");
        stringArray13[7] = sprbfc.spr_u2156__u201C_((String)"]Nzp@h}");
        stringArray13[8] = sprbrz.spr_u2156__u201C_((String)"v\u0005U\u000bw\u0005n");
        stringArray13[9] = sprbfc.spr_u2156__u201C_((String)"PzstQzH>XkiQ");
        stringArray13[10] = sprbrz.spr_u2156__u201C_((String)"v\u0005U\u000bw\u0005n3s'h/h");
        stringArray13[11] = sprbfc.spr_u2156__u201C_((String)"PzstQzHLUXNPN>XkiQ");
        stringArray13[12] = sprbrz.spr_u2156__u201C_((String)"<v\u0005U\u000bw\u0005n");
        stringArray13[13] = sprbfc.spr_u2156__u201C_((String)"CPzstQzH>XkiQ");
        stringArray13[14] = sprbrz.spr_u2156__u201C_((String)".Z\u0018Z\u0002\\");
        stringArray13[15] = sprbfc.spr_u2156__u201C_((String)"Q|g|}zPuv");
        stringArray13[16] = sprbrz.spr_u2156__u201C_((String)"|\u0019U\u000bN\u001fS");
        stringArray13[17] = sprbfc.spr_u2156__u201C_((String)"Zfsth`uPuv");
        stringArray13[18] = sprbrz.spr_u2156__u201C_((String)"v\rW\u000bN\u0002\u001b+T\u0018S\u0005X");
        stringArray13[19] = sprbfc.spr_u2156__u201C_((String)"^N3Z|i{tp");
        stringArray13[20] = "MS PGothic";
        stringArray13[21] = sprbrz.spr_u2156__u201C_((String)"!hLn%\u001b+T\u0018S\u0005X");
        spr_u2020_ = stringArray13;
    }
}

