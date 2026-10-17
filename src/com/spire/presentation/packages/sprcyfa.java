package com.spire.presentation.packages;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Point;
import java.awt.Rectangle;
import java.awt.Shape;
import java.awt.font.FontRenderContext;
import java.awt.font.GlyphVector;
import java.awt.geom.AffineTransform;
import java.awt.geom.PathIterator;
import java.awt.image.BufferedImage;
import java.util.ArrayList;

public final class sprcyfa extends sprutfa {
   private ArrayList spr_u201D_ = new ArrayList();
   private Rectangle spr_u2031_;

   @Override
   public void spr_u322B__u20E1__u2021__uFEFF__u2014_/* $VF was: spr㈫⃡‡﻿— */(int i, int j) {
      this.spr_u2506__u2046__uFEFF__u2014_/* $VF was: spr┆⁆﻿— */(new sprsdga(i, j));
   }

   @Override
   public void spr_u21A0__u2020__uFEFF__u2014_/* $VF was: spr↠†﻿— */(Color color) {
      this.spr_u2506__u2046__uFEFF__u2014_/* $VF was: spr┆⁆﻿— */(new sprgxfa(color));
   }

   @Override
   public void spr_u215B__u2021__uFEFF__u2014_/* $VF was: spr⅛‡﻿— */(Point[] apoint) {
      if (apoint.length != 0) {
         int i = apoint[0].x;
         int j = apoint[0].y;
         int k = i;
         int l = j;

         int i1;
         for (int j1 = i1 = 0; j1 < apoint.length; j1 = ++i1) {
            Point point = apoint[i1];
            if (i > point.x) {
               i = point.x;
               j1 = j;
            } else {
               if (k < point.x) {
                  k = point.x;
               }

               j1 = j;
            }

            if (j1 > point.y) {
               j = point.y;
            } else if (l < point.y) {
               l = point.y;
            }
         }

         if (-32768 <= i && k <= 32767 && -32768 <= j && l <= 32767) {
            this.spr_u2506__u2046__uFEFF__u2014_/* $VF was: spr┆⁆﻿— */(new sprybga(apoint, new Rectangle(i, j, k - i, l - j)));
         } else {
            this.spr_u2506__u2046__uFEFF__u2014_/* $VF was: spr┆⁆﻿— */(new sprgfga(apoint, new Rectangle(i, j, k - i, l - j)));
         }
      }
   }

   @Override
   public void spr_u2508__u2020__uFEFF__u2014_/* $VF was: spr┈†﻿— */(Rectangle rectangle, int i) {
      this.spr_u2506__u2046__uFEFF__u2014_/* $VF was: spr┆⁆﻿— */(new sprnzfa(new sprqlfa(rectangle), i));
   }

   @Override
   public void spr_u2449__u2021__uFEFF__u2014_/* $VF was: spr⑉‡﻿— */(spreufa spreufa, int i) {
      this.spr_u2506__u2046__uFEFF__u2014_/* $VF was: spr┆⁆﻿— */(new sprhwfa(spreufa, i));
   }

   @Override
   public void spr_u2506__u2021__uFEFF__u2014_/* $VF was: spr┆‡﻿— */(Point[][] apoint) {
      if (apoint.length != 0 && apoint[0].length != 0) {
         int i = apoint[0][0].x;
         int j = apoint[0][0].y;
         int k = i;
         int l = j;

         int i1;
         int j1;
         for (int k1 = i1 = 0; k1 < apoint.length; k1 = ++i1) {
            for (k1 = j1 = 0; k1 < apoint[i1].length; k1 = ++j1) {
               Point point = apoint[i1][j1];
               if (i > point.x) {
                  i = point.x;
                  k1 = j;
               } else {
                  if (k < point.x) {
                     k = point.x;
                  }

                  k1 = j;
               }

               if (k1 > point.y) {
                  j = point.y;
               } else if (l < point.y) {
                  l = point.y;
               }
            }
         }

         if (-32768 <= i && k <= 32767 && -32768 <= j && l <= 32767) {
            this.spr_u2506__u2046__uFEFF__u2014_/* $VF was: spr┆⁆﻿— */(new sprpyfa(apoint, new Rectangle(i, j, k - i, l - j)));
         } else {
            this.spr_u2506__u2046__uFEFF__u2014_/* $VF was: spr┆⁆﻿— */(new sprtaga(apoint, new Rectangle(i, j, k - i, l - j)));
         }
      }
   }

   @Override
   public void spr_u257E__u2021__uFEFF__u2014_/* $VF was: spr╾‡﻿— */() {
      this.spr_u2506__u2046__uFEFF__u2014_/* $VF was: spr┆⁆﻿— */(new sprxxfa(5));
   }

   @Override
   public void spr_u258C__u2513_/* $VF was: spr▌┓ */() {
      this.spr_u2506__u2046__uFEFF__u2014_/* $VF was: spr┆⁆﻿— */(new sprjyfa());
      super.spr_u258C__u2513_/* $VF was: spr▌┓ */();
   }

   @Override
   public void spr_uFEFF__u2014__u2020__uFEFF__u2014_/* $VF was: spr﻿—†﻿— */(int i) {
      this.spr_u2506__u2046__uFEFF__u2014_/* $VF was: spr┆⁆﻿— */(new sprofga(i));
   }

   @Override
   public void spr_u232C__u2020__uFEFF__u2014_/* $VF was: spr⌬†﻿— */(BufferedImage bufferedimage, Rectangle rectangle, Rectangle rectangle1) {
      try {
         int[] aint1 = new int[1];
         boolean flag = true;
         int[] aint = aint1;
         sproxfa sproxfa = new sproxfa(bufferedimage, false, aint);
         this.spr_u2506__u2046__uFEFF__u2014_/* $VF was: spr┆⁆﻿— */(new sprrfga(sproxfa, rectangle, rectangle1));
      } catch (sprrofa sprrofa) {
      }
   }

   @Override
   public void spr_u222D__u2013_/* $VF was: spr∭– */(int i) {
      this.spr_u2506__u2046__uFEFF__u2014_/* $VF was: spr┆⁆﻿— */(new sprigga(i));
   }

   @Override
   public void spr_u251B__u2021__uFEFF__u2014_/* $VF was: spr┛‡﻿— */(int i, int j) {
      this.spr_u2506__u2046__uFEFF__u2014_/* $VF was: spr┆⁆﻿— */(new sprbdga(i, j));
      this.spr_u2503__u2522_/* $VF was: spr┃┢ */(i, j);
   }

   @Override
   public void spr_u258D__u2021__uFEFF__u2014_/* $VF was: spr▍‡﻿— */(sprqlfa sprqlfa) {
      this.spr_u2506__u2046__uFEFF__u2014_/* $VF was: spr┆⁆﻿— */(new sprxcga(sprqlfa));
   }

   @Override
   public void spr_u2509__u2021__uFEFF__u2014_/* $VF was: spr┉‡﻿— */(String s, Point point, FontRenderContext fontrendercontext) {
      sprdsfa sprdsfa = new sprdsfa();
      sprdsfa.spr_u2031_ = s;
      sprdsfa.spr_u201D_ = point;
      sprzyfa sprzyfa = (sprzyfa)this.spr_u215E__u2021__uFEFF__u2014_/* $VF was: spr⅞‡﻿— */(this.spr_u00B6_).spr_u2031_;
      GlyphVector glyphvector = (new sprtcga(null, sprzyfa)).spr_u2019_.createGlyphVector(fontrendercontext, s);
      sprdsfa.spr_u2018_ = glyphvector.getPixelBounds(fontrendercontext, point.x, point.y);
      this.spr_u2506__u2046__uFEFF__u2014_/* $VF was: spr┆⁆﻿— */(new sprlcga(sprdsfa, sprdsfa.spr_u2018_));
   }

   @Override
   public void spr_u2553__u2021__uFEFF__u2014_/* $VF was: spr╓‡﻿— */(Point[] apoint) {
      if (apoint.length != 0) {
         int i = this.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */();
         int j = this.spr_u3181_();
         int k = i;
         int l = j;

         int i1;
         for (int j1 = i1 = 0; j1 < apoint.length; j1 = ++i1) {
            Point point = apoint[i1];
            if (i > point.x) {
               i = point.x;
               j1 = j;
            } else {
               if (k < point.x) {
                  k = point.x;
               }

               j1 = j;
            }

            if (j1 > point.y) {
               j = point.y;
            } else if (l < point.y) {
               l = point.y;
            }
         }

         sprcyfa sprcyfa;
         if (-32768 <= i && k <= 32767 && -32768 <= j && l <= 32767) {
            sprcyfa = this;
            this.spr_u2506__u2046__uFEFF__u2014_/* $VF was: spr┆⁆﻿— */(new sprzfga(apoint, new Rectangle(i, j, k - i, l - j)));
         } else {
            sprcyfa = this;
            this.spr_u2506__u2046__uFEFF__u2014_/* $VF was: spr┆⁆﻿— */(new sprqwfa(apoint, new Rectangle(i, j, k - i, l - j)));
         }

         sprcyfa.spr_uFE3C__u2020__uFEFF__u2014_/* $VF was: spr︼†﻿— */(apoint[apoint.length - 1]);
      }
   }

   @Override
   public void spr_u2554__u2021__uFEFF__u2014_/* $VF was: spr╔‡﻿— */(sprzwfa sprzwfa, int i) {
      this.spr_u2506__u2046__uFEFF__u2014_/* $VF was: spr┆⁆﻿— */(new sprlwfa(sprzwfa, i));
   }

   public void spr_u2512__u2515_/* $VF was: spr┒┕ */() {
      this.spr_u2506__u2046__uFEFF__u2014_/* $VF was: spr┆⁆﻿— */(new sprlfga());
   }

   @Override
   public void spr_u25D0__u2021__uFEFF__u2014_/* $VF was: spr◐‡﻿— */(Point[] apoint) {
      if (apoint.length != 0) {
         int i = this.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */();
         int j = this.spr_u3181_();
         int k = i;
         int l = j;

         int i1;
         for (int j1 = i1 = 0; j1 < apoint.length; j1 = ++i1) {
            Point point = apoint[i1];
            if (i > point.x) {
               i = point.x;
               j1 = j;
            } else {
               if (k < point.x) {
                  k = point.x;
               }

               j1 = j;
            }

            if (j1 > point.y) {
               j = point.y;
            } else if (l < point.y) {
               l = point.y;
            }
         }

         sprcyfa sprcyfa;
         if (-32768 <= i && k <= 32767 && -32768 <= j && l <= 32767) {
            sprcyfa = this;
            this.spr_u2506__u2046__uFEFF__u2014_/* $VF was: spr┆⁆﻿— */(new sprpaga(apoint, new Rectangle(i, j, k - i, l - j)));
         } else {
            sprcyfa = this;
            this.spr_u2506__u2046__uFEFF__u2014_/* $VF was: spr┆⁆﻿— */(new spraega(apoint, new Rectangle(i, j, k - i, l - j)));
         }

         sprcyfa.spr_uFE3C__u2020__uFEFF__u2014_/* $VF was: spr︼†﻿— */(apoint[apoint.length - 1]);
      }
   }

   @Override
   public void spr_u00A9__u2020__uFEFF__u2014_/* $VF was: spr©†﻿— */(sprqlfa sprqlfa, int i) {
      this.spr_u2506__u2046__uFEFF__u2014_/* $VF was: spr┆⁆﻿— */(new sprnzfa(sprqlfa, i));
   }

   @Override
   public void spr_u2545__u2515_(int arg0) {
      com.spire.presentation.packages.sprwcga recoveredValue0 = ((com.spire.presentation.packages.sprcyfa)(this)).spr_u215E__u2021__uFEFF__u2014_((int)(arg0));
      com.spire.presentation.packages.sprwcga recoveredValue1 = recoveredValue0;
      java.lang.Object recoveredValue2 = ((com.spire.presentation.packages.sprwcga)(recoveredValue0)).spr_u2031_;
      boolean recoveredValue3 = (recoveredValue2 instanceof com.spire.presentation.packages.sprzwfa);
      if ((recoveredValue3 ? 1 : 0) == 0) {
         java.lang.Object recoveredValue4 = ((com.spire.presentation.packages.sprwcga)(recoveredValue1)).spr_u2031_;
         boolean recoveredValue5 = (recoveredValue4 instanceof com.spire.presentation.packages.spreufa);
         if ((recoveredValue5 ? 1 : 0) == 0) {
            java.lang.Object recoveredValue6 = ((com.spire.presentation.packages.sprwcga)(recoveredValue1)).spr_u2031_;
            boolean recoveredValue7 = (recoveredValue6 instanceof com.spire.presentation.packages.sprfnfa);
            if ((recoveredValue7 ? 1 : 0) == 0) {
               java.lang.Object recoveredValue8 = ((com.spire.presentation.packages.sprwcga)(recoveredValue1)).spr_u2031_;
               boolean recoveredValue9 = (recoveredValue8 instanceof com.spire.presentation.packages.sprzyfa);
               if ((recoveredValue9 ? 1 : 0) == 0) {
                  com.spire.presentation.packages.sprzgga recoveredValue11 = new com.spire.presentation.packages.sprzgga((int)(arg0));
                  this.spr_u2506__u2046__uFEFF__u2014_((com.spire.presentation.packages.spridga)(recoveredValue11));
                  return;
               } else {
                  ((com.spire.presentation.packages.sprutfa)(this)).spr_u00B6_ = arg0;
                  com.spire.presentation.packages.sprzgga recoveredValue13 = new com.spire.presentation.packages.sprzgga((int)(arg0));
                  this.spr_u2506__u2046__uFEFF__u2014_((com.spire.presentation.packages.spridga)(recoveredValue13));
                  return;
               }
            } else {
               ((com.spire.presentation.packages.sprutfa)(this)).spr_u201D_ = arg0;
               com.spire.presentation.packages.sprzgga recoveredValue15 = new com.spire.presentation.packages.sprzgga((int)(arg0));
               this.spr_u2506__u2046__uFEFF__u2014_((com.spire.presentation.packages.spridga)(recoveredValue15));
               return;
            }
         } else {
            ((com.spire.presentation.packages.sprutfa)(this)).spr_u2018_ = arg0;
            com.spire.presentation.packages.sprzgga recoveredValue17 = new com.spire.presentation.packages.sprzgga((int)(arg0));
            this.spr_u2506__u2046__uFEFF__u2014_((com.spire.presentation.packages.spridga)(recoveredValue17));
            return;
         }
      } else {
         ((com.spire.presentation.packages.sprutfa)(this)).spr_u2018_ = arg0;
         com.spire.presentation.packages.sprzgga recoveredValue19 = new com.spire.presentation.packages.sprzgga((int)(arg0));
         this.spr_u2506__u2046__uFEFF__u2014_((com.spire.presentation.packages.spridga)(recoveredValue19));
         return;
      }
   }

   public sprcyfa(Rectangle rectangle, Dimension dimension, Dimension dimension1) {
      sprrcga sprrcga = new sprrcga();
      sprrcga.spr_u2031_ = rectangle;
      sprrcga.spr_u2544__uFEFF__u2014_ = dimension;
      sprrcga.spr_u2584_ = dimension1;
      this.spr_u2506__u2046__uFEFF__u2014_/* $VF was: spr┆⁆﻿— */(sprrcga);
      this.spr_u2506__u2046__uFEFF__u2014_/* $VF was: spr┆⁆﻿— */(new sprffga(1));
      this.spr_u2506__u2046__uFEFF__u2014_/* $VF was: spr┆⁆﻿— */(new sprogga(24));
   }

   @Override
   public void spr_u2532__u2021__uFEFF__u2014_/* $VF was: spr┲‡﻿— */(int i) {
      this.spr_u2506__u2046__uFEFF__u2014_/* $VF was: spr┆⁆﻿— */(new sprfgga(i));
   }

   @Override
   public void spr_u2339__u2021__uFEFF__u2014_/* $VF was: spr⌹‡﻿— */(int i, int j) {
      this.spr_u2506__u2046__uFEFF__u2014_/* $VF was: spr┆⁆﻿— */(new sprncga(i, j));
   }

   @Override
   public void spr_u253C__u2020__uFEFF__u2014_/* $VF was: spr┼†﻿— */(Point[][] apoint) {
      if (apoint.length != 0 && apoint[0].length != 0) {
         int i = apoint[0][0].x;
         int j = apoint[0][0].y;
         int k = i;
         int l = j;

         int i1;
         int j1;
         for (int k1 = i1 = 0; k1 < apoint.length; k1 = ++i1) {
            for (k1 = j1 = 0; k1 < apoint[i1].length; k1 = ++j1) {
               Point point = apoint[i1][j1];
               if (i > point.x) {
                  i = point.x;
                  k1 = j;
               } else {
                  if (k < point.x) {
                     k = point.x;
                  }

                  k1 = j;
               }

               if (k1 > point.y) {
                  j = point.y;
               } else if (l < point.y) {
                  l = point.y;
               }
            }
         }

         if (-32768 <= i && k <= 32767 && -32768 <= j && l <= 32767) {
            this.spr_u2506__u2046__uFEFF__u2014_/* $VF was: spr┆⁆﻿— */(new sprwzfa(apoint, new Rectangle(i, j, k - i, l - j)));
         } else {
            this.spr_u2506__u2046__uFEFF__u2014_/* $VF was: spr┆⁆﻿— */(new sprbfga(apoint, new Rectangle(i, j, k - i, l - j)));
         }
      }
   }

   @Override
   public void spr_u2500__u2020__uFEFF__u2014_/* $VF was: spr─†﻿— */(sprzyfa sprzyfa, int i) {
      this.spr_u2506__u2046__uFEFF__u2014_/* $VF was: spr┆⁆﻿— */(new sprcfga(sprzyfa, i));
   }

   @Override
   public void spr_u2526__u2020__uFEFF__u2014_/* $VF was: spr┦†﻿— */(Point[] apoint, Color[] acolor, int[] aint) {
   }

   @Override
   public void spr_u233A__u2020__uFEFF__u2014_/* $VF was: spr⌺†﻿— */(String[] astring, Point[] apoint, FontRenderContext fontrendercontext) {
      sprdsfa[] asprdsfa1 = new sprdsfa[astring.length];
      boolean flag = true;
      sprdsfa[] asprdsfa = asprdsfa1;

      int i;
      for (int j = i = 0; j < astring.length; j = i) {
         asprdsfa[i] = new sprdsfa();
         asprdsfa[i].spr_u2031_ = astring[i];
         asprdsfa[i].spr_u201D_ = apoint[i++];
      }

      this.spr_u2506__u2046__uFEFF__u2014_/* $VF was: spr┆⁆﻿— */(new sprqcga());
   }

   @Override
   public void spr_u253A__u2020__uFEFF__u2014_/* $VF was: spr┺†﻿— */(sprfnfa sprfnfa, int i) {
      this.spr_u2506__u2046__uFEFF__u2014_/* $VF was: spr┆⁆﻿— */(new sprzdga(sprfnfa, i));
   }

   @Override
   public void spr_u2515__u2021__uFEFF__u2014_/* $VF was: spr┕‡﻿— */(int[] aint) {
      int i;
      for (int j = i = 0; j < this.spr_u201D_.size(); j = i) {
         Object object = this.spr_u201D_.get(i);
         i++;
         ((spridga)object).spr_u232B__u201D__uFEFF__u2014_/* $VF was: spr⌫”﻿— */(aint);
      }
   }

   @Override
   public void spr_u25CD__u2021__uFEFF__u2014_/* $VF was: spr◍‡﻿— */(int i, int j) {
      this.spr_u2506__u2046__uFEFF__u2014_/* $VF was: spr┆⁆﻿— */(new sprzcga(i, j));
   }

   @Override
   public void spr_u232D__u2020__uFEFF__u2014_/* $VF was: spr⌭†﻿— */(Rectangle rectangle) {
      Point[] apoint1 = new Point[5];
      boolean flag = true;
      boolean flag1 = false;
      apoint1[0] = new Point(rectangle.x, rectangle.y);
      apoint1[1] = new Point(rectangle.x + rectangle.width, rectangle.y);
      apoint1[2] = new Point(rectangle.x + rectangle.width, rectangle.y + rectangle.height);
      apoint1[3] = new Point(rectangle.x, rectangle.y + rectangle.height);
      apoint1[4] = new Point(rectangle.x, rectangle.y);
      Point[] apoint = apoint1;
      this.spr_u2506__u2046__uFEFF__u2014_/* $VF was: spr┆⁆﻿— */(new sprgyfa(apoint, rectangle));
   }

   @Override
   public void spr_u2447__u2020__uFEFF__u2014_/* $VF was: spr⑇†﻿— */(int i, int j) {
      this.spr_u2506__u2046__uFEFF__u2014_/* $VF was: spr┆⁆﻿— */(new sprkyfa(new Point(i, j)));
   }

   @Override
   public void spr_u25A7__u2021__uFEFF__u2014_/* $VF was: spr▧‡﻿— */(int i, int j) {
      this.spr_u201D_.add(i, new spryzfa(j));
   }

   @Override
   public void spr_u2591__u2021__uFEFF__u2014_/* $VF was: spr░‡﻿— */(Rectangle rectangle) {
      this.spr_u2506__u2046__uFEFF__u2014_/* $VF was: spr┆⁆﻿— */(new sprlhga(rectangle));
   }

   @Override
   public void spr_uFE3B__u00B6_/* $VF was: spr︻¶ */() {
      this.spr_u2506__u2046__uFEFF__u2014_/* $VF was: spr┆⁆﻿— */(new sprxcga(null));
   }

   @Override
   public void spr_u215B__uFEFF__u2014_/* $VF was: spr⅛﻿— */() {
      this.spr_u2506__u2046__uFEFF__u2014_/* $VF was: spr┆⁆﻿— */(new sprswfa(this.spr_u2031_));
   }

   @Override
   public void spr_u244A__u2021__uFEFF__u2014_/* $VF was: spr⑊‡﻿— */(int i, int j) {
      this.spr_u2506__u2046__uFEFF__u2014_/* $VF was: spr┆⁆﻿— */(new sprmaga(i, j));
      this.spr_u2503__u2522_/* $VF was: spr┃┢ */(i, j);
   }

   @Override
   public void spr_u252E__u2021__uFEFF__u2014_(java.awt.Shape arg0) {
      java.util.ArrayList recoveredValue1 = new java.util.ArrayList();
      java.util.ArrayList recoveredValue2 = recoveredValue1;
      int recoveredValue3 = -1;
      com.spire.presentation.packages.sprezfa recoveredValue5 = new com.spire.presentation.packages.sprezfa();
      this.spr_u2506__u2046__uFEFF__u2014_((com.spire.presentation.packages.spridga)(recoveredValue5));
      java.awt.geom.PathIterator recoveredValue6 = ((java.awt.Shape)(arg0)).getPathIterator((java.awt.geom.AffineTransform)(null));
      java.awt.geom.PathIterator recoveredValue7 = recoveredValue6;
      int recoveredValue8 = (int)(recoveredValue3);
      java.awt.geom.PathIterator recoveredValue9 = (java.awt.geom.PathIterator)(recoveredValue6);
      looprecoveredValue10: while (true) {
         boolean recoveredValue11 = ((java.awt.geom.PathIterator)(recoveredValue9)).isDone();
         if ((recoveredValue11 ? 1 : 0) != 0) {
            int recoveredValue12 = ((java.util.ArrayList)(recoveredValue2)).size();
            if (recoveredValue12 <= 0) {
               com.spire.presentation.packages.sprbgga recoveredValue14 = new com.spire.presentation.packages.sprbgga();
               this.spr_u2506__u2046__uFEFF__u2014_((com.spire.presentation.packages.spridga)(recoveredValue14));
               java.awt.Rectangle recoveredValue15 = ((java.awt.Shape)(arg0)).getBounds();
               ((com.spire.presentation.packages.sprcyfa)(this)).spr_u2031_ = recoveredValue15;
               return;
            } else {
               switch (recoveredValue8) {
                  case 1: {
                  java.awt.geom.PathIterator recoveredValue16 = (java.awt.geom.PathIterator)(recoveredValue7);
                  java.util.ArrayList recoveredValue17 = (java.util.ArrayList)(recoveredValue2);
                  looprecoveredValue18: while (true) {
                     if (0 != 0) {
                        java.awt.geom.PathIterator recoveredValue19 = (java.awt.geom.PathIterator)(recoveredValue16);
                        java.util.ArrayList recoveredValue20 = (java.util.ArrayList)(recoveredValue17);
                        recoveredValue16 = recoveredValue19;
                        recoveredValue17 = recoveredValue20;
                        continue looprecoveredValue18;
                     } else {
                        int recoveredValue21 = ((java.util.ArrayList)(recoveredValue17)).size();
                        if (recoveredValue21 != 1) {
                           int recoveredValue22 = ((java.util.ArrayList)(recoveredValue2)).size();
                           java.awt.Point[] recoveredValue23 = new java.awt.Point[recoveredValue22];
                           java.lang.Object[] recoveredValue24 = ((java.util.ArrayList)(recoveredValue2)).toArray((java.lang.Object[])(recoveredValue23));
                           java.awt.Point[] recoveredValue25 = (java.awt.Point[])((java.lang.Object)(recoveredValue24));
                           java.awt.Point[] recoveredValue26 = (java.awt.Point[])((java.lang.Object)(recoveredValue25));
                           ((com.spire.presentation.packages.sprcyfa)(this)).spr_u2553__u2021__uFEFF__u2014_((java.awt.Point[])(recoveredValue26));
                           com.spire.presentation.packages.sprbgga recoveredValue28 = new com.spire.presentation.packages.sprbgga();
                           this.spr_u2506__u2046__uFEFF__u2014_((com.spire.presentation.packages.spridga)(recoveredValue28));
                           java.awt.Rectangle recoveredValue29 = ((java.awt.Shape)(arg0)).getBounds();
                           ((com.spire.presentation.packages.sprcyfa)(this)).spr_u2031_ = recoveredValue29;
                           return;
                        } else {
                           java.lang.Object recoveredValue30 = ((java.util.ArrayList)(recoveredValue2)).get((int)(0));
                           java.awt.Point recoveredValue31 = (java.awt.Point)((java.lang.Object)(recoveredValue30));
                           java.awt.Point recoveredValue32 = recoveredValue31;
                           int recoveredValue33 = ((java.awt.Point)(recoveredValue32)).x;
                           int recoveredValue34 = ((java.awt.Point)(recoveredValue32)).y;
                           ((com.spire.presentation.packages.sprcyfa)(this)).spr_u244A__u2021__uFEFF__u2014_((int)(recoveredValue33), (int)(recoveredValue34));
                           com.spire.presentation.packages.sprbgga recoveredValue36 = new com.spire.presentation.packages.sprbgga();
                           this.spr_u2506__u2046__uFEFF__u2014_((com.spire.presentation.packages.spridga)(recoveredValue36));
                           java.awt.Rectangle recoveredValue37 = ((java.awt.Shape)(arg0)).getBounds();
                           ((com.spire.presentation.packages.sprcyfa)(this)).spr_u2031_ = recoveredValue37;
                           return;
                        }
                     }
                  }
                  }
                  case 2: {
                  int recoveredValue38 = ((java.util.ArrayList)(recoveredValue2)).size();
                  java.awt.Point[] recoveredValue39 = new java.awt.Point[recoveredValue38];
                  java.lang.Object[] recoveredValue40 = ((java.util.ArrayList)(recoveredValue2)).toArray((java.lang.Object[])(recoveredValue39));
                  java.awt.Point[] recoveredValue41 = (java.awt.Point[])((java.lang.Object)(recoveredValue40));
                  java.awt.Point[] recoveredValue42 = (java.awt.Point[])((java.lang.Object)(recoveredValue41));
                  ((com.spire.presentation.packages.sprcyfa)(this)).spr_u2103__u2021__uFEFF__u2014_((java.awt.Point[])(recoveredValue42));
                  com.spire.presentation.packages.sprbgga recoveredValue44 = new com.spire.presentation.packages.sprbgga();
                  this.spr_u2506__u2046__uFEFF__u2014_((com.spire.presentation.packages.spridga)(recoveredValue44));
                  java.awt.Rectangle recoveredValue45 = ((java.awt.Shape)(arg0)).getBounds();
                  ((com.spire.presentation.packages.sprcyfa)(this)).spr_u2031_ = recoveredValue45;
                  return;
                  }
                  case 3: {
                  int recoveredValue46 = ((java.util.ArrayList)(recoveredValue2)).size();
                  java.awt.Point[] recoveredValue47 = new java.awt.Point[recoveredValue46];
                  java.lang.Object[] recoveredValue48 = ((java.util.ArrayList)(recoveredValue2)).toArray((java.lang.Object[])(recoveredValue47));
                  java.awt.Point[] recoveredValue49 = (java.awt.Point[])((java.lang.Object)(recoveredValue48));
                  java.awt.Point[] recoveredValue50 = (java.awt.Point[])((java.lang.Object)(recoveredValue49));
                  ((com.spire.presentation.packages.sprcyfa)(this)).spr_u25D0__u2021__uFEFF__u2014_((java.awt.Point[])(recoveredValue50));
                  com.spire.presentation.packages.sprbgga recoveredValue52 = new com.spire.presentation.packages.sprbgga();
                  this.spr_u2506__u2046__uFEFF__u2014_((com.spire.presentation.packages.spridga)(recoveredValue52));
                  java.awt.Rectangle recoveredValue53 = ((java.awt.Shape)(arg0)).getBounds();
                  ((com.spire.presentation.packages.sprcyfa)(this)).spr_u2031_ = recoveredValue53;
                  return;
                  }
                  default: {
                  com.spire.presentation.packages.sprbgga recoveredValue55 = new com.spire.presentation.packages.sprbgga();
                  this.spr_u2506__u2046__uFEFF__u2014_((com.spire.presentation.packages.spridga)(recoveredValue55));
                  java.awt.Rectangle recoveredValue56 = ((java.awt.Shape)(arg0)).getBounds();
                  ((com.spire.presentation.packages.sprcyfa)(this)).spr_u2031_ = recoveredValue56;
                  return;
                  }
               }
            }
         } else {
            float[] recoveredValue57 = new float[6];
            float[] recoveredValue58 = recoveredValue57;
            int recoveredValue59 = ((java.awt.geom.PathIterator)(recoveredValue7)).currentSegment((float[])(recoveredValue58));
            int recoveredValue60 = recoveredValue59;
            if (recoveredValue8 == recoveredValue60) {
               switch (recoveredValue60) {
                  case 0: {
                  com.spire.presentation.packages.sprcyfa recoveredValue61 = (com.spire.presentation.packages.sprcyfa)(this);
                  looprecoveredValue62: while (true) {
                     if (0 != 0) {
                        com.spire.presentation.packages.sprcyfa recoveredValue63 = (com.spire.presentation.packages.sprcyfa)(recoveredValue61);
                        recoveredValue61 = recoveredValue63;
                        continue looprecoveredValue62;
                     } else {
                        float recoveredValue64 = recoveredValue58[0];
                        int recoveredValue65 = java.lang.Math.round((float)(recoveredValue64));
                        float recoveredValue66 = recoveredValue58[1];
                        int recoveredValue67 = java.lang.Math.round((float)(recoveredValue66));
                        ((com.spire.presentation.packages.sprcyfa)(recoveredValue61)).spr_u251B__u2021__uFEFF__u2014_((int)(recoveredValue65), (int)(recoveredValue67));
                        int recoveredValue68 = recoveredValue60;
                        ((java.awt.geom.PathIterator)(recoveredValue7)).next();
                        int recoveredValue69 = (int)(recoveredValue68);
                        java.awt.geom.PathIterator recoveredValue70 = (java.awt.geom.PathIterator)(recoveredValue7);
                        recoveredValue8 = recoveredValue69;
                        recoveredValue9 = recoveredValue70;
                        continue looprecoveredValue10;
                     }
                  }
                  }
                  case 1: {
                  java.awt.Point recoveredValue76 = new java.awt.Point((int)((java.lang.Math.round((float)((recoveredValue58[0]))))), (int)((java.lang.Math.round((float)((recoveredValue58[1]))))));
                  boolean recoveredValue77 = ((java.util.ArrayList)(recoveredValue2)).add((java.lang.Object)(recoveredValue76));
                  int recoveredValue78 = recoveredValue60;
                  ((java.awt.geom.PathIterator)(recoveredValue7)).next();
                  int recoveredValue79 = (int)(recoveredValue78);
                  java.awt.geom.PathIterator recoveredValue80 = (java.awt.geom.PathIterator)(recoveredValue7);
                  recoveredValue8 = recoveredValue79;
                  recoveredValue9 = recoveredValue80;
                  continue looprecoveredValue10;
                  }
                  case 2: {
                  java.awt.Point recoveredValue86 = new java.awt.Point((int)((java.lang.Math.round((float)((recoveredValue58[0]))))), (int)((java.lang.Math.round((float)((recoveredValue58[1]))))));
                  boolean recoveredValue87 = ((java.util.ArrayList)(recoveredValue2)).add((java.lang.Object)(recoveredValue86));
                  java.awt.Point recoveredValue93 = new java.awt.Point((int)((java.lang.Math.round((float)((recoveredValue58[2]))))), (int)((java.lang.Math.round((float)((recoveredValue58[3]))))));
                  boolean recoveredValue94 = ((java.util.ArrayList)(recoveredValue2)).add((java.lang.Object)(recoveredValue93));
                  int recoveredValue95 = recoveredValue60;
                  ((java.awt.geom.PathIterator)(recoveredValue7)).next();
                  int recoveredValue96 = (int)(recoveredValue95);
                  java.awt.geom.PathIterator recoveredValue97 = (java.awt.geom.PathIterator)(recoveredValue7);
                  recoveredValue8 = recoveredValue96;
                  recoveredValue9 = recoveredValue97;
                  continue looprecoveredValue10;
                  }
                  case 3: {
                  java.awt.Point recoveredValue103 = new java.awt.Point((int)((java.lang.Math.round((float)((recoveredValue58[0]))))), (int)((java.lang.Math.round((float)((recoveredValue58[1]))))));
                  boolean recoveredValue104 = ((java.util.ArrayList)(recoveredValue2)).add((java.lang.Object)(recoveredValue103));
                  java.awt.Point recoveredValue110 = new java.awt.Point((int)((java.lang.Math.round((float)((recoveredValue58[2]))))), (int)((java.lang.Math.round((float)((recoveredValue58[3]))))));
                  boolean recoveredValue111 = ((java.util.ArrayList)(recoveredValue2)).add((java.lang.Object)(recoveredValue110));
                  java.awt.Point recoveredValue117 = new java.awt.Point((int)((java.lang.Math.round((float)((recoveredValue58[4]))))), (int)((java.lang.Math.round((float)((recoveredValue58[5]))))));
                  boolean recoveredValue118 = ((java.util.ArrayList)(recoveredValue2)).add((java.lang.Object)(recoveredValue117));
                  int recoveredValue119 = recoveredValue60;
                  ((java.awt.geom.PathIterator)(recoveredValue7)).next();
                  int recoveredValue120 = (int)(recoveredValue119);
                  java.awt.geom.PathIterator recoveredValue121 = (java.awt.geom.PathIterator)(recoveredValue7);
                  recoveredValue8 = recoveredValue120;
                  recoveredValue9 = recoveredValue121;
                  continue looprecoveredValue10;
                  }
                  case 4: {
                  ((com.spire.presentation.packages.sprcyfa)(this)).spr_u2512__u2515_();
                  int recoveredValue122 = recoveredValue60;
                  ((java.awt.geom.PathIterator)(recoveredValue7)).next();
                  int recoveredValue123 = (int)(recoveredValue122);
                  java.awt.geom.PathIterator recoveredValue124 = (java.awt.geom.PathIterator)(recoveredValue7);
                  recoveredValue8 = recoveredValue123;
                  recoveredValue9 = recoveredValue124;
                  continue looprecoveredValue10;
                  }
                  default: {
                  int recoveredValue125 = recoveredValue60;
                  ((java.awt.geom.PathIterator)(recoveredValue7)).next();
                  int recoveredValue126 = (int)(recoveredValue125);
                  java.awt.geom.PathIterator recoveredValue127 = (java.awt.geom.PathIterator)(recoveredValue7);
                  recoveredValue8 = recoveredValue126;
                  recoveredValue9 = recoveredValue127;
                  continue looprecoveredValue10;
                  }
               }
            } else {
               int recoveredValue128 = ((java.util.ArrayList)(recoveredValue2)).size();
               if (recoveredValue128 <= 0) {
                  switch (recoveredValue60) {
                     case 0: {
                     com.spire.presentation.packages.sprcyfa recoveredValue129 = (com.spire.presentation.packages.sprcyfa)(this);
                     looprecoveredValue130: while (true) {
                        if (0 != 0) {
                           com.spire.presentation.packages.sprcyfa recoveredValue131 = (com.spire.presentation.packages.sprcyfa)(recoveredValue129);
                           recoveredValue129 = recoveredValue131;
                           continue looprecoveredValue130;
                        } else {
                           float recoveredValue132 = recoveredValue58[0];
                           int recoveredValue133 = java.lang.Math.round((float)(recoveredValue132));
                           float recoveredValue134 = recoveredValue58[1];
                           int recoveredValue135 = java.lang.Math.round((float)(recoveredValue134));
                           ((com.spire.presentation.packages.sprcyfa)(recoveredValue129)).spr_u251B__u2021__uFEFF__u2014_((int)(recoveredValue133), (int)(recoveredValue135));
                           int recoveredValue136 = recoveredValue60;
                           ((java.awt.geom.PathIterator)(recoveredValue7)).next();
                           int recoveredValue137 = (int)(recoveredValue136);
                           java.awt.geom.PathIterator recoveredValue138 = (java.awt.geom.PathIterator)(recoveredValue7);
                           recoveredValue8 = recoveredValue137;
                           recoveredValue9 = recoveredValue138;
                           continue looprecoveredValue10;
                        }
                     }
                     }
                     case 1: {
                     java.awt.Point recoveredValue144 = new java.awt.Point((int)((java.lang.Math.round((float)((recoveredValue58[0]))))), (int)((java.lang.Math.round((float)((recoveredValue58[1]))))));
                     boolean recoveredValue145 = ((java.util.ArrayList)(recoveredValue2)).add((java.lang.Object)(recoveredValue144));
                     int recoveredValue146 = recoveredValue60;
                     ((java.awt.geom.PathIterator)(recoveredValue7)).next();
                     int recoveredValue147 = (int)(recoveredValue146);
                     java.awt.geom.PathIterator recoveredValue148 = (java.awt.geom.PathIterator)(recoveredValue7);
                     recoveredValue8 = recoveredValue147;
                     recoveredValue9 = recoveredValue148;
                     continue looprecoveredValue10;
                     }
                     case 2: {
                     java.awt.Point recoveredValue154 = new java.awt.Point((int)((java.lang.Math.round((float)((recoveredValue58[0]))))), (int)((java.lang.Math.round((float)((recoveredValue58[1]))))));
                     boolean recoveredValue155 = ((java.util.ArrayList)(recoveredValue2)).add((java.lang.Object)(recoveredValue154));
                     java.awt.Point recoveredValue161 = new java.awt.Point((int)((java.lang.Math.round((float)((recoveredValue58[2]))))), (int)((java.lang.Math.round((float)((recoveredValue58[3]))))));
                     boolean recoveredValue162 = ((java.util.ArrayList)(recoveredValue2)).add((java.lang.Object)(recoveredValue161));
                     int recoveredValue163 = recoveredValue60;
                     ((java.awt.geom.PathIterator)(recoveredValue7)).next();
                     int recoveredValue164 = (int)(recoveredValue163);
                     java.awt.geom.PathIterator recoveredValue165 = (java.awt.geom.PathIterator)(recoveredValue7);
                     recoveredValue8 = recoveredValue164;
                     recoveredValue9 = recoveredValue165;
                     continue looprecoveredValue10;
                     }
                     case 3: {
                     java.awt.Point recoveredValue171 = new java.awt.Point((int)((java.lang.Math.round((float)((recoveredValue58[0]))))), (int)((java.lang.Math.round((float)((recoveredValue58[1]))))));
                     boolean recoveredValue172 = ((java.util.ArrayList)(recoveredValue2)).add((java.lang.Object)(recoveredValue171));
                     java.awt.Point recoveredValue178 = new java.awt.Point((int)((java.lang.Math.round((float)((recoveredValue58[2]))))), (int)((java.lang.Math.round((float)((recoveredValue58[3]))))));
                     boolean recoveredValue179 = ((java.util.ArrayList)(recoveredValue2)).add((java.lang.Object)(recoveredValue178));
                     java.awt.Point recoveredValue185 = new java.awt.Point((int)((java.lang.Math.round((float)((recoveredValue58[4]))))), (int)((java.lang.Math.round((float)((recoveredValue58[5]))))));
                     boolean recoveredValue186 = ((java.util.ArrayList)(recoveredValue2)).add((java.lang.Object)(recoveredValue185));
                     int recoveredValue187 = recoveredValue60;
                     ((java.awt.geom.PathIterator)(recoveredValue7)).next();
                     int recoveredValue188 = (int)(recoveredValue187);
                     java.awt.geom.PathIterator recoveredValue189 = (java.awt.geom.PathIterator)(recoveredValue7);
                     recoveredValue8 = recoveredValue188;
                     recoveredValue9 = recoveredValue189;
                     continue looprecoveredValue10;
                     }
                     case 4: {
                     ((com.spire.presentation.packages.sprcyfa)(this)).spr_u2512__u2515_();
                     int recoveredValue190 = recoveredValue60;
                     ((java.awt.geom.PathIterator)(recoveredValue7)).next();
                     int recoveredValue191 = (int)(recoveredValue190);
                     java.awt.geom.PathIterator recoveredValue192 = (java.awt.geom.PathIterator)(recoveredValue7);
                     recoveredValue8 = recoveredValue191;
                     recoveredValue9 = recoveredValue192;
                     continue looprecoveredValue10;
                     }
                     default: {
                     int recoveredValue193 = recoveredValue60;
                     ((java.awt.geom.PathIterator)(recoveredValue7)).next();
                     int recoveredValue194 = (int)(recoveredValue193);
                     java.awt.geom.PathIterator recoveredValue195 = (java.awt.geom.PathIterator)(recoveredValue7);
                     recoveredValue8 = recoveredValue194;
                     recoveredValue9 = recoveredValue195;
                     continue looprecoveredValue10;
                     }
                  }
               } else {
                  switch (recoveredValue8) {
                     case 1: {
                     java.util.ArrayList recoveredValue196 = (java.util.ArrayList)(recoveredValue2);
                     looprecoveredValue197: while (true) {
                        if (0 != 0) {
                           java.util.ArrayList recoveredValue198 = (java.util.ArrayList)(recoveredValue196);
                           recoveredValue196 = recoveredValue198;
                           continue looprecoveredValue197;
                        } else {
                           int recoveredValue199 = ((java.util.ArrayList)(recoveredValue196)).size();
                           if (recoveredValue199 != 1) {
                              int recoveredValue200 = ((java.util.ArrayList)(recoveredValue2)).size();
                              java.awt.Point[] recoveredValue201 = new java.awt.Point[recoveredValue200];
                              java.lang.Object[] recoveredValue202 = ((java.util.ArrayList)(recoveredValue2)).toArray((java.lang.Object[])(recoveredValue201));
                              java.awt.Point[] recoveredValue203 = (java.awt.Point[])((java.lang.Object)(recoveredValue202));
                              java.awt.Point[] recoveredValue204 = (java.awt.Point[])((java.lang.Object)(recoveredValue203));
                              ((com.spire.presentation.packages.sprcyfa)(this)).spr_u2553__u2021__uFEFF__u2014_((java.awt.Point[])(recoveredValue204));
                              ((java.util.ArrayList)(recoveredValue2)).clear();
                              switch (recoveredValue60) {
                                 case 0: {
                                 com.spire.presentation.packages.sprcyfa recoveredValue205 = (com.spire.presentation.packages.sprcyfa)(this);
                                 looprecoveredValue206: while (true) {
                                    if (0 != 0) {
                                       com.spire.presentation.packages.sprcyfa recoveredValue207 = (com.spire.presentation.packages.sprcyfa)(recoveredValue205);
                                       recoveredValue205 = recoveredValue207;
                                       continue looprecoveredValue206;
                                    } else {
                                       float recoveredValue208 = recoveredValue58[0];
                                       int recoveredValue209 = java.lang.Math.round((float)(recoveredValue208));
                                       float recoveredValue210 = recoveredValue58[1];
                                       int recoveredValue211 = java.lang.Math.round((float)(recoveredValue210));
                                       ((com.spire.presentation.packages.sprcyfa)(recoveredValue205)).spr_u251B__u2021__uFEFF__u2014_((int)(recoveredValue209), (int)(recoveredValue211));
                                       int recoveredValue212 = recoveredValue60;
                                       ((java.awt.geom.PathIterator)(recoveredValue7)).next();
                                       int recoveredValue213 = (int)(recoveredValue212);
                                       java.awt.geom.PathIterator recoveredValue214 = (java.awt.geom.PathIterator)(recoveredValue7);
                                       recoveredValue8 = recoveredValue213;
                                       recoveredValue9 = recoveredValue214;
                                       continue looprecoveredValue10;
                                    }
                                 }
                                 }
                                 case 1: {
                                 java.awt.Point recoveredValue220 = new java.awt.Point((int)((java.lang.Math.round((float)((recoveredValue58[0]))))), (int)((java.lang.Math.round((float)((recoveredValue58[1]))))));
                                 boolean recoveredValue221 = ((java.util.ArrayList)(recoveredValue2)).add((java.lang.Object)(recoveredValue220));
                                 int recoveredValue222 = recoveredValue60;
                                 ((java.awt.geom.PathIterator)(recoveredValue7)).next();
                                 int recoveredValue223 = (int)(recoveredValue222);
                                 java.awt.geom.PathIterator recoveredValue224 = (java.awt.geom.PathIterator)(recoveredValue7);
                                 recoveredValue8 = recoveredValue223;
                                 recoveredValue9 = recoveredValue224;
                                 continue looprecoveredValue10;
                                 }
                                 case 2: {
                                 java.awt.Point recoveredValue230 = new java.awt.Point((int)((java.lang.Math.round((float)((recoveredValue58[0]))))), (int)((java.lang.Math.round((float)((recoveredValue58[1]))))));
                                 boolean recoveredValue231 = ((java.util.ArrayList)(recoveredValue2)).add((java.lang.Object)(recoveredValue230));
                                 java.awt.Point recoveredValue237 = new java.awt.Point((int)((java.lang.Math.round((float)((recoveredValue58[2]))))), (int)((java.lang.Math.round((float)((recoveredValue58[3]))))));
                                 boolean recoveredValue238 = ((java.util.ArrayList)(recoveredValue2)).add((java.lang.Object)(recoveredValue237));
                                 int recoveredValue239 = recoveredValue60;
                                 ((java.awt.geom.PathIterator)(recoveredValue7)).next();
                                 int recoveredValue240 = (int)(recoveredValue239);
                                 java.awt.geom.PathIterator recoveredValue241 = (java.awt.geom.PathIterator)(recoveredValue7);
                                 recoveredValue8 = recoveredValue240;
                                 recoveredValue9 = recoveredValue241;
                                 continue looprecoveredValue10;
                                 }
                                 case 3: {
                                 java.awt.Point recoveredValue247 = new java.awt.Point((int)((java.lang.Math.round((float)((recoveredValue58[0]))))), (int)((java.lang.Math.round((float)((recoveredValue58[1]))))));
                                 boolean recoveredValue248 = ((java.util.ArrayList)(recoveredValue2)).add((java.lang.Object)(recoveredValue247));
                                 java.awt.Point recoveredValue254 = new java.awt.Point((int)((java.lang.Math.round((float)((recoveredValue58[2]))))), (int)((java.lang.Math.round((float)((recoveredValue58[3]))))));
                                 boolean recoveredValue255 = ((java.util.ArrayList)(recoveredValue2)).add((java.lang.Object)(recoveredValue254));
                                 java.awt.Point recoveredValue261 = new java.awt.Point((int)((java.lang.Math.round((float)((recoveredValue58[4]))))), (int)((java.lang.Math.round((float)((recoveredValue58[5]))))));
                                 boolean recoveredValue262 = ((java.util.ArrayList)(recoveredValue2)).add((java.lang.Object)(recoveredValue261));
                                 int recoveredValue263 = recoveredValue60;
                                 ((java.awt.geom.PathIterator)(recoveredValue7)).next();
                                 int recoveredValue264 = (int)(recoveredValue263);
                                 java.awt.geom.PathIterator recoveredValue265 = (java.awt.geom.PathIterator)(recoveredValue7);
                                 recoveredValue8 = recoveredValue264;
                                 recoveredValue9 = recoveredValue265;
                                 continue looprecoveredValue10;
                                 }
                                 case 4: {
                                 ((com.spire.presentation.packages.sprcyfa)(this)).spr_u2512__u2515_();
                                 int recoveredValue266 = recoveredValue60;
                                 ((java.awt.geom.PathIterator)(recoveredValue7)).next();
                                 int recoveredValue267 = (int)(recoveredValue266);
                                 java.awt.geom.PathIterator recoveredValue268 = (java.awt.geom.PathIterator)(recoveredValue7);
                                 recoveredValue8 = recoveredValue267;
                                 recoveredValue9 = recoveredValue268;
                                 continue looprecoveredValue10;
                                 }
                                 default: {
                                 int recoveredValue269 = recoveredValue60;
                                 ((java.awt.geom.PathIterator)(recoveredValue7)).next();
                                 int recoveredValue270 = (int)(recoveredValue269);
                                 java.awt.geom.PathIterator recoveredValue271 = (java.awt.geom.PathIterator)(recoveredValue7);
                                 recoveredValue8 = recoveredValue270;
                                 recoveredValue9 = recoveredValue271;
                                 continue looprecoveredValue10;
                                 }
                              }
                           } else {
                              java.lang.Object recoveredValue272 = ((java.util.ArrayList)(recoveredValue2)).get((int)(0));
                              java.awt.Point recoveredValue273 = (java.awt.Point)((java.lang.Object)(recoveredValue272));
                              java.awt.Point recoveredValue274 = recoveredValue273;
                              int recoveredValue275 = ((java.awt.Point)(recoveredValue274)).x;
                              int recoveredValue276 = ((java.awt.Point)(recoveredValue274)).y;
                              ((com.spire.presentation.packages.sprcyfa)(this)).spr_u244A__u2021__uFEFF__u2014_((int)(recoveredValue275), (int)(recoveredValue276));
                              ((java.util.ArrayList)(recoveredValue2)).clear();
                              switch (recoveredValue60) {
                                 case 0: {
                                 com.spire.presentation.packages.sprcyfa recoveredValue277 = (com.spire.presentation.packages.sprcyfa)(this);
                                 looprecoveredValue278: while (true) {
                                    if (0 != 0) {
                                       com.spire.presentation.packages.sprcyfa recoveredValue279 = (com.spire.presentation.packages.sprcyfa)(recoveredValue277);
                                       recoveredValue277 = recoveredValue279;
                                       continue looprecoveredValue278;
                                    } else {
                                       float recoveredValue280 = recoveredValue58[0];
                                       int recoveredValue281 = java.lang.Math.round((float)(recoveredValue280));
                                       float recoveredValue282 = recoveredValue58[1];
                                       int recoveredValue283 = java.lang.Math.round((float)(recoveredValue282));
                                       ((com.spire.presentation.packages.sprcyfa)(recoveredValue277)).spr_u251B__u2021__uFEFF__u2014_((int)(recoveredValue281), (int)(recoveredValue283));
                                       int recoveredValue284 = recoveredValue60;
                                       ((java.awt.geom.PathIterator)(recoveredValue7)).next();
                                       int recoveredValue285 = (int)(recoveredValue284);
                                       java.awt.geom.PathIterator recoveredValue286 = (java.awt.geom.PathIterator)(recoveredValue7);
                                       recoveredValue8 = recoveredValue285;
                                       recoveredValue9 = recoveredValue286;
                                       continue looprecoveredValue10;
                                    }
                                 }
                                 }
                                 case 1: {
                                 java.awt.Point recoveredValue292 = new java.awt.Point((int)((java.lang.Math.round((float)((recoveredValue58[0]))))), (int)((java.lang.Math.round((float)((recoveredValue58[1]))))));
                                 boolean recoveredValue293 = ((java.util.ArrayList)(recoveredValue2)).add((java.lang.Object)(recoveredValue292));
                                 int recoveredValue294 = recoveredValue60;
                                 ((java.awt.geom.PathIterator)(recoveredValue7)).next();
                                 int recoveredValue295 = (int)(recoveredValue294);
                                 java.awt.geom.PathIterator recoveredValue296 = (java.awt.geom.PathIterator)(recoveredValue7);
                                 recoveredValue8 = recoveredValue295;
                                 recoveredValue9 = recoveredValue296;
                                 continue looprecoveredValue10;
                                 }
                                 case 2: {
                                 java.awt.Point recoveredValue302 = new java.awt.Point((int)((java.lang.Math.round((float)((recoveredValue58[0]))))), (int)((java.lang.Math.round((float)((recoveredValue58[1]))))));
                                 boolean recoveredValue303 = ((java.util.ArrayList)(recoveredValue2)).add((java.lang.Object)(recoveredValue302));
                                 java.awt.Point recoveredValue309 = new java.awt.Point((int)((java.lang.Math.round((float)((recoveredValue58[2]))))), (int)((java.lang.Math.round((float)((recoveredValue58[3]))))));
                                 boolean recoveredValue310 = ((java.util.ArrayList)(recoveredValue2)).add((java.lang.Object)(recoveredValue309));
                                 int recoveredValue311 = recoveredValue60;
                                 ((java.awt.geom.PathIterator)(recoveredValue7)).next();
                                 int recoveredValue312 = (int)(recoveredValue311);
                                 java.awt.geom.PathIterator recoveredValue313 = (java.awt.geom.PathIterator)(recoveredValue7);
                                 recoveredValue8 = recoveredValue312;
                                 recoveredValue9 = recoveredValue313;
                                 continue looprecoveredValue10;
                                 }
                                 case 3: {
                                 java.awt.Point recoveredValue319 = new java.awt.Point((int)((java.lang.Math.round((float)((recoveredValue58[0]))))), (int)((java.lang.Math.round((float)((recoveredValue58[1]))))));
                                 boolean recoveredValue320 = ((java.util.ArrayList)(recoveredValue2)).add((java.lang.Object)(recoveredValue319));
                                 java.awt.Point recoveredValue326 = new java.awt.Point((int)((java.lang.Math.round((float)((recoveredValue58[2]))))), (int)((java.lang.Math.round((float)((recoveredValue58[3]))))));
                                 boolean recoveredValue327 = ((java.util.ArrayList)(recoveredValue2)).add((java.lang.Object)(recoveredValue326));
                                 java.awt.Point recoveredValue333 = new java.awt.Point((int)((java.lang.Math.round((float)((recoveredValue58[4]))))), (int)((java.lang.Math.round((float)((recoveredValue58[5]))))));
                                 boolean recoveredValue334 = ((java.util.ArrayList)(recoveredValue2)).add((java.lang.Object)(recoveredValue333));
                                 int recoveredValue335 = recoveredValue60;
                                 ((java.awt.geom.PathIterator)(recoveredValue7)).next();
                                 int recoveredValue336 = (int)(recoveredValue335);
                                 java.awt.geom.PathIterator recoveredValue337 = (java.awt.geom.PathIterator)(recoveredValue7);
                                 recoveredValue8 = recoveredValue336;
                                 recoveredValue9 = recoveredValue337;
                                 continue looprecoveredValue10;
                                 }
                                 case 4: {
                                 ((com.spire.presentation.packages.sprcyfa)(this)).spr_u2512__u2515_();
                                 int recoveredValue338 = recoveredValue60;
                                 ((java.awt.geom.PathIterator)(recoveredValue7)).next();
                                 int recoveredValue339 = (int)(recoveredValue338);
                                 java.awt.geom.PathIterator recoveredValue340 = (java.awt.geom.PathIterator)(recoveredValue7);
                                 recoveredValue8 = recoveredValue339;
                                 recoveredValue9 = recoveredValue340;
                                 continue looprecoveredValue10;
                                 }
                                 default: {
                                 int recoveredValue341 = recoveredValue60;
                                 ((java.awt.geom.PathIterator)(recoveredValue7)).next();
                                 int recoveredValue342 = (int)(recoveredValue341);
                                 java.awt.geom.PathIterator recoveredValue343 = (java.awt.geom.PathIterator)(recoveredValue7);
                                 recoveredValue8 = recoveredValue342;
                                 recoveredValue9 = recoveredValue343;
                                 continue looprecoveredValue10;
                                 }
                              }
                           }
                        }
                     }
                     }
                     case 2: {
                     int recoveredValue344 = ((java.util.ArrayList)(recoveredValue2)).size();
                     java.awt.Point[] recoveredValue345 = new java.awt.Point[recoveredValue344];
                     java.lang.Object[] recoveredValue346 = ((java.util.ArrayList)(recoveredValue2)).toArray((java.lang.Object[])(recoveredValue345));
                     java.awt.Point[] recoveredValue347 = (java.awt.Point[])((java.lang.Object)(recoveredValue346));
                     java.awt.Point[] recoveredValue348 = (java.awt.Point[])((java.lang.Object)(recoveredValue347));
                     ((com.spire.presentation.packages.sprcyfa)(this)).spr_u2103__u2021__uFEFF__u2014_((java.awt.Point[])(recoveredValue348));
                     ((java.util.ArrayList)(recoveredValue2)).clear();
                     switch (recoveredValue60) {
                        case 0: {
                        com.spire.presentation.packages.sprcyfa recoveredValue349 = (com.spire.presentation.packages.sprcyfa)(this);
                        looprecoveredValue350: while (true) {
                           if (0 != 0) {
                              com.spire.presentation.packages.sprcyfa recoveredValue351 = (com.spire.presentation.packages.sprcyfa)(recoveredValue349);
                              recoveredValue349 = recoveredValue351;
                              continue looprecoveredValue350;
                           } else {
                              float recoveredValue352 = recoveredValue58[0];
                              int recoveredValue353 = java.lang.Math.round((float)(recoveredValue352));
                              float recoveredValue354 = recoveredValue58[1];
                              int recoveredValue355 = java.lang.Math.round((float)(recoveredValue354));
                              ((com.spire.presentation.packages.sprcyfa)(recoveredValue349)).spr_u251B__u2021__uFEFF__u2014_((int)(recoveredValue353), (int)(recoveredValue355));
                              int recoveredValue356 = recoveredValue60;
                              ((java.awt.geom.PathIterator)(recoveredValue7)).next();
                              int recoveredValue357 = (int)(recoveredValue356);
                              java.awt.geom.PathIterator recoveredValue358 = (java.awt.geom.PathIterator)(recoveredValue7);
                              recoveredValue8 = recoveredValue357;
                              recoveredValue9 = recoveredValue358;
                              continue looprecoveredValue10;
                           }
                        }
                        }
                        case 1: {
                        java.awt.Point recoveredValue364 = new java.awt.Point((int)((java.lang.Math.round((float)((recoveredValue58[0]))))), (int)((java.lang.Math.round((float)((recoveredValue58[1]))))));
                        boolean recoveredValue365 = ((java.util.ArrayList)(recoveredValue2)).add((java.lang.Object)(recoveredValue364));
                        int recoveredValue366 = recoveredValue60;
                        ((java.awt.geom.PathIterator)(recoveredValue7)).next();
                        int recoveredValue367 = (int)(recoveredValue366);
                        java.awt.geom.PathIterator recoveredValue368 = (java.awt.geom.PathIterator)(recoveredValue7);
                        recoveredValue8 = recoveredValue367;
                        recoveredValue9 = recoveredValue368;
                        continue looprecoveredValue10;
                        }
                        case 2: {
                        java.awt.Point recoveredValue374 = new java.awt.Point((int)((java.lang.Math.round((float)((recoveredValue58[0]))))), (int)((java.lang.Math.round((float)((recoveredValue58[1]))))));
                        boolean recoveredValue375 = ((java.util.ArrayList)(recoveredValue2)).add((java.lang.Object)(recoveredValue374));
                        java.awt.Point recoveredValue381 = new java.awt.Point((int)((java.lang.Math.round((float)((recoveredValue58[2]))))), (int)((java.lang.Math.round((float)((recoveredValue58[3]))))));
                        boolean recoveredValue382 = ((java.util.ArrayList)(recoveredValue2)).add((java.lang.Object)(recoveredValue381));
                        int recoveredValue383 = recoveredValue60;
                        ((java.awt.geom.PathIterator)(recoveredValue7)).next();
                        int recoveredValue384 = (int)(recoveredValue383);
                        java.awt.geom.PathIterator recoveredValue385 = (java.awt.geom.PathIterator)(recoveredValue7);
                        recoveredValue8 = recoveredValue384;
                        recoveredValue9 = recoveredValue385;
                        continue looprecoveredValue10;
                        }
                        case 3: {
                        java.awt.Point recoveredValue391 = new java.awt.Point((int)((java.lang.Math.round((float)((recoveredValue58[0]))))), (int)((java.lang.Math.round((float)((recoveredValue58[1]))))));
                        boolean recoveredValue392 = ((java.util.ArrayList)(recoveredValue2)).add((java.lang.Object)(recoveredValue391));
                        java.awt.Point recoveredValue398 = new java.awt.Point((int)((java.lang.Math.round((float)((recoveredValue58[2]))))), (int)((java.lang.Math.round((float)((recoveredValue58[3]))))));
                        boolean recoveredValue399 = ((java.util.ArrayList)(recoveredValue2)).add((java.lang.Object)(recoveredValue398));
                        java.awt.Point recoveredValue405 = new java.awt.Point((int)((java.lang.Math.round((float)((recoveredValue58[4]))))), (int)((java.lang.Math.round((float)((recoveredValue58[5]))))));
                        boolean recoveredValue406 = ((java.util.ArrayList)(recoveredValue2)).add((java.lang.Object)(recoveredValue405));
                        int recoveredValue407 = recoveredValue60;
                        ((java.awt.geom.PathIterator)(recoveredValue7)).next();
                        int recoveredValue408 = (int)(recoveredValue407);
                        java.awt.geom.PathIterator recoveredValue409 = (java.awt.geom.PathIterator)(recoveredValue7);
                        recoveredValue8 = recoveredValue408;
                        recoveredValue9 = recoveredValue409;
                        continue looprecoveredValue10;
                        }
                        case 4: {
                        ((com.spire.presentation.packages.sprcyfa)(this)).spr_u2512__u2515_();
                        int recoveredValue410 = recoveredValue60;
                        ((java.awt.geom.PathIterator)(recoveredValue7)).next();
                        int recoveredValue411 = (int)(recoveredValue410);
                        java.awt.geom.PathIterator recoveredValue412 = (java.awt.geom.PathIterator)(recoveredValue7);
                        recoveredValue8 = recoveredValue411;
                        recoveredValue9 = recoveredValue412;
                        continue looprecoveredValue10;
                        }
                        default: {
                        int recoveredValue413 = recoveredValue60;
                        ((java.awt.geom.PathIterator)(recoveredValue7)).next();
                        int recoveredValue414 = (int)(recoveredValue413);
                        java.awt.geom.PathIterator recoveredValue415 = (java.awt.geom.PathIterator)(recoveredValue7);
                        recoveredValue8 = recoveredValue414;
                        recoveredValue9 = recoveredValue415;
                        continue looprecoveredValue10;
                        }
                     }
                     }
                     case 3: {
                     int recoveredValue416 = ((java.util.ArrayList)(recoveredValue2)).size();
                     java.awt.Point[] recoveredValue417 = new java.awt.Point[recoveredValue416];
                     java.lang.Object[] recoveredValue418 = ((java.util.ArrayList)(recoveredValue2)).toArray((java.lang.Object[])(recoveredValue417));
                     java.awt.Point[] recoveredValue419 = (java.awt.Point[])((java.lang.Object)(recoveredValue418));
                     java.awt.Point[] recoveredValue420 = (java.awt.Point[])((java.lang.Object)(recoveredValue419));
                     ((com.spire.presentation.packages.sprcyfa)(this)).spr_u25D0__u2021__uFEFF__u2014_((java.awt.Point[])(recoveredValue420));
                     ((java.util.ArrayList)(recoveredValue2)).clear();
                     switch (recoveredValue60) {
                        case 0: {
                        com.spire.presentation.packages.sprcyfa recoveredValue421 = (com.spire.presentation.packages.sprcyfa)(this);
                        looprecoveredValue422: while (true) {
                           if (0 != 0) {
                              com.spire.presentation.packages.sprcyfa recoveredValue423 = (com.spire.presentation.packages.sprcyfa)(recoveredValue421);
                              recoveredValue421 = recoveredValue423;
                              continue looprecoveredValue422;
                           } else {
                              float recoveredValue424 = recoveredValue58[0];
                              int recoveredValue425 = java.lang.Math.round((float)(recoveredValue424));
                              float recoveredValue426 = recoveredValue58[1];
                              int recoveredValue427 = java.lang.Math.round((float)(recoveredValue426));
                              ((com.spire.presentation.packages.sprcyfa)(recoveredValue421)).spr_u251B__u2021__uFEFF__u2014_((int)(recoveredValue425), (int)(recoveredValue427));
                              int recoveredValue428 = recoveredValue60;
                              ((java.awt.geom.PathIterator)(recoveredValue7)).next();
                              int recoveredValue429 = (int)(recoveredValue428);
                              java.awt.geom.PathIterator recoveredValue430 = (java.awt.geom.PathIterator)(recoveredValue7);
                              recoveredValue8 = recoveredValue429;
                              recoveredValue9 = recoveredValue430;
                              continue looprecoveredValue10;
                           }
                        }
                        }
                        case 1: {
                        java.awt.Point recoveredValue436 = new java.awt.Point((int)((java.lang.Math.round((float)((recoveredValue58[0]))))), (int)((java.lang.Math.round((float)((recoveredValue58[1]))))));
                        boolean recoveredValue437 = ((java.util.ArrayList)(recoveredValue2)).add((java.lang.Object)(recoveredValue436));
                        int recoveredValue438 = recoveredValue60;
                        ((java.awt.geom.PathIterator)(recoveredValue7)).next();
                        int recoveredValue439 = (int)(recoveredValue438);
                        java.awt.geom.PathIterator recoveredValue440 = (java.awt.geom.PathIterator)(recoveredValue7);
                        recoveredValue8 = recoveredValue439;
                        recoveredValue9 = recoveredValue440;
                        continue looprecoveredValue10;
                        }
                        case 2: {
                        java.awt.Point recoveredValue446 = new java.awt.Point((int)((java.lang.Math.round((float)((recoveredValue58[0]))))), (int)((java.lang.Math.round((float)((recoveredValue58[1]))))));
                        boolean recoveredValue447 = ((java.util.ArrayList)(recoveredValue2)).add((java.lang.Object)(recoveredValue446));
                        java.awt.Point recoveredValue453 = new java.awt.Point((int)((java.lang.Math.round((float)((recoveredValue58[2]))))), (int)((java.lang.Math.round((float)((recoveredValue58[3]))))));
                        boolean recoveredValue454 = ((java.util.ArrayList)(recoveredValue2)).add((java.lang.Object)(recoveredValue453));
                        int recoveredValue455 = recoveredValue60;
                        ((java.awt.geom.PathIterator)(recoveredValue7)).next();
                        int recoveredValue456 = (int)(recoveredValue455);
                        java.awt.geom.PathIterator recoveredValue457 = (java.awt.geom.PathIterator)(recoveredValue7);
                        recoveredValue8 = recoveredValue456;
                        recoveredValue9 = recoveredValue457;
                        continue looprecoveredValue10;
                        }
                        case 3: {
                        java.awt.Point recoveredValue463 = new java.awt.Point((int)((java.lang.Math.round((float)((recoveredValue58[0]))))), (int)((java.lang.Math.round((float)((recoveredValue58[1]))))));
                        boolean recoveredValue464 = ((java.util.ArrayList)(recoveredValue2)).add((java.lang.Object)(recoveredValue463));
                        java.awt.Point recoveredValue470 = new java.awt.Point((int)((java.lang.Math.round((float)((recoveredValue58[2]))))), (int)((java.lang.Math.round((float)((recoveredValue58[3]))))));
                        boolean recoveredValue471 = ((java.util.ArrayList)(recoveredValue2)).add((java.lang.Object)(recoveredValue470));
                        java.awt.Point recoveredValue477 = new java.awt.Point((int)((java.lang.Math.round((float)((recoveredValue58[4]))))), (int)((java.lang.Math.round((float)((recoveredValue58[5]))))));
                        boolean recoveredValue478 = ((java.util.ArrayList)(recoveredValue2)).add((java.lang.Object)(recoveredValue477));
                        int recoveredValue479 = recoveredValue60;
                        ((java.awt.geom.PathIterator)(recoveredValue7)).next();
                        int recoveredValue480 = (int)(recoveredValue479);
                        java.awt.geom.PathIterator recoveredValue481 = (java.awt.geom.PathIterator)(recoveredValue7);
                        recoveredValue8 = recoveredValue480;
                        recoveredValue9 = recoveredValue481;
                        continue looprecoveredValue10;
                        }
                        case 4: {
                        ((com.spire.presentation.packages.sprcyfa)(this)).spr_u2512__u2515_();
                        int recoveredValue482 = recoveredValue60;
                        ((java.awt.geom.PathIterator)(recoveredValue7)).next();
                        int recoveredValue483 = (int)(recoveredValue482);
                        java.awt.geom.PathIterator recoveredValue484 = (java.awt.geom.PathIterator)(recoveredValue7);
                        recoveredValue8 = recoveredValue483;
                        recoveredValue9 = recoveredValue484;
                        continue looprecoveredValue10;
                        }
                        default: {
                        int recoveredValue485 = recoveredValue60;
                        ((java.awt.geom.PathIterator)(recoveredValue7)).next();
                        int recoveredValue486 = (int)(recoveredValue485);
                        java.awt.geom.PathIterator recoveredValue487 = (java.awt.geom.PathIterator)(recoveredValue7);
                        recoveredValue8 = recoveredValue486;
                        recoveredValue9 = recoveredValue487;
                        continue looprecoveredValue10;
                        }
                     }
                     }
                     default: {
                     ((java.util.ArrayList)(recoveredValue2)).clear();
                     switch (recoveredValue60) {
                        case 0: {
                        com.spire.presentation.packages.sprcyfa recoveredValue488 = (com.spire.presentation.packages.sprcyfa)(this);
                        looprecoveredValue489: while (true) {
                           if (0 != 0) {
                              com.spire.presentation.packages.sprcyfa recoveredValue490 = (com.spire.presentation.packages.sprcyfa)(recoveredValue488);
                              recoveredValue488 = recoveredValue490;
                              continue looprecoveredValue489;
                           } else {
                              float recoveredValue491 = recoveredValue58[0];
                              int recoveredValue492 = java.lang.Math.round((float)(recoveredValue491));
                              float recoveredValue493 = recoveredValue58[1];
                              int recoveredValue494 = java.lang.Math.round((float)(recoveredValue493));
                              ((com.spire.presentation.packages.sprcyfa)(recoveredValue488)).spr_u251B__u2021__uFEFF__u2014_((int)(recoveredValue492), (int)(recoveredValue494));
                              int recoveredValue495 = recoveredValue60;
                              ((java.awt.geom.PathIterator)(recoveredValue7)).next();
                              int recoveredValue496 = (int)(recoveredValue495);
                              java.awt.geom.PathIterator recoveredValue497 = (java.awt.geom.PathIterator)(recoveredValue7);
                              recoveredValue8 = recoveredValue496;
                              recoveredValue9 = recoveredValue497;
                              continue looprecoveredValue10;
                           }
                        }
                        }
                        case 1: {
                        java.awt.Point recoveredValue503 = new java.awt.Point((int)((java.lang.Math.round((float)((recoveredValue58[0]))))), (int)((java.lang.Math.round((float)((recoveredValue58[1]))))));
                        boolean recoveredValue504 = ((java.util.ArrayList)(recoveredValue2)).add((java.lang.Object)(recoveredValue503));
                        int recoveredValue505 = recoveredValue60;
                        ((java.awt.geom.PathIterator)(recoveredValue7)).next();
                        int recoveredValue506 = (int)(recoveredValue505);
                        java.awt.geom.PathIterator recoveredValue507 = (java.awt.geom.PathIterator)(recoveredValue7);
                        recoveredValue8 = recoveredValue506;
                        recoveredValue9 = recoveredValue507;
                        continue looprecoveredValue10;
                        }
                        case 2: {
                        java.awt.Point recoveredValue513 = new java.awt.Point((int)((java.lang.Math.round((float)((recoveredValue58[0]))))), (int)((java.lang.Math.round((float)((recoveredValue58[1]))))));
                        boolean recoveredValue514 = ((java.util.ArrayList)(recoveredValue2)).add((java.lang.Object)(recoveredValue513));
                        java.awt.Point recoveredValue520 = new java.awt.Point((int)((java.lang.Math.round((float)((recoveredValue58[2]))))), (int)((java.lang.Math.round((float)((recoveredValue58[3]))))));
                        boolean recoveredValue521 = ((java.util.ArrayList)(recoveredValue2)).add((java.lang.Object)(recoveredValue520));
                        int recoveredValue522 = recoveredValue60;
                        ((java.awt.geom.PathIterator)(recoveredValue7)).next();
                        int recoveredValue523 = (int)(recoveredValue522);
                        java.awt.geom.PathIterator recoveredValue524 = (java.awt.geom.PathIterator)(recoveredValue7);
                        recoveredValue8 = recoveredValue523;
                        recoveredValue9 = recoveredValue524;
                        continue looprecoveredValue10;
                        }
                        case 3: {
                        java.awt.Point recoveredValue530 = new java.awt.Point((int)((java.lang.Math.round((float)((recoveredValue58[0]))))), (int)((java.lang.Math.round((float)((recoveredValue58[1]))))));
                        boolean recoveredValue531 = ((java.util.ArrayList)(recoveredValue2)).add((java.lang.Object)(recoveredValue530));
                        java.awt.Point recoveredValue537 = new java.awt.Point((int)((java.lang.Math.round((float)((recoveredValue58[2]))))), (int)((java.lang.Math.round((float)((recoveredValue58[3]))))));
                        boolean recoveredValue538 = ((java.util.ArrayList)(recoveredValue2)).add((java.lang.Object)(recoveredValue537));
                        java.awt.Point recoveredValue544 = new java.awt.Point((int)((java.lang.Math.round((float)((recoveredValue58[4]))))), (int)((java.lang.Math.round((float)((recoveredValue58[5]))))));
                        boolean recoveredValue545 = ((java.util.ArrayList)(recoveredValue2)).add((java.lang.Object)(recoveredValue544));
                        int recoveredValue546 = recoveredValue60;
                        ((java.awt.geom.PathIterator)(recoveredValue7)).next();
                        int recoveredValue547 = (int)(recoveredValue546);
                        java.awt.geom.PathIterator recoveredValue548 = (java.awt.geom.PathIterator)(recoveredValue7);
                        recoveredValue8 = recoveredValue547;
                        recoveredValue9 = recoveredValue548;
                        continue looprecoveredValue10;
                        }
                        case 4: {
                        ((com.spire.presentation.packages.sprcyfa)(this)).spr_u2512__u2515_();
                        int recoveredValue549 = recoveredValue60;
                        ((java.awt.geom.PathIterator)(recoveredValue7)).next();
                        int recoveredValue550 = (int)(recoveredValue549);
                        java.awt.geom.PathIterator recoveredValue551 = (java.awt.geom.PathIterator)(recoveredValue7);
                        recoveredValue8 = recoveredValue550;
                        recoveredValue9 = recoveredValue551;
                        continue looprecoveredValue10;
                        }
                        default: {
                        int recoveredValue552 = recoveredValue60;
                        ((java.awt.geom.PathIterator)(recoveredValue7)).next();
                        int recoveredValue553 = (int)(recoveredValue552);
                        java.awt.geom.PathIterator recoveredValue554 = (java.awt.geom.PathIterator)(recoveredValue7);
                        recoveredValue8 = recoveredValue553;
                        recoveredValue9 = recoveredValue554;
                        continue looprecoveredValue10;
                        }
                     }
                     }
                  }
               }
            }
         }
      }
   }

   @Override
   public void spr_u2529__u2020__uFEFF__u2014_/* $VF was: spr┩†﻿— */(AffineTransform affinetransform) {
      if (affinetransform == null) {
         affinetransform = new AffineTransform();
      }

      this.spr_u2506__u2046__uFEFF__u2014_/* $VF was: spr┆⁆﻿— */(new sprxwfa(affinetransform));
   }

   public com.spire.presentation.packages.spriega spr_u251A__u222D_() {
      java.util.ArrayList recoveredValue0 = ((com.spire.presentation.packages.sprcyfa)(this)).spr_u201D_;
      java.lang.Object recoveredValue1 = ((java.util.ArrayList)(recoveredValue0)).get((int)(0));
      com.spire.presentation.packages.sprrcga recoveredValue2 = (com.spire.presentation.packages.sprrcga)(recoveredValue1);
      java.util.ArrayList recoveredValue3 = ((com.spire.presentation.packages.sprutfa)(this)).spr_u2019_;
      int recoveredValue4 = ((java.util.ArrayList)(recoveredValue3)).size();
      int recoveredValue5 = (recoveredValue4 + 1);
      short recoveredValue6 = (short)(recoveredValue5);
      ((com.spire.presentation.packages.sprrcga)(recoveredValue2)).spr_u253B_ = recoveredValue6;
      com.spire.presentation.packages.spriega recoveredValue15 = new com.spire.presentation.packages.spriega((com.spire.presentation.packages.spridga[])(((com.spire.presentation.packages.spridga[])(((com.spire.presentation.packages.spridga[])((((java.util.ArrayList)((((com.spire.presentation.packages.sprcyfa)(this)).spr_u201D_))).toArray((java.lang.Object[])((new com.spire.presentation.packages.spridga[(((java.util.ArrayList)((((com.spire.presentation.packages.sprcyfa)(this)).spr_u201D_))).size())]))))))))));
      return (com.spire.presentation.packages.spriega)(recoveredValue15);
   }

   @Override
   public void spr_u2527__u2021__uFEFF__u2014_/* $VF was: spr┧‡﻿— */(int i, int j) {
      this.spr_u2506__u2046__uFEFF__u2014_/* $VF was: spr┆⁆﻿— */(new sprnega());
   }

   @Override
   public void spr_u2243__u00AC_/* $VF was: spr≃¬ */() {
      this.spr_u2506__u2046__uFEFF__u2014_/* $VF was: spr┆⁆﻿— */(new sprvgga(this.spr_u2031_));
   }

   @Override
   public boolean spr_u322D__u20DF__u2021__uFEFF__u2014_/* $VF was: spr㈭⃟‡﻿— */(int i) {
      return i == 0 || i == 1 || super.spr_u322D__u20DF__u2021__uFEFF__u2014_/* $VF was: spr㈭⃟‡﻿— */(i);
   }

   @Override
   public void spr_u2516__u2021__uFEFF__u2014_/* $VF was: spr┖‡﻿— */(Point[] apoint) {
      if (apoint.length != 0) {
         int i = apoint[0].x;
         int j = apoint[0].y;
         int k = i;
         int l = j;

         int i1;
         for (int j1 = i1 = 0; j1 < apoint.length; j1 = ++i1) {
            Point point = apoint[i1];
            if (i > point.x) {
               i = point.x;
               j1 = j;
            } else {
               if (k < point.x) {
                  k = point.x;
               }

               j1 = j;
            }

            if (j1 > point.y) {
               j = point.y;
            } else if (l < point.y) {
               l = point.y;
            }
         }

         if (-32768 <= i && k <= 32767 && -32768 <= j && l <= 32767) {
            this.spr_u2506__u2046__uFEFF__u2014_/* $VF was: spr┆⁆﻿— */(new sprwbga(apoint, new Rectangle(i, j, k - i, l - j)));
         } else {
            this.spr_u2506__u2046__uFEFF__u2014_/* $VF was: spr┆⁆﻿— */(new sprgyfa(apoint, new Rectangle(i, j, k - i, l - j)));
         }
      }
   }

   @Override
   public int spr_u258C__u2021__uFEFF__u2014_/* $VF was: spr▌‡﻿— */() {
      return this.spr_u201D_.size();
   }
   private void spr_u2506__u2046__uFEFF__u2014_(spridga item) {
      this.spr_u201D_.add(item);
   }
}
