package com.spire.presentation.packages;

import com.spire.presentation.ShapeNode;
import com.spire.presentation.ShapeType;
import java.util.Iterator;

public class sprphr extends sprwnr {
   private boolean spr_u2031_;

   @Override
   public void spr_u2155__u253C_/* $VF was: spr⅕┼ */() {
      this.spr_u2031_ = false;
   }

   public boolean spr_u250A__u253D_/* $VF was: spr┊┽ */() {
      return this.spr_u2031_;
   }

   @Override
   public boolean spr_u2554__u253C_/* $VF was: spr╔┼ */(sprhor sprhor) {
      spropr spropr = this.spr_u2030__u253C_/* $VF was: spr‰┼ */();
      int a;
      if ((a = sprhor.spr_u21C7__u2018_/* $VF was: spr⇇‘ */().size()) > 0) {
         double ax = sprhor.spr_u2551__u253D_/* $VF was: spr║┽ */(sprrjr.spr_u2031_);
         double axx = sprhor.spr_u2551__u253D_/* $VF was: spr║┽ */(sprrjr.spr_u222F_);
         double axxx;
         double d16;
         if ((axxx = sprhor.spr_u2551__u253D_/* $VF was: spr║┽ */(sprrjr.spr_u2444_)) > 1.0) {
            axxx = 1.0;
            d16 = ax;
         } else {
            if (axxx < 0.0) {
               axxx = 0.0;
            }

            d16 = ax;
         }

         double d3 = d16 - ax * axxx;
         double d4 = ax - d3;
         double d5 = axx / a;
         double d6 = d3 / (2 * a);
         double d7 = 0.0;
         double d8 = spropr.spr_u2579__u253C_/* $VF was: spr╹┼ */() == sprtjr.spr_u203C_ ? d4 : 0.0;
         if (spropr.spr_u3181__u2506_/* $VF was: sprㆁ┆ */() == sprsor.spr_u201C_) {
            d8 += d3 / 2.0 - d6;
         }

         double d9 = spropr.spr_u3181__u2506_/* $VF was: sprㆁ┆ */() == sprsor.spr_u201C_ ? d6 * 2.0 : d3;

         int axxxx;
         for (int i1 = axxxx = 0; i1 < a; i1 = axxxx) {
            sprhor axxxxx = (sprhor)sprhor.spr_u21C7__u2018_/* $VF was: spr⇇‘ */().get(axxxx);
            axxxxx.spr_u25CF__u253E_/* $VF was: spr●┾ */(sprrjr.spr_u222F_, d5);
            double axxxxxx = 0.0;
            sprhor sprhorxx = this.spr_u250E__u253D_/* $VF was: spr┎┽ */(spropr.spr_u2510__u253C_/* $VF was: spr┐┼ */(), axxxxx.spr_u21C7__u2018_/* $VF was: spr⇇‘ */());
            if (spropr.spr_u2579__u253C_/* $VF was: spr╹┼ */() == sprtjr.spr_u2026_ || spropr.spr_u2579__u253C_/* $VF was: spr╹┼ */() == sprtjr.spr_u203C_ && sprhorxx == null) {
               axxxxxx = d8;
            }

            axxxxx.spr_u2593__u253E_/* $VF was: spr▓┾ */().spr_u00A7__u253E_/* $VF was: spr§┾ */(axxxxxx, d7);
            if (!this.spr_u2031_) {
               sprhor axxxxxxx = this.spr_u250E__u253D_/* $VF was: spr┎┽ */(spropr.spr_u2519__u253C_/* $VF was: spr┙┼ */(), axxxxx.spr_u21C7__u2018_/* $VF was: spr⇇‘ */());
               sprhor sprhorx = this.spr_u250E__u253D_/* $VF was: spr┎┽ */(spropr.spr_u201C__u253C_/* $VF was: spr“┼ */(), axxxxx.spr_u21C7__u2018_/* $VF was: spr⇇‘ */());
               if (axxxxxxx != null) {
                  if (spropr.spr_u3181__u2506_/* $VF was: sprㆁ┆ */() == sprsor.spr_u2020_) {
                     axxxxxxx.spr_u2593__u253E_/* $VF was: spr▓┾ */().spr_u25CF__u253F_/* $VF was: spr●┿ */(180.0);
                  }

                  ShapeNode axxxxxxxx;
                  if ((axxxxxxxx = axxxxxxx.spr_u2593__u253E_/* $VF was: spr▓┾ */().spr_u2582__u2520_/* $VF was: spr▂┠ */()).getShapeType() == ShapeType.TRAPEZOID) {
                     axxxxxxxx.getAdjustments().get(0).spr_u2525__u2153_/* $VF was: spr┥⅓ */((long)(100000.0 * d6 / Math.min(d5, d9)));
                  }

                  double d11 = d9 / 2.0;
                  if (spropr.spr_u2579__u253C_/* $VF was: spr╹┼ */() == sprtjr.spr_u203C_ && sprhorxx != null) {
                     d11 += d8;
                  }

                  this.spr_u233C__u253C_/* $VF was: spr⌼┼ */(axxxxxxx, d9, d5, d11);
               }

               double d13 = d4 + (d3 - d9) / 2.0 + d6;
               if (sprhorxx != null) {
                  if (spropr.spr_u3181__u2506_/* $VF was: sprㆁ┆ */() == sprsor.spr_u201C_) {
                     sprhorxx.spr_u2593__u253E_/* $VF was: spr▓┾ */().spr_u25CF__u253F_/* $VF was: spr●┿ */(180.0);
                  }

                  ShapeNode axxxxxxxx;
                  if ((axxxxxxxx = sprhorxx.spr_u2593__u253E_/* $VF was: spr▓┾ */().spr_u2582__u2520_/* $VF was: spr▂┠ */()).getShapeType() == ShapeType.NON_ISOSCELES_TRAPEZOID) {
                     int k;
                     int l;
                     ShapeNode shapenode3;
                     if (spropr.spr_u3181__u2506_/* $VF was: sprㆁ┆ */() == sprsor.spr_u2020_) {
                        k = spropr.spr_u2579__u253C_/* $VF was: spr╹┼ */() == sprtjr.spr_u203C_ ? 0 : 1;
                        l = spropr.spr_u2579__u253C_/* $VF was: spr╹┼ */() == sprtjr.spr_u203C_ ? 1 : 0;
                        shapenode3 = axxxxxxxx;
                     } else {
                        k = spropr.spr_u2579__u253C_/* $VF was: spr╹┼ */() == sprtjr.spr_u203C_ ? 1 : 0;
                        l = spropr.spr_u2579__u253C_/* $VF was: spr╹┼ */() == sprtjr.spr_u203C_ ? 0 : 1;
                        shapenode3 = axxxxxxxx;
                     }

                     shapenode3.getAdjustments().get(l).spr_u2525__u2153_/* $VF was: spr┥⅓ */((long)(100000.0 * d6 / Math.min(d5, d13)));
                     axxxxxxxx.getAdjustments().get(k).spr_u2525__u2153_/* $VF was: spr┥⅓ */(0L);
                  }

                  double d14 = d13 / 2.0;
                  if (spropr.spr_u2579__u253C_/* $VF was: spr╹┼ */() == sprtjr.spr_u2026_) {
                     d14 += d9 - d6;
                  }

                  this.spr_u233C__u253C_/* $VF was: spr⌼┼ */(sprhorxx, d13, d5, d14);
               }

               if (sprhorx != null) {
                  ShapeNode shapenode2;
                  if ((shapenode2 = sprhorx.spr_u2593__u253E_/* $VF was: spr▓┾ */().spr_u2582__u2520_/* $VF was: spr▂┠ */()).getShapeType() == ShapeType.NON_ISOSCELES_TRAPEZOID) {
                     shapenode2.getAdjustments().get(0).spr_u2525__u2153_/* $VF was: spr┥⅓ */(0L);
                     shapenode2.getAdjustments().get(1).spr_u2525__u2153_/* $VF was: spr┥⅓ */(0L);
                  }

                  double d15 = spropr.spr_u2534__u253C_/* $VF was: spr┴┼ */() == sprzhr.spr_u2031_ ? d13 - d6 : d4;
                  double d12 = d15 / 2.0;
                  if (spropr.spr_u2579__u253C_/* $VF was: spr╹┼ */() == sprtjr.spr_u2026_) {
                     d12 += d9;
                  }

                  if (spropr.spr_u2534__u253C_/* $VF was: spr┴┼ */() == sprzhr.spr_u201D_ && spropr.spr_u2579__u253C_/* $VF was: spr╹┼ */() == sprtjr.spr_u2026_) {
                     d12 += d13 - d6 - d15;
                  }

                  this.spr_u233C__u253C_/* $VF was: spr⌼┼ */(sprhorx, d15, d5, d12);
               }
            }

            d7 += d5;
            d9 += (spropr.spr_u3181__u2506_/* $VF was: sprㆁ┆ */() == sprsor.spr_u201C_ ? 2 : -2) * d6;
            double d17 = spropr.spr_u3181__u2506_/* $VF was: sprㆁ┆ */() == sprsor.spr_u201C_ ? -1 : 1;
            axxxx++;
            d8 += d17 * d6;
         }
      }

      if (this.spr_u2031_) {
         return true;
      }

      Iterator iterator;
      Iterator iterator1 = iterator = sprhor.spr_u21C7__u2018_/* $VF was: spr⇇‘ */().iterator();

      while (iterator1.hasNext()) {
         sprhor ax = (sprhor)iterator.next();
         iterator1 = iterator;
         ax.spr_u250F_/* $VF was: spr┏ */().spr_u2327__u253C_/* $VF was: spr⌧┼ */(ax);
      }

      this.spr_u2031_ = true;
      return false;
   }

   private sprhor spr_u250E__u253D_(String layoutName, sproor collection) {
      Iterator a = collection.iterator();

      while(a.hasNext()) {
         sprhor a__local166_17;
         if (sprraia.spr_u25A5__u21C6__uFEFF__u2014_((a__local166_17 = (sprhor)a.next()).spr_u2121__u253C_().spr_u232D__uFEFF__u2014_(), layoutName)) {
            return a__local166_17;
         }
      }

      return null;
   }

   private void spr_u233C__u253C_(sprhor point, double width, double height, double centerX) {
      point.spr_u25CF__u253E_(sprrjr.spr_u2031_, width);
      point.spr_u25CF__u253E_(sprrjr.spr_u222F_, height);
      point.spr_u25CF__u253E_(sprrjr.spr_u2440_, centerX);
      point.spr_u25CF__u253E_(sprrjr.spr_u203C_, height / (double)2.0F);
   }

   private com.spire.presentation.packages.spropr spr_u2030__u253C_() {
      com.spire.presentation.packages.sprljr recoveredValue0 = ((com.spire.presentation.packages.sprphr)(this)).spr_u322D__u20DF__u224B_();
      com.spire.presentation.packages.spropr recoveredValue1 = (com.spire.presentation.packages.spropr)(recoveredValue0);
      return (com.spire.presentation.packages.spropr)(recoveredValue1);
   }
}
