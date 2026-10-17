package com.spire.presentation.packages;

public abstract class sprver {
   public static boolean spr_u25D1__u252D_/* $VF was: spr◑┭ */(sprver sprver, Object object) {
      return sprver != null ? !sprver.equals(object) : object != null;
   }

   @Override
   public abstract String toString();

   public static boolean spr_u257F__u252D_/* $VF was: spr╿┭ */(sprver sprver, Object object) {
      return sprver != null ? sprver.equals(object) : object == null;
   }

   @Override
   public boolean equals(Object object) {
      sprdfr sprdfr = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this, sprdfr.class);
      sprdfr sprdfrx;
      if ((sprdfrx = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(object, sprdfr.class)) != null && sprdfr != null) {
         return sprdfr.spr_u2540_/* $VF was: spr╀ */() == sprdfrx.spr_u2540_/* $VF was: spr╀ */();
      }

      sprzzq sprzzq = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this, sprzzq.class);
      sprzzq sprzzqx = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(object, sprzzq.class);
      return sprzzq != null && sprzzqx != null
         ? sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(sprzzq.spr_u2540_/* $VF was: spr╀ */(), sprzzqx.spr_u2540_/* $VF was: spr╀ */())
         : false;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 5 << 4;
      int l1 = (3 ^ 5) << 4 ^ 3 << 2 ^ 1;
      int i2 = 4 << 3 ^ 4;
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
}
