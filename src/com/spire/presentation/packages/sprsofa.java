package com.spire.presentation.packages;

import javax.print.PrintService;
import javax.print.attribute.HashPrintRequestAttributeSet;
import javax.print.attribute.PrintRequestAttributeSet;
import javax.print.attribute.standard.Media;
import javax.print.attribute.standard.MediaTray;
import javax.print.attribute.standard.OrientationRequested;
import javax.print.attribute.standard.PrintQuality;
import javax.print.attribute.standard.PrinterResolution;

public class sprsofa {
   private PrintService spr_u2020_;
   private sprljq spr_u2026_;
   private PrintRequestAttributeSet spr_u203C_;
   private Class[] spr_u201D_;
   private sprjhq spr_u2031_;

   public com.spire.presentation.packages.sprsofa spr_u246B__u00AC__uFEFF__u2014_() {
      this.spr_u2538__u201D__uFEFF__u2014_();
      this.spr_u2521__u201D__uFEFF__u2014_();
      this.spr_u258D__u201D__uFEFF__u2014_();
      this.spr_u2018__u201D__uFEFF__u2014_();
      this.spr_u322C__u20DD__u201C__uFEFF__u2014_();
      this.spr_u2508__u201D__uFEFF__u2014_();
      javax.print.attribute.PrintRequestAttributeSet recoveredValue0 = ((com.spire.presentation.packages.sprsofa)(this)).spr_u203C_;
      javax.print.attribute.standard.PrintQuality recoveredValue1 = javax.print.attribute.standard.PrintQuality.NORMAL;
      boolean recoveredValue2 = ((javax.print.attribute.PrintRequestAttributeSet)(recoveredValue0)).add((javax.print.attribute.Attribute)(recoveredValue1));
      javax.print.attribute.PrintRequestAttributeSet recoveredValue3 = ((com.spire.presentation.packages.sprsofa)(this)).spr_u203C_;
      javax.print.attribute.standard.PrintQuality recoveredValue4 = javax.print.attribute.standard.PrintQuality.DRAFT;
      boolean recoveredValue5 = ((javax.print.attribute.PrintRequestAttributeSet)(recoveredValue3)).add((javax.print.attribute.Attribute)(recoveredValue4));
      javax.print.attribute.PrintRequestAttributeSet recoveredValue6 = ((com.spire.presentation.packages.sprsofa)(this)).spr_u203C_;
      javax.print.attribute.standard.PrintQuality recoveredValue7 = javax.print.attribute.standard.PrintQuality.HIGH;
      boolean recoveredValue8 = ((javax.print.attribute.PrintRequestAttributeSet)(recoveredValue6)).add((javax.print.attribute.Attribute)(recoveredValue7));
      return (com.spire.presentation.packages.sprsofa)(this);
   }

   public void spr_u2326__u201D__uFEFF__u2014_/* $VF was: spr⌦”﻿— */() {
      if (this.spr_u00AC__u2021__uFEFF__u2014_/* $VF was: spr¬‡﻿— */(Media.class)) {
         MediaTray mediatray;
         if ((mediatray = sprylfa.spr_u2247__u2021__uFEFF__u2014_/* $VF was: spr≇‡﻿— */(this.spr_u2026_.spr_u258F__u252F_/* $VF was: spr▏┯ */().spr_u25A5__u2530_/* $VF was: spr▥┰ */())) != null) {
            this.spr_u203C_.add(mediatray);
         }
      }
   }

   public sprsofa(sprjhq sprjhq) {
      this.spr_u2031_ = sprjhq;
      this.spr_u2026_ = sprjhq.spr_u258E__u2530_/* $VF was: spr▎┰ */();
      this.spr_u2020_ = this.spr_u2031_.spr_u2515__u252F_/* $VF was: spr┕┯ */();
      this.spr_u201D_ = this.spr_u2020_.getSupportedAttributeCategories();
      this.spr_u203C_ = new HashPrintRequestAttributeSet();
   }

   public PrintRequestAttributeSet spr_u258A__u201D__uFEFF__u2014_/* $VF was: spr▊”﻿— */() {
      return this.spr_u203C_;
   }

   public void spr_u203C__u2021__uFEFF__u2014_/* $VF was: spr‼‡﻿— */(sprljq sprljq) {
      if (this.spr_u00AC__u2021__uFEFF__u2014_/* $VF was: spr¬‡﻿— */(PrinterResolution.class)) {
         sprixja sprixja = sprljq.spr_u2328__u252F_/* $VF was: spr⌨┯ */();
         this.spr_u203C_.add(new PrinterResolution(sprixja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), sprixja.spr_u3181_(), 100));
      }
   }

   public void spr_u2020__u201D__uFEFF__u2014_/* $VF was: spr†”﻿— */(sprljq sprljq) {
      if (this.spr_u00AC__u2021__uFEFF__u2014_/* $VF was: spr¬‡﻿— */(OrientationRequested.class)) {
         if (sprljq.getLandscape()) {
            this.spr_u203C_.add(OrientationRequested.LANDSCAPE);
         } else {
            this.spr_u203C_.add(OrientationRequested.PORTRAIT);
         }
      }
   }

   private boolean spr_u00AC__u2021__uFEFF__u2014_(Class arg0) {
      Class[] var2;
      int var3 = (var2 = this.spr_u201D_).length;

      int var4;
      for(int var10000 = var4 = 0; var10000 < var3; var10000 = var4) {
         Class var5 = var2[var4];
         if (arg0.equals(var5)) {
            return true;
         }

         ++var4;
      }

      return false;
   }

   private void spr_u2508__u201D__uFEFF__u2014_() {
      com.spire.presentation.packages.sprjhq recoveredValue0 = this.spr_u2031_;
      boolean recoveredValue1 = ((com.spire.presentation.packages.sprjhq)(recoveredValue0)).spr_u233E__u252F_();
      if ((recoveredValue1 ? 1 : 0) == 0) {
         return;
      } else {
         java.io.File recoveredValue5 = new java.io.File((java.lang.String)((((com.spire.presentation.packages.sprjhq)((this.spr_u2031_))).getPrintFileName())));
         java.net.URI recoveredValue6 = ((java.io.File)(recoveredValue5)).toURI();
         java.net.URI recoveredValue7 = recoveredValue6;
         javax.print.attribute.PrintRequestAttributeSet recoveredValue8 = this.spr_u203C_;
         javax.print.attribute.standard.Destination recoveredValue10 = new javax.print.attribute.standard.Destination((java.net.URI)(recoveredValue7));
         boolean recoveredValue11 = ((javax.print.attribute.PrintRequestAttributeSet)(recoveredValue8)).add((javax.print.attribute.Attribute)(recoveredValue10));
         return;
      }
   }

   private void spr_u322C__u20DD__u201C__uFEFF__u2014_() {
      java.lang.Class recoveredValue0 = javax.print.attribute.standard.Sides.class;
      boolean recoveredValue1 = this.spr_u00AC__u2021__uFEFF__u2014_((java.lang.Class)(recoveredValue0));
      if (!((recoveredValue1 ? 1 : 0) != 0)) {
         return;
      }
      com.spire.presentation.packages.sprjhq recoveredValue2 = ((com.spire.presentation.packages.sprsofa)(this)).spr_u2031_;
      int recoveredValue3 = ((com.spire.presentation.packages.sprjhq)(recoveredValue2)).spr_u2122__u252E_();
      if (!(recoveredValue3 == -1)) {
         javax.print.attribute.PrintRequestAttributeSet recoveredValue4 = ((com.spire.presentation.packages.sprsofa)(this)).spr_u203C_;
         javax.print.attribute.standard.Sides recoveredValue5 = javax.print.attribute.standard.Sides.DUPLEX;
         boolean recoveredValue6 = ((javax.print.attribute.PrintRequestAttributeSet)(recoveredValue4)).add((javax.print.attribute.Attribute)(recoveredValue5));
         return;
      }
      javax.print.attribute.PrintRequestAttributeSet recoveredValue7 = ((com.spire.presentation.packages.sprsofa)(this)).spr_u203C_;
      javax.print.attribute.standard.Sides recoveredValue8 = javax.print.attribute.standard.Sides.ONE_SIDED;
      boolean recoveredValue9 = ((javax.print.attribute.PrintRequestAttributeSet)(recoveredValue7)).add((javax.print.attribute.Attribute)(recoveredValue8));
      return;
   }

   private void spr_u2521__u201D__uFEFF__u2014_() {
      java.lang.Class recoveredValue0 = javax.print.attribute.standard.Media.class;
      boolean recoveredValue1 = this.spr_u00AC__u2021__uFEFF__u2014_((java.lang.Class)(recoveredValue0));
      if (!((recoveredValue1 ? 1 : 0) != 0)) {
         return;
      }
      com.spire.presentation.packages.sprljq recoveredValue2 = ((com.spire.presentation.packages.sprsofa)(this)).spr_u2026_;
      com.spire.presentation.packages.sprbjq recoveredValue3 = ((com.spire.presentation.packages.sprljq)(recoveredValue2)).spr_u244A__u252F_();
      java.lang.String recoveredValue4 = ((com.spire.presentation.packages.sprbjq)(recoveredValue3)).spr_u25D0__u252F_();
      javax.print.attribute.standard.MediaSize recoveredValue5 = com.spire.presentation.packages.sprgpfa.spr_u25CD__u201D__uFEFF__u2014_((java.lang.String)(recoveredValue4));
      javax.print.attribute.standard.MediaSizeName recoveredValue6 = ((javax.print.attribute.standard.MediaSize)(recoveredValue5)).getMediaSizeName();
      javax.print.attribute.standard.MediaSizeName recoveredValue7 = recoveredValue6;
      javax.print.attribute.PrintRequestAttributeSet recoveredValue8 = ((com.spire.presentation.packages.sprsofa)(this)).spr_u203C_;
      boolean recoveredValue9 = ((javax.print.attribute.PrintRequestAttributeSet)(recoveredValue8)).add((javax.print.attribute.Attribute)(recoveredValue7));
      return;
   }

   private void spr_u258D__u201D__uFEFF__u2014_() {
      java.lang.Class recoveredValue0 = javax.print.attribute.standard.MediaPrintableArea.class;
      boolean recoveredValue1 = this.spr_u00AC__u2021__uFEFF__u2014_((java.lang.Class)(recoveredValue0));
      if (!((recoveredValue1 ? 1 : 0) != 0)) {
         return;
      }
      javax.print.attribute.PrintRequestAttributeSet recoveredValue2 = ((com.spire.presentation.packages.sprsofa)(this)).spr_u203C_;
      javax.print.attribute.standard.MediaPrintableArea recoveredValue12 = new javax.print.attribute.standard.MediaPrintableArea((int)(0), (int)(0), (int)((((((com.spire.presentation.packages.sprpeja)((((com.spire.presentation.packages.sprljq)((((com.spire.presentation.packages.sprsofa)(this)).spr_u2026_))).spr_u2122__u2013_()))).spr_u222B__u00AC_()) / 100))), (int)((((((com.spire.presentation.packages.sprpeja)((((com.spire.presentation.packages.sprljq)((((com.spire.presentation.packages.sprsofa)(this)).spr_u2026_))).spr_u2122__u2013_()))).spr_u2525__uFEFF__u2014_()) / 100))), (int)(25400));
      boolean recoveredValue13 = ((javax.print.attribute.PrintRequestAttributeSet)(recoveredValue2)).add((javax.print.attribute.Attribute)(recoveredValue12));
      return;
   }

   private void spr_u2018__u201D__uFEFF__u2014_() {
      java.lang.Class recoveredValue0 = javax.print.attribute.standard.Copies.class;
      boolean recoveredValue1 = this.spr_u00AC__u2021__uFEFF__u2014_((java.lang.Class)(recoveredValue0));
      if (!((recoveredValue1 ? 1 : 0) != 0)) {
         return;
      }
      com.spire.presentation.packages.sprjhq recoveredValue2 = ((com.spire.presentation.packages.sprsofa)(this)).spr_u2031_;
      short recoveredValue3 = ((com.spire.presentation.packages.sprjhq)(recoveredValue2)).getCopies();
      short recoveredValue4 = recoveredValue3;
      com.spire.presentation.packages.sprjhq recoveredValue5 = ((com.spire.presentation.packages.sprsofa)(this)).spr_u2031_;
      int recoveredValue6 = ((com.spire.presentation.packages.sprjhq)(recoveredValue5)).spr_u2522__u252F_();
      int recoveredValue7 = recoveredValue6;
      if (recoveredValue4 <= recoveredValue7) {
         javax.print.attribute.PrintRequestAttributeSet recoveredValue8 = ((com.spire.presentation.packages.sprsofa)(this)).spr_u203C_;
         javax.print.attribute.standard.Copies recoveredValue10 = new javax.print.attribute.standard.Copies((int)(recoveredValue4));
         boolean recoveredValue11 = ((javax.print.attribute.PrintRequestAttributeSet)(recoveredValue8)).add((javax.print.attribute.Attribute)(recoveredValue10));
         return;
      } else {
         int recoveredValue12 = recoveredValue7;
         javax.print.attribute.PrintRequestAttributeSet recoveredValue13 = ((com.spire.presentation.packages.sprsofa)(this)).spr_u203C_;
         javax.print.attribute.standard.Copies recoveredValue15 = new javax.print.attribute.standard.Copies((int)(recoveredValue12));
         boolean recoveredValue16 = ((javax.print.attribute.PrintRequestAttributeSet)(recoveredValue13)).add((javax.print.attribute.Attribute)(recoveredValue15));
         return;
      }
   }

   private void spr_u2538__u201D__uFEFF__u2014_() {
      java.lang.Class recoveredValue0 = javax.print.attribute.standard.Chromaticity.class;
      boolean recoveredValue1 = this.spr_u00AC__u2021__uFEFF__u2014_((java.lang.Class)(recoveredValue0));
      if (!((recoveredValue1 ? 1 : 0) != 0)) {
         return;
      }
      com.spire.presentation.packages.sprljq recoveredValue2 = ((com.spire.presentation.packages.sprsofa)(this)).spr_u2026_;
      boolean recoveredValue3 = ((com.spire.presentation.packages.sprljq)(recoveredValue2)).spr_u224C__u00B6_();
      if (!((recoveredValue3 ? 1 : 0) == 0)) {
         javax.print.attribute.PrintRequestAttributeSet recoveredValue4 = ((com.spire.presentation.packages.sprsofa)(this)).spr_u203C_;
         javax.print.attribute.standard.Chromaticity recoveredValue5 = javax.print.attribute.standard.Chromaticity.COLOR;
         boolean recoveredValue6 = ((javax.print.attribute.PrintRequestAttributeSet)(recoveredValue4)).add((javax.print.attribute.Attribute)(recoveredValue5));
         return;
      }
      javax.print.attribute.PrintRequestAttributeSet recoveredValue7 = ((com.spire.presentation.packages.sprsofa)(this)).spr_u203C_;
      javax.print.attribute.standard.Chromaticity recoveredValue8 = javax.print.attribute.standard.Chromaticity.MONOCHROME;
      boolean recoveredValue9 = ((javax.print.attribute.PrintRequestAttributeSet)(recoveredValue7)).add((javax.print.attribute.Attribute)(recoveredValue8));
      return;
   }
}
