package com.spire.presentation.packages;

@sprtea
public class sprfap {
   private short spr_u2026_;
   private short spr_u203C_;
   private short spr_u201D_;
   private short spr_u2031_;

   public void spr_u2122__u251D_/* $VF was: spr™┝ */(short i) {
      this.spr_u2026_ = (short)i;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = (3 ^ 5) << 3 ^ 4;
      int l1 = (2 ^ 5) << 4 ^ 2 << 1;
      int i2 = (3 ^ 5) << 3 ^ 3;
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

   public short spr_u2527__u2524_/* $VF was: spr┧┤ */() {
      return this.spr_u203C_;
   }

   public sprfap() {
   }

   public void spr_u2524__u251D_/* $VF was: spr┤┝ */(short i) {
      this.spr_u201D_ = (short)i;
   }

   public void spr_u201D__u251D_/* $VF was: spr”┝ */(short i) {
      this.spr_u2031_ = (short)i;
   }

   public short spr_u2109__u2513_/* $VF was: spr℉┓ */() {
      return this.spr_u2026_;
   }

   public void spr_u258D__u2524_/* $VF was: spr▍┤ */(short i, short j, short k, short l) {
      this.spr_u203C_ = sprrgga.spr_u00AE__u203B__uFEFF__u2014_/* $VF was: spr®※﻿— */(this.spr_u203C_, (short)i);
      this.spr_u2031_ = sprrgga.spr_u00AE__u203B__uFEFF__u2014_/* $VF was: spr®※﻿— */(this.spr_u2031_, (short)j);
      this.spr_u2026_ = sprrgga.spr_u2556__u2042__uFEFF__u2014_/* $VF was: spr╖⁂﻿— */(this.spr_u2026_, (short)k);
      this.spr_u201D_ = sprrgga.spr_u2556__u2042__uFEFF__u2014_/* $VF was: spr╖⁂﻿— */(this.spr_u201D_, (short)l);
   }

   public short spr_u250E__u2524_/* $VF was: spr┎┤ */() {
      return this.spr_u2031_;
   }

   public sprfap(int i, int j, int k, int l) {
      this((short)i, (short)j, (short)k, (short)l);
   }

   public short spr_uFEFF__u2014__u2524_/* $VF was: spr﻿—┤ */() {
      return this.spr_u201D_;
   }

   public boolean spr_u250A__u2013_/* $VF was: spr┊– */() {
      return this.spr_u203C_ == 0 && this.spr_u2031_ == 0 && this.spr_u2026_ == 0 && this.spr_u201D_ == 0;
   }

   public short spr_u2544__u251C_/* $VF was: spr╄├ */() {
      return this.spr_u2026_;
   }

   public short spr_u2518__u250A_/* $VF was: spr┘┊ */() {
      return this.spr_u2031_;
   }

   public void spr_u258C__u251D_/* $VF was: spr▌┝ */(short i) {
      this.spr_u203C_ = (short)i;
   }

   public short spr_u250E__u250A_/* $VF was: spr┎┊ */() {
      return this.spr_u201D_;
   }

   public sprfap(short i, short j, short k, short l) {
      this.spr_u203C_ = (short)i;
      this.spr_u2031_ = (short)j;
      this.spr_u2026_ = (short)k;
      this.spr_u201D_ = (short)l;
   }

   public short spr_u2580__u2509_/* $VF was: spr▀┉ */() {
      return this.spr_u203C_;
   }
}
