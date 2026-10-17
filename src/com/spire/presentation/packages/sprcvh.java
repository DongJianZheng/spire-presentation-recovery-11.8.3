package com.spire.presentation.packages;

public class sprcvh implements sprfo {
   private final byte[] spr_u201D_;
   private final int spr_u2031_;

   public sprcvh(int i, byte[] abyte) {
      this.spr_u2031_ = i;
      this.spr_u201D_ = sproze.spr_u2592__u201D_/* $VF was: spr▒” */(abyte);
   }

   @Override
   public long spr_u2031__u2013_/* $VF was: spr‱– */() {
      return this.spr_u201D_.length;
   }

   @Override
   public byte spr_u2583_/* $VF was: spr▃ */() {
      return 8;
   }

   @Override
   public sprfo spr_u2242__u2013_/* $VF was: spr≂– */() {
      return this;
   }

   @Override
   public Object spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u201D_;
   }

   @Override
   public int spr_u232E__u00AC_/* $VF was: spr⌮¬ */() {
      return this.spr_u2031_;
   }
}
