package com.spire.presentation.packages;

import java.util.Enumeration;
import java.util.Vector;

public class sprahe {
   private static void spr_u215A__u21A0_/* $VF was: spr⅚↠ */(Vector values, Enumeration enumeration) {
      while (enumeration.hasMoreElements()) {
         values.addElement(enumeration.nextElement());
      }
   }

   public static sprtzd spr_u215B__u2031_/* $VF was: spr⅛‱ */(String s) {
      sprtzd sprtzd;
      if ((sprtzd = sprpie.spr_u215B__u2031_/* $VF was: spr⅛‱ */(s)) == null) {
         sprtzd = sprsie.spr_u215B__u2031_/* $VF was: spr⅛‱ */(s);
      }

      if (sprtzd == null) {
         sprtzd = sprcfe.spr_u215B__u2031_/* $VF was: spr⅛‱ */(s);
      }

      if (sprtzd == null) {
         sprtzd = sprnae.spr_u215B__u2031_/* $VF was: spr⅛‱ */(s);
      }

      return sprtzd;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 5 << 4 ^ 5 << 1;
      int l1 = (2 ^ 5) << 3;
      int i2 = 5 << 4 ^ 3 << 2 ^ 3;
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

   public static Enumeration spr_u2542__u2019_/* $VF was: spr╂’ */() {
      Vector vector = new Vector();
      spr_u215A__u21A0_/* $VF was: spr⅚↠ */(vector, sprpie.spr_u2542__u2019_/* $VF was: spr╂’ */());
      spr_u215A__u21A0_/* $VF was: spr⅚↠ */(vector, sprsie.spr_u2542__u2019_/* $VF was: spr╂’ */());
      spr_u215A__u21A0_/* $VF was: spr⅚↠ */(vector, sprnae.spr_u2542__u2019_/* $VF was: spr╂’ */());
      spr_u215A__u21A0_/* $VF was: spr⅚↠ */(vector, sprcfe.spr_u2542__u2019_/* $VF was: spr╂’ */());
      return vector.elements();
   }

   public static sprfpd spr_u2507__u06E9_/* $VF was: spr┇۩ */(String s) {
      sprfpd sprfpd;
      if ((sprfpd = sprpie.spr_u2507__u06E9_/* $VF was: spr┇۩ */(s)) == null) {
         sprfpd = sprsie.spr_u2507__u06E9_/* $VF was: spr┇۩ */(s);
      }

      if (sprfpd == null) {
         sprfpd = sprcfe.spr_u2507__u06E9_/* $VF was: spr┇۩ */(s);
      }

      if (sprfpd == null) {
         sprfpd = sprnae.spr_u2507__u06E9_/* $VF was: spr┇۩ */(s);
      }

      return sprfpd;
   }

   public static sprfpd spr_u2046__u06E9_/* $VF was: spr⁆۩ */(sprtzd sprtzd) {
      sprfpd sprfpd;
      if ((sprfpd = sprpie.spr_u2046__u06E9_/* $VF was: spr⁆۩ */(sprtzd)) == null) {
         sprfpd = sprsie.spr_u2046__u06E9_/* $VF was: spr⁆۩ */(sprtzd);
      }

      if (sprfpd == null) {
         sprfpd = sprcfe.spr_u2046__u06E9_/* $VF was: spr⁆۩ */(sprtzd);
      }

      return sprfpd;
   }
}
