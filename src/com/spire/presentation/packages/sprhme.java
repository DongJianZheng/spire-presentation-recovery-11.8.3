package com.spire.presentation.packages;

import java.io.IOException;

public class sprhme {
   private Object spr_u2020_;
   private boolean spr_u2026_;
   private sprao spr_u203C_;
   private boolean spr_u201D_;
   private sprooe spr_u2031_;

   public sprbl spr_u2521__u21C7_/* $VF was: spr┡⇇ */() throws IOException {
      if (!this.spr_u2026_) {
         throw new IOException(
            sprmwy.spr_u2156__u201C_/* $VF was: spr⅖“ */("@\u0002S$B\u0015S\u0014\u000fN\u0007\u000fF\u0014\u0007\tH\u0013\u0007\u0005B\u0002IGD\u0006K\u000bB\u0003\t")
         );
      }

      this.spr_u201D_ = true;
      if (this.spr_u2020_ == null) {
         this.spr_u2020_ = this.spr_u203C_.spr_u2500__uFEFF__u2014_/* $VF was: spr─﻿— */();
      }

      if (this.spr_u2020_ instanceof sprhg && ((sprhg)this.spr_u2020_).spr_u2502__uFEFF__u2014_/* $VF was: spr│﻿— */() == 1) {
         sprbl sprbl = (sprbl)((sprhg)this.spr_u2020_).spr_u224C__uFEFF__u2014_/* $VF was: spr≌﻿— */(17, false);
         this.spr_u2020_ = null;
         return sprbl;
      } else {
         return null;
      }
   }

   public sprbl spr_u25A8__u21A1_/* $VF was: spr▨↡ */() throws IOException {
      if (this.spr_u2026_ && this.spr_u201D_) {
         if (this.spr_u2020_ == null) {
            this.spr_u2020_ = this.spr_u203C_.spr_u2500__uFEFF__u2014_/* $VF was: spr─﻿— */();
         }

         return (sprbl)this.spr_u2020_;
      } else {
         throw new IOException(sprdih.spr_u2156__u201C_/* $VF was: spr⅖“ */("CGPaAPPQ\f\u000b\u0004CJF\u000bMV\u0002CGPaVNW\n\r\u0002LCW\u0002JMP\u0002FGAL\u0004AENHG@\f"));
      }
   }

   public sprgre spr_u2579__u21C6_/* $VF was: spr╹⇆ */() throws IOException {
      return new sprgre((sprao)this.spr_u203C_.spr_u2500__uFEFF__u2014_/* $VF was: spr─﻿— */());
   }

   public sprbl spr_u233B__u2021_/* $VF was: spr⌻‡ */() throws IOException {
      this.spr_u2026_ = true;
      this.spr_u2020_ = this.spr_u203C_.spr_u2500__uFEFF__u2014_/* $VF was: spr─﻿— */();
      if (this.spr_u2020_ instanceof sprhg && ((sprhg)this.spr_u2020_).spr_u2502__uFEFF__u2014_/* $VF was: spr│﻿— */() == 0) {
         sprbl sprbl = (sprbl)((sprhg)this.spr_u2020_).spr_u224C__uFEFF__u2014_/* $VF was: spr≌﻿— */(17, false);
         this.spr_u2020_ = null;
         return sprbl;
      } else {
         return null;
      }
   }

   public static com.spire.presentation.packages.sprhme spr_u2531__u201C_(java.lang.Object arg0) throws java.io.IOException {
      boolean recoveredValue0 = ((java.lang.Object)(arg0) instanceof com.spire.presentation.packages.sprbne);
      if (!((recoveredValue0 ? 1 : 0) == 0)) {
         com.spire.presentation.packages.sprhme recoveredValue4 = new com.spire.presentation.packages.sprhme((com.spire.presentation.packages.sprao)((((com.spire.presentation.packages.sprbne)(((com.spire.presentation.packages.sprbne)((java.lang.Object)(arg0))))).spr_u2515__u222B_())));
         return (com.spire.presentation.packages.sprhme)(recoveredValue4);
      }
      boolean recoveredValue5 = ((java.lang.Object)(arg0) instanceof com.spire.presentation.packages.sprao);
      if (!((recoveredValue5 ? 1 : 0) == 0)) {
         com.spire.presentation.packages.sprhme recoveredValue8 = new com.spire.presentation.packages.sprhme((com.spire.presentation.packages.sprao)(((com.spire.presentation.packages.sprao)((java.lang.Object)(arg0)))));
         return (com.spire.presentation.packages.sprhme)(recoveredValue8);
      }
      java.io.IOException recoveredValue19 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprmwy.spr_u2156__u201C_((java.lang.String)(("\u0012I\fI\bP\t\u0007\bE\rB\u0004SGB\tD\bR\tS\u0002U\u0002C]\u0007"))))))))).append((java.lang.String)((((java.lang.Class)((((java.lang.Object)(arg0)).getClass()))).getName())))))).toString())));
      throw recoveredValue19;
   }

   public sprbl spr_u25A8__u21C7_/* $VF was: spr▨⇇ */() throws IOException {
      spra spra;
      return (spra = this.spr_u203C_.spr_u2500__uFEFF__u2014_/* $VF was: spr─﻿— */()) instanceof sprere ? ((sprere)spra).spr_u2515__u222B_/* $VF was: spr┕∫ */() : (sprbl)spra;
   }

   public sprooe spr_u201D_/* $VF was: spr” */() {
      return this.spr_u2031_;
   }


   private sprhme(com.spire.presentation.packages.sprao arg0) throws java.io.IOException {
      super();
      this.spr_u203C_ = arg0;
      com.spire.presentation.packages.spra recoveredValue0 = ((com.spire.presentation.packages.sprao)(arg0)).spr_u2500__uFEFF__u2014_();
      com.spire.presentation.packages.sprooe recoveredValue1 = (com.spire.presentation.packages.sprooe)(recoveredValue0);
      this.spr_u2031_ = recoveredValue1;
      return;
   }
}
