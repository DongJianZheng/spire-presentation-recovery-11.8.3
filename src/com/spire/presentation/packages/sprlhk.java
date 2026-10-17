package com.spire.presentation.packages;

import java.security.SecureRandom;

public class sprlhk extends SecureRandom {
   private final boolean spr_u2020_;
   private final sprwj spr_u2026_;
   private final SecureRandom spr_u203C_;
   private final sprry spr_u201D_;
   private sprdv spr_u2031_;

   @Override
   public void nextBytes(byte[] abyte) {
      synchronized (this) {
         if (this.spr_u2031_ == null) {
            this.spr_u2031_ = this.spr_u201D_.spr_u2019__u00AC_/* $VF was: spr’¬ */(this.spr_u2026_);
         }

         if (this.spr_u2031_.spr_u2554_/* $VF was: spr╔ */(abyte, null, this.spr_u2020_) < 0) {
            this.spr_u2031_.spr_u233C__uFEFF__u2014_/* $VF was: spr⌼﻿— */(null);
            this.spr_u2031_.spr_u2554_/* $VF was: spr╔ */(abyte, null, this.spr_u2020_);
         }
      }
   }

   @Override
   public void setSeed(long i) {
      synchronized (this) {
         if (this.spr_u203C_ != null) {
            this.spr_u203C_.setSeed(i);
         }
      }
   }

   @Override
   public byte[] generateSeed(int i) {
      return sprumk.spr_u2526__u2444_/* $VF was: spr┦⑄ */(this.spr_u2026_, i);
   }

   @Override
   public void setSeed(byte[] abyte) {
      synchronized (this) {
         if (this.spr_u203C_ != null) {
            this.spr_u203C_.setSeed(abyte);
         }
      }
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 4 << 4 ^ 3 << 2 ^ 1;
      int k1 = 1 << 3 ^ 5;
      int l1 = 4 << 3;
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

   public sprlhk(SecureRandom securerandom, sprwj sprwj, sprry sprry, boolean i) {
      this.spr_u203C_ = securerandom;
      this.spr_u2026_ = sprwj;
      this.spr_u201D_ = sprry;
      this.spr_u2020_ = (boolean)i;
   }

   @Override
   public String getAlgorithm() {
      return this.spr_u201D_.spr_u250F_/* $VF was: spr┏ */();
   }

   public void spr_u233C__uFEFF__u2014_/* $VF was: spr⌼﻿— */(byte[] abyte) {
      synchronized (this) {
         if (this.spr_u2031_ == null) {
            this.spr_u2031_ = this.spr_u201D_.spr_u2019__u00AC_/* $VF was: spr’¬ */(this.spr_u2026_);
         }

         this.spr_u2031_.spr_u233C__uFEFF__u2014_/* $VF was: spr⌼﻿— */(abyte);
      }
   }
}
