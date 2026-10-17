package com.spire.presentation.packages;

public final class sprjty {
   public long spr_u2031_;

   public boolean spr_u251B__u258D_/* $VF was: spr┛▍ */() {
      return 0L != (this.spr_u2031_ & 4294967295L & 2L);
   }

   public boolean spr_u253B__u258D_/* $VF was: spr┻▍ */() {
      return 0L != (this.spr_u2031_ & 4294967295L & 4L);
   }

   public void spr_u3180__u258C_/* $VF was: sprㆀ▌ */(boolean i) {
      this.spr_u2031_ = i ? this.spr_u2031_ & 4294967295L | 4L : this.spr_u2031_ & 4294967295L & 4294967291L;
   }

   public void spr_u2512__u258D_/* $VF was: spr┒▍ */(boolean i) {
      this.spr_u2031_ = i ? this.spr_u2031_ & 4294967295L | 8L : this.spr_u2031_ & 4294967295L & 4294967287L;
   }

   public boolean spr_u2155__u258D_/* $VF was: spr⅕▍ */() {
      return 0L != (this.spr_u2031_ & 4294967295L & 8L);
   }

   public static sprjty spr_u2523__u2588_/* $VF was: spr┣█ */(spreen spreen) throws Exception {
      spramja.spr_u251F__u233E__uFEFF__u2014_/* $VF was: spr┟⌾﻿— */(null != spreen);
      sprjty sprjty = new sprjty();
      sprjty.spr_u2031_ = sprtxaa.spr_u253E__u2504_/* $VF was: spr┾┄ */(spreen);
      return sprjty;
   }

   public boolean spr_u2159__u258D_/* $VF was: spr⅙▍ */() {
      return 0L != (this.spr_u2031_ & 4294967295L & 32L);
   }

   public boolean spr_u2584__u258C_/* $VF was: spr▄▌ */() {
      return 0L != (this.spr_u2031_ & 4294967295L & 16L);
   }

   public boolean spr_u215D__u258C_/* $VF was: spr⅝▌ */() {
      return 0L != (this.spr_u2031_ & 4294967295L & 1L);
   }
}
