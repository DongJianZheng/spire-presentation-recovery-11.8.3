package com.spire.presentation.packages;

import com.spire.presentation.TextStyle;

public class sprfxba {
   private TextStyle spr_u2031_;

   public sprzpca spr_u2534_/* $VF was: spr┴ */(int i) {
      if (i >= 0 && i <= 8) {
         return this.spr_u2031_.spr_u00B6_[i + 1];
      } else {
         throw new IndexOutOfBoundsException(
            sprnsc.spr_u2156__u201C_/* $VF was: spr⅖“ */("\n\u00040\u00109E1\u0010/\u0011|\u00079\u0011+\u00009\u000b|U|\u00042\u0001|]|K")
         );
      }
   }

   public sprfxba(TextStyle textstyle) {
      this.spr_u2031_ = textstyle;
   }
}
