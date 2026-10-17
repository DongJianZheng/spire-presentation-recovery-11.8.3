package com.spire.presentation.packages;

@sprtea
public final class sprerz {
   private sprtyo<String, String> spr_u2026_ = new sprtyo<>();
   private sprtyo<String, sprnxga> spr_u203C_ = new sprtyo<>();
   private sprqwq spr_u201D_;
   private sprqwq spr_u2031_;

   public sprtyo<String, sprnxga> spr_u2019__u25CF_/* $VF was: spr’● */() {
      return this.spr_u203C_;
   }

   public sprqwq spr_u250E__u25D0_/* $VF was: spr┎◐ */() {
      return this.spr_u2031_;
   }

   public void spr_u322E__u20DE__u25D0_/* $VF was: spr㈮⃞◐ */(sprqwq sprqwq) {
      this.spr_u201D_ = sprqwq;
   }

   public void spr_u246B__u25CF_/* $VF was: spr⑫● */(sprqwq sprqwq) {
      this.spr_u2031_ = sprqwq;
   }

   public sprqwq spr_u2502__u25CF_/* $VF was: spr│● */() {
      return this.spr_u201D_;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = (3 ^ 5) << 4 ^ 4 << 1;
      int l1 = (3 ^ 5) << 4 ^ 2 ^ 5;
      int i2 = 2 << 3 ^ 2;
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

   public sprtyo<String, String> spr_u2030__u25CF_/* $VF was: spr‰● */() {
      return this.spr_u2026_;
   }
}
