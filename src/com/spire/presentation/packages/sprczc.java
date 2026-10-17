package com.spire.presentation.packages;

import java.io.IOException;
import java.util.Hashtable;
import java.util.Vector;

public abstract class sprczc extends sprvvc implements sprek {
   public sprxc spr_u00B6_;
   public Vector spr_u201C_;
   public short[] spr_u2018_;
   public short spr_u2020_;
   public short[] spr_u2026_;
   public sprye spr_u203C_;
   public int[] spr_u201D_;
   public int spr_u2031_;

   @Override
   public short[] spr_u2513__uFEFF__u2014_/* $VF was: spr┓﻿— */() {
      short[] ashort = new short[1];
      boolean flag = true;
      ashort[0] = 0;
      return ashort;
   }

   @Override
   public sprpxc spr_u2593_/* $VF was: spr▓ */() {
      return sprpxc.spr_u201C_;
   }

   @Override
   public void spr_u2551__uFEFF__u2014_/* $VF was: spr║﻿— */(sprxc sprxc) {
      this.spr_u00B6_ = sprxc;
   }

   @Override
   public void spr_u203B__uFEFF__u2014_/* $VF was: spr※﻿— */(Hashtable hashtable) throws IOException {
      if (hashtable != null) {
         if (hashtable.containsKey(sprzsc.spr_u2020_)) {
            throw new spryad((short)47);
         }

         if (sprrbd.spr_u00B6__u2023_/* $VF was: spr¶‣ */(hashtable) != null) {
            throw new spryad((short)47);
         }

         this.spr_u2026_ = sprrbd.spr_u215E__u2023_/* $VF was: spr⅞‣ */(hashtable);
         if (this.spr_u2026_ != null && !sprrbd.spr_u25CF__u2023_/* $VF was: spr●‣ */(this.spr_u2031_)) {
            throw new spryad((short)47);
         }
      }
   }

   @Override
   public void spr_u232B__uFEFF__u2014_/* $VF was: spr⌫﻿— */(sprpxc sprpxc) throws IOException {
      if (!this.spr_u2120__uFE34_/* $VF was: spr℠︴ */().spr_u2514__uFE3B_/* $VF was: spr└︻ */(sprpxc)) {
         throw new spryad((short)70);
      }
   }

   @Override
   public void spr_u2536__uFEFF__u2014_/* $VF was: spr┶﻿— */(int i) {
      this.spr_u2031_ = i;
   }

   public sprpxc spr_u2120__uFE34_/* $VF was: spr℠︴ */() {
      return sprpxc.spr_u2018_;
   }

   @Override
   public sprzc spr_u2523__uFEFF__u2014_/* $VF was: spr┣﻿— */() {
      return null;
   }

   @Override
   public Hashtable spr_u2538_/* $VF was: spr┸ */() throws IOException {
      Hashtable hashtable = null;
      if (sprzsc.spr_u2444__u2023_/* $VF was: spr⑄‣ */(this.spr_u00B6_.spr_u2593_/* $VF was: spr▓ */())) {
         short[] ashort3 = new short[5];
         boolean flag1 = true;
         ashort3[0] = 6;
         ashort3[1] = 5;
         ashort3[2] = 4;
         ashort3[3] = 3;
         ashort3[4] = 2;
         short[] ashort = ashort3;
         short[] ashort1 = new short[]{1};
         int k = 0;
         this.spr_u201C_ = new Vector();

         int j;
         for (int i = 0; k < ashort.length; k = ++i) {
            for (int l = j = 0; l < ashort1.length; l = j) {
               this.spr_u201C_.addElement(new sprzuc(ashort[i], ashort1[j++]));
            }
         }

         this.spr_u201C_.addElement(new sprzuc((short)2, (short)2));
         sprzsc.spr_u252D__u2023_/* $VF was: spr┭‣ */(hashtable = sprbcd.spr_u25A4__u2023_/* $VF was: spr▤‣ */(hashtable), this.spr_u201C_);
      }

      if (sprrbd.spr_u201D__uFE34_/* $VF was: spr”︴ */(this.spr_u257F_/* $VF was: spr╿ */())) {
         int[] aint = new int[2];
         boolean flag2 = true;
         aint[0] = 23;
         aint[1] = 24;
         this.spr_u201D_ = aint;
         short[] ashort2 = new short[3];
         boolean flag = true;
         ashort2[0] = 0;
         ashort2[1] = 1;
         ashort2[2] = 2;
         this.spr_u2018_ = ashort2;
         hashtable = sprbcd.spr_u25A4__u2023_/* $VF was: spr▤‣ */(hashtable);
         sprrbd.spr_u00AE__u2023_/* $VF was: spr®‣ */(hashtable, this.spr_u201D_);
         sprrbd.spr_u2515__u2023_/* $VF was: spr┕‣ */(hashtable, this.spr_u2018_);
      }

      return hashtable;
   }

   @Override
   public sprbc spr_u2503__uFEFF__u2014_/* $VF was: spr┃﻿— */() throws IOException {
      switch (this.spr_u2020_) {
         case 0:
            return new sprtwc();
         default:
            throw new spryad((short)80);
      }
   }

   @Override
   public Vector spr_u250E__uFEFF__u2014_/* $VF was: spr┎﻿— */() throws IOException {
      return null;
   }

   public sprczc(sprye sprye) {
      this.spr_u203C_ = sprye;
   }

   @Override
   public sprpxc spr_u2542_/* $VF was: spr╂ */() {
      return this.spr_u2593_/* $VF was: spr▓ */();
   }

   @Override
   public void spr_u2557__uFEFF__u2014_/* $VF was: spr╗﻿— */(Vector vector) throws IOException {
      if (vector != null) {
         throw new spryad((short)10);
      }
   }

   @Override
   public void spr_u2154_/* $VF was: spr⅔ */(sprbuc sprbuc) throws IOException {
   }

   @Override
   public void spr_u2022__uFEFF__u2014_/* $VF was: spr•﻿— */(short i) {
      this.spr_u2020_ = (short)i;
   }

   public sprczc() {
      this(new sprnbd());
   }

   @Override
   public void spr_u25D0__uFEFF__u2014_/* $VF was: spr◐﻿— */(byte[] abyte) {
   }
}
