package com.spire.presentation.packages;

public class sprhgha extends sprkcha {
   private int spr_u201D_;
   private boolean spr_u2031_;

   @Override
   public sprxxga spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */() {
      return new sprhgha(this);
   }

   public sprhgha(sprnaha sprnaha) {
      super(sprnaha);
   }

   @Override
   public boolean spr_u251C__u21A1__uFEFF__u2014_/* $VF was: spr├↡﻿— */() {
      if (this.spr_u2031_) {
         return false;
      }

      if (this.spr_u257A__u2518_/* $VF was: spr╺┘ */() == 0) {
         return true;
      }

      if (this.spr_u203C_.spr_u322E__u20DE__u06E9__uFEFF__u2014_/* $VF was: spr㈮⃞۩﻿— */()) {
         this.spr_u201D_++;
         return true;
      }

      for (sprhgha sprhgha = this; sprhgha.spr_u201D_ != 0; this.spr_u201D_--) {
         if (this.spr_u203C_.spr_u252F__uFE3B__uFEFF__u2014_/* $VF was: spr┯︻﻿— */()) {
            return true;
         }

         if (!this.spr_u203C_.spr_u322B__u20E1__u06E9__uFEFF__u2014_/* $VF was: spr㈫⃡۩﻿— */()) {
            throw new sprmxga(
               new StringBuilder()
                  .insert(
                     0,
                     sprnas.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                        "pPAWVKG\u0005]JW@\u0013L@\u0005A@^JE@W\u0005DMZIV\u0005ZQ\u0013V[JFIW\u0005]JG\u0005Q@\u001f\u0005\\W\u0013Q[@A@\u0013DA@\u0013V\\HV\u0005QPTV\u0013L]\u0005GMV\u0005kuRQ[kRSZBRQ\\W\u0013L^U_@^@]QRQZJ]\u0005PIRV@\u001f\u0013"
                     )
                  )
                  .append(sprriia.spr_u233E__u2022_/* $VF was: spr⌾• */(this.spr_u203C_))
                  .toString()
            );
         }

         sprhgha = this;
      }

      this.spr_u2031_ = true;
      return false;
   }
}
