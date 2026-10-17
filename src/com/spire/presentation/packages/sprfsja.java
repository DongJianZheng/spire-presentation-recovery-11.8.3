package com.spire.presentation.packages;

public class sprfsja {
   private boolean spr_u2020_;
   private long spr_u2026_ = 0L;
   public static final boolean spr_u203C_ = false;
   private long spr_u201D_ = 0L;
   public static final long spr_u2031_ = 10000000L;

   public final void spr_u25D1__u2018_/* $VF was: spr◑‘ */() {
      if (!this.spr_u2020_) {
         this.spr_u201D_ = spr_u3027__u2504_/* $VF was: spr〧┄ */();
         this.spr_u2020_ = true;
      }
   }

   public static long spr_u3027__u2504_/* $VF was: spr〧┄ */() {
      return sprgtja.spr_u250E__u2523_/* $VF was: spr┎┣ */().spr_u2522__u21C7__uFEFF__u2014_/* $VF was: spr┢⇇﻿— */();
   }

   public final sprfoha spr_u2103__u233C__uFEFF__u2014_/* $VF was: spr℃⌼﻿— */() {
      return sprfoha.spr_u2042__u21C6__uFEFF__u2014_/* $VF was: spr⁂⇆﻿— */(this.spr_u257D__u233E__uFEFF__u2014_/* $VF was: spr╽⌾﻿— */());
   }

   public final boolean spr_u2503__u233E__uFEFF__u2014_/* $VF was: spr┃⌾﻿— */() {
      return this.spr_u2020_;
   }

   public sprfsja() {
      this.spr_u2020_ = false;
   }

   public final long spr_u257D__u233E__uFEFF__u2014_/* $VF was: spr╽⌾﻿— */() {
      return this.spr_u2020_ ? spr_u3027__u2504_/* $VF was: spr〧┄ */() - this.spr_u201D_ + this.spr_u2026_ : this.spr_u2026_;
   }

   public final void spr_u2504_/* $VF was: spr┄ */() {
      this.spr_u2026_ = 0L;
      this.spr_u2020_ = false;
   }

   public static sprfsja spr_u253F__u233E__uFEFF__u2014_/* $VF was: spr┿⌾﻿— */() {
      sprfsja sprfsja = new sprfsja();
      sprfsja.spr_u25D1__u2018_/* $VF was: spr◑‘ */();
      return sprfsja;
   }

   public final void spr_u25A0__u21C7__uFEFF__u2014_/* $VF was: spr■⇇﻿— */() {
      if (this.spr_u2020_) {
         this.spr_u2026_ = this.spr_u2026_ + (spr_u3027__u2504_/* $VF was: spr〧┄ */() - this.spr_u201D_);
         this.spr_u2020_ = false;
      }
   }

   public final void spr_u2555__u233C__uFEFF__u2014_/* $VF was: spr╕⌼﻿— */() {
      this.spr_u201D_ = spr_u3027__u2504_/* $VF was: spr〧┄ */();
      this.spr_u2026_ = 0L;
      this.spr_u2020_ = true;
   }

   public final long spr_u215B__u233C__uFEFF__u2014_/* $VF was: spr⅛⌼﻿— */() {
      return (long)this.spr_u2103__u233C__uFEFF__u2014_/* $VF was: spr℃⌼﻿— */().spr_uFE3C__u21C6__uFEFF__u2014_/* $VF was: spr︼⇆﻿— */();
   }
}
