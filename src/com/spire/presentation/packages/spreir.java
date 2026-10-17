/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprabi
 *  com.spire.presentation.packages.spraxo
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprabi;
import com.spire.presentation.packages.spraxo;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class spreir
extends recovery.build.EnumBase<spreir> {
    private String spr_u2019_;
    private int spr_u00B6_;
    public static final /* enum */ spreir spr_u201C_;
    public static final /* enum */ spreir spr_u2018_;
    public static final /* enum */ spreir spr_u2020_;
    public static final /* enum */ spreir spr_u2026_;
    public static final /* enum */ spreir spr_u203C_;
    private static final /* synthetic */ spreir[] spr_u201D_;
    public static final /* enum */ spreir spr_u2031_;

    public static spreir valueOf(String name) {
        return recovery.build.EnumBase.valueOf(spreir.class, name);
    }

    public int spr_u2540_() {
        return this.spr_u00B6_;
    }

    public static spreir[] values() {
        return (spreir[])spr_u201D_.clone();
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u2019_;
    }

    static {
        spr_u2026_ = new spreir(spraxo.spr_u2156__u201C_("\u0014L\u0006V\u0006K\u0014Q\u0001@\u0010S\u0010R\u0010Q\u0001"), 0, sprabi.spr_u2156__u201C_("<Q\u000eK\u000eV\u001cL\t}8N\u0018O\u0018L\t"), 0);
        spr_u2020_ = new spreir(spraxo.spr_u2156__u201C_("[\u001a\\\u0000R\u0010Q\u0001"), 1, sprabi.spr_u2156__u201C_("f\u0012A\bO\u0018L\t"), 1);
        spr_u2031_ = new spreir(spraxo.spr_u2156__u201C_("Q\u001a[\u0010"), 2, sprabi.spr_u2156__u201C_("l\u0012F\u0018"), 2);
        spr_u2018_ = new spreir(spraxo.spr_u2156__u201C_("\u0005^\u0007Z\u001bK\nK\u0007^\u001bL\u001cK\u001cP\u001b"), 3, sprabi.spr_u2156__u201C_("-C\u000fG\u0013V\"v\u000fC\u0013Q\u0014V\u0014M\u0013"), 3);
        spr_u203C_ = new spreir(spraxo.spr_u2156__u201C_("O\u0007Z\u0006Z\u001bK\u0014K\u001cP\u001b"), 4, sprabi.spr_u2156__u201C_("r\u000fG\u000eG\u0013V\u001cV\u0014M\u0013"), 4);
        spr_u201C_ = new spreir(spraxo.spr_u2156__u201C_("L\u001c]\u0019V\u001bX\nK\u0007^\u001bL\u001cK\u001cP\u001b"), 5, sprabi.spr_u2156__u201C_("q\u0014@\u0011K\u0013E\"v\u000fC\u0013Q\u0014V\u0014M\u0013"), 5);
        spreir[] spreirArray = new spreir[6];
        spreirArray[0] = spr_u2026_;
        spreirArray[1] = spr_u2020_;
        spreirArray[2] = spr_u2031_;
        spreirArray[3] = spr_u2018_;
        spreirArray[4] = spr_u203C_;
        spreirArray[5] = spr_u201C_;
        spr_u201D_ = spreirArray;
    }

    private spreir(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u2019_ = displayName;
        this.spr_u00B6_ = value;
    }
}

