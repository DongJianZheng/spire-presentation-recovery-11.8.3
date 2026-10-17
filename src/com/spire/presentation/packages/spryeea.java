package com.spire.presentation.packages;

import java.io.IOException;
import javax.imageio.IIOImage;
import javax.imageio.ImageTypeSpecifier;
import javax.imageio.ImageWriteParam;
import javax.imageio.ImageWriter;
import javax.imageio.metadata.IIOMetadata;
import javax.imageio.spi.ImageWriterSpi;
import javax.imageio.stream.ImageOutputStreamImpl;

public class spryeea extends ImageWriter {
   private Object spr_u203C_;
   private spreen spr_u201D_;
   private final String spr_u2031_ = "1d5be4b5-fa4a-452d-9cdd-5db35105e7eb";

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void write(IIOMetadata iiometadata, IIOImage iioimage, ImageWriteParam imagewriteparam) throws IOException {
      boolean flag = false;
      if (this.spr_u201D_ == null) {
         flag = true;
         this.spr_u201D_ = new sprpdja();
      }

      if (iioimage == null) {
         throw new IllegalArgumentException(sprxik.spr_u2156__u201C_/* $VF was: spr⅖“ */("U\u0010]\u001aY]\u0001@\u001c\u0013I\u0011P\\"));
      }

      sprpzea sprpzea = this.spr_u251C__u00AC__uFEFF__u2014_/* $VF was: spr├¬﻿— */(iioimage);
      sprvffa sprvffa = new sprvffa(this.spr_u201D_);

      try {
         sprvffa.spr_u2155__u00AE__uFEFF__u2014_/* $VF was: spr⅕®﻿— */();
         spromea spromea = null;
         spryeea spryeeax;
         if (sprpzea.spr_u2531__u2026__uFEFF__u2014_/* $VF was: spr┱…﻿— */() == null) {
            spromea = new spromea();
            spryeeax = this;
         } else {
            spromea = sprpzea.spr_u2531__u2026__uFEFF__u2014_/* $VF was: spr┱…﻿— */();
            spryeeax = this;
            spromea.spr_u2158__u00A9__uFEFF__u2014_/* $VF was: spr⅘©﻿— */(sprpzea.spr_u2534__u00A9__uFEFF__u2014_/* $VF was: spr┴©﻿— */());
            spromea.spr_u257D__u00AE__uFEFF__u2014_/* $VF was: spr╽®﻿— */(sprpzea.spr_u2595__u00AE__uFEFF__u2014_/* $VF was: spr▕®﻿— */());
         }

         spryeeax.spr_u251F__u00AC__uFEFF__u2014_/* $VF was: spr┟¬﻿— */(iioimage.getRenderedImage(), spromea);
         sprgjea.spr_u252B__u00AC__uFEFF__u2014_/* $VF was: spr┫¬﻿— */(
            sprpzea, sprvffa.spr_u25D1__u250D_/* $VF was: spr◑┍ */(), sprpzea.spr_u2589__u00AE__uFEFF__u2014_/* $VF was: spr▉®﻿— */(), sprpzea.spr_u2018__u00AE__uFEFF__u2014_/* $VF was: spr‘®﻿— */(), spromea
         );
      } catch (Throwable throwable) {
         sprvffa.dispose();
         throw throwable;
      }

      sprvffa.dispose();
      if (flag && this.spr_u203C_ != null && this.spr_u203C_ instanceof ImageOutputStreamImpl) {
         spryeea spryeea = this;
         this.spr_u201D_.spr_u25CF__u2501_/* $VF was: spr●━ */(0L);
         short short1 = 4096;
         byte[] abyte1 = new byte[4096];
         boolean flag1 = true;

         int i;
         for (byte[] abyte = abyte1; (i = spryeea.spr_u201D_.spr_u2586__u00AC_/* $VF was: spr▆¬ */(abyte, 0, abyte.length)) > 0; spryeea = this) {
            ((ImageOutputStreamImpl)this.spr_u203C_).write(abyte, 0, i);
         }
      }
   }

   @Override
   public IIOMetadata getDefaultImageMetadata(ImageTypeSpecifier imagetypespecifier, ImageWriteParam imagewriteparam) {
      return new sprljea(null);
   }

   @Override
   public IIOMetadata convertImageMetadata(IIOMetadata iiometadata, ImageTypeSpecifier imagetypespecifier, ImageWriteParam imagewriteparam) {
      return null;
   }

   @Override
   public void setOutput(Object object) {
      if ((this.spr_u203C_ = object) instanceof spreen) {
         this.spr_u201D_ = (spreen)object;
      } else {
         if (this.spr_u201D_ != null) {
            throw new IllegalArgumentException(spreyl.spr_u2156__u201C_/* $VF was: spr⅖“ */("ttQ}ZyQ8RmIhHl\u001dlDhX9"));
         }
      }
   }

   @Override
   public IIOMetadata getDefaultStreamMetadata(ImageWriteParam imagewriteparam) {
      return null;
   }

   @Override
   public IIOMetadata convertStreamMetadata(IIOMetadata iiometadata, ImageWriteParam imagewriteparam) {
      return null;
   }

   public static boolean spr_u253D__u00AC__uFEFF__u2014_/* $VF was: spr┽¬﻿— */(sprpzea sprpzea) {
      return sprpdga.spr_u233B__u2046__uFEFF__u2014_/* $VF was: spr⌻⁆﻿— */() && sprpzea.spr_u2531__u2026__uFEFF__u2014_/* $VF was: spr┱…﻿— */().spr_u2021__u25A4_/* $VF was: spr‡▤ */() == 3;
   }

   public static boolean spr_u258B__u00AC__uFEFF__u2014_/* $VF was: spr▋¬﻿— */(sprpzea sprpzea) {
      return sprpdga.spr_u233B__u2046__uFEFF__u2014_/* $VF was: spr⌻⁆﻿— */() && sprpzea.spr_u2531__u2026__uFEFF__u2014_/* $VF was: spr┱…﻿— */().spr_u2021__u25A4_/* $VF was: spr‡▤ */() == 2;
   }

   public spryeea(ImageWriterSpi imagewriterspi) {
      super(imagewriterspi);
   }

   private com.spire.presentation.packages.sprpzea spr_u251C__u00AC__uFEFF__u2014_(javax.imageio.IIOImage arg0) {
      java.awt.image.RenderedImage recoveredValue0 = ((javax.imageio.IIOImage)(arg0)).getRenderedImage();
      java.awt.image.RenderedImage recoveredValue1 = recoveredValue0;
      javax.imageio.metadata.IIOMetadata recoveredValue2 = ((javax.imageio.IIOImage)(arg0)).getMetadata();
      javax.imageio.metadata.IIOMetadata recoveredValue3 = recoveredValue2;
      int recoveredValue4 = ((java.awt.image.RenderedImage)(recoveredValue1)).getWidth();
      int recoveredValue5 = recoveredValue4;
      int recoveredValue6 = ((java.awt.image.RenderedImage)(recoveredValue1)).getHeight();
      int recoveredValue7 = recoveredValue6;
      java.lang.Object recoveredValue8 = null;
      if (recoveredValue3 == null) {
         java.awt.image.BufferedImage recoveredValue9 = (java.awt.image.BufferedImage)(recoveredValue1);
         int[] recoveredValue10 = com.spire.presentation.packages.sprvqfa.spr_u222F__u2021__uFEFF__u2014_((java.awt.image.BufferedImage)(recoveredValue9));
         int[] recoveredValue11 = recoveredValue10;
         com.spire.presentation.packages.sprpzea recoveredValue13 = new com.spire.presentation.packages.sprpzea((int)(recoveredValue5), (int)(recoveredValue7), (int[])(recoveredValue11));
         com.spire.presentation.packages.sprpzea recoveredValue14 = recoveredValue13;
         com.spire.presentation.packages.sprtcfa recoveredValue15 = this.spr_u2511__u00AC__uFEFF__u2014_((com.spire.presentation.packages.sprpzea)(recoveredValue14), (java.awt.image.RenderedImage)(recoveredValue1));
         com.spire.presentation.packages.sprtcfa recoveredValue16 = recoveredValue15;
         ((com.spire.presentation.packages.sprpzea)(recoveredValue14)).spr_u252B__u00AE__uFEFF__u2014_((com.spire.presentation.packages.sprtcfa)(recoveredValue16));
         return (com.spire.presentation.packages.sprpzea)(recoveredValue14);
      } else {
         boolean recoveredValue17 = (recoveredValue3 instanceof com.spire.presentation.packages.sprljea);
         if ((recoveredValue17 ? 1 : 0) == 0) {
            java.awt.image.BufferedImage recoveredValue18 = (java.awt.image.BufferedImage)(recoveredValue1);
            int[] recoveredValue19 = com.spire.presentation.packages.sprvqfa.spr_u222F__u2021__uFEFF__u2014_((java.awt.image.BufferedImage)(recoveredValue18));
            int[] recoveredValue20 = recoveredValue19;
            com.spire.presentation.packages.sprpzea recoveredValue22 = new com.spire.presentation.packages.sprpzea((int)(recoveredValue5), (int)(recoveredValue7), (int[])(recoveredValue20));
            com.spire.presentation.packages.sprpzea recoveredValue23 = recoveredValue22;
            com.spire.presentation.packages.sprtcfa recoveredValue24 = this.spr_u2511__u00AC__uFEFF__u2014_((com.spire.presentation.packages.sprpzea)(recoveredValue23), (java.awt.image.RenderedImage)(recoveredValue1));
            com.spire.presentation.packages.sprtcfa recoveredValue25 = recoveredValue24;
            ((com.spire.presentation.packages.sprpzea)(recoveredValue23)).spr_u252B__u00AE__uFEFF__u2014_((com.spire.presentation.packages.sprtcfa)(recoveredValue25));
            return (com.spire.presentation.packages.sprpzea)(recoveredValue23);
         } else {
            com.spire.presentation.packages.sprljea recoveredValue26 = (com.spire.presentation.packages.sprljea)(recoveredValue3);
            com.spire.presentation.packages.sprpzea recoveredValue27 = ((com.spire.presentation.packages.sprljea)(recoveredValue26)).spr_u257A__u00AC__uFEFF__u2014_();
            com.spire.presentation.packages.sprpzea recoveredValue28 = recoveredValue27;
            java.awt.image.BufferedImage recoveredValue29 = (java.awt.image.BufferedImage)(recoveredValue1);
            int[] recoveredValue30 = this.spr_u2122__u00A9__uFEFF__u2014_((java.awt.image.BufferedImage)(recoveredValue29), (com.spire.presentation.packages.sprpzea)(recoveredValue28));
            int[] recoveredValue31 = recoveredValue30;
            com.spire.presentation.packages.sprcrfa recoveredValue33 = new com.spire.presentation.packages.sprcrfa((int)(0), (int)(0), (int)(recoveredValue5), (int)(recoveredValue7));
            ((com.spire.presentation.packages.sprpzea)(recoveredValue28)).spr_u00AE__u00A7__uFEFF__u2014_((com.spire.presentation.packages.sprcrfa)(recoveredValue33), (int[])(recoveredValue31));
            com.spire.presentation.packages.sprtcfa recoveredValue34 = this.spr_u2511__u00AC__uFEFF__u2014_((com.spire.presentation.packages.sprpzea)(recoveredValue28), (java.awt.image.RenderedImage)(recoveredValue1));
            com.spire.presentation.packages.sprtcfa recoveredValue35 = recoveredValue34;
            ((com.spire.presentation.packages.sprpzea)(recoveredValue28)).spr_u252B__u00AE__uFEFF__u2014_((com.spire.presentation.packages.sprtcfa)(recoveredValue35));
            return (com.spire.presentation.packages.sprpzea)(recoveredValue28);
         }
      }
   }

   private com.spire.presentation.packages.sprtcfa spr_u2511__u00AC__uFEFF__u2014_(com.spire.presentation.packages.sprpzea arg0, java.awt.image.RenderedImage arg1) {
      com.spire.presentation.packages.sprtcfa recoveredValue0 = ((com.spire.presentation.packages.sprpzea)(arg0)).spr_u2589__u00AE__uFEFF__u2014_();
      com.spire.presentation.packages.sprtcfa recoveredValue1 = recoveredValue0;
      if (recoveredValue0 != null) {
         java.lang.String recoveredValue2 = "X\rU%";
         java.lang.String recoveredValue3 = com.spire.presentation.packages.sprxik.spr_u2156__u201C_((java.lang.String)(recoveredValue2));
         java.lang.Object recoveredValue4 = ((java.awt.image.RenderedImage)(arg1)).getProperty((java.lang.String)(recoveredValue3));
         java.lang.Object recoveredValue5 = recoveredValue4;
         java.lang.String recoveredValue6 = "YhTA";
         java.lang.String recoveredValue7 = com.spire.presentation.packages.spreyl.spr_u2156__u201C_((java.lang.String)(recoveredValue6));
         java.lang.Object recoveredValue8 = ((java.awt.image.RenderedImage)(arg1)).getProperty((java.lang.String)(recoveredValue7));
         java.lang.Object recoveredValue9 = recoveredValue8;
         java.lang.Object recoveredValue10 = java.awt.Image.UndefinedProperty;
         if (((java.lang.Object)(recoveredValue5)) == ((java.lang.Object)(recoveredValue10))) {
            java.lang.Object recoveredValue11 = java.awt.Image.UndefinedProperty;
            if (((java.lang.Object)(recoveredValue9)) == ((java.lang.Object)(recoveredValue11))) {
               java.lang.Object recoveredValue12 = java.awt.Image.UndefinedProperty;
               if (((java.lang.Object)(recoveredValue5)) != ((java.lang.Object)(recoveredValue12))) {
                  ((com.spire.presentation.packages.sprtcfa)(recoveredValue1)).spr_u257C__u00B6__uFEFF__u2014_((byte)((byte)(1)));
                  return (com.spire.presentation.packages.sprtcfa)(recoveredValue1);
               } else {
                  java.lang.Object recoveredValue13 = java.awt.Image.UndefinedProperty;
                  if (((java.lang.Object)(recoveredValue9)) == ((java.lang.Object)(recoveredValue13))) {
                     return (com.spire.presentation.packages.sprtcfa)(recoveredValue1);
                  } else {
                     ((com.spire.presentation.packages.sprtcfa)(recoveredValue1)).spr_u257C__u00B6__uFEFF__u2014_((byte)((byte)(1)));
                     return (com.spire.presentation.packages.sprtcfa)(recoveredValue1);
                  }
               }
            } else {
               java.lang.Float recoveredValue14 = (java.lang.Float)((java.lang.Object)(recoveredValue9));
               short recoveredValue15 = ((java.lang.Float)(recoveredValue14)).shortValue();
               ((com.spire.presentation.packages.sprtcfa)(recoveredValue1)).spr_u2538__u2026__uFEFF__u2014_((short)(recoveredValue15));
               java.lang.Object recoveredValue16 = java.awt.Image.UndefinedProperty;
               if (((java.lang.Object)(recoveredValue5)) != ((java.lang.Object)(recoveredValue16))) {
                  ((com.spire.presentation.packages.sprtcfa)(recoveredValue1)).spr_u257C__u00B6__uFEFF__u2014_((byte)((byte)(1)));
                  return (com.spire.presentation.packages.sprtcfa)(recoveredValue1);
               } else {
                  java.lang.Object recoveredValue17 = java.awt.Image.UndefinedProperty;
                  if (((java.lang.Object)(recoveredValue9)) == ((java.lang.Object)(recoveredValue17))) {
                     return (com.spire.presentation.packages.sprtcfa)(recoveredValue1);
                  } else {
                     ((com.spire.presentation.packages.sprtcfa)(recoveredValue1)).spr_u257C__u00B6__uFEFF__u2014_((byte)((byte)(1)));
                     return (com.spire.presentation.packages.sprtcfa)(recoveredValue1);
                  }
               }
            }
         } else {
            java.lang.Float recoveredValue18 = (java.lang.Float)((java.lang.Object)(recoveredValue5));
            short recoveredValue19 = ((java.lang.Float)(recoveredValue18)).shortValue();
            ((com.spire.presentation.packages.sprtcfa)(recoveredValue1)).spr_u2530__u2026__uFEFF__u2014_((short)(recoveredValue19));
            java.lang.Object recoveredValue20 = java.awt.Image.UndefinedProperty;
            if (((java.lang.Object)(recoveredValue9)) == ((java.lang.Object)(recoveredValue20))) {
               java.lang.Object recoveredValue21 = java.awt.Image.UndefinedProperty;
               if (((java.lang.Object)(recoveredValue5)) != ((java.lang.Object)(recoveredValue21))) {
                  ((com.spire.presentation.packages.sprtcfa)(recoveredValue1)).spr_u257C__u00B6__uFEFF__u2014_((byte)((byte)(1)));
                  return (com.spire.presentation.packages.sprtcfa)(recoveredValue1);
               } else {
                  java.lang.Object recoveredValue22 = java.awt.Image.UndefinedProperty;
                  if (((java.lang.Object)(recoveredValue9)) == ((java.lang.Object)(recoveredValue22))) {
                     return (com.spire.presentation.packages.sprtcfa)(recoveredValue1);
                  } else {
                     ((com.spire.presentation.packages.sprtcfa)(recoveredValue1)).spr_u257C__u00B6__uFEFF__u2014_((byte)((byte)(1)));
                     return (com.spire.presentation.packages.sprtcfa)(recoveredValue1);
                  }
               }
            } else {
               java.lang.Float recoveredValue23 = (java.lang.Float)((java.lang.Object)(recoveredValue9));
               short recoveredValue24 = ((java.lang.Float)(recoveredValue23)).shortValue();
               ((com.spire.presentation.packages.sprtcfa)(recoveredValue1)).spr_u2538__u2026__uFEFF__u2014_((short)(recoveredValue24));
               java.lang.Object recoveredValue25 = java.awt.Image.UndefinedProperty;
               if (((java.lang.Object)(recoveredValue5)) != ((java.lang.Object)(recoveredValue25))) {
                  ((com.spire.presentation.packages.sprtcfa)(recoveredValue1)).spr_u257C__u00B6__uFEFF__u2014_((byte)((byte)(1)));
                  return (com.spire.presentation.packages.sprtcfa)(recoveredValue1);
               } else {
                  java.lang.Object recoveredValue26 = java.awt.Image.UndefinedProperty;
                  if (((java.lang.Object)(recoveredValue9)) == ((java.lang.Object)(recoveredValue26))) {
                     return (com.spire.presentation.packages.sprtcfa)(recoveredValue1);
                  } else {
                     ((com.spire.presentation.packages.sprtcfa)(recoveredValue1)).spr_u257C__u00B6__uFEFF__u2014_((byte)((byte)(1)));
                     return (com.spire.presentation.packages.sprtcfa)(recoveredValue1);
                  }
               }
            }
         }
      } else {
         com.spire.presentation.packages.sprtcfa recoveredValue28 = new com.spire.presentation.packages.sprtcfa();
         com.spire.presentation.packages.sprtcfa recoveredValue29 = recoveredValue28;
         java.lang.String recoveredValue30 = "X\rU%";
         java.lang.String recoveredValue31 = com.spire.presentation.packages.sprxik.spr_u2156__u201C_((java.lang.String)(recoveredValue30));
         java.lang.Object recoveredValue32 = ((java.awt.image.RenderedImage)(arg1)).getProperty((java.lang.String)(recoveredValue31));
         java.lang.Object recoveredValue33 = recoveredValue32;
         java.lang.String recoveredValue34 = "YhTA";
         java.lang.String recoveredValue35 = com.spire.presentation.packages.spreyl.spr_u2156__u201C_((java.lang.String)(recoveredValue34));
         java.lang.Object recoveredValue36 = ((java.awt.image.RenderedImage)(arg1)).getProperty((java.lang.String)(recoveredValue35));
         java.lang.Object recoveredValue37 = recoveredValue36;
         java.lang.Object recoveredValue38 = java.awt.Image.UndefinedProperty;
         if (((java.lang.Object)(recoveredValue33)) == ((java.lang.Object)(recoveredValue38))) {
            java.lang.Object recoveredValue39 = java.awt.Image.UndefinedProperty;
            if (((java.lang.Object)(recoveredValue37)) == ((java.lang.Object)(recoveredValue39))) {
               java.lang.Object recoveredValue40 = java.awt.Image.UndefinedProperty;
               if (((java.lang.Object)(recoveredValue33)) != ((java.lang.Object)(recoveredValue40))) {
                  ((com.spire.presentation.packages.sprtcfa)(recoveredValue29)).spr_u257C__u00B6__uFEFF__u2014_((byte)((byte)(1)));
                  return (com.spire.presentation.packages.sprtcfa)(recoveredValue29);
               } else {
                  java.lang.Object recoveredValue41 = java.awt.Image.UndefinedProperty;
                  if (((java.lang.Object)(recoveredValue37)) == ((java.lang.Object)(recoveredValue41))) {
                     return (com.spire.presentation.packages.sprtcfa)(recoveredValue29);
                  } else {
                     ((com.spire.presentation.packages.sprtcfa)(recoveredValue29)).spr_u257C__u00B6__uFEFF__u2014_((byte)((byte)(1)));
                     return (com.spire.presentation.packages.sprtcfa)(recoveredValue29);
                  }
               }
            } else {
               java.lang.Float recoveredValue42 = (java.lang.Float)((java.lang.Object)(recoveredValue37));
               short recoveredValue43 = ((java.lang.Float)(recoveredValue42)).shortValue();
               ((com.spire.presentation.packages.sprtcfa)(recoveredValue29)).spr_u2538__u2026__uFEFF__u2014_((short)(recoveredValue43));
               java.lang.Object recoveredValue44 = java.awt.Image.UndefinedProperty;
               if (((java.lang.Object)(recoveredValue33)) != ((java.lang.Object)(recoveredValue44))) {
                  ((com.spire.presentation.packages.sprtcfa)(recoveredValue29)).spr_u257C__u00B6__uFEFF__u2014_((byte)((byte)(1)));
                  return (com.spire.presentation.packages.sprtcfa)(recoveredValue29);
               } else {
                  java.lang.Object recoveredValue45 = java.awt.Image.UndefinedProperty;
                  if (((java.lang.Object)(recoveredValue37)) == ((java.lang.Object)(recoveredValue45))) {
                     return (com.spire.presentation.packages.sprtcfa)(recoveredValue29);
                  } else {
                     ((com.spire.presentation.packages.sprtcfa)(recoveredValue29)).spr_u257C__u00B6__uFEFF__u2014_((byte)((byte)(1)));
                     return (com.spire.presentation.packages.sprtcfa)(recoveredValue29);
                  }
               }
            }
         } else {
            java.lang.Float recoveredValue46 = (java.lang.Float)((java.lang.Object)(recoveredValue33));
            short recoveredValue47 = ((java.lang.Float)(recoveredValue46)).shortValue();
            ((com.spire.presentation.packages.sprtcfa)(recoveredValue29)).spr_u2530__u2026__uFEFF__u2014_((short)(recoveredValue47));
            java.lang.Object recoveredValue48 = java.awt.Image.UndefinedProperty;
            if (((java.lang.Object)(recoveredValue37)) == ((java.lang.Object)(recoveredValue48))) {
               java.lang.Object recoveredValue49 = java.awt.Image.UndefinedProperty;
               if (((java.lang.Object)(recoveredValue33)) != ((java.lang.Object)(recoveredValue49))) {
                  ((com.spire.presentation.packages.sprtcfa)(recoveredValue29)).spr_u257C__u00B6__uFEFF__u2014_((byte)((byte)(1)));
                  return (com.spire.presentation.packages.sprtcfa)(recoveredValue29);
               } else {
                  java.lang.Object recoveredValue50 = java.awt.Image.UndefinedProperty;
                  if (((java.lang.Object)(recoveredValue37)) == ((java.lang.Object)(recoveredValue50))) {
                     return (com.spire.presentation.packages.sprtcfa)(recoveredValue29);
                  } else {
                     ((com.spire.presentation.packages.sprtcfa)(recoveredValue29)).spr_u257C__u00B6__uFEFF__u2014_((byte)((byte)(1)));
                     return (com.spire.presentation.packages.sprtcfa)(recoveredValue29);
                  }
               }
            } else {
               java.lang.Float recoveredValue51 = (java.lang.Float)((java.lang.Object)(recoveredValue37));
               short recoveredValue52 = ((java.lang.Float)(recoveredValue51)).shortValue();
               ((com.spire.presentation.packages.sprtcfa)(recoveredValue29)).spr_u2538__u2026__uFEFF__u2014_((short)(recoveredValue52));
               java.lang.Object recoveredValue53 = java.awt.Image.UndefinedProperty;
               if (((java.lang.Object)(recoveredValue33)) != ((java.lang.Object)(recoveredValue53))) {
                  ((com.spire.presentation.packages.sprtcfa)(recoveredValue29)).spr_u257C__u00B6__uFEFF__u2014_((byte)((byte)(1)));
                  return (com.spire.presentation.packages.sprtcfa)(recoveredValue29);
               } else {
                  java.lang.Object recoveredValue54 = java.awt.Image.UndefinedProperty;
                  if (((java.lang.Object)(recoveredValue37)) == ((java.lang.Object)(recoveredValue54))) {
                     return (com.spire.presentation.packages.sprtcfa)(recoveredValue29);
                  } else {
                     ((com.spire.presentation.packages.sprtcfa)(recoveredValue29)).spr_u257C__u00B6__uFEFF__u2014_((byte)((byte)(1)));
                     return (com.spire.presentation.packages.sprtcfa)(recoveredValue29);
                  }
               }
            }
         }
      }
   }

   private int[] spr_u2122__u00A9__uFEFF__u2014_(java.awt.image.BufferedImage arg0, com.spire.presentation.packages.sprpzea arg1) {
      int recoveredValue0 = ((java.awt.image.BufferedImage)(arg0)).getWidth();
      int recoveredValue1 = recoveredValue0;
      int recoveredValue2 = ((java.awt.image.BufferedImage)(arg0)).getHeight();
      int recoveredValue3 = recoveredValue2;
      boolean recoveredValue4 = com.spire.presentation.packages.spryeea.spr_u258B__u00AC__uFEFF__u2014_((com.spire.presentation.packages.sprpzea)(arg1));
      if ((recoveredValue4 ? 1 : 0) == 0) {
         boolean recoveredValue5 = com.spire.presentation.packages.spryeea.spr_u253D__u00AC__uFEFF__u2014_((com.spire.presentation.packages.sprpzea)(arg1));
         if ((recoveredValue5 ? 1 : 0) == 0) {
            int[] recoveredValue6 = com.spire.presentation.packages.sprvqfa.spr_u222F__u2021__uFEFF__u2014_((java.awt.image.BufferedImage)(arg0));
            return (int[])(recoveredValue6);
         } else {
            com.spire.presentation.packages.spropfa recoveredValue8 = new com.spire.presentation.packages.spropfa();
            com.spire.presentation.packages.spropfa recoveredValue9 = recoveredValue8;
            int recoveredValue10 = (recoveredValue1 * recoveredValue3);
            int[] recoveredValue11 = new int[recoveredValue10];
            int[] recoveredValue12 = recoveredValue11;
            java.awt.image.WritableRaster recoveredValue13 = ((java.awt.image.BufferedImage)(arg0)).getRaster();
            java.awt.image.DataBuffer recoveredValue14 = ((java.awt.image.WritableRaster)(recoveredValue13)).getDataBuffer();
            java.awt.image.DataBufferByte recoveredValue15 = (java.awt.image.DataBufferByte)(recoveredValue14);
            java.awt.image.DataBufferByte recoveredValue16 = recoveredValue15;
            byte[] recoveredValue17 = ((java.awt.image.DataBufferByte)(recoveredValue15)).getData();
            byte[] recoveredValue18 = recoveredValue17;
            int recoveredValue19 = 0;
            int recoveredValue20 = 0;
            byte[] recoveredValue21 = new byte[4];
            byte[] recoveredValue22 = recoveredValue21;
            byte[] recoveredValue23 = new byte[4];
            byte[] recoveredValue24 = recoveredValue23;
            int recoveredValue25 = 0;
            int recoveredValue26 = (int)(recoveredValue19);
            int recoveredValue27 = (int)(recoveredValue20);
            int recoveredValue28 = (int)(recoveredValue25);
            int recoveredValue29 = (int)(0);
            looprecoveredValue30: while (true) {
               if (recoveredValue29 >= recoveredValue3) {
                  return (int[])(recoveredValue12);
               } else {
                  int recoveredValue31 = 0;
                  int recoveredValue32 = (int)(recoveredValue26);
                  int recoveredValue33 = (int)(recoveredValue27);
                  int recoveredValue34 = (int)(recoveredValue31);
                  int recoveredValue35 = (int)(0);
                  looprecoveredValue36: while (true) {
                     if (recoveredValue35 >= recoveredValue1) {
                        int recoveredValue37 = recoveredValue28 + (1);
                        int recoveredValue38 = (int)(recoveredValue32);
                        int recoveredValue39 = (int)(recoveredValue33);
                        int recoveredValue40 = (int)(recoveredValue37);
                        int recoveredValue41 = (int)(recoveredValue37);
                        recoveredValue26 = recoveredValue38;
                        recoveredValue27 = recoveredValue39;
                        recoveredValue28 = recoveredValue40;
                        recoveredValue29 = recoveredValue41;
                        continue looprecoveredValue30;
                     } else {
                        byte recoveredValue42 = recoveredValue18[recoveredValue33];
                        int recoveredValue43 = recoveredValue33 + (1);
                        int recoveredValue44 = (recoveredValue42 & 255);
                        int recoveredValue45 = (255 - recoveredValue44);
                        byte recoveredValue46 = (byte)(recoveredValue45);
                        recoveredValue22[0] = recoveredValue46;
                        byte recoveredValue47 = recoveredValue18[recoveredValue43];
                        int recoveredValue48 = recoveredValue43 + (1);
                        int recoveredValue49 = (recoveredValue47 & 255);
                        int recoveredValue50 = (255 - recoveredValue49);
                        byte recoveredValue51 = (byte)(recoveredValue50);
                        recoveredValue22[1] = recoveredValue51;
                        byte recoveredValue52 = recoveredValue18[recoveredValue48];
                        int recoveredValue53 = recoveredValue48 + (1);
                        int recoveredValue54 = (recoveredValue52 & 255);
                        int recoveredValue55 = (255 - recoveredValue54);
                        byte recoveredValue56 = (byte)(recoveredValue55);
                        recoveredValue22[2] = recoveredValue56;
                        byte recoveredValue57 = recoveredValue18[recoveredValue53];
                        int recoveredValue58 = recoveredValue53 + (1);
                        int recoveredValue59 = (recoveredValue57 & 255);
                        int recoveredValue60 = (255 - recoveredValue59);
                        byte recoveredValue61 = (byte)(recoveredValue60);
                        recoveredValue22[3] = recoveredValue61;
                        ((com.spire.presentation.packages.spropfa)(recoveredValue9)).spr_u00A9__u201D__uFEFF__u2014_((byte[])(recoveredValue22), (int)(0), (byte[])(recoveredValue24), (int)(0));
                        int recoveredValue62 = recoveredValue32 + (1);
                        byte recoveredValue63 = recoveredValue24[0];
                        int recoveredValue64 = (recoveredValue63 & 255);
                        int recoveredValue65 = (recoveredValue64 << 24);
                        byte recoveredValue66 = recoveredValue24[1];
                        int recoveredValue67 = (recoveredValue66 & 255);
                        int recoveredValue68 = (recoveredValue67 << 16);
                        int recoveredValue69 = (recoveredValue65 | recoveredValue68);
                        byte recoveredValue70 = recoveredValue24[2];
                        int recoveredValue71 = (recoveredValue70 & 255);
                        int recoveredValue72 = (recoveredValue71 << 8);
                        int recoveredValue73 = (recoveredValue69 | recoveredValue72);
                        byte recoveredValue74 = recoveredValue24[3];
                        int recoveredValue75 = (recoveredValue74 & 255);
                        int recoveredValue76 = (recoveredValue73 | recoveredValue75);
                        recoveredValue12[recoveredValue32] = recoveredValue76;
                        int recoveredValue77 = recoveredValue34 + (1);
                        com.spire.presentation.packages.spromea recoveredValue78 = ((com.spire.presentation.packages.sprpzea)(arg1)).spr_u2531__u2026__uFEFF__u2014_();
                        ((com.spire.presentation.packages.spromea)(recoveredValue78)).spr_u257B__u00A9__uFEFF__u2014_((int)(2));
                        int recoveredValue79 = (int)(recoveredValue62);
                        int recoveredValue80 = (int)(recoveredValue58);
                        int recoveredValue81 = (int)(recoveredValue77);
                        int recoveredValue82 = (int)(recoveredValue77);
                        recoveredValue32 = recoveredValue79;
                        recoveredValue33 = recoveredValue80;
                        recoveredValue34 = recoveredValue81;
                        recoveredValue35 = recoveredValue82;
                        continue looprecoveredValue36;
                     }
                  }
               }
            }
         }
      } else {
         int recoveredValue83 = (recoveredValue1 * recoveredValue3);
         int[] recoveredValue84 = new int[recoveredValue83];
         int[] recoveredValue85 = recoveredValue84;
         java.awt.image.WritableRaster recoveredValue86 = ((java.awt.image.BufferedImage)(arg0)).getRaster();
         java.awt.image.DataBuffer recoveredValue87 = ((java.awt.image.WritableRaster)(recoveredValue86)).getDataBuffer();
         java.awt.image.DataBufferByte recoveredValue88 = (java.awt.image.DataBufferByte)(recoveredValue87);
         java.awt.image.DataBufferByte recoveredValue89 = recoveredValue88;
         byte[] recoveredValue90 = ((java.awt.image.DataBufferByte)(recoveredValue88)).getData();
         byte[] recoveredValue91 = recoveredValue90;
         int recoveredValue92 = 0;
         int recoveredValue93 = 0;
         int recoveredValue94 = 0;
         int recoveredValue95 = (int)(recoveredValue92);
         int recoveredValue96 = (int)(recoveredValue93);
         int recoveredValue97 = (int)(recoveredValue94);
         int recoveredValue98 = (int)(0);
         looprecoveredValue99: while (true) {
            if (recoveredValue98 >= recoveredValue3) {
               return (int[])(recoveredValue85);
            } else {
               int recoveredValue100 = 0;
               int recoveredValue101 = (int)(recoveredValue95);
               int recoveredValue102 = (int)(recoveredValue96);
               int recoveredValue103 = (int)(recoveredValue100);
               int recoveredValue104 = (int)(0);
               looprecoveredValue105: while (true) {
                  if (recoveredValue104 >= recoveredValue1) {
                     int recoveredValue106 = recoveredValue97 + (1);
                     int recoveredValue107 = (int)(recoveredValue101);
                     int recoveredValue108 = (int)(recoveredValue102);
                     int recoveredValue109 = (int)(recoveredValue106);
                     int recoveredValue110 = (int)(recoveredValue106);
                     recoveredValue95 = recoveredValue107;
                     recoveredValue96 = recoveredValue108;
                     recoveredValue97 = recoveredValue109;
                     recoveredValue98 = recoveredValue110;
                     continue looprecoveredValue99;
                  } else {
                     byte recoveredValue111 = recoveredValue91[recoveredValue102];
                     int recoveredValue112 = recoveredValue102 + (1);
                     int recoveredValue113 = (recoveredValue111 & 255);
                     int recoveredValue114 = (255 - recoveredValue113);
                     int recoveredValue115 = recoveredValue114;
                     byte recoveredValue116 = recoveredValue91[recoveredValue112];
                     int recoveredValue117 = recoveredValue112 + (1);
                     int recoveredValue118 = (recoveredValue116 & 255);
                     int recoveredValue119 = (255 - recoveredValue118);
                     int recoveredValue120 = recoveredValue119;
                     byte recoveredValue121 = recoveredValue91[recoveredValue117];
                     int recoveredValue122 = recoveredValue117 + (1);
                     int recoveredValue123 = (recoveredValue121 & 255);
                     int recoveredValue124 = (255 - recoveredValue123);
                     int recoveredValue125 = recoveredValue124;
                     byte recoveredValue126 = recoveredValue91[recoveredValue122];
                     int recoveredValue127 = recoveredValue122 + (1);
                     int recoveredValue128 = (recoveredValue126 & 255);
                     int recoveredValue129 = (255 - recoveredValue128);
                     int recoveredValue130 = recoveredValue129;
                     int recoveredValue131 = (recoveredValue115 << 24);
                     int recoveredValue132 = recoveredValue101 + (1);
                     int recoveredValue133 = (recoveredValue120 << 16);
                     int recoveredValue134 = (recoveredValue131 | recoveredValue133);
                     int recoveredValue135 = (recoveredValue125 << 8);
                     int recoveredValue136 = (recoveredValue134 | recoveredValue135);
                     int recoveredValue137 = (recoveredValue136 | recoveredValue130);
                     int recoveredValue138 = recoveredValue103 + (1);
                     recoveredValue85[recoveredValue101] = recoveredValue137;
                     int recoveredValue139 = (int)(recoveredValue132);
                     int recoveredValue140 = (int)(recoveredValue127);
                     int recoveredValue141 = (int)(recoveredValue138);
                     int recoveredValue142 = (int)(recoveredValue138);
                     recoveredValue101 = recoveredValue139;
                     recoveredValue102 = recoveredValue140;
                     recoveredValue103 = recoveredValue141;
                     recoveredValue104 = recoveredValue142;
                     continue looprecoveredValue105;
                  }
               }
            }
         }
      }
   }

   private void spr_u251F__u00AC__uFEFF__u2014_(java.awt.image.RenderedImage arg0, com.spire.presentation.packages.spromea arg1) {
      java.lang.String recoveredValue0 = "\u0018R\u001eS\u0019Y\u000fl\u001cN\u001cQ\u0018H\u0018N\u000e";
      java.lang.String recoveredValue1 = com.spire.presentation.packages.sprxik.spr_u2156__u201C_((java.lang.String)(recoveredValue0));
      java.lang.Object recoveredValue2 = ((java.awt.image.RenderedImage)(arg0)).getProperty((java.lang.String)(recoveredValue1));
      java.lang.Object recoveredValue3 = recoveredValue2;
      java.lang.Object recoveredValue4 = java.awt.Image.UndefinedProperty;
      boolean recoveredValue5 = ((java.lang.Object)(recoveredValue2)).equals((java.lang.Object)(recoveredValue4));
      if ((recoveredValue5 ? 1 : 0) != 0) {
         return;
      } else {
         java.lang.Object[] recoveredValue6 = (java.lang.Object[])((java.lang.Object)(recoveredValue3));
         java.lang.Object[] recoveredValue7 = (java.lang.Object[])((java.lang.Object)(recoveredValue6));
         java.lang.Object[] recoveredValue8 = recoveredValue7;
         int recoveredValue9 = recoveredValue7.length;
         int recoveredValue10 = recoveredValue9;
         int recoveredValue11 = 0;
         int recoveredValue12 = (int)(recoveredValue11);
         int recoveredValue13 = (int)(0);
         looprecoveredValue14: while (true) {
            if (recoveredValue13 >= recoveredValue10) {
               return;
            } else {
               java.lang.Object recoveredValue15 = recoveredValue8[recoveredValue12];
               java.lang.Object[] recoveredValue16 = (java.lang.Object[])((java.lang.Object)(recoveredValue15));
               java.lang.Object[] recoveredValue17 = (java.lang.Object[])((java.lang.Object)(recoveredValue16));
               java.lang.Object[] recoveredValue18 = recoveredValue17;
               java.lang.Object recoveredValue19 = recoveredValue17[0];
               java.lang.String recoveredValue20 = ((java.lang.Object)(recoveredValue19)).toString();
               java.lang.String recoveredValue21 = "1d5be4b5-fa4a-452d-9cdd-5db35105e7eb";
               boolean recoveredValue22 = ((java.lang.String)(recoveredValue20)).equals((java.lang.Object)(recoveredValue21));
               if ((recoveredValue22 ? 1 : 0) == 0) {
                  int recoveredValue23 = recoveredValue12 + (1);
                  int recoveredValue24 = (int)(recoveredValue23);
                  int recoveredValue25 = (int)(recoveredValue23);
                  recoveredValue12 = recoveredValue24;
                  recoveredValue13 = recoveredValue25;
                  continue looprecoveredValue14;
               } else {
                  java.lang.Object recoveredValue26 = recoveredValue18[1];
                  java.lang.Integer recoveredValue27 = (java.lang.Integer)((java.lang.Object)(recoveredValue26));
                  int recoveredValue28 = ((java.lang.Integer)(recoveredValue27)).intValue();
                  ((com.spire.presentation.packages.spromea)(arg1)).spr_u2520__u322D__u20DF_((int)(recoveredValue28));
                  int recoveredValue29 = recoveredValue12 + (1);
                  int recoveredValue30 = (int)(recoveredValue29);
                  int recoveredValue31 = (int)(recoveredValue29);
                  recoveredValue12 = recoveredValue30;
                  recoveredValue13 = recoveredValue31;
                  continue looprecoveredValue14;
               }
            }
         }
      }
   }
}
