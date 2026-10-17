package com.spire.presentation.packages;

import java.util.Date;

public class sprnik {
   private final long spr_u203C_;
   private final sproek spr_u201D_;
   private final sprrfh spr_u2031_;

   public static sprfmk spr_u222D__u2444_/* $VF was: spr∭⑄ */(Date date) {
      return new sprfmk(date);
   }

   public sprnik(sprszg sprszg) {
      this.spr_u203C_ = sprszg.spr_u215D__uFE34_/* $VF was: spr⅝︴ */().spr_u2540_/* $VF was: spr╀ */().longValue();
      spruhh spruhh;
      this.spr_u2031_ = (spruhh = sprszg.spr_u25A2__u232B_/* $VF was: spr▢⌫ */()).spr_u25A2__u232B_/* $VF was: spr▢⌫ */();
      this.spr_u201D_ = sproek.values()[spruhh.spr_u2530__u232C_/* $VF was: spr┰⌬ */()];
   }

   public sprnik(long i, sprrfh sprrfh, sproek sproek) {
      this.spr_u203C_ = i;
      this.spr_u2031_ = sprrfh;
      this.spr_u201D_ = sproek;
   }

   public com.spire.presentation.packages.sprszg spr_u2509__u201D_() {
      com.spire.presentation.packages.sprhug recoveredValue0 = com.spire.presentation.packages.sprszg.spr_u244A__u232C_();
      com.spire.presentation.packages.sprvrg recoveredValue4 = new com.spire.presentation.packages.sprvrg((long)((((((com.spire.presentation.packages.sprnik)(this)).spr_u203C_) / 1000L))));
      com.spire.presentation.packages.sprhug recoveredValue5 = ((com.spire.presentation.packages.sprhug)(recoveredValue0)).spr_u2542__u232B_((com.spire.presentation.packages.sprvrg)(recoveredValue4));
      com.spire.presentation.packages.spruhh recoveredValue10 = new com.spire.presentation.packages.spruhh((int)((com.spire.presentation.packages.sproek.spr_u2527__u2440_((com.spire.presentation.packages.sproek)((((com.spire.presentation.packages.sprnik)(this)).spr_u201D_))))), (com.spire.presentation.packages.sprrfh)((((com.spire.presentation.packages.sprnik)(this)).spr_u2031_)));
      com.spire.presentation.packages.sprhug recoveredValue11 = ((com.spire.presentation.packages.sprhug)(recoveredValue5)).spr_u2556__u232C_((com.spire.presentation.packages.spruhh)(recoveredValue10));
      com.spire.presentation.packages.sprszg recoveredValue12 = ((com.spire.presentation.packages.sprhug)(recoveredValue11)).spr_u258C__u232C_();
      return (com.spire.presentation.packages.sprszg)(recoveredValue12);
   }

   public Date spr_u215C__u21A0_/* $VF was: spr⅜↠ */() {
      return new Date(this.spr_u203C_);
   }
}
