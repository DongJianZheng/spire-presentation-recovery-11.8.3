package com.spire.presentation.packages;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.awt.Point;
import java.awt.RenderingHints;
import java.awt.geom.AffineTransform;
import java.awt.image.BufferedImage;
import java.awt.image.RenderedImage;
import java.awt.image.renderable.RenderContext;
import java.io.BufferedOutputStream;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;

public final class spriqfa extends sprgsfa {
   private float spr_u2023_;
   public sprpofa[] spr_u2013_;
   private static int[] spr_uFEFF__u2014_;
   private static byte[] spr_u00AC_ = null;
   private int spr_uFE3B_;
   private List<spriega> spr_u203B_;
   private sprocga spr_u00A7_;
   private sprqufa spr_u2046_ = null;
   private static int[] spr_u2122_;
   private int spr_u2021_;
   private sprgsfa spr_u2022_;
   private Rectangle spr_u00AE_;
   private int spr_u00A9_;
   private Rectangle spr_u2019_;
   private sprwtfa spr_u00B6_ = null;
   private float spr_u201C_;
   private AffineTransform spr_u2018_;
   private sprxnfa spr_u2020_ = null;
   private float spr_u2026_;
   private static HashSet<Integer> spr_u203C_ = new HashSet<>();
   private Rectangle spr_u201D_ = null;
   private int spr_u2031_;

   private void spr_u253E__u2021__uFEFF__u2014_() {
      this.spr_u201C_ = 96.0F;
      this.spr_u2023_ = 96.0F;
      Dimension dimension = sprqbga.spr_u2339__u2046__uFEFF__u2014_();
      this.spr_u2019_ = new Rectangle(dimension);
   }

   private spriqfa() {
      super();
      this.spr_u2046_ = null;
      this.spr_u00B6_ = null;
      this.spr_u2020_ = null;
      this.spr_u201D_ = null;
      this.spr_u00A9_ = 0;
      this.spr_u2013_ = null;
      this.spr_u253E__u2021__uFEFF__u2014_();
   }

   public static spriqfa spr_u2533__u2020__uFEFF__u2014_/* $VF was: spr_u2533__u2020__uFEFF__u2014_*/(int arg0, int arg1) {
      sprwtfa var2 = new sprwtfa();
      var2.spr_u2031_ = new Rectangle(0, 0, arg0, arg1);
      var2.spr_u201D_ = 96;
      sprqufa var3 = new sprqufa();
      var3.spr_u203C_ = 1;
      var3.spr_u2031_ = 768;
      sprnmfa var4 = new sprnmfa((short)8);
      sprfufa var5 = new sprfufa(0, 0);
      sprmmfa var6 = new sprmmfa(arg0, arg1);
      sprxkfa var7 = new sprxkfa();
      sprpofa[] var10004 = new sprpofa[4];
      boolean var10006 = true;
      var10004[0] = var4;
      var10004[1] = var5;
      var10004[2] = var6;
      var10004[3] = var7;
      return new spriqfa(var2, var3, var10004);
   }

   @Override
   public sprwqfa[] spr_u2122__u2018_/* $VF was: spr_u2122__u2018_*/() {
      if (this.spr_u2022_ != null) {
         return this.spr_u2022_.spr_u2122__u2018_();
      } else {
         ArrayList var1 = new ArrayList();

         int var2;
         for (int var10000 = var2 = 0; var10000 < this.spr_u2013_.length; var10000 = ++var2) {
            if (this.spr_u2013_[var2] instanceof sprpnfa && ((sprpnfa)this.spr_u2013_[var2]).spr_u232C_ == 15) {
               var1.add(new sprwqfa(this, var2));
            }
         }

         sprwqfa[] var4 = new sprwqfa[var1.size()];
         boolean var10002 = true;
         sprwqfa[] var3 = var4;
         var1.toArray(var3);
         return var3;
      }
   }

   @Override
   public float spr_u2553__u251C_/* $VF was: spr_u2553__u251C_*/() {
      return this.spr_u2022_ != null ? this.spr_u2022_.spr_u2553__u251C_() : (float)this.spr_u00AE_.getMinX();
   }

   public static spriqfa spr_u2581__u2021__uFEFF__u2014_/* $VF was: spr_u2581__u2021__uFEFF__u2014_*/(BufferedImage arg0) throws sprrofa {
      int[] var10000 = new int[1];
      boolean var10002 = true;
      int[] var1 = var10000;
      sproxfa var2 = new sproxfa(arg0, false, var1);
      Rectangle var3 = new Rectangle(arg0.getMinX(), arg0.getMinY(), arg0.getWidth(), arg0.getHeight());
      return spr_u258E__u2021__uFEFF__u2014_(var2, var3, var3, 3907);
   }

   public spriqfa(String arg0) throws sprrofa, FileNotFoundException {
      this();
      FileInputStream var2 = null;

      try {
         try {
            var2 = new FileInputStream(arg0);
            this.spr_u233E__u2021__uFEFF__u2014_(var2);
         } finally {
            if (var2 != null) {
               var2.close();
            }
         }
      } catch (IOException var7) {
         if (var7 instanceof FileNotFoundException) {
            throw (FileNotFoundException)var7;
         } else {
            throw new sprrofa(sprbhea.spr_u2156__u201C_("J\u0002#(q?l?#\"`.v?f)#)v?j#dmn(w,e$o(#?f,g$m*"), var7);
         }
      }
   }

   @Override
   public void spr_u2550__u2021__uFEFF__u2014_/* $VF was: spr_u2550__u2021__uFEFF__u2014_*/(sprdoa arg0) {
      sprpofa[] var10000 = new sprpofa[this.spr_u2013_.length + 1];
      boolean var10002 = true;
      sprpofa[] var2 = var10000;

      int var3;
      for (int var4 = var3 = 0; var4 < this.spr_u2013_.length - 1; var4 = var3) {
         int var10001 = var3;
         sprpofa var5 = this.spr_u2013_[var3];
         var3++;
         var2[var10001] = var5;
      }

      var2[this.spr_u2013_.length - 1] = (sprpofa)arg0;
      var2[this.spr_u2013_.length] = this.spr_u2013_[this.spr_u2013_.length - 1];
      this.spr_u2013_ = var2;
   }

   public void spr_u224C__u2020__uFEFF__u2014_/* $VF was: spr_u224C__u2020__uFEFF__u2014_*/() {
      this.spr_u00B6_ = null;
      this.spr_u253E__u2021__uFEFF__u2014_();
   }

   @Override
   public void spr_u222C__u2020__uFEFF__u2014_/* $VF was: spr_u222C__u2020__uFEFF__u2014_*/(int arg0, sprdoa arg1, Graphics2D arg2) {
      if (this.spr_u2022_ != null) {
         this.spr_u2022_.spr_u222C__u2020__uFEFF__u2014_(arg0, arg1, arg2);
      } else {
         sprpofa var4 = (sprpofa)arg1;

         try {
            var4.spr_u2550__u2018_(this.spr_u00A7_, this, 0);
         } catch (sprrofa var6) {
            this.spr_u00A7_.spr_u2109__u2013_();
            throw new spreica(
               sprjzo.spr_u2156__u201C_(".K\u0019V\u0019\u0019\u001bU\n@\u0002W\f\u0019\u0006\\\u001fX\rP\u0007\\"),
               new sprrofa(new StringBuilder().insert(0, sprbhea.spr_u2156__u201C_("F?q\"qmq(m)f?j#dmq(`\"q)#9z=fm")).append(arg0).toString(), var6)
            );
         }
      }
   }

   public void spr_u2556__u2021__uFEFF__u2014_/* $VF was: spr_u2556__u2021__uFEFF__u2014_*/(float arg0) {
      if (!(arg0 <= 0.0F) && !Float.isNaN(arg0) && !Float.isInfinite(arg0)) {
         if (this.spr_u00B6_ == null) {
            this.spr_u2023_ = this.spr_u201C_ = arg0;
            this.spr_u232B__u2020__uFEFF__u2014_();
         }
      } else {
         throw new IllegalArgumentException(sprjzo.spr_u2156__u201C_("\u000fI\u0002\u0019\u0006L\u0018MK[\u000e\u0019\u001bV\u0018P\u001fP\u001d\\KO\nU\u001e\\"));
      }
   }

   public RenderedImage spr_u203C__u2020__uFEFF__u2014_/* $VF was: spr_u203C__u2020__uFEFF__u2014_*/(RenderContext arg0) {
      AffineTransform var2 = arg0.getTransform();
      java.awt.geom.Rectangle2D.Float var3 = null;
      Rectangle var4;
      if (var2 == null) {
         if (var3 != null) {
            var4 = var3.getBounds();
         } else {
            var4 = ((sprgsfa)this).spr_u2026_.getBounds();
         }
      } else {
         if (var3 == null) {
            var3 = ((sprgsfa)this).spr_u2026_;
         }

         var4 = var2.createTransformedShape(var3).getBounds();
      }

      BufferedImage var5;
      Graphics2D var6 = (var5 = new BufferedImage(var4.width, var4.height, 2)).createGraphics();
      RenderingHints var7 = new RenderingHints(new HashMap<>());
      if (((sprgsfa)this).spr_u00A9_ != null) {
         var7.add(((sprgsfa)this).spr_u00A9_);
      }

      RenderingHints var8;
      if ((var8 = arg0.getRenderingHints()) != null) {
         var7.add(var8);
      }

      var6.addRenderingHints(var7);
      sprlmfa var9 = new sprlmfa(var5, -var4.x, -var4.y, var8);

      try {
         spriqfa var10000;
         if (var2 == null) {
            var2 = AffineTransform.getTranslateInstance(var4.x, var4.y);
            var10000 = this;
         } else {
            var2.preConcatenate(AffineTransform.getTranslateInstance(var4.x, var4.y));
            var10000 = this;
         }

         Color var10;
         if ((var10 = ((sprgsfa)var10000).spr_u201C_) != null && var10.getAlpha() > 0) {
            var6.setPaint(var10);
            var6.fill(((sprgsfa)this).spr_u2026_);
         }

         this.spr_u00AC__u2020__uFEFF__u2014_(var6, var2);
         return var9;
      } catch (sprrofa var11) {
         return null;
      }
   }

   @Override
   public java.awt.geom.Rectangle2D.Float spr_u2109__u2021__uFEFF__u2014_/* $VF was: spr_u2109__u2021__uFEFF__u2014_*/() {
      return this.spr_u2022_ != null ? this.spr_u2022_.spr_u2109__u2021__uFEFF__u2014_() : super.spr_u2109__u2021__uFEFF__u2014_();
   }

   @Override
   public float spr_u2026__u2513_/* $VF was: spr_u2026__u2513_*/() {
      return this.spr_u2022_ != null ? this.spr_u2022_.spr_u2026__u2513_() : this.spr_u222B__u2020__uFEFF__u2014_();
   }

   @Override
   public int spr_u258C__u2021__uFEFF__u2014_/* $VF was: spr_u258C__u2021__uFEFF__u2014_*/() {
      if (this.spr_u2022_ != null) {
         return this.spr_u2022_.spr_u258C__u2021__uFEFF__u2014_();
      } else {
         return this.spr_u2013_ == null ? 0 : this.spr_u2013_.length;
      }
   }

   public static spriqfa spr_u2589__u2013_/* $VF was: spr_u2589__u2013_*/(byte[] arg0) throws sprrofa {
      int[] var10000 = new int[1];
      boolean var10002 = true;
      int[] var1 = var10000;
      sproxfa var2 = new sproxfa(arg0, var1);
      Rectangle var3 = new Rectangle(var2.spr_u2021_.getMinX(), var2.spr_u2021_.getMinY(), var2.spr_u2021_.getWidth(), var2.spr_u2021_.getHeight());
      return spr_u258E__u2021__uFEFF__u2014_(var2, var3, var3, 3907);
   }

   public boolean spr_u250B__u2020__uFEFF__u2014_/* $VF was: spr_u250B__u2020__uFEFF__u2014_*/() {
      return this.spr_u00B6_ != null;
   }

   static {
      int[] var10000 = new int[5];
      boolean var10002 = true;
      var10000[0] = 6;
      var10000[1] = 5;
      var10000[2] = 3;
      var10000[3] = 4;
      var10000[4] = 2;
      spr_u2122_ = var10000;
      var10000 = new int[8];
      var10002 = true;
      var10000[0] = 0;
      var10000[1] = 1;
      var10000[2] = 1;
      var10000[3] = 1;
      var10000[4] = 1;
      var10000[5] = 1;
      var10000[6] = 2;
      var10000[7] = 3;
      spr_uFEFF__u2014_ = var10000;
      spr_u203C_.add(1078);
      spr_u203C_.add(764);
      spr_u203C_.add(763);
      spr_u203C_.add(247);
      spr_u203C_.add(505);
      spr_u203C_.add(762);
      spr_u203C_.add(1791);
      spr_u203C_.add(496);
      spr_u203C_.add(322);
      spr_u203C_.add(0);
      spr_u203C_.add(1574);
      spr_u203C_.add(529);
      spr_u203C_.add(527);
      spr_u203C_.add(53);
      spr_u203C_.add(313);
      spr_u203C_.add(295);
      spr_u203C_.add(30);
      spr_u203C_.add(1042);
      spr_u203C_.add(1040);
      spr_u203C_.add(301);
      spr_u203C_.add(564);
      spr_u203C_.add(513);
      spr_u203C_.add(258);
      spr_u203C_.add(329);
      spr_u203C_.add(259);
      spr_u203C_.add(561);
      spr_u203C_.add(262);
      spr_u203C_.add(261);
      spr_u203C_.add(260);
      spr_u203C_.add(263);
      spr_u203C_.add(302);
      spr_u203C_.add(264);
      spr_u203C_.add(521);
      spr_u203C_.add(522);
      spr_u203C_.add(526);
      spr_u203C_.add(525);
      spr_u203C_.add(524);
      spr_u203C_.add(523);
   }

   public float spr_u222B__u2020__uFEFF__u2014_/* $VF was: spr_u222B__u2020__uFEFF__u2014_*/() {
      return this.spr_u2026_;
   }

   @Override
   public int spr_u222B__u00AC_/* $VF was: spr_u222B__u00AC_*/() {
      return this.spr_u2022_ != null ? this.spr_u2022_.spr_u222B__u00AC_() : (int)this.spr_u00AE_.getWidth();
   }

   public spriqfa(sprwtfa arg0, sprqufa arg1, sprpofa[] arg2) {
      this.spr_u00A9_ = 0;
      this.spr_u00B6_ = arg0;
      this.spr_u2046_ = arg1;
      this.spr_u2013_ = arg2;
      this.spr_u2031_ = this.spr_u2021_ = arg2.length - 1;
      this.spr_u2023_ = this.spr_u201C_ = this.spr_u00B6_.spr_u201D_;
      this.spr_u232B__u2020__uFEFF__u2014_();
   }

   public void spr_u251D__u250B_/* $VF was: spr_u251D__u250B_*/(String arg0) throws IOException {
      FileOutputStream var2 = null;

      try {
         var2 = new FileOutputStream(arg0);
         this.spr_u21C7__u2020__uFEFF__u2014_(var2);
      } finally {
         if (var2 != null) {
            var2.close();
         }
      }
   }

   public spriqfa(InputStream arg0) throws sprrofa {
      this();
      this.spr_u233E__u2021__uFEFF__u2014_(arg0);
   }

   public List<spriega> spr_u2540__u2021__uFEFF__u2014_/* $VF was: spr_u2540__u2021__uFEFF__u2014_*/() {
      return this.spr_u203B_;
   }

   @Override
   public float spr_u2157__u251C_/* $VF was: spr_u2157__u251C_*/() {
      return this.spr_u2022_ != null ? this.spr_u2022_.spr_u2157__u251C_() : (float)this.spr_u00AE_.getMinY();
   }

   public static sprmufa spr_u2511__u2021__uFEFF__u2014_/* $VF was: spr_u2511__u2021__uFEFF__u2014_*/(Rectangle arg0, int arg1, Charset arg2, sprrwa arg3) {
      if (arg1 > 0 && arg1 < 65536) {
         return new sprmufa(arg0, (short)arg1, arg2, arg3);
      } else {
         throw new IllegalArgumentException(sprbhea.spr_u2156__u201C_("G=jmn8p9#/fmd?f,w(qmw%b##}#,m)#!f>pmw%b##{6x0{"));
      }
   }

   @Override
   public void spr_u251B__u2020__uFEFF__u2014_/* $VF was: spr_u251B__u2020__uFEFF__u2014_*/(Graphics2D arg0) throws sprrofa {
      if (this.spr_u2022_ != null) {
         this.spr_u2022_.spr_u251B__u2020__uFEFF__u2014_(arg0);
      } else {
         AffineTransform var2 = arg0.getTransform();
         AffineTransform var3 = AffineTransform.getScaleInstance(this.spr_u2023_ / this.spr_u2026_, this.spr_u201C_ / this.spr_u2026_);
         if (var2 != null) {
            var3.preConcatenate(var2);
         }

         arg0.setTransform(var3);
         this.spr_u2528__u2021__uFEFF__u2014_(arg0);
         arg0.setTransform(var2);
      }
   }

   public void spr_u253B__u2021__uFEFF__u2014_/* $VF was: spr_u253B__u2021__uFEFF__u2014_*/(Dimension arg0) {
      if (arg0 == null) {
         throw new IllegalArgumentException(sprjzo.spr_u2156__u201C_("%L\u0007UKP\u0018WLMKX\u0007U\u0004N\u000e]"));
      } else if (arg0.width > 0 && arg0.height > 0) {
         if (this.spr_u00B6_ == null) {
            this.spr_u2019_ = new Rectangle(0, 0, arg0.width, arg0.height);
            this.spr_u232B__u2020__uFEFF__u2014_();
         }
      } else {
         throw new IllegalArgumentException(sprbhea.spr_u2156__u201C_("\tf;j.fmf5w(m9pmn8p9#/fms\"p$w$u("));
      }
   }

   @Override
   public boolean spr_u25A4__u2515_/* $VF was: spr_u25A4__u2515_*/() {
      return true;
   }

   public void spr_u2528__u2020__uFEFF__u2014_/* $VF was: spr_u2528__u2020__uFEFF__u2014_*/(File arg0) throws IOException {
      FileOutputStream var2 = null;

      try {
         var2 = new FileOutputStream(arg0);
         this.spr_u21C7__u2020__uFEFF__u2014_(var2);
      } finally {
         if (var2 != null) {
            var2.close();
         }
      }
   }

   public sprqufa spr_u2530__u2122_/* $VF was: spr_u2530__u2122_*/() {
      return this.spr_u2046_;
   }

   @Override
   public void spr_u251A__u2021__uFEFF__u2014_/* $VF was: spr_u251A__u2021__uFEFF__u2014_*/(Graphics2D arg0) {
      if (this.spr_u2022_ != null) {
         this.spr_u2022_.spr_u251A__u2021__uFEFF__u2014_(arg0);
      } else {
         this.spr_u00A7_.spr_u2109__u2013_();
         if (this.spr_u2018_ != null) {
            arg0.setTransform(this.spr_u2018_);
         }
      }
   }

   @Override
   public void spr_u251C__u2021__uFEFF__u2014_/* $VF was: spr_u251C__u2021__uFEFF__u2014_*/() {
      if (this.spr_u2022_ != null) {
         this.spr_u2022_.spr_u251C__u2021__uFEFF__u2014_();
      } else {
         ArrayList var1 = new ArrayList();

         int var2;
         for (int var10000 = var2 = 0; var10000 < this.spr_u2013_.length; var10000 = ++var2) {
            if (this.spr_u2013_[var2] instanceof sprzvfa) {
               this.spr_u2122__u2021__uFEFF__u2014_(var1, ((sprzvfa)this.spr_u2013_[var2]).spr_u2031_);
            } else if (this.spr_u2013_[var2] instanceof sprulfa) {
               this.spr_u2122__u2021__uFEFF__u2014_(var1, ((sprulfa)this.spr_u2013_[var2]).spr_u2031_);
            } else if (this.spr_u2013_[var2] instanceof sprmtfa) {
               this.spr_u2122__u2021__uFEFF__u2014_(var1, ((sprmtfa)this.spr_u2013_[var2]).spr_u2031_);
            } else if (this.spr_u2013_[var2] instanceof sprhmfa) {
               this.spr_u2122__u2021__uFEFF__u2014_(var1, ((sprhmfa)this.spr_u2013_[var2]).spr_u201D_);
            } else if (this.spr_u2013_[var2] instanceof spravfa) {
               this.spr_u2122__u2021__uFEFF__u2014_(var1, ((spravfa)this.spr_u2013_[var2]).spr_u203C_);
            } else if (this.spr_u2013_[var2] instanceof sprypfa) {
               this.spr_u2122__u2021__uFEFF__u2014_(var1, ((sprypfa)this.spr_u2013_[var2]).spr_u2031_);
            } else if (this.spr_u2013_[var2] instanceof sprjnfa) {
               this.spr_u2122__u2021__uFEFF__u2014_(var1, ((sprjnfa)this.spr_u2013_[var2]).spr_u2031_);
            }
         }

         sprtwfa[] var10001 = new sprtwfa[var1.size()];
         ((sprgsfa)this).spr_u2018_ = var10001;
         var1.toArray(((sprgsfa)this).spr_u2018_);
      }
   }

   public void spr_u2501__u2020__uFEFF__u2014_/* $VF was: spr_u2501__u2020__uFEFF__u2014_*/(float arg0) {
      if (!(arg0 <= 0.0F) && !Float.isNaN(arg0) && !Float.isInfinite(arg0)) {
         if (this.spr_u00B6_ == null) {
            this.spr_u201C_ = arg0;
            this.spr_u232B__u2020__uFEFF__u2014_();
         }
      } else {
         throw new IllegalArgumentException(sprbhea.spr_u2156__u201C_("g=jmn8p9#/fms\"p$w$u(#;b!v("));
      }
   }

   @Override
   public int spr_u2525__uFEFF__u2014_/* $VF was: spr_u2525__uFEFF__u2014_*/() {
      return this.spr_u2022_ != null ? this.spr_u2022_.spr_u2525__uFEFF__u2014_() : (int)this.spr_u00AE_.getHeight();
   }

   public void spr_u21AE__uFEFF__u2014_/* $VF was: spr_u21AE__uFEFF__u2014_*/(OutputStream arg0) throws IOException {
      this.spr_u21C7__u2020__uFEFF__u2014_(arg0);
   }

   public static sprmufa spr_u257D__u2021__uFEFF__u2014_/* $VF was: spr_u257D__u2021__uFEFF__u2014_*/(Rectangle arg0, int arg1) {
      return spr_u2511__u2021__uFEFF__u2014_(arg0, arg1, null, null);
   }

   @Override
   public float spr_u2544__u250F_/* $VF was: spr_u2544__u250F_*/() {
      return this.spr_u2022_ != null ? this.spr_u2022_.spr_u2544__u250F_() : this.spr_u222B__u2020__uFEFF__u2014_();
   }

   public void spr_u2536__u2020__uFEFF__u2014_/* $VF was: spr_u2536__u2020__uFEFF__u2014_*/(Rectangle arg0, short arg1) {
      this.spr_u253E__u2021__uFEFF__u2014_();
      this.spr_u00B6_ = new sprwtfa();
      this.spr_u00B6_.spr_u2031_ = arg0;
      this.spr_u00B6_.spr_u201D_ = (short)arg1;
   }

   public float spr_u2327__u253A_/* $VF was: spr_u2327__u253A_*/() {
      return this.spr_u2023_;
   }

   @Override
   public void spr_u00AC__u2020__uFEFF__u2014_/* $VF was: spr_u00AC__u2020__uFEFF__u2014_*/(Graphics2D arg0, AffineTransform arg1) throws sprrofa {
      if (this.spr_u2022_ != null) {
         this.spr_u2022_.spr_u00AC__u2020__uFEFF__u2014_(arg0, arg1);
      } else if (arg1 == null) {
         this.spr_u251B__u2020__uFEFF__u2014_(arg0);
      } else {
         AffineTransform var3;
         AffineTransform var4 = var3 = arg0.getTransform();
         AffineTransform var5;
         (var4 == null ? (var5 = new AffineTransform()) : (var5 = (AffineTransform)var4.clone())).concatenate(arg1);
         arg0.setTransform(var5);
         this.spr_u251B__u2020__uFEFF__u2014_(arg0);
         arg0.setTransform(var3);
      }
   }

   @Override
   public void spr_u2546__u2021__uFEFF__u2014_/* $VF was: spr_u2546__u2021__uFEFF__u2014_*/(Graphics2D arg0) {
      if (this.spr_u2022_ != null) {
         this.spr_u2022_.spr_u2546__u2021__uFEFF__u2014_(arg0);
      } else {
         this.spr_u2018_ = arg0.getTransform();
         AffineTransform var2 = AffineTransform.getScaleInstance(this.spr_u2023_ / this.spr_u2026_, this.spr_u2023_ / this.spr_u2026_);
         if (this.spr_u2018_ != null) {
            var2.preConcatenate(this.spr_u2018_);
         }

         arg0.setTransform(var2);
         this.spr_u00A7_ = new sprocga(arg0);
         this.spr_u00A7_.spr_u21AE_.spr_u2339_ = 8;
         this.spr_u00A7_.spr_u21AE_.spr_u222D_ = (Rectangle)this.spr_u00AE_.clone();
         this.spr_u00A7_.spr_u21AE_.spr_u00A7_ = (Rectangle)this.spr_u00A7_.spr_u21AE_.spr_u222D_.clone();
         this.spr_u00A7_.spr_u250C_.ensureCapacity(this.spr_u2046_.spr_u201C_);
         this.spr_u00A7_.spr_u201D_ = true;
         this.spr_u00A7_.spr_uFE3B_ = new Dimension(1024, 768);
         this.spr_u00A7_.spr_u2501_ = new Dimension((int)(this.spr_u00A7_.spr_uFE3B_.width / this.spr_u2026_ * 25.4 + 0.5), (int)(this.spr_u00A7_.spr_uFE3B_.height / this.spr_u2026_ * 25.4 + 0.5));
         this.spr_u00A7_.spr_u2030_ = this.spr_u2026_ / this.spr_u2023_;
      }
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void spr_u250B__u2122__uFEFF__u2014_/* $VF was: spr_u250B__u2122__uFEFF__u2014_*/(spreen arg0) {
      int var2 = 0;
      int var3 = 0;
      int var4 = 0;
      if (this.spr_u00B6_ != null) {
         int var5 = this.spr_u00B6_.spr_u252F__u2013_();
         var3 += var5;
         var2 = var5 > var2 ? var5 : var2;
         var4 += var5;
      }

      if (this.spr_u2046_ != null) {
         int var14 = this.spr_u2046_.spr_u252F__u2013_();
         var3 += var14;
         var2 = var14 > var2 ? var14 : var2;
      }

      int var15;
      for (int var10000 = var15 = 0; var10000 < this.spr_u2013_.length; var10000 = ++var15) {
         int var6 = sprjsfa.spr_u2592__u2021__uFEFF__u2014_(this.spr_u2013_[var15].spr_u252F__u2013_());
         var3 += var6;
         var2 = var6 > var2 ? var6 : var2;
      }

      this.spr_u2046_.spr_u2026_ = (var3 - var4 + 1) / 2;
      this.spr_u2046_.spr_u2018_ = var2 / 2;
      boolean var16 = false;

      try {
         byte[] var22 = new byte[var2];
         boolean var10002 = true;
         byte[] var17 = var22;
         if (this.spr_u00B6_ != null) {
            int var7 = this.spr_u00B6_.spr_u252F__u2013_();
            int var8 = this.spr_u00B6_.spr_u2545__u2018_(var17, 0);
            if (var7 != var8) {
               throw new AssertionError(sprbhea.spr_u2156__u201C_("\u0004m9f?m,omf?q\"qmt?j9j#dmT e\u001do,`(b/o(K(b)f?"));
            }

            arg0.spr_u215F__u00A9_(var17, 0, var8);
         }

         if (this.spr_u2046_ != null) {
            int var18 = this.spr_u2046_.spr_u252F__u2013_();
            int var20 = this.spr_u2046_.spr_u2545__u2018_(var17, 0);
            if (var18 != var20) {
               throw new AssertionError(sprjzo.spr_u2156__u201C_("\"W\u001f\\\u0019W\nUK\\\u0019K\u0004KKN\u0019P\u001fP\u0005^Kn\u0006_#\\\n]\u000eK"));
            }

            arg0.spr_u215F__u00A9_(var17, 0, var20);
         }

         int var19 = 0;

         while (var19 < this.spr_u2013_.length) {
            int var21 = this.spr_u2013_[var19].spr_u252F__u2013_();
            short var9 = (short)this.spr_u2013_[var19].spr_u2539__u2018_();
            sprjsfa.spr_u2588__u2021__uFEFF__u2014_(var17, 0, (var21 + 1) / 2);
            sprjsfa.spr_u2555__u2021__uFEFF__u2014_(var17, 4, var9);
            int var10 = this.spr_u2013_[var19].spr_u2545__u2018_(var17, 6);
            if (var21 != var10) {
               throw new AssertionError(
                  new StringBuilder()
                     .insert(0, sprbhea.spr_u2156__u201C_("\u0004m9f?m,omf?q\"qmt?j9j#dmT\u0000Emq(`\"q)#e"))
                     .append(this.spr_u2013_[var19].spr_u2539__u2018_())
                     .append(")")
                     .toString()
               );
            }

            sprjsfa.spr_u2592__u2021__uFEFF__u2014_(var10);
            var19++;
            arg0.spr_u215F__u00A9_(var17, 0, var10);
         }
      } catch (Throwable var13) {
         arg0.spr_u222D__u00AE_();
         throw var13;
      }

      arg0.spr_u222D__u00AE_();
   }

   public sprdoa[] spr_u251F__u2556_/* $VF was: spr_u251F__u2556_*/() {
      return this.spr_u2013_;
   }

   @Override
   public sprdoa spr_u2042__u2020__uFEFF__u2014_/* $VF was: spr_u2042__u2020__uFEFF__u2014_*/(int arg0) {
      if (this.spr_u2022_ != null) {
         return this.spr_u2022_.spr_u2042__u2020__uFEFF__u2014_(arg0);
      } else if (arg0 >= this.spr_u258C__u2021__uFEFF__u2014_()) {
         throw new sprquha(sprjzo.spr_u2156__u201C_("\u0002W\u000f\\\u0013\u0019\u0004L\u001f\u0019\u0004_KK\nW\f\\"));
      } else {
         return this.spr_u2013_[arg0];
      }
   }

   @Override
   public sprcrfa spr_u2122__u2013_/* $VF was: spr_u2122__u2013_*/() {
      if (this.spr_u2022_ != null) {
         return this.spr_u2022_.spr_u2122__u2013_();
      } else {
         try {
            if (this.spr_u201D_ == null) {
               spryqfa var1 = new spryqfa();
               this.spr_u251B__u2020__uFEFF__u2014_(var1);
               java.awt.geom.Rectangle2D var2;
               if ((var2 = var1.spr_u2122__u2013_()) == null) {
                  var2 = new java.awt.geom.Rectangle2D.Float(0.0F, 0.0F, 1.0F, 1.0F);
               }

               this.spr_u201D_ = new Rectangle((int)(var2.getX() + 0.5), (int)(var2.getY() + 0.5), (int)(var2.getWidth() + 0.5), (int)(var2.getHeight() + 0.5));
            }

            return new sprcrfa(this.spr_u201D_.x, this.spr_u201D_.y, this.spr_u201D_.width, this.spr_u201D_.height);
         } catch (sprrofa var3) {
            return null;
         }
      }
   }

   public Rectangle spr_u2543__u2020__uFEFF__u2014_/* $VF was: spr_u2543__u2020__uFEFF__u2014_*/() {
      return this.spr_u00AE_ == null ? null : (Rectangle)this.spr_u00AE_.clone();
   }


   private /* synthetic */ void spr_u21C7__u2020__uFEFF__u2014_(OutputStream arg0) throws IOException {
           int n;
           int n2;
           int n3 = 0;
           int n4 = 0;
           int n5 = 0;
           int n6 = 0;
           if (this.spr_u00B6_ != null) {
               n2 = this.spr_u00B6_.spr_u252F__u2013_();
               n5 += n2;
               n3 = n2 > n3 ? n2 : n3;
               n6 += n2;
           }
           if (this.spr_u2046_ != null) {
               n2 = this.spr_u2046_.spr_u252F__u2013_();
               n5 += n2;
               n3 = n2 > n3 ? n2 : n3;
           }
           n2 = 0;
           int n7 = n = 0;
           while (n7 < this.spr_u2013_.length) {
               int n8;
               if (this.spr_u2013_[n].spr_u2539__u2018_() == 301 || this.spr_u2013_[n].spr_u2539__u2018_() == 496) {
                   n8 = ((sprprfa)this.spr_u2013_[n]).spr_u232C_;
                   n2 = Math.max(n8 + 1, n2);
               }
               n8 = sprjsfa.spr_u2592__u2021__uFEFF__u2014_((int)this.spr_u2013_[n].spr_u252F__u2013_());
               n5 += n8;
               n4 = n8 > n4 ? n8 : n4;
               n7 = ++n;
           }
           spriqfa spriqfa2 = this;
           spriqfa2.spr_u2046_.spr_u201C_ = (short)n2;
           spriqfa2.spr_u2046_.spr_u2026_ = (n5 - n6 + 1) / 2;
           spriqfa2.spr_u2046_.spr_u2018_ = n4 / 2;
           n = 0;
           if (!(arg0 instanceof FileOutputStream || arg0 instanceof ByteArrayOutputStream || arg0 instanceof BufferedOutputStream)) {
               arg0 = new BufferedOutputStream(arg0);
           }
           try {
               int n9;
               int n10;
               byte[] byArray = new byte[Math.max(n3, n4)];
               if (this.spr_u00B6_ != null) {
                   spriqfa spriqfa3 = this;
                   n10 = spriqfa3.spr_u00B6_.spr_u252F__u2013_();
                   if (n10 != (n9 = spriqfa3.spr_u00B6_.spr_u2545__u2018_(byArray, 0))) {
                       throw new AssertionError((Object)sprjzo.spr_u2156__u201C_((String)"p\u0005M\u000eK\u0005X\u0007\u0019\u000eK\u0019V\u0019\u0019\u001cK\u0002M\u0002W\f\u0019<T\ri\u0007X\b\\\n[\u0007\\#\\\n]\u000eK"));
                   }
                   arg0.write(byArray, 0, n9);
               }
               if (this.spr_u2046_ != null) {
                   spriqfa spriqfa4 = this;
                   n10 = spriqfa4.spr_u2046_.spr_u252F__u2013_();
                   if (n10 != (n9 = spriqfa4.spr_u2046_.spr_u2545__u2018_(byArray, 0))) {
                       throw new AssertionError((Object)sprbhea.spr_u2156__u201C_((String)"J#w(q#b!#(q?l?#:q$w$m*#\u001an+K(b)f?"));
                   }
                   arg0.write(byArray, 0, n9);
               }
               for (n10 = 0; n10 < this.spr_u2013_.length; ++n10) {
                   spriqfa spriqfa5 = this;
                   n9 = spriqfa5.spr_u2013_[n10].spr_u252F__u2013_();
                   short s = (short)spriqfa5.spr_u2013_[n10].spr_u2539__u2018_();
                   sprjsfa.spr_u2588__u2021__uFEFF__u2014_((byte[])byArray, (int)0, (int)((n9 + 1) / 2));
                   sprjsfa.spr_u2555__u2021__uFEFF__u2014_((byte[])byArray, (int)4, (short)s);
                   int n11 = spriqfa5.spr_u2013_[n10].spr_u2545__u2018_(byArray, 6);
                   if (n9 != n11) {
                       throw new AssertionError((Object)new StringBuilder().insert(0, sprjzo.spr_u2156__u201C_((String)"p\u0005M\u000eK\u0005X\u0007\u0019\u000eK\u0019V\u0019\u0019\u001cK\u0002M\u0002W\f\u0019<t-\u0019\u0019\\\bV\u0019]K\u0011")).append(this.spr_u2013_[n10].spr_u2539__u2018_()).append(")").toString());
                   }
                   sprjsfa.spr_u2592__u2021__uFEFF__u2014_((int)n11);
                   arg0.write(byArray, 0, n11);
               }
               return;
           }
           finally {
               arg0.flush();
           }
       }


   private /* synthetic */ void spr_u233E__u2021__uFEFF__u2014_(InputStream arg0) throws sprrofa {
           sprntfa sprntfa2 = new sprntfa();
           sprntfa2.spr_u2535__u2021__uFEFF__u2014_(arg0);
           this.spr_u2046_ = sprntfa2.spr_u2031_;
           if (this.spr_u2046_ == null) {
               throw new sprrofa(sprjzo.spr_u2156__u201C_((String)"%V\u001f\u0019<t-\u0019\u0006\\\u001fX\rP\u0007\\"));
           }
           spriqfa spriqfa2 = this;
           sprntfa sprntfa3 = sprntfa2;
           spriqfa2.spr_u00B6_ = sprntfa3.spr_u2018_;
           spriqfa2.spr_u2020_ = sprntfa3.spr_u201C_;
           ArrayList<sprpofa> arrayList = new ArrayList<sprpofa>();
           sprpofa sprpofa2 = null;
           Dimension dimension = null;
           do {
               sprpofa sprpofa3;
               block8: {
                   try {
                       sprpofa2 = sprntfa2.spr_u233B__u2021__uFEFF__u2014_();
                   }
                   catch (sprrofa sprrofa2) {
                       sprpofa3 = sprpofa2;
                       break block8;
                   }
                   if (sprpofa2 != null) {
                       sprpofa sprpofa4 = sprpofa2;
                       arrayList.add(sprpofa4);
                       if (sprpofa4 instanceof sprmmfa && dimension == null) {
                           dimension = (Dimension)((sprmmfa)sprpofa2).spr_u2031_.clone();
                       }
                   }
                   sprpofa3 = sprpofa2;
               }
               if (sprpofa3 == null) break;
           } while (sprpofa2.spr_u2539__u2018_() != 0);
           this.spr_u2013_ = new sprpofa[arrayList.size()];
           arrayList.toArray(this.spr_u2013_);
           int n = 0;
           int n2 = n;
           while (n2 < this.spr_u2013_.length && !(this.spr_u2013_[n] instanceof sprxkfa)) {
               n2 = ++n;
           }
           spriqfa spriqfa3 = this;
           spriqfa3.spr_u2021_ = spriqfa3.spr_u2031_ = n;
           spriqfa spriqfa4 = this;
           spriqfa4.spr_u203B_ = sprngga.spr_u257C__u2020__uFEFF__u2014_((sprpofa[])spriqfa4.spr_u2013_);
           if (!spriqfa4.spr_u203B_.isEmpty()) {
               this.spr_u2022_ = (sprgsfa)this.spr_u203B_.get(0);
           }
           this.spr_u232B__u2020__uFEFF__u2014_();
       }


   private void spr_u2528__u2021__uFEFF__u2014_/* $VF was: spr┨‡﻿— */(Graphics2D arg0) throws sprrofa {
         sprocga var2;
         sprocga var10000 = var2 = new sprocga(arg0);
         var10000.spr_u21AE_.spr_u2339_ = 8;
         var10000.spr_u21AE_.spr_u222D_ = (Rectangle)this.spr_u2019_.clone();
         var2.spr_u21AE_.spr_u00A7_ = (Rectangle)this.spr_u2019_.clone();
         var2.spr_u250C_.ensureCapacity(this.spr_u2046_.spr_u201C_);
         var2.spr_u201D_ = true;
         boolean var3 = false;
         var2.spr_uFE3B_ = this.spr_u2019_.getSize();
         var2.spr_u2501_ = new Dimension((int)Math.round(this.spr_u2019_.getWidth() * 25.0 / this.spr_u2023_), (int)Math.round(this.spr_u2019_.getHeight() * 25.0 / this.spr_u201C_));
         var2.spr_u2500_ = var2.spr_uFE3B_.getWidth() / var2.spr_u2501_.getWidth();
         var2.spr_u244A_ = var2.spr_uFE3B_.getHeight() / var2.spr_u2501_.getHeight();
         var2.spr_u2030_ = this.spr_u2026_ / this.spr_u2023_;
         int var4 = this.spr_u2013_.length;
         Object var5 = null;
         Object var6 = null;
         Object var7 = null;
         int var8 = 0;
   
         try {
            var8 = 0;
   
            while (var8 < var4) {
               this.spr_u2013_[var8].spr_u2550__u2018_/* $VF was: spr═‘ */(var2, this, var8++);
            }
         } catch (sprrofa var10) {
            var2.spr_u2109__u2013_/* $VF was: spr℉– */();
            throw new sprrofa(
               sprjzo.spr_u2156__u201C_/* $VF was: spr⅖“ */(".K\u0019V\u0019\u0019\u001bU\n@\u0002W\f\u0019\u0006\\\u001fX\rP\u0007\\"),
               new sprrofa(new StringBuilder().insert(0, sprbhea.spr_u2156__u201C_/* $VF was: spr⅖“ */("F?q\"qmq(m)f?j#dmq(`\"q)##v a(qm")).append(var8).toString(), var10)
            );
         }
   
         var2.spr_u2109__u2013_/* $VF was: spr℉– */();
      }


   private static spriqfa spr_u258E__u2021__uFEFF__u2014_/* $VF was: spr▎‡﻿— */(sproxfa arg0, Rectangle arg1, Rectangle arg2, int arg3) {
         try {
            spriqfa var4 = new spriqfa(new ByteArrayInputStream(spr_u2590__u2021__uFEFF__u2014_/* $VF was: spr▐‡﻿— */()));
            ArrayList var5 = new ArrayList();
            sprqufa var6 = var4.spr_u2046_;
            sprwtfa var7 = var4.spr_u00B6_ = new sprwtfa();
            var7.spr_u2031_ = new Rectangle(0, 0, arg0.spr_u2021_.getWidth(), arg0.spr_u2021_.getHeight());
            var7.spr_u201D_ = 96;
            ((sprgsfa)var4).spr_u2026_ = new java.awt.geom.Rectangle2D.Float(var7.spr_u2031_.x, var7.spr_u2031_.y, var7.spr_u2031_.width, var7.spr_u2031_.height);
            boolean var8 = false;
            switch (arg3) {
               case 3907:
                  sprjnfa var9 = new sprjnfa(arg0, arg1, arg2);
                  var5.add(var9);
                  var5.add(new sprxkfa());
                  sprpofa[] var10002 = new sprpofa[var5.size()];
                  boolean var10004 = true;
                  var4.spr_u2013_ = (sprpofa[])var5.toArray(var10002);
                  var4.spr_u2021_ = var4.spr_u2031_ = var5.size() - 1;
                  var4.spr_u232B__u2020__uFEFF__u2014_/* $VF was: spr⌫†﻿— */();
                  return var4;
               default:
                  throw new AssertionError(sprbhea.spr_u2156__u201C_/* $VF was: spr⅖“ */(".l ->s$q(- f9b+j!f>#$m9f?m,omf?q\"qc"));
            }
         } catch (sprrofa var10) {
            throw new AssertionError(sprjzo.spr_u2156__u201C_/* $VF was: spr⅖“ */(".K\u0019V\u0019\u0019\u0019\\\n]\u0002W\f\u0019\u001f\\\u0006I\u0007X\u001f\\K|&\u007f"));
         }
      }


   private static /* synthetic */ byte[] spr_u2590__u2021__uFEFF__u2014_() {
           if (spr_u00AC_ != null) return spr_u00AC_;
           try {
               InputStream inputStream = spriega.class.getResourceAsStream(sprjzo.spr_u2156__u201C_((String)"Z\u0004TDJ\u001bP\u0019\\DP\u0006X\fP\u0005^DP\u0005M\u000eK\u0005X\u0007\u0016\u001f\\\u0006I\u0007X\u001f\\EN\u0006_"));
               ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
               byte[] byArray = new byte[4096];
               InputStream inputStream2 = inputStream;
               while (true) {
                   int n;
                   if ((n = inputStream2.read(byArray, 0, byArray.length)) < 0) {
                       ByteArrayOutputStream byteArrayOutputStream2 = byteArrayOutputStream;
                       spr_u00AC_ = byteArrayOutputStream2.toByteArray();
                       byteArrayOutputStream2.close();
                       inputStream.close();
                       return spr_u00AC_;
                   }
                   inputStream2 = inputStream;
                   byteArrayOutputStream.write(byArray, 0, n);
               }
           }
           catch (IOException iOException) {
               // empty catch block
           }
           return spr_u00AC_;
       }


   private void spr_u232B__u2020__uFEFF__u2014_/* $VF was: spr⌫†﻿— */() {
         this.spr_u2026_ = this.spr_u2023_;
         this.spr_u00AE_ = null;
         ((sprgsfa)this).spr_u2026_ = null;
         spriqfa var10000;
         if (this.spr_u00B6_ != null) {
            var10000 = this;
            this.spr_u00AE_ = this.spr_u00B6_.spr_u2031_;
            this.spr_u2026_ = this.spr_u00B6_.spr_u201D_;
            this.spr_u2019_ = this.spr_u00AE_;
         } else {
            if (this.spr_u2020_ != null) {
               switch (this.spr_u2020_.spr_u201D_) {
                  case 1:
                  default:
                     var10000 = this;
                     this.spr_u2026_ = this.spr_u2023_;
                     break;
                  case 2:
                     var10000 = this;
   
   
                     this.spr_u2026_ = 254.0F;
                     break;
                  case 3:
                  case 7:
                  case 8:
                     var10000 = this;
                     this.spr_u2026_ = 2540.0F;
                     break;
                  case 4:
                     var10000 = this;
                     this.spr_u2026_ = 100.0F;
                     break;
                  case 5:
                     var10000 = this;
                     this.spr_u2026_ = 1000.0F;
                     break;
                  case 6:
                     var10000 = this;
                     this.spr_u2026_ = 1440.0F;
               }
   
               var10000.spr_u00AE_ = new Rectangle(0, 0, Math.abs(this.spr_u2020_.spr_u2031_), Math.abs(this.spr_u2020_.spr_u2026_));
            }
   
            var10000 = this;
         }
   
         if (var10000.spr_u00AE_ == null) {
            this.spr_u00AE_ = new Rectangle(
               this.spr_u2122__u2013_/* $VF was: spr™– */().spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(),
               this.spr_u2122__u2013_/* $VF was: spr™– */().spr_u3181_(),
               this.spr_u2122__u2013_/* $VF was: spr™– */().spr_u222B__u00AC_/* $VF was: spr∫¬ */(),
               this.spr_u2122__u2013_/* $VF was: spr™– */().spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */()
            );
            this.spr_u201D_ = null;
            if (this.spr_u00AE_.width == 0 || this.spr_u00AE_.height == 0) {
               this.spr_u00AE_ = null;
            }
         }
   
         if (this.spr_u00AE_ == null) {
            Rectangle var1 = new Rectangle(
               this.spr_u2122__u2013_/* $VF was: spr™– */().spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(),
               this.spr_u2122__u2013_/* $VF was: spr™– */().spr_u3181_(),
               this.spr_u2122__u2013_/* $VF was: spr™– */().spr_u222B__u00AC_/* $VF was: spr∫¬ */(),
               this.spr_u2122__u2013_/* $VF was: spr™– */().spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */()
            );
            var10000 = this;
            ((sprgsfa)this).spr_u2026_ = new java.awt.geom.Rectangle2D.Float(var1.x, var1.y, var1.width, var1.height);
            this.spr_u00AE_ = new Rectangle(
               Math.round(((sprgsfa)this).spr_u2026_.x / this.spr_u2023_ * this.spr_u2026_),
               Math.round(((sprgsfa)this).spr_u2026_.y / this.spr_u2023_ * this.spr_u2026_),
               Math.round(((sprgsfa)this).spr_u2026_.width / this.spr_u2023_ * this.spr_u2026_),
               Math.round(((sprgsfa)this).spr_u2026_.height / this.spr_u2023_ * this.spr_u2026_)
            );
         } else {
            var10000 = this;
            ((sprgsfa)this).spr_u2026_ = new java.awt.geom.Rectangle2D.Float(
               this.spr_u00AE_.x / this.spr_u2026_ * this.spr_u2023_,
               this.spr_u00AE_.y / this.spr_u2026_ * this.spr_u2023_,
               this.spr_u00AE_.width / this.spr_u2026_ * this.spr_u2023_,
               this.spr_u00AE_.height / this.spr_u2026_ * this.spr_u2023_
            );
         }
   
         if (var10000.spr_u2021_ < this.spr_u2031_) {
            int var21 = (this.spr_uFE3B_ > 0 ? 0 : this.spr_uFE3B_) + 1;
            int var2 = (this.spr_uFE3B_ > 0 ? this.spr_uFE3B_ : 0) + 1;
            ArrayList var3 = new ArrayList(this.spr_u2013_.length + 30 - this.spr_u2031_ + this.spr_u2021_);
            if (this.spr_u2021_ == this.spr_u2031_) {
               this.spr_u2021_ += var21;
               int var55 = this.spr_u2031_ += var21;
   
               while (true) {
                  var21--;
                  if (var55 <= 0) {
                     break;
                  }
   
                  var55 = var21;
                  var3.add(new sprotfa());
               }
            }
   
            int var4;
            for (int var56 = var4 = 0; var56 < this.spr_u2021_; var56 = var4) {
               var3.add(this.spr_u2013_[var4++]);
            }
   
            var4 = this.spr_u2021_;
            sprxpfa var5 = new sprxpfa();
            int var10003 = var4++;
            var5.spr_u232C_ = (short)(-var2);
            var3.add(var10003, var5);
            int var6 = this.spr_u00A9_ & 3;
            boolean var7 = (this.spr_u00A9_ & 4) != 0;
            Rectangle var8 = null;
            if (var6 != 1) {
               sprnmfa var67;
               if (var6 == 0) {
                  var67 = new sprnmfa();
                  sprnmfa var36 = var67;
                  int var68 = var4++;
                  var36.spr_u232C_ = 1;
                  var3.add(var68, var36);
                  var8 = this.spr_u00AE_;
               } else {
                  var67 = new sprnmfa();
                  sprnmfa var37 = var67;
                  var67.spr_u232C_ = (short)(var6 == 2 ? 7 : 8);
                  var3.add(var4, var37);
                  var4++;
                  var8 = this.spr_u00AE_;
                  sprmmfa var39 = new sprmmfa();
                  int var69 = var4++;
                  var39.spr_u2031_ = this.spr_u2019_.getSize();
                  var3.add(var69, var39);
                  sprfufa var11 = new sprfufa();
                  int var10001 = var4++;
                  var11.spr_u2031_ = this.spr_u2019_.getLocation();
                  var3.add(var10001, var11);
               }
            } else {
               Rectangle var9 = new Rectangle(
                  (int)(((sprgsfa)this).spr_u2026_.getMinX() * this.spr_u2026_ / this.spr_u2023_ + 0.5),
                  (int)(((sprgsfa)this).spr_u2026_.getMinY() * this.spr_u2026_ / this.spr_u201C_ + 0.5),
                  (int)(((sprgsfa)this).spr_u2026_.getWidth() * this.spr_u2026_ / this.spr_u2023_ + 0.5),
                  (int)(((sprgsfa)this).spr_u2026_.getHeight() * this.spr_u2026_ / this.spr_u201C_ + 0.5)
               );
               double var10 = this.spr_u2023_ / 25.0F;
               double var12 = this.spr_u201C_ / 25.0F;
               int var14 = spr_u2122_[0];
               Rectangle var15 = null;
   
               int var16;
               for (int var57 = var16 = 0; var57 < spr_u2122_.length; var57 = ++var16) {
                  var14 = spr_u2122_[var16];
                  java.awt.geom.Rectangle2D.Float var17;
                  double var18;
                  if (!((var18 = (var17 = sprocga.spr_u2523__u2020__uFEFF__u2014_/* $VF was: spr┣†﻿— */(var9, var14, var10, var12)).getX()) < -32768.0)
                     && !(var18 > 32767.0)
                     && !((var18 = var17.getY()) < -32768.0)
                     && !(var18 > 32767.0)
                     && !((var18 = var17.getWidth()) < -32768.0)
                     && !(var18 > 32767.0)
                     && !((var18 = var17.getHeight()) < -32768.0)
                     && !(var18 > 32767.0)) {
                     var15 = new Rectangle((int)(var17.getX() + 0.5), (int)(var17.getY() + 0.5), (int)(var17.getWidth() + 0.5), (int)(var17.getHeight() + 0.5));
                     break;
                  }
               }
   
               sprnmfa var46 = new sprnmfa();
               int var66 = var4++;
               var46.spr_u232C_ = (short)var14;
               var3.add(var66, var46);
               var8 = var15;
            }
   
            sprmpfa var38 = new sprmpfa();
            int var63 = var4++;
            var38.spr_u232C_ = 0;
            var3.add(var63, var38);
            sprblfa var40;
            sprblfa var58 = var40 = new sprblfa();
            var58.spr_u201D_ = new sprzyfa();
            var58.spr_u201D_.spr_u2122_ = 2;
            var58.spr_u201D_.spr_u2022_ = "Courier";
            var58.spr_u201D_.spr_u2019_ = Math.min(Math.abs(var8.height / 22), Math.abs(var8.width / 30));
            if (var58.spr_u201D_.spr_u2019_ == 0) {
               var40.spr_u201D_.spr_u2019_ = 1;
            }
   
            var40.spr_u201D_.spr_u00AE_ = 1;
            var40.spr_u201D_.spr_u2018_ = 2;
            var40.spr_u201D_.spr_u2026_ = 400;
            var3.add(var4, var40);
            var4++;
            spreqfa var42 = new spreqfa();
            int var10006 = var4++;
            var42.spr_u232C_ = 0;
            var3.add(var10006, var42);
            sprxufa var43 = new sprxufa();
            int var10005 = var4++;
            var43.spr_u232C_ = 30;
            var3.add(var10005, var43);
            spreofa var13 = new spreofa();
            int var10004 = var4++;
            var13.spr_u232C_ = 0;
            var3.add(var10004, var13);
            sprusfa var44 = new sprusfa();
            var10003 = var4++;
            var44.spr_u2031_ = new Color(255, 160, 200, 255);
            var3.add(var10003, var44);
            sprdofa var45 = new sprdofa();
            int var70 = var4++;
            var45.spr_u232C_ = 1;
            var3.add(var70, var45);
            sprhrfa var47 = new sprhrfa();
            var63 = var4++;
            var47.spr_u232C_ = 13;
            var3.add(var63, var47);
            String[] var59 = new String[3];
            boolean var71 = true;
            String[] var48 = var59;
            int var52;
            if ((var52 = Math.min(Math.abs(var8.height / 10), Math.abs(var8.width / 13))) == 0) {
               var52 = 1;
            }
   
            int var19;
            for (int var60 = var19 = 0; var60 < var48.length; var60 = var19) {
               sprkufa var20;
               sprkufa var61 = var20 = new sprkufa();
               var61.spr_u2031_ = new sprrlfa();
               var61.spr_u2031_.spr_u2026_ = var48[var19].getBytes();
               var61.spr_u2031_.spr_u201D_ = new Point((int)Math.round(var8.getCenterX()), var8.y + (var8.height - var48.length * var52) / 2 + var19 * var52);
               var3.add(var4, var20);
               var19++;
               var4++;
            }
   
            int var41;
            for (int var62 = var41 = this.spr_u2031_; var62 < this.spr_u2013_.length; var62 = var41) {
               var3.add(this.spr_u2013_[var41++]);
            }
   
            this.spr_u2031_ = var4;
            sprpofa[] var65 = new sprpofa[var3.size()];
            boolean var74 = true;
            this.spr_u2013_ = var65;
            this.spr_u2013_ = (sprpofa[])var3.toArray(this.spr_u2013_);
         }
      }
}
