package com.spire.presentation.packages;

import java.io.StringReader;
import java.lang.reflect.Type;
import java.text.DateFormat;
import java.util.Date;

public class sprrzp {
   private boolean spr_u2026_ = false;
   private sprocq spr_u203C_ = new sprocq();
   private sprxdq spr_u201D_;
   private sprxhq spr_u2031_ = new sprxhq();

   public sprrzp spr_u252B__u2530_/* $VF was: spr┫┰ */(DateFormat dateformat) {
      this.spr_u203C_.spr_u2502__u2530_/* $VF was: spr│┰ */(dateformat);
      return this;
   }

   public sprrzp spr_u2122__u2531_/* $VF was: spr™┱ */(DateFormat dateformat) {
      this.spr_u2031_.spr_u2502__u2530_/* $VF was: spr│┰ */(dateformat);
      return this;
   }

   public sprrzp spr_u250F__u2530_/* $VF was: spr┏┰ */(boolean i) {
      this.spr_u2026_ = (boolean)i;
      return this;
   }

   public String spr_uFEFF__u2014__u2122_/* $VF was: spr﻿—™ */(Object object) {
      return this.spr_u201D_.spr_u2550__u2532_/* $VF was: spr═┲ */(object);
   }

   public sprxdq spr_u25A5__u2531_/* $VF was: spr▥┱ */() {
      return this.spr_u201D_;
   }

   public sprrzp() {
      this.spr_u201D_ = new sprbcq()
         .spr_u250D__u2530_/* $VF was: spr┍┰ */(Date.class, this.spr_u203C_)
         .spr_u250D__u2530_/* $VF was: spr┍┰ */(java.sql.Date.class, this.spr_u2031_)
         .spr_u250D__u2530_/* $VF was: spr┍┰ */(byte[].class, new sprcyp(this))
         .spr_u2447__u203B_/* $VF was: spr⑇※ */();
   }

   public <T> T spr_u2504__u2531_/* $VF was: spr┄┱ */(String s, Type type) {
      try {
         if (this.spr_u2026_) {
            sprndq sprndq = new sprndq(new StringReader(s));
            sprndq.spr_u2102__u2533_/* $VF was: sprℂ┳ */(true);
            return this.spr_u201D_.spr_u252D__u2530_/* $VF was: spr┭┰ */(sprndq, type);
         } else {
            return this.spr_u201D_.spr_u253C__u2530_/* $VF was: spr┼┰ */(s, type);
         }
      } catch (sprziq sprziq) {
         if (type.equals(String.class)) {
            return (T)s;
         } else {
            throw sprziq;
         }
      }
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = (3 ^ 5) << 3 ^ 4;
      int l1 = 1 << 3;
      int i2 = 4 << 3 ^ 5;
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

   public sprrzp spr_u258A__u2531_/* $VF was: spr▊┱ */(sprxdq sprxdq) {
      this.spr_u201D_ = sprxdq;
      return this;
   }
}
