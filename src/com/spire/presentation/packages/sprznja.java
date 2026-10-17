package com.spire.presentation.packages;

import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.geom.AffineTransform;
import java.awt.image.BufferedImage;
import java.awt.image.RenderedImage;
import java.io.FileNotFoundException;
import java.io.IOException;
import javax.imageio.ImageWriter;
import javax.imageio.stream.ImageOutputStream;

public final class sprznja extends sprgmja {
   private sprgsfa spr_u2031_;
   private String spr_u201D_;


   public void spr_u251A__u2021__uFEFF__u2014_/* $VF was: spr┚‡﻿— */(Graphics2D graphics2d) {
      this.spr_u2031_.spr_u251A__u2021__uFEFF__u2014_/* $VF was: spr┚‡﻿— */(graphics2d);
   }

   @Override
   public int spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() {
      return this.spr_u2031_.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */();
   }

   public sprjtja spr_u232D__u2517_/* $VF was: spr⌭┗ */() {
      return new sprjtja(this.spr_u2031_);
   }

   public void spr_u25A5__u2339__uFEFF__u2014_/* $VF was: spr▥⌹﻿— */(int i, sprdoa sprdoa, sprfrja sprfrja) {
      if (i != sprdoa.spr_u2539__u2018_/* $VF was: spr┹‘ */()) {
         throw new sprquha(sprzfaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("A\u001aY\u0006QHD\rU\u0007D\f\u0016\u001cO\u0018S"));
      }

      this.spr_u2031_.spr_u222C__u2020__uFEFF__u2014_/* $VF was: spr∬†﻿— */(i, sprdoa, sprfrja.spr_u21A0__u00AC_/* $VF was: spr↠¬ */());
   }

   public void spr_u00AC__u2020__uFEFF__u2014_/* $VF was: spr¬†﻿— */(Graphics2D graphics2d, AffineTransform affinetransform) {
      try {
         this.spr_u2031_.spr_u00AC__u2020__uFEFF__u2014_/* $VF was: spr¬†﻿— */(graphics2d, affinetransform);
      } catch (sprrofa sprrofa) {
         throw new sprquha(sprrofa.getMessage());
      }
   }

   public sprznja(spreen spreen) {
      if (spreen == null) {
         throw new sprquha("stream");
      }

      if (spreen.spr_u2031__u2013_/* $VF was: spr‱– */() == 0L) {
         throw new sprzxia("stream");
      }

      try {
         this.spr_u2031_ = sprgsfa.spr_u252D__u2021__uFEFF__u2014_/* $VF was: spr┭‡﻿— */(spreen.spr_u2541__u2502_/* $VF was: spr╁│ */());
         this.spr_u2586__u2339__uFEFF__u2014_/* $VF was: spr▆⌹﻿— */();
      } catch (sprrofa sprrofa) {
         throw new sprquha(sprrofa.getMessage(), sprrofa);
      }
   }

   public void spr_u2550__u2021__uFEFF__u2014_/* $VF was: spr═‡﻿— */(sprdoa sprdoa) {
      this.spr_u2031_.spr_u2550__u2021__uFEFF__u2014_/* $VF was: spr═‡﻿— */(sprdoa);
   }

   public static sprjtja spr_u2578__u2339__uFEFF__u2014_/* $VF was: spr╸⌹﻿— */(spreen spreen) {
      if (spreen == null) {
         throw new sprdmia();
      }

      try {
         sprgsfa sprgsfa = com.spire.presentation.packages.sprgsfa.spr_u252D__u2021__uFEFF__u2014_/* $VF was: spr┭‡﻿— */(spreen.spr_u2541__u2502_/* $VF was: spr╁│ */());
         return new sprjtja(sprgsfa);
      } catch (sprrofa sprrofa) {
         throw new sprquha(sprrofa.getMessage());
      }
   }

   public sprznja(int i, int j, boolean k, String s) {
      this.spr_u201D_ = s;
      if (k) {
         this.spr_u2031_ = spriqfa.spr_u2533__u2020__uFEFF__u2014_/* $VF was: spr┳†﻿— */(i, j);
         this.spr_u2586__u2339__uFEFF__u2014_/* $VF was: spr▆⌹﻿— */();
      } else {
         throw new sprrdia();
      }
   }

   @Override
   public void spr_u2326__u233A__uFEFF__u2014_/* $VF was: spr⌦⌺﻿— */(ImageOutputStream imageoutputstream, spribga spribga, sprctja sprctja, spreen spreen) {
      if (spribga.spr_u2525__u2506_/* $VF was: spr┥┆ */().spr_u25CF__u2339__uFEFF__u2014_/* $VF was: spr●⌹﻿— */()) {
         throw new sprrdia();
      }

      try {
         RenderedImage renderedimage = this.spr_u2031_.spr_u251C__u2020__uFEFF__u2014_/* $VF was: spr├†﻿— */();
         ImageWriter imagewriter = spribga.spr_u2521__u2046__uFEFF__u2014_/* $VF was: spr┡⁆﻿— */();
         ImageWriter imagewriter1;
         if (!spribga.spr_u2525__u2506_/* $VF was: spr┥┆ */().equals(sprclja.spr_u21A0__u233A__uFEFF__u2014_/* $VF was: spr↠⌺﻿— */())
            && !spribga.spr_u2525__u2506_/* $VF was: spr┥┆ */().equals(sprclja.spr_u2594__u2339__uFEFF__u2014_/* $VF was: spr▔⌹﻿— */())
            && !spribga.spr_u2525__u2506_/* $VF was: spr┥┆ */().equals(sprclja.spr_u06E9__u233A__uFEFF__u2014_/* $VF was: spr۩⌺﻿— */())
            && !spribga.spr_u2525__u2506_/* $VF was: spr┥┆ */().equals(sprclja.spr_u2590__u2339__uFEFF__u2014_/* $VF was: spr▐⌹﻿— */())) {
            imagewriter1 = imagewriter;
            imagewriter.setOutput(imageoutputstream);
         } else {
            imagewriter1 = imagewriter;
            imagewriter.setOutput(spreen);
         }

         imagewriter1.write(renderedimage);
      } catch (IOException ioexception) {
         throw new sprwdda(ioexception.getMessage(), ioexception);
      }
   }

   public sprgsfa spr_u2583__u233A__uFEFF__u2014_/* $VF was: spr▃⌺﻿— */() {
      return this.spr_u2031_;
   }

   public void spr_u2513__u00A9_/* $VF was: spr┓© */() {
      if (this.spr_u201D_ != null) {
         if (this.spr_u2031_.spr_u25A4__u2515_/* $VF was: spr▤┕ */()) {
            spriqfa spriqfa = (spriqfa)this.spr_u2031_;

            try {
               spriqfa.spr_u251D__u250B_/* $VF was: spr┝┋ */(this.spr_u201D_);
            } catch (IOException ioexception) {
               throw new sprwdda(ioexception.getMessage(), ioexception);
            }
         } else {
            spriega spriega = (spriega)this.spr_u2031_;

            try {
               spriega.spr_u251D__u250B_/* $VF was: spr┝┋ */(this.spr_u201D_);
            } catch (IOException ioexception1) {
               throw new sprwdda(ioexception1.getMessage(), ioexception1);
            }
         }
      } else {
         throw new sprquha(
            sprmon.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001f\f+\u0000&\u0007j\u0016%B9\u0003<\u0007j\u000f/\u000f%\u00103B'\u0007>\u0003,\u000b&\u0007d")
         );
      }
   }

   @Override
   public Object spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */() {
      return new sprznja((sprgsfa)this.spr_u2031_.clone());
   }

   public sprznja(String s) {
      if (s == null) {
         throw new sprquha(sprzfaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000e_\u0004S\u0006W\u0005S"));
      }

      try {
         this.spr_u2031_ = sprgsfa.spr_u2505__u2020__uFEFF__u2014_/* $VF was: spr┅†﻿— */(s);
         this.spr_u2586__u2339__uFEFF__u2014_/* $VF was: spr▆⌹﻿— */();
      } catch (sprrofa sprrofa) {
         throw new sprquha(sprrofa.getMessage(), sprrofa);
      } catch (FileNotFoundException filenotfoundexception) {
         throw new sprzxia(filenotfoundexception.getMessage(), filenotfoundexception);
      }
   }

   @Override
   public sprgeja spr_u25A8__u2339__uFEFF__u2014_/* $VF was: spr▨⌹﻿— */(sprtnca<Integer> sprtnca) {
      return new sprgeja(
         this.spr_u2031_.spr_u2553__u251C_/* $VF was: spr╓├ */(), this.spr_u2031_.spr_u2157__u251C_/* $VF was: spr⅗├ */(), this.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), this.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */()
      );
   }

   @Override
   public float spr_u2026__u2513_/* $VF was: spr…┓ */() {
      return this.spr_u2031_.spr_u2026__u2513_/* $VF was: spr…┓ */();
   }

   @Override
   public int spr_u222B__u00AC_/* $VF was: spr∫¬ */() {
      return this.spr_u2031_.spr_u222B__u00AC_/* $VF was: spr∫¬ */();
   }

   @Override
   public Image[] spr_u2524__u233A__uFEFF__u2014_/* $VF was: spr┤⌺﻿— */(Image[] aimage) {
      if (aimage == null) {
         return null;
      }

      Image[] aimage2 = new Image[aimage.length];
      boolean flag = true;
      Image[] aimage1 = aimage2;

      int i;
      for (int j = i = 0; j < aimage1.length; j = i) {
         Image image;
         BufferedImage bufferedimage = (image = aimage[i]) instanceof BufferedImage ? (BufferedImage)image : null;
         if (bufferedimage == null) {
            String s = sprmon.spr_u2156__u201C_/* $VF was: spr⅖“ */("7$\u0011?\u0012:\r8\u0016/\u0006j\u000b'\u0003-\u0007j\u00163\u0012/Bm\u0019z\u001fm");
            Object[] aobject = new Object[1];
            boolean flag1 = true;
            aobject[0] = image.toString();
            throw new sprkyja("src", sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s, aobject));
         }

         int k = i;
         BufferedImage bufferedimage1 = new BufferedImage(
            bufferedimage.getColorModel(), bufferedimage.copyData(null), bufferedimage.isAlphaPremultiplied(), null
         );
         i++;
         aimage1[k] = bufferedimage1;
      }

      return aimage1;
   }

   public sprtca<sprdoa> spr_u2446__u233A__uFEFF__u2014_/* $VF was: spr⑆⌺﻿— */() {
      return new sprcqja(this.spr_u2031_);
   }

   public static sprjtja spr_u322D__u20DF__u233A__uFEFF__u2014_/* $VF was: spr㈭⃟⌺﻿— */(String s) {
      if (s == null) {
         throw new sprkyja();
      }

      try {
         sprgsfa sprgsfa = com.spire.presentation.packages.sprgsfa.spr_u2505__u2020__uFEFF__u2014_/* $VF was: spr┅†﻿— */(s);
         return new sprjtja(sprgsfa);
      } catch (sprrofa sprrofa) {
         throw new sprquha(sprrofa.getMessage());
      } catch (FileNotFoundException filenotfoundexception) {
         throw new sprquha(filenotfoundexception.getMessage());
      }
   }

   @Override
   public float spr_u2544__u250F_/* $VF was: spr╄┏ */() {
      return this.spr_u2031_.spr_u2544__u250F_/* $VF was: spr╄┏ */();
   }

   @Override
   public int spr_u25A1__u233A__uFEFF__u2014_/* $VF was: spr□⌺﻿— */() {
      int i = ((BufferedImage)this.spr_u25A0__u2339__uFEFF__u2014_/* $VF was: spr■⌹﻿— */().spr_u25A4__u251A_/* $VF was: spr▤┚ */()).getColorModel().getPixelSize();
      int j;
      return (
                  j = sprgmja.spr_u2122__u2339__uFEFF__u2014_/* $VF was: spr™⌹﻿— */(
                     ((BufferedImage)this.spr_u21A0__u00AC_/* $VF was: spr↠¬ */().spr_u25A0__u2339__uFEFF__u2014_/* $VF was: spr■⌹﻿— */().spr_u25A4__u251A_/* $VF was: spr▤┚ */()).getType(), i
                  )
               )
               == 0
            && this.spr_u2518__u2517_/* $VF was: spr┘┗ */().equals(sprclja.spr_u2590__u2339__uFEFF__u2014_/* $VF was: spr▐⌹﻿— */())
         ? 2498570
         : j;
   }

   public void spr_u2546__u2021__uFEFF__u2014_/* $VF was: spr╆‡﻿— */(Graphics2D graphics2d) {
      this.spr_u2031_.spr_u2546__u2021__uFEFF__u2014_/* $VF was: spr╆‡﻿— */(graphics2d);
   }

   @Override
   public sprclja spr_u2518__u2517_/* $VF was: spr┘┗ */() {
      return this.spr_u2031_.spr_u25A4__u2515_/* $VF was: spr▤┕ */() ? sprclja.spr_u2155__u233A__uFEFF__u2014_/* $VF was: spr⅕⌺﻿— */() : sprclja.spr_u25D1__u233A__uFEFF__u2014_/* $VF was: spr◑⌺﻿— */();
   }



private /* synthetic */ void spr_u2586__u2339__uFEFF__u2014_() {
        sprauja sprauja2;
        float f;
        sprznja sprznja2;
        float f2;
        sprauja sprauja3 = sprauja.spr_u00AE__u250B_();
        sprclja sprclja2 = this.spr_u2031_.spr_u25A4__u2515_() ? sprclja.spr_u2155__u233A__uFEFF__u2014_() : sprclja.spr_u25D1__u233A__uFEFF__u2014_();
        Image image = (Image)((Object)this.spr_u2031_.spr_u251C__u2020__uFEFF__u2014_());
        if (this.spr_u2031_.spr_u25A4__u2515_()) {
            f2 = ((spriqfa)this.spr_u2031_).spr_u2327__u253A_();
            sprznja2 = this;
        } else {
            f2 = this.spr_u2026__u2513_();
            sprznja2 = this;
        }
        sprznja sprznja3 = this;
        if (sprznja2.spr_u2031_.spr_u25A4__u2515_()) {
            f = ((spriqfa)sprznja3.spr_u2031_).spr_u2327__u253A_();
            sprauja2 = sprauja3;
        } else {
            f = sprznja3.spr_u2544__u250F_();
            sprauja2 = sprauja3;
        }
        sprwmja sprwmja2 = new sprwmja(image, null, sprclja2, f2, f, sprauja2);
        super.spr_u2153__u233A__uFEFF__u2014_(sprwmja2, false);
    }

private /* synthetic */ sprznja(sprgsfa sprgsfa2) {
        sprznja sprznja2 = this;
        sprznja2.spr_u2031_ = sprgsfa2;
        sprznja2.spr_u2586__u2339__uFEFF__u2014_();
    }
}
