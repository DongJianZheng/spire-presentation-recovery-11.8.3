package com.spire.presentation.drawing;

import com.spire.presentation.packages.sprdmia;
import com.spire.presentation.packages.sprnql;

public enum SchemeColor {
   NONE(sprnql.spr_u2156__u201C_/* $VF was: spr⅖“ */("\bm(g"), -1),
   BACKGROUND_1(sprnql.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0004c%i!p)w(f\u00193"), 0),
   TEXT_1(sprnql.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0012g>v\u00193"), 1),
   BACKGROUND_2(sprnql.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0004c%i!p)w(f\u00190"), 2),
   TEXT_2(sprnql.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0012g>v\u00190"), 3),
   ACCENT_1(sprnql.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0007a%g(v\u00193"), 4),
   ACCENT_2(sprnql.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0007a%g(v\u00190"), 5),
   ACCENT_3(sprnql.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0007a%g(v\u00191"), 6),
   ACCENT_4(sprnql.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0007a%g(v\u00196"), 7),
   ACCENT_5(sprnql.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0007a%g(v\u00197"), 8),
   ACCENT_6(sprnql.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0007a%g(v\u00194"), 9),
   HYPERLINK(sprnql.spr_u2156__u201C_/* $VF was: spr⅖“ */("J?r#p*k(i"), 10),
   FOLLOWED_HYPERLINK(sprnql.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0000m*n)u#f\u0019J?r#p*k(i"), 11),
   STYLE_COLOR(sprnql.spr_u2156__u201C_/* $VF was: spr⅖“ */("Q2{*g\u0019A)n)p"), 12),
   DARK_1(sprnql.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0002c4i\u00193"), 13),
   LIGHT_1(sprnql.spr_u2156__u201C_/* $VF was: spr⅖“ */("N/e.v\u00193"), 14),
   DARK_2(sprnql.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0002c4i\u00190"), 15),
   LIGHT_2(sprnql.spr_u2156__u201C_/* $VF was: spr⅖“ */("N/e.v\u00190"), 16);

   private String spr_u203C_;
   private int spr_u2031_;

   private SchemeColor(String name, int value) {
      this.spr_u203C_ = name;
      this.spr_u2031_ = value;
   }

   public static SchemeColor getSchemeColorFromValue(long i) {
      SchemeColor[] aschemecolor = values();

      int a;
      for (int k = a = 0; k < aschemecolor.length; k = ++a) {
         if (i == aschemecolor[a].getValue()) {
            return aschemecolor[a];
         }
      }

      throw new sprdmia(sprnql.spr_u2156__u201C_/* $VF was: spr⅖“ */("\bmfj't#\"2j/qfq2p/l!C*k!l+g(v"));
   }

   public String getName() {
      return this.spr_u203C_;
   }

   static {
      SchemeColor[] aschemecolor = new SchemeColor[18];
      boolean flag = true;
      aschemecolor[0] = NONE;
      aschemecolor[1] = BACKGROUND_1;
      aschemecolor[2] = TEXT_1;
      aschemecolor[3] = BACKGROUND_2;
      aschemecolor[4] = TEXT_2;
      aschemecolor[5] = ACCENT_1;
      aschemecolor[6] = ACCENT_2;
      aschemecolor[7] = ACCENT_3;
      aschemecolor[8] = ACCENT_4;
      aschemecolor[9] = ACCENT_5;
      aschemecolor[10] = ACCENT_6;
      aschemecolor[11] = HYPERLINK;
      aschemecolor[12] = FOLLOWED_HYPERLINK;
      aschemecolor[13] = STYLE_COLOR;
      aschemecolor[14] = DARK_1;
      aschemecolor[15] = LIGHT_1;
      aschemecolor[16] = DARK_2;
      aschemecolor[17] = LIGHT_2;
   }

   public int getValue() {
      return this.spr_u2031_;
   }
}
