package com.spire.presentation.packages;



public final class sprkcs {

   private int[] spr_u203C_;

   private sprrgs spr_u201D_;

   private sprgbs spr_u2031_;



   public void spr_u2540__u2546_/* $VF was: spr╀╆ */(sprgvja sprgvja, short i, boolean j, boolean k, sprdgs sprdgs) {

      sprhns[][] a = this.spr_u201D_.spr_u2023__u2547_/* $VF was: spr‣╇ */();

      sprtas ax = this.spr_u201D_.spr_u2595__u2546_/* $VF was: spr▕╆ */();

      sprums sprums = this.spr_u201D_.spr_u215A__u2546_/* $VF was: spr⅚╆ */();

      int axx = sprgvja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */();

      int axxx = sprgvja.spr_u3181_();

      int[] aint10 = new int[this.spr_u201D_.spr_u2541__u2545_/* $VF was: spr╁╅ */().spr_u2593__u00AC_/* $VF was: spr▓¬ */()];

      boolean flag4 = true;

      this.spr_u203C_ = aint10;

      ax.spr_u2594__u2546_/* $VF was: spr▔╆ */((short)i, (boolean)j, (boolean)k);

      aint10 = new int[1];

      flag4 = true;

      aint10[0] = axx;

      int[] aint = aint10;

      aint10 = new int[1];

      flag4 = true;

      aint10[0] = axxx;

      int[] axxxx = aint10;

      ax.spr_u2520__u2546_/* $VF was: spr┠╆ */(aint, axxxx);

      axx = aint[0];

      axxx = axxxx[0];

      this.spr_u2031_ = new sprgbs((this.spr_u201D_.spr_u222B__u00AC_/* $VF was: spr∫¬ */() + this.spr_u201D_.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */()) / 2 * 5);

      aint[0] = axx;

      axxxx[0] = axxx;

      short[] ashort1 = new short[1];

      flag4 = true;

      ashort1[0] = (short)i;

      short[] axxxxx = ashort1;

      this.spr_u2581__u2546_/* $VF was: spr▁╆ */(aint, axxxx, ashort1, sprdgs);

      axx = aint[0];

      axxx = axxxx[0];

      i = axxxxx[0];



      while (this.spr_u2031_.spr_u2593__u00AC_/* $VF was: spr▓¬ */() > 0) {

         sprwls axxxxxx;

         sprwls sprwlsx = axxxxxx = this.spr_u2031_.spr_u224C__u2546_/* $VF was: spr≌╆ */();

         int axxxxxxx = sprwlsx.spr_u2031_ - 1;

         int axxxxxxxx = sprwlsx.spr_u2031_ + 1;



         int axxxxxxxxx;

         for (int j2 = axxxxxxxxx = sprwlsx.spr_u203C_; j2 <= axxxxxx.spr_u201D_; j2 = ++axxxxxxxxx) {

            label49: {

               if (axxxxxx.spr_u2031_ > 0) {

                  int[] aint6 = new int[1];

                  boolean flag3 = true;

                  aint6[0] = axxxxxxxxx;

                  int[] aint2 = aint6;

                  int[] aint7 = new int[1];

                  flag3 = true;

                  aint7[0] = axxxxxxx;

                  int[] axxxxxxxxxx = aint7;

                  ax.spr_u2520__u2546_/* $VF was: spr┠╆ */(aint2, axxxxxxxxxx);

                  axxxxxxxxx = aint2[0];

                  axxxxxxx = axxxxxxxxxx[0];

                  if (a[axxxxxxxxx][axxxxxxx].spr_u2031_ != ax.spr_u2046__u2547_/* $VF was: spr⁆╇ */().spr_uFEFF__u2014_) {

                     aint2[0] = axxxxxxxxx;

                     axxxxxxxxxx[0] = axxxxxxx;

                     axxxxx[0] = (short)i;

                     boolean axxxxxxxxxxx = sprums.spr_u2556__u2546_/* $VF was: spr╖╆ */(aint2, axxxxxxxxxx, axxxxx, sprdgs);
                     axxxxxxxxx = aint2[0];

                     axxxxxxx = axxxxxxxxxx[0];

                     i = axxxxx[0];

                     if (axxxxxxxxxxx) {

                        sprwlsx = axxxxxx;

                        aint2[0] = axxxxxxxxx;

                        axxxxxxxxxx[0] = axxxxxxx;

                        axxxxx[0] = (short)i;

                        this.spr_u2581__u2546_/* $VF was: spr▁╆ */(aint2, axxxxxxxxxx, axxxxx, sprdgs);

                        axxxxxxxxx = aint2[0];

                        axxxxxxx = axxxxxxxxxx[0];

                        i = axxxxx[0];

                        break label49;

                     }



                     a[axxxxxxxxx][axxxxxxx + 1].spr_u201C_ = false;

                  }

               }



               sprwlsx = axxxxxx;

            }



            if (sprwlsx.spr_u2031_ < this.spr_u201D_.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() - 1) {

               int[] aint8 = new int[1];

               boolean flag2 = true;

               aint8[0] = axxxxxxxxx;

               int[] aint4 = aint8;

               int[] aint9 = new int[1];

               flag2 = true;

               aint9[0] = axxxxxxxx;

               int[] aint5 = aint9;

               ax.spr_u2520__u2546_/* $VF was: spr┠╆ */(aint4, aint5);

               axxxxxxxxx = aint4[0];

               axxxxxxxx = aint5[0];

               if (a[axxxxxxxxx][axxxxxxxx].spr_u2031_ != ax.spr_u2046__u2547_/* $VF was: spr⁆╇ */().spr_uFEFF__u2014_) {

                  aint4[0] = axxxxxxxxx;

                  aint5[0] = axxxxxxxx;

                  axxxxx[0] = (short)i;

                  boolean flag1 = sprums.spr_u2556__u2546_/* $VF was: spr╖╆ */(aint4, aint5, axxxxx, sprdgs);
                  axxxxxxxxx = aint4[0];

                  axxxxxxxx = aint5[0];

                  i = axxxxx[0];

                  if (flag1) {

                     aint4[0] = axxxxxxxxx;

                     aint5[0] = axxxxxxxx;

                     axxxxx[0] = (short)i;

                     this.spr_u2581__u2546_/* $VF was: spr▁╆ */(aint4, aint5, axxxxx, sprdgs);

                     axxxxxxxxx = aint4[0];

                     axxxxxxxx = aint5[0];

                     i = axxxxx[0];

                  } else {

                     a[axxxxxxxxx][axxxxxxxx - 1].spr_u201C_ = false;

                  }

               }

            }

         }

      }



      int i2;

      for (int k2 = i2 = 0; k2 < this.spr_u222E__u2546_/* $VF was: spr∮╆ */().length; k2 = ++i2) {

         if (this.spr_u222E__u2546_/* $VF was: spr∮╆ */()[i2] > 2) {

            this.spr_u201D_.spr_u2541__u2545_/* $VF was: spr╁╅ */().spr_u2534_/* $VF was: spr┴ */(i2).spr_u21A0__u2547_/* $VF was: spr↠╇ */().spr_u2326__u2547_/* $VF was: spr⌦╇ */(true);

         }

      }

   }



   public sprkcs(sprrgs sprrgs) {

      this.spr_u201D_ = sprrgs;

   }



   public int[] spr_u222E__u2546_/* $VF was: spr∮╆ */() {

      return this.spr_u203C_;

   }



   private void spr_u2581__u2546_(int[] x, int[] y, short[] edgeIndex, sprdgs neighbourBorderType) {
      sprhns[][] cells = this.spr_u201D_.spr_u2023__u2547_();
      sprtas palette = this.spr_u201D_.spr_u2595__u2546_();
      sprums operation = this.spr_u201D_.spr_u215A__u2546_();
      int left = x[0];
      int index = x[0];
      while (true) {
         cells[index][y[0]].spr_u201D_ = palette.spr_u2046__u2547_().spr_uFEFF__u2014_;
         cells[index][y[0]].spr_u203C_ = palette.spr_u2046__u2547_().spr_u2030_;
         cells[index][y[0]].spr_u2026_ = palette.spr_u2046__u2547_().spr_u2013_;
         cells[index][y[0]].spr_u201C_ = false;
         cells[index][y[0]].spr_u2031_ = palette.spr_u2046__u2547_().spr_uFEFF__u2014_;
         cells[index][y[0]].spr_u2018_ = palette.spr_u2046__u2547_().spr_u2122_ ? true : cells[index][y[0]].spr_u2018_;
         --left;
         if (left < 0) break;
         int[] cursor = new int[] { --index };
         palette.spr_u2155__u2546_(cursor);
         index = cursor[0];
         if (cells[index][y[0]].spr_u2031_ == palette.spr_u2046__u2547_().spr_uFEFF__u2014_) break;
         cursor[0] = index;
         boolean stop = !operation.spr_u2556__u2546_(cursor, y, edgeIndex, neighbourBorderType);
         index = cursor[0];
         if (stop) {
            cells[index + 1][y[0]].spr_u201C_ = false;
            break;
         }
      }
      ++left;
      int right = x[0];
      index = x[0];
      while (++right < this.spr_u201D_.spr_u222B__u00AC_()) {
         int[] cursor = new int[] { ++index };
         palette.spr_u2155__u2546_(cursor);
         index = cursor[0];
         if (cells[index][y[0]].spr_u2031_ == palette.spr_u2046__u2547_().spr_uFEFF__u2014_) break;
         cursor[0] = index;
         boolean stop = !operation.spr_u2556__u2546_(cursor, y, edgeIndex, neighbourBorderType);
         index = cursor[0];
         if (stop) {
            cells[index - 1][y[0]].spr_u201C_ = false;
            break;
         }
         cells[index][y[0]].spr_u201D_ = palette.spr_u2046__u2547_().spr_uFEFF__u2014_;
         cells[index][y[0]].spr_u203C_ = palette.spr_u2046__u2547_().spr_u2030_;
         cells[index][y[0]].spr_u2026_ = palette.spr_u2046__u2547_().spr_u2013_;
         cells[index][y[0]].spr_u201C_ = false;
         cells[index][y[0]].spr_u2031_ = palette.spr_u2046__u2547_().spr_uFEFF__u2014_;
         cells[index][y[0]].spr_u2018_ = palette.spr_u2046__u2547_().spr_u2122_ ? true : cells[index][y[0]].spr_u2018_;
      }
      sprwls range = new sprwls(left, --right, y[0]);
      sprwls[] ranges = new sprwls[] { range };
      this.spr_u2031_.spr_u203C__u2547_(ranges);
   }

}

