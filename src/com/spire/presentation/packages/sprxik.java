package com.spire.presentation.packages;

import java.security.SecureRandom;

public class sprxik extends SecureRandom {
   private final boolean spr_u203C_;
   private final sprrgk spr_u201D_;
   private final SecureRandom spr_u2031_;

   @Override
   public byte[] generateSeed(int i) {
      return sprumk.spr_u2526__u2444_/* $VF was: spr┦⑄ */(this.spr_u201D_.spr_u2541__u2446_/* $VF was: spr╁⑆ */(), i);
   }

   @Override
   public void nextBytes(byte[] abyte) {
      synchronized (this) {
         if (this.spr_u201D_.spr_u2159__u2444_/* $VF was: spr⅙⑄ */(abyte, this.spr_u203C_) < 0) {
            this.spr_u201D_.spr_u2508__u2446_/* $VF was: spr┈⑆ */();
            this.spr_u201D_.spr_u2159__u2444_/* $VF was: spr⅙⑄ */(abyte, this.spr_u203C_);
         }
      }
   }

   public sprxik(SecureRandom securerandom, sprrgk sprrgk, boolean i) {
      this.spr_u2031_ = securerandom;
      this.spr_u201D_ = sprrgk;
      this.spr_u203C_ = (boolean)i;
   }

   @Override
   public void setSeed(byte[] abyte) {
      synchronized (this) {
         if (this.spr_u2031_ != null) {
            this.spr_u2031_.setSeed(abyte);
         }
      }
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = (2 ^ 5) << 4 ^ 3 << 2 ^ 1;
      int l1 = (2 ^ 5) << 3;
      int i2 = (2 ^ 5) << 3 ^ 4;
      int j2 = s.length();
      char[] achar1 = new char[j2];
      boolean flag = true;
      int j;
      int i1 = j = j2 - 1;
      char[] achar = achar1;
      int k = i2;
      int l = i1;
      int i = k1;

      while (l >= 0) {
         l1 = j;
         int j1 = s.charAt(j);
         j--;
         achar[l1] = (char)(j1 ^ i);
         if (j < 0) {
            break;
         }

         j1 = j--;
         achar[j1] = (char)(s.charAt(j1) ^ k);
         l = j;
      }

      return new String(achar);
   }

   @Override
   public void setSeed(long i) {
      synchronized (this) {
         if (this.spr_u2031_ != null) {
            this.spr_u2031_.setSeed(i);
         }
      }
   }
}
