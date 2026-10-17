package com.spire.presentation.packages;

import java.io.InputStream;

public abstract class sprrica<T> {
   private InputStream spr_u2031_;

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 2 << 3 ^ 3;
      int k1 = 4 << 3 ^ 2;
      int l1 = 5 << 4 ^ 3 << 2 ^ 1;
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

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public T spr_u250C__u2157_/* $VF was: spr┌⅗ */() {
      sprpdja sprpdja = sprqlca.spr_u2153__u2157_/* $VF was: spr⅓⅗ */(this.spr_u2031_);

      Object object;
      try {
         object = this.spr_u25D1__u251F_/* $VF was: spr◑┟ */(sprpdja);
      } catch (Throwable throwable) {
         sprpdja.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
         this.spr_u2031_ = null;
         throw throwable;
      }

      sprpdja.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
      this.spr_u2031_ = null;
      return (T)object;
   }

   public abstract T spr_u25D1__u251F_/* $VF was: spr◑┟ */(spreen spreen);

   public sprrica(InputStream inputstream) {
      this.spr_u2031_ = inputstream;
   }
}
