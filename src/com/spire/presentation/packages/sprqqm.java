package com.spire.presentation.packages;

import java.io.IOException;

public class sprqqm {
   private sprqp spr_u2026_;
   private boolean spr_u203C_;
   private sprktm spr_u201D_;
   private sprco spr_u2031_;

   public sprqqm(sprqp sprqp) throws IOException {
      this.spr_u2026_ = sprqp;
      this.spr_u201D_ = sprktm.spr_u2531__u201C_/* $VF was: spr┱“ */(sprqp.spr_u2500__uFEFF__u2014_/* $VF was: spr─﻿— */());
   }

   public sprzy spr_u06E9__u21A0_/* $VF was: spr۩↠ */() throws IOException {
      if (!this.spr_u203C_) {
         this.spr_u2595__u21A0_/* $VF was: spr▕↠ */();
      }

      if (this.spr_u2031_ == null) {
         this.spr_u2031_ = this.spr_u2026_.spr_u2500__uFEFF__u2014_/* $VF was: spr─﻿— */();
      }

      sprzy sprzy = (sprzy)this.spr_u2031_;
      this.spr_u2031_ = null;
      return sprzy;
   }

   public sprepm spr_u233E__u222B_/* $VF was: spr⌾∫ */() throws IOException {
      if (this.spr_u2031_ == null) {
         this.spr_u2031_ = this.spr_u2026_.spr_u2500__uFEFF__u2014_/* $VF was: spr─﻿— */();
      }

      if (this.spr_u2031_ != null) {
         sprqp sprqp = (sprqp)this.spr_u2031_;
         this.spr_u2031_ = null;
         return new sprepm(sprqp);
      } else {
         return null;
      }
   }

   public sprzy spr_u25A5__u222B_/* $VF was: spr▥∫ */() throws IOException {
      if (this.spr_u2031_ == null) {
         this.spr_u2031_ = this.spr_u2026_.spr_u2500__uFEFF__u2014_/* $VF was: spr─﻿— */();
      }

      if (this.spr_u2031_ != null) {
         sprju sprju = (sprju)this.spr_u2031_;
         this.spr_u2031_ = null;
         return (sprzy)sprvan.spr_u2447__u2502_/* $VF was: spr⑇│ */(sprju, 1, false, 17);
      } else {
         return null;
      }
   }

   public sprpnm spr_u2595__u21A0_/* $VF was: spr▕↠ */() throws IOException {
      this.spr_u203C_ = true;
      if (this.spr_u2031_ == null) {
         this.spr_u2031_ = this.spr_u2026_.spr_u2500__uFEFF__u2014_/* $VF was: spr─﻿— */();
      }

      sprju sprju;
      if (this.spr_u2031_ instanceof sprju && (sprju = (sprju)this.spr_u2031_).spr_u00AE__u00AC_/* $VF was: spr®¬ */(0)) {
         sprqp sprqp = (sprqp)sprju.spr_u3027__uFEFF__u2014_/* $VF was: spr〧﻿— */(false, 16);
         this.spr_u2031_ = null;
         return sprpnm.spr_u2531__u201C_/* $VF was: spr┱“ */(sprqp.spr_u2510__uFEFF__u2014_/* $VF was: spr┐﻿— */());
      } else {
         return null;
      }
   }

   public sprktm spr_u201D_/* $VF was: spr” */() {
      return this.spr_u201D_;
   }
}
