package com.spire.presentation.packages;

import java.util.ArrayList;
import java.util.List;

public class sprgos {
   private sprubs spr_u00AE_;
   private boolean spr_u00A9_;
   private sprwvn spr_u2019_;
   private static final int spr_u00B6_ = 90;
   private boolean spr_u201C_;
   private sprsuja spr_u2018_;
   private boolean spr_u2020_;
   private ArrayList spr_u2026_ = null;
   private boolean spr_u203C_;
   private sprubs spr_u201D_;
   private double spr_u2031_;

   public int[] spr_u203B__u2516_/* $VF was: spr※┖ */() {
      return sprsgq.spr_u232C__u2527_/* $VF was: spr⌬┧ */().spr_u2542__u2530_/* $VF was: spr╂┰ */(this.spr_u2019_.toArray());
   }

   public void spr_u253E__u2546_/* $VF was: spr┾╆ */(boolean i, boolean j) {
      this.spr_u203C_ = (boolean)i;
      this.spr_u00A9_ = (boolean)j;
   }

   public sprsuja spr_u2593__u2546_/* $VF was: spr▓╆ */(double d0, double d1, double d2, double d3, double d4, double d5) {
      return this.spr_u244A__u2546_/* $VF was: spr⑊╆ */(d0, d1, d2, d3, d4, d5, (byte)2);
   }

   public void spr_u2022__u2546_/* $VF was: spr•╆ */(double d0, boolean i) {
      sprgos sprgos;
      if (i) {
         sprgos = this;
         this.spr_u2031_ += d0;
      } else {
         sprgos = this;
         this.spr_u2031_ = d0;
      }

      while (sprgos.spr_u2031_ > 360.0) {
         sprgos = this;
         this.spr_u2031_ -= 360.0;
      }

      for (sprgos sprgosx = this; sprgosx.spr_u2031_ < -360.0; this.spr_u2031_ += 360.0) {
         sprgosx = this;
      }
   }

   public void spr_u2539__u2546_/* $VF was: spr┹╆ */(double d0, double d1) {
      this.spr_u2018_ = new sprsuja((float)d0, (float)d1);
   }

   public sprgos() {
      this.spr_u2019_ = null;
      this.spr_u201C_ = true;
      this.spr_u2018__u2547_/* $VF was: spr‘╇ */();
      this.spr_u2517__u2546_/* $VF was: spr┗╆ */();
   }

      public void spr_u2156__u2515_(com.spire.presentation.packages.sprsuja arg0, com.spire.presentation.packages.sprsuja arg1, com.spire.presentation.packages.sprsuja arg2, com.spire.presentation.packages.sprsuja arg3) {
      float recoveredValue0 = ((com.spire.presentation.packages.sprsuja)(arg0)).spr_u2546__uFEFF__u2014_();
      double recoveredValue1 = (double)(recoveredValue0);
      float recoveredValue2 = ((com.spire.presentation.packages.sprsuja)(arg0)).spr_u3181_();
      double recoveredValue3 = (double)(recoveredValue2);
      float recoveredValue4 = ((com.spire.presentation.packages.sprsuja)(arg1)).spr_u2546__uFEFF__u2014_();
      double recoveredValue5 = (double)(recoveredValue4);
      float recoveredValue6 = ((com.spire.presentation.packages.sprsuja)(arg1)).spr_u3181_();
      double recoveredValue7 = (double)(recoveredValue6);
      float recoveredValue8 = ((com.spire.presentation.packages.sprsuja)(arg2)).spr_u2546__uFEFF__u2014_();
      double recoveredValue9 = (double)(recoveredValue8);
      float recoveredValue10 = ((com.spire.presentation.packages.sprsuja)(arg2)).spr_u3181_();
      double recoveredValue11 = (double)(recoveredValue10);
      float recoveredValue12 = ((com.spire.presentation.packages.sprsuja)(arg3)).spr_u2546__uFEFF__u2014_();
      double recoveredValue13 = (double)(recoveredValue12);
      float recoveredValue14 = ((com.spire.presentation.packages.sprsuja)(arg3)).spr_u3181_();
      double recoveredValue15 = (double)(recoveredValue14);
      ((com.spire.presentation.packages.sprgos)(this)).spr_u2532__u2546_((double)(recoveredValue1), (double)(recoveredValue3), (double)(recoveredValue5), (double)(recoveredValue7), (double)(recoveredValue9), (double)(recoveredValue11), (double)(recoveredValue13), (double)(recoveredValue15));
      return;
   }


   public sprsuja[] spr_u258D__u2515_/* $VF was: spr▍┕ */() {
      ArrayList arraylist = this.spr_u2026_;
      sprsuja[] asprsuja = new sprsuja[0];
      boolean flag = true;
      return (sprsuja[])(sprsuja[])arraylist.toArray(asprsuja);
   }

   public void spr_u2514__u2546_/* $VF was: spr└╆ */(double d0, double d1, boolean i) {
      if (i) {
         this.spr_u201D_ = new sprubs(this.spr_u201D_.spr_u2595__u253E_/* $VF was: spr▕┾ */() * d0, this.spr_u201D_.spr_u3180__u253D_/* $VF was: sprㆀ┽ */() * d1);
      } else {
         this.spr_u201D_ = new sprubs(d0, d1);
      }
   }

   public sprgos(sprdrja sprdrja, float f) {
      super();
      int j = 0;
      this.spr_u2026_ = null;
      this.spr_u2019_ = null;
      this.spr_u201C_ = true;
      this.spr_u2018__u2547_/* $VF was: spr‘╇ */();
      this.spr_u2517__u2546_/* $VF was: spr┗╆ */();

      for (int a = 0; j < sprdrja.spr_u2528__u2519_/* $VF was: spr┨┙ */(); j = a) {
         sprsuja sprsuja = sprdrja.spr_u258D__u2515_/* $VF was: spr▍┕ */()[a].spr_u215C__u2530_/* $VF was: spr⅜┰ */();
         this.spr_u2019_.add(sprdrja.spr_u203B__u2516_/* $VF was: spr※┖ */()[a] & 255);
         ArrayList arraylist = this.spr_u2026_;
         float f1 = sprsuja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() * f;
         float f2 = sprsuja.spr_u3181_();
         a++;
         arraylist.add(new sprsuja(f1, f2 * f));
      }
   }

   public int spr_u2528__u2519_/* $VF was: spr┨┙ */() {
      return this.spr_u2026_.size();
   }

   public void spr_u2018__u2547_/* $VF was: spr‘╇ */() {
      this.spr_u00AE_ = new sprubs(0.0, 0.0);
      this.spr_u201D_ = new sprubs(1.0, 1.0);
      this.spr_u2031_ = 0.0;
      this.spr_u253E__u2546_/* $VF was: spr┾╆ */(false, false);
      this.spr_u2018_ = new sprsuja(0.0F, 0.0F);
   }

   public void spr_u2517__u2546_/* $VF was: spr┗╆ */() {
      this.spr_u2026_ = new ArrayList();
      this.spr_u2019_ = new sprwvn();
      this.spr_u2020_ = false;
   }

   public void spr_u2532__u2546_/* $VF was: spr┲╆ */(double d0, double d1, double d2, double d3, double d4, double d5, double d6, double d7) {
      this.spr_u2026_.add(new sprsuja((float)d0, (float)d1));
      this.spr_u2026_.add(new sprsuja((float)d2, (float)d3));
      this.spr_u2026_.add(new sprsuja((float)d4, (float)d5));
      this.spr_u2026_.add(new sprsuja((float)d6, (float)d7));
      this.spr_u25A1__u2546_/* $VF was: spr□╆ */();
      this.spr_u2019_.add(sprxos.spr_u201D_);
      this.spr_u2019_.add(sprxos.spr_u201D_);
      this.spr_u2019_.add(sprxos.spr_u201D_);
   }

      public void spr_u2157__u2508_(com.spire.presentation.packages.sprsuja arg0, com.spire.presentation.packages.sprsuja arg1) {
      float recoveredValue0 = ((com.spire.presentation.packages.sprsuja)(arg0)).spr_u2546__uFEFF__u2014_();
      double recoveredValue1 = (double)(recoveredValue0);
      float recoveredValue2 = ((com.spire.presentation.packages.sprsuja)(arg0)).spr_u3181_();
      double recoveredValue3 = (double)(recoveredValue2);
      float recoveredValue4 = ((com.spire.presentation.packages.sprsuja)(arg1)).spr_u2546__uFEFF__u2014_();
      double recoveredValue5 = (double)(recoveredValue4);
      float recoveredValue6 = ((com.spire.presentation.packages.sprsuja)(arg1)).spr_u3181_();
      double recoveredValue7 = (double)(recoveredValue6);
      ((com.spire.presentation.packages.sprgos)(this)).spr_u2026__u2547_((double)(recoveredValue1), (double)(recoveredValue3), (double)(recoveredValue5), (double)(recoveredValue7));
      return;
   }


   public sprsuja spr_u232D__u2546_/* $VF was: spr⌭╆ */(double d0, double d1, double d2, double d3, double d4, double d5) {
      return this.spr_u244A__u2546_/* $VF was: spr⑊╆ */(d0, d1, d2, d3, d4, d5, (byte)1);
   }

   public boolean spr_u2327__u2546_/* $VF was: spr⌧╆ */() {
      return this.spr_u201C_;
   }

   public void spr_u2446__u2546_/* $VF was: spr⑆╆ */(boolean i) {
      this.spr_u201C_ = (boolean)i;
   }

   public void spr_u2512__u2515_/* $VF was: spr┒┕ */() {
      this.spr_u2020_ = false;
      if (this.spr_u2019_.size() > 0) {
         this.spr_u2019_.set(this.spr_u2019_.size() - 1, Integer.parseInt(this.spr_u2019_.get(this.spr_u2019_.size() - 1).toString()) | sprxos.spr_u2026_.spr_u2540_/* $VF was: spr╀ */());
      }
   }

   public void spr_u222F__u2546_/* $VF was: spr∯╆ */(double d0, double d1, boolean i) {
      if (i) {
         this.spr_u00AE_ = sprubs.spr_u06E9__u2543_/* $VF was: spr۩╃ */(this.spr_u00AE_, new sprubs(d0, d1));
      } else {
         this.spr_u00AE_ = new sprubs(d0, d1);
      }
   }

   public void spr_u2326__u2546_/* $VF was: spr⌦╆ */() {
      int a;
      if ((a = this.spr_u2026_.size()) >= 1) {
         ArrayList arraylist = new ArrayList();
         sprwvn sprwvn = new sprwvn();
         sprsuja sprsuja = new sprsuja(0.0F, 0.0F);
         int j = 0;
         int k = 0;
         int l = j;

         while (l < a) {
            if ((Integer.parseInt(this.spr_u2019_.get(j).toString()) & sprxos.spr_u201D_.spr_u2540_/* $VF was: spr╀ */()) < 3) {
               arraylist.add(this.spr_u2026_.get(j));
               sprwvn.add(this.spr_u2019_.get(j));
               sprsuja = (sprsuja)this.spr_u2026_.get(j++);
               l = j;
            } else {
               k = 1;
               if (j + 2 < a) {
                  sprpgs ax = new sprpgs();
                  ax.spr_u2446__u2546_/* $VF was: spr⑆╆ */(this.spr_u201C_);
                  ArrayList[] aarraylist1 = new ArrayList[1];
                  boolean flag = true;
                  aarraylist1[0] = arraylist;
                  ArrayList[] aarraylist = aarraylist1;
                  ax.spr_u25A1__u2547_/* $VF was: spr□╇ */(sprsuja, (sprsuja)this.spr_u2026_.get(j), (sprsuja)this.spr_u2026_.get(j + 1), (sprsuja)this.spr_u2026_.get(j + 2), aarraylist);
                  arraylist = aarraylist[0];
                  sprsuja = (sprsuja)this.spr_u2026_.get(j + 2);
                  sprwvn sprwvnx = sprwvn;

                  while (sprwvnx.size() < arraylist.size()) {
                     sprwvnx = sprwvn;
                     sprwvn.add(sprxos.spr_u2018_);
                  }

                  if ((Integer.parseInt(this.spr_u2019_.get(j + 2).toString()) & sprxos.spr_u2026_.spr_u2540_/* $VF was: spr╀ */()) == sprxos.spr_u2026_.spr_u2540_/* $VF was: spr╀ */()) {
                     sprwvn.set(sprwvn.size() - 1, sprxos.spr_u2026_.spr_u2540_/* $VF was: spr╀ */() | sprxos.spr_u2018_.spr_u2540_/* $VF was: spr╀ */());
                  }
               }

               j += 3;
               l = j;
            }
         }

         if (k != 0) {
            this.spr_u2026_.clear();
            this.spr_u2019_.clear();
            this.spr_u2026_ = arraylist;
            this.spr_u2019_ = sprwvn;
         }
      }
   }

   public void spr_u215D__u2122_/* $VF was: spr⅝™ */() {
      this.spr_u2517__u2546_/* $VF was: spr┗╆ */();
   }

   public void spr_u2157__u2519_/* $VF was: spr⅗┙ */(sprsuja[] asprsuja) {
      int a;
      if ((a = asprsuja.length - 1) > 0) {
         float f2 = 0.16666F;
         this.spr_u2026_.add(asprsuja[0]);
         this.spr_u25A1__u2546_/* $VF was: spr□╆ */();
         this.spr_u2026_
            .add(
               new sprsuja(
                  asprsuja[0].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + (asprsuja[1].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() - asprsuja[0].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */()) * f2,
                  asprsuja[0].spr_u3181_() + (asprsuja[1].spr_u3181_() - asprsuja[0].spr_u3181_()) * f2
               )
            );
         this.spr_u2019_.add(sprxos.spr_u201D_);
         int ax = 1;

         for (int k = ax; k < a; k = ax) {
            float axx = (
                  asprsuja[ax].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */()
                     + asprsuja[ax + 1].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */()
                     - (asprsuja[ax - 1].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + asprsuja[ax].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */())
               )
               * f2;
            float axxx = (asprsuja[ax].spr_u3181_() + asprsuja[ax + 1].spr_u3181_() - (asprsuja[ax - 1].spr_u3181_() + asprsuja[ax].spr_u3181_())) * f2;
            this.spr_u2026_.add(new sprsuja(asprsuja[ax].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() - axx, asprsuja[ax].spr_u3181_() - axxx));
            this.spr_u2026_.add(new sprsuja(asprsuja[ax].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), asprsuja[ax].spr_u3181_()));
            this.spr_u2026_.add(new sprsuja(asprsuja[ax].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + axx, asprsuja[ax].spr_u3181_() + axxx));
            this.spr_u2019_.add(sprxos.spr_u201D_);
            this.spr_u2019_.add(sprxos.spr_u201D_);
            ax++;
            this.spr_u2019_.add(sprxos.spr_u201D_);
         }

         this.spr_u2026_
            .add(
               new sprsuja(
                  asprsuja[a].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + (asprsuja[a - 1].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() - asprsuja[a].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */()) * f2,
                  asprsuja[a].spr_u3181_() + (asprsuja[a - 1].spr_u3181_() - asprsuja[a].spr_u3181_()) * f2
               )
            );
         this.spr_u2019_.add(sprxos.spr_u201D_);
         this.spr_u2026_.add(asprsuja[a]);
         this.spr_u2019_.add(sprxos.spr_u201D_);
      }
   }

   public void spr_u2042__u2546_/* $VF was: spr⁂╆ */(String s, sprlsja sprlsja, int i, double d0, sprgvja sprgvja, sprvjja sprvjja) {
   }

   public sprgeja spr_u2122__u2013_/* $VF was: spr™– */() {
      if (this.spr_u2026_.size() == 0) {
         return new sprgeja();
      }

      float f = Float.MAX_VALUE;
      float f1 = -Float.MAX_VALUE;
      float f2 = Float.MAX_VALUE;
      float f3 = -Float.MAX_VALUE;

      int a;
      for (int j = a = 0; j < this.spr_u2026_.size(); j = ++a) {
         sprsuja ax;
         if ((ax = (sprsuja)this.spr_u2026_.get(a)).spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() < f) {
            f = ax.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */();
         }

         if (ax.spr_u3181_() < f2) {
            f2 = ax.spr_u3181_();
         }

         if (ax.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() > f1) {
            f1 = ax.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */();
         }

         if (ax.spr_u3181_() > f3) {
            f3 = ax.spr_u3181_();
         }
      }

      return new sprgeja(f, f2, Math.abs(f1 - f), Math.abs(f3 - f2));
   }

   public void spr_u201D__u2546_/* $VF was: spr”╆ */() {
      sprsuja sprsuja = new sprsuja(
         (float)(this.spr_u2018_.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() * this.spr_u201D_.spr_u2595__u253E_/* $VF was: spr▕┾ */()),
         (float)(this.spr_u2018_.spr_u3181_() * this.spr_u201D_.spr_u3180__u253D_/* $VF was: sprㆀ┽ */())
      );
      int i = (byte)(this.spr_u203C_ ? -1 : 1);
      int j = (byte)(this.spr_u00A9_ ? -1 : 1);
      double a = Math.cos(this.spr_u2031_ * Math.PI / 180.0);
      double d1 = Math.sin(this.spr_u2031_ * Math.PI / 180.0);

      int ax;
      for (int l = ax = 0; l < this.spr_u2026_.size(); l = ax) {
         sprsuja axx;
         sprsuja sprsujax = axx = (sprsuja)this.spr_u2026_.get(ax);
         axx.spr_u25A0__u253F_/* $VF was: spr■┿ */(
            (float)(
               this.spr_u2018_.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */()
                  + (axx.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() - this.spr_u2018_.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */()) * this.spr_u201D_.spr_u2595__u253E_/* $VF was: spr▕┾ */() * i
            )
         );
         sprsujax.spr_u2514__u253F_/* $VF was: spr└┿ */((float)(this.spr_u2018_.spr_u3181_() + (axx.spr_u3181_() - this.spr_u2018_.spr_u3181_()) * this.spr_u201D_.spr_u3180__u253D_/* $VF was: sprㆀ┽ */() * j));
         if (Math.abs(this.spr_u2031_) > 1.0E-6) {
            float axxx = axx.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() - this.spr_u2018_.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */();
            float axxxx = axx.spr_u3181_() - this.spr_u2018_.spr_u3181_();
            axx.spr_u25A0__u253F_/* $VF was: spr■┿ */((float)(this.spr_u2018_.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + axxx * a - axxxx * d1));
            axx.spr_u2514__u253F_/* $VF was: spr└┿ */((float)(this.spr_u2018_.spr_u3181_() + axxx * d1 + axxxx * a));
         }

         axx.spr_u25A0__u253F_/* $VF was: spr■┿ */(
            axx.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */()
               + (float)(this.spr_u00AE_.spr_u2595__u253E_/* $VF was: spr▕┾ */() + (sprsuja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() - this.spr_u2018_.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */()))
         );
         axx.spr_u2514__u253F_/* $VF was: spr└┿ */(axx.spr_u3181_() + (float)(this.spr_u00AE_.spr_u3180__u253D_/* $VF was: sprㆀ┽ */() + (sprsuja.spr_u3181_() - this.spr_u2018_.spr_u3181_())));
         this.spr_u2026_.set(ax++, axx);
      }
   }

   public sprgos(int i) {
      this.spr_u2019_ = null;
      this.spr_u201C_ = true;
      this.spr_u2018__u2547_/* $VF was: spr‘╇ */();
      this.spr_u2517__u2546_/* $VF was: spr┗╆ */();
   }

   public void spr_u2026__u2547_/* $VF was: spr…╇ */(double d0, double d1, double d2, double d3) {
      this.spr_u2026_.add(new sprsuja((float)d0, (float)d1));
      this.spr_u2026_.add(new sprsuja((float)d2, (float)d3));
      this.spr_u25A1__u2546_/* $VF was: spr□╆ */();
      this.spr_u2019_.add(sprxos.spr_u2018_);
   }

   private void spr_u25A1__u2546_() {
      if (this.spr_u2020_) {
         this.spr_u2019_.add(sprxos.spr_u2018_);
      } else {
         this.spr_u2020_ = true;
         this.spr_u2019_.add(sprxos.spr_u00B6_);
      }
   }

   private sprsuja spr_u244A__u2546_(double x, double y, double a, double b, double start, double sweep, byte postype) {
      sprsuja ax = new sprsuja((float)x, (float)y);
      sprsuja[] axx;
      if ((axx = this.spr_u2502__u2546_(Math.abs(a), Math.abs(b), start, sweep)).length < 4) {
         return ax;
      }

      sprsuja axxx = new sprsuja(axx[0].spr_u2546__uFEFF__u2014_(), axx[0].spr_u3181_());
      sprsuja axxxx = new sprsuja(axx[axx.length - 1].spr_u2546__uFEFF__u2014_(), axx[axx.length - 1].spr_u3181_());
      double axxxxx = x + a;
      double axxxxxx = y + b;
      sprgos var10000;
      switch (postype) {
         case 1:

            axxxxx = x - axxxx.spr_u2546__uFEFF__u2014_();
            axxxxxx = y - axxxx.spr_u3181_();
            ax = new sprsuja((float)(axxx.spr_u2546__uFEFF__u2014_() + axxxxx), (float)(axxx.spr_u3181_() + axxxxxx));
            var10000 = this;
            break;
         case 2:
            axxxxx = x - axxx.spr_u2546__uFEFF__u2014_();
            axxxxxx = y - axxx.spr_u3181_();
            ax = new sprsuja((float)(axxxx.spr_u2546__uFEFF__u2014_() + axxxxx), (float)(axxxx.spr_u3181_() + axxxxxx));
         default:
            var10000 = this;
      }

      var10000.spr_u2026_.add(new sprsuja((float)(axxx.spr_u2546__uFEFF__u2014_() + axxxxx), (float)(axxx.spr_u3181_() + axxxxxx)));
      this.spr_u25A1__u2546_();
      int index = 1;

      for (int var23 = index; var23 + 1 < axx.length; var23 = index) {
         this.spr_u2026_.add(new sprsuja((float)(axx[index].spr_u2546__uFEFF__u2014_() + axxxxx), (float)(axx[index].spr_u3181_() + axxxxxx)));
         index++;
         this.spr_u2019_.add(sprxos.spr_u201D_);
      }

      this.spr_u2026_.add(new sprsuja((float)(axxxx.spr_u2546__uFEFF__u2014_() + axxxxx), (float)(axxxx.spr_u3181_() + axxxxxx)));
      if (Math.abs(sweep) >= 360.0) {
         this.spr_u2019_.add(sprxos.spr_u2026_.spr_u2540_() | sprxos.spr_u201D_.spr_u2540_());
         return ax;
      } else {
         this.spr_u2019_.add(sprxos.spr_u201D_);
         return ax;
      }
   }
   private sprsuja[] spr_u246B__u2546_/* $VF was: spr⑫╆ */(double a, double b, double start, double sweep) {
      sprsuja[] var10000 = new sprsuja[4];
      boolean var10002 = true;
      sprsuja[] ax = var10000;
      double axx = start * Math.PI / 180.0;
      double axxx = (start + sweep) * Math.PI / 180.0;
      double axxxx = a * a;
      double axxxxx = b * b;
      double axxxxxx = 1.0 - axxxxx / axxxx;
      double axxxxxxx = Math.cos(axx);
      double axxxxxxxx = Math.sqrt(axxxxx / (1.0 - axxxxxx * axxxxxxx * axxxxxxx));
      boolean var10006 = false;
      ax[0] = new sprsuja((float)(axxxxxxxx * axxxxxxx), (float)(axxxxxxxx * Math.sin(axx)));
      axxxxxxx = Math.cos(axxx);
      axxxxxxxx = Math.sqrt(axxxxx / (1.0 - axxxxxx * axxxxxxx * axxxxxxx));
      ax[3] = new sprsuja((float)(axxxxxxxx * axxxxxxx), (float)(axxxxxxxx * Math.sin(axxx)));
      sprsuja axxxxxxxxx = new sprsuja((ax[0].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + ax[3].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */()) / 2.0F, (ax[0].spr_u3181_() + ax[3].spr_u3181_()) / 2.0F);
      double axxxxxxxxxx;
      sprsuja axxxxxxxxxxx;
      if (Math.abs(axxxxxxxxxx = Math.sqrt(Math.pow(b * axxxxxxxxx.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() / a, 2.0) + axxxxxxxxx.spr_u3181_() * axxxxxxxxx.spr_u3181_())) < 1.0E-10) {
         axxxxxxxxxxx = new sprsuja(0.0F, 0.0F);
      } else {
         axxxxxxxxxxx = new sprsuja(
            (float)(
               axxxxxxxxx.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */()
                  + 4.0 * (axxxxxxxxx.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() * b / axxxxxxxxxx - axxxxxxxxx.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */()) / 3.0
            ),
            (float)(axxxxxxxxx.spr_u3181_() + 4.0 * (axxxxxxxxx.spr_u3181_() * b / axxxxxxxxxx - axxxxxxxxx.spr_u3181_()) / 3.0)
         );
      }

      sprsuja axxxxxxxxxxxx = new sprsuja(
         (float)(ax[0].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() - ax[0].spr_u3181_() * a / b), (float)(ax[0].spr_u3181_() + ax[0].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() * b / a)
      );
      sprsuja axxxxxxxxxxxxx = new sprsuja(
         (float)(ax[3].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + ax[3].spr_u3181_() * a / b), (float)(ax[3].spr_u3181_() - ax[3].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() * b / a)
      );
      ax[1] = this.spr_u215A__u2545_/* $VF was: spr⅚╅ */(
         ax[0],
         axxxxxxxxxxxx.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() - ax[0].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(),
         axxxxxxxxxxxx.spr_u3181_() - ax[0].spr_u3181_(),
         axxxxxxxxxxx,
         ax[3].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() - ax[0].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(),
         ax[3].spr_u3181_() - ax[0].spr_u3181_()
      );
      ax[2] = this.spr_u215A__u2545_/* $VF was: spr⅚╅ */(
         ax[3],
         axxxxxxxxxxxxx.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() - ax[3].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(),
         axxxxxxxxxxxxx.spr_u3181_() - ax[3].spr_u3181_(),
         axxxxxxxxxxx,
         ax[3].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() - ax[0].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(),
         ax[3].spr_u3181_() - ax[0].spr_u3181_()
      );
      return ax;
   }

   private sprsuja spr_u215A__u2545_/* $VF was: spr⅚╅ */(sprsuja p1, double dx1, double dy1, sprsuja p2, double dx2, double dy2) {
      double a = 0.0;
      double ax = 0.0;
      if (Math.abs(dy1) <= Math.abs(dx1) && Math.abs(dy1) < Math.abs(dy2)) {
         ax = (dx1 * dy2 * p1.spr_u3181_() - dx2 * dy1 * p2.spr_u3181_() + dy1 * dy2 * (p2.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() - p1.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */()))
            / (dx1 * dy2 - dx2 * dy1);
         return new sprsuja((float)(dx2 * (ax - p2.spr_u3181_()) / dy2 + p2.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */()), (float)ax);
      } else if (Math.abs(dy2) <= Math.abs(dx2) && Math.abs(dy2) < Math.abs(dy1)) {
         ax = (dx1 * dy2 * p1.spr_u3181_() - dx2 * dy1 * p2.spr_u3181_() + dy1 * dy2 * (p2.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() - p1.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */()))
            / (dx1 * dy2 - dx2 * dy1);
         return new sprsuja((float)(dx1 * (ax - p1.spr_u3181_()) / dy1 + p1.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */()), (float)ax);
      } else if (Math.abs(dx1) <= Math.abs(dy1) && Math.abs(dx1) < Math.abs(dx2)) {
         a = (dx1 * dy2 * p2.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() - dx2 * dy1 * p1.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + dx2 * dx1 * (p1.spr_u3181_() - p2.spr_u3181_()))
            / (dx1 * dy2 - dx2 * dy1);
         return new sprsuja((float)a, (float)(dy2 * (a - p2.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */()) / dx2 + p2.spr_u3181_()));
      } else if (Math.abs(dx2) <= Math.abs(dy2) && Math.abs(dx2) < Math.abs(dx1)) {
         a = (dx1 * dy2 * p2.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() - dx2 * dy1 * p1.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + dx2 * dx1 * (p1.spr_u3181_() - p2.spr_u3181_()))
            / (dx1 * dy2 - dx2 * dy1);
         return new sprsuja((float)a, (float)(dy1 * (a - p1.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */()) / dx1 + p1.spr_u3181_()));
      } else {
         return new sprsuja((p1.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + p2.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */()) / 2.0F, (p1.spr_u3181_() + p2.spr_u3181_()) / 2.0F);
      }
   }

   private sprsuja[] spr_u2502__u2546_/* $VF was: spr│╆ */(double rx, double ry, double start, double sweep) {
      double a = start;
      double ax = sweep;
      int axx = 1;
      double var10000 = a;

      while (var10000 > 360.0) {
         var10000 = a -= 360.0;
      }

      var10000 = a;

      while (var10000 < -360.0) {
         var10000 = a += 360.0;
      }

      List axxx = new ArrayList();
      int axxxx;
      if ((axxxx = (int)Math.abs(ax) / 90) * 90 < Math.abs(ax)) {
         axxxx++;
      }

      double axxxxx = ax / axxxx;

      int axxxxxx;
      for (int var22 = axxxxxx = 0; var22 < axxxx; var22 = ++axxxxxx) {
         sprsuja[] axxxxxxx = this.spr_u246B__u2546_/* $VF was: spr⑫╆ */(rx, ry, a + axxxxxx * axxxxx, axxxxx);
         if (axx != 0) {
            axxx.add(axxxxxxx[0]);
            axx = 0;
         }

         byte axxxxxxxx;
         for (byte var23 = axxxxxxxx = 1; (var23 & 255) < 4; var23 = ++axxxxxxxx) {
            axxx.add(axxxxxxx[axxxxxxxx & 0xFF]);
         }
      }

      sprsuja[] var10001 = new sprsuja[0];
      boolean var10003 = true;
      return (sprsuja[])(sprsuja[])axxx.toArray(var10001);
   }
}
