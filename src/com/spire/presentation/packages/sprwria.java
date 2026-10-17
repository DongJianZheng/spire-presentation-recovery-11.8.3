package com.spire.presentation.packages;

public class sprwria implements sprmja {
   private sprljda spr_u00B6_;
   private sprcqq spr_u201C_;
   private sprcnha spr_u2018_;
   private sprhtia spr_u2020_;
   private boolean spr_u2026_;
   private Object spr_u203C_;
   private boolean spr_u201D_;
   public static sprauda spr_u2031_ = new sprfuia();

   public sprcqq spr_u2533__uFEFF__u2014_/* $VF was: spr┳﻿— */() {
      return this.spr_u201C_;
   }

   public void spr_u3027__u2327__uFEFF__u2014_/* $VF was: spr〧⌧﻿— */(boolean i, sprhtia sprhtia) {
      this.spr_u2516__u2327__uFEFF__u2014_/* $VF was: spr┖⌧﻿— */((boolean)i, sprhtia, null);
   }

   @Override
   public boolean spr_u2327__u2019_/* $VF was: spr⌧’ */() {
      return this.spr_u201D_;
   }

   @Override
   public sprojha spr_u254B__u2019_/* $VF was: spr╋’ */() {
      synchronized (this) {
         if (this.spr_u2018_ == null) {
            this.spr_u2018_ = new sprcnha(this.spr_u2026_);
         }
      }

      return this.spr_u2018_;
   }

   @Override
   public boolean spr_u253D__u2018_/* $VF was: spr┽‘ */() {
      synchronized (this) {
         return this.spr_u2026_;
      }
   }

   public sprwria(sprljda sprljda, Object object) {
      this.spr_u00B6_ = sprljda;
      this.spr_u203C_ = object;
   }

   @Override
   public Object spr_u233C__u2019_/* $VF was: spr⌼’ */() {
      return this.spr_u203C_;
   }

   public static void spr_u2538__u2327__uFEFF__u2014_/* $VF was: spr┸⌧﻿— */(Object object) {
      sprwria sprwria;
      (sprwria = (sprwria)object).spr_u00B6_.spr_u222B__u215C_/* $VF was: spr∫⅜ */(sprwria);
   }

   public void spr_u2544__u224B__uFEFF__u2014_/* $VF was: spr╄≋﻿— */(boolean i, sprcqq sprcqq) {
      this.spr_u2516__u2327__uFEFF__u2014_/* $VF was: spr┖⌧﻿— */((boolean)i, null, sprcqq);
   }

   public sprhtia spr_u250E__u2122_/* $VF was: spr┎™ */() {
      return this.spr_u2020_;
   }

   public void spr_u2516__u2327__uFEFF__u2014_/* $VF was: spr┖⌧﻿— */(boolean i, sprhtia sprhtia, sprcqq sprcqq) {
      this.spr_u201D_ = (boolean)i;
      this.spr_u2020_ = sprhtia;
      this.spr_u201C_ = sprcqq;
      synchronized (this) {
         if (this.spr_u2026_) {
            return;
         }

         this.spr_u2026_ = true;
         if (this.spr_u2018_ != null) {
            this.spr_u2018_.spr_u2247__u21C7__uFEFF__u2014_/* $VF was: spr≇⇇﻿— */();
         }
      }

      if (this.spr_u00B6_ != null) {
         sprimha.spr_u251B__u21C7__uFEFF__u2014_/* $VF was: spr┛⇇﻿— */(spr_u2031_, this);
      }
   }
}
