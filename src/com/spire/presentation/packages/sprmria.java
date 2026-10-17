package com.spire.presentation.packages;

public class sprmria {
   private sprspga spr_u203C_;
   private sprspga spr_u201D_;
   private boolean spr_u2031_;

   @Override
   public int hashCode() {
      byte b0 = 23;
      return ((23 * 31 + (this.spr_u2031_ ? 1 : 0)) * 31 + this.spr_u203C_.hashCode()) * 31 + (this.spr_u201D_ != null ? this.spr_u201D_.hashCode() : 0);
   }

   

   public sprspga spr_u250A__u21C7_/* $VF was: spr┊⇇ */() {
      return this.spr_u203C_;
   }

   public boolean spr_u25D0__u224B__uFEFF__u2014_/* $VF was: spr◐≋﻿— */() {
      return this.spr_u201D_ != null;
   }

   public boolean spr_u258D__u224C__uFEFF__u2014_/* $VF was: spr▍≌﻿— */() {
      return this.spr_u2031_;
   }

   @Override
   public boolean equals(Object object) {
      sprmria sprmria = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(object, sprmria.class);
      if (object == null) {
         return false;
      } else if (!this.spr_u203C_.equals(sprmria.spr_u203C_)) {
         return false;
      } else {
         return this.spr_u2031_ != sprmria.spr_u2031_ || this.spr_u25D0__u224B__uFEFF__u2014_/* $VF was: spr◐≋﻿— */() != sprmria.spr_u25D0__u224B__uFEFF__u2014_/* $VF was: spr◐≋﻿— */()
            ? false
            : !this.spr_u25D0__u224B__uFEFF__u2014_/* $VF was: spr◐≋﻿— */() || this.spr_u201D_.equals(sprmria.spr_u201D_);
      }
   }


   public sprmria(com.spire.presentation.packages.sprspga arg0, com.spire.presentation.packages.sprspga arg1, boolean arg2) {
      super();
      this.spr_u203C_ = arg0;
      this.spr_u201D_ = arg1;
      this.spr_u2031_ = arg2;
      return;
   }
}
