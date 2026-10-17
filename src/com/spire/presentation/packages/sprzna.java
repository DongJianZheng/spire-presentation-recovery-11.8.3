package com.spire.presentation.packages;

import java.security.spec.KeySpec;

public class sprzna implements KeySpec {
   private int spr_u2026_;
   private sprjta spr_u203C_;
   private int spr_u201D_;
   private String spr_u2031_;

   public int spr_u2444__u00AC_/* $VF was: spr⑄¬ */() {
      return this.spr_u201D_;
   }

   public sprzna(String s, int i, int j, byte[] abyte) {
      this.spr_u2031_ = s;
      this.spr_u201D_ = i;
      this.spr_u2026_ = j;
      this.spr_u203C_ = new sprjta(abyte);
   }

   public String spr_u00AE__u2042_/* $VF was: spr®⁂ */() {
      return this.spr_u2031_;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 1 << 3 ^ 1;
      int l1 = 1 << 3 ^ 2;
      int i2 = 1 << 3 ^ 3;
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

   public sprjta spr_uFE3C__u2042_/* $VF was: spr︼⁂ */() {
      return this.spr_u203C_;
   }

   public sprzna(String s, int i, int j, sprjta sprjta) {
      this.spr_u2031_ = s;
      this.spr_u201D_ = i;
      this.spr_u2026_ = j;
      this.spr_u203C_ = new sprjta(sprjta);
   }

   public int spr_u2449__u2046_/* $VF was: spr⑉⁆ */() {
      return this.spr_u2026_;
   }
}
