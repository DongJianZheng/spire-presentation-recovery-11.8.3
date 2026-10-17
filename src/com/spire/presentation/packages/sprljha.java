package com.spire.presentation.packages;

import java.util.Iterator;

public class sprljha extends sprveha {
   private sprvoha spr_u2031_;

   public Object spr_u201C__u21AE__uFEFF__u2014_/* $VF was: spr“↮﻿— */(String s) {
      Iterator iterator = this.iterator();

      while (iterator.hasNext()) {
         sprueka sprueka;
         if (sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */((String)(sprueka = (sprueka)iterator.next()).spr_u2447_/* $VF was: spr⑇ */(), s)) {
            return sprueka.spr_u2540_/* $VF was: spr╀ */();
         }
      }

      return null;
   }

   public boolean spr_u2440__u2516_/* $VF was: spr⑀┖ */(String s) {
      Iterator iterator = this.iterator();

      while (iterator.hasNext()) {
         if (sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */((String)((sprueka)iterator.next()).spr_u2447_/* $VF was: spr⑇ */(), s)) {
            return true;
         }
      }

      return false;
   }

   public sprveha spr_u2529__u21AE__uFEFF__u2014_/* $VF was: spr┩↮﻿— */() {
      return this;
   }

   public sprvoha spr_u2531__u2042_/* $VF was: spr┱⁂ */() {
      return this.spr_u2031_;
   }

   public void spr_u215E__u21AE__uFEFF__u2014_/* $VF was: spr⅞↮﻿— */(String s, sprtnha sprtnha) {
      super.spr_u3028__u00AC_/* $VF was: spr〨¬ */(new sprueka<>(s, sprtnha));
   }

   public sprljha(sprvoha sprvoha) {
      this.spr_u2031_ = sprvoha;
   }
}
