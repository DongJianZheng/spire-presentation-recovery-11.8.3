package com.spire.presentation.packages;

public class spregfa {
   private byte spr_u00A9_;
   private int spr_u2019_;
   private byte[] spr_u00B6_;
   private int spr_u201C_;
   private byte spr_u2018_;
   private boolean spr_u2020_;
   private byte[] spr_u2026_;
   private int spr_u203C_;
   private static final int spr_u201D_ = 4096;
   private final sprvsea spr_u2031_;

   public void spr_u00AC__u2018__uFEFF__u2014_/* $VF was: spr¬‘﻿— */(int i) {
      this.spr_u201C_ = i;
   }

   public int spr_uFE3C__u00B6__uFEFF__u2014_/* $VF was: spr︼¶﻿— */() {
      return this.spr_u201C_;
   }

   public void spr_u2584__u00A7__uFEFF__u2014_/* $VF was: spr▄§﻿— */() {
      this.spr_u2031_.spr_u2155__u00AE__uFEFF__u2014_/* $VF was: spr⅕®﻿— */();
      this.spr_u2019_ = 0;
      this.spr_u203C_ = 0;
      this.spr_u2585__u2026__uFEFF__u2014_/* $VF was: spr▅…﻿— */(null, 0);
   }

   public sprvsea spr_u2514__u232C_/* $VF was: spr└⌬ */() {
      return this.spr_u2031_;
   }

   public boolean spr_u2520__u00A7__uFEFF__u2014_/* $VF was: spr┠§﻿— */(int[] aint) {
      if (!this.spr_u2339__u00B6__uFEFF__u2014_/* $VF was: spr⌹¶﻿— */()) {
         return 0 != (aint[0] = 0);
      }

      this.spr_u2019_--;
      aint[0] = this.spr_u2026_[this.spr_u203C_] & 255;
      this.spr_u203C_++;
      return true;
   }

   public void spr_u233E__u00A7__uFEFF__u2014_/* $VF was: spr⌾§﻿— */(int i) {
      if (i > 0) {
         int j = i;

         while (j > this.spr_u2019_) {
            j = i -= this.spr_u2019_;
            this.spr_u2534__u00B6__uFEFF__u2014_/* $VF was: spr┴¶﻿— */();
         }
      }

      this.spr_u203C_ += i;
      this.spr_u2019_ -= i;
   }

   public boolean spr_u2440__u00B6__uFEFF__u2014_/* $VF was: spr⑀¶﻿— */(int[] aint) {
      if (!this.spr_u2339__u00B6__uFEFF__u2014_/* $VF was: spr⌹¶﻿— */()) {
         return 0 != (aint[0] = 0);
      }

      this.spr_u2019_--;
      aint[0] = (this.spr_u2026_[this.spr_u203C_] & 255) << 8;
      this.spr_u203C_++;
      if (!this.spr_u2339__u00B6__uFEFF__u2014_/* $VF was: spr⌹¶﻿— */()) {
         return false;
      }

      this.spr_u2019_--;
      aint[0] += this.spr_u2026_[this.spr_u203C_] & 255;
      this.spr_u203C_++;
      return true;
   }

   public int spr_u2511__u00A7__uFEFF__u2014_/* $VF was: spr┑§﻿— */(byte[] abyte, int i) {
      int j = i;
      if (i > this.spr_u2019_) {
         j = this.spr_u2019_;
      }

      System.arraycopy(this.spr_u2026_, this.spr_u203C_, abyte, 0, j);
      this.spr_u203C_ += j;
      this.spr_u2019_ -= j;
      return j;
   }

   public boolean spr_u2527__u00B6__uFEFF__u2014_/* $VF was: spr┧¶﻿— */() {
      return this.spr_u2020_;
   }

   public boolean spr_u2339__u00B6__uFEFF__u2014_/* $VF was: spr⌹¶﻿— */() {
      return this.spr_u2019_ != 0 || this.spr_u2534__u00B6__uFEFF__u2014_/* $VF was: spr┴¶﻿— */();
   }

   public spregfa(sprvsea sprvsea) {
      this.spr_u2031_ = sprvsea;
      this.spr_u2018_ = 0;
      this.spr_u00A9_ = 0;
      byte[] abyte = new byte[4096];
      boolean flag = true;
      this.spr_u00B6_ = abyte;
   }

   public void spr_u250D__u00B6__uFEFF__u2014_/* $VF was: spr┍¶﻿— */(boolean i) {
      this.spr_u2020_ = (boolean)i;
   }

   public byte spr_u232B__u00B6__uFEFF__u2014_/* $VF was: spr⌫¶﻿— */() {
      if (this.spr_u201C_ != 0) {
         byte b0 = (byte)this.spr_u201C_;
         this.spr_u201C_ = 0;
         return b0;
      }

      if (!this.spr_u2339__u00B6__uFEFF__u2014_/* $VF was: spr⌹¶﻿— */()) {
         return -39;
      }

      int i = 0;
      int[] aint1 = new int[1];
      boolean flag3 = true;
      aint1[0] = i;
      int[] aint = aint1;
      boolean flag = !this.spr_u2520__u00A7__uFEFF__u2014_/* $VF was: spr┠§﻿— */(aint);
      i = aint[0];
      if (flag) {
         return 1;
      }

      while (i != 255) {
         aint[0] = i;
         boolean flag1 = !this.spr_u2520__u00A7__uFEFF__u2014_/* $VF was: spr┠§﻿— */(aint);
         i = aint[0];
         if (flag1) {
            return 1;
         }
      }

      do {
         aint[0] = i;
         boolean flag2 = !this.spr_u2520__u00A7__uFEFF__u2014_/* $VF was: spr┠§﻿— */(aint);
         i = aint[0];
         if (flag2) {
            return 1;
         }
      } while (i == 255);

      return sprjeq.spr_u257B__u2530_/* $VF was: spr╻┰ */(spresca.spr_u258F__u2157_/* $VF was: spr▏⅗ */(sprngfa.class), spresca.spr_u2243__u2158_/* $VF was: spr≃⅘ */((byte)i)) ? (byte)i : 1;
   }

   public boolean spr_u2534__u00B6__uFEFF__u2014_/* $VF was: spr┴¶﻿— */() {
      int i;
      if ((i = this.spr_u2031_.spr_u2586__u00AC_/* $VF was: spr▆¬ */(this.spr_u00B6_, 0, 4096)) <= 0) {
         return false;
      }

      this.spr_u2585__u2026__uFEFF__u2014_/* $VF was: spr▅…﻿— */(this.spr_u00B6_, i);
      return true;
   }

   private void spr_u2585__u2026__uFEFF__u2014_(byte[] arg0, int arg1) {
      this.spr_u2026_ = arg0;
      this.spr_u2019_ = arg1;
      this.spr_u203C_ = 0;
   }
}
