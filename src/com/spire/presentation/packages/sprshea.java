package com.spire.presentation.packages;

import com.sun.imageio.plugins.jpeg.JPEGImageWriter;
import java.awt.image.BufferedImage;
import java.awt.image.RenderedImage;
import java.io.IOException;
import java.util.Locale;
import javax.imageio.IIOImage;
import javax.imageio.ImageWriteParam;
import javax.imageio.metadata.IIOMetadata;
import javax.imageio.plugins.jpeg.JPEGImageWriteParam;
import javax.imageio.spi.ImageWriterSpi;

public class sprshea extends JPEGImageWriter {
   private final String spr_u2031_ = "1d5be4b5-fa4a-452d-9cdd-5db35105e7eb";

   @Override
   public void reset() {
      super.reset();
   }

   public sprshea(ImageWriterSpi imagewriterspi) {
      super(imagewriterspi);
   }

   @Override
   public void write(javax.imageio.metadata.IIOMetadata arg0, javax.imageio.IIOImage arg1, javax.imageio.ImageWriteParam arg2) throws java.io.IOException {
      java.awt.image.RenderedImage recoveredValue0 = ((javax.imageio.IIOImage)(arg1)).getRenderedImage();
      java.awt.image.RenderedImage recoveredValue1 = recoveredValue0;
      java.lang.String recoveredValue2 = ",\u0010:\n>)'\u0001+\u0015";
      java.lang.String recoveredValue3 = com.spire.presentation.packages.sprisda.spr_u2156__u201C_((java.lang.String)(recoveredValue2));
      java.lang.Object recoveredValue4 = ((java.awt.image.RenderedImage)(recoveredValue0)).getProperty((java.lang.String)(recoveredValue3));
      java.lang.Object recoveredValue5 = recoveredValue4;
      java.lang.Object recoveredValue6 = java.awt.Image.UndefinedProperty;
      boolean recoveredValue7 = ((java.lang.Object)(recoveredValue4)).equals((java.lang.Object)(recoveredValue6));
      if ((recoveredValue7 ? 1 : 0) == 0) {
         java.lang.Integer recoveredValue8 = (java.lang.Integer)((java.lang.Object)(recoveredValue5));
         java.lang.Integer recoveredValue9 = (java.lang.Integer)((java.lang.Object)(recoveredValue8));
         int recoveredValue10 = ((java.lang.Integer)(recoveredValue9)).intValue();
         int recoveredValue11 = recoveredValue10;
         if (recoveredValue10 != 0) {
            java.lang.String recoveredValue12 = "qJyFmenQlBu";
            java.lang.String recoveredValue13 = com.spire.presentation.packages.sprawc.spr_u2156__u201C_((java.lang.String)(recoveredValue12));
            java.lang.Object recoveredValue14 = ((java.awt.image.RenderedImage)(recoveredValue1)).getProperty((java.lang.String)(recoveredValue13));
            java.lang.Object recoveredValue15 = recoveredValue14;
            java.lang.Object recoveredValue16 = java.awt.Image.UndefinedProperty;
            boolean recoveredValue17 = ((java.lang.Object)(recoveredValue14)).equals((java.lang.Object)(recoveredValue16));
            if ((recoveredValue17 ? 1 : 0) == 0) {
               java.lang.Integer recoveredValue18 = (java.lang.Integer)((java.lang.Object)(recoveredValue15));
               java.lang.Integer recoveredValue19 = (java.lang.Integer)((java.lang.Object)(recoveredValue18));
               int recoveredValue20 = ((java.lang.Integer)(recoveredValue19)).intValue();
               int recoveredValue21 = recoveredValue20;
               javax.imageio.plugins.jpeg.JPEGImageWriteParam recoveredValue24 = new javax.imageio.plugins.jpeg.JPEGImageWriteParam((java.util.Locale)((java.util.Locale.getDefault())));
               javax.imageio.plugins.jpeg.JPEGImageWriteParam recoveredValue25 = recoveredValue24;
               java.lang.String recoveredValue26 = "\u001c \u001a!\u001d+\u000b\u001e\u0018<\u0018#\u001c:\u001c<\n";
               ((javax.imageio.plugins.jpeg.JPEGImageWriteParam)(recoveredValue25)).setCompressionMode((int)(2));
               java.lang.String recoveredValue27 = com.spire.presentation.packages.sprisda.spr_u2156__u201C_((java.lang.String)(recoveredValue26));
               java.lang.Object recoveredValue28 = ((java.awt.image.RenderedImage)(recoveredValue1)).getProperty((java.lang.String)(recoveredValue27));
               java.lang.Object recoveredValue29 = recoveredValue28;
               java.lang.Object recoveredValue30 = java.awt.Image.UndefinedProperty;
               boolean recoveredValue31 = ((java.lang.Object)(recoveredValue28)).equals((java.lang.Object)(recoveredValue30));
               if ((recoveredValue31 ? 1 : 0) != 0) {
                  java.lang.String recoveredValue32 = "iQfF";
                  ((javax.imageio.plugins.jpeg.JPEGImageWriteParam)(recoveredValue25)).setOptimizeHuffmanTables((boolean)(((0 & 1) != 0)));
                  ((javax.imageio.plugins.jpeg.JPEGImageWriteParam)(recoveredValue25)).setProgressiveMode((int)(1));
                  java.lang.String recoveredValue33 = com.spire.presentation.packages.sprawc.spr_u2156__u201C_((java.lang.String)(recoveredValue32));
                  ((javax.imageio.plugins.jpeg.JPEGImageWriteParam)(recoveredValue25)).setCompressionType((java.lang.String)(recoveredValue33));
                  java.awt.image.RenderedImage recoveredValue34 = this.spr_u2518__u00AC__uFEFF__u2014_((java.awt.image.RenderedImage)(recoveredValue1), (int)(recoveredValue21), (int)(recoveredValue11));
                  java.awt.image.RenderedImage recoveredValue35 = recoveredValue34;
                  javax.imageio.IIOImage recoveredValue38 = new javax.imageio.IIOImage((java.awt.image.RenderedImage)(recoveredValue35), (java.util.List)((((javax.imageio.IIOImage)(arg1)).getThumbnails())), (javax.imageio.metadata.IIOMetadata)(null));
                  javax.imageio.IIOImage recoveredValue39 = recoveredValue38;
                  super.write((javax.imageio.metadata.IIOMetadata)(arg0), (javax.imageio.IIOImage)(recoveredValue39), (javax.imageio.ImageWriteParam)(recoveredValue25));
                  return;
               } else {
                  java.lang.Object[] recoveredValue40 = (java.lang.Object[])((java.lang.Object)(recoveredValue29));
                  java.lang.Object[] recoveredValue41 = (java.lang.Object[])((java.lang.Object)(recoveredValue40));
                  java.lang.Object[] recoveredValue42 = recoveredValue41;
                  int recoveredValue43 = recoveredValue41.length;
                  int recoveredValue44 = recoveredValue43;
                  int recoveredValue45 = 0;
                  int recoveredValue46 = (int)(recoveredValue45);
                  int recoveredValue47 = (int)(0);
                  looprecoveredValue48: while (true) {
                     if (recoveredValue47 >= recoveredValue44) {
                        java.lang.String recoveredValue49 = "iQfF";
                        ((javax.imageio.plugins.jpeg.JPEGImageWriteParam)(recoveredValue25)).setOptimizeHuffmanTables((boolean)(((0 & 1) != 0)));
                        ((javax.imageio.plugins.jpeg.JPEGImageWriteParam)(recoveredValue25)).setProgressiveMode((int)(1));
                        java.lang.String recoveredValue50 = com.spire.presentation.packages.sprawc.spr_u2156__u201C_((java.lang.String)(recoveredValue49));
                        ((javax.imageio.plugins.jpeg.JPEGImageWriteParam)(recoveredValue25)).setCompressionType((java.lang.String)(recoveredValue50));
                        java.awt.image.RenderedImage recoveredValue51 = this.spr_u2518__u00AC__uFEFF__u2014_((java.awt.image.RenderedImage)(recoveredValue1), (int)(recoveredValue21), (int)(recoveredValue11));
                        java.awt.image.RenderedImage recoveredValue52 = recoveredValue51;
                        javax.imageio.IIOImage recoveredValue55 = new javax.imageio.IIOImage((java.awt.image.RenderedImage)(recoveredValue52), (java.util.List)((((javax.imageio.IIOImage)(arg1)).getThumbnails())), (javax.imageio.metadata.IIOMetadata)(null));
                        javax.imageio.IIOImage recoveredValue56 = recoveredValue55;
                        super.write((javax.imageio.metadata.IIOMetadata)(arg0), (javax.imageio.IIOImage)(recoveredValue56), (javax.imageio.ImageWriteParam)(recoveredValue25));
                        return;
                     } else {
                        java.lang.Object recoveredValue57 = recoveredValue42[recoveredValue46];
                        java.lang.Object[] recoveredValue58 = (java.lang.Object[])((java.lang.Object)(recoveredValue57));
                        java.lang.Object[] recoveredValue59 = (java.lang.Object[])((java.lang.Object)(recoveredValue58));
                        java.lang.Object[] recoveredValue60 = recoveredValue59;
                        java.lang.Object recoveredValue61 = recoveredValue59[0];
                        java.lang.String recoveredValue62 = ((java.lang.Object)(recoveredValue61)).toString();
                        java.lang.String recoveredValue63 = "1d5be4b5-fa4a-452d-9cdd-5db35105e7eb";
                        boolean recoveredValue64 = ((java.lang.String)(recoveredValue62)).equals((java.lang.Object)(recoveredValue63));
                        if ((recoveredValue64 ? 1 : 0) == 0) {
                           int recoveredValue65 = recoveredValue46 + (1);
                           int recoveredValue66 = (int)(recoveredValue65);
                           int recoveredValue67 = (int)(recoveredValue65);
                           recoveredValue46 = recoveredValue66;
                           recoveredValue47 = recoveredValue67;
                           continue looprecoveredValue48;
                        } else {
                           java.lang.Object recoveredValue68 = recoveredValue60[1];
                           java.lang.Integer recoveredValue69 = (java.lang.Integer)((java.lang.Object)(recoveredValue68));
                           int recoveredValue70 = ((java.lang.Integer)(recoveredValue69)).intValue();
                           float recoveredValue71 = (float)(recoveredValue70);
                           float recoveredValue72 = (recoveredValue71 / 100.0F);
                           ((javax.imageio.plugins.jpeg.JPEGImageWriteParam)(recoveredValue25)).setCompressionQuality((float)(recoveredValue72));
                           int recoveredValue73 = recoveredValue46 + (1);
                           int recoveredValue74 = (int)(recoveredValue73);
                           int recoveredValue75 = (int)(recoveredValue73);
                           recoveredValue46 = recoveredValue74;
                           recoveredValue47 = recoveredValue75;
                           continue looprecoveredValue48;
                        }
                     }
                  }
               }
            } else {
               java.lang.Integer recoveredValue76 = java.lang.Integer.valueOf((int)(0));
               java.lang.Integer recoveredValue77 = (java.lang.Integer)((java.lang.Object)(recoveredValue76));
               java.lang.Integer recoveredValue78 = (java.lang.Integer)((java.lang.Object)(recoveredValue77));
               int recoveredValue79 = ((java.lang.Integer)(recoveredValue78)).intValue();
               int recoveredValue80 = recoveredValue79;
               javax.imageio.plugins.jpeg.JPEGImageWriteParam recoveredValue83 = new javax.imageio.plugins.jpeg.JPEGImageWriteParam((java.util.Locale)((java.util.Locale.getDefault())));
               javax.imageio.plugins.jpeg.JPEGImageWriteParam recoveredValue84 = recoveredValue83;
               java.lang.String recoveredValue85 = "\u001c \u001a!\u001d+\u000b\u001e\u0018<\u0018#\u001c:\u001c<\n";
               ((javax.imageio.plugins.jpeg.JPEGImageWriteParam)(recoveredValue84)).setCompressionMode((int)(2));
               java.lang.String recoveredValue86 = com.spire.presentation.packages.sprisda.spr_u2156__u201C_((java.lang.String)(recoveredValue85));
               java.lang.Object recoveredValue87 = ((java.awt.image.RenderedImage)(recoveredValue1)).getProperty((java.lang.String)(recoveredValue86));
               java.lang.Object recoveredValue88 = recoveredValue87;
               java.lang.Object recoveredValue89 = java.awt.Image.UndefinedProperty;
               boolean recoveredValue90 = ((java.lang.Object)(recoveredValue87)).equals((java.lang.Object)(recoveredValue89));
               if ((recoveredValue90 ? 1 : 0) != 0) {
                  java.lang.String recoveredValue91 = "iQfF";
                  ((javax.imageio.plugins.jpeg.JPEGImageWriteParam)(recoveredValue84)).setOptimizeHuffmanTables((boolean)(((0 & 1) != 0)));
                  ((javax.imageio.plugins.jpeg.JPEGImageWriteParam)(recoveredValue84)).setProgressiveMode((int)(1));
                  java.lang.String recoveredValue92 = com.spire.presentation.packages.sprawc.spr_u2156__u201C_((java.lang.String)(recoveredValue91));
                  ((javax.imageio.plugins.jpeg.JPEGImageWriteParam)(recoveredValue84)).setCompressionType((java.lang.String)(recoveredValue92));
                  java.awt.image.RenderedImage recoveredValue93 = this.spr_u2518__u00AC__uFEFF__u2014_((java.awt.image.RenderedImage)(recoveredValue1), (int)(recoveredValue80), (int)(recoveredValue11));
                  java.awt.image.RenderedImage recoveredValue94 = recoveredValue93;
                  javax.imageio.IIOImage recoveredValue97 = new javax.imageio.IIOImage((java.awt.image.RenderedImage)(recoveredValue94), (java.util.List)((((javax.imageio.IIOImage)(arg1)).getThumbnails())), (javax.imageio.metadata.IIOMetadata)(null));
                  javax.imageio.IIOImage recoveredValue98 = recoveredValue97;
                  super.write((javax.imageio.metadata.IIOMetadata)(arg0), (javax.imageio.IIOImage)(recoveredValue98), (javax.imageio.ImageWriteParam)(recoveredValue84));
                  return;
               } else {
                  java.lang.Object[] recoveredValue99 = (java.lang.Object[])((java.lang.Object)(recoveredValue88));
                  java.lang.Object[] recoveredValue100 = (java.lang.Object[])((java.lang.Object)(recoveredValue99));
                  java.lang.Object[] recoveredValue101 = recoveredValue100;
                  int recoveredValue102 = recoveredValue100.length;
                  int recoveredValue103 = recoveredValue102;
                  int recoveredValue104 = 0;
                  int recoveredValue105 = (int)(recoveredValue104);
                  int recoveredValue106 = (int)(0);
                  looprecoveredValue107: while (true) {
                     if (recoveredValue106 >= recoveredValue103) {
                        java.lang.String recoveredValue108 = "iQfF";
                        ((javax.imageio.plugins.jpeg.JPEGImageWriteParam)(recoveredValue84)).setOptimizeHuffmanTables((boolean)(((0 & 1) != 0)));
                        ((javax.imageio.plugins.jpeg.JPEGImageWriteParam)(recoveredValue84)).setProgressiveMode((int)(1));
                        java.lang.String recoveredValue109 = com.spire.presentation.packages.sprawc.spr_u2156__u201C_((java.lang.String)(recoveredValue108));
                        ((javax.imageio.plugins.jpeg.JPEGImageWriteParam)(recoveredValue84)).setCompressionType((java.lang.String)(recoveredValue109));
                        java.awt.image.RenderedImage recoveredValue110 = this.spr_u2518__u00AC__uFEFF__u2014_((java.awt.image.RenderedImage)(recoveredValue1), (int)(recoveredValue80), (int)(recoveredValue11));
                        java.awt.image.RenderedImage recoveredValue111 = recoveredValue110;
                        javax.imageio.IIOImage recoveredValue114 = new javax.imageio.IIOImage((java.awt.image.RenderedImage)(recoveredValue111), (java.util.List)((((javax.imageio.IIOImage)(arg1)).getThumbnails())), (javax.imageio.metadata.IIOMetadata)(null));
                        javax.imageio.IIOImage recoveredValue115 = recoveredValue114;
                        super.write((javax.imageio.metadata.IIOMetadata)(arg0), (javax.imageio.IIOImage)(recoveredValue115), (javax.imageio.ImageWriteParam)(recoveredValue84));
                        return;
                     } else {
                        java.lang.Object recoveredValue116 = recoveredValue101[recoveredValue105];
                        java.lang.Object[] recoveredValue117 = (java.lang.Object[])((java.lang.Object)(recoveredValue116));
                        java.lang.Object[] recoveredValue118 = (java.lang.Object[])((java.lang.Object)(recoveredValue117));
                        java.lang.Object[] recoveredValue119 = recoveredValue118;
                        java.lang.Object recoveredValue120 = recoveredValue118[0];
                        java.lang.String recoveredValue121 = ((java.lang.Object)(recoveredValue120)).toString();
                        java.lang.String recoveredValue122 = "1d5be4b5-fa4a-452d-9cdd-5db35105e7eb";
                        boolean recoveredValue123 = ((java.lang.String)(recoveredValue121)).equals((java.lang.Object)(recoveredValue122));
                        if ((recoveredValue123 ? 1 : 0) == 0) {
                           int recoveredValue124 = recoveredValue105 + (1);
                           int recoveredValue125 = (int)(recoveredValue124);
                           int recoveredValue126 = (int)(recoveredValue124);
                           recoveredValue105 = recoveredValue125;
                           recoveredValue106 = recoveredValue126;
                           continue looprecoveredValue107;
                        } else {
                           java.lang.Object recoveredValue127 = recoveredValue119[1];
                           java.lang.Integer recoveredValue128 = (java.lang.Integer)((java.lang.Object)(recoveredValue127));
                           int recoveredValue129 = ((java.lang.Integer)(recoveredValue128)).intValue();
                           float recoveredValue130 = (float)(recoveredValue129);
                           float recoveredValue131 = (recoveredValue130 / 100.0F);
                           ((javax.imageio.plugins.jpeg.JPEGImageWriteParam)(recoveredValue84)).setCompressionQuality((float)(recoveredValue131));
                           int recoveredValue132 = recoveredValue105 + (1);
                           int recoveredValue133 = (int)(recoveredValue132);
                           int recoveredValue134 = (int)(recoveredValue132);
                           recoveredValue105 = recoveredValue133;
                           recoveredValue106 = recoveredValue134;
                           continue looprecoveredValue107;
                        }
                     }
                  }
               }
            }
         } else {
            java.awt.image.ColorModel recoveredValue135 = ((java.awt.image.RenderedImage)(recoveredValue1)).getColorModel();
            int recoveredValue136 = ((java.awt.image.ColorModel)(recoveredValue135)).getPixelSize();
            int recoveredValue137 = recoveredValue136;
            java.lang.String recoveredValue138 = "qJyFmenQlBu";
            java.lang.String recoveredValue139 = com.spire.presentation.packages.sprawc.spr_u2156__u201C_((java.lang.String)(recoveredValue138));
            java.lang.Object recoveredValue140 = ((java.awt.image.RenderedImage)(recoveredValue1)).getProperty((java.lang.String)(recoveredValue139));
            java.lang.Object recoveredValue141 = recoveredValue140;
            java.lang.Object recoveredValue142 = java.awt.Image.UndefinedProperty;
            boolean recoveredValue143 = ((java.lang.Object)(recoveredValue140)).equals((java.lang.Object)(recoveredValue142));
            if ((recoveredValue143 ? 1 : 0) == 0) {
               java.lang.Integer recoveredValue144 = (java.lang.Integer)((java.lang.Object)(recoveredValue141));
               java.lang.Integer recoveredValue145 = (java.lang.Integer)((java.lang.Object)(recoveredValue144));
               int recoveredValue146 = ((java.lang.Integer)(recoveredValue145)).intValue();
               int recoveredValue147 = recoveredValue146;
               javax.imageio.plugins.jpeg.JPEGImageWriteParam recoveredValue150 = new javax.imageio.plugins.jpeg.JPEGImageWriteParam((java.util.Locale)((java.util.Locale.getDefault())));
               javax.imageio.plugins.jpeg.JPEGImageWriteParam recoveredValue151 = recoveredValue150;
               java.lang.String recoveredValue152 = "\u001c \u001a!\u001d+\u000b\u001e\u0018<\u0018#\u001c:\u001c<\n";
               ((javax.imageio.plugins.jpeg.JPEGImageWriteParam)(recoveredValue151)).setCompressionMode((int)(2));
               java.lang.String recoveredValue153 = com.spire.presentation.packages.sprisda.spr_u2156__u201C_((java.lang.String)(recoveredValue152));
               java.lang.Object recoveredValue154 = ((java.awt.image.RenderedImage)(recoveredValue1)).getProperty((java.lang.String)(recoveredValue153));
               java.lang.Object recoveredValue155 = recoveredValue154;
               java.lang.Object recoveredValue156 = java.awt.Image.UndefinedProperty;
               boolean recoveredValue157 = ((java.lang.Object)(recoveredValue154)).equals((java.lang.Object)(recoveredValue156));
               if ((recoveredValue157 ? 1 : 0) != 0) {
                  java.lang.String recoveredValue158 = "iQfF";
                  ((javax.imageio.plugins.jpeg.JPEGImageWriteParam)(recoveredValue151)).setOptimizeHuffmanTables((boolean)(((0 & 1) != 0)));
                  ((javax.imageio.plugins.jpeg.JPEGImageWriteParam)(recoveredValue151)).setProgressiveMode((int)(1));
                  java.lang.String recoveredValue159 = com.spire.presentation.packages.sprawc.spr_u2156__u201C_((java.lang.String)(recoveredValue158));
                  ((javax.imageio.plugins.jpeg.JPEGImageWriteParam)(recoveredValue151)).setCompressionType((java.lang.String)(recoveredValue159));
                  java.awt.image.RenderedImage recoveredValue160 = this.spr_u2518__u00AC__uFEFF__u2014_((java.awt.image.RenderedImage)(recoveredValue1), (int)(recoveredValue147), (int)(recoveredValue137));
                  java.awt.image.RenderedImage recoveredValue161 = recoveredValue160;
                  javax.imageio.IIOImage recoveredValue164 = new javax.imageio.IIOImage((java.awt.image.RenderedImage)(recoveredValue161), (java.util.List)((((javax.imageio.IIOImage)(arg1)).getThumbnails())), (javax.imageio.metadata.IIOMetadata)(null));
                  javax.imageio.IIOImage recoveredValue165 = recoveredValue164;
                  super.write((javax.imageio.metadata.IIOMetadata)(arg0), (javax.imageio.IIOImage)(recoveredValue165), (javax.imageio.ImageWriteParam)(recoveredValue151));
                  return;
               } else {
                  java.lang.Object[] recoveredValue166 = (java.lang.Object[])((java.lang.Object)(recoveredValue155));
                  java.lang.Object[] recoveredValue167 = (java.lang.Object[])((java.lang.Object)(recoveredValue166));
                  java.lang.Object[] recoveredValue168 = recoveredValue167;
                  int recoveredValue169 = recoveredValue167.length;
                  int recoveredValue170 = recoveredValue169;
                  int recoveredValue171 = 0;
                  int recoveredValue172 = (int)(recoveredValue171);
                  int recoveredValue173 = (int)(0);
                  looprecoveredValue174: while (true) {
                     if (recoveredValue173 >= recoveredValue170) {
                        java.lang.String recoveredValue175 = "iQfF";
                        ((javax.imageio.plugins.jpeg.JPEGImageWriteParam)(recoveredValue151)).setOptimizeHuffmanTables((boolean)(((0 & 1) != 0)));
                        ((javax.imageio.plugins.jpeg.JPEGImageWriteParam)(recoveredValue151)).setProgressiveMode((int)(1));
                        java.lang.String recoveredValue176 = com.spire.presentation.packages.sprawc.spr_u2156__u201C_((java.lang.String)(recoveredValue175));
                        ((javax.imageio.plugins.jpeg.JPEGImageWriteParam)(recoveredValue151)).setCompressionType((java.lang.String)(recoveredValue176));
                        java.awt.image.RenderedImage recoveredValue177 = this.spr_u2518__u00AC__uFEFF__u2014_((java.awt.image.RenderedImage)(recoveredValue1), (int)(recoveredValue147), (int)(recoveredValue137));
                        java.awt.image.RenderedImage recoveredValue178 = recoveredValue177;
                        javax.imageio.IIOImage recoveredValue181 = new javax.imageio.IIOImage((java.awt.image.RenderedImage)(recoveredValue178), (java.util.List)((((javax.imageio.IIOImage)(arg1)).getThumbnails())), (javax.imageio.metadata.IIOMetadata)(null));
                        javax.imageio.IIOImage recoveredValue182 = recoveredValue181;
                        super.write((javax.imageio.metadata.IIOMetadata)(arg0), (javax.imageio.IIOImage)(recoveredValue182), (javax.imageio.ImageWriteParam)(recoveredValue151));
                        return;
                     } else {
                        java.lang.Object recoveredValue183 = recoveredValue168[recoveredValue172];
                        java.lang.Object[] recoveredValue184 = (java.lang.Object[])((java.lang.Object)(recoveredValue183));
                        java.lang.Object[] recoveredValue185 = (java.lang.Object[])((java.lang.Object)(recoveredValue184));
                        java.lang.Object[] recoveredValue186 = recoveredValue185;
                        java.lang.Object recoveredValue187 = recoveredValue185[0];
                        java.lang.String recoveredValue188 = ((java.lang.Object)(recoveredValue187)).toString();
                        java.lang.String recoveredValue189 = "1d5be4b5-fa4a-452d-9cdd-5db35105e7eb";
                        boolean recoveredValue190 = ((java.lang.String)(recoveredValue188)).equals((java.lang.Object)(recoveredValue189));
                        if ((recoveredValue190 ? 1 : 0) == 0) {
                           int recoveredValue191 = recoveredValue172 + (1);
                           int recoveredValue192 = (int)(recoveredValue191);
                           int recoveredValue193 = (int)(recoveredValue191);
                           recoveredValue172 = recoveredValue192;
                           recoveredValue173 = recoveredValue193;
                           continue looprecoveredValue174;
                        } else {
                           java.lang.Object recoveredValue194 = recoveredValue186[1];
                           java.lang.Integer recoveredValue195 = (java.lang.Integer)((java.lang.Object)(recoveredValue194));
                           int recoveredValue196 = ((java.lang.Integer)(recoveredValue195)).intValue();
                           float recoveredValue197 = (float)(recoveredValue196);
                           float recoveredValue198 = (recoveredValue197 / 100.0F);
                           ((javax.imageio.plugins.jpeg.JPEGImageWriteParam)(recoveredValue151)).setCompressionQuality((float)(recoveredValue198));
                           int recoveredValue199 = recoveredValue172 + (1);
                           int recoveredValue200 = (int)(recoveredValue199);
                           int recoveredValue201 = (int)(recoveredValue199);
                           recoveredValue172 = recoveredValue200;
                           recoveredValue173 = recoveredValue201;
                           continue looprecoveredValue174;
                        }
                     }
                  }
               }
            } else {
               java.lang.Integer recoveredValue202 = java.lang.Integer.valueOf((int)(0));
               java.lang.Integer recoveredValue203 = (java.lang.Integer)((java.lang.Object)(recoveredValue202));
               java.lang.Integer recoveredValue204 = (java.lang.Integer)((java.lang.Object)(recoveredValue203));
               int recoveredValue205 = ((java.lang.Integer)(recoveredValue204)).intValue();
               int recoveredValue206 = recoveredValue205;
               javax.imageio.plugins.jpeg.JPEGImageWriteParam recoveredValue209 = new javax.imageio.plugins.jpeg.JPEGImageWriteParam((java.util.Locale)((java.util.Locale.getDefault())));
               javax.imageio.plugins.jpeg.JPEGImageWriteParam recoveredValue210 = recoveredValue209;
               java.lang.String recoveredValue211 = "\u001c \u001a!\u001d+\u000b\u001e\u0018<\u0018#\u001c:\u001c<\n";
               ((javax.imageio.plugins.jpeg.JPEGImageWriteParam)(recoveredValue210)).setCompressionMode((int)(2));
               java.lang.String recoveredValue212 = com.spire.presentation.packages.sprisda.spr_u2156__u201C_((java.lang.String)(recoveredValue211));
               java.lang.Object recoveredValue213 = ((java.awt.image.RenderedImage)(recoveredValue1)).getProperty((java.lang.String)(recoveredValue212));
               java.lang.Object recoveredValue214 = recoveredValue213;
               java.lang.Object recoveredValue215 = java.awt.Image.UndefinedProperty;
               boolean recoveredValue216 = ((java.lang.Object)(recoveredValue213)).equals((java.lang.Object)(recoveredValue215));
               if ((recoveredValue216 ? 1 : 0) != 0) {
                  java.lang.String recoveredValue217 = "iQfF";
                  ((javax.imageio.plugins.jpeg.JPEGImageWriteParam)(recoveredValue210)).setOptimizeHuffmanTables((boolean)(((0 & 1) != 0)));
                  ((javax.imageio.plugins.jpeg.JPEGImageWriteParam)(recoveredValue210)).setProgressiveMode((int)(1));
                  java.lang.String recoveredValue218 = com.spire.presentation.packages.sprawc.spr_u2156__u201C_((java.lang.String)(recoveredValue217));
                  ((javax.imageio.plugins.jpeg.JPEGImageWriteParam)(recoveredValue210)).setCompressionType((java.lang.String)(recoveredValue218));
                  java.awt.image.RenderedImage recoveredValue219 = this.spr_u2518__u00AC__uFEFF__u2014_((java.awt.image.RenderedImage)(recoveredValue1), (int)(recoveredValue206), (int)(recoveredValue137));
                  java.awt.image.RenderedImage recoveredValue220 = recoveredValue219;
                  javax.imageio.IIOImage recoveredValue223 = new javax.imageio.IIOImage((java.awt.image.RenderedImage)(recoveredValue220), (java.util.List)((((javax.imageio.IIOImage)(arg1)).getThumbnails())), (javax.imageio.metadata.IIOMetadata)(null));
                  javax.imageio.IIOImage recoveredValue224 = recoveredValue223;
                  super.write((javax.imageio.metadata.IIOMetadata)(arg0), (javax.imageio.IIOImage)(recoveredValue224), (javax.imageio.ImageWriteParam)(recoveredValue210));
                  return;
               } else {
                  java.lang.Object[] recoveredValue225 = (java.lang.Object[])((java.lang.Object)(recoveredValue214));
                  java.lang.Object[] recoveredValue226 = (java.lang.Object[])((java.lang.Object)(recoveredValue225));
                  java.lang.Object[] recoveredValue227 = recoveredValue226;
                  int recoveredValue228 = recoveredValue226.length;
                  int recoveredValue229 = recoveredValue228;
                  int recoveredValue230 = 0;
                  int recoveredValue231 = (int)(recoveredValue230);
                  int recoveredValue232 = (int)(0);
                  looprecoveredValue233: while (true) {
                     if (recoveredValue232 >= recoveredValue229) {
                        java.lang.String recoveredValue234 = "iQfF";
                        ((javax.imageio.plugins.jpeg.JPEGImageWriteParam)(recoveredValue210)).setOptimizeHuffmanTables((boolean)(((0 & 1) != 0)));
                        ((javax.imageio.plugins.jpeg.JPEGImageWriteParam)(recoveredValue210)).setProgressiveMode((int)(1));
                        java.lang.String recoveredValue235 = com.spire.presentation.packages.sprawc.spr_u2156__u201C_((java.lang.String)(recoveredValue234));
                        ((javax.imageio.plugins.jpeg.JPEGImageWriteParam)(recoveredValue210)).setCompressionType((java.lang.String)(recoveredValue235));
                        java.awt.image.RenderedImage recoveredValue236 = this.spr_u2518__u00AC__uFEFF__u2014_((java.awt.image.RenderedImage)(recoveredValue1), (int)(recoveredValue206), (int)(recoveredValue137));
                        java.awt.image.RenderedImage recoveredValue237 = recoveredValue236;
                        javax.imageio.IIOImage recoveredValue240 = new javax.imageio.IIOImage((java.awt.image.RenderedImage)(recoveredValue237), (java.util.List)((((javax.imageio.IIOImage)(arg1)).getThumbnails())), (javax.imageio.metadata.IIOMetadata)(null));
                        javax.imageio.IIOImage recoveredValue241 = recoveredValue240;
                        super.write((javax.imageio.metadata.IIOMetadata)(arg0), (javax.imageio.IIOImage)(recoveredValue241), (javax.imageio.ImageWriteParam)(recoveredValue210));
                        return;
                     } else {
                        java.lang.Object recoveredValue242 = recoveredValue227[recoveredValue231];
                        java.lang.Object[] recoveredValue243 = (java.lang.Object[])((java.lang.Object)(recoveredValue242));
                        java.lang.Object[] recoveredValue244 = (java.lang.Object[])((java.lang.Object)(recoveredValue243));
                        java.lang.Object[] recoveredValue245 = recoveredValue244;
                        java.lang.Object recoveredValue246 = recoveredValue244[0];
                        java.lang.String recoveredValue247 = ((java.lang.Object)(recoveredValue246)).toString();
                        java.lang.String recoveredValue248 = "1d5be4b5-fa4a-452d-9cdd-5db35105e7eb";
                        boolean recoveredValue249 = ((java.lang.String)(recoveredValue247)).equals((java.lang.Object)(recoveredValue248));
                        if ((recoveredValue249 ? 1 : 0) == 0) {
                           int recoveredValue250 = recoveredValue231 + (1);
                           int recoveredValue251 = (int)(recoveredValue250);
                           int recoveredValue252 = (int)(recoveredValue250);
                           recoveredValue231 = recoveredValue251;
                           recoveredValue232 = recoveredValue252;
                           continue looprecoveredValue233;
                        } else {
                           java.lang.Object recoveredValue253 = recoveredValue245[1];
                           java.lang.Integer recoveredValue254 = (java.lang.Integer)((java.lang.Object)(recoveredValue253));
                           int recoveredValue255 = ((java.lang.Integer)(recoveredValue254)).intValue();
                           float recoveredValue256 = (float)(recoveredValue255);
                           float recoveredValue257 = (recoveredValue256 / 100.0F);
                           ((javax.imageio.plugins.jpeg.JPEGImageWriteParam)(recoveredValue210)).setCompressionQuality((float)(recoveredValue257));
                           int recoveredValue258 = recoveredValue231 + (1);
                           int recoveredValue259 = (int)(recoveredValue258);
                           int recoveredValue260 = (int)(recoveredValue258);
                           recoveredValue231 = recoveredValue259;
                           recoveredValue232 = recoveredValue260;
                           continue looprecoveredValue233;
                        }
                     }
                  }
               }
            }
         }
      } else {
         java.awt.image.ColorModel recoveredValue261 = ((java.awt.image.RenderedImage)(recoveredValue1)).getColorModel();
         int recoveredValue262 = ((java.awt.image.ColorModel)(recoveredValue261)).getPixelSize();
         java.lang.Integer recoveredValue263 = java.lang.Integer.valueOf((int)(recoveredValue262));
         java.lang.Integer recoveredValue264 = (java.lang.Integer)((java.lang.Object)(recoveredValue263));
         java.lang.Integer recoveredValue265 = (java.lang.Integer)((java.lang.Object)(recoveredValue264));
         int recoveredValue266 = ((java.lang.Integer)(recoveredValue265)).intValue();
         int recoveredValue267 = recoveredValue266;
         if (recoveredValue266 != 0) {
            java.lang.String recoveredValue268 = "qJyFmenQlBu";
            java.lang.String recoveredValue269 = com.spire.presentation.packages.sprawc.spr_u2156__u201C_((java.lang.String)(recoveredValue268));
            java.lang.Object recoveredValue270 = ((java.awt.image.RenderedImage)(recoveredValue1)).getProperty((java.lang.String)(recoveredValue269));
            java.lang.Object recoveredValue271 = recoveredValue270;
            java.lang.Object recoveredValue272 = java.awt.Image.UndefinedProperty;
            boolean recoveredValue273 = ((java.lang.Object)(recoveredValue270)).equals((java.lang.Object)(recoveredValue272));
            if ((recoveredValue273 ? 1 : 0) == 0) {
               java.lang.Integer recoveredValue274 = (java.lang.Integer)((java.lang.Object)(recoveredValue271));
               java.lang.Integer recoveredValue275 = (java.lang.Integer)((java.lang.Object)(recoveredValue274));
               int recoveredValue276 = ((java.lang.Integer)(recoveredValue275)).intValue();
               int recoveredValue277 = recoveredValue276;
               javax.imageio.plugins.jpeg.JPEGImageWriteParam recoveredValue280 = new javax.imageio.plugins.jpeg.JPEGImageWriteParam((java.util.Locale)((java.util.Locale.getDefault())));
               javax.imageio.plugins.jpeg.JPEGImageWriteParam recoveredValue281 = recoveredValue280;
               java.lang.String recoveredValue282 = "\u001c \u001a!\u001d+\u000b\u001e\u0018<\u0018#\u001c:\u001c<\n";
               ((javax.imageio.plugins.jpeg.JPEGImageWriteParam)(recoveredValue281)).setCompressionMode((int)(2));
               java.lang.String recoveredValue283 = com.spire.presentation.packages.sprisda.spr_u2156__u201C_((java.lang.String)(recoveredValue282));
               java.lang.Object recoveredValue284 = ((java.awt.image.RenderedImage)(recoveredValue1)).getProperty((java.lang.String)(recoveredValue283));
               java.lang.Object recoveredValue285 = recoveredValue284;
               java.lang.Object recoveredValue286 = java.awt.Image.UndefinedProperty;
               boolean recoveredValue287 = ((java.lang.Object)(recoveredValue284)).equals((java.lang.Object)(recoveredValue286));
               if ((recoveredValue287 ? 1 : 0) != 0) {
                  java.lang.String recoveredValue288 = "iQfF";
                  ((javax.imageio.plugins.jpeg.JPEGImageWriteParam)(recoveredValue281)).setOptimizeHuffmanTables((boolean)(((0 & 1) != 0)));
                  ((javax.imageio.plugins.jpeg.JPEGImageWriteParam)(recoveredValue281)).setProgressiveMode((int)(1));
                  java.lang.String recoveredValue289 = com.spire.presentation.packages.sprawc.spr_u2156__u201C_((java.lang.String)(recoveredValue288));
                  ((javax.imageio.plugins.jpeg.JPEGImageWriteParam)(recoveredValue281)).setCompressionType((java.lang.String)(recoveredValue289));
                  java.awt.image.RenderedImage recoveredValue290 = this.spr_u2518__u00AC__uFEFF__u2014_((java.awt.image.RenderedImage)(recoveredValue1), (int)(recoveredValue277), (int)(recoveredValue267));
                  java.awt.image.RenderedImage recoveredValue291 = recoveredValue290;
                  javax.imageio.IIOImage recoveredValue294 = new javax.imageio.IIOImage((java.awt.image.RenderedImage)(recoveredValue291), (java.util.List)((((javax.imageio.IIOImage)(arg1)).getThumbnails())), (javax.imageio.metadata.IIOMetadata)(null));
                  javax.imageio.IIOImage recoveredValue295 = recoveredValue294;
                  super.write((javax.imageio.metadata.IIOMetadata)(arg0), (javax.imageio.IIOImage)(recoveredValue295), (javax.imageio.ImageWriteParam)(recoveredValue281));
                  return;
               } else {
                  java.lang.Object[] recoveredValue296 = (java.lang.Object[])((java.lang.Object)(recoveredValue285));
                  java.lang.Object[] recoveredValue297 = (java.lang.Object[])((java.lang.Object)(recoveredValue296));
                  java.lang.Object[] recoveredValue298 = recoveredValue297;
                  int recoveredValue299 = recoveredValue297.length;
                  int recoveredValue300 = recoveredValue299;
                  int recoveredValue301 = 0;
                  int recoveredValue302 = (int)(recoveredValue301);
                  int recoveredValue303 = (int)(0);
                  looprecoveredValue304: while (true) {
                     if (recoveredValue303 >= recoveredValue300) {
                        java.lang.String recoveredValue305 = "iQfF";
                        ((javax.imageio.plugins.jpeg.JPEGImageWriteParam)(recoveredValue281)).setOptimizeHuffmanTables((boolean)(((0 & 1) != 0)));
                        ((javax.imageio.plugins.jpeg.JPEGImageWriteParam)(recoveredValue281)).setProgressiveMode((int)(1));
                        java.lang.String recoveredValue306 = com.spire.presentation.packages.sprawc.spr_u2156__u201C_((java.lang.String)(recoveredValue305));
                        ((javax.imageio.plugins.jpeg.JPEGImageWriteParam)(recoveredValue281)).setCompressionType((java.lang.String)(recoveredValue306));
                        java.awt.image.RenderedImage recoveredValue307 = this.spr_u2518__u00AC__uFEFF__u2014_((java.awt.image.RenderedImage)(recoveredValue1), (int)(recoveredValue277), (int)(recoveredValue267));
                        java.awt.image.RenderedImage recoveredValue308 = recoveredValue307;
                        javax.imageio.IIOImage recoveredValue311 = new javax.imageio.IIOImage((java.awt.image.RenderedImage)(recoveredValue308), (java.util.List)((((javax.imageio.IIOImage)(arg1)).getThumbnails())), (javax.imageio.metadata.IIOMetadata)(null));
                        javax.imageio.IIOImage recoveredValue312 = recoveredValue311;
                        super.write((javax.imageio.metadata.IIOMetadata)(arg0), (javax.imageio.IIOImage)(recoveredValue312), (javax.imageio.ImageWriteParam)(recoveredValue281));
                        return;
                     } else {
                        java.lang.Object recoveredValue313 = recoveredValue298[recoveredValue302];
                        java.lang.Object[] recoveredValue314 = (java.lang.Object[])((java.lang.Object)(recoveredValue313));
                        java.lang.Object[] recoveredValue315 = (java.lang.Object[])((java.lang.Object)(recoveredValue314));
                        java.lang.Object[] recoveredValue316 = recoveredValue315;
                        java.lang.Object recoveredValue317 = recoveredValue315[0];
                        java.lang.String recoveredValue318 = ((java.lang.Object)(recoveredValue317)).toString();
                        java.lang.String recoveredValue319 = "1d5be4b5-fa4a-452d-9cdd-5db35105e7eb";
                        boolean recoveredValue320 = ((java.lang.String)(recoveredValue318)).equals((java.lang.Object)(recoveredValue319));
                        if ((recoveredValue320 ? 1 : 0) == 0) {
                           int recoveredValue321 = recoveredValue302 + (1);
                           int recoveredValue322 = (int)(recoveredValue321);
                           int recoveredValue323 = (int)(recoveredValue321);
                           recoveredValue302 = recoveredValue322;
                           recoveredValue303 = recoveredValue323;
                           continue looprecoveredValue304;
                        } else {
                           java.lang.Object recoveredValue324 = recoveredValue316[1];
                           java.lang.Integer recoveredValue325 = (java.lang.Integer)((java.lang.Object)(recoveredValue324));
                           int recoveredValue326 = ((java.lang.Integer)(recoveredValue325)).intValue();
                           float recoveredValue327 = (float)(recoveredValue326);
                           float recoveredValue328 = (recoveredValue327 / 100.0F);
                           ((javax.imageio.plugins.jpeg.JPEGImageWriteParam)(recoveredValue281)).setCompressionQuality((float)(recoveredValue328));
                           int recoveredValue329 = recoveredValue302 + (1);
                           int recoveredValue330 = (int)(recoveredValue329);
                           int recoveredValue331 = (int)(recoveredValue329);
                           recoveredValue302 = recoveredValue330;
                           recoveredValue303 = recoveredValue331;
                           continue looprecoveredValue304;
                        }
                     }
                  }
               }
            } else {
               java.lang.Integer recoveredValue332 = java.lang.Integer.valueOf((int)(0));
               java.lang.Integer recoveredValue333 = (java.lang.Integer)((java.lang.Object)(recoveredValue332));
               java.lang.Integer recoveredValue334 = (java.lang.Integer)((java.lang.Object)(recoveredValue333));
               int recoveredValue335 = ((java.lang.Integer)(recoveredValue334)).intValue();
               int recoveredValue336 = recoveredValue335;
               javax.imageio.plugins.jpeg.JPEGImageWriteParam recoveredValue339 = new javax.imageio.plugins.jpeg.JPEGImageWriteParam((java.util.Locale)((java.util.Locale.getDefault())));
               javax.imageio.plugins.jpeg.JPEGImageWriteParam recoveredValue340 = recoveredValue339;
               java.lang.String recoveredValue341 = "\u001c \u001a!\u001d+\u000b\u001e\u0018<\u0018#\u001c:\u001c<\n";
               ((javax.imageio.plugins.jpeg.JPEGImageWriteParam)(recoveredValue340)).setCompressionMode((int)(2));
               java.lang.String recoveredValue342 = com.spire.presentation.packages.sprisda.spr_u2156__u201C_((java.lang.String)(recoveredValue341));
               java.lang.Object recoveredValue343 = ((java.awt.image.RenderedImage)(recoveredValue1)).getProperty((java.lang.String)(recoveredValue342));
               java.lang.Object recoveredValue344 = recoveredValue343;
               java.lang.Object recoveredValue345 = java.awt.Image.UndefinedProperty;
               boolean recoveredValue346 = ((java.lang.Object)(recoveredValue343)).equals((java.lang.Object)(recoveredValue345));
               if ((recoveredValue346 ? 1 : 0) != 0) {
                  java.lang.String recoveredValue347 = "iQfF";
                  ((javax.imageio.plugins.jpeg.JPEGImageWriteParam)(recoveredValue340)).setOptimizeHuffmanTables((boolean)(((0 & 1) != 0)));
                  ((javax.imageio.plugins.jpeg.JPEGImageWriteParam)(recoveredValue340)).setProgressiveMode((int)(1));
                  java.lang.String recoveredValue348 = com.spire.presentation.packages.sprawc.spr_u2156__u201C_((java.lang.String)(recoveredValue347));
                  ((javax.imageio.plugins.jpeg.JPEGImageWriteParam)(recoveredValue340)).setCompressionType((java.lang.String)(recoveredValue348));
                  java.awt.image.RenderedImage recoveredValue349 = this.spr_u2518__u00AC__uFEFF__u2014_((java.awt.image.RenderedImage)(recoveredValue1), (int)(recoveredValue336), (int)(recoveredValue267));
                  java.awt.image.RenderedImage recoveredValue350 = recoveredValue349;
                  javax.imageio.IIOImage recoveredValue353 = new javax.imageio.IIOImage((java.awt.image.RenderedImage)(recoveredValue350), (java.util.List)((((javax.imageio.IIOImage)(arg1)).getThumbnails())), (javax.imageio.metadata.IIOMetadata)(null));
                  javax.imageio.IIOImage recoveredValue354 = recoveredValue353;
                  super.write((javax.imageio.metadata.IIOMetadata)(arg0), (javax.imageio.IIOImage)(recoveredValue354), (javax.imageio.ImageWriteParam)(recoveredValue340));
                  return;
               } else {
                  java.lang.Object[] recoveredValue355 = (java.lang.Object[])((java.lang.Object)(recoveredValue344));
                  java.lang.Object[] recoveredValue356 = (java.lang.Object[])((java.lang.Object)(recoveredValue355));
                  java.lang.Object[] recoveredValue357 = recoveredValue356;
                  int recoveredValue358 = recoveredValue356.length;
                  int recoveredValue359 = recoveredValue358;
                  int recoveredValue360 = 0;
                  int recoveredValue361 = (int)(recoveredValue360);
                  int recoveredValue362 = (int)(0);
                  looprecoveredValue363: while (true) {
                     if (recoveredValue362 >= recoveredValue359) {
                        java.lang.String recoveredValue364 = "iQfF";
                        ((javax.imageio.plugins.jpeg.JPEGImageWriteParam)(recoveredValue340)).setOptimizeHuffmanTables((boolean)(((0 & 1) != 0)));
                        ((javax.imageio.plugins.jpeg.JPEGImageWriteParam)(recoveredValue340)).setProgressiveMode((int)(1));
                        java.lang.String recoveredValue365 = com.spire.presentation.packages.sprawc.spr_u2156__u201C_((java.lang.String)(recoveredValue364));
                        ((javax.imageio.plugins.jpeg.JPEGImageWriteParam)(recoveredValue340)).setCompressionType((java.lang.String)(recoveredValue365));
                        java.awt.image.RenderedImage recoveredValue366 = this.spr_u2518__u00AC__uFEFF__u2014_((java.awt.image.RenderedImage)(recoveredValue1), (int)(recoveredValue336), (int)(recoveredValue267));
                        java.awt.image.RenderedImage recoveredValue367 = recoveredValue366;
                        javax.imageio.IIOImage recoveredValue370 = new javax.imageio.IIOImage((java.awt.image.RenderedImage)(recoveredValue367), (java.util.List)((((javax.imageio.IIOImage)(arg1)).getThumbnails())), (javax.imageio.metadata.IIOMetadata)(null));
                        javax.imageio.IIOImage recoveredValue371 = recoveredValue370;
                        super.write((javax.imageio.metadata.IIOMetadata)(arg0), (javax.imageio.IIOImage)(recoveredValue371), (javax.imageio.ImageWriteParam)(recoveredValue340));
                        return;
                     } else {
                        java.lang.Object recoveredValue372 = recoveredValue357[recoveredValue361];
                        java.lang.Object[] recoveredValue373 = (java.lang.Object[])((java.lang.Object)(recoveredValue372));
                        java.lang.Object[] recoveredValue374 = (java.lang.Object[])((java.lang.Object)(recoveredValue373));
                        java.lang.Object[] recoveredValue375 = recoveredValue374;
                        java.lang.Object recoveredValue376 = recoveredValue374[0];
                        java.lang.String recoveredValue377 = ((java.lang.Object)(recoveredValue376)).toString();
                        java.lang.String recoveredValue378 = "1d5be4b5-fa4a-452d-9cdd-5db35105e7eb";
                        boolean recoveredValue379 = ((java.lang.String)(recoveredValue377)).equals((java.lang.Object)(recoveredValue378));
                        if ((recoveredValue379 ? 1 : 0) == 0) {
                           int recoveredValue380 = recoveredValue361 + (1);
                           int recoveredValue381 = (int)(recoveredValue380);
                           int recoveredValue382 = (int)(recoveredValue380);
                           recoveredValue361 = recoveredValue381;
                           recoveredValue362 = recoveredValue382;
                           continue looprecoveredValue363;
                        } else {
                           java.lang.Object recoveredValue383 = recoveredValue375[1];
                           java.lang.Integer recoveredValue384 = (java.lang.Integer)((java.lang.Object)(recoveredValue383));
                           int recoveredValue385 = ((java.lang.Integer)(recoveredValue384)).intValue();
                           float recoveredValue386 = (float)(recoveredValue385);
                           float recoveredValue387 = (recoveredValue386 / 100.0F);
                           ((javax.imageio.plugins.jpeg.JPEGImageWriteParam)(recoveredValue340)).setCompressionQuality((float)(recoveredValue387));
                           int recoveredValue388 = recoveredValue361 + (1);
                           int recoveredValue389 = (int)(recoveredValue388);
                           int recoveredValue390 = (int)(recoveredValue388);
                           recoveredValue361 = recoveredValue389;
                           recoveredValue362 = recoveredValue390;
                           continue looprecoveredValue363;
                        }
                     }
                  }
               }
            }
         } else {
            java.awt.image.ColorModel recoveredValue391 = ((java.awt.image.RenderedImage)(recoveredValue1)).getColorModel();
            int recoveredValue392 = ((java.awt.image.ColorModel)(recoveredValue391)).getPixelSize();
            int recoveredValue393 = recoveredValue392;
            java.lang.String recoveredValue394 = "qJyFmenQlBu";
            java.lang.String recoveredValue395 = com.spire.presentation.packages.sprawc.spr_u2156__u201C_((java.lang.String)(recoveredValue394));
            java.lang.Object recoveredValue396 = ((java.awt.image.RenderedImage)(recoveredValue1)).getProperty((java.lang.String)(recoveredValue395));
            java.lang.Object recoveredValue397 = recoveredValue396;
            java.lang.Object recoveredValue398 = java.awt.Image.UndefinedProperty;
            boolean recoveredValue399 = ((java.lang.Object)(recoveredValue396)).equals((java.lang.Object)(recoveredValue398));
            if ((recoveredValue399 ? 1 : 0) == 0) {
               java.lang.Integer recoveredValue400 = (java.lang.Integer)((java.lang.Object)(recoveredValue397));
               java.lang.Integer recoveredValue401 = (java.lang.Integer)((java.lang.Object)(recoveredValue400));
               int recoveredValue402 = ((java.lang.Integer)(recoveredValue401)).intValue();
               int recoveredValue403 = recoveredValue402;
               javax.imageio.plugins.jpeg.JPEGImageWriteParam recoveredValue406 = new javax.imageio.plugins.jpeg.JPEGImageWriteParam((java.util.Locale)((java.util.Locale.getDefault())));
               javax.imageio.plugins.jpeg.JPEGImageWriteParam recoveredValue407 = recoveredValue406;
               java.lang.String recoveredValue408 = "\u001c \u001a!\u001d+\u000b\u001e\u0018<\u0018#\u001c:\u001c<\n";
               ((javax.imageio.plugins.jpeg.JPEGImageWriteParam)(recoveredValue407)).setCompressionMode((int)(2));
               java.lang.String recoveredValue409 = com.spire.presentation.packages.sprisda.spr_u2156__u201C_((java.lang.String)(recoveredValue408));
               java.lang.Object recoveredValue410 = ((java.awt.image.RenderedImage)(recoveredValue1)).getProperty((java.lang.String)(recoveredValue409));
               java.lang.Object recoveredValue411 = recoveredValue410;
               java.lang.Object recoveredValue412 = java.awt.Image.UndefinedProperty;
               boolean recoveredValue413 = ((java.lang.Object)(recoveredValue410)).equals((java.lang.Object)(recoveredValue412));
               if ((recoveredValue413 ? 1 : 0) != 0) {
                  java.lang.String recoveredValue414 = "iQfF";
                  ((javax.imageio.plugins.jpeg.JPEGImageWriteParam)(recoveredValue407)).setOptimizeHuffmanTables((boolean)(((0 & 1) != 0)));
                  ((javax.imageio.plugins.jpeg.JPEGImageWriteParam)(recoveredValue407)).setProgressiveMode((int)(1));
                  java.lang.String recoveredValue415 = com.spire.presentation.packages.sprawc.spr_u2156__u201C_((java.lang.String)(recoveredValue414));
                  ((javax.imageio.plugins.jpeg.JPEGImageWriteParam)(recoveredValue407)).setCompressionType((java.lang.String)(recoveredValue415));
                  java.awt.image.RenderedImage recoveredValue416 = this.spr_u2518__u00AC__uFEFF__u2014_((java.awt.image.RenderedImage)(recoveredValue1), (int)(recoveredValue403), (int)(recoveredValue393));
                  java.awt.image.RenderedImage recoveredValue417 = recoveredValue416;
                  javax.imageio.IIOImage recoveredValue420 = new javax.imageio.IIOImage((java.awt.image.RenderedImage)(recoveredValue417), (java.util.List)((((javax.imageio.IIOImage)(arg1)).getThumbnails())), (javax.imageio.metadata.IIOMetadata)(null));
                  javax.imageio.IIOImage recoveredValue421 = recoveredValue420;
                  super.write((javax.imageio.metadata.IIOMetadata)(arg0), (javax.imageio.IIOImage)(recoveredValue421), (javax.imageio.ImageWriteParam)(recoveredValue407));
                  return;
               } else {
                  java.lang.Object[] recoveredValue422 = (java.lang.Object[])((java.lang.Object)(recoveredValue411));
                  java.lang.Object[] recoveredValue423 = (java.lang.Object[])((java.lang.Object)(recoveredValue422));
                  java.lang.Object[] recoveredValue424 = recoveredValue423;
                  int recoveredValue425 = recoveredValue423.length;
                  int recoveredValue426 = recoveredValue425;
                  int recoveredValue427 = 0;
                  int recoveredValue428 = (int)(recoveredValue427);
                  int recoveredValue429 = (int)(0);
                  looprecoveredValue430: while (true) {
                     if (recoveredValue429 >= recoveredValue426) {
                        java.lang.String recoveredValue431 = "iQfF";
                        ((javax.imageio.plugins.jpeg.JPEGImageWriteParam)(recoveredValue407)).setOptimizeHuffmanTables((boolean)(((0 & 1) != 0)));
                        ((javax.imageio.plugins.jpeg.JPEGImageWriteParam)(recoveredValue407)).setProgressiveMode((int)(1));
                        java.lang.String recoveredValue432 = com.spire.presentation.packages.sprawc.spr_u2156__u201C_((java.lang.String)(recoveredValue431));
                        ((javax.imageio.plugins.jpeg.JPEGImageWriteParam)(recoveredValue407)).setCompressionType((java.lang.String)(recoveredValue432));
                        java.awt.image.RenderedImage recoveredValue433 = this.spr_u2518__u00AC__uFEFF__u2014_((java.awt.image.RenderedImage)(recoveredValue1), (int)(recoveredValue403), (int)(recoveredValue393));
                        java.awt.image.RenderedImage recoveredValue434 = recoveredValue433;
                        javax.imageio.IIOImage recoveredValue437 = new javax.imageio.IIOImage((java.awt.image.RenderedImage)(recoveredValue434), (java.util.List)((((javax.imageio.IIOImage)(arg1)).getThumbnails())), (javax.imageio.metadata.IIOMetadata)(null));
                        javax.imageio.IIOImage recoveredValue438 = recoveredValue437;
                        super.write((javax.imageio.metadata.IIOMetadata)(arg0), (javax.imageio.IIOImage)(recoveredValue438), (javax.imageio.ImageWriteParam)(recoveredValue407));
                        return;
                     } else {
                        java.lang.Object recoveredValue439 = recoveredValue424[recoveredValue428];
                        java.lang.Object[] recoveredValue440 = (java.lang.Object[])((java.lang.Object)(recoveredValue439));
                        java.lang.Object[] recoveredValue441 = (java.lang.Object[])((java.lang.Object)(recoveredValue440));
                        java.lang.Object[] recoveredValue442 = recoveredValue441;
                        java.lang.Object recoveredValue443 = recoveredValue441[0];
                        java.lang.String recoveredValue444 = ((java.lang.Object)(recoveredValue443)).toString();
                        java.lang.String recoveredValue445 = "1d5be4b5-fa4a-452d-9cdd-5db35105e7eb";
                        boolean recoveredValue446 = ((java.lang.String)(recoveredValue444)).equals((java.lang.Object)(recoveredValue445));
                        if ((recoveredValue446 ? 1 : 0) == 0) {
                           int recoveredValue447 = recoveredValue428 + (1);
                           int recoveredValue448 = (int)(recoveredValue447);
                           int recoveredValue449 = (int)(recoveredValue447);
                           recoveredValue428 = recoveredValue448;
                           recoveredValue429 = recoveredValue449;
                           continue looprecoveredValue430;
                        } else {
                           java.lang.Object recoveredValue450 = recoveredValue442[1];
                           java.lang.Integer recoveredValue451 = (java.lang.Integer)((java.lang.Object)(recoveredValue450));
                           int recoveredValue452 = ((java.lang.Integer)(recoveredValue451)).intValue();
                           float recoveredValue453 = (float)(recoveredValue452);
                           float recoveredValue454 = (recoveredValue453 / 100.0F);
                           ((javax.imageio.plugins.jpeg.JPEGImageWriteParam)(recoveredValue407)).setCompressionQuality((float)(recoveredValue454));
                           int recoveredValue455 = recoveredValue428 + (1);
                           int recoveredValue456 = (int)(recoveredValue455);
                           int recoveredValue457 = (int)(recoveredValue455);
                           recoveredValue428 = recoveredValue456;
                           recoveredValue429 = recoveredValue457;
                           continue looprecoveredValue430;
                        }
                     }
                  }
               }
            } else {
               java.lang.Integer recoveredValue458 = java.lang.Integer.valueOf((int)(0));
               java.lang.Integer recoveredValue459 = (java.lang.Integer)((java.lang.Object)(recoveredValue458));
               java.lang.Integer recoveredValue460 = (java.lang.Integer)((java.lang.Object)(recoveredValue459));
               int recoveredValue461 = ((java.lang.Integer)(recoveredValue460)).intValue();
               int recoveredValue462 = recoveredValue461;
               javax.imageio.plugins.jpeg.JPEGImageWriteParam recoveredValue465 = new javax.imageio.plugins.jpeg.JPEGImageWriteParam((java.util.Locale)((java.util.Locale.getDefault())));
               javax.imageio.plugins.jpeg.JPEGImageWriteParam recoveredValue466 = recoveredValue465;
               java.lang.String recoveredValue467 = "\u001c \u001a!\u001d+\u000b\u001e\u0018<\u0018#\u001c:\u001c<\n";
               ((javax.imageio.plugins.jpeg.JPEGImageWriteParam)(recoveredValue466)).setCompressionMode((int)(2));
               java.lang.String recoveredValue468 = com.spire.presentation.packages.sprisda.spr_u2156__u201C_((java.lang.String)(recoveredValue467));
               java.lang.Object recoveredValue469 = ((java.awt.image.RenderedImage)(recoveredValue1)).getProperty((java.lang.String)(recoveredValue468));
               java.lang.Object recoveredValue470 = recoveredValue469;
               java.lang.Object recoveredValue471 = java.awt.Image.UndefinedProperty;
               boolean recoveredValue472 = ((java.lang.Object)(recoveredValue469)).equals((java.lang.Object)(recoveredValue471));
               if ((recoveredValue472 ? 1 : 0) != 0) {
                  java.lang.String recoveredValue473 = "iQfF";
                  ((javax.imageio.plugins.jpeg.JPEGImageWriteParam)(recoveredValue466)).setOptimizeHuffmanTables((boolean)(((0 & 1) != 0)));
                  ((javax.imageio.plugins.jpeg.JPEGImageWriteParam)(recoveredValue466)).setProgressiveMode((int)(1));
                  java.lang.String recoveredValue474 = com.spire.presentation.packages.sprawc.spr_u2156__u201C_((java.lang.String)(recoveredValue473));
                  ((javax.imageio.plugins.jpeg.JPEGImageWriteParam)(recoveredValue466)).setCompressionType((java.lang.String)(recoveredValue474));
                  java.awt.image.RenderedImage recoveredValue475 = this.spr_u2518__u00AC__uFEFF__u2014_((java.awt.image.RenderedImage)(recoveredValue1), (int)(recoveredValue462), (int)(recoveredValue393));
                  java.awt.image.RenderedImage recoveredValue476 = recoveredValue475;
                  javax.imageio.IIOImage recoveredValue479 = new javax.imageio.IIOImage((java.awt.image.RenderedImage)(recoveredValue476), (java.util.List)((((javax.imageio.IIOImage)(arg1)).getThumbnails())), (javax.imageio.metadata.IIOMetadata)(null));
                  javax.imageio.IIOImage recoveredValue480 = recoveredValue479;
                  super.write((javax.imageio.metadata.IIOMetadata)(arg0), (javax.imageio.IIOImage)(recoveredValue480), (javax.imageio.ImageWriteParam)(recoveredValue466));
                  return;
               } else {
                  java.lang.Object[] recoveredValue481 = (java.lang.Object[])((java.lang.Object)(recoveredValue470));
                  java.lang.Object[] recoveredValue482 = (java.lang.Object[])((java.lang.Object)(recoveredValue481));
                  java.lang.Object[] recoveredValue483 = recoveredValue482;
                  int recoveredValue484 = recoveredValue482.length;
                  int recoveredValue485 = recoveredValue484;
                  int recoveredValue486 = 0;
                  int recoveredValue487 = (int)(recoveredValue486);
                  int recoveredValue488 = (int)(0);
                  looprecoveredValue489: while (true) {
                     if (recoveredValue488 >= recoveredValue485) {
                        java.lang.String recoveredValue490 = "iQfF";
                        ((javax.imageio.plugins.jpeg.JPEGImageWriteParam)(recoveredValue466)).setOptimizeHuffmanTables((boolean)(((0 & 1) != 0)));
                        ((javax.imageio.plugins.jpeg.JPEGImageWriteParam)(recoveredValue466)).setProgressiveMode((int)(1));
                        java.lang.String recoveredValue491 = com.spire.presentation.packages.sprawc.spr_u2156__u201C_((java.lang.String)(recoveredValue490));
                        ((javax.imageio.plugins.jpeg.JPEGImageWriteParam)(recoveredValue466)).setCompressionType((java.lang.String)(recoveredValue491));
                        java.awt.image.RenderedImage recoveredValue492 = this.spr_u2518__u00AC__uFEFF__u2014_((java.awt.image.RenderedImage)(recoveredValue1), (int)(recoveredValue462), (int)(recoveredValue393));
                        java.awt.image.RenderedImage recoveredValue493 = recoveredValue492;
                        javax.imageio.IIOImage recoveredValue496 = new javax.imageio.IIOImage((java.awt.image.RenderedImage)(recoveredValue493), (java.util.List)((((javax.imageio.IIOImage)(arg1)).getThumbnails())), (javax.imageio.metadata.IIOMetadata)(null));
                        javax.imageio.IIOImage recoveredValue497 = recoveredValue496;
                        super.write((javax.imageio.metadata.IIOMetadata)(arg0), (javax.imageio.IIOImage)(recoveredValue497), (javax.imageio.ImageWriteParam)(recoveredValue466));
                        return;
                     } else {
                        java.lang.Object recoveredValue498 = recoveredValue483[recoveredValue487];
                        java.lang.Object[] recoveredValue499 = (java.lang.Object[])((java.lang.Object)(recoveredValue498));
                        java.lang.Object[] recoveredValue500 = (java.lang.Object[])((java.lang.Object)(recoveredValue499));
                        java.lang.Object[] recoveredValue501 = recoveredValue500;
                        java.lang.Object recoveredValue502 = recoveredValue500[0];
                        java.lang.String recoveredValue503 = ((java.lang.Object)(recoveredValue502)).toString();
                        java.lang.String recoveredValue504 = "1d5be4b5-fa4a-452d-9cdd-5db35105e7eb";
                        boolean recoveredValue505 = ((java.lang.String)(recoveredValue503)).equals((java.lang.Object)(recoveredValue504));
                        if ((recoveredValue505 ? 1 : 0) == 0) {
                           int recoveredValue506 = recoveredValue487 + (1);
                           int recoveredValue507 = (int)(recoveredValue506);
                           int recoveredValue508 = (int)(recoveredValue506);
                           recoveredValue487 = recoveredValue507;
                           recoveredValue488 = recoveredValue508;
                           continue looprecoveredValue489;
                        } else {
                           java.lang.Object recoveredValue509 = recoveredValue501[1];
                           java.lang.Integer recoveredValue510 = (java.lang.Integer)((java.lang.Object)(recoveredValue509));
                           int recoveredValue511 = ((java.lang.Integer)(recoveredValue510)).intValue();
                           float recoveredValue512 = (float)(recoveredValue511);
                           float recoveredValue513 = (recoveredValue512 / 100.0F);
                           ((javax.imageio.plugins.jpeg.JPEGImageWriteParam)(recoveredValue466)).setCompressionQuality((float)(recoveredValue513));
                           int recoveredValue514 = recoveredValue487 + (1);
                           int recoveredValue515 = (int)(recoveredValue514);
                           int recoveredValue516 = (int)(recoveredValue514);
                           recoveredValue487 = recoveredValue515;
                           recoveredValue488 = recoveredValue516;
                           continue looprecoveredValue489;
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private java.awt.image.RenderedImage spr_u2518__u00AC__uFEFF__u2014_(java.awt.image.RenderedImage arg0, int arg1, int arg2) {
      java.awt.image.RenderedImage recoveredValue0 = arg0;
      java.awt.image.BufferedImage recoveredValue1 = (java.awt.image.BufferedImage)((java.lang.Object)(arg0));
      java.awt.image.ColorModel recoveredValue2 = ((java.awt.image.BufferedImage)(recoveredValue1)).getColorModel();
      java.awt.image.ColorModel recoveredValue3 = recoveredValue2;
      java.awt.color.ColorSpace recoveredValue4 = ((java.awt.image.ColorModel)(recoveredValue2)).getColorSpace();
      java.awt.color.ColorSpace recoveredValue5 = recoveredValue4;
      boolean recoveredValue6 = ((java.lang.Object)(recoveredValue4) instanceof com.spire.presentation.packages.sprbrfa);
      java.awt.image.RenderedImage recoveredValue17;
      joinrecoveredValue7: {
if ((recoveredValue6 ? 1 : 0) == 0) {
         recoveredValue17 = (java.awt.image.RenderedImage)(recoveredValue0);
         break joinrecoveredValue7;
      } else {
         java.awt.image.ColorConvertOp recoveredValue11 = new java.awt.image.ColorConvertOp((java.awt.color.ColorSpace)(recoveredValue5), (java.awt.color.ColorSpace)((java.awt.color.ColorSpace.getInstance((int)(1004)))), (java.awt.RenderingHints)(null));
         java.awt.image.ColorConvertOp recoveredValue12 = recoveredValue11;
         java.awt.image.BufferedImage recoveredValue13 = (java.awt.image.BufferedImage)((java.lang.Object)(recoveredValue0));
         java.awt.image.BufferedImage recoveredValue14 = ((java.awt.image.ColorConvertOp)(recoveredValue11)).filter((java.awt.image.BufferedImage)(recoveredValue13), (java.awt.image.BufferedImage)(null));
         java.awt.image.BufferedImage recoveredValue15 = recoveredValue14;
         recoveredValue17 = (java.awt.image.RenderedImage)(recoveredValue15);
         break joinrecoveredValue7;
      }
      }
      boolean recoveredValue18 = ((java.lang.Object)(recoveredValue3) instanceof java.awt.image.DirectColorModel);
      if ((recoveredValue18 ? 1 : 0) == 0) {
         boolean recoveredValue19 = ((java.lang.Object)(recoveredValue3) instanceof java.awt.image.ComponentColorModel);
         if ((recoveredValue19 ? 1 : 0) == 0) {
            return (java.awt.image.RenderedImage)(recoveredValue17);
         } else {
            java.awt.image.BufferedImage recoveredValue20 = (java.awt.image.BufferedImage)((java.lang.Object)(recoveredValue17));
            java.awt.image.WritableRaster recoveredValue21 = ((java.awt.image.BufferedImage)(recoveredValue20)).getRaster();
            java.awt.image.WritableRaster recoveredValue22 = recoveredValue21;
            java.awt.image.DataBuffer recoveredValue23 = ((java.awt.image.Raster)(recoveredValue21)).getDataBuffer();
            java.awt.image.DataBuffer recoveredValue24 = recoveredValue23;
            java.awt.image.ComponentColorModel recoveredValue25 = (java.awt.image.ComponentColorModel)((java.lang.Object)(recoveredValue3));
            java.awt.image.ComponentColorModel recoveredValue26 = recoveredValue25;
            java.lang.Object recoveredValue27 = null;
            java.lang.Object recoveredValue28 = null;
            java.lang.Object recoveredValue29 = null;
            int recoveredValue30 = ((java.awt.image.ComponentColorModel)(recoveredValue26)).getNumColorComponents();
            if (recoveredValue30 > 3) {
               return (java.awt.image.RenderedImage)(recoveredValue17);
            } else {
               if (arg2 < 24) {
                  return (java.awt.image.RenderedImage)(recoveredValue17);
               } else {
                  java.awt.image.DirectColorModel recoveredValue32 = new java.awt.image.DirectColorModel((int)(24), (int)(16711680), (int)(65280), (int)(255));
                  java.awt.image.DirectColorModel recoveredValue33 = recoveredValue32;
                  int[] recoveredValue34 = new int[3];
                  int recoveredValue35 = ((java.awt.image.DirectColorModel)(recoveredValue33)).getRedMask();
                  recoveredValue34[0] = recoveredValue35;
                  int recoveredValue36 = ((java.awt.image.DirectColorModel)(recoveredValue33)).getGreenMask();
                  recoveredValue34[1] = recoveredValue36;
                  int recoveredValue37 = ((java.awt.image.DirectColorModel)(recoveredValue33)).getBlueMask();
                  recoveredValue34[2] = recoveredValue37;
                  int[] recoveredValue38 = recoveredValue34;
                  java.awt.image.SinglePixelPackedSampleModel recoveredValue42 = new java.awt.image.SinglePixelPackedSampleModel((int)(3), (int)((((java.awt.image.RenderedImage)(recoveredValue17)).getWidth())), (int)((((java.awt.image.RenderedImage)(recoveredValue17)).getHeight())), (int[])(recoveredValue38));
                  java.awt.image.SinglePixelPackedSampleModel recoveredValue43 = recoveredValue42;
                  boolean recoveredValue44 = ((java.lang.Object)(recoveredValue24) instanceof java.awt.image.DataBufferInt);
                  java.awt.image.DataBufferInt recoveredValue54;
                  joinrecoveredValue45: {
            if ((recoveredValue44 ? 1 : 0) == 0) {
                     java.awt.image.DataBufferInt recoveredValue50 = new java.awt.image.DataBufferInt((int)((((((java.awt.image.RenderedImage)(recoveredValue17)).getWidth()) * (((java.awt.image.RenderedImage)(recoveredValue17)).getHeight())))));
                     recoveredValue54 = (java.awt.image.DataBufferInt)(recoveredValue50);
                     break joinrecoveredValue45;
                  } else {
                     java.awt.image.DataBufferInt recoveredValue52 = (java.awt.image.DataBufferInt)((java.lang.Object)(recoveredValue24));
                     recoveredValue54 = (java.awt.image.DataBufferInt)(recoveredValue52);
                     break joinrecoveredValue45;
                  }
                  }
                  java.awt.image.DataBufferInt recoveredValue55 = recoveredValue54;
                  boolean recoveredValue56 = ((java.lang.Object)(recoveredValue24) instanceof java.awt.image.DataBufferByte);
                  if ((recoveredValue56 ? 1 : 0) == 0) {
                     java.awt.image.BufferedImage recoveredValue61 = new java.awt.image.BufferedImage((java.awt.image.ColorModel)(recoveredValue33), (java.awt.image.WritableRaster)((java.awt.image.Raster.createWritableRaster((java.awt.image.SampleModel)(recoveredValue43), (java.awt.image.DataBuffer)(recoveredValue55), (java.awt.Point)(null)))), (boolean)((((java.awt.image.BufferedImage)(((java.awt.image.BufferedImage)((java.lang.Object)(recoveredValue17))))).isAlphaPremultiplied())), (java.util.Hashtable)(null));
                     java.awt.image.BufferedImage recoveredValue62 = recoveredValue61;
                     return (java.awt.image.RenderedImage)(recoveredValue61);
                  } else {
                     java.awt.image.DataBufferByte recoveredValue63 = (java.awt.image.DataBufferByte)((java.lang.Object)(recoveredValue24));
                     java.awt.image.DataBufferByte recoveredValue64 = recoveredValue63;
                     int recoveredValue65 = 0;
                     int recoveredValue66 = (int)(recoveredValue65);
                     int recoveredValue67 = (int)(0);
                     looprecoveredValue68: while (true) {
                        int recoveredValue69 = ((java.awt.image.DataBufferByte)(recoveredValue64)).getNumBanks();
                        if (recoveredValue67 >= recoveredValue69) {
                           java.awt.image.BufferedImage recoveredValue74 = new java.awt.image.BufferedImage((java.awt.image.ColorModel)(recoveredValue33), (java.awt.image.WritableRaster)((java.awt.image.Raster.createWritableRaster((java.awt.image.SampleModel)(recoveredValue43), (java.awt.image.DataBuffer)(recoveredValue55), (java.awt.Point)(null)))), (boolean)((((java.awt.image.BufferedImage)(((java.awt.image.BufferedImage)((java.lang.Object)(recoveredValue17))))).isAlphaPremultiplied())), (java.util.Hashtable)(null));
                           java.awt.image.BufferedImage recoveredValue75 = recoveredValue74;
                           return (java.awt.image.RenderedImage)(recoveredValue74);
                        } else {
                           byte[] recoveredValue76 = ((java.awt.image.DataBufferByte)(recoveredValue64)).getData((int)(recoveredValue66));
                           byte[] recoveredValue77 = recoveredValue76;
                           int recoveredValue78 = ((java.awt.image.ComponentColorModel)(recoveredValue26)).getNumComponents();
                           int recoveredValue79 = recoveredValue78;
                           int recoveredValue80 = ((java.awt.image.ComponentColorModel)(recoveredValue26)).getNumColorComponents();
                           int recoveredValue81 = recoveredValue80;
                           int recoveredValue82 = 0;
                           int recoveredValue83 = (int)(recoveredValue82);
                           int recoveredValue84 = (int)(0);
                           looprecoveredValue85: while (true) {
                              int recoveredValue86 = recoveredValue77.length;
                              if (recoveredValue84 >= recoveredValue86) {
                                 int recoveredValue87 = recoveredValue66 + (1);
                                 int recoveredValue88 = (int)(recoveredValue87);
                                 int recoveredValue89 = (int)(recoveredValue87);
                                 recoveredValue66 = recoveredValue88;
                                 recoveredValue67 = recoveredValue89;
                                 continue looprecoveredValue68;
                              } else {
                                 byte[] recoveredValue90 = new byte[recoveredValue79];
                                 byte[] recoveredValue91 = recoveredValue90;
                                 boolean recoveredValue92 = ((java.lang.Object)(recoveredValue22) instanceof sun.awt.image.ByteInterleavedRaster);
                                 if ((recoveredValue92 ? 1 : 0) == 0) {
                                    java.lang.System.arraycopy((java.lang.Object)(recoveredValue77), (int)(recoveredValue83), (java.lang.Object)(recoveredValue91), (int)(0), (int)(recoveredValue79));
                                    int recoveredValue93 = ((java.awt.image.ComponentColorModel)(recoveredValue26)).getAlpha((java.lang.Object)(recoveredValue91));
                                    int recoveredValue94 = recoveredValue93;
                                    int recoveredValue95 = ((java.awt.image.ComponentColorModel)(recoveredValue26)).getRed((java.lang.Object)(recoveredValue91));
                                    int recoveredValue96 = recoveredValue95;
                                    int recoveredValue97 = ((java.awt.image.ComponentColorModel)(recoveredValue26)).getGreen((java.lang.Object)(recoveredValue91));
                                    int recoveredValue98 = recoveredValue97;
                                    int recoveredValue99 = ((java.awt.image.ComponentColorModel)(recoveredValue26)).getBlue((java.lang.Object)(recoveredValue91));
                                    int recoveredValue100 = recoveredValue99;
                                    int recoveredValue101 = (recoveredValue94 << 24);
                                    int recoveredValue102 = (recoveredValue96 << 16);
                                    int recoveredValue103 = (recoveredValue101 | recoveredValue102);
                                    int recoveredValue104 = (recoveredValue98 << 8);
                                    int recoveredValue105 = (recoveredValue103 | recoveredValue104);
                                    int recoveredValue106 = (recoveredValue105 | recoveredValue100);
                                    int recoveredValue107 = recoveredValue106;
                                    int recoveredValue108 = (recoveredValue83 / recoveredValue79);
                                    ((java.awt.image.DataBufferInt)(recoveredValue55)).setElem((int)(0), (int)(recoveredValue108), (int)(recoveredValue107));
                                    int recoveredValue109 = (recoveredValue83 + recoveredValue79);
                                    int recoveredValue110 = recoveredValue109;
                                    int recoveredValue111 = (int)(recoveredValue110);
                                    int recoveredValue112 = (int)(recoveredValue109);
                                    recoveredValue83 = recoveredValue111;
                                    recoveredValue84 = recoveredValue112;
                                    continue looprecoveredValue85;
                                 } else {
                                    sun.awt.image.ByteInterleavedRaster recoveredValue113 = (sun.awt.image.ByteInterleavedRaster)((java.lang.Object)(recoveredValue22));
                                    int[] recoveredValue114 = ((sun.awt.image.ByteInterleavedRaster)(recoveredValue113)).getDataOffsets();
                                    int[] recoveredValue115 = recoveredValue114;
                                    int recoveredValue116 = 0;
                                    int recoveredValue117 = (int)(recoveredValue116);
                                    int recoveredValue118 = (int)(0);
                                    looprecoveredValue119: while (true) {
                                       if (recoveredValue118 >= recoveredValue79) {
                                          int recoveredValue120 = ((java.awt.image.ComponentColorModel)(recoveredValue26)).getAlpha((java.lang.Object)(recoveredValue91));
                                          int recoveredValue121 = recoveredValue120;
                                          int recoveredValue122 = ((java.awt.image.ComponentColorModel)(recoveredValue26)).getRed((java.lang.Object)(recoveredValue91));
                                          int recoveredValue123 = recoveredValue122;
                                          int recoveredValue124 = ((java.awt.image.ComponentColorModel)(recoveredValue26)).getGreen((java.lang.Object)(recoveredValue91));
                                          int recoveredValue125 = recoveredValue124;
                                          int recoveredValue126 = ((java.awt.image.ComponentColorModel)(recoveredValue26)).getBlue((java.lang.Object)(recoveredValue91));
                                          int recoveredValue127 = recoveredValue126;
                                          int recoveredValue128 = (recoveredValue121 << 24);
                                          int recoveredValue129 = (recoveredValue123 << 16);
                                          int recoveredValue130 = (recoveredValue128 | recoveredValue129);
                                          int recoveredValue131 = (recoveredValue125 << 8);
                                          int recoveredValue132 = (recoveredValue130 | recoveredValue131);
                                          int recoveredValue133 = (recoveredValue132 | recoveredValue127);
                                          int recoveredValue134 = recoveredValue133;
                                          int recoveredValue135 = (recoveredValue83 / recoveredValue79);
                                          ((java.awt.image.DataBufferInt)(recoveredValue55)).setElem((int)(0), (int)(recoveredValue135), (int)(recoveredValue134));
                                          int recoveredValue136 = (recoveredValue83 + recoveredValue79);
                                          int recoveredValue137 = recoveredValue136;
                                          int recoveredValue138 = (int)(recoveredValue137);
                                          int recoveredValue139 = (int)(recoveredValue136);
                                          recoveredValue83 = recoveredValue138;
                                          recoveredValue84 = recoveredValue139;
                                          continue looprecoveredValue85;
                                       } else {
                                          int recoveredValue140 = recoveredValue115[recoveredValue117];
                                          int recoveredValue141 = (recoveredValue83 + recoveredValue140);
                                          byte recoveredValue142 = recoveredValue77[recoveredValue141];
                                          int recoveredValue143 = recoveredValue117 + (1);
                                          recoveredValue91[recoveredValue117] = recoveredValue142;
                                          int recoveredValue144 = (int)(recoveredValue143);
                                          int recoveredValue145 = (int)(recoveredValue143);
                                          recoveredValue117 = recoveredValue144;
                                          recoveredValue118 = recoveredValue145;
                                          continue looprecoveredValue119;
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
         java.awt.image.BufferedImage recoveredValue146 = (java.awt.image.BufferedImage)((java.lang.Object)(recoveredValue17));
         java.awt.image.WritableRaster recoveredValue147 = ((java.awt.image.BufferedImage)(recoveredValue146)).getRaster();
         java.awt.image.WritableRaster recoveredValue148 = recoveredValue147;
         java.awt.image.DataBuffer recoveredValue149 = ((java.awt.image.Raster)(recoveredValue147)).getDataBuffer();
         java.awt.image.DataBuffer recoveredValue150 = recoveredValue149;
         java.awt.image.DirectColorModel recoveredValue151 = (java.awt.image.DirectColorModel)((java.lang.Object)(recoveredValue3));
         java.awt.image.DirectColorModel recoveredValue152 = recoveredValue151;
         java.lang.Object recoveredValue153 = null;
         java.lang.Object recoveredValue154 = null;
         java.lang.Object recoveredValue155 = null;
         int recoveredValue156 = ((java.awt.image.DirectColorModel)(recoveredValue152)).getNumColorComponents();
         if (recoveredValue156 > 3) {
            return (java.awt.image.RenderedImage)(recoveredValue17);
         } else {
            if (!(arg2 < 24)) {
               java.awt.image.DirectColorModel recoveredValue161 = new java.awt.image.DirectColorModel((int)(24), (int)((((java.awt.image.DirectColorModel)(recoveredValue152)).getRedMask())), (int)((((java.awt.image.DirectColorModel)(recoveredValue152)).getGreenMask())), (int)((((java.awt.image.DirectColorModel)(recoveredValue152)).getBlueMask())));
               java.awt.image.DirectColorModel recoveredValue162 = recoveredValue161;
               int[] recoveredValue163 = new int[3];
               int recoveredValue164 = ((java.awt.image.DirectColorModel)(recoveredValue162)).getRedMask();
               recoveredValue163[0] = recoveredValue164;
               int recoveredValue165 = ((java.awt.image.DirectColorModel)(recoveredValue162)).getGreenMask();
               recoveredValue163[1] = recoveredValue165;
               int recoveredValue166 = ((java.awt.image.DirectColorModel)(recoveredValue162)).getBlueMask();
               recoveredValue163[2] = recoveredValue166;
               int[] recoveredValue167 = recoveredValue163;
               java.awt.image.SinglePixelPackedSampleModel recoveredValue171 = new java.awt.image.SinglePixelPackedSampleModel((int)(3), (int)((((java.awt.image.RenderedImage)(recoveredValue17)).getWidth())), (int)((((java.awt.image.RenderedImage)(recoveredValue17)).getHeight())), (int[])(recoveredValue167));
               java.awt.image.SinglePixelPackedSampleModel recoveredValue172 = recoveredValue171;
               java.awt.image.BufferedImage recoveredValue177 = new java.awt.image.BufferedImage((java.awt.image.ColorModel)(recoveredValue162), (java.awt.image.WritableRaster)((java.awt.image.Raster.createWritableRaster((java.awt.image.SampleModel)(recoveredValue172), (java.awt.image.DataBuffer)(recoveredValue150), (java.awt.Point)(null)))), (boolean)((((java.awt.image.BufferedImage)(((java.awt.image.BufferedImage)((java.lang.Object)(recoveredValue17))))).isAlphaPremultiplied())), (java.util.Hashtable)(null));
               java.awt.image.BufferedImage recoveredValue178 = recoveredValue177;
               return (java.awt.image.RenderedImage)(recoveredValue177);
            }
            return (java.awt.image.RenderedImage)(recoveredValue17);
         }
      }
   }
}
