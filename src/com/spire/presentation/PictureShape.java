package com.spire.presentation;

import com.spire.presentation.collections.ImageTransformEffectCollection;
import com.spire.presentation.drawing.IImageData;
import com.spire.presentation.drawing.ImageTransformOperationEx;
import com.spire.presentation.drawing.PictureDataEx;
import com.spire.presentation.packages.spraeca;
import com.spire.presentation.packages.sprbyaa;
import com.spire.presentation.packages.sprcho;
import com.spire.presentation.packages.sprcsaa;
import com.spire.presentation.packages.sprdoaa;
import com.spire.presentation.packages.spredz;
import com.spire.presentation.packages.spresca;
import com.spire.presentation.packages.sprfrja;
import com.spire.presentation.packages.sprgmja;
import com.spire.presentation.packages.sprhfr;
import com.spire.presentation.packages.sprjil;
import com.spire.presentation.packages.sprlfja;
import com.spire.presentation.packages.sprmrn;
import com.spire.presentation.packages.sprodr;
import com.spire.presentation.packages.sprovja;
import com.spire.presentation.packages.sprpcz;
import com.spire.presentation.packages.sprpdja;
import com.spire.presentation.packages.sprphja;
import com.spire.presentation.packages.sprqgp;
import com.spire.presentation.packages.sprraia;
import com.spire.presentation.packages.sprrar;
import com.spire.presentation.packages.sprrgga;
import com.spire.presentation.packages.sprrxg;
import com.spire.presentation.packages.sprson;
import com.spire.presentation.packages.sprsuja;
import com.spire.presentation.packages.spruzaa;
import com.spire.presentation.packages.sprvkja;
import com.spire.presentation.packages.spryfz;
import com.spire.presentation.packages.sprzyaa;
import java.lang.reflect.InvocationTargetException;
import java.util.Iterator;

public class PictureShape implements ISlideComponent {
   public String spr_u2018_;
   private ISlideComponent spr_u2020_;
   public spryfz spr_u2026_;
   private static final String spr_u203C_ = "http://schemas.openxmlformats.org/officeDocument/2006/relationships/image";
   public spryfz spr_u201D_ = null;
   private ImageTransformEffectCollection spr_u2031_;

   @Override
   public ActiveSlide getSlide() {
      try {
         return this.spr_u2020_.getSlide();
      } catch (Exception exception) {
         exception.printStackTrace();
         return null;
      }
   }

   public float getContrast() {
      return this.spr_u2031_ != null && this.spr_u2031_.spr_u2020_.size() >= 3 ? ((sprbyaa)this.spr_u2031_.spr_u2020_.get(2)).spr_u322D__u20DF__u2508_/* $VF was: spr㈭⃟┈ */() : 0.0F;
   }

   public int getTransparency() {
      if (this.spr_u2031_.spr_u2020_ != null) {
         Iterator iterator = this.spr_u2031_.spr_u2020_.iterator();

         while (iterator.hasNext()) {
            ImageTransformOperationEx a;
            sprdoaa ax;
            if ((a = (ImageTransformOperationEx)iterator.next()) instanceof sprdoaa && (ax = (sprdoaa)a).spr_u2159__u00B6_/* $VF was: spr⅙¶ */() != Float.NaN) {
               return (int)(100.0F - ax.spr_u2159__u00B6_/* $VF was: spr⅙¶ */());
            }
         }
      }

      return 0;
   }

   public void spr_u2158__u2155_/* $VF was: spr⅘⅕ */(PictureShape pictureshape1) {
      this.spr_u2018_ = pictureshape1.spr_u2018_;
      this.spr_u2026_ = pictureshape1.spr_u2026_;
      this.spr_u2031_.clear();
      Iterator a;
      Iterator iterator1 = a = pictureshape1.spr_u2031_.iterator();

      while (iterator1.hasNext()) {
         ImageTransformOperationEx ax = (ImageTransformOperationEx)a.next();
         iterator1 = a;
         this.spr_u2031_.add(ax);
      }
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   public void spr_u251C__u3020_/* $VF was: spr├〠 */(sprhfr sprhfr, String s) {
      String s1 = "http://schemas.openxmlformats.org/drawingml/2006/main";

      PictureShape pictureshape1;
      label64: {
         try {
            sprhfr = sprhfr.spr_u21AE__u253B_/* $VF was: spr↮┻ */(s, s, s1);
         } catch (IllegalAccessException illegalaccessexception2) {
            pictureshape1 = this;
            illegalaccessexception2.printStackTrace();
            break label64;
         } catch (InstantiationException instantiationexception2) {
            pictureshape1 = this;
            instantiationexception2.printStackTrace();
            break label64;
         } catch (InvocationTargetException invocationtargetexception2) {
            pictureshape1 = this;
            invocationtargetexception2.printStackTrace();
            break label64;
         }

         pictureshape1 = this;
      }

      if (pictureshape1.spr_u2026_ != null) {
         if (sprhfr.spr_u2326__u253B_/* $VF was: spr⌦┻ */().spr_u322F__u20E0__u253B_/* $VF was: spr㈯⃠┻ */() == null) {
            sprhfr.spr_u2326__u253B_/* $VF was: spr⌦┻ */().spr_u2328__u253B_/* $VF was: spr⌨┻ */(new sprpcz());
         }

         spredz a = sprhfr.spr_u2326__u253B_/* $VF was: spr⌦┻ */()
            .spr_u322F__u20E0__u253B_/* $VF was: spr㈯⃠┻ */()
            .spr_u2533__u2590_/* $VF was: spr┳▐ */("http://schemas.openxmlformats.org/officeDocument/2006/relationships/image", this.spr_u2026_.spr_u2018_);
         sprhfr.spr_u250F__u253B_/* $VF was: spr┏┻ */("embed", "http://schemas.openxmlformats.org/officeDocument/2006/relationships", a.spr_u2539__u2018_/* $VF was: spr┹‘ */());
         pictureshape1 = this;
      } else if (this.spr_u2018_ != null && this.spr_u2018_.length() > 0) {
         spredz spredz = sprhfr.spr_u2326__u253B_/* $VF was: spr⌦┻ */()
            .spr_u322F__u20E0__u253B_/* $VF was: spr㈯⃠┻ */()
            .spr_u2109__u258F_/* $VF was: spr℉▏ */("http://schemas.openxmlformats.org/officeDocument/2006/relationships/image", this.spr_u2018_, TriState.TRUE);
         sprhfr.spr_u250F__u253B_/* $VF was: spr┏┻ */("link", "http://schemas.openxmlformats.org/officeDocument/2006/relationships", spredz.spr_u2539__u2018_/* $VF was: spr┹‘ */());
         pictureshape1 = this;
      } else {
         spredz spredz = null;

         try {
            if ((
                  spredz = sprhfr.spr_u2326__u253B_/* $VF was: spr⌦┻ */()
                     .spr_u322F__u20E0__u253B_/* $VF was: spr㈯⃠┻ */()
                     .spr_u2533__u2590_/* $VF was: spr┳▐ */(
                        "http://schemas.openxmlformats.org/officeDocument/2006/relationships/image",
                        this.getPresentation().spr_u2547__u2154_/* $VF was: spr╇⅔ */().spr_u251C__u2155_/* $VF was: spr├⅕ */().spr_u2157__u3004_/* $VF was: spr⅗〄 */().spr_u2020_.spr_u2018_
                     )
               )
               == null) {
               spredz = spredz;
            }
         } catch (Exception exception) {
            exception.printStackTrace();
         }

         sprhfr.spr_u250F__u253B_/* $VF was: spr┏┻ */("embed", "http://schemas.openxmlformats.org/officeDocument/2006/relationships", spredz.spr_u2539__u2018_/* $VF was: spr┹‘ */());

         pictureshape1 = this;
      }

      try {
         pictureshape1.spr_u2031_.spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr);
         if (this.spr_u201D_ != null) {
            sprhfr sprhfrx;
            (sprhfrx = sprhfr.spr_u25A1__u253B_/* $VF was: spr□┻ */("extLst", sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */())
                  .spr_u25A1__u253B_/* $VF was: spr□┻ */("ext", sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */()))
               .spr_uFE3C__u253B_/* $VF was: spr︼┻ */(
                  "uri", sprjil.spr_u2156__u201C_/* $VF was: spr⅖“ */("d\u000e)s^t*\u0003.\u001a(u(v2\u0003,s,\u001a'u(\u000e2\u0004(s)\u0004,u'\u0003)q.J")
               );
            sprhfr ax = new sprhfr("asvg", "svgBlip", "http://schemas.microsoft.com/office/drawing/2016/SVG/main", sprhfr.spr_u2326__u253B_/* $VF was: spr⌦┻ */());
            spredz axx = sprhfr.spr_u2326__u253B_/* $VF was: spr⌦┻ */()
               .spr_u322F__u20E0__u253B_/* $VF was: spr㈯⃠┻ */()
               .spr_u2533__u2590_/* $VF was: spr┳▐ */("http://schemas.openxmlformats.org/officeDocument/2006/relationships/image", this.spr_u201D_.spr_u2018_);
            sprhfrx.spr_u2554__u253B_/* $VF was: spr╔┻ */(ax);
            ax.spr_u250F__u253B_/* $VF was: spr┏┻ */("embed", "http://schemas.openxmlformats.org/officeDocument/2006/relationships", axx.spr_u2539__u2018_/* $VF was: spr┹‘ */());
            return;
         }
      } catch (IllegalAccessException illegalaccessexception) {
         illegalaccessexception.printStackTrace();
         return;
      } catch (InstantiationException instantiationexception) {
         instantiationexception.printStackTrace();
         return;
      } catch (InvocationTargetException invocationtargetexception) {
         invocationtargetexception.printStackTrace();
      }
   }

   public void setEmbedImage(IImageData iimagedata) throws DocumentEditException {
      if (iimagedata == null) {
         this.spr_u2026_ = null;
      } else {
         try {
            if (spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(iimagedata, sprrar.class).spr_u2031_ != this.getPresentation().spr_u2547__u2154_/* $VF was: spr╇⅔ */()) {
               throw new DocumentEditException(sprrxg.spr_u2156__u201C_/* $VF was: spr⅖“ */("t6\\<X{S4I{_>Q4S<\u001d,T/U{M)X(X5I:I2R5\u0013"));
            }
         } catch (Exception exception) {
            exception.printStackTrace();
         }

         this.spr_u2026_ = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(iimagedata, sprrar.class).spr_u2020_;
      }
   }

   public spruzaa spr_u2159__u2155_/* $VF was: spr⅙⅕ */(sprqgp sprqgp, sprphja sprphja, spraeca spraeca, ActiveSlide activeslide, sprodr sprodr) throws Exception {
      spruzaa spruzaa = this.spr_u258F__u2156_/* $VF was: spr▏⅖ */(spraeca, activeslide, sprodr);
      if (spraeca != null && !Float.isInfinite(spraeca.spr_u2120__u2153_/* $VF was: spr℠⅓ */())) {
         float f = Float.POSITIVE_INFINITY;
         float f1 = Float.POSITIVE_INFINITY;
         if (sprqgp != null) {
            sprsuja[] asprsuja1 = new sprsuja[2];
            boolean flag = true;
            sprsuja[] a = asprsuja1;
            boolean flag2 = false;
            a[0] = new sprsuja(1.0F, 0.0F);
            a[1] = new sprsuja(0.0F, 1.0F);
            sprcsaa.spr_u258E__u25A5_/* $VF was: spr▎▥ */(sprqgp, a);
            f = (float)(
               spraeca.spr_u2120__u2153_/* $VF was: spr℠⅓ */()
                  / Math.sqrt(a[0].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() * a[0].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + a[0].spr_u3181_() * a[0].spr_u3181_())
            );
            f1 = (float)(
               spraeca.spr_u2120__u2153_/* $VF was: spr℠⅓ */()
                  / Math.sqrt(a[1].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() * a[1].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + a[1].spr_u3181_() * a[1].spr_u3181_())
            );
         } else {
            f = f1 = spraeca.spr_u2120__u2153_/* $VF was: spr℠⅓ */();
         }

         int l = 1;
         float a = sprphja.spr_u222B__u00AC_/* $VF was: spr∫¬ */() * f / 72.0F * 2.0F;
         float ax;
         if ((ax = sprphja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() * f1 / 72.0F * 2.0F) <= 0.0F) {
            ax = 1.0F;
         }

         if (a <= 0.0F) {
            a = 1.0F;
         }

         if (spraeca != null && spraeca.spr_u2510__u25A1_/* $VF was: spr┐□ */() != null && spraeca.spr_u2510__u25A1_/* $VF was: spr┐□ */().spr_u00A9_ == FileFormat.spr_u201D_) {
            a *= 2.0F;
            ax *= 2.0F;
         }

         for (spruzaa spruzaax = spruzaa; (float)spruzaax.spr_u222B__u00AC_/* $VF was: spr∫¬ */() / l > a; spruzaax = spruzaa) {
            l *= 2;
         }

         int i = 1;

         for (spruzaa spruzaax = spruzaa; (float)spruzaax.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() / i > ax; spruzaax = spruzaa) {
            i *= 2;
         }

         int i1;
         if (l == 2 * i) {
            i1 = l = i;
         } else {
            if (i == 2 * l) {
               i = l;
            }

            i1 = l;
         }

         if (i1 == 1 && i == 1) {
            return spruzaa;
         }

         String s1 = sprjil.spr_u2156__u201C_/* $VF was: spr⅖“ */("L/J@DwEvYtL.J@L-J");
         Object[] aobject = new Object[3];
         boolean flag1 = true;
         aobject[0] = spruzaa.spr_u2539__u2531_/* $VF was: spr┹┱ */();
         aobject[1] = l;
         aobject[2] = i;
         String s = sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s1, aobject);
         spruzaa axx;
         if ((axx = spraeca.spr_uFE3C__u2154_/* $VF was: spr︼⅔ */(s)) == null) {
            sprgmja sprgmja = spruzaa.spr_u2523__u00A7_/* $VF was: spr┣§ */();
            sprlfja sprlfja = new sprlfja(
               (int)sprrgga.spr_u2328__u203B__uFEFF__u2014_/* $VF was: spr⌨※﻿— */((float)sprgmja.spr_u222B__u00AC_/* $VF was: spr∫¬ */() / l),
               (int)sprrgga.spr_u2328__u203B__uFEFF__u2014_/* $VF was: spr⌨※﻿— */((float)sprgmja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() / i)
            );

            label162: {
               label161: {
                  try {
                     axx = new spruzaa(sprzyaa.spr_u2247__u25A5_/* $VF was: spr≇▥ */(sprgmja, sprlfja), s);
                     break label161;
                  } catch (Exception exception) {
                     double axxx = sprlfja.spr_u222B__u00AC_/* $VF was: spr∫¬ */();
                     double d1 = sprlfja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */();
                     int j = (int)(axxx * 0.75) > 0 ? (int)(axxx * 0.75) : 1;
                     int k = (int)(d1 * 0.75) > 0 ? (int)(d1 * 0.75) : 1;
                     sprson sprson = new sprson(new sprsuja(0.0F, 0.0F), new sprphja(j, k), spruzaa.spr_u257B__u2476_/* $VF was: spr╻⑶ */());
                     sprvkja sprvkjax;
                     int j1;
                     double d2;
                     if ((int)axxx > 0) {
                        j1 = (int)axxx;
                        d2 = d1;
                     } else {
                        j1 = 1;
                        d2 = d1;
                     }

                     sprvkjax = new sprvkja(j1, (int)d2 > 0 ? (int)d1 : 1, 2498570);
                     
                     sprmrn axxxx;
                     if ((axxxx = sprson.spr_u258F__u2509_/* $VF was: spr▏┉ */()) == null) {
                        axxxx = new sprmrn();
                     }

                     sprfrja transform = sprfrja.spr_u222C__u2339__uFEFF__u2014_/* $VF was: spr∬⌹﻿— */(sprvkjax);
                     new sprcho().spr_u222B__u2519_/* $VF was: spr∫┙ */(axxxx, transform);
                     transform.spr_u222D__u00AE_/* $VF was: spr∭® */();
                     axx = new spruzaa(sprvkjax, s);
                  } finally {
                     ;
                  }

                  spraeca = spraeca;
                  break label162;
               }

               spraeca = spraeca;
            }

            spraeca.spr_u3020__u2153_/* $VF was: spr〠⅓ */(s, axx);
         }

         return axx;
      } else {
         return spruzaa;
      }
   }

   public IImageData getEmbedImage() {
      return this.spr_u2026_ != null ? (sprrar)this.spr_u2026_.spr_u201D_ : null;
   }

   public spruzaa spr_u258F__u2156_/* $VF was: spr▏⅖ */(spraeca spraeca, ActiveSlide activeslide, sprodr sprodr) throws Exception {
      spruzaa spruzaa = null;
      IImageData a = this.getEmbedImage();
      String ax = this.spr_u2031__u2156_/* $VF was: spr‱⅖ */().spr_u233E__u253A_/* $VF was: spr⌾┺ */(activeslide, sprodr);
      String axx = this.getUrl();
      String s;
      if (this.getEmbedImage() != null) {
         s = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(a, sprrar.class).spr_u25D1__u2539_/* $VF was: spr◑┹ */() + ':' + ax;
      } else if (this.getUrl() != null) {
         s = new StringBuilder().insert(0, axx).append(':').append(ax).toString();
      } else {
         s = new StringBuilder().insert(0, this.spr_u201D_.spr_u2018_).append(':').append(ax).toString();
      }

      float f = 3000000.0F;
      if (spraeca != null) {
         spruzaa = spraeca.spr_uFE3C__u2154_/* $VF was: spr︼⅔ */(s);
         f = spraeca.spr_u2529__u2153_/* $VF was: spr┩⅓ */();
      }

      if (spruzaa != null) {
         spruzaa.spr_u2155__u322E__u20DE_/* $VF was: spr⅕㈮⃞ */(s);
         return spruzaa;
      }

      if (this.getEmbedImage() != null && !this.getEmbedImage().getContentType().equals("image/svg+xml")) {
         spruzaa = new spruzaa(this.getEmbedImage().getData(), s);
      } else if (this.getUrl() != null) {
         spruzaa = new spruzaa(sprgmja.spr_u222E__u2507_/* $VF was: spr∮┇ */(this.getUrl()), s);
      } else {
         sprpdja axxx;
         sprpdja sprpdjax = axxx = sprzyaa.spr_u2504__u25A4_/* $VF was: spr┄▤ */(this.spr_u201D_.spr_u2026_);
         spruzaa spruzaax;
         if (sprpdjax == null) {
            spruzaax = new spruzaa(sprzyaa.spr_u2042__u25A4_/* $VF was: spr⁂▤ */(16, 16), sprrxg.spr_u2156__u201C_/* $VF was: spr⅖“ */("Y.P6D"));
            spruzaa = spruzaax;
            sprpdjax = axxx;
         } else {
            spruzaax = new spruzaa(axxx.spr_u2584__u222B_/* $VF was: spr▄∫ */(), s);
            spruzaa = spruzaax;
            sprpdjax = axxx;
         }

         sprpdjax.dispose();
      }

      boolean j = false;
      if (spraeca != null && (j = spraeca.spr_u215A__u2153_/* $VF was: spr⅚⅓ */()) && spruzaa.spr_u25A7__u322D__u20DF_/* $VF was: spr▧㈭⃟ */()) {
         j = j && spraeca.spr_u222D__u2154_/* $VF was: spr∭⅔ */();
      }

      boolean i = this.getPresentation() != null
            && this.getPresentation().getSaveToImageOption() != null
            && this.getPresentation().getSaveToImageOption().isHighQuality();
      if (spruzaa.spr_u222B__u322D__u20DF_/* $VF was: spr∫㈭⃟ */(i) != null && (this.spr_u2031__u2156_/* $VF was: spr‱⅖ */().getCount() != 0 || j)) {
         sprlfja sprlfja = spruzaa.spr_u2523__u00A7_/* $VF was: spr┣§ */().spr_u252F__u2013_/* $VF was: spr┯– */();
         boolean axxx = false;
         if (spruzaa.spr_u25A7__u322D__u20DF_/* $VF was: spr▧㈭⃟ */()) {
            if ((float)sprlfja.spr_u222B__u00AC_/* $VF was: spr∫¬ */() * sprlfja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() > f) {
               axxx = true;
               float f1 = (float)Math.sqrt(f / sprlfja.spr_u222B__u00AC_/* $VF was: spr∫¬ */() / sprlfja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */());
               if ((sprlfja = new sprlfja(
                        (int)sprrgga.spr_u2328__u203B__uFEFF__u2014_/* $VF was: spr⌨※﻿— */(sprlfja.spr_u222B__u00AC_/* $VF was: spr∫¬ */() * f1),
                        (int)sprrgga.spr_u2328__u203B__uFEFF__u2014_/* $VF was: spr⌨※﻿— */(sprlfja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() * f1)
                     ))
                     .spr_u222B__u00AC_/* $VF was: spr∫¬ */()
                  < 1) {
                  sprlfja.spr_u2504__u00A7_/* $VF was: spr┄§ */(1);
               }

               if (sprlfja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() < 1) {
                  sprlfja.spr_u2519__u00A7_/* $VF was: spr┙§ */(1);
               }
            } else {
               sprlfja.spr_u2504__u00A7_/* $VF was: spr┄§ */(sprlfja.spr_u222B__u00AC_/* $VF was: spr∫¬ */() * 10);
               sprlfja.spr_u2519__u00A7_/* $VF was: spr┙§ */(sprlfja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() * 10);
               if ((float)sprlfja.spr_u222B__u00AC_/* $VF was: spr∫¬ */() * sprlfja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() > f) {
                  axxx = true;
                  float f2 = (float)Math.sqrt(f / sprlfja.spr_u222B__u00AC_/* $VF was: spr∫¬ */() / sprlfja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */());
                  if ((sprlfja = new sprlfja((int)(sprlfja.spr_u222B__u00AC_/* $VF was: spr∫¬ */() * f2), (int)(sprlfja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() * f2)))
                        .spr_u222B__u00AC_/* $VF was: spr∫¬ */()
                     < 1) {
                     sprlfja.spr_u2504__u00A7_/* $VF was: spr┄§ */(1);
                  }

                  if (sprlfja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() < 1) {
                     sprlfja.spr_u2519__u00A7_/* $VF was: spr┙§ */(1);
                  }
               }
            }
         }

         sprvkja sprvkja = new sprvkja(spruzaa.spr_u2523__u00A7_/* $VF was: spr┣§ */(), sprlfja.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), sprlfja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */());
         sprvkja.spr_u215F__u2517_/* $VF was: spr⅟┗ */(spruzaa.spr_u2026__u2513_/* $VF was: spr…┓ */(), spruzaa.spr_u2026__u2513_/* $VF was: spr…┓ */());
         if (axxx) {
            sprvkja.spr_u215F__u2517_/* $VF was: spr⅟┗ */(
               spruzaa.spr_u2523__u00A7_/* $VF was: spr┣§ */().spr_u2026__u2513_/* $VF was: spr…┓ */()
                  * sprvkja.spr_u222B__u00AC_/* $VF was: spr∫¬ */()
                  / spruzaa.spr_u2523__u00A7_/* $VF was: spr┣§ */().spr_u222B__u00AC_/* $VF was: spr∫¬ */(),
               spruzaa.spr_u2523__u00A7_/* $VF was: spr┣§ */().spr_u2544__u250F_/* $VF was: spr╄┏ */()
                  * sprvkja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */()
                  / spruzaa.spr_u2523__u00A7_/* $VF was: spr┣§ */().spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */()
            );
         }

         spruzaa = new spruzaa(this.spr_u2031__u2156_/* $VF was: spr‱⅖ */().spr_u00AE__u3020_/* $VF was: spr®〠 */(activeslide, sprodr, sprvkja, j), s);
      }

      if (spraeca != null) {
         spraeca.spr_u3020__u2153_/* $VF was: spr〠⅓ */(s, spruzaa);
      }

      return spruzaa;
   }

   public ImageTransformEffectCollection spr_u2031__u2156_/* $VF was: spr‱⅖ */() {
      return this.spr_u2031_;
   }

   public void setUrl(String s) {
      if ((this.spr_u2018_ = s) != null && s.length() == 0) {
         this.spr_u2018_ = null;
      }
   }

   public void spr_u2502__u2156_/* $VF was: spr│⅖ */(PictureDataEx picturedataex) {
      if (picturedataex != null) {
         this.spr_u2026_ = picturedataex.spr_u2031_;
         this.spr_u2018_ = picturedataex.getUrl();
         this.spr_u2031_.clear();

         try {
            for (Object operation : picturedataex.getImageTransform()) {
               this.spr_u2031_.add((ImageTransformOperationEx)operation);
            }
         } catch (ClassCastException classcastexception) {
         }
      }
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   public void spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr sprhfr) {
      String a;
      PictureShape pictureshape1;
      if ((a = sprhfr.spr_u258A__u253B_/* $VF was: spr▊┻ */("embed", "http://schemas.openxmlformats.org/officeDocument/2006/relationships", null)) != null
         && a.length() > 0
         && sprhfr.spr_u2326__u253B_/* $VF was: spr⌦┻ */().spr_u322F__u20E0__u253B_/* $VF was: spr㈯⃠┻ */().spr_u2018_.size() > 0) {
         a = sprhfr.spr_u2326__u253B_/* $VF was: spr⌦┻ */().spr_u322F__u20E0__u253B_/* $VF was: spr㈯⃠┻ */().spr_u251A_/* $VF was: spr┚ */(a).spr_u2504__u21C7_/* $VF was: spr┄⇇ */();
         pictureshape1 = this;
         this.spr_u2026_ = sprhfr.spr_u2326__u253B_/* $VF was: spr⌦┻ */().spr_u2046_.spr_u257B__u2591_/* $VF was: spr╻░ */(a);
      } else {
         pictureshape1 = this;
         this.spr_u2026_ = null;
      }

      pictureshape1.spr_u2018_ = sprhfr.spr_u258A__u253B_/* $VF was: spr▊┻ */("link", "http://schemas.openxmlformats.org/officeDocument/2006/relationships", null);
      if (this.spr_u2018_ != null && this.spr_u2018_.length() > 0) {
         sprpcz sprpcz = sprhfr.spr_u2326__u253B_/* $VF was: spr⌦┻ */().spr_u322F__u20E0__u253B_/* $VF was: spr㈯⃠┻ */();
         pictureshape1 = this;
         this.spr_u2018_ = sprpcz.spr_u251A_/* $VF was: spr┚ */(this.spr_u2018_).spr_u2504__u21C7_/* $VF was: spr┄⇇ */();
      } else {
         this.spr_u2018_ = null;

         pictureshape1 = this;
      }

      try {
         pictureshape1.spr_u2031_.spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr);
         sprhfr ax;
         if ((ax = sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */("extLst", sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */())) != null) {
            sprhfr[] axx;
            int i = (axx = ax.spr_u2122__u253C_/* $VF was: spr™┼ */("ext", sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */())).length;

            for (int j = 0; j < i; j++) {
               sprhfr axxx;
               String axxxx;
               if ((axxx = axx[j].spr_u2120__u253A_/* $VF was: spr℠┺ */("svgBlip", "http://schemas.microsoft.com/office/drawing/2016/SVG/main")) != null
                  && (axxxx = axxx.spr_u258A__u253B_/* $VF was: spr▊┻ */("embed", "http://schemas.openxmlformats.org/officeDocument/2006/relationships", null)) != null
                  && axxxx.length() > 0
                  && sprhfr.spr_u2326__u253B_/* $VF was: spr⌦┻ */().spr_u2022_.spr_u2018_.size() > 0) {
                  a = sprhfr.spr_u2326__u253B_/* $VF was: spr⌦┻ */().spr_u322F__u20E0__u253B_/* $VF was: spr㈯⃠┻ */().spr_u251A_/* $VF was: spr┚ */(axxxx).spr_u2504__u21C7_/* $VF was: spr┄⇇ */();
                  this.spr_u201D_ = sprhfr.spr_u2326__u253B_/* $VF was: spr⌦┻ */().spr_u2046_.spr_u257B__u2591_/* $VF was: spr╻░ */(a);
               }
            }
         }
      } catch (IllegalAccessException illegalaccessexception) {
         illegalaccessexception.printStackTrace();
         return;
      } catch (InvocationTargetException invocationtargetexception) {
         invocationtargetexception.printStackTrace();
         return;
      } catch (InstantiationException instantiationexception) {
         instantiationexception.printStackTrace();
      }
   }

   public PictureShape(sprhfr sprhfr, ISlideComponent islidecomponent) {
      this.spr_u2018_ = null;
      this.spr_u2026_ = null;
      this.spr_u2020_ = null;
      this.spr_u2020_ = islidecomponent;
      this.spr_u2031_ = new ImageTransformEffectCollection(this);
      this.spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr);
   }

   public PictureShape(ISlideComponent islidecomponent) {
      this.spr_u2018_ = null;
      this.spr_u2026_ = null;
      this.spr_u2020_ = null;
      this.spr_u2020_ = islidecomponent;
      this.spr_u2031_ = new ImageTransformEffectCollection(this);
   }

   public void setBrightnessAndContrast(float f, float f1) {
      if (this.spr_u2031_ != null) {
         sprbyaa sprbyaa = new sprbyaa(f, f1);
         if (this.spr_u2031_.spr_u2020_.size() < 3) {
            this.spr_u2031_.spr_u2020_.add(sprbyaa);
            return;
         }

         this.spr_u2031_.spr_u2020_.set(2, sprbyaa);
      }
   }

   public PictureShape(ISlideComponent islidecomponent, PictureShape pictureshape1) {
      this.spr_u2018_ = null;
      this.spr_u2026_ = null;
      this.spr_u2020_ = null;
      this.spr_u2020_ = islidecomponent;
      this.spr_u2026_ = pictureshape1.spr_u2026_;
      this.spr_u2031_ = new ImageTransformEffectCollection(this);
      Iterator a;
      Iterator iterator1 = a = pictureshape1.spr_u2031_.iterator();

      while (iterator1.hasNext()) {
         ImageTransformOperationEx ax = (ImageTransformOperationEx)a.next();
         iterator1 = a;
         this.spr_u2031_.add(ax);
      }
   }

   public float getBrightness() {
      return this.spr_u2031_ != null && this.spr_u2031_.spr_u2020_.size() >= 3 ? ((sprbyaa)this.spr_u2031_.spr_u2020_.get(2)).spr_u25D1__u2508_/* $VF was: spr◑┈ */() : 0.0F;
   }

   @Override
   public Presentation getPresentation() throws Exception {
      return this.spr_u2020_.getPresentation();
   }

   public void setTransparency(int i) {
      if (i > 100) {
         i = 100;
      }

      if (i < 0) {
         i = 0;
      }

      if (this.spr_u2031_.spr_u2020_ != null) {
         sprdoaa sprdoaa = null;
         Iterator iterator = this.spr_u2031_.spr_u2020_.iterator();

         sprdoaa sprdoaax;
         while (true) {
            if (!iterator.hasNext()) {
               sprdoaax = sprdoaa;
               break;
            }

            ImageTransformOperationEx a;
            if ((a = (ImageTransformOperationEx)iterator.next()) instanceof sprdoaa) {
               sprdoaax = sprdoaa = (sprdoaa)a;
               break;
            }
         }

         if (sprdoaax != null) {
            sprdoaa.spr_u252F__u25A2_/* $VF was: spr┯▢ */(100 - i);
            return;
         }

         sprdoaa = new sprdoaa(100 - i);
         sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(this.spr_u2031_.spr_u2020_, sprdoaa);
      }
   }

   public String getUrl() {
      return this.spr_u2018_;
   }
}
