package com.spire.presentation.packages;

import java.util.Iterator;

public class sprprr extends sprljr {
   private sprior spr_u203C_;
   private double spr_u201D_ = 0.0;
   private sprwir spr_u2031_;

   @Override
   public sprior spr_u250D__u253D_/* $VF was: spr┍┽ */() {
      return this.spr_u203C_;
   }

   public sprprr(sprcir sprcir) {
      this.spr_u201D_ = 0.0;
      this.spr_u2031_ = sprwir.spr_u2018_;
      this.spr_u203C_ = sprior.spr_u203C_;
      Iterator iterator = sprcir.spr_u25D1_/* $VF was: spr◑ */().iterator();

      while (iterator.hasNext()) {
         sprhlr a;
         if ((a = (sprhlr)iterator.next()).spr_u2583_/* $VF was: spr▃ */() == sprhir.spr_u00A9_) {
            try {
               this.spr_u201D_ = Math.abs(spruwga.spr_u2120__u2530_/* $VF was: spr℠┰ */(a.spr_u2540_/* $VF was: spr╀ */()));
            } catch (NumberFormatException numberformatexception) {
               this.spr_u201D_ = 0.0;
            }
         } else if (a.spr_u2583_/* $VF was: spr▃ */() == sprhir.spr_u2018_) {
            this.spr_u2031_ = this.spr_u2509__u253C_/* $VF was: spr┉┼ */(a.spr_u2540_/* $VF was: spr╀ */());
         } else if (a.spr_u2583_/* $VF was: spr▃ */() == sprhir.spr_u2247_) {
            this.spr_u203C_ = this.spr_uFE3B__u253C_/* $VF was: spr︻┼ */(a.spr_u2540_/* $VF was: spr╀ */());
         }
      }
   }

   public double spr_u2524__u253C_/* $VF was: spr┤┼ */() {
      return this.spr_u201D_;
   }

   @Override
   public sprwir spr_u215E__u253C_/* $VF was: spr⅞┼ */() {
      return this.spr_u2031_;
   }
}
