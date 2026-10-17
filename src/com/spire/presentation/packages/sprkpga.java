package com.spire.presentation.packages;

import java.util.Iterator;

public class sprkpga extends sprpjga {
   private String spr_u2026_;
   private boolean spr_u203C_;
   private sprryga spr_u201D_;
   private sprppga spr_u2031_;

   public void spr_u250A__u2022__uFEFF__u2014_/* $VF was: spr┊•﻿— */(Object object, Object object1) {
      spr_u06E9__u2022__uFEFF__u2014_/* $VF was: spr۩•﻿— */(object, this.spr_u2026_, object1);
   }

   public String spr_u232D__u2031__uFEFF__u2014_/* $VF was: spr⌭‱﻿— */() {
      return this.spr_u2026_;
   }

   public boolean spr_u2327__u2022__uFEFF__u2014_/* $VF was: spr⌧•﻿— */() {
      return this.spr_u203C_;
   }

   public void spr_u2543__u2022__uFEFF__u2014_/* $VF was: spr╃•﻿— */(sprryga sprryga) {
      this.spr_u201D_ = sprryga;
   }

   public sprciga spr_u258A__u2031__uFEFF__u2014_/* $VF was: spr▊‱﻿— */(Object object, Object object1) {
      if (this.spr_u2031_.size() == 1) {
         return (sprciga)this.spr_u2031_.spr_u232C__u00A9_/* $VF was: spr⌬© */(0);
      }

      if (this.spr_u2026_ != null) {
         Object object2 = spr_u2582__u2521_/* $VF was: spr▂┡ */(object, this.spr_u2026_);

         for (Object __recoveredObject35 : this.spr_u2031_) { sprciga sprcigax = (sprciga)__recoveredObject35;
            if (spresca.spr_u258F__u2157_/* $VF was: spr▏⅗ */(object2.getClass()).spr_u2042__u222F__uFEFF__u2014_/* $VF was: spr⁂∯﻿— */()) {
               if (sprcigax.spr_u2538__u2022__uFEFF__u2014_/* $VF was: spr┸•﻿— */() != null
                  && sprcigax.spr_u2538__u2022__uFEFF__u2014_/* $VF was: spr┸•﻿— */().equals(((sprjeq)object2).spr_u25A7__u2530_/* $VF was: spr▧┰ */())) {
                  return sprcigax;
               }
            } else if (sprcigax.spr_u2538__u2022__uFEFF__u2014_/* $VF was: spr┸•﻿— */() != null && sprcigax.spr_u2538__u2022__uFEFF__u2014_/* $VF was: spr┸•﻿— */().equals(object2)) {
               return sprcigax;
            }
         }
      } else {
         if (object1 == null) {
            return (sprciga)this.spr_u2031_.spr_u232C__u00A9_/* $VF was: spr⌬© */(0);
         }

         Iterator iterator = this.spr_u2031_.iterator();

         while (iterator.hasNext()) {
            sprciga sprciga;
            if ((sprciga = (sprciga)iterator.next()).spr_u2500__u2022__uFEFF__u2014_/* $VF was: spr─•﻿— */().spr_u2583_/* $VF was: spr▃ */().spr_u2021__u2242__uFEFF__u2014_/* $VF was: spr‡≂﻿— */(object1)) {
               return sprciga;
            }
         }
      }

      return null;
   }

   public sprppga spr_u25A7__u2031__uFEFF__u2014_/* $VF was: spr▧‱﻿— */() {
      if (this.spr_u2031_ == null) {
         this.spr_u2031_ = new sprppga();
      }

      return this.spr_u2031_;
   }

   public sprryga spr_u2591__u2031__uFEFF__u2014_/* $VF was: spr░‱﻿— */() {
      return this.spr_u201D_;
   }

   public void spr_u2584__u2031__uFEFF__u2014_/* $VF was: spr▄‱﻿— */(sprppga sprppga) {
      this.spr_u2031_ = sprppga;
   }

   @Override
   public boolean spr_u203B__u2022__uFEFF__u2014_/* $VF was: spr※•﻿— */() {
      Iterator iterator = this.spr_u25A7__u2031__uFEFF__u2014_/* $VF was: spr▧‱﻿— */().iterator();

      while (iterator.hasNext()) {
         if (((sprciga)iterator.next()).spr_u203C__u2019_/* $VF was: spr‼’ */()) {
            return true;
         }
      }

      return false;
   }

   public void spr_u222D__u2022__uFEFF__u2014_/* $VF was: spr∭•﻿— */(String s) {
      this.spr_u2026_ = s;
   }

   public void spr_u2592__u2031__uFEFF__u2014_/* $VF was: spr▒‱﻿— */(boolean i) {
      this.spr_u203C_ = (boolean)i;
   }
}
