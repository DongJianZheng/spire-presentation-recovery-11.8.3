package com.spire.presentation.packages;

import java.awt.print.PageFormat;
import java.awt.print.Paper;
import java.awt.print.PrinterException;
import java.awt.print.PrinterJob;
import javax.print.PrintService;
import javax.print.attribute.PrintRequestAttributeSet;
import javax.print.attribute.standard.Media;
import javax.print.attribute.standard.MediaPrintableArea;
import javax.print.attribute.standard.MediaSize;
import javax.print.attribute.standard.MediaSizeName;
import javax.print.attribute.standard.OrientationRequested;

public class sprpdq extends sprgzp {
   private sprsofa spr_u201C_;
   private sprfrja spr_u2018_;
   private PrinterJob spr_u2020_;
   private boolean spr_u2026_;
   private boolean spr_u203C_;
   private sprvrx<spruyja> spr_u201D_ = new sprvrx<>();
   private PrintRequestAttributeSet spr_u2031_;

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void spr_u2522__u2531_/* $VF was: spr┢┱ */(sprjeca sprjeca, sprdeka sprdeka) {
      try {
         if (this.spr_u2026_) {
            throw new sprmpca();
         }
      } catch (Throwable throwable) {
         this.spr_u2018_.dispose();
         this.spr_u2018_ = null;
         throw throwable;
      }

      this.spr_u2018_.dispose();
      this.spr_u2018_ = null;
      super.spr_u2522__u2531_/* $VF was: spr┢┱ */(sprjeca, sprdeka);
   }

   public PageFormat spr_u322B__u20E1__u252F_/* $VF was: spr㈫⃡┯ */(PrintRequestAttributeSet printrequestattributeset) {
      PrintService printservice = this.spr_u2020_.getPrintService();
      PageFormat pageformat = this.spr_u2020_.defaultPage();
      if (printservice != null && printrequestattributeset != null) {
         Media media = (Media)printrequestattributeset.get(Media.class);
         MediaPrintableArea mediaprintablearea = (MediaPrintableArea)printrequestattributeset.get(MediaPrintableArea.class);
         OrientationRequested orientationrequested = (OrientationRequested)printrequestattributeset.get(OrientationRequested.class);
         if (media == null && mediaprintablearea == null && orientationrequested == null) {
            return pageformat;
         }

         Paper paper = pageformat.getPaper();
         Object object;
         if (mediaprintablearea == null
            && media != null
            && printservice.isAttributeCategorySupported(MediaPrintableArea.class)
            && (object = printservice.getSupportedAttributeValues(MediaPrintableArea.class, null, printrequestattributeset)) instanceof MediaPrintableArea[]
            && ((MediaPrintableArea[])object).length > 0) {
            mediaprintablearea = ((MediaPrintableArea[])object)[0];
         }

         MediaSize mediasize;
         MediaSizeName mediasizename;
         if (media != null
            && printservice.isAttributeValueSupported(media, null, printrequestattributeset)
            && media instanceof MediaSizeName
            && (mediasize = MediaSize.getMediaSizeForName(mediasizename = (MediaSizeName)media)) != null) {
            double d0 = 72.0;
            double d1 = mediasize.getX(25400) * d0;
            double d2 = mediasize.getY(25400) * d0;
            paper.setSize(d1, d2);
            paper.setImageableArea(5.0, 5.0, d1 - 10.0, d2 - 10.0);
         }

         if (mediaprintablearea != null && printservice.isAttributeValueSupported(mediaprintablearea, null, printrequestattributeset)) {
            float[] afloat = mediaprintablearea.getPrintableArea(25400);

            for (int i = 0; i < afloat.length; ) {
               int k = i;
               float f = afloat[i] * 72.0F;
               i++;
               afloat[k] = f;
            }

            paper.setImageableArea(afloat[0], afloat[1], afloat[2], afloat[3]);
         }

         if (orientationrequested != null && printservice.isAttributeValueSupported(orientationrequested, null, printrequestattributeset)) {
            byte b0;
            PageFormat pageformat1;
            if (orientationrequested.equals(OrientationRequested.REVERSE_LANDSCAPE)) {
               b0 = 2;
               pageformat1 = pageformat;
            } else if (orientationrequested.equals(OrientationRequested.LANDSCAPE)) {
               b0 = 0;
               pageformat1 = pageformat;
            } else {
               b0 = 1;
               pageformat1 = pageformat;
            }

            pageformat1.setOrientation(b0);
         }

         pageformat.setPaper(paper);
         return pageformat;
      } else {
         return pageformat;
      }
   }

      public void spr_u25CD__u2531_(com.spire.presentation.packages.sprjeca arg0, com.spire.presentation.packages.sprxzja arg1) {
      boolean recoveredValue0 = ((com.spire.presentation.packages.sprxzja)(arg1)).spr_u257A__u2505_();
      if (!((recoveredValue0 ? 1 : 0) == 0)) {
         return;
      }
      tryExitrecoveredValue1: {
try {
         java.awt.print.PrinterJob recoveredValue2 = ((com.spire.presentation.packages.sprpdq)(this)).spr_u2020_;
         javax.print.attribute.PrintRequestAttributeSet recoveredValue3 = ((com.spire.presentation.packages.sprpdq)(this)).spr_u2031_;
         ((java.awt.print.PrinterJob)(recoveredValue2)).print((javax.print.attribute.PrintRequestAttributeSet)(recoveredValue3));
         
         break tryExitrecoveredValue1;
      } catch (java.lang.Exception recoveredValue5) {
         ((com.spire.presentation.packages.sprpdq)(this)).spr_u2026_ = ((1 & 1) != 0);
         
         break tryExitrecoveredValue1;
      }
      }
      super.spr_u25CD__u2531_((com.spire.presentation.packages.sprjeca)(arg0), (com.spire.presentation.packages.sprxzja)(arg1));
      return;
   }


   public boolean spr_u258B__u2531_/* $VF was: spr▋┱ */() {
      return this.spr_u203C_;
   }

   @Override
   public void spr_u2532__u2531_/* $VF was: spr┲┱ */(sprjeca sprjeca, sprxzja sprxzja) {
      super.spr_u2532__u2531_/* $VF was: spr┲┱ */(sprjeca, sprxzja);
      if (!sprjeca.spr_u00B6__u252F_/* $VF was: spr¶┯ */().spr_u2046__u2026_/* $VF was: spr⁆… */()) {
         throw new sprobka(sprjeca.spr_u00B6__u252F_/* $VF was: spr¶┯ */());
      }

      if (sprjeca.spr_u00B6__u252F_/* $VF was: spr¶┯ */().spr_u233E__u252F_/* $VF was: spr⌾┯ */()) {
      }

      sprjhq sprjhq;
      String s = (sprjhq = sprjeca.spr_u00B6__u252F_/* $VF was: spr¶┯ */()).getPrinterName();
      this.spr_u2020_ = PrinterJob.getPrinterJob();
      sprsbka sprsbka = new sprsbka(this);
      this.spr_u2020_.setPageable(sprsbka);
      this.spr_u201C_ = new sprsofa(sprjhq);
      this.spr_u2031_ = this.spr_u201C_.spr_u246B__u00AC__uFEFF__u2014_/* $VF was: spr⑫¬﻿— */().spr_u258A__u201D__uFEFF__u2014_/* $VF was: spr▊”﻿— */();
      this.spr_u2519__u2530_/* $VF was: spr┙┰ */(this.spr_u2031_, sprjeca);
      PrintService printservice = this.spr_u2500__u2531_/* $VF was: spr─┱ */(s);

      sprpdq sprpdq;
      label22: {
         try {
            this.spr_u2020_.setPrintService(printservice);
         } catch (PrinterException printerexception) {
            sprpdq = this;
            this.spr_u2026_ = true;
            break label22;
         }

         sprpdq = this;
      }

      if (sprpdq.spr_u2026_) {
         sprxzja.spr_u2583__u2504_/* $VF was: spr▃┄ */(true);
      }
   }

   public void spr_u252F__u2531_/* $VF was: spr┯┱ */(boolean i) {
      this.spr_u203C_ = (boolean)i;
   }

   @Override
   public sprfrja spr_u203B__u2530_/* $VF was: spr※┰ */(sprjeca sprjeca, sprdeka sprdeka) {
      super.spr_u203B__u2530_/* $VF was: spr※┰ */(sprjeca, sprdeka);
      sprljq sprljq = sprdeka.spr_u2591__u2449__uFEFF__u2014_/* $VF was: spr░⑉﻿— */();
      sprjhq sprjhq = sprjeca.spr_u00B6__u252F_/* $VF was: spr¶┯ */();
      super.spr_u2031_ = sprjhq.spr_u2476__u252F_/* $VF was: spr⑶┯ */(sprljq);
      sprlfja sprlfja = sprdeka.spr_u222C__u2449__uFEFF__u2014_/* $VF was: spr∬⑉﻿— */().spr_u252F__u2013_/* $VF was: spr┯– */();
      this.spr_u201C_.spr_u2020__u201D__uFEFF__u2014_/* $VF was: spr†”﻿— */(sprljq);
      float f = sprlfja.spr_u222B__u00AC_/* $VF was: spr∫¬ */()
         - (
            sprdeka.spr_u2591__u2449__uFEFF__u2014_/* $VF was: spr░⑉﻿— */().spr_u25A9__u2122_/* $VF was: spr▩™ */().spr_u2580__u2509_/* $VF was: spr▀┉ */()
               + sprdeka.spr_u2591__u2449__uFEFF__u2014_/* $VF was: spr░⑉﻿— */().spr_u25A9__u2122_/* $VF was: spr▩™ */().spr_u2109__u2513_/* $VF was: spr℉┓ */()
         );
      float f1 = sprlfja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */()
         - (
            sprdeka.spr_u2591__u2449__uFEFF__u2014_/* $VF was: spr░⑉﻿— */().spr_u25A9__u2122_/* $VF was: spr▩™ */().spr_u2518__u250A_/* $VF was: spr┘┊ */()
               + sprdeka.spr_u2591__u2449__uFEFF__u2014_/* $VF was: spr░⑉﻿— */().spr_u25A9__u2122_/* $VF was: spr▩™ */().spr_u250E__u250A_/* $VF was: spr┎┊ */()
         );
      byte b0 = 96;
      byte b1 = 96;
      sprlfja sprlfjax = new sprlfja((int)(f * b0 / 72.0F), (int)(f1 * b1 / 72.0F));
      sprgmja sprgmja = null;
      sprpdq sprpdq;
      if (this.spr_u203C_) {
         sprgmja = new sprznja(sprlfjax.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), sprlfjax.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */(), true, null);
         sprpdq = this;
      } else {
         sprgmja = new sprvkja(sprlfjax.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), sprlfjax.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */());
         sprpdq = this;
      }

      PageFormat pageformat = sprpdq.spr_u322B__u20E1__u252F_/* $VF was: spr㈫⃡┯ */(this.spr_u2031_);
      this.spr_u201D_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(new spruyja(this, sprgmja, pageformat));
      this.spr_u2018_ = sprfrja.spr_u2121__u232E__uFEFF__u2014_/* $VF was: spr℡⌮﻿— */(sprgmja);
      this.spr_u2018_.spr_uFEFF__u2014__u00A7_/* $VF was: spr﻿—§ */(1);
      this.spr_u2018_
         .spr_u25CF__u00B6_/* $VF was: spr●¶ */(
            new sprpgja(sprmqja.spr_u252C__u25A1_/* $VF was: spr┬□ */().spr_u215C__u2530_/* $VF was: spr⅜┰ */()),
            new sprpeja(new sprgvja(0, 0), new sprlfja(sprgmja.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), sprgmja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */()))
         );
      if (sprjeca.getOriginAtMargins()) {
         this.spr_u2018_
            .spr_u2535__u00B6_/* $VF was: spr┵¶ */(
               sprjeca.spr_u258E__u2530_/* $VF was: spr▎┰ */().spr_u25A9__u2122_/* $VF was: spr▩™ */().spr_u2580__u2509_/* $VF was: spr▀┉ */(),
               sprjeca.spr_u258E__u2530_/* $VF was: spr▎┰ */().spr_u25A9__u2122_/* $VF was: spr▩™ */().spr_u250E__u250A_/* $VF was: spr┎┊ */()
            );
      }

      return this.spr_u2018_;
   }

   public sprpdq() {
      this.spr_u203C_ = false;
   }

   public static sprvrx spr_u232E__u2530_(sprpdq arg0) {
      return arg0.spr_u201D_;
   }

   public static boolean spr_u2547__u2531_(com.spire.presentation.packages.sprpdq arg0, boolean arg1) {
      arg0.spr_u2026_ = arg1;
      return arg1;
   }

   private void spr_u2519__u2530_(javax.print.attribute.PrintRequestAttributeSet arg0, com.spire.presentation.packages.sprjeca arg1) {
      javax.print.attribute.standard.JobName recoveredValue3 = new javax.print.attribute.standard.JobName((java.lang.String)((((com.spire.presentation.packages.sprjeca)(arg1)).getDocumentName())), (java.util.Locale)((java.util.Locale.getDefault())));
      boolean recoveredValue4 = ((javax.print.attribute.PrintRequestAttributeSet)(arg0)).add((javax.print.attribute.Attribute)(recoveredValue3));
      return;
   }

   private javax.print.PrintService spr_u2500__u2531_(java.lang.String arg0) {
      javax.print.PrintService[] recoveredValue0 = javax.print.PrintServiceLookup.lookupPrintServices((javax.print.DocFlavor)(null), (javax.print.attribute.AttributeSet)(null));
      javax.print.PrintService[] recoveredValue1 = recoveredValue0;
      int recoveredValue2 = recoveredValue0.length;
      int recoveredValue3 = recoveredValue2;
      int recoveredValue4 = 0;
      int recoveredValue5 = (int)(recoveredValue4);
      int recoveredValue6 = (int)(0);
      looprecoveredValue7: while (true) {
         if (recoveredValue6 >= recoveredValue3) {
            javax.print.PrintService recoveredValue8 = javax.print.PrintServiceLookup.lookupDefaultPrintService();
            return (javax.print.PrintService)(recoveredValue8);
         } else {
            javax.print.PrintService recoveredValue9 = recoveredValue1[recoveredValue5];
            javax.print.PrintService recoveredValue10 = recoveredValue9;
            java.lang.String recoveredValue11 = ((javax.print.PrintService)(recoveredValue9)).getName();
            boolean recoveredValue12 = ((java.lang.String)(recoveredValue11)).equals((java.lang.Object)(arg0));
            if ((recoveredValue12 ? 1 : 0) == 0) {
               int recoveredValue13 = recoveredValue5 + (1);
               int recoveredValue14 = (int)(recoveredValue13);
               int recoveredValue15 = (int)(recoveredValue13);
               recoveredValue5 = recoveredValue14;
               recoveredValue6 = recoveredValue15;
               continue looprecoveredValue7;
            } else {
               return (javax.print.PrintService)(recoveredValue10);
            }
         }
      }
   }
}
