package com.spire.presentation.charts.entity;

import com.spire.presentation.DocumentEditException;
import com.spire.presentation.Field;
import com.spire.presentation.FieldType;
import com.spire.presentation.ITextFrameProperties;
import com.spire.presentation.ParagraphEx;
import com.spire.presentation.PortionEx;
import com.spire.presentation.PortionFormatEx;
import com.spire.presentation.PptObject;
import com.spire.presentation.TextAutofitType;
import com.spire.presentation.TriState;
import com.spire.presentation.charts.ChartDataLabelPosition;
import com.spire.presentation.charts.ChartType;
import com.spire.presentation.charts.DataLabelShapeType;
import com.spire.presentation.charts.IChartGridLine;
import com.spire.presentation.collections.ChartDataLabelCollection;
import com.spire.presentation.collections.TextRangeCollection;
import com.spire.presentation.drawing.EffectDag;
import com.spire.presentation.drawing.FillFormat;
import com.spire.presentation.drawing.FillFormatType;
import com.spire.presentation.drawing.FormatThreeD;
import com.spire.presentation.packages.sprbye;
import com.spire.presentation.packages.sprcnba;
import com.spire.presentation.packages.sprdfca;
import com.spire.presentation.packages.sprecz;
import com.spire.presentation.packages.sprepr;
import com.spire.presentation.packages.sprfpz;
import com.spire.presentation.packages.sprfwba;
import com.spire.presentation.packages.sprhfr;
import com.spire.presentation.packages.sprjtba;
import com.spire.presentation.packages.sprjyba;
import com.spire.presentation.packages.sprlzia;
import com.spire.presentation.packages.sprmqja;
import com.spire.presentation.packages.sprphja;
import com.spire.presentation.packages.sprpqba;
import com.spire.presentation.packages.sprptba;
import com.spire.presentation.packages.sprqeca;
import com.spire.presentation.packages.sprqlba;
import com.spire.presentation.packages.sprtny;
import com.spire.presentation.packages.sprtpba;
import com.spire.presentation.packages.sprxbca;
import com.spire.presentation.packages.spryaca;
import com.spire.presentation.packages.sprzbca;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

public class ChartDataLabel extends PptObject {
   public String spr_u222E_;
   public DataLabelShapeType spr_u232C_;
   public boolean spr_u224B_;
   private float spr_uFE34_;
   public boolean spr_u2042_;
   public String spr_u2030_ ;
   private float spr_uFE3C_;
   public boolean spr_u2023_;
   public boolean spr_u2013_;
   private float spr_uFEFF__u2014_;
   public ChartSeriesDataFormat spr_u00AC_;
   public String spr_uFE3B_;
   public ChartEffectFormat spr_u203B_;
   public sprhfr spr_u00A7_;
   public TriState spr_u2046_ ;
   private boolean spr_u2122_;
   public boolean spr_u2021_;
   public sprphja spr_u2022_;
   private float spr_u00AE_;
   public sprepr spr_u00A9_;
   public static final String VALUE_PLACEHOLDER = "####ValuePlaceholder####";
   public float spr_u2019_ ;
   public sprfwba spr_u00B6_;
   public boolean spr_u201C_;
   public sprxbca spr_u2018_;
   public int spr_u2020_;
   public boolean spr_u2026_;
   public ChartDataLabelPosition spr_u201D_;
   public boolean spr_u2031_;

   public void spr_u2591__u3020_/* $VF was: spr░〠 */(ChartEffectFormat charteffectformat) {
      this.spr_u203B_ = charteffectformat;
   }

   public DataLabelShapeType getDataLabelShapeType() {
      return this.spr_u232C_;
   }

   public void spr_u257E__u3020_(com.spire.presentation.packages.sprjtba arg0, com.spire.presentation.packages.sprfpz arg1) throws java.lang.Exception {
      com.spire.presentation.packages.spryaca recoveredValue1 = new com.spire.presentation.packages.spryaca();
      com.spire.presentation.packages.spryaca recoveredValue2 = recoveredValue1;
      int recoveredValue3 = 0;
      com.spire.presentation.TriState recoveredValue4 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u2046_;
      com.spire.presentation.TriState recoveredValue5 = com.spire.presentation.TriState.TRUE;
      int recoveredValue541;
      joinrecoveredValue6: {
if (((java.lang.Object)(recoveredValue4)) != ((java.lang.Object)(recoveredValue5))) {
         boolean recoveredValue7 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u2021_;
         int recoveredValue533;
         joinrecoveredValue8: {
   if ((recoveredValue7 ? 1 : 0) != 0) {
            com.spire.presentation.packages.sprpqba recoveredValue11 = new com.spire.presentation.packages.sprpqba((com.spire.presentation.packages.sprcnba)((com.spire.presentation.packages.sprcnba.spr_u2026_)));
            ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u2031_ = recoveredValue11;
            com.spire.presentation.packages.sprpqba recoveredValue12 = ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u2031_;
            boolean recoveredValue13 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u2021_;
            ((com.spire.presentation.packages.sprpqba)(recoveredValue12)).spr_u203C_ = recoveredValue13;
            com.spire.presentation.packages.sprpqba recoveredValue16 = new com.spire.presentation.packages.sprpqba((com.spire.presentation.packages.sprcnba)((com.spire.presentation.packages.sprcnba.spr_u00A9_)));
            ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u00AC_ = recoveredValue16;
            com.spire.presentation.packages.sprpqba recoveredValue17 = ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u00AC_;
            boolean recoveredValue18 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u2026_;
            ((com.spire.presentation.packages.sprpqba)(recoveredValue17)).spr_u203C_ = recoveredValue18;
            com.spire.presentation.packages.sprpqba recoveredValue21 = new com.spire.presentation.packages.sprpqba((com.spire.presentation.packages.sprcnba)((com.spire.presentation.packages.sprcnba.spr_u203C_)));
            ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u2023_ = recoveredValue21;
            com.spire.presentation.packages.sprpqba recoveredValue22 = ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u2023_;
            boolean recoveredValue23 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u2042_;
            ((com.spire.presentation.packages.sprpqba)(recoveredValue22)).spr_u203C_ = recoveredValue23;
            com.spire.presentation.packages.sprpqba recoveredValue26 = new com.spire.presentation.packages.sprpqba((com.spire.presentation.packages.sprcnba)((com.spire.presentation.packages.sprcnba.spr_u2020_)));
            ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u201C_ = recoveredValue26;
            com.spire.presentation.packages.sprpqba recoveredValue27 = ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u201C_;
            boolean recoveredValue28 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u2031_;
            ((com.spire.presentation.packages.sprpqba)(recoveredValue27)).spr_u203C_ = recoveredValue28;
            com.spire.presentation.packages.sprpqba recoveredValue31 = new com.spire.presentation.packages.sprpqba((com.spire.presentation.packages.sprcnba)((com.spire.presentation.packages.sprcnba.spr_u2018_)));
            ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u2019_ = recoveredValue31;
            com.spire.presentation.packages.sprpqba recoveredValue32 = ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u2019_;
            boolean recoveredValue33 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u201C_;
            ((com.spire.presentation.packages.sprpqba)(recoveredValue32)).spr_u203C_ = recoveredValue33;
            com.spire.presentation.packages.sprpqba recoveredValue36 = new com.spire.presentation.packages.sprpqba((com.spire.presentation.packages.sprcnba)((com.spire.presentation.packages.sprcnba.spr_u00B6_)));
            ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u2018_ = recoveredValue36;
            com.spire.presentation.packages.sprpqba recoveredValue37 = ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u2018_;
            boolean recoveredValue38 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u2013_;
            ((com.spire.presentation.packages.sprpqba)(recoveredValue37)).spr_u203C_ = recoveredValue38;
            java.lang.String recoveredValue39 = "";
            java.lang.String recoveredValue40 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_uFE3B_;
            boolean recoveredValue41 = ((java.lang.String)(recoveredValue39)).equals((java.lang.Object)(recoveredValue40));
            joinrecoveredValue42: {
      if ((recoveredValue41 ? 1 : 0) != 0) {
               
               break joinrecoveredValue42;
            } else {
               com.spire.presentation.packages.sprqlba recoveredValue45 = new com.spire.presentation.packages.sprqlba();
               ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_uFE3B_ = recoveredValue45;
               com.spire.presentation.packages.sprqlba recoveredValue46 = ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_uFE3B_;
               java.lang.String recoveredValue47 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_uFE3B_;
               ((com.spire.presentation.packages.sprqlba)(recoveredValue46)).spr_u2031_ = recoveredValue47;
               
               break joinrecoveredValue42;
            }
            }
            java.lang.String recoveredValue49 = "";
            java.lang.String recoveredValue50 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u222E_;
            boolean recoveredValue51 = ((java.lang.String)(recoveredValue49)).equals((java.lang.Object)(recoveredValue50));
            joinrecoveredValue52: {
      if ((recoveredValue51 ? 1 : 0) != 0) {
               
               break joinrecoveredValue52;
            } else {
               com.spire.presentation.packages.sprtpba recoveredValue55 = new com.spire.presentation.packages.sprtpba();
               ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u203C_ = recoveredValue55;
               com.spire.presentation.packages.sprtpba recoveredValue56 = ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u203C_;
               java.lang.String recoveredValue57 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u222E_;
               ((com.spire.presentation.packages.sprtpba)(recoveredValue56)).spr_u203C_ = recoveredValue57;
               com.spire.presentation.packages.sprtpba recoveredValue58 = ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u203C_;
               boolean recoveredValue59 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u224B_;
               ((com.spire.presentation.packages.sprtpba)(recoveredValue58)).spr_u2031_ = recoveredValue59;
               
               break joinrecoveredValue52;
            }
            }
            com.spire.presentation.charts.entity.ChartEffectFormat recoveredValue61 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u203B_;
            joinrecoveredValue62: {
      if (recoveredValue61 == null) {
               
               break joinrecoveredValue62;
            } else {
               java.lang.String recoveredValue64 = "http://schemas.openxmlformats.org/drawingml/2006/chart";
               java.lang.String recoveredValue65 = recoveredValue64;
               com.spire.presentation.packages.sprhfr recoveredValue66 = ((com.spire.presentation.packages.sprfpz)(arg1)).spr_u252F__u253B_();
               java.lang.String recoveredValue67 = ((com.spire.presentation.packages.sprhfr)(recoveredValue66)).spr_u233E__u253B_((java.lang.String)(recoveredValue65));
               java.lang.String recoveredValue68 = recoveredValue67;
               java.lang.String recoveredValue69 = "spPr";
               com.spire.presentation.packages.sprqwq recoveredValue70 = ((com.spire.presentation.packages.sprfpz)(arg1)).createElement((java.lang.String)(recoveredValue68), (java.lang.String)(recoveredValue69), (java.lang.String)(recoveredValue65));
               com.spire.presentation.packages.sprecz recoveredValue71 = (com.spire.presentation.packages.sprecz)((java.lang.Object)(recoveredValue70));
               ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u2026_ = recoveredValue71;
               com.spire.presentation.packages.sprecz recoveredValue72 = ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u2026_;
               ((com.spire.presentation.packages.sprecz)(recoveredValue72)).spr_u2157__u253B_();
               com.spire.presentation.charts.entity.ChartEffectFormat recoveredValue73 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u203B_;
               com.spire.presentation.packages.sprecz recoveredValue74 = ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u2026_;
               ((com.spire.presentation.charts.entity.ChartEffectFormat)(recoveredValue73)).spr_u2520__u3020_((com.spire.presentation.packages.sprhfr)(recoveredValue74));
               com.spire.presentation.packages.sprecz recoveredValue75 = ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u2026_;
               com.spire.presentation.packages.sprnxga recoveredValue76 = ((com.spire.presentation.packages.sprecz)(recoveredValue75)).spr_u25CF__u253A_();
               int recoveredValue77 = ((com.spire.presentation.packages.sprnxga)(recoveredValue76)).spr_u2593__u00AC_();
               if (recoveredValue77 != 0) {
                  
                  break joinrecoveredValue62;
               } else {
                  ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u2026_ = null;
                  
                  break joinrecoveredValue62;
               }
            }
            }
            int recoveredValue80 = 1;
            recoveredValue533 = (int)(recoveredValue80);
            break joinrecoveredValue8;
         } else {
            boolean recoveredValue82 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u2042_;
            if ((recoveredValue82 ? 1 : 0) != 0) {
               com.spire.presentation.packages.sprpqba recoveredValue85 = new com.spire.presentation.packages.sprpqba((com.spire.presentation.packages.sprcnba)((com.spire.presentation.packages.sprcnba.spr_u2026_)));
               ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u2031_ = recoveredValue85;
               com.spire.presentation.packages.sprpqba recoveredValue86 = ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u2031_;
               boolean recoveredValue87 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u2021_;
               ((com.spire.presentation.packages.sprpqba)(recoveredValue86)).spr_u203C_ = recoveredValue87;
               com.spire.presentation.packages.sprpqba recoveredValue90 = new com.spire.presentation.packages.sprpqba((com.spire.presentation.packages.sprcnba)((com.spire.presentation.packages.sprcnba.spr_u00A9_)));
               ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u00AC_ = recoveredValue90;
               com.spire.presentation.packages.sprpqba recoveredValue91 = ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u00AC_;
               boolean recoveredValue92 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u2026_;
               ((com.spire.presentation.packages.sprpqba)(recoveredValue91)).spr_u203C_ = recoveredValue92;
               com.spire.presentation.packages.sprpqba recoveredValue95 = new com.spire.presentation.packages.sprpqba((com.spire.presentation.packages.sprcnba)((com.spire.presentation.packages.sprcnba.spr_u203C_)));
               ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u2023_ = recoveredValue95;
               com.spire.presentation.packages.sprpqba recoveredValue96 = ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u2023_;
               boolean recoveredValue97 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u2042_;
               ((com.spire.presentation.packages.sprpqba)(recoveredValue96)).spr_u203C_ = recoveredValue97;
               com.spire.presentation.packages.sprpqba recoveredValue100 = new com.spire.presentation.packages.sprpqba((com.spire.presentation.packages.sprcnba)((com.spire.presentation.packages.sprcnba.spr_u2020_)));
               ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u201C_ = recoveredValue100;
               com.spire.presentation.packages.sprpqba recoveredValue101 = ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u201C_;
               boolean recoveredValue102 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u2031_;
               ((com.spire.presentation.packages.sprpqba)(recoveredValue101)).spr_u203C_ = recoveredValue102;
               com.spire.presentation.packages.sprpqba recoveredValue105 = new com.spire.presentation.packages.sprpqba((com.spire.presentation.packages.sprcnba)((com.spire.presentation.packages.sprcnba.spr_u2018_)));
               ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u2019_ = recoveredValue105;
               com.spire.presentation.packages.sprpqba recoveredValue106 = ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u2019_;
               boolean recoveredValue107 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u201C_;
               ((com.spire.presentation.packages.sprpqba)(recoveredValue106)).spr_u203C_ = recoveredValue107;
               com.spire.presentation.packages.sprpqba recoveredValue110 = new com.spire.presentation.packages.sprpqba((com.spire.presentation.packages.sprcnba)((com.spire.presentation.packages.sprcnba.spr_u00B6_)));
               ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u2018_ = recoveredValue110;
               com.spire.presentation.packages.sprpqba recoveredValue111 = ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u2018_;
               boolean recoveredValue112 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u2013_;
               ((com.spire.presentation.packages.sprpqba)(recoveredValue111)).spr_u203C_ = recoveredValue112;
               java.lang.String recoveredValue113 = "";
               java.lang.String recoveredValue114 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_uFE3B_;
               boolean recoveredValue115 = ((java.lang.String)(recoveredValue113)).equals((java.lang.Object)(recoveredValue114));
               joinrecoveredValue116: {
         if ((recoveredValue115 ? 1 : 0) != 0) {
                  
                  break joinrecoveredValue116;
               } else {
                  com.spire.presentation.packages.sprqlba recoveredValue119 = new com.spire.presentation.packages.sprqlba();
                  ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_uFE3B_ = recoveredValue119;
                  com.spire.presentation.packages.sprqlba recoveredValue120 = ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_uFE3B_;
                  java.lang.String recoveredValue121 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_uFE3B_;
                  ((com.spire.presentation.packages.sprqlba)(recoveredValue120)).spr_u2031_ = recoveredValue121;
                  
                  break joinrecoveredValue116;
               }
               }
               java.lang.String recoveredValue123 = "";
               java.lang.String recoveredValue124 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u222E_;
               boolean recoveredValue125 = ((java.lang.String)(recoveredValue123)).equals((java.lang.Object)(recoveredValue124));
               joinrecoveredValue126: {
         if ((recoveredValue125 ? 1 : 0) != 0) {
                  
                  break joinrecoveredValue126;
               } else {
                  com.spire.presentation.packages.sprtpba recoveredValue129 = new com.spire.presentation.packages.sprtpba();
                  ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u203C_ = recoveredValue129;
                  com.spire.presentation.packages.sprtpba recoveredValue130 = ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u203C_;
                  java.lang.String recoveredValue131 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u222E_;
                  ((com.spire.presentation.packages.sprtpba)(recoveredValue130)).spr_u203C_ = recoveredValue131;
                  com.spire.presentation.packages.sprtpba recoveredValue132 = ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u203C_;
                  boolean recoveredValue133 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u224B_;
                  ((com.spire.presentation.packages.sprtpba)(recoveredValue132)).spr_u2031_ = recoveredValue133;
                  
                  break joinrecoveredValue126;
               }
               }
               com.spire.presentation.charts.entity.ChartEffectFormat recoveredValue135 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u203B_;
               joinrecoveredValue136: {
         if (recoveredValue135 == null) {
                  
                  break joinrecoveredValue136;
               } else {
                  java.lang.String recoveredValue138 = "http://schemas.openxmlformats.org/drawingml/2006/chart";
                  java.lang.String recoveredValue139 = recoveredValue138;
                  com.spire.presentation.packages.sprhfr recoveredValue140 = ((com.spire.presentation.packages.sprfpz)(arg1)).spr_u252F__u253B_();
                  java.lang.String recoveredValue141 = ((com.spire.presentation.packages.sprhfr)(recoveredValue140)).spr_u233E__u253B_((java.lang.String)(recoveredValue139));
                  java.lang.String recoveredValue142 = recoveredValue141;
                  java.lang.String recoveredValue143 = "spPr";
                  com.spire.presentation.packages.sprqwq recoveredValue144 = ((com.spire.presentation.packages.sprfpz)(arg1)).createElement((java.lang.String)(recoveredValue142), (java.lang.String)(recoveredValue143), (java.lang.String)(recoveredValue139));
                  com.spire.presentation.packages.sprecz recoveredValue145 = (com.spire.presentation.packages.sprecz)((java.lang.Object)(recoveredValue144));
                  ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u2026_ = recoveredValue145;
                  com.spire.presentation.packages.sprecz recoveredValue146 = ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u2026_;
                  ((com.spire.presentation.packages.sprecz)(recoveredValue146)).spr_u2157__u253B_();
                  com.spire.presentation.charts.entity.ChartEffectFormat recoveredValue147 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u203B_;
                  com.spire.presentation.packages.sprecz recoveredValue148 = ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u2026_;
                  ((com.spire.presentation.charts.entity.ChartEffectFormat)(recoveredValue147)).spr_u2520__u3020_((com.spire.presentation.packages.sprhfr)(recoveredValue148));
                  com.spire.presentation.packages.sprecz recoveredValue149 = ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u2026_;
                  com.spire.presentation.packages.sprnxga recoveredValue150 = ((com.spire.presentation.packages.sprecz)(recoveredValue149)).spr_u25CF__u253A_();
                  int recoveredValue151 = ((com.spire.presentation.packages.sprnxga)(recoveredValue150)).spr_u2593__u00AC_();
                  if (recoveredValue151 != 0) {
                     
                     break joinrecoveredValue136;
                  } else {
                     ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u2026_ = null;
                     
                     break joinrecoveredValue136;
                  }
               }
               }
               int recoveredValue154 = 1;
               recoveredValue533 = (int)(recoveredValue154);
               break joinrecoveredValue8;
            } else {
               boolean recoveredValue156 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u2031_;
               if ((recoveredValue156 ? 1 : 0) != 0) {
                  com.spire.presentation.packages.sprpqba recoveredValue159 = new com.spire.presentation.packages.sprpqba((com.spire.presentation.packages.sprcnba)((com.spire.presentation.packages.sprcnba.spr_u2026_)));
                  ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u2031_ = recoveredValue159;
                  com.spire.presentation.packages.sprpqba recoveredValue160 = ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u2031_;
                  boolean recoveredValue161 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u2021_;
                  ((com.spire.presentation.packages.sprpqba)(recoveredValue160)).spr_u203C_ = recoveredValue161;
                  com.spire.presentation.packages.sprpqba recoveredValue164 = new com.spire.presentation.packages.sprpqba((com.spire.presentation.packages.sprcnba)((com.spire.presentation.packages.sprcnba.spr_u00A9_)));
                  ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u00AC_ = recoveredValue164;
                  com.spire.presentation.packages.sprpqba recoveredValue165 = ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u00AC_;
                  boolean recoveredValue166 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u2026_;
                  ((com.spire.presentation.packages.sprpqba)(recoveredValue165)).spr_u203C_ = recoveredValue166;
                  com.spire.presentation.packages.sprpqba recoveredValue169 = new com.spire.presentation.packages.sprpqba((com.spire.presentation.packages.sprcnba)((com.spire.presentation.packages.sprcnba.spr_u203C_)));
                  ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u2023_ = recoveredValue169;
                  com.spire.presentation.packages.sprpqba recoveredValue170 = ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u2023_;
                  boolean recoveredValue171 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u2042_;
                  ((com.spire.presentation.packages.sprpqba)(recoveredValue170)).spr_u203C_ = recoveredValue171;
                  com.spire.presentation.packages.sprpqba recoveredValue174 = new com.spire.presentation.packages.sprpqba((com.spire.presentation.packages.sprcnba)((com.spire.presentation.packages.sprcnba.spr_u2020_)));
                  ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u201C_ = recoveredValue174;
                  com.spire.presentation.packages.sprpqba recoveredValue175 = ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u201C_;
                  boolean recoveredValue176 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u2031_;
                  ((com.spire.presentation.packages.sprpqba)(recoveredValue175)).spr_u203C_ = recoveredValue176;
                  com.spire.presentation.packages.sprpqba recoveredValue179 = new com.spire.presentation.packages.sprpqba((com.spire.presentation.packages.sprcnba)((com.spire.presentation.packages.sprcnba.spr_u2018_)));
                  ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u2019_ = recoveredValue179;
                  com.spire.presentation.packages.sprpqba recoveredValue180 = ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u2019_;
                  boolean recoveredValue181 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u201C_;
                  ((com.spire.presentation.packages.sprpqba)(recoveredValue180)).spr_u203C_ = recoveredValue181;
                  com.spire.presentation.packages.sprpqba recoveredValue184 = new com.spire.presentation.packages.sprpqba((com.spire.presentation.packages.sprcnba)((com.spire.presentation.packages.sprcnba.spr_u00B6_)));
                  ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u2018_ = recoveredValue184;
                  com.spire.presentation.packages.sprpqba recoveredValue185 = ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u2018_;
                  boolean recoveredValue186 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u2013_;
                  ((com.spire.presentation.packages.sprpqba)(recoveredValue185)).spr_u203C_ = recoveredValue186;
                  java.lang.String recoveredValue187 = "";
                  java.lang.String recoveredValue188 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_uFE3B_;
                  boolean recoveredValue189 = ((java.lang.String)(recoveredValue187)).equals((java.lang.Object)(recoveredValue188));
                  joinrecoveredValue190: {
            if ((recoveredValue189 ? 1 : 0) != 0) {
                     
                     break joinrecoveredValue190;
                  } else {
                     com.spire.presentation.packages.sprqlba recoveredValue193 = new com.spire.presentation.packages.sprqlba();
                     ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_uFE3B_ = recoveredValue193;
                     com.spire.presentation.packages.sprqlba recoveredValue194 = ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_uFE3B_;
                     java.lang.String recoveredValue195 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_uFE3B_;
                     ((com.spire.presentation.packages.sprqlba)(recoveredValue194)).spr_u2031_ = recoveredValue195;
                     
                     break joinrecoveredValue190;
                  }
                  }
                  java.lang.String recoveredValue197 = "";
                  java.lang.String recoveredValue198 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u222E_;
                  boolean recoveredValue199 = ((java.lang.String)(recoveredValue197)).equals((java.lang.Object)(recoveredValue198));
                  joinrecoveredValue200: {
            if ((recoveredValue199 ? 1 : 0) != 0) {
                     
                     break joinrecoveredValue200;
                  } else {
                     com.spire.presentation.packages.sprtpba recoveredValue203 = new com.spire.presentation.packages.sprtpba();
                     ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u203C_ = recoveredValue203;
                     com.spire.presentation.packages.sprtpba recoveredValue204 = ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u203C_;
                     java.lang.String recoveredValue205 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u222E_;
                     ((com.spire.presentation.packages.sprtpba)(recoveredValue204)).spr_u203C_ = recoveredValue205;
                     com.spire.presentation.packages.sprtpba recoveredValue206 = ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u203C_;
                     boolean recoveredValue207 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u224B_;
                     ((com.spire.presentation.packages.sprtpba)(recoveredValue206)).spr_u2031_ = recoveredValue207;
                     
                     break joinrecoveredValue200;
                  }
                  }
                  com.spire.presentation.charts.entity.ChartEffectFormat recoveredValue209 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u203B_;
                  joinrecoveredValue210: {
            if (recoveredValue209 == null) {
                     
                     break joinrecoveredValue210;
                  } else {
                     java.lang.String recoveredValue212 = "http://schemas.openxmlformats.org/drawingml/2006/chart";
                     java.lang.String recoveredValue213 = recoveredValue212;
                     com.spire.presentation.packages.sprhfr recoveredValue214 = ((com.spire.presentation.packages.sprfpz)(arg1)).spr_u252F__u253B_();
                     java.lang.String recoveredValue215 = ((com.spire.presentation.packages.sprhfr)(recoveredValue214)).spr_u233E__u253B_((java.lang.String)(recoveredValue213));
                     java.lang.String recoveredValue216 = recoveredValue215;
                     java.lang.String recoveredValue217 = "spPr";
                     com.spire.presentation.packages.sprqwq recoveredValue218 = ((com.spire.presentation.packages.sprfpz)(arg1)).createElement((java.lang.String)(recoveredValue216), (java.lang.String)(recoveredValue217), (java.lang.String)(recoveredValue213));
                     com.spire.presentation.packages.sprecz recoveredValue219 = (com.spire.presentation.packages.sprecz)((java.lang.Object)(recoveredValue218));
                     ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u2026_ = recoveredValue219;
                     com.spire.presentation.packages.sprecz recoveredValue220 = ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u2026_;
                     ((com.spire.presentation.packages.sprecz)(recoveredValue220)).spr_u2157__u253B_();
                     com.spire.presentation.charts.entity.ChartEffectFormat recoveredValue221 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u203B_;
                     com.spire.presentation.packages.sprecz recoveredValue222 = ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u2026_;
                     ((com.spire.presentation.charts.entity.ChartEffectFormat)(recoveredValue221)).spr_u2520__u3020_((com.spire.presentation.packages.sprhfr)(recoveredValue222));
                     com.spire.presentation.packages.sprecz recoveredValue223 = ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u2026_;
                     com.spire.presentation.packages.sprnxga recoveredValue224 = ((com.spire.presentation.packages.sprecz)(recoveredValue223)).spr_u25CF__u253A_();
                     int recoveredValue225 = ((com.spire.presentation.packages.sprnxga)(recoveredValue224)).spr_u2593__u00AC_();
                     if (recoveredValue225 != 0) {
                        
                        break joinrecoveredValue210;
                     } else {
                        ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u2026_ = null;
                        
                        break joinrecoveredValue210;
                     }
                  }
                  }
                  int recoveredValue228 = 1;
                  recoveredValue533 = (int)(recoveredValue228);
                  break joinrecoveredValue8;
               } else {
                  boolean recoveredValue230 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u201C_;
                  if ((recoveredValue230 ? 1 : 0) != 0) {
                     com.spire.presentation.packages.sprpqba recoveredValue233 = new com.spire.presentation.packages.sprpqba((com.spire.presentation.packages.sprcnba)((com.spire.presentation.packages.sprcnba.spr_u2026_)));
                     ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u2031_ = recoveredValue233;
                     com.spire.presentation.packages.sprpqba recoveredValue234 = ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u2031_;
                     boolean recoveredValue235 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u2021_;
                     ((com.spire.presentation.packages.sprpqba)(recoveredValue234)).spr_u203C_ = recoveredValue235;
                     com.spire.presentation.packages.sprpqba recoveredValue238 = new com.spire.presentation.packages.sprpqba((com.spire.presentation.packages.sprcnba)((com.spire.presentation.packages.sprcnba.spr_u00A9_)));
                     ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u00AC_ = recoveredValue238;
                     com.spire.presentation.packages.sprpqba recoveredValue239 = ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u00AC_;
                     boolean recoveredValue240 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u2026_;
                     ((com.spire.presentation.packages.sprpqba)(recoveredValue239)).spr_u203C_ = recoveredValue240;
                     com.spire.presentation.packages.sprpqba recoveredValue243 = new com.spire.presentation.packages.sprpqba((com.spire.presentation.packages.sprcnba)((com.spire.presentation.packages.sprcnba.spr_u203C_)));
                     ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u2023_ = recoveredValue243;
                     com.spire.presentation.packages.sprpqba recoveredValue244 = ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u2023_;
                     boolean recoveredValue245 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u2042_;
                     ((com.spire.presentation.packages.sprpqba)(recoveredValue244)).spr_u203C_ = recoveredValue245;
                     com.spire.presentation.packages.sprpqba recoveredValue248 = new com.spire.presentation.packages.sprpqba((com.spire.presentation.packages.sprcnba)((com.spire.presentation.packages.sprcnba.spr_u2020_)));
                     ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u201C_ = recoveredValue248;
                     com.spire.presentation.packages.sprpqba recoveredValue249 = ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u201C_;
                     boolean recoveredValue250 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u2031_;
                     ((com.spire.presentation.packages.sprpqba)(recoveredValue249)).spr_u203C_ = recoveredValue250;
                     com.spire.presentation.packages.sprpqba recoveredValue253 = new com.spire.presentation.packages.sprpqba((com.spire.presentation.packages.sprcnba)((com.spire.presentation.packages.sprcnba.spr_u2018_)));
                     ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u2019_ = recoveredValue253;
                     com.spire.presentation.packages.sprpqba recoveredValue254 = ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u2019_;
                     boolean recoveredValue255 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u201C_;
                     ((com.spire.presentation.packages.sprpqba)(recoveredValue254)).spr_u203C_ = recoveredValue255;
                     com.spire.presentation.packages.sprpqba recoveredValue258 = new com.spire.presentation.packages.sprpqba((com.spire.presentation.packages.sprcnba)((com.spire.presentation.packages.sprcnba.spr_u00B6_)));
                     ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u2018_ = recoveredValue258;
                     com.spire.presentation.packages.sprpqba recoveredValue259 = ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u2018_;
                     boolean recoveredValue260 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u2013_;
                     ((com.spire.presentation.packages.sprpqba)(recoveredValue259)).spr_u203C_ = recoveredValue260;
                     java.lang.String recoveredValue261 = "";
                     java.lang.String recoveredValue262 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_uFE3B_;
                     boolean recoveredValue263 = ((java.lang.String)(recoveredValue261)).equals((java.lang.Object)(recoveredValue262));
                     joinrecoveredValue264: {
               if ((recoveredValue263 ? 1 : 0) != 0) {
                        
                        break joinrecoveredValue264;
                     } else {
                        com.spire.presentation.packages.sprqlba recoveredValue267 = new com.spire.presentation.packages.sprqlba();
                        ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_uFE3B_ = recoveredValue267;
                        com.spire.presentation.packages.sprqlba recoveredValue268 = ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_uFE3B_;
                        java.lang.String recoveredValue269 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_uFE3B_;
                        ((com.spire.presentation.packages.sprqlba)(recoveredValue268)).spr_u2031_ = recoveredValue269;
                        
                        break joinrecoveredValue264;
                     }
                     }
                     java.lang.String recoveredValue271 = "";
                     java.lang.String recoveredValue272 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u222E_;
                     boolean recoveredValue273 = ((java.lang.String)(recoveredValue271)).equals((java.lang.Object)(recoveredValue272));
                     joinrecoveredValue274: {
               if ((recoveredValue273 ? 1 : 0) != 0) {
                        
                        break joinrecoveredValue274;
                     } else {
                        com.spire.presentation.packages.sprtpba recoveredValue277 = new com.spire.presentation.packages.sprtpba();
                        ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u203C_ = recoveredValue277;
                        com.spire.presentation.packages.sprtpba recoveredValue278 = ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u203C_;
                        java.lang.String recoveredValue279 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u222E_;
                        ((com.spire.presentation.packages.sprtpba)(recoveredValue278)).spr_u203C_ = recoveredValue279;
                        com.spire.presentation.packages.sprtpba recoveredValue280 = ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u203C_;
                        boolean recoveredValue281 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u224B_;
                        ((com.spire.presentation.packages.sprtpba)(recoveredValue280)).spr_u2031_ = recoveredValue281;
                        
                        break joinrecoveredValue274;
                     }
                     }
                     com.spire.presentation.charts.entity.ChartEffectFormat recoveredValue283 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u203B_;
                     joinrecoveredValue284: {
               if (recoveredValue283 == null) {
                        
                        break joinrecoveredValue284;
                     } else {
                        java.lang.String recoveredValue286 = "http://schemas.openxmlformats.org/drawingml/2006/chart";
                        java.lang.String recoveredValue287 = recoveredValue286;
                        com.spire.presentation.packages.sprhfr recoveredValue288 = ((com.spire.presentation.packages.sprfpz)(arg1)).spr_u252F__u253B_();
                        java.lang.String recoveredValue289 = ((com.spire.presentation.packages.sprhfr)(recoveredValue288)).spr_u233E__u253B_((java.lang.String)(recoveredValue287));
                        java.lang.String recoveredValue290 = recoveredValue289;
                        java.lang.String recoveredValue291 = "spPr";
                        com.spire.presentation.packages.sprqwq recoveredValue292 = ((com.spire.presentation.packages.sprfpz)(arg1)).createElement((java.lang.String)(recoveredValue290), (java.lang.String)(recoveredValue291), (java.lang.String)(recoveredValue287));
                        com.spire.presentation.packages.sprecz recoveredValue293 = (com.spire.presentation.packages.sprecz)((java.lang.Object)(recoveredValue292));
                        ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u2026_ = recoveredValue293;
                        com.spire.presentation.packages.sprecz recoveredValue294 = ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u2026_;
                        ((com.spire.presentation.packages.sprecz)(recoveredValue294)).spr_u2157__u253B_();
                        com.spire.presentation.charts.entity.ChartEffectFormat recoveredValue295 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u203B_;
                        com.spire.presentation.packages.sprecz recoveredValue296 = ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u2026_;
                        ((com.spire.presentation.charts.entity.ChartEffectFormat)(recoveredValue295)).spr_u2520__u3020_((com.spire.presentation.packages.sprhfr)(recoveredValue296));
                        com.spire.presentation.packages.sprecz recoveredValue297 = ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u2026_;
                        com.spire.presentation.packages.sprnxga recoveredValue298 = ((com.spire.presentation.packages.sprecz)(recoveredValue297)).spr_u25CF__u253A_();
                        int recoveredValue299 = ((com.spire.presentation.packages.sprnxga)(recoveredValue298)).spr_u2593__u00AC_();
                        if (recoveredValue299 != 0) {
                           
                           break joinrecoveredValue284;
                        } else {
                           ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u2026_ = null;
                           
                           break joinrecoveredValue284;
                        }
                     }
                     }
                     int recoveredValue302 = 1;
                     recoveredValue533 = (int)(recoveredValue302);
                     break joinrecoveredValue8;
                  } else {
                     boolean recoveredValue304 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u2013_;
                     if ((recoveredValue304 ? 1 : 0) != 0) {
                        com.spire.presentation.packages.sprpqba recoveredValue307 = new com.spire.presentation.packages.sprpqba((com.spire.presentation.packages.sprcnba)((com.spire.presentation.packages.sprcnba.spr_u2026_)));
                        ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u2031_ = recoveredValue307;
                        com.spire.presentation.packages.sprpqba recoveredValue308 = ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u2031_;
                        boolean recoveredValue309 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u2021_;
                        ((com.spire.presentation.packages.sprpqba)(recoveredValue308)).spr_u203C_ = recoveredValue309;
                        com.spire.presentation.packages.sprpqba recoveredValue312 = new com.spire.presentation.packages.sprpqba((com.spire.presentation.packages.sprcnba)((com.spire.presentation.packages.sprcnba.spr_u00A9_)));
                        ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u00AC_ = recoveredValue312;
                        com.spire.presentation.packages.sprpqba recoveredValue313 = ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u00AC_;
                        boolean recoveredValue314 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u2026_;
                        ((com.spire.presentation.packages.sprpqba)(recoveredValue313)).spr_u203C_ = recoveredValue314;
                        com.spire.presentation.packages.sprpqba recoveredValue317 = new com.spire.presentation.packages.sprpqba((com.spire.presentation.packages.sprcnba)((com.spire.presentation.packages.sprcnba.spr_u203C_)));
                        ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u2023_ = recoveredValue317;
                        com.spire.presentation.packages.sprpqba recoveredValue318 = ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u2023_;
                        boolean recoveredValue319 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u2042_;
                        ((com.spire.presentation.packages.sprpqba)(recoveredValue318)).spr_u203C_ = recoveredValue319;
                        com.spire.presentation.packages.sprpqba recoveredValue322 = new com.spire.presentation.packages.sprpqba((com.spire.presentation.packages.sprcnba)((com.spire.presentation.packages.sprcnba.spr_u2020_)));
                        ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u201C_ = recoveredValue322;
                        com.spire.presentation.packages.sprpqba recoveredValue323 = ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u201C_;
                        boolean recoveredValue324 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u2031_;
                        ((com.spire.presentation.packages.sprpqba)(recoveredValue323)).spr_u203C_ = recoveredValue324;
                        com.spire.presentation.packages.sprpqba recoveredValue327 = new com.spire.presentation.packages.sprpqba((com.spire.presentation.packages.sprcnba)((com.spire.presentation.packages.sprcnba.spr_u2018_)));
                        ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u2019_ = recoveredValue327;
                        com.spire.presentation.packages.sprpqba recoveredValue328 = ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u2019_;
                        boolean recoveredValue329 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u201C_;
                        ((com.spire.presentation.packages.sprpqba)(recoveredValue328)).spr_u203C_ = recoveredValue329;
                        com.spire.presentation.packages.sprpqba recoveredValue332 = new com.spire.presentation.packages.sprpqba((com.spire.presentation.packages.sprcnba)((com.spire.presentation.packages.sprcnba.spr_u00B6_)));
                        ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u2018_ = recoveredValue332;
                        com.spire.presentation.packages.sprpqba recoveredValue333 = ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u2018_;
                        boolean recoveredValue334 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u2013_;
                        ((com.spire.presentation.packages.sprpqba)(recoveredValue333)).spr_u203C_ = recoveredValue334;
                        java.lang.String recoveredValue335 = "";
                        java.lang.String recoveredValue336 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_uFE3B_;
                        boolean recoveredValue337 = ((java.lang.String)(recoveredValue335)).equals((java.lang.Object)(recoveredValue336));
                        joinrecoveredValue338: {
                  if ((recoveredValue337 ? 1 : 0) != 0) {
                           
                           break joinrecoveredValue338;
                        } else {
                           com.spire.presentation.packages.sprqlba recoveredValue341 = new com.spire.presentation.packages.sprqlba();
                           ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_uFE3B_ = recoveredValue341;
                           com.spire.presentation.packages.sprqlba recoveredValue342 = ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_uFE3B_;
                           java.lang.String recoveredValue343 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_uFE3B_;
                           ((com.spire.presentation.packages.sprqlba)(recoveredValue342)).spr_u2031_ = recoveredValue343;
                           
                           break joinrecoveredValue338;
                        }
                        }
                        java.lang.String recoveredValue345 = "";
                        java.lang.String recoveredValue346 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u222E_;
                        boolean recoveredValue347 = ((java.lang.String)(recoveredValue345)).equals((java.lang.Object)(recoveredValue346));
                        joinrecoveredValue348: {
                  if ((recoveredValue347 ? 1 : 0) != 0) {
                           
                           break joinrecoveredValue348;
                        } else {
                           com.spire.presentation.packages.sprtpba recoveredValue351 = new com.spire.presentation.packages.sprtpba();
                           ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u203C_ = recoveredValue351;
                           com.spire.presentation.packages.sprtpba recoveredValue352 = ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u203C_;
                           java.lang.String recoveredValue353 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u222E_;
                           ((com.spire.presentation.packages.sprtpba)(recoveredValue352)).spr_u203C_ = recoveredValue353;
                           com.spire.presentation.packages.sprtpba recoveredValue354 = ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u203C_;
                           boolean recoveredValue355 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u224B_;
                           ((com.spire.presentation.packages.sprtpba)(recoveredValue354)).spr_u2031_ = recoveredValue355;
                           
                           break joinrecoveredValue348;
                        }
                        }
                        com.spire.presentation.charts.entity.ChartEffectFormat recoveredValue357 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u203B_;
                        joinrecoveredValue358: {
                  if (recoveredValue357 == null) {
                           
                           break joinrecoveredValue358;
                        } else {
                           java.lang.String recoveredValue360 = "http://schemas.openxmlformats.org/drawingml/2006/chart";
                           java.lang.String recoveredValue361 = recoveredValue360;
                           com.spire.presentation.packages.sprhfr recoveredValue362 = ((com.spire.presentation.packages.sprfpz)(arg1)).spr_u252F__u253B_();
                           java.lang.String recoveredValue363 = ((com.spire.presentation.packages.sprhfr)(recoveredValue362)).spr_u233E__u253B_((java.lang.String)(recoveredValue361));
                           java.lang.String recoveredValue364 = recoveredValue363;
                           java.lang.String recoveredValue365 = "spPr";
                           com.spire.presentation.packages.sprqwq recoveredValue366 = ((com.spire.presentation.packages.sprfpz)(arg1)).createElement((java.lang.String)(recoveredValue364), (java.lang.String)(recoveredValue365), (java.lang.String)(recoveredValue361));
                           com.spire.presentation.packages.sprecz recoveredValue367 = (com.spire.presentation.packages.sprecz)((java.lang.Object)(recoveredValue366));
                           ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u2026_ = recoveredValue367;
                           com.spire.presentation.packages.sprecz recoveredValue368 = ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u2026_;
                           ((com.spire.presentation.packages.sprecz)(recoveredValue368)).spr_u2157__u253B_();
                           com.spire.presentation.charts.entity.ChartEffectFormat recoveredValue369 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u203B_;
                           com.spire.presentation.packages.sprecz recoveredValue370 = ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u2026_;
                           ((com.spire.presentation.charts.entity.ChartEffectFormat)(recoveredValue369)).spr_u2520__u3020_((com.spire.presentation.packages.sprhfr)(recoveredValue370));
                           com.spire.presentation.packages.sprecz recoveredValue371 = ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u2026_;
                           com.spire.presentation.packages.sprnxga recoveredValue372 = ((com.spire.presentation.packages.sprecz)(recoveredValue371)).spr_u25CF__u253A_();
                           int recoveredValue373 = ((com.spire.presentation.packages.sprnxga)(recoveredValue372)).spr_u2593__u00AC_();
                           if (recoveredValue373 != 0) {
                              
                              break joinrecoveredValue358;
                           } else {
                              ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u2026_ = null;
                              
                              break joinrecoveredValue358;
                           }
                        }
                        }
                        int recoveredValue376 = 1;
                        recoveredValue533 = (int)(recoveredValue376);
                        break joinrecoveredValue8;
                     } else {
                        boolean recoveredValue378 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u2026_;
                        if ((recoveredValue378 ? 1 : 0) != 0) {
                           com.spire.presentation.packages.sprpqba recoveredValue381 = new com.spire.presentation.packages.sprpqba((com.spire.presentation.packages.sprcnba)((com.spire.presentation.packages.sprcnba.spr_u2026_)));
                           ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u2031_ = recoveredValue381;
                           com.spire.presentation.packages.sprpqba recoveredValue382 = ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u2031_;
                           boolean recoveredValue383 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u2021_;
                           ((com.spire.presentation.packages.sprpqba)(recoveredValue382)).spr_u203C_ = recoveredValue383;
                           com.spire.presentation.packages.sprpqba recoveredValue386 = new com.spire.presentation.packages.sprpqba((com.spire.presentation.packages.sprcnba)((com.spire.presentation.packages.sprcnba.spr_u00A9_)));
                           ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u00AC_ = recoveredValue386;
                           com.spire.presentation.packages.sprpqba recoveredValue387 = ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u00AC_;
                           boolean recoveredValue388 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u2026_;
                           ((com.spire.presentation.packages.sprpqba)(recoveredValue387)).spr_u203C_ = recoveredValue388;
                           com.spire.presentation.packages.sprpqba recoveredValue391 = new com.spire.presentation.packages.sprpqba((com.spire.presentation.packages.sprcnba)((com.spire.presentation.packages.sprcnba.spr_u203C_)));
                           ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u2023_ = recoveredValue391;
                           com.spire.presentation.packages.sprpqba recoveredValue392 = ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u2023_;
                           boolean recoveredValue393 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u2042_;
                           ((com.spire.presentation.packages.sprpqba)(recoveredValue392)).spr_u203C_ = recoveredValue393;
                           com.spire.presentation.packages.sprpqba recoveredValue396 = new com.spire.presentation.packages.sprpqba((com.spire.presentation.packages.sprcnba)((com.spire.presentation.packages.sprcnba.spr_u2020_)));
                           ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u201C_ = recoveredValue396;
                           com.spire.presentation.packages.sprpqba recoveredValue397 = ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u201C_;
                           boolean recoveredValue398 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u2031_;
                           ((com.spire.presentation.packages.sprpqba)(recoveredValue397)).spr_u203C_ = recoveredValue398;
                           com.spire.presentation.packages.sprpqba recoveredValue401 = new com.spire.presentation.packages.sprpqba((com.spire.presentation.packages.sprcnba)((com.spire.presentation.packages.sprcnba.spr_u2018_)));
                           ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u2019_ = recoveredValue401;
                           com.spire.presentation.packages.sprpqba recoveredValue402 = ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u2019_;
                           boolean recoveredValue403 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u201C_;
                           ((com.spire.presentation.packages.sprpqba)(recoveredValue402)).spr_u203C_ = recoveredValue403;
                           com.spire.presentation.packages.sprpqba recoveredValue406 = new com.spire.presentation.packages.sprpqba((com.spire.presentation.packages.sprcnba)((com.spire.presentation.packages.sprcnba.spr_u00B6_)));
                           ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u2018_ = recoveredValue406;
                           com.spire.presentation.packages.sprpqba recoveredValue407 = ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u2018_;
                           boolean recoveredValue408 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u2013_;
                           ((com.spire.presentation.packages.sprpqba)(recoveredValue407)).spr_u203C_ = recoveredValue408;
                           java.lang.String recoveredValue409 = "";
                           java.lang.String recoveredValue410 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_uFE3B_;
                           boolean recoveredValue411 = ((java.lang.String)(recoveredValue409)).equals((java.lang.Object)(recoveredValue410));
                           joinrecoveredValue412: {
                     if ((recoveredValue411 ? 1 : 0) != 0) {
                              
                              break joinrecoveredValue412;
                           } else {
                              com.spire.presentation.packages.sprqlba recoveredValue415 = new com.spire.presentation.packages.sprqlba();
                              ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_uFE3B_ = recoveredValue415;
                              com.spire.presentation.packages.sprqlba recoveredValue416 = ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_uFE3B_;
                              java.lang.String recoveredValue417 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_uFE3B_;
                              ((com.spire.presentation.packages.sprqlba)(recoveredValue416)).spr_u2031_ = recoveredValue417;
                              
                              break joinrecoveredValue412;
                           }
                           }
                           java.lang.String recoveredValue419 = "";
                           java.lang.String recoveredValue420 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u222E_;
                           boolean recoveredValue421 = ((java.lang.String)(recoveredValue419)).equals((java.lang.Object)(recoveredValue420));
                           joinrecoveredValue422: {
                     if ((recoveredValue421 ? 1 : 0) != 0) {
                              
                              break joinrecoveredValue422;
                           } else {
                              com.spire.presentation.packages.sprtpba recoveredValue425 = new com.spire.presentation.packages.sprtpba();
                              ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u203C_ = recoveredValue425;
                              com.spire.presentation.packages.sprtpba recoveredValue426 = ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u203C_;
                              java.lang.String recoveredValue427 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u222E_;
                              ((com.spire.presentation.packages.sprtpba)(recoveredValue426)).spr_u203C_ = recoveredValue427;
                              com.spire.presentation.packages.sprtpba recoveredValue428 = ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u203C_;
                              boolean recoveredValue429 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u224B_;
                              ((com.spire.presentation.packages.sprtpba)(recoveredValue428)).spr_u2031_ = recoveredValue429;
                              
                              break joinrecoveredValue422;
                           }
                           }
                           com.spire.presentation.charts.entity.ChartEffectFormat recoveredValue431 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u203B_;
                           joinrecoveredValue432: {
                     if (recoveredValue431 == null) {
                              
                              break joinrecoveredValue432;
                           } else {
                              java.lang.String recoveredValue434 = "http://schemas.openxmlformats.org/drawingml/2006/chart";
                              java.lang.String recoveredValue435 = recoveredValue434;
                              com.spire.presentation.packages.sprhfr recoveredValue436 = ((com.spire.presentation.packages.sprfpz)(arg1)).spr_u252F__u253B_();
                              java.lang.String recoveredValue437 = ((com.spire.presentation.packages.sprhfr)(recoveredValue436)).spr_u233E__u253B_((java.lang.String)(recoveredValue435));
                              java.lang.String recoveredValue438 = recoveredValue437;
                              java.lang.String recoveredValue439 = "spPr";
                              com.spire.presentation.packages.sprqwq recoveredValue440 = ((com.spire.presentation.packages.sprfpz)(arg1)).createElement((java.lang.String)(recoveredValue438), (java.lang.String)(recoveredValue439), (java.lang.String)(recoveredValue435));
                              com.spire.presentation.packages.sprecz recoveredValue441 = (com.spire.presentation.packages.sprecz)((java.lang.Object)(recoveredValue440));
                              ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u2026_ = recoveredValue441;
                              com.spire.presentation.packages.sprecz recoveredValue442 = ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u2026_;
                              ((com.spire.presentation.packages.sprecz)(recoveredValue442)).spr_u2157__u253B_();
                              com.spire.presentation.charts.entity.ChartEffectFormat recoveredValue443 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u203B_;
                              com.spire.presentation.packages.sprecz recoveredValue444 = ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u2026_;
                              ((com.spire.presentation.charts.entity.ChartEffectFormat)(recoveredValue443)).spr_u2520__u3020_((com.spire.presentation.packages.sprhfr)(recoveredValue444));
                              com.spire.presentation.packages.sprecz recoveredValue445 = ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u2026_;
                              com.spire.presentation.packages.sprnxga recoveredValue446 = ((com.spire.presentation.packages.sprecz)(recoveredValue445)).spr_u25CF__u253A_();
                              int recoveredValue447 = ((com.spire.presentation.packages.sprnxga)(recoveredValue446)).spr_u2593__u00AC_();
                              if (recoveredValue447 != 0) {
                                 
                                 break joinrecoveredValue432;
                              } else {
                                 ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u2026_ = null;
                                 
                                 break joinrecoveredValue432;
                              }
                           }
                           }
                           int recoveredValue450 = 1;
                           recoveredValue533 = (int)(recoveredValue450);
                           break joinrecoveredValue8;
                        } else {
                           com.spire.presentation.packages.sprfwba recoveredValue452 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u00B6_;
                           if (recoveredValue452 == null) {
                              recoveredValue533 = (int)(recoveredValue3);
                              break joinrecoveredValue8;
                           } else {
                              com.spire.presentation.packages.sprfwba recoveredValue454 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u00B6_;
                              com.spire.presentation.packages.sprxbca recoveredValue455 = ((com.spire.presentation.packages.sprfwba)(recoveredValue454)).spr_u2031_;
                              java.lang.String recoveredValue456 = ((com.spire.presentation.packages.sprxbca)(recoveredValue455)).getText();
                              java.lang.String recoveredValue457 = "";
                              boolean recoveredValue458 = ((java.lang.String)(recoveredValue456)).equals((java.lang.Object)(recoveredValue457));
                              if ((recoveredValue458 ? 1 : 0) != 0) {
                                 recoveredValue533 = (int)(recoveredValue3);
                                 break joinrecoveredValue8;
                              } else {
                                 com.spire.presentation.packages.sprpqba recoveredValue462 = new com.spire.presentation.packages.sprpqba((com.spire.presentation.packages.sprcnba)((com.spire.presentation.packages.sprcnba.spr_u2026_)));
                                 ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u2031_ = recoveredValue462;
                                 com.spire.presentation.packages.sprpqba recoveredValue463 = ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u2031_;
                                 boolean recoveredValue464 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u2021_;
                                 ((com.spire.presentation.packages.sprpqba)(recoveredValue463)).spr_u203C_ = recoveredValue464;
                                 com.spire.presentation.packages.sprpqba recoveredValue467 = new com.spire.presentation.packages.sprpqba((com.spire.presentation.packages.sprcnba)((com.spire.presentation.packages.sprcnba.spr_u00A9_)));
                                 ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u00AC_ = recoveredValue467;
                                 com.spire.presentation.packages.sprpqba recoveredValue468 = ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u00AC_;
                                 boolean recoveredValue469 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u2026_;
                                 ((com.spire.presentation.packages.sprpqba)(recoveredValue468)).spr_u203C_ = recoveredValue469;
                                 com.spire.presentation.packages.sprpqba recoveredValue472 = new com.spire.presentation.packages.sprpqba((com.spire.presentation.packages.sprcnba)((com.spire.presentation.packages.sprcnba.spr_u203C_)));
                                 ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u2023_ = recoveredValue472;
                                 com.spire.presentation.packages.sprpqba recoveredValue473 = ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u2023_;
                                 boolean recoveredValue474 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u2042_;
                                 ((com.spire.presentation.packages.sprpqba)(recoveredValue473)).spr_u203C_ = recoveredValue474;
                                 com.spire.presentation.packages.sprpqba recoveredValue477 = new com.spire.presentation.packages.sprpqba((com.spire.presentation.packages.sprcnba)((com.spire.presentation.packages.sprcnba.spr_u2020_)));
                                 ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u201C_ = recoveredValue477;
                                 com.spire.presentation.packages.sprpqba recoveredValue478 = ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u201C_;
                                 boolean recoveredValue479 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u2031_;
                                 ((com.spire.presentation.packages.sprpqba)(recoveredValue478)).spr_u203C_ = recoveredValue479;
                                 com.spire.presentation.packages.sprpqba recoveredValue482 = new com.spire.presentation.packages.sprpqba((com.spire.presentation.packages.sprcnba)((com.spire.presentation.packages.sprcnba.spr_u2018_)));
                                 ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u2019_ = recoveredValue482;
                                 com.spire.presentation.packages.sprpqba recoveredValue483 = ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u2019_;
                                 boolean recoveredValue484 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u201C_;
                                 ((com.spire.presentation.packages.sprpqba)(recoveredValue483)).spr_u203C_ = recoveredValue484;
                                 com.spire.presentation.packages.sprpqba recoveredValue487 = new com.spire.presentation.packages.sprpqba((com.spire.presentation.packages.sprcnba)((com.spire.presentation.packages.sprcnba.spr_u00B6_)));
                                 ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u2018_ = recoveredValue487;
                                 com.spire.presentation.packages.sprpqba recoveredValue488 = ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u2018_;
                                 boolean recoveredValue489 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u2013_;
                                 ((com.spire.presentation.packages.sprpqba)(recoveredValue488)).spr_u203C_ = recoveredValue489;
                                 java.lang.String recoveredValue490 = "";
                                 java.lang.String recoveredValue491 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_uFE3B_;
                                 boolean recoveredValue492 = ((java.lang.String)(recoveredValue490)).equals((java.lang.Object)(recoveredValue491));
                                 joinrecoveredValue493: {
                           if ((recoveredValue492 ? 1 : 0) != 0) {
                                    
                                    break joinrecoveredValue493;
                                 } else {
                                    com.spire.presentation.packages.sprqlba recoveredValue496 = new com.spire.presentation.packages.sprqlba();
                                    ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_uFE3B_ = recoveredValue496;
                                    com.spire.presentation.packages.sprqlba recoveredValue497 = ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_uFE3B_;
                                    java.lang.String recoveredValue498 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_uFE3B_;
                                    ((com.spire.presentation.packages.sprqlba)(recoveredValue497)).spr_u2031_ = recoveredValue498;
                                    
                                    break joinrecoveredValue493;
                                 }
                                 }
                                 java.lang.String recoveredValue500 = "";
                                 java.lang.String recoveredValue501 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u222E_;
                                 boolean recoveredValue502 = ((java.lang.String)(recoveredValue500)).equals((java.lang.Object)(recoveredValue501));
                                 joinrecoveredValue503: {
                           if ((recoveredValue502 ? 1 : 0) != 0) {
                                    
                                    break joinrecoveredValue503;
                                 } else {
                                    com.spire.presentation.packages.sprtpba recoveredValue506 = new com.spire.presentation.packages.sprtpba();
                                    ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u203C_ = recoveredValue506;
                                    com.spire.presentation.packages.sprtpba recoveredValue507 = ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u203C_;
                                    java.lang.String recoveredValue508 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u222E_;
                                    ((com.spire.presentation.packages.sprtpba)(recoveredValue507)).spr_u203C_ = recoveredValue508;
                                    com.spire.presentation.packages.sprtpba recoveredValue509 = ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u203C_;
                                    boolean recoveredValue510 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u224B_;
                                    ((com.spire.presentation.packages.sprtpba)(recoveredValue509)).spr_u2031_ = recoveredValue510;
                                    
                                    break joinrecoveredValue503;
                                 }
                                 }
                                 com.spire.presentation.charts.entity.ChartEffectFormat recoveredValue512 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u203B_;
                                 joinrecoveredValue513: {
                           if (recoveredValue512 == null) {
                                    
                                    break joinrecoveredValue513;
                                 } else {
                                    java.lang.String recoveredValue515 = "http://schemas.openxmlformats.org/drawingml/2006/chart";
                                    java.lang.String recoveredValue516 = recoveredValue515;
                                    com.spire.presentation.packages.sprhfr recoveredValue517 = ((com.spire.presentation.packages.sprfpz)(arg1)).spr_u252F__u253B_();
                                    java.lang.String recoveredValue518 = ((com.spire.presentation.packages.sprhfr)(recoveredValue517)).spr_u233E__u253B_((java.lang.String)(recoveredValue516));
                                    java.lang.String recoveredValue519 = recoveredValue518;
                                    java.lang.String recoveredValue520 = "spPr";
                                    com.spire.presentation.packages.sprqwq recoveredValue521 = ((com.spire.presentation.packages.sprfpz)(arg1)).createElement((java.lang.String)(recoveredValue519), (java.lang.String)(recoveredValue520), (java.lang.String)(recoveredValue516));
                                    com.spire.presentation.packages.sprecz recoveredValue522 = (com.spire.presentation.packages.sprecz)((java.lang.Object)(recoveredValue521));
                                    ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u2026_ = recoveredValue522;
                                    com.spire.presentation.packages.sprecz recoveredValue523 = ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u2026_;
                                    ((com.spire.presentation.packages.sprecz)(recoveredValue523)).spr_u2157__u253B_();
                                    com.spire.presentation.charts.entity.ChartEffectFormat recoveredValue524 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u203B_;
                                    com.spire.presentation.packages.sprecz recoveredValue525 = ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u2026_;
                                    ((com.spire.presentation.charts.entity.ChartEffectFormat)(recoveredValue524)).spr_u2520__u3020_((com.spire.presentation.packages.sprhfr)(recoveredValue525));
                                    com.spire.presentation.packages.sprecz recoveredValue526 = ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u2026_;
                                    com.spire.presentation.packages.sprnxga recoveredValue527 = ((com.spire.presentation.packages.sprecz)(recoveredValue526)).spr_u25CF__u253A_();
                                    int recoveredValue528 = ((com.spire.presentation.packages.sprnxga)(recoveredValue527)).spr_u2593__u00AC_();
                                    if (recoveredValue528 != 0) {
                                       
                                       break joinrecoveredValue513;
                                    } else {
                                       ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u2026_ = null;
                                       
                                       break joinrecoveredValue513;
                                    }
                                 }
                                 }
                                 int recoveredValue531 = 1;
                                 recoveredValue533 = (int)(recoveredValue531);
                                 break joinrecoveredValue8;
                              }
                           }
                        }
                     }
                  }
               }
            }
         }
         }
         recoveredValue541 = (int)(recoveredValue533);
         break joinrecoveredValue6;
      } else {
         com.spire.presentation.packages.sprjyba recoveredValue536 = new com.spire.presentation.packages.sprjyba();
         ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u00AE_ = recoveredValue536;
         com.spire.presentation.packages.sprjyba recoveredValue537 = ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u00AE_;
         com.spire.presentation.TriState recoveredValue538 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u2046_;
         ((com.spire.presentation.packages.sprjyba)(recoveredValue537)).spr_u201D_ = recoveredValue538;
         int recoveredValue539 = 1;
         recoveredValue541 = (int)(recoveredValue539);
         break joinrecoveredValue6;
      }
      }
      com.spire.presentation.charts.ChartDataLabelPosition recoveredValue542 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u201D_;
      com.spire.presentation.charts.ChartDataLabelPosition recoveredValue543 = com.spire.presentation.charts.ChartDataLabelPosition.getChartDataLabelPositionFromValue((long)(-1L));
      int recoveredValue552;
      joinrecoveredValue544: {
if (((java.lang.Object)(recoveredValue542)) == ((java.lang.Object)(recoveredValue543))) {
         recoveredValue552 = (int)(recoveredValue541);
         break joinrecoveredValue544;
      } else {
         com.spire.presentation.packages.sprzbca recoveredValue547 = new com.spire.presentation.packages.sprzbca();
         ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u2021_ = recoveredValue547;
         com.spire.presentation.packages.sprzbca recoveredValue548 = ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u2021_;
         com.spire.presentation.charts.ChartDataLabelPosition recoveredValue549 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u201D_;
         ((com.spire.presentation.packages.sprzbca)(recoveredValue548)).spr_u203C_ = recoveredValue549;
         int recoveredValue550 = 1;
         recoveredValue552 = (int)(recoveredValue550);
         break joinrecoveredValue544;
      }
      }
      com.spire.presentation.packages.sprphja recoveredValue553 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u2022_;
      float recoveredValue554 = ((com.spire.presentation.packages.sprphja)(recoveredValue553)).spr_u222B__u00AC_();
      int recoveredValue555 = (recoveredValue554 < 0.0F ? -1 : recoveredValue554 == 0.0F ? 0 : 1);
      joinrecoveredValue556: {
if (recoveredValue555 > 0) {
         com.spire.presentation.packages.sprphja recoveredValue557 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u2022_;
         float recoveredValue558 = ((com.spire.presentation.packages.sprphja)(recoveredValue557)).spr_u222B__u00AC_();
         int recoveredValue559 = (recoveredValue558 > 1.0F ? 1 : recoveredValue558 == 1.0F ? 0 : -1);
         if (recoveredValue559 <= 0) {
            com.spire.presentation.packages.sprphja recoveredValue560 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u2022_;
            float recoveredValue561 = ((com.spire.presentation.packages.sprphja)(recoveredValue560)).spr_u222B__u00AC_();
            ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u201D_ = recoveredValue561;
            
            break joinrecoveredValue556;
         } else {
            ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u201D_ = 1.0F;
            
            break joinrecoveredValue556;
         }
      } else {
         ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u201D_ = 0.0F;
         
         break joinrecoveredValue556;
      }
      }
      com.spire.presentation.packages.sprphja recoveredValue565 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u2022_;
      float recoveredValue566 = ((com.spire.presentation.packages.sprphja)(recoveredValue565)).spr_u2525__uFEFF__u2014_();
      int recoveredValue567 = (recoveredValue566 < 0.0F ? -1 : recoveredValue566 == 0.0F ? 0 : 1);
      joinrecoveredValue568: {
if (recoveredValue567 > 0) {
         com.spire.presentation.packages.sprphja recoveredValue569 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u2022_;
         float recoveredValue570 = ((com.spire.presentation.packages.sprphja)(recoveredValue569)).spr_u2525__uFEFF__u2014_();
         int recoveredValue571 = (recoveredValue570 > 1.0F ? 1 : recoveredValue570 == 1.0F ? 0 : -1);
         if (recoveredValue571 <= 0) {
            com.spire.presentation.packages.sprphja recoveredValue572 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u2022_;
            float recoveredValue573 = ((com.spire.presentation.packages.sprphja)(recoveredValue572)).spr_u2525__uFEFF__u2014_();
            ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u2022_ = recoveredValue573;
            
            break joinrecoveredValue568;
         } else {
            ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u2022_ = 1.0F;
            
            break joinrecoveredValue568;
         }
      } else {
         ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u2022_ = 0.0F;
         
         break joinrecoveredValue568;
      }
      }
      float recoveredValue577 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_uFEFF__u2014_;
      boolean recoveredValue578 = java.lang.Float.isNaN((float)(recoveredValue577));
      int recoveredValue759;
      joinrecoveredValue579: {
if ((recoveredValue578 ? 1 : 0) == 0) {
         com.spire.presentation.packages.sprqeca recoveredValue581 = new com.spire.presentation.packages.sprqeca();
         ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u00A7_ = recoveredValue581;
         com.spire.presentation.packages.sprqeca recoveredValue582 = ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u00A7_;
         com.spire.presentation.packages.sprptba recoveredValue584 = new com.spire.presentation.packages.sprptba();
         ((com.spire.presentation.packages.sprqeca)(recoveredValue582)).spr_u201D_ = recoveredValue584;
         float recoveredValue585 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_uFEFF__u2014_;
         boolean recoveredValue586 = java.lang.Float.isNaN((float)(recoveredValue585));
         joinrecoveredValue587: {
   if ((recoveredValue586 ? 1 : 0) != 0) {
            
            break joinrecoveredValue587;
         } else {
            com.spire.presentation.packages.sprqeca recoveredValue589 = ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u00A7_;
            com.spire.presentation.packages.sprptba recoveredValue590 = ((com.spire.presentation.packages.sprqeca)(recoveredValue589)).spr_u201D_;
            com.spire.presentation.packages.sprzhca recoveredValue591 = ((com.spire.presentation.packages.sprptba)(recoveredValue590)).spr_u2018_;
            float recoveredValue592 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_uFEFF__u2014_;
            ((com.spire.presentation.packages.sprzhca)(recoveredValue591)).spr_u203C_ = recoveredValue592;
            
            break joinrecoveredValue587;
         }
         }
         float recoveredValue594 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_uFE34_;
         boolean recoveredValue595 = java.lang.Float.isNaN((float)(recoveredValue594));
         joinrecoveredValue596: {
   if ((recoveredValue595 ? 1 : 0) != 0) {
            
            break joinrecoveredValue596;
         } else {
            com.spire.presentation.packages.sprqeca recoveredValue598 = ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u00A7_;
            com.spire.presentation.packages.sprptba recoveredValue599 = ((com.spire.presentation.packages.sprqeca)(recoveredValue598)).spr_u201D_;
            com.spire.presentation.packages.sprzhca recoveredValue600 = ((com.spire.presentation.packages.sprptba)(recoveredValue599)).spr_u00A9_;
            float recoveredValue601 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_uFE34_;
            ((com.spire.presentation.packages.sprzhca)(recoveredValue600)).spr_u203C_ = recoveredValue601;
            
            break joinrecoveredValue596;
         }
         }
         float recoveredValue603 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u00AE_;
         boolean recoveredValue604 = java.lang.Float.isNaN((float)(recoveredValue603));
         joinrecoveredValue605: {
   if ((recoveredValue604 ? 1 : 0) != 0) {
            
            break joinrecoveredValue605;
         } else {
            com.spire.presentation.packages.sprqeca recoveredValue607 = ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u00A7_;
            com.spire.presentation.packages.sprptba recoveredValue608 = ((com.spire.presentation.packages.sprqeca)(recoveredValue607)).spr_u201D_;
            com.spire.presentation.packages.sprzhca recoveredValue609 = ((com.spire.presentation.packages.sprptba)(recoveredValue608)).spr_u2019_;
            float recoveredValue610 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u00AE_;
            ((com.spire.presentation.packages.sprzhca)(recoveredValue609)).spr_u203C_ = recoveredValue610;
            
            break joinrecoveredValue605;
         }
         }
         float recoveredValue612 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_uFE3C_;
         boolean recoveredValue613 = java.lang.Float.isNaN((float)(recoveredValue612));
         joinrecoveredValue614: {
   if ((recoveredValue613 ? 1 : 0) != 0) {
            
            break joinrecoveredValue614;
         } else {
            com.spire.presentation.packages.sprqeca recoveredValue616 = ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u00A7_;
            com.spire.presentation.packages.sprptba recoveredValue617 = ((com.spire.presentation.packages.sprqeca)(recoveredValue616)).spr_u201D_;
            com.spire.presentation.packages.sprzhca recoveredValue618 = ((com.spire.presentation.packages.sprptba)(recoveredValue617)).spr_u201C_;
            float recoveredValue619 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_uFE3C_;
            ((com.spire.presentation.packages.sprzhca)(recoveredValue618)).spr_u203C_ = recoveredValue619;
            
            break joinrecoveredValue614;
         }
         }
         int recoveredValue621 = 1;
         recoveredValue759 = (int)(recoveredValue621);
         break joinrecoveredValue579;
      } else {
         float recoveredValue623 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_uFE34_;
         boolean recoveredValue624 = java.lang.Float.isNaN((float)(recoveredValue623));
         if ((recoveredValue624 ? 1 : 0) == 0) {
            com.spire.presentation.packages.sprqeca recoveredValue626 = new com.spire.presentation.packages.sprqeca();
            ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u00A7_ = recoveredValue626;
            com.spire.presentation.packages.sprqeca recoveredValue627 = ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u00A7_;
            com.spire.presentation.packages.sprptba recoveredValue629 = new com.spire.presentation.packages.sprptba();
            ((com.spire.presentation.packages.sprqeca)(recoveredValue627)).spr_u201D_ = recoveredValue629;
            float recoveredValue630 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_uFEFF__u2014_;
            boolean recoveredValue631 = java.lang.Float.isNaN((float)(recoveredValue630));
            joinrecoveredValue632: {
      if ((recoveredValue631 ? 1 : 0) != 0) {
               
               break joinrecoveredValue632;
            } else {
               com.spire.presentation.packages.sprqeca recoveredValue634 = ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u00A7_;
               com.spire.presentation.packages.sprptba recoveredValue635 = ((com.spire.presentation.packages.sprqeca)(recoveredValue634)).spr_u201D_;
               com.spire.presentation.packages.sprzhca recoveredValue636 = ((com.spire.presentation.packages.sprptba)(recoveredValue635)).spr_u2018_;
               float recoveredValue637 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_uFEFF__u2014_;
               ((com.spire.presentation.packages.sprzhca)(recoveredValue636)).spr_u203C_ = recoveredValue637;
               
               break joinrecoveredValue632;
            }
            }
            float recoveredValue639 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_uFE34_;
            boolean recoveredValue640 = java.lang.Float.isNaN((float)(recoveredValue639));
            joinrecoveredValue641: {
      if ((recoveredValue640 ? 1 : 0) != 0) {
               
               break joinrecoveredValue641;
            } else {
               com.spire.presentation.packages.sprqeca recoveredValue643 = ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u00A7_;
               com.spire.presentation.packages.sprptba recoveredValue644 = ((com.spire.presentation.packages.sprqeca)(recoveredValue643)).spr_u201D_;
               com.spire.presentation.packages.sprzhca recoveredValue645 = ((com.spire.presentation.packages.sprptba)(recoveredValue644)).spr_u00A9_;
               float recoveredValue646 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_uFE34_;
               ((com.spire.presentation.packages.sprzhca)(recoveredValue645)).spr_u203C_ = recoveredValue646;
               
               break joinrecoveredValue641;
            }
            }
            float recoveredValue648 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u00AE_;
            boolean recoveredValue649 = java.lang.Float.isNaN((float)(recoveredValue648));
            joinrecoveredValue650: {
      if ((recoveredValue649 ? 1 : 0) != 0) {
               
               break joinrecoveredValue650;
            } else {
               com.spire.presentation.packages.sprqeca recoveredValue652 = ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u00A7_;
               com.spire.presentation.packages.sprptba recoveredValue653 = ((com.spire.presentation.packages.sprqeca)(recoveredValue652)).spr_u201D_;
               com.spire.presentation.packages.sprzhca recoveredValue654 = ((com.spire.presentation.packages.sprptba)(recoveredValue653)).spr_u2019_;
               float recoveredValue655 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u00AE_;
               ((com.spire.presentation.packages.sprzhca)(recoveredValue654)).spr_u203C_ = recoveredValue655;
               
               break joinrecoveredValue650;
            }
            }
            float recoveredValue657 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_uFE3C_;
            boolean recoveredValue658 = java.lang.Float.isNaN((float)(recoveredValue657));
            joinrecoveredValue659: {
      if ((recoveredValue658 ? 1 : 0) != 0) {
               
               break joinrecoveredValue659;
            } else {
               com.spire.presentation.packages.sprqeca recoveredValue661 = ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u00A7_;
               com.spire.presentation.packages.sprptba recoveredValue662 = ((com.spire.presentation.packages.sprqeca)(recoveredValue661)).spr_u201D_;
               com.spire.presentation.packages.sprzhca recoveredValue663 = ((com.spire.presentation.packages.sprptba)(recoveredValue662)).spr_u201C_;
               float recoveredValue664 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_uFE3C_;
               ((com.spire.presentation.packages.sprzhca)(recoveredValue663)).spr_u203C_ = recoveredValue664;
               
               break joinrecoveredValue659;
            }
            }
            int recoveredValue666 = 1;
            recoveredValue759 = (int)(recoveredValue666);
            break joinrecoveredValue579;
         } else {
            float recoveredValue668 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u00AE_;
            boolean recoveredValue669 = java.lang.Float.isNaN((float)(recoveredValue668));
            if ((recoveredValue669 ? 1 : 0) == 0) {
               com.spire.presentation.packages.sprqeca recoveredValue671 = new com.spire.presentation.packages.sprqeca();
               ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u00A7_ = recoveredValue671;
               com.spire.presentation.packages.sprqeca recoveredValue672 = ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u00A7_;
               com.spire.presentation.packages.sprptba recoveredValue674 = new com.spire.presentation.packages.sprptba();
               ((com.spire.presentation.packages.sprqeca)(recoveredValue672)).spr_u201D_ = recoveredValue674;
               float recoveredValue675 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_uFEFF__u2014_;
               boolean recoveredValue676 = java.lang.Float.isNaN((float)(recoveredValue675));
               joinrecoveredValue677: {
         if ((recoveredValue676 ? 1 : 0) != 0) {
                  
                  break joinrecoveredValue677;
               } else {
                  com.spire.presentation.packages.sprqeca recoveredValue679 = ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u00A7_;
                  com.spire.presentation.packages.sprptba recoveredValue680 = ((com.spire.presentation.packages.sprqeca)(recoveredValue679)).spr_u201D_;
                  com.spire.presentation.packages.sprzhca recoveredValue681 = ((com.spire.presentation.packages.sprptba)(recoveredValue680)).spr_u2018_;
                  float recoveredValue682 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_uFEFF__u2014_;
                  ((com.spire.presentation.packages.sprzhca)(recoveredValue681)).spr_u203C_ = recoveredValue682;
                  
                  break joinrecoveredValue677;
               }
               }
               float recoveredValue684 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_uFE34_;
               boolean recoveredValue685 = java.lang.Float.isNaN((float)(recoveredValue684));
               joinrecoveredValue686: {
         if ((recoveredValue685 ? 1 : 0) != 0) {
                  
                  break joinrecoveredValue686;
               } else {
                  com.spire.presentation.packages.sprqeca recoveredValue688 = ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u00A7_;
                  com.spire.presentation.packages.sprptba recoveredValue689 = ((com.spire.presentation.packages.sprqeca)(recoveredValue688)).spr_u201D_;
                  com.spire.presentation.packages.sprzhca recoveredValue690 = ((com.spire.presentation.packages.sprptba)(recoveredValue689)).spr_u00A9_;
                  float recoveredValue691 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_uFE34_;
                  ((com.spire.presentation.packages.sprzhca)(recoveredValue690)).spr_u203C_ = recoveredValue691;
                  
                  break joinrecoveredValue686;
               }
               }
               float recoveredValue693 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u00AE_;
               boolean recoveredValue694 = java.lang.Float.isNaN((float)(recoveredValue693));
               joinrecoveredValue695: {
         if ((recoveredValue694 ? 1 : 0) != 0) {
                  
                  break joinrecoveredValue695;
               } else {
                  com.spire.presentation.packages.sprqeca recoveredValue697 = ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u00A7_;
                  com.spire.presentation.packages.sprptba recoveredValue698 = ((com.spire.presentation.packages.sprqeca)(recoveredValue697)).spr_u201D_;
                  com.spire.presentation.packages.sprzhca recoveredValue699 = ((com.spire.presentation.packages.sprptba)(recoveredValue698)).spr_u2019_;
                  float recoveredValue700 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u00AE_;
                  ((com.spire.presentation.packages.sprzhca)(recoveredValue699)).spr_u203C_ = recoveredValue700;
                  
                  break joinrecoveredValue695;
               }
               }
               float recoveredValue702 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_uFE3C_;
               boolean recoveredValue703 = java.lang.Float.isNaN((float)(recoveredValue702));
               joinrecoveredValue704: {
         if ((recoveredValue703 ? 1 : 0) != 0) {
                  
                  break joinrecoveredValue704;
               } else {
                  com.spire.presentation.packages.sprqeca recoveredValue706 = ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u00A7_;
                  com.spire.presentation.packages.sprptba recoveredValue707 = ((com.spire.presentation.packages.sprqeca)(recoveredValue706)).spr_u201D_;
                  com.spire.presentation.packages.sprzhca recoveredValue708 = ((com.spire.presentation.packages.sprptba)(recoveredValue707)).spr_u201C_;
                  float recoveredValue709 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_uFE3C_;
                  ((com.spire.presentation.packages.sprzhca)(recoveredValue708)).spr_u203C_ = recoveredValue709;
                  
                  break joinrecoveredValue704;
               }
               }
               int recoveredValue711 = 1;
               recoveredValue759 = (int)(recoveredValue711);
               break joinrecoveredValue579;
            } else {
               float recoveredValue713 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_uFE3C_;
               boolean recoveredValue714 = java.lang.Float.isNaN((float)(recoveredValue713));
               if ((recoveredValue714 ? 1 : 0) != 0) {
                  recoveredValue759 = (int)(recoveredValue552);
                  break joinrecoveredValue579;
               } else {
                  com.spire.presentation.packages.sprqeca recoveredValue717 = new com.spire.presentation.packages.sprqeca();
                  ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u00A7_ = recoveredValue717;
                  com.spire.presentation.packages.sprqeca recoveredValue718 = ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u00A7_;
                  com.spire.presentation.packages.sprptba recoveredValue720 = new com.spire.presentation.packages.sprptba();
                  ((com.spire.presentation.packages.sprqeca)(recoveredValue718)).spr_u201D_ = recoveredValue720;
                  float recoveredValue721 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_uFEFF__u2014_;
                  boolean recoveredValue722 = java.lang.Float.isNaN((float)(recoveredValue721));
                  joinrecoveredValue723: {
            if ((recoveredValue722 ? 1 : 0) != 0) {
                     
                     break joinrecoveredValue723;
                  } else {
                     com.spire.presentation.packages.sprqeca recoveredValue725 = ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u00A7_;
                     com.spire.presentation.packages.sprptba recoveredValue726 = ((com.spire.presentation.packages.sprqeca)(recoveredValue725)).spr_u201D_;
                     com.spire.presentation.packages.sprzhca recoveredValue727 = ((com.spire.presentation.packages.sprptba)(recoveredValue726)).spr_u2018_;
                     float recoveredValue728 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_uFEFF__u2014_;
                     ((com.spire.presentation.packages.sprzhca)(recoveredValue727)).spr_u203C_ = recoveredValue728;
                     
                     break joinrecoveredValue723;
                  }
                  }
                  float recoveredValue730 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_uFE34_;
                  boolean recoveredValue731 = java.lang.Float.isNaN((float)(recoveredValue730));
                  joinrecoveredValue732: {
            if ((recoveredValue731 ? 1 : 0) != 0) {
                     
                     break joinrecoveredValue732;
                  } else {
                     com.spire.presentation.packages.sprqeca recoveredValue734 = ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u00A7_;
                     com.spire.presentation.packages.sprptba recoveredValue735 = ((com.spire.presentation.packages.sprqeca)(recoveredValue734)).spr_u201D_;
                     com.spire.presentation.packages.sprzhca recoveredValue736 = ((com.spire.presentation.packages.sprptba)(recoveredValue735)).spr_u00A9_;
                     float recoveredValue737 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_uFE34_;
                     ((com.spire.presentation.packages.sprzhca)(recoveredValue736)).spr_u203C_ = recoveredValue737;
                     
                     break joinrecoveredValue732;
                  }
                  }
                  float recoveredValue739 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u00AE_;
                  boolean recoveredValue740 = java.lang.Float.isNaN((float)(recoveredValue739));
                  joinrecoveredValue741: {
            if ((recoveredValue740 ? 1 : 0) != 0) {
                     
                     break joinrecoveredValue741;
                  } else {
                     com.spire.presentation.packages.sprqeca recoveredValue743 = ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u00A7_;
                     com.spire.presentation.packages.sprptba recoveredValue744 = ((com.spire.presentation.packages.sprqeca)(recoveredValue743)).spr_u201D_;
                     com.spire.presentation.packages.sprzhca recoveredValue745 = ((com.spire.presentation.packages.sprptba)(recoveredValue744)).spr_u2019_;
                     float recoveredValue746 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u00AE_;
                     ((com.spire.presentation.packages.sprzhca)(recoveredValue745)).spr_u203C_ = recoveredValue746;
                     
                     break joinrecoveredValue741;
                  }
                  }
                  float recoveredValue748 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_uFE3C_;
                  boolean recoveredValue749 = java.lang.Float.isNaN((float)(recoveredValue748));
                  joinrecoveredValue750: {
            if ((recoveredValue749 ? 1 : 0) != 0) {
                     
                     break joinrecoveredValue750;
                  } else {
                     com.spire.presentation.packages.sprqeca recoveredValue752 = ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u00A7_;
                     com.spire.presentation.packages.sprptba recoveredValue753 = ((com.spire.presentation.packages.sprqeca)(recoveredValue752)).spr_u201D_;
                     com.spire.presentation.packages.sprzhca recoveredValue754 = ((com.spire.presentation.packages.sprptba)(recoveredValue753)).spr_u201C_;
                     float recoveredValue755 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_uFE3C_;
                     ((com.spire.presentation.packages.sprzhca)(recoveredValue754)).spr_u203C_ = recoveredValue755;
                     
                     break joinrecoveredValue750;
                  }
                  }
                  int recoveredValue757 = 1;
                  recoveredValue759 = (int)(recoveredValue757);
                  break joinrecoveredValue579;
               }
            }
         }
      }
      }
      com.spire.presentation.packages.sprfwba recoveredValue760 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u00B6_;
      if (recoveredValue760 == null) {
         com.spire.presentation.packages.sprxbca recoveredValue761 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u2018_;
         int recoveredValue800;
         joinrecoveredValue762: {
   if (recoveredValue761 == null) {
            recoveredValue800 = (int)(recoveredValue759);
            break joinrecoveredValue762;
         } else {
            com.spire.presentation.packages.sprxbca recoveredValue764 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u2018_;
            com.spire.presentation.collections.ParagraphCollection recoveredValue765 = ((com.spire.presentation.packages.sprxbca)(recoveredValue764)).getParagraphs();
            com.spire.presentation.ParagraphEx recoveredValue766 = ((com.spire.presentation.collections.ParagraphCollection)(recoveredValue765)).get((int)(0));
            com.spire.presentation.TextParagraphProperties recoveredValue767 = ((com.spire.presentation.ParagraphEx)(recoveredValue766)).getParagraphProperties();
            com.spire.presentation.PortionFormatEx recoveredValue768 = ((com.spire.presentation.TextParagraphProperties)(recoveredValue767)).getDefaultTextRangeProperties();
            com.spire.presentation.PortionFormatEx recoveredValue769 = recoveredValue768;
            float recoveredValue770 = ((com.spire.presentation.PortionFormatEx)(recoveredValue768)).getFontHeight();
            boolean recoveredValue771 = java.lang.Float.isNaN((float)(recoveredValue770));
            if ((recoveredValue771 ? 1 : 0) == 0) {
               com.spire.presentation.packages.sprxbca recoveredValue772 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u2018_;
               ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u00B6_ = recoveredValue772;
               int recoveredValue773 = 1;
               recoveredValue800 = (int)(recoveredValue773);
               break joinrecoveredValue762;
            } else {
               com.spire.presentation.TriState recoveredValue775 = ((com.spire.presentation.PortionFormatEx)(recoveredValue769)).isBold();
               com.spire.presentation.TriState recoveredValue776 = com.spire.presentation.TriState.TRUE;
               if (((java.lang.Object)(recoveredValue775)) == ((java.lang.Object)(recoveredValue776))) {
                  com.spire.presentation.packages.sprxbca recoveredValue777 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u2018_;
                  ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u00B6_ = recoveredValue777;
                  int recoveredValue778 = 1;
                  recoveredValue800 = (int)(recoveredValue778);
                  break joinrecoveredValue762;
               } else {
                  com.spire.presentation.TriState recoveredValue780 = ((com.spire.presentation.PortionFormatEx)(recoveredValue769)).isItalic();
                  com.spire.presentation.TriState recoveredValue781 = com.spire.presentation.TriState.TRUE;
                  if (((java.lang.Object)(recoveredValue780)) == ((java.lang.Object)(recoveredValue781))) {
                     com.spire.presentation.packages.sprxbca recoveredValue782 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u2018_;
                     ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u00B6_ = recoveredValue782;
                     int recoveredValue783 = 1;
                     recoveredValue800 = (int)(recoveredValue783);
                     break joinrecoveredValue762;
                  } else {
                     com.spire.presentation.TextFont recoveredValue785 = ((com.spire.presentation.PortionFormatEx)(recoveredValue769)).getLatinFont();
                     if (recoveredValue785 != null) {
                        com.spire.presentation.packages.sprxbca recoveredValue786 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u2018_;
                        ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u00B6_ = recoveredValue786;
                        int recoveredValue787 = 1;
                        recoveredValue800 = (int)(recoveredValue787);
                        break joinrecoveredValue762;
                     } else {
                        com.spire.presentation.TextFont recoveredValue789 = ((com.spire.presentation.PortionFormatEx)(recoveredValue769)).getEastAsianFont();
                        if (recoveredValue789 != null) {
                           com.spire.presentation.packages.sprxbca recoveredValue790 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u2018_;
                           ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u00B6_ = recoveredValue790;
                           int recoveredValue791 = 1;
                           recoveredValue800 = (int)(recoveredValue791);
                           break joinrecoveredValue762;
                        } else {
                           com.spire.presentation.drawing.FillFormat recoveredValue793 = ((com.spire.presentation.PortionFormatEx)(recoveredValue769)).getFill();
                           com.spire.presentation.drawing.FillFormatType recoveredValue794 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue793)).getFillType();
                           com.spire.presentation.drawing.FillFormatType recoveredValue795 = com.spire.presentation.drawing.FillFormatType.SOLID;
                           if (((java.lang.Object)(recoveredValue794)) != ((java.lang.Object)(recoveredValue795))) {
                              recoveredValue800 = (int)(recoveredValue759);
                              break joinrecoveredValue762;
                           } else {
                              com.spire.presentation.packages.sprxbca recoveredValue797 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u2018_;
                              ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u00B6_ = recoveredValue797;
                              int recoveredValue798 = 1;
                              recoveredValue800 = (int)(recoveredValue798);
                              break joinrecoveredValue762;
                           }
                        }
                     }
                  }
               }
            }
         }
         }
         com.spire.presentation.packages.sprhfr recoveredValue801 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u00A7_;
         int recoveredValue807;
         joinrecoveredValue802: {
   if (recoveredValue801 == null) {
            recoveredValue807 = (int)(recoveredValue800);
            break joinrecoveredValue802;
         } else {
            com.spire.presentation.packages.sprhfr recoveredValue804 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u00A7_;
            ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_uFEFF__u2014_ = recoveredValue804;
            int recoveredValue805 = 1;
            recoveredValue807 = (int)(recoveredValue805);
            break joinrecoveredValue802;
         }
         }
         com.spire.presentation.charts.DataLabelShapeType recoveredValue808 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u232C_;
         com.spire.presentation.charts.DataLabelShapeType recoveredValue809 = com.spire.presentation.charts.DataLabelShapeType.None;
         int recoveredValue815;
         joinrecoveredValue810: {
   if (((java.lang.Object)(recoveredValue808)) == ((java.lang.Object)(recoveredValue809))) {
            recoveredValue815 = (int)(recoveredValue807);
            break joinrecoveredValue810;
         } else {
            com.spire.presentation.charts.DataLabelShapeType recoveredValue812 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u232C_;
            ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u2046_ = recoveredValue812;
            int recoveredValue813 = 1;
            recoveredValue815 = (int)(recoveredValue813);
            break joinrecoveredValue810;
         }
         }
         joinrecoveredValue816: {
   if (recoveredValue815 == 0) {
            
            break joinrecoveredValue816;
         } else {
            com.spire.presentation.packages.sprdfca recoveredValue819 = new com.spire.presentation.packages.sprdfca();
            ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u2013_ = recoveredValue819;
            com.spire.presentation.packages.sprdfca recoveredValue820 = ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u2013_;
            int recoveredValue821 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u2020_;
            ((com.spire.presentation.packages.sprdfca)(recoveredValue820)).spr_u201D_ = recoveredValue821;
            
            break joinrecoveredValue816;
         }
         }
         float recoveredValue823 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u2019_;
         boolean recoveredValue824 = java.lang.Float.isNaN((float)(recoveredValue823));
         joinrecoveredValue825: {
   if ((recoveredValue824 ? 1 : 0) != 0) {
            
            break joinrecoveredValue825;
         } else {
            int recoveredValue827 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u2020_;
            ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u2020_ = recoveredValue827;
            float recoveredValue828 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u2019_;
            int recoveredValue829 = (recoveredValue828 < -90.0F ? -1 : recoveredValue828 == -90.0F ? 0 : 1);
            float recoveredValue837;
            joinrecoveredValue830: {
      if (recoveredValue829 >= 0) {
               float recoveredValue831 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u2019_;
               int recoveredValue832 = (recoveredValue831 > 90.0F ? 1 : recoveredValue831 == 90.0F ? 0 : -1);
               if (recoveredValue832 <= 0) {
                  float recoveredValue833 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u2019_;
                  recoveredValue837 = (float)(recoveredValue833);
                  break joinrecoveredValue830;
               } else {
                  recoveredValue837 = (float)(90.0F);
                  break joinrecoveredValue830;
               }
            } else {
               recoveredValue837 = (float)(-90.0F);
               break joinrecoveredValue830;
            }
            }
            ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u2122_ = recoveredValue837;
            
            break joinrecoveredValue825;
         }
         }
         com.spire.presentation.packages.sprbgca recoveredValue839 = ((com.spire.presentation.packages.sprjtba)(arg0)).spr_u2022_;
         int recoveredValue840 = ((com.spire.presentation.packages.sprbgca)(recoveredValue839)).spr_u2440__u3020_((com.spire.presentation.packages.spryaca)(recoveredValue2));
         return;
      } else {
         java.lang.String recoveredValue841 = "";
         com.spire.presentation.packages.sprfwba recoveredValue842 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u00B6_;
         com.spire.presentation.packages.sprxbca recoveredValue843 = ((com.spire.presentation.packages.sprfwba)(recoveredValue842)).spr_u2031_;
         java.lang.String recoveredValue844 = ((com.spire.presentation.packages.sprxbca)(recoveredValue843)).getText();
         boolean recoveredValue845 = ((java.lang.String)(recoveredValue841)).equals((java.lang.Object)(recoveredValue844));
         if ((recoveredValue845 ? 1 : 0) != 0) {
            com.spire.presentation.packages.sprxbca recoveredValue846 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u2018_;
            int recoveredValue885;
            joinrecoveredValue847: {
      if (recoveredValue846 == null) {
               recoveredValue885 = (int)(recoveredValue759);
               break joinrecoveredValue847;
            } else {
               com.spire.presentation.packages.sprxbca recoveredValue849 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u2018_;
               com.spire.presentation.collections.ParagraphCollection recoveredValue850 = ((com.spire.presentation.packages.sprxbca)(recoveredValue849)).getParagraphs();
               com.spire.presentation.ParagraphEx recoveredValue851 = ((com.spire.presentation.collections.ParagraphCollection)(recoveredValue850)).get((int)(0));
               com.spire.presentation.TextParagraphProperties recoveredValue852 = ((com.spire.presentation.ParagraphEx)(recoveredValue851)).getParagraphProperties();
               com.spire.presentation.PortionFormatEx recoveredValue853 = ((com.spire.presentation.TextParagraphProperties)(recoveredValue852)).getDefaultTextRangeProperties();
               com.spire.presentation.PortionFormatEx recoveredValue854 = recoveredValue853;
               float recoveredValue855 = ((com.spire.presentation.PortionFormatEx)(recoveredValue853)).getFontHeight();
               boolean recoveredValue856 = java.lang.Float.isNaN((float)(recoveredValue855));
               if ((recoveredValue856 ? 1 : 0) == 0) {
                  com.spire.presentation.packages.sprxbca recoveredValue857 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u2018_;
                  ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u00B6_ = recoveredValue857;
                  int recoveredValue858 = 1;
                  recoveredValue885 = (int)(recoveredValue858);
                  break joinrecoveredValue847;
               } else {
                  com.spire.presentation.TriState recoveredValue860 = ((com.spire.presentation.PortionFormatEx)(recoveredValue854)).isBold();
                  com.spire.presentation.TriState recoveredValue861 = com.spire.presentation.TriState.TRUE;
                  if (((java.lang.Object)(recoveredValue860)) == ((java.lang.Object)(recoveredValue861))) {
                     com.spire.presentation.packages.sprxbca recoveredValue862 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u2018_;
                     ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u00B6_ = recoveredValue862;
                     int recoveredValue863 = 1;
                     recoveredValue885 = (int)(recoveredValue863);
                     break joinrecoveredValue847;
                  } else {
                     com.spire.presentation.TriState recoveredValue865 = ((com.spire.presentation.PortionFormatEx)(recoveredValue854)).isItalic();
                     com.spire.presentation.TriState recoveredValue866 = com.spire.presentation.TriState.TRUE;
                     if (((java.lang.Object)(recoveredValue865)) == ((java.lang.Object)(recoveredValue866))) {
                        com.spire.presentation.packages.sprxbca recoveredValue867 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u2018_;
                        ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u00B6_ = recoveredValue867;
                        int recoveredValue868 = 1;
                        recoveredValue885 = (int)(recoveredValue868);
                        break joinrecoveredValue847;
                     } else {
                        com.spire.presentation.TextFont recoveredValue870 = ((com.spire.presentation.PortionFormatEx)(recoveredValue854)).getLatinFont();
                        if (recoveredValue870 != null) {
                           com.spire.presentation.packages.sprxbca recoveredValue871 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u2018_;
                           ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u00B6_ = recoveredValue871;
                           int recoveredValue872 = 1;
                           recoveredValue885 = (int)(recoveredValue872);
                           break joinrecoveredValue847;
                        } else {
                           com.spire.presentation.TextFont recoveredValue874 = ((com.spire.presentation.PortionFormatEx)(recoveredValue854)).getEastAsianFont();
                           if (recoveredValue874 != null) {
                              com.spire.presentation.packages.sprxbca recoveredValue875 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u2018_;
                              ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u00B6_ = recoveredValue875;
                              int recoveredValue876 = 1;
                              recoveredValue885 = (int)(recoveredValue876);
                              break joinrecoveredValue847;
                           } else {
                              com.spire.presentation.drawing.FillFormat recoveredValue878 = ((com.spire.presentation.PortionFormatEx)(recoveredValue854)).getFill();
                              com.spire.presentation.drawing.FillFormatType recoveredValue879 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue878)).getFillType();
                              com.spire.presentation.drawing.FillFormatType recoveredValue880 = com.spire.presentation.drawing.FillFormatType.SOLID;
                              if (((java.lang.Object)(recoveredValue879)) != ((java.lang.Object)(recoveredValue880))) {
                                 recoveredValue885 = (int)(recoveredValue759);
                                 break joinrecoveredValue847;
                              } else {
                                 com.spire.presentation.packages.sprxbca recoveredValue882 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u2018_;
                                 ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u00B6_ = recoveredValue882;
                                 int recoveredValue883 = 1;
                                 recoveredValue885 = (int)(recoveredValue883);
                                 break joinrecoveredValue847;
                              }
                           }
                        }
                     }
                  }
               }
            }
            }
            com.spire.presentation.packages.sprhfr recoveredValue886 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u00A7_;
            int recoveredValue892;
            joinrecoveredValue887: {
      if (recoveredValue886 == null) {
               recoveredValue892 = (int)(recoveredValue885);
               break joinrecoveredValue887;
            } else {
               com.spire.presentation.packages.sprhfr recoveredValue889 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u00A7_;
               ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_uFEFF__u2014_ = recoveredValue889;
               int recoveredValue890 = 1;
               recoveredValue892 = (int)(recoveredValue890);
               break joinrecoveredValue887;
            }
            }
            com.spire.presentation.charts.DataLabelShapeType recoveredValue893 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u232C_;
            com.spire.presentation.charts.DataLabelShapeType recoveredValue894 = com.spire.presentation.charts.DataLabelShapeType.None;
            int recoveredValue900;
            joinrecoveredValue895: {
      if (((java.lang.Object)(recoveredValue893)) == ((java.lang.Object)(recoveredValue894))) {
               recoveredValue900 = (int)(recoveredValue892);
               break joinrecoveredValue895;
            } else {
               com.spire.presentation.charts.DataLabelShapeType recoveredValue897 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u232C_;
               ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u2046_ = recoveredValue897;
               int recoveredValue898 = 1;
               recoveredValue900 = (int)(recoveredValue898);
               break joinrecoveredValue895;
            }
            }
            joinrecoveredValue901: {
      if (recoveredValue900 == 0) {
               
               break joinrecoveredValue901;
            } else {
               com.spire.presentation.packages.sprdfca recoveredValue904 = new com.spire.presentation.packages.sprdfca();
               ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u2013_ = recoveredValue904;
               com.spire.presentation.packages.sprdfca recoveredValue905 = ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u2013_;
               int recoveredValue906 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u2020_;
               ((com.spire.presentation.packages.sprdfca)(recoveredValue905)).spr_u201D_ = recoveredValue906;
               
               break joinrecoveredValue901;
            }
            }
            float recoveredValue908 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u2019_;
            boolean recoveredValue909 = java.lang.Float.isNaN((float)(recoveredValue908));
            joinrecoveredValue910: {
      if ((recoveredValue909 ? 1 : 0) != 0) {
               
               break joinrecoveredValue910;
            } else {
               int recoveredValue912 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u2020_;
               ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u2020_ = recoveredValue912;
               float recoveredValue913 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u2019_;
               int recoveredValue914 = (recoveredValue913 < -90.0F ? -1 : recoveredValue913 == -90.0F ? 0 : 1);
               float recoveredValue922;
               joinrecoveredValue915: {
         if (recoveredValue914 >= 0) {
                  float recoveredValue916 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u2019_;
                  int recoveredValue917 = (recoveredValue916 > 90.0F ? 1 : recoveredValue916 == 90.0F ? 0 : -1);
                  if (recoveredValue917 <= 0) {
                     float recoveredValue918 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u2019_;
                     recoveredValue922 = (float)(recoveredValue918);
                     break joinrecoveredValue915;
                  } else {
                     recoveredValue922 = (float)(90.0F);
                     break joinrecoveredValue915;
                  }
               } else {
                  recoveredValue922 = (float)(-90.0F);
                  break joinrecoveredValue915;
               }
               }
               ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u2122_ = recoveredValue922;
               
               break joinrecoveredValue910;
            }
            }
            com.spire.presentation.packages.sprbgca recoveredValue924 = ((com.spire.presentation.packages.sprjtba)(arg0)).spr_u2022_;
            int recoveredValue925 = ((com.spire.presentation.packages.sprbgca)(recoveredValue924)).spr_u2440__u3020_((com.spire.presentation.packages.spryaca)(recoveredValue2));
            return;
         } else {
            com.spire.presentation.packages.sprxbca recoveredValue926 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u2018_;
            ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u00B6_ = recoveredValue926;
            com.spire.presentation.packages.sprfwba recoveredValue927 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u00B6_;
            ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u00A9_ = recoveredValue927;
            com.spire.presentation.packages.sprfwba recoveredValue928 = ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u00A9_;
            com.spire.presentation.packages.sprxbca recoveredValue929 = ((com.spire.presentation.packages.sprfwba)(recoveredValue928)).spr_u2031_;
            com.spire.presentation.collections.ParagraphCollection recoveredValue930 = ((com.spire.presentation.packages.sprxbca)(recoveredValue929)).getParagraphs();
            java.util.Iterator recoveredValue931 = ((java.lang.Iterable)(recoveredValue930)).iterator();
            java.util.Iterator recoveredValue932 = recoveredValue931;
            looprecoveredValue933: while (true) {
               boolean recoveredValue934 = ((java.util.Iterator)(recoveredValue932)).hasNext();
               if ((recoveredValue934 ? 1 : 0) == 0) {
                  int recoveredValue935 = 1;
                  com.spire.presentation.packages.sprxbca recoveredValue936 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u2018_;
                  int recoveredValue975;
                  joinrecoveredValue937: {
            if (recoveredValue936 == null) {
                     recoveredValue975 = (int)(recoveredValue935);
                     break joinrecoveredValue937;
                  } else {
                     com.spire.presentation.packages.sprxbca recoveredValue939 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u2018_;
                     com.spire.presentation.collections.ParagraphCollection recoveredValue940 = ((com.spire.presentation.packages.sprxbca)(recoveredValue939)).getParagraphs();
                     com.spire.presentation.ParagraphEx recoveredValue941 = ((com.spire.presentation.collections.ParagraphCollection)(recoveredValue940)).get((int)(0));
                     com.spire.presentation.TextParagraphProperties recoveredValue942 = ((com.spire.presentation.ParagraphEx)(recoveredValue941)).getParagraphProperties();
                     com.spire.presentation.PortionFormatEx recoveredValue943 = ((com.spire.presentation.TextParagraphProperties)(recoveredValue942)).getDefaultTextRangeProperties();
                     com.spire.presentation.PortionFormatEx recoveredValue944 = recoveredValue943;
                     float recoveredValue945 = ((com.spire.presentation.PortionFormatEx)(recoveredValue943)).getFontHeight();
                     boolean recoveredValue946 = java.lang.Float.isNaN((float)(recoveredValue945));
                     if ((recoveredValue946 ? 1 : 0) == 0) {
                        com.spire.presentation.packages.sprxbca recoveredValue947 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u2018_;
                        ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u00B6_ = recoveredValue947;
                        int recoveredValue948 = 1;
                        recoveredValue975 = (int)(recoveredValue948);
                        break joinrecoveredValue937;
                     } else {
                        com.spire.presentation.TriState recoveredValue950 = ((com.spire.presentation.PortionFormatEx)(recoveredValue944)).isBold();
                        com.spire.presentation.TriState recoveredValue951 = com.spire.presentation.TriState.TRUE;
                        if (((java.lang.Object)(recoveredValue950)) == ((java.lang.Object)(recoveredValue951))) {
                           com.spire.presentation.packages.sprxbca recoveredValue952 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u2018_;
                           ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u00B6_ = recoveredValue952;
                           int recoveredValue953 = 1;
                           recoveredValue975 = (int)(recoveredValue953);
                           break joinrecoveredValue937;
                        } else {
                           com.spire.presentation.TriState recoveredValue955 = ((com.spire.presentation.PortionFormatEx)(recoveredValue944)).isItalic();
                           com.spire.presentation.TriState recoveredValue956 = com.spire.presentation.TriState.TRUE;
                           if (((java.lang.Object)(recoveredValue955)) == ((java.lang.Object)(recoveredValue956))) {
                              com.spire.presentation.packages.sprxbca recoveredValue957 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u2018_;
                              ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u00B6_ = recoveredValue957;
                              int recoveredValue958 = 1;
                              recoveredValue975 = (int)(recoveredValue958);
                              break joinrecoveredValue937;
                           } else {
                              com.spire.presentation.TextFont recoveredValue960 = ((com.spire.presentation.PortionFormatEx)(recoveredValue944)).getLatinFont();
                              if (recoveredValue960 != null) {
                                 com.spire.presentation.packages.sprxbca recoveredValue961 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u2018_;
                                 ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u00B6_ = recoveredValue961;
                                 int recoveredValue962 = 1;
                                 recoveredValue975 = (int)(recoveredValue962);
                                 break joinrecoveredValue937;
                              } else {
                                 com.spire.presentation.TextFont recoveredValue964 = ((com.spire.presentation.PortionFormatEx)(recoveredValue944)).getEastAsianFont();
                                 if (recoveredValue964 != null) {
                                    com.spire.presentation.packages.sprxbca recoveredValue965 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u2018_;
                                    ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u00B6_ = recoveredValue965;
                                    int recoveredValue966 = 1;
                                    recoveredValue975 = (int)(recoveredValue966);
                                    break joinrecoveredValue937;
                                 } else {
                                    com.spire.presentation.drawing.FillFormat recoveredValue968 = ((com.spire.presentation.PortionFormatEx)(recoveredValue944)).getFill();
                                    com.spire.presentation.drawing.FillFormatType recoveredValue969 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue968)).getFillType();
                                    com.spire.presentation.drawing.FillFormatType recoveredValue970 = com.spire.presentation.drawing.FillFormatType.SOLID;
                                    if (((java.lang.Object)(recoveredValue969)) != ((java.lang.Object)(recoveredValue970))) {
                                       recoveredValue975 = (int)(recoveredValue935);
                                       break joinrecoveredValue937;
                                    } else {
                                       com.spire.presentation.packages.sprxbca recoveredValue972 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u2018_;
                                       ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u00B6_ = recoveredValue972;
                                       int recoveredValue973 = 1;
                                       recoveredValue975 = (int)(recoveredValue973);
                                       break joinrecoveredValue937;
                                    }
                                 }
                              }
                           }
                        }
                     }
                  }
                  }
                  com.spire.presentation.packages.sprhfr recoveredValue976 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u00A7_;
                  int recoveredValue982;
                  joinrecoveredValue977: {
            if (recoveredValue976 == null) {
                     recoveredValue982 = (int)(recoveredValue975);
                     break joinrecoveredValue977;
                  } else {
                     com.spire.presentation.packages.sprhfr recoveredValue979 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u00A7_;
                     ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_uFEFF__u2014_ = recoveredValue979;
                     int recoveredValue980 = 1;
                     recoveredValue982 = (int)(recoveredValue980);
                     break joinrecoveredValue977;
                  }
                  }
                  com.spire.presentation.charts.DataLabelShapeType recoveredValue983 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u232C_;
                  com.spire.presentation.charts.DataLabelShapeType recoveredValue984 = com.spire.presentation.charts.DataLabelShapeType.None;
                  int recoveredValue990;
                  joinrecoveredValue985: {
            if (((java.lang.Object)(recoveredValue983)) == ((java.lang.Object)(recoveredValue984))) {
                     recoveredValue990 = (int)(recoveredValue982);
                     break joinrecoveredValue985;
                  } else {
                     com.spire.presentation.charts.DataLabelShapeType recoveredValue987 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u232C_;
                     ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u2046_ = recoveredValue987;
                     int recoveredValue988 = 1;
                     recoveredValue990 = (int)(recoveredValue988);
                     break joinrecoveredValue985;
                  }
                  }
                  joinrecoveredValue991: {
            if (recoveredValue990 == 0) {
                     
                     break joinrecoveredValue991;
                  } else {
                     com.spire.presentation.packages.sprdfca recoveredValue994 = new com.spire.presentation.packages.sprdfca();
                     ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u2013_ = recoveredValue994;
                     com.spire.presentation.packages.sprdfca recoveredValue995 = ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u2013_;
                     int recoveredValue996 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u2020_;
                     ((com.spire.presentation.packages.sprdfca)(recoveredValue995)).spr_u201D_ = recoveredValue996;
                     
                     break joinrecoveredValue991;
                  }
                  }
                  float recoveredValue998 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u2019_;
                  boolean recoveredValue999 = java.lang.Float.isNaN((float)(recoveredValue998));
                  joinrecoveredValue1000: {
            if ((recoveredValue999 ? 1 : 0) != 0) {
                     
                     break joinrecoveredValue1000;
                  } else {
                     int recoveredValue1002 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u2020_;
                     ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u2020_ = recoveredValue1002;
                     float recoveredValue1003 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u2019_;
                     int recoveredValue1004 = (recoveredValue1003 < -90.0F ? -1 : recoveredValue1003 == -90.0F ? 0 : 1);
                     float recoveredValue1012;
                     joinrecoveredValue1005: {
               if (recoveredValue1004 >= 0) {
                        float recoveredValue1006 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u2019_;
                        int recoveredValue1007 = (recoveredValue1006 > 90.0F ? 1 : recoveredValue1006 == 90.0F ? 0 : -1);
                        if (recoveredValue1007 <= 0) {
                           float recoveredValue1008 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u2019_;
                           recoveredValue1012 = (float)(recoveredValue1008);
                           break joinrecoveredValue1005;
                        } else {
                           recoveredValue1012 = (float)(90.0F);
                           break joinrecoveredValue1005;
                        }
                     } else {
                        recoveredValue1012 = (float)(-90.0F);
                        break joinrecoveredValue1005;
                     }
                     }
                     ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u2122_ = recoveredValue1012;
                     
                     break joinrecoveredValue1000;
                  }
                  }
                  com.spire.presentation.packages.sprbgca recoveredValue1014 = ((com.spire.presentation.packages.sprjtba)(arg0)).spr_u2022_;
                  int recoveredValue1015 = ((com.spire.presentation.packages.sprbgca)(recoveredValue1014)).spr_u2440__u3020_((com.spire.presentation.packages.spryaca)(recoveredValue2));
                  return;
               } else {
                  java.lang.Object recoveredValue1016 = ((java.util.Iterator)(recoveredValue932)).next();
                  com.spire.presentation.ParagraphEx recoveredValue1017 = (com.spire.presentation.ParagraphEx)((java.lang.Object)(recoveredValue1016));
                  com.spire.presentation.ParagraphEx recoveredValue1018 = recoveredValue1017;
                  com.spire.presentation.packages.sprecz recoveredValue1019 = ((com.spire.presentation.packages.spryaca)(recoveredValue2)).spr_u2026_;
                  joinrecoveredValue1020: {
            if (recoveredValue1019 == null) {
                     
                     break joinrecoveredValue1020;
                  } else {
                     com.spire.presentation.TextParagraphProperties recoveredValue1022 = ((com.spire.presentation.ParagraphPropertiesEx)(recoveredValue1018)).spr_u201D_;
                     if (recoveredValue1022 == null) {
                        
                        break joinrecoveredValue1020;
                     } else {
                        com.spire.presentation.TextParagraphProperties recoveredValue1024 = ((com.spire.presentation.ParagraphPropertiesEx)(recoveredValue1018)).spr_u201D_;
                        com.spire.presentation.PortionFormatEx recoveredValue1025 = ((com.spire.presentation.TextParagraphProperties)(recoveredValue1024)).spr_u00B6_;
                        if (recoveredValue1025 == null) {
                           
                           break joinrecoveredValue1020;
                        } else {
                           com.spire.presentation.TextParagraphProperties recoveredValue1027 = ((com.spire.presentation.ParagraphPropertiesEx)(recoveredValue1018)).spr_u201D_;
                           com.spire.presentation.PortionFormatEx recoveredValue1028 = ((com.spire.presentation.TextParagraphProperties)(recoveredValue1027)).spr_u00B6_;
                           ((com.spire.presentation.PortionFormatEx)(recoveredValue1028)).spr_u2153__u2156_((boolean)(((1 & 1) != 0)));
                           
                           break joinrecoveredValue1020;
                        }
                     }
                  }
                  }
                  boolean recoveredValue1030 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u2122_;
                  if ((recoveredValue1030 ? 1 : 0) == 0) {
                     continue looprecoveredValue933;
                  } else {
                     java.util.ArrayList recoveredValue1032 = new java.util.ArrayList();
                     java.util.ArrayList recoveredValue1033 = recoveredValue1032;
                     com.spire.presentation.collections.TextRangeCollection recoveredValue1034 = ((com.spire.presentation.ParagraphEx)(recoveredValue1018)).getTextRanges();
                     com.spire.presentation.collections.TextRangeCollection recoveredValue1035 = recoveredValue1034;
                     int recoveredValue1036 = 0;
                     int recoveredValue1037 = (int)(recoveredValue1036);
                     int recoveredValue1038 = (int)(0);
                     looprecoveredValue1039: while (true) {
                        int recoveredValue1040 = ((com.spire.presentation.collections.TextRangeCollection)(recoveredValue1035)).getCount();
                        if (recoveredValue1038 >= recoveredValue1040) {
                           java.util.Iterator recoveredValue1041 = ((java.util.ArrayList)(recoveredValue1033)).iterator();
                           java.util.Iterator recoveredValue1042 = recoveredValue1041;
                           java.util.Iterator recoveredValue1043 = (java.util.Iterator)(recoveredValue1041);
                           looprecoveredValue1044: while (true) {
                              boolean recoveredValue1045 = ((java.util.Iterator)(recoveredValue1043)).hasNext();
                              if ((recoveredValue1045 ? 1 : 0) == 0) {
                                 continue looprecoveredValue933;
                              } else {
                                 java.lang.Object recoveredValue1046 = ((java.util.Iterator)(recoveredValue1042)).next();
                                 java.lang.Integer recoveredValue1047 = (java.lang.Integer)((java.lang.Object)(recoveredValue1046));
                                 java.lang.Integer recoveredValue1048 = recoveredValue1047;
                                 int recoveredValue1049 = ((java.lang.Integer)(recoveredValue1048)).intValue();
                                 com.spire.presentation.PortionEx recoveredValue1050 = ((com.spire.presentation.collections.TextRangeCollection)(recoveredValue1035)).get((int)(recoveredValue1049));
                                 com.spire.presentation.PortionEx recoveredValue1051 = recoveredValue1050;
                                 int recoveredValue1052 = ((java.lang.Integer)(recoveredValue1048)).intValue();
                                 ((com.spire.presentation.collections.TextRangeCollection)(recoveredValue1035)).removeAt((int)(recoveredValue1052));
                                 java.lang.String recoveredValue1053 = "M\u5039K";
                                 com.spire.presentation.Field recoveredValue1059 = new com.spire.presentation.Field((com.spire.presentation.FieldType)((new com.spire.presentation.FieldType((java.lang.String)((com.spire.presentation.packages.sprtny.spr_u2156__u201C_((java.lang.String)(("@DZPS")))))))));
                                 ((com.spire.presentation.PortionEx)(recoveredValue1051)).spr_u251F__u2156_((com.spire.presentation.Field)(recoveredValue1059));
                                 com.spire.presentation.Field recoveredValue1060 = ((com.spire.presentation.PortionEx)(recoveredValue1051)).getField();
                                 com.spire.presentation.packages.sprlzia recoveredValue1064 = new com.spire.presentation.packages.sprlzia((java.lang.String)((com.spire.presentation.packages.sprbye.spr_u2156__u201C_((java.lang.String)(("sIK6=J8?:\"M8?6%;8<9\"IIKI%60M:7K;9L8LIr"))))));
                                 ((com.spire.presentation.Field)(recoveredValue1060)).spr_u2544__u2157_((com.spire.presentation.packages.sprlzia)(recoveredValue1064));
                                 java.lang.String recoveredValue1065 = com.spire.presentation.packages.sprtny.spr_u2156__u201C_((java.lang.String)(recoveredValue1053));
                                 ((com.spire.presentation.PortionEx)(recoveredValue1051)).setText((java.lang.String)(recoveredValue1065));
                                 int recoveredValue1066 = ((java.lang.Integer)(recoveredValue1048)).intValue();
                                 ((com.spire.presentation.collections.TextRangeCollection)(recoveredValue1035)).insert((int)(recoveredValue1066), (com.spire.presentation.PortionEx)(recoveredValue1051));
                                 java.util.Iterator recoveredValue1067 = (java.util.Iterator)(recoveredValue1042);
                                 recoveredValue1043 = recoveredValue1067;
                                 continue looprecoveredValue1044;
                              }
                           }
                        } else {
                           com.spire.presentation.PortionEx recoveredValue1068 = ((com.spire.presentation.collections.TextRangeCollection)(recoveredValue1035)).get((int)(recoveredValue1037));
                           java.lang.String recoveredValue1069 = ((com.spire.presentation.PortionEx)(recoveredValue1068)).spr_u203C_;
                           java.lang.String recoveredValue1070 = "####ValuePlaceholder####";
                           boolean recoveredValue1071 = ((java.lang.String)(recoveredValue1069)).equals((java.lang.Object)(recoveredValue1070));
                           joinrecoveredValue1072: {
                     if ((recoveredValue1071 ? 1 : 0) == 0) {
                              
                              break joinrecoveredValue1072;
                           } else {
                              java.lang.Integer recoveredValue1074 = java.lang.Integer.valueOf((int)(recoveredValue1037));
                              boolean recoveredValue1075 = ((java.util.ArrayList)(recoveredValue1033)).add((java.lang.Object)(recoveredValue1074));
                              
                              break joinrecoveredValue1072;
                           }
                           }
                           int recoveredValue1077 = recoveredValue1037 + (1);
                           int recoveredValue1078 = (int)(recoveredValue1077);
                           int recoveredValue1079 = (int)(recoveredValue1077);
                           recoveredValue1037 = recoveredValue1078;
                           recoveredValue1038 = recoveredValue1079;
                           continue looprecoveredValue1039;
                        }
                     }
                  }
               }
            }
         }
      }
   }

   public void setX(float f) {
      this.spr_uFE3C_ = f;
   }

   public void isDelete(boolean i) {
      this.spr_u2046_ = i ? TriState.TRUE : TriState.FALSE;
   }

   

   public String getNumberFormat() {
      return this.spr_u222E_;
   }

   public IChartGridLine getLine() {
      return this.spr_u215A__u3020_/* $VF was: spr⅚〠 */().getLine();
   }

   public void setY(float f) {
      this.spr_u00AE_ = f;
   }

   public boolean getPercentageVisible() {
      return this.spr_u201C_;
   }

   public void setSeriesNameVisible(boolean i) {
      this.spr_u2013_ = (boolean)i;
   }

   public void setRotationAngle(float f) {
      this.spr_u2019_ = f;
   }

   public boolean getCategoryNameVisible() {
      return this.spr_u2042_;
   }

   public boolean getLegendKeyVisible() {
      return this.spr_u2031_;
   }

   public boolean hasDataSource() {
      return this.spr_u224B_;
   }

   public float spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() {
      return this.spr_uFEFF__u2014_;
   }

   public ChartDataLabelPosition getPosition() {
      return this.spr_u201D_;
   }

   public float getY() {
      return this.spr_u00AE_;
   }

   public void setLabelValueVisible(boolean i) {
      this.spr_u2026_ = (boolean)i;
   }

   public boolean getSeriesNameVisible() {
      return this.spr_u2013_;
   }

   public boolean getBubbleSizeVisible() {
      return this.spr_u2021_;
   }

   public HashMap getDataLabelSize() {
      HashMap a;
      (a = new HashMap()).put("width", this.spr_u2022_.spr_u222B__u00AC_/* $VF was: spr∫¬ */());
      a.put("height", this.spr_u2022_.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */());
      return a;
   }

   public void setNumberFormat(String s) {
      this.spr_u222E_ = s;
   }

   public boolean spr_u2579__u3020_/* $VF was: spr╹〠 */() {
      return this.spr_u2023_;
   }

   public void setDataLabelShapeType(DataLabelShapeType datalabelshapetype) {
      if (this.spr_u232C_ == DataLabelShapeType.None && datalabelshapetype != DataLabelShapeType.None) {
         this.getFill().setFillType(FillFormatType.SOLID);
         this.getFill().getSolidColor().spr_u25A9__u00A7_/* $VF was: spr▩§ */(sprmqja.spr_u252C__u25A1_/* $VF was: spr┬□ */());
         this.getLine().setFillType(FillFormatType.SOLID);
         this.getLine().getSolidFillColor().spr_u25A9__u00A7_/* $VF was: spr▩§ */(sprmqja.spr_u254B__u25A1_/* $VF was: spr╋□ */());
         this.getLine().getSolidFillColor().setLuminance(0.65F);
      }

      if (datalabelshapetype == DataLabelShapeType.None) {
         this.getFill().setFillType(FillFormatType.NONE);
         this.getLine().setFillType(FillFormatType.NONE);
      }

      this.spr_u232C_ = datalabelshapetype;
      if (this.spr_u00B6_ != null && this.spr_u00B6_.spr_u2031_ != null && this.spr_u00B6_.spr_u2031_.getText() != "") {
         this.spr_u00B6_.spr_u2031_.setAutofitType(TextAutofitType.SHAPE);
      }

      if (this.spr_u2018_ != null) {
         ChartDataLabel chartdatalabel1;
         label44: {
            PortionFormatEx a;
            label43:
            if (Float.isNaN((a = this.spr_u2018_.getParagraphs().get(0).getParagraphProperties().getDefaultTextRangeProperties()).getFontHeight())
               && a.isBold() != TriState.TRUE
               && a.isItalic() != TriState.TRUE
               && a.getLatinFont() == null
               && a.getEastAsianFont() == null
               && a.getFill().getFillType() != FillFormatType.SOLID) {
               try {
                  this.spr_u2018_.spr_u2578__u3027_/* $VF was: spr╸〧 */(this.spr_u00AC_.getDataLabels().spr_u201D_);
               } catch (DocumentEditException documenteditexception) {
                  documenteditexception.printStackTrace();
                  break label43;
               }

               chartdatalabel1 = this;
               break label44;
            }

            chartdatalabel1 = this;
         }

         chartdatalabel1.spr_u2018_.setAutofitType(TextAutofitType.SHAPE);
      }
   }

   public int getID() {
      return this.spr_u2020_;
   }

   public ChartEffectFormat spr_u215A__u3020_/* $VF was: spr⅚〠 */() {
      return this.spr_u203B_;
   }

   public boolean isDelete() {
      return this.spr_u2046_ == TriState.TRUE;
   }

   

   public String getSeparator() {
      return this.spr_uFE3B_;
   }

   public FillFormat getFill() {
      return this.spr_u215A__u3020_/* $VF was: spr⅚〠 */().getFill();
   }

   public boolean getLabelValueVisible() {
      return this.spr_u2026_;
   }

   public FormatThreeD getEffect3D() {
      return this.spr_u215A__u3020_/* $VF was: spr⅚〠 */().getEffect3D();
   }

   public void setSeparator(String s) {
      this.spr_uFE3B_ = s;
   }

   public void spr_u2447__u3027_(boolean arg0) {
      ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u2023_ = arg0;
      try {
         this.spr_u2339__u3020_();
         return;
      } catch (java.lang.Exception recoveredValue0) {
         return;
      }
   }

   public float getX() {
      return this.spr_uFE3C_;
   }

   public void setDataLabelSize(float f, float f1) {
      this.spr_u2022_.spr_u2339__u00AC_/* $VF was: spr⌹¬ */(f);
      this.spr_u2022_.spr_u2581__u2539_/* $VF was: spr▁┹ */(f1);
   }

   public ITextFrameProperties getTextProperties() {
      return this.spr_u2018_;
   }

   public EffectDag getEffect() {
      return this.spr_u215A__u3020_/* $VF was: spr⅚〠 */().getEffect();
   }

   public void hasDataSource(boolean i) {
      this.spr_u224B_ = (boolean)i;
   }

   public ITextFrameProperties getTextFrame() {
      return this.spr_u00B6_.spr_u2031_;
   }

   public void setPosition(ChartDataLabelPosition chartdatalabelposition) {
      String s = ChartDataLabelCollection.spr_u2515__u3020_/* $VF was: spr┕〠 */(this.spr_u00AC_, chartdatalabelposition);
      if ("".equals(s)) {
         this.spr_u201D_ = chartdatalabelposition;
      } else {
         throw new IllegalStateException(new StringBuilder().insert(0, sprtny.spr_u2156__u201C_/* $VF was: spr⅖“ */("Fjelblyk6swic`e?6")).append(s).toString());
      }
   }

   public void setPercentageVisible(boolean i) {
      this.spr_u201C_ = (boolean)i;
   }

   public void setCategoryNameVisible(boolean i) {
      this.spr_u2042_ = (boolean)i;
   }

   public void setID(int i) {
      this.spr_u2020_ = i;
   }

   public void setBubbleSizeVisible(boolean i) {
      this.spr_u2021_ = (boolean)i;
   }

   public float spr_u222B__u00AC_/* $VF was: spr∫¬ */() {
      return this.spr_uFE34_;
   }

   public void IsUseValuePlaceholder(boolean i) {
      this.spr_u2122_ = (boolean)i;
   }

   public void setLegendKeyVisible(boolean i) {
      this.spr_u2031_ = (boolean)i;
   }

   public float getRotationAngle() {
      return this.spr_u2019_;
   }

   private void spr_u2339__u3020_() throws java.lang.Exception {
      com.spire.presentation.charts.entity.ChartSeriesDataFormat recoveredValue0 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u00AC_;
      com.spire.presentation.packages.sprebca recoveredValue1 = ((com.spire.presentation.charts.entity.ChartSeriesDataFormat)(recoveredValue0)).spr_u244A_;
      ((com.spire.presentation.packages.sprebca)(recoveredValue1)).spr_u224B_ = ((0 & 1) != 0);
      boolean recoveredValue2 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u2023_;
      if (!((recoveredValue2 ? 1 : 0) == 0)) {
         com.spire.presentation.packages.sprfwba recoveredValue4 = new com.spire.presentation.packages.sprfwba();
         ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u00B6_ = recoveredValue4;
         com.spire.presentation.packages.sprfwba recoveredValue5 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u00B6_;
         com.spire.presentation.packages.sprxbca recoveredValue7 = new com.spire.presentation.packages.sprxbca((com.spire.presentation.ISlideComponent)(null));
         ((com.spire.presentation.packages.sprfwba)(recoveredValue5)).spr_u2031_ = recoveredValue7;
         com.spire.presentation.ParagraphEx recoveredValue9 = new com.spire.presentation.ParagraphEx();
         com.spire.presentation.ParagraphEx recoveredValue10 = recoveredValue9;
         com.spire.presentation.TextAlignmentType recoveredValue11 = com.spire.presentation.TextAlignmentType.CENTER;
         ((com.spire.presentation.ParagraphEx)(recoveredValue9)).setAlignment((com.spire.presentation.TextAlignmentType)(recoveredValue11));
         com.spire.presentation.PortionEx recoveredValue13 = new com.spire.presentation.PortionEx();
         com.spire.presentation.PortionEx recoveredValue14 = recoveredValue13;
         java.lang.String recoveredValue15 = "MFSIZWWKQ@K";
         com.spire.presentation.Field recoveredValue21 = new com.spire.presentation.Field((com.spire.presentation.FieldType)((new com.spire.presentation.FieldType((java.lang.String)((com.spire.presentation.packages.sprtny.spr_u2156__u201C_((java.lang.String)(("U@ZIDDXBS")))))))));
         ((com.spire.presentation.PortionEx)(recoveredValue14)).spr_u251F__u2156_((com.spire.presentation.Field)(recoveredValue21));
         com.spire.presentation.Field recoveredValue22 = ((com.spire.presentation.PortionEx)(recoveredValue14)).getField();
         com.spire.presentation.packages.sprlzia recoveredValue26 = new com.spire.presentation.packages.sprlzia((java.lang.String)((com.spire.presentation.packages.sprbye.spr_u2156__u201C_((java.lang.String)(("sLM9=;;;0\"97<9%;I9K\"I9:>%N891:99:=I98r"))))));
         ((com.spire.presentation.Field)(recoveredValue22)).spr_u2544__u2157_((com.spire.presentation.packages.sprlzia)(recoveredValue26));
         java.lang.String recoveredValue27 = com.spire.presentation.packages.sprtny.spr_u2156__u201C_((java.lang.String)(recoveredValue15));
         ((com.spire.presentation.PortionEx)(recoveredValue14)).setText((java.lang.String)(recoveredValue27));
         com.spire.presentation.collections.TextRangeCollection recoveredValue28 = ((com.spire.presentation.ParagraphEx)(recoveredValue9)).getTextRanges();
         int recoveredValue29 = ((com.spire.presentation.collections.TextRangeCollection)(recoveredValue28)).append((com.spire.presentation.PortionEx)(recoveredValue14));
         com.spire.presentation.packages.sprfwba recoveredValue30 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u00B6_;
         com.spire.presentation.packages.sprxbca recoveredValue31 = ((com.spire.presentation.packages.sprfwba)(recoveredValue30)).spr_u2031_;
         com.spire.presentation.collections.ParagraphCollection recoveredValue32 = ((com.spire.presentation.packages.sprxbca)(recoveredValue31)).getParagraphs();
         int recoveredValue33 = ((com.spire.presentation.collections.ParagraphCollection)(recoveredValue32)).append((com.spire.presentation.ParagraphEx)(recoveredValue10));
         com.spire.presentation.PortionEx recoveredValue35 = new com.spire.presentation.PortionEx();
         com.spire.presentation.PortionEx recoveredValue36 = recoveredValue35;
         java.lang.String recoveredValue37 = "";
         java.lang.String recoveredValue38 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_uFE3B_;
         boolean recoveredValue39 = ((java.lang.String)(recoveredValue37)).equals((java.lang.Object)(recoveredValue38));
         joinrecoveredValue40: {
   if ((recoveredValue39 ? 1 : 0) == 0) {
            java.lang.String recoveredValue41 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_uFE3B_;
            ((com.spire.presentation.PortionEx)(recoveredValue36)).setText((java.lang.String)(recoveredValue41));
            
            break joinrecoveredValue40;
         } else {
            java.lang.String recoveredValue43 = ",";
            ((com.spire.presentation.PortionEx)(recoveredValue36)).setText((java.lang.String)(recoveredValue43));
            
            break joinrecoveredValue40;
         }
         }
         boolean recoveredValue45 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).getSeriesNameVisible();
         joinrecoveredValue46: {
   if ((recoveredValue45 ? 1 : 0) == 0) {
            
            break joinrecoveredValue46;
         } else {
            com.spire.presentation.collections.TextRangeCollection recoveredValue48 = ((com.spire.presentation.ParagraphEx)(recoveredValue10)).getTextRanges();
            int recoveredValue49 = ((com.spire.presentation.collections.TextRangeCollection)(recoveredValue48)).append((com.spire.presentation.PortionEx)(recoveredValue36));
            com.spire.presentation.PortionEx recoveredValue51 = new com.spire.presentation.PortionEx();
            com.spire.presentation.PortionEx recoveredValue52 = recoveredValue51;
            java.lang.String recoveredValue53 = "S\u7cf4\u521f\u5402\u79f8R";
            com.spire.presentation.Field recoveredValue59 = new com.spire.presentation.Field((com.spire.presentation.FieldType)((new com.spire.presentation.FieldType((java.lang.String)((com.spire.presentation.packages.sprbye.spr_u2156__u201C_((java.lang.String)(("[JZFM\\FNEJ")))))))));
            ((com.spire.presentation.PortionEx)(recoveredValue52)).spr_u251F__u2156_((com.spire.presentation.Field)(recoveredValue59));
            com.spire.presentation.Field recoveredValue60 = ((com.spire.presentation.PortionEx)(recoveredValue52)).getField();
            com.spire.presentation.packages.sprlzia recoveredValue64 = new com.spire.presentation.packages.sprlzia((java.lang.String)((com.spire.presentation.packages.sprtny.spr_u2156__u201C_((java.lang.String)(("~R1P2WA%3;2/5.(\"4W7;D&2.(!0TA/DS3W3$Dk"))))));
            ((com.spire.presentation.Field)(recoveredValue60)).spr_u2544__u2157_((com.spire.presentation.packages.sprlzia)(recoveredValue64));
            java.lang.String recoveredValue65 = com.spire.presentation.packages.sprbye.spr_u2156__u201C_((java.lang.String)(recoveredValue53));
            ((com.spire.presentation.PortionEx)(recoveredValue52)).setText((java.lang.String)(recoveredValue65));
            com.spire.presentation.collections.TextRangeCollection recoveredValue66 = ((com.spire.presentation.ParagraphEx)(recoveredValue10)).getTextRanges();
            int recoveredValue67 = ((com.spire.presentation.collections.TextRangeCollection)(recoveredValue66)).append((com.spire.presentation.PortionEx)(recoveredValue52));
            
            break joinrecoveredValue46;
         }
         }
         boolean recoveredValue69 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).getCategoryNameVisible();
         joinrecoveredValue70: {
   if ((recoveredValue69 ? 1 : 0) == 0) {
            
            break joinrecoveredValue70;
         } else {
            com.spire.presentation.collections.TextRangeCollection recoveredValue72 = ((com.spire.presentation.ParagraphEx)(recoveredValue10)).getTextRanges();
            int recoveredValue73 = ((com.spire.presentation.collections.TextRangeCollection)(recoveredValue72)).append((com.spire.presentation.PortionEx)(recoveredValue36));
            com.spire.presentation.PortionEx recoveredValue75 = new com.spire.presentation.PortionEx();
            com.spire.presentation.PortionEx recoveredValue76 = recoveredValue75;
            java.lang.String recoveredValue77 = "^\u7c6d\u522e\u541b\u79f5K";
            com.spire.presentation.Field recoveredValue83 = new com.spire.presentation.Field((com.spire.presentation.FieldType)((new com.spire.presentation.FieldType((java.lang.String)((com.spire.presentation.packages.sprtny.spr_u2156__u201C_((java.lang.String)(("FWQSBYWOKWHS")))))))));
            ((com.spire.presentation.PortionEx)(recoveredValue76)).spr_u251F__u2156_((com.spire.presentation.Field)(recoveredValue83));
            com.spire.presentation.Field recoveredValue84 = ((com.spire.presentation.PortionEx)(recoveredValue76)).getField();
            com.spire.presentation.packages.sprlzia recoveredValue88 = new com.spire.presentation.packages.sprlzia((java.lang.String)((com.spire.presentation.packages.sprbye.spr_u2156__u201C_((java.lang.String)(("s==IN6=<8\"L<?I%;J:N\"06::%=9?16;K==1;>r"))))));
            ((com.spire.presentation.Field)(recoveredValue84)).spr_u2544__u2157_((com.spire.presentation.packages.sprlzia)(recoveredValue88));
            java.lang.String recoveredValue89 = com.spire.presentation.packages.sprtny.spr_u2156__u201C_((java.lang.String)(recoveredValue77));
            ((com.spire.presentation.PortionEx)(recoveredValue76)).setText((java.lang.String)(recoveredValue89));
            com.spire.presentation.collections.TextRangeCollection recoveredValue90 = ((com.spire.presentation.ParagraphEx)(recoveredValue10)).getTextRanges();
            int recoveredValue91 = ((com.spire.presentation.collections.TextRangeCollection)(recoveredValue90)).append((com.spire.presentation.PortionEx)(recoveredValue76));
            
            break joinrecoveredValue70;
         }
         }
         boolean recoveredValue93 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).getLabelValueVisible();
         joinrecoveredValue94: {
   if ((recoveredValue93 ? 1 : 0) == 0) {
            
            break joinrecoveredValue94;
         } else {
            com.spire.presentation.collections.TextRangeCollection recoveredValue96 = ((com.spire.presentation.ParagraphEx)(recoveredValue10)).getTextRanges();
            int recoveredValue97 = ((com.spire.presentation.collections.TextRangeCollection)(recoveredValue96)).append((com.spire.presentation.PortionEx)(recoveredValue36));
            com.spire.presentation.PortionEx recoveredValue99 = new com.spire.presentation.PortionEx();
            com.spire.presentation.PortionEx recoveredValue100 = recoveredValue99;
            java.lang.String recoveredValue101 = "T\u5034R";
            com.spire.presentation.Field recoveredValue107 = new com.spire.presentation.Field((com.spire.presentation.FieldType)((new com.spire.presentation.FieldType((java.lang.String)((com.spire.presentation.packages.sprbye.spr_u2156__u201C_((java.lang.String)(("YIC]J")))))))));
            ((com.spire.presentation.PortionEx)(recoveredValue100)).spr_u251F__u2156_((com.spire.presentation.Field)(recoveredValue107));
            com.spire.presentation.Field recoveredValue108 = ((com.spire.presentation.PortionEx)(recoveredValue100)).getField();
            com.spire.presentation.packages.sprlzia recoveredValue112 = new com.spire.presentation.packages.sprlzia((java.lang.String)((com.spire.presentation.packages.sprtny.spr_u2156__u201C_((java.lang.String)(("~PF/0S5&7;@!2/(\"5%4;DPFP(/=T7.F\"4U5UDk"))))));
            ((com.spire.presentation.Field)(recoveredValue108)).spr_u2544__u2157_((com.spire.presentation.packages.sprlzia)(recoveredValue112));
            java.lang.String recoveredValue113 = com.spire.presentation.packages.sprbye.spr_u2156__u201C_((java.lang.String)(recoveredValue101));
            ((com.spire.presentation.PortionEx)(recoveredValue100)).setText((java.lang.String)(recoveredValue113));
            com.spire.presentation.collections.TextRangeCollection recoveredValue114 = ((com.spire.presentation.ParagraphEx)(recoveredValue10)).getTextRanges();
            int recoveredValue115 = ((com.spire.presentation.collections.TextRangeCollection)(recoveredValue114)).append((com.spire.presentation.PortionEx)(recoveredValue100));
            
            break joinrecoveredValue94;
         }
         }
         java.lang.String recoveredValue117 = "http://schemas.openxmlformats.org/drawingml/2006/chart";
         java.lang.String recoveredValue118 = recoveredValue117;
         java.lang.String recoveredValue119 = "mbqf?9*ef~`{de+{luwyvycb+uj{*ycplu`9addalxb97&4$*umwwb";
         java.lang.String recoveredValue120 = com.spire.presentation.packages.sprtny.spr_u2156__u201C_((java.lang.String)(recoveredValue119));
         java.lang.String recoveredValue121 = recoveredValue120;
         com.spire.presentation.packages.sprhfr recoveredValue122 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u00A7_;
         joinrecoveredValue123: {
   if (recoveredValue122 != null) {
            
            break joinrecoveredValue123;
         } else {
            com.spire.presentation.packages.sprhfr recoveredValue131 = new com.spire.presentation.packages.sprhfr((java.lang.String)(("c")), (java.lang.String)(("extLst")), (java.lang.String)(recoveredValue118), (com.spire.presentation.packages.sprywq)((((com.spire.presentation.packages.sprebca)((((com.spire.presentation.charts.entity.ChartSeriesDataFormat)((((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u00AC_))).spr_u244A_))).spr_uFEFF__u2014_)));
            ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u00A7_ = recoveredValue131;
            
            break joinrecoveredValue123;
         }
         }
         com.spire.presentation.packages.sprhfr recoveredValue133 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u00A7_;
         java.lang.String recoveredValue134 = "ext";
         com.spire.presentation.packages.sprhfr recoveredValue135 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u00A7_;
         java.lang.String recoveredValue136 = ((com.spire.presentation.packages.sprhfr)(recoveredValue135)).spr_u25A0__u250E_();
         com.spire.presentation.packages.sprhfr recoveredValue137 = ((com.spire.presentation.packages.sprhfr)(recoveredValue133)).spr_u2120__u253A_((java.lang.String)(recoveredValue134), (java.lang.String)(recoveredValue136));
         com.spire.presentation.packages.sprhfr recoveredValue138 = recoveredValue137;
         com.spire.presentation.packages.sprhfr recoveredValue153;
         joinrecoveredValue139: {
   if (recoveredValue137 != null) {
            recoveredValue153 = (com.spire.presentation.packages.sprhfr)(recoveredValue138);
            break joinrecoveredValue139;
         } else {
            com.spire.presentation.packages.sprhfr recoveredValue141 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u00A7_;
            java.lang.String recoveredValue142 = "ext";
            com.spire.presentation.packages.sprhfr recoveredValue143 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u00A7_;
            java.lang.String recoveredValue144 = ((com.spire.presentation.packages.sprhfr)(recoveredValue143)).spr_u25A0__u250E_();
            com.spire.presentation.packages.sprhfr recoveredValue145 = ((com.spire.presentation.packages.sprhfr)(recoveredValue141)).spr_u25A1__u253B_((java.lang.String)(recoveredValue142), (java.lang.String)(recoveredValue144));
            com.spire.presentation.packages.sprhfr recoveredValue146 = recoveredValue145;
            java.lang.String recoveredValue147 = "nhzke?u4#";
            java.lang.String recoveredValue148 = "uri";
            java.lang.String recoveredValue149 = "sLM9=<?N9\"L9NL%;n9=\"1K1>%8:=<L<6<:0MJr";
            java.lang.String recoveredValue150 = com.spire.presentation.packages.sprbye.spr_u2156__u201C_((java.lang.String)(recoveredValue149));
            ((com.spire.presentation.packages.sprhfr)(recoveredValue146)).spr_uFE3C__u253B_((java.lang.String)(recoveredValue148), (java.lang.String)(recoveredValue150));
            java.lang.String recoveredValue151 = com.spire.presentation.packages.sprtny.spr_u2156__u201C_((java.lang.String)(recoveredValue147));
            ((com.spire.presentation.packages.sprhfr)(recoveredValue146)).spr_uFE3C__u253B_((java.lang.String)(recoveredValue151), (java.lang.String)(recoveredValue121));
            recoveredValue153 = (com.spire.presentation.packages.sprhfr)(recoveredValue146);
            break joinrecoveredValue139;
         }
         }
         java.lang.String recoveredValue154 = "|``\u007fKi{iCimmc{]iaoj";
         java.lang.String recoveredValue155 = com.spire.presentation.packages.sprbye.spr_u2156__u201C_((java.lang.String)(recoveredValue154));
         com.spire.presentation.packages.sprhfr recoveredValue156 = ((com.spire.presentation.packages.sprhfr)(recoveredValue153)).spr_u2120__u253A_((java.lang.String)(recoveredValue155), (java.lang.String)(recoveredValue121));
         com.spire.presentation.packages.sprhfr recoveredValue157 = recoveredValue156;
         com.spire.presentation.packages.sprhfr recoveredValue165;
         joinrecoveredValue158: {
   if (recoveredValue156 != null) {
            recoveredValue165 = (com.spire.presentation.packages.sprhfr)(recoveredValue157);
            break joinrecoveredValue158;
         } else {
            java.lang.String recoveredValue160 = "emyrRdbdZdt`zvDdxbs";
            java.lang.String recoveredValue161 = com.spire.presentation.packages.sprtny.spr_u2156__u201C_((java.lang.String)(recoveredValue160));
            com.spire.presentation.packages.sprhfr recoveredValue162 = ((com.spire.presentation.packages.sprhfr)(recoveredValue153)).spr_u25A1__u253B_((java.lang.String)(recoveredValue161), (java.lang.String)(recoveredValue121));
            com.spire.presentation.packages.sprhfr recoveredValue163 = recoveredValue162;
            recoveredValue165 = (com.spire.presentation.packages.sprhfr)(recoveredValue163);
            break joinrecoveredValue158;
         }
         }
         java.lang.String recoveredValue166 = "val";
         java.lang.String recoveredValue167 = "1";
         ((com.spire.presentation.packages.sprhfr)(recoveredValue165)).spr_uFE3C__u253B_((java.lang.String)(recoveredValue166), (java.lang.String)(recoveredValue167));
         return;
      }
      com.spire.presentation.packages.sprfwba recoveredValue168 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u00B6_;
      if (recoveredValue168 == null) {
         return;
      } else {
         com.spire.presentation.packages.sprfwba recoveredValue169 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u00B6_;
         com.spire.presentation.packages.sprxbca recoveredValue170 = ((com.spire.presentation.packages.sprfwba)(recoveredValue169)).spr_u2031_;
         if (recoveredValue170 == null) {
            return;
         } else {
            com.spire.presentation.packages.sprfwba recoveredValue171 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u00B6_;
            com.spire.presentation.packages.sprxbca recoveredValue172 = ((com.spire.presentation.packages.sprfwba)(recoveredValue171)).spr_u2031_;
            com.spire.presentation.collections.ParagraphCollection recoveredValue173 = ((com.spire.presentation.packages.sprxbca)(recoveredValue172)).getParagraphs();
            int recoveredValue174 = ((com.spire.presentation.collections.ParagraphCollection)(recoveredValue173)).getCount();
            if (recoveredValue174 <= 0) {
               return;
            } else {
               com.spire.presentation.packages.sprfwba recoveredValue175 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u00B6_;
               com.spire.presentation.packages.sprxbca recoveredValue176 = ((com.spire.presentation.packages.sprfwba)(recoveredValue175)).spr_u2031_;
               com.spire.presentation.collections.ParagraphCollection recoveredValue177 = ((com.spire.presentation.packages.sprxbca)(recoveredValue176)).getParagraphs();
               com.spire.presentation.ParagraphEx recoveredValue178 = ((com.spire.presentation.collections.ParagraphCollection)(recoveredValue177)).get((int)(0));
               com.spire.presentation.collections.TextRangeCollection recoveredValue179 = ((com.spire.presentation.ParagraphEx)(recoveredValue178)).getTextRanges();
               com.spire.presentation.collections.TextRangeCollection recoveredValue180 = recoveredValue179;
               int recoveredValue181 = 0;
               int recoveredValue182 = (int)(recoveredValue181);
               int recoveredValue183 = (int)(0);
               looprecoveredValue184: while (true) {
                  int recoveredValue185 = ((com.spire.presentation.collections.TextRangeCollection)(recoveredValue180)).getCount();
                  if (recoveredValue183 >= recoveredValue185) {
                     return;
                  } else {
                     com.spire.presentation.PortionEx recoveredValue186 = ((com.spire.presentation.collections.TextRangeCollection)(recoveredValue180)).get((int)(recoveredValue182));
                     com.spire.presentation.Field recoveredValue187 = ((com.spire.presentation.PortionEx)(recoveredValue186)).getField();
                     if (recoveredValue187 == null) {
                        int recoveredValue188 = recoveredValue182 + (1);
                        int recoveredValue189 = (int)(recoveredValue188);
                        int recoveredValue190 = (int)(recoveredValue188);
                        recoveredValue182 = recoveredValue189;
                        recoveredValue183 = recoveredValue190;
                        continue looprecoveredValue184;
                     } else {
                        java.lang.String recoveredValue191 = "LMCD]IAOJ";
                        java.lang.String recoveredValue192 = com.spire.presentation.packages.sprbye.spr_u2156__u201C_((java.lang.String)(recoveredValue191));
                        com.spire.presentation.PortionEx recoveredValue193 = ((com.spire.presentation.collections.TextRangeCollection)(recoveredValue180)).get((int)(recoveredValue182));
                        com.spire.presentation.Field recoveredValue194 = ((com.spire.presentation.PortionEx)(recoveredValue193)).getField();
                        com.spire.presentation.FieldType recoveredValue195 = ((com.spire.presentation.Field)(recoveredValue194)).getType();
                        java.lang.String recoveredValue196 = ((com.spire.presentation.FieldType)(recoveredValue195)).spr_u2447__u2158_();
                        boolean recoveredValue197 = ((java.lang.String)(recoveredValue192)).equals((java.lang.Object)(recoveredValue196));
                        if ((recoveredValue197 ? 1 : 0) == 0) {
                           int recoveredValue198 = recoveredValue182 + (1);
                           int recoveredValue199 = (int)(recoveredValue198);
                           int recoveredValue200 = (int)(recoveredValue198);
                           recoveredValue182 = recoveredValue199;
                           recoveredValue183 = recoveredValue200;
                           continue looprecoveredValue184;
                        } else {
                           ((com.spire.presentation.collections.TextRangeCollection)(recoveredValue180)).removeAt((int)(recoveredValue182));
                           int recoveredValue201 = ((com.spire.presentation.collections.TextRangeCollection)(recoveredValue180)).getCount();
                           if (recoveredValue182 >= recoveredValue201) {
                              return;
                           } else {
                              java.lang.String recoveredValue202 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).getSeparator();
                              com.spire.presentation.PortionEx recoveredValue203 = ((com.spire.presentation.collections.TextRangeCollection)(recoveredValue180)).get((int)(recoveredValue182));
                              java.lang.String recoveredValue204 = ((com.spire.presentation.PortionEx)(recoveredValue203)).getText();
                              boolean recoveredValue205 = ((java.lang.String)(recoveredValue202)).equals((java.lang.Object)(recoveredValue204));
                              if (!((recoveredValue205 ? 1 : 0) == 0)) {
                                 ((com.spire.presentation.collections.TextRangeCollection)(recoveredValue180)).removeAt((int)(recoveredValue182));
                                 return;
                              }
                              return;
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }


   public ChartDataLabel(com.spire.presentation.charts.entity.ChartSeriesDataFormat arg0) throws java.lang.IllegalAccessException, java.lang.reflect.InvocationTargetException, java.lang.InstantiationException {
      java.lang.String recoveredValue0 = "http://schemas.openxmlformats.org/drawingml/2006/chart";
      java.lang.String recoveredValue1 = "";
      java.lang.String recoveredValue2 = "";
      super();
      this.spr_u2030_ = null;
      com.spire.presentation.TriState recoveredValue3 = com.spire.presentation.TriState.FALSE;
      this.spr_u2046_ = recoveredValue3;
      this.spr_u2019_ = java.lang.Float.intBitsToFloat(2143289344);
      this.spr_uFE3C_ = java.lang.Float.intBitsToFloat(2143289344);
      this.spr_u00AE_ = java.lang.Float.intBitsToFloat(2143289344);
      this.spr_uFE34_ = java.lang.Float.intBitsToFloat(2143289344);
      this.spr_uFEFF__u2014_ = java.lang.Float.intBitsToFloat(2143289344);
      com.spire.presentation.packages.sprphja recoveredValue5 = new com.spire.presentation.packages.sprphja();
      this.spr_u2022_ = recoveredValue5;
      com.spire.presentation.charts.DataLabelShapeType recoveredValue6 = com.spire.presentation.charts.DataLabelShapeType.None;
      this.spr_u232C_ = recoveredValue6;
      this.spr_u2122_ = ((0 & 1) != 0);
      this.spr_u00AC_ = arg0;
      this.spr_u2020_ = 0;
      com.spire.presentation.charts.ChartDataLabelPosition recoveredValue7 = com.spire.presentation.charts.ChartDataLabelPosition.getChartDataLabelPositionFromValue((long)(-1L));
      this.spr_u201D_ = recoveredValue7;
      this.spr_u2021_ = ((0 & 1) != 0);
      this.spr_u2042_ = ((0 & 1) != 0);
      this.spr_u2031_ = ((0 & 1) != 0);
      this.spr_u201C_ = ((0 & 1) != 0);
      this.spr_u2013_ = ((0 & 1) != 0);
      this.spr_u2026_ = ((0 & 1) != 0);
      this.spr_u222E_ = recoveredValue2;
      this.spr_u224B_ = ((1 & 1) != 0);
      this.spr_uFE3B_ = recoveredValue1;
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
         this.spr_u203B_ = recoveredValue23;
         
         break tryExitrecoveredValue20;
      } catch (java.lang.Exception recoveredValue25) {
         ((java.lang.Exception)(recoveredValue25)).printStackTrace();
         com.spire.presentation.packages.sprfwba recoveredValue27 = new com.spire.presentation.packages.sprfwba();
         this.spr_u00B6_ = recoveredValue27;
         com.spire.presentation.packages.sprfwba recoveredValue28 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u00B6_;
         com.spire.presentation.packages.sprxbca recoveredValue29 = ((com.spire.presentation.packages.sprfwba)(recoveredValue28)).spr_u2031_;
         com.spire.presentation.charts.entity.ChartSeriesDataFormat recoveredValue30 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u00AC_;
         com.spire.presentation.packages.sprebca recoveredValue31 = ((com.spire.presentation.charts.entity.ChartSeriesDataFormat)(recoveredValue30)).spr_u244A_;
         com.spire.presentation.ActiveSlide recoveredValue32 = ((com.spire.presentation.Shape)(recoveredValue31)).spr_u203B_;
         ((com.spire.presentation.packages.sprxbca)(recoveredValue29)).spr_u06E9_ = recoveredValue32;
         tryExitrecoveredValue33: {
   try {
            com.spire.presentation.packages.sprfwba recoveredValue34 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u00B6_;
            com.spire.presentation.packages.sprxbca recoveredValue35 = ((com.spire.presentation.packages.sprfwba)(recoveredValue34)).spr_u2031_;
            com.spire.presentation.collections.ParagraphCollection recoveredValue36 = ((com.spire.presentation.packages.sprxbca)(recoveredValue35)).getParagraphs();
            com.spire.presentation.ParagraphEx recoveredValue38 = new com.spire.presentation.ParagraphEx();
            int recoveredValue39 = ((com.spire.presentation.collections.ParagraphCollection)(recoveredValue36)).append((com.spire.presentation.ParagraphEx)(recoveredValue38));
            
            break tryExitrecoveredValue33;
         } catch (com.spire.presentation.DocumentEditException recoveredValue41) {
            ((com.spire.presentation.DocumentEditException)(recoveredValue41)).printStackTrace();
            com.spire.presentation.packages.sprxbca recoveredValue46 = new com.spire.presentation.packages.sprxbca((com.spire.presentation.ISlideComponent)((((com.spire.presentation.Shape)((((com.spire.presentation.charts.entity.ChartSeriesDataFormat)((((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u00AC_))).spr_u244A_))).spr_u203B_)));
            this.spr_u2018_ = recoveredValue46;
            try {
               com.spire.presentation.packages.sprxbca recoveredValue47 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u2018_;
               com.spire.presentation.collections.ParagraphCollection recoveredValue48 = ((com.spire.presentation.packages.sprxbca)(recoveredValue47)).getParagraphs();
               com.spire.presentation.ParagraphEx recoveredValue50 = new com.spire.presentation.ParagraphEx();
               int recoveredValue51 = ((com.spire.presentation.collections.ParagraphCollection)(recoveredValue48)).append((com.spire.presentation.ParagraphEx)(recoveredValue50));
               return;
            } catch (com.spire.presentation.DocumentEditException recoveredValue52) {
               ((com.spire.presentation.DocumentEditException)(recoveredValue52)).printStackTrace();
               return;
            } catch (java.lang.Exception recoveredValue53) {
               ((java.lang.Exception)(recoveredValue53)).printStackTrace();
               return;
            }
         } catch (java.lang.Exception recoveredValue54) {
            ((java.lang.Exception)(recoveredValue54)).printStackTrace();
            com.spire.presentation.packages.sprxbca recoveredValue59 = new com.spire.presentation.packages.sprxbca((com.spire.presentation.ISlideComponent)((((com.spire.presentation.Shape)((((com.spire.presentation.charts.entity.ChartSeriesDataFormat)((((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u00AC_))).spr_u244A_))).spr_u203B_)));
            this.spr_u2018_ = recoveredValue59;
            try {
               com.spire.presentation.packages.sprxbca recoveredValue60 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u2018_;
               com.spire.presentation.collections.ParagraphCollection recoveredValue61 = ((com.spire.presentation.packages.sprxbca)(recoveredValue60)).getParagraphs();
               com.spire.presentation.ParagraphEx recoveredValue63 = new com.spire.presentation.ParagraphEx();
               int recoveredValue64 = ((com.spire.presentation.collections.ParagraphCollection)(recoveredValue61)).append((com.spire.presentation.ParagraphEx)(recoveredValue63));
               return;
            } catch (com.spire.presentation.DocumentEditException recoveredValue65) {
               ((com.spire.presentation.DocumentEditException)(recoveredValue65)).printStackTrace();
               return;
            } catch (java.lang.Exception recoveredValue66) {
               ((java.lang.Exception)(recoveredValue66)).printStackTrace();
               return;
            }
         }
         }
         com.spire.presentation.packages.sprxbca recoveredValue71 = new com.spire.presentation.packages.sprxbca((com.spire.presentation.ISlideComponent)((((com.spire.presentation.Shape)((((com.spire.presentation.charts.entity.ChartSeriesDataFormat)((((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u00AC_))).spr_u244A_))).spr_u203B_)));
         this.spr_u2018_ = recoveredValue71;
         try {
            com.spire.presentation.packages.sprxbca recoveredValue72 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u2018_;
            com.spire.presentation.collections.ParagraphCollection recoveredValue73 = ((com.spire.presentation.packages.sprxbca)(recoveredValue72)).getParagraphs();
            com.spire.presentation.ParagraphEx recoveredValue75 = new com.spire.presentation.ParagraphEx();
            int recoveredValue76 = ((com.spire.presentation.collections.ParagraphCollection)(recoveredValue73)).append((com.spire.presentation.ParagraphEx)(recoveredValue75));
            return;
         } catch (com.spire.presentation.DocumentEditException recoveredValue77) {
            ((com.spire.presentation.DocumentEditException)(recoveredValue77)).printStackTrace();
            return;
         } catch (java.lang.Exception recoveredValue78) {
            ((java.lang.Exception)(recoveredValue78)).printStackTrace();
            return;
         }
      }
      }
      com.spire.presentation.packages.sprfwba recoveredValue80 = new com.spire.presentation.packages.sprfwba();
      this.spr_u00B6_ = recoveredValue80;
      com.spire.presentation.packages.sprfwba recoveredValue81 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u00B6_;
      com.spire.presentation.packages.sprxbca recoveredValue82 = ((com.spire.presentation.packages.sprfwba)(recoveredValue81)).spr_u2031_;
      com.spire.presentation.charts.entity.ChartSeriesDataFormat recoveredValue83 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u00AC_;
      com.spire.presentation.packages.sprebca recoveredValue84 = ((com.spire.presentation.charts.entity.ChartSeriesDataFormat)(recoveredValue83)).spr_u244A_;
      com.spire.presentation.ActiveSlide recoveredValue85 = ((com.spire.presentation.Shape)(recoveredValue84)).spr_u203B_;
      ((com.spire.presentation.packages.sprxbca)(recoveredValue82)).spr_u06E9_ = recoveredValue85;
      tryExitrecoveredValue86: {
try {
         com.spire.presentation.packages.sprfwba recoveredValue87 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u00B6_;
         com.spire.presentation.packages.sprxbca recoveredValue88 = ((com.spire.presentation.packages.sprfwba)(recoveredValue87)).spr_u2031_;
         com.spire.presentation.collections.ParagraphCollection recoveredValue89 = ((com.spire.presentation.packages.sprxbca)(recoveredValue88)).getParagraphs();
         com.spire.presentation.ParagraphEx recoveredValue91 = new com.spire.presentation.ParagraphEx();
         int recoveredValue92 = ((com.spire.presentation.collections.ParagraphCollection)(recoveredValue89)).append((com.spire.presentation.ParagraphEx)(recoveredValue91));
         
         break tryExitrecoveredValue86;
      } catch (com.spire.presentation.DocumentEditException recoveredValue94) {
         ((com.spire.presentation.DocumentEditException)(recoveredValue94)).printStackTrace();
         com.spire.presentation.packages.sprxbca recoveredValue99 = new com.spire.presentation.packages.sprxbca((com.spire.presentation.ISlideComponent)((((com.spire.presentation.Shape)((((com.spire.presentation.charts.entity.ChartSeriesDataFormat)((((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u00AC_))).spr_u244A_))).spr_u203B_)));
         this.spr_u2018_ = recoveredValue99;
         try {
            com.spire.presentation.packages.sprxbca recoveredValue100 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u2018_;
            com.spire.presentation.collections.ParagraphCollection recoveredValue101 = ((com.spire.presentation.packages.sprxbca)(recoveredValue100)).getParagraphs();
            com.spire.presentation.ParagraphEx recoveredValue103 = new com.spire.presentation.ParagraphEx();
            int recoveredValue104 = ((com.spire.presentation.collections.ParagraphCollection)(recoveredValue101)).append((com.spire.presentation.ParagraphEx)(recoveredValue103));
            return;
         } catch (com.spire.presentation.DocumentEditException recoveredValue105) {
            ((com.spire.presentation.DocumentEditException)(recoveredValue105)).printStackTrace();
            return;
         } catch (java.lang.Exception recoveredValue106) {
            ((java.lang.Exception)(recoveredValue106)).printStackTrace();
            return;
         }
      } catch (java.lang.Exception recoveredValue107) {
         ((java.lang.Exception)(recoveredValue107)).printStackTrace();
         com.spire.presentation.packages.sprxbca recoveredValue112 = new com.spire.presentation.packages.sprxbca((com.spire.presentation.ISlideComponent)((((com.spire.presentation.Shape)((((com.spire.presentation.charts.entity.ChartSeriesDataFormat)((((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u00AC_))).spr_u244A_))).spr_u203B_)));
         this.spr_u2018_ = recoveredValue112;
         try {
            com.spire.presentation.packages.sprxbca recoveredValue113 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u2018_;
            com.spire.presentation.collections.ParagraphCollection recoveredValue114 = ((com.spire.presentation.packages.sprxbca)(recoveredValue113)).getParagraphs();
            com.spire.presentation.ParagraphEx recoveredValue116 = new com.spire.presentation.ParagraphEx();
            int recoveredValue117 = ((com.spire.presentation.collections.ParagraphCollection)(recoveredValue114)).append((com.spire.presentation.ParagraphEx)(recoveredValue116));
            return;
         } catch (com.spire.presentation.DocumentEditException recoveredValue118) {
            ((com.spire.presentation.DocumentEditException)(recoveredValue118)).printStackTrace();
            return;
         } catch (java.lang.Exception recoveredValue119) {
            ((java.lang.Exception)(recoveredValue119)).printStackTrace();
            return;
         }
      }
      }
      com.spire.presentation.packages.sprxbca recoveredValue124 = new com.spire.presentation.packages.sprxbca((com.spire.presentation.ISlideComponent)((((com.spire.presentation.Shape)((((com.spire.presentation.charts.entity.ChartSeriesDataFormat)((((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u00AC_))).spr_u244A_))).spr_u203B_)));
      this.spr_u2018_ = recoveredValue124;
      try {
         com.spire.presentation.packages.sprxbca recoveredValue125 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u2018_;
         com.spire.presentation.collections.ParagraphCollection recoveredValue126 = ((com.spire.presentation.packages.sprxbca)(recoveredValue125)).getParagraphs();
         com.spire.presentation.ParagraphEx recoveredValue128 = new com.spire.presentation.ParagraphEx();
         int recoveredValue129 = ((com.spire.presentation.collections.ParagraphCollection)(recoveredValue126)).append((com.spire.presentation.ParagraphEx)(recoveredValue128));
         return;
      } catch (com.spire.presentation.DocumentEditException recoveredValue130) {
         ((com.spire.presentation.DocumentEditException)(recoveredValue130)).printStackTrace();
         return;
      } catch (java.lang.Exception recoveredValue131) {
         ((java.lang.Exception)(recoveredValue131)).printStackTrace();
         return;
      }
   }

   public ChartDataLabel(com.spire.presentation.charts.entity.ChartSeriesDataFormat arg0, com.spire.presentation.packages.spryaca arg1) {
      super();
      this.spr_u2030_ = null;
      com.spire.presentation.TriState recoveredValue0 = com.spire.presentation.TriState.FALSE;
      this.spr_u2046_ = recoveredValue0;
      this.spr_u2019_ = java.lang.Float.intBitsToFloat(2143289344);
      this.spr_uFE3C_ = java.lang.Float.intBitsToFloat(2143289344);
      this.spr_u00AE_ = java.lang.Float.intBitsToFloat(2143289344);
      this.spr_uFE34_ = java.lang.Float.intBitsToFloat(2143289344);
      this.spr_uFEFF__u2014_ = java.lang.Float.intBitsToFloat(2143289344);
      com.spire.presentation.packages.sprphja recoveredValue2 = new com.spire.presentation.packages.sprphja();
      this.spr_u2022_ = recoveredValue2;
      com.spire.presentation.charts.DataLabelShapeType recoveredValue3 = com.spire.presentation.charts.DataLabelShapeType.None;
      this.spr_u232C_ = recoveredValue3;
      this.spr_u2122_ = ((0 & 1) != 0);
      this.spr_u00AC_ = arg0;
      if (arg1 == null) {
         return;
      } else {
         com.spire.presentation.packages.sprzbca recoveredValue4 = ((com.spire.presentation.packages.spryaca)(arg1)).spr_u2021_;
         joinrecoveredValue5: {
   if (recoveredValue4 == null) {
            com.spire.presentation.charts.ChartDataLabelPosition recoveredValue6 = com.spire.presentation.charts.ChartDataLabelPosition.getChartDataLabelPositionFromValue((long)(-1L));
            this.spr_u201D_ = recoveredValue6;
            
            break joinrecoveredValue5;
         } else {
            com.spire.presentation.packages.sprzbca recoveredValue8 = ((com.spire.presentation.packages.spryaca)(arg1)).spr_u2021_;
            com.spire.presentation.charts.ChartDataLabelPosition recoveredValue9 = ((com.spire.presentation.packages.sprzbca)(recoveredValue8)).spr_u203C_;
            this.spr_u201D_ = recoveredValue9;
            
            break joinrecoveredValue5;
         }
         }
         com.spire.presentation.packages.sprpqba recoveredValue11 = ((com.spire.presentation.packages.spryaca)(arg1)).spr_u201C_;
         joinrecoveredValue12: {
   if (recoveredValue11 == null) {
            
            break joinrecoveredValue12;
         } else {
            com.spire.presentation.packages.sprpqba recoveredValue14 = ((com.spire.presentation.packages.spryaca)(arg1)).spr_u201C_;
            boolean recoveredValue15 = ((com.spire.presentation.packages.sprpqba)(recoveredValue14)).spr_u203C_;
            this.spr_u2031_ = recoveredValue15;
            
            break joinrecoveredValue12;
         }
         }
         com.spire.presentation.packages.sprpqba recoveredValue17 = ((com.spire.presentation.packages.spryaca)(arg1)).spr_u00AC_;
         joinrecoveredValue18: {
   if (recoveredValue17 == null) {
            
            break joinrecoveredValue18;
         } else {
            com.spire.presentation.packages.sprpqba recoveredValue20 = ((com.spire.presentation.packages.spryaca)(arg1)).spr_u00AC_;
            boolean recoveredValue21 = ((com.spire.presentation.packages.sprpqba)(recoveredValue20)).spr_u203C_;
            this.spr_u2026_ = recoveredValue21;
            
            break joinrecoveredValue18;
         }
         }
         com.spire.presentation.packages.sprpqba recoveredValue23 = ((com.spire.presentation.packages.spryaca)(arg1)).spr_u2023_;
         joinrecoveredValue24: {
   if (recoveredValue23 == null) {
            
            break joinrecoveredValue24;
         } else {
            com.spire.presentation.packages.sprpqba recoveredValue26 = ((com.spire.presentation.packages.spryaca)(arg1)).spr_u2023_;
            boolean recoveredValue27 = ((com.spire.presentation.packages.sprpqba)(recoveredValue26)).spr_u203C_;
            this.spr_u2042_ = recoveredValue27;
            
            break joinrecoveredValue24;
         }
         }
         com.spire.presentation.packages.sprpqba recoveredValue29 = ((com.spire.presentation.packages.spryaca)(arg1)).spr_u2018_;
         joinrecoveredValue30: {
   if (recoveredValue29 == null) {
            
            break joinrecoveredValue30;
         } else {
            com.spire.presentation.packages.sprpqba recoveredValue32 = ((com.spire.presentation.packages.spryaca)(arg1)).spr_u2018_;
            boolean recoveredValue33 = ((com.spire.presentation.packages.sprpqba)(recoveredValue32)).spr_u203C_;
            this.spr_u2013_ = recoveredValue33;
            
            break joinrecoveredValue30;
         }
         }
         com.spire.presentation.packages.sprpqba recoveredValue35 = ((com.spire.presentation.packages.spryaca)(arg1)).spr_u2019_;
         joinrecoveredValue36: {
   if (recoveredValue35 == null) {
            
            break joinrecoveredValue36;
         } else {
            com.spire.presentation.packages.sprpqba recoveredValue38 = ((com.spire.presentation.packages.spryaca)(arg1)).spr_u2019_;
            boolean recoveredValue39 = ((com.spire.presentation.packages.sprpqba)(recoveredValue38)).spr_u203C_;
            this.spr_u201C_ = recoveredValue39;
            
            break joinrecoveredValue36;
         }
         }
         com.spire.presentation.packages.sprpqba recoveredValue41 = ((com.spire.presentation.packages.spryaca)(arg1)).spr_u2031_;
         joinrecoveredValue42: {
   if (recoveredValue41 == null) {
            
            break joinrecoveredValue42;
         } else {
            com.spire.presentation.packages.sprpqba recoveredValue44 = ((com.spire.presentation.packages.spryaca)(arg1)).spr_u2031_;
            boolean recoveredValue45 = ((com.spire.presentation.packages.sprpqba)(recoveredValue44)).spr_u203C_;
            this.spr_u2021_ = recoveredValue45;
            
            break joinrecoveredValue42;
         }
         }
         com.spire.presentation.packages.sprqlba recoveredValue47 = ((com.spire.presentation.packages.spryaca)(arg1)).spr_uFE3B_;
         joinrecoveredValue48: {
   if (recoveredValue47 == null) {
            com.spire.presentation.charts.ChartType recoveredValue49 = ((com.spire.presentation.charts.entity.ChartSeriesDataFormat)(arg0)).getType();
            com.spire.presentation.charts.ChartType recoveredValue50 = com.spire.presentation.charts.ChartType.PIE;
            if (((java.lang.Object)(recoveredValue49)) == ((java.lang.Object)(recoveredValue50))) {
               boolean recoveredValue51 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u201C_;
               if ((recoveredValue51 ? 1 : 0) == 0) {
                  java.lang.String recoveredValue52 = ",";
                  this.spr_uFE3B_ = recoveredValue52;
                  
                  break joinrecoveredValue48;
               } else {
                  boolean recoveredValue54 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u2042_;
                  if ((recoveredValue54 ? 1 : 0) == 0) {
                     java.lang.String recoveredValue55 = ",";
                     this.spr_uFE3B_ = recoveredValue55;
                     
                     break joinrecoveredValue48;
                  } else {
                     boolean recoveredValue57 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u2026_;
                     if ((recoveredValue57 ? 1 : 0) != 0) {
                        java.lang.String recoveredValue58 = ",";
                        this.spr_uFE3B_ = recoveredValue58;
                        
                        break joinrecoveredValue48;
                     } else {
                        boolean recoveredValue60 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u2013_;
                        if ((recoveredValue60 ? 1 : 0) != 0) {
                           java.lang.String recoveredValue61 = ",";
                           this.spr_uFE3B_ = recoveredValue61;
                           
                           break joinrecoveredValue48;
                        } else {
                           
                           break joinrecoveredValue48;
                        }
                     }
                  }
               }
            } else {
               com.spire.presentation.charts.ChartType recoveredValue64 = ((com.spire.presentation.charts.entity.ChartSeriesDataFormat)(arg0)).getType();
               com.spire.presentation.charts.ChartType recoveredValue65 = com.spire.presentation.charts.ChartType.DOUGHNUT;
               if (((java.lang.Object)(recoveredValue64)) != ((java.lang.Object)(recoveredValue65))) {
                  java.lang.String recoveredValue66 = ",";
                  this.spr_uFE3B_ = recoveredValue66;
                  
                  break joinrecoveredValue48;
               } else {
                  boolean recoveredValue68 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u201C_;
                  if ((recoveredValue68 ? 1 : 0) == 0) {
                     java.lang.String recoveredValue69 = ",";
                     this.spr_uFE3B_ = recoveredValue69;
                     
                     break joinrecoveredValue48;
                  } else {
                     boolean recoveredValue71 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u2042_;
                     if ((recoveredValue71 ? 1 : 0) == 0) {
                        java.lang.String recoveredValue72 = ",";
                        this.spr_uFE3B_ = recoveredValue72;
                        
                        break joinrecoveredValue48;
                     } else {
                        boolean recoveredValue74 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u2026_;
                        if ((recoveredValue74 ? 1 : 0) != 0) {
                           java.lang.String recoveredValue75 = ",";
                           this.spr_uFE3B_ = recoveredValue75;
                           
                           break joinrecoveredValue48;
                        } else {
                           boolean recoveredValue77 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u2013_;
                           if ((recoveredValue77 ? 1 : 0) != 0) {
                              java.lang.String recoveredValue78 = ",";
                              this.spr_uFE3B_ = recoveredValue78;
                              
                              break joinrecoveredValue48;
                           } else {
                              
                              break joinrecoveredValue48;
                           }
                        }
                     }
                  }
               }
            }
         } else {
            com.spire.presentation.packages.sprqlba recoveredValue81 = ((com.spire.presentation.packages.spryaca)(arg1)).spr_uFE3B_;
            java.lang.String recoveredValue82 = ((com.spire.presentation.packages.sprqlba)(recoveredValue81)).spr_u2031_;
            this.spr_uFE3B_ = recoveredValue82;
            
            break joinrecoveredValue48;
         }
         }
         com.spire.presentation.packages.sprjyba recoveredValue84 = ((com.spire.presentation.packages.spryaca)(arg1)).spr_u00AE_;
         com.spire.presentation.TriState recoveredValue95;
         joinrecoveredValue85: {
   if (recoveredValue84 == null) {
            com.spire.presentation.TriState recoveredValue86 = com.spire.presentation.TriState.FALSE;
            recoveredValue95 = (com.spire.presentation.TriState)(recoveredValue86);
            break joinrecoveredValue85;
         } else {
            com.spire.presentation.packages.sprjyba recoveredValue88 = ((com.spire.presentation.packages.spryaca)(arg1)).spr_u00AE_;
            com.spire.presentation.TriState recoveredValue89 = ((com.spire.presentation.packages.sprjyba)(recoveredValue88)).spr_u201D_;
            com.spire.presentation.TriState recoveredValue90 = com.spire.presentation.TriState.TRUE;
            if (((java.lang.Object)(recoveredValue89)) != ((java.lang.Object)(recoveredValue90))) {
               com.spire.presentation.TriState recoveredValue91 = com.spire.presentation.TriState.FALSE;
               recoveredValue95 = (com.spire.presentation.TriState)(recoveredValue91);
               break joinrecoveredValue85;
            } else {
               com.spire.presentation.TriState recoveredValue93 = com.spire.presentation.TriState.TRUE;
               recoveredValue95 = (com.spire.presentation.TriState)(recoveredValue93);
               break joinrecoveredValue85;
            }
         }
         }
         this.spr_u2046_ = recoveredValue95;
         com.spire.presentation.packages.sprtpba recoveredValue96 = ((com.spire.presentation.packages.spryaca)(arg1)).spr_u203C_;
         java.lang.String recoveredValue103;
         joinrecoveredValue97: {
   if (recoveredValue96 == null) {
            java.lang.String recoveredValue98 = "";
            recoveredValue103 = (java.lang.String)(recoveredValue98);
            break joinrecoveredValue97;
         } else {
            com.spire.presentation.packages.sprtpba recoveredValue100 = ((com.spire.presentation.packages.spryaca)(arg1)).spr_u203C_;
            java.lang.String recoveredValue101 = ((com.spire.presentation.packages.sprtpba)(recoveredValue100)).spr_u203C_;
            recoveredValue103 = (java.lang.String)(recoveredValue101);
            break joinrecoveredValue97;
         }
         }
         this.spr_u222E_ = recoveredValue103;
         com.spire.presentation.packages.sprtpba recoveredValue104 = ((com.spire.presentation.packages.spryaca)(arg1)).spr_u203C_;
         int recoveredValue111;
         joinrecoveredValue105: {
   if (recoveredValue104 == null) {
            recoveredValue111 = (int)(1);
            break joinrecoveredValue105;
         } else {
            com.spire.presentation.packages.sprtpba recoveredValue107 = ((com.spire.presentation.packages.spryaca)(arg1)).spr_u203C_;
            boolean recoveredValue108 = ((com.spire.presentation.packages.sprtpba)(recoveredValue107)).spr_u2031_;
            if ((recoveredValue108 ? 1 : 0) == 0) {
               recoveredValue111 = (int)(0);
               break joinrecoveredValue105;
            } else {
               recoveredValue111 = (int)(1);
               break joinrecoveredValue105;
            }
         }
         }
         this.spr_u224B_ = ((recoveredValue111 & 1) != 0);
         com.spire.presentation.packages.sprdfca recoveredValue112 = ((com.spire.presentation.packages.spryaca)(arg1)).spr_u2013_;
         int recoveredValue118;
         joinrecoveredValue113: {
   if (recoveredValue112 == null) {
            recoveredValue118 = (int)(0);
            break joinrecoveredValue113;
         } else {
            com.spire.presentation.packages.sprdfca recoveredValue115 = ((com.spire.presentation.packages.spryaca)(arg1)).spr_u2013_;
            int recoveredValue116 = ((com.spire.presentation.packages.sprdfca)(recoveredValue115)).spr_u201D_;
            recoveredValue118 = (int)(recoveredValue116);
            break joinrecoveredValue113;
         }
         }
         this.spr_u2020_ = recoveredValue118;
         tryExitrecoveredValue119: {
   try {
            com.spire.presentation.charts.entity.ChartEffectFormat recoveredValue123 = new com.spire.presentation.charts.entity.ChartEffectFormat((com.spire.presentation.packages.sprhfr)((((com.spire.presentation.packages.spryaca)(arg1)).spr_u2026_)), (com.spire.presentation.packages.sprebca)((((com.spire.presentation.charts.entity.ChartSeriesDataFormat)(arg0)).spr_u244A_)));
            this.spr_u203B_ = recoveredValue123;
            
            break tryExitrecoveredValue119;
         } catch (java.lang.Exception recoveredValue125) {
            ((java.lang.Exception)(recoveredValue125)).printStackTrace();
            
            break tryExitrecoveredValue119;
         }
         }
         com.spire.presentation.packages.sprxbca recoveredValue127 = ((com.spire.presentation.packages.spryaca)(arg1)).spr_u00B6_;
         this.spr_u2018_ = recoveredValue127;
         com.spire.presentation.packages.sprfwba recoveredValue128 = ((com.spire.presentation.packages.spryaca)(arg1)).spr_u00A9_;
         this.spr_u00B6_ = recoveredValue128;
         com.spire.presentation.packages.sprfwba recoveredValue129 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u00B6_;
         if (recoveredValue129 == null) {
            com.spire.presentation.packages.sprfwba recoveredValue131 = new com.spire.presentation.packages.sprfwba();
            this.spr_u00B6_ = recoveredValue131;
            com.spire.presentation.packages.sprfwba recoveredValue132 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u00B6_;
            com.spire.presentation.packages.sprxbca recoveredValue133 = ((com.spire.presentation.packages.sprfwba)(recoveredValue132)).spr_u2031_;
            com.spire.presentation.charts.entity.ChartSeriesDataFormat recoveredValue134 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u00AC_;
            com.spire.presentation.packages.sprebca recoveredValue135 = ((com.spire.presentation.charts.entity.ChartSeriesDataFormat)(recoveredValue134)).spr_u244A_;
            com.spire.presentation.ActiveSlide recoveredValue136 = ((com.spire.presentation.Shape)(recoveredValue135)).spr_u203B_;
            ((com.spire.presentation.packages.sprxbca)(recoveredValue133)).spr_u06E9_ = recoveredValue136;
            tryExitrecoveredValue137: {
      try {
               com.spire.presentation.packages.sprfwba recoveredValue138 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u00B6_;
               com.spire.presentation.packages.sprxbca recoveredValue139 = ((com.spire.presentation.packages.sprfwba)(recoveredValue138)).spr_u2031_;
               com.spire.presentation.collections.ParagraphCollection recoveredValue140 = ((com.spire.presentation.packages.sprxbca)(recoveredValue139)).getParagraphs();
               com.spire.presentation.ParagraphEx recoveredValue142 = new com.spire.presentation.ParagraphEx();
               int recoveredValue143 = ((com.spire.presentation.collections.ParagraphCollection)(recoveredValue140)).append((com.spire.presentation.ParagraphEx)(recoveredValue142));
               
               break tryExitrecoveredValue137;
            } catch (com.spire.presentation.DocumentEditException recoveredValue145) {
               ((com.spire.presentation.DocumentEditException)(recoveredValue145)).printStackTrace();
               
               break tryExitrecoveredValue137;
            } catch (java.lang.Exception recoveredValue147) {
               ((java.lang.Exception)(recoveredValue147)).printStackTrace();
               
               break tryExitrecoveredValue137;
            }
            }
            com.spire.presentation.packages.sprqeca recoveredValue149 = ((com.spire.presentation.packages.spryaca)(arg1)).spr_u00A7_;
            joinrecoveredValue150: {
      if (recoveredValue149 == null) {
               
               break joinrecoveredValue150;
            } else {
               com.spire.presentation.packages.sprqeca recoveredValue152 = ((com.spire.presentation.packages.spryaca)(arg1)).spr_u00A7_;
               com.spire.presentation.packages.sprptba recoveredValue153 = ((com.spire.presentation.packages.sprqeca)(recoveredValue152)).spr_u201D_;
               if (recoveredValue153 == null) {
                  
                  break joinrecoveredValue150;
               } else {
                  com.spire.presentation.packages.sprqeca recoveredValue155 = ((com.spire.presentation.packages.spryaca)(arg1)).spr_u00A7_;
                  com.spire.presentation.packages.sprptba recoveredValue156 = ((com.spire.presentation.packages.sprqeca)(recoveredValue155)).spr_u201D_;
                  com.spire.presentation.packages.sprzhca recoveredValue157 = ((com.spire.presentation.packages.sprptba)(recoveredValue156)).spr_u00A9_;
                  float recoveredValue158 = ((com.spire.presentation.packages.sprzhca)(recoveredValue157)).spr_u203C_;
                  this.spr_uFE34_ = recoveredValue158;
                  com.spire.presentation.packages.sprqeca recoveredValue159 = ((com.spire.presentation.packages.spryaca)(arg1)).spr_u00A7_;
                  com.spire.presentation.packages.sprptba recoveredValue160 = ((com.spire.presentation.packages.sprqeca)(recoveredValue159)).spr_u201D_;
                  com.spire.presentation.packages.sprzhca recoveredValue161 = ((com.spire.presentation.packages.sprptba)(recoveredValue160)).spr_u2018_;
                  float recoveredValue162 = ((com.spire.presentation.packages.sprzhca)(recoveredValue161)).spr_u203C_;
                  this.spr_uFEFF__u2014_ = recoveredValue162;
                  com.spire.presentation.packages.sprqeca recoveredValue163 = ((com.spire.presentation.packages.spryaca)(arg1)).spr_u00A7_;
                  com.spire.presentation.packages.sprptba recoveredValue164 = ((com.spire.presentation.packages.sprqeca)(recoveredValue163)).spr_u201D_;
                  com.spire.presentation.packages.sprzhca recoveredValue165 = ((com.spire.presentation.packages.sprptba)(recoveredValue164)).spr_u201C_;
                  float recoveredValue166 = ((com.spire.presentation.packages.sprzhca)(recoveredValue165)).spr_u203C_;
                  this.spr_uFE3C_ = recoveredValue166;
                  com.spire.presentation.packages.sprqeca recoveredValue167 = ((com.spire.presentation.packages.spryaca)(arg1)).spr_u00A7_;
                  com.spire.presentation.packages.sprptba recoveredValue168 = ((com.spire.presentation.packages.sprqeca)(recoveredValue167)).spr_u201D_;
                  com.spire.presentation.packages.sprzhca recoveredValue169 = ((com.spire.presentation.packages.sprptba)(recoveredValue168)).spr_u2019_;
                  float recoveredValue170 = ((com.spire.presentation.packages.sprzhca)(recoveredValue169)).spr_u203C_;
                  this.spr_u00AE_ = recoveredValue170;
                  
                  break joinrecoveredValue150;
               }
            }
            }
            com.spire.presentation.packages.sprhfr recoveredValue172 = ((com.spire.presentation.packages.spryaca)(arg1)).spr_uFEFF__u2014_;
            if (recoveredValue172 == null) {
               com.spire.presentation.charts.DataLabelShapeType recoveredValue173 = ((com.spire.presentation.packages.spryaca)(arg1)).spr_u2046_;
               com.spire.presentation.charts.DataLabelShapeType recoveredValue174 = com.spire.presentation.charts.DataLabelShapeType.None;
               joinrecoveredValue175: {
         if (((java.lang.Object)(recoveredValue173)) == ((java.lang.Object)(recoveredValue174))) {
                  
                  break joinrecoveredValue175;
               } else {
                  com.spire.presentation.charts.DataLabelShapeType recoveredValue177 = ((com.spire.presentation.packages.spryaca)(arg1)).spr_u2046_;
                  this.spr_u232C_ = recoveredValue177;
                  com.spire.presentation.packages.sprepr recoveredValue178 = ((com.spire.presentation.packages.spryaca)(arg1)).spr_uFE3C_;
                  this.spr_u00A9_ = recoveredValue178;
                  
                  break joinrecoveredValue175;
               }
               }
               return;
            } else {
               com.spire.presentation.packages.sprhfr recoveredValue180 = ((com.spire.presentation.packages.spryaca)(arg1)).spr_uFEFF__u2014_;
               this.spr_u00A7_ = recoveredValue180;
               com.spire.presentation.packages.sprhfr recoveredValue181 = ((com.spire.presentation.packages.spryaca)(arg1)).spr_uFEFF__u2014_;
               com.spire.presentation.packages.sprnxga recoveredValue182 = ((com.spire.presentation.packages.sprhfr)(recoveredValue181)).spr_u25CF__u253A_();
               java.util.Iterator recoveredValue183 = ((java.lang.Iterable)(recoveredValue182)).iterator();
               java.util.Iterator recoveredValue184 = recoveredValue183;
               looprecoveredValue185: while (true) {
                  boolean recoveredValue186 = ((java.util.Iterator)(recoveredValue184)).hasNext();
                  if ((recoveredValue186 ? 1 : 0) == 0) {
                     com.spire.presentation.charts.DataLabelShapeType recoveredValue187 = ((com.spire.presentation.packages.spryaca)(arg1)).spr_u2046_;
                     com.spire.presentation.charts.DataLabelShapeType recoveredValue188 = com.spire.presentation.charts.DataLabelShapeType.None;
                     joinrecoveredValue189: {
               if (((java.lang.Object)(recoveredValue187)) == ((java.lang.Object)(recoveredValue188))) {
                        
                        break joinrecoveredValue189;
                     } else {
                        com.spire.presentation.charts.DataLabelShapeType recoveredValue191 = ((com.spire.presentation.packages.spryaca)(arg1)).spr_u2046_;
                        this.spr_u232C_ = recoveredValue191;
                        com.spire.presentation.packages.sprepr recoveredValue192 = ((com.spire.presentation.packages.spryaca)(arg1)).spr_uFE3C_;
                        this.spr_u00A9_ = recoveredValue192;
                        
                        break joinrecoveredValue189;
                     }
                     }
                     return;
                  } else {
                     java.lang.Object recoveredValue194 = ((java.util.Iterator)(recoveredValue184)).next();
                     com.spire.presentation.packages.sprhfr recoveredValue195 = (com.spire.presentation.packages.sprhfr)((java.lang.Object)(recoveredValue194));
                     com.spire.presentation.packages.sprhfr recoveredValue196 = recoveredValue195;
                     java.lang.String recoveredValue197 = ((com.spire.presentation.packages.sprhfr)(recoveredValue195)).spr_u232D__uFEFF__u2014_();
                     java.lang.String recoveredValue198 = "l2jp{";
                     java.lang.String recoveredValue199 = com.spire.presentation.packages.sprbye.spr_u2156__u201C_((java.lang.String)(recoveredValue198));
                     boolean recoveredValue200 = ((java.lang.String)(recoveredValue197)).equals((java.lang.Object)(recoveredValue199));
                     if ((recoveredValue200 ? 1 : 0) == 0) {
                        continue looprecoveredValue185;
                     } else {
                        int recoveredValue201 = 0;
                        int recoveredValue202 = (int)(recoveredValue201);
                        int recoveredValue203 = (int)(0);
                        looprecoveredValue204: while (true) {
                           com.spire.presentation.packages.sprnxga recoveredValue205 = ((com.spire.presentation.packages.sprhfr)(recoveredValue196)).spr_u25CF__u253A_();
                           int recoveredValue206 = ((com.spire.presentation.packages.sprnxga)(recoveredValue205)).spr_u2593__u00AC_();
                           if (recoveredValue203 >= recoveredValue206) {
                              continue looprecoveredValue185;
                           } else {
                              com.spire.presentation.packages.sprnxga recoveredValue207 = ((com.spire.presentation.packages.sprhfr)(recoveredValue196)).spr_u25CF__u253A_();
                              com.spire.presentation.packages.sprkgr recoveredValue208 = ((com.spire.presentation.packages.sprnxga)(recoveredValue207)).spr_u25A6__uFE3B__uFEFF__u2014_((int)(recoveredValue202));
                              boolean recoveredValue209 = ((java.lang.Object)(recoveredValue208) instanceof com.spire.presentation.packages.sprhfr);
                              if ((recoveredValue209 ? 1 : 0) == 0) {
                                 int recoveredValue210 = recoveredValue202 + (1);
                                 int recoveredValue211 = (int)(recoveredValue210);
                                 int recoveredValue212 = (int)(recoveredValue210);
                                 recoveredValue202 = recoveredValue211;
                                 recoveredValue203 = recoveredValue212;
                                 continue looprecoveredValue204;
                              } else {
                                 com.spire.presentation.packages.sprnxga recoveredValue213 = ((com.spire.presentation.packages.sprhfr)(recoveredValue196)).spr_u25CF__u253A_();
                                 com.spire.presentation.packages.sprkgr recoveredValue214 = ((com.spire.presentation.packages.sprnxga)(recoveredValue213)).spr_u25A6__uFE3B__uFEFF__u2014_((int)(recoveredValue202));
                                 com.spire.presentation.packages.sprhfr recoveredValue215 = (com.spire.presentation.packages.sprhfr)((java.lang.Object)(recoveredValue214));
                                 com.spire.presentation.packages.sprhfr recoveredValue216 = recoveredValue215;
                                 java.lang.String recoveredValue217 = ((com.spire.presentation.packages.sprhfr)(recoveredValue215)).spr_u232D__uFEFF__u2014_();
                                 java.lang.String recoveredValue218 = "f'0,iw|ypb";
                                 java.lang.String recoveredValue219 = com.spire.presentation.packages.sprtny.spr_u2156__u201C_((java.lang.String)(recoveredValue218));
                                 boolean recoveredValue220 = ((java.lang.String)(recoveredValue217)).equals((java.lang.Object)(recoveredValue219));
                                 if ((recoveredValue220 ? 1 : 0) == 0) {
                                    int recoveredValue221 = recoveredValue202 + (1);
                                    int recoveredValue222 = (int)(recoveredValue221);
                                    int recoveredValue223 = (int)(recoveredValue221);
                                    recoveredValue202 = recoveredValue222;
                                    recoveredValue203 = recoveredValue223;
                                    continue looprecoveredValue204;
                                 } else {
                                    com.spire.presentation.packages.sprnxga recoveredValue224 = ((com.spire.presentation.packages.sprhfr)(recoveredValue216)).spr_u25CF__u253A_();
                                    java.util.Iterator recoveredValue225 = ((java.lang.Iterable)(recoveredValue224)).iterator();
                                    java.util.Iterator recoveredValue226 = recoveredValue225;
                                    looprecoveredValue227: while (true) {
                                       boolean recoveredValue228 = ((java.util.Iterator)(recoveredValue226)).hasNext();
                                       if ((recoveredValue228 ? 1 : 0) == 0) {
                                          int recoveredValue229 = recoveredValue202 + (1);
                                          int recoveredValue230 = (int)(recoveredValue229);
                                          int recoveredValue231 = (int)(recoveredValue229);
                                          recoveredValue202 = recoveredValue230;
                                          recoveredValue203 = recoveredValue231;
                                          continue looprecoveredValue204;
                                       } else {
                                          java.lang.Object recoveredValue232 = ((java.util.Iterator)(recoveredValue226)).next();
                                          com.spire.presentation.packages.sprhfr recoveredValue233 = (com.spire.presentation.packages.sprhfr)((java.lang.Object)(recoveredValue232));
                                          com.spire.presentation.packages.sprhfr recoveredValue234 = recoveredValue233;
                                          java.lang.String recoveredValue235 = ((com.spire.presentation.packages.sprhfr)(recoveredValue233)).spr_u232D__uFEFF__u2014_();
                                          java.lang.String recoveredValue236 = "k5enfzicDnq`}{";
                                          java.lang.String recoveredValue237 = com.spire.presentation.packages.sprbye.spr_u2156__u201C_((java.lang.String)(recoveredValue236));
                                          boolean recoveredValue238 = ((java.lang.String)(recoveredValue235)).equals((java.lang.Object)(recoveredValue237));
                                          if ((recoveredValue238 ? 1 : 0) == 0) {
                                             continue looprecoveredValue227;
                                          } else {
                                             com.spire.presentation.packages.sprnxga recoveredValue239 = ((com.spire.presentation.packages.sprhfr)(recoveredValue234)).spr_u25CF__u253A_();
                                             java.util.Iterator recoveredValue240 = ((java.lang.Iterable)(recoveredValue239)).iterator();
                                             java.util.Iterator recoveredValue241 = recoveredValue240;
                                             looprecoveredValue242: while (true) {
                                                boolean recoveredValue243 = ((java.util.Iterator)(recoveredValue241)).hasNext();
                                                if ((recoveredValue243 ? 1 : 0) == 0) {
                                                   continue looprecoveredValue227;
                                                } else {
                                                   java.lang.Object recoveredValue244 = ((java.util.Iterator)(recoveredValue241)).next();
                                                   com.spire.presentation.packages.sprhfr recoveredValue245 = (com.spire.presentation.packages.sprhfr)((java.lang.Object)(recoveredValue244));
                                                   com.spire.presentation.packages.sprhfr recoveredValue246 = recoveredValue245;
                                                   java.lang.String recoveredValue247 = ((com.spire.presentation.packages.sprhfr)(recoveredValue245)).spr_u232D__uFEFF__u2014_();
                                                   java.lang.String recoveredValue248 = "u?a";
                                                   java.lang.String recoveredValue249 = com.spire.presentation.packages.sprtny.spr_u2156__u201C_((java.lang.String)(recoveredValue248));
                                                   boolean recoveredValue250 = ((java.lang.String)(recoveredValue247)).equals((java.lang.Object)(recoveredValue249));
                                                   joinrecoveredValue251: {
                                             if ((recoveredValue250 ? 1 : 0) == 0) {
                                                      
                                                      break joinrecoveredValue251;
                                                   } else {
                                                      com.spire.presentation.packages.sprphja recoveredValue253 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u2022_;
                                                      com.spire.presentation.packages.sprntga recoveredValue254 = ((com.spire.presentation.packages.sprhfr)(recoveredValue246)).spr_u2042_();
                                                      com.spire.presentation.packages.sprsuga recoveredValue255 = ((com.spire.presentation.packages.sprntga)(recoveredValue254)).spr_u25A6__uFE3B__uFEFF__u2014_((int)(0));
                                                      java.lang.String recoveredValue256 = ((com.spire.presentation.packages.sprsuga)(recoveredValue255)).spr_u2540_();
                                                      float recoveredValue257 = java.lang.Float.parseFloat((java.lang.String)(recoveredValue256));
                                                      ((com.spire.presentation.packages.sprphja)(recoveredValue253)).spr_u2339__u00AC_((float)(recoveredValue257));
                                                      
                                                      break joinrecoveredValue251;
                                                   }
                                                   }
                                                   java.lang.String recoveredValue259 = ((com.spire.presentation.packages.sprhfr)(recoveredValue246)).spr_u232D__uFEFF__u2014_();
                                                   java.lang.String recoveredValue260 = "l2g";
                                                   java.lang.String recoveredValue261 = com.spire.presentation.packages.sprbye.spr_u2156__u201C_((java.lang.String)(recoveredValue260));
                                                   boolean recoveredValue262 = ((java.lang.String)(recoveredValue259)).equals((java.lang.Object)(recoveredValue261));
                                                   if ((recoveredValue262 ? 1 : 0) == 0) {
                                                      continue looprecoveredValue242;
                                                   } else {
                                                      com.spire.presentation.packages.sprphja recoveredValue263 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u2022_;
                                                      com.spire.presentation.packages.sprntga recoveredValue264 = ((com.spire.presentation.packages.sprhfr)(recoveredValue246)).spr_u2042_();
                                                      com.spire.presentation.packages.sprsuga recoveredValue265 = ((com.spire.presentation.packages.sprntga)(recoveredValue264)).spr_u25A6__uFE3B__uFEFF__u2014_((int)(0));
                                                      java.lang.String recoveredValue266 = ((com.spire.presentation.packages.sprsuga)(recoveredValue265)).spr_u2540_();
                                                      float recoveredValue267 = java.lang.Float.parseFloat((java.lang.String)(recoveredValue266));
                                                      ((com.spire.presentation.packages.sprphja)(recoveredValue263)).spr_u2581__u2539_((float)(recoveredValue267));
                                                      continue looprecoveredValue242;
                                                   }
                                                }
                                             }
                                          }
                                       }
                                    }
                                 }
                              }
                           }
                        }
                     }
                  }
               }
            }
         } else {
            com.spire.presentation.packages.sprfwba recoveredValue268 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u00B6_;
            com.spire.presentation.packages.sprxbca recoveredValue269 = ((com.spire.presentation.packages.sprfwba)(recoveredValue268)).spr_u2031_;
            if (recoveredValue269 == null) {
               com.spire.presentation.packages.sprfwba recoveredValue271 = new com.spire.presentation.packages.sprfwba();
               this.spr_u00B6_ = recoveredValue271;
               com.spire.presentation.packages.sprfwba recoveredValue272 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u00B6_;
               com.spire.presentation.packages.sprxbca recoveredValue273 = ((com.spire.presentation.packages.sprfwba)(recoveredValue272)).spr_u2031_;
               com.spire.presentation.charts.entity.ChartSeriesDataFormat recoveredValue274 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u00AC_;
               com.spire.presentation.packages.sprebca recoveredValue275 = ((com.spire.presentation.charts.entity.ChartSeriesDataFormat)(recoveredValue274)).spr_u244A_;
               com.spire.presentation.ActiveSlide recoveredValue276 = ((com.spire.presentation.Shape)(recoveredValue275)).spr_u203B_;
               ((com.spire.presentation.packages.sprxbca)(recoveredValue273)).spr_u06E9_ = recoveredValue276;
               tryExitrecoveredValue277: {
         try {
                  com.spire.presentation.packages.sprfwba recoveredValue278 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u00B6_;
                  com.spire.presentation.packages.sprxbca recoveredValue279 = ((com.spire.presentation.packages.sprfwba)(recoveredValue278)).spr_u2031_;
                  com.spire.presentation.collections.ParagraphCollection recoveredValue280 = ((com.spire.presentation.packages.sprxbca)(recoveredValue279)).getParagraphs();
                  com.spire.presentation.ParagraphEx recoveredValue282 = new com.spire.presentation.ParagraphEx();
                  int recoveredValue283 = ((com.spire.presentation.collections.ParagraphCollection)(recoveredValue280)).append((com.spire.presentation.ParagraphEx)(recoveredValue282));
                  
                  break tryExitrecoveredValue277;
               } catch (com.spire.presentation.DocumentEditException recoveredValue285) {
                  ((com.spire.presentation.DocumentEditException)(recoveredValue285)).printStackTrace();
                  
                  break tryExitrecoveredValue277;
               } catch (java.lang.Exception recoveredValue287) {
                  ((java.lang.Exception)(recoveredValue287)).printStackTrace();
                  
                  break tryExitrecoveredValue277;
               }
               }
               com.spire.presentation.packages.sprqeca recoveredValue289 = ((com.spire.presentation.packages.spryaca)(arg1)).spr_u00A7_;
               joinrecoveredValue290: {
         if (recoveredValue289 == null) {
                  
                  break joinrecoveredValue290;
               } else {
                  com.spire.presentation.packages.sprqeca recoveredValue292 = ((com.spire.presentation.packages.spryaca)(arg1)).spr_u00A7_;
                  com.spire.presentation.packages.sprptba recoveredValue293 = ((com.spire.presentation.packages.sprqeca)(recoveredValue292)).spr_u201D_;
                  if (recoveredValue293 == null) {
                     
                     break joinrecoveredValue290;
                  } else {
                     com.spire.presentation.packages.sprqeca recoveredValue295 = ((com.spire.presentation.packages.spryaca)(arg1)).spr_u00A7_;
                     com.spire.presentation.packages.sprptba recoveredValue296 = ((com.spire.presentation.packages.sprqeca)(recoveredValue295)).spr_u201D_;
                     com.spire.presentation.packages.sprzhca recoveredValue297 = ((com.spire.presentation.packages.sprptba)(recoveredValue296)).spr_u00A9_;
                     float recoveredValue298 = ((com.spire.presentation.packages.sprzhca)(recoveredValue297)).spr_u203C_;
                     this.spr_uFE34_ = recoveredValue298;
                     com.spire.presentation.packages.sprqeca recoveredValue299 = ((com.spire.presentation.packages.spryaca)(arg1)).spr_u00A7_;
                     com.spire.presentation.packages.sprptba recoveredValue300 = ((com.spire.presentation.packages.sprqeca)(recoveredValue299)).spr_u201D_;
                     com.spire.presentation.packages.sprzhca recoveredValue301 = ((com.spire.presentation.packages.sprptba)(recoveredValue300)).spr_u2018_;
                     float recoveredValue302 = ((com.spire.presentation.packages.sprzhca)(recoveredValue301)).spr_u203C_;
                     this.spr_uFEFF__u2014_ = recoveredValue302;
                     com.spire.presentation.packages.sprqeca recoveredValue303 = ((com.spire.presentation.packages.spryaca)(arg1)).spr_u00A7_;
                     com.spire.presentation.packages.sprptba recoveredValue304 = ((com.spire.presentation.packages.sprqeca)(recoveredValue303)).spr_u201D_;
                     com.spire.presentation.packages.sprzhca recoveredValue305 = ((com.spire.presentation.packages.sprptba)(recoveredValue304)).spr_u201C_;
                     float recoveredValue306 = ((com.spire.presentation.packages.sprzhca)(recoveredValue305)).spr_u203C_;
                     this.spr_uFE3C_ = recoveredValue306;
                     com.spire.presentation.packages.sprqeca recoveredValue307 = ((com.spire.presentation.packages.spryaca)(arg1)).spr_u00A7_;
                     com.spire.presentation.packages.sprptba recoveredValue308 = ((com.spire.presentation.packages.sprqeca)(recoveredValue307)).spr_u201D_;
                     com.spire.presentation.packages.sprzhca recoveredValue309 = ((com.spire.presentation.packages.sprptba)(recoveredValue308)).spr_u2019_;
                     float recoveredValue310 = ((com.spire.presentation.packages.sprzhca)(recoveredValue309)).spr_u203C_;
                     this.spr_u00AE_ = recoveredValue310;
                     
                     break joinrecoveredValue290;
                  }
               }
               }
               com.spire.presentation.packages.sprhfr recoveredValue312 = ((com.spire.presentation.packages.spryaca)(arg1)).spr_uFEFF__u2014_;
               if (recoveredValue312 == null) {
                  com.spire.presentation.charts.DataLabelShapeType recoveredValue313 = ((com.spire.presentation.packages.spryaca)(arg1)).spr_u2046_;
                  com.spire.presentation.charts.DataLabelShapeType recoveredValue314 = com.spire.presentation.charts.DataLabelShapeType.None;
                  joinrecoveredValue315: {
            if (((java.lang.Object)(recoveredValue313)) == ((java.lang.Object)(recoveredValue314))) {
                     
                     break joinrecoveredValue315;
                  } else {
                     com.spire.presentation.charts.DataLabelShapeType recoveredValue317 = ((com.spire.presentation.packages.spryaca)(arg1)).spr_u2046_;
                     this.spr_u232C_ = recoveredValue317;
                     com.spire.presentation.packages.sprepr recoveredValue318 = ((com.spire.presentation.packages.spryaca)(arg1)).spr_uFE3C_;
                     this.spr_u00A9_ = recoveredValue318;
                     
                     break joinrecoveredValue315;
                  }
                  }
                  return;
               } else {
                  com.spire.presentation.packages.sprhfr recoveredValue320 = ((com.spire.presentation.packages.spryaca)(arg1)).spr_uFEFF__u2014_;
                  this.spr_u00A7_ = recoveredValue320;
                  com.spire.presentation.packages.sprhfr recoveredValue321 = ((com.spire.presentation.packages.spryaca)(arg1)).spr_uFEFF__u2014_;
                  com.spire.presentation.packages.sprnxga recoveredValue322 = ((com.spire.presentation.packages.sprhfr)(recoveredValue321)).spr_u25CF__u253A_();
                  java.util.Iterator recoveredValue323 = ((java.lang.Iterable)(recoveredValue322)).iterator();
                  java.util.Iterator recoveredValue324 = recoveredValue323;
                  looprecoveredValue325: while (true) {
                     boolean recoveredValue326 = ((java.util.Iterator)(recoveredValue324)).hasNext();
                     if ((recoveredValue326 ? 1 : 0) == 0) {
                        com.spire.presentation.charts.DataLabelShapeType recoveredValue327 = ((com.spire.presentation.packages.spryaca)(arg1)).spr_u2046_;
                        com.spire.presentation.charts.DataLabelShapeType recoveredValue328 = com.spire.presentation.charts.DataLabelShapeType.None;
                        joinrecoveredValue329: {
                  if (((java.lang.Object)(recoveredValue327)) == ((java.lang.Object)(recoveredValue328))) {
                           
                           break joinrecoveredValue329;
                        } else {
                           com.spire.presentation.charts.DataLabelShapeType recoveredValue331 = ((com.spire.presentation.packages.spryaca)(arg1)).spr_u2046_;
                           this.spr_u232C_ = recoveredValue331;
                           com.spire.presentation.packages.sprepr recoveredValue332 = ((com.spire.presentation.packages.spryaca)(arg1)).spr_uFE3C_;
                           this.spr_u00A9_ = recoveredValue332;
                           
                           break joinrecoveredValue329;
                        }
                        }
                        return;
                     } else {
                        java.lang.Object recoveredValue334 = ((java.util.Iterator)(recoveredValue324)).next();
                        com.spire.presentation.packages.sprhfr recoveredValue335 = (com.spire.presentation.packages.sprhfr)((java.lang.Object)(recoveredValue334));
                        com.spire.presentation.packages.sprhfr recoveredValue336 = recoveredValue335;
                        java.lang.String recoveredValue337 = ((com.spire.presentation.packages.sprhfr)(recoveredValue335)).spr_u232D__uFEFF__u2014_();
                        java.lang.String recoveredValue338 = "l2jp{";
                        java.lang.String recoveredValue339 = com.spire.presentation.packages.sprbye.spr_u2156__u201C_((java.lang.String)(recoveredValue338));
                        boolean recoveredValue340 = ((java.lang.String)(recoveredValue337)).equals((java.lang.Object)(recoveredValue339));
                        if ((recoveredValue340 ? 1 : 0) == 0) {
                           continue looprecoveredValue325;
                        } else {
                           int recoveredValue341 = 0;
                           int recoveredValue342 = (int)(recoveredValue341);
                           int recoveredValue343 = (int)(0);
                           looprecoveredValue344: while (true) {
                              com.spire.presentation.packages.sprnxga recoveredValue345 = ((com.spire.presentation.packages.sprhfr)(recoveredValue336)).spr_u25CF__u253A_();
                              int recoveredValue346 = ((com.spire.presentation.packages.sprnxga)(recoveredValue345)).spr_u2593__u00AC_();
                              if (recoveredValue343 >= recoveredValue346) {
                                 continue looprecoveredValue325;
                              } else {
                                 com.spire.presentation.packages.sprnxga recoveredValue347 = ((com.spire.presentation.packages.sprhfr)(recoveredValue336)).spr_u25CF__u253A_();
                                 com.spire.presentation.packages.sprkgr recoveredValue348 = ((com.spire.presentation.packages.sprnxga)(recoveredValue347)).spr_u25A6__uFE3B__uFEFF__u2014_((int)(recoveredValue342));
                                 boolean recoveredValue349 = ((java.lang.Object)(recoveredValue348) instanceof com.spire.presentation.packages.sprhfr);
                                 if ((recoveredValue349 ? 1 : 0) == 0) {
                                    int recoveredValue350 = recoveredValue342 + (1);
                                    int recoveredValue351 = (int)(recoveredValue350);
                                    int recoveredValue352 = (int)(recoveredValue350);
                                    recoveredValue342 = recoveredValue351;
                                    recoveredValue343 = recoveredValue352;
                                    continue looprecoveredValue344;
                                 } else {
                                    com.spire.presentation.packages.sprnxga recoveredValue353 = ((com.spire.presentation.packages.sprhfr)(recoveredValue336)).spr_u25CF__u253A_();
                                    com.spire.presentation.packages.sprkgr recoveredValue354 = ((com.spire.presentation.packages.sprnxga)(recoveredValue353)).spr_u25A6__uFE3B__uFEFF__u2014_((int)(recoveredValue342));
                                    com.spire.presentation.packages.sprhfr recoveredValue355 = (com.spire.presentation.packages.sprhfr)((java.lang.Object)(recoveredValue354));
                                    com.spire.presentation.packages.sprhfr recoveredValue356 = recoveredValue355;
                                    java.lang.String recoveredValue357 = ((com.spire.presentation.packages.sprhfr)(recoveredValue355)).spr_u232D__uFEFF__u2014_();
                                    java.lang.String recoveredValue358 = "f'0,iw|ypb";
                                    java.lang.String recoveredValue359 = com.spire.presentation.packages.sprtny.spr_u2156__u201C_((java.lang.String)(recoveredValue358));
                                    boolean recoveredValue360 = ((java.lang.String)(recoveredValue357)).equals((java.lang.Object)(recoveredValue359));
                                    if ((recoveredValue360 ? 1 : 0) == 0) {
                                       int recoveredValue361 = recoveredValue342 + (1);
                                       int recoveredValue362 = (int)(recoveredValue361);
                                       int recoveredValue363 = (int)(recoveredValue361);
                                       recoveredValue342 = recoveredValue362;
                                       recoveredValue343 = recoveredValue363;
                                       continue looprecoveredValue344;
                                    } else {
                                       com.spire.presentation.packages.sprnxga recoveredValue364 = ((com.spire.presentation.packages.sprhfr)(recoveredValue356)).spr_u25CF__u253A_();
                                       java.util.Iterator recoveredValue365 = ((java.lang.Iterable)(recoveredValue364)).iterator();
                                       java.util.Iterator recoveredValue366 = recoveredValue365;
                                       looprecoveredValue367: while (true) {
                                          boolean recoveredValue368 = ((java.util.Iterator)(recoveredValue366)).hasNext();
                                          if ((recoveredValue368 ? 1 : 0) == 0) {
                                             int recoveredValue369 = recoveredValue342 + (1);
                                             int recoveredValue370 = (int)(recoveredValue369);
                                             int recoveredValue371 = (int)(recoveredValue369);
                                             recoveredValue342 = recoveredValue370;
                                             recoveredValue343 = recoveredValue371;
                                             continue looprecoveredValue344;
                                          } else {
                                             java.lang.Object recoveredValue372 = ((java.util.Iterator)(recoveredValue366)).next();
                                             com.spire.presentation.packages.sprhfr recoveredValue373 = (com.spire.presentation.packages.sprhfr)((java.lang.Object)(recoveredValue372));
                                             com.spire.presentation.packages.sprhfr recoveredValue374 = recoveredValue373;
                                             java.lang.String recoveredValue375 = ((com.spire.presentation.packages.sprhfr)(recoveredValue373)).spr_u232D__uFEFF__u2014_();
                                             java.lang.String recoveredValue376 = "k5enfzicDnq`}{";
                                             java.lang.String recoveredValue377 = com.spire.presentation.packages.sprbye.spr_u2156__u201C_((java.lang.String)(recoveredValue376));
                                             boolean recoveredValue378 = ((java.lang.String)(recoveredValue375)).equals((java.lang.Object)(recoveredValue377));
                                             if ((recoveredValue378 ? 1 : 0) == 0) {
                                                continue looprecoveredValue367;
                                             } else {
                                                com.spire.presentation.packages.sprnxga recoveredValue379 = ((com.spire.presentation.packages.sprhfr)(recoveredValue374)).spr_u25CF__u253A_();
                                                java.util.Iterator recoveredValue380 = ((java.lang.Iterable)(recoveredValue379)).iterator();
                                                java.util.Iterator recoveredValue381 = recoveredValue380;
                                                looprecoveredValue382: while (true) {
                                                   boolean recoveredValue383 = ((java.util.Iterator)(recoveredValue381)).hasNext();
                                                   if ((recoveredValue383 ? 1 : 0) == 0) {
                                                      continue looprecoveredValue367;
                                                   } else {
                                                      java.lang.Object recoveredValue384 = ((java.util.Iterator)(recoveredValue381)).next();
                                                      com.spire.presentation.packages.sprhfr recoveredValue385 = (com.spire.presentation.packages.sprhfr)((java.lang.Object)(recoveredValue384));
                                                      com.spire.presentation.packages.sprhfr recoveredValue386 = recoveredValue385;
                                                      java.lang.String recoveredValue387 = ((com.spire.presentation.packages.sprhfr)(recoveredValue385)).spr_u232D__uFEFF__u2014_();
                                                      java.lang.String recoveredValue388 = "u?a";
                                                      java.lang.String recoveredValue389 = com.spire.presentation.packages.sprtny.spr_u2156__u201C_((java.lang.String)(recoveredValue388));
                                                      boolean recoveredValue390 = ((java.lang.String)(recoveredValue387)).equals((java.lang.Object)(recoveredValue389));
                                                      joinrecoveredValue391: {
                                                if ((recoveredValue390 ? 1 : 0) == 0) {
                                                         
                                                         break joinrecoveredValue391;
                                                      } else {
                                                         com.spire.presentation.packages.sprphja recoveredValue393 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u2022_;
                                                         com.spire.presentation.packages.sprntga recoveredValue394 = ((com.spire.presentation.packages.sprhfr)(recoveredValue386)).spr_u2042_();
                                                         com.spire.presentation.packages.sprsuga recoveredValue395 = ((com.spire.presentation.packages.sprntga)(recoveredValue394)).spr_u25A6__uFE3B__uFEFF__u2014_((int)(0));
                                                         java.lang.String recoveredValue396 = ((com.spire.presentation.packages.sprsuga)(recoveredValue395)).spr_u2540_();
                                                         float recoveredValue397 = java.lang.Float.parseFloat((java.lang.String)(recoveredValue396));
                                                         ((com.spire.presentation.packages.sprphja)(recoveredValue393)).spr_u2339__u00AC_((float)(recoveredValue397));
                                                         
                                                         break joinrecoveredValue391;
                                                      }
                                                      }
                                                      java.lang.String recoveredValue399 = ((com.spire.presentation.packages.sprhfr)(recoveredValue386)).spr_u232D__uFEFF__u2014_();
                                                      java.lang.String recoveredValue400 = "l2g";
                                                      java.lang.String recoveredValue401 = com.spire.presentation.packages.sprbye.spr_u2156__u201C_((java.lang.String)(recoveredValue400));
                                                      boolean recoveredValue402 = ((java.lang.String)(recoveredValue399)).equals((java.lang.Object)(recoveredValue401));
                                                      if ((recoveredValue402 ? 1 : 0) == 0) {
                                                         continue looprecoveredValue382;
                                                      } else {
                                                         com.spire.presentation.packages.sprphja recoveredValue403 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u2022_;
                                                         com.spire.presentation.packages.sprntga recoveredValue404 = ((com.spire.presentation.packages.sprhfr)(recoveredValue386)).spr_u2042_();
                                                         com.spire.presentation.packages.sprsuga recoveredValue405 = ((com.spire.presentation.packages.sprntga)(recoveredValue404)).spr_u25A6__uFE3B__uFEFF__u2014_((int)(0));
                                                         java.lang.String recoveredValue406 = ((com.spire.presentation.packages.sprsuga)(recoveredValue405)).spr_u2540_();
                                                         float recoveredValue407 = java.lang.Float.parseFloat((java.lang.String)(recoveredValue406));
                                                         ((com.spire.presentation.packages.sprphja)(recoveredValue403)).spr_u2581__u2539_((float)(recoveredValue407));
                                                         continue looprecoveredValue382;
                                                      }
                                                   }
                                                }
                                             }
                                          }
                                       }
                                    }
                                 }
                              }
                           }
                        }
                     }
                  }
               }
            } else {
               com.spire.presentation.packages.sprfwba recoveredValue408 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u00B6_;
               com.spire.presentation.packages.sprxbca recoveredValue409 = ((com.spire.presentation.packages.sprfwba)(recoveredValue408)).spr_u2031_;
               com.spire.presentation.charts.entity.ChartSeriesDataFormat recoveredValue410 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u00AC_;
               com.spire.presentation.packages.sprebca recoveredValue411 = ((com.spire.presentation.charts.entity.ChartSeriesDataFormat)(recoveredValue410)).spr_u244A_;
               com.spire.presentation.ActiveSlide recoveredValue412 = ((com.spire.presentation.Shape)(recoveredValue411)).spr_u203B_;
               ((com.spire.presentation.packages.sprxbca)(recoveredValue409)).spr_u06E9_ = recoveredValue412;
               com.spire.presentation.packages.sprfwba recoveredValue413 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u00B6_;
               com.spire.presentation.packages.sprxbca recoveredValue414 = ((com.spire.presentation.packages.sprfwba)(recoveredValue413)).spr_u2031_;
               com.spire.presentation.collections.ParagraphCollection recoveredValue415 = ((com.spire.presentation.packages.sprxbca)(recoveredValue414)).getParagraphs();
               int recoveredValue416 = ((com.spire.presentation.collections.ParagraphCollection)(recoveredValue415)).getCount();
               if (recoveredValue416 <= 0) {
                  com.spire.presentation.packages.sprqeca recoveredValue417 = ((com.spire.presentation.packages.spryaca)(arg1)).spr_u00A7_;
                  joinrecoveredValue418: {
            if (recoveredValue417 == null) {
                     
                     break joinrecoveredValue418;
                  } else {
                     com.spire.presentation.packages.sprqeca recoveredValue420 = ((com.spire.presentation.packages.spryaca)(arg1)).spr_u00A7_;
                     com.spire.presentation.packages.sprptba recoveredValue421 = ((com.spire.presentation.packages.sprqeca)(recoveredValue420)).spr_u201D_;
                     if (recoveredValue421 == null) {
                        
                        break joinrecoveredValue418;
                     } else {
                        com.spire.presentation.packages.sprqeca recoveredValue423 = ((com.spire.presentation.packages.spryaca)(arg1)).spr_u00A7_;
                        com.spire.presentation.packages.sprptba recoveredValue424 = ((com.spire.presentation.packages.sprqeca)(recoveredValue423)).spr_u201D_;
                        com.spire.presentation.packages.sprzhca recoveredValue425 = ((com.spire.presentation.packages.sprptba)(recoveredValue424)).spr_u00A9_;
                        float recoveredValue426 = ((com.spire.presentation.packages.sprzhca)(recoveredValue425)).spr_u203C_;
                        this.spr_uFE34_ = recoveredValue426;
                        com.spire.presentation.packages.sprqeca recoveredValue427 = ((com.spire.presentation.packages.spryaca)(arg1)).spr_u00A7_;
                        com.spire.presentation.packages.sprptba recoveredValue428 = ((com.spire.presentation.packages.sprqeca)(recoveredValue427)).spr_u201D_;
                        com.spire.presentation.packages.sprzhca recoveredValue429 = ((com.spire.presentation.packages.sprptba)(recoveredValue428)).spr_u2018_;
                        float recoveredValue430 = ((com.spire.presentation.packages.sprzhca)(recoveredValue429)).spr_u203C_;
                        this.spr_uFEFF__u2014_ = recoveredValue430;
                        com.spire.presentation.packages.sprqeca recoveredValue431 = ((com.spire.presentation.packages.spryaca)(arg1)).spr_u00A7_;
                        com.spire.presentation.packages.sprptba recoveredValue432 = ((com.spire.presentation.packages.sprqeca)(recoveredValue431)).spr_u201D_;
                        com.spire.presentation.packages.sprzhca recoveredValue433 = ((com.spire.presentation.packages.sprptba)(recoveredValue432)).spr_u201C_;
                        float recoveredValue434 = ((com.spire.presentation.packages.sprzhca)(recoveredValue433)).spr_u203C_;
                        this.spr_uFE3C_ = recoveredValue434;
                        com.spire.presentation.packages.sprqeca recoveredValue435 = ((com.spire.presentation.packages.spryaca)(arg1)).spr_u00A7_;
                        com.spire.presentation.packages.sprptba recoveredValue436 = ((com.spire.presentation.packages.sprqeca)(recoveredValue435)).spr_u201D_;
                        com.spire.presentation.packages.sprzhca recoveredValue437 = ((com.spire.presentation.packages.sprptba)(recoveredValue436)).spr_u2019_;
                        float recoveredValue438 = ((com.spire.presentation.packages.sprzhca)(recoveredValue437)).spr_u203C_;
                        this.spr_u00AE_ = recoveredValue438;
                        
                        break joinrecoveredValue418;
                     }
                  }
                  }
                  com.spire.presentation.packages.sprhfr recoveredValue440 = ((com.spire.presentation.packages.spryaca)(arg1)).spr_uFEFF__u2014_;
                  if (recoveredValue440 == null) {
                     com.spire.presentation.charts.DataLabelShapeType recoveredValue441 = ((com.spire.presentation.packages.spryaca)(arg1)).spr_u2046_;
                     com.spire.presentation.charts.DataLabelShapeType recoveredValue442 = com.spire.presentation.charts.DataLabelShapeType.None;
                     joinrecoveredValue443: {
               if (((java.lang.Object)(recoveredValue441)) == ((java.lang.Object)(recoveredValue442))) {
                        
                        break joinrecoveredValue443;
                     } else {
                        com.spire.presentation.charts.DataLabelShapeType recoveredValue445 = ((com.spire.presentation.packages.spryaca)(arg1)).spr_u2046_;
                        this.spr_u232C_ = recoveredValue445;
                        com.spire.presentation.packages.sprepr recoveredValue446 = ((com.spire.presentation.packages.spryaca)(arg1)).spr_uFE3C_;
                        this.spr_u00A9_ = recoveredValue446;
                        
                        break joinrecoveredValue443;
                     }
                     }
                     return;
                  } else {
                     com.spire.presentation.packages.sprhfr recoveredValue448 = ((com.spire.presentation.packages.spryaca)(arg1)).spr_uFEFF__u2014_;
                     this.spr_u00A7_ = recoveredValue448;
                     com.spire.presentation.packages.sprhfr recoveredValue449 = ((com.spire.presentation.packages.spryaca)(arg1)).spr_uFEFF__u2014_;
                     com.spire.presentation.packages.sprnxga recoveredValue450 = ((com.spire.presentation.packages.sprhfr)(recoveredValue449)).spr_u25CF__u253A_();
                     java.util.Iterator recoveredValue451 = ((java.lang.Iterable)(recoveredValue450)).iterator();
                     java.util.Iterator recoveredValue452 = recoveredValue451;
                     looprecoveredValue453: while (true) {
                        boolean recoveredValue454 = ((java.util.Iterator)(recoveredValue452)).hasNext();
                        if ((recoveredValue454 ? 1 : 0) == 0) {
                           com.spire.presentation.charts.DataLabelShapeType recoveredValue455 = ((com.spire.presentation.packages.spryaca)(arg1)).spr_u2046_;
                           com.spire.presentation.charts.DataLabelShapeType recoveredValue456 = com.spire.presentation.charts.DataLabelShapeType.None;
                           joinrecoveredValue457: {
                     if (((java.lang.Object)(recoveredValue455)) == ((java.lang.Object)(recoveredValue456))) {
                              
                              break joinrecoveredValue457;
                           } else {
                              com.spire.presentation.charts.DataLabelShapeType recoveredValue459 = ((com.spire.presentation.packages.spryaca)(arg1)).spr_u2046_;
                              this.spr_u232C_ = recoveredValue459;
                              com.spire.presentation.packages.sprepr recoveredValue460 = ((com.spire.presentation.packages.spryaca)(arg1)).spr_uFE3C_;
                              this.spr_u00A9_ = recoveredValue460;
                              
                              break joinrecoveredValue457;
                           }
                           }
                           return;
                        } else {
                           java.lang.Object recoveredValue462 = ((java.util.Iterator)(recoveredValue452)).next();
                           com.spire.presentation.packages.sprhfr recoveredValue463 = (com.spire.presentation.packages.sprhfr)((java.lang.Object)(recoveredValue462));
                           com.spire.presentation.packages.sprhfr recoveredValue464 = recoveredValue463;
                           java.lang.String recoveredValue465 = ((com.spire.presentation.packages.sprhfr)(recoveredValue463)).spr_u232D__uFEFF__u2014_();
                           java.lang.String recoveredValue466 = "l2jp{";
                           java.lang.String recoveredValue467 = com.spire.presentation.packages.sprbye.spr_u2156__u201C_((java.lang.String)(recoveredValue466));
                           boolean recoveredValue468 = ((java.lang.String)(recoveredValue465)).equals((java.lang.Object)(recoveredValue467));
                           if ((recoveredValue468 ? 1 : 0) == 0) {
                              continue looprecoveredValue453;
                           } else {
                              int recoveredValue469 = 0;
                              int recoveredValue470 = (int)(recoveredValue469);
                              int recoveredValue471 = (int)(0);
                              looprecoveredValue472: while (true) {
                                 com.spire.presentation.packages.sprnxga recoveredValue473 = ((com.spire.presentation.packages.sprhfr)(recoveredValue464)).spr_u25CF__u253A_();
                                 int recoveredValue474 = ((com.spire.presentation.packages.sprnxga)(recoveredValue473)).spr_u2593__u00AC_();
                                 if (recoveredValue471 >= recoveredValue474) {
                                    continue looprecoveredValue453;
                                 } else {
                                    com.spire.presentation.packages.sprnxga recoveredValue475 = ((com.spire.presentation.packages.sprhfr)(recoveredValue464)).spr_u25CF__u253A_();
                                    com.spire.presentation.packages.sprkgr recoveredValue476 = ((com.spire.presentation.packages.sprnxga)(recoveredValue475)).spr_u25A6__uFE3B__uFEFF__u2014_((int)(recoveredValue470));
                                    boolean recoveredValue477 = ((java.lang.Object)(recoveredValue476) instanceof com.spire.presentation.packages.sprhfr);
                                    if ((recoveredValue477 ? 1 : 0) == 0) {
                                       int recoveredValue478 = recoveredValue470 + (1);
                                       int recoveredValue479 = (int)(recoveredValue478);
                                       int recoveredValue480 = (int)(recoveredValue478);
                                       recoveredValue470 = recoveredValue479;
                                       recoveredValue471 = recoveredValue480;
                                       continue looprecoveredValue472;
                                    } else {
                                       com.spire.presentation.packages.sprnxga recoveredValue481 = ((com.spire.presentation.packages.sprhfr)(recoveredValue464)).spr_u25CF__u253A_();
                                       com.spire.presentation.packages.sprkgr recoveredValue482 = ((com.spire.presentation.packages.sprnxga)(recoveredValue481)).spr_u25A6__uFE3B__uFEFF__u2014_((int)(recoveredValue470));
                                       com.spire.presentation.packages.sprhfr recoveredValue483 = (com.spire.presentation.packages.sprhfr)((java.lang.Object)(recoveredValue482));
                                       com.spire.presentation.packages.sprhfr recoveredValue484 = recoveredValue483;
                                       java.lang.String recoveredValue485 = ((com.spire.presentation.packages.sprhfr)(recoveredValue483)).spr_u232D__uFEFF__u2014_();
                                       java.lang.String recoveredValue486 = "f'0,iw|ypb";
                                       java.lang.String recoveredValue487 = com.spire.presentation.packages.sprtny.spr_u2156__u201C_((java.lang.String)(recoveredValue486));
                                       boolean recoveredValue488 = ((java.lang.String)(recoveredValue485)).equals((java.lang.Object)(recoveredValue487));
                                       if ((recoveredValue488 ? 1 : 0) == 0) {
                                          int recoveredValue489 = recoveredValue470 + (1);
                                          int recoveredValue490 = (int)(recoveredValue489);
                                          int recoveredValue491 = (int)(recoveredValue489);
                                          recoveredValue470 = recoveredValue490;
                                          recoveredValue471 = recoveredValue491;
                                          continue looprecoveredValue472;
                                       } else {
                                          com.spire.presentation.packages.sprnxga recoveredValue492 = ((com.spire.presentation.packages.sprhfr)(recoveredValue484)).spr_u25CF__u253A_();
                                          java.util.Iterator recoveredValue493 = ((java.lang.Iterable)(recoveredValue492)).iterator();
                                          java.util.Iterator recoveredValue494 = recoveredValue493;
                                          looprecoveredValue495: while (true) {
                                             boolean recoveredValue496 = ((java.util.Iterator)(recoveredValue494)).hasNext();
                                             if ((recoveredValue496 ? 1 : 0) == 0) {
                                                int recoveredValue497 = recoveredValue470 + (1);
                                                int recoveredValue498 = (int)(recoveredValue497);
                                                int recoveredValue499 = (int)(recoveredValue497);
                                                recoveredValue470 = recoveredValue498;
                                                recoveredValue471 = recoveredValue499;
                                                continue looprecoveredValue472;
                                             } else {
                                                java.lang.Object recoveredValue500 = ((java.util.Iterator)(recoveredValue494)).next();
                                                com.spire.presentation.packages.sprhfr recoveredValue501 = (com.spire.presentation.packages.sprhfr)((java.lang.Object)(recoveredValue500));
                                                com.spire.presentation.packages.sprhfr recoveredValue502 = recoveredValue501;
                                                java.lang.String recoveredValue503 = ((com.spire.presentation.packages.sprhfr)(recoveredValue501)).spr_u232D__uFEFF__u2014_();
                                                java.lang.String recoveredValue504 = "k5enfzicDnq`}{";
                                                java.lang.String recoveredValue505 = com.spire.presentation.packages.sprbye.spr_u2156__u201C_((java.lang.String)(recoveredValue504));
                                                boolean recoveredValue506 = ((java.lang.String)(recoveredValue503)).equals((java.lang.Object)(recoveredValue505));
                                                if ((recoveredValue506 ? 1 : 0) == 0) {
                                                   continue looprecoveredValue495;
                                                } else {
                                                   com.spire.presentation.packages.sprnxga recoveredValue507 = ((com.spire.presentation.packages.sprhfr)(recoveredValue502)).spr_u25CF__u253A_();
                                                   java.util.Iterator recoveredValue508 = ((java.lang.Iterable)(recoveredValue507)).iterator();
                                                   java.util.Iterator recoveredValue509 = recoveredValue508;
                                                   looprecoveredValue510: while (true) {
                                                      boolean recoveredValue511 = ((java.util.Iterator)(recoveredValue509)).hasNext();
                                                      if ((recoveredValue511 ? 1 : 0) == 0) {
                                                         continue looprecoveredValue495;
                                                      } else {
                                                         java.lang.Object recoveredValue512 = ((java.util.Iterator)(recoveredValue509)).next();
                                                         com.spire.presentation.packages.sprhfr recoveredValue513 = (com.spire.presentation.packages.sprhfr)((java.lang.Object)(recoveredValue512));
                                                         com.spire.presentation.packages.sprhfr recoveredValue514 = recoveredValue513;
                                                         java.lang.String recoveredValue515 = ((com.spire.presentation.packages.sprhfr)(recoveredValue513)).spr_u232D__uFEFF__u2014_();
                                                         java.lang.String recoveredValue516 = "u?a";
                                                         java.lang.String recoveredValue517 = com.spire.presentation.packages.sprtny.spr_u2156__u201C_((java.lang.String)(recoveredValue516));
                                                         boolean recoveredValue518 = ((java.lang.String)(recoveredValue515)).equals((java.lang.Object)(recoveredValue517));
                                                         joinrecoveredValue519: {
                                                   if ((recoveredValue518 ? 1 : 0) == 0) {
                                                            
                                                            break joinrecoveredValue519;
                                                         } else {
                                                            com.spire.presentation.packages.sprphja recoveredValue521 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u2022_;
                                                            com.spire.presentation.packages.sprntga recoveredValue522 = ((com.spire.presentation.packages.sprhfr)(recoveredValue514)).spr_u2042_();
                                                            com.spire.presentation.packages.sprsuga recoveredValue523 = ((com.spire.presentation.packages.sprntga)(recoveredValue522)).spr_u25A6__uFE3B__uFEFF__u2014_((int)(0));
                                                            java.lang.String recoveredValue524 = ((com.spire.presentation.packages.sprsuga)(recoveredValue523)).spr_u2540_();
                                                            float recoveredValue525 = java.lang.Float.parseFloat((java.lang.String)(recoveredValue524));
                                                            ((com.spire.presentation.packages.sprphja)(recoveredValue521)).spr_u2339__u00AC_((float)(recoveredValue525));
                                                            
                                                            break joinrecoveredValue519;
                                                         }
                                                         }
                                                         java.lang.String recoveredValue527 = ((com.spire.presentation.packages.sprhfr)(recoveredValue514)).spr_u232D__uFEFF__u2014_();
                                                         java.lang.String recoveredValue528 = "l2g";
                                                         java.lang.String recoveredValue529 = com.spire.presentation.packages.sprbye.spr_u2156__u201C_((java.lang.String)(recoveredValue528));
                                                         boolean recoveredValue530 = ((java.lang.String)(recoveredValue527)).equals((java.lang.Object)(recoveredValue529));
                                                         if ((recoveredValue530 ? 1 : 0) == 0) {
                                                            continue looprecoveredValue510;
                                                         } else {
                                                            com.spire.presentation.packages.sprphja recoveredValue531 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u2022_;
                                                            com.spire.presentation.packages.sprntga recoveredValue532 = ((com.spire.presentation.packages.sprhfr)(recoveredValue514)).spr_u2042_();
                                                            com.spire.presentation.packages.sprsuga recoveredValue533 = ((com.spire.presentation.packages.sprntga)(recoveredValue532)).spr_u25A6__uFE3B__uFEFF__u2014_((int)(0));
                                                            java.lang.String recoveredValue534 = ((com.spire.presentation.packages.sprsuga)(recoveredValue533)).spr_u2540_();
                                                            float recoveredValue535 = java.lang.Float.parseFloat((java.lang.String)(recoveredValue534));
                                                            ((com.spire.presentation.packages.sprphja)(recoveredValue531)).spr_u2581__u2539_((float)(recoveredValue535));
                                                            continue looprecoveredValue510;
                                                         }
                                                      }
                                                   }
                                                }
                                             }
                                          }
                                       }
                                    }
                                 }
                              }
                           }
                        }
                     }
                  }
               } else {
                  com.spire.presentation.packages.sprfwba recoveredValue536 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u00B6_;
                  com.spire.presentation.packages.sprxbca recoveredValue537 = ((com.spire.presentation.packages.sprfwba)(recoveredValue536)).spr_u2031_;
                  com.spire.presentation.collections.ParagraphCollection recoveredValue538 = ((com.spire.presentation.packages.sprxbca)(recoveredValue537)).getParagraphs();
                  com.spire.presentation.ParagraphEx recoveredValue539 = ((com.spire.presentation.collections.ParagraphCollection)(recoveredValue538)).get((int)(0));
                  com.spire.presentation.ParagraphEx recoveredValue540 = recoveredValue539;
                  int recoveredValue541 = 0;
                  int recoveredValue542 = (int)(recoveredValue541);
                  int recoveredValue543 = (int)(0);
                  looprecoveredValue544: while (true) {
                     com.spire.presentation.collections.TextRangeCollection recoveredValue545 = ((com.spire.presentation.ParagraphEx)(recoveredValue540)).getTextRanges();
                     int recoveredValue546 = ((com.spire.presentation.collections.TextRangeCollection)(recoveredValue545)).getCount();
                     if (recoveredValue543 >= recoveredValue546) {
                        com.spire.presentation.packages.sprqeca recoveredValue547 = ((com.spire.presentation.packages.spryaca)(arg1)).spr_u00A7_;
                        joinrecoveredValue548: {
                  if (recoveredValue547 == null) {
                           
                           break joinrecoveredValue548;
                        } else {
                           com.spire.presentation.packages.sprqeca recoveredValue550 = ((com.spire.presentation.packages.spryaca)(arg1)).spr_u00A7_;
                           com.spire.presentation.packages.sprptba recoveredValue551 = ((com.spire.presentation.packages.sprqeca)(recoveredValue550)).spr_u201D_;
                           if (recoveredValue551 == null) {
                              
                              break joinrecoveredValue548;
                           } else {
                              com.spire.presentation.packages.sprqeca recoveredValue553 = ((com.spire.presentation.packages.spryaca)(arg1)).spr_u00A7_;
                              com.spire.presentation.packages.sprptba recoveredValue554 = ((com.spire.presentation.packages.sprqeca)(recoveredValue553)).spr_u201D_;
                              com.spire.presentation.packages.sprzhca recoveredValue555 = ((com.spire.presentation.packages.sprptba)(recoveredValue554)).spr_u00A9_;
                              float recoveredValue556 = ((com.spire.presentation.packages.sprzhca)(recoveredValue555)).spr_u203C_;
                              this.spr_uFE34_ = recoveredValue556;
                              com.spire.presentation.packages.sprqeca recoveredValue557 = ((com.spire.presentation.packages.spryaca)(arg1)).spr_u00A7_;
                              com.spire.presentation.packages.sprptba recoveredValue558 = ((com.spire.presentation.packages.sprqeca)(recoveredValue557)).spr_u201D_;
                              com.spire.presentation.packages.sprzhca recoveredValue559 = ((com.spire.presentation.packages.sprptba)(recoveredValue558)).spr_u2018_;
                              float recoveredValue560 = ((com.spire.presentation.packages.sprzhca)(recoveredValue559)).spr_u203C_;
                              this.spr_uFEFF__u2014_ = recoveredValue560;
                              com.spire.presentation.packages.sprqeca recoveredValue561 = ((com.spire.presentation.packages.spryaca)(arg1)).spr_u00A7_;
                              com.spire.presentation.packages.sprptba recoveredValue562 = ((com.spire.presentation.packages.sprqeca)(recoveredValue561)).spr_u201D_;
                              com.spire.presentation.packages.sprzhca recoveredValue563 = ((com.spire.presentation.packages.sprptba)(recoveredValue562)).spr_u201C_;
                              float recoveredValue564 = ((com.spire.presentation.packages.sprzhca)(recoveredValue563)).spr_u203C_;
                              this.spr_uFE3C_ = recoveredValue564;
                              com.spire.presentation.packages.sprqeca recoveredValue565 = ((com.spire.presentation.packages.spryaca)(arg1)).spr_u00A7_;
                              com.spire.presentation.packages.sprptba recoveredValue566 = ((com.spire.presentation.packages.sprqeca)(recoveredValue565)).spr_u201D_;
                              com.spire.presentation.packages.sprzhca recoveredValue567 = ((com.spire.presentation.packages.sprptba)(recoveredValue566)).spr_u2019_;
                              float recoveredValue568 = ((com.spire.presentation.packages.sprzhca)(recoveredValue567)).spr_u203C_;
                              this.spr_u00AE_ = recoveredValue568;
                              
                              break joinrecoveredValue548;
                           }
                        }
                        }
                        com.spire.presentation.packages.sprhfr recoveredValue570 = ((com.spire.presentation.packages.spryaca)(arg1)).spr_uFEFF__u2014_;
                        if (recoveredValue570 == null) {
                           com.spire.presentation.charts.DataLabelShapeType recoveredValue571 = ((com.spire.presentation.packages.spryaca)(arg1)).spr_u2046_;
                           com.spire.presentation.charts.DataLabelShapeType recoveredValue572 = com.spire.presentation.charts.DataLabelShapeType.None;
                           joinrecoveredValue573: {
                     if (((java.lang.Object)(recoveredValue571)) == ((java.lang.Object)(recoveredValue572))) {
                              
                              break joinrecoveredValue573;
                           } else {
                              com.spire.presentation.charts.DataLabelShapeType recoveredValue575 = ((com.spire.presentation.packages.spryaca)(arg1)).spr_u2046_;
                              this.spr_u232C_ = recoveredValue575;
                              com.spire.presentation.packages.sprepr recoveredValue576 = ((com.spire.presentation.packages.spryaca)(arg1)).spr_uFE3C_;
                              this.spr_u00A9_ = recoveredValue576;
                              
                              break joinrecoveredValue573;
                           }
                           }
                           return;
                        } else {
                           com.spire.presentation.packages.sprhfr recoveredValue578 = ((com.spire.presentation.packages.spryaca)(arg1)).spr_uFEFF__u2014_;
                           this.spr_u00A7_ = recoveredValue578;
                           com.spire.presentation.packages.sprhfr recoveredValue579 = ((com.spire.presentation.packages.spryaca)(arg1)).spr_uFEFF__u2014_;
                           com.spire.presentation.packages.sprnxga recoveredValue580 = ((com.spire.presentation.packages.sprhfr)(recoveredValue579)).spr_u25CF__u253A_();
                           java.util.Iterator recoveredValue581 = ((java.lang.Iterable)(recoveredValue580)).iterator();
                           java.util.Iterator recoveredValue582 = recoveredValue581;
                           looprecoveredValue583: while (true) {
                              boolean recoveredValue584 = ((java.util.Iterator)(recoveredValue582)).hasNext();
                              if ((recoveredValue584 ? 1 : 0) == 0) {
                                 com.spire.presentation.charts.DataLabelShapeType recoveredValue585 = ((com.spire.presentation.packages.spryaca)(arg1)).spr_u2046_;
                                 com.spire.presentation.charts.DataLabelShapeType recoveredValue586 = com.spire.presentation.charts.DataLabelShapeType.None;
                                 joinrecoveredValue587: {
                           if (((java.lang.Object)(recoveredValue585)) == ((java.lang.Object)(recoveredValue586))) {
                                    
                                    break joinrecoveredValue587;
                                 } else {
                                    com.spire.presentation.charts.DataLabelShapeType recoveredValue589 = ((com.spire.presentation.packages.spryaca)(arg1)).spr_u2046_;
                                    this.spr_u232C_ = recoveredValue589;
                                    com.spire.presentation.packages.sprepr recoveredValue590 = ((com.spire.presentation.packages.spryaca)(arg1)).spr_uFE3C_;
                                    this.spr_u00A9_ = recoveredValue590;
                                    
                                    break joinrecoveredValue587;
                                 }
                                 }
                                 return;
                              } else {
                                 java.lang.Object recoveredValue592 = ((java.util.Iterator)(recoveredValue582)).next();
                                 com.spire.presentation.packages.sprhfr recoveredValue593 = (com.spire.presentation.packages.sprhfr)((java.lang.Object)(recoveredValue592));
                                 com.spire.presentation.packages.sprhfr recoveredValue594 = recoveredValue593;
                                 java.lang.String recoveredValue595 = ((com.spire.presentation.packages.sprhfr)(recoveredValue593)).spr_u232D__uFEFF__u2014_();
                                 java.lang.String recoveredValue596 = "l2jp{";
                                 java.lang.String recoveredValue597 = com.spire.presentation.packages.sprbye.spr_u2156__u201C_((java.lang.String)(recoveredValue596));
                                 boolean recoveredValue598 = ((java.lang.String)(recoveredValue595)).equals((java.lang.Object)(recoveredValue597));
                                 if ((recoveredValue598 ? 1 : 0) == 0) {
                                    continue looprecoveredValue583;
                                 } else {
                                    int recoveredValue599 = 0;
                                    int recoveredValue600 = (int)(recoveredValue599);
                                    int recoveredValue601 = (int)(0);
                                    looprecoveredValue602: while (true) {
                                       com.spire.presentation.packages.sprnxga recoveredValue603 = ((com.spire.presentation.packages.sprhfr)(recoveredValue594)).spr_u25CF__u253A_();
                                       int recoveredValue604 = ((com.spire.presentation.packages.sprnxga)(recoveredValue603)).spr_u2593__u00AC_();
                                       if (recoveredValue601 >= recoveredValue604) {
                                          continue looprecoveredValue583;
                                       } else {
                                          com.spire.presentation.packages.sprnxga recoveredValue605 = ((com.spire.presentation.packages.sprhfr)(recoveredValue594)).spr_u25CF__u253A_();
                                          com.spire.presentation.packages.sprkgr recoveredValue606 = ((com.spire.presentation.packages.sprnxga)(recoveredValue605)).spr_u25A6__uFE3B__uFEFF__u2014_((int)(recoveredValue600));
                                          boolean recoveredValue607 = ((java.lang.Object)(recoveredValue606) instanceof com.spire.presentation.packages.sprhfr);
                                          if ((recoveredValue607 ? 1 : 0) == 0) {
                                             int recoveredValue608 = recoveredValue600 + (1);
                                             int recoveredValue609 = (int)(recoveredValue608);
                                             int recoveredValue610 = (int)(recoveredValue608);
                                             recoveredValue600 = recoveredValue609;
                                             recoveredValue601 = recoveredValue610;
                                             continue looprecoveredValue602;
                                          } else {
                                             com.spire.presentation.packages.sprnxga recoveredValue611 = ((com.spire.presentation.packages.sprhfr)(recoveredValue594)).spr_u25CF__u253A_();
                                             com.spire.presentation.packages.sprkgr recoveredValue612 = ((com.spire.presentation.packages.sprnxga)(recoveredValue611)).spr_u25A6__uFE3B__uFEFF__u2014_((int)(recoveredValue600));
                                             com.spire.presentation.packages.sprhfr recoveredValue613 = (com.spire.presentation.packages.sprhfr)((java.lang.Object)(recoveredValue612));
                                             com.spire.presentation.packages.sprhfr recoveredValue614 = recoveredValue613;
                                             java.lang.String recoveredValue615 = ((com.spire.presentation.packages.sprhfr)(recoveredValue613)).spr_u232D__uFEFF__u2014_();
                                             java.lang.String recoveredValue616 = "f'0,iw|ypb";
                                             java.lang.String recoveredValue617 = com.spire.presentation.packages.sprtny.spr_u2156__u201C_((java.lang.String)(recoveredValue616));
                                             boolean recoveredValue618 = ((java.lang.String)(recoveredValue615)).equals((java.lang.Object)(recoveredValue617));
                                             if ((recoveredValue618 ? 1 : 0) == 0) {
                                                int recoveredValue619 = recoveredValue600 + (1);
                                                int recoveredValue620 = (int)(recoveredValue619);
                                                int recoveredValue621 = (int)(recoveredValue619);
                                                recoveredValue600 = recoveredValue620;
                                                recoveredValue601 = recoveredValue621;
                                                continue looprecoveredValue602;
                                             } else {
                                                com.spire.presentation.packages.sprnxga recoveredValue622 = ((com.spire.presentation.packages.sprhfr)(recoveredValue614)).spr_u25CF__u253A_();
                                                java.util.Iterator recoveredValue623 = ((java.lang.Iterable)(recoveredValue622)).iterator();
                                                java.util.Iterator recoveredValue624 = recoveredValue623;
                                                looprecoveredValue625: while (true) {
                                                   boolean recoveredValue626 = ((java.util.Iterator)(recoveredValue624)).hasNext();
                                                   if ((recoveredValue626 ? 1 : 0) == 0) {
                                                      int recoveredValue627 = recoveredValue600 + (1);
                                                      int recoveredValue628 = (int)(recoveredValue627);
                                                      int recoveredValue629 = (int)(recoveredValue627);
                                                      recoveredValue600 = recoveredValue628;
                                                      recoveredValue601 = recoveredValue629;
                                                      continue looprecoveredValue602;
                                                   } else {
                                                      java.lang.Object recoveredValue630 = ((java.util.Iterator)(recoveredValue624)).next();
                                                      com.spire.presentation.packages.sprhfr recoveredValue631 = (com.spire.presentation.packages.sprhfr)((java.lang.Object)(recoveredValue630));
                                                      com.spire.presentation.packages.sprhfr recoveredValue632 = recoveredValue631;
                                                      java.lang.String recoveredValue633 = ((com.spire.presentation.packages.sprhfr)(recoveredValue631)).spr_u232D__uFEFF__u2014_();
                                                      java.lang.String recoveredValue634 = "k5enfzicDnq`}{";
                                                      java.lang.String recoveredValue635 = com.spire.presentation.packages.sprbye.spr_u2156__u201C_((java.lang.String)(recoveredValue634));
                                                      boolean recoveredValue636 = ((java.lang.String)(recoveredValue633)).equals((java.lang.Object)(recoveredValue635));
                                                      if ((recoveredValue636 ? 1 : 0) == 0) {
                                                         continue looprecoveredValue625;
                                                      } else {
                                                         com.spire.presentation.packages.sprnxga recoveredValue637 = ((com.spire.presentation.packages.sprhfr)(recoveredValue632)).spr_u25CF__u253A_();
                                                         java.util.Iterator recoveredValue638 = ((java.lang.Iterable)(recoveredValue637)).iterator();
                                                         java.util.Iterator recoveredValue639 = recoveredValue638;
                                                         looprecoveredValue640: while (true) {
                                                            boolean recoveredValue641 = ((java.util.Iterator)(recoveredValue639)).hasNext();
                                                            if ((recoveredValue641 ? 1 : 0) == 0) {
                                                               continue looprecoveredValue625;
                                                            } else {
                                                               java.lang.Object recoveredValue642 = ((java.util.Iterator)(recoveredValue639)).next();
                                                               com.spire.presentation.packages.sprhfr recoveredValue643 = (com.spire.presentation.packages.sprhfr)((java.lang.Object)(recoveredValue642));
                                                               com.spire.presentation.packages.sprhfr recoveredValue644 = recoveredValue643;
                                                               java.lang.String recoveredValue645 = ((com.spire.presentation.packages.sprhfr)(recoveredValue643)).spr_u232D__uFEFF__u2014_();
                                                               java.lang.String recoveredValue646 = "u?a";
                                                               java.lang.String recoveredValue647 = com.spire.presentation.packages.sprtny.spr_u2156__u201C_((java.lang.String)(recoveredValue646));
                                                               boolean recoveredValue648 = ((java.lang.String)(recoveredValue645)).equals((java.lang.Object)(recoveredValue647));
                                                               joinrecoveredValue649: {
                                                         if ((recoveredValue648 ? 1 : 0) == 0) {
                                                                  
                                                                  break joinrecoveredValue649;
                                                               } else {
                                                                  com.spire.presentation.packages.sprphja recoveredValue651 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u2022_;
                                                                  com.spire.presentation.packages.sprntga recoveredValue652 = ((com.spire.presentation.packages.sprhfr)(recoveredValue644)).spr_u2042_();
                                                                  com.spire.presentation.packages.sprsuga recoveredValue653 = ((com.spire.presentation.packages.sprntga)(recoveredValue652)).spr_u25A6__uFE3B__uFEFF__u2014_((int)(0));
                                                                  java.lang.String recoveredValue654 = ((com.spire.presentation.packages.sprsuga)(recoveredValue653)).spr_u2540_();
                                                                  float recoveredValue655 = java.lang.Float.parseFloat((java.lang.String)(recoveredValue654));
                                                                  ((com.spire.presentation.packages.sprphja)(recoveredValue651)).spr_u2339__u00AC_((float)(recoveredValue655));
                                                                  
                                                                  break joinrecoveredValue649;
                                                               }
                                                               }
                                                               java.lang.String recoveredValue657 = ((com.spire.presentation.packages.sprhfr)(recoveredValue644)).spr_u232D__uFEFF__u2014_();
                                                               java.lang.String recoveredValue658 = "l2g";
                                                               java.lang.String recoveredValue659 = com.spire.presentation.packages.sprbye.spr_u2156__u201C_((java.lang.String)(recoveredValue658));
                                                               boolean recoveredValue660 = ((java.lang.String)(recoveredValue657)).equals((java.lang.Object)(recoveredValue659));
                                                               if ((recoveredValue660 ? 1 : 0) == 0) {
                                                                  continue looprecoveredValue640;
                                                               } else {
                                                                  com.spire.presentation.packages.sprphja recoveredValue661 = ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).spr_u2022_;
                                                                  com.spire.presentation.packages.sprntga recoveredValue662 = ((com.spire.presentation.packages.sprhfr)(recoveredValue644)).spr_u2042_();
                                                                  com.spire.presentation.packages.sprsuga recoveredValue663 = ((com.spire.presentation.packages.sprntga)(recoveredValue662)).spr_u25A6__uFE3B__uFEFF__u2014_((int)(0));
                                                                  java.lang.String recoveredValue664 = ((com.spire.presentation.packages.sprsuga)(recoveredValue663)).spr_u2540_();
                                                                  float recoveredValue665 = java.lang.Float.parseFloat((java.lang.String)(recoveredValue664));
                                                                  ((com.spire.presentation.packages.sprphja)(recoveredValue661)).spr_u2581__u2539_((float)(recoveredValue665));
                                                                  continue looprecoveredValue640;
                                                               }
                                                            }
                                                         }
                                                      }
                                                   }
                                                }
                                             }
                                          }
                                       }
                                    }
                                 }
                              }
                           }
                        }
                     } else {
                        com.spire.presentation.collections.TextRangeCollection recoveredValue666 = ((com.spire.presentation.ParagraphEx)(recoveredValue540)).getTextRanges();
                        com.spire.presentation.PortionEx recoveredValue667 = ((com.spire.presentation.collections.TextRangeCollection)(recoveredValue666)).get((int)(recoveredValue542));
                        com.spire.presentation.PortionEx recoveredValue668 = recoveredValue667;
                        com.spire.presentation.Field recoveredValue669 = ((com.spire.presentation.PortionEx)(recoveredValue667)).getField();
                        joinrecoveredValue670: {
                  if (recoveredValue669 == null) {
                           
                           break joinrecoveredValue670;
                        } else {
                           com.spire.presentation.Field recoveredValue672 = ((com.spire.presentation.PortionEx)(recoveredValue668)).getField();
                           com.spire.presentation.FieldType recoveredValue673 = ((com.spire.presentation.Field)(recoveredValue672)).getType();
                           java.lang.String recoveredValue674 = ((com.spire.presentation.FieldType)(recoveredValue673)).spr_u2447__u2158_();
                           java.lang.String recoveredValue675 = recoveredValue674;
                           java.lang.String recoveredValue676 = "LMCD]IAOJ";
                           java.lang.String recoveredValue677 = com.spire.presentation.packages.sprbye.spr_u2156__u201C_((java.lang.String)(recoveredValue676));
                           boolean recoveredValue678 = ((java.lang.String)(recoveredValue677)).equals((java.lang.Object)(recoveredValue675));
                           joinrecoveredValue679: {
                     if ((recoveredValue678 ? 1 : 0) == 0) {
                              
                              break joinrecoveredValue679;
                           } else {
                              this.spr_u2023_ = ((1 & 1) != 0);
                              
                              break joinrecoveredValue679;
                           }
                           }
                           java.lang.String recoveredValue682 = "VSW_@EKWHS";
                           java.lang.String recoveredValue683 = com.spire.presentation.packages.sprtny.spr_u2156__u201C_((java.lang.String)(recoveredValue682));
                           boolean recoveredValue684 = ((java.lang.String)(recoveredValue683)).equals((java.lang.Object)(recoveredValue675));
                           joinrecoveredValue685: {
                     if ((recoveredValue684 ? 1 : 0) == 0) {
                              
                              break joinrecoveredValue685;
                           } else {
                              ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).setSeriesNameVisible((boolean)(((1 & 1) != 0)));
                              
                              break joinrecoveredValue685;
                           }
                           }
                           java.lang.String recoveredValue688 = "KN\\JO@ZVFNEJ";
                           java.lang.String recoveredValue689 = com.spire.presentation.packages.sprbye.spr_u2156__u201C_((java.lang.String)(recoveredValue688));
                           boolean recoveredValue690 = ((java.lang.String)(recoveredValue689)).equals((java.lang.Object)(recoveredValue675));
                           joinrecoveredValue691: {
                     if ((recoveredValue690 ? 1 : 0) == 0) {
                              
                              break joinrecoveredValue691;
                           } else {
                              ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).setCategoryNameVisible((boolean)(((1 & 1) != 0)));
                              
                              break joinrecoveredValue691;
                           }
                           }
                           java.lang.String recoveredValue694 = "@DZPS";
                           java.lang.String recoveredValue695 = com.spire.presentation.packages.sprtny.spr_u2156__u201C_((java.lang.String)(recoveredValue694));
                           boolean recoveredValue696 = ((java.lang.String)(recoveredValue695)).equals((java.lang.Object)(recoveredValue675));
                           if ((recoveredValue696 ? 1 : 0) == 0) {
                              
                              break joinrecoveredValue670;
                           } else {
                              ((com.spire.presentation.charts.entity.ChartDataLabel)(this)).setLabelValueVisible((boolean)(((1 & 1) != 0)));
                              
                              break joinrecoveredValue670;
                           }
                        }
                        }
                        int recoveredValue699 = recoveredValue542 + (1);
                        int recoveredValue700 = (int)(recoveredValue699);
                        int recoveredValue701 = (int)(recoveredValue699);
                        recoveredValue542 = recoveredValue700;
                        recoveredValue543 = recoveredValue701;
                        continue looprecoveredValue544;
                     }
                  }
               }
            }
         }
      }
   }
}
