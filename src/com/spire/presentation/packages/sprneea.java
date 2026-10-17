package com.spire.presentation.packages;

import java.awt.image.BufferedImage;
import java.io.IOException;
import javax.imageio.IIOImage;
import javax.imageio.ImageTypeSpecifier;
import javax.imageio.ImageWriteParam;
import javax.imageio.ImageWriter;
import javax.imageio.metadata.IIOMetadata;
import javax.imageio.spi.ImageWriterSpi;

public class sprneea extends ImageWriter {
   private int spr_u203C_;
   private int spr_u201D_;
   private spreen spr_u2031_ = null;

   @Override
   public IIOMetadata getDefaultStreamMetadata(ImageWriteParam imagewriteparam) {
      return null;
   }

   @Override
   public void write(IIOMetadata iiometadata, IIOImage iioimage, ImageWriteParam imagewriteparam) throws IOException {
      if (this.spr_u2031_ == null) {
         throw new spreica(sprudy.spr_u2156__u201C_/* $VF was: spr⅖“ */("7\u0014,\u0011-\u0015x\\eA6\u00144\ry"));
      }

      if (iioimage == null) {
         throw new IllegalArgumentException(sprmvo.spr_u2156__u201C_/* $VF was: spr⅖“ */("FlNfJ!\u0012<\u000foZmC "));
      }

      BufferedImage bufferedimage = (BufferedImage)iioimage.getRenderedImage();
      this.spr_u203C_ = (Integer)(
         bufferedimage.getProperty(sprudy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u00031\u0015+\u0011\b\b \u00044")).equals(BufferedImage.UndefinedProperty)
            ? bufferedimage.getColorModel().getPixelSize()
            : bufferedimage.getProperty(sprmvo.spr_u2156__u201C_/* $VF was: spr⅖“ */("Mh[r_QFyJm"))
      );
      this.spr_u201D_ = (Integer)(
         bufferedimage.getProperty(sprudy.spr_u2156__u201C_/* $VF was: spr⅖“ */("(\b \u00044'7\u00135\u0000,")).equals(BufferedImage.UndefinedProperty)
            ? 139273
            : bufferedimage.getProperty(sprmvo.spr_u2156__u201C_/* $VF was: spr⅖“ */("qFyJmin]lNu"))
      );
      if (this.spr_u203C_ != 48 && this.spr_u203C_ != 64) {
         this.spr_u2538__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr┸﻿—﻿— */(this.spr_u253A__u2120_/* $VF was: spr┺℠ */(bufferedimage), iioimage.getMetadata());
      } else {
         this.spr_u2508__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr┈﻿—﻿— */(iiometadata, iioimage, imagewriteparam);
      }
   }

   public sprneea(ImageWriterSpi imagewriterspi) {
      super(imagewriterspi);
   }

   @Override
   public IIOMetadata convertStreamMetadata(IIOMetadata iiometadata, ImageWriteParam imagewriteparam) {
      return null;
   }

   @Override
   public void setOutput(Object object) {
      if (object instanceof spreen) {
         this.spr_u2031_ = (spreen)object;
      } else {
         if (object != null) {
            throw new IllegalArgumentException(sprudy.spr_u2156__u201C_/* $VF was: spr⅖“ */("(4\r=\u00069\rx\u000e-\u0015(\u0014,A,\u0018(\u0004y"));
         }
      }
   }

   @Override
   public IIOMetadata getDefaultImageMetadata(ImageTypeSpecifier imagetypespecifier, ImageWriteParam imagewriteparam) {
      return null;
   }

   @Override
   public IIOMetadata convertImageMetadata(IIOMetadata iiometadata, ImageTypeSpecifier imagetypespecifier, ImageWriteParam imagewriteparam) {
      return null;
   }

   private java.awt.image.BufferedImage spr_u253A__u2120_(java.awt.image.BufferedImage arg0) {
      boolean recoveredValue0 = this.spr_u250B__uFEFF__u2014__uFEFF__u2014_((java.awt.image.BufferedImage)(arg0));
      if ((recoveredValue0 ? 1 : 0) == 0) {
         return (java.awt.image.BufferedImage)(arg0);
      } else {
         java.awt.image.BufferedImage recoveredValue1 = com.spire.presentation.packages.sprpdga.spr_u251D__u2046__uFEFF__u2014_((java.awt.image.BufferedImage)(arg0));
         return (java.awt.image.BufferedImage)(recoveredValue1);
      }
   }

   private void spr_u2538__uFEFF__u2014__uFEFF__u2014_(java.awt.image.BufferedImage arg0, javax.imageio.metadata.IIOMetadata arg1) {
      com.spire.presentation.packages.sprvnea recoveredValue3 = new com.spire.presentation.packages.sprvnea((int)((((java.awt.image.BufferedImage)(arg0)).getWidth())), (int)((((java.awt.image.BufferedImage)(arg0)).getHeight())));
      com.spire.presentation.packages.sprvnea recoveredValue4 = recoveredValue3;
      com.spire.presentation.packages.sprzmea recoveredValue5 = this.spr_u215C__u2120_((java.awt.image.BufferedImage)(arg0), (javax.imageio.metadata.IIOMetadata)(arg1));
      com.spire.presentation.packages.sprzmea recoveredValue6 = recoveredValue5;
      com.spire.presentation.packages.sprvna recoveredValue7 = ((com.spire.presentation.packages.sprzmea)(recoveredValue6)).spr_u2579__u2512_();
      ((com.spire.presentation.packages.sprvnea)(recoveredValue4)).spr_u00A7__u00AE__uFEFF__u2014_((com.spire.presentation.packages.sprvna)(recoveredValue7));
      java.awt.image.ColorModel recoveredValue8 = ((java.awt.image.BufferedImage)(arg0)).getColorModel();
      boolean recoveredValue9 = ((java.awt.image.ColorModel)(recoveredValue8)).hasAlpha();
      ((com.spire.presentation.packages.sprvnea)(recoveredValue4)).spr_u25A4__u00A7__uFEFF__u2014_((boolean)(recoveredValue9));
      com.spire.presentation.packages.sprcrfa recoveredValue10 = ((com.spire.presentation.packages.sprvnea)(recoveredValue4)).spr_u2122__u2013_();
      int[] recoveredValue11 = com.spire.presentation.packages.sprvqfa.spr_u222F__u2021__uFEFF__u2014_((java.awt.image.BufferedImage)(arg0));
      ((com.spire.presentation.packages.sprvnea)(recoveredValue4)).spr_u252C__u00A7__uFEFF__u2014_((com.spire.presentation.packages.sprcrfa)(recoveredValue10), (int[])(recoveredValue11));
      com.spire.presentation.packages.spreen recoveredValue12 = this.spr_u2031_;
      com.spire.presentation.packages.sprvnea.spr_u2507__u00A7__uFEFF__u2014_((com.spire.presentation.packages.spreen)(recoveredValue12), (com.spire.presentation.packages.sprtqea)(recoveredValue4), (com.spire.presentation.packages.sprzmea)(recoveredValue6));
      return;
   }

   private boolean spr_u250B__uFEFF__u2014__uFEFF__u2014_(java.awt.image.BufferedImage arg0) {
      int recoveredValue0 = this.spr_u203C_;
      if (recoveredValue0 == 16) {
         return ((1 & 1) != 0);
      } else {
         int recoveredValue1 = this.spr_u203C_;
         if (recoveredValue1 != 32) {
            int recoveredValue2 = this.spr_u201D_;
            if (recoveredValue2 != 8207) {
               return ((0 & 1) != 0);
            } else {
               return ((1 & 1) != 0);
            }
         } else {
            java.awt.image.ColorModel recoveredValue3 = ((java.awt.image.BufferedImage)(arg0)).getColorModel();
            int recoveredValue4 = ((java.awt.image.ColorModel)(recoveredValue3)).getNumColorComponents();
            if (recoveredValue4 != 3) {
               int recoveredValue5 = this.spr_u201D_;
               if (recoveredValue5 != 8207) {
                  return ((0 & 1) != 0);
               } else {
                  return ((1 & 1) != 0);
               }
            } else {
               int recoveredValue6 = this.spr_u201D_;
               if (recoveredValue6 == 139273) {
                  return ((1 & 1) != 0);
               } else {
                  int recoveredValue7 = this.spr_u201D_;
                  if (recoveredValue7 != 8207) {
                     return ((0 & 1) != 0);
                  } else {
                     return ((1 & 1) != 0);
                  }
               }
            }
         }
      }
   }

   private com.spire.presentation.packages.sprzmea spr_u215C__u2120_(java.awt.image.BufferedImage arg0, javax.imageio.metadata.IIOMetadata arg1) {
      com.spire.presentation.packages.sprzmea recoveredValue1 = new com.spire.presentation.packages.sprzmea();
      com.spire.presentation.packages.sprzmea recoveredValue2 = recoveredValue1;
      java.awt.image.ColorModel recoveredValue3 = ((java.awt.image.BufferedImage)(arg0)).getColorModel();
      boolean recoveredValue4 = ((java.lang.Object)(recoveredValue3) instanceof java.awt.image.IndexColorModel);
      if ((recoveredValue4 ? 1 : 0) == 0) {
         java.awt.image.ColorModel recoveredValue5 = ((java.awt.image.BufferedImage)(arg0)).getColorModel();
         boolean recoveredValue6 = ((java.awt.image.ColorModel)(recoveredValue5)).hasAlpha();
         if ((recoveredValue6 ? 1 : 0) != 0) {
            ((com.spire.presentation.packages.sprzmea)(recoveredValue2)).spr_u257B__u00A9__uFEFF__u2014_((int)(6));
            java.awt.image.ColorModel recoveredValue7 = ((java.awt.image.BufferedImage)(arg0)).getColorModel();
            int recoveredValue8 = ((java.awt.image.ColorModel)(recoveredValue7)).getComponentSize((int)(0));
            byte recoveredValue9 = (byte)(recoveredValue8);
            ((com.spire.presentation.packages.sprzmea)(recoveredValue2)).spr_u2339__u00AE__uFEFF__u2014_((byte)(recoveredValue9));
            com.spire.presentation.packages.sprcmfa recoveredValue11 = new com.spire.presentation.packages.sprcmfa();
            com.spire.presentation.packages.sprcmfa recoveredValue12 = recoveredValue11;
            java.lang.String recoveredValue13 = "\u0005(\b\u0000";
            java.lang.String recoveredValue14 = com.spire.presentation.packages.sprudy.spr_u2156__u201C_((java.lang.String)(recoveredValue13));
            java.lang.Object recoveredValue15 = ((java.awt.image.BufferedImage)(arg0)).getProperty((java.lang.String)(recoveredValue14));
            java.lang.Object recoveredValue16 = recoveredValue15;
            java.lang.String recoveredValue17 = "KqFX";
            java.lang.String recoveredValue18 = com.spire.presentation.packages.sprmvo.spr_u2156__u201C_((java.lang.String)(recoveredValue17));
            java.lang.Object recoveredValue19 = ((java.awt.image.BufferedImage)(arg0)).getProperty((java.lang.String)(recoveredValue18));
            java.lang.Object recoveredValue20 = recoveredValue19;
            java.lang.Object recoveredValue21 = java.awt.Image.UndefinedProperty;
            if (((java.lang.Object)(recoveredValue16)) == ((java.lang.Object)(recoveredValue21))) {
               java.lang.Object recoveredValue22 = java.awt.Image.UndefinedProperty;
               if (((java.lang.Object)(recoveredValue20)) == ((java.lang.Object)(recoveredValue22))) {
                  double recoveredValue23 = ((com.spire.presentation.packages.sprcmfa)(recoveredValue12)).spr_u2026__u2513_();
                  int recoveredValue24 = (recoveredValue23 > 0.0D ? 1 : recoveredValue23 == 0.0D ? 0 : -1);
                  if (recoveredValue24 != 0) {
                     ((com.spire.presentation.packages.sprzmea)(recoveredValue2)).spr_u2526__u00AE__uFEFF__u2014_((com.spire.presentation.packages.sprcmfa)(recoveredValue12));
                     return (com.spire.presentation.packages.sprzmea)(recoveredValue2);
                  } else {
                     double recoveredValue25 = ((com.spire.presentation.packages.sprcmfa)(recoveredValue12)).spr_u2544__u250F_();
                     int recoveredValue26 = (recoveredValue25 > 0.0D ? 1 : recoveredValue25 == 0.0D ? 0 : -1);
                     if (recoveredValue26 == 0) {
                        return (com.spire.presentation.packages.sprzmea)(recoveredValue2);
                     } else {
                        ((com.spire.presentation.packages.sprzmea)(recoveredValue2)).spr_u2526__u00AE__uFEFF__u2014_((com.spire.presentation.packages.sprcmfa)(recoveredValue12));
                        return (com.spire.presentation.packages.sprzmea)(recoveredValue2);
                     }
                  }
               } else {
                  java.lang.Number recoveredValue27 = (java.lang.Number)((java.lang.Object)(recoveredValue20));
                  double recoveredValue28 = ((java.lang.Number)(recoveredValue27)).doubleValue();
                  ((com.spire.presentation.packages.sprcmfa)(recoveredValue12)).spr_u258E__u2122__uFEFF__u2014_((double)(recoveredValue28));
                  double recoveredValue29 = ((com.spire.presentation.packages.sprcmfa)(recoveredValue12)).spr_u2026__u2513_();
                  int recoveredValue30 = (recoveredValue29 > 0.0D ? 1 : recoveredValue29 == 0.0D ? 0 : -1);
                  if (recoveredValue30 != 0) {
                     ((com.spire.presentation.packages.sprzmea)(recoveredValue2)).spr_u2526__u00AE__uFEFF__u2014_((com.spire.presentation.packages.sprcmfa)(recoveredValue12));
                     return (com.spire.presentation.packages.sprzmea)(recoveredValue2);
                  } else {
                     double recoveredValue31 = ((com.spire.presentation.packages.sprcmfa)(recoveredValue12)).spr_u2544__u250F_();
                     int recoveredValue32 = (recoveredValue31 > 0.0D ? 1 : recoveredValue31 == 0.0D ? 0 : -1);
                     if (recoveredValue32 == 0) {
                        return (com.spire.presentation.packages.sprzmea)(recoveredValue2);
                     } else {
                        ((com.spire.presentation.packages.sprzmea)(recoveredValue2)).spr_u2526__u00AE__uFEFF__u2014_((com.spire.presentation.packages.sprcmfa)(recoveredValue12));
                        return (com.spire.presentation.packages.sprzmea)(recoveredValue2);
                     }
                  }
               }
            } else {
               java.lang.Number recoveredValue33 = (java.lang.Number)((java.lang.Object)(recoveredValue16));
               double recoveredValue34 = ((java.lang.Number)(recoveredValue33)).doubleValue();
               ((com.spire.presentation.packages.sprcmfa)(recoveredValue12)).spr_u257C__u00A7__uFEFF__u2014_((double)(recoveredValue34));
               java.lang.Object recoveredValue35 = java.awt.Image.UndefinedProperty;
               if (((java.lang.Object)(recoveredValue20)) == ((java.lang.Object)(recoveredValue35))) {
                  double recoveredValue36 = ((com.spire.presentation.packages.sprcmfa)(recoveredValue12)).spr_u2026__u2513_();
                  int recoveredValue37 = (recoveredValue36 > 0.0D ? 1 : recoveredValue36 == 0.0D ? 0 : -1);
                  if (recoveredValue37 != 0) {
                     ((com.spire.presentation.packages.sprzmea)(recoveredValue2)).spr_u2526__u00AE__uFEFF__u2014_((com.spire.presentation.packages.sprcmfa)(recoveredValue12));
                     return (com.spire.presentation.packages.sprzmea)(recoveredValue2);
                  } else {
                     double recoveredValue38 = ((com.spire.presentation.packages.sprcmfa)(recoveredValue12)).spr_u2544__u250F_();
                     int recoveredValue39 = (recoveredValue38 > 0.0D ? 1 : recoveredValue38 == 0.0D ? 0 : -1);
                     if (recoveredValue39 == 0) {
                        return (com.spire.presentation.packages.sprzmea)(recoveredValue2);
                     } else {
                        ((com.spire.presentation.packages.sprzmea)(recoveredValue2)).spr_u2526__u00AE__uFEFF__u2014_((com.spire.presentation.packages.sprcmfa)(recoveredValue12));
                        return (com.spire.presentation.packages.sprzmea)(recoveredValue2);
                     }
                  }
               } else {
                  java.lang.Number recoveredValue40 = (java.lang.Number)((java.lang.Object)(recoveredValue20));
                  double recoveredValue41 = ((java.lang.Number)(recoveredValue40)).doubleValue();
                  ((com.spire.presentation.packages.sprcmfa)(recoveredValue12)).spr_u258E__u2122__uFEFF__u2014_((double)(recoveredValue41));
                  double recoveredValue42 = ((com.spire.presentation.packages.sprcmfa)(recoveredValue12)).spr_u2026__u2513_();
                  int recoveredValue43 = (recoveredValue42 > 0.0D ? 1 : recoveredValue42 == 0.0D ? 0 : -1);
                  if (recoveredValue43 != 0) {
                     ((com.spire.presentation.packages.sprzmea)(recoveredValue2)).spr_u2526__u00AE__uFEFF__u2014_((com.spire.presentation.packages.sprcmfa)(recoveredValue12));
                     return (com.spire.presentation.packages.sprzmea)(recoveredValue2);
                  } else {
                     double recoveredValue44 = ((com.spire.presentation.packages.sprcmfa)(recoveredValue12)).spr_u2544__u250F_();
                     int recoveredValue45 = (recoveredValue44 > 0.0D ? 1 : recoveredValue44 == 0.0D ? 0 : -1);
                     if (recoveredValue45 == 0) {
                        return (com.spire.presentation.packages.sprzmea)(recoveredValue2);
                     } else {
                        ((com.spire.presentation.packages.sprzmea)(recoveredValue2)).spr_u2526__u00AE__uFEFF__u2014_((com.spire.presentation.packages.sprcmfa)(recoveredValue12));
                        return (com.spire.presentation.packages.sprzmea)(recoveredValue2);
                     }
                  }
               }
            }
         } else {
            ((com.spire.presentation.packages.sprzmea)(recoveredValue2)).spr_u257B__u00A9__uFEFF__u2014_((int)(2));
            java.awt.image.ColorModel recoveredValue46 = ((java.awt.image.BufferedImage)(arg0)).getColorModel();
            int recoveredValue47 = ((java.awt.image.ColorModel)(recoveredValue46)).getComponentSize((int)(0));
            byte recoveredValue48 = (byte)(recoveredValue47);
            ((com.spire.presentation.packages.sprzmea)(recoveredValue2)).spr_u2339__u00AE__uFEFF__u2014_((byte)(recoveredValue48));
            com.spire.presentation.packages.sprcmfa recoveredValue50 = new com.spire.presentation.packages.sprcmfa();
            com.spire.presentation.packages.sprcmfa recoveredValue51 = recoveredValue50;
            java.lang.String recoveredValue52 = "\u0005(\b\u0000";
            java.lang.String recoveredValue53 = com.spire.presentation.packages.sprudy.spr_u2156__u201C_((java.lang.String)(recoveredValue52));
            java.lang.Object recoveredValue54 = ((java.awt.image.BufferedImage)(arg0)).getProperty((java.lang.String)(recoveredValue53));
            java.lang.Object recoveredValue55 = recoveredValue54;
            java.lang.String recoveredValue56 = "KqFX";
            java.lang.String recoveredValue57 = com.spire.presentation.packages.sprmvo.spr_u2156__u201C_((java.lang.String)(recoveredValue56));
            java.lang.Object recoveredValue58 = ((java.awt.image.BufferedImage)(arg0)).getProperty((java.lang.String)(recoveredValue57));
            java.lang.Object recoveredValue59 = recoveredValue58;
            java.lang.Object recoveredValue60 = java.awt.Image.UndefinedProperty;
            if (((java.lang.Object)(recoveredValue55)) == ((java.lang.Object)(recoveredValue60))) {
               java.lang.Object recoveredValue61 = java.awt.Image.UndefinedProperty;
               if (((java.lang.Object)(recoveredValue59)) == ((java.lang.Object)(recoveredValue61))) {
                  double recoveredValue62 = ((com.spire.presentation.packages.sprcmfa)(recoveredValue51)).spr_u2026__u2513_();
                  int recoveredValue63 = (recoveredValue62 > 0.0D ? 1 : recoveredValue62 == 0.0D ? 0 : -1);
                  if (recoveredValue63 != 0) {
                     ((com.spire.presentation.packages.sprzmea)(recoveredValue2)).spr_u2526__u00AE__uFEFF__u2014_((com.spire.presentation.packages.sprcmfa)(recoveredValue51));
                     return (com.spire.presentation.packages.sprzmea)(recoveredValue2);
                  } else {
                     double recoveredValue64 = ((com.spire.presentation.packages.sprcmfa)(recoveredValue51)).spr_u2544__u250F_();
                     int recoveredValue65 = (recoveredValue64 > 0.0D ? 1 : recoveredValue64 == 0.0D ? 0 : -1);
                     if (recoveredValue65 == 0) {
                        return (com.spire.presentation.packages.sprzmea)(recoveredValue2);
                     } else {
                        ((com.spire.presentation.packages.sprzmea)(recoveredValue2)).spr_u2526__u00AE__uFEFF__u2014_((com.spire.presentation.packages.sprcmfa)(recoveredValue51));
                        return (com.spire.presentation.packages.sprzmea)(recoveredValue2);
                     }
                  }
               } else {
                  java.lang.Number recoveredValue66 = (java.lang.Number)((java.lang.Object)(recoveredValue59));
                  double recoveredValue67 = ((java.lang.Number)(recoveredValue66)).doubleValue();
                  ((com.spire.presentation.packages.sprcmfa)(recoveredValue51)).spr_u258E__u2122__uFEFF__u2014_((double)(recoveredValue67));
                  double recoveredValue68 = ((com.spire.presentation.packages.sprcmfa)(recoveredValue51)).spr_u2026__u2513_();
                  int recoveredValue69 = (recoveredValue68 > 0.0D ? 1 : recoveredValue68 == 0.0D ? 0 : -1);
                  if (recoveredValue69 != 0) {
                     ((com.spire.presentation.packages.sprzmea)(recoveredValue2)).spr_u2526__u00AE__uFEFF__u2014_((com.spire.presentation.packages.sprcmfa)(recoveredValue51));
                     return (com.spire.presentation.packages.sprzmea)(recoveredValue2);
                  } else {
                     double recoveredValue70 = ((com.spire.presentation.packages.sprcmfa)(recoveredValue51)).spr_u2544__u250F_();
                     int recoveredValue71 = (recoveredValue70 > 0.0D ? 1 : recoveredValue70 == 0.0D ? 0 : -1);
                     if (recoveredValue71 == 0) {
                        return (com.spire.presentation.packages.sprzmea)(recoveredValue2);
                     } else {
                        ((com.spire.presentation.packages.sprzmea)(recoveredValue2)).spr_u2526__u00AE__uFEFF__u2014_((com.spire.presentation.packages.sprcmfa)(recoveredValue51));
                        return (com.spire.presentation.packages.sprzmea)(recoveredValue2);
                     }
                  }
               }
            } else {
               java.lang.Number recoveredValue72 = (java.lang.Number)((java.lang.Object)(recoveredValue55));
               double recoveredValue73 = ((java.lang.Number)(recoveredValue72)).doubleValue();
               ((com.spire.presentation.packages.sprcmfa)(recoveredValue51)).spr_u257C__u00A7__uFEFF__u2014_((double)(recoveredValue73));
               java.lang.Object recoveredValue74 = java.awt.Image.UndefinedProperty;
               if (((java.lang.Object)(recoveredValue59)) == ((java.lang.Object)(recoveredValue74))) {
                  double recoveredValue75 = ((com.spire.presentation.packages.sprcmfa)(recoveredValue51)).spr_u2026__u2513_();
                  int recoveredValue76 = (recoveredValue75 > 0.0D ? 1 : recoveredValue75 == 0.0D ? 0 : -1);
                  if (recoveredValue76 != 0) {
                     ((com.spire.presentation.packages.sprzmea)(recoveredValue2)).spr_u2526__u00AE__uFEFF__u2014_((com.spire.presentation.packages.sprcmfa)(recoveredValue51));
                     return (com.spire.presentation.packages.sprzmea)(recoveredValue2);
                  } else {
                     double recoveredValue77 = ((com.spire.presentation.packages.sprcmfa)(recoveredValue51)).spr_u2544__u250F_();
                     int recoveredValue78 = (recoveredValue77 > 0.0D ? 1 : recoveredValue77 == 0.0D ? 0 : -1);
                     if (recoveredValue78 == 0) {
                        return (com.spire.presentation.packages.sprzmea)(recoveredValue2);
                     } else {
                        ((com.spire.presentation.packages.sprzmea)(recoveredValue2)).spr_u2526__u00AE__uFEFF__u2014_((com.spire.presentation.packages.sprcmfa)(recoveredValue51));
                        return (com.spire.presentation.packages.sprzmea)(recoveredValue2);
                     }
                  }
               } else {
                  java.lang.Number recoveredValue79 = (java.lang.Number)((java.lang.Object)(recoveredValue59));
                  double recoveredValue80 = ((java.lang.Number)(recoveredValue79)).doubleValue();
                  ((com.spire.presentation.packages.sprcmfa)(recoveredValue51)).spr_u258E__u2122__uFEFF__u2014_((double)(recoveredValue80));
                  double recoveredValue81 = ((com.spire.presentation.packages.sprcmfa)(recoveredValue51)).spr_u2026__u2513_();
                  int recoveredValue82 = (recoveredValue81 > 0.0D ? 1 : recoveredValue81 == 0.0D ? 0 : -1);
                  if (recoveredValue82 != 0) {
                     ((com.spire.presentation.packages.sprzmea)(recoveredValue2)).spr_u2526__u00AE__uFEFF__u2014_((com.spire.presentation.packages.sprcmfa)(recoveredValue51));
                     return (com.spire.presentation.packages.sprzmea)(recoveredValue2);
                  } else {
                     double recoveredValue83 = ((com.spire.presentation.packages.sprcmfa)(recoveredValue51)).spr_u2544__u250F_();
                     int recoveredValue84 = (recoveredValue83 > 0.0D ? 1 : recoveredValue83 == 0.0D ? 0 : -1);
                     if (recoveredValue84 == 0) {
                        return (com.spire.presentation.packages.sprzmea)(recoveredValue2);
                     } else {
                        ((com.spire.presentation.packages.sprzmea)(recoveredValue2)).spr_u2526__u00AE__uFEFF__u2014_((com.spire.presentation.packages.sprcmfa)(recoveredValue51));
                        return (com.spire.presentation.packages.sprzmea)(recoveredValue2);
                     }
                  }
               }
            }
         }
      } else {
         ((com.spire.presentation.packages.sprzmea)(recoveredValue2)).spr_u257B__u00A9__uFEFF__u2014_((int)(3));
         java.awt.image.ColorModel recoveredValue85 = ((java.awt.image.BufferedImage)(arg0)).getColorModel();
         int recoveredValue86 = ((java.awt.image.ColorModel)(recoveredValue85)).getPixelSize();
         byte recoveredValue87 = (byte)(recoveredValue86);
         ((com.spire.presentation.packages.sprzmea)(recoveredValue2)).spr_u2339__u00AE__uFEFF__u2014_((byte)(recoveredValue87));
         java.awt.image.ColorModel recoveredValue88 = ((java.awt.image.BufferedImage)(arg0)).getColorModel();
         java.awt.image.IndexColorModel recoveredValue89 = (java.awt.image.IndexColorModel)((java.lang.Object)(recoveredValue88));
         java.awt.image.IndexColorModel recoveredValue90 = recoveredValue89;
         int recoveredValue91 = ((java.awt.image.IndexColorModel)(recoveredValue89)).getMapSize();
         int[] recoveredValue92 = new int[recoveredValue91];
         int[] recoveredValue93 = recoveredValue92;
         ((java.awt.image.IndexColorModel)(recoveredValue89)).getRGBs((int[])(recoveredValue92));
         com.spire.presentation.packages.spriofa recoveredValue95 = new com.spire.presentation.packages.spriofa((int[])(recoveredValue93));
         ((com.spire.presentation.packages.sprzmea)(recoveredValue2)).spr_u00A7__u00AE__uFEFF__u2014_((com.spire.presentation.packages.sprvna)(recoveredValue95));
         com.spire.presentation.packages.sprcmfa recoveredValue97 = new com.spire.presentation.packages.sprcmfa();
         com.spire.presentation.packages.sprcmfa recoveredValue98 = recoveredValue97;
         java.lang.String recoveredValue99 = "\u0005(\b\u0000";
         java.lang.String recoveredValue100 = com.spire.presentation.packages.sprudy.spr_u2156__u201C_((java.lang.String)(recoveredValue99));
         java.lang.Object recoveredValue101 = ((java.awt.image.BufferedImage)(arg0)).getProperty((java.lang.String)(recoveredValue100));
         java.lang.Object recoveredValue102 = recoveredValue101;
         java.lang.String recoveredValue103 = "KqFX";
         java.lang.String recoveredValue104 = com.spire.presentation.packages.sprmvo.spr_u2156__u201C_((java.lang.String)(recoveredValue103));
         java.lang.Object recoveredValue105 = ((java.awt.image.BufferedImage)(arg0)).getProperty((java.lang.String)(recoveredValue104));
         java.lang.Object recoveredValue106 = recoveredValue105;
         java.lang.Object recoveredValue107 = java.awt.Image.UndefinedProperty;
         if (((java.lang.Object)(recoveredValue102)) == ((java.lang.Object)(recoveredValue107))) {
            java.lang.Object recoveredValue108 = java.awt.Image.UndefinedProperty;
            if (((java.lang.Object)(recoveredValue106)) == ((java.lang.Object)(recoveredValue108))) {
               double recoveredValue109 = ((com.spire.presentation.packages.sprcmfa)(recoveredValue98)).spr_u2026__u2513_();
               int recoveredValue110 = (recoveredValue109 > 0.0D ? 1 : recoveredValue109 == 0.0D ? 0 : -1);
               if (recoveredValue110 != 0) {
                  ((com.spire.presentation.packages.sprzmea)(recoveredValue2)).spr_u2526__u00AE__uFEFF__u2014_((com.spire.presentation.packages.sprcmfa)(recoveredValue98));
                  return (com.spire.presentation.packages.sprzmea)(recoveredValue2);
               } else {
                  double recoveredValue111 = ((com.spire.presentation.packages.sprcmfa)(recoveredValue98)).spr_u2544__u250F_();
                  int recoveredValue112 = (recoveredValue111 > 0.0D ? 1 : recoveredValue111 == 0.0D ? 0 : -1);
                  if (recoveredValue112 == 0) {
                     return (com.spire.presentation.packages.sprzmea)(recoveredValue2);
                  } else {
                     ((com.spire.presentation.packages.sprzmea)(recoveredValue2)).spr_u2526__u00AE__uFEFF__u2014_((com.spire.presentation.packages.sprcmfa)(recoveredValue98));
                     return (com.spire.presentation.packages.sprzmea)(recoveredValue2);
                  }
               }
            } else {
               java.lang.Number recoveredValue113 = (java.lang.Number)((java.lang.Object)(recoveredValue106));
               double recoveredValue114 = ((java.lang.Number)(recoveredValue113)).doubleValue();
               ((com.spire.presentation.packages.sprcmfa)(recoveredValue98)).spr_u258E__u2122__uFEFF__u2014_((double)(recoveredValue114));
               double recoveredValue115 = ((com.spire.presentation.packages.sprcmfa)(recoveredValue98)).spr_u2026__u2513_();
               int recoveredValue116 = (recoveredValue115 > 0.0D ? 1 : recoveredValue115 == 0.0D ? 0 : -1);
               if (recoveredValue116 != 0) {
                  ((com.spire.presentation.packages.sprzmea)(recoveredValue2)).spr_u2526__u00AE__uFEFF__u2014_((com.spire.presentation.packages.sprcmfa)(recoveredValue98));
                  return (com.spire.presentation.packages.sprzmea)(recoveredValue2);
               } else {
                  double recoveredValue117 = ((com.spire.presentation.packages.sprcmfa)(recoveredValue98)).spr_u2544__u250F_();
                  int recoveredValue118 = (recoveredValue117 > 0.0D ? 1 : recoveredValue117 == 0.0D ? 0 : -1);
                  if (recoveredValue118 == 0) {
                     return (com.spire.presentation.packages.sprzmea)(recoveredValue2);
                  } else {
                     ((com.spire.presentation.packages.sprzmea)(recoveredValue2)).spr_u2526__u00AE__uFEFF__u2014_((com.spire.presentation.packages.sprcmfa)(recoveredValue98));
                     return (com.spire.presentation.packages.sprzmea)(recoveredValue2);
                  }
               }
            }
         } else {
            java.lang.Number recoveredValue119 = (java.lang.Number)((java.lang.Object)(recoveredValue102));
            double recoveredValue120 = ((java.lang.Number)(recoveredValue119)).doubleValue();
            ((com.spire.presentation.packages.sprcmfa)(recoveredValue98)).spr_u257C__u00A7__uFEFF__u2014_((double)(recoveredValue120));
            java.lang.Object recoveredValue121 = java.awt.Image.UndefinedProperty;
            if (((java.lang.Object)(recoveredValue106)) == ((java.lang.Object)(recoveredValue121))) {
               double recoveredValue122 = ((com.spire.presentation.packages.sprcmfa)(recoveredValue98)).spr_u2026__u2513_();
               int recoveredValue123 = (recoveredValue122 > 0.0D ? 1 : recoveredValue122 == 0.0D ? 0 : -1);
               if (recoveredValue123 != 0) {
                  ((com.spire.presentation.packages.sprzmea)(recoveredValue2)).spr_u2526__u00AE__uFEFF__u2014_((com.spire.presentation.packages.sprcmfa)(recoveredValue98));
                  return (com.spire.presentation.packages.sprzmea)(recoveredValue2);
               } else {
                  double recoveredValue124 = ((com.spire.presentation.packages.sprcmfa)(recoveredValue98)).spr_u2544__u250F_();
                  int recoveredValue125 = (recoveredValue124 > 0.0D ? 1 : recoveredValue124 == 0.0D ? 0 : -1);
                  if (recoveredValue125 == 0) {
                     return (com.spire.presentation.packages.sprzmea)(recoveredValue2);
                  } else {
                     ((com.spire.presentation.packages.sprzmea)(recoveredValue2)).spr_u2526__u00AE__uFEFF__u2014_((com.spire.presentation.packages.sprcmfa)(recoveredValue98));
                     return (com.spire.presentation.packages.sprzmea)(recoveredValue2);
                  }
               }
            } else {
               java.lang.Number recoveredValue126 = (java.lang.Number)((java.lang.Object)(recoveredValue106));
               double recoveredValue127 = ((java.lang.Number)(recoveredValue126)).doubleValue();
               ((com.spire.presentation.packages.sprcmfa)(recoveredValue98)).spr_u258E__u2122__uFEFF__u2014_((double)(recoveredValue127));
               double recoveredValue128 = ((com.spire.presentation.packages.sprcmfa)(recoveredValue98)).spr_u2026__u2513_();
               int recoveredValue129 = (recoveredValue128 > 0.0D ? 1 : recoveredValue128 == 0.0D ? 0 : -1);
               if (recoveredValue129 != 0) {
                  ((com.spire.presentation.packages.sprzmea)(recoveredValue2)).spr_u2526__u00AE__uFEFF__u2014_((com.spire.presentation.packages.sprcmfa)(recoveredValue98));
                  return (com.spire.presentation.packages.sprzmea)(recoveredValue2);
               } else {
                  double recoveredValue130 = ((com.spire.presentation.packages.sprcmfa)(recoveredValue98)).spr_u2544__u250F_();
                  int recoveredValue131 = (recoveredValue130 > 0.0D ? 1 : recoveredValue130 == 0.0D ? 0 : -1);
                  if (recoveredValue131 == 0) {
                     return (com.spire.presentation.packages.sprzmea)(recoveredValue2);
                  } else {
                     ((com.spire.presentation.packages.sprzmea)(recoveredValue2)).spr_u2526__u00AE__uFEFF__u2014_((com.spire.presentation.packages.sprcmfa)(recoveredValue98));
                     return (com.spire.presentation.packages.sprzmea)(recoveredValue2);
                  }
               }
            }
         }
      }
   }

   private void spr_u2508__uFEFF__u2014__uFEFF__u2014_(javax.imageio.metadata.IIOMetadata arg0, javax.imageio.IIOImage arg1, javax.imageio.ImageWriteParam arg2) throws java.io.IOException {
      javax.imageio.stream.MemoryCacheImageOutputStream recoveredValue3 = new javax.imageio.stream.MemoryCacheImageOutputStream((java.io.OutputStream)((((com.spire.presentation.packages.spreen)((((com.spire.presentation.packages.sprneea)(this)).spr_u2031_))).spr_u2593__u2502_())));
      javax.imageio.stream.MemoryCacheImageOutputStream recoveredValue4 = recoveredValue3;
      com.spire.presentation.packages.sprmeea recoveredValue7 = new com.spire.presentation.packages.sprmeea((javax.imageio.spi.ImageWriterSpi)((super.originatingProvider)));
      com.spire.presentation.packages.sprmeea recoveredValue8 = recoveredValue7;
      ((com.spire.presentation.packages.sprmeea)(recoveredValue8)).setOutput((java.lang.Object)(recoveredValue4));
      ((com.spire.presentation.packages.sprmeea)(recoveredValue8)).write((javax.imageio.metadata.IIOMetadata)(arg0), (javax.imageio.IIOImage)(arg1), (javax.imageio.ImageWriteParam)(arg2));
      ((javax.imageio.stream.ImageOutputStream)(recoveredValue4)).flush();
      return;
   }
}
