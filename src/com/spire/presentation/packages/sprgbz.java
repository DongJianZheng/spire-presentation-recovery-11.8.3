package com.spire.presentation.packages;

import com.spire.presentation.SlideSizeType;

public class sprgbz extends spraez {
   private static final sprusca spr_u201D_;
   public static String spr_u2031_ = "sldSz";

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void spr_u222E__u2591_/* $VF was: spr∮░ */(SlideSizeType slidesizetype) {
      String a;
      sprgbz sprgbz;
      switch (sprvxy.spr_u2031_[slidesizetype.ordinal()]) {
         case 1:

            a = "screen4x3";
            sprgbz = this;
            break;
         case 2:
            a = "letter";
            sprgbz = this;
            break;
         case 3:
            a = "A4";
            sprgbz = this;
            break;
         case 4:
            a = "35mm";
            sprgbz = this;
            break;
         case 5:
            a = "overhead";
            sprgbz = this;
            break;
         case 6:
            a = "banner";
            sprgbz = this;
            break;
         case 7:
            a = "ledger";
            sprgbz = this;
            break;
         case 8:
            a = "A3";
            sprgbz = this;
            break;
         case 9:
            a = "B4ISO";
            sprgbz = this;
            break;
         case 10:
            a = "B5ISO";
            sprgbz = this;
            break;
         case 11:
            a = "B4JIS";
            sprgbz = this;
            break;
         case 12:
            a = "B5JIS";
            sprgbz = this;
            break;
         case 13:
            a = "hagakiCard";
            sprgbz = this;
            break;
         case 14:
            a = "screen16x9";
            sprgbz = this;
            break;
         case 15:
            a = "screen16x10";
            sprgbz = this;
            break;
         default:
            a = "custom";
            sprgbz = this;
      }

      sprgbz.spr_uFE3C__u253B_/* $VF was: spr︼┻ */("type", a);
   }

   public int spr_u222B__u00AC_/* $VF was: spr∫¬ */() {
      return spruwga.spr_u244A__u06E9__uFEFF__u2014_/* $VF was: spr⑊۩﻿— */(this.spr_u258B__u253B_/* $VF was: spr▋┻ */("cx", ""));
   }

   static {
      String[] astring = new String[16];
      boolean flag = true;
      astring[0] = "screen4x3";
      astring[1] = "letter";
      astring[2] = "A4";
      astring[3] = "35mm";
      astring[4] = "overhead";
      astring[5] = "banner";
      astring[6] = "ledger";
      astring[7] = "A3";
      astring[8] = "B4ISO";
      astring[9] = "B5ISO";
      astring[10] = "B4JIS";
      astring[11] = "B5JIS";
      astring[12] = "hagakiCard";
      astring[13] = "screen16x9";
      astring[14] = "screen16x10";
      astring[15] = "custom";
      spr_u201D_ = new sprusca(astring);
   }

   public void spr_u2504__u00A7_/* $VF was: spr┄§ */(int i) {
      this.spr_u250F__u253B_/* $VF was: spr┏┻ */("cx", "", spruwga.spr_u2243_/* $VF was: spr≃ */(i));
   }

   public void spr_u2519__u00A7_/* $VF was: spr┙§ */(int i) {
      this.spr_u250F__u253B_/* $VF was: spr┏┻ */("cy", "", spruwga.spr_u2243_/* $VF was: spr≃ */(i));
   }

   public int spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() {
      return spruwga.spr_u244A__u06E9__uFEFF__u2014_/* $VF was: spr⑊۩﻿— */(this.spr_u258B__u253B_/* $VF was: spr▋┻ */("cy", ""));
   }

   public SlideSizeType spr_u2042__u2591_/* $VF was: spr⁂░ */() {
      String s = this.spr_u258B__u253B_/* $VF was: spr▋┻ */("type", "");
      switch (spr_u201D_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(s)) {
         case 0:

            return SlideSizeType.SCREEN_4_X_3;
         case 1:
            return SlideSizeType.LETTER;
         case 2:
            return SlideSizeType.A4;
         case 3:
            return SlideSizeType.FILM_35_MM;
         case 4:
            return SlideSizeType.OVERHEAD;
         case 5:
            return SlideSizeType.BANNER;
         case 6:
            return SlideSizeType.LEDGER;
         case 7:
            return SlideSizeType.A3;
         case 8:
            return SlideSizeType.B4ISO;
         case 9:
            return SlideSizeType.B5ISO;
         case 10:
            return SlideSizeType.B4JIS;
         case 11:
            return SlideSizeType.B5JIS;
         case 12:
            return SlideSizeType.HAGAKI_CARD;
         case 13:
            return SlideSizeType.SCREEN_16_X_9;
         case 14:
            return SlideSizeType.SCREEN_16_X_10;
         case 15:
         default:
            return SlideSizeType.CUSTOM;
      }
   }

   public sprgbz(String s, String s1, String s2, sprywq sprywq) {
      super(s, s1, s2, sprywq);
   }

   public sprgbz(sprenz sprenz, sprlfja sprlfja, SlideSizeType slidesizetype) {
      super(sprenz.spr_u258D__u250F_/* $VF was: spr▍┏ */(), spr_u2031_, sprenz.spr_u201D_, sprenz);
      this.spr_u2504__u00A7_/* $VF was: spr┄§ */(sprlfja.spr_u222B__u00AC_/* $VF was: spr∫¬ */());
      this.spr_u2519__u00A7_/* $VF was: spr┙§ */(sprlfja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */());
      this.spr_u222E__u2591_/* $VF was: spr∮░ */(slidesizetype);
   }
}
