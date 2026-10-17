package com.spire.presentation.packages;

public class sprmpha extends sprnrga {
   private boolean spr_u2020_;
   private String spr_u2026_;
   private String spr_u203C_;
   private boolean spr_u201D_;
   private boolean spr_u2031_;

   public sprmpha(String s, boolean i, sprpbha[] asprpbha, boolean j, boolean k, String s1, sprvfia[] asprvfia) {
      super(s1, asprvfia);
      this.spr_u203C_ = s;
      this.spr_u2031_ = (boolean)i;
      this.spr_u2020_ = (boolean)j;
      this.spr_u201D_ = (boolean)k;
      sprghha sprghha;
      (sprghha = new sprghha()).spr_u253F__u2523_/* $VF was: spr┿┣ */(sprmija.spr_u2525__u21C7__uFEFF__u2014_/* $VF was: spr┥⇇﻿— */(asprpbha.length, sprvfja.spr_u2042__u2243__uFEFF__u2014_/* $VF was: spr⁂≃﻿— */()));
      sprpbha[] asprpbha1 = asprpbha;
      int l = asprpbha1.length;

      int i1;
      for (int j1 = i1 = 0; j1 < l; j1 = i1) {
         asprpbha1[i1++].spr_u25CD__uFE3B__uFEFF__u2014_/* $VF was: spr◍︻﻿— */(sprghha);
      }

      this.spr_u2026_ = sprghha.toString();
   }

   @Override
   public boolean equals(Object object) {
      sprmpha sprmpha = object instanceof sprmpha ? (sprmpha)object : null;
      if (sprmpha == null) {
         return false;
      } else if (this.spr_u201D_ = sprmpha.spr_u201D_) {
         return false;
      } else if (!sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(this.spr_u203C_, sprmpha.spr_u203C_)) {
         return false;
      } else if (this.spr_u2031_ != sprmpha.spr_u2031_) {
         return false;
      } else {
         return !sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(this.spr_u2026_, sprmpha.spr_u2026_) ? false : super.spr_u222B__u2022__uFEFF__u2014_/* $VF was: spr∫•﻿— */(sprmpha);
      }
   }

   @Override
   public int hashCode() {
      return this.spr_u2026_.hashCode();
   }
}
