package com.spire.presentation.charts;

import com.spire.presentation.LineCapStyle;
import com.spire.presentation.LineDashStyleType;
import com.spire.presentation.LineEndLength;
import com.spire.presentation.LineEndType;
import com.spire.presentation.LineEndWidth;
import com.spire.presentation.LineJoinType;
import com.spire.presentation.TextLineStyle;
import com.spire.presentation.TriState;
import com.spire.presentation.drawing.ColorFormat;
import com.spire.presentation.drawing.FillFormatType;
import com.spire.presentation.drawing.GradientFillFormat;
import com.spire.presentation.drawing.LineFillFormat;
import com.spire.presentation.drawing.PatternFillFormat;
import com.spire.presentation.drawing.PenAlignmentType;

public interface IChartGridLine {
   FillFormatType getFillType();

   LineEndWidth getLineBeginWidth();

   void setMiterLimit(float f);

   PenAlignmentType getAlignment();

   PatternFillFormat getPattern();

   double getWidth();

   LineEndType getLineBeginType();

   void setCapStyle(LineCapStyle linecapstyle);

   void setFillType(FillFormatType fillformattype);

   TriState getRotateWithShape();

   LineCapStyle getCapStyle();

   void setWidth(double d0);

   void setLineBeginLength(LineEndLength lineendlength);

   LineJoinType getJoinStyle();

   void setLineEndWidth(LineEndWidth lineendwidth);

   LineDashStyleType getDashStyle();

   void setLineBeginWidth(LineEndWidth lineendwidth);

   TextLineStyle getStyle();

   void setAlignment(PenAlignmentType penalignmenttype);

   void setLineEndType(LineEndType lineendtype);

   void setDashStyle(LineDashStyleType linedashstyletype);

   LineEndLength getLineBeginLength();

   LineEndWidth getLineEndWidth();

   float getMiterLimit();

   LineFillFormat getFillFormat();

   void setLineEndLength(LineEndLength lineendlength);

   LineEndType getLineEndType();

   LineEndLength getLineEndLength();

   void setJoinStyle(LineJoinType linejointype);

   void setStyle(TextLineStyle textlinestyle);

   void setRotateWithShape(TriState tristate);

   GradientFillFormat getGradient();

   void setLineBeginType(LineEndType lineendtype);

   ColorFormat getSolidFillColor();
}
