package com.spire.presentation.packages;

import java.util.ArrayList;

public final class spranba {
   public static sprgeja spr_u25D1__u2103_/* $VF was: spr_u25D1__u2103_*/(sprsuja[] points) {
      float a = 0.0F;
      float ax = 0.0F;
      float axx = 0.0F;
      float axxx = 0.0F;
      if (points.length > 0) {
         a = points[0].spr_u2546__uFEFF__u2014_();
         ax = points[0].spr_u2546__uFEFF__u2014_();
         axx = points[0].spr_u3181_();
         axxx = points[0].spr_u3181_();
      }

      int axxxx;
      for (int var10000 = axxxx = 1; var10000 < points.length; var10000 = ++axxxx) {
         sprsuja axxxxx;
         if ((axxxxx = points[axxxx]).spr_u2546__uFEFF__u2014_() < a) {
            a = axxxxx.spr_u2546__uFEFF__u2014_();
         }

         if (axxxxx.spr_u2546__uFEFF__u2014_() > ax) {
            ax = axxxxx.spr_u2546__uFEFF__u2014_();
         }

         if (axxxxx.spr_u3181_() < axx) {
            axx = axxxxx.spr_u3181_();
         }

         if (axxxxx.spr_u3181_() > axxx) {
            axxx = axxxxx.spr_u3181_();
         }
      }

      float axxxxxx = (int)a;
      float axxxxxxx = (int)axx;
      float axxxxxxxx;
      if ((axxxxxxxx = (int)Math.ceil(ax - axxxxxx)) == 0.0F) {
         axxxxxxxx = 1.0F;
      }

      float axxxxxxxxx;
      if ((axxxxxxxxx = (int)Math.ceil(axxx - axxxxxxx)) == 0.0F) {
         axxxxxxxxx = 1.0F;
      }

      return new sprgeja(axxxxxx, axxxxxxx, axxxxxxxx, axxxxxxxxx);
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static sprwvn spr_u250F__u2109_/* $VF was: spr_u250F__u2109_*/(sprxaa g, sprlmba chart, sprqrba aSeries, sprpeja rect, float categoryAxisY, int maxPointsCount) {
      sprwvn a = new sprwvn();
      if (maxPointsCount < 2) {
         return a;
      } else {
         sprpiba ax = aSeries.spr_u2517__u2103_();
         sprxaba axx = sprxaba.spr_u2449_;
         sprdmba axxx;
         sprdmba axxxx;
         sprdmba var10000;
         if (ax == sprpiba.spr_u201D_) {
            axxxx = chart.spr_u2247__u3004_();
            axxx = chart.spr_u2156__u3004_();
            var10000 = axxxx;
         } else {
            axxxx = chart.spr_u222B__u3004_();
            axxx = chart.spr_u222C__u3004_();
            var10000 = axxxx;
         }

         if (var10000.spr_u25A5__u2026_() == sproaba.spr_u2031_) {
            return spr_u2555__u2109_(g, chart, aSeries, rect, categoryAxisY, ax);
         } else {
            float axxxxx = 0.0F;
            sprlmba var70;
            if (!axxx.spr_u2022__u2018_()) {
               axxxxx = rect.spr_u3181_() + (float)axxx.spr_u2510__u00A9_() / (float)(axxx.spr_u2510__u00A9_() - axxx.spr_u2551__u00A9_()) * rect.spr_u2525__uFEFF__u2014_();
               var70 = chart;
            } else {
               axxxxx = rect.spr_u2518__u250A_() - (float)axxx.spr_u2510__u00A9_() / (float)(axxx.spr_u2510__u00A9_() - axxx.spr_u2551__u00A9_()) * rect.spr_u2525__uFEFF__u2014_();
               var70 = chart;
            }

            sprumba axxxxxx = var70.spr_u2026__u3004_();
            int axxxxxxx = axxxxxx.spr_u2593__u00AC_();
            double axxxxxxxx = axxx.spr_u2551__u00A9_();
            double axxxxxxxxx = axxx.spr_u2510__u00A9_();
            boolean axxxxxxxxxx = aSeries.spr_u233B__u00B6_();
            sprsnba axxxxxxxxxxx = aSeries.spr_u2594__u2103_();
            int axxxxxxxxxxxx = 0;
            sprpeja var71;
            if (!axxxx.spr_u215A__u00B6_() && !chart.spr_u322F__u20E0__u2026_()) {
               if ((axxxxxxxxxxxx = maxPointsCount - 1) == 0) {
                  axxxxxxxxxxxx = 1;
               }

               var71 = rect;
            } else {
               axxxxxxxxxxxx = maxPointsCount;
               var71 = rect;
            }

            double axxxxxxxxxxxxx = (double)var71.spr_u222B__u00AC_() / axxxxxxxxxxxx;
            sprwvn axxxxxxxxxxxxxx = new sprwvn();
            sprxaba[] var10002 = new sprxaba[1];
            boolean var10004 = true;
            var10002[0] = axx;
            sprvz axxxxxxxxxxxxxxx = axxxxxx.spr_u2511__u2109_(ax, var10002);
            sprwvn axxxxxxxxxxxxxxxx = new sprwvn();
            sprxaba[] var10003 = new sprxaba[1];
            boolean var10005 = true;
            var10003[0] = axx;
            int axxxxxxxxxxxxxxxxx = axxxxxx.spr_u2046__u2109_(aSeries, ax, var10003);
            sprqrba axxxxxxxxxxxxxxxxxx = null;
            if (axxxxxxxxxxxxxxxxx > 0) {
               int var10001 = axxxxxxxxxxxxxxxxx - 1;
               var10003 = new sprxaba[1];
               var10005 = true;
               var10003[0] = axx;
               axxxxxxxxxxxxxxxxxx = axxxxxx.spr_u252D__u2109_(var10001, ax, var10003);
            }

            if (axxxxxxxxxxxxxxxxxx != null) {
               sprovja.spr_u2122__u2446__uFEFF__u2014_(axxxxxxxxxxxxxxxx, axxxxxxxxxxxxxxxxxx);
            }

            sprovja.spr_u2122__u2446__uFEFF__u2014_(axxxxxxxxxxxxxxxx, aSeries);
            int axxxxxxxxxxxxxxxxxxx = 0;

            for (int var72 = axxxxxxxxxxxxxxxxxxx; var72 < axxxxxxxxxxxxxxxx.size(); var72 = axxxxxxxxxxxxxxxxxxx) {
               sprqrba axxxxxxxxxxxxxxxxxxxx = (sprqrba)axxxxxxxxxxxxxxxx.get(axxxxxxxxxxxxxxxxxxx);
               var10003 = new sprxaba[1];
               var10005 = true;
               var10003[0] = axx;
               int axxxxxxxxxxxxxxxxxxxxx = axxxxxx.spr_u2046__u2109_(axxxxxxxxxxxxxxxxxxxx, ax, var10003);
               int axxxxxxxxxxxxxxxxxxxxxx = axxxxxxxxxxxxxxxxxxxx.spr_u250D__uFEFF__u2014_();
               sprwvn axxxxxxxxxxxxxxxxxxxxxxx = new sprwvn();
               sprvuba axxxxxxxxxxxxxxxxxxxxxxxx = axxxxxx.spr_u2519__u2109_(axxxxxxxxxxxxxxxxxxxxxx).spr_u2550__u2109_();
               double axxxxxxxxxxxxxxxxxxxxxxxxx = 0.0;

               int axxxxxxxxxxxxxxxxxxxxxxxxxx;
               for (int var73 = axxxxxxxxxxxxxxxxxxxxxxxxxx = 0; var73 < maxPointsCount; var73 = ++axxxxxxxxxxxxxxxxxxxxxxxxxx) {
                  sprloba axxxxxxxxxxxxxxxxxxxxxxxxxxx;
                  if ((axxxxxxxxxxxxxxxxxxxxxxxxxxx = axxxxxxxxxxxxxxxxxxxxxxxx.spr_u258A__u2109_(axxxxxxxxxxxxxxxxxxxxxxxxxx)) != null
                     && !axxxxxxxxxxxxxxxxxxxxxxxxxxx.spr_u2476__u2026_()) {
                     axxxxxxxxxxxxxxxxxxxxxxxxx += axxxxxxxxxxxxxxxxxxxxxxxxxxx.spr_u215F__u2026_();
                  }
               }

               axxxxxxxxxxxxxxxxxxxxxxxxx /= maxPointsCount;

               for (int var74 = axxxxxxxxxxxxxxxxxxxxxxxxxx = 0; var74 < maxPointsCount; var74 = ++axxxxxxxxxxxxxxxxxxxxxxxxxx) {
                  sprloba axxxxxxxxxxxxxxxxxxxxxxxxxxx = axxxxxxxxxxxxxxxxxxxxxxxx.spr_u258A__u2109_(axxxxxxxxxxxxxxxxxxxxxxxxxx);
                  double axxxxxxxxxxxxxxxxxxxxxxxxxxxx = (float)axxxxxxxxxxxxx * axxxxxxxxxxxxxxxxxxxxxxxxxx + 1.0F;
                  if (axxxx.spr_u215A__u00B6_() || chart.spr_u322F__u20E0__u2026_()) {
                     axxxxxxxxxxxxxxxxxxxxxxxxxxxx += (float)(axxxxxxxxxxxxx / 2.0);
                  }

                  sprloba var75;
                  if (axxxx.spr_u2022__u2018_()) {
                     axxxxxxxxxxxxxxxxxxxxxxxxxxxx = rect.spr_u2546__uFEFF__u2014_() + rect.spr_u222B__u00AC_() - axxxxxxxxxxxxxxxxxxxxxxxxxxxx;
                     var75 = axxxxxxxxxxxxxxxxxxxxxxxxxxx;
                  } else {
                     axxxxxxxxxxxxxxxxxxxxxxxxxxxx = rect.spr_u2546__uFEFF__u2014_() + axxxxxxxxxxxxxxxxxxxxxxxxxxxx;
                     var75 = axxxxxxxxxxxxxxxxxxxxxxxxxxx;
                  }

                  if (var75 != null) {
                     double axxxxxxxxxxxxxxxxxxxxxxxxxxxxx = axxxxxxxxxxxxxxxxxxxxxxxxxxx.spr_u215F__u2026_();
                     double axxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = 0.0;

                     int axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx;
                     for (int var78 = axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = 0; var78 < axxxxxxxxxxxxxxxxxxxxx; var78 = ++axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx) {
                        sprloba axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx;
                        if ((
                              axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = ((sprqrba)axxxxxxxxxxxxxxx.spr_u232C__u00A9_(axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx))
                                 .spr_u2550__u2109_()
                                 .spr_u258A__u2109_(axxxxxxxxxxxxxxxxxxxxxxxxxx)
                           )
                           != null) {
                           double axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx.spr_u215F__u2026_();
                           axxxxxxxxxxxxxxxxxxxxxxxxxxxxx += axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx;
                        }
                     }

                     for (int var79 = axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = 0; var79 < axxxxxxxxxxxxxxx.size(); var79 = ++axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx) {
                        sprloba var65;
                        if ((var65 = ((sprqrba)axxxxxxxxxxxxxxx.spr_u232C__u00A9_(axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx)).spr_u2550__u2109_().spr_u258A__u2109_(axxxxxxxxxxxxxxxxxxxxxxxxxx)) != null) {
                           double axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = var65.spr_u215F__u2026_();
                           axxxxxxxxxxxxxxxxxxxxxxxxxxxxxx += Math.abs(axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx);
                        }
                     }

                     float axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = (float)Math.abs(axxxxxxxxxxxxxxxxxxxxxxxxxxxxx)
                        * 100.0F
                        / (float)axxxxxxxxxxxxxxxxxxxxxxxxxxxxxx
                        / (float)(axxx.spr_u2510__u00A9_() - axxx.spr_u2551__u00A9_())
                        * rect.spr_u2525__uFEFF__u2014_();
                     float var64;
                     if (!axxx.spr_u2022__u2018_()) {
                        if (axxxxxxxxxxxxxxxxxxxxxxxxxxxxx <= 0.0) {
                           var64 = axxxxx + axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx;
                        } else {
                           var64 = axxxxx - axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx;
                        }
                     } else if (axxxxxxxxxxxxxxxxxxxxxxxxxxxxx <= 0.0) {
                        var64 = axxxxx - axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx;
                     } else {
                        var64 = axxxxx + axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx;
                     }

                     sprsuja var66 = new sprsuja((float)axxxxxxxxxxxxxxxxxxxxxxxxxxxx, var64);
                     sprovja.spr_u2122__u2446__uFEFF__u2014_(axxxxxxxxxxxxxxxxxxxxxxx, var66);
                     if (axxxxxxxxxxxxxxxxxxxx.equals(aSeries)) {
                        float axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx;
                        float axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx;
                        sprrtba var80;
                        sprrtba axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx;
                        label170: {
                           axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = aSeries.spr_u2514__u2109_();
                           axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = 0.0F;
                           axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = 0.0F;
                           if (axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx != null) {
                              switch (sprpoba.spr_u2031_[axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx.spr_u2583_().ordinal()]) {
                                 case 1:

                                    axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = Float.parseFloat(
                                       String.valueOf(rect.spr_u2525__uFEFF__u2014_() / (axxx.spr_u00AC_.size() - 1) * (axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx.spr_uFE3C__u2026_() / axxx.spr_u2154__u2026_()))
                                    );
                                    var80 = axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx;
                                    break label170;
                                 case 2:
                                    axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = Float.parseFloat(
                                       String.valueOf(
                                          rect.spr_u2525__uFEFF__u2014_() / (axxx.spr_u00AC_.size() - 1)
                                             * (axxxxxxxxxxxxxxxxxxxxxxxxxxx.spr_u215F__u2026_() / axxx.spr_u2154__u2026_() * (axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx.spr_uFE3C__u2026_() / 100.0))
                                       )
                                    );
                                    var80 = axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx;
                                    break label170;
                                 case 3:
                                    double axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = 0.0;

                                    sprpeja var81;
                                    label158: {
                                       try {
                                          axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx.spr_u2156__u2026_().size()
                                                > axxxxxxxxxxxxxxxxxxxxxxxxxx
                                             ? sprpkja.spr_u250A__u2019_(axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx.spr_u2156__u2026_().spr_u232C__u00A9_(axxxxxxxxxxxxxxxxxxxxxxxxxx))
                                             : 0.0;
                                       } catch (Exception var55) {
                                          var81 = rect;
                                          spraqaa.spr_u232C__u25A4_(var55);
                                          break label158;
                                       }

                                       var81 = rect;
                                    }

                                    axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = Float.parseFloat(
                                       String.valueOf(var81.spr_u2525__uFEFF__u2014_() / (axxx.spr_u00AC_.size() - 1) * (axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx / axxx.spr_u2154__u2026_()))
                                    );

                                    sprpeja var82;
                                    label153: {
                                       try {
                                          axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx.spr_u233E__u2018_().size()
                                                > axxxxxxxxxxxxxxxxxxxxxxxxxx
                                             ? sprpkja.spr_u250A__u2019_(axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx.spr_u233E__u2018_().spr_u232C__u00A9_(axxxxxxxxxxxxxxxxxxxxxxxxxx))
                                             : 0.0;
                                       } catch (Exception var54) {
                                          var82 = rect;
                                          spraqaa.spr_u232C__u25A4_(var54);
                                          break label153;
                                       }

                                       var82 = rect;
                                    }

                                    axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = Float.parseFloat(
                                       String.valueOf(var82.spr_u2525__uFEFF__u2014_() / (axxx.spr_u00AC_.size() - 1) * (axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx / axxx.spr_u2154__u2026_()))
                                    );
                                    var80 = axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx;
                                    break label170;
                                 case 4:
                                    axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = Float.parseFloat(
                                       String.valueOf(
                                          rect.spr_u2525__uFEFF__u2014_() / (axxx.spr_u00AC_.size() - 1) * axxxxxxxxxxxxxxxxxxxxxxxxx * axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx.spr_uFE3C__u2026_()
                                       )
                                    );
                                    float axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = (float)(axxxxxxxxxxxxxxxxxxxxxxxxx / (axxxxxxxxx - axxxxxxxx) * rect.spr_u2525__uFEFF__u2014_())
                                       - rect.spr_u3181_() / maxPointsCount;
                                    sprsuja axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = new sprsuja(var66.spr_u2546__uFEFF__u2014_(), axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx);
                                    var80 = axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx;
                                    axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx.spr_u3028__u3004_(
                                       axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx, axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx, axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx
                                    );
                                    break label170;
                                 case 5:
                                    axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = rect.spr_u2525__uFEFF__u2014_() > rect.spr_u222B__u00AC_()
                                       ? (axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = (float)(rect.spr_u2525__uFEFF__u2014_() / (axxx.spr_u00AC_.size() - 1) * 0.8))
                                       : (axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = (float)(rect.spr_u2525__uFEFF__u2014_() / (axxx.spr_u00AC_.size() - 1) * 1.2));
                              }
                           }

                           var80 = axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx;
                        }

                        if (var80.spr_u2583_() != sprokba.spr_u2031_) {
                           axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx.spr_u3028__u3004_(var66, axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx, axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx);
                        }
                     }
                  } else {
                     int var77;
                     int axxxxxxxxxxxxxxxxxxxxxxxxxxxxx;
                     int var76 = axxxxxxxxxxxxxxxxxxxxxxxxxxxxx = axxxxxxxxxxxxxxxxxxx;

                     while (true) {
                        if (var76 <= 0) {
                           var77 = axxxxxxxxxxxxxxxxxxx;
                           break;
                        }

                        if (((sprwvn)axxxxxxxxxxxxxx.get(axxxxxxxxxxxxxxxxxxxxxxxxxxxxx - 1)).get(axxxxxxxxxxxxxxxxxxxxxxxxxx) != null) {
                           sprovja.spr_u2122__u2446__uFEFF__u2014_(
                              axxxxxxxxxxxxxxxxxxxxxxx,
                              (sprsuja)((sprwvn)axxxxxxxxxxxxxx.get(axxxxxxxxxxxxxxxxxxxxxxxxxxxxx - 1)).get(axxxxxxxxxxxxxxxxxxxxxxxxxx)
                           );
                           var77 = axxxxxxxxxxxxxxxxxxx;
                           break;
                        }

                        var76 = --axxxxxxxxxxxxxxxxxxxxxxxxxxxxx;
                     }

                     if (var77 == 0) {
                        sprovja.spr_u2122__u2446__uFEFF__u2014_(axxxxxxxxxxxxxxxxxxxxxxx, new sprsuja((float)axxxxxxxxxxxxxxxxxxxxxxxxxxxx, categoryAxisY));
                     }
                  }
               }

               axxxxxxxxxxxxxxxxxxx++;
               sprovja.spr_u2122__u2446__uFEFF__u2014_(axxxxxxxxxxxxxx, axxxxxxxxxxxxxxxxxxxxxxx);
            }

            spr_u2524__u2103_(g, axxxxxxxxxxxxxxxx, axxxxxxxxxxxxxx, categoryAxisY, axxxxxxxxxx, axxxxxxxxxxx, a, axxxx);
            return a;
         }
      }
   }

   public static void spr_u2507__u2103_/* $VF was: spr_u2507__u2103_*/(sprxaa g, sprlmba chart, float categoryAxisY, double categoryAxisCrossAt, int maxPointsCount) {
      if (maxPointsCount >= 2) {
         sprumba a;
         int ax = (a = chart.spr_u2026__u3004_()).spr_u2593__u00AC_();
         sprdmba axx = chart.spr_u2156__u3004_();
         sprdmba axxx;
         if ((axxx = chart.spr_u2247__u3004_()).spr_u25A5__u2026_() == sproaba.spr_u2031_) {
            spr_u2536__u2103_(g, chart, categoryAxisY, categoryAxisCrossAt);
         } else {
            float axxxx = chart.spr_u222D__u2018_() / 100.0F;
            float axxxxx = chart.spr_u232E__u2026_() / 100.0F;
            sprwvn axxxxxx = new sprwvn();
            int axxxxxxx = 0;
            int axxxxxxxx = !axxx.spr_u215A__u00B6_() && !chart.spr_u322F__u20E0__u2026_() ? 0 : 1;
            sprlmba var10000;
            if (axxxxxxxx != 0) {
               axxxxxxx = maxPointsCount;
               var10000 = chart;
            } else {
               if ((axxxxxxx = maxPointsCount - 1) == 0) {
                  axxxxxxx = 1;
               }

               var10000 = chart;
            }

            float axxxxxxxxx;
            float axxxxxxxxxx = (axxxxxxxxx = var10000.spr_u201C__u3004_().spr_u222B__u00AC_() / axxxxxxx) * axxxx / (1.0F + axxxxx);
            sprwvn axxxxxxxxxxx = new sprwvn();
            sprvz axxxxxxxxxxxx = a.spr_u250C__u2109_();
            int var38;
            if (chart.spr_u250C__u00B6_() >= 0 && chart.spr_u250C__u00B6_() < 90 || chart.spr_u250C__u00B6_() >= 180 && chart.spr_u250C__u00B6_() < 270) {
               for (int var61 = var38 = 0; var61 < axxxxxxxxxxxx.size(); var61 = var38) {
                  int var39 = axxxxxxxxxxxx.size() - 1 - var38;
                  if (chart.spr_u250C__u00B6_() >= 180 && chart.spr_u250C__u00B6_() < 270) {
                     var39 = axxxxxxxxxxxx.size() - 1 - var39;
                  }

                  if (chart.spr_uFE34__u3004_().spr_u2022__u2018_()) {
                     var39 = axxxxxxxxxxxx.size() - 1 - var39;
                  }

                  sprqrba var62 = (sprqrba)axxxxxxxxxxxx.spr_u232C__u00A9_(var39);
                  int var40 = var62.spr_u250D__uFEFF__u2014_();
                  sprvuba axxxxxxxxxxxxx = var62.spr_u2550__u2109_();
                  sprloba axxxxxxxxxxxxxx = null;

                  int var43;
                  for (int var63 = var43 = 0; var63 < maxPointsCount; var63 = ++var43) {
                     int axxxxxxxxxxxxxxx = var43;
                     if (chart.spr_u250C__u00B6_() >= 180 && chart.spr_u250C__u00B6_() < 270) {
                        axxxxxxxxxxxxxxx = maxPointsCount - 1 - var43;
                     }

                     float axxxxxxxxxxxxxxxx = axxxxxxxxx * axxxxxxxxxxxxxxx;
                     axxxxxxxxxxxxxxxx = chart.spr_u201C__u3004_().spr_u2546__uFEFF__u2014_() + axxxxxxxxxxxxxxxx;
                     if (axxxxxxxx != 0) {
                        axxxxxxxxxxxxxxxx += axxxxxxxxx / 2.0F;
                     }

                     int axxxxxxxxxxxxxxxxx = axxxxxxxxxxxxxxx;
                     if (axxx.spr_u2022__u2018_()) {
                        axxxxxxxxxxxxxxxxx = maxPointsCount - 1 - axxxxxxxxxxxxxxx;
                     }

                     sprloba axxxxxxxxxxxxxxxxxx = axxxxxxxxxxxxx.spr_u258A__u2109_(axxxxxxxxxxxxxxxxx);
                     double axxxxxxxxxxxxxxxxxxx = 0.0;
                     if (axxxxxxxxxxxxxxxxxx != null && !axxxxxxxxxxxxxxxxxx.spr_u2476__u2026_()) {
                        axxxxxxxxxxxxxxxxxxx = axxxxxxxxxxxxxxxxxx.spr_u215F__u2026_();
                        axxxxxxxxxxxxxx = axxxxxxxxxxxxxxxxxx;
                     }

                     float axxxxxxxxxxxxxxxxxxxx = (float)(categoryAxisCrossAt - axxxxxxxxxxxxxxxxxxx)
                        / (float)(axx.spr_u2510__u00A9_() - axx.spr_u2551__u00A9_())
                        * chart.spr_u201C__u3004_().spr_u2525__uFEFF__u2014_();
                     if (axx.spr_u2022__u2018_()) {
                        axxxxxxxxxxxxxxxxxxxx = -axxxxxxxxxxxxxxxxxxxx;
                     }

                     sprsuja[] axxxxxxxxxxxxxxxxxxxxx = sprioba.spr_u322C__u20DD__u2102_(
                        g, chart, categoryAxisY, 0.0F, axxxxxxxxxxxxxxxx, axxxxxxxxxx, var40 + 1, axxxxxxxxxxxx.size()
                     );
                     sprovja.spr_u2122__u2446__uFEFF__u2014_(axxxxxxxxxxx, axxxxxxxxxxxxxxxxxxxxx);
                     sprsuja[] axxxxxxxxxxxxxxxxxxxxxx = sprioba.spr_u322C__u20DD__u2102_(
                        g, chart, categoryAxisY, axxxxxxxxxxxxxxxxxxxx, axxxxxxxxxxxxxxxx, axxxxxxxxxx, var40 + 1, axxxxxxxxxxxx.size()
                     );
                     sprovja.spr_u2122__u2446__uFEFF__u2014_(axxxxxxxxxxx, axxxxxxxxxxxxxxxxxxxxxx);
                     if (axxxxxxxxxxxxxxxxxx != null && !axxxxxxxxxxxxxxxxxx.spr_u2476__u2026_()) {
                        sprsuja axxxxxxxxxxxxxxxxxxxxxxx = new sprsuja(0.0F, 0.0F);
                        if (chart.spr_u250C__u00B6_() >= 90 && chart.spr_u250C__u00B6_() < 270) {
                           axxxxxxxxxxxxxxxxxxxxxxx.spr_u25A0__u253F_((axxxxxxxxxxxxxxxxxxxxx[1].spr_u2546__uFEFF__u2014_() + axxxxxxxxxxxxxxxxxxxxxx[1].spr_u2546__uFEFF__u2014_()) / 2.0F);
                           axxxxxxxxxxxxxxxxxxxxxxx.spr_u2514__u253F_((axxxxxxxxxxxxxxxxxxxxx[1].spr_u3181_() + axxxxxxxxxxxxxxxxxxxxxx[1].spr_u3181_()) / 2.0F);
                        } else {
                           axxxxxxxxxxxxxxxxxxxxxxx.spr_u25A0__u253F_((axxxxxxxxxxxxxxxxxxxxx[0].spr_u2546__uFEFF__u2014_() + axxxxxxxxxxxxxxxxxxxxxx[0].spr_u2546__uFEFF__u2014_()) / 2.0F);
                           axxxxxxxxxxxxxxxxxxxxxxx.spr_u2514__u253F_((axxxxxxxxxxxxxxxxxxxxx[0].spr_u3181_() + axxxxxxxxxxxxxxxxxxxxxx[0].spr_u3181_()) / 2.0F);
                        }

                        Object[] var64 = new Object[3];
                        boolean var65 = true;
                        Object[] var55 = var64;
                        var55[0] = var40;
                        var55[1] = axxxxxxxxxxxxxxxxx;
                        var55[2] = axxxxxxxxxxxxxxxxxxxxxxx;
                        sprovja.spr_u2122__u2446__uFEFF__u2014_(axxxxxx, var55);
                     } else {
                        sprovja.spr_u2122__u2446__uFEFF__u2014_(axxxxxxxxxxx, null);
                     }
                  }

                  spr_u257E__u2109_(g, chart, axxxxxxxxxxxxxx, axxxxxxxxxxx);
                  axxxxxxxxxxx.clear();
                  var38++;
                  sprioba.spr_u2524__u2102_(g, chart, axxxxxx);
                  axxxxxx.clear();
               }
            } else if (chart.spr_u250C__u00B6_() >= 90 && chart.spr_u250C__u00B6_() < 180 || chart.spr_u250C__u00B6_() >= 270 && chart.spr_u250C__u00B6_() < 360) {
               for (int var56 = var38 = 0; var56 < axxxxxxxxxxxx.size(); var56 = var38) {
                  int axxxxxxxxxxxxx = var38;
                  if (chart.spr_u250C__u00B6_() >= 270 && chart.spr_u250C__u00B6_() < 360) {
                     axxxxxxxxxxxxx = axxxxxxxxxxxx.size() - 1 - var38;
                  }

                  if (chart.spr_uFE34__u3004_().spr_u2022__u2018_()) {
                     axxxxxxxxxxxxx = axxxxxxxxxxxx.size() - 1 - axxxxxxxxxxxxx;
                  }

                  sprqrba var57 = (sprqrba)axxxxxxxxxxxx.spr_u232C__u00A9_(axxxxxxxxxxxxx);
                  int axxxxxxxxxxxxxx = var57.spr_u250D__uFEFF__u2014_();
                  sprvuba axxxxxxxxxxxxxxxxxxxxx = var57.spr_u2550__u2109_();
                  sprloba axxxxxxxxxxxxxxxxxxxxxx = null;

                  int axxxxxxxxxxxxxxxxxxxxxxx;
                  for (int var58 = axxxxxxxxxxxxxxxxxxxxxxx = 0; var58 < maxPointsCount; var58 = ++axxxxxxxxxxxxxxxxxxxxxxx) {
                     int axxxxxxxxxxxxxxxxxxxxxxxx = axxxxxxxxxxxxxxxxxxxxxxx;
                     if (chart.spr_u250C__u00B6_() >= 270 && chart.spr_u250C__u00B6_() < 360) {
                        axxxxxxxxxxxxxxxxxxxxxxxx = maxPointsCount - 1 - axxxxxxxxxxxxxxxxxxxxxxx;
                     }

                     float axxxxxxxxxxxxxxxxxxxxxxxxx = axxxxxxxxx * axxxxxxxxxxxxxxxxxxxxxxxx;
                     axxxxxxxxxxxxxxxxxxxxxxxxx = chart.spr_u201C__u3004_().spr_u2546__uFEFF__u2014_() + axxxxxxxxxxxxxxxxxxxxxxxxx;
                     if (axxxxxxxx != 0) {
                        axxxxxxxxxxxxxxxxxxxxxxxxx += axxxxxxxxx / 2.0F;
                     }

                     int axxxxxxxxxxxxxxxxxxxxxxxxxx = axxxxxxxxxxxxxxxxxxxxxxxx;
                     if (axxx.spr_u2022__u2018_()) {
                        axxxxxxxxxxxxxxxxxxxxxxxxxx = maxPointsCount - 1 - axxxxxxxxxxxxxxxxxxxxxxxx;
                     }

                     sprloba axxxxxxxxxxxxxxxxxxxxxxxxxxx;
                     sprloba var59 = axxxxxxxxxxxxxxxxxxxxxxxxxxx = axxxxxxxxxxxxxxxxxxxxx.spr_u258A__u2109_(axxxxxxxxxxxxxxxxxxxxxxxxxx);
                     double axxxxxxxxxxxxxxxxxxxxxxxxxxxx = var59.spr_u215F__u2026_();
                     if (var59 != null && !axxxxxxxxxxxxxxxxxxxxxxxxxxx.spr_u2476__u2026_()) {
                        axxxxxxxxxxxxxxxxxxxxxxxxxxxx = axxxxxxxxxxxxxxxxxxxxxxxxxxx.spr_u215F__u2026_();
                        axxxxxxxxxxxxxxxxxxxxxx = axxxxxxxxxxxxxxxxxxxxxxxxxxx;
                     }

                     float axxxxxxxxxxxxxxxxxxxxxxxxxxxxx = (float)(categoryAxisCrossAt - axxxxxxxxxxxxxxxxxxxxxxxxxxxx)
                        / (float)(axx.spr_u2510__u00A9_() - axx.spr_u2551__u00A9_())
                        * chart.spr_u201C__u3004_().spr_u2525__uFEFF__u2014_();
                     if (axx.spr_u2022__u2018_()) {
                        axxxxxxxxxxxxxxxxxxxxxxxxxxxxx = -axxxxxxxxxxxxxxxxxxxxxxxxxxxxx;
                     }

                     sprsuja[] axxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = sprioba.spr_u322C__u20DD__u2102_(
                        g, chart, categoryAxisY, 0.0F, axxxxxxxxxxxxxxxxxxxxxxxxx, axxxxxxxxxx, axxxxxxxxxxxxxx + 1, axxxxxxxxxxxx.size()
                     );
                     sprovja.spr_u2122__u2446__uFEFF__u2014_(axxxxxxxxxxx, axxxxxxxxxxxxxxxxxxxxxxxxxxxxxx);
                     sprsuja[] axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = sprioba.spr_u322C__u20DD__u2102_(
                        g,
                        chart,
                        categoryAxisY,
                        axxxxxxxxxxxxxxxxxxxxxxxxxxxxx,
                        axxxxxxxxxxxxxxxxxxxxxxxxx,
                        axxxxxxxxxx,
                        axxxxxxxxxxxxxx + 1,
                        axxxxxxxxxxxx.size()
                     );
                     sprovja.spr_u2122__u2446__uFEFF__u2014_(axxxxxxxxxxx, axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx);
                     if (axxxxxxxxxxxxxxxxxxxxxxxxxxx != null && !axxxxxxxxxxxxxxxxxxxxxxxxxxx.spr_u2476__u2026_()) {
                        sprsuja axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = new sprsuja(0.0F, 0.0F);
                        if (chart.spr_u250C__u00B6_() >= 90 && chart.spr_u250C__u00B6_() < 270) {
                           axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx.spr_u25A0__u253F_(
                              (axxxxxxxxxxxxxxxxxxxxxxxxxxxxxx[1].spr_u2546__uFEFF__u2014_() + axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx[1].spr_u2546__uFEFF__u2014_()) / 2.0F
                           );
                           axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx.spr_u2514__u253F_(
                              (axxxxxxxxxxxxxxxxxxxxxxxxxxxxxx[1].spr_u3181_() + axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx[1].spr_u3181_()) / 2.0F
                           );
                        } else {
                           axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx.spr_u25A0__u253F_(
                              (axxxxxxxxxxxxxxxxxxxxxxxxxxxxxx[0].spr_u2546__uFEFF__u2014_() + axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx[0].spr_u2546__uFEFF__u2014_()) / 2.0F
                           );
                           axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx.spr_u2514__u253F_(
                              (axxxxxxxxxxxxxxxxxxxxxxxxxxxxxx[0].spr_u3181_() + axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx[0].spr_u3181_()) / 2.0F
                           );
                        }

                        Object[] var60 = new Object[3];
                        boolean var10002 = true;
                        Object[] axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = var60;
                        axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx[0] = axxxxxxxxxxxxxx;
                        axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx[1] = axxxxxxxxxxxxxxxxxxxxxxxxxx;
                        axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx[2] = axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx;
                        sprovja.spr_u2122__u2446__uFEFF__u2014_(axxxxxx, axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx);
                     } else {
                        sprovja.spr_u2122__u2446__uFEFF__u2014_(axxxxxxxxxxx, null);
                     }
                  }

                  spr_u257E__u2109_(g, chart, axxxxxxxxxxxxxxxxxxxxxx, axxxxxxxxxxx);
                  axxxxxxxxxxx.clear();
                  var38++;
                  sprioba.spr_u2524__u2102_(g, chart, axxxxxx);
                  axxxxxx.clear();
               }
            }
         }
      }
   }

   public static void spr_u233E__u2109_/* $VF was: spr_u233E__u2109_*/(sprxaa g, sprlmba chart, float categoryAxisY, double categoryAxisCrossAt, boolean isPercent) {
      sprumba a;
      int ax = (a = chart.spr_u2026__u3004_()).spr_u2593__u00AC_();
      sprdmba axx = chart.spr_u2156__u3004_();
      sprdmba axxx = chart.spr_u2247__u3004_();
      float axxxx = chart.spr_u222D__u2018_() / 100.0F;
      float axxxxx = chart.spr_u232E__u2026_() / 100.0F;
      float axxxxxx = chart.spr_u232E__u00B6_() / 100.0F;
      float axxxxxxx = 0.0F;
      if (!axx.spr_u2022__u2018_()) {
         axxxxxxx = chart.spr_u201C__u3004_().spr_u3181_() - chart.spr_u201C__u3004_().spr_u2525__uFEFF__u2014_() + (float)axx.spr_u2510__u00A9_() / (float)(axx.spr_u2510__u00A9_() - axx.spr_u2551__u00A9_()) * chart.spr_u201C__u3004_().spr_u2525__uFEFF__u2014_();
      } else {
         axxxxxxx = chart.spr_u201C__u3004_().spr_u3181_() - (float)axx.spr_u2510__u00A9_() / (float)(axx.spr_u2510__u00A9_() - axx.spr_u2551__u00A9_()) * chart.spr_u201C__u3004_().spr_u2525__uFEFF__u2014_();
      }

      sprwvn axxxxxxxx = new sprwvn();
      sprozaa axxxxxxxxx = axxx.spr_u203C__u2018_();
      int axxxxxxxxxx = (int)axxx.spr_u2551__u00A9_();
      int axxxxxxxxxxx = (int)axxx.spr_u2510__u00A9_();
      int axxxxxxxxxxxx = 0;
      int axxxxxxxxxxxxx = !axxx.spr_u215A__u00B6_() && !chart.spr_u322F__u20E0__u2026_() ? 0 : 1;
      sprlmba var10000;
      if (axxxxxxxxxxxxx != 0) {
         axxxxxxxxxxxx = sprquba.spr_u2512__u2103_(axxxxxxxxx, axxxxxxxxxxx, axxxxxxxxxx, chart.spr_u2503__u2026_()) + 1;
         var10000 = chart;
      } else {
         if ((axxxxxxxxxxxx = sprquba.spr_u2512__u2103_(axxxxxxxxx, axxxxxxxxxxx, axxxxxxxxxx, chart.spr_u2503__u2026_())) == 0) {
            axxxxxxxxxxxx = 1;
         }

         var10000 = chart;
      }

      float axxxxxxxxxxxxxx;
      float axxxxxxxxxxxxxxx = (axxxxxxxxxxxxxx = var10000.spr_u201C__u3004_().spr_u222B__u00AC_() / axxxxxxxxxxxx) * axxxx / (1.0F + axxxxx);
      sprwvn axxxxxxxxxxxxxxxx;
      int axxxxxxxxxxxxxxxxx = (axxxxxxxxxxxxxxxx = sprxmba.spr_u2159__u2102_(chart.spr_u2026__u3004_().spr_u258B__u2103_(), chart.spr_u2503__u2026_())).size();
      sprwvn axxxxxxxxxxxxxxxxxx = new sprwvn();
      sprwvn axxxxxxxxxxxxxxxxxxx = new sprwvn();

      int axxxxxxxxxxxxxxxxxxxx;
      for (int var68 = axxxxxxxxxxxxxxxxxxxx = 0; var68 < axxxxxxxxxxxxxxxxx; var68 = axxxxxxxxxxxxxxxxxxxx) {
         int axxxxxxxxxxxxxxxxxxxxx = Integer.parseInt(axxxxxxxxxxxxxxxx.get(axxxxxxxxxxxxxxxxxxxx).toString());
         int axxxxxxxxxxxxxxxxxxxxxx = sprquba.spr_u2512__u2103_(
            axxxxxxxxx, sprquba.spr_u250D__u2103_(axxxxxxxxx, axxxxxxxxxxxxxxxxxxxxx, chart.spr_u2503__u2026_()), (int)axxx.spr_u2551__u00A9_(), chart.spr_u2503__u2026_()
         );
         float axxxxxxxxxxxxxxxxxxxxxxx = axxxxxxxxxxxxxx * axxxxxxxxxxxxxxxxxxxxxx;
         float axxxxxxxxxxxxxxxxxxxxxxxx = chart.spr_u201C__u3004_().spr_u2546__uFEFF__u2014_() + axxxxxxxxxxxxxxxxxxxxxxx;
         if (axxxxxxxxxxxxx != 0) {
            axxxxxxxxxxxxxxxxxxxxxxxx += axxxxxxxxxxxxxx / 2.0F;
         }

         sprsuja[] axxxxxxxxxxxxxxxxxxxxxxxxx = spr_u2506__u2109_(chart, axxxxxxxxxxxxxxxxxxxxxxxx, axxxxxxxxxxxxxxx, categoryAxisY, g);
         axxxxxxxxxxxxxxxxxxxx++;
         sprovja.spr_u2122__u2446__uFEFF__u2014_(axxxxxxxxxxxxxxxxxxx, axxxxxxxxxxxxxxxxxxxxxxxxx);
      }

      sprovja.spr_u2122__u2446__uFEFF__u2014_(axxxxxxxxxxxxxxxxxx, axxxxxxxxxxxxxxxxxxx);
      sprvz var57 = a.spr_u250C__u2109_();
      sprloba[] var69 = new sprloba[var57.size()];
      boolean var10002 = true;
      sprloba[] axxxxxxxxxxxxxxxxxxxxx = var69;
      sprwvn axxxxxxxxxxxxxxxxxxxxxx = null;

      int var60;
      for (int var70 = var60 = 0; var70 < var57.size(); var70 = var60) {
         sprqrba var71 = (sprqrba)var57.spr_u232C__u00A9_(var60);
         int axxxxxxxxxxxxxxxxxxxxxxx = var71.spr_u250D__uFEFF__u2014_();
         int axxxxxxxxxxxxxxxxxxxxxxxx = var60;
         sprvuba axxxxxxxxxxxxxxxxxxxxxxxxx = var71.spr_u2550__u2109_();
         sprwvn axxxxxxxxxxxxxxxxxxxxxxxxxx = new sprwvn();
         if (var60 == 0) {
            axxxxxxxxxxxxxxxxxxxxxx = axxxxxxxxxxxxxxxxxxx;
         }

         int axxxxxxxxxxxxxxxxxxxxxxxxxxx;
         for (int var72 = axxxxxxxxxxxxxxxxxxxxxxxxxxx = 0; var72 < axxxxxxxxxxxxxxxxx; var72 = ++axxxxxxxxxxxxxxxxxxxxxxxxxxx) {
            int axxxxxxxxxxxxxxxxxxxxxxxxxxxx = Integer.parseInt(axxxxxxxxxxxxxxxx.get(axxxxxxxxxxxxxxxxxxxxxxxxxxx).toString());
            int axxxxxxxxxxxxxxxxxxxxxxxxxxxxx = sprquba.spr_u2512__u2103_(
               axxxxxxxxx, sprquba.spr_u250D__u2103_(axxxxxxxxx, axxxxxxxxxxxxxxxxxxxxxxxxxxxx, chart.spr_u2503__u2026_()), (int)axxx.spr_u2551__u00A9_(), chart.spr_u2503__u2026_()
            );
            float axxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = axxxxxxxxxxxxxx * axxxxxxxxxxxxxxxxxxxxxxxxxxxxx;
            float axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = chart.spr_u201C__u3004_().spr_u2546__uFEFF__u2014_() + axxxxxxxxxxxxxxxxxxxxxxxxxxxxxx;
            if (axxxxxxxxxxxxx != 0) {
               axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx += axxxxxxxxxxxxxx / 2.0F;
            }

            int axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = axxxxxxxxxxxxxxxxxxxxxxxxxxx;
            if (axxx.spr_u2022__u2018_()) {
               axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = axxxxxxxxxxxxxxxxx - 1 - axxxxxxxxxxxxxxxxxxxxxxxxxxx;
            }

            sprloba axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = axxxxxxxxxxxxxxxxxxxxxxxxx.spr_u258A__u2109_(axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx);
            double axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = 0.0;
            double axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = 0.0;
            double axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = 0.0;
            if (axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx != null && !axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx.spr_u2476__u2026_()) {
               axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = (axxxxxxxxxxxxxxxxxxxxx[var60] = axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx).spr_u215F__u2026_();

               int axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx;
               for (int var73 = axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = 0; var73 < axxxxxxxxxxxxxxxxxxxxxxxx; var73 = ++axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx) {
                  sprloba axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx;
                  if ((
                        axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = ((sprqrba)var57.spr_u232C__u00A9_(axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx))
                           .spr_u2550__u2109_()
                           .spr_u258A__u2109_(axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx)
                     )
                     != null) {
                     double axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx.spr_u215F__u2026_();
                     axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx += axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx;
                  }
               }
            }

            int var62;
            for (int var74 = var62 = 0; var74 < var57.size(); var74 = ++var62) {
               sprloba var64;
               if ((var64 = ((sprqrba)var57.spr_u232C__u00A9_(var62)).spr_u2550__u2109_().spr_u258A__u2109_(axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx)) != null
                  && !axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx.spr_u2476__u2026_()) {
                  double axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = var64.spr_u215F__u2026_();
                  axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx += Math.abs(axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx);
               }
            }

            float axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx;
            sprdmba var75;
            if (!isPercent) {
               axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = (float)Math.abs(axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx)
                  / (float)(axx.spr_u2510__u00A9_() - axx.spr_u2551__u00A9_())
                  * chart.spr_u201C__u3004_().spr_u2525__uFEFF__u2014_();
               var75 = axx;
            } else {
               if (axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx == 0.0) {
                  continue;
               }

               axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = (float)Math.abs(axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx)
                  * 100.0F
                  / (float)axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx
                  / (float)(axx.spr_u2510__u00A9_() - axx.spr_u2551__u00A9_())
                  * chart.spr_u201C__u3004_().spr_u2525__uFEFF__u2014_();
               var75 = axx;
            }

            float axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx;
            if (!var75.spr_u2022__u2018_()) {
               if (axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx <= 0.0) {
                  axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = axxxxxxx + axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx;
                  var10000 = chart;
               } else {
                  axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = axxxxxxx - axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx;
                  var10000 = chart;
               }
            } else if (axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx <= 0.0) {
               axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = axxxxxxx - axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx;
               var10000 = chart;
            } else {
               axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = axxxxxxx + axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx;
               var10000 = chart;
            }

            sprsuja[] var67 = spr_u2506__u2109_(var10000, axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx, axxxxxxxxxxxxxxx, axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx, g);
            sprovja.spr_u2122__u2446__uFEFF__u2014_(axxxxxxxxxxxxxxxxxxxxxxxxxx, var67);
            if (axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx != null && !axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx.spr_u2476__u2026_()) {
               sprsuja axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = new sprsuja(0.0F, 0.0F);
               sprsuja[] axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = (sprsuja[])axxxxxxxxxxxxxxxxxxxxxx.get(axxxxxxxxxxxxxxxxxxxxxxxxxxx);
               if (chart.spr_u250C__u00B6_() >= 90 && chart.spr_u250C__u00B6_() < 270) {
                  axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx.spr_u25A0__u253F_(var67[1].spr_u2546__uFEFF__u2014_());
                  axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx.spr_u2514__u253F_((axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx[1].spr_u3181_() + var67[1].spr_u3181_()) / 2.0F);
               } else {
                  axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx.spr_u25A0__u253F_(var67[0].spr_u2546__uFEFF__u2014_());
                  axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx.spr_u2514__u253F_((axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx[0].spr_u3181_() + var67[0].spr_u3181_()) / 2.0F);
               }

               Object[] var77 = new Object[3];
               var10002 = true;
               Object[] axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = var77;
               axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx[0] = axxxxxxxxxxxxxxxxxxxxxxx;
               axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx[1] = axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx;
               axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx[2] = axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx;
               sprovja.spr_u2122__u2446__uFEFF__u2014_(axxxxxxxx, axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx);
            }
         }

         axxxxxxxxxxxxxxxxxxxxxx = axxxxxxxxxxxxxxxxxxxxxxxxxx;
         var60++;
         sprovja.spr_u2122__u2446__uFEFF__u2014_(axxxxxxxxxxxxxxxxxx, axxxxxxxxxxxxxxxxxxxxxxxxxx);
      }

      spr_u222F__u2109_(g, chart, axxxxxxxxxxxxxxxxxxxxx, axxxxxxxxxxxxxxxxxx);
      sprioba.spr_u2524__u2102_(g, chart, axxxxxxxx);
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static sprwvn spr_u252C__u2109_/* $VF was: spr_u252C__u2109_*/(sprxaa g, sprlmba chart, sprqrba aSeries, sprpeja rect, float categoryAxisY, int maxPointsCount) {
      sprwvn a = new sprwvn();
      if (maxPointsCount < 2) {
         return a;
      } else {
         sprpiba ax = aSeries.spr_u2517__u2103_();
         sprxaba axx = sprxaba.spr_u233E_;
         sprdmba axxx;
         sprdmba axxxx;
         sprdmba var10000;
         if (ax == sprpiba.spr_u201D_) {
            axxxx = chart.spr_u2247__u3004_();
            axxx = chart.spr_u2156__u3004_();
            var10000 = axxxx;
         } else {
            axxxx = chart.spr_u222B__u3004_();
            axxx = chart.spr_u222C__u3004_();
            var10000 = axxxx;
         }

         if (var10000.spr_u25A5__u2026_() == sproaba.spr_u2031_) {
            return spr_u3027__u2103_(g, chart, aSeries, rect, categoryAxisY, ax);
         } else {
            float axxxxx = 0.0F;
            sprlmba var65;
            if (!axxx.spr_u2022__u2018_()) {
               axxxxx = rect.spr_u3181_() + (float)axxx.spr_u2510__u00A9_() / (float)(axxx.spr_u2510__u00A9_() - axxx.spr_u2551__u00A9_()) * rect.spr_u2525__uFEFF__u2014_();
               var65 = chart;
            } else {
               axxxxx = rect.spr_u2518__u250A_() - (float)axxx.spr_u2510__u00A9_() / (float)(axxx.spr_u2510__u00A9_() - axxx.spr_u2551__u00A9_()) * rect.spr_u2525__uFEFF__u2014_();
               var65 = chart;
            }

            sprumba axxxxxx = var65.spr_u2026__u3004_();
            int axxxxxxx = axxxxxx.spr_u2593__u00AC_();
            double axxxxxxxx = axxx.spr_u2551__u00A9_();
            double axxxxxxxxx = axxx.spr_u2510__u00A9_();
            boolean axxxxxxxxxx = aSeries.spr_u233B__u00B6_();
            sprsnba axxxxxxxxxxx = aSeries.spr_u2594__u2103_();
            int axxxxxxxxxxxx = 0;
            sprpeja var66;
            if (!axxxx.spr_u215A__u00B6_() && !chart.spr_u322F__u20E0__u2026_()) {
               if ((axxxxxxxxxxxx = maxPointsCount - 1) == 0) {
                  axxxxxxxxxxxx = 1;
               }

               var66 = rect;
            } else {
               axxxxxxxxxxxx = maxPointsCount;
               var66 = rect;
            }

            double axxxxxxxxxxxxx = (double)var66.spr_u222B__u00AC_() / axxxxxxxxxxxx;
            sprwvn axxxxxxxxxxxxxx = new sprwvn();
            sprxaba[] var10002 = new sprxaba[1];
            boolean var10004 = true;
            var10002[0] = axx;
            sprvz axxxxxxxxxxxxxxx = axxxxxx.spr_u2511__u2109_(ax, var10002);
            sprwvn axxxxxxxxxxxxxxxx = new sprwvn();
            sprxaba[] var10003 = new sprxaba[1];
            boolean var10005 = true;
            var10003[0] = axx;
            int axxxxxxxxxxxxxxxxx = axxxxxx.spr_u2046__u2109_(aSeries, ax, var10003);
            sprqrba axxxxxxxxxxxxxxxxxx = null;
            if (axxxxxxxxxxxxxxxxx > 0) {
               int var10001 = axxxxxxxxxxxxxxxxx - 1;
               var10003 = new sprxaba[1];
               var10005 = true;
               var10003[0] = axx;
               axxxxxxxxxxxxxxxxxx = axxxxxx.spr_u252D__u2109_(var10001, ax, var10003);
            }

            if (axxxxxxxxxxxxxxxxxx != null) {
               sprovja.spr_u2122__u2446__uFEFF__u2014_(axxxxxxxxxxxxxxxx, axxxxxxxxxxxxxxxxxx);
            }

            sprovja.spr_u2122__u2446__uFEFF__u2014_(axxxxxxxxxxxxxxxx, aSeries);
            int axxxxxxxxxxxxxxxxxxx = 0;

            for (int var67 = axxxxxxxxxxxxxxxxxxx; var67 < axxxxxxxxxxxxxxxx.size(); var67 = axxxxxxxxxxxxxxxxxxx) {
               sprqrba axxxxxxxxxxxxxxxxxxxx = (sprqrba)axxxxxxxxxxxxxxxx.get(axxxxxxxxxxxxxxxxxxx);
               var10003 = new sprxaba[1];
               var10005 = true;
               var10003[0] = axx;
               int axxxxxxxxxxxxxxxxxxxxx = axxxxxx.spr_u2046__u2109_(axxxxxxxxxxxxxxxxxxxx, ax, var10003);
               int axxxxxxxxxxxxxxxxxxxxxx = axxxxxxxxxxxxxxxxxxxx.spr_u250D__uFEFF__u2014_();
               sprwvn axxxxxxxxxxxxxxxxxxxxxxx = new sprwvn();
               sprvuba axxxxxxxxxxxxxxxxxxxxxxxx = axxxxxx.spr_u2519__u2109_(axxxxxxxxxxxxxxxxxxxxxx).spr_u2550__u2109_();
               double axxxxxxxxxxxxxxxxxxxxxxxxx = 0.0;

               int axxxxxxxxxxxxxxxxxxxxxxxxxx;
               for (int var68 = axxxxxxxxxxxxxxxxxxxxxxxxxx = 0; var68 < maxPointsCount; var68 = ++axxxxxxxxxxxxxxxxxxxxxxxxxx) {
                  sprloba axxxxxxxxxxxxxxxxxxxxxxxxxxx;
                  if ((axxxxxxxxxxxxxxxxxxxxxxxxxxx = axxxxxxxxxxxxxxxxxxxxxxxx.spr_u258A__u2109_(axxxxxxxxxxxxxxxxxxxxxxxxxx)) != null
                     && !axxxxxxxxxxxxxxxxxxxxxxxxxxx.spr_u2476__u2026_()) {
                     axxxxxxxxxxxxxxxxxxxxxxxxx += axxxxxxxxxxxxxxxxxxxxxxxxxxx.spr_u215F__u2026_();
                  }
               }

               axxxxxxxxxxxxxxxxxxxxxxxxx /= maxPointsCount;

               for (int var69 = axxxxxxxxxxxxxxxxxxxxxxxxxx = 0; var69 < maxPointsCount; var69 = ++axxxxxxxxxxxxxxxxxxxxxxxxxx) {
                  sprloba axxxxxxxxxxxxxxxxxxxxxxxxxxx = axxxxxxxxxxxxxxxxxxxxxxxx.spr_u258A__u2109_(axxxxxxxxxxxxxxxxxxxxxxxxxx);
                  double axxxxxxxxxxxxxxxxxxxxxxxxxxxx = (float)axxxxxxxxxxxxx * axxxxxxxxxxxxxxxxxxxxxxxxxx + 1.0F;
                  if (axxxx.spr_u215A__u00B6_() || chart.spr_u322F__u20E0__u2026_()) {
                     axxxxxxxxxxxxxxxxxxxxxxxxxxxx += (float)(axxxxxxxxxxxxx / 2.0);
                  }

                  sprloba var70;
                  if (axxxx.spr_u2022__u2018_()) {
                     axxxxxxxxxxxxxxxxxxxxxxxxxxxx = rect.spr_u2546__uFEFF__u2014_() + rect.spr_u222B__u00AC_() - axxxxxxxxxxxxxxxxxxxxxxxxxxxx;
                     var70 = axxxxxxxxxxxxxxxxxxxxxxxxxxx;
                  } else {
                     axxxxxxxxxxxxxxxxxxxxxxxxxxxx = rect.spr_u2546__uFEFF__u2014_() + axxxxxxxxxxxxxxxxxxxxxxxxxxxx;
                     var70 = axxxxxxxxxxxxxxxxxxxxxxxxxxx;
                  }

                  if (var70 == null) {
                     sprovja.spr_u2122__u2446__uFEFF__u2014_(axxxxxxxxxxxxxxxxxxxxxxx, new sprsuja((float)axxxxxxxxxxxxxxxxxxxxxxxxxxxx, categoryAxisY));
                  } else {
                     double axxxxxxxxxxxxxxxxxxxxxxxxxxxxx = axxxxxxxxxxxxxxxxxxxxxxxxxxx.spr_u215F__u2026_();

                     int axxxxxxxxxxxxxxxxxxxxxxxxxxxxxx;
                     for (int var71 = axxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = 0; var71 < axxxxxxxxxxxxxxxxxxxxx; var71 = ++axxxxxxxxxxxxxxxxxxxxxxxxxxxxxx) {
                        sprloba axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx;
                        if ((
                              axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = ((sprqrba)axxxxxxxxxxxxxxx.spr_u232C__u00A9_(axxxxxxxxxxxxxxxxxxxxxxxxxxxxxx))
                                 .spr_u2550__u2109_()
                                 .spr_u258A__u2109_(axxxxxxxxxxxxxxxxxxxxxxxxxx)
                           )
                           != null) {
                           double axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx.spr_u215F__u2026_();
                           axxxxxxxxxxxxxxxxxxxxxxxxxxxxx += axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx;
                        }
                     }

                     float axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = (float)Math.abs(axxxxxxxxxxxxxxxxxxxxxxxxxxxxx)
                        / (float)(axxx.spr_u2510__u00A9_() - axxx.spr_u2551__u00A9_())
                        * rect.spr_u2525__uFEFF__u2014_();
                     float var61;
                     if (!axxx.spr_u2022__u2018_()) {
                        if (axxxxxxxxxxxxxxxxxxxxxxxxxxxxx <= 0.0) {
                           var61 = axxxxx + axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx;
                        } else {
                           var61 = axxxxx - axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx;
                        }
                     } else if (axxxxxxxxxxxxxxxxxxxxxxxxxxxxx <= 0.0) {
                        var61 = axxxxx - axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx;
                     } else {
                        var61 = axxxxx + axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx;
                     }

                     sprsuja var62 = new sprsuja((float)axxxxxxxxxxxxxxxxxxxxxxxxxxxx, var61);
                     sprovja.spr_u2122__u2446__uFEFF__u2014_(axxxxxxxxxxxxxxxxxxxxxxx, var62);
                     if (axxxxxxxxxxxxxxxxxxxx.equals(aSeries)) {
                        float axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx;
                        float axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx;
                        sprrtba var72;
                        sprrtba axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx;
                        label158: {
                           axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = aSeries.spr_u2514__u2109_();
                           axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = 0.0F;
                           axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = 0.0F;
                           if (axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx != null) {
                              switch (sprpoba.spr_u2031_[axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx.spr_u2583_().ordinal()]) {
                                 case 1:

                                    axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = Float.parseFloat(
                                       String.valueOf(rect.spr_u2525__uFEFF__u2014_() / (axxx.spr_u00AC_.size() - 1) * (axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx.spr_uFE3C__u2026_() / axxx.spr_u2154__u2026_()))
                                    );
                                    var72 = axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx;
                                    break label158;
                                 case 2:
                                    axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = Float.parseFloat(
                                       String.valueOf(
                                          rect.spr_u2525__uFEFF__u2014_() / (axxx.spr_u00AC_.size() - 1)
                                             * (axxxxxxxxxxxxxxxxxxxxxxxxxxx.spr_u215F__u2026_() / axxx.spr_u2154__u2026_() * (axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx.spr_uFE3C__u2026_() / 100.0))
                                       )
                                    );
                                    var72 = axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx;
                                    break label158;
                                 case 3:
                                    double axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = 0.0;

                                    sprpeja var73;
                                    label146: {
                                       try {
                                          axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx.spr_u2156__u2026_().size()
                                                > axxxxxxxxxxxxxxxxxxxxxxxxxx
                                             ? sprpkja.spr_u250A__u2019_(axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx.spr_u2156__u2026_().spr_u232C__u00A9_(axxxxxxxxxxxxxxxxxxxxxxxxxx))
                                             : 0.0;
                                       } catch (Exception var53) {
                                          var73 = rect;
                                          spraqaa.spr_u232C__u25A4_(var53);
                                          break label146;
                                       }

                                       var73 = rect;
                                    }

                                    axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = Float.parseFloat(
                                       String.valueOf(var73.spr_u2525__uFEFF__u2014_() / (axxx.spr_u00AC_.size() - 1) * (axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx / axxx.spr_u2154__u2026_()))
                                    );

                                    sprpeja var74;
                                    label141: {
                                       try {
                                          axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx.spr_u233E__u2018_().size()
                                                > axxxxxxxxxxxxxxxxxxxxxxxxxx
                                             ? sprpkja.spr_u250A__u2019_(axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx.spr_u233E__u2018_().spr_u232C__u00A9_(axxxxxxxxxxxxxxxxxxxxxxxxxx))
                                             : 0.0;
                                       } catch (Exception var52) {
                                          var74 = rect;
                                          spraqaa.spr_u232C__u25A4_(var52);
                                          break label141;
                                       }

                                       var74 = rect;
                                    }

                                    axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = Float.parseFloat(
                                       String.valueOf(var74.spr_u2525__uFEFF__u2014_() / (axxx.spr_u00AC_.size() - 1) * (axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx / axxx.spr_u2154__u2026_()))
                                    );
                                    var72 = axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx;
                                    break label158;
                                 case 4:
                                    axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = Float.parseFloat(
                                       String.valueOf(
                                          rect.spr_u2525__uFEFF__u2014_() / (axxx.spr_u00AC_.size() - 1) * axxxxxxxxxxxxxxxxxxxxxxxxx * axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx.spr_uFE3C__u2026_()
                                       )
                                    );
                                    float axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = (float)(axxxxxxxxxxxxxxxxxxxxxxxxx / (axxxxxxxxx - axxxxxxxx) * rect.spr_u2525__uFEFF__u2014_())
                                       - rect.spr_u3181_() / maxPointsCount;
                                    sprsuja axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = new sprsuja(var62.spr_u2546__uFEFF__u2014_(), axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx);
                                    var72 = axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx;
                                    axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx.spr_u3028__u3004_(
                                       axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx, axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx, axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx
                                    );
                                    break label158;
                                 case 5:
                                    axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = rect.spr_u2525__uFEFF__u2014_() > rect.spr_u222B__u00AC_()
                                       ? (axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = (float)(rect.spr_u2525__uFEFF__u2014_() / (axxx.spr_u00AC_.size() - 1) * 0.8))
                                       : (axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = (float)(rect.spr_u2525__uFEFF__u2014_() / (axxx.spr_u00AC_.size() - 1) * 1.2));
                              }
                           }

                           var72 = axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx;
                        }

                        if (var72.spr_u2583_() != sprokba.spr_u2031_) {
                           axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx.spr_u3028__u3004_(var62, axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx, axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx);
                        }
                     }
                  }
               }

               axxxxxxxxxxxxxxxxxxx++;
               sprovja.spr_u2122__u2446__uFEFF__u2014_(axxxxxxxxxxxxxx, axxxxxxxxxxxxxxxxxxxxxxx);
            }

            spr_u2524__u2103_(g, axxxxxxxxxxxxxxxx, axxxxxxxxxxxxxx, categoryAxisY, axxxxxxxxxx, axxxxxxxxxxx, a, axxxx);
            return a;
         }
      }
   }

   public static void spr_u2595__u2103_/* $VF was: spr_u2595__u2103_*/(sprxaa g, sprlmba chart, float categoryAxisY, double categoryAxisCrossAt, int maxPointsCount, boolean isPercent) {
      if (maxPointsCount >= 2) {
         sprumba a;
         int ax = (a = chart.spr_u2026__u3004_()).spr_u2593__u00AC_();
         sprdmba axx = chart.spr_u2156__u3004_();
         sprdmba axxx;
         if ((axxx = chart.spr_u2247__u3004_()).spr_u25A5__u2026_() == sproaba.spr_u2031_) {
            spr_u233E__u2109_(g, chart, categoryAxisY, categoryAxisCrossAt, (boolean)isPercent);
         } else {
            float axxxx = chart.spr_u222D__u2018_() / 100.0F;
            float axxxxx = chart.spr_u232E__u2026_() / 100.0F;
            float axxxxxx = chart.spr_u232E__u00B6_() / 100.0F;
            float axxxxxxx = 0.0F;
            if (!axx.spr_u2022__u2018_()) {
               axxxxxxx = chart.spr_u201C__u3004_().spr_u3181_() - chart.spr_u201C__u3004_().spr_u2525__uFEFF__u2014_() + (float)axx.spr_u2510__u00A9_() / (float)(axx.spr_u2510__u00A9_() - axx.spr_u2551__u00A9_()) * chart.spr_u201C__u3004_().spr_u2525__uFEFF__u2014_();
            } else {
               axxxxxxx = chart.spr_u201C__u3004_().spr_u3181_() - (float)axx.spr_u2510__u00A9_() / (float)(axx.spr_u2510__u00A9_() - axx.spr_u2551__u00A9_()) * chart.spr_u201C__u3004_().spr_u2525__uFEFF__u2014_();
            }

            sprwvn axxxxxxxx = new sprwvn();
            int axxxxxxxxx = 0;
            int axxxxxxxxxx = !axxx.spr_u215A__u00B6_() && !chart.spr_u322F__u20E0__u2026_() ? 0 : 1;
            sprlmba var10000;
            if (axxxxxxxxxx != 0) {
               axxxxxxxxx = maxPointsCount;
               var10000 = chart;
            } else {
               if ((axxxxxxxxx = maxPointsCount - 1) == 0) {
                  axxxxxxxxx = 1;
               }

               var10000 = chart;
            }

            float axxxxxxxxxxx;
            float axxxxxxxxxxxx = (axxxxxxxxxxx = var10000.spr_u201C__u3004_().spr_u222B__u00AC_() / axxxxxxxxx) * axxxx / (1.0F + axxxxx);
            sprwvn axxxxxxxxxxxxx = new sprwvn();
            sprwvn axxxxxxxxxxxxxx = new sprwvn();

            int axxxxxxxxxxxxxxx;
            for (int var60 = axxxxxxxxxxxxxxx = 0; var60 < maxPointsCount; var60 = axxxxxxxxxxxxxxx) {
               float axxxxxxxxxxxxxxxx = chart.spr_u201C__u3004_().spr_u2546__uFEFF__u2014_() + axxxxxxxxxxx * axxxxxxxxxxxxxxx;
               if (axxxxxxxxxx != 0) {
                  axxxxxxxxxxxxxxxx += axxxxxxxxxxx / 2.0F;
               }

               sprsuja[] axxxxxxxxxxxxxxxxx = spr_u2506__u2109_(chart, axxxxxxxxxxxxxxxx, axxxxxxxxxxxx, categoryAxisY, g);
               axxxxxxxxxxxxxxx++;
               sprovja.spr_u2122__u2446__uFEFF__u2014_(axxxxxxxxxxxxxx, axxxxxxxxxxxxxxxxx);
            }

            sprovja.spr_u2122__u2446__uFEFF__u2014_(axxxxxxxxxxxxx, axxxxxxxxxxxxxx);
            sprvz var50 = a.spr_u250C__u2109_();
            sprloba[] var61 = new sprloba[var50.size()];
            boolean var10002 = true;
            sprloba[] axxxxxxxxxxxxxxxx = var61;
            sprwvn axxxxxxxxxxxxxxxxx = null;

            int axxxxxxxxxxxxxxxxxx;
            for (int var62 = axxxxxxxxxxxxxxxxxx = 0; var62 < var50.size(); var62 = axxxxxxxxxxxxxxxxxx) {
               sprqrba var63 = (sprqrba)var50.spr_u232C__u00A9_(axxxxxxxxxxxxxxxxxx);
               int axxxxxxxxxxxxxxxxxxx = var63.spr_u250D__uFEFF__u2014_();
               int axxxxxxxxxxxxxxxxxxxx = axxxxxxxxxxxxxxxxxx;
               sprvuba axxxxxxxxxxxxxxxxxxxxx = var63.spr_u2550__u2109_();
               sprwvn axxxxxxxxxxxxxxxxxxxxxx = new sprwvn();
               if (axxxxxxxxxxxxxxxxxx == 0) {
                  axxxxxxxxxxxxxxxxx = axxxxxxxxxxxxxx;
               }

               int axxxxxxxxxxxxxxxxxxxxxxx;
               for (int var64 = axxxxxxxxxxxxxxxxxxxxxxx = 0; var64 < maxPointsCount; var64 = ++axxxxxxxxxxxxxxxxxxxxxxx) {
                  float axxxxxxxxxxxxxxxxxxxxxxxx = axxxxxxxxxxx * axxxxxxxxxxxxxxxxxxxxxxx;
                  axxxxxxxxxxxxxxxxxxxxxxxx = chart.spr_u201C__u3004_().spr_u2546__uFEFF__u2014_() + axxxxxxxxxxxxxxxxxxxxxxxx;
                  if (axxxxxxxxxx != 0) {
                     axxxxxxxxxxxxxxxxxxxxxxxx += axxxxxxxxxxx / 2.0F;
                  }

                  int axxxxxxxxxxxxxxxxxxxxxxxxx = axxxxxxxxxxxxxxxxxxxxxxx;
                  if (axxx.spr_u2022__u2018_()) {
                     axxxxxxxxxxxxxxxxxxxxxxxxx = maxPointsCount - 1 - axxxxxxxxxxxxxxxxxxxxxxx;
                  }

                  sprloba axxxxxxxxxxxxxxxxxxxxxxxxxx = axxxxxxxxxxxxxxxxxxxxx.spr_u258A__u2109_(axxxxxxxxxxxxxxxxxxxxxxxxx);
                  double axxxxxxxxxxxxxxxxxxxxxxxxxxx = 0.0;
                  double axxxxxxxxxxxxxxxxxxxxxxxxxxxx = 0.0;
                  double axxxxxxxxxxxxxxxxxxxxxxxxxxxxx = 0.0;
                  if (axxxxxxxxxxxxxxxxxxxxxxxxxx != null && !axxxxxxxxxxxxxxxxxxxxxxxxxx.spr_u2476__u2026_()) {
                     axxxxxxxxxxxxxxxxxxxxxxxxxxxx = (axxxxxxxxxxxxxxxx[axxxxxxxxxxxxxxxxxx] = axxxxxxxxxxxxxxxxxxxxxxxxxx).spr_u215F__u2026_();

                     int axxxxxxxxxxxxxxxxxxxxxxxxxxxxxx;
                     for (int var65 = axxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = 0; var65 < axxxxxxxxxxxxxxxxxxxx; var65 = ++axxxxxxxxxxxxxxxxxxxxxxxxxxxxxx) {
                        sprloba axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx;
                        if ((
                              axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = ((sprqrba)var50.spr_u232C__u00A9_(axxxxxxxxxxxxxxxxxxxxxxxxxxxxxx))
                                 .spr_u2550__u2109_()
                                 .spr_u258A__u2109_(axxxxxxxxxxxxxxxxxxxxxxxxx)
                           )
                           != null) {
                           double axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx.spr_u215F__u2026_();
                           axxxxxxxxxxxxxxxxxxxxxxxxxxxx += axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx;
                        }
                     }
                  }

                  int var54;
                  for (int var66 = var54 = 0; var66 < var50.size(); var66 = ++var54) {
                     sprloba var56;
                     if ((var56 = ((sprqrba)var50.spr_u232C__u00A9_(var54)).spr_u2550__u2109_().spr_u258A__u2109_(axxxxxxxxxxxxxxxxxxxxxxxxx)) != null) {
                        double axxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = var56.spr_u215F__u2026_();
                        axxxxxxxxxxxxxxxxxxxxxxxxxxxxx += Math.abs(axxxxxxxxxxxxxxxxxxxxxxxxxxxxxx);
                     }
                  }

                  float axxxxxxxxxxxxxxxxxxxxxxxxxxxxxx;
                  sprdmba var67;
                  if (!isPercent) {
                     axxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = (float)Math.abs(axxxxxxxxxxxxxxxxxxxxxxxxxxxx)
                        / (float)(axx.spr_u2510__u00A9_() - axx.spr_u2551__u00A9_())
                        * chart.spr_u201C__u3004_().spr_u2525__uFEFF__u2014_();
                     var67 = axx;
                  } else {
                     if (axxxxxxxxxxxxxxxxxxxxxxxxxxxxx == 0.0) {
                        continue;
                     }

                     axxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = (float)Math.abs(axxxxxxxxxxxxxxxxxxxxxxxxxxxx)
                        * 100.0F
                        / (float)axxxxxxxxxxxxxxxxxxxxxxxxxxxxx
                        / (float)(axx.spr_u2510__u00A9_() - axx.spr_u2551__u00A9_())
                        * chart.spr_u201C__u3004_().spr_u2525__uFEFF__u2014_();
                     var67 = axx;
                  }

                  float axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx;
                  if (!var67.spr_u2022__u2018_()) {
                     if (axxxxxxxxxxxxxxxxxxxxxxxxxxxx <= 0.0) {
                        axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = axxxxxxx + axxxxxxxxxxxxxxxxxxxxxxxxxxxxxx;
                        var10000 = chart;
                     } else {
                        axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = axxxxxxx - axxxxxxxxxxxxxxxxxxxxxxxxxxxxxx;
                        var10000 = chart;
                     }
                  } else if (axxxxxxxxxxxxxxxxxxxxxxxxxxxx <= 0.0) {
                     axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = axxxxxxx - axxxxxxxxxxxxxxxxxxxxxxxxxxxxxx;
                     var10000 = chart;
                  } else {
                     axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = axxxxxxx + axxxxxxxxxxxxxxxxxxxxxxxxxxxxxx;
                     var10000 = chart;
                  }

                  sprsuja[] var59 = spr_u2506__u2109_(var10000, axxxxxxxxxxxxxxxxxxxxxxxx, axxxxxxxxxxxx, axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx, g);
                  sprovja.spr_u2122__u2446__uFEFF__u2014_(axxxxxxxxxxxxxxxxxxxxxx, var59);
                  if (axxxxxxxxxxxxxxxxxxxxxxxxxx != null && !axxxxxxxxxxxxxxxxxxxxxxxxxx.spr_u2476__u2026_()) {
                     sprsuja axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = new sprsuja(0.0F, 0.0F);
                     sprsuja[] axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = (sprsuja[])axxxxxxxxxxxxxxxxx.get(axxxxxxxxxxxxxxxxxxxxxxx);
                     if (chart.spr_u250C__u00B6_() >= 90 && chart.spr_u250C__u00B6_() < 270) {
                        axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx.spr_u25A0__u253F_(var59[1].spr_u2546__uFEFF__u2014_());
                        axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx.spr_u2514__u253F_((axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx[1].spr_u3181_() + var59[1].spr_u3181_()) / 2.0F);
                     } else {
                        axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx.spr_u25A0__u253F_(var59[0].spr_u2546__uFEFF__u2014_());
                        axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx.spr_u2514__u253F_((axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx[0].spr_u3181_() + var59[0].spr_u3181_()) / 2.0F);
                     }

                     Object[] var69 = new Object[3];
                     var10002 = true;
                     Object[] axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = var69;
                     axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx[0] = axxxxxxxxxxxxxxxxxxx;
                     axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx[1] = axxxxxxxxxxxxxxxxxxxxxxxxx;
                     axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx[2] = axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx;
                     sprovja.spr_u2122__u2446__uFEFF__u2014_(axxxxxxxx, axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx);
                  }
               }

               axxxxxxxxxxxxxxxxxx++;
               sprovja.spr_u2122__u2446__uFEFF__u2014_(axxxxxxxxxxxxx, axxxxxxxxxxxxxxxxxxxxxx);
               axxxxxxxxxxxxxxxxx = axxxxxxxxxxxxxxxxxxxxxx;
            }

            spr_u222F__u2109_(g, chart, axxxxxxxxxxxxxxxx, axxxxxxxxxxxxx);
            sprioba.spr_u2524__u2102_(g, chart, axxxxxxxx);
         }
      }
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static sprwvn spr_u2513__u2109_/* $VF was: spr_u2513__u2109_*/(
      sprxaa g, sprlmba chart, sprqrba aSeries, sprpeja plotAreaRect, float categoryAxisY, double categoryAxisCrossAt, int maxPointsCount
   ) {
      sprwvn a = new sprwvn();
      if (maxPointsCount < 2) {
         return a;
      } else {
         sprdmba ax;
         sprdmba axx;
         sprdmba var10000;
         if (aSeries.spr_u2517__u2103_() == sprpiba.spr_u201D_) {
            axx = chart.spr_u2247__u3004_();
            ax = chart.spr_u2156__u3004_();
            var10000 = axx;
         } else {
            axx = chart.spr_u222B__u3004_();
            ax = chart.spr_u222C__u3004_();
            var10000 = axx;
         }

         if (var10000.spr_u25A5__u2026_() == sproaba.spr_u2031_) {
            return spr_u2531__u2109_(g, chart, aSeries, plotAreaRect, categoryAxisY, (float)categoryAxisCrossAt);
         } else {
            int axxx = chart.spr_u2026__u3004_().spr_u2593__u00AC_();
            double axxxx = ax.spr_u232E__u2018_() ? ax.spr_u2021__u3004_(ax.spr_u2510__u00A9_()) : ax.spr_u2510__u00A9_();
            double axxxxx = ax.spr_u232E__u2018_() ? ax.spr_u2021__u3004_(ax.spr_u2551__u00A9_()) : ax.spr_u2551__u00A9_();
            categoryAxisCrossAt = ax.spr_u232E__u2018_() ? ax.spr_u2021__u3004_(categoryAxisCrossAt) : categoryAxisCrossAt;
            boolean axxxxxx = aSeries.spr_u233B__u00B6_();
            sprsnba axxxxxxx = aSeries.spr_u2594__u2103_();
            int axxxxxxxx = 0;
            sprpeja var56;
            if (!axx.spr_u215A__u00B6_() && !chart.spr_u322F__u20E0__u2026_()) {
               if ((axxxxxxxx = maxPointsCount - 1) == 0) {
                  axxxxxxxx = 1;
               }

               var56 = plotAreaRect;
            } else {
               axxxxxxxx = maxPointsCount;
               var56 = plotAreaRect;
            }

            double axxxxxxxxx = (double)var56.spr_u222B__u00AC_() / axxxxxxxx;
            sprwvn axxxxxxxxxx = new sprwvn();
            int axxxxxxxxxxx = aSeries.spr_u250D__uFEFF__u2014_();
            sprwvn axxxxxxxxxxxx = new sprwvn();
            sprvuba axxxxxxxxxxxxx = aSeries.spr_u2550__u2109_();
            double axxxxxxxxxxxxxx = 0.0;

            int axxxxxxxxxxxxxxx;
            for (int var57 = axxxxxxxxxxxxxxx = 0; var57 < maxPointsCount; var57 = ++axxxxxxxxxxxxxxx) {
               sprloba axxxxxxxxxxxxxxxx;
               if ((axxxxxxxxxxxxxxxx = axxxxxxxxxxxxx.spr_u258A__u2109_(axxxxxxxxxxxxxxx)) != null && !axxxxxxxxxxxxxxxx.spr_u2476__u2026_()) {
                  axxxxxxxxxxxxxx += axxxxxxxxxxxxxxxx.spr_u215F__u2026_();
               }
            }

            axxxxxxxxxxxxxx /= maxPointsCount;

            for (int var58 = axxxxxxxxxxxxxxx = 0; var58 < maxPointsCount; var58 = ++axxxxxxxxxxxxxxx) {
               sprloba axxxxxxxxxxxxxxxx = axxxxxxxxxxxxx.spr_u258A__u2109_(axxxxxxxxxxxxxxx);
               double axxxxxxxxxxxxxxxxx = (float)axxxxxxxxx * axxxxxxxxxxxxxxx + 1.0F;
               if (axx.spr_u215A__u00B6_() || chart.spr_u322F__u20E0__u2026_()) {
                  axxxxxxxxxxxxxxxxx += (float)(axxxxxxxxx / 2.0);
               }

               sprloba var59;
               if (axx.spr_u2022__u2018_()) {
                  axxxxxxxxxxxxxxxxx = plotAreaRect.spr_u2546__uFEFF__u2014_() + plotAreaRect.spr_u222B__u00AC_() - axxxxxxxxxxxxxxxxx;
                  var59 = axxxxxxxxxxxxxxxx;
               } else {
                  axxxxxxxxxxxxxxxxx = plotAreaRect.spr_u2546__uFEFF__u2014_() + axxxxxxxxxxxxxxxxx;
                  var59 = axxxxxxxxxxxxxxxx;
               }

               if (var59 != null) {
                  double axxxxxxxxxxxxxxxxxx = categoryAxisY;
                  double axxxxxxxxxxxxxxxxxxx = (axxxxxxxxxxxxxxxx.spr_u215F__u2026_() - categoryAxisCrossAt) / (axxxx - axxxxx) * plotAreaRect.spr_u2525__uFEFF__u2014_();
                  if (!ax.spr_u2022__u2018_()) {
                     axxxxxxxxxxxxxxxxxx -= axxxxxxxxxxxxxxxxxxx >= 0.0 ? axxxxxxxxxxxxxxxxxxx : 0.0;
                  } else {
                     axxxxxxxxxxxxxxxxxx += axxxxxxxxxxxxxxxxxxx;
                  }

                  sprsuja axxxxxxxxxxxxxxxxxxxx;
                  sprrtba axxxxxxxxxxxxxxxxxxxxx;
                  float axxxxxxxxxxxxxxxxxxxxxx;
                  float axxxxxxxxxxxxxxxxxxxxxxx;
                  sprrtba var60;
                  label134: {
                     axxxxxxxxxxxxxxxxxxxx = new sprsuja((float)axxxxxxxxxxxxxxxxx, (float)axxxxxxxxxxxxxxxxxx);
                     sprovja.spr_u2122__u2446__uFEFF__u2014_(axxxxxxxxxxxx, axxxxxxxxxxxxxxxxxxxx);
                     axxxxxxxxxxxxxxxxxxxxx = aSeries.spr_u2514__u2109_();
                     axxxxxxxxxxxxxxxxxxxxxx = 0.0F;
                     axxxxxxxxxxxxxxxxxxxxxxx = 0.0F;
                     if (axxxxxxxxxxxxxxxxxxxxx != null) {
                        switch (sprpoba.spr_u2031_[axxxxxxxxxxxxxxxxxxxxx.spr_u2583_().ordinal()]) {
                           case 1:

                              axxxxxxxxxxxxxxxxxxxxxxx = axxxxxxxxxxxxxxxxxxxxxx = Float.parseFloat(
                                 String.valueOf(plotAreaRect.spr_u2525__uFEFF__u2014_() / (ax.spr_u00AC_.size() - 1) * (axxxxxxxxxxxxxxxxxxxxx.spr_uFE3C__u2026_() / ax.spr_u2154__u2026_()))
                              );
                              var60 = axxxxxxxxxxxxxxxxxxxxx;
                              break label134;
                           case 2:
                              axxxxxxxxxxxxxxxxxxxxxxx = axxxxxxxxxxxxxxxxxxxxxx = Float.parseFloat(
                                 String.valueOf(
                                    plotAreaRect.spr_u2525__uFEFF__u2014_() / (ax.spr_u00AC_.size() - 1)
                                       * (axxxxxxxxxxxxxxxx.spr_u215F__u2026_() / ax.spr_u2154__u2026_() * (axxxxxxxxxxxxxxxxxxxxx.spr_uFE3C__u2026_() / 100.0))
                                 )
                              );
                              var60 = axxxxxxxxxxxxxxxxxxxxx;
                              break label134;
                           case 3:
                              double axxxxxxxxxxxxxxxxxxxxxxxxxx = 0.0;

                              sprpeja var61;
                              label122: {
                                 try {
                                    axxxxxxxxxxxxxxxxxxxxxxxxxx = axxxxxxxxxxxxxxxxxxxxx.spr_u2156__u2026_().size() > axxxxxxxxxxxxxxx
                                       ? sprpkja.spr_u250A__u2019_(axxxxxxxxxxxxxxxxxxxxx.spr_u2156__u2026_().spr_u232C__u00A9_(axxxxxxxxxxxxxxx))
                                       : 0.0;
                                 } catch (Exception var47) {
                                    var61 = plotAreaRect;
                                    spraqaa.spr_u232C__u25A4_(var47);
                                    break label122;
                                 }

                                 var61 = plotAreaRect;
                              }

                              axxxxxxxxxxxxxxxxxxxxxx = Float.parseFloat(
                                 String.valueOf(var61.spr_u2525__uFEFF__u2014_() / (ax.spr_u00AC_.size() - 1) * (axxxxxxxxxxxxxxxxxxxxxxxxxx / ax.spr_u2154__u2026_()))
                              );

                              sprpeja var62;
                              label117: {
                                 try {
                                    axxxxxxxxxxxxxxxxxxxxxxxxxx = axxxxxxxxxxxxxxxxxxxxx.spr_u233E__u2018_().size() > axxxxxxxxxxxxxxx
                                       ? sprpkja.spr_u250A__u2019_(axxxxxxxxxxxxxxxxxxxxx.spr_u233E__u2018_().spr_u232C__u00A9_(axxxxxxxxxxxxxxx))
                                       : 0.0;
                                 } catch (Exception var46) {
                                    var62 = plotAreaRect;
                                    spraqaa.spr_u232C__u25A4_(var46);
                                    break label117;
                                 }

                                 var62 = plotAreaRect;
                              }

                              axxxxxxxxxxxxxxxxxxxxxxx = Float.parseFloat(
                                 String.valueOf(var62.spr_u2525__uFEFF__u2014_() / (ax.spr_u00AC_.size() - 1) * (axxxxxxxxxxxxxxxxxxxxxxxxxx / ax.spr_u2154__u2026_()))
                              );
                              var60 = axxxxxxxxxxxxxxxxxxxxx;
                              break label134;
                           case 4:
                              axxxxxxxxxxxxxxxxxxxxxxx = axxxxxxxxxxxxxxxxxxxxxx = Float.parseFloat(
                                 String.valueOf(plotAreaRect.spr_u2525__uFEFF__u2014_() / (ax.spr_u00AC_.size() - 1) * axxxxxxxxxxxxxx * axxxxxxxxxxxxxxxxxxxxx.spr_uFE3C__u2026_())
                              );
                              float axxxxxxxxxxxxxxxxxxxxxxxx = (float)((axxxxxxxxxxxxxx - categoryAxisCrossAt) / (axxxx - axxxxx) * plotAreaRect.spr_u2525__uFEFF__u2014_())
                                 - plotAreaRect.spr_u3181_() / maxPointsCount;
                              sprsuja axxxxxxxxxxxxxxxxxxxxxxxxx = new sprsuja(axxxxxxxxxxxxxxxxxxxx.spr_u2546__uFEFF__u2014_(), axxxxxxxxxxxxxxxxxxxxxxxx);
                              var60 = axxxxxxxxxxxxxxxxxxxxx;
                              axxxxxxxxxxxxxxxxxxxxx.spr_u3028__u3004_(axxxxxxxxxxxxxxxxxxxxxxxxx, axxxxxxxxxxxxxxxxxxxxxx, axxxxxxxxxxxxxxxxxxxxxxx);
                              break label134;
                           case 5:
                              axxxxxxxxxxxxxxxxxxxxxxx = plotAreaRect.spr_u2525__uFEFF__u2014_() > plotAreaRect.spr_u222B__u00AC_()
                                 ? (axxxxxxxxxxxxxxxxxxxxxx = (float)(plotAreaRect.spr_u2525__uFEFF__u2014_() / (ax.spr_u00AC_.size() - 1) * 0.8))
                                 : (axxxxxxxxxxxxxxxxxxxxxx = (float)(plotAreaRect.spr_u2525__uFEFF__u2014_() / (ax.spr_u00AC_.size() - 1) * 1.2));
                        }
                     }

                     var60 = axxxxxxxxxxxxxxxxxxxxx;
                  }

                  if (var60.spr_u2583_() != sprokba.spr_u2031_) {
                     axxxxxxxxxxxxxxxxxxxxx.spr_u3028__u3004_(axxxxxxxxxxxxxxxxxxxx, axxxxxxxxxxxxxxxxxxxxxx, axxxxxxxxxxxxxxxxxxxxxxx);
                  }
               } else {
                  sprovja.spr_u2122__u2446__uFEFF__u2014_(axxxxxxxxxxxx, new sprsuja((float)axxxxxxxxxxxxxxxxx, categoryAxisY));
               }
            }

            sprovja.spr_u2122__u2446__uFEFF__u2014_(axxxxxxxxxx, axxxxxxxxxxxx);
            spr_u2556__u2103_(g, aSeries, axxxxxxxxxx, categoryAxisY, axxxxxx, axxxxxxx, a, axx, plotAreaRect);
            return a;
         }
      }
   }

    private static /* synthetic */ boolean spr_u2533__u2109_(sprvz seriesLinePoint1, sprvz seriesLinePoint0, int j) {
        sprsuja a = ((sprsuja[])seriesLinePoint1.spr_u232C__u00A9_(j - 1))[0];
        sprsuja a2 = ((sprsuja[])seriesLinePoint1.spr_u232C__u00A9_(j))[0];
        sprsuja a3 = ((sprsuja[])seriesLinePoint0.spr_u232C__u00A9_(j - 1))[0];
        sprsuja a4 = ((sprsuja[])seriesLinePoint0.spr_u232C__u00A9_(j))[0];
        return a.spr_u3181_() < a3.spr_u3181_() && a2.spr_u3181_() < a4.spr_u3181_();
    }


    private static com.spire.presentation.packages.sprsuja[] spr_u2509__u2109_(com.spire.presentation.packages.sprwvn arg0, com.spire.presentation.packages.sprqrba arg1, float arg2) {
      java.util.ArrayList recoveredValue1 = new java.util.ArrayList();
      java.util.ArrayList recoveredValue2 = recoveredValue1;
      com.spire.presentation.packages.sprvuba recoveredValue3 = ((com.spire.presentation.packages.sprqrba)(arg1)).spr_u2550__u2109_();
      com.spire.presentation.packages.sprvuba recoveredValue4 = recoveredValue3;
      int recoveredValue5 = 0;
      int recoveredValue6 = ((com.spire.presentation.packages.sprwvn)(arg0)).size();
      int recoveredValue7 = recoveredValue6;
      int recoveredValue8 = (int)(recoveredValue5);
      int recoveredValue9 = (int)(recoveredValue5);
      looprecoveredValue10: while (true) {
         if (recoveredValue9 >= recoveredValue7) {
            int recoveredValue11 = ((java.util.List)(recoveredValue2)).size();
            int recoveredValue12 = recoveredValue11;
            int recoveredValue13 = (recoveredValue11 * 2);
            com.spire.presentation.packages.sprsuja[] recoveredValue14 = new com.spire.presentation.packages.sprsuja[recoveredValue13];
            com.spire.presentation.packages.sprsuja[] recoveredValue15 = recoveredValue14;
            int recoveredValue16 = 0;
            int recoveredValue17 = (int)(recoveredValue16);
            int recoveredValue18 = (int)(0);
            looprecoveredValue19: while (true) {
               if (recoveredValue18 >= recoveredValue12) {
                  return (com.spire.presentation.packages.sprsuja[])(recoveredValue15);
               } else {
                  java.lang.Object recoveredValue20 = ((java.util.List)(recoveredValue2)).get((int)(recoveredValue17));
                  com.spire.presentation.packages.sprsuja recoveredValue21 = (com.spire.presentation.packages.sprsuja)((java.lang.Object)(recoveredValue20));
                  ((java.lang.Object[])(recoveredValue15))[recoveredValue17] = recoveredValue21;
                  int recoveredValue22 = recoveredValue15.length;
                  int recoveredValue23 = (recoveredValue22 - 1);
                  int recoveredValue24 = (recoveredValue23 - recoveredValue17);
                  com.spire.presentation.packages.sprsuja recoveredValue28 = new com.spire.presentation.packages.sprsuja((float)((((com.spire.presentation.packages.sprsuja)((recoveredValue15[recoveredValue17]))).spr_u2546__uFEFF__u2014_())), (float)(arg2));
                  int recoveredValue29 = recoveredValue17 + (1);
                  ((java.lang.Object[])(recoveredValue15))[recoveredValue24] = recoveredValue28;
                  int recoveredValue30 = (int)(recoveredValue29);
                  int recoveredValue31 = (int)(recoveredValue29);
                  recoveredValue17 = recoveredValue30;
                  recoveredValue18 = recoveredValue31;
                  continue looprecoveredValue19;
               }
            }
         } else {
            com.spire.presentation.packages.sprloba recoveredValue32 = ((com.spire.presentation.packages.sprvuba)(recoveredValue4)).spr_u258A__u2109_((int)(recoveredValue8));
            com.spire.presentation.packages.sprloba recoveredValue33 = recoveredValue32;
            java.lang.Object recoveredValue34 = ((com.spire.presentation.packages.sprwvn)(arg0)).get((int)(recoveredValue8));
            com.spire.presentation.packages.sprsuja recoveredValue35 = (com.spire.presentation.packages.sprsuja)((java.lang.Object)(recoveredValue34));
            com.spire.presentation.packages.sprsuja recoveredValue36 = recoveredValue35;
            if (recoveredValue33 == null) {
               int recoveredValue37 = 0;
               if (recoveredValue37 == 0) {
                  boolean recoveredValue38 = ((java.util.List)(recoveredValue2)).add((java.lang.Object)(recoveredValue36));
                  if (recoveredValue37 == 0) {
                     int recoveredValue39 = recoveredValue8 + (1);
                     int recoveredValue40 = (int)(recoveredValue39);
                     int recoveredValue41 = (int)(recoveredValue39);
                     recoveredValue8 = recoveredValue40;
                     recoveredValue9 = recoveredValue41;
                     continue looprecoveredValue10;
                  } else {
                     int recoveredValue42 = (recoveredValue8 + 1);
                     if (recoveredValue42 >= recoveredValue7) {
                        int recoveredValue43 = recoveredValue8 + (1);
                        int recoveredValue44 = (int)(recoveredValue43);
                        int recoveredValue45 = (int)(recoveredValue43);
                        recoveredValue8 = recoveredValue44;
                        recoveredValue9 = recoveredValue45;
                        continue looprecoveredValue10;
                     } else {
                        int recoveredValue46 = (recoveredValue8 + 1);
                        java.lang.Object recoveredValue47 = ((com.spire.presentation.packages.sprwvn)(arg0)).get((int)(recoveredValue46));
                        com.spire.presentation.packages.sprsuja recoveredValue48 = (com.spire.presentation.packages.sprsuja)((java.lang.Object)(recoveredValue47));
                        com.spire.presentation.packages.sprsuja recoveredValue49 = recoveredValue48;
                        com.spire.presentation.packages.sprsuja recoveredValue53 = new com.spire.presentation.packages.sprsuja((float)((((com.spire.presentation.packages.sprsuja)(recoveredValue49)).spr_u2546__uFEFF__u2014_())), (float)((((com.spire.presentation.packages.sprsuja)(recoveredValue36)).spr_u3181_())));
                        boolean recoveredValue54 = ((java.util.List)(recoveredValue2)).add((java.lang.Object)(recoveredValue53));
                        int recoveredValue55 = recoveredValue8 + (1);
                        int recoveredValue56 = (int)(recoveredValue55);
                        int recoveredValue57 = (int)(recoveredValue55);
                        recoveredValue8 = recoveredValue56;
                        recoveredValue9 = recoveredValue57;
                        continue looprecoveredValue10;
                     }
                  }
               } else {
                  int recoveredValue58 = (recoveredValue8 - 1);
                  if (recoveredValue58 < 0) {
                     boolean recoveredValue59 = ((java.util.List)(recoveredValue2)).add((java.lang.Object)(recoveredValue36));
                     if (recoveredValue37 == 0) {
                        int recoveredValue60 = recoveredValue8 + (1);
                        int recoveredValue61 = (int)(recoveredValue60);
                        int recoveredValue62 = (int)(recoveredValue60);
                        recoveredValue8 = recoveredValue61;
                        recoveredValue9 = recoveredValue62;
                        continue looprecoveredValue10;
                     } else {
                        int recoveredValue63 = (recoveredValue8 + 1);
                        if (recoveredValue63 >= recoveredValue7) {
                           int recoveredValue64 = recoveredValue8 + (1);
                           int recoveredValue65 = (int)(recoveredValue64);
                           int recoveredValue66 = (int)(recoveredValue64);
                           recoveredValue8 = recoveredValue65;
                           recoveredValue9 = recoveredValue66;
                           continue looprecoveredValue10;
                        } else {
                           int recoveredValue67 = (recoveredValue8 + 1);
                           java.lang.Object recoveredValue68 = ((com.spire.presentation.packages.sprwvn)(arg0)).get((int)(recoveredValue67));
                           com.spire.presentation.packages.sprsuja recoveredValue69 = (com.spire.presentation.packages.sprsuja)((java.lang.Object)(recoveredValue68));
                           com.spire.presentation.packages.sprsuja recoveredValue70 = recoveredValue69;
                           com.spire.presentation.packages.sprsuja recoveredValue74 = new com.spire.presentation.packages.sprsuja((float)((((com.spire.presentation.packages.sprsuja)(recoveredValue70)).spr_u2546__uFEFF__u2014_())), (float)((((com.spire.presentation.packages.sprsuja)(recoveredValue36)).spr_u3181_())));
                           boolean recoveredValue75 = ((java.util.List)(recoveredValue2)).add((java.lang.Object)(recoveredValue74));
                           int recoveredValue76 = recoveredValue8 + (1);
                           int recoveredValue77 = (int)(recoveredValue76);
                           int recoveredValue78 = (int)(recoveredValue76);
                           recoveredValue8 = recoveredValue77;
                           recoveredValue9 = recoveredValue78;
                           continue looprecoveredValue10;
                        }
                     }
                  } else {
                     int recoveredValue79 = (recoveredValue8 - 1);
                     java.lang.Object recoveredValue80 = ((com.spire.presentation.packages.sprwvn)(arg0)).get((int)(recoveredValue79));
                     com.spire.presentation.packages.sprsuja recoveredValue81 = (com.spire.presentation.packages.sprsuja)((java.lang.Object)(recoveredValue80));
                     com.spire.presentation.packages.sprsuja recoveredValue82 = recoveredValue81;
                     com.spire.presentation.packages.sprsuja recoveredValue86 = new com.spire.presentation.packages.sprsuja((float)((((com.spire.presentation.packages.sprsuja)(recoveredValue82)).spr_u2546__uFEFF__u2014_())), (float)((((com.spire.presentation.packages.sprsuja)(recoveredValue36)).spr_u3181_())));
                     boolean recoveredValue87 = ((java.util.List)(recoveredValue2)).add((java.lang.Object)(recoveredValue86));
                     boolean recoveredValue88 = ((java.util.List)(recoveredValue2)).add((java.lang.Object)(recoveredValue36));
                     if (recoveredValue37 == 0) {
                        int recoveredValue89 = recoveredValue8 + (1);
                        int recoveredValue90 = (int)(recoveredValue89);
                        int recoveredValue91 = (int)(recoveredValue89);
                        recoveredValue8 = recoveredValue90;
                        recoveredValue9 = recoveredValue91;
                        continue looprecoveredValue10;
                     } else {
                        int recoveredValue92 = (recoveredValue8 + 1);
                        if (recoveredValue92 >= recoveredValue7) {
                           int recoveredValue93 = recoveredValue8 + (1);
                           int recoveredValue94 = (int)(recoveredValue93);
                           int recoveredValue95 = (int)(recoveredValue93);
                           recoveredValue8 = recoveredValue94;
                           recoveredValue9 = recoveredValue95;
                           continue looprecoveredValue10;
                        } else {
                           int recoveredValue96 = (recoveredValue8 + 1);
                           java.lang.Object recoveredValue97 = ((com.spire.presentation.packages.sprwvn)(arg0)).get((int)(recoveredValue96));
                           com.spire.presentation.packages.sprsuja recoveredValue98 = (com.spire.presentation.packages.sprsuja)((java.lang.Object)(recoveredValue97));
                           com.spire.presentation.packages.sprsuja recoveredValue99 = recoveredValue98;
                           com.spire.presentation.packages.sprsuja recoveredValue103 = new com.spire.presentation.packages.sprsuja((float)((((com.spire.presentation.packages.sprsuja)(recoveredValue99)).spr_u2546__uFEFF__u2014_())), (float)((((com.spire.presentation.packages.sprsuja)(recoveredValue36)).spr_u3181_())));
                           boolean recoveredValue104 = ((java.util.List)(recoveredValue2)).add((java.lang.Object)(recoveredValue103));
                           int recoveredValue105 = recoveredValue8 + (1);
                           int recoveredValue106 = (int)(recoveredValue105);
                           int recoveredValue107 = (int)(recoveredValue105);
                           recoveredValue8 = recoveredValue106;
                           recoveredValue9 = recoveredValue107;
                           continue looprecoveredValue10;
                        }
                     }
                  }
               }
            } else {
               boolean recoveredValue108 = ((com.spire.presentation.packages.sprloba)(recoveredValue33)).spr_u2476__u2026_();
               if ((recoveredValue108 ? 1 : 0) == 0) {
                  int recoveredValue109 = 0;
                  if (recoveredValue109 == 0) {
                     boolean recoveredValue110 = ((java.util.List)(recoveredValue2)).add((java.lang.Object)(recoveredValue36));
                     if (recoveredValue109 == 0) {
                        int recoveredValue111 = recoveredValue8 + (1);
                        int recoveredValue112 = (int)(recoveredValue111);
                        int recoveredValue113 = (int)(recoveredValue111);
                        recoveredValue8 = recoveredValue112;
                        recoveredValue9 = recoveredValue113;
                        continue looprecoveredValue10;
                     } else {
                        int recoveredValue114 = (recoveredValue8 + 1);
                        if (recoveredValue114 >= recoveredValue7) {
                           int recoveredValue115 = recoveredValue8 + (1);
                           int recoveredValue116 = (int)(recoveredValue115);
                           int recoveredValue117 = (int)(recoveredValue115);
                           recoveredValue8 = recoveredValue116;
                           recoveredValue9 = recoveredValue117;
                           continue looprecoveredValue10;
                        } else {
                           int recoveredValue118 = (recoveredValue8 + 1);
                           java.lang.Object recoveredValue119 = ((com.spire.presentation.packages.sprwvn)(arg0)).get((int)(recoveredValue118));
                           com.spire.presentation.packages.sprsuja recoveredValue120 = (com.spire.presentation.packages.sprsuja)((java.lang.Object)(recoveredValue119));
                           com.spire.presentation.packages.sprsuja recoveredValue121 = recoveredValue120;
                           com.spire.presentation.packages.sprsuja recoveredValue125 = new com.spire.presentation.packages.sprsuja((float)((((com.spire.presentation.packages.sprsuja)(recoveredValue121)).spr_u2546__uFEFF__u2014_())), (float)((((com.spire.presentation.packages.sprsuja)(recoveredValue36)).spr_u3181_())));
                           boolean recoveredValue126 = ((java.util.List)(recoveredValue2)).add((java.lang.Object)(recoveredValue125));
                           int recoveredValue127 = recoveredValue8 + (1);
                           int recoveredValue128 = (int)(recoveredValue127);
                           int recoveredValue129 = (int)(recoveredValue127);
                           recoveredValue8 = recoveredValue128;
                           recoveredValue9 = recoveredValue129;
                           continue looprecoveredValue10;
                        }
                     }
                  } else {
                     int recoveredValue130 = (recoveredValue8 - 1);
                     if (recoveredValue130 < 0) {
                        boolean recoveredValue131 = ((java.util.List)(recoveredValue2)).add((java.lang.Object)(recoveredValue36));
                        if (recoveredValue109 == 0) {
                           int recoveredValue132 = recoveredValue8 + (1);
                           int recoveredValue133 = (int)(recoveredValue132);
                           int recoveredValue134 = (int)(recoveredValue132);
                           recoveredValue8 = recoveredValue133;
                           recoveredValue9 = recoveredValue134;
                           continue looprecoveredValue10;
                        } else {
                           int recoveredValue135 = (recoveredValue8 + 1);
                           if (recoveredValue135 >= recoveredValue7) {
                              int recoveredValue136 = recoveredValue8 + (1);
                              int recoveredValue137 = (int)(recoveredValue136);
                              int recoveredValue138 = (int)(recoveredValue136);
                              recoveredValue8 = recoveredValue137;
                              recoveredValue9 = recoveredValue138;
                              continue looprecoveredValue10;
                           } else {
                              int recoveredValue139 = (recoveredValue8 + 1);
                              java.lang.Object recoveredValue140 = ((com.spire.presentation.packages.sprwvn)(arg0)).get((int)(recoveredValue139));
                              com.spire.presentation.packages.sprsuja recoveredValue141 = (com.spire.presentation.packages.sprsuja)((java.lang.Object)(recoveredValue140));
                              com.spire.presentation.packages.sprsuja recoveredValue142 = recoveredValue141;
                              com.spire.presentation.packages.sprsuja recoveredValue146 = new com.spire.presentation.packages.sprsuja((float)((((com.spire.presentation.packages.sprsuja)(recoveredValue142)).spr_u2546__uFEFF__u2014_())), (float)((((com.spire.presentation.packages.sprsuja)(recoveredValue36)).spr_u3181_())));
                              boolean recoveredValue147 = ((java.util.List)(recoveredValue2)).add((java.lang.Object)(recoveredValue146));
                              int recoveredValue148 = recoveredValue8 + (1);
                              int recoveredValue149 = (int)(recoveredValue148);
                              int recoveredValue150 = (int)(recoveredValue148);
                              recoveredValue8 = recoveredValue149;
                              recoveredValue9 = recoveredValue150;
                              continue looprecoveredValue10;
                           }
                        }
                     } else {
                        int recoveredValue151 = (recoveredValue8 - 1);
                        java.lang.Object recoveredValue152 = ((com.spire.presentation.packages.sprwvn)(arg0)).get((int)(recoveredValue151));
                        com.spire.presentation.packages.sprsuja recoveredValue153 = (com.spire.presentation.packages.sprsuja)((java.lang.Object)(recoveredValue152));
                        com.spire.presentation.packages.sprsuja recoveredValue154 = recoveredValue153;
                        com.spire.presentation.packages.sprsuja recoveredValue158 = new com.spire.presentation.packages.sprsuja((float)((((com.spire.presentation.packages.sprsuja)(recoveredValue154)).spr_u2546__uFEFF__u2014_())), (float)((((com.spire.presentation.packages.sprsuja)(recoveredValue36)).spr_u3181_())));
                        boolean recoveredValue159 = ((java.util.List)(recoveredValue2)).add((java.lang.Object)(recoveredValue158));
                        boolean recoveredValue160 = ((java.util.List)(recoveredValue2)).add((java.lang.Object)(recoveredValue36));
                        if (recoveredValue109 == 0) {
                           int recoveredValue161 = recoveredValue8 + (1);
                           int recoveredValue162 = (int)(recoveredValue161);
                           int recoveredValue163 = (int)(recoveredValue161);
                           recoveredValue8 = recoveredValue162;
                           recoveredValue9 = recoveredValue163;
                           continue looprecoveredValue10;
                        } else {
                           int recoveredValue164 = (recoveredValue8 + 1);
                           if (recoveredValue164 >= recoveredValue7) {
                              int recoveredValue165 = recoveredValue8 + (1);
                              int recoveredValue166 = (int)(recoveredValue165);
                              int recoveredValue167 = (int)(recoveredValue165);
                              recoveredValue8 = recoveredValue166;
                              recoveredValue9 = recoveredValue167;
                              continue looprecoveredValue10;
                           } else {
                              int recoveredValue168 = (recoveredValue8 + 1);
                              java.lang.Object recoveredValue169 = ((com.spire.presentation.packages.sprwvn)(arg0)).get((int)(recoveredValue168));
                              com.spire.presentation.packages.sprsuja recoveredValue170 = (com.spire.presentation.packages.sprsuja)((java.lang.Object)(recoveredValue169));
                              com.spire.presentation.packages.sprsuja recoveredValue171 = recoveredValue170;
                              com.spire.presentation.packages.sprsuja recoveredValue175 = new com.spire.presentation.packages.sprsuja((float)((((com.spire.presentation.packages.sprsuja)(recoveredValue171)).spr_u2546__uFEFF__u2014_())), (float)((((com.spire.presentation.packages.sprsuja)(recoveredValue36)).spr_u3181_())));
                              boolean recoveredValue176 = ((java.util.List)(recoveredValue2)).add((java.lang.Object)(recoveredValue175));
                              int recoveredValue177 = recoveredValue8 + (1);
                              int recoveredValue178 = (int)(recoveredValue177);
                              int recoveredValue179 = (int)(recoveredValue177);
                              recoveredValue8 = recoveredValue178;
                              recoveredValue9 = recoveredValue179;
                              continue looprecoveredValue10;
                           }
                        }
                     }
                  }
               } else {
                  int recoveredValue180 = 1;
                  if (recoveredValue180 == 0) {
                     boolean recoveredValue181 = ((java.util.List)(recoveredValue2)).add((java.lang.Object)(recoveredValue36));
                     if (recoveredValue180 == 0) {
                        int recoveredValue182 = recoveredValue8 + (1);
                        int recoveredValue183 = (int)(recoveredValue182);
                        int recoveredValue184 = (int)(recoveredValue182);
                        recoveredValue8 = recoveredValue183;
                        recoveredValue9 = recoveredValue184;
                        continue looprecoveredValue10;
                     } else {
                        int recoveredValue185 = (recoveredValue8 + 1);
                        if (recoveredValue185 >= recoveredValue7) {
                           int recoveredValue186 = recoveredValue8 + (1);
                           int recoveredValue187 = (int)(recoveredValue186);
                           int recoveredValue188 = (int)(recoveredValue186);
                           recoveredValue8 = recoveredValue187;
                           recoveredValue9 = recoveredValue188;
                           continue looprecoveredValue10;
                        } else {
                           int recoveredValue189 = (recoveredValue8 + 1);
                           java.lang.Object recoveredValue190 = ((com.spire.presentation.packages.sprwvn)(arg0)).get((int)(recoveredValue189));
                           com.spire.presentation.packages.sprsuja recoveredValue191 = (com.spire.presentation.packages.sprsuja)((java.lang.Object)(recoveredValue190));
                           com.spire.presentation.packages.sprsuja recoveredValue192 = recoveredValue191;
                           com.spire.presentation.packages.sprsuja recoveredValue196 = new com.spire.presentation.packages.sprsuja((float)((((com.spire.presentation.packages.sprsuja)(recoveredValue192)).spr_u2546__uFEFF__u2014_())), (float)((((com.spire.presentation.packages.sprsuja)(recoveredValue36)).spr_u3181_())));
                           boolean recoveredValue197 = ((java.util.List)(recoveredValue2)).add((java.lang.Object)(recoveredValue196));
                           int recoveredValue198 = recoveredValue8 + (1);
                           int recoveredValue199 = (int)(recoveredValue198);
                           int recoveredValue200 = (int)(recoveredValue198);
                           recoveredValue8 = recoveredValue199;
                           recoveredValue9 = recoveredValue200;
                           continue looprecoveredValue10;
                        }
                     }
                  } else {
                     int recoveredValue201 = (recoveredValue8 - 1);
                     if (recoveredValue201 < 0) {
                        boolean recoveredValue202 = ((java.util.List)(recoveredValue2)).add((java.lang.Object)(recoveredValue36));
                        if (recoveredValue180 == 0) {
                           int recoveredValue203 = recoveredValue8 + (1);
                           int recoveredValue204 = (int)(recoveredValue203);
                           int recoveredValue205 = (int)(recoveredValue203);
                           recoveredValue8 = recoveredValue204;
                           recoveredValue9 = recoveredValue205;
                           continue looprecoveredValue10;
                        } else {
                           int recoveredValue206 = (recoveredValue8 + 1);
                           if (recoveredValue206 >= recoveredValue7) {
                              int recoveredValue207 = recoveredValue8 + (1);
                              int recoveredValue208 = (int)(recoveredValue207);
                              int recoveredValue209 = (int)(recoveredValue207);
                              recoveredValue8 = recoveredValue208;
                              recoveredValue9 = recoveredValue209;
                              continue looprecoveredValue10;
                           } else {
                              int recoveredValue210 = (recoveredValue8 + 1);
                              java.lang.Object recoveredValue211 = ((com.spire.presentation.packages.sprwvn)(arg0)).get((int)(recoveredValue210));
                              com.spire.presentation.packages.sprsuja recoveredValue212 = (com.spire.presentation.packages.sprsuja)((java.lang.Object)(recoveredValue211));
                              com.spire.presentation.packages.sprsuja recoveredValue213 = recoveredValue212;
                              com.spire.presentation.packages.sprsuja recoveredValue217 = new com.spire.presentation.packages.sprsuja((float)((((com.spire.presentation.packages.sprsuja)(recoveredValue213)).spr_u2546__uFEFF__u2014_())), (float)((((com.spire.presentation.packages.sprsuja)(recoveredValue36)).spr_u3181_())));
                              boolean recoveredValue218 = ((java.util.List)(recoveredValue2)).add((java.lang.Object)(recoveredValue217));
                              int recoveredValue219 = recoveredValue8 + (1);
                              int recoveredValue220 = (int)(recoveredValue219);
                              int recoveredValue221 = (int)(recoveredValue219);
                              recoveredValue8 = recoveredValue220;
                              recoveredValue9 = recoveredValue221;
                              continue looprecoveredValue10;
                           }
                        }
                     } else {
                        int recoveredValue222 = (recoveredValue8 - 1);
                        java.lang.Object recoveredValue223 = ((com.spire.presentation.packages.sprwvn)(arg0)).get((int)(recoveredValue222));
                        com.spire.presentation.packages.sprsuja recoveredValue224 = (com.spire.presentation.packages.sprsuja)((java.lang.Object)(recoveredValue223));
                        com.spire.presentation.packages.sprsuja recoveredValue225 = recoveredValue224;
                        com.spire.presentation.packages.sprsuja recoveredValue229 = new com.spire.presentation.packages.sprsuja((float)((((com.spire.presentation.packages.sprsuja)(recoveredValue225)).spr_u2546__uFEFF__u2014_())), (float)((((com.spire.presentation.packages.sprsuja)(recoveredValue36)).spr_u3181_())));
                        boolean recoveredValue230 = ((java.util.List)(recoveredValue2)).add((java.lang.Object)(recoveredValue229));
                        boolean recoveredValue231 = ((java.util.List)(recoveredValue2)).add((java.lang.Object)(recoveredValue36));
                        if (recoveredValue180 == 0) {
                           int recoveredValue232 = recoveredValue8 + (1);
                           int recoveredValue233 = (int)(recoveredValue232);
                           int recoveredValue234 = (int)(recoveredValue232);
                           recoveredValue8 = recoveredValue233;
                           recoveredValue9 = recoveredValue234;
                           continue looprecoveredValue10;
                        } else {
                           int recoveredValue235 = (recoveredValue8 + 1);
                           if (recoveredValue235 >= recoveredValue7) {
                              int recoveredValue236 = recoveredValue8 + (1);
                              int recoveredValue237 = (int)(recoveredValue236);
                              int recoveredValue238 = (int)(recoveredValue236);
                              recoveredValue8 = recoveredValue237;
                              recoveredValue9 = recoveredValue238;
                              continue looprecoveredValue10;
                           } else {
                              int recoveredValue239 = (recoveredValue8 + 1);
                              java.lang.Object recoveredValue240 = ((com.spire.presentation.packages.sprwvn)(arg0)).get((int)(recoveredValue239));
                              com.spire.presentation.packages.sprsuja recoveredValue241 = (com.spire.presentation.packages.sprsuja)((java.lang.Object)(recoveredValue240));
                              com.spire.presentation.packages.sprsuja recoveredValue242 = recoveredValue241;
                              com.spire.presentation.packages.sprsuja recoveredValue246 = new com.spire.presentation.packages.sprsuja((float)((((com.spire.presentation.packages.sprsuja)(recoveredValue242)).spr_u2546__uFEFF__u2014_())), (float)((((com.spire.presentation.packages.sprsuja)(recoveredValue36)).spr_u3181_())));
                              boolean recoveredValue247 = ((java.util.List)(recoveredValue2)).add((java.lang.Object)(recoveredValue246));
                              int recoveredValue248 = recoveredValue8 + (1);
                              int recoveredValue249 = (int)(recoveredValue248);
                              int recoveredValue250 = (int)(recoveredValue248);
                              recoveredValue8 = recoveredValue249;
                              recoveredValue9 = recoveredValue250;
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


    private static /* synthetic */ boolean spr_u251B__u2109_(sprvz seriesLinePoint1, sprvz seriesLinePoint0, int j, sprsuja[][] crossPoints) {
        sprsuja a = ((sprsuja[])seriesLinePoint1.spr_u232C__u00A9_(j - 1))[0];
        sprsuja a2 = ((sprsuja[])seriesLinePoint1.spr_u232C__u00A9_(j))[0];
        sprsuja a3 = ((sprsuja[])seriesLinePoint0.spr_u232C__u00A9_(j - 1))[0];
        sprsuja a4 = ((sprsuja[])seriesLinePoint0.spr_u232C__u00A9_(j))[0];
        sprsuja a5 = null;
        sprsuja a6 = null;
        sprsuja[] sprsujaArray = new sprsuja[1];
        sprsujaArray[0] = a5;
        sprsuja[] a7 = sprsujaArray;
        boolean a8 = spranba.spr_u252F__u2109_(a, a2, a3, a4, a7);
        a5 = sprsujaArray[0];
        a = ((sprsuja[])seriesLinePoint1.spr_u232C__u00A9_(j - 1))[1];
        a2 = ((sprsuja[])seriesLinePoint1.spr_u232C__u00A9_(j))[1];
        a3 = ((sprsuja[])seriesLinePoint0.spr_u232C__u00A9_(j - 1))[1];
        a4 = ((sprsuja[])seriesLinePoint0.spr_u232C__u00A9_(j))[1];
        sprsuja[] sprsujaArray2 = new sprsuja[1];
        sprsujaArray2[0] = a6;
        sprsuja[] a9 = sprsujaArray2;
        boolean a10 = spranba.spr_u252F__u2109_(a, a2, a3, a4, a9);
        a6 = sprsujaArray2[0];
        crossPoints[0] = new sprsuja[2];
        spregba.spr_u258E__u322B__u20E1_(crossPoints[0]);
        crossPoints[0][0] = a5;
        crossPoints[0][1] = a6;
        return a8;
    }


   private static boolean spr_u252F__u2109_(sprsuja point1, sprsuja point2, sprsuja point3, sprsuja point4, sprsuja[] crossPoint) {
      boolean var10005 = false;
      crossPoint[0] = new sprsuja(0.0F, 0.0F);
      if (point1.spr_u2546__uFEFF__u2014_() != point2.spr_u2546__uFEFF__u2014_()
         && point3.spr_u2546__uFEFF__u2014_() != point4.spr_u2546__uFEFF__u2014_()) {
         float a = (point1.spr_u3181_() - point2.spr_u3181_()) / (point1.spr_u2546__uFEFF__u2014_() - point2.spr_u2546__uFEFF__u2014_());
         float ax = point1.spr_u3181_() - a * point1.spr_u2546__uFEFF__u2014_();
         float axx = (point3.spr_u3181_() - point4.spr_u3181_()) / (point3.spr_u2546__uFEFF__u2014_() - point4.spr_u2546__uFEFF__u2014_());
         float axxx = point3.spr_u3181_() - axx * point3.spr_u2546__uFEFF__u2014_();
         if (a == axx) {
            return false;
         }

         crossPoint[0].spr_u25A0__u253F_((axxx - ax) / (a - axx));
         crossPoint[0].spr_u2514__u253F_(a * crossPoint[0].spr_u2546__uFEFF__u2014_() + ax);
         return point1.spr_u2546__uFEFF__u2014_() < crossPoint[0].spr_u2546__uFEFF__u2014_()
               && point2.spr_u2546__uFEFF__u2014_() > crossPoint[0].spr_u2546__uFEFF__u2014_()
               && point3.spr_u2546__uFEFF__u2014_() < crossPoint[0].spr_u2546__uFEFF__u2014_()
               && point4.spr_u2546__uFEFF__u2014_() > crossPoint[0].spr_u2546__uFEFF__u2014_()
            || point1.spr_u2546__uFEFF__u2014_() > crossPoint[0].spr_u2546__uFEFF__u2014_()
               && point2.spr_u2546__uFEFF__u2014_() < crossPoint[0].spr_u2546__uFEFF__u2014_()
               && point3.spr_u2546__uFEFF__u2014_() > crossPoint[0].spr_u2546__uFEFF__u2014_()
               && point4.spr_u2546__uFEFF__u2014_() < crossPoint[0].spr_u2546__uFEFF__u2014_();
      } else {
         return false;
      }
   }

   private static sprwvn spr_u3027__u2103_(sprxaa g, sprlmba chart, sprqrba aSeries, sprpeja rect, float categoryAxisY, sprpiba axisGroupType) {
      sprwvn a = new sprwvn();
      sprxaba ax = sprxaba.spr_u233E_;
      sprumba axx;
      int axxx = (axx = chart.spr_u2026__u3004_()).spr_u2593__u00AC_();
      sprqrba axxxx;
      if ((axxxx = chart.spr_u2026__u3004_().spr_u21AE__u2109_(axisGroupType, ax)) == null) {
         return a;
      }

      sprdmba axxxxx;
      sprdmba axxxxxx;
      sprwvn axxxxxxx;
      if (axisGroupType == sprpiba.spr_u201D_) {
         axxxxxx = chart.spr_u2247__u3004_();
         axxxxx = chart.spr_u2156__u3004_();
         axxxxxxx = sprxmba.spr_u2159__u2102_(chart.spr_u2026__u3004_().spr_u258B__u2103_(), chart.spr_u2503__u2026_());
      } else {
         axxxxxx = chart.spr_u222B__u3004_();
         axxxxx = chart.spr_u222C__u3004_();
         axxxxxxx = sprxmba.spr_u2159__u2102_(chart.spr_u2026__u3004_().spr_u203B__u2109_(), chart.spr_u2503__u2026_());
      }

      float axxxxxxxx = 0.0F;
      sprdmba var10000;
      if (!axxxxx.spr_u2022__u2018_()) {
         axxxxxxxx = rect.spr_u3181_()
            + (float)axxxxx.spr_u2510__u00A9_()
               / (float)(axxxxx.spr_u2510__u00A9_() - axxxxx.spr_u2551__u00A9_())
               * rect.spr_u2525__uFEFF__u2014_();
         var10000 = axxxxx;
      } else {
         axxxxxxxx = rect.spr_u2518__u250A_()
            - (float)axxxxx.spr_u2510__u00A9_()
               / (float)(axxxxx.spr_u2510__u00A9_() - axxxxx.spr_u2551__u00A9_())
               * rect.spr_u2525__uFEFF__u2014_();
         var10000 = axxxxx;
      }

      double axxxxxxxxx = var10000.spr_u2551__u00A9_();
      double axxxxxxxxxx = axxxxx.spr_u2510__u00A9_();
      boolean axxxxxxxxxxx = axxxx.spr_u233B__u00B6_();
      sprsnba axxxxxxxxxxxx = axxxx.spr_u2594__u2103_();
      int axxxxxxxxxxxxx = axxxxxxx.size();
      sprozaa axxxxxxxxxxxxxx = axxxxxx.spr_u203C__u2018_();
      int axxxxxxxxxxxxxxx = (int)axxxxxx.spr_u2551__u00A9_();
      int axxxxxxxxxxxxxxxx = (int)axxxxxx.spr_u2510__u00A9_();
      int axxxxxxxxxxxxxxxxx = 0;
      sprpeja var76;
      if (!axxxxxx.spr_u215A__u00B6_() && !chart.spr_u322F__u20E0__u2026_()) {
         if ((axxxxxxxxxxxxxxxxx = sprquba.spr_u2512__u2103_(axxxxxxxxxxxxxx, axxxxxxxxxxxxxxxx, axxxxxxxxxxxxxxx, chart.spr_u2503__u2026_()))
            == 0) {
            axxxxxxxxxxxxxxxxx = 1;
         }

         var76 = rect;
      } else {
         axxxxxxxxxxxxxxxxx = sprquba.spr_u2512__u2103_(axxxxxxxxxxxxxx, axxxxxxxxxxxxxxxx, axxxxxxxxxxxxxxx, chart.spr_u2503__u2026_()) + 1;
         var76 = rect;
      }

      double axxxxxxxxxxxxxxxxxx = (double)var76.spr_u222B__u00AC_() / axxxxxxxxxxxxxxxxx;
      float axxxxxxxxxxxxxxxxxxx = 0.0F;
      sprwvn axxxxxxxxxxxxxxxxxxxx = new sprwvn();
      sprxaba[] var10002 = new sprxaba[1];
      boolean var10004 = true;
      var10002[0] = ax;
      sprvz axxxxxxxxxxxxxxxxxxxxx = axx.spr_u2511__u2109_(axisGroupType, var10002);
      sprwvn axxxxxxxxxxxxxxxxxxxxxx = new sprwvn();
      sprxaba[] var10003 = new sprxaba[1];
      boolean var10005 = true;
      var10003[0] = ax;
      int axxxxxxxxxxxxxxxxxxxxxxx = axx.spr_u2046__u2109_(aSeries, axisGroupType, var10003);
      sprqrba axxxxxxxxxxxxxxxxxxxxxxxx = null;
      if (axxxxxxxxxxxxxxxxxxxxxxx > 0) {
         int var10001 = axxxxxxxxxxxxxxxxxxxxxxx - 1;
         var10003 = new sprxaba[1];
         var10005 = true;
         var10003[0] = ax;
         axxxxxxxxxxxxxxxxxxxxxxxx = axx.spr_u252D__u2109_(var10001, axisGroupType, var10003);
      }

      if (axxxxxxxxxxxxxxxxxxxxxxxx != null) {
         sprovja.spr_u2122__u2446__uFEFF__u2014_(axxxxxxxxxxxxxxxxxxxxxx, axxxxxxxxxxxxxxxxxxxxxxxx);
      }

      sprovja.spr_u2122__u2446__uFEFF__u2014_(axxxxxxxxxxxxxxxxxxxxxx, aSeries);
      int axxxxxxxxxxxxxxxxxxxxxxxxx = 0;

      for (int var77 = axxxxxxxxxxxxxxxxxxxxxxxxx; var77 < axxxxxxxxxxxxxxxxxxxxxx.size(); var77 = axxxxxxxxxxxxxxxxxxxxxxxxx) {
         sprqrba axxxxxxxxxxxxxxxxxxxxxxxxxx = (sprqrba)axxxxxxxxxxxxxxxxxxxxxx.get(axxxxxxxxxxxxxxxxxxxxxxxxx);
         var10003 = new sprxaba[1];
         var10005 = true;
         var10003[0] = ax;
         int axxxxxxxxxxxxxxxxxxxxxxxxxxx = axx.spr_u2046__u2109_(axxxxxxxxxxxxxxxxxxxxxxxxxx, axisGroupType, var10003);
         int axxxxxxxxxxxxxxxxxxxxxxxxxxxx = axxxxxxxxxxxxxxxxxxxxxxxxxx.spr_u250D__uFEFF__u2014_();
         sprwvn axxxxxxxxxxxxxxxxxxxxxxxxxxxxx = new sprwvn();
         double axxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = 0.0;

         int axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx;
         for (int var78 = axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = 0; var78 < axxxxxxxxxxxxx; var78 = ++axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx) {
            sprloba axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx;
            if ((
                     axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = axx.spr_u2519__u2109_(axxxxxxxxxxxxxxxxxxxxxxxxxxxx)
                        .spr_u2550__u2109_()
                        .spr_u258A__u2109_(axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx)
                  )
                  != null
               && !axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx.spr_u2476__u2026_()) {
               axxxxxxxxxxxxxxxxxxxxxxxxxxxxxx += axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx.spr_u215F__u2026_();
            }
         }

         axxxxxxxxxxxxxxxxxxxxxxxxxxxxxx /= axxxxxxxxxxxxx;

         for (int var79 = axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = 0; var79 < axxxxxxxxxxxxx; var79 = ++axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx) {
            sprloba var66 = axx.spr_u2519__u2109_(axxxxxxxxxxxxxxxxxxxxxxxxxxxx)
               .spr_u2550__u2109_()
               .spr_u258A__u2109_(axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx);
            int axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = Integer.parseInt(axxxxxxx.get(axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx).toString());
            int var67;
            int axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = sprquba.spr_u2512__u2103_(
               axxxxxxxxxxxxxx,
               var67 = sprquba.spr_u250D__u2103_(axxxxxxxxxxxxxx, axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx, chart.spr_u2503__u2026_()),
               axxxxxxxxxxxxxxx,
               chart.spr_u2503__u2026_()
            );
            float axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = (float)(axxxxxxxxxxxxxxxxxx * axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx);
            axxxxxxxxxxxxxxxxxxx = (float)(
               axxxxxxxxxxxxxxxxxx
                  * sprquba.spr_u2512__u2103_(
                     axxxxxxxxxxxxxx,
                     sprquba.spr_u2514__u2103_(
                        axxxxxx.spr_u203C__u2018_(),
                        axxxxxx.spr_u233B__u2018_(),
                        (int)axxxxxx.spr_u2154__u2026_(),
                        var67,
                        chart.spr_u2503__u2026_()
                     ),
                     var67,
                     chart.spr_u2503__u2026_()
                  )
            );
            if (axxxxxx.spr_u215A__u00B6_() || chart.spr_u322F__u20E0__u2026_()) {
               axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx += (float)(axxxxxxxxxxxxxxxxxx / 2.0);
            }

            float axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = 0.0F;
            sprloba var80;
            if (axxxxxx.spr_u2022__u2018_()) {
               axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = rect.spr_u2546__uFEFF__u2014_() + rect.spr_u222B__u00AC_()
                  - axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx;
               var80 = var66;
            } else {
               axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = rect.spr_u2546__uFEFF__u2014_() + axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx;
               var80 = var66;
            }

            if (var80 == null) {
               sprovja.spr_u2122__u2446__uFEFF__u2014_(axxxxxxxxxxxxxxxxxxxxxxxxxxxxx, new sprsuja(axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx, categoryAxisY));
            } else {
               double axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = var66.spr_u215F__u2026_();

               int axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx;
               for (int var81 = axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = 0;
                  var81 < axxxxxxxxxxxxxxxxxxxxxxxxxxx;
                  var81 = ++axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx
               ) {
                  sprloba axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx;
                  if ((
                        axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = ((sprqrba)axxxxxxxxxxxxxxxxxxxxx.spr_u232C__u00A9_(
                              axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx
                           ))
                           .spr_u2550__u2109_()
                           .spr_u258A__u2109_(axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx)
                     )
                     != null) {
                     double axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx.spr_u215F__u2026_();
                     axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx += axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx;
                  }
               }

               float axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = (float)Math.abs(axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx)
                  / (float)(axxxxx.spr_u2510__u00A9_() - axxxxx.spr_u2551__u00A9_())
                  * rect.spr_u2525__uFEFF__u2014_();
               float var70;
               if (!axxxxx.spr_u2022__u2018_()) {
                  if (axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx <= 0.0) {
                     var70 = axxxxxxxx + axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx;
                  } else {
                     var70 = axxxxxxxx - axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx;
                  }
               } else if (axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx <= 0.0) {
                  var70 = axxxxxxxx - axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx;
               } else {
                  var70 = axxxxxxxx + axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx;
               }

               sprsuja axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = new sprsuja(axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx, var70);
               sprqrba var82;
               if (axxxxxxxxxxxxxxxxxxxxxxxxxxxxx.size() == 0) {
                  var82 = axxxxxxxxxxxxxxxxxxxxxxxxxx;
                  sprovja.spr_u2122__u2446__uFEFF__u2014_(axxxxxxxxxxxxxxxxxxxxxxxxxxxxx, axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx);
               } else {
                  int var84;
                  int var72;
                  int var83 = var72 = 0;

                  while (true) {
                     if (var83 >= axxxxxxxxxxxxxxxxxxxxxxxxxxxxx.size()) {
                        var84 = var72;
                        break;
                     }

                     if (axxxxxxxxxxxxxxxxxxxxxxxxxxxxx.get(var72) != null) {
                        sprsuja axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = (sprsuja)axxxxxxxxxxxxxxxxxxxxxxxxxxxxx.get(var72);
                        if (axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx.spr_u2546__uFEFF__u2014_()
                           < axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx.spr_u2546__uFEFF__u2014_()) {
                           var84 = var72;
                           axxxxxxxxxxxxxxxxxxxxxxxxxxxxx.add(var72, axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx);
                           break;
                        }
                     }

                     var83 = ++var72;
                  }

                  if (var84 == axxxxxxxxxxxxxxxxxxxxxxxxxxxxx.size()) {
                     sprovja.spr_u2122__u2446__uFEFF__u2014_(axxxxxxxxxxxxxxxxxxxxxxxxxxxxx, axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx);
                  }

                  var82 = axxxxxxxxxxxxxxxxxxxxxxxxxx;
               }

               if (var82.equals(aSeries)) {
                  float axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx;
                  sprrtba axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx;
                  float axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx;
                  sprrtba var85;
                  label170: {
                     axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = aSeries.spr_u2514__u2109_();
                     axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = 0.0F;
                     axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = 0.0F;
                     if (axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx != null) {
                        switch (sprpoba.spr_u2031_[axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx.spr_u2583_().ordinal()]) {
                           case 1:

                              axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = Float.parseFloat(
                                 String.valueOf(
                                    rect.spr_u2525__uFEFF__u2014_() / (axxxxx.spr_u00AC_.size() - 1)
                                       * (axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx.spr_uFE3C__u2026_() / axxxxx.spr_u2154__u2026_())
                                 )
                              );
                              var85 = axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx;
                              break label170;
                           case 2:
                              axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = Float.parseFloat(
                                 String.valueOf(
                                    rect.spr_u2525__uFEFF__u2014_() / (axxxxx.spr_u00AC_.size() - 1)
                                       * (
                                          var66.spr_u215F__u2026_()
                                             / axxxxx.spr_u2154__u2026_()
                                             * (axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx.spr_uFE3C__u2026_() / 100.0)
                                       )
                                 )
                              );
                              var85 = axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx;
                              break label170;
                           case 3:
                              double axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = 0.0;

                              sprpeja var86;
                              label158: {
                                 try {
                                    axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx.spr_u2156__u2026_()
                                             .size()
                                          > axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx
                                       ? sprpkja.spr_u250A__u2019_(
                                          axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx.spr_u2156__u2026_()
                                             .spr_u232C__u00A9_(axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx)
                                       )
                                       : 0.0;
                                 } catch (Exception var60) {
                                    var86 = rect;
                                    spraqaa.spr_u232C__u25A4_(var60);
                                    break label158;
                                 }

                                 var86 = rect;
                              }

                              axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = Float.parseFloat(
                                 String.valueOf(
                                    var86.spr_u2525__uFEFF__u2014_() / (axxxxx.spr_u00AC_.size() - 1)
                                       * (axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx / axxxxx.spr_u2154__u2026_())
                                 )
                              );

                              sprpeja var87;
                              label153: {
                                 try {
                                    axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx.spr_u233E__u2018_()
                                             .size()
                                          > axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx
                                       ? sprpkja.spr_u250A__u2019_(
                                          axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx.spr_u233E__u2018_()
                                             .spr_u232C__u00A9_(axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx)
                                       )
                                       : 0.0;
                                 } catch (Exception var59) {
                                    var87 = rect;
                                    spraqaa.spr_u232C__u25A4_(var59);
                                    break label153;
                                 }

                                 var87 = rect;
                              }

                              axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = Float.parseFloat(
                                 String.valueOf(
                                    var87.spr_u2525__uFEFF__u2014_() / (axxxxx.spr_u00AC_.size() - 1)
                                       * (axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx / axxxxx.spr_u2154__u2026_())
                                 )
                              );
                              var85 = axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx;
                              break label170;
                           case 4:
                              axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = Float.parseFloat(
                                 String.valueOf(
                                    rect.spr_u2525__uFEFF__u2014_() / (axxxxx.spr_u00AC_.size() - 1)
                                       * axxxxxxxxxxxxxxxxxxxxxxxxxxxxxx
                                       * axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx.spr_uFE3C__u2026_()
                                 )
                              );
                              float axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = (float)(
                                    axxxxxxxxxxxxxxxxxxxxxxxxxxxxxx / (axxxxxxxxxx - axxxxxxxxx) * rect.spr_u2525__uFEFF__u2014_()
                                 )
                                 - rect.spr_u3181_() / axxxxxxxxxxxxx;
                              sprsuja axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = new sprsuja(
                                 axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx.spr_u2546__uFEFF__u2014_(), axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx
                              );
                              var85 = axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx;
                              axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx.spr_u3028__u3004_(
                                 axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx,
                                 axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx,
                                 axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx
                              );
                              break label170;
                           case 5:
                              axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = rect.spr_u2525__uFEFF__u2014_() > rect.spr_u222B__u00AC_()
                                 ? (axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = (float)(rect.spr_u2525__uFEFF__u2014_() / (axxxxx.spr_u00AC_.size() - 1) * 0.8))
                                 : (axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = (float)(rect.spr_u2525__uFEFF__u2014_() / (axxxxx.spr_u00AC_.size() - 1) * 1.2));
                        }
                     }

                     var85 = axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx;
                  }

                  if (var85.spr_u2583_() != sprokba.spr_u2031_) {
                     axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx.spr_u3028__u3004_(
                        axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx, axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx, axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx
                     );
                  }
               }
            }
         }

         axxxxxxxxxxxxxxxxxxxxxxxxx++;
         sprovja.spr_u2122__u2446__uFEFF__u2014_(axxxxxxxxxxxxxxxxxxxx, axxxxxxxxxxxxxxxxxxxxxxxxxxxxx);
      }

      spr_u2524__u2103_(g, axxxxxxxxxxxxxxxxxxxxxx, axxxxxxxxxxxxxxxxxxxx, categoryAxisY, axxxxxxxxxxx, axxxxxxxxxxxx, a, axxxxxx);
      return a;
   }

   private static sprsuja[] spr_u2506__u2109_(sprlmba chart, float shapeX, float wallsDepth, float y, sprxaa g) {
      sprsuja[] var10000 = new sprsuja[2];
      boolean var10002 = true;
      sprsuja[] a = var10000;
      spregba.spr_u258E__u322B__u20E1_(a);
      float ax = chart.spr_u201C__u3004_().spr_u253D__u2103_();
      if (shapeX <= ax) {
         float var8 = 2.0F * (ax - shapeX);
         a[0] = sprioba.spr_u215D__u322B__u20E1_(chart, y, var8, wallsDepth, 0);
         a[1] = sprioba.spr_u215D__u322B__u20E1_(chart, y, var8, wallsDepth, 3);
         return a;
      } else {
         float axx = 2.0F * (shapeX - ax);
         a[0] = sprioba.spr_u215D__u322B__u20E1_(chart, y, axx, wallsDepth, 1);
         a[1] = sprioba.spr_u215D__u322B__u20E1_(chart, y, axx, wallsDepth, 2);
         return a;
      }
   }

   private static void spr_u2587__u2103_(
      sprxaa g, sprlmba chart, sprloba chartPoint, sprsuja[] points1, sprsuja[] points2, sprsuja[] points3, sprsuja[] points4
   ) {
      sprwoba a = chartPoint.spr_u251C__u2103_();
      if (chart.spr_u250C__u00B6_() <= 90
         || chart.spr_u250C__u00B6_() == 360
         || chart.spr_u250C__u00B6_() > 270 && chart.spr_u250C__u00B6_() < 360) {
         sprsuja[] var15 = new sprsuja[points1.length * 2];
         boolean var19 = true;
         sprsuja[] var10 = var15;
         int var16 = 0;
         spregba.spr_u258E__u322B__u20E1_(var10);

         for (int var12 = 0; var16 < points1.length; var16 = var12) {
            var10[var12] = points1[var12];
            int var17 = var10.length - 1 - var12;
            sprsuja var20 = points3[var12];
            var12++;
            var10[var17] = var20;
         }

         sprdrja var13 = new sprdrja();
         var13.spr_u3020__u2519_(var10);
         a.spr_u2023__u3004_(var13);
         chartPoint.spr_u251C__u2109_().spr_u2023__u3004_(var13);
      } else {
         if (chart.spr_u250C__u00B6_() > 90 && chart.spr_u250C__u00B6_() <= 180
            || chart.spr_u250C__u00B6_() > 180 && chart.spr_u250C__u00B6_() <= 270) {
            sprsuja[] var10000 = new sprsuja[points2.length * 2];
            boolean var10002 = true;
            sprsuja[] ax = var10000;
            int var14 = 0;
            spregba.spr_u258E__u322B__u20E1_(ax);

            for (int axx = 0; var14 < points2.length; var14 = axx) {
               ax[axx] = points2[axx];
               int var10001 = ax.length - 1 - axx;
               sprsuja var18 = points4[axx];
               axx++;
               ax[var10001] = var18;
            }

            sprdrja var11 = new sprdrja();
            var11.spr_u3020__u2519_(ax);
            a.spr_u2023__u3004_(var11);
            chartPoint.spr_u251C__u2109_().spr_u2023__u3004_(var11);
         }
      }
   }

   private static void spr_u2536__u2103_(sprxaa g, sprlmba chart, float categoryAxisY, double categoryAxisCrossAt) {
      sprumba a;
      int ax = (a = chart.spr_u2026__u3004_()).spr_u2593__u00AC_();
      sprdmba axx = chart.spr_u2156__u3004_();
      sprdmba axxx = chart.spr_u2247__u3004_();
      float axxxx = chart.spr_u222D__u2018_() / 100.0F;
      float axxxxx = chart.spr_u232E__u2026_() / 100.0F;
      sprwvn axxxxxx = new sprwvn();
      sprozaa axxxxxxx = axxx.spr_u203C__u2018_();
      int axxxxxxxx = (int)axxx.spr_u2551__u00A9_();
      int axxxxxxxxx = (int)axxx.spr_u2510__u00A9_();
      int axxxxxxxxxx = 0;
      int axxxxxxxxxxx = !axxx.spr_u215A__u00B6_() && !chart.spr_u322F__u20E0__u2026_() ? 0 : 1;
      sprlmba var10000;
      if (axxxxxxxxxxx != 0) {
         var10000 = chart;
         axxxxxxxxxx = sprquba.spr_u2512__u2103_(axxxxxxx, axxxxxxxxx, axxxxxxxx, chart.spr_u2503__u2026_()) + 1;
      } else {
         if ((axxxxxxxxxx = sprquba.spr_u2512__u2103_(axxxxxxx, axxxxxxxxx, axxxxxxxx, chart.spr_u2503__u2026_())) == 0) {
            axxxxxxxxxx = 1;
         }

         var10000 = chart;
      }

      float axxxxxxxxxxxx;
      float axxxxxxxxxxxxx = (axxxxxxxxxxxx = var10000.spr_u201C__u3004_().spr_u222B__u00AC_() / axxxxxxxxxx) * axxxx / (1.0F + axxxxx);
      sprwvn axxxxxxxxxxxxxx = new sprwvn();
      sprvz axxxxxxxxxxxxxxx = a.spr_u250C__u2109_();
      sprwvn axxxxxxxxxxxxxxxx;
      int axxxxxxxxxxxxxxxxx = (axxxxxxxxxxxxxxxx = sprxmba.spr_u2159__u2102_(
            chart.spr_u2026__u3004_().spr_u258B__u2103_(), chart.spr_u2503__u2026_()
         ))
         .size();
      int var45;
      if (chart.spr_u250C__u00B6_() >= 0 && chart.spr_u250C__u00B6_() < 90
         || chart.spr_u250C__u00B6_() >= 180 && chart.spr_u250C__u00B6_() < 270) {
         for (int var69 = var45 = 0; var69 < axxxxxxxxxxxxxxx.size(); var69 = var45) {
            int var46 = axxxxxxxxxxxxxxx.size() - 1 - var45;
            if (chart.spr_u250C__u00B6_() >= 180 && chart.spr_u250C__u00B6_() < 270) {
               var46 = axxxxxxxxxxxxxxx.size() - 1 - var46;
            }

            if (chart.spr_uFE34__u3004_/* $VF was: spr︴〄 */().spr_u2022__u2018_()) {
               var46 = axxxxxxxxxxxxxxx.size() - 1 - var46;
            }

            sprqrba var70 = (sprqrba)axxxxxxxxxxxxxxx.spr_u232C__u00A9_(var46);
            int var47 = var70.spr_u250D__uFEFF__u2014_();
            sprvuba axxxxxxxxxxxxxxxxxx = var70.spr_u2550__u2109_();
            sprloba axxxxxxxxxxxxxxxxxxx = null;

            int var50;
            for (int var71 = var50 = 0; var71 < axxxxxxxxxxxxxxxxx; var71 = ++var50) {
               int axxxxxxxxxxxxxxxxxxxx = var50;
               if (chart.spr_u250C__u00B6_() >= 180 && chart.spr_u250C__u00B6_() < 270) {
                  axxxxxxxxxxxxxxxxxxxx = axxxxxxxxxxxxxxxxx - 1 - axxxxxxxxxxxxxxxxxxxx;
               }

               int var52 = Integer.parseInt(axxxxxxxxxxxxxxxx.get(axxxxxxxxxxxxxxxxxxxx).toString());
               int axxxxxxxxxxxxxxxxxxxxx = sprquba.spr_u2512__u2103_(
                  axxxxxxx,
                  sprquba.spr_u250D__u2103_(axxxxxxx, var52, chart.spr_u2503__u2026_()),
                  (int)axxx.spr_u2551__u00A9_(),
                  chart.spr_u2503__u2026_()
               );
               float var54 = axxxxxxxxxxxx * axxxxxxxxxxxxxxxxxxxxx;
               float axxxxxxxxxxxxxxxxxxxxxx = chart.spr_u201C__u3004_().spr_u2546__uFEFF__u2014_() + var54;
               if (axxxxxxxxxxx != 0) {
                  axxxxxxxxxxxxxxxxxxxxxx += axxxxxxxxxxxx / 2.0F;
               }

               int axxxxxxxxxxxxxxxxxxxxxxx = axxxxxxxxxxxxxxxxxxxx;
               if (axxx.spr_u2022__u2018_()) {
                  axxxxxxxxxxxxxxxxxxxxxxx = axxxxxxxxxxxxxxxxx - 1 - axxxxxxxxxxxxxxxxxxxx;
               }

               sprloba axxxxxxxxxxxxxxxxxxxxxxxx = axxxxxxxxxxxxxxxxxx.spr_u258A__u2109_(axxxxxxxxxxxxxxxxxxxxxxx);
               double axxxxxxxxxxxxxxxxxxxxxxxxx = 0.0;
               if (axxxxxxxxxxxxxxxxxxxxxxxx != null && !axxxxxxxxxxxxxxxxxxxxxxxx.spr_u2476__u2026_()) {
                  axxxxxxxxxxxxxxxxxxxxxxxxx = axxxxxxxxxxxxxxxxxxxxxxxx.spr_u215F__u2026_();
                  axxxxxxxxxxxxxxxxxxx = axxxxxxxxxxxxxxxxxxxxxxxx;
               }

               float axxxxxxxxxxxxxxxxxxxxxxxxxx = (float)(categoryAxisCrossAt - axxxxxxxxxxxxxxxxxxxxxxxxx)
                  / (float)(axx.spr_u2510__u00A9_() - axx.spr_u2551__u00A9_())
                  * chart.spr_u201C__u3004_().spr_u2525__uFEFF__u2014_();
               if (axx.spr_u2022__u2018_()) {
                  axxxxxxxxxxxxxxxxxxxxxxxxxx = -axxxxxxxxxxxxxxxxxxxxxxxxxx;
               }

               sprsuja[] axxxxxxxxxxxxxxxxxxxxxxxxxxx = sprioba.spr_u322C__u20DD__u2102_(
                  g, chart, categoryAxisY, 0.0F, axxxxxxxxxxxxxxxxxxxxxx, axxxxxxxxxxxxx, var47 + 1, axxxxxxxxxxxxxxx.size()
               );
               sprovja.spr_u2122__u2446__uFEFF__u2014_(axxxxxxxxxxxxxx, axxxxxxxxxxxxxxxxxxxxxxxxxxx);
               sprsuja[] axxxxxxxxxxxxxxxxxxxxxxxxxxxx = sprioba.spr_u322C__u20DD__u2102_(
                  g, chart, categoryAxisY, axxxxxxxxxxxxxxxxxxxxxxxxxx, axxxxxxxxxxxxxxxxxxxxxx, axxxxxxxxxxxxx, var47 + 1, axxxxxxxxxxxxxxx.size()
               );
               sprovja.spr_u2122__u2446__uFEFF__u2014_(axxxxxxxxxxxxxx, axxxxxxxxxxxxxxxxxxxxxxxxxxxx);
               if (axxxxxxxxxxxxxxxxxxxxxxxx != null && !axxxxxxxxxxxxxxxxxxxxxxxx.spr_u2476__u2026_()) {
                  sprsuja axxxxxxxxxxxxxxxxxxxxxxxxxxxxx = new sprsuja(0.0F, 0.0F);
                  if (chart.spr_u250C__u00B6_() >= 90 && chart.spr_u250C__u00B6_() < 270) {
                     axxxxxxxxxxxxxxxxxxxxxxxxxxxxx.spr_u25A0__u253F_(
                        (axxxxxxxxxxxxxxxxxxxxxxxxxxx[1].spr_u2546__uFEFF__u2014_() + axxxxxxxxxxxxxxxxxxxxxxxxxxxx[1].spr_u2546__uFEFF__u2014_()) / 2.0F
                     );
                     axxxxxxxxxxxxxxxxxxxxxxxxxxxxx.spr_u2514__u253F_(
                        (axxxxxxxxxxxxxxxxxxxxxxxxxxx[1].spr_u3181_() + axxxxxxxxxxxxxxxxxxxxxxxxxxxx[1].spr_u3181_()) / 2.0F
                     );
                  } else {
                     axxxxxxxxxxxxxxxxxxxxxxxxxxxxx.spr_u25A0__u253F_(
                        (axxxxxxxxxxxxxxxxxxxxxxxxxxx[0].spr_u2546__uFEFF__u2014_() + axxxxxxxxxxxxxxxxxxxxxxxxxxxx[0].spr_u2546__uFEFF__u2014_()) / 2.0F
                     );
                     axxxxxxxxxxxxxxxxxxxxxxxxxxxxx.spr_u2514__u253F_(
                        (axxxxxxxxxxxxxxxxxxxxxxxxxxx[0].spr_u3181_() + axxxxxxxxxxxxxxxxxxxxxxxxxxxx[0].spr_u3181_()) / 2.0F
                     );
                  }

                  Object[] var72 = new Object[3];
                  boolean var73 = true;
                  Object[] var63 = var72;
                  var63[0] = var47;
                  var63[1] = axxxxxxxxxxxxxxxxxxxxxxx;
                  var63[2] = axxxxxxxxxxxxxxxxxxxxxxxxxxxxx;
                  sprovja.spr_u2122__u2446__uFEFF__u2014_(axxxxxx, var63);
               } else {
                  sprovja.spr_u2122__u2446__uFEFF__u2014_(axxxxxxxxxxxxxx, null);
               }
            }

            spr_u257E__u2109_(g, chart, axxxxxxxxxxxxxxxxxxx, axxxxxxxxxxxxxx);
            axxxxxxxxxxxxxx.clear();
            var45++;
            sprioba.spr_u2524__u2102_(g, chart, axxxxxx);
            axxxxxx.clear();
         }
      } else if (chart.spr_u250C__u00B6_() >= 90 && chart.spr_u250C__u00B6_() < 180
         || chart.spr_u250C__u00B6_() >= 270 && chart.spr_u250C__u00B6_() < 360) {
         for (int var64 = var45 = 0; var64 < axxxxxxxxxxxxxxx.size(); var64 = var45) {
            int axxxxxxxxxxxxxxxxxx = var45;
            if (chart.spr_u250C__u00B6_() >= 270 && chart.spr_u250C__u00B6_() < 360) {
               axxxxxxxxxxxxxxxxxx = axxxxxxxxxxxxxxx.size() - 1 - axxxxxxxxxxxxxxxxxx;
            }

            if (chart.spr_uFE34__u3004_/* $VF was: spr︴〄 */().spr_u2022__u2018_()) {
               axxxxxxxxxxxxxxxxxx = axxxxxxxxxxxxxxx.size() - 1 - axxxxxxxxxxxxxxxxxx;
            }

            sprqrba var65 = (sprqrba)axxxxxxxxxxxxxxx.spr_u232C__u00A9_(axxxxxxxxxxxxxxxxxx);
            int axxxxxxxxxxxxxxxxxxx = var65.spr_u250D__uFEFF__u2014_();
            sprvuba axxxxxxxxxxxxxxxxxxxx = var65.spr_u2550__u2109_();
            sprloba axxxxxxxxxxxxxxxxxxxxx = null;

            int axxxxxxxxxxxxxxxxxxxxxx;
            for (int var66 = axxxxxxxxxxxxxxxxxxxxxx = 0; var66 < axxxxxxxxxxxxxxxxx; var66 = ++axxxxxxxxxxxxxxxxxxxxxx) {
               int axxxxxxxxxxxxxxxxxxxxxxx = axxxxxxxxxxxxxxxxxxxxxx;
               if (chart.spr_u250C__u00B6_() >= 270 && chart.spr_u250C__u00B6_() < 360) {
                  axxxxxxxxxxxxxxxxxxxxxxx = axxxxxxxxxxxxxxxxx - 1 - axxxxxxxxxxxxxxxxxxxxxxx;
               }

               int axxxxxxxxxxxxxxxxxxxxxxxx = Integer.parseInt(axxxxxxxxxxxxxxxx.get(axxxxxxxxxxxxxxxxxxxxxxx).toString());
               int axxxxxxxxxxxxxxxxxxxxxxxxx = sprquba.spr_u2512__u2103_(
                  axxxxxxx,
                  sprquba.spr_u250D__u2103_(axxxxxxx, axxxxxxxxxxxxxxxxxxxxxxxx, chart.spr_u2503__u2026_()),
                  (int)axxx.spr_u2551__u00A9_(),
                  chart.spr_u2503__u2026_()
               );
               float axxxxxxxxxxxxxxxxxxxxxxxxxx = axxxxxxxxxxxx * axxxxxxxxxxxxxxxxxxxxxxxxx;
               float axxxxxxxxxxxxxxxxxxxxxxxxxxx = chart.spr_u201C__u3004_().spr_u2546__uFEFF__u2014_() + axxxxxxxxxxxxxxxxxxxxxxxxxx;
               if (axxxxxxxxxxx != 0) {
                  axxxxxxxxxxxxxxxxxxxxxxxxxxx += axxxxxxxxxxxx / 2.0F;
               }

               int axxxxxxxxxxxxxxxxxxxxxxxxxxxx = axxxxxxxxxxxxxxxxxxxxxxx;
               if (axxx.spr_u2022__u2018_()) {
                  axxxxxxxxxxxxxxxxxxxxxxxxxxxx = axxxxxxxxxxxxxxxxx - 1 - axxxxxxxxxxxxxxxxxxxxxxx;
               }

               sprloba axxxxxxxxxxxxxxxxxxxxxxxxxxxxx;
               sprloba var67 = axxxxxxxxxxxxxxxxxxxxxxxxxxxxx = axxxxxxxxxxxxxxxxxxxx.spr_u258A__u2109_(axxxxxxxxxxxxxxxxxxxxxxxxxxxx);
               double axxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = var67.spr_u215F__u2026_();
               if (var67 != null && !axxxxxxxxxxxxxxxxxxxxxxxxxxxxx.spr_u2476__u2026_()) {
                  axxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = axxxxxxxxxxxxxxxxxxxxxxxxxxxxx.spr_u215F__u2026_();
                  axxxxxxxxxxxxxxxxxxxxx = axxxxxxxxxxxxxxxxxxxxxxxxxxxxx;
               }

               float axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = (float)(categoryAxisCrossAt - axxxxxxxxxxxxxxxxxxxxxxxxxxxxxx)
                  / (float)(axx.spr_u2510__u00A9_() - axx.spr_u2551__u00A9_())
                  * chart.spr_u201C__u3004_().spr_u2525__uFEFF__u2014_();
               if (axx.spr_u2022__u2018_()) {
                  axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = -axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx;
               }

               sprsuja[] axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = sprioba.spr_u322C__u20DD__u2102_(
                  g, chart, categoryAxisY, 0.0F, axxxxxxxxxxxxxxxxxxxxxxxxxxx, axxxxxxxxxxxxx, axxxxxxxxxxxxxxxxxxx + 1, axxxxxxxxxxxxxxx.size()
               );
               sprovja.spr_u2122__u2446__uFEFF__u2014_(axxxxxxxxxxxxxx, axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx);
               sprsuja[] axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = sprioba.spr_u322C__u20DD__u2102_(
                  g,
                  chart,
                  categoryAxisY,
                  axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx,
                  axxxxxxxxxxxxxxxxxxxxxxxxxxx,
                  axxxxxxxxxxxxx,
                  axxxxxxxxxxxxxxxxxxx + 1,
                  axxxxxxxxxxxxxxx.size()
               );
               sprovja.spr_u2122__u2446__uFEFF__u2014_(axxxxxxxxxxxxxx, axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx);
               if (axxxxxxxxxxxxxxxxxxxxxxxxxxxxx != null && !axxxxxxxxxxxxxxxxxxxxxxxxxxxxx.spr_u2476__u2026_()) {
                  sprsuja axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = new sprsuja(0.0F, 0.0F);
                  if (chart.spr_u250C__u00B6_() >= 90 && chart.spr_u250C__u00B6_() < 270) {
                     axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx.spr_u25A0__u253F_(
                        (
                              axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx[1].spr_u2546__uFEFF__u2014_()
                                 + axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx[1].spr_u2546__uFEFF__u2014_()
                           )
                           / 2.0F
                     );
                     axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx.spr_u2514__u253F_(
                        (axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx[1].spr_u3181_() + axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx[1].spr_u3181_()) / 2.0F
                     );
                  } else {
                     axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx.spr_u25A0__u253F_(
                        (
                              axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx[0].spr_u2546__uFEFF__u2014_()
                                 + axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx[0].spr_u2546__uFEFF__u2014_()
                           )
                           / 2.0F
                     );
                     axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx.spr_u2514__u253F_(
                        (axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx[0].spr_u3181_() + axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx[0].spr_u3181_()) / 2.0F
                     );
                  }

                  Object[] var68 = new Object[3];
                  boolean var10002 = true;
                  Object[] axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = var68;
                  axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx[0] = axxxxxxxxxxxxxxxxxxx;
                  axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx[1] = axxxxxxxxxxxxxxxxxxxxxxxxxxxx;
                  axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx[2] = axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx;
                  sprovja.spr_u2122__u2446__uFEFF__u2014_(axxxxxx, axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx);
               } else {
                  sprovja.spr_u2122__u2446__uFEFF__u2014_(axxxxxxxxxxxxxx, null);
               }
            }

            spr_u257E__u2109_(g, chart, axxxxxxxxxxxxxxxxxxxxx, axxxxxxxxxxxxxx);
            axxxxxxxxxxxxxx.clear();
            var45++;
            sprioba.spr_u2524__u2102_(g, chart, axxxxxx);
            axxxxxx.clear();
         }
      }
   }

   private static void spr_u2539__u2103_(sprxaa g, sprlmba chart, sprloba chartPoint, sprsuja[] points) {
      sprwoba a = chartPoint.spr_u251C__u2103_();
      sprdrja ax;
      (ax = new sprdrja()).spr_u3020__u2519_(points);
      sprfvja axx = chartPoint.spr_u251C__u2109_().spr_u2154__u3004_(ax);
      int axxx = points[0].spr_u3181_() + points[1].spr_u3181_() + points[2].spr_u3181_() + points[3].spr_u3181_()
            > points[4].spr_u3181_() + points[5].spr_u3181_() + points[6].spr_u3181_() + points[7].spr_u3181_()
         ? 1
         : 0;
      sprlmba var21;
      if (chart.spr_u2545__u2026_() > 0) {
         if (axxx != 0) {
            sprdrja axxxx;
            sprdrja var10000 = axxxx = new sprdrja();
            sprsuja[] var10001 = new sprsuja[4];
            boolean var10003 = true;
            var10001[0] = points[0];
            var10001[1] = points[1];
            var10001[2] = points[2];
            var10001[3] = points[3];
            var10000.spr_u3020__u2519_(var10001);
            a.spr_u25A9__u2109_(axxxx, 0.6666667F);
            chartPoint.spr_u251C__u2109_().spr_u2023__u3004_(axxxx);
            sprdrja axxxxx;
            sprdrja var20 = axxxxx = new sprdrja();
            var10001 = new sprsuja[4];
            var10003 = true;
            var10001[0] = points[4];
            var10001[1] = points[5];
            var10001[2] = points[6];
            var10001[3] = points[7];
            var20.spr_u3020__u2519_(var10001);
            var21 = chart;
            a.spr_u25A9__u2109_(axxxxx, 0.6666667F);
            chartPoint.spr_u251C__u2109_().spr_u2023__u3004_(axxxxx);
         } else {
            sprdrja var10;
            sprdrja var22 = var10 = new sprdrja();
            sprsuja[] var31 = new sprsuja[4];
            boolean var42 = true;
            var31[0] = points[4];
            var31[1] = points[5];
            var31[2] = points[6];
            var31[3] = points[7];
            var22.spr_u3020__u2519_(var31);
            a.spr_u25A9__u2109_(var10, 0.6666667F);
            chartPoint.spr_u251C__u2109_().spr_u2023__u3004_(var10);
            sprdrja var17;
            sprdrja var23 = var17 = new sprdrja();
            var31 = new sprsuja[4];
            var42 = true;
            var31[0] = points[0];
            var31[1] = points[1];
            var31[2] = points[2];
            var31[3] = points[3];
            var23.spr_u3020__u2519_(var31);
            var21 = chart;
            a.spr_u25A9__u2109_(var17, 0.6666667F);
            chartPoint.spr_u251C__u2109_().spr_u2023__u3004_(var17);
         }
      } else {
         sprdrja var10002 = new sprdrja();
         if (axxx == 0) {
            sprdrja var11 = var10002;
            sprsuja[] var33 = new sprsuja[4];
            boolean var44 = true;
            var33[0] = points[0];
            var33[1] = points[1];
            var33[2] = points[2];
            var33[3] = points[3];
            var10002.spr_u3020__u2519_(var33);
            a.spr_u25A9__u2109_(var11, 0.6666667F);
            chartPoint.spr_u251C__u2109_().spr_u2023__u3004_(var11);
            sprdrja var18;
            sprdrja var24 = var18 = new sprdrja();
            var33 = new sprsuja[4];
            var44 = true;
            var33[0] = points[4];
            var33[1] = points[5];
            var33[2] = points[6];
            var33[3] = points[7];
            var24.spr_u3020__u2519_(var33);
            var21 = chart;
            a.spr_u25A9__u2109_(var18, 0.6666667F);
            chartPoint.spr_u251C__u2109_().spr_u2023__u3004_(var18);
         } else {
            sprdrja var12 = var10002;
            sprsuja[] var35 = new sprsuja[4];
            boolean var46 = true;
            var35[0] = points[4];
            var35[1] = points[5];
            var35[2] = points[6];
            var35[3] = points[7];
            var10002.spr_u3020__u2519_(var35);
            a.spr_u25A9__u2109_(var12, 0.6666667F);
            chartPoint.spr_u251C__u2109_().spr_u2023__u3004_(var12);
            sprdrja var19;
            sprdrja var25 = var19 = new sprdrja();
            var35 = new sprsuja[4];
            var46 = true;
            var35[0] = points[0];
            var35[1] = points[1];
            var35[2] = points[2];
            var35[3] = points[3];
            var25.spr_u3020__u2519_(var35);
            var21 = chart;
            a.spr_u25A9__u2109_(var19, 0.6666667F);
            chartPoint.spr_u251C__u2109_().spr_u2023__u3004_(var19);
         }
      }

      if (var21.spr_u250C__u00B6_() <= 90 || chart.spr_u250C__u00B6_() == 360) {
         sprdrja var16;
         sprdrja var29 = var16 = new sprdrja();
         sprsuja[] var40 = new sprsuja[4];
         boolean var51 = true;
         var40[0] = points[1];
         var40[1] = points[2];
         var40[2] = points[6];
         var40[3] = points[5];
         var29.spr_u3020__u2519_(var40);
         a.spr_u25A9__u2109_(var16, 0.5F);
         chartPoint.spr_u251C__u2109_().spr_u2023__u3004_(var16);
      } else if (chart.spr_u250C__u00B6_() > 90 && chart.spr_u250C__u00B6_() <= 180) {
         sprdrja var15;
         sprdrja var28 = var15 = new sprdrja();
         sprsuja[] var39 = new sprsuja[4];
         boolean var50 = true;
         var39[0] = points[1];
         var39[1] = points[2];
         var39[2] = points[6];
         var39[3] = points[5];
         var28.spr_u3020__u2519_(var39);
         a.spr_u25A9__u2109_(var15, 0.5F);
         chartPoint.spr_u251C__u2109_().spr_u2023__u3004_(var15);
      } else if (chart.spr_u250C__u00B6_() > 180 && chart.spr_u250C__u00B6_() <= 270) {
         sprdrja var14;
         sprdrja var27 = var14 = new sprdrja();
         sprsuja[] var38 = new sprsuja[4];
         boolean var49 = true;
         var38[0] = points[1];
         var38[1] = points[2];
         var38[2] = points[6];
         var38[3] = points[5];
         var27.spr_u3020__u2519_(var38);
         a.spr_u25A9__u2109_(var14, 0.5F);
         chartPoint.spr_u251C__u2109_().spr_u2023__u3004_(var14);
      } else {
         if (chart.spr_u250C__u00B6_() > 270 && chart.spr_u250C__u00B6_() < 360) {
            sprdrja var13;
            sprdrja var26 = var13 = new sprdrja();
            sprsuja[] var37 = new sprsuja[4];
            boolean var48 = true;
            var37[0] = points[1];
            var37[1] = points[2];
            var37[2] = points[6];
            var37[3] = points[5];
            var26.spr_u3020__u2519_(var37);
            a.spr_u25A9__u2109_(var13, 0.5F);
            chartPoint.spr_u251C__u2109_().spr_u2023__u3004_(var13);
         }
      }
   }

   private static void spr_u257E__u2109_(sprxaa g, sprlmba chart, sprloba chartPoint, sprvz listLinePoints) {
      if (listLinePoints.size() >= 4 && chartPoint != null) {
         int a;
         sprsuja[] var10000 = new sprsuja[a = listLinePoints.size() / 2];
         boolean var10002 = true;
         sprsuja[] ax = var10000;
         var10000 = new sprsuja[a];
         var10002 = true;
         sprsuja[] axx = var10000;
         var10000 = new sprsuja[a];
         var10002 = true;
         sprsuja[] axxx = var10000;
         var10000 = new sprsuja[a];
         var10002 = true;
         sprsuja[] axxxx = var10000;
         int var25 = 0;
         spregba.spr_u258E__u322B__u20E1_(ax);
         spregba.spr_u258E__u322B__u20E1_(axx);
         spregba.spr_u258E__u322B__u20E1_(axxx);
         spregba.spr_u258E__u322B__u20E1_(axxxx);

         for (int axxxxx = 0; var25 < listLinePoints.size(); var25 = axxxxx) {
            sprsuja[] axxxxxx = (sprsuja[])listLinePoints.spr_u232C__u00A9_(axxxxx);
            sprsuja[] axxxxxxx = (sprsuja[])listLinePoints.spr_u232C__u00A9_(axxxxx + 1);
            ax[axxxxx / 2] = axxxxxx[0];
            axx[axxxxx / 2] = axxxxxx[1];
            axxx[axxxxx / 2] = axxxxxxx[0];
            int var10001 = axxxxx / 2;
            sprsuja var33 = axxxxxxx[1];
            axxxxx += 2;
            axxxx[var10001] = var33;
         }

         int var17;
         for (int var26 = var17 = 1; var26 < a; var26 = ++var17) {
            var10000 = new sprsuja[8];
            var10002 = true;
            sprsuja[] var18 = var10000;
            spregba.spr_u258E__u322B__u20E1_(var18);
            sprsuja axxxxx = null;
            sprsuja axxxxxx = null;
            var10000 = new sprsuja[1];
            var10002 = true;
            var10000[0] = axxxxx;
            sprsuja[] axxxxxxx = var10000;
            boolean axxxxxxxx = spr_u252F__u2109_(ax[var17 - 1], ax[var17], axxx[var17 - 1], axxx[var17], axxxxxxx);
            axxxxx = var10000[0];
            if (axxxxxxxx) {
               var10000 = new sprsuja[1];
               var10002 = true;
               var10000[0] = axxxxxx;
               sprsuja[] axxxxxxxxx = var10000;
               boolean axxxxxxxxxx = spr_u252F__u2109_(axx[var17 - 1], axx[var17], axxxx[var17 - 1], axxxx[var17], axxxxxxxxx);
               axxxxxx = var10000[0];
               if (axxxxxxxxxx) {
                  var18[0] = ax[var17 - 1];
                  var18[1] = axxxxx;
                  var18[2] = axxxxxx;
                  var18[3] = axx[var17 - 1];
                  var18[4] = axxx[var17 - 1];
                  var18[5] = axxxxx;
                  var18[6] = axxxxxx;
                  var18[7] = axxxx[var17 - 1];
                  spr_u2539__u2103_(g, chart, chartPoint, var18);
                  var18[0] = axxxxx;
                  var18[1] = ax[var17];
                  var18[2] = axx[var17];
                  var18[3] = axxxxxx;
                  var18[4] = axxxxx;
                  var18[5] = axxx[var17];
                  var18[6] = axxxx[var17];
                  var18[7] = axxxxxx;
                  spr_u2539__u2103_(g, chart, chartPoint, var18);
               }
            } else {
               var18[0] = ax[var17 - 1];
               var18[1] = ax[var17];
               var18[2] = axx[var17];
               var18[3] = axx[var17 - 1];
               var18[4] = axxx[var17 - 1];
               var18[5] = axxx[var17];
               var18[6] = axxxx[var17];
               var18[7] = axxxx[var17 - 1];
               spr_u2539__u2103_(g, chart, chartPoint, var18);
            }
         }

         spr_u2587__u2103_(g, chart, chartPoint, ax, axx, axxx, axxxx);
      }
   }

   private static void spr_u222F__u2109_(sprxaa g, sprlmba chart, sprloba[] chartPoints, sprvz seriesLinePoints) {
      if (seriesLinePoints.size() >= 2) {
         sprvz a = (sprvz)seriesLinePoints.spr_u232C__u00A9_(0);
         if (seriesLinePoints.size() >= 2) {
            sprvz ax = (sprvz)seriesLinePoints.spr_u232C__u00A9_(1);
            sprvz axx = (sprvz)seriesLinePoints.spr_u232C__u00A9_(seriesLinePoints.size() - 1);
            sprsuja[] axxx = null;

            int axxxx;
            for (int var10000 = axxxx = 1; var10000 < a.size(); var10000 = ++axxxx) {
               if (chart.spr_u2545__u2026_() >= 0) {
                  int axxxxx;
                  sprloba axxxxxx;
                  sprwoba axxxxxxx = (axxxxxx = chartPoints[(axxxxx = seriesLinePoints.size() - 1) - 1]).spr_u251C__u2103_();
                  sprsuja[][] var48 = new sprsuja[1][];
                  boolean var10002 = true;
                  var48[0] = axxx;
                  sprsuja[][] axxxxxxxx = var48;
                  boolean axxxxxxxxx = spr_u251B__u2109_(axx, a, axxxx, axxxxxxxx);
                  axxx = var48[0];
                  if (!chart.spr_u2156__u3004_().spr_u2022__u2018_()) {
                     if (spr_u2533__u2109_(axx, a, axxxx)) {
                        sprvz axxxxxxxxxx = (sprvz)seriesLinePoints.spr_u232C__u00A9_(axxxxx);
                        sprsuja[] var49 = new sprsuja[4];
                        var10002 = true;
                        sprsuja[] axxxxxxxxxxx = var49;
                        spregba.spr_u258E__u322B__u20E1_(axxxxxxxxxxx);
                        sprsuja[] axxxxxxxxxxxx = (sprsuja[])axxxxxxxxxx.spr_u232C__u00A9_(axxxx - 1);
                        axxxxxxxxxxx[0] = axxxxxxxxxxxx[0];
                        axxxxxxxxxxx[1] = axxxxxxxxxxxx[1];
                        axxxxxxxxxxxx = (sprsuja[])axxxxxxxxxx.spr_u232C__u00A9_(axxxx);
                        axxxxxxxxxxx[2] = axxxxxxxxxxxx[1];
                        axxxxxxxxxxx[3] = axxxxxxxxxxxx[0];
                        sprdrja axxxxxxxxxxxxx = new sprdrja();
                        axxxxxxxxxxxxx.spr_u3020__u2519_(axxxxxxxxxxx);
                        axxxxxxx.spr_u25A9__u2109_(axxxxxxxxxxxxx, 0.6666667F);
                        axxxxxx.spr_u251C__u2109_().spr_u2023__u3004_(axxxxxxxxxxxxx);
                     }
                  } else if (axxxxxxxxx) {
                     sprvz axxxxxxxxxx = (sprvz)seriesLinePoints.spr_u232C__u00A9_(axxxxx);
                     sprsuja[] var50 = new sprsuja[4];
                     var10002 = true;
                     sprsuja[] var34 = var50;
                     spregba.spr_u258E__u322B__u20E1_(var34);
                     sprsuja[] axxxxxxxxxxx = (sprsuja[])axxxxxxxxxx.spr_u232C__u00A9_(axxxx - 1);
                     sprvz var51;
                     if (axxx[0].spr_u3181_() >= axxxxxxxxxxx[0].spr_u3181_()) {
                        sprsuja[] var42 = (sprsuja[])a.spr_u232C__u00A9_(axxxx - 1);
                        var34[0] = var42[0];
                        var34[1] = var42[1];
                        var34[2] = axxx[1];
                        var34[3] = axxx[0];
                        sprdrja axxxxxxxxxxxx = new sprdrja();
                        var51 = axxxxxxxxxx;
                        axxxxxxxxxxxx.spr_u3020__u2519_(var34);
                        axxxxxxx.spr_u25A9__u2109_(axxxxxxxxxxxx, 0.6666667F);
                        axxxxxx.spr_u251C__u2109_().spr_u2023__u3004_(axxxxxxxxxxxx);
                     } else {
                        var34[0] = axxxxxxxxxxx[0];
                        var34[1] = axxxxxxxxxxx[1];
                        var34[2] = axxx[1];
                        var34[3] = axxx[0];
                        sprdrja var43 = new sprdrja();
                        var51 = axxxxxxxxxx;
                        var43.spr_u3020__u2519_(var34);
                        axxxxxxx.spr_u25A9__u2109_(var43, 0.6666667F);
                        axxxxxx.spr_u251C__u2109_().spr_u2023__u3004_(var43);
                     }

                     axxxxxxxxxxx = (sprsuja[])var51.spr_u232C__u00A9_(axxxx);
                     if (axxx[0].spr_u3181_() >= axxxxxxxxxxx[0].spr_u3181_()) {
                        sprsuja[] var44 = (sprsuja[])a.spr_u232C__u00A9_(axxxx);
                        var34[0] = var44[0];
                        var34[1] = var44[1];
                        var34[2] = axxx[1];
                        var34[3] = axxx[0];
                        sprdrja var47 = new sprdrja();
                        var47.spr_u3020__u2519_(var34);
                        axxxxxxx.spr_u25A9__u2109_(var47, 0.6666667F);
                        axxxxxx.spr_u251C__u2109_().spr_u2023__u3004_(var47);
                     } else {
                        var34[0] = axxxxxxxxxxx[0];
                        var34[1] = axxxxxxxxxxx[1];
                        var34[2] = axxx[1];
                        var34[3] = axxx[0];
                        sprdrja var45 = new sprdrja();
                        var45.spr_u3020__u2519_(var34);
                        axxxxxxx.spr_u25A9__u2109_(var45, 0.6666667F);
                        axxxxxx.spr_u251C__u2109_().spr_u2023__u3004_(var45);
                     }
                  }
               } else if (!chart.spr_u2156__u3004_().spr_u2022__u2018_()) {
               }
            }

            for (int var52 = axxxx = 1; var52 < seriesLinePoints.size(); var52 = axxxx) {
               sprloba var21;
               sprwoba axxxxx = (var21 = chartPoints[axxxx - 1]).spr_u251C__u2103_();
               sprvz axxxxxx = (sprvz)seriesLinePoints.spr_u232C__u00A9_(axxxx - 1);
               sprvz axxxxxxx = (sprvz)seriesLinePoints.spr_u232C__u00A9_(axxxx);
               sprsuja[] axxxxxxxx;
               sprsuja[] axxxxxxxxx;
               if (chart.spr_u250C__u00B6_() <= 180) {
                  axxxxxxxx = (sprsuja[])axxxxxx.spr_u232C__u00A9_(axxxxxx.size() - 1);
                  axxxxxxxxx = (sprsuja[])axxxxxxx.spr_u232C__u00A9_(axxxxxxx.size() - 1);
               } else {
                  axxxxxxxx = (sprsuja[])axxxxxx.spr_u232C__u00A9_(0);
                  axxxxxxxxx = (sprsuja[])axxxxxxx.spr_u232C__u00A9_(0);
               }

               sprdrja var35;
               sprdrja var53 = var35 = new sprdrja();
               sprsuja[] var10001 = new sprsuja[4];
               boolean var10003 = true;
               var10001[0] = axxxxxxxx[0];
               var10001[1] = axxxxxxxx[1];
               var10001[2] = axxxxxxxxx[1];
               var10001[3] = axxxxxxxxx[0];
               var53.spr_u3020__u2519_(var10001);
               axxxxx.spr_u25A9__u2109_(var35, 0.5F);
               axxxx++;
               var21.spr_u251C__u2109_().spr_u2023__u3004_(var35);
            }

            for (int var54 = axxxx = 1; var54 < seriesLinePoints.size(); var54 = axxxx) {
               sprloba var22;
               sprwoba axxxxx = (var22 = chartPoints[axxxx - 1]).spr_u251C__u2103_();
               sprvz axxxxxx = (sprvz)seriesLinePoints.spr_u232C__u00A9_(axxxx - 1);
               sprvz var28;
               int var30;
               sprsuja[] var55 = new sprsuja[var30 = (var28 = (sprvz)seriesLinePoints.spr_u232C__u00A9_(axxxx)).size() * 2];
               boolean var59 = true;
               sprsuja[] var33 = var55;
               var54 = 0;
               spregba.spr_u258E__u322B__u20E1_(var33);

               for (int var36 = 0; var54 < axxxxxx.size(); var54 = ++var36) {
                  sprsuja[] axxxxxxx = (sprsuja[])axxxxxx.spr_u232C__u00A9_(var36);
                  sprsuja[] axxxxxxxx = (sprsuja[])var28.spr_u232C__u00A9_(var36);
                  if (chart.spr_u250C__u00B6_() > 90
                     && chart.spr_u250C__u00B6_() != 360
                     && (chart.spr_u250C__u00B6_() <= 270 || chart.spr_u250C__u00B6_() >= 360)) {
                     var33[var36] = axxxxxxx[1];
                     var33[var30 - var36 - 1] = axxxxxxxx[1];
                  } else {
                     var33[var36] = axxxxxxx[0];
                     var33[var30 - var36 - 1] = axxxxxxxx[0];
                  }
               }

               sprdrja var37 = new sprdrja();
               var37.spr_u3020__u2519_(var33);
               axxxxx.spr_u2023__u3004_(var37);
               axxxx++;
               var22.spr_u251C__u2109_().spr_u2023__u3004_(var37);
            }
         }
      }
   }

   private static sprwvn spr_u2531__u2109_(sprxaa g, sprlmba chart, sprqrba aSeries, sprpeja rect, float categoryAxisY, float categoryAxisCrossAt) {
      sprwvn a = new sprwvn();
      sprpiba var10000 = aSeries.spr_u2517__u2103_();
      int ax = chart.spr_u2026__u3004_().spr_u2593__u00AC_();
      sprdmba axx;
      sprdmba axxx;
      sprwvn axxxx;
      sprdmba var61;
      if (var10000 == sprpiba.spr_u201D_) {
         axxx = chart.spr_u2247__u3004_();
         axx = chart.spr_u2156__u3004_();
         axxxx = sprxmba.spr_u2159__u2102_(chart.spr_u2026__u3004_().spr_u258B__u2103_(), chart.spr_u2503__u2026_());
         var61 = axx;
      } else {
         axxx = chart.spr_u222B__u3004_();
         axx = chart.spr_u222C__u3004_();
         axxxx = sprxmba.spr_u2159__u2102_(chart.spr_u2026__u3004_().spr_u203B__u2109_(), chart.spr_u2503__u2026_());
         var61 = axx;
      }

      double axxxxx = var61.spr_u2551__u00A9_();
      double axxxxxx = axx.spr_u2510__u00A9_();
      boolean axxxxxxx = aSeries.spr_u233B__u00B6_();
      sprsnba axxxxxxxx = aSeries.spr_u2594__u2103_();
      int axxxxxxxxx = axxxx.size();
      sprozaa axxxxxxxxxx = axxx.spr_u203C__u2018_();
      int axxxxxxxxxxx = (int)axxx.spr_u2551__u00A9_();
      int axxxxxxxxxxxx = (int)axxx.spr_u2510__u00A9_();
      int axxxxxxxxxxxxx = 0;
      sprpeja var62;
      if (!axxx.spr_u215A__u00B6_() && !chart.spr_u322F__u20E0__u2026_()) {
         if ((axxxxxxxxxxxxx = sprquba.spr_u2512__u2103_(axxxxxxxxxx, axxxxxxxxxxxx, axxxxxxxxxxx, chart.spr_u2503__u2026_())) == 0) {
            axxxxxxxxxxxxx = 1;
         }

         var62 = rect;
      } else {
         axxxxxxxxxxxxx = sprquba.spr_u2512__u2103_(axxxxxxxxxx, axxxxxxxxxxxx, axxxxxxxxxxx, chart.spr_u2503__u2026_()) + 1;
         var62 = rect;
      }

      double axxxxxxxxxxxxxx = (double)var62.spr_u222B__u00AC_() / axxxxxxxxxxxxx;
      float axxxxxxxxxxxxxxx = 0.0F;
      sprwvn axxxxxxxxxxxxxxxx = new sprwvn();
      int axxxxxxxxxxxxxxxxx = aSeries.spr_u250D__uFEFF__u2014_();
      sprwvn axxxxxxxxxxxxxxxxxx = new sprwvn();
      double axxxxxxxxxxxxxxxxxxx = 0.0;
      int var68;

      int axxxxxxxxxxxxxxxxxxxx;
      for (int var63 = axxxxxxxxxxxxxxxxxxxx = 0; var63 < axxxxxxxxx; var63 = ++axxxxxxxxxxxxxxxxxxxx) {
         sprloba axxxxxxxxxxxxxxxxxxxxx;
         if ((axxxxxxxxxxxxxxxxxxxxx = aSeries.spr_u2550__u2109_().spr_u258A__u2109_(axxxxxxxxxxxxxxxxxxxx)) != null
            && !axxxxxxxxxxxxxxxxxxxxx.spr_u2476__u2026_()) {
            axxxxxxxxxxxxxxxxxxx += axxxxxxxxxxxxxxxxxxxxx.spr_u215F__u2026_();
         }
      }

      axxxxxxxxxxxxxxxxxxx /= axxxxxxxxx;

      for (int var64 = axxxxxxxxxxxxxxxxxxxx = 0; var64 < axxxxxxxxx; var64 = ++axxxxxxxxxxxxxxxxxxxx) {
         sprloba var54 = aSeries.spr_u2550__u2109_().spr_u258A__u2109_(axxxxxxxxxxxxxxxxxxxx);
         int axxxxxxxxxxxxxxxxxxxxx = Integer.parseInt(axxxx.get(axxxxxxxxxxxxxxxxxxxx).toString());
         int var55;
         int axxxxxxxxxxxxxxxxxxxxxx = sprquba.spr_u2512__u2103_(
            axxxxxxxxxx,
            var55 = sprquba.spr_u250D__u2103_(axxxxxxxxxx, axxxxxxxxxxxxxxxxxxxxx, chart.spr_u2503__u2026_()),
            axxxxxxxxxxx,
            chart.spr_u2503__u2026_()
         );
         float axxxxxxxxxxxxxxxxxxxxxxx = (float)(axxxxxxxxxxxxxx * axxxxxxxxxxxxxxxxxxxxxx);
         axxxxxxxxxxxxxxx = (float)(
            axxxxxxxxxxxxxx
               * sprquba.spr_u2512__u2103_(
                  axxxxxxxxxx,
                  sprquba.spr_u2514__u2103_(
                     axxx.spr_u203C__u2018_(),
                     axxx.spr_u233B__u2018_(),
                     (int)axxx.spr_u2154__u2026_(),
                     var55,
                     chart.spr_u2503__u2026_()
                  ),
                  var55,
                  chart.spr_u2503__u2026_()
               )
         );
         if (axxx.spr_u215A__u00B6_() || chart.spr_u322F__u20E0__u2026_()) {
            axxxxxxxxxxxxxxxxxxxxxxx += (float)(axxxxxxxxxxxxxx / 2.0);
         }

         float axxxxxxxxxxxxxxxxxxxxxxxx = 0.0F;
         sprloba var65;
         if (axxx.spr_u2022__u2018_()) {
            axxxxxxxxxxxxxxxxxxxxxxxx = rect.spr_u2546__uFEFF__u2014_() + rect.spr_u222B__u00AC_() - axxxxxxxxxxxxxxxxxxxxxxx;
            var65 = var54;
         } else {
            axxxxxxxxxxxxxxxxxxxxxxxx = rect.spr_u2546__uFEFF__u2014_() + axxxxxxxxxxxxxxxxxxxxxxx;
            var65 = var54;
         }

         if (var65 != null) {
            float axxxxxxxxxxxxxxxxxxxxxxxxx = categoryAxisY;
            float axxxxxxxxxxxxxxxxxxxxxxxxxx = ((float)var54.spr_u215F__u2026_() - categoryAxisCrossAt)
               / (float)(axxxxxx - axxxxx)
               * rect.spr_u2525__uFEFF__u2014_();
            if (!axx.spr_u2022__u2018_()) {
               axxxxxxxxxxxxxxxxxxxxxxxxx -= axxxxxxxxxxxxxxxxxxxxxxxxxx;
            } else {
               axxxxxxxxxxxxxxxxxxxxxxxxx += axxxxxxxxxxxxxxxxxxxxxxxxxx;
            }

            sprsuja axxxxxxxxxxxxxxxxxxxxxxxxxxx = new sprsuja(axxxxxxxxxxxxxxxxxxxxxxxx, axxxxxxxxxxxxxxxxxxxxxxxxx);
            sprqrba var66;
            if (axxxxxxxxxxxxxxxxxx.size() == 0) {
               var66 = aSeries;
               sprovja.spr_u2122__u2446__uFEFF__u2014_(axxxxxxxxxxxxxxxxxx, axxxxxxxxxxxxxxxxxxxxxxxxxxx);
            } else {
               int axxxxxxxxxxxxxxxxxxxxxxxxxxxx;
               int var67 = axxxxxxxxxxxxxxxxxxxxxxxxxxxx = 0;

               while (true) {
                  if (var67 >= axxxxxxxxxxxxxxxxxx.size()) {
                     var68 = axxxxxxxxxxxxxxxxxxxxxxxxxxxx;
                     break;
                  }

                  if (axxxxxxxxxxxxxxxxxx.get(axxxxxxxxxxxxxxxxxxxxxxxxxxxx) != null) {
                     sprsuja axxxxxxxxxxxxxxxxxxxxxxxxxxxxx = (sprsuja)axxxxxxxxxxxxxxxxxx.get(axxxxxxxxxxxxxxxxxxxxxxxxxxxx);
                     if (axxxxxxxxxxxxxxxxxxxxxxxxxxx.spr_u2546__uFEFF__u2014_() < axxxxxxxxxxxxxxxxxxxxxxxxxxxxx.spr_u2546__uFEFF__u2014_()) {
                        var68 = axxxxxxxxxxxxxxxxxxxxxxxxxxxx;
                        axxxxxxxxxxxxxxxxxx.add(axxxxxxxxxxxxxxxxxxxxxxxxxxxx, axxxxxxxxxxxxxxxxxxxxxxxxxxx);
                        break;
                     }
                  }

                  var67 = ++axxxxxxxxxxxxxxxxxxxxxxxxxxxx;
               }

               if (var68 == axxxxxxxxxxxxxxxxxx.size()) {
                  sprovja.spr_u2122__u2446__uFEFF__u2014_(axxxxxxxxxxxxxxxxxx, axxxxxxxxxxxxxxxxxxxxxxxxxxx);
               }

               var66 = aSeries;
            }

            float axxxxxxxxxxxxxxxxxxxxxxxxxxxx;
            sprrtba axxxxxxxxxxxxxxxxxxxxxxxxxxxxx;
            float axxxxxxxxxxxxxxxxxxxxxxxxxxxxxx;
            sprrtba var69;
            label125: {
               axxxxxxxxxxxxxxxxxxxxxxxxxxxxx = var66.spr_u2514__u2109_();
               axxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = 0.0F;
               axxxxxxxxxxxxxxxxxxxxxxxxxxxx = 0.0F;
               if (axxxxxxxxxxxxxxxxxxxxxxxxxxxxx != null) {
                  switch (sprpoba.spr_u2031_[axxxxxxxxxxxxxxxxxxxxxxxxxxxxx.spr_u2583_().ordinal()]) {
                     case 1:

                        axxxxxxxxxxxxxxxxxxxxxxxxxxxx = axxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = Float.parseFloat(
                           String.valueOf(
                              rect.spr_u2525__uFEFF__u2014_() / (axx.spr_u00AC_.size() - 1)
                                 * (axxxxxxxxxxxxxxxxxxxxxxxxxxxxx.spr_uFE3C__u2026_() / axx.spr_u2154__u2026_())
                           )
                        );
                        var69 = axxxxxxxxxxxxxxxxxxxxxxxxxxxxx;
                        break label125;
                     case 2:
                        axxxxxxxxxxxxxxxxxxxxxxxxxxxx = axxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = Float.parseFloat(
                           String.valueOf(
                              rect.spr_u2525__uFEFF__u2014_() / (axx.spr_u00AC_.size() - 1)
                                 * (
                                    var54.spr_u215F__u2026_()
                                       / axx.spr_u2154__u2026_()
                                       * (axxxxxxxxxxxxxxxxxxxxxxxxxxxxx.spr_uFE3C__u2026_() / 100.0)
                                 )
                           )
                        );
                        var69 = axxxxxxxxxxxxxxxxxxxxxxxxxxxxx;
                        break label125;
                     case 3:
                        double axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = 0.0;

                        sprpeja var70;
                        label113: {
                           try {
                              axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = axxxxxxxxxxxxxxxxxxxxxxxxxxxxx.spr_u2156__u2026_().size() > axxxxxxxxxxxxxxxxxxxx
                                 ? sprpkja.spr_u250A__u2019_(
                                    axxxxxxxxxxxxxxxxxxxxxxxxxxxxx.spr_u2156__u2026_().spr_u232C__u00A9_(axxxxxxxxxxxxxxxxxxxx)
                                 )
                                 : 0.0;
                           } catch (Exception var49) {
                              var70 = rect;
                              spraqaa.spr_u232C__u25A4_(var49);
                              break label113;
                           }

                           var70 = rect;
                        }

                        axxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = Float.parseFloat(
                           String.valueOf(
                              var70.spr_u2525__uFEFF__u2014_() / (axx.spr_u00AC_.size() - 1)
                                 * (axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx / axx.spr_u2154__u2026_())
                           )
                        );

                        sprpeja var71;
                        label108: {
                           try {
                              axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = axxxxxxxxxxxxxxxxxxxxxxxxxxxxx.spr_u233E__u2018_().size() > axxxxxxxxxxxxxxxxxxxx
                                 ? sprpkja.spr_u250A__u2019_(
                                    axxxxxxxxxxxxxxxxxxxxxxxxxxxxx.spr_u233E__u2018_().spr_u232C__u00A9_(axxxxxxxxxxxxxxxxxxxx)
                                 )
                                 : 0.0;
                           } catch (Exception var48) {
                              var71 = rect;
                              spraqaa.spr_u232C__u25A4_(var48);
                              break label108;
                           }

                           var71 = rect;
                        }

                        axxxxxxxxxxxxxxxxxxxxxxxxxxxx = Float.parseFloat(
                           String.valueOf(
                              var71.spr_u2525__uFEFF__u2014_() / (axx.spr_u00AC_.size() - 1)
                                 * (axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx / axx.spr_u2154__u2026_())
                           )
                        );
                        var69 = axxxxxxxxxxxxxxxxxxxxxxxxxxxxx;
                        break label125;
                     case 4:
                        axxxxxxxxxxxxxxxxxxxxxxxxxxxx = axxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = Float.parseFloat(
                           String.valueOf(
                              rect.spr_u2525__uFEFF__u2014_() / (axx.spr_u00AC_.size() - 1)
                                 * axxxxxxxxxxxxxxxxxxx
                                 * axxxxxxxxxxxxxxxxxxxxxxxxxxxxx.spr_uFE3C__u2026_()
                           )
                        );
                        float axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = (float)(
                              (axxxxxxxxxxxxxxxxxxx - categoryAxisCrossAt) / (axxxxxx - axxxxx) * rect.spr_u2525__uFEFF__u2014_()
                           )
                           - rect.spr_u3181_() / axxxxxxxxx;
                        sprsuja axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = new sprsuja(
                           axxxxxxxxxxxxxxxxxxxxxxxxxxx.spr_u2546__uFEFF__u2014_(), axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx
                        );
                        var69 = axxxxxxxxxxxxxxxxxxxxxxxxxxxxx;
                        axxxxxxxxxxxxxxxxxxxxxxxxxxxxx.spr_u3028__u3004_(
                           axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx, axxxxxxxxxxxxxxxxxxxxxxxxxxxxxx, axxxxxxxxxxxxxxxxxxxxxxxxxxxx
                        );
                        break label125;
                     case 5:
                        axxxxxxxxxxxxxxxxxxxxxxxxxxxx = rect.spr_u2525__uFEFF__u2014_() > rect.spr_u222B__u00AC_()
                           ? (axxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = (float)(rect.spr_u2525__uFEFF__u2014_() / (axx.spr_u00AC_.size() - 1) * 0.8))
                           : (axxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = (float)(rect.spr_u2525__uFEFF__u2014_() / (axx.spr_u00AC_.size() - 1) * 1.2));
                  }
               }

               var69 = axxxxxxxxxxxxxxxxxxxxxxxxxxxxx;
            }

            if (var69.spr_u2583_() != sprokba.spr_u2031_) {
               axxxxxxxxxxxxxxxxxxxxxxxxxxxxx.spr_u3028__u3004_(
                  axxxxxxxxxxxxxxxxxxxxxxxxxxx, axxxxxxxxxxxxxxxxxxxxxxxxxxxxxx, axxxxxxxxxxxxxxxxxxxxxxxxxxxx
               );
            }
         } else {
            sprovja.spr_u2122__u2446__uFEFF__u2014_(axxxxxxxxxxxxxxxxxx, new sprsuja(axxxxxxxxxxxxxxxxxxxxxxxx, categoryAxisY));
         }
      }

      sprovja.spr_u2122__u2446__uFEFF__u2014_(axxxxxxxxxxxxxxxx, axxxxxxxxxxxxxxxxxx);
      spr_u2556__u2103_(g, aSeries, axxxxxxxxxxxxxxxx, categoryAxisY, axxxxxxx, axxxxxxxx, a, axxx, rect);
      return a;
   }

   private static void spr_u2524__u2103_(
      sprxaa g, sprvz nSeries, sprvz list, float categoryAxisY, boolean hasDropLines, sprsnba dropLines, sprwvn paramOfDataLabels, sprdmba categoryAxis
   ) {
      int a;
      for (int var10000 = a = list.size() - 1; var10000 < list.size(); var10000 = ++a) {
         sprwvn ax = (sprwvn)list.spr_u232C__u00A9_(a);
         sprqrba axx = (sprqrba)nSeries.spr_u232C__u00A9_(a);
         sprwvn axxx = null;
         if (a > 0) {
            axxx = (sprwvn)list.spr_u232C__u00A9_(a - 1);
         }

         if (ax.size() >= 2) {
            sprsuja axxxx = (sprsuja)ax.get(0);
            axx.spr_u2510__u2103_()
               .spr_u2158__u2109_(axxxx.spr_u2546__uFEFF__u2014_(), axxxx.spr_u3181_(), axxxx.spr_u2546__uFEFF__u2014_(), categoryAxisY);
            sprsuja[] var22 = new sprsuja[2 * ax.size()];
            boolean var10002 = true;
            sprsuja[] axxxxx = var22;
            var10000 = 0;
            spregba.spr_u258E__u322B__u20E1_(axxxxx);

            for (int axxxxxx = 0; var10000 < ax.size(); var10000 = axxxxxx) {
               sprsuja axxxxxxx = (sprsuja)ax.get(axxxxxx);
               axxxxx[axxxxxx] = axxxxxxx;
               if (axxx == null) {
                  axxxxx[axxxxx.length - 1 - axxxxxx] = new sprsuja(axxxxxxx.spr_u2546__uFEFF__u2014_(), categoryAxisY);
               } else {
                  axxxxx[axxxxx.length - 1 - axxxxxx] = (sprsuja)axxx.get(axxxxxx);
               }

               Object[] var24 = new Object[4];
               var10002 = true;
               Object[] axxxxxxxx = var24;
               axxxxxxxx[0] = axx.spr_u250D__uFEFF__u2014_();
               axxxxxxxx[1] = axxxxxx;
               byte var10004 = 2;
               axxxxxxxx[2] = new sprsuja(axxxxxxx.spr_u2546__uFEFF__u2014_(), (axxxxxxx.spr_u3181_() + axxxxx[axxxxx.length - 1 - axxxxxx].spr_u3181_()) / 2.0F);
               axxxxxx++;
               axxxxxxxx[3] = categoryAxis;
               sprovja.spr_u2122__u2446__uFEFF__u2014_(paramOfDataLabels, axxxxxxxx);
            }

            sprdrja var21 = new sprdrja();
            var21.spr_u3020__u2519_(axxxxx);
            axx.spr_u251C__u2103_().spr_u2023__u3004_(var21);
            axx.spr_u2510__u2103_().spr_u2023__u3004_(var21);
         }
      }

      if (hasDropLines) {
         for (int var25 = a = 0; var25 < list.size(); var25 = ++a) {
            sprwvn ax = (sprwvn)list.spr_u232C__u00A9_(a);

            int var19;
            for (int var26 = var19 = 1; var26 < ax.size() - 1; var26 = var19) {
               sprsuja axx = (sprsuja)ax.get(var19);
               float var10001 = axx.spr_u2546__uFEFF__u2014_();
               float var28 = axx.spr_u3181_();
               var19++;
               dropLines.spr_u2158__u2109_(var10001, var28, axx.spr_u2546__uFEFF__u2014_(), categoryAxisY);
            }
         }
      }
   }

   private static sprwvn spr_u2555__u2109_(sprxaa g, sprlmba chart, sprqrba aSeries, sprpeja rect, float categoryAxisY, sprpiba axisGroupType) {
      sprwvn a = new sprwvn();
      sprxaba ax = sprxaba.spr_u2449_;
      sprumba axx;
      int axxx = (axx = chart.spr_u2026__u3004_()).spr_u2593__u00AC_();
      sprqrba axxxx;
      if ((axxxx = chart.spr_u2026__u3004_().spr_u21AE__u2109_(axisGroupType, ax)) == null) {
         return a;
      }

      sprdmba axxxxx;
      sprdmba axxxxxx;
      sprwvn axxxxxxx;
      if (axisGroupType == sprpiba.spr_u201D_) {
         axxxxxx = chart.spr_u2247__u3004_();
         axxxxx = chart.spr_u2156__u3004_();
         axxxxxxx = sprxmba.spr_u2159__u2102_(chart.spr_u2026__u3004_().spr_u258B__u2103_(), chart.spr_u2503__u2026_());
      } else {
         axxxxxx = chart.spr_u222B__u3004_();
         axxxxx = chart.spr_u222C__u3004_();
         axxxxxxx = sprxmba.spr_u2159__u2102_(chart.spr_u2026__u3004_().spr_u203B__u2109_(), chart.spr_u2503__u2026_());
      }

      float axxxxxxxx = 0.0F;
      sprdmba var10000;
      if (!axxxxx.spr_u2022__u2018_()) {
         axxxxxxxx = rect.spr_u3181_()
            + (float)axxxxx.spr_u2510__u00A9_()
               / (float)(axxxxx.spr_u2510__u00A9_() - axxxxx.spr_u2551__u00A9_())
               * rect.spr_u2525__uFEFF__u2014_();
         var10000 = axxxxx;
      } else {
         axxxxxxxx = rect.spr_u2518__u250A_()
            - (float)axxxxx.spr_u2510__u00A9_()
               / (float)(axxxxx.spr_u2510__u00A9_() - axxxxx.spr_u2551__u00A9_())
               * rect.spr_u2525__uFEFF__u2014_();
         var10000 = axxxxx;
      }

      double axxxxxxxxx = var10000.spr_u2551__u00A9_();
      double axxxxxxxxxx = axxxxx.spr_u2510__u00A9_();
      boolean axxxxxxxxxxx = axxxx.spr_u233B__u00B6_();
      sprsnba axxxxxxxxxxxx = axxxx.spr_u2594__u2103_();
      int axxxxxxxxxxxxx = axxxxxxx.size();
      sprozaa axxxxxxxxxxxxxx = axxxxxx.spr_u203C__u2018_();
      int axxxxxxxxxxxxxxx = (int)axxxxxx.spr_u2551__u00A9_();
      int axxxxxxxxxxxxxxxx = (int)axxxxxx.spr_u2510__u00A9_();
      int axxxxxxxxxxxxxxxxx = 0;
      sprpeja var81;
      if (!axxxxxx.spr_u215A__u00B6_() && !chart.spr_u322F__u20E0__u2026_()) {
         if ((axxxxxxxxxxxxxxxxx = sprquba.spr_u2512__u2103_(axxxxxxxxxxxxxx, axxxxxxxxxxxxxxxx, axxxxxxxxxxxxxxx, chart.spr_u2503__u2026_()))
            == 0) {
            axxxxxxxxxxxxxxxxx = 1;
         }

         var81 = rect;
      } else {
         axxxxxxxxxxxxxxxxx = sprquba.spr_u2512__u2103_(axxxxxxxxxxxxxx, axxxxxxxxxxxxxxxx, axxxxxxxxxxxxxxx, chart.spr_u2503__u2026_()) + 1;
         var81 = rect;
      }

      double axxxxxxxxxxxxxxxxxx = (double)var81.spr_u222B__u00AC_() / axxxxxxxxxxxxxxxxx;
      float axxxxxxxxxxxxxxxxxxx = 0.0F;
      sprwvn axxxxxxxxxxxxxxxxxxxx = new sprwvn();
      sprxaba[] var10002 = new sprxaba[1];
      boolean var10004 = true;
      var10002[0] = ax;
      sprvz axxxxxxxxxxxxxxxxxxxxx = axx.spr_u2511__u2109_(axisGroupType, var10002);
      sprwvn axxxxxxxxxxxxxxxxxxxxxx = new sprwvn();
      sprxaba[] var10003 = new sprxaba[1];
      boolean var10005 = true;
      var10003[0] = ax;
      int axxxxxxxxxxxxxxxxxxxxxxx = axx.spr_u2046__u2109_(aSeries, axisGroupType, var10003);
      sprqrba axxxxxxxxxxxxxxxxxxxxxxxx = null;
      if (axxxxxxxxxxxxxxxxxxxxxxx > 0) {
         int var10001 = axxxxxxxxxxxxxxxxxxxxxxx - 1;
         var10003 = new sprxaba[1];
         var10005 = true;
         var10003[0] = ax;
         axxxxxxxxxxxxxxxxxxxxxxxx = axx.spr_u252D__u2109_(var10001, axisGroupType, var10003);
      }

      if (axxxxxxxxxxxxxxxxxxxxxxxx != null) {
         sprovja.spr_u2122__u2446__uFEFF__u2014_(axxxxxxxxxxxxxxxxxxxxxx, axxxxxxxxxxxxxxxxxxxxxxxx);
      }

      sprovja.spr_u2122__u2446__uFEFF__u2014_(axxxxxxxxxxxxxxxxxxxxxx, aSeries);
      int axxxxxxxxxxxxxxxxxxxxxxxxx = 0;

      for (int var82 = axxxxxxxxxxxxxxxxxxxxxxxxx; var82 < axxxxxxxxxxxxxxxxxxxxxx.size(); var82 = axxxxxxxxxxxxxxxxxxxxxxxxx) {
         sprqrba axxxxxxxxxxxxxxxxxxxxxxxxxx = (sprqrba)axxxxxxxxxxxxxxxxxxxxxx.get(axxxxxxxxxxxxxxxxxxxxxxxxx);
         var10003 = new sprxaba[1];
         var10005 = true;
         var10003[0] = ax;
         int axxxxxxxxxxxxxxxxxxxxxxxxxxx = axx.spr_u2046__u2109_(axxxxxxxxxxxxxxxxxxxxxxxxxx, axisGroupType, var10003);
         int axxxxxxxxxxxxxxxxxxxxxxxxxxxx = axxxxxxxxxxxxxxxxxxxxxxxxxx.spr_u250D__uFEFF__u2014_();
         sprwvn axxxxxxxxxxxxxxxxxxxxxxxxxxxxx = new sprwvn();
         double axxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = 0.0;

         int axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx;
         for (int var83 = axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = 0; var83 < axxxxxxxxxxxxx; var83 = ++axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx) {
            sprloba axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx;
            if ((
                     axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = axx.spr_u2519__u2109_(axxxxxxxxxxxxxxxxxxxxxxxxxxxx)
                        .spr_u2550__u2109_()
                        .spr_u258A__u2109_(axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx)
                  )
                  != null
               && !axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx.spr_u2476__u2026_()) {
               axxxxxxxxxxxxxxxxxxxxxxxxxxxxxx += axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx.spr_u215F__u2026_();
            }
         }

         axxxxxxxxxxxxxxxxxxxxxxxxxxxxxx /= axxxxxxxxxxxxx;

         for (int var84 = axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = 0; var84 < axxxxxxxxxxxxx; var84 = ++axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx) {
            sprloba var68 = axx.spr_u2519__u2109_(axxxxxxxxxxxxxxxxxxxxxxxxxxxx)
               .spr_u2550__u2109_()
               .spr_u258A__u2109_(axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx);
            int axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = Integer.parseInt(axxxxxxx.get(axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx).toString());
            int var69;
            int axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = sprquba.spr_u2512__u2103_(
               axxxxxxxxxxxxxx,
               var69 = sprquba.spr_u250D__u2103_(axxxxxxxxxxxxxx, axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx, chart.spr_u2503__u2026_()),
               axxxxxxxxxxxxxxx,
               chart.spr_u2503__u2026_()
            );
            float axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = (float)(axxxxxxxxxxxxxxxxxx * axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx);
            axxxxxxxxxxxxxxxxxxx = (float)(
               axxxxxxxxxxxxxxxxxx
                  * sprquba.spr_u2512__u2103_(
                     axxxxxxxxxxxxxx,
                     sprquba.spr_u2514__u2103_(
                        axxxxxx.spr_u203C__u2018_(),
                        axxxxxx.spr_u233B__u2018_(),
                        (int)axxxxxx.spr_u2154__u2026_(),
                        var69,
                        chart.spr_u2503__u2026_()
                     ),
                     var69,
                     chart.spr_u2503__u2026_()
                  )
            );
            if (axxxxxx.spr_u215A__u00B6_() || chart.spr_u322F__u20E0__u2026_()) {
               axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx += (float)(axxxxxxxxxxxxxxxxxx / 2.0);
            }

            float axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = 0.0F;
            sprloba var85;
            if (axxxxxx.spr_u2022__u2018_()) {
               axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = rect.spr_u2546__uFEFF__u2014_() + rect.spr_u222B__u00AC_()
                  - axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx;
               var85 = var68;
            } else {
               axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = rect.spr_u2546__uFEFF__u2014_() + axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx;
               var85 = var68;
            }

            if (var85 == null) {
               sprovja.spr_u2122__u2446__uFEFF__u2014_(axxxxxxxxxxxxxxxxxxxxxxxxxxxxx, new sprsuja(axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx, categoryAxisY));
            } else {
               double axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = var68.spr_u215F__u2026_();
               double axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = 0.0;

               int axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx;
               for (int var86 = axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = 0;
                  var86 < axxxxxxxxxxxxxxxxxxxxxxxxxxx;
                  var86 = ++axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx
               ) {
                  sprloba axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx;
                  if ((
                        axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = ((sprqrba)axxxxxxxxxxxxxxxxxxxxx.spr_u232C__u00A9_(
                              axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx
                           ))
                           .spr_u2550__u2109_()
                           .spr_u258A__u2109_(axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx)
                     )
                     != null) {
                     double axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx.spr_u215F__u2026_();
                     axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx += axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx;
                  }
               }

               for (int var87 = axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = 0;
                  var87 < axxxxxxxxxxxxxxxxxxxxx.size();
                  var87 = ++axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx
               ) {
                  sprloba var74;
                  if ((
                        var74 = ((sprqrba)axxxxxxxxxxxxxxxxxxxxx.spr_u232C__u00A9_(axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx))
                           .spr_u2550__u2109_()
                           .spr_u258A__u2109_(axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx)
                     )
                     != null) {
                     double axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = var74.spr_u215F__u2026_();
                     axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx += Math.abs(axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx);
                  }
               }

               float axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = (float)Math.abs(axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx)
                  * 100.0F
                  / (float)axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx
                  / (float)(axxxxx.spr_u2510__u00A9_() - axxxxx.spr_u2551__u00A9_())
                  * rect.spr_u2525__uFEFF__u2014_();
               float var73;
               if (!axxxxx.spr_u2022__u2018_()) {
                  if (axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx <= 0.0) {
                     var73 = axxxxxxxx + axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx;
                  } else {
                     var73 = axxxxxxxx - axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx;
                  }
               } else if (axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx <= 0.0) {
                  var73 = axxxxxxxx - axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx;
               } else {
                  var73 = axxxxxxxx + axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx;
               }

               sprsuja axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = new sprsuja(axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx, var73);
               sprqrba var88;
               if (axxxxxxxxxxxxxxxxxxxxxxxxxxxxx.size() == 0) {
                  var88 = axxxxxxxxxxxxxxxxxxxxxxxxxx;
                  sprovja.spr_u2122__u2446__uFEFF__u2014_(axxxxxxxxxxxxxxxxxxxxxxxxxxxxx, axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx);
               } else {
                  int var90;
               int var77;
                  int var89 = var77 = 0;

                  while (true) {
                     if (var89 >= axxxxxxxxxxxxxxxxxxxxxxxxxxxxx.size()) {
                        var90 = var77;
                        break;
                     }

                     if (axxxxxxxxxxxxxxxxxxxxxxxxxxxxx.get(var77) != null) {
                        sprsuja axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = (sprsuja)axxxxxxxxxxxxxxxxxxxxxxxxxxxxx.get(var77);
                        if (axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx.spr_u2546__uFEFF__u2014_()
                           < axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx.spr_u2546__uFEFF__u2014_()) {
                           var90 = var77;
                           axxxxxxxxxxxxxxxxxxxxxxxxxxxxx.add(var77, axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx);
                           break;
                        }
                     }

                     var89 = ++var77;
                  }

                  if (var90 == axxxxxxxxxxxxxxxxxxxxxxxxxxxxx.size()) {
                     sprovja.spr_u2122__u2446__uFEFF__u2014_(axxxxxxxxxxxxxxxxxxxxxxxxxxxxx, axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx);
                  }

                  var88 = axxxxxxxxxxxxxxxxxxxxxxxxxx;
               }

               if (var88.equals(aSeries)) {
                  float axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx;
                  sprrtba axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx;
                  float axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx;
                  sprrtba var91;
                  label177: {
                     axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = aSeries.spr_u2514__u2109_();
                     axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = 0.0F;
                     axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = 0.0F;
                     if (axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx != null) {
                        switch (sprpoba.spr_u2031_[axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx.spr_u2583_().ordinal()]) {
                           case 1:

                              axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = Float.parseFloat(
                                 String.valueOf(
                                    rect.spr_u2525__uFEFF__u2014_() / (axxxxx.spr_u00AC_.size() - 1)
                                       * (axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx.spr_uFE3C__u2026_() / axxxxx.spr_u2154__u2026_())
                                 )
                              );
                              var91 = axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx;
                              break label177;
                           case 2:
                              axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = Float.parseFloat(
                                 String.valueOf(
                                    rect.spr_u2525__uFEFF__u2014_() / (axxxxx.spr_u00AC_.size() - 1)
                                       * (
                                          var68.spr_u215F__u2026_()
                                             / axxxxx.spr_u2154__u2026_()
                                             * (axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx.spr_uFE3C__u2026_() / 100.0)
                                       )
                                 )
                              );
                              var91 = axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx;
                              break label177;
                           case 3:
                              double axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = 0.0;

                              sprpeja var92;
                              label165: {
                                 try {
                                    axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx.spr_u2156__u2026_()
                                             .size()
                                          > axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx
                                       ? sprpkja.spr_u250A__u2019_(
                                          axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx.spr_u2156__u2026_()
                                             .spr_u232C__u00A9_(axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx)
                                       )
                                       : 0.0;
                                 } catch (Exception var62) {
                                    var92 = rect;
                                    spraqaa.spr_u232C__u25A4_(var62);
                                    break label165;
                                 }

                                 var92 = rect;
                              }

                              axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = Float.parseFloat(
                                 String.valueOf(
                                    var92.spr_u2525__uFEFF__u2014_() / (axxxxx.spr_u00AC_.size() - 1)
                                       * (axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx / axxxxx.spr_u2154__u2026_())
                                 )
                              );

                              sprpeja var93;
                              label160: {
                                 try {
                                    axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx.spr_u233E__u2018_()
                                             .size()
                                          > axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx
                                       ? sprpkja.spr_u250A__u2019_(
                                          axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx.spr_u233E__u2018_()
                                             .spr_u232C__u00A9_(axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx)
                                       )
                                       : 0.0;
                                 } catch (Exception var61) {
                                    var93 = rect;
                                    spraqaa.spr_u232C__u25A4_(var61);
                                    break label160;
                                 }

                                 var93 = rect;
                              }

                              axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = Float.parseFloat(
                                 String.valueOf(
                                    var93.spr_u2525__uFEFF__u2014_() / (axxxxx.spr_u00AC_.size() - 1)
                                       * (axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx / axxxxx.spr_u2154__u2026_())
                                 )
                              );
                              var91 = axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx;
                              break label177;
                           case 4:
                              axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = Float.parseFloat(
                                 String.valueOf(
                                    rect.spr_u2525__uFEFF__u2014_() / (axxxxx.spr_u00AC_.size() - 1)
                                       * axxxxxxxxxxxxxxxxxxxxxxxxxxxxxx
                                       * axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx.spr_uFE3C__u2026_()
                                 )
                              );
                              float axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = (float)(
                                    axxxxxxxxxxxxxxxxxxxxxxxxxxxxxx / (axxxxxxxxxx - axxxxxxxxx) * rect.spr_u2525__uFEFF__u2014_()
                                 )
                                 - rect.spr_u3181_() / axxxxxxxxxxxxx;
                              sprsuja axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = new sprsuja(
                                 axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx.spr_u2546__uFEFF__u2014_(), axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx
                              );
                              var91 = axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx;
                              axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx.spr_u3028__u3004_(
                                 axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx,
                                 axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx,
                                 axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx
                              );
                              break label177;
                           case 5:
                              axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = rect.spr_u2525__uFEFF__u2014_() > rect.spr_u222B__u00AC_()
                                 ? (axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = (float)(rect.spr_u2525__uFEFF__u2014_() / (axxxxx.spr_u00AC_.size() - 1) * 0.8))
                                 : (axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = (float)(rect.spr_u2525__uFEFF__u2014_() / (axxxxx.spr_u00AC_.size() - 1) * 1.2));
                        }
                     }

                     var91 = axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx;
                  }

                  if (var91.spr_u2583_() != sprokba.spr_u2031_) {
                     axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx.spr_u3028__u3004_(
                        axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx, axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx, axxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx
                     );
                  }
               }
            }
         }

         axxxxxxxxxxxxxxxxxxxxxxxxx++;
         sprovja.spr_u2122__u2446__uFEFF__u2014_(axxxxxxxxxxxxxxxxxxxx, axxxxxxxxxxxxxxxxxxxxxxxxxxxxx);
      }

      spr_u2524__u2103_(g, axxxxxxxxxxxxxxxxxxxxxx, axxxxxxxxxxxxxxxxxxxx, categoryAxisY, axxxxxxxxxxx, axxxxxxxxxxxx, a, axxxxxx);
      return a;
   }

   private static void spr_u2556__u2103_(
      sprxaa g,
      sprqrba series,
      sprvz list,
      float categoryAxisY,
      boolean hasDropLines,
      sprsnba dropLines,
      sprwvn paramOfDataLabels,
      sprdmba categoryAxis,
      sprpeja plotAreaRect
   ) {
      sprpeja a = new sprpeja(
         plotAreaRect.spr_u2546__uFEFF__u2014_(),
         plotAreaRect.spr_u3181_() + 1,
         plotAreaRect.spr_u222B__u00AC_(),
         plotAreaRect.spr_u2525__uFEFF__u2014_() + 1
      );
      sprcuja ax = g.spr_u2513__u00A9_();
      sprgeja axx = g.spr_u258C__u00B6_();
      g.spr_u251C__u00B6_(a);

      int axxx;
      for (int var10000 = axxx = 0; var10000 < list.size(); var10000 = ++axxx) {
         sprwvn axxxx;
         if ((axxxx = (sprwvn)list.spr_u232C__u00A9_(axxx)).size() >= 2) {
            sprsuja axxxxx = (sprsuja)axxxx.get(0);
            series.spr_u2510__u2103_()
               .spr_u2158__u2109_(axxxxx.spr_u2546__uFEFF__u2014_(), axxxxx.spr_u3181_(), axxxxx.spr_u2546__uFEFF__u2014_(), categoryAxisY);
            sprsuja[] var25 = new sprsuja[2 * axxxx.size()];
            boolean var10002 = true;
            sprsuja[] axxxxxx = var25;
            var10000 = 0;
            spregba.spr_u258E__u322B__u20E1_(axxxxxx);

            for (int axxxxxxx = 0; var10000 < axxxx.size(); var10000 = axxxxxxx) {
               sprsuja axxxxxxxx = (sprsuja)axxxx.get(axxxxxxx);
               axxxxxx[axxxxxxx] = axxxxxxxx;
               axxxxxx[axxxxxx.length - 1 - axxxxxxx] = new sprsuja(axxxxxxxx.spr_u2546__uFEFF__u2014_(), categoryAxisY);
               Object[] var27 = new Object[4];
               var10002 = true;
               Object[] axxxxxxxxx = var27;
               axxxxxxxxx[0] = series.spr_u250D__uFEFF__u2014_();
               axxxxxxxxx[1] = axxxxxxx;
               byte var10004 = 2;
               axxxxxxxxx[2] = new sprsuja(axxxxxxxx.spr_u2546__uFEFF__u2014_(), (axxxxxxxx.spr_u3181_() + axxxxxx[axxxxxx.length - 1 - axxxxxxx].spr_u3181_()) / 2.0F);
               axxxxxxx++;
               axxxxxxxxx[3] = categoryAxis;
               sprovja.spr_u2122__u2446__uFEFF__u2014_(paramOfDataLabels, axxxxxxxxx);
            }

            axxxxxx = spr_u2509__u2109_(axxxx, series, categoryAxisY);
            sprdrja var24 = new sprdrja();
            var24.spr_u3020__u2519_(axxxxxx);
            series.spr_u251C__u2103_().spr_u2023__u3004_(var24);
            series.spr_u2510__u2103_().spr_u2023__u3004_(var24);
         }
      }

      if (hasDropLines) {
         for (int var28 = axxx = 0; var28 < list.size(); var28 = ++axxx) {
            sprwvn axxxx = (sprwvn)list.spr_u232C__u00A9_(axxx);

            int var21;
            for (int var29 = var21 = 1; var29 < axxxx.size() - 1; var29 = var21) {
               sprsuja axxxxx = (sprsuja)axxxx.get(var21);
               float var10001 = axxxxx.spr_u2546__uFEFF__u2014_();
               float var31 = axxxxx.spr_u3181_();
               var21++;
               dropLines.spr_u2158__u2109_(var10001, var31, axxxxx.spr_u2546__uFEFF__u2014_(), categoryAxisY);
            }
         }
      }

      g.spr_u2583__u00B6_(axx);
   }
}
