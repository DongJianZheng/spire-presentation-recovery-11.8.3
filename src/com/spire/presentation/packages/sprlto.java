package com.spire.presentation.packages;

@sprtea
public class sprlto {
   private static char[] spr_u201D_;
   private static char[] spr_u2031_;

   static {
      char[] achar = new char[10];
      boolean flag = true;
      achar[0] = 30002;
      achar[1] = 20057;
      achar[2] = 19993;
      achar[3] = 19969;
      achar[4] = 25098;
      achar[5] = 24049;
      achar[6] = 24218;
      achar[7] = '辛';
      achar[8] = 22764;
      achar[9] = 30328;
      spr_u2031_ = achar;
      achar = new char[12];
      flag = true;
      achar[0] = 23376;
      achar[1] = 19985;
      achar[2] = 23493;
      achar[3] = 21359;
      achar[4] = '辰';
      achar[5] = 24051;
      achar[6] = 21320;
      achar[7] = 26410;
      achar[8] = 30003;
      achar[9] = '酉';
      achar[10] = 25101;
      achar[11] = 20133;
      spr_u201D_ = achar;
   }

   @sprtea
   public static String spr_u2551__u2516_/* $VF was: spr║┖ */(int i) {
      return i > 0 && i < 11 ? Character.toString(spr_u2031_[i - 1]) : sprebp.spr_u2579__u2521_/* $VF was: spr╹┡ */(i);
   }

   @sprtea
   public static String spr_u2031__u251A_/* $VF was: spr‱┚ */(int i) {
      if (i < 1) {
         return sprebp.spr_u2579__u2521_/* $VF was: spr╹┡ */(i);
      }

      int j;
      if ((j = i % 60) == 0) {
         j = 60;
      }

      int k;
      if ((k = j % 10) == 0) {
         k = 10;
      }

      int l;
      if ((l = j % 12) == 0) {
         l = 12;
      }

      String s = sprckz.spr_u2156__u201C_/* $VF was: spr⅖“ */("G\\A\u0017\r\u0011");
      Object[] aobject = new Object[2];
      boolean flag = true;
      aobject[0] = spr_u2031_[k - 1];
      aobject[1] = spr_u201D_[l - 1];
      return sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s, aobject);
   }

   @sprtea
   public static String spr_u253B__u2516_/* $VF was: spr┻┖ */(int i) {
      return i > 0 && i < 13 ? Character.toString(spr_u201D_[i - 1]) : sprebp.spr_u2579__u2521_/* $VF was: spr╹┡ */(i);
   }
}
