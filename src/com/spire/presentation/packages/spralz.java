package com.spire.presentation.packages;

public class spralz {
   public int spr_u2018_;
   public String spr_u2020_;
   public int spr_u2026_;
   public int spr_u203C_;
   public String spr_u201D_ = "viewBox";
   public int spr_u2031_;

   public void spr_u251A__u2591_/* $VF was: spr┚░ */(sprzmz sprzmz) {
      if (!"".equals(Integer.toString(this.spr_u2031_))
         && !"".equals(Integer.toString(this.spr_u2018_))
         && !"".equals(Integer.toString(this.spr_u2026_))
         && !"".equals(Integer.toString(this.spr_u203C_))) {
         String s1 = sprdbfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("tdrtterttfrttgr");
         Object[] aobject = new Object[4];
         boolean flag = true;
         aobject[0] = this.spr_u2031_;
         aobject[1] = this.spr_u2018_;
         aobject[2] = this.spr_u2026_;
         aobject[3] = this.spr_u203C_;
         String s = sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s1, aobject);
         sprzmz.spr_u252E__u253B_/* $VF was: spr┮┻ */(this.spr_u201D_, this.spr_u2020_, s);
      }
   }

   public int spr_u250E__u250A_/* $VF was: spr┎┊ */() {
      return this.spr_u2018_;
   }

   public int spr_u2580__u2509_/* $VF was: spr▀┉ */() {
      return this.spr_u2031_;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = (2 ^ 5) << 4 ^ 3 << 2 ^ 1;
      int l1 = 5 << 3 ^ 3 ^ 5;
      int i2 = 4 << 3 ^ 2;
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

   public int spr_u2518__u250A_/* $VF was: spr┘┊ */() {
      return this.spr_u203C_;
   }

   public void spr_u2512__u2591_/* $VF was: spr┒░ */(int i) {
      this.spr_u2026_ = i;
   }

   public spralz(sprzmz sprzmz) {
      this.spr_u2020_ = "urn:oasis:names:tc:opendocument:xmlns:svg-compatible:1.0";
      if (sprzmz != null) {
         this.spr_u215E__u2591_/* $VF was: spr⅞░ */(sprzmz);
      }
   }

   public spralz() {
      this.spr_u2020_ = "urn:oasis:names:tc:opendocument:xmlns:svg-compatible:1.0";
   }

   public int spr_u2109__u2513_/* $VF was: spr℉┓ */() {
      return this.spr_u2026_;
   }

   public void spr_u2122__u2592_/* $VF was: spr™▒ */(int i) {
      this.spr_u2031_ = i;
   }

   public void spr_u215E__u2591_/* $VF was: spr⅞░ */(sprzmz sprzmz) {
      if (sprzmz != null) {
         String s = sprzmz.spr_u258A__u253B_/* $VF was: spr▊┻ */(this.spr_u201D_, this.spr_u2020_, "");
         if (!"".equals(s)) {
            String[] a;
            String[] astring1 = a = sprraia.spr_u224C__u201D_/* $VF was: spr≌” */(s, ' ');
            this.spr_u2031_ = sprpkja.spr_u244A__u06E9__uFEFF__u2014_/* $VF was: spr⑊۩﻿— */(a[0]);
            this.spr_u2018_ = sprpkja.spr_u244A__u06E9__uFEFF__u2014_/* $VF was: spr⑊۩﻿— */(a[1]);
            this.spr_u2026_ = sprpkja.spr_u244A__u06E9__uFEFF__u2014_/* $VF was: spr⑊۩﻿— */(a[2]);
            this.spr_u203C_ = sprpkja.spr_u244A__u06E9__uFEFF__u2014_/* $VF was: spr⑊۩﻿— */(astring1[3]);
         }
      }
   }

   public void spr_u2524__u2591_/* $VF was: spr┤░ */(int i) {
      this.spr_u203C_ = i;
   }

   public void spr_u2030__u2592_/* $VF was: spr‰▒ */(int i) {
      this.spr_u2018_ = i;
   }
}
