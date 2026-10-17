package com.spire.presentation.packages;

import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;

public class sprhql {
   private static final int spr_u203C_ = 32768;
   public InputStream spr_u201D_;
   private final sprlem spr_u2031_;

   public sprhql(sprlem sprlem, InputStream inputstream, int i) {
      this.spr_u2031_ = sprlem;
      this.spr_u201D_ = new sprktl(new BufferedInputStream(inputstream, i));
   }

   public void spr_u252E__u21A1_/* $VF was: spr┮↡ */() throws IOException {
      sprkqe.spr_u252D__u201D_/* $VF was: spr┭” */(this.spr_u201D_);
      this.spr_u201D_.close();
   }

   public sprhql(sprlem sprlem) {
      this.spr_u2031_ = sprlem;
   }

   public sprlem spr_u322C__u20DD__uFEFF__u2014_/* $VF was: spr㈬⃝﻿— */() {
      return this.spr_u2031_;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int i1 = 4 << 3 ^ 2 ^ 5;
      int j1 = 4 << 3;
      int l1 = s.length();
      char[] achar1 = new char[l1];
      boolean flag = true;
      int j;
      int k1 = j = l1 - 1;
      char[] achar = achar1;
      byte b0 = 5;
      int k = k1;
      int i = i1;

      while (k >= 0) {
         j1 = j;
         int l = s.charAt(j);
         j--;
         achar[j1] = (char)(l ^ i);
         if (j < 0) {
            break;
         }

         l = j--;
         achar[l] = (char)(s.charAt(l) ^ b0);
         k = j;
      }

      return new String(achar);
   }

   public sprhql(String s, InputStream inputstream) {
      this(new sprlem(s), inputstream, 32768);
   }

   public sprhql(String s, InputStream inputstream, int i) {
      this(new sprlem(s), inputstream, i);
   }

   public sprhql(InputStream inputstream) {
      this(sprdl.spr_u224C_.spr_u2539__u2018_/* $VF was: spr┹‘ */(), inputstream, 32768);
   }

   public sprhql(sprlem sprlem, InputStream inputstream) {
      this(sprlem, inputstream, 32768);
   }

   public InputStream spr_u232D__u21A0_/* $VF was: spr⌭↠ */() {
      return this.spr_u201D_;
   }
}
