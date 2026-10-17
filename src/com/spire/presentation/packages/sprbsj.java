package com.spire.presentation.packages;

import java.util.HashSet;
import java.util.Set;

public class sprbsj {
   private static final Set<String> spr_u2031_ = new HashSet<>();

   static {
      spr_u2031_.add("DES");
      spr_u2031_.add(sprupn.spr_u2156__u201C_/* $VF was: spr⅖“ */("0l'l0l"));
      spr_u2031_.add(sprgt.spr_u203C_.spr_u2539__u2018_/* $VF was: spr┹‘ */());
      spr_u2031_.add(sprdl.spr_u252F_.spr_u2539__u2018_/* $VF was: spr┹‘ */());
      spr_u2031_.add(sprdl.spr_u2019_.spr_u2539__u2018_/* $VF was: spr┹‘ */());
   }

   public static boolean spr_u322B__u20E1__u233E_/* $VF was: spr㈫⃡⌾ */(String s) {
      String s1 = sprkoe.spr_u2543__u201D_/* $VF was: spr╃” */(s);
      return spr_u2031_.contains(s1);
   }

   public static void spr_u2509__u2030_/* $VF was: spr┉‰ */(byte[] abyte) {
      int i;
      for (int j = i = 0; j < abyte.length; j = i) {
         byte b0 = abyte[i];
         int k = i;
         byte b1 = (byte)(b0 & 254 | (b0 >> 1 ^ b0 >> 2 ^ b0 >> 3 ^ b0 >> 4 ^ b0 >> 5 ^ b0 >> 6 ^ b0 >> 7 ^ 1) & 1);
         i++;
         abyte[k] = b1;
      }
   }
}
