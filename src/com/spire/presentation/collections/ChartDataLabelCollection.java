package com.spire.presentation.collections;

import com.spire.presentation.DocumentEditException;
import com.spire.presentation.ITextFrameProperties;
import com.spire.presentation.ParagraphEx;
import com.spire.presentation.PortionFormatEx;
import com.spire.presentation.TextAutofitType;
import com.spire.presentation.TextLineFormat;
import com.spire.presentation.TriState;
import com.spire.presentation.charts.ChartDataLabelPosition;
import com.spire.presentation.charts.ChartType;
import com.spire.presentation.charts.DataLabelShapeType;
import com.spire.presentation.charts.IChartGridLine;
import com.spire.presentation.charts.entity.ChartDataLabel;
import com.spire.presentation.charts.entity.ChartEffectFormat;
import com.spire.presentation.charts.entity.ChartSeriesDataFormat;
import com.spire.presentation.drawing.EffectDag;
import com.spire.presentation.drawing.FillFormat;
import com.spire.presentation.drawing.FillFormatType;
import com.spire.presentation.drawing.FormatThreeD;
import com.spire.presentation.packages.sprbgca;
import com.spire.presentation.packages.sprcnba;
import com.spire.presentation.packages.sprczba;
import com.spire.presentation.packages.sprecz;
import com.spire.presentation.packages.spresca;
import com.spire.presentation.packages.sprfpz;
import com.spire.presentation.packages.sprhfr;
import com.spire.presentation.packages.sprigk;
import com.spire.presentation.packages.sprjtba;
import com.spire.presentation.packages.sprjyba;
import com.spire.presentation.packages.sprlep;
import com.spire.presentation.packages.sprmqja;
import com.spire.presentation.packages.sprnwba;
import com.spire.presentation.packages.sproq;
import com.spire.presentation.packages.sprovja;
import com.spire.presentation.packages.sprpqba;
import com.spire.presentation.packages.sprqlba;
import com.spire.presentation.packages.sprtca;
import com.spire.presentation.packages.sprtpba;
import com.spire.presentation.packages.sprvnca;
import com.spire.presentation.packages.sprwvn;
import com.spire.presentation.packages.sprxbca;
import com.spire.presentation.packages.spryaca;
import com.spire.presentation.packages.sprzbca;
import java.lang.reflect.InvocationTargetException;
import java.util.Iterator;

public class ChartDataLabelCollection implements sproq {
   public boolean spr_u2023_;
   public DataLabelShapeType spr_u2013_;
   public boolean spr_uFEFF__u2014_;
   public boolean spr_u00AC_;
   public ChartSeriesDataFormat spr_uFE3B_;
   public boolean spr_u203B_;
   public String spr_u00A7_;
   public boolean spr_u2046_;
   public TriState spr_u2122_;
   public sprczba spr_u2021_;
   public String spr_u2022_;
   public ChartDataLabelPosition spr_u00AE_;
   public boolean spr_u00A9_;
   public sprwvn spr_u2019_ ;
   public sprczba spr_u00B6_;
   public String spr_u201C_;
   public boolean spr_u2018_;
   public boolean spr_u2020_;
   public ChartEffectFormat spr_u2026_;
   public boolean spr_u203C_;
   public sprxbca spr_u201D_;
   public sprhfr spr_u2031_;

   public void setSeriesNameVisible(boolean i) {
      this.spr_u2020_ = (boolean)i;
   }

   public String getNumberFormat() {
      return this.spr_u201C_;
   }

   public EffectDag getEffect() {
      return this.spr_u215A__u3020_/* $VF was: spr⅚〠 */().getEffect();
   }

   public void setLeaderLinesVisible(boolean i) {
      ChartType a;
      if ((a = this.spr_uFE3B_.spr_u244A_.getType()) != ChartType.PIE
         && a != ChartType.PIE_3_D
         && a != ChartType.PIE_3_D_EXPLODED
         && a != ChartType.PIE_BAR
         && a != ChartType.PIE_EXPLODED
         && a != ChartType.PIE_OF_PIE
         && a != ChartType.DOUGHNUT_EXPLODED
         && a != ChartType.DOUGHNUT) {
         this.spr_u2046_ = (boolean)i;
      } else {
         this.spr_u00A9_ = (boolean)i;
      }
   }

   public void setCategoryNameVisible(boolean i) {
      this.spr_u2023_ = (boolean)i;
   }

   public void spr_u222D_/* $VF was: spr∭ */() {
      this.spr_u2019_.clear();
   }

   public void isDelete(boolean i) {
      this.spr_u2122_ = i ? TriState.TRUE : TriState.FALSE;
   }

   

   public IChartGridLine getLine() {
      return this.spr_u215A__u3020_/* $VF was: spr⅚〠 */().getLine();
   }

   public void spr_u2591__u3020_/* $VF was: spr░〠 */(ChartEffectFormat charteffectformat) {
      this.spr_u2026_ = charteffectformat;
   }

   public void setLegendKeyVisible(boolean i) {
      this.spr_u203B_ = (boolean)i;
   }

   public ChartDataLabel add() {
      ChartDataLabel chartdatalabel = null;

      ChartDataLabelCollection chartdatalabelcollection1;
      label28: {
         try {
            chartdatalabel = new ChartDataLabel(this.spr_uFE3B_);
         } catch (IllegalAccessException illegalaccessexception) {
            chartdatalabelcollection1 = this;
            illegalaccessexception.printStackTrace();
            break label28;
         } catch (InvocationTargetException invocationtargetexception) {
            chartdatalabelcollection1 = this;
            invocationtargetexception.printStackTrace();
            break label28;
         } catch (InstantiationException instantiationexception) {
            chartdatalabelcollection1 = this;
            instantiationexception.printStackTrace();
            break label28;
         }

         chartdatalabelcollection1 = this;
      }

      int i = sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(chartdatalabelcollection1.spr_u2019_, chartdatalabel);
      int a;
      ((ChartDataLabel)this.spr_u2019_.get(i)).spr_u2020_ = (a = this.spr_u2527__u3027_/* $VF was: spr┧〧 */()) <= 0 && this.spr_u2019_.size() <= 1 ? 0 : a + 1;
      return chartdatalabel;
   }

   public FormatThreeD getEffect3D() {
      return this.spr_u215A__u3020_/* $VF was: spr⅚〠 */().getEffect3D();
   }

   public void setLabelValueVisible(boolean i) {
      this.spr_u00AC_ = (boolean)i;
   }

   public void remove(ChartDataLabel chartdatalabel) {
      int a;
      for (int j = a = 0; j < this.spr_u2019_.size(); j = ++a) {
         if (chartdatalabel == this.spr_u2019_.get(a)) {
            this.spr_u2019_.remove(a);
            return;
         }
      }
   }

   public int spr_u2527__u3027_/* $VF was: spr┧〧 */() {
      int i = 0;

      for (Object __recoveredObject312 : this.spr_u2019_) { ChartDataLabel chartdatalabel = (ChartDataLabel)__recoveredObject312;
         if (i < chartdatalabel.spr_u2020_) {
            i = chartdatalabel.spr_u2020_;
         }
      }

      return i;
   }

   public String getSeparator() {
      return this.spr_u00A7_;
   }

   public ChartDataLabelPosition getPosition() {
      return this.spr_u00AE_;
   }

   public boolean getPercentValueVisible() {
      return this.spr_u203C_;
   }

   public boolean getBubbleSizeVisible() {
      return this.spr_uFEFF__u2014_;
   }

   public void setSeparator(String s) {
      this.spr_u00A7_ = s;
   }

   public void setDataLabelShapeType(com.spire.presentation.charts.DataLabelShapeType arg0) {
      com.spire.presentation.charts.DataLabelShapeType recoveredValue0 = ((com.spire.presentation.collections.ChartDataLabelCollection)(this)).spr_u2013_;
      com.spire.presentation.charts.DataLabelShapeType recoveredValue1 = com.spire.presentation.charts.DataLabelShapeType.None;
      if (((java.lang.Object)(recoveredValue0)) != ((java.lang.Object)(recoveredValue1))) {
         com.spire.presentation.charts.DataLabelShapeType recoveredValue2 = com.spire.presentation.charts.DataLabelShapeType.None;
         if (((java.lang.Object)(arg0)) != ((java.lang.Object)(recoveredValue2))) {
            ((com.spire.presentation.collections.ChartDataLabelCollection)(this)).spr_u2013_ = arg0;
            com.spire.presentation.packages.sprxbca recoveredValue3 = ((com.spire.presentation.collections.ChartDataLabelCollection)(this)).spr_u201D_;
            com.spire.presentation.TextAutofitType recoveredValue4 = com.spire.presentation.TextAutofitType.SHAPE;
            ((com.spire.presentation.packages.sprxbca)(recoveredValue3)).setAutofitType((com.spire.presentation.TextAutofitType)(recoveredValue4));
            int recoveredValue5 = 0;
            int recoveredValue6 = (int)(recoveredValue5);
            int recoveredValue7 = (int)(0);
            looprecoveredValue8: while (true) {
               com.spire.presentation.packages.sprwvn recoveredValue9 = ((com.spire.presentation.collections.ChartDataLabelCollection)(this)).spr_u2019_;
               int recoveredValue10 = ((com.spire.presentation.packages.sprwvn)(recoveredValue9)).size();
               if (recoveredValue7 >= recoveredValue10) {
                  return;
               } else {
                  com.spire.presentation.packages.sprwvn recoveredValue11 = ((com.spire.presentation.collections.ChartDataLabelCollection)(this)).spr_u2019_;
                  java.lang.Object recoveredValue12 = ((com.spire.presentation.packages.sprwvn)(recoveredValue11)).get((int)(recoveredValue6));
                  java.lang.Class recoveredValue13 = com.spire.presentation.charts.entity.ChartDataLabel.class;
                  java.lang.Object recoveredValue14 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue12), (java.lang.Class)(recoveredValue13));
                  com.spire.presentation.charts.entity.ChartDataLabel recoveredValue15 = (com.spire.presentation.charts.entity.ChartDataLabel)((java.lang.Object)(recoveredValue14));
                  com.spire.presentation.charts.entity.ChartDataLabel recoveredValue16 = recoveredValue15;
                  if (recoveredValue15 == null) {
                     if (recoveredValue16 == null) {
                        int recoveredValue17 = recoveredValue6 + (1);
                        int recoveredValue18 = (int)(recoveredValue17);
                        int recoveredValue19 = (int)(recoveredValue17);
                        recoveredValue6 = recoveredValue18;
                        recoveredValue7 = recoveredValue19;
                        continue looprecoveredValue8;
                     } else {
                        com.spire.presentation.packages.sprxbca recoveredValue20 = ((com.spire.presentation.charts.entity.ChartDataLabel)(recoveredValue16)).spr_u2018_;
                        if (recoveredValue20 == null) {
                           int recoveredValue21 = recoveredValue6 + (1);
                           int recoveredValue22 = (int)(recoveredValue21);
                           int recoveredValue23 = (int)(recoveredValue21);
                           recoveredValue6 = recoveredValue22;
                           recoveredValue7 = recoveredValue23;
                           continue looprecoveredValue8;
                        } else {
                           com.spire.presentation.packages.sprxbca recoveredValue24 = ((com.spire.presentation.collections.ChartDataLabelCollection)(this)).spr_u201D_;
                           if (recoveredValue24 == null) {
                              com.spire.presentation.packages.sprxbca recoveredValue25 = ((com.spire.presentation.charts.entity.ChartDataLabel)(recoveredValue16)).spr_u2018_;
                              com.spire.presentation.TextAutofitType recoveredValue26 = com.spire.presentation.TextAutofitType.SHAPE;
                              ((com.spire.presentation.packages.sprxbca)(recoveredValue25)).setAutofitType((com.spire.presentation.TextAutofitType)(recoveredValue26));
                              int recoveredValue27 = recoveredValue6 + (1);
                              int recoveredValue28 = (int)(recoveredValue27);
                              int recoveredValue29 = (int)(recoveredValue27);
                              recoveredValue6 = recoveredValue28;
                              recoveredValue7 = recoveredValue29;
                              continue looprecoveredValue8;
                           } else {
                              tryExitrecoveredValue30: {
                        try {
                                 com.spire.presentation.packages.sprxbca recoveredValue31 = ((com.spire.presentation.charts.entity.ChartDataLabel)(recoveredValue16)).spr_u2018_;
                                 com.spire.presentation.packages.sprxbca recoveredValue32 = ((com.spire.presentation.collections.ChartDataLabelCollection)(this)).spr_u201D_;
                                 ((com.spire.presentation.packages.sprxbca)(recoveredValue31)).spr_u2578__u3027_((com.spire.presentation.packages.sprxbca)(recoveredValue32));
                                 
                                 break tryExitrecoveredValue30;
                              } catch (com.spire.presentation.DocumentEditException recoveredValue34) {
                                 ((com.spire.presentation.DocumentEditException)(recoveredValue34)).printStackTrace();
                                 com.spire.presentation.packages.sprxbca recoveredValue35 = ((com.spire.presentation.charts.entity.ChartDataLabel)(recoveredValue16)).spr_u2018_;
                                 com.spire.presentation.TextAutofitType recoveredValue36 = com.spire.presentation.TextAutofitType.SHAPE;
                                 ((com.spire.presentation.packages.sprxbca)(recoveredValue35)).setAutofitType((com.spire.presentation.TextAutofitType)(recoveredValue36));
                                 int recoveredValue37 = recoveredValue6 + (1);
                                 int recoveredValue38 = (int)(recoveredValue37);
                                 int recoveredValue39 = (int)(recoveredValue37);
                                 recoveredValue6 = recoveredValue38;
                                 recoveredValue7 = recoveredValue39;
                                 continue looprecoveredValue8;
                              }
                              }
                              com.spire.presentation.packages.sprxbca recoveredValue40 = ((com.spire.presentation.charts.entity.ChartDataLabel)(recoveredValue16)).spr_u2018_;
                              com.spire.presentation.TextAutofitType recoveredValue41 = com.spire.presentation.TextAutofitType.SHAPE;
                              ((com.spire.presentation.packages.sprxbca)(recoveredValue40)).setAutofitType((com.spire.presentation.TextAutofitType)(recoveredValue41));
                              int recoveredValue42 = recoveredValue6 + (1);
                              int recoveredValue43 = (int)(recoveredValue42);
                              int recoveredValue44 = (int)(recoveredValue42);
                              recoveredValue6 = recoveredValue43;
                              recoveredValue7 = recoveredValue44;
                              continue looprecoveredValue8;
                           }
                        }
                     }
                  } else {
                     com.spire.presentation.packages.sprfwba recoveredValue45 = ((com.spire.presentation.charts.entity.ChartDataLabel)(recoveredValue16)).spr_u00B6_;
                     if (recoveredValue45 == null) {
                        if (recoveredValue16 == null) {
                           int recoveredValue46 = recoveredValue6 + (1);
                           int recoveredValue47 = (int)(recoveredValue46);
                           int recoveredValue48 = (int)(recoveredValue46);
                           recoveredValue6 = recoveredValue47;
                           recoveredValue7 = recoveredValue48;
                           continue looprecoveredValue8;
                        } else {
                           com.spire.presentation.packages.sprxbca recoveredValue49 = ((com.spire.presentation.charts.entity.ChartDataLabel)(recoveredValue16)).spr_u2018_;
                           if (recoveredValue49 == null) {
                              int recoveredValue50 = recoveredValue6 + (1);
                              int recoveredValue51 = (int)(recoveredValue50);
                              int recoveredValue52 = (int)(recoveredValue50);
                              recoveredValue6 = recoveredValue51;
                              recoveredValue7 = recoveredValue52;
                              continue looprecoveredValue8;
                           } else {
                              com.spire.presentation.packages.sprxbca recoveredValue53 = ((com.spire.presentation.collections.ChartDataLabelCollection)(this)).spr_u201D_;
                              if (recoveredValue53 == null) {
                                 com.spire.presentation.packages.sprxbca recoveredValue54 = ((com.spire.presentation.charts.entity.ChartDataLabel)(recoveredValue16)).spr_u2018_;
                                 com.spire.presentation.TextAutofitType recoveredValue55 = com.spire.presentation.TextAutofitType.SHAPE;
                                 ((com.spire.presentation.packages.sprxbca)(recoveredValue54)).setAutofitType((com.spire.presentation.TextAutofitType)(recoveredValue55));
                                 int recoveredValue56 = recoveredValue6 + (1);
                                 int recoveredValue57 = (int)(recoveredValue56);
                                 int recoveredValue58 = (int)(recoveredValue56);
                                 recoveredValue6 = recoveredValue57;
                                 recoveredValue7 = recoveredValue58;
                                 continue looprecoveredValue8;
                              } else {
                                 tryExitrecoveredValue59: {
                           try {
                                    com.spire.presentation.packages.sprxbca recoveredValue60 = ((com.spire.presentation.charts.entity.ChartDataLabel)(recoveredValue16)).spr_u2018_;
                                    com.spire.presentation.packages.sprxbca recoveredValue61 = ((com.spire.presentation.collections.ChartDataLabelCollection)(this)).spr_u201D_;
                                    ((com.spire.presentation.packages.sprxbca)(recoveredValue60)).spr_u2578__u3027_((com.spire.presentation.packages.sprxbca)(recoveredValue61));
                                    
                                    break tryExitrecoveredValue59;
                                 } catch (com.spire.presentation.DocumentEditException recoveredValue63) {
                                    ((com.spire.presentation.DocumentEditException)(recoveredValue63)).printStackTrace();
                                    com.spire.presentation.packages.sprxbca recoveredValue64 = ((com.spire.presentation.charts.entity.ChartDataLabel)(recoveredValue16)).spr_u2018_;
                                    com.spire.presentation.TextAutofitType recoveredValue65 = com.spire.presentation.TextAutofitType.SHAPE;
                                    ((com.spire.presentation.packages.sprxbca)(recoveredValue64)).setAutofitType((com.spire.presentation.TextAutofitType)(recoveredValue65));
                                    int recoveredValue66 = recoveredValue6 + (1);
                                    int recoveredValue67 = (int)(recoveredValue66);
                                    int recoveredValue68 = (int)(recoveredValue66);
                                    recoveredValue6 = recoveredValue67;
                                    recoveredValue7 = recoveredValue68;
                                    continue looprecoveredValue8;
                                 }
                                 }
                                 com.spire.presentation.packages.sprxbca recoveredValue69 = ((com.spire.presentation.charts.entity.ChartDataLabel)(recoveredValue16)).spr_u2018_;
                                 com.spire.presentation.TextAutofitType recoveredValue70 = com.spire.presentation.TextAutofitType.SHAPE;
                                 ((com.spire.presentation.packages.sprxbca)(recoveredValue69)).setAutofitType((com.spire.presentation.TextAutofitType)(recoveredValue70));
                                 int recoveredValue71 = recoveredValue6 + (1);
                                 int recoveredValue72 = (int)(recoveredValue71);
                                 int recoveredValue73 = (int)(recoveredValue71);
                                 recoveredValue6 = recoveredValue72;
                                 recoveredValue7 = recoveredValue73;
                                 continue looprecoveredValue8;
                              }
                           }
                        }
                     } else {
                        com.spire.presentation.packages.sprfwba recoveredValue74 = ((com.spire.presentation.charts.entity.ChartDataLabel)(recoveredValue16)).spr_u00B6_;
                        com.spire.presentation.packages.sprxbca recoveredValue75 = ((com.spire.presentation.packages.sprfwba)(recoveredValue74)).spr_u2031_;
                        com.spire.presentation.TextAutofitType recoveredValue76 = com.spire.presentation.TextAutofitType.SHAPE;
                        ((com.spire.presentation.packages.sprxbca)(recoveredValue75)).setAutofitType((com.spire.presentation.TextAutofitType)(recoveredValue76));
                        int recoveredValue77 = recoveredValue6 + (1);
                        int recoveredValue78 = (int)(recoveredValue77);
                        int recoveredValue79 = (int)(recoveredValue77);
                        recoveredValue6 = recoveredValue78;
                        recoveredValue7 = recoveredValue79;
                        continue looprecoveredValue8;
                     }
                  }
               }
            }
         } else {
            com.spire.presentation.drawing.FillFormat recoveredValue80 = ((com.spire.presentation.collections.ChartDataLabelCollection)(this)).getFill();
            com.spire.presentation.drawing.FillFormatType recoveredValue81 = com.spire.presentation.drawing.FillFormatType.NONE;
            ((com.spire.presentation.drawing.FillFormat)(recoveredValue80)).setFillType((com.spire.presentation.drawing.FillFormatType)(recoveredValue81));
            com.spire.presentation.charts.IChartGridLine recoveredValue82 = ((com.spire.presentation.collections.ChartDataLabelCollection)(this)).getLine();
            com.spire.presentation.drawing.FillFormatType recoveredValue83 = com.spire.presentation.drawing.FillFormatType.NONE;
            ((com.spire.presentation.charts.IChartGridLine)(recoveredValue82)).setFillType((com.spire.presentation.drawing.FillFormatType)(recoveredValue83));
            ((com.spire.presentation.collections.ChartDataLabelCollection)(this)).spr_u2013_ = arg0;
            com.spire.presentation.packages.sprxbca recoveredValue84 = ((com.spire.presentation.collections.ChartDataLabelCollection)(this)).spr_u201D_;
            com.spire.presentation.TextAutofitType recoveredValue85 = com.spire.presentation.TextAutofitType.SHAPE;
            ((com.spire.presentation.packages.sprxbca)(recoveredValue84)).setAutofitType((com.spire.presentation.TextAutofitType)(recoveredValue85));
            int recoveredValue86 = 0;
            int recoveredValue87 = (int)(recoveredValue86);
            int recoveredValue88 = (int)(0);
            looprecoveredValue89: while (true) {
               com.spire.presentation.packages.sprwvn recoveredValue90 = ((com.spire.presentation.collections.ChartDataLabelCollection)(this)).spr_u2019_;
               int recoveredValue91 = ((com.spire.presentation.packages.sprwvn)(recoveredValue90)).size();
               if (recoveredValue88 >= recoveredValue91) {
                  return;
               } else {
                  com.spire.presentation.packages.sprwvn recoveredValue92 = ((com.spire.presentation.collections.ChartDataLabelCollection)(this)).spr_u2019_;
                  java.lang.Object recoveredValue93 = ((com.spire.presentation.packages.sprwvn)(recoveredValue92)).get((int)(recoveredValue87));
                  java.lang.Class recoveredValue94 = com.spire.presentation.charts.entity.ChartDataLabel.class;
                  java.lang.Object recoveredValue95 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue93), (java.lang.Class)(recoveredValue94));
                  com.spire.presentation.charts.entity.ChartDataLabel recoveredValue96 = (com.spire.presentation.charts.entity.ChartDataLabel)((java.lang.Object)(recoveredValue95));
                  com.spire.presentation.charts.entity.ChartDataLabel recoveredValue97 = recoveredValue96;
                  if (recoveredValue96 == null) {
                     if (recoveredValue97 == null) {
                        int recoveredValue98 = recoveredValue87 + (1);
                        int recoveredValue99 = (int)(recoveredValue98);
                        int recoveredValue100 = (int)(recoveredValue98);
                        recoveredValue87 = recoveredValue99;
                        recoveredValue88 = recoveredValue100;
                        continue looprecoveredValue89;
                     } else {
                        com.spire.presentation.packages.sprxbca recoveredValue101 = ((com.spire.presentation.charts.entity.ChartDataLabel)(recoveredValue97)).spr_u2018_;
                        if (recoveredValue101 == null) {
                           int recoveredValue102 = recoveredValue87 + (1);
                           int recoveredValue103 = (int)(recoveredValue102);
                           int recoveredValue104 = (int)(recoveredValue102);
                           recoveredValue87 = recoveredValue103;
                           recoveredValue88 = recoveredValue104;
                           continue looprecoveredValue89;
                        } else {
                           com.spire.presentation.packages.sprxbca recoveredValue105 = ((com.spire.presentation.collections.ChartDataLabelCollection)(this)).spr_u201D_;
                           if (recoveredValue105 == null) {
                              com.spire.presentation.packages.sprxbca recoveredValue106 = ((com.spire.presentation.charts.entity.ChartDataLabel)(recoveredValue97)).spr_u2018_;
                              com.spire.presentation.TextAutofitType recoveredValue107 = com.spire.presentation.TextAutofitType.SHAPE;
                              ((com.spire.presentation.packages.sprxbca)(recoveredValue106)).setAutofitType((com.spire.presentation.TextAutofitType)(recoveredValue107));
                              int recoveredValue108 = recoveredValue87 + (1);
                              int recoveredValue109 = (int)(recoveredValue108);
                              int recoveredValue110 = (int)(recoveredValue108);
                              recoveredValue87 = recoveredValue109;
                              recoveredValue88 = recoveredValue110;
                              continue looprecoveredValue89;
                           } else {
                              tryExitrecoveredValue111: {
                        try {
                                 com.spire.presentation.packages.sprxbca recoveredValue112 = ((com.spire.presentation.charts.entity.ChartDataLabel)(recoveredValue97)).spr_u2018_;
                                 com.spire.presentation.packages.sprxbca recoveredValue113 = ((com.spire.presentation.collections.ChartDataLabelCollection)(this)).spr_u201D_;
                                 ((com.spire.presentation.packages.sprxbca)(recoveredValue112)).spr_u2578__u3027_((com.spire.presentation.packages.sprxbca)(recoveredValue113));
                                 
                                 break tryExitrecoveredValue111;
                              } catch (com.spire.presentation.DocumentEditException recoveredValue115) {
                                 ((com.spire.presentation.DocumentEditException)(recoveredValue115)).printStackTrace();
                                 com.spire.presentation.packages.sprxbca recoveredValue116 = ((com.spire.presentation.charts.entity.ChartDataLabel)(recoveredValue97)).spr_u2018_;
                                 com.spire.presentation.TextAutofitType recoveredValue117 = com.spire.presentation.TextAutofitType.SHAPE;
                                 ((com.spire.presentation.packages.sprxbca)(recoveredValue116)).setAutofitType((com.spire.presentation.TextAutofitType)(recoveredValue117));
                                 int recoveredValue118 = recoveredValue87 + (1);
                                 int recoveredValue119 = (int)(recoveredValue118);
                                 int recoveredValue120 = (int)(recoveredValue118);
                                 recoveredValue87 = recoveredValue119;
                                 recoveredValue88 = recoveredValue120;
                                 continue looprecoveredValue89;
                              }
                              }
                              com.spire.presentation.packages.sprxbca recoveredValue121 = ((com.spire.presentation.charts.entity.ChartDataLabel)(recoveredValue97)).spr_u2018_;
                              com.spire.presentation.TextAutofitType recoveredValue122 = com.spire.presentation.TextAutofitType.SHAPE;
                              ((com.spire.presentation.packages.sprxbca)(recoveredValue121)).setAutofitType((com.spire.presentation.TextAutofitType)(recoveredValue122));
                              int recoveredValue123 = recoveredValue87 + (1);
                              int recoveredValue124 = (int)(recoveredValue123);
                              int recoveredValue125 = (int)(recoveredValue123);
                              recoveredValue87 = recoveredValue124;
                              recoveredValue88 = recoveredValue125;
                              continue looprecoveredValue89;
                           }
                        }
                     }
                  } else {
                     com.spire.presentation.packages.sprfwba recoveredValue126 = ((com.spire.presentation.charts.entity.ChartDataLabel)(recoveredValue97)).spr_u00B6_;
                     if (recoveredValue126 == null) {
                        if (recoveredValue97 == null) {
                           int recoveredValue127 = recoveredValue87 + (1);
                           int recoveredValue128 = (int)(recoveredValue127);
                           int recoveredValue129 = (int)(recoveredValue127);
                           recoveredValue87 = recoveredValue128;
                           recoveredValue88 = recoveredValue129;
                           continue looprecoveredValue89;
                        } else {
                           com.spire.presentation.packages.sprxbca recoveredValue130 = ((com.spire.presentation.charts.entity.ChartDataLabel)(recoveredValue97)).spr_u2018_;
                           if (recoveredValue130 == null) {
                              int recoveredValue131 = recoveredValue87 + (1);
                              int recoveredValue132 = (int)(recoveredValue131);
                              int recoveredValue133 = (int)(recoveredValue131);
                              recoveredValue87 = recoveredValue132;
                              recoveredValue88 = recoveredValue133;
                              continue looprecoveredValue89;
                           } else {
                              com.spire.presentation.packages.sprxbca recoveredValue134 = ((com.spire.presentation.collections.ChartDataLabelCollection)(this)).spr_u201D_;
                              if (recoveredValue134 == null) {
                                 com.spire.presentation.packages.sprxbca recoveredValue135 = ((com.spire.presentation.charts.entity.ChartDataLabel)(recoveredValue97)).spr_u2018_;
                                 com.spire.presentation.TextAutofitType recoveredValue136 = com.spire.presentation.TextAutofitType.SHAPE;
                                 ((com.spire.presentation.packages.sprxbca)(recoveredValue135)).setAutofitType((com.spire.presentation.TextAutofitType)(recoveredValue136));
                                 int recoveredValue137 = recoveredValue87 + (1);
                                 int recoveredValue138 = (int)(recoveredValue137);
                                 int recoveredValue139 = (int)(recoveredValue137);
                                 recoveredValue87 = recoveredValue138;
                                 recoveredValue88 = recoveredValue139;
                                 continue looprecoveredValue89;
                              } else {
                                 tryExitrecoveredValue140: {
                           try {
                                    com.spire.presentation.packages.sprxbca recoveredValue141 = ((com.spire.presentation.charts.entity.ChartDataLabel)(recoveredValue97)).spr_u2018_;
                                    com.spire.presentation.packages.sprxbca recoveredValue142 = ((com.spire.presentation.collections.ChartDataLabelCollection)(this)).spr_u201D_;
                                    ((com.spire.presentation.packages.sprxbca)(recoveredValue141)).spr_u2578__u3027_((com.spire.presentation.packages.sprxbca)(recoveredValue142));
                                    
                                    break tryExitrecoveredValue140;
                                 } catch (com.spire.presentation.DocumentEditException recoveredValue144) {
                                    ((com.spire.presentation.DocumentEditException)(recoveredValue144)).printStackTrace();
                                    com.spire.presentation.packages.sprxbca recoveredValue145 = ((com.spire.presentation.charts.entity.ChartDataLabel)(recoveredValue97)).spr_u2018_;
                                    com.spire.presentation.TextAutofitType recoveredValue146 = com.spire.presentation.TextAutofitType.SHAPE;
                                    ((com.spire.presentation.packages.sprxbca)(recoveredValue145)).setAutofitType((com.spire.presentation.TextAutofitType)(recoveredValue146));
                                    int recoveredValue147 = recoveredValue87 + (1);
                                    int recoveredValue148 = (int)(recoveredValue147);
                                    int recoveredValue149 = (int)(recoveredValue147);
                                    recoveredValue87 = recoveredValue148;
                                    recoveredValue88 = recoveredValue149;
                                    continue looprecoveredValue89;
                                 }
                                 }
                                 com.spire.presentation.packages.sprxbca recoveredValue150 = ((com.spire.presentation.charts.entity.ChartDataLabel)(recoveredValue97)).spr_u2018_;
                                 com.spire.presentation.TextAutofitType recoveredValue151 = com.spire.presentation.TextAutofitType.SHAPE;
                                 ((com.spire.presentation.packages.sprxbca)(recoveredValue150)).setAutofitType((com.spire.presentation.TextAutofitType)(recoveredValue151));
                                 int recoveredValue152 = recoveredValue87 + (1);
                                 int recoveredValue153 = (int)(recoveredValue152);
                                 int recoveredValue154 = (int)(recoveredValue152);
                                 recoveredValue87 = recoveredValue153;
                                 recoveredValue88 = recoveredValue154;
                                 continue looprecoveredValue89;
                              }
                           }
                        }
                     } else {
                        com.spire.presentation.packages.sprfwba recoveredValue155 = ((com.spire.presentation.charts.entity.ChartDataLabel)(recoveredValue97)).spr_u00B6_;
                        com.spire.presentation.packages.sprxbca recoveredValue156 = ((com.spire.presentation.packages.sprfwba)(recoveredValue155)).spr_u2031_;
                        com.spire.presentation.TextAutofitType recoveredValue157 = com.spire.presentation.TextAutofitType.SHAPE;
                        ((com.spire.presentation.packages.sprxbca)(recoveredValue156)).setAutofitType((com.spire.presentation.TextAutofitType)(recoveredValue157));
                        int recoveredValue158 = recoveredValue87 + (1);
                        int recoveredValue159 = (int)(recoveredValue158);
                        int recoveredValue160 = (int)(recoveredValue158);
                        recoveredValue87 = recoveredValue159;
                        recoveredValue88 = recoveredValue160;
                        continue looprecoveredValue89;
                     }
                  }
               }
            }
         }
      } else {
         com.spire.presentation.charts.DataLabelShapeType recoveredValue161 = com.spire.presentation.charts.DataLabelShapeType.None;
         if (((java.lang.Object)(arg0)) == ((java.lang.Object)(recoveredValue161))) {
            com.spire.presentation.charts.DataLabelShapeType recoveredValue162 = com.spire.presentation.charts.DataLabelShapeType.None;
            if (((java.lang.Object)(arg0)) != ((java.lang.Object)(recoveredValue162))) {
               ((com.spire.presentation.collections.ChartDataLabelCollection)(this)).spr_u2013_ = arg0;
               com.spire.presentation.packages.sprxbca recoveredValue163 = ((com.spire.presentation.collections.ChartDataLabelCollection)(this)).spr_u201D_;
               com.spire.presentation.TextAutofitType recoveredValue164 = com.spire.presentation.TextAutofitType.SHAPE;
               ((com.spire.presentation.packages.sprxbca)(recoveredValue163)).setAutofitType((com.spire.presentation.TextAutofitType)(recoveredValue164));
               int recoveredValue165 = 0;
               int recoveredValue166 = (int)(recoveredValue165);
               int recoveredValue167 = (int)(0);
               looprecoveredValue168: while (true) {
                  com.spire.presentation.packages.sprwvn recoveredValue169 = ((com.spire.presentation.collections.ChartDataLabelCollection)(this)).spr_u2019_;
                  int recoveredValue170 = ((com.spire.presentation.packages.sprwvn)(recoveredValue169)).size();
                  if (recoveredValue167 >= recoveredValue170) {
                     return;
                  } else {
                     com.spire.presentation.packages.sprwvn recoveredValue171 = ((com.spire.presentation.collections.ChartDataLabelCollection)(this)).spr_u2019_;
                     java.lang.Object recoveredValue172 = ((com.spire.presentation.packages.sprwvn)(recoveredValue171)).get((int)(recoveredValue166));
                     java.lang.Class recoveredValue173 = com.spire.presentation.charts.entity.ChartDataLabel.class;
                     java.lang.Object recoveredValue174 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue172), (java.lang.Class)(recoveredValue173));
                     com.spire.presentation.charts.entity.ChartDataLabel recoveredValue175 = (com.spire.presentation.charts.entity.ChartDataLabel)((java.lang.Object)(recoveredValue174));
                     com.spire.presentation.charts.entity.ChartDataLabel recoveredValue176 = recoveredValue175;
                     if (recoveredValue175 == null) {
                        if (recoveredValue176 == null) {
                           int recoveredValue177 = recoveredValue166 + (1);
                           int recoveredValue178 = (int)(recoveredValue177);
                           int recoveredValue179 = (int)(recoveredValue177);
                           recoveredValue166 = recoveredValue178;
                           recoveredValue167 = recoveredValue179;
                           continue looprecoveredValue168;
                        } else {
                           com.spire.presentation.packages.sprxbca recoveredValue180 = ((com.spire.presentation.charts.entity.ChartDataLabel)(recoveredValue176)).spr_u2018_;
                           if (recoveredValue180 == null) {
                              int recoveredValue181 = recoveredValue166 + (1);
                              int recoveredValue182 = (int)(recoveredValue181);
                              int recoveredValue183 = (int)(recoveredValue181);
                              recoveredValue166 = recoveredValue182;
                              recoveredValue167 = recoveredValue183;
                              continue looprecoveredValue168;
                           } else {
                              com.spire.presentation.packages.sprxbca recoveredValue184 = ((com.spire.presentation.collections.ChartDataLabelCollection)(this)).spr_u201D_;
                              if (recoveredValue184 == null) {
                                 com.spire.presentation.packages.sprxbca recoveredValue185 = ((com.spire.presentation.charts.entity.ChartDataLabel)(recoveredValue176)).spr_u2018_;
                                 com.spire.presentation.TextAutofitType recoveredValue186 = com.spire.presentation.TextAutofitType.SHAPE;
                                 ((com.spire.presentation.packages.sprxbca)(recoveredValue185)).setAutofitType((com.spire.presentation.TextAutofitType)(recoveredValue186));
                                 int recoveredValue187 = recoveredValue166 + (1);
                                 int recoveredValue188 = (int)(recoveredValue187);
                                 int recoveredValue189 = (int)(recoveredValue187);
                                 recoveredValue166 = recoveredValue188;
                                 recoveredValue167 = recoveredValue189;
                                 continue looprecoveredValue168;
                              } else {
                                 tryExitrecoveredValue190: {
                           try {
                                    com.spire.presentation.packages.sprxbca recoveredValue191 = ((com.spire.presentation.charts.entity.ChartDataLabel)(recoveredValue176)).spr_u2018_;
                                    com.spire.presentation.packages.sprxbca recoveredValue192 = ((com.spire.presentation.collections.ChartDataLabelCollection)(this)).spr_u201D_;
                                    ((com.spire.presentation.packages.sprxbca)(recoveredValue191)).spr_u2578__u3027_((com.spire.presentation.packages.sprxbca)(recoveredValue192));
                                    
                                    break tryExitrecoveredValue190;
                                 } catch (com.spire.presentation.DocumentEditException recoveredValue194) {
                                    ((com.spire.presentation.DocumentEditException)(recoveredValue194)).printStackTrace();
                                    com.spire.presentation.packages.sprxbca recoveredValue195 = ((com.spire.presentation.charts.entity.ChartDataLabel)(recoveredValue176)).spr_u2018_;
                                    com.spire.presentation.TextAutofitType recoveredValue196 = com.spire.presentation.TextAutofitType.SHAPE;
                                    ((com.spire.presentation.packages.sprxbca)(recoveredValue195)).setAutofitType((com.spire.presentation.TextAutofitType)(recoveredValue196));
                                    int recoveredValue197 = recoveredValue166 + (1);
                                    int recoveredValue198 = (int)(recoveredValue197);
                                    int recoveredValue199 = (int)(recoveredValue197);
                                    recoveredValue166 = recoveredValue198;
                                    recoveredValue167 = recoveredValue199;
                                    continue looprecoveredValue168;
                                 }
                                 }
                                 com.spire.presentation.packages.sprxbca recoveredValue200 = ((com.spire.presentation.charts.entity.ChartDataLabel)(recoveredValue176)).spr_u2018_;
                                 com.spire.presentation.TextAutofitType recoveredValue201 = com.spire.presentation.TextAutofitType.SHAPE;
                                 ((com.spire.presentation.packages.sprxbca)(recoveredValue200)).setAutofitType((com.spire.presentation.TextAutofitType)(recoveredValue201));
                                 int recoveredValue202 = recoveredValue166 + (1);
                                 int recoveredValue203 = (int)(recoveredValue202);
                                 int recoveredValue204 = (int)(recoveredValue202);
                                 recoveredValue166 = recoveredValue203;
                                 recoveredValue167 = recoveredValue204;
                                 continue looprecoveredValue168;
                              }
                           }
                        }
                     } else {
                        com.spire.presentation.packages.sprfwba recoveredValue205 = ((com.spire.presentation.charts.entity.ChartDataLabel)(recoveredValue176)).spr_u00B6_;
                        if (recoveredValue205 == null) {
                           if (recoveredValue176 == null) {
                              int recoveredValue206 = recoveredValue166 + (1);
                              int recoveredValue207 = (int)(recoveredValue206);
                              int recoveredValue208 = (int)(recoveredValue206);
                              recoveredValue166 = recoveredValue207;
                              recoveredValue167 = recoveredValue208;
                              continue looprecoveredValue168;
                           } else {
                              com.spire.presentation.packages.sprxbca recoveredValue209 = ((com.spire.presentation.charts.entity.ChartDataLabel)(recoveredValue176)).spr_u2018_;
                              if (recoveredValue209 == null) {
                                 int recoveredValue210 = recoveredValue166 + (1);
                                 int recoveredValue211 = (int)(recoveredValue210);
                                 int recoveredValue212 = (int)(recoveredValue210);
                                 recoveredValue166 = recoveredValue211;
                                 recoveredValue167 = recoveredValue212;
                                 continue looprecoveredValue168;
                              } else {
                                 com.spire.presentation.packages.sprxbca recoveredValue213 = ((com.spire.presentation.collections.ChartDataLabelCollection)(this)).spr_u201D_;
                                 if (recoveredValue213 == null) {
                                    com.spire.presentation.packages.sprxbca recoveredValue214 = ((com.spire.presentation.charts.entity.ChartDataLabel)(recoveredValue176)).spr_u2018_;
                                    com.spire.presentation.TextAutofitType recoveredValue215 = com.spire.presentation.TextAutofitType.SHAPE;
                                    ((com.spire.presentation.packages.sprxbca)(recoveredValue214)).setAutofitType((com.spire.presentation.TextAutofitType)(recoveredValue215));
                                    int recoveredValue216 = recoveredValue166 + (1);
                                    int recoveredValue217 = (int)(recoveredValue216);
                                    int recoveredValue218 = (int)(recoveredValue216);
                                    recoveredValue166 = recoveredValue217;
                                    recoveredValue167 = recoveredValue218;
                                    continue looprecoveredValue168;
                                 } else {
                                    tryExitrecoveredValue219: {
                              try {
                                       com.spire.presentation.packages.sprxbca recoveredValue220 = ((com.spire.presentation.charts.entity.ChartDataLabel)(recoveredValue176)).spr_u2018_;
                                       com.spire.presentation.packages.sprxbca recoveredValue221 = ((com.spire.presentation.collections.ChartDataLabelCollection)(this)).spr_u201D_;
                                       ((com.spire.presentation.packages.sprxbca)(recoveredValue220)).spr_u2578__u3027_((com.spire.presentation.packages.sprxbca)(recoveredValue221));
                                       
                                       break tryExitrecoveredValue219;
                                    } catch (com.spire.presentation.DocumentEditException recoveredValue223) {
                                       ((com.spire.presentation.DocumentEditException)(recoveredValue223)).printStackTrace();
                                       com.spire.presentation.packages.sprxbca recoveredValue224 = ((com.spire.presentation.charts.entity.ChartDataLabel)(recoveredValue176)).spr_u2018_;
                                       com.spire.presentation.TextAutofitType recoveredValue225 = com.spire.presentation.TextAutofitType.SHAPE;
                                       ((com.spire.presentation.packages.sprxbca)(recoveredValue224)).setAutofitType((com.spire.presentation.TextAutofitType)(recoveredValue225));
                                       int recoveredValue226 = recoveredValue166 + (1);
                                       int recoveredValue227 = (int)(recoveredValue226);
                                       int recoveredValue228 = (int)(recoveredValue226);
                                       recoveredValue166 = recoveredValue227;
                                       recoveredValue167 = recoveredValue228;
                                       continue looprecoveredValue168;
                                    }
                                    }
                                    com.spire.presentation.packages.sprxbca recoveredValue229 = ((com.spire.presentation.charts.entity.ChartDataLabel)(recoveredValue176)).spr_u2018_;
                                    com.spire.presentation.TextAutofitType recoveredValue230 = com.spire.presentation.TextAutofitType.SHAPE;
                                    ((com.spire.presentation.packages.sprxbca)(recoveredValue229)).setAutofitType((com.spire.presentation.TextAutofitType)(recoveredValue230));
                                    int recoveredValue231 = recoveredValue166 + (1);
                                    int recoveredValue232 = (int)(recoveredValue231);
                                    int recoveredValue233 = (int)(recoveredValue231);
                                    recoveredValue166 = recoveredValue232;
                                    recoveredValue167 = recoveredValue233;
                                    continue looprecoveredValue168;
                                 }
                              }
                           }
                        } else {
                           com.spire.presentation.packages.sprfwba recoveredValue234 = ((com.spire.presentation.charts.entity.ChartDataLabel)(recoveredValue176)).spr_u00B6_;
                           com.spire.presentation.packages.sprxbca recoveredValue235 = ((com.spire.presentation.packages.sprfwba)(recoveredValue234)).spr_u2031_;
                           com.spire.presentation.TextAutofitType recoveredValue236 = com.spire.presentation.TextAutofitType.SHAPE;
                           ((com.spire.presentation.packages.sprxbca)(recoveredValue235)).setAutofitType((com.spire.presentation.TextAutofitType)(recoveredValue236));
                           int recoveredValue237 = recoveredValue166 + (1);
                           int recoveredValue238 = (int)(recoveredValue237);
                           int recoveredValue239 = (int)(recoveredValue237);
                           recoveredValue166 = recoveredValue238;
                           recoveredValue167 = recoveredValue239;
                           continue looprecoveredValue168;
                        }
                     }
                  }
               }
            } else {
               com.spire.presentation.drawing.FillFormat recoveredValue240 = ((com.spire.presentation.collections.ChartDataLabelCollection)(this)).getFill();
               com.spire.presentation.drawing.FillFormatType recoveredValue241 = com.spire.presentation.drawing.FillFormatType.NONE;
               ((com.spire.presentation.drawing.FillFormat)(recoveredValue240)).setFillType((com.spire.presentation.drawing.FillFormatType)(recoveredValue241));
               com.spire.presentation.charts.IChartGridLine recoveredValue242 = ((com.spire.presentation.collections.ChartDataLabelCollection)(this)).getLine();
               com.spire.presentation.drawing.FillFormatType recoveredValue243 = com.spire.presentation.drawing.FillFormatType.NONE;
               ((com.spire.presentation.charts.IChartGridLine)(recoveredValue242)).setFillType((com.spire.presentation.drawing.FillFormatType)(recoveredValue243));
               ((com.spire.presentation.collections.ChartDataLabelCollection)(this)).spr_u2013_ = arg0;
               com.spire.presentation.packages.sprxbca recoveredValue244 = ((com.spire.presentation.collections.ChartDataLabelCollection)(this)).spr_u201D_;
               com.spire.presentation.TextAutofitType recoveredValue245 = com.spire.presentation.TextAutofitType.SHAPE;
               ((com.spire.presentation.packages.sprxbca)(recoveredValue244)).setAutofitType((com.spire.presentation.TextAutofitType)(recoveredValue245));
               int recoveredValue246 = 0;
               int recoveredValue247 = (int)(recoveredValue246);
               int recoveredValue248 = (int)(0);
               looprecoveredValue249: while (true) {
                  com.spire.presentation.packages.sprwvn recoveredValue250 = ((com.spire.presentation.collections.ChartDataLabelCollection)(this)).spr_u2019_;
                  int recoveredValue251 = ((com.spire.presentation.packages.sprwvn)(recoveredValue250)).size();
                  if (recoveredValue248 >= recoveredValue251) {
                     return;
                  } else {
                     com.spire.presentation.packages.sprwvn recoveredValue252 = ((com.spire.presentation.collections.ChartDataLabelCollection)(this)).spr_u2019_;
                     java.lang.Object recoveredValue253 = ((com.spire.presentation.packages.sprwvn)(recoveredValue252)).get((int)(recoveredValue247));
                     java.lang.Class recoveredValue254 = com.spire.presentation.charts.entity.ChartDataLabel.class;
                     java.lang.Object recoveredValue255 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue253), (java.lang.Class)(recoveredValue254));
                     com.spire.presentation.charts.entity.ChartDataLabel recoveredValue256 = (com.spire.presentation.charts.entity.ChartDataLabel)((java.lang.Object)(recoveredValue255));
                     com.spire.presentation.charts.entity.ChartDataLabel recoveredValue257 = recoveredValue256;
                     if (recoveredValue256 == null) {
                        if (recoveredValue257 == null) {
                           int recoveredValue258 = recoveredValue247 + (1);
                           int recoveredValue259 = (int)(recoveredValue258);
                           int recoveredValue260 = (int)(recoveredValue258);
                           recoveredValue247 = recoveredValue259;
                           recoveredValue248 = recoveredValue260;
                           continue looprecoveredValue249;
                        } else {
                           com.spire.presentation.packages.sprxbca recoveredValue261 = ((com.spire.presentation.charts.entity.ChartDataLabel)(recoveredValue257)).spr_u2018_;
                           if (recoveredValue261 == null) {
                              int recoveredValue262 = recoveredValue247 + (1);
                              int recoveredValue263 = (int)(recoveredValue262);
                              int recoveredValue264 = (int)(recoveredValue262);
                              recoveredValue247 = recoveredValue263;
                              recoveredValue248 = recoveredValue264;
                              continue looprecoveredValue249;
                           } else {
                              com.spire.presentation.packages.sprxbca recoveredValue265 = ((com.spire.presentation.collections.ChartDataLabelCollection)(this)).spr_u201D_;
                              if (recoveredValue265 == null) {
                                 com.spire.presentation.packages.sprxbca recoveredValue266 = ((com.spire.presentation.charts.entity.ChartDataLabel)(recoveredValue257)).spr_u2018_;
                                 com.spire.presentation.TextAutofitType recoveredValue267 = com.spire.presentation.TextAutofitType.SHAPE;
                                 ((com.spire.presentation.packages.sprxbca)(recoveredValue266)).setAutofitType((com.spire.presentation.TextAutofitType)(recoveredValue267));
                                 int recoveredValue268 = recoveredValue247 + (1);
                                 int recoveredValue269 = (int)(recoveredValue268);
                                 int recoveredValue270 = (int)(recoveredValue268);
                                 recoveredValue247 = recoveredValue269;
                                 recoveredValue248 = recoveredValue270;
                                 continue looprecoveredValue249;
                              } else {
                                 tryExitrecoveredValue271: {
                           try {
                                    com.spire.presentation.packages.sprxbca recoveredValue272 = ((com.spire.presentation.charts.entity.ChartDataLabel)(recoveredValue257)).spr_u2018_;
                                    com.spire.presentation.packages.sprxbca recoveredValue273 = ((com.spire.presentation.collections.ChartDataLabelCollection)(this)).spr_u201D_;
                                    ((com.spire.presentation.packages.sprxbca)(recoveredValue272)).spr_u2578__u3027_((com.spire.presentation.packages.sprxbca)(recoveredValue273));
                                    
                                    break tryExitrecoveredValue271;
                                 } catch (com.spire.presentation.DocumentEditException recoveredValue275) {
                                    ((com.spire.presentation.DocumentEditException)(recoveredValue275)).printStackTrace();
                                    com.spire.presentation.packages.sprxbca recoveredValue276 = ((com.spire.presentation.charts.entity.ChartDataLabel)(recoveredValue257)).spr_u2018_;
                                    com.spire.presentation.TextAutofitType recoveredValue277 = com.spire.presentation.TextAutofitType.SHAPE;
                                    ((com.spire.presentation.packages.sprxbca)(recoveredValue276)).setAutofitType((com.spire.presentation.TextAutofitType)(recoveredValue277));
                                    int recoveredValue278 = recoveredValue247 + (1);
                                    int recoveredValue279 = (int)(recoveredValue278);
                                    int recoveredValue280 = (int)(recoveredValue278);
                                    recoveredValue247 = recoveredValue279;
                                    recoveredValue248 = recoveredValue280;
                                    continue looprecoveredValue249;
                                 }
                                 }
                                 com.spire.presentation.packages.sprxbca recoveredValue281 = ((com.spire.presentation.charts.entity.ChartDataLabel)(recoveredValue257)).spr_u2018_;
                                 com.spire.presentation.TextAutofitType recoveredValue282 = com.spire.presentation.TextAutofitType.SHAPE;
                                 ((com.spire.presentation.packages.sprxbca)(recoveredValue281)).setAutofitType((com.spire.presentation.TextAutofitType)(recoveredValue282));
                                 int recoveredValue283 = recoveredValue247 + (1);
                                 int recoveredValue284 = (int)(recoveredValue283);
                                 int recoveredValue285 = (int)(recoveredValue283);
                                 recoveredValue247 = recoveredValue284;
                                 recoveredValue248 = recoveredValue285;
                                 continue looprecoveredValue249;
                              }
                           }
                        }
                     } else {
                        com.spire.presentation.packages.sprfwba recoveredValue286 = ((com.spire.presentation.charts.entity.ChartDataLabel)(recoveredValue257)).spr_u00B6_;
                        if (recoveredValue286 == null) {
                           if (recoveredValue257 == null) {
                              int recoveredValue287 = recoveredValue247 + (1);
                              int recoveredValue288 = (int)(recoveredValue287);
                              int recoveredValue289 = (int)(recoveredValue287);
                              recoveredValue247 = recoveredValue288;
                              recoveredValue248 = recoveredValue289;
                              continue looprecoveredValue249;
                           } else {
                              com.spire.presentation.packages.sprxbca recoveredValue290 = ((com.spire.presentation.charts.entity.ChartDataLabel)(recoveredValue257)).spr_u2018_;
                              if (recoveredValue290 == null) {
                                 int recoveredValue291 = recoveredValue247 + (1);
                                 int recoveredValue292 = (int)(recoveredValue291);
                                 int recoveredValue293 = (int)(recoveredValue291);
                                 recoveredValue247 = recoveredValue292;
                                 recoveredValue248 = recoveredValue293;
                                 continue looprecoveredValue249;
                              } else {
                                 com.spire.presentation.packages.sprxbca recoveredValue294 = ((com.spire.presentation.collections.ChartDataLabelCollection)(this)).spr_u201D_;
                                 if (recoveredValue294 == null) {
                                    com.spire.presentation.packages.sprxbca recoveredValue295 = ((com.spire.presentation.charts.entity.ChartDataLabel)(recoveredValue257)).spr_u2018_;
                                    com.spire.presentation.TextAutofitType recoveredValue296 = com.spire.presentation.TextAutofitType.SHAPE;
                                    ((com.spire.presentation.packages.sprxbca)(recoveredValue295)).setAutofitType((com.spire.presentation.TextAutofitType)(recoveredValue296));
                                    int recoveredValue297 = recoveredValue247 + (1);
                                    int recoveredValue298 = (int)(recoveredValue297);
                                    int recoveredValue299 = (int)(recoveredValue297);
                                    recoveredValue247 = recoveredValue298;
                                    recoveredValue248 = recoveredValue299;
                                    continue looprecoveredValue249;
                                 } else {
                                    tryExitrecoveredValue300: {
                              try {
                                       com.spire.presentation.packages.sprxbca recoveredValue301 = ((com.spire.presentation.charts.entity.ChartDataLabel)(recoveredValue257)).spr_u2018_;
                                       com.spire.presentation.packages.sprxbca recoveredValue302 = ((com.spire.presentation.collections.ChartDataLabelCollection)(this)).spr_u201D_;
                                       ((com.spire.presentation.packages.sprxbca)(recoveredValue301)).spr_u2578__u3027_((com.spire.presentation.packages.sprxbca)(recoveredValue302));
                                       
                                       break tryExitrecoveredValue300;
                                    } catch (com.spire.presentation.DocumentEditException recoveredValue304) {
                                       ((com.spire.presentation.DocumentEditException)(recoveredValue304)).printStackTrace();
                                       com.spire.presentation.packages.sprxbca recoveredValue305 = ((com.spire.presentation.charts.entity.ChartDataLabel)(recoveredValue257)).spr_u2018_;
                                       com.spire.presentation.TextAutofitType recoveredValue306 = com.spire.presentation.TextAutofitType.SHAPE;
                                       ((com.spire.presentation.packages.sprxbca)(recoveredValue305)).setAutofitType((com.spire.presentation.TextAutofitType)(recoveredValue306));
                                       int recoveredValue307 = recoveredValue247 + (1);
                                       int recoveredValue308 = (int)(recoveredValue307);
                                       int recoveredValue309 = (int)(recoveredValue307);
                                       recoveredValue247 = recoveredValue308;
                                       recoveredValue248 = recoveredValue309;
                                       continue looprecoveredValue249;
                                    }
                                    }
                                    com.spire.presentation.packages.sprxbca recoveredValue310 = ((com.spire.presentation.charts.entity.ChartDataLabel)(recoveredValue257)).spr_u2018_;
                                    com.spire.presentation.TextAutofitType recoveredValue311 = com.spire.presentation.TextAutofitType.SHAPE;
                                    ((com.spire.presentation.packages.sprxbca)(recoveredValue310)).setAutofitType((com.spire.presentation.TextAutofitType)(recoveredValue311));
                                    int recoveredValue312 = recoveredValue247 + (1);
                                    int recoveredValue313 = (int)(recoveredValue312);
                                    int recoveredValue314 = (int)(recoveredValue312);
                                    recoveredValue247 = recoveredValue313;
                                    recoveredValue248 = recoveredValue314;
                                    continue looprecoveredValue249;
                                 }
                              }
                           }
                        } else {
                           com.spire.presentation.packages.sprfwba recoveredValue315 = ((com.spire.presentation.charts.entity.ChartDataLabel)(recoveredValue257)).spr_u00B6_;
                           com.spire.presentation.packages.sprxbca recoveredValue316 = ((com.spire.presentation.packages.sprfwba)(recoveredValue315)).spr_u2031_;
                           com.spire.presentation.TextAutofitType recoveredValue317 = com.spire.presentation.TextAutofitType.SHAPE;
                           ((com.spire.presentation.packages.sprxbca)(recoveredValue316)).setAutofitType((com.spire.presentation.TextAutofitType)(recoveredValue317));
                           int recoveredValue318 = recoveredValue247 + (1);
                           int recoveredValue319 = (int)(recoveredValue318);
                           int recoveredValue320 = (int)(recoveredValue318);
                           recoveredValue247 = recoveredValue319;
                           recoveredValue248 = recoveredValue320;
                           continue looprecoveredValue249;
                        }
                     }
                  }
               }
            }
         } else {
            com.spire.presentation.drawing.FillFormat recoveredValue321 = ((com.spire.presentation.collections.ChartDataLabelCollection)(this)).getFill();
            com.spire.presentation.drawing.FillFormatType recoveredValue322 = com.spire.presentation.drawing.FillFormatType.SOLID;
            ((com.spire.presentation.drawing.FillFormat)(recoveredValue321)).setFillType((com.spire.presentation.drawing.FillFormatType)(recoveredValue322));
            com.spire.presentation.drawing.FillFormat recoveredValue323 = ((com.spire.presentation.collections.ChartDataLabelCollection)(this)).getFill();
            com.spire.presentation.drawing.ColorFormat recoveredValue324 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue323)).getSolidColor();
            com.spire.presentation.packages.sprmqja recoveredValue325 = com.spire.presentation.packages.sprmqja.spr_u252C__u25A1_();
            ((com.spire.presentation.drawing.ColorFormat)(recoveredValue324)).spr_u25A9__u00A7_((com.spire.presentation.packages.sprmqja)(recoveredValue325));
            com.spire.presentation.charts.IChartGridLine recoveredValue326 = ((com.spire.presentation.collections.ChartDataLabelCollection)(this)).getLine();
            com.spire.presentation.drawing.FillFormatType recoveredValue327 = com.spire.presentation.drawing.FillFormatType.SOLID;
            ((com.spire.presentation.charts.IChartGridLine)(recoveredValue326)).setFillType((com.spire.presentation.drawing.FillFormatType)(recoveredValue327));
            com.spire.presentation.charts.IChartGridLine recoveredValue328 = ((com.spire.presentation.collections.ChartDataLabelCollection)(this)).getLine();
            com.spire.presentation.drawing.ColorFormat recoveredValue329 = ((com.spire.presentation.charts.IChartGridLine)(recoveredValue328)).getSolidFillColor();
            com.spire.presentation.packages.sprmqja recoveredValue330 = com.spire.presentation.packages.sprmqja.spr_u254B__u25A1_();
            ((com.spire.presentation.drawing.ColorFormat)(recoveredValue329)).spr_u25A9__u00A7_((com.spire.presentation.packages.sprmqja)(recoveredValue330));
            tryExitrecoveredValue331: {
      try {
               com.spire.presentation.charts.IChartGridLine recoveredValue332 = ((com.spire.presentation.collections.ChartDataLabelCollection)(this)).getLine();
               com.spire.presentation.drawing.ColorFormat recoveredValue333 = ((com.spire.presentation.charts.IChartGridLine)(recoveredValue332)).getSolidFillColor();
               ((com.spire.presentation.drawing.ColorFormat)(recoveredValue333)).setLuminance((float)(0.6499999761581421F));
               
               break tryExitrecoveredValue331;
            } catch (java.lang.Exception recoveredValue335) {
               ((java.lang.Exception)(recoveredValue335)).printStackTrace();
               com.spire.presentation.charts.DataLabelShapeType recoveredValue336 = com.spire.presentation.charts.DataLabelShapeType.None;
               if (((java.lang.Object)(arg0)) != ((java.lang.Object)(recoveredValue336))) {
                  ((com.spire.presentation.collections.ChartDataLabelCollection)(this)).spr_u2013_ = arg0;
                  com.spire.presentation.packages.sprxbca recoveredValue337 = ((com.spire.presentation.collections.ChartDataLabelCollection)(this)).spr_u201D_;
                  com.spire.presentation.TextAutofitType recoveredValue338 = com.spire.presentation.TextAutofitType.SHAPE;
                  ((com.spire.presentation.packages.sprxbca)(recoveredValue337)).setAutofitType((com.spire.presentation.TextAutofitType)(recoveredValue338));
                  int recoveredValue339 = 0;
                  int recoveredValue340 = (int)(recoveredValue339);
                  int recoveredValue341 = (int)(0);
                  looprecoveredValue342: while (true) {
                     com.spire.presentation.packages.sprwvn recoveredValue343 = ((com.spire.presentation.collections.ChartDataLabelCollection)(this)).spr_u2019_;
                     int recoveredValue344 = ((com.spire.presentation.packages.sprwvn)(recoveredValue343)).size();
                     if (recoveredValue341 >= recoveredValue344) {
                        return;
                     } else {
                        com.spire.presentation.packages.sprwvn recoveredValue345 = ((com.spire.presentation.collections.ChartDataLabelCollection)(this)).spr_u2019_;
                        java.lang.Object recoveredValue346 = ((com.spire.presentation.packages.sprwvn)(recoveredValue345)).get((int)(recoveredValue340));
                        java.lang.Class recoveredValue347 = com.spire.presentation.charts.entity.ChartDataLabel.class;
                        java.lang.Object recoveredValue348 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue346), (java.lang.Class)(recoveredValue347));
                        com.spire.presentation.charts.entity.ChartDataLabel recoveredValue349 = (com.spire.presentation.charts.entity.ChartDataLabel)((java.lang.Object)(recoveredValue348));
                        com.spire.presentation.charts.entity.ChartDataLabel recoveredValue350 = recoveredValue349;
                        if (recoveredValue349 == null) {
                           if (recoveredValue350 == null) {
                              int recoveredValue351 = recoveredValue340 + (1);
                              int recoveredValue352 = (int)(recoveredValue351);
                              int recoveredValue353 = (int)(recoveredValue351);
                              recoveredValue340 = recoveredValue352;
                              recoveredValue341 = recoveredValue353;
                              continue looprecoveredValue342;
                           } else {
                              com.spire.presentation.packages.sprxbca recoveredValue354 = ((com.spire.presentation.charts.entity.ChartDataLabel)(recoveredValue350)).spr_u2018_;
                              if (recoveredValue354 == null) {
                                 int recoveredValue355 = recoveredValue340 + (1);
                                 int recoveredValue356 = (int)(recoveredValue355);
                                 int recoveredValue357 = (int)(recoveredValue355);
                                 recoveredValue340 = recoveredValue356;
                                 recoveredValue341 = recoveredValue357;
                                 continue looprecoveredValue342;
                              } else {
                                 com.spire.presentation.packages.sprxbca recoveredValue358 = ((com.spire.presentation.collections.ChartDataLabelCollection)(this)).spr_u201D_;
                                 if (recoveredValue358 == null) {
                                    com.spire.presentation.packages.sprxbca recoveredValue359 = ((com.spire.presentation.charts.entity.ChartDataLabel)(recoveredValue350)).spr_u2018_;
                                    com.spire.presentation.TextAutofitType recoveredValue360 = com.spire.presentation.TextAutofitType.SHAPE;
                                    ((com.spire.presentation.packages.sprxbca)(recoveredValue359)).setAutofitType((com.spire.presentation.TextAutofitType)(recoveredValue360));
                                    int recoveredValue361 = recoveredValue340 + (1);
                                    int recoveredValue362 = (int)(recoveredValue361);
                                    int recoveredValue363 = (int)(recoveredValue361);
                                    recoveredValue340 = recoveredValue362;
                                    recoveredValue341 = recoveredValue363;
                                    continue looprecoveredValue342;
                                 } else {
                                    tryExitrecoveredValue364: {
                              try {
                                       com.spire.presentation.packages.sprxbca recoveredValue365 = ((com.spire.presentation.charts.entity.ChartDataLabel)(recoveredValue350)).spr_u2018_;
                                       com.spire.presentation.packages.sprxbca recoveredValue366 = ((com.spire.presentation.collections.ChartDataLabelCollection)(this)).spr_u201D_;
                                       ((com.spire.presentation.packages.sprxbca)(recoveredValue365)).spr_u2578__u3027_((com.spire.presentation.packages.sprxbca)(recoveredValue366));
                                       
                                       break tryExitrecoveredValue364;
                                    } catch (com.spire.presentation.DocumentEditException recoveredValue368) {
                                       ((com.spire.presentation.DocumentEditException)(recoveredValue368)).printStackTrace();
                                       com.spire.presentation.packages.sprxbca recoveredValue369 = ((com.spire.presentation.charts.entity.ChartDataLabel)(recoveredValue350)).spr_u2018_;
                                       com.spire.presentation.TextAutofitType recoveredValue370 = com.spire.presentation.TextAutofitType.SHAPE;
                                       ((com.spire.presentation.packages.sprxbca)(recoveredValue369)).setAutofitType((com.spire.presentation.TextAutofitType)(recoveredValue370));
                                       int recoveredValue371 = recoveredValue340 + (1);
                                       int recoveredValue372 = (int)(recoveredValue371);
                                       int recoveredValue373 = (int)(recoveredValue371);
                                       recoveredValue340 = recoveredValue372;
                                       recoveredValue341 = recoveredValue373;
                                       continue looprecoveredValue342;
                                    }
                                    }
                                    com.spire.presentation.packages.sprxbca recoveredValue374 = ((com.spire.presentation.charts.entity.ChartDataLabel)(recoveredValue350)).spr_u2018_;
                                    com.spire.presentation.TextAutofitType recoveredValue375 = com.spire.presentation.TextAutofitType.SHAPE;
                                    ((com.spire.presentation.packages.sprxbca)(recoveredValue374)).setAutofitType((com.spire.presentation.TextAutofitType)(recoveredValue375));
                                    int recoveredValue376 = recoveredValue340 + (1);
                                    int recoveredValue377 = (int)(recoveredValue376);
                                    int recoveredValue378 = (int)(recoveredValue376);
                                    recoveredValue340 = recoveredValue377;
                                    recoveredValue341 = recoveredValue378;
                                    continue looprecoveredValue342;
                                 }
                              }
                           }
                        } else {
                           com.spire.presentation.packages.sprfwba recoveredValue379 = ((com.spire.presentation.charts.entity.ChartDataLabel)(recoveredValue350)).spr_u00B6_;
                           if (recoveredValue379 == null) {
                              if (recoveredValue350 == null) {
                                 int recoveredValue380 = recoveredValue340 + (1);
                                 int recoveredValue381 = (int)(recoveredValue380);
                                 int recoveredValue382 = (int)(recoveredValue380);
                                 recoveredValue340 = recoveredValue381;
                                 recoveredValue341 = recoveredValue382;
                                 continue looprecoveredValue342;
                              } else {
                                 com.spire.presentation.packages.sprxbca recoveredValue383 = ((com.spire.presentation.charts.entity.ChartDataLabel)(recoveredValue350)).spr_u2018_;
                                 if (recoveredValue383 == null) {
                                    int recoveredValue384 = recoveredValue340 + (1);
                                    int recoveredValue385 = (int)(recoveredValue384);
                                    int recoveredValue386 = (int)(recoveredValue384);
                                    recoveredValue340 = recoveredValue385;
                                    recoveredValue341 = recoveredValue386;
                                    continue looprecoveredValue342;
                                 } else {
                                    com.spire.presentation.packages.sprxbca recoveredValue387 = ((com.spire.presentation.collections.ChartDataLabelCollection)(this)).spr_u201D_;
                                    if (recoveredValue387 == null) {
                                       com.spire.presentation.packages.sprxbca recoveredValue388 = ((com.spire.presentation.charts.entity.ChartDataLabel)(recoveredValue350)).spr_u2018_;
                                       com.spire.presentation.TextAutofitType recoveredValue389 = com.spire.presentation.TextAutofitType.SHAPE;
                                       ((com.spire.presentation.packages.sprxbca)(recoveredValue388)).setAutofitType((com.spire.presentation.TextAutofitType)(recoveredValue389));
                                       int recoveredValue390 = recoveredValue340 + (1);
                                       int recoveredValue391 = (int)(recoveredValue390);
                                       int recoveredValue392 = (int)(recoveredValue390);
                                       recoveredValue340 = recoveredValue391;
                                       recoveredValue341 = recoveredValue392;
                                       continue looprecoveredValue342;
                                    } else {
                                       tryExitrecoveredValue393: {
                                 try {
                                          com.spire.presentation.packages.sprxbca recoveredValue394 = ((com.spire.presentation.charts.entity.ChartDataLabel)(recoveredValue350)).spr_u2018_;
                                          com.spire.presentation.packages.sprxbca recoveredValue395 = ((com.spire.presentation.collections.ChartDataLabelCollection)(this)).spr_u201D_;
                                          ((com.spire.presentation.packages.sprxbca)(recoveredValue394)).spr_u2578__u3027_((com.spire.presentation.packages.sprxbca)(recoveredValue395));
                                          
                                          break tryExitrecoveredValue393;
                                       } catch (com.spire.presentation.DocumentEditException recoveredValue397) {
                                          ((com.spire.presentation.DocumentEditException)(recoveredValue397)).printStackTrace();
                                          com.spire.presentation.packages.sprxbca recoveredValue398 = ((com.spire.presentation.charts.entity.ChartDataLabel)(recoveredValue350)).spr_u2018_;
                                          com.spire.presentation.TextAutofitType recoveredValue399 = com.spire.presentation.TextAutofitType.SHAPE;
                                          ((com.spire.presentation.packages.sprxbca)(recoveredValue398)).setAutofitType((com.spire.presentation.TextAutofitType)(recoveredValue399));
                                          int recoveredValue400 = recoveredValue340 + (1);
                                          int recoveredValue401 = (int)(recoveredValue400);
                                          int recoveredValue402 = (int)(recoveredValue400);
                                          recoveredValue340 = recoveredValue401;
                                          recoveredValue341 = recoveredValue402;
                                          continue looprecoveredValue342;
                                       }
                                       }
                                       com.spire.presentation.packages.sprxbca recoveredValue403 = ((com.spire.presentation.charts.entity.ChartDataLabel)(recoveredValue350)).spr_u2018_;
                                       com.spire.presentation.TextAutofitType recoveredValue404 = com.spire.presentation.TextAutofitType.SHAPE;
                                       ((com.spire.presentation.packages.sprxbca)(recoveredValue403)).setAutofitType((com.spire.presentation.TextAutofitType)(recoveredValue404));
                                       int recoveredValue405 = recoveredValue340 + (1);
                                       int recoveredValue406 = (int)(recoveredValue405);
                                       int recoveredValue407 = (int)(recoveredValue405);
                                       recoveredValue340 = recoveredValue406;
                                       recoveredValue341 = recoveredValue407;
                                       continue looprecoveredValue342;
                                    }
                                 }
                              }
                           } else {
                              com.spire.presentation.packages.sprfwba recoveredValue408 = ((com.spire.presentation.charts.entity.ChartDataLabel)(recoveredValue350)).spr_u00B6_;
                              com.spire.presentation.packages.sprxbca recoveredValue409 = ((com.spire.presentation.packages.sprfwba)(recoveredValue408)).spr_u2031_;
                              com.spire.presentation.TextAutofitType recoveredValue410 = com.spire.presentation.TextAutofitType.SHAPE;
                              ((com.spire.presentation.packages.sprxbca)(recoveredValue409)).setAutofitType((com.spire.presentation.TextAutofitType)(recoveredValue410));
                              int recoveredValue411 = recoveredValue340 + (1);
                              int recoveredValue412 = (int)(recoveredValue411);
                              int recoveredValue413 = (int)(recoveredValue411);
                              recoveredValue340 = recoveredValue412;
                              recoveredValue341 = recoveredValue413;
                              continue looprecoveredValue342;
                           }
                        }
                     }
                  }
               } else {
                  com.spire.presentation.drawing.FillFormat recoveredValue414 = ((com.spire.presentation.collections.ChartDataLabelCollection)(this)).getFill();
                  com.spire.presentation.drawing.FillFormatType recoveredValue415 = com.spire.presentation.drawing.FillFormatType.NONE;
                  ((com.spire.presentation.drawing.FillFormat)(recoveredValue414)).setFillType((com.spire.presentation.drawing.FillFormatType)(recoveredValue415));
                  com.spire.presentation.charts.IChartGridLine recoveredValue416 = ((com.spire.presentation.collections.ChartDataLabelCollection)(this)).getLine();
                  com.spire.presentation.drawing.FillFormatType recoveredValue417 = com.spire.presentation.drawing.FillFormatType.NONE;
                  ((com.spire.presentation.charts.IChartGridLine)(recoveredValue416)).setFillType((com.spire.presentation.drawing.FillFormatType)(recoveredValue417));
                  ((com.spire.presentation.collections.ChartDataLabelCollection)(this)).spr_u2013_ = arg0;
                  com.spire.presentation.packages.sprxbca recoveredValue418 = ((com.spire.presentation.collections.ChartDataLabelCollection)(this)).spr_u201D_;
                  com.spire.presentation.TextAutofitType recoveredValue419 = com.spire.presentation.TextAutofitType.SHAPE;
                  ((com.spire.presentation.packages.sprxbca)(recoveredValue418)).setAutofitType((com.spire.presentation.TextAutofitType)(recoveredValue419));
                  int recoveredValue420 = 0;
                  int recoveredValue421 = (int)(recoveredValue420);
                  int recoveredValue422 = (int)(0);
                  looprecoveredValue423: while (true) {
                     com.spire.presentation.packages.sprwvn recoveredValue424 = ((com.spire.presentation.collections.ChartDataLabelCollection)(this)).spr_u2019_;
                     int recoveredValue425 = ((com.spire.presentation.packages.sprwvn)(recoveredValue424)).size();
                     if (recoveredValue422 >= recoveredValue425) {
                        return;
                     } else {
                        com.spire.presentation.packages.sprwvn recoveredValue426 = ((com.spire.presentation.collections.ChartDataLabelCollection)(this)).spr_u2019_;
                        java.lang.Object recoveredValue427 = ((com.spire.presentation.packages.sprwvn)(recoveredValue426)).get((int)(recoveredValue421));
                        java.lang.Class recoveredValue428 = com.spire.presentation.charts.entity.ChartDataLabel.class;
                        java.lang.Object recoveredValue429 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue427), (java.lang.Class)(recoveredValue428));
                        com.spire.presentation.charts.entity.ChartDataLabel recoveredValue430 = (com.spire.presentation.charts.entity.ChartDataLabel)((java.lang.Object)(recoveredValue429));
                        com.spire.presentation.charts.entity.ChartDataLabel recoveredValue431 = recoveredValue430;
                        if (recoveredValue430 == null) {
                           if (recoveredValue431 == null) {
                              int recoveredValue432 = recoveredValue421 + (1);
                              int recoveredValue433 = (int)(recoveredValue432);
                              int recoveredValue434 = (int)(recoveredValue432);
                              recoveredValue421 = recoveredValue433;
                              recoveredValue422 = recoveredValue434;
                              continue looprecoveredValue423;
                           } else {
                              com.spire.presentation.packages.sprxbca recoveredValue435 = ((com.spire.presentation.charts.entity.ChartDataLabel)(recoveredValue431)).spr_u2018_;
                              if (recoveredValue435 == null) {
                                 int recoveredValue436 = recoveredValue421 + (1);
                                 int recoveredValue437 = (int)(recoveredValue436);
                                 int recoveredValue438 = (int)(recoveredValue436);
                                 recoveredValue421 = recoveredValue437;
                                 recoveredValue422 = recoveredValue438;
                                 continue looprecoveredValue423;
                              } else {
                                 com.spire.presentation.packages.sprxbca recoveredValue439 = ((com.spire.presentation.collections.ChartDataLabelCollection)(this)).spr_u201D_;
                                 if (recoveredValue439 == null) {
                                    com.spire.presentation.packages.sprxbca recoveredValue440 = ((com.spire.presentation.charts.entity.ChartDataLabel)(recoveredValue431)).spr_u2018_;
                                    com.spire.presentation.TextAutofitType recoveredValue441 = com.spire.presentation.TextAutofitType.SHAPE;
                                    ((com.spire.presentation.packages.sprxbca)(recoveredValue440)).setAutofitType((com.spire.presentation.TextAutofitType)(recoveredValue441));
                                    int recoveredValue442 = recoveredValue421 + (1);
                                    int recoveredValue443 = (int)(recoveredValue442);
                                    int recoveredValue444 = (int)(recoveredValue442);
                                    recoveredValue421 = recoveredValue443;
                                    recoveredValue422 = recoveredValue444;
                                    continue looprecoveredValue423;
                                 } else {
                                    tryExitrecoveredValue445: {
                              try {
                                       com.spire.presentation.packages.sprxbca recoveredValue446 = ((com.spire.presentation.charts.entity.ChartDataLabel)(recoveredValue431)).spr_u2018_;
                                       com.spire.presentation.packages.sprxbca recoveredValue447 = ((com.spire.presentation.collections.ChartDataLabelCollection)(this)).spr_u201D_;
                                       ((com.spire.presentation.packages.sprxbca)(recoveredValue446)).spr_u2578__u3027_((com.spire.presentation.packages.sprxbca)(recoveredValue447));
                                       
                                       break tryExitrecoveredValue445;
                                    } catch (com.spire.presentation.DocumentEditException recoveredValue449) {
                                       ((com.spire.presentation.DocumentEditException)(recoveredValue449)).printStackTrace();
                                       com.spire.presentation.packages.sprxbca recoveredValue450 = ((com.spire.presentation.charts.entity.ChartDataLabel)(recoveredValue431)).spr_u2018_;
                                       com.spire.presentation.TextAutofitType recoveredValue451 = com.spire.presentation.TextAutofitType.SHAPE;
                                       ((com.spire.presentation.packages.sprxbca)(recoveredValue450)).setAutofitType((com.spire.presentation.TextAutofitType)(recoveredValue451));
                                       int recoveredValue452 = recoveredValue421 + (1);
                                       int recoveredValue453 = (int)(recoveredValue452);
                                       int recoveredValue454 = (int)(recoveredValue452);
                                       recoveredValue421 = recoveredValue453;
                                       recoveredValue422 = recoveredValue454;
                                       continue looprecoveredValue423;
                                    }
                                    }
                                    com.spire.presentation.packages.sprxbca recoveredValue455 = ((com.spire.presentation.charts.entity.ChartDataLabel)(recoveredValue431)).spr_u2018_;
                                    com.spire.presentation.TextAutofitType recoveredValue456 = com.spire.presentation.TextAutofitType.SHAPE;
                                    ((com.spire.presentation.packages.sprxbca)(recoveredValue455)).setAutofitType((com.spire.presentation.TextAutofitType)(recoveredValue456));
                                    int recoveredValue457 = recoveredValue421 + (1);
                                    int recoveredValue458 = (int)(recoveredValue457);
                                    int recoveredValue459 = (int)(recoveredValue457);
                                    recoveredValue421 = recoveredValue458;
                                    recoveredValue422 = recoveredValue459;
                                    continue looprecoveredValue423;
                                 }
                              }
                           }
                        } else {
                           com.spire.presentation.packages.sprfwba recoveredValue460 = ((com.spire.presentation.charts.entity.ChartDataLabel)(recoveredValue431)).spr_u00B6_;
                           if (recoveredValue460 == null) {
                              if (recoveredValue431 == null) {
                                 int recoveredValue461 = recoveredValue421 + (1);
                                 int recoveredValue462 = (int)(recoveredValue461);
                                 int recoveredValue463 = (int)(recoveredValue461);
                                 recoveredValue421 = recoveredValue462;
                                 recoveredValue422 = recoveredValue463;
                                 continue looprecoveredValue423;
                              } else {
                                 com.spire.presentation.packages.sprxbca recoveredValue464 = ((com.spire.presentation.charts.entity.ChartDataLabel)(recoveredValue431)).spr_u2018_;
                                 if (recoveredValue464 == null) {
                                    int recoveredValue465 = recoveredValue421 + (1);
                                    int recoveredValue466 = (int)(recoveredValue465);
                                    int recoveredValue467 = (int)(recoveredValue465);
                                    recoveredValue421 = recoveredValue466;
                                    recoveredValue422 = recoveredValue467;
                                    continue looprecoveredValue423;
                                 } else {
                                    com.spire.presentation.packages.sprxbca recoveredValue468 = ((com.spire.presentation.collections.ChartDataLabelCollection)(this)).spr_u201D_;
                                    if (recoveredValue468 == null) {
                                       com.spire.presentation.packages.sprxbca recoveredValue469 = ((com.spire.presentation.charts.entity.ChartDataLabel)(recoveredValue431)).spr_u2018_;
                                       com.spire.presentation.TextAutofitType recoveredValue470 = com.spire.presentation.TextAutofitType.SHAPE;
                                       ((com.spire.presentation.packages.sprxbca)(recoveredValue469)).setAutofitType((com.spire.presentation.TextAutofitType)(recoveredValue470));
                                       int recoveredValue471 = recoveredValue421 + (1);
                                       int recoveredValue472 = (int)(recoveredValue471);
                                       int recoveredValue473 = (int)(recoveredValue471);
                                       recoveredValue421 = recoveredValue472;
                                       recoveredValue422 = recoveredValue473;
                                       continue looprecoveredValue423;
                                    } else {
                                       tryExitrecoveredValue474: {
                                 try {
                                          com.spire.presentation.packages.sprxbca recoveredValue475 = ((com.spire.presentation.charts.entity.ChartDataLabel)(recoveredValue431)).spr_u2018_;
                                          com.spire.presentation.packages.sprxbca recoveredValue476 = ((com.spire.presentation.collections.ChartDataLabelCollection)(this)).spr_u201D_;
                                          ((com.spire.presentation.packages.sprxbca)(recoveredValue475)).spr_u2578__u3027_((com.spire.presentation.packages.sprxbca)(recoveredValue476));
                                          
                                          break tryExitrecoveredValue474;
                                       } catch (com.spire.presentation.DocumentEditException recoveredValue478) {
                                          ((com.spire.presentation.DocumentEditException)(recoveredValue478)).printStackTrace();
                                          com.spire.presentation.packages.sprxbca recoveredValue479 = ((com.spire.presentation.charts.entity.ChartDataLabel)(recoveredValue431)).spr_u2018_;
                                          com.spire.presentation.TextAutofitType recoveredValue480 = com.spire.presentation.TextAutofitType.SHAPE;
                                          ((com.spire.presentation.packages.sprxbca)(recoveredValue479)).setAutofitType((com.spire.presentation.TextAutofitType)(recoveredValue480));
                                          int recoveredValue481 = recoveredValue421 + (1);
                                          int recoveredValue482 = (int)(recoveredValue481);
                                          int recoveredValue483 = (int)(recoveredValue481);
                                          recoveredValue421 = recoveredValue482;
                                          recoveredValue422 = recoveredValue483;
                                          continue looprecoveredValue423;
                                       }
                                       }
                                       com.spire.presentation.packages.sprxbca recoveredValue484 = ((com.spire.presentation.charts.entity.ChartDataLabel)(recoveredValue431)).spr_u2018_;
                                       com.spire.presentation.TextAutofitType recoveredValue485 = com.spire.presentation.TextAutofitType.SHAPE;
                                       ((com.spire.presentation.packages.sprxbca)(recoveredValue484)).setAutofitType((com.spire.presentation.TextAutofitType)(recoveredValue485));
                                       int recoveredValue486 = recoveredValue421 + (1);
                                       int recoveredValue487 = (int)(recoveredValue486);
                                       int recoveredValue488 = (int)(recoveredValue486);
                                       recoveredValue421 = recoveredValue487;
                                       recoveredValue422 = recoveredValue488;
                                       continue looprecoveredValue423;
                                    }
                                 }
                              }
                           } else {
                              com.spire.presentation.packages.sprfwba recoveredValue489 = ((com.spire.presentation.charts.entity.ChartDataLabel)(recoveredValue431)).spr_u00B6_;
                              com.spire.presentation.packages.sprxbca recoveredValue490 = ((com.spire.presentation.packages.sprfwba)(recoveredValue489)).spr_u2031_;
                              com.spire.presentation.TextAutofitType recoveredValue491 = com.spire.presentation.TextAutofitType.SHAPE;
                              ((com.spire.presentation.packages.sprxbca)(recoveredValue490)).setAutofitType((com.spire.presentation.TextAutofitType)(recoveredValue491));
                              int recoveredValue492 = recoveredValue421 + (1);
                              int recoveredValue493 = (int)(recoveredValue492);
                              int recoveredValue494 = (int)(recoveredValue492);
                              recoveredValue421 = recoveredValue493;
                              recoveredValue422 = recoveredValue494;
                              continue looprecoveredValue423;
                           }
                        }
                     }
                  }
               }
            }
            }
            com.spire.presentation.charts.DataLabelShapeType recoveredValue495 = com.spire.presentation.charts.DataLabelShapeType.None;
            if (((java.lang.Object)(arg0)) != ((java.lang.Object)(recoveredValue495))) {
               ((com.spire.presentation.collections.ChartDataLabelCollection)(this)).spr_u2013_ = arg0;
               com.spire.presentation.packages.sprxbca recoveredValue496 = ((com.spire.presentation.collections.ChartDataLabelCollection)(this)).spr_u201D_;
               com.spire.presentation.TextAutofitType recoveredValue497 = com.spire.presentation.TextAutofitType.SHAPE;
               ((com.spire.presentation.packages.sprxbca)(recoveredValue496)).setAutofitType((com.spire.presentation.TextAutofitType)(recoveredValue497));
               int recoveredValue498 = 0;
               int recoveredValue499 = (int)(recoveredValue498);
               int recoveredValue500 = (int)(0);
               looprecoveredValue501: while (true) {
                  com.spire.presentation.packages.sprwvn recoveredValue502 = ((com.spire.presentation.collections.ChartDataLabelCollection)(this)).spr_u2019_;
                  int recoveredValue503 = ((com.spire.presentation.packages.sprwvn)(recoveredValue502)).size();
                  if (recoveredValue500 >= recoveredValue503) {
                     return;
                  } else {
                     com.spire.presentation.packages.sprwvn recoveredValue504 = ((com.spire.presentation.collections.ChartDataLabelCollection)(this)).spr_u2019_;
                     java.lang.Object recoveredValue505 = ((com.spire.presentation.packages.sprwvn)(recoveredValue504)).get((int)(recoveredValue499));
                     java.lang.Class recoveredValue506 = com.spire.presentation.charts.entity.ChartDataLabel.class;
                     java.lang.Object recoveredValue507 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue505), (java.lang.Class)(recoveredValue506));
                     com.spire.presentation.charts.entity.ChartDataLabel recoveredValue508 = (com.spire.presentation.charts.entity.ChartDataLabel)((java.lang.Object)(recoveredValue507));
                     com.spire.presentation.charts.entity.ChartDataLabel recoveredValue509 = recoveredValue508;
                     if (recoveredValue508 == null) {
                        if (recoveredValue509 == null) {
                           int recoveredValue510 = recoveredValue499 + (1);
                           int recoveredValue511 = (int)(recoveredValue510);
                           int recoveredValue512 = (int)(recoveredValue510);
                           recoveredValue499 = recoveredValue511;
                           recoveredValue500 = recoveredValue512;
                           continue looprecoveredValue501;
                        } else {
                           com.spire.presentation.packages.sprxbca recoveredValue513 = ((com.spire.presentation.charts.entity.ChartDataLabel)(recoveredValue509)).spr_u2018_;
                           if (recoveredValue513 == null) {
                              int recoveredValue514 = recoveredValue499 + (1);
                              int recoveredValue515 = (int)(recoveredValue514);
                              int recoveredValue516 = (int)(recoveredValue514);
                              recoveredValue499 = recoveredValue515;
                              recoveredValue500 = recoveredValue516;
                              continue looprecoveredValue501;
                           } else {
                              com.spire.presentation.packages.sprxbca recoveredValue517 = ((com.spire.presentation.collections.ChartDataLabelCollection)(this)).spr_u201D_;
                              if (recoveredValue517 == null) {
                                 com.spire.presentation.packages.sprxbca recoveredValue518 = ((com.spire.presentation.charts.entity.ChartDataLabel)(recoveredValue509)).spr_u2018_;
                                 com.spire.presentation.TextAutofitType recoveredValue519 = com.spire.presentation.TextAutofitType.SHAPE;
                                 ((com.spire.presentation.packages.sprxbca)(recoveredValue518)).setAutofitType((com.spire.presentation.TextAutofitType)(recoveredValue519));
                                 int recoveredValue520 = recoveredValue499 + (1);
                                 int recoveredValue521 = (int)(recoveredValue520);
                                 int recoveredValue522 = (int)(recoveredValue520);
                                 recoveredValue499 = recoveredValue521;
                                 recoveredValue500 = recoveredValue522;
                                 continue looprecoveredValue501;
                              } else {
                                 tryExitrecoveredValue523: {
                           try {
                                    com.spire.presentation.packages.sprxbca recoveredValue524 = ((com.spire.presentation.charts.entity.ChartDataLabel)(recoveredValue509)).spr_u2018_;
                                    com.spire.presentation.packages.sprxbca recoveredValue525 = ((com.spire.presentation.collections.ChartDataLabelCollection)(this)).spr_u201D_;
                                    ((com.spire.presentation.packages.sprxbca)(recoveredValue524)).spr_u2578__u3027_((com.spire.presentation.packages.sprxbca)(recoveredValue525));
                                    
                                    break tryExitrecoveredValue523;
                                 } catch (com.spire.presentation.DocumentEditException recoveredValue527) {
                                    ((com.spire.presentation.DocumentEditException)(recoveredValue527)).printStackTrace();
                                    com.spire.presentation.packages.sprxbca recoveredValue528 = ((com.spire.presentation.charts.entity.ChartDataLabel)(recoveredValue509)).spr_u2018_;
                                    com.spire.presentation.TextAutofitType recoveredValue529 = com.spire.presentation.TextAutofitType.SHAPE;
                                    ((com.spire.presentation.packages.sprxbca)(recoveredValue528)).setAutofitType((com.spire.presentation.TextAutofitType)(recoveredValue529));
                                    int recoveredValue530 = recoveredValue499 + (1);
                                    int recoveredValue531 = (int)(recoveredValue530);
                                    int recoveredValue532 = (int)(recoveredValue530);
                                    recoveredValue499 = recoveredValue531;
                                    recoveredValue500 = recoveredValue532;
                                    continue looprecoveredValue501;
                                 }
                                 }
                                 com.spire.presentation.packages.sprxbca recoveredValue533 = ((com.spire.presentation.charts.entity.ChartDataLabel)(recoveredValue509)).spr_u2018_;
                                 com.spire.presentation.TextAutofitType recoveredValue534 = com.spire.presentation.TextAutofitType.SHAPE;
                                 ((com.spire.presentation.packages.sprxbca)(recoveredValue533)).setAutofitType((com.spire.presentation.TextAutofitType)(recoveredValue534));
                                 int recoveredValue535 = recoveredValue499 + (1);
                                 int recoveredValue536 = (int)(recoveredValue535);
                                 int recoveredValue537 = (int)(recoveredValue535);
                                 recoveredValue499 = recoveredValue536;
                                 recoveredValue500 = recoveredValue537;
                                 continue looprecoveredValue501;
                              }
                           }
                        }
                     } else {
                        com.spire.presentation.packages.sprfwba recoveredValue538 = ((com.spire.presentation.charts.entity.ChartDataLabel)(recoveredValue509)).spr_u00B6_;
                        if (recoveredValue538 == null) {
                           if (recoveredValue509 == null) {
                              int recoveredValue539 = recoveredValue499 + (1);
                              int recoveredValue540 = (int)(recoveredValue539);
                              int recoveredValue541 = (int)(recoveredValue539);
                              recoveredValue499 = recoveredValue540;
                              recoveredValue500 = recoveredValue541;
                              continue looprecoveredValue501;
                           } else {
                              com.spire.presentation.packages.sprxbca recoveredValue542 = ((com.spire.presentation.charts.entity.ChartDataLabel)(recoveredValue509)).spr_u2018_;
                              if (recoveredValue542 == null) {
                                 int recoveredValue543 = recoveredValue499 + (1);
                                 int recoveredValue544 = (int)(recoveredValue543);
                                 int recoveredValue545 = (int)(recoveredValue543);
                                 recoveredValue499 = recoveredValue544;
                                 recoveredValue500 = recoveredValue545;
                                 continue looprecoveredValue501;
                              } else {
                                 com.spire.presentation.packages.sprxbca recoveredValue546 = ((com.spire.presentation.collections.ChartDataLabelCollection)(this)).spr_u201D_;
                                 if (recoveredValue546 == null) {
                                    com.spire.presentation.packages.sprxbca recoveredValue547 = ((com.spire.presentation.charts.entity.ChartDataLabel)(recoveredValue509)).spr_u2018_;
                                    com.spire.presentation.TextAutofitType recoveredValue548 = com.spire.presentation.TextAutofitType.SHAPE;
                                    ((com.spire.presentation.packages.sprxbca)(recoveredValue547)).setAutofitType((com.spire.presentation.TextAutofitType)(recoveredValue548));
                                    int recoveredValue549 = recoveredValue499 + (1);
                                    int recoveredValue550 = (int)(recoveredValue549);
                                    int recoveredValue551 = (int)(recoveredValue549);
                                    recoveredValue499 = recoveredValue550;
                                    recoveredValue500 = recoveredValue551;
                                    continue looprecoveredValue501;
                                 } else {
                                    tryExitrecoveredValue552: {
                              try {
                                       com.spire.presentation.packages.sprxbca recoveredValue553 = ((com.spire.presentation.charts.entity.ChartDataLabel)(recoveredValue509)).spr_u2018_;
                                       com.spire.presentation.packages.sprxbca recoveredValue554 = ((com.spire.presentation.collections.ChartDataLabelCollection)(this)).spr_u201D_;
                                       ((com.spire.presentation.packages.sprxbca)(recoveredValue553)).spr_u2578__u3027_((com.spire.presentation.packages.sprxbca)(recoveredValue554));
                                       
                                       break tryExitrecoveredValue552;
                                    } catch (com.spire.presentation.DocumentEditException recoveredValue556) {
                                       ((com.spire.presentation.DocumentEditException)(recoveredValue556)).printStackTrace();
                                       com.spire.presentation.packages.sprxbca recoveredValue557 = ((com.spire.presentation.charts.entity.ChartDataLabel)(recoveredValue509)).spr_u2018_;
                                       com.spire.presentation.TextAutofitType recoveredValue558 = com.spire.presentation.TextAutofitType.SHAPE;
                                       ((com.spire.presentation.packages.sprxbca)(recoveredValue557)).setAutofitType((com.spire.presentation.TextAutofitType)(recoveredValue558));
                                       int recoveredValue559 = recoveredValue499 + (1);
                                       int recoveredValue560 = (int)(recoveredValue559);
                                       int recoveredValue561 = (int)(recoveredValue559);
                                       recoveredValue499 = recoveredValue560;
                                       recoveredValue500 = recoveredValue561;
                                       continue looprecoveredValue501;
                                    }
                                    }
                                    com.spire.presentation.packages.sprxbca recoveredValue562 = ((com.spire.presentation.charts.entity.ChartDataLabel)(recoveredValue509)).spr_u2018_;
                                    com.spire.presentation.TextAutofitType recoveredValue563 = com.spire.presentation.TextAutofitType.SHAPE;
                                    ((com.spire.presentation.packages.sprxbca)(recoveredValue562)).setAutofitType((com.spire.presentation.TextAutofitType)(recoveredValue563));
                                    int recoveredValue564 = recoveredValue499 + (1);
                                    int recoveredValue565 = (int)(recoveredValue564);
                                    int recoveredValue566 = (int)(recoveredValue564);
                                    recoveredValue499 = recoveredValue565;
                                    recoveredValue500 = recoveredValue566;
                                    continue looprecoveredValue501;
                                 }
                              }
                           }
                        } else {
                           com.spire.presentation.packages.sprfwba recoveredValue567 = ((com.spire.presentation.charts.entity.ChartDataLabel)(recoveredValue509)).spr_u00B6_;
                           com.spire.presentation.packages.sprxbca recoveredValue568 = ((com.spire.presentation.packages.sprfwba)(recoveredValue567)).spr_u2031_;
                           com.spire.presentation.TextAutofitType recoveredValue569 = com.spire.presentation.TextAutofitType.SHAPE;
                           ((com.spire.presentation.packages.sprxbca)(recoveredValue568)).setAutofitType((com.spire.presentation.TextAutofitType)(recoveredValue569));
                           int recoveredValue570 = recoveredValue499 + (1);
                           int recoveredValue571 = (int)(recoveredValue570);
                           int recoveredValue572 = (int)(recoveredValue570);
                           recoveredValue499 = recoveredValue571;
                           recoveredValue500 = recoveredValue572;
                           continue looprecoveredValue501;
                        }
                     }
                  }
               }
            } else {
               com.spire.presentation.drawing.FillFormat recoveredValue573 = ((com.spire.presentation.collections.ChartDataLabelCollection)(this)).getFill();
               com.spire.presentation.drawing.FillFormatType recoveredValue574 = com.spire.presentation.drawing.FillFormatType.NONE;
               ((com.spire.presentation.drawing.FillFormat)(recoveredValue573)).setFillType((com.spire.presentation.drawing.FillFormatType)(recoveredValue574));
               com.spire.presentation.charts.IChartGridLine recoveredValue575 = ((com.spire.presentation.collections.ChartDataLabelCollection)(this)).getLine();
               com.spire.presentation.drawing.FillFormatType recoveredValue576 = com.spire.presentation.drawing.FillFormatType.NONE;
               ((com.spire.presentation.charts.IChartGridLine)(recoveredValue575)).setFillType((com.spire.presentation.drawing.FillFormatType)(recoveredValue576));
               ((com.spire.presentation.collections.ChartDataLabelCollection)(this)).spr_u2013_ = arg0;
               com.spire.presentation.packages.sprxbca recoveredValue577 = ((com.spire.presentation.collections.ChartDataLabelCollection)(this)).spr_u201D_;
               com.spire.presentation.TextAutofitType recoveredValue578 = com.spire.presentation.TextAutofitType.SHAPE;
               ((com.spire.presentation.packages.sprxbca)(recoveredValue577)).setAutofitType((com.spire.presentation.TextAutofitType)(recoveredValue578));
               int recoveredValue579 = 0;
               int recoveredValue580 = (int)(recoveredValue579);
               int recoveredValue581 = (int)(0);
               looprecoveredValue582: while (true) {
                  com.spire.presentation.packages.sprwvn recoveredValue583 = ((com.spire.presentation.collections.ChartDataLabelCollection)(this)).spr_u2019_;
                  int recoveredValue584 = ((com.spire.presentation.packages.sprwvn)(recoveredValue583)).size();
                  if (recoveredValue581 >= recoveredValue584) {
                     return;
                  } else {
                     com.spire.presentation.packages.sprwvn recoveredValue585 = ((com.spire.presentation.collections.ChartDataLabelCollection)(this)).spr_u2019_;
                     java.lang.Object recoveredValue586 = ((com.spire.presentation.packages.sprwvn)(recoveredValue585)).get((int)(recoveredValue580));
                     java.lang.Class recoveredValue587 = com.spire.presentation.charts.entity.ChartDataLabel.class;
                     java.lang.Object recoveredValue588 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue586), (java.lang.Class)(recoveredValue587));
                     com.spire.presentation.charts.entity.ChartDataLabel recoveredValue589 = (com.spire.presentation.charts.entity.ChartDataLabel)((java.lang.Object)(recoveredValue588));
                     com.spire.presentation.charts.entity.ChartDataLabel recoveredValue590 = recoveredValue589;
                     if (recoveredValue589 == null) {
                        if (recoveredValue590 == null) {
                           int recoveredValue591 = recoveredValue580 + (1);
                           int recoveredValue592 = (int)(recoveredValue591);
                           int recoveredValue593 = (int)(recoveredValue591);
                           recoveredValue580 = recoveredValue592;
                           recoveredValue581 = recoveredValue593;
                           continue looprecoveredValue582;
                        } else {
                           com.spire.presentation.packages.sprxbca recoveredValue594 = ((com.spire.presentation.charts.entity.ChartDataLabel)(recoveredValue590)).spr_u2018_;
                           if (recoveredValue594 == null) {
                              int recoveredValue595 = recoveredValue580 + (1);
                              int recoveredValue596 = (int)(recoveredValue595);
                              int recoveredValue597 = (int)(recoveredValue595);
                              recoveredValue580 = recoveredValue596;
                              recoveredValue581 = recoveredValue597;
                              continue looprecoveredValue582;
                           } else {
                              com.spire.presentation.packages.sprxbca recoveredValue598 = ((com.spire.presentation.collections.ChartDataLabelCollection)(this)).spr_u201D_;
                              if (recoveredValue598 == null) {
                                 com.spire.presentation.packages.sprxbca recoveredValue599 = ((com.spire.presentation.charts.entity.ChartDataLabel)(recoveredValue590)).spr_u2018_;
                                 com.spire.presentation.TextAutofitType recoveredValue600 = com.spire.presentation.TextAutofitType.SHAPE;
                                 ((com.spire.presentation.packages.sprxbca)(recoveredValue599)).setAutofitType((com.spire.presentation.TextAutofitType)(recoveredValue600));
                                 int recoveredValue601 = recoveredValue580 + (1);
                                 int recoveredValue602 = (int)(recoveredValue601);
                                 int recoveredValue603 = (int)(recoveredValue601);
                                 recoveredValue580 = recoveredValue602;
                                 recoveredValue581 = recoveredValue603;
                                 continue looprecoveredValue582;
                              } else {
                                 tryExitrecoveredValue604: {
                           try {
                                    com.spire.presentation.packages.sprxbca recoveredValue605 = ((com.spire.presentation.charts.entity.ChartDataLabel)(recoveredValue590)).spr_u2018_;
                                    com.spire.presentation.packages.sprxbca recoveredValue606 = ((com.spire.presentation.collections.ChartDataLabelCollection)(this)).spr_u201D_;
                                    ((com.spire.presentation.packages.sprxbca)(recoveredValue605)).spr_u2578__u3027_((com.spire.presentation.packages.sprxbca)(recoveredValue606));
                                    
                                    break tryExitrecoveredValue604;
                                 } catch (com.spire.presentation.DocumentEditException recoveredValue608) {
                                    ((com.spire.presentation.DocumentEditException)(recoveredValue608)).printStackTrace();
                                    com.spire.presentation.packages.sprxbca recoveredValue609 = ((com.spire.presentation.charts.entity.ChartDataLabel)(recoveredValue590)).spr_u2018_;
                                    com.spire.presentation.TextAutofitType recoveredValue610 = com.spire.presentation.TextAutofitType.SHAPE;
                                    ((com.spire.presentation.packages.sprxbca)(recoveredValue609)).setAutofitType((com.spire.presentation.TextAutofitType)(recoveredValue610));
                                    int recoveredValue611 = recoveredValue580 + (1);
                                    int recoveredValue612 = (int)(recoveredValue611);
                                    int recoveredValue613 = (int)(recoveredValue611);
                                    recoveredValue580 = recoveredValue612;
                                    recoveredValue581 = recoveredValue613;
                                    continue looprecoveredValue582;
                                 }
                                 }
                                 com.spire.presentation.packages.sprxbca recoveredValue614 = ((com.spire.presentation.charts.entity.ChartDataLabel)(recoveredValue590)).spr_u2018_;
                                 com.spire.presentation.TextAutofitType recoveredValue615 = com.spire.presentation.TextAutofitType.SHAPE;
                                 ((com.spire.presentation.packages.sprxbca)(recoveredValue614)).setAutofitType((com.spire.presentation.TextAutofitType)(recoveredValue615));
                                 int recoveredValue616 = recoveredValue580 + (1);
                                 int recoveredValue617 = (int)(recoveredValue616);
                                 int recoveredValue618 = (int)(recoveredValue616);
                                 recoveredValue580 = recoveredValue617;
                                 recoveredValue581 = recoveredValue618;
                                 continue looprecoveredValue582;
                              }
                           }
                        }
                     } else {
                        com.spire.presentation.packages.sprfwba recoveredValue619 = ((com.spire.presentation.charts.entity.ChartDataLabel)(recoveredValue590)).spr_u00B6_;
                        if (recoveredValue619 == null) {
                           if (recoveredValue590 == null) {
                              int recoveredValue620 = recoveredValue580 + (1);
                              int recoveredValue621 = (int)(recoveredValue620);
                              int recoveredValue622 = (int)(recoveredValue620);
                              recoveredValue580 = recoveredValue621;
                              recoveredValue581 = recoveredValue622;
                              continue looprecoveredValue582;
                           } else {
                              com.spire.presentation.packages.sprxbca recoveredValue623 = ((com.spire.presentation.charts.entity.ChartDataLabel)(recoveredValue590)).spr_u2018_;
                              if (recoveredValue623 == null) {
                                 int recoveredValue624 = recoveredValue580 + (1);
                                 int recoveredValue625 = (int)(recoveredValue624);
                                 int recoveredValue626 = (int)(recoveredValue624);
                                 recoveredValue580 = recoveredValue625;
                                 recoveredValue581 = recoveredValue626;
                                 continue looprecoveredValue582;
                              } else {
                                 com.spire.presentation.packages.sprxbca recoveredValue627 = ((com.spire.presentation.collections.ChartDataLabelCollection)(this)).spr_u201D_;
                                 if (recoveredValue627 == null) {
                                    com.spire.presentation.packages.sprxbca recoveredValue628 = ((com.spire.presentation.charts.entity.ChartDataLabel)(recoveredValue590)).spr_u2018_;
                                    com.spire.presentation.TextAutofitType recoveredValue629 = com.spire.presentation.TextAutofitType.SHAPE;
                                    ((com.spire.presentation.packages.sprxbca)(recoveredValue628)).setAutofitType((com.spire.presentation.TextAutofitType)(recoveredValue629));
                                    int recoveredValue630 = recoveredValue580 + (1);
                                    int recoveredValue631 = (int)(recoveredValue630);
                                    int recoveredValue632 = (int)(recoveredValue630);
                                    recoveredValue580 = recoveredValue631;
                                    recoveredValue581 = recoveredValue632;
                                    continue looprecoveredValue582;
                                 } else {
                                    tryExitrecoveredValue633: {
                              try {
                                       com.spire.presentation.packages.sprxbca recoveredValue634 = ((com.spire.presentation.charts.entity.ChartDataLabel)(recoveredValue590)).spr_u2018_;
                                       com.spire.presentation.packages.sprxbca recoveredValue635 = ((com.spire.presentation.collections.ChartDataLabelCollection)(this)).spr_u201D_;
                                       ((com.spire.presentation.packages.sprxbca)(recoveredValue634)).spr_u2578__u3027_((com.spire.presentation.packages.sprxbca)(recoveredValue635));
                                       
                                       break tryExitrecoveredValue633;
                                    } catch (com.spire.presentation.DocumentEditException recoveredValue637) {
                                       ((com.spire.presentation.DocumentEditException)(recoveredValue637)).printStackTrace();
                                       com.spire.presentation.packages.sprxbca recoveredValue638 = ((com.spire.presentation.charts.entity.ChartDataLabel)(recoveredValue590)).spr_u2018_;
                                       com.spire.presentation.TextAutofitType recoveredValue639 = com.spire.presentation.TextAutofitType.SHAPE;
                                       ((com.spire.presentation.packages.sprxbca)(recoveredValue638)).setAutofitType((com.spire.presentation.TextAutofitType)(recoveredValue639));
                                       int recoveredValue640 = recoveredValue580 + (1);
                                       int recoveredValue641 = (int)(recoveredValue640);
                                       int recoveredValue642 = (int)(recoveredValue640);
                                       recoveredValue580 = recoveredValue641;
                                       recoveredValue581 = recoveredValue642;
                                       continue looprecoveredValue582;
                                    }
                                    }
                                    com.spire.presentation.packages.sprxbca recoveredValue643 = ((com.spire.presentation.charts.entity.ChartDataLabel)(recoveredValue590)).spr_u2018_;
                                    com.spire.presentation.TextAutofitType recoveredValue644 = com.spire.presentation.TextAutofitType.SHAPE;
                                    ((com.spire.presentation.packages.sprxbca)(recoveredValue643)).setAutofitType((com.spire.presentation.TextAutofitType)(recoveredValue644));
                                    int recoveredValue645 = recoveredValue580 + (1);
                                    int recoveredValue646 = (int)(recoveredValue645);
                                    int recoveredValue647 = (int)(recoveredValue645);
                                    recoveredValue580 = recoveredValue646;
                                    recoveredValue581 = recoveredValue647;
                                    continue looprecoveredValue582;
                                 }
                              }
                           }
                        } else {
                           com.spire.presentation.packages.sprfwba recoveredValue648 = ((com.spire.presentation.charts.entity.ChartDataLabel)(recoveredValue590)).spr_u00B6_;
                           com.spire.presentation.packages.sprxbca recoveredValue649 = ((com.spire.presentation.packages.sprfwba)(recoveredValue648)).spr_u2031_;
                           com.spire.presentation.TextAutofitType recoveredValue650 = com.spire.presentation.TextAutofitType.SHAPE;
                           ((com.spire.presentation.packages.sprxbca)(recoveredValue649)).setAutofitType((com.spire.presentation.TextAutofitType)(recoveredValue650));
                           int recoveredValue651 = recoveredValue580 + (1);
                           int recoveredValue652 = (int)(recoveredValue651);
                           int recoveredValue653 = (int)(recoveredValue651);
                           recoveredValue580 = recoveredValue652;
                           recoveredValue581 = recoveredValue653;
                           continue looprecoveredValue582;
                        }
                     }
                  }
               }
            }
         }
      }
   }

   public boolean hasDataSource() {
      return this.spr_u2018_;
   }

   public void setPercentValueVisible(boolean i) {
      this.spr_u203C_ = (boolean)i;
   }

   public void spr_u2013__u3027_/* $VF was: spr–〧 */(int i, sprnwba sprnwba) {
      this.spr_u2019_.add(i, sprnwba);
   }

   public boolean getLabelValueVisible() {
      return this.spr_u00AC_;
   }

   public void spr_u257E__u3020_/* $VF was: spr╾〠 */(sprjtba sprjtba, sprfpz sprfpz) throws Exception {
      sprjtba.spr_u2022_ = new sprbgca();
      if (!this.getBubbleSizeVisible()
         || !this.getCategoryNameVisible()
         || !this.getLegendKeyVisible()
         || !this.getPercentValueVisible()
         || !this.getSeriesNameVisible()
         || !this.getLabelValueVisible()
         || this.spr_u00AE_ != ChartDataLabelPosition.getChartDataLabelPositionFromValue(-1L)
         || this.spr_u2122_ != TriState.NULL) {
         sprjtba.spr_u2022_.spr_u2122_ = new sprpqba(sprcnba.spr_u2026_);
         sprjtba.spr_u2022_.spr_u2122_.spr_u203C_ = this.spr_uFEFF__u2014_;
         sprjtba.spr_u2022_.spr_u00AC_ = new sprpqba(sprcnba.spr_u00A9_);
         sprjtba.spr_u2022_.spr_u00AC_.spr_u203C_ = this.spr_u00AC_;
         sprjtba.spr_u2022_.spr_u00A7_ = new sprpqba(sprcnba.spr_u203C_);
         sprjtba.spr_u2022_.spr_u00A7_.spr_u203C_ = this.spr_u2023_;
         sprjtba.spr_u2022_.spr_u2018_ = new sprpqba(sprcnba.spr_u201C_);
         sprjtba.spr_u2022_.spr_u2018_.spr_u203C_ = this.spr_u00A9_;
         sprjtba.spr_u2022_.spr_u203C_ = new sprpqba(sprcnba.spr_u2020_);
         sprjtba.spr_u2022_.spr_u203C_.spr_u203C_ = this.spr_u203B_;
         sprjtba.spr_u2022_.spr_u2021_ = new sprpqba(sprcnba.spr_u2018_);
         sprjtba.spr_u2022_.spr_u2021_.spr_u203C_ = this.spr_u203C_;
         sprjtba.spr_u2022_.spr_u2046_ = new sprpqba(sprcnba.spr_u00B6_);
         sprjtba.spr_u2022_.spr_u2046_.spr_u203C_ = this.spr_u2020_;
         sprjtba.spr_u2022_.spr_u2013_ = this.spr_u2031_;
         sprjtba.spr_u2022_.spr_u2022_ = new sprpqba(sprcnba.spr_u201C_);
         sprjtba.spr_u2022_.spr_u2022_.spr_u203C_ = this.spr_u2046_;
         sprjtba.spr_u2022_.spr_u201C_ = this.spr_u2013_;
         sprjtba.spr_u2022_.spr_u00A9_ = new sprqlba();
         sprjtba.spr_u2022_.spr_u00A9_.spr_u2031_ = this.spr_u00A7_;
         if (this.spr_u00AE_ != null) {
            sprjtba.spr_u2022_.spr_uFE3B_ = new sprzbca();
            sprjtba.spr_u2022_.spr_uFE3B_.spr_u203C_ = this.spr_u00AE_;
         }

         if (this.spr_u2122_ == TriState.TRUE) {
            sprjtba.spr_u2022_.spr_u00B6_ = new sprjyba();
            sprjtba.spr_u2022_.spr_u00B6_.spr_u201D_ = this.spr_u2122_;
         }

         if (this.spr_u2026_ != null) {
            String s = "http://schemas.openxmlformats.org/drawingml/2006/chart";
            String s1 = sprfpz.spr_u252F__u253B_/* $VF was: spr┯┻ */().spr_u233E__u253B_/* $VF was: spr⌾┻ */(s);
            sprjtba.spr_u2022_.spr_u2031_ = (sprecz)sprfpz.createElement(s1, "spPr", s);
            sprjtba.spr_u2022_.spr_u2031_.spr_u2157__u253B_/* $VF was: spr⅗┻ */();
            this.spr_u2026_.spr_u2520__u3020_/* $VF was: spr┠〠 */(sprjtba.spr_u2022_.spr_u2031_);
         }

         if (!"".equals(this.spr_u201C_)) {
            sprjtba.spr_u2022_.spr_u2020_ = new sprtpba();
            sprjtba.spr_u2022_.spr_u2020_.spr_u203C_ = this.spr_u201C_;
            sprjtba.spr_u2022_.spr_u2020_.spr_u2031_ = this.spr_u2018_;
         }

         if (this.spr_u201D_ != null) {
            PortionFormatEx portionformatex;
            if (!Float.isNaN((portionformatex = this.spr_u201D_.getParagraphs().get(0).getParagraphProperties().getDefaultTextRangeProperties()).getFontHeight())
               || portionformatex.isBold() == TriState.TRUE
               || portionformatex.isItalic() == TriState.TRUE
               || portionformatex.getLatinFont() != null
               || portionformatex.getEastAsianFont() != null
               || portionformatex.getFill().getFillType() == FillFormatType.SOLID) {
               sprjtba.spr_u2022_.spr_uFEFF__u2014_ = this.spr_u201D_;
            }
         } else {
            sprjtba.spr_u2022_.spr_uFEFF__u2014_ = null;
         }

         if (this.spr_u00B6_ != null) {
            sprjtba.spr_u2022_.spr_u203B_ = this.spr_u00B6_;
         }

         if (this.spr_u2021_ != null) {
            sprjtba.spr_u2022_.spr_u2026_ = this.spr_u2021_;
         }
      }

      if (this.getCount() > 0) {
         Iterator iterator;
         Iterator iterator1 = iterator = this.spr_u2019_.iterator();

         while (iterator1.hasNext()) {
            ChartDataLabel chartdatalabel = (ChartDataLabel)iterator.next();
            iterator1 = iterator;
            chartdatalabel.spr_u257E__u3020_/* $VF was: spr╾〠 */(sprjtba, sprfpz);
         }
      }
   }

   public boolean getCategoryNameVisible() {
      return this.spr_u2023_;
   }

   public void setPosition(ChartDataLabelPosition chartdatalabelposition) {
      String s = spr_u2515__u3020_/* $VF was: spr┕〠 */(this.spr_uFE3B_, chartdatalabelposition);
      if ("".equals(s)) {
         this.spr_u00AE_ = chartdatalabelposition;
      } else {
         throw new IllegalStateException(new StringBuilder().insert(0, sprlep.spr_u2156__u201C_/* $VF was: spr⅖“ */("[(x.\u007f.d)+1j+~\"x}+")).append(s).toString());
      }
   }

   public int getCount() {
      return this.spr_u2019_.size();
   }

   public ChartEffectFormat spr_u215A__u3020_/* $VF was: spr⅚〠 */() {
      return this.spr_u2026_;
   }

   public DataLabelShapeType getDataLabelShapeType() {
      return this.spr_u2013_;
   }

   public boolean getLegendKeyVisible() {
      return this.spr_u203B_;
   }

   public ITextFrameProperties getTextProperties() {
      return this.spr_u201D_;
   }

   public FillFormat getFill() {
      return this.spr_u215A__u3020_/* $VF was: spr⅚〠 */().getFill();
   }

   public boolean isDelete() {
      return this.spr_u2122_ == TriState.TRUE;
   }

   public void hasDataSource(boolean i) {
      this.spr_u2018_ = (boolean)i;
   }

   public int spr_u2515__u3027_/* $VF was: spr┕〧 */(ChartDataLabel chartdatalabel) {
      if (chartdatalabel == null) {
         return -1;
      }

      int a = sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(this.spr_u2019_, chartdatalabel);
      ((ChartDataLabel)this.spr_u2019_.get(a)).spr_u2020_ = this.spr_u2527__u3027_/* $VF was: spr┧〧 */();
      return a;
   }

   public IChartGridLine getLeaderLines() {
      ChartType a;
      if ((a = this.spr_uFE3B_.spr_u244A_.getType()) != ChartType.PIE
         && a != ChartType.PIE_3_D
         && a != ChartType.PIE_3_D_EXPLODED
         && a != ChartType.PIE_BAR
         && a != ChartType.PIE_EXPLODED
         && a != ChartType.PIE_OF_PIE
         && a != ChartType.DOUGHNUT_EXPLODED
         && a != ChartType.DOUGHNUT) {
         ChartDataLabelCollection chartdatalabelcollection1;
         if (this.spr_u2021_ == null) {
            this.spr_u2021_ = new sprczba();
            chartdatalabelcollection1 = this;
            this.spr_u2021_.spr_u2031_ = new TextLineFormat(null);
         } else {
            if (this.spr_u2021_.spr_u2031_ == null) {
               this.spr_u2021_.spr_u2031_ = new TextLineFormat(null);
            }

            chartdatalabelcollection1 = this;
         }

         return chartdatalabelcollection1.spr_u2021_.spr_u2031_;
      } else {
         ChartDataLabelCollection chartdatalabelcollection2;
         if (this.spr_u00B6_ == null) {
            chartdatalabelcollection2 = this;
            this.spr_u00B6_ = new sprczba();
            this.spr_u00B6_.spr_u2031_ = new TextLineFormat(null);
         } else {
            if (this.spr_u00B6_.spr_u2031_ == null) {
               this.spr_u00B6_.spr_u2031_ = new TextLineFormat(null);
            }

            chartdatalabelcollection2 = this;
         }

         return chartdatalabelcollection2.spr_u00B6_.spr_u2031_;
      }
   }

   public void setNumberFormat(String s) {
      this.spr_u201C_ = s;
   }

   

   public ChartDataLabel get(int i) {
      return (ChartDataLabel)this.spr_u2019_.get(i);
   }

   public boolean getSeriesNameVisible() {
      return this.spr_u2020_;
   }

   @Override
   public sprtca iterator() {
      return this.spr_u2019_.iterator();
   }

   public int indexOf(ChartDataLabel chartdatalabel) {
      return this.spr_u2019_.indexOf(chartdatalabel);
   }

   public boolean getLeaderLinesVisible() {
      ChartType a;
      return (a = this.spr_uFE3B_.spr_u244A_.getType()) != ChartType.PIE
            && a != ChartType.PIE_3_D
            && a != ChartType.PIE_3_D_EXPLODED
            && a != ChartType.PIE_BAR
            && a != ChartType.PIE_EXPLODED
            && a != ChartType.PIE_OF_PIE
            && a != ChartType.DOUGHNUT_EXPLODED
            && a != ChartType.DOUGHNUT
         ? this.spr_u2046_
         : this.spr_u00A9_;
   }

   public void setBubbleSizeVisible(boolean i) {
      this.spr_uFEFF__u2014_ = (boolean)i;
   }

   public static String spr_u2515__u3020_/* $VF was: spr┕〠 */(ChartSeriesDataFormat chartseriesdataformat, ChartDataLabelPosition chartdatalabelposition) {
      if (chartseriesdataformat.getType() != ChartType.COLUMN_CLUSTERED && chartseriesdataformat.getType() != ChartType.BAR_CLUSTERED) {
         if (chartseriesdataformat.getType() != ChartType.COLUMN_STACKED
            && chartseriesdataformat.getType() != ChartType.COLUMN_100_PERCENT_STACKED
            && chartseriesdataformat.getType() != ChartType.BAR_STACKED
            && chartseriesdataformat.getType() != ChartType.BAR_100_PERCENT_STACKED) {
            if (chartseriesdataformat.getType() != ChartType.PIE
               && chartseriesdataformat.getType() != ChartType.PIE_3_D
               && chartseriesdataformat.getType() != ChartType.PIE_OF_PIE
               && chartseriesdataformat.getType() != ChartType.PIE_BAR
               && chartseriesdataformat.getType() != ChartType.PIE_EXPLODED
               && chartseriesdataformat.getType() != ChartType.PIE_3_D_EXPLODED) {
               if (chartseriesdataformat.getType() != ChartType.LINE_MARKERS
                  && chartseriesdataformat.getType() != ChartType.LINE_MARKERS_STACKED
                  && chartseriesdataformat.getType() != ChartType.LINE_MARKERS_100_PERCENT_STACKED
                  && chartseriesdataformat.getType() != ChartType.LINE
                  && chartseriesdataformat.getType() != ChartType.LINE_100_PERCENT_STACKED
                  && chartseriesdataformat.getType() != ChartType.LINE_STACKED
                  && chartseriesdataformat.getType() != ChartType.SCATTER_MARKERS
                  && chartseriesdataformat.getType() != ChartType.SCATTER_SMOOTH_LINES
                  && chartseriesdataformat.getType() != ChartType.SCATTER_SMOOTH_LINES_AND_MARKERS
                  && chartseriesdataformat.getType() != ChartType.SCATTER_STRAIGHT_LINES
                  && chartseriesdataformat.getType() != ChartType.SCATTER_STRAIGHT_LINES_AND_MARKERS
                  && chartseriesdataformat.getType() != ChartType.STOCK_HIGH_LOW_CLOSE
                  && chartseriesdataformat.getType() != ChartType.STOCK_OPEN_HIGH_LOW_CASE
                  && chartseriesdataformat.getType() != ChartType.STOCK_VOLUME_HIGH_LOW_CASE
                  && chartseriesdataformat.getType() != ChartType.STOCK_VOLUME_OPEN_HIGH_LOW_CASE
                  && chartseriesdataformat.getType() != ChartType.BUBBLE
                  && chartseriesdataformat.getType() != ChartType.BUBBLE_3_D) {
                  return sprigk.spr_u2156__u201C_/* $VF was: spr⅖“ */("I\u001ds\tz\\q\u0013k\\y\u0013j\u0012{R");
               } else {
                  return chartdatalabelposition != ChartDataLabelPosition.CENTER
                        && chartdatalabelposition != ChartDataLabelPosition.BOTTOM
                        && chartdatalabelposition != ChartDataLabelPosition.TOP
                        && chartdatalabelposition != ChartDataLabelPosition.LEFT
                        && chartdatalabelposition != ChartDataLabelPosition.RIGHT
                     ? ChartDataLabelPosition.CENTER
                        + sprigk.spr_u2156__u201C_/* $VF was: spr⅖“ */("3\\")
                        + ChartDataLabelPosition.BOTTOM
                        + sprlep.spr_u2156__u201C_/* $VF was: spr⅖“ */("k+")
                        + ChartDataLabelPosition.TOP
                        + sprigk.spr_u2156__u201C_/* $VF was: spr⅖“ */("3\\")
                        + ChartDataLabelPosition.LEFT
                        + sprlep.spr_u2156__u201C_/* $VF was: spr⅖“ */("k+")
                        + ChartDataLabelPosition.RIGHT
                     : "";
               }
            } else {
               return chartdatalabelposition != ChartDataLabelPosition.CENTER
                     && chartdatalabelposition != ChartDataLabelPosition.INSIDE_END
                     && chartdatalabelposition != ChartDataLabelPosition.BEST_FIT
                     && chartdatalabelposition != ChartDataLabelPosition.OUTSIDE_END
                  ? new StringBuilder()
                     .insert(0, ChartDataLabelPosition.CENTER.getName())
                     .append(sprlep.spr_u2156__u201C_/* $VF was: spr⅖“ */("k+"))
                     .append(ChartDataLabelPosition.INSIDE_END.getName())
                     .append(sprigk.spr_u2156__u201C_/* $VF was: spr⅖“ */("3\\"))
                     .append(ChartDataLabelPosition.BEST_FIT.getName())
                     .append(sprlep.spr_u2156__u201C_/* $VF was: spr⅖“ */("k+"))
                     .append(ChartDataLabelPosition.OUTSIDE_END.getName())
                     .toString()
                  : "";
            }
         } else {
            return chartdatalabelposition != ChartDataLabelPosition.CENTER
                  && chartdatalabelposition != ChartDataLabelPosition.INSIDE_BASE
                  && chartdatalabelposition != ChartDataLabelPosition.INSIDE_END
               ? new StringBuilder()
                  .insert(0, ChartDataLabelPosition.CENTER.getName())
                  .append(sprlep.spr_u2156__u201C_/* $VF was: spr⅖“ */("k+"))
                  .append(ChartDataLabelPosition.INSIDE_BASE.getName())
                  .append(sprigk.spr_u2156__u201C_/* $VF was: spr⅖“ */("3\\"))
                  .append(ChartDataLabelPosition.INSIDE_END.getName())
                  .toString()
               : "";
         }
      } else {
         return chartdatalabelposition != ChartDataLabelPosition.CENTER
               && chartdatalabelposition != ChartDataLabelPosition.INSIDE_BASE
               && chartdatalabelposition != ChartDataLabelPosition.INSIDE_END
               && chartdatalabelposition != ChartDataLabelPosition.OUTSIDE_END
            ? new StringBuilder()
               .insert(0, ChartDataLabelPosition.CENTER.getName())
               .append(sprigk.spr_u2156__u201C_/* $VF was: spr⅖“ */("3\\"))
               .append(ChartDataLabelPosition.INSIDE_BASE.getName())
               .append(sprlep.spr_u2156__u201C_/* $VF was: spr⅖“ */("k+"))
               .append(ChartDataLabelPosition.INSIDE_END.getName())
               .append(sprigk.spr_u2156__u201C_/* $VF was: spr⅖“ */("3\\"))
               .append(ChartDataLabelPosition.OUTSIDE_END.getName())
               .toString()
            : "";
      }
   }


   public ChartDataLabelCollection(com.spire.presentation.charts.entity.ChartSeriesDataFormat arg0, com.spire.presentation.packages.sprbgca arg1) throws com.spire.presentation.DocumentEditException {
      super();
      com.spire.presentation.packages.sprwvn recoveredValue1 = new com.spire.presentation.packages.sprwvn();
      this.spr_u2019_ = recoveredValue1;
      this.spr_u00A9_ = ((1 & 1) != 0);
      this.spr_u2022_ = null;
      com.spire.presentation.TriState recoveredValue2 = com.spire.presentation.TriState.FALSE;
      this.spr_u2122_ = recoveredValue2;
      com.spire.presentation.charts.DataLabelShapeType recoveredValue3 = com.spire.presentation.charts.DataLabelShapeType.None;
      this.spr_u2013_ = recoveredValue3;
      this.spr_uFE3B_ = arg0;
      if (arg1 == null) {
         return;
      } else {
         com.spire.presentation.packages.sprzbca recoveredValue4 = ((com.spire.presentation.packages.sprbgca)(arg1)).spr_uFE3B_;
         joinrecoveredValue5: {
   if (recoveredValue4 == null) {
            com.spire.presentation.charts.ChartDataLabelPosition recoveredValue6 = com.spire.presentation.charts.ChartDataLabelPosition.NULL;
            this.spr_u00AE_ = recoveredValue6;
            
            break joinrecoveredValue5;
         } else {
            com.spire.presentation.packages.sprzbca recoveredValue8 = ((com.spire.presentation.packages.sprbgca)(arg1)).spr_uFE3B_;
            com.spire.presentation.charts.ChartDataLabelPosition recoveredValue9 = ((com.spire.presentation.packages.sprzbca)(recoveredValue8)).spr_u203C_;
            this.spr_u00AE_ = recoveredValue9;
            
            break joinrecoveredValue5;
         }
         }
         com.spire.presentation.packages.sprpqba recoveredValue11 = ((com.spire.presentation.packages.sprbgca)(arg1)).spr_u203C_;
         joinrecoveredValue12: {
   if (recoveredValue11 == null) {
            
            break joinrecoveredValue12;
         } else {
            com.spire.presentation.packages.sprpqba recoveredValue14 = ((com.spire.presentation.packages.sprbgca)(arg1)).spr_u203C_;
            boolean recoveredValue15 = ((com.spire.presentation.packages.sprpqba)(recoveredValue14)).spr_u203C_;
            this.spr_u203B_ = recoveredValue15;
            
            break joinrecoveredValue12;
         }
         }
         com.spire.presentation.packages.sprpqba recoveredValue17 = ((com.spire.presentation.packages.sprbgca)(arg1)).spr_u00AC_;
         joinrecoveredValue18: {
   if (recoveredValue17 == null) {
            
            break joinrecoveredValue18;
         } else {
            com.spire.presentation.packages.sprpqba recoveredValue20 = ((com.spire.presentation.packages.sprbgca)(arg1)).spr_u00AC_;
            boolean recoveredValue21 = ((com.spire.presentation.packages.sprpqba)(recoveredValue20)).spr_u203C_;
            this.spr_u00AC_ = recoveredValue21;
            
            break joinrecoveredValue18;
         }
         }
         com.spire.presentation.packages.sprpqba recoveredValue23 = ((com.spire.presentation.packages.sprbgca)(arg1)).spr_u00A7_;
         joinrecoveredValue24: {
   if (recoveredValue23 == null) {
            
            break joinrecoveredValue24;
         } else {
            com.spire.presentation.packages.sprpqba recoveredValue26 = ((com.spire.presentation.packages.sprbgca)(arg1)).spr_u00A7_;
            boolean recoveredValue27 = ((com.spire.presentation.packages.sprpqba)(recoveredValue26)).spr_u203C_;
            this.spr_u2023_ = recoveredValue27;
            
            break joinrecoveredValue24;
         }
         }
         com.spire.presentation.packages.sprpqba recoveredValue29 = ((com.spire.presentation.packages.sprbgca)(arg1)).spr_u2046_;
         joinrecoveredValue30: {
   if (recoveredValue29 == null) {
            
            break joinrecoveredValue30;
         } else {
            com.spire.presentation.packages.sprpqba recoveredValue32 = ((com.spire.presentation.packages.sprbgca)(arg1)).spr_u2046_;
            boolean recoveredValue33 = ((com.spire.presentation.packages.sprpqba)(recoveredValue32)).spr_u203C_;
            this.spr_u2020_ = recoveredValue33;
            
            break joinrecoveredValue30;
         }
         }
         com.spire.presentation.packages.sprpqba recoveredValue35 = ((com.spire.presentation.packages.sprbgca)(arg1)).spr_u2021_;
         joinrecoveredValue36: {
   if (recoveredValue35 == null) {
            
            break joinrecoveredValue36;
         } else {
            com.spire.presentation.packages.sprpqba recoveredValue38 = ((com.spire.presentation.packages.sprbgca)(arg1)).spr_u2021_;
            boolean recoveredValue39 = ((com.spire.presentation.packages.sprpqba)(recoveredValue38)).spr_u203C_;
            this.spr_u203C_ = recoveredValue39;
            
            break joinrecoveredValue36;
         }
         }
         com.spire.presentation.packages.sprpqba recoveredValue41 = ((com.spire.presentation.packages.sprbgca)(arg1)).spr_u2122_;
         joinrecoveredValue42: {
   if (recoveredValue41 == null) {
            
            break joinrecoveredValue42;
         } else {
            com.spire.presentation.packages.sprpqba recoveredValue44 = ((com.spire.presentation.packages.sprbgca)(arg1)).spr_u2122_;
            boolean recoveredValue45 = ((com.spire.presentation.packages.sprpqba)(recoveredValue44)).spr_u203C_;
            this.spr_uFEFF__u2014_ = recoveredValue45;
            
            break joinrecoveredValue42;
         }
         }
         com.spire.presentation.packages.sprpqba recoveredValue47 = ((com.spire.presentation.packages.sprbgca)(arg1)).spr_u2018_;
         joinrecoveredValue48: {
   if (recoveredValue47 == null) {
            java.lang.String recoveredValue49 = "12.0000";
            com.spire.presentation.charts.entity.ChartSeriesDataFormat recoveredValue50 = ((com.spire.presentation.collections.ChartDataLabelCollection)(this)).spr_uFE3B_;
            com.spire.presentation.packages.sprebca recoveredValue51 = ((com.spire.presentation.charts.entity.ChartSeriesDataFormat)(recoveredValue50)).spr_u244A_;
            com.spire.presentation.Presentation recoveredValue52 = ((com.spire.presentation.packages.sprebca)(recoveredValue51)).getPresentation();
            com.spire.presentation.IDocumentProperty recoveredValue53 = ((com.spire.presentation.Presentation)(recoveredValue52)).getDocumentProperty();
            com.spire.presentation.packages.sprvnca recoveredValue54 = (com.spire.presentation.packages.sprvnca)((java.lang.Object)(recoveredValue53));
            java.lang.String recoveredValue55 = ((com.spire.presentation.packages.sprvnca)(recoveredValue54)).spr_u2541__u2157_();
            boolean recoveredValue56 = ((java.lang.String)(recoveredValue49)).equals((java.lang.Object)(recoveredValue55));
            joinrecoveredValue57: {
      if ((recoveredValue56 ? 1 : 0) == 0) {
               
               break joinrecoveredValue57;
            } else {
               this.spr_u00A9_ = ((0 & 1) != 0);
               
               break joinrecoveredValue57;
            }
            }
            
            break joinrecoveredValue48;
         } else {
            com.spire.presentation.packages.sprpqba recoveredValue61 = ((com.spire.presentation.packages.sprbgca)(arg1)).spr_u2018_;
            boolean recoveredValue62 = ((com.spire.presentation.packages.sprpqba)(recoveredValue61)).spr_u203C_;
            this.spr_u00A9_ = recoveredValue62;
            
            break joinrecoveredValue48;
         }
         }
         com.spire.presentation.packages.sprpqba recoveredValue64 = ((com.spire.presentation.packages.sprbgca)(arg1)).spr_u2022_;
         joinrecoveredValue65: {
   if (recoveredValue64 == null) {
            
            break joinrecoveredValue65;
         } else {
            com.spire.presentation.packages.sprpqba recoveredValue67 = ((com.spire.presentation.packages.sprbgca)(arg1)).spr_u2022_;
            boolean recoveredValue68 = ((com.spire.presentation.packages.sprpqba)(recoveredValue67)).spr_u203C_;
            this.spr_u2046_ = recoveredValue68;
            
            break joinrecoveredValue65;
         }
         }
         com.spire.presentation.packages.sprhfr recoveredValue70 = ((com.spire.presentation.packages.sprbgca)(arg1)).spr_u2013_;
         joinrecoveredValue71: {
   if (recoveredValue70 == null) {
            
            break joinrecoveredValue71;
         } else {
            com.spire.presentation.packages.sprhfr recoveredValue73 = ((com.spire.presentation.packages.sprbgca)(arg1)).spr_u2013_;
            this.spr_u2031_ = recoveredValue73;
            
            break joinrecoveredValue71;
         }
         }
         com.spire.presentation.charts.DataLabelShapeType recoveredValue75 = ((com.spire.presentation.packages.sprbgca)(arg1)).spr_u201C_;
         com.spire.presentation.charts.DataLabelShapeType recoveredValue76 = com.spire.presentation.charts.DataLabelShapeType.None;
         joinrecoveredValue77: {
   if (((java.lang.Object)(recoveredValue75)) == ((java.lang.Object)(recoveredValue76))) {
            
            break joinrecoveredValue77;
         } else {
            com.spire.presentation.charts.DataLabelShapeType recoveredValue79 = ((com.spire.presentation.packages.sprbgca)(arg1)).spr_u201C_;
            this.spr_u2013_ = recoveredValue79;
            
            break joinrecoveredValue77;
         }
         }
         com.spire.presentation.packages.sprqlba recoveredValue81 = ((com.spire.presentation.packages.sprbgca)(arg1)).spr_u00A9_;
         joinrecoveredValue82: {
   if (recoveredValue81 == null) {
            com.spire.presentation.charts.ChartType recoveredValue83 = ((com.spire.presentation.charts.entity.ChartSeriesDataFormat)(arg0)).getType();
            com.spire.presentation.charts.ChartType recoveredValue84 = com.spire.presentation.charts.ChartType.PIE;
            if (((java.lang.Object)(recoveredValue83)) == ((java.lang.Object)(recoveredValue84))) {
               boolean recoveredValue85 = ((com.spire.presentation.collections.ChartDataLabelCollection)(this)).spr_u203C_;
               if ((recoveredValue85 ? 1 : 0) == 0) {
                  java.lang.String recoveredValue86 = ",";
                  this.spr_u00A7_ = recoveredValue86;
                  
                  break joinrecoveredValue82;
               } else {
                  boolean recoveredValue88 = ((com.spire.presentation.collections.ChartDataLabelCollection)(this)).spr_u2023_;
                  if ((recoveredValue88 ? 1 : 0) == 0) {
                     java.lang.String recoveredValue89 = ",";
                     this.spr_u00A7_ = recoveredValue89;
                     
                     break joinrecoveredValue82;
                  } else {
                     boolean recoveredValue91 = ((com.spire.presentation.collections.ChartDataLabelCollection)(this)).spr_u00AC_;
                     if ((recoveredValue91 ? 1 : 0) != 0) {
                        java.lang.String recoveredValue92 = ",";
                        this.spr_u00A7_ = recoveredValue92;
                        
                        break joinrecoveredValue82;
                     } else {
                        boolean recoveredValue94 = ((com.spire.presentation.collections.ChartDataLabelCollection)(this)).spr_u2020_;
                        if ((recoveredValue94 ? 1 : 0) != 0) {
                           java.lang.String recoveredValue95 = ",";
                           this.spr_u00A7_ = recoveredValue95;
                           
                           break joinrecoveredValue82;
                        } else {
                           
                           break joinrecoveredValue82;
                        }
                     }
                  }
               }
            } else {
               com.spire.presentation.charts.ChartType recoveredValue98 = ((com.spire.presentation.charts.entity.ChartSeriesDataFormat)(arg0)).getType();
               com.spire.presentation.charts.ChartType recoveredValue99 = com.spire.presentation.charts.ChartType.PIE_3_D;
               if (((java.lang.Object)(recoveredValue98)) == ((java.lang.Object)(recoveredValue99))) {
                  boolean recoveredValue100 = ((com.spire.presentation.collections.ChartDataLabelCollection)(this)).spr_u203C_;
                  if ((recoveredValue100 ? 1 : 0) == 0) {
                     java.lang.String recoveredValue101 = ",";
                     this.spr_u00A7_ = recoveredValue101;
                     
                     break joinrecoveredValue82;
                  } else {
                     boolean recoveredValue103 = ((com.spire.presentation.collections.ChartDataLabelCollection)(this)).spr_u2023_;
                     if ((recoveredValue103 ? 1 : 0) == 0) {
                        java.lang.String recoveredValue104 = ",";
                        this.spr_u00A7_ = recoveredValue104;
                        
                        break joinrecoveredValue82;
                     } else {
                        boolean recoveredValue106 = ((com.spire.presentation.collections.ChartDataLabelCollection)(this)).spr_u00AC_;
                        if ((recoveredValue106 ? 1 : 0) != 0) {
                           java.lang.String recoveredValue107 = ",";
                           this.spr_u00A7_ = recoveredValue107;
                           
                           break joinrecoveredValue82;
                        } else {
                           boolean recoveredValue109 = ((com.spire.presentation.collections.ChartDataLabelCollection)(this)).spr_u2020_;
                           if ((recoveredValue109 ? 1 : 0) != 0) {
                              java.lang.String recoveredValue110 = ",";
                              this.spr_u00A7_ = recoveredValue110;
                              
                              break joinrecoveredValue82;
                           } else {
                              
                              break joinrecoveredValue82;
                           }
                        }
                     }
                  }
               } else {
                  com.spire.presentation.charts.ChartType recoveredValue113 = ((com.spire.presentation.charts.entity.ChartSeriesDataFormat)(arg0)).getType();
                  com.spire.presentation.charts.ChartType recoveredValue114 = com.spire.presentation.charts.ChartType.PIE_3_D_EXPLODED;
                  if (((java.lang.Object)(recoveredValue113)) == ((java.lang.Object)(recoveredValue114))) {
                     boolean recoveredValue115 = ((com.spire.presentation.collections.ChartDataLabelCollection)(this)).spr_u203C_;
                     if ((recoveredValue115 ? 1 : 0) == 0) {
                        java.lang.String recoveredValue116 = ",";
                        this.spr_u00A7_ = recoveredValue116;
                        
                        break joinrecoveredValue82;
                     } else {
                        boolean recoveredValue118 = ((com.spire.presentation.collections.ChartDataLabelCollection)(this)).spr_u2023_;
                        if ((recoveredValue118 ? 1 : 0) == 0) {
                           java.lang.String recoveredValue119 = ",";
                           this.spr_u00A7_ = recoveredValue119;
                           
                           break joinrecoveredValue82;
                        } else {
                           boolean recoveredValue121 = ((com.spire.presentation.collections.ChartDataLabelCollection)(this)).spr_u00AC_;
                           if ((recoveredValue121 ? 1 : 0) != 0) {
                              java.lang.String recoveredValue122 = ",";
                              this.spr_u00A7_ = recoveredValue122;
                              
                              break joinrecoveredValue82;
                           } else {
                              boolean recoveredValue124 = ((com.spire.presentation.collections.ChartDataLabelCollection)(this)).spr_u2020_;
                              if ((recoveredValue124 ? 1 : 0) != 0) {
                                 java.lang.String recoveredValue125 = ",";
                                 this.spr_u00A7_ = recoveredValue125;
                                 
                                 break joinrecoveredValue82;
                              } else {
                                 
                                 break joinrecoveredValue82;
                              }
                           }
                        }
                     }
                  } else {
                     com.spire.presentation.charts.ChartType recoveredValue128 = ((com.spire.presentation.charts.entity.ChartSeriesDataFormat)(arg0)).getType();
                     com.spire.presentation.charts.ChartType recoveredValue129 = com.spire.presentation.charts.ChartType.DOUGHNUT;
                     if (((java.lang.Object)(recoveredValue128)) != ((java.lang.Object)(recoveredValue129))) {
                        java.lang.String recoveredValue130 = ",";
                        this.spr_u00A7_ = recoveredValue130;
                        
                        break joinrecoveredValue82;
                     } else {
                        boolean recoveredValue132 = ((com.spire.presentation.collections.ChartDataLabelCollection)(this)).spr_u203C_;
                        if ((recoveredValue132 ? 1 : 0) == 0) {
                           java.lang.String recoveredValue133 = ",";
                           this.spr_u00A7_ = recoveredValue133;
                           
                           break joinrecoveredValue82;
                        } else {
                           boolean recoveredValue135 = ((com.spire.presentation.collections.ChartDataLabelCollection)(this)).spr_u2023_;
                           if ((recoveredValue135 ? 1 : 0) == 0) {
                              java.lang.String recoveredValue136 = ",";
                              this.spr_u00A7_ = recoveredValue136;
                              
                              break joinrecoveredValue82;
                           } else {
                              boolean recoveredValue138 = ((com.spire.presentation.collections.ChartDataLabelCollection)(this)).spr_u00AC_;
                              if ((recoveredValue138 ? 1 : 0) != 0) {
                                 java.lang.String recoveredValue139 = ",";
                                 this.spr_u00A7_ = recoveredValue139;
                                 
                                 break joinrecoveredValue82;
                              } else {
                                 boolean recoveredValue141 = ((com.spire.presentation.collections.ChartDataLabelCollection)(this)).spr_u2020_;
                                 if ((recoveredValue141 ? 1 : 0) != 0) {
                                    java.lang.String recoveredValue142 = ",";
                                    this.spr_u00A7_ = recoveredValue142;
                                    
                                    break joinrecoveredValue82;
                                 } else {
                                    
                                    break joinrecoveredValue82;
                                 }
                              }
                           }
                        }
                     }
                  }
               }
            }
         } else {
            com.spire.presentation.packages.sprqlba recoveredValue145 = ((com.spire.presentation.packages.sprbgca)(arg1)).spr_u00A9_;
            java.lang.String recoveredValue146 = ((com.spire.presentation.packages.sprqlba)(recoveredValue145)).spr_u2031_;
            this.spr_u00A7_ = recoveredValue146;
            
            break joinrecoveredValue82;
         }
         }
         com.spire.presentation.packages.sprjyba recoveredValue148 = ((com.spire.presentation.packages.sprbgca)(arg1)).spr_u00B6_;
         com.spire.presentation.TriState recoveredValue159;
         joinrecoveredValue149: {
   if (recoveredValue148 == null) {
            com.spire.presentation.TriState recoveredValue150 = com.spire.presentation.TriState.FALSE;
            recoveredValue159 = (com.spire.presentation.TriState)(recoveredValue150);
            break joinrecoveredValue149;
         } else {
            com.spire.presentation.packages.sprjyba recoveredValue152 = ((com.spire.presentation.packages.sprbgca)(arg1)).spr_u00B6_;
            com.spire.presentation.TriState recoveredValue153 = ((com.spire.presentation.packages.sprjyba)(recoveredValue152)).spr_u201D_;
            com.spire.presentation.TriState recoveredValue154 = com.spire.presentation.TriState.TRUE;
            if (((java.lang.Object)(recoveredValue153)) != ((java.lang.Object)(recoveredValue154))) {
               com.spire.presentation.TriState recoveredValue155 = com.spire.presentation.TriState.FALSE;
               recoveredValue159 = (com.spire.presentation.TriState)(recoveredValue155);
               break joinrecoveredValue149;
            } else {
               com.spire.presentation.TriState recoveredValue157 = com.spire.presentation.TriState.TRUE;
               recoveredValue159 = (com.spire.presentation.TriState)(recoveredValue157);
               break joinrecoveredValue149;
            }
         }
         }
         this.spr_u2122_ = recoveredValue159;
         com.spire.presentation.packages.sprtpba recoveredValue160 = ((com.spire.presentation.packages.sprbgca)(arg1)).spr_u2020_;
         java.lang.String recoveredValue167;
         joinrecoveredValue161: {
   if (recoveredValue160 == null) {
            java.lang.String recoveredValue162 = "";
            recoveredValue167 = (java.lang.String)(recoveredValue162);
            break joinrecoveredValue161;
         } else {
            com.spire.presentation.packages.sprtpba recoveredValue164 = ((com.spire.presentation.packages.sprbgca)(arg1)).spr_u2020_;
            java.lang.String recoveredValue165 = ((com.spire.presentation.packages.sprtpba)(recoveredValue164)).spr_u203C_;
            recoveredValue167 = (java.lang.String)(recoveredValue165);
            break joinrecoveredValue161;
         }
         }
         this.spr_u201C_ = recoveredValue167;
         com.spire.presentation.packages.sprtpba recoveredValue168 = ((com.spire.presentation.packages.sprbgca)(arg1)).spr_u2020_;
         int recoveredValue175;
         joinrecoveredValue169: {
   if (recoveredValue168 == null) {
            recoveredValue175 = (int)(1);
            break joinrecoveredValue169;
         } else {
            com.spire.presentation.packages.sprtpba recoveredValue171 = ((com.spire.presentation.packages.sprbgca)(arg1)).spr_u2020_;
            boolean recoveredValue172 = ((com.spire.presentation.packages.sprtpba)(recoveredValue171)).spr_u2031_;
            if ((recoveredValue172 ? 1 : 0) == 0) {
               recoveredValue175 = (int)(0);
               break joinrecoveredValue169;
            } else {
               recoveredValue175 = (int)(1);
               break joinrecoveredValue169;
            }
         }
         }
         this.spr_u2018_ = ((recoveredValue175 & 1) != 0);
         tryExitrecoveredValue176: {
   try {
            com.spire.presentation.charts.entity.ChartEffectFormat recoveredValue180 = new com.spire.presentation.charts.entity.ChartEffectFormat((com.spire.presentation.packages.sprhfr)((((com.spire.presentation.packages.sprbgca)(arg1)).spr_u2031_)), (com.spire.presentation.packages.sprebca)((((com.spire.presentation.charts.entity.ChartSeriesDataFormat)(arg0)).spr_u244A_)));
            this.spr_u2026_ = recoveredValue180;
            
            break tryExitrecoveredValue176;
         } catch (java.lang.Exception recoveredValue182) {
            ((java.lang.Exception)(recoveredValue182)).printStackTrace();
            com.spire.presentation.packages.sprxbca recoveredValue183 = ((com.spire.presentation.packages.sprbgca)(arg1)).spr_uFEFF__u2014_;
            this.spr_u201D_ = recoveredValue183;
            com.spire.presentation.packages.sprxbca recoveredValue184 = ((com.spire.presentation.collections.ChartDataLabelCollection)(this)).spr_u201D_;
            joinrecoveredValue185: {
      if (recoveredValue184 == null) {
               com.spire.presentation.packages.sprxbca recoveredValue190 = new com.spire.presentation.packages.sprxbca((com.spire.presentation.ISlideComponent)((((com.spire.presentation.Shape)((((com.spire.presentation.charts.entity.ChartSeriesDataFormat)((((com.spire.presentation.collections.ChartDataLabelCollection)(this)).spr_uFE3B_))).spr_u244A_))).spr_u203B_)));
               this.spr_u201D_ = recoveredValue190;
               tryExitrecoveredValue191: {
         try {
                  com.spire.presentation.packages.sprxbca recoveredValue192 = ((com.spire.presentation.collections.ChartDataLabelCollection)(this)).spr_u201D_;
                  com.spire.presentation.collections.ParagraphCollection recoveredValue193 = ((com.spire.presentation.packages.sprxbca)(recoveredValue192)).getParagraphs();
                  com.spire.presentation.ParagraphEx recoveredValue195 = new com.spire.presentation.ParagraphEx();
                  int recoveredValue196 = ((com.spire.presentation.collections.ParagraphCollection)(recoveredValue193)).append((com.spire.presentation.ParagraphEx)(recoveredValue195));
                  
                  break tryExitrecoveredValue191;
               } catch (java.lang.Exception recoveredValue198) {
                  ((java.lang.Exception)(recoveredValue198)).printStackTrace();
                  
                  break joinrecoveredValue185;
               }
               }
               
               break joinrecoveredValue185;
            } else {
               com.spire.presentation.packages.sprxbca recoveredValue201 = ((com.spire.presentation.collections.ChartDataLabelCollection)(this)).spr_u201D_;
               com.spire.presentation.charts.entity.ChartSeriesDataFormat recoveredValue202 = ((com.spire.presentation.collections.ChartDataLabelCollection)(this)).spr_uFE3B_;
               com.spire.presentation.packages.sprebca recoveredValue203 = ((com.spire.presentation.charts.entity.ChartSeriesDataFormat)(recoveredValue202)).spr_u244A_;
               com.spire.presentation.ActiveSlide recoveredValue204 = ((com.spire.presentation.Shape)(recoveredValue203)).spr_u203B_;
               ((com.spire.presentation.packages.sprxbca)(recoveredValue201)).spr_u06E9_ = recoveredValue204;
               
               break joinrecoveredValue185;
            }
            }
            int recoveredValue206 = ((com.spire.presentation.packages.sprbgca)(arg1)).spr_u2593__u00AC_();
            if (recoveredValue206 <= 0) {
               com.spire.presentation.packages.sprczba recoveredValue207 = ((com.spire.presentation.packages.sprbgca)(arg1)).spr_u203B_;
               joinrecoveredValue208: {
         if (recoveredValue207 == null) {
                  
                  break joinrecoveredValue208;
               } else {
                  com.spire.presentation.packages.sprczba recoveredValue210 = ((com.spire.presentation.packages.sprbgca)(arg1)).spr_u203B_;
                  this.spr_u00B6_ = recoveredValue210;
                  
                  break joinrecoveredValue208;
               }
               }
               com.spire.presentation.packages.sprczba recoveredValue212 = ((com.spire.presentation.packages.sprbgca)(arg1)).spr_u2026_;
               joinrecoveredValue213: {
         if (recoveredValue212 == null) {
                  
                  break joinrecoveredValue213;
               } else {
                  com.spire.presentation.packages.sprczba recoveredValue215 = ((com.spire.presentation.packages.sprbgca)(arg1)).spr_u2026_;
                  this.spr_u2021_ = recoveredValue215;
                  
                  break joinrecoveredValue213;
               }
               }
               return;
            } else {
               java.util.Iterator recoveredValue217 = ((java.lang.Iterable)(arg1)).iterator();
               java.util.Iterator recoveredValue218 = recoveredValue217;
               java.util.Iterator recoveredValue219 = (java.util.Iterator)(recoveredValue217);
               looprecoveredValue220: while (true) {
                  boolean recoveredValue221 = ((java.util.Iterator)(recoveredValue219)).hasNext();
                  if ((recoveredValue221 ? 1 : 0) == 0) {
                     com.spire.presentation.packages.sprczba recoveredValue222 = ((com.spire.presentation.packages.sprbgca)(arg1)).spr_u203B_;
                     joinrecoveredValue223: {
               if (recoveredValue222 == null) {
                        
                        break joinrecoveredValue223;
                     } else {
                        com.spire.presentation.packages.sprczba recoveredValue225 = ((com.spire.presentation.packages.sprbgca)(arg1)).spr_u203B_;
                        this.spr_u00B6_ = recoveredValue225;
                        
                        break joinrecoveredValue223;
                     }
                     }
                     com.spire.presentation.packages.sprczba recoveredValue227 = ((com.spire.presentation.packages.sprbgca)(arg1)).spr_u2026_;
                     joinrecoveredValue228: {
               if (recoveredValue227 == null) {
                        
                        break joinrecoveredValue228;
                     } else {
                        com.spire.presentation.packages.sprczba recoveredValue230 = ((com.spire.presentation.packages.sprbgca)(arg1)).spr_u2026_;
                        this.spr_u2021_ = recoveredValue230;
                        
                        break joinrecoveredValue228;
                     }
                     }
                     return;
                  } else {
                     java.lang.Object recoveredValue232 = ((java.util.Iterator)(recoveredValue218)).next();
                     com.spire.presentation.packages.spryaca recoveredValue233 = (com.spire.presentation.packages.spryaca)((java.lang.Object)(recoveredValue232));
                     com.spire.presentation.packages.spryaca recoveredValue234 = recoveredValue233;
                     com.spire.presentation.packages.sprwvn recoveredValue235 = ((com.spire.presentation.collections.ChartDataLabelCollection)(this)).spr_u2019_;
                     com.spire.presentation.charts.entity.ChartDataLabel recoveredValue238 = new com.spire.presentation.charts.entity.ChartDataLabel((com.spire.presentation.charts.entity.ChartSeriesDataFormat)((((com.spire.presentation.collections.ChartDataLabelCollection)(this)).spr_uFE3B_)), (com.spire.presentation.packages.spryaca)(recoveredValue234));
                     int recoveredValue239 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue235), (java.lang.Object)(recoveredValue238));
                     java.util.Iterator recoveredValue240 = (java.util.Iterator)(recoveredValue218);
                     recoveredValue219 = recoveredValue240;
                     continue looprecoveredValue220;
                  }
               }
            }
         }
         }
         com.spire.presentation.packages.sprxbca recoveredValue241 = ((com.spire.presentation.packages.sprbgca)(arg1)).spr_uFEFF__u2014_;
         this.spr_u201D_ = recoveredValue241;
         com.spire.presentation.packages.sprxbca recoveredValue242 = ((com.spire.presentation.collections.ChartDataLabelCollection)(this)).spr_u201D_;
         joinrecoveredValue243: {
   if (recoveredValue242 == null) {
            com.spire.presentation.packages.sprxbca recoveredValue248 = new com.spire.presentation.packages.sprxbca((com.spire.presentation.ISlideComponent)((((com.spire.presentation.Shape)((((com.spire.presentation.charts.entity.ChartSeriesDataFormat)((((com.spire.presentation.collections.ChartDataLabelCollection)(this)).spr_uFE3B_))).spr_u244A_))).spr_u203B_)));
            this.spr_u201D_ = recoveredValue248;
            tryExitrecoveredValue249: {
      try {
               com.spire.presentation.packages.sprxbca recoveredValue250 = ((com.spire.presentation.collections.ChartDataLabelCollection)(this)).spr_u201D_;
               com.spire.presentation.collections.ParagraphCollection recoveredValue251 = ((com.spire.presentation.packages.sprxbca)(recoveredValue250)).getParagraphs();
               com.spire.presentation.ParagraphEx recoveredValue253 = new com.spire.presentation.ParagraphEx();
               int recoveredValue254 = ((com.spire.presentation.collections.ParagraphCollection)(recoveredValue251)).append((com.spire.presentation.ParagraphEx)(recoveredValue253));
               
               break tryExitrecoveredValue249;
            } catch (java.lang.Exception recoveredValue256) {
               ((java.lang.Exception)(recoveredValue256)).printStackTrace();
               
               break joinrecoveredValue243;
            }
            }
            
            break joinrecoveredValue243;
         } else {
            com.spire.presentation.packages.sprxbca recoveredValue259 = ((com.spire.presentation.collections.ChartDataLabelCollection)(this)).spr_u201D_;
            com.spire.presentation.charts.entity.ChartSeriesDataFormat recoveredValue260 = ((com.spire.presentation.collections.ChartDataLabelCollection)(this)).spr_uFE3B_;
            com.spire.presentation.packages.sprebca recoveredValue261 = ((com.spire.presentation.charts.entity.ChartSeriesDataFormat)(recoveredValue260)).spr_u244A_;
            com.spire.presentation.ActiveSlide recoveredValue262 = ((com.spire.presentation.Shape)(recoveredValue261)).spr_u203B_;
            ((com.spire.presentation.packages.sprxbca)(recoveredValue259)).spr_u06E9_ = recoveredValue262;
            
            break joinrecoveredValue243;
         }
         }
         int recoveredValue264 = ((com.spire.presentation.packages.sprbgca)(arg1)).spr_u2593__u00AC_();
         if (recoveredValue264 <= 0) {
            com.spire.presentation.packages.sprczba recoveredValue265 = ((com.spire.presentation.packages.sprbgca)(arg1)).spr_u203B_;
            joinrecoveredValue266: {
      if (recoveredValue265 == null) {
               
               break joinrecoveredValue266;
            } else {
               com.spire.presentation.packages.sprczba recoveredValue268 = ((com.spire.presentation.packages.sprbgca)(arg1)).spr_u203B_;
               this.spr_u00B6_ = recoveredValue268;
               
               break joinrecoveredValue266;
            }
            }
            com.spire.presentation.packages.sprczba recoveredValue270 = ((com.spire.presentation.packages.sprbgca)(arg1)).spr_u2026_;
            joinrecoveredValue271: {
      if (recoveredValue270 == null) {
               
               break joinrecoveredValue271;
            } else {
               com.spire.presentation.packages.sprczba recoveredValue273 = ((com.spire.presentation.packages.sprbgca)(arg1)).spr_u2026_;
               this.spr_u2021_ = recoveredValue273;
               
               break joinrecoveredValue271;
            }
            }
            return;
         } else {
            java.util.Iterator recoveredValue275 = ((java.lang.Iterable)(arg1)).iterator();
            java.util.Iterator recoveredValue276 = recoveredValue275;
            java.util.Iterator recoveredValue277 = (java.util.Iterator)(recoveredValue275);
            looprecoveredValue278: while (true) {
               boolean recoveredValue279 = ((java.util.Iterator)(recoveredValue277)).hasNext();
               if ((recoveredValue279 ? 1 : 0) == 0) {
                  com.spire.presentation.packages.sprczba recoveredValue280 = ((com.spire.presentation.packages.sprbgca)(arg1)).spr_u203B_;
                  joinrecoveredValue281: {
            if (recoveredValue280 == null) {
                     
                     break joinrecoveredValue281;
                  } else {
                     com.spire.presentation.packages.sprczba recoveredValue283 = ((com.spire.presentation.packages.sprbgca)(arg1)).spr_u203B_;
                     this.spr_u00B6_ = recoveredValue283;
                     
                     break joinrecoveredValue281;
                  }
                  }
                  com.spire.presentation.packages.sprczba recoveredValue285 = ((com.spire.presentation.packages.sprbgca)(arg1)).spr_u2026_;
                  joinrecoveredValue286: {
            if (recoveredValue285 == null) {
                     
                     break joinrecoveredValue286;
                  } else {
                     com.spire.presentation.packages.sprczba recoveredValue288 = ((com.spire.presentation.packages.sprbgca)(arg1)).spr_u2026_;
                     this.spr_u2021_ = recoveredValue288;
                     
                     break joinrecoveredValue286;
                  }
                  }
                  return;
               } else {
                  java.lang.Object recoveredValue290 = ((java.util.Iterator)(recoveredValue276)).next();
                  com.spire.presentation.packages.spryaca recoveredValue291 = (com.spire.presentation.packages.spryaca)((java.lang.Object)(recoveredValue290));
                  com.spire.presentation.packages.spryaca recoveredValue292 = recoveredValue291;
                  com.spire.presentation.packages.sprwvn recoveredValue293 = ((com.spire.presentation.collections.ChartDataLabelCollection)(this)).spr_u2019_;
                  com.spire.presentation.charts.entity.ChartDataLabel recoveredValue296 = new com.spire.presentation.charts.entity.ChartDataLabel((com.spire.presentation.charts.entity.ChartSeriesDataFormat)((((com.spire.presentation.collections.ChartDataLabelCollection)(this)).spr_uFE3B_)), (com.spire.presentation.packages.spryaca)(recoveredValue292));
                  int recoveredValue297 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue293), (java.lang.Object)(recoveredValue296));
                  java.util.Iterator recoveredValue298 = (java.util.Iterator)(recoveredValue276);
                  recoveredValue277 = recoveredValue298;
                  continue looprecoveredValue278;
               }
            }
         }
      }
   }

   public ChartDataLabelCollection(com.spire.presentation.charts.entity.ChartSeriesDataFormat arg0) throws java.lang.Exception {
      java.lang.String recoveredValue0 = "http://schemas.openxmlformats.org/drawingml/2006/chart";
      java.lang.String recoveredValue1 = "";
      super();
      com.spire.presentation.packages.sprwvn recoveredValue3 = new com.spire.presentation.packages.sprwvn();
      this.spr_u2019_ = recoveredValue3;
      this.spr_u00A9_ = ((1 & 1) != 0);
      this.spr_u2022_ = null;
      com.spire.presentation.TriState recoveredValue4 = com.spire.presentation.TriState.FALSE;
      this.spr_u2122_ = recoveredValue4;
      com.spire.presentation.charts.DataLabelShapeType recoveredValue5 = com.spire.presentation.charts.DataLabelShapeType.None;
      this.spr_u2013_ = recoveredValue5;
      this.spr_uFE3B_ = arg0;
      com.spire.presentation.charts.ChartDataLabelPosition recoveredValue6 = com.spire.presentation.charts.ChartDataLabelPosition.NULL;
      this.spr_u00AE_ = recoveredValue6;
      this.spr_u203B_ = ((0 & 1) != 0);
      this.spr_u00AC_ = ((0 & 1) != 0);
      this.spr_u2023_ = ((0 & 1) != 0);
      this.spr_u2020_ = ((0 & 1) != 0);
      this.spr_u203C_ = ((0 & 1) != 0);
      this.spr_uFEFF__u2014_ = ((0 & 1) != 0);
      this.spr_u00A9_ = ((0 & 1) != 0);
      this.spr_u00A7_ = recoveredValue1;
      com.spire.presentation.TriState recoveredValue7 = com.spire.presentation.TriState.FALSE;
      this.spr_u2122_ = recoveredValue7;
      this.spr_u201C_ = recoveredValue1;
      this.spr_u2018_ = ((1 & 1) != 0);
      java.lang.String recoveredValue8 = recoveredValue0;
      com.spire.presentation.packages.sprebca recoveredValue9 = ((com.spire.presentation.charts.entity.ChartSeriesDataFormat)(arg0)).spr_u244A_;
      com.spire.presentation.packages.sprfpz recoveredValue10 = ((com.spire.presentation.packages.sprebca)(recoveredValue9)).spr_uFEFF__u2014_;
      com.spire.presentation.packages.sprhfr recoveredValue11 = ((com.spire.presentation.packages.sprfpz)(recoveredValue10)).spr_u252F__u253B_();
      java.lang.String recoveredValue12 = ((com.spire.presentation.packages.sprhfr)(recoveredValue11)).spr_u233E__u253B_((java.lang.String)(recoveredValue8));
      java.lang.String recoveredValue13 = recoveredValue12;
      com.spire.presentation.packages.sprebca recoveredValue14 = ((com.spire.presentation.charts.entity.ChartSeriesDataFormat)(arg0)).spr_u244A_;
      com.spire.presentation.packages.sprfpz recoveredValue15 = ((com.spire.presentation.packages.sprebca)(recoveredValue14)).spr_uFEFF__u2014_;
      java.lang.String recoveredValue16 = "spPr";
      com.spire.presentation.packages.sprqwq recoveredValue17 = ((com.spire.presentation.packages.sprfpz)(recoveredValue15)).createElement((java.lang.String)(recoveredValue13), (java.lang.String)(recoveredValue16), (java.lang.String)(recoveredValue8));
      com.spire.presentation.packages.sprecz recoveredValue18 = (com.spire.presentation.packages.sprecz)((java.lang.Object)(recoveredValue17));
      com.spire.presentation.packages.sprecz recoveredValue19 = recoveredValue18;
      ((com.spire.presentation.packages.sprecz)(recoveredValue18)).spr_u2157__u253B_();
      tryExitrecoveredValue20: {
try {
         com.spire.presentation.charts.entity.ChartEffectFormat recoveredValue23 = new com.spire.presentation.charts.entity.ChartEffectFormat((com.spire.presentation.packages.sprhfr)(recoveredValue19), (com.spire.presentation.packages.sprebca)((((com.spire.presentation.charts.entity.ChartSeriesDataFormat)(arg0)).spr_u244A_)));
         this.spr_u2026_ = recoveredValue23;
         
         break tryExitrecoveredValue20;
      } catch (java.lang.Exception recoveredValue25) {
         ((java.lang.Exception)(recoveredValue25)).printStackTrace();
         com.spire.presentation.packages.sprxbca recoveredValue30 = new com.spire.presentation.packages.sprxbca((com.spire.presentation.ISlideComponent)((((com.spire.presentation.Shape)((((com.spire.presentation.charts.entity.ChartSeriesDataFormat)((((com.spire.presentation.collections.ChartDataLabelCollection)(this)).spr_uFE3B_))).spr_u244A_))).spr_u203B_)));
         this.spr_u201D_ = recoveredValue30;
         try {
            com.spire.presentation.packages.sprxbca recoveredValue31 = ((com.spire.presentation.collections.ChartDataLabelCollection)(this)).spr_u201D_;
            com.spire.presentation.collections.ParagraphCollection recoveredValue32 = ((com.spire.presentation.packages.sprxbca)(recoveredValue31)).getParagraphs();
            com.spire.presentation.ParagraphEx recoveredValue34 = new com.spire.presentation.ParagraphEx();
            int recoveredValue35 = ((com.spire.presentation.collections.ParagraphCollection)(recoveredValue32)).append((com.spire.presentation.ParagraphEx)(recoveredValue34));
            return;
         } catch (com.spire.presentation.DocumentEditException recoveredValue36) {
            ((com.spire.presentation.DocumentEditException)(recoveredValue36)).printStackTrace();
            return;
         }
      }
      }
      com.spire.presentation.packages.sprxbca recoveredValue41 = new com.spire.presentation.packages.sprxbca((com.spire.presentation.ISlideComponent)((((com.spire.presentation.Shape)((((com.spire.presentation.charts.entity.ChartSeriesDataFormat)((((com.spire.presentation.collections.ChartDataLabelCollection)(this)).spr_uFE3B_))).spr_u244A_))).spr_u203B_)));
      this.spr_u201D_ = recoveredValue41;
      try {
         com.spire.presentation.packages.sprxbca recoveredValue42 = ((com.spire.presentation.collections.ChartDataLabelCollection)(this)).spr_u201D_;
         com.spire.presentation.collections.ParagraphCollection recoveredValue43 = ((com.spire.presentation.packages.sprxbca)(recoveredValue42)).getParagraphs();
         com.spire.presentation.ParagraphEx recoveredValue45 = new com.spire.presentation.ParagraphEx();
         int recoveredValue46 = ((com.spire.presentation.collections.ParagraphCollection)(recoveredValue43)).append((com.spire.presentation.ParagraphEx)(recoveredValue45));
         return;
      } catch (com.spire.presentation.DocumentEditException recoveredValue47) {
         ((com.spire.presentation.DocumentEditException)(recoveredValue47)).printStackTrace();
         return;
      }
   }
}
