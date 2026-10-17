package com.spire.presentation.packages;

import javax.print.event.PrintJobEvent;


import java.awt.print.PageFormat;
import java.awt.print.Paper;
import java.awt.print.Printable;
import java.awt.print.PrinterException;
import java.awt.print.PrinterJob;
import java.io.IOException;
import java.io.InputStream;
import java.io.Reader;
import java.util.Vector;
import javax.print.Doc;
import javax.print.DocFlavor;
import javax.print.DocPrintJob;
import javax.print.PrintException;
import javax.print.PrintService;
import javax.print.attribute.HashPrintJobAttributeSet;
import javax.print.attribute.PrintJobAttributeSet;
import javax.print.attribute.PrintRequestAttributeSet;
import javax.print.attribute.standard.Copies;
import javax.print.attribute.standard.Media;
import javax.print.attribute.standard.MediaSize;
import javax.print.attribute.standard.MediaSizeName;
import javax.print.attribute.standard.OrientationRequested;
import javax.print.attribute.standard.PrinterIsAcceptingJobs;
import javax.print.attribute.standard.PrinterResolution;
import javax.print.attribute.standard.PrinterState;
import javax.print.attribute.standard.PrinterStateReason;
import javax.print.attribute.standard.PrinterStateReasons;
import javax.print.event.PrintJobAttributeListener;
import javax.print.event.PrintJobListener;

public class sprhufa implements DocPrintJob {
   private Vector spr_u2046_;
   private Reader spr_u2122_;
   private String spr_u2021_;
   private boolean spr_u2022_ = false;
   private PrintJobAttributeSet spr_u00AE_;
   private PrinterJob spr_u00A9_;
   private PrintRequestAttributeSet spr_u2019_;
   private sprtufa spr_u00B6_;
   private String spr_u201C_;
   private int spr_u2018_;
   private MediaSize spr_u2020_;
   private OrientationRequested spr_u2026_;
   private InputStream spr_u203C_;
   private Doc spr_u201D_;
   private MediaSizeName spr_u2031_;

   @Override
   public void removePrintJobAttributeListener(PrintJobAttributeListener printjobattributelistener) {
      throw new sprrdia();
   }

   @Override
   public PrintJobAttributeSet getAttributes() {
      return new HashPrintJobAttributeSet();
   }

   @Override
   public void addPrintJobAttributeListener(PrintJobAttributeListener printjobattributelistener, PrintJobAttributeSet printjobattributeset) {
      throw new sprrdia();
   }

   @Override
   public void removePrintJobListener(PrintJobListener printjoblistener) {
      throw new sprrdia();
   }

   public sprhufa(sprtufa sprtufa) {
      this.spr_u2122_ = null;
      this.spr_u201C_ = null;
      this.spr_u2019_ = null;
      this.spr_u00AE_ = null;
      this.spr_u2018_ = 0;
      this.spr_u2031_ = null;
      this.spr_u2020_ = null;
      this.spr_u2026_ = null;
      this.spr_u2021_ = "Java Printing";
      this.spr_u203C_ = null;
      this.spr_u00B6_ = sprtufa;
   }

   @Override
   public void print(Doc doc, PrintRequestAttributeSet printrequestattributeset) throws PrintException {
      synchronized (this) {
         if (this.spr_u2022_) {
            throw new PrintException(sprpdo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\"w1~\"\u007f:;3i*u7r-|"));
         }

         this.spr_u2022_ = true;
      }

      PrinterStateReasons printerstatereasons;
      if (this.spr_u00B6_.getAttribute(PrinterState.class) == PrinterState.STOPPED
         && (printerstatereasons = this.spr_u00B6_.getAttribute(PrinterStateReasons.class)) != null
         && printerstatereasons.containsKey(PrinterStateReason.SHUTDOWN)) {
         throw new PrintException(spreqm.spr_u2156__u201C_/* $VF was: spr⅖“ */("IdpxmE|do\u007fzs9\u007fj6wy9zvx~sk6x`x\u007fuw{z|8"));
      }

      if (this.spr_u00B6_.getAttribute(PrinterIsAcceptingJobs.class) == PrinterIsAcceptingJobs.NOT_ACCEPTING_JOBS) {
         throw new PrintException(sprpdo.spr_u2156__u201C_/* $VF was: spr⅖“ */("K1r-o&icr0;-t7;\"x ~3o*u$;)t!5"));
      }

      this.spr_u201D_ = doc;
      DocFlavor docflavor;
      if ((docflavor = doc.getDocFlavor()) != null && this.spr_u00B6_.isDocFlavorSupported(docflavor)) {
         this.spr_u2156__u201C__uFEFF__u2014_/* $VF was: spr⅖“﻿— */(doc, printrequestattributeset);
         this.spr_u2543__u201D__uFEFF__u2014_/* $VF was: spr╃”﻿— */(docflavor);
         String s;
         if ((s = docflavor.getRepresentationClassName()).equals(sprpdo.spr_u2156__u201C_/* $VF was: spr⅖“ */(")z5zmz4omk1r-omK1r-o\"y/~"))) {
            try {
               this.spr_u222C__u201D__uFEFF__u2014_/* $VF was: spr∬”﻿— */((Printable)doc.getPrintData());
               this.spr_u00B6_.spr_u2535__u201D__uFEFF__u2014_/* $VF was: spr┵”﻿— */();
            } catch (ClassCastException classcastexception) {
               classcastexception.printStackTrace();
               this.spr_u2156__u201D__uFEFF__u2014_/* $VF was: spr⅖”﻿— */(103);
               throw new PrintException(classcastexception);
            } catch (IOException ioexception) {
               this.spr_u2156__u201D__uFEFF__u2014_/* $VF was: spr⅖”﻿— */(103);
               throw new PrintException(ioexception);
            }
         } else {
            this.spr_u2156__u201D__uFEFF__u2014_/* $VF was: spr⅖”﻿— */(103);
            throw new PrintException(new StringBuilder().insert(0, spreqm.spr_u2156__u201C_/* $VF was: spr⅖“ */("lxkszy~xpl|r9uuwje#6")).append(s).toString());
         }
      } else {
         this.spr_u2156__u201D__uFEFF__u2014_/* $VF was: spr⅖”﻿— */(103);
         throw new sprwnfa(spreqm.spr_u2156__u201C_/* $VF was: spr⅖“ */("pxowu\u007f}6\u007fzx`vd"), docflavor);
      }
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void spr_u222C__u201D__uFEFF__u2014_/* $VF was: spr∬”﻿— */(Printable printable) throws PrintException {
      try {
         try {
            synchronized (this) {
               if (this.spr_u00A9_ != null) {
                  throw new PrintException(sprpdo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\"w1~\"\u007f:;3i*u7r-|"));
               }

               this.spr_u00A9_ = new sprvpfa();
            }

            PrintService printservice = this.getPrintService();
            this.spr_u00A9_.setPrintService(printservice);
            if (this.spr_u2018_ == 0) {
               Copies copies = (Copies)printservice.getDefaultAttributeValue(Copies.class);
               this.spr_u2018_ = copies.getValue();
            }

            Object object;
            if (this.spr_u2031_ == null && (object = printservice.getDefaultAttributeValue(Media.class)) instanceof MediaSizeName) {
               this.spr_u2031_ = (MediaSizeName)object;
               this.spr_u2020_ = MediaSize.getMediaSizeForName(this.spr_u2031_);
            }

            if (this.spr_u2026_ == null) {
               this.spr_u2026_ = (OrientationRequested)printservice.getDefaultAttributeValue(OrientationRequested.class);
            }

            this.spr_u00A9_.setCopies(this.spr_u2018_);
            this.spr_u00A9_.setJobName(this.spr_u2021_);
            PageFormat pageformat = new PageFormat();
            if (this.spr_u2020_ != null) {
               MediaSize mediasize = MediaSize.getMediaSizeForName((MediaSizeName)this.spr_u2019_.get(Media.class));
               PrinterResolution printerresolution = (PrinterResolution)this.spr_u2019_.get(PrinterResolution.class);
               Paper paper = this.spr_u25A1__u201D__uFEFF__u2014_/* $VF was: spr□”﻿— */(mediasize, printerresolution);
               pageformat.setPaper(paper);
            }

            this.spr_u00A9_.setPrintable(printable, pageformat);
            this.spr_u00A9_.print(this.spr_u2019_);
            this.spr_u2156__u201D__uFEFF__u2014_/* $VF was: spr⅖”﻿— */(106);
         } catch (PrinterException printerexception) {
            this.spr_u2156__u201D__uFEFF__u2014_/* $VF was: spr⅖”﻿— */(103);
            throw new PrintException(printerexception);
         }
      } catch (Throwable throwable) {
         this.spr_u2156__u201D__uFEFF__u2014_/* $VF was: spr⅖”﻿— */(105);
         throw throwable;
      }

      this.spr_u2156__u201D__uFEFF__u2014_/* $VF was: spr⅖”﻿— */(105);
   }

   @Override
   public PrintService getPrintService() {
      return this.spr_u00B6_;
   }

   @Override
   public void addPrintJobListener(PrintJobListener printjoblistener) {
      synchronized (this) {
         if (printjoblistener != null) {
            if (this.spr_u2046_ == null) {
               this.spr_u2046_ = new Vector();
            }

            this.spr_u2046_.add(printjoblistener);
         }
      }
   }

   private void spr_u2156__u201D__uFEFF__u2014_(int arg0) {
      switch (arg0) {
         case 101:
         case 102:
         case 103:
         case 105:
         case 106:

            this.spr_u215C__u201D__uFEFF__u2014_();
         case 104:
         default:
            synchronized(this) {
               if (this.spr_u2046_ != null) {
                  PrintJobEvent var4 = new PrintJobEvent(this, arg0);

                  int var5;
                  for(int var10000 = var5 = 0; var10000 < this.spr_u2046_.size(); var10000 = var5) {
                     PrintJobListener var3 = (PrintJobListener)this.spr_u2046_.elementAt(var5);
                     switch (arg0) {
                        case 101:

                           var3.printJobCanceled(var4);
                           break;
                        case 102:
                           var3.printJobCompleted(var4);
                           break;
                        case 103:
                           var3.printJobFailed(var4);
                        case 104:
                        default:
                           break;
                        case 105:
                           var3.printJobNoMoreEvents(var4);
                           break;
                        case 106:
                           var3.printDataTransferCompleted(var4);
                     }

                     ++var5;
                  }
               }

            }
      }
   }

   private java.awt.print.Paper spr_u25A1__u201D__uFEFF__u2014_(javax.print.attribute.standard.MediaSize arg0, javax.print.attribute.standard.PrinterResolution arg1) {
      java.awt.print.Paper recoveredValue1 = new java.awt.print.Paper();
      java.awt.print.Paper recoveredValue2 = recoveredValue1;
      int[] recoveredValue3 = ((javax.print.attribute.standard.PrinterResolution)(arg1)).getResolution((int)(100));
      int recoveredValue4 = recoveredValue3[0];
      int recoveredValue5 = recoveredValue4;
      int[] recoveredValue6 = ((javax.print.attribute.standard.PrinterResolution)(arg1)).getResolution((int)(100));
      int recoveredValue7 = recoveredValue6[1];
      int recoveredValue8 = recoveredValue7;
      float recoveredValue9 = ((javax.print.attribute.standard.MediaSize)(arg0)).getX((int)(25400));
      float recoveredValue10 = (float)(recoveredValue5);
      float recoveredValue11 = (recoveredValue9 * recoveredValue10);
      int recoveredValue12 = (int)(recoveredValue11);
      double recoveredValue13 = (double)(recoveredValue12);
      float recoveredValue14 = ((javax.print.attribute.standard.MediaSize)(arg0)).getY((int)(25400));
      float recoveredValue15 = (float)(recoveredValue8);
      float recoveredValue16 = (recoveredValue14 * recoveredValue15);
      int recoveredValue17 = (int)(recoveredValue16);
      double recoveredValue18 = (double)(recoveredValue17);
      ((java.awt.print.Paper)(recoveredValue2)).setSize((double)(recoveredValue13), (double)(recoveredValue18));
      float recoveredValue19 = ((javax.print.attribute.standard.MediaSize)(arg0)).getX((int)(25400));
      float recoveredValue20 = (float)(recoveredValue5);
      float recoveredValue21 = (recoveredValue19 * recoveredValue20);
      int recoveredValue22 = (int)(recoveredValue21);
      double recoveredValue23 = (double)(recoveredValue22);
      float recoveredValue24 = ((javax.print.attribute.standard.MediaSize)(arg0)).getY((int)(25400));
      float recoveredValue25 = (float)(recoveredValue8);
      float recoveredValue26 = (recoveredValue24 * recoveredValue25);
      int recoveredValue27 = (int)(recoveredValue26);
      double recoveredValue28 = (double)(recoveredValue27);
      ((java.awt.print.Paper)(recoveredValue2)).setImageableArea((double)(0.0D), (double)(0.0D), (double)(recoveredValue23), (double)(recoveredValue28));
      return (java.awt.print.Paper)(recoveredValue2);
   }

   private void spr_u2543__u201D__uFEFF__u2014_(javax.print.DocFlavor arg0) throws javax.print.PrintException {
      javax.print.attribute.PrintRequestAttributeSet recoveredValue0 = ((com.spire.presentation.packages.sprhufa)(this)).spr_u2019_;
      javax.print.attribute.Attribute[] recoveredValue1 = ((javax.print.attribute.PrintRequestAttributeSet)(recoveredValue0)).toArray();
      javax.print.attribute.Attribute[] recoveredValue2 = recoveredValue1;
      int recoveredValue3 = recoveredValue1.length;
      int recoveredValue4 = recoveredValue3;
      int recoveredValue5 = 0;
      int recoveredValue6 = (int)(recoveredValue5);
      int recoveredValue7 = (int)(0);
      looprecoveredValue8: while (true) {
         if (recoveredValue7 >= recoveredValue4) {
            return;
         } else {
            javax.print.attribute.Attribute recoveredValue9 = recoveredValue2[recoveredValue6];
            javax.print.attribute.Attribute recoveredValue10 = recoveredValue9;
            java.lang.Class recoveredValue11 = ((javax.print.attribute.Attribute)(recoveredValue9)).getCategory();
            java.lang.Class recoveredValue12 = recoveredValue11;
            java.lang.Class recoveredValue13 = javax.print.attribute.standard.Destination.class;
            if (((java.lang.Object)(recoveredValue11)) != ((java.lang.Object)(recoveredValue13))) {
               java.lang.Class recoveredValue14 = javax.print.attribute.standard.JobName.class;
               if (((java.lang.Object)(recoveredValue12)) != ((java.lang.Object)(recoveredValue14))) {
                  java.lang.Class recoveredValue15 = javax.print.attribute.standard.Copies.class;
                  if (((java.lang.Object)(recoveredValue12)) != ((java.lang.Object)(recoveredValue15))) {
                     java.lang.Class recoveredValue16 = javax.print.attribute.standard.Media.class;
                     if (((java.lang.Object)(recoveredValue12)) != ((java.lang.Object)(recoveredValue16))) {
                        java.lang.Class recoveredValue17 = javax.print.attribute.standard.OrientationRequested.class;
                        if (((java.lang.Object)(recoveredValue12)) != ((java.lang.Object)(recoveredValue17))) {
                           int recoveredValue18 = recoveredValue6 + (1);
                           int recoveredValue19 = (int)(recoveredValue18);
                           int recoveredValue20 = (int)(recoveredValue18);
                           recoveredValue6 = recoveredValue19;
                           recoveredValue7 = recoveredValue20;
                           continue looprecoveredValue8;
                        } else {
                           javax.print.attribute.standard.OrientationRequested recoveredValue21 = (javax.print.attribute.standard.OrientationRequested)((java.lang.Object)(recoveredValue10));
                           ((com.spire.presentation.packages.sprhufa)(this)).spr_u2026_ = recoveredValue21;
                           int recoveredValue22 = recoveredValue6 + (1);
                           int recoveredValue23 = (int)(recoveredValue22);
                           int recoveredValue24 = (int)(recoveredValue22);
                           recoveredValue6 = recoveredValue23;
                           recoveredValue7 = recoveredValue24;
                           continue looprecoveredValue8;
                        }
                     } else {
                        boolean recoveredValue25 = ((java.lang.Object)(recoveredValue10) instanceof javax.print.attribute.standard.MediaSizeName);
                        if ((recoveredValue25 ? 1 : 0) == 0) {
                           int recoveredValue26 = recoveredValue6 + (1);
                           int recoveredValue27 = (int)(recoveredValue26);
                           int recoveredValue28 = (int)(recoveredValue26);
                           recoveredValue6 = recoveredValue27;
                           recoveredValue7 = recoveredValue28;
                           continue looprecoveredValue8;
                        } else {
                           javax.print.attribute.standard.MediaSizeName recoveredValue29 = (javax.print.attribute.standard.MediaSizeName)((java.lang.Object)(recoveredValue10));
                           ((com.spire.presentation.packages.sprhufa)(this)).spr_u2031_ = recoveredValue29;
                           com.spire.presentation.packages.sprtufa recoveredValue30 = ((com.spire.presentation.packages.sprhufa)(this)).spr_u00B6_;
                           boolean recoveredValue31 = ((com.spire.presentation.packages.sprtufa)(recoveredValue30)).isAttributeValueSupported((javax.print.attribute.Attribute)(recoveredValue10), (javax.print.DocFlavor)(null), (javax.print.attribute.AttributeSet)(null));
                           if ((recoveredValue31 ? 1 : 0) != 0) {
                              int recoveredValue32 = recoveredValue6 + (1);
                              int recoveredValue33 = (int)(recoveredValue32);
                              int recoveredValue34 = (int)(recoveredValue32);
                              recoveredValue6 = recoveredValue33;
                              recoveredValue7 = recoveredValue34;
                              continue looprecoveredValue8;
                           } else {
                              javax.print.attribute.standard.MediaSizeName recoveredValue35 = ((com.spire.presentation.packages.sprhufa)(this)).spr_u2031_;
                              javax.print.attribute.standard.MediaSize recoveredValue36 = javax.print.attribute.standard.MediaSize.getMediaSizeForName((javax.print.attribute.standard.MediaSizeName)(recoveredValue35));
                              ((com.spire.presentation.packages.sprhufa)(this)).spr_u2020_ = recoveredValue36;
                              int recoveredValue37 = recoveredValue6 + (1);
                              int recoveredValue38 = (int)(recoveredValue37);
                              int recoveredValue39 = (int)(recoveredValue37);
                              recoveredValue6 = recoveredValue38;
                              recoveredValue7 = recoveredValue39;
                              continue looprecoveredValue8;
                           }
                        }
                     }
                  } else {
                     javax.print.attribute.standard.Copies recoveredValue40 = (javax.print.attribute.standard.Copies)((java.lang.Object)(recoveredValue10));
                     int recoveredValue41 = ((javax.print.attribute.standard.Copies)(recoveredValue40)).getValue();
                     ((com.spire.presentation.packages.sprhufa)(this)).spr_u2018_ = recoveredValue41;
                     int recoveredValue42 = recoveredValue6 + (1);
                     int recoveredValue43 = (int)(recoveredValue42);
                     int recoveredValue44 = (int)(recoveredValue42);
                     recoveredValue6 = recoveredValue43;
                     recoveredValue7 = recoveredValue44;
                     continue looprecoveredValue8;
                  }
               } else {
                  javax.print.attribute.standard.JobName recoveredValue45 = (javax.print.attribute.standard.JobName)((java.lang.Object)(recoveredValue10));
                  java.lang.String recoveredValue46 = ((javax.print.attribute.standard.JobName)(recoveredValue45)).getValue();
                  ((com.spire.presentation.packages.sprhufa)(this)).spr_u2021_ = recoveredValue46;
                  int recoveredValue47 = recoveredValue6 + (1);
                  int recoveredValue48 = (int)(recoveredValue47);
                  int recoveredValue49 = (int)(recoveredValue47);
                  recoveredValue6 = recoveredValue48;
                  recoveredValue7 = recoveredValue49;
                  continue looprecoveredValue8;
               }
            } else {
               javax.print.attribute.standard.Destination recoveredValue50 = (javax.print.attribute.standard.Destination)((java.lang.Object)(recoveredValue10));
               java.net.URI recoveredValue51 = ((javax.print.attribute.standard.Destination)(recoveredValue50)).getURI();
               java.net.URI recoveredValue52 = recoveredValue51;
               java.lang.String recoveredValue53 = "file";
               java.lang.String recoveredValue54 = ((java.net.URI)(recoveredValue52)).getScheme();
               boolean recoveredValue55 = ((java.lang.String)(recoveredValue53)).equals((java.lang.Object)(recoveredValue54));
               if (!((recoveredValue55 ? 1 : 0) != 0)) {
                  this.spr_u2156__u201D__uFEFF__u2014_((int)(103));
                  javax.print.PrintException recoveredValue59 = new javax.print.PrintException((java.lang.String)((com.spire.presentation.packages.spreqm.spr_u2156__u201C_((java.lang.String)(("Xvb9w9ppz|,9CK_"))))));
                  throw recoveredValue59;
               }
               tryExitrecoveredValue60: {
         try {
                  java.io.File recoveredValue62 = new java.io.File((java.net.URI)(recoveredValue52));
                  java.lang.String recoveredValue63 = ((java.io.File)(recoveredValue62)).getPath();
                  ((com.spire.presentation.packages.sprhufa)(this)).spr_u201C_ = recoveredValue63;
                  
                  break tryExitrecoveredValue60;
               } catch (java.lang.Exception recoveredValue65) {
                  javax.print.PrintException recoveredValue67 = new javax.print.PrintException((java.lang.Exception)(recoveredValue65));
                  throw recoveredValue67;
               }
               }
               java.lang.SecurityManager recoveredValue68 = java.lang.System.getSecurityManager();
               java.lang.SecurityManager recoveredValue69 = recoveredValue68;
               if (recoveredValue68 == null) {
                  int recoveredValue70 = recoveredValue6 + (1);
                  int recoveredValue71 = (int)(recoveredValue70);
                  int recoveredValue72 = (int)(recoveredValue70);
                  recoveredValue6 = recoveredValue71;
                  recoveredValue7 = recoveredValue72;
                  continue looprecoveredValue8;
               } else {
                  tryExitrecoveredValue73: {
            try {
                     java.lang.String recoveredValue74 = ((com.spire.presentation.packages.sprhufa)(this)).spr_u201C_;
                     ((java.lang.SecurityManager)(recoveredValue69)).checkWrite((java.lang.String)(recoveredValue74));
                     
                     break tryExitrecoveredValue73;
                  } catch (java.lang.SecurityException recoveredValue76) {
                     this.spr_u2156__u201D__uFEFF__u2014_((int)(103));
                     javax.print.PrintException recoveredValue78 = new javax.print.PrintException((java.lang.Exception)(recoveredValue76));
                     throw recoveredValue78;
                  }
                  }
                  int recoveredValue79 = recoveredValue6 + (1);
                  int recoveredValue80 = (int)(recoveredValue79);
                  int recoveredValue81 = (int)(recoveredValue79);
                  recoveredValue6 = recoveredValue80;
                  recoveredValue7 = recoveredValue81;
                  continue looprecoveredValue8;
               }
            }
         }
      }
   }

   private void spr_u215C__u201D__uFEFF__u2014_() {
      javax.print.Doc recoveredValue0 = ((com.spire.presentation.packages.sprhufa)(this)).spr_u201D_;
      if (!(recoveredValue0 != null)) {
         return;
      }
      java.lang.Object recoveredValue1 = null;
      java.lang.Object recoveredValue8;
      tryExitrecoveredValue2: {
try {
         javax.print.Doc recoveredValue3 = ((com.spire.presentation.packages.sprhufa)(this)).spr_u201D_;
         java.lang.Object recoveredValue4 = ((javax.print.Doc)(recoveredValue3)).getPrintData();
         java.lang.Object recoveredValue5 = recoveredValue4;
         recoveredValue8 = (java.lang.Object)(recoveredValue5);
         break tryExitrecoveredValue2;
      } catch (java.io.IOException recoveredValue7) {
         return;
      }
      }
      java.io.InputStream recoveredValue9 = ((com.spire.presentation.packages.sprhufa)(this)).spr_u203C_;
      if (!(recoveredValue9 == null)) {
         tryExitrecoveredValue10: {
   try {
            java.io.InputStream recoveredValue11 = ((com.spire.presentation.packages.sprhufa)(this)).spr_u203C_;
            ((java.io.InputStream)(recoveredValue11)).close();
            
            break tryExitrecoveredValue10;
         } catch (java.io.IOException recoveredValue13) {
            tryExitrecoveredValue14: {
      try {
               
               break tryExitrecoveredValue14;
            } catch (java.lang.Throwable recoveredValue16) {
               ((com.spire.presentation.packages.sprhufa)(this)).spr_u203C_ = null;
               throw recoveredValue16;
            }
            }
            ((com.spire.presentation.packages.sprhufa)(this)).spr_u203C_ = null;
            return;
         } catch (java.lang.Throwable recoveredValue17) {
            ((com.spire.presentation.packages.sprhufa)(this)).spr_u203C_ = null;
            throw recoveredValue17;
         }
         }
         ((com.spire.presentation.packages.sprhufa)(this)).spr_u203C_ = null;
         return;
      }
      java.io.Reader recoveredValue18 = ((com.spire.presentation.packages.sprhufa)(this)).spr_u2122_;
      if (!(recoveredValue18 == null)) {
         tryExitrecoveredValue19: {
   try {
            java.io.Reader recoveredValue20 = ((com.spire.presentation.packages.sprhufa)(this)).spr_u2122_;
            ((java.io.Reader)(recoveredValue20)).close();
            
            break tryExitrecoveredValue19;
         } catch (java.io.IOException recoveredValue22) {
            tryExitrecoveredValue23: {
      try {
               
               break tryExitrecoveredValue23;
            } catch (java.lang.Throwable recoveredValue25) {
               ((com.spire.presentation.packages.sprhufa)(this)).spr_u2122_ = null;
               throw recoveredValue25;
            }
            }
            ((com.spire.presentation.packages.sprhufa)(this)).spr_u2122_ = null;
            return;
         } catch (java.lang.Throwable recoveredValue26) {
            ((com.spire.presentation.packages.sprhufa)(this)).spr_u2122_ = null;
            throw recoveredValue26;
         }
         }
         ((com.spire.presentation.packages.sprhufa)(this)).spr_u2122_ = null;
         return;
      }
      boolean recoveredValue27 = ((java.lang.Object)(recoveredValue8) instanceof java.io.InputStream);
      if (!((recoveredValue27 ? 1 : 0) == 0)) {
         try {
            java.io.InputStream recoveredValue28 = (java.io.InputStream)((java.lang.Object)(recoveredValue8));
            ((java.io.InputStream)(recoveredValue28)).close();
            return;
         } catch (java.io.IOException recoveredValue29) {
            return;
         }
      }
      boolean recoveredValue30 = ((java.lang.Object)(recoveredValue8) instanceof java.io.Reader);
      if (!((recoveredValue30 ? 1 : 0) == 0)) {
         try {
            java.io.Reader recoveredValue31 = (java.io.Reader)((java.lang.Object)(recoveredValue8));
            ((java.io.Reader)(recoveredValue31)).close();
            return;
         } catch (java.io.IOException recoveredValue32) {
            return;
         }
      }
      return;
   }

   private synchronized void spr_u2156__u201C__uFEFF__u2014_(javax.print.Doc arg0, javax.print.attribute.PrintRequestAttributeSet arg1) {
      javax.print.attribute.HashPrintRequestAttributeSet recoveredValue1 = new javax.print.attribute.HashPrintRequestAttributeSet();
      ((com.spire.presentation.packages.sprhufa)(this)).spr_u2019_ = recoveredValue1;
      javax.print.attribute.HashPrintJobAttributeSet recoveredValue3 = new javax.print.attribute.HashPrintJobAttributeSet();
      ((com.spire.presentation.packages.sprhufa)(this)).spr_u00AE_ = recoveredValue3;
      if (arg1 == null) {
         javax.print.attribute.DocAttributeSet recoveredValue4 = ((javax.print.Doc)(arg0)).getAttributes();
         javax.print.attribute.DocAttributeSet recoveredValue5 = recoveredValue4;
         if (recoveredValue4 == null) {
            java.lang.String recoveredValue6 = "";
            java.lang.String recoveredValue7 = recoveredValue6;
            java.lang.String recoveredValue8 = (java.lang.String)(recoveredValue7);
            java.lang.String recoveredValue18;
            java.lang.String recoveredValue19;
            tryExitrecoveredValue9: {
      try {
               java.lang.String recoveredValue10 = "n0~15-z.~";
               java.lang.String recoveredValue11 = com.spire.presentation.packages.sprpdo.spr_u2156__u201C_((java.lang.String)(recoveredValue10));
               java.lang.String recoveredValue12 = java.lang.System.getProperty((java.lang.String)(recoveredValue11));
               java.lang.String recoveredValue13 = recoveredValue12;
               recoveredValue8 = (java.lang.String)(recoveredValue13);
               recoveredValue18 = (java.lang.String)(recoveredValue13);
      recoveredValue19 = (java.lang.String)(recoveredValue13);
               break tryExitrecoveredValue9;
            } catch (java.lang.SecurityException recoveredValue15) {
               java.lang.String recoveredValue16 = recoveredValue8;
               recoveredValue18 = (java.lang.String)(recoveredValue16);
      recoveredValue19 = (java.lang.String)(recoveredValue16);
               break tryExitrecoveredValue9;
            }
            }
            joinrecoveredValue20: {
      if (recoveredValue19 == null) {
               java.lang.Class recoveredValue21 = javax.print.attribute.standard.RequestingUserName.class;
               javax.print.attribute.Attribute recoveredValue22 = ((javax.print.attribute.PrintRequestAttributeSet)(arg1)).get((java.lang.Class)(recoveredValue21));
               javax.print.attribute.standard.RequestingUserName recoveredValue23 = (javax.print.attribute.standard.RequestingUserName)((java.lang.Object)(recoveredValue22));
               javax.print.attribute.standard.RequestingUserName recoveredValue24 = recoveredValue23;
               if (recoveredValue23 == null) {
                  javax.print.attribute.PrintJobAttributeSet recoveredValue25 = ((com.spire.presentation.packages.sprhufa)(this)).spr_u00AE_;
                  javax.print.attribute.standard.JobOriginatingUserName recoveredValue28 = new javax.print.attribute.standard.JobOriginatingUserName((java.lang.String)(("")), (java.util.Locale)(null));
                  boolean recoveredValue29 = ((javax.print.attribute.PrintJobAttributeSet)(recoveredValue25)).add((javax.print.attribute.Attribute)(recoveredValue28));
                  
                  break joinrecoveredValue20;
               } else {
                  javax.print.attribute.PrintJobAttributeSet recoveredValue31 = ((com.spire.presentation.packages.sprhufa)(this)).spr_u00AE_;
                  javax.print.attribute.standard.JobOriginatingUserName recoveredValue35 = new javax.print.attribute.standard.JobOriginatingUserName((java.lang.String)((((javax.print.attribute.standard.RequestingUserName)(recoveredValue24)).getValue())), (java.util.Locale)((((javax.print.attribute.standard.RequestingUserName)(recoveredValue24)).getLocale())));
                  boolean recoveredValue36 = ((javax.print.attribute.PrintJobAttributeSet)(recoveredValue31)).add((javax.print.attribute.Attribute)(recoveredValue35));
                  
                  break joinrecoveredValue20;
               }
            } else {
               java.lang.String recoveredValue38 = "";
               boolean recoveredValue39 = ((java.lang.String)(recoveredValue18)).equals((java.lang.Object)(recoveredValue38));
               if ((recoveredValue39 ? 1 : 0) == 0) {
                  javax.print.attribute.PrintJobAttributeSet recoveredValue40 = ((com.spire.presentation.packages.sprhufa)(this)).spr_u00AE_;
                  javax.print.attribute.standard.JobOriginatingUserName recoveredValue42 = new javax.print.attribute.standard.JobOriginatingUserName((java.lang.String)(recoveredValue18), (java.util.Locale)(null));
                  boolean recoveredValue43 = ((javax.print.attribute.PrintJobAttributeSet)(recoveredValue40)).add((javax.print.attribute.Attribute)(recoveredValue42));
                  
                  break joinrecoveredValue20;
               } else {
                  java.lang.Class recoveredValue45 = javax.print.attribute.standard.RequestingUserName.class;
                  javax.print.attribute.Attribute recoveredValue46 = ((javax.print.attribute.PrintRequestAttributeSet)(arg1)).get((java.lang.Class)(recoveredValue45));
                  javax.print.attribute.standard.RequestingUserName recoveredValue47 = (javax.print.attribute.standard.RequestingUserName)((java.lang.Object)(recoveredValue46));
                  javax.print.attribute.standard.RequestingUserName recoveredValue48 = recoveredValue47;
                  if (recoveredValue47 == null) {
                     javax.print.attribute.PrintJobAttributeSet recoveredValue49 = ((com.spire.presentation.packages.sprhufa)(this)).spr_u00AE_;
                     javax.print.attribute.standard.JobOriginatingUserName recoveredValue52 = new javax.print.attribute.standard.JobOriginatingUserName((java.lang.String)(("")), (java.util.Locale)(null));
                     boolean recoveredValue53 = ((javax.print.attribute.PrintJobAttributeSet)(recoveredValue49)).add((javax.print.attribute.Attribute)(recoveredValue52));
                     
                     break joinrecoveredValue20;
                  } else {
                     javax.print.attribute.PrintJobAttributeSet recoveredValue55 = ((com.spire.presentation.packages.sprhufa)(this)).spr_u00AE_;
                     javax.print.attribute.standard.JobOriginatingUserName recoveredValue59 = new javax.print.attribute.standard.JobOriginatingUserName((java.lang.String)((((javax.print.attribute.standard.RequestingUserName)(recoveredValue48)).getValue())), (java.util.Locale)((((javax.print.attribute.standard.RequestingUserName)(recoveredValue48)).getLocale())));
                     boolean recoveredValue60 = ((javax.print.attribute.PrintJobAttributeSet)(recoveredValue55)).add((javax.print.attribute.Attribute)(recoveredValue59));
                     
                     break joinrecoveredValue20;
                  }
               }
            }
            }
            javax.print.attribute.PrintJobAttributeSet recoveredValue62 = ((com.spire.presentation.packages.sprhufa)(this)).spr_u00AE_;
            java.lang.Class recoveredValue63 = javax.print.attribute.standard.JobName.class;
            javax.print.attribute.Attribute recoveredValue64 = ((javax.print.attribute.PrintJobAttributeSet)(recoveredValue62)).get((java.lang.Class)(recoveredValue63));
            joinrecoveredValue65: {
      if (recoveredValue64 != null) {
               
               break joinrecoveredValue65;
            } else {
               if (recoveredValue5 == null) {
                  java.lang.StringBuilder recoveredValue68 = new java.lang.StringBuilder();
                  java.lang.String recoveredValue69 = "SFJ6Sy{,";
                  java.lang.String recoveredValue70 = com.spire.presentation.packages.spreqm.spr_u2156__u201C_((java.lang.String)(recoveredValue69));
                  java.lang.StringBuilder recoveredValue71 = ((java.lang.StringBuilder)(recoveredValue68)).insert((int)(0), (java.lang.String)(recoveredValue70));
                  java.lang.StringBuilder recoveredValue72 = ((java.lang.StringBuilder)(recoveredValue71)).append((java.lang.Object)(arg0));
                  java.lang.String recoveredValue73 = ((java.lang.StringBuilder)(recoveredValue72)).toString();
                  java.lang.String recoveredValue74 = recoveredValue73;
                  java.lang.String recoveredValue75 = (java.lang.String)(recoveredValue74);
                  java.lang.String recoveredValue91;
                  java.lang.Object recoveredValue92;
                  java.lang.String recoveredValue93;
                  java.lang.Object recoveredValue94;
                  tryExitrecoveredValue76: {
            tryExitrecoveredValue77: {
            try {
                     java.lang.Object recoveredValue78 = ((javax.print.Doc)(arg0)).getPrintData();
                     java.lang.Object recoveredValue79 = recoveredValue78;
                     boolean recoveredValue80 = ((java.lang.Object)(recoveredValue78) instanceof java.net.URL);
                     if ((recoveredValue80 ? 1 : 0) == 0) {
                        recoveredValue93 = (java.lang.String)(recoveredValue74);
            recoveredValue94 = (java.lang.Object)(recoveredValue79);
                        break tryExitrecoveredValue77;
                     } else {
                        java.lang.Object recoveredValue82 = ((javax.print.Doc)(arg0)).getPrintData();
                        java.net.URL recoveredValue83 = (java.net.URL)((java.lang.Object)(recoveredValue82));
                        java.net.URL recoveredValue84 = (java.net.URL)((java.lang.Object)(recoveredValue83));
                        java.lang.String recoveredValue85 = ((java.net.URL)(recoveredValue84)).toString();
                        java.lang.String recoveredValue86 = recoveredValue85;
                        recoveredValue75 = (java.lang.String)(recoveredValue86);
                        recoveredValue91 = (java.lang.String)(recoveredValue86);
            recoveredValue92 = (java.lang.Object)(recoveredValue79);
                        break tryExitrecoveredValue76;
                     }
                  } catch (java.io.IOException recoveredValue88) {
                     java.lang.String recoveredValue89 = recoveredValue75;
                     recoveredValue93 = (java.lang.String)(recoveredValue89);
            recoveredValue94 = (java.lang.Object)(recoveredValue88);
                     break tryExitrecoveredValue77;
                  }
                  }
                  javax.print.attribute.standard.JobName recoveredValue96 = new javax.print.attribute.standard.JobName((java.lang.String)(recoveredValue93), (java.util.Locale)(null));
                  javax.print.attribute.standard.JobName recoveredValue97 = recoveredValue96;
                  javax.print.attribute.PrintJobAttributeSet recoveredValue98 = ((com.spire.presentation.packages.sprhufa)(this)).spr_u00AE_;
                  boolean recoveredValue99 = ((javax.print.attribute.PrintJobAttributeSet)(recoveredValue98)).add((javax.print.attribute.Attribute)(recoveredValue97));
                  
                  break joinrecoveredValue65;
            
                  }
                  javax.print.attribute.standard.JobName recoveredValue102 = new javax.print.attribute.standard.JobName((java.lang.String)(recoveredValue91), (java.util.Locale)(null));
                  javax.print.attribute.standard.JobName recoveredValue103 = recoveredValue102;
                  javax.print.attribute.PrintJobAttributeSet recoveredValue104 = ((com.spire.presentation.packages.sprhufa)(this)).spr_u00AE_;
                  boolean recoveredValue105 = ((javax.print.attribute.PrintJobAttributeSet)(recoveredValue104)).add((javax.print.attribute.Attribute)(recoveredValue103));
                  
                  break joinrecoveredValue65;
               } else {
                  java.lang.Class recoveredValue107 = javax.print.attribute.standard.DocumentName.class;
                  javax.print.attribute.Attribute recoveredValue108 = ((javax.print.attribute.DocAttributeSet)(recoveredValue5)).get((java.lang.Class)(recoveredValue107));
                  if (recoveredValue108 == null) {
                     java.lang.StringBuilder recoveredValue110 = new java.lang.StringBuilder();
                     java.lang.String recoveredValue111 = "SFJ6Sy{,";
                     java.lang.String recoveredValue112 = com.spire.presentation.packages.spreqm.spr_u2156__u201C_((java.lang.String)(recoveredValue111));
                     java.lang.StringBuilder recoveredValue113 = ((java.lang.StringBuilder)(recoveredValue110)).insert((int)(0), (java.lang.String)(recoveredValue112));
                     java.lang.StringBuilder recoveredValue114 = ((java.lang.StringBuilder)(recoveredValue113)).append((java.lang.Object)(arg0));
                     java.lang.String recoveredValue115 = ((java.lang.StringBuilder)(recoveredValue114)).toString();
                     java.lang.String recoveredValue116 = recoveredValue115;
                     java.lang.String recoveredValue117 = (java.lang.String)(recoveredValue116);
                     java.lang.String recoveredValue133;
                     java.lang.Object recoveredValue134;
                     java.lang.String recoveredValue135;
                     java.lang.Object recoveredValue136;
                     tryExitrecoveredValue118: {
               tryExitrecoveredValue119: {
               try {
                        java.lang.Object recoveredValue120 = ((javax.print.Doc)(arg0)).getPrintData();
                        java.lang.Object recoveredValue121 = recoveredValue120;
                        boolean recoveredValue122 = ((java.lang.Object)(recoveredValue120) instanceof java.net.URL);
                        if ((recoveredValue122 ? 1 : 0) == 0) {
                           recoveredValue135 = (java.lang.String)(recoveredValue116);
               recoveredValue136 = (java.lang.Object)(recoveredValue121);
                           break tryExitrecoveredValue119;
                        } else {
                           java.lang.Object recoveredValue124 = ((javax.print.Doc)(arg0)).getPrintData();
                           java.net.URL recoveredValue125 = (java.net.URL)((java.lang.Object)(recoveredValue124));
                           java.net.URL recoveredValue126 = (java.net.URL)((java.lang.Object)(recoveredValue125));
                           java.lang.String recoveredValue127 = ((java.net.URL)(recoveredValue126)).toString();
                           java.lang.String recoveredValue128 = recoveredValue127;
                           recoveredValue117 = (java.lang.String)(recoveredValue128);
                           recoveredValue133 = (java.lang.String)(recoveredValue128);
               recoveredValue134 = (java.lang.Object)(recoveredValue121);
                           break tryExitrecoveredValue118;
                        }
                     } catch (java.io.IOException recoveredValue130) {
                        java.lang.String recoveredValue131 = recoveredValue117;
                        recoveredValue135 = (java.lang.String)(recoveredValue131);
               recoveredValue136 = (java.lang.Object)(recoveredValue130);
                        break tryExitrecoveredValue119;
                     }
                     }
                     javax.print.attribute.standard.JobName recoveredValue138 = new javax.print.attribute.standard.JobName((java.lang.String)(recoveredValue135), (java.util.Locale)(null));
                     javax.print.attribute.standard.JobName recoveredValue139 = recoveredValue138;
                     javax.print.attribute.PrintJobAttributeSet recoveredValue140 = ((com.spire.presentation.packages.sprhufa)(this)).spr_u00AE_;
                     boolean recoveredValue141 = ((javax.print.attribute.PrintJobAttributeSet)(recoveredValue140)).add((javax.print.attribute.Attribute)(recoveredValue139));
                     
                     break joinrecoveredValue65;
               
                     }
                     javax.print.attribute.standard.JobName recoveredValue144 = new javax.print.attribute.standard.JobName((java.lang.String)(recoveredValue133), (java.util.Locale)(null));
                     javax.print.attribute.standard.JobName recoveredValue145 = recoveredValue144;
                     javax.print.attribute.PrintJobAttributeSet recoveredValue146 = ((com.spire.presentation.packages.sprhufa)(this)).spr_u00AE_;
                     boolean recoveredValue147 = ((javax.print.attribute.PrintJobAttributeSet)(recoveredValue146)).add((javax.print.attribute.Attribute)(recoveredValue145));
                     
                     break joinrecoveredValue65;
                  } else {
                     java.lang.Class recoveredValue149 = javax.print.attribute.standard.DocumentName.class;
                     javax.print.attribute.Attribute recoveredValue150 = ((javax.print.attribute.DocAttributeSet)(recoveredValue5)).get((java.lang.Class)(recoveredValue149));
                     javax.print.attribute.standard.DocumentName recoveredValue151 = (javax.print.attribute.standard.DocumentName)((java.lang.Object)(recoveredValue150));
                     javax.print.attribute.standard.DocumentName recoveredValue152 = recoveredValue151;
                     javax.print.attribute.standard.JobName recoveredValue156 = new javax.print.attribute.standard.JobName((java.lang.String)((((javax.print.attribute.standard.DocumentName)(recoveredValue152)).getValue())), (java.util.Locale)((((javax.print.attribute.standard.DocumentName)(recoveredValue152)).getLocale())));
                     javax.print.attribute.standard.JobName recoveredValue157 = recoveredValue156;
                     javax.print.attribute.PrintJobAttributeSet recoveredValue158 = ((com.spire.presentation.packages.sprhufa)(this)).spr_u00AE_;
                     boolean recoveredValue159 = ((javax.print.attribute.PrintJobAttributeSet)(recoveredValue158)).add((javax.print.attribute.Attribute)(recoveredValue157));
                     
                     break joinrecoveredValue65;
                  }
               }
            }
            }
            javax.print.attribute.PrintJobAttributeSet recoveredValue161 = ((com.spire.presentation.packages.sprhufa)(this)).spr_u00AE_;
            javax.print.attribute.PrintJobAttributeSet recoveredValue162 = javax.print.attribute.AttributeSetUtilities.unmodifiableView((javax.print.attribute.PrintJobAttributeSet)(recoveredValue161));
            ((com.spire.presentation.packages.sprhufa)(this)).spr_u00AE_ = recoveredValue162;
            return;
         } else {
            javax.print.attribute.Attribute[] recoveredValue163 = ((javax.print.attribute.DocAttributeSet)(recoveredValue5)).toArray();
            javax.print.attribute.Attribute[] recoveredValue164 = recoveredValue163;
            int recoveredValue165 = 0;
            int recoveredValue166 = (int)(recoveredValue165);
            int recoveredValue167 = (int)(0);
            looprecoveredValue168: while (true) {
               int recoveredValue169 = recoveredValue164.length;
               if (recoveredValue167 >= recoveredValue169) {
                  java.lang.String recoveredValue170 = "";
                  java.lang.String recoveredValue171 = recoveredValue170;
                  java.lang.String recoveredValue172 = (java.lang.String)(recoveredValue171);
                  java.lang.String recoveredValue182;
                  java.lang.String recoveredValue183;
                  tryExitrecoveredValue173: {
            try {
                     java.lang.String recoveredValue174 = "n0~15-z.~";
                     java.lang.String recoveredValue175 = com.spire.presentation.packages.sprpdo.spr_u2156__u201C_((java.lang.String)(recoveredValue174));
                     java.lang.String recoveredValue176 = java.lang.System.getProperty((java.lang.String)(recoveredValue175));
                     java.lang.String recoveredValue177 = recoveredValue176;
                     recoveredValue172 = (java.lang.String)(recoveredValue177);
                     recoveredValue182 = (java.lang.String)(recoveredValue177);
            recoveredValue183 = (java.lang.String)(recoveredValue177);
                     break tryExitrecoveredValue173;
                  } catch (java.lang.SecurityException recoveredValue179) {
                     java.lang.String recoveredValue180 = recoveredValue172;
                     recoveredValue182 = (java.lang.String)(recoveredValue180);
            recoveredValue183 = (java.lang.String)(recoveredValue180);
                     break tryExitrecoveredValue173;
                  }
                  }
                  joinrecoveredValue184: {
            if (recoveredValue183 == null) {
                     java.lang.Class recoveredValue185 = javax.print.attribute.standard.RequestingUserName.class;
                     javax.print.attribute.Attribute recoveredValue186 = ((javax.print.attribute.PrintRequestAttributeSet)(arg1)).get((java.lang.Class)(recoveredValue185));
                     javax.print.attribute.standard.RequestingUserName recoveredValue187 = (javax.print.attribute.standard.RequestingUserName)((java.lang.Object)(recoveredValue186));
                     javax.print.attribute.standard.RequestingUserName recoveredValue188 = recoveredValue187;
                     if (recoveredValue187 == null) {
                        javax.print.attribute.PrintJobAttributeSet recoveredValue189 = ((com.spire.presentation.packages.sprhufa)(this)).spr_u00AE_;
                        javax.print.attribute.standard.JobOriginatingUserName recoveredValue192 = new javax.print.attribute.standard.JobOriginatingUserName((java.lang.String)(("")), (java.util.Locale)(null));
                        boolean recoveredValue193 = ((javax.print.attribute.PrintJobAttributeSet)(recoveredValue189)).add((javax.print.attribute.Attribute)(recoveredValue192));
                        
                        break joinrecoveredValue184;
                     } else {
                        javax.print.attribute.PrintJobAttributeSet recoveredValue195 = ((com.spire.presentation.packages.sprhufa)(this)).spr_u00AE_;
                        javax.print.attribute.standard.JobOriginatingUserName recoveredValue199 = new javax.print.attribute.standard.JobOriginatingUserName((java.lang.String)((((javax.print.attribute.standard.RequestingUserName)(recoveredValue188)).getValue())), (java.util.Locale)((((javax.print.attribute.standard.RequestingUserName)(recoveredValue188)).getLocale())));
                        boolean recoveredValue200 = ((javax.print.attribute.PrintJobAttributeSet)(recoveredValue195)).add((javax.print.attribute.Attribute)(recoveredValue199));
                        
                        break joinrecoveredValue184;
                     }
                  } else {
                     java.lang.String recoveredValue202 = "";
                     boolean recoveredValue203 = ((java.lang.String)(recoveredValue182)).equals((java.lang.Object)(recoveredValue202));
                     if ((recoveredValue203 ? 1 : 0) == 0) {
                        javax.print.attribute.PrintJobAttributeSet recoveredValue204 = ((com.spire.presentation.packages.sprhufa)(this)).spr_u00AE_;
                        javax.print.attribute.standard.JobOriginatingUserName recoveredValue206 = new javax.print.attribute.standard.JobOriginatingUserName((java.lang.String)(recoveredValue182), (java.util.Locale)(null));
                        boolean recoveredValue207 = ((javax.print.attribute.PrintJobAttributeSet)(recoveredValue204)).add((javax.print.attribute.Attribute)(recoveredValue206));
                        
                        break joinrecoveredValue184;
                     } else {
                        java.lang.Class recoveredValue209 = javax.print.attribute.standard.RequestingUserName.class;
                        javax.print.attribute.Attribute recoveredValue210 = ((javax.print.attribute.PrintRequestAttributeSet)(arg1)).get((java.lang.Class)(recoveredValue209));
                        javax.print.attribute.standard.RequestingUserName recoveredValue211 = (javax.print.attribute.standard.RequestingUserName)((java.lang.Object)(recoveredValue210));
                        javax.print.attribute.standard.RequestingUserName recoveredValue212 = recoveredValue211;
                        if (recoveredValue211 == null) {
                           javax.print.attribute.PrintJobAttributeSet recoveredValue213 = ((com.spire.presentation.packages.sprhufa)(this)).spr_u00AE_;
                           javax.print.attribute.standard.JobOriginatingUserName recoveredValue216 = new javax.print.attribute.standard.JobOriginatingUserName((java.lang.String)(("")), (java.util.Locale)(null));
                           boolean recoveredValue217 = ((javax.print.attribute.PrintJobAttributeSet)(recoveredValue213)).add((javax.print.attribute.Attribute)(recoveredValue216));
                           
                           break joinrecoveredValue184;
                        } else {
                           javax.print.attribute.PrintJobAttributeSet recoveredValue219 = ((com.spire.presentation.packages.sprhufa)(this)).spr_u00AE_;
                           javax.print.attribute.standard.JobOriginatingUserName recoveredValue223 = new javax.print.attribute.standard.JobOriginatingUserName((java.lang.String)((((javax.print.attribute.standard.RequestingUserName)(recoveredValue212)).getValue())), (java.util.Locale)((((javax.print.attribute.standard.RequestingUserName)(recoveredValue212)).getLocale())));
                           boolean recoveredValue224 = ((javax.print.attribute.PrintJobAttributeSet)(recoveredValue219)).add((javax.print.attribute.Attribute)(recoveredValue223));
                           
                           break joinrecoveredValue184;
                        }
                     }
                  }
                  }
                  javax.print.attribute.PrintJobAttributeSet recoveredValue226 = ((com.spire.presentation.packages.sprhufa)(this)).spr_u00AE_;
                  java.lang.Class recoveredValue227 = javax.print.attribute.standard.JobName.class;
                  javax.print.attribute.Attribute recoveredValue228 = ((javax.print.attribute.PrintJobAttributeSet)(recoveredValue226)).get((java.lang.Class)(recoveredValue227));
                  joinrecoveredValue229: {
            if (recoveredValue228 != null) {
                     
                     break joinrecoveredValue229;
                  } else {
                     if (recoveredValue5 == null) {
                        java.lang.StringBuilder recoveredValue232 = new java.lang.StringBuilder();
                        java.lang.String recoveredValue233 = "SFJ6Sy{,";
                        java.lang.String recoveredValue234 = com.spire.presentation.packages.spreqm.spr_u2156__u201C_((java.lang.String)(recoveredValue233));
                        java.lang.StringBuilder recoveredValue235 = ((java.lang.StringBuilder)(recoveredValue232)).insert((int)(0), (java.lang.String)(recoveredValue234));
                        java.lang.StringBuilder recoveredValue236 = ((java.lang.StringBuilder)(recoveredValue235)).append((java.lang.Object)(arg0));
                        java.lang.String recoveredValue237 = ((java.lang.StringBuilder)(recoveredValue236)).toString();
                        java.lang.String recoveredValue238 = recoveredValue237;
                        java.lang.String recoveredValue239 = (java.lang.String)(recoveredValue238);
                        java.lang.String recoveredValue255;
                        java.lang.Object recoveredValue256;
                        java.lang.String recoveredValue257;
                        java.lang.Object recoveredValue258;
                        tryExitrecoveredValue240: {
                  tryExitrecoveredValue241: {
                  try {
                           java.lang.Object recoveredValue242 = ((javax.print.Doc)(arg0)).getPrintData();
                           java.lang.Object recoveredValue243 = recoveredValue242;
                           boolean recoveredValue244 = ((java.lang.Object)(recoveredValue242) instanceof java.net.URL);
                           if ((recoveredValue244 ? 1 : 0) == 0) {
                              recoveredValue257 = (java.lang.String)(recoveredValue238);
                  recoveredValue258 = (java.lang.Object)(recoveredValue243);
                              break tryExitrecoveredValue241;
                           } else {
                              java.lang.Object recoveredValue246 = ((javax.print.Doc)(arg0)).getPrintData();
                              java.net.URL recoveredValue247 = (java.net.URL)((java.lang.Object)(recoveredValue246));
                              java.net.URL recoveredValue248 = (java.net.URL)((java.lang.Object)(recoveredValue247));
                              java.lang.String recoveredValue249 = ((java.net.URL)(recoveredValue248)).toString();
                              java.lang.String recoveredValue250 = recoveredValue249;
                              recoveredValue239 = (java.lang.String)(recoveredValue250);
                              recoveredValue255 = (java.lang.String)(recoveredValue250);
                  recoveredValue256 = (java.lang.Object)(recoveredValue243);
                              break tryExitrecoveredValue240;
                           }
                        } catch (java.io.IOException recoveredValue252) {
                           java.lang.String recoveredValue253 = recoveredValue239;
                           recoveredValue257 = (java.lang.String)(recoveredValue253);
                  recoveredValue258 = (java.lang.Object)(recoveredValue252);
                           break tryExitrecoveredValue241;
                        }
                        }
                        javax.print.attribute.standard.JobName recoveredValue260 = new javax.print.attribute.standard.JobName((java.lang.String)(recoveredValue257), (java.util.Locale)(null));
                        javax.print.attribute.standard.JobName recoveredValue261 = recoveredValue260;
                        javax.print.attribute.PrintJobAttributeSet recoveredValue262 = ((com.spire.presentation.packages.sprhufa)(this)).spr_u00AE_;
                        boolean recoveredValue263 = ((javax.print.attribute.PrintJobAttributeSet)(recoveredValue262)).add((javax.print.attribute.Attribute)(recoveredValue261));
                        
                        break joinrecoveredValue229;
                  
                        }
                        javax.print.attribute.standard.JobName recoveredValue266 = new javax.print.attribute.standard.JobName((java.lang.String)(recoveredValue255), (java.util.Locale)(null));
                        javax.print.attribute.standard.JobName recoveredValue267 = recoveredValue266;
                        javax.print.attribute.PrintJobAttributeSet recoveredValue268 = ((com.spire.presentation.packages.sprhufa)(this)).spr_u00AE_;
                        boolean recoveredValue269 = ((javax.print.attribute.PrintJobAttributeSet)(recoveredValue268)).add((javax.print.attribute.Attribute)(recoveredValue267));
                        
                        break joinrecoveredValue229;
                     } else {
                        java.lang.Class recoveredValue271 = javax.print.attribute.standard.DocumentName.class;
                        javax.print.attribute.Attribute recoveredValue272 = ((javax.print.attribute.DocAttributeSet)(recoveredValue5)).get((java.lang.Class)(recoveredValue271));
                        if (recoveredValue272 == null) {
                           java.lang.StringBuilder recoveredValue274 = new java.lang.StringBuilder();
                           java.lang.String recoveredValue275 = "SFJ6Sy{,";
                           java.lang.String recoveredValue276 = com.spire.presentation.packages.spreqm.spr_u2156__u201C_((java.lang.String)(recoveredValue275));
                           java.lang.StringBuilder recoveredValue277 = ((java.lang.StringBuilder)(recoveredValue274)).insert((int)(0), (java.lang.String)(recoveredValue276));
                           java.lang.StringBuilder recoveredValue278 = ((java.lang.StringBuilder)(recoveredValue277)).append((java.lang.Object)(arg0));
                           java.lang.String recoveredValue279 = ((java.lang.StringBuilder)(recoveredValue278)).toString();
                           java.lang.String recoveredValue280 = recoveredValue279;
                           java.lang.String recoveredValue281 = (java.lang.String)(recoveredValue280);
                           java.lang.String recoveredValue297;
                           java.lang.Object recoveredValue298;
                           java.lang.String recoveredValue299;
                           java.lang.Object recoveredValue300;
                           tryExitrecoveredValue282: {
                     tryExitrecoveredValue283: {
                     try {
                              java.lang.Object recoveredValue284 = ((javax.print.Doc)(arg0)).getPrintData();
                              java.lang.Object recoveredValue285 = recoveredValue284;
                              boolean recoveredValue286 = ((java.lang.Object)(recoveredValue284) instanceof java.net.URL);
                              if ((recoveredValue286 ? 1 : 0) == 0) {
                                 recoveredValue299 = (java.lang.String)(recoveredValue280);
                     recoveredValue300 = (java.lang.Object)(recoveredValue285);
                                 break tryExitrecoveredValue283;
                              } else {
                                 java.lang.Object recoveredValue288 = ((javax.print.Doc)(arg0)).getPrintData();
                                 java.net.URL recoveredValue289 = (java.net.URL)((java.lang.Object)(recoveredValue288));
                                 java.net.URL recoveredValue290 = (java.net.URL)((java.lang.Object)(recoveredValue289));
                                 java.lang.String recoveredValue291 = ((java.net.URL)(recoveredValue290)).toString();
                                 java.lang.String recoveredValue292 = recoveredValue291;
                                 recoveredValue281 = (java.lang.String)(recoveredValue292);
                                 recoveredValue297 = (java.lang.String)(recoveredValue292);
                     recoveredValue298 = (java.lang.Object)(recoveredValue285);
                                 break tryExitrecoveredValue282;
                              }
                           } catch (java.io.IOException recoveredValue294) {
                              java.lang.String recoveredValue295 = recoveredValue281;
                              recoveredValue299 = (java.lang.String)(recoveredValue295);
                     recoveredValue300 = (java.lang.Object)(recoveredValue294);
                              break tryExitrecoveredValue283;
                           }
                           }
                           javax.print.attribute.standard.JobName recoveredValue302 = new javax.print.attribute.standard.JobName((java.lang.String)(recoveredValue299), (java.util.Locale)(null));
                           javax.print.attribute.standard.JobName recoveredValue303 = recoveredValue302;
                           javax.print.attribute.PrintJobAttributeSet recoveredValue304 = ((com.spire.presentation.packages.sprhufa)(this)).spr_u00AE_;
                           boolean recoveredValue305 = ((javax.print.attribute.PrintJobAttributeSet)(recoveredValue304)).add((javax.print.attribute.Attribute)(recoveredValue303));
                           
                           break joinrecoveredValue229;
                     
                           }
                           javax.print.attribute.standard.JobName recoveredValue308 = new javax.print.attribute.standard.JobName((java.lang.String)(recoveredValue297), (java.util.Locale)(null));
                           javax.print.attribute.standard.JobName recoveredValue309 = recoveredValue308;
                           javax.print.attribute.PrintJobAttributeSet recoveredValue310 = ((com.spire.presentation.packages.sprhufa)(this)).spr_u00AE_;
                           boolean recoveredValue311 = ((javax.print.attribute.PrintJobAttributeSet)(recoveredValue310)).add((javax.print.attribute.Attribute)(recoveredValue309));
                           
                           break joinrecoveredValue229;
                        } else {
                           java.lang.Class recoveredValue313 = javax.print.attribute.standard.DocumentName.class;
                           javax.print.attribute.Attribute recoveredValue314 = ((javax.print.attribute.DocAttributeSet)(recoveredValue5)).get((java.lang.Class)(recoveredValue313));
                           javax.print.attribute.standard.DocumentName recoveredValue315 = (javax.print.attribute.standard.DocumentName)((java.lang.Object)(recoveredValue314));
                           javax.print.attribute.standard.DocumentName recoveredValue316 = recoveredValue315;
                           javax.print.attribute.standard.JobName recoveredValue320 = new javax.print.attribute.standard.JobName((java.lang.String)((((javax.print.attribute.standard.DocumentName)(recoveredValue316)).getValue())), (java.util.Locale)((((javax.print.attribute.standard.DocumentName)(recoveredValue316)).getLocale())));
                           javax.print.attribute.standard.JobName recoveredValue321 = recoveredValue320;
                           javax.print.attribute.PrintJobAttributeSet recoveredValue322 = ((com.spire.presentation.packages.sprhufa)(this)).spr_u00AE_;
                           boolean recoveredValue323 = ((javax.print.attribute.PrintJobAttributeSet)(recoveredValue322)).add((javax.print.attribute.Attribute)(recoveredValue321));
                           
                           break joinrecoveredValue229;
                        }
                     }
                  }
                  }
                  javax.print.attribute.PrintJobAttributeSet recoveredValue325 = ((com.spire.presentation.packages.sprhufa)(this)).spr_u00AE_;
                  javax.print.attribute.PrintJobAttributeSet recoveredValue326 = javax.print.attribute.AttributeSetUtilities.unmodifiableView((javax.print.attribute.PrintJobAttributeSet)(recoveredValue325));
                  ((com.spire.presentation.packages.sprhufa)(this)).spr_u00AE_ = recoveredValue326;
                  return;
               } else {
                  javax.print.attribute.Attribute recoveredValue327 = recoveredValue164[recoveredValue166];
                  boolean recoveredValue328 = ((java.lang.Object)(recoveredValue327) instanceof javax.print.attribute.PrintRequestAttribute);
                  joinrecoveredValue329: {
            if ((recoveredValue328 ? 1 : 0) == 0) {
                     
                     break joinrecoveredValue329;
                  } else {
                     javax.print.attribute.PrintRequestAttributeSet recoveredValue331 = ((com.spire.presentation.packages.sprhufa)(this)).spr_u2019_;
                     javax.print.attribute.Attribute recoveredValue332 = recoveredValue164[recoveredValue166];
                     boolean recoveredValue333 = ((javax.print.attribute.PrintRequestAttributeSet)(recoveredValue331)).add((javax.print.attribute.Attribute)(recoveredValue332));
                     
                     break joinrecoveredValue329;
                  }
                  }
                  javax.print.attribute.Attribute recoveredValue335 = recoveredValue164[recoveredValue166];
                  boolean recoveredValue336 = ((java.lang.Object)(recoveredValue335) instanceof javax.print.attribute.PrintJobAttribute);
                  joinrecoveredValue337: {
            if ((recoveredValue336 ? 1 : 0) == 0) {
                     
                     break joinrecoveredValue337;
                  } else {
                     javax.print.attribute.PrintJobAttributeSet recoveredValue339 = ((com.spire.presentation.packages.sprhufa)(this)).spr_u00AE_;
                     javax.print.attribute.Attribute recoveredValue340 = recoveredValue164[recoveredValue166];
                     boolean recoveredValue341 = ((javax.print.attribute.PrintJobAttributeSet)(recoveredValue339)).add((javax.print.attribute.Attribute)(recoveredValue340));
                     
                     break joinrecoveredValue337;
                  }
                  }
                  int recoveredValue343 = recoveredValue166 + (1);
                  int recoveredValue344 = (int)(recoveredValue343);
                  int recoveredValue345 = (int)(recoveredValue343);
                  recoveredValue166 = recoveredValue344;
                  recoveredValue167 = recoveredValue345;
                  continue looprecoveredValue168;
               }
            }
         }
      } else {
         javax.print.attribute.PrintRequestAttributeSet recoveredValue346 = ((com.spire.presentation.packages.sprhufa)(this)).spr_u2019_;
         boolean recoveredValue347 = ((javax.print.attribute.PrintRequestAttributeSet)(recoveredValue346)).addAll((javax.print.attribute.AttributeSet)(arg1));
         javax.print.attribute.Attribute[] recoveredValue348 = ((javax.print.attribute.PrintRequestAttributeSet)(arg1)).toArray();
         javax.print.attribute.Attribute[] recoveredValue349 = recoveredValue348;
         int recoveredValue350 = 0;
         int recoveredValue351 = (int)(recoveredValue350);
         int recoveredValue352 = (int)(recoveredValue350);
         looprecoveredValue353: while (true) {
            int recoveredValue354 = recoveredValue349.length;
            if (recoveredValue352 >= recoveredValue354) {
               javax.print.attribute.DocAttributeSet recoveredValue355 = ((javax.print.Doc)(arg0)).getAttributes();
               javax.print.attribute.DocAttributeSet recoveredValue356 = recoveredValue355;
               if (recoveredValue355 == null) {
                  java.lang.String recoveredValue357 = "";
                  java.lang.String recoveredValue358 = recoveredValue357;
                  java.lang.String recoveredValue359 = (java.lang.String)(recoveredValue358);
                  java.lang.String recoveredValue369;
                  java.lang.String recoveredValue370;
                  tryExitrecoveredValue360: {
            try {
                     java.lang.String recoveredValue361 = "n0~15-z.~";
                     java.lang.String recoveredValue362 = com.spire.presentation.packages.sprpdo.spr_u2156__u201C_((java.lang.String)(recoveredValue361));
                     java.lang.String recoveredValue363 = java.lang.System.getProperty((java.lang.String)(recoveredValue362));
                     java.lang.String recoveredValue364 = recoveredValue363;
                     recoveredValue359 = (java.lang.String)(recoveredValue364);
                     recoveredValue369 = (java.lang.String)(recoveredValue364);
            recoveredValue370 = (java.lang.String)(recoveredValue364);
                     break tryExitrecoveredValue360;
                  } catch (java.lang.SecurityException recoveredValue366) {
                     java.lang.String recoveredValue367 = recoveredValue359;
                     recoveredValue369 = (java.lang.String)(recoveredValue367);
            recoveredValue370 = (java.lang.String)(recoveredValue367);
                     break tryExitrecoveredValue360;
                  }
                  }
                  joinrecoveredValue371: {
            if (recoveredValue370 == null) {
                     java.lang.Class recoveredValue372 = javax.print.attribute.standard.RequestingUserName.class;
                     javax.print.attribute.Attribute recoveredValue373 = ((javax.print.attribute.PrintRequestAttributeSet)(arg1)).get((java.lang.Class)(recoveredValue372));
                     javax.print.attribute.standard.RequestingUserName recoveredValue374 = (javax.print.attribute.standard.RequestingUserName)((java.lang.Object)(recoveredValue373));
                     javax.print.attribute.standard.RequestingUserName recoveredValue375 = recoveredValue374;
                     if (recoveredValue374 == null) {
                        javax.print.attribute.PrintJobAttributeSet recoveredValue376 = ((com.spire.presentation.packages.sprhufa)(this)).spr_u00AE_;
                        javax.print.attribute.standard.JobOriginatingUserName recoveredValue379 = new javax.print.attribute.standard.JobOriginatingUserName((java.lang.String)(("")), (java.util.Locale)(null));
                        boolean recoveredValue380 = ((javax.print.attribute.PrintJobAttributeSet)(recoveredValue376)).add((javax.print.attribute.Attribute)(recoveredValue379));
                        
                        break joinrecoveredValue371;
                     } else {
                        javax.print.attribute.PrintJobAttributeSet recoveredValue382 = ((com.spire.presentation.packages.sprhufa)(this)).spr_u00AE_;
                        javax.print.attribute.standard.JobOriginatingUserName recoveredValue386 = new javax.print.attribute.standard.JobOriginatingUserName((java.lang.String)((((javax.print.attribute.standard.RequestingUserName)(recoveredValue375)).getValue())), (java.util.Locale)((((javax.print.attribute.standard.RequestingUserName)(recoveredValue375)).getLocale())));
                        boolean recoveredValue387 = ((javax.print.attribute.PrintJobAttributeSet)(recoveredValue382)).add((javax.print.attribute.Attribute)(recoveredValue386));
                        
                        break joinrecoveredValue371;
                     }
                  } else {
                     java.lang.String recoveredValue389 = "";
                     boolean recoveredValue390 = ((java.lang.String)(recoveredValue369)).equals((java.lang.Object)(recoveredValue389));
                     if ((recoveredValue390 ? 1 : 0) == 0) {
                        javax.print.attribute.PrintJobAttributeSet recoveredValue391 = ((com.spire.presentation.packages.sprhufa)(this)).spr_u00AE_;
                        javax.print.attribute.standard.JobOriginatingUserName recoveredValue393 = new javax.print.attribute.standard.JobOriginatingUserName((java.lang.String)(recoveredValue369), (java.util.Locale)(null));
                        boolean recoveredValue394 = ((javax.print.attribute.PrintJobAttributeSet)(recoveredValue391)).add((javax.print.attribute.Attribute)(recoveredValue393));
                        
                        break joinrecoveredValue371;
                     } else {
                        java.lang.Class recoveredValue396 = javax.print.attribute.standard.RequestingUserName.class;
                        javax.print.attribute.Attribute recoveredValue397 = ((javax.print.attribute.PrintRequestAttributeSet)(arg1)).get((java.lang.Class)(recoveredValue396));
                        javax.print.attribute.standard.RequestingUserName recoveredValue398 = (javax.print.attribute.standard.RequestingUserName)((java.lang.Object)(recoveredValue397));
                        javax.print.attribute.standard.RequestingUserName recoveredValue399 = recoveredValue398;
                        if (recoveredValue398 == null) {
                           javax.print.attribute.PrintJobAttributeSet recoveredValue400 = ((com.spire.presentation.packages.sprhufa)(this)).spr_u00AE_;
                           javax.print.attribute.standard.JobOriginatingUserName recoveredValue403 = new javax.print.attribute.standard.JobOriginatingUserName((java.lang.String)(("")), (java.util.Locale)(null));
                           boolean recoveredValue404 = ((javax.print.attribute.PrintJobAttributeSet)(recoveredValue400)).add((javax.print.attribute.Attribute)(recoveredValue403));
                           
                           break joinrecoveredValue371;
                        } else {
                           javax.print.attribute.PrintJobAttributeSet recoveredValue406 = ((com.spire.presentation.packages.sprhufa)(this)).spr_u00AE_;
                           javax.print.attribute.standard.JobOriginatingUserName recoveredValue410 = new javax.print.attribute.standard.JobOriginatingUserName((java.lang.String)((((javax.print.attribute.standard.RequestingUserName)(recoveredValue399)).getValue())), (java.util.Locale)((((javax.print.attribute.standard.RequestingUserName)(recoveredValue399)).getLocale())));
                           boolean recoveredValue411 = ((javax.print.attribute.PrintJobAttributeSet)(recoveredValue406)).add((javax.print.attribute.Attribute)(recoveredValue410));
                           
                           break joinrecoveredValue371;
                        }
                     }
                  }
                  }
                  javax.print.attribute.PrintJobAttributeSet recoveredValue413 = ((com.spire.presentation.packages.sprhufa)(this)).spr_u00AE_;
                  java.lang.Class recoveredValue414 = javax.print.attribute.standard.JobName.class;
                  javax.print.attribute.Attribute recoveredValue415 = ((javax.print.attribute.PrintJobAttributeSet)(recoveredValue413)).get((java.lang.Class)(recoveredValue414));
                  joinrecoveredValue416: {
            if (recoveredValue415 != null) {
                     
                     break joinrecoveredValue416;
                  } else {
                     if (recoveredValue356 == null) {
                        java.lang.StringBuilder recoveredValue419 = new java.lang.StringBuilder();
                        java.lang.String recoveredValue420 = "SFJ6Sy{,";
                        java.lang.String recoveredValue421 = com.spire.presentation.packages.spreqm.spr_u2156__u201C_((java.lang.String)(recoveredValue420));
                        java.lang.StringBuilder recoveredValue422 = ((java.lang.StringBuilder)(recoveredValue419)).insert((int)(0), (java.lang.String)(recoveredValue421));
                        java.lang.StringBuilder recoveredValue423 = ((java.lang.StringBuilder)(recoveredValue422)).append((java.lang.Object)(arg0));
                        java.lang.String recoveredValue424 = ((java.lang.StringBuilder)(recoveredValue423)).toString();
                        java.lang.String recoveredValue425 = recoveredValue424;
                        java.lang.String recoveredValue426 = (java.lang.String)(recoveredValue425);
                        java.lang.String recoveredValue442;
                        java.lang.Object recoveredValue443;
                        java.lang.String recoveredValue444;
                        java.lang.Object recoveredValue445;
                        tryExitrecoveredValue427: {
                  tryExitrecoveredValue428: {
                  try {
                           java.lang.Object recoveredValue429 = ((javax.print.Doc)(arg0)).getPrintData();
                           java.lang.Object recoveredValue430 = recoveredValue429;
                           boolean recoveredValue431 = ((java.lang.Object)(recoveredValue429) instanceof java.net.URL);
                           if ((recoveredValue431 ? 1 : 0) == 0) {
                              recoveredValue444 = (java.lang.String)(recoveredValue425);
                  recoveredValue445 = (java.lang.Object)(recoveredValue430);
                              break tryExitrecoveredValue428;
                           } else {
                              java.lang.Object recoveredValue433 = ((javax.print.Doc)(arg0)).getPrintData();
                              java.net.URL recoveredValue434 = (java.net.URL)((java.lang.Object)(recoveredValue433));
                              java.net.URL recoveredValue435 = (java.net.URL)((java.lang.Object)(recoveredValue434));
                              java.lang.String recoveredValue436 = ((java.net.URL)(recoveredValue435)).toString();
                              java.lang.String recoveredValue437 = recoveredValue436;
                              recoveredValue426 = (java.lang.String)(recoveredValue437);
                              recoveredValue442 = (java.lang.String)(recoveredValue437);
                  recoveredValue443 = (java.lang.Object)(recoveredValue430);
                              break tryExitrecoveredValue427;
                           }
                        } catch (java.io.IOException recoveredValue439) {
                           java.lang.String recoveredValue440 = recoveredValue426;
                           recoveredValue444 = (java.lang.String)(recoveredValue440);
                  recoveredValue445 = (java.lang.Object)(recoveredValue439);
                           break tryExitrecoveredValue428;
                        }
                        }
                        javax.print.attribute.standard.JobName recoveredValue447 = new javax.print.attribute.standard.JobName((java.lang.String)(recoveredValue444), (java.util.Locale)(null));
                        javax.print.attribute.standard.JobName recoveredValue448 = recoveredValue447;
                        javax.print.attribute.PrintJobAttributeSet recoveredValue449 = ((com.spire.presentation.packages.sprhufa)(this)).spr_u00AE_;
                        boolean recoveredValue450 = ((javax.print.attribute.PrintJobAttributeSet)(recoveredValue449)).add((javax.print.attribute.Attribute)(recoveredValue448));
                        
                        break joinrecoveredValue416;
                  
                        }
                        javax.print.attribute.standard.JobName recoveredValue453 = new javax.print.attribute.standard.JobName((java.lang.String)(recoveredValue442), (java.util.Locale)(null));
                        javax.print.attribute.standard.JobName recoveredValue454 = recoveredValue453;
                        javax.print.attribute.PrintJobAttributeSet recoveredValue455 = ((com.spire.presentation.packages.sprhufa)(this)).spr_u00AE_;
                        boolean recoveredValue456 = ((javax.print.attribute.PrintJobAttributeSet)(recoveredValue455)).add((javax.print.attribute.Attribute)(recoveredValue454));
                        
                        break joinrecoveredValue416;
                     } else {
                        java.lang.Class recoveredValue458 = javax.print.attribute.standard.DocumentName.class;
                        javax.print.attribute.Attribute recoveredValue459 = ((javax.print.attribute.DocAttributeSet)(recoveredValue356)).get((java.lang.Class)(recoveredValue458));
                        if (recoveredValue459 == null) {
                           java.lang.StringBuilder recoveredValue461 = new java.lang.StringBuilder();
                           java.lang.String recoveredValue462 = "SFJ6Sy{,";
                           java.lang.String recoveredValue463 = com.spire.presentation.packages.spreqm.spr_u2156__u201C_((java.lang.String)(recoveredValue462));
                           java.lang.StringBuilder recoveredValue464 = ((java.lang.StringBuilder)(recoveredValue461)).insert((int)(0), (java.lang.String)(recoveredValue463));
                           java.lang.StringBuilder recoveredValue465 = ((java.lang.StringBuilder)(recoveredValue464)).append((java.lang.Object)(arg0));
                           java.lang.String recoveredValue466 = ((java.lang.StringBuilder)(recoveredValue465)).toString();
                           java.lang.String recoveredValue467 = recoveredValue466;
                           java.lang.String recoveredValue468 = (java.lang.String)(recoveredValue467);
                           java.lang.String recoveredValue484;
                           java.lang.Object recoveredValue485;
                           java.lang.String recoveredValue486;
                           java.lang.Object recoveredValue487;
                           tryExitrecoveredValue469: {
                     tryExitrecoveredValue470: {
                     try {
                              java.lang.Object recoveredValue471 = ((javax.print.Doc)(arg0)).getPrintData();
                              java.lang.Object recoveredValue472 = recoveredValue471;
                              boolean recoveredValue473 = ((java.lang.Object)(recoveredValue471) instanceof java.net.URL);
                              if ((recoveredValue473 ? 1 : 0) == 0) {
                                 recoveredValue486 = (java.lang.String)(recoveredValue467);
                     recoveredValue487 = (java.lang.Object)(recoveredValue472);
                                 break tryExitrecoveredValue470;
                              } else {
                                 java.lang.Object recoveredValue475 = ((javax.print.Doc)(arg0)).getPrintData();
                                 java.net.URL recoveredValue476 = (java.net.URL)((java.lang.Object)(recoveredValue475));
                                 java.net.URL recoveredValue477 = (java.net.URL)((java.lang.Object)(recoveredValue476));
                                 java.lang.String recoveredValue478 = ((java.net.URL)(recoveredValue477)).toString();
                                 java.lang.String recoveredValue479 = recoveredValue478;
                                 recoveredValue468 = (java.lang.String)(recoveredValue479);
                                 recoveredValue484 = (java.lang.String)(recoveredValue479);
                     recoveredValue485 = (java.lang.Object)(recoveredValue472);
                                 break tryExitrecoveredValue469;
                              }
                           } catch (java.io.IOException recoveredValue481) {
                              java.lang.String recoveredValue482 = recoveredValue468;
                              recoveredValue486 = (java.lang.String)(recoveredValue482);
                     recoveredValue487 = (java.lang.Object)(recoveredValue481);
                              break tryExitrecoveredValue470;
                           }
                           }
                           javax.print.attribute.standard.JobName recoveredValue489 = new javax.print.attribute.standard.JobName((java.lang.String)(recoveredValue486), (java.util.Locale)(null));
                           javax.print.attribute.standard.JobName recoveredValue490 = recoveredValue489;
                           javax.print.attribute.PrintJobAttributeSet recoveredValue491 = ((com.spire.presentation.packages.sprhufa)(this)).spr_u00AE_;
                           boolean recoveredValue492 = ((javax.print.attribute.PrintJobAttributeSet)(recoveredValue491)).add((javax.print.attribute.Attribute)(recoveredValue490));
                           
                           break joinrecoveredValue416;
                     
                           }
                           javax.print.attribute.standard.JobName recoveredValue495 = new javax.print.attribute.standard.JobName((java.lang.String)(recoveredValue484), (java.util.Locale)(null));
                           javax.print.attribute.standard.JobName recoveredValue496 = recoveredValue495;
                           javax.print.attribute.PrintJobAttributeSet recoveredValue497 = ((com.spire.presentation.packages.sprhufa)(this)).spr_u00AE_;
                           boolean recoveredValue498 = ((javax.print.attribute.PrintJobAttributeSet)(recoveredValue497)).add((javax.print.attribute.Attribute)(recoveredValue496));
                           
                           break joinrecoveredValue416;
                        } else {
                           java.lang.Class recoveredValue500 = javax.print.attribute.standard.DocumentName.class;
                           javax.print.attribute.Attribute recoveredValue501 = ((javax.print.attribute.DocAttributeSet)(recoveredValue356)).get((java.lang.Class)(recoveredValue500));
                           javax.print.attribute.standard.DocumentName recoveredValue502 = (javax.print.attribute.standard.DocumentName)((java.lang.Object)(recoveredValue501));
                           javax.print.attribute.standard.DocumentName recoveredValue503 = recoveredValue502;
                           javax.print.attribute.standard.JobName recoveredValue507 = new javax.print.attribute.standard.JobName((java.lang.String)((((javax.print.attribute.standard.DocumentName)(recoveredValue503)).getValue())), (java.util.Locale)((((javax.print.attribute.standard.DocumentName)(recoveredValue503)).getLocale())));
                           javax.print.attribute.standard.JobName recoveredValue508 = recoveredValue507;
                           javax.print.attribute.PrintJobAttributeSet recoveredValue509 = ((com.spire.presentation.packages.sprhufa)(this)).spr_u00AE_;
                           boolean recoveredValue510 = ((javax.print.attribute.PrintJobAttributeSet)(recoveredValue509)).add((javax.print.attribute.Attribute)(recoveredValue508));
                           
                           break joinrecoveredValue416;
                        }
                     }
                  }
                  }
                  javax.print.attribute.PrintJobAttributeSet recoveredValue512 = ((com.spire.presentation.packages.sprhufa)(this)).spr_u00AE_;
                  javax.print.attribute.PrintJobAttributeSet recoveredValue513 = javax.print.attribute.AttributeSetUtilities.unmodifiableView((javax.print.attribute.PrintJobAttributeSet)(recoveredValue512));
                  ((com.spire.presentation.packages.sprhufa)(this)).spr_u00AE_ = recoveredValue513;
                  return;
               } else {
                  javax.print.attribute.Attribute[] recoveredValue514 = ((javax.print.attribute.DocAttributeSet)(recoveredValue356)).toArray();
                  javax.print.attribute.Attribute[] recoveredValue515 = recoveredValue514;
                  int recoveredValue516 = 0;
                  int recoveredValue517 = (int)(recoveredValue516);
                  int recoveredValue518 = (int)(0);
                  looprecoveredValue519: while (true) {
                     int recoveredValue520 = recoveredValue515.length;
                     if (recoveredValue518 >= recoveredValue520) {
                        java.lang.String recoveredValue521 = "";
                        java.lang.String recoveredValue522 = recoveredValue521;
                        java.lang.String recoveredValue523 = (java.lang.String)(recoveredValue522);
                        java.lang.String recoveredValue533;
                        java.lang.String recoveredValue534;
                        tryExitrecoveredValue524: {
                  try {
                           java.lang.String recoveredValue525 = "n0~15-z.~";
                           java.lang.String recoveredValue526 = com.spire.presentation.packages.sprpdo.spr_u2156__u201C_((java.lang.String)(recoveredValue525));
                           java.lang.String recoveredValue527 = java.lang.System.getProperty((java.lang.String)(recoveredValue526));
                           java.lang.String recoveredValue528 = recoveredValue527;
                           recoveredValue523 = (java.lang.String)(recoveredValue528);
                           recoveredValue533 = (java.lang.String)(recoveredValue528);
                  recoveredValue534 = (java.lang.String)(recoveredValue528);
                           break tryExitrecoveredValue524;
                        } catch (java.lang.SecurityException recoveredValue530) {
                           java.lang.String recoveredValue531 = recoveredValue523;
                           recoveredValue533 = (java.lang.String)(recoveredValue531);
                  recoveredValue534 = (java.lang.String)(recoveredValue531);
                           break tryExitrecoveredValue524;
                        }
                        }
                        joinrecoveredValue535: {
                  if (recoveredValue534 == null) {
                           java.lang.Class recoveredValue536 = javax.print.attribute.standard.RequestingUserName.class;
                           javax.print.attribute.Attribute recoveredValue537 = ((javax.print.attribute.PrintRequestAttributeSet)(arg1)).get((java.lang.Class)(recoveredValue536));
                           javax.print.attribute.standard.RequestingUserName recoveredValue538 = (javax.print.attribute.standard.RequestingUserName)((java.lang.Object)(recoveredValue537));
                           javax.print.attribute.standard.RequestingUserName recoveredValue539 = recoveredValue538;
                           if (recoveredValue538 == null) {
                              javax.print.attribute.PrintJobAttributeSet recoveredValue540 = ((com.spire.presentation.packages.sprhufa)(this)).spr_u00AE_;
                              javax.print.attribute.standard.JobOriginatingUserName recoveredValue543 = new javax.print.attribute.standard.JobOriginatingUserName((java.lang.String)(("")), (java.util.Locale)(null));
                              boolean recoveredValue544 = ((javax.print.attribute.PrintJobAttributeSet)(recoveredValue540)).add((javax.print.attribute.Attribute)(recoveredValue543));
                              
                              break joinrecoveredValue535;
                           } else {
                              javax.print.attribute.PrintJobAttributeSet recoveredValue546 = ((com.spire.presentation.packages.sprhufa)(this)).spr_u00AE_;
                              javax.print.attribute.standard.JobOriginatingUserName recoveredValue550 = new javax.print.attribute.standard.JobOriginatingUserName((java.lang.String)((((javax.print.attribute.standard.RequestingUserName)(recoveredValue539)).getValue())), (java.util.Locale)((((javax.print.attribute.standard.RequestingUserName)(recoveredValue539)).getLocale())));
                              boolean recoveredValue551 = ((javax.print.attribute.PrintJobAttributeSet)(recoveredValue546)).add((javax.print.attribute.Attribute)(recoveredValue550));
                              
                              break joinrecoveredValue535;
                           }
                        } else {
                           java.lang.String recoveredValue553 = "";
                           boolean recoveredValue554 = ((java.lang.String)(recoveredValue533)).equals((java.lang.Object)(recoveredValue553));
                           if ((recoveredValue554 ? 1 : 0) == 0) {
                              javax.print.attribute.PrintJobAttributeSet recoveredValue555 = ((com.spire.presentation.packages.sprhufa)(this)).spr_u00AE_;
                              javax.print.attribute.standard.JobOriginatingUserName recoveredValue557 = new javax.print.attribute.standard.JobOriginatingUserName((java.lang.String)(recoveredValue533), (java.util.Locale)(null));
                              boolean recoveredValue558 = ((javax.print.attribute.PrintJobAttributeSet)(recoveredValue555)).add((javax.print.attribute.Attribute)(recoveredValue557));
                              
                              break joinrecoveredValue535;
                           } else {
                              java.lang.Class recoveredValue560 = javax.print.attribute.standard.RequestingUserName.class;
                              javax.print.attribute.Attribute recoveredValue561 = ((javax.print.attribute.PrintRequestAttributeSet)(arg1)).get((java.lang.Class)(recoveredValue560));
                              javax.print.attribute.standard.RequestingUserName recoveredValue562 = (javax.print.attribute.standard.RequestingUserName)((java.lang.Object)(recoveredValue561));
                              javax.print.attribute.standard.RequestingUserName recoveredValue563 = recoveredValue562;
                              if (recoveredValue562 == null) {
                                 javax.print.attribute.PrintJobAttributeSet recoveredValue564 = ((com.spire.presentation.packages.sprhufa)(this)).spr_u00AE_;
                                 javax.print.attribute.standard.JobOriginatingUserName recoveredValue567 = new javax.print.attribute.standard.JobOriginatingUserName((java.lang.String)(("")), (java.util.Locale)(null));
                                 boolean recoveredValue568 = ((javax.print.attribute.PrintJobAttributeSet)(recoveredValue564)).add((javax.print.attribute.Attribute)(recoveredValue567));
                                 
                                 break joinrecoveredValue535;
                              } else {
                                 javax.print.attribute.PrintJobAttributeSet recoveredValue570 = ((com.spire.presentation.packages.sprhufa)(this)).spr_u00AE_;
                                 javax.print.attribute.standard.JobOriginatingUserName recoveredValue574 = new javax.print.attribute.standard.JobOriginatingUserName((java.lang.String)((((javax.print.attribute.standard.RequestingUserName)(recoveredValue563)).getValue())), (java.util.Locale)((((javax.print.attribute.standard.RequestingUserName)(recoveredValue563)).getLocale())));
                                 boolean recoveredValue575 = ((javax.print.attribute.PrintJobAttributeSet)(recoveredValue570)).add((javax.print.attribute.Attribute)(recoveredValue574));
                                 
                                 break joinrecoveredValue535;
                              }
                           }
                        }
                        }
                        javax.print.attribute.PrintJobAttributeSet recoveredValue577 = ((com.spire.presentation.packages.sprhufa)(this)).spr_u00AE_;
                        java.lang.Class recoveredValue578 = javax.print.attribute.standard.JobName.class;
                        javax.print.attribute.Attribute recoveredValue579 = ((javax.print.attribute.PrintJobAttributeSet)(recoveredValue577)).get((java.lang.Class)(recoveredValue578));
                        joinrecoveredValue580: {
                  if (recoveredValue579 != null) {
                           
                           break joinrecoveredValue580;
                        } else {
                           if (recoveredValue356 == null) {
                              java.lang.StringBuilder recoveredValue583 = new java.lang.StringBuilder();
                              java.lang.String recoveredValue584 = "SFJ6Sy{,";
                              java.lang.String recoveredValue585 = com.spire.presentation.packages.spreqm.spr_u2156__u201C_((java.lang.String)(recoveredValue584));
                              java.lang.StringBuilder recoveredValue586 = ((java.lang.StringBuilder)(recoveredValue583)).insert((int)(0), (java.lang.String)(recoveredValue585));
                              java.lang.StringBuilder recoveredValue587 = ((java.lang.StringBuilder)(recoveredValue586)).append((java.lang.Object)(arg0));
                              java.lang.String recoveredValue588 = ((java.lang.StringBuilder)(recoveredValue587)).toString();
                              java.lang.String recoveredValue589 = recoveredValue588;
                              java.lang.String recoveredValue590 = (java.lang.String)(recoveredValue589);
                              java.lang.String recoveredValue606;
                              java.lang.Object recoveredValue607;
                              java.lang.String recoveredValue608;
                              java.lang.Object recoveredValue609;
                              tryExitrecoveredValue591: {
                        tryExitrecoveredValue592: {
                        try {
                                 java.lang.Object recoveredValue593 = ((javax.print.Doc)(arg0)).getPrintData();
                                 java.lang.Object recoveredValue594 = recoveredValue593;
                                 boolean recoveredValue595 = ((java.lang.Object)(recoveredValue593) instanceof java.net.URL);
                                 if ((recoveredValue595 ? 1 : 0) == 0) {
                                    recoveredValue608 = (java.lang.String)(recoveredValue589);
                        recoveredValue609 = (java.lang.Object)(recoveredValue594);
                                    break tryExitrecoveredValue592;
                                 } else {
                                    java.lang.Object recoveredValue597 = ((javax.print.Doc)(arg0)).getPrintData();
                                    java.net.URL recoveredValue598 = (java.net.URL)((java.lang.Object)(recoveredValue597));
                                    java.net.URL recoveredValue599 = (java.net.URL)((java.lang.Object)(recoveredValue598));
                                    java.lang.String recoveredValue600 = ((java.net.URL)(recoveredValue599)).toString();
                                    java.lang.String recoveredValue601 = recoveredValue600;
                                    recoveredValue590 = (java.lang.String)(recoveredValue601);
                                    recoveredValue606 = (java.lang.String)(recoveredValue601);
                        recoveredValue607 = (java.lang.Object)(recoveredValue594);
                                    break tryExitrecoveredValue591;
                                 }
                              } catch (java.io.IOException recoveredValue603) {
                                 java.lang.String recoveredValue604 = recoveredValue590;
                                 recoveredValue608 = (java.lang.String)(recoveredValue604);
                        recoveredValue609 = (java.lang.Object)(recoveredValue603);
                                 break tryExitrecoveredValue592;
                              }
                              }
                              javax.print.attribute.standard.JobName recoveredValue611 = new javax.print.attribute.standard.JobName((java.lang.String)(recoveredValue608), (java.util.Locale)(null));
                              javax.print.attribute.standard.JobName recoveredValue612 = recoveredValue611;
                              javax.print.attribute.PrintJobAttributeSet recoveredValue613 = ((com.spire.presentation.packages.sprhufa)(this)).spr_u00AE_;
                              boolean recoveredValue614 = ((javax.print.attribute.PrintJobAttributeSet)(recoveredValue613)).add((javax.print.attribute.Attribute)(recoveredValue612));
                              
                              break joinrecoveredValue580;
                        
                              }
                              javax.print.attribute.standard.JobName recoveredValue617 = new javax.print.attribute.standard.JobName((java.lang.String)(recoveredValue606), (java.util.Locale)(null));
                              javax.print.attribute.standard.JobName recoveredValue618 = recoveredValue617;
                              javax.print.attribute.PrintJobAttributeSet recoveredValue619 = ((com.spire.presentation.packages.sprhufa)(this)).spr_u00AE_;
                              boolean recoveredValue620 = ((javax.print.attribute.PrintJobAttributeSet)(recoveredValue619)).add((javax.print.attribute.Attribute)(recoveredValue618));
                              
                              break joinrecoveredValue580;
                           } else {
                              java.lang.Class recoveredValue622 = javax.print.attribute.standard.DocumentName.class;
                              javax.print.attribute.Attribute recoveredValue623 = ((javax.print.attribute.DocAttributeSet)(recoveredValue356)).get((java.lang.Class)(recoveredValue622));
                              if (recoveredValue623 == null) {
                                 java.lang.StringBuilder recoveredValue625 = new java.lang.StringBuilder();
                                 java.lang.String recoveredValue626 = "SFJ6Sy{,";
                                 java.lang.String recoveredValue627 = com.spire.presentation.packages.spreqm.spr_u2156__u201C_((java.lang.String)(recoveredValue626));
                                 java.lang.StringBuilder recoveredValue628 = ((java.lang.StringBuilder)(recoveredValue625)).insert((int)(0), (java.lang.String)(recoveredValue627));
                                 java.lang.StringBuilder recoveredValue629 = ((java.lang.StringBuilder)(recoveredValue628)).append((java.lang.Object)(arg0));
                                 java.lang.String recoveredValue630 = ((java.lang.StringBuilder)(recoveredValue629)).toString();
                                 java.lang.String recoveredValue631 = recoveredValue630;
                                 java.lang.String recoveredValue632 = (java.lang.String)(recoveredValue631);
                                 java.lang.String recoveredValue648;
                                 java.lang.Object recoveredValue649;
                                 java.lang.String recoveredValue650;
                                 java.lang.Object recoveredValue651;
                                 tryExitrecoveredValue633: {
                           tryExitrecoveredValue634: {
                           try {
                                    java.lang.Object recoveredValue635 = ((javax.print.Doc)(arg0)).getPrintData();
                                    java.lang.Object recoveredValue636 = recoveredValue635;
                                    boolean recoveredValue637 = ((java.lang.Object)(recoveredValue635) instanceof java.net.URL);
                                    if ((recoveredValue637 ? 1 : 0) == 0) {
                                       recoveredValue650 = (java.lang.String)(recoveredValue631);
                           recoveredValue651 = (java.lang.Object)(recoveredValue636);
                                       break tryExitrecoveredValue634;
                                    } else {
                                       java.lang.Object recoveredValue639 = ((javax.print.Doc)(arg0)).getPrintData();
                                       java.net.URL recoveredValue640 = (java.net.URL)((java.lang.Object)(recoveredValue639));
                                       java.net.URL recoveredValue641 = (java.net.URL)((java.lang.Object)(recoveredValue640));
                                       java.lang.String recoveredValue642 = ((java.net.URL)(recoveredValue641)).toString();
                                       java.lang.String recoveredValue643 = recoveredValue642;
                                       recoveredValue632 = (java.lang.String)(recoveredValue643);
                                       recoveredValue648 = (java.lang.String)(recoveredValue643);
                           recoveredValue649 = (java.lang.Object)(recoveredValue636);
                                       break tryExitrecoveredValue633;
                                    }
                                 } catch (java.io.IOException recoveredValue645) {
                                    java.lang.String recoveredValue646 = recoveredValue632;
                                    recoveredValue650 = (java.lang.String)(recoveredValue646);
                           recoveredValue651 = (java.lang.Object)(recoveredValue645);
                                    break tryExitrecoveredValue634;
                                 }
                                 }
                                 javax.print.attribute.standard.JobName recoveredValue653 = new javax.print.attribute.standard.JobName((java.lang.String)(recoveredValue650), (java.util.Locale)(null));
                                 javax.print.attribute.standard.JobName recoveredValue654 = recoveredValue653;
                                 javax.print.attribute.PrintJobAttributeSet recoveredValue655 = ((com.spire.presentation.packages.sprhufa)(this)).spr_u00AE_;
                                 boolean recoveredValue656 = ((javax.print.attribute.PrintJobAttributeSet)(recoveredValue655)).add((javax.print.attribute.Attribute)(recoveredValue654));
                                 
                                 break joinrecoveredValue580;
                           
                                 }
                                 javax.print.attribute.standard.JobName recoveredValue659 = new javax.print.attribute.standard.JobName((java.lang.String)(recoveredValue648), (java.util.Locale)(null));
                                 javax.print.attribute.standard.JobName recoveredValue660 = recoveredValue659;
                                 javax.print.attribute.PrintJobAttributeSet recoveredValue661 = ((com.spire.presentation.packages.sprhufa)(this)).spr_u00AE_;
                                 boolean recoveredValue662 = ((javax.print.attribute.PrintJobAttributeSet)(recoveredValue661)).add((javax.print.attribute.Attribute)(recoveredValue660));
                                 
                                 break joinrecoveredValue580;
                              } else {
                                 java.lang.Class recoveredValue664 = javax.print.attribute.standard.DocumentName.class;
                                 javax.print.attribute.Attribute recoveredValue665 = ((javax.print.attribute.DocAttributeSet)(recoveredValue356)).get((java.lang.Class)(recoveredValue664));
                                 javax.print.attribute.standard.DocumentName recoveredValue666 = (javax.print.attribute.standard.DocumentName)((java.lang.Object)(recoveredValue665));
                                 javax.print.attribute.standard.DocumentName recoveredValue667 = recoveredValue666;
                                 javax.print.attribute.standard.JobName recoveredValue671 = new javax.print.attribute.standard.JobName((java.lang.String)((((javax.print.attribute.standard.DocumentName)(recoveredValue667)).getValue())), (java.util.Locale)((((javax.print.attribute.standard.DocumentName)(recoveredValue667)).getLocale())));
                                 javax.print.attribute.standard.JobName recoveredValue672 = recoveredValue671;
                                 javax.print.attribute.PrintJobAttributeSet recoveredValue673 = ((com.spire.presentation.packages.sprhufa)(this)).spr_u00AE_;
                                 boolean recoveredValue674 = ((javax.print.attribute.PrintJobAttributeSet)(recoveredValue673)).add((javax.print.attribute.Attribute)(recoveredValue672));
                                 
                                 break joinrecoveredValue580;
                              }
                           }
                        }
                        }
                        javax.print.attribute.PrintJobAttributeSet recoveredValue676 = ((com.spire.presentation.packages.sprhufa)(this)).spr_u00AE_;
                        javax.print.attribute.PrintJobAttributeSet recoveredValue677 = javax.print.attribute.AttributeSetUtilities.unmodifiableView((javax.print.attribute.PrintJobAttributeSet)(recoveredValue676));
                        ((com.spire.presentation.packages.sprhufa)(this)).spr_u00AE_ = recoveredValue677;
                        return;
                     } else {
                        javax.print.attribute.Attribute recoveredValue678 = recoveredValue515[recoveredValue517];
                        boolean recoveredValue679 = ((java.lang.Object)(recoveredValue678) instanceof javax.print.attribute.PrintRequestAttribute);
                        joinrecoveredValue680: {
                  if ((recoveredValue679 ? 1 : 0) == 0) {
                           
                           break joinrecoveredValue680;
                        } else {
                           javax.print.attribute.PrintRequestAttributeSet recoveredValue682 = ((com.spire.presentation.packages.sprhufa)(this)).spr_u2019_;
                           javax.print.attribute.Attribute recoveredValue683 = recoveredValue515[recoveredValue517];
                           boolean recoveredValue684 = ((javax.print.attribute.PrintRequestAttributeSet)(recoveredValue682)).add((javax.print.attribute.Attribute)(recoveredValue683));
                           
                           break joinrecoveredValue680;
                        }
                        }
                        javax.print.attribute.Attribute recoveredValue686 = recoveredValue515[recoveredValue517];
                        boolean recoveredValue687 = ((java.lang.Object)(recoveredValue686) instanceof javax.print.attribute.PrintJobAttribute);
                        joinrecoveredValue688: {
                  if ((recoveredValue687 ? 1 : 0) == 0) {
                           
                           break joinrecoveredValue688;
                        } else {
                           javax.print.attribute.PrintJobAttributeSet recoveredValue690 = ((com.spire.presentation.packages.sprhufa)(this)).spr_u00AE_;
                           javax.print.attribute.Attribute recoveredValue691 = recoveredValue515[recoveredValue517];
                           boolean recoveredValue692 = ((javax.print.attribute.PrintJobAttributeSet)(recoveredValue690)).add((javax.print.attribute.Attribute)(recoveredValue691));
                           
                           break joinrecoveredValue688;
                        }
                        }
                        int recoveredValue694 = recoveredValue517 + (1);
                        int recoveredValue695 = (int)(recoveredValue694);
                        int recoveredValue696 = (int)(recoveredValue694);
                        recoveredValue517 = recoveredValue695;
                        recoveredValue518 = recoveredValue696;
                        continue looprecoveredValue519;
                     }
                  }
               }
            } else {
               javax.print.attribute.Attribute recoveredValue697 = recoveredValue349[recoveredValue351];
               boolean recoveredValue698 = ((java.lang.Object)(recoveredValue697) instanceof javax.print.attribute.PrintJobAttribute);
               joinrecoveredValue699: {
         if ((recoveredValue698 ? 1 : 0) == 0) {
                  
                  break joinrecoveredValue699;
               } else {
                  javax.print.attribute.PrintJobAttributeSet recoveredValue701 = ((com.spire.presentation.packages.sprhufa)(this)).spr_u00AE_;
                  javax.print.attribute.Attribute recoveredValue702 = recoveredValue349[recoveredValue351];
                  boolean recoveredValue703 = ((javax.print.attribute.PrintJobAttributeSet)(recoveredValue701)).add((javax.print.attribute.Attribute)(recoveredValue702));
                  
                  break joinrecoveredValue699;
               }
               }
               int recoveredValue705 = recoveredValue351 + (1);
               int recoveredValue706 = (int)(recoveredValue705);
               int recoveredValue707 = (int)(recoveredValue705);
               recoveredValue351 = recoveredValue706;
               recoveredValue352 = recoveredValue707;
               continue looprecoveredValue353;
            }
         }
      }
   }
}
