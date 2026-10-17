package com.spire.presentation.packages;

import java.util.Iterator;

public final class sprqpia extends sprnxia implements sprxt {
   private boolean spr_u2031_;

   public void spr_u232E__u25A8_/* $VF was: spr⌮▨ */() {
      if (this.spr_u2031_) {
         throw new sprofia(sprriia.spr_u233E__u2022_/* $VF was: spr⌾• */(this).spr_u2551__u250C_/* $VF was: spr║┌ */());
      }

      super.clear();
   }

   public void spr_u233E__u2328__uFEFF__u2014_/* $VF was: spr⌾⌨﻿— */(int i, sprvria sprvria) {
      if (this.spr_u2031_) {
         throw new sprofia(sprriia.spr_u233E__u2022_/* $VF was: spr⌾• */(this).spr_u2551__u250C_/* $VF was: spr║┌ */());
      }

      if (sprvria == null) {
         throw new sprkyja("item");
      }

      super.spr_u2328__u00A9_/* $VF was: spr⌨© */(i, sprvria);
   }

   @Override
   public void dispose() {
      if (!this.spr_u2031_) {
         Iterator iterator;
         for (Iterator iterator1 = iterator = this.iterator(); iterator1.hasNext(); iterator1 = iterator) {
            ((sprvria)iterator.next()).dispose();
         }

         super.clear();
         this.spr_u2031_ = true;
      }

      sprxcja.spr_u2526__u232C__uFEFF__u2014_/* $VF was: spr┦⌬﻿— */(this);
   }

   public void spr_u251E__u2247__uFEFF__u2014_/* $VF was: spr┞≇﻿— */(int i) {
      if (this.spr_u2031_) {
         throw new sprofia(sprriia.spr_u233E__u2022_/* $VF was: spr⌾• */(this).spr_u2551__u250C_/* $VF was: spr║┌ */());
      }

      super.spr_u233B__u00A9_/* $VF was: spr⌻© */(i);
   }

   public void spr_u2476__u2247__uFEFF__u2014_/* $VF was: spr⑶≇﻿— */(int i, sprvria sprvria) {
      if (this.spr_u2031_) {
         throw new sprofia(sprriia.spr_u233E__u2022_/* $VF was: spr⌾• */(this).spr_u2551__u250C_/* $VF was: spr║┌ */());
      }

      if (sprvria == null) {
         throw new sprkyja("item");
      }

      super.spr_u2530__u25A5_/* $VF was: spr┰▥ */(i, sprvria);
   }

   public void spr_u2530__u25A5_(int arg0, java.lang.Object arg1) {
      com.spire.presentation.packages.sprvria recoveredValue0 = (com.spire.presentation.packages.sprvria)((java.lang.Object)(arg1));
      ((com.spire.presentation.packages.sprqpia)(this)).spr_u2476__u2247__uFEFF__u2014_((int)(arg0), (com.spire.presentation.packages.sprvria)(recoveredValue0));
      return;
   }

   public void spr_u2328__u00A9_(int arg0, java.lang.Object arg1) {
      com.spire.presentation.packages.sprvria recoveredValue0 = (com.spire.presentation.packages.sprvria)((java.lang.Object)(arg1));
      ((com.spire.presentation.packages.sprqpia)(this)).spr_u233E__u2328__uFEFF__u2014_((int)(arg0), (com.spire.presentation.packages.sprvria)(recoveredValue0));
      return;
   }

}
