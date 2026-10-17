package com.spire.presentation.packages;


import com.spire.presentation.packages.sprhlea;
import com.spire.presentation.packages.sprozz;
import com.spire.presentation.packages.sprqgo;
import com.spire.presentation.packages.sprydea;
import java.awt.TexturePaint;
import java.awt.geom.Rectangle2D;
import java.awt.AlphaComposite;
import java.awt.Color;
import java.awt.Component;
import java.awt.Graphics2D;
import java.awt.GraphicsConfiguration;
import java.awt.GraphicsEnvironment;
import java.awt.Image;
import java.awt.MediaTracker;
import java.awt.Point;
import java.awt.RenderingHints;
import java.awt.Toolkit;
import java.awt.geom.AffineTransform;
import java.awt.image.BufferedImage;
import java.awt.image.ColorModel;
import java.awt.image.ComponentSampleModel;
import java.awt.image.ConvolveOp;
import java.awt.image.DataBuffer;
import java.awt.image.DataBufferByte;
import java.awt.image.DataBufferInt;
import java.awt.image.DataBufferUShort;
import java.awt.image.FilteredImageSource;
import java.awt.image.ImageFilter;
import java.awt.image.IndexColorModel;
import java.awt.image.Kernel;
import java.awt.image.PackedColorModel;
import java.awt.image.Raster;
import java.awt.image.RenderedImage;
import java.awt.image.SampleModel;
import java.awt.image.WritableRaster;
import java.util.Hashtable;

public final class sprcjea {
   public static final Point spr_u00AE_ = new Point(0, 0);
   private static final Component spr_u00A9_ = new sprhlea();
   public static final AffineTransform spr_u2019_ = new AffineTransform();
   public static final int spr_u00B6_ = 0;
   private static final GraphicsConfiguration spr_u201C_ = spr_u2476__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr⑶﻿—﻿— */();
   public static final int spr_u2018_ = 1;
   private static boolean spr_u2020_ = true;
   private static final int spr_u2026_ = -1;
   private static MediaTracker spr_u203C_ = new MediaTracker(spr_u00A9_);
   public static final int spr_u201D_ = 3;
   public static final int spr_u2031_ = 2;

   public static java.awt.image.BufferedImage spr_u250C__uFEFF__u2014__uFEFF__u2014_(java.awt.image.BufferedImage arg0, float arg1) {
      int recoveredValue0 = (arg1 < 1.0F ? -1 : arg1 == 1.0F ? 0 : 1);
      if (recoveredValue0 > 0) {
         java.awt.image.Kernel recoveredValue1 = com.spire.presentation.packages.sprcjea.spr_u233B__uFEFF__u2014__uFEFF__u2014_((float)(arg1));
         java.awt.image.Kernel recoveredValue2 = recoveredValue1;
         java.awt.image.Kernel recoveredValue7 = new java.awt.image.Kernel((int)((((java.awt.image.Kernel)(recoveredValue2)).getHeight())), (int)((((java.awt.image.Kernel)(recoveredValue2)).getWidth())), (float[])((((java.awt.image.Kernel)(recoveredValue2)).getKernelData((float[])(null)))));
         java.awt.image.Kernel recoveredValue8 = recoveredValue7;
         int recoveredValue9 = ((java.awt.image.Kernel)(recoveredValue2)).getWidth();
         int recoveredValue10 = (recoveredValue9 / 2);
         int recoveredValue11 = ((java.awt.image.Kernel)(recoveredValue8)).getHeight();
         int recoveredValue12 = (recoveredValue11 / 2);
         java.awt.image.BufferedImage recoveredValue13 = com.spire.presentation.packages.sprcjea.spr_u2530__u2120_((java.awt.image.BufferedImage)(arg0), (int)(recoveredValue10), (int)(recoveredValue12), (int)(2));
         java.awt.image.BufferedImage recoveredValue14 = recoveredValue13;
         java.awt.image.BufferedImage recoveredValue15 = com.spire.presentation.packages.sprcjea.spr_u251E__u2120_((java.awt.image.BufferedImage)(recoveredValue13), (java.awt.image.Kernel)(recoveredValue2), (int)(1));
         java.awt.image.BufferedImage recoveredValue16 = recoveredValue15;
         java.awt.image.BufferedImage recoveredValue17 = com.spire.presentation.packages.sprcjea.spr_u251E__u2120_((java.awt.image.BufferedImage)(recoveredValue15), (java.awt.image.Kernel)(recoveredValue8), (int)(1));
         java.awt.image.BufferedImage recoveredValue18 = recoveredValue17;
         int recoveredValue19 = ((java.awt.image.Kernel)(recoveredValue2)).getWidth();
         int recoveredValue20 = (recoveredValue19 / 2);
         int recoveredValue21 = ((java.awt.image.Kernel)(recoveredValue8)).getHeight();
         int recoveredValue22 = (recoveredValue21 / 2);
         int recoveredValue23 = ((java.awt.image.BufferedImage)(arg0)).getWidth();
         int recoveredValue24 = ((java.awt.image.BufferedImage)(arg0)).getHeight();
         java.awt.image.BufferedImage recoveredValue25 = ((java.awt.image.BufferedImage)(recoveredValue17)).getSubimage((int)(recoveredValue20), (int)(recoveredValue22), (int)(recoveredValue23), (int)(recoveredValue24));
         return (java.awt.image.BufferedImage)(recoveredValue25);
      } else {
         return (java.awt.image.BufferedImage)(arg0);
      }
   }

   public static boolean spr_u3181__u2120_/* $VF was: sprㆁ℠ */(Image image) {
      Image[] aimage = new Image[1];
      boolean flag = true;
      aimage[0] = image;
      return spr_u257E__u2120_/* $VF was: spr╾℠ */(aimage, -1L);
   }

   public static BufferedImage spr_u253B__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr┻﻿—﻿— */(BufferedImage bufferedimage) {
      if (bufferedimage == null) {
         throw new IllegalArgumentException(sprozz.spr_u2156__u201C_/* $VF was: spr⅖“ */(":\u000e2\u00046Cn^s\r&\u000f?"));
      }

      ColorModel colormodel = bufferedimage.getColorModel();
      BufferedImage bufferedimage1 = new BufferedImage(
         colormodel, colormodel.createCompatibleWritableRaster(bufferedimage.getWidth(), bufferedimage.getHeight()), colormodel.isAlphaPremultiplied(), null
      );
      spr_u2542__u2120_/* $VF was: spr╂℠ */(bufferedimage1, bufferedimage);
      return bufferedimage1;
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static boolean spr_u257E__u2120_/* $VF was: spr╾℠ */(Image[] aimage, long i) {
      boolean flag = true;
      int j = aimage.length == 1 ? System.identityHashCode(aimage[0]) : System.identityHashCode(aimage);
      Image[] aimage1 = aimage;
      int k = aimage.length;

      int l;
      for (int j2 = l = 0; j2 < k; j2 = ++l) {
         Image image = aimage1[l];
         spr_u203C_.addImage(image, j);
         if (spr_u203C_.checkID(j, false)) {
            spr_u203C_.removeImage(image, j);
         }
      }

      boolean flag1 = false /* VF: Semaphore variable */;

      Image[] aimage3;
      label144: {
         label122: {
            try {
               flag1 = true;
               if (i < 0L) {
                  spr_u203C_.waitForID(j);
                  aimage3 = aimage;
                  flag1 = false;
                  break label144;
               }

               flag = spr_u203C_.waitForID(j, i);
               flag1 = false;
            } catch (InterruptedException interruptedexception) {
               flag = false;
               flag1 = false;
               break label122;
            } finally {
               if (flag1) {
                  Image[] aimage2 = aimage;
                  int i1 = aimage.length;

                  int j1;
                  for (int k1 = j1 = 0; k1 < i1; k1 = j1) {
                     Image image1 = aimage2[j1];
                     j1++;
                     spr_u203C_.removeImage(image1, j);
                  }
               }
            }

            aimage3 = aimage;
            break label144;
         }

         aimage1 = aimage;
         k = aimage.length;

         for (int l1 = l = 0; l1 < k; l1 = l) {
            Image image2 = aimage1[l];
            l++;
            spr_u203C_.removeImage(image2, j);
         }

         return flag && !spr_u203C_.isErrorID(j);
      }

      aimage1 = aimage3;
      k = aimage1.length;

      for (int i2 = l = 0; i2 < k; i2 = l) {
         Image image3 = aimage1[l];
         l++;
         spr_u203C_.removeImage(image3, j);
      }

      return flag && !spr_u203C_.isErrorID(j);
   }

   public static BufferedImage spr_u21A0__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr↠﻿—﻿— */(Image image) {
      return spr_u258B__u2120_/* $VF was: spr▋℠ */(image, null, spr_u201C_);
   }

   public static boolean spr_u2530__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr┰﻿—﻿— */(Image image, long i) {
      Image[] aimage = new Image[1];
      boolean flag = true;
      aimage[0] = image;
      return spr_u257E__u2120_/* $VF was: spr╾℠ */(aimage, i);
   }

   public static BufferedImage spr_u222E__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr∮﻿—﻿— */(BufferedImage bufferedimage, int i) {
      return spr_u251D__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr┝﻿—﻿— */(bufferedimage, i);
   }

   public static BufferedImage spr_u2019__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr’﻿—﻿— */(int i, int j, Color color) {
      return spr_u3027__u2120_/* $VF was: spr〧℠ */(i, j, -1, color);
   }

   public static boolean spr_u2581__u2120_/* $VF was: spr▁℠ */(RenderedImage renderedimage, boolean i) {
      if (renderedimage == null) {
         return false;
      }

      ColorModel colormodel;
      if (!(colormodel = renderedimage.getColorModel()).hasAlpha()) {
         return false;
      }

      if (colormodel.getTransparency() != 2 && colormodel.getTransparency() != 3) {
         return false;
      }

      Object object = null;

      int j;
      int k;
      for (int k2 = j = renderedimage.getMinTileY(); k2 < renderedimage.getNumYTiles(); k2 = ++j) {
         for (int l1 = k = renderedimage.getMinTileX(); l1 < renderedimage.getNumXTiles(); l1 = ++k) {
            Raster raster = renderedimage.getTile(k, j);
            int l = i ? Math.max(raster.getWidth() / 10, 1) : 1;
            int i1 = i ? Math.max(raster.getHeight() / 10, 1) : 1;

            int j1;
            int k1;
            for (int i2 = j1 = 0; i2 < raster.getHeight(); i2 = j1 += i1) {
               for (int j2 = k1 = 0; j2 < raster.getWidth(); j2 = k1 += l) {
                  object = raster.getDataElements(k1, j1, object);
                  if (colormodel.getAlpha(object) != 255) {
                     return true;
                  }
               }
            }
         }
      }

      return false;
   }

   public static Color spr_u06E9__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr۩﻿—﻿— */(Color color, int i) {
      return new Color((i & 0xFF) << 24 | color.getRGB() & 16777215, true);
   }

   public static BufferedImage spr_u2522__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr┢﻿—﻿— */(Image image, int i) {
      return spr_u00AE__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr®﻿—﻿— */(image, i, null);
   }

   public static java.awt.image.BufferedImage spr_u25A4__u2120_(int arg0, int arg1, int arg2, int arg3, java.awt.GraphicsConfiguration arg4) {
      boolean recoveredValue0 = com.spire.presentation.packages.sprcjea.spr_u2020_;
      if ((recoveredValue0 ? 1 : 0) == 0) {
         java.awt.image.BufferedImage recoveredValue3 = new java.awt.image.BufferedImage((int)(arg0), (int)(arg1), (int)((com.spire.presentation.packages.sprcjea.spr_u250F__u2120_((int)(arg2), (int)(arg3)))));
         return (java.awt.image.BufferedImage)(recoveredValue3);
      } else {
         if (arg2 != -1) {
            java.awt.image.BufferedImage recoveredValue6 = new java.awt.image.BufferedImage((int)(arg0), (int)(arg1), (int)((com.spire.presentation.packages.sprcjea.spr_u250F__u2120_((int)(arg2), (int)(arg3)))));
            return (java.awt.image.BufferedImage)(recoveredValue6);
         } else {
            java.awt.GraphicsEnvironment recoveredValue7 = java.awt.GraphicsEnvironment.getLocalGraphicsEnvironment();
            boolean recoveredValue8 = com.spire.presentation.packages.sprcjea.spr_u2509__u2120_((java.awt.GraphicsEnvironment)(recoveredValue7));
            if ((recoveredValue8 ? 1 : 0) == 0) {
               java.awt.image.BufferedImage recoveredValue11 = new java.awt.image.BufferedImage((int)(arg0), (int)(arg1), (int)((com.spire.presentation.packages.sprcjea.spr_u250F__u2120_((int)(arg2), (int)(arg3)))));
               return (java.awt.image.BufferedImage)(recoveredValue11);
            } else {
               java.awt.GraphicsConfiguration recoveredValue12 = com.spire.presentation.packages.sprcjea.spr_u2593__u2120_((java.awt.GraphicsConfiguration)(arg4));
               java.awt.image.BufferedImage recoveredValue13 = ((java.awt.GraphicsConfiguration)(recoveredValue12)).createCompatibleImage((int)(arg0), (int)(arg1), (int)(arg3));
               return (java.awt.image.BufferedImage)(recoveredValue13);
            }
         }
      }
   }

   public static Image spr_u2555__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr╕﻿—﻿— */(Image image, ImageFilter imagefilter) {
      FilteredImageSource filteredimagesource = new FilteredImageSource(image.getSource(), imagefilter);
      return Toolkit.getDefaultToolkit().createImage(filteredimagesource);
   }

   public static WritableRaster spr_u252F__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr┯﻿—﻿— */(BufferedImage bufferedimage, ColorModel colormodel, int i, int j) {
      if (colormodel != null && !spr_u2154__u2120_/* $VF was: spr⅔℠ */(bufferedimage.getColorModel(), colormodel)) {
         return colormodel.createCompatibleWritableRaster(i, j);
      }

      switch (bufferedimage.getType()) {
         case 0:

            SampleModel samplemodel;
            if ((samplemodel = bufferedimage.getRaster().getSampleModel()) instanceof ComponentSampleModel) {
               int[] aint2 = ((ComponentSampleModel)samplemodel).getBandOffsets();
               return Raster.createInterleavedRaster(samplemodel.getDataType(), i, j, i * aint2.length, aint2.length, aint2, null);
            }
         case 1:
         case 2:
         case 3:
         case 4:
         default:
            return bufferedimage.getColorModel().createCompatibleWritableRaster(i, j);
         case 5:
            int[] aint3 = new int[3];
            boolean flag = true;
            aint3[0] = 2;
            aint3[1] = 1;
            aint3[2] = 0;
            int[] aint1 = aint3;
            return Raster.createInterleavedRaster(0, i, j, i * 3, 3, aint1, null);
         case 6:
         case 7:
            int[] aint4 = new int[4];
            boolean flag1 = true;
            aint4[0] = 3;
            aint4[1] = 2;
            aint4[2] = 1;
            aint4[3] = 0;
            int[] aint = aint4;
            return Raster.createInterleavedRaster(0, i, j, i * 4, 4, aint, null);
      }
   }

   public static java.awt.image.BufferedImage spr_u258B__u2120_(java.awt.Image arg0, java.awt.Color arg1, java.awt.GraphicsConfiguration arg2) {
      boolean recoveredValue0 = ((java.lang.Object)(arg0) instanceof java.awt.image.BufferedImage);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (!(arg0 != null)) {
            java.lang.IllegalArgumentException recoveredValue4 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprozz.spr_u2156__u201C_((java.lang.String)((":\u000e2\u00046Cn^s\r&\u000f?"))))));
            throw recoveredValue4;
         }
         int recoveredValue5 = com.spire.presentation.packages.sprcjea.spr_u2540__u2120_((java.awt.Image)(arg0));
         int recoveredValue6 = recoveredValue5;
         int recoveredValue7 = com.spire.presentation.packages.sprcjea.spr_u2476__u2120_((java.awt.Image)(arg0));
         int recoveredValue8 = recoveredValue7;
         int recoveredValue9 = com.spire.presentation.packages.sprcjea.spr_u2536__uFEFF__u2014__uFEFF__u2014_((java.awt.Image)(arg0));
         java.awt.image.BufferedImage recoveredValue10 = com.spire.presentation.packages.sprcjea.spr_u2157__u2120_((int)(recoveredValue6), (int)(recoveredValue8), (int)(-1), (int)(recoveredValue9), (java.awt.Color)(arg1), (java.awt.GraphicsConfiguration)(arg2));
         com.spire.presentation.packages.sprcjea.spr_u2542__u2120_((java.awt.image.BufferedImage)(recoveredValue10), (java.awt.Image)(arg0));
         return (java.awt.image.BufferedImage)(recoveredValue10);
      } else {
         java.awt.image.BufferedImage recoveredValue11 = (java.awt.image.BufferedImage)((java.lang.Object)(arg0));
         java.awt.image.BufferedImage recoveredValue12 = recoveredValue11;
         int recoveredValue13 = ((java.awt.image.BufferedImage)(recoveredValue11)).getType();
         if (recoveredValue13 == 0) {
            if (!(arg0 != null)) {
               java.lang.IllegalArgumentException recoveredValue17 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprozz.spr_u2156__u201C_((java.lang.String)((":\u000e2\u00046Cn^s\r&\u000f?"))))));
               throw recoveredValue17;
            }
            int recoveredValue18 = com.spire.presentation.packages.sprcjea.spr_u2540__u2120_((java.awt.Image)(arg0));
            int recoveredValue19 = recoveredValue18;
            int recoveredValue20 = com.spire.presentation.packages.sprcjea.spr_u2476__u2120_((java.awt.Image)(arg0));
            int recoveredValue21 = recoveredValue20;
            int recoveredValue22 = com.spire.presentation.packages.sprcjea.spr_u2536__uFEFF__u2014__uFEFF__u2014_((java.awt.Image)(arg0));
            java.awt.image.BufferedImage recoveredValue23 = com.spire.presentation.packages.sprcjea.spr_u2157__u2120_((int)(recoveredValue19), (int)(recoveredValue21), (int)(-1), (int)(recoveredValue22), (java.awt.Color)(arg1), (java.awt.GraphicsConfiguration)(arg2));
            com.spire.presentation.packages.sprcjea.spr_u2542__u2120_((java.awt.image.BufferedImage)(recoveredValue23), (java.awt.Image)(arg0));
            return (java.awt.image.BufferedImage)(recoveredValue23);
         } else {
            java.awt.image.ColorModel recoveredValue24 = ((java.awt.image.BufferedImage)(recoveredValue12)).getColorModel();
            int recoveredValue25 = ((java.awt.image.BufferedImage)(recoveredValue12)).getTransparency();
            java.awt.image.ColorModel recoveredValue26 = ((java.awt.GraphicsConfiguration)(arg2)).getColorModel((int)(recoveredValue25));
            boolean recoveredValue27 = com.spire.presentation.packages.sprcjea.spr_u2154__u2120_((java.awt.image.ColorModel)(recoveredValue24), (java.awt.image.ColorModel)(recoveredValue26));
            if (!((recoveredValue27 ? 1 : 0) == 0)) {
               return (java.awt.image.BufferedImage)(recoveredValue12);
            }
            if (!(arg0 != null)) {
               java.lang.IllegalArgumentException recoveredValue31 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprozz.spr_u2156__u201C_((java.lang.String)((":\u000e2\u00046Cn^s\r&\u000f?"))))));
               throw recoveredValue31;
            }
            int recoveredValue32 = com.spire.presentation.packages.sprcjea.spr_u2540__u2120_((java.awt.Image)(arg0));
            int recoveredValue33 = recoveredValue32;
            int recoveredValue34 = com.spire.presentation.packages.sprcjea.spr_u2476__u2120_((java.awt.Image)(arg0));
            int recoveredValue35 = recoveredValue34;
            int recoveredValue36 = com.spire.presentation.packages.sprcjea.spr_u2536__uFEFF__u2014__uFEFF__u2014_((java.awt.Image)(arg0));
            java.awt.image.BufferedImage recoveredValue37 = com.spire.presentation.packages.sprcjea.spr_u2157__u2120_((int)(recoveredValue33), (int)(recoveredValue35), (int)(-1), (int)(recoveredValue36), (java.awt.Color)(arg1), (java.awt.GraphicsConfiguration)(arg2));
            com.spire.presentation.packages.sprcjea.spr_u2542__u2120_((java.awt.image.BufferedImage)(recoveredValue37), (java.awt.Image)(arg0));
            return (java.awt.image.BufferedImage)(recoveredValue37);
         }
      }
   }

   public static Color spr_u258A__u2120_/* $VF was: spr▊℠ */(Color color, Color color1) {
      return new Color(spr_u203B__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr※﻿—﻿— */(color.getRGB(), color1.getRGB()), true);
   }

   public static BufferedImage spr_u2023__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr‣﻿—﻿— */(int i, int j) {
      return spr_u25A8__u2120_/* $VF was: spr▨℠ */(i, j, -1);
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static void spr_u2542__u2120_/* $VF was: spr╂℠ */(BufferedImage bufferedimage, Image image) {
      Graphics2D graphics2d = bufferedimage.createGraphics();

      try {
         graphics2d.setComposite(AlphaComposite.Src);
         graphics2d.setRenderingHint(RenderingHints.KEY_DITHERING, RenderingHints.VALUE_DITHER_DISABLE);
         graphics2d.drawImage(image, 0, 0, null);
      } catch (Throwable throwable) {
         graphics2d.dispose();
         throw throwable;
      }

      graphics2d.dispose();
   }

   public static int spr_u203B__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr※﻿—﻿— */(int i, int j) {
      return (((i ^ j) & -16843010) >> 1) + (i & j);
   }

   public static BufferedImage spr_u3028__u2120_/* $VF was: spr〨℠ */(RenderedImage renderedimage) {
      if (renderedimage instanceof BufferedImage) {
         return (BufferedImage)renderedimage;
      }

      if (renderedimage == null) {
         throw new IllegalArgumentException(sprqgo.spr_u2156__u201C_/* $VF was: spr⅖“ */("w\u0010q\u0005q\fy\u000e8_%Bv\u0017t\u000e"));
      }

      Hashtable hashtable;
      String[] astring;
      if ((astring = renderedimage.getPropertyNames()) != null && astring.length > 0) {
         hashtable = new Hashtable(astring.length);
         String[] astring1 = astring;
         int i = astring.length;

         int j;
         for (int k = j = 0; k < i; k = j) {
            String s = astring1[j];
            j++;
            hashtable.put(s, renderedimage.getProperty(s));
         }
      } else {
         hashtable = null;
      }

      Raster raster;
      WritableRaster writableraster;
      RenderedImage renderedimage1;
      if ((raster = renderedimage.getData()) instanceof WritableRaster) {
         writableraster = (WritableRaster)raster;
         renderedimage1 = renderedimage;
      } else {
         writableraster = raster.createCompatibleWritableRaster();
         renderedimage1 = renderedimage;
         writableraster = renderedimage.copyData(writableraster);
      }

      ColorModel colormodel = renderedimage1.getColorModel();
      return new BufferedImage(colormodel, writableraster, colormodel.isAlphaPremultiplied(), hashtable);
   }

   public static int spr_u2476__u2120_/* $VF was: spr⑶℠ */(Image image) {
      int i;
      if ((i = image.getHeight(spr_u00A9_)) < 0) {
         if (!spr_u3181__u2120_/* $VF was: sprㆁ℠ */(image)) {
            return -1;
         }

         i = image.getHeight(spr_u00A9_);
      }

      return i;
   }

   public static int spr_u2540__u2120_/* $VF was: spr╀℠ */(Image image) {
      int i;
      if ((i = image.getWidth(spr_u00A9_)) < 0) {
         if (!spr_u3181__u2120_/* $VF was: sprㆁ℠ */(image)) {
            return -1;
         }

         i = image.getWidth(spr_u00A9_);
      }

      return i;
   }

   public static WritableRaster spr_u2531__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr┱﻿—﻿— */(int i, int j, Object object, ColorModel colormodel) {
      DataBuffer databuffer = null;
      WritableRaster writableraster = null;
      int k;
      WritableRaster writableraster1;
      if (object instanceof int[]) {
         int[] aint = (int[])object;
         databuffer = new DataBufferInt(aint, aint.length);
         writableraster1 = writableraster;
         k = colormodel.getNumComponents();
      } else if (object instanceof short[]) {
         short[] ashort = (short[])object;
         databuffer = new DataBufferUShort(ashort, ashort.length);
         k = ashort.length / (i * j);
         writableraster1 = writableraster;
      } else {
         if (object instanceof byte[]) {
            byte[] abyte = (byte[])object;
            databuffer = new DataBufferByte(abyte, abyte.length);
            if (colormodel instanceof IndexColorModel) {
               k = 1;
            } else {
               k = abyte.length / (i * j);
            }
         } else {
            k = -1;
            (writableraster = colormodel.createCompatibleWritableRaster(i, j)).setDataElements(0, 0, i, j, object);
         }

         writableraster1 = writableraster;
      }

      if (writableraster1 == null) {
         if (colormodel instanceof IndexColorModel && spr_u3020__u2120_/* $VF was: spr〠℠ */((IndexColorModel)colormodel)) {
            return Raster.createPackedRaster(databuffer, i, j, colormodel.getPixelSize(), spr_u00AE_);
         }

         if (colormodel instanceof PackedColorModel) {
            PackedColorModel packedcolormodel = (PackedColorModel)colormodel;
            return Raster.createPackedRaster(databuffer, i, j, i, packedcolormodel.getMasks(), spr_u00AE_);
         }

         int[] aint2 = new int[k];
         boolean flag = true;
         int[] aint1 = aint2;

         int l;
         for (int i1 = l = 0; i1 < k; i1 = l) {
            aint1[l++] = k - l;
         }

         writableraster = Raster.createInterleavedRaster(databuffer, i, j, i * k, k, aint1, spr_u00AE_);
      }

      return writableraster;
   }

   public static Color spr_u252B__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr┫﻿—﻿— */(Color color, Color color1, float f) {
      float f1 = 1.0F - f;
      return new Color(
         spr_u2525__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr┥﻿—﻿— */(color.getRed() * f1 + color1.getRed() * f),
         spr_u2525__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr┥﻿—﻿— */(color.getGreen() * f1 + color1.getGreen() * f),
         spr_u2525__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr┥﻿—﻿— */(color.getBlue() * f1 + color1.getBlue() * f),
         spr_u2525__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr┥﻿—﻿— */(color.getAlpha() * f1 + color1.getAlpha() * f)
      );
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static BufferedImage spr_u2157__u2120_/* $VF was: spr⅗℠ */(int i, int j, int k, int l, Color color, GraphicsConfiguration graphicsconfiguration) {
      int i1 = color != null ? color.getTransparency() : l;
      BufferedImage bufferedimage = spr_u25A4__u2120_/* $VF was: spr▤℠ */(i, j, k, i1, graphicsconfiguration);
      if (color != null) {
         Graphics2D graphics2d = bufferedimage.createGraphics();

         try {
            graphics2d.setComposite(AlphaComposite.Src);
            graphics2d.setColor(color);
            graphics2d.fillRect(0, 0, i, j);
         } catch (Throwable throwable) {
            graphics2d.dispose();
            throw throwable;
         }

         graphics2d.dispose();
         return bufferedimage;
      } else {
         return bufferedimage;
      }
   }

   public static BufferedImage spr_u250B__u2120_/* $VF was: spr┋℠ */(Image image) {
      if (image instanceof BufferedImage) {
         return (BufferedImage)image;
      } else if (image == null) {
         throw new IllegalArgumentException(sprozz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\f!\n4\n=\u0002?Cn^s\r&\u000f?"));
      } else {
         return new sprydea(image).spr_u2158__u2120_/* $VF was: spr⅘℠ */();
      }
   }

   public static BufferedImage spr_u2243__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr≃﻿—﻿— */(Image image, GraphicsConfiguration graphicsconfiguration) {
      return spr_u258B__u2120_/* $VF was: spr▋℠ */(image, null, graphicsconfiguration);
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static BufferedImage spr_u251D__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr┝﻿—﻿— */(RenderedImage renderedimage, int i) {
      if (renderedimage instanceof BufferedImage && ((BufferedImage)renderedimage).getType() == i) {
         return (BufferedImage)renderedimage;
      }

      if (renderedimage == null) {
         throw new IllegalArgumentException(sprozz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\f!\n4\n=\u0002?Cn^s\r&\u000f?"));
      }

      BufferedImage bufferedimage;
      Graphics2D graphics2d = (bufferedimage = spr_u2511__u2120_/* $VF was: spr┑℠ */(renderedimage.getWidth(), renderedimage.getHeight(), i, 3)).createGraphics();

      try {
         graphics2d.setComposite(AlphaComposite.Src);
         graphics2d.drawRenderedImage(renderedimage, spr_u2019_);
      } catch (Throwable throwable) {
         graphics2d.dispose();
         throw throwable;
      }

      graphics2d.dispose();
      return bufferedimage;
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static BufferedImage spr_u25A8__u2120_/* $VF was: spr▨℠ */(int i, int j, int k) {
      BufferedImage bufferedimage;
      Graphics2D graphics2d = (bufferedimage = spr_u2511__u2120_/* $VF was: spr┑℠ */(i, j, k, 3)).createGraphics();

      try {
         graphics2d.setComposite(AlphaComposite.Clear);
         graphics2d.fillRect(0, 0, i, j);
      } catch (Throwable throwable) {
         graphics2d.dispose();
         throw throwable;
      }

      graphics2d.dispose();
      return bufferedimage;
   }

   public static boolean spr_u233A__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr⌺﻿—﻿— */(Image[] aimage) {
      return spr_u257E__u2120_/* $VF was: spr╾℠ */(aimage, -1L);
   }

   public static BufferedImage spr_u253B__u2120_/* $VF was: spr┻℠ */(BufferedImage bufferedimage) {
      return spr_u250C__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr┌﻿—﻿— */(bufferedimage, 1.5F);
   }

   public static java.awt.image.BufferedImage spr_u251E__u2120_(java.awt.image.BufferedImage arg0, java.awt.image.Kernel arg1, int arg2) {
      switch (arg2) {
         case 2: case 3: {
         java.awt.image.BufferedImage recoveredValue0 = (java.awt.image.BufferedImage)(arg0);
         looprecoveredValue1: while (true) {
            if (0 != 0) {
               java.awt.image.BufferedImage recoveredValue2 = (java.awt.image.BufferedImage)(recoveredValue0);
               recoveredValue0 = recoveredValue2;
               continue looprecoveredValue1;
            } else {
               int recoveredValue3 = ((java.awt.image.Kernel)(arg1)).getWidth();
               int recoveredValue4 = (recoveredValue3 / 2);
               int recoveredValue5 = ((java.awt.image.Kernel)(arg1)).getHeight();
               int recoveredValue6 = (recoveredValue5 / 2);
               java.awt.image.BufferedImage recoveredValue7 = com.spire.presentation.packages.sprcjea.spr_u2530__u2120_((java.awt.image.BufferedImage)(recoveredValue0), (int)(recoveredValue4), (int)(recoveredValue6), (int)(arg2));
               java.awt.image.BufferedImage recoveredValue8 = recoveredValue7;
               java.awt.image.ConvolveOp recoveredValue10 = new java.awt.image.ConvolveOp((java.awt.image.Kernel)(arg1), (int)(arg2), (java.awt.RenderingHints)(null));
               java.awt.image.ConvolveOp recoveredValue11 = recoveredValue10;
               java.lang.Object recoveredValue12 = null;
               int recoveredValue13 = ((java.awt.image.BufferedImage)(recoveredValue8)).getType();
               if (recoveredValue13 != 5) {
                  java.awt.image.BufferedImage recoveredValue14 = ((java.awt.image.ConvolveOp)(recoveredValue11)).filter((java.awt.image.BufferedImage)(recoveredValue8), (java.awt.image.BufferedImage)((java.awt.image.BufferedImage)(recoveredValue12)));
                  java.awt.image.BufferedImage recoveredValue15 = recoveredValue14;
                  if (((java.lang.Object)(arg0)) == ((java.lang.Object)(recoveredValue8))) {
                     return (java.awt.image.BufferedImage)(recoveredValue15);
                  } else {
                     int recoveredValue16 = ((java.awt.image.Kernel)(arg1)).getWidth();
                     int recoveredValue17 = (recoveredValue16 / 2);
                     int recoveredValue18 = ((java.awt.image.Kernel)(arg1)).getHeight();
                     int recoveredValue19 = (recoveredValue18 / 2);
                     int recoveredValue20 = ((java.awt.image.BufferedImage)(arg0)).getWidth();
                     int recoveredValue21 = ((java.awt.image.BufferedImage)(arg0)).getHeight();
                     java.awt.image.BufferedImage recoveredValue22 = ((java.awt.image.BufferedImage)(recoveredValue15)).getSubimage((int)(recoveredValue17), (int)(recoveredValue19), (int)(recoveredValue20), (int)(recoveredValue21));
                     java.awt.image.BufferedImage recoveredValue23 = recoveredValue22;
                     return (java.awt.image.BufferedImage)(recoveredValue23);
                  }
               } else {
                  int recoveredValue24 = ((java.awt.image.BufferedImage)(arg0)).getWidth();
                  int recoveredValue25 = ((java.awt.image.BufferedImage)(arg0)).getHeight();
                  int recoveredValue26 = ((java.awt.image.BufferedImage)(arg0)).getType();
                  java.awt.image.ColorModel recoveredValue27 = ((java.awt.image.BufferedImage)(arg0)).getColorModel();
                  int recoveredValue28 = ((java.awt.image.ColorModel)(recoveredValue27)).getTransparency();
                  java.awt.image.BufferedImage recoveredValue29 = com.spire.presentation.packages.sprcjea.spr_u2511__u2120_((int)(recoveredValue24), (int)(recoveredValue25), (int)(recoveredValue26), (int)(recoveredValue28));
                  java.awt.image.BufferedImage recoveredValue30 = recoveredValue29;
                  java.awt.image.BufferedImage recoveredValue31 = ((java.awt.image.ConvolveOp)(recoveredValue11)).filter((java.awt.image.BufferedImage)(recoveredValue8), (java.awt.image.BufferedImage)(recoveredValue30));
                  java.awt.image.BufferedImage recoveredValue32 = recoveredValue31;
                  if (((java.lang.Object)(arg0)) == ((java.lang.Object)(recoveredValue8))) {
                     return (java.awt.image.BufferedImage)(recoveredValue32);
                  } else {
                     int recoveredValue33 = ((java.awt.image.Kernel)(arg1)).getWidth();
                     int recoveredValue34 = (recoveredValue33 / 2);
                     int recoveredValue35 = ((java.awt.image.Kernel)(arg1)).getHeight();
                     int recoveredValue36 = (recoveredValue35 / 2);
                     int recoveredValue37 = ((java.awt.image.BufferedImage)(arg0)).getWidth();
                     int recoveredValue38 = ((java.awt.image.BufferedImage)(arg0)).getHeight();
                     java.awt.image.BufferedImage recoveredValue39 = ((java.awt.image.BufferedImage)(recoveredValue32)).getSubimage((int)(recoveredValue34), (int)(recoveredValue36), (int)(recoveredValue37), (int)(recoveredValue38));
                     java.awt.image.BufferedImage recoveredValue40 = recoveredValue39;
                     return (java.awt.image.BufferedImage)(recoveredValue40);
                  }
               }
            }
         }
         }
         default: {
         java.awt.image.BufferedImage recoveredValue41 = arg0;
         java.awt.image.ConvolveOp recoveredValue43 = new java.awt.image.ConvolveOp((java.awt.image.Kernel)(arg1), (int)(arg2), (java.awt.RenderingHints)(null));
         java.awt.image.ConvolveOp recoveredValue44 = recoveredValue43;
         java.lang.Object recoveredValue45 = null;
         int recoveredValue46 = ((java.awt.image.BufferedImage)(recoveredValue41)).getType();
         if (recoveredValue46 != 5) {
            java.awt.image.BufferedImage recoveredValue47 = ((java.awt.image.ConvolveOp)(recoveredValue44)).filter((java.awt.image.BufferedImage)(recoveredValue41), (java.awt.image.BufferedImage)((java.awt.image.BufferedImage)(recoveredValue45)));
            java.awt.image.BufferedImage recoveredValue48 = recoveredValue47;
            if (((java.lang.Object)(arg0)) == ((java.lang.Object)(recoveredValue41))) {
               return (java.awt.image.BufferedImage)(recoveredValue48);
            } else {
               int recoveredValue49 = ((java.awt.image.Kernel)(arg1)).getWidth();
               int recoveredValue50 = (recoveredValue49 / 2);
               int recoveredValue51 = ((java.awt.image.Kernel)(arg1)).getHeight();
               int recoveredValue52 = (recoveredValue51 / 2);
               int recoveredValue53 = ((java.awt.image.BufferedImage)(arg0)).getWidth();
               int recoveredValue54 = ((java.awt.image.BufferedImage)(arg0)).getHeight();
               java.awt.image.BufferedImage recoveredValue55 = ((java.awt.image.BufferedImage)(recoveredValue48)).getSubimage((int)(recoveredValue50), (int)(recoveredValue52), (int)(recoveredValue53), (int)(recoveredValue54));
               java.awt.image.BufferedImage recoveredValue56 = recoveredValue55;
               return (java.awt.image.BufferedImage)(recoveredValue56);
            }
         } else {
            int recoveredValue57 = ((java.awt.image.BufferedImage)(arg0)).getWidth();
            int recoveredValue58 = ((java.awt.image.BufferedImage)(arg0)).getHeight();
            int recoveredValue59 = ((java.awt.image.BufferedImage)(arg0)).getType();
            java.awt.image.ColorModel recoveredValue60 = ((java.awt.image.BufferedImage)(arg0)).getColorModel();
            int recoveredValue61 = ((java.awt.image.ColorModel)(recoveredValue60)).getTransparency();
            java.awt.image.BufferedImage recoveredValue62 = com.spire.presentation.packages.sprcjea.spr_u2511__u2120_((int)(recoveredValue57), (int)(recoveredValue58), (int)(recoveredValue59), (int)(recoveredValue61));
            java.awt.image.BufferedImage recoveredValue63 = recoveredValue62;
            java.awt.image.BufferedImage recoveredValue64 = ((java.awt.image.ConvolveOp)(recoveredValue44)).filter((java.awt.image.BufferedImage)(recoveredValue41), (java.awt.image.BufferedImage)(recoveredValue63));
            java.awt.image.BufferedImage recoveredValue65 = recoveredValue64;
            if (((java.lang.Object)(arg0)) == ((java.lang.Object)(recoveredValue41))) {
               return (java.awt.image.BufferedImage)(recoveredValue65);
            } else {
               int recoveredValue66 = ((java.awt.image.Kernel)(arg1)).getWidth();
               int recoveredValue67 = (recoveredValue66 / 2);
               int recoveredValue68 = ((java.awt.image.Kernel)(arg1)).getHeight();
               int recoveredValue69 = (recoveredValue68 / 2);
               int recoveredValue70 = ((java.awt.image.BufferedImage)(arg0)).getWidth();
               int recoveredValue71 = ((java.awt.image.BufferedImage)(arg0)).getHeight();
               java.awt.image.BufferedImage recoveredValue72 = ((java.awt.image.BufferedImage)(recoveredValue65)).getSubimage((int)(recoveredValue67), (int)(recoveredValue69), (int)(recoveredValue70), (int)(recoveredValue71));
               java.awt.image.BufferedImage recoveredValue73 = recoveredValue72;
               return (java.awt.image.BufferedImage)(recoveredValue73);
            }
         }
         }
      }
   }

   public static BufferedImage spr_u3027__u2120_/* $VF was: spr〧℠ */(int i, int j, int k, Color color) {
      return spr_u2157__u2120_/* $VF was: spr⅗℠ */(i, j, k, 1, color, spr_u201C_);
   }

   private static int spr_u2525__uFEFF__u2014__uFEFF__u2014_(float arg0) {
      return (int)arg0;
   }

   private static BufferedImage spr_u2511__u2120_(int arg0, int arg1, int arg2, int arg3) {
      return spr_u25A4__u2120_(arg0, arg1, arg2, arg3, spr_u201C_);
   }


   private static java.awt.GraphicsConfiguration spr_u2593__u2120_(java.awt.GraphicsConfiguration arg0) {
      if (arg0 == null) {
         java.awt.GraphicsConfiguration recoveredValue0 = com.spire.presentation.packages.sprcjea.spr_u201C_;
         return (java.awt.GraphicsConfiguration)(recoveredValue0);
      } else {
         return (java.awt.GraphicsConfiguration)(arg0);
      }
   }

   private static int spr_u2536__uFEFF__u2014__uFEFF__u2014_(java.awt.Image arg0) {
      boolean recoveredValue0 = (arg0 instanceof java.awt.image.BufferedImage);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         return (int)(1);
      } else {
         java.awt.image.BufferedImage recoveredValue1 = (java.awt.image.BufferedImage)(arg0);
         int recoveredValue2 = ((java.awt.image.BufferedImage)(recoveredValue1)).getTransparency();
         return (int)(recoveredValue2);
      }
   }

   private static boolean spr_u3020__u2120_(java.awt.image.IndexColorModel arg0) {
      int recoveredValue0 = ((java.awt.image.IndexColorModel)(arg0)).getPixelSize();
      if (recoveredValue0 == 1) {
         return ((1 & 1) != 0);
      } else {
         int recoveredValue1 = ((java.awt.image.IndexColorModel)(arg0)).getPixelSize();
         if (recoveredValue1 == 2) {
            return ((1 & 1) != 0);
         } else {
            int recoveredValue2 = ((java.awt.image.IndexColorModel)(arg0)).getPixelSize();
            if (recoveredValue2 != 4) {
               return ((0 & 1) != 0);
            } else {
               return ((1 & 1) != 0);
            }
         }
      }
   }

   private static java.awt.image.BufferedImage spr_u00AE__uFEFF__u2014__uFEFF__u2014_(java.awt.Image arg0, int arg1, java.awt.image.IndexColorModel arg2) {
      boolean recoveredValue0 = ((java.lang.Object)(arg0) instanceof java.awt.image.BufferedImage);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (!(arg0 != null)) {
            java.lang.IllegalArgumentException recoveredValue4 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprqgo.spr_u2156__u201C_((java.lang.String)(("w\u0010q\u0005q\fy\u000e8_%Bv\u0017t\u000e"))))));
            throw recoveredValue4;
         }
         if (arg2 != null) {
            java.awt.image.BufferedImage recoveredValue8 = new java.awt.image.BufferedImage((int)((com.spire.presentation.packages.sprcjea.spr_u2540__u2120_((java.awt.Image)(arg0)))), (int)((com.spire.presentation.packages.sprcjea.spr_u2476__u2120_((java.awt.Image)(arg0)))), (int)(arg1), (java.awt.image.IndexColorModel)(arg2));
            java.awt.image.BufferedImage recoveredValue9 = recoveredValue8;
            com.spire.presentation.packages.sprcjea.spr_u2542__u2120_((java.awt.image.BufferedImage)(recoveredValue8), (java.awt.Image)(arg0));
            return (java.awt.image.BufferedImage)(recoveredValue9);
         } else {
            int recoveredValue10 = com.spire.presentation.packages.sprcjea.spr_u2540__u2120_((java.awt.Image)(arg0));
            int recoveredValue11 = com.spire.presentation.packages.sprcjea.spr_u2476__u2120_((java.awt.Image)(arg0));
            java.awt.image.BufferedImage recoveredValue12 = com.spire.presentation.packages.sprcjea.spr_u2511__u2120_((int)(recoveredValue10), (int)(recoveredValue11), (int)(arg1), (int)(3));
            java.awt.image.BufferedImage recoveredValue13 = recoveredValue12;
            com.spire.presentation.packages.sprcjea.spr_u2542__u2120_((java.awt.image.BufferedImage)(recoveredValue12), (java.awt.Image)(arg0));
            return (java.awt.image.BufferedImage)(recoveredValue13);
         }
      } else {
         java.awt.image.BufferedImage recoveredValue14 = (java.awt.image.BufferedImage)((java.lang.Object)(arg0));
         int recoveredValue15 = ((java.awt.image.BufferedImage)(recoveredValue14)).getType();
         if (recoveredValue15 != arg1) {
            if (!(arg0 != null)) {
               java.lang.IllegalArgumentException recoveredValue19 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprqgo.spr_u2156__u201C_((java.lang.String)(("w\u0010q\u0005q\fy\u000e8_%Bv\u0017t\u000e"))))));
               throw recoveredValue19;
            }
            if (arg2 != null) {
               java.awt.image.BufferedImage recoveredValue23 = new java.awt.image.BufferedImage((int)((com.spire.presentation.packages.sprcjea.spr_u2540__u2120_((java.awt.Image)(arg0)))), (int)((com.spire.presentation.packages.sprcjea.spr_u2476__u2120_((java.awt.Image)(arg0)))), (int)(arg1), (java.awt.image.IndexColorModel)(arg2));
               java.awt.image.BufferedImage recoveredValue24 = recoveredValue23;
               com.spire.presentation.packages.sprcjea.spr_u2542__u2120_((java.awt.image.BufferedImage)(recoveredValue23), (java.awt.Image)(arg0));
               return (java.awt.image.BufferedImage)(recoveredValue24);
            } else {
               int recoveredValue25 = com.spire.presentation.packages.sprcjea.spr_u2540__u2120_((java.awt.Image)(arg0));
               int recoveredValue26 = com.spire.presentation.packages.sprcjea.spr_u2476__u2120_((java.awt.Image)(arg0));
               java.awt.image.BufferedImage recoveredValue27 = com.spire.presentation.packages.sprcjea.spr_u2511__u2120_((int)(recoveredValue25), (int)(recoveredValue26), (int)(arg1), (int)(3));
               java.awt.image.BufferedImage recoveredValue28 = recoveredValue27;
               com.spire.presentation.packages.sprcjea.spr_u2542__u2120_((java.awt.image.BufferedImage)(recoveredValue27), (java.awt.Image)(arg0));
               return (java.awt.image.BufferedImage)(recoveredValue28);
            }
         } else {
            if (arg2 == null) {
               java.awt.image.BufferedImage recoveredValue29 = (java.awt.image.BufferedImage)((java.lang.Object)(arg0));
               return (java.awt.image.BufferedImage)(recoveredValue29);
            } else {
               java.awt.image.BufferedImage recoveredValue30 = (java.awt.image.BufferedImage)((java.lang.Object)(arg0));
               java.awt.image.ColorModel recoveredValue31 = ((java.awt.image.BufferedImage)(recoveredValue30)).getColorModel();
               boolean recoveredValue32 = com.spire.presentation.packages.sprcjea.spr_u2154__u2120_((java.awt.image.ColorModel)(recoveredValue31), (java.awt.image.ColorModel)(arg2));
               if (!((recoveredValue32 ? 1 : 0) == 0)) {
                  java.awt.image.BufferedImage recoveredValue33 = (java.awt.image.BufferedImage)((java.lang.Object)(arg0));
                  return (java.awt.image.BufferedImage)(recoveredValue33);
               }
               if (!(arg0 != null)) {
                  java.lang.IllegalArgumentException recoveredValue37 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprqgo.spr_u2156__u201C_((java.lang.String)(("w\u0010q\u0005q\fy\u000e8_%Bv\u0017t\u000e"))))));
                  throw recoveredValue37;
               }
               if (arg2 != null) {
                  java.awt.image.BufferedImage recoveredValue41 = new java.awt.image.BufferedImage((int)((com.spire.presentation.packages.sprcjea.spr_u2540__u2120_((java.awt.Image)(arg0)))), (int)((com.spire.presentation.packages.sprcjea.spr_u2476__u2120_((java.awt.Image)(arg0)))), (int)(arg1), (java.awt.image.IndexColorModel)(arg2));
                  java.awt.image.BufferedImage recoveredValue42 = recoveredValue41;
                  com.spire.presentation.packages.sprcjea.spr_u2542__u2120_((java.awt.image.BufferedImage)(recoveredValue41), (java.awt.Image)(arg0));
                  return (java.awt.image.BufferedImage)(recoveredValue42);
               } else {
                  int recoveredValue43 = com.spire.presentation.packages.sprcjea.spr_u2540__u2120_((java.awt.Image)(arg0));
                  int recoveredValue44 = com.spire.presentation.packages.sprcjea.spr_u2476__u2120_((java.awt.Image)(arg0));
                  java.awt.image.BufferedImage recoveredValue45 = com.spire.presentation.packages.sprcjea.spr_u2511__u2120_((int)(recoveredValue43), (int)(recoveredValue44), (int)(arg1), (int)(3));
                  java.awt.image.BufferedImage recoveredValue46 = recoveredValue45;
                  com.spire.presentation.packages.sprcjea.spr_u2542__u2120_((java.awt.image.BufferedImage)(recoveredValue45), (java.awt.Image)(arg0));
                  return (java.awt.image.BufferedImage)(recoveredValue46);
               }
            }
         }
      }
   }

   private static boolean spr_u2154__u2120_(java.awt.image.ColorModel arg0, java.awt.image.ColorModel arg1) {
      if (((java.lang.Object)(arg0)) != ((java.lang.Object)(arg1))) {
         boolean recoveredValue0 = ((java.awt.image.ColorModel)(arg0)).equals((java.lang.Object)(arg1));
         if ((recoveredValue0 ? 1 : 0) != 0) {
            boolean recoveredValue1 = (arg0 instanceof java.awt.image.IndexColorModel);
            if ((recoveredValue1 ? 1 : 0) == 0) {
               return ((1 & 1) != 0);
            } else {
               java.awt.image.IndexColorModel recoveredValue2 = (java.awt.image.IndexColorModel)(arg0);
               java.awt.image.IndexColorModel recoveredValue3 = recoveredValue2;
               java.awt.image.IndexColorModel recoveredValue4 = (java.awt.image.IndexColorModel)(arg1);
               java.awt.image.IndexColorModel recoveredValue5 = recoveredValue4;
               int recoveredValue6 = ((java.awt.image.IndexColorModel)(recoveredValue3)).getMapSize();
               int recoveredValue7 = recoveredValue6;
               int recoveredValue8 = ((java.awt.image.IndexColorModel)(recoveredValue4)).getMapSize();
               int recoveredValue9 = recoveredValue8;
               if (recoveredValue7 == recoveredValue9) {
                  int recoveredValue10 = 0;
                  int recoveredValue11 = (int)(recoveredValue10);
                  int recoveredValue12 = (int)(0);
                  looprecoveredValue13: while (true) {
                     if (recoveredValue12 >= recoveredValue7) {
                        return ((1 & 1) != 0);
                     } else {
                        int recoveredValue14 = ((java.awt.image.IndexColorModel)(recoveredValue3)).getRGB((int)(recoveredValue11));
                        int recoveredValue15 = ((java.awt.image.IndexColorModel)(recoveredValue5)).getRGB((int)(recoveredValue11));
                        if (recoveredValue14 == recoveredValue15) {
                           int recoveredValue16 = recoveredValue11 + (1);
                           int recoveredValue17 = (int)(recoveredValue16);
                           int recoveredValue18 = (int)(recoveredValue16);
                           recoveredValue11 = recoveredValue17;
                           recoveredValue12 = recoveredValue18;
                           continue looprecoveredValue13;
                        } else {
                           return ((0 & 1) != 0);
                        }
                     }
                  }
               } else {
                  return ((0 & 1) != 0);
               }
            }
         } else {
            return ((0 & 1) != 0);
         }
      } else {
         return ((1 & 1) != 0);
      }
   }

   private static java.awt.image.Kernel spr_u233B__uFEFF__u2014__uFEFF__u2014_(float arg0) {
      double recoveredValue0 = (double)(arg0);
      double recoveredValue1 = java.lang.Math.ceil((double)(recoveredValue0));
      int recoveredValue2 = (int)(recoveredValue1);
      int recoveredValue3 = recoveredValue2;
      int recoveredValue4 = (recoveredValue2 * 2);
      int recoveredValue5 = (recoveredValue4 + 1);
      int recoveredValue6 = recoveredValue5;
      float[] recoveredValue7 = new float[recoveredValue5];
      float[] recoveredValue8 = recoveredValue7;
      float recoveredValue9 = (arg0 / 3.0F);
      float recoveredValue10 = recoveredValue9;
      float recoveredValue11 = (2.0F * recoveredValue10);
      float recoveredValue12 = (recoveredValue11 * recoveredValue10);
      float recoveredValue13 = recoveredValue12;
      double recoveredValue14 = (double)(recoveredValue10);
      double recoveredValue15 = (6.283185307179586D * recoveredValue14);
      float recoveredValue16 = (float)(recoveredValue15);
      double recoveredValue17 = (double)(recoveredValue16);
      double recoveredValue18 = java.lang.Math.sqrt((double)(recoveredValue17));
      float recoveredValue19 = (float)(recoveredValue18);
      float recoveredValue20 = recoveredValue19;
      float recoveredValue21 = (arg0 * arg0);
      float recoveredValue22 = recoveredValue21;
      float recoveredValue23 = 0.0F;
      int recoveredValue24 = 0;
      int recoveredValue25 = -(recoveredValue3);
      int recoveredValue26 = recoveredValue25;
      float recoveredValue27 = (float)(recoveredValue23);
      int recoveredValue28 = (int)(recoveredValue24);
      int recoveredValue29 = (int)(recoveredValue26);
      int recoveredValue30 = (int)(recoveredValue25);
      looprecoveredValue31: while (true) {
         if (recoveredValue30 > recoveredValue3) {
            int recoveredValue32 = 0;
            int recoveredValue33 = (int)(recoveredValue32);
            int recoveredValue34 = (int)(0);
            looprecoveredValue35: while (true) {
               if (recoveredValue34 >= recoveredValue6) {
                  java.awt.image.Kernel recoveredValue37 = new java.awt.image.Kernel((int)(recoveredValue6), (int)(1), (float[])(recoveredValue8));
                  return (java.awt.image.Kernel)(recoveredValue37);
               } else {
                  float recoveredValue38 = recoveredValue8[recoveredValue33];
                  float recoveredValue39 = (recoveredValue38 / recoveredValue27);
                  int recoveredValue40 = recoveredValue33 + (1);
                  recoveredValue8[recoveredValue33] = recoveredValue39;
                  int recoveredValue41 = (int)(recoveredValue40);
                  int recoveredValue42 = (int)(recoveredValue40);
                  recoveredValue33 = recoveredValue41;
                  recoveredValue34 = recoveredValue42;
                  continue looprecoveredValue35;
               }
            }
         } else {
            int recoveredValue43 = (recoveredValue29 * recoveredValue29);
            float recoveredValue44 = (float)(recoveredValue43);
            float recoveredValue45 = recoveredValue44;
            int recoveredValue46 = (recoveredValue44 > recoveredValue22 ? 1 : recoveredValue44 == recoveredValue22 ? 0 : -1);
            if (recoveredValue46 <= 0) {
               float recoveredValue47 = -(recoveredValue45);
               float recoveredValue48 = (recoveredValue47 / recoveredValue13);
               double recoveredValue49 = (double)(recoveredValue48);
               double recoveredValue50 = java.lang.Math.exp((double)(recoveredValue49));
               float recoveredValue51 = (float)(recoveredValue50);
               float recoveredValue52 = (recoveredValue51 / recoveredValue20);
               recoveredValue8[recoveredValue28] = recoveredValue52;
               int recoveredValue53 = recoveredValue28 + (1);
               float recoveredValue54 = recoveredValue8[recoveredValue28];
               float recoveredValue55 = (recoveredValue27 + recoveredValue54);
               float recoveredValue56 = recoveredValue55;
               int recoveredValue57 = recoveredValue29 + (1);
               float recoveredValue58 = (float)(recoveredValue56);
               int recoveredValue59 = (int)(recoveredValue53);
               int recoveredValue60 = (int)(recoveredValue57);
               int recoveredValue61 = (int)(recoveredValue57);
               recoveredValue27 = recoveredValue58;
               recoveredValue28 = recoveredValue59;
               recoveredValue29 = recoveredValue60;
               recoveredValue30 = recoveredValue61;
               continue looprecoveredValue31;
            } else {
               recoveredValue8[recoveredValue28] = 0.0F;
               int recoveredValue62 = recoveredValue28 + (1);
               float recoveredValue63 = recoveredValue8[recoveredValue28];
               float recoveredValue64 = (recoveredValue27 + recoveredValue63);
               float recoveredValue65 = recoveredValue64;
               int recoveredValue66 = recoveredValue29 + (1);
               float recoveredValue67 = (float)(recoveredValue65);
               int recoveredValue68 = (int)(recoveredValue62);
               int recoveredValue69 = (int)(recoveredValue66);
               int recoveredValue70 = (int)(recoveredValue66);
               recoveredValue27 = recoveredValue67;
               recoveredValue28 = recoveredValue68;
               recoveredValue29 = recoveredValue69;
               recoveredValue30 = recoveredValue70;
               continue looprecoveredValue31;
            }
         }
      }
   }

   private static int spr_u250F__u2120_(int arg0, int arg1) {
      if (!(arg0 == -1)) {
         return (int)(arg0);
      }
      switch (arg1) {
         case 1: {
         int recoveredValue0 = (int)(1);
         looprecoveredValue1: while (true) {
            if (0 != 0) {
               int recoveredValue2 = (int)(recoveredValue0);
               recoveredValue0 = recoveredValue2;
               continue looprecoveredValue1;
            } else {
               return (int)(recoveredValue0);
            }
         }
         }
         case 2: case 3: {
         return (int)(2);
         }
         default: {
         java.lang.IllegalArgumentException recoveredValue11 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprqgo.spr_u2156__u201C_((java.lang.String)(("7v\tv\ro\f8\u0016j\u0003v\u0011h\u0003j\u0007v\u0001aBl\u001bh\u0007\"B"))))))))).append((int)(arg1))))).toString())));
         throw recoveredValue11;
         }
      }
   }

   private static java.awt.GraphicsConfiguration spr_u2476__uFEFF__u2014__uFEFF__u2014_() {
      try {
         java.awt.GraphicsEnvironment recoveredValue0 = java.awt.GraphicsEnvironment.getLocalGraphicsEnvironment();
         java.awt.GraphicsEnvironment recoveredValue1 = recoveredValue0;
         boolean recoveredValue2 = ((java.awt.GraphicsEnvironment)(recoveredValue0)).isHeadlessInstance();
         if ((recoveredValue2 ? 1 : 0) != 0) {
            return (java.awt.GraphicsConfiguration)(null);
         } else {
            java.awt.GraphicsDevice recoveredValue3 = ((java.awt.GraphicsEnvironment)(recoveredValue1)).getDefaultScreenDevice();
            java.awt.GraphicsConfiguration recoveredValue4 = ((java.awt.GraphicsDevice)(recoveredValue3)).getDefaultConfiguration();
            return (java.awt.GraphicsConfiguration)(recoveredValue4);
         }
      } catch (java.lang.LinkageError recoveredValue5) {
         com.spire.presentation.packages.sprcjea.spr_u2020_ = ((0 & 1) != 0);
         return (java.awt.GraphicsConfiguration)(null);
      }
   }

   private static boolean spr_u2509__u2120_(java.awt.GraphicsEnvironment arg0) {
      try {
         boolean recoveredValue0 = ((java.awt.GraphicsEnvironment)(arg0)).isHeadlessInstance();
         if ((recoveredValue0 ? 1 : 0) != 0) {
            return ((0 & 1) != 0);
         } else {
            return ((1 & 1) != 0);
         }
      } catch (java.lang.LinkageError recoveredValue1) {
         com.spire.presentation.packages.sprcjea.spr_u2020_ = ((0 & 1) != 0);
         return ((0 & 1) != 0);
      }
   }

   private static java.awt.image.BufferedImage spr_u2530__u2120_(java.awt.image.BufferedImage arg0, int arg1, int arg2, int arg3) {
      int recoveredValue0 = ((java.awt.image.BufferedImage)(arg0)).getWidth();
      int recoveredValue1 = recoveredValue0;
      int recoveredValue2 = ((java.awt.image.BufferedImage)(arg0)).getHeight();
      int recoveredValue3 = recoveredValue2;
      java.awt.image.ColorModel recoveredValue4 = ((java.awt.image.BufferedImage)(arg0)).getColorModel();
      java.awt.image.ColorModel recoveredValue5 = recoveredValue4;
      int recoveredValue6 = (2 * arg1);
      int recoveredValue7 = (recoveredValue1 + recoveredValue6);
      int recoveredValue8 = (2 * arg2);
      int recoveredValue9 = (recoveredValue3 + recoveredValue8);
      java.awt.image.WritableRaster recoveredValue10 = ((java.awt.image.ColorModel)(recoveredValue4)).createCompatibleWritableRaster((int)(recoveredValue7), (int)(recoveredValue9));
      java.awt.image.WritableRaster recoveredValue11 = recoveredValue10;
      java.awt.image.BufferedImage recoveredValue14 = new java.awt.image.BufferedImage((java.awt.image.ColorModel)(recoveredValue5), (java.awt.image.WritableRaster)(recoveredValue11), (boolean)((((java.awt.image.ColorModel)(recoveredValue5)).isAlphaPremultiplied())), (java.util.Hashtable)(null));
      java.awt.image.BufferedImage recoveredValue15 = recoveredValue14;
      java.awt.Graphics2D recoveredValue16 = ((java.awt.image.BufferedImage)(recoveredValue14)).createGraphics();
      java.awt.Graphics2D recoveredValue17 = recoveredValue16;
      java.awt.Graphics2D recoveredValue82;
      tryExitrecoveredValue18: {
try {
         java.awt.AlphaComposite recoveredValue19 = java.awt.AlphaComposite.Src;
         ((java.awt.Graphics2D)(recoveredValue17)).setComposite((java.awt.Composite)(recoveredValue19));
         java.awt.RenderingHints.Key recoveredValue20 = java.awt.RenderingHints.KEY_DITHERING;
         java.lang.Object recoveredValue21 = java.awt.RenderingHints.VALUE_DITHER_DISABLE;
         ((java.awt.Graphics2D)(recoveredValue17)).setRenderingHint((java.awt.RenderingHints.Key)(recoveredValue20), (java.lang.Object)(recoveredValue21));
         boolean recoveredValue22 = ((java.awt.Graphics2D)(recoveredValue17)).drawImage((java.awt.Image)(arg0), (int)(arg1), (int)(arg2), (java.awt.image.ImageObserver)(null));
         switch ((int)(arg3)) {
            case 2: {
            java.awt.Graphics2D recoveredValue23 = (java.awt.Graphics2D)(recoveredValue17);
            looprecoveredValue24: while (true) {
               if (0 != 0) {
                  java.awt.Graphics2D recoveredValue25 = (java.awt.Graphics2D)(recoveredValue23);
                  recoveredValue23 = recoveredValue25;
                  continue looprecoveredValue24;
               } else {
                  int recoveredValue26 = (arg1 + recoveredValue1);
                  boolean recoveredValue27 = ((java.awt.Graphics2D)(recoveredValue23)).drawImage((java.awt.Image)(arg0), (int)(arg1), (int)(0), (int)(recoveredValue26), (int)(arg2), (int)(0), (int)(0), (int)(recoveredValue1), (int)(1), (java.awt.image.ImageObserver)(null));
                  int recoveredValue28 = -(recoveredValue1);
                  int recoveredValue29 = (recoveredValue28 + arg1);
                  int recoveredValue30 = (recoveredValue3 + arg2);
                  boolean recoveredValue31 = ((java.awt.Graphics2D)(recoveredValue17)).drawImage((java.awt.Image)(arg0), (int)(recoveredValue29), (int)(arg2), (int)(arg1), (int)(recoveredValue30), (int)(0), (int)(0), (int)(1), (int)(recoveredValue3), (java.awt.image.ImageObserver)(null));
                  int recoveredValue32 = (recoveredValue1 + arg1);
                  int recoveredValue33 = (2 * arg1);
                  int recoveredValue34 = (recoveredValue33 + recoveredValue1);
                  int recoveredValue35 = (recoveredValue3 + arg2);
                  int recoveredValue36 = (recoveredValue1 - 1);
                  boolean recoveredValue37 = ((java.awt.Graphics2D)(recoveredValue17)).drawImage((java.awt.Image)(arg0), (int)(recoveredValue32), (int)(arg2), (int)(recoveredValue34), (int)(recoveredValue35), (int)(recoveredValue36), (int)(0), (int)(recoveredValue1), (int)(recoveredValue3), (java.awt.image.ImageObserver)(null));
                  int recoveredValue38 = (arg2 + recoveredValue3);
                  int recoveredValue39 = (arg1 + recoveredValue1);
                  int recoveredValue40 = (2 * arg2);
                  int recoveredValue41 = (recoveredValue40 + recoveredValue3);
                  int recoveredValue42 = (recoveredValue3 - 1);
                  boolean recoveredValue43 = ((java.awt.Graphics2D)(recoveredValue17)).drawImage((java.awt.Image)(arg0), (int)(arg1), (int)(recoveredValue38), (int)(recoveredValue39), (int)(recoveredValue41), (int)(0), (int)(recoveredValue42), (int)(recoveredValue1), (int)(recoveredValue3), (java.awt.image.ImageObserver)(null));
                  recoveredValue82 = (java.awt.Graphics2D)(recoveredValue23);
                  break tryExitrecoveredValue18;
               }
            }
            }
            case 3: {
            int recoveredValue45 = -(recoveredValue1);
            int recoveredValue46 = (recoveredValue45 + arg1);
            int recoveredValue47 = -(recoveredValue3);
            int recoveredValue48 = (recoveredValue47 + arg2);
            boolean recoveredValue49 = ((java.awt.Graphics2D)(recoveredValue17)).drawImage((java.awt.Image)(arg0), (int)(recoveredValue46), (int)(recoveredValue48), (java.awt.image.ImageObserver)(null));
            int recoveredValue50 = -(recoveredValue3);
            int recoveredValue51 = (recoveredValue50 + arg2);
            boolean recoveredValue52 = ((java.awt.Graphics2D)(recoveredValue17)).drawImage((java.awt.Image)(arg0), (int)(arg1), (int)(recoveredValue51), (java.awt.image.ImageObserver)(null));
            int recoveredValue53 = (recoveredValue1 + arg1);
            int recoveredValue54 = -(recoveredValue3);
            int recoveredValue55 = (recoveredValue54 + arg2);
            boolean recoveredValue56 = ((java.awt.Graphics2D)(recoveredValue17)).drawImage((java.awt.Image)(arg0), (int)(recoveredValue53), (int)(recoveredValue55), (java.awt.image.ImageObserver)(null));
            int recoveredValue57 = -(recoveredValue1);
            int recoveredValue58 = (recoveredValue57 + arg1);
            boolean recoveredValue59 = ((java.awt.Graphics2D)(recoveredValue17)).drawImage((java.awt.Image)(arg0), (int)(recoveredValue58), (int)(arg2), (java.awt.image.ImageObserver)(null));
            int recoveredValue60 = (recoveredValue1 + arg1);
            boolean recoveredValue61 = ((java.awt.Graphics2D)(recoveredValue17)).drawImage((java.awt.Image)(arg0), (int)(recoveredValue60), (int)(arg2), (java.awt.image.ImageObserver)(null));
            int recoveredValue62 = -(recoveredValue1);
            int recoveredValue63 = (recoveredValue62 + arg1);
            int recoveredValue64 = (recoveredValue3 + arg2);
            boolean recoveredValue65 = ((java.awt.Graphics2D)(recoveredValue17)).drawImage((java.awt.Image)(arg0), (int)(recoveredValue63), (int)(recoveredValue64), (java.awt.image.ImageObserver)(null));
            int recoveredValue66 = (recoveredValue3 + arg2);
            boolean recoveredValue67 = ((java.awt.Graphics2D)(recoveredValue17)).drawImage((java.awt.Image)(arg0), (int)(arg1), (int)(recoveredValue66), (java.awt.image.ImageObserver)(null));
            int recoveredValue68 = (recoveredValue1 + arg1);
            int recoveredValue69 = (recoveredValue3 + arg2);
            boolean recoveredValue70 = ((java.awt.Graphics2D)(recoveredValue17)).drawImage((java.awt.Image)(arg0), (int)(recoveredValue68), (int)(recoveredValue69), (java.awt.image.ImageObserver)(null));
            recoveredValue82 = (java.awt.Graphics2D)(recoveredValue17);
            break tryExitrecoveredValue18;
            }
            default: {
            java.lang.IllegalArgumentException recoveredValue80 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprqgo.spr_u2156__u201C_((java.lang.String)(("+t\u000e}\u0005y\u000e8\u0007|\u0005}Bw\u0012}\u0010y\u0016q\rvB"))))))))).append((int)(arg3))))).toString())));
            throw recoveredValue80;
            }
         }
      } catch (java.lang.Throwable recoveredValue81) {
         ((java.awt.Graphics2D)(recoveredValue17)).dispose();
         throw recoveredValue81;
      }
      }
      ((java.awt.Graphics2D)(recoveredValue82)).dispose();
      return (java.awt.image.BufferedImage)(recoveredValue15);
   }
}
