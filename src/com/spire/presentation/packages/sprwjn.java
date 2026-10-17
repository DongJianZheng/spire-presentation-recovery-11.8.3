package com.spire.presentation.packages;

@sprtea
public class sprwjn {
   @sprtea
   public static String spr_u254B__u2507_/* $VF was: spr╋┇ */(float[] afloat, float f) {
      StringBuilder stringbuilder = new StringBuilder();

      int i;
      for (int j = i = 0; j < afloat.length; j = ++i) {
         sprghha.spr_u2018__u21C6__uFEFF__u2014_/* $VF was: spr‘⇆﻿— */(stringbuilder, sprebp.spr_u2501__u2529_/* $VF was: spr━┩ */(afloat[i] * f));
         if (i < afloat.length - 1) {
            sprghha.spr_u2018__u21C6__uFEFF__u2014_/* $VF was: spr‘⇆﻿— */(stringbuilder, " ");
         }
      }

      return stringbuilder.toString();
   }

   @sprtea
   public static String spr_u250C__u2507_/* $VF was: spr┌┇ */(sprqgp sprqgp) {
      return spr_u2555__u2508_/* $VF was: spr╕┈ */(sprqgp, 9);
   }

   @sprtea
   public static String spr_u2589__u2507_/* $VF was: spr▉┇ */(int i) {
      switch (i) {
         case 0:
         case 3:
         default:
            return "miter";
         case 1:

            return "bevel";
         case 2:
            return "round";
      }
   }

   @sprtea
   public static String spr_u2555__u2508_/* $VF was: spr╕┈ */(sprqgp sprqgp, int i) {
      String s = sprsfy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0018&\u00015\u001c?]<E:Y<D:Y<G:Y<F:Y<A:Y<@:\\");
      Object[] aobject = new Object[6];
      boolean flag = true;
      aobject[0] = sprebp.spr_u257E__u2528_/* $VF was: spr╾┨ */(sprqgp.spr_u254B__u2527_/* $VF was: spr╋┧ */(), i);
      aobject[1] = sprebp.spr_u257E__u2528_/* $VF was: spr╾┨ */(sprqgp.spr_u2534__u2520_/* $VF was: spr┴┠ */(), i);
      aobject[2] = sprebp.spr_u257E__u2528_/* $VF was: spr╾┨ */(sprqgp.spr_u2578__u2520_/* $VF was: spr╸┠ */(), i);
      aobject[3] = sprebp.spr_u257E__u2528_/* $VF was: spr╾┨ */(sprqgp.spr_u2539__u2527_/* $VF was: spr┹┧ */(), i);
      aobject[4] = sprebp.spr_u257E__u2528_/* $VF was: spr╾┨ */(sprqgp.spr_u251F__u2520_/* $VF was: spr┟┠ */(), i);
      aobject[5] = sprebp.spr_u257E__u2528_/* $VF was: spr╾┨ */(sprqgp.spr_u2505__u2527_/* $VF was: spr┅┧ */(), i);
      return sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s, aobject);
   }

   @sprtea
   public static String spr_u233B__u2508_/* $VF was: spr⌻┈ */(int i) {
      switch (i) {
         case 0:
         case 3:
         case 16:
         case 19:
         case 20:
         case 240:
         case 255:

            return sprjuy.spr_u2156__u201C_/* $VF was: spr⅖“ */("g*q+");
         case 1:
         case 17:
            return "square";
         case 2:
         case 18:
            return "round";
         default:
            return sprsfy.spr_u2156__u201C_/* $VF was: spr⅖“ */("%\u00003\u0001");
      }
   }

   @sprtea
   public static String spr_u2588__u2508_/* $VF was: spr█┈ */(sprwbp sprwbp) {
      String s = sprjuy.spr_u2156__u201C_/* $VF was: spr⅖“ */("|~o?'7\"~n?'7\"~m?'7\"");
      Object[] aobject = new Object[3];
      boolean flag = true;
      aobject[0] = sprwbp.spr_u2557__uFE3C_/* $VF was: spr╗︼ */();
      aobject[1] = sprwbp.spr_u2584__u2020_/* $VF was: spr▄† */();
      aobject[2] = sprwbp.spr_u2512__u00AC_/* $VF was: spr┒¬ */();
      return sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s, aobject);
   }

   @sprtea
   public static String spr_u251D__u2507_/* $VF was: spr┝┇ */(sprwbp sprwbp) {
      if (sprwbp.spr_u2026__u00A9_/* $VF was: spr…© */() != 255) {
         String s = sprsfy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0007 \u0017&]<E:Y<D:Y<G:Y<F:\\");
         Object[] aobject = new Object[4];
         boolean flag = true;
         aobject[0] = sprwbp.spr_u2557__uFE3C_/* $VF was: spr╗︼ */();
         aobject[1] = sprwbp.spr_u2584__u2020_/* $VF was: spr▄† */();
         aobject[2] = sprwbp.spr_u2512__u00AC_/* $VF was: spr┒¬ */();
         aobject[3] = sprebp.spr_u232E__u2528_/* $VF was: spr⌮┨ */(sprwbp.spr_u2026__u00A9_/* $VF was: spr…© */() / 255.0F);
         return sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s, aobject);
      } else {
         return spr_u2588__u2508_/* $VF was: spr█┈ */(sprwbp);
      }
   }

   @sprtea
   public static String spr_u322B__u20E1__u2507_/* $VF was: spr㈫⃡┇ */(sprgeja sprgeja, int i) {
      String s = sprjuy.spr_u2156__u201C_/* $VF was: spr⅖“ */("-`<qw~ox/qs~nx/qs~mx/qs~lx/qv");
      Object[] aobject = new Object[4];
      boolean flag = true;
      aobject[0] = sprebp.spr_u257E__u2528_/* $VF was: spr╾┨ */(sprgeja.spr_u250E__u250A_/* $VF was: spr┎┊ */(), i);
      aobject[1] = sprebp.spr_u257E__u2528_/* $VF was: spr╾┨ */(sprgeja.spr_u2109__u2513_/* $VF was: spr℉┓ */(), i);
      aobject[2] = sprebp.spr_u257E__u2528_/* $VF was: spr╾┨ */(sprgeja.spr_u2518__u250A_/* $VF was: spr┘┊ */(), i);
      aobject[3] = sprebp.spr_u257E__u2528_/* $VF was: spr╾┨ */(sprgeja.spr_u2580__u2509_/* $VF was: spr▀┉ */(), i);
      return sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s, aobject);
   }

   @sprtea
   public static String spr_u2582__u2507_/* $VF was: spr▂┇ */(int i) {
      return spr_u2544__u2507_/* $VF was: spr╄┇ */(i) ? "bold" : "normal";
   }

   @sprtea
   public static String spr_u2153__u2507_/* $VF was: spr⅓┇ */(int i) {
      return spr_u252F__u2507_/* $VF was: spr┯┇ */(i) ? "italic" : "normal";
   }

   private static boolean spr_u252F__u2507_(int arg0) {
      if (arg0 == 2) {
         return ((1 & 1) != 0);
      } else {
         if (arg0 != 3) {
            return ((0 & 1) != 0);
         } else {
            return ((1 & 1) != 0);
         }
      }
   }

   private static boolean spr_u2544__u2507_(int arg0) {
      if (arg0 == 1) {
         return ((1 & 1) != 0);
      } else {
         if (arg0 != 3) {
            return ((0 & 1) != 0);
         } else {
            return ((1 & 1) != 0);
         }
      }
   }
}
