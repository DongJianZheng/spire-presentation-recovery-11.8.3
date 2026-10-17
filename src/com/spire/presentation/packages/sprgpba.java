package com.spire.presentation.packages;

import com.spire.presentation.AppException;
import com.spire.presentation.DocumentEditException;
import java.lang.reflect.InvocationTargetException;
import java.util.Iterator;

public class sprgpba {
   public spreoba spr_u2019_;
   public sprecz spr_u00B6_;
   public sprncca spr_u201C_;
   public sprwvn spr_u2018_;
   private static final sprusca spr_u2020_;
   public sprhfr spr_u2026_;
   public sprqeca spr_u203C_;
   public sprwvn spr_u201D_ = new sprwvn();
   public static String spr_u2031_ = "plotArea";

   public spreoba spr_u250D__u3020_/* $VF was: spr┍〠 */() {
      return this.spr_u201D_.size() > 0 ? (spreoba)this.spr_u201D_.get(0) : null;
   }

   public spreoba spr_u2031__u3020_/* $VF was: spr‱〠 */() {
      return this.spr_u201D_.size() > 0 ? (spreoba)this.spr_u201D_.get(0) : null;
   }

   public sprgpba() {
      this.spr_u2018_ = new sprwvn();
   }

   public void spr_u251F__u3027_/* $VF was: spr┟〧 */(spreoba spreoba) {
      if (this.spr_u201D_.size() > 0) {
         this.spr_u201D_.set(0, spreoba);
      } else {
         this.spr_u201D_.add(spreoba);
      }
   }

   public void spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr sprhfr) {
      sprgpba sprgpba;
      label144: {
         sprhfr = sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */(spr_u2031_, sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */());
         label143:
         if (sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */(sprncca.spr_u203C_, sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */()) != null) {
            this.spr_u201C_ = new sprncca();

            try {
               this.spr_u201C_.spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr);
            } catch (DocumentEditException documenteditexception1) {
               documenteditexception1.printStackTrace();
               break label143;
            }

            sprgpba = this;
            break label144;
         }

         sprgpba = this;
      }

      sprgpba.spr_u2026_ = sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */("extLst", sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */());
      if (sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */(sprqeca.spr_u2031_, sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */()) != null) {
         this.spr_u203C_ = new sprqeca();
         this.spr_u203C_.spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr);
      }

      this.spr_u00B6_ = (sprecz)sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */("spPr", sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */());
      this.spr_u2018_.clear();
      int i = 0;
      int j = 0;
      int a = 0;
      Iterator iterator = sprhfr.iterator();

      while (true) {
         Iterator iterator2 = iterator;

         sprhfr ax;
         spreoba spreoba;
         sprmqba sprmqba;
         label113:
         while (true) {
            if (!iterator2.hasNext()) {
               for (Object __recoveredObject83 : this.spr_u201D_) { spreoba spreobax = (spreoba)__recoveredObject83;
                  int l = 0;
                  if (spreobax.spr_u203C_.size() > 0) {
                     l = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(spreobax.spr_u203C_.get(0), sprlgca.class).spr_u201D_;
                  }

                  Iterator iterator1 = this.spr_u2018_.iterator();

                  while (iterator1.hasNext()) {
                     if ((sprmqba = (sprmqba)iterator1.next()).spr_u2020_.spr_u201D_ == l && sprmqba.spr_u201D_ && this.spr_u2018_.size() > 2) {
                        spreobax.spr_u2031_ = true;
                        break;
                     }
                  }
               }

               return;
            }

            if ((ax = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */((sprkgr)iterator.next(), sprhfr.class)) != null) {
               spreoba = null;
               sprmqba = null;
               switch (spr_u2020_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(ax.spr_u25A7__u253B_/* $VF was: spr▧┻ */())) {
                  case 0:
                     spreoba = spreoba = new sprhwba();
                     break label113;
                  case 1:
                     spreoba = spreoba = new sprgoba();
                     break label113;
                  case 2:
                     spreoba = spreoba = new sprqqba();
                     break label113;
                  case 3:
                     spreoba = spreoba = new sprjmba();
                     break label113;
                  case 4:
                     spreoba = spreoba = new sprrnba();
                     break label113;
                  case 5:
                     spreoba = spreoba = new sprfvba();
                     break label113;
                  case 6:
                     spreoba = spreoba = new sprxtba();
                     break label113;
                  case 7:
                     spreoba = spreoba = new sprmoba();
                     break label113;
                  case 8:
                     spreoba = spreoba = new sprkuba();
                     break label113;
                  case 9:
                     spreoba = spreoba = new sprvtba();
                     break label113;
                  case 10:
                     spreoba = spreoba = new sprbsba();
                     break label113;
                  case 11:
                     spreoba = spreoba = new spryuba();
                     break label113;
                  case 12:
                     spreoba = spreoba = new sprupba();
                     break label113;
                  case 13:
                     spreoba = spreoba = new spryqba();
                     break label113;
                  case 14:
                     spreoba = spreoba = new sprztba();
                     break label113;
                  case 15:
                     spreoba = spreoba = new sprosba();
                     break label113;
                  case 16:
                     sprmqba = new sprwnba();
                     if (j == 0) {
                        j = 1;
                        spreoba = spreoba;
                     } else {
                        sprmqba.spr_u201D_ = true;
                        spreoba = spreoba;
                     }
                     break label113;
                  case 17:
                     a++;


                     int i1;
                     if (a <= 2) {
                        sprmqba = new sprytba();
                        i1 = i;
                     } else {
                        sprmqba = new sprwnba();
                        i1 = i;
                     }

                     if (i1 == 0) {
                        i = 1;
                        spreoba = spreoba;
                     } else {
                        sprmqba.spr_u201D_ = true;
                        spreoba = spreoba;
                     }
                     break label113;
                  case 18:
                     sprmqba = new sprqzba();
                     if (j == 0) {
                        j = 1;
                        spreoba = spreoba;
                     } else {
                        sprmqba.spr_u201D_ = true;
                        spreoba = spreoba;
                     }
                     break label113;
                  case 19:
                     sprmqba = new spravba();
                     if (i == 0) {
                        i = 1;
                        spreoba = spreoba;
                        break label113;
                     }

                     sprmqba.spr_u201D_ = true;
                  default:
                     spreoba = spreoba;
                     break label113;
               }
            }

            iterator2 = iterator;
         }

         if (spreoba != null) {
            label133: {
               try {
                  spreoba.spr_u2527__u2539_/* $VF was: spr┧┹ */(ax);
               } catch (InvocationTargetException invocationtargetexception) {
                  sprgpba = this;
                  invocationtargetexception.printStackTrace();
                  break label133;
               } catch (DocumentEditException documenteditexception) {
                  sprgpba = this;
                  documenteditexception.printStackTrace();
                  break label133;
               } catch (InstantiationException instantiationexception) {
                  sprgpba = this;
                  instantiationexception.printStackTrace();
                  break label133;
               } catch (IllegalAccessException illegalaccessexception) {
                  sprgpba = this;
                  illegalaccessexception.printStackTrace();
                  break label133;
               }

               sprgpba = this;
            }

            sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(sprgpba.spr_u201D_, spreoba);
         } else if (sprmqba != null) {
            sprmqba.spr_u2527__u2539_/* $VF was: spr┧┹ */(ax);
            sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(this.spr_u2018_, sprmqba);
         }
      }
   }

   public void spr_u2590__u3020_/* $VF was: spr▐〠 */(sprhfr sprhfr) throws IllegalAccessException, InstantiationException, InvocationTargetException, AppException {
      sprhfr = sprhfr.spr_u25A1__u253B_/* $VF was: spr□┻ */(spr_u2031_, sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */());
      if (this.spr_u00B6_ != null) {
         sprhfr.spr_u2554__u253B_/* $VF was: spr╔┻ */(this.spr_u00B6_);
      }

      if (this.spr_u201D_ != null) {
         this.spr_u2247__u3020_/* $VF was: spr≇〠 */(sprhfr);
      }

      if (this.spr_u2018_.size() > 0) {
         Iterator iterator = this.spr_u2018_.iterator();

         while (iterator.hasNext()) {
            Object a;
            if ((a = iterator.next()) instanceof sprwnba) {
               ((sprwnba)a).spr_u250E__u3027_/* $VF was: spr┎〧 */(sprhfr);
            } else if (a instanceof sprytba) {
               ((sprytba)a).spr_u250E__u3027_/* $VF was: spr┎〧 */(sprhfr);
            }
         }
      }
   }

   public void spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr sprhfr) throws IllegalAccessException, InstantiationException, InvocationTargetException, sprftaa {
      sprhfr = sprhfr.spr_u25A1__u253B_/* $VF was: spr□┻ */(spr_u2031_, sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */());
      if (this.spr_u203C_ != null) {
         this.spr_u203C_.spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr);
      }

      if (this.spr_u201D_.size() > 0) {
         Iterator a;
         Iterator iterator3 = a = this.spr_u201D_.iterator();

         while (iterator3.hasNext()) {
            spreoba ax = (spreoba)a.next();
            iterator3 = a;
            ax.spr_u203B__u253A_/* $VF was: spr※┺ */(sprhfr);
         }
      }

      Iterator iterator1;
      Iterator iterator2 = iterator1 = this.spr_u2018_.iterator();

      while (iterator2.hasNext()) {
         sprmqba sprmqba = (sprmqba)iterator1.next();
         iterator2 = iterator1;
         sprmqba.spr_u203B__u253A_/* $VF was: spr※┺ */(sprhfr);
      }

      if (this.spr_u201C_ != null) {
         this.spr_u201C_.spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr);
      }

      if (this.spr_u00B6_ != null) {
         sprhfr.spr_u2554__u253B_/* $VF was: spr╔┻ */(this.spr_u00B6_);
      }

      if (this.spr_u2026_ != null) {
         sprhfr.spr_u2554__u253B_/* $VF was: spr╔┻ */(this.spr_u2026_);
      }
   }

   public sprlgca spr_u2550__u3020_/* $VF was: spr═〠 */(int i) {
      for (Object __recoveredObject310 : this.spr_u2018_) { sprmqba sprmqba = (sprmqba)__recoveredObject310;
         if (i == sprmqba.spr_u2020_.spr_u201D_) {
            return sprmqba.spr_u2020_;
         }
      }

      return null;
   }

   public void spr_u233C__u3027_/* $VF was: spr⌼〧 */(sprhfr sprhfr) throws DocumentEditException, InstantiationException, IllegalAccessException, InvocationTargetException {
      sprhfr sprhfrx;
      label62: {
         sprhfr = sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */(spr_u2031_, sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */());
         this.spr_u00B6_ = (sprecz)sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */("spPr", sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */());
         sprhfr sprhfrxx = sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */("plotAreaRegion", sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */());
         sprhfr[] ax;
         int axx;
         if ((ax = sprhfrxx.spr_u2122__u253C_/* $VF was: spr™┼ */("series", sprhfrxx.spr_u25A0__u250E_/* $VF was: spr■┎ */())).length > 0) {
            for (int l = axx = 0; l < ax.length; l = ++axx) {
               String s = ax[axx].spr_u251B__u253B_/* $VF was: spr┛┻ */("layoutId");
               spreoba spreoba = null;
               if ("funnel".equals(s)
                  || sprtks.spr_u2156__u201C_/* $VF was: spr⅖“ */("qygffp`pv").equals(s)
                  || sprqzx.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0001\u001e\u0010\t\u0018\r\u0005").equals(s)
                  || sprtks.spr_u2156__u201C_/* $VF was: spr⅖“ */("etfp`ssy~").equals(s)
                  || sprqzx.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001f\u0000\u0002\u0017\u0019\u0007\u001f\u0001").equals(s)
                  || sprtks.spr_u2156__u201C_/* $VF was: spr⅖“ */("qygffp`pvV}ygx|").equals(s)
                  || sprqzx.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000e\u001a\u0014\"\u0004\u001c\u001f\u001e\t\u0007").equals(s)
                  || sprtks.spr_u2156__u201C_/* $VF was: spr⅖“ */("`pu|}{_tb").equals(s)) {
                  spreoba = new sprobca();
               }

               if (spreoba != null) {
                  sprhfrx = sprhfr;
                  spreoba.spr_u2527__u2539_/* $VF was: spr┧┹ */(sprhfrxx);
                  this.spr_u201D_.add(spreoba);
                  break label62;
               }
            }
         }

         sprhfrx = sprhfr;
      }

      sprhfr[] asprhfr1;
      int j;
      if ((asprhfr1 = sprhfrx.spr_u2122__u253C_/* $VF was: spr™┼ */("axis", sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */())).length > 0) {
         for (int k = j = 0; k < asprhfr1.length; k = ++j) {
            if (asprhfr1[j].spr_u2120__u253A_/* $VF was: spr℠┺ */("catScaling", sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */()) != null) {
               sprwnba sprwnba = new sprwnba();
               sprwnba.spr_u244A__u3020_/* $VF was: spr⑊〠 */(asprhfr1[j]);
               this.spr_u2018_.add(sprwnba);
            } else if (asprhfr1[j].spr_u2120__u253A_/* $VF was: spr℠┺ */("valScaling", sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */()) != null) {
               sprytba sprytba = new sprytba();
               sprytba.spr_u244A__u3020_/* $VF was: spr⑊〠 */(asprhfr1[j]);
               this.spr_u2018_.add(sprytba);
            }
         }
      }
   }

   public void spr_u233E__u3020_/* $VF was: spr⌾〠 */(spreoba spreoba) {
      if (this.spr_u201D_.size() > 0) {
         this.spr_u201D_.set(0, spreoba);
      } else {
         sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(this.spr_u201D_, spreoba);
      }
   }

   static {
      String[] astring = new String[20];
      boolean flag = true;
      astring[0] = "areaChart";
      astring[1] = "area3DChart";
      astring[2] = "lineChart";
      astring[3] = "line3DChart";
      astring[4] = "stockChart";
      astring[5] = "radarChart";
      astring[6] = "ofPieChart";
      astring[7] = "pieChart";
      astring[8] = "pie3DChart";
      astring[9] = "scatterChart";
      astring[10] = "surface3DChart";
      astring[11] = "surfaceChart";
      astring[12] = "doughnutChart";
      astring[13] = "bar3DChart";
      astring[14] = "barChart";
      astring[15] = "bubbleChart";
      astring[16] = "catAx";
      astring[17] = "valAx";
      astring[18] = "dateAx";
      astring[19] = "serAx";
      spr_u2020_ = new sprusca(astring);
   }

   private void spr_u2247__u3020_(com.spire.presentation.packages.sprhfr arg0) throws java.lang.IllegalAccessException, java.lang.InstantiationException, java.lang.reflect.InvocationTargetException, com.spire.presentation.AppException {
      java.lang.String recoveredValue0 = "plotAreaRegion";
      java.lang.String recoveredValue1 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u25A0__u250E_();
      com.spire.presentation.packages.sprhfr recoveredValue2 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u25A1__u253B_((java.lang.String)(recoveredValue0), (java.lang.String)(recoveredValue1));
      com.spire.presentation.packages.sprhfr recoveredValue3 = recoveredValue2;
      com.spire.presentation.packages.sprwvn recoveredValue4 = ((com.spire.presentation.packages.sprgpba)(this)).spr_u201D_;
      java.lang.Object recoveredValue5 = ((com.spire.presentation.packages.sprwvn)(recoveredValue4)).get((int)(0));
      com.spire.presentation.packages.spreoba recoveredValue6 = (com.spire.presentation.packages.spreoba)((java.lang.Object)(recoveredValue5));
      com.spire.presentation.packages.sprwvn recoveredValue7 = ((com.spire.presentation.packages.spreoba)(recoveredValue6)).spr_u201D_;
      if (recoveredValue7 == null) {
         return;
      } else {
         com.spire.presentation.packages.sprwvn recoveredValue8 = ((com.spire.presentation.packages.sprgpba)(this)).spr_u201D_;
         java.lang.Object recoveredValue9 = ((com.spire.presentation.packages.sprwvn)(recoveredValue8)).get((int)(0));
         com.spire.presentation.packages.spreoba recoveredValue10 = (com.spire.presentation.packages.spreoba)((java.lang.Object)(recoveredValue9));
         com.spire.presentation.packages.sprwvn recoveredValue11 = ((com.spire.presentation.packages.spreoba)(recoveredValue10)).spr_u201D_;
         java.util.Iterator recoveredValue12 = ((java.lang.Iterable)(recoveredValue11)).iterator();
         java.util.Iterator recoveredValue13 = recoveredValue12;
         java.util.Iterator recoveredValue14 = (java.util.Iterator)(recoveredValue12);
         looprecoveredValue15: while (true) {
            boolean recoveredValue16 = ((java.util.Iterator)(recoveredValue14)).hasNext();
            if ((recoveredValue16 ? 1 : 0) == 0) {
               return;
            } else {
               java.lang.Object recoveredValue17 = ((java.util.Iterator)(recoveredValue13)).next();
               com.spire.presentation.packages.sprgdca recoveredValue18 = (com.spire.presentation.packages.sprgdca)((java.lang.Object)(recoveredValue17));
               ((com.spire.presentation.packages.sprgdca)(recoveredValue18)).spr_u2590__u3020_((com.spire.presentation.packages.sprhfr)(recoveredValue3));
               java.util.Iterator recoveredValue19 = (java.util.Iterator)(recoveredValue13);
               recoveredValue14 = recoveredValue19;
               continue looprecoveredValue15;
            }
         }
      }
   }
}
