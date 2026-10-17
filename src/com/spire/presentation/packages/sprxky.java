package com.spire.presentation.packages;

public class sprxky {
   private int spr_u2020_;
   private int spr_u2026_;
   private int spr_u203C_;
   private int spr_u201D_;
   public Object spr_u2031_;

   public int spr_u2583_/* $VF was: spr▃ */() {
      return this.spr_u2026_;
   }

   public boolean spr_u250F__u2543_/* $VF was: spr┏╃ */() {
      return this.spr_u203C_ == 15;
   }

   public void spr_u2554__u21C7_/* $VF was: spr╔⇇ */(int i) {
      this.spr_u203C_ = i;
   }

   public int spr_u2031__u2013_/* $VF was: spr‱– */() {
      return this.spr_u2020_;
   }

   public void spr_u2515__u2590_/* $VF was: spr┕▐ */(int i) {
      this.spr_u201D_ = i;
   }

   public sprxky() {
   }

   public void spr_u2440__u2590_/* $VF was: spr⑀▐ */(Object object, sprujo sprujo) throws Exception {
      int a = sprujo.spr_u232C__u2503_/* $VF was: spr⌬┃ */();
      this.spr_u203C_ = a & 15;
      this.spr_u201D_ = (a & 65520) >> 4;
      this.spr_u2026_ = (int)((a & 4294901760L) >> 16);
      this.spr_u2020_ = sprujo.spr_u232C__u2503_/* $VF was: spr⌬┃ */();
      this.spr_u2031_ = object;
   }

   public int spr_u232C__u2527_/* $VF was: spr⌬┧ */() {
      return this.spr_u201D_;
   }

   public int spr_u201D_/* $VF was: spr” */() {
      return this.spr_u203C_;
   }

   public void spr_u00A9__u251B_/* $VF was: spr©┛ */(sprfgja sprfgja) throws Exception {
      int a = 0;
      a = (a = 0 | this.spr_u203C_) | this.spr_u201D_ << 4 | this.spr_u2026_ << 16;
      sprfgja.spr_u2536__u2517_/* $VF was: spr┶┗ */(a);
      sprfgja.spr_u2536__u2517_/* $VF was: spr┶┗ */(this.spr_u2020_);
   }

   public void spr_u215B__u2505_/* $VF was: spr⅛┅ */(int i) {
      this.spr_u2020_ = i;
   }

   public void spr_u250A__u2544_/* $VF was: spr┊╄ */(boolean i) {
      this.spr_u203C_ = 15;
   }

   @Override
   public String toString() {
      String s = sprseca.spr_u2156__u201C_/* $VF was: spr⅖“ */(
         "3g>q\u0017p\u0013fZ4\"m\u0006qLoF..iZ4 q\u0004g\u001f{\u0018.\r%\u000b8V]\u0018g\u0002u\u0018w\u0013.\r&\u000b8VX\u0013z\u0011`\u001e.\r'\u000b"
      );
      Object[] aobject = new Object[4];
      boolean flag = true;
      aobject[0] = this.spr_u2026_;
      aobject[1] = this.spr_u203C_;
      aobject[2] = this.spr_u201D_;
      aobject[3] = this.spr_u2020_;
      return sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s, aobject);
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = (2 ^ 5) << 3 ^ 3 ^ 5;
      int k1 = 2 << 3 ^ 1;
      int l1 = 1 << 3 ^ 2 ^ 5;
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

   public sprxky(Object object, sprujo sprujo) throws Exception {
      this.spr_u2440__u2590_/* $VF was: spr⑀▐ */(object, sprujo);
   }

   public void spr_u2585__u06E9_/* $VF was: spr▅۩ */(int i) {
      this.spr_u2026_ = i;
   }
}
