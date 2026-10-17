package com.spire.presentation.packages;

import java.util.Iterator;

public class sprtmga extends sprupga {
   public boolean spr_u2540__u2031__uFEFF__u2014_/* $VF was: spr╀‱﻿— */(String s, String s1) {
      Iterator iterator = this.spr_u25A7__u2031__uFEFF__u2014_/* $VF was: spr▧‱﻿— */().iterator();

      while (iterator.hasNext()) {
         sprciga sprciga;
         if ((sprciga = (sprciga)iterator.next()).spr_u2519__u2031__uFEFF__u2014_/* $VF was: spr┙‱﻿— */()) {
            return true;
         }

         if (sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(sprciga.spr_u2247__u2022__uFEFF__u2014_/* $VF was: spr≇•﻿— */(), s)
            && sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(sprciga.spr_u257B__u2513_/* $VF was: spr╻┓ */(), s1)) {
            return true;
         }
      }

      return false;
   }

   public boolean spr_u2527__u2031__uFEFF__u2014_/* $VF was: spr┧‱﻿— */() {
      Iterator iterator = this.spr_u25A7__u2031__uFEFF__u2014_/* $VF was: spr▧‱﻿— */().iterator();

      while (iterator.hasNext()) {
         if (((sprciga)iterator.next()).spr_u2519__u2031__uFEFF__u2014_/* $VF was: spr┙‱﻿— */()) {
            return true;
         }
      }

      return false;
   }

   public boolean spr_u215B__u2031__uFEFF__u2014_/* $VF was: spr⅛‱﻿— */() {
      return this.spr_u25A7__u2031__uFEFF__u2014_/* $VF was: spr▧‱﻿— */().size() > 0
         && ((sprciga)this.spr_u25A7__u2031__uFEFF__u2014_/* $VF was: spr▧‱﻿— */().spr_u232C__u00A9_/* $VF was: spr⌬© */(0)).spr_u2513__u2031__uFEFF__u2014_/* $VF was: spr┓‱﻿— */();
   }
}
