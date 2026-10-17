package com.spire.presentation.packages;

public class springa extends sprxhga {
   private static String spr_u201D_ = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/";
   private static byte[] spr_u2031_;

   static {
      int i = spr_u201D_.length();
      byte[] abyte = new byte[123];
      byte b0 = 1;
      spr_u2031_ = abyte;

      int j;
      for (int k = j = 0; k < spr_u2031_.length; k = j) {
         spr_u2031_[j++] = -1;
      }

      for (int l = j = 0; l < i; l = j) {
         char c0 = spr_u201D_.charAt(j);
         b0 = (byte)j;
         j++;
         spr_u2031_[c0] = b0;
      }
   }

   public static boolean spr_u2023__u2031__uFEFF__u2014_/* $VF was: spr‣‱﻿— */(char i) {
      return i == 61;
   }

   @Override
   public int spr_u2539__u201C_/* $VF was: spr┹“ */() {
      return 27;
   }

   @Override
   public sprvfia spr_u2594__u21AE_/* $VF was: spr▔↮ */() {
      return spresca.spr_u258F__u2157_/* $VF was: spr▏⅗ */(byte[].class);
   }

   @Override
   public Object spr_u25A7__u2030__uFEFF__u2014_/* $VF was: spr▧‰﻿— */(String s, spruiha spruiha, sprdsa sprdsa) {
      byte[] abyte = new sprjzha().spr_u2557__u2513_/* $VF was: spr╗┓ */(s);
      return new sprnlia().spr_u222D__u2019_/* $VF was: spr∭’ */(abyte, 0, abyte.length);
   }

   @Override
   public sprdyp spr_u2158__u203C__uFEFF__u2014_/* $VF was: spr⅘‼﻿— */(String s, spruiha spruiha, sprdsa sprdsa) {
      Object object = this.spr_u25A7__u2030__uFEFF__u2014_/* $VF was: spr▧‰﻿— */(s, spruiha, sprdsa);
      return new sprutga(object instanceof String ? (String)object : null);
   }

   @Override
   public int spr_u2585__u2030__uFEFF__u2014_/* $VF was: spr▅‰﻿— */(String s) {
      int i = 0;
      int j = 0;
      int k = s.length();

      int l;
      for (int i1 = l = 0; i1 < k; i1 = ++l) {
         char c0;
         if (!sprmbka.spr_u215B__u2446__uFEFF__u2014_/* $VF was: spr⅛⑆﻿— */(c0 = s.charAt(l))) {
            if (spr_u258B__u2030__uFEFF__u2014_/* $VF was: spr▋‰﻿— */(c0)) {
               i++;
            } else {
               if (!spr_u2023__u2031__uFEFF__u2014_/* $VF was: spr‣‱﻿— */(c0)) {
                  return -1;
               }

               j++;
            }
         }
      }

      if (j > 2) {
         return -1;
      }

      if (j > 0) {
         j = 3 - j;
      }

      return i / 4 * 3 + j;
   }

   public static boolean spr_u258B__u2030__uFEFF__u2014_/* $VF was: spr▋‰﻿— */(char i) {
      return i <= 122 && spr_u2031_[i] != 255;
   }
}
