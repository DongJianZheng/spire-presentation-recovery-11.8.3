package com.spire.presentation.packages;

import com.spire.presentation.ActiveSlide;
import com.spire.presentation.BaseShapeLocking;
import com.spire.presentation.DocumentEditException;
import com.spire.presentation.FontCollectionIndex;
import com.spire.presentation.ISlideComponent;
import com.spire.presentation.KnownColors;
import com.spire.presentation.LineCapStyle;
import com.spire.presentation.LineDashStyleType;
import com.spire.presentation.LineJoinType;
import com.spire.presentation.OleObject;
import com.spire.presentation.RelativeRectangle;
import com.spire.presentation.Shape;
import com.spire.presentation.ShapeNode;
import com.spire.presentation.ShapeStyleEx;
import com.spire.presentation.ShapeType;
import com.spire.presentation.TextLineFormat;
import com.spire.presentation.TextLineStyle;
import com.spire.presentation.TriState;
import com.spire.presentation.drawing.ColorFormat;
import com.spire.presentation.drawing.FillFormat;
import com.spire.presentation.drawing.FillFormatType;
import com.spire.presentation.drawing.GradientFillFormat;
import com.spire.presentation.drawing.GradientShapeType;
import com.spire.presentation.drawing.GraphicFrame;
import com.spire.presentation.drawing.PatternFillFormat;
import com.spire.presentation.drawing.PictureFillType;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;

public class sprfeq {
   private static String[] spr_u2022_;
   private static final String spr_u00AE_ = "http://schemas.openxmlformats.org/officeDocument/2006/relationships/image";
   private static final String spr_u00A9_ = "<{0}:stroke joinstyle=\"miter\" /><{0}:formulas><{0}:f eqn=\"if lineDrawn pixelLineWidth 0\" /><{0}:f eqn=\"sum @0 1 0\" /><{0}:f eqn=\"sum 0 0 @1\" /><{0}:f eqn=\"prod @2 1 2\" /><{0}:f eqn=\"prod @3 21600 pixelWidth\" /><{0}:f eqn=\"prod @3 21600 pixelHeight\" /><{0}:f eqn=\"sum @0 0 1\" /><{0}:f eqn=\"prod @6 1 2\" /><{0}:f eqn=\"prod @7 21600 pixelWidth\" /><{0}:f eqn=\"sum @8 21600 0\" /><{0}:f eqn=\"prod @7 21600 pixelHeight\" /><{0}:f eqn=\"sum @10 21600 0\" /></{0}:formulas><{0}:path {1}:extrusionok=\"f\" gradientshapeok=\"t\" {1}:connecttype=\"rect\" /><{1}:lock {0}:ext=\"edit\" aspectratio=\"t\" />";
   private static final sprusca spr_u2019_;
   private static final String spr_u00B6_ = "urn:schemas-microsoft-com:office:activation";
   private static sprvqz spr_u201C_;
   public static final String spr_u2018_ = "urn:schemas-microsoft-com:office:office";
   private static sprvqz spr_u2020_;
   private static final String spr_u2026_ = "urn:schemas-microsoft-com:vml";
   private static sprvqz spr_u203C_;
   private static sprvqz spr_u201D_;
   private static final String spr_u2031_ = "urn:schemas-microsoft-com:office:powerpoint";

   public static java.lang.String spr_u2506__u2531_(com.spire.presentation.packages.sprkyq arg0, com.spire.presentation.OleObject arg1, com.spire.presentation.packages.sprdpz arg2) throws java.lang.IllegalAccessException, java.lang.InstantiationException, java.lang.reflect.InvocationTargetException {
      com.spire.presentation.drawing.GraphicFrame recoveredValue0 = ((com.spire.presentation.OleObject)(arg1)).spr_u2019_;
      com.spire.presentation.drawing.GraphicFrame recoveredValue1 = recoveredValue0;
      java.lang.String recoveredValue2 = com.spire.presentation.packages.sprfeq.spr_u2551__u2530_((com.spire.presentation.packages.sprkyq)(arg0));
      java.lang.String recoveredValue3 = recoveredValue2;
      com.spire.presentation.packages.sprhfr recoveredValue4 = ((com.spire.presentation.packages.sprkyq)(arg0)).spr_u252F__u253B_();
      java.lang.String recoveredValue5 = "shape";
      java.lang.String recoveredValue6 = "urn:schemas-microsoft-com:vml";
      com.spire.presentation.packages.sprhfr recoveredValue7 = ((com.spire.presentation.packages.sprhfr)(recoveredValue4)).spr_u25A1__u253B_((java.lang.String)(recoveredValue5), (java.lang.String)(recoveredValue6));
      com.spire.presentation.packages.sprhfr recoveredValue8 = recoveredValue7;
      java.lang.String recoveredValue9 = "wUf\u0001";
      java.lang.String recoveredValue10 = com.spire.presentation.packages.sprvqfa.spr_u2156__u201C_((java.lang.String)(recoveredValue9));
      java.lang.Object[] recoveredValue11 = new java.lang.Object[1];
      int recoveredValue12 = ((com.spire.presentation.packages.sprdpz)(arg2)).spr_u2031_;
      int recoveredValue13 = (recoveredValue12 + 1);
      ((com.spire.presentation.packages.sprdpz)(arg2)).spr_u2031_ = recoveredValue13;
      java.lang.Integer recoveredValue14 = java.lang.Integer.valueOf((int)(recoveredValue12));
      ((java.lang.Object[])(recoveredValue11))[0] = recoveredValue14;
      java.lang.String recoveredValue15 = java.lang.String.format((java.lang.String)(recoveredValue10), (java.lang.Object[])(recoveredValue11));
      java.lang.String recoveredValue16 = recoveredValue15;
      java.lang.String recoveredValue17 = "\u001e3q{q{\u001e8:{<";
      java.lang.String recoveredValue18 = com.spire.presentation.packages.sprmno.spr_u2156__u201C_((java.lang.String)(recoveredValue17));
      java.lang.Object[] recoveredValue19 = new java.lang.Object[1];
      ((java.lang.Object[])(recoveredValue19))[0] = recoveredValue16;
      java.lang.String recoveredValue20 = com.spire.presentation.packages.sprraia.spr_u215C__u2031__uFEFF__u2014_((java.lang.String)(recoveredValue18), (java.lang.Object[])(recoveredValue19));
      java.lang.String recoveredValue21 = recoveredValue20;
      java.lang.String recoveredValue22 = "id";
      java.lang.String recoveredValue23 = "";
      java.lang.String recoveredValue24 = ((com.spire.presentation.OleObject)(arg1)).spr_u201C_;
      java.lang.String recoveredValue25 = ((com.spire.presentation.packages.sprhfr)(recoveredValue8)).spr_u252E__u253B_((java.lang.String)(recoveredValue22), (java.lang.String)(recoveredValue23), (java.lang.String)(recoveredValue24));
      java.lang.String recoveredValue26 = "spid";
      java.lang.String recoveredValue27 = "urn:schemas-microsoft-com:office:office";
      java.lang.String recoveredValue28 = ((com.spire.presentation.packages.sprhfr)(recoveredValue8)).spr_u252E__u253B_((java.lang.String)(recoveredValue26), (java.lang.String)(recoveredValue27), (java.lang.String)(recoveredValue21));
      java.lang.String recoveredValue29 = "type";
      java.lang.String recoveredValue30 = "";
      java.lang.StringBuilder recoveredValue32 = new java.lang.StringBuilder();
      java.lang.String recoveredValue33 = "#";
      java.lang.StringBuilder recoveredValue34 = ((java.lang.StringBuilder)(recoveredValue32)).insert((int)(0), (java.lang.String)(recoveredValue33));
      java.lang.StringBuilder recoveredValue35 = ((java.lang.StringBuilder)(recoveredValue34)).append((java.lang.String)(recoveredValue3));
      java.lang.String recoveredValue36 = ((java.lang.StringBuilder)(recoveredValue35)).toString();
      java.lang.String recoveredValue37 = ((com.spire.presentation.packages.sprhfr)(recoveredValue8)).spr_u252E__u253B_((java.lang.String)(recoveredValue29), (java.lang.String)(recoveredValue30), (java.lang.String)(recoveredValue36));
      java.lang.StringBuilder recoveredValue41 = new java.lang.StringBuilder((java.lang.String)((com.spire.presentation.packages.sprvqfa.spr_u2156__u201C_((java.lang.String)(("\u0015=\u0016;\u0011;\n<_3\u0007!\n>\u0010&\u0000"))))));
      java.lang.StringBuilder recoveredValue42 = recoveredValue41;
      float recoveredValue43 = ((com.spire.presentation.drawing.GraphicFrame)(recoveredValue1)).getLeft();
      boolean recoveredValue44 = java.lang.Float.isNaN((float)(recoveredValue43));
      joinrecoveredValue45: {
if ((recoveredValue44 ? 1 : 0) != 0) {
         
         break joinrecoveredValue45;
      } else {
         java.lang.String recoveredValue47 = "z'$-5q:{<;5";
         java.lang.String recoveredValue48 = com.spire.presentation.packages.sprmno.spr_u2156__u201C_((java.lang.String)(recoveredValue47));
         java.lang.Object[] recoveredValue49 = new java.lang.Object[1];
         float recoveredValue50 = ((com.spire.presentation.drawing.GraphicFrame)(recoveredValue1)).getLeft();
         java.lang.String recoveredValue51 = com.spire.presentation.packages.spruwga.spr_u00AC__u06E9__uFEFF__u2014_((float)(recoveredValue50));
         ((java.lang.Object[])(recoveredValue49))[0] = recoveredValue51;
         java.lang.StringBuilder recoveredValue52 = com.spire.presentation.packages.sprghha.spr_u252B__u21C7__uFEFF__u2014_((java.lang.StringBuilder)(recoveredValue42), (java.lang.String)(recoveredValue48), (java.lang.Object[])(recoveredValue49));
         
         break joinrecoveredValue45;
      }
      }
      float recoveredValue54 = ((com.spire.presentation.drawing.GraphicFrame)(recoveredValue1)).getTop();
      boolean recoveredValue55 = java.lang.Float.isNaN((float)(recoveredValue54));
      joinrecoveredValue56: {
if ((recoveredValue55 ? 1 : 0) != 0) {
         
         break joinrecoveredValue56;
      } else {
         java.lang.String recoveredValue58 = "i\u0011=\u0015h\u001eb\u0018\"\u0011";
         java.lang.String recoveredValue59 = com.spire.presentation.packages.sprvqfa.spr_u2156__u201C_((java.lang.String)(recoveredValue58));
         java.lang.Object[] recoveredValue60 = new java.lang.Object[1];
         float recoveredValue61 = ((com.spire.presentation.drawing.GraphicFrame)(recoveredValue1)).getTop();
         java.lang.String recoveredValue62 = com.spire.presentation.packages.spruwga.spr_u00AC__u06E9__uFEFF__u2014_((float)(recoveredValue61));
         ((java.lang.Object[])(recoveredValue60))[0] = recoveredValue62;
         java.lang.StringBuilder recoveredValue63 = com.spire.presentation.packages.sprghha.spr_u252B__u21C7__uFEFF__u2014_((java.lang.StringBuilder)(recoveredValue42), (java.lang.String)(recoveredValue59), (java.lang.Object[])(recoveredValue60));
         
         break joinrecoveredValue56;
      }
      }
      float recoveredValue65 = ((com.spire.presentation.drawing.GraphicFrame)(recoveredValue1)).getWidth();
      boolean recoveredValue66 = java.lang.Float.isNaN((float)(recoveredValue65));
      joinrecoveredValue67: {
if ((recoveredValue66 ? 1 : 0) != 0) {
         
         break joinrecoveredValue67;
      } else {
         java.lang.String recoveredValue69 = "p6\"%?)q:{<;5";
         java.lang.String recoveredValue70 = com.spire.presentation.packages.sprmno.spr_u2156__u201C_((java.lang.String)(recoveredValue69));
         java.lang.Object[] recoveredValue71 = new java.lang.Object[1];
         float recoveredValue72 = ((com.spire.presentation.drawing.GraphicFrame)(recoveredValue1)).getWidth();
         java.lang.String recoveredValue73 = com.spire.presentation.packages.spruwga.spr_u00AC__u06E9__uFEFF__u2014_((float)(recoveredValue72));
         ((java.lang.Object[])(recoveredValue71))[0] = recoveredValue73;
         java.lang.StringBuilder recoveredValue74 = com.spire.presentation.packages.sprghha.spr_u252B__u21C7__uFEFF__u2014_((java.lang.StringBuilder)(recoveredValue42), (java.lang.String)(recoveredValue70), (java.lang.Object[])(recoveredValue71));
         
         break joinrecoveredValue67;
      }
      }
      float recoveredValue76 = ((com.spire.presentation.drawing.GraphicFrame)(recoveredValue1)).getHeight();
      boolean recoveredValue77 = java.lang.Float.isNaN((float)(recoveredValue76));
      joinrecoveredValue78: {
if ((recoveredValue77 ? 1 : 0) != 0) {
         
         break joinrecoveredValue78;
      } else {
         java.lang.String recoveredValue80 = "^:\u0000;\u0002:\u0011h\u001eb\u0018\"\u0011";
         java.lang.String recoveredValue81 = com.spire.presentation.packages.sprvqfa.spr_u2156__u201C_((java.lang.String)(recoveredValue80));
         java.lang.Object[] recoveredValue82 = new java.lang.Object[1];
         float recoveredValue83 = ((com.spire.presentation.drawing.GraphicFrame)(recoveredValue1)).getHeight();
         java.lang.String recoveredValue84 = com.spire.presentation.packages.spruwga.spr_u00AC__u06E9__uFEFF__u2014_((float)(recoveredValue83));
         ((java.lang.Object[])(recoveredValue82))[0] = recoveredValue84;
         java.lang.StringBuilder recoveredValue85 = com.spire.presentation.packages.sprghha.spr_u252B__u21C7__uFEFF__u2014_((java.lang.StringBuilder)(recoveredValue42), (java.lang.String)(recoveredValue81), (java.lang.Object[])(recoveredValue82));
         
         break joinrecoveredValue78;
      }
      }
      float recoveredValue87 = ((com.spire.presentation.drawing.GraphicFrame)(recoveredValue1)).getRotation();
      boolean recoveredValue88 = java.lang.Float.isNaN((float)(recoveredValue87));
      joinrecoveredValue89: {
if ((recoveredValue88 ? 1 : 0) != 0) {
         
         break joinrecoveredValue89;
      } else {
         float recoveredValue91 = ((com.spire.presentation.drawing.GraphicFrame)(recoveredValue1)).getRotation();
         int recoveredValue92 = (recoveredValue91 > 0.0F ? 1 : recoveredValue91 == 0.0F ? 0 : -1);
         if (recoveredValue92 == 0) {
            
            break joinrecoveredValue89;
         } else {
            java.lang.String recoveredValue94 = "z9.? ?($/q:{<";
            java.lang.String recoveredValue95 = com.spire.presentation.packages.sprmno.spr_u2156__u201C_((java.lang.String)(recoveredValue94));
            java.lang.Object[] recoveredValue96 = new java.lang.Object[1];
            float recoveredValue97 = ((com.spire.presentation.drawing.GraphicFrame)(recoveredValue1)).getRotation();
            java.lang.String recoveredValue98 = com.spire.presentation.packages.spruwga.spr_u00AC__u06E9__uFEFF__u2014_((float)(recoveredValue97));
            ((java.lang.Object[])(recoveredValue96))[0] = recoveredValue98;
            java.lang.StringBuilder recoveredValue99 = com.spire.presentation.packages.sprghha.spr_u252B__u21C7__uFEFF__u2014_((java.lang.StringBuilder)(recoveredValue42), (java.lang.String)(recoveredValue95), (java.lang.Object[])(recoveredValue96));
            
            break joinrecoveredValue89;
         }
      }
      }
      boolean recoveredValue101 = ((com.spire.presentation.drawing.GraphicFrame)(recoveredValue1)).isFlipX();
      joinrecoveredValue102: {
if ((recoveredValue101 ? 1 : 0) != 0) {
         java.lang.String recoveredValue103 = "i\u0003>\f\"_";
         java.lang.String recoveredValue104 = com.spire.presentation.packages.sprvqfa.spr_u2156__u201C_((java.lang.String)(recoveredValue103));
         java.lang.StringBuilder recoveredValue105 = com.spire.presentation.packages.sprghha.spr_u2018__u21C6__uFEFF__u2014_((java.lang.StringBuilder)(recoveredValue42), (java.lang.String)(recoveredValue104));
         boolean recoveredValue106 = ((com.spire.presentation.drawing.GraphicFrame)(recoveredValue1)).isFlipX();
         if ((recoveredValue106 ? 1 : 0) == 0) {
            java.lang.String recoveredValue107 = "y";
            java.lang.StringBuilder recoveredValue108 = com.spire.presentation.packages.sprghha.spr_u2018__u21C6__uFEFF__u2014_((java.lang.StringBuilder)(recoveredValue42), (java.lang.String)(recoveredValue107));
            
            break joinrecoveredValue102;
         } else {
            java.lang.String recoveredValue110 = "x";
            java.lang.StringBuilder recoveredValue111 = com.spire.presentation.packages.sprghha.spr_u2018__u21C6__uFEFF__u2014_((java.lang.StringBuilder)(recoveredValue42), (java.lang.String)(recoveredValue110));
            boolean recoveredValue112 = ((com.spire.presentation.drawing.GraphicFrame)(recoveredValue1)).isFlipY();
            if ((recoveredValue112 ? 1 : 0) == 0) {
               
               break joinrecoveredValue102;
            } else {
               java.lang.String recoveredValue114 = "k8";
               java.lang.String recoveredValue115 = com.spire.presentation.packages.sprmno.spr_u2156__u201C_((java.lang.String)(recoveredValue114));
               java.lang.StringBuilder recoveredValue116 = com.spire.presentation.packages.sprghha.spr_u2018__u21C6__uFEFF__u2014_((java.lang.StringBuilder)(recoveredValue42), (java.lang.String)(recoveredValue115));
               
               break joinrecoveredValue102;
            }
         }
      } else {
         boolean recoveredValue118 = ((com.spire.presentation.drawing.GraphicFrame)(recoveredValue1)).isFlipY();
         if ((recoveredValue118 ? 1 : 0) == 0) {
            
            break joinrecoveredValue102;
         } else {
            java.lang.String recoveredValue120 = "i\u0003>\f\"_";
            java.lang.String recoveredValue121 = com.spire.presentation.packages.sprvqfa.spr_u2156__u201C_((java.lang.String)(recoveredValue120));
            java.lang.StringBuilder recoveredValue122 = com.spire.presentation.packages.sprghha.spr_u2018__u21C6__uFEFF__u2014_((java.lang.StringBuilder)(recoveredValue42), (java.lang.String)(recoveredValue121));
            boolean recoveredValue123 = ((com.spire.presentation.drawing.GraphicFrame)(recoveredValue1)).isFlipX();
            if ((recoveredValue123 ? 1 : 0) == 0) {
               java.lang.String recoveredValue124 = "y";
               java.lang.StringBuilder recoveredValue125 = com.spire.presentation.packages.sprghha.spr_u2018__u21C6__uFEFF__u2014_((java.lang.StringBuilder)(recoveredValue42), (java.lang.String)(recoveredValue124));
               
               break joinrecoveredValue102;
            } else {
               java.lang.String recoveredValue127 = "x";
               java.lang.StringBuilder recoveredValue128 = com.spire.presentation.packages.sprghha.spr_u2018__u21C6__uFEFF__u2014_((java.lang.StringBuilder)(recoveredValue42), (java.lang.String)(recoveredValue127));
               boolean recoveredValue129 = ((com.spire.presentation.drawing.GraphicFrame)(recoveredValue1)).isFlipY();
               if ((recoveredValue129 ? 1 : 0) == 0) {
                  
                  break joinrecoveredValue102;
               } else {
                  java.lang.String recoveredValue131 = "k8";
                  java.lang.String recoveredValue132 = com.spire.presentation.packages.sprmno.spr_u2156__u201C_((java.lang.String)(recoveredValue131));
                  java.lang.StringBuilder recoveredValue133 = com.spire.presentation.packages.sprghha.spr_u2018__u21C6__uFEFF__u2014_((java.lang.StringBuilder)(recoveredValue42), (java.lang.String)(recoveredValue132));
                  
                  break joinrecoveredValue102;
               }
            }
         }
      }
      }
      java.lang.String recoveredValue135 = "style";
      java.lang.String recoveredValue136 = ((java.lang.StringBuilder)(recoveredValue42)).toString();
      ((com.spire.presentation.packages.sprhfr)(recoveredValue8)).spr_uFE3C__u253B_((java.lang.String)(recoveredValue135), (java.lang.String)(recoveredValue136));
      java.lang.String recoveredValue137 = "imagedata";
      java.lang.String recoveredValue138 = "urn:schemas-microsoft-com:vml";
      com.spire.presentation.packages.sprhfr recoveredValue139 = ((com.spire.presentation.packages.sprhfr)(recoveredValue8)).spr_u25A1__u253B_((java.lang.String)(recoveredValue137), (java.lang.String)(recoveredValue138));
      com.spire.presentation.packages.sprhfr recoveredValue140 = recoveredValue139;
      com.spire.presentation.drawing.PictureFillFormat recoveredValue141 = ((com.spire.presentation.OleObject)(arg1)).spr_u201D_;
      com.spire.presentation.PictureShape recoveredValue142 = ((com.spire.presentation.drawing.PictureFillFormat)(recoveredValue141)).getPicture();
      com.spire.presentation.drawing.IImageData recoveredValue143 = ((com.spire.presentation.PictureShape)(recoveredValue142)).getEmbedImage();
      joinrecoveredValue144: {
if (recoveredValue143 == null) {
         
         break joinrecoveredValue144;
      } else {
         java.lang.String recoveredValue146 = "relid";
         java.lang.String recoveredValue147 = "urn:schemas-microsoft-com:office:office";
         com.spire.presentation.packages.sprpcz recoveredValue148 = ((com.spire.presentation.packages.sprkyq)(arg0)).spr_u322F__u20E0__u253B_();
         java.lang.String recoveredValue149 = "http://schemas.openxmlformats.org/officeDocument/2006/relationships/image";
         com.spire.presentation.drawing.PictureFillFormat recoveredValue150 = ((com.spire.presentation.OleObject)(arg1)).spr_u201D_;
         com.spire.presentation.PictureShape recoveredValue151 = ((com.spire.presentation.drawing.PictureFillFormat)(recoveredValue150)).getPicture();
         com.spire.presentation.drawing.IImageData recoveredValue152 = ((com.spire.presentation.PictureShape)(recoveredValue151)).getEmbedImage();
         java.lang.Class recoveredValue153 = com.spire.presentation.packages.sprrar.class;
         java.lang.Object recoveredValue154 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue152), (java.lang.Class)(recoveredValue153));
         com.spire.presentation.packages.sprrar recoveredValue155 = (com.spire.presentation.packages.sprrar)((java.lang.Object)(recoveredValue154));
         java.lang.String recoveredValue156 = ((com.spire.presentation.packages.sprrar)(recoveredValue155)).spr_u25D1__u2539_();
         com.spire.presentation.packages.spredz recoveredValue157 = ((com.spire.presentation.packages.sprpcz)(recoveredValue148)).spr_u2533__u2590_((java.lang.String)(recoveredValue149), (java.lang.String)(recoveredValue156));
         java.lang.String recoveredValue158 = ((com.spire.presentation.packages.spredz)(recoveredValue157)).spr_u2539__u2018_();
         ((com.spire.presentation.packages.sprhfr)(recoveredValue140)).spr_u250F__u253B_((java.lang.String)(recoveredValue146), (java.lang.String)(recoveredValue147), (java.lang.String)(recoveredValue158));
         
         break joinrecoveredValue144;
      }
      }
      return (java.lang.String)(recoveredValue16);
   }

   public static java.lang.String spr_u00A7__u2530_(com.spire.presentation.packages.sprkyq arg0, com.spire.presentation.packages.sprkcca arg1, com.spire.presentation.packages.sprdpz arg2) throws java.lang.Exception {
      com.spire.presentation.drawing.GraphicFrame recoveredValue0 = ((com.spire.presentation.packages.sprkcca)(arg1)).getFrame();
      com.spire.presentation.drawing.GraphicFrame recoveredValue1 = recoveredValue0;
      java.lang.String recoveredValue2 = com.spire.presentation.packages.sprfeq.spr_u2551__u2530_((com.spire.presentation.packages.sprkyq)(arg0));
      java.lang.String recoveredValue3 = recoveredValue2;
      com.spire.presentation.packages.sprhfr recoveredValue4 = ((com.spire.presentation.packages.sprkyq)(arg0)).spr_u252F__u253B_();
      java.lang.String recoveredValue5 = "shape";
      java.lang.String recoveredValue6 = "urn:schemas-microsoft-com:vml";
      com.spire.presentation.packages.sprhfr recoveredValue7 = ((com.spire.presentation.packages.sprhfr)(recoveredValue4)).spr_u25A1__u253B_((java.lang.String)(recoveredValue5), (java.lang.String)(recoveredValue6));
      com.spire.presentation.packages.sprhfr recoveredValue8 = recoveredValue7;
      java.lang.String recoveredValue9 = "\r\u001dbUbU\r\u0016)Uh!f\u0018";
      java.lang.String recoveredValue10 = com.spire.presentation.packages.sprvqfa.spr_u2156__u201C_((java.lang.String)(recoveredValue9));
      java.lang.Object[] recoveredValue11 = new java.lang.Object[1];
      int recoveredValue12 = ((com.spire.presentation.packages.sprdpz)(arg2)).spr_u2031_;
      int recoveredValue13 = (recoveredValue12 + 1);
      ((com.spire.presentation.packages.sprdpz)(arg2)).spr_u2031_ = recoveredValue13;
      java.lang.Integer recoveredValue14 = java.lang.Integer.valueOf((int)(recoveredValue12));
      ((java.lang.Object[])(recoveredValue11))[0] = recoveredValue14;
      java.lang.String recoveredValue15 = com.spire.presentation.packages.sprraia.spr_u215C__u2031__uFEFF__u2014_((java.lang.String)(recoveredValue10), (java.lang.Object[])(recoveredValue11));
      java.lang.String recoveredValue16 = recoveredValue15;
      java.lang.String recoveredValue17 = "id";
      java.lang.String recoveredValue18 = "";
      java.lang.String recoveredValue19 = ((com.spire.presentation.packages.sprhfr)(recoveredValue8)).spr_u252E__u253B_((java.lang.String)(recoveredValue17), (java.lang.String)(recoveredValue18), (java.lang.String)(recoveredValue16));
      java.lang.String recoveredValue20 = "type";
      java.lang.String recoveredValue21 = "";
      java.lang.StringBuilder recoveredValue23 = new java.lang.StringBuilder();
      java.lang.String recoveredValue24 = "#";
      java.lang.StringBuilder recoveredValue25 = ((java.lang.StringBuilder)(recoveredValue23)).insert((int)(0), (java.lang.String)(recoveredValue24));
      java.lang.StringBuilder recoveredValue26 = ((java.lang.StringBuilder)(recoveredValue25)).append((java.lang.String)(recoveredValue3));
      java.lang.String recoveredValue27 = ((java.lang.StringBuilder)(recoveredValue26)).toString();
      java.lang.String recoveredValue28 = ((com.spire.presentation.packages.sprhfr)(recoveredValue8)).spr_u252E__u253B_((java.lang.String)(recoveredValue20), (java.lang.String)(recoveredValue21), (java.lang.String)(recoveredValue27));
      java.lang.StringBuilder recoveredValue32 = new java.lang.StringBuilder((java.lang.String)((com.spire.presentation.packages.sprmno.spr_u2156__u201C_((java.lang.String)(("1$2\"5\".%{*#8.'4?$"))))));
      java.lang.StringBuilder recoveredValue33 = recoveredValue32;
      float recoveredValue34 = ((com.spire.presentation.drawing.GraphicFrame)(recoveredValue1)).getLeft();
      boolean recoveredValue35 = java.lang.Float.isNaN((float)(recoveredValue34));
      joinrecoveredValue36: {
if ((recoveredValue35 ? 1 : 0) != 0) {
         
         break joinrecoveredValue36;
      } else {
         java.lang.String recoveredValue38 = "^>\u00004\u0011h\u001eb\u0018\"\u0011";
         java.lang.String recoveredValue39 = com.spire.presentation.packages.sprvqfa.spr_u2156__u201C_((java.lang.String)(recoveredValue38));
         java.lang.Object[] recoveredValue40 = new java.lang.Object[1];
         float recoveredValue41 = ((com.spire.presentation.drawing.GraphicFrame)(recoveredValue1)).getLeft();
         java.lang.String recoveredValue42 = com.spire.presentation.packages.spruwga.spr_u00AC__u06E9__uFEFF__u2014_((float)(recoveredValue41));
         ((java.lang.Object[])(recoveredValue40))[0] = recoveredValue42;
         java.lang.StringBuilder recoveredValue43 = com.spire.presentation.packages.sprghha.spr_u252B__u21C7__uFEFF__u2014_((java.lang.StringBuilder)(recoveredValue33), (java.lang.String)(recoveredValue39), (java.lang.Object[])(recoveredValue40));
         
         break joinrecoveredValue36;
      }
      }
      float recoveredValue45 = ((com.spire.presentation.drawing.GraphicFrame)(recoveredValue1)).getTop();
      boolean recoveredValue46 = java.lang.Float.isNaN((float)(recoveredValue45));
      joinrecoveredValue47: {
if ((recoveredValue46 ? 1 : 0) != 0) {
         
         break joinrecoveredValue47;
      } else {
         java.lang.String recoveredValue49 = "p5$1q:{<;5";
         java.lang.String recoveredValue50 = com.spire.presentation.packages.sprmno.spr_u2156__u201C_((java.lang.String)(recoveredValue49));
         java.lang.Object[] recoveredValue51 = new java.lang.Object[1];
         float recoveredValue52 = ((com.spire.presentation.drawing.GraphicFrame)(recoveredValue1)).getTop();
         java.lang.String recoveredValue53 = com.spire.presentation.packages.spruwga.spr_u00AC__u06E9__uFEFF__u2014_((float)(recoveredValue52));
         ((java.lang.Object[])(recoveredValue51))[0] = recoveredValue53;
         java.lang.StringBuilder recoveredValue54 = com.spire.presentation.packages.sprghha.spr_u252B__u21C7__uFEFF__u2014_((java.lang.StringBuilder)(recoveredValue33), (java.lang.String)(recoveredValue50), (java.lang.Object[])(recoveredValue51));
         
         break joinrecoveredValue47;
      }
      }
      float recoveredValue56 = ((com.spire.presentation.drawing.GraphicFrame)(recoveredValue1)).getWidth();
      boolean recoveredValue57 = java.lang.Float.isNaN((float)(recoveredValue56));
      joinrecoveredValue58: {
if ((recoveredValue57 ? 1 : 0) != 0) {
         
         break joinrecoveredValue58;
      } else {
         java.lang.String recoveredValue60 = "i\u0012;\u0001&\rh\u001eb\u0018\"\u0011";
         java.lang.String recoveredValue61 = com.spire.presentation.packages.sprvqfa.spr_u2156__u201C_((java.lang.String)(recoveredValue60));
         java.lang.Object[] recoveredValue62 = new java.lang.Object[1];
         float recoveredValue63 = ((com.spire.presentation.drawing.GraphicFrame)(recoveredValue1)).getWidth();
         java.lang.String recoveredValue64 = com.spire.presentation.packages.spruwga.spr_u00AC__u06E9__uFEFF__u2014_((float)(recoveredValue63));
         ((java.lang.Object[])(recoveredValue62))[0] = recoveredValue64;
         java.lang.StringBuilder recoveredValue65 = com.spire.presentation.packages.sprghha.spr_u252B__u21C7__uFEFF__u2014_((java.lang.StringBuilder)(recoveredValue33), (java.lang.String)(recoveredValue61), (java.lang.Object[])(recoveredValue62));
         
         break joinrecoveredValue58;
      }
      }
      float recoveredValue67 = ((com.spire.presentation.drawing.GraphicFrame)(recoveredValue1)).getHeight();
      boolean recoveredValue68 = java.lang.Float.isNaN((float)(recoveredValue67));
      joinrecoveredValue69: {
if ((recoveredValue68 ? 1 : 0) != 0) {
         
         break joinrecoveredValue69;
      } else {
         java.lang.String recoveredValue71 = "z#$\"&#5q:{<;5";
         java.lang.String recoveredValue72 = com.spire.presentation.packages.sprmno.spr_u2156__u201C_((java.lang.String)(recoveredValue71));
         java.lang.Object[] recoveredValue73 = new java.lang.Object[1];
         float recoveredValue74 = ((com.spire.presentation.drawing.GraphicFrame)(recoveredValue1)).getHeight();
         java.lang.String recoveredValue75 = com.spire.presentation.packages.spruwga.spr_u00AC__u06E9__uFEFF__u2014_((float)(recoveredValue74));
         ((java.lang.Object[])(recoveredValue73))[0] = recoveredValue75;
         java.lang.StringBuilder recoveredValue76 = com.spire.presentation.packages.sprghha.spr_u252B__u21C7__uFEFF__u2014_((java.lang.StringBuilder)(recoveredValue33), (java.lang.String)(recoveredValue72), (java.lang.Object[])(recoveredValue73));
         
         break joinrecoveredValue69;
      }
      }
      float recoveredValue78 = ((com.spire.presentation.drawing.GraphicFrame)(recoveredValue1)).getRotation();
      boolean recoveredValue79 = java.lang.Float.isNaN((float)(recoveredValue78));
      joinrecoveredValue80: {
if ((recoveredValue79 ? 1 : 0) != 0) {
         
         break joinrecoveredValue80;
      } else {
         float recoveredValue82 = ((com.spire.presentation.drawing.GraphicFrame)(recoveredValue1)).getRotation();
         int recoveredValue83 = (recoveredValue82 > 0.0F ? 1 : recoveredValue82 == 0.0F ? 0 : -1);
         if (recoveredValue83 == 0) {
            
            break joinrecoveredValue80;
         } else {
            java.lang.String recoveredValue85 = "^ \n&\u0004&\f=\u000bh\u001eb\u0018";
            java.lang.String recoveredValue86 = com.spire.presentation.packages.sprvqfa.spr_u2156__u201C_((java.lang.String)(recoveredValue85));
            java.lang.Object[] recoveredValue87 = new java.lang.Object[1];
            float recoveredValue88 = ((com.spire.presentation.drawing.GraphicFrame)(recoveredValue1)).getRotation();
            java.lang.String recoveredValue89 = com.spire.presentation.packages.spruwga.spr_u00AC__u06E9__uFEFF__u2014_((float)(recoveredValue88));
            ((java.lang.Object[])(recoveredValue87))[0] = recoveredValue89;
            java.lang.StringBuilder recoveredValue90 = com.spire.presentation.packages.sprghha.spr_u252B__u21C7__uFEFF__u2014_((java.lang.StringBuilder)(recoveredValue33), (java.lang.String)(recoveredValue86), (java.lang.Object[])(recoveredValue87));
            
            break joinrecoveredValue80;
         }
      }
      }
      boolean recoveredValue92 = ((com.spire.presentation.drawing.GraphicFrame)(recoveredValue1)).isFlipX();
      joinrecoveredValue93: {
if ((recoveredValue92 ? 1 : 0) != 0) {
         java.lang.String recoveredValue94 = "p''(;{";
         java.lang.String recoveredValue95 = com.spire.presentation.packages.sprmno.spr_u2156__u201C_((java.lang.String)(recoveredValue94));
         java.lang.StringBuilder recoveredValue96 = com.spire.presentation.packages.sprghha.spr_u2018__u21C6__uFEFF__u2014_((java.lang.StringBuilder)(recoveredValue33), (java.lang.String)(recoveredValue95));
         boolean recoveredValue97 = ((com.spire.presentation.drawing.GraphicFrame)(recoveredValue1)).isFlipX();
         joinrecoveredValue98: {
   if ((recoveredValue97 ? 1 : 0) == 0) {
            
            break joinrecoveredValue98;
         } else {
            java.lang.String recoveredValue100 = "r\u001d";
            java.lang.String recoveredValue101 = com.spire.presentation.packages.sprvqfa.spr_u2156__u201C_((java.lang.String)(recoveredValue100));
            java.lang.StringBuilder recoveredValue102 = com.spire.presentation.packages.sprghha.spr_u2018__u21C6__uFEFF__u2014_((java.lang.StringBuilder)(recoveredValue33), (java.lang.String)(recoveredValue101));
            
            break joinrecoveredValue98;
         }
         }
         boolean recoveredValue104 = ((com.spire.presentation.drawing.GraphicFrame)(recoveredValue1)).isFlipY();
         if ((recoveredValue104 ? 1 : 0) == 0) {
            
            break joinrecoveredValue93;
         } else {
            java.lang.String recoveredValue106 = "k8";
            java.lang.String recoveredValue107 = com.spire.presentation.packages.sprmno.spr_u2156__u201C_((java.lang.String)(recoveredValue106));
            java.lang.StringBuilder recoveredValue108 = com.spire.presentation.packages.sprghha.spr_u2018__u21C6__uFEFF__u2014_((java.lang.StringBuilder)(recoveredValue33), (java.lang.String)(recoveredValue107));
            
            break joinrecoveredValue93;
         }
      } else {
         boolean recoveredValue110 = ((com.spire.presentation.drawing.GraphicFrame)(recoveredValue1)).isFlipY();
         if ((recoveredValue110 ? 1 : 0) == 0) {
            
            break joinrecoveredValue93;
         } else {
            java.lang.String recoveredValue112 = "p''(;{";
            java.lang.String recoveredValue113 = com.spire.presentation.packages.sprmno.spr_u2156__u201C_((java.lang.String)(recoveredValue112));
            java.lang.StringBuilder recoveredValue114 = com.spire.presentation.packages.sprghha.spr_u2018__u21C6__uFEFF__u2014_((java.lang.StringBuilder)(recoveredValue33), (java.lang.String)(recoveredValue113));
            boolean recoveredValue115 = ((com.spire.presentation.drawing.GraphicFrame)(recoveredValue1)).isFlipX();
            joinrecoveredValue116: {
      if ((recoveredValue115 ? 1 : 0) == 0) {
               
               break joinrecoveredValue116;
            } else {
               java.lang.String recoveredValue118 = "r\u001d";
               java.lang.String recoveredValue119 = com.spire.presentation.packages.sprvqfa.spr_u2156__u201C_((java.lang.String)(recoveredValue118));
               java.lang.StringBuilder recoveredValue120 = com.spire.presentation.packages.sprghha.spr_u2018__u21C6__uFEFF__u2014_((java.lang.StringBuilder)(recoveredValue33), (java.lang.String)(recoveredValue119));
               
               break joinrecoveredValue116;
            }
            }
            boolean recoveredValue122 = ((com.spire.presentation.drawing.GraphicFrame)(recoveredValue1)).isFlipY();
            if ((recoveredValue122 ? 1 : 0) == 0) {
               
               break joinrecoveredValue93;
            } else {
               java.lang.String recoveredValue124 = "k8";
               java.lang.String recoveredValue125 = com.spire.presentation.packages.sprmno.spr_u2156__u201C_((java.lang.String)(recoveredValue124));
               java.lang.StringBuilder recoveredValue126 = com.spire.presentation.packages.sprghha.spr_u2018__u21C6__uFEFF__u2014_((java.lang.StringBuilder)(recoveredValue33), (java.lang.String)(recoveredValue125));
               
               break joinrecoveredValue93;
            }
         }
      }
      }
      java.lang.String recoveredValue128 = "imagedata";
      java.lang.String recoveredValue129 = "style";
      java.lang.String recoveredValue130 = ((java.lang.StringBuilder)(recoveredValue33)).toString();
      ((com.spire.presentation.packages.sprhfr)(recoveredValue8)).spr_uFE3C__u253B_((java.lang.String)(recoveredValue129), (java.lang.String)(recoveredValue130));
      com.spire.presentation.ActiveSlide recoveredValue131 = ((com.spire.presentation.packages.sprkcca)(arg1)).getSlide();
      com.spire.presentation.TextLineFormat recoveredValue132 = ((com.spire.presentation.packages.sprkcca)(arg1)).getLine();
      com.spire.presentation.drawing.FillFormat recoveredValue133 = ((com.spire.presentation.packages.sprkcca)(arg1)).getFill();
      com.spire.presentation.packages.sprfeq.spr_u2513__u2530_((com.spire.presentation.ActiveSlide)(recoveredValue131), (com.spire.presentation.packages.sprhfr)(recoveredValue8), (com.spire.presentation.TextLineFormat)(recoveredValue132), (com.spire.presentation.drawing.FillFormat)(recoveredValue133));
      java.lang.String recoveredValue134 = "urn:schemas-microsoft-com:vml";
      com.spire.presentation.packages.sprhfr recoveredValue135 = ((com.spire.presentation.packages.sprhfr)(recoveredValue8)).spr_u25A1__u253B_((java.lang.String)(recoveredValue128), (java.lang.String)(recoveredValue134));
      java.lang.String recoveredValue136 = "relid";
      java.lang.String recoveredValue137 = "urn:schemas-microsoft-com:office:office";
      com.spire.presentation.packages.sprpcz recoveredValue138 = ((com.spire.presentation.packages.sprkyq)(arg0)).spr_u322F__u20E0__u253B_();
      java.lang.String recoveredValue139 = "http://schemas.openxmlformats.org/officeDocument/2006/relationships/image";
      com.spire.presentation.packages.sprrar recoveredValue140 = ((com.spire.presentation.packages.sprkcca)(arg1)).spr_u246B__u2153_();
      java.lang.String recoveredValue141 = ((com.spire.presentation.packages.sprrar)(recoveredValue140)).spr_u25D1__u2539_();
      com.spire.presentation.packages.spredz recoveredValue142 = ((com.spire.presentation.packages.sprpcz)(recoveredValue138)).spr_u2533__u2590_((java.lang.String)(recoveredValue139), (java.lang.String)(recoveredValue141));
      java.lang.String recoveredValue143 = ((com.spire.presentation.packages.spredz)(recoveredValue142)).spr_u2539__u2018_();
      ((com.spire.presentation.packages.sprhfr)(recoveredValue135)).spr_u250F__u253B_((java.lang.String)(recoveredValue136), (java.lang.String)(recoveredValue137), (java.lang.String)(recoveredValue143));
      com.spire.presentation.drawing.GraphicalNodeLocking recoveredValue144 = ((com.spire.presentation.packages.sprkcca)(arg1)).getShapeLocking();
      com.spire.presentation.packages.sprfeq.spr_u2543__u2530_((com.spire.presentation.packages.sprhfr)(recoveredValue8), (com.spire.presentation.BaseShapeLocking)(recoveredValue144));
      com.spire.presentation.packages.sprehca recoveredValue145 = ((com.spire.presentation.packages.sprkcca)(arg1)).spr_u00A9_;
      ((com.spire.presentation.packages.sprehca)(recoveredValue145)).spr_u203B__u253A_((com.spire.presentation.packages.sprhfr)(recoveredValue8));
      return (java.lang.String)(recoveredValue16);
   }

   public static void spr_u25CF__u2531_(com.spire.presentation.packages.sprhfr arg0, com.spire.presentation.drawing.ColorFormat arg1, com.spire.presentation.ActiveSlide arg2, java.lang.String arg3, java.lang.String arg4, java.lang.String arg5, java.lang.String arg6) {
      java.lang.String recoveredValue0 = com.spire.presentation.packages.sprfeq.spr_u215C__u2531_((com.spire.presentation.drawing.ColorFormat)(arg1), (com.spire.presentation.ActiveSlide)(arg2));
      java.lang.String recoveredValue1 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u252E__u253B_((java.lang.String)(arg3), (java.lang.String)(arg4), (java.lang.String)(recoveredValue0));
      com.spire.presentation.packages.sprodr recoveredValue2 = com.spire.presentation.packages.sprodr.spr_u201D_;
      com.spire.presentation.packages.sprmqja recoveredValue3 = ((com.spire.presentation.drawing.ColorFormat)(arg1)).spr_u258B__u2547_((com.spire.presentation.ActiveSlide)(arg2), (com.spire.presentation.packages.sprodr)(recoveredValue2));
      byte recoveredValue4 = ((com.spire.presentation.packages.sprmqja)(recoveredValue3)).spr_u2026__u00A9_();
      byte recoveredValue5 = recoveredValue4;
      int recoveredValue6 = (recoveredValue5 & 255);
      if (recoveredValue6 >= 255) {
         return;
      } else {
         java.lang.String recoveredValue7 = java.lang.Byte.toString((byte)(recoveredValue5));
         java.lang.String recoveredValue8 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u252E__u253B_((java.lang.String)(arg5), (java.lang.String)(arg6), (java.lang.String)(recoveredValue7));
         return;
      }
   }

   public static void spr_u2500__u2530_/* $VF was: spr_u2500__u2530_*/(sprhfr vmlElem, ColorFormat color, ActiveSlide slide, String colorName, String opacityName) {
      spr_u25CF__u2531_(vmlElem, color, slide, colorName, "", opacityName, "");
   }

   static {
      String[] var10002 = new String[5];
      boolean var10004 = true;
      var10002[0] = "single";
      var10002[1] = "thinthin";
      var10002[2] = "thinthick";
      var10002[3] = "thickthin";
      var10002[4] = "thickbetweenthin";
      spr_u203C_ = new sprvqz(var10002);
      var10002 = new String[3];
      var10004 = true;
      var10002[0] = "round";
      var10002[1] = "bevel";
      var10002[2] = "miter";
      spr_u201D_ = new sprvqz(var10002);
      var10002 = new String[11];
      var10004 = true;
      var10002[0] = "solid";
      var10002[1] = "dot";
      var10002[2] = "dash";
      var10002[3] = "longdash";
      var10002[4] = "dashdot";
      var10002[5] = "longdashdot";
      var10002[6] = "longdashdotdot";
      var10002[7] = "shortdash";
      var10002[8] = "shortdot";
      var10002[9] = "shortdashdot";
      var10002[10] = "shortdashdotdot";
      spr_u201C_ = new sprvqz(var10002);
      var10002 = new String[3];
      var10004 = true;
      var10002[0] = "round";
      var10002[1] = "square";
      var10002[2] = "flat";
      spr_u2020_ = new sprvqz(var10002);
      String[] var10000 = new String[4];
      boolean var3 = true;
      var10000[0] = "fill";
      var10000[1] = "fillback";
      var10000[2] = "line";
      var10000[3] = "lineback";
      spr_u2022_ = var10000;
      var10002 = new String[6];
      var10004 = true;
      var10002[0] = "solid";
      var10002[1] = "gradient";
      var10002[2] = "gradientradial";
      var10002[3] = "pattern";
      var10002[4] = "tile";
      var10002[5] = "frame";
      spr_u2019_ = new sprusca(var10002);
   }

   public static void spr_u2242__u2530_/* $VF was: spr_u2242__u2530_*/(sprkyq vmlDoc, ActiveSlide slide, sprtyba loadContext) throws Exception {
      sprhfr[] a = vmlDoc.spr_u252F__u253B_().spr_u2122__u253C_("shape", "urn:schemas-microsoft-com:vml");
      spralq ax = null;
      sprhfr[] axx = a;
      int axxx = a.length;

      int axxxx;
      for (int var10000 = axxxx = 0; var10000 < axxx; var10000 = ++axxxx) {
         sprhfr axxxxx = axx[axxxx];

         try {
            String axxxxxx = axxxxx.spr_u258B__u253B_("id", "");
            String axxxxxxx = axxxxx.spr_u258B__u253B_("spid", "urn:schemas-microsoft-com:office:office");
            String axxxxxxxx = null;
            ISlideComponent axxxxxxxxx;
            if ((axxxxxxxxx = loadContext.spr_u2518__u2155_(axxxxxx)) == null
               && !"".equals(axxxxxxx)
               && (axxxxxxxxx = loadContext.spr_u2518__u2155_(axxxxxxx)) == null
               && axxxxxxx.startsWith(sprvqfa.spr_u2156__u201C_("\r\u001d"))) {
               int axxxxxxxxxx;
               var10000 = axxxxxxxxxx = 2;

               while (var10000 < axxxxxxx.length() && axxxxxxx.charAt(axxxxxxxxxx) >= '0' && axxxxxxx.charAt(axxxxxxxxxx) <= '9') {
                  var10000 = ++axxxxxxxxxx;
               }

               if (axxxxxxxxxx + 2 != axxxxxxx.length() && axxxxxxx.charAt(axxxxxxxxxx) == '_' && axxxxxxx.charAt(axxxxxxxxxx + 1) == 's') {
                  axxxxxxxxxx += 2;
                  axxxxxxxx = axxxxxxx.substring(axxxxxxxxxx);
                  axxxxxxxxx = loadContext.spr_u2518__u2155_(axxxxxxxx);
               }
            }

            int axxxxxxxxxx = 1;
            if (axxxxxxxxx == null && (axxxxxx != null && !"".equals(axxxxxx) || axxxxxxx != null && !"".equals(axxxxxxx))) {
               if (ax == null) {
                  ax = spr_u2514__u2531_(vmlDoc.spr_u2046_, slide.spr_u203B__u2591_().spr_u00AE_.spr_u2018_);
               }

               axxxxxxxxxx = ax.containsKey(axxxxxx) || ax.containsKey(axxxxxxx) || axxxxxxxx != null && ax.containsKey(axxxxxxxx) ? 0 : 1;
            }

            if (axxxxxxxxxx != 0) {
               if (axxxxxxxxx != null && !(axxxxxxxxx instanceof Shape)) {
                  spr_u257E__u2531_(vmlDoc.spr_u2046_, slide, (OleObject)axxxxxxxxx, axxxxx);
               } else {
                  spr_u2512__u2530_(vmlDoc.spr_u2046_, slide, (Shape)axxxxxxxxx, axxxxx);
               }
            }
         } catch (Exception var14) {
            spraqaa.spr_u232C__u25A4_(var14);
         }
      }
   }

   public static void spr_u257E__u2531_/* $VF was: spr_u257E__u2531_*/(sprqkz _package, ActiveSlide slide, OleObject control, sprhfr vmlShapeElem) throws DocumentEditException {
      spralq a = spr_u2594__u2531_(vmlShapeElem.spr_u251B__u253B_("style"));
      float ax = new sprxcq((String)a.get("left")).spr_u2516__u2530_();
      float axx = new sprxcq((String)a.get("top")).spr_u2516__u2530_();
      float axxx = new sprxcq((String)a.get("width")).spr_u2516__u2530_();
      float axxxx = new sprxcq((String)a.get("height")).spr_u2516__u2530_();
      float axxxxx = 0.0F;
      int axxxxxx = 0;
      int axxxxxxx = 0;
      String axxxxxxxx = (String)a.get("rotation");
      String axxxxxxxxx = (String)a.get("flip");
      if (axxxxxxxx != null) {
         axxxxx = new sprxcq(axxxxxxxx).spr_u2555__u2531_();
      }

      if (axxxxxxxxx != null) {
         sprxcq axxxxxxxxxx = new sprxcq(axxxxxxxxx);

         String axxxxxxxxxxx;
         while (!"".equals(axxxxxxxxxxx = axxxxxxxxxx.spr_u2510__u2530_())) {
            if ("x".equals(axxxxxxxxxxx)) {
               axxxxxx = 1;
            } else if ("y".equals(axxxxxxxxxxx)) {
               axxxxxxx = 1;
            }
         }
      }

      if (control.getPictureFill().getPicture().getEmbedImage() == null) {
         sprhfr axxxxxxxxxx = vmlShapeElem.spr_u2120__u253A_("imagedata", "urn:schemas-microsoft-com:vml");
         control.spr_u201D_.getPicture().setEmbedImage(spr_u25A1__u2531_(_package, axxxxxxxxxx));
      }

      control.spr_u2019_ = new GraphicFrame(ax, axx, axxx, axxxx, axxxxxx != 0, axxxxxxx != 0, axxxxx);
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static void spr_u222F__u2530_/* $VF was: spr_u222F__u2530_*/(sprqkz _package, FillFormat fillFormat, TextLineFormat textLineFormat, sprhfr element) throws Exception {
      sprhfr a = element.spr_u2120__u253A_("fill", "urn:schemas-microsoft-com:vml");
      sprhfr ax = element.spr_u2120__u253A_("stroke", "urn:schemas-microsoft-com:vml");
      String axx = element.spr_u258A__u253B_("fillcolor", "", "");
      String axxx = null;
      String axxxx = null;
      float axxxxx = 1.0F;
      float axxxxxx = 1.0F;
      boolean axxxxxxx = element.spr_u00AE__u253C_("filled", "", false);
      if (a != null) {
         axx = a.spr_u258A__u253B_("color", "", axx);
         axxxxxxx = a.spr_u00AE__u253C_("on", "", axxxxxxx);
         axxxxx = new sprxcq(a.spr_u258A__u253B_("opacity", "", "1")).spr_u2555__u2531_();
         if (axxxxxxx) {
            switch (spr_u2019_.spr_u2327__u2157_(a.spr_u258A__u253B_("type", "", "solid").toLowerCase(sprvfja.spr_u2522__u232C__uFEFF__u2014_(sprvfja.spr_u2042__u2243__uFEFF__u2014_())))) {
               case 0:

                  fillFormat.setFillType(FillFormatType.SOLID);
                  break;
               case 1:
                  fillFormat.setFillType(FillFormatType.GRADIENT);
                  fillFormat.getGradient().setGradientShape(GradientShapeType.LINEAR);
                  fillFormat.getGradient().getLinearGradientFill().setAngle(new sprxcq(a.spr_u258A__u253B_("angle", "", "0")).spr_u2555__u2531_());
                  fillFormat.getGradient().getLinearGradientFill().isScaled(TriState.TRUE);
                  axxxxxx = new sprxcq(a.spr_u258A__u253B_("opacity2", "urn:schemas-microsoft-com:office:office", "1")).spr_u2555__u2531_();
                  axxxx = a.spr_u258A__u253B_("color2", "", null);
                  axxx = a.spr_u251B__u253B_("colors");
                  break;
               case 2:
                  fillFormat.setFillType(FillFormatType.GRADIENT);
                  fillFormat.getGradient().setGradientShape(GradientShapeType.RECTANGLE);
                  axxxxxx = new sprxcq(a.spr_u258A__u253B_("opacity2", "", "1")).spr_u2555__u2531_();
                  axxxx = a.spr_u258A__u253B_("color2", "", null);
                  axxx = a.spr_u251B__u253B_("colors");
                  sprxcq axxxxxxxx;
                  float axxxxxxxxx = (axxxxxxxx = new sprxcq(a.spr_u258A__u253B_("focusposition", "", sprmno.spr_u2156__u201C_("qetgqet")))).spr_u2555__u2531_();
                  float axxxxxxxxxx = 0.0F;
                  if (Float.isNaN(axxxxxxxxx)) {
                     axxxxxxxxx = 0.0F;
                  }

                  axxxxxxxx.spr_u2326__u2530_();
                  if (axxxxxxxx.spr_u222C__u2530_() > 0) {
                     axxxxxxxx.spr_u257E__u2514_();
                     axxxxxxxxxx = axxxxxxxx.spr_u2555__u2531_();
                  }

                  if (Float.isNaN(axxxxxxxxxx)) {
                     axxxxxxxxxx = 0.0F;
                  }

                  fillFormat.getGradient().spr_u00A9_ = new RelativeRectangle(axxxxxxxxx, axxxxxxxxxx, 0.0F, 0.0F);
                  break;
               case 3:
                  fillFormat.setFillType(FillFormatType.PATTERN);
                  axxxxxx = new sprxcq(a.spr_u258A__u253B_("opacity2", "", "1")).spr_u2555__u2531_();
                  axxxx = a.spr_u258A__u253B_("color2", "", null);
                  break;
               case 4:
                  fillFormat.setFillType(FillFormatType.PICTURE);
                  fillFormat.getPictureFill().setFillType(PictureFillType.TILE);
                  fillFormat.getPictureFill().getPicture().setEmbedImage(spr_u25A1__u2531_(_package, a));
                  break;
               case 5:
                  fillFormat.setFillType(FillFormatType.PICTURE);
                  fillFormat.getPictureFill().setFillType(PictureFillType.STRETCH);
                  fillFormat.getPictureFill().getPicture().setEmbedImage(spr_u25A1__u2531_(_package, a));
            }
         }
      } else if (axxxxxxx) {
         fillFormat.setFillType(FillFormatType.SOLID);
      }

      if (!axxxxxxx) {
         fillFormat.setFillType(FillFormatType.NONE);
      }

      boolean var24 = element.spr_u00AE__u253C_("stroked", "", false);
      String axxxxxxxxxxx = element.spr_u258A__u253B_("strokecolor", "", "");
      String axxxxxxxxxxxx = null;
      float axxxxxxxxxxxxx = 1.0F;
      String axxxxxxxxxxxxxx = element.spr_u258A__u253B_("strokeweight", "", "");
      if (ax != null) {
               var24 = ax.spr_u00AE__u253C_("on", "", var24);
         axxxxxxxxxxxxxx = ax.spr_u258A__u253B_("weight", "", axxxxxxxxxxxxxx);
         axxxxxxxxxxx = ax.spr_u258A__u253B_("color", "", axxxxxxxxxxx);
         if (var24) {
            axxxxxxxxxxxxx = new sprxcq(ax.spr_u258A__u253B_("opacity", "", "1")).spr_u2555__u2531_();
            axxxxxxxxxxxx = ax.spr_u258A__u253B_("color2", "", null);
            textLineFormat.getFillFormat().setFillType(FillFormatType.SOLID);
            textLineFormat.setWidth(new sprxcq(axxxxxxxxxxxxxx).spr_u2516__u2530_());
            textLineFormat.setStyle(
               TextLineStyle.getTextLineStyleFromValue(spr_u203C_.spr_u251A_(ax.spr_u258A__u253B_("linestyle", "", "single").toLowerCase(sprvfja.spr_u2522__u232C__uFEFF__u2014_(sprvfja.spr_u2042__u2243__uFEFF__u2014_()))))
            );
            textLineFormat.setJoinStyle(
               LineJoinType.getLineJoinTypeFromValue(spr_u201D_.spr_u251A_(ax.spr_u258A__u253B_("joinstyle", "", "round").toLowerCase(sprvfja.spr_u2522__u232C__uFEFF__u2014_(sprvfja.spr_u2042__u2243__uFEFF__u2014_()))))
            );
            if (textLineFormat.getJoinStyle() == LineJoinType.MITER) {
               textLineFormat.setMiterLimit(new sprxcq(ax.spr_u258A__u253B_("miterlimit", "", sprvqfa.spr_u2156__u201C_("]"))).spr_u2555__u2531_());
            }

            String axxxxxxxxxxxxxxx = ax.spr_u258A__u253B_("dashstyle", "", "solid").toLowerCase(sprvfja.spr_u2522__u232C__uFEFF__u2014_(sprvfja.spr_u2042__u2243__uFEFF__u2014_()));
            sprxcq axxxxxxxxxxxxxxxx;
            sprxcq var10000 = axxxxxxxxxxxxxxxx = new sprxcq(axxxxxxxxxxxxxxx);
            var10000.spr_u2326__u2530_();
            TextLineFormat var40;
            if (var10000.spr_u2516__u2531_() >= '0' && axxxxxxxxxxxxxxxx.spr_u2516__u2531_() <= '9') {
               ArrayList<Float> axxxxxxxxxxxxxxxxx = new ArrayList<>();
               var10000 = axxxxxxxxxxxxxxxx;

               float axxxxxxxxxxxxxxxxxx;
               while (!Float.isNaN(axxxxxxxxxxxxxxxxxx = var10000.spr_u2555__u2531_())) {
                  var10000 = axxxxxxxxxxxxxxxx;
                  sprovja.spr_u25D0__u2444__uFEFF__u2014_(axxxxxxxxxxxxxxxxx, axxxxxxxxxxxxxxxxxx);
               }

               textLineFormat.setDashStyle(LineDashStyleType.CUSTOM);
               Float[] var10001 = new Float[0];
               boolean var10003 = true;
               Float[] axxxxxxxxxxxxxxxxxxx;
               float[] var42 = new float[(axxxxxxxxxxxxxxxxxxx = axxxxxxxxxxxxxxxxx.toArray(var10001)).length];
               boolean var10002 = true;
               float[] axxxxxxxxxxxxxxxxxxxx = var42;

               int axxxxxxxxxxxxxxxxxxxxx;
               for (int var43 = axxxxxxxxxxxxxxxxxxxxx = 0; var43 < axxxxxxxxxxxxxxxxxxx.length; var43 = axxxxxxxxxxxxxxxxxxxxx) {
                  int var52 = axxxxxxxxxxxxxxxxxxxxx;
                  float var53 = axxxxxxxxxxxxxxxxxxx[axxxxxxxxxxxxxxxxxxxxx];
                  axxxxxxxxxxxxxxxxxxxxx++;
                  axxxxxxxxxxxxxxxxxxxx[var52] = var53;
               }

               var40 = textLineFormat;
               textLineFormat.spr_u232D__u2520_(axxxxxxxxxxxxxxxxxxxx);
            } else {
               var40 = textLineFormat;
               textLineFormat.setDashStyle(LineDashStyleType.getLineDashStyleTypeFromValue(spr_u201C_.spr_u251A_(axxxxxxxxxxxxxxx)));
            }

            var40.setCapStyle(LineCapStyle.getLineCapStyleFromValue(spr_u2020_.spr_u251A_(ax.spr_u258A__u253B_("capstyle", "", "flat"))));
         }
      }

      ColorFormat[] var44 = new ColorFormat[4];
      boolean var54 = true;
      ColorFormat[] colorFormats = var44;
      int processedMask = 0;
      TextLineFormat var45;
      switch (sprxbq.spr_u201D_[fillFormat.getFillType().ordinal()]) {
         case 1:

            colorFormats[0] = fillFormat.getSolidColor();
            colorFormats[1] = fillFormat.getPattern().getBackgroundColor();
            var45 = textLineFormat;
            break;
         case 2:
            fillFormat.getGradient().getGradientStops().append(0.0F, KnownColors.BLACK);
            fillFormat.getGradient().getGradientStops().append(1.0F, KnownColors.WHITE);
            colorFormats[0] = fillFormat.getGradient().getGradientStops().get(0).getColor();
            colorFormats[1] = fillFormat.getGradient().getGradientStops().get(1).getColor();
            var45 = textLineFormat;
            break;
         case 3:
            colorFormats[0] = fillFormat.getPattern().getForegroundColor();
            colorFormats[1] = fillFormat.getPattern().getBackgroundColor();
            var45 = textLineFormat;
            break;
         default:
            var45 = textLineFormat;
      }

      if (var45.getFillFormat().getFillType() == FillFormatType.SOLID) {
         colorFormats[2] = textLineFormat.getFillFormat().getSolidFillColor();
         colorFormats[3] = textLineFormat.getFillFormat().getPattern().getBackgroundColor();
      }

      String[] var46 = new String[4];
      var54 = true;
      var46[0] = axx;
      var46[1] = axxxx;
      var46[2] = axxxxxxxxxxx;
      var46[3] = axxxxxxxxxxxx;
      String[] colorNames = var46;

      int previousMask;
      do {
         previousMask = processedMask;

         int var33;
         for (int var47 = var33 = 0; var47 < colorNames.length; var47 = ++var33) {
            if ((processedMask & 0xFF & 1 << var33) == 0) {
               int axxxxxxxxxxxxxxxxx = 1;
               if (colorNames[var33] != null && !"".equals(colorNames[var33])) {
                  int var39;
                  int var48 = var39 = 0;
                  int var49;

                  while (true) {
                     if (var48 >= colorNames.length) {
                        var49 = axxxxxxxxxxxxxxxxx;
                        break;
                     }

                     if ((processedMask & 0xFF & 1 << var39) == 0 && colorNames[var33].indexOf(spr_u2022_[var39]) >= 0) {
                        byte var37;
                        var49 = var37 = 0;
                        break;
                     }

                     var48 = ++var39;
                  }

                  if (var49 != 0) {
                     if (colorNames[var33] != null) {
                        new sprxcq(colorNames[var33])
                           .spr_u06E9__u2530_(colorFormats[var33], colorFormats[0], colorFormats[1], colorFormats[2], colorFormats[3]);
                     }

                     processedMask |= (byte)(1 << var33);
                  }
               } else {
                  processedMask |= (byte)(1 << var33);
               }
            }
         }
      } while (processedMask != previousMask);

      int var34;
      for (int var50 = var34 = 0; var50 < colorNames.length; var50 = ++var34) {
         if ((processedMask & 0xFF & 1 << var34) == 0) {
            new sprxcq(colorNames[var34]).spr_u250C__u2530_(colorFormats[var34]);
         }
      }

      if (axxxxx < 1.0F) {
         colorFormats[0].spr_u2122__u2557_().spr_u2551__u2539_(sprydr.spr_u2022_, axxxxx);
      }

      if (axxxxxx < 1.0F) {
         colorFormats[1].spr_u2122__u2557_().spr_u2551__u2539_(sprydr.spr_u2022_, axxxxxx);
      }

      if (axxxxxxxxxxxxx < 1.0F) {
         colorFormats[2].spr_u2122__u2557_().spr_u2551__u2539_(sprydr.spr_u2022_, axxxxxxxxxxxxx);
      }

      if (fillFormat.getFillType() == FillFormatType.GRADIENT && axxx != null && !"".equals(axxx)) {
         fillFormat.getGradient().getGradientStops().removeAll();
         sprxcq var35;
         sprxcq var51 = var35 = new sprxcq(axxx);
         var51.spr_u2326__u2530_();

         float var38;
         while (var51.spr_u222C__u2530_() > 0 && !Float.isNaN(var38 = var35.spr_u2555__u2531_())) {
            fillFormat.getGradient().getGradientStops().append(var38, KnownColors.NONE);
            var35.spr_u06E9__u2530_(
               fillFormat.getGradient().getGradientStops().get(fillFormat.getGradient().getGradientStops().getCount() - 1).getColor(),
               colorFormats[0],
               colorFormats[1],
               colorFormats[2],
               colorFormats[3]
            );
            var35.spr_u2326__u2530_();
            if (var35.spr_u222C__u2530_() > 0) {
               var35.spr_u257E__u2514_();
            }

            var51 = var35;
            var35.spr_u2326__u2530_();
         }
      }
   }

   public static void spr_uFE34__u2530_(com.spire.presentation.packages.sprhfr arg0, com.spire.presentation.drawing.ColorFormat arg1, com.spire.presentation.ActiveSlide arg2, java.lang.String arg3) {
      java.lang.String recoveredValue0 = "";
      java.lang.String recoveredValue1 = com.spire.presentation.packages.sprfeq.spr_u215C__u2531_((com.spire.presentation.drawing.ColorFormat)(arg1), (com.spire.presentation.ActiveSlide)(arg2));
      java.lang.String recoveredValue2 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u252E__u253B_((java.lang.String)(arg3), (java.lang.String)(recoveredValue0), (java.lang.String)(recoveredValue1));
      return;
   }

   public static boolean spr_u2449__u2530_/* $VF was: spr_u2449__u2530_*/(sprkyq doc, sprdpz saveContext) throws IllegalAccessException, InvocationTargetException, InstantiationException {
      return doc.spr_u252F__u253B_().spr_u2120__u253A_("shape", "urn:schemas-microsoft-com:vml") != null;
   }

   private static sprrar spr_u25A1__u2531_/* $VF was: spr□┱ */(sprqkz _package, sprhfr element) {
      String relationshipId = element.spr_u258A__u253B_("relid", "urn:schemas-microsoft-com:office:office", null);
      if (relationshipId == null || relationshipId.equals("")) {
         return null;
      }

      spredz relationship = element.spr_u2326__u253B_().spr_u322F__u20E0__u253B_().spr_u251A_(relationshipId);
      if (relationship == null) {
         return null;
      }

      spryfz resource = _package.spr_u257B__u2591_(relationship.spr_u2504__u21C7_());
      if (resource != null && resource.spr_u201D_ instanceof sprrar) {
         return (sprrar)resource.spr_u201D_;
      }

      return null;
   }

   public static void spr_u2512__u2530_/* $VF was: spr_u2512__u2530_*/(sprqkz _package, ActiveSlide slide, Shape shape, sprhfr vmlShapeElem) throws Exception {
      spralq a = spr_u2594__u2531_(vmlShapeElem.spr_u251B__u253B_("style"));
      float ax = new sprxcq((String)a.get("left")).spr_u2516__u2530_();
      float axx = new sprxcq((String)a.get("top")).spr_u2516__u2530_();
      float axxx = new sprxcq((String)a.get("width")).spr_u2516__u2530_();
      float axxxx = new sprxcq((String)a.get("height")).spr_u2516__u2530_();
      float axxxxx = 0.0F;
      int axxxxxx = 0;
      int axxxxxxx = 0;
      String axxxxxxxx = (String)a.get("rotation");
      String axxxxxxxxx = (String)a.get("flip");
      if (axxxxxxxx != null) {
         axxxxx = new sprxcq(axxxxxxxx).spr_u2555__u2531_();
      }

      if (axxxxxxxxx != null) {
         sprxcq axxxxxxxxxx = new sprxcq(axxxxxxxxx);

         String axxxxxxxxxxx;
         while (!"".equals(axxxxxxxxxxx = axxxxxxxxxx.spr_u2510__u2530_())) {
            if ("x".equals(axxxxxxxxxxx)) {
               axxxxxx = 1;
            } else if ("y".equals(axxxxxxxxxxx)) {
               axxxxxxx = 1;
            }
         }
      }

      Shape var10000;
      if (shape == null) {
         sprhfr axxxxxxxxxx = vmlShapeElem.spr_u2120__u253A_("imagedata", "urn:schemas-microsoft-com:vml");
         sprrar axxxxxxxxxxx = spr_u25A1__u2531_(_package, axxxxxxxxxx);
         ShapeStyleEx axxxxxxxxxxxx;
         if ((
               axxxxxxxxxxxx = ((ShapeNode)(
                     shape = spresca.spr_u2527__u2158_(
                        slide.getShapes()
                           .get(
                              axxxxxxxxxxx != null
                                 ? slide.getShapes().spr_u3027__u2153_(ShapeType.RECTANGLE, axxxxxxxxxxx, new sprgeja(ax, axx, axxx, axxxx))
                                 : slide.getShapes().spr_u2018__u2154_(ShapeType.RECTANGLE, ax, axx, axxx, axxxx)
                           ),
                        Shape.class
                     )
                  ))
                  .spr_u203C_
            )
            != null) {
            axxxxxxxxxxxx.setLineStyleIndex(0);
            axxxxxxxxxxxx.setFillStyleIndex((short)0);
            axxxxxxxxxxxx.setEffectStyleIndex(0L);
            axxxxxxxxxxxx.setFontCollectionIndex(FontCollectionIndex.NONE);
         }

         var10000 = shape;
         shape.getFill().setFillType(FillFormatType.UN_DEFINED);
         shape.getLine().getFillFormat().setFillType(FillFormatType.UN_DEFINED);
         shape.setFrame(new GraphicFrame(ax, axx, axxx, axxxx, axxxxxx != 0, axxxxxxx != 0, axxxxx));
      } else {
         if (shape instanceof sprkcca) {
            sprkcca var18;
            if ((var18 = (sprkcca)shape).getSubstituteImagePictureFillFormat().getPicture().getEmbedImage() == null) {
               sprhfr axxxxxxxxxx = vmlShapeElem.spr_u2120__u253A_("imagedata", "urn:schemas-microsoft-com:vml");
               var18.getSubstituteImagePictureFillFormat().getPicture().setEmbedImage(spr_u25A1__u2531_(_package, axxxxxxxxxx));
            }

            if (Float.isNaN(var18.spr_u00AE__u2540_().getLeft())) {
               var18.setFrame(new GraphicFrame(ax, axx, axxx, axxxx, axxxxxx != 0, axxxxxxx != 0, axxxxx));
            }

            sprhfr axxxxxxxxxx = vmlShapeElem.spr_u2120__u253A_("recolorinfo", "urn:schemas-microsoft-com:office:powerpoint");
            var18.spr_u00A9_.spr_u2594__u2153_(axxxxxxxxxx, var18);
         }

         var10000 = shape;
      }

      if (var10000.getFill() != null && shape.getFill().getFillType() == FillFormatType.UN_DEFINED
         || shape.getLine() != null && shape.getLine().getFillFormat().getFillType() == FillFormatType.UN_DEFINED) {
         spr_u222F__u2530_(_package, shape.getFill(), shape.getLine(), vmlShapeElem);
      }
   }

   public static void spr_u258D__u2531_/* $VF was: spr_u258D__u2531_*/(sprkyq doc, sprdpz saveContext) throws IllegalAccessException, InvocationTargetException, InstantiationException {
      doc.spr_u252F__u253B_().spr_u2539__u253B_();
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static void spr_u2513__u2530_(com.spire.presentation.ActiveSlide arg0, com.spire.presentation.packages.sprhfr arg1, com.spire.presentation.TextLineFormat arg2, com.spire.presentation.drawing.FillFormat arg3) throws java.lang.Exception {
      int[] recoveredValue0 = com.spire.presentation.packages.sprxbq.spr_u201D_;
      com.spire.presentation.drawing.FillFormatType recoveredValue1 = ((com.spire.presentation.drawing.FillFormat)(arg3)).getFillType();
      int recoveredValue2 = ((com.spire.presentation.drawing.FillFormatType)(recoveredValue1)).ordinal();
      int recoveredValue3 = recoveredValue0[recoveredValue2];
      switch ((int)(recoveredValue3)) {
         case 1: {
         com.spire.presentation.drawing.FillFormat recoveredValue4 = (com.spire.presentation.drawing.FillFormat)(arg3);
         looprecoveredValue5: while (true) {
            if (0 != 0) {
               com.spire.presentation.drawing.FillFormat recoveredValue6 = (com.spire.presentation.drawing.FillFormat)(recoveredValue4);
               recoveredValue4 = recoveredValue6;
               continue looprecoveredValue5;
            } else {
               com.spire.presentation.drawing.ColorFormat recoveredValue7 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue4)).getSolidColor();
               com.spire.presentation.packages.sprodr recoveredValue8 = com.spire.presentation.packages.sprodr.spr_u2018_;
               com.spire.presentation.packages.sprmqja recoveredValue9 = ((com.spire.presentation.drawing.ColorFormat)(recoveredValue7)).spr_u258B__u2547_((com.spire.presentation.ActiveSlide)(arg0), (com.spire.presentation.packages.sprodr)(recoveredValue8));
               int recoveredValue10 = ((com.spire.presentation.packages.sprmqja)(recoveredValue9)).spr_u2589__u233C__uFEFF__u2014_();
               joinrecoveredValue11: {
         if (recoveredValue10 >= 255) {
                  java.lang.String recoveredValue12 = "filled";
                  java.lang.String recoveredValue13 = "";
                  java.lang.String recoveredValue14 = "t";
                  java.lang.String recoveredValue15 = ((com.spire.presentation.packages.sprhfr)(arg1)).spr_u252E__u253B_((java.lang.String)(recoveredValue12), (java.lang.String)(recoveredValue13), (java.lang.String)(recoveredValue14));
                  com.spire.presentation.drawing.ColorFormat recoveredValue16 = ((com.spire.presentation.drawing.FillFormat)(arg3)).getSolidColor();
                  java.lang.String recoveredValue17 = "fillcolor";
                  com.spire.presentation.packages.sprfeq.spr_uFE34__u2530_((com.spire.presentation.packages.sprhfr)(arg1), (com.spire.presentation.drawing.ColorFormat)(recoveredValue16), (com.spire.presentation.ActiveSlide)(arg0), (java.lang.String)(recoveredValue17));
                  
                  break joinrecoveredValue11;
               } else {
                  java.lang.String recoveredValue19 = "fill";
                  java.lang.String recoveredValue20 = "urn:schemas-microsoft-com:vml";
                  com.spire.presentation.packages.sprhfr recoveredValue21 = ((com.spire.presentation.packages.sprhfr)(arg1)).spr_u25A1__u253B_((java.lang.String)(recoveredValue19), (java.lang.String)(recoveredValue20));
                  com.spire.presentation.packages.sprhfr recoveredValue22 = recoveredValue21;
                  java.lang.String recoveredValue23 = "on";
                  java.lang.String recoveredValue24 = "";
                  java.lang.String recoveredValue25 = "t";
                  java.lang.String recoveredValue26 = ((com.spire.presentation.packages.sprhfr)(recoveredValue22)).spr_u252E__u253B_((java.lang.String)(recoveredValue23), (java.lang.String)(recoveredValue24), (java.lang.String)(recoveredValue25));
                  java.lang.String recoveredValue27 = "type";
                  java.lang.String recoveredValue28 = "";
                  java.lang.String recoveredValue29 = "solid";
                  java.lang.String recoveredValue30 = ((com.spire.presentation.packages.sprhfr)(recoveredValue22)).spr_u252E__u253B_((java.lang.String)(recoveredValue27), (java.lang.String)(recoveredValue28), (java.lang.String)(recoveredValue29));
                  com.spire.presentation.drawing.ColorFormat recoveredValue31 = ((com.spire.presentation.drawing.FillFormat)(arg3)).getSolidColor();
                  java.lang.String recoveredValue32 = "color";
                  java.lang.String recoveredValue33 = "opacity";
                  com.spire.presentation.packages.sprfeq.spr_u2500__u2530_((com.spire.presentation.packages.sprhfr)(recoveredValue22), (com.spire.presentation.drawing.ColorFormat)(recoveredValue31), (com.spire.presentation.ActiveSlide)(arg0), (java.lang.String)(recoveredValue32), (java.lang.String)(recoveredValue33));
                  
                  break joinrecoveredValue11;
               }
               }
               com.spire.presentation.drawing.LineFillFormat recoveredValue35 = ((com.spire.presentation.TextLineFormat)(arg2)).getFillFormat();
               com.spire.presentation.drawing.FillFormatType recoveredValue36 = ((com.spire.presentation.drawing.LineFillFormat)(recoveredValue35)).getFillType();
               com.spire.presentation.drawing.FillFormatType recoveredValue37 = com.spire.presentation.drawing.FillFormatType.NONE;
               if (((java.lang.Object)(recoveredValue36)) == ((java.lang.Object)(recoveredValue37))) {
                  java.lang.String recoveredValue38 = "stroked";
                  java.lang.String recoveredValue39 = "";
                  java.lang.String recoveredValue40 = "f";
                  java.lang.String recoveredValue41 = ((com.spire.presentation.packages.sprhfr)(arg1)).spr_u252E__u253B_((java.lang.String)(recoveredValue38), (java.lang.String)(recoveredValue39), (java.lang.String)(recoveredValue40));
                  return;
               } else {
                  com.spire.presentation.drawing.LineFillFormat recoveredValue42 = ((com.spire.presentation.TextLineFormat)(arg2)).getFillFormat();
                  com.spire.presentation.drawing.FillFormatType recoveredValue43 = ((com.spire.presentation.drawing.LineFillFormat)(recoveredValue42)).getFillType();
                  com.spire.presentation.drawing.FillFormatType recoveredValue44 = com.spire.presentation.drawing.FillFormatType.UN_DEFINED;
                  if (!(((java.lang.Object)(recoveredValue43)) == ((java.lang.Object)(recoveredValue44)))) {
                     double recoveredValue45 = ((com.spire.presentation.TextLineFormat)(arg2)).spr_u00A7_;
                     boolean recoveredValue46 = java.lang.Double.isNaN((double)(recoveredValue45));
                     joinrecoveredValue47: {
               if ((recoveredValue46 ? 1 : 0) != 0) {
                        
                        break joinrecoveredValue47;
                     } else {
                        java.lang.String recoveredValue49 = "strokeweight";
                        java.lang.String recoveredValue50 = "";
                        java.lang.String recoveredValue51 = ":{<;5";
                        java.lang.String recoveredValue52 = com.spire.presentation.packages.sprmno.spr_u2156__u201C_((java.lang.String)(recoveredValue51));
                        java.lang.Object[] recoveredValue53 = new java.lang.Object[1];
                        double recoveredValue54 = ((com.spire.presentation.TextLineFormat)(arg2)).spr_u00A7_;
                        java.lang.String recoveredValue55 = com.spire.presentation.packages.spruwga.spr_u250F__u06E9__uFEFF__u2014_((double)(recoveredValue54));
                        ((java.lang.Object[])(recoveredValue53))[0] = recoveredValue55;
                        java.lang.String recoveredValue56 = com.spire.presentation.packages.sprraia.spr_u215C__u2031__uFEFF__u2014_((java.lang.String)(recoveredValue52), (java.lang.Object[])(recoveredValue53));
                        java.lang.String recoveredValue57 = ((com.spire.presentation.packages.sprhfr)(arg1)).spr_u252E__u253B_((java.lang.String)(recoveredValue49), (java.lang.String)(recoveredValue50), (java.lang.String)(recoveredValue56));
                        
                        break joinrecoveredValue47;
                     }
                     }
                     java.lang.String recoveredValue59 = "stroked";
                     java.lang.String recoveredValue60 = "";
                     java.lang.String recoveredValue61 = "t";
                     java.lang.String recoveredValue62 = ((com.spire.presentation.packages.sprhfr)(arg1)).spr_u252E__u253B_((java.lang.String)(recoveredValue59), (java.lang.String)(recoveredValue60), (java.lang.String)(recoveredValue61));
                     com.spire.presentation.drawing.LineFillFormat recoveredValue63 = ((com.spire.presentation.TextLineFormat)(arg2)).getFillFormat();
                     com.spire.presentation.drawing.ColorFormat recoveredValue64 = ((com.spire.presentation.drawing.LineFillFormat)(recoveredValue63)).getSolidFillColor();
                     java.lang.String recoveredValue65 = "strokecolor";
                     com.spire.presentation.packages.sprfeq.spr_uFE34__u2530_((com.spire.presentation.packages.sprhfr)(arg1), (com.spire.presentation.drawing.ColorFormat)(recoveredValue64), (com.spire.presentation.ActiveSlide)(arg0), (java.lang.String)(recoveredValue65));
                     return;
                  }
                  java.lang.String recoveredValue66 = "stroked";
                  java.lang.String recoveredValue67 = "";
                  java.lang.String recoveredValue68 = "f";
                  java.lang.String recoveredValue69 = ((com.spire.presentation.packages.sprhfr)(arg1)).spr_u252E__u253B_((java.lang.String)(recoveredValue66), (java.lang.String)(recoveredValue67), (java.lang.String)(recoveredValue68));
                  return;
               }
            }
         }
         }
         case 2: {
         java.lang.String recoveredValue70 = "fill";
         java.lang.String recoveredValue71 = "urn:schemas-microsoft-com:vml";
         com.spire.presentation.packages.sprhfr recoveredValue72 = ((com.spire.presentation.packages.sprhfr)(arg1)).spr_u25A1__u253B_((java.lang.String)(recoveredValue70), (java.lang.String)(recoveredValue71));
         com.spire.presentation.packages.sprhfr recoveredValue73 = recoveredValue72;
         java.lang.String recoveredValue74 = "on";
         java.lang.String recoveredValue75 = "";
         java.lang.String recoveredValue76 = "t";
         java.lang.String recoveredValue77 = ((com.spire.presentation.packages.sprhfr)(recoveredValue72)).spr_u252E__u253B_((java.lang.String)(recoveredValue74), (java.lang.String)(recoveredValue75), (java.lang.String)(recoveredValue76));
         com.spire.presentation.drawing.GradientFillFormat recoveredValue78 = ((com.spire.presentation.drawing.FillFormat)(arg3)).getGradient();
         com.spire.presentation.drawing.GradientFillFormat recoveredValue79 = recoveredValue78;
         com.spire.presentation.drawing.GradientShapeType recoveredValue80 = ((com.spire.presentation.drawing.GradientFillFormat)(recoveredValue79)).getGradientShape();
         com.spire.presentation.drawing.GradientShapeType recoveredValue81 = com.spire.presentation.drawing.GradientShapeType.LINEAR;
         joinrecoveredValue82: {
   if (((java.lang.Object)(recoveredValue80)) == ((java.lang.Object)(recoveredValue81))) {
            java.lang.String recoveredValue83 = "rotate";
            java.lang.String recoveredValue84 = "type";
            java.lang.String recoveredValue85 = "";
            java.lang.String recoveredValue86 = "gradient";
            java.lang.String recoveredValue87 = ((com.spire.presentation.packages.sprhfr)(recoveredValue73)).spr_u252E__u253B_((java.lang.String)(recoveredValue84), (java.lang.String)(recoveredValue85), (java.lang.String)(recoveredValue86));
            java.lang.String recoveredValue88 = "";
            com.spire.presentation.TriState recoveredValue89 = ((com.spire.presentation.drawing.FillFormat)(arg3)).getRotateWithShape();
            com.spire.presentation.TriState recoveredValue90 = com.spire.presentation.TriState.TRUE;
            java.lang.String recoveredValue96;
            joinrecoveredValue91: {
      if (((java.lang.Object)(recoveredValue89)) != ((java.lang.Object)(recoveredValue90))) {
               java.lang.String recoveredValue92 = "f";
               recoveredValue96 = (java.lang.String)(recoveredValue92);
               break joinrecoveredValue91;
            } else {
               java.lang.String recoveredValue94 = "t";
               recoveredValue96 = (java.lang.String)(recoveredValue94);
               break joinrecoveredValue91;
            }
            }
            java.lang.String recoveredValue97 = ((com.spire.presentation.packages.sprhfr)(recoveredValue73)).spr_u252E__u253B_((java.lang.String)(recoveredValue83), (java.lang.String)(recoveredValue88), (java.lang.String)(recoveredValue96));
            java.lang.String recoveredValue98 = "angle";
            java.lang.String recoveredValue99 = "";
            com.spire.presentation.LinearGradientFill recoveredValue100 = ((com.spire.presentation.drawing.GradientFillFormat)(recoveredValue79)).getLinearGradientFill();
            float recoveredValue101 = ((com.spire.presentation.LinearGradientFill)(recoveredValue100)).getAngle();
            java.lang.String recoveredValue102 = com.spire.presentation.packages.spruwga.spr_u00AC__u06E9__uFEFF__u2014_((float)(recoveredValue101));
            java.lang.String recoveredValue103 = ((com.spire.presentation.packages.sprhfr)(recoveredValue73)).spr_u252E__u253B_((java.lang.String)(recoveredValue98), (java.lang.String)(recoveredValue99), (java.lang.String)(recoveredValue102));
            
            break joinrecoveredValue82;
         } else {
            com.spire.presentation.drawing.GradientShapeType recoveredValue105 = ((com.spire.presentation.drawing.GradientFillFormat)(recoveredValue79)).getGradientShape();
            com.spire.presentation.drawing.GradientShapeType recoveredValue106 = com.spire.presentation.drawing.GradientShapeType.NONE;
            if (((java.lang.Object)(recoveredValue105)) != ((java.lang.Object)(recoveredValue106))) {
               java.lang.String recoveredValue107 = "focusposition";
               java.lang.String recoveredValue108 = "type";
               java.lang.String recoveredValue109 = "";
               java.lang.String recoveredValue110 = "gradientRadial";
               java.lang.String recoveredValue111 = ((com.spire.presentation.packages.sprhfr)(recoveredValue73)).spr_u252E__u253B_((java.lang.String)(recoveredValue108), (java.lang.String)(recoveredValue109), (java.lang.String)(recoveredValue110));
               java.lang.String recoveredValue112 = ":{<g:z<";
               java.lang.String recoveredValue113 = com.spire.presentation.packages.sprmno.spr_u2156__u201C_((java.lang.String)(recoveredValue112));
               java.lang.Object[] recoveredValue114 = new java.lang.Object[2];
               com.spire.presentation.RelativeRectangle recoveredValue115 = ((com.spire.presentation.drawing.GradientFillFormat)(recoveredValue79)).spr_u00A9_;
               float recoveredValue116 = ((com.spire.presentation.RelativeRectangle)(recoveredValue115)).getX();
               java.lang.String recoveredValue117 = com.spire.presentation.packages.spruwga.spr_u00AC__u06E9__uFEFF__u2014_((float)(recoveredValue116));
               ((java.lang.Object[])(recoveredValue114))[0] = recoveredValue117;
               com.spire.presentation.RelativeRectangle recoveredValue118 = ((com.spire.presentation.drawing.GradientFillFormat)(recoveredValue79)).spr_u00A9_;
               float recoveredValue119 = ((com.spire.presentation.RelativeRectangle)(recoveredValue118)).getY();
               java.lang.String recoveredValue120 = com.spire.presentation.packages.spruwga.spr_u00AC__u06E9__uFEFF__u2014_((float)(recoveredValue119));
               ((java.lang.Object[])(recoveredValue114))[1] = recoveredValue120;
               java.lang.String recoveredValue121 = com.spire.presentation.packages.sprraia.spr_u215C__u2031__uFEFF__u2014_((java.lang.String)(recoveredValue113), (java.lang.Object[])(recoveredValue114));
               ((com.spire.presentation.packages.sprhfr)(recoveredValue73)).spr_uFE3C__u253B_((java.lang.String)(recoveredValue107), (java.lang.String)(recoveredValue121));
               java.lang.String recoveredValue122 = "focussize";
               java.lang.String recoveredValue123 = "\u001eb\u0018~\u001ec\u0018";
               java.lang.String recoveredValue124 = com.spire.presentation.packages.sprvqfa.spr_u2156__u201C_((java.lang.String)(recoveredValue123));
               java.lang.Object[] recoveredValue125 = new java.lang.Object[2];
               com.spire.presentation.RelativeRectangle recoveredValue126 = ((com.spire.presentation.drawing.GradientFillFormat)(recoveredValue79)).spr_u00A9_;
               float recoveredValue127 = ((com.spire.presentation.RelativeRectangle)(recoveredValue126)).getWidth();
               java.lang.String recoveredValue128 = com.spire.presentation.packages.spruwga.spr_u00AC__u06E9__uFEFF__u2014_((float)(recoveredValue127));
               ((java.lang.Object[])(recoveredValue125))[0] = recoveredValue128;
               com.spire.presentation.RelativeRectangle recoveredValue129 = ((com.spire.presentation.drawing.GradientFillFormat)(recoveredValue79)).spr_u00A9_;
               float recoveredValue130 = ((com.spire.presentation.RelativeRectangle)(recoveredValue129)).getHeight();
               java.lang.String recoveredValue131 = com.spire.presentation.packages.spruwga.spr_u00AC__u06E9__uFEFF__u2014_((float)(recoveredValue130));
               ((java.lang.Object[])(recoveredValue125))[1] = recoveredValue131;
               java.lang.String recoveredValue132 = com.spire.presentation.packages.sprraia.spr_u215C__u2031__uFEFF__u2014_((java.lang.String)(recoveredValue124), (java.lang.Object[])(recoveredValue125));
               ((com.spire.presentation.packages.sprhfr)(recoveredValue73)).spr_uFE3C__u253B_((java.lang.String)(recoveredValue122), (java.lang.String)(recoveredValue132));
               
               break joinrecoveredValue82;
            } else {
               java.lang.String recoveredValue134 = "rotate";
               java.lang.String recoveredValue135 = "type";
               java.lang.String recoveredValue136 = "";
               java.lang.String recoveredValue137 = "gradient";
               java.lang.String recoveredValue138 = ((com.spire.presentation.packages.sprhfr)(recoveredValue73)).spr_u252E__u253B_((java.lang.String)(recoveredValue135), (java.lang.String)(recoveredValue136), (java.lang.String)(recoveredValue137));
               java.lang.String recoveredValue139 = "";
               com.spire.presentation.TriState recoveredValue140 = ((com.spire.presentation.drawing.FillFormat)(arg3)).getRotateWithShape();
               com.spire.presentation.TriState recoveredValue141 = com.spire.presentation.TriState.TRUE;
               java.lang.String recoveredValue147;
               joinrecoveredValue142: {
         if (((java.lang.Object)(recoveredValue140)) != ((java.lang.Object)(recoveredValue141))) {
                  java.lang.String recoveredValue143 = "f";
                  recoveredValue147 = (java.lang.String)(recoveredValue143);
                  break joinrecoveredValue142;
               } else {
                  java.lang.String recoveredValue145 = "t";
                  recoveredValue147 = (java.lang.String)(recoveredValue145);
                  break joinrecoveredValue142;
               }
               }
               java.lang.String recoveredValue148 = ((com.spire.presentation.packages.sprhfr)(recoveredValue73)).spr_u252E__u253B_((java.lang.String)(recoveredValue134), (java.lang.String)(recoveredValue139), (java.lang.String)(recoveredValue147));
               java.lang.String recoveredValue149 = "angle";
               java.lang.String recoveredValue150 = "";
               com.spire.presentation.LinearGradientFill recoveredValue151 = ((com.spire.presentation.drawing.GradientFillFormat)(recoveredValue79)).getLinearGradientFill();
               float recoveredValue152 = ((com.spire.presentation.LinearGradientFill)(recoveredValue151)).getAngle();
               java.lang.String recoveredValue153 = com.spire.presentation.packages.spruwga.spr_u00AC__u06E9__uFEFF__u2014_((float)(recoveredValue152));
               java.lang.String recoveredValue154 = ((com.spire.presentation.packages.sprhfr)(recoveredValue73)).spr_u252E__u253B_((java.lang.String)(recoveredValue149), (java.lang.String)(recoveredValue150), (java.lang.String)(recoveredValue153));
               
               break joinrecoveredValue82;
            }
         }
         }
         com.spire.presentation.collections.GradientStopCollection recoveredValue156 = ((com.spire.presentation.drawing.GradientFillFormat)(recoveredValue79)).getGradientStops();
         int recoveredValue157 = ((com.spire.presentation.collections.GradientStopCollection)(recoveredValue156)).getCount();
         if (recoveredValue157 <= 0) {
            java.lang.String recoveredValue158 = "focus";
            java.lang.String recoveredValue159 = "";
            java.lang.String recoveredValue160 = "zq{d";
            java.lang.String recoveredValue161 = com.spire.presentation.packages.sprmno.spr_u2156__u201C_((java.lang.String)(recoveredValue160));
            java.lang.String recoveredValue162 = ((com.spire.presentation.packages.sprhfr)(recoveredValue73)).spr_u252E__u253B_((java.lang.String)(recoveredValue158), (java.lang.String)(recoveredValue159), (java.lang.String)(recoveredValue161));
            com.spire.presentation.drawing.LineFillFormat recoveredValue163 = ((com.spire.presentation.TextLineFormat)(arg2)).getFillFormat();
            com.spire.presentation.drawing.FillFormatType recoveredValue164 = ((com.spire.presentation.drawing.LineFillFormat)(recoveredValue163)).getFillType();
            com.spire.presentation.drawing.FillFormatType recoveredValue165 = com.spire.presentation.drawing.FillFormatType.NONE;
            if (((java.lang.Object)(recoveredValue164)) == ((java.lang.Object)(recoveredValue165))) {
               java.lang.String recoveredValue166 = "stroked";
               java.lang.String recoveredValue167 = "";
               java.lang.String recoveredValue168 = "f";
               java.lang.String recoveredValue169 = ((com.spire.presentation.packages.sprhfr)(arg1)).spr_u252E__u253B_((java.lang.String)(recoveredValue166), (java.lang.String)(recoveredValue167), (java.lang.String)(recoveredValue168));
               return;
            } else {
               com.spire.presentation.drawing.LineFillFormat recoveredValue170 = ((com.spire.presentation.TextLineFormat)(arg2)).getFillFormat();
               com.spire.presentation.drawing.FillFormatType recoveredValue171 = ((com.spire.presentation.drawing.LineFillFormat)(recoveredValue170)).getFillType();
               com.spire.presentation.drawing.FillFormatType recoveredValue172 = com.spire.presentation.drawing.FillFormatType.UN_DEFINED;
               if (!(((java.lang.Object)(recoveredValue171)) == ((java.lang.Object)(recoveredValue172)))) {
                  double recoveredValue173 = ((com.spire.presentation.TextLineFormat)(arg2)).spr_u00A7_;
                  boolean recoveredValue174 = java.lang.Double.isNaN((double)(recoveredValue173));
                  joinrecoveredValue175: {
            if ((recoveredValue174 ? 1 : 0) != 0) {
                     
                     break joinrecoveredValue175;
                  } else {
                     java.lang.String recoveredValue177 = "strokeweight";
                     java.lang.String recoveredValue178 = "";
                     java.lang.String recoveredValue179 = ":{<;5";
                     java.lang.String recoveredValue180 = com.spire.presentation.packages.sprmno.spr_u2156__u201C_((java.lang.String)(recoveredValue179));
                     java.lang.Object[] recoveredValue181 = new java.lang.Object[1];
                     double recoveredValue182 = ((com.spire.presentation.TextLineFormat)(arg2)).spr_u00A7_;
                     java.lang.String recoveredValue183 = com.spire.presentation.packages.spruwga.spr_u250F__u06E9__uFEFF__u2014_((double)(recoveredValue182));
                     ((java.lang.Object[])(recoveredValue181))[0] = recoveredValue183;
                     java.lang.String recoveredValue184 = com.spire.presentation.packages.sprraia.spr_u215C__u2031__uFEFF__u2014_((java.lang.String)(recoveredValue180), (java.lang.Object[])(recoveredValue181));
                     java.lang.String recoveredValue185 = ((com.spire.presentation.packages.sprhfr)(arg1)).spr_u252E__u253B_((java.lang.String)(recoveredValue177), (java.lang.String)(recoveredValue178), (java.lang.String)(recoveredValue184));
                     
                     break joinrecoveredValue175;
                  }
                  }
                  java.lang.String recoveredValue187 = "stroked";
                  java.lang.String recoveredValue188 = "";
                  java.lang.String recoveredValue189 = "t";
                  java.lang.String recoveredValue190 = ((com.spire.presentation.packages.sprhfr)(arg1)).spr_u252E__u253B_((java.lang.String)(recoveredValue187), (java.lang.String)(recoveredValue188), (java.lang.String)(recoveredValue189));
                  com.spire.presentation.drawing.LineFillFormat recoveredValue191 = ((com.spire.presentation.TextLineFormat)(arg2)).getFillFormat();
                  com.spire.presentation.drawing.ColorFormat recoveredValue192 = ((com.spire.presentation.drawing.LineFillFormat)(recoveredValue191)).getSolidFillColor();
                  java.lang.String recoveredValue193 = "strokecolor";
                  com.spire.presentation.packages.sprfeq.spr_uFE34__u2530_((com.spire.presentation.packages.sprhfr)(arg1), (com.spire.presentation.drawing.ColorFormat)(recoveredValue192), (com.spire.presentation.ActiveSlide)(arg0), (java.lang.String)(recoveredValue193));
                  return;
               }
               java.lang.String recoveredValue194 = "stroked";
               java.lang.String recoveredValue195 = "";
               java.lang.String recoveredValue196 = "f";
               java.lang.String recoveredValue197 = ((com.spire.presentation.packages.sprhfr)(arg1)).spr_u252E__u253B_((java.lang.String)(recoveredValue194), (java.lang.String)(recoveredValue195), (java.lang.String)(recoveredValue196));
               return;
            }
         } else {
            com.spire.presentation.collections.GradientStopCollection recoveredValue198 = ((com.spire.presentation.drawing.GradientFillFormat)(recoveredValue79)).getGradientStops();
            int recoveredValue199 = ((com.spire.presentation.collections.GradientStopCollection)(recoveredValue198)).getCount();
            if (recoveredValue199 > 2) {
               java.lang.StringBuilder recoveredValue201 = new java.lang.StringBuilder();
               java.lang.StringBuilder recoveredValue202 = recoveredValue201;
               com.spire.presentation.collections.GradientStopCollection recoveredValue203 = ((com.spire.presentation.drawing.GradientFillFormat)(recoveredValue79)).getGradientStops();
               int recoveredValue204 = ((com.spire.presentation.collections.GradientStopCollection)(recoveredValue203)).getCount();
               joinrecoveredValue205: {
         if (recoveredValue204 <= 0) {
                  
                  break joinrecoveredValue205;
               } else {
                  com.spire.presentation.collections.GradientStopCollection recoveredValue207 = ((com.spire.presentation.drawing.GradientFillFormat)(recoveredValue79)).getGradientStops();
                  com.spire.presentation.drawing.GradientStop recoveredValue208 = ((com.spire.presentation.collections.GradientStopCollection)(recoveredValue207)).get((int)(0));
                  float recoveredValue209 = ((com.spire.presentation.drawing.GradientStop)(recoveredValue208)).getPosition();
                  java.lang.String recoveredValue210 = com.spire.presentation.packages.spruwga.spr_u00AC__u06E9__uFEFF__u2014_((float)(recoveredValue209));
                  java.lang.StringBuilder recoveredValue211 = com.spire.presentation.packages.sprghha.spr_u2018__u21C6__uFEFF__u2014_((java.lang.StringBuilder)(recoveredValue202), (java.lang.String)(recoveredValue210));
                  java.lang.StringBuilder recoveredValue212 = ((java.lang.StringBuilder)(recoveredValue202)).append((char)((char)(32)));
                  com.spire.presentation.collections.GradientStopCollection recoveredValue213 = ((com.spire.presentation.drawing.GradientFillFormat)(recoveredValue79)).getGradientStops();
                  com.spire.presentation.drawing.GradientStop recoveredValue214 = ((com.spire.presentation.collections.GradientStopCollection)(recoveredValue213)).get((int)(0));
                  com.spire.presentation.drawing.ColorFormat recoveredValue215 = ((com.spire.presentation.drawing.GradientStop)(recoveredValue214)).getColor();
                  java.lang.String recoveredValue216 = com.spire.presentation.packages.sprfeq.spr_u215C__u2531_((com.spire.presentation.drawing.ColorFormat)(recoveredValue215), (com.spire.presentation.ActiveSlide)(arg0));
                  java.lang.StringBuilder recoveredValue217 = com.spire.presentation.packages.sprghha.spr_u2018__u21C6__uFEFF__u2014_((java.lang.StringBuilder)(recoveredValue202), (java.lang.String)(recoveredValue216));
                  
                  break joinrecoveredValue205;
               }
               }
               int recoveredValue219 = 1;
               int recoveredValue220 = (int)(recoveredValue219);
               int recoveredValue221 = (int)(1);
               looprecoveredValue222: while (true) {
                  com.spire.presentation.collections.GradientStopCollection recoveredValue223 = ((com.spire.presentation.drawing.GradientFillFormat)(recoveredValue79)).getGradientStops();
                  int recoveredValue224 = ((com.spire.presentation.collections.GradientStopCollection)(recoveredValue223)).getCount();
                  if (recoveredValue221 >= recoveredValue224) {
                     java.lang.String recoveredValue225 = "colors";
                     java.lang.String recoveredValue226 = "";
                     java.lang.String recoveredValue227 = ((java.lang.StringBuilder)(recoveredValue202)).toString();
                     java.lang.String recoveredValue228 = ((com.spire.presentation.packages.sprhfr)(recoveredValue73)).spr_u252E__u253B_((java.lang.String)(recoveredValue225), (java.lang.String)(recoveredValue226), (java.lang.String)(recoveredValue227));
                     com.spire.presentation.collections.GradientStopCollection recoveredValue229 = ((com.spire.presentation.drawing.GradientFillFormat)(recoveredValue79)).getGradientStops();
                     com.spire.presentation.drawing.GradientStop recoveredValue230 = ((com.spire.presentation.collections.GradientStopCollection)(recoveredValue229)).get((int)(0));
                     com.spire.presentation.drawing.ColorFormat recoveredValue231 = ((com.spire.presentation.drawing.GradientStop)(recoveredValue230)).getColor();
                     java.lang.String recoveredValue232 = "color";
                     java.lang.String recoveredValue233 = "opacity";
                     com.spire.presentation.packages.sprfeq.spr_u2500__u2530_((com.spire.presentation.packages.sprhfr)(recoveredValue73), (com.spire.presentation.drawing.ColorFormat)(recoveredValue231), (com.spire.presentation.ActiveSlide)(arg0), (java.lang.String)(recoveredValue232), (java.lang.String)(recoveredValue233));
                     com.spire.presentation.collections.GradientStopCollection recoveredValue234 = ((com.spire.presentation.drawing.GradientFillFormat)(recoveredValue79)).getGradientStops();
                     com.spire.presentation.collections.GradientStopCollection recoveredValue235 = ((com.spire.presentation.drawing.GradientFillFormat)(recoveredValue79)).getGradientStops();
                     int recoveredValue236 = ((com.spire.presentation.collections.GradientStopCollection)(recoveredValue235)).getCount();
                     int recoveredValue237 = (recoveredValue236 - 1);
                     com.spire.presentation.drawing.GradientStop recoveredValue238 = ((com.spire.presentation.collections.GradientStopCollection)(recoveredValue234)).get((int)(recoveredValue237));
                     com.spire.presentation.drawing.ColorFormat recoveredValue239 = ((com.spire.presentation.drawing.GradientStop)(recoveredValue238)).getColor();
                     java.lang.String recoveredValue240 = "color2";
                     java.lang.String recoveredValue241 = "";
                     java.lang.String recoveredValue242 = "opacity2";
                     java.lang.String recoveredValue243 = "urn:schemas-microsoft-com:office:office";
                     com.spire.presentation.packages.sprfeq.spr_u25CF__u2531_((com.spire.presentation.packages.sprhfr)(recoveredValue73), (com.spire.presentation.drawing.ColorFormat)(recoveredValue239), (com.spire.presentation.ActiveSlide)(arg0), (java.lang.String)(recoveredValue240), (java.lang.String)(recoveredValue241), (java.lang.String)(recoveredValue242), (java.lang.String)(recoveredValue243));
                     java.lang.String recoveredValue244 = "focus";
                     java.lang.String recoveredValue245 = "";
                     java.lang.String recoveredValue246 = "zq{d";
                     java.lang.String recoveredValue247 = com.spire.presentation.packages.sprmno.spr_u2156__u201C_((java.lang.String)(recoveredValue246));
                     java.lang.String recoveredValue248 = ((com.spire.presentation.packages.sprhfr)(recoveredValue73)).spr_u252E__u253B_((java.lang.String)(recoveredValue244), (java.lang.String)(recoveredValue245), (java.lang.String)(recoveredValue247));
                     com.spire.presentation.drawing.LineFillFormat recoveredValue249 = ((com.spire.presentation.TextLineFormat)(arg2)).getFillFormat();
                     com.spire.presentation.drawing.FillFormatType recoveredValue250 = ((com.spire.presentation.drawing.LineFillFormat)(recoveredValue249)).getFillType();
                     com.spire.presentation.drawing.FillFormatType recoveredValue251 = com.spire.presentation.drawing.FillFormatType.NONE;
                     if (((java.lang.Object)(recoveredValue250)) == ((java.lang.Object)(recoveredValue251))) {
                        java.lang.String recoveredValue252 = "stroked";
                        java.lang.String recoveredValue253 = "";
                        java.lang.String recoveredValue254 = "f";
                        java.lang.String recoveredValue255 = ((com.spire.presentation.packages.sprhfr)(arg1)).spr_u252E__u253B_((java.lang.String)(recoveredValue252), (java.lang.String)(recoveredValue253), (java.lang.String)(recoveredValue254));
                        return;
                     } else {
                        com.spire.presentation.drawing.LineFillFormat recoveredValue256 = ((com.spire.presentation.TextLineFormat)(arg2)).getFillFormat();
                        com.spire.presentation.drawing.FillFormatType recoveredValue257 = ((com.spire.presentation.drawing.LineFillFormat)(recoveredValue256)).getFillType();
                        com.spire.presentation.drawing.FillFormatType recoveredValue258 = com.spire.presentation.drawing.FillFormatType.UN_DEFINED;
                        if (!(((java.lang.Object)(recoveredValue257)) == ((java.lang.Object)(recoveredValue258)))) {
                           double recoveredValue259 = ((com.spire.presentation.TextLineFormat)(arg2)).spr_u00A7_;
                           boolean recoveredValue260 = java.lang.Double.isNaN((double)(recoveredValue259));
                           joinrecoveredValue261: {
                     if ((recoveredValue260 ? 1 : 0) != 0) {
                              
                              break joinrecoveredValue261;
                           } else {
                              java.lang.String recoveredValue263 = "strokeweight";
                              java.lang.String recoveredValue264 = "";
                              java.lang.String recoveredValue265 = ":{<;5";
                              java.lang.String recoveredValue266 = com.spire.presentation.packages.sprmno.spr_u2156__u201C_((java.lang.String)(recoveredValue265));
                              java.lang.Object[] recoveredValue267 = new java.lang.Object[1];
                              double recoveredValue268 = ((com.spire.presentation.TextLineFormat)(arg2)).spr_u00A7_;
                              java.lang.String recoveredValue269 = com.spire.presentation.packages.spruwga.spr_u250F__u06E9__uFEFF__u2014_((double)(recoveredValue268));
                              ((java.lang.Object[])(recoveredValue267))[0] = recoveredValue269;
                              java.lang.String recoveredValue270 = com.spire.presentation.packages.sprraia.spr_u215C__u2031__uFEFF__u2014_((java.lang.String)(recoveredValue266), (java.lang.Object[])(recoveredValue267));
                              java.lang.String recoveredValue271 = ((com.spire.presentation.packages.sprhfr)(arg1)).spr_u252E__u253B_((java.lang.String)(recoveredValue263), (java.lang.String)(recoveredValue264), (java.lang.String)(recoveredValue270));
                              
                              break joinrecoveredValue261;
                           }
                           }
                           java.lang.String recoveredValue273 = "stroked";
                           java.lang.String recoveredValue274 = "";
                           java.lang.String recoveredValue275 = "t";
                           java.lang.String recoveredValue276 = ((com.spire.presentation.packages.sprhfr)(arg1)).spr_u252E__u253B_((java.lang.String)(recoveredValue273), (java.lang.String)(recoveredValue274), (java.lang.String)(recoveredValue275));
                           com.spire.presentation.drawing.LineFillFormat recoveredValue277 = ((com.spire.presentation.TextLineFormat)(arg2)).getFillFormat();
                           com.spire.presentation.drawing.ColorFormat recoveredValue278 = ((com.spire.presentation.drawing.LineFillFormat)(recoveredValue277)).getSolidFillColor();
                           java.lang.String recoveredValue279 = "strokecolor";
                           com.spire.presentation.packages.sprfeq.spr_uFE34__u2530_((com.spire.presentation.packages.sprhfr)(arg1), (com.spire.presentation.drawing.ColorFormat)(recoveredValue278), (com.spire.presentation.ActiveSlide)(arg0), (java.lang.String)(recoveredValue279));
                           return;
                        }
                        java.lang.String recoveredValue280 = "stroked";
                        java.lang.String recoveredValue281 = "";
                        java.lang.String recoveredValue282 = "f";
                        java.lang.String recoveredValue283 = ((com.spire.presentation.packages.sprhfr)(arg1)).spr_u252E__u253B_((java.lang.String)(recoveredValue280), (java.lang.String)(recoveredValue281), (java.lang.String)(recoveredValue282));
                        return;
                     }
                  } else {
                     java.lang.String recoveredValue284 = "iE";
                     java.lang.String recoveredValue285 = com.spire.presentation.packages.sprvqfa.spr_u2156__u201C_((java.lang.String)(recoveredValue284));
                     java.lang.StringBuilder recoveredValue286 = com.spire.presentation.packages.sprghha.spr_u2018__u21C6__uFEFF__u2014_((java.lang.StringBuilder)(recoveredValue202), (java.lang.String)(recoveredValue285));
                     com.spire.presentation.collections.GradientStopCollection recoveredValue287 = ((com.spire.presentation.drawing.GradientFillFormat)(recoveredValue79)).getGradientStops();
                     com.spire.presentation.drawing.GradientStop recoveredValue288 = ((com.spire.presentation.collections.GradientStopCollection)(recoveredValue287)).get((int)(recoveredValue220));
                     float recoveredValue289 = ((com.spire.presentation.drawing.GradientStop)(recoveredValue288)).getPosition();
                     java.lang.String recoveredValue290 = com.spire.presentation.packages.spruwga.spr_u00AC__u06E9__uFEFF__u2014_((float)(recoveredValue289));
                     java.lang.StringBuilder recoveredValue291 = com.spire.presentation.packages.sprghha.spr_u2018__u21C6__uFEFF__u2014_((java.lang.StringBuilder)(recoveredValue202), (java.lang.String)(recoveredValue290));
                     java.lang.StringBuilder recoveredValue292 = ((java.lang.StringBuilder)(recoveredValue202)).append((char)((char)(32)));
                     com.spire.presentation.collections.GradientStopCollection recoveredValue293 = ((com.spire.presentation.drawing.GradientFillFormat)(recoveredValue79)).getGradientStops();
                     com.spire.presentation.drawing.GradientStop recoveredValue294 = ((com.spire.presentation.collections.GradientStopCollection)(recoveredValue293)).get((int)(recoveredValue220));
                     com.spire.presentation.drawing.ColorFormat recoveredValue295 = ((com.spire.presentation.drawing.GradientStop)(recoveredValue294)).getColor();
                     int recoveredValue296 = recoveredValue220 + (1);
                     java.lang.String recoveredValue297 = com.spire.presentation.packages.sprfeq.spr_u215C__u2531_((com.spire.presentation.drawing.ColorFormat)(recoveredValue295), (com.spire.presentation.ActiveSlide)(arg0));
                     java.lang.StringBuilder recoveredValue298 = com.spire.presentation.packages.sprghha.spr_u2018__u21C6__uFEFF__u2014_((java.lang.StringBuilder)(recoveredValue202), (java.lang.String)(recoveredValue297));
                     int recoveredValue299 = (int)(recoveredValue296);
                     int recoveredValue300 = (int)(recoveredValue296);
                     recoveredValue220 = recoveredValue299;
                     recoveredValue221 = recoveredValue300;
                     continue looprecoveredValue222;
                  }
               }
            } else {
               com.spire.presentation.collections.GradientStopCollection recoveredValue301 = ((com.spire.presentation.drawing.GradientFillFormat)(recoveredValue79)).getGradientStops();
               com.spire.presentation.drawing.GradientStop recoveredValue302 = ((com.spire.presentation.collections.GradientStopCollection)(recoveredValue301)).get((int)(0));
               float recoveredValue303 = ((com.spire.presentation.drawing.GradientStop)(recoveredValue302)).getPosition();
               int recoveredValue304 = (recoveredValue303 > 0.0F ? 1 : recoveredValue303 == 0.0F ? 0 : -1);
               joinrecoveredValue305: {
         if (recoveredValue304 != 0) {
                  
                  break joinrecoveredValue305;
               } else {
                  com.spire.presentation.collections.GradientStopCollection recoveredValue307 = ((com.spire.presentation.drawing.GradientFillFormat)(recoveredValue79)).getGradientStops();
                  com.spire.presentation.collections.GradientStopCollection recoveredValue308 = ((com.spire.presentation.drawing.GradientFillFormat)(recoveredValue79)).getGradientStops();
                  int recoveredValue309 = ((com.spire.presentation.collections.GradientStopCollection)(recoveredValue308)).getCount();
                  int recoveredValue310 = (recoveredValue309 - 1);
                  com.spire.presentation.drawing.GradientStop recoveredValue311 = ((com.spire.presentation.collections.GradientStopCollection)(recoveredValue307)).get((int)(recoveredValue310));
                  float recoveredValue312 = ((com.spire.presentation.drawing.GradientStop)(recoveredValue311)).getPosition();
                  int recoveredValue313 = (recoveredValue312 > 1.0F ? 1 : recoveredValue312 == 1.0F ? 0 : -1);
                  if (recoveredValue313 != 0) {
                     
                     break joinrecoveredValue305;
                  } else {
                     java.lang.String recoveredValue315 = "method";
                     java.lang.String recoveredValue316 = "";
                     java.lang.String recoveredValue317 = "'(%$*3k2\"&& ";
                     java.lang.String recoveredValue318 = com.spire.presentation.packages.sprmno.spr_u2156__u201C_((java.lang.String)(recoveredValue317));
                     java.lang.String recoveredValue319 = ((com.spire.presentation.packages.sprhfr)(recoveredValue73)).spr_u252E__u253B_((java.lang.String)(recoveredValue315), (java.lang.String)(recoveredValue316), (java.lang.String)(recoveredValue318));
                     
                     break joinrecoveredValue305;
                  }
               }
               }
               com.spire.presentation.collections.GradientStopCollection recoveredValue321 = ((com.spire.presentation.drawing.GradientFillFormat)(recoveredValue79)).getGradientStops();
               com.spire.presentation.drawing.GradientStop recoveredValue322 = ((com.spire.presentation.collections.GradientStopCollection)(recoveredValue321)).get((int)(0));
               com.spire.presentation.drawing.ColorFormat recoveredValue323 = ((com.spire.presentation.drawing.GradientStop)(recoveredValue322)).getColor();
               java.lang.String recoveredValue324 = "color";
               java.lang.String recoveredValue325 = "opacity";
               com.spire.presentation.packages.sprfeq.spr_u2500__u2530_((com.spire.presentation.packages.sprhfr)(recoveredValue73), (com.spire.presentation.drawing.ColorFormat)(recoveredValue323), (com.spire.presentation.ActiveSlide)(arg0), (java.lang.String)(recoveredValue324), (java.lang.String)(recoveredValue325));
               com.spire.presentation.collections.GradientStopCollection recoveredValue326 = ((com.spire.presentation.drawing.GradientFillFormat)(recoveredValue79)).getGradientStops();
               com.spire.presentation.collections.GradientStopCollection recoveredValue327 = ((com.spire.presentation.drawing.GradientFillFormat)(recoveredValue79)).getGradientStops();
               int recoveredValue328 = ((com.spire.presentation.collections.GradientStopCollection)(recoveredValue327)).getCount();
               int recoveredValue329 = (recoveredValue328 - 1);
               com.spire.presentation.drawing.GradientStop recoveredValue330 = ((com.spire.presentation.collections.GradientStopCollection)(recoveredValue326)).get((int)(recoveredValue329));
               com.spire.presentation.drawing.ColorFormat recoveredValue331 = ((com.spire.presentation.drawing.GradientStop)(recoveredValue330)).getColor();
               java.lang.String recoveredValue332 = "color2";
               java.lang.String recoveredValue333 = "";
               java.lang.String recoveredValue334 = "opacity2";
               java.lang.String recoveredValue335 = "urn:schemas-microsoft-com:office:office";
               com.spire.presentation.packages.sprfeq.spr_u25CF__u2531_((com.spire.presentation.packages.sprhfr)(recoveredValue73), (com.spire.presentation.drawing.ColorFormat)(recoveredValue331), (com.spire.presentation.ActiveSlide)(arg0), (java.lang.String)(recoveredValue332), (java.lang.String)(recoveredValue333), (java.lang.String)(recoveredValue334), (java.lang.String)(recoveredValue335));
               java.lang.String recoveredValue336 = "focus";
               java.lang.String recoveredValue337 = "";
               java.lang.String recoveredValue338 = "zq{d";
               java.lang.String recoveredValue339 = com.spire.presentation.packages.sprmno.spr_u2156__u201C_((java.lang.String)(recoveredValue338));
               java.lang.String recoveredValue340 = ((com.spire.presentation.packages.sprhfr)(recoveredValue73)).spr_u252E__u253B_((java.lang.String)(recoveredValue336), (java.lang.String)(recoveredValue337), (java.lang.String)(recoveredValue339));
               com.spire.presentation.drawing.LineFillFormat recoveredValue341 = ((com.spire.presentation.TextLineFormat)(arg2)).getFillFormat();
               com.spire.presentation.drawing.FillFormatType recoveredValue342 = ((com.spire.presentation.drawing.LineFillFormat)(recoveredValue341)).getFillType();
               com.spire.presentation.drawing.FillFormatType recoveredValue343 = com.spire.presentation.drawing.FillFormatType.NONE;
               if (((java.lang.Object)(recoveredValue342)) == ((java.lang.Object)(recoveredValue343))) {
                  java.lang.String recoveredValue344 = "stroked";
                  java.lang.String recoveredValue345 = "";
                  java.lang.String recoveredValue346 = "f";
                  java.lang.String recoveredValue347 = ((com.spire.presentation.packages.sprhfr)(arg1)).spr_u252E__u253B_((java.lang.String)(recoveredValue344), (java.lang.String)(recoveredValue345), (java.lang.String)(recoveredValue346));
                  return;
               } else {
                  com.spire.presentation.drawing.LineFillFormat recoveredValue348 = ((com.spire.presentation.TextLineFormat)(arg2)).getFillFormat();
                  com.spire.presentation.drawing.FillFormatType recoveredValue349 = ((com.spire.presentation.drawing.LineFillFormat)(recoveredValue348)).getFillType();
                  com.spire.presentation.drawing.FillFormatType recoveredValue350 = com.spire.presentation.drawing.FillFormatType.UN_DEFINED;
                  if (!(((java.lang.Object)(recoveredValue349)) == ((java.lang.Object)(recoveredValue350)))) {
                     double recoveredValue351 = ((com.spire.presentation.TextLineFormat)(arg2)).spr_u00A7_;
                     boolean recoveredValue352 = java.lang.Double.isNaN((double)(recoveredValue351));
                     joinrecoveredValue353: {
               if ((recoveredValue352 ? 1 : 0) != 0) {
                        
                        break joinrecoveredValue353;
                     } else {
                        java.lang.String recoveredValue355 = "strokeweight";
                        java.lang.String recoveredValue356 = "";
                        java.lang.String recoveredValue357 = ":{<;5";
                        java.lang.String recoveredValue358 = com.spire.presentation.packages.sprmno.spr_u2156__u201C_((java.lang.String)(recoveredValue357));
                        java.lang.Object[] recoveredValue359 = new java.lang.Object[1];
                        double recoveredValue360 = ((com.spire.presentation.TextLineFormat)(arg2)).spr_u00A7_;
                        java.lang.String recoveredValue361 = com.spire.presentation.packages.spruwga.spr_u250F__u06E9__uFEFF__u2014_((double)(recoveredValue360));
                        ((java.lang.Object[])(recoveredValue359))[0] = recoveredValue361;
                        java.lang.String recoveredValue362 = com.spire.presentation.packages.sprraia.spr_u215C__u2031__uFEFF__u2014_((java.lang.String)(recoveredValue358), (java.lang.Object[])(recoveredValue359));
                        java.lang.String recoveredValue363 = ((com.spire.presentation.packages.sprhfr)(arg1)).spr_u252E__u253B_((java.lang.String)(recoveredValue355), (java.lang.String)(recoveredValue356), (java.lang.String)(recoveredValue362));
                        
                        break joinrecoveredValue353;
                     }
                     }
                     java.lang.String recoveredValue365 = "stroked";
                     java.lang.String recoveredValue366 = "";
                     java.lang.String recoveredValue367 = "t";
                     java.lang.String recoveredValue368 = ((com.spire.presentation.packages.sprhfr)(arg1)).spr_u252E__u253B_((java.lang.String)(recoveredValue365), (java.lang.String)(recoveredValue366), (java.lang.String)(recoveredValue367));
                     com.spire.presentation.drawing.LineFillFormat recoveredValue369 = ((com.spire.presentation.TextLineFormat)(arg2)).getFillFormat();
                     com.spire.presentation.drawing.ColorFormat recoveredValue370 = ((com.spire.presentation.drawing.LineFillFormat)(recoveredValue369)).getSolidFillColor();
                     java.lang.String recoveredValue371 = "strokecolor";
                     com.spire.presentation.packages.sprfeq.spr_uFE34__u2530_((com.spire.presentation.packages.sprhfr)(arg1), (com.spire.presentation.drawing.ColorFormat)(recoveredValue370), (com.spire.presentation.ActiveSlide)(arg0), (java.lang.String)(recoveredValue371));
                     return;
                  }
                  java.lang.String recoveredValue372 = "stroked";
                  java.lang.String recoveredValue373 = "";
                  java.lang.String recoveredValue374 = "f";
                  java.lang.String recoveredValue375 = ((com.spire.presentation.packages.sprhfr)(arg1)).spr_u252E__u253B_((java.lang.String)(recoveredValue372), (java.lang.String)(recoveredValue373), (java.lang.String)(recoveredValue374));
                  return;
               }
            }
         }
         }
         case 3: {
         java.lang.String recoveredValue376 = "fill";
         java.lang.String recoveredValue377 = "urn:schemas-microsoft-com:vml";
         com.spire.presentation.packages.sprhfr recoveredValue378 = ((com.spire.presentation.packages.sprhfr)(arg1)).spr_u25A1__u253B_((java.lang.String)(recoveredValue376), (java.lang.String)(recoveredValue377));
         com.spire.presentation.packages.sprhfr recoveredValue379 = recoveredValue378;
         java.lang.String recoveredValue380 = "on";
         java.lang.String recoveredValue381 = "";
         java.lang.String recoveredValue382 = "t";
         java.lang.String recoveredValue383 = ((com.spire.presentation.packages.sprhfr)(recoveredValue378)).spr_u252E__u253B_((java.lang.String)(recoveredValue380), (java.lang.String)(recoveredValue381), (java.lang.String)(recoveredValue382));
         java.lang.String recoveredValue384 = "type";
         java.lang.String recoveredValue385 = "";
         java.lang.String recoveredValue386 = "pattern";
         java.lang.String recoveredValue387 = ((com.spire.presentation.packages.sprhfr)(recoveredValue379)).spr_u252E__u253B_((java.lang.String)(recoveredValue384), (java.lang.String)(recoveredValue385), (java.lang.String)(recoveredValue386));
         com.spire.presentation.drawing.PatternFillFormat recoveredValue388 = ((com.spire.presentation.drawing.FillFormat)(arg3)).getPattern();
         com.spire.presentation.drawing.PatternFillType recoveredValue389 = ((com.spire.presentation.drawing.PatternFillFormat)(recoveredValue388)).getPatternType();
         com.spire.presentation.packages.sprmqja recoveredValue390 = com.spire.presentation.packages.sprmqja.spr_u252C__u25A1_();
         com.spire.presentation.packages.sprmqja recoveredValue391 = com.spire.presentation.packages.sprmqja.spr_u254B__u25A1_();
         com.spire.presentation.packages.sprvkja recoveredValue392 = com.spire.presentation.drawing.PatternFillFormat.spr_u2447__u2539_((boolean)(((1 & 1) != 0)), (com.spire.presentation.drawing.PatternFillType)(recoveredValue389), (com.spire.presentation.packages.sprmqja)(recoveredValue390), (com.spire.presentation.packages.sprmqja)(recoveredValue391));
         com.spire.presentation.packages.sprvkja recoveredValue393 = recoveredValue392;
         com.spire.presentation.packages.sprrbca recoveredValue394 = ((com.spire.presentation.ActiveSlide)(arg0)).spr_u222F__u2026_();
         com.spire.presentation.collections.ImageCollection recoveredValue395 = ((com.spire.presentation.packages.sprrbca)(recoveredValue394)).spr_u251C__u2155_();
         com.spire.presentation.drawing.IImageData recoveredValue396 = ((com.spire.presentation.collections.ImageCollection)(recoveredValue395)).spr_u258B__u3004_((com.spire.presentation.packages.sprgmja)(recoveredValue393));
         java.lang.Class recoveredValue397 = com.spire.presentation.packages.sprrar.class;
         java.lang.Object recoveredValue398 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue396), (java.lang.Class)(recoveredValue397));
         com.spire.presentation.packages.sprrar recoveredValue399 = (com.spire.presentation.packages.sprrar)((java.lang.Object)(recoveredValue398));
         com.spire.presentation.packages.sprrar recoveredValue400 = recoveredValue399;
         com.spire.presentation.packages.sprkyq recoveredValue401 = ((com.spire.presentation.packages.sprhfr)(arg1)).spr_u2326__u253B_();
         com.spire.presentation.packages.sprpcz recoveredValue402 = ((com.spire.presentation.packages.sprkyq)(recoveredValue401)).spr_u322F__u20E0__u253B_();
         java.lang.String recoveredValue403 = "http://schemas.openxmlformats.org/officeDocument/2006/relationships/image";
         java.lang.String recoveredValue404 = ((com.spire.presentation.packages.sprrar)(recoveredValue400)).spr_u25D1__u2539_();
         com.spire.presentation.packages.spredz recoveredValue405 = ((com.spire.presentation.packages.sprpcz)(recoveredValue402)).spr_u2533__u2590_((java.lang.String)(recoveredValue403), (java.lang.String)(recoveredValue404));
         java.lang.String recoveredValue406 = ((com.spire.presentation.packages.spredz)(recoveredValue405)).spr_u2539__u2018_();
         java.lang.String recoveredValue407 = recoveredValue406;
         java.lang.String recoveredValue408 = "rotate";
         java.lang.String recoveredValue409 = "relid";
         java.lang.String recoveredValue410 = "urn:schemas-microsoft-com:office:office";
         java.lang.String recoveredValue411 = ((com.spire.presentation.packages.sprhfr)(recoveredValue379)).spr_u252E__u253B_((java.lang.String)(recoveredValue409), (java.lang.String)(recoveredValue410), (java.lang.String)(recoveredValue407));
         com.spire.presentation.drawing.PatternFillFormat recoveredValue412 = ((com.spire.presentation.drawing.FillFormat)(arg3)).getPattern();
         com.spire.presentation.drawing.ColorFormat recoveredValue413 = ((com.spire.presentation.drawing.PatternFillFormat)(recoveredValue412)).getForegroundColor();
         java.lang.String recoveredValue414 = "color";
         java.lang.String recoveredValue415 = "opacity";
         com.spire.presentation.packages.sprfeq.spr_u2500__u2530_((com.spire.presentation.packages.sprhfr)(recoveredValue379), (com.spire.presentation.drawing.ColorFormat)(recoveredValue413), (com.spire.presentation.ActiveSlide)(arg0), (java.lang.String)(recoveredValue414), (java.lang.String)(recoveredValue415));
         com.spire.presentation.drawing.PatternFillFormat recoveredValue416 = ((com.spire.presentation.drawing.FillFormat)(arg3)).getPattern();
         com.spire.presentation.drawing.ColorFormat recoveredValue417 = ((com.spire.presentation.drawing.PatternFillFormat)(recoveredValue416)).getBackgroundColor();
         java.lang.String recoveredValue418 = "color2";
         java.lang.String recoveredValue419 = "";
         java.lang.String recoveredValue420 = "opacity2";
         java.lang.String recoveredValue421 = "urn:schemas-microsoft-com:office:office";
         com.spire.presentation.packages.sprfeq.spr_u25CF__u2531_((com.spire.presentation.packages.sprhfr)(recoveredValue379), (com.spire.presentation.drawing.ColorFormat)(recoveredValue417), (com.spire.presentation.ActiveSlide)(arg0), (java.lang.String)(recoveredValue418), (java.lang.String)(recoveredValue419), (java.lang.String)(recoveredValue420), (java.lang.String)(recoveredValue421));
         java.lang.String recoveredValue422 = "";
         com.spire.presentation.TriState recoveredValue423 = ((com.spire.presentation.drawing.FillFormat)(arg3)).getRotateWithShape();
         com.spire.presentation.TriState recoveredValue424 = com.spire.presentation.TriState.TRUE;
         java.lang.String recoveredValue430;
         joinrecoveredValue425: {
   if (((java.lang.Object)(recoveredValue423)) != ((java.lang.Object)(recoveredValue424))) {
            java.lang.String recoveredValue426 = "f";
            recoveredValue430 = (java.lang.String)(recoveredValue426);
            break joinrecoveredValue425;
         } else {
            java.lang.String recoveredValue428 = "t";
            recoveredValue430 = (java.lang.String)(recoveredValue428);
            break joinrecoveredValue425;
         }
         }
         java.lang.String recoveredValue431 = ((com.spire.presentation.packages.sprhfr)(recoveredValue379)).spr_u252E__u253B_((java.lang.String)(recoveredValue408), (java.lang.String)(recoveredValue422), (java.lang.String)(recoveredValue430));
         com.spire.presentation.drawing.LineFillFormat recoveredValue432 = ((com.spire.presentation.TextLineFormat)(arg2)).getFillFormat();
         com.spire.presentation.drawing.FillFormatType recoveredValue433 = ((com.spire.presentation.drawing.LineFillFormat)(recoveredValue432)).getFillType();
         com.spire.presentation.drawing.FillFormatType recoveredValue434 = com.spire.presentation.drawing.FillFormatType.NONE;
         if (((java.lang.Object)(recoveredValue433)) == ((java.lang.Object)(recoveredValue434))) {
            java.lang.String recoveredValue435 = "stroked";
            java.lang.String recoveredValue436 = "";
            java.lang.String recoveredValue437 = "f";
            java.lang.String recoveredValue438 = ((com.spire.presentation.packages.sprhfr)(arg1)).spr_u252E__u253B_((java.lang.String)(recoveredValue435), (java.lang.String)(recoveredValue436), (java.lang.String)(recoveredValue437));
            return;
         } else {
            com.spire.presentation.drawing.LineFillFormat recoveredValue439 = ((com.spire.presentation.TextLineFormat)(arg2)).getFillFormat();
            com.spire.presentation.drawing.FillFormatType recoveredValue440 = ((com.spire.presentation.drawing.LineFillFormat)(recoveredValue439)).getFillType();
            com.spire.presentation.drawing.FillFormatType recoveredValue441 = com.spire.presentation.drawing.FillFormatType.UN_DEFINED;
            if (!(((java.lang.Object)(recoveredValue440)) == ((java.lang.Object)(recoveredValue441)))) {
               double recoveredValue442 = ((com.spire.presentation.TextLineFormat)(arg2)).spr_u00A7_;
               boolean recoveredValue443 = java.lang.Double.isNaN((double)(recoveredValue442));
               joinrecoveredValue444: {
         if ((recoveredValue443 ? 1 : 0) != 0) {
                  
                  break joinrecoveredValue444;
               } else {
                  java.lang.String recoveredValue446 = "strokeweight";
                  java.lang.String recoveredValue447 = "";
                  java.lang.String recoveredValue448 = ":{<;5";
                  java.lang.String recoveredValue449 = com.spire.presentation.packages.sprmno.spr_u2156__u201C_((java.lang.String)(recoveredValue448));
                  java.lang.Object[] recoveredValue450 = new java.lang.Object[1];
                  double recoveredValue451 = ((com.spire.presentation.TextLineFormat)(arg2)).spr_u00A7_;
                  java.lang.String recoveredValue452 = com.spire.presentation.packages.spruwga.spr_u250F__u06E9__uFEFF__u2014_((double)(recoveredValue451));
                  ((java.lang.Object[])(recoveredValue450))[0] = recoveredValue452;
                  java.lang.String recoveredValue453 = com.spire.presentation.packages.sprraia.spr_u215C__u2031__uFEFF__u2014_((java.lang.String)(recoveredValue449), (java.lang.Object[])(recoveredValue450));
                  java.lang.String recoveredValue454 = ((com.spire.presentation.packages.sprhfr)(arg1)).spr_u252E__u253B_((java.lang.String)(recoveredValue446), (java.lang.String)(recoveredValue447), (java.lang.String)(recoveredValue453));
                  
                  break joinrecoveredValue444;
               }
               }
               java.lang.String recoveredValue456 = "stroked";
               java.lang.String recoveredValue457 = "";
               java.lang.String recoveredValue458 = "t";
               java.lang.String recoveredValue459 = ((com.spire.presentation.packages.sprhfr)(arg1)).spr_u252E__u253B_((java.lang.String)(recoveredValue456), (java.lang.String)(recoveredValue457), (java.lang.String)(recoveredValue458));
               com.spire.presentation.drawing.LineFillFormat recoveredValue460 = ((com.spire.presentation.TextLineFormat)(arg2)).getFillFormat();
               com.spire.presentation.drawing.ColorFormat recoveredValue461 = ((com.spire.presentation.drawing.LineFillFormat)(recoveredValue460)).getSolidFillColor();
               java.lang.String recoveredValue462 = "strokecolor";
               com.spire.presentation.packages.sprfeq.spr_uFE34__u2530_((com.spire.presentation.packages.sprhfr)(arg1), (com.spire.presentation.drawing.ColorFormat)(recoveredValue461), (com.spire.presentation.ActiveSlide)(arg0), (java.lang.String)(recoveredValue462));
               return;
            }
            java.lang.String recoveredValue463 = "stroked";
            java.lang.String recoveredValue464 = "";
            java.lang.String recoveredValue465 = "f";
            java.lang.String recoveredValue466 = ((com.spire.presentation.packages.sprhfr)(arg1)).spr_u252E__u253B_((java.lang.String)(recoveredValue463), (java.lang.String)(recoveredValue464), (java.lang.String)(recoveredValue465));
            return;
         }
         }
         case 4: case 5: default: {
         java.lang.String recoveredValue467 = "filled";
         java.lang.String recoveredValue468 = "";
         java.lang.String recoveredValue469 = "f";
         java.lang.String recoveredValue470 = ((com.spire.presentation.packages.sprhfr)(arg1)).spr_u252E__u253B_((java.lang.String)(recoveredValue467), (java.lang.String)(recoveredValue468), (java.lang.String)(recoveredValue469));
         com.spire.presentation.drawing.LineFillFormat recoveredValue471 = ((com.spire.presentation.TextLineFormat)(arg2)).getFillFormat();
         com.spire.presentation.drawing.FillFormatType recoveredValue472 = ((com.spire.presentation.drawing.LineFillFormat)(recoveredValue471)).getFillType();
         com.spire.presentation.drawing.FillFormatType recoveredValue473 = com.spire.presentation.drawing.FillFormatType.NONE;
         if (((java.lang.Object)(recoveredValue472)) == ((java.lang.Object)(recoveredValue473))) {
            java.lang.String recoveredValue474 = "stroked";
            java.lang.String recoveredValue475 = "";
            java.lang.String recoveredValue476 = "f";
            java.lang.String recoveredValue477 = ((com.spire.presentation.packages.sprhfr)(arg1)).spr_u252E__u253B_((java.lang.String)(recoveredValue474), (java.lang.String)(recoveredValue475), (java.lang.String)(recoveredValue476));
            return;
         } else {
            com.spire.presentation.drawing.LineFillFormat recoveredValue478 = ((com.spire.presentation.TextLineFormat)(arg2)).getFillFormat();
            com.spire.presentation.drawing.FillFormatType recoveredValue479 = ((com.spire.presentation.drawing.LineFillFormat)(recoveredValue478)).getFillType();
            com.spire.presentation.drawing.FillFormatType recoveredValue480 = com.spire.presentation.drawing.FillFormatType.UN_DEFINED;
            if (!(((java.lang.Object)(recoveredValue479)) == ((java.lang.Object)(recoveredValue480)))) {
               double recoveredValue481 = ((com.spire.presentation.TextLineFormat)(arg2)).spr_u00A7_;
               boolean recoveredValue482 = java.lang.Double.isNaN((double)(recoveredValue481));
               joinrecoveredValue483: {
         if ((recoveredValue482 ? 1 : 0) != 0) {
                  
                  break joinrecoveredValue483;
               } else {
                  java.lang.String recoveredValue485 = "strokeweight";
                  java.lang.String recoveredValue486 = "";
                  java.lang.String recoveredValue487 = ":{<;5";
                  java.lang.String recoveredValue488 = com.spire.presentation.packages.sprmno.spr_u2156__u201C_((java.lang.String)(recoveredValue487));
                  java.lang.Object[] recoveredValue489 = new java.lang.Object[1];
                  double recoveredValue490 = ((com.spire.presentation.TextLineFormat)(arg2)).spr_u00A7_;
                  java.lang.String recoveredValue491 = com.spire.presentation.packages.spruwga.spr_u250F__u06E9__uFEFF__u2014_((double)(recoveredValue490));
                  ((java.lang.Object[])(recoveredValue489))[0] = recoveredValue491;
                  java.lang.String recoveredValue492 = com.spire.presentation.packages.sprraia.spr_u215C__u2031__uFEFF__u2014_((java.lang.String)(recoveredValue488), (java.lang.Object[])(recoveredValue489));
                  java.lang.String recoveredValue493 = ((com.spire.presentation.packages.sprhfr)(arg1)).spr_u252E__u253B_((java.lang.String)(recoveredValue485), (java.lang.String)(recoveredValue486), (java.lang.String)(recoveredValue492));
                  
                  break joinrecoveredValue483;
               }
               }
               java.lang.String recoveredValue495 = "stroked";
               java.lang.String recoveredValue496 = "";
               java.lang.String recoveredValue497 = "t";
               java.lang.String recoveredValue498 = ((com.spire.presentation.packages.sprhfr)(arg1)).spr_u252E__u253B_((java.lang.String)(recoveredValue495), (java.lang.String)(recoveredValue496), (java.lang.String)(recoveredValue497));
               com.spire.presentation.drawing.LineFillFormat recoveredValue499 = ((com.spire.presentation.TextLineFormat)(arg2)).getFillFormat();
               com.spire.presentation.drawing.ColorFormat recoveredValue500 = ((com.spire.presentation.drawing.LineFillFormat)(recoveredValue499)).getSolidFillColor();
               java.lang.String recoveredValue501 = "strokecolor";
               com.spire.presentation.packages.sprfeq.spr_uFE34__u2530_((com.spire.presentation.packages.sprhfr)(arg1), (com.spire.presentation.drawing.ColorFormat)(recoveredValue500), (com.spire.presentation.ActiveSlide)(arg0), (java.lang.String)(recoveredValue501));
               return;
            }
            java.lang.String recoveredValue502 = "stroked";
            java.lang.String recoveredValue503 = "";
            java.lang.String recoveredValue504 = "f";
            java.lang.String recoveredValue505 = ((com.spire.presentation.packages.sprhfr)(arg1)).spr_u252E__u253B_((java.lang.String)(recoveredValue502), (java.lang.String)(recoveredValue503), (java.lang.String)(recoveredValue504));
            return;
         }
         }
         case 6: {
         java.lang.String recoveredValue506 = "fill";
         java.lang.String recoveredValue507 = "urn:schemas-microsoft-com:vml";
         com.spire.presentation.packages.sprhfr recoveredValue508 = ((com.spire.presentation.packages.sprhfr)(arg1)).spr_u25A1__u253B_((java.lang.String)(recoveredValue506), (java.lang.String)(recoveredValue507));
         com.spire.presentation.packages.sprhfr recoveredValue509 = recoveredValue508;
         java.lang.String recoveredValue510 = "type";
         java.lang.String recoveredValue511 = "on";
         java.lang.String recoveredValue512 = "";
         java.lang.String recoveredValue513 = "t";
         java.lang.String recoveredValue514 = ((com.spire.presentation.packages.sprhfr)(recoveredValue509)).spr_u252E__u253B_((java.lang.String)(recoveredValue511), (java.lang.String)(recoveredValue512), (java.lang.String)(recoveredValue513));
         java.lang.String recoveredValue515 = "";
         com.spire.presentation.drawing.PictureFillFormat recoveredValue516 = ((com.spire.presentation.drawing.FillFormat)(arg3)).getPictureFill();
         com.spire.presentation.drawing.PictureFillType recoveredValue517 = ((com.spire.presentation.drawing.PictureFillFormat)(recoveredValue516)).getFillType();
         com.spire.presentation.drawing.PictureFillType recoveredValue518 = com.spire.presentation.drawing.PictureFillType.TILE;
         java.lang.String recoveredValue524;
         joinrecoveredValue519: {
   if (((java.lang.Object)(recoveredValue517)) != ((java.lang.Object)(recoveredValue518))) {
            java.lang.String recoveredValue520 = "frame";
            recoveredValue524 = (java.lang.String)(recoveredValue520);
            break joinrecoveredValue519;
         } else {
            java.lang.String recoveredValue522 = "tile";
            recoveredValue524 = (java.lang.String)(recoveredValue522);
            break joinrecoveredValue519;
         }
         }
         java.lang.String recoveredValue525 = ((com.spire.presentation.packages.sprhfr)(recoveredValue509)).spr_u252E__u253B_((java.lang.String)(recoveredValue510), (java.lang.String)(recoveredValue515), (java.lang.String)(recoveredValue524));
         com.spire.presentation.packages.sprkyq recoveredValue526 = ((com.spire.presentation.packages.sprhfr)(arg1)).spr_u2326__u253B_();
         com.spire.presentation.packages.sprpcz recoveredValue527 = ((com.spire.presentation.packages.sprkyq)(recoveredValue526)).spr_u322F__u20E0__u253B_();
         java.lang.String recoveredValue528 = "http://schemas.openxmlformats.org/officeDocument/2006/relationships/image";
         com.spire.presentation.drawing.PictureFillFormat recoveredValue529 = ((com.spire.presentation.drawing.FillFormat)(arg3)).getPictureFill();
         com.spire.presentation.PictureShape recoveredValue530 = ((com.spire.presentation.drawing.PictureFillFormat)(recoveredValue529)).getPicture();
         com.spire.presentation.drawing.IImageData recoveredValue531 = ((com.spire.presentation.PictureShape)(recoveredValue530)).getEmbedImage();
         java.lang.String recoveredValue544;
         joinrecoveredValue532: {
   if (recoveredValue531 == null) {
            java.lang.String recoveredValue533 = "\u001c0\u001e)";
            java.lang.String recoveredValue534 = com.spire.presentation.packages.sprvqfa.spr_u2156__u201C_((java.lang.String)(recoveredValue533));
            recoveredValue544 = (java.lang.String)(recoveredValue534);
            break joinrecoveredValue532;
         } else {
            com.spire.presentation.drawing.PictureFillFormat recoveredValue536 = ((com.spire.presentation.drawing.FillFormat)(arg3)).getPictureFill();
            com.spire.presentation.PictureShape recoveredValue537 = ((com.spire.presentation.drawing.PictureFillFormat)(recoveredValue536)).getPicture();
            com.spire.presentation.drawing.IImageData recoveredValue538 = ((com.spire.presentation.PictureShape)(recoveredValue537)).getEmbedImage();
            java.lang.Class recoveredValue539 = com.spire.presentation.packages.sprrar.class;
            java.lang.Object recoveredValue540 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue538), (java.lang.Class)(recoveredValue539));
            com.spire.presentation.packages.sprrar recoveredValue541 = (com.spire.presentation.packages.sprrar)((java.lang.Object)(recoveredValue540));
            java.lang.String recoveredValue542 = ((com.spire.presentation.packages.sprrar)(recoveredValue541)).spr_u25D1__u2539_();
            recoveredValue544 = (java.lang.String)(recoveredValue542);
            break joinrecoveredValue532;
         }
         }
         com.spire.presentation.packages.spredz recoveredValue545 = ((com.spire.presentation.packages.sprpcz)(recoveredValue527)).spr_u2533__u2590_((java.lang.String)(recoveredValue528), (java.lang.String)(recoveredValue544));
         java.lang.String recoveredValue546 = ((com.spire.presentation.packages.spredz)(recoveredValue545)).spr_u2539__u2018_();
         java.lang.String recoveredValue547 = recoveredValue546;
         java.lang.String recoveredValue548 = "relid";
         java.lang.String recoveredValue549 = "urn:schemas-microsoft-com:office:office";
         java.lang.String recoveredValue550 = ((com.spire.presentation.packages.sprhfr)(recoveredValue509)).spr_u252E__u253B_((java.lang.String)(recoveredValue548), (java.lang.String)(recoveredValue549), (java.lang.String)(recoveredValue547));
         com.spire.presentation.drawing.LineFillFormat recoveredValue551 = ((com.spire.presentation.TextLineFormat)(arg2)).getFillFormat();
         com.spire.presentation.drawing.FillFormatType recoveredValue552 = ((com.spire.presentation.drawing.LineFillFormat)(recoveredValue551)).getFillType();
         com.spire.presentation.drawing.FillFormatType recoveredValue553 = com.spire.presentation.drawing.FillFormatType.NONE;
         if (((java.lang.Object)(recoveredValue552)) == ((java.lang.Object)(recoveredValue553))) {
            java.lang.String recoveredValue554 = "stroked";
            java.lang.String recoveredValue555 = "";
            java.lang.String recoveredValue556 = "f";
            java.lang.String recoveredValue557 = ((com.spire.presentation.packages.sprhfr)(arg1)).spr_u252E__u253B_((java.lang.String)(recoveredValue554), (java.lang.String)(recoveredValue555), (java.lang.String)(recoveredValue556));
            return;
         } else {
            com.spire.presentation.drawing.LineFillFormat recoveredValue558 = ((com.spire.presentation.TextLineFormat)(arg2)).getFillFormat();
            com.spire.presentation.drawing.FillFormatType recoveredValue559 = ((com.spire.presentation.drawing.LineFillFormat)(recoveredValue558)).getFillType();
            com.spire.presentation.drawing.FillFormatType recoveredValue560 = com.spire.presentation.drawing.FillFormatType.UN_DEFINED;
            if (!(((java.lang.Object)(recoveredValue559)) == ((java.lang.Object)(recoveredValue560)))) {
               double recoveredValue561 = ((com.spire.presentation.TextLineFormat)(arg2)).spr_u00A7_;
               boolean recoveredValue562 = java.lang.Double.isNaN((double)(recoveredValue561));
               joinrecoveredValue563: {
         if ((recoveredValue562 ? 1 : 0) != 0) {
                  
                  break joinrecoveredValue563;
               } else {
                  java.lang.String recoveredValue565 = "strokeweight";
                  java.lang.String recoveredValue566 = "";
                  java.lang.String recoveredValue567 = ":{<;5";
                  java.lang.String recoveredValue568 = com.spire.presentation.packages.sprmno.spr_u2156__u201C_((java.lang.String)(recoveredValue567));
                  java.lang.Object[] recoveredValue569 = new java.lang.Object[1];
                  double recoveredValue570 = ((com.spire.presentation.TextLineFormat)(arg2)).spr_u00A7_;
                  java.lang.String recoveredValue571 = com.spire.presentation.packages.spruwga.spr_u250F__u06E9__uFEFF__u2014_((double)(recoveredValue570));
                  ((java.lang.Object[])(recoveredValue569))[0] = recoveredValue571;
                  java.lang.String recoveredValue572 = com.spire.presentation.packages.sprraia.spr_u215C__u2031__uFEFF__u2014_((java.lang.String)(recoveredValue568), (java.lang.Object[])(recoveredValue569));
                  java.lang.String recoveredValue573 = ((com.spire.presentation.packages.sprhfr)(arg1)).spr_u252E__u253B_((java.lang.String)(recoveredValue565), (java.lang.String)(recoveredValue566), (java.lang.String)(recoveredValue572));
                  
                  break joinrecoveredValue563;
               }
               }
               java.lang.String recoveredValue575 = "stroked";
               java.lang.String recoveredValue576 = "";
               java.lang.String recoveredValue577 = "t";
               java.lang.String recoveredValue578 = ((com.spire.presentation.packages.sprhfr)(arg1)).spr_u252E__u253B_((java.lang.String)(recoveredValue575), (java.lang.String)(recoveredValue576), (java.lang.String)(recoveredValue577));
               com.spire.presentation.drawing.LineFillFormat recoveredValue579 = ((com.spire.presentation.TextLineFormat)(arg2)).getFillFormat();
               com.spire.presentation.drawing.ColorFormat recoveredValue580 = ((com.spire.presentation.drawing.LineFillFormat)(recoveredValue579)).getSolidFillColor();
               java.lang.String recoveredValue581 = "strokecolor";
               com.spire.presentation.packages.sprfeq.spr_uFE34__u2530_((com.spire.presentation.packages.sprhfr)(arg1), (com.spire.presentation.drawing.ColorFormat)(recoveredValue580), (com.spire.presentation.ActiveSlide)(arg0), (java.lang.String)(recoveredValue581));
               return;
            }
            java.lang.String recoveredValue582 = "stroked";
            java.lang.String recoveredValue583 = "";
            java.lang.String recoveredValue584 = "f";
            java.lang.String recoveredValue585 = ((com.spire.presentation.packages.sprhfr)(arg1)).spr_u252E__u253B_((java.lang.String)(recoveredValue582), (java.lang.String)(recoveredValue583), (java.lang.String)(recoveredValue584));
            return;
         }
         }
      }
   }

   public static void spr_u2543__u2530_/* $VF was: spr_u2543__u2530_*/(sprhfr vmlElem, BaseShapeLocking shapeLocking) throws IllegalAccessException, InstantiationException, InvocationTargetException {
      sprhfr a;
      (a = vmlElem.spr_u25A1__u253B_("lock", "urn:schemas-microsoft-com:office:office")).spr_u252E__u253B_("ext", "urn:schemas-microsoft-com:vml", "edit");
      a.spr_u2579__u253A_("aspectratio", "", shapeLocking.spr_u2523__u2539_(sprjica.spr_u201D_));
      a.spr_u2579__u253A_("position", "", shapeLocking.spr_u2523__u2539_(sprjica.spr_u00A7_));
      a.spr_u2579__u253A_("selection", "", shapeLocking.spr_u2523__u2539_(sprjica.spr_u2018_));
      a.spr_u2579__u253A_("grouping", "", shapeLocking.spr_u2523__u2539_(sprjica.spr_u2026_));
   }

   public static spralq spr_u2594__u2531_/* $VF was: spr_u2594__u2531_*/(String style) {
      spralq a = new spralq();
      int ax;
      int var10000 = ax = 0;

      while (var10000 < style.length()) {
         var10000 = ax;

         while (var10000 < style.length() && style.charAt(ax) <= ' ') {
            var10000 = ++ax;
         }

         int axx = ax;
         var10000 = ax;

         while (var10000 < style.length() && style.charAt(ax) != ':' && style.charAt(ax) != ';') {
            var10000 = ++ax;
         }

         if (style.charAt(ax) == ';') {
            var10000 = ++ax;
         } else {
            int axxx = ax;

            for (int var10 = axx; var10 < axxx && style.charAt(axxx - 1) <= ' '; axxx--) {
               var10 = axx;
            }

            var10000 = ++ax;

            while (var10000 < style.length() && style.charAt(ax) <= ' ') {
               var10000 = ++ax;
            }

            int axxxx = ax;
            var10000 = ax;

            while (var10000 < style.length() && style.charAt(ax) != ';') {
               var10000 = ++ax;
            }

            int axxxxx = ax;

            for (int var13 = axxxx; var13 < axxxxx && style.charAt(axxxxx - 1) <= ' '; axxxxx--) {
               var13 = axxxx;
            }

            if (axx < axxx && axxxx < axxxxx) {
               a.put(style.substring(axx, axx + (axxx - axx)), style.substring(axxxx, axxxx + (axxxxx - axxxx)));
            }

            var10000 = ++ax;
         }
      }

      return a;
   }

   private static java.lang.String spr_u2551__u2530_(com.spire.presentation.packages.sprkyq arg0) throws java.lang.IllegalAccessException, java.lang.InstantiationException, java.lang.reflect.InvocationTargetException {
      int recoveredValue0 = 74;
      java.lang.Object recoveredValue1 = null;
      com.spire.presentation.packages.sprhfr recoveredValue2 = ((com.spire.presentation.packages.sprkyq)(arg0)).spr_u252F__u253B_();
      com.spire.presentation.packages.sprnxga recoveredValue3 = ((com.spire.presentation.packages.sprhfr)(recoveredValue2)).spr_u25CF__u253A_();
      java.util.Iterator recoveredValue4 = ((java.lang.Iterable)(recoveredValue3)).iterator();
      java.util.Iterator recoveredValue5 = recoveredValue4;
      int recoveredValue6 = (int)(recoveredValue0);
      java.lang.String recoveredValue7 = (java.lang.String)((java.lang.String)(recoveredValue1));
      looprecoveredValue8: while (true) {
         int recoveredValue9 = (int)(recoveredValue6);
         java.lang.String recoveredValue10 = (java.lang.String)(recoveredValue7);
         java.util.Iterator recoveredValue11 = (java.util.Iterator)(recoveredValue5);
         looprecoveredValue12: while (true) {
            boolean recoveredValue13 = ((java.util.Iterator)(recoveredValue11)).hasNext();
            if ((recoveredValue13 ? 1 : 0) == 0) {
               java.lang.StringBuilder recoveredValue15 = new java.lang.StringBuilder();
               java.lang.String recoveredValue16 = "\u00149{q{q\u00145";
               java.lang.String recoveredValue17 = com.spire.presentation.packages.sprmno.spr_u2156__u201C_((java.lang.String)(recoveredValue16));
               java.lang.StringBuilder recoveredValue18 = ((java.lang.StringBuilder)(recoveredValue15)).insert((int)(0), (java.lang.String)(recoveredValue17));
               int recoveredValue19 = (recoveredValue9 + 1);
               java.lang.StringBuilder recoveredValue20 = ((java.lang.StringBuilder)(recoveredValue18)).append((int)(recoveredValue19));
               java.lang.String recoveredValue21 = ((java.lang.StringBuilder)(recoveredValue20)).toString();
               java.lang.String recoveredValue22 = recoveredValue21;
               com.spire.presentation.packages.sprhfr recoveredValue23 = ((com.spire.presentation.packages.sprkyq)(arg0)).spr_u252F__u253B_();
               java.lang.String recoveredValue24 = "shapetype";
               java.lang.String recoveredValue25 = "urn:schemas-microsoft-com:vml";
               com.spire.presentation.packages.sprhfr recoveredValue26 = ((com.spire.presentation.packages.sprhfr)(recoveredValue23)).spr_u25A1__u253B_((java.lang.String)(recoveredValue24), (java.lang.String)(recoveredValue25));
               com.spire.presentation.packages.sprhfr recoveredValue27 = recoveredValue26;
               java.lang.String recoveredValue28 = "<{0}:stroke joinstyle=\"miter\" /><{0}:formulas><{0}:f eqn=\"if lineDrawn pixelLineWidth 0\" /><{0}:f eqn=\"sum @0 1 0\" /><{0}:f eqn=\"sum 0 0 @1\" /><{0}:f eqn=\"prod @2 1 2\" /><{0}:f eqn=\"prod @3 21600 pixelWidth\" /><{0}:f eqn=\"prod @3 21600 pixelHeight\" /><{0}:f eqn=\"sum @0 0 1\" /><{0}:f eqn=\"prod @6 1 2\" /><{0}:f eqn=\"prod @7 21600 pixelWidth\" /><{0}:f eqn=\"sum @8 21600 0\" /><{0}:f eqn=\"prod @7 21600 pixelHeight\" /><{0}:f eqn=\"sum @10 21600 0\" /></{0}:formulas><{0}:path {1}:extrusionok=\"f\" gradientshapeok=\"t\" {1}:connecttype=\"rect\" /><{1}:lock {0}:ext=\"edit\" aspectratio=\"t\" />";
               java.lang.String recoveredValue29 = "coordsize";
               java.lang.String recoveredValue30 = "";
               java.lang.String recoveredValue31 = "WcSbU~WcSbU";
               java.lang.String recoveredValue32 = com.spire.presentation.packages.sprvqfa.spr_u2156__u201C_((java.lang.String)(recoveredValue31));
               java.lang.String recoveredValue33 = ((com.spire.presentation.packages.sprhfr)(recoveredValue27)).spr_u252E__u253B_((java.lang.String)(recoveredValue29), (java.lang.String)(recoveredValue30), (java.lang.String)(recoveredValue32));
               java.lang.String recoveredValue34 = "id";
               java.lang.String recoveredValue35 = "";
               java.lang.String recoveredValue36 = ((com.spire.presentation.packages.sprhfr)(recoveredValue27)).spr_u252E__u253B_((java.lang.String)(recoveredValue34), (java.lang.String)(recoveredValue35), (java.lang.String)(recoveredValue22));
               java.lang.String recoveredValue37 = "preferrelative";
               java.lang.String recoveredValue38 = "spt";
               java.lang.String recoveredValue39 = "urn:schemas-microsoft-com:office:office";
               int recoveredValue40 = (recoveredValue9 + 1);
               ((com.spire.presentation.packages.sprhfr)(recoveredValue27)).spr_u3027__u253B_((java.lang.String)(recoveredValue38), (java.lang.String)(recoveredValue39), (int)(recoveredValue40));
               java.lang.String recoveredValue41 = "urn:schemas-microsoft-com:office:office";
               java.lang.String recoveredValue42 = "t";
               java.lang.String recoveredValue43 = ((com.spire.presentation.packages.sprhfr)(recoveredValue27)).spr_u252E__u253B_((java.lang.String)(recoveredValue37), (java.lang.String)(recoveredValue41), (java.lang.String)(recoveredValue42));
               java.lang.String recoveredValue44 = "path";
               java.lang.String recoveredValue45 = "";
               java.lang.String recoveredValue46 = "&\u0001\u007f\u0001~-\u000bu\u000bpz\u0001r\u0001zp\u000bx\u000bt3$";
               java.lang.String recoveredValue47 = com.spire.presentation.packages.sprmno.spr_u2156__u201C_((java.lang.String)(recoveredValue46));
               java.lang.String recoveredValue48 = ((com.spire.presentation.packages.sprhfr)(recoveredValue27)).spr_u252E__u253B_((java.lang.String)(recoveredValue44), (java.lang.String)(recoveredValue45), (java.lang.String)(recoveredValue47));
               java.lang.String recoveredValue49 = "filled";
               java.lang.String recoveredValue50 = "";
               java.lang.String recoveredValue51 = "f";
               java.lang.String recoveredValue52 = ((com.spire.presentation.packages.sprhfr)(recoveredValue27)).spr_u252E__u253B_((java.lang.String)(recoveredValue49), (java.lang.String)(recoveredValue50), (java.lang.String)(recoveredValue51));
               java.lang.String recoveredValue53 = "stroked";
               java.lang.String recoveredValue54 = "";
               java.lang.String recoveredValue55 = "f";
               java.lang.String recoveredValue56 = ((com.spire.presentation.packages.sprhfr)(recoveredValue27)).spr_u252E__u253B_((java.lang.String)(recoveredValue53), (java.lang.String)(recoveredValue54), (java.lang.String)(recoveredValue55));
               java.lang.Object[] recoveredValue57 = new java.lang.Object[2];
               java.lang.String recoveredValue58 = "urn:schemas-microsoft-com:vml";
               java.lang.String recoveredValue59 = ((com.spire.presentation.packages.sprhfr)(recoveredValue27)).spr_u233E__u253B_((java.lang.String)(recoveredValue58));
               ((java.lang.Object[])(recoveredValue57))[0] = recoveredValue59;
               java.lang.String recoveredValue60 = "urn:schemas-microsoft-com:office:office";
               java.lang.String recoveredValue61 = ((com.spire.presentation.packages.sprhfr)(recoveredValue27)).spr_u233E__u253B_((java.lang.String)(recoveredValue60));
               ((java.lang.Object[])(recoveredValue57))[1] = recoveredValue61;
               java.lang.String recoveredValue62 = com.spire.presentation.packages.sprraia.spr_u215C__u2031__uFEFF__u2014_((java.lang.String)(recoveredValue28), (java.lang.Object[])(recoveredValue57));
               ((com.spire.presentation.packages.sprhfr)(recoveredValue27)).spr_u252A__u253B_((java.lang.String)(recoveredValue62));
               return (java.lang.String)(recoveredValue22);
            } else {
               java.lang.Object recoveredValue63 = ((java.util.Iterator)(recoveredValue5)).next();
               com.spire.presentation.packages.sprkgr recoveredValue64 = (com.spire.presentation.packages.sprkgr)((java.lang.Object)(recoveredValue63));
               java.lang.Class recoveredValue65 = com.spire.presentation.packages.sprhfr.class;
               java.lang.Object recoveredValue66 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue64), (java.lang.Class)(recoveredValue65));
               com.spire.presentation.packages.sprhfr recoveredValue67 = (com.spire.presentation.packages.sprhfr)((java.lang.Object)(recoveredValue66));
               com.spire.presentation.packages.sprhfr recoveredValue68 = recoveredValue67;
               if (recoveredValue67 == null) {
                  int recoveredValue69 = (int)(recoveredValue9);
                  java.lang.String recoveredValue70 = (java.lang.String)(recoveredValue10);
                  recoveredValue6 = recoveredValue69;
                  recoveredValue7 = recoveredValue70;
                  continue looprecoveredValue8;
               } else {
                  java.lang.String recoveredValue71 = "shapetype";
                  java.lang.String recoveredValue72 = ((com.spire.presentation.packages.sprhfr)(recoveredValue68)).spr_u25A7__u253B_();
                  boolean recoveredValue73 = ((java.lang.String)(recoveredValue71)).equals((java.lang.Object)(recoveredValue72));
                  if ((recoveredValue73 ? 1 : 0) == 0) {
                     int recoveredValue74 = (int)(recoveredValue9);
                     java.lang.String recoveredValue75 = (java.lang.String)(recoveredValue10);
                     recoveredValue6 = recoveredValue74;
                     recoveredValue7 = recoveredValue75;
                     continue looprecoveredValue8;
                  } else {
                     java.lang.String recoveredValue76 = "urn:schemas-microsoft-com:vml";
                     java.lang.String recoveredValue77 = ((com.spire.presentation.packages.sprhfr)(recoveredValue68)).spr_u25A0__u250E_();
                     boolean recoveredValue78 = ((java.lang.String)(recoveredValue76)).equals((java.lang.Object)(recoveredValue77));
                     if ((recoveredValue78 ? 1 : 0) != 0) {
                        java.lang.String recoveredValue79 = "path";
                        java.lang.String recoveredValue80 = "urn:schemas-microsoft-com:vml";
                        com.spire.presentation.packages.sprhfr recoveredValue81 = ((com.spire.presentation.packages.sprhfr)(recoveredValue68)).spr_u2120__u253A_((java.lang.String)(recoveredValue79), (java.lang.String)(recoveredValue80));
                        com.spire.presentation.packages.sprhfr recoveredValue82 = recoveredValue81;
                        java.lang.String recoveredValue83 = "id";
                        java.lang.String recoveredValue84 = "";
                        java.lang.String recoveredValue85 = ((com.spire.presentation.packages.sprhfr)(recoveredValue68)).spr_u258B__u253B_((java.lang.String)(recoveredValue83), (java.lang.String)(recoveredValue84));
                        java.lang.String recoveredValue86 = recoveredValue85;
                        if (recoveredValue85 == null) {
                           int recoveredValue87 = (int)(recoveredValue9);
                           java.lang.String recoveredValue88 = (java.lang.String)(recoveredValue86);
                           recoveredValue6 = recoveredValue87;
                           recoveredValue7 = recoveredValue88;
                           continue looprecoveredValue8;
                        } else {
                           java.lang.String recoveredValue89 = "";
                           boolean recoveredValue90 = ((java.lang.String)(recoveredValue89)).equals((java.lang.Object)(recoveredValue86));
                           if ((recoveredValue90 ? 1 : 0) == 0) {
                              java.lang.String recoveredValue91 = "\r\u001dbUbU\r\u0011";
                              java.lang.String recoveredValue92 = com.spire.presentation.packages.sprvqfa.spr_u2156__u201C_((java.lang.String)(recoveredValue91));
                              boolean recoveredValue93 = ((java.lang.String)(recoveredValue86)).startsWith((java.lang.String)(recoveredValue92));
                              int recoveredValue105;
                              joinrecoveredValue94: {
                        if ((recoveredValue93 ? 1 : 0) == 0) {
                                 recoveredValue105 = (int)(recoveredValue9);
                                 break joinrecoveredValue94;
                              } else {
                                 java.lang.String recoveredValue96 = ((java.lang.String)(recoveredValue86)).substring((int)(8));
                                 java.lang.String recoveredValue97 = recoveredValue96;
                                 boolean recoveredValue98 = com.spire.presentation.packages.sprznp.spr_u2022__u252A_((java.lang.String)(recoveredValue96));
                                 if ((recoveredValue98 ? 1 : 0) == 0) {
                                    recoveredValue105 = (int)(recoveredValue9);
                                    break joinrecoveredValue94;
                                 } else {
                                    int recoveredValue100 = java.lang.Integer.parseInt((java.lang.String)(recoveredValue97));
                                    int recoveredValue101 = recoveredValue100;
                                    if (recoveredValue100 <= recoveredValue9) {
                                       recoveredValue105 = (int)(recoveredValue9);
                                       break joinrecoveredValue94;
                                    } else {
                                       int recoveredValue103 = recoveredValue101;
                                       recoveredValue105 = (int)(recoveredValue103);
                                       break joinrecoveredValue94;
                                    }
                                 }
                              }
                              }
                              java.lang.String recoveredValue106 = "fillok";
                              java.lang.String recoveredValue107 = "";
                              boolean recoveredValue108 = ((com.spire.presentation.packages.sprhfr)(recoveredValue82)).spr_u00AE__u253C_((java.lang.String)(recoveredValue106), (java.lang.String)(recoveredValue107), (boolean)(((1 & 1) != 0)));
                              if ((recoveredValue108 ? 1 : 0) == 0) {
                                 int recoveredValue109 = (int)(recoveredValue105);
                                 java.lang.String recoveredValue110 = (java.lang.String)(recoveredValue86);
                                 recoveredValue6 = recoveredValue109;
                                 recoveredValue7 = recoveredValue110;
                                 continue looprecoveredValue8;
                              } else {
                                 java.lang.String recoveredValue111 = "strokeok";
                                 java.lang.String recoveredValue112 = "";
                                 boolean recoveredValue113 = ((com.spire.presentation.packages.sprhfr)(recoveredValue82)).spr_u00AE__u253C_((java.lang.String)(recoveredValue111), (java.lang.String)(recoveredValue112), (boolean)(((1 & 1) != 0)));
                                 if ((recoveredValue113 ? 1 : 0) != 0) {
                                    return (java.lang.String)(recoveredValue86);
                                 } else {
                                    int recoveredValue114 = (int)(recoveredValue105);
                                    java.lang.String recoveredValue115 = (java.lang.String)(recoveredValue86);
                                    java.util.Iterator recoveredValue116 = (java.util.Iterator)(recoveredValue5);
                                    recoveredValue9 = recoveredValue114;
                                    recoveredValue10 = recoveredValue115;
                                    recoveredValue11 = recoveredValue116;
                                    continue looprecoveredValue12;
                                 }
                              }
                           } else {
                              int recoveredValue117 = (int)(recoveredValue9);
                              java.lang.String recoveredValue118 = (java.lang.String)(recoveredValue86);
                              java.util.Iterator recoveredValue119 = (java.util.Iterator)(recoveredValue5);
                              recoveredValue9 = recoveredValue117;
                              recoveredValue10 = recoveredValue118;
                              recoveredValue11 = recoveredValue119;
                              continue looprecoveredValue12;
                           }
                        }
                     } else {
                        int recoveredValue120 = (int)(recoveredValue9);
                        java.lang.String recoveredValue121 = (java.lang.String)(recoveredValue10);
                        java.util.Iterator recoveredValue122 = (java.util.Iterator)(recoveredValue5);
                        recoveredValue9 = recoveredValue120;
                        recoveredValue10 = recoveredValue121;
                        recoveredValue11 = recoveredValue122;
                        continue looprecoveredValue12;
                     }
                  }
               }
            }
         }
      }
   }

   private static com.spire.presentation.packages.spralq spr_u2514__u2531_(com.spire.presentation.packages.sprqkz arg0, java.lang.String arg1) throws java.io.IOException, java.lang.IllegalAccessException, java.lang.InstantiationException, java.lang.reflect.InvocationTargetException {
      com.spire.presentation.packages.spryfz recoveredValue0 = ((com.spire.presentation.packages.sprqkz)(arg0)).spr_u257B__u2591_((java.lang.String)(arg1));
      com.spire.presentation.packages.spryfz recoveredValue1 = recoveredValue0;
      com.spire.presentation.packages.sprywq recoveredValue3 = new com.spire.presentation.packages.sprywq();
      com.spire.presentation.packages.sprywq recoveredValue4 = recoveredValue3;
      java.lang.Object recoveredValue5 = null;
      java.lang.Object recoveredValue6 = (java.lang.Object)((java.lang.Object)(recoveredValue5));
      com.spire.presentation.packages.spragn recoveredValue27;
      tryExitrecoveredValue7: {
try {
         com.spire.presentation.packages.sprhdn recoveredValue8 = ((com.spire.presentation.packages.sprqkz)(arg0)).spr_u246B_;
         java.lang.String recoveredValue9 = ((java.lang.String)(arg1)).substring((int)(1));
         com.spire.presentation.packages.sprvzm recoveredValue10 = ((com.spire.presentation.packages.sprhdn)(recoveredValue8)).spr_u251A_((java.lang.String)(recoveredValue9));
         com.spire.presentation.packages.spragn recoveredValue11 = ((com.spire.presentation.packages.sprvzm)(recoveredValue10)).spr_u2527__u2505_();
         com.spire.presentation.packages.spragn recoveredValue12 = recoveredValue11;
         recoveredValue6 = (java.lang.Object)(recoveredValue12);
         recoveredValue27 = (com.spire.presentation.packages.spragn)(recoveredValue12);
         break tryExitrecoveredValue7;
      } catch (java.lang.Exception recoveredValue14) {
         java.lang.Object recoveredValue15 = recoveredValue6;
         tryExitrecoveredValue16: {
   try {
            ((com.spire.presentation.packages.sprywq)(recoveredValue4)).spr_u25D1__u251F_((com.spire.presentation.packages.spreen)((com.spire.presentation.packages.spreen)(recoveredValue15)));
            
            break tryExitrecoveredValue16;
         } catch (java.lang.Throwable recoveredValue18) {
            if (recoveredValue15 == null) {
               throw recoveredValue18;
            } else {
               ((com.spire.presentation.packages.spreen)(recoveredValue15)).spr_u222C__uFEFF__u2014_();
               throw recoveredValue18;
            }
         }
         }
         if (recoveredValue15 == null) {
            com.spire.presentation.packages.spralq recoveredValue20 = new com.spire.presentation.packages.spralq();
            com.spire.presentation.packages.spralq recoveredValue21 = recoveredValue20;
            com.spire.presentation.packages.sprqwq recoveredValue22 = ((com.spire.presentation.packages.sprywq)(recoveredValue4)).spr_u252F__u253B_();
            com.spire.presentation.packages.sprfeq.spr_u2585__u2531_((com.spire.presentation.packages.spralq)(recoveredValue20), (com.spire.presentation.packages.sprqwq)(recoveredValue22));
            return (com.spire.presentation.packages.spralq)(recoveredValue20);
         } else {
            ((com.spire.presentation.packages.spreen)(recoveredValue15)).spr_u222C__uFEFF__u2014_();
            com.spire.presentation.packages.spralq recoveredValue24 = new com.spire.presentation.packages.spralq();
            com.spire.presentation.packages.spralq recoveredValue25 = recoveredValue24;
            com.spire.presentation.packages.sprqwq recoveredValue26 = ((com.spire.presentation.packages.sprywq)(recoveredValue4)).spr_u252F__u253B_();
            com.spire.presentation.packages.sprfeq.spr_u2585__u2531_((com.spire.presentation.packages.spralq)(recoveredValue24), (com.spire.presentation.packages.sprqwq)(recoveredValue26));
            return (com.spire.presentation.packages.spralq)(recoveredValue24);
         }
      }
      }
      tryExitrecoveredValue28: {
try {
         ((com.spire.presentation.packages.sprywq)(recoveredValue4)).spr_u25D1__u251F_((com.spire.presentation.packages.spreen)(recoveredValue27));
         
         break tryExitrecoveredValue28;
      } catch (java.lang.Throwable recoveredValue30) {
         if (recoveredValue27 == null) {
            throw recoveredValue30;
         } else {
            ((com.spire.presentation.packages.spreen)(recoveredValue27)).spr_u222C__uFEFF__u2014_();
            throw recoveredValue30;
         }
      }
      }
      if (recoveredValue27 == null) {
         com.spire.presentation.packages.spralq recoveredValue32 = new com.spire.presentation.packages.spralq();
         com.spire.presentation.packages.spralq recoveredValue33 = recoveredValue32;
         com.spire.presentation.packages.sprqwq recoveredValue34 = ((com.spire.presentation.packages.sprywq)(recoveredValue4)).spr_u252F__u253B_();
         com.spire.presentation.packages.sprfeq.spr_u2585__u2531_((com.spire.presentation.packages.spralq)(recoveredValue32), (com.spire.presentation.packages.sprqwq)(recoveredValue34));
         return (com.spire.presentation.packages.spralq)(recoveredValue32);
      } else {
         ((com.spire.presentation.packages.spreen)(recoveredValue27)).spr_u222C__uFEFF__u2014_();
         com.spire.presentation.packages.spralq recoveredValue36 = new com.spire.presentation.packages.spralq();
         com.spire.presentation.packages.spralq recoveredValue37 = recoveredValue36;
         com.spire.presentation.packages.sprqwq recoveredValue38 = ((com.spire.presentation.packages.sprywq)(recoveredValue4)).spr_u252F__u253B_();
         com.spire.presentation.packages.sprfeq.spr_u2585__u2531_((com.spire.presentation.packages.spralq)(recoveredValue36), (com.spire.presentation.packages.sprqwq)(recoveredValue38));
         return (com.spire.presentation.packages.spralq)(recoveredValue36);
      }
   }

   private static void spr_u2585__u2531_(com.spire.presentation.packages.spralq arg0, com.spire.presentation.packages.sprqwq arg1) {
      java.lang.String recoveredValue0 = "spid";
      java.lang.String recoveredValue1 = "";
      java.lang.String recoveredValue2 = ((com.spire.presentation.packages.sprqwq)(arg1)).spr_u258B__u253B_((java.lang.String)(recoveredValue0), (java.lang.String)(recoveredValue1));
      java.lang.String recoveredValue3 = recoveredValue2;
      if (recoveredValue2 == null) {
         com.spire.presentation.packages.sprnxga recoveredValue4 = ((com.spire.presentation.packages.sprqwq)(arg1)).spr_u25CF__u253A_();
         java.util.Iterator recoveredValue5 = ((java.lang.Iterable)(recoveredValue4)).iterator();
         java.util.Iterator recoveredValue6 = recoveredValue5;
         looprecoveredValue7: while (true) {
            boolean recoveredValue8 = ((java.util.Iterator)(recoveredValue6)).hasNext();
            if ((recoveredValue8 ? 1 : 0) == 0) {
               return;
            } else {
               java.lang.Object recoveredValue9 = ((java.util.Iterator)(recoveredValue6)).next();
               com.spire.presentation.packages.sprkgr recoveredValue10 = (com.spire.presentation.packages.sprkgr)((java.lang.Object)(recoveredValue9));
               java.lang.Class recoveredValue11 = com.spire.presentation.packages.sprqwq.class;
               java.lang.Object recoveredValue12 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue10), (java.lang.Class)(recoveredValue11));
               com.spire.presentation.packages.sprqwq recoveredValue13 = (com.spire.presentation.packages.sprqwq)((java.lang.Object)(recoveredValue12));
               com.spire.presentation.packages.sprqwq recoveredValue14 = recoveredValue13;
               if (recoveredValue13 == null) {
                  continue looprecoveredValue7;
               } else {
                  com.spire.presentation.packages.sprfeq.spr_u2585__u2531_((com.spire.presentation.packages.spralq)(arg0), (com.spire.presentation.packages.sprqwq)(recoveredValue14));
                  continue looprecoveredValue7;
               }
            }
         }
      } else {
         java.lang.String recoveredValue15 = "";
         boolean recoveredValue16 = ((java.lang.String)(recoveredValue15)).equals((java.lang.Object)(recoveredValue3));
         if (!((recoveredValue16 ? 1 : 0) != 0)) {
            java.lang.Object recoveredValue17 = ((com.spire.presentation.packages.spralq)(arg0)).put((java.lang.Object)(recoveredValue3), (java.lang.Object)(recoveredValue3));
            return;
         }
         com.spire.presentation.packages.sprnxga recoveredValue18 = ((com.spire.presentation.packages.sprqwq)(arg1)).spr_u25CF__u253A_();
         java.util.Iterator recoveredValue19 = ((java.lang.Iterable)(recoveredValue18)).iterator();
         java.util.Iterator recoveredValue20 = recoveredValue19;
         looprecoveredValue21: while (true) {
            boolean recoveredValue22 = ((java.util.Iterator)(recoveredValue20)).hasNext();
            if ((recoveredValue22 ? 1 : 0) == 0) {
               return;
            } else {
               java.lang.Object recoveredValue23 = ((java.util.Iterator)(recoveredValue20)).next();
               com.spire.presentation.packages.sprkgr recoveredValue24 = (com.spire.presentation.packages.sprkgr)((java.lang.Object)(recoveredValue23));
               java.lang.Class recoveredValue25 = com.spire.presentation.packages.sprqwq.class;
               java.lang.Object recoveredValue26 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue24), (java.lang.Class)(recoveredValue25));
               com.spire.presentation.packages.sprqwq recoveredValue27 = (com.spire.presentation.packages.sprqwq)((java.lang.Object)(recoveredValue26));
               com.spire.presentation.packages.sprqwq recoveredValue28 = recoveredValue27;
               if (recoveredValue27 == null) {
                  continue looprecoveredValue21;
               } else {
                  com.spire.presentation.packages.sprfeq.spr_u2585__u2531_((com.spire.presentation.packages.spralq)(arg0), (com.spire.presentation.packages.sprqwq)(recoveredValue28));
                  continue looprecoveredValue21;
               }
            }
         }
      }
   }


   public sprfeq() {
      super();
      return;
   }

   private static java.lang.String spr_u215C__u2531_(com.spire.presentation.drawing.ColorFormat arg0, com.spire.presentation.ActiveSlide arg1) {
      java.lang.StringBuilder recoveredValue1 = new java.lang.StringBuilder();
      java.lang.StringBuilder recoveredValue2 = recoveredValue1;
      com.spire.presentation.drawing.ColorFormat recoveredValue3 = arg0;
      java.lang.Object recoveredValue4 = null;
      int recoveredValue5 = -1;
      com.spire.presentation.packages.sprgfr recoveredValue6 = ((com.spire.presentation.drawing.ColorFormat)(recoveredValue3)).spr_u2522__u2547_();
      com.spire.presentation.packages.sprgfr recoveredValue7 = com.spire.presentation.packages.sprgfr.spr_u2020_;
      com.spire.presentation.drawing.ColorFormat recoveredValue17;
      int recoveredValue18;
      joinrecoveredValue8: {
if (((java.lang.Object)(recoveredValue6)) != ((java.lang.Object)(recoveredValue7))) {
         recoveredValue17 = (com.spire.presentation.drawing.ColorFormat)(recoveredValue3);
recoveredValue18 = (int)(recoveredValue5);
         break joinrecoveredValue8;
      } else {
         com.spire.presentation.drawing.SchemeColor recoveredValue10 = ((com.spire.presentation.drawing.ColorFormat)(recoveredValue3)).getSchemeColor();
         int recoveredValue11 = ((com.spire.presentation.drawing.SchemeColor)(recoveredValue10)).getValue();
         int recoveredValue12 = recoveredValue11;
         com.spire.presentation.drawing.SchemeColor recoveredValue13 = ((com.spire.presentation.drawing.ColorFormat)(recoveredValue3)).getSchemeColor();
         com.spire.presentation.drawing.ColorFormat recoveredValue14 = ((com.spire.presentation.ActiveSlide)(arg1)).spr_u2592__u2153_((com.spire.presentation.drawing.SchemeColor)(recoveredValue13));
         com.spire.presentation.drawing.ColorFormat recoveredValue15 = recoveredValue14;
         recoveredValue17 = (com.spire.presentation.drawing.ColorFormat)(recoveredValue15);
recoveredValue18 = (int)(recoveredValue12);
         break joinrecoveredValue8;
      }
      }
      com.spire.presentation.packages.sprgfr recoveredValue19 = ((com.spire.presentation.drawing.ColorFormat)(recoveredValue17)).spr_u2522__u2547_();
      com.spire.presentation.packages.sprgfr recoveredValue20 = com.spire.presentation.packages.sprgfr.spr_u00A9_;
      java.lang.String recoveredValue78;
      java.lang.String recoveredValue79;
      joinrecoveredValue21: {
if (((java.lang.Object)(recoveredValue19)) != ((java.lang.Object)(recoveredValue20))) {
         recoveredValue78 = (java.lang.String)((java.lang.String)(recoveredValue4));
recoveredValue79 = (java.lang.String)((java.lang.String)(recoveredValue4));
         break joinrecoveredValue21;
      } else {
         int[] recoveredValue23 = com.spire.presentation.packages.sprxbq.spr_u2031_;
         com.spire.presentation.KnownColors recoveredValue24 = ((com.spire.presentation.drawing.ColorFormat)(recoveredValue17)).getKnownColor();
         int recoveredValue25 = ((com.spire.presentation.KnownColors)(recoveredValue24)).ordinal();
         int recoveredValue26 = recoveredValue23[recoveredValue25];
         switch ((int)(recoveredValue26)) {
            case 1: {
            java.lang.String recoveredValue27 = "black";
            java.lang.String recoveredValue28 = (java.lang.String)(recoveredValue27);
            looprecoveredValue29: while (true) {
               java.lang.String recoveredValue30 = recoveredValue28;
               recoveredValue78 = (java.lang.String)(recoveredValue30);
recoveredValue79 = (java.lang.String)(recoveredValue28);
               break joinrecoveredValue21;
            }
            }
            case 2: {
            java.lang.String recoveredValue32 = "silver";
            java.lang.String recoveredValue33 = recoveredValue32;
            recoveredValue78 = (java.lang.String)(recoveredValue33);
recoveredValue79 = (java.lang.String)(recoveredValue32);
            break joinrecoveredValue21;
            }
            case 3: {
            java.lang.String recoveredValue35 = "gray";
            java.lang.String recoveredValue36 = recoveredValue35;
            recoveredValue78 = (java.lang.String)(recoveredValue36);
recoveredValue79 = (java.lang.String)(recoveredValue35);
            break joinrecoveredValue21;
            }
            case 4: {
            java.lang.String recoveredValue38 = "white";
            java.lang.String recoveredValue39 = recoveredValue38;
            recoveredValue78 = (java.lang.String)(recoveredValue39);
recoveredValue79 = (java.lang.String)(recoveredValue38);
            break joinrecoveredValue21;
            }
            case 5: {
            java.lang.String recoveredValue41 = "maroon";
            java.lang.String recoveredValue42 = recoveredValue41;
            recoveredValue78 = (java.lang.String)(recoveredValue42);
recoveredValue79 = (java.lang.String)(recoveredValue41);
            break joinrecoveredValue21;
            }
            case 6: {
            java.lang.String recoveredValue44 = "red";
            java.lang.String recoveredValue45 = recoveredValue44;
            recoveredValue78 = (java.lang.String)(recoveredValue45);
recoveredValue79 = (java.lang.String)(recoveredValue44);
            break joinrecoveredValue21;
            }
            case 7: {
            java.lang.String recoveredValue47 = "purple";
            java.lang.String recoveredValue48 = recoveredValue47;
            recoveredValue78 = (java.lang.String)(recoveredValue48);
recoveredValue79 = (java.lang.String)(recoveredValue47);
            break joinrecoveredValue21;
            }
            case 8: {
            java.lang.String recoveredValue50 = "fuchsia";
            java.lang.String recoveredValue51 = recoveredValue50;
            recoveredValue78 = (java.lang.String)(recoveredValue51);
recoveredValue79 = (java.lang.String)(recoveredValue50);
            break joinrecoveredValue21;
            }
            case 9: {
            java.lang.String recoveredValue53 = "green";
            java.lang.String recoveredValue54 = recoveredValue53;
            recoveredValue78 = (java.lang.String)(recoveredValue54);
recoveredValue79 = (java.lang.String)(recoveredValue53);
            break joinrecoveredValue21;
            }
            case 10: {
            java.lang.String recoveredValue56 = "lime";
            java.lang.String recoveredValue57 = recoveredValue56;
            recoveredValue78 = (java.lang.String)(recoveredValue57);
recoveredValue79 = (java.lang.String)(recoveredValue56);
            break joinrecoveredValue21;
            }
            case 11: {
            java.lang.String recoveredValue59 = "olive";
            java.lang.String recoveredValue60 = recoveredValue59;
            recoveredValue78 = (java.lang.String)(recoveredValue60);
recoveredValue79 = (java.lang.String)(recoveredValue59);
            break joinrecoveredValue21;
            }
            case 12: {
            java.lang.String recoveredValue62 = "yellow";
            java.lang.String recoveredValue63 = recoveredValue62;
            recoveredValue78 = (java.lang.String)(recoveredValue63);
recoveredValue79 = (java.lang.String)(recoveredValue62);
            break joinrecoveredValue21;
            }
            case 13: {
            java.lang.String recoveredValue65 = "navy";
            java.lang.String recoveredValue66 = recoveredValue65;
            recoveredValue78 = (java.lang.String)(recoveredValue66);
recoveredValue79 = (java.lang.String)(recoveredValue65);
            break joinrecoveredValue21;
            }
            case 14: {
            java.lang.String recoveredValue68 = "blue";
            java.lang.String recoveredValue69 = recoveredValue68;
            recoveredValue78 = (java.lang.String)(recoveredValue69);
recoveredValue79 = (java.lang.String)(recoveredValue68);
            break joinrecoveredValue21;
            }
            case 15: {
            java.lang.String recoveredValue71 = "teal";
            java.lang.String recoveredValue72 = recoveredValue71;
            recoveredValue78 = (java.lang.String)(recoveredValue72);
recoveredValue79 = (java.lang.String)(recoveredValue71);
            break joinrecoveredValue21;
            }
            case 16: {
            java.lang.String recoveredValue74 = "aqua";
            java.lang.String recoveredValue75 = recoveredValue74;
            recoveredValue78 = (java.lang.String)(recoveredValue75);
recoveredValue79 = (java.lang.String)(recoveredValue75);
            break joinrecoveredValue21;
            }
            default: {
            recoveredValue78 = (java.lang.String)((java.lang.String)(recoveredValue4));
recoveredValue79 = (java.lang.String)((java.lang.String)(recoveredValue4));
            break joinrecoveredValue21;
            }
         }
      }
      }
      joinrecoveredValue80: {
if (recoveredValue79 != null) {
         
         break joinrecoveredValue80;
      } else {
         if (recoveredValue18 < 0) {
            com.spire.presentation.packages.sprodr recoveredValue82 = com.spire.presentation.packages.sprodr.spr_u201D_;
            com.spire.presentation.packages.sprmqja recoveredValue83 = ((com.spire.presentation.drawing.ColorFormat)(arg0)).spr_u258B__u2547_((com.spire.presentation.ActiveSlide)(arg1), (com.spire.presentation.packages.sprodr)(recoveredValue82));
            com.spire.presentation.packages.sprmqja recoveredValue84 = recoveredValue83;
            if (recoveredValue78 == null) {
               java.lang.String recoveredValue85 = "b0qq9y<0pq9y<0sq9y<";
               java.lang.String recoveredValue86 = com.spire.presentation.packages.sprmno.spr_u2156__u201C_((java.lang.String)(recoveredValue85));
               java.lang.Object[] recoveredValue87 = new java.lang.Object[3];
               int recoveredValue88 = ((com.spire.presentation.packages.sprmqja)(recoveredValue84)).spr_u201D__u233E__uFEFF__u2014_();
               java.lang.Integer recoveredValue89 = java.lang.Integer.valueOf((int)(recoveredValue88));
               ((java.lang.Object[])(recoveredValue87))[0] = recoveredValue89;
               int recoveredValue90 = ((com.spire.presentation.packages.sprmqja)(recoveredValue84)).spr_u2156__u233C__uFEFF__u2014_();
               java.lang.Integer recoveredValue91 = java.lang.Integer.valueOf((int)(recoveredValue90));
               ((java.lang.Object[])(recoveredValue87))[1] = recoveredValue91;
               int recoveredValue92 = ((com.spire.presentation.packages.sprmqja)(recoveredValue84)).spr_u2018__u233E__uFEFF__u2014_();
               java.lang.Integer recoveredValue93 = java.lang.Integer.valueOf((int)(recoveredValue92));
               ((java.lang.Object[])(recoveredValue87))[2] = recoveredValue93;
               java.lang.StringBuilder recoveredValue94 = com.spire.presentation.packages.sprghha.spr_u252B__u21C7__uFEFF__u2014_((java.lang.StringBuilder)(recoveredValue2), (java.lang.String)(recoveredValue86), (java.lang.Object[])(recoveredValue87));
               if (recoveredValue18 < 0) {
                  java.lang.String recoveredValue95 = ((java.lang.StringBuilder)(recoveredValue2)).toString();
                  return (java.lang.String)(recoveredValue95);
               } else {
                  java.lang.String recoveredValue96 = "r>)U/8";
                  java.lang.String recoveredValue97 = com.spire.presentation.packages.sprvqfa.spr_u2156__u201C_((java.lang.String)(recoveredValue96));
                  java.lang.Object[] recoveredValue98 = new java.lang.Object[1];
                  java.lang.Integer recoveredValue99 = java.lang.Integer.valueOf((int)(recoveredValue18));
                  ((java.lang.Object[])(recoveredValue98))[0] = recoveredValue99;
                  java.lang.StringBuilder recoveredValue100 = com.spire.presentation.packages.sprghha.spr_u252B__u21C7__uFEFF__u2014_((java.lang.StringBuilder)(recoveredValue2), (java.lang.String)(recoveredValue97), (java.lang.Object[])(recoveredValue98));
                  java.lang.String recoveredValue101 = ((java.lang.StringBuilder)(recoveredValue2)).toString();
                  return (java.lang.String)(recoveredValue101);
               }
            } else {
               java.lang.StringBuilder recoveredValue102 = com.spire.presentation.packages.sprghha.spr_u2018__u21C6__uFEFF__u2014_((java.lang.StringBuilder)(recoveredValue2), (java.lang.String)(recoveredValue78));
               if (recoveredValue18 < 0) {
                  java.lang.String recoveredValue103 = ((java.lang.StringBuilder)(recoveredValue2)).toString();
                  return (java.lang.String)(recoveredValue103);
               } else {
                  java.lang.String recoveredValue104 = "r>)U/8";
                  java.lang.String recoveredValue105 = com.spire.presentation.packages.sprvqfa.spr_u2156__u201C_((java.lang.String)(recoveredValue104));
                  java.lang.Object[] recoveredValue106 = new java.lang.Object[1];
                  java.lang.Integer recoveredValue107 = java.lang.Integer.valueOf((int)(recoveredValue18));
                  ((java.lang.Object[])(recoveredValue106))[0] = recoveredValue107;
                  java.lang.StringBuilder recoveredValue108 = com.spire.presentation.packages.sprghha.spr_u252B__u21C7__uFEFF__u2014_((java.lang.StringBuilder)(recoveredValue2), (java.lang.String)(recoveredValue105), (java.lang.Object[])(recoveredValue106));
                  java.lang.String recoveredValue109 = ((java.lang.StringBuilder)(recoveredValue2)).toString();
                  return (java.lang.String)(recoveredValue109);
               }
            }
         } else {
            
            break joinrecoveredValue80;
         }
      }
      }
      int recoveredValue111 = 0;
      int recoveredValue112 = 0;
      int recoveredValue113 = (int)(recoveredValue111);
      int recoveredValue114 = (int)(recoveredValue112);
      int recoveredValue115 = (int)(0);
      looprecoveredValue116: while (true) {
         com.spire.presentation.packages.spricr recoveredValue117 = ((com.spire.presentation.drawing.ColorFormat)(arg0)).spr_u2122__u2557_();
         int recoveredValue118 = ((com.spire.presentation.packages.spricr)(recoveredValue117)).spr_u2593__u00AC_();
         int recoveredValue130;
         int recoveredValue131;
         joinrecoveredValue119: {
   if (recoveredValue115 >= recoveredValue118) {
            recoveredValue130 = (int)(recoveredValue113);
   recoveredValue131 = (int)(recoveredValue113);
            break joinrecoveredValue119;
         } else {
            com.spire.presentation.packages.spricr recoveredValue121 = ((com.spire.presentation.drawing.ColorFormat)(arg0)).spr_u2122__u2557_();
            com.spire.presentation.packages.spradr recoveredValue122 = ((com.spire.presentation.packages.spricr)(recoveredValue121)).spr_u2534_((int)(recoveredValue114));
            boolean recoveredValue123 = ((com.spire.presentation.packages.spradr)(recoveredValue122)).spr_u215E__u253A_();
            if ((recoveredValue123 ? 1 : 0) != 0) {
               int recoveredValue124 = recoveredValue114 + (1);
               int recoveredValue125 = (int)(recoveredValue113);
               int recoveredValue126 = (int)(recoveredValue124);
               int recoveredValue127 = (int)(recoveredValue124);
               recoveredValue113 = recoveredValue125;
               recoveredValue114 = recoveredValue126;
               recoveredValue115 = recoveredValue127;
               continue looprecoveredValue116;
            } else {
               int recoveredValue128 = 1;
               recoveredValue130 = (int)(recoveredValue128);
   recoveredValue131 = (int)(1);
               break joinrecoveredValue119;
            }
         }
         }
         if (recoveredValue131 != 0) {
            java.lang.String recoveredValue137;
            int recoveredValue138;
            joinrecoveredValue132: {
      if (recoveredValue130 == 0) {
               recoveredValue137 = (java.lang.String)(recoveredValue78);
      recoveredValue138 = (int)(recoveredValue18);
               break joinrecoveredValue132;
            } else {
               java.lang.Object recoveredValue134 = null;
               int recoveredValue135 = -1;
               recoveredValue137 = (java.lang.String)((java.lang.String)(recoveredValue134));
      recoveredValue138 = (int)(recoveredValue135);
               break joinrecoveredValue132;
            }
            }
            com.spire.presentation.packages.sprodr recoveredValue139 = com.spire.presentation.packages.sprodr.spr_u201D_;
            com.spire.presentation.packages.sprmqja recoveredValue140 = ((com.spire.presentation.drawing.ColorFormat)(arg0)).spr_u258B__u2547_((com.spire.presentation.ActiveSlide)(arg1), (com.spire.presentation.packages.sprodr)(recoveredValue139));
            com.spire.presentation.packages.sprmqja recoveredValue141 = recoveredValue140;
            joinrecoveredValue142: {
      if (recoveredValue137 == null) {
               java.lang.String recoveredValue143 = "b0qq9y<0pq9y<0sq9y<";
               java.lang.String recoveredValue144 = com.spire.presentation.packages.sprmno.spr_u2156__u201C_((java.lang.String)(recoveredValue143));
               java.lang.Object[] recoveredValue145 = new java.lang.Object[3];
               int recoveredValue146 = ((com.spire.presentation.packages.sprmqja)(recoveredValue141)).spr_u201D__u233E__uFEFF__u2014_();
               java.lang.Integer recoveredValue147 = java.lang.Integer.valueOf((int)(recoveredValue146));
               ((java.lang.Object[])(recoveredValue145))[0] = recoveredValue147;
               int recoveredValue148 = ((com.spire.presentation.packages.sprmqja)(recoveredValue141)).spr_u2156__u233C__uFEFF__u2014_();
               java.lang.Integer recoveredValue149 = java.lang.Integer.valueOf((int)(recoveredValue148));
               ((java.lang.Object[])(recoveredValue145))[1] = recoveredValue149;
               int recoveredValue150 = ((com.spire.presentation.packages.sprmqja)(recoveredValue141)).spr_u2018__u233E__uFEFF__u2014_();
               java.lang.Integer recoveredValue151 = java.lang.Integer.valueOf((int)(recoveredValue150));
               ((java.lang.Object[])(recoveredValue145))[2] = recoveredValue151;
               java.lang.StringBuilder recoveredValue152 = com.spire.presentation.packages.sprghha.spr_u252B__u21C7__uFEFF__u2014_((java.lang.StringBuilder)(recoveredValue2), (java.lang.String)(recoveredValue144), (java.lang.Object[])(recoveredValue145));
               
               break joinrecoveredValue142;
            } else {
               java.lang.StringBuilder recoveredValue154 = com.spire.presentation.packages.sprghha.spr_u2018__u21C6__uFEFF__u2014_((java.lang.StringBuilder)(recoveredValue2), (java.lang.String)(recoveredValue137));
               
               break joinrecoveredValue142;
            }
            }
            joinrecoveredValue156: {
      if (recoveredValue138 < 0) {
               
               break joinrecoveredValue156;
            } else {
               java.lang.String recoveredValue158 = "r>)U/8";
               java.lang.String recoveredValue159 = com.spire.presentation.packages.sprvqfa.spr_u2156__u201C_((java.lang.String)(recoveredValue158));
               java.lang.Object[] recoveredValue160 = new java.lang.Object[1];
               java.lang.Integer recoveredValue161 = java.lang.Integer.valueOf((int)(recoveredValue138));
               ((java.lang.Object[])(recoveredValue160))[0] = recoveredValue161;
               java.lang.StringBuilder recoveredValue162 = com.spire.presentation.packages.sprghha.spr_u252B__u21C7__uFEFF__u2014_((java.lang.StringBuilder)(recoveredValue2), (java.lang.String)(recoveredValue159), (java.lang.Object[])(recoveredValue160));
               
               break joinrecoveredValue156;
            }
            }
            java.lang.String recoveredValue164 = ((java.lang.StringBuilder)(recoveredValue2)).toString();
            return (java.lang.String)(recoveredValue164);
         } else {
            if (((java.lang.Object)(recoveredValue17)) == ((java.lang.Object)(arg0))) {
               java.lang.String recoveredValue170;
               int recoveredValue171;
               joinrecoveredValue165: {
         if (recoveredValue130 == 0) {
                  recoveredValue170 = (java.lang.String)(recoveredValue78);
         recoveredValue171 = (int)(recoveredValue18);
                  break joinrecoveredValue165;
               } else {
                  java.lang.Object recoveredValue167 = null;
                  int recoveredValue168 = -1;
                  recoveredValue170 = (java.lang.String)((java.lang.String)(recoveredValue167));
         recoveredValue171 = (int)(recoveredValue168);
                  break joinrecoveredValue165;
               }
               }
               com.spire.presentation.packages.sprodr recoveredValue172 = com.spire.presentation.packages.sprodr.spr_u201D_;
               com.spire.presentation.packages.sprmqja recoveredValue173 = ((com.spire.presentation.drawing.ColorFormat)(arg0)).spr_u258B__u2547_((com.spire.presentation.ActiveSlide)(arg1), (com.spire.presentation.packages.sprodr)(recoveredValue172));
               com.spire.presentation.packages.sprmqja recoveredValue174 = recoveredValue173;
               joinrecoveredValue175: {
         if (recoveredValue170 == null) {
                  java.lang.String recoveredValue176 = "b0qq9y<0pq9y<0sq9y<";
                  java.lang.String recoveredValue177 = com.spire.presentation.packages.sprmno.spr_u2156__u201C_((java.lang.String)(recoveredValue176));
                  java.lang.Object[] recoveredValue178 = new java.lang.Object[3];
                  int recoveredValue179 = ((com.spire.presentation.packages.sprmqja)(recoveredValue174)).spr_u201D__u233E__uFEFF__u2014_();
                  java.lang.Integer recoveredValue180 = java.lang.Integer.valueOf((int)(recoveredValue179));
                  ((java.lang.Object[])(recoveredValue178))[0] = recoveredValue180;
                  int recoveredValue181 = ((com.spire.presentation.packages.sprmqja)(recoveredValue174)).spr_u2156__u233C__uFEFF__u2014_();
                  java.lang.Integer recoveredValue182 = java.lang.Integer.valueOf((int)(recoveredValue181));
                  ((java.lang.Object[])(recoveredValue178))[1] = recoveredValue182;
                  int recoveredValue183 = ((com.spire.presentation.packages.sprmqja)(recoveredValue174)).spr_u2018__u233E__uFEFF__u2014_();
                  java.lang.Integer recoveredValue184 = java.lang.Integer.valueOf((int)(recoveredValue183));
                  ((java.lang.Object[])(recoveredValue178))[2] = recoveredValue184;
                  java.lang.StringBuilder recoveredValue185 = com.spire.presentation.packages.sprghha.spr_u252B__u21C7__uFEFF__u2014_((java.lang.StringBuilder)(recoveredValue2), (java.lang.String)(recoveredValue177), (java.lang.Object[])(recoveredValue178));
                  
                  break joinrecoveredValue175;
               } else {
                  java.lang.StringBuilder recoveredValue187 = com.spire.presentation.packages.sprghha.spr_u2018__u21C6__uFEFF__u2014_((java.lang.StringBuilder)(recoveredValue2), (java.lang.String)(recoveredValue170));
                  
                  break joinrecoveredValue175;
               }
               }
               joinrecoveredValue189: {
         if (recoveredValue171 < 0) {
                  
                  break joinrecoveredValue189;
               } else {
                  java.lang.String recoveredValue191 = "r>)U/8";
                  java.lang.String recoveredValue192 = com.spire.presentation.packages.sprvqfa.spr_u2156__u201C_((java.lang.String)(recoveredValue191));
                  java.lang.Object[] recoveredValue193 = new java.lang.Object[1];
                  java.lang.Integer recoveredValue194 = java.lang.Integer.valueOf((int)(recoveredValue171));
                  ((java.lang.Object[])(recoveredValue193))[0] = recoveredValue194;
                  java.lang.StringBuilder recoveredValue195 = com.spire.presentation.packages.sprghha.spr_u252B__u21C7__uFEFF__u2014_((java.lang.StringBuilder)(recoveredValue2), (java.lang.String)(recoveredValue192), (java.lang.Object[])(recoveredValue193));
                  
                  break joinrecoveredValue189;
               }
               }
               java.lang.String recoveredValue197 = ((java.lang.StringBuilder)(recoveredValue2)).toString();
               return (java.lang.String)(recoveredValue197);
            } else {
               int recoveredValue198 = 0;
               int recoveredValue199 = (int)(recoveredValue130);
               int recoveredValue200 = (int)(recoveredValue198);
               int recoveredValue201 = (int)(0);
               looprecoveredValue202: while (true) {
                  com.spire.presentation.packages.spricr recoveredValue203 = ((com.spire.presentation.drawing.ColorFormat)(recoveredValue17)).spr_u2122__u2557_();
                  int recoveredValue204 = ((com.spire.presentation.packages.spricr)(recoveredValue203)).spr_u2593__u00AC_();
                  int recoveredValue216;
                  int recoveredValue217;
                  joinrecoveredValue205: {
            if (recoveredValue201 >= recoveredValue204) {
                     recoveredValue216 = (int)(recoveredValue199);
            recoveredValue217 = (int)(recoveredValue199);
                     break joinrecoveredValue205;
                  } else {
                     com.spire.presentation.packages.spricr recoveredValue207 = ((com.spire.presentation.drawing.ColorFormat)(recoveredValue17)).spr_u2122__u2557_();
                     com.spire.presentation.packages.spradr recoveredValue208 = ((com.spire.presentation.packages.spricr)(recoveredValue207)).spr_u2534_((int)(recoveredValue200));
                     boolean recoveredValue209 = ((com.spire.presentation.packages.spradr)(recoveredValue208)).spr_u215E__u253A_();
                     if ((recoveredValue209 ? 1 : 0) != 0) {
                        int recoveredValue210 = recoveredValue200 + (1);
                        int recoveredValue211 = (int)(recoveredValue199);
                        int recoveredValue212 = (int)(recoveredValue210);
                        int recoveredValue213 = (int)(recoveredValue210);
                        recoveredValue199 = recoveredValue211;
                        recoveredValue200 = recoveredValue212;
                        recoveredValue201 = recoveredValue213;
                        continue looprecoveredValue202;
                     } else {
                        int recoveredValue214 = 1;
                        recoveredValue216 = (int)(recoveredValue214);
            recoveredValue217 = (int)(1);
                        break joinrecoveredValue205;
                     }
                  }
                  }
                  java.lang.String recoveredValue223;
                  int recoveredValue224;
                  joinrecoveredValue218: {
            if (recoveredValue217 == 0) {
                     recoveredValue223 = (java.lang.String)(recoveredValue78);
            recoveredValue224 = (int)(recoveredValue18);
                     break joinrecoveredValue218;
                  } else {
                     java.lang.Object recoveredValue220 = null;
                     int recoveredValue221 = -1;
                     recoveredValue223 = (java.lang.String)((java.lang.String)(recoveredValue220));
            recoveredValue224 = (int)(recoveredValue221);
                     break joinrecoveredValue218;
                  }
                  }
                  com.spire.presentation.packages.sprodr recoveredValue225 = com.spire.presentation.packages.sprodr.spr_u201D_;
                  com.spire.presentation.packages.sprmqja recoveredValue226 = ((com.spire.presentation.drawing.ColorFormat)(arg0)).spr_u258B__u2547_((com.spire.presentation.ActiveSlide)(arg1), (com.spire.presentation.packages.sprodr)(recoveredValue225));
                  com.spire.presentation.packages.sprmqja recoveredValue227 = recoveredValue226;
                  joinrecoveredValue228: {
            if (recoveredValue223 == null) {
                     java.lang.String recoveredValue229 = "b0qq9y<0pq9y<0sq9y<";
                     java.lang.String recoveredValue230 = com.spire.presentation.packages.sprmno.spr_u2156__u201C_((java.lang.String)(recoveredValue229));
                     java.lang.Object[] recoveredValue231 = new java.lang.Object[3];
                     int recoveredValue232 = ((com.spire.presentation.packages.sprmqja)(recoveredValue227)).spr_u201D__u233E__uFEFF__u2014_();
                     java.lang.Integer recoveredValue233 = java.lang.Integer.valueOf((int)(recoveredValue232));
                     ((java.lang.Object[])(recoveredValue231))[0] = recoveredValue233;
                     int recoveredValue234 = ((com.spire.presentation.packages.sprmqja)(recoveredValue227)).spr_u2156__u233C__uFEFF__u2014_();
                     java.lang.Integer recoveredValue235 = java.lang.Integer.valueOf((int)(recoveredValue234));
                     ((java.lang.Object[])(recoveredValue231))[1] = recoveredValue235;
                     int recoveredValue236 = ((com.spire.presentation.packages.sprmqja)(recoveredValue227)).spr_u2018__u233E__uFEFF__u2014_();
                     java.lang.Integer recoveredValue237 = java.lang.Integer.valueOf((int)(recoveredValue236));
                     ((java.lang.Object[])(recoveredValue231))[2] = recoveredValue237;
                     java.lang.StringBuilder recoveredValue238 = com.spire.presentation.packages.sprghha.spr_u252B__u21C7__uFEFF__u2014_((java.lang.StringBuilder)(recoveredValue2), (java.lang.String)(recoveredValue230), (java.lang.Object[])(recoveredValue231));
                     
                     break joinrecoveredValue228;
                  } else {
                     java.lang.StringBuilder recoveredValue240 = com.spire.presentation.packages.sprghha.spr_u2018__u21C6__uFEFF__u2014_((java.lang.StringBuilder)(recoveredValue2), (java.lang.String)(recoveredValue223));
                     
                     break joinrecoveredValue228;
                  }
                  }
                  joinrecoveredValue242: {
            if (recoveredValue224 < 0) {
                     
                     break joinrecoveredValue242;
                  } else {
                     java.lang.String recoveredValue244 = "r>)U/8";
                     java.lang.String recoveredValue245 = com.spire.presentation.packages.sprvqfa.spr_u2156__u201C_((java.lang.String)(recoveredValue244));
                     java.lang.Object[] recoveredValue246 = new java.lang.Object[1];
                     java.lang.Integer recoveredValue247 = java.lang.Integer.valueOf((int)(recoveredValue224));
                     ((java.lang.Object[])(recoveredValue246))[0] = recoveredValue247;
                     java.lang.StringBuilder recoveredValue248 = com.spire.presentation.packages.sprghha.spr_u252B__u21C7__uFEFF__u2014_((java.lang.StringBuilder)(recoveredValue2), (java.lang.String)(recoveredValue245), (java.lang.Object[])(recoveredValue246));
                     
                     break joinrecoveredValue242;
                  }
                  }
                  java.lang.String recoveredValue250 = ((java.lang.StringBuilder)(recoveredValue2)).toString();
                  return (java.lang.String)(recoveredValue250);
               }
            }
         }
      }
   }
}
