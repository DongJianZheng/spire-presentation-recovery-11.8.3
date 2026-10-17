package com.spire.presentation.packages;

import java.awt.Composite;
import java.awt.image.BufferedImage;
import java.util.HashMap;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.RenderingHints;
import java.awt.RenderingHints.Key;
import java.awt.geom.AffineTransform;
import java.awt.geom.Rectangle2D.Float;
import java.awt.image.RenderedImage;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Vector;

public abstract class sprgsfa extends sprmsea implements Cloneable {
   public RenderingHints spr_u00A9_ = null;
   public static final boolean spr_u2019_ = false;
   public int spr_u00B6_;
   public Color spr_u201C_;
   public sprtwfa[] spr_u2018_;
   public int spr_u2020_;
   public Float spr_u2026_;
   public sprhpfa[] spr_u203C_ = null;
   public static Key spr_u201D_ = new sprnufa(3, "");
   private static final int spr_u2031_ = 64;

   public abstract sprwqfa[] spr_u2122__u2018_/* $VF was: spr™‘ */();

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static sprgsfa spr_u2505__u2020__uFEFF__u2014_/* $VF was: spr┅†﻿— */(String s) throws sprrofa, FileNotFoundException {
      FileInputStream fileinputstream = null;

      sprgsfa sprgsfa;
      try {
         sprgsfa = spr_u252D__u2021__uFEFF__u2014_/* $VF was: spr┭‡﻿— */(fileinputstream = new FileInputStream(s));
      } catch (Throwable throwable) {
         if (fileinputstream != null) {
            try {
               fileinputstream.close();
            } catch (IOException ioexception) {
               throw throwable;
            }

            throw throwable;
         }

         throw throwable;
      }

      if (fileinputstream != null) {
         try {
            fileinputstream.close();
            return sprgsfa;
         } catch (IOException ioexception1) {
         }
      }

      return sprgsfa;
   }

   public RenderingHints spr_u254B__u2021__uFEFF__u2014_/* $VF was: spr╋‡﻿— */() {
      return this.spr_u00A9_;
   }

   public void spr_u25A2__u2021__uFEFF__u2014_/* $VF was: spr▢‡﻿— */(spreen spreen) {
      throw new UnsupportedOperationException(sprjyy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001d? $i:,#!8-w $i9&#i69'%>*6+;,w/8;w=? $i>$'%2$2'#(# 8'y"));
   }

   public sprtwfa[] spr_u2503__u2021__uFEFF__u2014_/* $VF was: spr┃‡﻿— */() {
      synchronized (this) {
         if (this.spr_u2018_ == null) {
            this.spr_u251C__u2021__uFEFF__u2014_/* $VF was: spr├‡﻿— */();
         }
      }

      return (sprtwfa[])this.spr_u2018_.clone();
   }

   public int spr_u250F__u2021__uFEFF__u2014_/* $VF was: spr┏‡﻿— */() {
      return this.spr_u00B6_;
   }

   @Override
   public void spr_u2546__u2122__uFEFF__u2014_/* $VF was: spr╆™﻿— */() {
      throw new UnsupportedOperationException(
         sprzcaa.spr_u2156__u201C_/* $VF was: spr⅖“ */(
            "A\n|\u00115\u000fp\u0016}\rqB|\u00115\fz\u00165\u0003e\u0012y\u000bv\u0003w\u000epBs\rgBa\n|\u00115\u000bx\u0012y\u0007x\u0007{\u0016t\u0016|\r{L"
         )
      );
   }

   @Override
   public void spr_u25A4__u00AE__uFEFF__u2014_/* $VF was: spr▤®﻿— */(int i) {
   }

   @Override
   public void spr_u2339__u2122__uFEFF__u2014_/* $VF was: spr⌹™﻿— */(sprvna sprvna, boolean i) {
      this.spr_u00A7__u00AE__uFEFF__u2014_/* $VF was: spr§®﻿— */(sprvna);
   }

   public abstract void spr_u222C__u2020__uFEFF__u2014_/* $VF was: spr∬†﻿— */(int i, sprdoa sprdoa, Graphics2D graphics2d);

   public sprhpfa[] spr_u2512__u2020__uFEFF__u2014_/* $VF was: spr┒†﻿— */() throws sprrofa {
      this.spr_u2517__u2021__uFEFF__u2014_/* $VF was: spr┗‡﻿— */();
      return (sprhpfa[])this.spr_u203C_.clone();
   }

   public int spr_u253D__u2020__uFEFF__u2014_/* $VF was: spr┽†﻿— */() {
      return this.spr_u2020_;
   }

   @Override
   public int spr_u222B__u00AC_/* $VF was: spr∫¬ */() {
      return (int)this.spr_u2026_.width;
   }

   public Object spr_u322C__u20DD__u2539_/* $VF was: spr㈬⃝┹ */(String s) {
      return Image.UndefinedProperty;
   }

   public sprgsfa() {
      this.spr_u2018_ = null;
      this.spr_u00B6_ = 0;
      this.spr_u2020_ = 10000000;
   }

   @Override
   public void spr_u250B__u2122__uFEFF__u2014_/* $VF was: spr┋™﻿— */(spreen spreen) {
      this.spr_u25A2__u2021__uFEFF__u2014_/* $VF was: spr▢‡﻿— */(spreen);
   }

   public void spr_u250C__u2021__uFEFF__u2014_/* $VF was: spr┌‡﻿— */(Color color) {
      this.spr_u201C_ = color;
   }

   public Color spr_u2593__u2021__uFEFF__u2014_/* $VF was: spr▓‡﻿— */() {
      return this.spr_u201C_;
   }

   public void spr_u203B__u2020__uFEFF__u2014_/* $VF was: spr※†﻿— */(int i) {
      if (i < 1) {
         i = 1;
      }

      this.spr_u2020_ = i;
      if (i < this.spr_u00B6_) {
         this.spr_u00B6_ = i;
      }
   }

   public String[] spr_u2500__u2021__uFEFF__u2014_/* $VF was: spr─‡﻿— */() {
      String[] astring = new String[0];
      boolean flag = true;
      return astring;
   }

   @Override
   public int spr_u258F__u25A5_/* $VF was: spr▏▥ */() {
      throw new UnsupportedOperationException(sprjyy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001d? $i:,#!8-w $i9&#i69'%>*6+;,w/8;w=? $i>$'%2$2'#(# 8'y"));
   }

   public abstract void spr_u251B__u2020__uFEFF__u2014_/* $VF was: spr┛†﻿— */(Graphics2D graphics2d) throws sprrofa;

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static sprgsfa spr_u2586__u2021__uFEFF__u2014_/* $VF was: spr▆‡﻿— */(File file1) throws sprrofa, FileNotFoundException {
      FileInputStream fileinputstream = null;

      sprgsfa sprgsfa;
      try {
         sprgsfa = spr_u252D__u2021__uFEFF__u2014_/* $VF was: spr┭‡﻿— */(fileinputstream = new FileInputStream(file1));
      } catch (Throwable throwable) {
         if (fileinputstream != null) {
            try {
               fileinputstream.close();
            } catch (IOException ioexception) {
               throw throwable;
            }

            throw throwable;
         }

         throw throwable;
      }

      if (fileinputstream != null) {
         try {
            fileinputstream.close();
            return sprgsfa;
         } catch (IOException ioexception1) {
         }
      }

      return sprgsfa;
   }

   public void spr_u215C__u2021__uFEFF__u2014_/* $VF was: spr⅜‡﻿— */(int i) {
      if (i < 0) {
         i = 0;
      }

      this.spr_u00B6_ = i;
      if (i > this.spr_u2020_) {
         this.spr_u2020_ = i;
      }
   }

   public abstract sprdoa spr_u2042__u2020__uFEFF__u2014_/* $VF was: spr⁂†﻿— */(int i);

   public Vector spr_u2514__u2020__uFEFF__u2014_/* $VF was: spr└†﻿— */() {
      return null;
   }

   public Float spr_u2109__u2021__uFEFF__u2014_/* $VF was: spr℉‡﻿— */() {
      return this.spr_u2026_;
   }

   public abstract float spr_u2544__u250F_/* $VF was: spr╄┏ */();

   @Override
   public Object clone() {
      sprgsfa sprgsfax = null;

      sprgsfa sprgsfax__local230_15;
      label18: {
         try {
            sprgsfax__local230_15 = (sprgsfa)super.clone();
         } catch (CloneNotSupportedException clonenotsupportedexception) {
            sprgsfax__local230_15 = this;
            break label18;
         }

         sprgsfax__local230_15 = this;
      }

      if (sprgsfax__local230_15.spr_u00A9_ != null) {
         sprgsfax__local230_15.spr_u00A9_ = (RenderingHints)sprgsfax__local230_15.spr_u00A9_.clone();
      }

      return sprgsfax__local230_15;
   }

   public abstract int spr_u258C__u2021__uFEFF__u2014_/* $VF was: spr▌‡﻿— */();

   @Override
   public void spr_u2046__u2122__uFEFF__u2014_/* $VF was: spr⁆™﻿— */(int i, int j, int k) {
      throw new UnsupportedOperationException(
         sprzcaa.spr_u2156__u201C_/* $VF was: spr⅖“ */(
            "A\n|\u00115\u000fp\u0016}\rqB|\u00115\fz\u00165\u0003e\u0012y\u000bv\u0003w\u000epBs\rgBa\n|\u00115\u000bx\u0012y\u0007x\u0007{\u0016t\u0016|\r{L"
         )
      );
   }

   public static sprgsfa spr_u252D__u2021__uFEFF__u2014_/* $VF was: spr┭‡﻿— */(InputStream inputstream) throws sprrofa {
      BufferedInputStream bufferedinputstream;
      (bufferedinputstream = new BufferedInputStream(inputstream, 68)).mark(64);
      byte[] abyte1 = new byte[64];
      boolean flag = true;
      byte[] abyte = abyte1;

      try {
         spr_u233B__u2020__uFEFF__u2014_/* $VF was: spr⌻†﻿— */(bufferedinputstream, abyte);
         bufferedinputstream.reset();
      } catch (Exception exception2) {
         throw new sprrofa(sprjyy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001e'#,%'6%w,%;8;y"), exception2);
      }

      if (sprjsfa.spr_u3004__u2021__uFEFF__u2014_/* $VF was: spr〄‡﻿— */(abyte, 0) == 1 && sprjsfa.spr_u3004__u2021__uFEFF__u2014_/* $VF was: spr〄‡﻿— */(abyte, 40) == 1179469088) {
         try {
            return new spriega(bufferedinputstream);
         } catch (Exception exception) {
            throw new sprrofa(sprzcaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("'g\u0010z\u00105\u0010p\u0003q\u000b{\u00055'X$5\u000fp\u0016t\u0004|\u000epL"), exception);
         }
      } else {
         short short1;
         if (((short1 = sprjsfa.spr_u2531__u2020__uFEFF__u2014_/* $VF was: spr┱†﻿— */(abyte, 0)) <= 0 || short1 > 8) && short1 != -12841) {
            throw new sprrofa(sprzcaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("7{\t{\rb\f5\u0004z\u0010x\u0003aL"));
         }

         try {
            return new spriqfa(bufferedinputstream);
         } catch (Exception exception1) {
            throw new sprrofa(sprjyy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0012;%&%i%,6->'0i\u0000\u0004\u0011i:,#(1 ;,y"), exception1);
         }
      }
   }

   public void spr_u257B__u2021__uFEFF__u2014_/* $VF was: spr╻‡﻿— */(RenderingHints renderinghints) {
      this.spr_u00A9_ = renderinghints;
   }

   public abstract void spr_u2550__u2021__uFEFF__u2014_/* $VF was: spr═‡﻿— */(sprdoa sprdoa);

   public abstract boolean spr_u25A4__u2515_/* $VF was: spr▤┕ */();

   @Override
   public boolean spr_u2013__u2122__uFEFF__u2014_/* $VF was: spr–™﻿— */() {
      return true;
   }

   @Override
   public abstract sprcrfa spr_u2122__u2013_/* $VF was: spr™– */();

   public abstract void spr_u00AC__u2020__uFEFF__u2014_/* $VF was: spr¬†﻿— */(Graphics2D graphics2d, AffineTransform affinetransform) throws sprrofa;

   public void spr_u2122__u2021__uFEFF__u2014_/* $VF was: spr™‡﻿— */(ArrayList arraylist, sproxfa sproxfa) {
      if (sproxfa != null && sproxfa.spr_u2026_ != null) {
         arraylist.add(new sprtwfa(sproxfa.spr_u2026_, sproxfa.spr_u2021_));
      }
   }

   @Override
   public int spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() {
      return (int)this.spr_u2026_.height;
   }

   public RenderedImage spr_u233C__u2020__uFEFF__u2014_/* $VF was: spr⌼†﻿— */(int i, int j, RenderingHints renderinghints) {
      if (i == 0 && j == 0) {
         throw new IllegalArgumentException(sprjyy.spr_u2156__u201C_/* $VF was: spr⅖“ */(">>-#!w(9-w!2 0!#i4(9'8=w+2i-,%&w+8=?"));
      }

      if (i == 0) {
         i = Math.round(j * (this.spr_u222B__u00AC_/* $VF was: spr∫¬ */() / this.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */()));
      }

      if (j == 0) {
         j = Math.round(i * (this.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() / this.spr_u222B__u00AC_/* $VF was: spr∫¬ */()));
      }

      AffineTransform affinetransform = AffineTransform.getScaleInstance(i / this.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), j / this.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */());
      affinetransform.translate(-this.spr_u2553__u251C_/* $VF was: spr╓├ */(), -this.spr_u2157__u251C_/* $VF was: spr⅗├ */());
      return this.spr_u2157__u2021__uFEFF__u2014_/* $VF was: spr⅗‡﻿— */(i, j, renderinghints, affinetransform);
   }

   public abstract void spr_u2546__u2021__uFEFF__u2014_/* $VF was: spr╆‡﻿— */(Graphics2D graphics2d);

   public float spr_u2157__u251C_/* $VF was: spr⅗├ */() {
      return this.spr_u2026_.y;
   }

   public RenderedImage spr_u251C__u2020__uFEFF__u2014_/* $VF was: spr├†﻿— */() {
      Float f;
      float f1;
      float f2;
      label17: {
         Float f3 = f = this.spr_u2109__u2021__uFEFF__u2014_/* $VF was: spr℉‡﻿— */();
         double d0 = f3.width * f3.height;
         f1 = 1.0F;
         if (d0 != 0.0) {
            if (d0 < this.spr_u00B6_) {
               f2 = f1 = (float)Math.sqrt(this.spr_u00B6_ / d0);
               break label17;
            }

            if (d0 > this.spr_u2020_) {
               f1 = (float)Math.sqrt(this.spr_u2020_ / d0);
            }
         }

         f2 = f1;
      }

      AffineTransform affinetransform = AffineTransform.getScaleInstance(f2, f1);
      affinetransform.translate(-f.x, -f.y);
      return this.spr_u2157__u2021__uFEFF__u2014_/* $VF was: spr⅗‡﻿— */(Math.round(f.width * f1), Math.round(f.height * f1), null, affinetransform);
   }

   public abstract float spr_u2026__u2513_/* $VF was: spr…┓ */();

   public abstract void spr_u251A__u2021__uFEFF__u2014_/* $VF was: spr┚‡﻿— */(Graphics2D graphics2d);

   public float spr_u2553__u251C_/* $VF was: spr╓├ */() {
      return this.spr_u2026_.x;
   }

   public String[] spr_u2018__u2020__uFEFF__u2014_/* $VF was: spr‘†﻿— */() throws sprrofa {
      this.spr_u2517__u2021__uFEFF__u2014_/* $VF was: spr┗‡﻿— */();
      String[] astring1 = new String[this.spr_u203C_.length];
      boolean flag = true;
      String[] astring = astring1;

      int i;
      for (int j = i = 0; j < this.spr_u203C_.length; j = i) {
         int k = i;
         String s = this.spr_u203C_[i].spr_u2018_;
         i++;
         astring[k] = s;
      }

      return astring;
   }

   public abstract void spr_u251C__u2021__uFEFF__u2014_/* $VF was: spr├‡﻿— */();

   public boolean spr_u250D__u2021__uFEFF__u2014_/* $VF was: spr┍‡﻿— */() {
      return false;
   }

   private void spr_u2517__u2021__uFEFF__u2014_() throws sprrofa {
      if (this.spr_u203C_ == null) {
         this.spr_u251B__u2020__uFEFF__u2014_(new spryqfa());
      }
   }

   private java.awt.image.RenderedImage spr_u2157__u2021__uFEFF__u2014_(int arg0, int arg1, java.awt.RenderingHints arg2, java.awt.geom.AffineTransform arg3) {
      java.awt.RenderingHints recoveredValue3 = new java.awt.RenderingHints((java.util.Map)((new java.util.HashMap())));
      java.awt.RenderingHints recoveredValue4 = recoveredValue3;
      java.awt.RenderingHints recoveredValue5 = ((com.spire.presentation.packages.sprgsfa)(this)).spr_u00A9_;
      joinrecoveredValue6: {
if (recoveredValue5 == null) {
         
         break joinrecoveredValue6;
      } else {
         java.awt.RenderingHints recoveredValue8 = ((com.spire.presentation.packages.sprgsfa)(this)).spr_u00A9_;
         ((java.awt.RenderingHints)(recoveredValue4)).add((java.awt.RenderingHints)(recoveredValue8));
         
         break joinrecoveredValue6;
      }
      }
      joinrecoveredValue10: {
if (arg2 == null) {
         
         break joinrecoveredValue10;
      } else {
         ((java.awt.RenderingHints)(recoveredValue4)).add((java.awt.RenderingHints)(arg2));
         
         break joinrecoveredValue10;
      }
      }
      java.awt.Color recoveredValue13 = ((com.spire.presentation.packages.sprgsfa)(this)).spr_u201C_;
      java.awt.Color recoveredValue14 = recoveredValue13;
      int recoveredValue20;
      joinrecoveredValue15: {
if (recoveredValue13 == null) {
         recoveredValue20 = (int)(1);
         break joinrecoveredValue15;
      } else {
         int recoveredValue17 = ((java.awt.Color)(recoveredValue14)).getAlpha();
         if (recoveredValue17 >= 255) {
            recoveredValue20 = (int)(0);
            break joinrecoveredValue15;
         } else {
            recoveredValue20 = (int)(1);
            break joinrecoveredValue15;
         }
      }
      }
      int recoveredValue21 = recoveredValue20;
      int recoveredValue26;
      joinrecoveredValue22: {
if (arg0 > 0) {
         recoveredValue26 = (int)(arg0);
         break joinrecoveredValue22;
      } else {
         int recoveredValue24 = 1;
         recoveredValue26 = (int)(recoveredValue24);
         break joinrecoveredValue22;
      }
      }
      int recoveredValue31;
      joinrecoveredValue27: {
if (arg1 > 0) {
         recoveredValue31 = (int)(arg1);
         break joinrecoveredValue27;
      } else {
         int recoveredValue29 = 1;
         recoveredValue31 = (int)(recoveredValue29);
         break joinrecoveredValue27;
      }
      }
      int recoveredValue36;
      java.awt.image.BufferedImage recoveredValue37 = new java.awt.image.BufferedImage((switch (0) { default -> {
         joinrecoveredValue33: {
if (recoveredValue21 == 0) {
         recoveredValue36 = (int)(1);
         break joinrecoveredValue33;
      } else {
         recoveredValue36 = (int)(2);
         break joinrecoveredValue33;
      }
      }
         yield (int)(recoveredValue26);
      } }), (int)(recoveredValue31), (int)(recoveredValue36));
      java.awt.image.BufferedImage recoveredValue38 = recoveredValue37;
      java.awt.Graphics2D recoveredValue39 = ((java.awt.image.BufferedImage)(recoveredValue37)).createGraphics();
      java.awt.Graphics2D recoveredValue40 = recoveredValue39;
      ((java.awt.Graphics2D)(recoveredValue39)).addRenderingHints((java.util.Map)(recoveredValue4));
      java.lang.Object recoveredValue58;
      tryExitrecoveredValue41: {
try {
         java.awt.Composite recoveredValue42 = ((java.awt.Graphics2D)(recoveredValue40)).getComposite();
         java.awt.Composite recoveredValue43 = recoveredValue42;
         java.awt.AlphaComposite recoveredValue44 = java.awt.AlphaComposite.Clear;
         ((java.awt.Graphics2D)(recoveredValue40)).setComposite((java.awt.Composite)(recoveredValue44));
         int recoveredValue45 = (recoveredValue26 + 2);
         int recoveredValue46 = (recoveredValue31 + 2);
         ((java.awt.Graphics2D)(recoveredValue40)).fillRect((int)(-1), (int)(-1), (int)(recoveredValue45), (int)(recoveredValue46));
         joinrecoveredValue47: {
   if (recoveredValue14 == null) {
            
            break joinrecoveredValue47;
         } else {
            int recoveredValue49 = ((java.awt.Color)(recoveredValue14)).getAlpha();
            if (recoveredValue49 <= 0) {
               
               break joinrecoveredValue47;
            } else {
               java.awt.AlphaComposite recoveredValue51 = java.awt.AlphaComposite.SrcOver;
               ((java.awt.Graphics2D)(recoveredValue40)).setComposite((java.awt.Composite)(recoveredValue51));
               ((java.awt.Graphics2D)(recoveredValue40)).setPaint((java.awt.Paint)(recoveredValue14));
               int recoveredValue52 = (recoveredValue26 + 2);
               int recoveredValue53 = (recoveredValue31 + 2);
               ((java.awt.Graphics2D)(recoveredValue40)).fillRect((int)(-1), (int)(-1), (int)(recoveredValue52), (int)(recoveredValue53));
               
               break joinrecoveredValue47;
            }
         }
         }
         ((java.awt.Graphics2D)(recoveredValue40)).setComposite((java.awt.Composite)(recoveredValue43));
         ((com.spire.presentation.packages.sprgsfa)(this)).spr_u00AC__u2020__uFEFF__u2014_((java.awt.Graphics2D)(recoveredValue40), (java.awt.geom.AffineTransform)(arg3));
         recoveredValue58 = (java.lang.Object)(recoveredValue43);
         break tryExitrecoveredValue41;
      } catch (com.spire.presentation.packages.sprrofa recoveredValue56) {
         recoveredValue58 = (java.lang.Object)(recoveredValue56);
         break tryExitrecoveredValue41;
      }
      }
      java.awt.image.BufferedImage recoveredValue59 = this.spr_u2501__u2021__uFEFF__u2014_((java.awt.image.BufferedImage)(recoveredValue38));
      return (java.awt.image.RenderedImage)(recoveredValue59);
   }

   private static int spr_u233B__u2020__uFEFF__u2014_(java.io.InputStream arg0, byte[] arg1) throws java.io.IOException {
      int recoveredValue0 = arg1.length;
      int recoveredValue1 = com.spire.presentation.packages.sprgsfa.spr_u00B6__u2020__uFEFF__u2014_((java.io.InputStream)(arg0), (byte[])(arg1), (int)(0), (int)(recoveredValue0));
      return recoveredValue1;
   }

   private java.awt.image.BufferedImage spr_u2501__u2021__uFEFF__u2014_(java.awt.image.BufferedImage arg0) {
      java.util.Hashtable recoveredValue1 = new java.util.Hashtable();
      java.util.Hashtable recoveredValue2 = recoveredValue1;
      java.lang.String recoveredValue3 = "' /,;\u000f8;:(#";
      java.lang.String recoveredValue4 = com.spire.presentation.packages.sprjyy.spr_u2156__u201C_((java.lang.String)(recoveredValue3));
      int recoveredValue5 = ((java.awt.image.BufferedImage)(arg0)).getType();
      if (recoveredValue5 != 2) {
         java.lang.Integer recoveredValue6 = java.lang.Integer.valueOf((int)(139273));
         java.lang.Object recoveredValue7 = ((java.util.Hashtable)(recoveredValue1)).put((java.lang.Object)(recoveredValue4), (java.lang.Object)(recoveredValue6));
         java.lang.String recoveredValue8 = "w\u000ba\u0011e2|\u001ap\u000e";
         java.lang.String recoveredValue9 = com.spire.presentation.packages.sprzcaa.spr_u2156__u201C_((java.lang.String)(recoveredValue8));
         java.awt.image.ColorModel recoveredValue10 = ((java.awt.image.BufferedImage)(arg0)).getColorModel();
         int recoveredValue11 = ((java.awt.image.ColorModel)(recoveredValue10)).getPixelSize();
         java.lang.Integer recoveredValue12 = java.lang.Integer.valueOf((int)(recoveredValue11));
         java.lang.Object recoveredValue13 = ((java.util.Hashtable)(recoveredValue2)).put((java.lang.Object)(recoveredValue9), (java.lang.Object)(recoveredValue12));
         java.lang.String recoveredValue14 = "-' \u000f";
         java.lang.String recoveredValue15 = com.spire.presentation.packages.sprjyy.spr_u2156__u201C_((java.lang.String)(recoveredValue14));
         float recoveredValue16 = ((com.spire.presentation.packages.sprgsfa)(this)).spr_u2026__u2513_();
         java.lang.Float recoveredValue17 = java.lang.Float.valueOf((float)(recoveredValue16));
         java.lang.Object recoveredValue18 = ((java.util.Hashtable)(recoveredValue2)).put((java.lang.Object)(recoveredValue15), (java.lang.Object)(recoveredValue17));
         java.lang.String recoveredValue19 = "q\u0012|;";
         java.lang.String recoveredValue20 = com.spire.presentation.packages.sprzcaa.spr_u2156__u201C_((java.lang.String)(recoveredValue19));
         float recoveredValue21 = ((com.spire.presentation.packages.sprgsfa)(this)).spr_u2544__u250F_();
         java.lang.Float recoveredValue22 = java.lang.Float.valueOf((float)(recoveredValue21));
         java.lang.Object recoveredValue23 = ((java.util.Hashtable)(recoveredValue2)).put((java.lang.Object)(recoveredValue20), (java.lang.Object)(recoveredValue22));
         java.awt.image.BufferedImage recoveredValue28 = new java.awt.image.BufferedImage((java.awt.image.ColorModel)((((java.awt.image.BufferedImage)(arg0)).getColorModel())), (java.awt.image.WritableRaster)((((java.awt.image.BufferedImage)(arg0)).getRaster())), (boolean)((((java.awt.image.BufferedImage)(arg0)).isAlphaPremultiplied())), (java.util.Hashtable)(recoveredValue2));
         return (java.awt.image.BufferedImage)(recoveredValue28);
      } else {
         java.lang.Integer recoveredValue29 = java.lang.Integer.valueOf((int)(2498570));
         java.lang.Object recoveredValue30 = ((java.util.Hashtable)(recoveredValue1)).put((java.lang.Object)(recoveredValue4), (java.lang.Object)(recoveredValue29));
         java.lang.String recoveredValue31 = "w\u000ba\u0011e2|\u001ap\u000e";
         java.lang.String recoveredValue32 = com.spire.presentation.packages.sprzcaa.spr_u2156__u201C_((java.lang.String)(recoveredValue31));
         java.awt.image.ColorModel recoveredValue33 = ((java.awt.image.BufferedImage)(arg0)).getColorModel();
         int recoveredValue34 = ((java.awt.image.ColorModel)(recoveredValue33)).getPixelSize();
         java.lang.Integer recoveredValue35 = java.lang.Integer.valueOf((int)(recoveredValue34));
         java.lang.Object recoveredValue36 = ((java.util.Hashtable)(recoveredValue2)).put((java.lang.Object)(recoveredValue32), (java.lang.Object)(recoveredValue35));
         java.lang.String recoveredValue37 = "-' \u000f";
         java.lang.String recoveredValue38 = com.spire.presentation.packages.sprjyy.spr_u2156__u201C_((java.lang.String)(recoveredValue37));
         float recoveredValue39 = ((com.spire.presentation.packages.sprgsfa)(this)).spr_u2026__u2513_();
         java.lang.Float recoveredValue40 = java.lang.Float.valueOf((float)(recoveredValue39));
         java.lang.Object recoveredValue41 = ((java.util.Hashtable)(recoveredValue2)).put((java.lang.Object)(recoveredValue38), (java.lang.Object)(recoveredValue40));
         java.lang.String recoveredValue42 = "q\u0012|;";
         java.lang.String recoveredValue43 = com.spire.presentation.packages.sprzcaa.spr_u2156__u201C_((java.lang.String)(recoveredValue42));
         float recoveredValue44 = ((com.spire.presentation.packages.sprgsfa)(this)).spr_u2544__u250F_();
         java.lang.Float recoveredValue45 = java.lang.Float.valueOf((float)(recoveredValue44));
         java.lang.Object recoveredValue46 = ((java.util.Hashtable)(recoveredValue2)).put((java.lang.Object)(recoveredValue43), (java.lang.Object)(recoveredValue45));
         java.awt.image.BufferedImage recoveredValue51 = new java.awt.image.BufferedImage((java.awt.image.ColorModel)((((java.awt.image.BufferedImage)(arg0)).getColorModel())), (java.awt.image.WritableRaster)((((java.awt.image.BufferedImage)(arg0)).getRaster())), (boolean)((((java.awt.image.BufferedImage)(arg0)).isAlphaPremultiplied())), (java.util.Hashtable)(recoveredValue2));
         return (java.awt.image.BufferedImage)(recoveredValue51);
      }
   }

   private static int spr_u00B6__u2020__uFEFF__u2014_(java.io.InputStream arg0, byte[] arg1, int arg2, int arg3) throws java.io.IOException {
      int recoveredValue0 = 0;
      int recoveredValue1 = 1;
      int recoveredValue2 = (int)(arg2);
      int recoveredValue3 = (int)(arg3);
      int recoveredValue4 = (int)(recoveredValue0);
      int recoveredValue5 = (int)(recoveredValue1);
      int recoveredValue6 = (int)(arg3);
      looprecoveredValue7: while (true) {
         if (recoveredValue6 <= 0) {
            return (int)(recoveredValue4);
         } else {
            if (recoveredValue5 <= 0) {
               return (int)(recoveredValue4);
            } else {
               int recoveredValue8 = ((java.io.InputStream)(arg0)).read((byte[])(arg1), (int)(recoveredValue2), (int)(recoveredValue3));
               int recoveredValue9 = recoveredValue8;
               if (recoveredValue8 >= 0) {
                  int recoveredValue10 = (recoveredValue4 + recoveredValue9);
                  int recoveredValue11 = recoveredValue10;
                  int recoveredValue12 = (recoveredValue2 + recoveredValue9);
                  int recoveredValue13 = recoveredValue12;
                  int recoveredValue14 = (recoveredValue3 - recoveredValue9);
                  int recoveredValue15 = recoveredValue14;
                  int recoveredValue16 = (int)(recoveredValue13);
                  int recoveredValue17 = (int)(recoveredValue15);
                  int recoveredValue18 = (int)(recoveredValue11);
                  int recoveredValue19 = (int)(recoveredValue9);
                  int recoveredValue20 = (int)(recoveredValue14);
                  recoveredValue2 = recoveredValue16;
                  recoveredValue3 = recoveredValue17;
                  recoveredValue4 = recoveredValue18;
                  recoveredValue5 = recoveredValue19;
                  recoveredValue6 = recoveredValue20;
                  continue looprecoveredValue7;
               } else {
                  int recoveredValue21 = 0;
                  int recoveredValue22 = (recoveredValue4 + recoveredValue21);
                  int recoveredValue23 = recoveredValue22;
                  int recoveredValue24 = (recoveredValue2 + recoveredValue21);
                  int recoveredValue25 = recoveredValue24;
                  int recoveredValue26 = (recoveredValue3 - recoveredValue21);
                  int recoveredValue27 = recoveredValue26;
                  int recoveredValue28 = (int)(recoveredValue25);
                  int recoveredValue29 = (int)(recoveredValue27);
                  int recoveredValue30 = (int)(recoveredValue23);
                  int recoveredValue31 = (int)(recoveredValue21);
                  int recoveredValue32 = (int)(recoveredValue26);
                  recoveredValue2 = recoveredValue28;
                  recoveredValue3 = recoveredValue29;
                  recoveredValue4 = recoveredValue30;
                  recoveredValue5 = recoveredValue31;
                  recoveredValue6 = recoveredValue32;
                  continue looprecoveredValue7;
               }
            }
         }
      }
   }
}
