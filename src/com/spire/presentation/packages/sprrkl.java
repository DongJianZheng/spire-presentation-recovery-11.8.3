package com.spire.presentation.packages;

import java.math.BigInteger;

public class sprrkl {
   public static int spr_u2446__u246B_/* $VF was: spr⑆⑫ */(BigInteger biginteger) {
      return spr_u2584__u246B_/* $VF was: spr▄⑫ */(biginteger.bitLength());
   }

   public static int spr_u2584__u246B_/* $VF was: spr▄⑫ */(int i) {
      if (i >= 2048) {
         if (i >= 3072) {
            if (i >= 7680) {
               return i >= 15360 ? 256 : 192;
            } else {
               return 128;
            }
         } else {
            return 112;
         }
      } else {
         return i >= 1024 ? 80 : 20;
      }
   }

   public static int spr_u2587__u244A_/* $VF was: spr▇⑊ */(sprgxh sprgxh) {
      int i;
      return (i = (sprgxh.spr_u2588_/* $VF was: spr█ */() + 1) / 2) > 256 ? 256 : i;
   }
}
