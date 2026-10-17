package com.spire.presentation.packages;

@sprtea
public class sprzgp {
   private int spr_u2026_;
   private sprwvn spr_u203C_ = new sprwvn();
   private byte[] spr_u201D_;
   private sprrpp spr_u2031_ = new sprrpp();

   public boolean spr_u2520__u2526_/* $VF was: spr┠┦ */() {
      return this.spr_u2026_ >= this.spr_u201D_.length;
   }

   public void spr_u2020__u2526_/* $VF was: spr†┦ */(int i) {
      sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(this.spr_u203C_, i);
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 4 << 3;
      int k1 = (2 ^ 5) << 3;
      int l1 = 5 << 3 ^ 3;
      int i2 = s.length();
      char[] achar1 = new char[i2];
      boolean flag = true;
      int j;
      int l = j = i2 - 1;
      char[] achar = achar1;
      int k = l1;
      j1 = l;
      int i = k1;

      while (j1 >= 0) {
         k1 = j;
         int i1 = s.charAt(j);
         j--;
         achar[k1] = (char)(i1 ^ i);
         if (j < 0) {
            break;
         }

         i1 = j--;
         achar[i1] = (char)(s.charAt(i1) ^ k);
         j1 = j;
      }

      return new String(achar);
   }

   public void spr_u253D__u2526_/* $VF was: spr┽┦ */(int i) {
      this.spr_u2031_.spr_u222B__u2514_/* $VF was: spr∫└ */(i, this.spr_u203C_);
      this.spr_u203C_ = new sprwvn();
   }

   public sprrpp spr_u252D__u251E_/* $VF was: spr┭┞ */() {
      return this.spr_u2031_;
   }

   public sprzgp(byte[] abyte) {
      this.spr_u201D_ = abyte;
   }

   public byte spr_u2501__u00A9_/* $VF was: spr━© */() {
      if (this.spr_u2026_ >= this.spr_u201D_.length) {
         throw new IllegalStateException(spriln.spr_u2156__u201C_/* $VF was: spr⅖“ */("9y\u0006v\u001c~\u001473Q674^3CPs\u0011c\u00119"));
      } else {
         return this.spr_u201D_[this.spr_u2026_++];
      }
   }

   public void spr_u2543__u251E_/* $VF was: spr╃┞ */(double d0) {
      sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(this.spr_u203C_, d0);
   }
}
