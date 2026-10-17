package com.spire.presentation.packages;

import java.io.OutputStream;

public abstract class sprnnca {
   private OutputStream spr_u2031_;

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void spr_u250C__u2157_/* $VF was: spr┌⅗ */() {
      sprpdja sprpdja = new sprpdja();

      try {
         this.spr_uFE34__u00AC_/* $VF was: spr︴¬ */(sprpdja);
         sprqlca.spr_u2159__u2157_/* $VF was: spr⅙⅗ */(sprpdja, this.spr_u2031_);
      } catch (Throwable throwable) {
         sprpdja.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
         this.spr_u2031_ = null;
         throw throwable;
      }

      sprpdja.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
      this.spr_u2031_ = null;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 2 << 3 ^ 3 ^ 5;
      int l1 = (2 ^ 5) << 3;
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

   public abstract void spr_uFE34__u00AC_/* $VF was: spr︴¬ */(spreen spreen);

   public sprnnca(OutputStream outputstream) {
      this.spr_u2031_ = outputstream;
   }
}
