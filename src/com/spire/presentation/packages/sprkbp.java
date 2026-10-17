package com.spire.presentation.packages;

import java.util.ArrayList;
import java.util.Collections;

@sprtea
public class sprkbp extends sprmhp {
   private sprwvn spr_u2026_;
   private sprwvn spr_u203C_;
   private sprpln spr_u201D_;
   private sprwvn spr_u2031_ = new sprwvn();

   public int spr_u251B__u2528_/* $VF was: spr┛┨ */(sprahp sprahp) {
      sprkbp sprkbp;
      switch (sprahp.spr_u2583_/* $VF was: spr▃ */()) {
         case 1:
            sprkbp = this;


            sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(this.spr_u2031_, sprahp);
            break;
         case 2:
            sprkbp = this;
            sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(this.spr_u203C_, sprahp);
            break;
         case 8:
            sprkbp = this;
            sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(this.spr_u2026_, sprahp);
            break;
         default:
            sprkbp = this;
      }

      return sprkbp.spr_u253C__u2528_/* $VF was: spr┼┨ */(sprahp);
   }

   public boolean spr_u25A1__u2528_/* $VF was: spr□┨ */() {
      return this.spr_u203C_.size() > 0;
   }

   public boolean spr_u25A0__u2520_/* $VF was: spr■┠ */() {
      return this.spr_u2031_.size() > 0;
   }

   public void spr_u2021__u2521_/* $VF was: spr‡┡ */(sprukp sprukp) {
      if (this.spr_u21C7__u2018_/* $VF was: spr⇇‘ */().size() != 0) {
         Collections.sort(this.spr_u21C7__u2018_/* $VF was: spr⇇‘ */(), new sprxfp(sprukp));
         sprwep sprwep = new sprwep();
         sprkdp sprkdp;
         (sprkdp = new sprkdp()).spr_u2556__u2528_/* $VF was: spr╖┨ */(sprwep, this.spr_u21C7__u2018_/* $VF was: spr⇇‘ */());
         this.spr_u21C7__u2018_/* $VF was: spr⇇‘ */().clear();
         sprkdp.spr_u2582__u2528_/* $VF was: spr▂┨ */(this.spr_u21C7__u2018_/* $VF was: spr⇇‘ */(), sprwep);
      }
   }

   public sprahp[] spr_u00B6__u2521_/* $VF was: spr¶┡ */() {
      return (sprahp[])sprovja.spr_u2509__u2444__uFEFF__u2014_/* $VF was: spr┉⑄﻿— */((ArrayList)sprwvn.spr_u233C__u2510_/* $VF was: spr⌼┐ */(this.spr_u2026_), sprahp.class);
   }

   public sprpgp spr_u258F__u2528_/* $VF was: spr▏┨ */() {
      return this.spr_u25A0__u2520_/* $VF was: spr■┠ */() ? ((sprahp)this.spr_u2031_.get(0)).spr_u2590__u2520_/* $VF was: spr▐┠ */() : null;
   }

   public sprahp[] spr_u21C7__u2528_/* $VF was: spr⇇┨ */() {
      return (sprahp[])sprovja.spr_u2509__u2444__uFEFF__u2014_/* $VF was: spr┉⑄﻿— */((ArrayList)sprwvn.spr_u233C__u2510_/* $VF was: spr⌼┐ */(this.spr_u2031_), sprahp.class);
   }

   public sprkbp spr_u2547__u2509_/* $VF was: spr╇┉ */() {
      return (sprkbp)super.spr_u2547__u2509_/* $VF was: spr╇┉ */();
   }

   public int spr_u252A__u2528_/* $VF was: spr┪┨ */(sprahp[] asprahp) {
      int i = -1;
      int j;
      if (asprahp.length > 0) {
         for (int k = j = 0; k < asprahp.length; k = j) {
            i = this.spr_u251B__u2528_/* $VF was: spr┛┨ */(asprahp[j++]);
         }
      }

      return i;
   }

   public sprkbp() {
      this.spr_u203C_ = new sprwvn();
      this.spr_u2026_ = new sprwvn();
   }

   public sprahp spr_u2534_/* $VF was: spr┴ */(int i) {
      return (sprahp)super.spr_u2534_/* $VF was: spr┴ */(i);
   }

   public sprahp[] spr_u2327__u2528_/* $VF was: spr⌧┨ */() {
      return (sprahp[])sprovja.spr_u2509__u2444__uFEFF__u2014_/* $VF was: spr┉⑄﻿— */((ArrayList)sprwvn.spr_u233C__u2510_/* $VF was: spr⌼┐ */(this.spr_u203C_), sprahp.class);
   }

   public sprpln spr_u2158__u2528_/* $VF was: spr⅘┨ */() {
      return this.spr_u201D_;
   }

   public sprpgp spr_u2500__u2528_/* $VF was: spr─┨ */() {
      return this.spr_u25A1__u2528_/* $VF was: spr□┨ */() ? ((sprahp)this.spr_u203C_.get(0)).spr_u2590__u2520_/* $VF was: spr▐┠ */() : null;
   }

   @Override
   public void spr_u3004__u2520_/* $VF was: spr〄┠ */(sprnjp sprnjp) {
      sprnjp.spr_u2247__u2528_/* $VF was: spr≇┨ */(this);
      super.spr_u3004__u2520_/* $VF was: spr〄┠ */(sprnjp);
      sprnjp.spr_u258F__u2520_/* $VF was: spr▏┠ */(this);
   }
}
