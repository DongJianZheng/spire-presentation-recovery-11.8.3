package com.spire.presentation.packages;

@sprtea
public class sprwgo {
   private int spr_u201C_;
   private int spr_u2018_;
   private boolean spr_u2020_;
   private sprfgja spr_u2026_;
   private long spr_u203C_;
   private long spr_u201D_;
   private long spr_u2031_;

   public void spr_u2543__u250F_/* $VF was: spr╃┏ */() {
      if (this.spr_u2020_) {
         this.spr_u2020_ = false;
         long i;
         int j = (int)((i = this.spr_u2026_.spr_u251A__u250B_/* $VF was: spr┚┋ */().spr_u25A6_/* $VF was: spr▦ */()) - this.spr_u203C_);
         this.spr_u2026_.spr_u251A__u250B_/* $VF was: spr┚┋ */().spr_u25CF__u2501_/* $VF was: spr●━ */(this.spr_u203C_ + 4L);
         this.spr_u2026_.spr_u2536__u2517_/* $VF was: spr┶┗ */(j);
         if (this.spr_u2018_ == 70) {
            this.spr_u2026_.spr_u2536__u2517_/* $VF was: spr┶┗ */(j - 12);
         }

         this.spr_u2026_.spr_u251A__u250B_/* $VF was: spr┚┋ */().spr_u25CF__u2501_/* $VF was: spr●━ */(i);
      }
   }

   public void spr_u224C__u2513_/* $VF was: spr≌┓ */(int i) {
      if (!this.spr_u2020_) {
         this.spr_u2020_ = true;
         this.spr_u203C_ = this.spr_u2026_.spr_u251A__u250B_/* $VF was: spr┚┋ */().spr_u25A6_/* $VF was: spr▦ */();
         this.spr_u2018_ = i;
         this.spr_u201C_++;
         this.spr_u2026_.spr_u2536__u2517_/* $VF was: spr┶┗ */(i);
         this.spr_u2026_.spr_u2536__u2517_/* $VF was: spr┶┗ */(0);
      }
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 1 << 3 ^ 2;
      int k1 = 3 << 3 ^ 5;
      int l1 = s.length();
      char[] achar1 = new char[l1];
      boolean flag = true;
      int i;
      int k = i = l1 - 1;
      char[] achar = achar1;
      int j = k1;
      int i1 = k;
      byte b0 = 2;

      while (i1 >= 0) {
         j1 = i;
         int l = s.charAt(i);
         i--;
         achar[j1] = (char)(l ^ b0);
         if (i < 0) {
            break;
         }

         l = i--;
         achar[l] = (char)(s.charAt(l) ^ j);
         i1 = i;
      }

      return new String(achar);
   }

   public sprwgo(sprfgja sprfgja) {
      this.spr_u2026_ = sprfgja;
   }

   public void spr_u2046__u2513_/* $VF was: spr⁆┓ */(sprphja sprphja, float f, float f1) {
      this.spr_u201D_ = this.spr_u2026_.spr_u251A__u250B_/* $VF was: spr┚┋ */().spr_u25A6_/* $VF was: spr▦ */();
      this.spr_u224C__u2513_/* $VF was: spr≌┓ */(1);
      int i = sprnmp.spr_u215B__u2523_/* $VF was: spr⅛┣ */(sprphja.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), f);
      int j = sprnmp.spr_u215B__u2523_/* $VF was: spr⅛┣ */(sprphja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */(), f1);
      int k = i - 1;
      int l = j - 1;
      int i1 = sprdfo.spr_u203C_.spr_u222B__u00AC_/* $VF was: spr∫¬ */();
      int j1 = sprdfo.spr_u203C_.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */();
      int k1 = (int)sprnmp.spr_u215D__u2523_/* $VF was: spr⅝┣ */(i1, f);
      int l1 = (int)sprnmp.spr_u215D__u2523_/* $VF was: spr⅝┣ */(j1, f1);
      double d0 = (double)i1 / k1;
      double d1 = (double)j1 / l1;
      double d2 = k * 100.0 / d0;
      double d3 = l * 100.0 / d1;
      this.spr_u2026_.spr_u2536__u2517_/* $VF was: spr┶┗ */(0);
      this.spr_u2026_.spr_u2536__u2517_/* $VF was: spr┶┗ */(0);
      this.spr_u2026_.spr_u2536__u2517_/* $VF was: spr┶┗ */(i);
      this.spr_u2026_.spr_u2536__u2517_/* $VF was: spr┶┗ */(j);
      this.spr_u2026_.spr_u2536__u2517_/* $VF was: spr┶┗ */(0);
      this.spr_u2026_.spr_u2536__u2517_/* $VF was: spr┶┗ */(0);
      this.spr_u2026_.spr_u2536__u2517_/* $VF was: spr┶┗ */((int)d2);
      this.spr_u2026_.spr_u2536__u2517_/* $VF was: spr┶┗ */((int)d3);
      this.spr_u2026_.spr_u2536__u2517_/* $VF was: spr┶┗ */(1179469088);
      this.spr_u2026_.spr_u2536__u2517_/* $VF was: spr┶┗ */(65536);
      this.spr_u2031_ = this.spr_u2026_.spr_u251A__u250B_/* $VF was: spr┚┋ */().spr_u25A6_/* $VF was: spr▦ */();
      this.spr_u2026_.spr_u2536__u2517_/* $VF was: spr┶┗ */(0);
      this.spr_u2026_.spr_u2536__u2517_/* $VF was: spr┶┗ */(0);
      this.spr_u2026_.spr_u2536__u2517_/* $VF was: spr┶┗ */(1);
      this.spr_u2026_.spr_u2536__u2517_/* $VF was: spr┶┗ */(0);
      this.spr_u2026_.spr_u2536__u2517_/* $VF was: spr┶┗ */(0);
      this.spr_u2026_.spr_u2536__u2517_/* $VF was: spr┶┗ */(0);
      this.spr_u2026_.spr_u2536__u2517_/* $VF was: spr┶┗ */(i1);
      this.spr_u2026_.spr_u2536__u2517_/* $VF was: spr┶┗ */(j1);
      this.spr_u2026_.spr_u2536__u2517_/* $VF was: spr┶┗ */(k1);
      this.spr_u2026_.spr_u2536__u2517_/* $VF was: spr┶┗ */(l1);
      this.spr_u2026_.spr_u2536__u2517_/* $VF was: spr┶┗ */(0);
      this.spr_u2026_.spr_u2536__u2517_/* $VF was: spr┶┗ */(0);
      this.spr_u2026_.spr_u2536__u2517_/* $VF was: spr┶┗ */(0);
      this.spr_u2026_.spr_u2536__u2517_/* $VF was: spr┶┗ */((int)sprnmp.spr_u2109__u2523_/* $VF was: spr℉┣ */(sprdfo.spr_u203C_.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), f));
      this.spr_u2026_.spr_u2536__u2517_/* $VF was: spr┶┗ */((int)sprnmp.spr_u2109__u2523_/* $VF was: spr℉┣ */(sprdfo.spr_u203C_.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */(), f1));
      this.spr_u2543__u250F_/* $VF was: spr╃┏ */();
   }

   public void spr_u2020__u2513_/* $VF was: spr†┓ */() {
      this.spr_u224C__u2513_/* $VF was: spr≌┓ */(14);
      this.spr_u2026_.spr_u2536__u2517_/* $VF was: spr┶┗ */(0);
      this.spr_u2026_.spr_u2536__u2517_/* $VF was: spr┶┗ */(16);
      this.spr_u2026_.spr_u2536__u2517_/* $VF was: spr┶┗ */(20);
      this.spr_u2543__u250F_/* $VF was: spr╃┏ */();
      long i = this.spr_u2026_.spr_u251A__u250B_/* $VF was: spr┚┋ */().spr_u25A6_/* $VF was: spr▦ */();
      this.spr_u2026_.spr_u251A__u250B_/* $VF was: spr┚┋ */().spr_u25CF__u2501_/* $VF was: spr●━ */(this.spr_u2031_);
      this.spr_u2026_.spr_u2121__u251A_/* $VF was: spr℡┚ */(i - this.spr_u201D_);
      this.spr_u2026_.spr_u2536__u2517_/* $VF was: spr┶┗ */(this.spr_u201C_);
      this.spr_u2026_.spr_u251A__u250B_/* $VF was: spr┚┋ */().spr_u25CF__u2501_/* $VF was: spr●━ */(i);
   }

   public sprfgja spr_u2018__u00A9_/* $VF was: spr‘© */() {
      return this.spr_u2026_;
   }

   public void spr_u25A2__u2513_/* $VF was: spr▢┓ */() {
      this.spr_u224C__u2513_/* $VF was: spr≌┓ */(70);
      this.spr_u2026_.spr_u2536__u2517_/* $VF was: spr┶┗ */(0);
      this.spr_u2026_.spr_u2536__u2517_/* $VF was: spr┶┗ */(726027589);
   }
}
