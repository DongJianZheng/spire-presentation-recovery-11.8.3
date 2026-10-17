package com.spire.presentation.packages;

import java.awt.Paint;
import java.awt.PaintContext;
import java.awt.Rectangle;
import java.awt.RenderingHints;
import java.awt.TexturePaint;
import java.awt.geom.AffineTransform;
import java.awt.geom.Rectangle2D;
import java.awt.image.BufferedImage;
import java.awt.image.ColorModel;

public final class sprvdja extends spricja {
   private int spr_u00A9_;
   private sprrkja spr_u2019_;
   private int spr_u00B6_;
   public TexturePaint spr_u201C_;
   private sprgmja spr_u2018_;
   private int spr_u2020_;
   private int spr_u2026_;
   private int spr_u203C_;
   private int spr_u201D_;
   private final sprgeja spr_u2031_ ;

   public void spr_u2531__u232D__uFEFF__u2014_/* $VF was: spr┱⌭﻿— */(sprfrja sprfrja) {
      sprfrja.spr_u251D__u00A7_/* $VF was: spr┝§ */(this.spr_u203C_);
      sprfrja.spr_u251F__u00B6_/* $VF was: spr┟¶ */(this.spr_u2026_);
      sprfrja.spr_u2122__u00A7_/* $VF was: spr™§ */(this.spr_u00B6_);
      sprfrja.spr_u2544__u2519_/* $VF was: spr╄┙ */(this.spr_u2020_);
      sprfrja.spr_u253D__u250F_/* $VF was: spr┽┏ */(this.spr_u00A9_);
   }

   

   public void spr_u2023__u00A7_/* $VF was: spr‣§ */(float f, int i) {
      this.spr_u222C__u215C_/* $VF was: spr∬⅜ */();
      super.spr_u2583__u232D__uFEFF__u2014_/* $VF was: spr▃⌭﻿— */(f, i);
   }

   

   public static com.spire.presentation.packages.sprgmja spr_u3181__u232C__uFEFF__u2014_(com.spire.presentation.packages.sprgmja arg0, int arg1, com.spire.presentation.packages.sprgeja arg2) {
      java.lang.Object recoveredValue0 = null;
      java.lang.Object recoveredValue1 = null;
      float recoveredValue2 = ((com.spire.presentation.packages.sprgeja)(arg2)).spr_u222B__u00AC_();
      int recoveredValue3 = (int)(recoveredValue2);
      int recoveredValue4 = recoveredValue3;
      float recoveredValue5 = ((com.spire.presentation.packages.sprgeja)(arg2)).spr_u2525__uFEFF__u2014_();
      int recoveredValue6 = (int)(recoveredValue5);
      int recoveredValue7 = recoveredValue6;
      switch (arg1) {
         case 1: {
         java.lang.Object recoveredValue8 = (java.lang.Object)((java.lang.Object)(recoveredValue0));
         java.lang.Object recoveredValue9 = (java.lang.Object)((java.lang.Object)(recoveredValue1));
         int recoveredValue10 = (int)(recoveredValue4);
         int recoveredValue11 = (int)(recoveredValue7);
         int recoveredValue12 = (int)(recoveredValue4);
         looprecoveredValue13: while (true) {
            if (0 != 0) {
               java.lang.Object recoveredValue14 = (java.lang.Object)((java.lang.Object)(recoveredValue8));
               java.lang.Object recoveredValue15 = (java.lang.Object)((java.lang.Object)(recoveredValue9));
               int recoveredValue16 = (int)(recoveredValue10);
               int recoveredValue17 = (int)(recoveredValue11);
               int recoveredValue18 = (int)(recoveredValue12);
               recoveredValue8 = recoveredValue14;
               recoveredValue9 = recoveredValue15;
               recoveredValue10 = recoveredValue16;
               recoveredValue11 = recoveredValue17;
               recoveredValue12 = recoveredValue18;
               continue looprecoveredValue13;
            } else {
               if (recoveredValue12 == 1) {
                  com.spire.presentation.packages.sprvkja recoveredValue20 = new com.spire.presentation.packages.sprvkja((int)(recoveredValue10), (int)(recoveredValue11));
                  com.spire.presentation.packages.sprvkja recoveredValue21 = recoveredValue20;
                  com.spire.presentation.packages.sprfrja recoveredValue22 = com.spire.presentation.packages.sprfrja.spr_u222C__u2339__uFEFF__u2014_((com.spire.presentation.packages.sprgmja)(recoveredValue20));
                  com.spire.presentation.packages.sprfrja recoveredValue23 = recoveredValue22;
                  com.spire.presentation.packages.sprfqja recoveredValue25 = new com.spire.presentation.packages.sprfqja();
                  ((com.spire.presentation.packages.sprfrja)(recoveredValue23)).spr_u250C__u232E__uFEFF__u2014_((com.spire.presentation.packages.sprgmja)(arg0), (com.spire.presentation.packages.sprfqja)(recoveredValue25));
                  if (!(recoveredValue10 == 1)) {
                     com.spire.presentation.packages.sprktja recoveredValue26 = (com.spire.presentation.packages.sprktja)((java.lang.Object)(recoveredValue23));
                     com.spire.presentation.packages.sprfqja recoveredValue29 = new com.spire.presentation.packages.sprfqja((float)(-1.0F), (float)(0.0F), (float)(0.0F), (float)(1.0F), (float)(((float)(recoveredValue10))), (float)(0.0F));
                     ((com.spire.presentation.packages.sprktja)(recoveredValue26)).spr_u21A1__u2339__uFEFF__u2014_((com.spire.presentation.packages.sprgmja)(arg0), (com.spire.presentation.packages.sprfqja)(recoveredValue29), (boolean)(((1 & 1) != 0)));
                     return (com.spire.presentation.packages.sprgmja)(recoveredValue21);
                  }
                  return (com.spire.presentation.packages.sprgmja)(recoveredValue21);
               } else {
                  int recoveredValue30 = (recoveredValue10 * 2);
                  int recoveredValue31 = recoveredValue30;
                  com.spire.presentation.packages.sprvkja recoveredValue33 = new com.spire.presentation.packages.sprvkja((int)(recoveredValue31), (int)(recoveredValue11));
                  com.spire.presentation.packages.sprvkja recoveredValue34 = recoveredValue33;
                  com.spire.presentation.packages.sprfrja recoveredValue35 = com.spire.presentation.packages.sprfrja.spr_u222C__u2339__uFEFF__u2014_((com.spire.presentation.packages.sprgmja)(recoveredValue33));
                  com.spire.presentation.packages.sprfrja recoveredValue36 = recoveredValue35;
                  com.spire.presentation.packages.sprfqja recoveredValue38 = new com.spire.presentation.packages.sprfqja();
                  ((com.spire.presentation.packages.sprfrja)(recoveredValue36)).spr_u250C__u232E__uFEFF__u2014_((com.spire.presentation.packages.sprgmja)(arg0), (com.spire.presentation.packages.sprfqja)(recoveredValue38));
                  if (!(recoveredValue31 == 1)) {
                     com.spire.presentation.packages.sprktja recoveredValue39 = (com.spire.presentation.packages.sprktja)((java.lang.Object)(recoveredValue36));
                     com.spire.presentation.packages.sprfqja recoveredValue42 = new com.spire.presentation.packages.sprfqja((float)(-1.0F), (float)(0.0F), (float)(0.0F), (float)(1.0F), (float)(((float)(recoveredValue31))), (float)(0.0F));
                     ((com.spire.presentation.packages.sprktja)(recoveredValue39)).spr_u21A1__u2339__uFEFF__u2014_((com.spire.presentation.packages.sprgmja)(arg0), (com.spire.presentation.packages.sprfqja)(recoveredValue42), (boolean)(((1 & 1) != 0)));
                     return (com.spire.presentation.packages.sprgmja)(recoveredValue34);
                  }
                  return (com.spire.presentation.packages.sprgmja)(recoveredValue34);
               }
            }
         }
         }
         case 2: {
         if (recoveredValue7 == 1) {
            com.spire.presentation.packages.sprvkja recoveredValue44 = new com.spire.presentation.packages.sprvkja((int)(recoveredValue4), (int)(recoveredValue7));
            com.spire.presentation.packages.sprvkja recoveredValue45 = recoveredValue44;
            com.spire.presentation.packages.sprfrja recoveredValue46 = com.spire.presentation.packages.sprfrja.spr_u222C__u2339__uFEFF__u2014_((com.spire.presentation.packages.sprgmja)(recoveredValue44));
            com.spire.presentation.packages.sprfrja recoveredValue47 = recoveredValue46;
            com.spire.presentation.packages.sprfqja recoveredValue49 = new com.spire.presentation.packages.sprfqja();
            ((com.spire.presentation.packages.sprfrja)(recoveredValue47)).spr_u250C__u232E__uFEFF__u2014_((com.spire.presentation.packages.sprgmja)(arg0), (com.spire.presentation.packages.sprfqja)(recoveredValue49));
            if (!(recoveredValue7 == 1)) {
               com.spire.presentation.packages.sprktja recoveredValue50 = (com.spire.presentation.packages.sprktja)((java.lang.Object)(recoveredValue47));
               com.spire.presentation.packages.sprfqja recoveredValue53 = new com.spire.presentation.packages.sprfqja((float)(1.0F), (float)(0.0F), (float)(0.0F), (float)(-1.0F), (float)(0.0F), (float)(((float)(recoveredValue7))));
               ((com.spire.presentation.packages.sprktja)(recoveredValue50)).spr_u21A1__u2339__uFEFF__u2014_((com.spire.presentation.packages.sprgmja)(arg0), (com.spire.presentation.packages.sprfqja)(recoveredValue53), (boolean)(((1 & 1) != 0)));
               return (com.spire.presentation.packages.sprgmja)(recoveredValue45);
            }
            return (com.spire.presentation.packages.sprgmja)(recoveredValue45);
         } else {
            int recoveredValue54 = (recoveredValue7 * 2);
            int recoveredValue55 = recoveredValue54;
            com.spire.presentation.packages.sprvkja recoveredValue57 = new com.spire.presentation.packages.sprvkja((int)(recoveredValue4), (int)(recoveredValue55));
            com.spire.presentation.packages.sprvkja recoveredValue58 = recoveredValue57;
            com.spire.presentation.packages.sprfrja recoveredValue59 = com.spire.presentation.packages.sprfrja.spr_u222C__u2339__uFEFF__u2014_((com.spire.presentation.packages.sprgmja)(recoveredValue57));
            com.spire.presentation.packages.sprfrja recoveredValue60 = recoveredValue59;
            com.spire.presentation.packages.sprfqja recoveredValue62 = new com.spire.presentation.packages.sprfqja();
            ((com.spire.presentation.packages.sprfrja)(recoveredValue60)).spr_u250C__u232E__uFEFF__u2014_((com.spire.presentation.packages.sprgmja)(arg0), (com.spire.presentation.packages.sprfqja)(recoveredValue62));
            if (!(recoveredValue55 == 1)) {
               com.spire.presentation.packages.sprktja recoveredValue63 = (com.spire.presentation.packages.sprktja)((java.lang.Object)(recoveredValue60));
               com.spire.presentation.packages.sprfqja recoveredValue66 = new com.spire.presentation.packages.sprfqja((float)(1.0F), (float)(0.0F), (float)(0.0F), (float)(-1.0F), (float)(0.0F), (float)(((float)(recoveredValue55))));
               ((com.spire.presentation.packages.sprktja)(recoveredValue63)).spr_u21A1__u2339__uFEFF__u2014_((com.spire.presentation.packages.sprgmja)(arg0), (com.spire.presentation.packages.sprfqja)(recoveredValue66), (boolean)(((1 & 1) != 0)));
               return (com.spire.presentation.packages.sprgmja)(recoveredValue58);
            }
            return (com.spire.presentation.packages.sprgmja)(recoveredValue58);
         }
         }
         case 3: {
         if (recoveredValue4 == 1) {
            if (recoveredValue7 == 1) {
               com.spire.presentation.packages.sprvkja recoveredValue68 = new com.spire.presentation.packages.sprvkja((int)(recoveredValue4), (int)(recoveredValue7));
               com.spire.presentation.packages.sprvkja recoveredValue69 = recoveredValue68;
               com.spire.presentation.packages.sprfrja recoveredValue70 = com.spire.presentation.packages.sprfrja.spr_u222C__u2339__uFEFF__u2014_((com.spire.presentation.packages.sprgmja)(recoveredValue68));
               com.spire.presentation.packages.sprfrja recoveredValue71 = recoveredValue70;
               com.spire.presentation.packages.sprktja recoveredValue72 = (com.spire.presentation.packages.sprktja)((java.lang.Object)(recoveredValue70));
               com.spire.presentation.packages.sprfqja recoveredValue74 = new com.spire.presentation.packages.sprfqja();
               ((com.spire.presentation.packages.sprktja)(recoveredValue72)).spr_u250C__u232E__uFEFF__u2014_((com.spire.presentation.packages.sprgmja)(arg0), (com.spire.presentation.packages.sprfqja)(recoveredValue74));
               if (recoveredValue4 == 1) {
                  if (recoveredValue7 == 1) {
                     if (recoveredValue4 == 1) {
                        return (com.spire.presentation.packages.sprgmja)(recoveredValue69);
                     } else {
                        if (!(recoveredValue7 == 1)) {
                           com.spire.presentation.packages.sprktja recoveredValue75 = (com.spire.presentation.packages.sprktja)((java.lang.Object)(recoveredValue71));
                           com.spire.presentation.packages.sprfqja recoveredValue79 = new com.spire.presentation.packages.sprfqja((float)(-1.0F), (float)(0.0F), (float)(0.0F), (float)(-1.0F), (float)(((float)(recoveredValue4))), (float)(((float)(recoveredValue7))));
                           ((com.spire.presentation.packages.sprktja)(recoveredValue75)).spr_u21A1__u2339__uFEFF__u2014_((com.spire.presentation.packages.sprgmja)(arg0), (com.spire.presentation.packages.sprfqja)(recoveredValue79), (boolean)(((1 & 1) != 0)));
                           return (com.spire.presentation.packages.sprgmja)(recoveredValue69);
                        }
                        return (com.spire.presentation.packages.sprgmja)(recoveredValue69);
                     }
                  } else {
                     com.spire.presentation.packages.sprktja recoveredValue80 = (com.spire.presentation.packages.sprktja)((java.lang.Object)(recoveredValue71));
                     com.spire.presentation.packages.sprfqja recoveredValue83 = new com.spire.presentation.packages.sprfqja((float)(1.0F), (float)(0.0F), (float)(0.0F), (float)(-1.0F), (float)(0.0F), (float)(((float)(recoveredValue7))));
                     ((com.spire.presentation.packages.sprktja)(recoveredValue80)).spr_u21A1__u2339__uFEFF__u2014_((com.spire.presentation.packages.sprgmja)(arg0), (com.spire.presentation.packages.sprfqja)(recoveredValue83), (boolean)(((1 & 1) != 0)));
                     if (recoveredValue4 == 1) {
                        return (com.spire.presentation.packages.sprgmja)(recoveredValue69);
                     } else {
                        if (!(recoveredValue7 == 1)) {
                           com.spire.presentation.packages.sprktja recoveredValue84 = (com.spire.presentation.packages.sprktja)((java.lang.Object)(recoveredValue71));
                           com.spire.presentation.packages.sprfqja recoveredValue88 = new com.spire.presentation.packages.sprfqja((float)(-1.0F), (float)(0.0F), (float)(0.0F), (float)(-1.0F), (float)(((float)(recoveredValue4))), (float)(((float)(recoveredValue7))));
                           ((com.spire.presentation.packages.sprktja)(recoveredValue84)).spr_u21A1__u2339__uFEFF__u2014_((com.spire.presentation.packages.sprgmja)(arg0), (com.spire.presentation.packages.sprfqja)(recoveredValue88), (boolean)(((1 & 1) != 0)));
                           return (com.spire.presentation.packages.sprgmja)(recoveredValue69);
                        }
                        return (com.spire.presentation.packages.sprgmja)(recoveredValue69);
                     }
                  }
               } else {
                  com.spire.presentation.packages.sprktja recoveredValue89 = (com.spire.presentation.packages.sprktja)((java.lang.Object)(recoveredValue71));
                  com.spire.presentation.packages.sprfqja recoveredValue92 = new com.spire.presentation.packages.sprfqja((float)(-1.0F), (float)(0.0F), (float)(0.0F), (float)(1.0F), (float)(((float)(recoveredValue4))), (float)(0.0F));
                  ((com.spire.presentation.packages.sprktja)(recoveredValue89)).spr_u21A1__u2339__uFEFF__u2014_((com.spire.presentation.packages.sprgmja)(arg0), (com.spire.presentation.packages.sprfqja)(recoveredValue92), (boolean)(((1 & 1) != 0)));
                  if (recoveredValue7 == 1) {
                     if (recoveredValue4 == 1) {
                        return (com.spire.presentation.packages.sprgmja)(recoveredValue69);
                     } else {
                        if (!(recoveredValue7 == 1)) {
                           com.spire.presentation.packages.sprktja recoveredValue93 = (com.spire.presentation.packages.sprktja)((java.lang.Object)(recoveredValue71));
                           com.spire.presentation.packages.sprfqja recoveredValue97 = new com.spire.presentation.packages.sprfqja((float)(-1.0F), (float)(0.0F), (float)(0.0F), (float)(-1.0F), (float)(((float)(recoveredValue4))), (float)(((float)(recoveredValue7))));
                           ((com.spire.presentation.packages.sprktja)(recoveredValue93)).spr_u21A1__u2339__uFEFF__u2014_((com.spire.presentation.packages.sprgmja)(arg0), (com.spire.presentation.packages.sprfqja)(recoveredValue97), (boolean)(((1 & 1) != 0)));
                           return (com.spire.presentation.packages.sprgmja)(recoveredValue69);
                        }
                        return (com.spire.presentation.packages.sprgmja)(recoveredValue69);
                     }
                  } else {
                     com.spire.presentation.packages.sprktja recoveredValue98 = (com.spire.presentation.packages.sprktja)((java.lang.Object)(recoveredValue71));
                     com.spire.presentation.packages.sprfqja recoveredValue101 = new com.spire.presentation.packages.sprfqja((float)(1.0F), (float)(0.0F), (float)(0.0F), (float)(-1.0F), (float)(0.0F), (float)(((float)(recoveredValue7))));
                     ((com.spire.presentation.packages.sprktja)(recoveredValue98)).spr_u21A1__u2339__uFEFF__u2014_((com.spire.presentation.packages.sprgmja)(arg0), (com.spire.presentation.packages.sprfqja)(recoveredValue101), (boolean)(((1 & 1) != 0)));
                     if (recoveredValue4 == 1) {
                        return (com.spire.presentation.packages.sprgmja)(recoveredValue69);
                     } else {
                        if (!(recoveredValue7 == 1)) {
                           com.spire.presentation.packages.sprktja recoveredValue102 = (com.spire.presentation.packages.sprktja)((java.lang.Object)(recoveredValue71));
                           com.spire.presentation.packages.sprfqja recoveredValue106 = new com.spire.presentation.packages.sprfqja((float)(-1.0F), (float)(0.0F), (float)(0.0F), (float)(-1.0F), (float)(((float)(recoveredValue4))), (float)(((float)(recoveredValue7))));
                           ((com.spire.presentation.packages.sprktja)(recoveredValue102)).spr_u21A1__u2339__uFEFF__u2014_((com.spire.presentation.packages.sprgmja)(arg0), (com.spire.presentation.packages.sprfqja)(recoveredValue106), (boolean)(((1 & 1) != 0)));
                           return (com.spire.presentation.packages.sprgmja)(recoveredValue69);
                        }
                        return (com.spire.presentation.packages.sprgmja)(recoveredValue69);
                     }
                  }
               }
            } else {
               int recoveredValue107 = (recoveredValue7 * 2);
               int recoveredValue108 = recoveredValue107;
               com.spire.presentation.packages.sprvkja recoveredValue110 = new com.spire.presentation.packages.sprvkja((int)(recoveredValue4), (int)(recoveredValue108));
               com.spire.presentation.packages.sprvkja recoveredValue111 = recoveredValue110;
               com.spire.presentation.packages.sprfrja recoveredValue112 = com.spire.presentation.packages.sprfrja.spr_u222C__u2339__uFEFF__u2014_((com.spire.presentation.packages.sprgmja)(recoveredValue110));
               com.spire.presentation.packages.sprfrja recoveredValue113 = recoveredValue112;
               com.spire.presentation.packages.sprktja recoveredValue114 = (com.spire.presentation.packages.sprktja)((java.lang.Object)(recoveredValue112));
               com.spire.presentation.packages.sprfqja recoveredValue116 = new com.spire.presentation.packages.sprfqja();
               ((com.spire.presentation.packages.sprktja)(recoveredValue114)).spr_u250C__u232E__uFEFF__u2014_((com.spire.presentation.packages.sprgmja)(arg0), (com.spire.presentation.packages.sprfqja)(recoveredValue116));
               if (recoveredValue4 == 1) {
                  if (recoveredValue108 == 1) {
                     if (recoveredValue4 == 1) {
                        return (com.spire.presentation.packages.sprgmja)(recoveredValue111);
                     } else {
                        if (!(recoveredValue108 == 1)) {
                           com.spire.presentation.packages.sprktja recoveredValue117 = (com.spire.presentation.packages.sprktja)((java.lang.Object)(recoveredValue113));
                           com.spire.presentation.packages.sprfqja recoveredValue121 = new com.spire.presentation.packages.sprfqja((float)(-1.0F), (float)(0.0F), (float)(0.0F), (float)(-1.0F), (float)(((float)(recoveredValue4))), (float)(((float)(recoveredValue108))));
                           ((com.spire.presentation.packages.sprktja)(recoveredValue117)).spr_u21A1__u2339__uFEFF__u2014_((com.spire.presentation.packages.sprgmja)(arg0), (com.spire.presentation.packages.sprfqja)(recoveredValue121), (boolean)(((1 & 1) != 0)));
                           return (com.spire.presentation.packages.sprgmja)(recoveredValue111);
                        }
                        return (com.spire.presentation.packages.sprgmja)(recoveredValue111);
                     }
                  } else {
                     com.spire.presentation.packages.sprktja recoveredValue122 = (com.spire.presentation.packages.sprktja)((java.lang.Object)(recoveredValue113));
                     com.spire.presentation.packages.sprfqja recoveredValue125 = new com.spire.presentation.packages.sprfqja((float)(1.0F), (float)(0.0F), (float)(0.0F), (float)(-1.0F), (float)(0.0F), (float)(((float)(recoveredValue108))));
                     ((com.spire.presentation.packages.sprktja)(recoveredValue122)).spr_u21A1__u2339__uFEFF__u2014_((com.spire.presentation.packages.sprgmja)(arg0), (com.spire.presentation.packages.sprfqja)(recoveredValue125), (boolean)(((1 & 1) != 0)));
                     if (recoveredValue4 == 1) {
                        return (com.spire.presentation.packages.sprgmja)(recoveredValue111);
                     } else {
                        if (!(recoveredValue108 == 1)) {
                           com.spire.presentation.packages.sprktja recoveredValue126 = (com.spire.presentation.packages.sprktja)((java.lang.Object)(recoveredValue113));
                           com.spire.presentation.packages.sprfqja recoveredValue130 = new com.spire.presentation.packages.sprfqja((float)(-1.0F), (float)(0.0F), (float)(0.0F), (float)(-1.0F), (float)(((float)(recoveredValue4))), (float)(((float)(recoveredValue108))));
                           ((com.spire.presentation.packages.sprktja)(recoveredValue126)).spr_u21A1__u2339__uFEFF__u2014_((com.spire.presentation.packages.sprgmja)(arg0), (com.spire.presentation.packages.sprfqja)(recoveredValue130), (boolean)(((1 & 1) != 0)));
                           return (com.spire.presentation.packages.sprgmja)(recoveredValue111);
                        }
                        return (com.spire.presentation.packages.sprgmja)(recoveredValue111);
                     }
                  }
               } else {
                  com.spire.presentation.packages.sprktja recoveredValue131 = (com.spire.presentation.packages.sprktja)((java.lang.Object)(recoveredValue113));
                  com.spire.presentation.packages.sprfqja recoveredValue134 = new com.spire.presentation.packages.sprfqja((float)(-1.0F), (float)(0.0F), (float)(0.0F), (float)(1.0F), (float)(((float)(recoveredValue4))), (float)(0.0F));
                  ((com.spire.presentation.packages.sprktja)(recoveredValue131)).spr_u21A1__u2339__uFEFF__u2014_((com.spire.presentation.packages.sprgmja)(arg0), (com.spire.presentation.packages.sprfqja)(recoveredValue134), (boolean)(((1 & 1) != 0)));
                  if (recoveredValue108 == 1) {
                     if (recoveredValue4 == 1) {
                        return (com.spire.presentation.packages.sprgmja)(recoveredValue111);
                     } else {
                        if (!(recoveredValue108 == 1)) {
                           com.spire.presentation.packages.sprktja recoveredValue135 = (com.spire.presentation.packages.sprktja)((java.lang.Object)(recoveredValue113));
                           com.spire.presentation.packages.sprfqja recoveredValue139 = new com.spire.presentation.packages.sprfqja((float)(-1.0F), (float)(0.0F), (float)(0.0F), (float)(-1.0F), (float)(((float)(recoveredValue4))), (float)(((float)(recoveredValue108))));
                           ((com.spire.presentation.packages.sprktja)(recoveredValue135)).spr_u21A1__u2339__uFEFF__u2014_((com.spire.presentation.packages.sprgmja)(arg0), (com.spire.presentation.packages.sprfqja)(recoveredValue139), (boolean)(((1 & 1) != 0)));
                           return (com.spire.presentation.packages.sprgmja)(recoveredValue111);
                        }
                        return (com.spire.presentation.packages.sprgmja)(recoveredValue111);
                     }
                  } else {
                     com.spire.presentation.packages.sprktja recoveredValue140 = (com.spire.presentation.packages.sprktja)((java.lang.Object)(recoveredValue113));
                     com.spire.presentation.packages.sprfqja recoveredValue143 = new com.spire.presentation.packages.sprfqja((float)(1.0F), (float)(0.0F), (float)(0.0F), (float)(-1.0F), (float)(0.0F), (float)(((float)(recoveredValue108))));
                     ((com.spire.presentation.packages.sprktja)(recoveredValue140)).spr_u21A1__u2339__uFEFF__u2014_((com.spire.presentation.packages.sprgmja)(arg0), (com.spire.presentation.packages.sprfqja)(recoveredValue143), (boolean)(((1 & 1) != 0)));
                     if (recoveredValue4 == 1) {
                        return (com.spire.presentation.packages.sprgmja)(recoveredValue111);
                     } else {
                        if (!(recoveredValue108 == 1)) {
                           com.spire.presentation.packages.sprktja recoveredValue144 = (com.spire.presentation.packages.sprktja)((java.lang.Object)(recoveredValue113));
                           com.spire.presentation.packages.sprfqja recoveredValue148 = new com.spire.presentation.packages.sprfqja((float)(-1.0F), (float)(0.0F), (float)(0.0F), (float)(-1.0F), (float)(((float)(recoveredValue4))), (float)(((float)(recoveredValue108))));
                           ((com.spire.presentation.packages.sprktja)(recoveredValue144)).spr_u21A1__u2339__uFEFF__u2014_((com.spire.presentation.packages.sprgmja)(arg0), (com.spire.presentation.packages.sprfqja)(recoveredValue148), (boolean)(((1 & 1) != 0)));
                           return (com.spire.presentation.packages.sprgmja)(recoveredValue111);
                        }
                        return (com.spire.presentation.packages.sprgmja)(recoveredValue111);
                     }
                  }
               }
            }
         } else {
            int recoveredValue149 = (recoveredValue4 * 2);
            int recoveredValue150 = recoveredValue149;
            if (recoveredValue7 == 1) {
               com.spire.presentation.packages.sprvkja recoveredValue152 = new com.spire.presentation.packages.sprvkja((int)(recoveredValue150), (int)(recoveredValue7));
               com.spire.presentation.packages.sprvkja recoveredValue153 = recoveredValue152;
               com.spire.presentation.packages.sprfrja recoveredValue154 = com.spire.presentation.packages.sprfrja.spr_u222C__u2339__uFEFF__u2014_((com.spire.presentation.packages.sprgmja)(recoveredValue152));
               com.spire.presentation.packages.sprfrja recoveredValue155 = recoveredValue154;
               com.spire.presentation.packages.sprktja recoveredValue156 = (com.spire.presentation.packages.sprktja)((java.lang.Object)(recoveredValue154));
               com.spire.presentation.packages.sprfqja recoveredValue158 = new com.spire.presentation.packages.sprfqja();
               ((com.spire.presentation.packages.sprktja)(recoveredValue156)).spr_u250C__u232E__uFEFF__u2014_((com.spire.presentation.packages.sprgmja)(arg0), (com.spire.presentation.packages.sprfqja)(recoveredValue158));
               if (recoveredValue150 == 1) {
                  if (recoveredValue7 == 1) {
                     if (recoveredValue150 == 1) {
                        return (com.spire.presentation.packages.sprgmja)(recoveredValue153);
                     } else {
                        if (!(recoveredValue7 == 1)) {
                           com.spire.presentation.packages.sprktja recoveredValue159 = (com.spire.presentation.packages.sprktja)((java.lang.Object)(recoveredValue155));
                           com.spire.presentation.packages.sprfqja recoveredValue163 = new com.spire.presentation.packages.sprfqja((float)(-1.0F), (float)(0.0F), (float)(0.0F), (float)(-1.0F), (float)(((float)(recoveredValue150))), (float)(((float)(recoveredValue7))));
                           ((com.spire.presentation.packages.sprktja)(recoveredValue159)).spr_u21A1__u2339__uFEFF__u2014_((com.spire.presentation.packages.sprgmja)(arg0), (com.spire.presentation.packages.sprfqja)(recoveredValue163), (boolean)(((1 & 1) != 0)));
                           return (com.spire.presentation.packages.sprgmja)(recoveredValue153);
                        }
                        return (com.spire.presentation.packages.sprgmja)(recoveredValue153);
                     }
                  } else {
                     com.spire.presentation.packages.sprktja recoveredValue164 = (com.spire.presentation.packages.sprktja)((java.lang.Object)(recoveredValue155));
                     com.spire.presentation.packages.sprfqja recoveredValue167 = new com.spire.presentation.packages.sprfqja((float)(1.0F), (float)(0.0F), (float)(0.0F), (float)(-1.0F), (float)(0.0F), (float)(((float)(recoveredValue7))));
                     ((com.spire.presentation.packages.sprktja)(recoveredValue164)).spr_u21A1__u2339__uFEFF__u2014_((com.spire.presentation.packages.sprgmja)(arg0), (com.spire.presentation.packages.sprfqja)(recoveredValue167), (boolean)(((1 & 1) != 0)));
                     if (recoveredValue150 == 1) {
                        return (com.spire.presentation.packages.sprgmja)(recoveredValue153);
                     } else {
                        if (!(recoveredValue7 == 1)) {
                           com.spire.presentation.packages.sprktja recoveredValue168 = (com.spire.presentation.packages.sprktja)((java.lang.Object)(recoveredValue155));
                           com.spire.presentation.packages.sprfqja recoveredValue172 = new com.spire.presentation.packages.sprfqja((float)(-1.0F), (float)(0.0F), (float)(0.0F), (float)(-1.0F), (float)(((float)(recoveredValue150))), (float)(((float)(recoveredValue7))));
                           ((com.spire.presentation.packages.sprktja)(recoveredValue168)).spr_u21A1__u2339__uFEFF__u2014_((com.spire.presentation.packages.sprgmja)(arg0), (com.spire.presentation.packages.sprfqja)(recoveredValue172), (boolean)(((1 & 1) != 0)));
                           return (com.spire.presentation.packages.sprgmja)(recoveredValue153);
                        }
                        return (com.spire.presentation.packages.sprgmja)(recoveredValue153);
                     }
                  }
               } else {
                  com.spire.presentation.packages.sprktja recoveredValue173 = (com.spire.presentation.packages.sprktja)((java.lang.Object)(recoveredValue155));
                  com.spire.presentation.packages.sprfqja recoveredValue176 = new com.spire.presentation.packages.sprfqja((float)(-1.0F), (float)(0.0F), (float)(0.0F), (float)(1.0F), (float)(((float)(recoveredValue150))), (float)(0.0F));
                  ((com.spire.presentation.packages.sprktja)(recoveredValue173)).spr_u21A1__u2339__uFEFF__u2014_((com.spire.presentation.packages.sprgmja)(arg0), (com.spire.presentation.packages.sprfqja)(recoveredValue176), (boolean)(((1 & 1) != 0)));
                  if (recoveredValue7 == 1) {
                     if (recoveredValue150 == 1) {
                        return (com.spire.presentation.packages.sprgmja)(recoveredValue153);
                     } else {
                        if (!(recoveredValue7 == 1)) {
                           com.spire.presentation.packages.sprktja recoveredValue177 = (com.spire.presentation.packages.sprktja)((java.lang.Object)(recoveredValue155));
                           com.spire.presentation.packages.sprfqja recoveredValue181 = new com.spire.presentation.packages.sprfqja((float)(-1.0F), (float)(0.0F), (float)(0.0F), (float)(-1.0F), (float)(((float)(recoveredValue150))), (float)(((float)(recoveredValue7))));
                           ((com.spire.presentation.packages.sprktja)(recoveredValue177)).spr_u21A1__u2339__uFEFF__u2014_((com.spire.presentation.packages.sprgmja)(arg0), (com.spire.presentation.packages.sprfqja)(recoveredValue181), (boolean)(((1 & 1) != 0)));
                           return (com.spire.presentation.packages.sprgmja)(recoveredValue153);
                        }
                        return (com.spire.presentation.packages.sprgmja)(recoveredValue153);
                     }
                  } else {
                     com.spire.presentation.packages.sprktja recoveredValue182 = (com.spire.presentation.packages.sprktja)((java.lang.Object)(recoveredValue155));
                     com.spire.presentation.packages.sprfqja recoveredValue185 = new com.spire.presentation.packages.sprfqja((float)(1.0F), (float)(0.0F), (float)(0.0F), (float)(-1.0F), (float)(0.0F), (float)(((float)(recoveredValue7))));
                     ((com.spire.presentation.packages.sprktja)(recoveredValue182)).spr_u21A1__u2339__uFEFF__u2014_((com.spire.presentation.packages.sprgmja)(arg0), (com.spire.presentation.packages.sprfqja)(recoveredValue185), (boolean)(((1 & 1) != 0)));
                     if (recoveredValue150 == 1) {
                        return (com.spire.presentation.packages.sprgmja)(recoveredValue153);
                     } else {
                        if (!(recoveredValue7 == 1)) {
                           com.spire.presentation.packages.sprktja recoveredValue186 = (com.spire.presentation.packages.sprktja)((java.lang.Object)(recoveredValue155));
                           com.spire.presentation.packages.sprfqja recoveredValue190 = new com.spire.presentation.packages.sprfqja((float)(-1.0F), (float)(0.0F), (float)(0.0F), (float)(-1.0F), (float)(((float)(recoveredValue150))), (float)(((float)(recoveredValue7))));
                           ((com.spire.presentation.packages.sprktja)(recoveredValue186)).spr_u21A1__u2339__uFEFF__u2014_((com.spire.presentation.packages.sprgmja)(arg0), (com.spire.presentation.packages.sprfqja)(recoveredValue190), (boolean)(((1 & 1) != 0)));
                           return (com.spire.presentation.packages.sprgmja)(recoveredValue153);
                        }
                        return (com.spire.presentation.packages.sprgmja)(recoveredValue153);
                     }
                  }
               }
            } else {
               int recoveredValue191 = (recoveredValue7 * 2);
               int recoveredValue192 = recoveredValue191;
               com.spire.presentation.packages.sprvkja recoveredValue194 = new com.spire.presentation.packages.sprvkja((int)(recoveredValue150), (int)(recoveredValue192));
               com.spire.presentation.packages.sprvkja recoveredValue195 = recoveredValue194;
               com.spire.presentation.packages.sprfrja recoveredValue196 = com.spire.presentation.packages.sprfrja.spr_u222C__u2339__uFEFF__u2014_((com.spire.presentation.packages.sprgmja)(recoveredValue194));
               com.spire.presentation.packages.sprfrja recoveredValue197 = recoveredValue196;
               com.spire.presentation.packages.sprktja recoveredValue198 = (com.spire.presentation.packages.sprktja)((java.lang.Object)(recoveredValue196));
               com.spire.presentation.packages.sprfqja recoveredValue200 = new com.spire.presentation.packages.sprfqja();
               ((com.spire.presentation.packages.sprktja)(recoveredValue198)).spr_u250C__u232E__uFEFF__u2014_((com.spire.presentation.packages.sprgmja)(arg0), (com.spire.presentation.packages.sprfqja)(recoveredValue200));
               if (recoveredValue150 == 1) {
                  if (recoveredValue192 == 1) {
                     if (recoveredValue150 == 1) {
                        return (com.spire.presentation.packages.sprgmja)(recoveredValue195);
                     } else {
                        if (!(recoveredValue192 == 1)) {
                           com.spire.presentation.packages.sprktja recoveredValue201 = (com.spire.presentation.packages.sprktja)((java.lang.Object)(recoveredValue197));
                           com.spire.presentation.packages.sprfqja recoveredValue205 = new com.spire.presentation.packages.sprfqja((float)(-1.0F), (float)(0.0F), (float)(0.0F), (float)(-1.0F), (float)(((float)(recoveredValue150))), (float)(((float)(recoveredValue192))));
                           ((com.spire.presentation.packages.sprktja)(recoveredValue201)).spr_u21A1__u2339__uFEFF__u2014_((com.spire.presentation.packages.sprgmja)(arg0), (com.spire.presentation.packages.sprfqja)(recoveredValue205), (boolean)(((1 & 1) != 0)));
                           return (com.spire.presentation.packages.sprgmja)(recoveredValue195);
                        }
                        return (com.spire.presentation.packages.sprgmja)(recoveredValue195);
                     }
                  } else {
                     com.spire.presentation.packages.sprktja recoveredValue206 = (com.spire.presentation.packages.sprktja)((java.lang.Object)(recoveredValue197));
                     com.spire.presentation.packages.sprfqja recoveredValue209 = new com.spire.presentation.packages.sprfqja((float)(1.0F), (float)(0.0F), (float)(0.0F), (float)(-1.0F), (float)(0.0F), (float)(((float)(recoveredValue192))));
                     ((com.spire.presentation.packages.sprktja)(recoveredValue206)).spr_u21A1__u2339__uFEFF__u2014_((com.spire.presentation.packages.sprgmja)(arg0), (com.spire.presentation.packages.sprfqja)(recoveredValue209), (boolean)(((1 & 1) != 0)));
                     if (recoveredValue150 == 1) {
                        return (com.spire.presentation.packages.sprgmja)(recoveredValue195);
                     } else {
                        if (!(recoveredValue192 == 1)) {
                           com.spire.presentation.packages.sprktja recoveredValue210 = (com.spire.presentation.packages.sprktja)((java.lang.Object)(recoveredValue197));
                           com.spire.presentation.packages.sprfqja recoveredValue214 = new com.spire.presentation.packages.sprfqja((float)(-1.0F), (float)(0.0F), (float)(0.0F), (float)(-1.0F), (float)(((float)(recoveredValue150))), (float)(((float)(recoveredValue192))));
                           ((com.spire.presentation.packages.sprktja)(recoveredValue210)).spr_u21A1__u2339__uFEFF__u2014_((com.spire.presentation.packages.sprgmja)(arg0), (com.spire.presentation.packages.sprfqja)(recoveredValue214), (boolean)(((1 & 1) != 0)));
                           return (com.spire.presentation.packages.sprgmja)(recoveredValue195);
                        }
                        return (com.spire.presentation.packages.sprgmja)(recoveredValue195);
                     }
                  }
               } else {
                  com.spire.presentation.packages.sprktja recoveredValue215 = (com.spire.presentation.packages.sprktja)((java.lang.Object)(recoveredValue197));
                  com.spire.presentation.packages.sprfqja recoveredValue218 = new com.spire.presentation.packages.sprfqja((float)(-1.0F), (float)(0.0F), (float)(0.0F), (float)(1.0F), (float)(((float)(recoveredValue150))), (float)(0.0F));
                  ((com.spire.presentation.packages.sprktja)(recoveredValue215)).spr_u21A1__u2339__uFEFF__u2014_((com.spire.presentation.packages.sprgmja)(arg0), (com.spire.presentation.packages.sprfqja)(recoveredValue218), (boolean)(((1 & 1) != 0)));
                  if (recoveredValue192 == 1) {
                     if (recoveredValue150 == 1) {
                        return (com.spire.presentation.packages.sprgmja)(recoveredValue195);
                     } else {
                        if (!(recoveredValue192 == 1)) {
                           com.spire.presentation.packages.sprktja recoveredValue219 = (com.spire.presentation.packages.sprktja)((java.lang.Object)(recoveredValue197));
                           com.spire.presentation.packages.sprfqja recoveredValue223 = new com.spire.presentation.packages.sprfqja((float)(-1.0F), (float)(0.0F), (float)(0.0F), (float)(-1.0F), (float)(((float)(recoveredValue150))), (float)(((float)(recoveredValue192))));
                           ((com.spire.presentation.packages.sprktja)(recoveredValue219)).spr_u21A1__u2339__uFEFF__u2014_((com.spire.presentation.packages.sprgmja)(arg0), (com.spire.presentation.packages.sprfqja)(recoveredValue223), (boolean)(((1 & 1) != 0)));
                           return (com.spire.presentation.packages.sprgmja)(recoveredValue195);
                        }
                        return (com.spire.presentation.packages.sprgmja)(recoveredValue195);
                     }
                  } else {
                     com.spire.presentation.packages.sprktja recoveredValue224 = (com.spire.presentation.packages.sprktja)((java.lang.Object)(recoveredValue197));
                     com.spire.presentation.packages.sprfqja recoveredValue227 = new com.spire.presentation.packages.sprfqja((float)(1.0F), (float)(0.0F), (float)(0.0F), (float)(-1.0F), (float)(0.0F), (float)(((float)(recoveredValue192))));
                     ((com.spire.presentation.packages.sprktja)(recoveredValue224)).spr_u21A1__u2339__uFEFF__u2014_((com.spire.presentation.packages.sprgmja)(arg0), (com.spire.presentation.packages.sprfqja)(recoveredValue227), (boolean)(((1 & 1) != 0)));
                     if (recoveredValue150 == 1) {
                        return (com.spire.presentation.packages.sprgmja)(recoveredValue195);
                     } else {
                        if (!(recoveredValue192 == 1)) {
                           com.spire.presentation.packages.sprktja recoveredValue228 = (com.spire.presentation.packages.sprktja)((java.lang.Object)(recoveredValue197));
                           com.spire.presentation.packages.sprfqja recoveredValue232 = new com.spire.presentation.packages.sprfqja((float)(-1.0F), (float)(0.0F), (float)(0.0F), (float)(-1.0F), (float)(((float)(recoveredValue150))), (float)(((float)(recoveredValue192))));
                           ((com.spire.presentation.packages.sprktja)(recoveredValue228)).spr_u21A1__u2339__uFEFF__u2014_((com.spire.presentation.packages.sprgmja)(arg0), (com.spire.presentation.packages.sprfqja)(recoveredValue232), (boolean)(((1 & 1) != 0)));
                           return (com.spire.presentation.packages.sprgmja)(recoveredValue195);
                        }
                        return (com.spire.presentation.packages.sprgmja)(recoveredValue195);
                     }
                  }
               }
            }
         }
         }
         case 4: {
         com.spire.presentation.packages.sprgmja recoveredValue233 = arg0;
         com.spire.presentation.packages.sprgmja recoveredValue234 = arg0;
         return (com.spire.presentation.packages.sprgmja)(recoveredValue234);
         }
         default: {
         com.spire.presentation.packages.sprgmja recoveredValue235 = arg0;
         return (com.spire.presentation.packages.sprgmja)(recoveredValue235);
         }
      }
   }

   public void spr_u215F__u00A7_/* $VF was: spr⅟§ */(float f) {
      this.spr_u222C__u215C_/* $VF was: spr∬⅜ */();
      super.spr_u2580__u232D__uFEFF__u2014_/* $VF was: spr▀⌭﻿— */(f);
   }

   public void spr_u00A9__u00B6_/* $VF was: spr©¶ */(float f, float f1, int i) {
      this.spr_u222C__u215C_/* $VF was: spr∬⅜ */();
      super.spr_u2594__u232D__uFEFF__u2014_/* $VF was: spr▔⌭﻿— */(f, f1, i);
   }

   public sprgeja spr_u2534__u2026_/* $VF was: spr┴… */() {
      return this.spr_u2031_;
   }

   public void spr_u2521__u2122_/* $VF was: spr┡™ */(sprfqja sprfqja) {
      this.spr_u222C__u215C_/* $VF was: spr∬⅜ */();
      this.spr_u253F__u232D__uFEFF__u2014_/* $VF was: spr┿⌭﻿— */(sprfqja);
   }

   public void spr_u2591__u00A7_/* $VF was: spr░§ */(float f, float f1) {
      this.spr_u222C__u215C_/* $VF was: spr∬⅜ */();
      super.spr_u2476__u232D__uFEFF__u2014_/* $VF was: spr⑶⌭﻿— */(f, f1);
   }

   @Override
   public Paint spr_u21A0__u00AC_/* $VF was: spr↠¬ */() {
      this.spr_u222C__u215C_/* $VF was: spr∬⅜ */();
      this.spr_u3028__u232C__uFEFF__u2014_/* $VF was: spr〨⌬﻿— */();
      return this.spr_u201C_;
   }

   

   public sprgmja spr_u2523__u00A7_/* $VF was: spr┣§ */() {
      this.spr_u222C__u215C_/* $VF was: spr∬⅜ */();
      return (sprgmja)this.spr_u2018_.spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */();
   }

   @Override
   public Object spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */() {
      this.spr_u222C__u215C_/* $VF was: spr∬⅜ */();
      sprvdja sprvdja = (sprvdja)this.spr_u322D__u20DF__u232D__uFEFF__u2014_/* $VF was: spr㈭⃟⌭﻿— */();
      if (this.spr_u2018_ != null) {
         sprvdja.spr_u2018_ = (sprgmja)this.spr_u2018_.spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */();
      }

      return sprvdja;
   }

   public void spr_u2547__u00A7_/* $VF was: spr╇§ */() {
      this.spr_u222C__u215C_/* $VF was: spr∬⅜ */();
      super.spr_u251F__u232D__uFEFF__u2014_/* $VF was: spr┟⌭﻿— */();
   }

   public void spr_u2535__u00B6_/* $VF was: spr┵¶ */(float f, float f1) {
      this.spr_u222C__u215C_/* $VF was: spr∬⅜ */();
      super.spr_u2539__u232D__uFEFF__u2014_/* $VF was: spr┹⌭﻿— */(f, f1);
   }

   public int spr_u2013__u250B_/* $VF was: spr–┋ */() {
      this.spr_u222C__u215C_/* $VF was: spr∬⅜ */();
      return this.spr_u201D_;
   }

   

   public void spr_u2046__u00A7_/* $VF was: spr⁆§ */(float f, float f1, int i) {
      this.spr_u222C__u215C_/* $VF was: spr∬⅜ */();
      super.spr_u2541__u232D__uFEFF__u2014_/* $VF was: spr╁⌭﻿— */(f, f1, i);
   }

   @Override
   public void dispose() {
      this.spr_u201C_ = null;
      this.spr_u2018_ = null;
      this.spr_u322C__u20DD__u232D__uFEFF__u2014_/* $VF was: spr㈬⃝⌭﻿— */();
   }

   @Override
   public PaintContext createContext(
      ColorModel colormodel, Rectangle rectangle, Rectangle2D rectangle2d, AffineTransform affinetransform, RenderingHints renderinghints
   ) {
      if (this.spr_u2013__u250B_/* $VF was: spr–┋ */() == 4) {
         if (this.spr_u25A4__u2518_/* $VF was: spr▤┘ */().spr_uFE3B__u25A4_/* $VF was: spr︻▤ */()) {
            sprfqja.spr_u3028__u233B__uFEFF__u2014_/* $VF was: spr〨⌻﻿— */(affinetransform, this.spr_u25A4__u2518_/* $VF was: spr▤┘ */().spr_u21A0__u00AC_/* $VF was: spr↠¬ */(), 1);
         }

         sprvkja sprvkja;
         sprfrja.spr_u222C__u2339__uFEFF__u2014_/* $VF was: spr∬⌹﻿— */(sprvkja = new sprvkja((int)Math.ceil(rectangle2d.getMaxX()), (int)Math.ceil(rectangle2d.getMaxY())))
            .spr_u250C__u232E__uFEFF__u2014_/* $VF was: spr┌⌮﻿— */(this.spr_u2523__u00A7_/* $VF was: spr┣§ */(), sprfqja.spr_u2505__u233B__uFEFF__u2014_/* $VF was: spr┅⌻﻿— */(affinetransform));
         return new sprvdja(sprvkja, this.spr_u2013__u250B_/* $VF was: spr–┋ */())
            .spr_u21A0__u00AC_/* $VF was: spr↠¬ */()
            .createContext(colormodel, rectangle, rectangle2d, new AffineTransform(), renderinghints);
      } else {
         this.spr_u2326__u232D__uFEFF__u2014_/* $VF was: spr⌦⌭﻿— */();
         return super.createContext(colormodel, rectangle, rectangle2d, affinetransform, renderinghints);
      }
   }

   public void spr_uFE34__u00A7_/* $VF was: spr︴§ */(sprfqja sprfqja, int i) {
      this.spr_u222C__u215C_/* $VF was: spr∬⅜ */();
      super.spr_u232E__u232D__uFEFF__u2014_/* $VF was: spr⌮⌭﻿— */(sprfqja, i);
   }

   

   

   public void spr_u2594__u00B6_/* $VF was: spr▔¶ */(sprfqja sprfqja) {
      this.spr_u222C__u215C_/* $VF was: spr∬⅜ */();
      super.spr_u2120__u232C__uFEFF__u2014_/* $VF was: spr℠⌬﻿— */(sprfqja);
   }

   

   public sprfqja spr_u203B__u2122_/* $VF was: spr※™ */() {
      this.spr_u222C__u215C_/* $VF was: spr∬⅜ */();
      return this.spr_u25A4__u2518_/* $VF was: spr▤┘ */();
   }

   public void spr_u2545__u232D__uFEFF__u2014_/* $VF was: spr╅⌭﻿— */() {
      if (this.spr_u2019_ != null && this.spr_u201C_ != null && this.spr_u201C_.getImage() != null) {
         sprusja sprusja;
         if ((sprusja = this.spr_u2019_.spr_u2553__u203B__uFEFF__u2014_/* $VF was: spr╓※﻿— */(1)) != null) {
            sprytja sprytja = sprusja.spr_u00AE_;
            if (sprusja.spr_u00AE_ != null) {
               BufferedImage bufferedimage = this.spr_u201C_.getImage();

               int i;
               int j;
               for (int i2 = i = 0; i2 < bufferedimage.getWidth(); i2 = ++i) {
                  for (int l1 = j = 0; l1 < bufferedimage.getHeight(); l1 = j) {
                     int k;
                     int l = (k = this.spr_u201C_.getImage().getRGB(i, j)) >> 24 & 0xFF;
                     int i1 = k >> 16 & 0xFF;
                     int j1 = k >> 8 & 0xFF;
                     int k1 = k >> 0 & 0xFF;
                     float f = 1.0F;
                     i1 = (int)(
                        Math.abs(sprytja.spr_u257F__u233B__uFEFF__u2014_/* $VF was: spr╿⌻﻿— */() * f) * i1 > 255.0F
                           ? 255.0F
                           : i1 * Math.abs(sprytja.spr_u257F__u233B__uFEFF__u2014_/* $VF was: spr╿⌻﻿— */() * f)
                     );
                     j1 = (int)(
                        Math.abs(sprytja.spr_u2013__u233B__uFEFF__u2014_/* $VF was: spr–⌻﻿— */() * f) * j1 > 255.0F
                           ? 255.0F
                           : j1 * Math.abs(sprytja.spr_u2013__u233B__uFEFF__u2014_/* $VF was: spr–⌻﻿— */() * f)
                     );
                     k1 = (int)(
                        Math.abs(sprytja.spr_u2546__u233B__uFEFF__u2014_/* $VF was: spr╆⌻﻿— */() * f) * k1 > 255.0F
                           ? 255.0F
                           : k1 * Math.abs(sprytja.spr_u2546__u233B__uFEFF__u2014_/* $VF was: spr╆⌻﻿— */() * f)
                     );
                     l = (int)(
                        Math.abs(sprytja.spr_u2579__u233B__uFEFF__u2014_/* $VF was: spr╹⌻﻿— */() * f) * l > 255.0F ? 255.0F : l * Math.abs(sprytja.spr_u2579__u233B__uFEFF__u2014_/* $VF was: spr╹⌻﻿— */() * f)
                     );
                     i1 = (int)(
                        Math.abs(sprytja.spr_u2121__u233A__uFEFF__u2014_/* $VF was: spr℡⌺﻿— */() * f) + i1 > 255.0F
                           ? 255.0F
                           : i1 + Math.abs(sprytja.spr_u2121__u233A__uFEFF__u2014_/* $VF was: spr℡⌺﻿— */() * f)
                     );
                     j1 = (int)(
                        Math.abs(sprytja.spr_u201C__u233C__uFEFF__u2014_/* $VF was: spr“⌼﻿— */() * f) + j1 > 255.0F
                           ? 255.0F
                           : j1 + Math.abs(sprytja.spr_u201C__u233C__uFEFF__u2014_/* $VF was: spr“⌼﻿— */() * f)
                     );
                     k1 = (int)(
                        Math.abs(sprytja.spr_u2021__u233B__uFEFF__u2014_/* $VF was: spr‡⌻﻿— */() * f) + k1 > 255.0F
                           ? 255.0F
                           : k1 + Math.abs(sprytja.spr_u2021__u233B__uFEFF__u2014_/* $VF was: spr‡⌻﻿— */() * f)
                     );
                     k = (
                              (int)(
                                    Math.abs(sprytja.spr_u322B__u20E1__u233B__uFEFF__u2014_/* $VF was: spr㈫⃡⌻﻿— */() * f) + l > 255.0F
                                       ? 255.0F
                                       : l + Math.abs(sprytja.spr_u322B__u20E1__u233B__uFEFF__u2014_/* $VF was: spr㈫⃡⌻﻿— */() * f)
                                 )
                                 & 0xFF
                           )
                           << 24
                        | (i1 & 0xFF) << 16
                        | (j1 & 0xFF) << 8
                        | (k1 & 0xFF) << 0;
                     this.spr_u201C_.getImage().setRGB(i, j++, k);
                  }
               }
            }
         }
      }
   }

   

   public void spr_u2507__u232D__uFEFF__u2014_/* $VF was: spr┇⌭﻿— */(sprfrja sprfrja) {
      this.spr_u203C_ = sprfrja.spr_u2551__u2122_/* $VF was: spr║™ */();
      this.spr_u2026_ = sprfrja.spr_u322F__u20E0__u00A7_/* $VF was: spr㈯⃠§ */();
      this.spr_u00B6_ = sprfrja.spr_u25A2__u00A7_/* $VF was: spr▢§ */();
      this.spr_u2020_ = sprfrja.spr_u222C__u2519_/* $VF was: spr∬┙ */();
      this.spr_u00A9_ = sprfrja.spr_u25CD__u2519_/* $VF was: spr◍┙ */();
      sprfrja.spr_u251D__u00A7_/* $VF was: spr┝§ */(3);
      sprfrja.spr_u251F__u00B6_/* $VF was: spr┟¶ */(0);
      sprfrja.spr_u2122__u00A7_/* $VF was: spr™§ */(0);
      sprfrja.spr_u2544__u2519_/* $VF was: spr╄┙ */(0);
      sprfrja.spr_u253D__u250F_/* $VF was: spr┽┏ */(0);
   }

   public void spr_u252A__u250A_/* $VF was: spr┪┊ */(int i) {
      this.spr_u222C__u215C_/* $VF was: spr∬⅜ */();
      if (!sprjeq.spr_u258A__u2530_/* $VF was: spr▊┰ */(sprkrja.class, i)) {
         throw new sprutja(sprvfk.spr_u2156__u201C_/* $VF was: spr⅖“ */("QlGnkqB{"));
      }

      this.spr_u201D_ = i;
   }

   
       private /* synthetic */ void spr_u222C__u215C_() {
           if (this.spr_u2580__u222E__uFEFF__u2014_()) {
               throw new sprquha(sprgpk.spr_u2156__u201C_((String)"\u0010-<<1:!\n6=7 d'&\"!+0h%$6-%,=h !78+;!,j"));
           }
       }

   private void spr_u2326__u232D__uFEFF__u2014_() {
      com.spire.presentation.packages.sprgmja recoveredValue0 = this.spr_u2018_;
      com.spire.presentation.packages.sprvkja recoveredValue1 = (com.spire.presentation.packages.sprvkja)(recoveredValue0);
      com.spire.presentation.packages.sprvkja recoveredValue2 = com.spire.presentation.packages.sprvkja.spr_u2512__u233E__uFEFF__u2014_((com.spire.presentation.packages.sprvkja)(recoveredValue1));
      this.spr_u2018_ = recoveredValue2;
      this.spr_u3028__u232C__uFEFF__u2014_();
      return;
   }

   private void spr_u3028__u232C__uFEFF__u2014_() {
      java.lang.Object recoveredValue0 = null;
      int recoveredValue1 = this.spr_u201D_;
      if (recoveredValue1 == 0) {
         com.spire.presentation.packages.sprgmja recoveredValue2 = this.spr_u2018_;
         com.spire.presentation.packages.sprgmja recoveredValue3 = recoveredValue2;
         java.awt.TexturePaint recoveredValue15 = new java.awt.TexturePaint((java.awt.image.BufferedImage)(((java.awt.image.BufferedImage)((((com.spire.presentation.packages.sprwmja)((((com.spire.presentation.packages.sprmnja)((((com.spire.presentation.packages.sprgmja)(recoveredValue3)).spr_u21A0__u00AC_()))).spr_u25A0__u2339__uFEFF__u2014_()))).spr_u25A4__u251A_())))), (java.awt.geom.Rectangle2D)((new java.awt.geom.Rectangle2D.Double((double)(0.0D), (double)(0.0D), (double)(((double)((((com.spire.presentation.packages.sprgmja)(recoveredValue3)).spr_u222B__u00AC_())))), (double)(((double)((((com.spire.presentation.packages.sprgmja)(recoveredValue3)).spr_u2525__uFEFF__u2014_()))))))));
         this.spr_u201C_ = recoveredValue15;
         ((com.spire.presentation.packages.sprvdja)(this)).spr_u2545__u232D__uFEFF__u2014_();
         return;
      } else {
         com.spire.presentation.packages.sprgmja recoveredValue16 = this.spr_u2018_;
         int recoveredValue17 = this.spr_u201D_;
         com.spire.presentation.packages.sprgeja recoveredValue18 = this.spr_u2031_;
         com.spire.presentation.packages.sprgmja recoveredValue19 = com.spire.presentation.packages.sprvdja.spr_u3181__u232C__uFEFF__u2014_((com.spire.presentation.packages.sprgmja)(recoveredValue16), (int)(recoveredValue17), (com.spire.presentation.packages.sprgeja)(recoveredValue18));
         com.spire.presentation.packages.sprgmja recoveredValue20 = recoveredValue19;
         java.awt.TexturePaint recoveredValue32 = new java.awt.TexturePaint((java.awt.image.BufferedImage)(((java.awt.image.BufferedImage)((((com.spire.presentation.packages.sprwmja)((((com.spire.presentation.packages.sprmnja)((((com.spire.presentation.packages.sprgmja)(recoveredValue20)).spr_u21A0__u00AC_()))).spr_u25A0__u2339__uFEFF__u2014_()))).spr_u25A4__u251A_())))), (java.awt.geom.Rectangle2D)((new java.awt.geom.Rectangle2D.Double((double)(0.0D), (double)(0.0D), (double)(((double)((((com.spire.presentation.packages.sprgmja)(recoveredValue20)).spr_u222B__u00AC_())))), (double)(((double)((((com.spire.presentation.packages.sprgmja)(recoveredValue20)).spr_u2525__uFEFF__u2014_()))))))));
         this.spr_u201C_ = recoveredValue32;
         ((com.spire.presentation.packages.sprvdja)(this)).spr_u2545__u232D__uFEFF__u2014_();
         return;
      }
   }

   private static com.spire.presentation.packages.sprgeja spr_u257C__u232D__uFEFF__u2014_(com.spire.presentation.packages.sprgmja arg0) {
      if (!(arg0 != null)) {
         com.spire.presentation.packages.sprkyja recoveredValue2 = new com.spire.presentation.packages.sprkyja((java.lang.String)(("image")));
         throw recoveredValue2;
      }
      boolean recoveredValue3 = ((java.lang.Object)(arg0) instanceof com.spire.presentation.packages.sprznja);
      if (!((recoveredValue3 ? 1 : 0) == 0)) {
         com.spire.presentation.packages.sprznja recoveredValue4 = (com.spire.presentation.packages.sprznja)((java.lang.Object)(arg0));
         com.spire.presentation.packages.sprwmja recoveredValue5 = ((com.spire.presentation.packages.sprznja)(recoveredValue4)).spr_u25A0__u2339__uFEFF__u2014_();
         java.awt.Image recoveredValue6 = ((com.spire.presentation.packages.sprwmja)(recoveredValue5)).spr_u25A4__u251A_();
         java.awt.Image recoveredValue7 = recoveredValue6;
         com.spire.presentation.packages.sprgeja recoveredValue13 = new com.spire.presentation.packages.sprgeja((float)(0.0F), (float)(0.0F), (float)(((float)((((java.awt.Image)(recoveredValue7)).getWidth((java.awt.image.ImageObserver)(null)))))), (float)(((float)((((java.awt.Image)(recoveredValue7)).getHeight((java.awt.image.ImageObserver)(null)))))));
         return (com.spire.presentation.packages.sprgeja)(recoveredValue13);
      }
      com.spire.presentation.packages.sprgeja recoveredValue19 = new com.spire.presentation.packages.sprgeja((float)(0.0F), (float)(0.0F), (float)(((float)((((com.spire.presentation.packages.sprgmja)(arg0)).spr_u222B__u00AC_())))), (float)(((float)((((com.spire.presentation.packages.sprgmja)(arg0)).spr_u2525__uFEFF__u2014_())))));
      return (com.spire.presentation.packages.sprgeja)(recoveredValue19);
   }


   public sprvdja(com.spire.presentation.packages.sprgmja arg0, com.spire.presentation.packages.sprpeja arg1) {
      com.spire.presentation.packages.sprpeja recoveredValue0 = ((com.spire.presentation.packages.sprpeja)(arg1)).spr_u215C__u2530_();
      this((com.spire.presentation.packages.sprgmja)(arg0), (int)(0), (com.spire.presentation.packages.sprpeja)(recoveredValue0));
      return;
   }

   public sprvdja(com.spire.presentation.packages.sprgmja arg0, int arg1) {
      com.spire.presentation.packages.sprgeja recoveredValue0 = com.spire.presentation.packages.sprvdja.spr_u257C__u232D__uFEFF__u2014_((com.spire.presentation.packages.sprgmja)(arg0));
      this((com.spire.presentation.packages.sprgmja)(arg0), (int)(arg1), (com.spire.presentation.packages.sprgeja)(recoveredValue0));
      return;
   }

   public sprvdja(com.spire.presentation.packages.sprgmja arg0, int arg1, com.spire.presentation.packages.sprgeja arg2) {
      this((com.spire.presentation.packages.sprgmja)(arg0), (int)(arg1), (com.spire.presentation.packages.sprgeja)(arg2), (com.spire.presentation.packages.sprrkja)(null));
      return;
   }

   private sprvdja(com.spire.presentation.packages.sprgmja arg0, int arg1, com.spire.presentation.packages.sprgeja arg2, com.spire.presentation.packages.sprrkja arg3) {
      super();
      com.spire.presentation.packages.sprgeja recoveredValue1 = new com.spire.presentation.packages.sprgeja();
      this.spr_u2031_ = recoveredValue1;
      this.spr_u2018_ = null;
      this.spr_u2019_ = null;
      this.spr_u203C_ = 3;
      this.spr_u2026_ = 0;
      this.spr_u00B6_ = 0;
      this.spr_u2020_ = 0;
      this.spr_u00A9_ = 0;
      if (!(arg0 != null)) {
         com.spire.presentation.packages.sprkyja recoveredValue4 = new com.spire.presentation.packages.sprkyja((java.lang.String)(("image")));
         throw recoveredValue4;
      }
      if (!(arg2 != null)) {
         com.spire.presentation.packages.sprkyja recoveredValue7 = new com.spire.presentation.packages.sprkyja((java.lang.String)(("image")));
         throw recoveredValue7;
      }
      boolean recoveredValue8 = ((com.spire.presentation.packages.sprgeja)(arg2)).spr_u250A__u2013_();
      if ((recoveredValue8 ? 1 : 0) != 0) {
         com.spire.presentation.packages.sprxlia recoveredValue12 = new com.spire.presentation.packages.sprxlia((java.lang.String)((com.spire.presentation.packages.sprvfk.spr_u2156__u201C_((java.lang.String)(("QSj\u0006q@>K{KqTg"))))));
         throw recoveredValue12;
      } else {
         com.spire.presentation.packages.sprgeja recoveredValue13 = com.spire.presentation.packages.sprvdja.spr_u257C__u232D__uFEFF__u2014_((com.spire.presentation.packages.sprgmja)(arg0));
         boolean recoveredValue14 = ((com.spire.presentation.packages.sprgeja)(recoveredValue13)).spr_u3004__u2521_((com.spire.presentation.packages.sprgeja)(arg2));
         if (!((recoveredValue14 ? 1 : 0) != 0)) {
            com.spire.presentation.packages.sprxlia recoveredValue18 = new com.spire.presentation.packages.sprxlia((java.lang.String)((com.spire.presentation.packages.sprvfk.spr_u2156__u201C_((java.lang.String)(("QSj\u0006q@>K{KqTg"))))));
            throw recoveredValue18;
         }
         java.lang.Class recoveredValue19 = com.spire.presentation.packages.sprkrja.class;
         long recoveredValue20 = (long)(arg1);
         boolean recoveredValue21 = com.spire.presentation.packages.sprjeq.spr_u258A__u2530_((java.lang.Class)(recoveredValue19), (long)(recoveredValue20));
         if (!((recoveredValue21 ? 1 : 0) != 0)) {
            com.spire.presentation.packages.sprutja recoveredValue25 = new com.spire.presentation.packages.sprutja((java.lang.String)((com.spire.presentation.packages.sprgpk.spr_u2156__u201C_((java.lang.String)(("?6)4\u0005+,!"))))));
            throw recoveredValue25;
         }
         com.spire.presentation.packages.sprgeja recoveredValue26 = ((com.spire.presentation.packages.sprvdja)(this)).spr_u2031_;
         ((com.spire.presentation.packages.sprgeja)(arg2)).spr_u2551__u232E__uFEFF__u2014_((com.spire.presentation.packages.sprgeja)(recoveredValue26));
         boolean recoveredValue27 = ((java.lang.Object)(arg0) instanceof com.spire.presentation.packages.sprvkja);
         if ((recoveredValue27 ? 1 : 0) == 0) {
            boolean recoveredValue28 = ((java.lang.Object)(arg0) instanceof com.spire.presentation.packages.sprznja);
            if ((recoveredValue28 ? 1 : 0) == 0) {
               java.lang.IllegalArgumentException recoveredValue32 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprvfk.spr_u2156__u201C_((java.lang.String)(("WK\u007fA{\u0006pCwRvCl\u0006\\OjK\u007fV>HqT>k{R\u007f@wJ{"))))));
               throw recoveredValue32;
            } else {
               com.spire.presentation.packages.sprznja recoveredValue33 = (com.spire.presentation.packages.sprznja)((java.lang.Object)(arg0));
               com.spire.presentation.packages.sprpeja recoveredValue34 = com.spire.presentation.packages.sprpeja.spr_u252C__u232E__uFEFF__u2014_((com.spire.presentation.packages.sprgeja)(arg2));
               com.spire.presentation.packages.sprvkja recoveredValue35 = this.spr_u25CD__u232D__uFEFF__u2014_((com.spire.presentation.packages.sprznja)(recoveredValue33), (com.spire.presentation.packages.sprpeja)(recoveredValue34));
               this.spr_u2018_ = recoveredValue35;
               this.spr_u201D_ = arg1;
               this.spr_u2019_ = arg3;
               return;
            }
         } else {
            com.spire.presentation.packages.sprvkja recoveredValue36 = (com.spire.presentation.packages.sprvkja)((java.lang.Object)(arg0));
            com.spire.presentation.packages.sprpeja recoveredValue37 = com.spire.presentation.packages.sprpeja.spr_u252C__u232E__uFEFF__u2014_((com.spire.presentation.packages.sprgeja)(arg2));
            com.spire.presentation.packages.sprvkja recoveredValue38 = ((com.spire.presentation.packages.sprvkja)(recoveredValue36)).spr_u2585__u322F__u20E0_((com.spire.presentation.packages.sprpeja)(recoveredValue37));
            this.spr_u2018_ = recoveredValue38;
            this.spr_u201D_ = arg1;
            this.spr_u2019_ = arg3;
            return;
         }
      }
   }

   public sprvdja(com.spire.presentation.packages.sprgmja arg0, com.spire.presentation.packages.sprpeja arg1, com.spire.presentation.packages.sprrkja arg2) {
      int recoveredValue3;
      joinrecoveredValue0: {
if (arg2 == null) {
         recoveredValue3 = (int)(0);
         break joinrecoveredValue0;
      } else {
         recoveredValue3 = (int)(4);
         break joinrecoveredValue0;
      }
      }
      com.spire.presentation.packages.sprpeja recoveredValue4 = ((com.spire.presentation.packages.sprpeja)(arg1)).spr_u215C__u2530_();
      this((com.spire.presentation.packages.sprgmja)(arg0), (int)(recoveredValue3), (com.spire.presentation.packages.sprpeja)(recoveredValue4), (com.spire.presentation.packages.sprrkja)(arg2));
      return;
   }

   private sprvdja(com.spire.presentation.packages.sprgmja arg0, int arg1, com.spire.presentation.packages.sprpeja arg2, com.spire.presentation.packages.sprrkja arg3) {
      com.spire.presentation.packages.sprgeja recoveredValue9 = new com.spire.presentation.packages.sprgeja((float)(((float)((((com.spire.presentation.packages.sprpeja)(arg2)).spr_u2546__uFEFF__u2014_())))), (float)(((float)((((com.spire.presentation.packages.sprpeja)(arg2)).spr_u3181_())))), (float)(((float)((((com.spire.presentation.packages.sprpeja)(arg2)).spr_u222B__u00AC_())))), (float)(((float)((((com.spire.presentation.packages.sprpeja)(arg2)).spr_u2525__uFEFF__u2014_())))));
      this((com.spire.presentation.packages.sprgmja)(arg0), (int)(arg1), (com.spire.presentation.packages.sprgeja)(recoveredValue9), (com.spire.presentation.packages.sprrkja)(arg3));
      return;
   }

   public sprvdja(com.spire.presentation.packages.sprgmja arg0) {
      this((com.spire.presentation.packages.sprgmja)(arg0), (int)(0));
      return;
   }

   public sprvdja(com.spire.presentation.packages.sprgmja arg0, com.spire.presentation.packages.sprgeja arg1, com.spire.presentation.packages.sprrkja arg2) {
      int recoveredValue3;
      joinrecoveredValue0: {
if (arg2 == null) {
         recoveredValue3 = (int)(0);
         break joinrecoveredValue0;
      } else {
         recoveredValue3 = (int)(4);
         break joinrecoveredValue0;
      }
      }
      com.spire.presentation.packages.sprgeja recoveredValue4 = ((com.spire.presentation.packages.sprgeja)(arg1)).spr_u215C__u2530_();
      this((com.spire.presentation.packages.sprgmja)(arg0), (int)(recoveredValue3), (com.spire.presentation.packages.sprgeja)(recoveredValue4), (com.spire.presentation.packages.sprrkja)(arg2));
      return;
   }

   public sprvdja(com.spire.presentation.packages.sprgmja arg0, int arg1, com.spire.presentation.packages.sprpeja arg2) {
      com.spire.presentation.packages.sprgeja recoveredValue9 = new com.spire.presentation.packages.sprgeja((float)(((float)((((com.spire.presentation.packages.sprpeja)(arg2)).spr_u2546__uFEFF__u2014_())))), (float)(((float)((((com.spire.presentation.packages.sprpeja)(arg2)).spr_u3181_())))), (float)(((float)((((com.spire.presentation.packages.sprpeja)(arg2)).spr_u222B__u00AC_())))), (float)(((float)((((com.spire.presentation.packages.sprpeja)(arg2)).spr_u2525__uFEFF__u2014_())))));
      this((com.spire.presentation.packages.sprgmja)(arg0), (int)(arg1), (com.spire.presentation.packages.sprgeja)(recoveredValue9));
      return;
   }

   public sprvdja(com.spire.presentation.packages.sprgmja arg0, com.spire.presentation.packages.sprgeja arg1) {
      com.spire.presentation.packages.sprgeja recoveredValue0 = ((com.spire.presentation.packages.sprgeja)(arg1)).spr_u215C__u2530_();
      this((com.spire.presentation.packages.sprgmja)(arg0), (int)(0), (com.spire.presentation.packages.sprgeja)(recoveredValue0));
      return;
   }

   private com.spire.presentation.packages.sprvkja spr_u25CD__u232D__uFEFF__u2014_(com.spire.presentation.packages.sprznja arg0, com.spire.presentation.packages.sprpeja arg1) {
      com.spire.presentation.packages.sprwmja recoveredValue0 = ((com.spire.presentation.packages.sprznja)(arg0)).spr_u25A0__u2339__uFEFF__u2014_();
      java.awt.Image recoveredValue1 = ((com.spire.presentation.packages.sprwmja)(recoveredValue0)).spr_u25A4__u251A_();
      java.awt.image.BufferedImage recoveredValue2 = (java.awt.image.BufferedImage)((java.lang.Object)(recoveredValue1));
      int recoveredValue3 = ((com.spire.presentation.packages.sprpeja)(arg1)).spr_u2546__uFEFF__u2014_();
      int recoveredValue4 = ((com.spire.presentation.packages.sprpeja)(arg1)).spr_u3181_();
      int recoveredValue5 = ((com.spire.presentation.packages.sprpeja)(arg1)).spr_u222B__u00AC_();
      int recoveredValue6 = ((com.spire.presentation.packages.sprpeja)(arg1)).spr_u2525__uFEFF__u2014_();
      java.awt.image.BufferedImage recoveredValue7 = com.spire.presentation.packages.sprpdga.spr_u232C__u2046__uFEFF__u2014_((java.awt.image.BufferedImage)(recoveredValue2), (int)(recoveredValue3), (int)(recoveredValue4), (int)(recoveredValue5), (int)(recoveredValue6));
      java.awt.image.BufferedImage recoveredValue8 = recoveredValue7;
      com.spire.presentation.packages.sprwmja recoveredValue16 = new com.spire.presentation.packages.sprwmja((java.awt.Image)(recoveredValue8), (java.awt.Image[])(null), (com.spire.presentation.packages.sprclja)((com.spire.presentation.packages.sprclja.spr_u250A__u233A__uFEFF__u2014_())), (float)(((float)((com.spire.presentation.packages.sprqbga.spr_u322E__u20DE__u2046__uFEFF__u2014_())))), (float)(((float)((com.spire.presentation.packages.sprqbga.spr_u322E__u20DE__u2046__uFEFF__u2014_())))), (com.spire.presentation.packages.sprauja)((com.spire.presentation.packages.sprauja.spr_u2528__u2511_())));
      com.spire.presentation.packages.sprwmja recoveredValue17 = recoveredValue16;
      com.spire.presentation.packages.sprvkja recoveredValue19 = new com.spire.presentation.packages.sprvkja((com.spire.presentation.packages.sprwmja)(recoveredValue17));
      return (com.spire.presentation.packages.sprvkja)(recoveredValue19);
   }
}
