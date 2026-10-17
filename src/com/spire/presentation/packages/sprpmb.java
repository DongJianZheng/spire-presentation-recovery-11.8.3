package com.spire.presentation.packages;

import java.security.spec.AlgorithmParameterSpec;

public class sprpmb implements AlgorithmParameterSpec {
   private int spr_u2020_;
   private byte[] spr_u2026_;
   private int spr_u203C_;
   private byte[] spr_u201D_;
   private byte[] spr_u2031_;

   public byte[] spr_u2527__u2030_/* $VF was: spr┧‰ */() {
      return sprzra.spr_u2592__u201D_/* $VF was: spr▒” */(this.spr_u201D_);
   }

   public int spr_u2539__u2030_/* $VF was: spr┹‰ */() {
      return this.spr_u2020_;
   }

   public byte[] spr_u2529__u2030_/* $VF was: spr┩‰ */() {
      return sprzra.spr_u2592__u201D_/* $VF was: spr▒” */(this.spr_u2031_);
   }

   public sprpmb(byte[] abyte, byte[] abyte1, int i, int j, byte[] abyte2) {
      byte[] abyte4;
      if (abyte != null) {
         byte[] abyte5 = new byte[abyte.length];
         boolean flag1 = true;
         this.spr_u201D_ = abyte5;
         System.arraycopy(abyte, 0, this.spr_u201D_, 0, abyte.length);
         abyte4 = abyte1;
      } else {
         this.spr_u201D_ = null;
         abyte4 = abyte1;
      }

      sprpmb sprpmb;
      if (abyte4 != null) {
         byte[] abyte3 = new byte[abyte1.length];
         boolean flag = true;
         this.spr_u2031_ = abyte3;
         System.arraycopy(abyte1, 0, this.spr_u2031_, 0, abyte1.length);
         sprpmb = this;
      } else {
         sprpmb = this;
         this.spr_u2031_ = null;
      }

      sprpmb.spr_u203C_ = i;
      this.spr_u2020_ = j;
      this.spr_u2026_ = sprzra.spr_u2592__u201D_/* $VF was: spr▒” */(abyte2);
   }

   public sprpmb(byte[] abyte, byte[] abyte1, int i, int j) {
      this(abyte, abyte1, i, j, null);
   }

   public byte[] spr_u2587__u2013_/* $VF was: spr▇– */() {
      return sprzra.spr_u2592__u201D_/* $VF was: spr▒” */(this.spr_u2026_);
   }

   public int spr_u2506__u2031_/* $VF was: spr┆‱ */() {
      return this.spr_u203C_;
   }

   public sprpmb(byte[] abyte, byte[] abyte1, int i) {
      this(abyte, abyte1, i, -1);
   }
}
