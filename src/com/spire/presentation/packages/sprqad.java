package com.spire.presentation.packages;

import java.security.SecureRandom;

public class sprqad extends SecureRandom {
   private final boolean spr_u2020_;
   private spref spr_u2026_;
   private final sprbe spr_u203C_;
   private final SecureRandom spr_u201D_;
   private final sprxn spr_u2031_;

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = (3 ^ 5) << 4 ^ 2 << 2 ^ 1;
      int k1 = (3 ^ 5) << 4 ^ 2 ^ 5;
      int l1 = 4 << 3 ^ 4;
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

   @Override
   public void nextBytes(byte[] abyte) {
      synchronized (this) {
         if (this.spr_u2026_ == null) {
            this.spr_u2026_ = this.spr_u2031_.spr_u06E9__uFEFF__u2014_/* $VF was: spr۩﻿— */(this.spr_u203C_);
         }

         if (this.spr_u2026_.spr_u2554_/* $VF was: spr╔ */(abyte, null, this.spr_u2020_) < 0) {
            this.spr_u2026_.spr_u233C__uFEFF__u2014_/* $VF was: spr⌼﻿— */(this.spr_u203C_.spr_u2557_/* $VF was: spr╗ */());
            this.spr_u2026_.spr_u2554_/* $VF was: spr╔ */(abyte, null, this.spr_u2020_);
         }
      }
   }

   public sprqad(SecureRandom securerandom, sprbe sprbe, sprxn sprxn, boolean i) {
      this.spr_u201D_ = securerandom;
      this.spr_u203C_ = sprbe;
      this.spr_u2031_ = sprxn;
      this.spr_u2020_ = (boolean)i;
   }

   @Override
   public void setSeed(byte[] abyte) {
      synchronized (this) {
         if (this.spr_u201D_ != null) {
            this.spr_u201D_.setSeed(abyte);
         }
      }
   }

   @Override
   public byte[] generateSeed(int i) {
      byte[] abyte1 = new byte[i];
      boolean flag = true;
      byte[] abyte = abyte1;
      this.nextBytes(abyte);
      return abyte;
   }

   @Override
   public void setSeed(long i) {
      synchronized (this) {
         if (this.spr_u201D_ != null) {
            this.spr_u201D_.setSeed(i);
         }
      }
   }
}
