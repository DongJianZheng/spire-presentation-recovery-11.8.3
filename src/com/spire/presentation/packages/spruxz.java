package com.spire.presentation.packages;

@sprtea
public final class spruxz {
   public static String[] spr_u2031_;

   public static String spr_u2530__u25CF_/* $VF was: spr┰● */(boolean i) {
      return i ? "true" : "false";
   }

   public static boolean spr_u2582__u25D0_/* $VF was: spr▂◐ */(String s) {
      return spr_u2326__u25CF_/* $VF was: spr⌦● */(s, "true", "false");
   }

   public static void spr_u2444__u25D0_/* $VF was: spr⑄◐ */(StringBuilder stringbuilder, Object[] aobject, String s, int i, int j) {
      int k = 0;

      int a;
      for (int i1 = a = i; i1 < j; i1 = a) {
         if (k != 0) {
            sprghha.spr_u2018__u21C6__uFEFF__u2014_/* $VF was: spr‘⇆﻿— */(stringbuilder, s);
         }

         String s1 = aobject[a].toString();
         a++;
         sprghha.spr_u2018__u21C6__uFEFF__u2014_/* $VF was: spr‘⇆﻿— */(stringbuilder, s1);
         k = 1;
      }
   }

   public static boolean spr_u2326__u25CF_/* $VF was: spr⌦● */(String s, String s1, String s2) {
      if (s != null) {
         if (s.equals(s1)) {
            return true;
         }

         if (s.equals(s2)) {
            return false;
         }
      }

      throw new IllegalArgumentException(
         new StringBuilder()
            .insert(0, sprpmfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0018z>}4m7|ye,{-(;my"))
            .append(s1)
            .append(spruab.spr_u2156__u201C_/* $VF was: spr⅖“ */("Sf\u0001)"))
            .append(s2)
            .toString()
      );
   }

   public static void spr_u00A9__u25CF_/* $VF was: spr©● */(StringBuilder stringbuilder, Object[] aobject, String s) {
      spr_u2444__u25D0_/* $VF was: spr⑄◐ */(stringbuilder, aobject, s, 0, aobject.length);
   }

   public static boolean spr_u2551__u2540_/* $VF was: spr║╀ */(String s) {
      return s == null || s.length() == 0;
   }

   public static String spr_u3027__u25D0_/* $VF was: spr〧◐ */(Object[] aobject, String s, int i, int j) {
      StringBuilder stringbuilder = new StringBuilder();
      spr_u2444__u25D0_/* $VF was: spr⑄◐ */(stringbuilder, aobject, s, i, j);
      return stringbuilder.toString();
   }

   public static String spr_u2512__u25CF_/* $VF was: spr┒● */(String s) {
      return spr_u2551__u2540_/* $VF was: spr║╀ */(s) ? null : s;
   }

   public static String spr_u2158__u25D0_/* $VF was: spr⅘◐ */(boolean i) {
      return i ? sprpmfa.spr_u2156__u201C_/* $VF was: spr⅖“ */(" m*") : spruab.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001df");
   }

   public static String spr_u251F__u25CF_/* $VF was: spr┟● */(Object[] aobject, String s) {
      return spr_u3027__u25D0_/* $VF was: spr〧◐ */(aobject, s, 0, aobject.length);
   }

   public static boolean spr_u25A0__u25D0_/* $VF was: spr■◐ */(String s) {
      return spr_u2326__u25CF_/* $VF was: spr⌦● */(s, sprpmfa.spr_u2156__u201C_/* $VF was: spr⅖“ */(" m*"), spruab.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001df"));
   }

   static {
      String[] astring = new String[0];
      boolean flag = true;
      spr_u2031_ = astring;
   }

   public static String spr_u232B__u25CF_/* $VF was: spr⌫● */(String s) {
      return s != null ? s : "";
   }
}
