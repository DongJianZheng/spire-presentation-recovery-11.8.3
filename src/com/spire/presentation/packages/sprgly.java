package com.spire.presentation.packages;

public class sprgly extends sprrys {
   public static final int spr_u2020_ = 1006;
   private long spr_u203C_;
   private static int[] spr_u201D_;
   public boolean spr_u2031_flag_ = true;

   public sprzbz spr_u258B__u258F_/* $VF was: spr▋▏ */() {
      int a;
      for (int j = a = 0; j < this.spr_u2031_.size(); j = ++a) {
         if (this.spr_u2031_.get(a) instanceof sprzbz) {
            return (sprzbz)this.spr_u2031_.get(a);
         }
      }

      return null;
   }

   @Override
   public int spr_u2339__u2543_/* $VF was: spr⌹╃ */() {
      return 1006;
   }

   public sprgly() {
      this.spr_u2026_ = 1006;
   }

   public void spr_u2515__u258F_/* $VF was: spr┕▏ */(sprusy sprusy) {
      int a;
      for (int j = a = 0; j < this.spr_u2031_.size(); j = ++a) {
         if (((sprtwr)this.spr_u2031_.get(a)).spr_u2339__u2543_/* $VF was: spr⌹╃ */() == 5000) {
            this.spr_u2031_.set(a, sprusy);
            return;
         }
      }

      this.spr_u2103__u2556_/* $VF was: spr℃╖ */(sprusy, spr_u201D_);
   }

   public void spr_u2503__u00AC_/* $VF was: spr┃¬ */(String s) {
      sprxez sprxez = null;
      int a;
      int j = a = 0;

      while (true) {
         if (j >= this.spr_u2031_.size()) {
            sprxez = sprxez;
            break;
         }

         if (this.spr_u2031_.get(a) instanceof sprxez && ((sprxez)this.spr_u2031_.get(a)).spr_u2591__u2543_/* $VF was: spr░╃ */() == 3) {
            sprxez = sprxez = (sprxez)this.spr_u2031_.get(a);
            break;
         }

         j = ++a;
      }

      if (sprxez == null || s != null && s.length() != 0) {
         if (sprxez == null) {
            this.spr_u2031_.add(this.spr_u2031_.size() - 1, new sprxez(s, (short)3));
         } else {
            sprxez.spr_u25A2__u2530_/* $VF was: spr▢┰ */(s);
         }
      } else {
         this.spr_u2031_.remove(sprxez);
      }
   }

   static {
      int[] aint = new int[28];
      boolean flag = true;
      aint[0] = 1007;
      aint[1] = Integer.MAX_VALUE;
      aint[2] = 1017;
      aint[3] = Integer.MAX_VALUE;
      aint[4] = 4057;
      aint[5] = Integer.MAX_VALUE;
      aint[6] = 1036;
      aint[7] = Integer.MAX_VALUE;
      aint[8] = 2032;
      aint[9] = Integer.MAX_VALUE;
      aint[10] = 4026;
      aint[11] = 3;
      aint[12] = 5000;
      aint[13] = Integer.MAX_VALUE;
      aint[14] = 1053;
      aint[15] = Integer.MAX_VALUE;
      aint[16] = 1038;
      aint[17] = Integer.MAX_VALUE;
      aint[18] = 1039;
      aint[19] = Integer.MAX_VALUE;
      aint[20] = 11021;
      aint[21] = Integer.MAX_VALUE;
      aint[22] = 11019;
      aint[23] = Integer.MAX_VALUE;
      aint[24] = 1053;
      aint[25] = Integer.MAX_VALUE;
      aint[26] = 14100;
      aint[27] = Integer.MAX_VALUE;
      spr_u201D_ = aint;
   }

   public sprzmy spr_u258A__u2587_/* $VF was: spr▊▇ */() {
      return (sprzmy)this.spr_u232D__u2556_/* $VF was: spr⌭╖ */(1007);
   }

   public void spr_u3180__u2542_/* $VF was: sprㆀ╂ */(long i) {
      this.spr_u203C_ = i;
   }

   public sprusy spr_u250F__u2584_/* $VF was: spr┏▄ */() {
      return (sprusy)this.spr_u232D__u2556_/* $VF was: spr⌭╖ */(5000);
   }

   public sprzvy spr_u233A__u2587_/* $VF was: spr⌺▇ */() {
      sprzvy a;
      if ((a = this.spr_u232B__u2590_/* $VF was: spr⌫▐ */()) == null) {
         int ax;
         int j = ax = 0;

         while (j < this.spr_u2031_.size() - 1 && ((sprtwr)this.spr_u2031_.get(ax)).spr_u2339__u2543_/* $VF was: spr⌹╃ */() != 1036) {
            j = ++ax;
         }

         a = new sprzvy();
         a.spr_u232C__u2544_/* $VF was: spr⌬╄ */((short)1);
         this.spr_u2031_.add(ax + 1, a);
      }

      return a;
   }

   public sprkky spr_u252F__u258F_/* $VF was: spr┯▏ */() {
      return (sprkky)this.spr_u232D__u2556_/* $VF was: spr⌭╖ */(1017);
   }

   public sprnjy spr_u250E__u2590_/* $VF was: spr┎▐ */() {
      return (sprnjy)this.spr_u232D__u2556_/* $VF was: spr⌭╖ */(1036);
   }

   public sprgly(Object object, int i, int j, int k, byte[] abyte) throws Exception {
      super(object, i, j, k, abyte);
      if (this.spr_u258A__u2587_/* $VF was: spr▊▇ */() == null) {
         throw new NullPointerException(sprkxy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u007f%E-I\bX&Ai^,O&^-\f'C=\f/C<B-\u0002"));
      }
   }

   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      int a;
      for (int j = a = 0; j < this.spr_u2031_.size(); j = ++a) {
         sprxez ax;
         if (this.spr_u2031_.get(a) instanceof sprxez && (ax = (sprxez)this.spr_u2031_.get(a)).spr_u2591__u2543_/* $VF was: spr░╃ */() == 3) {
            return ax.spr_u2327_/* $VF was: spr⌧ */();
         }
      }

      return "";
   }

   public sprzvy spr_u232B__u2590_/* $VF was: spr⌫▐ */() {
      return (sprzvy)this.spr_u232D__u2556_/* $VF was: spr⌭╖ */(2032);
   }

   public long spr_u25A1__u2541_/* $VF was: spr□╁ */() {
      return this.spr_u203C_;
   }
}
