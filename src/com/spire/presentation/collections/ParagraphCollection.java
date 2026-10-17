package com.spire.presentation.collections;

import com.spire.presentation.ParagraphEx;
import com.spire.presentation.PortionEx;
import com.spire.presentation.TextAlignmentType;
import com.spire.presentation.drawing.FillFormatType;
import com.spire.presentation.packages.sprbmaa;
import com.spire.presentation.packages.sprcul;
import com.spire.presentation.packages.sprenr;
import com.spire.presentation.packages.spridaa;
import com.spire.presentation.packages.sprnnp;
import com.spire.presentation.packages.sprovja;
import com.spire.presentation.packages.sprtca;
import com.spire.presentation.packages.sprvvja;
import com.spire.presentation.packages.sprwvn;
import com.spire.presentation.packages.sprww;
import java.awt.Color;
import java.util.ArrayList;

public final class ParagraphCollection extends ParagraphList implements sprww {
   public void copyTo(Object[] aobject, int i) {
      sprovja.spr_u232D__u2444__uFEFF__u2014_/* $VF was: spr⌭⑄﻿— */((ArrayList)sprwvn.spr_u233C__u2510_/* $VF was: spr⌼┐ */(this.spr_u00A9_), aobject, i);
   }

   public ParagraphEx addParagraphFromMathMLCode(String s) throws Exception {
      ParagraphEx a;
      ParagraphEx paragraphex1 = a = new ParagraphEx();
      paragraphex1.getParagraphProperties().getDefaultTextRangeProperties().getFill().setFillType(FillFormatType.SOLID);
      paragraphex1.getParagraphProperties().getDefaultTextRangeProperties().getFill().getSolidColor().setColor(Color.BLACK);
      sprbmaa sprbmaa = new sprbmaa();
      spridaa spridaa = new spridaa(sprbmaa);
      String s1 = sprnnp.spr_u2156__u201C_/* $VF was: spr⅖“ */(
         "t?yjr3h&%2&-r?u| *<.rqg-+6-3)-f18;&&%2.1:3)*;p',/q,,))!0/3$qznxhg3)7&|h&%2&-r?yju| *<.rqg-+6-3)-f3!=:1;1.*f='3g1.8!=-q,,))!0/qznyng3)7&|vb%d'\u0013)* \u000e),)~03$0;d%cj6<*8dgq;= ;%?;p'.-003$8',%?<-f1:9g1.8!=-\u001a'==3-0<qznxhg3)* |v"
      );
      String s2 = sprcul.spr_u2156__u201C_/* $VF was: spr⅖“ */(
         "'\u000e!\fV\u0002o\u000bK\u0002i\u0002K\u0011%_vYq\u0000;\u000e!\u0015z\u000f&Ax\u0006u\u0017~\u0011\\\u0011t\u0016kA4]'LvYt.z\u0017s3z\u0011z3i]'LvYt.z\u0017s3z\u0011z]'LzR/Yv]"
      );
      String s3 = spridaa.spr_u2444__u25A9_/* $VF was: spr⑄▩ */(s);
      String s4 = new StringBuilder().insert(0, s1).append(s3).append(s2).toString();
      sprenr ax;
      sprenr sprenrx = ax = (sprenr)this.spr_u201C_.spr_u06E9_;
      sprenrx.spr_u00A9_ = true;
      if (((com.spire.presentation.ShapeNode)sprenrx).spr_u203C_ != null && ((com.spire.presentation.ShapeNode)ax).spr_u203C_.getFontColor() != null) {
         ((com.spire.presentation.ShapeNode)ax).spr_u203C_.getFontColor().setColor(Color.black);
      }

      PortionEx axx = new PortionEx();
      axx.spr_u2020_ = s4;
      a.spr_u201D_ = true;
      a.getTextRanges().append(axx);
      this.append(a);
      return a;
   }

   @Override
   public int size() {
      return this.getCount();
   }

   @Override
   public void copyTo(sprvvja sprvvja, int i) {
   }

   public ParagraphEx addParagraphFromLatexMathCode(String s) throws Exception {
      ParagraphEx a = new ParagraphEx();
      a.getParagraphProperties().getDefaultTextRangeProperties().getFill().setFillType(FillFormatType.SOLID);
      a.getParagraphProperties().getDefaultTextRangeProperties().getFill().getSolidColor().setColor(Color.BLACK);
      this.spr_u21C7__u3004_/* $VF was: spr⇇〄 */(s, a);
      this.append(a);
      return a;
   }

   @Override
   public sprtca iterator() {
      return this.spr_u00A9_.iterator();
   }

   @Override
   public boolean isSynchronized() {
      return false;
   }

   @Override
   public Object getSyncRoot() {
      return this;
   }

   public ParagraphEx spr_u21C7__u3004_/* $VF was: spr⇇〄 */(String s, ParagraphEx paragraphex) throws Exception {
      sprbmaa sprbmaa = new sprbmaa();
      spridaa a = new spridaa(sprbmaa);
      a.spr_u2159__u25CD_/* $VF was: spr⅙◍ */(s);
      String s1 = sprnnp.spr_u2156__u201C_/* $VF was: spr⅖“ */(
         "b)d8~03$0;d)cj6<*8dgq;= ;%?;p'.-003$8',%?<-f1:9g::??7&9%2glxn~q%?!0j`t?yjr3h&%2&-r?yju| *<.rqg-+6-3)-f3!=:1;1.*f='3g1.8!=-q,,))!0/qznyng3)7&|vb%d'\u0013)* \u000e),)~03$0;d%cj6<*8dgq;= ;%?;p'.-003$8',%?<-f1:9g1.8!=-\u001a'==3-0<qznxhg3)* |v"
      );
      String s2 = sprcul.spr_u2156__u201C_/* $VF was: spr⅖“ */(
         "'\u000e!\fV\u0002o\u000bK\u0002i\u0002K\u0011%_vYq\u0000;\u000e!\u0015z\u000f&Ax\u0006u\u0017~\u0011\\\u0011t\u0016kA4]'LvYt.z\u0017s3z\u0011z3i]'LvYt.z\u0017s3z\u0011z]'LzR/Yv]'\u0002!\u0006u\u0007K\u0002i\u0002I3iCw\u0002u\u0004&Aa\u000b;N; UA;\u0002w\u0017W\u0002u\u0004&A~\r;N;6HA;\u0007r\u0011o\u001a&A+A4]'LzYk]"
      );
      String s3 = a.spr_u2444__u25A9_/* $VF was: spr⑄▩ */(
         a.spr_u232C__u25A8_/* $VF was: spr⌬▨ */(
            new StringBuilder().insert(0, sprnnp.spr_u2156__u201C_/* $VF was: spr⅖“ */("l")).append(s).append(sprcul.spr_u2156__u201C_/* $VF was: spr⅖“ */("G")).toString()
         )
      );
      String s4 = new StringBuilder().insert(0, s1).append(s3).append(s2).toString();
      if (this.spr_u201C_.spr_u06E9_ instanceof sprenr) {
         sprenr ax;
         sprenr sprenrx = ax = (sprenr)this.spr_u201C_.spr_u06E9_;
         sprenrx.spr_u00A9_ = true;
         if (((com.spire.presentation.ShapeNode)sprenrx).spr_u203C_ != null && ((com.spire.presentation.ShapeNode)ax).spr_u203C_.getFontColor() != null) {
            ((com.spire.presentation.ShapeNode)ax).spr_u203C_.getFontColor().setColor(Color.black);
         }
      }

      PortionEx portionex = new PortionEx();
      paragraphex.spr_u201D_ = true;
      paragraphex.getTextRanges().append(portionex);
      String ax = sprnnp.spr_u2156__u201C_/* $VF was: spr⅖“ */("+;&*-,\u000f,'+8");
      if (paragraphex.getAlignment() == TextAlignmentType.LEFT) {
         ax = "left";
      }

      String axx = new StringBuilder()
         .insert(
            0,
            sprcul.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "_zR/YvCc\u000ew\rhYzR/^9\u000bo\u0017kY4Lh\u0000s\u0006v\u0002hMv\nx\u0011t\u0010t\u0005oMx\fvLt\u0005}\nx\u00064\u0007i\u0002l\nu\u00044Q+R+Lv\u0002r\r9]'\u000e!\fV\u0002o\u000bK\u0002i\u0002;\u001bv\u000fu\u0010!\u000e&As\u0017o\u0013!L4\u0010x\u000b~\u000ez\u00105\fk\u0006u\u001bv\u000f}\fi\u000ez\u0017hMt\u0011|Lt\u0005}\nx\u0006_\fx\u0016v\u0006u\u00174Q+S-Lv\u0002o\u000b9]"
            )
         )
         .append(s3)
         .append(sprnnp.spr_u2156__u201C_/* $VF was: spr⅖“ */("b%d'\u0013)* \u000e),)\u000e:`t3r4+~%d>?$cj"))
         .append(ax)
         .append(sprcul.spr_u2156__u201C_/* $VF was: spr⅖“ */("A4]'LvYt.z\u0017s3z\u0011z3i]'LvYt.z\u0017s3z\u0011z]'LzR/Yv]"))
         .toString();
      portionex.spr_u2020_ = axx;
      return paragraphex;
   }
}
