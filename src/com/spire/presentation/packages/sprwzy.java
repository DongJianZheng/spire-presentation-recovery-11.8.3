package com.spire.presentation.packages;

public class sprwzy extends sprqwq {
   public static String spr_u201D_ = "Relationship";
   private static char[] spr_u2031_;

   public String spr_u258F__u258F_/* $VF was: spr▏▏ */() {
      return this.spr_u251B__u253B_/* $VF was: spr┛┻ */("Type");
   }

   public String spr_u215E__u258F_/* $VF was: spr⅞▏ */() {
      String a;
      if ((a = this.spr_u2504__u21C7_/* $VF was: spr┄⇇ */()).length() != 0 && a.charAt(0) != '/' && a.indexOf("://") <= 0) {
         String[] astring = sprraia.spr_u257C__u222B__uFEFF__u2014_/* $VF was: spr╼∫﻿— */(((spreuy)this.spr_u25D0__u253A_/* $VF was: spr◐┺ */()).spr_u2031_ + '/' + a, spr_u2031_);

         int ax;
         for (int j1 = ax = 0; j1 < astring.length; j1 = ++ax) {
            if (sprnmy.spr_u2156__u201C_/* $VF was: spr⅖“ */("A\u000f").equals(astring[ax])) {
               astring[ax] = null;
               int axx;
               j1 = axx = ax - 1;

               while (j1 > 0 && astring[axx] == null) {
                  j1 = --axx;
               }

               astring[axx] = null;
            }
         }

         a = "";
         String[] astring1 = astring;
         int l = astring.length;

         int axx;
         for (int i1 = axx = 0; i1 < l; i1 = ++axx) {
            String axxx;
            if ((axxx = astring1[axx]) != null && axxx.length() > 0) {
               a = sprraia.spr_u2519__u222B__uFEFF__u2014_/* $VF was: spr┙∫﻿— */(a, "/" + axxx);
            }
         }

         return a;
      } else {
         return a;
      }
   }

   public String spr_u2583_/* $VF was: spr▃ */() {
      String a;
      int ax;
      return (ax = (a = this.spr_u258F__u258F_/* $VF was: spr▏▏ */()).lastIndexOf(47)) < 0 ? a : a.substring(ax + 1, ax + 1 + (a.length() - ax - 1));
   }

   static {
      char[] achar = new char[1];
      boolean flag = true;
      achar[0] = '/';
      spr_u2031_ = achar;
   }

   public String spr_u2539__u2018_/* $VF was: spr┹‘ */() {
      return this.spr_u251B__u253B_/* $VF was: spr┛┻ */("Id");
   }

   public String spr_u2504__u21C7_/* $VF was: spr┄⇇ */() {
      return this.spr_u251B__u253B_/* $VF was: spr┛┻ */("Target");
   }

   public sprwzy(String s, String s1, String s2, sprywq sprywq) {
      super(s, s1, s2, sprywq);
   }
}
