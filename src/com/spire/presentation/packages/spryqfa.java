package com.spire.presentation.packages;


import com.spire.presentation.packages.sprukaa;
import java.awt.geom.Arc2D;
import java.awt.geom.Ellipse2D;
import java.awt.geom.Line2D;
import java.awt.geom.Point2D;
import java.awt.geom.RoundRectangle2D;
import java.awt.Color;
import java.awt.Composite;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.GraphicsConfiguration;
import java.awt.Image;
import java.awt.Paint;
import java.awt.Rectangle;
import java.awt.RenderingHints;
import java.awt.Shape;
import java.awt.Stroke;
import java.awt.RenderingHints.Key;
import java.awt.font.FontRenderContext;
import java.awt.font.GlyphVector;
import java.awt.font.TextLayout;
import java.awt.geom.AffineTransform;
import java.awt.geom.Area;
import java.awt.geom.GeneralPath;
import java.awt.geom.NoninvertibleTransformException;
import java.awt.geom.Rectangle2D;
import java.awt.geom.Arc2D.Float;
import java.awt.geom.Rectangle2D.Double;
import java.awt.image.BufferedImage;
import java.awt.image.BufferedImageOp;
import java.awt.image.ImageObserver;
import java.awt.image.RenderedImage;
import java.awt.image.renderable.RenderableImage;
import java.security.InvalidParameterException;
import java.text.AttributedCharacterIterator;
import java.util.Map;

public final class spryqfa extends Graphics2D {
   private Shape spr_u2122_;
   public static BufferedImage spr_u2021_ = new BufferedImage(16, 16, 5);
   private Rectangle2D spr_u2022_;
   private Paint spr_u00AE_;
   private Double spr_u00A9_ ;
   private Stroke spr_u2019_;
   public static Graphics2D spr_u00B6_ = spr_u2021_.createGraphics();
   private AffineTransform spr_u201C_;
   private Area spr_u2018_;
   private FontRenderContext spr_u2020_;
   private Composite spr_u2026_;
   private RenderingHints spr_u203C_;
   private Font spr_u201D_;
   private Color spr_u2031_;

   @Override
   public void dispose() {
   }

   @Override
   public void drawPolygon(int[] aint, int[] aint1, int i) {
      GeneralPath generalpath = new GeneralPath();
      if ((i = Math.min(Math.min(aint.length, aint1.length), i)) > 0) {
         generalpath.moveTo(aint[0], aint1[0]);

         int j;
         for (int k = j = 1; k < i; k = j) {
            generalpath.lineTo(aint[j], aint1[j++]);
         }

         generalpath.closePath();
         this.draw(generalpath);
      }
   }

   @Override
   public void shear(double d0, double d1) {
      AffineTransform affinetransform = new AffineTransform(this.spr_u201C_);
      affinetransform.shear(d0, d1);
      this.spr_u2242__u2020__uFEFF__u2014_/* $VF was: spr≂†﻿— */(affinetransform);
   }

   @Override
   public Composite getComposite() {
      return this.spr_u2026_;
   }

   @Override
   public void setColor(Color color) {
      this.setPaint(color);
   }

   @Override
   public void drawImage(BufferedImage bufferedimage, BufferedImageOp bufferedimageop, int i, int j) {
   }

   @Override
   public void transform(AffineTransform affinetransform) {
      AffineTransform affinetransform1 = new AffineTransform(this.spr_u201C_);
      affinetransform1.concatenate(affinetransform);
      this.spr_u2242__u2020__uFEFF__u2014_/* $VF was: spr≂†﻿— */(affinetransform1);
   }

   @Override
   public Shape getClip() {
      if (this.spr_u2122_ != null && this.spr_u201C_ != null) {
         try {
            return this.spr_u201C_.createInverse().createTransformedShape(this.spr_u2122_);
         } catch (NoninvertibleTransformException noninvertibletransformexception) {
            return this.spr_u2122_;
         }
      } else {
         return this.spr_u2122_;
      }
   }

   @Override
   public void fillArc(int i, int j, int k, int l, int i1, int j1) {
      this.fill(new Float(i, j, k, l, i1, j1, 2));
   }

   @Override
   public boolean drawImage(Image image, int i, int j, int k, int l, ImageObserver imageobserver) {
      this.spr_u252F__u2021__uFEFF__u2014_/* $VF was: spr┯‡﻿— */(new Rectangle(i, j, k, l));
      return true;
   }

   @Override
   public GraphicsConfiguration getDeviceConfiguration() {
      return null;
   }

   @Override
   public FontMetrics getFontMetrics(Font font) {
      return spr_u00B6_.getFontMetrics(font);
   }

   @Override
   public void drawString(String s, int i, int j) {
      this.drawString(s, (float)i, (float)j);
   }

   @Override
   public void rotate(double d0) {
      AffineTransform affinetransform = new AffineTransform(this.spr_u201C_);
      affinetransform.rotate(d0);
      this.spr_u2242__u2020__uFEFF__u2014_/* $VF was: spr≂†﻿— */(affinetransform);
   }

   @Override
   public boolean drawImage(Image image, int i, int j, ImageObserver imageobserver) {
      this.spr_u252F__u2021__uFEFF__u2014_/* $VF was: spr┯‡﻿— */(new Rectangle(i, j, image.getWidth(imageobserver), image.getHeight(imageobserver)));
      return true;
   }

   @Override
   public Color getBackground() {
      return this.spr_u2031_;
   }

   @Override
   public void drawOval(int i, int j, int k, int l) {
      this.draw(new java.awt.geom.Ellipse2D.Float(i, j, k, l));
   }

   @Override
   public boolean hit(Rectangle rectangle, Shape shape, boolean i) {
      if (rectangle == null || shape == null) {
         throw new InvalidParameterException(sprukaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("w-e!p-A-p<3)},3;{)c-3+r&4<3*vh}=\u007f$="));
      }

      if (this.spr_u2122_ != null && !this.spr_u2022_.intersects(rectangle)) {
         return false;
      }

      if (i) {
         if (this.spr_u2019_ == null) {
            return false;
         }

         shape = this.spr_u2019_.createStrokedShape(shape);
      }

      if (this.spr_u201C_ != null) {
         shape = this.spr_u201C_.createTransformedShape(shape);
      }

      Area area = new Area(shape);
      if (this.spr_u2122_ != null) {
         area.intersect(this.spr_u2018_);
      }

      return area.intersects(rectangle);
   }

   @Override
   public void drawString(AttributedCharacterIterator attributedcharacteriterator, float f, float f1) {
      Rectangle2D rectangle2d = new TextLayout(attributedcharacteriterator, this.getFontRenderContext()).getBounds();
      this.spr_u252F__u2021__uFEFF__u2014_/* $VF was: spr┯‡﻿— */(new Double(rectangle2d.getX() + f, rectangle2d.getY() + f1, rectangle2d.getWidth(), rectangle2d.getHeight()));
   }

   @Override
   public void drawRenderedImage(RenderedImage renderedimage, AffineTransform affinetransform) {
      Double d0 = new Double(renderedimage.getMinX(), renderedimage.getMinY(), renderedimage.getWidth(), renderedimage.getHeight());
      this.spr_u252F__u2021__uFEFF__u2014_/* $VF was: spr┯‡﻿— */(affinetransform.createTransformedShape(d0));
   }

   @Override
   public void drawRoundRect(int i, int j, int k, int l, int i1, int j1) {
      this.draw(new java.awt.geom.RoundRectangle2D.Float(i, j, k, l, i1, j1));
   }

   @Override
   public FontRenderContext getFontRenderContext() {
      if (this.spr_u2020_ == null) {
         this.spr_u2020_ = new FontRenderContext(this.spr_u201C_, false, false);
      }

      return this.spr_u2020_;
   }

   @Override
   public void drawArc(int i, int j, int k, int l, int i1, int j1) {
      this.draw(new Float(i, j, k, l, i1, j1, 0));
   }

   @Override
   public void drawPolyline(int[] aint, int[] aint1, int i) {
      GeneralPath generalpath = new GeneralPath();
      if ((i = Math.min(Math.min(aint.length, aint1.length), i)) > 0) {
         generalpath.moveTo(aint[0], aint1[0]);

         int j;
         for (int k = j = 1; k < i; k = j) {
            generalpath.lineTo(aint[j], aint1[j++]);
         }

         this.draw(generalpath);
      }
   }

   @Override
   public AffineTransform getTransform() {
      return this.spr_u201C_ == null ? null : (AffineTransform)this.spr_u201C_.clone();
   }

   @Override
   public void setTransform(AffineTransform affinetransform) {
      if (affinetransform == null) {
         this.spr_u2242__u2020__uFEFF__u2014_/* $VF was: spr≂†﻿— */(null);
      } else {
         this.spr_u2242__u2020__uFEFF__u2014_/* $VF was: spr≂†﻿— */(new AffineTransform(affinetransform));
      }
   }

   @Override
   public Rectangle getClipBounds() {
      return this.spr_u2122_ == null
         ? null
         : new Rectangle((int)(this.spr_u2022_.getX() + 0.5), (int)(this.spr_u2022_.getY() + 0.5), (int)(this.spr_u2022_.getWidth() + 0.5), (int)(this.spr_u2022_.getHeight() + 0.5));
   }

   @Override
   public void setRenderingHints(Map map) {
      this.spr_u203C_ = new RenderingHints(map);
   }

   @Override
   public Object getRenderingHint(Key key) {
      return this.spr_u203C_.get(key);
   }

   @Override
   public void setXORMode(Color color) {
   }

   @Override
   public boolean drawImage(Image image, int i, int j, int k, int l, int i1, int j1, int k1, int l1, Color color, ImageObserver imageobserver) {
      return this.drawImage(image, i, j, k, l, imageobserver);
   }

   @Override
   public void setRenderingHint(Key key, Object object) {
      this.spr_u203C_.put(key, object);
   }

   @Override
   public boolean drawImage(Image image, int i, int j, int k, int l, Color color, ImageObserver imageobserver) {
      return this.drawImage(image, i, j, k, l, imageobserver);
   }

   @Override
   public void fillPolygon(int[] aint, int[] aint1, int i) {
      GeneralPath generalpath = new GeneralPath();
      if ((i = Math.min(Math.min(aint.length, aint1.length), i)) > 0) {
         generalpath.moveTo(aint[0], aint1[0]);

         int j;
         for (int k = j = 1; k < i; k = j) {
            generalpath.lineTo(aint[j], aint1[j++]);
         }

         generalpath.closePath();
         this.fill(generalpath);
      }
   }

   @Override
   public void drawLine(int i, int j, int k, int l) {
      this.draw(new java.awt.geom.Line2D.Float(i, j, k, l));
   }

   @Override
   public void scale(double d0, double d1) {
      AffineTransform affinetransform = new AffineTransform(this.spr_u201C_);
      affinetransform.scale(d0, d1);
      this.spr_u2242__u2020__uFEFF__u2014_/* $VF was: spr≂†﻿— */(affinetransform);
   }

   @Override
   public boolean drawImage(Image image, int i, int j, int k, int l, int i1, int j1, int k1, int l1, ImageObserver imageobserver) {
      return this.drawImage(image, i, j, k, l, imageobserver);
   }

   @Override
   public void drawGlyphVector(GlyphVector glyphvector, float f, float f1) {
      Rectangle2D rectangle2d;
      if ((rectangle2d = glyphvector.getVisualBounds()).isEmpty()) {
         rectangle2d = glyphvector.getLogicalBounds();
      }

      this.spr_u252F__u2021__uFEFF__u2014_/* $VF was: spr┯‡﻿— */(new Double(rectangle2d.getX() + f, rectangle2d.getY() + f1, rectangle2d.getWidth(), rectangle2d.getHeight()));
   }

   @Override
   public void addRenderingHints(Map map) {
      this.spr_u203C_.add(new RenderingHints(map));
   }

   @Override
   public void draw(Shape shape) {
      this.spr_u252F__u2021__uFEFF__u2014_/* $VF was: spr┯‡﻿— */(shape);
   }

   

   @Override
   public void fillOval(int i, int j, int k, int l) {
      this.fill(new java.awt.geom.Ellipse2D.Float(i, j, k, l));
   }

   @Override
   public void setBackground(Color color) {
   }

   @Override
   public void copyArea(int i, int j, int k, int l, int i1, int j1) {
   }

   @Override
   public void fillRoundRect(int i, int j, int k, int l, int i1, int j1) {
      this.fill(new java.awt.geom.RoundRectangle2D.Float(i, j, k, l, i1, j1));
   }

   @Override
   public void setComposite(Composite composite) {
      this.spr_u2026_ = composite;
   }

   @Override
   public Font getFont() {
      return this.spr_u201D_;
   }

   @Override
   public void translate(double d0, double d1) {
      AffineTransform affinetransform = new AffineTransform(this.spr_u201C_);
      affinetransform.translate(d0, d1);
      this.spr_u2242__u2020__uFEFF__u2014_/* $VF was: spr≂†﻿— */(affinetransform);
   }

   @Override
   public void translate(int i, int j) {
      this.translate((double)i, (double)j);
   }

   @Override
   public void drawString(String s, float f, float f1) {
      TextLayout textlayout = new TextLayout(s, this.spr_u201D_, this.getFontRenderContext());
      Rectangle2D rectangle2d = this.spr_u201D_.getStringBounds(s, this.getFontRenderContext());
      Rectangle2D rectangle2d1 = textlayout.getBounds();
      this.spr_u252F__u2021__uFEFF__u2014_/* $VF was: spr┯‡﻿— */(
         new Double(rectangle2d1.getX() + f, rectangle2d1.getY() + f1, rectangle2d1.getWidth(), rectangle2d1.getHeight() + textlayout.getLeading())
      );
   }

   @Override
   public void setClip(int i, int j, int k, int l) {
      this.setClip(new Rectangle(i, j, k, l));
   }

   @Override
   public void setPaintMode() {
   }

   @Override
   public Paint getPaint() {
      return this.spr_u00AE_;
   }

   @Override
   public void setPaint(Paint paint) {
      this.spr_u00AE_ = paint;
   }

   @Override
   public void rotate(double d0, double d1, double d2) {
      AffineTransform affinetransform = new AffineTransform(this.spr_u201C_);
      affinetransform.rotate(d0, d1, d2);
      this.spr_u2242__u2020__uFEFF__u2014_/* $VF was: spr≂†﻿— */(affinetransform);
   }

   @Override
   public boolean drawImage(Image image, int i, int j, Color color, ImageObserver imageobserver) {
      return this.drawImage(image, i, j, imageobserver);
   }

   @Override
   public void drawString(AttributedCharacterIterator attributedcharacteriterator, int i, int j) {
      this.drawString(attributedcharacteriterator, (float)i, (float)j);
   }

   @Override
   public void setClip(Shape shape) {
      if (this.spr_u201C_ != null) {
         shape = this.spr_u201C_.createTransformedShape(shape);
      }

      this.spr_uFE3B__u2020__uFEFF__u2014_/* $VF was: spr︻†﻿— */(shape);
   }

   @Override
   public Color getColor() {
      return this.spr_u00AE_ instanceof Color ? (Color)this.spr_u00AE_ : null;
   }

   @Override
   public void clearRect(int i, int j, int k, int l) {
      this.fill(new Rectangle(i, j, k, l));
   }

   @Override
   public void fillRect(int i, int j, int k, int l) {
      this.fill(new Rectangle(i, j, k, l));
   }

   public Rectangle2D spr_u2122__u2013_/* $VF was: spr™– */() {
      return this.spr_u00A9_ != null ? (Rectangle2D)this.spr_u00A9_.clone() : null;
   }

   @Override
   public void fill(Shape shape) {
      this.spr_u252F__u2021__uFEFF__u2014_/* $VF was: spr┯‡﻿— */(shape);
   }

   @Override
   public void clipRect(int i, int j, int k, int l) {
      Rectangle rectangle = new Rectangle(i, j, k, l);
      if (this.spr_u2122_ == null) {
         this.setClip(rectangle);
      } else {
         this.clip(rectangle);
      }
   }

   @Override
   public java.awt.Graphics create() {
      com.spire.presentation.packages.spryqfa recoveredValue1 = new com.spire.presentation.packages.spryqfa((com.spire.presentation.packages.spryqfa)(this));
      return (java.awt.Graphics)(recoveredValue1);
   }

   @Override
   public void drawRenderableImage(RenderableImage renderableimage, AffineTransform affinetransform) {
      Double d0 = new Double(renderableimage.getMinX(), renderableimage.getMinY(), renderableimage.getWidth(), renderableimage.getHeight());
      this.spr_u252F__u2021__uFEFF__u2014_/* $VF was: spr┯‡﻿— */(affinetransform.createTransformedShape(d0));
   }

   @Override
   public void setFont(Font font) {
      this.spr_u201D_ = font;
   }

   @Override
   public boolean drawImage(Image image, AffineTransform affinetransform, ImageObserver imageobserver) {
      Shape shape = new Rectangle(image.getWidth(imageobserver), image.getHeight(imageobserver));
      if (affinetransform != null) {
         shape = affinetransform.createTransformedShape(shape);
      }

      this.spr_u252F__u2021__uFEFF__u2014_/* $VF was: spr┯‡﻿— */(shape);
      return true;
   }

   @Override
   public RenderingHints getRenderingHints() {
      return this.spr_u203C_;
   }

   @Override
   public void setStroke(Stroke stroke) {
      this.spr_u2019_ = stroke;
   }

   @Override
   public void clip(Shape shape) {
      if (this.spr_u201C_ != null) {
         shape = this.spr_u201C_.createTransformedShape(shape);
      }

      if (this.spr_u2122_ != null) {
         Area area = new Area(shape);
         area.intersect(this.spr_u2018_);
         this.spr_uFE3B__u2020__uFEFF__u2014_/* $VF was: spr︻†﻿— */(area);
      } else {
         this.spr_uFE3B__u2020__uFEFF__u2014_/* $VF was: spr︻†﻿— */(shape);
      }
   }

   @Override
   public Stroke getStroke() {
      return this.spr_u2019_;
   }

   private void spr_u252F__u2021__uFEFF__u2014_(Shape arg0) {
      if (this.spr_u201C_ != null) {
         arg0 = this.spr_u201C_.createTransformedShape(arg0);
      }

      if (this.spr_u2022_ != null) {
         this.spr_u2156__u2021__uFEFF__u2014_(this.spr_u2022_.createIntersection(arg0.getBounds2D()));
      } else {
         this.spr_u2156__u2021__uFEFF__u2014_(arg0.getBounds2D());
      }
   }

   private void spr_u2242__u2020__uFEFF__u2014_(AffineTransform arg0) {
      this.spr_u201C_ = arg0;
      this.spr_u2020_ = null;
   }

   private void spr_uFE3B__u2020__uFEFF__u2014_(java.awt.Shape arg0) {
      this.spr_u2122_ = arg0;
      java.awt.Shape recoveredValue0 = this.spr_u2122_;
      if (recoveredValue0 == null) {
         this.spr_u2022_ = null;
         this.spr_u2018_ = null;
         return;
      } else {
         java.awt.Shape recoveredValue1 = this.spr_u2122_;
         java.awt.geom.Rectangle2D recoveredValue2 = ((java.awt.Shape)(recoveredValue1)).getBounds2D();
         this.spr_u2022_ = recoveredValue2;
         java.awt.geom.Area recoveredValue5 = new java.awt.geom.Area((java.awt.Shape)((this.spr_u2122_)));
         this.spr_u2018_ = recoveredValue5;
         return;
      }
   }

   private /* synthetic */ void spr_u2156__u2021__uFEFF__u2014_(Rectangle2D arg0) {
        if (this.spr_u00A9_ == null) {
            spryqfa spryqfa2 = this;
            spryqfa2.spr_u00A9_ = new Rectangle2D.Double(arg0.getX(), arg0.getY(), arg0.getWidth(), arg0.getHeight());
            return;
        }
        this.spr_u00A9_.add(arg0);
    }


   private spryqfa(com.spire.presentation.packages.spryqfa arg0) {
      super();
      this.spr_u00A9_ = null;
      this.spr_u2122_ = null;
      this.spr_u2022_ = null;
      this.spr_u2018_ = null;
      this.spr_u201C_ = null;
      this.spr_u201D_ = null;
      this.spr_u2019_ = null;
      this.spr_u00AE_ = null;
      this.spr_u2026_ = null;
      java.awt.Color recoveredValue0 = java.awt.Color.WHITE;
      this.spr_u2031_ = recoveredValue0;
      this.spr_u2020_ = null;
      java.awt.RenderingHints recoveredValue2 = new java.awt.RenderingHints((java.util.Map)(null));
      this.spr_u203C_ = recoveredValue2;
      java.awt.geom.Rectangle2D.Double recoveredValue3 = ((com.spire.presentation.packages.spryqfa)(arg0)).spr_u00A9_;
      this.spr_u00A9_ = recoveredValue3;
      java.awt.Shape recoveredValue4 = ((com.spire.presentation.packages.spryqfa)(arg0)).spr_u2122_;
      this.spr_u2122_ = recoveredValue4;
      java.awt.geom.Rectangle2D recoveredValue5 = ((com.spire.presentation.packages.spryqfa)(arg0)).spr_u2022_;
      this.spr_u2022_ = recoveredValue5;
      java.awt.geom.Area recoveredValue6 = ((com.spire.presentation.packages.spryqfa)(arg0)).spr_u2018_;
      this.spr_u2018_ = recoveredValue6;
      java.awt.geom.AffineTransform recoveredValue7 = ((com.spire.presentation.packages.spryqfa)(arg0)).spr_u201C_;
      this.spr_u201C_ = recoveredValue7;
      java.awt.Font recoveredValue8 = ((com.spire.presentation.packages.spryqfa)(arg0)).spr_u201D_;
      this.spr_u201D_ = recoveredValue8;
      java.awt.Stroke recoveredValue9 = ((com.spire.presentation.packages.spryqfa)(arg0)).spr_u2019_;
      this.spr_u2019_ = recoveredValue9;
      java.awt.Paint recoveredValue10 = ((com.spire.presentation.packages.spryqfa)(arg0)).spr_u00AE_;
      this.spr_u00AE_ = recoveredValue10;
      java.awt.Composite recoveredValue11 = ((com.spire.presentation.packages.spryqfa)(arg0)).spr_u2026_;
      this.spr_u2026_ = recoveredValue11;
      java.awt.Color recoveredValue12 = ((com.spire.presentation.packages.spryqfa)(arg0)).spr_u2031_;
      this.spr_u2031_ = recoveredValue12;
      java.awt.font.FontRenderContext recoveredValue13 = ((com.spire.presentation.packages.spryqfa)(arg0)).spr_u2020_;
      this.spr_u2020_ = recoveredValue13;
      java.awt.RenderingHints recoveredValue14 = ((com.spire.presentation.packages.spryqfa)(arg0)).spr_u203C_;
      this.spr_u203C_ = recoveredValue14;
      return;
   }

   public spryqfa() {
      super();
      this.spr_u00A9_ = null;
      this.spr_u2122_ = null;
      this.spr_u2022_ = null;
      this.spr_u2018_ = null;
      this.spr_u201C_ = null;
      this.spr_u201D_ = null;
      this.spr_u2019_ = null;
      this.spr_u00AE_ = null;
      this.spr_u2026_ = null;
      java.awt.Color recoveredValue0 = java.awt.Color.WHITE;
      this.spr_u2031_ = recoveredValue0;
      this.spr_u2020_ = null;
      java.awt.RenderingHints recoveredValue2 = new java.awt.RenderingHints((java.util.Map)(null));
      this.spr_u203C_ = recoveredValue2;
      return;
   }
}
