package com.spire.presentation.packages;

import java.util.concurrent.locks.ReentrantLock;

public final class sprnqia extends sprtgia {
   public final sprtgia spr_u201D_;
   public final java.util.concurrent.locks.ReentrantLock spr_u2031_;

   public sprnqia(ReentrantLock reentrantlock, sprtgia sprtgia) {
      this.spr_u2031_ = reentrantlock;
      this.spr_u201D_ = sprtgia;
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void spr_u246B__u2243__uFEFF__u2014_/* $VF was: spr⑫≃﻿— */(sprmgia sprmgia) {
      if (sprmgia.spr_u2532__u2243__uFEFF__u2014_/* $VF was: spr┲≃﻿— */()) {
         if (sprmgia.spr_u2327__u2019_/* $VF was: spr⌧’ */()) {
            this.spr_u2031_.unlock();
         }

         this.spr_u201D_.spr_u246B__u2243__uFEFF__u2014_/* $VF was: spr⑫≃﻿— */(sprmgia);
      } else {
         try {
            if (!sprmgia.spr_u2327__u2019_/* $VF was: spr⌧’ */()) {
               this.spr_u2031_.lock();
            }

            this.spr_u201D_.spr_u246B__u2243__uFEFF__u2014_/* $VF was: spr⑫≃﻿— */(sprmgia);
         } catch (Throwable throwable) {
            this.spr_u2031_.unlock();
            throw throwable;
         }

         this.spr_u2031_.unlock();
      }
   }
}
