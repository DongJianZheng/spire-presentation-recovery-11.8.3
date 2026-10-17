package com.spire.presentation.packages;

public class sprprea extends sprkoea {
   private final sprvna spr_u2031_;

   @Override
   public int[] spr_u252A__u222F_/* $VF was: spr┪∯ */(byte[] abyte) {
      int[] aint1 = new int[abyte.length];
      int l = 1;
      int[] aint = aint1;

      int i;
      for (int j = i = 0; j < abyte.length; j = i) {
         int k = i;
         l = this.spr_u2031_.spr_u2554__u2018_/* $VF was: spr╔‘ */(abyte[i] & 255);
         i++;
         aint[k] = l;
      }

      return aint;
   }

   @Override
   public int[] spr_u2530__u00A7__uFEFF__u2014_/* $VF was: spr┰§﻿— */(byte[] abyte, sprofea sprofea) {
      int[] aint1 = new int[abyte.length];
      int l1 = 1;
      int[] aint = aint1;
      int i = sprofea.spr_u2587__u00A9__uFEFF__u2014_/* $VF was: spr▇©﻿— */() != 0 ? sprofea.spr_u2587__u00A9__uFEFF__u2014_/* $VF was: spr▇©﻿— */() : this.spr_u2031_.spr_u2554__u2018_/* $VF was: spr╔‘ */(0);
      int j = this.spr_u2031_.spr_u322F__u20E0__u2018_/* $VF was: spr㈯⃠‘ */();
      int k;
      switch (sprofea.spr_u2534__u00AE__uFEFF__u2014_/* $VF was: spr┴®﻿— */()) {
         case 1:
            int j1 = 0;


            for (int l = 0; j1 < abyte.length && (abyte[l] & 255) < j; j1 = l) {
               int k1 = l;
               l1 = this.spr_u2031_.spr_u2554__u2018_/* $VF was: spr╔‘ */(abyte[l] & 255);
               l++;
               aint[k1] = l1;
            }
            break;
         case 2:
            for (int i1 = k = 0; i1 < abyte.length; i1 = ++k) {
               if ((abyte[k] & 255) < j) {
                  aint[k] = this.spr_u2031_.spr_u2554__u2018_/* $VF was: spr╔‘ */(abyte[k] & 255);
               } else {
                  aint[k] = i;
               }
            }
      }

      return aint;
   }

   public sprprea(sprhba sprhba, sprvna sprvna, spruyea spruyea) {
      super(sprhba, spruyea);
      this.spr_u2031_ = sprvna;
   }
}
