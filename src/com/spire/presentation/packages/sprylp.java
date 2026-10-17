package com.spire.presentation.packages;

@sprtea
public class sprylp {
   private sprjdp spr_u2026_;
   private sprwgp spr_u203C_;
   private float spr_u201D_ = -1.0F;
   private sprhfp[] spr_u2031_;

   public void spr_u2508__u2527_/* $VF was: spr┈┧ */(float f) {
      this.spr_u201D_ = f;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = (2 ^ 5) << 4 ^ 1 << 1;
      int k1 = 1 << 3 ^ 1;
      int l1 = (3 ^ 5) << 4 ^ (2 ^ 5) << 1;
      int i2 = s.length();
      char[] achar1 = new char[i2];
      boolean flag = true;
      int j;
      int l = j = i2 - 1;
      char[] achar = achar1;
      int k = l1;
      j1 = l;
      int i = k1;

      while (j1 >= 0) {
         k1 = j;
         int i1 = s.charAt(j);
         j--;
         achar[k1] = (char)(i1 ^ i);
         if (j < 0) {
            break;
         }

         i1 = j--;
         achar[i1] = (char)(s.charAt(i1) ^ k);
         j1 = j;
      }

      return new String(achar);
   }

   public void spr_u2121__u2527_/* $VF was: spr℡┧ */(sprhfp[] asprhfp) {
      if (asprhfp == null) {
         throw new NullPointerException(sprvkba.spr_u2156__u201C_/* $VF was: spr⅖“ */("i]f]x\u007fkBy"));
      }

      if (asprhfp.length != 0) {
         if (this.spr_u2247__u2520_/* $VF was: spr≇┠ */().length == 0) {
            this.spr_u25CF__u2527_/* $VF was: spr●┧ */(asprhfp);
         } else {
            sprhfp[] asprhfp2 = new sprhfp[this.spr_u2247__u2520_/* $VF was: spr≇┠ */().length + asprhfp.length];
            boolean flag = true;
            sprhfp[] asprhfp1 = asprhfp2;
            System.arraycopy(this.spr_u2247__u2520_/* $VF was: spr≇┠ */(), 0, asprhfp1, 0, this.spr_u2247__u2520_/* $VF was: spr≇┠ */().length);
            System.arraycopy(asprhfp, 0, asprhfp1, this.spr_u2247__u2520_/* $VF was: spr≇┠ */().length, asprhfp.length);
            this.spr_u25CF__u2527_/* $VF was: spr●┧ */(asprhfp1);
         }
      }
   }

   public sprhfp[] spr_u2247__u2520_/* $VF was: spr≇┠ */() {
      if (this.spr_u2031_ == null) {
         sprhfp[] asprhfp = new sprhfp[0];
         boolean flag = true;
         this.spr_u2031_ = asprhfp;
      }

      return this.spr_u2031_;
   }

   public sprjdp spr_u2541__u2527_/* $VF was: spr╁┧ */() {
      if (this.spr_u2026_ == null) {
         this.spr_u2026_ = new sprjdp();
      }

      return this.spr_u2026_;
   }

   public boolean spr_u2580__u2527_/* $VF was: spr▀┧ */() {
      return this.spr_u201D_ >= 0.0F && this.spr_u201D_ <= 1.0F;
   }

   public void spr_u25CF__u2527_/* $VF was: spr●┧ */(sprhfp[] asprhfp) {
      this.spr_u2031_ = asprhfp;
   }

   public void spr_u2157__u2527_/* $VF was: spr⅗┧ */() {
      this.spr_u201D_ = -1.0F;
   }

   public float spr_u25A6__u2527_/* $VF was: spr▦┧ */() {
      return this.spr_u201D_;
   }

   public void spr_uFEFF__u2014__u2520_/* $VF was: spr﻿—┠ */(sprjdp sprjdp) {
      if (sprjdp == null) {
         throw new NullPointerException(spretz.spr_u2156__u201C_/* $VF was: spr⅖“ */("M!B!\\\u0003O:\\'V"));
      }

      this.spr_u2514__u2527_/* $VF was: spr└┧ */(sprjdp.spr_u2534__u2527_/* $VF was: spr┴┧ */(this.spr_u2541__u2527_/* $VF was: spr╁┧ */(), sprjdp));
   }

   public sprwgp spr_u2501__u2527_/* $VF was: spr━┧ */() {
      return this.spr_u203C_;
   }

   public void spr_u2514__u2527_/* $VF was: spr└┧ */(sprjdp sprjdp) {
      this.spr_u2026_ = sprjdp;
   }

   public void spr_u2553__u2527_/* $VF was: spr╓┧ */(sprwgp sprwgp) {
      this.spr_u203C_ = sprwgp;
   }
}
