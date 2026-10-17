package com.spire.presentation.packages;

public abstract class sprcyia extends spreen {
   private boolean spr_u201D_;
   private spreen spr_u2031_;

   public abstract boolean spr_u2153__u224C__uFEFF__u2014_/* $VF was: spr⅓≌﻿— */();

   public abstract boolean spr_u222E__u21C7_/* $VF was: spr∮⇇ */();

   public abstract boolean spr_u215C__u250D_/* $VF was: spr⅜┍ */();

   public abstract boolean spr_u250F__uFEFF__u2014_/* $VF was: spr┏﻿— */();

   public boolean spr_u2503__u224C__uFEFF__u2014_/* $VF was: spr┃≌﻿— */() {
      return this.spr_u201D_;
   }

   public abstract boolean spr_u2551__u2019_/* $VF was: spr║’ */();

   public sprcyia(spreen spreen, boolean i) {
      this.spr_u2031_ = spreen;
      this.spr_u201D_ = (boolean)i;
   }

   public spreen spr_u258C__u224C__uFEFF__u2014_/* $VF was: spr▌≌﻿— */() {
      return this.spr_u2031_;
   }

   @Override
   public void spr_u257A__u2502_/* $VF was: spr╺│ */(boolean i) {
      if (i && this.spr_u2031_ != null) {
         if (!this.spr_u201D_) {
            this.spr_u2031_.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
         }

         this.spr_u2031_ = null;
      }
   }
}
