package com.spire.presentation.packages;

public class sprplia implements sprmja {
   private Object spr_u2020_;
   private boolean spr_u2026_;
   private sprcnha spr_u203C_;
   private sprljda spr_u201D_;
   private Object spr_u2031_;

   @Override
   public Object spr_u233C__u2019_/* $VF was: spr⌼’ */() {
      return this.spr_u2020_;
   }

   @Override
   public com.spire.presentation.packages.sprojha spr_u254B__u2019_() {
      this.spr_u06E9__u222F__uFEFF__u2014_();
      com.spire.presentation.packages.sprcnha recoveredValue0 = this.spr_u203C_;
      return (com.spire.presentation.packages.sprojha)(recoveredValue0);
   }

   @Override
   public boolean spr_u253D__u2018_/* $VF was: spr┽‘ */() {
      return this.spr_u2026_;
   }

   public Object spr_u2449__u222F__uFEFF__u2014_/* $VF was: spr⑉∯﻿— */() {
      return this.spr_u2031_;
   }

   @Override
   public boolean spr_u2327__u2019_/* $VF was: spr⌧’ */() {
      return false;
   }

   public sprplia(sprnxm sprnxm) {
      this.spr_u201D_ = sprnxm.spr_u251F__u2502_/* $VF was: spr┟│ */();
      this.spr_u2020_ = sprnxm.spr_u244A__u21A0_/* $VF was: spr⑊↠ */();
      this.spr_u2031_ = sprnxm.spr_u224B__u2502_/* $VF was: spr≋│ */();
   }

   public void spr_u25A8__u203C__uFEFF__u2014_/* $VF was: spr▨‼﻿— */() {
      synchronized (this) {
         this.spr_u2026_ = true;
         if (this.spr_u203C_ != null) {
            this.spr_u203C_.spr_u2247__u21C7__uFEFF__u2014_/* $VF was: spr≇⇇﻿— */();
         }
      }

      if (this.spr_u201D_ != null) {
         this.spr_u201D_.spr_u222B__u215C_/* $VF was: spr∫⅜ */(this);
      }
   }

   private void spr_u06E9__u222F__uFEFF__u2014_() {
      monitorExitrecoveredValue0: {
synchronized ((java.lang.Object)(this)) {
      com.spire.presentation.packages.sprcnha recoveredValue1 = ((com.spire.presentation.packages.sprplia)(this)).spr_u203C_;
      joinrecoveredValue2: {
if (recoveredValue1 != null) {
         
         break joinrecoveredValue2;
      } else {
         com.spire.presentation.packages.sprcnha recoveredValue6 = new com.spire.presentation.packages.sprcnha((boolean)((((com.spire.presentation.packages.sprplia)(this)).spr_u2026_)));
         ((com.spire.presentation.packages.sprplia)(this)).spr_u203C_ = recoveredValue6;
         
         break joinrecoveredValue2;
      }
      }
      
      break monitorExitrecoveredValue0;

      }
      }
      return;
   }
}
