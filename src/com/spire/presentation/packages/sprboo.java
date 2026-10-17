package com.spire.presentation.packages;

@sprtea
public class sprboo {
   private sprfgja spr_u201D_;
   private static final long spr_u2031_ = 3686797314L;

   public void spr_u00AE__u2503_/* $VF was: spr®┃ */(byte i) {
      this.spr_u201D_.spr_u00AE__u2503_/* $VF was: spr®┃ */((byte)i);
   }

   public void spr_u2542__u2513_/* $VF was: spr╂┓ */() {
      this.spr_u201D_.spr_u2121__u251A_/* $VF was: spr℡┚ */(3686797314L);
   }

   public void spr_u2440__u2513_/* $VF was: spr⑀┓ */(sprgeja sprgeja) {
      this.spr_u2585__u250D_/* $VF was: spr▅┍ */(sprgeja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */());
      this.spr_u2585__u250D_/* $VF was: spr▅┍ */(sprgeja.spr_u3181_());
      this.spr_u2585__u250D_/* $VF was: spr▅┍ */(sprgeja.spr_u222B__u00AC_/* $VF was: spr∫¬ */());
      this.spr_u2585__u250D_/* $VF was: spr▅┍ */(sprgeja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */());
   }

   public void spr_u2590__u250F_/* $VF was: spr▐┏ */(sprwbp sprwbp) {
      this.spr_u201D_.spr_u2536__u2517_/* $VF was: spr┶┗ */(sprwbp.spr_u2447__u2528_/* $VF was: spr⑇┨ */());
   }

   public sprboo(sprfgja sprfgja) {
      this.spr_u201D_ = sprfgja;
   }

   public void spr_u250D__u250D_/* $VF was: spr┍┍ */(int i) {
      this.spr_u201D_.spr_u251B__u2517_/* $VF was: spr┛┗ */(i);
   }

   public void spr_u2536__u00AE_/* $VF was: spr┶® */(int i) {
      this.spr_u201D_.spr_u2536__u2517_/* $VF was: spr┶┗ */(i);
   }

   public void spr_u2529__u2511_/* $VF was: spr┩┑ */(short i) {
      this.spr_u201D_.spr_u252E__u252E_/* $VF was: spr┮┮ */((short)i);
   }

   public void spr_u25D0__u2513_/* $VF was: spr◐┓ */(sprqgp sprqgp) {
      this.spr_u2585__u250D_/* $VF was: spr▅┍ */(sprqgp.spr_u254B__u2527_/* $VF was: spr╋┧ */());
      this.spr_u2585__u250D_/* $VF was: spr▅┍ */(sprqgp.spr_u2534__u2520_/* $VF was: spr┴┠ */());
      this.spr_u2585__u250D_/* $VF was: spr▅┍ */(sprqgp.spr_u2578__u2520_/* $VF was: spr╸┠ */());
      this.spr_u2585__u250D_/* $VF was: spr▅┍ */(sprqgp.spr_u2539__u2527_/* $VF was: spr┹┧ */());
      this.spr_u2585__u250D_/* $VF was: spr▅┍ */(sprqgp.spr_u251F__u2520_/* $VF was: spr┟┠ */());
      this.spr_u2585__u250D_/* $VF was: spr▅┍ */(sprqgp.spr_u2505__u2527_/* $VF was: spr┅┧ */());
   }

   public void spr_u2556__u250A_/* $VF was: spr╖┊ */(float[] afloat) {
      this.spr_u2536__u00AE_/* $VF was: spr┶® */(afloat.length);
      float[] afloat1 = afloat;
      int i = afloat.length;

      int j;
      for (int k = j = 0; k < i; k = j) {
         this.spr_u2585__u250D_/* $VF was: spr▅┍ */(afloat1[j++]);
      }
   }

   public void spr_u222C__u2513_/* $VF was: spr∬┓ */(sprsuja sprsuja) {
      this.spr_u2585__u250D_/* $VF was: spr▅┍ */(sprsuja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */());
      this.spr_u2585__u250D_/* $VF was: spr▅┍ */(sprsuja.spr_u3181_());
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 5 << 4 ^ 4 << 1;
      int l1 = 4 << 4 ^ (3 ^ 5) << 1;
      int i2 = (3 ^ 5) << 4 ^ (2 ^ 5) << 1;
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

   public void spr_u2550__u2513_/* $VF was: spr═┓ */(int i) {
      int j = i % 4 == 0 ? 0 : 4 - i % 4;

      int k;
      for (int l = k = 0; l < j; l = k) {
         k++;
         this.spr_u00AE__u2503_/* $VF was: spr®┃ */((byte)0);
      }
   }

   public void spr_u2551__u2444_/* $VF was: spr║⑄ */(byte[] abyte) {
      this.spr_u201D_.spr_u2551__u2444_/* $VF was: spr║⑄ */(abyte);
   }

   public void spr_u2581__u2513_/* $VF was: spr▁┓ */(byte[] abyte, int i, int j) {
      this.spr_u201D_.spr_u2581__u2513_/* $VF was: spr▁┓ */(abyte, i, j);
   }

   public void spr_u2242__u2511_/* $VF was: spr≂┑ */(long i) {
      this.spr_u201D_.spr_u2121__u251A_/* $VF was: spr℡┚ */(i);
   }

   public void spr_u2585__u250D_/* $VF was: spr▅┍ */(float f) {
      this.spr_u201D_.spr_u2585__u250D_/* $VF was: spr▅┍ */(f);
   }
}
