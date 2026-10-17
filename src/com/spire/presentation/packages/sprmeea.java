package com.spire.presentation.packages;

import com.sun.imageio.plugins.png.PNGMetadata;
import java.awt.image.BufferedImage;
import java.awt.image.IndexColorModel;
import javax.imageio.IIOException;
import javax.imageio.IIOImage;
import javax.imageio.ImageWriteParam;
import javax.imageio.metadata.IIOMetadata;
import javax.imageio.spi.ImageWriterSpi;
import javax.imageio.stream.ImageOutputStream;

public class sprmeea extends sprPngWriterBase {
   public ImageOutputStream spr_u2031_ = null;

   public sprmeea(ImageWriterSpi imagewriterspi) {
      super(imagewriterspi);
   }

   @Override
   public void write(javax.imageio.metadata.IIOMetadata arg0, javax.imageio.IIOImage arg1, javax.imageio.ImageWriteParam arg2) throws javax.imageio.IIOException {
      java.awt.image.RenderedImage recoveredValue0 = ((javax.imageio.IIOImage)(arg1)).getRenderedImage();
      java.awt.image.BufferedImage recoveredValue1 = (java.awt.image.BufferedImage)((java.lang.Object)(recoveredValue0));
      java.awt.image.BufferedImage recoveredValue2 = recoveredValue1;
      java.lang.String recoveredValue3 = "IQ_K[hB@NT";
      java.lang.String recoveredValue4 = com.spire.presentation.packages.sprzgp.spr_u2156__u201C_((java.lang.String)(recoveredValue3));
      java.lang.Object recoveredValue5 = ((java.awt.image.BufferedImage)(recoveredValue1)).getProperty((java.lang.String)(recoveredValue4));
      java.lang.Object recoveredValue6 = recoveredValue5;
      java.lang.Object recoveredValue7 = java.awt.Image.UndefinedProperty;
      boolean recoveredValue8 = ((java.lang.Object)(recoveredValue5)).equals((java.lang.Object)(recoveredValue7));
      java.lang.Object recoveredValue15;
      joinrecoveredValue9: {
if ((recoveredValue8 ? 1 : 0) == 0) {
         recoveredValue15 = (java.lang.Object)(recoveredValue6);
         break joinrecoveredValue9;
      } else {
         java.awt.image.ColorModel recoveredValue11 = ((java.awt.image.BufferedImage)(recoveredValue2)).getColorModel();
         int recoveredValue12 = ((java.awt.image.ColorModel)(recoveredValue11)).getPixelSize();
         java.lang.Integer recoveredValue13 = java.lang.Integer.valueOf((int)(recoveredValue12));
         recoveredValue15 = (java.lang.Object)(recoveredValue13);
         break joinrecoveredValue9;
      }
      }
      java.lang.Integer recoveredValue16 = (java.lang.Integer)((java.lang.Object)(recoveredValue15));
      java.lang.Integer recoveredValue17 = (java.lang.Integer)((java.lang.Object)(recoveredValue16));
      int recoveredValue18 = ((java.lang.Integer)(recoveredValue17)).intValue();
      int recoveredValue19 = recoveredValue18;
      java.lang.String recoveredValue20 = ":\u00152\u0019&:%\u000e'\u001d>";
      java.lang.String recoveredValue21 = com.spire.presentation.packages.sprheb.spr_u2156__u201C_((java.lang.String)(recoveredValue20));
      java.lang.Object recoveredValue22 = ((java.awt.image.BufferedImage)(recoveredValue2)).getProperty((java.lang.String)(recoveredValue21));
      java.lang.Object recoveredValue23 = recoveredValue22;
      java.lang.Object recoveredValue24 = java.awt.Image.UndefinedProperty;
      boolean recoveredValue25 = ((java.lang.Object)(recoveredValue22)).equals((java.lang.Object)(recoveredValue24));
      java.lang.Object recoveredValue30;
      joinrecoveredValue26: {
if ((recoveredValue25 ? 1 : 0) == 0) {
         recoveredValue30 = (java.lang.Object)(recoveredValue23);
         break joinrecoveredValue26;
      } else {
         java.lang.Integer recoveredValue28 = java.lang.Integer.valueOf((int)(0));
         recoveredValue30 = (java.lang.Object)(recoveredValue28);
         break joinrecoveredValue26;
      }
      }
      java.lang.Integer recoveredValue31 = (java.lang.Integer)((java.lang.Object)(recoveredValue30));
      java.lang.Integer recoveredValue32 = (java.lang.Integer)((java.lang.Object)(recoveredValue31));
      int recoveredValue33 = ((java.lang.Integer)(recoveredValue32)).intValue();
      int recoveredValue34 = recoveredValue33;
      javax.imageio.metadata.IIOMetadata recoveredValue35 = ((javax.imageio.IIOImage)(arg1)).getMetadata();
      javax.imageio.metadata.IIOMetadata recoveredValue36 = recoveredValue35;
      boolean recoveredValue37 = ((java.lang.Object)(recoveredValue35) instanceof com.spire.presentation.packages.sprbgea);
      javax.imageio.metadata.IIOMetadata recoveredValue44;
      joinrecoveredValue38: {
if ((recoveredValue37 ? 1 : 0) == 0) {
         recoveredValue44 = (javax.imageio.metadata.IIOMetadata)(recoveredValue36);
         break joinrecoveredValue38;
      } else {
         com.spire.presentation.packages.sprbgea recoveredValue40 = (com.spire.presentation.packages.sprbgea)((java.lang.Object)(recoveredValue36));
         com.sun.imageio.plugins.png.PNGMetadata recoveredValue41 = ((com.spire.presentation.packages.sprbgea)(recoveredValue40)).spr_u2556__u2120_();
         com.sun.imageio.plugins.png.PNGMetadata recoveredValue42 = recoveredValue41;
         recoveredValue44 = (javax.imageio.metadata.IIOMetadata)(recoveredValue42);
         break joinrecoveredValue38;
      }
      }
      java.awt.image.BufferedImage recoveredValue45 = this.spr_u2540__u00AC__uFEFF__u2014_((java.awt.image.BufferedImage)(recoveredValue2), (int)(recoveredValue19));
      java.awt.image.BufferedImage recoveredValue46 = recoveredValue45;
      joinrecoveredValue47: {
if (recoveredValue44 == null) {
         
         break joinrecoveredValue47;
      } else {
         boolean recoveredValue49 = ((java.lang.Object)(recoveredValue44) instanceof com.sun.imageio.plugins.png.PNGMetadata);
         if ((recoveredValue49 ? 1 : 0) == 0) {
            
            break joinrecoveredValue47;
         } else {
            com.sun.imageio.plugins.png.PNGMetadata recoveredValue51 = (com.sun.imageio.plugins.png.PNGMetadata)((java.lang.Object)(recoveredValue44));
            com.sun.imageio.plugins.png.PNGMetadata recoveredValue52 = recoveredValue51;
            java.awt.image.ColorModel recoveredValue53 = ((java.awt.image.BufferedImage)(recoveredValue46)).getColorModel();
            boolean recoveredValue54 = ((java.lang.Object)(recoveredValue53) instanceof java.awt.image.IndexColorModel);
            if ((recoveredValue54 ? 1 : 0) != 0) {
               
               break joinrecoveredValue47;
            } else {
               java.awt.image.ColorModel recoveredValue56 = ((java.awt.image.BufferedImage)(recoveredValue46)).getColorModel();
               int recoveredValue57 = ((java.awt.image.ColorModel)(recoveredValue56)).getNumComponents();
               if (recoveredValue57 != 4) {
                  
                  break joinrecoveredValue47;
               } else {
                  boolean recoveredValue59 = ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue52)).IHDR_present;
                  joinrecoveredValue60: {
            if ((recoveredValue59 ? 1 : 0) == 0) {
                     
                     break joinrecoveredValue60;
                  } else {
                     ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue52)).IHDR_colorType = 6;
                     
                     break joinrecoveredValue60;
                  }
                  }
                  boolean recoveredValue63 = ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue52)).bKGD_present;
                  joinrecoveredValue64: {
            if ((recoveredValue63 ? 1 : 0) == 0) {
                     
                     break joinrecoveredValue64;
                  } else {
                     ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue52)).bKGD_colorType = 2;
                     
                     break joinrecoveredValue64;
                  }
                  }
                  boolean recoveredValue67 = ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue52)).sBIT_present;
                  joinrecoveredValue68: {
            if ((recoveredValue67 ? 1 : 0) == 0) {
                     
                     break joinrecoveredValue68;
                  } else {
                     ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue52)).sBIT_colorType = 6;
                     
                     break joinrecoveredValue68;
                  }
                  }
                  ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue52)).sRGB_present = ((0 & 1) != 0);
                  ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue52)).PLTE_present = ((0 & 1) != 0);
                  ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue52)).tRNS_present = ((0 & 1) != 0);
                  ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue52)).pHYs_present = ((0 & 1) != 0);
                  
                  break joinrecoveredValue47;
               }
            }
         }
      }
      }
      javax.imageio.metadata.IIOMetadata recoveredValue72 = this.spr_u2157__u00AC__uFEFF__u2014_((java.awt.image.BufferedImage)(recoveredValue46), (javax.imageio.metadata.IIOMetadata)(recoveredValue44));
      javax.imageio.metadata.IIOMetadata recoveredValue73 = recoveredValue72;
      javax.imageio.IIOImage recoveredValue76 = new javax.imageio.IIOImage((java.awt.image.RenderedImage)(recoveredValue46), (java.util.List)((((javax.imageio.IIOImage)(arg1)).getThumbnails())), (javax.imageio.metadata.IIOMetadata)(recoveredValue73));
      javax.imageio.IIOImage recoveredValue77 = recoveredValue76;
      super.write((javax.imageio.metadata.IIOMetadata)(arg0), (javax.imageio.IIOImage)(recoveredValue77), (javax.imageio.ImageWriteParam)(arg2));
      return;
   }

   @Override
   public void setOutput(Object object) {
      super.setOutput(object);
      this.spr_u2031_ = (ImageOutputStream)object;
   }

   public static int spr_u2581__u00AC__uFEFF__u2014_/* $VF was: spr▁¬﻿— */(int i) {
      return (i & 0xFF00) > 0 ? i >> 8 & 0xFF : 0;
   }

   private java.awt.image.BufferedImage spr_u2540__u00AC__uFEFF__u2014_(java.awt.image.BufferedImage arg0, int arg1) {
      java.lang.String recoveredValue0 = "HB@NTmWYUJL";
      java.lang.String recoveredValue1 = com.spire.presentation.packages.sprzgp.spr_u2156__u201C_((java.lang.String)(recoveredValue0));
      java.lang.Object recoveredValue2 = ((java.awt.image.BufferedImage)(arg0)).getProperty((java.lang.String)(recoveredValue1));
      java.lang.Object recoveredValue3 = java.awt.Image.UndefinedProperty;
      boolean recoveredValue4 = ((java.lang.Object)(recoveredValue2)).equals((java.lang.Object)(recoveredValue3));
      if ((recoveredValue4 ? 1 : 0) == 0) {
         java.lang.String recoveredValue5 = ":\u00152\u0019&:%\u000e'\u001d>";
         java.lang.String recoveredValue6 = com.spire.presentation.packages.sprheb.spr_u2156__u201C_((java.lang.String)(recoveredValue5));
         java.lang.Object recoveredValue7 = ((java.awt.image.BufferedImage)(arg0)).getProperty((java.lang.String)(recoveredValue6));
         java.lang.Integer recoveredValue8 = (java.lang.Integer)((java.lang.Object)(recoveredValue7));
         java.lang.Integer recoveredValue9 = (java.lang.Integer)((java.lang.Object)(recoveredValue8));
         int recoveredValue10 = ((java.lang.Integer)(recoveredValue9)).intValue();
         int recoveredValue11 = recoveredValue10;
         java.awt.image.ColorModel recoveredValue12 = ((java.awt.image.BufferedImage)(arg0)).getColorModel();
         java.awt.image.ColorModel recoveredValue13 = recoveredValue12;
         if (arg1 == 16) {
            java.awt.image.BufferedImage recoveredValue14 = com.spire.presentation.packages.sprpdga.spr_u251D__u2046__uFEFF__u2014_((java.awt.image.BufferedImage)(arg0));
            return (java.awt.image.BufferedImage)(recoveredValue14);
         } else {
            if (arg1 != 32) {
               if (!(recoveredValue11 != 8207)) {
                  java.awt.image.BufferedImage recoveredValue15 = com.spire.presentation.packages.sprpdga.spr_u251D__u2046__uFEFF__u2014_((java.awt.image.BufferedImage)(arg0));
                  return (java.awt.image.BufferedImage)(recoveredValue15);
               }
               java.awt.color.ColorSpace recoveredValue16 = ((java.awt.image.ColorModel)(recoveredValue13)).getColorSpace();
               java.awt.color.ColorSpace recoveredValue17 = recoveredValue16;
               boolean recoveredValue18 = ((java.lang.Object)(recoveredValue16) instanceof com.spire.presentation.packages.sprbrfa);
               if ((recoveredValue18 ? 1 : 0) == 0) {
                  return (java.awt.image.BufferedImage)(arg0);
               } else {
                  java.awt.image.ColorConvertOp recoveredValue21 = new java.awt.image.ColorConvertOp((java.awt.color.ColorSpace)(recoveredValue17), (java.awt.color.ColorSpace)((java.awt.color.ColorSpace.getInstance((int)(1004)))), (java.awt.RenderingHints)(null));
                  java.awt.image.BufferedImage recoveredValue22 = ((java.awt.image.ColorConvertOp)(recoveredValue21)).filter((java.awt.image.BufferedImage)(arg0), (java.awt.image.BufferedImage)(null));
                  java.awt.image.BufferedImage recoveredValue23 = recoveredValue22;
                  return (java.awt.image.BufferedImage)(recoveredValue23);
               }
            } else {
               int recoveredValue24 = ((java.awt.image.ColorModel)(recoveredValue13)).getNumColorComponents();
               if (recoveredValue24 != 3) {
                  if (!(recoveredValue11 != 8207)) {
                     java.awt.image.BufferedImage recoveredValue25 = com.spire.presentation.packages.sprpdga.spr_u251D__u2046__uFEFF__u2014_((java.awt.image.BufferedImage)(arg0));
                     return (java.awt.image.BufferedImage)(recoveredValue25);
                  }
                  java.awt.color.ColorSpace recoveredValue26 = ((java.awt.image.ColorModel)(recoveredValue13)).getColorSpace();
                  java.awt.color.ColorSpace recoveredValue27 = recoveredValue26;
                  boolean recoveredValue28 = ((java.lang.Object)(recoveredValue26) instanceof com.spire.presentation.packages.sprbrfa);
                  if ((recoveredValue28 ? 1 : 0) == 0) {
                     return (java.awt.image.BufferedImage)(arg0);
                  } else {
                     java.awt.image.ColorConvertOp recoveredValue31 = new java.awt.image.ColorConvertOp((java.awt.color.ColorSpace)(recoveredValue27), (java.awt.color.ColorSpace)((java.awt.color.ColorSpace.getInstance((int)(1004)))), (java.awt.RenderingHints)(null));
                     java.awt.image.BufferedImage recoveredValue32 = ((java.awt.image.ColorConvertOp)(recoveredValue31)).filter((java.awt.image.BufferedImage)(arg0), (java.awt.image.BufferedImage)(null));
                     java.awt.image.BufferedImage recoveredValue33 = recoveredValue32;
                     return (java.awt.image.BufferedImage)(recoveredValue33);
                  }
               } else {
                  if (recoveredValue11 == 139273) {
                     java.awt.image.BufferedImage recoveredValue34 = com.spire.presentation.packages.sprpdga.spr_u251D__u2046__uFEFF__u2014_((java.awt.image.BufferedImage)(arg0));
                     return (java.awt.image.BufferedImage)(recoveredValue34);
                  } else {
                     if (!(recoveredValue11 != 8207)) {
                        java.awt.image.BufferedImage recoveredValue35 = com.spire.presentation.packages.sprpdga.spr_u251D__u2046__uFEFF__u2014_((java.awt.image.BufferedImage)(arg0));
                        return (java.awt.image.BufferedImage)(recoveredValue35);
                     }
                     java.awt.color.ColorSpace recoveredValue36 = ((java.awt.image.ColorModel)(recoveredValue13)).getColorSpace();
                     java.awt.color.ColorSpace recoveredValue37 = recoveredValue36;
                     boolean recoveredValue38 = ((java.lang.Object)(recoveredValue36) instanceof com.spire.presentation.packages.sprbrfa);
                     if ((recoveredValue38 ? 1 : 0) == 0) {
                        return (java.awt.image.BufferedImage)(arg0);
                     } else {
                        java.awt.image.ColorConvertOp recoveredValue41 = new java.awt.image.ColorConvertOp((java.awt.color.ColorSpace)(recoveredValue37), (java.awt.color.ColorSpace)((java.awt.color.ColorSpace.getInstance((int)(1004)))), (java.awt.RenderingHints)(null));
                        java.awt.image.BufferedImage recoveredValue42 = ((java.awt.image.ColorConvertOp)(recoveredValue41)).filter((java.awt.image.BufferedImage)(arg0), (java.awt.image.BufferedImage)(null));
                        java.awt.image.BufferedImage recoveredValue43 = recoveredValue42;
                        return (java.awt.image.BufferedImage)(recoveredValue43);
                     }
                  }
               }
            }
         }
      } else {
         java.lang.Integer recoveredValue44 = java.lang.Integer.valueOf((int)(139273));
         java.lang.Integer recoveredValue45 = (java.lang.Integer)((java.lang.Object)(recoveredValue44));
         java.lang.Integer recoveredValue46 = (java.lang.Integer)((java.lang.Object)(recoveredValue45));
         int recoveredValue47 = ((java.lang.Integer)(recoveredValue46)).intValue();
         int recoveredValue48 = recoveredValue47;
         java.awt.image.ColorModel recoveredValue49 = ((java.awt.image.BufferedImage)(arg0)).getColorModel();
         java.awt.image.ColorModel recoveredValue50 = recoveredValue49;
         if (arg1 == 16) {
            java.awt.image.BufferedImage recoveredValue51 = com.spire.presentation.packages.sprpdga.spr_u251D__u2046__uFEFF__u2014_((java.awt.image.BufferedImage)(arg0));
            return (java.awt.image.BufferedImage)(recoveredValue51);
         } else {
            if (arg1 != 32) {
               if (!(recoveredValue48 != 8207)) {
                  java.awt.image.BufferedImage recoveredValue52 = com.spire.presentation.packages.sprpdga.spr_u251D__u2046__uFEFF__u2014_((java.awt.image.BufferedImage)(arg0));
                  return (java.awt.image.BufferedImage)(recoveredValue52);
               }
               java.awt.color.ColorSpace recoveredValue53 = ((java.awt.image.ColorModel)(recoveredValue50)).getColorSpace();
               java.awt.color.ColorSpace recoveredValue54 = recoveredValue53;
               boolean recoveredValue55 = ((java.lang.Object)(recoveredValue53) instanceof com.spire.presentation.packages.sprbrfa);
               if ((recoveredValue55 ? 1 : 0) == 0) {
                  return (java.awt.image.BufferedImage)(arg0);
               } else {
                  java.awt.image.ColorConvertOp recoveredValue58 = new java.awt.image.ColorConvertOp((java.awt.color.ColorSpace)(recoveredValue54), (java.awt.color.ColorSpace)((java.awt.color.ColorSpace.getInstance((int)(1004)))), (java.awt.RenderingHints)(null));
                  java.awt.image.BufferedImage recoveredValue59 = ((java.awt.image.ColorConvertOp)(recoveredValue58)).filter((java.awt.image.BufferedImage)(arg0), (java.awt.image.BufferedImage)(null));
                  java.awt.image.BufferedImage recoveredValue60 = recoveredValue59;
                  return (java.awt.image.BufferedImage)(recoveredValue60);
               }
            } else {
               int recoveredValue61 = ((java.awt.image.ColorModel)(recoveredValue50)).getNumColorComponents();
               if (recoveredValue61 != 3) {
                  if (!(recoveredValue48 != 8207)) {
                     java.awt.image.BufferedImage recoveredValue62 = com.spire.presentation.packages.sprpdga.spr_u251D__u2046__uFEFF__u2014_((java.awt.image.BufferedImage)(arg0));
                     return (java.awt.image.BufferedImage)(recoveredValue62);
                  }
                  java.awt.color.ColorSpace recoveredValue63 = ((java.awt.image.ColorModel)(recoveredValue50)).getColorSpace();
                  java.awt.color.ColorSpace recoveredValue64 = recoveredValue63;
                  boolean recoveredValue65 = ((java.lang.Object)(recoveredValue63) instanceof com.spire.presentation.packages.sprbrfa);
                  if ((recoveredValue65 ? 1 : 0) == 0) {
                     return (java.awt.image.BufferedImage)(arg0);
                  } else {
                     java.awt.image.ColorConvertOp recoveredValue68 = new java.awt.image.ColorConvertOp((java.awt.color.ColorSpace)(recoveredValue64), (java.awt.color.ColorSpace)((java.awt.color.ColorSpace.getInstance((int)(1004)))), (java.awt.RenderingHints)(null));
                     java.awt.image.BufferedImage recoveredValue69 = ((java.awt.image.ColorConvertOp)(recoveredValue68)).filter((java.awt.image.BufferedImage)(arg0), (java.awt.image.BufferedImage)(null));
                     java.awt.image.BufferedImage recoveredValue70 = recoveredValue69;
                     return (java.awt.image.BufferedImage)(recoveredValue70);
                  }
               } else {
                  if (recoveredValue48 == 139273) {
                     java.awt.image.BufferedImage recoveredValue71 = com.spire.presentation.packages.sprpdga.spr_u251D__u2046__uFEFF__u2014_((java.awt.image.BufferedImage)(arg0));
                     return (java.awt.image.BufferedImage)(recoveredValue71);
                  } else {
                     if (!(recoveredValue48 != 8207)) {
                        java.awt.image.BufferedImage recoveredValue72 = com.spire.presentation.packages.sprpdga.spr_u251D__u2046__uFEFF__u2014_((java.awt.image.BufferedImage)(arg0));
                        return (java.awt.image.BufferedImage)(recoveredValue72);
                     }
                     java.awt.color.ColorSpace recoveredValue73 = ((java.awt.image.ColorModel)(recoveredValue50)).getColorSpace();
                     java.awt.color.ColorSpace recoveredValue74 = recoveredValue73;
                     boolean recoveredValue75 = ((java.lang.Object)(recoveredValue73) instanceof com.spire.presentation.packages.sprbrfa);
                     if ((recoveredValue75 ? 1 : 0) == 0) {
                        return (java.awt.image.BufferedImage)(arg0);
                     } else {
                        java.awt.image.ColorConvertOp recoveredValue78 = new java.awt.image.ColorConvertOp((java.awt.color.ColorSpace)(recoveredValue74), (java.awt.color.ColorSpace)((java.awt.color.ColorSpace.getInstance((int)(1004)))), (java.awt.RenderingHints)(null));
                        java.awt.image.BufferedImage recoveredValue79 = ((java.awt.image.ColorConvertOp)(recoveredValue78)).filter((java.awt.image.BufferedImage)(arg0), (java.awt.image.BufferedImage)(null));
                        java.awt.image.BufferedImage recoveredValue80 = recoveredValue79;
                        return (java.awt.image.BufferedImage)(recoveredValue80);
                     }
                  }
               }
            }
         }
      }
   }

   private javax.imageio.metadata.IIOMetadata spr_u2157__u00AC__uFEFF__u2014_(java.awt.image.BufferedImage arg0, javax.imageio.metadata.IIOMetadata arg1) {
      javax.imageio.metadata.IIOMetadata recoveredValue0 = (javax.imageio.metadata.IIOMetadata)(arg1);
      try {
         java.lang.String recoveredValue1 = "OHB`";
         java.lang.String recoveredValue2 = com.spire.presentation.packages.sprzgp.spr_u2156__u201C_((java.lang.String)(recoveredValue1));
         java.lang.Object recoveredValue3 = ((java.awt.image.BufferedImage)(arg0)).getProperty((java.lang.String)(recoveredValue2));
         java.lang.Float recoveredValue4 = (java.lang.Float)((java.lang.Object)(recoveredValue3));
         float recoveredValue5 = ((java.lang.Float)(recoveredValue4)).floatValue();
         float recoveredValue6 = recoveredValue5;
         java.lang.String recoveredValue7 = "\u0018:\u0015\u0013";
         java.lang.String recoveredValue8 = com.spire.presentation.packages.sprheb.spr_u2156__u201C_((java.lang.String)(recoveredValue7));
         java.lang.Object recoveredValue9 = ((java.awt.image.BufferedImage)(arg0)).getProperty((java.lang.String)(recoveredValue8));
         java.lang.Float recoveredValue10 = (java.lang.Float)((java.lang.Object)(recoveredValue9));
         float recoveredValue11 = ((java.lang.Float)(recoveredValue10)).floatValue();
         float recoveredValue12 = recoveredValue11;
         double recoveredValue13 = 2.54D;
         double recoveredValue14 = (double)(recoveredValue6);
         double recoveredValue15 = (1.0D * recoveredValue14);
         double recoveredValue16 = (recoveredValue15 / 10.0D);
         double recoveredValue17 = (recoveredValue16 / recoveredValue13);
         double recoveredValue18 = recoveredValue17;
         double recoveredValue19 = (double)(recoveredValue12);
         double recoveredValue20 = (1.0D * recoveredValue19);
         double recoveredValue21 = (recoveredValue20 / 10.0D);
         double recoveredValue22 = (recoveredValue21 / recoveredValue13);
         double recoveredValue23 = recoveredValue22;
         javax.imageio.metadata.IIOMetadataNode recoveredValue27 = new javax.imageio.metadata.IIOMetadataNode((java.lang.String)((com.spire.presentation.packages.sprzgp.spr_u2156__u201C_((java.lang.String)(("pDJBBDV_YGhB@NTxQQ]"))))));
         javax.imageio.metadata.IIOMetadataNode recoveredValue28 = recoveredValue27;
         java.lang.String recoveredValue29 = "value";
         java.lang.String recoveredValue30 = java.lang.Double.toString((double)(recoveredValue18));
         ((javax.imageio.metadata.IIOMetadataNode)(recoveredValue27)).setAttribute((java.lang.String)(recoveredValue29), (java.lang.String)(recoveredValue30));
         javax.imageio.metadata.IIOMetadataNode recoveredValue34 = new javax.imageio.metadata.IIOMetadataNode((java.lang.String)((com.spire.presentation.packages.sprheb.spr_u2156__u201C_((java.lang.String)(("\u001c\u00198\b#\u001f+\u0010\u001a\u00152\u0019&/#\u0006/"))))));
         javax.imageio.metadata.IIOMetadataNode recoveredValue35 = recoveredValue34;
         java.lang.String recoveredValue36 = "value";
         java.lang.String recoveredValue37 = java.lang.Double.toString((double)(recoveredValue23));
         ((javax.imageio.metadata.IIOMetadataNode)(recoveredValue34)).setAttribute((java.lang.String)(recoveredValue36), (java.lang.String)(recoveredValue37));
         javax.imageio.metadata.IIOMetadataNode recoveredValue41 = new javax.imageio.metadata.IIOMetadataNode((java.lang.String)((com.spire.presentation.packages.sprzgp.spr_u2156__u201C_((java.lang.String)(("|BUNVXQDV"))))));
         javax.imageio.metadata.IIOMetadataNode recoveredValue42 = recoveredValue41;
         org.w3c.dom.Node recoveredValue43 = ((javax.imageio.metadata.IIOMetadataNode)(recoveredValue41)).appendChild((org.w3c.dom.Node)(recoveredValue28));
         org.w3c.dom.Node recoveredValue44 = ((javax.imageio.metadata.IIOMetadataNode)(recoveredValue42)).appendChild((org.w3c.dom.Node)(recoveredValue35));
         javax.imageio.metadata.IIOMetadataNode recoveredValue48 = new javax.imageio.metadata.IIOMetadataNode((java.lang.String)((com.spire.presentation.packages.sprheb.spr_u2156__u201C_((java.lang.String)((" \u001d<\u001d2##\u0011+\u001b/\u0015%#{Rz"))))));
         javax.imageio.metadata.IIOMetadataNode recoveredValue49 = recoveredValue48;
         org.w3c.dom.Node recoveredValue50 = ((javax.imageio.metadata.IIOMetadataNode)(recoveredValue48)).appendChild((org.w3c.dom.Node)(recoveredValue42));
         if (arg1 == null) {
            com.sun.imageio.plugins.png.PNGMetadata recoveredValue52 = new com.sun.imageio.plugins.png.PNGMetadata();
            com.sun.imageio.plugins.png.PNGMetadata recoveredValue53 = recoveredValue52;
            recoveredValue0 = (javax.imageio.metadata.IIOMetadata)(recoveredValue53);
            java.lang.String recoveredValue54 = " \u001d<\u001d2##\u0011+\u001b/\u0015%#{Rz";
            java.lang.String recoveredValue55 = com.spire.presentation.packages.sprheb.spr_u2156__u201C_((java.lang.String)(recoveredValue54));
            ((javax.imageio.metadata.IIOMetadata)(recoveredValue52)).mergeTree((java.lang.String)(recoveredValue55), (org.w3c.dom.Node)(recoveredValue49));
            return (javax.imageio.metadata.IIOMetadata)(recoveredValue53);
         } else {
            java.lang.String recoveredValue56 = "RJNJ@tQFYL]BWt\t\u0005\b";
            java.lang.String recoveredValue57 = com.spire.presentation.packages.sprzgp.spr_u2156__u201C_((java.lang.String)(recoveredValue56));
            ((javax.imageio.metadata.IIOMetadata)(arg1)).mergeTree((java.lang.String)(recoveredValue57), (org.w3c.dom.Node)(recoveredValue49));
            return (javax.imageio.metadata.IIOMetadata)(arg1);
         }
      } catch (java.lang.Exception recoveredValue58) {
         javax.imageio.metadata.IIOMetadata recoveredValue59 = recoveredValue0;
         java.lang.String recoveredValue60 = "{vl\u0018OHB\u0018F]_YOY_Y\u000bOJK\u000bVDL\u000bKJNN\\";
         java.lang.String recoveredValue61 = com.spire.presentation.packages.sprzgp.spr_u2156__u201C_((java.lang.String)(recoveredValue60));
         com.spire.presentation.packages.spramja.spr_u2536__u253D_((java.lang.String)(recoveredValue61));
         return (javax.imageio.metadata.IIOMetadata)(recoveredValue59);
      }
   }
}
