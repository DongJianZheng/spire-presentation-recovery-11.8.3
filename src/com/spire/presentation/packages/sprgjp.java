package com.spire.presentation.packages;

@sprtea
public class sprgjp {
   private static boolean spr_u201D_ = false;
   private static int spr_u2031_;

   public static void spr_u2504_/* $VF was: spr┄ */() {
      spr_u2031_ = 0;
   }

   public static sprlzia spr_u2593__u2520_/* $VF was: spr▓┠ */(Object... aobject) {
      if (!spr_u201D_) {
         return sprlzia.spr_u25A8__u2326__uFEFF__u2014_/* $VF was: spr▨⌦﻿— */();
      }

      if (aobject.length == 0) {
         Object[] aobject2 = new Object[1];
         boolean flag1 = true;
         aobject2[0] = spr_u2031_++;
         aobject = aobject2;
      }

      byte[] abyte1 = new byte[16];
      boolean flag = true;
      byte[] abyte = abyte1;
      int i = 0;
      Object[] aobject1 = aobject;
      int j = aobject.length;

      int k;
      for (int i1 = k = 0; i1 < j; i1 = k) {
         int j1 = spr_u2546__u2528_/* $VF was: spr╆┨ */(aobject1[k]) ^ sprtzja.spr_u2538__u2447__uFEFF__u2014_/* $VF was: spr┸⑇﻿— */(abyte, i);
         int l = i + 4;
         sprkpp.spr_u252B__u252B_/* $VF was: spr┫┫ */(j1, abyte, i);
         k++;
         i = l % 16;
      }

      return new sprlzia(abyte);
   }

   public static void spr_u215E__u2520_/* $VF was: spr⅞┠ */() {
      spr_u201D_ = true;
      spr_u2504_/* $VF was: spr┄ */();
   }

   public static byte[] spr_u2156__u2528_/* $VF was: spr⅖┨ */(int i) {
      sprkw sprkw = sprkgp.spr_u251C__u2528_/* $VF was: spr├┨ */(3);
      byte[] abyte1 = new byte[12];
      boolean flag = true;
      byte[] abyte = abyte1;
      sprkw.spr_u2120_/* $VF was: spr℠ */(abyte);
      return abyte;
   }


    private static  int spr_u2546__u2528_(Object arg0) {
        if (arg0 instanceof byte[]) {
            byte[] byArray = (byte[])arg0;
            arg0 = sprkpp.spr_u251B__u252B_(byArray, 0, sprrgga.spr_u2023__u2042__uFEFF__u2014_(256, byArray.length));
        }
        if (arg0 instanceof String) {
            return sprsfp.spr_u3020__u2520_((String)arg0);
        }
        if (arg0 instanceof Integer) {
            return (Integer)arg0;
        }
        if (arg0 instanceof sprjeq) {
            return (Integer)arg0;
        }
        throw new UnsupportedOperationException(sprpwp.spr_u2156__u201C_("\u001bH?To^)\u0011 S%T,EoX<\u0011!^;\u0011<D?A C;T+\u001f"));
    }
}
