/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprckz
 *  com.spire.presentation.packages.sprpzz
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprckz;
import com.spire.presentation.packages.sprpzz;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprxos
extends recovery.build.EnumBase<sprxos> {
    private int spr_u2019_;
    public static final /* enum */ sprxos spr_u00B6_ = new sprxos(sprpzz.spr_u2156__u201C_("g\tu\u000f`"), 0, sprckz.spr_u2156__u201C_("?H\rN\u0018"), 0);
    private String spr_u201C_;
    public static final /* enum */ sprxos spr_u2018_ = new sprxos(sprpzz.spr_u2156__u201C_("\u0018z\u0019k\u0011}\u0013q"), 1, sprckz.spr_u2156__u201C_("y\u0002X3p\u0005R\t"), 1);
    private static final /* synthetic */ sprxos[] spr_u2020_;
    public static final /* enum */ sprxos spr_u2026_;
    public static final /* enum */ sprxos spr_u203C_;
    public static final /* enum */ sprxos spr_u201D_;
    public static final /* enum */ sprxos spr_u2031_;

    public int spr_u2540_() {
        return this.spr_u2019_;
    }

    private sprxos(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u201C_ = displayName;
        this.spr_u2019_ = value;
    }

    static {
        spr_u201D_ = new sprxos(sprpzz.spr_u2156__u201C_("\u001fq\u0007}\u0018f\u0002q\u0013p\u0002w\u0012z\tf\u0012x"), 2, sprckz.spr_u2156__u201C_("~\tF\u0005Y\u001ec)R\bc/S\u0002H\u001eS\u0000"), 3);
        spr_u203C_ = new sprxos(sprpzz.spr_u2156__u201C_("\u0010u\u000e\u007f"), 3, sprckz.spr_u2156__u201C_("q\rO\u0007"), 7);
        spr_u2031_ = new sprxos(sprpzz.spr_u2156__u201C_("\u0010u\u000f\u007f\u0018f"), 4, sprckz.spr_u2156__u201C_("q\rN\u0007Y\u001e"), 32);
        spr_u2026_ = new sprxos(sprpzz.spr_u2156__u201C_("w\u0011{\u000eq"), 5, "Close", 128);
        sprxos[] sprxosArray = new sprxos[6];
        sprxosArray[0] = spr_u00B6_;
        sprxosArray[1] = spr_u2018_;
        sprxosArray[2] = spr_u201D_;
        sprxosArray[3] = spr_u203C_;
        sprxosArray[4] = spr_u2031_;
        sprxosArray[5] = spr_u2026_;
        spr_u2020_ = sprxosArray;
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u201C_;
    }

    public static sprxos valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprxos.class, name);
    }

    public static sprxos[] values() {
        return (sprxos[])spr_u2020_.clone();
    }
}

