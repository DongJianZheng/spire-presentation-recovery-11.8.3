package com.spire.presentation.packages;

import java.io.File;
import java.util.ArrayList;
import java.util.Locale;
import javax.print.DocFlavor;
import javax.print.attribute.Attribute;
import javax.print.attribute.AttributeSet;
import javax.print.attribute.HashPrintServiceAttributeSet;
import javax.print.attribute.PrintServiceAttribute;
import javax.print.attribute.PrintServiceAttributeSet;
import javax.print.attribute.standard.Chromaticity;
import javax.print.attribute.standard.ColorSupported;
import javax.print.attribute.standard.Copies;
import javax.print.attribute.standard.CopiesSupported;
import javax.print.attribute.standard.Destination;
import javax.print.attribute.standard.Fidelity;
import javax.print.attribute.standard.JobName;
import javax.print.attribute.standard.Media;
import javax.print.attribute.standard.MediaPrintableArea;
import javax.print.attribute.standard.MediaSize;
import javax.print.attribute.standard.MediaSizeName;
import javax.print.attribute.standard.OrientationRequested;
import javax.print.attribute.standard.PageRanges;
import javax.print.attribute.standard.PrinterIsAcceptingJobs;
import javax.print.attribute.standard.PrinterName;
import javax.print.attribute.standard.PrinterResolution;
import javax.print.attribute.standard.QueuedJobCount;
import javax.print.attribute.standard.RequestingUserName;
import javax.print.attribute.standard.SheetCollate;
import javax.print.attribute.standard.Sides;

public class sprqpfa extends sprtufa {
   public String spr_u201C_;
   public static final Attribute[] spr_u2018_;
   public static String spr_u2020_ = "TestPrinter";
   public static final Class<?>[] spr_u2026_;
   public String spr_u203C_;
   public String spr_u201D_ = null;
   public static final PrintServiceAttribute[] spr_u2031_;

   public void spr_u25A5__u201D__uFEFF__u2014_/* $VF was: spr▥”﻿— */(String s) {
      this.spr_u201C_ = s;
   }

   @Override
   public String getName() {
      return spr_u2020_;
   }

   public String spr_u2591__u201D__uFEFF__u2014_/* $VF was: spr░”﻿— */() {
      return this.spr_u201C_;
   }

   @Override
   public PrintServiceAttributeSet getAttributes() {
      return new HashPrintServiceAttributeSet(spr_u2031_);
   }

   @Override
   public Class<?>[] getSupportedAttributeCategories() {
      return spr_u2026_;
   }

   public String spr_u25CD__u2515_/* $VF was: spr◍┕ */() {
      return this.spr_u203C_;
   }

   public sprqpfa() {
      this.spr_u201C_ = null;
      this.spr_u203C_ = null;
   }

   @Override
   public Object getDefaultAttributeValue(Class<? extends Attribute> oclass) {
      Class[] aclass = this.getSupportedAttributeCategories();
      int i = 0;
      int j = aclass.length;

      for (int k = i; k < j; k = ++i) {
         if (sprriia.spr_u2533__u2019_/* $VF was: spr┳’ */(aclass[i], oclass)) {
            return spr_u2018_[i];
         }
      }

      return null;
   }

   @Override
   public Object getSupportedAttributeValues(Class<? extends Attribute> oclass, DocFlavor docflavor, AttributeSet attributeset) {
      if (oclass == JobName.class) {
         Attribute[] aattribute = spr_u2018_;
         int i = spr_u2018_.length;

         int j;
         for (int l12 = j = 0; l12 < i; l12 = ++j) {
            Attribute attribute;
            if ((attribute = aattribute[j]) instanceof JobName) {
               return attribute;
            }
         }
      } else if (oclass == RequestingUserName.class) {
         Attribute[] aattribute1 = spr_u2018_;
         int k = spr_u2018_.length;

         int l1;
         for (int k6 = l1 = 0; k6 < k; k6 = ++l1) {
            Attribute attribute1;
            if ((attribute1 = aattribute1[l1]) instanceof RequestingUserName) {
               return attribute1;
            }
         }
      } else if (oclass == Copies.class) {
         Attribute[] aattribute2 = spr_u2018_;
         int l = spr_u2018_.length;

         int i2;
         for (int l6 = i2 = 0; l6 < l; l6 = ++i2) {
            Attribute attribute2;
            if ((attribute2 = aattribute2[i2]) instanceof Copies) {
               Copies copies = (Copies)attribute2;
               return new CopiesSupported(copies.getValue());
            }
         }
      } else if (oclass == Destination.class) {
         Attribute[] aattribute3 = spr_u2018_;
         int i1 = spr_u2018_.length;

         int j2;
         for (int i7 = j2 = 0; i7 < i1; i7 = ++j2) {
            Attribute attribute3;
            if ((attribute3 = aattribute3[j2]) instanceof Destination) {
               return attribute3;
            }
         }
      } else {
         if (oclass == OrientationRequested.class) {
            ArrayList arraylist6 = new ArrayList();
            Attribute[] aattribute12 = spr_u2018_;
            int k4 = spr_u2018_.length;

            int j6;
            for (int l10 = j6 = 0; l10 < k4; l10 = ++j6) {
               Attribute attribute12;
               if ((attribute12 = aattribute12[j6]) instanceof OrientationRequested) {
                  arraylist6.add((OrientationRequested)attribute12);
               }
            }

            OrientationRequested[] aorientationrequested1 = new OrientationRequested[arraylist6.size()];
            boolean flag5 = true;
            OrientationRequested[] aorientationrequested = aorientationrequested1;

            for (int i11 = k4 = 0; i11 < arraylist6.size(); i11 = k4) {
               int k12 = k4;
               OrientationRequested orientationrequested = (OrientationRequested)arraylist6.get(k4);
               k4++;
               aorientationrequested[k12] = orientationrequested;
            }

            return aorientationrequested;
         }

         if (oclass == PageRanges.class) {
            Attribute[] aattribute4 = spr_u2018_;
            int j1 = spr_u2018_.length;

            int k2;
            for (int j7 = k2 = 0; j7 < j1; j7 = ++k2) {
               Attribute attribute4;
               if ((attribute4 = aattribute4[k2]) instanceof PageRanges) {
                  return attribute4;
               }
            }
         } else {
            if (oclass == Media.class) {
               ArrayList arraylist5 = new ArrayList();
               Attribute[] aattribute11 = spr_u2018_;
               int j4 = spr_u2018_.length;

               int i6;
               for (int j10 = i6 = 0; j10 < j4; j10 = ++i6) {
                  Attribute attribute11;
                  if ((attribute11 = aattribute11[i6]) instanceof Media) {
                     arraylist5.add((Media)attribute11);
                  }
               }

               Media[] amedia1 = new Media[arraylist5.size()];
               boolean flag4 = true;
               Media[] amedia = amedia1;

               for (int k10 = j4 = 0; k10 < arraylist5.size(); k10 = j4) {
                  int j12 = j4;
                  Media media = (Media)arraylist5.get(j4);
                  j4++;
                  amedia[j12] = media;
               }

               return amedia;
            }

            if (oclass == MediaPrintableArea.class) {
               ArrayList arraylist4 = new ArrayList();
               Attribute[] aattribute10 = spr_u2018_;
               int i4 = spr_u2018_.length;

               int l5;
               for (int l9 = l5 = 0; l9 < i4; l9 = ++l5) {
                  Attribute attribute10;
                  if ((attribute10 = aattribute10[l5]) instanceof MediaPrintableArea) {
                     arraylist4.add((MediaPrintableArea)attribute10);
                  }
               }

               MediaPrintableArea[] amediaprintablearea1 = new MediaPrintableArea[arraylist4.size()];
               boolean flag3 = true;
               MediaPrintableArea[] amediaprintablearea = amediaprintablearea1;

               for (int i10 = i4 = 0; i10 < arraylist4.size(); i10 = i4) {
                  int i12 = i4;
                  MediaPrintableArea mediaprintablearea = (MediaPrintableArea)arraylist4.get(i4);
                  i4++;
                  amediaprintablearea[i12] = mediaprintablearea;
               }

               return amediaprintablearea;
            }

            if (oclass == Fidelity.class) {
               Attribute[] aattribute5 = spr_u2018_;
               int k1 = spr_u2018_.length;

               int l2;
               for (int k7 = l2 = 0; k7 < k1; k7 = ++l2) {
                  Attribute attribute5;
                  if ((attribute5 = aattribute5[l2]) instanceof Fidelity) {
                     return attribute5;
                  }
               }
            } else {
               if (oclass == SheetCollate.class) {
                  ArrayList arraylist3 = new ArrayList();
                  Attribute[] aattribute9 = spr_u2018_;
                  int l3 = spr_u2018_.length;

                  int k5;
                  for (int j9 = k5 = 0; j9 < l3; j9 = ++k5) {
                     Attribute attribute9;
                     if ((attribute9 = aattribute9[k5]) instanceof SheetCollate) {
                        arraylist3.add((SheetCollate)attribute9);
                     }
                  }

                  SheetCollate[] asheetcollate1 = new SheetCollate[arraylist3.size()];
                  boolean flag2 = true;
                  SheetCollate[] asheetcollate = asheetcollate1;

                  for (int k9 = l3 = 0; k9 < arraylist3.size(); k9 = l3) {
                     int l11 = l3;
                     SheetCollate sheetcollate = (SheetCollate)arraylist3.get(l3);
                     l3++;
                     asheetcollate[l11] = sheetcollate;
                  }

                  return asheetcollate;
               }

               if (oclass == Chromaticity.class) {
                  ArrayList arraylist2 = new ArrayList();
                  Attribute[] aattribute8 = spr_u2018_;
                  int k3 = spr_u2018_.length;

                  int j5;
                  for (int l8 = j5 = 0; l8 < k3; l8 = ++j5) {
                     Attribute attribute8;
                     if ((attribute8 = aattribute8[j5]) instanceof Chromaticity) {
                        arraylist2.add((Chromaticity)attribute8);
                     }
                  }

                  Chromaticity[] achromaticity1 = new Chromaticity[arraylist2.size()];
                  boolean flag1 = true;
                  Chromaticity[] achromaticity = achromaticity1;

                  for (int i9 = k3 = 0; i9 < arraylist2.size(); i9 = k3) {
                     int k11 = k3;
                     Chromaticity chromaticity = (Chromaticity)arraylist2.get(k3);
                     k3++;
                     achromaticity[k11] = chromaticity;
                  }

                  return achromaticity;
               }

               if (oclass == PrinterResolution.class) {
                  ArrayList arraylist1 = new ArrayList();
                  Attribute[] aattribute7 = spr_u2018_;
                  int j3 = spr_u2018_.length;

                  int i5;
                  for (int j8 = i5 = 0; j8 < j3; j8 = ++i5) {
                     Attribute attribute7;
                     if ((attribute7 = aattribute7[i5]) instanceof PrinterResolution) {
                        arraylist1.add((PrinterResolution)attribute7);
                     }
                  }

                  PrinterResolution[] aprinterresolution1 = new PrinterResolution[arraylist1.size()];
                  boolean flag = true;
                  PrinterResolution[] aprinterresolution = aprinterresolution1;

                  for (int k8 = j3 = 0; k8 < arraylist1.size(); k8 = j3) {
                     int j11 = j3;
                     PrinterResolution printerresolution = (PrinterResolution)arraylist1.get(j3);
                     j3++;
                     aprinterresolution[j11] = printerresolution;
                  }

                  return aprinterresolution;
               }

               if (oclass == Sides.class) {
                  ArrayList arraylist = new ArrayList();
                  Attribute[] aattribute6 = spr_u2018_;
                  int i3 = spr_u2018_.length;

                  int l4;
                  for (int l7 = l4 = 0; l7 < i3; l7 = ++l4) {
                     Attribute attribute6;
                     if ((attribute6 = aattribute6[l4]) instanceof Sides) {
                        arraylist.add((Sides)attribute6);
                     }
                  }

                  Sides[] asides1 = new Sides[arraylist.size()];
                  boolean flag6 = true;
                  Sides[] asides = asides1;

                  for (int i8 = i3 = 0; i8 < arraylist.size(); i8 = i3) {
                     int i13 = i3;
                     Sides sides = (Sides)arraylist.get(i3);
                     i3++;
                     asides[i13] = sides;
                  }

                  return asides;
               }
            }
         }
      }

      return null;
   }

   public void spr_u2547__u201D__uFEFF__u2014_/* $VF was: spr╇”﻿— */(String s) {
      this.spr_u201D_ = s;
   }

   public String spr_u322E__u20DE__u251F_/* $VF was: spr㈮⃞┟ */() {
      return this.spr_u201D_;
   }

   public void spr_u00AE__u2593_/* $VF was: spr®▓ */(String s) {
      this.spr_u203C_ = s;
   }

   static {
      Class[] aclass = new Class[13];
      boolean flag = true;
      aclass[0] = JobName.class;
      aclass[1] = RequestingUserName.class;
      aclass[2] = Copies.class;
      aclass[3] = Destination.class;
      aclass[4] = OrientationRequested.class;
      aclass[5] = PageRanges.class;
      aclass[6] = Media.class;
      aclass[7] = MediaPrintableArea.class;
      aclass[8] = Fidelity.class;
      aclass[9] = SheetCollate.class;
      aclass[10] = Chromaticity.class;
      aclass[11] = PrinterResolution.class;
      aclass[12] = Sides.class;
      spr_u2026_ = aclass;
      Attribute[] aattribute = new Attribute[16];
      flag = true;
      boolean flag1 = false;
      aattribute[0] = new JobName("Java Printing", Locale.getDefault());
      aattribute[1] = new RequestingUserName(sprnjo.spr_u2156__u201C_/* $VF was: spr⅖“ */("tCQ_PT"), Locale.getDefault());
      aattribute[2] = new Copies(1);
      aattribute[3] = new Destination(new File(sprwxca.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001b!\u0000z\u0004&\u001a")).toURI());
      aattribute[4] = OrientationRequested.PORTRAIT;
      aattribute[5] = new PageRanges(1, Integer.MAX_VALUE);
      aattribute[6] = MediaSizeName.ISO_A4;
      aattribute[7] = MediaSizeName.ISO_A5;
      aattribute[8] = new MediaPrintableArea(
         1.0F,
         1.0F,
         MediaSize.getMediaSizeForName(MediaSizeName.ISO_A4).getX(25400) - 2.0F,
         MediaSize.getMediaSizeForName(MediaSizeName.ISO_A4).getY(25400) - 2.0F,
         25400
      );
      aattribute[9] = new MediaPrintableArea(
         1.0F,
         1.0F,
         MediaSize.getMediaSizeForName(MediaSizeName.ISO_A5).getX(25400) - 2.0F,
         MediaSize.getMediaSizeForName(MediaSizeName.ISO_A5).getY(25400) - 2.0F,
         25400
      );
      aattribute[10] = Fidelity.FIDELITY_FALSE;
      aattribute[11] = SheetCollate.COLLATED;
      aattribute[12] = Chromaticity.COLOR;
      aattribute[13] = Sides.ONE_SIDED;
      aattribute[14] = new PrinterResolution(200, 200, 100);
      aattribute[15] = new PrinterResolution(600, 600, 100);
      spr_u2018_ = aattribute;
      PrintServiceAttribute[] aprintserviceattribute = new PrintServiceAttribute[4];
      flag = true;
      aprintserviceattribute[0] = new QueuedJobCount(0);
      aprintserviceattribute[1] = new PrinterName(spr_u2020_, Locale.getDefault());
      aprintserviceattribute[2] = PrinterIsAcceptingJobs.ACCEPTING_JOBS;
      aprintserviceattribute[3] = ColorSupported.SUPPORTED;
      spr_u2031_ = aprintserviceattribute;
   }
}
