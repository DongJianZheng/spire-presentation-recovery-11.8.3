package com.spire.presentation.packages;

public abstract class sprfvca {
   public sprxda spr_u2026_;
   private byte[] spr_u203C_;
   public sprmdda spr_u201D_ = new sprmdda();
   public sprije spr_u2031_;

   public sprmdda spr_u2326__u215B_/* $VF was: spr⌦⅛ */() {
      return this.spr_u201D_;
   }

   public byte[] spr_u2042__u215B_/* $VF was: spr⁂⅛ */(sprt sprt) {
      try {
         return spredda.spr_u2526__u215A_/* $VF was: spr┦⅚ */(this.spr_u233A__u215B_/* $VF was: spr⌺⅛ */(sprt).spr_u232D__u21A0_/* $VF was: spr⌭↠ */());
      } catch (sprwdda sprwdda) {
         throw new sprcqq(
            new StringBuilder().insert(0, sprkxb.spr_u2156__u201C_/* $VF was: spr⅖“ */("#U7Y:^vO9\u001b&Z$H3\u001b?U\"^$U7WvH\"I3Z;\u0001v")).append(sprwdda).toString()
         );
      }
   }

   public String spr_u2525__u215A_/* $VF was: spr┥⅚ */() {
      return this.spr_u2026_.spr_u250F_/* $VF was: spr┏ */().spr_u2517__u21C6_/* $VF was: spr┗⇆ */().spr_u2539__u2018_/* $VF was: spr┹‘ */();
   }

   public byte[] spr_u2444_/* $VF was: spr⑄ */() {
      Object object;
      if (this.spr_u203C_ == null && spresca.spr_u2533__u2157_/* $VF was: spr┳⅗ */(object = this.spr_u2026_.spr_u21A1__u2019_/* $VF was: spr↡’ */(), spruc.class)) {
         this.spr_u203C_ = sprbxca.spr_u250E__u215A_/* $VF was: spr┎⅚ */((spruc)object);
      }

      return sprbvca.spr_u2535__u2158_/* $VF was: spr┵⅘ */(this.spr_u203C_);
   }

   public sprfvca(sprije sprije, sprxda sprxda) {
      this.spr_u2031_ = sprije;
      this.spr_u2026_ = sprxda;
   }

   public abstract sprccda spr_u233A__u215B_/* $VF was: spr⌺⅛ */(sprt sprt);

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 5 << 3 ^ 5;
      int l1 = 4 << 4 ^ 3 << 1;
      int i2 = 5 << 4 ^ 1 << 1;
      int j2 = s.length();
      char[] achar1 = new char[j2];
      boolean flag = true;
      int j;
      int i1 = j = j2 - 1;
      char[] achar = achar1;
      int k = i2;
      int l = i1;
      int i = k1;

      while (l >= 0) {
         l1 = j;
         int j1 = s.charAt(j);
         j--;
         achar[l1] = (char)(j1 ^ i);
         if (j < 0) {
            break;
         }

         j1 = j--;
         achar[j1] = (char)(s.charAt(j1) ^ k);
         l = j;
      }

      return new String(achar);
   }

   public sprvva spr_u25A0__u21A1_/* $VF was: spr■↡ */() {
      spra spra;
      return (spra = this.spr_u2031_.spr_u25D1_/* $VF was: spr◑ */()) == null ? null : spra.spr_u201C_/* $VF was: spr“ */();
   }

   public sprccda spr_u06E9__u215B_/* $VF was: spr۩⅛ */(sprnld sprnld) {
      sprvja sprvja = this.spr_u2026_.spr_u2542__u2018_/* $VF was: spr╂‘ */(sprnld);

      try {
         return new sprccda(sprvja.spr_u2530__uFEFF__u2014_/* $VF was: spr┰﻿— */());
      } catch (sprwdda sprwdda) {
         throw new sprybda(spravy.spr_u2156__u201C_/* $VF was: spr⅖“ */("_\u001aH\u0007HH]\rN\u001cS\u0006]H\u0014"), sprwdda);
      }
   }

   public String spr_u21A1__u215A_/* $VF was: spr↡⅚ */() {
      return this.spr_u2031_.spr_u2517__u21C6_/* $VF was: spr┗⇆ */().spr_u2539__u2018_/* $VF was: spr┹‘ */();
   }

   public sprije spr_u25A0__u215A_/* $VF was: spr■⅚ */() {
      return this.spr_u2031_;
   }
}
