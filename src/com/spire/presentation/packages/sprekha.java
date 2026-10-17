package com.spire.presentation.packages;

public abstract class sprekha extends sprboha {
   private sprekha() {
      super();
   }

   public /* synthetic */ sprekha(sprmsha unused) {
      this();
   }

   public abstract boolean spr_u2120__u21AE__uFEFF__u2014_/* $VF was: spr℠↮﻿— */(int i);

   public sprekha spr_u322B__u20E1__u21C7__uFEFF__u2014_/* $VF was: spr㈫⃡⇇﻿— */() {
      return new sprlaia(this);
   }

   @Override
   public boolean spr_uFE3B__u21C7__uFEFF__u2014_/* $VF was: spr︻⇇﻿— */(sprtlha sprtlha) {
      sprtlha.spr_u2031_++;
      sprtlha.spr_u2026_++;
      return this.spr_u2031_.spr_uFE3B__u21C7__uFEFF__u2014_/* $VF was: spr︻⇇﻿— */(sprtlha);
   }

   public sprekha spr_u250A__u21C7__uFEFF__u2014_/* $VF was: spr┊⇇﻿— */(boolean i) {
      return i ? this.spr_u322B__u20E1__u21C7__uFEFF__u2014_/* $VF was: spr㈫⃡⇇﻿— */() : this;
   }

   @Override
   public boolean spr_u201D__u21C6__uFEFF__u2014_/* $VF was: spr”⇆﻿— */(sprmuha sprmuha, int i, CharSequence charsequence) {
      if (i < sprmuha.spr_u00A7_) {
         int j;
         return this.spr_u2120__u21AE__uFEFF__u2014_/* $VF was: spr℠↮﻿— */(j = Character.codePointAt(charsequence, i))
            && this.spr_u2031_.spr_u201D__u21C6__uFEFF__u2014_/* $VF was: spr”⇆﻿— */(sprmuha, i + Character.charCount(j), charsequence);
      } else {
         sprmuha.spr_u2022_ = true;
         return false;
      }
   }
}
