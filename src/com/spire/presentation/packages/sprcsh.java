package com.spire.presentation.packages;

import java.security.spec.AlgorithmParameterSpec;

public class sprcsh implements AlgorithmParameterSpec {
   private byte[] spr_u2018_;
   private byte[] spr_u2020_;
   private int spr_u2026_;
   private boolean spr_u203C_;
   private int spr_u201D_;
   private byte[] spr_u2031_;

   public sprcsh(byte[] abyte, byte[] abyte1, int i, int j, byte[] abyte2) {
      this(abyte, abyte1, i, j, abyte2, false);
   }

   public byte[] spr_u2527__u2030_/* $VF was: spr┧‰ */() {
      return sproze.spr_u2592__u201D_/* $VF was: spr▒” */(this.spr_u2018_);
   }

   public byte[] spr_u2529__u2030_/* $VF was: spr┩‰ */() {
      return sproze.spr_u2592__u201D_/* $VF was: spr▒” */(this.spr_u2031_);
   }

   public sprcsh(byte[] abyte, byte[] abyte1, int i) {
      this(abyte, abyte1, i, -1, null, false);
   }

   public void spr_u2524__u233B_/* $VF was: spr┤⌻ */(boolean i) {
      this.spr_u203C_ = (boolean)i;
   }

   public boolean spr_u252B__u233B_/* $VF was: spr┫⌻ */() {
      return this.spr_u203C_;
   }

   public byte[] spr_u2587__u2013_/* $VF was: spr▇– */() {
      return sproze.spr_u2592__u201D_/* $VF was: spr▒” */(this.spr_u2020_);
   }

   public sprcsh(byte[] abyte, byte[] abyte1, int i, int j, byte[] abyte2, boolean k) {
      byte[] abyte4;
      if (abyte != null) {
         byte[] abyte5 = new byte[abyte.length];
         boolean flag1 = true;
         this.spr_u2018_ = abyte5;
         System.arraycopy(abyte, 0, this.spr_u2018_, 0, abyte.length);
         abyte4 = abyte1;
      } else {
         this.spr_u2018_ = null;
         abyte4 = abyte1;
      }

      sprcsh sprcsh;
      if (abyte4 != null) {
         byte[] abyte3 = new byte[abyte1.length];
         boolean flag = true;
         this.spr_u2031_ = abyte3;
         System.arraycopy(abyte1, 0, this.spr_u2031_, 0, abyte1.length);
         sprcsh = this;
      } else {
         sprcsh = this;
         this.spr_u2031_ = null;
      }

      sprcsh.spr_u201D_ = i;
      this.spr_u2026_ = j;
      this.spr_u2020_ = sproze.spr_u2592__u201D_/* $VF was: spr▒” */(abyte2);
      this.spr_u203C_ = (boolean)k;
   }

   public int spr_u2506__u2031_/* $VF was: spr┆‱ */() {
      return this.spr_u201D_;
   }

   public int spr_u2539__u2030_/* $VF was: spr┹‰ */() {
      return this.spr_u2026_;
   }
}
