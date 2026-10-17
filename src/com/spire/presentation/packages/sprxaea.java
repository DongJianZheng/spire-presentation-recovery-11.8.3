package com.spire.presentation.packages;


import com.spire.presentation.packages.sprcaea;
import com.spire.presentation.packages.sprdrja;
import com.spire.presentation.packages.sprfqja;
import com.spire.presentation.packages.sprfrja;
import com.spire.presentation.packages.sprgui;
import com.spire.presentation.packages.sprolha;
import com.spire.presentation.packages.sprquha;
import com.spire.presentation.packages.sprxaga;
import com.spire.presentation.packages.sprycga;
import java.awt.Shape;
import java.awt.Stroke;
import java.awt.geom.AffineTransform;
import java.awt.geom.Area;
import java.awt.geom.GeneralPath;
import java.util.Arrays;

public class sprxaea implements Stroke {
   public static final int spr_uFE34_ = 0;
   private final int spr_u2042_;
   public static final int spr_u2030_ = 100;
   private AffineTransform spr_uFE3C_;
   private AffineTransform spr_u2023_;
   public static final double spr_u2013_ = 0.039999995F;
   private final float spr_uFEFF__u2014_;
   public static final int spr_u00AC_ = 0;
   public static final int spr_uFE3B_ = 1;
   private int spr_u203B_;
   public static final int spr_u00A7_ = 1;
   private final int spr_u2046_;
   public static final float spr_u2122_ = 0.01F;
   private float[] spr_u2021_;
   public static final double spr_u2022_ = 2.25;
   private final int spr_u00AE_;
   public static final int spr_u00A9_ = 20;
   private final float spr_u2019_;
   private sprfrja spr_u00B6_;
   private final float spr_u201C_;
   public static final int spr_u2018_ = 2;
   public static final int spr_u2020_ = 2;
   private final int spr_u2026_;
   public static final double spr_u203C_ = 1.000000001;
   public static final double spr_u201D_ = 1.5;
   public static final float spr_u2031_ = 0.19999999F;

   @Override
   public Shape createStrokedShape(Shape shape) {
      if (this.spr_u203B_ != 0) {
         if (this.spr_u2021_ == null || this.spr_u2021_.length < 2) {
            this.spr_u203B_ = 0;
         } else if (this.spr_u00B6_ != null) {
            float[] afloat = sprycga.spr_u2154__u2020__uFEFF__u2014_/* $VF was: spr⅔†﻿— */(this.spr_u00B6_.spr_u203B__u2122_/* $VF was: spr※™ */());
            if (this.spr_uFEFF__u2014_ * afloat[0] < 2.0F || this.spr_uFEFF__u2014_ * afloat[1] < 2.0F) {
               this.spr_u203B_ = 0;
            }
         }
      }

      Shape shape1 = new sprcaea()
         .spr_u25A7__u2121_/* $VF was: spr▧℡ */(
            shape, this.spr_u2155__u2122_/* $VF was: spr⅕™ */(), this.spr_uFEFF__u2014_, this.spr_u00AE_, this.spr_u2042_, this.spr_u2026_, this.spr_u201C_, this.spr_u2021_, this.spr_u2019_, this.spr_u203B_
         );
      if (this.spr_u2021_ != null && this.spr_u2021_.length > 1 && this.spr_u203B_ != 0 && shape1 instanceof GeneralPath) {
         sprdrja[] asprdrja = sprxaga.spr_u2500__u2046__uFEFF__u2014_/* $VF was: spr─⁆﻿— */(shape1).spr_u00AC__u233E__uFEFF__u2014_/* $VF was: spr¬⌾﻿— */(false);
         Area area = new Area();
         sprdrja[] asprdrja1 = asprdrja;
         int i = asprdrja.length;

         int j;
         for (int k = j = 0; k < i; k = j) {
            sprdrja sprdrja = asprdrja1[j];
            spricga spricga = sprdrja.spr_u21A0__u00AC_/* $VF was: spr↠¬ */();
            j++;
            area.add(new Area(sprxaga.spr_u2583__u2046__uFEFF__u2014_/* $VF was: spr▃⁆﻿— */(spricga)));
         }

         shape1 = area;
      }

      return shape1;
   }

   public sprxaea(float f, int i, int j, int k, float f1, float[] afloat, float f2, AffineTransform affinetransform, AffineTransform affinetransform1, int l) {
      this(f, i, j, k, f1, afloat, f2, 0, affinetransform, affinetransform1, l, null);
   }

   public sprxaea(
      float f,
      int i,
      int j,
      int k,
      float f1,
      float[] afloat,
      float f2,
      int l,
      AffineTransform affinetransform,
      AffineTransform affinetransform1,
      int i1,
      sprfrja sprfrja
   ) {
      if (f < 0.0F) {
         throw new sprquha(sprolha.spr_u2156__u201C_/* $VF was: spr⅖“ */("rf{bhjjf<tughk"), "width");
      }

      this.spr_u2046__u2121_/* $VF was: spr⁆℡ */(i);
      this.spr_u2046__u2121_/* $VF was: spr⁆℡ */(j);
      this.spr_u2556__u2121_/* $VF was: spr╖℡ */(l);
      if (k == 0) {
         if (f1 < 1.0F) {
            throw new sprquha(sprgui.spr_u2156__u201C_/* $VF was: spr⅖“ */("MgTkR.LgMgT.\u001c.\u0011"), "miterlimit");
         }
      } else if (k != 1 && k != 2) {
         throw new sprquha(sprolha.spr_u2156__u201C_/* $VF was: spr⅖“ */("jpoyd}o<oumy#vlum<u}oif"));
      }

      if (afloat != null) {
         if (f2 < 0.0F) {
            throw new sprquha(sprgui.spr_u2156__u201C_/* $VF was: spr⅖“ */("NkGoTgVk\u0000jA}H.PfA}E"));
         }

         boolean flag = true;

         int j1;
         for (int k1 = j1 = 0; k1 < afloat.length; k1 = ++j1) {
            float f3;
            if ((f3 = afloat[j1]) > 0.0) {
               flag = false;
            } else if (f3 < 0.0) {
               throw new sprquha(sprolha.spr_u2156__u201C_/* $VF was: spr⅖“ */("rf{bhjjf<g}pt#pfrdhk"));
            }
         }

         if (flag) {
            throw new sprquha(sprgui.spr_u2156__u201C_/* $VF was: spr⅖“ */("DoSf\u0000bE`GzH}\u0000oLb\u0000tE|O"));
         }
      }

      this.spr_uFEFF__u2014_ = f;
      this.spr_u00AE_ = i;
      this.spr_u2042_ = j;
      this.spr_u2026_ = k;
      this.spr_u201C_ = f1;
      this.spr_u203B_ = l;
      this.spr_u00B6_ = sprfrja;
      if (afloat != null) {
         this.spr_u2021_ = (float[])afloat.clone();
      }

      if (afloat == null || afloat.length < 2) {
         this.spr_u203B_ = 0;
      }

      this.spr_u2019_ = f2;
      this.spr_uFE3C_ = affinetransform;
      this.spr_u2023_ = affinetransform1;
      this.spr_u2046_ = i1;
   }

   public sprxaea() {
      this(1.0F, 2, 2, 0, 10.0F, null, 0.0F, null, null, 0);
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 2 << 3;
      int k1 = (2 ^ 5) << 4 ^ 3 << 1;
      int l1 = 5 << 3 ^ 5;
      int i2 = s.length();
      char[] achar1 = new char[i2];
      boolean flag = true;
      int j;
      int l = j = i2 - 1;
      char[] achar = achar1;
      int k = l1;
      j1 = l;
      int i = k1;

      while (j1 >= 0) {
         k1 = j;
         int i1 = s.charAt(j);
         j--;
         achar[k1] = (char)(i1 ^ i);
         if (j < 0) {
            break;
         }

         i1 = j--;
         achar[i1] = (char)(s.charAt(i1) ^ k);
         j1 = j;
      }

      return new String(achar);
   }

   public sprxaea(float f, int i, int j, int k, float f1) {
      this(f, i, j, k, f1, null, 0.0F, null, null, 0);
   }

   public float spr_u2447__u2121_/* $VF was: spr⑇℡ */() {
      return this.spr_u2019_;
   }

   public sprxaea(float f, int i, int j, int k) {
      this(f, i, j, k, 10.0F, null, 0.0F, null, null, 0);
   }

   public sprxaea(float f) {
      this(f, 2, 2, 0, 10.0F, null, 0.0F, null, null, 0);
   }

   public float[] spr_u224C__u2121_/* $VF was: spr≌℡ */() {
      return this.spr_u2021_ == null ? null : (float[])this.spr_u2021_.clone();
   }

   public void spr_u25D1__u2121_/* $VF was: spr◑℡ */(AffineTransform affinetransform) {
      this.spr_uFE3C_ = affinetransform;
   }

   public float spr_u2578__u00AC_/* $VF was: spr╸¬ */() {
      return this.spr_uFEFF__u2014_;
   }

   public AffineTransform spr_u00A7__u2120_/* $VF was: spr§℠ */() {
      return this.spr_u2023_;
   }

   @Override
   public boolean equals(Object object) {
      if (!(object instanceof sprxaea)) {
         return false;
      }

      sprxaea sprxaea = (sprxaea)object;
      if (this.spr_uFEFF__u2014_ != sprxaea.spr_uFEFF__u2014_) {
         return false;
      }

      if (this.spr_u2026_ != sprxaea.spr_u2026_) {
         return false;
      }

      if (this.spr_u00AE_ != sprxaea.spr_u00AE_) {
         return false;
      }

      if (this.spr_u201C_ != sprxaea.spr_u201C_) {
         return false;
      }

      if (this.spr_u203B_ != sprxaea.spr_u203B_) {
         return false;
      }

      if (this.spr_u2021_ != null) {
         if (this.spr_u2019_ != sprxaea.spr_u2019_) {
            return false;
         }

         if (!Arrays.equals(this.spr_u2021_, sprxaea.spr_u2021_)) {
            return false;
         }
      } else if (sprxaea.spr_u2021_ != null) {
         return false;
      }

      return true;
   }

   public int spr_u2547__u00A9_/* $VF was: spr╇© */() {
      return this.spr_u2026_;
   }

   public float spr_u215B__u250B_/* $VF was: spr⅛┋ */() {
      return this.spr_u201C_;
   }

   @Override
   public int hashCode() {
      int i = (((Float.floatToIntBits(this.spr_uFEFF__u2014_) * 31 + this.spr_u2026_) * 31 + this.spr_u00AE_) * 31 + this.spr_u203B_) * 31 + Float.floatToIntBits(this.spr_u201C_);
      if (this.spr_u2021_ != null) {
         i = i * 31 + Float.floatToIntBits(this.spr_u2019_);

         int j;
         for (int k = j = 0; k < this.spr_u2021_.length; k = j) {
            k = i * 31;
            float f = this.spr_u2021_[j];
            j++;
            i = k + Float.floatToIntBits(f);
         }
      }

      return i;
   }

   public int spr_u257F__u2527_/* $VF was: spr╿┧ */() {
      return this.spr_u00AE_;
   }

   public int spr_u252A__u2527_/* $VF was: spr┪┧ */() {
      return this.spr_u203B_;
   }

   public void spr_u2513__u2121_/* $VF was: spr┓℡ */(AffineTransform affinetransform) {
      this.spr_u2023_ = affinetransform;
   }

   public AffineTransform spr_u2155__u2122_/* $VF was: spr⅕™ */() {
      return this.spr_uFE3C_;
   }

   private /* synthetic */ void spr_u2046__u2121_(int arg0) {
        if (arg0 != 0 && arg0 != 2 && arg0 != 1 && arg0 != 3 && arg0 != 20 && arg0 != 19 && arg0 != 17 && arg0 != 18 && arg0 != 16 && arg0 != 240 && arg0 != 255) {
            throw new sprquha(sprgui.spr_u2156__u201C_((String)"IbLkGoL.CoP.VoL{E"));
        }
    }

   private void spr_u2556__u2121_(int arg0) {
      if (arg0 == 0) {
         return;
      } else {
         if (arg0 == 2) {
            return;
         } else {
            if (!(arg0 == 3)) {
               com.spire.presentation.packages.sprquha recoveredValue3 = new com.spire.presentation.packages.sprquha((java.lang.String)((com.spire.presentation.packages.sprolha.spr_u2156__u201C_((java.lang.String)(("jpoyd}o<g}pt`}s<u}oif"))))));
               throw recoveredValue3;
            }
            return;
         }
      }
   }
}
