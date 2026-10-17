package com.spire.presentation.packages;

public class sprgdl extends spregl {
   @Override
   public void spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(boolean i, sprbj sprbj) {
      if (sprbj instanceof sprbgk) {
         sprbgk sprbgk;
         sprbj = (sprbgk = (sprbgk)sprbj).spr_u25D1_/* $VF was: spr◑ */();
      }

      sprknk sprknk = (sprknk)sprbj;
      byte[] abyte = null;
      sprtpk sprtpk;
      if (sprknk.spr_u25D1_/* $VF was: spr◑ */() instanceof sprjlk) {
         sprtpk = (sprtpk)((sprjlk)sprknk.spr_u25D1_/* $VF was: spr◑ */()).spr_u25D1_/* $VF was: spr◑ */();
         abyte = ((sprjlk)sprknk.spr_u25D1_/* $VF was: spr◑ */()).spr_u251D__uFE34_/* $VF was: spr┝︴ */();
      } else {
         sprtpk = (sprtpk)sprknk.spr_u25D1_/* $VF was: spr◑ */();
      }

      sprtpk = new sprtpk(spr_u2026__u244A_/* $VF was: spr…⑊ */(sprtpk.spr_u2447_/* $VF was: spr⑇ */(), sprknk.spr_u250A__u233E_/* $VF was: spr┊⌾ */(), abyte));
      if (abyte != null) {
         super.spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */((boolean)i, new sprknk(new sprjlk(sprtpk, abyte), sprknk.spr_u250A__u233E_/* $VF was: spr┊⌾ */()));
      } else {
         super.spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */((boolean)i, new sprknk(sprtpk, sprknk.spr_u250A__u233E_/* $VF was: spr┊⌾ */()));
      }
   }


    private static  byte[] spr_u2026__u244A_(byte[] arg0, byte[] arg1, byte[] arg2) {
        int n;
        int n2 = n = 0;
        while (n2 != 8) {
            sprfal sprfal2;
            int n3;
            int n4 = 0;
            int n5 = 0;
            int n6 = n3 = 0;
            while (n6 != 8) {
                int n7 = sprpxe.spr_u2503__u201D_(arg0, n3 * 4);
                if (sprgdl.spr_u251F__u244A_(arg1[n], n3)) {
                    n4 += n7;
                } else {
                    n5 += n7;
                }
                n6 = ++n3;
            }
            byte[] byArray = new byte[8];
            sprpxe.spr_u2581__u201D_(n4, byArray, 0);
            sprpxe.spr_u2581__u201D_(n5, byArray, 4);
            sprfal sprfal3 = sprfal2 = new sprfal(new spruml());
            sprfal3.spr_u25A8__uFEFF__u2014_(true, new sprkpk(new sprjlk(new sprtpk(arg0), arg2), byArray));
            sprfal3.spr_u2543_(arg0, 0, arg0, 0);
            sprfal2.spr_u2543_(arg0, 8, arg0, 8);
            sprfal2.spr_u2543_(arg0, 16, arg0, 16);
            sprfal2.spr_u2543_(arg0, 24, arg0, 24);
            n2 = ++n;
        }
        return arg0;
    }


    private static  boolean spr_u251F__u244A_(byte arg0, int arg1) {
        return (arg0 & 1 << arg1) != 0;
    }
}
