package com.spire.presentation.packages;

import java.util.Date;

public class sprfph implements sprfo {
   private final int spr_u201D_;
   private final long spr_u2031_;

   @Override
   public sprfo spr_u2242__u2013_/* $VF was: spr≂– */() {
      return this;
   }

   @Override
   public long spr_u2031__u2013_/* $VF was: spr‱– */() {
      return 8L;
   }

   @Override
   public byte spr_u2583_/* $VF was: spr▃ */() {
      return 9;
   }

   @Override
   public Object spr_u2540_/* $VF was: spr╀ */() {
      return new Date(this.spr_u2031_);
   }

   @Override
   public int spr_u232E__u00AC_/* $VF was: spr⌮¬ */() {
      return this.spr_u201D_;
   }

   public sprfph(int i, Date date) {
      this.spr_u201D_ = i;
      this.spr_u2031_ = date.getTime();
   }
}
