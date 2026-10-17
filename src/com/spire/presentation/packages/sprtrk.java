package com.spire.presentation.packages;

public class sprtrk implements sprbj {
   private byte[] spr_u203C_;
   private byte[] spr_u201D_;
   private int spr_u2031_;

   public sprtrk(byte[] abyte, byte[] abyte1, int i) {
      this.spr_u201D_ = sproze.spr_u2592__u201D_/* $VF was: spr▒” */(abyte);
      this.spr_u203C_ = sproze.spr_u2592__u201D_/* $VF was: spr▒” */(abyte1);
      this.spr_u2031_ = i;
   }

   public byte[] spr_u2527__u2030_/* $VF was: spr┧‰ */() {
      return sproze.spr_u2592__u201D_/* $VF was: spr▒” */(this.spr_u201D_);
   }

   public byte[] spr_u2529__u2030_/* $VF was: spr┩‰ */() {
      return sproze.spr_u2592__u201D_/* $VF was: spr▒” */(this.spr_u203C_);
   }

   public int spr_u2506__u2031_/* $VF was: spr┆‱ */() {
      return this.spr_u2031_;
   }
}
