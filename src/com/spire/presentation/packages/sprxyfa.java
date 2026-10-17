package com.spire.presentation.packages;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Paint;
import java.awt.Stroke;
import java.security.InvalidParameterException;

public final class sprxyfa {
   public static final int spr_u233B_ = 4;
   public static final int spr_u224C_ = 65536;
   public static final int spr_u232D_ = 512;
   public sprubga spr_u222E_ = null;
   public static final int spr_u232C_ = 4096;
   public static final int spr_u224B_ = 3840;
   public static final int spr_uFE34_ = 15;
   public static final int spr_u2042_ = 6;
   public static final int spr_u2030_ = 7;
   public static final int spr_uFE3C_ = 1;
   public static final int spr_u2023_ = 8192;
   public Paint spr_u2013_;
   public static final float spr_uFEFF__u2014_ = 10.0F;
   public static final float[] spr_u00AC_;
   public static final Stroke spr_uFE3B_ = new BasicStroke(0.0F);
   public static final int spr_u203B_ = 2;
   public static final float[] spr_u00A7_;
   public static final float[] spr_u2046_;
   public static final int spr_u2122_ = 256;
   public Stroke spr_u2021_;
   public static final int spr_u2022_ = 0;
   public static final float[] spr_u00AE_;
   public static final int spr_u00A9_ = 0;
   public static final int spr_u2019_ = 8;
   public boolean spr_u00B6_ = false;
   public static final int spr_u201C_ = 3;
   public static final int spr_u2018_ = 65536;
   public static final int spr_u2020_ = 61440;
   public static final int spr_u2026_ = 5;
   public static final int spr_u203C_ = 0;
   public static final int spr_u201D_ = 0;
   public static final Color spr_u2031_ = new Color(0, 0, 0, 0);

   static {
      float[] afloat = new float[2];
      boolean flag = true;
      afloat[0] = 18.0F;
      afloat[1] = 6.0F;
      spr_u00AE_ = afloat;
      afloat = new float[4];
      flag = true;
      afloat[0] = 9.0F;
      afloat[1] = 6.0F;
      afloat[2] = 3.0F;
      afloat[3] = 6.0F;
      spr_u00A7_ = afloat;
      afloat = new float[6];
      flag = true;
      afloat[0] = 9.0F;
      afloat[1] = 3.0F;
      afloat[2] = 3.0F;
      afloat[3] = 3.0F;
      afloat[4] = 3.0F;
      afloat[5] = 3.0F;
      spr_u00AC_ = afloat;
      afloat = new float[2];
      flag = true;
      afloat[0] = 3.0F;
      afloat[1] = 3.0F;
      spr_u2046_ = afloat;
   }

   public sprxyfa(Stroke stroke, Color color) {
      sprxyfa sprxyfa;
      if (stroke instanceof sprnfga) {
         sprxyfa = this;
         this.spr_u2013_ = spr_u2031_;
      } else {
         if (stroke instanceof BasicStroke && ((BasicStroke)stroke).getLineWidth() > 1.0F) {
            this.spr_u00B6_ = true;
         }

         sprxyfa = this;
      }

      sprxyfa.spr_u2021_ = stroke;
      this.spr_u2013_ = color;
   }

   public boolean spr_u215A__u2021__uFEFF__u2014_/* $VF was: spr⅚‡﻿— */() {
      return this.spr_u00B6_;
   }

   public static Stroke spr_u2539__u2020__uFEFF__u2014_/* $VF was: spr┹†﻿— */(int i, int j) {
      float[] afloat = null;
      float f = 10.0F;
      switch (i & 15) {
         case 0:
         case 6:
         default:
            afloat = null;
            break;
         case 1:

            afloat = (float[])spr_u00AE_.clone();
            break;
         case 2:
            afloat = (float[])spr_u2046_.clone();
            break;
         case 3:
            afloat = (float[])spr_u00A7_.clone();
            break;
         case 4:
            afloat = (float[])spr_u00AC_.clone();
            break;
         case 5:
            return new sprnfga();
      }

      byte b0 = 1;
      byte b1 = 1;
      if ((i & 65536) == 0 && j < 2) {
         j = 1;
         b0 = 0;
         b1 = 2;
      } else {
         int k;
         switch (i & 3840) {
            case 0:
            default:
               b0 = 1;
               k = i;
               break;
            case 256:

               b0 = 2;
               k = i;
               break;
            case 512:
               b0 = 0;
               k = i;
         }

         switch (k & 61440) {
            case 0:
            default:
               b1 = 1;
               k = j;
               break;
            case 4096:

               b1 = 2;
               k = j;
               break;
            case 8192:
               b1 = 0;
               k = j;
         }

         if (k == 0) {
            j = 1;
         }
      }

      return new BasicStroke(j, b0, b1, f, afloat, 0.0F);
   }

   public sprxyfa(int i, int j, sprzwfa sprzwfa, int[] aint, sproxfa sproxfa) throws sprrofa {
      if ((i & 15) == 5) {
         this.spr_u2021_ = new sprnfga();
         this.spr_u2013_ = spr_u2031_;
      } else {
         float f = 10.0F;
         float[] afloat = null;
         switch (i & 15) {
            case 0:
            case 5:
            case 6:
            default:
               afloat = null;
               break;
            case 1:

               afloat = (float[])spr_u00AE_.clone();
               break;
            case 2:
               afloat = (float[])spr_u2046_.clone();
               break;
            case 3:
               afloat = (float[])spr_u00A7_.clone();
               break;
            case 4:
               afloat = (float[])spr_u00AC_.clone();
               break;
            case 7:
               if (aint == null) {
                  throw new InvalidParameterException(
                     sprepaa.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                        "p*\u007f,s<r*t l<\u0000\tE\u0017\u0000\u000bE\bU\u0010R\u001c\u0000\u0017O\r\u0000\u0017U\u0015LYS\rY\u0015E<N\rR\u0010E\n\u0000\u0018R\u000bA\u0000\u000e"
                     )
                  );
               }

               float[] afloat2 = new float[aint.length];
               boolean flag = true;
               afloat = afloat2;
               float f1 = j > 0 ? j : 1.0F;

               int k;
               for (int i1 = k = 0; i1 < aint.length; i1 = k) {
                  int i2 = k;
                  float f2 = aint[k] / f1;
                  k++;
                  afloat[i2] = f2;
               }
         }

         byte b0 = 1;
         byte b1 = 1;
         int k1;
         if ((i & 65536) == 0 && j < 2) {
            this.spr_u2013_ = sprzwfa.spr_u00AE_;
            j = 1;
            b0 = 0;
            b1 = 2;
            k1 = j;
         } else {
            this.spr_u00B6_ = true;
            float[] afloat1;
            switch (sprzwfa.spr_u201D_) {
               case 0:

                  this.spr_u2013_ = sprzwfa.spr_u00AE_;
                  afloat1 = afloat;
                  break;
               case 1:
                  this.spr_u2021_ = spr_uFE3B_;
                  this.spr_u2013_ = spr_u2031_;
                  afloat1 = afloat;
                  break;
               case 2:
               case 3:
               case 4:
               default:
                  this.spr_u222E_ = sprzwfa.spr_u2503__u2046__uFEFF__u2014_/* $VF was: spr┃⁆﻿— */();
                  afloat1 = afloat;
                  break;
               case 5:
               case 6:
               case 7:
               case 8:
               case 9:
                  if (sproxfa == null) {
                     throw new InvalidParameterException(sprzwq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000fb+w:q1#b>\u007fm*o3#0m\u007f`-f>w6m8#/b+w:q1#=b,f;#/f1-"));
                  }

                  this.spr_u222E_ = new sprndga(sproxfa.spr_u2021_);
                  afloat1 = afloat;
            }

            int l;
            if (afloat1 != null && j > 0) {
               for (int j1 = l = 0; j1 < afloat.length; j1 = l) {
                  int l1 = l;
                  float f3 = afloat[l] * j;
                  l++;
                  afloat[l1] = f3;
               }
            }

            switch (i & 3840) {
               case 0:
               default:
                  b0 = 1;
                  k1 = i;
                  break;
               case 256:

                  b0 = 2;
                  k1 = i;
                  break;
               case 512:
                  b0 = 0;
                  k1 = i;
            }

            switch (k1 & 61440) {
               case 0:
               default:
                  b1 = 1;
                  k1 = j;
                  break;
               case 4096:

                  if (b0 == 0) {
                     b1 = 0;
                     f = 1.0F;
                     k1 = j;
                  } else {
                     b1 = 2;
                     k1 = j;
                  }
                  break;
               case 8192:
                  b1 = 0;
                  k1 = j;
            }
         }

         if (k1 == 0) {
            j = 1;
         }

         this.spr_u2021_ = new BasicStroke(j, b0, b1, f, afloat, 0.0F);
      }
   }

   public void spr_u25CF__u2021__uFEFF__u2014_/* $VF was: spr●‡﻿— */(sprocga sprocga) {
      Graphics2D graphics2d = sprocga.spr_u2243__u2026_/* $VF was: spr≃… */();
      sprxyfa sprxyfa;
      if (!(this.spr_u2021_ instanceof BasicStroke)) {
         sprxyfa = this;
         graphics2d.setStroke(this.spr_u2021_);
      } else {
         BasicStroke basicstroke;
         BasicStroke basicstroke1 = basicstroke = (BasicStroke)this.spr_u2021_;
         float[] afloat = basicstroke1.getDashArray();
         float f = basicstroke1.getLineWidth();
         if (!this.spr_u00B6_) {
            if (afloat != null) {
               float f1;
               if ((f1 = (float)Math.sqrt(Math.abs(graphics2d.getTransform().getDeterminant()))) < 1.0E-4F) {
                  f1 = 1.0E-4F;
               }

               f = 1.0F / f1;

               int i;
               for (int j = i = 0; j < afloat.length; j = i) {
                  int k = i;
                  float f2 = afloat[i] * f;
                  i++;
                  afloat[k] = f2;
               }
            }

            if (sprocga.spr_u21AE_.spr_u00A9_ != null) {
               f *= (float)Math.sqrt(Math.abs(sprocga.spr_u21AE_.spr_u00A9_.getDeterminant()));
            }
         }

         graphics2d.setStroke(new BasicStroke(f, basicstroke.getEndCap(), basicstroke.getLineJoin(), sprocga.spr_u21AE_.spr_u232C_, afloat, basicstroke.getDashPhase()));
         sprxyfa = this;
      }

      if (sprxyfa.spr_u222E_ != null) {
         this.spr_u222E_.spr_u2521__u2021__uFEFF__u2014_/* $VF was: spr┡‡﻿— */(sprocga);
      } else {
         if (this.spr_u2013_ != null) {
            if (this.spr_u2013_ instanceof Color) {
               graphics2d.setPaint(sprocga.spr_u2533__u2021__uFEFF__u2014_/* $VF was: spr┳‡﻿— */((Color)this.spr_u2013_));
               return;
            }

            graphics2d.setPaint(this.spr_u2013_);
         }
      }
   }
}
