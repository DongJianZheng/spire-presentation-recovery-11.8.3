package com.spire.presentation.packages;

import java.io.IOException;
import java.util.Hashtable;
import java.util.Vector;

public abstract class sprtrc extends sprvvc implements sprqi {
   public short spr_uFE3B_;
   public int spr_u203B_;
   public boolean spr_u00A7_;
   public boolean spr_u2046_;
   public sprpxc spr_u2122_;
   public short[] spr_u2021_;
   public int[] spr_u2022_;
   public boolean spr_u00AE_;
   public int[] spr_u00A9_;
   public short[] spr_u2019_;
   public sprtc spr_u00B6_;
   public short spr_u201C_;
   public sprpxc spr_u2018_;
   public short[] spr_u2020_;
   public Vector spr_u2026_;
   public Hashtable spr_u203C_;
   public sprye spr_u201D_;
   public Hashtable spr_u2031_;

   @Override
   public void spr_u2102_(sprtc sprtc) {
      this.spr_u00B6_ = sprtc;
   }

   public boolean spr_u2586__uFE34_/* $VF was: spr▆︴ */() {
      return true;
   }

   public short[] spr_u2513__uFEFF__u2014_/* $VF was: spr┓﻿— */() {
      short[] ashort = new short[1];
      boolean flag = true;
      ashort[0] = 0;
      return ashort;
   }

   @Override
   public int spr_u2595_/* $VF was: spr▕ */() throws IOException {
      boolean flag = this.spr_u203C__uFE3B_/* $VF was: spr‼︻ */(this.spr_u2022_, this.spr_u2019_);
      int[] aint = this.spr_u257F_/* $VF was: spr╿ */();

      int i;
      for (int k = i = 0; k < aint.length; k = ++i) {
         int j = aint[i];
         if (sprzra.spr_u2514__u2021_/* $VF was: spr└‡ */(this.spr_u00A9_, j) && (flag || !sprrbd.spr_u25CF__u2023_/* $VF was: spr●‣ */(j)) && sprzsc.spr_u25A2__u2023_/* $VF was: spr▢‣ */(j, this.spr_u2018_)
            )
          {
            return this.spr_u203B_ = j;
         }
      }

      throw new spryad((short)40);
   }

   @Override
   public sprvyc spr_u2042__uFEFF__u2014_/* $VF was: spr⁂﻿— */() throws IOException {
      return null;
   }

   public sprpxc spr_u2120__uFE34_/* $VF was: spr℠︴ */() {
      return sprpxc.spr_u2018_;
   }

   @Override
   public void spr_u215B_/* $VF was: spr⅛ */(sprbbd sprbbd) throws IOException {
      throw new spryad((short)80);
   }

   public boolean spr_u2530__uFE3B_/* $VF was: spr┰︻ */() {
      return false;
   }

   @Override
   public sprbuc spr_u2527__uFEFF__u2014_/* $VF was: spr┧﻿— */() throws IOException {
      return new sprbuc(0L, sprzsc.spr_u2026_);
   }

   @Override
   public void spr_u2553__uFEFF__u2014_/* $VF was: spr╓﻿— */(sprpxc sprpxc) throws IOException {
      this.spr_u2122_ = sprpxc;
   }

   @Override
   public void spr_u2540__uFEFF__u2014_/* $VF was: spr╀﻿— */(int[] aint) throws IOException {
      this.spr_u00A9_ = aint;
      this.spr_u2046_ = sprrbd.spr_u201D__uFE34_/* $VF was: spr”︴ */(this.spr_u00A9_);
   }

   public abstract int[] spr_u257F_/* $VF was: spr╿ */();

   public boolean spr_u203C__uFE3B_/* $VF was: spr‼︻ */(int[] aint, short[] ashort) {
      if (aint == null) {
         return sprrbd.spr_u215A__u2023_/* $VF was: spr⅚‣ */();
      }

      int i;
      for (int k = i = 0; k < aint.length; k = ++i) {
         int j;
         if (sprnvc.spr_u244A__uFE3B_/* $VF was: spr⑊︻ */(j = aint[i]) && (!sprnvc.spr_u2589__uFE34_/* $VF was: spr▉︴ */(j) || sprrbd.spr_u3004__u2022_/* $VF was: spr〄• */(j))) {
            return true;
         }
      }

      return false;
   }

   @Override
   public void spr_u2517__uFEFF__u2014_/* $VF was: spr┗﻿— */(short[] ashort) throws IOException {
      this.spr_u2021_ = ashort;
   }

   @Override
   public sprbc spr_u2503__uFEFF__u2014_/* $VF was: spr┃﻿— */() throws IOException {
      switch (this.spr_uFE3B_) {
         case 0:
            return new sprtwc();
         default:
            throw new spryad((short)80);
      }
   }

   @Override
   public Hashtable spr_u258C_/* $VF was: spr▌ */() throws IOException {
      if (this.spr_u00AE_ && this.spr_u2586__uFE34_/* $VF was: spr▆︴ */() && sprzsc.spr_u2540__u2023_/* $VF was: spr╀‣ */(this.spr_u203B_)) {
         sprbcd.spr_u25A1__u2023_/* $VF was: spr□‣ */(this.spr_u2539__uFE3B_/* $VF was: spr┹︻ */());
      }

      if (this.spr_u201C_ >= 0) {
         sprbcd.spr_u21A1__uFE34_/* $VF was: spr↡︴ */(this.spr_u2539__uFE3B_/* $VF was: spr┹︻ */(), this.spr_u201C_);
      }

      if (this.spr_u00A7_ && this.spr_u2530__uFE3B_/* $VF was: spr┰︻ */()) {
         sprbcd.spr_u2529__u2023_/* $VF was: spr┩‣ */(this.spr_u2539__uFE3B_/* $VF was: spr┹︻ */());
      }

      if (this.spr_u2019_ != null && sprrbd.spr_u25CF__u2023_/* $VF was: spr●‣ */(this.spr_u203B_)) {
         short[] ashort = new short[3];
         boolean flag = true;
         ashort[0] = 0;
         ashort[1] = 1;
         ashort[2] = 2;
         this.spr_u2020_ = ashort;
         sprrbd.spr_u2515__u2023_/* $VF was: spr┕‣ */(this.spr_u2539__uFE3B_/* $VF was: spr┹︻ */(), this.spr_u2020_);
      }

      return this.spr_u203C_;
   }

   public sprpxc spr_u250D__uFE34_/* $VF was: spr┍︴ */() {
      return sprpxc.spr_u2026_;
   }

   public sprtrc(sprye sprye) {
      this.spr_u201D_ = sprye;
   }

   @Override
   public void spr_u258B_/* $VF was: spr▋ */(Vector vector) throws IOException {
      if (vector != null) {
         throw new spryad((short)10);
      }
   }

   public Hashtable spr_u2539__uFE3B_/* $VF was: spr┹︻ */() {
      return this.spr_u203C_ = sprbcd.spr_u25A4__u2023_/* $VF was: spr▤‣ */(this.spr_u203C_);
   }

   @Override
   public sprfrc spr_u2546_/* $VF was: spr╆ */() throws IOException {
      return null;
   }

   @Override
   public Vector spr_u257C__uFEFF__u2014_/* $VF was: spr╼﻿— */() throws IOException {
      return null;
   }

   @Override
   public short spr_u25D0_/* $VF was: spr◐ */() throws IOException {
      short[] ashort = this.spr_u2513__uFEFF__u2014_/* $VF was: spr┓﻿— */();

      int i;
      for (int j = i = 0; j < ashort.length; j = ++i) {
         if (sprzra.spr_u251D__u201D_/* $VF was: spr┝” */(this.spr_u2021_, ashort[i])) {
            return this.spr_uFE3B_ = ashort[i];
         }
      }

      throw new spryad((short)40);
   }

   @Override
   public sprpxc spr_u252D_/* $VF was: spr┭ */() throws IOException {
      if (this.spr_u2120__uFE34_/* $VF was: spr℠︴ */().spr_u2514__uFE3B_/* $VF was: spr└︻ */(this.spr_u2122_)) {
         sprpxc sprpxc = this.spr_u250D__uFE34_/* $VF was: spr┍︴ */();
         if (this.spr_u2122_.spr_u2514__uFE3B_/* $VF was: spr└︻ */(sprpxc)) {
            return this.spr_u2018_ = this.spr_u2122_;
         }

         if (this.spr_u2122_.spr_u2521__uFE3B_/* $VF was: spr┡︻ */(sprpxc)) {
            return this.spr_u2018_ = sprpxc;
         }
      }

      throw new spryad((short)70);
   }

   public sprtrc() {
      this(new sprnbd());
   }

   @Override
   public void spr_u3020_/* $VF was: spr〠 */(Hashtable hashtable) throws IOException {
      if ((this.spr_u2031_ = hashtable) != null) {
         this.spr_u00AE_ = sprbcd.spr_u3181__u2023_/* $VF was: sprㆁ‣ */(hashtable);
         this.spr_u201C_ = sprbcd.spr_u2538__u2023_/* $VF was: spr┸‣ */(hashtable);
         this.spr_u00A7_ = sprbcd.spr_u2021__uFE34_/* $VF was: spr‡︴ */(hashtable);
         this.spr_u2026_ = sprzsc.spr_u2121__u2022_/* $VF was: spr℡• */(hashtable);
         if (this.spr_u2026_ != null && !sprzsc.spr_u2444__u2023_/* $VF was: spr⑄‣ */(this.spr_u2122_)) {
            throw new spryad((short)47);
         }

         this.spr_u2022_ = sprrbd.spr_u00B6__u2023_/* $VF was: spr¶‣ */(hashtable);
         this.spr_u2019_ = sprrbd.spr_u215E__u2023_/* $VF was: spr⅞‣ */(hashtable);
      }

      if (!this.spr_u2046_ && (this.spr_u2022_ != null || this.spr_u2019_ != null)) {
         throw new spryad((short)47);
      }
   }
}
