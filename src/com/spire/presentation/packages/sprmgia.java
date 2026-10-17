package com.spire.presentation.packages;

import java.util.concurrent.locks.ReentrantLock;

public class sprmgia implements sprmja {
   private sprtgia spr_u00B6_;
   private boolean spr_u201C_;
   private sprcqq spr_u2018_;
   private boolean spr_u2020_;
   private boolean spr_u2026_;
   private Object spr_u203C_;
   private sprcnha spr_u201D_;
   private Object spr_u2031_ ;

   public void spr_u2544__u224B__uFEFF__u2014_/* $VF was: spr╄≋﻿— */(boolean i, sprcqq sprcqq) {
      this.spr_u257D__u2243__uFEFF__u2014_/* $VF was: spr╽≃﻿— */((boolean)i, sprcqq);
      this.spr_u2535__u224B__uFEFF__u2014_/* $VF was: spr┵≋﻿— */();
   }

   public void spr_u2510__u224B__uFEFF__u2014_/* $VF was: spr┐≋﻿— */(boolean i) {
      this.spr_u2026_ = (boolean)i;
      this.spr_u2018_ = null;
      synchronized (this.spr_u2031_) {
         this.spr_u2020_ = true;
         if (this.spr_u201D_ != null) {
            this.spr_u201D_.spr_u2247__u21C7__uFEFF__u2014_/* $VF was: spr≇⇇﻿— */();
         }
      }
   }

   public void spr_u257D__u2243__uFEFF__u2014_/* $VF was: spr╽≃﻿— */(boolean i, sprcqq sprcqq) {
      this.spr_u2026_ = (boolean)i;
      this.spr_u2018_ = sprcqq;
      synchronized (this.spr_u2031_) {
         this.spr_u2020_ = true;
         if (this.spr_u201D_ != null) {
            this.spr_u201D_.spr_u2247__u21C7__uFEFF__u2014_/* $VF was: spr≇⇇﻿— */();
         }
      }
   }

   @Override
   public Object spr_u233C__u2019_/* $VF was: spr⌼’ */() {
      return this.spr_u203C_;
   }

   @Override
   public sprojha spr_u254B__u2019_/* $VF was: spr╋’ */() {
      synchronized (this.spr_u2031_) {
         if (this.spr_u201D_ == null) {
            this.spr_u201D_ = new sprcnha(this.spr_u2020_);
         }
      }

      return this.spr_u201D_;
   }

   

   public static void spr_u2155__u2243__uFEFF__u2014_/* $VF was: spr⅕≃﻿— */(sprpkia sprpkia, sprtgia sprtgia) {
      sprmgia sprmgia = new sprmgia(sprtgia);

      try {
         if (!sprpkia.spr_u246B__u2243__uFEFF__u2014_/* $VF was: spr⑫≃﻿— */(sprmgia)) {
            sprmgia.spr_u2534__u2122_/* $VF was: spr┴™ */(true);
            return;
         }
      } catch (sprcqq sprcqq) {
         sprmgia.spr_u2544__u224B__uFEFF__u2014_/* $VF was: spr╄≋﻿— */(true, sprcqq);
      }
   }

   public void spr_u2447__u224B__uFEFF__u2014_/* $VF was: spr⑇≋﻿— */() {
      if (!this.spr_u253D__u2018_/* $VF was: spr┽‘ */()) {
         this.spr_u254B__u2019_/* $VF was: spr╋’ */().spr_u2446__u21C7__uFEFF__u2014_/* $VF was: spr⑆⇇﻿— */();
      }
   }

   public void spr_u2534__u2122_/* $VF was: spr┴™ */(boolean i) {
      this.spr_u2510__u224B__uFEFF__u2014_/* $VF was: spr┐≋﻿— */((boolean)i);
      this.spr_u2535__u224B__uFEFF__u2014_/* $VF was: spr┵≋﻿— */();
   }

   @Override
   public boolean spr_u253D__u2018_/* $VF was: spr┽‘ */() {
      synchronized (this.spr_u2031_) {
         return this.spr_u2020_;
      }
   }

   public boolean spr_u2522__u2243__uFEFF__u2014_/* $VF was: spr┢≃﻿— */(int i, boolean j) {
      return this.spr_u253D__u2018_/* $VF was: spr┽‘ */() ? true : this.spr_u254B__u2019_/* $VF was: spr╋’ */().spr_u2327__u21C6__uFEFF__u2014_/* $VF was: spr⌧⇆﻿— */(i, (boolean)j);
   }

   public sprcqq spr_u2533__uFEFF__u2014_/* $VF was: spr┳﻿— */() {
      return this.spr_u2018_;
   }

   public void spr_u2581__u224B__uFEFF__u2014_/* $VF was: spr▁≋﻿— */() {
      this.spr_u201C_ = false;
      this.spr_u2018_ = null;
      synchronized (this.spr_u2031_) {
         this.spr_u2020_ = false;
         if (this.spr_u201D_ != null) {
            this.spr_u201D_.spr_u2504_/* $VF was: spr┄ */();
         }
      }
   }

   public void spr_u252A__u2243__uFEFF__u2014_/* $VF was: spr┪≃﻿— */() {
      if (!this.spr_u201C_ && this.spr_u00B6_ != null) {
         this.spr_u201C_ = true;
         this.spr_u00B6_.spr_u246B__u2243__uFEFF__u2014_/* $VF was: spr⑫≃﻿— */(this);
      }
   }

   public static void spr_u2542__u224B__uFEFF__u2014_/* $VF was: spr╂≋﻿— */(ReentrantLock reentrantlock, sprpkia sprpkia, sprtgia sprtgia) {
      spr_u2155__u2243__uFEFF__u2014_/* $VF was: spr⅕≃﻿— */(new sprhoia(sprpkia, reentrantlock), new sprnqia(reentrantlock, sprtgia));
   }

   @Override
   public boolean spr_u2327__u2019_/* $VF was: spr⌧’ */() {
      return this.spr_u2026_;
   }

   public boolean spr_u2532__u2243__uFEFF__u2014_/* $VF was: spr┲≃﻿— */() {
      return this.spr_u2018_ != null;
   }

   private void spr_u2535__u224B__uFEFF__u2014_() {
      if (!this.spr_u201C_) {
         this.spr_u201C_ = true;
         if (this.spr_u00B6_ != null) {
            this.spr_u00B6_.spr_u246B__u2243__uFEFF__u2014_(this);
         }
      }
   }


   public sprmgia(com.spire.presentation.packages.sprljda arg0, java.lang.Object arg1) {
      super();
      java.lang.Object recoveredValue1 = new java.lang.Object();
      this.spr_u2031_ = recoveredValue1;
      this.spr_u203C_ = arg1;
      com.spire.presentation.packages.sprxnia recoveredValue3 = new com.spire.presentation.packages.sprxnia((com.spire.presentation.packages.sprmgia)(this), (com.spire.presentation.packages.sprljda)(arg0));
      this.spr_u00B6_ = recoveredValue3;
      return;
   }

   private sprmgia(com.spire.presentation.packages.sprtgia arg0) {
      super();
      java.lang.Object recoveredValue1 = new java.lang.Object();
      this.spr_u2031_ = recoveredValue1;
      this.spr_u00B6_ = arg0;
      return;
   }
}
