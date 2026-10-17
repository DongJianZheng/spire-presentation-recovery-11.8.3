package com.spire.presentation.packages;

import java.awt.Color;
import java.awt.Point;
import java.awt.Rectangle;
import java.awt.Shape;
import java.awt.font.FontRenderContext;
import java.awt.geom.AffineTransform;
import java.awt.image.BufferedImage;
import java.util.ArrayList;
import java.util.Hashtable;

public abstract class sprutfa {
   public ArrayList spr_u2019_ = new ArrayList();
   public int spr_u00B6_;
   private Hashtable spr_u201C_ = new Hashtable();
   public int spr_u2018_ = -1;
   private int spr_u2020_;
   public static final int spr_u2026_ = 0;
   public static final int spr_u203C_ = 1;
   public int spr_u201D_ = -1;
   private int spr_u2031_;

   public void spr_u251E__u2020__uFEFF__u2014_/* $VF was: spr┞†﻿— */(Object object, int i) {
      if (object instanceof sprzwfa) {
         this.spr_u2554__u2021__uFEFF__u2014_/* $VF was: spr╔‡﻿— */((sprzwfa)object, i);
      } else if (object instanceof spreufa) {
         this.spr_u2449__u2021__uFEFF__u2014_/* $VF was: spr⑉‡﻿— */((spreufa)object, i);
      } else if (object instanceof sprfnfa) {
         this.spr_u253A__u2020__uFEFF__u2014_/* $VF was: spr┺†﻿— */((sprfnfa)object, i);
      } else {
         if (object instanceof sprzyfa) {
            this.spr_u2500__u2020__uFEFF__u2014_/* $VF was: spr─†﻿— */((sprzyfa)object, i);
         }
      }
   }

   public abstract void spr_u215B__u2021__uFEFF__u2014_/* $VF was: spr⅛‡﻿— */(Point[] apoint);

   public int spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() {
      return this.spr_u2031_;
   }

   public abstract void spr_u21A0__u2020__uFEFF__u2014_/* $VF was: spr↠†﻿— */(Color color);

   public abstract void spr_u232C__u2020__uFEFF__u2014_/* $VF was: spr⌬†﻿— */(BufferedImage bufferedimage, Rectangle rectangle, Rectangle rectangle1);

   public abstract void spr_u252E__u2021__uFEFF__u2014_/* $VF was: spr┮‡﻿— */(Shape shape);

   public abstract void spr_u2500__u2020__uFEFF__u2014_/* $VF was: spr─†﻿— */(sprzyfa sprzyfa, int i);

   public abstract void spr_uFE3B__u00B6_/* $VF was: spr︻¶ */();

   public abstract void spr_u2516__u2021__uFEFF__u2014_/* $VF was: spr┖‡﻿— */(Point[] apoint);

   public abstract void spr_u00A9__u2020__uFEFF__u2014_/* $VF was: spr©†﻿— */(sprqlfa sprqlfa, int i);

   public abstract void spr_u222D__u2013_/* $VF was: spr∭– */(int i);

   public abstract void spr_u2447__u2020__uFEFF__u2014_/* $VF was: spr⑇†﻿— */(int i, int j);

   public abstract void spr_uFEFF__u2014__u2020__uFEFF__u2014_/* $VF was: spr﻿—†﻿— */(int i);

   public abstract void spr_u232D__u2020__uFEFF__u2014_/* $VF was: spr⌭†﻿— */(Rectangle rectangle);

   public abstract void spr_u258D__u2021__uFEFF__u2014_/* $VF was: spr▍‡﻿— */(sprqlfa sprqlfa);

   public void spr_u2122__u2020__uFEFF__u2014_/* $VF was: spr™†﻿— */(Rectangle rectangle) {
      this.spr_u322B__u20E1__u2021__uFEFF__u2014_/* $VF was: spr㈫⃡‡﻿— */(rectangle.x, rectangle.y);
      this.spr_u2339__u2021__uFEFF__u2014_/* $VF was: spr⌹‡﻿— */(rectangle.width, rectangle.height);
   }

   public abstract void spr_u2527__u2021__uFEFF__u2014_/* $VF was: spr┧‡﻿— */(int i, int j);

   public abstract void spr_u253C__u2020__uFEFF__u2014_/* $VF was: spr┼†﻿— */(Point[][] apoint);

   public abstract void spr_u2506__u2021__uFEFF__u2014_/* $VF was: spr┆‡﻿— */(Point[][] apoint);

   public abstract void spr_u233A__u2020__uFEFF__u2014_/* $VF was: spr⌺†﻿— */(String[] astring, Point[] apoint, FontRenderContext fontrendercontext);

   public abstract void spr_u2545__u2515_/* $VF was: spr╅┕ */(int i);

   public void spr_u2476__u2020__uFEFF__u2014_/* $VF was: spr⑶†﻿— */(Object object) {
      int i = (Integer)this.spr_u201C_.get(object);
      this.spr_u215E__u2021__uFEFF__u2014_/* $VF was: spr⅞‡﻿— */(i).spr_u2020_ = this.spr_u258C__u2021__uFEFF__u2014_/* $VF was: spr▌‡﻿— */();
   }

   public abstract void spr_u322B__u20E1__u2021__uFEFF__u2014_/* $VF was: spr㈫⃡‡﻿— */(int i, int j);

   public abstract void spr_u244A__u2021__uFEFF__u2014_/* $VF was: spr⑊‡﻿— */(int i, int j);

   public void spr_u2503__u2522_/* $VF was: spr┃┢ */(int i, int j) {
      this.spr_u2031_ = i;
      this.spr_u2020_ = j;
   }

   public sprwcga spr_u215E__u2021__uFEFF__u2014_/* $VF was: spr⅞‡﻿— */(int i) {
      return (sprwcga)this.spr_u2019_.get(i - 1);
   }

   public abstract void spr_u25D0__u2021__uFEFF__u2014_/* $VF was: spr◐‡﻿— */(Point[] apoint);

   public abstract void spr_u2508__u2020__uFEFF__u2014_/* $VF was: spr┈†﻿— */(Rectangle rectangle, int i);

   public abstract void spr_u2449__u2021__uFEFF__u2014_/* $VF was: spr⑉‡﻿— */(spreufa spreufa, int i);

   public void spr_u2449__u2020__uFEFF__u2014_/* $VF was: spr⑉†﻿— */(int i) {
      this.spr_u215E__u2021__uFEFF__u2014_/* $VF was: spr⅞‡﻿— */(i).spr_u2020_ = this.spr_u258C__u2021__uFEFF__u2014_/* $VF was: spr▌‡﻿— */();
   }

   public abstract void spr_u2554__u2021__uFEFF__u2014_/* $VF was: spr╔‡﻿— */(sprzwfa sprzwfa, int i);

   public abstract void spr_u253A__u2020__uFEFF__u2014_/* $VF was: spr┺†﻿— */(sprfnfa sprfnfa, int i);

   public int spr_u253D__u2021__uFEFF__u2014_/* $VF was: spr┽‡﻿— */(Object object) {
      Object object1;
      if ((object1 = this.spr_u201C_.get(object)) != null) {
         return (Integer)object1;
      }

      int i = this.spr_u2019_.size() + 1;
      sprwcga sprwcga;
      (sprwcga = new sprwcga(object, i)).spr_u201C_ = this.spr_u258C__u2021__uFEFF__u2014_/* $VF was: spr▌‡﻿— */();
      this.spr_u2019_.add(sprwcga);
      this.spr_u201C_.put(object, new Integer(i));
      this.spr_u251E__u2020__uFEFF__u2014_/* $VF was: spr┞†﻿— */(object, i);
      return i;
   }

   public abstract void spr_u2243__u00AC_/* $VF was: spr≃¬ */();

   public sprutfa() {
      this.spr_u00B6_ = -1;
      this.spr_u2031_ = 0;
      this.spr_u2020_ = 0;
   }

   public void spr_u250E__u2021__uFEFF__u2014_/* $VF was: spr┎‡﻿— */(Rectangle rectangle) {
      this.spr_u25CD__u2021__uFEFF__u2014_/* $VF was: spr◍‡﻿— */(rectangle.x, rectangle.y);
      this.spr_u2527__u2021__uFEFF__u2014_/* $VF was: spr┧‡﻿— */(rectangle.width, rectangle.height);
   }

   public abstract void spr_u257E__u2021__uFEFF__u2014_/* $VF was: spr╾‡﻿— */();

   public abstract void spr_u215B__uFEFF__u2014_/* $VF was: spr⅛﻿— */();

   public abstract void spr_u2553__u2021__uFEFF__u2014_/* $VF was: spr╓‡﻿— */(Point[] apoint);

   public abstract void spr_u2515__u2021__uFEFF__u2014_/* $VF was: spr┕‡﻿— */(int[] aint);

   public void spr_u258C__u2513_() {
      int[] recoveredValue0 = this.spr_u2545__u2021__uFEFF__u2014_();
      ((com.spire.presentation.packages.sprutfa)(this)).spr_u2515__u2021__uFEFF__u2014_((int[])(recoveredValue0));
      return;
   }

   public abstract void spr_u2526__u2020__uFEFF__u2014_/* $VF was: spr┦†﻿— */(Point[] apoint, Color[] acolor, int[] aint);

   public void spr_uFE3C__u2020__uFEFF__u2014_/* $VF was: spr︼†﻿— */(Point point) {
      this.spr_u2031_ = point.x;
      this.spr_u2020_ = point.y;
   }

   public void spr_u2103__u2021__uFEFF__u2014_/* $VF was: spr℃‡﻿— */(Point[] apoint) {
      Point[] apoint2 = new Point[apoint.length / 2 * 3];
      boolean flag = true;
      Point[] apoint1 = apoint2;
      int i = this.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */();
      int j = this.spr_u3181_();
      int k = 0;
      int l = 0;

      for (int i1 = k; i1 < apoint.length; i1 = k) {
         Point point = apoint[k];
         k++;
         apoint1[l++] = new Point(i + (point.x - i) * 2 / 3, j + (point.y - j) * 2 / 3);
         i = apoint[k].x;
         j = apoint[k].y;
         apoint1[l++] = new Point(i + (point.x - i) * 2 / 3, j + (point.y - j) * 2 / 3);
         int k1 = l;
         int j1 = k++;
         l++;
         apoint1[k1] = apoint[j1];
      }

      this.spr_u25D0__u2021__uFEFF__u2014_/* $VF was: spr◐‡﻿— */(apoint1);
   }

   public abstract int spr_u258C__u2021__uFEFF__u2014_/* $VF was: spr▌‡﻿— */();

   public abstract void spr_u2509__u2021__uFEFF__u2014_/* $VF was: spr┉‡﻿— */(String s, Point point, FontRenderContext fontrendercontext);

   public abstract void spr_u2591__u2021__uFEFF__u2014_/* $VF was: spr░‡﻿— */(Rectangle rectangle);

   public abstract void spr_u25CD__u2021__uFEFF__u2014_/* $VF was: spr◍‡﻿— */(int i, int j);

   public int spr_u3181_() {
      return this.spr_u2020_;
   }

   public abstract void spr_u2532__u2021__uFEFF__u2014_/* $VF was: spr┲‡﻿— */(int i);

   public boolean spr_u322D__u20DF__u2021__uFEFF__u2014_/* $VF was: spr㈭⃟‡﻿— */(int i) {
      return false;
   }

   public abstract void spr_u25A7__u2021__uFEFF__u2014_/* $VF was: spr▧‡﻿— */(int i, int j);

   public abstract void spr_u2339__u2021__uFEFF__u2014_/* $VF was: spr⌹‡﻿— */(int i, int j);

   public abstract void spr_u251B__u2021__uFEFF__u2014_/* $VF was: spr┛‡﻿— */(int i, int j);

   public abstract void spr_u2529__u2020__uFEFF__u2014_/* $VF was: spr┩†﻿— */(AffineTransform affinetransform);

   private int[] spr_u2545__u2021__uFEFF__u2014_() {
      java.util.ArrayList recoveredValue0 = ((com.spire.presentation.packages.sprutfa)(this)).spr_u2019_;
      int recoveredValue1 = ((java.util.ArrayList)(recoveredValue0)).size();
      int recoveredValue2 = (recoveredValue1 + 1);
      int[] recoveredValue3 = new int[recoveredValue2];
      int[] recoveredValue4 = recoveredValue3;
      int recoveredValue5 = 0;
      java.util.ArrayList recoveredValue8 = new java.util.ArrayList((java.util.Collection)((((com.spire.presentation.packages.sprutfa)(this)).spr_u2019_)));
      java.util.ArrayList recoveredValue9 = recoveredValue8;
      java.util.Comparator recoveredValue10 = com.spire.presentation.packages.sprwcga.spr_u2026_;
      java.util.Collections.sort((java.util.List)(recoveredValue9), (java.util.Comparator)(recoveredValue10));
      int recoveredValue11 = 0;
      int recoveredValue12 = 1;
      int recoveredValue13 = 0;
      java.util.ArrayList recoveredValue14 = ((com.spire.presentation.packages.sprutfa)(this)).spr_u2019_;
      int recoveredValue15 = ((java.util.ArrayList)(recoveredValue14)).size();
      int recoveredValue16 = (recoveredValue15 + 1);
      com.spire.presentation.packages.sprwcga[] recoveredValue17 = new com.spire.presentation.packages.sprwcga[recoveredValue16];
      com.spire.presentation.packages.sprwcga[] recoveredValue18 = recoveredValue17;
      int recoveredValue19 = (int)(recoveredValue5);
      int recoveredValue20 = (int)(recoveredValue12);
      int recoveredValue21 = (int)(recoveredValue13);
      looprecoveredValue22: while (true) {
         java.util.ArrayList recoveredValue23 = ((com.spire.presentation.packages.sprutfa)(this)).spr_u2019_;
         int recoveredValue24 = ((java.util.ArrayList)(recoveredValue23)).size();
         int recoveredValue25 = (recoveredValue24 + 1);
         if (recoveredValue20 >= recoveredValue25) {
            int recoveredValue26 = (int)(recoveredValue20);
            int recoveredValue27 = (int)(recoveredValue20);
            looprecoveredValue28: while (true) {
               java.util.ArrayList recoveredValue29 = ((com.spire.presentation.packages.sprutfa)(this)).spr_u2019_;
               int recoveredValue30 = ((java.util.ArrayList)(recoveredValue29)).size();
               if (recoveredValue27 >= recoveredValue30) {
                  int recoveredValue31 = (int)(recoveredValue19);
                  int recoveredValue32 = (int)(recoveredValue21);
                  int recoveredValue33 = (int)(recoveredValue21);
                  looprecoveredValue34: while (true) {
                     java.util.ArrayList recoveredValue35 = ((com.spire.presentation.packages.sprutfa)(this)).spr_u2019_;
                     int recoveredValue36 = ((java.util.ArrayList)(recoveredValue35)).size();
                     if (recoveredValue33 >= recoveredValue36) {
                        return (int[])(recoveredValue4);
                     } else {
                        java.lang.Object recoveredValue37 = ((java.util.ArrayList)(recoveredValue9)).get((int)(recoveredValue32));
                        com.spire.presentation.packages.sprwcga recoveredValue38 = (com.spire.presentation.packages.sprwcga)(recoveredValue37);
                        com.spire.presentation.packages.sprwcga recoveredValue39 = recoveredValue38;
                        int recoveredValue40 = 0;
                        int recoveredValue41 = (int)(recoveredValue31);
                        int recoveredValue42 = (int)(recoveredValue40);
                        com.spire.presentation.packages.sprwcga[] recoveredValue43 = (com.spire.presentation.packages.sprwcga[])(recoveredValue18);
                        looprecoveredValue44: while (true) {
                           com.spire.presentation.packages.sprwcga recoveredValue45 = recoveredValue43[recoveredValue42];
                           if (((java.lang.Object)(recoveredValue45)) != ((java.lang.Object)(recoveredValue39))) {
                              int recoveredValue46 = recoveredValue42 + (1);
                              int recoveredValue47 = (int)(recoveredValue41);
                              int recoveredValue48 = (int)(recoveredValue46);
                              com.spire.presentation.packages.sprwcga[] recoveredValue49 = (com.spire.presentation.packages.sprwcga[])(recoveredValue18);
                              recoveredValue41 = recoveredValue47;
                              recoveredValue42 = recoveredValue48;
                              recoveredValue43 = recoveredValue49;
                              continue looprecoveredValue44;
                           } else {
                              int recoveredValue50 = ((com.spire.presentation.packages.sprwcga)(recoveredValue39)).spr_u2020_;
                              int recoveredValue51 = (recoveredValue50 + recoveredValue41);
                              int recoveredValue52 = ((com.spire.presentation.packages.sprwcga)(recoveredValue39)).spr_u2018_;
                              int recoveredValue53 = recoveredValue41 + (1);
                              ((com.spire.presentation.packages.sprutfa)(this)).spr_u25A7__u2021__uFEFF__u2014_((int)(recoveredValue51), (int)(recoveredValue52));
                              ((java.lang.Object[])(recoveredValue18))[recoveredValue42] = null;
                              int recoveredValue54 = recoveredValue32 + (1);
                              int recoveredValue55 = (int)(recoveredValue53);
                              int recoveredValue56 = (int)(recoveredValue54);
                              int recoveredValue57 = (int)(recoveredValue54);
                              recoveredValue31 = recoveredValue55;
                              recoveredValue32 = recoveredValue56;
                              recoveredValue33 = recoveredValue57;
                              continue looprecoveredValue34;
                           }
                        }
                     }
                  }
               } else {
                  com.spire.presentation.packages.sprwcga recoveredValue58 = ((com.spire.presentation.packages.sprutfa)(this)).spr_u215E__u2021__uFEFF__u2014_((int)(recoveredValue26));
                  com.spire.presentation.packages.sprwcga recoveredValue59 = recoveredValue58;
                  int recoveredValue60 = 0;
                  int recoveredValue61 = (int)(recoveredValue60);
                  com.spire.presentation.packages.sprwcga[] recoveredValue62 = (com.spire.presentation.packages.sprwcga[])(recoveredValue18);
                  looprecoveredValue63: while (true) {
                     com.spire.presentation.packages.sprwcga recoveredValue64 = recoveredValue62[recoveredValue61];
                     if (recoveredValue64 != null) {
                        int recoveredValue65 = recoveredValue61 + (1);
                        int recoveredValue66 = (int)(recoveredValue65);
                        com.spire.presentation.packages.sprwcga[] recoveredValue67 = (com.spire.presentation.packages.sprwcga[])(recoveredValue18);
                        recoveredValue61 = recoveredValue66;
                        recoveredValue62 = recoveredValue67;
                        continue looprecoveredValue63;
                     } else {
                        ((java.lang.Object[])(recoveredValue18))[recoveredValue61] = recoveredValue59;
                        int recoveredValue68 = ((com.spire.presentation.packages.sprwcga)(recoveredValue59)).spr_u2018_;
                        int recoveredValue69 = (recoveredValue61 + 1);
                        recoveredValue4[recoveredValue68] = recoveredValue69;
                        int recoveredValue70 = recoveredValue26 + (1);
                        int recoveredValue71 = (int)(recoveredValue70);
                        int recoveredValue72 = (int)(recoveredValue70);
                        recoveredValue26 = recoveredValue71;
                        recoveredValue27 = recoveredValue72;
                        continue looprecoveredValue28;
                     }
                  }
               }
            }
         } else {
            int recoveredValue73 = ((java.util.ArrayList)(recoveredValue9)).size();
            if (recoveredValue21 >= recoveredValue73) {
               int recoveredValue74 = (int)(recoveredValue20);
               int recoveredValue75 = (int)(recoveredValue20);
               looprecoveredValue76: while (true) {
                  java.util.ArrayList recoveredValue77 = ((com.spire.presentation.packages.sprutfa)(this)).spr_u2019_;
                  int recoveredValue78 = ((java.util.ArrayList)(recoveredValue77)).size();
                  if (recoveredValue75 >= recoveredValue78) {
                     int recoveredValue79 = (int)(recoveredValue19);
                     int recoveredValue80 = (int)(recoveredValue21);
                     int recoveredValue81 = (int)(recoveredValue21);
                     looprecoveredValue82: while (true) {
                        java.util.ArrayList recoveredValue83 = ((com.spire.presentation.packages.sprutfa)(this)).spr_u2019_;
                        int recoveredValue84 = ((java.util.ArrayList)(recoveredValue83)).size();
                        if (recoveredValue81 >= recoveredValue84) {
                           return (int[])(recoveredValue4);
                        } else {
                           java.lang.Object recoveredValue85 = ((java.util.ArrayList)(recoveredValue9)).get((int)(recoveredValue80));
                           com.spire.presentation.packages.sprwcga recoveredValue86 = (com.spire.presentation.packages.sprwcga)(recoveredValue85);
                           com.spire.presentation.packages.sprwcga recoveredValue87 = recoveredValue86;
                           int recoveredValue88 = 0;
                           int recoveredValue89 = (int)(recoveredValue79);
                           int recoveredValue90 = (int)(recoveredValue88);
                           com.spire.presentation.packages.sprwcga[] recoveredValue91 = (com.spire.presentation.packages.sprwcga[])(recoveredValue18);
                           looprecoveredValue92: while (true) {
                              com.spire.presentation.packages.sprwcga recoveredValue93 = recoveredValue91[recoveredValue90];
                              if (((java.lang.Object)(recoveredValue93)) != ((java.lang.Object)(recoveredValue87))) {
                                 int recoveredValue94 = recoveredValue90 + (1);
                                 int recoveredValue95 = (int)(recoveredValue89);
                                 int recoveredValue96 = (int)(recoveredValue94);
                                 com.spire.presentation.packages.sprwcga[] recoveredValue97 = (com.spire.presentation.packages.sprwcga[])(recoveredValue18);
                                 recoveredValue89 = recoveredValue95;
                                 recoveredValue90 = recoveredValue96;
                                 recoveredValue91 = recoveredValue97;
                                 continue looprecoveredValue92;
                              } else {
                                 int recoveredValue98 = ((com.spire.presentation.packages.sprwcga)(recoveredValue87)).spr_u2020_;
                                 int recoveredValue99 = (recoveredValue98 + recoveredValue89);
                                 int recoveredValue100 = ((com.spire.presentation.packages.sprwcga)(recoveredValue87)).spr_u2018_;
                                 int recoveredValue101 = recoveredValue89 + (1);
                                 ((com.spire.presentation.packages.sprutfa)(this)).spr_u25A7__u2021__uFEFF__u2014_((int)(recoveredValue99), (int)(recoveredValue100));
                                 ((java.lang.Object[])(recoveredValue18))[recoveredValue90] = null;
                                 int recoveredValue102 = recoveredValue80 + (1);
                                 int recoveredValue103 = (int)(recoveredValue101);
                                 int recoveredValue104 = (int)(recoveredValue102);
                                 int recoveredValue105 = (int)(recoveredValue102);
                                 recoveredValue79 = recoveredValue103;
                                 recoveredValue80 = recoveredValue104;
                                 recoveredValue81 = recoveredValue105;
                                 continue looprecoveredValue82;
                              }
                           }
                        }
                     }
                  } else {
                     com.spire.presentation.packages.sprwcga recoveredValue106 = ((com.spire.presentation.packages.sprutfa)(this)).spr_u215E__u2021__uFEFF__u2014_((int)(recoveredValue74));
                     com.spire.presentation.packages.sprwcga recoveredValue107 = recoveredValue106;
                     int recoveredValue108 = 0;
                     int recoveredValue109 = (int)(recoveredValue108);
                     com.spire.presentation.packages.sprwcga[] recoveredValue110 = (com.spire.presentation.packages.sprwcga[])(recoveredValue18);
                     looprecoveredValue111: while (true) {
                        com.spire.presentation.packages.sprwcga recoveredValue112 = recoveredValue110[recoveredValue109];
                        if (recoveredValue112 != null) {
                           int recoveredValue113 = recoveredValue109 + (1);
                           int recoveredValue114 = (int)(recoveredValue113);
                           com.spire.presentation.packages.sprwcga[] recoveredValue115 = (com.spire.presentation.packages.sprwcga[])(recoveredValue18);
                           recoveredValue109 = recoveredValue114;
                           recoveredValue110 = recoveredValue115;
                           continue looprecoveredValue111;
                        } else {
                           ((java.lang.Object[])(recoveredValue18))[recoveredValue109] = recoveredValue107;
                           int recoveredValue116 = ((com.spire.presentation.packages.sprwcga)(recoveredValue107)).spr_u2018_;
                           int recoveredValue117 = (recoveredValue109 + 1);
                           recoveredValue4[recoveredValue116] = recoveredValue117;
                           int recoveredValue118 = recoveredValue74 + (1);
                           int recoveredValue119 = (int)(recoveredValue118);
                           int recoveredValue120 = (int)(recoveredValue118);
                           recoveredValue74 = recoveredValue119;
                           recoveredValue75 = recoveredValue120;
                           continue looprecoveredValue76;
                        }
                     }
                  }
               }
            } else {
               com.spire.presentation.packages.sprwcga recoveredValue121 = ((com.spire.presentation.packages.sprutfa)(this)).spr_u215E__u2021__uFEFF__u2014_((int)(recoveredValue20));
               com.spire.presentation.packages.sprwcga recoveredValue122 = recoveredValue121;
               java.lang.Object recoveredValue123 = ((java.util.ArrayList)(recoveredValue9)).get((int)(recoveredValue21));
               com.spire.presentation.packages.sprwcga recoveredValue124 = (com.spire.presentation.packages.sprwcga)(recoveredValue123);
               com.spire.presentation.packages.sprwcga recoveredValue125 = recoveredValue124;
               int recoveredValue126 = ((com.spire.presentation.packages.sprwcga)(recoveredValue122)).spr_u201C_;
               int recoveredValue127 = ((com.spire.presentation.packages.sprwcga)(recoveredValue125)).spr_u2020_;
               if (recoveredValue126 >= recoveredValue127) {
                  int recoveredValue128 = 1;
                  int recoveredValue129 = (int)(recoveredValue19);
                  int recoveredValue130 = (int)(recoveredValue128);
                  com.spire.presentation.packages.sprwcga[] recoveredValue131 = (com.spire.presentation.packages.sprwcga[])(recoveredValue18);
                  looprecoveredValue132: while (true) {
                     com.spire.presentation.packages.sprwcga recoveredValue133 = recoveredValue131[recoveredValue130];
                     if (((java.lang.Object)(recoveredValue133)) != ((java.lang.Object)(recoveredValue125))) {
                        int recoveredValue134 = recoveredValue130 + (1);
                        int recoveredValue135 = (int)(recoveredValue129);
                        int recoveredValue136 = (int)(recoveredValue134);
                        com.spire.presentation.packages.sprwcga[] recoveredValue137 = (com.spire.presentation.packages.sprwcga[])(recoveredValue18);
                        recoveredValue129 = recoveredValue135;
                        recoveredValue130 = recoveredValue136;
                        recoveredValue131 = recoveredValue137;
                        continue looprecoveredValue132;
                     } else {
                        int recoveredValue138 = ((com.spire.presentation.packages.sprwcga)(recoveredValue125)).spr_u2020_;
                        int recoveredValue139 = (recoveredValue138 + recoveredValue129);
                        int recoveredValue140 = ((com.spire.presentation.packages.sprwcga)(recoveredValue125)).spr_u2018_;
                        int recoveredValue141 = recoveredValue129 + (1);
                        ((com.spire.presentation.packages.sprutfa)(this)).spr_u25A7__u2021__uFEFF__u2014_((int)(recoveredValue139), (int)(recoveredValue140));
                        ((java.lang.Object[])(recoveredValue18))[recoveredValue130] = null;
                        int recoveredValue142 = recoveredValue21 + (1);
                        int recoveredValue143 = (int)(recoveredValue141);
                        int recoveredValue144 = (int)(recoveredValue20);
                        int recoveredValue145 = (int)(recoveredValue142);
                        recoveredValue19 = recoveredValue143;
                        recoveredValue20 = recoveredValue144;
                        recoveredValue21 = recoveredValue145;
                        continue looprecoveredValue22;
                     }
                  }
               } else {
                  int recoveredValue146 = 1;
                  int recoveredValue147 = recoveredValue20 + (1);
                  int recoveredValue148 = (int)(recoveredValue146);
                  com.spire.presentation.packages.sprwcga[] recoveredValue149 = (com.spire.presentation.packages.sprwcga[])(recoveredValue18);
                  looprecoveredValue150: while (true) {
                     com.spire.presentation.packages.sprwcga recoveredValue151 = recoveredValue149[recoveredValue148];
                     if (recoveredValue151 != null) {
                        int recoveredValue152 = recoveredValue148 + (1);
                        int recoveredValue153 = (int)(recoveredValue152);
                        com.spire.presentation.packages.sprwcga[] recoveredValue154 = (com.spire.presentation.packages.sprwcga[])(recoveredValue18);
                        recoveredValue148 = recoveredValue153;
                        recoveredValue149 = recoveredValue154;
                        continue looprecoveredValue150;
                     } else {
                        ((java.lang.Object[])(recoveredValue18))[recoveredValue148] = recoveredValue122;
                        int recoveredValue155 = ((com.spire.presentation.packages.sprwcga)(recoveredValue122)).spr_u2018_;
                        recoveredValue4[recoveredValue155] = recoveredValue148;
                        int recoveredValue156 = (int)(recoveredValue19);
                        int recoveredValue157 = (int)(recoveredValue147);
                        int recoveredValue158 = (int)(recoveredValue21);
                        recoveredValue19 = recoveredValue156;
                        recoveredValue20 = recoveredValue157;
                        recoveredValue21 = recoveredValue158;
                        continue looprecoveredValue22;
                     }
                  }
               }
            }
         }
      }
   }
}
