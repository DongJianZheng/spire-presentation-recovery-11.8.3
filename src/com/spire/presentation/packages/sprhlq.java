package com.spire.presentation.packages;

public class sprhlq implements sprxia {
   private sprqpq spr_u2026_;
   private char[] spr_u203C_ = null;
   private sprrkq spr_u201D_;
   private sprvrx<Character> spr_u2031_ = new sprvrx<>();

   @Override
   public void spr_u233C__u00AE_/* $VF was: spr⌼® */(int i, char j) {
      this.spr_u2031_.add(Character.valueOf((char)j));
      this.spr_u201D_.spr_u251D__u252E_/* $VF was: spr┝┮ */().spr_u233A__u252D_/* $VF was: spr⌺┭ */().spr_u2511__u252E_/* $VF was: spr┑┮ */(j, i);
   }

   public sprhlq(sprrkq sprrkq) {
      this.spr_u2026_ = null;
      this.spr_u201D_ = sprrkq;
   }

   @Override
   public sprver spr_u2243__u00AE_/* $VF was: spr≃® */(char i) {
      return this.spr_u2103__u00A9_/* $VF was: spr℃© */((char)i);
   }

   @Override
   public char spr_u2122__u2122_/* $VF was: spr™™ */(sprver sprver) {
      sprdfr a;
      if ((a = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(sprver, sprdfr.class)) != null) {
         if (this.spr_u201D_.spr_u251D__u252E_/* $VF was: spr┝┮ */().spr_u2588__u252E_/* $VF was: spr█┮ */() != null) {
            String s = this.spr_u201D_.spr_u251D__u252E_/* $VF was: spr┝┮ */().spr_u2588__u252E_/* $VF was: spr█┮ */().spr_u2518__u251D_/* $VF was: spr┘┝ */(a.spr_u2540_/* $VF was: spr╀ */());
            if (!".notdef".equals(s)) {
               return (char)sprizq.spr_u232C__u2527_/* $VF was: spr⌬┧ */().spr_u250F__u252C_/* $VF was: spr┏┬ */(s);
            }
         }

         return '\u0000';
      } else {
         return '\u0000';
      }
   }

   @Override
   public sprver spr_u2103__u00A9_/* $VF was: spr℃© */(char i) {
      sprdfr sprdfr = null;
      sprqpq a;
      if ((a = this.spr_u2533__u252D_/* $VF was: spr┳┭ */()) != null) {
         int ax;
         if ((ax = a.spr_u232D__u252D_/* $VF was: spr⌭┭ */((char)i)) == 0 && i < 256) {
            ax = a.spr_u232D__u252D_/* $VF was: spr⌭┭ */((char)(61440 + i));
         }

         sprdfr = new sprdfr(ax);
      }

      return sprdfr;
   }

   @Override
   public sprver spr_u3020__u00A9_/* $VF was: spr〠© */(sprika sprika, char i) {
      sprdfr sprdfr = null;
      sprbuq a;
      if ((a = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(sprika, sprbuq.class)) != null) {
         sprqpq[] asprqpq = this.spr_u201D_
            .spr_u251D__u252E_/* $VF was: spr┝┮ */()
            .spr_u233A__u252D_/* $VF was: spr⌺┭ */()
            .spr_u257F__u252C_/* $VF was: spr╿┬ */(a.spr_u2524__u252E_/* $VF was: spr┤┮ */(), a.spr_u21A0__u252D_/* $VF was: spr↠┭ */());
         sprdfr = new sprdfr(asprqpq[0].spr_u232D__u252D_/* $VF was: spr⌭┭ */((char)i));
      }

      return sprdfr;
   }

   public sprvrx<Character> spr_u25A2__u252D_/* $VF was: spr▢┭ */() {
      return this.spr_u2031_;
   }

   private com.spire.presentation.packages.sprqpq spr_u2533__u252D_() {
      com.spire.presentation.packages.sprqpq recoveredValue0 = this.spr_u2026_;
      if (recoveredValue0 != null) {
         com.spire.presentation.packages.sprqpq recoveredValue1 = this.spr_u2026_;
         return (com.spire.presentation.packages.sprqpq)(recoveredValue1);
      } else {
         com.spire.presentation.packages.sprrkq recoveredValue2 = this.spr_u201D_;
         com.spire.presentation.packages.sprxsq recoveredValue3 = ((com.spire.presentation.packages.sprrkq)(recoveredValue2)).spr_u251D__u252E_();
         com.spire.presentation.packages.sprnkq recoveredValue4 = ((com.spire.presentation.packages.sprxsq)(recoveredValue3)).spr_u233A__u252D_();
         if (recoveredValue4 == null) {
            com.spire.presentation.packages.sprqpq recoveredValue5 = this.spr_u2026_;
            return (com.spire.presentation.packages.sprqpq)(recoveredValue5);
         } else {
            com.spire.presentation.packages.sprrkq recoveredValue6 = this.spr_u201D_;
            com.spire.presentation.packages.sprxsq recoveredValue7 = ((com.spire.presentation.packages.sprrkq)(recoveredValue6)).spr_u251D__u252E_();
            com.spire.presentation.packages.sprnkq recoveredValue8 = ((com.spire.presentation.packages.sprxsq)(recoveredValue7)).spr_u233A__u252D_();
            com.spire.presentation.packages.sprqpq recoveredValue9 = ((com.spire.presentation.packages.sprnkq)(recoveredValue8)).spr_u232D__u252C_();
            this.spr_u2026_ = recoveredValue9;
            com.spire.presentation.packages.sprqpq recoveredValue10 = this.spr_u2026_;
            return (com.spire.presentation.packages.sprqpq)(recoveredValue10);
         }
      }
   }
}
