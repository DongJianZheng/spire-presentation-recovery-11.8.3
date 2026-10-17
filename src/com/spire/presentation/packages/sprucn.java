package com.spire.presentation.packages;

import java.io.IOException;

public class sprucn extends sprtvm {
   private final boolean spr_u2031_;

   @Override
   public sprco spr_u3027__uFEFF__u2014_/* $VF was: spr〧﻿— */(boolean i, int j) throws IOException {
      if (i) {
         if (!this.spr_u2031_) {
            throw new IOException(
               sprzbs.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "4<\u0001(\u0018'\u00180Q0\u0010#\u0002d\u001c1\u00020Q&\u0014d\u0012+\u001f7\u00056\u0004'\u0005!\u0015dY7\u0014!Q\u001c_rHtQ|_uEjCm"
               )
            );
         } else {
            return this.spr_u203C_.spr_u00AE__u2502_/* $VF was: spr®│ */(j);
         }
      } else {
         return this.spr_u2031_ ? this.spr_u203C_.spr_u25D0__u2502_/* $VF was: spr◐│ */(j) : this.spr_u203C_.spr_u2544__u2502_/* $VF was: spr╄│ */(j);
      }
   }

   public sprucn(int i, int j, boolean k, sprden sprden) {
      super(i, j, sprden);
      this.spr_u2031_ = (boolean)k;
   }

   @Override
   public sprco spr_u251E__u2013_/* $VF was: spr┞– */() throws IOException {
      if (!this.spr_u2031_) {
         throw new IOException(
            sprhbh.spr_u2156__u201C_/* $VF was: spr⅖“ */("I[|Oe@eW,WmD\u007f\u0003aV\u007fW,Ai\u0003oLbPxQy@xFh\u0003$PiF,{\"\u00155\u0013,\u001b\"\u00128\r>\n")
         );
      } else {
         return this.spr_u203C_.spr_u2500__uFEFF__u2014_/* $VF was: spr─﻿— */();
      }
   }

   @Override
   public sprju spr_u2553__u2013_/* $VF was: spr╓– */() throws IOException {
      if (!this.spr_u2031_) {
         throw new IOException(
            sprzbs.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "4<\u0001(\u0018'\u00180Q0\u0010#\u0002d\u001c1\u00020Q&\u0014d\u0012+\u001f7\u00056\u0004'\u0005!\u0015dY7\u0014!Q\u001c_rHtQ|_uEjCm"
            )
         );
      } else {
         return this.spr_u203C_.spr_u257B__u2502_/* $VF was: spr╻│ */();
      }
   }

   @Override
   public sprju spr_u201C__u2013_/* $VF was: spr“– */(int i, int j) throws IOException {
      return new sprucn(i, j, this.spr_u2031_, this.spr_u203C_);
   }

   @Override
   public com.spire.presentation.packages.sprxgf spr_u2510__uFEFF__u2014_() throws java.io.IOException {
      com.spire.presentation.packages.sprden recoveredValue0 = ((com.spire.presentation.packages.sprtvm)(this)).spr_u203C_;
      int recoveredValue1 = ((com.spire.presentation.packages.sprtvm)(this)).spr_u201D_;
      int recoveredValue2 = ((com.spire.presentation.packages.sprtvm)(this)).spr_u2031_;
      boolean recoveredValue3 = ((com.spire.presentation.packages.sprucn)(this)).spr_u2031_;
      com.spire.presentation.packages.sprxgf recoveredValue4 = ((com.spire.presentation.packages.sprden)(recoveredValue0)).spr_u3180__u2502_((int)(recoveredValue1), (int)(recoveredValue2), (boolean)(recoveredValue3));
      return (com.spire.presentation.packages.sprxgf)(recoveredValue4);
   }
}
