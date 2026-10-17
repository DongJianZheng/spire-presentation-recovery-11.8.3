package com.spire.presentation.packages;

public abstract class sprwmha extends sprfcga {
   public sprfcga spr_u201D_;
   public sprfcga spr_u2031_;

   @Override
   public String toString() {
      Object[] aobject = new Object[5];
      boolean flag = true;
      aobject[0] = this.spr_u2031_.toString();
      aobject[1] = ' ';
      aobject[2] = this.spr_u2328__u2513_/* $VF was: spr⌨┓ */();
      aobject[3] = ' ';
      aobject[4] = this.spr_u201D_.toString();
      return sprraia.spr_u2531__u21C6__uFEFF__u2014_/* $VF was: spr┱⇆﻿— */(aobject);
   }

   @Override
   public sprfcga spr_u2583__u203C__uFEFF__u2014_/* $VF was: spr▃‼﻿— */() {
      this.spr_u2031_ = this.spr_u2031_.spr_u2583__u203C__uFEFF__u2014_/* $VF was: spr▃‼﻿— */();
      this.spr_u201D_ = this.spr_u201D_.spr_u2583__u203C__uFEFF__u2014_/* $VF was: spr▃‼﻿— */();
      return this;
   }

      public sprwmha(com.spire.presentation.packages.sprfcga arg0, com.spire.presentation.packages.sprfcga arg1) {
      super();
      this.spr_u2031_ = arg0;
      this.spr_u201D_ = arg1;
      return;
   }


   @Override
   public int spr_u2547__u203C__uFEFF__u2014_/* $VF was: spr╇‼﻿— */() {
      return this.spr_u2031_.spr_u2547__u203C__uFEFF__u2014_/* $VF was: spr╇‼﻿— */() == this.spr_u201D_.spr_u2547__u203C__uFEFF__u2014_/* $VF was: spr╇‼﻿— */() ? this.spr_u2031_.spr_u2547__u203C__uFEFF__u2014_/* $VF was: spr╇‼﻿— */() : 9;
   }

   @Override
   public boolean spr_u2595__u203C__uFEFF__u2014_/* $VF was: spr▕‼﻿— */() {
      return this.spr_u2031_.spr_u2595__u203C__uFEFF__u2014_/* $VF was: spr▕‼﻿— */() && this.spr_u201D_.spr_u2595__u203C__uFEFF__u2014_/* $VF was: spr▕‼﻿— */();
   }

   @Override
   public boolean spr_u2593__u203C__uFEFF__u2014_/* $VF was: spr▓‼﻿— */() {
      return this.spr_u2031_.spr_u2593__u203C__uFEFF__u2014_/* $VF was: spr▓‼﻿— */() || this.spr_u201D_.spr_u2593__u203C__uFEFF__u2014_/* $VF was: spr▓‼﻿— */();
   }

   @Override
   public boolean spr_u21A1__u2023_/* $VF was: spr↡‣ */() {
      return this.spr_u2031_.spr_u21A1__u2023_/* $VF was: spr↡‣ */() && this.spr_u201D_.spr_u21A1__u2023_/* $VF was: spr↡‣ */();
   }

   public abstract String spr_u2328__u2513_/* $VF was: spr⌨┓ */();
}
