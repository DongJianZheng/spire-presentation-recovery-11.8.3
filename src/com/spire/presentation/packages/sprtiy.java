package com.spire.presentation.packages;

import java.awt.Color;

public class sprtiy implements sprkq, Cloneable {
   public short spr_uFE34_;
   public sprmqja spr_u2042_;
   public long spr_u2030_ = 0L;
   public short spr_uFE3C_;
   public short spr_u2023_;
   public short spr_u2013_;
   public short spr_uFEFF__u2014_;
   public short spr_u00AC_;
   public short spr_uFE3B_;
   public short spr_u203B_;
   public boolean spr_u00A7_;
   public short spr_u2046_;
   public int spr_u2122_;
   public short spr_u2021_;
   public short spr_u2022_;
   public short spr_u00AE_;
   public long spr_u00A9_;
   public int spr_u2019_ = 0;
   public boolean spr_u00B6_;
   public short spr_u201C_;
   public int spr_u2018_;
   public short spr_u2020_;
   public short spr_u2026_;
   public short spr_u203C_ = -1;
   public short spr_u201D_;
   public short spr_u2031_ = -1;

   public sprtiy() {
      this.spr_u2013_ = -1;
      this.spr_u2042_ = sprmqja.spr_u2031__u233E__uFEFF__u2014_/* $VF was: spr‱⌾﻿— */(Color.BLACK);
      this.spr_u2018_ = 3;
      this.spr_u00A7_ = true;
      this.spr_uFE3B_ = -1;
      this.spr_u00AE_ = -1;
      this.spr_u201C_ = -1;
      this.spr_uFEFF__u2014_ = -1;
      this.spr_u2020_ = -1;
      this.spr_u2023_ = -1;
      this.spr_u201D_ = -1;
      this.spr_u00B6_ = false;
      this.spr_u2026_ = -2;
      this.spr_u203B_ = -1;
      this.spr_u2122_ = 0;
      this.spr_uFE3C_ = -1;
      this.spr_uFE34_ = -1;
      this.spr_u2046_ = -1;
   }

   @Override
   public Object spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */() {
      return this.spr_u201C__u2503_/* $VF was: spr“┃ */();
   }

   public Object spr_u201C__u2503_/* $VF was: spr“┃ */() {
      try {
         return this.clone();
      } catch (CloneNotSupportedException clonenotsupportedexception) {
         throw new IllegalStateException(clonenotsupportedexception);
      }
   }
}
