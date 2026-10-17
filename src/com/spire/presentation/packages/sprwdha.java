package com.spire.presentation.packages;

public class sprwdha {
   private String spr_u2020_;
   public String spr_u2026_;
   public String spr_u203C_;
   public String spr_u201D_;
   public int spr_u2031_;

   @Override
   public int hashCode() {
      return this.spr_u2031_;
   }

   public void spr_u253D__uFE3B__uFEFF__u2014_/* $VF was: spr┽︻﻿— */(String s, String s1, String s2) {
      this.spr_u2026_ = s;
      this.spr_u203C_ = s1;
      this.spr_u201D_ = s2;
      this.spr_u2031_ = s1.hashCode() + (s.length() > 0 ? s.hashCode() : 0);
   }

   @Override
   public boolean equals(Object object) {
      sprwdha sprwdha = object instanceof sprwdha ? (sprwdha)object : null;
      return sprwdha != null
         && sprwdha.spr_u2031_ == this.spr_u2031_
         && sprriia.spr_u250F__u2242__uFEFF__u2014_/* $VF was: spr┏≂﻿— */(sprwdha.spr_u203C_, this.spr_u203C_)
         && sprriia.spr_u250F__u2242__uFEFF__u2014_/* $VF was: spr┏≂﻿— */(sprwdha.spr_u201D_, this.spr_u201D_)
         && sprriia.spr_u250F__u2242__uFEFF__u2014_/* $VF was: spr┏≂﻿— */(sprwdha.spr_u2026_, this.spr_u2026_);
   }

   public String spr_u2511__uFE3C__uFEFF__u2014_/* $VF was: spr┑︼﻿— */(spryzga spryzga) {
      if (this.spr_u2020_ == null) {
         this.spr_u2020_ = spryzga.spr_u2579__uFE3B__uFEFF__u2014_/* $VF was: spr╹︻﻿— */(this.spr_u2026_, this.spr_u203C_);
      }

      return this.spr_u2020_;
   }

   public sprwdha(String s, String s1, String s2) {
      this.spr_u253D__uFE3B__uFEFF__u2014_/* $VF was: spr┽︻﻿— */(s, s1, s2);
   }
}
