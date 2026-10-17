package com.spire.presentation.packages;

public class sprkzea {
   public byte spr_u201D_;
   public int[] spr_u2031_;

   public byte spr_u2501__u00B6__uFEFF__u2014_/* $VF was: spr━¶﻿— */() {
      return (byte)(this.spr_u201D_ & 0xFF & 15);
   }

   public static sprkzea spr_u2554__u00B6__uFEFF__u2014_/* $VF was: spr╔¶﻿— */(byte i, byte[] abyte, int j, boolean k) {
      sprkzea sprkzea = new sprkzea();
      int j1 = 0;
      sprkzea.spr_u2544__u00A7__uFEFF__u2014_/* $VF was: spr╄§﻿— */((byte)i);
      sprkzea.spr_u2440__u00A7__uFEFF__u2014_/* $VF was: spr⑀§﻿— */((byte)0);

      for (int l = 0; j1 < sprnafa.spr_u2031_; j1 = l) {
         int i1;
         if ((i1 = ((abyte[l] & 255) * j + 50) / 100) <= 0) {
            i1 = 1;
         }

         if (i1 > 32767) {
            i1 = 32767;
         }

         if (k && i1 > 255) {
            i1 = 255;
         }

         int k1 = l;
         int l1 = i1 & 65535;
         l++;
         sprkzea.spr_u2031_[k1] = l1;
      }

      return sprkzea;
   }

   public sprkzea() {
      int[] aint = new int[sprnafa.spr_u2031_];
      boolean flag = true;
      this.spr_u2031_ = aint;
   }

   public void spr_u2440__u00A7__uFEFF__u2014_/* $VF was: spr⑀§﻿— */(byte i) {
      this.spr_u201D_ = (byte)(this.spr_u201D_ & 0xFF | (i & 0xFF) << 4);
   }

   public static void spr_u244A__u00B6__uFEFF__u2014_/* $VF was: spr⑊¶﻿— */(sprvffa sprvffa, sprkzea[] asprkzea) {
      sprvffa.spr_u00AE__u2503_/* $VF was: spr®┃ */((byte)-1);
      sprvffa.spr_u00AE__u2503_/* $VF was: spr®┃ */((byte)-37);
      int i = 2;
      sprkzea[] asprkzea1 = asprkzea;
      int j = asprkzea.length;

      int k;
      for (int j1 = k = 0; j1 < j; j1 = k) {
         sprkzea sprkzeax = asprkzea1[k];
         j1 = 65 + sprnafa.spr_u2031_ * (sprkzeax.spr_u233B__u00AE__uFEFF__u2014_/* $VF was: spr⌻®﻿— */() & 255) + (i & 65535);
         k++;
         i = j1 & 65535;
      }

      sprvffa.spr_u2022__u00AE_/* $VF was: spr•® */(i);
      asprkzea1 = asprkzea;
      j = asprkzea.length;

      for (int i1 = k = 0; i1 < j; i1 = ++k) {
         sprkzea sprkzea = asprkzea1[k];
         i1 = 0;
         sprvffa.spr_u00AE__u2503_/* $VF was: spr®┃ */(sprkzea.spr_u201D_);

         for (int l = 0; i1 < sprnafa.spr_u2031_; i1 = ++l) {
            if ((sprkzea.spr_u233B__u00AE__uFEFF__u2014_/* $VF was: spr⌻®﻿— */() & 255) == 0) {
               sprvffa.spr_u00AE__u2503_/* $VF was: spr®┃ */((byte)(sprkzea.spr_u2031_[spriffa.spr_u201D_[l]] & 0xFF));
            } else {
               sprvffa.spr_u2022__u00AE_/* $VF was: spr•® */(sprkzea.spr_u2031_[spriffa.spr_u201D_[l]]);
            }
         }
      }
   }

   public byte spr_u233B__u00AE__uFEFF__u2014_/* $VF was: spr⌻®﻿— */() {
      return (byte)((this.spr_u201D_ & 255) >> 4);
   }

   public void spr_u2544__u00A7__uFEFF__u2014_/* $VF was: spr╄§﻿— */(byte i) {
      this.spr_u201D_ = (byte)(this.spr_u201D_ & 0xFF & 360 | i & 0xFF);
   }

   public static sprkzea[] spr_u2590__u00A7__uFEFF__u2014_/* $VF was: spr▐§﻿— */(spregfa spregfa) {
      sprvrx sprvrx = new sprvrx();
      int i = 0;
      int[] aint4 = new int[1];
      int l1 = 1;
      aint4[0] = i;
      int[] aint = aint4;
      spregfa.spr_u2440__u00B6__uFEFF__u2014_/* $VF was: spr⑀¶﻿— */(aint);
      i = aint[0];
      int j = 2;

      for (int i1 = j; i1 < i; i1 = j) {
         sprkzea sprkzea = new sprkzea();
         byte b0 = 0;
         aint4 = new int[1];
         l1 = 1;
         aint4[0] = b0;
         int[] aint1 = aint4;
         spregfa.spr_u2520__u00A7__uFEFF__u2014_/* $VF was: spr┠§﻿— */(aint1);
         l1 = aint1[0];
         int i2 = aint1[0];
         j++;
         sprkzea.spr_u201D_ = (byte)l1;
         int k = 0;

         for (int j1 = k; j1 < sprnafa.spr_u2031_; j1 = k) {
            int l = 0;
            sprkzea sprkzeax;
            if ((sprkzea.spr_u233B__u00AE__uFEFF__u2014_/* $VF was: spr⌻®﻿— */() & 255) == 0) {
               aint4 = new int[1];
               boolean flag = true;
               aint4[0] = l;
               int[] aint2 = aint4;
               sprkzeax = sprkzea;
               spregfa.spr_u2520__u00A7__uFEFF__u2014_/* $VF was: spr┠§﻿— */(aint2);
               j++;
               l = aint2[0];
            } else {
               aint4 = new int[1];
               boolean flag1 = true;
               aint4[0] = l;
               int[] aint3 = aint4;
               sprkzeax = sprkzea;
               spregfa.spr_u2440__u00B6__uFEFF__u2014_/* $VF was: spr⑀¶﻿— */(aint3);
               j += 2;
               l = aint3[0];
            }

            int k1 = spriffa.spr_u201D_[k];
            l1 = l & 65535;
            k++;
            sprkzeax.spr_u2031_[k1] = l1;
         }

         sprvrx.spr_u3028__u00AC_/* $VF was: spr〨¬ */(sprkzea);
      }

      sprkzea[] asprkzea = new sprkzea[0];
      boolean flag2 = true;
      return (com.spire.presentation.packages.sprkzea[])sprvrx.toArray(asprkzea);
   }
}
