/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprbdd
 *  com.spire.presentation.packages.sprdmia
 *  com.spire.presentation.packages.sprtpia
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprbdd;
import com.spire.presentation.packages.sprdmia;
import com.spire.presentation.packages.sprtpia;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprzeba
extends recovery.build.EnumBase<sprzeba> {
    public static final /* enum */ sprzeba spr_u00AE_;
    public static final /* enum */ sprzeba spr_u00A9_;
    private static final /* synthetic */ sprzeba[] spr_u2019_;
    public static final /* enum */ sprzeba spr_u00B6_;
    public static final /* enum */ sprzeba spr_u201C_;
    public static final /* enum */ sprzeba spr_u2018_;
    private String spr_u2020_;
    public static final /* enum */ sprzeba spr_u2026_;
    public static final /* enum */ sprzeba spr_u203C_;
    private int spr_u201D_;
    public static final /* enum */ sprzeba spr_u2031_;

    public static sprzeba valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprzeba.class, name);
    }

    public int spr_u2540_() {
        return this.spr_u201D_;
    }

    private sprzeba(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u2020_ = displayName;
        this.spr_u201D_ = value;
    }

    public static sprzeba[] values() {
        return (sprzeba[])spr_u2019_.clone();
    }

    static {
        spr_u201C_ = new sprzeba(sprbdd.spr_u2156__u201C_("*\u000b;\u0005'\u0010-\u000b*"), 0, sprtpia.spr_u2156__u201C_("qi`G\\rViQ"), 0);
        spr_u2026_ = new sprzeba(sprbdd.spr_u2156__u201C_("\t%\u00076\u000b;\u0005'\u0010-\u000b*"), 1, sprtpia.spr_u2156__u201C_("K^eMi`G\\rViQ"), 1);
        spr_u00AE_ = new sprzeba(sprbdd.spr_u2156__u201C_("\u00161\n;\u00146\u000b#\u0016%\t;\u0005'\u0010-\u000b*"), 2, sprtpia.spr_u2156__u201C_("TJh`VMiXt^k`G\\rViQ"), 2);
        spr_u00A9_ = new sprzeba(sprbdd.spr_u2156__u201C_(".\u0011)\u0014;\u0005'\u0010-\u000b*"), 3, sprtpia.spr_u2156__u201C_("usRv`G\\rViQ"), 3);
        spr_u203C_ = new sprzeba(sprbdd.spr_u2156__u201C_("\f=\u0014!\u0016(\r*\u000f;\u0005'\u0010-\u000b*"), 4, sprtpia.spr_u2156__u201C_("NFvZtSoQm`G\\rViQ"), 4);
        spr_u2018_ = new sprzeba(sprbdd.spr_u2156__u201C_("\u000b(\u0001;\u0005'\u0010-\u000b*"), 5, sprtpia.spr_u2156__u201C_("IsC`G\\rViQ"), 5);
        spr_u00B6_ = new sprzeba(sprbdd.spr_u2156__u201C_("\t!\u0000-\u0005;\u0005'\u0010-\u000b*"), 6, sprtpia.spr_u2156__u201C_("KZbVg`G\\rViQ"), 6);
        spr_u2031_ = new sprzeba(sprbdd.spr_u2156__u201C_("\u00071\u00170\u000b)\u001b7\f+\u0013;\u0005'\u0010-\u000b*"), 7, sprtpia.spr_u2156__u201C_("EJuKiRYlnPq`G\\rViQ"), 7);
        sprzeba[] sprzebaArray = new sprzeba[8];
        sprzebaArray[0] = spr_u201C_;
        sprzebaArray[1] = spr_u2026_;
        sprzebaArray[2] = spr_u00AE_;
        sprzebaArray[3] = spr_u00A9_;
        sprzebaArray[4] = spr_u203C_;
        sprzebaArray[5] = spr_u2018_;
        sprzebaArray[6] = spr_u00B6_;
        sprzebaArray[7] = spr_u2031_;
        spr_u2019_ = sprzebaArray;
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u2020_;
    }

    public static sprzeba spr_u2542__u322D__u20DF_(long value) {
        int a;
        sprzeba[] a2 = sprzeba.values();
        int n = a = 0;
        while (n < a2.length) {
            if (value == (long)a2[a].spr_u2540_()) {
                return a2[a];
            }
            n = ++a;
        }
        throw new sprdmia(sprbdd.spr_u2156__u201C_("\n\u000bd\f%\u0012!D0\f-\u0017d\u00170\u0016-\n#%(\r#\n)\u0001*\u0010"));
    }
}

