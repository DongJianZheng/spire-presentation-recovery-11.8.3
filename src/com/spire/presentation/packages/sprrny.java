package com.spire.presentation.packages;

public class sprrny {
   private short spr_u203C_;
   private int spr_u201D_;
   private float spr_u2031_;

   public float spr_u258B__u2588_/* $VF was: spr▋█ */() {
      return this.spr_u201D_;
   }

   public sprrny(long i) {
      byte[] a;
      this.spr_u201D_ = (((a = sprtzja.spr_u2243__u2447__uFEFF__u2014_/* $VF was: spr≃⑇﻿— */(i))[1] & 255) << 8) + ((a[0] & 255) << 0);
      this.spr_u203C_ = (short)(((a[3] & 255) << 8) + ((a[2] & 255) << 0));
      this.spr_u2031_ = this.spr_u203C_ + (this.spr_u201D_ & 65535) / 65536.0F;
   }

   public float spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u2031_;
   }

   public float spr_u2530__u2589_/* $VF was: spr┰▉ */() {
      return this.spr_u203C_;
   }
}
