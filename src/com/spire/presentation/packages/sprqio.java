package com.spire.presentation.packages;

@sprtea
public class sprqio {
   @sprtea
   public static String spr_u2539__u250F_/* $VF was: spr┹┏ */(String s, int i, int j) {
      return s.substring(i, i + (j - i));
   }

   @sprtea
   public static String spr_u2501__u2513_/* $VF was: spr━┓ */(byte[] abyte, int i, int j) {
      return sprszca.spr_u2517__u2536_/* $VF was: spr┗┶ */().spr_u252C__u215B_/* $VF was: spr┬⅛ */(abyte, i, j);
   }

   @sprtea
   public static byte[] spr_u2557__u2513_/* $VF was: spr╗┓ */(String s) {
      return spr_u2584__u250F_/* $VF was: spr▄┏ */(sprszca.spr_u2517__u2536_/* $VF was: spr┗┶ */(), s);
   }

   @sprtea
   public static String spr_u2584__u2513_/* $VF was: spr▄┓ */(byte[] abyte, int i, int j, String s) {
      return sprszca.spr_u3181__u252E_/* $VF was: sprㆁ┮ */(s).spr_u252C__u215B_/* $VF was: spr┬⅛ */(abyte, i, j);
   }

   @sprtea
   public static byte[] spr_u25A9__u250F_/* $VF was: spr▩┏ */(String s, sprszca sprszca) {
      return spr_u2584__u250F_/* $VF was: spr▄┏ */(sprszca, s);
   }

   @sprtea
   public static boolean spr_u250A__u2513_/* $VF was: spr┊┓ */(String s, String s1, int i) {
      return sprraia.spr_u2023__u222B__uFEFF__u2014_/* $VF was: spr‣∫﻿— */(s, s1, i, (short)4) == i;
   }

   @sprtea
   public static String spr_u25A7__u2513_/* $VF was: spr▧┓ */(byte[] abyte) {
      return spr_u2501__u2513_/* $VF was: spr━┓ */(abyte, 0, abyte.length);
   }

   @sprtea
   public static String[] spr_u2512__u2513_/* $VF was: spr┒┓ */(String s, String s1, boolean i) {
      String[] astring = sprruha.spr_u25A0__u21C6__uFEFF__u2014_/* $VF was: spr■⇆﻿— */(s, s1);
      int j;
      if (i && astring.length > 1) {
         for (int k = j = astring.length; k > 0; k = --j) {
            if (astring[j - 1].length() > 0) {
               if (j < astring.length) {
                  String[][] astring2 = new String[1][];
                  boolean flag = true;
                  astring2[0] = astring;
                  String[][] astring1 = astring2;
                  sprvvja.spr_u21A0__u2449__uFEFF__u2014_/* $VF was: spr↠⑉﻿— */(astring1, j);
                  return astring = astring1[0];
               }
               break;
            }
         }
      }

      return astring;
   }

   @sprtea
   public static byte[] spr_u252B__u2513_/* $VF was: spr┫┓ */(String s, String s1) {
      return spr_u2584__u250F_/* $VF was: spr▄┏ */(sprszca.spr_u3181__u252E_/* $VF was: sprㆁ┮ */(s1), s);
   }

   @sprtea
   public static String spr_u322C__u20DD__u2513_/* $VF was: spr㈬⃝┓ */(byte[] abyte, String s) {
      return spr_u2584__u2513_/* $VF was: spr▄┓ */(abyte, 0, abyte.length, s);
   }

   private static byte[] spr_u2584__u250F_(sprszca arg0, String arg1) {
      byte[] var10001 = new byte[arg0.spr_u232E__u215C_(arg1)];
      boolean var10003 = true;
      byte[] var2 = var10001;
      arg0.spr_u322B__u20E1__u215B_(arg1, 0, arg1.length(), var2, 0);
      return var2;
   }
}
