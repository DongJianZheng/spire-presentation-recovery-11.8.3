/*
 * Decompiled with CFR 0.152.
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprbql;
import com.spire.presentation.packages.sprdmia;
import com.spire.presentation.packages.spryvd;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprydr
extends recovery.build.EnumBase<sprydr> {
    public static final /* enum */ sprydr spr_u224C_;
    public static final /* enum */ sprydr spr_u232D_;
    public static final /* enum */ sprydr spr_u222E_;
    public static final /* enum */ sprydr spr_u232C_;
    public static final /* enum */ sprydr spr_u224B_;
    private static final /* synthetic */ sprydr[] spr_uFE34_;
    public static final /* enum */ sprydr spr_u2042_;
    public static final /* enum */ sprydr spr_u2030_;
    public static final /* enum */ sprydr spr_uFE3C_;
    public static final /* enum */ sprydr spr_u2023_;
    public static final /* enum */ sprydr spr_u2013_;
    public static final /* enum */ sprydr spr_uFEFF__u2014_;
    public static final /* enum */ sprydr spr_u00AC_;
    public static final /* enum */ sprydr spr_uFE3B_;
    public static final /* enum */ sprydr spr_u203B_;
    public static final /* enum */ sprydr spr_u00A7_;
    public static final /* enum */ sprydr spr_u2046_;
    public static final /* enum */ sprydr spr_u2122_;
    public static final /* enum */ sprydr spr_u2021_;
    public static final /* enum */ sprydr spr_u2022_;
    public static final /* enum */ sprydr spr_u00AE_;
    public static final /* enum */ sprydr spr_u00A9_;
    public static final /* enum */ sprydr spr_u2019_;
    public static final /* enum */ sprydr spr_u00B6_;
    private String spr_u201C_;
    public static final /* enum */ sprydr spr_u2018_;
    public static final /* enum */ sprydr spr_u2020_;
    public static final /* enum */ sprydr spr_u2026_;
    public static final /* enum */ sprydr spr_u203C_;
    public static final /* enum */ sprydr spr_u201D_;
    private int spr_u2031_;

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u201C_;
    }

    public static sprydr spr_u2584__u2539_(long value) {
        int a;
        sprydr[] a2 = sprydr.values();
        int n = a = 0;
        while (n < a2.length) {
            if (value == (long)a2[a].spr_u2540_()) {
                return a2[a];
            }
            n = ++a;
        }
        throw new sprdmia(sprbql.spr_u2156__u201C_("xH\u0016OWQS\u0007BO_T\u0016TOJTHZHQ^b^FB"));
    }

    public static sprydr[] values() {
        return (sprydr[])spr_uFE34_.clone();
    }

    public static sprydr valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprydr.class, name);
    }

    private sprydr(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u201C_ = displayName;
        this.spr_u2031_ = value;
    }

    public int spr_u2540_() {
        return this.spr_u2031_;
    }

    static {
        spr_u00A9_ = new sprydr(spryvd.spr_u2156__u201C_("U\u0014O\t"), 0, sprbql.spr_u2156__u201C_("bNXS"), 0);
        spr_u224B_ = new sprydr(spryvd.spr_u2156__u201C_("\u000eI\u001cE\u0018"), 1, sprbql.spr_u2156__u201C_("t^FRB"), 1);
        spr_u2021_ = new sprydr(spryvd.spr_u2156__u201C_("B\u0012L\rM\u0018L\u0018O\t"), 2, sprbql.spr_u2156__u201C_("uH[WZB[BXS"), 2);
        spr_u00A7_ = new sprydr(spryvd.spr_u2156__u201C_("\u0014O\u000bD\u000fR\u0018"), 3, sprbql.spr_u2156__u201C_("nXQSUEB"), 3);
        spr_u203C_ = new sprydr(spryvd.spr_u2156__u201C_("\u001aS\u001cX\u000eB\u001cM\u0018"), 4, sprbql.spr_u2156__u201C_("`DFOTUFZB"), 4);
        spr_u2022_ = new sprydr(spryvd.spr_u2156__u201C_("\u000eD\t^\u001cM\rI\u001c"), 5, sprbql.spr_u2156__u201C_("tSSifZW^F"), 5);
        spr_uFE3B_ = new sprydr(spryvd.spr_u2156__u201C_("\u001cE\u0019^\u001cM\rI\u001c"), 6, sprbql.spr_u2156__u201C_("fRCifZW^F"), 6);
        spr_u2019_ = new sprydr(spryvd.spr_u2156__u201C_("L\bM\tH\rM\u0004^\u001cM\rI\u001c"), 7, sprbql.spr_u2156__u201C_("{RZS_WZ^ifZW^F"), 7);
        spr_u203B_ = new sprydr(spryvd.spr_u2156__u201C_("\u000eD\t^\u0015T\u0018"), 8, sprbql.spr_u2156__u201C_("tSSioCB"), 8);
        spr_u2013_ = new sprydr(spryvd.spr_u2156__u201C_("\u001cE\u0019^\u0015T\u0018"), 9, sprbql.spr_u2156__u201C_("fRCioCB"), 9);
        spr_u2026_ = new sprydr(spryvd.spr_u2156__u201C_("L\bM\tH\rM\u0004^\u0015T\u0018"), 10, sprbql.spr_u2156__u201C_("{RZS_WZ^ioCB"), 10);
        spr_u2018_ = new sprydr(spryvd.spr_u2156__u201C_("R\u0018U\u0002R\u001cU\bS\u001cU\u0014N\u0013"), 11, sprbql.spr_u2156__u201C_("eBBxeFBRDFBNYI"), 11);
        spr_uFEFF__u2014_ = new sprydr(spryvd.spr_u2156__u201C_("@\u0019E\u0002R\u001cU\bS\u001cU\u0014N\u0013"), 12, sprbql.spr_u2156__u201C_("wCRxeFBRDFBNYI"), 12);
        spr_u224C_ = new sprydr(spryvd.spr_u2156__u201C_("\u0010T\u0011U\u0014Q\u0011X\u0002R\u001cU\bS\u001cU\u0014N\u0013"), 13, sprbql.spr_u2156__u201C_("jCKBNFKOxeFBRDFBNYI"), 13);
        spr_u2030_ = new sprydr(spryvd.spr_u2156__u201C_("\u000eD\t^\u0011T\u0010H\u0013@\u0013B\u0018"), 14, sprbql.spr_u2156__u201C_("tSSikCJ_IWIUB"), 14);
        spr_u00AE_ = new sprydr(spryvd.spr_u2156__u201C_("\u001cE\u0019^\u0011T\u0010H\u0013@\u0013B\u0018"), 15, sprbql.spr_u2156__u201C_("fRCikCJ_IWIUB"), 15);
        spr_uFE3C_ = new sprydr(spryvd.spr_u2156__u201C_("L\bM\tH\rM\u0004^\u0011T\u0010H\u0013@\u0013B\u0018"), 16, sprbql.spr_u2156__u201C_("{RZS_WZ^ikCJ_IWIUB"), 16);
        spr_u2023_ = new sprydr(spryvd.spr_u2156__u201C_("\u000eD\t^\u000fD\u0019"), 17, sprbql.spr_u2156__u201C_("tSSiuSC"), 17);
        spr_u201D_ = new sprydr(spryvd.spr_u2156__u201C_("\u001cE\u0019^\u000fD\u0019"), 18, sprbql.spr_u2156__u201C_("fRCiuSC"), 18);
        spr_u2042_ = new sprydr(spryvd.spr_u2156__u201C_("L\bM\tH\rM\u0004^\u000fD\u0019"), 19, sprbql.spr_u2156__u201C_("{RZS_WZ^iuSC"), 19);
        spr_u222E_ = new sprydr(spryvd.spr_u2156__u201C_("\u000eD\t^\u001aS\u0018D\u0013"), 20, sprbql.spr_u2156__u201C_("tSSi`DBSI"), 20);
        spr_u2122_ = new sprydr(spryvd.spr_u2156__u201C_("\u001cE\u0019^\u001aS\u0018D\u0013"), 21, sprbql.spr_u2156__u201C_("fRCi`DBSI"), 21);
        spr_u00AC_ = new sprydr(spryvd.spr_u2156__u201C_("L\bM\tH\rM\u0004^\u001aS\u0018D\u0013"), 22, sprbql.spr_u2156__u201C_("{RZS_WZ^i`DBSI"), 22);
        spr_u2046_ = new sprydr(spryvd.spr_u2156__u201C_("R\u0018U\u0002C\u0011T\u0018"), 23, sprbql.spr_u2156__u201C_("eBBxtKCB"), 23);
        spr_u2020_ = new sprydr(spryvd.spr_u2156__u201C_("@\u0019E\u0002C\u0011T\u0018"), 24, sprbql.spr_u2156__u201C_("wCRxtKCB"), 24);
        spr_u00B6_ = new sprydr(spryvd.spr_u2156__u201C_("\u0010T\u0011U\u0014Q\u0011X\u0002C\u0011T\u0018"), 25, sprbql.spr_u2156__u201C_("jCKBNFKOxtKCB"), 25);
        spr_u232D_ = new sprydr(spryvd.spr_u2156__u201C_("\u001a@\u0010L\u001c"), 26, sprbql.spr_u2156__u201C_("`WJ[F"), 26);
        spr_u232C_ = new sprydr(spryvd.spr_u2156__u201C_("\u0014O\u000bD\u000fR\u0018^\u001a@\u0010L\u001c"), 27, sprbql.spr_u2156__u201C_("nXQSUEBi`WJ[F"), 27);
        sprydr[] sprydrArray = new sprydr[28];
        sprydrArray[0] = spr_u00A9_;
        sprydrArray[1] = spr_u224B_;
        sprydrArray[2] = spr_u2021_;
        sprydrArray[3] = spr_u00A7_;
        sprydrArray[4] = spr_u203C_;
        sprydrArray[5] = spr_u2022_;
        sprydrArray[6] = spr_uFE3B_;
        sprydrArray[7] = spr_u2019_;
        sprydrArray[8] = spr_u203B_;
        sprydrArray[9] = spr_u2013_;
        sprydrArray[10] = spr_u2026_;
        sprydrArray[11] = spr_u2018_;
        sprydrArray[12] = spr_uFEFF__u2014_;
        sprydrArray[13] = spr_u224C_;
        sprydrArray[14] = spr_u2030_;
        sprydrArray[15] = spr_u00AE_;
        sprydrArray[16] = spr_uFE3C_;
        sprydrArray[17] = spr_u2023_;
        sprydrArray[18] = spr_u201D_;
        sprydrArray[19] = spr_u2042_;
        sprydrArray[20] = spr_u222E_;
        sprydrArray[21] = spr_u2122_;
        sprydrArray[22] = spr_u00AC_;
        sprydrArray[23] = spr_u2046_;
        sprydrArray[24] = spr_u2020_;
        sprydrArray[25] = spr_u00B6_;
        sprydrArray[26] = spr_u232D_;
        sprydrArray[27] = spr_u232C_;
        spr_uFE34_ = sprydrArray;
    }
}
