package com.spire.presentation.packages;

public class spregia implements sprbwa {
   private spriiia spr_u2026_;
   private sprcfia spr_u203C_;
   private boolean spr_u201D_;
   private sprgtja spr_u2031_ = new sprgtja();

   @Override
   public spriiia spr_u2555__u201C_/* $VF was: spr╕“ */() {
      return this.spr_u2026_;
   }

   @Override
   public sprgtja spr_u2533__u201C_/* $VF was: spr┳“ */() {
      return this.spr_u2031_;
   }

   public spregia(spriiia spriiia) {
      this.spr_u2581__u2243__uFEFF__u2014_/* $VF was: spr▁≃﻿— */(spriiia);
      sprgtja.spr_u258A__u2440__uFEFF__u2014_/* $VF was: spr▊⑀﻿— */().spr_u2328__u2440__uFEFF__u2014_/* $VF was: spr⌨⑀﻿— */(this.spr_u2031_);
      this.spr_u25A2__u2243__uFEFF__u2014_/* $VF was: spr▢≃﻿— */(new sprcfia(this, spriiia.spr_u2545__u2243__uFEFF__u2014_/* $VF was: spr╅≃﻿— */(spriiia)));
   }

   @Override
   public sprcsia spr_u2013__u201D_/* $VF was: spr–” */() {
      return spriiia.spr_u2545__u2243__uFEFF__u2014_/* $VF was: spr╅≃﻿— */(this.spr_u2555__u201C_/* $VF was: spr╕“ */());
   }

   @Override
   public boolean spr_u252D__u201C_/* $VF was: spr┭“ */() {
      return this.spr_u201D_;
   }

   @Override
   public boolean spr_u2440__u201C_/* $VF was: spr⑀“ */() {
      synchronized (this.spr_u2013__u201D_/* $VF was: spr–” */()) {
         if (this.spr_u201D_) {
            return false;
         }

         this.spr_u201D_ = true;
         sprgtja.spr_u2517__u2440__uFEFF__u2014_/* $VF was: spr┗⑀﻿— */(
               sprgtja.spr_u258A__u2440__uFEFF__u2014_/* $VF was: spr▊⑀﻿— */(), sprfoha.spr_u2021__u21C7__uFEFF__u2014_/* $VF was: spr‡⇇﻿— */(spresca.spr_u224B__u2157_/* $VF was: spr≋⅗ */(3650, 9))
            )
            .spr_u2328__u2440__uFEFF__u2014_/* $VF was: spr⌨⑀﻿— */(this.spr_u2031_);
         return true;
      }
   }

   @Override
   public void spr_u2120__u201C_/* $VF was: spr℠“ */() {
      synchronized (this.spr_u2013__u201D_/* $VF was: spr–” */()) {
         this.spr_u201D_ = false;
         sprgtja.spr_u258A__u2440__uFEFF__u2014_/* $VF was: spr▊⑀﻿— */().spr_u2328__u2440__uFEFF__u2014_/* $VF was: spr⌨⑀﻿— */(this.spr_u2031_);
      }
   }

   public sprcfia spr_u2159__u2536_/* $VF was: spr⅙┶ */() {
      return this.spr_u203C_;
   }

   private void spr_u2581__u2243__uFEFF__u2014_(com.spire.presentation.packages.spriiia arg0) {
      this.spr_u2026_ = arg0;
      return;
   }

   private void spr_u25A2__u2243__uFEFF__u2014_(com.spire.presentation.packages.sprcfia arg0) {
      this.spr_u203C_ = arg0;
      return;
   }
}
