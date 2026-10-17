package com.spire.presentation.packages;

import java.awt.image.BufferedImage;

public class sprelea {
   private int spr_u2020_;
   private final BufferedImage spr_u2026_;
   private sprreea spr_u203C_;
   private final sprheea spr_u201D_;
   private boolean spr_u2031_ = false;

   public boolean spr_u2502__u00A9__uFEFF__u2014_/* $VF was: spr│©﻿— */() {
      return this.spr_u2031_;
   }

   public int spr_u257F__u00AC__uFEFF__u2014_/* $VF was: spr╿¬﻿— */() {
      short short1 = this.spr_u203C_.spr_u2018_ == 32 ? 24 : this.spr_u203C_.spr_u2018_;
      return short1 == -1 ? -1 : 1 << short1;
   }

   public sprelea(BufferedImage bufferedimage, sprheea sprheea) {
      this.spr_u2020_ = -1;
      this.spr_u2026_ = bufferedimage;
      this.spr_u201D_ = sprheea;
   }

   public void spr_u2594__u00AC__uFEFF__u2014_/* $VF was: spr▔¬﻿— */(int i) {
      this.spr_u2020_ = i;
   }

   public BufferedImage spr_u2523__u00A7_/* $VF was: spr┣§ */() {
      return this.spr_u2026_;
   }

   public sprelea(BufferedImage bufferedimage, sprheea sprheea, sprreea sprreea) {
      this.spr_u2020_ = -1;
      this.spr_u2026_ = bufferedimage;
      this.spr_u201D_ = sprheea;
      this.spr_u203C_ = sprreea;
   }

   public void spr_u2585__u00AC__uFEFF__u2014_/* $VF was: spr▅¬﻿— */(sprreea sprreea) {
      this.spr_u203C_ = sprreea;
   }

   public int spr_u2507__u00AC__uFEFF__u2014_/* $VF was: spr┇¬﻿— */() {
      return this.spr_u2020_;
   }

   public void spr_u2520__u00AC__uFEFF__u2014_/* $VF was: spr┠¬﻿— */(boolean i) {
      this.spr_u2031_ = (boolean)i;
   }

   public int spr_u250D__u00A9__uFEFF__u2014_/* $VF was: spr┍©﻿— */() {
      return this.spr_u203C_ == null ? -1 : this.spr_u203C_.spr_u2018_;
   }

   public sprheea spr_u2541__u00AC__uFEFF__u2014_/* $VF was: spr╁¬﻿— */() {
      return this.spr_u2541__u00AC__uFEFF__u2014_/* $VF was: spr╁¬﻿— */();
   }

   public boolean spr_u250F__u00AC__uFEFF__u2014_/* $VF was: spr┏¬﻿— */() {
      return this.spr_u203C_ == null ? false : this.spr_u203C_.spr_u2018_ <= 8;
   }

   public int spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() {
      if (this.spr_u203C_ == null) {
         return -1;
      } else {
         return this.spr_u203C_.spr_u2026_ == 0 ? 256 : this.spr_u203C_.spr_u2026_;
      }
   }

   public sprreea spr_u2159__u00AC__uFEFF__u2014_/* $VF was: spr⅙¬﻿— */() {
      return this.spr_u203C_;
   }

   public int spr_u222B__u00AC_/* $VF was: spr∫¬ */() {
      if (this.spr_u203C_ == null) {
         return -1;
      } else {
         return this.spr_u203C_.spr_u203C_ == 0 ? 256 : this.spr_u203C_.spr_u203C_;
      }
   }
}
