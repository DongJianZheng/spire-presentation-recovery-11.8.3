package com.spire.presentation.packages;

import java.awt.image.BufferedImage;
import java.awt.image.ColorModel;
import java.awt.image.IndexColorModel;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import javax.imageio.IIOException;
import javax.imageio.IIOImage;
import javax.imageio.ImageTypeSpecifier;
import javax.imageio.ImageWriteParam;
import javax.imageio.ImageWriter;
import javax.imageio.metadata.IIOMetadata;
import javax.imageio.spi.ImageWriterSpi;
import javax.imageio.stream.ImageOutputStream;
import javax.imageio.stream.MemoryCacheImageOutputStream;

public class spruhea extends ImageWriter {
   private ImageOutputStream spr_u2031_;

   @Override
   public IIOMetadata convertStreamMetadata(IIOMetadata iiometadata, ImageWriteParam imagewriteparam) {
      return null;
   }

   @Override
   public IIOMetadata convertImageMetadata(IIOMetadata iiometadata, ImageTypeSpecifier imagetypespecifier, ImageWriteParam imagewriteparam) {
      return null;
   }

   public static int spr_u2581__u00AC__uFEFF__u2014_/* $VF was: spr▁¬﻿— */(int i) {
      return (i & 0xFF00) > 0 ? i >> 8 & 0xFF : 0;
   }

   public spruhea(ImageWriterSpi imagewriterspi) {
      super(imagewriterspi);
   }

   @Override
   public void setOutput(Object object) {
      super.setOutput(object);
      this.spr_u2031_ = (ImageOutputStream)object;
   }

   @Override
   public IIOMetadata getDefaultStreamMetadata(ImageWriteParam imagewriteparam) {
      return null;
   }

   @Override
   public IIOMetadata getDefaultImageMetadata(ImageTypeSpecifier imagetypespecifier, ImageWriteParam imagewriteparam) {
      return null;
   }

   public static void spr_u2595__u00AC__uFEFF__u2014_/* $VF was: spr▕¬﻿— */(BufferedImage bufferedimage, InputStream inputstream, ImageOutputStream imageoutputstream, int i) {
      int j = spr_u2581__u00AC__uFEFF__u2014_/* $VF was: spr▁¬﻿— */(i);
      sprmmea sprmmea = new sprmmea(inputstream, sprmaca.spr_u2156__u201C_/* $VF was: spr⅖“ */("LH[\u0010\bORVIR"));
      sprndea sprndea = new sprndea(bufferedimage.getWidth(null), bufferedimage.getHeight(null), 16, j > 48);
      sprbeea sprbeea = new sprbeea(imageoutputstream, sprndea);
      int j1 = 0;
      sprbeea.spr_u3180__uFEFF__u2014__uFEFF__u2014_/* $VF was: sprㆀ﻿—﻿— */(false);
      sprmmea.spr_u00A7__u2013__uFEFF__u2014_/* $VF was: spr§–﻿— */(true);
      sprbeea.spr_u2579__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr╹﻿—﻿— */(sprmmea, 4);

      for (int k = 0; j1 < sprmmea.spr_u2030_.spr_u2020_; j1 = k) {
         sprnkea sprnkeax = sprmmea.spr_u00A7__u00AC__uFEFF__u2014_/* $VF was: spr§¬﻿— */(k);
         sprnkea sprnkeax__local69_18 = new sprnkea(sprndea);
         int l = j == 48 ? 3 : 4;
         byte b0 = 0;
         int i1 = 0;

         for (byte b1 = b0; b1 < sprnkeax__local69_18.spr_u2515__u00AC__uFEFF__u2014_/* $VF was: spr┕¬﻿— */().length; b1 = b0) {
            sprnkeax__local69_18.spr_u2515__u00AC__uFEFF__u2014_/* $VF was: spr┕¬﻿— */()[i1 + 0] = sprciea.spr_u253F__u2013__uFEFF__u2014_/* $VF was: spr┿–﻿— */(
               (byte)sprnkeax__local69_18.spr_u2515__u00AC__uFEFF__u2014_/* $VF was: spr┕¬﻿— */()[b0 + 0], i, false
            );
            sprnkeax__local69_18.spr_u2515__u00AC__uFEFF__u2014_/* $VF was: spr┕¬﻿— */()[i1 + 1] = sprciea.spr_u253F__u2013__uFEFF__u2014_/* $VF was: spr┿–﻿— */(
               (byte)sprnkeax__local69_18.spr_u2515__u00AC__uFEFF__u2014_/* $VF was: spr┕¬﻿— */()[b0 + 1], i, false
            );
            sprnkeax__local69_18.spr_u2515__u00AC__uFEFF__u2014_/* $VF was: spr┕¬﻿— */()[i1 + 2] = sprciea.spr_u253F__u2013__uFEFF__u2014_/* $VF was: spr┿–﻿— */(
               (byte)sprnkeax__local69_18.spr_u2515__u00AC__uFEFF__u2014_/* $VF was: spr┕¬﻿— */()[b0 + 2], i, false
            );
            if (j > 48) {
               sprnkeax__local69_18.spr_u2515__u00AC__uFEFF__u2014_/* $VF was: spr┕¬﻿— */()[i1 + 3] = sprciea.spr_u253F__u2013__uFEFF__u2014_/* $VF was: spr┿–﻿— */(
                  (byte)sprnkeax__local69_18.spr_u2515__u00AC__uFEFF__u2014_/* $VF was: spr┕¬﻿— */()[b0 + 3], i, true
               );
            }

            sprnkeax__local69_18.spr_u2515__u00AC__uFEFF__u2014_/* $VF was: spr┕¬﻿— */()[i1 + 0] = (int)(sprnkeax__local69_18.spr_u2515__u00AC__uFEFF__u2014_/* $VF was: spr┕¬﻿— */()[i1 + 0] * 65536.0 / 256.0);
            sprnkeax__local69_18.spr_u2515__u00AC__uFEFF__u2014_/* $VF was: spr┕¬﻿— */()[i1 + 1] = (int)(sprnkeax__local69_18.spr_u2515__u00AC__uFEFF__u2014_/* $VF was: spr┕¬﻿— */()[i1 + 1] * 65536.0 / 256.0);
            sprnkeax__local69_18.spr_u2515__u00AC__uFEFF__u2014_/* $VF was: spr┕¬﻿— */()[i1 + 2] = (int)(sprnkeax__local69_18.spr_u2515__u00AC__uFEFF__u2014_/* $VF was: spr┕¬﻿— */()[i1 + 2] * 65536.0 / 256.0);
            if (j > 48) {
               sprnkeax__local69_18.spr_u2515__u00AC__uFEFF__u2014_/* $VF was: spr┕¬﻿— */()[i1 + 3] = (int)(sprnkeax__local69_18.spr_u2515__u00AC__uFEFF__u2014_/* $VF was: spr┕¬﻿— */()[i1 + 3] * 65536.0 / 256.0);
            }

            b0 += 4;
            i1 += l;
         }

         sprbeea.spr_u233A__u2013__uFEFF__u2014_/* $VF was: spr⌺–﻿— */(sprnkeax__local69_18, k++);
      }

      sprbeea.spr_u2449__u2013__uFEFF__u2014_/* $VF was: spr⑉–﻿— */(sprmmea, 4);
      sprmmea.spr_u2502__u00AE_/* $VF was: spr│® */();
      sprbeea.spr_u2502__u00AE_/* $VF was: spr│® */();
   }

   @Override
   public void write(IIOMetadata iiometadata, IIOImage iioimage, ImageWriteParam imagewriteparam) throws IOException {
      if (this.spr_u2031_ == null) {
         throw new spreica(sprzyaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("G\u000f\\\n]\u000e\bG\u0015ZF\u000fD\u0016\t"));
      }

      if (iioimage == null) {
         throw new IllegalArgumentException(sprmaca.spr_u2156__u201C_/* $VF was: spr⅖“ */("UK]AY\u0006\u0001\u001b\u001cHIJP\u0007"));
      }

      BufferedImage bufferedimage;
      Object object;
      int i = (Integer)(
         (object = (bufferedimage = (BufferedImage)iioimage.getRenderedImage())
                  .getProperty(sprzyaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0018A\u000e[\nx\u0013P\u001fD")))
               .equals(BufferedImage.UndefinedProperty)
            ? bufferedimage.getColorModel().getPixelSize()
            : object
      );
      Object object1;
      int j = (Integer)(
         (object1 = bufferedimage.getProperty(sprmaca.spr_u2156__u201C_/* $VF was: spr⅖“ */("VU^YJzINK]R"))).equals(BufferedImage.UndefinedProperty) ? 0 : object1
      );
      BufferedImage bufferedimage1;
      ColorModel colormodel = (bufferedimage1 = this.spr_u2540__u00AC__uFEFF__u2014_/* $VF was: spr╀¬﻿— */(bufferedimage, i)).getColorModel();
      sprndea sprndea = new sprndea(
         bufferedimage1.getWidth(),
         bufferedimage1.getHeight(),
         colormodel.getPixelSize() / colormodel.getNumComponents(),
         colormodel.hasAlpha(),
         false,
         colormodel instanceof IndexColorModel
      );
      sprbnea sprbnea = new sprbnea(sprndea);
      IIOMetadata iiometadata1;
      spruhea spruhea;
      if ((iiometadata1 = iioimage.getMetadata()) instanceof sprbgea) {
         sprbnea = ((sprbgea)iiometadata1).spr_u2505__u2013__uFEFF__u2014_/* $VF was: spr┅–﻿— */();
         spruhea = this;
      } else {
         if (colormodel instanceof IndexColorModel) {
            this.spr_u233B__u00AC__uFEFF__u2014_/* $VF was: spr⌻¬﻿— */(sprndea, sprbnea, (IndexColorModel)colormodel);
         }

         spruhea = this;
      }

      ImageOutputStream imageoutputstream = spruhea.spr_u2031_;
      ByteArrayOutputStream bytearrayoutputstream = null;
      if (i > 32) {
         bytearrayoutputstream = new ByteArrayOutputStream();
         imageoutputstream = new MemoryCacheImageOutputStream(bytearrayoutputstream);
      }

      this.spr_u254B__u00AC__uFEFF__u2014_/* $VF was: spr╋¬﻿— */(imageoutputstream, sprndea, sprbnea, bufferedimage1);
      if (i > 32) {
         try {
            imageoutputstream.flush();
            imageoutputstream.close();
            ByteArrayInputStream bytearrayinputstream = new ByteArrayInputStream(bytearrayoutputstream.toByteArray());
            spr_u2595__u00AC__uFEFF__u2014_/* $VF was: spr▕¬﻿— */(bufferedimage1, bytearrayinputstream, this.spr_u2031_, j);
            bytearrayinputstream.close();
         } catch (IOException ioexception) {
            throw new IIOException(ioexception.getMessage(), ioexception);
         }
      }
   }

   private void spr_u233B__u00AC__uFEFF__u2014_(com.spire.presentation.packages.sprndea arg0, com.spire.presentation.packages.sprbnea arg1, java.awt.image.IndexColorModel arg2) {
      com.spire.presentation.packages.sprdfea recoveredValue1 = new com.spire.presentation.packages.sprdfea((com.spire.presentation.packages.sprndea)(arg0));
      com.spire.presentation.packages.sprdfea recoveredValue2 = recoveredValue1;
      int recoveredValue3 = ((java.awt.image.IndexColorModel)(arg2)).getMapSize();
      ((com.spire.presentation.packages.sprdfea)(recoveredValue2)).spr_u257C__u2013__uFEFF__u2014_((int)(recoveredValue3));
      int recoveredValue4 = ((java.awt.image.IndexColorModel)(arg2)).getMapSize();
      int[] recoveredValue5 = new int[recoveredValue4];
      int[] recoveredValue6 = recoveredValue5;
      ((java.awt.image.IndexColorModel)(arg2)).getRGBs((int[])(recoveredValue5));
      ((com.spire.presentation.packages.sprdfea)(recoveredValue2)).spr_u322D__u20DF__u2013__uFEFF__u2014_((int[])(recoveredValue6));
      ((com.spire.presentation.packages.sprbnea)(arg1)).spr_u25A0__uFEFF__u2014__uFEFF__u2014_((com.spire.presentation.packages.sprwkea)(recoveredValue2), (int)(2));
      return;
   }

   private java.awt.image.BufferedImage spr_u2540__u00AC__uFEFF__u2014_(java.awt.image.BufferedImage arg0, int arg1) {
      java.awt.image.ColorModel recoveredValue0 = ((java.awt.image.BufferedImage)(arg0)).getColorModel();
      java.awt.image.ColorModel recoveredValue1 = recoveredValue0;
      boolean recoveredValue2 = ((java.lang.Object)(recoveredValue0) instanceof java.awt.image.DirectColorModel);
      if ((recoveredValue2 ? 1 : 0) == 0) {
         java.awt.color.ColorSpace recoveredValue3 = ((java.awt.image.ColorModel)(recoveredValue1)).getColorSpace();
         java.awt.color.ColorSpace recoveredValue4 = recoveredValue3;
         boolean recoveredValue5 = ((java.lang.Object)(recoveredValue3) instanceof com.spire.presentation.packages.sprbrfa);
         if ((recoveredValue5 ? 1 : 0) == 0) {
            return (java.awt.image.BufferedImage)(arg0);
         } else {
            java.awt.image.ColorConvertOp recoveredValue8 = new java.awt.image.ColorConvertOp((java.awt.color.ColorSpace)(recoveredValue4), (java.awt.color.ColorSpace)((java.awt.color.ColorSpace.getInstance((int)(1004)))), (java.awt.RenderingHints)(null));
            java.awt.image.ColorConvertOp recoveredValue9 = recoveredValue8;
            java.awt.image.BufferedImage recoveredValue10 = ((java.awt.image.ColorConvertOp)(recoveredValue8)).filter((java.awt.image.BufferedImage)(arg0), (java.awt.image.BufferedImage)(null));
            java.awt.image.BufferedImage recoveredValue11 = recoveredValue10;
            return (java.awt.image.BufferedImage)(recoveredValue11);
         }
      } else {
         java.awt.image.WritableRaster recoveredValue12 = ((java.awt.image.BufferedImage)(arg0)).getRaster();
         java.awt.image.WritableRaster recoveredValue13 = recoveredValue12;
         java.awt.image.DataBuffer recoveredValue14 = ((java.awt.image.Raster)(recoveredValue12)).getDataBuffer();
         java.awt.image.DataBuffer recoveredValue15 = recoveredValue14;
         java.awt.image.DirectColorModel recoveredValue16 = (java.awt.image.DirectColorModel)((java.lang.Object)(recoveredValue1));
         java.awt.image.DirectColorModel recoveredValue17 = recoveredValue16;
         java.lang.Object recoveredValue18 = null;
         java.lang.Object recoveredValue19 = null;
         java.lang.Object recoveredValue20 = null;
         java.lang.String recoveredValue21 = "VU^YJzINK]R";
         java.lang.String recoveredValue22 = com.spire.presentation.packages.sprmaca.spr_u2156__u201C_((java.lang.String)(recoveredValue21));
         java.lang.Object recoveredValue23 = ((java.awt.image.BufferedImage)(arg0)).getProperty((java.lang.String)(recoveredValue22));
         java.lang.Object recoveredValue24 = java.awt.Image.UndefinedProperty;
         boolean recoveredValue25 = ((java.lang.Object)(recoveredValue23)).equals((java.lang.Object)(recoveredValue24));
         if ((recoveredValue25 ? 1 : 0) == 0) {
            java.lang.String recoveredValue26 = "X\u0013P\u001fD<G\bE\u001b\\";
            java.lang.String recoveredValue27 = com.spire.presentation.packages.sprzyaa.spr_u2156__u201C_((java.lang.String)(recoveredValue26));
            java.lang.Object recoveredValue28 = ((java.awt.image.BufferedImage)(arg0)).getProperty((java.lang.String)(recoveredValue27));
            java.lang.Integer recoveredValue29 = (java.lang.Integer)((java.lang.Object)(recoveredValue28));
            java.lang.Integer recoveredValue30 = (java.lang.Integer)((java.lang.Object)(recoveredValue29));
            int recoveredValue31 = ((java.lang.Integer)(recoveredValue30)).intValue();
            int recoveredValue32 = recoveredValue31;
            int recoveredValue33 = ((java.awt.image.DirectColorModel)(recoveredValue17)).getNumColorComponents();
            if (recoveredValue33 != 3) {
               java.awt.color.ColorSpace recoveredValue34 = ((java.awt.image.ColorModel)(recoveredValue1)).getColorSpace();
               java.awt.color.ColorSpace recoveredValue35 = recoveredValue34;
               boolean recoveredValue36 = ((java.lang.Object)(recoveredValue34) instanceof com.spire.presentation.packages.sprbrfa);
               if ((recoveredValue36 ? 1 : 0) == 0) {
                  return (java.awt.image.BufferedImage)(arg0);
               } else {
                  java.awt.image.ColorConvertOp recoveredValue39 = new java.awt.image.ColorConvertOp((java.awt.color.ColorSpace)(recoveredValue35), (java.awt.color.ColorSpace)((java.awt.color.ColorSpace.getInstance((int)(1004)))), (java.awt.RenderingHints)(null));
                  java.awt.image.ColorConvertOp recoveredValue40 = recoveredValue39;
                  java.awt.image.BufferedImage recoveredValue41 = ((java.awt.image.ColorConvertOp)(recoveredValue39)).filter((java.awt.image.BufferedImage)(arg0), (java.awt.image.BufferedImage)(null));
                  java.awt.image.BufferedImage recoveredValue42 = recoveredValue41;
                  return (java.awt.image.BufferedImage)(recoveredValue42);
               }
            } else {
               if (arg1 != 32) {
                  java.awt.color.ColorSpace recoveredValue43 = ((java.awt.image.ColorModel)(recoveredValue1)).getColorSpace();
                  java.awt.color.ColorSpace recoveredValue44 = recoveredValue43;
                  boolean recoveredValue45 = ((java.lang.Object)(recoveredValue43) instanceof com.spire.presentation.packages.sprbrfa);
                  if ((recoveredValue45 ? 1 : 0) == 0) {
                     return (java.awt.image.BufferedImage)(arg0);
                  } else {
                     java.awt.image.ColorConvertOp recoveredValue48 = new java.awt.image.ColorConvertOp((java.awt.color.ColorSpace)(recoveredValue44), (java.awt.color.ColorSpace)((java.awt.color.ColorSpace.getInstance((int)(1004)))), (java.awt.RenderingHints)(null));
                     java.awt.image.ColorConvertOp recoveredValue49 = recoveredValue48;
                     java.awt.image.BufferedImage recoveredValue50 = ((java.awt.image.ColorConvertOp)(recoveredValue48)).filter((java.awt.image.BufferedImage)(arg0), (java.awt.image.BufferedImage)(null));
                     java.awt.image.BufferedImage recoveredValue51 = recoveredValue50;
                     return (java.awt.image.BufferedImage)(recoveredValue51);
                  }
               } else {
                  if (recoveredValue32 != 139273) {
                     java.awt.color.ColorSpace recoveredValue52 = ((java.awt.image.ColorModel)(recoveredValue1)).getColorSpace();
                     java.awt.color.ColorSpace recoveredValue53 = recoveredValue52;
                     boolean recoveredValue54 = ((java.lang.Object)(recoveredValue52) instanceof com.spire.presentation.packages.sprbrfa);
                     if ((recoveredValue54 ? 1 : 0) == 0) {
                        return (java.awt.image.BufferedImage)(arg0);
                     } else {
                        java.awt.image.ColorConvertOp recoveredValue57 = new java.awt.image.ColorConvertOp((java.awt.color.ColorSpace)(recoveredValue53), (java.awt.color.ColorSpace)((java.awt.color.ColorSpace.getInstance((int)(1004)))), (java.awt.RenderingHints)(null));
                        java.awt.image.ColorConvertOp recoveredValue58 = recoveredValue57;
                        java.awt.image.BufferedImage recoveredValue59 = ((java.awt.image.ColorConvertOp)(recoveredValue57)).filter((java.awt.image.BufferedImage)(arg0), (java.awt.image.BufferedImage)(null));
                        java.awt.image.BufferedImage recoveredValue60 = recoveredValue59;
                        return (java.awt.image.BufferedImage)(recoveredValue60);
                     }
                  } else {
                     java.awt.image.DirectColorModel recoveredValue65 = new java.awt.image.DirectColorModel((int)(32), (int)((((java.awt.image.DirectColorModel)(recoveredValue17)).getRedMask())), (int)((((java.awt.image.DirectColorModel)(recoveredValue17)).getGreenMask())), (int)((((java.awt.image.DirectColorModel)(recoveredValue17)).getBlueMask())), (int)(-16777216));
                     java.awt.image.DirectColorModel recoveredValue66 = recoveredValue65;
                     int[] recoveredValue67 = new int[4];
                     int recoveredValue68 = ((java.awt.image.DirectColorModel)(recoveredValue66)).getRedMask();
                     recoveredValue67[0] = recoveredValue68;
                     int recoveredValue69 = ((java.awt.image.DirectColorModel)(recoveredValue66)).getGreenMask();
                     recoveredValue67[1] = recoveredValue69;
                     int recoveredValue70 = ((java.awt.image.DirectColorModel)(recoveredValue66)).getBlueMask();
                     recoveredValue67[2] = recoveredValue70;
                     int recoveredValue71 = ((java.awt.image.DirectColorModel)(recoveredValue66)).getAlphaMask();
                     recoveredValue67[3] = recoveredValue71;
                     int[] recoveredValue72 = recoveredValue67;
                     java.awt.image.SinglePixelPackedSampleModel recoveredValue76 = new java.awt.image.SinglePixelPackedSampleModel((int)(3), (int)((((java.awt.image.BufferedImage)(arg0)).getWidth())), (int)((((java.awt.image.BufferedImage)(arg0)).getHeight())), (int[])(recoveredValue72));
                     java.awt.image.SinglePixelPackedSampleModel recoveredValue77 = recoveredValue76;
                     java.awt.image.BufferedImage recoveredValue81 = new java.awt.image.BufferedImage((java.awt.image.ColorModel)(recoveredValue66), (java.awt.image.WritableRaster)((java.awt.image.Raster.createWritableRaster((java.awt.image.SampleModel)(recoveredValue77), (java.awt.image.DataBuffer)(recoveredValue15), (java.awt.Point)(null)))), (boolean)((((java.awt.image.BufferedImage)(arg0)).isAlphaPremultiplied())), (java.util.Hashtable)(null));
                     java.awt.image.BufferedImage recoveredValue82 = recoveredValue81;
                     int recoveredValue83 = 0;
                     int recoveredValue84 = (int)(recoveredValue83);
                     int recoveredValue85 = (int)(0);
                     looprecoveredValue86: while (true) {
                        int recoveredValue87 = ((java.awt.image.BufferedImage)(arg0)).getWidth();
                        if (recoveredValue85 >= recoveredValue87) {
                           java.awt.image.BufferedImage recoveredValue88 = recoveredValue82;
                           java.awt.color.ColorSpace recoveredValue89 = ((java.awt.image.ColorModel)(recoveredValue1)).getColorSpace();
                           java.awt.color.ColorSpace recoveredValue90 = recoveredValue89;
                           boolean recoveredValue91 = ((java.lang.Object)(recoveredValue89) instanceof com.spire.presentation.packages.sprbrfa);
                           if ((recoveredValue91 ? 1 : 0) == 0) {
                              return (java.awt.image.BufferedImage)(recoveredValue88);
                           } else {
                              java.awt.image.ColorConvertOp recoveredValue94 = new java.awt.image.ColorConvertOp((java.awt.color.ColorSpace)(recoveredValue90), (java.awt.color.ColorSpace)((java.awt.color.ColorSpace.getInstance((int)(1004)))), (java.awt.RenderingHints)(null));
                              java.awt.image.ColorConvertOp recoveredValue95 = recoveredValue94;
                              java.awt.image.BufferedImage recoveredValue96 = ((java.awt.image.ColorConvertOp)(recoveredValue94)).filter((java.awt.image.BufferedImage)(recoveredValue88), (java.awt.image.BufferedImage)(null));
                              java.awt.image.BufferedImage recoveredValue97 = recoveredValue96;
                              return (java.awt.image.BufferedImage)(recoveredValue97);
                           }
                        } else {
                           int recoveredValue98 = 0;
                           int recoveredValue99 = (int)(recoveredValue98);
                           int recoveredValue100 = (int)(0);
                           looprecoveredValue101: while (true) {
                              int recoveredValue102 = ((java.awt.image.BufferedImage)(arg0)).getHeight();
                              if (recoveredValue100 >= recoveredValue102) {
                                 int recoveredValue103 = recoveredValue84 + (1);
                                 int recoveredValue104 = (int)(recoveredValue103);
                                 int recoveredValue105 = (int)(recoveredValue103);
                                 recoveredValue84 = recoveredValue104;
                                 recoveredValue85 = recoveredValue105;
                                 continue looprecoveredValue86;
                              } else {
                                 int recoveredValue106 = ((java.awt.image.BufferedImage)(recoveredValue82)).getRGB((int)(recoveredValue84), (int)(recoveredValue99));
                                 int recoveredValue107 = recoveredValue99 + (1);
                                 int recoveredValue108 = (recoveredValue106 | -16777216);
                                 ((java.awt.image.BufferedImage)(recoveredValue82)).setRGB((int)(recoveredValue84), (int)(recoveredValue99), (int)(recoveredValue108));
                                 int recoveredValue109 = (int)(recoveredValue107);
                                 int recoveredValue110 = (int)(recoveredValue107);
                                 recoveredValue99 = recoveredValue109;
                                 recoveredValue100 = recoveredValue110;
                                 continue looprecoveredValue101;
                              }
                           }
                        }
                     }
                  }
               }
            }
         } else {
            java.lang.Integer recoveredValue111 = java.lang.Integer.valueOf((int)(139273));
            java.lang.Integer recoveredValue112 = (java.lang.Integer)((java.lang.Object)(recoveredValue111));
            java.lang.Integer recoveredValue113 = (java.lang.Integer)((java.lang.Object)(recoveredValue112));
            int recoveredValue114 = ((java.lang.Integer)(recoveredValue113)).intValue();
            int recoveredValue115 = recoveredValue114;
            int recoveredValue116 = ((java.awt.image.DirectColorModel)(recoveredValue17)).getNumColorComponents();
            if (recoveredValue116 != 3) {
               java.awt.color.ColorSpace recoveredValue117 = ((java.awt.image.ColorModel)(recoveredValue1)).getColorSpace();
               java.awt.color.ColorSpace recoveredValue118 = recoveredValue117;
               boolean recoveredValue119 = ((java.lang.Object)(recoveredValue117) instanceof com.spire.presentation.packages.sprbrfa);
               if ((recoveredValue119 ? 1 : 0) == 0) {
                  return (java.awt.image.BufferedImage)(arg0);
               } else {
                  java.awt.image.ColorConvertOp recoveredValue122 = new java.awt.image.ColorConvertOp((java.awt.color.ColorSpace)(recoveredValue118), (java.awt.color.ColorSpace)((java.awt.color.ColorSpace.getInstance((int)(1004)))), (java.awt.RenderingHints)(null));
                  java.awt.image.ColorConvertOp recoveredValue123 = recoveredValue122;
                  java.awt.image.BufferedImage recoveredValue124 = ((java.awt.image.ColorConvertOp)(recoveredValue122)).filter((java.awt.image.BufferedImage)(arg0), (java.awt.image.BufferedImage)(null));
                  java.awt.image.BufferedImage recoveredValue125 = recoveredValue124;
                  return (java.awt.image.BufferedImage)(recoveredValue125);
               }
            } else {
               if (arg1 != 32) {
                  java.awt.color.ColorSpace recoveredValue126 = ((java.awt.image.ColorModel)(recoveredValue1)).getColorSpace();
                  java.awt.color.ColorSpace recoveredValue127 = recoveredValue126;
                  boolean recoveredValue128 = ((java.lang.Object)(recoveredValue126) instanceof com.spire.presentation.packages.sprbrfa);
                  if ((recoveredValue128 ? 1 : 0) == 0) {
                     return (java.awt.image.BufferedImage)(arg0);
                  } else {
                     java.awt.image.ColorConvertOp recoveredValue131 = new java.awt.image.ColorConvertOp((java.awt.color.ColorSpace)(recoveredValue127), (java.awt.color.ColorSpace)((java.awt.color.ColorSpace.getInstance((int)(1004)))), (java.awt.RenderingHints)(null));
                     java.awt.image.ColorConvertOp recoveredValue132 = recoveredValue131;
                     java.awt.image.BufferedImage recoveredValue133 = ((java.awt.image.ColorConvertOp)(recoveredValue131)).filter((java.awt.image.BufferedImage)(arg0), (java.awt.image.BufferedImage)(null));
                     java.awt.image.BufferedImage recoveredValue134 = recoveredValue133;
                     return (java.awt.image.BufferedImage)(recoveredValue134);
                  }
               } else {
                  if (recoveredValue115 != 139273) {
                     java.awt.color.ColorSpace recoveredValue135 = ((java.awt.image.ColorModel)(recoveredValue1)).getColorSpace();
                     java.awt.color.ColorSpace recoveredValue136 = recoveredValue135;
                     boolean recoveredValue137 = ((java.lang.Object)(recoveredValue135) instanceof com.spire.presentation.packages.sprbrfa);
                     if ((recoveredValue137 ? 1 : 0) == 0) {
                        return (java.awt.image.BufferedImage)(arg0);
                     } else {
                        java.awt.image.ColorConvertOp recoveredValue140 = new java.awt.image.ColorConvertOp((java.awt.color.ColorSpace)(recoveredValue136), (java.awt.color.ColorSpace)((java.awt.color.ColorSpace.getInstance((int)(1004)))), (java.awt.RenderingHints)(null));
                        java.awt.image.ColorConvertOp recoveredValue141 = recoveredValue140;
                        java.awt.image.BufferedImage recoveredValue142 = ((java.awt.image.ColorConvertOp)(recoveredValue140)).filter((java.awt.image.BufferedImage)(arg0), (java.awt.image.BufferedImage)(null));
                        java.awt.image.BufferedImage recoveredValue143 = recoveredValue142;
                        return (java.awt.image.BufferedImage)(recoveredValue143);
                     }
                  } else {
                     java.awt.image.DirectColorModel recoveredValue148 = new java.awt.image.DirectColorModel((int)(32), (int)((((java.awt.image.DirectColorModel)(recoveredValue17)).getRedMask())), (int)((((java.awt.image.DirectColorModel)(recoveredValue17)).getGreenMask())), (int)((((java.awt.image.DirectColorModel)(recoveredValue17)).getBlueMask())), (int)(-16777216));
                     java.awt.image.DirectColorModel recoveredValue149 = recoveredValue148;
                     int[] recoveredValue150 = new int[4];
                     int recoveredValue151 = ((java.awt.image.DirectColorModel)(recoveredValue149)).getRedMask();
                     recoveredValue150[0] = recoveredValue151;
                     int recoveredValue152 = ((java.awt.image.DirectColorModel)(recoveredValue149)).getGreenMask();
                     recoveredValue150[1] = recoveredValue152;
                     int recoveredValue153 = ((java.awt.image.DirectColorModel)(recoveredValue149)).getBlueMask();
                     recoveredValue150[2] = recoveredValue153;
                     int recoveredValue154 = ((java.awt.image.DirectColorModel)(recoveredValue149)).getAlphaMask();
                     recoveredValue150[3] = recoveredValue154;
                     int[] recoveredValue155 = recoveredValue150;
                     java.awt.image.SinglePixelPackedSampleModel recoveredValue159 = new java.awt.image.SinglePixelPackedSampleModel((int)(3), (int)((((java.awt.image.BufferedImage)(arg0)).getWidth())), (int)((((java.awt.image.BufferedImage)(arg0)).getHeight())), (int[])(recoveredValue155));
                     java.awt.image.SinglePixelPackedSampleModel recoveredValue160 = recoveredValue159;
                     java.awt.image.BufferedImage recoveredValue164 = new java.awt.image.BufferedImage((java.awt.image.ColorModel)(recoveredValue149), (java.awt.image.WritableRaster)((java.awt.image.Raster.createWritableRaster((java.awt.image.SampleModel)(recoveredValue160), (java.awt.image.DataBuffer)(recoveredValue15), (java.awt.Point)(null)))), (boolean)((((java.awt.image.BufferedImage)(arg0)).isAlphaPremultiplied())), (java.util.Hashtable)(null));
                     java.awt.image.BufferedImage recoveredValue165 = recoveredValue164;
                     int recoveredValue166 = 0;
                     int recoveredValue167 = (int)(recoveredValue166);
                     int recoveredValue168 = (int)(0);
                     looprecoveredValue169: while (true) {
                        int recoveredValue170 = ((java.awt.image.BufferedImage)(arg0)).getWidth();
                        if (recoveredValue168 >= recoveredValue170) {
                           java.awt.image.BufferedImage recoveredValue171 = recoveredValue165;
                           java.awt.color.ColorSpace recoveredValue172 = ((java.awt.image.ColorModel)(recoveredValue1)).getColorSpace();
                           java.awt.color.ColorSpace recoveredValue173 = recoveredValue172;
                           boolean recoveredValue174 = ((java.lang.Object)(recoveredValue172) instanceof com.spire.presentation.packages.sprbrfa);
                           if ((recoveredValue174 ? 1 : 0) == 0) {
                              return (java.awt.image.BufferedImage)(recoveredValue171);
                           } else {
                              java.awt.image.ColorConvertOp recoveredValue177 = new java.awt.image.ColorConvertOp((java.awt.color.ColorSpace)(recoveredValue173), (java.awt.color.ColorSpace)((java.awt.color.ColorSpace.getInstance((int)(1004)))), (java.awt.RenderingHints)(null));
                              java.awt.image.ColorConvertOp recoveredValue178 = recoveredValue177;
                              java.awt.image.BufferedImage recoveredValue179 = ((java.awt.image.ColorConvertOp)(recoveredValue177)).filter((java.awt.image.BufferedImage)(recoveredValue171), (java.awt.image.BufferedImage)(null));
                              java.awt.image.BufferedImage recoveredValue180 = recoveredValue179;
                              return (java.awt.image.BufferedImage)(recoveredValue180);
                           }
                        } else {
                           int recoveredValue181 = 0;
                           int recoveredValue182 = (int)(recoveredValue181);
                           int recoveredValue183 = (int)(0);
                           looprecoveredValue184: while (true) {
                              int recoveredValue185 = ((java.awt.image.BufferedImage)(arg0)).getHeight();
                              if (recoveredValue183 >= recoveredValue185) {
                                 int recoveredValue186 = recoveredValue167 + (1);
                                 int recoveredValue187 = (int)(recoveredValue186);
                                 int recoveredValue188 = (int)(recoveredValue186);
                                 recoveredValue167 = recoveredValue187;
                                 recoveredValue168 = recoveredValue188;
                                 continue looprecoveredValue169;
                              } else {
                                 int recoveredValue189 = ((java.awt.image.BufferedImage)(recoveredValue165)).getRGB((int)(recoveredValue167), (int)(recoveredValue182));
                                 int recoveredValue190 = recoveredValue182 + (1);
                                 int recoveredValue191 = (recoveredValue189 | -16777216);
                                 ((java.awt.image.BufferedImage)(recoveredValue165)).setRGB((int)(recoveredValue167), (int)(recoveredValue182), (int)(recoveredValue191));
                                 int recoveredValue192 = (int)(recoveredValue190);
                                 int recoveredValue193 = (int)(recoveredValue190);
                                 recoveredValue182 = recoveredValue192;
                                 recoveredValue183 = recoveredValue193;
                                 continue looprecoveredValue184;
                              }
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private void spr_u254B__u00AC__uFEFF__u2014_(javax.imageio.stream.ImageOutputStream arg0, com.spire.presentation.packages.sprndea arg1, com.spire.presentation.packages.sprbnea arg2, java.awt.image.BufferedImage arg3) throws java.io.IOException {
      com.spire.presentation.packages.sprbeea recoveredValue1 = new com.spire.presentation.packages.sprbeea((javax.imageio.stream.ImageOutputStream)(arg0), (com.spire.presentation.packages.sprndea)(arg1));
      com.spire.presentation.packages.sprbeea recoveredValue2 = recoveredValue1;
      ((com.spire.presentation.packages.sprbeea)(recoveredValue2)).spr_u3180__uFEFF__u2014__uFEFF__u2014_((boolean)(((0 & 1) != 0)));
      ((com.spire.presentation.packages.sprbeea)(recoveredValue2)).spr_u2120__u2013__uFEFF__u2014_((com.spire.presentation.packages.sprbnea)(arg2), (int)(8));
      int recoveredValue3 = ((java.awt.image.BufferedImage)(arg3)).getWidth();
      java.awt.image.ColorModel recoveredValue4 = ((java.awt.image.BufferedImage)(arg3)).getColorModel();
      int recoveredValue5 = ((java.awt.image.ColorModel)(recoveredValue4)).getNumComponents();
      int recoveredValue6 = (recoveredValue3 * recoveredValue5);
      int[] recoveredValue7 = new int[recoveredValue6];
      int[] recoveredValue8 = recoveredValue7;
      java.awt.image.WritableRaster recoveredValue9 = ((java.awt.image.BufferedImage)(arg3)).getRaster();
      java.awt.image.WritableRaster recoveredValue10 = recoveredValue9;
      int recoveredValue11 = 0;
      int[] recoveredValue12 = (int[])(recoveredValue8);
      int recoveredValue13 = (int)(recoveredValue11);
      int recoveredValue14 = (int)(0);
      looprecoveredValue15: while (true) {
         int recoveredValue16 = ((java.awt.image.BufferedImage)(arg3)).getHeight();
         if (recoveredValue14 >= recoveredValue16) {
            ((com.spire.presentation.packages.sprbeea)(recoveredValue2)).spr_u2502__u00AE_();
            return;
         } else {
            int recoveredValue17 = ((java.awt.image.BufferedImage)(arg3)).getWidth();
            int[] recoveredValue18 = ((java.awt.image.Raster)(recoveredValue10)).getPixels((int)(0), (int)(recoveredValue13), (int)(recoveredValue17), (int)(1), (int[])(recoveredValue12));
            int[] recoveredValue19 = recoveredValue18;
            int recoveredValue20 = recoveredValue13 + (1);
            ((com.spire.presentation.packages.sprbeea)(recoveredValue2)).spr_u2243__u2013__uFEFF__u2014_((int[])(recoveredValue19), (int)(recoveredValue13));
            int[] recoveredValue21 = (int[])(recoveredValue19);
            int recoveredValue22 = (int)(recoveredValue20);
            int recoveredValue23 = (int)(recoveredValue20);
            recoveredValue12 = recoveredValue21;
            recoveredValue13 = recoveredValue22;
            recoveredValue14 = recoveredValue23;
            continue looprecoveredValue15;
         }
      }
   }
}
