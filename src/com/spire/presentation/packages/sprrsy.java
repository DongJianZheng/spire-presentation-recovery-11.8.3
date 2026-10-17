package com.spire.presentation.packages;

public class sprrsy {
   private long spr_u2031_;

   public sprrsy(long i) {
      this.spr_u2031_ = i;
   }

   public int spr_u322C__u20DD__u2589_/* $VF was: spr㈬⃝▉ */() {
      return (int)((this.spr_u2031_ & 4294967295L) >> 27 & 1L);
   }

   public long spr_u2519__u2547_/* $VF was: spr┙╇ */() {
      return (this.spr_u2031_ & 4294967295L) >> 16 & 255L;
   }

   public int spr_u222D__u258A_/* $VF was: spr∭▊ */() {
      return (int)((this.spr_u2031_ & 4294967295L) >> 26 & 1L);
   }

   public long spr_u2586__u2547_/* $VF was: spr▆╇ */() {
      return this.spr_u2031_ & 4294967295L & 255L;
   }

   public long spr_u2536__u2557_/* $VF was: spr┶╗ */() {
      return (this.spr_u2031_ & 4294967295L) >> 8 & 255L;
   }

   public int spr_u2544__u258A_/* $VF was: spr╄▊ */() {
      return (int)((this.spr_u2031_ & 4294967295L) >> 25 & 1L);
   }

   public int spr_u251E__u258A_/* $VF was: spr┞▊ */() {
      return (int)((this.spr_u2031_ & 4294967295L) >> 28 & 1L);
   }

   public int spr_u21A0__u258A_/* $VF was: spr↠▊ */() {
      return (int)((this.spr_u2031_ & 4294967295L) >> 24 & 1L);
   }
}
