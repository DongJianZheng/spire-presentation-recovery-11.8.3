package com.spire.presentation.packages;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

@sprtea
public final class sprlym {
   public static final int spr_u203C_ = 2;
   public static final short spr_u201D_ = 8;
   public static final short spr_u2031_ = 2048;

   public static String spr_u2440__u2504_/* $VF was: spr⑀┄ */(short i) {
      if (8 == i) {
         return sprpoy.spr_u2156__u201C_/* $VF was: spr⅖“ */("AxhtSwft`Uses");
      } else {
         return 2048 == i ? "Unicode" : sprugg.spr_u2156__u201C_/* $VF was: spr⅖“ */("Ikwksrr%[`r`ndpUiwljo`^lhCpd{v<s}ii`2");
      }
   }

   public static Set<String> spr_u252D__u2504_/* $VF was: spr┭┄ */(short i) {
      HashSet hashset = new HashSet();
      if ((8 & i) == 8) {
         hashset.add(sprpoy.spr_u2156__u201C_/* $VF was: spr⅖“ */("AxhtSwft`Uses"));
      }

      if ((2048 & i) == 2048) {
         hashset.add("Unicode");
      }

      return hashset;
   }

   public static short[] spr_u2551__u00AC_/* $VF was: spr║¬ */() {
      short[] ashort = new short[2];
      boolean flag = true;
      ashort[0] = 8;
      ashort[1] = 2048;
      return ashort;
   }

   public static short spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(String s) {
      if (sprugg.spr_u2156__u201C_/* $VF was: spr⅖“ */("Olf`]ch`nA}q}").equals(s)) {
         return 8;
      } else if ("Unicode".equals(s)) {
         return 2048;
      } else {
         throw new IllegalArgumentException(sprpoy.spr_u2156__u201C_/* $VF was: spr⅖“ */("D|z|~e\u007f2Vw\u007fwcs}Bd`a}bwS{eT}sva1|p\u007ft<"));
      }
   }

   public static short spr_u3027__u2501_/* $VF was: spr〧━ */(Set<String> set) {
      short short1 = 0;

      Iterator iterator;
      for (Iterator iterator1 = iterator = set.iterator(); iterator1.hasNext(); iterator1 = iterator) {
         String s = (String)iterator.next();
         short1 |= spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(s);
      }

      return short1;
   }

   public static String spr_u2102__u2503_/* $VF was: sprℂ┃ */(short i) {
      if (8 == i) {
         return sprugg.spr_u2156__u201C_/* $VF was: spr⅖“ */("Olf`]ch`nA}q}");
      } else {
         return 2048 == i ? "Unicode" : sprpoy.spr_u2156__u201C_/* $VF was: spr⅖“ */("G\u007fy\u007f}f|1Ut|t`p~Agcb~atPxfW~pub2gs}gt<");
      }
   }
}
