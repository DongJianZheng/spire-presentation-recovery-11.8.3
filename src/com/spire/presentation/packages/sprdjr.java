package com.spire.presentation.packages;

import java.util.Iterator;

public class sprdjr extends sprljr {
   private int spr_u2019_;
   private boolean spr_u00B6_;
   private static final sprusca spr_u201C_;
   private sprwir spr_u2018_;
   private boolean spr_u2020_;
   private sprhhr spr_u2026_;
   private spryrr spr_u203C_ = spryrr.spr_u2026_;
   private boolean spr_u201D_;
   private sprior spr_u2031_;

   public int spr_u257D__u253C_/* $VF was: spr╽┼ */() {
      return this.spr_u2019_;
   }

   static {
      String[] astring = new String[7];
      boolean flag = true;
      astring[0] = "bal";
      astring[1] = "fixed";
      astring[2] = "endCnv";
      astring[3] = "tR";
      astring[4] = "bL";
      astring[5] = "bR";
      astring[6] = "tL";
      spr_u201C_ = new sprusca(astring);
   }

   public spryrr spr_u233A__u253C_/* $VF was: spr⌺┼ */() {
      return this.spr_u203C_;
   }

   public sprdjr(sprcir sprcir) {
      this.spr_u2019_ = 2;
      this.spr_u00B6_ = false;
      this.spr_u2020_ = true;
      this.spr_u2026_ = sprhhr.spr_u203C_;
      this.spr_u201D_ = true;
      this.spr_u2018_ = sprwir.spr_u2018_;
      this.spr_u2031_ = sprior.spr_u203C_;
      this.spr_u2592__u253C_/* $VF was: spr▒┼ */(this.spr_u2018_);
      this.spr_u2326__u253C_/* $VF was: spr⌦┼ */(this.spr_u2031_);
      Iterator iterator = sprcir.spr_u25D1_/* $VF was: spr◑ */().iterator();

      while (iterator.hasNext()) {
         sprhlr a;
         if ((a = (sprhlr)iterator.next()).spr_u2583_/* $VF was: spr▃ */() == sprhir.spr_u233A_) {
            this.spr_u203C_ = this.spr_u257A__u253C_/* $VF was: spr╺┼ */(a.spr_u2540_/* $VF was: spr╀ */());
         } else if (a.spr_u2583_/* $VF was: spr▃ */() == sprhir.spr_u232B_) {
            this.spr_u2019_ = sprpkja.spr_u244A__u06E9__uFEFF__u2014_/* $VF was: spr⑊۩﻿— */(a.spr_u2540_/* $VF was: spr╀ */());
         } else if (a.spr_u2583_/* $VF was: spr▃ */() == sprhir.spr_u232C_) {
            this.spr_u00B6_ = "ctr".equals(a.spr_u2540_/* $VF was: spr╀ */());
         } else if (a.spr_u2583_/* $VF was: spr▃ */() == sprhir.spr_u222D_) {
            this.spr_u2020_ = "sameDir".equals(a.spr_u2540_/* $VF was: spr╀ */());
         } else if (a.spr_u2583_/* $VF was: spr▃ */() == sprhir.spr_u2013_) {
            this.spr_u2026_ = this.spr_u2586__u253C_/* $VF was: spr▆┼ */(a.spr_u2540_/* $VF was: spr╀ */());
         } else if (a.spr_u2583_/* $VF was: spr▃ */() == sprhir.spr_u2339_) {
            this.spr_u201D_ = "row".equals(a.spr_u2540_/* $VF was: spr╀ */());
         } else if (a.spr_u2583_/* $VF was: spr▃ */() == sprhir.spr_uFEFF__u2014_) {
            this.spr_u2018_ = this.spr_u2509__u253C_/* $VF was: spr┉┼ */(a.spr_u2540_/* $VF was: spr╀ */());
         } else if (a.spr_u2583_/* $VF was: spr▃ */() == sprhir.spr_u203B_) {
            this.spr_u2031_ = this.spr_uFE3B__u253C_/* $VF was: spr︻┼ */(a.spr_u2540_/* $VF was: spr╀ */());
         } else if (a.spr_u2583_/* $VF was: spr▃ */() == sprhir.spr_u2018_) {
            this.spr_u2592__u253C_/* $VF was: spr▒┼ */(this.spr_u2509__u253C_/* $VF was: spr┉┼ */(a.spr_u2540_/* $VF was: spr╀ */()));
         } else if (a.spr_u2583_/* $VF was: spr▃ */() == sprhir.spr_u2247_) {
            this.spr_u2326__u253C_/* $VF was: spr⌦┼ */(this.spr_uFE3B__u253C_/* $VF was: spr︻┼ */(a.spr_u2540_/* $VF was: spr╀ */()));
         }
      }
   }

   public boolean spr_u233B__u253C_/* $VF was: spr⌻┼ */() {
      return this.spr_u201D_;
   }

   public sprhhr spr_u3181__u2506_/* $VF was: sprㆁ┆ */() {
      return this.spr_u2026_;
   }

   public sprwir spr_u2018__u253C_/* $VF was: spr‘┼ */() {
      return this.spr_u2018_;
   }

   public boolean spr_u201C__u253D_/* $VF was: spr“┽ */() {
      return this.spr_u2020_;
   }

   public sprior spr_u2153__u253C_/* $VF was: spr⅓┼ */() {
      return this.spr_u2031_;
   }

   public boolean spr_u257B__u253C_/* $VF was: spr╻┼ */() {
      return this.spr_u00B6_;
   }

   private com.spire.presentation.packages.sprhhr spr_u2586__u253C_(java.lang.String arg0) {
      com.spire.presentation.packages.sprusca recoveredValue0 = com.spire.presentation.packages.sprdjr.spr_u201C_;
      int recoveredValue1 = ((com.spire.presentation.packages.sprusca)(recoveredValue0)).spr_u2327__u2157_((java.lang.String)(arg0));
      switch (recoveredValue1) {
         case 3: {
         com.spire.presentation.packages.sprhhr recoveredValue2 = com.spire.presentation.packages.sprhhr.spr_u2020_;
         com.spire.presentation.packages.sprhhr recoveredValue3 = (com.spire.presentation.packages.sprhhr)(recoveredValue2);
         looprecoveredValue4: while (true) {
            if (0 != 0) {
               com.spire.presentation.packages.sprhhr recoveredValue5 = (com.spire.presentation.packages.sprhhr)(recoveredValue3);
               recoveredValue3 = recoveredValue5;
               continue looprecoveredValue4;
            } else {
               return (com.spire.presentation.packages.sprhhr)(recoveredValue3);
            }
         }
         }
         case 4: {
         com.spire.presentation.packages.sprhhr recoveredValue6 = com.spire.presentation.packages.sprhhr.spr_u201C_;
         return (com.spire.presentation.packages.sprhhr)(recoveredValue6);
         }
         case 5: {
         com.spire.presentation.packages.sprhhr recoveredValue7 = com.spire.presentation.packages.sprhhr.spr_u2026_;
         return (com.spire.presentation.packages.sprhhr)(recoveredValue7);
         }
         case 6: default: {
         com.spire.presentation.packages.sprhhr recoveredValue8 = com.spire.presentation.packages.sprhhr.spr_u203C_;
         return (com.spire.presentation.packages.sprhhr)(recoveredValue8);
         }
      }
   }

   private com.spire.presentation.packages.spryrr spr_u257A__u253C_(java.lang.String arg0) {
      com.spire.presentation.packages.sprusca recoveredValue0 = com.spire.presentation.packages.sprdjr.spr_u201C_;
      int recoveredValue1 = ((com.spire.presentation.packages.sprusca)(recoveredValue0)).spr_u2327__u2157_((java.lang.String)(arg0));
      switch (recoveredValue1) {
         case 0: {
         com.spire.presentation.packages.spryrr recoveredValue2 = com.spire.presentation.packages.spryrr.spr_u2020_;
         com.spire.presentation.packages.spryrr recoveredValue3 = (com.spire.presentation.packages.spryrr)(recoveredValue2);
         looprecoveredValue4: while (true) {
            if (0 != 0) {
               com.spire.presentation.packages.spryrr recoveredValue5 = (com.spire.presentation.packages.spryrr)(recoveredValue3);
               recoveredValue3 = recoveredValue5;
               continue looprecoveredValue4;
            } else {
               return (com.spire.presentation.packages.spryrr)(recoveredValue3);
            }
         }
         }
         case 1: {
         com.spire.presentation.packages.spryrr recoveredValue6 = com.spire.presentation.packages.spryrr.spr_u201D_;
         return (com.spire.presentation.packages.spryrr)(recoveredValue6);
         }
         case 2: default: {
         com.spire.presentation.packages.spryrr recoveredValue7 = com.spire.presentation.packages.spryrr.spr_u2026_;
         return (com.spire.presentation.packages.spryrr)(recoveredValue7);
         }
      }
   }
}
