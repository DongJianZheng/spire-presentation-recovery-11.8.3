package com.spire.presentation.packages;

import java.awt.Color;
import java.awt.PaintContext;
import java.awt.Rectangle;
import java.awt.RenderingHints;
import java.awt.geom.AffineTransform;
import java.awt.geom.NoninvertibleTransformException;
import java.awt.geom.Rectangle2D;
import java.awt.image.ColorModel;
import java.awt.image.DataBufferInt;
import java.awt.image.DirectColorModel;
import java.awt.image.Raster;
import java.awt.image.SinglePixelPackedSampleModel;
import java.lang.ref.SoftReference;
import java.lang.ref.WeakReference;

public abstract class sprczfa implements PaintContext {
   public int[] spr_u2042_;
   private float[] spr_u2030_;
   public static final int spr_uFE3C_ = 255;
   public ColorModel spr_u2023_;
   public int spr_u2013_;
   public Raster spr_uFEFF__u2014_;
   private final float[] spr_u00AC_;
   public static final int spr_uFE3B_ = 256;
   public sprzbga spr_u203B_;
   private static final int[] spr_u00A7_;
   public boolean spr_u2046_;
   public spruwfa spr_u2122_;
   private int spr_u2021_;
   public double spr_u2022_;
   public double spr_u00AE_;
   public double spr_u00A9_;
   public static WeakReference<Raster> spr_u2019_;
   private static final int[] spr_u00B6_;
   public double spr_u201C_;
   public double spr_u2018_;
   private static final int spr_u2020_ = 5000;
   private int[][] spr_u2026_;
   public double spr_u203C_;
   private static ColorModel spr_u201D_ = new DirectColorModel(24, 16711680, 65280, 255);
   public static ColorModel spr_u2031_;

   public final int spr_u2542__u2046__uFEFF__u2014_/* $VF was: spr╂⁆﻿— */(float f, float f1, float f2) {
      sprczfa sprczfa;
      label80: {
         if ((!(f1 >= -0.001) || !(f1 <= 0.001)) && this.spr_u2122_ != spruwfa.spr_u201D_) {
            if (this.spr_u2122_ == spruwfa.spr_u2026_) {
               if (f > 1.0F && f < 1.001F) {
                  f = 1.0F;
               }

               if (f != 1.0F) {
                  f -= (int)f;
               }

               if (f < 0.0F) {
                  f++;
                  sprczfa = this;
                  break label80;
               }
            } else {
               if (f < 0.0F) {
                  f = -f;
               }

               int i = (int)f;
               f -= i;
               if ((i & 1) == 1) {
                  f = 1.0F - f;
               }
            }
         } else {
            if (f > 1.0F) {
               f = 1.0F;
               sprczfa = this;
               break label80;
            }

            if (f < 0.0F) {
               f = 0.0F;
               sprczfa = this;
               break label80;
            }
         }

         sprczfa = this;
      }

      if (sprczfa.spr_u2046_) {
         if (f < f1) {
            f /= f1;
            sprczfa = this;
         } else if (f1 == 1.0F) {
            f = 1.0F;
            sprczfa = this;
         } else {
            f = 1.0F - (f - f1) / (1.0F - f1);
            sprczfa = this;
         }

         return sprczfa.spr_u2042_[(int)(f * this.spr_u2013_ * f2)];
      } else {
         int k;
         for (int l = k = 0; l < this.spr_u2026_.length; l = ++k) {
            if (f < this.spr_u00AC_[k + 1]) {
               int j = (int)((f - this.spr_u00AC_[k]) / this.spr_u2030_[k] * Math.round(255.0F * f2));
               return this.spr_u2026_[k][j];
            }
         }

         return this.spr_u2026_[this.spr_u2026_.length - 1][255];
      }
   }

   public abstract void spr_u215E__u2020__uFEFF__u2014_/* $VF was: spr⅞†﻿— */(int[] aint, int i, int j, int k, int l, int i1, int j1);

   public sprczfa(
      sprehga sprehga,
      ColorModel colormodel,
      Rectangle rectangle,
      Rectangle2D rectangle2d,
      AffineTransform affinetransform,
      RenderingHints renderinghints,
      float[] afloat,
      Color[] acolor,
      spruwfa spruwfa,
      sprzbga sprzbga
   ) {
      if (rectangle == null) {
         throw new NullPointerException(sprqsfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0018`*l?`|g3p2a/%?d2k3q|g9%2p0i"));
      }

      if (rectangle2d == null) {
         throw new NullPointerException(spryky.spr_u2156__u201C_/* $VF was: spr⅖“ */("(!\u0018 ]0\u0012'\u00136\u000er\u001e3\u0013<\u0012&]0\u0018r\u0013'\u0011>"));
      }

      if (affinetransform == null) {
         throw new NullPointerException(sprqsfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\bw=k/c3w1%?d2k3q|g9%2p0i"));
      }

      if (renderinghints == null) {
         throw new NullPointerException(
            spryky.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0000\u0018<\u00197\u000f;\u001355;\u0013&\u000er\u001e3\u0013<\u0012&]0\u0018r\u0013'\u0011>")
         );
      }

      AffineTransform affinetransform1;
      try {
         affinetransform1 = affinetransform.createInverse();
      } catch (NoninvertibleTransformException noninvertibletransformexception) {
         affinetransform1 = new AffineTransform();
      }

      double[] adouble1 = new double[6];
      boolean flag = true;
      double[] adouble = adouble1;
      affinetransform1.getMatrix(adouble);
      this.spr_u00AE_ = adouble[0];
      this.spr_u203C_ = adouble[1];
      this.spr_u2022_ = adouble[2];
      this.spr_u00A9_ = adouble[3];
      this.spr_u2018_ = adouble[4];
      this.spr_u201C_ = adouble[5];
      this.spr_u2122_ = spruwfa;
      this.spr_u203B_ = sprzbga;
      this.spr_u00AC_ = afloat;
      int[] aint = sprehga.spr_u00A9_ != null ? sprehga.spr_u00A9_.get() : null;
      int[][] aint1 = sprehga.spr_u203C_ != null ? sprehga.spr_u203C_.get() : (int[][])null;
      if (aint == null && aint1 == null) {
         this.spr_u25CF__u2020__uFEFF__u2014_/* $VF was: spr●†﻿— */(acolor);
         sprehga.spr_u201D_ = this.spr_u2023_;
         sprehga.spr_u2019_ = this.spr_u2030_;
         sprehga.spr_u201C_ = this.spr_u2046_;
         if (this.spr_u2046_) {
            sprehga.spr_u00B6_ = this.spr_u2013_;
            sprehga.spr_u00A9_ = new SoftReference<>(this.spr_u2042_);
         } else {
            sprehga.spr_u203C_ = new SoftReference<>(this.spr_u2026_);
         }
      } else {
         this.spr_u2023_ = sprehga.spr_u201D_;
         this.spr_u2030_ = sprehga.spr_u2019_;
         this.spr_u2046_ = sprehga.spr_u201C_;
         this.spr_u2042_ = aint;
         this.spr_u2013_ = sprehga.spr_u00B6_;
         this.spr_u2026_ = aint1;
      }
   }

   @Override
   public final Raster getRaster(int i, int j, int k, int l) {
      Raster raster = this.spr_uFEFF__u2014_;
      if (this.spr_uFEFF__u2014_ == null || raster.getWidth() < k || raster.getHeight() < l) {
         this.spr_uFEFF__u2014_ = raster = spr_u2023__u2046__uFEFF__u2014_/* $VF was: spr‣⁆﻿— */(this.spr_u2023_, k, l);
      }

      DataBufferInt databufferint = (DataBufferInt)raster.getDataBuffer();
      int[] aint = databufferint.getData(0);
      int i1 = databufferint.getOffset();
      int j1 = ((SinglePixelPackedSampleModel)raster.getSampleModel()).getScanlineStride() - k;
      this.spr_u215E__u2020__uFEFF__u2014_/* $VF was: spr⅞†﻿— */(aint, i1, j1, i, j, k, l);
      return raster;
   }

   @Override
   public final ColorModel getColorModel() {
      return this.spr_u2023_;
   }

   static {
      int[] aint = new int[256];
      int l = 1;
      spr_u00A7_ = aint;
      aint = new int[256];
      l = 1;
      spr_u00B6_ = aint;

      int i;
      for (int j = i = 0; j < 256; j = i) {
         spr_u00A7_[i] = spr_u244A__u2046__uFEFF__u2014_/* $VF was: spr⑊⁆﻿— */(i);
         aint = spr_u00B6_;
         int k = i;
         l = spr_u3180__u2046__uFEFF__u2014_/* $VF was: sprㆀ⁆﻿— */(i);
         i++;
         aint[k] = l;
      }
   }

   @Override
   public final void dispose() {
      if (this.spr_uFEFF__u2014_ != null) {
         spr_u258D__u2046__uFEFF__u2014_/* $VF was: spr▍⁆﻿— */(this.spr_u2023_, this.spr_uFEFF__u2014_);
         this.spr_uFEFF__u2014_ = null;
      }
   }

   private static int spr_u3180__u2046__uFEFF__u2014_(int arg0) {
      float recoveredValue0 = (float)(arg0);
      float recoveredValue1 = (recoveredValue0 / 255.0F);
      float recoveredValue2 = recoveredValue1;
      double recoveredValue3 = (double)(recoveredValue1);
      int recoveredValue4 = (recoveredValue3 < 0.0031308D ? -1 : recoveredValue3 == 0.0031308D ? 0 : 1);
      if (recoveredValue4 > 0) {
         double recoveredValue5 = (double)(recoveredValue2);
         double recoveredValue6 = java.lang.Math.pow((double)(recoveredValue5), (double)(0.4166666666666667D));
         float recoveredValue7 = (float)(recoveredValue6);
         float recoveredValue8 = (1.0549999475479126F * recoveredValue7);
         float recoveredValue9 = (recoveredValue8 - 0.054999999701976776F);
         float recoveredValue10 = recoveredValue9;
         float recoveredValue11 = (recoveredValue9 * 255.0F);
         int recoveredValue12 = java.lang.Math.round((float)(recoveredValue11));
         return (int)(recoveredValue12);
      } else {
         float recoveredValue13 = (recoveredValue2 * 12.920000076293945F);
         float recoveredValue14 = recoveredValue13;
         float recoveredValue15 = (recoveredValue13 * 255.0F);
         int recoveredValue16 = java.lang.Math.round((float)(recoveredValue15));
         return (int)(recoveredValue16);
      }
   }

   private static synchronized java.awt.image.Raster spr_u2023__u2046__uFEFF__u2014_(java.awt.image.ColorModel arg0, int arg1, int arg2) {
      java.awt.image.ColorModel recoveredValue0 = com.spire.presentation.packages.sprczfa.spr_u2031_;
      if (((java.lang.Object)(arg0)) != ((java.lang.Object)(recoveredValue0))) {
         java.awt.image.WritableRaster recoveredValue1 = ((java.awt.image.ColorModel)(arg0)).createCompatibleWritableRaster((int)(arg1), (int)(arg2));
         return (java.awt.image.Raster)(recoveredValue1);
      } else {
         java.lang.ref.WeakReference recoveredValue2 = com.spire.presentation.packages.sprczfa.spr_u2019_;
         if (recoveredValue2 == null) {
            java.awt.image.WritableRaster recoveredValue3 = ((java.awt.image.ColorModel)(arg0)).createCompatibleWritableRaster((int)(arg1), (int)(arg2));
            return (java.awt.image.Raster)(recoveredValue3);
         } else {
            java.lang.ref.WeakReference recoveredValue4 = com.spire.presentation.packages.sprczfa.spr_u2019_;
            java.lang.Object recoveredValue5 = ((java.lang.ref.WeakReference)(recoveredValue4)).get();
            java.awt.image.Raster recoveredValue6 = (java.awt.image.Raster)(recoveredValue5);
            java.awt.image.Raster recoveredValue7 = recoveredValue6;
            if (recoveredValue6 == null) {
               java.awt.image.WritableRaster recoveredValue8 = ((java.awt.image.ColorModel)(arg0)).createCompatibleWritableRaster((int)(arg1), (int)(arg2));
               return (java.awt.image.Raster)(recoveredValue8);
            } else {
               int recoveredValue9 = ((java.awt.image.Raster)(recoveredValue7)).getWidth();
               if (recoveredValue9 < arg1) {
                  java.awt.image.WritableRaster recoveredValue10 = ((java.awt.image.ColorModel)(arg0)).createCompatibleWritableRaster((int)(arg1), (int)(arg2));
                  return (java.awt.image.Raster)(recoveredValue10);
               } else {
                  int recoveredValue11 = ((java.awt.image.Raster)(recoveredValue7)).getHeight();
                  if (recoveredValue11 < arg2) {
                     java.awt.image.WritableRaster recoveredValue12 = ((java.awt.image.ColorModel)(arg0)).createCompatibleWritableRaster((int)(arg1), (int)(arg2));
                     return (java.awt.image.Raster)(recoveredValue12);
                  } else {
                     com.spire.presentation.packages.sprczfa.spr_u2019_ = null;
                     return (java.awt.image.Raster)(recoveredValue7);
                  }
               }
            }
         }
      }
   }

   private static int spr_u244A__u2046__uFEFF__u2014_(int arg0) {
      float recoveredValue0 = (float)(arg0);
      float recoveredValue1 = (recoveredValue0 / 255.0F);
      float recoveredValue2 = recoveredValue1;
      int recoveredValue3 = (recoveredValue1 < 0.040449999272823334F ? -1 : recoveredValue1 == 0.040449999272823334F ? 0 : 1);
      if (recoveredValue3 > 0) {
         double recoveredValue4 = (double)(recoveredValue2);
         double recoveredValue5 = (recoveredValue4 + 0.055D);
         double recoveredValue6 = (recoveredValue5 / 1.055D);
         double recoveredValue7 = java.lang.Math.pow((double)(recoveredValue6), (double)(2.4D));
         float recoveredValue8 = (float)(recoveredValue7);
         float recoveredValue9 = recoveredValue8;
         float recoveredValue10 = (recoveredValue8 * 255.0F);
         int recoveredValue11 = java.lang.Math.round((float)(recoveredValue10));
         return (int)(recoveredValue11);
      } else {
         float recoveredValue12 = (recoveredValue2 / 12.920000076293945F);
         float recoveredValue13 = recoveredValue12;
         float recoveredValue14 = (recoveredValue12 * 255.0F);
         int recoveredValue15 = java.lang.Math.round((float)(recoveredValue14));
         return (int)(recoveredValue15);
      }
   }

   private static synchronized void spr_u258D__u2046__uFEFF__u2014_(java.awt.image.ColorModel arg0, java.awt.image.Raster arg1) {
      java.lang.ref.WeakReference recoveredValue0 = com.spire.presentation.packages.sprczfa.spr_u2019_;
      if (recoveredValue0 == null) {
         com.spire.presentation.packages.sprczfa.spr_u2031_ = arg0;
         java.lang.ref.WeakReference recoveredValue2 = new java.lang.ref.WeakReference((java.lang.Object)(arg1));
         com.spire.presentation.packages.sprczfa.spr_u2019_ = recoveredValue2;
         return;
      } else {
         java.lang.ref.WeakReference recoveredValue3 = com.spire.presentation.packages.sprczfa.spr_u2019_;
         java.lang.Object recoveredValue4 = ((java.lang.ref.WeakReference)(recoveredValue3)).get();
         java.awt.image.Raster recoveredValue5 = (java.awt.image.Raster)(recoveredValue4);
         java.awt.image.Raster recoveredValue6 = recoveredValue5;
         if (recoveredValue5 == null) {
            com.spire.presentation.packages.sprczfa.spr_u2031_ = arg0;
            java.lang.ref.WeakReference recoveredValue8 = new java.lang.ref.WeakReference((java.lang.Object)(arg1));
            com.spire.presentation.packages.sprczfa.spr_u2019_ = recoveredValue8;
            return;
         } else {
            int recoveredValue9 = ((java.awt.image.Raster)(recoveredValue6)).getWidth();
            int recoveredValue10 = recoveredValue9;
            int recoveredValue11 = ((java.awt.image.Raster)(recoveredValue6)).getHeight();
            int recoveredValue12 = recoveredValue11;
            int recoveredValue13 = ((java.awt.image.Raster)(arg1)).getWidth();
            int recoveredValue14 = recoveredValue13;
            int recoveredValue15 = ((java.awt.image.Raster)(arg1)).getHeight();
            int recoveredValue16 = recoveredValue15;
            if (recoveredValue10 < recoveredValue14) {
               int recoveredValue17 = (recoveredValue10 * recoveredValue12);
               int recoveredValue18 = (recoveredValue14 * recoveredValue16);
               if (recoveredValue17 < recoveredValue18) {
                  com.spire.presentation.packages.sprczfa.spr_u2031_ = arg0;
                  java.lang.ref.WeakReference recoveredValue20 = new java.lang.ref.WeakReference((java.lang.Object)(arg1));
                  com.spire.presentation.packages.sprczfa.spr_u2019_ = recoveredValue20;
                  return;
               } else {
                  return;
               }
            } else {
               if (recoveredValue12 < recoveredValue16) {
                  int recoveredValue21 = (recoveredValue10 * recoveredValue12);
                  int recoveredValue22 = (recoveredValue14 * recoveredValue16);
                  if (recoveredValue21 < recoveredValue22) {
                     com.spire.presentation.packages.sprczfa.spr_u2031_ = arg0;
                     java.lang.ref.WeakReference recoveredValue24 = new java.lang.ref.WeakReference((java.lang.Object)(arg1));
                     com.spire.presentation.packages.sprczfa.spr_u2019_ = recoveredValue24;
                     return;
                  } else {
                     return;
                  }
               } else {
                  return;
               }
            }
         }
      }
   }

   private void spr_u25CF__u2020__uFEFF__u2014_(java.awt.Color[] arg0) {
      com.spire.presentation.packages.sprzbga recoveredValue0 = ((com.spire.presentation.packages.sprczfa)(this)).spr_u203B_;
      com.spire.presentation.packages.sprzbga recoveredValue1 = com.spire.presentation.packages.sprzbga.spr_u2031_;
      if (((java.lang.Object)(recoveredValue0)) != ((java.lang.Object)(recoveredValue1))) {
         java.awt.Color[] recoveredValue2 = arg0;
         float[] recoveredValue3 = ((com.spire.presentation.packages.sprczfa)(this)).spr_u00AC_;
         int recoveredValue4 = recoveredValue3.length;
         int recoveredValue5 = (recoveredValue4 - 1);
         float[] recoveredValue6 = new float[recoveredValue5];
         ((com.spire.presentation.packages.sprczfa)(this)).spr_u2030_ = recoveredValue6;
         int recoveredValue7 = 0;
         int recoveredValue8 = (int)(recoveredValue7);
         int recoveredValue9 = (int)(0);
         looprecoveredValue10: while (true) {
            float[] recoveredValue11 = ((com.spire.presentation.packages.sprczfa)(this)).spr_u2030_;
            int recoveredValue12 = recoveredValue11.length;
            if (recoveredValue9 >= recoveredValue12) {
               ((com.spire.presentation.packages.sprczfa)(this)).spr_u2021_ = -16777216;
               float[] recoveredValue13 = ((com.spire.presentation.packages.sprczfa)(this)).spr_u2030_;
               int recoveredValue14 = recoveredValue13.length;
               int[][] recoveredValue15 = new int[recoveredValue14][];
               ((com.spire.presentation.packages.sprczfa)(this)).spr_u2026_ = recoveredValue15;
               float recoveredValue16 = 1.0F;
               int recoveredValue17 = 0;
               float recoveredValue18 = (float)(recoveredValue16);
               int recoveredValue19 = (int)(recoveredValue17);
               int recoveredValue20 = (int)(0);
               looprecoveredValue21: while (true) {
                  float[] recoveredValue22 = ((com.spire.presentation.packages.sprczfa)(this)).spr_u2030_;
                  int recoveredValue23 = recoveredValue22.length;
                  if (recoveredValue20 >= recoveredValue23) {
                     int recoveredValue24 = 0;
                     int recoveredValue25 = 0;
                     int recoveredValue26 = (int)(recoveredValue24);
                     int recoveredValue27 = (int)(recoveredValue25);
                     int recoveredValue28 = (int)(0);
                     looprecoveredValue29: while (true) {
                        float[] recoveredValue30 = ((com.spire.presentation.packages.sprczfa)(this)).spr_u2030_;
                        int recoveredValue31 = recoveredValue30.length;
                        if (recoveredValue28 >= recoveredValue31) {
                           if (recoveredValue26 <= 5000) {
                              this.spr_u2120__u2046__uFEFF__u2014_((java.awt.Color[])(recoveredValue2), (float)(recoveredValue18));
                              int recoveredValue32 = ((com.spire.presentation.packages.sprczfa)(this)).spr_u2021_;
                              int recoveredValue33 = (recoveredValue32 >>> 24);
                              if (recoveredValue33 != 255) {
                                 java.awt.image.ColorModel recoveredValue34 = java.awt.image.ColorModel.getRGBdefault();
                                 ((com.spire.presentation.packages.sprczfa)(this)).spr_u2023_ = recoveredValue34;
                                 return;
                              } else {
                                 java.awt.image.ColorModel recoveredValue35 = com.spire.presentation.packages.sprczfa.spr_u201D_;
                                 ((com.spire.presentation.packages.sprczfa)(this)).spr_u2023_ = recoveredValue35;
                                 return;
                              }
                           } else {
                              this.spr_u257B__u2046__uFEFF__u2014_((java.awt.Color[])(recoveredValue2));
                              int recoveredValue36 = ((com.spire.presentation.packages.sprczfa)(this)).spr_u2021_;
                              int recoveredValue37 = (recoveredValue36 >>> 24);
                              if (recoveredValue37 != 255) {
                                 java.awt.image.ColorModel recoveredValue38 = java.awt.image.ColorModel.getRGBdefault();
                                 ((com.spire.presentation.packages.sprczfa)(this)).spr_u2023_ = recoveredValue38;
                                 return;
                              } else {
                                 java.awt.image.ColorModel recoveredValue39 = com.spire.presentation.packages.sprczfa.spr_u201D_;
                                 ((com.spire.presentation.packages.sprczfa)(this)).spr_u2023_ = recoveredValue39;
                                 return;
                              }
                           }
                        } else {
                           float recoveredValue40 = (float)(recoveredValue26);
                           float[] recoveredValue41 = ((com.spire.presentation.packages.sprczfa)(this)).spr_u2030_;
                           float recoveredValue42 = recoveredValue41[recoveredValue27];
                           float recoveredValue43 = (recoveredValue42 / recoveredValue18);
                           float recoveredValue44 = (recoveredValue43 * 256.0F);
                           int recoveredValue45 = recoveredValue27 + (1);
                           float recoveredValue46 = (recoveredValue40 + recoveredValue44);
                           int recoveredValue47 = (int)(recoveredValue46);
                           int recoveredValue48 = recoveredValue47;
                           int recoveredValue49 = (int)(recoveredValue48);
                           int recoveredValue50 = (int)(recoveredValue45);
                           int recoveredValue51 = (int)(recoveredValue45);
                           recoveredValue26 = recoveredValue49;
                           recoveredValue27 = recoveredValue50;
                           recoveredValue28 = recoveredValue51;
                           continue looprecoveredValue29;
                        }
                     }
                  } else {
                     float[] recoveredValue52 = ((com.spire.presentation.packages.sprczfa)(this)).spr_u2030_;
                     float recoveredValue53 = recoveredValue52[recoveredValue19];
                     int recoveredValue54 = (recoveredValue18 > recoveredValue53 ? 1 : recoveredValue18 == recoveredValue53 ? 0 : -1);
                     if (recoveredValue54 <= 0) {
                        float recoveredValue55 = recoveredValue18;
                        int recoveredValue56 = recoveredValue19 + (1);
                        float recoveredValue57 = (float)(recoveredValue55);
                        int recoveredValue58 = (int)(recoveredValue56);
                        int recoveredValue59 = (int)(recoveredValue56);
                        recoveredValue18 = recoveredValue57;
                        recoveredValue19 = recoveredValue58;
                        recoveredValue20 = recoveredValue59;
                        continue looprecoveredValue21;
                     } else {
                        float[] recoveredValue60 = ((com.spire.presentation.packages.sprczfa)(this)).spr_u2030_;
                        float recoveredValue61 = recoveredValue60[recoveredValue19];
                        float recoveredValue62 = recoveredValue61;
                        int recoveredValue63 = recoveredValue19 + (1);
                        float recoveredValue64 = (float)(recoveredValue62);
                        int recoveredValue65 = (int)(recoveredValue63);
                        int recoveredValue66 = (int)(recoveredValue63);
                        recoveredValue18 = recoveredValue64;
                        recoveredValue19 = recoveredValue65;
                        recoveredValue20 = recoveredValue66;
                        continue looprecoveredValue21;
                     }
                  }
               }
            } else {
               float[] recoveredValue67 = ((com.spire.presentation.packages.sprczfa)(this)).spr_u2030_;
               float[] recoveredValue68 = ((com.spire.presentation.packages.sprczfa)(this)).spr_u00AC_;
               int recoveredValue69 = (recoveredValue8 + 1);
               float recoveredValue70 = recoveredValue68[recoveredValue69];
               float[] recoveredValue71 = ((com.spire.presentation.packages.sprczfa)(this)).spr_u00AC_;
               float recoveredValue72 = recoveredValue71[recoveredValue8];
               float recoveredValue73 = (recoveredValue70 - recoveredValue72);
               int recoveredValue74 = recoveredValue8 + (1);
               recoveredValue67[recoveredValue8] = recoveredValue73;
               int recoveredValue75 = (int)(recoveredValue74);
               int recoveredValue76 = (int)(recoveredValue74);
               recoveredValue8 = recoveredValue75;
               recoveredValue9 = recoveredValue76;
               continue looprecoveredValue10;
            }
         }
      } else {
         int recoveredValue77 = arg0.length;
         java.awt.Color[] recoveredValue78 = new java.awt.Color[recoveredValue77];
         java.awt.Color[] recoveredValue79 = recoveredValue78;
         int recoveredValue80 = 0;
         int recoveredValue81 = (int)(recoveredValue80);
         int recoveredValue82 = (int)(0);
         looprecoveredValue83: while (true) {
            int recoveredValue84 = arg0.length;
            if (recoveredValue82 >= recoveredValue84) {
               float[] recoveredValue85 = ((com.spire.presentation.packages.sprczfa)(this)).spr_u00AC_;
               int recoveredValue86 = recoveredValue85.length;
               int recoveredValue87 = (recoveredValue86 - 1);
               float[] recoveredValue88 = new float[recoveredValue87];
               ((com.spire.presentation.packages.sprczfa)(this)).spr_u2030_ = recoveredValue88;
               int recoveredValue89 = 0;
               int recoveredValue90 = (int)(recoveredValue89);
               int recoveredValue91 = (int)(0);
               looprecoveredValue92: while (true) {
                  float[] recoveredValue93 = ((com.spire.presentation.packages.sprczfa)(this)).spr_u2030_;
                  int recoveredValue94 = recoveredValue93.length;
                  if (recoveredValue91 >= recoveredValue94) {
                     ((com.spire.presentation.packages.sprczfa)(this)).spr_u2021_ = -16777216;
                     float[] recoveredValue95 = ((com.spire.presentation.packages.sprczfa)(this)).spr_u2030_;
                     int recoveredValue96 = recoveredValue95.length;
                     int[][] recoveredValue97 = new int[recoveredValue96][];
                     ((com.spire.presentation.packages.sprczfa)(this)).spr_u2026_ = recoveredValue97;
                     float recoveredValue98 = 1.0F;
                     int recoveredValue99 = 0;
                     float recoveredValue100 = (float)(recoveredValue98);
                     int recoveredValue101 = (int)(recoveredValue99);
                     int recoveredValue102 = (int)(0);
                     looprecoveredValue103: while (true) {
                        float[] recoveredValue104 = ((com.spire.presentation.packages.sprczfa)(this)).spr_u2030_;
                        int recoveredValue105 = recoveredValue104.length;
                        if (recoveredValue102 >= recoveredValue105) {
                           int recoveredValue106 = 0;
                           int recoveredValue107 = 0;
                           int recoveredValue108 = (int)(recoveredValue106);
                           int recoveredValue109 = (int)(recoveredValue107);
                           int recoveredValue110 = (int)(0);
                           looprecoveredValue111: while (true) {
                              float[] recoveredValue112 = ((com.spire.presentation.packages.sprczfa)(this)).spr_u2030_;
                              int recoveredValue113 = recoveredValue112.length;
                              if (recoveredValue110 >= recoveredValue113) {
                                 if (recoveredValue108 <= 5000) {
                                    this.spr_u2120__u2046__uFEFF__u2014_((java.awt.Color[])(recoveredValue79), (float)(recoveredValue100));
                                    int recoveredValue114 = ((com.spire.presentation.packages.sprczfa)(this)).spr_u2021_;
                                    int recoveredValue115 = (recoveredValue114 >>> 24);
                                    if (recoveredValue115 != 255) {
                                       java.awt.image.ColorModel recoveredValue116 = java.awt.image.ColorModel.getRGBdefault();
                                       ((com.spire.presentation.packages.sprczfa)(this)).spr_u2023_ = recoveredValue116;
                                       return;
                                    } else {
                                       java.awt.image.ColorModel recoveredValue117 = com.spire.presentation.packages.sprczfa.spr_u201D_;
                                       ((com.spire.presentation.packages.sprczfa)(this)).spr_u2023_ = recoveredValue117;
                                       return;
                                    }
                                 } else {
                                    this.spr_u257B__u2046__uFEFF__u2014_((java.awt.Color[])(recoveredValue79));
                                    int recoveredValue118 = ((com.spire.presentation.packages.sprczfa)(this)).spr_u2021_;
                                    int recoveredValue119 = (recoveredValue118 >>> 24);
                                    if (recoveredValue119 != 255) {
                                       java.awt.image.ColorModel recoveredValue120 = java.awt.image.ColorModel.getRGBdefault();
                                       ((com.spire.presentation.packages.sprczfa)(this)).spr_u2023_ = recoveredValue120;
                                       return;
                                    } else {
                                       java.awt.image.ColorModel recoveredValue121 = com.spire.presentation.packages.sprczfa.spr_u201D_;
                                       ((com.spire.presentation.packages.sprczfa)(this)).spr_u2023_ = recoveredValue121;
                                       return;
                                    }
                                 }
                              } else {
                                 float recoveredValue122 = (float)(recoveredValue108);
                                 float[] recoveredValue123 = ((com.spire.presentation.packages.sprczfa)(this)).spr_u2030_;
                                 float recoveredValue124 = recoveredValue123[recoveredValue109];
                                 float recoveredValue125 = (recoveredValue124 / recoveredValue100);
                                 float recoveredValue126 = (recoveredValue125 * 256.0F);
                                 int recoveredValue127 = recoveredValue109 + (1);
                                 float recoveredValue128 = (recoveredValue122 + recoveredValue126);
                                 int recoveredValue129 = (int)(recoveredValue128);
                                 int recoveredValue130 = recoveredValue129;
                                 int recoveredValue131 = (int)(recoveredValue130);
                                 int recoveredValue132 = (int)(recoveredValue127);
                                 int recoveredValue133 = (int)(recoveredValue127);
                                 recoveredValue108 = recoveredValue131;
                                 recoveredValue109 = recoveredValue132;
                                 recoveredValue110 = recoveredValue133;
                                 continue looprecoveredValue111;
                              }
                           }
                        } else {
                           float[] recoveredValue134 = ((com.spire.presentation.packages.sprczfa)(this)).spr_u2030_;
                           float recoveredValue135 = recoveredValue134[recoveredValue101];
                           int recoveredValue136 = (recoveredValue100 > recoveredValue135 ? 1 : recoveredValue100 == recoveredValue135 ? 0 : -1);
                           if (recoveredValue136 <= 0) {
                              float recoveredValue137 = recoveredValue100;
                              int recoveredValue138 = recoveredValue101 + (1);
                              float recoveredValue139 = (float)(recoveredValue137);
                              int recoveredValue140 = (int)(recoveredValue138);
                              int recoveredValue141 = (int)(recoveredValue138);
                              recoveredValue100 = recoveredValue139;
                              recoveredValue101 = recoveredValue140;
                              recoveredValue102 = recoveredValue141;
                              continue looprecoveredValue103;
                           } else {
                              float[] recoveredValue142 = ((com.spire.presentation.packages.sprczfa)(this)).spr_u2030_;
                              float recoveredValue143 = recoveredValue142[recoveredValue101];
                              float recoveredValue144 = recoveredValue143;
                              int recoveredValue145 = recoveredValue101 + (1);
                              float recoveredValue146 = (float)(recoveredValue144);
                              int recoveredValue147 = (int)(recoveredValue145);
                              int recoveredValue148 = (int)(recoveredValue145);
                              recoveredValue100 = recoveredValue146;
                              recoveredValue101 = recoveredValue147;
                              recoveredValue102 = recoveredValue148;
                              continue looprecoveredValue103;
                           }
                        }
                     }
                  } else {
                     float[] recoveredValue149 = ((com.spire.presentation.packages.sprczfa)(this)).spr_u2030_;
                     float[] recoveredValue150 = ((com.spire.presentation.packages.sprczfa)(this)).spr_u00AC_;
                     int recoveredValue151 = (recoveredValue90 + 1);
                     float recoveredValue152 = recoveredValue150[recoveredValue151];
                     float[] recoveredValue153 = ((com.spire.presentation.packages.sprczfa)(this)).spr_u00AC_;
                     float recoveredValue154 = recoveredValue153[recoveredValue90];
                     float recoveredValue155 = (recoveredValue152 - recoveredValue154);
                     int recoveredValue156 = recoveredValue90 + (1);
                     recoveredValue149[recoveredValue90] = recoveredValue155;
                     int recoveredValue157 = (int)(recoveredValue156);
                     int recoveredValue158 = (int)(recoveredValue156);
                     recoveredValue90 = recoveredValue157;
                     recoveredValue91 = recoveredValue158;
                     continue looprecoveredValue92;
                  }
               }
            } else {
               java.awt.Color recoveredValue159 = arg0[recoveredValue81];
               int recoveredValue160 = ((java.awt.Color)(recoveredValue159)).getRGB();
               int recoveredValue161 = recoveredValue160;
               int recoveredValue162 = (recoveredValue160 >>> 24);
               int recoveredValue163 = recoveredValue162;
               int[] recoveredValue164 = com.spire.presentation.packages.sprczfa.spr_u00A7_;
               int recoveredValue165 = (recoveredValue161 >> 16);
               int recoveredValue166 = (recoveredValue165 & 255);
               int recoveredValue167 = recoveredValue164[recoveredValue166];
               int recoveredValue168 = recoveredValue167;
               int[] recoveredValue169 = com.spire.presentation.packages.sprczfa.spr_u00A7_;
               int recoveredValue170 = (recoveredValue161 >> 8);
               int recoveredValue171 = (recoveredValue170 & 255);
               int recoveredValue172 = recoveredValue169[recoveredValue171];
               int recoveredValue173 = recoveredValue172;
               int[] recoveredValue174 = com.spire.presentation.packages.sprczfa.spr_u00A7_;
               int recoveredValue175 = (recoveredValue161 & 255);
               int recoveredValue176 = recoveredValue174[recoveredValue175];
               int recoveredValue177 = recoveredValue176;
               java.awt.Color recoveredValue179 = new java.awt.Color((int)(recoveredValue168), (int)(recoveredValue173), (int)(recoveredValue177), (int)(recoveredValue163));
               int recoveredValue180 = recoveredValue81 + (1);
               ((java.lang.Object[])(recoveredValue79))[recoveredValue81] = recoveredValue179;
               int recoveredValue181 = (int)(recoveredValue180);
               int recoveredValue182 = (int)(recoveredValue180);
               recoveredValue81 = recoveredValue181;
               recoveredValue82 = recoveredValue182;
               continue looprecoveredValue83;
            }
         }
      }
   }

   private void spr_u257B__u2046__uFEFF__u2014_(java.awt.Color[] arg0) {
      ((com.spire.presentation.packages.sprczfa)(this)).spr_u2046_ = ((0 & 1) != 0);
      int recoveredValue0 = 0;
      int recoveredValue1 = (int)(recoveredValue0);
      int recoveredValue2 = (int)(0);
      looprecoveredValue3: while (true) {
         int[][] recoveredValue4 = ((com.spire.presentation.packages.sprczfa)(this)).spr_u2026_;
         int recoveredValue5 = recoveredValue4.length;
         if (recoveredValue2 >= recoveredValue5) {
            com.spire.presentation.packages.sprzbga recoveredValue6 = ((com.spire.presentation.packages.sprczfa)(this)).spr_u203B_;
            com.spire.presentation.packages.sprzbga recoveredValue7 = com.spire.presentation.packages.sprzbga.spr_u2031_;
            if (((java.lang.Object)(recoveredValue6)) != ((java.lang.Object)(recoveredValue7))) {
               return;
            } else {
               int recoveredValue8 = 0;
               int recoveredValue9 = (int)(recoveredValue8);
               int recoveredValue10 = (int)(0);
               looprecoveredValue11: while (true) {
                  int[][] recoveredValue12 = ((com.spire.presentation.packages.sprczfa)(this)).spr_u2026_;
                  int recoveredValue13 = recoveredValue12.length;
                  if (recoveredValue10 >= recoveredValue13) {
                     return;
                  } else {
                     int recoveredValue14 = 0;
                     int recoveredValue15 = (int)(recoveredValue14);
                     int recoveredValue16 = (int)(0);
                     looprecoveredValue17: while (true) {
                        int[][] recoveredValue18 = ((com.spire.presentation.packages.sprczfa)(this)).spr_u2026_;
                        int[] recoveredValue19 = recoveredValue18[recoveredValue9];
                        int recoveredValue20 = recoveredValue19.length;
                        if (recoveredValue16 >= recoveredValue20) {
                           int recoveredValue21 = recoveredValue9 + (1);
                           int recoveredValue22 = (int)(recoveredValue21);
                           int recoveredValue23 = (int)(recoveredValue21);
                           recoveredValue9 = recoveredValue22;
                           recoveredValue10 = recoveredValue23;
                           continue looprecoveredValue11;
                        } else {
                           int[][] recoveredValue24 = ((com.spire.presentation.packages.sprczfa)(this)).spr_u2026_;
                           int[] recoveredValue25 = recoveredValue24[recoveredValue9];
                           int[][] recoveredValue26 = ((com.spire.presentation.packages.sprczfa)(this)).spr_u2026_;
                           int[] recoveredValue27 = recoveredValue26[recoveredValue9];
                           int recoveredValue28 = recoveredValue27[recoveredValue15];
                           int recoveredValue29 = this.spr_u2122__u2046__uFEFF__u2014_((int)(recoveredValue28));
                           int recoveredValue30 = recoveredValue15 + (1);
                           recoveredValue25[recoveredValue15] = recoveredValue29;
                           int recoveredValue31 = (int)(recoveredValue30);
                           int recoveredValue32 = (int)(recoveredValue30);
                           recoveredValue15 = recoveredValue31;
                           recoveredValue16 = recoveredValue32;
                           continue looprecoveredValue17;
                        }
                     }
                  }
               }
            }
         } else {
            int[][] recoveredValue33 = ((com.spire.presentation.packages.sprczfa)(this)).spr_u2026_;
            int[] recoveredValue34 = new int[256];
            ((java.lang.Object[])(recoveredValue33))[recoveredValue1] = recoveredValue34;
            java.awt.Color recoveredValue35 = arg0[recoveredValue1];
            int recoveredValue36 = ((java.awt.Color)(recoveredValue35)).getRGB();
            int recoveredValue37 = recoveredValue36;
            int recoveredValue38 = (recoveredValue1 + 1);
            java.awt.Color recoveredValue39 = arg0[recoveredValue38];
            int recoveredValue40 = ((java.awt.Color)(recoveredValue39)).getRGB();
            int recoveredValue41 = recoveredValue40;
            int[][] recoveredValue42 = ((com.spire.presentation.packages.sprczfa)(this)).spr_u2026_;
            int[] recoveredValue43 = recoveredValue42[recoveredValue1];
            this.spr_u246B__u2046__uFEFF__u2014_((int)(recoveredValue37), (int)(recoveredValue41), (int[])(recoveredValue43));
            int recoveredValue44 = ((com.spire.presentation.packages.sprczfa)(this)).spr_u2021_;
            int recoveredValue45 = (recoveredValue44 & recoveredValue37);
            ((com.spire.presentation.packages.sprczfa)(this)).spr_u2021_ = recoveredValue45;
            int recoveredValue46 = ((com.spire.presentation.packages.sprczfa)(this)).spr_u2021_;
            int recoveredValue47 = recoveredValue1 + (1);
            int recoveredValue48 = (recoveredValue46 & recoveredValue41);
            ((com.spire.presentation.packages.sprczfa)(this)).spr_u2021_ = recoveredValue48;
            int recoveredValue49 = (int)(recoveredValue47);
            int recoveredValue50 = (int)(recoveredValue47);
            recoveredValue1 = recoveredValue49;
            recoveredValue2 = recoveredValue50;
            continue looprecoveredValue3;
         }
      }
   }

   private void spr_u2120__u2046__uFEFF__u2014_(java.awt.Color[] arg0, float arg1) {
      ((com.spire.presentation.packages.sprczfa)(this)).spr_u2046_ = ((1 & 1) != 0);
      int recoveredValue0 = 1;
      int recoveredValue1 = 0;
      int recoveredValue2 = (int)(recoveredValue0);
      int recoveredValue3 = (int)(recoveredValue1);
      int recoveredValue4 = (int)(0);
      looprecoveredValue5: while (true) {
         int[][] recoveredValue6 = ((com.spire.presentation.packages.sprczfa)(this)).spr_u2026_;
         int recoveredValue7 = recoveredValue6.length;
         if (recoveredValue4 >= recoveredValue7) {
            int[] recoveredValue8 = new int[recoveredValue2];
            ((com.spire.presentation.packages.sprczfa)(this)).spr_u2042_ = recoveredValue8;
            int recoveredValue9 = 0;
            int recoveredValue10 = 0;
            int recoveredValue11 = (int)(recoveredValue9);
            int recoveredValue12 = (int)(recoveredValue10);
            int recoveredValue13 = (int)(0);
            looprecoveredValue14: while (true) {
               int[][] recoveredValue15 = ((com.spire.presentation.packages.sprczfa)(this)).spr_u2026_;
               int recoveredValue16 = recoveredValue15.length;
               if (recoveredValue13 >= recoveredValue16) {
                  int[] recoveredValue17 = ((com.spire.presentation.packages.sprczfa)(this)).spr_u2042_;
                  int[] recoveredValue18 = ((com.spire.presentation.packages.sprczfa)(this)).spr_u2042_;
                  int recoveredValue19 = recoveredValue18.length;
                  int recoveredValue20 = (recoveredValue19 - 1);
                  int recoveredValue21 = arg0.length;
                  int recoveredValue22 = (recoveredValue21 - 1);
                  java.awt.Color recoveredValue23 = arg0[recoveredValue22];
                  int recoveredValue24 = ((java.awt.Color)(recoveredValue23)).getRGB();
                  recoveredValue17[recoveredValue20] = recoveredValue24;
                  com.spire.presentation.packages.sprzbga recoveredValue25 = ((com.spire.presentation.packages.sprczfa)(this)).spr_u203B_;
                  com.spire.presentation.packages.sprzbga recoveredValue26 = com.spire.presentation.packages.sprzbga.spr_u2031_;
                  if (((java.lang.Object)(recoveredValue25)) != ((java.lang.Object)(recoveredValue26))) {
                     int[] recoveredValue27 = ((com.spire.presentation.packages.sprczfa)(this)).spr_u2042_;
                     int recoveredValue28 = recoveredValue27.length;
                     int recoveredValue29 = (recoveredValue28 - 1);
                     ((com.spire.presentation.packages.sprczfa)(this)).spr_u2013_ = recoveredValue29;
                     return;
                  } else {
                     int recoveredValue30 = 0;
                     int recoveredValue31 = (int)(recoveredValue30);
                     int recoveredValue32 = (int)(0);
                     looprecoveredValue33: while (true) {
                        int[] recoveredValue34 = ((com.spire.presentation.packages.sprczfa)(this)).spr_u2042_;
                        int recoveredValue35 = recoveredValue34.length;
                        if (recoveredValue32 >= recoveredValue35) {
                           int[] recoveredValue36 = ((com.spire.presentation.packages.sprczfa)(this)).spr_u2042_;
                           int recoveredValue37 = recoveredValue36.length;
                           int recoveredValue38 = (recoveredValue37 - 1);
                           ((com.spire.presentation.packages.sprczfa)(this)).spr_u2013_ = recoveredValue38;
                           return;
                        } else {
                           int[] recoveredValue39 = ((com.spire.presentation.packages.sprczfa)(this)).spr_u2042_;
                           int[] recoveredValue40 = ((com.spire.presentation.packages.sprczfa)(this)).spr_u2042_;
                           int recoveredValue41 = recoveredValue40[recoveredValue31];
                           int recoveredValue42 = this.spr_u2122__u2046__uFEFF__u2014_((int)(recoveredValue41));
                           int recoveredValue43 = recoveredValue31 + (1);
                           recoveredValue39[recoveredValue31] = recoveredValue42;
                           int recoveredValue44 = (int)(recoveredValue43);
                           int recoveredValue45 = (int)(recoveredValue43);
                           recoveredValue31 = recoveredValue44;
                           recoveredValue32 = recoveredValue45;
                           continue looprecoveredValue33;
                        }
                     }
                  }
               } else {
                  int[][] recoveredValue46 = ((com.spire.presentation.packages.sprczfa)(this)).spr_u2026_;
                  int[] recoveredValue47 = recoveredValue46[recoveredValue12];
                  int[] recoveredValue48 = ((com.spire.presentation.packages.sprczfa)(this)).spr_u2042_;
                  int[][] recoveredValue49 = ((com.spire.presentation.packages.sprczfa)(this)).spr_u2026_;
                  int[] recoveredValue50 = recoveredValue49[recoveredValue12];
                  int recoveredValue51 = recoveredValue50.length;
                  java.lang.System.arraycopy((java.lang.Object)(recoveredValue47), (int)(0), (java.lang.Object)(recoveredValue48), (int)(recoveredValue11), (int)(recoveredValue51));
                  int[][] recoveredValue52 = ((com.spire.presentation.packages.sprczfa)(this)).spr_u2026_;
                  int[] recoveredValue53 = recoveredValue52[recoveredValue12];
                  int recoveredValue54 = recoveredValue12 + (1);
                  int recoveredValue55 = recoveredValue53.length;
                  int recoveredValue56 = (recoveredValue11 + recoveredValue55);
                  int recoveredValue57 = recoveredValue56;
                  int recoveredValue58 = (int)(recoveredValue57);
                  int recoveredValue59 = (int)(recoveredValue54);
                  int recoveredValue60 = (int)(recoveredValue54);
                  recoveredValue11 = recoveredValue58;
                  recoveredValue12 = recoveredValue59;
                  recoveredValue13 = recoveredValue60;
                  continue looprecoveredValue14;
               }
            }
         } else {
            float[] recoveredValue61 = ((com.spire.presentation.packages.sprczfa)(this)).spr_u2030_;
            float recoveredValue62 = recoveredValue61[recoveredValue3];
            float recoveredValue63 = (recoveredValue62 / arg1);
            float recoveredValue64 = (recoveredValue63 * 255.0F);
            int recoveredValue65 = (int)(recoveredValue64);
            int recoveredValue66 = java.lang.Math.min((int)(655360), (int)(recoveredValue65));
            int recoveredValue67 = recoveredValue66;
            int recoveredValue68 = (recoveredValue2 + recoveredValue67);
            int recoveredValue69 = recoveredValue68;
            int[][] recoveredValue70 = ((com.spire.presentation.packages.sprczfa)(this)).spr_u2026_;
            int[] recoveredValue71 = new int[recoveredValue67];
            ((java.lang.Object[])(recoveredValue70))[recoveredValue3] = recoveredValue71;
            java.awt.Color recoveredValue72 = arg0[recoveredValue3];
            int recoveredValue73 = ((java.awt.Color)(recoveredValue72)).getRGB();
            int recoveredValue74 = recoveredValue73;
            int recoveredValue75 = (recoveredValue3 + 1);
            java.awt.Color recoveredValue76 = arg0[recoveredValue75];
            int recoveredValue77 = ((java.awt.Color)(recoveredValue76)).getRGB();
            int recoveredValue78 = recoveredValue77;
            int[][] recoveredValue79 = ((com.spire.presentation.packages.sprczfa)(this)).spr_u2026_;
            int[] recoveredValue80 = recoveredValue79[recoveredValue3];
            this.spr_u246B__u2046__uFEFF__u2014_((int)(recoveredValue74), (int)(recoveredValue78), (int[])(recoveredValue80));
            int recoveredValue81 = ((com.spire.presentation.packages.sprczfa)(this)).spr_u2021_;
            int recoveredValue82 = (recoveredValue81 & recoveredValue74);
            ((com.spire.presentation.packages.sprczfa)(this)).spr_u2021_ = recoveredValue82;
            int recoveredValue83 = ((com.spire.presentation.packages.sprczfa)(this)).spr_u2021_;
            int recoveredValue84 = recoveredValue3 + (1);
            int recoveredValue85 = (recoveredValue83 & recoveredValue78);
            ((com.spire.presentation.packages.sprczfa)(this)).spr_u2021_ = recoveredValue85;
            int recoveredValue86 = (int)(recoveredValue69);
            int recoveredValue87 = (int)(recoveredValue84);
            int recoveredValue88 = (int)(recoveredValue84);
            recoveredValue2 = recoveredValue86;
            recoveredValue3 = recoveredValue87;
            recoveredValue4 = recoveredValue88;
            continue looprecoveredValue5;
         }
      }
   }

   private int spr_u2122__u2046__uFEFF__u2014_(int arg0) {
      int recoveredValue0 = (arg0 >> 24);
      int recoveredValue1 = (recoveredValue0 & 255);
      int recoveredValue2 = recoveredValue1;
      int recoveredValue3 = (arg0 >> 16);
      int recoveredValue4 = (recoveredValue3 & 255);
      int recoveredValue5 = recoveredValue4;
      int recoveredValue6 = (arg0 >> 8);
      int recoveredValue7 = (recoveredValue6 & 255);
      int recoveredValue8 = recoveredValue7;
      int recoveredValue9 = (arg0 & 255);
      int recoveredValue10 = recoveredValue9;
      int[] recoveredValue11 = com.spire.presentation.packages.sprczfa.spr_u00B6_;
      int recoveredValue12 = recoveredValue11[recoveredValue5];
      int recoveredValue13 = recoveredValue12;
      int[] recoveredValue14 = com.spire.presentation.packages.sprczfa.spr_u00B6_;
      int recoveredValue15 = recoveredValue14[recoveredValue8];
      int recoveredValue16 = recoveredValue15;
      int[] recoveredValue17 = com.spire.presentation.packages.sprczfa.spr_u00B6_;
      int recoveredValue18 = recoveredValue17[recoveredValue10];
      int recoveredValue19 = recoveredValue18;
      int recoveredValue20 = (recoveredValue2 << 24);
      int recoveredValue21 = (recoveredValue13 << 16);
      int recoveredValue22 = (recoveredValue20 | recoveredValue21);
      int recoveredValue23 = (recoveredValue16 << 8);
      int recoveredValue24 = (recoveredValue22 | recoveredValue23);
      int recoveredValue25 = (recoveredValue24 | recoveredValue19);
      return (int)(recoveredValue25);
   }

   private void spr_u246B__u2046__uFEFF__u2014_(int arg0, int arg1, int[] arg2) {
      int recoveredValue0 = arg2.length;
      float recoveredValue1 = (float)(recoveredValue0);
      float recoveredValue2 = (1.0F / recoveredValue1);
      float recoveredValue3 = recoveredValue2;
      int recoveredValue4 = (arg0 >> 24);
      int recoveredValue5 = (recoveredValue4 & 255);
      int recoveredValue6 = recoveredValue5;
      int recoveredValue7 = (arg0 >> 16);
      int recoveredValue8 = (recoveredValue7 & 255);
      int recoveredValue9 = recoveredValue8;
      int recoveredValue10 = (arg0 >> 8);
      int recoveredValue11 = (recoveredValue10 & 255);
      int recoveredValue12 = recoveredValue11;
      int recoveredValue13 = (arg0 & 255);
      int recoveredValue14 = recoveredValue13;
      int recoveredValue15 = (arg1 >> 24);
      int recoveredValue16 = (recoveredValue15 & 255);
      int recoveredValue17 = (recoveredValue16 - recoveredValue6);
      int recoveredValue18 = recoveredValue17;
      int recoveredValue19 = (arg1 >> 16);
      int recoveredValue20 = (recoveredValue19 & 255);
      int recoveredValue21 = (recoveredValue20 - recoveredValue9);
      int recoveredValue22 = recoveredValue21;
      int recoveredValue23 = (arg1 >> 8);
      int recoveredValue24 = (recoveredValue23 & 255);
      int recoveredValue25 = (recoveredValue24 - recoveredValue12);
      int recoveredValue26 = recoveredValue25;
      int recoveredValue27 = (arg1 & 255);
      int recoveredValue28 = (recoveredValue27 - recoveredValue14);
      int recoveredValue29 = recoveredValue28;
      int recoveredValue30 = 0;
      int recoveredValue31 = (int)(recoveredValue30);
      int recoveredValue32 = (int)(0);
      looprecoveredValue33: while (true) {
         int recoveredValue34 = arg2.length;
         if (recoveredValue32 >= recoveredValue34) {
            return;
         } else {
            float recoveredValue35 = (float)(recoveredValue6);
            int recoveredValue36 = (recoveredValue31 * recoveredValue18);
            float recoveredValue37 = (float)(recoveredValue36);
            float recoveredValue38 = (recoveredValue37 * recoveredValue3);
            float recoveredValue39 = (recoveredValue35 + recoveredValue38);
            double recoveredValue40 = (double)(recoveredValue39);
            double recoveredValue41 = (recoveredValue40 + 0.5D);
            int recoveredValue42 = (int)(recoveredValue41);
            int recoveredValue43 = (recoveredValue42 << 24);
            float recoveredValue44 = (float)(recoveredValue9);
            int recoveredValue45 = (recoveredValue31 * recoveredValue22);
            float recoveredValue46 = (float)(recoveredValue45);
            float recoveredValue47 = (recoveredValue46 * recoveredValue3);
            float recoveredValue48 = (recoveredValue44 + recoveredValue47);
            double recoveredValue49 = (double)(recoveredValue48);
            double recoveredValue50 = (recoveredValue49 + 0.5D);
            int recoveredValue51 = (int)(recoveredValue50);
            int recoveredValue52 = (recoveredValue51 << 16);
            int recoveredValue53 = (recoveredValue43 | recoveredValue52);
            float recoveredValue54 = (float)(recoveredValue12);
            int recoveredValue55 = (recoveredValue31 * recoveredValue26);
            float recoveredValue56 = (float)(recoveredValue55);
            float recoveredValue57 = (recoveredValue56 * recoveredValue3);
            float recoveredValue58 = (recoveredValue54 + recoveredValue57);
            double recoveredValue59 = (double)(recoveredValue58);
            double recoveredValue60 = (recoveredValue59 + 0.5D);
            int recoveredValue61 = (int)(recoveredValue60);
            int recoveredValue62 = (recoveredValue61 << 8);
            int recoveredValue63 = (recoveredValue53 | recoveredValue62);
            float recoveredValue64 = (float)(recoveredValue14);
            int recoveredValue65 = (recoveredValue31 * recoveredValue29);
            float recoveredValue66 = (float)(recoveredValue65);
            float recoveredValue67 = (recoveredValue66 * recoveredValue3);
            float recoveredValue68 = (recoveredValue64 + recoveredValue67);
            double recoveredValue69 = (double)(recoveredValue68);
            double recoveredValue70 = (recoveredValue69 + 0.5D);
            int recoveredValue71 = (int)(recoveredValue70);
            int recoveredValue72 = (recoveredValue63 | recoveredValue71);
            int recoveredValue73 = recoveredValue31 + (1);
            arg2[recoveredValue31] = recoveredValue72;
            int recoveredValue74 = (int)(recoveredValue73);
            int recoveredValue75 = (int)(recoveredValue73);
            recoveredValue31 = recoveredValue74;
            recoveredValue32 = recoveredValue75;
            continue looprecoveredValue33;
         }
      }
   }
}
