package com.spire.presentation.packages;

public class spryjr extends spryqr implements Comparable<spryjr> {
   public sprjkr spr_u254B__u253E_/* $VF was: spr╋┾ */() {
      return this.spr_u2157__u253D_/* $VF was: spr⅗┽ */().spr_u2046_;
   }

   public double spr_u252C__u233B_/* $VF was: spr┬⌻ */() {
      return this.spr_u2157__u253D_/* $VF was: spr⅗┽ */().spr_u00AE_;
   }

   public sprhnr spr_u2328__u2513_/* $VF was: spr⌨┓ */() {
      return this.spr_u2157__u253D_/* $VF was: spr⅗┽ */().spr_u00B6_;
   }

   public sprwvn spr_u246B__u253E_/* $VF was: spr⑫┾ */(sprhor sprhor) {
      return sprwvn.spr_u2503__u2510_/* $VF was: spr┃┐ */(
         sprhor.spr_u2449__u253E_/* $VF was: spr⑉┾ */(this.spr_u2157__u253D_/* $VF was: spr⅗┽ */().spr_u2021_, this.spr_u2157__u253D_/* $VF was: spr⅗┽ */().spr_u2122_, this.spr_u2157__u253D_/* $VF was: spr⅗┽ */().spr_u201C_)
      );
   }

   public sprhor spr_u250A__u253E_/* $VF was: spr┊┾ */(sprhor sprhor) {
      sprwvn a;
      return (a = this.spr_u246B__u253E_/* $VF was: spr⑫┾ */(sprhor)).size() > 0 ? (sprhor)a.get(0) : null;
   }

   public spryjr(sprlir sprlir) {
   }

   public String spr_u2540__u253C_/* $VF was: spr╀┼ */() {
      return this.spr_u2157__u253D_/* $VF was: spr⅗┽ */().spr_u2122_;
   }

   public sprrjr spr_u2583_/* $VF was: spr▃ */() {
      return this.spr_u2157__u253D_/* $VF was: spr⅗┽ */().spr_u201D_;
   }

   public sprrjr spr_u250B__u253E_/* $VF was: spr┋┾ */() {
      return this.spr_u2157__u253D_/* $VF was: spr⅗┽ */().spr_u203C_;
   }

   public String spr_u25A2__u253D_/* $VF was: spr▢┽ */() {
      return this.spr_u2157__u253D_/* $VF was: spr⅗┽ */().spr_u2122_;
   }

   @Override
   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return "";
   }

   public sprjkr spr_u2554__u253E_/* $VF was: spr╔┾ */() {
      return this.spr_u2157__u253D_/* $VF was: spr⅗┽ */().spr_u201C_;
   }

   public sprtmr spr_u244A__u253E_/* $VF was: spr⑊┾ */() {
      return this.spr_u2157__u253D_/* $VF was: spr⅗┽ */().spr_u2021_;
   }

   public int spr_u2521__u253E_/* $VF was: spr┡┾ */(spryjr spryjr) {
      int a = spr_u257D__u253D_/* $VF was: spr╽┽ */(this);
      int j = spr_u257D__u253D_/* $VF was: spr╽┽ */(spryjr);
      if (a < j) {
         return -1;
      } else {
         return a == j ? 0 : 1;
      }
   }

   public double spr_u2540_/* $VF was: spr╀ */() {
      double a = this.spr_u2157__u253D_/* $VF was: spr⅗┽ */().spr_u2026_;
      if (this.spr_u2583_/* $VF was: spr▃ */() != sprrjr.spr_u2444_ && this.spr_u2583_/* $VF was: spr▃ */() != sprrjr.spr_u222E_) {
         a = sprdqr.spr_u253F__u253D_/* $VF was: spr┿┽ */(a);
      }

      return a;
   }

   public sprtmr spr_u2523__u253C_/* $VF was: spr┣┼ */() {
      return this.spr_u2157__u253D_/* $VF was: spr⅗┽ */().spr_u2019_;
   }

   public sprwvn spr_u2525__u253D_/* $VF was: spr┥┽ */(sprhor sprhor) {
      return sprwvn.spr_u2503__u2510_/* $VF was: spr┃┐ */(
         sprhor.spr_u2449__u253E_/* $VF was: spr⑉┾ */(this.spr_u2157__u253D_/* $VF was: spr⅗┽ */().spr_u2019_, this.spr_u2157__u253D_/* $VF was: spr⅗┽ */().spr_u2031_, this.spr_u2157__u253D_/* $VF was: spr⅗┽ */().spr_u2046_)
      );
   }

   private static int spr_u257D__u253D_(spryjr item) {
      if (sprdqr.spr_u258B__u253D_(item.spr_u2583_())) {
         return 5;
      } else {
         switch (sprzor.spr_u2031_[item.spr_u2328__u2513_().ordinal()]) {
            case 1:
            default:
               return 0;
            case 2:

               return 1;
            case 3:
               return 2;
            case 4:
               return 3;
         }
      }
   }

   private sprlir spr_u2157__u253D_() {
      return (sprlir)this.spr_u2026_;
   }
   @Override
   public int compareTo(spryjr left) { return this.spr_u2521__u253E_(left); }
}
