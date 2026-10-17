package com.spire.presentation.packages;

import java.util.concurrent.ScheduledFuture;

public final class sprseha {
   private sprrgja spr_u201D_;
   private sprojha spr_u2031_ = null;

   public void spr_u322C__u20DD__u21C7__uFEFF__u2014_/* $VF was: spr㈬⃝⇇﻿— */(sprojha sprojha) {
      this.spr_u2031_ = sprojha;
   }

   public sprseha() {
      this.spr_u201D_ = new sprrgja(-1L);
   }

   public boolean spr_u233C__u21C7__uFEFF__u2014_/* $VF was: spr⌼⇇﻿— */(sprojha sprojha) {
      boolean flag = false;
      if (this.spr_u201D_ != null && this.spr_u201D_.spr_u2542__u2326__uFEFF__u2014_/* $VF was: spr╂⌦﻿— */().spr_u2534__u00AE_/* $VF was: spr┴® */() instanceof ScheduledFuture) {
         flag = ((ScheduledFuture)this.spr_u201D_.spr_u2542__u2326__uFEFF__u2014_/* $VF was: spr╂⌦﻿— */().spr_u2534__u00AE_/* $VF was: spr┴® */()).cancel(true);
      }

      this.spr_u201D_ = new sprrgja(-1L);
      this.spr_u2031_ = null;
      return flag;
   }

   public void spr_u201D__u21C7__uFEFF__u2014_/* $VF was: spr”⇇﻿— */(sprrgja sprrgja) {
      this.spr_u201D_ = sprrgja;
   }

   public sprseha(sprojha sprojha) {
      this();
      this.spr_u2031_ = sprojha;
   }
}
