package com.spire.presentation.packages;


import com.spire.presentation.packages.spreufa;
import com.spire.presentation.packages.sprevfa;
import com.spire.presentation.packages.sprfnfa;
import com.spire.presentation.packages.sprilfa;
import com.spire.presentation.packages.sprlega;
import com.spire.presentation.packages.sprlnfa;
import com.spire.presentation.packages.sprlzfa;
import com.spire.presentation.packages.sproxfa;
import com.spire.presentation.packages.sprqlfa;
import com.spire.presentation.packages.sprqpaa;
import com.spire.presentation.packages.sprrofa;
import com.spire.presentation.packages.sprrwa;
import com.spire.presentation.packages.sprtmca;
import com.spire.presentation.packages.sprutfa;
import com.spire.presentation.packages.sprzwfa;
import com.spire.presentation.packages.sprzyfa;
import java.awt.PaintContext;
import java.awt.geom.Arc2D;
import java.awt.geom.Ellipse2D;
import java.awt.geom.Line2D;
import java.awt.geom.Rectangle2D;
import java.awt.geom.RoundRectangle2D;
import java.awt.image.ColorModel;
import java.awt.image.DirectColorModel;
import java.awt.image.Raster;
import java.awt.image.WritableRaster;
import java.awt.Color;
import java.awt.Composite;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.GraphicsConfiguration;
import java.awt.GraphicsEnvironment;
import java.awt.Image;
import java.awt.Paint;
import java.awt.Point;
import java.awt.Rectangle;
import java.awt.RenderingHints;
import java.awt.Shape;
import java.awt.Stroke;
import java.awt.Toolkit;
import java.awt.RenderingHints.Key;
import java.awt.font.FontRenderContext;
import java.awt.font.GlyphVector;
import java.awt.geom.AffineTransform;
import java.awt.geom.Area;
import java.awt.geom.GeneralPath;
import java.awt.geom.Line2D.Double;
import java.awt.geom.RoundRectangle2D.Float;
import java.awt.image.BufferedImage;
import java.awt.image.BufferedImageOp;
import java.awt.image.ImageObserver;
import java.awt.image.RenderedImage;
import java.awt.image.renderable.RenderContext;
import java.awt.image.renderable.RenderableImage;
import java.text.AttributedCharacterIterator;
import java.util.Map;
import java.awt.geom.PathIterator;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.TreeSet;

public abstract class sprxtfa extends Graphics2D {
   private static final int spr_u222E_ = 4;
   private static final int spr_u232C_ = 0;
   private static final int[] spr_u224B_;
   private static final int spr_uFE34_ = 6;
   private int spr_u2042_;
   private Color spr_u2030_;
   public sprutfa spr_uFE3C_;
   private Stroke spr_u2023_;
   private int spr_u2013_;
   private static final int spr_uFEFF__u2014_ = 1;
   private AffineTransform spr_u00AC_ = null;
   private int spr_uFE3B_;
   private static final int spr_u203B_ = 3;
   private static final int spr_u00A7_ = 5;
   private static final int spr_u2046_ = 7;
   private Composite spr_u2122_;
   private sprrwa[] spr_u2021_;
   private int spr_u2022_;
   private Color spr_u00AE_;
   private int spr_u00A9_;
   private Paint spr_u2019_ = null;
   private int spr_u00B6_;
   private int spr_u201C_;
   private RenderingHints spr_u2018_;
   private Font spr_u2020_;
   private Area spr_u2026_;
   private Color spr_u203C_;
   private int spr_u201D_;
   private static final int spr_u2031_ = 2;

   @Override
   public void clearRect(int i, int j, int k, int l) {
      int i1 = this.spr_uFE3C_.spr_u253D__u2021__uFEFF__u2014_/* $VF was: spr┽‡﻿— */(new sprzwfa(this.spr_u203C_));
      this.spr_uFE3C_.spr_u00A9__u2020__uFEFF__u2014_/* $VF was: spr©†﻿— */(new sprqlfa(new Rectangle(i, j, k, l)), i1);
      this.spr_u2506__u201D__uFEFF__u2014_/* $VF was: spr┆”﻿— */(i1);
   }

   @Override
   public void fillRoundRect(int i, int j, int k, int l, int i1, int j1) {
      this.fill(new Float(i, j, k, l, i1, j1));
   }

   @Override
   public Color getBackground() {
      return this.spr_u203C_;
   }

   @Override
   public void setClip(int i, int j, int k, int l) {
      this.spr_u2026_ = new Area(new Rectangle(i, j, k, l));
   }

   @Override
   public void drawRoundRect(int i, int j, int k, int l, int i1, int j1) {
      this.draw(new Float(i, j, k, l, i1, j1));
   }

   @Override
   public boolean hit(Rectangle rectangle, Shape shape, boolean i) {
      return false;
   }

   @Override
   public Paint getPaint() {
      return this.spr_u2019_;
   }

   @Override
   public Graphics create() {
      return null;
   }

   @Override
   public void drawPolygon(int[] aint, int[] aint1, int i) {
      if (i != 0) {
         GeneralPath generalpath = new GeneralPath();
         int k = 1;
         generalpath.moveTo(aint[0], aint1[0]);

         for (int j = 1; k < i; k = j) {
            generalpath.lineTo(aint[j], aint1[j++]);
         }

         generalpath.closePath();
         this.draw(generalpath);
      }
   }

   @Override
   public void fillArc(int i, int j, int k, int l, int i1, int j1) {
      this.fill(new Float(i, j, k, l, i1, j1));
   }

   @Override
   public void setBackground(Color color) {
      this.spr_u203C_ = color;
   }

   @Override
   public RenderingHints getRenderingHints() {
      return this.spr_u2018_;
   }

   @Override
   public boolean drawImage(Image image, int i, int j, ImageObserver imageobserver) {
      return this.drawImage(image, AffineTransform.getTranslateInstance(i, j), imageobserver);
   }

   @Override
   public GraphicsConfiguration getDeviceConfiguration() {
      return GraphicsEnvironment.getLocalGraphicsEnvironment().getDefaultScreenDevice().getDefaultConfiguration();
   }

   @Override
   public void setPaintMode() {
   }

   @Override
   public void clip(Shape shape) {
      sprxtfa sprxtfa;
      if (this.spr_u2026_ == null) {
         sprxtfa = this;
         this.spr_u2026_ = new Area(shape);
      } else {
         sprxtfa = this;
         this.spr_u2026_.intersect(new Area(shape));
      }

      sprxtfa.spr_u21A0__u201D__uFEFF__u2014_/* $VF was: spr↠”﻿— */();
   }

   @Override
   public void setXORMode(Color color) {
      this.spr_u00AE_ = color;
   }

   @Override
   public void setComposite(Composite composite) {
      this.spr_u2122_ = composite;
      sprlnfa sprlnfa;
      this.spr_u2022_ = (sprlnfa = this.spr_u2530__u201D__uFEFF__u2014_/* $VF was: spr┰”﻿— */(composite)) != null
         ? sprlnfa.spr_u25A1__u201C_/* $VF was: spr□“ */()
         : sprlnfa.spr_u2026_.spr_u25A1__u201C_/* $VF was: spr□“ */();
   }

   @Override
   public void translate(int i, int j) {
      if (this.spr_u00AC_ != null) {
         this.spr_u00AC_.translate(i, j);
      } else {
         this.spr_u00AC_ = AffineTransform.getTranslateInstance(i, j);
      }
   }

   @Override
   public void rotate(double d0) {
      if (this.spr_u00AC_ == null) {
         this.spr_u00AC_ = AffineTransform.getRotateInstance(d0);
      } else {
         this.spr_u00AC_.rotate(d0);
      }
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public boolean drawImage(Image image, AffineTransform affinetransform, ImageObserver imageobserver) {
      if (image == null) {
         return true;
      }

      BufferedImage bufferedimage = null;
      BufferedImage bufferedimage1;
      if (image instanceof BufferedImage) {
         bufferedimage1 = bufferedimage = (BufferedImage)image;
      } else if (image instanceof RenderedImage) {
         RenderedImage renderedimage = (RenderedImage)image;
         bufferedimage1 = bufferedimage = new BufferedImage(renderedimage.getColorModel(), renderedimage.copyData(null), false, null);
      } else {
         Graphics graphics = null;
         boolean flag = false /* VF: Semaphore variable */;

         try {
            flag = true;
            (graphics = (bufferedimage = new BufferedImage(image.getWidth(imageobserver), image.getHeight(imageobserver), 6)).getGraphics())
               .drawImage(image, 0, 0, imageobserver);
            flag = false;
         } finally {
            if (flag) {
               if (graphics != null) {
                  graphics.dispose();
               }
            }
         }

         if (graphics != null) {
            bufferedimage1 = bufferedimage;
            graphics.dispose();
         } else {
            bufferedimage1 = bufferedimage;
         }
      }

      if (bufferedimage1 == null) {
         return false;
      }

      this.spr_u232C__u2021__uFEFF__u2014_/* $VF was: spr⌬‡﻿— */(affinetransform);
      Rectangle rectangle = new Rectangle(0, 0, bufferedimage.getWidth(), bufferedimage.getHeight());
      this.spr_uFE3C_.spr_u232C__u2020__uFEFF__u2014_/* $VF was: spr⌬†﻿— */(bufferedimage, rectangle, rectangle);
      return true;
   }

   @Override
   public void drawLine(int i, int j, int k, int l) {
      this.draw(new Double(i, j, k, l));
   }

   @Override
   public void translate(double d0, double d1) {
      if (this.spr_u00AC_ != null) {
         this.spr_u00AC_.translate(d0, d1);
      } else {
         this.spr_u00AC_ = AffineTransform.getTranslateInstance(d0, d1);
      }
   }

   @Override
   public void fillRect(int i, int j, int k, int l) {
      this.fill(new Rectangle(i, j, k, l));
   }

   @Override
   public void copyArea(int i, int j, int k, int l, int i1, int j1) {
   }

   @Override
   public void drawString(String s, float f, float f1) {
      this.drawString(s, Math.round(f), Math.round(f1));
   }

   @Override
   public Rectangle getClipBounds() {
      return this.spr_u2026_ != null ? this.spr_u2026_.getBounds() : null;
   }

   public static long spr_u251F__u201D__uFEFF__u2014_/* $VF was: spr┟”﻿— */(double d0, int i) {
      byte b0 = 1;
      if (d0 < 0.0) {
         b0 = -1;
         d0 = -d0;
      }

      long j = 0L;
      long k;
      long k3 = k = 1L;

      while (k3 <= 4611686018427387903L && d0 * k <= 4.611686E18F) {
         k3 = k <<= 1;
      }

      for (long k2 = j = Math.round(d0 * k); (k2 & 15L) == 0L && (k & 15L) == 0L; k2 = j) {
         j >>= 4;
         k >>= 4;
      }

      for (long l2 = j; (l2 & 1L) == 0L && (k & 1L) == 0L; l2 = j) {
         j >>= 1;
         k >>= 1;
      }

      for (long i3 = j; i3 > i || k > i; i3 = j) {
         double d1 = java.lang.Double.MAX_VALUE;
         int l = 0;
         int i1 = 0;
         int j1 = 0;

         int k1;
         for (int j3 = k1 = spr_u224B_.length - 1; j3 >= 0; j3 = --k1) {
            int l1 = spr_u224B_[k1];
            int i2 = (int)(j % l1);
            int j2 = (int)(k % l1);
            double d2;
            if ((d2 = Math.abs(((double)j - i2) / (k - j2) - d0)) < d1) {
               d1 = d2;
               j1 = l1;
               l = -i2;
               i1 = -j2;
            }

            if ((d2 = Math.abs(((double)j + l1 - i2) / (k - j2) - d0)) < d1) {
               d1 = d2;
               j1 = l1;
               l = l1 - i2;
               i1 = -j2;
            }

            if ((d2 = Math.abs(((double)j - i2) / (k + l1 - j2) - d0)) < d1) {
               d1 = d2;
               j1 = l1;
               l = -i2;
               i1 = l1 - j2;
            }

            if ((d2 = Math.abs(((double)j + l1 - i2) / (k + l1 - j2) - d0)) < d1) {
               d1 = d2;
               j1 = l1;
               l = l1 - i2;
               i1 = l1 - j2;
            }
         }

         j = (j + l) / j1;
         k = (k + i1) / j1;
      }

      return j * b0 << 32 & -4294967296L | (int)k;
   }

   @Override
   public Composite getComposite() {
      return this.spr_u2122_;
   }

   @Override
   public void transform(AffineTransform affinetransform) {
      if (affinetransform != null) {
         if (this.spr_u00AC_ != null) {
            this.spr_u00AC_.concatenate(affinetransform);
         } else {
            this.spr_u00AC_ = (AffineTransform)affinetransform.clone();
         }
      }
   }

   @Override
   public void setColor(Color color) {
      this.spr_u2030_ = color;
   }

   @Override
   public boolean drawImage(Image image, int i, int j, int k, int l, int i1, int j1, int k1, int l1, ImageObserver imageobserver) {
      BufferedImage bufferedimage = null;
      if (image instanceof BufferedImage) {
         bufferedimage = ((BufferedImage)image).getSubimage(Math.min(i1, k1), Math.min(j1, l1), Math.abs(k1 - i1), Math.abs(l1 - j1));
      }

      return bufferedimage != null ? this.drawImage(bufferedimage, Math.min(i, k), Math.min(j, l), Math.abs(k - i), Math.abs(l - j), imageobserver) : false;
   }

   @Override
   public void setFont(Font font) {
      this.spr_u2020_ = font;
   }

   @Override
   public boolean drawImage(Image image, int i, int j, Color color, ImageObserver imageobserver) {
      return this.drawImage(image, AffineTransform.getTranslateInstance(i, j), imageobserver);
   }

   @Override
   public Color getColor() {
      return this.spr_u2030_;
   }

   @Override
   public void drawString(AttributedCharacterIterator attributedcharacteriterator, int i, int j) {
      float f = i;
      StringBuffer stringbuffer = new StringBuffer();
      Font font = this.getFont();
      AttributedCharacterIterator attributedcharacteriterator1 = attributedcharacteriterator;
      int k = attributedcharacteriterator.getIndex();

      while (attributedcharacteriterator1.current() != '\uffff') {
         int l = attributedcharacteriterator.getRunLimit();
         Map map = attributedcharacteriterator.getAttributes();
         stringbuffer.setLength(0);
         attributedcharacteriterator1 = attributedcharacteriterator;
         stringbuffer.ensureCapacity(l - attributedcharacteriterator.getIndex());

         while (attributedcharacteriterator1.getIndex() < l) {
            stringbuffer.append(attributedcharacteriterator.current());
            attributedcharacteriterator1 = attributedcharacteriterator;
            attributedcharacteriterator.next();
         }

         String s = stringbuffer.toString();
         Font font1 = new Font(map);
         attributedcharacteriterator1 = attributedcharacteriterator;
         this.setFont(font1);
         this.drawString(stringbuffer.toString(), Math.round(f), j);
         f += (float)Math.round(this.getFontMetrics().getStringBounds(s, 0, s.length(), this).getWidth());
      }

      this.setFont(font);
   }

   @Override
   public boolean drawImage(Image image, int i, int j, int k, int l, int i1, int j1, int k1, int l1, Color color, ImageObserver imageobserver) {
      return this.drawImage(image, i, j, k, l, i1, j1, k1, l1, imageobserver);
   }

   @Override
   public Stroke getStroke() {
      return this.spr_u2023_;
   }

   @Override
   public void drawRenderableImage(RenderableImage renderableimage, AffineTransform affinetransform) {
      if (renderableimage != null) {
         AffineTransform affinetransform1 = null;
         if (this.spr_u00AC_ == null || this.spr_u00AC_.isIdentity()) {
            affinetransform1 = affinetransform;
         } else if (affinetransform != null && !affinetransform.isIdentity()) {
            affinetransform1 = (AffineTransform)this.spr_u00AC_.clone();
         } else {
            affinetransform1 = this.spr_u00AC_;
         }

         RenderContext rendercontext = new RenderContext(affinetransform1);
         RenderedImage renderedimage = renderableimage.createRendering(rendercontext);
         this.spr_u3180__u201C__uFEFF__u2014_/* $VF was: sprㆀ“﻿— */();
         BufferedImage bufferedimage = null;
         if ((
               renderedimage instanceof BufferedImage
                  ? (bufferedimage = (BufferedImage)renderedimage)
                  : (bufferedimage = new BufferedImage(renderedimage.getColorModel(), renderedimage.copyData(null), false, null))
            )
            != null) {
            Rectangle rectangle = new Rectangle(0, 0, bufferedimage.getWidth(), bufferedimage.getHeight());
            this.spr_uFE3C_.spr_u232C__u2020__uFEFF__u2014_/* $VF was: spr⌬†﻿— */(bufferedimage, rectangle, rectangle);
         }
      }
   }

   @Override
   public void shear(double d0, double d1) {
      if (this.spr_u00AC_ != null) {
         this.spr_u00AC_.shear(d0, d1);
      } else {
         this.spr_u00AC_ = AffineTransform.getShearInstance(d0, d1);
      }
   }

   @Override
   public void draw(Shape shape) {
      AffineTransform[] aaffinetransform1 = new AffineTransform[2];
      boolean flag = true;
      AffineTransform[] aaffinetransform = aaffinetransform1;
      Object object = this.spr_u253E__u201D__uFEFF__u2014_/* $VF was: spr┾”﻿— */(this.spr_u2019_, shape, aaffinetransform);
      if (aaffinetransform[0] != null) {
         shape = aaffinetransform[0].createTransformedShape(shape);
      }

      sprzwfa sprzwfa = null;
      sprxtfa sprxtfaxxxxxxxxxx;
      if (object instanceof sprzwfa) {
         sprzwfa = (sprzwfa)object;
         sprxtfaxxxxxxxxxx = this;
      } else {
         sprzwfa = new sprzwfa(Color.black);
         sprxtfaxxxxxxxxxx = this;
      }

      sprfnfa sprfnfa = sprxtfaxxxxxxxxxx.spr_uFE3C_.spr_u322D__u20DF__u2021__uFEFF__u2014_/* $VF was: spr㈭⃟‡﻿— */(0) ? this.spr_u252A__u201D__uFEFF__u2014_/* $VF was: spr┪”﻿— */(this.spr_u2023_, sprzwfa) : null;
      if (sprfnfa != null) {
         sprzwfa = null;
         int k;
         this.spr_u2514__u201D__uFEFF__u2014_/* $VF was: spr└”﻿— */(k = this.spr_uFE3C_.spr_u253D__u2021__uFEFF__u2014_/* $VF was: spr┽‡﻿— */(sprfnfa));
         sprxtfa sprxtfax;
         switch (spr_u2155__u201D__uFEFF__u2014_/* $VF was: spr⅕”﻿— */(shape)) {
            case 1:
            case 2:
            case 4:
            case 6:
            default:
               sprxtfa sprxtfaxx;
               if (aaffinetransform[1] != null) {
                  this.spr_u21C6__u2020__uFEFF__u2014_/* $VF was: spr⇆†﻿— */(aaffinetransform[1]);
                  sprxtfaxx = this;
               } else {
                  this.spr_u257E__u201D__uFEFF__u2014_/* $VF was: spr╾”﻿— */();
                  sprxtfaxx = this;
               }

               sprxtfaxx.spr_uFE3C_.spr_u2506__u2021__uFEFF__u2014_/* $VF was: spr┆‡﻿— */(this.spr_u2511__u2020__uFEFF__u2014_/* $VF was: spr┑†﻿— */(shape));
            case 0:
               sprxtfax = this;
               break;
            case 3:
            case 5:

               sprxtfa sprxtfaxx__local529_24;
               if (aaffinetransform[1] != null) {
                  this.spr_u21C6__u2020__uFEFF__u2014_/* $VF was: spr⇆†﻿— */(aaffinetransform[1]);
                  sprxtfaxx__local529_24 = this;
               } else {
                  this.spr_u257E__u201D__uFEFF__u2014_/* $VF was: spr╾”﻿— */();
                  sprxtfaxx__local529_24 = this;
               }

               sprxtfaxx__local529_24.spr_uFE3C_.spr_u2516__u2021__uFEFF__u2014_/* $VF was: spr┖‡﻿— */(this.spr_u251C__u201D__uFEFF__u2014_/* $VF was: spr├”﻿— */(shape));
               sprxtfax = this;
               break;
            case 7:
               sprxtfa sprxtfaxx__local542_24;
               if (aaffinetransform[1] != null) {
                  this.spr_u21C6__u2020__uFEFF__u2014_/* $VF was: spr⇆†﻿— */(aaffinetransform[1]);
                  sprxtfaxx__local542_24 = this;
               } else {
                  this.spr_u257E__u201D__uFEFF__u2014_/* $VF was: spr╾”﻿— */();
                  sprxtfaxx__local542_24 = this;
               }

               sprxtfaxx__local542_24.spr_u233B__u201D__uFEFF__u2014_/* $VF was: spr⌻”﻿— */(shape);
               sprxtfax = this;
               this.spr_uFE3C_.spr_u215B__uFEFF__u2014_/* $VF was: spr⅛﻿— */();
         }

         sprxtfax.spr_u21AE__u2021__uFEFF__u2014_/* $VF was: spr↮‡﻿— */(k);
      } else {
         Shape shape1;
         int i = spr_u2155__u201D__uFEFF__u2014_/* $VF was: spr⅕”﻿— */(shape1 = this.spr_u2023_.createStrokedShape(shape));
         int j = this.spr_uFE3C_.spr_u253D__u2021__uFEFF__u2014_/* $VF was: spr┽‡﻿— */(sprzwfa);
         sprxtfa sprxtfax;
         switch (i) {
            case 1:

               sprxtfa sprxtfaxx;
               if (aaffinetransform[1] != null) {
                  this.spr_u21C6__u2020__uFEFF__u2014_/* $VF was: spr⇆†﻿— */(aaffinetransform[1]);
                  sprxtfaxx = this;
               } else {
                  this.spr_u257E__u201D__uFEFF__u2014_/* $VF was: spr╾”﻿— */();
                  sprxtfaxx = this;
               }

               sprxtfaxx.spr_uFE3C_.spr_u2508__u2020__uFEFF__u2014_/* $VF was: spr┈†﻿— */(spr_u2447__u2021__uFEFF__u2014_/* $VF was: spr⑇‡﻿— */(shape1), j);
               sprxtfax = this;
               break;
            case 2:
               sprxtfa sprxtfaxx__local578_24;
               if (aaffinetransform[1] != null) {
                  this.spr_u21C6__u2020__uFEFF__u2014_/* $VF was: spr⇆†﻿— */(aaffinetransform[1]);
                  sprxtfaxx__local578_24 = this;
               } else {
                  this.spr_u257E__u201D__uFEFF__u2014_/* $VF was: spr╾”﻿— */();
                  sprxtfaxx__local578_24 = this;
               }

               sprxtfaxx__local578_24.spr_uFE3C_.spr_u00A9__u2020__uFEFF__u2014_/* $VF was: spr©†﻿— */(spr_u252E__u201D__uFEFF__u2014_/* $VF was: spr┮”﻿— */(shape1), j);
            case 0:
            case 3:
            case 4:
               sprxtfax = this;
               break;
            case 5:
               sprxtfa sprxtfaxx__local594_24;
               if (aaffinetransform[1] != null) {
                  this.spr_u21C6__u2020__uFEFF__u2014_/* $VF was: spr⇆†﻿— */(aaffinetransform[1]);
                  sprxtfaxx__local594_24 = this;
               } else {
                  this.spr_u257E__u201D__uFEFF__u2014_/* $VF was: spr╾”﻿— */();
                  sprxtfaxx__local594_24 = this;
               }

               sprxtfaxx__local594_24.spr_u2579__u201D__uFEFF__u2014_/* $VF was: spr╹”﻿— */(j);
               sprxtfax = this;
               this.spr_u3004__u201D__uFEFF__u2014_/* $VF was: spr〄”﻿— */();
               this.spr_uFE3C_.spr_u215B__u2021__uFEFF__u2014_/* $VF was: spr⅛‡﻿— */(this.spr_u2595__u201D__uFEFF__u2014_/* $VF was: spr▕”﻿— */(shape1));
               this.spr_u224B__u201D__uFEFF__u2014_/* $VF was: spr≋”﻿— */();
               break;
            case 6:
               sprxtfa sprxtfaxx__local610_24;
               if (aaffinetransform[1] != null) {
                  this.spr_u21C6__u2020__uFEFF__u2014_/* $VF was: spr⇆†﻿— */(aaffinetransform[1]);
                  sprxtfaxx__local610_24 = this;
               } else {
                  this.spr_u257E__u201D__uFEFF__u2014_/* $VF was: spr╾”﻿— */();
                  sprxtfaxx__local610_24 = this;
               }

               sprxtfaxx__local610_24.spr_u2579__u201D__uFEFF__u2014_/* $VF was: spr╹”﻿— */(j);
               sprxtfax = this;
               this.spr_u3004__u201D__uFEFF__u2014_/* $VF was: spr〄”﻿— */();
               this.spr_uFE3C_.spr_u253C__u2020__uFEFF__u2014_/* $VF was: spr┼†﻿— */(this.spr_u2327__u2021__uFEFF__u2014_/* $VF was: spr⌧‡﻿— */(shape1));
               this.spr_u224B__u201D__uFEFF__u2014_/* $VF was: spr≋”﻿— */();
               break;
            case 7:
            default:
               sprxtfa sprxtfaxx__local627_24;
               if (aaffinetransform[1] != null) {
                  this.spr_u21C6__u2020__uFEFF__u2014_/* $VF was: spr⇆†﻿— */(aaffinetransform[1]);
                  sprxtfaxx__local627_24 = this;
               } else {
                  this.spr_u257E__u201D__uFEFF__u2014_/* $VF was: spr╾”﻿— */();
                  sprxtfaxx__local627_24 = this;
               }

               sprxtfaxx__local627_24.spr_u2579__u201D__uFEFF__u2014_/* $VF was: spr╹”﻿— */(j);
               sprxtfax = this;
               this.spr_u233B__u201D__uFEFF__u2014_/* $VF was: spr⌻”﻿— */(shape1);
               this.spr_uFE3C_.spr_u2243__u00AC_/* $VF was: spr≃¬ */();
         }

         sprxtfax.spr_u2506__u201D__uFEFF__u2014_/* $VF was: spr┆”﻿— */(j);
      }
   }

   @Override
   public void drawString(AttributedCharacterIterator attributedcharacteriterator, float f, float f1) {
      this.drawString(attributedcharacteriterator, Math.round(f), Math.round(f1));
   }

   @Override
   public void dispose() {
   }

   @Override
   public void setClip(Shape shape) {
      this.spr_u2026_ = shape != null ? new Area(shape) : null;
   }

   @Override
   public AffineTransform getTransform() {
      return this.spr_u00AC_ != null ? (AffineTransform)this.spr_u00AC_.clone() : null;
   }

   @Override
   public void drawImage(BufferedImage bufferedimage, BufferedImageOp bufferedimageop, int i, int j) {
      if (bufferedimage != null) {
         if (bufferedimageop != null) {
            bufferedimage = bufferedimageop.filter(bufferedimage, null);
         }

         this.drawImage(bufferedimage, new AffineTransform(1.0F, 0.0F, 0.0F, 1.0F, i, j), null);
      }
   }

   @Override
   public void drawRenderedImage(RenderedImage renderedimage, AffineTransform affinetransform) {
      if (renderedimage != null) {
         BufferedImage bufferedimage = null;
         BufferedImage bufferedimage1;
         if (renderedimage instanceof BufferedImage) {
            bufferedimage1 = bufferedimage = (BufferedImage)renderedimage;
         } else {
            RenderedImage renderedimage1 = renderedimage;
            bufferedimage1 = bufferedimage = new BufferedImage(renderedimage1.getColorModel(), renderedimage1.copyData(null), false, null);
         }

         if (bufferedimage1 != null) {
            this.spr_u232C__u2021__uFEFF__u2014_/* $VF was: spr⌬‡﻿— */(affinetransform);
            Rectangle rectangle = new Rectangle(0, 0, bufferedimage.getWidth(), bufferedimage.getHeight());
            this.spr_uFE3C_.spr_u232C__u2020__uFEFF__u2014_/* $VF was: spr⌬†﻿— */(bufferedimage, rectangle, rectangle);
         }
      }
   }

   @Override
   public void drawPolyline(int[] aint, int[] aint1, int i) {
      if (i != 0) {
         GeneralPath generalpath = new GeneralPath();
         int k = 1;
         generalpath.moveTo(aint[0], aint1[0]);

         for (int j = 1; k < i; k = j) {
            generalpath.lineTo(aint[j], aint1[j++]);
         }

         this.draw(generalpath);
      }
   }

   @Override
   public Object getRenderingHint(Key key) {
      return this.spr_u2018_.get(key);
   }

   @Override
   public Font getFont() {
      return this.spr_u2020_;
   }

   static {
      int[] aint = new int[25];
      boolean flag = true;
      aint[0] = 2;
      aint[1] = 3;
      aint[2] = 5;
      aint[3] = 7;
      aint[4] = 11;
      aint[5] = 13;
      aint[6] = 17;
      aint[7] = 19;
      aint[8] = 23;
      aint[9] = 29;
      aint[10] = 31;
      aint[11] = 37;
      aint[12] = 41;
      aint[13] = 43;
      aint[14] = 47;
      aint[15] = 53;
      aint[16] = 59;
      aint[17] = 61;
      aint[18] = 67;
      aint[19] = 71;
      aint[20] = 73;
      aint[21] = 79;
      aint[22] = 83;
      aint[23] = 89;
      aint[24] = 97;
      spr_u224B_ = aint;
   }

   @Override
   public void drawGlyphVector(GlyphVector glyphvector, float f, float f1) {
      this.fill(glyphvector.getOutline(f, f1));
   }

   @Override
   public void drawOval(int i, int j, int k, int l) {
      this.draw(new java.awt.geom.Ellipse2D.Double(i, j, k, l));
   }

   @Override
   public void addRenderingHints(Map map) {
      this.spr_u2018_.add(new RenderingHints(map));
   }

   @Override
   public void setTransform(AffineTransform affinetransform) {
      if (affinetransform != null) {
         this.spr_u00AC_ = (AffineTransform)affinetransform.clone();
      } else {
         this.spr_u00AC_ = null;
      }
   }

   @Override
   public void fill(Shape shape) {
      int i = spr_u2155__u201D__uFEFF__u2014_/* $VF was: spr⅕”﻿— */(shape);
      AffineTransform[] aaffinetransform1 = new AffineTransform[2];
      boolean flag = true;
      AffineTransform[] aaffinetransform = aaffinetransform1;
      Object object = this.spr_u253E__u201D__uFEFF__u2014_/* $VF was: spr┾”﻿— */(this.spr_u2019_, shape, aaffinetransform);
      if (aaffinetransform[0] != null) {
         shape = aaffinetransform[0].createTransformedShape(shape);
      }

      int j = this.spr_uFE3C_.spr_u253D__u2021__uFEFF__u2014_/* $VF was: spr┽‡﻿— */(object);
      sprxtfa sprxtfaxxxx;
      switch (i) {
         case 1:

            sprxtfa sprxtfax;
            if (aaffinetransform[1] != null) {
               this.spr_u21C6__u2020__uFEFF__u2014_/* $VF was: spr⇆†﻿— */(aaffinetransform[1]);
               sprxtfax = this;
               this.spr_uFE3C_
                  .spr_u2447__u2020__uFEFF__u2014_/* $VF was: spr⑇†﻿— */((int)Math.round(aaffinetransform[1].getTranslateX()), (int)Math.round(aaffinetransform[1].getTranslateY()));
            } else {
               this.spr_u257E__u201D__uFEFF__u2014_/* $VF was: spr╾”﻿— */();
               sprxtfax = this;
            }

            sprxtfax.spr_uFE3C_.spr_u2508__u2020__uFEFF__u2014_/* $VF was: spr┈†﻿— */(spr_u2447__u2021__uFEFF__u2014_/* $VF was: spr⑇‡﻿— */(shape), j);
            sprxtfaxxxx = this;
            break;
         case 2:
            sprxtfa sprxtfax__local807_21;
            if (aaffinetransform[1] != null) {
               this.spr_u21C6__u2020__uFEFF__u2014_/* $VF was: spr⇆†﻿— */(aaffinetransform[1]);
               sprxtfax__local807_21 = this;
               this.spr_uFE3C_
                  .spr_u2447__u2020__uFEFF__u2014_/* $VF was: spr⑇†﻿— */((int)Math.round(aaffinetransform[1].getTranslateX()), (int)Math.round(aaffinetransform[1].getTranslateY()));
            } else {
               this.spr_u257E__u201D__uFEFF__u2014_/* $VF was: spr╾”﻿— */();
               sprxtfax__local807_21 = this;
            }

            sprxtfax__local807_21.spr_uFE3C_.spr_u00A9__u2020__uFEFF__u2014_/* $VF was: spr©†﻿— */(spr_u252E__u201D__uFEFF__u2014_/* $VF was: spr┮”﻿— */(shape), j);
         case 0:
         case 3:
         case 4:
            sprxtfaxxxx = this;
            break;
         case 5:
            sprxtfa sprxtfax__local825_21;
            if (aaffinetransform[1] != null) {
               this.spr_u21C6__u2020__uFEFF__u2014_/* $VF was: spr⇆†﻿— */(aaffinetransform[1]);
               sprxtfax__local825_21 = this;
               this.spr_uFE3C_
                  .spr_u2447__u2020__uFEFF__u2014_/* $VF was: spr⑇†﻿— */((int)Math.round(aaffinetransform[1].getTranslateX()), (int)Math.round(aaffinetransform[1].getTranslateY()));
            } else {
               this.spr_u257E__u201D__uFEFF__u2014_/* $VF was: spr╾”﻿— */();
               sprxtfax__local825_21 = this;
            }

            sprxtfax__local825_21.spr_u2579__u201D__uFEFF__u2014_/* $VF was: spr╹”﻿— */(j);
            sprxtfaxxxx = this;
            this.spr_u3004__u201D__uFEFF__u2014_/* $VF was: spr〄”﻿— */();
            this.spr_uFE3C_.spr_u215B__u2021__uFEFF__u2014_/* $VF was: spr⅛‡﻿— */(this.spr_u2595__u201D__uFEFF__u2014_/* $VF was: spr▕”﻿— */(shape));
            this.spr_u224B__u201D__uFEFF__u2014_/* $VF was: spr≋”﻿— */();
            break;
         case 6:
            sprxtfa sprxtfax__local843_21;
            if (aaffinetransform[1] != null) {
               this.spr_u21C6__u2020__uFEFF__u2014_/* $VF was: spr⇆†﻿— */(aaffinetransform[1]);
               sprxtfax__local843_21 = this;
               this.spr_uFE3C_
                  .spr_u2447__u2020__uFEFF__u2014_/* $VF was: spr⑇†﻿— */((int)Math.round(aaffinetransform[1].getTranslateX()), (int)Math.round(aaffinetransform[1].getTranslateY()));
            } else {
               this.spr_u257E__u201D__uFEFF__u2014_/* $VF was: spr╾”﻿— */();
               sprxtfax__local843_21 = this;
            }

            sprxtfax__local843_21.spr_u2579__u201D__uFEFF__u2014_/* $VF was: spr╹”﻿— */(j);
            sprxtfaxxxx = this;
            this.spr_u3004__u201D__uFEFF__u2014_/* $VF was: spr〄”﻿— */();
            this.spr_uFE3C_.spr_u253C__u2020__uFEFF__u2014_/* $VF was: spr┼†﻿— */(this.spr_u2327__u2021__uFEFF__u2014_/* $VF was: spr⌧‡﻿— */(shape));
            this.spr_u224B__u201D__uFEFF__u2014_/* $VF was: spr≋”﻿— */();
            break;
         case 7:
         default:
            sprxtfa sprxtfax__local862_21;
            if (aaffinetransform[1] != null) {
               sprxtfax__local862_21 = this;
               this.spr_u21C6__u2020__uFEFF__u2014_/* $VF was: spr⇆†﻿— */(aaffinetransform[1]);
               this.spr_uFE3C_
                  .spr_u2447__u2020__uFEFF__u2014_/* $VF was: spr⑇†﻿— */((int)Math.round(aaffinetransform[1].getTranslateX()), (int)Math.round(aaffinetransform[1].getTranslateY()));
            } else {
               sprxtfax__local862_21 = this;
               this.spr_u257E__u201D__uFEFF__u2014_/* $VF was: spr╾”﻿— */();
            }

            sprxtfax__local862_21.spr_u2579__u201D__uFEFF__u2014_/* $VF was: spr╹”﻿— */(j);
            sprxtfaxxxx = this;
            this.spr_u233B__u201D__uFEFF__u2014_/* $VF was: spr⌻”﻿— */(shape);
            this.spr_uFE3C_.spr_u2243__u00AC_/* $VF was: spr≃¬ */();
      }

      sprxtfaxxxx.spr_u2506__u201D__uFEFF__u2014_/* $VF was: spr┆”﻿— */(j);
   }

   @Override
   public FontMetrics getFontMetrics(Font font) {
      return Toolkit.getDefaultToolkit().getFontMetrics(font);
   }

   @Override
   public void scale(double d0, double d1) {
      if (this.spr_u00AC_ == null) {
         this.spr_u00AC_ = AffineTransform.getScaleInstance(d0, d1);
      } else {
         this.spr_u00AC_.scale(d0, d1);
      }
   }

   @Override
   public Shape getClip() {
      return this.spr_u2026_ != null ? (Shape)this.spr_u2026_.clone() : null;
   }

   @Override
   public boolean drawImage(Image image, int i, int j, int k, int l, ImageObserver imageobserver) {
      AffineTransform affinetransform = AffineTransform.getTranslateInstance(i, j);
      affinetransform.concatenate(AffineTransform.getScaleInstance((double)k / image.getWidth(imageobserver), (double)l / image.getHeight(imageobserver)));
      return this.drawImage(image, affinetransform, imageobserver);
   }

   @Override
   public boolean drawImage(Image image, int i, int j, int k, int l, Color color, ImageObserver imageobserver) {
      AffineTransform affinetransform = AffineTransform.getTranslateInstance(i, j);
      affinetransform.concatenate(AffineTransform.getScaleInstance((double)k / image.getWidth(imageobserver), (double)l / image.getHeight(imageobserver)));
      return this.drawImage(image, affinetransform, imageobserver);
   }

   @Override
   public void clipRect(int i, int j, int k, int l) {
      Area area = new Area(new Rectangle(i, j, k, l));
      if (this.spr_u2026_ != null) {
         this.spr_u2026_.intersect(area);
      } else {
         this.spr_u2026_ = area;
      }
   }

   @Override
   public FontRenderContext getFontRenderContext() {
      Object object = this.spr_u2018_.get(RenderingHints.KEY_TEXT_ANTIALIASING);
      Object object1 = this.spr_u2018_.get(RenderingHints.KEY_FRACTIONALMETRICS);
      return new FontRenderContext(null, RenderingHints.VALUE_ANTIALIAS_ON.equals(object), RenderingHints.VALUE_FRACTIONALMETRICS_ON.equals(object1));
   }

   @Override
   public void drawArc(int i, int j, int k, int l, int i1, int j1) {
      this.draw(new java.awt.geom.Arc2D.Float(i, j, k, l, i1, j1, 0));
   }

   @Override
   public void rotate(double d0, double d1, double d2) {
      if (this.spr_u00AC_ == null) {
         this.spr_u00AC_ = AffineTransform.getRotateInstance(d0, d1, d2);
      } else {
         this.spr_u00AC_.rotate(d0, d1, d2);
      }
   }

   public sprxtfa(sprutfa sprutfa, sprrwa sprrwa) {
      this.spr_u2023_ = null;
      this.spr_u2022_ = -1;
      this.spr_u2018_ = new RenderingHints(null);
      this.spr_u2013_ = -2;
      this.spr_u201C_ = -2;
      this.spr_u00A9_ = -2;
      this.spr_u00B6_ = -2;
      this.spr_uFE3B_ = 0;
      this.spr_u2042_ = 0;
      this.spr_u201D_ = -1;
      this.spr_uFE3C_ = sprutfa;
      if (sprrwa == null) {
         sprrwa[] asprrwa = new sprrwa[1];
         boolean flag = true;
         asprrwa[0] = sprlzfa.spr_u2031_;
         this.spr_u2021_ = asprrwa;
      } else {
         sprrwa[] asprrwa1 = new sprrwa[2];
         boolean flag1 = true;
         asprrwa1[0] = sprrwa;
         asprrwa1[1] = sprlzfa.spr_u2031_;
         this.spr_u2021_ = asprrwa1;
      }
   }

   @Override
   public void drawString(String s, int i, int j) {
      sprlega sprlega;
      if ((sprlega = this.spr_u250D__u201D__uFEFF__u2014_/* $VF was: spr┍”﻿— */(this.spr_u2019_)) == null || sprlega.spr_u00B6_ != 0 || sprlega.spr_u00A9_ >= 2) {
         this.fill(this.spr_u2020_.createGlyphVector(this.getFontRenderContext(), s).getOutline(i, j));
      } else if (sprlega.spr_u00A9_ != 1) {
         this.spr_uFE3C_.spr_u21A0__u2020__uFEFF__u2014_/* $VF was: spr↠†﻿— */(sprlega.spr_u201D_);
         int k = this.spr_uFE3C_.spr_u253D__u2021__uFEFF__u2014_/* $VF was: spr┽‡﻿— */(new sprzyfa(this.spr_u2020_));
         this.spr_u257E__u201D__uFEFF__u2014_/* $VF was: spr╾”﻿— */();
         this.spr_u2022__u201D__uFEFF__u2014_/* $VF was: spr•”﻿— */(k);
         this.spr_uFE3C_.spr_u2509__u2021__uFEFF__u2014_/* $VF was: spr┉‡﻿— */(s, new Point(i, j), this.getFontRenderContext());
         this.spr_u21A1__u2021__uFEFF__u2014_/* $VF was: spr↡‡﻿— */(k);
      }
   }

   @Override
   public void setPaint(Paint paint) {
      this.spr_u2019_ = paint;
   }

   @Override
   public void setRenderingHints(Map map) {
      this.spr_u2018_ = new RenderingHints(map);
   }

   @Override
   public void fillOval(int i, int j, int k, int l) {
      this.fill(new java.awt.geom.Ellipse2D.Float(i, j, k, l));
   }

   @Override
   public void fillPolygon(int[] aint, int[] aint1, int i) {
   }

   @Override
   public void setRenderingHint(Key key, Object object) {
      this.spr_u2018_.put(key, object);
   }

   @Override
   public void setStroke(Stroke stroke) {
      this.spr_u2023_ = stroke;
   }

   private static int spr_u2155__u201D__uFEFF__u2014_(Shape arg0) {
      int var1 = 0;
      PathIterator var2 = arg0.getPathIterator((AffineTransform)null);

      while(!var2.isDone()) {
         int var3;
         switch (var3 = spr_u2154__u201C__uFEFF__u2014_(var2)) {
            case 1:
            case 2:

               if (var1 == 0) {
                  var1 = var3;
               } else if (var1 != 1 && var1 != 2) {
                  if (var1 == 3) {
                     return 7;
                  }

                  var1 = 6;
               } else {
                  var1 = 2;
               }
               break;
            case 3:
               if (var1 == 0) {
                  var1 = var3;
               } else {
                  if (var1 != 3 && var1 != 4) {
                     return 7;
                  }

                  var1 = 4;
               }
            case 4:
            case 6:
            default:
               break;
            case 5:
               if (var1 == 0) {
                  var1 = 5;
               } else {
                  if (var1 != 5 && var1 != 6) {
                     return 7;
                  }

                  var1 = 4;
               }
               break;
            case 7:
               return 7;
         }
      }

      return var1;
   }

   private static Rectangle spr_u2447__u2021__uFEFF__u2014_(Shape arg0) {
      return arg0.getBounds();
   }

   private static sprqlfa spr_u252E__u201D__uFEFF__u2014_(Shape arg0) {
      ArrayList var1 = new ArrayList();
      TreeSet var2 = new TreeSet();
      TreeSet var3 = new TreeSet();

      PathIterator var4;
      for(PathIterator var10000 = var4 = arg0.getPathIterator((AffineTransform)null); !var10000.isDone(); var10000 = var4) {
         float[] var21 = new float[6];
         boolean var10002 = true;
         float[] var5 = var21;
         PathIterator var22;
         switch (var4.currentSegment(var5)) {
            case 0:
            case 1:

               var2.add(new java.lang.Float(var5[0]));
               var3.add(new java.lang.Float(var5[1]));
               var22 = var4;
               break;
            case 2:
            case 3:
               throw new AssertionError(sprtmca.spr_u2156__u201C_("\u000f\u0017\"Q8V/\u0019\"\u0000)\u00048V/\u0003>\u0000)\u0005l\u0002#V\u000b2\u0005V>\u0013+\u001f#\u0018b"));
            case 4:
            default:
               var22 = var4;
         }

         var22.next();
      }

      Iterator var15 = var2.iterator();
      Iterator var17 = var3.iterator();
      if (var15.hasNext() && var17.hasNext()) {
         float var6 = (java.lang.Float)var17.next();
         Iterator var23 = var17;

         while(var23.hasNext()) {
            float var7 = (java.lang.Float)var17.next();
            int var8 = Math.round(var6);
            if (Math.round(var7) - var8 == 0) {
               var23 = var17;
            } else {
               float var9 = (java.lang.Float)(var15 = var2.iterator()).next();
               float var10 = java.lang.Float.NaN;
               float var11 = (var6 + var7) / 2.0F;

               for(Iterator var24 = var15; var24.hasNext(); var24 = var15) {
                  float nextX;
                  label48: {
                     float var12 = (java.lang.Float)var15.next();
                     if (arg0.contains((double)((var9 + var12) / 2.0F), (double)var11)) {
                        if (java.lang.Float.isNaN(var10)) {
                           var10 = var9;
                           nextX = var12;
                           break label48;
                        }
                     } else if (!java.lang.Float.isNaN(var10)) {
                        int var13 = Math.round(var10);
                        int var14 = Math.round(var9) - var13;
                        var1.add(new Rectangle(var13, var8, var14, Math.round(var7) - var8));
                        var10 = java.lang.Float.NaN;
                     }

                     nextX = var12;
                  }

                  var9 = nextX;
               }

               if (!java.lang.Float.isNaN(var10)) {
                  int var19 = Math.round(var10);
                  int var20 = Math.round(var9) - var19;
                  var1.add(new Rectangle(var19, var8, var20, Math.round(var7) - var8));
                  var10 = java.lang.Float.NaN;
               }

               var6 = var7;
               var23 = var17;
            }
         }

         Rectangle[] var10003 = new Rectangle[var1.size()];
         boolean var10005 = true;
         return new sprqlfa((Rectangle[])var1.toArray(var10003));
      } else {
         return new sprqlfa(new Rectangle(0, 0, 0, 0));
      }
   }

   private void spr_u257E__u201D__uFEFF__u2014_() {
      boolean var1 = this.spr_u00AC_ != null && !this.spr_u00AC_.isIdentity();
      if (this.spr_uFE3B_ < 0 || this.spr_uFE3B_ == 0 && var1) {
         this.spr_uFE3C_.spr_u2529__u2020__uFEFF__u2014_(this.spr_u00AC_);
         this.spr_uFE3B_ = var1 ? 1 : 0;
         if (this.spr_u2042_ > 0) {
            this.spr_u2042_ = -1;
         }
      }

      this.spr_u25D1__u201D__uFEFF__u2014_(this.spr_u00AC_);
      if (this.spr_u2022_ != this.spr_u00B6_ && this.spr_u2022_ >= 0) {
         this.spr_uFE3C_.spr_u2532__u2021__uFEFF__u2014_(this.spr_u2022_);
      }

   }

   private void spr_u21C6__u2020__uFEFF__u2014_(AffineTransform arg0) {
      this.spr_uFE3C_.spr_u2529__u2020__uFEFF__u2014_(arg0);
      this.spr_uFE3B_ = arg0 != null && !arg0.isIdentity() ? -1 : 0;
      this.spr_u21A0__u201D__uFEFF__u2014_();
      this.spr_u25D1__u201D__uFEFF__u2014_(arg0);
      if (this.spr_u2022_ != this.spr_u00B6_ && this.spr_u2022_ >= 0) {
         this.spr_uFE3C_.spr_u2532__u2021__uFEFF__u2014_(this.spr_u2022_);
      }

   }

   private void spr_u3004__u201D__uFEFF__u2014_() {
      if (this.spr_u2013_ != -1) {
         this.spr_u2013_ = -1;
         this.spr_uFE3C_.spr_u2545__u2515_(this.spr_uFE3C_.spr_u253D__u2021__uFEFF__u2014_(sprfnfa.spr_u201D_));
      }
   }

   private void spr_u224B__u201D__uFEFF__u2014_() {
      this.spr_uFE3C_.spr_u2449__u2020__uFEFF__u2014_(this.spr_uFE3C_.spr_u253D__u2021__uFEFF__u2014_(sprfnfa.spr_u201D_));
   }

   private void spr_u232C__u2021__uFEFF__u2014_(AffineTransform arg0) {
      sprxtfa var10000;
      if (this.spr_u00AC_ != null && !this.spr_u00AC_.isIdentity()) {
         if (arg0 != null && !arg0.isIdentity()) {
            AffineTransform var2;
            AffineTransform var3 = var2 = (AffineTransform)this.spr_u00AC_.clone();
            var3.concatenate(arg0);
            this.spr_uFE3C_.spr_u2529__u2020__uFEFF__u2014_(var2);
            this.spr_uFE3B_ = var3 != null && !var2.isIdentity() ? -1 : 0;
            var10000 = this;
            this.spr_u21A0__u201D__uFEFF__u2014_();
            this.spr_u25D1__u201D__uFEFF__u2014_(var2);
         } else {
            this.spr_uFE3C_.spr_u2529__u2020__uFEFF__u2014_(this.spr_u00AC_);
            this.spr_uFE3B_ = this.spr_u00AC_ != null && !this.spr_u00AC_.isIdentity() ? 1 : 0;
            var10000 = this;
            this.spr_u21A0__u201D__uFEFF__u2014_();
            this.spr_u25D1__u201D__uFEFF__u2014_(this.spr_u00AC_);
         }
      } else {
         this.spr_uFE3C_.spr_u2529__u2020__uFEFF__u2014_(arg0);
         this.spr_uFE3B_ = arg0 != null && !arg0.isIdentity() ? -1 : 0;
         var10000 = this;
         this.spr_u21A0__u201D__uFEFF__u2014_();
         this.spr_u25D1__u201D__uFEFF__u2014_(arg0);
      }

      if (var10000.spr_u2022_ != this.spr_u00B6_ && this.spr_u2022_ >= 0) {
         this.spr_uFE3C_.spr_u2532__u2021__uFEFF__u2014_(this.spr_u2022_);
      }

   }

   private Object spr_u253E__u201D__uFEFF__u2014_(Paint arg0, Shape arg1, AffineTransform[] arg2) {
      sprlega var4;
      if ((var4 = this.spr_u250D__u201D__uFEFF__u2014_(arg0)) != null && var4.spr_u00B6_ != 1 && var4.spr_u00B6_ == 0) {
         if (var4.spr_u00A9_ != 5) {
            sprzwfa var11 = new sprzwfa();
            var11.spr_u00AE_ = var4.spr_u201D_;
            var11.spr_u201D_ = var4.spr_u00A9_;
            var11.spr_u2013_ = var4.spr_u201C_ != null ? var4.spr_u201C_.spr_u25A1__u201C_() : 0;
            return var11;
         }

         try {
            int[] var10000 = new int[1];
            boolean var10002 = true;
            int[] var5 = var10000;
            Rectangle var6 = new Rectangle(0, 0, var4.spr_u2026_.getWidth(), var4.spr_u2026_.getHeight());
            if (var4.spr_u2018_.width == var6.width && var4.spr_u2018_.height == var6.height && this.spr_uFE3C_.spr_u322D__u20DF__u2021__uFEFF__u2014_(1)) {
               if (arg2 != null) {
                  arg2[1] = sprevfa.spr_u00A7__u2020__uFEFF__u2014_(var6, var4.spr_u2018_);
                  if (this.spr_u00AC_ != null) {
                     arg2[1].preConcatenate(this.spr_u00AC_);
                  }

                  arg2[0] = sprevfa.spr_u00A7__u2020__uFEFF__u2014_(var4.spr_u2018_, var6);
               }

               boolean var10006 = false;
               return new spreufa((short)6, (short)0, new sproxfa(var4.spr_u2026_, false, var5));
            }
         } catch (sprrofa var9) {
         }
      }

      try {
         Rectangle[] var13 = new Rectangle[1];
         boolean var14 = true;
         Rectangle[] var10 = var13;
         spreufa var12 = this.spr_u2583__u201D__uFEFF__u2014_(arg0, this.spr_u00AC_, arg1, var10);
         if (arg2 != null) {
            Rectangle var7 = new Rectangle(0, 0, var12.spr_u203C_.spr_u2021_.getWidth(), var12.spr_u203C_.spr_u2021_.getHeight());
            arg2[1] = sprevfa.spr_u00A7__u2020__uFEFF__u2014_(var7, var10[0]);
            arg2[0] = sprevfa.spr_u00A7__u2020__uFEFF__u2014_(var10[0], var7);
            if (this.spr_u00AC_ != null) {
               arg2[0].concatenate(this.spr_u00AC_);
            }
         }

         return var12;
      } catch (sprrofa var8) {
         return new sprzwfa(Color.gray);
      }
   }

   private Point[] spr_u2595__u201D__uFEFF__u2014_(Shape arg0) {
      ArrayList var2 = new ArrayList();
      float[] var10000 = new float[6];
      boolean var10002 = true;
      float[] var3 = var10000;

      PathIterator var4;
      for(PathIterator var5 = var4 = arg0.getPathIterator((AffineTransform)null); !var5.isDone(); var5 = var4) {
         PathIterator var6;
         switch (var4.currentSegment(var3)) {
            case 0:
            case 1:

               var2.add(new Point(Math.round(var3[0]), Math.round(var3[1])));
               var6 = var4;
               break;
            case 2:
            case 3:
            default:
               throw new AssertionError(sprqpaa.spr_u2156__u201C_("\n~'e0k~x1,=c0z;~*,7b?|,c.~7m*i~\u007f6m.i~x1,?,.c2u9c0"));
            case 4:
               var6 = var4;
         }

         var6.next();
      }

      Point[] var10001 = new Point[var2.size()];
      boolean var10003 = true;
      return (Point[])var2.toArray(var10001);
   }

   private Point[][] spr_u2327__u2021__uFEFF__u2014_(Shape arg0) {
      ArrayList var2 = new ArrayList();
      ArrayList var3 = new ArrayList();
      float[] var10000 = new float[6];
      boolean var10002 = true;
      float[] var4 = var10000;

      PathIterator var5;
      for(PathIterator var6 = var5 = arg0.getPathIterator((AffineTransform)null); !var6.isDone(); var6 = var5) {
         PathIterator var7;
         switch (var5.currentSegment(var4)) {
            case 0:
            case 1:

               var3.add(new Point(Math.round(var4[0]), Math.round(var4[1])));
               var7 = var5;
               break;
            case 2:
            case 3:
            default:
               throw new AssertionError(sprtmca.spr_u2156__u201C_("\u0018\u00045\u001f\"\u0011l\u0002#V/\u0019\"\u0000)\u00048V%\u0018-\u0006>\u0019<\u0004%\u00178\u0013l\u0005$\u0017<\u0013l\u0002#V-V<\u0019 \u000f+\u0019\""));
            case 4:
               Point[] var8 = new Point[var3.size()];
               boolean var10004 = true;
               var2.add((Point[])var3.toArray(var8));
               var3.clear();
               var7 = var5;
         }

         var7.next();
      }

      Point[][] var10001 = new Point[var2.size()][];
      boolean var10003 = true;
      return (Point[][])var2.toArray(var10001);
   }

   private void spr_u233B__u201D__uFEFF__u2014_(Shape arg0) {
      int var2 = arg0.getPathIterator((AffineTransform)null).getWindingRule() == 1 ? 2 : 1;
      if (var2 != this.spr_u201D_) {
         this.spr_uFE3C_.spr_u222D__u2013_(var2);
         this.spr_u201D_ = var2;
      }

      this.spr_uFE3C_.spr_u252E__u2021__uFEFF__u2014_(arg0);
   }

   private void spr_u25D1__u201D__uFEFF__u2014_(AffineTransform arg0) {
      boolean var2 = arg0 != null && !arg0.isIdentity();
      if (this.spr_u2042_ < 0 || this.spr_u2042_ == 0 && this.spr_u2026_ != null) {
         if (this.spr_u2026_ == null) {
            this.spr_uFE3C_.spr_uFE3B__u00B6_();
            this.spr_u2042_ = 0;
            return;
         }

         Object var3 = var2 ? arg0.createTransformedShape(this.spr_u2026_) : this.spr_u2026_;
         int var4;
         if ((var4 = spr_u2155__u201D__uFEFF__u2014_((Shape)var3)) == 1 || var4 == 2) {
            this.spr_uFE3C_.spr_u258D__u2021__uFEFF__u2014_(spr_u252E__u201D__uFEFF__u2014_((Shape)var3));
            return;
         }

         this.spr_u233B__u201D__uFEFF__u2014_(this.spr_u2026_);
         this.spr_uFE3C_.spr_u257E__u2021__uFEFF__u2014_();
      }

   }

   private void spr_u21A0__u201D__uFEFF__u2014_() {
      if (this.spr_u2042_ > 0) {
         this.spr_u2042_ = -1;
      }

   }

   private sprlega spr_u250D__u201D__uFEFF__u2014_(Paint arg0) {
      sprlega var2 = null;

      int var3;
      for(int var10000 = var3 = 0; var10000 < this.spr_u2021_.length; var10000 = var3) {
         if ((var2 = this.spr_u2021_[var3].spr_u252D__u2019_(arg0)) != null) {
            return var2;
         }

         ++var3;
      }

      return var2;
   }

   private /* synthetic */ void spr_u2579__u201D__uFEFF__u2014_(int arg0) {
        if (this.spr_u201C_ != arg0) {
            this.spr_u201C_ = arg0;
            this.spr_uFE3C_.spr_u2545__u2515_(arg0);
        }
    }

   private /* synthetic */ void spr_u2506__u201D__uFEFF__u2014_(int arg0) {
        this.spr_uFE3C_.spr_u2449__u2020__uFEFF__u2014_(arg0);
    }

    private static int spr_u2154__u201C__uFEFF__u2014_(PathIterator arg0) {
        int n;
        boolean bl;
        boolean bl2;
        boolean bl3;
        int n2;
        block18: {
            float[] fArray = new float[6];
            n2 = 0;
            int n3 = 0;
            float f = 0.0f;
            float f2 = 0.0f;
            float f3 = 0.0f;
            float f4 = 0.0f;
            bl3 = false;
            bl2 = false;
            bl = false;
            PathIterator pathIterator = arg0;
            while (!pathIterator.isDone()) {
                PathIterator pathIterator2;
                ++n2;
                n3 = arg0.currentSegment(fArray);
                switch (n3) {
                    case 0: {
                        if (n2 > 1) {
                            n = n3;
                            break block18;
                        } else {
                            f = f3 = fArray[0];
                            f2 = f4 = fArray[1];
                            pathIterator2 = arg0;
                            break;
                        }
                    }
                    case 4: {
                        fArray[0] = f;
                        fArray[1] = f2;
                    }
                    case 1: {
                        float[] fArray2;
                        if (f3 != fArray[0] && f4 != fArray[1]) {
                            bl2 = true;
                            fArray2 = fArray;
                        } else {
                            if (f3 == fArray[0] && f4 == fArray[1]) {
                                --n2;
                            }
                            fArray2 = fArray;
                        }
                        f3 = fArray2[0];
                        pathIterator2 = arg0;
                        f4 = fArray[1];
                        break;
                    }
                    case 2: {
                        bl3 = true;
                        pathIterator2 = arg0;
                        f3 = fArray[2];
                        f4 = fArray[3];
                        break;
                    }
                    case 3: {
                        bl3 = true;
                        f3 = fArray[4];
                        f4 = fArray[5];
                    }
                    default: {
                        pathIterator2 = arg0;
                    }
                }
                pathIterator2.next();
                pathIterator = arg0;
            }
            n = n3;
        }
        boolean bl4 = bl = n == 4;
        if (bl3) {
            return 7;
        }
        if (bl2) {
            if (bl) {
                return 5;
            }
            return 3;
        }
        if (!bl) {
            return 3;
        }
        if (n2 < 6) {
            return 1;
        }
        return 2;
    }

private  sprlnfa spr_u2530__u201D__uFEFF__u2014_(Composite arg0) {
        int n;
        sprlnfa sprlnfa2 = null;
        int n2 = n = 0;
        while (n2 < this.spr_u2021_.length) {
            sprlnfa2 = this.spr_u2021_[n].spr_u258D__u2018_(arg0);
            if (sprlnfa2 != null) {
                return sprlnfa2;
            }
            n2 = ++n;
        }
        return sprlnfa2;
    }

private  void spr_u3180__u201C__uFEFF__u2014_() {
        if (this.spr_uFE3B_ != 0) {
            sprxtfa sprxtfa2 = this;
            this.spr_uFE3C_.spr_u2529__u2020__uFEFF__u2014_(null);
            sprxtfa2.spr_uFE3B_ = 0;
            sprxtfa2.spr_u21A0__u201D__uFEFF__u2014_();
            sprxtfa2.spr_u25D1__u201D__uFEFF__u2014_(null);
        }
        sprxtfa sprxtfa3 = this;
        if (sprxtfa3.spr_u2022_ != sprxtfa3.spr_u00B6_ && this.spr_u2022_ >= 0) {
            sprxtfa sprxtfa4 = this;
            sprxtfa4.spr_uFE3C_.spr_u2532__u2021__uFEFF__u2014_(sprxtfa4.spr_u2022_);
        }
    }

private  sprfnfa spr_u252A__u201D__uFEFF__u2014_(Stroke arg0, sprzwfa arg1) {
        sprilfa sprilfa2 = this.spr_u257A__u2021__uFEFF__u2014_(arg0);
        if (sprilfa2 != null) {
            sprfnfa sprfnfa2 = new sprfnfa();
            sprilfa sprilfa3 = sprilfa2;
            sprfnfa2.spr_u2020_ = arg1;
            sprfnfa2.spr_u2026_ = sprilfa3.spr_u2031_ | 0x10000;
            sprfnfa2.spr_u2031_ = sprilfa3.spr_u201D_;
            sprfnfa2.spr_u203C_ = sprilfa2.spr_u203C_;
            return sprfnfa2;
        }
        return null;
    }

private  void spr_u2514__u201D__uFEFF__u2014_(int arg0) {
        if (this.spr_u2013_ == arg0) {
            return;
        }
        this.spr_u2013_ = arg0;
        this.spr_uFE3C_.spr_u2545__u2515_(arg0);
    }

private  Point[][] spr_u2511__u2020__uFEFF__u2014_(Shape arg0) {
        PathIterator pathIterator;
        ArrayList<Point[]> arrayList = new ArrayList<Point[]>();
        ArrayList<Object> arrayList2 = new ArrayList<Object>();
        float[] fArray = new float[6];
        PathIterator pathIterator2 = pathIterator = arg0.getPathIterator(null);
        while (!pathIterator2.isDone()) {
            PathIterator pathIterator3;
            switch (pathIterator.currentSegment(fArray)) {
                case 0: {
                    if (arrayList2.size() != 0) {
                        ArrayList<Object> arrayList3 = arrayList2;
                        arrayList.add(arrayList3.toArray(new Point[arrayList3.size()]));
                        arrayList2.clear();
                    }
                }
                case 1: {
                    arrayList2.add(new Point(Math.round(fArray[0]), Math.round(fArray[1])));
                    pathIterator3 = pathIterator;
                    break;
                }
                case 4: {
                    ArrayList<Object> arrayList4 = arrayList2;
                    arrayList4.add(((Point)arrayList4.get(0)).clone());
                    pathIterator3 = pathIterator;
                    break;
                }
                default: {
                    throw new AssertionError((Object)sprqpaa.spr_u2156__u201C_((String)"X,u7b9,*c~o1b(i,x~e0m.~1|,e?x;,-d?|;,*c~m~|1`'|1`'`7b;"));
                }
            }
            pathIterator3.next();
            pathIterator2 = pathIterator;
        }
        if (arrayList2.size() != 0) {
            ArrayList<Object> arrayList5 = arrayList2;
            arrayList.add(arrayList5.toArray(new Point[arrayList5.size()]));
        }
        ArrayList<Point[]> arrayList6 = arrayList;
        return (Point[][])arrayList6.toArray(new Point[arrayList6.size()][]);
    }

private  Point[] spr_u251C__u201D__uFEFF__u2014_(Shape arg0) {
        PathIterator pathIterator;
        ArrayList<Object> arrayList = new ArrayList<Object>();
        float[] fArray = new float[6];
        float f = 0.0f;
        float f2 = 0.0f;
        PathIterator pathIterator2 = pathIterator = arg0.getPathIterator(null);
        while (true) {
            PathIterator pathIterator3;
            if (pathIterator2.isDone()) {
                ArrayList<Object> arrayList2 = arrayList;
                return arrayList2.toArray(new Point[arrayList2.size()]);
            }
            switch (pathIterator.currentSegment(fArray)) {
                case 0: 
                case 1: {
                    arrayList.add(new Point(Math.round(fArray[0]), Math.round(fArray[1])));
                    pathIterator3 = pathIterator;
                    break;
                }
                case 4: {
                    ArrayList<Object> arrayList3 = arrayList;
                    arrayList3.add(((Point)arrayList3.get(0)).clone());
                    pathIterator3 = pathIterator;
                    break;
                }
                default: {
                    throw new AssertionError((Object)sprqpaa.spr_u2156__u201C_((String)"X,u7b9,*c~o1b(i,x~e0m.~1|,e?x;,-d?|;,*c~m~|1`'`7b;"));
                }
            }
            pathIterator3.next();
            pathIterator2 = pathIterator;
        }
    }

private  void spr_u21AE__u2021__uFEFF__u2014_(int arg0) {
        this.spr_uFE3C_.spr_u2449__u2020__uFEFF__u2014_(arg0);
    }

private  void spr_u2022__u201D__uFEFF__u2014_(int arg0) {
        if (this.spr_u00A9_ != arg0) {
            this.spr_uFE3C_.spr_u2545__u2515_(arg0);
            this.spr_u00A9_ = arg0;
        }
    }

private  void spr_u21A1__u2021__uFEFF__u2014_(int arg0) {
        this.spr_uFE3C_.spr_u2449__u2020__uFEFF__u2014_(arg0);
    }

private  spreufa spr_u2583__u201D__uFEFF__u2014_(Paint arg0, AffineTransform arg1, Shape arg2, Rectangle[] arg3) throws sprrofa {
        Shape shape = arg1 != null ? arg1.createTransformedShape(arg2) : arg2;
        PaintContext paintContext = null;
        try {
            sprxtfa sprxtfa2;
            AffineTransform affineTransform;
            Rectangle rectangle = shape.getBounds();
            if (!this.spr_uFE3C_.spr_u322D__u20DF__u2021__uFEFF__u2014_(1)) {
                Rectangle rectangle2 = rectangle;
                Rectangle rectangle3 = rectangle;
                Rectangle rectangle4 = rectangle;
                int n = Math.round((float)(rectangle2.x % rectangle3.width) / (float)(rectangle4.x / rectangle4.width + 1));
                Rectangle rectangle5 = rectangle;
                int n2 = Math.round((float)(rectangle2.y % rectangle.height) / (float)(rectangle5.y / rectangle5.height + 1));
                rectangle3.x -= n;
                rectangle2.y -= n2;
                rectangle2.width += n;
                rectangle2.height += n2;
            }
            arg3[0] = rectangle;
            ColorModel colorModel = DirectColorModel.getRGBdefault();
            Rectangle2D rectangle2D = arg2.getBounds2D();
            if (arg1 == null) {
                affineTransform = new AffineTransform();
                sprxtfa2 = this;
            } else {
                affineTransform = arg1;
                sprxtfa2 = this;
            }
            paintContext = arg0.createContext(colorModel, rectangle, rectangle2D, affineTransform, sprxtfa2.spr_u2018_);
            ColorModel colorModel2 = paintContext.getColorModel();
            Rectangle rectangle6 = rectangle;
            Rectangle rectangle7 = rectangle;
            Raster raster = paintContext.getRaster(rectangle6.x, rectangle6.y, rectangle7.width, rectangle7.height);
            WritableRaster writableRaster = raster.createCompatibleWritableRaster();
            writableRaster.setDataElements(0, 0, raster);
            BufferedImage bufferedImage = new BufferedImage(colorModel2, writableRaster, false, null);
            int[] nArray = new int[1];
            spreufa spreufa2 = new spreufa((short)6, (short)0, new sproxfa(bufferedImage, false, nArray));
            return spreufa2;
        }
        finally {
            if (paintContext != null) {
                paintContext.dispose();
            }
        }
    }

private  sprilfa spr_u257A__u2021__uFEFF__u2014_(Stroke arg0) {
        int n;
        sprilfa sprilfa2 = null;
        int n2 = n = 0;
        while (n2 < this.spr_u2021_.length) {
            sprilfa2 = this.spr_u2021_[n].spr_u251F__u2019_(arg0);
            if (sprilfa2 != null) {
                return sprilfa2;
            }
            n2 = ++n;
        }
        return sprilfa2;
    }
}
