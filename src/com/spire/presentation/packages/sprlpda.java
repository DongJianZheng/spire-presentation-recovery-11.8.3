package com.spire.presentation.packages;

public class sprlpda implements sprmja {
   private Object spr_u201C_;
   private sprljda spr_u2018_;
   private sprcqq spr_u2020_;
   private int spr_u2026_;
   private boolean spr_u203C_;
   private sprcnha spr_u201D_;
   private Object spr_u2031_ = new Object();

   public boolean spr_u2508__u215B_/* $VF was: spr┈⅛ */() {
      return !this.spr_u253D__u2018_/* $VF was: spr┽‘ */() ? false : null != this.spr_u2020_;
   }

   public void spr_u250F__u215C_/* $VF was: spr┏⅜ */(sprcqq sprcqq) {
      synchronized (this.spr_u2031_) {
         if (!this.spr_u203C_) {
            this.spr_u203C_ = true;
            if (this.spr_u201D_ != null) {
               this.spr_u201D_.spr_u2247__u21C7__uFEFF__u2014_/* $VF was: spr≇⇇﻿— */();
            }

            if (this.spr_u2018_ != null) {
               this.spr_u2018_.spr_u2476__u215C_/* $VF was: spr⑶⅜ */(this, null, null);
            }

            this.spr_u2020_ = sprcqq;
         }
      }
   }

   public sprcqq spr_u251A__u215C_/* $VF was: spr┚⅜ */() {
      return this.spr_u2020_;
   }

   @Override
   public boolean spr_u2327__u2019_/* $VF was: spr⌧’ */() {
      return false;
   }

   @Override
   public sprojha spr_u254B__u2019_/* $VF was: spr╋’ */() {
      synchronized (this.spr_u2031_) {
         if (this.spr_u201D_ == null) {
            this.spr_u201D_ = new sprcnha(this.spr_u203C_);
         }
      }

      return this.spr_u201D_;
   }

   @Override
   public boolean spr_u253D__u2018_/* $VF was: spr┽‘ */() {
      synchronized (this.spr_u2031_) {
         return this.spr_u203C_;
      }
   }

   @Override
   public Object spr_u233C__u2019_/* $VF was: spr⌼’ */() {
      return this.spr_u201C_;
   }

   public void spr_u2515__u215D_/* $VF was: spr┕⅝ */(int i) {
      this.spr_u2026_ = i;
   }

   public int spr_u244A__u21A0_/* $VF was: spr⑊↠ */() {
      return this.spr_u2026_;
   }

   public sprlpda(sprljda sprljda, Object object, int i) {
      this.spr_u2018_ = sprljda;
      this.spr_u201C_ = object;
      this.spr_u2026_ = i;
   }

   public void spr_u2022__u215C_/* $VF was: spr•⅜ */() {
      this.spr_u250F__u215C_/* $VF was: spr┏⅜ */(null);
   }
}
