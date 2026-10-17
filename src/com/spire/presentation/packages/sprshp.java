package com.spire.presentation.packages;

@sprtea
public class sprshp {
   private static final int spr_u2020_ = 10;
   private byte[] spr_u2026_;
   public static final byte spr_u203C_ = 1;
   public static final byte spr_u201D_ = 0;
   public static sprshp spr_u2031_;

   public boolean spr_u2501__u251F_/* $VF was: spr━┟ */(sprshp sprshp) {
      return sprkpp.spr_u2521__u2523_/* $VF was: spr┡┣ */(this.spr_u2551__u00AC_/* $VF was: spr║¬ */(), sprshp.spr_u2551__u00AC_/* $VF was: spr║¬ */());
   }

   public byte[] spr_u2551__u00AC_/* $VF was: spr║¬ */() {
      return this.spr_u2026_;
   }

   static {
      byte[] abyte = new byte[10];
      boolean flag = true;
      spr_u2031_ = new sprshp(abyte);
   }

   @Override
   public boolean equals(Object object) {
      if (sprriia.spr_u250F__u2242__uFEFF__u2014_/* $VF was: spr┏≂﻿— */(null, object)) {
         return false;
      } else if (sprriia.spr_u250F__u2242__uFEFF__u2014_/* $VF was: spr┏≂﻿— */(this, object)) {
         return true;
      } else {
         return object.getClass() != this.getClass() ? false : this.spr_u2501__u251F_/* $VF was: spr━┟ */((sprshp)object);
      }
   }

   @Override
   public int hashCode() {
      int i = 0;
      byte[] abyte = this.spr_u2026_;
      int j = this.spr_u2026_.length;

      int k;
      for (int l = k = 0; l < j; l = k) {
         byte b0 = abyte[k];
         l = i * 397;
         k++;
         i = l ^ b0 & 255;
      }

      return i;
   }

   public sprshp(byte[] abyte) {
      if (abyte == null) {
         byte[] abyte1 = new byte[10];
         boolean flag = true;
         abyte = abyte1;
      }

      this.spr_u2026_ = abyte;
   }
}
