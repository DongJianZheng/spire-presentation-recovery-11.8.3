package com.spire.presentation.charts.entity;

import com.spire.presentation.PptObject;
import com.spire.presentation.TriState;
import com.spire.presentation.charts.ChartMarkerType;
import com.spire.presentation.charts.ChartShapeType;
import com.spire.presentation.charts.ChartType;
import com.spire.presentation.charts.ErrorBarSimpleType;
import com.spire.presentation.charts.ErrorValueType;
import com.spire.presentation.charts.IChartGridLine;
import com.spire.presentation.charts.IErrorBarsFormat;
import com.spire.presentation.charts.ITrendlines;
import com.spire.presentation.charts.QuartileCalculation;
import com.spire.presentation.charts.TreeMapLabelOption;
import com.spire.presentation.charts.TrendlineSimpleType;
import com.spire.presentation.collections.CellRanges;
import com.spire.presentation.collections.ChartDataLabelCollection;
import com.spire.presentation.collections.ChartDataPointCollection;
import com.spire.presentation.drawing.ColorFormat;
import com.spire.presentation.drawing.ColorType;
import com.spire.presentation.drawing.EffectDag;
import com.spire.presentation.drawing.FillFormat;
import com.spire.presentation.drawing.FillFormatType;
import com.spire.presentation.drawing.FormatThreeD;
import com.spire.presentation.drawing.SchemeColor;
import com.spire.presentation.packages.sprbwba;
import com.spire.presentation.packages.sprdaca;
import com.spire.presentation.packages.sprdzba;
import com.spire.presentation.packages.sprebca;
import com.spire.presentation.packages.sprecz;
import com.spire.presentation.packages.spregca;
import com.spire.presentation.packages.sprenba;
import com.spire.presentation.packages.spreoba;
import com.spire.presentation.packages.sprepba;
import com.spire.presentation.packages.spresca;
import com.spire.presentation.packages.sprfbca;
import com.spire.presentation.packages.sprgdca;
import com.spire.presentation.packages.sprhfr;
import com.spire.presentation.packages.sprhuba;
import com.spire.presentation.packages.sprjdca;
import com.spire.presentation.packages.sprjoba;
import com.spire.presentation.packages.sprjtba;
import com.spire.presentation.packages.sprkmba;
import com.spire.presentation.packages.sprldca;
import com.spire.presentation.packages.sprlgca;
import com.spire.presentation.packages.sprmqja;
import com.spire.presentation.packages.sprnuba;
import com.spire.presentation.packages.sprovja;
import com.spire.presentation.packages.sprpuba;
import com.spire.presentation.packages.sprraia;
import com.spire.presentation.packages.sprssba;
import com.spire.presentation.packages.sprtrda;
import com.spire.presentation.packages.sprupba;
import com.spire.presentation.packages.sprwfca;
import com.spire.presentation.packages.sprwvn;
import com.spire.presentation.packages.sprydr;
import java.awt.Color;
import java.lang.reflect.InvocationTargetException;
import java.util.Iterator;

public class ChartSeriesDataFormat extends PptObject {
   private FillFormat spr_u2511_;
   public ChartMarkerType spr_u2510_;
   public sprebca spr_u244A_;
   public String spr_u222F_;
   public ChartType spr_u2242_;
   public String spr_u21C7_;
   public ChartShapeType spr_u21AE_;
   public sprjoba spr_u2247_;
   public CellRanges spr_u222D_;
   public CellRanges spr_u21A1_;
   private sprnuba spr_u2328_;
   public sprjdca spr_u232E_;
   public boolean spr_u222B_;
   public sprhfr spr_u21C6_;
   public TreeMapLabelOption spr_u06E9_;
   public sprdzba spr_u233A_;
   private boolean spr_u222C_;
   public spregca spr_u2326_;
   public int spr_u2243_;
   public sprwvn spr_u2327_;
   public CellRanges spr_u232B_;
   public boolean spr_u2339_;
   public ChartEffectFormat spr_u21A0_;
   public String spr_u233B_;
   public boolean spr_u224C_;
   public boolean spr_u232D_;
   public String spr_u222E_;
   public String spr_u232C_;
   public int spr_u224B_;
   public boolean spr_uFE34_;
   public CellRanges spr_u2042_;
   public TriState spr_u2030_;
   public int spr_uFE3C_;
   public String spr_u2023_;
   public sprhfr spr_u2013_;
   public ChartDataPointCollection spr_uFEFF__u2014_;
   private sprwvn spr_u00AC_;
   public boolean spr_uFE3B_;
   private static sprmqja[] spr_u203B_;
   public CellRanges spr_u00A7_;
   public int spr_u2046_;
   private boolean spr_u2122_;
   public ChartDataLabelCollection spr_u2021_;
   public int spr_u2022_;
   public boolean spr_u00AE_;
   public int spr_u00A9_;
   public spregca spr_u2019_;
   private sprnuba spr_u00B6_;
   public ChartEffectFormat spr_u201C_;
   public boolean spr_u2018_;
   private static sprmqja[] spr_u2020_;
   public boolean spr_u2026_;
   public sprlgca spr_u201D_;
   public CellRanges spr_u2031_;

   public Color getMaxValueColor() throws Exception {
      if (this.spr_u2247_ != null && this.spr_u2247_.spr_u203C_ != null) {
         this.spr_u2247_.spr_u203C_.spr_u201D_.spr_u2554__u253A_/* $VF was: spr╔┺ */(this.spr_u244A_);
         return this.spr_u2247_.spr_u203C_.spr_u201D_.getColor();
      } else {
         ColorFormat colorformat = new ColorFormat(this.spr_u244A_);
         colorformat.setColorType(ColorType.SCHEME);
         colorformat.setSchemeColor(SchemeColor.ACCENT_1);
         colorformat.spr_u2122__u2557_/* $VF was: spr™╗ */().spr_u2551__u2539_/* $VF was: spr║┹ */(sprydr.spr_uFE3C_, 0.75F);
         return colorformat.getColor();
      }
   }

   public int getDistance() {
      return this.spr_u2046_;
   }

   public int getIndex() {
      return this.spr_u2022_;
   }

   public FillFormat spr_u2507__u2109_/* $VF was: spr┇℉ */() {
      return this.spr_u2511_;
   }

   public ITrendlines spr_u252B__u3020_/* $VF was: spr┫〠 */(int i) {
      TrendlineSimpleType trendlinesimpletype = TrendlineSimpleType.getTrendlineSimpleTypeFromValue(i);
      return this.addTrendLine(trendlinesimpletype);
   }

   public void setMinValueColor(Color color) throws Exception {
      if (this.spr_u2247_ != null) {
         if (this.spr_u2247_.spr_u201D_ == null) {
            this.spr_u2247_.spr_u201D_ = new sprkmba();
            this.spr_u2247_.spr_u201D_.spr_u201D_ = new ColorFormat(this.spr_u244A_);
         }

         this.spr_u2247_.spr_u201D_.spr_u201D_.setColor(color);
      } else {
         this.spr_u2247_ = new sprjoba();
         this.spr_u2247_.spr_u201D_ = new sprkmba();
         this.spr_u2247_.spr_u201D_.spr_u201D_ = new ColorFormat(this.spr_u244A_);
         this.spr_u2247_.spr_u201D_.spr_u201D_.setColor(color);
      }
   }

   public boolean isShowOutlierPoints() {
      return this.spr_u232E_.spr_u2545__u2109_/* $VF was: spr╅℉ */();
   }

   public ChartDataLabelCollection getDataLabels() {
      return this.spr_u2021_;
   }

   public sprnuba spr_u2526__u00B6_/* $VF was: spr┦¶ */() {
      return this.spr_u00B6_;
   }

   public boolean isShowInnerPoints() {
      return this.spr_u232E_.spr_u2527__u2103_/* $VF was: spr┧℃ */();
   }

   public void setMarkerStyle(ChartMarkerType chartmarkertype) {
      this.spr_u2510_ = chartmarkertype;
   }

   public CellRanges spr_u2242__u3027_/* $VF was: spr≂〧 */() {
      return this.spr_u232B_;
   }

   public void isShowOutlierPoints(boolean i) {
      this.spr_u232E_.spr_u2530__u3020_/* $VF was: spr┰〠 */((boolean)i);
   }

   public ITrendlines addTrendLine(TrendlineSimpleType trendlinesimpletype) {
      sprenba a;
      sprenba sprenbax = a = new sprenba();
      sprenbax.settype(trendlinesimpletype);
      ChartSeriesDataFormat chartseriesdataformat1;
      if (sprenbax.gettype() == TrendlineSimpleType.MOVING_AVERAGE) {
         chartseriesdataformat1 = this;
         a.setperiod(2);
      } else {
         if (a.gettype() == TrendlineSimpleType.POLYNOMIAL) {
            a.setpolynomialTrendlineOrder(2);
         }

         chartseriesdataformat1 = this;
      }

      sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(chartseriesdataformat1.spr_u3028__u3020_/* $VF was: spr〨〠 */(), a);
      return a;
   }

   public void setMarkerSize(int i) {
      this.spr_uFE3C_ = i;
   }

   public boolean isShowConnectorLines() {
      return this.spr_u2339_;
   }

   public void setUseSecondAxis(boolean i) throws Exception {
      this.spr_u222B_ = (boolean)i;
      this.spr_u224B_ = this.spr_u244A_.spr_u2536__u3027_/* $VF was: spr┶〧 */(this);
   }

   public sprnuba spr_u2527__u00B6_/* $VF was: spr┧¶ */() {
      return this.spr_u2328_;
   }

   public CellRanges getValues() {
      return this.spr_u2031_;
   }

      public ChartSeriesDataFormat(com.spire.presentation.packages.sprebca arg0, com.spire.presentation.packages.sprjtba arg1, com.spire.presentation.charts.ChartType arg2) throws java.lang.Exception {
      java.lang.String recoveredValue0 = "";
      java.lang.String recoveredValue1 = "";
      java.lang.String recoveredValue2 = "";
      super();
      com.spire.presentation.charts.ChartMarkerType recoveredValue3 = com.spire.presentation.charts.ChartMarkerType.UN_DEFINED;
      this.spr_u2510_ = recoveredValue3;
      this.spr_u2023_ = recoveredValue2;
      com.spire.presentation.charts.ChartShapeType recoveredValue4 = com.spire.presentation.charts.ChartShapeType.BOX;
      this.spr_u21AE_ = recoveredValue4;
      this.spr_u2018_ = ((0 & 1) != 0);
      this.spr_u222E_ = recoveredValue1;
      com.spire.presentation.collections.CellRanges recoveredValue6 = new com.spire.presentation.collections.CellRanges();
      this.spr_u222D_ = recoveredValue6;
      com.spire.presentation.collections.CellRanges recoveredValue8 = new com.spire.presentation.collections.CellRanges();
      this.spr_u2031_ = recoveredValue8;
      com.spire.presentation.collections.CellRanges recoveredValue10 = new com.spire.presentation.collections.CellRanges();
      this.spr_u21A1_ = recoveredValue10;
      com.spire.presentation.collections.CellRanges recoveredValue12 = new com.spire.presentation.collections.CellRanges();
      this.spr_u00A7_ = recoveredValue12;
      com.spire.presentation.collections.CellRanges recoveredValue14 = new com.spire.presentation.collections.CellRanges();
      this.spr_u2042_ = recoveredValue14;
      com.spire.presentation.collections.ChartDataPointCollection recoveredValue16 = new com.spire.presentation.collections.ChartDataPointCollection();
      this.spr_uFEFF__u2014_ = recoveredValue16;
      this.spr_u2122_ = ((0 & 1) != 0);
      com.spire.presentation.packages.sprwvn recoveredValue18 = new com.spire.presentation.packages.sprwvn();
      this.spr_u00AC_ = recoveredValue18;
      this.spr_u222C_ = ((0 & 1) != 0);
      this.spr_u222B_ = ((0 & 1) != 0);
      this.spr_uFE3B_ = ((1 & 1) != 0);
      this.spr_u232D_ = ((1 & 1) != 0);
      this.spr_u233B_ = recoveredValue0;
      this.spr_u21C7_ = recoveredValue0;
      this.spr_u224C_ = ((0 & 1) != 0);
      com.spire.presentation.packages.sprjdca recoveredValue20 = new com.spire.presentation.packages.sprjdca();
      this.spr_u232E_ = recoveredValue20;
      com.spire.presentation.charts.TreeMapLabelOption recoveredValue21 = com.spire.presentation.charts.TreeMapLabelOption.overlapping;
      this.spr_u06E9_ = recoveredValue21;
      this.spr_u244A_ = arg0;
      this.spr_u2242_ = arg2;
      joinrecoveredValue22: {
if (arg1 == null) {
         int recoveredValue23 = 0;
         int recoveredValue24 = 0;
         com.spire.presentation.packages.sprwuba recoveredValue25 = ((com.spire.presentation.packages.sprebca)(arg0)).spr_u2532__u3028_();
         com.spire.presentation.collections.ChartSeriesFormatCollection recoveredValue26 = ((com.spire.presentation.packages.sprwuba)(recoveredValue25)).spr_u201D__u3027_();
         java.util.Iterator recoveredValue27 = ((java.lang.Iterable)(recoveredValue26)).iterator();
         java.util.Iterator recoveredValue28 = recoveredValue27;
         int recoveredValue29 = (int)(recoveredValue23);
         int recoveredValue30 = (int)(recoveredValue24);
         looprecoveredValue31: while (true) {
            boolean recoveredValue32 = ((java.util.Iterator)(recoveredValue28)).hasNext();
            joinrecoveredValue33: {
      if ((recoveredValue32 ? 1 : 0) == 0) {
               
               break joinrecoveredValue33;
            } else {
               java.lang.Object recoveredValue35 = ((java.util.Iterator)(recoveredValue28)).next();
               com.spire.presentation.charts.entity.ChartSeriesDataFormat recoveredValue36 = (com.spire.presentation.charts.entity.ChartSeriesDataFormat)((java.lang.Object)(recoveredValue35));
               com.spire.presentation.charts.entity.ChartSeriesDataFormat recoveredValue37 = recoveredValue36;
               int recoveredValue38 = ((com.spire.presentation.charts.entity.ChartSeriesDataFormat)(recoveredValue36)).getIndex();
               int recoveredValue44;
               joinrecoveredValue39: {
         if (recoveredValue38 <= recoveredValue29) {
                  recoveredValue44 = (int)(recoveredValue29);
                  break joinrecoveredValue39;
               } else {
                  int recoveredValue41 = ((com.spire.presentation.charts.entity.ChartSeriesDataFormat)(recoveredValue37)).getIndex();
                  int recoveredValue42 = recoveredValue41;
                  recoveredValue44 = (int)(recoveredValue42);
                  break joinrecoveredValue39;
               }
               }
               int recoveredValue45 = ((com.spire.presentation.charts.entity.ChartSeriesDataFormat)(recoveredValue37)).spr_u00A9_;
               if (recoveredValue45 <= recoveredValue30) {
                  int recoveredValue46 = (int)(recoveredValue44);
                  int recoveredValue47 = (int)(recoveredValue30);
                  recoveredValue29 = recoveredValue46;
                  recoveredValue30 = recoveredValue47;
                  continue looprecoveredValue31;
               } else {
                  int recoveredValue48 = ((com.spire.presentation.charts.entity.ChartSeriesDataFormat)(recoveredValue37)).spr_u00A9_;
                  int recoveredValue49 = recoveredValue48;
                  int recoveredValue50 = (int)(recoveredValue44);
                  int recoveredValue51 = (int)(recoveredValue49);
                  recoveredValue29 = recoveredValue50;
                  recoveredValue30 = recoveredValue51;
                  continue looprecoveredValue31;
               }
            }
            }
            int recoveredValue52 = (recoveredValue29 + 1);
            this.spr_u2022_ = recoveredValue52;
            int recoveredValue53 = (recoveredValue30 + 1);
            this.spr_u00A9_ = recoveredValue53;
            
            break joinrecoveredValue22;
         }
      } else {
         boolean recoveredValue55 = ((com.spire.presentation.packages.sprjtba)(arg1)).spr_u00B6_;
         this.spr_uFE3B_ = recoveredValue55;
         com.spire.presentation.packages.sprcqba recoveredValue56 = ((com.spire.presentation.packages.sprjtba)(arg1)).spr_u2020_;
         joinrecoveredValue57: {
   if (recoveredValue56 == null) {
            
            break joinrecoveredValue57;
         } else {
            com.spire.presentation.packages.sprcqba recoveredValue59 = ((com.spire.presentation.packages.sprjtba)(arg1)).spr_u2020_;
            int recoveredValue60 = ((com.spire.presentation.packages.sprcqba)(recoveredValue59)).spr_u2031_;
            this.spr_u2022_ = recoveredValue60;
            
            break joinrecoveredValue57;
         }
         }
         com.spire.presentation.packages.sprdfca recoveredValue62 = ((com.spire.presentation.packages.sprjtba)(arg1)).spr_u2018_;
         if (recoveredValue62 == null) {
            
            break joinrecoveredValue22;
         } else {
            com.spire.presentation.packages.sprdfca recoveredValue64 = ((com.spire.presentation.packages.sprjtba)(arg1)).spr_u2018_;
            int recoveredValue65 = ((com.spire.presentation.packages.sprdfca)(recoveredValue64)).spr_u201D_;
            this.spr_u00A9_ = recoveredValue65;
            
            break joinrecoveredValue22;
         }
      }
      }
      boolean recoveredValue67 = ((java.lang.Object)(arg1) instanceof com.spire.presentation.packages.sprgdca);
      joinrecoveredValue68: {
if ((recoveredValue67 ? 1 : 0) == 0) {
         
         break joinrecoveredValue68;
      } else {
         com.spire.presentation.packages.sprgdca recoveredValue70 = (com.spire.presentation.packages.sprgdca)((java.lang.Object)(arg1));
         com.spire.presentation.packages.sprgdca recoveredValue71 = recoveredValue70;
         java.lang.String recoveredValue72 = ((com.spire.presentation.packages.sprgdca)(recoveredValue71)).spr_u2026_;
         this.spr_u233B_ = recoveredValue72;
         java.lang.String recoveredValue73 = ((com.spire.presentation.packages.sprgdca)(recoveredValue71)).spr_u201D_;
         this.spr_u21C7_ = recoveredValue73;
         com.spire.presentation.packages.sprlgca recoveredValue74 = ((com.spire.presentation.packages.sprgdca)(recoveredValue71)).spr_u2019_;
         this.spr_u201D_ = recoveredValue74;
         java.lang.String recoveredValue75 = ((com.spire.presentation.packages.sprgdca)(recoveredValue71)).spr_u2018_;
         this.spr_u232C_ = recoveredValue75;
         java.lang.String recoveredValue76 = ((com.spire.presentation.packages.sprgdca)(recoveredValue71)).spr_u2031_;
         this.spr_u222F_ = recoveredValue76;
         boolean recoveredValue77 = ((com.spire.presentation.packages.sprgdca)(recoveredValue71)).spr_u00A9_;
         this.spr_u224C_ = recoveredValue77;
         com.spire.presentation.packages.sprwaca recoveredValue78 = ((com.spire.presentation.packages.sprgdca)(recoveredValue71)).spr_u203C_;
         joinrecoveredValue79: {
   if (recoveredValue78 == null) {
            
            break joinrecoveredValue79;
         } else {
            com.spire.presentation.packages.sprwaca recoveredValue81 = ((com.spire.presentation.packages.sprgdca)(recoveredValue71)).spr_u203C_;
            boolean recoveredValue82 = ((com.spire.presentation.packages.sprwaca)(recoveredValue81)).spr_u2585__u2103_();
            joinrecoveredValue83: {
      if ((recoveredValue82 ? 1 : 0) == 0) {
               
               break joinrecoveredValue83;
            } else {
               this.spr_u2339_ = ((1 & 1) != 0);
               
               break joinrecoveredValue83;
            }
            }
            com.spire.presentation.packages.sprwaca recoveredValue86 = ((com.spire.presentation.packages.sprgdca)(recoveredValue71)).spr_u203C_;
            com.spire.presentation.packages.sprjdca recoveredValue87 = ((com.spire.presentation.packages.sprwaca)(recoveredValue86)).spr_u2018_;
            this.spr_u232E_ = recoveredValue87;
            com.spire.presentation.packages.sprwaca recoveredValue88 = ((com.spire.presentation.packages.sprgdca)(recoveredValue71)).spr_u203C_;
            com.spire.presentation.charts.TreeMapLabelOption recoveredValue89 = ((com.spire.presentation.packages.sprwaca)(recoveredValue88)).spr_u203C_;
            this.spr_u06E9_ = recoveredValue89;
            com.spire.presentation.packages.sprwaca recoveredValue90 = ((com.spire.presentation.packages.sprgdca)(recoveredValue71)).spr_u203C_;
            com.spire.presentation.packages.sprdzba recoveredValue91 = ((com.spire.presentation.packages.sprwaca)(recoveredValue90)).spr_u2026_;
            this.spr_u233A_ = recoveredValue91;
            com.spire.presentation.packages.sprwaca recoveredValue92 = ((com.spire.presentation.packages.sprgdca)(recoveredValue71)).spr_u203C_;
            com.spire.presentation.packages.sprwvn recoveredValue93 = ((com.spire.presentation.packages.sprwaca)(recoveredValue92)).spr_u201C_;
            int recoveredValue94 = ((com.spire.presentation.packages.sprwvn)(recoveredValue93)).size();
            if (recoveredValue94 == 0) {
               
               break joinrecoveredValue79;
            } else {
               com.spire.presentation.packages.sprwvn recoveredValue97 = new com.spire.presentation.packages.sprwvn();
               this.spr_u2327_ = recoveredValue97;
               com.spire.presentation.packages.sprwvn recoveredValue98 = ((com.spire.presentation.charts.entity.ChartSeriesDataFormat)(this)).spr_u2327_;
               com.spire.presentation.packages.sprwaca recoveredValue99 = ((com.spire.presentation.packages.sprgdca)(recoveredValue71)).spr_u203C_;
               com.spire.presentation.packages.sprwvn recoveredValue100 = ((com.spire.presentation.packages.sprwaca)(recoveredValue99)).spr_u201C_;
               ((com.spire.presentation.packages.sprwvn)(recoveredValue98)).spr_u233A__u2510_((com.spire.presentation.packages.sprww)(recoveredValue100));
               
               break joinrecoveredValue79;
            }
         }
         }
         com.spire.presentation.packages.sprjoba recoveredValue102 = ((com.spire.presentation.packages.sprgdca)(recoveredValue71)).spr_u201C_;
         this.spr_u2247_ = recoveredValue102;
         
         break joinrecoveredValue68;
      }
      }
      java.lang.Object recoveredValue104 = null;
      com.spire.presentation.packages.spreoba recoveredValue130;
      com.spire.presentation.packages.spreoba recoveredValue131;
      joinrecoveredValue105: {
if (arg1 == null) {
         recoveredValue130 = (com.spire.presentation.packages.spreoba)((com.spire.presentation.packages.spreoba)(recoveredValue104));
recoveredValue131 = (com.spire.presentation.packages.spreoba)((com.spire.presentation.packages.spreoba)(recoveredValue104));
         break joinrecoveredValue105;
      } else {
         com.spire.presentation.packages.spreoba recoveredValue107 = ((com.spire.presentation.packages.sprjtba)(arg1)).spr_u203C_;
         if (recoveredValue107 == null) {
            recoveredValue130 = (com.spire.presentation.packages.spreoba)((com.spire.presentation.packages.spreoba)(recoveredValue104));
recoveredValue131 = (com.spire.presentation.packages.spreoba)((com.spire.presentation.packages.spreoba)(recoveredValue104));
            break joinrecoveredValue105;
         } else {
            com.spire.presentation.packages.spreoba recoveredValue109 = ((com.spire.presentation.packages.sprjtba)(arg1)).spr_u203C_;
            com.spire.presentation.packages.spreoba recoveredValue110 = recoveredValue109;
            int recoveredValue111 = 0;
            int recoveredValue112 = (int)(recoveredValue111);
            int recoveredValue113 = (int)(0);
            looprecoveredValue114: while (true) {
               com.spire.presentation.packages.sprgxba recoveredValue115 = ((com.spire.presentation.packages.sprebca)(arg0)).spr_u00B6_;
               com.spire.presentation.packages.sprgpba recoveredValue116 = ((com.spire.presentation.packages.sprgxba)(recoveredValue115)).spr_u203C_;
               com.spire.presentation.packages.sprwvn recoveredValue117 = ((com.spire.presentation.packages.sprgpba)(recoveredValue116)).spr_u201D_;
               int recoveredValue118 = ((com.spire.presentation.packages.sprwvn)(recoveredValue117)).size();
               if (recoveredValue113 >= recoveredValue118) {
                  recoveredValue130 = (com.spire.presentation.packages.spreoba)(recoveredValue110);
recoveredValue131 = (com.spire.presentation.packages.spreoba)(recoveredValue110);
                  break joinrecoveredValue105;
               } else {
                  com.spire.presentation.packages.sprgxba recoveredValue120 = ((com.spire.presentation.packages.sprebca)(arg0)).spr_u00B6_;
                  com.spire.presentation.packages.sprgpba recoveredValue121 = ((com.spire.presentation.packages.sprgxba)(recoveredValue120)).spr_u203C_;
                  com.spire.presentation.packages.sprwvn recoveredValue122 = ((com.spire.presentation.packages.sprgpba)(recoveredValue121)).spr_u201D_;
                  java.lang.Object recoveredValue123 = ((com.spire.presentation.packages.sprwvn)(recoveredValue122)).get((int)(recoveredValue112));
                  java.lang.Class recoveredValue124 = com.spire.presentation.packages.spreoba.class;
                  java.lang.Object recoveredValue125 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue123), (java.lang.Class)(recoveredValue124));
                  if (((java.lang.Object)(recoveredValue125)) != ((java.lang.Object)(recoveredValue110))) {
                     int recoveredValue126 = recoveredValue112 + (1);
                     int recoveredValue127 = (int)(recoveredValue126);
                     int recoveredValue128 = (int)(recoveredValue126);
                     recoveredValue112 = recoveredValue127;
                     recoveredValue113 = recoveredValue128;
                     continue looprecoveredValue114;
                  } else {
                     this.spr_u224B_ = recoveredValue112;
                     recoveredValue130 = (com.spire.presentation.packages.spreoba)(recoveredValue110);
recoveredValue131 = (com.spire.presentation.packages.spreoba)(recoveredValue110);
                     break joinrecoveredValue105;
                  }
               }
            }
         }
      }
      }
      com.spire.presentation.packages.spreoba recoveredValue143;
      joinrecoveredValue132: {
if (recoveredValue131 != null) {
         recoveredValue143 = (com.spire.presentation.packages.spreoba)(recoveredValue130);
         break joinrecoveredValue132;
      } else {
         int recoveredValue134 = ((com.spire.presentation.packages.sprebca)(arg0)).spr_u2536__u3027_((com.spire.presentation.charts.entity.ChartSeriesDataFormat)(this));
         this.spr_u224B_ = recoveredValue134;
         com.spire.presentation.packages.sprgxba recoveredValue135 = ((com.spire.presentation.packages.sprebca)(arg0)).spr_u00B6_;
         com.spire.presentation.packages.sprgpba recoveredValue136 = ((com.spire.presentation.packages.sprgxba)(recoveredValue135)).spr_u203C_;
         com.spire.presentation.packages.sprwvn recoveredValue137 = ((com.spire.presentation.packages.sprgpba)(recoveredValue136)).spr_u201D_;
         int recoveredValue138 = ((com.spire.presentation.charts.entity.ChartSeriesDataFormat)(this)).spr_u224B_;
         java.lang.Object recoveredValue139 = ((com.spire.presentation.packages.sprwvn)(recoveredValue137)).get((int)(recoveredValue138));
         com.spire.presentation.packages.spreoba recoveredValue140 = (com.spire.presentation.packages.spreoba)((java.lang.Object)(recoveredValue139));
         com.spire.presentation.packages.spreoba recoveredValue141 = recoveredValue140;
         recoveredValue143 = (com.spire.presentation.packages.spreoba)(recoveredValue141);
         break joinrecoveredValue132;
      }
      }
      boolean recoveredValue144 = ((com.spire.presentation.packages.spreoba)(recoveredValue143)).spr_u257F__u00B6_();
      this.spr_uFE34_ = recoveredValue144;
      boolean recoveredValue145 = ((com.spire.presentation.packages.spreoba)(recoveredValue143)).spr_u2031_;
      this.spr_u222B_ = recoveredValue145;
      com.spire.presentation.packages.sprkxba recoveredValue146 = ((com.spire.presentation.packages.spreoba)(recoveredValue143)).spr_u2582__u2520_();
      joinrecoveredValue147: {
if (recoveredValue146 == null) {
         
         break joinrecoveredValue147;
      } else {
         com.spire.presentation.packages.sprkxba recoveredValue149 = ((com.spire.presentation.packages.spreoba)(recoveredValue143)).spr_u2582__u2520_();
         com.spire.presentation.charts.ChartShapeType recoveredValue150 = ((com.spire.presentation.packages.sprkxba)(recoveredValue149)).spr_u2031_;
         this.spr_u21AE_ = recoveredValue150;
         
         break joinrecoveredValue147;
      }
      }
      com.spire.presentation.packages.sprnuba recoveredValue153 = new com.spire.presentation.packages.sprnuba((com.spire.presentation.charts.entity.ChartSeriesDataFormat)(this));
      this.spr_u00B6_ = recoveredValue153;
      com.spire.presentation.packages.sprnuba recoveredValue155 = new com.spire.presentation.packages.sprnuba((com.spire.presentation.charts.entity.ChartSeriesDataFormat)(this));
      this.spr_u2328_ = recoveredValue155;
      com.spire.presentation.charts.entity.ChartEffectFormat recoveredValue158 = new com.spire.presentation.charts.entity.ChartEffectFormat((com.spire.presentation.packages.sprhfr)(null), (com.spire.presentation.packages.sprebca)((((com.spire.presentation.charts.entity.ChartSeriesDataFormat)(this)).spr_u244A_)));
      this.spr_u21A0_ = recoveredValue158;
      if (arg1 == null) {
         com.spire.presentation.charts.entity.ChartEffectFormat recoveredValue161 = new com.spire.presentation.charts.entity.ChartEffectFormat((com.spire.presentation.packages.sprhfr)(null), (com.spire.presentation.packages.sprebca)((((com.spire.presentation.charts.entity.ChartSeriesDataFormat)(this)).spr_u244A_)));
         this.spr_u201C_ = recoveredValue161;
         return;
      } else {
         com.spire.presentation.packages.sprhtba recoveredValue162 = ((com.spire.presentation.packages.sprjtba)(arg1)).spr_u201C_;
         joinrecoveredValue163: {
   if (recoveredValue162 == null) {
            
            break joinrecoveredValue163;
         } else {
            com.spire.presentation.packages.sprhtba recoveredValue165 = ((com.spire.presentation.packages.sprjtba)(arg1)).spr_u201C_;
            com.spire.presentation.packages.sprhfr recoveredValue166 = ((com.spire.presentation.packages.sprhtba)(recoveredValue165)).spr_u203C_;
            if (recoveredValue166 == null) {
               
               break joinrecoveredValue163;
            } else {
               com.spire.presentation.packages.sprhtba recoveredValue168 = ((com.spire.presentation.packages.sprjtba)(arg1)).spr_u201C_;
               com.spire.presentation.packages.sprhfr recoveredValue169 = ((com.spire.presentation.packages.sprhtba)(recoveredValue168)).spr_u203C_;
               java.lang.String recoveredValue170 = ((com.spire.presentation.packages.sprhfr)(recoveredValue169)).spr_u201D__u253B_();
               this.spr_u2023_ = recoveredValue170;
               
               break joinrecoveredValue163;
            }
         }
         }
         com.spire.presentation.packages.sprhpba recoveredValue172 = ((com.spire.presentation.packages.sprjtba)(arg1)).spr_u2019_;
         joinrecoveredValue173: {
   if (recoveredValue172 == null) {
            com.spire.presentation.TriState recoveredValue174 = com.spire.presentation.TriState.NULL;
            this.spr_u2030_ = recoveredValue174;
            
            break joinrecoveredValue173;
         } else {
            com.spire.presentation.packages.sprhpba recoveredValue176 = ((com.spire.presentation.packages.sprjtba)(arg1)).spr_u2019_;
            boolean recoveredValue177 = ((com.spire.presentation.packages.sprhpba)(recoveredValue176)).spr_u2031_;
            com.spire.presentation.TriState recoveredValue183;
            joinrecoveredValue178: {
      if ((recoveredValue177 ? 1 : 0) == 0) {
               com.spire.presentation.TriState recoveredValue179 = com.spire.presentation.TriState.FALSE;
               recoveredValue183 = (com.spire.presentation.TriState)(recoveredValue179);
               break joinrecoveredValue178;
            } else {
               com.spire.presentation.TriState recoveredValue181 = com.spire.presentation.TriState.TRUE;
               recoveredValue183 = (com.spire.presentation.TriState)(recoveredValue181);
               break joinrecoveredValue178;
            }
            }
            this.spr_u2030_ = recoveredValue183;
            
            break joinrecoveredValue173;
         }
         }
         com.spire.presentation.packages.sprecz recoveredValue185 = ((com.spire.presentation.packages.sprjtba)(arg1)).spr_u00A9_;
         joinrecoveredValue186: {
   if (recoveredValue185 == null) {
            
            break joinrecoveredValue186;
         } else {
            com.spire.presentation.charts.entity.ChartEffectFormat recoveredValue191 = new com.spire.presentation.charts.entity.ChartEffectFormat((com.spire.presentation.packages.sprhfr)((((com.spire.presentation.packages.sprjtba)(arg1)).spr_u00A9_)), (com.spire.presentation.packages.sprebca)((((com.spire.presentation.charts.entity.ChartSeriesDataFormat)(this)).spr_u244A_)));
            this.spr_u21A0_ = recoveredValue191;
            
            break joinrecoveredValue186;
         }
         }
         com.spire.presentation.packages.sprdvba recoveredValue193 = ((com.spire.presentation.packages.sprjtba)(arg1)).spr_u253A__u3020_();
         joinrecoveredValue194: {
   if (recoveredValue193 == null) {
            
            break joinrecoveredValue194;
         } else {
            com.spire.presentation.packages.sprdvba recoveredValue196 = ((com.spire.presentation.packages.sprjtba)(arg1)).spr_u253A__u3020_();
            int recoveredValue197 = ((com.spire.presentation.packages.sprdvba)(recoveredValue196)).spr_u2031_;
            this.spr_uFE3C_ = recoveredValue197;
            
            break joinrecoveredValue194;
         }
         }
         com.spire.presentation.packages.sprqpba recoveredValue199 = ((com.spire.presentation.packages.sprjtba)(arg1)).spr_u232D__u3027_();
         joinrecoveredValue200: {
   if (recoveredValue199 == null) {
            
            break joinrecoveredValue200;
         } else {
            com.spire.presentation.packages.sprqpba recoveredValue202 = ((com.spire.presentation.packages.sprjtba)(arg1)).spr_u232D__u3027_();
            com.spire.presentation.charts.ChartMarkerType recoveredValue203 = ((com.spire.presentation.packages.sprqpba)(recoveredValue202)).spr_u201D_;
            this.spr_u2510_ = recoveredValue203;
            
            break joinrecoveredValue200;
         }
         }
         com.spire.presentation.packages.sprecz recoveredValue205 = ((com.spire.presentation.packages.sprjtba)(arg1)).spr_u2521__u3027_();
         joinrecoveredValue206: {
   if (recoveredValue205 == null) {
            com.spire.presentation.charts.entity.ChartEffectFormat recoveredValue209 = new com.spire.presentation.charts.entity.ChartEffectFormat((com.spire.presentation.packages.sprhfr)(null), (com.spire.presentation.packages.sprebca)((((com.spire.presentation.charts.entity.ChartSeriesDataFormat)(this)).spr_u244A_)));
            this.spr_u201C_ = recoveredValue209;
            
            break joinrecoveredValue206;
         } else {
            com.spire.presentation.charts.entity.ChartEffectFormat recoveredValue214 = new com.spire.presentation.charts.entity.ChartEffectFormat((com.spire.presentation.packages.sprhfr)((((com.spire.presentation.packages.sprjtba)(arg1)).spr_u2521__u3027_())), (com.spire.presentation.packages.sprebca)((((com.spire.presentation.charts.entity.ChartSeriesDataFormat)(this)).spr_u244A_)));
            this.spr_u201C_ = recoveredValue214;
            
            break joinrecoveredValue206;
         }
         }
         com.spire.presentation.packages.sprbgca recoveredValue216 = ((com.spire.presentation.packages.sprjtba)(arg1)).spr_u2022_;
         joinrecoveredValue217: {
   if (recoveredValue216 != null) {
            com.spire.presentation.collections.ChartDataLabelCollection recoveredValue220 = new com.spire.presentation.collections.ChartDataLabelCollection((com.spire.presentation.charts.entity.ChartSeriesDataFormat)(this), (com.spire.presentation.packages.sprbgca)((((com.spire.presentation.packages.sprjtba)(arg1)).spr_u2022_)));
            this.spr_u2021_ = recoveredValue220;
            
            break joinrecoveredValue217;
         } else {
            com.spire.presentation.collections.ChartDataLabelCollection recoveredValue223 = new com.spire.presentation.collections.ChartDataLabelCollection((com.spire.presentation.charts.entity.ChartSeriesDataFormat)(this));
            this.spr_u2021_ = recoveredValue223;
            
            break joinrecoveredValue217;
         }
         }
         boolean recoveredValue225 = ((java.lang.Object)(arg1) instanceof com.spire.presentation.packages.sprssba);
         joinrecoveredValue226: {
   if ((recoveredValue225 ? 1 : 0) != 0) {
            
            break joinrecoveredValue226;
         } else {
            com.spire.presentation.packages.sprwvn recoveredValue228 = ((com.spire.presentation.packages.sprjtba)(arg1)).spr_u2031_;
            java.util.Iterator recoveredValue229 = ((java.lang.Iterable)(recoveredValue228)).iterator();
            java.util.Iterator recoveredValue230 = recoveredValue229;
            java.util.Iterator recoveredValue231 = (java.util.Iterator)(recoveredValue229);
            looprecoveredValue232: while (true) {
               boolean recoveredValue233 = ((java.util.Iterator)(recoveredValue231)).hasNext();
               if ((recoveredValue233 ? 1 : 0) == 0) {
                  
                  break joinrecoveredValue226;
               } else {
                  java.lang.Object recoveredValue235 = ((java.util.Iterator)(recoveredValue230)).next();
                  com.spire.presentation.packages.sprwfca recoveredValue236 = (com.spire.presentation.packages.sprwfca)((java.lang.Object)(recoveredValue235));
                  com.spire.presentation.packages.sprwfca recoveredValue237 = recoveredValue236;
                  com.spire.presentation.collections.ChartDataPointCollection recoveredValue238 = ((com.spire.presentation.charts.entity.ChartSeriesDataFormat)(this)).spr_uFEFF__u2014_;
                  com.spire.presentation.charts.entity.ChartDataPoint recoveredValue240 = new com.spire.presentation.charts.entity.ChartDataPoint((com.spire.presentation.charts.entity.ChartSeriesDataFormat)(this), (com.spire.presentation.packages.sprwfca)(recoveredValue237));
                  int recoveredValue241 = ((com.spire.presentation.collections.ChartDataPointCollection)(recoveredValue238)).add((com.spire.presentation.charts.entity.ChartDataPoint)(recoveredValue240));
                  java.util.Iterator recoveredValue242 = (java.util.Iterator)(recoveredValue230);
                  recoveredValue231 = recoveredValue242;
                  continue looprecoveredValue232;
               }
            }
         }
         }
         boolean recoveredValue243 = ((java.lang.Object)(arg1) instanceof com.spire.presentation.packages.sprpuba);
         joinrecoveredValue244: {
   if ((recoveredValue243 ? 1 : 0) == 0) {
            
            break joinrecoveredValue244;
         } else {
            com.spire.presentation.packages.sprpuba recoveredValue246 = (com.spire.presentation.packages.sprpuba)((java.lang.Object)(arg1));
            com.spire.presentation.packages.sprpuba recoveredValue247 = recoveredValue246;
            com.spire.presentation.packages.sprwvn recoveredValue248 = ((com.spire.presentation.packages.sprpuba)(recoveredValue246)).spr_u2026_;
            int recoveredValue249 = ((com.spire.presentation.packages.sprwvn)(recoveredValue248)).size();
            if (recoveredValue249 <= 0) {
               
               break joinrecoveredValue244;
            } else {
               com.spire.presentation.packages.sprwvn recoveredValue251 = ((com.spire.presentation.packages.sprpuba)(recoveredValue247)).spr_u2026_;
               java.lang.Object recoveredValue252 = ((com.spire.presentation.packages.sprwvn)(recoveredValue251)).get((int)(0));
               com.spire.presentation.packages.spregca recoveredValue253 = (com.spire.presentation.packages.spregca)((java.lang.Object)(recoveredValue252));
               com.spire.presentation.packages.spregca recoveredValue254 = recoveredValue253;
               joinrecoveredValue255: {
         if (recoveredValue253 == null) {
                  
                  break joinrecoveredValue255;
               } else {
                  com.spire.presentation.packages.sprwyba recoveredValue257 = ((com.spire.presentation.packages.spregca)(recoveredValue254)).spr_u2021_;
                  if (recoveredValue257 == null) {
                     this.spr_u2326_ = recoveredValue254;
                     com.spire.presentation.packages.spregca recoveredValue258 = ((com.spire.presentation.charts.entity.ChartSeriesDataFormat)(this)).spr_u2326_;
                     ((com.spire.presentation.packages.spregca)(recoveredValue258)).spr_u2026__u2018_((boolean)(((1 & 1) != 0)));
                     
                     break joinrecoveredValue255;
                  } else {
                     com.spire.presentation.packages.sprwyba recoveredValue260 = ((com.spire.presentation.packages.spregca)(recoveredValue254)).spr_u2021_;
                     int recoveredValue261 = ((com.spire.presentation.packages.sprwyba)(recoveredValue260)).spr_u203C_;
                     com.spire.presentation.packages.sprfbca recoveredValue262 = com.spire.presentation.packages.sprfbca.spr_u2026_;
                     int recoveredValue263 = ((com.spire.presentation.packages.sprfbca)(recoveredValue262)).spr_u2540_();
                     joinrecoveredValue264: {
               if (recoveredValue261 != recoveredValue263) {
                        
                        break joinrecoveredValue264;
                     } else {
                        this.spr_u2019_ = recoveredValue254;
                        
                        break joinrecoveredValue264;
                     }
                     }
                     com.spire.presentation.packages.sprwyba recoveredValue267 = ((com.spire.presentation.packages.spregca)(recoveredValue254)).spr_u2021_;
                     int recoveredValue268 = ((com.spire.presentation.packages.sprwyba)(recoveredValue267)).spr_u203C_;
                     com.spire.presentation.packages.sprfbca recoveredValue269 = com.spire.presentation.packages.sprfbca.spr_u201D_;
                     int recoveredValue270 = ((com.spire.presentation.packages.sprfbca)(recoveredValue269)).spr_u2540_();
                     if (recoveredValue268 != recoveredValue270) {
                        
                        break joinrecoveredValue255;
                     } else {
                        this.spr_u2326_ = recoveredValue254;
                        
                        break joinrecoveredValue255;
                     }
                  }
               }
               }
               com.spire.presentation.packages.sprwvn recoveredValue273 = ((com.spire.presentation.packages.sprpuba)(recoveredValue247)).spr_u2026_;
               int recoveredValue274 = ((com.spire.presentation.packages.sprwvn)(recoveredValue273)).size();
               if (recoveredValue274 <= 1) {
                  
                  break joinrecoveredValue244;
               } else {
                  com.spire.presentation.packages.sprwvn recoveredValue276 = ((com.spire.presentation.packages.sprpuba)(recoveredValue247)).spr_u2026_;
                  java.lang.Object recoveredValue277 = ((com.spire.presentation.packages.sprwvn)(recoveredValue276)).get((int)(1));
                  com.spire.presentation.packages.spregca recoveredValue278 = (com.spire.presentation.packages.spregca)((java.lang.Object)(recoveredValue277));
                  com.spire.presentation.packages.spregca recoveredValue279 = recoveredValue278;
                  if (recoveredValue278 == null) {
                     
                     break joinrecoveredValue244;
                  } else {
                     com.spire.presentation.packages.sprwyba recoveredValue281 = ((com.spire.presentation.packages.spregca)(recoveredValue279)).spr_u2021_;
                     if (recoveredValue281 == null) {
                        this.spr_u2326_ = recoveredValue279;
                        com.spire.presentation.packages.spregca recoveredValue282 = ((com.spire.presentation.charts.entity.ChartSeriesDataFormat)(this)).spr_u2326_;
                        ((com.spire.presentation.packages.spregca)(recoveredValue282)).spr_u2026__u2018_((boolean)(((1 & 1) != 0)));
                        
                        break joinrecoveredValue244;
                     } else {
                        com.spire.presentation.packages.sprwyba recoveredValue284 = ((com.spire.presentation.packages.spregca)(recoveredValue279)).spr_u2021_;
                        int recoveredValue285 = ((com.spire.presentation.packages.sprwyba)(recoveredValue284)).spr_u203C_;
                        com.spire.presentation.packages.sprfbca recoveredValue286 = com.spire.presentation.packages.sprfbca.spr_u2026_;
                        int recoveredValue287 = ((com.spire.presentation.packages.sprfbca)(recoveredValue286)).spr_u2540_();
                        joinrecoveredValue288: {
                  if (recoveredValue285 != recoveredValue287) {
                           
                           break joinrecoveredValue288;
                        } else {
                           this.spr_u2019_ = recoveredValue279;
                           
                           break joinrecoveredValue288;
                        }
                        }
                        com.spire.presentation.packages.sprwyba recoveredValue291 = ((com.spire.presentation.packages.spregca)(recoveredValue279)).spr_u2021_;
                        int recoveredValue292 = ((com.spire.presentation.packages.sprwyba)(recoveredValue291)).spr_u203C_;
                        com.spire.presentation.packages.sprfbca recoveredValue293 = com.spire.presentation.packages.sprfbca.spr_u201D_;
                        int recoveredValue294 = ((com.spire.presentation.packages.sprfbca)(recoveredValue293)).spr_u2540_();
                        if (recoveredValue292 != recoveredValue294) {
                           
                           break joinrecoveredValue244;
                        } else {
                           this.spr_u2326_ = recoveredValue279;
                           
                           break joinrecoveredValue244;
                        }
                     }
                  }
               }
            }
         }
         }
         boolean recoveredValue297 = ((java.lang.Object)(arg1) instanceof com.spire.presentation.packages.sprepba);
         joinrecoveredValue298: {
   if ((recoveredValue297 ? 1 : 0) == 0) {
            
            break joinrecoveredValue298;
         } else {
            com.spire.presentation.packages.sprepba recoveredValue300 = (com.spire.presentation.packages.sprepba)((java.lang.Object)(arg1));
            com.spire.presentation.packages.sprepba recoveredValue301 = recoveredValue300;
            com.spire.presentation.packages.sprwvn recoveredValue302 = ((com.spire.presentation.packages.sprepba)(recoveredValue300)).spr_u2026_;
            int recoveredValue303 = ((com.spire.presentation.packages.sprwvn)(recoveredValue302)).size();
            if (recoveredValue303 <= 0) {
               
               break joinrecoveredValue298;
            } else {
               com.spire.presentation.packages.sprwvn recoveredValue305 = ((com.spire.presentation.packages.sprepba)(recoveredValue301)).spr_u2026_;
               java.lang.Object recoveredValue306 = ((com.spire.presentation.packages.sprwvn)(recoveredValue305)).get((int)(0));
               com.spire.presentation.packages.spregca recoveredValue307 = (com.spire.presentation.packages.spregca)((java.lang.Object)(recoveredValue306));
               com.spire.presentation.packages.spregca recoveredValue308 = recoveredValue307;
               joinrecoveredValue309: {
         if (recoveredValue307 == null) {
                  
                  break joinrecoveredValue309;
               } else {
                  com.spire.presentation.packages.sprwyba recoveredValue311 = ((com.spire.presentation.packages.spregca)(recoveredValue308)).spr_u2021_;
                  if (recoveredValue311 == null) {
                     this.spr_u2326_ = recoveredValue308;
                     com.spire.presentation.packages.spregca recoveredValue312 = ((com.spire.presentation.charts.entity.ChartSeriesDataFormat)(this)).spr_u2326_;
                     ((com.spire.presentation.packages.spregca)(recoveredValue312)).spr_u2026__u2018_((boolean)(((1 & 1) != 0)));
                     
                     break joinrecoveredValue309;
                  } else {
                     com.spire.presentation.packages.sprwyba recoveredValue314 = ((com.spire.presentation.packages.spregca)(recoveredValue308)).spr_u2021_;
                     int recoveredValue315 = ((com.spire.presentation.packages.sprwyba)(recoveredValue314)).spr_u203C_;
                     com.spire.presentation.packages.sprfbca recoveredValue316 = com.spire.presentation.packages.sprfbca.spr_u2026_;
                     int recoveredValue317 = ((com.spire.presentation.packages.sprfbca)(recoveredValue316)).spr_u2540_();
                     joinrecoveredValue318: {
               if (recoveredValue315 != recoveredValue317) {
                        
                        break joinrecoveredValue318;
                     } else {
                        this.spr_u2019_ = recoveredValue308;
                        
                        break joinrecoveredValue318;
                     }
                     }
                     com.spire.presentation.packages.sprwyba recoveredValue321 = ((com.spire.presentation.packages.spregca)(recoveredValue308)).spr_u2021_;
                     int recoveredValue322 = ((com.spire.presentation.packages.sprwyba)(recoveredValue321)).spr_u203C_;
                     com.spire.presentation.packages.sprfbca recoveredValue323 = com.spire.presentation.packages.sprfbca.spr_u201D_;
                     int recoveredValue324 = ((com.spire.presentation.packages.sprfbca)(recoveredValue323)).spr_u2540_();
                     if (recoveredValue322 != recoveredValue324) {
                        
                        break joinrecoveredValue309;
                     } else {
                        this.spr_u2326_ = recoveredValue308;
                        
                        break joinrecoveredValue309;
                     }
                  }
               }
               }
               com.spire.presentation.packages.sprwvn recoveredValue327 = ((com.spire.presentation.packages.sprepba)(recoveredValue301)).spr_u2026_;
               int recoveredValue328 = ((com.spire.presentation.packages.sprwvn)(recoveredValue327)).size();
               if (recoveredValue328 <= 1) {
                  
                  break joinrecoveredValue298;
               } else {
                  com.spire.presentation.packages.sprwvn recoveredValue330 = ((com.spire.presentation.packages.sprepba)(recoveredValue301)).spr_u2026_;
                  java.lang.Object recoveredValue331 = ((com.spire.presentation.packages.sprwvn)(recoveredValue330)).get((int)(1));
                  com.spire.presentation.packages.spregca recoveredValue332 = (com.spire.presentation.packages.spregca)((java.lang.Object)(recoveredValue331));
                  com.spire.presentation.packages.spregca recoveredValue333 = recoveredValue332;
                  if (recoveredValue332 == null) {
                     
                     break joinrecoveredValue298;
                  } else {
                     com.spire.presentation.packages.sprwyba recoveredValue335 = ((com.spire.presentation.packages.spregca)(recoveredValue333)).spr_u2021_;
                     if (recoveredValue335 == null) {
                        this.spr_u2326_ = recoveredValue333;
                        com.spire.presentation.packages.spregca recoveredValue336 = ((com.spire.presentation.charts.entity.ChartSeriesDataFormat)(this)).spr_u2326_;
                        ((com.spire.presentation.packages.spregca)(recoveredValue336)).spr_u2026__u2018_((boolean)(((1 & 1) != 0)));
                        
                        break joinrecoveredValue298;
                     } else {
                        com.spire.presentation.packages.sprwyba recoveredValue338 = ((com.spire.presentation.packages.spregca)(recoveredValue333)).spr_u2021_;
                        int recoveredValue339 = ((com.spire.presentation.packages.sprwyba)(recoveredValue338)).spr_u203C_;
                        com.spire.presentation.packages.sprfbca recoveredValue340 = com.spire.presentation.packages.sprfbca.spr_u2026_;
                        int recoveredValue341 = ((com.spire.presentation.packages.sprfbca)(recoveredValue340)).spr_u2540_();
                        joinrecoveredValue342: {
                  if (recoveredValue339 != recoveredValue341) {
                           
                           break joinrecoveredValue342;
                        } else {
                           this.spr_u2019_ = recoveredValue333;
                           
                           break joinrecoveredValue342;
                        }
                        }
                        com.spire.presentation.packages.sprwyba recoveredValue345 = ((com.spire.presentation.packages.spregca)(recoveredValue333)).spr_u2021_;
                        int recoveredValue346 = ((com.spire.presentation.packages.sprwyba)(recoveredValue345)).spr_u203C_;
                        com.spire.presentation.packages.sprfbca recoveredValue347 = com.spire.presentation.packages.sprfbca.spr_u201D_;
                        int recoveredValue348 = ((com.spire.presentation.packages.sprfbca)(recoveredValue347)).spr_u2540_();
                        if (recoveredValue346 != recoveredValue348) {
                           
                           break joinrecoveredValue298;
                        } else {
                           this.spr_u2326_ = recoveredValue333;
                           
                           break joinrecoveredValue298;
                        }
                     }
                  }
               }
            }
         }
         }
         boolean recoveredValue351 = ((java.lang.Object)(arg1) instanceof com.spire.presentation.packages.sprdaca);
         joinrecoveredValue352: {
   if ((recoveredValue351 ? 1 : 0) == 0) {
            
            break joinrecoveredValue352;
         } else {
            com.spire.presentation.packages.sprdaca recoveredValue354 = (com.spire.presentation.packages.sprdaca)((java.lang.Object)(arg1));
            com.spire.presentation.packages.sprdaca recoveredValue355 = recoveredValue354;
            com.spire.presentation.packages.sprwvn recoveredValue356 = ((com.spire.presentation.packages.sprdaca)(recoveredValue354)).spr_u2026_;
            int recoveredValue357 = ((com.spire.presentation.packages.sprwvn)(recoveredValue356)).size();
            if (recoveredValue357 <= 0) {
               
               break joinrecoveredValue352;
            } else {
               com.spire.presentation.packages.sprwvn recoveredValue359 = ((com.spire.presentation.packages.sprdaca)(recoveredValue355)).spr_u2026_;
               java.lang.Object recoveredValue360 = ((com.spire.presentation.packages.sprwvn)(recoveredValue359)).get((int)(0));
               com.spire.presentation.packages.spregca recoveredValue361 = (com.spire.presentation.packages.spregca)((java.lang.Object)(recoveredValue360));
               com.spire.presentation.packages.spregca recoveredValue362 = recoveredValue361;
               joinrecoveredValue363: {
         if (recoveredValue361 == null) {
                  
                  break joinrecoveredValue363;
               } else {
                  com.spire.presentation.packages.sprwyba recoveredValue365 = ((com.spire.presentation.packages.spregca)(recoveredValue362)).spr_u2021_;
                  if (recoveredValue365 == null) {
                     this.spr_u2326_ = recoveredValue362;
                     com.spire.presentation.packages.spregca recoveredValue366 = ((com.spire.presentation.charts.entity.ChartSeriesDataFormat)(this)).spr_u2326_;
                     ((com.spire.presentation.packages.spregca)(recoveredValue366)).spr_u2026__u2018_((boolean)(((1 & 1) != 0)));
                     
                     break joinrecoveredValue363;
                  } else {
                     com.spire.presentation.packages.sprwyba recoveredValue368 = ((com.spire.presentation.packages.spregca)(recoveredValue362)).spr_u2021_;
                     int recoveredValue369 = ((com.spire.presentation.packages.sprwyba)(recoveredValue368)).spr_u203C_;
                     com.spire.presentation.packages.sprfbca recoveredValue370 = com.spire.presentation.packages.sprfbca.spr_u2026_;
                     int recoveredValue371 = ((com.spire.presentation.packages.sprfbca)(recoveredValue370)).spr_u2540_();
                     joinrecoveredValue372: {
               if (recoveredValue369 != recoveredValue371) {
                        
                        break joinrecoveredValue372;
                     } else {
                        this.spr_u2019_ = recoveredValue362;
                        
                        break joinrecoveredValue372;
                     }
                     }
                     com.spire.presentation.packages.sprwyba recoveredValue375 = ((com.spire.presentation.packages.spregca)(recoveredValue362)).spr_u2021_;
                     int recoveredValue376 = ((com.spire.presentation.packages.sprwyba)(recoveredValue375)).spr_u203C_;
                     com.spire.presentation.packages.sprfbca recoveredValue377 = com.spire.presentation.packages.sprfbca.spr_u201D_;
                     int recoveredValue378 = ((com.spire.presentation.packages.sprfbca)(recoveredValue377)).spr_u2540_();
                     if (recoveredValue376 != recoveredValue378) {
                        
                        break joinrecoveredValue363;
                     } else {
                        this.spr_u2326_ = recoveredValue362;
                        
                        break joinrecoveredValue363;
                     }
                  }
               }
               }
               com.spire.presentation.packages.sprwvn recoveredValue381 = ((com.spire.presentation.packages.sprdaca)(recoveredValue355)).spr_u2026_;
               int recoveredValue382 = ((com.spire.presentation.packages.sprwvn)(recoveredValue381)).size();
               if (recoveredValue382 <= 1) {
                  
                  break joinrecoveredValue352;
               } else {
                  com.spire.presentation.packages.sprwvn recoveredValue384 = ((com.spire.presentation.packages.sprdaca)(recoveredValue355)).spr_u2026_;
                  java.lang.Object recoveredValue385 = ((com.spire.presentation.packages.sprwvn)(recoveredValue384)).get((int)(1));
                  com.spire.presentation.packages.spregca recoveredValue386 = (com.spire.presentation.packages.spregca)((java.lang.Object)(recoveredValue385));
                  com.spire.presentation.packages.spregca recoveredValue387 = recoveredValue386;
                  if (recoveredValue386 == null) {
                     
                     break joinrecoveredValue352;
                  } else {
                     com.spire.presentation.packages.sprwyba recoveredValue389 = ((com.spire.presentation.packages.spregca)(recoveredValue387)).spr_u2021_;
                     if (recoveredValue389 == null) {
                        this.spr_u2326_ = recoveredValue387;
                        com.spire.presentation.packages.spregca recoveredValue390 = ((com.spire.presentation.charts.entity.ChartSeriesDataFormat)(this)).spr_u2326_;
                        ((com.spire.presentation.packages.spregca)(recoveredValue390)).spr_u2026__u2018_((boolean)(((1 & 1) != 0)));
                        
                        break joinrecoveredValue352;
                     } else {
                        com.spire.presentation.packages.sprwyba recoveredValue392 = ((com.spire.presentation.packages.spregca)(recoveredValue387)).spr_u2021_;
                        int recoveredValue393 = ((com.spire.presentation.packages.sprwyba)(recoveredValue392)).spr_u203C_;
                        com.spire.presentation.packages.sprfbca recoveredValue394 = com.spire.presentation.packages.sprfbca.spr_u2026_;
                        int recoveredValue395 = ((com.spire.presentation.packages.sprfbca)(recoveredValue394)).spr_u2540_();
                        joinrecoveredValue396: {
                  if (recoveredValue393 != recoveredValue395) {
                           
                           break joinrecoveredValue396;
                        } else {
                           this.spr_u2019_ = recoveredValue387;
                           
                           break joinrecoveredValue396;
                        }
                        }
                        com.spire.presentation.packages.sprwyba recoveredValue399 = ((com.spire.presentation.packages.spregca)(recoveredValue387)).spr_u2021_;
                        int recoveredValue400 = ((com.spire.presentation.packages.sprwyba)(recoveredValue399)).spr_u203C_;
                        com.spire.presentation.packages.sprfbca recoveredValue401 = com.spire.presentation.packages.sprfbca.spr_u201D_;
                        int recoveredValue402 = ((com.spire.presentation.packages.sprfbca)(recoveredValue401)).spr_u2540_();
                        if (recoveredValue400 != recoveredValue402) {
                           
                           break joinrecoveredValue352;
                        } else {
                           this.spr_u2326_ = recoveredValue387;
                           
                           break joinrecoveredValue352;
                        }
                     }
                  }
               }
            }
         }
         }
         boolean recoveredValue405 = ((java.lang.Object)(arg1) instanceof com.spire.presentation.packages.sprldca);
         joinrecoveredValue406: {
   if ((recoveredValue405 ? 1 : 0) == 0) {
            
            break joinrecoveredValue406;
         } else {
            com.spire.presentation.packages.sprldca recoveredValue408 = (com.spire.presentation.packages.sprldca)((java.lang.Object)(arg1));
            com.spire.presentation.packages.sprldca recoveredValue409 = recoveredValue408;
            com.spire.presentation.packages.sprwvn recoveredValue410 = ((com.spire.presentation.packages.sprldca)(recoveredValue408)).spr_u00B6_;
            int recoveredValue411 = ((com.spire.presentation.packages.sprwvn)(recoveredValue410)).size();
            joinrecoveredValue412: {
      if (recoveredValue411 <= 0) {
               
               break joinrecoveredValue412;
            } else {
               com.spire.presentation.packages.sprwvn recoveredValue414 = ((com.spire.presentation.packages.sprldca)(recoveredValue409)).spr_u00B6_;
               java.lang.Object recoveredValue415 = ((com.spire.presentation.packages.sprwvn)(recoveredValue414)).get((int)(0));
               com.spire.presentation.packages.spregca recoveredValue416 = (com.spire.presentation.packages.spregca)((java.lang.Object)(recoveredValue415));
               com.spire.presentation.packages.spregca recoveredValue417 = recoveredValue416;
               joinrecoveredValue418: {
         if (recoveredValue416 == null) {
                  
                  break joinrecoveredValue418;
               } else {
                  com.spire.presentation.packages.sprwyba recoveredValue420 = ((com.spire.presentation.packages.spregca)(recoveredValue417)).spr_u2021_;
                  if (recoveredValue420 == null) {
                     this.spr_u2326_ = recoveredValue417;
                     com.spire.presentation.packages.spregca recoveredValue421 = ((com.spire.presentation.charts.entity.ChartSeriesDataFormat)(this)).spr_u2326_;
                     ((com.spire.presentation.packages.spregca)(recoveredValue421)).spr_u2026__u2018_((boolean)(((1 & 1) != 0)));
                     
                     break joinrecoveredValue418;
                  } else {
                     com.spire.presentation.packages.sprwyba recoveredValue423 = ((com.spire.presentation.packages.spregca)(recoveredValue417)).spr_u2021_;
                     int recoveredValue424 = ((com.spire.presentation.packages.sprwyba)(recoveredValue423)).spr_u203C_;
                     com.spire.presentation.packages.sprfbca recoveredValue425 = com.spire.presentation.packages.sprfbca.spr_u2026_;
                     int recoveredValue426 = ((com.spire.presentation.packages.sprfbca)(recoveredValue425)).spr_u2540_();
                     joinrecoveredValue427: {
               if (recoveredValue424 != recoveredValue426) {
                        
                        break joinrecoveredValue427;
                     } else {
                        this.spr_u2019_ = recoveredValue417;
                        
                        break joinrecoveredValue427;
                     }
                     }
                     com.spire.presentation.packages.sprwyba recoveredValue430 = ((com.spire.presentation.packages.spregca)(recoveredValue417)).spr_u2021_;
                     int recoveredValue431 = ((com.spire.presentation.packages.sprwyba)(recoveredValue430)).spr_u203C_;
                     com.spire.presentation.packages.sprfbca recoveredValue432 = com.spire.presentation.packages.sprfbca.spr_u201D_;
                     int recoveredValue433 = ((com.spire.presentation.packages.sprfbca)(recoveredValue432)).spr_u2540_();
                     if (recoveredValue431 != recoveredValue433) {
                        
                        break joinrecoveredValue418;
                     } else {
                        this.spr_u2326_ = recoveredValue417;
                        
                        break joinrecoveredValue418;
                     }
                  }
               }
               }
               com.spire.presentation.packages.sprwvn recoveredValue436 = ((com.spire.presentation.packages.sprldca)(recoveredValue409)).spr_u00B6_;
               int recoveredValue437 = ((com.spire.presentation.packages.sprwvn)(recoveredValue436)).size();
               if (recoveredValue437 <= 1) {
                  
                  break joinrecoveredValue412;
               } else {
                  com.spire.presentation.packages.sprwvn recoveredValue439 = ((com.spire.presentation.packages.sprldca)(recoveredValue409)).spr_u00B6_;
                  java.lang.Object recoveredValue440 = ((com.spire.presentation.packages.sprwvn)(recoveredValue439)).get((int)(1));
                  com.spire.presentation.packages.spregca recoveredValue441 = (com.spire.presentation.packages.spregca)((java.lang.Object)(recoveredValue440));
                  com.spire.presentation.packages.spregca recoveredValue442 = recoveredValue441;
                  if (recoveredValue441 == null) {
                     
                     break joinrecoveredValue412;
                  } else {
                     com.spire.presentation.packages.sprwyba recoveredValue444 = ((com.spire.presentation.packages.spregca)(recoveredValue442)).spr_u2021_;
                     if (recoveredValue444 == null) {
                        this.spr_u2326_ = recoveredValue442;
                        com.spire.presentation.packages.spregca recoveredValue445 = ((com.spire.presentation.charts.entity.ChartSeriesDataFormat)(this)).spr_u2326_;
                        ((com.spire.presentation.packages.spregca)(recoveredValue445)).spr_u2026__u2018_((boolean)(((1 & 1) != 0)));
                        
                        break joinrecoveredValue412;
                     } else {
                        com.spire.presentation.packages.sprwyba recoveredValue447 = ((com.spire.presentation.packages.spregca)(recoveredValue442)).spr_u2021_;
                        int recoveredValue448 = ((com.spire.presentation.packages.sprwyba)(recoveredValue447)).spr_u203C_;
                        com.spire.presentation.packages.sprfbca recoveredValue449 = com.spire.presentation.packages.sprfbca.spr_u2026_;
                        int recoveredValue450 = ((com.spire.presentation.packages.sprfbca)(recoveredValue449)).spr_u2540_();
                        joinrecoveredValue451: {
                  if (recoveredValue448 != recoveredValue450) {
                           
                           break joinrecoveredValue451;
                        } else {
                           this.spr_u2019_ = recoveredValue442;
                           
                           break joinrecoveredValue451;
                        }
                        }
                        com.spire.presentation.packages.sprwyba recoveredValue454 = ((com.spire.presentation.packages.spregca)(recoveredValue442)).spr_u2021_;
                        int recoveredValue455 = ((com.spire.presentation.packages.sprwyba)(recoveredValue454)).spr_u203C_;
                        com.spire.presentation.packages.sprfbca recoveredValue456 = com.spire.presentation.packages.sprfbca.spr_u201D_;
                        int recoveredValue457 = ((com.spire.presentation.packages.sprfbca)(recoveredValue456)).spr_u2540_();
                        if (recoveredValue455 != recoveredValue457) {
                           
                           break joinrecoveredValue412;
                        } else {
                           this.spr_u2326_ = recoveredValue442;
                           
                           break joinrecoveredValue412;
                        }
                     }
                  }
               }
            }
            }
            com.spire.presentation.packages.sprkzba recoveredValue460 = ((com.spire.presentation.packages.sprldca)(recoveredValue409)).spr_u2018_;
            if (recoveredValue460 == null) {
               
               break joinrecoveredValue406;
            } else {
               com.spire.presentation.packages.sprkzba recoveredValue462 = ((com.spire.presentation.packages.sprldca)(recoveredValue409)).spr_u2018_;
               boolean recoveredValue463 = ((com.spire.presentation.packages.sprkzba)(recoveredValue462)).spr_u201D_;
               if ((recoveredValue463 ? 1 : 0) == 0) {
                  
                  break joinrecoveredValue406;
               } else {
                  com.spire.presentation.drawing.FillFormat recoveredValue465 = ((com.spire.presentation.packages.sprldca)(recoveredValue409)).spr_u2507__u2109_();
                  com.spire.presentation.drawing.FillFormat recoveredValue466 = recoveredValue465;
                  if (recoveredValue465 == null) {
                     
                     break joinrecoveredValue406;
                  } else {
                     this.spr_u2511_ = recoveredValue466;
                     
                     break joinrecoveredValue406;
                  }
               }
            }
         }
         }
         boolean recoveredValue469 = ((java.lang.Object)(arg1) instanceof com.spire.presentation.packages.sprbwba);
         joinrecoveredValue470: {
   if ((recoveredValue469 ? 1 : 0) == 0) {
            
            break joinrecoveredValue470;
         } else {
            com.spire.presentation.packages.sprbwba recoveredValue472 = (com.spire.presentation.packages.sprbwba)((java.lang.Object)(arg1));
            com.spire.presentation.packages.sprbwba recoveredValue473 = recoveredValue472;
            com.spire.presentation.packages.spregca recoveredValue474 = ((com.spire.presentation.packages.sprbwba)(recoveredValue472)).spr_u201D_;
            com.spire.presentation.packages.spregca recoveredValue475 = recoveredValue474;
            if (recoveredValue474 == null) {
               
               break joinrecoveredValue470;
            } else {
               this.spr_u2326_ = recoveredValue475;
               
               break joinrecoveredValue470;
            }
         }
         }
         com.spire.presentation.packages.sprevba recoveredValue478 = ((com.spire.presentation.packages.sprjtba)(arg1)).spr_u06E9__u3027_();
         joinrecoveredValue479: {
   if (recoveredValue478 == null) {
            
            break joinrecoveredValue479;
         } else {
            this.spr_u2122_ = ((1 & 1) != 0);
            com.spire.presentation.packages.sprevba recoveredValue481 = ((com.spire.presentation.packages.sprjtba)(arg1)).spr_u06E9__u3027_();
            com.spire.presentation.packages.sprgrba recoveredValue482 = ((com.spire.presentation.packages.sprevba)(recoveredValue481)).spr_u2526__u00B6_();
            joinrecoveredValue483: {
      if (recoveredValue482 == null) {
               
               break joinrecoveredValue483;
            } else {
               com.spire.presentation.packages.sprnuba recoveredValue488 = new com.spire.presentation.packages.sprnuba((com.spire.presentation.charts.entity.ChartSeriesDataFormat)(this), (com.spire.presentation.packages.sprgrba)((((com.spire.presentation.packages.sprevba)((((com.spire.presentation.packages.sprjtba)(arg1)).spr_u06E9__u3027_()))).spr_u2526__u00B6_())));
               this.spr_u00B6_ = recoveredValue488;
               
               break joinrecoveredValue483;
            }
            }
            com.spire.presentation.packages.sprevba recoveredValue490 = ((com.spire.presentation.packages.sprjtba)(arg1)).spr_u06E9__u3027_();
            com.spire.presentation.packages.sprlxba recoveredValue491 = ((com.spire.presentation.packages.sprevba)(recoveredValue490)).spr_u2527__u00B6_();
            if (recoveredValue491 == null) {
               
               break joinrecoveredValue479;
            } else {
               com.spire.presentation.packages.sprnuba recoveredValue496 = new com.spire.presentation.packages.sprnuba((com.spire.presentation.charts.entity.ChartSeriesDataFormat)(this), (com.spire.presentation.packages.sprlxba)((((com.spire.presentation.packages.sprevba)((((com.spire.presentation.packages.sprjtba)(arg1)).spr_u06E9__u3027_()))).spr_u2527__u00B6_())));
               this.spr_u2328_ = recoveredValue496;
               
               break joinrecoveredValue479;
            }
         }
         }
         com.spire.presentation.packages.sprwvn recoveredValue498 = ((com.spire.presentation.packages.sprjtba)(arg1)).spr_u2524__u3027_();
         joinrecoveredValue499: {
   if (recoveredValue498 == null) {
            
            break joinrecoveredValue499;
         } else {
            com.spire.presentation.packages.sprwvn recoveredValue501 = ((com.spire.presentation.packages.sprjtba)(arg1)).spr_u2524__u3027_();
            this.spr_u00AC_ = recoveredValue501;
            
            break joinrecoveredValue499;
         }
         }
         boolean recoveredValue503 = ((java.lang.Object)(arg1) instanceof com.spire.presentation.packages.sprldca);
         joinrecoveredValue504: {
   if ((recoveredValue503 ? 1 : 0) == 0) {
            
            break joinrecoveredValue504;
         } else {
            com.spire.presentation.packages.sprldca recoveredValue506 = (com.spire.presentation.packages.sprldca)((java.lang.Object)(arg1));
            com.spire.presentation.packages.sprldca recoveredValue507 = recoveredValue506;
            com.spire.presentation.packages.sprkxba recoveredValue508 = ((com.spire.presentation.packages.sprldca)(recoveredValue506)).spr_u203C_;
            if (recoveredValue508 == null) {
               
               break joinrecoveredValue504;
            } else {
               com.spire.presentation.packages.sprkxba recoveredValue510 = ((com.spire.presentation.packages.sprldca)(recoveredValue507)).spr_u203C_;
               com.spire.presentation.charts.ChartShapeType recoveredValue511 = ((com.spire.presentation.packages.sprkxba)(recoveredValue510)).spr_u2031_;
               this.spr_u21AE_ = recoveredValue511;
               
               break joinrecoveredValue504;
            }
         }
         }
         boolean recoveredValue513 = ((com.spire.presentation.packages.sprjtba)(arg1)).spr_u2522__u2026_();
         this.spr_u222C_ = recoveredValue513;
         return;
      }
   }


   public boolean hasSeriesLines() {
      return this.spr_u2018_;
   }

   public void setYValues(CellRanges cellranges) {
      this.spr_u00A7_ = cellranges;
   }

   public void spr_u2023__u3020_/* $VF was: spr‣〠 */(FillFormat fillformat) {
      this.spr_u2511_ = fillformat;
   }

   public void spr_u244A__u00B6_/* $VF was: spr⑊¶ */(boolean i) {
      this.spr_u2122_ = (boolean)i;
   }

   static {
      sprmqja[] asprmqja = new sprmqja[12];
      boolean flag = true;
      spr_u203B_ = asprmqja;
      asprmqja = new sprmqja[12];
      flag = true;
      spr_u2020_ = asprmqja;
   }

   public void setType(ChartType charttype) throws Exception {
      this.spr_u2242_ = charttype;
      if (this.spr_u2242_.toString().contains(sprtrda.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0017\u000f\b\u0005\u001f\u001c\t"))) {
         this.setMarkerStyle(ChartMarkerType.UN_DEFINED);
      }

      this.spr_u224B_ = this.spr_u244A_.spr_u2536__u3027_/* $VF was: spr┶〧 */(this);
   }

   public TreeMapLabelOption getTreeMapLabelOption() {
      return this.spr_u06E9_;
   }

   public void setFirstSliceAngleInPieChart(int i) throws Exception {
      if (i != this.spr_u2243_) {
         Iterator iterator = this.spr_u244A_.spr_u2532__u3028_/* $VF was: spr┲〨 */().spr_u201D__u3027_/* $VF was: spr”〧 */().iterator();

         while (iterator.hasNext()) {
            ChartSeriesDataFormat a;
            if ((a = (ChartSeriesDataFormat)iterator.next()).getType() == this.getType()) {
               a.spr_u2243_ = i;
            }
         }
      }
   }

   public void setXValues(CellRanges cellranges) {
      this.spr_u21A1_ = cellranges;
   }

   public void spr_u2511__u3027_/* $VF was: spr┑〧 */(boolean i) {
      this.spr_u00AE_ = (boolean)i;
   }

   public void isHidden(boolean i) {
      this.spr_uFE3B_ = !i;
   }

   public IErrorBarsFormat getErrorBarsXFormat() throws Exception {
      if (this.spr_u2019_ == null) {
         this.spr_u2019_ = new spregca(this);
         this.spr_u2019_.setErrorBarNoEndCap(false);
         this.spr_u2019_.setErrorBarSimType(ErrorBarSimpleType.BOTH.getValue());
         this.spr_u2019_.setErrorBarvType(ErrorValueType.STANDARD_ERROR.getValue());
         this.spr_u2019_.setErrorBarVal(0.0F);
         this.spr_u2019_.setMinusVal(0.0F);
         this.spr_u2019_.setPlusVal(0.0F);
         this.spr_u2019_.spr_u2026__u2018_/* $VF was: spr…‘ */(false);
      }

      return this.spr_u2019_;
   }

   public boolean isHidden() {
      return !this.spr_uFE3B_;
   }

   public void isVaryColor(boolean i) throws Exception {
      if (i != this.spr_uFE34_) {
         Iterator iterator = this.spr_u244A_.spr_u2532__u3028_/* $VF was: spr┲〨 */().spr_u201D__u3027_/* $VF was: spr”〧 */().iterator();

         while (iterator.hasNext()) {
            ChartSeriesDataFormat a;
            if ((a = (ChartSeriesDataFormat)iterator.next()).getType() == this.getType()) {
               a.spr_uFE34_ = (boolean)i;
            }
         }
      }
   }

   public boolean isShowMeanLine() {
      return this.spr_u232E_.spr_u2524__u2109_/* $VF was: spr┤℉ */();
   }

   public void setTreeMapLabelOption(TreeMapLabelOption treemaplabeloption) {
      this.spr_u06E9_ = treemaplabeloption;
   }

   public void setInvertIfNegative(boolean i) {
      this.spr_u222C_ = (boolean)i;
   }

   public void setBubbles(CellRanges cellranges) {
      this.spr_u2042_ = cellranges;
   }

   public void isShowMeanLine(boolean i) {
      this.spr_u232E_.spr_u2517__u3027_/* $VF was: spr┗〧 */((boolean)i);
   }

   public void setMaxValueColor(Color color) throws Exception {
      if (this.spr_u2247_ != null) {
         if (this.spr_u2247_.spr_u203C_ == null) {
            this.spr_u2247_.spr_u203C_ = new sprhuba();
            this.spr_u2247_.spr_u203C_.spr_u201D_ = new ColorFormat(this.spr_u244A_);
         }

         this.spr_u2247_.spr_u203C_.spr_u201D_.setColor(color);
      } else {
         this.spr_u2247_ = new sprjoba();
         this.spr_u2247_.spr_u203C_ = new sprhuba();
         this.spr_u2247_.spr_u203C_.spr_u201D_ = new ColorFormat(this.spr_u244A_);
         this.spr_u2247_.spr_u203C_.spr_u201D_.setColor(color);
      }
   }

   public String spr_u2447__u3020_/* $VF was: spr⑇〠 */() {
      String s = "";

      Iterator a;
      for (Iterator iterator1 = a = this.spr_u222D_.iterator(); iterator1.hasNext(); iterator1 = a) {
         CellRange cellrange = (CellRange)a.next();
         if (!"".equals(s)) {
            s = sprraia.spr_u2519__u222B__uFEFF__u2014_/* $VF was: spr┙∫﻿— */(s, " ");
         }

         s = sprraia.spr_u2519__u222B__uFEFF__u2014_/* $VF was: spr┙∫﻿— */(s, cellrange.spr_u21C7__u3020_/* $VF was: spr⇇〠 */().spr_u21AE__u250E_/* $VF was: spr↮┎ */());
      }

      return s;
   }

   public boolean spr_u25A6__u00B6_/* $VF was: spr▦¶ */() {
      return this.spr_u2122_;
   }

   public void setDoughnutHoleSize(int i) throws Exception {
      if (this.spr_u244A_.getType() == ChartType.DOUGHNUT) {
         sprwvn a = this.spr_u244A_.spr_u00B6_.spr_u203C_.spr_u201D_;
         int ax;
         if (this.spr_u244A_.spr_u00B6_.spr_u203C_.spr_u201D_.size() > 0 && a.get(ax = this.spr_u244A_.spr_u2536__u3027_/* $VF was: spr┶〧 */(this)) instanceof sprupba) {
            sprupba sprupba = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(a.get(ax), sprupba.class);
            if (i > 90) {
               sprupba.spr_u201D_.spr_u2031_ = 90;
               return;
            }

            if (i < 10) {
               sprupba.spr_u201D_.spr_u2031_ = 10;
               return;
            }

            sprupba.spr_u201D_.spr_u2031_ = i;
         }
      }
   }

   public void setValues(CellRanges cellranges) {
      if (cellranges.getCount() > 0) {
         cellranges.get(0).spr_u21C7__u3020_/* $VF was: spr⇇〠 */().spr_u253B__u3004_/* $VF was: spr┻〄 */().spr_u00B6_ = true;
      }

      this.spr_u2031_ = cellranges;
   }

   public IChartEffectFormat getMarkerFill() {
      return this.spr_u201C_;
   }

   public void spr_u2444__u3027_/* $VF was: spr⑄〧 */(ChartDataLabelCollection chartdatalabelcollection) {
      this.spr_u2021_ = chartdatalabelcollection;
   }

   public boolean spr_u00A7__u2018_/* $VF was: spr§‘ */() {
      return this.spr_u21A0_ != null && (this.spr_u21A0_.getEffect().spr_u00AE_ != null || this.spr_u21A0_.getEffect().spr_u00B6_ != null || this.spr_u21A0_.getEffect().spr_u201D_ != null);
   }

   public Color getMinValueColor() throws Exception {
      if (this.spr_u2247_ != null && this.spr_u2247_.spr_u201D_ != null) {
         this.spr_u2247_.spr_u201D_.spr_u201D_.spr_u2554__u253A_/* $VF was: spr╔┺ */(this.spr_u244A_);
         return this.spr_u2247_.spr_u201D_.spr_u201D_.getColor();
      } else {
         ColorFormat a;
         ColorFormat colorformat1 = a = new ColorFormat(this.spr_u244A_);
         colorformat1.setColorType(ColorType.SCHEME);
         colorformat1.setSchemeColor(SchemeColor.ACCENT_1);
         colorformat1.spr_u2122__u2557_/* $VF was: spr™╗ */().spr_u2551__u2539_/* $VF was: spr║┹ */(sprydr.spr_uFE3C_, 0.2F);
         a.spr_u2122__u2557_/* $VF was: spr™╗ */().spr_u2551__u2539_/* $VF was: spr║┹ */(sprydr.spr_u00AE_, 0.8F);
         return colorformat1.getColor();
      }
   }

   public TriState isSmooth() {
      return this.spr_u2030_;
   }

   public boolean isVaryColor() {
      return this.spr_uFE34_;
   }

   public boolean getUseSecondAxis() {
      return this.spr_u222B_;
   }

   public ChartType getType() {
      return this.spr_u2242_;
   }

   public int getFirstSliceAngleInPieChart() {
      return this.spr_u2243_;
   }

   public ChartMarkerType getMarkerStyle() {
      return this.spr_u2510_;
   }

   public ChartEffectFormat spr_u215A__u3020_/* $VF was: spr⅚〠 */() {
      return this.spr_u21A0_;
   }

   public void setDistance(int i) {
      this.spr_u2046_ = i;
   }

   public boolean isShowMeanMarkers() {
      return this.spr_u232E_.spr_u2508__u2109_/* $VF was: spr┈℉ */();
   }

   public ChartDataPointCollection getDataPoints() {
      return this.spr_uFEFF__u2014_;
   }

   public com.spire.presentation.drawing.FillFormat getFill() {
      this.spr_u215E__u3020_();
      com.spire.presentation.charts.entity.ChartEffectFormat recoveredValue0 = ((com.spire.presentation.charts.entity.ChartSeriesDataFormat)(this)).spr_u215A__u3020_();
      com.spire.presentation.drawing.FillFormat recoveredValue1 = ((com.spire.presentation.charts.entity.ChartEffectFormat)(recoveredValue0)).getFill();
      return (com.spire.presentation.drawing.FillFormat)(recoveredValue1);
   }

   public void isShowInnerPoints(boolean i) {
      this.spr_u232E_.spr_u222F__u3027_/* $VF was: spr∯〧 */((boolean)i);
   }

   public CellRanges getYValues() {
      return this.spr_u00A7_;
   }

   public int getMarkerSize() {
      return this.spr_uFE3C_;
   }

   public void hasSeriesLines(boolean i) throws Exception {
      if (i != this.spr_u2018_) {
         Iterator iterator = this.spr_u244A_.spr_u2532__u3028_/* $VF was: spr┲〨 */().spr_u201D__u3027_/* $VF was: spr”〧 */().iterator();

         while (iterator.hasNext()) {
            ChartSeriesDataFormat a;
            if ((a = (ChartSeriesDataFormat)iterator.next()).getType() == this.getType()) {
               a.spr_u2018_ = (boolean)i;
            }
         }
      }
   }

   public CellRanges getBubbles() {
      return this.spr_u2042_;
   }

   public EffectDag getEffect() {
      return this.spr_u215A__u3020_/* $VF was: spr⅚〠 */().getEffect();
   }

   public void isSmooth(TriState tristate) {
      this.spr_u2030_ = tristate;
   }

   public CellRanges getXValues() {
      return this.spr_u21A1_;
   }

   public void setIndex(int i) {
      this.spr_u2022_ = i;
   }

   public int getDoughnutHoleSize() throws Exception {
      int i = 0;
      if (this.spr_u244A_.getType() == ChartType.DOUGHNUT || this.spr_u244A_.getType() == ChartType.DOUGHNUT_EXPLODED) {
         sprwvn a = this.spr_u244A_.spr_u00B6_.spr_u203C_.spr_u201D_;
         int ax;
         if (this.spr_u244A_.spr_u00B6_.spr_u203C_.spr_u201D_.size() > 0 && a.get(ax = this.spr_u244A_.spr_u2536__u3027_/* $VF was: spr┶〧 */(this)) instanceof sprupba) {
            i = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(a.get(ax), sprupba.class).spr_u201D_.spr_u2031_;
         }
      }

      return i;
   }

   public Object[] getTrendLines() {
      return this.spr_u3028__u3020_/* $VF was: spr〨〠 */().toArray();
   }

   public void setDataLabelRanges(CellRanges cellranges) {
      this.spr_u232B_ = cellranges;

      try {
         this.spr_u2520__u3027_/* $VF was: spr┠〧 */();
      } catch (Exception exception) {
      }
   }

   public IErrorBarsFormat getErrorBarsYFormat() throws Exception {
      if (this.spr_u2326_ == null) {
         this.spr_u2326_ = new spregca(this);
         this.spr_u2326_.setErrorBarNoEndCap(false);
         this.spr_u2326_.setErrorBarSimType(ErrorBarSimpleType.BOTH.getValue());
         this.spr_u2326_.setErrorBarvType(ErrorValueType.STANDARD_ERROR.getValue());
         this.spr_u2326_.setErrorBarVal(0.0F);
         this.spr_u2326_.setMinusVal(0.0F);
         this.spr_u2326_.setPlusVal(0.0F);
         this.spr_u2326_.spr_u2026__u2018_/* $VF was: spr…‘ */(true);
      }

      return this.spr_u2326_;
   }

   public QuartileCalculation getQuartileCalculationType() {
      return this.spr_u232E_.spr_u2547__u3020_/* $VF was: spr╇〠 */();
   }

   public FormatThreeD getEffect3D() {
      return this.spr_u215A__u3020_/* $VF was: spr⅚〠 */().getEffect3D();
   }

   public void isShowConnectorLines(boolean i) {
      this.spr_u2339_ = (boolean)i;
   }

   public boolean spr_u322B__u20E1__u3020_/* $VF was: spr㈫⃡〠 */() {
      return this.spr_u00AE_;
   }

   public CellRanges getNamedRange() {
      return this.spr_u222D_;
   }

   public sprwvn spr_u3028__u3020_/* $VF was: spr〨〠 */() {
      return this.spr_u00AC_;
   }

   public void setQuartileCalculationType(QuartileCalculation quartilecalculation) {
      this.spr_u232E_.spr_u224C__u3020_/* $VF was: spr≌〠 */(quartilecalculation);
   }

   public void isShowMeanMarkers(boolean i) {
      this.spr_u232E_.spr_u215D__u3020_/* $VF was: spr⅝〠 */((boolean)i);
   }

   public void spr_u322E__u20DE__u3020_/* $VF was: spr㈮⃞〠 */(sprjtba sprjtba) throws IllegalAccessException, InvocationTargetException, InstantiationException {
      String s = sprebca.spr_u2588__u3028_/* $VF was: spr█〨 */(this.spr_u2242_)
         ? "http://schemas.microsoft.com/office/drawing/2014/chartex"
         : "http://schemas.openxmlformats.org/drawingml/2006/chart";
      String a = this.spr_u244A_.spr_uFEFF__u2014_.spr_u252F__u253B_/* $VF was: spr┯┻ */().spr_u233E__u253B_/* $VF was: spr⌾┻ */(s);
      sprjtba sprjtbax;
      if (this.spr_u21A0_.spr_u2158__u2539_/* $VF was: spr⅘┹ */()) {
         sprjtba.spr_u00A9_ = (sprecz)this.spr_u244A_.spr_uFEFF__u2014_.createElement(a, "spPr", s);
         sprjtba.spr_u00A9_.spr_u2157__u253B_/* $VF was: spr⅗┻ */();
         sprjtbax = sprjtba;
         this.spr_u21A0_.spr_u2520__u3020_/* $VF was: spr┠〠 */(sprjtba.spr_u00A9_);
      } else if (this.spr_u244A_.spr_u2327_ == ChartType.SCATTER_MARKERS) {
         sprjtba.spr_u00A9_ = (sprecz)this.spr_u244A_.spr_uFEFF__u2014_.createElement(a, "spPr", s);
         sprjtbax = sprjtba;
         sprjtba.spr_u00A9_.spr_u2157__u253B_/* $VF was: spr⅗┻ */();
         this.spr_u21A0_.getLine().setFillType(FillFormatType.NONE);
         this.spr_u21A0_.spr_u2520__u3020_/* $VF was: spr┠〠 */(sprjtba.spr_u00A9_);
      } else {
         sprjtbax = sprjtba;
         sprjtba.spr_u00A9_ = null;
      }

      sprjtbax.spr_u2523__u2026_/* $VF was: spr┣… */(this.spr_u222C_);
      if (this.spr_u21C6_ != null) {
         sprjtba.spr_u201D_ = this.spr_u21C6_;
      }
   }

   public com.spire.presentation.charts.IChartGridLine getLine() {
      this.spr_u2328__u3020_();
      com.spire.presentation.charts.entity.ChartEffectFormat recoveredValue0 = ((com.spire.presentation.charts.entity.ChartSeriesDataFormat)(this)).spr_u215A__u3020_();
      com.spire.presentation.charts.IChartGridLine recoveredValue1 = ((com.spire.presentation.charts.entity.ChartEffectFormat)(recoveredValue0)).getLine();
      return (com.spire.presentation.charts.IChartGridLine)(recoveredValue1);
   }

   public boolean getInvertIfNegative() {
      return this.spr_u222C_;
   }

   private void spr_u2520__u3027_() throws java.lang.Exception {
      java.lang.String recoveredValue0 = "http://schemas.openxmlformats.org/drawingml/2006/chart";
      java.lang.String recoveredValue1 = recoveredValue0;
      java.lang.String recoveredValue2 = "&.:*tua)-2+7/)`7'9<5=5(.`9!7a5(<'9+u*(/-'4)u|j\u007fha9&;<.";
      java.lang.String recoveredValue3 = com.spire.presentation.packages.sprtrda.spr_u2156__u201C_((java.lang.String)(recoveredValue2));
      java.lang.String recoveredValue4 = recoveredValue3;
      com.spire.presentation.packages.sprhfr recoveredValue5 = ((com.spire.presentation.charts.entity.ChartSeriesDataFormat)(this)).spr_u21C6_;
      if (recoveredValue5 != null) {
         com.spire.presentation.packages.sprhfr recoveredValue6 = ((com.spire.presentation.charts.entity.ChartSeriesDataFormat)(this)).spr_u21C6_;
         java.lang.String recoveredValue7 = "ext";
         com.spire.presentation.packages.sprhfr[] recoveredValue8 = ((com.spire.presentation.packages.sprhfr)(recoveredValue6)).spr_u2122__u253C_((java.lang.String)(recoveredValue7), (java.lang.String)(recoveredValue1));
         com.spire.presentation.packages.sprhfr[] recoveredValue9 = recoveredValue8;
         int recoveredValue10 = recoveredValue8.length;
         int recoveredValue11 = recoveredValue10;
         int recoveredValue12 = 0;
         int recoveredValue13 = (int)(recoveredValue12);
         int recoveredValue14 = (int)(0);
         looprecoveredValue15: while (true) {
            if (recoveredValue14 >= recoveredValue11) {
               com.spire.presentation.packages.sprhfr recoveredValue16 = ((com.spire.presentation.charts.entity.ChartSeriesDataFormat)(this)).spr_u21C6_;
               java.lang.String recoveredValue17 = "ext";
               com.spire.presentation.packages.sprhfr recoveredValue18 = ((com.spire.presentation.packages.sprhfr)(recoveredValue16)).spr_u25A1__u253B_((java.lang.String)(recoveredValue17), (java.lang.String)(recoveredValue1));
               com.spire.presentation.packages.sprhfr recoveredValue19 = recoveredValue18;
               java.lang.String recoveredValue20 = ">/./6/8+6=\b/4)?";
               java.lang.String recoveredValue21 = "/$;'$s4xb";
               java.lang.String recoveredValue22 = "uri";
               java.lang.String recoveredValue23 = "5j|\u001e{mvk{wwk\u000b\u001ecn}9,wwh\rhch{b~nvh~\u001f\n\u001b\r'";
               java.lang.String recoveredValue24 = com.spire.presentation.packages.sprtrda.spr_u2156__u201C_((java.lang.String)(recoveredValue23));
               ((com.spire.presentation.packages.sprhfr)(recoveredValue19)).spr_uFE3C__u253B_((java.lang.String)(recoveredValue22), (java.lang.String)(recoveredValue24));
               java.lang.String recoveredValue25 = com.spire.presentation.packages.sprjyy.spr_u2156__u201C_((java.lang.String)(recoveredValue21));
               ((com.spire.presentation.packages.sprhfr)(recoveredValue19)).spr_uFE3C__u253B_((java.lang.String)(recoveredValue25), (java.lang.String)(recoveredValue4));
               java.lang.String recoveredValue26 = com.spire.presentation.packages.sprtrda.spr_u2156__u201C_((java.lang.String)(recoveredValue20));
               com.spire.presentation.packages.sprhfr recoveredValue27 = ((com.spire.presentation.packages.sprhfr)(recoveredValue19)).spr_u25A1__u253B_((java.lang.String)(recoveredValue26), (java.lang.String)(recoveredValue4));
               com.spire.presentation.packages.sprhfr recoveredValue28 = recoveredValue27;
               java.lang.String recoveredValue29 = "f";
               com.spire.presentation.packages.sprhfr recoveredValue30 = ((com.spire.presentation.packages.sprhfr)(recoveredValue27)).spr_u25A1__u253B_((java.lang.String)(recoveredValue29), (java.lang.String)(recoveredValue4));
               com.spire.presentation.packages.sprhfr recoveredValue31 = recoveredValue30;
               java.lang.String recoveredValue32 = "-;+;\u001b6'0,\u0014(4!2";
               com.spire.presentation.collections.CellRanges recoveredValue33 = ((com.spire.presentation.charts.entity.ChartSeriesDataFormat)(this)).spr_u232B_;
               java.lang.String recoveredValue34 = ((com.spire.presentation.collections.CellRanges)(recoveredValue33)).spr_u2510__u3020_();
               ((com.spire.presentation.packages.sprhfr)(recoveredValue31)).spr_u2517__u253B_((java.lang.String)(recoveredValue34));
               java.lang.String recoveredValue35 = com.spire.presentation.packages.sprjyy.spr_u2156__u201C_((java.lang.String)(recoveredValue32));
               com.spire.presentation.packages.sprhfr recoveredValue36 = ((com.spire.presentation.packages.sprhfr)(recoveredValue27)).spr_u25A1__u253B_((java.lang.String)(recoveredValue35), (java.lang.String)(recoveredValue4));
               com.spire.presentation.packages.sprhfr recoveredValue37 = recoveredValue36;
               java.lang.String recoveredValue38 = "ptCount";
               com.spire.presentation.packages.sprhfr recoveredValue39 = ((com.spire.presentation.packages.sprhfr)(recoveredValue36)).spr_u25A1__u253B_((java.lang.String)(recoveredValue38), (java.lang.String)(recoveredValue1));
               com.spire.presentation.packages.sprhfr recoveredValue40 = recoveredValue39;
               java.lang.String recoveredValue41 = "val";
               com.spire.presentation.collections.CellRanges recoveredValue42 = ((com.spire.presentation.charts.entity.ChartSeriesDataFormat)(this)).spr_u232B_;
               int recoveredValue43 = ((com.spire.presentation.collections.CellRanges)(recoveredValue42)).getCount();
               java.lang.String recoveredValue44 = java.lang.String.valueOf((int)(recoveredValue43));
               ((com.spire.presentation.packages.sprhfr)(recoveredValue40)).spr_uFE3C__u253B_((java.lang.String)(recoveredValue41), (java.lang.String)(recoveredValue44));
               int recoveredValue45 = 0;
               int recoveredValue46 = (int)(recoveredValue45);
               int recoveredValue47 = (int)(0);
               looprecoveredValue48: while (true) {
                  com.spire.presentation.collections.CellRanges recoveredValue49 = ((com.spire.presentation.charts.entity.ChartSeriesDataFormat)(this)).spr_u232B_;
                  com.spire.presentation.packages.sprwvn recoveredValue50 = ((com.spire.presentation.collections.CellRanges)(recoveredValue49)).spr_u201D_;
                  int recoveredValue51 = ((com.spire.presentation.packages.sprwvn)(recoveredValue50)).size();
                  if (recoveredValue47 >= recoveredValue51) {
                     return;
                  } else {
                     com.spire.presentation.collections.CellRanges recoveredValue52 = ((com.spire.presentation.charts.entity.ChartSeriesDataFormat)(this)).spr_u232B_;
                     com.spire.presentation.packages.sprwvn recoveredValue53 = ((com.spire.presentation.collections.CellRanges)(recoveredValue52)).spr_u201D_;
                     java.lang.Object recoveredValue54 = ((com.spire.presentation.packages.sprwvn)(recoveredValue53)).get((int)(recoveredValue46));
                     com.spire.presentation.packages.sprolba recoveredValue55 = (com.spire.presentation.packages.sprolba)((java.lang.Object)(recoveredValue54));
                     java.lang.Object recoveredValue56 = ((com.spire.presentation.packages.sprolba)(recoveredValue55)).spr_u2540_();
                     if (recoveredValue56 != null) {
                        java.lang.String recoveredValue57 = "pt";
                        com.spire.presentation.packages.sprhfr recoveredValue58 = ((com.spire.presentation.packages.sprhfr)(recoveredValue37)).spr_u25A1__u253B_((java.lang.String)(recoveredValue57), (java.lang.String)(recoveredValue1));
                        com.spire.presentation.packages.sprhfr recoveredValue59 = recoveredValue58;
                        com.spire.presentation.packages.sprkgr recoveredValue60 = ((com.spire.presentation.packages.sprhfr)(recoveredValue37)).spr_u2554__u253B_((com.spire.presentation.packages.sprkgr)(recoveredValue58));
                        java.lang.String recoveredValue61 = "idx";
                        java.lang.String recoveredValue62 = java.lang.String.valueOf((int)(recoveredValue46));
                        ((com.spire.presentation.packages.sprhfr)(recoveredValue59)).spr_uFE3C__u253B_((java.lang.String)(recoveredValue61), (java.lang.String)(recoveredValue62));
                        java.lang.String recoveredValue63 = "v";
                        com.spire.presentation.packages.sprhfr recoveredValue64 = ((com.spire.presentation.packages.sprhfr)(recoveredValue59)).spr_u25A1__u253B_((java.lang.String)(recoveredValue63), (java.lang.String)(recoveredValue1));
                        com.spire.presentation.collections.CellRanges recoveredValue65 = ((com.spire.presentation.charts.entity.ChartSeriesDataFormat)(this)).spr_u232B_;
                        com.spire.presentation.packages.sprwvn recoveredValue66 = ((com.spire.presentation.collections.CellRanges)(recoveredValue65)).spr_u201D_;
                        java.lang.Object recoveredValue67 = ((com.spire.presentation.packages.sprwvn)(recoveredValue66)).get((int)(recoveredValue46));
                        com.spire.presentation.packages.sprolba recoveredValue68 = (com.spire.presentation.packages.sprolba)((java.lang.Object)(recoveredValue67));
                        java.lang.Object recoveredValue69 = ((com.spire.presentation.packages.sprolba)(recoveredValue68)).spr_u2540_();
                        java.lang.String recoveredValue70 = java.lang.String.valueOf((java.lang.Object)(recoveredValue69));
                        ((com.spire.presentation.packages.sprhfr)(recoveredValue64)).spr_u2517__u253B_((java.lang.String)(recoveredValue70));
                        int recoveredValue71 = recoveredValue46 + (1);
                        int recoveredValue72 = (int)(recoveredValue71);
                        int recoveredValue73 = (int)(recoveredValue71);
                        recoveredValue46 = recoveredValue72;
                        recoveredValue47 = recoveredValue73;
                        continue looprecoveredValue48;
                     } else {
                        int recoveredValue74 = recoveredValue46 + (1);
                        int recoveredValue75 = (int)(recoveredValue74);
                        int recoveredValue76 = (int)(recoveredValue74);
                        recoveredValue46 = recoveredValue75;
                        recoveredValue47 = recoveredValue76;
                        continue looprecoveredValue48;
                     }
                  }
               }
            } else {
               com.spire.presentation.packages.sprhfr recoveredValue77 = recoveredValue9[recoveredValue13];
               com.spire.presentation.packages.sprhfr recoveredValue78 = recoveredValue77;
               java.lang.String recoveredValue79 = "3(#(;(5,;:\u0005(9.2";
               java.lang.String recoveredValue80 = com.spire.presentation.packages.sprjyy.spr_u2156__u201C_((java.lang.String)(recoveredValue79));
               com.spire.presentation.packages.sprhfr recoveredValue81 = ((com.spire.presentation.packages.sprhfr)(recoveredValue77)).spr_u2120__u253A_((java.lang.String)(recoveredValue80), (java.lang.String)(recoveredValue4));
               com.spire.presentation.packages.sprhfr recoveredValue82 = recoveredValue81;
               if (recoveredValue81 == null) {
                  int recoveredValue83 = recoveredValue13 + (1);
                  int recoveredValue84 = (int)(recoveredValue83);
                  int recoveredValue85 = (int)(recoveredValue83);
                  recoveredValue13 = recoveredValue84;
                  recoveredValue14 = recoveredValue85;
                  continue looprecoveredValue15;
               } else {
                  com.spire.presentation.packages.sprhfr recoveredValue86 = ((com.spire.presentation.charts.entity.ChartSeriesDataFormat)(this)).spr_u21C6_;
                  com.spire.presentation.packages.sprkgr recoveredValue87 = ((com.spire.presentation.packages.sprhfr)(recoveredValue86)).spr_u2538__u253B_((com.spire.presentation.packages.sprkgr)(recoveredValue78));
                  int recoveredValue88 = recoveredValue13 + (1);
                  int recoveredValue89 = (int)(recoveredValue88);
                  int recoveredValue90 = (int)(recoveredValue88);
                  recoveredValue13 = recoveredValue89;
                  recoveredValue14 = recoveredValue90;
                  continue looprecoveredValue15;
               }
            }
         }
      } else {
         com.spire.presentation.packages.sprhfr recoveredValue96 = new com.spire.presentation.packages.sprhfr((java.lang.String)(("c")), (java.lang.String)(("extLst")), (java.lang.String)(recoveredValue1), (com.spire.presentation.packages.sprywq)((((com.spire.presentation.packages.sprebca)((((com.spire.presentation.charts.entity.ChartSeriesDataFormat)(this)).spr_u244A_))).spr_uFEFF__u2014_)));
         ((com.spire.presentation.charts.entity.ChartSeriesDataFormat)(this)).spr_u21C6_ = recoveredValue96;
         com.spire.presentation.packages.sprhfr recoveredValue97 = ((com.spire.presentation.charts.entity.ChartSeriesDataFormat)(this)).spr_u21C6_;
         java.lang.String recoveredValue98 = "ext";
         com.spire.presentation.packages.sprhfr[] recoveredValue99 = ((com.spire.presentation.packages.sprhfr)(recoveredValue97)).spr_u2122__u253C_((java.lang.String)(recoveredValue98), (java.lang.String)(recoveredValue1));
         com.spire.presentation.packages.sprhfr[] recoveredValue100 = recoveredValue99;
         int recoveredValue101 = recoveredValue99.length;
         int recoveredValue102 = recoveredValue101;
         int recoveredValue103 = 0;
         int recoveredValue104 = (int)(recoveredValue103);
         int recoveredValue105 = (int)(0);
         looprecoveredValue106: while (true) {
            if (recoveredValue105 >= recoveredValue102) {
               com.spire.presentation.packages.sprhfr recoveredValue107 = ((com.spire.presentation.charts.entity.ChartSeriesDataFormat)(this)).spr_u21C6_;
               java.lang.String recoveredValue108 = "ext";
               com.spire.presentation.packages.sprhfr recoveredValue109 = ((com.spire.presentation.packages.sprhfr)(recoveredValue107)).spr_u25A1__u253B_((java.lang.String)(recoveredValue108), (java.lang.String)(recoveredValue1));
               com.spire.presentation.packages.sprhfr recoveredValue110 = recoveredValue109;
               java.lang.String recoveredValue111 = ">/./6/8+6=\b/4)?";
               java.lang.String recoveredValue112 = "/$;'$s4xb";
               java.lang.String recoveredValue113 = "uri";
               java.lang.String recoveredValue114 = "5j|\u001e{mvk{wwk\u000b\u001ecn}9,wwh\rhch{b~nvh~\u001f\n\u001b\r'";
               java.lang.String recoveredValue115 = com.spire.presentation.packages.sprtrda.spr_u2156__u201C_((java.lang.String)(recoveredValue114));
               ((com.spire.presentation.packages.sprhfr)(recoveredValue110)).spr_uFE3C__u253B_((java.lang.String)(recoveredValue113), (java.lang.String)(recoveredValue115));
               java.lang.String recoveredValue116 = com.spire.presentation.packages.sprjyy.spr_u2156__u201C_((java.lang.String)(recoveredValue112));
               ((com.spire.presentation.packages.sprhfr)(recoveredValue110)).spr_uFE3C__u253B_((java.lang.String)(recoveredValue116), (java.lang.String)(recoveredValue4));
               java.lang.String recoveredValue117 = com.spire.presentation.packages.sprtrda.spr_u2156__u201C_((java.lang.String)(recoveredValue111));
               com.spire.presentation.packages.sprhfr recoveredValue118 = ((com.spire.presentation.packages.sprhfr)(recoveredValue110)).spr_u25A1__u253B_((java.lang.String)(recoveredValue117), (java.lang.String)(recoveredValue4));
               com.spire.presentation.packages.sprhfr recoveredValue119 = recoveredValue118;
               java.lang.String recoveredValue120 = "f";
               com.spire.presentation.packages.sprhfr recoveredValue121 = ((com.spire.presentation.packages.sprhfr)(recoveredValue118)).spr_u25A1__u253B_((java.lang.String)(recoveredValue120), (java.lang.String)(recoveredValue4));
               com.spire.presentation.packages.sprhfr recoveredValue122 = recoveredValue121;
               java.lang.String recoveredValue123 = "-;+;\u001b6'0,\u0014(4!2";
               com.spire.presentation.collections.CellRanges recoveredValue124 = ((com.spire.presentation.charts.entity.ChartSeriesDataFormat)(this)).spr_u232B_;
               java.lang.String recoveredValue125 = ((com.spire.presentation.collections.CellRanges)(recoveredValue124)).spr_u2510__u3020_();
               ((com.spire.presentation.packages.sprhfr)(recoveredValue122)).spr_u2517__u253B_((java.lang.String)(recoveredValue125));
               java.lang.String recoveredValue126 = com.spire.presentation.packages.sprjyy.spr_u2156__u201C_((java.lang.String)(recoveredValue123));
               com.spire.presentation.packages.sprhfr recoveredValue127 = ((com.spire.presentation.packages.sprhfr)(recoveredValue118)).spr_u25A1__u253B_((java.lang.String)(recoveredValue126), (java.lang.String)(recoveredValue4));
               com.spire.presentation.packages.sprhfr recoveredValue128 = recoveredValue127;
               java.lang.String recoveredValue129 = "ptCount";
               com.spire.presentation.packages.sprhfr recoveredValue130 = ((com.spire.presentation.packages.sprhfr)(recoveredValue127)).spr_u25A1__u253B_((java.lang.String)(recoveredValue129), (java.lang.String)(recoveredValue1));
               com.spire.presentation.packages.sprhfr recoveredValue131 = recoveredValue130;
               java.lang.String recoveredValue132 = "val";
               com.spire.presentation.collections.CellRanges recoveredValue133 = ((com.spire.presentation.charts.entity.ChartSeriesDataFormat)(this)).spr_u232B_;
               int recoveredValue134 = ((com.spire.presentation.collections.CellRanges)(recoveredValue133)).getCount();
               java.lang.String recoveredValue135 = java.lang.String.valueOf((int)(recoveredValue134));
               ((com.spire.presentation.packages.sprhfr)(recoveredValue131)).spr_uFE3C__u253B_((java.lang.String)(recoveredValue132), (java.lang.String)(recoveredValue135));
               int recoveredValue136 = 0;
               int recoveredValue137 = (int)(recoveredValue136);
               int recoveredValue138 = (int)(0);
               looprecoveredValue139: while (true) {
                  com.spire.presentation.collections.CellRanges recoveredValue140 = ((com.spire.presentation.charts.entity.ChartSeriesDataFormat)(this)).spr_u232B_;
                  com.spire.presentation.packages.sprwvn recoveredValue141 = ((com.spire.presentation.collections.CellRanges)(recoveredValue140)).spr_u201D_;
                  int recoveredValue142 = ((com.spire.presentation.packages.sprwvn)(recoveredValue141)).size();
                  if (recoveredValue138 >= recoveredValue142) {
                     return;
                  } else {
                     com.spire.presentation.collections.CellRanges recoveredValue143 = ((com.spire.presentation.charts.entity.ChartSeriesDataFormat)(this)).spr_u232B_;
                     com.spire.presentation.packages.sprwvn recoveredValue144 = ((com.spire.presentation.collections.CellRanges)(recoveredValue143)).spr_u201D_;
                     java.lang.Object recoveredValue145 = ((com.spire.presentation.packages.sprwvn)(recoveredValue144)).get((int)(recoveredValue137));
                     com.spire.presentation.packages.sprolba recoveredValue146 = (com.spire.presentation.packages.sprolba)((java.lang.Object)(recoveredValue145));
                     java.lang.Object recoveredValue147 = ((com.spire.presentation.packages.sprolba)(recoveredValue146)).spr_u2540_();
                     if (recoveredValue147 != null) {
                        java.lang.String recoveredValue148 = "pt";
                        com.spire.presentation.packages.sprhfr recoveredValue149 = ((com.spire.presentation.packages.sprhfr)(recoveredValue128)).spr_u25A1__u253B_((java.lang.String)(recoveredValue148), (java.lang.String)(recoveredValue1));
                        com.spire.presentation.packages.sprhfr recoveredValue150 = recoveredValue149;
                        com.spire.presentation.packages.sprkgr recoveredValue151 = ((com.spire.presentation.packages.sprhfr)(recoveredValue128)).spr_u2554__u253B_((com.spire.presentation.packages.sprkgr)(recoveredValue149));
                        java.lang.String recoveredValue152 = "idx";
                        java.lang.String recoveredValue153 = java.lang.String.valueOf((int)(recoveredValue137));
                        ((com.spire.presentation.packages.sprhfr)(recoveredValue150)).spr_uFE3C__u253B_((java.lang.String)(recoveredValue152), (java.lang.String)(recoveredValue153));
                        java.lang.String recoveredValue154 = "v";
                        com.spire.presentation.packages.sprhfr recoveredValue155 = ((com.spire.presentation.packages.sprhfr)(recoveredValue150)).spr_u25A1__u253B_((java.lang.String)(recoveredValue154), (java.lang.String)(recoveredValue1));
                        com.spire.presentation.collections.CellRanges recoveredValue156 = ((com.spire.presentation.charts.entity.ChartSeriesDataFormat)(this)).spr_u232B_;
                        com.spire.presentation.packages.sprwvn recoveredValue157 = ((com.spire.presentation.collections.CellRanges)(recoveredValue156)).spr_u201D_;
                        java.lang.Object recoveredValue158 = ((com.spire.presentation.packages.sprwvn)(recoveredValue157)).get((int)(recoveredValue137));
                        com.spire.presentation.packages.sprolba recoveredValue159 = (com.spire.presentation.packages.sprolba)((java.lang.Object)(recoveredValue158));
                        java.lang.Object recoveredValue160 = ((com.spire.presentation.packages.sprolba)(recoveredValue159)).spr_u2540_();
                        java.lang.String recoveredValue161 = java.lang.String.valueOf((java.lang.Object)(recoveredValue160));
                        ((com.spire.presentation.packages.sprhfr)(recoveredValue155)).spr_u2517__u253B_((java.lang.String)(recoveredValue161));
                        int recoveredValue162 = recoveredValue137 + (1);
                        int recoveredValue163 = (int)(recoveredValue162);
                        int recoveredValue164 = (int)(recoveredValue162);
                        recoveredValue137 = recoveredValue163;
                        recoveredValue138 = recoveredValue164;
                        continue looprecoveredValue139;
                     } else {
                        int recoveredValue165 = recoveredValue137 + (1);
                        int recoveredValue166 = (int)(recoveredValue165);
                        int recoveredValue167 = (int)(recoveredValue165);
                        recoveredValue137 = recoveredValue166;
                        recoveredValue138 = recoveredValue167;
                        continue looprecoveredValue139;
                     }
                  }
               }
            } else {
               com.spire.presentation.packages.sprhfr recoveredValue168 = recoveredValue100[recoveredValue104];
               com.spire.presentation.packages.sprhfr recoveredValue169 = recoveredValue168;
               java.lang.String recoveredValue170 = "3(#(;(5,;:\u0005(9.2";
               java.lang.String recoveredValue171 = com.spire.presentation.packages.sprjyy.spr_u2156__u201C_((java.lang.String)(recoveredValue170));
               com.spire.presentation.packages.sprhfr recoveredValue172 = ((com.spire.presentation.packages.sprhfr)(recoveredValue168)).spr_u2120__u253A_((java.lang.String)(recoveredValue171), (java.lang.String)(recoveredValue4));
               com.spire.presentation.packages.sprhfr recoveredValue173 = recoveredValue172;
               if (recoveredValue172 == null) {
                  int recoveredValue174 = recoveredValue104 + (1);
                  int recoveredValue175 = (int)(recoveredValue174);
                  int recoveredValue176 = (int)(recoveredValue174);
                  recoveredValue104 = recoveredValue175;
                  recoveredValue105 = recoveredValue176;
                  continue looprecoveredValue106;
               } else {
                  com.spire.presentation.packages.sprhfr recoveredValue177 = ((com.spire.presentation.charts.entity.ChartSeriesDataFormat)(this)).spr_u21C6_;
                  com.spire.presentation.packages.sprkgr recoveredValue178 = ((com.spire.presentation.packages.sprhfr)(recoveredValue177)).spr_u2538__u253B_((com.spire.presentation.packages.sprkgr)(recoveredValue169));
                  int recoveredValue179 = recoveredValue104 + (1);
                  int recoveredValue180 = (int)(recoveredValue179);
                  int recoveredValue181 = (int)(recoveredValue179);
                  recoveredValue104 = recoveredValue180;
                  recoveredValue105 = recoveredValue181;
                  continue looprecoveredValue106;
               }
            }
         }
      }
   }

   private void spr_u215E__u3020_() {
      com.spire.presentation.packages.sprnrba recoveredValue1 = new com.spire.presentation.packages.sprnrba();
      com.spire.presentation.packages.sprnrba recoveredValue2 = recoveredValue1;
      com.spire.presentation.packages.sprebca recoveredValue3 = ((com.spire.presentation.charts.entity.ChartSeriesDataFormat)(this)).spr_u244A_;
      com.spire.presentation.packages.sprebca recoveredValue4 = recoveredValue3;
      com.spire.presentation.charts.entity.ChartEffectFormat recoveredValue5 = ((com.spire.presentation.charts.entity.ChartSeriesDataFormat)(this)).spr_u215A__u3020_();
      com.spire.presentation.drawing.FillFormat recoveredValue6 = ((com.spire.presentation.charts.entity.ChartEffectFormat)(recoveredValue5)).getFill();
      com.spire.presentation.drawing.FillFormatType recoveredValue7 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue6)).getFillType();
      com.spire.presentation.drawing.FillFormatType recoveredValue8 = com.spire.presentation.drawing.FillFormatType.UN_DEFINED;
      if (((java.lang.Object)(recoveredValue7)) != ((java.lang.Object)(recoveredValue8))) {
         com.spire.presentation.charts.entity.ChartEffectFormat recoveredValue9 = ((com.spire.presentation.charts.entity.ChartSeriesDataFormat)(this)).spr_u215A__u3020_();
         com.spire.presentation.drawing.FillFormat recoveredValue10 = ((com.spire.presentation.charts.entity.ChartEffectFormat)(recoveredValue9)).getFill();
         com.spire.presentation.drawing.FillFormatType recoveredValue11 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue10)).getFillType();
         com.spire.presentation.drawing.FillFormatType recoveredValue12 = com.spire.presentation.drawing.FillFormatType.UN_DEFINED;
         if (!(((java.lang.Object)(recoveredValue11)) == ((java.lang.Object)(recoveredValue12)))) {
            com.spire.presentation.charts.entity.ChartEffectFormat recoveredValue13 = ((com.spire.presentation.charts.entity.ChartSeriesDataFormat)(this)).spr_u215A__u3020_();
            com.spire.presentation.drawing.FillFormat recoveredValue14 = ((com.spire.presentation.charts.entity.ChartEffectFormat)(recoveredValue13)).getFill();
            com.spire.presentation.drawing.ColorFormat recoveredValue15 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue14)).getSolidColor();
            com.spire.presentation.drawing.SchemeColor recoveredValue16 = ((com.spire.presentation.drawing.ColorFormat)(recoveredValue15)).getSchemeColor();
            com.spire.presentation.drawing.SchemeColor recoveredValue17 = com.spire.presentation.drawing.SchemeColor.NONE;
            if (((java.lang.Object)(recoveredValue16)) == ((java.lang.Object)(recoveredValue17))) {
               return;
            } else {
               return;
            }
         }
         int recoveredValue18 = ((com.spire.presentation.charts.entity.ChartSeriesDataFormat)(this)).spr_u00A9_;
         com.spire.presentation.packages.sprmqja[] recoveredValue19 = com.spire.presentation.charts.entity.ChartSeriesDataFormat.spr_u2020_;
         int recoveredValue20 = recoveredValue19.length;
         if (recoveredValue18 < recoveredValue20) {
            int recoveredValue21 = ((com.spire.presentation.charts.entity.ChartSeriesDataFormat)(this)).spr_u00A9_;
            com.spire.presentation.packages.sprmqja[] recoveredValue22 = com.spire.presentation.charts.entity.ChartSeriesDataFormat.spr_u2020_;
            int recoveredValue23 = recoveredValue22.length;
            if (recoveredValue21 >= recoveredValue23) {
               return;
            } else {
               com.spire.presentation.charts.entity.ChartEffectFormat recoveredValue24 = ((com.spire.presentation.charts.entity.ChartSeriesDataFormat)(this)).spr_u215A__u3020_();
               com.spire.presentation.drawing.FillFormat recoveredValue25 = ((com.spire.presentation.charts.entity.ChartEffectFormat)(recoveredValue24)).getFill();
               com.spire.presentation.drawing.ColorFormat recoveredValue26 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue25)).getSolidColor();
               com.spire.presentation.packages.sprmqja[] recoveredValue27 = com.spire.presentation.charts.entity.ChartSeriesDataFormat.spr_u2020_;
               int recoveredValue28 = ((com.spire.presentation.charts.entity.ChartSeriesDataFormat)(this)).spr_u00A9_;
               com.spire.presentation.packages.sprmqja recoveredValue29 = recoveredValue27[recoveredValue28];
               ((com.spire.presentation.drawing.ColorFormat)(recoveredValue26)).spr_u25A9__u00A7_((com.spire.presentation.packages.sprmqja)(recoveredValue29));
               return;
            }
         } else {
            int recoveredValue30 = ((com.spire.presentation.charts.entity.ChartSeriesDataFormat)(this)).spr_u00A9_;
            com.spire.presentation.packages.sprmqja[] recoveredValue31 = com.spire.presentation.charts.entity.ChartSeriesDataFormat.spr_u2020_;
            int recoveredValue32 = recoveredValue31.length;
            int recoveredValue33 = (2 * recoveredValue32);
            if (!(recoveredValue30 >= recoveredValue33)) {
               com.spire.presentation.charts.entity.ChartEffectFormat recoveredValue34 = ((com.spire.presentation.charts.entity.ChartSeriesDataFormat)(this)).spr_u215A__u3020_();
               com.spire.presentation.drawing.FillFormat recoveredValue35 = ((com.spire.presentation.charts.entity.ChartEffectFormat)(recoveredValue34)).getFill();
               com.spire.presentation.drawing.ColorFormat recoveredValue36 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue35)).getSolidColor();
               com.spire.presentation.packages.sprmqja[] recoveredValue37 = com.spire.presentation.charts.entity.ChartSeriesDataFormat.spr_u2020_;
               int recoveredValue38 = ((com.spire.presentation.charts.entity.ChartSeriesDataFormat)(this)).spr_u00A9_;
               com.spire.presentation.packages.sprmqja[] recoveredValue39 = com.spire.presentation.charts.entity.ChartSeriesDataFormat.spr_u2020_;
               int recoveredValue40 = recoveredValue39.length;
               int recoveredValue41 = (recoveredValue38 - recoveredValue40);
               com.spire.presentation.packages.sprmqja recoveredValue42 = recoveredValue37[recoveredValue41];
               ((com.spire.presentation.drawing.ColorFormat)(recoveredValue36)).spr_u25A9__u00A7_((com.spire.presentation.packages.sprmqja)(recoveredValue42));
               return;
            }
            int recoveredValue43 = ((com.spire.presentation.charts.entity.ChartSeriesDataFormat)(this)).spr_u00A9_;
            com.spire.presentation.packages.sprmqja[] recoveredValue44 = com.spire.presentation.charts.entity.ChartSeriesDataFormat.spr_u2020_;
            int recoveredValue45 = recoveredValue44.length;
            if (recoveredValue43 >= recoveredValue45) {
               return;
            } else {
               com.spire.presentation.charts.entity.ChartEffectFormat recoveredValue46 = ((com.spire.presentation.charts.entity.ChartSeriesDataFormat)(this)).spr_u215A__u3020_();
               com.spire.presentation.drawing.FillFormat recoveredValue47 = ((com.spire.presentation.charts.entity.ChartEffectFormat)(recoveredValue46)).getFill();
               com.spire.presentation.drawing.ColorFormat recoveredValue48 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue47)).getSolidColor();
               com.spire.presentation.packages.sprmqja[] recoveredValue49 = com.spire.presentation.charts.entity.ChartSeriesDataFormat.spr_u2020_;
               int recoveredValue50 = ((com.spire.presentation.charts.entity.ChartSeriesDataFormat)(this)).spr_u00A9_;
               com.spire.presentation.packages.sprmqja recoveredValue51 = recoveredValue49[recoveredValue50];
               ((com.spire.presentation.drawing.ColorFormat)(recoveredValue48)).spr_u25A9__u00A7_((com.spire.presentation.packages.sprmqja)(recoveredValue51));
               return;
            }
         }
      } else {
         com.spire.presentation.ActiveSlide recoveredValue52 = ((com.spire.presentation.packages.sprebca)(recoveredValue4)).getParent();
         com.spire.presentation.packages.sprpyq recoveredValue53 = ((com.spire.presentation.ActiveSlide)(recoveredValue52)).spr_u2528__u2587_();
         if (recoveredValue53 == null) {
            com.spire.presentation.packages.sprmqja[] recoveredValue54 = com.spire.presentation.charts.entity.ChartSeriesDataFormat.spr_u203B_;
            com.spire.presentation.ActiveSlide recoveredValue55 = ((com.spire.presentation.packages.sprebca)(recoveredValue4)).getParent();
            com.spire.presentation.Theme recoveredValue56 = ((com.spire.presentation.ActiveSlide)(recoveredValue55)).getTheme();
            com.spire.presentation.drawing.ColorScheme recoveredValue57 = ((com.spire.presentation.Theme)(recoveredValue56)).getColorScheme();
            com.spire.presentation.drawing.ColorFormat recoveredValue58 = ((com.spire.presentation.drawing.ColorScheme)(recoveredValue57)).getLight1();
            com.spire.presentation.packages.sprmqja recoveredValue59 = ((com.spire.presentation.drawing.ColorFormat)(recoveredValue58)).spr_u2121__u2539_();
            ((java.lang.Object[])(recoveredValue54))[0] = recoveredValue59;
            com.spire.presentation.packages.sprmqja[] recoveredValue60 = com.spire.presentation.charts.entity.ChartSeriesDataFormat.spr_u203B_;
            com.spire.presentation.ActiveSlide recoveredValue61 = ((com.spire.presentation.packages.sprebca)(recoveredValue4)).getParent();
            com.spire.presentation.Theme recoveredValue62 = ((com.spire.presentation.ActiveSlide)(recoveredValue61)).getTheme();
            com.spire.presentation.drawing.ColorScheme recoveredValue63 = ((com.spire.presentation.Theme)(recoveredValue62)).getColorScheme();
            com.spire.presentation.drawing.ColorFormat recoveredValue64 = ((com.spire.presentation.drawing.ColorScheme)(recoveredValue63)).getDark1();
            com.spire.presentation.packages.sprmqja recoveredValue65 = ((com.spire.presentation.drawing.ColorFormat)(recoveredValue64)).spr_u2121__u2539_();
            ((java.lang.Object[])(recoveredValue60))[1] = recoveredValue65;
            com.spire.presentation.packages.sprmqja[] recoveredValue66 = com.spire.presentation.charts.entity.ChartSeriesDataFormat.spr_u203B_;
            com.spire.presentation.ActiveSlide recoveredValue67 = ((com.spire.presentation.packages.sprebca)(recoveredValue4)).getParent();
            com.spire.presentation.Theme recoveredValue68 = ((com.spire.presentation.ActiveSlide)(recoveredValue67)).getTheme();
            com.spire.presentation.drawing.ColorScheme recoveredValue69 = ((com.spire.presentation.Theme)(recoveredValue68)).getColorScheme();
            com.spire.presentation.drawing.ColorFormat recoveredValue70 = ((com.spire.presentation.drawing.ColorScheme)(recoveredValue69)).getLight2();
            com.spire.presentation.packages.sprmqja recoveredValue71 = ((com.spire.presentation.drawing.ColorFormat)(recoveredValue70)).spr_u2121__u2539_();
            ((java.lang.Object[])(recoveredValue66))[2] = recoveredValue71;
            com.spire.presentation.packages.sprmqja[] recoveredValue72 = com.spire.presentation.charts.entity.ChartSeriesDataFormat.spr_u203B_;
            com.spire.presentation.ActiveSlide recoveredValue73 = ((com.spire.presentation.packages.sprebca)(recoveredValue4)).getParent();
            com.spire.presentation.Theme recoveredValue74 = ((com.spire.presentation.ActiveSlide)(recoveredValue73)).getTheme();
            com.spire.presentation.drawing.ColorScheme recoveredValue75 = ((com.spire.presentation.Theme)(recoveredValue74)).getColorScheme();
            com.spire.presentation.drawing.ColorFormat recoveredValue76 = ((com.spire.presentation.drawing.ColorScheme)(recoveredValue75)).getDark2();
            com.spire.presentation.packages.sprmqja recoveredValue77 = ((com.spire.presentation.drawing.ColorFormat)(recoveredValue76)).spr_u2121__u2539_();
            ((java.lang.Object[])(recoveredValue72))[3] = recoveredValue77;
            com.spire.presentation.packages.sprmqja[] recoveredValue78 = com.spire.presentation.charts.entity.ChartSeriesDataFormat.spr_u203B_;
            com.spire.presentation.ActiveSlide recoveredValue79 = ((com.spire.presentation.packages.sprebca)(recoveredValue4)).getParent();
            com.spire.presentation.Theme recoveredValue80 = ((com.spire.presentation.ActiveSlide)(recoveredValue79)).getTheme();
            com.spire.presentation.drawing.ColorScheme recoveredValue81 = ((com.spire.presentation.Theme)(recoveredValue80)).getColorScheme();
            com.spire.presentation.drawing.ColorFormat recoveredValue82 = ((com.spire.presentation.drawing.ColorScheme)(recoveredValue81)).getAccent1();
            com.spire.presentation.packages.sprmqja recoveredValue83 = ((com.spire.presentation.drawing.ColorFormat)(recoveredValue82)).spr_u2121__u2539_();
            ((java.lang.Object[])(recoveredValue78))[4] = recoveredValue83;
            com.spire.presentation.packages.sprmqja[] recoveredValue84 = com.spire.presentation.charts.entity.ChartSeriesDataFormat.spr_u203B_;
            com.spire.presentation.ActiveSlide recoveredValue85 = ((com.spire.presentation.packages.sprebca)(recoveredValue4)).getParent();
            com.spire.presentation.Theme recoveredValue86 = ((com.spire.presentation.ActiveSlide)(recoveredValue85)).getTheme();
            com.spire.presentation.drawing.ColorScheme recoveredValue87 = ((com.spire.presentation.Theme)(recoveredValue86)).getColorScheme();
            com.spire.presentation.drawing.ColorFormat recoveredValue88 = ((com.spire.presentation.drawing.ColorScheme)(recoveredValue87)).getAccent2();
            com.spire.presentation.packages.sprmqja recoveredValue89 = ((com.spire.presentation.drawing.ColorFormat)(recoveredValue88)).spr_u2121__u2539_();
            ((java.lang.Object[])(recoveredValue84))[5] = recoveredValue89;
            com.spire.presentation.packages.sprmqja[] recoveredValue90 = com.spire.presentation.charts.entity.ChartSeriesDataFormat.spr_u203B_;
            com.spire.presentation.ActiveSlide recoveredValue91 = ((com.spire.presentation.packages.sprebca)(recoveredValue4)).getParent();
            com.spire.presentation.Theme recoveredValue92 = ((com.spire.presentation.ActiveSlide)(recoveredValue91)).getTheme();
            com.spire.presentation.drawing.ColorScheme recoveredValue93 = ((com.spire.presentation.Theme)(recoveredValue92)).getColorScheme();
            com.spire.presentation.drawing.ColorFormat recoveredValue94 = ((com.spire.presentation.drawing.ColorScheme)(recoveredValue93)).getAccent3();
            com.spire.presentation.packages.sprmqja recoveredValue95 = ((com.spire.presentation.drawing.ColorFormat)(recoveredValue94)).spr_u2121__u2539_();
            ((java.lang.Object[])(recoveredValue90))[6] = recoveredValue95;
            com.spire.presentation.packages.sprmqja[] recoveredValue96 = com.spire.presentation.charts.entity.ChartSeriesDataFormat.spr_u203B_;
            com.spire.presentation.ActiveSlide recoveredValue97 = ((com.spire.presentation.packages.sprebca)(recoveredValue4)).getParent();
            com.spire.presentation.Theme recoveredValue98 = ((com.spire.presentation.ActiveSlide)(recoveredValue97)).getTheme();
            com.spire.presentation.drawing.ColorScheme recoveredValue99 = ((com.spire.presentation.Theme)(recoveredValue98)).getColorScheme();
            com.spire.presentation.drawing.ColorFormat recoveredValue100 = ((com.spire.presentation.drawing.ColorScheme)(recoveredValue99)).getAccent4();
            com.spire.presentation.packages.sprmqja recoveredValue101 = ((com.spire.presentation.drawing.ColorFormat)(recoveredValue100)).spr_u2121__u2539_();
            ((java.lang.Object[])(recoveredValue96))[7] = recoveredValue101;
            com.spire.presentation.packages.sprmqja[] recoveredValue102 = com.spire.presentation.charts.entity.ChartSeriesDataFormat.spr_u203B_;
            com.spire.presentation.ActiveSlide recoveredValue103 = ((com.spire.presentation.packages.sprebca)(recoveredValue4)).getParent();
            com.spire.presentation.Theme recoveredValue104 = ((com.spire.presentation.ActiveSlide)(recoveredValue103)).getTheme();
            com.spire.presentation.drawing.ColorScheme recoveredValue105 = ((com.spire.presentation.Theme)(recoveredValue104)).getColorScheme();
            com.spire.presentation.drawing.ColorFormat recoveredValue106 = ((com.spire.presentation.drawing.ColorScheme)(recoveredValue105)).getAccent5();
            com.spire.presentation.packages.sprmqja recoveredValue107 = ((com.spire.presentation.drawing.ColorFormat)(recoveredValue106)).spr_u2121__u2539_();
            ((java.lang.Object[])(recoveredValue102))[8] = recoveredValue107;
            com.spire.presentation.packages.sprmqja[] recoveredValue108 = com.spire.presentation.charts.entity.ChartSeriesDataFormat.spr_u203B_;
            com.spire.presentation.ActiveSlide recoveredValue109 = ((com.spire.presentation.packages.sprebca)(recoveredValue4)).getParent();
            com.spire.presentation.Theme recoveredValue110 = ((com.spire.presentation.ActiveSlide)(recoveredValue109)).getTheme();
            com.spire.presentation.drawing.ColorScheme recoveredValue111 = ((com.spire.presentation.Theme)(recoveredValue110)).getColorScheme();
            com.spire.presentation.drawing.ColorFormat recoveredValue112 = ((com.spire.presentation.drawing.ColorScheme)(recoveredValue111)).getAccent6();
            com.spire.presentation.packages.sprmqja recoveredValue113 = ((com.spire.presentation.drawing.ColorFormat)(recoveredValue112)).spr_u2121__u2539_();
            ((java.lang.Object[])(recoveredValue108))[9] = recoveredValue113;
            com.spire.presentation.packages.sprmqja[] recoveredValue114 = com.spire.presentation.charts.entity.ChartSeriesDataFormat.spr_u203B_;
            com.spire.presentation.ActiveSlide recoveredValue115 = ((com.spire.presentation.packages.sprebca)(recoveredValue4)).getParent();
            com.spire.presentation.Theme recoveredValue116 = ((com.spire.presentation.ActiveSlide)(recoveredValue115)).getTheme();
            com.spire.presentation.drawing.ColorScheme recoveredValue117 = ((com.spire.presentation.Theme)(recoveredValue116)).getColorScheme();
            com.spire.presentation.drawing.ColorFormat recoveredValue118 = ((com.spire.presentation.drawing.ColorScheme)(recoveredValue117)).getHyperlinkColor();
            com.spire.presentation.packages.sprmqja recoveredValue119 = ((com.spire.presentation.drawing.ColorFormat)(recoveredValue118)).spr_u2121__u2539_();
            ((java.lang.Object[])(recoveredValue114))[10] = recoveredValue119;
            com.spire.presentation.packages.sprmqja[] recoveredValue120 = com.spire.presentation.charts.entity.ChartSeriesDataFormat.spr_u203B_;
            com.spire.presentation.ActiveSlide recoveredValue121 = ((com.spire.presentation.packages.sprebca)(recoveredValue4)).getParent();
            com.spire.presentation.Theme recoveredValue122 = ((com.spire.presentation.ActiveSlide)(recoveredValue121)).getTheme();
            com.spire.presentation.drawing.ColorScheme recoveredValue123 = ((com.spire.presentation.Theme)(recoveredValue122)).getColorScheme();
            com.spire.presentation.drawing.ColorFormat recoveredValue124 = ((com.spire.presentation.drawing.ColorScheme)(recoveredValue123)).getFollowedHyperlink();
            com.spire.presentation.packages.sprmqja recoveredValue125 = ((com.spire.presentation.drawing.ColorFormat)(recoveredValue124)).spr_u2121__u2539_();
            ((java.lang.Object[])(recoveredValue120))[11] = recoveredValue125;
            com.spire.presentation.packages.sprmqja[] recoveredValue126 = com.spire.presentation.charts.entity.ChartSeriesDataFormat.spr_u203B_;
            ((com.spire.presentation.packages.sprnrba)(recoveredValue2)).spr_u2538__u2026_((com.spire.presentation.packages.sprmqja[])(recoveredValue126));
            int recoveredValue180;
            tryExitrecoveredValue127: {
      try {
               com.spire.presentation.collections.ChartSeriesFormatCollection recoveredValue128 = ((com.spire.presentation.packages.sprebca)(recoveredValue4)).getSeries();
               int recoveredValue129 = ((com.spire.presentation.collections.ChartSeriesFormatCollection)(recoveredValue128)).size();
               int recoveredValue130 = recoveredValue129;
               com.spire.presentation.packages.sprmqja[] recoveredValue131 = ((com.spire.presentation.packages.sprnrba)(recoveredValue2)).spr_u233C__u2109_((int)(2), (int)(recoveredValue130));
               com.spire.presentation.charts.entity.ChartSeriesDataFormat.spr_u2020_ = recoveredValue131;
               recoveredValue180 = (int)(recoveredValue130);
               break tryExitrecoveredValue127;
            } catch (java.lang.Exception recoveredValue133) {
               java.io.PrintStream recoveredValue134 = java.lang.System.out;
               java.lang.String recoveredValue135 = "\u000e2=w=?,w*8<9=w&1i$,% 2:w!6:w:8$2i2;%&%";
               java.lang.String recoveredValue136 = com.spire.presentation.packages.sprjyy.spr_u2156__u201C_((java.lang.String)(recoveredValue135));
               ((java.io.PrintStream)(recoveredValue134)).print((java.lang.String)(recoveredValue136));
               com.spire.presentation.charts.entity.ChartEffectFormat recoveredValue137 = ((com.spire.presentation.charts.entity.ChartSeriesDataFormat)(this)).spr_u215A__u3020_();
               com.spire.presentation.drawing.FillFormat recoveredValue138 = ((com.spire.presentation.charts.entity.ChartEffectFormat)(recoveredValue137)).getFill();
               com.spire.presentation.drawing.FillFormatType recoveredValue139 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue138)).getFillType();
               com.spire.presentation.drawing.FillFormatType recoveredValue140 = com.spire.presentation.drawing.FillFormatType.UN_DEFINED;
               if (!(((java.lang.Object)(recoveredValue139)) == ((java.lang.Object)(recoveredValue140)))) {
                  com.spire.presentation.charts.entity.ChartEffectFormat recoveredValue141 = ((com.spire.presentation.charts.entity.ChartSeriesDataFormat)(this)).spr_u215A__u3020_();
                  com.spire.presentation.drawing.FillFormat recoveredValue142 = ((com.spire.presentation.charts.entity.ChartEffectFormat)(recoveredValue141)).getFill();
                  com.spire.presentation.drawing.ColorFormat recoveredValue143 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue142)).getSolidColor();
                  com.spire.presentation.drawing.SchemeColor recoveredValue144 = ((com.spire.presentation.drawing.ColorFormat)(recoveredValue143)).getSchemeColor();
                  com.spire.presentation.drawing.SchemeColor recoveredValue145 = com.spire.presentation.drawing.SchemeColor.NONE;
                  if (((java.lang.Object)(recoveredValue144)) == ((java.lang.Object)(recoveredValue145))) {
                     return;
                  } else {
                     return;
                  }
               }
               int recoveredValue146 = ((com.spire.presentation.charts.entity.ChartSeriesDataFormat)(this)).spr_u00A9_;
               com.spire.presentation.packages.sprmqja[] recoveredValue147 = com.spire.presentation.charts.entity.ChartSeriesDataFormat.spr_u2020_;
               int recoveredValue148 = recoveredValue147.length;
               if (recoveredValue146 < recoveredValue148) {
                  int recoveredValue149 = ((com.spire.presentation.charts.entity.ChartSeriesDataFormat)(this)).spr_u00A9_;
                  com.spire.presentation.packages.sprmqja[] recoveredValue150 = com.spire.presentation.charts.entity.ChartSeriesDataFormat.spr_u2020_;
                  int recoveredValue151 = recoveredValue150.length;
                  if (recoveredValue149 >= recoveredValue151) {
                     return;
                  } else {
                     com.spire.presentation.charts.entity.ChartEffectFormat recoveredValue152 = ((com.spire.presentation.charts.entity.ChartSeriesDataFormat)(this)).spr_u215A__u3020_();
                     com.spire.presentation.drawing.FillFormat recoveredValue153 = ((com.spire.presentation.charts.entity.ChartEffectFormat)(recoveredValue152)).getFill();
                     com.spire.presentation.drawing.ColorFormat recoveredValue154 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue153)).getSolidColor();
                     com.spire.presentation.packages.sprmqja[] recoveredValue155 = com.spire.presentation.charts.entity.ChartSeriesDataFormat.spr_u2020_;
                     int recoveredValue156 = ((com.spire.presentation.charts.entity.ChartSeriesDataFormat)(this)).spr_u00A9_;
                     com.spire.presentation.packages.sprmqja recoveredValue157 = recoveredValue155[recoveredValue156];
                     ((com.spire.presentation.drawing.ColorFormat)(recoveredValue154)).spr_u25A9__u00A7_((com.spire.presentation.packages.sprmqja)(recoveredValue157));
                     return;
                  }
               } else {
                  int recoveredValue158 = ((com.spire.presentation.charts.entity.ChartSeriesDataFormat)(this)).spr_u00A9_;
                  com.spire.presentation.packages.sprmqja[] recoveredValue159 = com.spire.presentation.charts.entity.ChartSeriesDataFormat.spr_u2020_;
                  int recoveredValue160 = recoveredValue159.length;
                  int recoveredValue161 = (2 * recoveredValue160);
                  if (!(recoveredValue158 >= recoveredValue161)) {
                     com.spire.presentation.charts.entity.ChartEffectFormat recoveredValue162 = ((com.spire.presentation.charts.entity.ChartSeriesDataFormat)(this)).spr_u215A__u3020_();
                     com.spire.presentation.drawing.FillFormat recoveredValue163 = ((com.spire.presentation.charts.entity.ChartEffectFormat)(recoveredValue162)).getFill();
                     com.spire.presentation.drawing.ColorFormat recoveredValue164 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue163)).getSolidColor();
                     com.spire.presentation.packages.sprmqja[] recoveredValue165 = com.spire.presentation.charts.entity.ChartSeriesDataFormat.spr_u2020_;
                     int recoveredValue166 = ((com.spire.presentation.charts.entity.ChartSeriesDataFormat)(this)).spr_u00A9_;
                     com.spire.presentation.packages.sprmqja[] recoveredValue167 = com.spire.presentation.charts.entity.ChartSeriesDataFormat.spr_u2020_;
                     int recoveredValue168 = recoveredValue167.length;
                     int recoveredValue169 = (recoveredValue166 - recoveredValue168);
                     com.spire.presentation.packages.sprmqja recoveredValue170 = recoveredValue165[recoveredValue169];
                     ((com.spire.presentation.drawing.ColorFormat)(recoveredValue164)).spr_u25A9__u00A7_((com.spire.presentation.packages.sprmqja)(recoveredValue170));
                     return;
                  }
                  int recoveredValue171 = ((com.spire.presentation.charts.entity.ChartSeriesDataFormat)(this)).spr_u00A9_;
                  com.spire.presentation.packages.sprmqja[] recoveredValue172 = com.spire.presentation.charts.entity.ChartSeriesDataFormat.spr_u2020_;
                  int recoveredValue173 = recoveredValue172.length;
                  if (recoveredValue171 >= recoveredValue173) {
                     return;
                  } else {
                     com.spire.presentation.charts.entity.ChartEffectFormat recoveredValue174 = ((com.spire.presentation.charts.entity.ChartSeriesDataFormat)(this)).spr_u215A__u3020_();
                     com.spire.presentation.drawing.FillFormat recoveredValue175 = ((com.spire.presentation.charts.entity.ChartEffectFormat)(recoveredValue174)).getFill();
                     com.spire.presentation.drawing.ColorFormat recoveredValue176 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue175)).getSolidColor();
                     com.spire.presentation.packages.sprmqja[] recoveredValue177 = com.spire.presentation.charts.entity.ChartSeriesDataFormat.spr_u2020_;
                     int recoveredValue178 = ((com.spire.presentation.charts.entity.ChartSeriesDataFormat)(this)).spr_u00A9_;
                     com.spire.presentation.packages.sprmqja recoveredValue179 = recoveredValue177[recoveredValue178];
                     ((com.spire.presentation.drawing.ColorFormat)(recoveredValue176)).spr_u25A9__u00A7_((com.spire.presentation.packages.sprmqja)(recoveredValue179));
                     return;
                  }
               }
            }
            }
            com.spire.presentation.charts.entity.ChartEffectFormat recoveredValue181 = ((com.spire.presentation.charts.entity.ChartSeriesDataFormat)(this)).spr_u215A__u3020_();
            com.spire.presentation.drawing.FillFormat recoveredValue182 = ((com.spire.presentation.charts.entity.ChartEffectFormat)(recoveredValue181)).getFill();
            com.spire.presentation.drawing.FillFormatType recoveredValue183 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue182)).getFillType();
            com.spire.presentation.drawing.FillFormatType recoveredValue184 = com.spire.presentation.drawing.FillFormatType.UN_DEFINED;
            if (!(((java.lang.Object)(recoveredValue183)) == ((java.lang.Object)(recoveredValue184)))) {
               com.spire.presentation.charts.entity.ChartEffectFormat recoveredValue185 = ((com.spire.presentation.charts.entity.ChartSeriesDataFormat)(this)).spr_u215A__u3020_();
               com.spire.presentation.drawing.FillFormat recoveredValue186 = ((com.spire.presentation.charts.entity.ChartEffectFormat)(recoveredValue185)).getFill();
               com.spire.presentation.drawing.ColorFormat recoveredValue187 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue186)).getSolidColor();
               com.spire.presentation.drawing.SchemeColor recoveredValue188 = ((com.spire.presentation.drawing.ColorFormat)(recoveredValue187)).getSchemeColor();
               com.spire.presentation.drawing.SchemeColor recoveredValue189 = com.spire.presentation.drawing.SchemeColor.NONE;
               if (((java.lang.Object)(recoveredValue188)) == ((java.lang.Object)(recoveredValue189))) {
                  return;
               } else {
                  return;
               }
            }
            int recoveredValue190 = ((com.spire.presentation.charts.entity.ChartSeriesDataFormat)(this)).spr_u00A9_;
            com.spire.presentation.packages.sprmqja[] recoveredValue191 = com.spire.presentation.charts.entity.ChartSeriesDataFormat.spr_u2020_;
            int recoveredValue192 = recoveredValue191.length;
            if (recoveredValue190 < recoveredValue192) {
               int recoveredValue193 = ((com.spire.presentation.charts.entity.ChartSeriesDataFormat)(this)).spr_u00A9_;
               com.spire.presentation.packages.sprmqja[] recoveredValue194 = com.spire.presentation.charts.entity.ChartSeriesDataFormat.spr_u2020_;
               int recoveredValue195 = recoveredValue194.length;
               if (recoveredValue193 >= recoveredValue195) {
                  return;
               } else {
                  com.spire.presentation.charts.entity.ChartEffectFormat recoveredValue196 = ((com.spire.presentation.charts.entity.ChartSeriesDataFormat)(this)).spr_u215A__u3020_();
                  com.spire.presentation.drawing.FillFormat recoveredValue197 = ((com.spire.presentation.charts.entity.ChartEffectFormat)(recoveredValue196)).getFill();
                  com.spire.presentation.drawing.ColorFormat recoveredValue198 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue197)).getSolidColor();
                  com.spire.presentation.packages.sprmqja[] recoveredValue199 = com.spire.presentation.charts.entity.ChartSeriesDataFormat.spr_u2020_;
                  int recoveredValue200 = ((com.spire.presentation.charts.entity.ChartSeriesDataFormat)(this)).spr_u00A9_;
                  com.spire.presentation.packages.sprmqja recoveredValue201 = recoveredValue199[recoveredValue200];
                  ((com.spire.presentation.drawing.ColorFormat)(recoveredValue198)).spr_u25A9__u00A7_((com.spire.presentation.packages.sprmqja)(recoveredValue201));
                  return;
               }
            } else {
               int recoveredValue202 = ((com.spire.presentation.charts.entity.ChartSeriesDataFormat)(this)).spr_u00A9_;
               com.spire.presentation.packages.sprmqja[] recoveredValue203 = com.spire.presentation.charts.entity.ChartSeriesDataFormat.spr_u2020_;
               int recoveredValue204 = recoveredValue203.length;
               int recoveredValue205 = (2 * recoveredValue204);
               if (!(recoveredValue202 >= recoveredValue205)) {
                  com.spire.presentation.charts.entity.ChartEffectFormat recoveredValue206 = ((com.spire.presentation.charts.entity.ChartSeriesDataFormat)(this)).spr_u215A__u3020_();
                  com.spire.presentation.drawing.FillFormat recoveredValue207 = ((com.spire.presentation.charts.entity.ChartEffectFormat)(recoveredValue206)).getFill();
                  com.spire.presentation.drawing.ColorFormat recoveredValue208 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue207)).getSolidColor();
                  com.spire.presentation.packages.sprmqja[] recoveredValue209 = com.spire.presentation.charts.entity.ChartSeriesDataFormat.spr_u2020_;
                  int recoveredValue210 = ((com.spire.presentation.charts.entity.ChartSeriesDataFormat)(this)).spr_u00A9_;
                  com.spire.presentation.packages.sprmqja[] recoveredValue211 = com.spire.presentation.charts.entity.ChartSeriesDataFormat.spr_u2020_;
                  int recoveredValue212 = recoveredValue211.length;
                  int recoveredValue213 = (recoveredValue210 - recoveredValue212);
                  com.spire.presentation.packages.sprmqja recoveredValue214 = recoveredValue209[recoveredValue213];
                  ((com.spire.presentation.drawing.ColorFormat)(recoveredValue208)).spr_u25A9__u00A7_((com.spire.presentation.packages.sprmqja)(recoveredValue214));
                  return;
               }
               int recoveredValue215 = ((com.spire.presentation.charts.entity.ChartSeriesDataFormat)(this)).spr_u00A9_;
               com.spire.presentation.packages.sprmqja[] recoveredValue216 = com.spire.presentation.charts.entity.ChartSeriesDataFormat.spr_u2020_;
               int recoveredValue217 = recoveredValue216.length;
               if (recoveredValue215 >= recoveredValue217) {
                  return;
               } else {
                  com.spire.presentation.charts.entity.ChartEffectFormat recoveredValue218 = ((com.spire.presentation.charts.entity.ChartSeriesDataFormat)(this)).spr_u215A__u3020_();
                  com.spire.presentation.drawing.FillFormat recoveredValue219 = ((com.spire.presentation.charts.entity.ChartEffectFormat)(recoveredValue218)).getFill();
                  com.spire.presentation.drawing.ColorFormat recoveredValue220 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue219)).getSolidColor();
                  com.spire.presentation.packages.sprmqja[] recoveredValue221 = com.spire.presentation.charts.entity.ChartSeriesDataFormat.spr_u2020_;
                  int recoveredValue222 = ((com.spire.presentation.charts.entity.ChartSeriesDataFormat)(this)).spr_u00A9_;
                  com.spire.presentation.packages.sprmqja recoveredValue223 = recoveredValue221[recoveredValue222];
                  ((com.spire.presentation.drawing.ColorFormat)(recoveredValue220)).spr_u25A9__u00A7_((com.spire.presentation.packages.sprmqja)(recoveredValue223));
                  return;
               }
            }
         } else {
            com.spire.presentation.packages.sprmqja[] recoveredValue224 = com.spire.presentation.charts.entity.ChartSeriesDataFormat.spr_u203B_;
            com.spire.presentation.ActiveSlide recoveredValue225 = ((com.spire.presentation.packages.sprebca)(recoveredValue4)).getParent();
            com.spire.presentation.drawing.SchemeColor recoveredValue226 = com.spire.presentation.drawing.SchemeColor.BACKGROUND_1;
            com.spire.presentation.drawing.ColorFormat recoveredValue227 = ((com.spire.presentation.ActiveSlide)(recoveredValue225)).spr_u2592__u2153_((com.spire.presentation.drawing.SchemeColor)(recoveredValue226));
            com.spire.presentation.packages.sprmqja recoveredValue228 = ((com.spire.presentation.drawing.ColorFormat)(recoveredValue227)).spr_u2121__u2539_();
            ((java.lang.Object[])(recoveredValue224))[0] = recoveredValue228;
            com.spire.presentation.packages.sprmqja[] recoveredValue229 = com.spire.presentation.charts.entity.ChartSeriesDataFormat.spr_u203B_;
            com.spire.presentation.ActiveSlide recoveredValue230 = ((com.spire.presentation.packages.sprebca)(recoveredValue4)).getParent();
            com.spire.presentation.drawing.SchemeColor recoveredValue231 = com.spire.presentation.drawing.SchemeColor.TEXT_1;
            com.spire.presentation.drawing.ColorFormat recoveredValue232 = ((com.spire.presentation.ActiveSlide)(recoveredValue230)).spr_u2592__u2153_((com.spire.presentation.drawing.SchemeColor)(recoveredValue231));
            com.spire.presentation.packages.sprmqja recoveredValue233 = ((com.spire.presentation.drawing.ColorFormat)(recoveredValue232)).spr_u2121__u2539_();
            ((java.lang.Object[])(recoveredValue229))[1] = recoveredValue233;
            com.spire.presentation.packages.sprmqja[] recoveredValue234 = com.spire.presentation.charts.entity.ChartSeriesDataFormat.spr_u203B_;
            com.spire.presentation.ActiveSlide recoveredValue235 = ((com.spire.presentation.packages.sprebca)(recoveredValue4)).getParent();
            com.spire.presentation.drawing.SchemeColor recoveredValue236 = com.spire.presentation.drawing.SchemeColor.BACKGROUND_2;
            com.spire.presentation.drawing.ColorFormat recoveredValue237 = ((com.spire.presentation.ActiveSlide)(recoveredValue235)).spr_u2592__u2153_((com.spire.presentation.drawing.SchemeColor)(recoveredValue236));
            com.spire.presentation.packages.sprmqja recoveredValue238 = ((com.spire.presentation.drawing.ColorFormat)(recoveredValue237)).spr_u2121__u2539_();
            ((java.lang.Object[])(recoveredValue234))[2] = recoveredValue238;
            com.spire.presentation.packages.sprmqja[] recoveredValue239 = com.spire.presentation.charts.entity.ChartSeriesDataFormat.spr_u203B_;
            com.spire.presentation.ActiveSlide recoveredValue240 = ((com.spire.presentation.packages.sprebca)(recoveredValue4)).getParent();
            com.spire.presentation.drawing.SchemeColor recoveredValue241 = com.spire.presentation.drawing.SchemeColor.TEXT_2;
            com.spire.presentation.drawing.ColorFormat recoveredValue242 = ((com.spire.presentation.ActiveSlide)(recoveredValue240)).spr_u2592__u2153_((com.spire.presentation.drawing.SchemeColor)(recoveredValue241));
            com.spire.presentation.packages.sprmqja recoveredValue243 = ((com.spire.presentation.drawing.ColorFormat)(recoveredValue242)).spr_u2121__u2539_();
            ((java.lang.Object[])(recoveredValue239))[3] = recoveredValue243;
            com.spire.presentation.packages.sprmqja[] recoveredValue244 = com.spire.presentation.charts.entity.ChartSeriesDataFormat.spr_u203B_;
            com.spire.presentation.ActiveSlide recoveredValue245 = ((com.spire.presentation.packages.sprebca)(recoveredValue4)).getParent();
            com.spire.presentation.drawing.SchemeColor recoveredValue246 = com.spire.presentation.drawing.SchemeColor.ACCENT_1;
            com.spire.presentation.drawing.ColorFormat recoveredValue247 = ((com.spire.presentation.ActiveSlide)(recoveredValue245)).spr_u2592__u2153_((com.spire.presentation.drawing.SchemeColor)(recoveredValue246));
            com.spire.presentation.packages.sprmqja recoveredValue248 = ((com.spire.presentation.drawing.ColorFormat)(recoveredValue247)).spr_u2121__u2539_();
            ((java.lang.Object[])(recoveredValue244))[4] = recoveredValue248;
            com.spire.presentation.packages.sprmqja[] recoveredValue249 = com.spire.presentation.charts.entity.ChartSeriesDataFormat.spr_u203B_;
            com.spire.presentation.ActiveSlide recoveredValue250 = ((com.spire.presentation.packages.sprebca)(recoveredValue4)).getParent();
            com.spire.presentation.drawing.SchemeColor recoveredValue251 = com.spire.presentation.drawing.SchemeColor.ACCENT_2;
            com.spire.presentation.drawing.ColorFormat recoveredValue252 = ((com.spire.presentation.ActiveSlide)(recoveredValue250)).spr_u2592__u2153_((com.spire.presentation.drawing.SchemeColor)(recoveredValue251));
            com.spire.presentation.packages.sprmqja recoveredValue253 = ((com.spire.presentation.drawing.ColorFormat)(recoveredValue252)).spr_u2121__u2539_();
            ((java.lang.Object[])(recoveredValue249))[5] = recoveredValue253;
            com.spire.presentation.packages.sprmqja[] recoveredValue254 = com.spire.presentation.charts.entity.ChartSeriesDataFormat.spr_u203B_;
            com.spire.presentation.ActiveSlide recoveredValue255 = ((com.spire.presentation.packages.sprebca)(recoveredValue4)).getParent();
            com.spire.presentation.drawing.SchemeColor recoveredValue256 = com.spire.presentation.drawing.SchemeColor.ACCENT_3;
            com.spire.presentation.drawing.ColorFormat recoveredValue257 = ((com.spire.presentation.ActiveSlide)(recoveredValue255)).spr_u2592__u2153_((com.spire.presentation.drawing.SchemeColor)(recoveredValue256));
            com.spire.presentation.packages.sprmqja recoveredValue258 = ((com.spire.presentation.drawing.ColorFormat)(recoveredValue257)).spr_u2121__u2539_();
            ((java.lang.Object[])(recoveredValue254))[6] = recoveredValue258;
            com.spire.presentation.packages.sprmqja[] recoveredValue259 = com.spire.presentation.charts.entity.ChartSeriesDataFormat.spr_u203B_;
            com.spire.presentation.ActiveSlide recoveredValue260 = ((com.spire.presentation.packages.sprebca)(recoveredValue4)).getParent();
            com.spire.presentation.drawing.SchemeColor recoveredValue261 = com.spire.presentation.drawing.SchemeColor.ACCENT_4;
            com.spire.presentation.drawing.ColorFormat recoveredValue262 = ((com.spire.presentation.ActiveSlide)(recoveredValue260)).spr_u2592__u2153_((com.spire.presentation.drawing.SchemeColor)(recoveredValue261));
            com.spire.presentation.packages.sprmqja recoveredValue263 = ((com.spire.presentation.drawing.ColorFormat)(recoveredValue262)).spr_u2121__u2539_();
            ((java.lang.Object[])(recoveredValue259))[7] = recoveredValue263;
            com.spire.presentation.packages.sprmqja[] recoveredValue264 = com.spire.presentation.charts.entity.ChartSeriesDataFormat.spr_u203B_;
            com.spire.presentation.ActiveSlide recoveredValue265 = ((com.spire.presentation.packages.sprebca)(recoveredValue4)).getParent();
            com.spire.presentation.drawing.SchemeColor recoveredValue266 = com.spire.presentation.drawing.SchemeColor.ACCENT_5;
            com.spire.presentation.drawing.ColorFormat recoveredValue267 = ((com.spire.presentation.ActiveSlide)(recoveredValue265)).spr_u2592__u2153_((com.spire.presentation.drawing.SchemeColor)(recoveredValue266));
            com.spire.presentation.packages.sprmqja recoveredValue268 = ((com.spire.presentation.drawing.ColorFormat)(recoveredValue267)).spr_u2121__u2539_();
            ((java.lang.Object[])(recoveredValue264))[8] = recoveredValue268;
            com.spire.presentation.packages.sprmqja[] recoveredValue269 = com.spire.presentation.charts.entity.ChartSeriesDataFormat.spr_u203B_;
            com.spire.presentation.ActiveSlide recoveredValue270 = ((com.spire.presentation.packages.sprebca)(recoveredValue4)).getParent();
            com.spire.presentation.drawing.SchemeColor recoveredValue271 = com.spire.presentation.drawing.SchemeColor.ACCENT_6;
            com.spire.presentation.drawing.ColorFormat recoveredValue272 = ((com.spire.presentation.ActiveSlide)(recoveredValue270)).spr_u2592__u2153_((com.spire.presentation.drawing.SchemeColor)(recoveredValue271));
            com.spire.presentation.packages.sprmqja recoveredValue273 = ((com.spire.presentation.drawing.ColorFormat)(recoveredValue272)).spr_u2121__u2539_();
            ((java.lang.Object[])(recoveredValue269))[9] = recoveredValue273;
            com.spire.presentation.packages.sprmqja[] recoveredValue274 = com.spire.presentation.charts.entity.ChartSeriesDataFormat.spr_u203B_;
            com.spire.presentation.ActiveSlide recoveredValue275 = ((com.spire.presentation.packages.sprebca)(recoveredValue4)).getParent();
            com.spire.presentation.drawing.SchemeColor recoveredValue276 = com.spire.presentation.drawing.SchemeColor.HYPERLINK;
            com.spire.presentation.drawing.ColorFormat recoveredValue277 = ((com.spire.presentation.ActiveSlide)(recoveredValue275)).spr_u2592__u2153_((com.spire.presentation.drawing.SchemeColor)(recoveredValue276));
            com.spire.presentation.packages.sprmqja recoveredValue278 = ((com.spire.presentation.drawing.ColorFormat)(recoveredValue277)).spr_u2121__u2539_();
            ((java.lang.Object[])(recoveredValue274))[10] = recoveredValue278;
            com.spire.presentation.packages.sprmqja[] recoveredValue279 = com.spire.presentation.charts.entity.ChartSeriesDataFormat.spr_u203B_;
            com.spire.presentation.ActiveSlide recoveredValue280 = ((com.spire.presentation.packages.sprebca)(recoveredValue4)).getParent();
            com.spire.presentation.drawing.SchemeColor recoveredValue281 = com.spire.presentation.drawing.SchemeColor.FOLLOWED_HYPERLINK;
            com.spire.presentation.drawing.ColorFormat recoveredValue282 = ((com.spire.presentation.ActiveSlide)(recoveredValue280)).spr_u2592__u2153_((com.spire.presentation.drawing.SchemeColor)(recoveredValue281));
            com.spire.presentation.packages.sprmqja recoveredValue283 = ((com.spire.presentation.drawing.ColorFormat)(recoveredValue282)).spr_u2121__u2539_();
            ((java.lang.Object[])(recoveredValue279))[11] = recoveredValue283;
            com.spire.presentation.packages.sprmqja[] recoveredValue284 = com.spire.presentation.charts.entity.ChartSeriesDataFormat.spr_u203B_;
            ((com.spire.presentation.packages.sprnrba)(recoveredValue2)).spr_u2538__u2026_((com.spire.presentation.packages.sprmqja[])(recoveredValue284));
            int recoveredValue338;
            tryExitrecoveredValue285: {
      try {
               com.spire.presentation.collections.ChartSeriesFormatCollection recoveredValue286 = ((com.spire.presentation.packages.sprebca)(recoveredValue4)).getSeries();
               int recoveredValue287 = ((com.spire.presentation.collections.ChartSeriesFormatCollection)(recoveredValue286)).size();
               int recoveredValue288 = recoveredValue287;
               com.spire.presentation.packages.sprmqja[] recoveredValue289 = ((com.spire.presentation.packages.sprnrba)(recoveredValue2)).spr_u233C__u2109_((int)(2), (int)(recoveredValue288));
               com.spire.presentation.charts.entity.ChartSeriesDataFormat.spr_u2020_ = recoveredValue289;
               recoveredValue338 = (int)(recoveredValue288);
               break tryExitrecoveredValue285;
            } catch (java.lang.Exception recoveredValue291) {
               java.io.PrintStream recoveredValue292 = java.lang.System.out;
               java.lang.String recoveredValue293 = "\u000e2=w=?,w*8<9=w&1i$,% 2:w!6:w:8$2i2;%&%";
               java.lang.String recoveredValue294 = com.spire.presentation.packages.sprjyy.spr_u2156__u201C_((java.lang.String)(recoveredValue293));
               ((java.io.PrintStream)(recoveredValue292)).print((java.lang.String)(recoveredValue294));
               com.spire.presentation.charts.entity.ChartEffectFormat recoveredValue295 = ((com.spire.presentation.charts.entity.ChartSeriesDataFormat)(this)).spr_u215A__u3020_();
               com.spire.presentation.drawing.FillFormat recoveredValue296 = ((com.spire.presentation.charts.entity.ChartEffectFormat)(recoveredValue295)).getFill();
               com.spire.presentation.drawing.FillFormatType recoveredValue297 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue296)).getFillType();
               com.spire.presentation.drawing.FillFormatType recoveredValue298 = com.spire.presentation.drawing.FillFormatType.UN_DEFINED;
               if (!(((java.lang.Object)(recoveredValue297)) == ((java.lang.Object)(recoveredValue298)))) {
                  com.spire.presentation.charts.entity.ChartEffectFormat recoveredValue299 = ((com.spire.presentation.charts.entity.ChartSeriesDataFormat)(this)).spr_u215A__u3020_();
                  com.spire.presentation.drawing.FillFormat recoveredValue300 = ((com.spire.presentation.charts.entity.ChartEffectFormat)(recoveredValue299)).getFill();
                  com.spire.presentation.drawing.ColorFormat recoveredValue301 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue300)).getSolidColor();
                  com.spire.presentation.drawing.SchemeColor recoveredValue302 = ((com.spire.presentation.drawing.ColorFormat)(recoveredValue301)).getSchemeColor();
                  com.spire.presentation.drawing.SchemeColor recoveredValue303 = com.spire.presentation.drawing.SchemeColor.NONE;
                  if (((java.lang.Object)(recoveredValue302)) == ((java.lang.Object)(recoveredValue303))) {
                     return;
                  } else {
                     return;
                  }
               }
               int recoveredValue304 = ((com.spire.presentation.charts.entity.ChartSeriesDataFormat)(this)).spr_u00A9_;
               com.spire.presentation.packages.sprmqja[] recoveredValue305 = com.spire.presentation.charts.entity.ChartSeriesDataFormat.spr_u2020_;
               int recoveredValue306 = recoveredValue305.length;
               if (recoveredValue304 < recoveredValue306) {
                  int recoveredValue307 = ((com.spire.presentation.charts.entity.ChartSeriesDataFormat)(this)).spr_u00A9_;
                  com.spire.presentation.packages.sprmqja[] recoveredValue308 = com.spire.presentation.charts.entity.ChartSeriesDataFormat.spr_u2020_;
                  int recoveredValue309 = recoveredValue308.length;
                  if (recoveredValue307 >= recoveredValue309) {
                     return;
                  } else {
                     com.spire.presentation.charts.entity.ChartEffectFormat recoveredValue310 = ((com.spire.presentation.charts.entity.ChartSeriesDataFormat)(this)).spr_u215A__u3020_();
                     com.spire.presentation.drawing.FillFormat recoveredValue311 = ((com.spire.presentation.charts.entity.ChartEffectFormat)(recoveredValue310)).getFill();
                     com.spire.presentation.drawing.ColorFormat recoveredValue312 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue311)).getSolidColor();
                     com.spire.presentation.packages.sprmqja[] recoveredValue313 = com.spire.presentation.charts.entity.ChartSeriesDataFormat.spr_u2020_;
                     int recoveredValue314 = ((com.spire.presentation.charts.entity.ChartSeriesDataFormat)(this)).spr_u00A9_;
                     com.spire.presentation.packages.sprmqja recoveredValue315 = recoveredValue313[recoveredValue314];
                     ((com.spire.presentation.drawing.ColorFormat)(recoveredValue312)).spr_u25A9__u00A7_((com.spire.presentation.packages.sprmqja)(recoveredValue315));
                     return;
                  }
               } else {
                  int recoveredValue316 = ((com.spire.presentation.charts.entity.ChartSeriesDataFormat)(this)).spr_u00A9_;
                  com.spire.presentation.packages.sprmqja[] recoveredValue317 = com.spire.presentation.charts.entity.ChartSeriesDataFormat.spr_u2020_;
                  int recoveredValue318 = recoveredValue317.length;
                  int recoveredValue319 = (2 * recoveredValue318);
                  if (!(recoveredValue316 >= recoveredValue319)) {
                     com.spire.presentation.charts.entity.ChartEffectFormat recoveredValue320 = ((com.spire.presentation.charts.entity.ChartSeriesDataFormat)(this)).spr_u215A__u3020_();
                     com.spire.presentation.drawing.FillFormat recoveredValue321 = ((com.spire.presentation.charts.entity.ChartEffectFormat)(recoveredValue320)).getFill();
                     com.spire.presentation.drawing.ColorFormat recoveredValue322 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue321)).getSolidColor();
                     com.spire.presentation.packages.sprmqja[] recoveredValue323 = com.spire.presentation.charts.entity.ChartSeriesDataFormat.spr_u2020_;
                     int recoveredValue324 = ((com.spire.presentation.charts.entity.ChartSeriesDataFormat)(this)).spr_u00A9_;
                     com.spire.presentation.packages.sprmqja[] recoveredValue325 = com.spire.presentation.charts.entity.ChartSeriesDataFormat.spr_u2020_;
                     int recoveredValue326 = recoveredValue325.length;
                     int recoveredValue327 = (recoveredValue324 - recoveredValue326);
                     com.spire.presentation.packages.sprmqja recoveredValue328 = recoveredValue323[recoveredValue327];
                     ((com.spire.presentation.drawing.ColorFormat)(recoveredValue322)).spr_u25A9__u00A7_((com.spire.presentation.packages.sprmqja)(recoveredValue328));
                     return;
                  }
                  int recoveredValue329 = ((com.spire.presentation.charts.entity.ChartSeriesDataFormat)(this)).spr_u00A9_;
                  com.spire.presentation.packages.sprmqja[] recoveredValue330 = com.spire.presentation.charts.entity.ChartSeriesDataFormat.spr_u2020_;
                  int recoveredValue331 = recoveredValue330.length;
                  if (recoveredValue329 >= recoveredValue331) {
                     return;
                  } else {
                     com.spire.presentation.charts.entity.ChartEffectFormat recoveredValue332 = ((com.spire.presentation.charts.entity.ChartSeriesDataFormat)(this)).spr_u215A__u3020_();
                     com.spire.presentation.drawing.FillFormat recoveredValue333 = ((com.spire.presentation.charts.entity.ChartEffectFormat)(recoveredValue332)).getFill();
                     com.spire.presentation.drawing.ColorFormat recoveredValue334 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue333)).getSolidColor();
                     com.spire.presentation.packages.sprmqja[] recoveredValue335 = com.spire.presentation.charts.entity.ChartSeriesDataFormat.spr_u2020_;
                     int recoveredValue336 = ((com.spire.presentation.charts.entity.ChartSeriesDataFormat)(this)).spr_u00A9_;
                     com.spire.presentation.packages.sprmqja recoveredValue337 = recoveredValue335[recoveredValue336];
                     ((com.spire.presentation.drawing.ColorFormat)(recoveredValue334)).spr_u25A9__u00A7_((com.spire.presentation.packages.sprmqja)(recoveredValue337));
                     return;
                  }
               }
            }
            }
            com.spire.presentation.charts.entity.ChartEffectFormat recoveredValue339 = ((com.spire.presentation.charts.entity.ChartSeriesDataFormat)(this)).spr_u215A__u3020_();
            com.spire.presentation.drawing.FillFormat recoveredValue340 = ((com.spire.presentation.charts.entity.ChartEffectFormat)(recoveredValue339)).getFill();
            com.spire.presentation.drawing.FillFormatType recoveredValue341 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue340)).getFillType();
            com.spire.presentation.drawing.FillFormatType recoveredValue342 = com.spire.presentation.drawing.FillFormatType.UN_DEFINED;
            if (!(((java.lang.Object)(recoveredValue341)) == ((java.lang.Object)(recoveredValue342)))) {
               com.spire.presentation.charts.entity.ChartEffectFormat recoveredValue343 = ((com.spire.presentation.charts.entity.ChartSeriesDataFormat)(this)).spr_u215A__u3020_();
               com.spire.presentation.drawing.FillFormat recoveredValue344 = ((com.spire.presentation.charts.entity.ChartEffectFormat)(recoveredValue343)).getFill();
               com.spire.presentation.drawing.ColorFormat recoveredValue345 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue344)).getSolidColor();
               com.spire.presentation.drawing.SchemeColor recoveredValue346 = ((com.spire.presentation.drawing.ColorFormat)(recoveredValue345)).getSchemeColor();
               com.spire.presentation.drawing.SchemeColor recoveredValue347 = com.spire.presentation.drawing.SchemeColor.NONE;
               if (((java.lang.Object)(recoveredValue346)) == ((java.lang.Object)(recoveredValue347))) {
                  return;
               } else {
                  return;
               }
            }
            int recoveredValue348 = ((com.spire.presentation.charts.entity.ChartSeriesDataFormat)(this)).spr_u00A9_;
            com.spire.presentation.packages.sprmqja[] recoveredValue349 = com.spire.presentation.charts.entity.ChartSeriesDataFormat.spr_u2020_;
            int recoveredValue350 = recoveredValue349.length;
            if (recoveredValue348 < recoveredValue350) {
               int recoveredValue351 = ((com.spire.presentation.charts.entity.ChartSeriesDataFormat)(this)).spr_u00A9_;
               com.spire.presentation.packages.sprmqja[] recoveredValue352 = com.spire.presentation.charts.entity.ChartSeriesDataFormat.spr_u2020_;
               int recoveredValue353 = recoveredValue352.length;
               if (recoveredValue351 >= recoveredValue353) {
                  return;
               } else {
                  com.spire.presentation.charts.entity.ChartEffectFormat recoveredValue354 = ((com.spire.presentation.charts.entity.ChartSeriesDataFormat)(this)).spr_u215A__u3020_();
                  com.spire.presentation.drawing.FillFormat recoveredValue355 = ((com.spire.presentation.charts.entity.ChartEffectFormat)(recoveredValue354)).getFill();
                  com.spire.presentation.drawing.ColorFormat recoveredValue356 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue355)).getSolidColor();
                  com.spire.presentation.packages.sprmqja[] recoveredValue357 = com.spire.presentation.charts.entity.ChartSeriesDataFormat.spr_u2020_;
                  int recoveredValue358 = ((com.spire.presentation.charts.entity.ChartSeriesDataFormat)(this)).spr_u00A9_;
                  com.spire.presentation.packages.sprmqja recoveredValue359 = recoveredValue357[recoveredValue358];
                  ((com.spire.presentation.drawing.ColorFormat)(recoveredValue356)).spr_u25A9__u00A7_((com.spire.presentation.packages.sprmqja)(recoveredValue359));
                  return;
               }
            } else {
               int recoveredValue360 = ((com.spire.presentation.charts.entity.ChartSeriesDataFormat)(this)).spr_u00A9_;
               com.spire.presentation.packages.sprmqja[] recoveredValue361 = com.spire.presentation.charts.entity.ChartSeriesDataFormat.spr_u2020_;
               int recoveredValue362 = recoveredValue361.length;
               int recoveredValue363 = (2 * recoveredValue362);
               if (!(recoveredValue360 >= recoveredValue363)) {
                  com.spire.presentation.charts.entity.ChartEffectFormat recoveredValue364 = ((com.spire.presentation.charts.entity.ChartSeriesDataFormat)(this)).spr_u215A__u3020_();
                  com.spire.presentation.drawing.FillFormat recoveredValue365 = ((com.spire.presentation.charts.entity.ChartEffectFormat)(recoveredValue364)).getFill();
                  com.spire.presentation.drawing.ColorFormat recoveredValue366 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue365)).getSolidColor();
                  com.spire.presentation.packages.sprmqja[] recoveredValue367 = com.spire.presentation.charts.entity.ChartSeriesDataFormat.spr_u2020_;
                  int recoveredValue368 = ((com.spire.presentation.charts.entity.ChartSeriesDataFormat)(this)).spr_u00A9_;
                  com.spire.presentation.packages.sprmqja[] recoveredValue369 = com.spire.presentation.charts.entity.ChartSeriesDataFormat.spr_u2020_;
                  int recoveredValue370 = recoveredValue369.length;
                  int recoveredValue371 = (recoveredValue368 - recoveredValue370);
                  com.spire.presentation.packages.sprmqja recoveredValue372 = recoveredValue367[recoveredValue371];
                  ((com.spire.presentation.drawing.ColorFormat)(recoveredValue366)).spr_u25A9__u00A7_((com.spire.presentation.packages.sprmqja)(recoveredValue372));
                  return;
               }
               int recoveredValue373 = ((com.spire.presentation.charts.entity.ChartSeriesDataFormat)(this)).spr_u00A9_;
               com.spire.presentation.packages.sprmqja[] recoveredValue374 = com.spire.presentation.charts.entity.ChartSeriesDataFormat.spr_u2020_;
               int recoveredValue375 = recoveredValue374.length;
               if (recoveredValue373 >= recoveredValue375) {
                  return;
               } else {
                  com.spire.presentation.charts.entity.ChartEffectFormat recoveredValue376 = ((com.spire.presentation.charts.entity.ChartSeriesDataFormat)(this)).spr_u215A__u3020_();
                  com.spire.presentation.drawing.FillFormat recoveredValue377 = ((com.spire.presentation.charts.entity.ChartEffectFormat)(recoveredValue376)).getFill();
                  com.spire.presentation.drawing.ColorFormat recoveredValue378 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue377)).getSolidColor();
                  com.spire.presentation.packages.sprmqja[] recoveredValue379 = com.spire.presentation.charts.entity.ChartSeriesDataFormat.spr_u2020_;
                  int recoveredValue380 = ((com.spire.presentation.charts.entity.ChartSeriesDataFormat)(this)).spr_u00A9_;
                  com.spire.presentation.packages.sprmqja recoveredValue381 = recoveredValue379[recoveredValue380];
                  ((com.spire.presentation.drawing.ColorFormat)(recoveredValue378)).spr_u25A9__u00A7_((com.spire.presentation.packages.sprmqja)(recoveredValue381));
                  return;
               }
            }
         }
      }
   }

   private void spr_u2328__u3020_() {
      com.spire.presentation.packages.sprnrba recoveredValue1 = new com.spire.presentation.packages.sprnrba();
      com.spire.presentation.packages.sprnrba recoveredValue2 = recoveredValue1;
      com.spire.presentation.packages.sprebca recoveredValue3 = ((com.spire.presentation.charts.entity.ChartSeriesDataFormat)(this)).spr_u244A_;
      com.spire.presentation.packages.sprebca recoveredValue4 = recoveredValue3;
      boolean recoveredValue5 = ((com.spire.presentation.charts.entity.ChartSeriesDataFormat)(this)).spr_u00AE_;
      if (!((recoveredValue5 ? 1 : 0) == 0)) {
         return;
      }
      com.spire.presentation.ActiveSlide recoveredValue6 = ((com.spire.presentation.packages.sprebca)(recoveredValue4)).getParent();
      com.spire.presentation.packages.sprpyq recoveredValue7 = ((com.spire.presentation.ActiveSlide)(recoveredValue6)).spr_u2528__u2587_();
      if (recoveredValue7 == null) {
         com.spire.presentation.packages.sprmqja[] recoveredValue8 = com.spire.presentation.charts.entity.ChartSeriesDataFormat.spr_u203B_;
         com.spire.presentation.ActiveSlide recoveredValue9 = ((com.spire.presentation.packages.sprebca)(recoveredValue4)).getParent();
         com.spire.presentation.Theme recoveredValue10 = ((com.spire.presentation.ActiveSlide)(recoveredValue9)).getTheme();
         com.spire.presentation.drawing.ColorScheme recoveredValue11 = ((com.spire.presentation.Theme)(recoveredValue10)).getColorScheme();
         com.spire.presentation.drawing.ColorFormat recoveredValue12 = ((com.spire.presentation.drawing.ColorScheme)(recoveredValue11)).getLight1();
         com.spire.presentation.packages.sprmqja recoveredValue13 = ((com.spire.presentation.drawing.ColorFormat)(recoveredValue12)).spr_u2121__u2539_();
         ((java.lang.Object[])(recoveredValue8))[0] = recoveredValue13;
         com.spire.presentation.packages.sprmqja[] recoveredValue14 = com.spire.presentation.charts.entity.ChartSeriesDataFormat.spr_u203B_;
         com.spire.presentation.ActiveSlide recoveredValue15 = ((com.spire.presentation.packages.sprebca)(recoveredValue4)).getParent();
         com.spire.presentation.Theme recoveredValue16 = ((com.spire.presentation.ActiveSlide)(recoveredValue15)).getTheme();
         com.spire.presentation.drawing.ColorScheme recoveredValue17 = ((com.spire.presentation.Theme)(recoveredValue16)).getColorScheme();
         com.spire.presentation.drawing.ColorFormat recoveredValue18 = ((com.spire.presentation.drawing.ColorScheme)(recoveredValue17)).getDark1();
         com.spire.presentation.packages.sprmqja recoveredValue19 = ((com.spire.presentation.drawing.ColorFormat)(recoveredValue18)).spr_u2121__u2539_();
         ((java.lang.Object[])(recoveredValue14))[1] = recoveredValue19;
         com.spire.presentation.packages.sprmqja[] recoveredValue20 = com.spire.presentation.charts.entity.ChartSeriesDataFormat.spr_u203B_;
         com.spire.presentation.ActiveSlide recoveredValue21 = ((com.spire.presentation.packages.sprebca)(recoveredValue4)).getParent();
         com.spire.presentation.Theme recoveredValue22 = ((com.spire.presentation.ActiveSlide)(recoveredValue21)).getTheme();
         com.spire.presentation.drawing.ColorScheme recoveredValue23 = ((com.spire.presentation.Theme)(recoveredValue22)).getColorScheme();
         com.spire.presentation.drawing.ColorFormat recoveredValue24 = ((com.spire.presentation.drawing.ColorScheme)(recoveredValue23)).getLight2();
         com.spire.presentation.packages.sprmqja recoveredValue25 = ((com.spire.presentation.drawing.ColorFormat)(recoveredValue24)).spr_u2121__u2539_();
         ((java.lang.Object[])(recoveredValue20))[2] = recoveredValue25;
         com.spire.presentation.packages.sprmqja[] recoveredValue26 = com.spire.presentation.charts.entity.ChartSeriesDataFormat.spr_u203B_;
         com.spire.presentation.ActiveSlide recoveredValue27 = ((com.spire.presentation.packages.sprebca)(recoveredValue4)).getParent();
         com.spire.presentation.Theme recoveredValue28 = ((com.spire.presentation.ActiveSlide)(recoveredValue27)).getTheme();
         com.spire.presentation.drawing.ColorScheme recoveredValue29 = ((com.spire.presentation.Theme)(recoveredValue28)).getColorScheme();
         com.spire.presentation.drawing.ColorFormat recoveredValue30 = ((com.spire.presentation.drawing.ColorScheme)(recoveredValue29)).getDark2();
         com.spire.presentation.packages.sprmqja recoveredValue31 = ((com.spire.presentation.drawing.ColorFormat)(recoveredValue30)).spr_u2121__u2539_();
         ((java.lang.Object[])(recoveredValue26))[3] = recoveredValue31;
         com.spire.presentation.packages.sprmqja[] recoveredValue32 = com.spire.presentation.charts.entity.ChartSeriesDataFormat.spr_u203B_;
         com.spire.presentation.ActiveSlide recoveredValue33 = ((com.spire.presentation.packages.sprebca)(recoveredValue4)).getParent();
         com.spire.presentation.Theme recoveredValue34 = ((com.spire.presentation.ActiveSlide)(recoveredValue33)).getTheme();
         com.spire.presentation.drawing.ColorScheme recoveredValue35 = ((com.spire.presentation.Theme)(recoveredValue34)).getColorScheme();
         com.spire.presentation.drawing.ColorFormat recoveredValue36 = ((com.spire.presentation.drawing.ColorScheme)(recoveredValue35)).getAccent1();
         com.spire.presentation.packages.sprmqja recoveredValue37 = ((com.spire.presentation.drawing.ColorFormat)(recoveredValue36)).spr_u2121__u2539_();
         ((java.lang.Object[])(recoveredValue32))[4] = recoveredValue37;
         com.spire.presentation.packages.sprmqja[] recoveredValue38 = com.spire.presentation.charts.entity.ChartSeriesDataFormat.spr_u203B_;
         com.spire.presentation.ActiveSlide recoveredValue39 = ((com.spire.presentation.packages.sprebca)(recoveredValue4)).getParent();
         com.spire.presentation.Theme recoveredValue40 = ((com.spire.presentation.ActiveSlide)(recoveredValue39)).getTheme();
         com.spire.presentation.drawing.ColorScheme recoveredValue41 = ((com.spire.presentation.Theme)(recoveredValue40)).getColorScheme();
         com.spire.presentation.drawing.ColorFormat recoveredValue42 = ((com.spire.presentation.drawing.ColorScheme)(recoveredValue41)).getAccent2();
         com.spire.presentation.packages.sprmqja recoveredValue43 = ((com.spire.presentation.drawing.ColorFormat)(recoveredValue42)).spr_u2121__u2539_();
         ((java.lang.Object[])(recoveredValue38))[5] = recoveredValue43;
         com.spire.presentation.packages.sprmqja[] recoveredValue44 = com.spire.presentation.charts.entity.ChartSeriesDataFormat.spr_u203B_;
         com.spire.presentation.ActiveSlide recoveredValue45 = ((com.spire.presentation.packages.sprebca)(recoveredValue4)).getParent();
         com.spire.presentation.Theme recoveredValue46 = ((com.spire.presentation.ActiveSlide)(recoveredValue45)).getTheme();
         com.spire.presentation.drawing.ColorScheme recoveredValue47 = ((com.spire.presentation.Theme)(recoveredValue46)).getColorScheme();
         com.spire.presentation.drawing.ColorFormat recoveredValue48 = ((com.spire.presentation.drawing.ColorScheme)(recoveredValue47)).getAccent3();
         com.spire.presentation.packages.sprmqja recoveredValue49 = ((com.spire.presentation.drawing.ColorFormat)(recoveredValue48)).spr_u2121__u2539_();
         ((java.lang.Object[])(recoveredValue44))[6] = recoveredValue49;
         com.spire.presentation.packages.sprmqja[] recoveredValue50 = com.spire.presentation.charts.entity.ChartSeriesDataFormat.spr_u203B_;
         com.spire.presentation.ActiveSlide recoveredValue51 = ((com.spire.presentation.packages.sprebca)(recoveredValue4)).getParent();
         com.spire.presentation.Theme recoveredValue52 = ((com.spire.presentation.ActiveSlide)(recoveredValue51)).getTheme();
         com.spire.presentation.drawing.ColorScheme recoveredValue53 = ((com.spire.presentation.Theme)(recoveredValue52)).getColorScheme();
         com.spire.presentation.drawing.ColorFormat recoveredValue54 = ((com.spire.presentation.drawing.ColorScheme)(recoveredValue53)).getAccent4();
         com.spire.presentation.packages.sprmqja recoveredValue55 = ((com.spire.presentation.drawing.ColorFormat)(recoveredValue54)).spr_u2121__u2539_();
         ((java.lang.Object[])(recoveredValue50))[7] = recoveredValue55;
         com.spire.presentation.packages.sprmqja[] recoveredValue56 = com.spire.presentation.charts.entity.ChartSeriesDataFormat.spr_u203B_;
         com.spire.presentation.ActiveSlide recoveredValue57 = ((com.spire.presentation.packages.sprebca)(recoveredValue4)).getParent();
         com.spire.presentation.Theme recoveredValue58 = ((com.spire.presentation.ActiveSlide)(recoveredValue57)).getTheme();
         com.spire.presentation.drawing.ColorScheme recoveredValue59 = ((com.spire.presentation.Theme)(recoveredValue58)).getColorScheme();
         com.spire.presentation.drawing.ColorFormat recoveredValue60 = ((com.spire.presentation.drawing.ColorScheme)(recoveredValue59)).getAccent5();
         com.spire.presentation.packages.sprmqja recoveredValue61 = ((com.spire.presentation.drawing.ColorFormat)(recoveredValue60)).spr_u2121__u2539_();
         ((java.lang.Object[])(recoveredValue56))[8] = recoveredValue61;
         com.spire.presentation.packages.sprmqja[] recoveredValue62 = com.spire.presentation.charts.entity.ChartSeriesDataFormat.spr_u203B_;
         com.spire.presentation.ActiveSlide recoveredValue63 = ((com.spire.presentation.packages.sprebca)(recoveredValue4)).getParent();
         com.spire.presentation.Theme recoveredValue64 = ((com.spire.presentation.ActiveSlide)(recoveredValue63)).getTheme();
         com.spire.presentation.drawing.ColorScheme recoveredValue65 = ((com.spire.presentation.Theme)(recoveredValue64)).getColorScheme();
         com.spire.presentation.drawing.ColorFormat recoveredValue66 = ((com.spire.presentation.drawing.ColorScheme)(recoveredValue65)).getAccent6();
         com.spire.presentation.packages.sprmqja recoveredValue67 = ((com.spire.presentation.drawing.ColorFormat)(recoveredValue66)).spr_u2121__u2539_();
         ((java.lang.Object[])(recoveredValue62))[9] = recoveredValue67;
         com.spire.presentation.packages.sprmqja[] recoveredValue68 = com.spire.presentation.charts.entity.ChartSeriesDataFormat.spr_u203B_;
         com.spire.presentation.ActiveSlide recoveredValue69 = ((com.spire.presentation.packages.sprebca)(recoveredValue4)).getParent();
         com.spire.presentation.Theme recoveredValue70 = ((com.spire.presentation.ActiveSlide)(recoveredValue69)).getTheme();
         com.spire.presentation.drawing.ColorScheme recoveredValue71 = ((com.spire.presentation.Theme)(recoveredValue70)).getColorScheme();
         com.spire.presentation.drawing.ColorFormat recoveredValue72 = ((com.spire.presentation.drawing.ColorScheme)(recoveredValue71)).getHyperlinkColor();
         com.spire.presentation.packages.sprmqja recoveredValue73 = ((com.spire.presentation.drawing.ColorFormat)(recoveredValue72)).spr_u2121__u2539_();
         ((java.lang.Object[])(recoveredValue68))[10] = recoveredValue73;
         com.spire.presentation.packages.sprmqja[] recoveredValue74 = com.spire.presentation.charts.entity.ChartSeriesDataFormat.spr_u203B_;
         com.spire.presentation.ActiveSlide recoveredValue75 = ((com.spire.presentation.packages.sprebca)(recoveredValue4)).getParent();
         com.spire.presentation.Theme recoveredValue76 = ((com.spire.presentation.ActiveSlide)(recoveredValue75)).getTheme();
         com.spire.presentation.drawing.ColorScheme recoveredValue77 = ((com.spire.presentation.Theme)(recoveredValue76)).getColorScheme();
         com.spire.presentation.drawing.ColorFormat recoveredValue78 = ((com.spire.presentation.drawing.ColorScheme)(recoveredValue77)).getFollowedHyperlink();
         com.spire.presentation.packages.sprmqja recoveredValue79 = ((com.spire.presentation.drawing.ColorFormat)(recoveredValue78)).spr_u2121__u2539_();
         ((java.lang.Object[])(recoveredValue74))[11] = recoveredValue79;
         com.spire.presentation.packages.sprmqja[] recoveredValue80 = com.spire.presentation.charts.entity.ChartSeriesDataFormat.spr_u203B_;
         ((com.spire.presentation.packages.sprnrba)(recoveredValue2)).spr_u2538__u2026_((com.spire.presentation.packages.sprmqja[])(recoveredValue80));
         int recoveredValue161;
         tryExitrecoveredValue81: {
   try {
            com.spire.presentation.collections.ChartSeriesFormatCollection recoveredValue82 = ((com.spire.presentation.packages.sprebca)(recoveredValue4)).getSeries();
            int recoveredValue83 = ((com.spire.presentation.collections.ChartSeriesFormatCollection)(recoveredValue82)).size();
            int recoveredValue84 = recoveredValue83;
            com.spire.presentation.packages.sprmqja[] recoveredValue85 = ((com.spire.presentation.packages.sprnrba)(recoveredValue2)).spr_u233C__u2109_((int)(2), (int)(recoveredValue84));
            com.spire.presentation.charts.entity.ChartSeriesDataFormat.spr_u2020_ = recoveredValue85;
            recoveredValue161 = (int)(recoveredValue84);
            break tryExitrecoveredValue81;
         } catch (java.lang.Exception recoveredValue87) {
            java.io.PrintStream recoveredValue88 = java.lang.System.out;
            java.lang.String recoveredValue89 = "\u000e2=w=?,w*8<9=w&1i$,% 2:w!6:w:8$2i2;%&%";
            java.lang.String recoveredValue90 = com.spire.presentation.packages.sprjyy.spr_u2156__u201C_((java.lang.String)(recoveredValue89));
            ((java.io.PrintStream)(recoveredValue88)).print((java.lang.String)(recoveredValue90));
            com.spire.presentation.charts.entity.ChartEffectFormat recoveredValue91 = ((com.spire.presentation.charts.entity.ChartSeriesDataFormat)(this)).spr_u215A__u3020_();
            com.spire.presentation.charts.IChartGridLine recoveredValue92 = ((com.spire.presentation.charts.entity.ChartEffectFormat)(recoveredValue91)).getLine();
            com.spire.presentation.drawing.FillFormatType recoveredValue93 = ((com.spire.presentation.charts.IChartGridLine)(recoveredValue92)).getFillType();
            com.spire.presentation.drawing.FillFormatType recoveredValue94 = com.spire.presentation.drawing.FillFormatType.UN_DEFINED;
            if (!(((java.lang.Object)(recoveredValue93)) == ((java.lang.Object)(recoveredValue94)))) {
               com.spire.presentation.charts.entity.ChartEffectFormat recoveredValue95 = ((com.spire.presentation.charts.entity.ChartSeriesDataFormat)(this)).spr_u215A__u3020_();
               com.spire.presentation.charts.IChartGridLine recoveredValue96 = ((com.spire.presentation.charts.entity.ChartEffectFormat)(recoveredValue95)).getLine();
               com.spire.presentation.drawing.LineFillFormat recoveredValue97 = ((com.spire.presentation.charts.IChartGridLine)(recoveredValue96)).getFillFormat();
               com.spire.presentation.drawing.ColorFormat recoveredValue98 = ((com.spire.presentation.drawing.LineFillFormat)(recoveredValue97)).spr_u2019_;
               com.spire.presentation.drawing.SchemeColor recoveredValue99 = ((com.spire.presentation.drawing.ColorFormat)(recoveredValue98)).getSchemeColor();
               com.spire.presentation.drawing.SchemeColor recoveredValue100 = com.spire.presentation.drawing.SchemeColor.NONE;
               if (((java.lang.Object)(recoveredValue99)) == ((java.lang.Object)(recoveredValue100))) {
                  return;
               } else {
                  com.spire.presentation.packages.sprmqja[] recoveredValue101 = ((com.spire.presentation.packages.sprnrba)(recoveredValue2)).spr_u2020__u250D_();
                  int recoveredValue102 = recoveredValue101.length;
                  com.spire.presentation.charts.entity.ChartEffectFormat recoveredValue103 = ((com.spire.presentation.charts.entity.ChartSeriesDataFormat)(this)).spr_u215A__u3020_();
                  com.spire.presentation.charts.IChartGridLine recoveredValue104 = ((com.spire.presentation.charts.entity.ChartEffectFormat)(recoveredValue103)).getLine();
                  com.spire.presentation.drawing.LineFillFormat recoveredValue105 = ((com.spire.presentation.charts.IChartGridLine)(recoveredValue104)).getFillFormat();
                  com.spire.presentation.drawing.ColorFormat recoveredValue106 = ((com.spire.presentation.drawing.LineFillFormat)(recoveredValue105)).spr_u2019_;
                  int recoveredValue107 = ((com.spire.presentation.drawing.ColorFormat)(recoveredValue106)).spr_u2018_;
                  if (recoveredValue102 <= recoveredValue107) {
                     return;
                  } else {
                     com.spire.presentation.packages.sprmqja[] recoveredValue108 = ((com.spire.presentation.packages.sprnrba)(recoveredValue2)).spr_u2020__u250D_();
                     com.spire.presentation.charts.entity.ChartEffectFormat recoveredValue109 = ((com.spire.presentation.charts.entity.ChartSeriesDataFormat)(this)).spr_u215A__u3020_();
                     com.spire.presentation.charts.IChartGridLine recoveredValue110 = ((com.spire.presentation.charts.entity.ChartEffectFormat)(recoveredValue109)).getLine();
                     com.spire.presentation.drawing.LineFillFormat recoveredValue111 = ((com.spire.presentation.charts.IChartGridLine)(recoveredValue110)).getFillFormat();
                     com.spire.presentation.drawing.ColorFormat recoveredValue112 = ((com.spire.presentation.drawing.LineFillFormat)(recoveredValue111)).spr_u2019_;
                     int recoveredValue113 = ((com.spire.presentation.drawing.ColorFormat)(recoveredValue112)).spr_u2018_;
                     com.spire.presentation.packages.sprmqja recoveredValue114 = recoveredValue108[recoveredValue113];
                     com.spire.presentation.packages.sprmqja recoveredValue115 = recoveredValue114;
                     com.spire.presentation.packages.sprodr recoveredValue117 = new com.spire.presentation.packages.sprodr((com.spire.presentation.packages.sprmqja)(recoveredValue115));
                     com.spire.presentation.packages.sprodr recoveredValue118 = recoveredValue117;
                     com.spire.presentation.charts.entity.ChartEffectFormat recoveredValue119 = ((com.spire.presentation.charts.entity.ChartSeriesDataFormat)(this)).spr_u215A__u3020_();
                     com.spire.presentation.charts.IChartGridLine recoveredValue120 = ((com.spire.presentation.charts.entity.ChartEffectFormat)(recoveredValue119)).getLine();
                     com.spire.presentation.drawing.ColorFormat recoveredValue121 = ((com.spire.presentation.charts.IChartGridLine)(recoveredValue120)).getSolidFillColor();
                     com.spire.presentation.packages.spricr recoveredValue122 = ((com.spire.presentation.drawing.ColorFormat)(recoveredValue121)).spr_u2122__u2557_();
                     ((com.spire.presentation.packages.spricr)(recoveredValue122)).spr_u257D__u253B_((com.spire.presentation.packages.sprodr)(recoveredValue118));
                     com.spire.presentation.charts.entity.ChartEffectFormat recoveredValue123 = ((com.spire.presentation.charts.entity.ChartSeriesDataFormat)(this)).spr_u215A__u3020_();
                     com.spire.presentation.charts.IChartGridLine recoveredValue124 = ((com.spire.presentation.charts.entity.ChartEffectFormat)(recoveredValue123)).getLine();
                     com.spire.presentation.drawing.ColorFormat recoveredValue125 = ((com.spire.presentation.charts.IChartGridLine)(recoveredValue124)).getSolidFillColor();
                     com.spire.presentation.packages.sprmqja recoveredValue126 = ((com.spire.presentation.packages.sprodr)(recoveredValue118)).spr_u224C__u00B6_();
                     ((com.spire.presentation.drawing.ColorFormat)(recoveredValue125)).spr_u25A9__u00A7_((com.spire.presentation.packages.sprmqja)(recoveredValue126));
                     return;
                  }
               }
            }
            int recoveredValue127 = ((com.spire.presentation.charts.entity.ChartSeriesDataFormat)(this)).spr_u00A9_;
            com.spire.presentation.packages.sprmqja[] recoveredValue128 = com.spire.presentation.charts.entity.ChartSeriesDataFormat.spr_u2020_;
            int recoveredValue129 = recoveredValue128.length;
            if (recoveredValue127 < recoveredValue129) {
               int recoveredValue130 = ((com.spire.presentation.charts.entity.ChartSeriesDataFormat)(this)).spr_u00A9_;
               com.spire.presentation.packages.sprmqja[] recoveredValue131 = com.spire.presentation.charts.entity.ChartSeriesDataFormat.spr_u2020_;
               int recoveredValue132 = recoveredValue131.length;
               if (recoveredValue130 >= recoveredValue132) {
                  return;
               } else {
                  com.spire.presentation.charts.entity.ChartEffectFormat recoveredValue133 = ((com.spire.presentation.charts.entity.ChartSeriesDataFormat)(this)).spr_u215A__u3020_();
                  com.spire.presentation.charts.IChartGridLine recoveredValue134 = ((com.spire.presentation.charts.entity.ChartEffectFormat)(recoveredValue133)).getLine();
                  com.spire.presentation.drawing.ColorFormat recoveredValue135 = ((com.spire.presentation.charts.IChartGridLine)(recoveredValue134)).getSolidFillColor();
                  com.spire.presentation.packages.sprmqja[] recoveredValue136 = com.spire.presentation.charts.entity.ChartSeriesDataFormat.spr_u2020_;
                  int recoveredValue137 = ((com.spire.presentation.charts.entity.ChartSeriesDataFormat)(this)).spr_u00A9_;
                  com.spire.presentation.packages.sprmqja recoveredValue138 = recoveredValue136[recoveredValue137];
                  ((com.spire.presentation.drawing.ColorFormat)(recoveredValue135)).spr_u25A9__u00A7_((com.spire.presentation.packages.sprmqja)(recoveredValue138));
                  return;
               }
            } else {
               int recoveredValue139 = ((com.spire.presentation.charts.entity.ChartSeriesDataFormat)(this)).spr_u00A9_;
               com.spire.presentation.packages.sprmqja[] recoveredValue140 = com.spire.presentation.charts.entity.ChartSeriesDataFormat.spr_u2020_;
               int recoveredValue141 = recoveredValue140.length;
               int recoveredValue142 = (2 * recoveredValue141);
               if (!(recoveredValue139 >= recoveredValue142)) {
                  com.spire.presentation.charts.entity.ChartEffectFormat recoveredValue143 = ((com.spire.presentation.charts.entity.ChartSeriesDataFormat)(this)).spr_u215A__u3020_();
                  com.spire.presentation.charts.IChartGridLine recoveredValue144 = ((com.spire.presentation.charts.entity.ChartEffectFormat)(recoveredValue143)).getLine();
                  com.spire.presentation.drawing.ColorFormat recoveredValue145 = ((com.spire.presentation.charts.IChartGridLine)(recoveredValue144)).getSolidFillColor();
                  com.spire.presentation.packages.sprmqja[] recoveredValue146 = com.spire.presentation.charts.entity.ChartSeriesDataFormat.spr_u2020_;
                  int recoveredValue147 = ((com.spire.presentation.charts.entity.ChartSeriesDataFormat)(this)).spr_u00A9_;
                  com.spire.presentation.packages.sprmqja[] recoveredValue148 = com.spire.presentation.charts.entity.ChartSeriesDataFormat.spr_u2020_;
                  int recoveredValue149 = recoveredValue148.length;
                  int recoveredValue150 = (recoveredValue147 - recoveredValue149);
                  com.spire.presentation.packages.sprmqja recoveredValue151 = recoveredValue146[recoveredValue150];
                  ((com.spire.presentation.drawing.ColorFormat)(recoveredValue145)).spr_u25A9__u00A7_((com.spire.presentation.packages.sprmqja)(recoveredValue151));
                  return;
               }
               int recoveredValue152 = ((com.spire.presentation.charts.entity.ChartSeriesDataFormat)(this)).spr_u00A9_;
               com.spire.presentation.packages.sprmqja[] recoveredValue153 = com.spire.presentation.charts.entity.ChartSeriesDataFormat.spr_u2020_;
               int recoveredValue154 = recoveredValue153.length;
               if (recoveredValue152 >= recoveredValue154) {
                  return;
               } else {
                  com.spire.presentation.charts.entity.ChartEffectFormat recoveredValue155 = ((com.spire.presentation.charts.entity.ChartSeriesDataFormat)(this)).spr_u215A__u3020_();
                  com.spire.presentation.charts.IChartGridLine recoveredValue156 = ((com.spire.presentation.charts.entity.ChartEffectFormat)(recoveredValue155)).getLine();
                  com.spire.presentation.drawing.ColorFormat recoveredValue157 = ((com.spire.presentation.charts.IChartGridLine)(recoveredValue156)).getSolidFillColor();
                  com.spire.presentation.packages.sprmqja[] recoveredValue158 = com.spire.presentation.charts.entity.ChartSeriesDataFormat.spr_u2020_;
                  int recoveredValue159 = ((com.spire.presentation.charts.entity.ChartSeriesDataFormat)(this)).spr_u00A9_;
                  com.spire.presentation.packages.sprmqja recoveredValue160 = recoveredValue158[recoveredValue159];
                  ((com.spire.presentation.drawing.ColorFormat)(recoveredValue157)).spr_u25A9__u00A7_((com.spire.presentation.packages.sprmqja)(recoveredValue160));
                  return;
               }
            }
         }
         }
         com.spire.presentation.charts.entity.ChartEffectFormat recoveredValue162 = ((com.spire.presentation.charts.entity.ChartSeriesDataFormat)(this)).spr_u215A__u3020_();
         com.spire.presentation.charts.IChartGridLine recoveredValue163 = ((com.spire.presentation.charts.entity.ChartEffectFormat)(recoveredValue162)).getLine();
         com.spire.presentation.drawing.FillFormatType recoveredValue164 = ((com.spire.presentation.charts.IChartGridLine)(recoveredValue163)).getFillType();
         com.spire.presentation.drawing.FillFormatType recoveredValue165 = com.spire.presentation.drawing.FillFormatType.UN_DEFINED;
         if (!(((java.lang.Object)(recoveredValue164)) == ((java.lang.Object)(recoveredValue165)))) {
            com.spire.presentation.charts.entity.ChartEffectFormat recoveredValue166 = ((com.spire.presentation.charts.entity.ChartSeriesDataFormat)(this)).spr_u215A__u3020_();
            com.spire.presentation.charts.IChartGridLine recoveredValue167 = ((com.spire.presentation.charts.entity.ChartEffectFormat)(recoveredValue166)).getLine();
            com.spire.presentation.drawing.LineFillFormat recoveredValue168 = ((com.spire.presentation.charts.IChartGridLine)(recoveredValue167)).getFillFormat();
            com.spire.presentation.drawing.ColorFormat recoveredValue169 = ((com.spire.presentation.drawing.LineFillFormat)(recoveredValue168)).spr_u2019_;
            com.spire.presentation.drawing.SchemeColor recoveredValue170 = ((com.spire.presentation.drawing.ColorFormat)(recoveredValue169)).getSchemeColor();
            com.spire.presentation.drawing.SchemeColor recoveredValue171 = com.spire.presentation.drawing.SchemeColor.NONE;
            if (((java.lang.Object)(recoveredValue170)) == ((java.lang.Object)(recoveredValue171))) {
               return;
            } else {
               com.spire.presentation.packages.sprmqja[] recoveredValue172 = ((com.spire.presentation.packages.sprnrba)(recoveredValue2)).spr_u2020__u250D_();
               int recoveredValue173 = recoveredValue172.length;
               com.spire.presentation.charts.entity.ChartEffectFormat recoveredValue174 = ((com.spire.presentation.charts.entity.ChartSeriesDataFormat)(this)).spr_u215A__u3020_();
               com.spire.presentation.charts.IChartGridLine recoveredValue175 = ((com.spire.presentation.charts.entity.ChartEffectFormat)(recoveredValue174)).getLine();
               com.spire.presentation.drawing.LineFillFormat recoveredValue176 = ((com.spire.presentation.charts.IChartGridLine)(recoveredValue175)).getFillFormat();
               com.spire.presentation.drawing.ColorFormat recoveredValue177 = ((com.spire.presentation.drawing.LineFillFormat)(recoveredValue176)).spr_u2019_;
               int recoveredValue178 = ((com.spire.presentation.drawing.ColorFormat)(recoveredValue177)).spr_u2018_;
               if (recoveredValue173 <= recoveredValue178) {
                  return;
               } else {
                  com.spire.presentation.packages.sprmqja[] recoveredValue179 = ((com.spire.presentation.packages.sprnrba)(recoveredValue2)).spr_u2020__u250D_();
                  com.spire.presentation.charts.entity.ChartEffectFormat recoveredValue180 = ((com.spire.presentation.charts.entity.ChartSeriesDataFormat)(this)).spr_u215A__u3020_();
                  com.spire.presentation.charts.IChartGridLine recoveredValue181 = ((com.spire.presentation.charts.entity.ChartEffectFormat)(recoveredValue180)).getLine();
                  com.spire.presentation.drawing.LineFillFormat recoveredValue182 = ((com.spire.presentation.charts.IChartGridLine)(recoveredValue181)).getFillFormat();
                  com.spire.presentation.drawing.ColorFormat recoveredValue183 = ((com.spire.presentation.drawing.LineFillFormat)(recoveredValue182)).spr_u2019_;
                  int recoveredValue184 = ((com.spire.presentation.drawing.ColorFormat)(recoveredValue183)).spr_u2018_;
                  com.spire.presentation.packages.sprmqja recoveredValue185 = recoveredValue179[recoveredValue184];
                  com.spire.presentation.packages.sprmqja recoveredValue186 = recoveredValue185;
                  com.spire.presentation.packages.sprodr recoveredValue188 = new com.spire.presentation.packages.sprodr((com.spire.presentation.packages.sprmqja)(recoveredValue186));
                  com.spire.presentation.packages.sprodr recoveredValue189 = recoveredValue188;
                  com.spire.presentation.charts.entity.ChartEffectFormat recoveredValue190 = ((com.spire.presentation.charts.entity.ChartSeriesDataFormat)(this)).spr_u215A__u3020_();
                  com.spire.presentation.charts.IChartGridLine recoveredValue191 = ((com.spire.presentation.charts.entity.ChartEffectFormat)(recoveredValue190)).getLine();
                  com.spire.presentation.drawing.ColorFormat recoveredValue192 = ((com.spire.presentation.charts.IChartGridLine)(recoveredValue191)).getSolidFillColor();
                  com.spire.presentation.packages.spricr recoveredValue193 = ((com.spire.presentation.drawing.ColorFormat)(recoveredValue192)).spr_u2122__u2557_();
                  ((com.spire.presentation.packages.spricr)(recoveredValue193)).spr_u257D__u253B_((com.spire.presentation.packages.sprodr)(recoveredValue189));
                  com.spire.presentation.charts.entity.ChartEffectFormat recoveredValue194 = ((com.spire.presentation.charts.entity.ChartSeriesDataFormat)(this)).spr_u215A__u3020_();
                  com.spire.presentation.charts.IChartGridLine recoveredValue195 = ((com.spire.presentation.charts.entity.ChartEffectFormat)(recoveredValue194)).getLine();
                  com.spire.presentation.drawing.ColorFormat recoveredValue196 = ((com.spire.presentation.charts.IChartGridLine)(recoveredValue195)).getSolidFillColor();
                  com.spire.presentation.packages.sprmqja recoveredValue197 = ((com.spire.presentation.packages.sprodr)(recoveredValue189)).spr_u224C__u00B6_();
                  ((com.spire.presentation.drawing.ColorFormat)(recoveredValue196)).spr_u25A9__u00A7_((com.spire.presentation.packages.sprmqja)(recoveredValue197));
                  return;
               }
            }
         }
         int recoveredValue198 = ((com.spire.presentation.charts.entity.ChartSeriesDataFormat)(this)).spr_u00A9_;
         com.spire.presentation.packages.sprmqja[] recoveredValue199 = com.spire.presentation.charts.entity.ChartSeriesDataFormat.spr_u2020_;
         int recoveredValue200 = recoveredValue199.length;
         if (recoveredValue198 < recoveredValue200) {
            int recoveredValue201 = ((com.spire.presentation.charts.entity.ChartSeriesDataFormat)(this)).spr_u00A9_;
            com.spire.presentation.packages.sprmqja[] recoveredValue202 = com.spire.presentation.charts.entity.ChartSeriesDataFormat.spr_u2020_;
            int recoveredValue203 = recoveredValue202.length;
            if (recoveredValue201 >= recoveredValue203) {
               return;
            } else {
               com.spire.presentation.charts.entity.ChartEffectFormat recoveredValue204 = ((com.spire.presentation.charts.entity.ChartSeriesDataFormat)(this)).spr_u215A__u3020_();
               com.spire.presentation.charts.IChartGridLine recoveredValue205 = ((com.spire.presentation.charts.entity.ChartEffectFormat)(recoveredValue204)).getLine();
               com.spire.presentation.drawing.ColorFormat recoveredValue206 = ((com.spire.presentation.charts.IChartGridLine)(recoveredValue205)).getSolidFillColor();
               com.spire.presentation.packages.sprmqja[] recoveredValue207 = com.spire.presentation.charts.entity.ChartSeriesDataFormat.spr_u2020_;
               int recoveredValue208 = ((com.spire.presentation.charts.entity.ChartSeriesDataFormat)(this)).spr_u00A9_;
               com.spire.presentation.packages.sprmqja recoveredValue209 = recoveredValue207[recoveredValue208];
               ((com.spire.presentation.drawing.ColorFormat)(recoveredValue206)).spr_u25A9__u00A7_((com.spire.presentation.packages.sprmqja)(recoveredValue209));
               return;
            }
         } else {
            int recoveredValue210 = ((com.spire.presentation.charts.entity.ChartSeriesDataFormat)(this)).spr_u00A9_;
            com.spire.presentation.packages.sprmqja[] recoveredValue211 = com.spire.presentation.charts.entity.ChartSeriesDataFormat.spr_u2020_;
            int recoveredValue212 = recoveredValue211.length;
            int recoveredValue213 = (2 * recoveredValue212);
            if (!(recoveredValue210 >= recoveredValue213)) {
               com.spire.presentation.charts.entity.ChartEffectFormat recoveredValue214 = ((com.spire.presentation.charts.entity.ChartSeriesDataFormat)(this)).spr_u215A__u3020_();
               com.spire.presentation.charts.IChartGridLine recoveredValue215 = ((com.spire.presentation.charts.entity.ChartEffectFormat)(recoveredValue214)).getLine();
               com.spire.presentation.drawing.ColorFormat recoveredValue216 = ((com.spire.presentation.charts.IChartGridLine)(recoveredValue215)).getSolidFillColor();
               com.spire.presentation.packages.sprmqja[] recoveredValue217 = com.spire.presentation.charts.entity.ChartSeriesDataFormat.spr_u2020_;
               int recoveredValue218 = ((com.spire.presentation.charts.entity.ChartSeriesDataFormat)(this)).spr_u00A9_;
               com.spire.presentation.packages.sprmqja[] recoveredValue219 = com.spire.presentation.charts.entity.ChartSeriesDataFormat.spr_u2020_;
               int recoveredValue220 = recoveredValue219.length;
               int recoveredValue221 = (recoveredValue218 - recoveredValue220);
               com.spire.presentation.packages.sprmqja recoveredValue222 = recoveredValue217[recoveredValue221];
               ((com.spire.presentation.drawing.ColorFormat)(recoveredValue216)).spr_u25A9__u00A7_((com.spire.presentation.packages.sprmqja)(recoveredValue222));
               return;
            }
            int recoveredValue223 = ((com.spire.presentation.charts.entity.ChartSeriesDataFormat)(this)).spr_u00A9_;
            com.spire.presentation.packages.sprmqja[] recoveredValue224 = com.spire.presentation.charts.entity.ChartSeriesDataFormat.spr_u2020_;
            int recoveredValue225 = recoveredValue224.length;
            if (recoveredValue223 >= recoveredValue225) {
               return;
            } else {
               com.spire.presentation.charts.entity.ChartEffectFormat recoveredValue226 = ((com.spire.presentation.charts.entity.ChartSeriesDataFormat)(this)).spr_u215A__u3020_();
               com.spire.presentation.charts.IChartGridLine recoveredValue227 = ((com.spire.presentation.charts.entity.ChartEffectFormat)(recoveredValue226)).getLine();
               com.spire.presentation.drawing.ColorFormat recoveredValue228 = ((com.spire.presentation.charts.IChartGridLine)(recoveredValue227)).getSolidFillColor();
               com.spire.presentation.packages.sprmqja[] recoveredValue229 = com.spire.presentation.charts.entity.ChartSeriesDataFormat.spr_u2020_;
               int recoveredValue230 = ((com.spire.presentation.charts.entity.ChartSeriesDataFormat)(this)).spr_u00A9_;
               com.spire.presentation.packages.sprmqja recoveredValue231 = recoveredValue229[recoveredValue230];
               ((com.spire.presentation.drawing.ColorFormat)(recoveredValue228)).spr_u25A9__u00A7_((com.spire.presentation.packages.sprmqja)(recoveredValue231));
               return;
            }
         }
      } else {
         com.spire.presentation.packages.sprmqja[] recoveredValue232 = com.spire.presentation.charts.entity.ChartSeriesDataFormat.spr_u203B_;
         com.spire.presentation.ActiveSlide recoveredValue233 = ((com.spire.presentation.packages.sprebca)(recoveredValue4)).getParent();
         com.spire.presentation.drawing.SchemeColor recoveredValue234 = com.spire.presentation.drawing.SchemeColor.BACKGROUND_1;
         com.spire.presentation.drawing.ColorFormat recoveredValue235 = ((com.spire.presentation.ActiveSlide)(recoveredValue233)).spr_u2592__u2153_((com.spire.presentation.drawing.SchemeColor)(recoveredValue234));
         com.spire.presentation.packages.sprmqja recoveredValue236 = ((com.spire.presentation.drawing.ColorFormat)(recoveredValue235)).spr_u2121__u2539_();
         ((java.lang.Object[])(recoveredValue232))[0] = recoveredValue236;
         com.spire.presentation.packages.sprmqja[] recoveredValue237 = com.spire.presentation.charts.entity.ChartSeriesDataFormat.spr_u203B_;
         com.spire.presentation.ActiveSlide recoveredValue238 = ((com.spire.presentation.packages.sprebca)(recoveredValue4)).getParent();
         com.spire.presentation.drawing.SchemeColor recoveredValue239 = com.spire.presentation.drawing.SchemeColor.TEXT_1;
         com.spire.presentation.drawing.ColorFormat recoveredValue240 = ((com.spire.presentation.ActiveSlide)(recoveredValue238)).spr_u2592__u2153_((com.spire.presentation.drawing.SchemeColor)(recoveredValue239));
         com.spire.presentation.packages.sprmqja recoveredValue241 = ((com.spire.presentation.drawing.ColorFormat)(recoveredValue240)).spr_u2121__u2539_();
         ((java.lang.Object[])(recoveredValue237))[1] = recoveredValue241;
         com.spire.presentation.packages.sprmqja[] recoveredValue242 = com.spire.presentation.charts.entity.ChartSeriesDataFormat.spr_u203B_;
         com.spire.presentation.ActiveSlide recoveredValue243 = ((com.spire.presentation.packages.sprebca)(recoveredValue4)).getParent();
         com.spire.presentation.drawing.SchemeColor recoveredValue244 = com.spire.presentation.drawing.SchemeColor.BACKGROUND_2;
         com.spire.presentation.drawing.ColorFormat recoveredValue245 = ((com.spire.presentation.ActiveSlide)(recoveredValue243)).spr_u2592__u2153_((com.spire.presentation.drawing.SchemeColor)(recoveredValue244));
         com.spire.presentation.packages.sprmqja recoveredValue246 = ((com.spire.presentation.drawing.ColorFormat)(recoveredValue245)).spr_u2121__u2539_();
         ((java.lang.Object[])(recoveredValue242))[2] = recoveredValue246;
         com.spire.presentation.packages.sprmqja[] recoveredValue247 = com.spire.presentation.charts.entity.ChartSeriesDataFormat.spr_u203B_;
         com.spire.presentation.ActiveSlide recoveredValue248 = ((com.spire.presentation.packages.sprebca)(recoveredValue4)).getParent();
         com.spire.presentation.drawing.SchemeColor recoveredValue249 = com.spire.presentation.drawing.SchemeColor.TEXT_2;
         com.spire.presentation.drawing.ColorFormat recoveredValue250 = ((com.spire.presentation.ActiveSlide)(recoveredValue248)).spr_u2592__u2153_((com.spire.presentation.drawing.SchemeColor)(recoveredValue249));
         com.spire.presentation.packages.sprmqja recoveredValue251 = ((com.spire.presentation.drawing.ColorFormat)(recoveredValue250)).spr_u2121__u2539_();
         ((java.lang.Object[])(recoveredValue247))[3] = recoveredValue251;
         com.spire.presentation.packages.sprmqja[] recoveredValue252 = com.spire.presentation.charts.entity.ChartSeriesDataFormat.spr_u203B_;
         com.spire.presentation.ActiveSlide recoveredValue253 = ((com.spire.presentation.packages.sprebca)(recoveredValue4)).getParent();
         com.spire.presentation.drawing.SchemeColor recoveredValue254 = com.spire.presentation.drawing.SchemeColor.ACCENT_1;
         com.spire.presentation.drawing.ColorFormat recoveredValue255 = ((com.spire.presentation.ActiveSlide)(recoveredValue253)).spr_u2592__u2153_((com.spire.presentation.drawing.SchemeColor)(recoveredValue254));
         com.spire.presentation.packages.sprmqja recoveredValue256 = ((com.spire.presentation.drawing.ColorFormat)(recoveredValue255)).spr_u2121__u2539_();
         ((java.lang.Object[])(recoveredValue252))[4] = recoveredValue256;
         com.spire.presentation.packages.sprmqja[] recoveredValue257 = com.spire.presentation.charts.entity.ChartSeriesDataFormat.spr_u203B_;
         com.spire.presentation.ActiveSlide recoveredValue258 = ((com.spire.presentation.packages.sprebca)(recoveredValue4)).getParent();
         com.spire.presentation.drawing.SchemeColor recoveredValue259 = com.spire.presentation.drawing.SchemeColor.ACCENT_2;
         com.spire.presentation.drawing.ColorFormat recoveredValue260 = ((com.spire.presentation.ActiveSlide)(recoveredValue258)).spr_u2592__u2153_((com.spire.presentation.drawing.SchemeColor)(recoveredValue259));
         com.spire.presentation.packages.sprmqja recoveredValue261 = ((com.spire.presentation.drawing.ColorFormat)(recoveredValue260)).spr_u2121__u2539_();
         ((java.lang.Object[])(recoveredValue257))[5] = recoveredValue261;
         com.spire.presentation.packages.sprmqja[] recoveredValue262 = com.spire.presentation.charts.entity.ChartSeriesDataFormat.spr_u203B_;
         com.spire.presentation.ActiveSlide recoveredValue263 = ((com.spire.presentation.packages.sprebca)(recoveredValue4)).getParent();
         com.spire.presentation.drawing.SchemeColor recoveredValue264 = com.spire.presentation.drawing.SchemeColor.ACCENT_3;
         com.spire.presentation.drawing.ColorFormat recoveredValue265 = ((com.spire.presentation.ActiveSlide)(recoveredValue263)).spr_u2592__u2153_((com.spire.presentation.drawing.SchemeColor)(recoveredValue264));
         com.spire.presentation.packages.sprmqja recoveredValue266 = ((com.spire.presentation.drawing.ColorFormat)(recoveredValue265)).spr_u2121__u2539_();
         ((java.lang.Object[])(recoveredValue262))[6] = recoveredValue266;
         com.spire.presentation.packages.sprmqja[] recoveredValue267 = com.spire.presentation.charts.entity.ChartSeriesDataFormat.spr_u203B_;
         com.spire.presentation.ActiveSlide recoveredValue268 = ((com.spire.presentation.packages.sprebca)(recoveredValue4)).getParent();
         com.spire.presentation.drawing.SchemeColor recoveredValue269 = com.spire.presentation.drawing.SchemeColor.ACCENT_4;
         com.spire.presentation.drawing.ColorFormat recoveredValue270 = ((com.spire.presentation.ActiveSlide)(recoveredValue268)).spr_u2592__u2153_((com.spire.presentation.drawing.SchemeColor)(recoveredValue269));
         com.spire.presentation.packages.sprmqja recoveredValue271 = ((com.spire.presentation.drawing.ColorFormat)(recoveredValue270)).spr_u2121__u2539_();
         ((java.lang.Object[])(recoveredValue267))[7] = recoveredValue271;
         com.spire.presentation.packages.sprmqja[] recoveredValue272 = com.spire.presentation.charts.entity.ChartSeriesDataFormat.spr_u203B_;
         com.spire.presentation.ActiveSlide recoveredValue273 = ((com.spire.presentation.packages.sprebca)(recoveredValue4)).getParent();
         com.spire.presentation.drawing.SchemeColor recoveredValue274 = com.spire.presentation.drawing.SchemeColor.ACCENT_5;
         com.spire.presentation.drawing.ColorFormat recoveredValue275 = ((com.spire.presentation.ActiveSlide)(recoveredValue273)).spr_u2592__u2153_((com.spire.presentation.drawing.SchemeColor)(recoveredValue274));
         com.spire.presentation.packages.sprmqja recoveredValue276 = ((com.spire.presentation.drawing.ColorFormat)(recoveredValue275)).spr_u2121__u2539_();
         ((java.lang.Object[])(recoveredValue272))[8] = recoveredValue276;
         com.spire.presentation.packages.sprmqja[] recoveredValue277 = com.spire.presentation.charts.entity.ChartSeriesDataFormat.spr_u203B_;
         com.spire.presentation.ActiveSlide recoveredValue278 = ((com.spire.presentation.packages.sprebca)(recoveredValue4)).getParent();
         com.spire.presentation.drawing.SchemeColor recoveredValue279 = com.spire.presentation.drawing.SchemeColor.ACCENT_6;
         com.spire.presentation.drawing.ColorFormat recoveredValue280 = ((com.spire.presentation.ActiveSlide)(recoveredValue278)).spr_u2592__u2153_((com.spire.presentation.drawing.SchemeColor)(recoveredValue279));
         com.spire.presentation.packages.sprmqja recoveredValue281 = ((com.spire.presentation.drawing.ColorFormat)(recoveredValue280)).spr_u2121__u2539_();
         ((java.lang.Object[])(recoveredValue277))[9] = recoveredValue281;
         com.spire.presentation.packages.sprmqja[] recoveredValue282 = com.spire.presentation.charts.entity.ChartSeriesDataFormat.spr_u203B_;
         com.spire.presentation.ActiveSlide recoveredValue283 = ((com.spire.presentation.packages.sprebca)(recoveredValue4)).getParent();
         com.spire.presentation.drawing.SchemeColor recoveredValue284 = com.spire.presentation.drawing.SchemeColor.HYPERLINK;
         com.spire.presentation.drawing.ColorFormat recoveredValue285 = ((com.spire.presentation.ActiveSlide)(recoveredValue283)).spr_u2592__u2153_((com.spire.presentation.drawing.SchemeColor)(recoveredValue284));
         com.spire.presentation.packages.sprmqja recoveredValue286 = ((com.spire.presentation.drawing.ColorFormat)(recoveredValue285)).spr_u2121__u2539_();
         ((java.lang.Object[])(recoveredValue282))[10] = recoveredValue286;
         com.spire.presentation.packages.sprmqja[] recoveredValue287 = com.spire.presentation.charts.entity.ChartSeriesDataFormat.spr_u203B_;
         com.spire.presentation.ActiveSlide recoveredValue288 = ((com.spire.presentation.packages.sprebca)(recoveredValue4)).getParent();
         com.spire.presentation.drawing.SchemeColor recoveredValue289 = com.spire.presentation.drawing.SchemeColor.FOLLOWED_HYPERLINK;
         com.spire.presentation.drawing.ColorFormat recoveredValue290 = ((com.spire.presentation.ActiveSlide)(recoveredValue288)).spr_u2592__u2153_((com.spire.presentation.drawing.SchemeColor)(recoveredValue289));
         com.spire.presentation.packages.sprmqja recoveredValue291 = ((com.spire.presentation.drawing.ColorFormat)(recoveredValue290)).spr_u2121__u2539_();
         ((java.lang.Object[])(recoveredValue287))[11] = recoveredValue291;
         com.spire.presentation.packages.sprmqja[] recoveredValue292 = com.spire.presentation.charts.entity.ChartSeriesDataFormat.spr_u203B_;
         ((com.spire.presentation.packages.sprnrba)(recoveredValue2)).spr_u2538__u2026_((com.spire.presentation.packages.sprmqja[])(recoveredValue292));
         int recoveredValue373;
         tryExitrecoveredValue293: {
   try {
            com.spire.presentation.collections.ChartSeriesFormatCollection recoveredValue294 = ((com.spire.presentation.packages.sprebca)(recoveredValue4)).getSeries();
            int recoveredValue295 = ((com.spire.presentation.collections.ChartSeriesFormatCollection)(recoveredValue294)).size();
            int recoveredValue296 = recoveredValue295;
            com.spire.presentation.packages.sprmqja[] recoveredValue297 = ((com.spire.presentation.packages.sprnrba)(recoveredValue2)).spr_u233C__u2109_((int)(2), (int)(recoveredValue296));
            com.spire.presentation.charts.entity.ChartSeriesDataFormat.spr_u2020_ = recoveredValue297;
            recoveredValue373 = (int)(recoveredValue296);
            break tryExitrecoveredValue293;
         } catch (java.lang.Exception recoveredValue299) {
            java.io.PrintStream recoveredValue300 = java.lang.System.out;
            java.lang.String recoveredValue301 = "\u000e2=w=?,w*8<9=w&1i$,% 2:w!6:w:8$2i2;%&%";
            java.lang.String recoveredValue302 = com.spire.presentation.packages.sprjyy.spr_u2156__u201C_((java.lang.String)(recoveredValue301));
            ((java.io.PrintStream)(recoveredValue300)).print((java.lang.String)(recoveredValue302));
            com.spire.presentation.charts.entity.ChartEffectFormat recoveredValue303 = ((com.spire.presentation.charts.entity.ChartSeriesDataFormat)(this)).spr_u215A__u3020_();
            com.spire.presentation.charts.IChartGridLine recoveredValue304 = ((com.spire.presentation.charts.entity.ChartEffectFormat)(recoveredValue303)).getLine();
            com.spire.presentation.drawing.FillFormatType recoveredValue305 = ((com.spire.presentation.charts.IChartGridLine)(recoveredValue304)).getFillType();
            com.spire.presentation.drawing.FillFormatType recoveredValue306 = com.spire.presentation.drawing.FillFormatType.UN_DEFINED;
            if (!(((java.lang.Object)(recoveredValue305)) == ((java.lang.Object)(recoveredValue306)))) {
               com.spire.presentation.charts.entity.ChartEffectFormat recoveredValue307 = ((com.spire.presentation.charts.entity.ChartSeriesDataFormat)(this)).spr_u215A__u3020_();
               com.spire.presentation.charts.IChartGridLine recoveredValue308 = ((com.spire.presentation.charts.entity.ChartEffectFormat)(recoveredValue307)).getLine();
               com.spire.presentation.drawing.LineFillFormat recoveredValue309 = ((com.spire.presentation.charts.IChartGridLine)(recoveredValue308)).getFillFormat();
               com.spire.presentation.drawing.ColorFormat recoveredValue310 = ((com.spire.presentation.drawing.LineFillFormat)(recoveredValue309)).spr_u2019_;
               com.spire.presentation.drawing.SchemeColor recoveredValue311 = ((com.spire.presentation.drawing.ColorFormat)(recoveredValue310)).getSchemeColor();
               com.spire.presentation.drawing.SchemeColor recoveredValue312 = com.spire.presentation.drawing.SchemeColor.NONE;
               if (((java.lang.Object)(recoveredValue311)) == ((java.lang.Object)(recoveredValue312))) {
                  return;
               } else {
                  com.spire.presentation.packages.sprmqja[] recoveredValue313 = ((com.spire.presentation.packages.sprnrba)(recoveredValue2)).spr_u2020__u250D_();
                  int recoveredValue314 = recoveredValue313.length;
                  com.spire.presentation.charts.entity.ChartEffectFormat recoveredValue315 = ((com.spire.presentation.charts.entity.ChartSeriesDataFormat)(this)).spr_u215A__u3020_();
                  com.spire.presentation.charts.IChartGridLine recoveredValue316 = ((com.spire.presentation.charts.entity.ChartEffectFormat)(recoveredValue315)).getLine();
                  com.spire.presentation.drawing.LineFillFormat recoveredValue317 = ((com.spire.presentation.charts.IChartGridLine)(recoveredValue316)).getFillFormat();
                  com.spire.presentation.drawing.ColorFormat recoveredValue318 = ((com.spire.presentation.drawing.LineFillFormat)(recoveredValue317)).spr_u2019_;
                  int recoveredValue319 = ((com.spire.presentation.drawing.ColorFormat)(recoveredValue318)).spr_u2018_;
                  if (recoveredValue314 <= recoveredValue319) {
                     return;
                  } else {
                     com.spire.presentation.packages.sprmqja[] recoveredValue320 = ((com.spire.presentation.packages.sprnrba)(recoveredValue2)).spr_u2020__u250D_();
                     com.spire.presentation.charts.entity.ChartEffectFormat recoveredValue321 = ((com.spire.presentation.charts.entity.ChartSeriesDataFormat)(this)).spr_u215A__u3020_();
                     com.spire.presentation.charts.IChartGridLine recoveredValue322 = ((com.spire.presentation.charts.entity.ChartEffectFormat)(recoveredValue321)).getLine();
                     com.spire.presentation.drawing.LineFillFormat recoveredValue323 = ((com.spire.presentation.charts.IChartGridLine)(recoveredValue322)).getFillFormat();
                     com.spire.presentation.drawing.ColorFormat recoveredValue324 = ((com.spire.presentation.drawing.LineFillFormat)(recoveredValue323)).spr_u2019_;
                     int recoveredValue325 = ((com.spire.presentation.drawing.ColorFormat)(recoveredValue324)).spr_u2018_;
                     com.spire.presentation.packages.sprmqja recoveredValue326 = recoveredValue320[recoveredValue325];
                     com.spire.presentation.packages.sprmqja recoveredValue327 = recoveredValue326;
                     com.spire.presentation.packages.sprodr recoveredValue329 = new com.spire.presentation.packages.sprodr((com.spire.presentation.packages.sprmqja)(recoveredValue327));
                     com.spire.presentation.packages.sprodr recoveredValue330 = recoveredValue329;
                     com.spire.presentation.charts.entity.ChartEffectFormat recoveredValue331 = ((com.spire.presentation.charts.entity.ChartSeriesDataFormat)(this)).spr_u215A__u3020_();
                     com.spire.presentation.charts.IChartGridLine recoveredValue332 = ((com.spire.presentation.charts.entity.ChartEffectFormat)(recoveredValue331)).getLine();
                     com.spire.presentation.drawing.ColorFormat recoveredValue333 = ((com.spire.presentation.charts.IChartGridLine)(recoveredValue332)).getSolidFillColor();
                     com.spire.presentation.packages.spricr recoveredValue334 = ((com.spire.presentation.drawing.ColorFormat)(recoveredValue333)).spr_u2122__u2557_();
                     ((com.spire.presentation.packages.spricr)(recoveredValue334)).spr_u257D__u253B_((com.spire.presentation.packages.sprodr)(recoveredValue330));
                     com.spire.presentation.charts.entity.ChartEffectFormat recoveredValue335 = ((com.spire.presentation.charts.entity.ChartSeriesDataFormat)(this)).spr_u215A__u3020_();
                     com.spire.presentation.charts.IChartGridLine recoveredValue336 = ((com.spire.presentation.charts.entity.ChartEffectFormat)(recoveredValue335)).getLine();
                     com.spire.presentation.drawing.ColorFormat recoveredValue337 = ((com.spire.presentation.charts.IChartGridLine)(recoveredValue336)).getSolidFillColor();
                     com.spire.presentation.packages.sprmqja recoveredValue338 = ((com.spire.presentation.packages.sprodr)(recoveredValue330)).spr_u224C__u00B6_();
                     ((com.spire.presentation.drawing.ColorFormat)(recoveredValue337)).spr_u25A9__u00A7_((com.spire.presentation.packages.sprmqja)(recoveredValue338));
                     return;
                  }
               }
            }
            int recoveredValue339 = ((com.spire.presentation.charts.entity.ChartSeriesDataFormat)(this)).spr_u00A9_;
            com.spire.presentation.packages.sprmqja[] recoveredValue340 = com.spire.presentation.charts.entity.ChartSeriesDataFormat.spr_u2020_;
            int recoveredValue341 = recoveredValue340.length;
            if (recoveredValue339 < recoveredValue341) {
               int recoveredValue342 = ((com.spire.presentation.charts.entity.ChartSeriesDataFormat)(this)).spr_u00A9_;
               com.spire.presentation.packages.sprmqja[] recoveredValue343 = com.spire.presentation.charts.entity.ChartSeriesDataFormat.spr_u2020_;
               int recoveredValue344 = recoveredValue343.length;
               if (recoveredValue342 >= recoveredValue344) {
                  return;
               } else {
                  com.spire.presentation.charts.entity.ChartEffectFormat recoveredValue345 = ((com.spire.presentation.charts.entity.ChartSeriesDataFormat)(this)).spr_u215A__u3020_();
                  com.spire.presentation.charts.IChartGridLine recoveredValue346 = ((com.spire.presentation.charts.entity.ChartEffectFormat)(recoveredValue345)).getLine();
                  com.spire.presentation.drawing.ColorFormat recoveredValue347 = ((com.spire.presentation.charts.IChartGridLine)(recoveredValue346)).getSolidFillColor();
                  com.spire.presentation.packages.sprmqja[] recoveredValue348 = com.spire.presentation.charts.entity.ChartSeriesDataFormat.spr_u2020_;
                  int recoveredValue349 = ((com.spire.presentation.charts.entity.ChartSeriesDataFormat)(this)).spr_u00A9_;
                  com.spire.presentation.packages.sprmqja recoveredValue350 = recoveredValue348[recoveredValue349];
                  ((com.spire.presentation.drawing.ColorFormat)(recoveredValue347)).spr_u25A9__u00A7_((com.spire.presentation.packages.sprmqja)(recoveredValue350));
                  return;
               }
            } else {
               int recoveredValue351 = ((com.spire.presentation.charts.entity.ChartSeriesDataFormat)(this)).spr_u00A9_;
               com.spire.presentation.packages.sprmqja[] recoveredValue352 = com.spire.presentation.charts.entity.ChartSeriesDataFormat.spr_u2020_;
               int recoveredValue353 = recoveredValue352.length;
               int recoveredValue354 = (2 * recoveredValue353);
               if (!(recoveredValue351 >= recoveredValue354)) {
                  com.spire.presentation.charts.entity.ChartEffectFormat recoveredValue355 = ((com.spire.presentation.charts.entity.ChartSeriesDataFormat)(this)).spr_u215A__u3020_();
                  com.spire.presentation.charts.IChartGridLine recoveredValue356 = ((com.spire.presentation.charts.entity.ChartEffectFormat)(recoveredValue355)).getLine();
                  com.spire.presentation.drawing.ColorFormat recoveredValue357 = ((com.spire.presentation.charts.IChartGridLine)(recoveredValue356)).getSolidFillColor();
                  com.spire.presentation.packages.sprmqja[] recoveredValue358 = com.spire.presentation.charts.entity.ChartSeriesDataFormat.spr_u2020_;
                  int recoveredValue359 = ((com.spire.presentation.charts.entity.ChartSeriesDataFormat)(this)).spr_u00A9_;
                  com.spire.presentation.packages.sprmqja[] recoveredValue360 = com.spire.presentation.charts.entity.ChartSeriesDataFormat.spr_u2020_;
                  int recoveredValue361 = recoveredValue360.length;
                  int recoveredValue362 = (recoveredValue359 - recoveredValue361);
                  com.spire.presentation.packages.sprmqja recoveredValue363 = recoveredValue358[recoveredValue362];
                  ((com.spire.presentation.drawing.ColorFormat)(recoveredValue357)).spr_u25A9__u00A7_((com.spire.presentation.packages.sprmqja)(recoveredValue363));
                  return;
               }
               int recoveredValue364 = ((com.spire.presentation.charts.entity.ChartSeriesDataFormat)(this)).spr_u00A9_;
               com.spire.presentation.packages.sprmqja[] recoveredValue365 = com.spire.presentation.charts.entity.ChartSeriesDataFormat.spr_u2020_;
               int recoveredValue366 = recoveredValue365.length;
               if (recoveredValue364 >= recoveredValue366) {
                  return;
               } else {
                  com.spire.presentation.charts.entity.ChartEffectFormat recoveredValue367 = ((com.spire.presentation.charts.entity.ChartSeriesDataFormat)(this)).spr_u215A__u3020_();
                  com.spire.presentation.charts.IChartGridLine recoveredValue368 = ((com.spire.presentation.charts.entity.ChartEffectFormat)(recoveredValue367)).getLine();
                  com.spire.presentation.drawing.ColorFormat recoveredValue369 = ((com.spire.presentation.charts.IChartGridLine)(recoveredValue368)).getSolidFillColor();
                  com.spire.presentation.packages.sprmqja[] recoveredValue370 = com.spire.presentation.charts.entity.ChartSeriesDataFormat.spr_u2020_;
                  int recoveredValue371 = ((com.spire.presentation.charts.entity.ChartSeriesDataFormat)(this)).spr_u00A9_;
                  com.spire.presentation.packages.sprmqja recoveredValue372 = recoveredValue370[recoveredValue371];
                  ((com.spire.presentation.drawing.ColorFormat)(recoveredValue369)).spr_u25A9__u00A7_((com.spire.presentation.packages.sprmqja)(recoveredValue372));
                  return;
               }
            }
         }
         }
         com.spire.presentation.charts.entity.ChartEffectFormat recoveredValue374 = ((com.spire.presentation.charts.entity.ChartSeriesDataFormat)(this)).spr_u215A__u3020_();
         com.spire.presentation.charts.IChartGridLine recoveredValue375 = ((com.spire.presentation.charts.entity.ChartEffectFormat)(recoveredValue374)).getLine();
         com.spire.presentation.drawing.FillFormatType recoveredValue376 = ((com.spire.presentation.charts.IChartGridLine)(recoveredValue375)).getFillType();
         com.spire.presentation.drawing.FillFormatType recoveredValue377 = com.spire.presentation.drawing.FillFormatType.UN_DEFINED;
         if (!(((java.lang.Object)(recoveredValue376)) == ((java.lang.Object)(recoveredValue377)))) {
            com.spire.presentation.charts.entity.ChartEffectFormat recoveredValue378 = ((com.spire.presentation.charts.entity.ChartSeriesDataFormat)(this)).spr_u215A__u3020_();
            com.spire.presentation.charts.IChartGridLine recoveredValue379 = ((com.spire.presentation.charts.entity.ChartEffectFormat)(recoveredValue378)).getLine();
            com.spire.presentation.drawing.LineFillFormat recoveredValue380 = ((com.spire.presentation.charts.IChartGridLine)(recoveredValue379)).getFillFormat();
            com.spire.presentation.drawing.ColorFormat recoveredValue381 = ((com.spire.presentation.drawing.LineFillFormat)(recoveredValue380)).spr_u2019_;
            com.spire.presentation.drawing.SchemeColor recoveredValue382 = ((com.spire.presentation.drawing.ColorFormat)(recoveredValue381)).getSchemeColor();
            com.spire.presentation.drawing.SchemeColor recoveredValue383 = com.spire.presentation.drawing.SchemeColor.NONE;
            if (((java.lang.Object)(recoveredValue382)) == ((java.lang.Object)(recoveredValue383))) {
               return;
            } else {
               com.spire.presentation.packages.sprmqja[] recoveredValue384 = ((com.spire.presentation.packages.sprnrba)(recoveredValue2)).spr_u2020__u250D_();
               int recoveredValue385 = recoveredValue384.length;
               com.spire.presentation.charts.entity.ChartEffectFormat recoveredValue386 = ((com.spire.presentation.charts.entity.ChartSeriesDataFormat)(this)).spr_u215A__u3020_();
               com.spire.presentation.charts.IChartGridLine recoveredValue387 = ((com.spire.presentation.charts.entity.ChartEffectFormat)(recoveredValue386)).getLine();
               com.spire.presentation.drawing.LineFillFormat recoveredValue388 = ((com.spire.presentation.charts.IChartGridLine)(recoveredValue387)).getFillFormat();
               com.spire.presentation.drawing.ColorFormat recoveredValue389 = ((com.spire.presentation.drawing.LineFillFormat)(recoveredValue388)).spr_u2019_;
               int recoveredValue390 = ((com.spire.presentation.drawing.ColorFormat)(recoveredValue389)).spr_u2018_;
               if (recoveredValue385 <= recoveredValue390) {
                  return;
               } else {
                  com.spire.presentation.packages.sprmqja[] recoveredValue391 = ((com.spire.presentation.packages.sprnrba)(recoveredValue2)).spr_u2020__u250D_();
                  com.spire.presentation.charts.entity.ChartEffectFormat recoveredValue392 = ((com.spire.presentation.charts.entity.ChartSeriesDataFormat)(this)).spr_u215A__u3020_();
                  com.spire.presentation.charts.IChartGridLine recoveredValue393 = ((com.spire.presentation.charts.entity.ChartEffectFormat)(recoveredValue392)).getLine();
                  com.spire.presentation.drawing.LineFillFormat recoveredValue394 = ((com.spire.presentation.charts.IChartGridLine)(recoveredValue393)).getFillFormat();
                  com.spire.presentation.drawing.ColorFormat recoveredValue395 = ((com.spire.presentation.drawing.LineFillFormat)(recoveredValue394)).spr_u2019_;
                  int recoveredValue396 = ((com.spire.presentation.drawing.ColorFormat)(recoveredValue395)).spr_u2018_;
                  com.spire.presentation.packages.sprmqja recoveredValue397 = recoveredValue391[recoveredValue396];
                  com.spire.presentation.packages.sprmqja recoveredValue398 = recoveredValue397;
                  com.spire.presentation.packages.sprodr recoveredValue400 = new com.spire.presentation.packages.sprodr((com.spire.presentation.packages.sprmqja)(recoveredValue398));
                  com.spire.presentation.packages.sprodr recoveredValue401 = recoveredValue400;
                  com.spire.presentation.charts.entity.ChartEffectFormat recoveredValue402 = ((com.spire.presentation.charts.entity.ChartSeriesDataFormat)(this)).spr_u215A__u3020_();
                  com.spire.presentation.charts.IChartGridLine recoveredValue403 = ((com.spire.presentation.charts.entity.ChartEffectFormat)(recoveredValue402)).getLine();
                  com.spire.presentation.drawing.ColorFormat recoveredValue404 = ((com.spire.presentation.charts.IChartGridLine)(recoveredValue403)).getSolidFillColor();
                  com.spire.presentation.packages.spricr recoveredValue405 = ((com.spire.presentation.drawing.ColorFormat)(recoveredValue404)).spr_u2122__u2557_();
                  ((com.spire.presentation.packages.spricr)(recoveredValue405)).spr_u257D__u253B_((com.spire.presentation.packages.sprodr)(recoveredValue401));
                  com.spire.presentation.charts.entity.ChartEffectFormat recoveredValue406 = ((com.spire.presentation.charts.entity.ChartSeriesDataFormat)(this)).spr_u215A__u3020_();
                  com.spire.presentation.charts.IChartGridLine recoveredValue407 = ((com.spire.presentation.charts.entity.ChartEffectFormat)(recoveredValue406)).getLine();
                  com.spire.presentation.drawing.ColorFormat recoveredValue408 = ((com.spire.presentation.charts.IChartGridLine)(recoveredValue407)).getSolidFillColor();
                  com.spire.presentation.packages.sprmqja recoveredValue409 = ((com.spire.presentation.packages.sprodr)(recoveredValue401)).spr_u224C__u00B6_();
                  ((com.spire.presentation.drawing.ColorFormat)(recoveredValue408)).spr_u25A9__u00A7_((com.spire.presentation.packages.sprmqja)(recoveredValue409));
                  return;
               }
            }
         }
         int recoveredValue410 = ((com.spire.presentation.charts.entity.ChartSeriesDataFormat)(this)).spr_u00A9_;
         com.spire.presentation.packages.sprmqja[] recoveredValue411 = com.spire.presentation.charts.entity.ChartSeriesDataFormat.spr_u2020_;
         int recoveredValue412 = recoveredValue411.length;
         if (recoveredValue410 < recoveredValue412) {
            int recoveredValue413 = ((com.spire.presentation.charts.entity.ChartSeriesDataFormat)(this)).spr_u00A9_;
            com.spire.presentation.packages.sprmqja[] recoveredValue414 = com.spire.presentation.charts.entity.ChartSeriesDataFormat.spr_u2020_;
            int recoveredValue415 = recoveredValue414.length;
            if (recoveredValue413 >= recoveredValue415) {
               return;
            } else {
               com.spire.presentation.charts.entity.ChartEffectFormat recoveredValue416 = ((com.spire.presentation.charts.entity.ChartSeriesDataFormat)(this)).spr_u215A__u3020_();
               com.spire.presentation.charts.IChartGridLine recoveredValue417 = ((com.spire.presentation.charts.entity.ChartEffectFormat)(recoveredValue416)).getLine();
               com.spire.presentation.drawing.ColorFormat recoveredValue418 = ((com.spire.presentation.charts.IChartGridLine)(recoveredValue417)).getSolidFillColor();
               com.spire.presentation.packages.sprmqja[] recoveredValue419 = com.spire.presentation.charts.entity.ChartSeriesDataFormat.spr_u2020_;
               int recoveredValue420 = ((com.spire.presentation.charts.entity.ChartSeriesDataFormat)(this)).spr_u00A9_;
               com.spire.presentation.packages.sprmqja recoveredValue421 = recoveredValue419[recoveredValue420];
               ((com.spire.presentation.drawing.ColorFormat)(recoveredValue418)).spr_u25A9__u00A7_((com.spire.presentation.packages.sprmqja)(recoveredValue421));
               return;
            }
         } else {
            int recoveredValue422 = ((com.spire.presentation.charts.entity.ChartSeriesDataFormat)(this)).spr_u00A9_;
            com.spire.presentation.packages.sprmqja[] recoveredValue423 = com.spire.presentation.charts.entity.ChartSeriesDataFormat.spr_u2020_;
            int recoveredValue424 = recoveredValue423.length;
            int recoveredValue425 = (2 * recoveredValue424);
            if (!(recoveredValue422 >= recoveredValue425)) {
               com.spire.presentation.charts.entity.ChartEffectFormat recoveredValue426 = ((com.spire.presentation.charts.entity.ChartSeriesDataFormat)(this)).spr_u215A__u3020_();
               com.spire.presentation.charts.IChartGridLine recoveredValue427 = ((com.spire.presentation.charts.entity.ChartEffectFormat)(recoveredValue426)).getLine();
               com.spire.presentation.drawing.ColorFormat recoveredValue428 = ((com.spire.presentation.charts.IChartGridLine)(recoveredValue427)).getSolidFillColor();
               com.spire.presentation.packages.sprmqja[] recoveredValue429 = com.spire.presentation.charts.entity.ChartSeriesDataFormat.spr_u2020_;
               int recoveredValue430 = ((com.spire.presentation.charts.entity.ChartSeriesDataFormat)(this)).spr_u00A9_;
               com.spire.presentation.packages.sprmqja[] recoveredValue431 = com.spire.presentation.charts.entity.ChartSeriesDataFormat.spr_u2020_;
               int recoveredValue432 = recoveredValue431.length;
               int recoveredValue433 = (recoveredValue430 - recoveredValue432);
               com.spire.presentation.packages.sprmqja recoveredValue434 = recoveredValue429[recoveredValue433];
               ((com.spire.presentation.drawing.ColorFormat)(recoveredValue428)).spr_u25A9__u00A7_((com.spire.presentation.packages.sprmqja)(recoveredValue434));
               return;
            }
            int recoveredValue435 = ((com.spire.presentation.charts.entity.ChartSeriesDataFormat)(this)).spr_u00A9_;
            com.spire.presentation.packages.sprmqja[] recoveredValue436 = com.spire.presentation.charts.entity.ChartSeriesDataFormat.spr_u2020_;
            int recoveredValue437 = recoveredValue436.length;
            if (recoveredValue435 >= recoveredValue437) {
               return;
            } else {
               com.spire.presentation.charts.entity.ChartEffectFormat recoveredValue438 = ((com.spire.presentation.charts.entity.ChartSeriesDataFormat)(this)).spr_u215A__u3020_();
               com.spire.presentation.charts.IChartGridLine recoveredValue439 = ((com.spire.presentation.charts.entity.ChartEffectFormat)(recoveredValue438)).getLine();
               com.spire.presentation.drawing.ColorFormat recoveredValue440 = ((com.spire.presentation.charts.IChartGridLine)(recoveredValue439)).getSolidFillColor();
               com.spire.presentation.packages.sprmqja[] recoveredValue441 = com.spire.presentation.charts.entity.ChartSeriesDataFormat.spr_u2020_;
               int recoveredValue442 = ((com.spire.presentation.charts.entity.ChartSeriesDataFormat)(this)).spr_u00A9_;
               com.spire.presentation.packages.sprmqja recoveredValue443 = recoveredValue441[recoveredValue442];
               ((com.spire.presentation.drawing.ColorFormat)(recoveredValue440)).spr_u25A9__u00A7_((com.spire.presentation.packages.sprmqja)(recoveredValue443));
               return;
            }
         }
      }
   }
}
