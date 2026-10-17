package com.spire.presentation.collections;

import com.spire.presentation.ActiveSlide;
import com.spire.presentation.ClickHyperlink;
import com.spire.presentation.DocumentEditException;
import com.spire.presentation.GroupShape;
import com.spire.presentation.IActivePresentation;
import com.spire.presentation.IAudio;
import com.spire.presentation.IAutoShape;
import com.spire.presentation.IEmbedImage;
import com.spire.presentation.IOleObject;
import com.spire.presentation.IShape;
import com.spire.presentation.ISlide;
import com.spire.presentation.ITable;
import com.spire.presentation.IVideo;
import com.spire.presentation.LineEndType;
import com.spire.presentation.LineEndWidth;
import com.spire.presentation.ParagraphEx;
import com.spire.presentation.PlaceholderEx;
import com.spire.presentation.Shape;
import com.spire.presentation.ShapeAdjust;
import com.spire.presentation.ShapeCollection;
import com.spire.presentation.ShapeNode;
import com.spire.presentation.ShapeType;
import com.spire.presentation.SlidePicture;
import com.spire.presentation.TextAutofitType;
import com.spire.presentation.TextShapeType;
import com.spire.presentation.VerticalTextType;
import com.spire.presentation.VideoData;
import com.spire.presentation.VideoPlayMode;
import com.spire.presentation.charts.ChartType;
import com.spire.presentation.charts.IChart;
import com.spire.presentation.charts.entity.ChartData;
import com.spire.presentation.diagrams.ISmartArt;
import com.spire.presentation.diagrams.SmartArtLayoutType;
import com.spire.presentation.drawing.FillFormatType;
import com.spire.presentation.drawing.GraphicFrame;
import com.spire.presentation.drawing.IImageData;
import com.spire.presentation.drawing.OuterShadowEffect;
import com.spire.presentation.packages.spraeca;
import com.spire.presentation.packages.spralq;
import com.spire.presentation.packages.spraqaa;
import com.spire.presentation.packages.sprbhja;
import com.spire.presentation.packages.sprbjr;
import com.spire.presentation.packages.sprbjz;
import com.spire.presentation.packages.sprblz;
import com.spire.presentation.packages.sprboz;
import com.spire.presentation.packages.sprcho;
import com.spire.presentation.packages.sprcjz;
import com.spire.presentation.packages.sprckz;
import com.spire.presentation.packages.sprcmca;
import com.spire.presentation.packages.sprcxba;
import com.spire.presentation.packages.sprdgca;
import com.spire.presentation.packages.sprdlz;
import com.spire.presentation.packages.sprdpz;
import com.spire.presentation.packages.sprebca;
import com.spire.presentation.packages.spredz;
import com.spire.presentation.packages.spreen;
import com.spire.presentation.packages.sprenr;
import com.spire.presentation.packages.sprepr;
import com.spire.presentation.packages.spresca;
import com.spire.presentation.packages.sprfoz;
import com.spire.presentation.packages.sprfrja;
import com.spire.presentation.packages.sprfyy;
import com.spire.presentation.packages.sprged;
import com.spire.presentation.packages.sprgeja;
import com.spire.presentation.packages.sprgfja;
import com.spire.presentation.packages.sprglz;
import com.spire.presentation.packages.sprgmja;
import com.spire.presentation.packages.sprgmz;
import com.spire.presentation.packages.sprgoca;
import com.spire.presentation.packages.sprgqz;
import com.spire.presentation.packages.sprgtja;
import com.spire.presentation.packages.sprgvaa;
import com.spire.presentation.packages.sprhdn;
import com.spire.presentation.packages.sprhfr;
import com.spire.presentation.packages.sprhjca;
import com.spire.presentation.packages.sprieca;
import com.spire.presentation.packages.spriez;
import com.spire.presentation.packages.sprihja;
import com.spire.presentation.packages.sprjhca;
import com.spire.presentation.packages.sprjjz;
import com.spire.presentation.packages.sprjnr;
import com.spire.presentation.packages.sprjpz;
import com.spire.presentation.packages.sprkcca;
import com.spire.presentation.packages.sprkgr;
import com.spire.presentation.packages.sprklja;
import com.spire.presentation.packages.sprkoba;
import com.spire.presentation.packages.sprkyq;
import com.spire.presentation.packages.sprksaa;
import com.spire.presentation.packages.sprlfja;
import com.spire.presentation.packages.sprlzia;
import com.spire.presentation.packages.sprmjz;
import com.spire.presentation.packages.sprmqja;
import com.spire.presentation.packages.sprmsca;
import com.spire.presentation.packages.sprmy;
import com.spire.presentation.packages.sprnhca;
import com.spire.presentation.packages.sprnhz;
import com.spire.presentation.packages.sprniga;
import com.spire.presentation.packages.sprnyja;
import com.spire.presentation.packages.sprocba;
import com.spire.presentation.packages.sprohz;
import com.spire.presentation.packages.sprokz;
import com.spire.presentation.packages.sprolp;
import com.spire.presentation.packages.sprolr;
import com.spire.presentation.packages.sprooz;
import com.spire.presentation.packages.sprovja;
import com.spire.presentation.packages.sprowy;
import com.spire.presentation.packages.sprpcz;
import com.spire.presentation.packages.sprpdja;
import com.spire.presentation.packages.sprpeja;
import com.spire.presentation.packages.sprpgja;
import com.spire.presentation.packages.sprphja;
import com.spire.presentation.packages.sprpoaa;
import com.spire.presentation.packages.sprpqz;
import com.spire.presentation.packages.sprpvy;
import com.spire.presentation.packages.sprqgp;
import com.spire.presentation.packages.sprqkz;
import com.spire.presentation.packages.sprqnz;
import com.spire.presentation.packages.sprraia;
import com.spire.presentation.packages.sprrar;
import com.spire.presentation.packages.sprrvaa;
import com.spire.presentation.packages.sprsgz;
import com.spire.presentation.packages.sprsjca;
import com.spire.presentation.packages.sprsqz;
import com.spire.presentation.packages.sprsuja;
import com.spire.presentation.packages.sprsyy;
import com.spire.presentation.packages.sprtca;
import com.spire.presentation.packages.sprtqaa;
import com.spire.presentation.packages.sprtqz;
import com.spire.presentation.packages.sprtyba;
import com.spire.presentation.packages.sprubba;
import com.spire.presentation.packages.sprusca;
import com.spire.presentation.packages.sprvkja;
import com.spire.presentation.packages.sprvpz;
import com.spire.presentation.packages.sprvqaa;
import com.spire.presentation.packages.sprwgr;
import com.spire.presentation.packages.sprwsz;
import com.spire.presentation.packages.sprwvn;
import com.spire.presentation.packages.sprxbca;
import com.spire.presentation.packages.sprybba;
import com.spire.presentation.packages.spryfz;
import com.spire.presentation.packages.spryhz;
import com.spire.presentation.packages.sprypz;
import com.spire.presentation.packages.sprzhz;
import com.spire.presentation.packages.sprzkz;
import com.spire.presentation.packages.sprzmz;
import com.spire.presentation.packages.sprznja;
import com.spire.presentation.packages.sprzwba;
import com.spire.presentation.packages.sprzyo;
import com.spire.presentation.packages.sprdtz;
import com.spire.presentation.packages.sprepr;
import java.awt.Color;
import java.awt.geom.Point2D;
import java.awt.geom.Rectangle2D;
import java.awt.image.BufferedImage;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class ShapeList {
   private sprqgp spr_u2508__u2153_/* $VF was: spr┈⅓ */(sprdtz canvas, sprvkja bmp) {
      if (canvas.spr_u222B__u00AC_() == 0 || canvas.spr_u2525__uFEFF__u2014_() == 0) return new sprqgp();
      float x = (float)bmp.spr_u222B__u00AC_() / (float)canvas.spr_u222B__u00AC_() * 72.0F / 96.0F;
      float y = (float)bmp.spr_u2525__uFEFF__u2014_() / (float)canvas.spr_u2525__uFEFF__u2014_() * 72.0F / 96.0F;
      return new sprqgp(x, 0.0F, 0.0F, y, 0.0F, 0.0F);
   }
   private static double spr_u252F__u2153_/* $VF was: spr┯⅓ */(Point2D start, Point2D mid, Point2D end) {
      double ax = start.getX() - mid.getX();
      double ay = start.getY() - mid.getY();
      double bx = end.getX() - mid.getX();
      double by = end.getY() - mid.getY();
      return Math.acos((ax * bx + ay * by) / (Math.sqrt(ax * ax + ay * ay) * Math.sqrt(bx * bx + by * by)));
   }

   private static double spr_u2515__u2153_/* $VF was: spr┕⅓ */(double lineWidth, double rotation) {
      return lineWidth / 2.0 / Math.sin(rotation / 2.0);
   }
   private static float[] spr_u2042__u2153_/* $VF was: spr⁂⅓ */(float[] a, float[] b) {
      return new float[]{Math.min(a[0], b[0]), Math.min(a[1], b[1]), Math.max(a[2], b[2]), Math.max(a[3], b[3])};
   }
   private static final String spr_uFE3C_ = "<%1$s:nvCxnSpPr><%1$s:cNvPr id=\"0\" name=\"New connector\" /><%1$s:cNvCxnSpPr /><%1$s:nvPr /></%1$s:nvCxnSpPr><%1$s:spPr><%2$s:xfrm><%2$s:off x=\"0\" y=\"0\" /><%2$s:ext cx=\"914400\" cy=\"914400\" /></%2$s:xfrm><%2$s:prstGeom prst=\"line\"><%2$s:avLst /></%2$s:prstGeom></%1$s:spPr><%1$s:style><%2$s:lnRef idx=\"1\"><%2$s:schemeClr val=\"accent1\" /></%2$s:lnRef><%2$s:fillRef idx=\"0\"><%2$s:schemeClr val=\"accent1\" /></%2$s:fillRef><%2$s:effectRef idx=\"0\"><%2$s:schemeClr val=\"accent1\" /></%2$s:effectRef><%2$s:fontRef idx=\"minor\"><%2$s:schemeClr val=\"tx1\" /></%2$s:fontRef></%1$s:style>";
   public GroupShape spr_u2023_;
   private static final String spr_u2013_ = "<%1$s:nvSpPr><%1$s:cNvPr id=\"0\" name=\"New shape\" /><%1$s:cNvSpPr /><%1$s:nvPr /></%1$s:nvSpPr><%1$s:spPr><%2$s:xfrm><%2$s:off x=\"0\" y=\"0\" /><%2$s:ext cx=\"914400\" cy=\"914400\" /></%2$s:xfrm><%2$s:prstGeom prst=\"ellipse\"><%2$s:avLst /></%2$s:prstGeom></%1$s:spPr><%1$s:style><%2$s:lnRef idx=\"2\"><%2$s:schemeClr val=\"accent1\"><%2$s:shade val=\"50000\" /></%2$s:schemeClr></%2$s:lnRef><%2$s:fillRef idx=\"1\"><%2$s:schemeClr val=\"accent1\" /></%2$s:fillRef><%2$s:effectRef idx=\"0\"><%2$s:schemeClr val=\"accent1\" /></%2$s:effectRef><%2$s:fontRef idx=\"minor\"><%2$s:schemeClr val=\"lt1\" /></%2$s:fontRef></%1$s:style><%1$s:txBody><%2$s:bodyPr rtlCol=\"0\" anchor=\"ctr\" /><%2$s:lstStyle /><%2$s:p><%2$s:pPr algn=\"ctr\" /><%2$s:endParaRPr lang=\"en-US\" /></%2$s:p></%1$s:txBody>";
   public sprebca spr_uFEFF__u2014_;
   private static final String spr_u00AC_ = "<%1$s:nvGraphicFramePr><%1$s:cNvPr id=\"9\" name=\"ChartObject\" /><%1$s:cNvGraphicFramePr /><%1$s:nvPr /></%1$s:nvGraphicFramePr><%1$s:xfrm><%2$s:off x=\"1524000\" y=\"1397000\" /><%2$sext cx=\"6096000\" cy=\"4064000\" /></%1$s:xfrm><%2$s:graphic><%2$s:graphicData uri=\"http://schemas.microsoft.com/office/drawing/2014/chartex\"><cx:chart xmlns:cx=\"http://schemas.microsoft.com/office/drawing/2014/chartex\" xmlns:r=\"http://schemas.openxmlformats.org/officeDocument/2006/relationships\" r:id=\"\" /></%2$s:graphicData></%2$s:graphic>";
   public sprwvn spr_uFE3B_;
   private static final sprusca spr_u203B_;
   public sprzwba spr_u00A7_;
   private static final String spr_u2046_ = "<%1$s:nvSpPr><%1$s:cNvPr id=\"0\" name=\"New shape\" /><%1$s:cNvSpPr><%2$s:spLocks noGrp=\"1\"/></%1$s:cNvSpPr><%1$s:nvPr /></%1$s:nvSpPr><%1$s:spPr /><%1$s:txBody><%2$s:bodyPr /><%2$s:lstStyle /><%2$s:p><%2$s:endParaRPr lang=\"en-US\" /></%2$s:p></%1$s:txBody>";
   public IActivePresentation spr_u2122_;
   private static final String spr_u2021_ = "<%1$s:nvSpPr><%1$s:cNvPr id=\"0\" name=\"New shape\" /><%1$s:cNvSpPr /><%1$s:nvPr /></%1$s:nvSpPr><%1$s:spPr><%2$s:xfrm><%2$s:off x=\"0\" y=\"0\" /><%2$s:ext cx=\"914400\" cy=\"914400\" /></%2$s:xfrm><%2$s:prstGeom prst=\"arc\"><%2$s:avLst /></%2$s:prstGeom></%1$s:spPr><%1$s:style><%2$s:lnRef idx=\"1\"><%2$s:schemeClr val=\"accent1\" /></%2$s:lnRef><%2$s:fillRef idx=\"0\"><%2$s:schemeClr val=\"accent1\" /></%2$s:fillRef><%2$s:effectRef idx=\"0\"><%2$s:schemeClr val=\"accent1\" /></%2$s:effectRef><%2$s:fontRef idx=\"minor\"><%2$s:schemeClr val=\"tx1\" /></%2$s:fontRef></%1$s:style><%1$s:txBody><%2$s:bodyPr rtlCol=\"0\" anchor=\"ctr\" /><%2$s:lstStyle /><%2$s:p><%2$s:pPr algn=\"ctr\" /><%2$s:endParaRPr lang=\"en-US\" /></%2$s:p></%1$s:txBody>";
   private float spr_u2022_ = 50.0F;
   public SlidePicture spr_u00AE_;
   public sprdgca spr_u00A9_;
   private static final String spr_u2019_ = "<%1$s:nvGraphicFramePr><%1$s:cNvPr id=\"0\" name=\"New Table\" /><%1$s:cNvGraphicFramePr><%2$s:graphicFrameLocks noGrp=\"1\" /></%1$s:cNvGraphicFramePr><%1$s:nvPr /></%1$s:nvGraphicFramePr><%1$s:xfrm><%2$s:off x=\"0\" y=\"0\" /><%2$s:ext cx=\"6096000\" cy=\"370840\" /></%1$s:xfrm><%2$s:graphic><%2$s:graphicData uri=\"htt%1$s://schemas.openxmlformats.org/drawingml/2006/table\"><%2$s:tbl><%2$s:tblPr firstRow=\"1\" bandRow=\"1\" /><%2$s:tblGrid><%2$s:gridCol w=\"6096000\" /></%2$s:tblGrid><%2$s:tr h=\"370840\"><%2$s:tc><%2$s:txBody><%2$s:bodyPr /><%2$s:lstStyle /><%2$s:p><%2$s:endParaRPr dirty=\"0\" /></%2$s:p></%2$s:txBody><%2$s:tcPr /></%2$s:tc></%2$s:tr></%2$s:tbl></%2$s:graphicData></%2$s:graphic>";
   private static final String spr_u00B6_ = "<%1$s:nvPicPr><%1$s:cNvPr id=\"0\" name=\"New picture\" /><%1$s:cNvPicPr /><%1$s:nvPr /></%1$s:nvPicPr><%1$s:blipFill><%2$s:blip /><%2$s:stretch><%2$s:fillRect /></%2$s:stretch></%1$s:blipFill><%1$s:spPr><%2$s:xfrm><%2$s:off x=\"0\" y=\"0\" /><%2$s:ext cx=\"914400\" cy=\"914400\" /></%2$s:xfrm><%2$s:prstGeom prst=\"rect\"/><%2$s:ln><%2$s:solidFill><%2$s:schemeClr val=\"tx2\"><%2$s:lumMod val=\"60000\" /><%2$s:lumOff val=\"40000\" /></%2$s:schemeClr></%2$s:solidFill></%2$s:ln></%1$s:spPr>";
   private static sprmy spr_u201C_;
   private static final String spr_u2018_ = "http://schemas.openxmlformats.org/drawingml/2006/table";
   private static final String spr_u2020_ = "<%1$s:nvGraphicFramePr><%1$s:cNvPr id=\"0\" name=\"OleObject\" /><%1$s:cNvGraphicFramePr><%2$s:graphicFrameLocks noChangeAspect=\"1\" /></%1$s:cNvGraphicFramePr><%1$s:nvPr /></%1$s:nvGraphicFramePr><%1$s:xfrm><%2$s:off x=\"0\" y=\"0\" /><%2$s:ext cx=\"0\" cy=\"0\" /></%1$s:xfrm><%2$s:graphic><%2$s:graphicData uri=\"http://schemas.openxmlformats.org/presentationml/2006/ole\"><%1$s:oleObj name=\"OleObject\" r:id=\"*\" imgW=\"0\" imgH=\"0\" progId=\"\"><%1$s:embed /></%1$s:oleObj></%2$s:graphicData></%2$s:graphic>";
   private static final String spr_u2026_ = "<%1$s:nvGraphicFramePr><%1$s:cNvPr id=\"9\" name=\"ChartObject\" /><%1$s:cNvGraphicFramePr /><%1$s:nvPr /></%1$s:nvGraphicFramePr><%1$s:xfrm><%2$s:off x=\"1524000\" y=\"1397000\" /><%2$sext cx=\"6096000\" cy=\"4064000\" /></%1$s:xfrm><%2$s:graphic><%2$s:graphicData uri=\"http://schemas.openxmlformats.org/drawingml/2006/chart\"><c:chart xmlns:c=\"http://schemas.openxmlformats.org/drawingml/2006/chart\" xmlns:r=\"http://schemas.openxmlformats.org/officeDocument/2006/relationships\" r:id=\"\" /></%2$s:graphicData></%2$s:graphic>";
   public sprwgr spr_u203C_;
   private static final String spr_u201D_ = "<%1$s:nvGraphicFramePr><%1$s:cNvPr id=\"0\" name=\"New Diagram\" /><%1$s:cNvGraphicFramePr /><%1$s:nvPr /></%1$s:nvGraphicFramePr><%1$s:xfrm><%2$s:off x=\"0\" y=\"0\" /><%2$s:ext cx=\"0\" cy=\"0\" /></%1$s:xfrm><%2$s:graphic><%2$s:graphicData uri=\"http://schemas.openxmlformats.org/drawingml/2006/diagram\"><dgm:relIds xmlns:dgm=\"http://schemas.openxmlformats.org/drawingml/2006/diagram\" xmlns:r=\"http://schemas.openxmlformats.org/officeDocument/2006/relationships\" %3$s:dm=\"\" %3$s:lo=\"\" %3$s:qs=\"\" %3$s:cs=\"\" /></%2$s:graphicData></%2$s:graphic>";
   private static final String spr_u2031_ = "<%1$s:nvPicPr><%1$s:cNvPr id=\"0\" name=\"New Audio\" /><%1$s:cNvPicPr> <%2$s:picLocks noRot=\"1\" noChangeAspect=\"1\" /> </%1$s:cNvPicPr><%1$s:nvPr /></%1$s:nvPicPr><%1$s:blipFill><%2$s:blip /><%2$s:stretch><%2$s:fillRect /></%2$s:stretch></%1$s:blipFill><%1$s:spPr><%2$s:xfrm><%2$s:off x=\"0\" y=\"0\" /><%2$s:ext cx=\"914400\" cy=\"914400\" /></%2$s:xfrm><%2$s:prstGeom prst=\"rect\"/><%2$s:ln></%2$s:ln></%1$s:spPr>";

   public sprebca spr_u252E__u2153_/* $VF was: spr┮⅓ */(ChartType charttype, float f, float f1, float f2, float f3, int i, boolean j) throws Exception {
      if (this.spr_u2122_ == null) {
         return null;
      }

      String s = this.spr_u2023_.spr_uFE3B_.spr_u25A0__u250E_/* $VF was: spr■┎ */();
      String s1 = "http://schemas.openxmlformats.org/drawingml/2006/main";
      sprhfr sprhfr = null;
      boolean a;
      sprhfr sprhfrx;
      if (a = sprebca.spr_u2588__u3028_/* $VF was: spr█〨 */(charttype)) {
         String s2 = "http://schemas.openxmlformats.org/markup-compatibility/2006";
         sprhfr ax = this.spr_u2023_.spr_uFE3B_.spr_u25A1__u253B_/* $VF was: spr□┻ */("AlternateContent", s2).spr_u25A1__u253B_/* $VF was: spr□┻ */("Choice", s2);
         ax.spr_uFE3C__u253B_/* $VF was: spr︼┻ */(
            sprged.spr_u2156__u201C_/* $VF was: spr⅖“ */("ckwhh<x~*"),
            sprcmca.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "9\u0015%\u0011kN~\u00122\t4\f0\u0012\u007f\f8\u0002#\u000e\"\u000e7\u0015\u007f\u0002>\f~\u000e7\u00078\u00024N5\u00130\u00168\u000f6NcQ`T~X~Y~\u00029\u0000#\u00154\u0019"
            )
         );
         ax.spr_uFE3C__u253B_/* $VF was: spr︼┻ */("Requires", sprged.spr_u2156__u201C_/* $VF was: spr⅖“ */("x~*"));
         sprhfrx = sprhfr = ax.spr_u25A1__u253B_/* $VF was: spr□┻ */("graphicFrame", s);
         Object[] aobject1 = new Object[2];
         boolean flag2 = true;
         aobject1[0] = this.spr_u2023_.spr_uFE3B_.spr_u233E__u253B_/* $VF was: spr⌾┻ */(s);
         aobject1[1] = this.spr_u2023_.spr_uFE3B_.spr_u233E__u253B_/* $VF was: spr⌾┻ */(s1);
         sprhfrx.spr_u252A__u253B_/* $VF was: spr┪┻ */(
            String.format(
               "<%1$s:nvGraphicFramePr><%1$s:cNvPr id=\"9\" name=\"ChartObject\" /><%1$s:cNvGraphicFramePr /><%1$s:nvPr /></%1$s:nvGraphicFramePr><%1$s:xfrm><%2$s:off x=\"1524000\" y=\"1397000\" /><%2$sext cx=\"6096000\" cy=\"4064000\" /></%1$s:xfrm><%2$s:graphic><%2$s:graphicData uri=\"http://schemas.microsoft.com/office/drawing/2014/chartex\"><cx:chart xmlns:cx=\"http://schemas.microsoft.com/office/drawing/2014/chartex\" xmlns:r=\"http://schemas.openxmlformats.org/officeDocument/2006/relationships\" r:id=\"\" /></%2$s:graphicData></%2$s:graphic>",
               aobject1
            )
         );
         sprhfrx = sprhfr;
      } else {
         sprhfrx = sprhfr = this.spr_u2023_.spr_uFE3B_.spr_u25A1__u253B_/* $VF was: spr□┻ */("graphicFrame", s);
         Object[] aobject = new Object[2];
         boolean flag1 = true;
         aobject[0] = this.spr_u2023_.spr_uFE3B_.spr_u233E__u253B_/* $VF was: spr⌾┻ */(s);
         aobject[1] = this.spr_u2023_.spr_uFE3B_.spr_u233E__u253B_/* $VF was: spr⌾┻ */(s1);
         sprhfrx.spr_u252A__u253B_/* $VF was: spr┪┻ */(
            String.format(
               "<%1$s:nvGraphicFramePr><%1$s:cNvPr id=\"9\" name=\"ChartObject\" /><%1$s:cNvGraphicFramePr /><%1$s:nvPr /></%1$s:nvGraphicFramePr><%1$s:xfrm><%2$s:off x=\"1524000\" y=\"1397000\" /><%2$sext cx=\"6096000\" cy=\"4064000\" /></%1$s:xfrm><%2$s:graphic><%2$s:graphicData uri=\"http://schemas.openxmlformats.org/drawingml/2006/chart\"><c:chart xmlns:c=\"http://schemas.openxmlformats.org/drawingml/2006/chart\" xmlns:r=\"http://schemas.openxmlformats.org/officeDocument/2006/relationships\" r:id=\"\" /></%2$s:graphicData></%2$s:graphic>",
               aobject
            )
         );
         sprhfrx = sprhfr;
      }

      sprhfrx.spr_u2515__u253B_/* $VF was: spr┕┻ */();
      sprhfr.spr_u215B__u253A_/* $VF was: spr⅛┺ */();
      sprebca sprebcaxx = (sprebca)spr_u322B__u20E1__u3028_/* $VF was: spr㈫⃡〨 */(this.spr_u2023_.getSlide(), sprhfr, null);
      sprebcaxx.spr_u2327_ = charttype;
      sprebca sprebcax;
      if (a) {
         sprebcaxx.spr_u2530__u3028_/* $VF was: spr┰〨 */(true);
         sprebcax = sprebcaxx;
      } else {
         sprebcaxx.spr_u2504__u233E_/* $VF was: spr┄⌾ */(true);
         sprebcax = sprebcaxx;
      }

      sprebcax.spr_u253E__u253F_/* $VF was: spr┾┿ */(this.spr_u2023_.getSlide().spr_u232B__u2153_/* $VF was: spr⌫⅓ */());
      if (i == -1) {
         this.spr_u253E__u2153_/* $VF was: spr┾⅓ */(sprebcaxx);
      } else {
         this.spr_u2542__u2539_/* $VF was: spr╂┹ */(i, sprebcaxx);
         sprebcaxx = sprebcaxx;
      }

      sprebcaxx.setFrame(new GraphicFrame(f, f1, f2, f3, false, false, 0.0F));
      if (!j) {
         sprebcaxx.getCategories().clear();
         sprebcaxx.getSeries().clear();
         sprebcaxx.getChartData().clear(0, 0, 10, 10);
      }

      if (j && sprebcaxx.hasLegend() && sprebcaxx.getChartLegend() != null && sprebcaxx.getSeries().getSeriesLabel() != null) {
         sprebcaxx.getChartLegend().setEntrys(sprebcaxx.getSeries().getSeriesLabel());
      }

      return sprebcaxx;
   }

   public void insertAudioMedia(int i, String s, float f, float f1) throws Exception {
      this.insertAudioMedia(i, s, f, f1, false);
   }

   public void insertTable(int i, float f, float f1, ITable itable) throws Exception {
      this.spr_u00A9_ = this.spr_u224B__u2153_/* $VF was: spr≋⅓ */(i, f, f1, (sprdgca)itable);
   }

   public sprtca iterator() {
      return this.spr_uFE3B_.iterator();
   }

   public IChart appendChart(ChartType charttype, Rectangle2D rectangle2d) throws Exception {
      return this.spr_u25A4__u2153_/* $VF was: spr▤⅓ */(charttype, sprgeja.spr_u2595__u232E__uFEFF__u2014_/* $VF was: spr▕⌮﻿— */(rectangle2d), true);
   }

   public void insertAudioMedia(int i, InputStream inputstream, Rectangle2D rectangle2d) throws Exception {
      this.spr_u2518__u2153_/* $VF was: spr┘⅓ */(i, spreen.spr_u2591__u2501_/* $VF was: spr░━ */(inputstream), sprgeja.spr_u2595__u232E__uFEFF__u2014_/* $VF was: spr▕⌮﻿— */(rectangle2d));
   }

   public int indexOf(IShape ishape) {
      return this.spr_uFE3B_.indexOf(ishape);
   }

   public void removeAt(int i) {
      spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.get(i), Shape.class).spr_u2155__u253F_/* $VF was: spr⅕┿ */();
      this.spr_uFE3B_.remove(i);
   }

   public void spr_u233B__u2153_/* $VF was: spr⌻⅓ */(int i, ChartType charttype, Rectangle2D rectangle2d) throws Exception {
      this.spr_u21A0__u2153_/* $VF was: spr↠⅓ */(i, charttype, sprgeja.spr_u2595__u232E__uFEFF__u2014_/* $VF was: spr▕⌮﻿— */(rectangle2d));
   }

   public void zOrder(int i, IShape... aishape) throws DocumentEditException {
      if (i < 0 || i > this.getCount() - aishape.length) {
         throw new DocumentEditException(sprcmca.spr_u2156__u201C_/* $VF was: spr⅖“ */(".$\u0015q\u000e7A#\u0000?\u00064O"));
      }

      if (aishape.length != 0) {
         spralq spralq = new spralq(aishape.length);

         int j;
         for (int i6 = j = 0; i6 < aishape.length; i6 = j) {
            if (spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(aishape[j], Shape.class).spr_u00AC_ != this) {
               throw new DocumentEditException(sprged.spr_u2156__u201C_/* $VF was: spr⅖“ */("Br`}cicue~&kt~u~hogooth5"));
            }

            if (spralq.containsKey(aishape[j])) {
               throw new DocumentEditException(
                  new StringBuilder().insert(0, sprcmca.spr_u2156__u201C_/* $VF was: spr⅖“ */("%$\u0011=\b2\u0000%\u0004q\u00129\u0000!\u0004kA")).append(j).toString()
               );
            }

            spralq.put(aishape[j], aishape[j++]);
         }

         j = this.spr_uFE3B_.size();
         int k = 0;
         int[] aint1 = new int[aishape.length];
         boolean flag = true;
         int[] aint = aint1;

         int a;
         for (int j3 = a = 0; j3 < j; j3 = ++a) {
            if (spralq.containsKey(this.spr_uFE3B_.get(a))) {
               aint[k++] = a;
            }
         }

         if (k < aishape.length) {
            throw new DocumentEditException(sprged.spr_u2156__u201C_/* $VF was: spr⅖“ */("T~ktp~b;uwo\u007fc5"));
         }

         synchronized (this.spr_uFE3B_.getSyncRoot()) {
            int i1;
            int i4 = i;
            int k3 = i1 = 0;

            while (true) {
               if (k3 >= aint.length - 1) {
                  i4 = i;
                  break;
               }

               int ax = aint[i1] - i1;
               int axx;
               if ((axx = aint[i1 + 1] - i1 - 2) >= i) {
                  axx = i - 1;
               }

               int axxx;
               for (int l3 = axxx = ax; l3 <= axx; l3 = axxx) {
                  int i5 = axxx;
                  int k5 = axxx + i1 + 1;
                  axxx++;
                  this.spr_uFE3B_.set(i5, aishape[k5]);
               }

               if (axx == i - 1) {
                  i4 = i;
                  break;
               }

               k3 = ++i1;
            }

            i1 = i4 + aishape.length - 1;
            int k2 = 0;
            int l2 = aint.length - 1;

            for (int j4 = k2; j4 < aint.length - 1; l2--) {
               int i3 = aint[l2] + k2;
               int ax;
               if ((ax = aint[l2 - 1] + k2 + 2) <= i1) {
                  ax = i1 + 1;
               }

               int axx;
               for (int k4 = axx = i3; k4 >= ax; k4 = axx) {
                  int j5 = axx;
                  int l5 = axx - k2 - 1;
                  axx--;
                  this.spr_uFE3B_.set(j5, aishape[l5]);
               }

               if (ax == i1 + 1) {
                  break;
               }

               j4 = ++k2;
            }

            for (int l4 = k2 = 0; l4 < aishape.length; l4 = k2) {
               this.spr_uFE3B_.set(i + k2, aishape[k2++]);
            }
         }
      }
   }

   public IAudio spr_u215B__u2153_/* $VF was: spr⅛⅓ */(spreen spreen, sprgeja sprgeja) throws Exception {
      return this.spr_u21C7__u2154_/* $VF was: spr⇇⅔ */(
         sprgeja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), sprgeja.spr_u3181_(), sprgeja.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), sprgeja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */(), spreen, -1
      );
   }

   public Shape spr_u250A__u2153_/* $VF was: spr┊⅓ */(ShapeType shapetype) throws Exception {
      String s;
      ShapeType shapetype1;
      if (spr_u201C_.spr_u2444__u00A9_/* $VF was: spr⑄© */(shapetype)) {
         s = "<%1$s:nvSpPr><%1$s:cNvPr id=\"0\" name=\"New shape\" /><%1$s:cNvSpPr /><%1$s:nvPr /></%1$s:nvSpPr><%1$s:spPr><%2$s:xfrm><%2$s:off x=\"0\" y=\"0\" /><%2$s:ext cx=\"914400\" cy=\"914400\" /></%2$s:xfrm><%2$s:prstGeom prst=\"arc\"><%2$s:avLst /></%2$s:prstGeom></%1$s:spPr><%1$s:style><%2$s:lnRef idx=\"1\"><%2$s:schemeClr val=\"accent1\" /></%2$s:lnRef><%2$s:fillRef idx=\"0\"><%2$s:schemeClr val=\"accent1\" /></%2$s:fillRef><%2$s:effectRef idx=\"0\"><%2$s:schemeClr val=\"accent1\" /></%2$s:effectRef><%2$s:fontRef idx=\"minor\"><%2$s:schemeClr val=\"tx1\" /></%2$s:fontRef></%1$s:style><%1$s:txBody><%2$s:bodyPr rtlCol=\"0\" anchor=\"ctr\" /><%2$s:lstStyle /><%2$s:p><%2$s:pPr algn=\"ctr\" /><%2$s:endParaRPr lang=\"en-US\" /></%2$s:p></%1$s:txBody>";
         shapetype1 = shapetype;
      } else {
         s = "<%1$s:nvSpPr><%1$s:cNvPr id=\"0\" name=\"New shape\" /><%1$s:cNvSpPr /><%1$s:nvPr /></%1$s:nvSpPr><%1$s:spPr><%2$s:xfrm><%2$s:off x=\"0\" y=\"0\" /><%2$s:ext cx=\"914400\" cy=\"914400\" /></%2$s:xfrm><%2$s:prstGeom prst=\"ellipse\"><%2$s:avLst /></%2$s:prstGeom></%1$s:spPr><%1$s:style><%2$s:lnRef idx=\"2\"><%2$s:schemeClr val=\"accent1\"><%2$s:shade val=\"50000\" /></%2$s:schemeClr></%2$s:lnRef><%2$s:fillRef idx=\"1\"><%2$s:schemeClr val=\"accent1\" /></%2$s:fillRef><%2$s:effectRef idx=\"0\"><%2$s:schemeClr val=\"accent1\" /></%2$s:effectRef><%2$s:fontRef idx=\"minor\"><%2$s:schemeClr val=\"lt1\" /></%2$s:fontRef></%1$s:style><%1$s:txBody><%2$s:bodyPr rtlCol=\"0\" anchor=\"ctr\" /><%2$s:lstStyle /><%2$s:p><%2$s:pPr algn=\"ctr\" /><%2$s:endParaRPr lang=\"en-US\" /></%2$s:p></%1$s:txBody>";
         shapetype1 = shapetype;
      }

      return this.spr_u2520__u2153_/* $VF was: spr┠⅓ */("sp", s, shapetype1);
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public IVideo spr_uFEFF__u2014__u2154_/* $VF was: spr﻿—⅔ */(String s, sprgeja sprgeja, boolean i) throws Exception {
      if (i) {
         sprzwba a = this.spr_u21AE__u2154_/* $VF was: spr↮⅔ */(
            sprgeja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), sprgeja.spr_u3181_(), sprgeja.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), sprgeja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */(), s, -1
         );
         a.setPlayMode(VideoPlayMode.ON_CLICK);
         sprgfja sprgfja = sprbhja.spr_u2507__u232B__uFEFF__u2014_/* $VF was: spr┇⌫﻿— */(s, 3, 1);
         boolean flag = false /* VF: Semaphore variable */;

         try {
            flag = true;
            VideoData ax = ((Shape)this.getParent()).getParent().spr_u222F__u2026_/* $VF was: spr∯… */().spr_u250D__u2155_/* $VF was: spr┍⅕ */().spr_u2580__u3004_/* $VF was: spr▀〄 */(sprgfja);
            a.setEmbeddedVideoData(ax);
            flag = false;
         } finally {
            if (flag) {
               if (sprgfja != null) {
                  sprgfja.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
               }
            }
         }

         if (sprgfja != null) {
            sprgfja.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
            return a;
         } else {
            return a;
         }
      } else {
         return this.spr_u21AE__u2154_/* $VF was: spr↮⅔ */(
            sprgeja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), sprgeja.spr_u3181_(), sprgeja.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), sprgeja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */(), s, -1
         );
      }
   }

   public void insertShapeConnector(int i, ShapeType shapetype, Rectangle2D rectangle2d) throws Exception {
      this.spr_u2446__u2154_/* $VF was: spr⑆⅔ */(i, shapetype, sprgeja.spr_u2595__u232E__uFEFF__u2014_/* $VF was: spr▕⌮﻿— */(rectangle2d));
   }

   public void addFromHtml(String s) throws Exception {
      this.spr_u251D__u3004_/* $VF was: spr┝〄 */(s, null, null);
   }

   public void spr_u21AE__u2153_/* $VF was: spr↮⅓ */(String s, sprgeja sprgeja) throws Exception {
      sprgfja a;
      sprgfja sprgfjax = a = new sprgfja(s, 3);
      byte[] abyte1 = new byte[(int)sprgfjax.spr_u2031__u2013_/* $VF was: spr‱– */()];
      boolean flag = true;
      byte[] ax = abyte1;
      sprgfjax.spr_u2586__u00AC_/* $VF was: spr▆¬ */(ax, 0, ax.length);
      a.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
      sprvkja axx;
      sprfrja axxx = sprfrja.spr_u222C__u2339__uFEFF__u2014_/* $VF was: spr∬⌹﻿— */(axx = new sprvkja(500, 400));
      axxx.spr_u2534__u232E__uFEFF__u2014_/* $VF was: spr┴⌮﻿— */(
         sprcmca.spr_u2156__u201C_/* $VF was: spr⅖“ */(
            "\u0005\t4A'\u0004#\u00128\u000e?A5\u000e4\u0012q\u000f>\u0015q\u0012$\u0011!\u000e#\u0015q\u00058\u0012!\r0\u00188\u000f6A\u00027\u0016A7\b=\u0004\"O"
         ),
         new sprklja("Arial", 16.0F),
         new sprpgja(sprmqja.spr_u2519__u2547_/* $VF was: spr┙╇ */()),
         new sprsuja(10.0F, 180.0F)
      );
      axxx.spr_u2534__u232E__uFEFF__u2014_/* $VF was: spr┴⌮﻿— */(
         sprged.spr_u2156__u201C_/* $VF was: spr⅖“ */("Kj~ghc;skaig\u007fc;rt&T`}oxc;4+7-&tt;gyimc5"),
         new sprklja("Arial", 16.0F),
         new sprpgja(sprmqja.spr_u2519__u2547_/* $VF was: spr┙╇ */()),
         new sprsuja(10.0F, 210.0F)
      );
      axxx.dispose();
      sprrar sprrar = (sprrar)this.spr_u2122_.getPresentation().getImages().spr_u258B__u3004_/* $VF was: spr▋〄 */(axx);
      SlidePicture slidepicture = (SlidePicture)this.spr_u232D__u2154_/* $VF was: spr⌭⅔ */(ShapeType.RECTANGLE, sprrar, sprgeja);
      spryfz axxxx = this.spr_u2122_
         .getPresentation()
         .spr_u2547__u2154_()
         .spr_u2595__uFEFF__u2014_
         .spr_u2013__u2592_/* $VF was: spr–▒ */("image/svg+xml", sprcmca.spr_u2156__u201C_/* $VF was: spr⅖“ */("~\u0011!\u0015~\f4\u00058\u0000~\b<\u00006\u0004"), "svg");
      axxxx.spr_u2026_ = ax;
      slidepicture.getPictureFill().getPicture().spr_u201D_ = axxxx;
   }

   static {
      ShapeType[] ashapetype = new ShapeType[18];
      boolean flag = true;
      ashapetype[0] = ShapeType.LINE;
      ashapetype[1] = ShapeType.LINE_INVERSE;
      ashapetype[2] = ShapeType.CURVED_ARC;
      ashapetype[3] = ShapeType.LEFT_BRACKET;
      ashapetype[4] = ShapeType.RIGHT_BRACKET;
      ashapetype[5] = ShapeType.LEFT_BRACE;
      ashapetype[6] = ShapeType.RIGHT_BRACE;
      ashapetype[7] = ShapeType.BRACKET_PAIR;
      ashapetype[8] = ShapeType.BRACE_PAIR;
      ashapetype[9] = ShapeType.STRAIGHT_CONNECTOR_1;
      ashapetype[10] = ShapeType.BENT_CONNECTOR_2;
      ashapetype[11] = ShapeType.BENT_CONNECTOR_3;
      ashapetype[12] = ShapeType.BENT_CONNECTOR_4;
      ashapetype[13] = ShapeType.BENT_CONNECTOR_5;
      ashapetype[14] = ShapeType.CURVED_CONNECTOR_2;
      ashapetype[15] = ShapeType.CURVED_CONNECTOR_3;
      ashapetype[16] = ShapeType.CURVED_CONNECTOR_4;
      ashapetype[17] = ShapeType.CURVED_CONNECTOR_5;
      spr_u201C_ = ShapeNode.spr_u252E__u253F_/* $VF was: spr┮┿ */(ashapetype);
      String[] astring = new String[10];
      boolean flag1 = true;
      astring[0] = "cxnSp";
      astring[1] = "graphicFrame";
      astring[2] = "pic";
      astring[3] = "sp";
      astring[4] = "grpSp";
      astring[5] = "http://schemas.openxmlformats.org/drawingml/2006/table";
      astring[6] = "http://schemas.openxmlformats.org/presentationml/2006/ole";
      astring[7] = "http://schemas.openxmlformats.org/drawingml/2006/chart";
      astring[8] = "http://schemas.openxmlformats.org/drawingml/2006/diagram";
      astring[9] = "http://schemas.microsoft.com/office/drawing/2014/chartex";
      spr_u203B_ = new sprusca(astring);
   }

   public static float[] spr_uFE34__u2153_/* $VF was: spr︴⅓ */(GroupShape groupshape) {
      float a = groupshape.getLeft();
      float f1 = groupshape.getTop();
      float f2 = a + groupshape.getWidth();
      float f3 = f1 + groupshape.getHeight();
      float[] afloat5 = new float[4];
      boolean flag3 = true;
      afloat5[0] = a;
      afloat5[1] = f1;
      afloat5[2] = f2;
      afloat5[3] = f3;
      float[] ax = afloat5;
      Iterator iterator = groupshape.getShapes().iterator();

      while (iterator.hasNext()) {
         Shape axx;
         if ((axx = (Shape)iterator.next()) instanceof GroupShape) {
            GroupShape axxx;
            float[] afloat1 = spr_uFE34__u2153_/* $VF was: spr︴⅓ */(axxx = (GroupShape)axx);
            ax = spr_u2042__u2153_/* $VF was: spr⁂⅓ */(ax, afloat1);
         } else {
            float[] afloat4 = new float[4];
            boolean flag2 = true;
            float[] afloat2 = afloat4;
            afloat2[0] = axx.getLeft();
            afloat2[1] = axx.getTop();
            afloat2[2] = axx.getWidth() + afloat2[0];
            afloat4[3] = axx.getHeight() + afloat2[1];
            if (axx.getRotation() != 0.0F) {
               sprgeja sprgeja = new sprgeja(axx.getLeft(), axx.getTop(), axx.getWidth(), axx.getHeight());
               sprsuja sprsuja = new sprsuja(
                  sprgeja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + sprgeja.spr_u222B__u00AC_/* $VF was: spr∫¬ */() / 2.0F,
                  sprgeja.spr_u3181_() + sprgeja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() / 2.0F
               );
               sprsuja sprsujax = new sprsuja(sprgeja.spr_u2580__u2509_/* $VF was: spr▀┉ */(), sprgeja.spr_u250E__u250A_/* $VF was: spr┎┊ */());
               sprsuja sprsujaxx = new sprsuja(sprgeja.spr_u2109__u2513_/* $VF was: spr℉┓ */(), sprgeja.spr_u250E__u250A_/* $VF was: spr┎┊ */());
               sprsuja sprsujaxxx = new sprsuja(sprgeja.spr_u2580__u2509_/* $VF was: spr▀┉ */(), sprgeja.spr_u2518__u250A_/* $VF was: spr┘┊ */());
               sprsuja sprsujaxxxx = new sprsuja(sprgeja.spr_u2109__u2513_/* $VF was: spr℉┓ */(), sprgeja.spr_u2518__u250A_/* $VF was: spr┘┊ */());
               sprsujax = spr_u224C__u2154_/* $VF was: spr≌⅔ */(sprsuja, sprsujax, axx.getRotation());
               sprsujaxx = spr_u224C__u2154_/* $VF was: spr≌⅔ */(sprsuja, sprsujaxx, axx.getRotation());
               sprsujaxxx = spr_u224C__u2154_/* $VF was: spr≌⅔ */(sprsuja, sprsujaxxx, axx.getRotation());
               sprsujaxxxx = spr_u224C__u2154_/* $VF was: spr≌⅔ */(sprsuja, sprsujaxxxx, axx.getRotation());
               float[] afloat8 = new float[4];
               boolean flag5 = true;
               afloat8[0] = sprsujax.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */();
               afloat8[1] = sprsujaxx.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */();
               afloat8[2] = sprsujaxxx.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */();
               afloat8[3] = sprsujaxxxx.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */();
               afloat2[0] = spr_u2503__u2153_/* $VF was: spr┃⅓ */(afloat8)[0];
               float[] afloat7 = new float[4];
               boolean flag4 = true;
               afloat7[0] = sprsujax.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */();
               afloat7[1] = sprsujaxx.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */();
               afloat7[2] = sprsujaxxx.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */();
               afloat7[3] = sprsujaxxxx.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */();
               afloat2[2] = spr_u2503__u2153_/* $VF was: spr┃⅓ */(afloat7)[1];
               float[] afloat6 = new float[4];
               boolean flag1 = true;
               afloat6[0] = sprsujax.spr_u3181_();
               afloat6[1] = sprsujaxx.spr_u3181_();
               afloat6[2] = sprsujaxxx.spr_u3181_();
               afloat6[3] = sprsujaxxxx.spr_u3181_();
               afloat2[1] = spr_u2503__u2153_/* $VF was: spr┃⅓ */(afloat6)[0];
               float[] afloat3 = new float[4];
               boolean flag = true;
               afloat3[0] = sprsujax.spr_u3181_();
               afloat3[1] = sprsujaxx.spr_u3181_();
               afloat3[2] = sprsujaxxx.spr_u3181_();
               afloat3[3] = sprsujaxxxx.spr_u3181_();
               afloat2[3] = spr_u2503__u2153_/* $VF was: spr┃⅓ */(afloat3)[1];
            }

            ax = spr_u2042__u2153_/* $VF was: spr⁂⅓ */(ax, afloat2);
         }
      }

      return ax;
   }

   public IChart spr_u2578__u2153_/* $VF was: spr╸⅓ */(IChart ichart, sprgeja sprgeja, int i) throws Exception {
      sprebca sprebca = this.spr_u252E__u2153_/* $VF was: spr┮⅓ */(
         ichart.getType(),
         sprgeja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(),
         sprgeja.spr_u3181_(),
         sprgeja.spr_u222B__u00AC_/* $VF was: spr∫¬ */(),
         sprgeja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */(),
         i,
         false
      );
      spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(ichart, sprebca.class).spr_u232C__u2540_/* $VF was: spr⌬╀ */(null);
      String s = ((sprkyq)sprebca.spr_uFEFF__u2014_).spr_u00AE_.spr_u2018_;
      spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(ichart, sprebca.class).spr_uFEFF__u2014_.spr_u254B__u253A_/* $VF was: spr╋┺ */();
      spriez spriez = new sprihja(spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(ichart, sprebca.class).spr_uFEFF__u2014_.spr_u2449__u253B_/* $VF was: spr⑉┻ */());
      sprniga a = new sprniga(spriez);
      sprebca.spr_uFEFF__u2014_.spr_u3181__u253A_/* $VF was: sprㆁ┺ */(a);
      sprebca.spr_uFEFF__u2014_.spr_u2515__u253B_/* $VF was: spr┕┻ */();
      sprebca.spr_uFEFF__u2014_.spr_u2328__u253B_/* $VF was: spr⌨┻ */(new sprpcz());

      Iterator ax;
      for (Iterator iterator1 = ax = ((sprkyq)spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(ichart, sprebca.class).spr_uFEFF__u2014_).spr_u2022_.iterator(); iterator1.hasNext(); iterator1 = ax) {
         spredz axx;
         String s1 = (axx = (spredz)((sprnyja)ax.next()).getValue()).spr_u2504__u21C7_/* $VF was: spr┄⇇ */();
         if (sprebca.getPresentation().spr_u2547__u2154_/* $VF was: spr╇⅔ */().spr_u2595__uFEFF__u2014_.spr_u2509_.containsKey(s1)) {
            spryfz spryfz = null;
            if (s1.contains("color") || s1.contains("style")) {
               spryfz spryfzx = sprebca.getPresentation().spr_u2547__u2154_/* $VF was: spr╇⅔ */().spr_u2595__uFEFF__u2014_.spr_u2509_.get(s1);
               (spryfz = new spryfz(spryfzx.spr_u2031_)).spr_u201C_ = spryfzx.spr_u201C_;
            }

            int k = s1.lastIndexOf(".");
            long j = sprgtja.spr_u250E__u2523_/* $VF was: spr┎┣ */().spr_u2522__u21C7__uFEFF__u2014_/* $VF was: spr┢⇇﻿— */() / 10000L;
            if ((s1 = new StringBuilder().insert(0, s1.substring(0, k)).append(j).append(s1.substring(k)).toString()).contains("color") || s1.contains("style")
               )
             {
               spryfz.spr_u2018_ = s1;
               sprebca.getPresentation().spr_u2547__u2154_/* $VF was: spr╇⅔ */().spr_u2595__uFEFF__u2014_.spr_u2509_.put(s1, spryfz);
            }
         }

         if (!sprebca.getPresentation().spr_u2547__u2154_/* $VF was: spr╇⅔ */().spr_u2595__uFEFF__u2014_.spr_u2509_.containsKey(s1) || !s1.contains("color") && !s1.contains("style")) {
            sprebca.getPresentation()
               .spr_u2547__u2154_/* $VF was: spr╇⅔ */()
               .spr_u2595__uFEFF__u2014_
               .spr_u2509_
               .put(s1, ((sprebca)ichart).getPresentation().spr_u2547__u2154_/* $VF was: spr╇⅔ */().spr_u2595__uFEFF__u2014_.spr_u2509_.get(axx.spr_u2504__u21C7_/* $VF was: spr┄⇇ */()));
         }

         sprebca.spr_uFEFF__u2014_.spr_u322F__u20E0__u253B_/* $VF was: spr㈯⃠┻ */().spr_u2533__u2444_/* $VF was: spr┳⑄ */(axx.spr_u2583_/* $VF was: spr▃ */(), s1);
      }

      String s2 = sprqkz.spr_u2547__u2591_/* $VF was: spr╇░ */(s);
      if (sprebca.getPresentation().spr_u2547__u2154_/* $VF was: spr╇⅔ */().spr_u2595__uFEFF__u2014_.spr_u2509_.get(s2) != null) {
         spryfz axx = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(sprebca.getPresentation().spr_u2547__u2154_/* $VF was: spr╇⅔ */().spr_u2595__uFEFF__u2014_.spr_u2509_.get(s2), spryfz.class);
         axx.spr_u2020_ = sprebca.spr_uFEFF__u2014_.spr_u322F__u20E0__u253B_/* $VF was: spr㈯⃠┻ */();
         axx.spr_u201C_ = "application/vnd.openxmlformats-package.relationships+xml";
      }

      sprebca.spr_u2504__u233E_/* $VF was: spr┄⌾ */(false);
      sprebca.spr_u2042_ = false;
      sprebca.spr_u21A1__u3020_/* $VF was: spr↡〠 */(false);
      sprebca.spr_u2013_ = new ChartData(sprebca.spr_u2532__u3028_/* $VF was: spr┲〨 */());
      return sprebca;
   }

   public void addFromSVGAsShapes(String s) {
      sprgfja a;
      sprgfja sprgfjax = a = new sprgfja(s, 3);
      byte[] abyte1 = new byte[(int)sprgfjax.spr_u2031__u2013_/* $VF was: spr‱– */()];
      boolean flag = true;
      byte[] ax = abyte1;
      sprgfjax.spr_u2586__u00AC_/* $VF was: spr▆¬ */(ax, 0, ax.length);
      a.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
      new sprbjr().spr_u2591__u00A9_/* $VF was: spr░© */(ax, ((Shape)this.getParent()).getParent().getPresentation(), (ISlide)((Shape)this.getParent()).getParent());
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static void spr_u232B__u2154_/* $VF was: spr⌫⅔ */(float[] afloat, Shape shape) {
      Shape shapenode1;
      label769: {
         ShapeNode a;
         if (shape instanceof ShapeNode && (a = (ShapeNode)shape).spr_u257C__u2026_/* $VF was: spr╼… */() != null && a.spr_u257C__u2026_/* $VF was: spr╼… */().spr_u00A7_.length > 0) {
            float[] afloat25 = new float[2];
            boolean flag = true;
            float[] afloat16 = new float[2];
            flag = true;
            ShapeAdjust[] ax;
            int i = (ax = a.spr_u257C__u2026_/* $VF was: spr╼… */().spr_u00A7_).length / 2;
            int j = ax.length / 2;
            float axx = shape.getWidth();
            float f1 = shape.getHeight();
            GraphicFrame graphicframe = new GraphicFrame(
               0.0F, 0.0F, shape.getWidth(), shape.getHeight(), shape.getFrame().isFlipX(), shape.getFrame().isFlipY(), shape.getRotation()
            );
            sprsuja axxx = new sprsuja(shape.getFrame().getCenterX(), shape.getFrame().getCenterY());
            double axxxx = Math.sin(shape.getRotation() * Math.PI / 180.0);
            double d1 = Math.cos(shape.getRotation() * Math.PI / 180.0);
            float[] afloat20 = afloat;
            switch (sprkoba.spr_u2026_[a.getShapeType().ordinal()]) {
               case 1:
               case 2:
               case 3:
               case 4:

                  if (ax.length % 2 == 1) {
                     i = ax.length / 2 + 1;
                     j = ax.length / 2;
                  }

                  float[] afloat23 = new float[i + 2];
                  flag = true;
                  float[] afloat13 = afloat23;
                  float[] afloat24 = new float[j + 2];
                  flag = true;
                  float[] afloat15 = afloat24;
                  int l1 = 0;
                  afloat13[i] = -50000.0F;
                  afloat13[i + 1] = 50000.0F;
                  afloat15[j] = -50000.0F;
                  afloat15[j + 1] = 50000.0F;

                  for (int i1 = 0; l1 < ax.length; l1 = ++i1) {
                     if (i1 % 2 == 0) {
                        afloat13[i1 / 2] = (float)ax[i1].spr_u2506__u2544_/* $VF was: spr┆╄ */();
                     } else {
                        afloat15[i1 / 2] = (float)ax[i1].spr_u2506__u2544_/* $VF was: spr┆╄ */();
                     }
                  }

                  float[] afloat8 = spr_u2503__u2153_/* $VF was: spr┃⅓ */(afloat13);
                  float[] afloat11 = spr_u2503__u2153_/* $VF was: spr┃⅓ */(afloat15);
                  if (a.getShapeType() == ShapeType.CALLOUT_CLOUD) {
                     float f2 = (axx > f1 ? axx : f1) * 0.04F;
                     afloat[0] -= f2;
                     afloat[1] -= f2;
                     afloat[2] += f2;
                     afloat[3] += f2;
                  }

                  if (a.getFrame().isFlipX()) {
                     afloat[0] -= (afloat8[1] - 50000.0F) / 100000.0F * axx;
                     shapenode1 = a;
                     afloat[2] -= (afloat8[0] + 50000.0F) / 100000.0F * axx;
                  } else {
                     afloat[0] += (afloat8[0] + 50000.0F) / 100000.0F * axx;
                     shapenode1 = a;
                     afloat[2] += (afloat8[1] - 50000.0F) / 100000.0F * axx;
                  }

                  if (shapenode1.getFrame().isFlipY()) {
                     afloat[1] -= (afloat11[1] - 50000.0F) / 100000.0F * f1;
                     shapenode1 = shape;
                     afloat[3] -= (afloat11[0] + 50000.0F) / 100000.0F * f1;
                  } else {
                     afloat[1] += (afloat11[0] + 50000.0F) / 100000.0F * f1;
                     shapenode1 = shape;
                     afloat[3] += (afloat11[1] - 50000.0F) / 100000.0F * f1;
                  }
                  break label769;
               case 5:
               case 6:
               case 7:
               case 8:
               case 9:
               case 10:
               case 11:
               case 12:
               case 13:
               case 14:
               case 15:
               case 16:
                  if (ax.length % 2 == 1) {
                     j = ax.length / 2 + 1;
                     i = ax.length / 2;
                  }

                  float[] afloat21 = new float[i + 2];
                  flag = true;
                  float[] afloat12 = afloat21;
                  float[] afloat22 = new float[j + 2];
                  flag = true;
                  float[] afloat14 = afloat22;
                  int k1 = 0;
                  afloat12[i] = 0.0F;
                  afloat12[i + 1] = 100000.0F;
                  afloat14[j] = 0.0F;
                  afloat14[j + 1] = 100000.0F;

                  for (int l = 0; k1 < ax.length; k1 = ++l) {
                     if (l % 2 == 1) {
                        afloat12[l / 2] = (float)ax[l].spr_u2506__u2544_/* $VF was: spr┆╄ */();
                     } else {
                        afloat14[l / 2] = (float)ax[l].spr_u2506__u2544_/* $VF was: spr┆╄ */();
                     }
                  }

                  float[] afloat7 = spr_u2503__u2153_/* $VF was: spr┃⅓ */(afloat12);
                  float[] afloat10 = spr_u2503__u2153_/* $VF was: spr┃⅓ */(afloat14);
                  if (a.getFrame().isFlipX()) {
                     afloat[0] -= (afloat7[1] - 100000.0F) / 100000.0F * axx;
                     shapenode1 = a;
                     afloat[2] -= afloat7[0] / 100000.0F * axx;
                  } else {
                     afloat[0] += afloat7[0] / 100000.0F * axx;
                     shapenode1 = a;
                     afloat[2] += (afloat7[1] - 100000.0F) / 100000.0F * axx;
                  }

                  if (shapenode1.getFrame().isFlipY()) {
                     afloat[1] -= (afloat10[1] - 100000.0F) / 100000.0F * f1;
                     shapenode1 = shape;
                     afloat[3] -= afloat10[0] / 100000.0F * f1;
                  } else {
                     afloat[1] += afloat10[0] / 100000.0F * f1;
                     shapenode1 = shape;
                     afloat[3] += (afloat10[1] - 100000.0F) / 100000.0F * f1;
                  }
                  break label769;
               case 17:
                  label384: {
                     float[] afloat19 = new float[3];
                     flag = true;
                     float[] axxxxx = afloat19;
                     axxxxx[0] = 0.0F;
                     axxxxx[1] = 100000.0F;
                     axxxxx[2] = (float)ax[0].spr_u2506__u2544_/* $VF was: spr┆╄ */();
                     if (a.getWidth() >= a.getHeight()) {
                        float[] afloat6 = spr_u2503__u2153_/* $VF was: spr┃⅓ */(axxxxx);
                        if (shape.getRotation() % 360.0F == 0.0F) {
                           afloat20 = afloat;
                           afloat[0] += afloat6[0] / 100000.0F * axx;
                           afloat[2] += (afloat6[1] - 100000.0F) / 100000.0F * axx;
                           break label384;
                        }

                        if (shape.getRotation() % 360.0F == 180.0F) {
                           afloat20 = afloat;
                           afloat[0] -= (afloat6[1] - 100000.0F) / 100000.0F * axx;
                           afloat[2] -= afloat6[0] / 100000.0F * axx;
                           break label384;
                        }

                        if (d1 >= 0.0) {
                           if (afloat6[1] > 100000.0F) {
                              afloat[2] = (float)(afloat[2] + (afloat6[1] - 100000.0F) / 100000.0F * axx * Math.abs(axxxx));
                              afloat[3] = (float)(afloat[3] + (afloat6[1] - 100000.0F) / 100000.0F * axx * Math.abs(d1));
                           }

                           if (afloat6[0] < 0.0F) {
                              afloat20 = afloat;
                              afloat[0] = (float)(afloat[0] + afloat6[0] / 100000.0F * axx * Math.abs(axxxx));
                              afloat[1] = (float)(afloat[1] + afloat6[0] / 100000.0F * axx * Math.abs(d1));
                              break label384;
                           }
                        } else {
                           if (afloat6[1] > 100000.0F) {
                              afloat[0] = (float)(afloat[0] - (afloat6[1] - 100000.0F) / 100000.0F * axx * Math.abs(d1));
                           }

                           if (afloat6[0] < 0.0F) {
                              afloat20 = afloat;
                              afloat[1] = (float)(afloat[1] + afloat6[0] / 100000.0F * axx * Math.abs(d1));
                              break label384;
                           }
                        }
                     } else {
                        float[] afloat9 = spr_u2503__u2153_/* $VF was: spr┃⅓ */(axxxxx);
                        if (shape.getRotation() % 360.0F == 0.0F) {
                           afloat20 = afloat;
                           afloat[1] += afloat9[0] / 100000.0F * f1;
                           afloat[3] += (afloat9[1] - 100000.0F) / 100000.0F * f1;
                           break label384;
                        }

                        if (shape.getRotation() % 360.0F == 180.0F) {
                           afloat20 = afloat;
                           afloat[1] -= (afloat9[1] - 100000.0F) / 100000.0F * f1;
                           afloat[3] -= afloat9[0] / 100000.0F * f1;
                           break label384;
                        }

                        if (d1 >= 0.0) {
                           if (afloat9[1] > 100000.0F) {
                              afloat[3] = (float)(afloat[3] + (afloat9[1] - 100000.0F) / 100000.0F * f1 * Math.abs(axxxx));
                              afloat[2] = (float)(afloat[2] + (afloat9[1] - 100000.0F) / 100000.0F * f1 * Math.abs(d1));
                           }

                           if (afloat9[0] < 0.0F) {
                              afloat20 = afloat;
                              afloat[1] = (float)(afloat[1] + afloat9[0] / 100000.0F * f1 * Math.abs(axxxx));
                              afloat[0] = (float)(afloat[0] + afloat9[0] / 100000.0F * f1 * Math.abs(d1));
                              break label384;
                           }
                        } else {
                           if (afloat9[1] > 100000.0F) {
                              afloat[1] = (float)(afloat[1] - (afloat9[1] - 100000.0F) / 100000.0F * f1 * Math.abs(d1));
                           }

                           if (afloat9[0] < 0.0F) {
                              afloat[0] = (float)(afloat[0] + afloat9[0] / 100000.0F * f1 * Math.abs(d1));
                           }
                        }
                     }

                     afloat20 = afloat;
                  }

                  spr_u2120__u3028_/* $VF was: spr℠〨 */(afloat20, shape, axxx);
                  shapenode1 = shape;
                  break label769;
               case 18:
                  if (ax.length % 2 == 1) {
                     j = ax.length / 2 + 1;
                     i = ax.length / 2;
                  }

                  float[] afloat17 = new float[i + 2];
                  flag = true;
                  float[] axxxxx = afloat17;
                  float[] afloat18 = new float[j + 2];
                  flag = true;
                  float[] axxxxxx = afloat18;
                  int j1 = 0;
                  axxxxx[i] = 0.0F;
                  axxxxx[i + 1] = 100000.0F;
                  axxxxxx[j] = 0.0F;
                  axxxxxx[j + 1] = 100000.0F;
                  int axxxxxxx = 0;

                  for (; j1 < ax.length; j1 = ++axxxxxxx) {
                     if (axxxxxxx % 2 == 0) {
                        axxxxx[axxxxxxx / 2] = (float)ax[axxxxxxx].spr_u2506__u2544_/* $VF was: spr┆╄ */();
                     } else {
                        axxxxxx[axxxxxxx / 2] = (float)ax[axxxxxxx].spr_u2506__u2544_/* $VF was: spr┆╄ */();
                     }
                  }

                  float[] axxxxxxxx = spr_u2503__u2153_/* $VF was: spr┃⅓ */(axxxxx);
                  float[] axxxxxxxxx = spr_u2503__u2153_/* $VF was: spr┃⅓ */(axxxxxx);
                  if (shape.getRotation() % 360.0F == 0.0F && !graphicframe.isFlipX() && !graphicframe.isFlipY()) {
                     d1 = 0.0;
                  }

                  if (shape.getRotation() >= 90.0F && shape.getRotation() < 180.0F) {
                     if (axxxxxxxx[1] > 100000.0F) {
                        if (!graphicframe.isFlipX() && !graphicframe.isFlipY() || !graphicframe.isFlipX() && graphicframe.isFlipY()) {
                           afloat[0] = (float)(afloat[0] - (axxxxxxxx[1] - 100000.0F) / 100000.0F * axx * Math.abs(d1));
                           afloat[3] = (float)(afloat[3] + (axxxxxxxx[1] - 100000.0F) / 100000.0F * axx * Math.abs(axxxx));
                        }

                        if (graphicframe.isFlipX() && !graphicframe.isFlipY() || graphicframe.isFlipX() && graphicframe.isFlipY()) {
                           afloat[1] = (float)(afloat[1] - (axxxxxxxx[1] - 100000.0F) / 100000.0F * axx * Math.abs(axxxx));
                           afloat[2] = (float)(afloat[2] + (axxxxxxxx[1] - 100000.0F) / 100000.0F * axx * Math.abs(d1));
                        }
                     }

                     if (axxxxxxxx[0] < 0.0F) {
                        if (!graphicframe.isFlipX() && !graphicframe.isFlipY() || !graphicframe.isFlipX() && graphicframe.isFlipY()) {
                           afloat[1] = (float)(afloat[1] + axxxxxxxx[0] / 100000.0F * axx * Math.abs(axxxx));
                           afloat[2] = (float)(afloat[2] - axxxxxxxx[0] / 100000.0F * axx * Math.abs(d1));
                        }

                        if (graphicframe.isFlipX() && !graphicframe.isFlipY() || graphicframe.isFlipX() && graphicframe.isFlipY()) {
                           afloat[0] = (float)(afloat[0] + axxxxxxxx[0] / 100000.0F * axx * Math.abs(d1));
                           afloat[3] = (float)(afloat[3] - axxxxxxxx[0] / 100000.0F * axx * Math.abs(axxxx));
                        }
                     }

                     if (axxxxxxxxx[1] > 100000.0F) {
                        if (!graphicframe.isFlipX() && !graphicframe.isFlipY() || graphicframe.isFlipX() && !graphicframe.isFlipY()) {
                           afloat[0] = (float)(afloat[0] - (axxxxxxxxx[1] - 100000.0F) / 100000.0F * f1 * Math.abs(axxxx));
                           afloat[1] = (float)(afloat[1] - (axxxxxxxxx[1] - 100000.0F) / 100000.0F * f1 * Math.abs(d1));
                        }

                        if (!graphicframe.isFlipX() && graphicframe.isFlipY() || graphicframe.isFlipX() && graphicframe.isFlipY()) {
                           afloat[2] = (float)(afloat[2] + (axxxxxxxxx[1] - 100000.0F) / 100000.0F * f1 * Math.abs(axxxx));
                           afloat[3] = (float)(afloat[3] + (axxxxxxxxx[1] - 100000.0F) / 100000.0F * f1 * Math.abs(d1));
                        }
                     }

                     if (axxxxxxxxx[0] < 0.0F) {
                        if (!graphicframe.isFlipX() && !graphicframe.isFlipY() || graphicframe.isFlipX() && !graphicframe.isFlipY()) {
                           afloat[2] = (float)(afloat[2] - axxxxxxxxx[0] / 100000.0F * f1 * Math.abs(axxxx));
                           afloat[3] = (float)(afloat[3] - axxxxxxxxx[0] / 100000.0F * f1 * Math.abs(d1));
                        }

                        if (!graphicframe.isFlipX() && graphicframe.isFlipY() || graphicframe.isFlipX() && graphicframe.isFlipY()) {
                           afloat[0] = (float)(afloat[0] + axxxxxxxxx[0] / 100000.0F * f1 * Math.abs(axxxx));
                           afloat[1] = (float)(afloat[1] + axxxxxxxxx[0] / 100000.0F * f1 * Math.abs(d1));
                           shapenode1 = shape;
                           break label769;
                        }
                     }
                  } else if (shape.getRotation() >= 270.0F && shape.getRotation() < 360.0F) {
                     if (axxxxxxxx[1] > 100000.0F) {
                        if (!graphicframe.isFlipX() && !graphicframe.isFlipY()) {
                           afloat[2] = (float)(afloat[2] + (axxxxxxxx[1] - 100000.0F) / 100000.0F * axx * Math.abs(d1));
                           afloat[3] = (float)(afloat[3] + (axxxxxxxx[1] - 100000.0F) / 100000.0F * axx * Math.abs(axxxx));
                        }

                        if (graphicframe.isFlipX() && !graphicframe.isFlipY()) {
                           afloat[0] = (float)(afloat[0] - (axxxxxxxx[1] - 100000.0F) / 100000.0F * axx * Math.abs(d1));
                           afloat[1] = (float)(afloat[1] - (axxxxxxxx[1] - 100000.0F) / 100000.0F * axx * Math.abs(axxxx));
                        }

                        if (!graphicframe.isFlipX() && graphicframe.isFlipY()) {
                           afloat[1] = (float)(afloat[1] - (axxxxxxxx[1] - 100000.0F) / 100000.0F * axx * Math.abs(axxxx));
                           afloat[2] = (float)(afloat[2] + (axxxxxxxx[1] - 100000.0F) / 100000.0F * axx * Math.abs(d1));
                        }

                        if (graphicframe.isFlipX() && graphicframe.isFlipY()) {
                           afloat[0] = (float)(afloat[0] - (axxxxxxxx[1] - 100000.0F) / 100000.0F * axx * Math.abs(d1));
                           afloat[3] = (float)(afloat[3] + (axxxxxxxx[1] - 100000.0F) / 100000.0F * axx * Math.abs(axxxx));
                        }
                     }

                     if (axxxxxxxx[0] < 0.0F) {
                        if (!graphicframe.isFlipX() && !graphicframe.isFlipY()) {
                           afloat[0] = (float)(afloat[0] + axxxxxxxx[0] / 100000.0F * axx * Math.abs(d1));
                           afloat[1] = (float)(afloat[1] + axxxxxxxx[0] / 100000.0F * axx * Math.abs(axxxx));
                        }

                        if (graphicframe.isFlipX() && !graphicframe.isFlipY()) {
                           afloat[2] = (float)(afloat[2] - axxxxxxxx[0] / 100000.0F * axx * Math.abs(d1));
                           afloat[3] = (float)(afloat[3] - axxxxxxxx[0] / 100000.0F * axx * Math.abs(axxxx));
                        }

                        if (!graphicframe.isFlipX() && graphicframe.isFlipY()) {
                           afloat[0] = (float)(afloat[0] + axxxxxxxx[0] / 100000.0F * axx * Math.abs(d1));
                           afloat[3] = (float)(afloat[3] - axxxxxxxx[0] / 100000.0F * axx * Math.abs(axxxx));
                        }

                        if (graphicframe.isFlipX() && graphicframe.isFlipY()) {
                           afloat[1] = (float)(afloat[1] + axxxxxxxx[0] / 100000.0F * axx * Math.abs(axxxx));
                           afloat[2] = (float)(afloat[2] - axxxxxxxx[0] / 100000.0F * axx * Math.abs(d1));
                        }
                     }

                     if (axxxxxxxxx[1] > 100000.0F) {
                        if (!graphicframe.isFlipX() && !graphicframe.isFlipY() || graphicframe.isFlipX() && !graphicframe.isFlipY()) {
                           afloat[2] = (float)(afloat[2] + (axxxxxxxxx[1] - 100000.0F) / 100000.0F * f1 * Math.abs(axxxx));
                           afloat[3] = (float)(afloat[3] + (axxxxxxxxx[1] - 100000.0F) / 100000.0F * f1 * Math.abs(d1));
                        }

                        if (!graphicframe.isFlipX() && graphicframe.isFlipY() || graphicframe.isFlipX() && graphicframe.isFlipY()) {
                           afloat[0] = (float)(afloat[0] - (axxxxxxxxx[1] - 100000.0F) / 100000.0F * f1 * Math.abs(axxxx));
                           afloat[1] = (float)(afloat[1] - (axxxxxxxxx[1] - 100000.0F) / 100000.0F * f1 * Math.abs(d1));
                        }
                     }

                     if (axxxxxxxxx[0] < 0.0F) {
                        if (!graphicframe.isFlipX() && !graphicframe.isFlipY() || graphicframe.isFlipX() && !graphicframe.isFlipY()) {
                           afloat[0] = (float)(afloat[0] + axxxxxxxxx[0] / 100000.0F * f1 * Math.abs(axxxx));
                           afloat[1] = (float)(afloat[1] + axxxxxxxxx[0] / 100000.0F * f1 * Math.abs(d1));
                        }

                        if (!graphicframe.isFlipX() && graphicframe.isFlipY() || graphicframe.isFlipX() && graphicframe.isFlipY()) {
                           afloat[2] = (float)(afloat[2] - axxxxxxxxx[0] / 100000.0F * f1 * Math.abs(axxxx));
                           afloat[3] = (float)(afloat[3] - axxxxxxxxx[0] / 100000.0F * f1 * Math.abs(d1));
                           shapenode1 = shape;
                           break label769;
                        }
                     }
                  } else if (shape.getRotation() >= 0.0F && shape.getRotation() < 90.0F) {
                     if (axxxxxxxx[1] > 100000.0F) {
                        if (!graphicframe.isFlipX() && !graphicframe.isFlipY() || !graphicframe.isFlipX() && graphicframe.isFlipY()) {
                           afloat[2] = (float)(afloat[2] + (axxxxxxxx[1] - 100000.0F) / 100000.0F * axx * Math.abs(d1));
                           afloat[3] = (float)(afloat[3] + (axxxxxxxx[1] - 100000.0F) / 100000.0F * axx * Math.abs(axxxx));
                        }

                        if (graphicframe.isFlipX() && !graphicframe.isFlipY() || graphicframe.isFlipX() && graphicframe.isFlipY()) {
                           afloat[0] = (float)(afloat[0] - (axxxxxxxx[1] - 100000.0F) / 100000.0F * axx * Math.abs(d1));
                           afloat[1] = (float)(afloat[1] - (axxxxxxxx[1] - 100000.0F) / 100000.0F * axx * Math.abs(axxxx));
                        }
                     }

                     if (axxxxxxxx[0] < 0.0F) {
                        if (!graphicframe.isFlipX() && !graphicframe.isFlipY() || !graphicframe.isFlipX() && graphicframe.isFlipY()) {
                           afloat[0] = (float)(afloat[0] + axxxxxxxx[0] / 100000.0F * axx * Math.abs(d1));
                           afloat[1] = (float)(afloat[1] + axxxxxxxx[0] / 100000.0F * axx * Math.abs(axxxx));
                        }

                        if (graphicframe.isFlipX() && !graphicframe.isFlipY() || graphicframe.isFlipX() && graphicframe.isFlipY()) {
                           afloat[2] = (float)(afloat[2] - axxxxxxxx[0] / 100000.0F * axx * Math.abs(d1));
                           afloat[3] = (float)(afloat[3] - axxxxxxxx[0] / 100000.0F * axx * Math.abs(axxxx));
                        }
                     }

                     if (axxxxxxxxx[1] > 100000.0F) {
                        if (!graphicframe.isFlipX() && !graphicframe.isFlipY() || graphicframe.isFlipX() && !graphicframe.isFlipY()) {
                           afloat[0] = (float)(afloat[0] - (axxxxxxxxx[1] - 100000.0F) / 100000.0F * f1 * Math.abs(axxxx));
                           afloat[3] = (float)(afloat[3] + (axxxxxxxxx[1] - 100000.0F) / 100000.0F * f1 * Math.abs(d1));
                        }

                        if (!graphicframe.isFlipX() && graphicframe.isFlipY() || graphicframe.isFlipX() && graphicframe.isFlipY()) {
                           afloat[1] = (float)(afloat[1] - (axxxxxxxxx[1] - 100000.0F) / 100000.0F * f1 * Math.abs(d1));
                           afloat[2] = (float)(afloat[2] + (axxxxxxxxx[1] - 100000.0F) / 100000.0F * f1 * Math.abs(axxxx));
                        }
                     }

                     if (axxxxxxxxx[0] < 0.0F) {
                        if (!graphicframe.isFlipX() && !graphicframe.isFlipY() || graphicframe.isFlipX() && !graphicframe.isFlipY()) {
                           afloat[1] = (float)(afloat[1] + axxxxxxxxx[0] / 100000.0F * f1 * Math.abs(d1));
                           afloat[2] = (float)(afloat[2] - axxxxxxxxx[0] / 100000.0F * f1 * Math.abs(axxxx));
                        }

                        if (!graphicframe.isFlipX() && graphicframe.isFlipY() || graphicframe.isFlipX() && graphicframe.isFlipY()) {
                           afloat[0] = (float)(afloat[0] + axxxxxxxxx[0] / 100000.0F * f1 * Math.abs(axxxx));
                           afloat[3] = (float)(afloat[3] - axxxxxxxxx[0] / 100000.0F * f1 * Math.abs(d1));
                           shapenode1 = shape;
                           break label769;
                        }
                     }
                  } else if (shape.getRotation() >= 180.0F && shape.getRotation() < 270.0F) {
                     if (axxxxxxxx[1] > 100000.0F) {
                        if (!graphicframe.isFlipX() && !graphicframe.isFlipY() || !graphicframe.isFlipX() && graphicframe.isFlipY()) {
                           afloat[0] = (float)(afloat[0] - (axxxxxxxx[1] - 100000.0F) / 100000.0F * axx * Math.abs(d1));
                           afloat[1] = (float)(afloat[1] - (axxxxxxxx[1] - 100000.0F) / 100000.0F * axx * Math.abs(axxxx));
                        }

                        if (graphicframe.isFlipX() && !graphicframe.isFlipY() || graphicframe.isFlipX() && graphicframe.isFlipY()) {
                           afloat[2] = (float)(afloat[2] + (axxxxxxxx[1] - 100000.0F) / 100000.0F * axx * Math.abs(d1));
                           afloat[3] = (float)(afloat[3] + (axxxxxxxx[1] - 100000.0F) / 100000.0F * axx * Math.abs(axxxx));
                        }
                     }

                     if (axxxxxxxx[0] < 0.0F) {
                        if (!graphicframe.isFlipX() && !graphicframe.isFlipY() || !graphicframe.isFlipX() && graphicframe.isFlipY()) {
                           afloat[2] = (float)(afloat[2] - axxxxxxxx[0] / 100000.0F * axx * Math.abs(d1));
                           afloat[3] = (float)(afloat[3] - axxxxxxxx[0] / 100000.0F * axx * Math.abs(axxxx));
                        }

                        if (graphicframe.isFlipX() && !graphicframe.isFlipY() || graphicframe.isFlipX() && graphicframe.isFlipY()) {
                           afloat[0] = (float)(afloat[0] + axxxxxxxx[0] / 100000.0F * axx * Math.abs(d1));
                           afloat[1] = (float)(afloat[1] + axxxxxxxx[0] / 100000.0F * axx * Math.abs(axxxx));
                        }
                     }

                     if (axxxxxxxxx[1] > 100000.0F) {
                        if (!graphicframe.isFlipX() && !graphicframe.isFlipY() || graphicframe.isFlipX() && !graphicframe.isFlipY()) {
                           afloat[2] = (float)(afloat[2] + (axxxxxxxxx[1] - 100000.0F) / 100000.0F * f1 * Math.abs(axxxx));
                           afloat[1] = (float)(afloat[1] - (axxxxxxxxx[1] - 100000.0F) / 100000.0F * f1 * Math.abs(d1));
                        }

                        if (!graphicframe.isFlipX() && graphicframe.isFlipY() || graphicframe.isFlipX() && graphicframe.isFlipY()) {
                           afloat[0] = (float)(afloat[0] - (axxxxxxxxx[1] - 100000.0F) / 100000.0F * f1 * Math.abs(axxxx));
                           afloat[3] = (float)(afloat[3] + (axxxxxxxxx[1] - 100000.0F) / 100000.0F * f1 * Math.abs(d1));
                        }
                     }

                     if (axxxxxxxxx[0] < 0.0F) {
                        if (!graphicframe.isFlipX() && !graphicframe.isFlipY() || graphicframe.isFlipX() && !graphicframe.isFlipY()) {
                           afloat[0] = (float)(afloat[0] + axxxxxxxxx[0] / 100000.0F * f1 * Math.abs(axxxx));
                           afloat[3] = (float)(afloat[3] - axxxxxxxxx[0] / 100000.0F * f1 * Math.abs(d1));
                        }

                        if (!graphicframe.isFlipX() && graphicframe.isFlipY() || graphicframe.isFlipX() && graphicframe.isFlipY()) {
                           afloat[1] = (float)(afloat[1] + axxxxxxxxx[0] / 100000.0F * f1 * Math.abs(d1));
                           afloat[2] = (float)(afloat[2] - axxxxxxxxx[0] / 100000.0F * f1 * Math.abs(axxxx));
                        }
                     }
                  }
            }
         }

         shapenode1 = shape;
      }

      if (shapenode1 instanceof sprenr) {
         sprxbca sprxbca = ((sprenr)shape).spr_u201C_;
         sprieca sprieca;
         if (((sprenr)shape).spr_u201C_ != null && (sprieca = sprxbca.spr_u2022__u3028_/* $VF was: spr•〨 */()) != null) {
            TextShapeType textshapetype = sprieca.spr_u201D__u253C_/* $VF was: spr”┼ */();
            switch (sprkoba.spr_u201D_[textshapetype.ordinal()]) {
               case 1:

                  afloat[1] -= 4.0F;
            }
         }
      }
   }

   public IVideo spr_u2339__u2154_/* $VF was: spr⌹⅔ */(String s, sprgeja sprgeja) throws Exception {
      return this.spr_uFEFF__u2014__u2154_/* $VF was: spr﻿—⅔ */(s, sprgeja, true);
   }

   public IAutoShape appendRoundRectangle(float f, float f1, float f2, float f3, float f4) throws Exception {
      sprenr sprenr = (sprenr)this.get(this.spr_u2018__u2154_/* $VF was: spr‘⅔ */(ShapeType.ROUND_CORNER_RECTANGLE, f, f1, f2, f3));
      sprenr.spr_u258A__u253F_/* $VF was: spr▊┿ */(f4);
      return sprenr;
   }

   public void insertAudioMedia(int i, String s, Rectangle2D rectangle2d) throws Exception {
      this.spr_u252D__u2153_/* $VF was: spr┭⅓ */(i, s, sprgeja.spr_u2595__u232E__uFEFF__u2014_/* $VF was: spr▕⌮﻿— */(rectangle2d));
   }

   public void insertAudioMedia(int i, String s, Rectangle2D rectangle2d, boolean j) throws Exception {
      this.spr_u222E__u2154_/* $VF was: spr∮⅔ */(i, s, sprgeja.spr_u2595__u232E__uFEFF__u2014_/* $VF was: spr▕⌮﻿— */(rectangle2d), (boolean)j);
   }

   public void spr_u2518__u2153_/* $VF was: spr┘⅓ */(int i, spreen spreen, sprgeja sprgeja) throws Exception {
      this.spr_u21C7__u2154_/* $VF was: spr⇇⅔ */(
         sprgeja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), sprgeja.spr_u3181_(), sprgeja.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), sprgeja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */(), spreen, i
      );
   }

   public void spr_u25A6__u2153_/* $VF was: spr▦⅓ */(int i, String s, sprpdja sprpdja, sprgeja sprgeja) throws Exception {
      this.spr_u251B__u2153_/* $VF was: spr┛⅓ */(
         sprgeja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(),
         sprgeja.spr_u3181_(),
         sprgeja.spr_u222B__u00AC_/* $VF was: spr∫¬ */(),
         sprgeja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */(),
         s,
         sprpdja.spr_u2157__uFE3B_/* $VF was: spr⅗︻ */(),
         i
      );
   }

   public ISmartArt spr_u252A__u2153_/* $VF was: spr┪⅓ */(float f, float f1, float f2, float f3, SmartArtLayoutType smartartlayouttype, int i) throws Exception {
      if (this.spr_u2122_ == null) {
         return null;
      }

      String s = this.spr_u2023_.spr_uFE3B_.spr_u25A0__u250E_/* $VF was: spr■┎ */();
      String s1 = "http://schemas.openxmlformats.org/drawingml/2006/main";
      String a = "http://schemas.openxmlformats.org/officeDocument/2006/relationships";
      sprhfr ax;
      sprhfr sprhfrx = ax = this.spr_u2023_.spr_uFE3B_.spr_u25A1__u253B_/* $VF was: spr□┻ */("graphicFrame", s);
      Object[] aobject = new Object[3];
      boolean flag = true;
      aobject[0] = this.spr_u2023_.spr_uFE3B_.spr_u233E__u253B_/* $VF was: spr⌾┻ */(s);
      aobject[1] = this.spr_u2023_.spr_uFE3B_.spr_u233E__u253B_/* $VF was: spr⌾┻ */(s1);
      aobject[2] = this.spr_u2023_.spr_uFE3B_.spr_u233E__u253B_/* $VF was: spr⌾┻ */(a);
      sprhfrx.spr_u252A__u253B_/* $VF was: spr┪┻ */(
         String.format(
            "<%1$s:nvGraphicFramePr><%1$s:cNvPr id=\"0\" name=\"New Diagram\" /><%1$s:cNvGraphicFramePr /><%1$s:nvPr /></%1$s:nvGraphicFramePr><%1$s:xfrm><%2$s:off x=\"0\" y=\"0\" /><%2$s:ext cx=\"0\" cy=\"0\" /></%1$s:xfrm><%2$s:graphic><%2$s:graphicData uri=\"http://schemas.openxmlformats.org/drawingml/2006/diagram\"><dgm:relIds xmlns:dgm=\"http://schemas.openxmlformats.org/drawingml/2006/diagram\" xmlns:r=\"http://schemas.openxmlformats.org/officeDocument/2006/relationships\" %3$s:dm=\"\" %3$s:lo=\"\" %3$s:qs=\"\" %3$s:cs=\"\" /></%2$s:graphicData></%2$s:graphic>",
            aobject
         )
      );
      ax.spr_u2515__u253B_/* $VF was: spr┕┻ */();
      ax.spr_u215B__u253A_/* $VF was: spr⅛┺ */();
      sprolr axx = (sprolr)spr_u322B__u20E1__u3028_/* $VF was: spr㈫⃡〨 */(this.spr_u2023_.getSlide(), ax, null);
      axx.spr_u25D0__u253F_/* $VF was: spr◐┿ */(smartartlayouttype);
      axx.spr_u2447__u253F_/* $VF was: spr⑇┿ */(new GraphicFrame(0.0F, 0.0F, 100.0F, 100.0F, false, false, 0.0F));
      axx.spr_u253E__u253F_/* $VF was: spr┾┿ */(this.spr_u2023_.getSlide().spr_u232B__u2153_/* $VF was: spr⌫⅓ */());
      sprolr sprolrx;
      if (i == -1) {
         sprolrx = axx;
         this.spr_u253E__u2153_/* $VF was: spr┾⅓ */(axx);
      } else {
         this.spr_u2542__u2539_/* $VF was: spr╂┹ */(i, axx);
         sprolrx = axx;
      }

      sprolrx.setLeft(f);
      axx.setTop(f1);
      axx.setWidth(f2);
      axx.setHeight(f3);
      return axx;
   }

   public SlidePicture spr_uFE3C__u2153_/* $VF was: spr︼⅓ */(ShapeType shapetype, sprrar sprrar) throws Exception {
      if (!SlidePicture.spr_u2156__u2031_(shapetype)) {
         throw new DocumentEditException(
            new StringBuilder().insert(0, sprged.spr_u2156__u201C_/* $VF was: spr⅖“ */("Ouetticxr;GnrtUsgkcO\u007fkc;pzjnc;<;")).append(shapetype).toString()
         );
      }

      SlidePicture a;
      (a = (SlidePicture)this.spr_u2520__u2153_/* $VF was: spr┠⅓ */(
            "pic",
            "<%1$s:nvPicPr><%1$s:cNvPr id=\"0\" name=\"New picture\" /><%1$s:cNvPicPr /><%1$s:nvPr /></%1$s:nvPicPr><%1$s:blipFill><%2$s:blip /><%2$s:stretch><%2$s:fillRect /></%2$s:stretch></%1$s:blipFill><%1$s:spPr><%2$s:xfrm><%2$s:off x=\"0\" y=\"0\" /><%2$s:ext cx=\"914400\" cy=\"914400\" /></%2$s:xfrm><%2$s:prstGeom prst=\"rect\"/><%2$s:ln><%2$s:solidFill><%2$s:schemeClr val=\"tx2\"><%2$s:lumMod val=\"60000\" /><%2$s:lumOff val=\"40000\" /></%2$s:schemeClr></%2$s:solidFill></%2$s:ln></%1$s:spPr>",
            shapetype
         ))
         .spr_u00AC_ = (ShapeCollection)this;
      a.getPictureFill().getPicture().setEmbedImage(sprrar);
      return a;
   }

   public sprzwba spr_u21AE__u2154_/* $VF was: spr↮⅔ */(float f, float f1, float f2, float f3, String s, int i) throws Exception {
      if (this.spr_u2122_ == null) {
         return null;
      }

      String s1 = this.spr_u2023_.spr_uFE3B_.spr_u25A0__u250E_/* $VF was: spr■┎ */();
      String a = "http://schemas.openxmlformats.org/drawingml/2006/main";
      sprhfr ax;
      sprhfr sprhfrx = ax = this.spr_u2023_.spr_uFE3B_.spr_u25A1__u253B_/* $VF was: spr□┻ */("pic", s1);
      Object[] aobject = new Object[2];
      boolean flag = true;
      aobject[0] = this.spr_u2023_.spr_uFE3B_.spr_u233E__u253B_/* $VF was: spr⌾┻ */(s1);
      aobject[1] = this.spr_u2023_.spr_uFE3B_.spr_u233E__u253B_/* $VF was: spr⌾┻ */(a);
      sprhfrx.spr_u252A__u253B_/* $VF was: spr┪┻ */(
         String.format(
            "<%1$s:nvPicPr><%1$s:cNvPr id=\"0\" name=\"New picture\" /><%1$s:cNvPicPr /><%1$s:nvPr /></%1$s:nvPicPr><%1$s:blipFill><%2$s:blip /><%2$s:stretch><%2$s:fillRect /></%2$s:stretch></%1$s:blipFill><%1$s:spPr><%2$s:xfrm><%2$s:off x=\"0\" y=\"0\" /><%2$s:ext cx=\"914400\" cy=\"914400\" /></%2$s:xfrm><%2$s:prstGeom prst=\"rect\"/><%2$s:ln><%2$s:solidFill><%2$s:schemeClr val=\"tx2\"><%2$s:lumMod val=\"60000\" /><%2$s:lumOff val=\"40000\" /></%2$s:schemeClr></%2$s:solidFill></%2$s:ln></%1$s:spPr>",
            aobject
         )
      );
      ax.spr_u2515__u253B_/* $VF was: spr┕┻ */();
      ax.spr_u215B__u253A_/* $VF was: spr⅛┺ */();
      sprhfr axx = ax.spr_u2120__u253A_/* $VF was: spr℠┺ */("nvPicPr", s1).spr_u2120__u253A_/* $VF was: spr℠┺ */("nvPr", s1);
      axx.spr_u25A1__u253B_/* $VF was: spr□┻ */("videoFile", a);
      sprzwba axxx = (sprzwba)spr_u322B__u20E1__u3028_/* $VF was: spr㈫⃡〨 */(this.spr_u2023_.getSlide(), ax, null);
      axxx.spr_u253E__u253F_/* $VF was: spr┾┿ */(this.spr_u2023_.getSlide().spr_u232B__u2153_/* $VF was: spr⌫⅓ */());
      axxx.setClick(ClickHyperlink.spr_u21C7__u2157_/* $VF was: spr⇇⅗ */());
      sprzwba sprzwbax;
      if (i == -1) {
         sprzwbax = axxx;
         this.spr_u253E__u2153_/* $VF was: spr┾⅓ */(axxx);
      } else {
         this.spr_u2542__u2539_/* $VF was: spr╂┹ */(i, axxx);
         sprzwbax = axxx;
      }

      sprzwbax.setFrame(new GraphicFrame(f, f1, f2, f3, false, false, 0.0F));
      axxx.setLinkPathLong(s);
      return axxx;
   }

   public IEmbedImage appendEmbedImage(ShapeType shapetype, String s, Rectangle2D rectangle2d) throws Exception {
      return this.spr_u2507__u2153_/* $VF was: spr┇⅓ */(shapetype, s, sprgeja.spr_u2595__u232E__uFEFF__u2014_/* $VF was: spr▕⌮﻿— */(rectangle2d));
   }

   public void insertShape(int i, ShapeType shapetype, Rectangle2D rectangle2d) throws Exception {
      this.spr_u00AC__u2154_/* $VF was: spr¬⅔ */(i, shapetype, sprgeja.spr_u2595__u232E__uFEFF__u2014_/* $VF was: spr▕⌮﻿— */(rectangle2d));
   }

   public BufferedImage saveAsImage(int i, int j, int k) throws Exception {
      return sprvkja.spr_u258B__u233C__uFEFF__u2014_/* $VF was: spr▋⌼﻿— */(this.spr_u25D1__u2153_/* $VF was: spr◑⅓ */(i, j, k));
   }

   public static float[] spr_u2446__u2153_/* $VF was: spr⑆⅓ */(Shape shape) {
      float a = shape.getLeft();
      float f1 = shape.getTop();
      float f2 = a + shape.getWidth();
      float f3 = f1 + shape.getHeight();
      float[] afloat5 = new float[4];
      boolean flag3 = true;
      afloat5[0] = a;
      afloat5[1] = f1;
      afloat5[2] = f2;
      afloat5[3] = f3;
      float[] ax = afloat5;
      if (shape instanceof GroupShape) {
         Iterator iterator;
         for (Iterator iterator1 = iterator = ((GroupShape)shape).getShapes().iterator(); iterator1.hasNext(); iterator1 = iterator) {
            float[] afloat2 = spr_u2446__u2153_/* $VF was: spr⑆⅓ */((Shape)iterator.next());
            ax = spr_u2042__u2153_/* $VF was: spr⁂⅓ */(ax, afloat2);
         }

         return ax;
      } else {
         float[] afloat4 = new float[4];
         boolean flag2 = true;
         float[] afloat1 = afloat4;
         float f4 = 0.0F;
         Shape shape1;
         if (shape.getLine() != null && shape.getLine().getFillType() == FillFormatType.SOLID) {
            if (Double.isNaN(shape.getLine().spr_u00A7_)) {
               f4 = 1.0F;
               shape1 = shape;
            } else {
               shape1 = shape;
               f4 = (float)shape.getLine().spr_u00A7_;
            }
         } else {
            if (shape instanceof ShapeNode
               && ((ShapeNode)shape).spr_u322C__u20DD__u253F_/* $VF was: spr㈬⃝┿ */(shape.getSlide()) != null
               && !Double.isNaN(((ShapeNode)shape).spr_u322C__u20DD__u253F_/* $VF was: spr㈬⃝┿ */(shape.getSlide()).spr_u201D_.getWidth())) {
               f4 = (float)((ShapeNode)shape).spr_u322C__u20DD__u253F_/* $VF was: spr㈬⃝┿ */(shape.getSlide()).spr_u201D_.getWidth();
            }

            shape1 = shape;
         }

         Shape shape2;
         if (shape1 instanceof IAutoShape
            && (((IAutoShape)shape).getShapeType() == ShapeType.IRREGULAR_SEAL_1 || ((IAutoShape)shape).getShapeType() == ShapeType.IRREGULAR_SEAL_2)
            && !Double.isNaN(shape.getLine().spr_u00A7_)) {
            double axx = shape.getLine().spr_u00A7_;
            IAutoShape axxx;
            ArrayList arraylist = (axxx = (IAutoShape)shape).getPoints();
            int i = 0;
            int j = 0;
            int k = 0;
            int l = 0;

            int axxxx;
            for (int j1 = axxxx = 1; j1 < arraylist.size(); j1 = ++axxxx) {
               if (((Point2D)arraylist.get(axxxx)).getX() < ((Point2D)arraylist.get(i)).getX()) {
                  i = axxxx;
               }

               if (((Point2D)arraylist.get(axxxx)).getX() > ((Point2D)arraylist.get(k)).getX()) {
                  k = axxxx;
               }

               if (((Point2D)arraylist.get(axxxx)).getY() < ((Point2D)arraylist.get(j)).getY()) {
                  j = axxxx;
               }

               if (((Point2D)arraylist.get(axxxx)).getY() > ((Point2D)arraylist.get(l)).getY()) {
                  l = axxxx;
               }
            }

            double d8 = spr_u252F__u2153_/* $VF was: spr┯⅓ */(
               (Point2D)arraylist.get(i == 0 ? arraylist.size() - 1 : i - 1),
               (Point2D)arraylist.get(i),
               (Point2D)arraylist.get(i == arraylist.size() - 1 ? 0 : i + 1)
            );
            double d1 = spr_u252F__u2153_/* $VF was: spr┯⅓ */(
               (Point2D)arraylist.get(j == 0 ? arraylist.size() - 1 : j - 1),
               (Point2D)arraylist.get(j),
               (Point2D)arraylist.get(j == arraylist.size() - 1 ? 0 : j + 1)
            );
            double d2 = spr_u252F__u2153_/* $VF was: spr┯⅓ */(
               (Point2D)arraylist.get(k == 0 ? arraylist.size() - 1 : k - 1),
               (Point2D)arraylist.get(k),
               (Point2D)arraylist.get(k == arraylist.size() - 1 ? 0 : k + 1)
            );
            double d3 = spr_u252F__u2153_/* $VF was: spr┯⅓ */(
               (Point2D)arraylist.get(l == 0 ? arraylist.size() - 1 : l - 1),
               (Point2D)arraylist.get(l),
               (Point2D)arraylist.get(l == arraylist.size() - 1 ? 0 : l + 1)
            );
            double d4 = spr_u2515__u2153_/* $VF was: spr┕⅓ */(axx, d8);
            double d5 = spr_u2515__u2153_/* $VF was: spr┕⅓ */(axx, d1);
            double d6 = spr_u2515__u2153_/* $VF was: spr┕⅓ */(axx, d2);
            double axxxxx = spr_u2515__u2153_/* $VF was: spr┕⅓ */(axx, d3);
            afloat1[0] = shape.getLeft() - (float)d4;
            afloat1[1] = shape.getTop() - (float)d5;
            afloat1[2] = shape.getWidth() + shape.getLeft() + (float)d6;
            shape2 = shape;
            afloat1[3] = shape.getHeight() + shape.getTop() + (float)axxxxx;
         } else {
            afloat1[0] = shape.getLeft() - (float)Math.ceil(f4 / 2.0F);
            afloat1[1] = shape.getTop() - (float)Math.ceil(f4 / 2.0F);
            afloat1[2] = shape.getWidth() + shape.getLeft() + (float)Math.ceil(f4 / 2.0F);
            afloat1[3] = shape.getHeight() + shape.getTop() + (float)Math.ceil(f4 / 2.0F);
            shape2 = shape;
         }

         if (shape2 instanceof sprenr) {
            if (shape.getWidth() < spr_u2122__u3028_/* $VF was: spr™〨 */(shape)) {
               f4 = spr_u2122__u3028_/* $VF was: spr™〨 */(shape);
               afloat1[0] = shape.getLeft() - f4 / 2.0F;
               afloat1[2] = shape.getWidth() + shape.getLeft() + f4 / 2.0F;
            }

            if (shape.getHeight() < spr_u2122__u3028_/* $VF was: spr™〨 */(shape)) {
               f4 = spr_u2122__u3028_/* $VF was: spr™〨 */(shape);
               afloat1[1] = shape.getTop() - f4 / 2.0F;
               afloat1[3] = shape.getHeight() + shape.getTop() + f4 / 2.0F;
            }
         }

         if (shape.getRotation() != 0.0F) {
            sprsuja sprsuja;
            sprgeja sprgeja;
            if (shape instanceof IAutoShape && ((IAutoShape)shape).getTextFrame() != null && !"".equals(((IAutoShape)shape).getTextFrame().getText())) {
               sprgeja = new sprgeja(afloat1[0], afloat1[1], afloat1[2] - afloat1[0], afloat1[3] - afloat1[1]);
               sprsuja = new sprsuja((afloat1[2] + afloat1[0]) / 2.0F, (afloat1[3] + afloat1[1]) / 2.0F);
            } else {
               sprgeja = new sprgeja(shape.getLeft(), shape.getTop(), shape.getWidth(), shape.getHeight());
               sprsuja = new sprsuja(
                  sprgeja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + sprgeja.spr_u222B__u00AC_/* $VF was: spr∫¬ */() / 2.0F,
                  sprgeja.spr_u3181_() + sprgeja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() / 2.0F
               );
            }

            sprsuja sprsujax = new sprsuja(sprgeja.spr_u2580__u2509_/* $VF was: spr▀┉ */(), sprgeja.spr_u250E__u250A_/* $VF was: spr┎┊ */());
            sprsuja sprsujaxx = new sprsuja(sprgeja.spr_u2109__u2513_/* $VF was: spr℉┓ */(), sprgeja.spr_u250E__u250A_/* $VF was: spr┎┊ */());
            sprsuja sprsujaxxx = new sprsuja(sprgeja.spr_u2580__u2509_/* $VF was: spr▀┉ */(), sprgeja.spr_u2518__u250A_/* $VF was: spr┘┊ */());
            sprsuja sprsujaxxxx = new sprsuja(sprgeja.spr_u2109__u2513_/* $VF was: spr℉┓ */(), sprgeja.spr_u2518__u250A_/* $VF was: spr┘┊ */());
            sprsujax = spr_u224C__u2154_/* $VF was: spr≌⅔ */(sprsuja, sprsujax, shape.getRotation());
            sprsujaxx = spr_u224C__u2154_/* $VF was: spr≌⅔ */(sprsuja, sprsujaxx, shape.getRotation());
            sprsujaxxx = spr_u224C__u2154_/* $VF was: spr≌⅔ */(sprsuja, sprsujaxxx, shape.getRotation());
            sprsujaxxxx = spr_u224C__u2154_/* $VF was: spr≌⅔ */(sprsuja, sprsujaxxxx, shape.getRotation());
            float[] afloat8 = new float[4];
            boolean flag5 = true;
            afloat8[0] = sprsujax.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */();
            afloat8[1] = sprsujaxx.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */();
            afloat8[2] = sprsujaxxx.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */();
            afloat8[3] = sprsujaxxxx.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */();
            afloat1[0] = spr_u2503__u2153_/* $VF was: spr┃⅓ */(afloat8)[0];
            float[] afloat7 = new float[4];
            boolean flag4 = true;
            afloat7[0] = sprsujax.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */();
            afloat7[1] = sprsujaxx.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */();
            afloat7[2] = sprsujaxxx.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */();
            afloat7[3] = sprsujaxxxx.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */();
            afloat1[2] = spr_u2503__u2153_/* $VF was: spr┃⅓ */(afloat7)[1];
            float[] afloat6 = new float[4];
            boolean flag1 = true;
            afloat6[0] = sprsujax.spr_u3181_();
            afloat6[1] = sprsujaxx.spr_u3181_();
            afloat6[2] = sprsujaxxx.spr_u3181_();
            afloat6[3] = sprsujaxxxx.spr_u3181_();
            afloat1[1] = spr_u2503__u2153_/* $VF was: spr┃⅓ */(afloat6)[0];
            float[] afloat3 = new float[4];
            boolean flag = true;
            afloat3[0] = sprsujax.spr_u3181_();
            afloat3[1] = sprsujaxx.spr_u3181_();
            afloat3[2] = sprsujaxxx.spr_u3181_();
            afloat3[3] = sprsujaxxxx.spr_u3181_();
            afloat1[3] = spr_u2503__u2153_/* $VF was: spr┃⅓ */(afloat3)[1];
         }

         spr_u232B__u2154_/* $VF was: spr⌫⅔ */(afloat1, shape);
         return shape instanceof GroupShape ? spr_u2042__u2153_/* $VF was: spr⁂⅓ */(ax, afloat1) : afloat1;
      }
   }

   public int spr_u215D__u3028_/* $VF was: spr⅝〨 */() throws Exception {
      String s = this.spr_u2023_.spr_uFE3B_.spr_u25A0__u250E_/* $VF was: spr■┎ */();
      String a = "http://schemas.openxmlformats.org/drawingml/2006/main";
      sprhfr ax;
      sprhfr sprhfrx = ax = this.spr_u2023_.spr_uFE3B_.spr_u25A1__u253B_/* $VF was: spr□┻ */("sp", s);
      Object[] aobject = new Object[2];
      boolean flag = true;
      aobject[0] = this.spr_u2023_.spr_uFE3B_.spr_u233E__u253B_/* $VF was: spr⌾┻ */(s);
      aobject[1] = this.spr_u2023_.spr_uFE3B_.spr_u233E__u253B_/* $VF was: spr⌾┻ */(a);
      sprhfrx.spr_u252A__u253B_/* $VF was: spr┪┻ */(
         String.format(
            "<%1$s:nvSpPr><%1$s:cNvPr id=\"0\" name=\"New shape\" /><%1$s:cNvSpPr><%2$s:spLocks noGrp=\"1\"/></%1$s:cNvSpPr><%1$s:nvPr /></%1$s:nvSpPr><%1$s:spPr /><%1$s:txBody><%2$s:bodyPr /><%2$s:lstStyle /><%2$s:p><%2$s:endParaRPr lang=\"en-US\" /></%2$s:p></%1$s:txBody>",
            aobject
         )
      );
      ax.spr_u2515__u253B_/* $VF was: spr┕┻ */();
      ax.spr_u215B__u253A_/* $VF was: spr⅛┺ */();
      Shape shape = spr_u322B__u20E1__u3028_/* $VF was: spr㈫⃡〨 */(this.spr_u2023_.getSlide(), ax, null);
      shape.spr_u253E__u253F_/* $VF was: spr┾┿ */(this.spr_u2023_.getSlide().spr_u232B__u2153_/* $VF was: spr⌫⅓ */());
      return this.spr_u253E__u2153_/* $VF was: spr┾⅓ */(shape);
   }

   public IAutoShape spr_u2103__u2153_/* $VF was: spr℃⅓ */(ShapeType shapetype, sprgeja sprgeja) throws Exception {
      sprenr sprenr = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_u250A__u2153_/* $VF was: spr┊⅓ */(shapetype), sprenr.class);
      int a = this.spr_u253E__u2153_/* $VF was: spr┾⅓ */(sprenr);
      sprenr.setFrame(
         new GraphicFrame(
            sprgeja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(),
            sprgeja.spr_u3181_(),
            sprgeja.spr_u222B__u00AC_/* $VF was: spr∫¬ */(),
            sprgeja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */(),
            false,
            false,
            0.0F
         )
      );
      return sprenr;
   }

   public void spr_u2542__u2539_/* $VF was: spr╂┹ */(int i, Shape shape) {
      shape.spr_u00AC_ = (ShapeCollection)this;
      this.spr_uFE3B_.add(i, shape);
      shape.spr_u2476__u253F_/* $VF was: spr⑶┿ */();
   }

   public IEmbedImage spr_u2507__u2153_/* $VF was: spr┇⅓ */(ShapeType shapetype, String s, sprgeja sprgeja) throws Exception {
      IImageData a = this.spr_u2122_.getPresentation().getImages().spr_u2019__u3020_/* $VF was: spr’〠 */(s, this.spr_u2122_.getPresentation().getImages().spr_u2122_.spr_u2595__uFEFF__u2014_);
      Shape shape = this.spr_uFE3C__u2153_/* $VF was: spr︼⅓ */(shapetype, spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(a, sprrar.class));
      int ax = this.spr_u253E__u2153_/* $VF was: spr┾⅓ */(shape);
      shape.setFrame(
         new GraphicFrame(
            sprgeja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(),
            sprgeja.spr_u3181_(),
            sprgeja.spr_u222B__u00AC_/* $VF was: spr∫¬ */(),
            sprgeja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */(),
            false,
            false,
            0.0F
         )
      );
      return spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(shape, IEmbedImage.class);
   }

   public void spr_u2155__u2153_/* $VF was: spr⅕⅓ */(int i, String s, sprgeja sprgeja) throws Exception {
      this.spr_u00A7_ = this.spr_u21AE__u2154_/* $VF was: spr↮⅔ */(
         sprgeja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), sprgeja.spr_u3181_(), sprgeja.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), sprgeja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */(), s, i
      );
   }

   public sprhjca spr_u21C7__u2154_/* $VF was: spr⇇⅔ */(float f, float f1, float f2, float f3, spreen spreen, int i) throws Exception {
      if (this.spr_u2122_ == null) {
         return null;
      }

      String s = this.spr_u2023_.spr_uFE3B_.spr_u25A0__u250E_/* $VF was: spr■┎ */();
      String a = "http://schemas.openxmlformats.org/drawingml/2006/main";
      sprhfr ax;
      sprhfr sprhfrx = ax = this.spr_u2023_.spr_uFE3B_.spr_u25A1__u253B_/* $VF was: spr□┻ */("pic", s);
      Object[] aobject = new Object[2];
      boolean flag = true;
      aobject[0] = this.spr_u2023_.spr_uFE3B_.spr_u233E__u253B_/* $VF was: spr⌾┻ */(s);
      aobject[1] = this.spr_u2023_.spr_uFE3B_.spr_u233E__u253B_/* $VF was: spr⌾┻ */(a);
      sprhfrx.spr_u252A__u253B_/* $VF was: spr┪┻ */(
         String.format(
            "<%1$s:nvPicPr><%1$s:cNvPr id=\"0\" name=\"New Audio\" /><%1$s:cNvPicPr> <%2$s:picLocks noRot=\"1\" noChangeAspect=\"1\" /> </%1$s:cNvPicPr><%1$s:nvPr /></%1$s:nvPicPr><%1$s:blipFill><%2$s:blip /><%2$s:stretch><%2$s:fillRect /></%2$s:stretch></%1$s:blipFill><%1$s:spPr><%2$s:xfrm><%2$s:off x=\"0\" y=\"0\" /><%2$s:ext cx=\"914400\" cy=\"914400\" /></%2$s:xfrm><%2$s:prstGeom prst=\"rect\"/><%2$s:ln></%2$s:ln></%1$s:spPr>",
            aobject
         )
      );
      ax.spr_u2515__u253B_/* $VF was: spr┕┻ */();
      ax.spr_u215B__u253A_/* $VF was: spr⅛┺ */();
      sprhfr axx = ax.spr_u2120__u253A_/* $VF was: spr℠┺ */("nvPicPr", s).spr_u2120__u253A_/* $VF was: spr℠┺ */("nvPr", s);
      axx.spr_u25A1__u253B_/* $VF was: spr□┻ */("wavAudioFile", a);
      sprhjca axxx = (sprhjca)spr_u322B__u20E1__u3028_/* $VF was: spr㈫⃡〨 */(this.spr_u2023_.getSlide(), ax, null);
      axxx.spr_u253E__u253F_/* $VF was: spr┾┿ */(this.spr_u2023_.getSlide().spr_u232B__u2153_/* $VF was: spr⌫⅓ */());
      axxx.spr_u25D0__u3028_/* $VF was: spr◐〨 */();
      sprhjca sprhjcax;
      if (i == -1) {
         sprhjcax = axxx;
         this.spr_u253E__u2153_/* $VF was: spr┾⅓ */(axxx);
      } else {
         this.spr_u2542__u2539_/* $VF was: spr╂┹ */(i, axxx);
         sprhjcax = axxx;
      }

      sprhjcax.setFrame(new GraphicFrame(f, f1, f2, f3, false, false, 0.0F));
      axxx.spr_u215C__u2153_/* $VF was: spr⅜⅓ */(spreen);
      return axxx;
   }

   public IEmbedImage spr_u232D__u2154_/* $VF was: spr⌭⅔ */(ShapeType shapetype, IImageData iimagedata, sprgeja sprgeja) throws Exception {
      Shape shape = this.spr_uFE3C__u2153_/* $VF was: spr︼⅓ */(shapetype, spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(iimagedata, sprrar.class));
      int a = this.spr_u253E__u2153_/* $VF was: spr┾⅓ */(shape);
      shape.setFrame(
         new GraphicFrame(
            sprgeja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(),
            sprgeja.spr_u3181_(),
            sprgeja.spr_u222B__u00AC_/* $VF was: spr∫¬ */(),
            sprgeja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */(),
            false,
            false,
            0.0F
         )
      );
      return spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(shape, IEmbedImage.class);
   }

   public IShape spr_u2534__u2153_/* $VF was: spr┴⅓ */(ShapeType shapetype, sprgeja sprgeja) throws Exception {
      Shape a;
      int ax = this.spr_u253E__u2153_/* $VF was: spr┾⅓ */(a = this.spr_u2444__u2154_/* $VF was: spr⑄⅔ */(shapetype));
      a.setFrame(
         new GraphicFrame(
            sprgeja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(),
            sprgeja.spr_u3181_(),
            sprgeja.spr_u222B__u00AC_/* $VF was: spr∫¬ */(),
            sprgeja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */(),
            false,
            false,
            0.0F
         )
      );
      return a;
   }

   public static Shape spr_u322B__u20E1__u3028_/* $VF was: spr㈫⃡〨 */(ActiveSlide activeslide, sprhfr sprhfr, sprtyba sprtyba) throws Exception {
      Shape shape1 = null;
      Shape shape = null;
      switch (spr_u203B_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(sprhfr.spr_u25A7__u253B_/* $VF was: spr▧┻ */())) {
         case 0:
            return new sprmsca(activeslide, (sprvpz)sprhfr);
         case 1:

            sprohz sprohz = (sprohz)sprhfr;
            switch (spr_u203B_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(sprohz.spr_u2594__u2557_/* $VF was: spr▔╗ */().spr_u2155__u2476_/* $VF was: spr⅕⑶ */())) {
               case 5:
                  return new sprdgca(activeslide, sprohz, sprtyba);
               case 6:
                  return new sprkcca(activeslide, sprohz, sprtyba);
               case 7:
               case 9:
                  return new sprebca(activeslide, sprohz, sprtyba);
               case 8:
                  return new sprolr(activeslide, sprohz, sprtyba);
               default:
                  return new sprjnr(activeslide, sprohz, sprtyba);
            }
         case 2:
            sprowy a;
            sprpvy sprpvy = (a = (sprowy)sprhfr).spr_u2155__u2591_/* $VF was: spr⅕░ */();
            String[] astring1 = new String[3];
            boolean flag = true;
            astring1[0] = "audioFile";
            astring1[1] = "wavAudioFile";
            astring1[2] = "audioCd";
            String[] ax = astring1;
            int i = astring1.length;

            label48: {
               int axx;
               for (int k = axx = 0; k < i; k = ++axx) {
                  String s = ax[axx];
                  if (sprpvy.spr_u25A5__u2590_/* $VF was: spr▥▐ */() == null) {
                     sprpvy.spr_u25A1__u253B_/* $VF was: spr□┻ */("nvPr", "http://schemas.openxmlformats.org/presentationml/2006/main");
                     sprpvy.spr_u25A1__u253B_/* $VF was: spr□┻ */("cNvPicPr", "http://schemas.openxmlformats.org/presentationml/2006/main");
                  }

                  if (sprpvy.spr_u25A5__u2590_/* $VF was: spr▥▐ */().spr_u2120__u253A_/* $VF was: spr℠┺ */(s, "http://schemas.openxmlformats.org/drawingml/2006/main") != null) {
                     shape1 = shape = new sprhjca(activeslide, a);
                     break label48;
                  }
               }

               shape1 = shape;
            }

            if (shape1 == null
               && sprpvy.spr_u25A5__u2590_/* $VF was: spr▥▐ */().spr_u2120__u253A_/* $VF was: spr℠┺ */("videoFile", "http://schemas.openxmlformats.org/drawingml/2006/main") != null) {
               shape = new sprzwba(activeslide, a);
            }

            if (shape == null) {
               return new SlidePicture(activeslide, (sprowy)sprhfr);
            }
            break;
         case 3:
            return new sprenr(activeslide, (sprfyy)sprhfr);
         case 4:
            shape = new GroupShape(activeslide, (sprsyy)sprhfr, sprtyba);
            break;
         default:
            return new Shape(activeslide, sprhfr);
      }

      return shape;
   }

   public void spr_u203C__u2154_/* $VF was: spr‼⅔ */(int i, ShapeType shapetype, sprgeja sprgeja, IImageData iimagedata) throws Exception {
      Shape shape = this.spr_uFE3C__u2153_/* $VF was: spr︼⅓ */(shapetype, spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(iimagedata, sprrar.class));
      this.spr_u00AE_ = (SlidePicture)shape;
      this.spr_u2542__u2539_/* $VF was: spr╂┹ */(i, shape);
      shape.setFrame(
         new GraphicFrame(
            sprgeja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(),
            sprgeja.spr_u3181_(),
            sprgeja.spr_u222B__u00AC_/* $VF was: spr∫¬ */(),
            sprgeja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */(),
            false,
            false,
            0.0F
         )
      );
   }

   public void spr_u251D__u3004_/* $VF was: spr┝〄 */(String s, sprckz sprckz, String s1) throws Exception {
      sprnhz sprnhz = new sprnhz(this, sprckz, s1);
      char[] achar = s.toCharArray();
      sprnhz.spr_u215E__u2594_/* $VF was: spr⅞▔ */(achar, 0, achar.length);
   }

   public void spr_u21A0__u2153_/* $VF was: spr↠⅓ */(int i, ChartType charttype, sprgeja sprgeja) throws Exception {
      this.spr_u252E__u2153_/* $VF was: spr┮⅓ */(
         charttype, sprgeja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), sprgeja.spr_u3181_(), sprgeja.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), sprgeja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */(), i, false
      );
   }

   public IAudio appendAudioMedia(InputStream inputstream, Rectangle2D rectangle2d) throws Exception {
      return this.spr_u215B__u2153_/* $VF was: spr⅛⅓ */(spreen.spr_u2591__u2501_/* $VF was: spr░━ */(inputstream), sprgeja.spr_u2595__u232E__uFEFF__u2014_/* $VF was: spr▕⌮﻿— */(rectangle2d));
   }

   public IAudio appendAudioMedia(InputStream inputstream, float f, float f1) throws Exception {
      return this.spr_u21C7__u2154_/* $VF was: spr⇇⅔ */(f, f1, this.spr_u2022_, this.spr_u2022_, spreen.spr_u2591__u2501_/* $VF was: spr░━ */(inputstream), -1);
   }

   public IShape[] toArray(int i, int j) {
      if (i < 0) {
         throw new IllegalArgumentException(
            sprcmca.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0001\u0000#\u0000<\u0004%\u0004#A?\u0000<\u0004kA\"\u00150\u0013%(?\u00054\u0019")
         );
      }

      if (j >= 0 && i + j <= this.getCount()) {
         Shape[] ashape1 = new Shape[j];
         boolean flag = true;
         Shape[] ashape = ashape1;

         int a;
         for (int l = a = 0; l < j; l = a) {
            int i1 = a;
            Shape shape = (Shape)this.spr_uFE3B_.get(a + i);
            a++;
            ashape[i1] = shape;
         }

         return ashape;
      } else {
         throw new IllegalArgumentException(sprged.spr_u2156__u201C_/* $VF was: spr⅖“ */("Kgigvcoci&ugvc!&xinho"));
      }
   }

   public void spr_u232C__u2540_/* $VF was: spr⌬╀ */(sprdpz sprdpz) throws Exception {
      Iterator a;
      Iterator iterator1 = a = this.spr_uFE3B_.iterator();

      while (iterator1.hasNext()) {
         Shape ax = (Shape)a.next();
         iterator1 = a;
         ax.spr_u224C_ = true;
         ax.spr_u06E9__u2540_/* $VF was: spr۩╀ */();
         ax.spr_u232C__u2540_/* $VF was: spr⌬╀ */(sprdpz);
         ax.spr_u224C_ = false;
      }
   }

   public void insertOleObject(int i, String s, byte[] abyte, Rectangle2D rectangle2d) throws Exception {
      this.insertOleObject(i, s, abyte, sprgeja.spr_u2595__u232E__uFEFF__u2014_/* $VF was: spr▕⌮﻿— */(rectangle2d));
   }

   public int spr_u2018__u2154_/* $VF was: spr‘⅔ */(ShapeType shapetype, float f, float f1, float f2, float f3) throws Exception {
      Shape a;
      int i = this.spr_u253E__u2153_/* $VF was: spr┾⅓ */(a = this.spr_u250A__u2153_/* $VF was: spr┊⅓ */(shapetype));
      a.setFrame(new GraphicFrame(f, f1, f2, f3, false, false, 0.0F));
      return i;
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void saveAsEMF(int i, String s) throws Exception {
      Shape a;
      (a = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_uFE3B_.get(i), Shape.class)).setDrawIndicatedShape(true);
      sprphja sprphja = new sprphja((int)a.getWidth(), (int)a.getHeight());
      sprlfja sprlfja = new sprlfja((int)sprphja.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), (int)sprphja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */());
      sprvkja ax;
      sprvkja sprvkjax = ax = new sprvkja(sprlfja.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), sprlfja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */(), 139273);
      sprvkjax.spr_u215F__u2517_/* $VF was: spr⅟┗ */(96.0F, 96.0F);
      sprfrja sprfrjax = sprfrja.spr_u222C__u2339__uFEFF__u2014_/* $VF was: spr∬⌹﻿— */(sprvkjax);

      sprgmja sprgmja;
      try {
         new sprpeja(0, 0, ax.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), ax.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */());
         sprgmja = new sprznja("");
      } finally {
         if (sprfrjax != null) {
            sprfrjax.dispose();
         }
      }

      sprocba sprocba = new sprocba(sprgmja, sprphja.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), sprphja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */());
      boolean flag = false /* VF: Semaphore variable */;

      try {
         flag = true;
         sprgeja sprgeja = new sprgeja(-1.0F, -1.0F, sprphja.spr_u222B__u00AC_/* $VF was: spr∫¬ */() + 2.0F, sprphja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() + 2.0F);
         Object object = null;
         sprocba.spr_u2513__u25A0_/* $VF was: spr┓■ */(sprgeja, null, new sprybba(sprmqja.spr_u2031__u233E__uFEFF__u2014_/* $VF was: spr‱⌾﻿— */(Color.WHITE)));
         sprjhca axx = new sprjhca();
         spralq axxx = new spralq();
         spraeca axxxx = new spraeca(spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_uFE3B_.get(i), Shape.class).getParent(), axxx, axx, sprocba);
         a.spr_u258E__u253F_/* $VF was: spr▎┿ */(sprocba, axxxx);
         this.spr_u2122_.getPresentation().spr_u2526__u2155_/* $VF was: spr┦⅕ */();
         if (sprcxba.spr_u2031_) {
            sprcxba.spr_u2546__u3028_/* $VF was: spr╆〨 */(
               sprocba, this.spr_u2122_.getPresentation().spr_u2547__u2154_/* $VF was: spr╇⅔ */().spr_u252B__u25A0_/* $VF was: spr┫■ */(), 72.0F, true, sprphja
            );
            flag = false;
         } else {
            flag = false;
         }
      } finally {
         if (flag) {
            if (sprocba != null) {
               sprocba.spr_u215D__u2122_/* $VF was: spr⅝™ */();
            }
         }
      }

      Shape shape1;
      if (sprocba != null) {
         shape1 = a;
         sprocba.spr_u215D__u2122_/* $VF was: spr⅝™ */();
      } else {
         shape1 = a;
      }

      shape1.setDrawIndicatedShape(false);
   }

   public IAudio appendAudioMedia(String s, float f, float f1, boolean i) throws Exception {
      if (i) {
         sprgfja sprgfja = new sprgfja(s, 3, 1, 1);

         try {
            if (sprgfja == null) {
               throw new NullPointerException(sprcmca.spr_u2156__u201C_/* $VF was: spr⅖“ */("7\b=\u0004\u0001\u0000%\t"));
            }

            sprhjca sprhjca = this.spr_u21C7__u2154_/* $VF was: spr⇇⅔ */(f, f1, this.spr_u2022_, this.spr_u2022_, sprgfja, -1);
            sprgfja.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
            return sprhjca;
         } finally {
            if (sprgfja != null) {
               sprgfja.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
            }
         }
      } else {
         return this.spr_u322F__u20E0__u2153_/* $VF was: spr㈯⃠⅓ */(f, f1, this.spr_u2022_, this.spr_u2022_, s, -1);
      }
   }

   public IVideo appendVideoMedia(String s, Rectangle2D rectangle2d) throws Exception {
      return this.spr_uFEFF__u2014__u2154_/* $VF was: spr﻿—⅔ */(s, sprgeja.spr_u2595__u232E__uFEFF__u2014_/* $VF was: spr▕⌮﻿— */(rectangle2d), true);
   }

   public void insertRoundRectangle(int i, float f, float f1, float f2, float f3, float f4) throws Exception {
      sprenr sprenr = (sprenr)this.spr_u250A__u2153_/* $VF was: spr┊⅓ */(ShapeType.ROUND_CORNER_RECTANGLE);
      this.spr_u2542__u2539_/* $VF was: spr╂┹ */(i, sprenr);
      sprenr.setFrame(new GraphicFrame(f, f1, f2, f3, false, false, 0.0F));
      sprenr.spr_u258A__u253F_/* $VF was: spr▊┿ */(f4);
   }

   public BufferedImage saveAsImage(int i) throws Exception {
      return sprvkja.spr_u258B__u233C__uFEFF__u2014_/* $VF was: spr▋⌼﻿— */(this.spr_u25D1__u2153_/* $VF was: spr◑⅓ */(i, 96, 96));
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public sprvkja spr_u25D1__u2153_/* $VF was: spr◑⅓ */(int i, int j, int k) throws Exception {
      Shape shape = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_uFE3B_.get(i), Shape.class);
      Shape shape1 = null;
      float[] afloat2 = new float[4];
      boolean flag1 = true;
      float[] afloat = afloat2;
      afloat2 = new float[4];
      flag1 = true;
      sprphja sprphja;
      if (shape instanceof sprenr && ((sprenr)shape).spr_u00A9_) {
         sprphja = new sprphja((int)shape.getWidth(), (int)shape.getHeight());
      } else {
         float[] a = spr_u2446__u2153_/* $VF was: spr⑆⅓ */(shape);
         float[] afloat3 = new float[4];
         boolean flag2 = true;
         afloat3[0] = shape.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */();
         afloat3[1] = shape.spr_u3181_();
         afloat3[2] = shape.getWidth();
         afloat3[3] = shape.getHeight();
         afloat = afloat3;
         shape.spr_u25A0__u253F_/* $VF was: spr■┿ */(shape.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() - a[0]);
         shape.spr_u2514__u253F_/* $VF was: spr└┿ */(shape.spr_u3181_() - a[1]);
         sprphja = new sprphja((int)(a[2] - a[0] + 1.0F), (int)(a[3] - a[1]) + 1);
      }

      double d0 = 0.0;
      if (shape.getLine() != null) {
         d0 = shape.getLine().spr_u00A7_;
      }

      label327: {
         if (shape instanceof sprmsca) {
            sprmsca sprmsca = (sprmsca)shape;
            LineEndWidth lineendwidth = LineEndWidth.NONE;
            LineEndWidth lineendwidth1 = LineEndWidth.NONE;
            if (shape.getLine().getLineEndType().getValue() > LineEndType.NONE.getValue()) {
               lineendwidth = shape.getLine().getLineEndWidth();
            }

            if (shape.getLine().getLineBeginType().getValue() > LineEndType.NONE.getValue()) {
               lineendwidth1 = shape.getLine().getLineBeginWidth();
            }

            LineEndWidth lineendwidth2 = lineendwidth.getValue() > lineendwidth1.getValue() ? lineendwidth : lineendwidth1;
            if (shape.getLine().spr_u00A7_ < 1.5 && (j != 96 || k != 96)) {
               shape.getLine().spr_u00A7_ = 1.5;
            }

            double a;
            if (Double.isNaN(a = shape.getLine().spr_u00A7_) || a < 1.0E-6) {
               a = 1.0;
            }

            sprmsca.spr_u201C_ = a;
            if (shape.getLine().getLineEndType() == LineEndType.NO_END) {
               sprmsca.spr_u201C_ *= 2.0;
            }

            switch (sprkoba.spr_u203C_[lineendwidth2.ordinal()]) {
               case 1:

                  sprmsca.spr_u201C_ *= 3.5;
                  break;
               case 2:
               case 3:
                  sprmsca.spr_u201C_ *= 4.5;
                  break;
               case 4:
                  sprmsca.spr_u201C_ *= 6.0;
            }

            sprphja = new sprphja((float)(sprphja.spr_u222B__u00AC_/* $VF was: spr∫¬ */() + sprmsca.spr_u201C_), (float)(sprphja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() + sprmsca.spr_u201C_));
            shape.spr_u25A0__u253F_/* $VF was: spr■┿ */((float)(shape.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + sprmsca.spr_u201C_ / 2.0));
            shape.spr_u2514__u253F_/* $VF was: spr└┿ */((float)(shape.spr_u3181_() + sprmsca.spr_u201C_ / 2.0));
            if (shape.getWidth() > shape.getHeight()) {
               if (sprphja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() / 2.0F < sprmsca.spr_u201C_) {
                  shape.spr_u2514__u253F_/* $VF was: spr└┿ */((sprphja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() - shape.getHeight()) / 2.0F);
               }

               sprmsca.spr_u2020_ = 2;
               shape1 = shape;
               break label327;
            }

            if (sprphja.spr_u222B__u00AC_/* $VF was: spr∫¬ */() / 2.0F < sprmsca.spr_u201C_) {
               shape.spr_u25A0__u253F_/* $VF was: spr■┿ */((sprphja.spr_u222B__u00AC_/* $VF was: spr∫¬ */() - shape.getWidth()) / 2.0F);
            }

            sprmsca.spr_u2020_ = 1;
         }

         shape1 = shape;
      }

      if (shape1 instanceof sprenr) {
         sprenr sprenrx;
         if ((sprenrx = (sprenr)shape).spr_u00A9_) {
            shape.setDrawIndicatedShape(true);
            sprenrx = sprenrx;
         } else {
            shape.setDrawIndicatedShape(false);
            sprenrx = sprenrx;
         }

         if (sprenrx.getTextFrame() != null
            && (!"".equals(sprenrx.getTextFrame().getText()) || sprenrx.spr_u00A9_)
            && sprenrx.getTextFrame().getAutofitType() != TextAutofitType.NORMAL) {
            sprjhca sprjhca = new sprjhca();
            spralq spralq = new spralq();
            spraeca spraeca = new spraeca(sprenrx.getParent(), spralq, sprjhca);
            sprxbca sprxbcax = (sprxbca)sprenrx.getTextFrame();
            double a = sprxbcax.spr_u222B_;
            double ax = sprxbcax.spr_u2328_;
            double axx = sprxbcax.spr_u203C_;
            double axxx = sprxbcax.spr_u2030_;
            if (Double.isNaN(sprxbcax.spr_u222B_)) {
               a = 3.6;
            }

            if (Double.isNaN(sprxbcax.spr_u2328_)) {
               ax = 3.6;
            }

            if (Double.isNaN(sprxbcax.spr_u203C_)) {
               axx = 7.2;
            }

            if (Double.isNaN(sprxbcax.spr_u2030_)) {
               axxx = 7.2;
            }

            double d6 = a + ax;
            double d7 = axx + axxx;
            sprxbcax.spr_u2594__u3027_/* $VF was: spr▔〧 */(sprenrx, spraeca);
            sprnhca axxxx = sprxbcax.spr_u2326_;
            if (axxxx.spr_u21A1_.length > 0 && axxxx.spr_u21A1_[0].spr_u2019_ < 0.0F) {
               axxxx.spr_u21A1_[0].spr_u2019_ = 0.0F;
            }

            if (axxxx.spr_u232E__u2013_/* $VF was: spr⌮– */() + d6 > sprenrx.getHeight() + 1.0F) {
               sprphja = new sprphja((int)sprphja.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), (int)(axxxx.spr_u232E__u2013_/* $VF was: spr⌮– */() + d6));
            }

            if (sprenrx.spr_u00A9_ && axxxx.spr_u322D__u20DF__u2013_/* $VF was: spr㈭⃟– */() > shape.getWidth()) {
               sprphja = new sprphja((int)(axxxx.spr_u322D__u20DF__u2013_/* $VF was: spr㈭⃟– */() + d7), sprphja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */());
            }

            if (axxxx.spr_u232E__u2013_/* $VF was: spr⌮– */() > sprphja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */()) {
               sprphja.spr_u2581__u2539_/* $VF was: spr▁┹ */(axxxx.spr_u232E__u2013_/* $VF was: spr⌮– */() + (int)d6);
            }

            if (axxxx.spr_u322D__u20DF__u2013_/* $VF was: spr㈭⃟– */() > sprphja.spr_u222B__u00AC_/* $VF was: spr∫¬ */()
               && sprxbcax.spr_u00AC_ != VerticalTextType.EAST_ASIAN_VERTICAL
               && sprxbcax.spr_u00AC_ != VerticalTextType.VERTICAL) {
               sprphja.spr_u2339__u00AC_/* $VF was: spr⌹¬ */(axxxx.spr_u322D__u20DF__u2013_/* $VF was: spr㈭⃟– */() + (int)d7);
            }
         }
      }

      sprphja = shape.spr_u2339__u253F_/* $VF was: spr⌹┿ */(sprphja);
      if (shape.getEffectDag() != null && shape.getEffectDag().getOuterShadowEffect() != null) {
         OuterShadowEffect outershadoweffect = shape.getEffectDag().getOuterShadowEffect();
         float f5 = (float)outershadoweffect.getBlurRadius();
         float f6 = (float)outershadoweffect.getDistance();
         double d8 = (outershadoweffect.getDirection() + shape.getRotation()) * Math.PI / 180.0;
         float f7 = f6 * (float)Math.cos(d8);
         float a = f6 * (float)Math.sin(d8);
         float f8 = outershadoweffect.spr_u201D_;
         float ax = outershadoweffect.spr_u2031_;
         float f9 = shape.getWidth() * (f8 / 100.0F);
         float axx = shape.getHeight() * (ax / 100.0F);
         float f10 = shape.getLeft() - shape.getWidth() * (f8 / 100.0F - 1.0F) / 2.0F;
         float f3 = shape.getTop() - shape.getHeight() * (ax / 100.0F - 1.0F) / 2.0F;
         float f11 = 0.0F;
         float f4 = 0.0F;
         if (f10 - 0.4F * f5 + f7 < shape.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */()) {
            f11 = shape.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() - (f10 - 0.4F * f5 + f7);
            sprphja.spr_u2339__u00AC_/* $VF was: spr⌹¬ */(sprphja.spr_u222B__u00AC_/* $VF was: spr∫¬ */() + f11);
         }

         if (f3 - 0.4F * f5 + a < shape.spr_u3181_()) {
            f4 = shape.spr_u3181_() - (f3 - 0.4F * f5 + a);
            sprphja.spr_u2581__u2539_/* $VF was: spr▁┹ */(sprphja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() + f4);
         }

         if (f10 + f9 + 0.6F * f5 + f7 > shape.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + shape.getWidth()) {
            sprphja.spr_u2339__u00AC_/* $VF was: spr⌹¬ */(
               sprphja.spr_u222B__u00AC_/* $VF was: spr∫¬ */() + (f10 + f9 + 0.6F * f5 + f7) - (shape.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + shape.getWidth())
            );
         }

         if (f3 + axx + 0.6F * f5 + a > shape.spr_u3181_() + shape.getHeight()) {
            sprphja.spr_u2581__u2539_/* $VF was: spr▁┹ */(sprphja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() + (f3 + axx + 0.6F * f5 + a) - (shape.spr_u3181_() + shape.getHeight()));
         }

         shape.spr_u25A0__u253F_/* $VF was: spr■┿ */(shape.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + f11);
         shape.spr_u2514__u253F_/* $VF was: spr└┿ */(shape.spr_u3181_() + f4);
      }

      sprvkja sprvkja;
      (sprvkja = new sprvkja(
            (int)Math.ceil(sprphja.spr_u222B__u00AC_/* $VF was: spr∫¬ */() * 960.0F / 720.0F * j / 96.0),
            (int)Math.ceil(sprphja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() * 960.0F / 720.0F * j / 96.0),
            925707
         ))
         .spr_u215F__u2517_/* $VF was: spr⅟┗ */(96.0F, 96.0F);
      sprwsz sprwsz = new sprwsz((int)sprphja.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), (int)sprphja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */(), 96.0F, 96.0F, false);
      sprwsz.spr_u00A7_ = true;
      sprwsz.spr_u203C_ = true;
      boolean flag = false /* VF: Semaphore variable */;

      try {
         flag = true;
         sprgeja sprgeja = new sprgeja(-1.0F, -1.0F, sprphja.spr_u222B__u00AC_/* $VF was: spr∫¬ */() + 2.0F, sprphja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() + 2.0F);
         Object object = null;
         sprwsz.spr_u2513__u25A0_/* $VF was: spr┓■ */(sprgeja, null, new sprybba(sprmqja.spr_u2031_));
         sprjhca sprjhcax = new sprjhca();
         spralq spralqx = new spralq();
         spraeca spraeca = new spraeca(spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_uFE3B_.get(i), Shape.class).getParent(), spralqx, sprjhcax, sprwsz);
         shape.spr_u258E__u253F_/* $VF was: spr▎┿ */(sprwsz, spraeca);
         this.spr_u2122_.getPresentation().spr_u2526__u2155_/* $VF was: spr┦⅕ */();
         if (sprcxba.spr_u2031_ || sprcxba.spr_u203C_) {
            sprcxba.spr_u2546__u3028_/* $VF was: spr╆〨 */(sprwsz, this.spr_u2122_.getPresentation().spr_u2547__u2154_/* $VF was: spr╇⅔ */().spr_u252B__u25A0_/* $VF was: spr┫■ */(), 72.0F, true, sprphja);
         }

         sprcho sprcho = new sprcho(new sprolp());
         sprzyo sprzyo = new sprzyo(sprvkja);
         sprzyo.spr_u3020__u251A_/* $VF was: spr〠┚ */();
         sprzyo.spr_u2539__u2517_/* $VF was: spr┹┗ */();
         sprzyo.spr_u2583__u2517_/* $VF was: spr▃┗ */();
         sprwsz.spr_u2510__u25A1_/* $VF was: spr┐□ */().spr_u2595__u2508_/* $VF was: spr▕┈ */(this.spr_u2508__u2153_/* $VF was: spr┈⅓ */(sprwsz, sprvkja));
         sprcho.spr_u222B__u2519_/* $VF was: spr∫┙ */(sprwsz.spr_u2510__u25A1_/* $VF was: spr┐□ */(), sprzyo.spr_u201C__u2517_/* $VF was: spr“┗ */());
         sprzyo.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
         flag = false;
      } finally {
         if (flag) {
            if (sprwsz != null) {
               sprwsz.spr_u215D__u2122_/* $VF was: spr⅝™ */();
            }
         }
      }

      Shape shape2;
      if (sprwsz != null) {
         shape2 = shape;
         sprwsz.spr_u215D__u2122_/* $VF was: spr⅝™ */();
      } else {
         shape2 = shape;
      }

      shape2.setDrawIndicatedShape(false);
      if (!(shape instanceof sprenr) || !((sprenr)shape).spr_u00A9_) {
         shape.spr_u25A0__u253F_/* $VF was: spr■┿ */(afloat[0]);
         shape.spr_u2514__u253F_/* $VF was: spr└┿ */(afloat[1]);
         shape.setWidth(afloat[2]);
         shape.setHeight(afloat[3]);
      }

      if (shape instanceof sprmsca && shape.getLine() != null) {
         shape.getLine().spr_u00A7_ = d0;
      }

      return sprvkja;
   }

   public Shape spr_u2444__u2154_/* $VF was: spr⑄⅔ */(ShapeType shapetype) throws Exception {
      if (!sprmsca.spr_u00A9_.spr_u2444__u00A9_/* $VF was: spr⑄© */(shapetype)) {
         throw new DocumentEditException(
            new StringBuilder()
               .insert(0, sprged.spr_u2156__u201C_/* $VF was: spr⅖“ */("Rhxiit~eo&Hnzv~Rbv~&mgws~&}ii&Xiuh~eoii&hv~er`rc\u007f<;"))
               .append(shapetype)
               .toString()
         );
      } else {
         return this.spr_u2520__u2153_/* $VF was: spr┠⅓ */(
            "cxnSp",
            "<%1$s:nvCxnSpPr><%1$s:cNvPr id=\"0\" name=\"New connector\" /><%1$s:cNvCxnSpPr /><%1$s:nvPr /></%1$s:nvCxnSpPr><%1$s:spPr><%2$s:xfrm><%2$s:off x=\"0\" y=\"0\" /><%2$s:ext cx=\"914400\" cy=\"914400\" /></%2$s:xfrm><%2$s:prstGeom prst=\"line\"><%2$s:avLst /></%2$s:prstGeom></%1$s:spPr><%1$s:style><%2$s:lnRef idx=\"1\"><%2$s:schemeClr val=\"accent1\" /></%2$s:lnRef><%2$s:fillRef idx=\"0\"><%2$s:schemeClr val=\"accent1\" /></%2$s:fillRef><%2$s:effectRef idx=\"0\"><%2$s:schemeClr val=\"accent1\" /></%2$s:effectRef><%2$s:fontRef idx=\"minor\"><%2$s:schemeClr val=\"tx1\" /></%2$s:fontRef></%1$s:style>",
            shapetype
         );
      }
   }

   public void insertTable(int i, float f, float f1, Double[] adouble, Double[] adouble1) throws Exception {
      int[] aint1 = new int[1];
      boolean flag = true;
      aint1[0] = i;
      int[] a = aint1;
      this.spr_u00A9_ = this.spr_u2579__u2153_/* $VF was: spr╹⅓ */(a, f, f1, adouble, adouble1);
      i = aint1[0];
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void spr_u2046__u2153_/* $VF was: spr⁆⅓ */(sprzmz sprzmz, sprcjz sprcjz, sprfoz sprfoz) throws Exception {
      String s = "urn:oasis:names:tc:opendocument:xmlns:drawing:1.0";
      Iterator iterator = ((Iterable)this).iterator();

      while (iterator.hasNext()) {
         Shape a;
         if ((a = (Shape)iterator.next()) instanceof sprenr) {
            sprokz sprokz = sprfoz.spr_u2518__u2592_/* $VF was: spr┘▒ */(sprcmca.spr_u2156__u201C_/* $VF was: spr⅖“ */("6\u0013") + sprcjz.spr_u203B_++);
            sprokz.spr_u252A__u2593_/* $VF was: spr┪▓ */(sprsgz.spr_u00AE_);
            if (spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(a, sprenr.class).getShapeType() == ShapeType.RECTANGLE
               && !spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(a, sprenr.class).spr_u00B6_
               && a.getPlaceholder() == null) {
               sprypz sprypz = (sprypz)sprzmz.spr_u25A1__u253B_/* $VF was: spr□┻ */("rect", s);
               sprcjz.spr_u2583__u2594_/* $VF was: spr▃▔ */(a, sprypz);
               sprypz.spr_u222D__u2593_/* $VF was: spr∭▓ */().spr_u257D__u2595_/* $VF was: spr╽▕ */(sprokz);
               this.spr_u2449__u2154_/* $VF was: spr⑉⅔ */(sprypz.spr_u2514__u2544_/* $VF was: spr└╄ */(), a);
               spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(a, sprenr.class).spr_uFE3B__u253F_/* $VF was: spr︻┿ */(sprokz, sprcjz, sprypz);
            } else if (spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(a, sprenr.class).getShapeType() == ShapeType.ELLIPSE) {
               sprzhz sprzhz = (sprzhz)sprzmz.spr_u25A1__u253B_/* $VF was: spr□┻ */("ellipse", s);
               sprcjz.spr_u2583__u2594_/* $VF was: spr▃▔ */(a, sprzhz);
               sprzhz.spr_u222D__u2593_/* $VF was: spr∭▓ */().spr_u257D__u2595_/* $VF was: spr╽▕ */(sprokz);
               this.spr_u2449__u2154_/* $VF was: spr⑉⅔ */(sprzhz.spr_u2514__u2544_/* $VF was: spr└╄ */(), a);
               spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(a, sprenr.class).spr_uFE3B__u253F_/* $VF was: spr︻┿ */(sprokz, sprcjz, sprzhz);
            } else if (spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(a, sprenr.class).getShapeType() == ShapeType.RECTANGLE
                  && spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(a, sprenr.class).spr_u00B6_
               || a.getPlaceholder() != null
               || spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(a, sprenr.class).getShapeType() == ShapeType.NONE
                  && !""
                     .equals(
                        spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(a, sprenr.class).getTextFrame(), sprxbca.class)
                           .spr_u2531__u3180_/* $VF was: spr┱ㆀ */()
                     )) {
               sprjpz sprjpz = (sprjpz)sprzmz.spr_u25A1__u253B_/* $VF was: spr□┻ */("frame", s);
               sprcjz.spr_u2583__u2594_/* $VF was: spr▃▔ */(a, sprjpz);
               sprjpz.spr_u222D__u2593_/* $VF was: spr∭▓ */().spr_u2522__u2595_/* $VF was: spr┢▕ */(sprokz);
               sprokz.spr_u252A__u2593_/* $VF was: spr┪▓ */(sprsgz.spr_u201D_);
               this.spr_u2449__u2154_/* $VF was: spr⑉⅔ */(sprjpz.spr_u2514__u2544_/* $VF was: spr└╄ */(), a);
               sprokz.spr_u244A__u2593_/* $VF was: spr⑊▓ */();
               sprzkz sprzkz = (sprzkz)sprjpz.spr_u25A1__u253B_/* $VF was: spr□┻ */("text-box", s);
               if (!""
                  .equals(
                     spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(a, sprenr.class).getTextFrame(), sprxbca.class)
                        .spr_u2531__u3180_/* $VF was: spr┱ㆀ */()
                  )) {
                  spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(a, sprenr.class).getTextFrame(), sprxbca.class)
                     .spr_u222D__u3028_/* $VF was: spr∭〨 */(sprcjz, sprzkz, (sprfoz)sprokz.spr_u00A9__u253B_/* $VF was: spr©┻ */(), sprokz);
               }

               if (a.getPlaceholder() != null) {
                  sprjpz.spr_u258B__u2595_/* $VF was: spr▋▕ */(a.getPlaceholder().spr_u222C__u2156_/* $VF was: spr∬⅖ */());
                  sprjpz.spr_u2585__u253F_/* $VF was: spr▅┿ */(true);
                  sprokz.spr_u2582__u2592_/* $VF was: spr▂▒ */().spr_u257C__u2594_/* $VF was: spr╼▔ */(false);
                  sprokz.spr_u2582__u2592_/* $VF was: spr▂▒ */().spr_u00AE__u2594_/* $VF was: spr®▔ */(false);
               } else {
                  sprokz.spr_u2582__u2592_/* $VF was: spr▂▒ */().spr_u253F__u2593_/* $VF was: spr┿▓ */(sprjjz.spr_u201C_);
                  sprokz.spr_u2582__u2592_/* $VF was: spr▂▒ */().spr_u2556__u254B_/* $VF was: spr╖╋ */().spr_u250C__u2594_/* $VF was: spr┌▔ */(sprsqz.spr_u2020_);
               }
            } else if (spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(a, sprenr.class).getShapeType() == ShapeType.LINE) {
               sprtqz sprtqz = (sprtqz)sprzmz.spr_u25A1__u253B_/* $VF was: spr□┻ */("line", s);
               sprcjz.spr_u2583__u2594_/* $VF was: spr▃▔ */(a, sprtqz);
               sprtqz.spr_u222D__u2593_/* $VF was: spr∭▓ */().spr_u257D__u2595_/* $VF was: spr╽▕ */(sprokz);
               sprtqz.spr_u2543__u2594_/* $VF was: spr╃▔ */().spr_u2535__u252D_/* $VF was: spr┵┭ */(a.getLeft());
               sprtqz.spr_u2543__u2594_/* $VF was: spr╃▔ */().spr_u232B__u252C_/* $VF was: spr⌫┬ */(a.getTop());
               sprtqz.spr_u2543__u2594_/* $VF was: spr╃▔ */().spr_u2590__u252C_/* $VF was: spr▐┬ */(a.getLeft() + a.getWidth());
               sprtqz.spr_u2543__u2594_/* $VF was: spr╃▔ */().spr_u2550__u252C_/* $VF was: spr═┬ */(a.getTop() + a.getHeight());
               spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(a, sprenr.class).spr_uFE3B__u253F_/* $VF was: spr︻┿ */(sprokz, sprcjz, sprtqz);
            } else if (spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(a, sprenr.class).getShapeType() == ShapeType.CUSTOM) {
               sprblz sprblz = (sprblz)sprzmz.spr_u25A1__u253B_/* $VF was: spr□┻ */("custom-shape", s);
               sprcjz.spr_u2583__u2594_/* $VF was: spr▃▔ */(a, sprblz);
               sprblz.spr_u222D__u2593_/* $VF was: spr∭▓ */().spr_u257D__u2595_/* $VF was: spr╽▕ */(sprokz);
               this.spr_u2449__u2154_/* $VF was: spr⑉⅔ */(sprblz.spr_u2514__u2544_/* $VF was: spr└╄ */(), a);
               spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(a, sprenr.class).spr_uFE3B__u253F_/* $VF was: spr︻┿ */(sprokz, sprcjz, sprblz);
               ((sprepr)(Object)spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(a, sprenr.class).getLocking()).spr_u252C__u253E_/* $VF was: spr┬┾ */(sprblz);
               sprokz.spr_u2582__u2592_/* $VF was: spr▂▒ */().spr_u00AE__u2594_/* $VF was: spr®▔ */(false);
            } else {
               sprzmz sprzmzx;
               if ((sprzmzx = new sprooz().spr_u2517__u2592_/* $VF was: spr┗▒ */(spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(a, sprenr.class).getShapeType(), sprzmz)) != null) {
                  sprblz ax = (sprblz)sprzmz.spr_u25A1__u253B_/* $VF was: spr□┻ */("custom-shape", s);
                  sprcjz.spr_u2583__u2594_/* $VF was: spr▃▔ */(a, ax);
                  ax.spr_u222D__u2593_/* $VF was: spr∭▓ */().spr_u257D__u2595_/* $VF was: spr╽▕ */(sprokz);
                  this.spr_u2449__u2154_/* $VF was: spr⑉⅔ */(ax.spr_u2514__u2544_/* $VF was: spr└╄ */(), a);
                  spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(a, sprenr.class).spr_uFE3B__u253F_/* $VF was: spr︻┿ */(sprokz, sprcjz, ax);
                  sprokz.spr_u2582__u2592_/* $VF was: spr▂▒ */().spr_u00AE__u2594_/* $VF was: spr®▔ */(false);
                  ax.spr_u2554__u253B_/* $VF was: spr╔┻ */(sprzmzx);
               }
            }
         } else if (!(a instanceof sprmsca)) {
            if (a instanceof SlidePicture) {
               sprokz sprokzx = sprfoz.spr_u2518__u2592_/* $VF was: spr┘▒ */(
                  new StringBuilder().insert(0, sprcmca.spr_u2156__u201C_/* $VF was: spr⅖“ */("6\u0013")).append(sprcjz.spr_u203B_++).toString()
               );
               sprokzx.spr_u252A__u2593_/* $VF was: spr┪▓ */(sprsgz.spr_u00AE_);
               sprjpz sprjpzx = (sprjpz)sprzmz.spr_u25A1__u253B_/* $VF was: spr□┻ */("frame", s);
               this.spr_u2449__u2154_/* $VF was: spr⑉⅔ */(sprjpzx.spr_u2514__u2544_/* $VF was: spr└╄ */(), a);
               sprjpzx.spr_u222D__u2593_/* $VF was: spr∭▓ */().spr_u257D__u2595_/* $VF was: spr╽▕ */(sprokzx);
               sprokzx.spr_u244A__u2593_/* $VF was: spr⑊▓ */();
               ((spryhz)sprjpzx.spr_u25A1__u253B_/* $VF was: spr□┻ */("image", s))
                  .spr_u21A1__u2594_/* $VF was: spr↡▔ */(
                     sprcjz.spr_u2533__u2594_/* $VF was: spr┳▔ */(
                        spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(
                           spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(a, SlidePicture.class).getPictureFill().getPicture().getEmbedImage(), sprrar.class
                        )
                     )
                  );
            } else if (a instanceof GroupShape && spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(a, GroupShape.class).getShapes() != null) {
               sprbjz sprbjz = (sprbjz)sprzmz.spr_u25A1__u253B_/* $VF was: spr□┻ */("g", s);
               spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(a, GroupShape.class).getShapes().spr_u2046__u2153_/* $VF was: spr⁆⅓ */(sprbjz, sprcjz, sprfoz);
            }
         } else {
            sprokz ax = sprfoz.spr_u2518__u2592_/* $VF was: spr┘▒ */(new StringBuilder().insert(0, sprged.spr_u2156__u201C_/* $VF was: spr⅖“ */("ai")).append(sprcjz.spr_u203B_++).toString());
            ax.spr_u252A__u2593_/* $VF was: spr┪▓ */(sprsgz.spr_u00AE_);
            sprmsca sprmsca = (sprmsca)a;
            sprmjz sprmjz = (sprmjz)sprzmz.spr_u25A1__u253B_/* $VF was: spr□┻ */("connector", s);
            sprcjz.spr_u2583__u2594_/* $VF was: spr▃▔ */(a, sprmjz);
            sprmjz.spr_u222D__u2593_/* $VF was: spr∭▓ */().spr_u257D__u2595_/* $VF was: spr╽▕ */(ax);
            sprmsca sprmscax;
            switch (sprkoba.spr_u2026_[sprmsca.getShapeType().ordinal()]) {
               case 17:
               case 18:
               case 25:
               case 26:

                  sprmjz.spr_u00B6__u25A0_/* $VF was: spr¶■ */(sprqnz.spr_u2018_);
               default:
                  sprmscax = sprmsca;
                  break;
               case 19:
               case 20:
                  sprmjz.spr_u00B6__u25A0_/* $VF was: spr¶■ */(sprqnz.spr_u203C_);
                  sprmscax = sprmsca;
                  break;
               case 21:
               case 22:
               case 23:
               case 24:
                  sprmjz.spr_u00B6__u25A0_/* $VF was: spr¶■ */(sprqnz.spr_u2031_);
                  sprmscax = sprmsca;
            }

            if (sprmscax.spr_u203C_ != null) {
               sprmjz.spr_u2023__u2595_/* $VF was: spr‣▕ */(sprcjz.spr_u322E__u20DE__u2594_/* $VF was: spr㈮⃞▔ */(sprmsca.spr_u203C_));
               sprmjz.spr_u2446__u25A0_/* $VF was: spr⑆■ */(sprmsca.spr_u2031_);
            }

            if (sprmsca.spr_u201D_ != null) {
               sprmjz.spr_u25CD__u2595_/* $VF was: spr◍▕ */(sprcjz.spr_u322E__u20DE__u2594_/* $VF was: spr㈮⃞▔ */(sprmsca.spr_u201D_));
               sprmjz.spr_u25A7__u2595_/* $VF was: spr▧▕ */(sprmsca.spr_u00AE_);
            }

            sprmjz.spr_u2543__u2594_/* $VF was: spr╃▔ */().spr_u2535__u252D_/* $VF was: spr┵┭ */(a.getLeft());
            sprmjz.spr_u2543__u2594_/* $VF was: spr╃▔ */().spr_u232B__u252C_/* $VF was: spr⌫┬ */(a.getTop());
            sprmjz.spr_u2543__u2594_/* $VF was: spr╃▔ */().spr_u2590__u252C_/* $VF was: spr▐┬ */(a.getLeft() + a.getWidth());
            sprmjz.spr_u2543__u2594_/* $VF was: spr╃▔ */().spr_u2550__u252C_/* $VF was: spr═┬ */(a.getTop() + a.getHeight());
            sprmsca.spr_uFE3B__u253F_/* $VF was: spr︻┿ */(ax, sprcjz, sprmjz);
         }
      }
   }

   public IAutoShape appendShape(ShapeType shapetype, Point2D point2d, Point2D point2d1) {
      sprsuja sprsujal = sprsuja.spr_u2550__u232E__uFEFF__u2014_/* $VF was: spr═⌮﻿— */(point2d);
      sprsuja sprsujax = sprsuja.spr_u2550__u232E__uFEFF__u2014_/* $VF was: spr═⌮﻿— */(point2d1);
      int i = 0;
      int j = 0;
      float a = sprsujax.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() - sprsujal.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */();
      float ax = sprsujax.spr_u3181_() - sprsujal.spr_u3181_();
      float axx = sprsujal.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */();
      float f3 = sprsujal.spr_u3181_();
      if (a < 0.0F) {
         i = 1;
         a = -a;
         axx = sprsujax.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */();
      }

      if (ax < 0.0F) {
         j = 1;
         ax = -ax;
         f3 = sprsujax.spr_u3181_();
      }

      sprenr sprenr = null;

      ShapeList shapelist1;
      label19: {
         try {
            sprenr = (sprenr)this.spr_u250A__u2153_/* $VF was: spr┊⅓ */(shapetype);
         } catch (Exception exception) {
            shapelist1 = this;
            exception.printStackTrace();
            break label19;
         }

         shapelist1 = this;
      }

      int axxx = shapelist1.spr_u253E__u2153_/* $VF was: spr┾⅓ */(sprenr);
      sprenr.setFrame(new GraphicFrame(axx, f3, a, ax, i != 0, j != 0, 0.0F));
      return sprenr;
   }

   public IOleObject appendOleObject(String s, byte[] abyte, sprgeja sprgeja) throws Exception {
      return this.spr_u251B__u2153_/* $VF was: spr┛⅓ */(
         sprgeja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), sprgeja.spr_u3181_(), sprgeja.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), sprgeja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */(), s, abyte, -1
      );
   }

   public void spr_u252D__u2153_/* $VF was: spr┭⅓ */(int i, String s, sprgeja sprgeja) throws Exception {
      this.spr_u222E__u2154_/* $VF was: spr∮⅔ */(i, s, sprgeja, false);
   }

   public IVideo appendVideoMedia(String s, Rectangle2D rectangle2d, boolean i) throws Exception {
      return this.spr_uFEFF__u2014__u2154_/* $VF was: spr﻿—⅔ */(s, sprgeja.spr_u2595__u232E__uFEFF__u2014_/* $VF was: spr▕⌮﻿— */(rectangle2d), (boolean)i);
   }

   public sprdgca spr_u2579__u2153_/* $VF was: spr╹⅓ */(int[] aint, float f, float f1, Double[] adouble, Double[] adouble1) throws Exception {
      if (adouble == null) {
         throw new NullPointerException(sprged.spr_u2156__u201C_/* $VF was: spr⅖“ */("etjnkuQrbonh"));
      }

      if (adouble1 == null) {
         throw new IllegalArgumentException(sprcmca.spr_u2156__u201C_/* $VF was: spr⅖“ */("#\u000e&)4\b6\t%\u0012"));
      }

      if (adouble.length != 0 && adouble1.length != 0) {
         double d0 = 0.0;
         double d1 = 0.0;

         int a;
         for (int k = a = 0; k < adouble.length; k = a) {
            if (!(adouble[a] > 0.0)) {
               throw new DocumentEditException(sprcmca.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0012\u000e=\u0014<\u000fq\u001b4\u0013>O"));
            }

            Double d3 = adouble[a];
            a++;
            d0 += d3;
         }

         for (int j = a = 0; j < adouble1.length; j = a) {
            if (!(adouble1[a] > 0.0)) {
               throw new DocumentEditException(sprged.spr_u2156__u201C_/* $VF was: spr⅖“ */("Ttqh&acii5"));
            }

            Double d2 = adouble1[a];
            a++;
            d1 += d2;
         }

         String s1 = this.spr_u2023_.spr_uFE3B_.spr_u25A0__u250E_/* $VF was: spr■┎ */();
         String ax = "http://schemas.openxmlformats.org/drawingml/2006/main";
         sprhfr axx;
         sprhfr sprhfrx = axx = this.spr_u2023_.spr_uFE3B_.spr_u25A1__u253B_/* $VF was: spr□┻ */("graphicFrame", s1);
         Object[] aobject = new Object[2];
         boolean flag = true;
         aobject[0] = this.spr_u2023_.spr_uFE3B_.spr_u233E__u253B_/* $VF was: spr⌾┻ */(s1);
         aobject[1] = this.spr_u2023_.spr_uFE3B_.spr_u233E__u253B_/* $VF was: spr⌾┻ */(ax);
         sprhfrx.spr_u252A__u253B_/* $VF was: spr┪┻ */(
            String.format(
               "<%1$s:nvGraphicFramePr><%1$s:cNvPr id=\"0\" name=\"New Table\" /><%1$s:cNvGraphicFramePr><%2$s:graphicFrameLocks noGrp=\"1\" /></%1$s:cNvGraphicFramePr><%1$s:nvPr /></%1$s:nvGraphicFramePr><%1$s:xfrm><%2$s:off x=\"0\" y=\"0\" /><%2$s:ext cx=\"6096000\" cy=\"370840\" /></%1$s:xfrm><%2$s:graphic><%2$s:graphicData uri=\"htt%1$s://schemas.openxmlformats.org/drawingml/2006/table\"><%2$s:tbl><%2$s:tblPr firstRow=\"1\" bandRow=\"1\" /><%2$s:tblGrid><%2$s:gridCol w=\"6096000\" /></%2$s:tblGrid><%2$s:tr h=\"370840\"><%2$s:tc><%2$s:txBody><%2$s:bodyPr /><%2$s:lstStyle /><%2$s:p><%2$s:endParaRPr dirty=\"0\" /></%2$s:p></%2$s:txBody><%2$s:tcPr /></%2$s:tc></%2$s:tr></%2$s:tbl></%2$s:graphicData></%2$s:graphic>",
               aobject
            )
         );
         axx.spr_u2515__u253B_/* $VF was: spr┕┻ */();
         axx.spr_u215B__u253A_/* $VF was: spr⅛┺ */();
         sprdgca sprdgca = (sprdgca)spr_u322B__u20E1__u3028_/* $VF was: spr㈫⃡〨 */(this.spr_u2023_.getSlide(), axx, null);
         sprdgca sprdgcax;
         if (aint[0] < 0) {
            sprdgcax = sprdgca;
            aint[0] = this.spr_u253E__u2153_/* $VF was: spr┾⅓ */(sprdgca);
         } else {
            this.spr_u2542__u2539_/* $VF was: spr╂┹ */(aint[0], sprdgca);
            sprdgcax = sprdgca;
         }

         sprdgcax.setFrame(new GraphicFrame(f, f1, (float)d0, (float)d1, false, false, 0.0F));
         sprdgca.spr_u00B6__u2154_/* $VF was: spr¶⅔ */(adouble, adouble1);
         sprdgca.spr_u253E__u253F_/* $VF was: spr┾┿ */(this.spr_u2023_.getSlide().spr_u232B__u2153_/* $VF was: spr⌫⅓ */());
         sprdgca.spr_u2019_ = this.spr_u2122_.getPresentation().spr_u2547__u2154_/* $VF was: spr╇⅔ */().spr_u233B_.spr_u00B6_;
         if (!sprlzia.spr_u2026_.equals(sprdgca.spr_u2019_)) {
            sprdgca.spr_u00A7_ = this.spr_u2122_.getPresentation().spr_u2547__u2154_/* $VF was: spr╇⅔ */().spr_u233B_.spr_u233A__u3028_/* $VF was: spr⌺〨 */(sprdgca.spr_u2019_);
         }

         return sprdgca;
      } else {
         throw new DocumentEditException(sprged.spr_u2156__u201C_/* $VF was: spr⅖“ */("Go&wczuo&th~&iil&zh\u007f&th~&xiwsvh5"));
      }
   }

   public int spr_u2158__u2153_/* $VF was: spr⅘⅓ */(ShapeType shapetype, float f, float f1, float f2, float f3) throws Exception {
      Shape a;
      int i = this.spr_u253E__u2153_/* $VF was: spr┾⅓ */(a = this.spr_u2444__u2154_/* $VF was: spr⑄⅔ */(shapetype));
      a.setFrame(new GraphicFrame(f, f1, f2, f3, false, false, 0.0F));
      return i;
   }

   public Shape spr_u2595__u2153_/* $VF was: spr▕⅓ */(ActiveSlide activeslide, sprhfr sprhfr, sprtyba sprtyba) throws Exception {
      Shape shape = spr_u322B__u20E1__u3028_/* $VF was: spr㈫⃡〨 */(activeslide, sprhfr, sprtyba);
      this.spr_u253E__u2153_/* $VF was: spr┾⅓ */(shape);
      return shape;
   }

   public void insertOleObject(int i, String s, byte[] abyte, sprgeja sprgeja) throws Exception {
      this.spr_u251B__u2153_/* $VF was: spr┛⅓ */(
         sprgeja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), sprgeja.spr_u3181_(), sprgeja.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), sprgeja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */(), s, abyte, i
      );
   }

   public Shape spr_u2520__u2153_/* $VF was: spr┠⅓ */(String s, String s1, ShapeType shapetype) throws Exception {
      String s2 = this.spr_u2023_.spr_uFE3B_.spr_u25A0__u250E_/* $VF was: spr■┎ */();
      String a = "http://schemas.openxmlformats.org/drawingml/2006/main";
      sprhfr ax;
      sprhfr sprhfrx = ax = this.spr_u2023_.spr_uFE3B_.spr_u25A1__u253B_/* $VF was: spr□┻ */(s, s2);
      Object[] aobject = new Object[2];
      boolean flag = true;
      aobject[0] = this.spr_u2023_.spr_uFE3B_.spr_u233E__u253B_/* $VF was: spr⌾┻ */(s2);
      aobject[1] = this.spr_u2023_.spr_uFE3B_.spr_u233E__u253B_/* $VF was: spr⌾┻ */(a);
      sprhfrx.spr_u252A__u253B_/* $VF was: spr┪┻ */(String.format(s1, aobject));
      ax.spr_u2515__u253B_/* $VF was: spr┕┻ */();
      ax.spr_u215B__u253A_/* $VF was: spr⅛┺ */();
      ShapeNode axx = (ShapeNode)spr_u322B__u20E1__u3028_/* $VF was: spr㈫⃡〨 */(this.spr_u2023_.getSlide(), ax, null);
      axx.spr_u2447__u253F_/* $VF was: spr⑇┿ */(new GraphicFrame(0.0F, 0.0F, 100.0F, 100.0F, false, false, 0.0F));
      axx.setShapeType(shapetype);
      axx.spr_u253E__u253F_/* $VF was: spr┾┿ */(this.spr_u2023_.getSlide().spr_u232B__u2153_/* $VF was: spr⌫⅓ */());
      return axx;
   }

   public IShape appendShapeConnector(ShapeType shapetype, Rectangle2D rectangle2d) throws Exception {
      return this.spr_u2534__u2153_/* $VF was: spr┴⅓ */(shapetype, sprgeja.spr_u2595__u232E__uFEFF__u2014_/* $VF was: spr▕⌮﻿— */(rectangle2d));
   }

   public void insertAudioMedia(int i, String s, float f, float f1, boolean j) throws Exception {
      if (j) {
         sprgfja sprgfja = new sprgfja(s, 3, 1, 1);

         try {
            if (sprgfja == null) {
               throw new NullPointerException(sprcmca.spr_u2156__u201C_/* $VF was: spr⅖“ */("7\b=\u0004\u0001\u0000%\t"));
            }

            this.spr_u21C7__u2154_/* $VF was: spr⇇⅔ */(f, f1, this.spr_u2022_, this.spr_u2022_, sprgfja, i);
            sprgfja.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
         } finally {
            if (sprgfja != null) {
               sprgfja.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
            }
         }
      } else {
         this.spr_u322F__u20E0__u2153_/* $VF was: spr㈯⃠⅓ */(f, f1, this.spr_u2022_, this.spr_u2022_, s, i);
      }
   }

   public IAudio appendAudioMedia(String s, Rectangle2D rectangle2d) throws Exception {
      return this.spr_u252B__u2153_/* $VF was: spr┫⅓ */(s, sprgeja.spr_u2595__u232E__uFEFF__u2014_/* $VF was: spr▕⌮﻿— */(rectangle2d));
   }

   public IChart appendChart(ChartType charttype, Rectangle2D rectangle2d, boolean i) throws Exception {
      return this.spr_u25A4__u2153_/* $VF was: spr▤⅓ */(charttype, sprgeja.spr_u2595__u232E__uFEFF__u2014_/* $VF was: spr▕⌮﻿— */(rectangle2d), (boolean)i);
   }

   public void spr_u00AC__u2154_/* $VF was: spr¬⅔ */(int i, ShapeType shapetype, sprgeja sprgeja) throws Exception {
      Shape a = this.spr_u250A__u2153_/* $VF was: spr┊⅓ */(shapetype);
      this.spr_u2542__u2539_/* $VF was: spr╂┹ */(i, a);
      a.setFrame(
         new GraphicFrame(
            sprgeja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(),
            sprgeja.spr_u3181_(),
            sprgeja.spr_u222B__u00AC_/* $VF was: spr∫¬ */(),
            sprgeja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */(),
            false,
            false,
            0.0F
         )
      );
   }

   public IChart spr_u2030__u2154_/* $VF was: spr‰⅔ */(ChartType charttype, sprgeja sprgeja) throws Exception {
      return this.spr_u25A4__u2153_/* $VF was: spr▤⅓ */(charttype, sprgeja, true);
   }

   public IOleObject appendOleObject(String s, byte[] abyte, Rectangle2D rectangle2d) throws Exception {
      return this.appendOleObject(s, abyte, sprgeja.spr_u2595__u232E__uFEFF__u2014_/* $VF was: spr▕⌮﻿— */(rectangle2d));
   }

   public static void spr_u2120__u3028_/* $VF was: spr℠〨 */(float[] afloat, Shape shape, sprsuja sprsuja) {
      if (shape.getFrame().isFlipX()) {
         float a;
         float f7 = a = sprsuja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */();
         float ax = f7 + (f7 - afloat[0]);
         float axx = a - (afloat[2] - a);
         afloat[0] = axx;
         afloat[2] = ax;
      }

      if (shape.getFrame().isFlipY()) {
         float f5;
         float f6 = f5 = sprsuja.spr_u3181_();
         float a = f6 + (f6 - afloat[1]);
         float ax = f5 - (afloat[3] - f5);
         afloat[1] = ax;
         afloat[3] = a;
      }
   }

   public IOleObject spr_u2587__u2153_/* $VF was: spr▇⅓ */(String s, sprpdja sprpdja, sprgeja sprgeja) throws Exception {
      return this.spr_u251B__u2153_/* $VF was: spr┛⅓ */(
         sprgeja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(),
         sprgeja.spr_u3181_(),
         sprgeja.spr_u222B__u00AC_/* $VF was: spr∫¬ */(),
         sprgeja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */(),
         s,
         sprpdja.spr_u2157__uFE3B_/* $VF was: spr⅗︻ */(),
         -1
      );
   }

   public sprdgca spr_u224B__u2153_/* $VF was: spr≋⅓ */(int i, float f, float f1, sprdgca sprdgca) throws Exception {
      String s = this.spr_u2023_.spr_uFE3B_.spr_u25A0__u250E_/* $VF was: spr■┎ */();
      String a = "http://schemas.openxmlformats.org/drawingml/2006/main";
      sprhfr ax;
      sprhfr sprhfrx = ax = this.spr_u2023_.spr_uFE3B_.spr_u25A1__u253B_/* $VF was: spr□┻ */("graphicFrame", s);
      sprhfrx.spr_u252A__u253B_/* $VF was: spr┪┻ */(sprdgca.spr_uFE3B_.spr_u2449__u253B_/* $VF was: spr⑉┻ */());
      sprhfrx.spr_u2515__u253B_/* $VF was: spr┕┻ */();
      sprhfrx.spr_u215B__u253A_/* $VF was: spr⅛┺ */();
      sprdgca sprdgcax = (sprdgca)spr_u322B__u20E1__u3028_/* $VF was: spr㈫⃡〨 */(this.spr_u2023_.getSlide(), ax, null);

      int axx;
      int axxx;
      for (int j1 = axx = 0; j1 < sprdgca.getColumnsList().getCount(); j1 = ++axx) {
         for (j1 = axxx = 0; j1 < sprdgca.getTableRows().getCount(); j1 = ++axxx) {
            int axxxx;
            if (sprdgcax.get(axx, axxx).getTextFrame() != null) {
               for (j1 = axxxx = 0; j1 < sprdgcax.get(axx, axxx).getTextFrame().getParagraphs().getCount(); j1 = ++axxxx) {
                  ParagraphEx paragraphex = sprdgcax.get(axx, axxx).getTextFrame().getParagraphs().get(axxxx);
                  ParagraphEx axxxxx = sprdgca.get(axx, axxx).getTextFrame().getParagraphs().get(axxxx);
                  j1 = 0;
                  paragraphex.spr_u258B__u2155_/* $VF was: spr▋⅕ */(axxxxx);

                  for (int axxxxxx = 0; j1 < paragraphex.getTextRanges().getCount() && axxxxxx < axxxxx.getTextRanges().getCount(); j1 = axxxxxx) {
                     paragraphex.getTextRanges().get(axxxxxx).spr_u2578__u2156_/* $VF was: spr╸⅖ */(axxxxx.getTextRanges().get(axxxxxx++));
                  }
               }
            }
         }
      }

      if (i < 0) {
         this.spr_u253E__u2153_/* $VF was: spr┾⅓ */(sprdgcax);
         sprdgcax = sprdgcax;
      } else {
         this.spr_u2542__u2539_/* $VF was: spr╂┹ */(i, sprdgcax);
         sprdgcax = sprdgcax;
      }

      sprdgcax.setFrame(
         new GraphicFrame(
            f,
            f1,
            sprdgcax.getWidth(),
            sprdgcax.getHeight(),
            sprdgcax.spr_u00AE__u2540_/* $VF was: spr®╀ */().isFlipX(),
            sprdgcax.spr_u00AE__u2540_/* $VF was: spr®╀ */().isFlipY(),
            sprdgcax.getRotation()
         )
      );
      sprdgcax.spr_u253E__u253F_/* $VF was: spr┾┿ */(this.spr_u2023_.getSlide().spr_u232B__u2153_/* $VF was: spr⌫⅓ */());
      return sprdgcax;
   }

   public void insertEmbedImage(int i, ShapeType shapetype, Rectangle2D rectangle2d, IImageData iimagedata) throws Exception {
      this.spr_u203C__u2154_/* $VF was: spr‼⅔ */(i, shapetype, sprgeja.spr_u2595__u232E__uFEFF__u2014_/* $VF was: spr▕⌮﻿— */(rectangle2d), iimagedata);
   }

   public void spr_u2555__u2153_/* $VF was: spr╕⅓ */(int i, String s, sprpdja sprpdja, Rectangle2D rectangle2d) throws Exception {
      this.spr_u25A6__u2153_/* $VF was: spr▦⅓ */(i, s, sprpdja, sprgeja.spr_u2595__u232E__uFEFF__u2014_/* $VF was: spr▕⌮﻿— */(rectangle2d));
   }

   public IEmbedImage spr_u222C__u2153_/* $VF was: spr∬⅓ */(ShapeType shapetype, spreen spreen, sprgeja sprgeja) throws Exception {
      IImageData a = this.spr_u2122_.getPresentation().getImages().spr_u222E__u3004_/* $VF was: spr∮〄 */(spreen, this.spr_u2122_.getPresentation().getImages().spr_u2122_.spr_u2595__uFEFF__u2014_);
      Shape shape = this.spr_uFE3C__u2153_/* $VF was: spr︼⅓ */(shapetype, spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(a, sprrar.class));
      int ax = this.spr_u253E__u2153_/* $VF was: spr┾⅓ */(shape);
      shape.setFrame(
         new GraphicFrame(
            sprgeja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(),
            sprgeja.spr_u3181_(),
            sprgeja.spr_u222B__u00AC_/* $VF was: spr∫¬ */(),
            sprgeja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */(),
            false,
            false,
            0.0F
         )
      );
      return spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(shape, IEmbedImage.class);
   }

   public IShape[] toArray() {
      return (Shape[])sprovja.spr_u2509__u2444__uFEFF__u2014_/* $VF was: spr┉⑄﻿— */((ArrayList)sprwvn.spr_u233C__u2510_/* $VF was: spr⌼┐ */(this.spr_uFE3B_), Shape.class);
   }

   public IAudio spr_u2013__u2154_/* $VF was: spr–⅔ */(String s, sprgeja sprgeja, boolean i) throws Exception {
      if (i) {
         sprgfja sprgfja = new sprgfja(s, 3, 1, 1);

         try {
            if (sprgfja == null) {
               throw new NullPointerException(sprged.spr_u2156__u201C_/* $VF was: spr⅖“ */("`rj~Vzrs"));
            }

            sprhjca sprhjca = this.spr_u21C7__u2154_/* $VF was: spr⇇⅔ */(
               sprgeja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), sprgeja.spr_u3181_(), sprgeja.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), sprgeja.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), sprgfja, -1
            );
            sprgfja.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
            return sprhjca;
         } finally {
            if (sprgfja != null) {
               sprgfja.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
            }
         }
      } else {
         return this.spr_u322F__u20E0__u2153_/* $VF was: spr㈯⃠⅓ */(
            sprgeja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), sprgeja.spr_u3181_(), sprgeja.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), sprgeja.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), s, -1
         );
      }
   }

   public IEmbedImage appendEmbedImage(ShapeType shapetype, IImageData iimagedata, Rectangle2D rectangle2d) throws Exception {
      return this.spr_u232D__u2154_/* $VF was: spr⌭⅔ */(shapetype, iimagedata, sprgeja.spr_u2595__u232E__uFEFF__u2014_/* $VF was: spr▕⌮﻿— */(rectangle2d));
   }

   public void zOrder(int i, IShape ishape) throws DocumentEditException {
      if (i < 0 || i >= this.getCount()) {
         throw new DocumentEditException(sprcmca.spr_u2156__u201C_/* $VF was: spr⅖“ */("(?\u00054\u0019q\u000e$\u0015q\u000e7A#\u0000?\u00064O"));
      }

      if (spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(ishape, Shape.class).spr_u00AC_ != this) {
         throw new DocumentEditException(sprged.spr_u2156__u201C_/* $VF was: spr⅖“ */("Br`}cicue~&xiwj~eooth5"));
      }

      int a;
      if ((a = this.spr_uFE3B_.indexOf(ishape)) < 0) {
         throw new DocumentEditException(sprcmca.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0012\u0000?A?\u000e%A#\u0004<\u000e'\u0004q\u00129\u0000!\u0004\"O"));
      }

      if (i != a) {
         synchronized (this.spr_uFE3B_.getSyncRoot()) {
            int ax;
            if (i < a) {
               for (int j1 = ax = a; j1 > i; j1 = ax) {
                  int k1 = ax;
                  this.spr_uFE3B_.set(ax--, this.spr_uFE3B_.get(k1 - 1));
               }
            } else {
               for (int l = ax = a; l < i; l = ax) {
                  int i1 = ax;
                  this.spr_uFE3B_.set(ax++, this.spr_uFE3B_.get(i1 + 1));
               }
            }

            this.spr_uFE3B_.set(i, ishape);
         }
      }
   }

   public IAudio spr_u252B__u2153_/* $VF was: spr┫⅓ */(String s, sprgeja sprgeja) throws Exception {
      return this.spr_u2013__u2154_/* $VF was: spr–⅔ */(s, sprgeja, false);
   }

   public void remove(IShape ishape) {
      int a;
      if ((a = this.spr_uFE3B_.indexOf(ishape)) >= 0) {
         this.removeAt(a);
      }
   }

   public IAudio appendAudioMedia(String s, Rectangle2D rectangle2d, boolean i) throws Exception {
      return this.spr_u2013__u2154_/* $VF was: spr–⅔ */(s, sprgeja.spr_u2595__u232E__uFEFF__u2014_/* $VF was: spr▕⌮﻿— */(rectangle2d), (boolean)i);
   }

   public void insertChart(int i, ChartType charttype, Rectangle2D rectangle2d, boolean j) throws Exception {
      this.spr_u3181__u2153_/* $VF was: sprㆁ⅓ */(i, charttype, sprgeja.spr_u2595__u232E__uFEFF__u2014_/* $VF was: spr▕⌮﻿— */(rectangle2d), (boolean)j);
   }

   public sprhjca spr_u322F__u20E0__u2153_/* $VF was: spr㈯⃠⅓ */(float f, float f1, float f2, float f3, String s, int i) throws Exception {
      if (this.spr_u2122_ == null) {
         return null;
      }

      String s1 = this.spr_u2023_.spr_uFE3B_.spr_u25A0__u250E_/* $VF was: spr■┎ */();
      String a = "http://schemas.openxmlformats.org/drawingml/2006/main";
      sprhfr ax;
      sprhfr sprhfrx = ax = this.spr_u2023_.spr_uFE3B_.spr_u25A1__u253B_/* $VF was: spr□┻ */("pic", s1);
      Object[] aobject = new Object[2];
      boolean flag = true;
      aobject[0] = this.spr_u2023_.spr_uFE3B_.spr_u233E__u253B_/* $VF was: spr⌾┻ */(s1);
      aobject[1] = this.spr_u2023_.spr_uFE3B_.spr_u233E__u253B_/* $VF was: spr⌾┻ */(a);
      sprhfrx.spr_u252A__u253B_/* $VF was: spr┪┻ */(
         String.format(
            "<%1$s:nvPicPr><%1$s:cNvPr id=\"0\" name=\"New Audio\" /><%1$s:cNvPicPr> <%2$s:picLocks noRot=\"1\" noChangeAspect=\"1\" /> </%1$s:cNvPicPr><%1$s:nvPr /></%1$s:nvPicPr><%1$s:blipFill><%2$s:blip /><%2$s:stretch><%2$s:fillRect /></%2$s:stretch></%1$s:blipFill><%1$s:spPr><%2$s:xfrm><%2$s:off x=\"0\" y=\"0\" /><%2$s:ext cx=\"914400\" cy=\"914400\" /></%2$s:xfrm><%2$s:prstGeom prst=\"rect\"/><%2$s:ln></%2$s:ln></%1$s:spPr>",
            aobject
         )
      );
      ax.spr_u2515__u253B_/* $VF was: spr┕┻ */();
      ax.spr_u215B__u253A_/* $VF was: spr⅛┺ */();
      sprhfr axx = ax.spr_u2120__u253A_/* $VF was: spr℠┺ */("nvPicPr", s1).spr_u2120__u253A_/* $VF was: spr℠┺ */("nvPr", s1);
      axx.spr_u25A1__u253B_/* $VF was: spr□┻ */("audioFile", a);
      sprhjca axxx = (sprhjca)spr_u322B__u20E1__u3028_/* $VF was: spr㈫⃡〨 */(this.spr_u2023_.getSlide(), ax, null);
      axxx.spr_u253E__u253F_/* $VF was: spr┾┿ */(this.spr_u2023_.getSlide().spr_u232B__u2153_/* $VF was: spr⌫⅓ */());
      axxx.spr_u25D0__u3028_/* $VF was: spr◐〨 */();
      sprhjca sprhjcax;
      if (i == -1) {
         sprhjcax = axxx;
         this.spr_u253E__u2153_/* $VF was: spr┾⅓ */(axxx);
      } else {
         this.spr_u2542__u2539_/* $VF was: spr╂┹ */(i, axxx);
         sprhjcax = axxx;
      }

      sprhjcax.setFrame(new GraphicFrame(f, f1, f2, f3, false, false, 0.0F));
      axxx.setFileName(s);
      return axxx;
   }

   public int spr_u253E__u2153_/* $VF was: spr┾⅓ */(Shape shape) {
      shape.spr_u00AC_ = (ShapeCollection)this;
      int a = sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(this.spr_uFE3B_, shape);
      shape.spr_u2476__u253F_/* $VF was: spr⑶┿ */();
      return a;
   }

   public IAudio appendAudioMedia(Rectangle2D rectangle2d) throws Exception {
      return this.spr_u2023__u2154_/* $VF was: spr‣⅔ */(sprgeja.spr_u2595__u232E__uFEFF__u2014_/* $VF was: spr▕⌮﻿— */(rectangle2d));
   }

   public IChart spr_u25A4__u2153_/* $VF was: spr▤⅓ */(ChartType charttype, sprgeja sprgeja, boolean i) throws Exception {
      return this.spr_u252E__u2153_/* $VF was: spr┮⅓ */(
         charttype,
         sprgeja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(),
         sprgeja.spr_u3181_(),
         sprgeja.spr_u222B__u00AC_/* $VF was: spr∫¬ */(),
         sprgeja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */(),
         -1,
         (boolean)i
      );
   }

   public IVideo appendVideoMedia(InputStream inputstream, Rectangle2D rectangle2d) throws Exception {
      return this.spr_u25A5__u2153_/* $VF was: spr▥⅓ */(spreen.spr_u2591__u2501_/* $VF was: spr░━ */(inputstream), sprgeja.spr_u2595__u232E__uFEFF__u2014_/* $VF was: spr▕⌮﻿— */(rectangle2d));
   }

   public void spr_u3181__u2153_/* $VF was: sprㆁ⅓ */(int i, ChartType charttype, sprgeja sprgeja, boolean j) throws Exception {
      this.spr_uFEFF__u2014_ = this.spr_u252E__u2153_/* $VF was: spr┮⅓ */(
         charttype,
         sprgeja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(),
         sprgeja.spr_u3181_(),
         sprgeja.spr_u222B__u00AC_/* $VF was: spr∫¬ */(),
         sprgeja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */(),
         i,
         (boolean)j
      );
   }

   public IAudio spr_u2440__u2153_/* $VF was: spr⑀⅓ */(spreen spreen, float f, float f1) throws Exception {
      return this.spr_u21C7__u2154_/* $VF was: spr⇇⅔ */(f, f1, this.spr_u2022_, this.spr_u2022_, spreen, -1);
   }

   public IAudio appendAudioMedia(String s, float f, float f1) throws Exception {
      return this.appendAudioMedia(s, f, f1, false);
   }

   public ShapeList() {
      this.spr_u2023_ = null;
      this.spr_u2122_ = null;
      this.spr_uFE3B_ = new sprwvn();
   }

   public void insertVideoMedia(int i, String s, Rectangle2D rectangle2d) throws Exception {
      this.spr_u2155__u2153_/* $VF was: spr⅕⅓ */(i, s, sprgeja.spr_u2595__u232E__uFEFF__u2014_/* $VF was: spr▕⌮﻿— */(rectangle2d));
   }

   public IAudio spr_u2023__u2154_/* $VF was: spr‣⅔ */(sprgeja sprgeja) throws Exception {
      return this.spr_u233E__u2153_/* $VF was: spr⌾⅓ */(
         sprgeja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), sprgeja.spr_u3181_(), sprgeja.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), sprgeja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */(), -1
      );
   }

   public int getCount() {
      return this.spr_uFE3B_.size();
   }

   public Shape spr_u222D__u2153_/* $VF was: spr∭⅓ */(ActiveSlide activeslide, sprrvaa sprrvaa, boolean i, sprgoca sprgoca) throws Exception {
      Shape shape = null;
      Shape shape1 = null;
      Shape shape2 = null;
      Shape shape3 = null;
      Shape shape4 = null;
      if (sprrvaa instanceof sprksaa) {
         int j = 0;
         sprksaa a;
         sprksaa sprksaax = a = (sprksaa)sprrvaa;
         sprvqaa ax = sprksaax.spr_u215E__u25A4_/* $VF was: spr⅞▤ */();
         sprgvaa sprgvaa = sprksaax.spr_u2582__u2520_/* $VF was: spr▂┠ */().spr_u201D__u253C_/* $VF was: spr”┼ */();
         if (ax != null) {
            j = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(ax.spr_u25A5__u251F_/* $VF was: spr▥┟ */().spr_u2447__u00A9_/* $VF was: spr⑇© */(261), sprtqaa.class) != null ? 1 : 0;
         }

         label119: {
            if (a.spr_u2046__u258B_/* $VF was: spr⁆▋ */() != 0) {
               label116: {
                  if (a.spr_u25CF__u258A_/* $VF was: spr●▊ */() != null && a.spr_u25CF__u258A_/* $VF was: spr●▊ */().spr_u21C6__u258B_/* $VF was: spr⇆▋ */() != null) {
                     label112: {
                        try {
                           shape = new sprkcca((ShapeCollection)this, a, sprgoca);
                        } catch (Exception exception4) {
                           shape1 = shape;
                           spraqaa.spr_u232C__u25A4_/* $VF was: spr⌬▤ */(exception4);
                           break label112;
                        }

                        shape1 = shape;
                     }

                     label107: {
                        label106:
                        if (shape1 == null) {
                           try {
                              shape = new sprzwba((ShapeCollection)this, a, sprgoca);
                           } catch (Exception exception3) {
                              spraqaa.spr_u232C__u25A4_/* $VF was: spr⌬▤ */(exception3);
                              break label106;
                           }

                           shape2 = shape;
                           break label107;
                        }

                        shape2 = shape;
                     }

                     label100:
                     if (shape2 == null) {
                        try {
                           shape = new sprhjca((ShapeCollection)this, a, sprgoca);
                        } catch (Exception exception2) {
                           spraqaa.spr_u232C__u25A4_/* $VF was: spr⌬▤ */(exception2);
                           break label100;
                        }

                        shape3 = shape;
                        break label116;
                     }
                  }

                  shape3 = shape;
               }

               if (shape3 == null) {
                  shape4 = shape = new SlidePicture((ShapeCollection)this, a, sprgoca);
                  break label119;
               }
            } else if (sprgvaa == sprgvaa.spr_u2018_ && j != 0) {
               shape = new SlidePicture((ShapeCollection)this, a, sprgoca);
            }

            shape4 = shape;
         }

         if (shape4 == null) {
            if (sprgvaa.spr_u2026_.spr_u2540_/* $VF was: spr╀ */() == sprgvaa.spr_u2540_/* $VF was: spr╀ */()) {
               shape = new sprmsca((ShapeCollection)this, a, sprgoca);
            } else if (sprgvaa.spr_u00A9_.spr_u2540_/* $VF was: spr╀ */() == sprgvaa.spr_u2540_/* $VF was: spr╀ */()
               || sprgvaa.spr_u2031_.spr_u2540_/* $VF was: spr╀ */() == sprgvaa.spr_u2540_/* $VF was: spr╀ */()
               || sprgvaa.spr_u2018_.spr_u2540_/* $VF was: spr╀ */() == sprgvaa.spr_u2540_/* $VF was: spr╀ */()) {
               shape = new sprenr((ShapeCollection)this, a, sprgoca);
            } else if (sprgvaa.spr_u00B6_.spr_u2540_/* $VF was: spr╀ */() == sprgvaa.spr_u2540_/* $VF was: spr╀ */()) {
               shape = new sprenr((ShapeCollection)this, a, sprgoca);
            } else if (sprgvaa.spr_u2019_.spr_u2540_/* $VF was: spr╀ */() == sprgvaa.spr_u2540_/* $VF was: spr╀ */()) {
               if (ax != null && ax.spr_u25A5__u251F_/* $VF was: spr▥┟ */().spr_u215F__u00AC_/* $VF was: spr⅟¬ */(325)) {
                  try {
                     shape = new sprenr((ShapeCollection)this, a, sprgoca);
                  } catch (Exception exception1) {
                     spraqaa.spr_u232C__u25A4_/* $VF was: spr⌬▤ */(exception1);
                     shape = new Shape((ShapeCollection)this, a, sprgoca);
                  }
               } else {
                  shape = new Shape((ShapeCollection)this, a, sprgoca);
               }
            } else if (sprgvaa.spr_u2540_/* $VF was: spr╀ */() >= sprubba.spr_u253F__uFEFF__u2014_.spr_u2540_/* $VF was: spr╀ */()
               && sprgvaa.spr_u2540_/* $VF was: spr╀ */() <= sprubba.spr_u250B_.spr_u2540_/* $VF was: spr╀ */()) {
               shape = new sprmsca((ShapeCollection)this, a, sprgoca);
            } else {
               try {
                  shape = new sprenr((ShapeCollection)this, a, sprgoca);
               } catch (Exception exception) {
                  spraqaa.spr_u232C__u25A4_/* $VF was: spr⌬▤ */(exception);
                  shape = new Shape((ShapeCollection)this, a, sprgoca);
               }
            }
         }
      } else if (sprrvaa instanceof sprpoaa) {
         sprpoaa sprpoaa = (sprpoaa)sprrvaa;

         try {
            return new sprdgca((ShapeCollection)this, sprpoaa, sprgoca);
         } catch (Exception exception5) {
            spraqaa.spr_u232C__u25A4_/* $VF was: spr⌬▤ */(exception5);
            GroupShape groupshape;
            if ((groupshape = new GroupShape((ShapeCollection)this, sprpoaa, sprgoca)).getShapes().getCount() > 0) {
               return groupshape;
            }
         }
      }

      return shape;
   }

   public ISmartArt appendSmartArt(float f, float f1, float f2, float f3, SmartArtLayoutType smartartlayouttype) throws Exception {
      return this.spr_u252A__u2153_/* $VF was: spr┪⅓ */(f, f1, f2, f3, smartartlayouttype, -1);
   }

   public IAutoShape appendFreeformShape(List<Point2D> list) throws Exception {
      if (list.size() < 3) {
         return null;
      }

      double d0 = ((Point2D)list.get(0)).getX();
      double d1 = ((Point2D)list.get(0)).getY();
      double d2 = ((Point2D)list.get(0)).getX();
      double d3 = ((Point2D)list.get(0)).getY();
      sprwvn sprwvn = new sprwvn();

      int a;
      for (int k = a = 1; k < list.size(); k = ++a) {
         Point2D ax;
         if ((ax = (Point2D)list.get(a)).getX() < d0) {
            d0 = ax.getX();
         }

         if (ax.getX() > d2) {
            d2 = ax.getX();
         }

         if (ax.getY() < d1) {
            d1 = ax.getY();
         }

         if (ax.getY() > d3) {
            d3 = ax.getY();
         }
      }

      for (int j = a = 0; j < list.size(); j = a) {
         Point2D point2d1 = (Point2D)list.get(a);
         int[] aint = new int[2];
         boolean flag1 = true;
         aint[0] = (int)(point2d1.getX() - d0) * 12700;
         int l = (int)(point2d1.getY() - d1) * 12700;
         a++;
         aint[1] = l;
         sprwvn.add(aint);
      }

      sprgeja sprgeja = new sprgeja((float)d0, (float)d1, (float)(d2 - d0), (float)(d3 - d1));
      sprenr sprenr = (sprenr)this.spr_u2103__u2153_/* $VF was: spr℃⅓ */(ShapeType.CUSTOM, sprgeja);
      sprsjca sprsjca = new sprsjca(sprwvn, (long)sprgeja.spr_u222B__u00AC_/* $VF was: spr∫¬ */() * 12700L, (long)sprgeja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() * 12700L);
      sprepr sprepr = sprenr.spr_u257C__u2026_/* $VF was: spr╼… */();
      sprsjca[] asprsjca = new sprsjca[1];
      boolean flag = true;
      asprsjca[0] = sprsjca;
      sprepr.spr_u2022_ = asprsjca;
      sprenr.spr_u257C__u2026_/* $VF was: spr╼… */().spr_uFE3B_ = ShapeType.CUSTOM;
      return sprenr;
   }

   public IEmbedImage appendEmbedImage(ShapeType shapetype, InputStream inputstream, Rectangle2D rectangle2d) throws Exception {
      return this.spr_u222C__u2153_/* $VF was: spr∬⅓ */(shapetype, spreen.spr_u2591__u2501_/* $VF was: spr░━ */(inputstream), sprgeja.spr_u2595__u232E__uFEFF__u2014_/* $VF was: spr▕⌮﻿— */(rectangle2d));
   }

   public IAutoShape appendShape(ShapeType shapetype, Rectangle2D rectangle2d) throws Exception {
      return this.spr_u2103__u2153_/* $VF was: spr℃⅓ */(shapetype, sprgeja.spr_u2595__u232E__uFEFF__u2014_/* $VF was: spr▕⌮﻿— */(rectangle2d));
   }

   public void spr_u2449__u2153_/* $VF was: spr⑉⅓ */(int i, sprgeja sprgeja) throws Exception {
      this.spr_u233E__u2153_/* $VF was: spr⌾⅓ */(
         sprgeja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), sprgeja.spr_u3181_(), sprgeja.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), sprgeja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */(), i
      );
   }

   public sprhjca spr_u233E__u2153_/* $VF was: spr⌾⅓ */(float f, float f1, float f2, float f3, int i) throws Exception {
      if (this.spr_u2122_ == null) {
         return null;
      }

      String s = this.spr_u2023_.spr_uFE3B_.spr_u25A0__u250E_/* $VF was: spr■┎ */();
      String a = "http://schemas.openxmlformats.org/drawingml/2006/main";
      sprhfr ax;
      sprhfr sprhfrx = ax = this.spr_u2023_.spr_uFE3B_.spr_u25A1__u253B_/* $VF was: spr□┻ */("pic", s);
      Object[] aobject = new Object[2];
      boolean flag = true;
      aobject[0] = this.spr_u2023_.spr_uFE3B_.spr_u233E__u253B_/* $VF was: spr⌾┻ */(s);
      aobject[1] = this.spr_u2023_.spr_uFE3B_.spr_u233E__u253B_/* $VF was: spr⌾┻ */(a);
      sprhfrx.spr_u252A__u253B_/* $VF was: spr┪┻ */(
         sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(
            "<%1$s:nvPicPr><%1$s:cNvPr id=\"0\" name=\"New Audio\" /><%1$s:cNvPicPr> <%2$s:picLocks noRot=\"1\" noChangeAspect=\"1\" /> </%1$s:cNvPicPr><%1$s:nvPr /></%1$s:nvPicPr><%1$s:blipFill><%2$s:blip /><%2$s:stretch><%2$s:fillRect /></%2$s:stretch></%1$s:blipFill><%1$s:spPr><%2$s:xfrm><%2$s:off x=\"0\" y=\"0\" /><%2$s:ext cx=\"914400\" cy=\"914400\" /></%2$s:xfrm><%2$s:prstGeom prst=\"rect\"/><%2$s:ln></%2$s:ln></%1$s:spPr>",
            aobject
         )
      );
      ax.spr_u2515__u253B_/* $VF was: spr┕┻ */();
      ax.spr_u215B__u253A_/* $VF was: spr⅛┺ */();
      sprhfr axx = ax.spr_u2120__u253A_/* $VF was: spr℠┺ */("nvPicPr", s).spr_u2120__u253A_/* $VF was: spr℠┺ */("nvPr", s).spr_u25A1__u253B_/* $VF was: spr□┻ */("audioCd", a);
      axx.spr_u25A1__u253B_/* $VF was: spr□┻ */("st", a);
      axx.spr_u25A1__u253B_/* $VF was: spr□┻ */("end", a);
      sprhjca axxx = (sprhjca)spr_u322B__u20E1__u3028_/* $VF was: spr㈫⃡〨 */(this.spr_u2023_.getSlide(), ax, null);
      axxx.spr_u253E__u253F_/* $VF was: spr┾┿ */(this.spr_u2023_.getSlide().spr_u232B__u2153_/* $VF was: spr⌫⅓ */());
      axxx.spr_u25D0__u3028_/* $VF was: spr◐〨 */();
      sprhjca sprhjcax;
      if (i == -1) {
         sprhjcax = axxx;
         this.spr_u253E__u2153_/* $VF was: spr┾⅓ */(axxx);
      } else {
         this.spr_u2542__u2539_/* $VF was: spr╂┹ */(i, axxx);
         sprhjcax = axxx;
      }

      sprhjcax.setFrame(new GraphicFrame(f, f1, f2, f3, false, false, 0.0F));
      return axxx;
   }

   public IShape get(int i) {
      return (Shape)this.spr_uFE3B_.get(i);
   }

   public IOleObject spr_u215A__u3028_/* $VF was: spr⅚〨 */(String s, sprpdja sprpdja, Rectangle2D rectangle2d) throws Exception {
      return this.spr_u2587__u2153_/* $VF was: spr▇⅓ */(s, sprpdja, sprgeja.spr_u2595__u232E__uFEFF__u2014_/* $VF was: spr▕⌮﻿— */(rectangle2d));
   }

   public static sprqgp spr_u25A2__u253F_/* $VF was: spr▢┿ */(GraphicFrame graphicframe) {
      sprqgp sprqgp = new sprqgp();
      float f1 = graphicframe.isFlipX() ? -1.0F : 1.0F;
      float f2;
      GraphicFrame graphicframe1;
      if (graphicframe.isFlipY()) {
         f2 = -1.0F;
         graphicframe1 = graphicframe;
      } else {
         f2 = 1.0F;
         graphicframe1 = graphicframe;
      }

      float f;
      GraphicFrame graphicframe2;
      if (graphicframe1.isFlipX()) {
         f = graphicframe.getCenterX() * 2.0F;
         graphicframe2 = graphicframe;
      } else {
         f = 0.0F;
         graphicframe2 = graphicframe;
      }

      sprqgp = new sprqgp(f1, 0.0F, 0.0F, f2, f, graphicframe2.isFlipY() ? graphicframe.getCenterY() * 2.0F : 0.0F);
      sprqgp sprqgpx = sprqgp;
      if (!Float.isNaN(graphicframe.getRotation())) {
         sprqgpx.spr_u250D__u2520_/* $VF was: spr┍┠ */(
            graphicframe.isFlipX() ^ graphicframe.isFlipY() ? -graphicframe.getRotation() : graphicframe.getRotation(),
            new sprsuja(graphicframe.getCenterX(), graphicframe.getCenterY()),
            0
         );
      }

      return sprqgpx;
   }

   public Shape spr_u2557__u2153_/* $VF was: spr╗⅓ */(ActiveSlide activeslide, sprrvaa sprrvaa, sprgoca sprgoca) throws Exception {
      boolean i = this.spr_u2122_ instanceof GroupShape;
      Shape a;
      if ((a = this.spr_u222D__u2153_/* $VF was: spr∭⅓ */(activeslide, sprrvaa, (boolean)i, sprgoca)) != null) {
         this.spr_u253E__u2153_/* $VF was: spr┾⅓ */(a);
      }

      return a;
   }

   public IVideo spr_u25A5__u2153_/* $VF was: spr▥⅓ */(spreen spreen, sprgeja sprgeja) throws Exception {
      sprzwba a;
      (a = this.spr_u21AE__u2154_/* $VF was: spr↮⅔ */(
            sprgeja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), sprgeja.spr_u3181_(), sprgeja.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), sprgeja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */(), "", -1
         ))
         .setPlayMode(VideoPlayMode.ON_CLICK);
      VideoData videodata = ((Shape)this.getParent()).getParent().spr_u222F__u2026_/* $VF was: spr∯… */().spr_u250D__u2155_/* $VF was: spr┍⅕ */().spr_u2580__u3004_/* $VF was: spr▀〄 */(spreen);
      a.setEmbeddedVideoData(videodata);
      return a;
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static float spr_u2122__u3028_/* $VF was: spr™〨 */(Shape shape) {
      if (shape.getLine() != null && !Double.isNaN(shape.getLine().spr_u00A7_)) {
         LineEndWidth lineendwidth = LineEndWidth.NONE;
         LineEndWidth lineendwidth1 = LineEndWidth.NONE;
         float f = 1.3333334F;
         double a;
         if (Double.isNaN(a = shape.getLine().spr_u00A7_) || a < 2.0) {
            a = 2.0;
         }

         if (shape.getLine().getLineEndType().getValue() > LineEndType.NONE.getValue()) {
            lineendwidth = shape.getLine().getLineEndWidth();
         }

         if (shape.getLine().getLineBeginType().getValue() > LineEndType.NONE.getValue()) {
            lineendwidth1 = shape.getLine().getLineBeginWidth();
         }

         LineEndWidth lineendwidth2 = lineendwidth.getValue() > lineendwidth1.getValue() ? lineendwidth : lineendwidth1;
         switch (sprkoba.spr_u203C_[lineendwidth2.ordinal()]) {
            case 1:

               return (float)(a * f * 2.0);
            case 2:
            case 3:
               return (float)(a * f * 3.0);
            case 4:
               return (float)(a * f * 5.0);
            default:
               return (float)a;
         }
      } else {
         return 0.0F;
      }
   }

   public void insertAudioMedia(int i, Rectangle2D rectangle2d) throws Exception {
      this.spr_u2449__u2153_/* $VF was: spr⑉⅓ */(i, sprgeja.spr_u2595__u232E__uFEFF__u2014_/* $VF was: spr▕⌮﻿— */(rectangle2d));
   }

   public int spr_u3027__u2153_/* $VF was: spr〧⅓ */(ShapeType shapetype, IImageData iimagedata, sprgeja sprgeja) throws Exception {
      Shape shape = this.spr_uFE3C__u2153_/* $VF was: spr︼⅓ */(shapetype, spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(iimagedata, sprrar.class));
      int a = this.spr_u253E__u2153_/* $VF was: spr┾⅓ */(shape);
      shape.setFrame(
         new GraphicFrame(
            sprgeja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(),
            sprgeja.spr_u3181_(),
            sprgeja.spr_u222B__u00AC_/* $VF was: spr∫¬ */(),
            sprgeja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */(),
            false,
            false,
            0.0F
         )
      );
      return a;
   }

   public void spr_u2449__u2154_/* $VF was: spr⑉⅔ */(sprdlz sprdlz, Shape shape) {
      sprdlz.spr_u25A0__u253F_/* $VF was: spr■┿ */(shape.getLeft());
      sprdlz.spr_u2514__u253F_/* $VF was: spr└┿ */(shape.getTop());
      sprdlz.spr_u2339__u00AC_/* $VF was: spr⌹¬ */(shape.getWidth());
      sprdlz.spr_u2581__u2539_/* $VF was: spr▁┹ */(shape.getHeight());
   }

   public IChart createChart(IChart ichart, Rectangle2D rectangle2d, int i) throws Exception {
      return this.spr_u2578__u2153_/* $VF was: spr╸⅓ */(ichart, sprgeja.spr_u2595__u232E__uFEFF__u2014_/* $VF was: spr▕⌮﻿— */(rectangle2d), i);
   }

   public void spr_u2446__u2154_/* $VF was: spr⑆⅔ */(int i, ShapeType shapetype, sprgeja sprgeja) throws Exception {
      Shape a = this.spr_u2444__u2154_/* $VF was: spr⑄⅔ */(shapetype);
      this.spr_u2542__u2539_/* $VF was: spr╂┹ */(i, a);
      a.setFrame(
         new GraphicFrame(
            sprgeja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(),
            sprgeja.spr_u3181_(),
            sprgeja.spr_u222B__u00AC_/* $VF was: spr∫¬ */(),
            sprgeja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */(),
            false,
            false,
            0.0F
         )
      );
   }

   public void spr_u222E__u2154_/* $VF was: spr∮⅔ */(int i, String s, sprgeja sprgeja, boolean j) throws Exception {
      if (j) {
         sprgfja sprgfja = new sprgfja(s, 3, 1, 1);

         try {
            if (sprgfja == null) {
               throw new NullPointerException(sprged.spr_u2156__u201C_/* $VF was: spr⅖“ */("`rj~Vzrs"));
            }

            this.spr_u21C7__u2154_/* $VF was: spr⇇⅔ */(
               sprgeja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), sprgeja.spr_u3181_(), sprgeja.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), sprgeja.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), sprgfja, i
            );
            sprgfja.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
         } finally {
            if (sprgfja != null) {
               sprgfja.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
            }
         }
      } else {
         this.spr_u322F__u20E0__u2153_/* $VF was: spr㈯⃠⅓ */(
            sprgeja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), sprgeja.spr_u3181_(), sprgeja.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), sprgeja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */(), s, i
         );
      }
   }

      public static com.spire.presentation.packages.sprsuja spr_u224C__u2154_(com.spire.presentation.packages.sprsuja arg0, com.spire.presentation.packages.sprsuja arg1, double arg2) {
      double recoveredValue0 = (arg2 * 3.141592653589793D);
      double recoveredValue1 = (recoveredValue0 / 180.0D);
      double recoveredValue2 = recoveredValue1;
      float recoveredValue3 = ((com.spire.presentation.packages.sprsuja)(arg1)).spr_u2546__uFEFF__u2014_();
      float recoveredValue4 = ((com.spire.presentation.packages.sprsuja)(arg0)).spr_u2546__uFEFF__u2014_();
      float recoveredValue5 = (recoveredValue3 - recoveredValue4);
      double recoveredValue6 = (double)(recoveredValue5);
      double recoveredValue7 = java.lang.Math.cos((double)(recoveredValue2));
      double recoveredValue8 = (recoveredValue6 * recoveredValue7);
      float recoveredValue9 = ((com.spire.presentation.packages.sprsuja)(arg1)).spr_u3181_();
      float recoveredValue10 = ((com.spire.presentation.packages.sprsuja)(arg0)).spr_u3181_();
      float recoveredValue11 = (recoveredValue9 - recoveredValue10);
      double recoveredValue12 = (double)(recoveredValue11);
      double recoveredValue13 = java.lang.Math.sin((double)(recoveredValue2));
      double recoveredValue14 = (recoveredValue12 * recoveredValue13);
      double recoveredValue15 = (recoveredValue8 + recoveredValue14);
      float recoveredValue16 = ((com.spire.presentation.packages.sprsuja)(arg0)).spr_u2546__uFEFF__u2014_();
      double recoveredValue17 = (double)(recoveredValue16);
      double recoveredValue18 = (recoveredValue15 + recoveredValue17);
      double recoveredValue19 = recoveredValue18;
      float recoveredValue20 = ((com.spire.presentation.packages.sprsuja)(arg1)).spr_u2546__uFEFF__u2014_();
      float recoveredValue21 = ((com.spire.presentation.packages.sprsuja)(arg0)).spr_u2546__uFEFF__u2014_();
      float recoveredValue22 = (recoveredValue20 - recoveredValue21);
      float recoveredValue23 = -(recoveredValue22);
      double recoveredValue24 = (double)(recoveredValue23);
      double recoveredValue25 = java.lang.Math.sin((double)(recoveredValue2));
      double recoveredValue26 = (recoveredValue24 * recoveredValue25);
      float recoveredValue27 = ((com.spire.presentation.packages.sprsuja)(arg1)).spr_u3181_();
      float recoveredValue28 = ((com.spire.presentation.packages.sprsuja)(arg0)).spr_u3181_();
      float recoveredValue29 = (recoveredValue27 - recoveredValue28);
      double recoveredValue30 = (double)(recoveredValue29);
      double recoveredValue31 = java.lang.Math.cos((double)(recoveredValue2));
      double recoveredValue32 = (recoveredValue30 * recoveredValue31);
      double recoveredValue33 = (recoveredValue26 + recoveredValue32);
      float recoveredValue34 = ((com.spire.presentation.packages.sprsuja)(arg0)).spr_u3181_();
      double recoveredValue35 = (double)(recoveredValue34);
      double recoveredValue36 = (recoveredValue33 + recoveredValue35);
      double recoveredValue37 = recoveredValue36;
      com.spire.presentation.packages.sprsuja recoveredValue41 = new com.spire.presentation.packages.sprsuja((float)(((float)(recoveredValue19))), (float)(((float)(recoveredValue37))));
      return (com.spire.presentation.packages.sprsuja)(recoveredValue41);
   }


   public static float[] spr_u2503__u2153_/* $VF was: spr┃⅓ */(float[] afloat) {
      float a = afloat[0];
      float f1 = afloat[0];

      int ax;
      for (int j = ax = 1; j < afloat.length; j = ++ax) {
         if (afloat[ax] < a) {
            a = afloat[ax];
         }

         if (afloat[ax] > f1) {
            f1 = afloat[ax];
         }
      }

      float[] afloat1 = new float[2];
      boolean flag = true;
      afloat1[0] = a;
      afloat1[1] = f1;
      return afloat1;
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      public void spr_u2542__u2153_(com.spire.presentation.packages.sprzmz arg0, com.spire.presentation.packages.sprcjz arg1) throws java.lang.Exception {
      com.spire.presentation.packages.sprnxga recoveredValue0 = ((com.spire.presentation.packages.sprzmz)(arg0)).spr_u25CF__u253A_();
      java.util.Iterator recoveredValue1 = ((java.lang.Iterable)(recoveredValue0)).iterator();
      java.util.Iterator recoveredValue2 = recoveredValue1;
      looprecoveredValue3: while (true) {
         java.util.Iterator recoveredValue4 = (java.util.Iterator)(recoveredValue2);
         looprecoveredValue5: while (true) {
            boolean recoveredValue6 = ((java.util.Iterator)(recoveredValue4)).hasNext();
            if ((recoveredValue6 ? 1 : 0) == 0) {
               return;
            } else {
               java.lang.Object recoveredValue7 = ((java.util.Iterator)(recoveredValue2)).next();
               com.spire.presentation.packages.sprkgr recoveredValue8 = (com.spire.presentation.packages.sprkgr)((java.lang.Object)(recoveredValue7));
               com.spire.presentation.packages.sprkgr recoveredValue9 = recoveredValue8;
               int recoveredValue10 = 0;
               boolean recoveredValue11 = ((java.lang.Object)(recoveredValue9) instanceof com.spire.presentation.packages.sprypz);
               if ((recoveredValue11 ? 1 : 0) == 0) {
                  boolean recoveredValue12 = ((java.lang.Object)(recoveredValue9) instanceof com.spire.presentation.packages.sprzhz);
                  if ((recoveredValue12 ? 1 : 0) == 0) {
                     boolean recoveredValue13 = ((java.lang.Object)(recoveredValue9) instanceof com.spire.presentation.packages.sprglz);
                     if ((recoveredValue13 ? 1 : 0) == 0) {
                        boolean recoveredValue14 = ((java.lang.Object)(recoveredValue9) instanceof com.spire.presentation.packages.sprjpz);
                        if ((recoveredValue14 ? 1 : 0) == 0) {
                           boolean recoveredValue15 = ((java.lang.Object)(recoveredValue9) instanceof com.spire.presentation.packages.sprtqz);
                           if ((recoveredValue15 ? 1 : 0) == 0) {
                              boolean recoveredValue16 = ((java.lang.Object)(recoveredValue9) instanceof com.spire.presentation.packages.sprboz);
                              if ((recoveredValue16 ? 1 : 0) == 0) {
                                 boolean recoveredValue17 = ((java.lang.Object)(recoveredValue9) instanceof com.spire.presentation.packages.sprgqz);
                                 if ((recoveredValue17 ? 1 : 0) == 0) {
                                    boolean recoveredValue18 = ((java.lang.Object)(recoveredValue9) instanceof com.spire.presentation.packages.sprblz);
                                    if ((recoveredValue18 ? 1 : 0) == 0) {
                                       boolean recoveredValue19 = ((java.lang.Object)(recoveredValue9) instanceof com.spire.presentation.packages.sprmjz);
                                       if ((recoveredValue19 ? 1 : 0) == 0) {
                                          boolean recoveredValue20 = ((java.lang.Object)(recoveredValue9) instanceof com.spire.presentation.packages.sprbjz);
                                          if ((recoveredValue20 ? 1 : 0) == 0) {
                                             continue looprecoveredValue3;
                                          } else {
                                             com.spire.presentation.packages.sprbjz recoveredValue21 = (com.spire.presentation.packages.sprbjz)((java.lang.Object)(recoveredValue9));
                                             com.spire.presentation.packages.sprbjz recoveredValue22 = recoveredValue21;
                                             ((com.spire.presentation.collections.ShapeList)(this)).spr_u2542__u2153_((com.spire.presentation.packages.sprzmz)(recoveredValue22), (com.spire.presentation.packages.sprcjz)(arg1));
                                             java.util.Iterator recoveredValue23 = (java.util.Iterator)(recoveredValue2);
                                             recoveredValue4 = recoveredValue23;
                                             continue looprecoveredValue5;
                                          }
                                       } else {
                                          com.spire.presentation.packages.sprmjz recoveredValue24 = (com.spire.presentation.packages.sprmjz)((java.lang.Object)(recoveredValue9));
                                          com.spire.presentation.packages.sprmjz recoveredValue25 = recoveredValue24;
                                          int[] recoveredValue26 = com.spire.presentation.packages.sprkoba.spr_u2031_;
                                          com.spire.presentation.packages.sprqnz recoveredValue27 = ((com.spire.presentation.packages.sprmjz)(recoveredValue25)).spr_u233B__u2595_();
                                          int recoveredValue28 = ((com.spire.presentation.packages.sprqnz)(recoveredValue27)).ordinal();
                                          int recoveredValue29 = recoveredValue26[recoveredValue28];
                                          switch ((int)(recoveredValue29)) {
                                             case 1: {
                                             com.spire.presentation.ShapeType recoveredValue30 = com.spire.presentation.ShapeType.BENT_CONNECTOR_3;
                                             com.spire.presentation.ShapeType recoveredValue31 = (com.spire.presentation.ShapeType)(recoveredValue30);
                                             looprecoveredValue32: while (true) {
                                                if (0 != 0) {
                                                   com.spire.presentation.ShapeType recoveredValue33 = (com.spire.presentation.ShapeType)(recoveredValue31);
                                                   recoveredValue31 = recoveredValue33;
                                                   continue looprecoveredValue32;
                                                } else {
                                                   com.spire.presentation.ShapeType recoveredValue34 = recoveredValue31;
                                                   com.spire.presentation.packages.sprxoz recoveredValue35 = ((com.spire.presentation.packages.sprmjz)(recoveredValue25)).spr_u2543__u2594_();
                                                   double recoveredValue36 = ((com.spire.presentation.packages.sprxoz)(recoveredValue35)).spr_u25A2__uFE3B_();
                                                   float recoveredValue37 = (float)(recoveredValue36);
                                                   com.spire.presentation.packages.sprxoz recoveredValue38 = ((com.spire.presentation.packages.sprmjz)(recoveredValue25)).spr_u2543__u2594_();
                                                   double recoveredValue39 = ((com.spire.presentation.packages.sprxoz)(recoveredValue38)).spr_u2528__uFE3C_();
                                                   float recoveredValue40 = (float)(recoveredValue39);
                                                   com.spire.presentation.packages.sprxoz recoveredValue41 = ((com.spire.presentation.packages.sprmjz)(recoveredValue25)).spr_u2543__u2594_();
                                                   double recoveredValue42 = ((com.spire.presentation.packages.sprxoz)(recoveredValue41)).spr_u252B__uFE3C_();
                                                   float recoveredValue43 = (float)(recoveredValue42);
                                                   com.spire.presentation.packages.sprxoz recoveredValue44 = ((com.spire.presentation.packages.sprmjz)(recoveredValue25)).spr_u2543__u2594_();
                                                   double recoveredValue45 = ((com.spire.presentation.packages.sprxoz)(recoveredValue44)).spr_u25A2__uFE3B_();
                                                   float recoveredValue46 = (float)(recoveredValue45);
                                                   float recoveredValue47 = (recoveredValue43 - recoveredValue46);
                                                   com.spire.presentation.packages.sprxoz recoveredValue48 = ((com.spire.presentation.packages.sprmjz)(recoveredValue25)).spr_u2543__u2594_();
                                                   double recoveredValue49 = ((com.spire.presentation.packages.sprxoz)(recoveredValue48)).spr_u2584__uFE3B_();
                                                   float recoveredValue50 = (float)(recoveredValue49);
                                                   com.spire.presentation.packages.sprxoz recoveredValue51 = ((com.spire.presentation.packages.sprmjz)(recoveredValue25)).spr_u2543__u2594_();
                                                   double recoveredValue52 = ((com.spire.presentation.packages.sprxoz)(recoveredValue51)).spr_u2528__uFE3C_();
                                                   float recoveredValue53 = (float)(recoveredValue52);
                                                   float recoveredValue54 = (recoveredValue50 - recoveredValue53);
                                                   int recoveredValue55 = ((com.spire.presentation.collections.ShapeList)(this)).spr_u2158__u2153_((com.spire.presentation.ShapeType)(recoveredValue34), (float)(recoveredValue37), (float)(recoveredValue40), (float)(recoveredValue47), (float)(recoveredValue54));
                                                   int recoveredValue56 = recoveredValue55;
                                                   com.spire.presentation.packages.sprwvn recoveredValue57 = ((com.spire.presentation.collections.ShapeList)(this)).spr_uFE3B_;
                                                   java.lang.Object recoveredValue58 = ((com.spire.presentation.packages.sprwvn)(recoveredValue57)).get((int)(recoveredValue56));
                                                   com.spire.presentation.packages.sprmsca recoveredValue59 = (com.spire.presentation.packages.sprmsca)((java.lang.Object)(recoveredValue58));
                                                   com.spire.presentation.packages.sprmsca recoveredValue60 = recoveredValue59;
                                                   com.spire.presentation.packages.sprzjz recoveredValue61 = ((com.spire.presentation.packages.sprmjz)(recoveredValue25)).spr_u222D__u2593_();
                                                   com.spire.presentation.packages.sprokz recoveredValue62 = ((com.spire.presentation.packages.sprzjz)(recoveredValue61)).spr_u244A__u2595_();
                                                   com.spire.presentation.packages.sprzjz recoveredValue63 = ((com.spire.presentation.packages.sprmjz)(recoveredValue25)).spr_u222D__u2593_();
                                                   com.spire.presentation.packages.sprokz recoveredValue64 = ((com.spire.presentation.packages.sprzjz)(recoveredValue63)).spr_u2103__u2595_();
                                                   ((com.spire.presentation.packages.sprmsca)(recoveredValue60)).spr_u215A__u253F_((com.spire.presentation.packages.sprokz)(recoveredValue62), (com.spire.presentation.packages.sprokz)(recoveredValue64), (com.spire.presentation.packages.sprcjz)(arg1), (com.spire.presentation.packages.sprzmz)(recoveredValue25));
                                                   com.spire.presentation.packages.sprzjz recoveredValue65 = ((com.spire.presentation.packages.sprmjz)(recoveredValue25)).spr_u222D__u2593_();
                                                   com.spire.presentation.packages.sprokz recoveredValue66 = ((com.spire.presentation.packages.sprzjz)(recoveredValue65)).spr_u2120__u2594_();
                                                   com.spire.presentation.packages.sprzjz recoveredValue67 = ((com.spire.presentation.packages.sprmjz)(recoveredValue25)).spr_u222D__u2593_();
                                                   com.spire.presentation.packages.sprokz recoveredValue68 = ((com.spire.presentation.packages.sprzjz)(recoveredValue67)).spr_u2103__u2595_();
                                                   ((com.spire.presentation.packages.sprmsca)(recoveredValue60)).spr_u215A__u253F_((com.spire.presentation.packages.sprokz)(recoveredValue66), (com.spire.presentation.packages.sprokz)(recoveredValue68), (com.spire.presentation.packages.sprcjz)(arg1), (com.spire.presentation.packages.sprzmz)(recoveredValue25));
                                                   java.util.Iterator recoveredValue69 = (java.util.Iterator)(recoveredValue2);
                                                   recoveredValue4 = recoveredValue69;
                                                   continue looprecoveredValue5;
                                                }
                                             }
                                             }
                                             case 2: default: {
                                             com.spire.presentation.ShapeType recoveredValue70 = com.spire.presentation.ShapeType.STRAIGHT_CONNECTOR_1;
                                             com.spire.presentation.ShapeType recoveredValue71 = recoveredValue70;
                                             com.spire.presentation.packages.sprxoz recoveredValue72 = ((com.spire.presentation.packages.sprmjz)(recoveredValue25)).spr_u2543__u2594_();
                                             double recoveredValue73 = ((com.spire.presentation.packages.sprxoz)(recoveredValue72)).spr_u25A2__uFE3B_();
                                             float recoveredValue74 = (float)(recoveredValue73);
                                             com.spire.presentation.packages.sprxoz recoveredValue75 = ((com.spire.presentation.packages.sprmjz)(recoveredValue25)).spr_u2543__u2594_();
                                             double recoveredValue76 = ((com.spire.presentation.packages.sprxoz)(recoveredValue75)).spr_u2528__uFE3C_();
                                             float recoveredValue77 = (float)(recoveredValue76);
                                             com.spire.presentation.packages.sprxoz recoveredValue78 = ((com.spire.presentation.packages.sprmjz)(recoveredValue25)).spr_u2543__u2594_();
                                             double recoveredValue79 = ((com.spire.presentation.packages.sprxoz)(recoveredValue78)).spr_u252B__uFE3C_();
                                             float recoveredValue80 = (float)(recoveredValue79);
                                             com.spire.presentation.packages.sprxoz recoveredValue81 = ((com.spire.presentation.packages.sprmjz)(recoveredValue25)).spr_u2543__u2594_();
                                             double recoveredValue82 = ((com.spire.presentation.packages.sprxoz)(recoveredValue81)).spr_u25A2__uFE3B_();
                                             float recoveredValue83 = (float)(recoveredValue82);
                                             float recoveredValue84 = (recoveredValue80 - recoveredValue83);
                                             com.spire.presentation.packages.sprxoz recoveredValue85 = ((com.spire.presentation.packages.sprmjz)(recoveredValue25)).spr_u2543__u2594_();
                                             double recoveredValue86 = ((com.spire.presentation.packages.sprxoz)(recoveredValue85)).spr_u2584__uFE3B_();
                                             float recoveredValue87 = (float)(recoveredValue86);
                                             com.spire.presentation.packages.sprxoz recoveredValue88 = ((com.spire.presentation.packages.sprmjz)(recoveredValue25)).spr_u2543__u2594_();
                                             double recoveredValue89 = ((com.spire.presentation.packages.sprxoz)(recoveredValue88)).spr_u2528__uFE3C_();
                                             float recoveredValue90 = (float)(recoveredValue89);
                                             float recoveredValue91 = (recoveredValue87 - recoveredValue90);
                                             int recoveredValue92 = ((com.spire.presentation.collections.ShapeList)(this)).spr_u2158__u2153_((com.spire.presentation.ShapeType)(recoveredValue71), (float)(recoveredValue74), (float)(recoveredValue77), (float)(recoveredValue84), (float)(recoveredValue91));
                                             int recoveredValue93 = recoveredValue92;
                                             com.spire.presentation.packages.sprwvn recoveredValue94 = ((com.spire.presentation.collections.ShapeList)(this)).spr_uFE3B_;
                                             java.lang.Object recoveredValue95 = ((com.spire.presentation.packages.sprwvn)(recoveredValue94)).get((int)(recoveredValue93));
                                             com.spire.presentation.packages.sprmsca recoveredValue96 = (com.spire.presentation.packages.sprmsca)((java.lang.Object)(recoveredValue95));
                                             com.spire.presentation.packages.sprmsca recoveredValue97 = recoveredValue96;
                                             com.spire.presentation.packages.sprzjz recoveredValue98 = ((com.spire.presentation.packages.sprmjz)(recoveredValue25)).spr_u222D__u2593_();
                                             com.spire.presentation.packages.sprokz recoveredValue99 = ((com.spire.presentation.packages.sprzjz)(recoveredValue98)).spr_u244A__u2595_();
                                             com.spire.presentation.packages.sprzjz recoveredValue100 = ((com.spire.presentation.packages.sprmjz)(recoveredValue25)).spr_u222D__u2593_();
                                             com.spire.presentation.packages.sprokz recoveredValue101 = ((com.spire.presentation.packages.sprzjz)(recoveredValue100)).spr_u2103__u2595_();
                                             ((com.spire.presentation.packages.sprmsca)(recoveredValue97)).spr_u215A__u253F_((com.spire.presentation.packages.sprokz)(recoveredValue99), (com.spire.presentation.packages.sprokz)(recoveredValue101), (com.spire.presentation.packages.sprcjz)(arg1), (com.spire.presentation.packages.sprzmz)(recoveredValue25));
                                             com.spire.presentation.packages.sprzjz recoveredValue102 = ((com.spire.presentation.packages.sprmjz)(recoveredValue25)).spr_u222D__u2593_();
                                             com.spire.presentation.packages.sprokz recoveredValue103 = ((com.spire.presentation.packages.sprzjz)(recoveredValue102)).spr_u2120__u2594_();
                                             com.spire.presentation.packages.sprzjz recoveredValue104 = ((com.spire.presentation.packages.sprmjz)(recoveredValue25)).spr_u222D__u2593_();
                                             com.spire.presentation.packages.sprokz recoveredValue105 = ((com.spire.presentation.packages.sprzjz)(recoveredValue104)).spr_u2103__u2595_();
                                             ((com.spire.presentation.packages.sprmsca)(recoveredValue97)).spr_u215A__u253F_((com.spire.presentation.packages.sprokz)(recoveredValue103), (com.spire.presentation.packages.sprokz)(recoveredValue105), (com.spire.presentation.packages.sprcjz)(arg1), (com.spire.presentation.packages.sprzmz)(recoveredValue25));
                                             java.util.Iterator recoveredValue106 = (java.util.Iterator)(recoveredValue2);
                                             recoveredValue4 = recoveredValue106;
                                             continue looprecoveredValue5;
                                             }
                                             case 3: {
                                             com.spire.presentation.ShapeType recoveredValue107 = com.spire.presentation.ShapeType.BENT_CONNECTOR_3;
                                             com.spire.presentation.ShapeType recoveredValue108 = recoveredValue107;
                                             com.spire.presentation.packages.sprxoz recoveredValue109 = ((com.spire.presentation.packages.sprmjz)(recoveredValue25)).spr_u2543__u2594_();
                                             double recoveredValue110 = ((com.spire.presentation.packages.sprxoz)(recoveredValue109)).spr_u25A2__uFE3B_();
                                             float recoveredValue111 = (float)(recoveredValue110);
                                             com.spire.presentation.packages.sprxoz recoveredValue112 = ((com.spire.presentation.packages.sprmjz)(recoveredValue25)).spr_u2543__u2594_();
                                             double recoveredValue113 = ((com.spire.presentation.packages.sprxoz)(recoveredValue112)).spr_u2528__uFE3C_();
                                             float recoveredValue114 = (float)(recoveredValue113);
                                             com.spire.presentation.packages.sprxoz recoveredValue115 = ((com.spire.presentation.packages.sprmjz)(recoveredValue25)).spr_u2543__u2594_();
                                             double recoveredValue116 = ((com.spire.presentation.packages.sprxoz)(recoveredValue115)).spr_u252B__uFE3C_();
                                             float recoveredValue117 = (float)(recoveredValue116);
                                             com.spire.presentation.packages.sprxoz recoveredValue118 = ((com.spire.presentation.packages.sprmjz)(recoveredValue25)).spr_u2543__u2594_();
                                             double recoveredValue119 = ((com.spire.presentation.packages.sprxoz)(recoveredValue118)).spr_u25A2__uFE3B_();
                                             float recoveredValue120 = (float)(recoveredValue119);
                                             float recoveredValue121 = (recoveredValue117 - recoveredValue120);
                                             com.spire.presentation.packages.sprxoz recoveredValue122 = ((com.spire.presentation.packages.sprmjz)(recoveredValue25)).spr_u2543__u2594_();
                                             double recoveredValue123 = ((com.spire.presentation.packages.sprxoz)(recoveredValue122)).spr_u2584__uFE3B_();
                                             float recoveredValue124 = (float)(recoveredValue123);
                                             com.spire.presentation.packages.sprxoz recoveredValue125 = ((com.spire.presentation.packages.sprmjz)(recoveredValue25)).spr_u2543__u2594_();
                                             double recoveredValue126 = ((com.spire.presentation.packages.sprxoz)(recoveredValue125)).spr_u2528__uFE3C_();
                                             float recoveredValue127 = (float)(recoveredValue126);
                                             float recoveredValue128 = (recoveredValue124 - recoveredValue127);
                                             int recoveredValue129 = ((com.spire.presentation.collections.ShapeList)(this)).spr_u2158__u2153_((com.spire.presentation.ShapeType)(recoveredValue108), (float)(recoveredValue111), (float)(recoveredValue114), (float)(recoveredValue121), (float)(recoveredValue128));
                                             int recoveredValue130 = recoveredValue129;
                                             com.spire.presentation.packages.sprwvn recoveredValue131 = ((com.spire.presentation.collections.ShapeList)(this)).spr_uFE3B_;
                                             java.lang.Object recoveredValue132 = ((com.spire.presentation.packages.sprwvn)(recoveredValue131)).get((int)(recoveredValue130));
                                             com.spire.presentation.packages.sprmsca recoveredValue133 = (com.spire.presentation.packages.sprmsca)((java.lang.Object)(recoveredValue132));
                                             com.spire.presentation.packages.sprmsca recoveredValue134 = recoveredValue133;
                                             com.spire.presentation.packages.sprzjz recoveredValue135 = ((com.spire.presentation.packages.sprmjz)(recoveredValue25)).spr_u222D__u2593_();
                                             com.spire.presentation.packages.sprokz recoveredValue136 = ((com.spire.presentation.packages.sprzjz)(recoveredValue135)).spr_u244A__u2595_();
                                             com.spire.presentation.packages.sprzjz recoveredValue137 = ((com.spire.presentation.packages.sprmjz)(recoveredValue25)).spr_u222D__u2593_();
                                             com.spire.presentation.packages.sprokz recoveredValue138 = ((com.spire.presentation.packages.sprzjz)(recoveredValue137)).spr_u2103__u2595_();
                                             ((com.spire.presentation.packages.sprmsca)(recoveredValue134)).spr_u215A__u253F_((com.spire.presentation.packages.sprokz)(recoveredValue136), (com.spire.presentation.packages.sprokz)(recoveredValue138), (com.spire.presentation.packages.sprcjz)(arg1), (com.spire.presentation.packages.sprzmz)(recoveredValue25));
                                             com.spire.presentation.packages.sprzjz recoveredValue139 = ((com.spire.presentation.packages.sprmjz)(recoveredValue25)).spr_u222D__u2593_();
                                             com.spire.presentation.packages.sprokz recoveredValue140 = ((com.spire.presentation.packages.sprzjz)(recoveredValue139)).spr_u2120__u2594_();
                                             com.spire.presentation.packages.sprzjz recoveredValue141 = ((com.spire.presentation.packages.sprmjz)(recoveredValue25)).spr_u222D__u2593_();
                                             com.spire.presentation.packages.sprokz recoveredValue142 = ((com.spire.presentation.packages.sprzjz)(recoveredValue141)).spr_u2103__u2595_();
                                             ((com.spire.presentation.packages.sprmsca)(recoveredValue134)).spr_u215A__u253F_((com.spire.presentation.packages.sprokz)(recoveredValue140), (com.spire.presentation.packages.sprokz)(recoveredValue142), (com.spire.presentation.packages.sprcjz)(arg1), (com.spire.presentation.packages.sprzmz)(recoveredValue25));
                                             java.util.Iterator recoveredValue143 = (java.util.Iterator)(recoveredValue2);
                                             recoveredValue4 = recoveredValue143;
                                             continue looprecoveredValue5;
                                             }
                                             case 4: {
                                             com.spire.presentation.ShapeType recoveredValue144 = com.spire.presentation.ShapeType.CURVED_CONNECTOR_3;
                                             com.spire.presentation.ShapeType recoveredValue145 = recoveredValue144;
                                             com.spire.presentation.packages.sprxoz recoveredValue146 = ((com.spire.presentation.packages.sprmjz)(recoveredValue25)).spr_u2543__u2594_();
                                             double recoveredValue147 = ((com.spire.presentation.packages.sprxoz)(recoveredValue146)).spr_u25A2__uFE3B_();
                                             float recoveredValue148 = (float)(recoveredValue147);
                                             com.spire.presentation.packages.sprxoz recoveredValue149 = ((com.spire.presentation.packages.sprmjz)(recoveredValue25)).spr_u2543__u2594_();
                                             double recoveredValue150 = ((com.spire.presentation.packages.sprxoz)(recoveredValue149)).spr_u2528__uFE3C_();
                                             float recoveredValue151 = (float)(recoveredValue150);
                                             com.spire.presentation.packages.sprxoz recoveredValue152 = ((com.spire.presentation.packages.sprmjz)(recoveredValue25)).spr_u2543__u2594_();
                                             double recoveredValue153 = ((com.spire.presentation.packages.sprxoz)(recoveredValue152)).spr_u252B__uFE3C_();
                                             float recoveredValue154 = (float)(recoveredValue153);
                                             com.spire.presentation.packages.sprxoz recoveredValue155 = ((com.spire.presentation.packages.sprmjz)(recoveredValue25)).spr_u2543__u2594_();
                                             double recoveredValue156 = ((com.spire.presentation.packages.sprxoz)(recoveredValue155)).spr_u25A2__uFE3B_();
                                             float recoveredValue157 = (float)(recoveredValue156);
                                             float recoveredValue158 = (recoveredValue154 - recoveredValue157);
                                             com.spire.presentation.packages.sprxoz recoveredValue159 = ((com.spire.presentation.packages.sprmjz)(recoveredValue25)).spr_u2543__u2594_();
                                             double recoveredValue160 = ((com.spire.presentation.packages.sprxoz)(recoveredValue159)).spr_u2584__uFE3B_();
                                             float recoveredValue161 = (float)(recoveredValue160);
                                             com.spire.presentation.packages.sprxoz recoveredValue162 = ((com.spire.presentation.packages.sprmjz)(recoveredValue25)).spr_u2543__u2594_();
                                             double recoveredValue163 = ((com.spire.presentation.packages.sprxoz)(recoveredValue162)).spr_u2528__uFE3C_();
                                             float recoveredValue164 = (float)(recoveredValue163);
                                             float recoveredValue165 = (recoveredValue161 - recoveredValue164);
                                             int recoveredValue166 = ((com.spire.presentation.collections.ShapeList)(this)).spr_u2158__u2153_((com.spire.presentation.ShapeType)(recoveredValue145), (float)(recoveredValue148), (float)(recoveredValue151), (float)(recoveredValue158), (float)(recoveredValue165));
                                             int recoveredValue167 = recoveredValue166;
                                             com.spire.presentation.packages.sprwvn recoveredValue168 = ((com.spire.presentation.collections.ShapeList)(this)).spr_uFE3B_;
                                             java.lang.Object recoveredValue169 = ((com.spire.presentation.packages.sprwvn)(recoveredValue168)).get((int)(recoveredValue167));
                                             com.spire.presentation.packages.sprmsca recoveredValue170 = (com.spire.presentation.packages.sprmsca)((java.lang.Object)(recoveredValue169));
                                             com.spire.presentation.packages.sprmsca recoveredValue171 = recoveredValue170;
                                             com.spire.presentation.packages.sprzjz recoveredValue172 = ((com.spire.presentation.packages.sprmjz)(recoveredValue25)).spr_u222D__u2593_();
                                             com.spire.presentation.packages.sprokz recoveredValue173 = ((com.spire.presentation.packages.sprzjz)(recoveredValue172)).spr_u244A__u2595_();
                                             com.spire.presentation.packages.sprzjz recoveredValue174 = ((com.spire.presentation.packages.sprmjz)(recoveredValue25)).spr_u222D__u2593_();
                                             com.spire.presentation.packages.sprokz recoveredValue175 = ((com.spire.presentation.packages.sprzjz)(recoveredValue174)).spr_u2103__u2595_();
                                             ((com.spire.presentation.packages.sprmsca)(recoveredValue171)).spr_u215A__u253F_((com.spire.presentation.packages.sprokz)(recoveredValue173), (com.spire.presentation.packages.sprokz)(recoveredValue175), (com.spire.presentation.packages.sprcjz)(arg1), (com.spire.presentation.packages.sprzmz)(recoveredValue25));
                                             com.spire.presentation.packages.sprzjz recoveredValue176 = ((com.spire.presentation.packages.sprmjz)(recoveredValue25)).spr_u222D__u2593_();
                                             com.spire.presentation.packages.sprokz recoveredValue177 = ((com.spire.presentation.packages.sprzjz)(recoveredValue176)).spr_u2120__u2594_();
                                             com.spire.presentation.packages.sprzjz recoveredValue178 = ((com.spire.presentation.packages.sprmjz)(recoveredValue25)).spr_u222D__u2593_();
                                             com.spire.presentation.packages.sprokz recoveredValue179 = ((com.spire.presentation.packages.sprzjz)(recoveredValue178)).spr_u2103__u2595_();
                                             ((com.spire.presentation.packages.sprmsca)(recoveredValue171)).spr_u215A__u253F_((com.spire.presentation.packages.sprokz)(recoveredValue177), (com.spire.presentation.packages.sprokz)(recoveredValue179), (com.spire.presentation.packages.sprcjz)(arg1), (com.spire.presentation.packages.sprzmz)(recoveredValue25));
                                             java.util.Iterator recoveredValue180 = (java.util.Iterator)(recoveredValue2);
                                             recoveredValue4 = recoveredValue180;
                                             continue looprecoveredValue5;
                                             }
                                          }
                                       }
                                    } else {
                                       com.spire.presentation.packages.sprblz recoveredValue181 = (com.spire.presentation.packages.sprblz)((java.lang.Object)(recoveredValue9));
                                       com.spire.presentation.packages.sprblz recoveredValue182 = recoveredValue181;
                                       com.spire.presentation.packages.sprqpz recoveredValue183 = ((com.spire.presentation.packages.sprblz)(recoveredValue181)).spr_u257C__u2026_();
                                       if (recoveredValue183 == null) {
                                          continue looprecoveredValue3;
                                       } else {
                                          java.lang.String recoveredValue184 = "ellipse";
                                          com.spire.presentation.packages.sprqpz recoveredValue185 = ((com.spire.presentation.packages.sprblz)(recoveredValue182)).spr_u257C__u2026_();
                                          java.lang.String recoveredValue186 = ((com.spire.presentation.packages.sprqpz)(recoveredValue185)).spr_u2583_();
                                          boolean recoveredValue187 = ((java.lang.String)(recoveredValue184)).equals((java.lang.Object)(recoveredValue186));
                                          int recoveredValue237;
                                          joinrecoveredValue188: {
                                    if ((recoveredValue187 ? 1 : 0) == 0) {
                                             com.spire.presentation.packages.sprooz recoveredValue190 = new com.spire.presentation.packages.sprooz();
                                             com.spire.presentation.packages.sprooz recoveredValue191 = recoveredValue190;
                                             com.spire.presentation.packages.sprqpz recoveredValue192 = ((com.spire.presentation.packages.sprblz)(recoveredValue182)).spr_u257C__u2026_();
                                             java.lang.String recoveredValue193 = ((com.spire.presentation.packages.sprqpz)(recoveredValue192)).spr_u3180__u2595_();
                                             com.spire.presentation.ShapeCollection recoveredValue194 = (com.spire.presentation.ShapeCollection)((java.lang.Object)(this));
                                             int recoveredValue195 = ((com.spire.presentation.packages.sprooz)(recoveredValue190)).spr_u2518__u2593_((java.lang.String)(recoveredValue193), (com.spire.presentation.ShapeCollection)(recoveredValue194), (com.spire.presentation.packages.sprblz)(recoveredValue182));
                                             int recoveredValue196 = recoveredValue195;
                                             int recoveredValue223;
                                             joinrecoveredValue197: {
                                       if (recoveredValue195 != -1) {
                                                recoveredValue223 = (int)(recoveredValue196);
                                                break joinrecoveredValue197;
                                             } else {
                                                com.spire.presentation.ShapeType recoveredValue199 = com.spire.presentation.ShapeType.CUSTOM;
                                                com.spire.presentation.packages.sprdlz recoveredValue200 = ((com.spire.presentation.packages.sprblz)(recoveredValue182)).spr_u2514__u2544_();
                                                float recoveredValue201 = ((com.spire.presentation.packages.sprdlz)(recoveredValue200)).spr_u2546__uFEFF__u2014_();
                                                com.spire.presentation.packages.sprdlz recoveredValue202 = ((com.spire.presentation.packages.sprblz)(recoveredValue182)).spr_u2514__u2544_();
                                                float recoveredValue203 = ((com.spire.presentation.packages.sprdlz)(recoveredValue202)).spr_u3181_();
                                                com.spire.presentation.packages.sprdlz recoveredValue204 = ((com.spire.presentation.packages.sprblz)(recoveredValue182)).spr_u2514__u2544_();
                                                float recoveredValue205 = ((com.spire.presentation.packages.sprdlz)(recoveredValue204)).spr_u222B__u00AC_();
                                                com.spire.presentation.packages.sprdlz recoveredValue206 = ((com.spire.presentation.packages.sprblz)(recoveredValue182)).spr_u2514__u2544_();
                                                float recoveredValue207 = ((com.spire.presentation.packages.sprdlz)(recoveredValue206)).spr_u2525__uFEFF__u2014_();
                                                int recoveredValue208 = ((com.spire.presentation.collections.ShapeList)(this)).spr_u2018__u2154_((com.spire.presentation.ShapeType)(recoveredValue199), (float)(recoveredValue201), (float)(recoveredValue203), (float)(recoveredValue205), (float)(recoveredValue207));
                                                int recoveredValue209 = recoveredValue208;
                                                com.spire.presentation.packages.sprwvn recoveredValue210 = ((com.spire.presentation.collections.ShapeList)(this)).spr_uFE3B_;
                                                java.lang.Object recoveredValue211 = ((com.spire.presentation.packages.sprwvn)(recoveredValue210)).get((int)(recoveredValue209));
                                                java.lang.Class recoveredValue212 = com.spire.presentation.packages.sprenr.class;
                                                java.lang.Object recoveredValue213 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue211), (java.lang.Class)(recoveredValue212));
                                                com.spire.presentation.packages.sprenr recoveredValue214 = (com.spire.presentation.packages.sprenr)((java.lang.Object)(recoveredValue213));
                                                com.spire.presentation.ShapeType recoveredValue215 = com.spire.presentation.ShapeType.CUSTOM;
                                                ((com.spire.presentation.packages.sprenr)(recoveredValue214)).setShapeType((com.spire.presentation.ShapeType)(recoveredValue215));
                                                com.spire.presentation.packages.sprwvn recoveredValue216 = ((com.spire.presentation.collections.ShapeList)(this)).spr_uFE3B_;
                                                java.lang.Object recoveredValue217 = ((com.spire.presentation.packages.sprwvn)(recoveredValue216)).get((int)(recoveredValue209));
                                                java.lang.Class recoveredValue218 = com.spire.presentation.packages.sprenr.class;
                                                java.lang.Object recoveredValue219 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue217), (java.lang.Class)(recoveredValue218));
                                                com.spire.presentation.packages.sprenr recoveredValue220 = (com.spire.presentation.packages.sprenr)((java.lang.Object)(recoveredValue219));
                                                com.spire.presentation.packages.sprepr recoveredValue221 = ((com.spire.presentation.ShapeNode)(recoveredValue220)).spr_u2031_;
                                                ((com.spire.presentation.packages.sprepr)(recoveredValue221)).spr_u2589__u253D_((com.spire.presentation.packages.sprblz)(recoveredValue182));
                                                recoveredValue223 = (int)(recoveredValue209);
                                                break joinrecoveredValue197;
                                             }
                                             }
                                             recoveredValue237 = (int)(recoveredValue223);
                                             break joinrecoveredValue188;
                                          } else {
                                             com.spire.presentation.ShapeType recoveredValue225 = com.spire.presentation.ShapeType.ELLIPSE;
                                             com.spire.presentation.packages.sprdlz recoveredValue226 = ((com.spire.presentation.packages.sprblz)(recoveredValue182)).spr_u2514__u2544_();
                                             float recoveredValue227 = ((com.spire.presentation.packages.sprdlz)(recoveredValue226)).spr_u2546__uFEFF__u2014_();
                                             com.spire.presentation.packages.sprdlz recoveredValue228 = ((com.spire.presentation.packages.sprblz)(recoveredValue182)).spr_u2514__u2544_();
                                             float recoveredValue229 = ((com.spire.presentation.packages.sprdlz)(recoveredValue228)).spr_u3181_();
                                             com.spire.presentation.packages.sprdlz recoveredValue230 = ((com.spire.presentation.packages.sprblz)(recoveredValue182)).spr_u2514__u2544_();
                                             float recoveredValue231 = ((com.spire.presentation.packages.sprdlz)(recoveredValue230)).spr_u222B__u00AC_();
                                             com.spire.presentation.packages.sprdlz recoveredValue232 = ((com.spire.presentation.packages.sprblz)(recoveredValue182)).spr_u2514__u2544_();
                                             float recoveredValue233 = ((com.spire.presentation.packages.sprdlz)(recoveredValue232)).spr_u2525__uFEFF__u2014_();
                                             int recoveredValue234 = ((com.spire.presentation.collections.ShapeList)(this)).spr_u2018__u2154_((com.spire.presentation.ShapeType)(recoveredValue225), (float)(recoveredValue227), (float)(recoveredValue229), (float)(recoveredValue231), (float)(recoveredValue233));
                                             int recoveredValue235 = recoveredValue234;
                                             recoveredValue237 = (int)(recoveredValue235);
                                             break joinrecoveredValue188;
                                          }
                                          }
                                          com.spire.presentation.packages.sprwvn recoveredValue238 = ((com.spire.presentation.collections.ShapeList)(this)).spr_uFE3B_;
                                          java.lang.Object recoveredValue239 = ((com.spire.presentation.packages.sprwvn)(recoveredValue238)).get((int)(recoveredValue237));
                                          java.lang.Class recoveredValue240 = com.spire.presentation.packages.sprenr.class;
                                          java.lang.Object recoveredValue241 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue239), (java.lang.Class)(recoveredValue240));
                                          com.spire.presentation.packages.sprenr recoveredValue242 = (com.spire.presentation.packages.sprenr)((java.lang.Object)(recoveredValue241));
                                          com.spire.presentation.packages.sprzjz recoveredValue243 = ((com.spire.presentation.packages.sprblz)(recoveredValue182)).spr_u222D__u2593_();
                                          com.spire.presentation.packages.sprokz recoveredValue244 = ((com.spire.presentation.packages.sprzjz)(recoveredValue243)).spr_u244A__u2595_();
                                          com.spire.presentation.packages.sprzjz recoveredValue245 = ((com.spire.presentation.packages.sprblz)(recoveredValue182)).spr_u222D__u2593_();
                                          com.spire.presentation.packages.sprokz recoveredValue246 = ((com.spire.presentation.packages.sprzjz)(recoveredValue245)).spr_u2103__u2595_();
                                          ((com.spire.presentation.packages.sprenr)(recoveredValue242)).spr_u215A__u253F_((com.spire.presentation.packages.sprokz)(recoveredValue244), (com.spire.presentation.packages.sprokz)(recoveredValue246), (com.spire.presentation.packages.sprcjz)(arg1), (com.spire.presentation.packages.sprzmz)(recoveredValue182));
                                          com.spire.presentation.packages.sprwvn recoveredValue247 = ((com.spire.presentation.collections.ShapeList)(this)).spr_uFE3B_;
                                          java.lang.Object recoveredValue248 = ((com.spire.presentation.packages.sprwvn)(recoveredValue247)).get((int)(recoveredValue237));
                                          java.lang.Class recoveredValue249 = com.spire.presentation.packages.sprenr.class;
                                          java.lang.Object recoveredValue250 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue248), (java.lang.Class)(recoveredValue249));
                                          com.spire.presentation.packages.sprenr recoveredValue251 = (com.spire.presentation.packages.sprenr)((java.lang.Object)(recoveredValue250));
                                          com.spire.presentation.packages.sprzjz recoveredValue252 = ((com.spire.presentation.packages.sprblz)(recoveredValue182)).spr_u222D__u2593_();
                                          com.spire.presentation.packages.sprokz recoveredValue253 = ((com.spire.presentation.packages.sprzjz)(recoveredValue252)).spr_u2120__u2594_();
                                          com.spire.presentation.packages.sprzjz recoveredValue254 = ((com.spire.presentation.packages.sprblz)(recoveredValue182)).spr_u222D__u2593_();
                                          com.spire.presentation.packages.sprokz recoveredValue255 = ((com.spire.presentation.packages.sprzjz)(recoveredValue254)).spr_u2103__u2595_();
                                          ((com.spire.presentation.packages.sprenr)(recoveredValue251)).spr_u215A__u253F_((com.spire.presentation.packages.sprokz)(recoveredValue253), (com.spire.presentation.packages.sprokz)(recoveredValue255), (com.spire.presentation.packages.sprcjz)(arg1), (com.spire.presentation.packages.sprzmz)(recoveredValue182));
                                          java.util.Iterator recoveredValue256 = (java.util.Iterator)(recoveredValue2);
                                          recoveredValue4 = recoveredValue256;
                                          continue looprecoveredValue5;
                                       }
                                    }
                                 } else {
                                    com.spire.presentation.packages.sprgqz recoveredValue257 = (com.spire.presentation.packages.sprgqz)((java.lang.Object)(recoveredValue9));
                                    com.spire.presentation.packages.sprgqz recoveredValue258 = recoveredValue257;
                                    com.spire.presentation.ShapeType recoveredValue259 = com.spire.presentation.ShapeType.CUSTOM;
                                    com.spire.presentation.packages.sprdlz recoveredValue260 = ((com.spire.presentation.packages.sprgqz)(recoveredValue258)).spr_u2514__u2544_();
                                    float recoveredValue261 = ((com.spire.presentation.packages.sprdlz)(recoveredValue260)).spr_u2546__uFEFF__u2014_();
                                    com.spire.presentation.packages.sprdlz recoveredValue262 = ((com.spire.presentation.packages.sprgqz)(recoveredValue258)).spr_u2514__u2544_();
                                    float recoveredValue263 = ((com.spire.presentation.packages.sprdlz)(recoveredValue262)).spr_u3181_();
                                    com.spire.presentation.packages.sprdlz recoveredValue264 = ((com.spire.presentation.packages.sprgqz)(recoveredValue258)).spr_u2514__u2544_();
                                    float recoveredValue265 = ((com.spire.presentation.packages.sprdlz)(recoveredValue264)).spr_u222B__u00AC_();
                                    com.spire.presentation.packages.sprdlz recoveredValue266 = ((com.spire.presentation.packages.sprgqz)(recoveredValue258)).spr_u2514__u2544_();
                                    float recoveredValue267 = ((com.spire.presentation.packages.sprdlz)(recoveredValue266)).spr_u2525__uFEFF__u2014_();
                                    int recoveredValue268 = ((com.spire.presentation.collections.ShapeList)(this)).spr_u2018__u2154_((com.spire.presentation.ShapeType)(recoveredValue259), (float)(recoveredValue261), (float)(recoveredValue263), (float)(recoveredValue265), (float)(recoveredValue267));
                                    int recoveredValue269 = recoveredValue268;
                                    com.spire.presentation.packages.sprwvn recoveredValue270 = ((com.spire.presentation.collections.ShapeList)(this)).spr_uFE3B_;
                                    java.lang.Object recoveredValue271 = ((com.spire.presentation.packages.sprwvn)(recoveredValue270)).get((int)(recoveredValue269));
                                    java.lang.Class recoveredValue272 = com.spire.presentation.packages.sprenr.class;
                                    java.lang.Object recoveredValue273 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue271), (java.lang.Class)(recoveredValue272));
                                    com.spire.presentation.packages.sprenr recoveredValue274 = (com.spire.presentation.packages.sprenr)((java.lang.Object)(recoveredValue273));
                                    com.spire.presentation.packages.sprepr recoveredValue275 = ((com.spire.presentation.ShapeNode)(recoveredValue274)).spr_u2031_;
                                    ((com.spire.presentation.packages.sprepr)(recoveredValue275)).spr_u2581__u253E_((com.spire.presentation.packages.sprgqz)(recoveredValue258));
                                    com.spire.presentation.packages.sprwvn recoveredValue276 = ((com.spire.presentation.collections.ShapeList)(this)).spr_uFE3B_;
                                    java.lang.Object recoveredValue277 = ((com.spire.presentation.packages.sprwvn)(recoveredValue276)).get((int)(recoveredValue269));
                                    java.lang.Class recoveredValue278 = com.spire.presentation.packages.sprenr.class;
                                    java.lang.Object recoveredValue279 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue277), (java.lang.Class)(recoveredValue278));
                                    com.spire.presentation.packages.sprenr recoveredValue280 = (com.spire.presentation.packages.sprenr)((java.lang.Object)(recoveredValue279));
                                    com.spire.presentation.packages.sprzjz recoveredValue281 = ((com.spire.presentation.packages.sprgqz)(recoveredValue258)).spr_u222D__u2593_();
                                    com.spire.presentation.packages.sprokz recoveredValue282 = ((com.spire.presentation.packages.sprzjz)(recoveredValue281)).spr_u244A__u2595_();
                                    com.spire.presentation.packages.sprzjz recoveredValue283 = ((com.spire.presentation.packages.sprgqz)(recoveredValue258)).spr_u222D__u2593_();
                                    com.spire.presentation.packages.sprokz recoveredValue284 = ((com.spire.presentation.packages.sprzjz)(recoveredValue283)).spr_u2103__u2595_();
                                    ((com.spire.presentation.packages.sprenr)(recoveredValue280)).spr_u215A__u253F_((com.spire.presentation.packages.sprokz)(recoveredValue282), (com.spire.presentation.packages.sprokz)(recoveredValue284), (com.spire.presentation.packages.sprcjz)(arg1), (com.spire.presentation.packages.sprzmz)(recoveredValue258));
                                    com.spire.presentation.packages.sprwvn recoveredValue285 = ((com.spire.presentation.collections.ShapeList)(this)).spr_uFE3B_;
                                    java.lang.Object recoveredValue286 = ((com.spire.presentation.packages.sprwvn)(recoveredValue285)).get((int)(recoveredValue269));
                                    java.lang.Class recoveredValue287 = com.spire.presentation.packages.sprenr.class;
                                    java.lang.Object recoveredValue288 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue286), (java.lang.Class)(recoveredValue287));
                                    com.spire.presentation.packages.sprenr recoveredValue289 = (com.spire.presentation.packages.sprenr)((java.lang.Object)(recoveredValue288));
                                    com.spire.presentation.packages.sprzjz recoveredValue290 = ((com.spire.presentation.packages.sprgqz)(recoveredValue258)).spr_u222D__u2593_();
                                    com.spire.presentation.packages.sprokz recoveredValue291 = ((com.spire.presentation.packages.sprzjz)(recoveredValue290)).spr_u2120__u2594_();
                                    com.spire.presentation.packages.sprzjz recoveredValue292 = ((com.spire.presentation.packages.sprgqz)(recoveredValue258)).spr_u222D__u2593_();
                                    com.spire.presentation.packages.sprokz recoveredValue293 = ((com.spire.presentation.packages.sprzjz)(recoveredValue292)).spr_u2103__u2595_();
                                    ((com.spire.presentation.packages.sprenr)(recoveredValue289)).spr_u215A__u253F_((com.spire.presentation.packages.sprokz)(recoveredValue291), (com.spire.presentation.packages.sprokz)(recoveredValue293), (com.spire.presentation.packages.sprcjz)(arg1), (com.spire.presentation.packages.sprzmz)(recoveredValue258));
                                    java.util.Iterator recoveredValue294 = (java.util.Iterator)(recoveredValue2);
                                    recoveredValue4 = recoveredValue294;
                                    continue looprecoveredValue5;
                                 }
                              } else {
                                 com.spire.presentation.packages.sprboz recoveredValue295 = (com.spire.presentation.packages.sprboz)((java.lang.Object)(recoveredValue9));
                                 com.spire.presentation.packages.sprboz recoveredValue296 = recoveredValue295;
                                 com.spire.presentation.ShapeType recoveredValue297 = com.spire.presentation.ShapeType.CUSTOM;
                                 com.spire.presentation.packages.sprdlz recoveredValue298 = ((com.spire.presentation.packages.sprboz)(recoveredValue296)).spr_u2514__u2544_();
                                 float recoveredValue299 = ((com.spire.presentation.packages.sprdlz)(recoveredValue298)).spr_u2546__uFEFF__u2014_();
                                 com.spire.presentation.packages.sprdlz recoveredValue300 = ((com.spire.presentation.packages.sprboz)(recoveredValue296)).spr_u2514__u2544_();
                                 float recoveredValue301 = ((com.spire.presentation.packages.sprdlz)(recoveredValue300)).spr_u3181_();
                                 com.spire.presentation.packages.sprdlz recoveredValue302 = ((com.spire.presentation.packages.sprboz)(recoveredValue296)).spr_u2514__u2544_();
                                 float recoveredValue303 = ((com.spire.presentation.packages.sprdlz)(recoveredValue302)).spr_u222B__u00AC_();
                                 com.spire.presentation.packages.sprdlz recoveredValue304 = ((com.spire.presentation.packages.sprboz)(recoveredValue296)).spr_u2514__u2544_();
                                 float recoveredValue305 = ((com.spire.presentation.packages.sprdlz)(recoveredValue304)).spr_u2525__uFEFF__u2014_();
                                 int recoveredValue306 = ((com.spire.presentation.collections.ShapeList)(this)).spr_u2018__u2154_((com.spire.presentation.ShapeType)(recoveredValue297), (float)(recoveredValue299), (float)(recoveredValue301), (float)(recoveredValue303), (float)(recoveredValue305));
                                 int recoveredValue307 = recoveredValue306;
                                 com.spire.presentation.packages.sprwvn recoveredValue308 = ((com.spire.presentation.collections.ShapeList)(this)).spr_uFE3B_;
                                 java.lang.Object recoveredValue309 = ((com.spire.presentation.packages.sprwvn)(recoveredValue308)).get((int)(recoveredValue307));
                                 java.lang.Class recoveredValue310 = com.spire.presentation.packages.sprenr.class;
                                 java.lang.Object recoveredValue311 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue309), (java.lang.Class)(recoveredValue310));
                                 com.spire.presentation.packages.sprenr recoveredValue312 = (com.spire.presentation.packages.sprenr)((java.lang.Object)(recoveredValue311));
                                 com.spire.presentation.packages.sprepr recoveredValue313 = ((com.spire.presentation.ShapeNode)(recoveredValue312)).spr_u2031_;
                                 ((com.spire.presentation.packages.sprepr)(recoveredValue313)).spr_u215C__u253D_((com.spire.presentation.packages.sprboz)(recoveredValue296));
                                 com.spire.presentation.packages.sprwvn recoveredValue314 = ((com.spire.presentation.collections.ShapeList)(this)).spr_uFE3B_;
                                 java.lang.Object recoveredValue315 = ((com.spire.presentation.packages.sprwvn)(recoveredValue314)).get((int)(recoveredValue307));
                                 java.lang.Class recoveredValue316 = com.spire.presentation.packages.sprenr.class;
                                 java.lang.Object recoveredValue317 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue315), (java.lang.Class)(recoveredValue316));
                                 com.spire.presentation.packages.sprenr recoveredValue318 = (com.spire.presentation.packages.sprenr)((java.lang.Object)(recoveredValue317));
                                 com.spire.presentation.packages.sprzjz recoveredValue319 = ((com.spire.presentation.packages.sprboz)(recoveredValue296)).spr_u222D__u2593_();
                                 com.spire.presentation.packages.sprokz recoveredValue320 = ((com.spire.presentation.packages.sprzjz)(recoveredValue319)).spr_u244A__u2595_();
                                 com.spire.presentation.packages.sprzjz recoveredValue321 = ((com.spire.presentation.packages.sprboz)(recoveredValue296)).spr_u222D__u2593_();
                                 com.spire.presentation.packages.sprokz recoveredValue322 = ((com.spire.presentation.packages.sprzjz)(recoveredValue321)).spr_u2103__u2595_();
                                 ((com.spire.presentation.packages.sprenr)(recoveredValue318)).spr_u215A__u253F_((com.spire.presentation.packages.sprokz)(recoveredValue320), (com.spire.presentation.packages.sprokz)(recoveredValue322), (com.spire.presentation.packages.sprcjz)(arg1), (com.spire.presentation.packages.sprzmz)(recoveredValue296));
                                 com.spire.presentation.packages.sprwvn recoveredValue323 = ((com.spire.presentation.collections.ShapeList)(this)).spr_uFE3B_;
                                 java.lang.Object recoveredValue324 = ((com.spire.presentation.packages.sprwvn)(recoveredValue323)).get((int)(recoveredValue307));
                                 java.lang.Class recoveredValue325 = com.spire.presentation.packages.sprenr.class;
                                 java.lang.Object recoveredValue326 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue324), (java.lang.Class)(recoveredValue325));
                                 com.spire.presentation.packages.sprenr recoveredValue327 = (com.spire.presentation.packages.sprenr)((java.lang.Object)(recoveredValue326));
                                 com.spire.presentation.packages.sprzjz recoveredValue328 = ((com.spire.presentation.packages.sprboz)(recoveredValue296)).spr_u222D__u2593_();
                                 com.spire.presentation.packages.sprokz recoveredValue329 = ((com.spire.presentation.packages.sprzjz)(recoveredValue328)).spr_u2120__u2594_();
                                 com.spire.presentation.packages.sprzjz recoveredValue330 = ((com.spire.presentation.packages.sprboz)(recoveredValue296)).spr_u222D__u2593_();
                                 com.spire.presentation.packages.sprokz recoveredValue331 = ((com.spire.presentation.packages.sprzjz)(recoveredValue330)).spr_u2103__u2595_();
                                 ((com.spire.presentation.packages.sprenr)(recoveredValue327)).spr_u215A__u253F_((com.spire.presentation.packages.sprokz)(recoveredValue329), (com.spire.presentation.packages.sprokz)(recoveredValue331), (com.spire.presentation.packages.sprcjz)(arg1), (com.spire.presentation.packages.sprzmz)(recoveredValue296));
                                 java.util.Iterator recoveredValue332 = (java.util.Iterator)(recoveredValue2);
                                 recoveredValue4 = recoveredValue332;
                                 continue looprecoveredValue5;
                              }
                           } else {
                              com.spire.presentation.packages.sprtqz recoveredValue333 = (com.spire.presentation.packages.sprtqz)((java.lang.Object)(recoveredValue9));
                              com.spire.presentation.packages.sprtqz recoveredValue334 = recoveredValue333;
                              com.spire.presentation.ShapeType recoveredValue335 = com.spire.presentation.ShapeType.LINE;
                              com.spire.presentation.packages.sprxoz recoveredValue336 = ((com.spire.presentation.packages.sprtqz)(recoveredValue334)).spr_u2543__u2594_();
                              double recoveredValue337 = ((com.spire.presentation.packages.sprxoz)(recoveredValue336)).spr_u25A2__uFE3B_();
                              float recoveredValue338 = (float)(recoveredValue337);
                              com.spire.presentation.packages.sprxoz recoveredValue339 = ((com.spire.presentation.packages.sprtqz)(recoveredValue334)).spr_u2543__u2594_();
                              double recoveredValue340 = ((com.spire.presentation.packages.sprxoz)(recoveredValue339)).spr_u2528__uFE3C_();
                              float recoveredValue341 = (float)(recoveredValue340);
                              com.spire.presentation.packages.sprxoz recoveredValue342 = ((com.spire.presentation.packages.sprtqz)(recoveredValue334)).spr_u2543__u2594_();
                              double recoveredValue343 = ((com.spire.presentation.packages.sprxoz)(recoveredValue342)).spr_u252B__uFE3C_();
                              float recoveredValue344 = (float)(recoveredValue343);
                              com.spire.presentation.packages.sprxoz recoveredValue345 = ((com.spire.presentation.packages.sprtqz)(recoveredValue334)).spr_u2543__u2594_();
                              double recoveredValue346 = ((com.spire.presentation.packages.sprxoz)(recoveredValue345)).spr_u25A2__uFE3B_();
                              float recoveredValue347 = (float)(recoveredValue346);
                              float recoveredValue348 = (recoveredValue344 - recoveredValue347);
                              com.spire.presentation.packages.sprxoz recoveredValue349 = ((com.spire.presentation.packages.sprtqz)(recoveredValue334)).spr_u2543__u2594_();
                              double recoveredValue350 = ((com.spire.presentation.packages.sprxoz)(recoveredValue349)).spr_u2584__uFE3B_();
                              float recoveredValue351 = (float)(recoveredValue350);
                              com.spire.presentation.packages.sprxoz recoveredValue352 = ((com.spire.presentation.packages.sprtqz)(recoveredValue334)).spr_u2543__u2594_();
                              double recoveredValue353 = ((com.spire.presentation.packages.sprxoz)(recoveredValue352)).spr_u2528__uFE3C_();
                              float recoveredValue354 = (float)(recoveredValue353);
                              float recoveredValue355 = (recoveredValue351 - recoveredValue354);
                              int recoveredValue356 = ((com.spire.presentation.collections.ShapeList)(this)).spr_u2018__u2154_((com.spire.presentation.ShapeType)(recoveredValue335), (float)(recoveredValue338), (float)(recoveredValue341), (float)(recoveredValue348), (float)(recoveredValue355));
                              int recoveredValue357 = recoveredValue356;
                              com.spire.presentation.packages.sprwvn recoveredValue358 = ((com.spire.presentation.collections.ShapeList)(this)).spr_uFE3B_;
                              java.lang.Object recoveredValue359 = ((com.spire.presentation.packages.sprwvn)(recoveredValue358)).get((int)(recoveredValue357));
                              java.lang.Class recoveredValue360 = com.spire.presentation.packages.sprenr.class;
                              java.lang.Object recoveredValue361 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue359), (java.lang.Class)(recoveredValue360));
                              com.spire.presentation.packages.sprenr recoveredValue362 = (com.spire.presentation.packages.sprenr)((java.lang.Object)(recoveredValue361));
                              com.spire.presentation.packages.sprzjz recoveredValue363 = ((com.spire.presentation.packages.sprtqz)(recoveredValue334)).spr_u222D__u2593_();
                              com.spire.presentation.packages.sprokz recoveredValue364 = ((com.spire.presentation.packages.sprzjz)(recoveredValue363)).spr_u244A__u2595_();
                              com.spire.presentation.packages.sprzjz recoveredValue365 = ((com.spire.presentation.packages.sprtqz)(recoveredValue334)).spr_u222D__u2593_();
                              com.spire.presentation.packages.sprokz recoveredValue366 = ((com.spire.presentation.packages.sprzjz)(recoveredValue365)).spr_u2103__u2595_();
                              ((com.spire.presentation.packages.sprenr)(recoveredValue362)).spr_u215A__u253F_((com.spire.presentation.packages.sprokz)(recoveredValue364), (com.spire.presentation.packages.sprokz)(recoveredValue366), (com.spire.presentation.packages.sprcjz)(arg1), (com.spire.presentation.packages.sprzmz)(recoveredValue334));
                              com.spire.presentation.packages.sprwvn recoveredValue367 = ((com.spire.presentation.collections.ShapeList)(this)).spr_uFE3B_;
                              java.lang.Object recoveredValue368 = ((com.spire.presentation.packages.sprwvn)(recoveredValue367)).get((int)(recoveredValue357));
                              java.lang.Class recoveredValue369 = com.spire.presentation.packages.sprenr.class;
                              java.lang.Object recoveredValue370 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue368), (java.lang.Class)(recoveredValue369));
                              com.spire.presentation.packages.sprenr recoveredValue371 = (com.spire.presentation.packages.sprenr)((java.lang.Object)(recoveredValue370));
                              com.spire.presentation.packages.sprzjz recoveredValue372 = ((com.spire.presentation.packages.sprtqz)(recoveredValue334)).spr_u222D__u2593_();
                              com.spire.presentation.packages.sprokz recoveredValue373 = ((com.spire.presentation.packages.sprzjz)(recoveredValue372)).spr_u2120__u2594_();
                              com.spire.presentation.packages.sprzjz recoveredValue374 = ((com.spire.presentation.packages.sprtqz)(recoveredValue334)).spr_u222D__u2593_();
                              com.spire.presentation.packages.sprokz recoveredValue375 = ((com.spire.presentation.packages.sprzjz)(recoveredValue374)).spr_u2103__u2595_();
                              ((com.spire.presentation.packages.sprenr)(recoveredValue371)).spr_u215A__u253F_((com.spire.presentation.packages.sprokz)(recoveredValue373), (com.spire.presentation.packages.sprokz)(recoveredValue375), (com.spire.presentation.packages.sprcjz)(arg1), (com.spire.presentation.packages.sprzmz)(recoveredValue334));
                              java.util.Iterator recoveredValue376 = (java.util.Iterator)(recoveredValue2);
                              recoveredValue4 = recoveredValue376;
                              continue looprecoveredValue5;
                           }
                        } else {
                           com.spire.presentation.packages.sprjpz recoveredValue377 = (com.spire.presentation.packages.sprjpz)((java.lang.Object)(recoveredValue9));
                           com.spire.presentation.packages.sprjpz recoveredValue378 = recoveredValue377;
                           java.lang.String recoveredValue379 = ((com.spire.presentation.packages.sprjpz)(recoveredValue377)).spr_u232D__uFEFF__u2014_();
                           java.lang.String recoveredValue380 = "4\u00170\r$\u0000%\b>\u000f";
                           java.lang.String recoveredValue381 = com.spire.presentation.packages.sprcmca.spr_u2156__u201C_((java.lang.String)(recoveredValue380));
                           int recoveredValue382 = ((java.lang.String)(recoveredValue379)).indexOf((java.lang.String)(recoveredValue381));
                           if (recoveredValue382 != 0) {
                              com.spire.presentation.packages.spryhz recoveredValue383 = ((com.spire.presentation.packages.sprjpz)(recoveredValue378)).spr_u2523__u00A7_();
                              int recoveredValue550;
                              joinrecoveredValue384: {
                        if (recoveredValue383 == null) {
                                 com.spire.presentation.ShapeType recoveredValue385 = com.spire.presentation.ShapeType.RECTANGLE;
                                 com.spire.presentation.packages.sprdlz recoveredValue386 = ((com.spire.presentation.packages.sprjpz)(recoveredValue378)).spr_u2514__u2544_();
                                 float recoveredValue387 = ((com.spire.presentation.packages.sprdlz)(recoveredValue386)).spr_u2546__uFEFF__u2014_();
                                 com.spire.presentation.packages.sprdlz recoveredValue388 = ((com.spire.presentation.packages.sprjpz)(recoveredValue378)).spr_u2514__u2544_();
                                 float recoveredValue389 = ((com.spire.presentation.packages.sprdlz)(recoveredValue388)).spr_u3181_();
                                 com.spire.presentation.packages.sprdlz recoveredValue390 = ((com.spire.presentation.packages.sprjpz)(recoveredValue378)).spr_u2514__u2544_();
                                 float recoveredValue391 = ((com.spire.presentation.packages.sprdlz)(recoveredValue390)).spr_u222B__u00AC_();
                                 com.spire.presentation.packages.sprdlz recoveredValue392 = ((com.spire.presentation.packages.sprjpz)(recoveredValue378)).spr_u2514__u2544_();
                                 float recoveredValue393 = ((com.spire.presentation.packages.sprdlz)(recoveredValue392)).spr_u2525__uFEFF__u2014_();
                                 int recoveredValue394 = ((com.spire.presentation.collections.ShapeList)(this)).spr_u2018__u2154_((com.spire.presentation.ShapeType)(recoveredValue385), (float)(recoveredValue387), (float)(recoveredValue389), (float)(recoveredValue391), (float)(recoveredValue393));
                                 int recoveredValue395 = recoveredValue394;
                                 com.spire.presentation.packages.sprzkz recoveredValue396 = ((com.spire.presentation.packages.sprjpz)(recoveredValue378)).spr_u25A9__u2595_();
                                 joinrecoveredValue397: {
                           if (recoveredValue396 == null) {
                                    
                                    break joinrecoveredValue397;
                                 } else {
                                    com.spire.presentation.packages.sprwvn recoveredValue399 = ((com.spire.presentation.collections.ShapeList)(this)).spr_uFE3B_;
                                    java.lang.Object recoveredValue400 = ((com.spire.presentation.packages.sprwvn)(recoveredValue399)).get((int)(recoveredValue395));
                                    java.lang.Class recoveredValue401 = com.spire.presentation.packages.sprenr.class;
                                    java.lang.Object recoveredValue402 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue400), (java.lang.Class)(recoveredValue401));
                                    com.spire.presentation.packages.sprenr recoveredValue403 = (com.spire.presentation.packages.sprenr)((java.lang.Object)(recoveredValue402));
                                    ((com.spire.presentation.packages.sprenr)(recoveredValue403)).spr_u00B6_ = ((1 & 1) != 0);
                                    com.spire.presentation.packages.sprzjz recoveredValue404 = ((com.spire.presentation.packages.sprjpz)(recoveredValue378)).spr_u222D__u2593_();
                                    com.spire.presentation.packages.sprokz recoveredValue405 = ((com.spire.presentation.packages.sprzjz)(recoveredValue404)).spr_u244A__u2595_();
                                    joinrecoveredValue406: {
                              if (recoveredValue405 == null) {
                                       
                                       break joinrecoveredValue406;
                                    } else {
                                       com.spire.presentation.packages.sprwvn recoveredValue408 = ((com.spire.presentation.collections.ShapeList)(this)).spr_uFE3B_;
                                       java.lang.Object recoveredValue409 = ((com.spire.presentation.packages.sprwvn)(recoveredValue408)).get((int)(recoveredValue395));
                                       java.lang.Class recoveredValue410 = com.spire.presentation.packages.sprenr.class;
                                       java.lang.Object recoveredValue411 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue409), (java.lang.Class)(recoveredValue410));
                                       com.spire.presentation.packages.sprenr recoveredValue412 = (com.spire.presentation.packages.sprenr)((java.lang.Object)(recoveredValue411));
                                       com.spire.presentation.ITextFrameProperties recoveredValue413 = ((com.spire.presentation.packages.sprenr)(recoveredValue412)).getTextFrame();
                                       java.lang.Class recoveredValue414 = com.spire.presentation.packages.sprxbca.class;
                                       java.lang.Object recoveredValue415 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue413), (java.lang.Class)(recoveredValue414));
                                       com.spire.presentation.packages.sprxbca recoveredValue416 = (com.spire.presentation.packages.sprxbca)((java.lang.Object)(recoveredValue415));
                                       com.spire.presentation.packages.sprzkz recoveredValue417 = ((com.spire.presentation.packages.sprjpz)(recoveredValue378)).spr_u25A9__u2595_();
                                       com.spire.presentation.packages.sprzjz recoveredValue418 = ((com.spire.presentation.packages.sprjpz)(recoveredValue378)).spr_u222D__u2593_();
                                       com.spire.presentation.packages.sprokz recoveredValue419 = ((com.spire.presentation.packages.sprzjz)(recoveredValue418)).spr_u244A__u2595_();
                                       com.spire.presentation.packages.sprzjz recoveredValue420 = ((com.spire.presentation.packages.sprjpz)(recoveredValue378)).spr_u222D__u2593_();
                                       com.spire.presentation.packages.sprokz recoveredValue421 = ((com.spire.presentation.packages.sprzjz)(recoveredValue420)).spr_u2103__u2595_();
                                       ((com.spire.presentation.packages.sprxbca)(recoveredValue416)).spr_u2510__u3028_((com.spire.presentation.packages.sprzmz)(recoveredValue417), (com.spire.presentation.packages.sprokz)(recoveredValue419), (com.spire.presentation.packages.sprokz)(recoveredValue421));
                                       
                                       break joinrecoveredValue406;
                                    }
                                    }
                                    com.spire.presentation.packages.sprzjz recoveredValue423 = ((com.spire.presentation.packages.sprjpz)(recoveredValue378)).spr_u222D__u2593_();
                                    com.spire.presentation.packages.sprokz recoveredValue424 = ((com.spire.presentation.packages.sprzjz)(recoveredValue423)).spr_u2120__u2594_();
                                    if (recoveredValue424 == null) {
                                       
                                       break joinrecoveredValue397;
                                    } else {
                                       com.spire.presentation.packages.sprwvn recoveredValue426 = ((com.spire.presentation.collections.ShapeList)(this)).spr_uFE3B_;
                                       java.lang.Object recoveredValue427 = ((com.spire.presentation.packages.sprwvn)(recoveredValue426)).get((int)(recoveredValue395));
                                       java.lang.Class recoveredValue428 = com.spire.presentation.packages.sprenr.class;
                                       java.lang.Object recoveredValue429 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue427), (java.lang.Class)(recoveredValue428));
                                       com.spire.presentation.packages.sprenr recoveredValue430 = (com.spire.presentation.packages.sprenr)((java.lang.Object)(recoveredValue429));
                                       com.spire.presentation.ITextFrameProperties recoveredValue431 = ((com.spire.presentation.packages.sprenr)(recoveredValue430)).getTextFrame();
                                       java.lang.Class recoveredValue432 = com.spire.presentation.packages.sprxbca.class;
                                       java.lang.Object recoveredValue433 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue431), (java.lang.Class)(recoveredValue432));
                                       com.spire.presentation.packages.sprxbca recoveredValue434 = (com.spire.presentation.packages.sprxbca)((java.lang.Object)(recoveredValue433));
                                       com.spire.presentation.packages.sprzkz recoveredValue435 = ((com.spire.presentation.packages.sprjpz)(recoveredValue378)).spr_u25A9__u2595_();
                                       com.spire.presentation.packages.sprzjz recoveredValue436 = ((com.spire.presentation.packages.sprjpz)(recoveredValue378)).spr_u222D__u2593_();
                                       com.spire.presentation.packages.sprokz recoveredValue437 = ((com.spire.presentation.packages.sprzjz)(recoveredValue436)).spr_u2120__u2594_();
                                       com.spire.presentation.packages.sprzjz recoveredValue438 = ((com.spire.presentation.packages.sprjpz)(recoveredValue378)).spr_u222D__u2593_();
                                       com.spire.presentation.packages.sprokz recoveredValue439 = ((com.spire.presentation.packages.sprzjz)(recoveredValue438)).spr_u2103__u2595_();
                                       ((com.spire.presentation.packages.sprxbca)(recoveredValue434)).spr_u2510__u3028_((com.spire.presentation.packages.sprzmz)(recoveredValue435), (com.spire.presentation.packages.sprokz)(recoveredValue437), (com.spire.presentation.packages.sprokz)(recoveredValue439));
                                       
                                       break joinrecoveredValue397;
                                    }
                                 }
                                 }
                                 com.spire.presentation.packages.sprwvn recoveredValue441 = ((com.spire.presentation.collections.ShapeList)(this)).spr_uFE3B_;
                                 java.lang.Object recoveredValue442 = ((com.spire.presentation.packages.sprwvn)(recoveredValue441)).get((int)(recoveredValue395));
                                 java.lang.Class recoveredValue443 = com.spire.presentation.packages.sprenr.class;
                                 java.lang.Object recoveredValue444 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue442), (java.lang.Class)(recoveredValue443));
                                 com.spire.presentation.packages.sprenr recoveredValue445 = (com.spire.presentation.packages.sprenr)((java.lang.Object)(recoveredValue444));
                                 ((com.spire.presentation.ShapeNode)(recoveredValue445)).spr_u203C_ = null;
                                 recoveredValue550 = (int)(recoveredValue395);
                                 break joinrecoveredValue384;
                              } else {
                                 com.spire.presentation.packages.spryhz recoveredValue447 = ((com.spire.presentation.packages.sprjpz)(recoveredValue378)).spr_u2523__u00A7_();
                                 java.lang.String recoveredValue448 = ((com.spire.presentation.packages.spryhz)(recoveredValue447)).spr_u3028__u2594_();
                                 int recoveredValue449 = ((com.spire.presentation.packages.sprcjz)(arg1)).spr_u250B__u2594_((java.lang.String)(recoveredValue448));
                                 if (recoveredValue449 == -1) {
                                    com.spire.presentation.ShapeType recoveredValue450 = com.spire.presentation.ShapeType.RECTANGLE;
                                    com.spire.presentation.packages.sprdlz recoveredValue451 = ((com.spire.presentation.packages.sprjpz)(recoveredValue378)).spr_u2514__u2544_();
                                    float recoveredValue452 = ((com.spire.presentation.packages.sprdlz)(recoveredValue451)).spr_u2546__uFEFF__u2014_();
                                    com.spire.presentation.packages.sprdlz recoveredValue453 = ((com.spire.presentation.packages.sprjpz)(recoveredValue378)).spr_u2514__u2544_();
                                    float recoveredValue454 = ((com.spire.presentation.packages.sprdlz)(recoveredValue453)).spr_u3181_();
                                    com.spire.presentation.packages.sprdlz recoveredValue455 = ((com.spire.presentation.packages.sprjpz)(recoveredValue378)).spr_u2514__u2544_();
                                    float recoveredValue456 = ((com.spire.presentation.packages.sprdlz)(recoveredValue455)).spr_u222B__u00AC_();
                                    com.spire.presentation.packages.sprdlz recoveredValue457 = ((com.spire.presentation.packages.sprjpz)(recoveredValue378)).spr_u2514__u2544_();
                                    float recoveredValue458 = ((com.spire.presentation.packages.sprdlz)(recoveredValue457)).spr_u2525__uFEFF__u2014_();
                                    int recoveredValue459 = ((com.spire.presentation.collections.ShapeList)(this)).spr_u2018__u2154_((com.spire.presentation.ShapeType)(recoveredValue450), (float)(recoveredValue452), (float)(recoveredValue454), (float)(recoveredValue456), (float)(recoveredValue458));
                                    int recoveredValue460 = recoveredValue459;
                                    com.spire.presentation.packages.sprzkz recoveredValue461 = ((com.spire.presentation.packages.sprjpz)(recoveredValue378)).spr_u25A9__u2595_();
                                    joinrecoveredValue462: {
                              if (recoveredValue461 == null) {
                                       
                                       break joinrecoveredValue462;
                                    } else {
                                       com.spire.presentation.packages.sprwvn recoveredValue464 = ((com.spire.presentation.collections.ShapeList)(this)).spr_uFE3B_;
                                       java.lang.Object recoveredValue465 = ((com.spire.presentation.packages.sprwvn)(recoveredValue464)).get((int)(recoveredValue460));
                                       java.lang.Class recoveredValue466 = com.spire.presentation.packages.sprenr.class;
                                       java.lang.Object recoveredValue467 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue465), (java.lang.Class)(recoveredValue466));
                                       com.spire.presentation.packages.sprenr recoveredValue468 = (com.spire.presentation.packages.sprenr)((java.lang.Object)(recoveredValue467));
                                       ((com.spire.presentation.packages.sprenr)(recoveredValue468)).spr_u00B6_ = ((1 & 1) != 0);
                                       com.spire.presentation.packages.sprzjz recoveredValue469 = ((com.spire.presentation.packages.sprjpz)(recoveredValue378)).spr_u222D__u2593_();
                                       com.spire.presentation.packages.sprokz recoveredValue470 = ((com.spire.presentation.packages.sprzjz)(recoveredValue469)).spr_u244A__u2595_();
                                       joinrecoveredValue471: {
                                 if (recoveredValue470 == null) {
                                          
                                          break joinrecoveredValue471;
                                       } else {
                                          com.spire.presentation.packages.sprwvn recoveredValue473 = ((com.spire.presentation.collections.ShapeList)(this)).spr_uFE3B_;
                                          java.lang.Object recoveredValue474 = ((com.spire.presentation.packages.sprwvn)(recoveredValue473)).get((int)(recoveredValue460));
                                          java.lang.Class recoveredValue475 = com.spire.presentation.packages.sprenr.class;
                                          java.lang.Object recoveredValue476 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue474), (java.lang.Class)(recoveredValue475));
                                          com.spire.presentation.packages.sprenr recoveredValue477 = (com.spire.presentation.packages.sprenr)((java.lang.Object)(recoveredValue476));
                                          com.spire.presentation.ITextFrameProperties recoveredValue478 = ((com.spire.presentation.packages.sprenr)(recoveredValue477)).getTextFrame();
                                          java.lang.Class recoveredValue479 = com.spire.presentation.packages.sprxbca.class;
                                          java.lang.Object recoveredValue480 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue478), (java.lang.Class)(recoveredValue479));
                                          com.spire.presentation.packages.sprxbca recoveredValue481 = (com.spire.presentation.packages.sprxbca)((java.lang.Object)(recoveredValue480));
                                          com.spire.presentation.packages.sprzkz recoveredValue482 = ((com.spire.presentation.packages.sprjpz)(recoveredValue378)).spr_u25A9__u2595_();
                                          com.spire.presentation.packages.sprzjz recoveredValue483 = ((com.spire.presentation.packages.sprjpz)(recoveredValue378)).spr_u222D__u2593_();
                                          com.spire.presentation.packages.sprokz recoveredValue484 = ((com.spire.presentation.packages.sprzjz)(recoveredValue483)).spr_u244A__u2595_();
                                          com.spire.presentation.packages.sprzjz recoveredValue485 = ((com.spire.presentation.packages.sprjpz)(recoveredValue378)).spr_u222D__u2593_();
                                          com.spire.presentation.packages.sprokz recoveredValue486 = ((com.spire.presentation.packages.sprzjz)(recoveredValue485)).spr_u2103__u2595_();
                                          ((com.spire.presentation.packages.sprxbca)(recoveredValue481)).spr_u2510__u3028_((com.spire.presentation.packages.sprzmz)(recoveredValue482), (com.spire.presentation.packages.sprokz)(recoveredValue484), (com.spire.presentation.packages.sprokz)(recoveredValue486));
                                          
                                          break joinrecoveredValue471;
                                       }
                                       }
                                       com.spire.presentation.packages.sprzjz recoveredValue488 = ((com.spire.presentation.packages.sprjpz)(recoveredValue378)).spr_u222D__u2593_();
                                       com.spire.presentation.packages.sprokz recoveredValue489 = ((com.spire.presentation.packages.sprzjz)(recoveredValue488)).spr_u2120__u2594_();
                                       if (recoveredValue489 == null) {
                                          
                                          break joinrecoveredValue462;
                                       } else {
                                          com.spire.presentation.packages.sprwvn recoveredValue491 = ((com.spire.presentation.collections.ShapeList)(this)).spr_uFE3B_;
                                          java.lang.Object recoveredValue492 = ((com.spire.presentation.packages.sprwvn)(recoveredValue491)).get((int)(recoveredValue460));
                                          java.lang.Class recoveredValue493 = com.spire.presentation.packages.sprenr.class;
                                          java.lang.Object recoveredValue494 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue492), (java.lang.Class)(recoveredValue493));
                                          com.spire.presentation.packages.sprenr recoveredValue495 = (com.spire.presentation.packages.sprenr)((java.lang.Object)(recoveredValue494));
                                          com.spire.presentation.ITextFrameProperties recoveredValue496 = ((com.spire.presentation.packages.sprenr)(recoveredValue495)).getTextFrame();
                                          java.lang.Class recoveredValue497 = com.spire.presentation.packages.sprxbca.class;
                                          java.lang.Object recoveredValue498 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue496), (java.lang.Class)(recoveredValue497));
                                          com.spire.presentation.packages.sprxbca recoveredValue499 = (com.spire.presentation.packages.sprxbca)((java.lang.Object)(recoveredValue498));
                                          com.spire.presentation.packages.sprzkz recoveredValue500 = ((com.spire.presentation.packages.sprjpz)(recoveredValue378)).spr_u25A9__u2595_();
                                          com.spire.presentation.packages.sprzjz recoveredValue501 = ((com.spire.presentation.packages.sprjpz)(recoveredValue378)).spr_u222D__u2593_();
                                          com.spire.presentation.packages.sprokz recoveredValue502 = ((com.spire.presentation.packages.sprzjz)(recoveredValue501)).spr_u2120__u2594_();
                                          com.spire.presentation.packages.sprzjz recoveredValue503 = ((com.spire.presentation.packages.sprjpz)(recoveredValue378)).spr_u222D__u2593_();
                                          com.spire.presentation.packages.sprokz recoveredValue504 = ((com.spire.presentation.packages.sprzjz)(recoveredValue503)).spr_u2103__u2595_();
                                          ((com.spire.presentation.packages.sprxbca)(recoveredValue499)).spr_u2510__u3028_((com.spire.presentation.packages.sprzmz)(recoveredValue500), (com.spire.presentation.packages.sprokz)(recoveredValue502), (com.spire.presentation.packages.sprokz)(recoveredValue504));
                                          
                                          break joinrecoveredValue462;
                                       }
                                    }
                                    }
                                    com.spire.presentation.packages.sprwvn recoveredValue506 = ((com.spire.presentation.collections.ShapeList)(this)).spr_uFE3B_;
                                    java.lang.Object recoveredValue507 = ((com.spire.presentation.packages.sprwvn)(recoveredValue506)).get((int)(recoveredValue460));
                                    java.lang.Class recoveredValue508 = com.spire.presentation.packages.sprenr.class;
                                    java.lang.Object recoveredValue509 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue507), (java.lang.Class)(recoveredValue508));
                                    com.spire.presentation.packages.sprenr recoveredValue510 = (com.spire.presentation.packages.sprenr)((java.lang.Object)(recoveredValue509));
                                    ((com.spire.presentation.ShapeNode)(recoveredValue510)).spr_u203C_ = null;
                                    recoveredValue550 = (int)(recoveredValue460);
                                    break joinrecoveredValue384;
                                 } else {
                                    com.spire.presentation.ShapeType recoveredValue512 = com.spire.presentation.ShapeType.RECTANGLE;
                                    com.spire.presentation.IActivePresentation recoveredValue513 = ((com.spire.presentation.collections.ShapeList)(this)).spr_u2122_;
                                    com.spire.presentation.Presentation recoveredValue514 = ((com.spire.presentation.IActivePresentation)(recoveredValue513)).getPresentation();
                                    com.spire.presentation.packages.sprrbca recoveredValue515 = ((com.spire.presentation.Presentation)(recoveredValue514)).spr_u2547__u2154_();
                                    com.spire.presentation.collections.ImageCollection recoveredValue516 = ((com.spire.presentation.packages.sprrbca)(recoveredValue515)).spr_u251C__u2155_();
                                    com.spire.presentation.packages.spryhz recoveredValue517 = ((com.spire.presentation.packages.sprjpz)(recoveredValue378)).spr_u2523__u00A7_();
                                    java.lang.String recoveredValue518 = ((com.spire.presentation.packages.spryhz)(recoveredValue517)).spr_u3028__u2594_();
                                    int recoveredValue519 = ((com.spire.presentation.packages.sprcjz)(arg1)).spr_u250B__u2594_((java.lang.String)(recoveredValue518));
                                    com.spire.presentation.drawing.IImageData recoveredValue520 = ((com.spire.presentation.collections.ImageCollection)(recoveredValue516)).get((int)(recoveredValue519));
                                    java.lang.Class recoveredValue521 = com.spire.presentation.packages.sprrar.class;
                                    java.lang.Object recoveredValue522 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue520), (java.lang.Class)(recoveredValue521));
                                    com.spire.presentation.drawing.IImageData recoveredValue523 = (com.spire.presentation.drawing.IImageData)((java.lang.Object)(recoveredValue522));
                                    com.spire.presentation.packages.sprgeja recoveredValue533 = new com.spire.presentation.packages.sprgeja((float)((((com.spire.presentation.packages.sprdlz)((((com.spire.presentation.packages.sprjpz)(recoveredValue378)).spr_u2514__u2544_()))).spr_u2546__uFEFF__u2014_())), (float)((((com.spire.presentation.packages.sprdlz)((((com.spire.presentation.packages.sprjpz)(recoveredValue378)).spr_u2514__u2544_()))).spr_u3181_())), (float)((((com.spire.presentation.packages.sprdlz)((((com.spire.presentation.packages.sprjpz)(recoveredValue378)).spr_u2514__u2544_()))).spr_u222B__u00AC_())), (float)((((com.spire.presentation.packages.sprdlz)((((com.spire.presentation.packages.sprjpz)(recoveredValue378)).spr_u2514__u2544_()))).spr_u2525__uFEFF__u2014_())));
                                    int recoveredValue534 = ((com.spire.presentation.collections.ShapeList)(this)).spr_u3027__u2153_((com.spire.presentation.ShapeType)(recoveredValue512), (com.spire.presentation.drawing.IImageData)(recoveredValue523), (com.spire.presentation.packages.sprgeja)(recoveredValue533));
                                    int recoveredValue535 = recoveredValue534;
                                    com.spire.presentation.packages.sprwvn recoveredValue536 = ((com.spire.presentation.collections.ShapeList)(this)).spr_uFE3B_;
                                    java.lang.Object recoveredValue537 = ((com.spire.presentation.packages.sprwvn)(recoveredValue536)).get((int)(recoveredValue535));
                                    java.lang.Class recoveredValue538 = com.spire.presentation.SlidePicture.class;
                                    java.lang.Object recoveredValue539 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue537), (java.lang.Class)(recoveredValue538));
                                    com.spire.presentation.SlidePicture recoveredValue540 = (com.spire.presentation.SlidePicture)((java.lang.Object)(recoveredValue539));
                                    ((com.spire.presentation.ShapeNode)(recoveredValue540)).spr_u203C_ = null;
                                    com.spire.presentation.packages.sprwvn recoveredValue541 = ((com.spire.presentation.collections.ShapeList)(this)).spr_uFE3B_;
                                    java.lang.Object recoveredValue542 = ((com.spire.presentation.packages.sprwvn)(recoveredValue541)).get((int)(recoveredValue535));
                                    java.lang.Class recoveredValue543 = com.spire.presentation.SlidePicture.class;
                                    java.lang.Object recoveredValue544 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue542), (java.lang.Class)(recoveredValue543));
                                    com.spire.presentation.SlidePicture recoveredValue545 = (com.spire.presentation.SlidePicture)((java.lang.Object)(recoveredValue544));
                                    com.spire.presentation.TextLineFormat recoveredValue546 = ((com.spire.presentation.SlidePicture)(recoveredValue545)).getLine();
                                    com.spire.presentation.drawing.LineFillFormat recoveredValue547 = ((com.spire.presentation.TextLineFormat)(recoveredValue546)).getFillFormat();
                                    com.spire.presentation.drawing.FillFormatType recoveredValue548 = com.spire.presentation.drawing.FillFormatType.NONE;
                                    ((com.spire.presentation.drawing.LineFillFormat)(recoveredValue547)).setFillType((com.spire.presentation.drawing.FillFormatType)(recoveredValue548));
                                    recoveredValue550 = (int)(recoveredValue535);
                                    break joinrecoveredValue384;
                                 }
                              }
                              }
                              com.spire.presentation.packages.sprgmz recoveredValue551 = ((com.spire.presentation.packages.sprjpz)(recoveredValue378)).spr_u253A__u2592_();
                              com.spire.presentation.packages.sprgmz recoveredValue552 = com.spire.presentation.packages.sprgmz.spr_u2021_;
                              if (((java.lang.Object)(recoveredValue551)) == ((java.lang.Object)(recoveredValue552))) {
                                 continue looprecoveredValue3;
                              } else {
                                 com.spire.presentation.IShape recoveredValue553 = ((com.spire.presentation.collections.ShapeList)(this)).get((int)(recoveredValue550));
                                 java.lang.Class recoveredValue554 = com.spire.presentation.Shape.class;
                                 java.lang.Object recoveredValue555 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue553), (java.lang.Class)(recoveredValue554));
                                 com.spire.presentation.Shape recoveredValue556 = (com.spire.presentation.Shape)((java.lang.Object)(recoveredValue555));
                                 int recoveredValue558;
                                 com.spire.presentation.PlaceholderEx recoveredValue559 = new com.spire.presentation.PlaceholderEx((switch (0) { default -> {
                                    recoveredValue558 = recoveredValue10 + (1);
                                    yield (com.spire.presentation.packages.sprjpz)(recoveredValue378);
                                 } }), (int)(recoveredValue10));
                                 ((com.spire.presentation.Shape)(recoveredValue556)).spr_u2042_ = recoveredValue559;
                                 java.util.Iterator recoveredValue560 = (java.util.Iterator)(recoveredValue2);
                                 recoveredValue4 = recoveredValue560;
                                 continue looprecoveredValue5;
                              }
                           } else {
                              java.util.Iterator recoveredValue561 = (java.util.Iterator)(recoveredValue2);
                              recoveredValue4 = recoveredValue561;
                              continue looprecoveredValue5;
                           }
                        }
                     } else {
                        com.spire.presentation.packages.sprglz recoveredValue562 = (com.spire.presentation.packages.sprglz)((java.lang.Object)(recoveredValue9));
                        com.spire.presentation.packages.sprglz recoveredValue563 = recoveredValue562;
                        com.spire.presentation.ShapeType recoveredValue564 = com.spire.presentation.ShapeType.ELLIPSE;
                        com.spire.presentation.packages.sprdlz recoveredValue565 = ((com.spire.presentation.packages.sprglz)(recoveredValue563)).spr_u2514__u2544_();
                        float recoveredValue566 = ((com.spire.presentation.packages.sprdlz)(recoveredValue565)).spr_u2546__uFEFF__u2014_();
                        com.spire.presentation.packages.sprdlz recoveredValue567 = ((com.spire.presentation.packages.sprglz)(recoveredValue563)).spr_u2514__u2544_();
                        float recoveredValue568 = ((com.spire.presentation.packages.sprdlz)(recoveredValue567)).spr_u3181_();
                        com.spire.presentation.packages.sprdlz recoveredValue569 = ((com.spire.presentation.packages.sprglz)(recoveredValue563)).spr_u2514__u2544_();
                        float recoveredValue570 = ((com.spire.presentation.packages.sprdlz)(recoveredValue569)).spr_u222B__u00AC_();
                        com.spire.presentation.packages.sprdlz recoveredValue571 = ((com.spire.presentation.packages.sprglz)(recoveredValue563)).spr_u2514__u2544_();
                        float recoveredValue572 = ((com.spire.presentation.packages.sprdlz)(recoveredValue571)).spr_u2525__uFEFF__u2014_();
                        int recoveredValue573 = ((com.spire.presentation.collections.ShapeList)(this)).spr_u2018__u2154_((com.spire.presentation.ShapeType)(recoveredValue564), (float)(recoveredValue566), (float)(recoveredValue568), (float)(recoveredValue570), (float)(recoveredValue572));
                        int recoveredValue574 = recoveredValue573;
                        com.spire.presentation.packages.sprwvn recoveredValue575 = ((com.spire.presentation.collections.ShapeList)(this)).spr_uFE3B_;
                        java.lang.Object recoveredValue576 = ((com.spire.presentation.packages.sprwvn)(recoveredValue575)).get((int)(recoveredValue574));
                        java.lang.Class recoveredValue577 = com.spire.presentation.packages.sprenr.class;
                        java.lang.Object recoveredValue578 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue576), (java.lang.Class)(recoveredValue577));
                        com.spire.presentation.packages.sprenr recoveredValue579 = (com.spire.presentation.packages.sprenr)((java.lang.Object)(recoveredValue578));
                        com.spire.presentation.packages.sprzjz recoveredValue580 = ((com.spire.presentation.packages.sprglz)(recoveredValue563)).spr_u222D__u2593_();
                        com.spire.presentation.packages.sprokz recoveredValue581 = ((com.spire.presentation.packages.sprzjz)(recoveredValue580)).spr_u244A__u2595_();
                        com.spire.presentation.packages.sprzjz recoveredValue582 = ((com.spire.presentation.packages.sprglz)(recoveredValue563)).spr_u222D__u2593_();
                        com.spire.presentation.packages.sprokz recoveredValue583 = ((com.spire.presentation.packages.sprzjz)(recoveredValue582)).spr_u2103__u2595_();
                        ((com.spire.presentation.packages.sprenr)(recoveredValue579)).spr_u215A__u253F_((com.spire.presentation.packages.sprokz)(recoveredValue581), (com.spire.presentation.packages.sprokz)(recoveredValue583), (com.spire.presentation.packages.sprcjz)(arg1), (com.spire.presentation.packages.sprzmz)(recoveredValue563));
                        com.spire.presentation.packages.sprwvn recoveredValue584 = ((com.spire.presentation.collections.ShapeList)(this)).spr_uFE3B_;
                        java.lang.Object recoveredValue585 = ((com.spire.presentation.packages.sprwvn)(recoveredValue584)).get((int)(recoveredValue574));
                        java.lang.Class recoveredValue586 = com.spire.presentation.packages.sprenr.class;
                        java.lang.Object recoveredValue587 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue585), (java.lang.Class)(recoveredValue586));
                        com.spire.presentation.packages.sprenr recoveredValue588 = (com.spire.presentation.packages.sprenr)((java.lang.Object)(recoveredValue587));
                        com.spire.presentation.packages.sprzjz recoveredValue589 = ((com.spire.presentation.packages.sprglz)(recoveredValue563)).spr_u222D__u2593_();
                        com.spire.presentation.packages.sprokz recoveredValue590 = ((com.spire.presentation.packages.sprzjz)(recoveredValue589)).spr_u2120__u2594_();
                        com.spire.presentation.packages.sprzjz recoveredValue591 = ((com.spire.presentation.packages.sprglz)(recoveredValue563)).spr_u222D__u2593_();
                        com.spire.presentation.packages.sprokz recoveredValue592 = ((com.spire.presentation.packages.sprzjz)(recoveredValue591)).spr_u2103__u2595_();
                        ((com.spire.presentation.packages.sprenr)(recoveredValue588)).spr_u215A__u253F_((com.spire.presentation.packages.sprokz)(recoveredValue590), (com.spire.presentation.packages.sprokz)(recoveredValue592), (com.spire.presentation.packages.sprcjz)(arg1), (com.spire.presentation.packages.sprzmz)(recoveredValue563));
                        java.util.Iterator recoveredValue593 = (java.util.Iterator)(recoveredValue2);
                        recoveredValue4 = recoveredValue593;
                        continue looprecoveredValue5;
                     }
                  } else {
                     com.spire.presentation.packages.sprzhz recoveredValue594 = (com.spire.presentation.packages.sprzhz)((java.lang.Object)(recoveredValue9));
                     com.spire.presentation.packages.sprzhz recoveredValue595 = recoveredValue594;
                     com.spire.presentation.ShapeType recoveredValue596 = com.spire.presentation.ShapeType.ELLIPSE;
                     com.spire.presentation.packages.sprdlz recoveredValue597 = ((com.spire.presentation.packages.sprzhz)(recoveredValue595)).spr_u2514__u2544_();
                     float recoveredValue598 = ((com.spire.presentation.packages.sprdlz)(recoveredValue597)).spr_u2546__uFEFF__u2014_();
                     com.spire.presentation.packages.sprdlz recoveredValue599 = ((com.spire.presentation.packages.sprzhz)(recoveredValue595)).spr_u2514__u2544_();
                     float recoveredValue600 = ((com.spire.presentation.packages.sprdlz)(recoveredValue599)).spr_u3181_();
                     com.spire.presentation.packages.sprdlz recoveredValue601 = ((com.spire.presentation.packages.sprzhz)(recoveredValue595)).spr_u2514__u2544_();
                     float recoveredValue602 = ((com.spire.presentation.packages.sprdlz)(recoveredValue601)).spr_u222B__u00AC_();
                     com.spire.presentation.packages.sprdlz recoveredValue603 = ((com.spire.presentation.packages.sprzhz)(recoveredValue595)).spr_u2514__u2544_();
                     float recoveredValue604 = ((com.spire.presentation.packages.sprdlz)(recoveredValue603)).spr_u2525__uFEFF__u2014_();
                     int recoveredValue605 = ((com.spire.presentation.collections.ShapeList)(this)).spr_u2018__u2154_((com.spire.presentation.ShapeType)(recoveredValue596), (float)(recoveredValue598), (float)(recoveredValue600), (float)(recoveredValue602), (float)(recoveredValue604));
                     int recoveredValue606 = recoveredValue605;
                     com.spire.presentation.packages.sprwvn recoveredValue607 = ((com.spire.presentation.collections.ShapeList)(this)).spr_uFE3B_;
                     java.lang.Object recoveredValue608 = ((com.spire.presentation.packages.sprwvn)(recoveredValue607)).get((int)(recoveredValue606));
                     java.lang.Class recoveredValue609 = com.spire.presentation.packages.sprenr.class;
                     java.lang.Object recoveredValue610 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue608), (java.lang.Class)(recoveredValue609));
                     com.spire.presentation.packages.sprenr recoveredValue611 = (com.spire.presentation.packages.sprenr)((java.lang.Object)(recoveredValue610));
                     com.spire.presentation.packages.sprzjz recoveredValue612 = ((com.spire.presentation.packages.sprzhz)(recoveredValue595)).spr_u222D__u2593_();
                     com.spire.presentation.packages.sprokz recoveredValue613 = ((com.spire.presentation.packages.sprzjz)(recoveredValue612)).spr_u244A__u2595_();
                     com.spire.presentation.packages.sprzjz recoveredValue614 = ((com.spire.presentation.packages.sprzhz)(recoveredValue595)).spr_u222D__u2593_();
                     com.spire.presentation.packages.sprokz recoveredValue615 = ((com.spire.presentation.packages.sprzjz)(recoveredValue614)).spr_u2103__u2595_();
                     ((com.spire.presentation.packages.sprenr)(recoveredValue611)).spr_u215A__u253F_((com.spire.presentation.packages.sprokz)(recoveredValue613), (com.spire.presentation.packages.sprokz)(recoveredValue615), (com.spire.presentation.packages.sprcjz)(arg1), (com.spire.presentation.packages.sprzmz)(recoveredValue595));
                     com.spire.presentation.packages.sprwvn recoveredValue616 = ((com.spire.presentation.collections.ShapeList)(this)).spr_uFE3B_;
                     java.lang.Object recoveredValue617 = ((com.spire.presentation.packages.sprwvn)(recoveredValue616)).get((int)(recoveredValue606));
                     java.lang.Class recoveredValue618 = com.spire.presentation.packages.sprenr.class;
                     java.lang.Object recoveredValue619 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue617), (java.lang.Class)(recoveredValue618));
                     com.spire.presentation.packages.sprenr recoveredValue620 = (com.spire.presentation.packages.sprenr)((java.lang.Object)(recoveredValue619));
                     com.spire.presentation.packages.sprzjz recoveredValue621 = ((com.spire.presentation.packages.sprzhz)(recoveredValue595)).spr_u222D__u2593_();
                     com.spire.presentation.packages.sprokz recoveredValue622 = ((com.spire.presentation.packages.sprzjz)(recoveredValue621)).spr_u2120__u2594_();
                     com.spire.presentation.packages.sprzjz recoveredValue623 = ((com.spire.presentation.packages.sprzhz)(recoveredValue595)).spr_u222D__u2593_();
                     com.spire.presentation.packages.sprokz recoveredValue624 = ((com.spire.presentation.packages.sprzjz)(recoveredValue623)).spr_u2103__u2595_();
                     ((com.spire.presentation.packages.sprenr)(recoveredValue620)).spr_u215A__u253F_((com.spire.presentation.packages.sprokz)(recoveredValue622), (com.spire.presentation.packages.sprokz)(recoveredValue624), (com.spire.presentation.packages.sprcjz)(arg1), (com.spire.presentation.packages.sprzmz)(recoveredValue595));
                     java.util.Iterator recoveredValue625 = (java.util.Iterator)(recoveredValue2);
                     recoveredValue4 = recoveredValue625;
                     continue looprecoveredValue5;
                  }
               } else {
                  com.spire.presentation.packages.sprypz recoveredValue626 = (com.spire.presentation.packages.sprypz)((java.lang.Object)(recoveredValue9));
                  com.spire.presentation.packages.sprypz recoveredValue627 = recoveredValue626;
                  com.spire.presentation.ShapeType recoveredValue628 = com.spire.presentation.ShapeType.RECTANGLE;
                  com.spire.presentation.packages.sprdlz recoveredValue629 = ((com.spire.presentation.packages.sprypz)(recoveredValue627)).spr_u2514__u2544_();
                  float recoveredValue630 = ((com.spire.presentation.packages.sprdlz)(recoveredValue629)).spr_u2546__uFEFF__u2014_();
                  com.spire.presentation.packages.sprdlz recoveredValue631 = ((com.spire.presentation.packages.sprypz)(recoveredValue627)).spr_u2514__u2544_();
                  float recoveredValue632 = ((com.spire.presentation.packages.sprdlz)(recoveredValue631)).spr_u3181_();
                  com.spire.presentation.packages.sprdlz recoveredValue633 = ((com.spire.presentation.packages.sprypz)(recoveredValue627)).spr_u2514__u2544_();
                  float recoveredValue634 = ((com.spire.presentation.packages.sprdlz)(recoveredValue633)).spr_u222B__u00AC_();
                  com.spire.presentation.packages.sprdlz recoveredValue635 = ((com.spire.presentation.packages.sprypz)(recoveredValue627)).spr_u2514__u2544_();
                  float recoveredValue636 = ((com.spire.presentation.packages.sprdlz)(recoveredValue635)).spr_u2525__uFEFF__u2014_();
                  int recoveredValue637 = ((com.spire.presentation.collections.ShapeList)(this)).spr_u2018__u2154_((com.spire.presentation.ShapeType)(recoveredValue628), (float)(recoveredValue630), (float)(recoveredValue632), (float)(recoveredValue634), (float)(recoveredValue636));
                  int recoveredValue638 = recoveredValue637;
                  com.spire.presentation.packages.sprwvn recoveredValue639 = ((com.spire.presentation.collections.ShapeList)(this)).spr_uFE3B_;
                  java.lang.Object recoveredValue640 = ((com.spire.presentation.packages.sprwvn)(recoveredValue639)).get((int)(recoveredValue638));
                  java.lang.Class recoveredValue641 = com.spire.presentation.packages.sprenr.class;
                  java.lang.Object recoveredValue642 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue640), (java.lang.Class)(recoveredValue641));
                  com.spire.presentation.packages.sprenr recoveredValue643 = (com.spire.presentation.packages.sprenr)((java.lang.Object)(recoveredValue642));
                  com.spire.presentation.packages.sprzjz recoveredValue644 = ((com.spire.presentation.packages.sprypz)(recoveredValue627)).spr_u222D__u2593_();
                  com.spire.presentation.packages.sprokz recoveredValue645 = ((com.spire.presentation.packages.sprzjz)(recoveredValue644)).spr_u244A__u2595_();
                  com.spire.presentation.packages.sprzjz recoveredValue646 = ((com.spire.presentation.packages.sprypz)(recoveredValue627)).spr_u222D__u2593_();
                  com.spire.presentation.packages.sprokz recoveredValue647 = ((com.spire.presentation.packages.sprzjz)(recoveredValue646)).spr_u2103__u2595_();
                  ((com.spire.presentation.packages.sprenr)(recoveredValue643)).spr_u215A__u253F_((com.spire.presentation.packages.sprokz)(recoveredValue645), (com.spire.presentation.packages.sprokz)(recoveredValue647), (com.spire.presentation.packages.sprcjz)(arg1), (com.spire.presentation.packages.sprzmz)(recoveredValue627));
                  com.spire.presentation.packages.sprwvn recoveredValue648 = ((com.spire.presentation.collections.ShapeList)(this)).spr_uFE3B_;
                  java.lang.Object recoveredValue649 = ((com.spire.presentation.packages.sprwvn)(recoveredValue648)).get((int)(recoveredValue638));
                  java.lang.Class recoveredValue650 = com.spire.presentation.packages.sprenr.class;
                  java.lang.Object recoveredValue651 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue649), (java.lang.Class)(recoveredValue650));
                  com.spire.presentation.packages.sprenr recoveredValue652 = (com.spire.presentation.packages.sprenr)((java.lang.Object)(recoveredValue651));
                  com.spire.presentation.packages.sprzjz recoveredValue653 = ((com.spire.presentation.packages.sprypz)(recoveredValue627)).spr_u222D__u2593_();
                  com.spire.presentation.packages.sprokz recoveredValue654 = ((com.spire.presentation.packages.sprzjz)(recoveredValue653)).spr_u2120__u2594_();
                  com.spire.presentation.packages.sprzjz recoveredValue655 = ((com.spire.presentation.packages.sprypz)(recoveredValue627)).spr_u222D__u2593_();
                  com.spire.presentation.packages.sprokz recoveredValue656 = ((com.spire.presentation.packages.sprzjz)(recoveredValue655)).spr_u2103__u2595_();
                  ((com.spire.presentation.packages.sprenr)(recoveredValue652)).spr_u215A__u253F_((com.spire.presentation.packages.sprokz)(recoveredValue654), (com.spire.presentation.packages.sprokz)(recoveredValue656), (com.spire.presentation.packages.sprcjz)(arg1), (com.spire.presentation.packages.sprzmz)(recoveredValue627));
                  java.util.Iterator recoveredValue657 = (java.util.Iterator)(recoveredValue2);
                  recoveredValue4 = recoveredValue657;
                  continue looprecoveredValue5;
               }
            }
         }
      }
   }


   public void addShape(Shape shape) throws Exception {
      if (shape instanceof sprenr || shape instanceof sprmsca) {
         if (shape instanceof sprenr) {
            sprdpz sprdpz = new sprdpz(new sprhdn(), null);
            shape.spr_u232C__u2540_/* $VF was: spr⌬╀ */(sprdpz);
         }

         String s = this.spr_u2023_.spr_uFE3B_.spr_u25A0__u250E_/* $VF was: spr■┎ */();
         String s9;
         String s10;
         if (shape instanceof sprenr) {
            s9 = "sp";
            s10 = s;
         } else {
            s9 = "cxnSp";
            s10 = s;
         }

         sprhfr a = this.spr_u2023_.spr_uFE3B_.spr_u25A1__u253B_/* $VF was: spr□┻ */(s9, s10);
         a.spr_u252A__u253B_/* $VF was: spr┪┻ */(shape.spr_uFE3B_.spr_u2449__u253B_/* $VF was: spr⑉┻ */());
         a.spr_u2515__u253B_/* $VF was: spr┕┻ */();
         a.spr_u215B__u253A_/* $VF was: spr⅛┺ */();
         ShapeNode ax = (ShapeNode)spr_u322B__u20E1__u3028_/* $VF was: spr㈫⃡〨 */(this.spr_u2023_.getSlide(), a, null);
         ax.spr_u2447__u253F_/* $VF was: spr⑇┿ */(shape.spr_u00AE__u2540_/* $VF was: spr®╀ */());
         ax.setShapeType(shape instanceof sprenr ? ((sprenr)shape).getShapeType() : ((sprmsca)shape).getShapeType());
         ax.spr_u253E__u253F_/* $VF was: spr┾┿ */(this.spr_u2023_.getSlide().spr_u232B__u2153_/* $VF was: spr⌫⅓ */());
         this.spr_u253E__u2153_/* $VF was: spr┾⅓ */(ax);
      }

      if (shape instanceof SlidePicture) {
         sprhfr sprhfr = this.spr_u2023_.spr_uFE3B_.spr_u25A1__u253B_/* $VF was: spr□┻ */("pic", this.spr_u2023_.spr_uFE3B_.spr_u25A0__u250E_/* $VF was: spr■┎ */());
         String s4 = "http://schemas.openxmlformats.org/drawingml/2006/main";
         String s7 = this.spr_u2023_.spr_uFE3B_.spr_u25A0__u250E_/* $VF was: spr■┎ */();
         Object[] aobject = new Object[2];
         boolean flag2 = true;
         aobject[0] = this.spr_u2023_.spr_uFE3B_.spr_u233E__u253B_/* $VF was: spr⌾┻ */(s7);
         aobject[1] = this.spr_u2023_.spr_uFE3B_.spr_u233E__u253B_/* $VF was: spr⌾┻ */(s4);
         sprhfr.spr_u252A__u253B_/* $VF was: spr┪┻ */(
            String.format(
               "<%1$s:nvPicPr><%1$s:cNvPr id=\"0\" name=\"New picture\" /><%1$s:cNvPicPr /><%1$s:nvPr /></%1$s:nvPicPr><%1$s:blipFill><%2$s:blip /><%2$s:stretch><%2$s:fillRect /></%2$s:stretch></%1$s:blipFill><%1$s:spPr><%2$s:xfrm><%2$s:off x=\"0\" y=\"0\" /><%2$s:ext cx=\"914400\" cy=\"914400\" /></%2$s:xfrm><%2$s:prstGeom prst=\"rect\"/><%2$s:ln><%2$s:solidFill><%2$s:schemeClr val=\"tx2\"><%2$s:lumMod val=\"60000\" /><%2$s:lumOff val=\"40000\" /></%2$s:schemeClr></%2$s:solidFill></%2$s:ln></%1$s:spPr>",
               aobject
            )
         );
         sprhfr.spr_u2515__u253B_/* $VF was: spr┕┻ */();
         sprhfr.spr_u215B__u253A_/* $VF was: spr⅛┺ */();
         ShapeNode a = (ShapeNode)spr_u322B__u20E1__u3028_/* $VF was: spr㈫⃡〨 */(this.spr_u2023_.getSlide(), sprhfr, null);
         a.spr_u2447__u253F_/* $VF was: spr⑇┿ */(shape.spr_u00AE__u2540_/* $VF was: spr®╀ */());
         a.setShapeType(((SlidePicture)shape).getShapeType());
         a.spr_u253E__u253F_/* $VF was: spr┾┿ */(this.spr_u2023_.getSlide().spr_u232B__u2153_/* $VF was: spr⌫⅓ */());
         SlidePicture ax;
         (ax = (SlidePicture)a).spr_u00AC_ = (ShapeCollection)this;
         IImageData axx;
         ShapeList shapelist1;
         if (((sprrar)(axx = ((SlidePicture)shape).getPictureFill().getPicture().getEmbedImage())).spr_u2031_
            == this.spr_u2122_.getPresentation().spr_u2547__u2154_/* $VF was: spr╇⅔ */()) {
            shapelist1 = this;
            ax.getPictureFill().getPicture().setEmbedImage(axx);
         } else {
            shapelist1 = this;
            IImageData iimagedata1 = this.spr_u2122_.getPresentation().getImages().append(axx.getImage());
            ax.getPictureFill().getPicture().setEmbedImage(iimagedata1);
         }

         shapelist1.spr_u253E__u2153_/* $VF was: spr┾⅓ */(ax);
      }

      if (shape instanceof sprebca) {
         String s1 = this.spr_u2023_.spr_uFE3B_.spr_u25A0__u250E_/* $VF was: spr■┎ */();
         sprhfr sprhfr;
         sprhfr sprhfrx = sprhfr = this.spr_u2023_.spr_uFE3B_.spr_u25A1__u253B_/* $VF was: spr□┻ */("graphicFrame", s1);
         sprhfrx.spr_u252A__u253B_/* $VF was: spr┪┻ */(shape.spr_uFE3B_.spr_u2449__u253B_/* $VF was: spr⑉┻ */());
         sprhfrx.spr_u2515__u253B_/* $VF was: spr┕┻ */();
         sprhfrx.spr_u215B__u253A_/* $VF was: spr⅛┺ */();
         sprebca sprebca;
         (sprebca = (sprebca)spr_u322B__u20E1__u3028_/* $VF was: spr㈫⃡〨 */(this.spr_u2023_.getSlide(), sprhfr, null)).spr_u2327_ = ((sprebca)shape).spr_u2327_;
         sprebca.spr_u2504__u233E_/* $VF was: spr┄⌾ */(true);
         sprebca.spr_u253E__u253F_/* $VF was: spr┾┿ */(this.spr_u2023_.getSlide().spr_u232B__u2153_/* $VF was: spr⌫⅓ */());
         sprebca.spr_u00A9_ = ((sprebca)shape).spr_u2532__u3028_/* $VF was: spr┲〨 */();
         sprebca.setDisplayBlanksAs(((sprebca)shape).getDisplayBlanksAs());
         sprebca.spr_u00B6_.spr_u00A9_ = ((sprebca)shape).spr_u00B6_.spr_u00A9_;
         sprebca.spr_u00B6_.spr_u2019_ = ((sprebca)shape).spr_u00B6_.spr_u2019_;
         this.spr_u253E__u2153_/* $VF was: spr┾⅓ */(sprebca);
      }

      if (shape instanceof sprdgca) {
         String s2 = this.spr_u2023_.spr_uFE3B_.spr_u25A0__u250E_/* $VF was: spr■┎ */();
         String s5 = "http://schemas.openxmlformats.org/drawingml/2006/main";
         sprhfr sprhfrxxxx;
         sprhfr sprhfrx = sprhfrxxxx = this.spr_u2023_.spr_uFE3B_.spr_u25A1__u253B_/* $VF was: spr□┻ */("graphicFrame", s2);
         Object[] aobject1 = new Object[2];
         boolean flag = true;
         aobject1[0] = this.spr_u2023_.spr_uFE3B_.spr_u233E__u253B_/* $VF was: spr⌾┻ */(s2);
         aobject1[1] = this.spr_u2023_.spr_uFE3B_.spr_u233E__u253B_/* $VF was: spr⌾┻ */(s5);
         sprhfrx.spr_u252A__u253B_/* $VF was: spr┪┻ */(
            String.format(
               "<%1$s:nvGraphicFramePr><%1$s:cNvPr id=\"0\" name=\"New Table\" /><%1$s:cNvGraphicFramePr><%2$s:graphicFrameLocks noGrp=\"1\" /></%1$s:cNvGraphicFramePr><%1$s:nvPr /></%1$s:nvGraphicFramePr><%1$s:xfrm><%2$s:off x=\"0\" y=\"0\" /><%2$s:ext cx=\"6096000\" cy=\"370840\" /></%1$s:xfrm><%2$s:graphic><%2$s:graphicData uri=\"htt%1$s://schemas.openxmlformats.org/drawingml/2006/table\"><%2$s:tbl><%2$s:tblPr firstRow=\"1\" bandRow=\"1\" /><%2$s:tblGrid><%2$s:gridCol w=\"6096000\" /></%2$s:tblGrid><%2$s:tr h=\"370840\"><%2$s:tc><%2$s:txBody><%2$s:bodyPr /><%2$s:lstStyle /><%2$s:p><%2$s:endParaRPr dirty=\"0\" /></%2$s:p></%2$s:txBody><%2$s:tcPr /></%2$s:tc></%2$s:tr></%2$s:tbl></%2$s:graphicData></%2$s:graphic>",
               aobject1
            )
         );
         sprhfrxxxx.spr_u252A__u253B_/* $VF was: spr┪┻ */(shape.spr_uFE3B_.spr_u2449__u253B_/* $VF was: spr⑉┻ */());
         sprhfrxxxx.spr_u2515__u253B_/* $VF was: spr┕┻ */();
         sprhfrxxxx.spr_u215B__u253A_/* $VF was: spr⅛┺ */();
         sprdgca sprdgca;
         if ((sprdgca = (sprdgca)spr_u322B__u20E1__u3028_/* $VF was: spr㈫⃡〨 */(this.spr_u2023_.getSlide(), sprhfrxxxx, null)).getTagsList() != null && shape.getTagsList() != null) {
            int i1 = 0;
            sprdgca.spr_u215D__u253F_/* $VF was: spr⅝┿ */().spr_u2026_ = new TagCollection();

            for (int l = 0; i1 < shape.getTagsList().getCount(); i1 = l) {
               String s8 = shape.getTagsList().getKey(l);
               TagCollection tagcollection = sprdgca.spr_u215D__u253F_/* $VF was: spr⅝┿ */().spr_u2026_;
               TagCollection tagcollection1 = shape.getTagsList();
               l++;
               tagcollection.append(s8, tagcollection1.get(s8));
            }
         }

         sprdgca.spr_u253E__u253F_/* $VF was: spr┾┿ */(this.spr_u2023_.getSlide().spr_u232B__u2153_/* $VF was: spr⌫⅓ */());
         sprdgca.spr_u2019_ = this.spr_u2122_.getPresentation().spr_u2547__u2154_/* $VF was: spr╇⅔ */().spr_u233B_.spr_u00B6_;
         sprdgca.spr_u00A7_ = ((sprdgca)shape).spr_u00A7_;
         sprdgca.spr_u2019_ = ((sprdgca)shape).spr_u2019_;
         if (sprdgca.spr_u2019_ != sprlzia.spr_u2026_) {
            sprdgca.spr_u00A7_ = this.spr_u2122_.getPresentation().spr_u2547__u2154_/* $VF was: spr╇⅔ */().spr_u233B_.spr_u233A__u3028_/* $VF was: spr⌺〨 */(sprdgca.spr_u2019_);
         }

         this.spr_u253E__u2153_/* $VF was: spr┾⅓ */(sprdgca);
      }

      if (shape instanceof sprkcca) {
         String s3 = this.spr_u2023_.spr_uFE3B_.spr_u25A0__u250E_/* $VF was: spr■┎ */();
         String s6 = "http://schemas.openxmlformats.org/drawingml/2006/main";
         sprkcca sprkcca = (sprkcca)shape;
         sprhfr sprhfrxxxxxxx;
         sprhfr sprhfrx = sprhfrxxxxxxx = this.spr_u2023_.spr_uFE3B_.spr_u25A1__u253B_/* $VF was: spr□┻ */("graphicFrame", s3);
         Object[] aobject2 = new Object[2];
         boolean flag1 = true;
         aobject2[0] = this.spr_u2023_.spr_uFE3B_.spr_u233E__u253B_/* $VF was: spr⌾┻ */(s3);
         aobject2[1] = this.spr_u2023_.spr_uFE3B_.spr_u233E__u253B_/* $VF was: spr⌾┻ */(s6);
         sprhfrx.spr_u252A__u253B_/* $VF was: spr┪┻ */(
            String.format(
               "<%1$s:nvGraphicFramePr><%1$s:cNvPr id=\"0\" name=\"OleObject\" /><%1$s:cNvGraphicFramePr><%2$s:graphicFrameLocks noChangeAspect=\"1\" /></%1$s:cNvGraphicFramePr><%1$s:nvPr /></%1$s:nvGraphicFramePr><%1$s:xfrm><%2$s:off x=\"0\" y=\"0\" /><%2$s:ext cx=\"0\" cy=\"0\" /></%1$s:xfrm><%2$s:graphic><%2$s:graphicData uri=\"http://schemas.openxmlformats.org/presentationml/2006/ole\"><%1$s:oleObj name=\"OleObject\" r:id=\"*\" imgW=\"0\" imgH=\"0\" progId=\"\"><%1$s:embed /></%1$s:oleObj></%2$s:graphicData></%2$s:graphic>",
               aobject2
            )
         );
         sprhfrxxxxxxx.spr_u2515__u253B_/* $VF was: spr┕┻ */();
         sprhfrxxxxxxx.spr_u215B__u253A_/* $VF was: spr⅛┺ */();
         sprkcca sprkccax = (sprkcca)spr_u322B__u20E1__u3028_/* $VF was: spr㈫⃡〨 */(this.spr_u2023_.getSlide(), sprhfrxxxxxxx, null);
         sprkccax.spr_u253E__u253F_/* $VF was: spr┾┿ */(this.spr_u2023_.getSlide().spr_u232B__u2153_/* $VF was: spr⌫⅓ */());
         sprkccax.setFrame(
            new GraphicFrame(
               sprkcca.getFrame().getLeft(), sprkcca.getFrame().getTop(), sprkcca.getFrame().getWidth(), sprkcca.getFrame().getHeight(), false, false, 0.0F
            )
         );
         sprkccax.setData(sprkcca.getData());
         sprkccax.setProgId(sprkcca.getProgId());
         sprkccax.getSubstituteImagePictureFillFormat().getPicture().setEmbedImage(sprkcca.getSubstituteImagePictureFillFormat().getPicture().getEmbedImage());
         sprkccax.isIconVisible(sprkcca.isIconVisible());
         this.spr_u253E__u2153_/* $VF was: spr┾⅓ */(sprkccax);
      }

      if (shape instanceof GroupShape) {
         sprwvn sprwvn = new sprwvn();
         GroupShape groupshape = (GroupShape)shape;

         int k;
         for (int j1 = k = 0; j1 < groupshape.getShapes().getCount(); j1 = k) {
            this.spr_u2023_.getShapes().addShape((Shape)groupshape.getShapes().get(k));
            ShapeCollection shapecollection = this.spr_u2023_.getShapes();
            int l1 = this.spr_u2023_.getShapes().getCount();
            k++;
            sprwvn.add(shapecollection.get(l1 - 1));
         }

         if (sprwvn.size() > 1) {
            GroupShape groupshape1 = new GroupShape(this.spr_u2023_.getSlide());
            Shape shape2 = (Shape)sprwvn.get(0);
            float f1 = shape2.getFrame().getLeft();
            float f2 = shape2.getFrame().getTop();
            float f3 = 0.0F;
            float f = 0.0F;

            int a;
            for (int k1 = a = 0; k1 < sprwvn.size(); k1 = ++a) {
               Shape ax;
               if ((ax = (Shape)sprwvn.get(a)) != null) {
                  int axx = groupshape1.getShapes().spr_u253E__u2153_/* $VF was: spr┾⅓ */(ax);
                  PlaceholderEx placeholderex = shape.getPlaceholder();
                  if (ax.getFrame().getLeft() < f1) {
                     f1 = ax.getFrame().getLeft();
                  }

                  if (shape.getFrame().getTop() < f2) {
                     f2 = ax.getFrame().getTop();
                  }

                  if (ax.getFrame().getLeft() + ax.getFrame().getWidth() > f3) {
                     f3 = ax.getFrame().getLeft() + ax.getFrame().getWidth();
                  }

                  if (ax.getFrame().getTop() + ax.getFrame().getHeight() > f) {
                     f = ax.getFrame().getTop() + ax.getFrame().getHeight();
                  }

                  this.spr_u2023_.getShapes().remove(ax);
                  if (placeholderex != null) {
                     ((Shape)groupshape1.getShapes().get(axx)).spr_u2042_ = placeholderex;
                  }
               }
            }

            this.spr_u2023_.getShapes().spr_u253E__u2153_/* $VF was: spr┾⅓ */(groupshape1);
            groupshape1.spr_u253E__u253F_/* $VF was: spr┾┿ */(shape.getId());
            groupshape1.setName(shape.getName());
            groupshape1.spr_u2592__u2157_/* $VF was: spr▒⅗ */(shape.getFill());
            groupshape1.spr_u2247__u2157_/* $VF was: spr≇⅗ */(shape.getEffectDag());
            groupshape1.spr_u233E__u2157_/* $VF was: spr⌾⅗ */(shape.getLine());
            groupshape1.spr_u2532__u2157_/* $VF was: spr┲⅗ */(shape.getThreeD());
            groupshape1.spr_u00B6_ = new sprpqz(groupshape.spr_u00B6_);
         }
      }
   }

   public sprkcca spr_u251B__u2153_/* $VF was: spr┛⅓ */(float f, float f1, float f2, float f3, String s, byte[] abyte, int i) throws Exception {
      if (this.spr_u2122_ == null) {
         return null;
      }

      String s1 = this.spr_u2023_.spr_uFE3B_.spr_u25A0__u250E_/* $VF was: spr■┎ */();
      String a = "http://schemas.openxmlformats.org/drawingml/2006/main";
      sprhfr ax;
      sprhfr sprhfrx = ax = this.spr_u2023_.spr_uFE3B_.spr_u25A1__u253B_/* $VF was: spr□┻ */("graphicFrame", s1);
      Object[] aobject = new Object[2];
      boolean flag = true;
      aobject[0] = this.spr_u2023_.spr_uFE3B_.spr_u233E__u253B_/* $VF was: spr⌾┻ */(s1);
      aobject[1] = this.spr_u2023_.spr_uFE3B_.spr_u233E__u253B_/* $VF was: spr⌾┻ */(a);
      sprhfrx.spr_u252A__u253B_/* $VF was: spr┪┻ */(
         String.format(
            "<%1$s:nvGraphicFramePr><%1$s:cNvPr id=\"0\" name=\"OleObject\" /><%1$s:cNvGraphicFramePr><%2$s:graphicFrameLocks noChangeAspect=\"1\" /></%1$s:cNvGraphicFramePr><%1$s:nvPr /></%1$s:nvGraphicFramePr><%1$s:xfrm><%2$s:off x=\"0\" y=\"0\" /><%2$s:ext cx=\"0\" cy=\"0\" /></%1$s:xfrm><%2$s:graphic><%2$s:graphicData uri=\"http://schemas.openxmlformats.org/presentationml/2006/ole\"><%1$s:oleObj name=\"OleObject\" r:id=\"*\" imgW=\"0\" imgH=\"0\" progId=\"\"><%1$s:embed /></%1$s:oleObj></%2$s:graphicData></%2$s:graphic>",
            aobject
         )
      );
      ax.spr_u2515__u253B_/* $VF was: spr┕┻ */();
      ax.spr_u215B__u253A_/* $VF was: spr⅛┺ */();
      sprkcca axx = (sprkcca)spr_u322B__u20E1__u3028_/* $VF was: spr㈫⃡〨 */(this.spr_u2023_.getSlide(), ax, null);
      axx.spr_u253E__u253F_/* $VF was: spr┾┿ */(this.spr_u2023_.getSlide().spr_u232B__u2153_/* $VF was: spr⌫⅓ */());
      sprkcca sprkccax;
      if (i == -1) {
         sprkccax = axx;
         this.spr_u253E__u2153_/* $VF was: spr┾⅓ */(axx);
      } else {
         this.spr_u2542__u2539_/* $VF was: spr╂┹ */(i, axx);
         sprkccax = axx;
      }

      sprkccax.setFrame(new GraphicFrame(f, f1, f2, f3, false, false, 0.0F));
      axx.setData(abyte);
      axx.setObjectName(s);
      axx.spr_u3180__u2153_/* $VF was: sprㆀ⅓ */(true);
      return axx;
   }

   public ITable appendTable(float f, float f1, ITable itable) throws Exception {
      int i = -1;
      return this.spr_u224B__u2153_/* $VF was: spr≋⅓ */(i, f, f1, (sprdgca)itable);
   }

   public ITable appendTable(float f, float f1, Double[] adouble, Double[] adouble1) throws Exception {
      int i = -1;
      int[] aint1 = new int[1];
      boolean flag = true;
      aint1[0] = i;
      int[] aint = aint1;
      return this.spr_u2579__u2153_/* $VF was: spr╹⅓ */(aint, f, f1, adouble, adouble1);
   }

   public Object getParent() {
      return this.spr_u2122_;
   }
}
