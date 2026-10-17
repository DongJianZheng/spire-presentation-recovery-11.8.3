package com.spire.presentation.packages;

import java.awt.Image;
import java.awt.Rectangle;
import java.awt.image.BufferedImage;
import java.awt.image.ColorModel;
import java.awt.image.ImageProducer;
import java.util.Hashtable;
import java.util.Iterator;
import java.awt.image.FilteredImageSource;
import java.util.List;

public final class sprydea {
   private int spr_uFEFF__u2014_;
   private int spr_u00AC_;
   private int spr_uFE3B_;
   private BufferedImage spr_u203B_;
   private ImageProducer spr_u00A7_;
   private sprilea spr_u2046_;
   private int spr_u2122_;
   private List<sprtfa> spr_u2021_;
   private boolean spr_u2022_;
   private int spr_u00AE_ = 0;
   private int spr_u00A9_;
   private ColorModel spr_u2019_;
   private Object spr_u00B6_;
   private int spr_u201C_;
   private final spradea spr_u2018_;
   private ColorModel spr_u2020_;
   private Hashtable<?, ?> spr_u2026_;
   private int spr_u203C_;
   private volatile boolean spr_u201D_;
   private int spr_u2031_;

       public static /* synthetic */ spradea spr_u2516__u2120_(sprydea arg0) {
           return arg0.spr_u2018_;
       }

       public static /* synthetic */ ColorModel spr_u2524__uFEFF__u2014__uFEFF__u2014_(sprydea arg0) {
           return arg0.spr_u2019_;
       }

       public static /* synthetic */ int spr_u2504__u2120_(sprydea arg0) {
           return arg0.spr_u00AE_;
       }

       public static /* synthetic */ ColorModel spr_u252F__u2120_(sprydea arg0, ColorModel arg1) {
           arg0.spr_u2019_ = arg1;
           return arg0.spr_u2019_;
       }

       public static /* synthetic */ int spr_u222B__uFEFF__u2014__uFEFF__u2014_(sprydea arg0, int arg1) {
           arg0.spr_uFEFF__u2014_ = arg1;
           return arg0.spr_uFEFF__u2014_;
       }

       public static /* synthetic */ int spr_u250E__u2120_(sprydea arg0) {
           return arg0.spr_u203C_;
       }

       public static /* synthetic */ int spr_u2521__uFEFF__u2014__uFEFF__u2014_(sprydea arg0) {
           return arg0.spr_uFEFF__u2014_;
       }

       public static /* synthetic */ boolean spr_u00A7__uFEFF__u2014__uFEFF__u2014_(sprydea arg0, boolean arg1) {
           arg0.spr_u201D_ = arg1;
           return arg0.spr_u201D_;
       }

       public static /* synthetic */ Hashtable spr_u2532__u2120_(sprydea arg0, Hashtable arg1) {
           arg0.spr_u2026_ = arg1;
           return arg0.spr_u2026_;
       }

       public static /* synthetic */ boolean spr_u2542__uFEFF__u2014__uFEFF__u2014_(sprydea arg0) {
           return arg0.spr_u2022_;
       }

       public static /* synthetic */ int spr_u2507__u2120_(sprydea arg0) {
           return arg0.spr_uFE3B_;
       }

       public static /* synthetic */ short[] spr_u2591__u2120_(int[] arg0) {
           return sprydea.spr_u2102__u2120_(arg0);
       }

       public static /* synthetic */ ImageProducer spr_u2326__uFEFF__u2014__uFEFF__u2014_(sprydea arg0) {
           return arg0.spr_u00A7_;
       }

       public static /* synthetic */ int spr_uFEFF__u2014__uFEFF__u2014__uFEFF__u2014_(sprydea arg0) {
           return arg0.spr_u2031_;
       }

       public static /* synthetic */ Object spr_u252B__u2120_(sprydea arg0) {
           return arg0.spr_u00B6_;
       }

       public static /* synthetic */ sprilea spr_u2527__u2120_(sprydea arg0, sprilea arg1) {
           arg0.spr_u2046_ = arg1;
           return arg0.spr_u2046_;
       }

       private static /* synthetic */ short[] spr_u2102__u2120_(int[] arg0) {
           int n;
           short[] sArray = new short[arg0.length];
           int n2 = n = 0;
           while (n2 < sArray.length) {
               int n3 = n++;
               sArray[n3] = (short)(arg0[n3] & 0xFFFF);
               n2 = n;
           }
           return sArray;
       }

       public static /* synthetic */ int spr_u2555__u2120_(sprydea arg0) {
           return arg0.spr_u00A9_;
       }

       public static /* synthetic */ void spr_u251A__u2120_(sprydea arg0, int arg1) {
           arg0.spr_u2510__u2120_(arg1);
       }


   public static int spr_u2535__u2120_(sprydea owner, int value) { owner.spr_u203C_ = value; return owner.spr_u203C_; }
   public static int spr_u2516__uFEFF__u2014__uFEFF__u2014_(sprydea owner, int value) { owner.spr_u00A9_ = value; return owner.spr_u00A9_; }
   public static Object spr_u253C__uFEFF__u2014__uFEFF__u2014_(sprydea owner, Object value) { owner.spr_u00B6_ = value; return owner.spr_u00B6_; }
   public static int spr_u258D__u2120_(sprydea owner, int value) { owner.spr_u2031_ = value; return owner.spr_u2031_; }

   public void spr_u215D__u2122_/* $VF was: spr⅝™ */() {
      this.spr_u2522__u2120_/* $VF was: spr┢℠ */();
      this.spr_u203B_ = null;
      this.spr_u2020_ = null;
   }

   public void spr_u2557__u2120_/* $VF was: spr╗℠ */(Rectangle rectangle) {
      if (this.spr_u00AE_ != rectangle.x || this.spr_uFE3B_ != rectangle.y || this.spr_u203C_ != rectangle.width || this.spr_u00A9_ != rectangle.height) {
         this.spr_u215D__u2122_/* $VF was: spr⅝™ */();
      }

      this.spr_u00AE_ = rectangle.x;
      this.spr_uFE3B_ = rectangle.y;
      this.spr_u203C_ = rectangle.width;
      this.spr_u00A9_ = rectangle.height;
   }

   public void spr_u2109__u00AE_/* $VF was: spr℉® */() {
      this.spr_u2018_.imageComplete(4);
   }

   public sprydea(Image image) {
      this(image != null ? image.getSource() : null);
   }

   public sprydea(ImageProducer imageproducer) {
      this.spr_uFE3B_ = 0;
      this.spr_u203C_ = -1;
      this.spr_u00A9_ = -1;
      this.spr_u00AC_ = 1;
      this.spr_u201C_ = 1;
      this.spr_u2018_ = new spradea(this, null);
      sprdhea.spr_u2042__u2121_/* $VF was: spr⁂℡ */(imageproducer, "source");
      this.spr_u00A7_ = imageproducer;
   }


   private void spr_u2510__u2120_(int value) {
      if (this.spr_u2021_ != null) {
         int progress = 100 * value / this.spr_u00A9_;
         if (progress > this.spr_u2122_) {
            this.spr_u2122_ = progress;
            Iterator<sprtfa> iterator = this.spr_u2021_.iterator();
            while (iterator.hasNext()) iterator.next().spr_u258E__u2018_(this, progress);
         }
      }
   }

   private void spr_u2522__u2120_() {
      this.spr_u2019_ = null;
      this.spr_u00B6_ = null;
      this.spr_u2026_ = null;
   }

   private void spr_u2515__uFEFF__u2014__uFEFF__u2014_() { this.spr_u2020_ = this.spr_u2019_; }

   private void spr_u25A5__u2120_() {
      if (this.spr_u203C_ > 0 && this.spr_u00A9_ > 0) {
         if (this.spr_u2019_ != null && this.spr_u00B6_ != null) {
            java.awt.image.WritableRaster raster = sprcjea.spr_u2531__uFEFF__u2014__uFEFF__u2014_(this.spr_u203C_, this.spr_u00A9_, this.spr_u00B6_, this.spr_u2019_);
            this.spr_u203B_ = new BufferedImage(this.spr_u2019_, raster, this.spr_u2019_.isAlphaPremultiplied(), this.spr_u2026_);
         } else {
            this.spr_u203B_ = sprcjea.spr_u2019__uFEFF__u2014__uFEFF__u2014_(this.spr_u203C_, this.spr_u00A9_, null);
         }
      }
      if (this.spr_u203B_ == null) throw new sprilea(sprshl.spr_u2156__u201C_("\r\u0019;\u001a*V \u0019:V-\u0004+\u0017:\u0013n4;\u0010(\u0013<\u0013*?#\u0017)\u0013"));
   }

   private synchronized void spr_u322E__u20DE__u2120_(boolean arg0) {
      if (this.spr_u201D_ || this.spr_u203B_ != null || (arg0 && this.spr_u2019_ != null)) return;
      if (!arg0 && (this.spr_u00AC_ > 1 || this.spr_u201C_ > 1)) {
         if (this.spr_u203C_ > 0 && this.spr_u00A9_ > 0) {
            this.spr_u203C_ = (this.spr_u203C_ + this.spr_u00AC_ - 1) / this.spr_u00AC_;
            this.spr_u00A9_ = (this.spr_u00A9_ + this.spr_u201C_ - 1) / this.spr_u201C_;
            this.spr_u00AE_ = (this.spr_u00AE_ + this.spr_u00AC_ - 1) / this.spr_u00AC_;
            this.spr_uFE3B_ = (this.spr_uFE3B_ + this.spr_u201C_ - 1) / this.spr_u201C_;
         }
         this.spr_u00A7_ = new FilteredImageSource(this.spr_u00A7_, new sprxgea(this.spr_u00AC_, this.spr_u201C_));
      }
      this.spr_u201D_ = true;
      this.spr_u2022_ = arg0;
      this.spr_u00A7_.startProduction(this.spr_u2018_);
      while (this.spr_u201D_) {
         try { this.wait(200L); }
         catch (InterruptedException interrupted) {
            throw new sprilea(new StringBuilder().insert(0, sprbtm.spr_u2156__u201C_("\u001d\b5\u00021E7\n:\u00131\u0017'\f;\u000bt\u00046\n&\u00111\u0001nE")).append(interrupted.getMessage()).toString(), interrupted);
         }
      }
      try {
         if (this.spr_u2046_ != null) throw new sprilea(new StringBuilder().insert(0, sprshl.spr_u2156__u201C_("?#\u0017)\u0013n\u0015!\u00188\u0013<\u0005'\u0019 V(\u0017'\u001a+\u0012tV")).append(this.spr_u2046_.getMessage()).toString(), this.spr_u2046_);
         if (arg0) this.spr_u2515__uFEFF__u2014__uFEFF__u2014_(); else this.spr_u25A5__u2120_();
      } catch (Throwable failure) {
         this.spr_u2522__u2120_();
         throw failure;
      }
      this.spr_u2522__u2120_();
   }

   public BufferedImage spr_u2158__u2120_/* $VF was: spr⅘℠ */() throws sprilea {
      this.spr_u322E__u20DE__u2120_/* $VF was: spr㈮⃞℠ */(false);
      return this.spr_u203B_;
   }

   public void spr_u2529__u2120_/* $VF was: spr┩℠ */(int i, int j) {
      if (this.spr_u00AC_ != i || this.spr_u201C_ != j) {
         this.spr_u215D__u2122_/* $VF was: spr⅝™ */();
      }

      if (i > 1) {
         this.spr_u00AC_ = i;
      }

      if (j > 1) {
         this.spr_u201C_ = j;
      }
   }
}
