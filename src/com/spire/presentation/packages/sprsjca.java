package com.spire.presentation.packages;

import com.spire.presentation.DocumentReadException;
import com.spire.presentation.ShapeAdjust;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Iterator;

public class sprsjca {
   public boolean spr_u00A9_;
   public static sprvqz spr_u2019_;
   public boolean spr_u00B6_;
   public long[] spr_u201C_;
   public sprlpca spr_u2018_;
   private static final sprusca spr_u2020_;
   public long spr_u2026_;
   public long spr_u203C_ ;
   public static sprvqz spr_u201D_;
   public sprwica[] spr_u2031_;

   public long spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() {
      return this.spr_u2026_ > 0L ? this.spr_u2026_ : 1L;
   }

   public long[] spr_u2534__u00AE_/* $VF was: spr┴® */() {
      return this.spr_u201C_;
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   

   public static long spr_u203B__u2156_/* $VF was: spr※⅖ */(sprhfr sprhfr, sprmy sprmy, ArrayList arraylist, String s) throws DocumentReadException {
      return sprepr.spr_u2444__u253E_/* $VF was: spr⑄┾ */(sprhfr.spr_u258B__u253B_/* $VF was: spr▋┻ */(s, ""), sprmy, arraylist);
   }

   public int spr_u2557__u2156_/* $VF was: spr╗⅖ */(long i, long j, long k, long l, long i1, long j1) {
      int[] aint1 = new int[4];
      boolean flag = true;
      aint1[0] = 0;
      aint1[1] = -180;
      aint1[2] = 180;
      aint1[3] = -360;
      int[] aint = aint1;
      i1 = Math.abs(i1);
      j1 = Math.abs(j1);
      int k1 = (int)sprrgga.spr_u2328__u203B__uFEFF__u2014_/* $VF was: spr⌨※﻿— */((k + i) / 2.0);
      int l1 = (int)sprrgga.spr_u2328__u203B__uFEFF__u2014_/* $VF was: spr⌨※﻿— */((l + j) / 2.0);
      int i2 = 0;
      long l2;
      if (i1 > k1 && j1 >= l1) {
         i2 = 1;
         l2 = j1;
      } else if (i1 <= k1 && j1 > l1) {
         i2 = 2;
         l2 = j1;
      } else if (i1 < k1 && j1 <= l1) {
         i2 = 3;
         l2 = j1;
      } else {
         if (i1 >= k1 && j1 < l1) {
            i2 = 4;
         }

         l2 = j1;
      }

      int j2 = (int)Math.abs(l2 - l1);
      int k2 = (int)Math.abs(i1 - k1);
      if (i2 == 1 && j2 == 0) {
         return 0;
      } else if (i2 == 2 && k2 == 0) {
         return 90;
      } else if (i2 == 3 && j2 == 0) {
         return 180;
      } else if (i2 == 4 && k2 == 0) {
         return 270;
      } else {
         return k2 == 0 ? 0 : (int)Math.abs(Math.atan(j2 / k2) * 180.0 / Math.PI + aint[i2 - 1]);
      }
   }

   public long spr_u222B__u00AC_/* $VF was: spr∫¬ */() {
      return this.spr_u203C_ > 0L ? this.spr_u203C_ : 1L;
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public String spr_u232B__u2156_/* $VF was: spr⌫⅖ */(sprmlz[] asprmlz, ShapeAdjust[] ashapeadjust, String[] astring) {
      int i = 0;
      String s = "";
      sprwica[] a = this.spr_u2031_;
      int j = this.spr_u2031_.length;

      int ax;
      for (int l = ax = 0; l < j; l = ++ax) {
         sprwica sprwica = a[ax];
         switch (sprlmca.spr_u2031_[sprwica.ordinal()]) {
            case 1:

               s = sprraia.spr_u2519__u222B__uFEFF__u2014_/* $VF was: spr┙∫﻿— */(s, spradda.spr_u2156__u201C_/* $VF was: spr⅖“ */(",,"));
               break;
            case 2:
               s = sprraia.spr_u2519__u222B__uFEFF__u2014_/* $VF was: spr┙∫﻿— */(s, spragj.spr_u2156__u201C_/* $VF was: spr⅖“ */("si"));
               String s4 = sprraia.spr_u2519__u222B__uFEFF__u2014_/* $VF was: spr┙∫﻿— */(s, " " + sprepr.spr_u2544__u253E_/* $VF was: spr╄┾ */(this.spr_u201C_[i], asprmlz, ashapeadjust, astring));
               StringBuilder stringbuilder2 = new StringBuilder()
                  .insert(0, " ")
                  .append(sprepr.spr_u2544__u253E_/* $VF was: spr╄┾ */(this.spr_u201C_[i + 1], asprmlz, ashapeadjust, astring));
               i += 2;
               s = sprraia.spr_u2519__u222B__uFEFF__u2014_/* $VF was: spr┙∫﻿— */(s4, stringbuilder2.toString());
               break;
            case 3:
               String s3 = sprraia.spr_u2519__u222B__uFEFF__u2014_/* $VF was: spr┙∫﻿— */(
                  sprraia.spr_u2519__u222B__uFEFF__u2014_/* $VF was: spr┙∫﻿— */(s, spradda.spr_u2156__u201C_/* $VF was: spr⅖“ */(",:")),
                  new StringBuilder().insert(0, " ").append(sprepr.spr_u2544__u253E_/* $VF was: spr╄┾ */(this.spr_u201C_[i], asprmlz, ashapeadjust, astring)).toString()
               );
               StringBuilder stringbuilder1 = new StringBuilder()
                  .insert(0, " ")
                  .append(sprepr.spr_u2544__u253E_/* $VF was: spr╄┾ */(this.spr_u201C_[i + 1], asprmlz, ashapeadjust, astring));
               i += 2;
               s = sprraia.spr_u2519__u222B__uFEFF__u2014_/* $VF was: spr┙∫﻿— */(s3, stringbuilder1.toString());
               break;
            case 4:
               i += 4;
               break;
            case 5:
               String s2 = sprraia.spr_u2519__u222B__uFEFF__u2014_/* $VF was: spr┙∫﻿— */(
                  sprraia.spr_u2519__u222B__uFEFF__u2014_/* $VF was: spr┙∫﻿— */(
                     sprraia.spr_u2519__u222B__uFEFF__u2014_/* $VF was: spr┙∫﻿— */(
                        sprraia.spr_u2519__u222B__uFEFF__u2014_/* $VF was: spr┙∫﻿— */(s, spragj.spr_u2156__u201C_/* $VF was: spr⅖“ */("su")),
                        new StringBuilder().insert(0, " ").append(sprepr.spr_u2544__u253E_/* $VF was: spr╄┾ */(this.spr_u201C_[i], asprmlz, ashapeadjust, astring)).toString()
                     ),
                     new StringBuilder().insert(0, " ").append(sprepr.spr_u2544__u253E_/* $VF was: spr╄┾ */(this.spr_u201C_[i + 1], asprmlz, ashapeadjust, astring)).toString()
                  ),
                  new StringBuilder().insert(0, " ").append(sprepr.spr_u2544__u253E_/* $VF was: spr╄┾ */(this.spr_u201C_[i + 2], asprmlz, ashapeadjust, astring)).toString()
               );
               StringBuilder stringbuilder = new StringBuilder()
                  .insert(0, " ")
                  .append(sprepr.spr_u2544__u253E_/* $VF was: spr╄┾ */(this.spr_u201C_[i + 3], asprmlz, ashapeadjust, astring));
               i += 4;
               s = sprraia.spr_u2519__u222B__uFEFF__u2014_/* $VF was: spr┙∫﻿— */(s2, stringbuilder.toString());
               break;
            case 6:
               String s1 = sprraia.spr_u2519__u222B__uFEFF__u2014_/* $VF was: spr┙∫﻿— */(
                  sprraia.spr_u2519__u222B__uFEFF__u2014_/* $VF was: spr┙∫﻿— */(
                     sprraia.spr_u2519__u222B__uFEFF__u2014_/* $VF was: spr┙∫﻿— */(
                        sprraia.spr_u2519__u222B__uFEFF__u2014_/* $VF was: spr┙∫﻿— */(
                           sprraia.spr_u2519__u222B__uFEFF__u2014_/* $VF was: spr┙∫﻿— */(
                              sprraia.spr_u2519__u222B__uFEFF__u2014_/* $VF was: spr┙∫﻿— */(s, spradda.spr_u2156__u201C_/* $VF was: spr⅖“ */(",5")),
                              new StringBuilder()
                                 .insert(0, " ")
                                 .append(sprepr.spr_u2544__u253E_/* $VF was: spr╄┾ */(this.spr_u201C_[i], asprmlz, ashapeadjust, astring))
                                 .toString()
                           ),
                           new StringBuilder()
                              .insert(0, " ")
                              .append(sprepr.spr_u2544__u253E_/* $VF was: spr╄┾ */(this.spr_u201C_[i + 1], asprmlz, ashapeadjust, astring))
                              .toString()
                        ),
                        new StringBuilder()
                           .insert(0, " ")
                           .append(sprepr.spr_u2544__u253E_/* $VF was: spr╄┾ */(this.spr_u201C_[i + 2], asprmlz, ashapeadjust, astring))
                           .toString()
                     ),
                     new StringBuilder().insert(0, " ").append(sprepr.spr_u2544__u253E_/* $VF was: spr╄┾ */(this.spr_u201C_[i + 3], asprmlz, ashapeadjust, astring)).toString()
                  ),
                  new StringBuilder().insert(0, " ").append(sprepr.spr_u2544__u253E_/* $VF was: spr╄┾ */(this.spr_u201C_[i + 4], asprmlz, ashapeadjust, astring)).toString()
               );
               StringBuilder stringbuilder3 = new StringBuilder()
                  .insert(0, " ")
                  .append(sprepr.spr_u2544__u253E_/* $VF was: spr╄┾ */(this.spr_u201C_[i + 5], asprmlz, ashapeadjust, astring));
               i += 6;
               s = sprraia.spr_u2519__u222B__uFEFF__u2014_/* $VF was: spr┙∫﻿— */(s1, stringbuilder3.toString());
         }
      }

      return sprraia.spr_u2542__u222B__uFEFF__u2014_/* $VF was: spr╂∫﻿— */(s);
   }

   

   static {
      String[] astring = new String[6];
      boolean flag = true;
      astring[0] = "close";
      astring[1] = "moveTo";
      astring[2] = "lnTo";
      astring[3] = "arcTo";
      astring[4] = "quadBezTo";
      astring[5] = "cubicBezTo";
      spr_u201D_ = new sprvqz(astring);
      astring = new String[6];
      flag = true;
      astring[0] = "none";
      astring[1] = "norm";
      astring[2] = "lighten";
      astring[3] = "lightenLess";
      astring[4] = "darken";
      astring[5] = "darkenLess";
      spr_u2019_ = new sprvqz(astring);
      astring = new String[6];
      flag = true;
      astring[0] = "close";
      astring[1] = "moveTo";
      astring[2] = "lnTo";
      astring[3] = "arcTo";
      astring[4] = "quadBezTo";
      astring[5] = "cubicBezTo";
      spr_u2020_ = new sprusca(astring);
   }

   public sprwica[] spr_u222E__u250F_/* $VF was: spr∮┏ */() {
      return this.spr_u2031_;
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void spr_u2476__u2156_/* $VF was: spr⑶⅖ */(sprwvn sprwvn, byte[] abyte) {
      int i = 0;
      spropca spropca = new spropca(this.spr_u203C_, this.spr_u2026_);
      sprwica[] a = this.spr_u2031_;
      int j = this.spr_u2031_.length;

      int ax;
      for (int l6 = ax = 0; l6 < j; l6 = ++ax) {
         sprwica sprwica = a[ax];
         switch (sprlmca.spr_u2031_[sprwica.ordinal()]) {
            case 1:
            default:
               break;
            case 2:
            case 3:

               long[] along5 = this.spr_u201C_;
               int l2 = i;
               long k4 = spropca.spr_u2544__u2156_/* $VF was: spr╄⅖ */(sprwvn, this.spr_u201C_[i], abyte);
               i++;
               along5[l2] = k4;
               long[] along2 = this.spr_u201C_;
               int j1 = i;
               long i3 = spropca.spr_u2533__u2156_/* $VF was: spr┳⅖ */(sprwvn, this.spr_u201C_[i], abyte);
               i++;
               along2[j1] = i3;
               break;
            case 4:
               long[] along4 = this.spr_u201C_;
               int j2 = i;
               long j4 = spropca.spr_uFE3B__u2156_/* $VF was: spr︻⅖ */(sprwvn, this.spr_u201C_[i], abyte);
               i++;
               along4[j2] = j4;
               long[] along1 = this.spr_u201C_;
               int i1 = i;
               long k2 = spropca.spr_u2590__u2155_/* $VF was: spr▐⅕ */(sprwvn, this.spr_u201C_[i], abyte);
               i++;
               along1[i1] = k2;
               i += 2;
               break;
            case 5:
               long[] along7 = this.spr_u201C_;
               int j5 = i;
               long j6 = spropca.spr_u2544__u2156_/* $VF was: spr╄⅖ */(sprwvn, this.spr_u201C_[i], abyte);
               i++;
               along7[j5] = j6;
               long[] along6 = this.spr_u201C_;
               int l3 = i;
               long k5 = spropca.spr_u2533__u2156_/* $VF was: spr┳⅖ */(sprwvn, this.spr_u201C_[i], abyte);
               i++;
               along6[l3] = k5;
               long[] along3 = this.spr_u201C_;
               int i2 = i;
               long i4 = spropca.spr_u2544__u2156_/* $VF was: spr╄⅖ */(sprwvn, this.spr_u201C_[i], abyte);
               i++;
               along3[i2] = i4;
               this.spr_u201C_[i] = spropca.spr_u2533__u2156_/* $VF was: spr┳⅖ */(sprwvn, this.spr_u201C_[i], abyte);
               break;
            case 6:
               long[] along12 = this.spr_u201C_;
               int i7 = i;
               long j7 = spropca.spr_u2544__u2156_/* $VF was: spr╄⅖ */(sprwvn, this.spr_u201C_[i], abyte);
               i++;
               along12[i7] = j7;
               long[] along11 = this.spr_u201C_;
               int l5 = i;
               long k6 = spropca.spr_u2533__u2156_/* $VF was: spr┳⅖ */(sprwvn, this.spr_u201C_[i], abyte);
               i++;
               along11[l5] = k6;
               long[] along10 = this.spr_u201C_;
               int l4 = i;
               long i6 = spropca.spr_u2544__u2156_/* $VF was: spr╄⅖ */(sprwvn, this.spr_u201C_[i], abyte);
               i++;
               along10[l4] = i6;
               long[] along9 = this.spr_u201C_;
               int j3 = i;
               long i5 = spropca.spr_u2533__u2156_/* $VF was: spr┳⅖ */(sprwvn, this.spr_u201C_[i], abyte);
               i++;
               along9[j3] = i5;
               long[] along8 = this.spr_u201C_;
               int k1 = i;
               long k3 = spropca.spr_u2544__u2156_/* $VF was: spr╄⅖ */(sprwvn, this.spr_u201C_[i], abyte);
               i++;
               along8[k1] = k3;
               long[] along = this.spr_u201C_;
               int l = i;
               long l1 = spropca.spr_u2533__u2156_/* $VF was: spr┳⅖ */(sprwvn, this.spr_u201C_[i], abyte);
               i++;
               along[l] = l1;
         }
      }

      this.spr_u203C_ = this.spr_u2026_ = 0L;
   }

   

   

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public sprdrja spr_u3020__u2156_/* $VF was: spr〠⅖ */(sprepr sprepr, double[] adouble, byte[] abyte, float f, float f1, float f2, float f3, boolean[] aboolean) {
      sprdrja sprdrja = new sprdrja();
      double d0 = f / 12700.0;
      double d1 = f1 / 12700.0;
      int i = 0;
      float f4 = 0.0F;
      float f5 = 0.0F;
      long a = this.spr_u222B__u00AC_/* $VF was: spr∫¬ */();
      long k = this.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */();
      double d2 = 7.874015748031496E-5;
      double ax = 7.874015748031496E-5;
      if (this.spr_u203C_ > 0L) {
         d2 = f2 / (float)a / 12700.0F;
      }

      if (this.spr_u2026_ > 0L) {
         ax = f3 / (float)k / 12700.0F;
      }

      aboolean[0] = false;
      sprwica[] axx = this.spr_u2031_;
      int l = this.spr_u2031_.length;

      int axxx;
      for (int j1 = axxx = 0; j1 < l; j1 = ++axxx) {
         sprwica sprwica = axx[axxx];
         switch (sprlmca.spr_u2031_[sprwica.ordinal()]) {
            case 1:

               sprdrja.spr_u2512__u2515_/* $VF was: spr┒┕ */();
               aboolean[0] = true;
               break;
            case 2:
               sprdrja.spr_u00B6__u2519_/* $VF was: spr¶┙ */();
               double d17 = sprepr.spr_u25CF__u253D_/* $VF was: spr●┽ */(adouble, abyte, this.spr_u201C_[i]);
               i++;
               f4 = (float)(d17 * d2 + d0);
               double d14 = sprepr.spr_u25CF__u253D_/* $VF was: spr●┽ */(adouble, abyte, this.spr_u201C_[i]);
               i++;
               f5 = (float)(d14 * ax + d1);
               break;
            case 3:
               double d16 = sprepr.spr_u25CF__u253D_/* $VF was: spr●┽ */(adouble, abyte, this.spr_u201C_[i]);
               i++;
               float f19 = (float)(d16 * d2 + d0);
               double d13 = sprepr.spr_u25CF__u253D_/* $VF was: spr●┽ */(adouble, abyte, this.spr_u201C_[i]);
               i++;
               float f22 = (float)(d13 * ax + d1);
               sprdrja.spr_uFE3C__u2519_/* $VF was: spr︼┙ */(f4, f5, f19, f22);
               f4 = f19;
               f5 = f22;
               break;
            case 4:
               double d21 = sprepr.spr_u25CF__u253D_/* $VF was: spr●┽ */(adouble, abyte, this.spr_u201C_[i]);
               i++;
               float axxxxxxxxxx = (float)(d21 * d2);
               double d19 = sprepr.spr_u25CF__u253D_/* $VF was: spr●┽ */(adouble, abyte, this.spr_u201C_[i]);
               i++;
               float axxxxxxxxxxx = (float)(d19 * ax);
               float axxxxxxxxxxxx = sprepr.spr_u2508__u253E_/* $VF was: spr┈┾ */(adouble, abyte, this.spr_u201C_[i]);
               float axxxxxxxxxxxxx = sprepr.spr_u2508__u253E_/* $VF was: spr┈┾ */(adouble, abyte, this.spr_u201C_[++i]);
               i++;
               if (Math.abs(axxxxxxxxxx) + Math.abs(axxxxxxxxxxx) < 0.005) {
                  break;
               }

               double d4;
               double d12;
               label88: {
                  axxxxxxxxxxx = axxxxxxxxxxx == 0.0F ? 1.0E-5F : axxxxxxxxxxx;
                  axxxxxxxxxx = axxxxxxxxxx == 0.0F ? 1.0E-5F : axxxxxxxxxx;
                  d4 = axxxxxxxxxxxx / 180.0F * Math.PI;
                  d12 = d4;
                  if (d2 / ax < 0.9999 || d2 / ax > 1.0001) {
                     double d5 = (axxxxxxxxxxxx + axxxxxxxxxxxxx) / 180.0F * Math.PI;
                     double d6 = Math.cos(d4) * d2;
                     axxxxxxxxxxxx = (float)((d4 = Math.atan2(Math.sin(d4) * ax, d6)) * 180.0 / Math.PI);
                     d6 = Math.cos(d5) * d2;
                     float f16 = (float)(Math.atan2(Math.sin(d5) * ax, d6) * 180.0 / Math.PI) - axxxxxxxxxxxx;
                     if (axxxxxxxxxxxxx < 0.0F && f16 > 0.0F) {
                        axxxxxxxxxxxxx = f16 - 360.0F;
                        d12 = d4;
                        break label88;
                     }

                     if (axxxxxxxxxxxxx > 0.0F && f16 < 0.0F) {
                        axxxxxxxxxxxxx = f16 + 360.0F;
                        d12 = d4;
                        break label88;
                     }

                     axxxxxxxxxxxxx = f16;
                  }

                  d12 = d4;
               }

               double d8 = Math.cos(d12);
               double d9 = Math.sin(d4);
               double d7 = Math.sqrt(1.0 / (d8 * d8 / axxxxxxxxxx / axxxxxxxxxx + d9 * d9 / axxxxxxxxxxx / axxxxxxxxxxx));
               float f18 = (float)(f4 - d8 * d7);
               float f21 = (float)(f5 - d9 * d7);
               sprdrja.spr_u250B__u2519_/* $VF was: spr┋┙ */(f18 - axxxxxxxxxx, f21 - axxxxxxxxxxx, axxxxxxxxxx * 2.0F, axxxxxxxxxxx * 2.0F, axxxxxxxxxxxx, axxxxxxxxxxxxx);
               if (sprdrja.spr_u2528__u2519_/* $VF was: spr┨┙ */() < 2) {
                  f5 = 0.0F;
                  f4 = 0.0F;
               } else {
                  sprsuja sprsuja = sprdrja.spr_u258D__u2515_/* $VF was: spr▍┕ */()[sprdrja.spr_u2528__u2519_/* $VF was: spr┨┙ */() - 1];
                  f4 = sprsuja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */();
                  f5 = sprsuja.spr_u3181_();
               }
               break;
            case 5:
               double d20 = sprepr.spr_u25CF__u253D_/* $VF was: spr●┽ */(adouble, abyte, this.spr_u201C_[i]);
               i++;
               float f17 = (float)(d20 * d2 + d0);
               double d18 = sprepr.spr_u25CF__u253D_/* $VF was: spr●┽ */(adouble, abyte, this.spr_u201C_[i]);
               i++;
               float f20 = (float)(d18 * ax + d1);
               double d15 = sprepr.spr_u25CF__u253D_/* $VF was: spr●┽ */(adouble, abyte, this.spr_u201C_[i]);
               i++;
               float f23 = (float)(d15 * d2 + d0);
               double d11 = sprepr.spr_u25CF__u253D_/* $VF was: spr●┽ */(adouble, abyte, this.spr_u201C_[i]);
               i++;
               float f24 = (float)(d11 * ax + d1);
               sprdrja.spr_u2547__u233C__uFEFF__u2014_/* $VF was: spr╇⌼﻿— */(
                  f4,
                  f5,
                  f4 + (f17 - f4) * 2.0F / 3.0F,
                  f5 + (f20 - f5) * 2.0F / 3.0F,
                  f23 + (f17 - f23) * 2.0F / 3.0F,
                  f24 + (f20 - f24) * 2.0F / 3.0F,
                  f23,
                  f24
               );
               f4 = f23;
               f5 = f24;
               break;
            case 6:
               double d26 = sprepr.spr_u25CF__u253D_/* $VF was: spr●┽ */(adouble, abyte, this.spr_u201C_[i]);
               i++;
               float axxxx = (float)(d26 * d2 + d0);
               double d25 = sprepr.spr_u25CF__u253D_/* $VF was: spr●┽ */(adouble, abyte, this.spr_u201C_[i]);
               i++;
               float axxxxx = (float)(d25 * ax + d1);
               double d24 = sprepr.spr_u25CF__u253D_/* $VF was: spr●┽ */(adouble, abyte, this.spr_u201C_[i]);
               i++;
               float axxxxxx = (float)(d24 * d2 + d0);
               double d23 = sprepr.spr_u25CF__u253D_/* $VF was: spr●┽ */(adouble, abyte, this.spr_u201C_[i]);
               i++;
               float axxxxxxx = (float)(d23 * ax + d1);
               double d22 = sprepr.spr_u25CF__u253D_/* $VF was: spr●┽ */(adouble, abyte, this.spr_u201C_[i]);
               i++;
               float axxxxxxxx = (float)(d22 * d2 + d0);
               double d10 = sprepr.spr_u25CF__u253D_/* $VF was: spr●┽ */(adouble, abyte, this.spr_u201C_[i]);
               i++;
               float axxxxxxxxx = (float)(d10 * ax + d1);
               sprdrja.spr_u2547__u233C__uFEFF__u2014_/* $VF was: spr╇⌼﻿— */(f4, f5, axxxx, axxxxx, axxxxxx, axxxxxxx, axxxxxxxx, axxxxxxxxx);
               f4 = axxxxxxxx;
               f5 = axxxxxxxxx;
         }
      }

      return sprdrja;
   }

   

   

   public static void spr_u224C__u2156_/* $VF was: spr≌⅖ */(sprhfr sprhfr, long i, long j, sprmlz[] asprmlz, ShapeAdjust[] ashapeadjust) throws IllegalAccessException, InstantiationException, InvocationTargetException {
      sprhfr sprhfrx;
      (sprhfrx = sprhfr.spr_u25A1__u253B_/* $VF was: spr□┻ */("pt", sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */()))
         .spr_u252E__u253B_/* $VF was: spr┮┻ */("x", "", sprepr.spr_u2500__u253E_/* $VF was: spr─┾ */(i, asprmlz, ashapeadjust));
      sprhfrx.spr_u252E__u253B_/* $VF was: spr┮┻ */("y", "", sprepr.spr_u2500__u253E_/* $VF was: spr─┾ */(j, asprmlz, ashapeadjust));
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void spr_u2109__u2156_/* $VF was: spr℉⅖ */(sprhfr sprhfr, sprmlz[] asprmlz, ShapeAdjust[] ashapeadjust) throws IllegalAccessException, InstantiationException, InvocationTargetException {
      String a = sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */();
      sprhfr sprhfrx = sprhfr.spr_u25A1__u253B_/* $VF was: spr□┻ */("path", a);
      int i = 0;
      sprwica[] ax = this.spr_u2031_;
      int j = this.spr_u2031_.length;

      int axx;
      for (int l3 = axx = 0; l3 < j; l3 = ++axx) {
         sprwica sprwica = ax[axx];
         sprhfr sprhfrx__local1339_17 = sprhfrx.spr_u25A1__u253B_/* $VF was: spr□┻ */(spr_u201D_.spr_u2534_/* $VF was: spr┴ */(sprwica.spr_u2540_/* $VF was: spr╀ */()), a);
         switch (sprlmca.spr_u2031_[sprwica.ordinal()]) {
            case 1:
            default:
               break;
            case 2:

               long j1 = this.spr_u201C_[i];
               long i2 = this.spr_u201C_[i + 1];
               i += 2;
               spr_u224C__u2156_/* $VF was: spr≌⅖ */(sprhfrx__local1339_17, j1, i2, asprmlz, ashapeadjust);
               break;
            case 3:
               long i1 = this.spr_u201C_[i];
               long l1 = this.spr_u201C_[i + 1];
               i += 2;
               spr_u224C__u2156_/* $VF was: spr≌⅖ */(sprhfrx__local1339_17, i1, l1, asprmlz, ashapeadjust);
               break;
            case 4:
               long k2 = this.spr_u201C_[i];
               i++;
               sprhfrx__local1339_17.spr_u252E__u253B_/* $VF was: spr┮┻ */("wR", "", sprepr.spr_u2500__u253E_/* $VF was: spr─┾ */(k2, asprmlz, ashapeadjust));
               long i3 = this.spr_u201C_[i];
               i++;
               sprhfrx__local1339_17.spr_u252E__u253B_/* $VF was: spr┮┻ */("hR", "", sprepr.spr_u2500__u253E_/* $VF was: spr─┾ */(i3, asprmlz, ashapeadjust));
               long j3 = this.spr_u201C_[i];
               i++;
               sprhfrx__local1339_17.spr_u252E__u253B_/* $VF was: spr┮┻ */("stAng", "", sprepr.spr_u2500__u253E_/* $VF was: spr─┾ */(j3, asprmlz, ashapeadjust));
               long k3 = this.spr_u201C_[i];
               i++;
               sprhfrx__local1339_17.spr_u252E__u253B_/* $VF was: spr┮┻ */("swAng", "", sprepr.spr_u2500__u253E_/* $VF was: spr─┾ */(k3, asprmlz, ashapeadjust));
               break;
            case 5:
               long j2 = this.spr_u201C_[i];
               long l2 = this.spr_u201C_[i + 1];
               i += 2;
               spr_u224C__u2156_/* $VF was: spr≌⅖ */(sprhfrx__local1339_17, j2, l2, asprmlz, ashapeadjust);
               long l = this.spr_u201C_[i];
               long k1 = this.spr_u201C_[i + 1];
               i += 2;
               spr_u224C__u2156_/* $VF was: spr≌⅖ */(sprhfrx__local1339_17, l, k1, asprmlz, ashapeadjust);
               break;
            case 6:
               long i5 = this.spr_u201C_[i];
               long j5 = this.spr_u201C_[i + 1];
               i += 2;
               spr_u224C__u2156_/* $VF was: spr≌⅖ */(sprhfrx__local1339_17, i5, j5, asprmlz, ashapeadjust);
               long k4 = this.spr_u201C_[i];
               long l4 = this.spr_u201C_[i + 1];
               i += 2;
               spr_u224C__u2156_/* $VF was: spr≌⅖ */(sprhfrx__local1339_17, k4, l4, asprmlz, ashapeadjust);
               long i4 = this.spr_u201C_[i];
               long j4 = this.spr_u201C_[i + 1];
               i += 2;
               spr_u224C__u2156_/* $VF was: spr≌⅖ */(sprhfrx__local1339_17, i4, j4, asprmlz, ashapeadjust);
         }
      }

      sprhfrx.spr_u2512__u253B_/* $VF was: spr┒┻ */("w", "", this.spr_u203C_, 0L);
      sprhfrx.spr_u2512__u253B_/* $VF was: spr┒┻ */("h", "", this.spr_u2026_, 0L);
      sprhfrx.spr_u251E__u253B_/* $VF was: spr┞┻ */(spr_u2019_, "fill", "", this.spr_u2018_.spr_u2540_/* $VF was: spr╀ */(), sprlpca.spr_u203C_.spr_u2540_/* $VF was: spr╀ */());
      sprhfrx.spr_u258B__u253A_/* $VF was: spr▋┺ */("stroke", "", this.spr_u00B6_, true);
      sprhfrx.spr_u258B__u253A_/* $VF was: spr▋┺ */("extrusionOk", "", this.spr_u00A9_, true);
   }


   public sprsjca(com.spire.presentation.packages.sprhfr arg0, com.spire.presentation.packages.sprmy arg1, java.util.ArrayList arg2) throws com.spire.presentation.DocumentReadException {
      super();
      this.spr_u203C_ = 0L;
      this.spr_u2026_ = 0L;
      com.spire.presentation.packages.sprlpca recoveredValue0 = com.spire.presentation.packages.sprlpca.spr_u203C_;
      this.spr_u2018_ = recoveredValue0;
      this.spr_u00B6_ = ((1 & 1) != 0);
      this.spr_u00A9_ = ((1 & 1) != 0);
      java.lang.String recoveredValue1 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u25A0__u250E_();
      java.lang.String recoveredValue2 = recoveredValue1;
      int recoveredValue3 = 0;
      int recoveredValue4 = 0;
      java.util.Iterator recoveredValue5 = ((java.lang.Iterable)(arg0)).iterator();
      java.util.Iterator recoveredValue6 = recoveredValue5;
      int recoveredValue7 = (int)(recoveredValue3);
      int recoveredValue8 = (int)(recoveredValue4);
      java.util.Iterator recoveredValue9 = (java.util.Iterator)(recoveredValue5);
      looprecoveredValue10: while (true) {
         boolean recoveredValue11 = ((java.util.Iterator)(recoveredValue9)).hasNext();
         if ((recoveredValue11 ? 1 : 0) == 0) {
            long[] recoveredValue12 = new long[recoveredValue8];
            this.spr_u201C_ = recoveredValue12;
            com.spire.presentation.packages.sprwica[] recoveredValue13 = new com.spire.presentation.packages.sprwica[recoveredValue7];
            this.spr_u2031_ = recoveredValue13;
            int recoveredValue14 = 0;
            int recoveredValue15 = 0;
            java.util.Iterator recoveredValue16 = ((java.lang.Iterable)(arg0)).iterator();
            java.util.Iterator recoveredValue17 = recoveredValue16;
            int recoveredValue18 = (int)(recoveredValue14);
            int recoveredValue19 = (int)(recoveredValue15);
            looprecoveredValue20: while (true) {
               java.util.Iterator recoveredValue21 = (java.util.Iterator)(recoveredValue17);
               looprecoveredValue22: while (true) {
                  boolean recoveredValue23 = ((java.util.Iterator)(recoveredValue21)).hasNext();
                  if ((recoveredValue23 ? 1 : 0) == 0) {
                     java.lang.String recoveredValue24 = "extrusionOk";
                     java.lang.String recoveredValue25 = "stroke";
                     java.lang.String recoveredValue26 = "h";
                     java.lang.String recoveredValue27 = "w";
                     java.lang.String recoveredValue28 = "";
                     long recoveredValue29 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u252D__u253B_((java.lang.String)(recoveredValue27), (java.lang.String)(recoveredValue28), (long)(0L));
                     this.spr_u203C_ = recoveredValue29;
                     java.lang.String recoveredValue30 = "";
                     long recoveredValue31 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u252D__u253B_((java.lang.String)(recoveredValue26), (java.lang.String)(recoveredValue30), (long)(0L));
                     this.spr_u2026_ = recoveredValue31;
                     com.spire.presentation.packages.sprvqz recoveredValue32 = com.spire.presentation.packages.sprsjca.spr_u2019_;
                     java.lang.String recoveredValue33 = "fill";
                     java.lang.String recoveredValue34 = "";
                     com.spire.presentation.packages.sprlpca recoveredValue35 = com.spire.presentation.packages.sprlpca.spr_u203C_;
                     byte recoveredValue36 = ((com.spire.presentation.packages.sprlpca)(recoveredValue35)).spr_u2540_();
                     int recoveredValue37 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u2534__u253B_((com.spire.presentation.packages.sprvqz)(recoveredValue32), (java.lang.String)(recoveredValue33), (java.lang.String)(recoveredValue34), (int)(recoveredValue36));
                     com.spire.presentation.packages.sprlpca recoveredValue38 = com.spire.presentation.packages.sprlpca.spr_u2102__u2156_((int)(recoveredValue37));
                     this.spr_u2018_ = recoveredValue38;
                     java.lang.String recoveredValue39 = "";
                     boolean recoveredValue40 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u00AE__u253C_((java.lang.String)(recoveredValue25), (java.lang.String)(recoveredValue39), (boolean)(((1 & 1) != 0)));
                     this.spr_u00B6_ = recoveredValue40;
                     java.lang.String recoveredValue41 = "";
                     boolean recoveredValue42 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u00AE__u253C_((java.lang.String)(recoveredValue24), (java.lang.String)(recoveredValue41), (boolean)(((1 & 1) != 0)));
                     this.spr_u00A9_ = recoveredValue42;
                     return;
                  } else {
                     java.lang.Object recoveredValue43 = ((java.util.Iterator)(recoveredValue17)).next();
                     com.spire.presentation.packages.sprkgr recoveredValue44 = (com.spire.presentation.packages.sprkgr)((java.lang.Object)(recoveredValue43));
                     com.spire.presentation.packages.sprkgr recoveredValue45 = recoveredValue44;
                     java.lang.Class recoveredValue46 = com.spire.presentation.packages.sprhfr.class;
                     java.lang.Object recoveredValue47 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue44), (java.lang.Class)(recoveredValue46));
                     com.spire.presentation.packages.sprhfr recoveredValue48 = (com.spire.presentation.packages.sprhfr)((java.lang.Object)(recoveredValue47));
                     com.spire.presentation.packages.sprhfr recoveredValue49 = recoveredValue48;
                     if (recoveredValue48 != null) {
                        com.spire.presentation.packages.sprvqz recoveredValue50 = com.spire.presentation.packages.sprsjca.spr_u201D_;
                        java.lang.String recoveredValue51 = ((com.spire.presentation.packages.sprhfr)(recoveredValue49)).spr_u25A7__u253B_();
                        int recoveredValue52 = ((com.spire.presentation.packages.sprvqz)(recoveredValue50)).spr_u251A_((java.lang.String)(recoveredValue51));
                        com.spire.presentation.packages.sprwica recoveredValue53 = com.spire.presentation.packages.sprwica.spr_u25A7__u2155_((int)(recoveredValue52));
                        com.spire.presentation.packages.sprwica recoveredValue54 = recoveredValue53;
                        com.spire.presentation.packages.sprwica[] recoveredValue55 = ((com.spire.presentation.packages.sprsjca)(this)).spr_u2031_;
                        int recoveredValue56 = recoveredValue18 + (1);
                        ((java.lang.Object[])(recoveredValue55))[recoveredValue18] = recoveredValue54;
                        int[] recoveredValue57 = com.spire.presentation.packages.sprlmca.spr_u2031_;
                        int recoveredValue58 = ((com.spire.presentation.packages.sprwica)(recoveredValue54)).ordinal();
                        int recoveredValue59 = recoveredValue57[recoveredValue58];
                        switch ((int)(recoveredValue59)) {
                           case 1: {
                           int recoveredValue60 = (int)(recoveredValue56);
                           int recoveredValue61 = (int)(recoveredValue19);
                           recoveredValue18 = recoveredValue60;
                           recoveredValue19 = recoveredValue61;
                           continue looprecoveredValue20;
                           }
                           case 2: {
                           int recoveredValue62 = (int)(recoveredValue19);
                           com.spire.presentation.packages.sprhfr recoveredValue63 = (com.spire.presentation.packages.sprhfr)(recoveredValue49);
                           looprecoveredValue64: while (true) {
                              if (0 != 0) {
                                 int recoveredValue65 = (int)(recoveredValue62);
                                 com.spire.presentation.packages.sprhfr recoveredValue66 = (com.spire.presentation.packages.sprhfr)(recoveredValue63);
                                 recoveredValue62 = recoveredValue65;
                                 recoveredValue63 = recoveredValue66;
                                 continue looprecoveredValue64;
                              } else {
                                 java.lang.String recoveredValue67 = "pt";
                                 com.spire.presentation.packages.sprhfr recoveredValue68 = ((com.spire.presentation.packages.sprhfr)(recoveredValue63)).spr_u2120__u253A_((java.lang.String)(recoveredValue67), (java.lang.String)(recoveredValue2));
                                 com.spire.presentation.packages.sprhfr recoveredValue69 = recoveredValue68;
                                 long[] recoveredValue70 = ((com.spire.presentation.packages.sprsjca)(this)).spr_u201C_;
                                 int recoveredValue71 = recoveredValue62 + (1);
                                 java.lang.String recoveredValue72 = "x";
                                 long recoveredValue73 = com.spire.presentation.packages.sprsjca.spr_u203B__u2156_((com.spire.presentation.packages.sprhfr)(recoveredValue69), (com.spire.presentation.packages.sprmy)(arg1), (java.util.ArrayList)(arg2), (java.lang.String)(recoveredValue72));
                                 recoveredValue70[recoveredValue62] = recoveredValue73;
                                 long[] recoveredValue74 = ((com.spire.presentation.packages.sprsjca)(this)).spr_u201C_;
                                 int recoveredValue75 = recoveredValue71 + (1);
                                 java.lang.String recoveredValue76 = "y";
                                 long recoveredValue77 = com.spire.presentation.packages.sprsjca.spr_u203B__u2156_((com.spire.presentation.packages.sprhfr)(recoveredValue69), (com.spire.presentation.packages.sprmy)(arg1), (java.util.ArrayList)(arg2), (java.lang.String)(recoveredValue76));
                                 recoveredValue74[recoveredValue71] = recoveredValue77;
                                 int recoveredValue78 = (int)(recoveredValue56);
                                 int recoveredValue79 = (int)(recoveredValue75);
                                 recoveredValue18 = recoveredValue78;
                                 recoveredValue19 = recoveredValue79;
                                 continue looprecoveredValue20;
                              }
                           }
                           }
                           case 3: {
                           java.lang.String recoveredValue80 = "pt";
                           com.spire.presentation.packages.sprhfr recoveredValue81 = ((com.spire.presentation.packages.sprhfr)(recoveredValue49)).spr_u2120__u253A_((java.lang.String)(recoveredValue80), (java.lang.String)(recoveredValue2));
                           com.spire.presentation.packages.sprhfr recoveredValue82 = recoveredValue81;
                           long[] recoveredValue83 = ((com.spire.presentation.packages.sprsjca)(this)).spr_u201C_;
                           int recoveredValue84 = recoveredValue19 + (1);
                           java.lang.String recoveredValue85 = "x";
                           long recoveredValue86 = com.spire.presentation.packages.sprsjca.spr_u203B__u2156_((com.spire.presentation.packages.sprhfr)(recoveredValue82), (com.spire.presentation.packages.sprmy)(arg1), (java.util.ArrayList)(arg2), (java.lang.String)(recoveredValue85));
                           recoveredValue83[recoveredValue19] = recoveredValue86;
                           long[] recoveredValue87 = ((com.spire.presentation.packages.sprsjca)(this)).spr_u201C_;
                           int recoveredValue88 = recoveredValue84 + (1);
                           java.lang.String recoveredValue89 = "y";
                           long recoveredValue90 = com.spire.presentation.packages.sprsjca.spr_u203B__u2156_((com.spire.presentation.packages.sprhfr)(recoveredValue82), (com.spire.presentation.packages.sprmy)(arg1), (java.util.ArrayList)(arg2), (java.lang.String)(recoveredValue89));
                           recoveredValue87[recoveredValue84] = recoveredValue90;
                           int recoveredValue91 = (int)(recoveredValue56);
                           int recoveredValue92 = (int)(recoveredValue88);
                           recoveredValue18 = recoveredValue91;
                           recoveredValue19 = recoveredValue92;
                           continue looprecoveredValue20;
                           }
                           case 4: {
                           long[] recoveredValue93 = ((com.spire.presentation.packages.sprsjca)(this)).spr_u201C_;
                           int recoveredValue94 = recoveredValue19 + (1);
                           java.lang.String recoveredValue95 = "wR";
                           long recoveredValue96 = com.spire.presentation.packages.sprsjca.spr_u203B__u2156_((com.spire.presentation.packages.sprhfr)(recoveredValue49), (com.spire.presentation.packages.sprmy)(arg1), (java.util.ArrayList)(arg2), (java.lang.String)(recoveredValue95));
                           recoveredValue93[recoveredValue19] = recoveredValue96;
                           long[] recoveredValue97 = ((com.spire.presentation.packages.sprsjca)(this)).spr_u201C_;
                           int recoveredValue98 = recoveredValue94 + (1);
                           java.lang.String recoveredValue99 = "hR";
                           long recoveredValue100 = com.spire.presentation.packages.sprsjca.spr_u203B__u2156_((com.spire.presentation.packages.sprhfr)(recoveredValue49), (com.spire.presentation.packages.sprmy)(arg1), (java.util.ArrayList)(arg2), (java.lang.String)(recoveredValue99));
                           recoveredValue97[recoveredValue94] = recoveredValue100;
                           long[] recoveredValue101 = ((com.spire.presentation.packages.sprsjca)(this)).spr_u201C_;
                           int recoveredValue102 = recoveredValue98 + (1);
                           java.lang.String recoveredValue103 = "stAng";
                           long recoveredValue104 = com.spire.presentation.packages.sprsjca.spr_u203B__u2156_((com.spire.presentation.packages.sprhfr)(recoveredValue49), (com.spire.presentation.packages.sprmy)(arg1), (java.util.ArrayList)(arg2), (java.lang.String)(recoveredValue103));
                           recoveredValue101[recoveredValue98] = recoveredValue104;
                           long[] recoveredValue105 = ((com.spire.presentation.packages.sprsjca)(this)).spr_u201C_;
                           int recoveredValue106 = recoveredValue102 + (1);
                           java.lang.String recoveredValue107 = "swAng";
                           long recoveredValue108 = com.spire.presentation.packages.sprsjca.spr_u203B__u2156_((com.spire.presentation.packages.sprhfr)(recoveredValue49), (com.spire.presentation.packages.sprmy)(arg1), (java.util.ArrayList)(arg2), (java.lang.String)(recoveredValue107));
                           recoveredValue105[recoveredValue102] = recoveredValue108;
                           int recoveredValue109 = (int)(recoveredValue56);
                           int recoveredValue110 = (int)(recoveredValue106);
                           recoveredValue18 = recoveredValue109;
                           recoveredValue19 = recoveredValue110;
                           continue looprecoveredValue20;
                           }
                           case 5: {
                           java.lang.String recoveredValue111 = "pt";
                           com.spire.presentation.packages.sprhfr[] recoveredValue112 = ((com.spire.presentation.packages.sprhfr)(recoveredValue49)).spr_u2122__u253C_((java.lang.String)(recoveredValue111), (java.lang.String)(recoveredValue2));
                           com.spire.presentation.packages.sprhfr[] recoveredValue113 = recoveredValue112;
                           long[] recoveredValue114 = ((com.spire.presentation.packages.sprsjca)(this)).spr_u201C_;
                           int recoveredValue115 = recoveredValue19 + (1);
                           com.spire.presentation.packages.sprhfr recoveredValue116 = recoveredValue113[0];
                           java.lang.String recoveredValue117 = "x";
                           long recoveredValue118 = com.spire.presentation.packages.sprsjca.spr_u203B__u2156_((com.spire.presentation.packages.sprhfr)(recoveredValue116), (com.spire.presentation.packages.sprmy)(arg1), (java.util.ArrayList)(arg2), (java.lang.String)(recoveredValue117));
                           recoveredValue114[recoveredValue19] = recoveredValue118;
                           long[] recoveredValue119 = ((com.spire.presentation.packages.sprsjca)(this)).spr_u201C_;
                           int recoveredValue120 = recoveredValue115 + (1);
                           com.spire.presentation.packages.sprhfr recoveredValue121 = recoveredValue113[0];
                           java.lang.String recoveredValue122 = "y";
                           long recoveredValue123 = com.spire.presentation.packages.sprsjca.spr_u203B__u2156_((com.spire.presentation.packages.sprhfr)(recoveredValue121), (com.spire.presentation.packages.sprmy)(arg1), (java.util.ArrayList)(arg2), (java.lang.String)(recoveredValue122));
                           recoveredValue119[recoveredValue115] = recoveredValue123;
                           long[] recoveredValue124 = ((com.spire.presentation.packages.sprsjca)(this)).spr_u201C_;
                           int recoveredValue125 = recoveredValue120 + (1);
                           com.spire.presentation.packages.sprhfr recoveredValue126 = recoveredValue113[1];
                           java.lang.String recoveredValue127 = "x";
                           long recoveredValue128 = com.spire.presentation.packages.sprsjca.spr_u203B__u2156_((com.spire.presentation.packages.sprhfr)(recoveredValue126), (com.spire.presentation.packages.sprmy)(arg1), (java.util.ArrayList)(arg2), (java.lang.String)(recoveredValue127));
                           recoveredValue124[recoveredValue120] = recoveredValue128;
                           long[] recoveredValue129 = ((com.spire.presentation.packages.sprsjca)(this)).spr_u201C_;
                           int recoveredValue130 = recoveredValue125 + (1);
                           com.spire.presentation.packages.sprhfr recoveredValue131 = recoveredValue113[1];
                           java.lang.String recoveredValue132 = "y";
                           long recoveredValue133 = com.spire.presentation.packages.sprsjca.spr_u203B__u2156_((com.spire.presentation.packages.sprhfr)(recoveredValue131), (com.spire.presentation.packages.sprmy)(arg1), (java.util.ArrayList)(arg2), (java.lang.String)(recoveredValue132));
                           recoveredValue129[recoveredValue125] = recoveredValue133;
                           int recoveredValue134 = (int)(recoveredValue56);
                           int recoveredValue135 = (int)(recoveredValue130);
                           recoveredValue18 = recoveredValue134;
                           recoveredValue19 = recoveredValue135;
                           continue looprecoveredValue20;
                           }
                           case 6: {
                           java.lang.String recoveredValue136 = "pt";
                           com.spire.presentation.packages.sprhfr[] recoveredValue137 = ((com.spire.presentation.packages.sprhfr)(recoveredValue49)).spr_u2122__u253C_((java.lang.String)(recoveredValue136), (java.lang.String)(recoveredValue2));
                           com.spire.presentation.packages.sprhfr[] recoveredValue138 = recoveredValue137;
                           long[] recoveredValue139 = ((com.spire.presentation.packages.sprsjca)(this)).spr_u201C_;
                           int recoveredValue140 = recoveredValue19 + (1);
                           com.spire.presentation.packages.sprhfr recoveredValue141 = recoveredValue138[0];
                           java.lang.String recoveredValue142 = "x";
                           long recoveredValue143 = com.spire.presentation.packages.sprsjca.spr_u203B__u2156_((com.spire.presentation.packages.sprhfr)(recoveredValue141), (com.spire.presentation.packages.sprmy)(arg1), (java.util.ArrayList)(arg2), (java.lang.String)(recoveredValue142));
                           recoveredValue139[recoveredValue19] = recoveredValue143;
                           long[] recoveredValue144 = ((com.spire.presentation.packages.sprsjca)(this)).spr_u201C_;
                           int recoveredValue145 = recoveredValue140 + (1);
                           com.spire.presentation.packages.sprhfr recoveredValue146 = recoveredValue138[0];
                           java.lang.String recoveredValue147 = "y";
                           long recoveredValue148 = com.spire.presentation.packages.sprsjca.spr_u203B__u2156_((com.spire.presentation.packages.sprhfr)(recoveredValue146), (com.spire.presentation.packages.sprmy)(arg1), (java.util.ArrayList)(arg2), (java.lang.String)(recoveredValue147));
                           recoveredValue144[recoveredValue140] = recoveredValue148;
                           long[] recoveredValue149 = ((com.spire.presentation.packages.sprsjca)(this)).spr_u201C_;
                           int recoveredValue150 = recoveredValue145 + (1);
                           com.spire.presentation.packages.sprhfr recoveredValue151 = recoveredValue138[1];
                           java.lang.String recoveredValue152 = "x";
                           long recoveredValue153 = com.spire.presentation.packages.sprsjca.spr_u203B__u2156_((com.spire.presentation.packages.sprhfr)(recoveredValue151), (com.spire.presentation.packages.sprmy)(arg1), (java.util.ArrayList)(arg2), (java.lang.String)(recoveredValue152));
                           recoveredValue149[recoveredValue145] = recoveredValue153;
                           long[] recoveredValue154 = ((com.spire.presentation.packages.sprsjca)(this)).spr_u201C_;
                           int recoveredValue155 = recoveredValue150 + (1);
                           com.spire.presentation.packages.sprhfr recoveredValue156 = recoveredValue138[1];
                           java.lang.String recoveredValue157 = "y";
                           long recoveredValue158 = com.spire.presentation.packages.sprsjca.spr_u203B__u2156_((com.spire.presentation.packages.sprhfr)(recoveredValue156), (com.spire.presentation.packages.sprmy)(arg1), (java.util.ArrayList)(arg2), (java.lang.String)(recoveredValue157));
                           recoveredValue154[recoveredValue150] = recoveredValue158;
                           long[] recoveredValue159 = ((com.spire.presentation.packages.sprsjca)(this)).spr_u201C_;
                           int recoveredValue160 = recoveredValue155 + (1);
                           com.spire.presentation.packages.sprhfr recoveredValue161 = recoveredValue138[2];
                           java.lang.String recoveredValue162 = "x";
                           long recoveredValue163 = com.spire.presentation.packages.sprsjca.spr_u203B__u2156_((com.spire.presentation.packages.sprhfr)(recoveredValue161), (com.spire.presentation.packages.sprmy)(arg1), (java.util.ArrayList)(arg2), (java.lang.String)(recoveredValue162));
                           recoveredValue159[recoveredValue155] = recoveredValue163;
                           long[] recoveredValue164 = ((com.spire.presentation.packages.sprsjca)(this)).spr_u201C_;
                           int recoveredValue165 = recoveredValue160 + (1);
                           com.spire.presentation.packages.sprhfr recoveredValue166 = recoveredValue138[2];
                           java.lang.String recoveredValue167 = "y";
                           long recoveredValue168 = com.spire.presentation.packages.sprsjca.spr_u203B__u2156_((com.spire.presentation.packages.sprhfr)(recoveredValue166), (com.spire.presentation.packages.sprmy)(arg1), (java.util.ArrayList)(arg2), (java.lang.String)(recoveredValue167));
                           recoveredValue164[recoveredValue160] = recoveredValue168;
                           int recoveredValue169 = (int)(recoveredValue56);
                           int recoveredValue170 = (int)(recoveredValue165);
                           recoveredValue18 = recoveredValue169;
                           recoveredValue19 = recoveredValue170;
                           continue looprecoveredValue20;
                           }
                           default: {
                           int recoveredValue171 = (int)(recoveredValue56);
                           int recoveredValue172 = (int)(recoveredValue19);
                           recoveredValue18 = recoveredValue171;
                           recoveredValue19 = recoveredValue172;
                           continue looprecoveredValue20;
                           }
                        }
                     } else {
                        java.util.Iterator recoveredValue173 = (java.util.Iterator)(recoveredValue17);
                        recoveredValue21 = recoveredValue173;
                        continue looprecoveredValue22;
                     }
                  }
               }
            }
         } else {
            java.lang.Object recoveredValue174 = ((java.util.Iterator)(recoveredValue6)).next();
            com.spire.presentation.packages.sprkgr recoveredValue175 = (com.spire.presentation.packages.sprkgr)((java.lang.Object)(recoveredValue174));
            com.spire.presentation.packages.sprkgr recoveredValue176 = recoveredValue175;
            java.lang.Class recoveredValue177 = com.spire.presentation.packages.sprhfr.class;
            java.lang.Object recoveredValue178 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue175), (java.lang.Class)(recoveredValue177));
            com.spire.presentation.packages.sprhfr recoveredValue179 = (com.spire.presentation.packages.sprhfr)((java.lang.Object)(recoveredValue178));
            com.spire.presentation.packages.sprhfr recoveredValue180 = recoveredValue179;
            if (recoveredValue179 != null) {
               com.spire.presentation.packages.sprusca recoveredValue181 = com.spire.presentation.packages.sprsjca.spr_u2020_;
               java.lang.String recoveredValue182 = ((com.spire.presentation.packages.sprhfr)(recoveredValue180)).spr_u25A7__u253B_();
               int recoveredValue183 = ((com.spire.presentation.packages.sprusca)(recoveredValue181)).spr_u2327__u2157_((java.lang.String)(recoveredValue182));
               switch ((int)(recoveredValue183)) {
                  case 0: {
                  int recoveredValue184 = recoveredValue7 + (1);
                  int recoveredValue185 = (int)(recoveredValue184);
                  int recoveredValue186 = (int)(recoveredValue8);
                  java.util.Iterator recoveredValue187 = (java.util.Iterator)(recoveredValue6);
                  recoveredValue7 = recoveredValue185;
                  recoveredValue8 = recoveredValue186;
                  recoveredValue9 = recoveredValue187;
                  continue looprecoveredValue10;
                  }
                  case 1: {
                  int recoveredValue188 = recoveredValue8 + (2);
                  int recoveredValue189 = (int)(recoveredValue188);
                  looprecoveredValue190: while (true) {
                     if (0 != 0) {
                        int recoveredValue191 = (int)(recoveredValue189);
                        recoveredValue189 = recoveredValue191;
                        continue looprecoveredValue190;
                     } else {
                        int recoveredValue192 = recoveredValue7 + (1);
                        int recoveredValue193 = (int)(recoveredValue192);
                        int recoveredValue194 = (int)(recoveredValue189);
                        java.util.Iterator recoveredValue195 = (java.util.Iterator)(recoveredValue6);
                        recoveredValue7 = recoveredValue193;
                        recoveredValue8 = recoveredValue194;
                        recoveredValue9 = recoveredValue195;
                        continue looprecoveredValue10;
                     }
                  }
                  }
                  case 2: {
                  int recoveredValue196 = recoveredValue8 + (2);
                  int recoveredValue197 = recoveredValue7 + (1);
                  int recoveredValue198 = (int)(recoveredValue197);
                  int recoveredValue199 = (int)(recoveredValue196);
                  java.util.Iterator recoveredValue200 = (java.util.Iterator)(recoveredValue6);
                  recoveredValue7 = recoveredValue198;
                  recoveredValue8 = recoveredValue199;
                  recoveredValue9 = recoveredValue200;
                  continue looprecoveredValue10;
                  }
                  case 3: {
                  int recoveredValue201 = recoveredValue8 + (4);
                  int recoveredValue202 = recoveredValue7 + (1);
                  int recoveredValue203 = (int)(recoveredValue202);
                  int recoveredValue204 = (int)(recoveredValue201);
                  java.util.Iterator recoveredValue205 = (java.util.Iterator)(recoveredValue6);
                  recoveredValue7 = recoveredValue203;
                  recoveredValue8 = recoveredValue204;
                  recoveredValue9 = recoveredValue205;
                  continue looprecoveredValue10;
                  }
                  case 4: {
                  int recoveredValue206 = recoveredValue8 + (4);
                  int recoveredValue207 = recoveredValue7 + (1);
                  int recoveredValue208 = (int)(recoveredValue207);
                  int recoveredValue209 = (int)(recoveredValue206);
                  java.util.Iterator recoveredValue210 = (java.util.Iterator)(recoveredValue6);
                  recoveredValue7 = recoveredValue208;
                  recoveredValue8 = recoveredValue209;
                  recoveredValue9 = recoveredValue210;
                  continue looprecoveredValue10;
                  }
                  case 5: {
                  int recoveredValue211 = recoveredValue8 + (6);
                  int recoveredValue212 = recoveredValue7 + (1);
                  int recoveredValue213 = (int)(recoveredValue212);
                  int recoveredValue214 = (int)(recoveredValue211);
                  java.util.Iterator recoveredValue215 = (java.util.Iterator)(recoveredValue6);
                  recoveredValue7 = recoveredValue213;
                  recoveredValue8 = recoveredValue214;
                  recoveredValue9 = recoveredValue215;
                  continue looprecoveredValue10;
                  }
                  default: {
                  int recoveredValue216 = recoveredValue7 + (1);
                  int recoveredValue217 = (int)(recoveredValue216);
                  int recoveredValue218 = (int)(recoveredValue8);
                  java.util.Iterator recoveredValue219 = (java.util.Iterator)(recoveredValue6);
                  recoveredValue7 = recoveredValue217;
                  recoveredValue8 = recoveredValue218;
                  recoveredValue9 = recoveredValue219;
                  continue looprecoveredValue10;
                  }
               }
            } else {
               int recoveredValue220 = (int)(recoveredValue7);
               int recoveredValue221 = (int)(recoveredValue8);
               java.util.Iterator recoveredValue222 = (java.util.Iterator)(recoveredValue6);
               recoveredValue7 = recoveredValue220;
               recoveredValue8 = recoveredValue221;
               recoveredValue9 = recoveredValue222;
               continue looprecoveredValue10;
            }
         }
      }
   }

   public sprsjca(com.spire.presentation.packages.sprwica[] arg0, long[] arg1, long arg2, long arg3, com.spire.presentation.packages.sprlpca arg4, boolean arg5, boolean arg6) {
      super();
      this.spr_u203C_ = 0L;
      this.spr_u2026_ = 0L;
      com.spire.presentation.packages.sprlpca recoveredValue0 = com.spire.presentation.packages.sprlpca.spr_u203C_;
      this.spr_u2018_ = recoveredValue0;
      this.spr_u00B6_ = ((1 & 1) != 0);
      this.spr_u00A9_ = ((1 & 1) != 0);
      this.spr_u203C_ = arg2;
      this.spr_u2026_ = arg3;
      this.spr_u2031_ = arg0;
      this.spr_u201C_ = arg1;
      this.spr_u2018_ = arg4;
      this.spr_u00B6_ = arg5;
      this.spr_u00A9_ = arg6;
      return;
   }

   public sprsjca(com.spire.presentation.packages.sprwvn arg0, long arg1, long arg2) {
      super();
      this.spr_u203C_ = 0L;
      this.spr_u2026_ = 0L;
      com.spire.presentation.packages.sprlpca recoveredValue0 = com.spire.presentation.packages.sprlpca.spr_u203C_;
      this.spr_u2018_ = recoveredValue0;
      this.spr_u00B6_ = ((1 & 1) != 0);
      this.spr_u00A9_ = ((1 & 1) != 0);
      int recoveredValue1 = ((com.spire.presentation.packages.sprwvn)(arg0)).size();
      com.spire.presentation.packages.sprwica[] recoveredValue2 = new com.spire.presentation.packages.sprwica[recoveredValue1];
      this.spr_u2031_ = recoveredValue2;
      int recoveredValue3 = ((com.spire.presentation.packages.sprwvn)(arg0)).size();
      int recoveredValue4 = (recoveredValue3 * 2);
      long[] recoveredValue5 = new long[recoveredValue4];
      this.spr_u201C_ = recoveredValue5;
      int recoveredValue6 = 0;
      int recoveredValue7 = 0;
      int[] recoveredValue8 = new int[2];
      int[] recoveredValue9 = recoveredValue8;
      int recoveredValue10 = 0;
      int recoveredValue11 = (int)(recoveredValue6);
      int recoveredValue12 = (int)(recoveredValue7);
      int[] recoveredValue13 = (int[])(recoveredValue9);
      int recoveredValue14 = (int)(recoveredValue10);
      int recoveredValue15 = (int)(0);
      looprecoveredValue16: while (true) {
         int recoveredValue17 = ((com.spire.presentation.packages.sprwvn)(arg0)).size();
         if (recoveredValue15 >= recoveredValue17) {
            this.spr_u203C_ = arg1;
            this.spr_u2026_ = arg2;
            return;
         } else {
            int recoveredValue27;
            joinrecoveredValue18: {
      if (recoveredValue14 != 0) {
               com.spire.presentation.packages.sprwica[] recoveredValue19 = ((com.spire.presentation.packages.sprsjca)(this)).spr_u2031_;
               com.spire.presentation.packages.sprwica recoveredValue20 = com.spire.presentation.packages.sprwica.spr_u201D_;
               int recoveredValue21 = recoveredValue11 + (1);
               ((java.lang.Object[])(recoveredValue19))[recoveredValue11] = recoveredValue20;
               recoveredValue27 = (int)(recoveredValue21);
               break joinrecoveredValue18;
            } else {
               com.spire.presentation.packages.sprwica[] recoveredValue23 = ((com.spire.presentation.packages.sprsjca)(this)).spr_u2031_;
               com.spire.presentation.packages.sprwica recoveredValue24 = com.spire.presentation.packages.sprwica.spr_u2019_;
               int recoveredValue25 = recoveredValue11 + (1);
               ((java.lang.Object[])(recoveredValue23))[recoveredValue11] = recoveredValue24;
               recoveredValue27 = (int)(recoveredValue25);
               break joinrecoveredValue18;
            }
            }
            java.lang.Object recoveredValue28 = ((com.spire.presentation.packages.sprwvn)(arg0)).get((int)(recoveredValue14));
            int[] recoveredValue29 = (int[])((java.lang.Object)(recoveredValue28));
            int[] recoveredValue30 = (int[])((java.lang.Object)(recoveredValue29));
            int[] recoveredValue31 = recoveredValue30;
            long[] recoveredValue32 = ((com.spire.presentation.packages.sprsjca)(this)).spr_u201C_;
            int recoveredValue33 = recoveredValue12 + (1);
            int recoveredValue34 = recoveredValue31[0];
            long recoveredValue35 = (long)(recoveredValue34);
            recoveredValue32[recoveredValue12] = recoveredValue35;
            long[] recoveredValue36 = ((com.spire.presentation.packages.sprsjca)(this)).spr_u201C_;
            int recoveredValue37 = recoveredValue33 + (1);
            int recoveredValue38 = recoveredValue31[1];
            long recoveredValue39 = (long)(recoveredValue38);
            int recoveredValue40 = recoveredValue14 + (1);
            recoveredValue36[recoveredValue33] = recoveredValue39;
            int recoveredValue41 = (int)(recoveredValue27);
            int recoveredValue42 = (int)(recoveredValue37);
            int[] recoveredValue43 = (int[])(recoveredValue31);
            int recoveredValue44 = (int)(recoveredValue40);
            int recoveredValue45 = (int)(recoveredValue40);
            recoveredValue11 = recoveredValue41;
            recoveredValue12 = recoveredValue42;
            recoveredValue13 = recoveredValue43;
            recoveredValue14 = recoveredValue44;
            recoveredValue15 = recoveredValue45;
            continue looprecoveredValue16;
         }
      }
   }

   public sprsjca(java.lang.String arg0, long arg1, long arg2, com.spire.presentation.packages.sprmy arg3, java.util.ArrayList arg4, com.spire.presentation.packages.spralq arg5) throws com.spire.presentation.DocumentReadException {
      java.lang.String recoveredValue0 = "\be\u0011g\u0015h\u001ej\u0002w\u0007q\u0005s\u000b}\ty\bz\u0012f\u0010b\u001fi\u001du\u0000p\u0006r\u0004|\n~\u000e\u000f";
      super();
      this.spr_u203C_ = 0L;
      this.spr_u2026_ = 0L;
      com.spire.presentation.packages.sprlpca recoveredValue1 = com.spire.presentation.packages.sprlpca.spr_u203C_;
      this.spr_u2018_ = recoveredValue1;
      this.spr_u00B6_ = ((1 & 1) != 0);
      this.spr_u00A9_ = ((1 & 1) != 0);
      java.lang.String recoveredValue2 = com.spire.presentation.packages.spragj.spr_u2156__u201C_((java.lang.String)(recoveredValue0));
      com.spire.presentation.packages.sprawha recoveredValue3 = com.spire.presentation.packages.sprruha.spr_u2540__u21C6__uFEFF__u2014_((java.lang.String)(arg0), (java.lang.String)(recoveredValue2));
      com.spire.presentation.packages.sprawha recoveredValue4 = recoveredValue3;
      char[] recoveredValue5 = new char[2];
      recoveredValue5[0] = (char)(32);
      recoveredValue5[1] = (char)(44);
      char[] recoveredValue6 = recoveredValue5;
      int recoveredValue7 = ((com.spire.presentation.packages.sprawha)(recoveredValue4)).spr_u2593__u00AC_();
      char[] recoveredValue8 = new char[recoveredValue7];
      char[] recoveredValue9 = recoveredValue8;
      int recoveredValue10 = ((com.spire.presentation.packages.sprawha)(recoveredValue4)).spr_u2593__u00AC_();
      java.lang.String[][] recoveredValue11 = new java.lang.String[recoveredValue10][];
      java.lang.String[][] recoveredValue12 = recoveredValue11;
      int recoveredValue13 = 0;
      int recoveredValue14 = 0;
      int recoveredValue15 = 0;
      int recoveredValue16 = (int)(recoveredValue13);
      int recoveredValue17 = (int)(recoveredValue14);
      int recoveredValue18 = (int)(recoveredValue15);
      int recoveredValue19 = (int)(0);
      looprecoveredValue20: while (true) {
         int recoveredValue21 = ((com.spire.presentation.packages.sprawha)(recoveredValue4)).spr_u2593__u00AC_();
         if (recoveredValue19 >= recoveredValue21) {
            long[] recoveredValue22 = new long[recoveredValue17];
            this.spr_u201C_ = recoveredValue22;
            com.spire.presentation.packages.sprwica[] recoveredValue23 = new com.spire.presentation.packages.sprwica[recoveredValue16];
            this.spr_u2031_ = recoveredValue23;
            int recoveredValue24 = 0;
            int recoveredValue25 = 0;
            long recoveredValue26 = 0L;
            long recoveredValue27 = 0L;
            long recoveredValue28 = 0L;
            long recoveredValue29 = 0L;
            int recoveredValue30 = 0;
            int recoveredValue31 = 0;
            long[] recoveredValue32 = new long[4];
            recoveredValue32[0] = 16200000L;
            recoveredValue32[1] = 16200000L;
            recoveredValue32[2] = 5400000L;
            recoveredValue32[3] = 5400000L;
            long[] recoveredValue33 = recoveredValue32;
            long[] recoveredValue34 = new long[4];
            recoveredValue34[0] = 0L;
            recoveredValue34[1] = 10800000L;
            recoveredValue34[2] = 10800000L;
            recoveredValue34[3] = 0L;
            long[] recoveredValue35 = recoveredValue34;
            long[] recoveredValue36 = new long[8];
            long[] recoveredValue37 = recoveredValue36;
            int recoveredValue38 = 0;
            int recoveredValue39 = 0;
            int recoveredValue40 = (int)(recoveredValue25);
            int recoveredValue41 = (int)(recoveredValue24);
            int recoveredValue42 = (int)(recoveredValue39);
            long recoveredValue43 = (long)(recoveredValue26);
            long recoveredValue44 = (long)(recoveredValue27);
            long recoveredValue45 = (long)(recoveredValue28);
            long recoveredValue46 = (long)(recoveredValue29);
            int recoveredValue47 = (int)(recoveredValue30);
            int recoveredValue48 = (int)(recoveredValue31);
            int recoveredValue49 = (int)(recoveredValue38);
            int recoveredValue50 = (int)(0);
            looprecoveredValue51: while (true) {
               int recoveredValue52 = ((com.spire.presentation.packages.sprawha)(recoveredValue4)).spr_u2593__u00AC_();
               if (recoveredValue50 >= recoveredValue52) {
                  int recoveredValue53 = (arg1 > 0L ? 1 : arg1 == 0L ? 0 : -1);
                  long recoveredValue57;
                  joinrecoveredValue54: {
            if (recoveredValue53 == 0) {
                     recoveredValue57 = (long)(21600L);
                     break joinrecoveredValue54;
                  } else {
                     recoveredValue57 = (long)(arg1);
                     break joinrecoveredValue54;
                  }
                  }
                  this.spr_u203C_ = recoveredValue57;
                  int recoveredValue58 = (arg2 > 0L ? 1 : arg2 == 0L ? 0 : -1);
                  long recoveredValue62;
                  joinrecoveredValue59: {
            if (recoveredValue58 == 0) {
                     recoveredValue62 = (long)(21600L);
                     break joinrecoveredValue59;
                  } else {
                     recoveredValue62 = (long)(arg2);
                     break joinrecoveredValue59;
                  }
                  }
                  this.spr_u2026_ = recoveredValue62;
                  return;
               } else {
                  com.spire.presentation.packages.sprxwha recoveredValue63 = ((com.spire.presentation.packages.sprawha)(recoveredValue4)).spr_u2534_((int)(recoveredValue42));
                  java.lang.String recoveredValue64 = ((com.spire.presentation.packages.sprxwha)(recoveredValue63)).spr_u2540_();
                  char recoveredValue65 = ((java.lang.String)(recoveredValue64)).charAt((int)(0));
                  recoveredValue9[recoveredValue42] = recoveredValue65;
                  com.spire.presentation.packages.sprxwha recoveredValue66 = ((com.spire.presentation.packages.sprawha)(recoveredValue4)).spr_u2534_((int)(recoveredValue42));
                  java.lang.String recoveredValue67 = ((com.spire.presentation.packages.sprxwha)(recoveredValue66)).spr_u2540_();
                  java.lang.String recoveredValue68 = ((java.lang.String)(recoveredValue67)).substring((int)(1));
                  java.lang.String recoveredValue69 = com.spire.presentation.packages.sprraia.spr_u2542__u222B__uFEFF__u2014_((java.lang.String)(recoveredValue68));
                  java.lang.String[] recoveredValue70 = com.spire.presentation.packages.sprraia.spr_u257C__u222B__uFEFF__u2014_((java.lang.String)(recoveredValue69), (char[])(recoveredValue6));
                  ((java.lang.Object[])(recoveredValue12))[recoveredValue42] = recoveredValue70;
                  char recoveredValue71 = recoveredValue9[recoveredValue42];
                  switch ((int)(recoveredValue71)) {
                     case 65: case 66: case 86: case 87: {
                     int recoveredValue72 = (int)(recoveredValue40);
                     int recoveredValue73 = (int)(recoveredValue41);
                     long recoveredValue74 = (long)(recoveredValue43);
                     long recoveredValue75 = (long)(recoveredValue44);
                     int recoveredValue76 = (int)(recoveredValue47);
                     int recoveredValue77 = (int)(recoveredValue48);
                     int recoveredValue78 = (int)(recoveredValue49);
                     int recoveredValue79 = (int)(0);
                     looprecoveredValue80: while (true) {
                        if (0 != 0) {
                           int recoveredValue81 = (int)(recoveredValue72);
                           int recoveredValue82 = (int)(recoveredValue73);
                           long recoveredValue83 = (long)(recoveredValue74);
                           long recoveredValue84 = (long)(recoveredValue75);
                           int recoveredValue85 = (int)(recoveredValue76);
                           int recoveredValue86 = (int)(recoveredValue77);
                           int recoveredValue87 = (int)(recoveredValue78);
                           int recoveredValue88 = (int)(recoveredValue79);
                           recoveredValue72 = recoveredValue81;
                           recoveredValue73 = recoveredValue82;
                           recoveredValue74 = recoveredValue83;
                           recoveredValue75 = recoveredValue84;
                           recoveredValue76 = recoveredValue85;
                           recoveredValue77 = recoveredValue86;
                           recoveredValue78 = recoveredValue87;
                           recoveredValue79 = recoveredValue88;
                           continue looprecoveredValue80;
                        } else {
                           int recoveredValue89 = recoveredValue79;
                           int recoveredValue90 = 0;
                           int recoveredValue91 = (int)(recoveredValue76);
                           int recoveredValue92 = (int)(recoveredValue89);
                           int recoveredValue93 = (int)(recoveredValue90);
                           int recoveredValue94 = (int)(0);
                           looprecoveredValue95: while (true) {
                              java.lang.String[] recoveredValue96 = recoveredValue12[recoveredValue42];
                              int recoveredValue97 = recoveredValue96.length;
                              if (recoveredValue94 >= recoveredValue97) {
                                 com.spire.presentation.packages.sprwica[] recoveredValue98 = ((com.spire.presentation.packages.sprsjca)(this)).spr_u2031_;
                                 com.spire.presentation.packages.sprwica recoveredValue99 = com.spire.presentation.packages.sprwica.spr_u2026_;
                                 int recoveredValue100 = recoveredValue72 + (1);
                                 ((java.lang.Object[])(recoveredValue98))[recoveredValue72] = recoveredValue99;
                                 long recoveredValue101 = recoveredValue37[0];
                                 long recoveredValue102 = recoveredValue37[1];
                                 long recoveredValue103 = recoveredValue37[2];
                                 long recoveredValue104 = recoveredValue37[3];
                                 long recoveredValue105 = recoveredValue37[4];
                                 long recoveredValue106 = recoveredValue37[5];
                                 int recoveredValue107 = ((com.spire.presentation.packages.sprsjca)(this)).spr_u2557__u2156_((long)(recoveredValue101), (long)(recoveredValue102), (long)(recoveredValue103), (long)(recoveredValue104), (long)(recoveredValue105), (long)(recoveredValue106));
                                 int recoveredValue108 = recoveredValue107;
                                 long recoveredValue109 = recoveredValue37[0];
                                 long recoveredValue110 = recoveredValue37[1];
                                 long recoveredValue111 = recoveredValue37[2];
                                 long recoveredValue112 = recoveredValue37[3];
                                 long recoveredValue113 = recoveredValue37[6];
                                 long recoveredValue114 = recoveredValue37[7];
                                 int recoveredValue115 = ((com.spire.presentation.packages.sprsjca)(this)).spr_u2557__u2156_((long)(recoveredValue109), (long)(recoveredValue110), (long)(recoveredValue111), (long)(recoveredValue112), (long)(recoveredValue113), (long)(recoveredValue114));
                                 int recoveredValue116 = recoveredValue115;
                                 long[] recoveredValue117 = ((com.spire.presentation.packages.sprsjca)(this)).spr_u201C_;
                                 int recoveredValue118 = recoveredValue73 + (1);
                                 long recoveredValue119 = recoveredValue37[2];
                                 long recoveredValue120 = recoveredValue37[0];
                                 long recoveredValue121 = (recoveredValue119 - recoveredValue120);
                                 recoveredValue117[recoveredValue73] = recoveredValue121;
                                 long[] recoveredValue122 = ((com.spire.presentation.packages.sprsjca)(this)).spr_u201C_;
                                 int recoveredValue123 = recoveredValue118 + (1);
                                 long recoveredValue124 = recoveredValue37[3];
                                 long recoveredValue125 = recoveredValue37[1];
                                 long recoveredValue126 = (recoveredValue124 - recoveredValue125);
                                 recoveredValue122[recoveredValue118] = recoveredValue126;
                                 long[] recoveredValue127 = ((com.spire.presentation.packages.sprsjca)(this)).spr_u201C_;
                                 int recoveredValue128 = (recoveredValue108 * 60000);
                                 int recoveredValue129 = recoveredValue123 + (1);
                                 long recoveredValue130 = (long)(recoveredValue128);
                                 recoveredValue127[recoveredValue123] = recoveredValue130;
                                 long[] recoveredValue131 = ((com.spire.presentation.packages.sprsjca)(this)).spr_u201C_;
                                 int recoveredValue132 = (recoveredValue116 - recoveredValue108);
                                 int recoveredValue133 = recoveredValue129 + (1);
                                 int recoveredValue134 = (recoveredValue132 * 60000);
                                 long recoveredValue135 = (long)(recoveredValue134);
                                 recoveredValue131[recoveredValue129] = recoveredValue135;
                                 int recoveredValue136 = recoveredValue42 + (1);
                                 int recoveredValue137 = (int)(recoveredValue100);
                                 int recoveredValue138 = (int)(recoveredValue133);
                                 int recoveredValue139 = (int)(recoveredValue136);
                                 long recoveredValue140 = (long)(recoveredValue74);
                                 long recoveredValue141 = (long)(recoveredValue75);
                                 long recoveredValue142 = (long)(recoveredValue45);
                                 long recoveredValue143 = (long)(recoveredValue46);
                                 int recoveredValue144 = (int)(recoveredValue91);
                                 int recoveredValue145 = (int)(recoveredValue77);
                                 int recoveredValue146 = (int)(recoveredValue78);
                                 int recoveredValue147 = (int)(recoveredValue136);
                                 recoveredValue40 = recoveredValue137;
                                 recoveredValue41 = recoveredValue138;
                                 recoveredValue42 = recoveredValue139;
                                 recoveredValue43 = recoveredValue140;
                                 recoveredValue44 = recoveredValue141;
                                 recoveredValue45 = recoveredValue142;
                                 recoveredValue46 = recoveredValue143;
                                 recoveredValue47 = recoveredValue144;
                                 recoveredValue48 = recoveredValue145;
                                 recoveredValue49 = recoveredValue146;
                                 recoveredValue50 = recoveredValue147;
                                 continue looprecoveredValue51;
                              } else {
                                 java.lang.String[] recoveredValue148 = recoveredValue12[recoveredValue42];
                                 java.lang.String recoveredValue149 = recoveredValue148[recoveredValue93];
                                 char recoveredValue150 = ((java.lang.String)(recoveredValue149)).charAt((int)(0));
                                 char recoveredValue151 = recoveredValue150;
                                 int recoveredValue156;
                                 joinrecoveredValue152: {
                           if (recoveredValue150 < 48) {
                                    recoveredValue156 = (int)(1);
                                    break joinrecoveredValue152;
                                 } else {
                                    if (recoveredValue151 <= 57) {
                                       recoveredValue156 = (int)(0);
                                       break joinrecoveredValue152;
                                    } else {
                                       recoveredValue156 = (int)(1);
                                       break joinrecoveredValue152;
                                    }
                                 }
                                 }
                                 int recoveredValue157 = recoveredValue156;
                                 int recoveredValue158 = recoveredValue92 + (1);
                                 long recoveredValue171;
                                 joinrecoveredValue159: {
                           if (recoveredValue157 == 0) {
                                    java.lang.String[] recoveredValue160 = recoveredValue12[recoveredValue42];
                                    java.lang.String recoveredValue161 = recoveredValue160[recoveredValue93];
                                    int recoveredValue162 = com.spire.presentation.packages.sprpkja.spr_u244A__u06E9__uFEFF__u2014_((java.lang.String)(recoveredValue161));
                                    long recoveredValue163 = (long)(recoveredValue162);
                                    recoveredValue171 = (long)(recoveredValue163);
                                    break joinrecoveredValue159;
                                 } else {
                                    java.lang.String[] recoveredValue165 = recoveredValue12[recoveredValue42];
                                    java.lang.String recoveredValue166 = recoveredValue165[recoveredValue93];
                                    java.lang.Object recoveredValue167 = ((com.spire.presentation.packages.spralq)(arg5)).get((java.lang.Object)(recoveredValue166));
                                    java.lang.Long recoveredValue168 = (java.lang.Long)((java.lang.Object)(recoveredValue167));
                                    long recoveredValue169 = ((java.lang.Long)(recoveredValue168)).longValue();
                                    recoveredValue171 = (long)(recoveredValue169);
                                    break joinrecoveredValue159;
                                 }
                                 }
                                 recoveredValue37[recoveredValue92] = recoveredValue171;
                                 int recoveredValue172 = recoveredValue93 + (1);
                                 int recoveredValue173 = (int)(recoveredValue157);
                                 int recoveredValue174 = (int)(recoveredValue158);
                                 int recoveredValue175 = (int)(recoveredValue172);
                                 int recoveredValue176 = (int)(recoveredValue172);
                                 recoveredValue91 = recoveredValue173;
                                 recoveredValue92 = recoveredValue174;
                                 recoveredValue93 = recoveredValue175;
                                 recoveredValue94 = recoveredValue176;
                                 continue looprecoveredValue95;
                              }
                           }
                        }
                     }
                     }
                     case 67: {
                     int recoveredValue177 = 0;
                     int recoveredValue178 = (int)(recoveredValue40);
                     int recoveredValue179 = (int)(recoveredValue41);
                     int recoveredValue180 = (int)(recoveredValue177);
                     int recoveredValue181 = (int)(0);
                     looprecoveredValue182: while (true) {
                        java.lang.String[] recoveredValue183 = recoveredValue12[recoveredValue42];
                        int recoveredValue184 = recoveredValue183.length;
                        if (recoveredValue181 >= recoveredValue184) {
                           int recoveredValue185 = recoveredValue42 + (1);
                           int recoveredValue186 = (int)(recoveredValue178);
                           int recoveredValue187 = (int)(recoveredValue179);
                           int recoveredValue188 = (int)(recoveredValue185);
                           long recoveredValue189 = (long)(recoveredValue43);
                           long recoveredValue190 = (long)(recoveredValue44);
                           long recoveredValue191 = (long)(recoveredValue45);
                           long recoveredValue192 = (long)(recoveredValue46);
                           int recoveredValue193 = (int)(recoveredValue47);
                           int recoveredValue194 = (int)(recoveredValue48);
                           int recoveredValue195 = (int)(recoveredValue49);
                           int recoveredValue196 = (int)(recoveredValue185);
                           recoveredValue40 = recoveredValue186;
                           recoveredValue41 = recoveredValue187;
                           recoveredValue42 = recoveredValue188;
                           recoveredValue43 = recoveredValue189;
                           recoveredValue44 = recoveredValue190;
                           recoveredValue45 = recoveredValue191;
                           recoveredValue46 = recoveredValue192;
                           recoveredValue47 = recoveredValue193;
                           recoveredValue48 = recoveredValue194;
                           recoveredValue49 = recoveredValue195;
                           recoveredValue50 = recoveredValue196;
                           continue looprecoveredValue51;
                        } else {
                           int recoveredValue197 = (recoveredValue180 % 6);
                           int recoveredValue204;
                           joinrecoveredValue198: {
                     if (recoveredValue197 != 0) {
                              recoveredValue204 = (int)(recoveredValue178);
                              break joinrecoveredValue198;
                           } else {
                              com.spire.presentation.packages.sprwica[] recoveredValue200 = ((com.spire.presentation.packages.sprsjca)(this)).spr_u2031_;
                              com.spire.presentation.packages.sprwica recoveredValue201 = com.spire.presentation.packages.sprwica.spr_u201C_;
                              int recoveredValue202 = recoveredValue178 + (1);
                              ((java.lang.Object[])(recoveredValue200))[recoveredValue178] = recoveredValue201;
                              recoveredValue204 = (int)(recoveredValue202);
                              break joinrecoveredValue198;
                           }
                           }
                           long[] recoveredValue205 = ((com.spire.presentation.packages.sprsjca)(this)).spr_u201C_;
                           int recoveredValue206 = recoveredValue179 + (1);
                           java.lang.String[] recoveredValue207 = recoveredValue12[recoveredValue42];
                           java.lang.String recoveredValue208 = recoveredValue207[recoveredValue180];
                           long recoveredValue209 = com.spire.presentation.packages.sprepr.spr_u2444__u253E_((java.lang.String)(recoveredValue208), (com.spire.presentation.packages.sprmy)(arg3), (java.util.ArrayList)(arg4));
                           int recoveredValue210 = recoveredValue180 + (1);
                           recoveredValue205[recoveredValue179] = recoveredValue209;
                           int recoveredValue211 = (int)(recoveredValue204);
                           int recoveredValue212 = (int)(recoveredValue206);
                           int recoveredValue213 = (int)(recoveredValue210);
                           int recoveredValue214 = (int)(recoveredValue210);
                           recoveredValue178 = recoveredValue211;
                           recoveredValue179 = recoveredValue212;
                           recoveredValue180 = recoveredValue213;
                           recoveredValue181 = recoveredValue214;
                           continue looprecoveredValue182;
                        }
                     }
                     }
                     case 68: case 69: case 71: case 72: case 73: case 74: case 75: case 79: case 80: case 82: default: {
                     int recoveredValue215 = recoveredValue42 + (1);
                     int recoveredValue216 = (int)(recoveredValue40);
                     int recoveredValue217 = (int)(recoveredValue41);
                     int recoveredValue218 = (int)(recoveredValue215);
                     long recoveredValue219 = (long)(recoveredValue43);
                     long recoveredValue220 = (long)(recoveredValue44);
                     long recoveredValue221 = (long)(recoveredValue45);
                     long recoveredValue222 = (long)(recoveredValue46);
                     int recoveredValue223 = (int)(recoveredValue47);
                     int recoveredValue224 = (int)(recoveredValue48);
                     int recoveredValue225 = (int)(recoveredValue49);
                     int recoveredValue226 = (int)(recoveredValue215);
                     recoveredValue40 = recoveredValue216;
                     recoveredValue41 = recoveredValue217;
                     recoveredValue42 = recoveredValue218;
                     recoveredValue43 = recoveredValue219;
                     recoveredValue44 = recoveredValue220;
                     recoveredValue45 = recoveredValue221;
                     recoveredValue46 = recoveredValue222;
                     recoveredValue47 = recoveredValue223;
                     recoveredValue48 = recoveredValue224;
                     recoveredValue49 = recoveredValue225;
                     recoveredValue50 = recoveredValue226;
                     continue looprecoveredValue51;
                     }
                     case 70: {
                     int recoveredValue227 = recoveredValue42 + (1);
                     int recoveredValue228 = (int)(recoveredValue40);
                     int recoveredValue229 = (int)(recoveredValue41);
                     int recoveredValue230 = (int)(recoveredValue227);
                     long recoveredValue231 = (long)(recoveredValue43);
                     long recoveredValue232 = (long)(recoveredValue44);
                     long recoveredValue233 = (long)(recoveredValue45);
                     long recoveredValue234 = (long)(recoveredValue46);
                     int recoveredValue235 = (int)(recoveredValue47);
                     int recoveredValue236 = (int)(recoveredValue48);
                     int recoveredValue237 = (int)(recoveredValue49);
                     int recoveredValue238 = (int)(recoveredValue227);
                     recoveredValue40 = recoveredValue228;
                     recoveredValue41 = recoveredValue229;
                     recoveredValue42 = recoveredValue230;
                     recoveredValue43 = recoveredValue231;
                     recoveredValue44 = recoveredValue232;
                     recoveredValue45 = recoveredValue233;
                     recoveredValue46 = recoveredValue234;
                     recoveredValue47 = recoveredValue235;
                     recoveredValue48 = recoveredValue236;
                     recoveredValue49 = recoveredValue237;
                     recoveredValue50 = recoveredValue238;
                     continue looprecoveredValue51;
                     }
                     case 76: {
                     int recoveredValue239 = 0;
                     int recoveredValue240 = (int)(recoveredValue40);
                     int recoveredValue241 = (int)(recoveredValue41);
                     long recoveredValue242 = (long)(recoveredValue45);
                     long recoveredValue243 = (long)(recoveredValue46);
                     int recoveredValue244 = (int)(recoveredValue47);
                     int recoveredValue245 = (int)(recoveredValue239);
                     int recoveredValue246 = (int)(0);
                     looprecoveredValue247: while (true) {
                        java.lang.String[] recoveredValue248 = recoveredValue12[recoveredValue42];
                        int recoveredValue249 = recoveredValue248.length;
                        if (recoveredValue246 >= recoveredValue249) {
                           int recoveredValue250 = recoveredValue42 + (1);
                           int recoveredValue251 = (int)(recoveredValue240);
                           int recoveredValue252 = (int)(recoveredValue241);
                           int recoveredValue253 = (int)(recoveredValue250);
                           long recoveredValue254 = (long)(recoveredValue43);
                           long recoveredValue255 = (long)(recoveredValue44);
                           long recoveredValue256 = (long)(recoveredValue242);
                           long recoveredValue257 = (long)(recoveredValue243);
                           int recoveredValue258 = (int)(recoveredValue244);
                           int recoveredValue259 = (int)(recoveredValue48);
                           int recoveredValue260 = (int)(recoveredValue49);
                           int recoveredValue261 = (int)(recoveredValue250);
                           recoveredValue40 = recoveredValue251;
                           recoveredValue41 = recoveredValue252;
                           recoveredValue42 = recoveredValue253;
                           recoveredValue43 = recoveredValue254;
                           recoveredValue44 = recoveredValue255;
                           recoveredValue45 = recoveredValue256;
                           recoveredValue46 = recoveredValue257;
                           recoveredValue47 = recoveredValue258;
                           recoveredValue48 = recoveredValue259;
                           recoveredValue49 = recoveredValue260;
                           recoveredValue50 = recoveredValue261;
                           continue looprecoveredValue51;
                        } else {
                           java.lang.String[] recoveredValue262 = recoveredValue12[recoveredValue42];
                           java.lang.String recoveredValue263 = recoveredValue262[recoveredValue245];
                           char recoveredValue264 = ((java.lang.String)(recoveredValue263)).charAt((int)(0));
                           char recoveredValue265 = recoveredValue264;
                           int recoveredValue270;
                           joinrecoveredValue266: {
                     if (recoveredValue264 < 48) {
                              recoveredValue270 = (int)(1);
                              break joinrecoveredValue266;
                           } else {
                              if (recoveredValue265 <= 57) {
                                 recoveredValue270 = (int)(0);
                                 break joinrecoveredValue266;
                              } else {
                                 recoveredValue270 = (int)(1);
                                 break joinrecoveredValue266;
                              }
                           }
                           }
                           int recoveredValue271 = recoveredValue270;
                           int recoveredValue272 = (recoveredValue245 % 2);
                           int recoveredValue279;
                           joinrecoveredValue273: {
                     if (recoveredValue272 != 0) {
                              recoveredValue279 = (int)(recoveredValue240);
                              break joinrecoveredValue273;
                           } else {
                              com.spire.presentation.packages.sprwica[] recoveredValue275 = ((com.spire.presentation.packages.sprsjca)(this)).spr_u2031_;
                              com.spire.presentation.packages.sprwica recoveredValue276 = com.spire.presentation.packages.sprwica.spr_u201D_;
                              int recoveredValue277 = recoveredValue240 + (1);
                              ((java.lang.Object[])(recoveredValue275))[recoveredValue240] = recoveredValue276;
                              recoveredValue279 = (int)(recoveredValue277);
                              break joinrecoveredValue273;
                           }
                           }
                           long[] recoveredValue280 = ((com.spire.presentation.packages.sprsjca)(this)).spr_u201C_;
                           int recoveredValue281 = recoveredValue241 + (1);
                           java.lang.String[] recoveredValue282 = recoveredValue12[recoveredValue42];
                           java.lang.String recoveredValue283 = recoveredValue282[recoveredValue245];
                           long recoveredValue284 = com.spire.presentation.packages.sprepr.spr_u2444__u253E_((java.lang.String)(recoveredValue283), (com.spire.presentation.packages.sprmy)(arg3), (java.util.ArrayList)(arg4));
                           recoveredValue280[recoveredValue241] = recoveredValue284;
                           int recoveredValue285 = (recoveredValue245 % 2);
                           long recoveredValue317;
                           long recoveredValue318;
                           joinrecoveredValue286: {
                     if (recoveredValue285 != 0) {
                              long recoveredValue299;
                              joinrecoveredValue287: {
                        if (recoveredValue271 == 0) {
                                 java.lang.String[] recoveredValue288 = recoveredValue12[recoveredValue42];
                                 java.lang.String recoveredValue289 = recoveredValue288[recoveredValue245];
                                 int recoveredValue290 = com.spire.presentation.packages.sprpkja.spr_u244A__u06E9__uFEFF__u2014_((java.lang.String)(recoveredValue289));
                                 long recoveredValue291 = (long)(recoveredValue290);
                                 recoveredValue299 = (long)(recoveredValue291);
                                 break joinrecoveredValue287;
                              } else {
                                 java.lang.String[] recoveredValue293 = recoveredValue12[recoveredValue42];
                                 java.lang.String recoveredValue294 = recoveredValue293[recoveredValue245];
                                 java.lang.Object recoveredValue295 = ((com.spire.presentation.packages.spralq)(arg5)).get((java.lang.Object)(recoveredValue294));
                                 java.lang.Long recoveredValue296 = (java.lang.Long)((java.lang.Object)(recoveredValue295));
                                 long recoveredValue297 = ((java.lang.Long)(recoveredValue296)).longValue();
                                 recoveredValue299 = (long)(recoveredValue297);
                                 break joinrecoveredValue287;
                              }
                              }
                              long recoveredValue300 = recoveredValue299;
                              recoveredValue317 = (long)(recoveredValue300);
                     recoveredValue318 = (long)(recoveredValue243);
                              break joinrecoveredValue286;
                           } else {
                              long recoveredValue314;
                              joinrecoveredValue302: {
                        if (recoveredValue271 == 0) {
                                 java.lang.String[] recoveredValue303 = recoveredValue12[recoveredValue42];
                                 java.lang.String recoveredValue304 = recoveredValue303[recoveredValue245];
                                 int recoveredValue305 = com.spire.presentation.packages.sprpkja.spr_u244A__u06E9__uFEFF__u2014_((java.lang.String)(recoveredValue304));
                                 long recoveredValue306 = (long)(recoveredValue305);
                                 recoveredValue314 = (long)(recoveredValue306);
                                 break joinrecoveredValue302;
                              } else {
                                 java.lang.String[] recoveredValue308 = recoveredValue12[recoveredValue42];
                                 java.lang.String recoveredValue309 = recoveredValue308[recoveredValue245];
                                 java.lang.Object recoveredValue310 = ((com.spire.presentation.packages.spralq)(arg5)).get((java.lang.Object)(recoveredValue309));
                                 java.lang.Long recoveredValue311 = (java.lang.Long)((java.lang.Object)(recoveredValue310));
                                 long recoveredValue312 = ((java.lang.Long)(recoveredValue311)).longValue();
                                 recoveredValue314 = (long)(recoveredValue312);
                                 break joinrecoveredValue302;
                              }
                              }
                              long recoveredValue315 = recoveredValue314;
                              recoveredValue317 = (long)(recoveredValue242);
                     recoveredValue318 = (long)(recoveredValue315);
                              break joinrecoveredValue286;
                           }
                           }
                           int recoveredValue319 = recoveredValue245 + (1);
                           int recoveredValue320 = (int)(recoveredValue279);
                           int recoveredValue321 = (int)(recoveredValue281);
                           long recoveredValue322 = (long)(recoveredValue317);
                           long recoveredValue323 = (long)(recoveredValue318);
                           int recoveredValue324 = (int)(recoveredValue271);
                           int recoveredValue325 = (int)(recoveredValue319);
                           int recoveredValue326 = (int)(recoveredValue319);
                           recoveredValue240 = recoveredValue320;
                           recoveredValue241 = recoveredValue321;
                           recoveredValue242 = recoveredValue322;
                           recoveredValue243 = recoveredValue323;
                           recoveredValue244 = recoveredValue324;
                           recoveredValue245 = recoveredValue325;
                           recoveredValue246 = recoveredValue326;
                           continue looprecoveredValue247;
                        }
                     }
                     }
                     case 77: {
                     com.spire.presentation.packages.sprwica[] recoveredValue327 = ((com.spire.presentation.packages.sprsjca)(this)).spr_u2031_;
                     com.spire.presentation.packages.sprwica recoveredValue328 = com.spire.presentation.packages.sprwica.spr_u2019_;
                     int recoveredValue329 = recoveredValue40 + (1);
                     ((java.lang.Object[])(recoveredValue327))[recoveredValue40] = recoveredValue328;
                     int recoveredValue330 = 0;
                     int recoveredValue331 = (int)(recoveredValue329);
                     int recoveredValue332 = (int)(recoveredValue41);
                     long recoveredValue333 = (long)(recoveredValue45);
                     long recoveredValue334 = (long)(recoveredValue46);
                     int recoveredValue335 = (int)(recoveredValue47);
                     int recoveredValue336 = (int)(recoveredValue330);
                     int recoveredValue337 = (int)(0);
                     looprecoveredValue338: while (true) {
                        java.lang.String[] recoveredValue339 = recoveredValue12[recoveredValue42];
                        int recoveredValue340 = recoveredValue339.length;
                        if (recoveredValue337 >= recoveredValue340) {
                           int recoveredValue341 = recoveredValue42 + (1);
                           int recoveredValue342 = (int)(recoveredValue331);
                           int recoveredValue343 = (int)(recoveredValue332);
                           int recoveredValue344 = (int)(recoveredValue341);
                           long recoveredValue345 = (long)(recoveredValue43);
                           long recoveredValue346 = (long)(recoveredValue44);
                           long recoveredValue347 = (long)(recoveredValue333);
                           long recoveredValue348 = (long)(recoveredValue334);
                           int recoveredValue349 = (int)(recoveredValue335);
                           int recoveredValue350 = (int)(recoveredValue48);
                           int recoveredValue351 = (int)(recoveredValue49);
                           int recoveredValue352 = (int)(recoveredValue341);
                           recoveredValue40 = recoveredValue342;
                           recoveredValue41 = recoveredValue343;
                           recoveredValue42 = recoveredValue344;
                           recoveredValue43 = recoveredValue345;
                           recoveredValue44 = recoveredValue346;
                           recoveredValue45 = recoveredValue347;
                           recoveredValue46 = recoveredValue348;
                           recoveredValue47 = recoveredValue349;
                           recoveredValue48 = recoveredValue350;
                           recoveredValue49 = recoveredValue351;
                           recoveredValue50 = recoveredValue352;
                           continue looprecoveredValue51;
                        } else {
                           java.lang.String[] recoveredValue353 = recoveredValue12[recoveredValue42];
                           java.lang.String recoveredValue354 = recoveredValue353[recoveredValue336];
                           char recoveredValue355 = ((java.lang.String)(recoveredValue354)).charAt((int)(0));
                           char recoveredValue356 = recoveredValue355;
                           int recoveredValue361;
                           joinrecoveredValue357: {
                     if (recoveredValue355 < 48) {
                              recoveredValue361 = (int)(1);
                              break joinrecoveredValue357;
                           } else {
                              if (recoveredValue356 <= 57) {
                                 recoveredValue361 = (int)(0);
                                 break joinrecoveredValue357;
                              } else {
                                 recoveredValue361 = (int)(1);
                                 break joinrecoveredValue357;
                              }
                           }
                           }
                           int recoveredValue362 = recoveredValue361;
                           int recoveredValue371;
                           joinrecoveredValue363: {
                     if (recoveredValue336 <= 1) {
                              recoveredValue371 = (int)(recoveredValue331);
                              break joinrecoveredValue363;
                           } else {
                              int recoveredValue365 = (recoveredValue336 % 2);
                              if (recoveredValue365 != 0) {
                                 recoveredValue371 = (int)(recoveredValue331);
                                 break joinrecoveredValue363;
                              } else {
                                 com.spire.presentation.packages.sprwica[] recoveredValue367 = ((com.spire.presentation.packages.sprsjca)(this)).spr_u2031_;
                                 com.spire.presentation.packages.sprwica recoveredValue368 = com.spire.presentation.packages.sprwica.spr_u201D_;
                                 int recoveredValue369 = recoveredValue331 + (1);
                                 ((java.lang.Object[])(recoveredValue367))[recoveredValue331] = recoveredValue368;
                                 recoveredValue371 = (int)(recoveredValue369);
                                 break joinrecoveredValue363;
                              }
                           }
                           }
                           long[] recoveredValue372 = ((com.spire.presentation.packages.sprsjca)(this)).spr_u201C_;
                           int recoveredValue373 = recoveredValue332 + (1);
                           java.lang.String[] recoveredValue374 = recoveredValue12[recoveredValue42];
                           java.lang.String recoveredValue375 = recoveredValue374[recoveredValue336];
                           long recoveredValue376 = com.spire.presentation.packages.sprepr.spr_u2444__u253E_((java.lang.String)(recoveredValue375), (com.spire.presentation.packages.sprmy)(arg3), (java.util.ArrayList)(arg4));
                           recoveredValue372[recoveredValue332] = recoveredValue376;
                           int recoveredValue377 = (recoveredValue336 % 2);
                           long recoveredValue409;
                           long recoveredValue410;
                           joinrecoveredValue378: {
                     if (recoveredValue377 != 0) {
                              long recoveredValue391;
                              joinrecoveredValue379: {
                        if (recoveredValue362 == 0) {
                                 java.lang.String[] recoveredValue380 = recoveredValue12[recoveredValue42];
                                 java.lang.String recoveredValue381 = recoveredValue380[recoveredValue336];
                                 int recoveredValue382 = com.spire.presentation.packages.sprpkja.spr_u244A__u06E9__uFEFF__u2014_((java.lang.String)(recoveredValue381));
                                 long recoveredValue383 = (long)(recoveredValue382);
                                 recoveredValue391 = (long)(recoveredValue383);
                                 break joinrecoveredValue379;
                              } else {
                                 java.lang.String[] recoveredValue385 = recoveredValue12[recoveredValue42];
                                 java.lang.String recoveredValue386 = recoveredValue385[recoveredValue336];
                                 java.lang.Object recoveredValue387 = ((com.spire.presentation.packages.spralq)(arg5)).get((java.lang.Object)(recoveredValue386));
                                 java.lang.Long recoveredValue388 = (java.lang.Long)((java.lang.Object)(recoveredValue387));
                                 long recoveredValue389 = ((java.lang.Long)(recoveredValue388)).longValue();
                                 recoveredValue391 = (long)(recoveredValue389);
                                 break joinrecoveredValue379;
                              }
                              }
                              long recoveredValue392 = recoveredValue391;
                              recoveredValue409 = (long)(recoveredValue392);
                     recoveredValue410 = (long)(recoveredValue334);
                              break joinrecoveredValue378;
                           } else {
                              long recoveredValue406;
                              joinrecoveredValue394: {
                        if (recoveredValue362 == 0) {
                                 java.lang.String[] recoveredValue395 = recoveredValue12[recoveredValue42];
                                 java.lang.String recoveredValue396 = recoveredValue395[recoveredValue336];
                                 int recoveredValue397 = com.spire.presentation.packages.sprpkja.spr_u244A__u06E9__uFEFF__u2014_((java.lang.String)(recoveredValue396));
                                 long recoveredValue398 = (long)(recoveredValue397);
                                 recoveredValue406 = (long)(recoveredValue398);
                                 break joinrecoveredValue394;
                              } else {
                                 java.lang.String[] recoveredValue400 = recoveredValue12[recoveredValue42];
                                 java.lang.String recoveredValue401 = recoveredValue400[recoveredValue336];
                                 java.lang.Object recoveredValue402 = ((com.spire.presentation.packages.spralq)(arg5)).get((java.lang.Object)(recoveredValue401));
                                 java.lang.Long recoveredValue403 = (java.lang.Long)((java.lang.Object)(recoveredValue402));
                                 long recoveredValue404 = ((java.lang.Long)(recoveredValue403)).longValue();
                                 recoveredValue406 = (long)(recoveredValue404);
                                 break joinrecoveredValue394;
                              }
                              }
                              long recoveredValue407 = recoveredValue406;
                              recoveredValue409 = (long)(recoveredValue333);
                     recoveredValue410 = (long)(recoveredValue407);
                              break joinrecoveredValue378;
                           }
                           }
                           int recoveredValue411 = recoveredValue336 + (1);
                           int recoveredValue412 = (int)(recoveredValue371);
                           int recoveredValue413 = (int)(recoveredValue373);
                           long recoveredValue414 = (long)(recoveredValue409);
                           long recoveredValue415 = (long)(recoveredValue410);
                           int recoveredValue416 = (int)(recoveredValue362);
                           int recoveredValue417 = (int)(recoveredValue411);
                           int recoveredValue418 = (int)(recoveredValue411);
                           recoveredValue331 = recoveredValue412;
                           recoveredValue332 = recoveredValue413;
                           recoveredValue333 = recoveredValue414;
                           recoveredValue334 = recoveredValue415;
                           recoveredValue335 = recoveredValue416;
                           recoveredValue336 = recoveredValue417;
                           recoveredValue337 = recoveredValue418;
                           continue looprecoveredValue338;
                        }
                     }
                     }
                     case 78: {
                     int recoveredValue419 = recoveredValue42 + (1);
                     int recoveredValue420 = (int)(recoveredValue40);
                     int recoveredValue421 = (int)(recoveredValue41);
                     int recoveredValue422 = (int)(recoveredValue419);
                     long recoveredValue423 = (long)(recoveredValue43);
                     long recoveredValue424 = (long)(recoveredValue44);
                     long recoveredValue425 = (long)(recoveredValue45);
                     long recoveredValue426 = (long)(recoveredValue46);
                     int recoveredValue427 = (int)(recoveredValue47);
                     int recoveredValue428 = (int)(recoveredValue48);
                     int recoveredValue429 = (int)(recoveredValue49);
                     int recoveredValue430 = (int)(recoveredValue419);
                     recoveredValue40 = recoveredValue420;
                     recoveredValue41 = recoveredValue421;
                     recoveredValue42 = recoveredValue422;
                     recoveredValue43 = recoveredValue423;
                     recoveredValue44 = recoveredValue424;
                     recoveredValue45 = recoveredValue425;
                     recoveredValue46 = recoveredValue426;
                     recoveredValue47 = recoveredValue427;
                     recoveredValue48 = recoveredValue428;
                     recoveredValue49 = recoveredValue429;
                     recoveredValue50 = recoveredValue430;
                     continue looprecoveredValue51;
                     }
                     case 81: {
                     int recoveredValue431 = 0;
                     int recoveredValue432 = (int)(recoveredValue40);
                     int recoveredValue433 = (int)(recoveredValue41);
                     int recoveredValue434 = (int)(recoveredValue431);
                     int recoveredValue435 = (int)(0);
                     looprecoveredValue436: while (true) {
                        java.lang.String[] recoveredValue437 = recoveredValue12[recoveredValue42];
                        int recoveredValue438 = recoveredValue437.length;
                        if (recoveredValue435 >= recoveredValue438) {
                           int recoveredValue439 = recoveredValue42 + (1);
                           int recoveredValue440 = (int)(recoveredValue432);
                           int recoveredValue441 = (int)(recoveredValue433);
                           int recoveredValue442 = (int)(recoveredValue439);
                           long recoveredValue443 = (long)(recoveredValue43);
                           long recoveredValue444 = (long)(recoveredValue44);
                           long recoveredValue445 = (long)(recoveredValue45);
                           long recoveredValue446 = (long)(recoveredValue46);
                           int recoveredValue447 = (int)(recoveredValue47);
                           int recoveredValue448 = (int)(recoveredValue48);
                           int recoveredValue449 = (int)(recoveredValue49);
                           int recoveredValue450 = (int)(recoveredValue439);
                           recoveredValue40 = recoveredValue440;
                           recoveredValue41 = recoveredValue441;
                           recoveredValue42 = recoveredValue442;
                           recoveredValue43 = recoveredValue443;
                           recoveredValue44 = recoveredValue444;
                           recoveredValue45 = recoveredValue445;
                           recoveredValue46 = recoveredValue446;
                           recoveredValue47 = recoveredValue447;
                           recoveredValue48 = recoveredValue448;
                           recoveredValue49 = recoveredValue449;
                           recoveredValue50 = recoveredValue450;
                           continue looprecoveredValue51;
                        } else {
                           int recoveredValue451 = (recoveredValue434 % 2);
                           int recoveredValue458;
                           joinrecoveredValue452: {
                     if (recoveredValue451 != 0) {
                              recoveredValue458 = (int)(recoveredValue432);
                              break joinrecoveredValue452;
                           } else {
                              com.spire.presentation.packages.sprwica[] recoveredValue454 = ((com.spire.presentation.packages.sprsjca)(this)).spr_u2031_;
                              com.spire.presentation.packages.sprwica recoveredValue455 = com.spire.presentation.packages.sprwica.spr_u203C_;
                              int recoveredValue456 = recoveredValue432 + (1);
                              ((java.lang.Object[])(recoveredValue454))[recoveredValue432] = recoveredValue455;
                              recoveredValue458 = (int)(recoveredValue456);
                              break joinrecoveredValue452;
                           }
                           }
                           long[] recoveredValue459 = ((com.spire.presentation.packages.sprsjca)(this)).spr_u201C_;
                           int recoveredValue460 = recoveredValue433 + (1);
                           java.lang.String[] recoveredValue461 = recoveredValue12[recoveredValue42];
                           java.lang.String recoveredValue462 = recoveredValue461[recoveredValue434];
                           long recoveredValue463 = com.spire.presentation.packages.sprepr.spr_u2444__u253E_((java.lang.String)(recoveredValue462), (com.spire.presentation.packages.sprmy)(arg3), (java.util.ArrayList)(arg4));
                           int recoveredValue464 = recoveredValue434 + (1);
                           recoveredValue459[recoveredValue433] = recoveredValue463;
                           int recoveredValue465 = (int)(recoveredValue458);
                           int recoveredValue466 = (int)(recoveredValue460);
                           int recoveredValue467 = (int)(recoveredValue464);
                           int recoveredValue468 = (int)(recoveredValue464);
                           recoveredValue432 = recoveredValue465;
                           recoveredValue433 = recoveredValue466;
                           recoveredValue434 = recoveredValue467;
                           recoveredValue435 = recoveredValue468;
                           continue looprecoveredValue436;
                        }
                     }
                     }
                     case 83: {
                     int recoveredValue469 = recoveredValue42 + (1);
                     int recoveredValue470 = (int)(recoveredValue40);
                     int recoveredValue471 = (int)(recoveredValue41);
                     int recoveredValue472 = (int)(recoveredValue469);
                     long recoveredValue473 = (long)(recoveredValue43);
                     long recoveredValue474 = (long)(recoveredValue44);
                     long recoveredValue475 = (long)(recoveredValue45);
                     long recoveredValue476 = (long)(recoveredValue46);
                     int recoveredValue477 = (int)(recoveredValue47);
                     int recoveredValue478 = (int)(recoveredValue48);
                     int recoveredValue479 = (int)(recoveredValue49);
                     int recoveredValue480 = (int)(recoveredValue469);
                     recoveredValue40 = recoveredValue470;
                     recoveredValue41 = recoveredValue471;
                     recoveredValue42 = recoveredValue472;
                     recoveredValue43 = recoveredValue473;
                     recoveredValue44 = recoveredValue474;
                     recoveredValue45 = recoveredValue475;
                     recoveredValue46 = recoveredValue476;
                     recoveredValue47 = recoveredValue477;
                     recoveredValue48 = recoveredValue478;
                     recoveredValue49 = recoveredValue479;
                     recoveredValue50 = recoveredValue480;
                     continue looprecoveredValue51;
                     }
                     case 84: {
                     int recoveredValue481 = 0;
                     int recoveredValue482 = (int)(recoveredValue40);
                     int recoveredValue483 = (int)(recoveredValue41);
                     int recoveredValue484 = (int)(recoveredValue481);
                     int recoveredValue485 = (int)(0);
                     looprecoveredValue486: while (true) {
                        java.lang.String[] recoveredValue487 = recoveredValue12[recoveredValue42];
                        int recoveredValue488 = recoveredValue487.length;
                        if (recoveredValue485 >= recoveredValue488) {
                           int recoveredValue489 = recoveredValue42 + (1);
                           int recoveredValue490 = (int)(recoveredValue482);
                           int recoveredValue491 = (int)(recoveredValue483);
                           int recoveredValue492 = (int)(recoveredValue489);
                           long recoveredValue493 = (long)(recoveredValue43);
                           long recoveredValue494 = (long)(recoveredValue44);
                           long recoveredValue495 = (long)(recoveredValue45);
                           long recoveredValue496 = (long)(recoveredValue46);
                           int recoveredValue497 = (int)(recoveredValue47);
                           int recoveredValue498 = (int)(recoveredValue48);
                           int recoveredValue499 = (int)(recoveredValue49);
                           int recoveredValue500 = (int)(recoveredValue489);
                           recoveredValue40 = recoveredValue490;
                           recoveredValue41 = recoveredValue491;
                           recoveredValue42 = recoveredValue492;
                           recoveredValue43 = recoveredValue493;
                           recoveredValue44 = recoveredValue494;
                           recoveredValue45 = recoveredValue495;
                           recoveredValue46 = recoveredValue496;
                           recoveredValue47 = recoveredValue497;
                           recoveredValue48 = recoveredValue498;
                           recoveredValue49 = recoveredValue499;
                           recoveredValue50 = recoveredValue500;
                           continue looprecoveredValue51;
                        } else {
                           int recoveredValue501 = (recoveredValue484 % 6);
                           int recoveredValue509;
                           int recoveredValue510;
                           joinrecoveredValue502: {
                     if (recoveredValue501 != 0) {
                              recoveredValue509 = (int)(recoveredValue482);
                     recoveredValue510 = (int)(recoveredValue484);
                              break joinrecoveredValue502;
                           } else {
                              com.spire.presentation.packages.sprwica[] recoveredValue504 = ((com.spire.presentation.packages.sprsjca)(this)).spr_u2031_;
                              com.spire.presentation.packages.sprwica recoveredValue505 = com.spire.presentation.packages.sprwica.spr_u2026_;
                              int recoveredValue506 = recoveredValue482 + (1);
                              int recoveredValue507 = recoveredValue484 + (2);
                              ((java.lang.Object[])(recoveredValue504))[recoveredValue482] = recoveredValue505;
                              recoveredValue509 = (int)(recoveredValue506);
                     recoveredValue510 = (int)(recoveredValue507);
                              break joinrecoveredValue502;
                           }
                           }
                           long[] recoveredValue511 = ((com.spire.presentation.packages.sprsjca)(this)).spr_u201C_;
                           int recoveredValue512 = recoveredValue483 + (1);
                           java.lang.String[] recoveredValue513 = recoveredValue12[recoveredValue42];
                           java.lang.String recoveredValue514 = recoveredValue513[recoveredValue510];
                           long recoveredValue515 = com.spire.presentation.packages.sprepr.spr_u2444__u253E_((java.lang.String)(recoveredValue514), (com.spire.presentation.packages.sprmy)(arg3), (java.util.ArrayList)(arg4));
                           int recoveredValue516 = recoveredValue510 + (1);
                           recoveredValue511[recoveredValue483] = recoveredValue515;
                           int recoveredValue517 = (int)(recoveredValue509);
                           int recoveredValue518 = (int)(recoveredValue512);
                           int recoveredValue519 = (int)(recoveredValue516);
                           int recoveredValue520 = (int)(recoveredValue516);
                           recoveredValue482 = recoveredValue517;
                           recoveredValue483 = recoveredValue518;
                           recoveredValue484 = recoveredValue519;
                           recoveredValue485 = recoveredValue520;
                           continue looprecoveredValue486;
                        }
                     }
                     }
                     case 85: {
                     int recoveredValue521 = 0;
                     int recoveredValue522 = (int)(recoveredValue40);
                     int recoveredValue523 = (int)(recoveredValue41);
                     int recoveredValue524 = (int)(recoveredValue521);
                     int recoveredValue525 = (int)(0);
                     looprecoveredValue526: while (true) {
                        java.lang.String[] recoveredValue527 = recoveredValue12[recoveredValue42];
                        int recoveredValue528 = recoveredValue527.length;
                        if (recoveredValue525 >= recoveredValue528) {
                           int recoveredValue529 = recoveredValue42 + (1);
                           int recoveredValue530 = (int)(recoveredValue522);
                           int recoveredValue531 = (int)(recoveredValue523);
                           int recoveredValue532 = (int)(recoveredValue529);
                           long recoveredValue533 = (long)(recoveredValue43);
                           long recoveredValue534 = (long)(recoveredValue44);
                           long recoveredValue535 = (long)(recoveredValue45);
                           long recoveredValue536 = (long)(recoveredValue46);
                           int recoveredValue537 = (int)(recoveredValue47);
                           int recoveredValue538 = (int)(recoveredValue48);
                           int recoveredValue539 = (int)(recoveredValue49);
                           int recoveredValue540 = (int)(recoveredValue529);
                           recoveredValue40 = recoveredValue530;
                           recoveredValue41 = recoveredValue531;
                           recoveredValue42 = recoveredValue532;
                           recoveredValue43 = recoveredValue533;
                           recoveredValue44 = recoveredValue534;
                           recoveredValue45 = recoveredValue535;
                           recoveredValue46 = recoveredValue536;
                           recoveredValue47 = recoveredValue537;
                           recoveredValue48 = recoveredValue538;
                           recoveredValue49 = recoveredValue539;
                           recoveredValue50 = recoveredValue540;
                           continue looprecoveredValue51;
                        } else {
                           int recoveredValue541 = (recoveredValue524 % 6);
                           int recoveredValue549;
                           int recoveredValue550;
                           joinrecoveredValue542: {
                     if (recoveredValue541 != 0) {
                              recoveredValue549 = (int)(recoveredValue522);
                     recoveredValue550 = (int)(recoveredValue524);
                              break joinrecoveredValue542;
                           } else {
                              com.spire.presentation.packages.sprwica[] recoveredValue544 = ((com.spire.presentation.packages.sprsjca)(this)).spr_u2031_;
                              com.spire.presentation.packages.sprwica recoveredValue545 = com.spire.presentation.packages.sprwica.spr_u2026_;
                              int recoveredValue546 = recoveredValue522 + (1);
                              int recoveredValue547 = recoveredValue524 + (2);
                              ((java.lang.Object[])(recoveredValue544))[recoveredValue522] = recoveredValue545;
                              recoveredValue549 = (int)(recoveredValue546);
                     recoveredValue550 = (int)(recoveredValue547);
                              break joinrecoveredValue542;
                           }
                           }
                           long[] recoveredValue551 = ((com.spire.presentation.packages.sprsjca)(this)).spr_u201C_;
                           int recoveredValue552 = recoveredValue523 + (1);
                           java.lang.String[] recoveredValue553 = recoveredValue12[recoveredValue42];
                           java.lang.String recoveredValue554 = recoveredValue553[recoveredValue550];
                           long recoveredValue555 = com.spire.presentation.packages.sprepr.spr_u2444__u253E_((java.lang.String)(recoveredValue554), (com.spire.presentation.packages.sprmy)(arg3), (java.util.ArrayList)(arg4));
                           int recoveredValue556 = recoveredValue550 + (1);
                           recoveredValue551[recoveredValue523] = recoveredValue555;
                           int recoveredValue557 = (int)(recoveredValue549);
                           int recoveredValue558 = (int)(recoveredValue552);
                           int recoveredValue559 = (int)(recoveredValue556);
                           int recoveredValue560 = (int)(recoveredValue556);
                           recoveredValue522 = recoveredValue557;
                           recoveredValue523 = recoveredValue558;
                           recoveredValue524 = recoveredValue559;
                           recoveredValue525 = recoveredValue560;
                           continue looprecoveredValue526;
                        }
                     }
                     }
                     case 88: {
                     int recoveredValue561 = 0;
                     int recoveredValue562 = (int)(recoveredValue40);
                     int recoveredValue563 = (int)(recoveredValue41);
                     long recoveredValue564 = (long)(recoveredValue43);
                     long recoveredValue565 = (long)(recoveredValue44);
                     int recoveredValue566 = (int)(recoveredValue47);
                     int recoveredValue567 = (int)(recoveredValue49);
                     int recoveredValue568 = (int)(recoveredValue561);
                     int recoveredValue569 = (int)(0);
                     looprecoveredValue570: while (true) {
                        java.lang.String[] recoveredValue571 = recoveredValue12[recoveredValue42];
                        int recoveredValue572 = recoveredValue571.length;
                        if (recoveredValue569 >= recoveredValue572) {
                           int recoveredValue573 = recoveredValue42 + (1);
                           int recoveredValue574 = (int)(recoveredValue562);
                           int recoveredValue575 = (int)(recoveredValue563);
                           int recoveredValue576 = (int)(recoveredValue573);
                           long recoveredValue577 = (long)(recoveredValue564);
                           long recoveredValue578 = (long)(recoveredValue565);
                           long recoveredValue579 = (long)(recoveredValue45);
                           long recoveredValue580 = (long)(recoveredValue46);
                           int recoveredValue581 = (int)(recoveredValue566);
                           int recoveredValue582 = (int)(recoveredValue48);
                           int recoveredValue583 = (int)(recoveredValue567);
                           int recoveredValue584 = (int)(recoveredValue573);
                           recoveredValue40 = recoveredValue574;
                           recoveredValue41 = recoveredValue575;
                           recoveredValue42 = recoveredValue576;
                           recoveredValue43 = recoveredValue577;
                           recoveredValue44 = recoveredValue578;
                           recoveredValue45 = recoveredValue579;
                           recoveredValue46 = recoveredValue580;
                           recoveredValue47 = recoveredValue581;
                           recoveredValue48 = recoveredValue582;
                           recoveredValue49 = recoveredValue583;
                           recoveredValue50 = recoveredValue584;
                           continue looprecoveredValue51;
                        } else {
                           java.lang.String[] recoveredValue585 = recoveredValue12[recoveredValue42];
                           java.lang.String recoveredValue586 = recoveredValue585[recoveredValue568];
                           char recoveredValue587 = ((java.lang.String)(recoveredValue586)).charAt((int)(0));
                           char recoveredValue588 = recoveredValue587;
                           int recoveredValue593;
                           joinrecoveredValue589: {
                     if (recoveredValue587 < 48) {
                              recoveredValue593 = (int)(1);
                              break joinrecoveredValue589;
                           } else {
                              if (recoveredValue588 <= 57) {
                                 recoveredValue593 = (int)(0);
                                 break joinrecoveredValue589;
                              } else {
                                 recoveredValue593 = (int)(1);
                                 break joinrecoveredValue589;
                              }
                           }
                           }
                           int recoveredValue594 = recoveredValue593;
                           int recoveredValue595 = (recoveredValue568 % 2);
                           int recoveredValue657;
                           int recoveredValue658;
                           long recoveredValue659;
                           long recoveredValue660;
                           int recoveredValue661;
                           joinrecoveredValue596: {
                     if (recoveredValue595 != 0) {
                              long recoveredValue609;
                              joinrecoveredValue597: {
                        if (recoveredValue594 == 0) {
                                 java.lang.String[] recoveredValue598 = recoveredValue12[recoveredValue42];
                                 java.lang.String recoveredValue599 = recoveredValue598[recoveredValue568];
                                 int recoveredValue600 = com.spire.presentation.packages.sprpkja.spr_u244A__u06E9__uFEFF__u2014_((java.lang.String)(recoveredValue599));
                                 long recoveredValue601 = (long)(recoveredValue600);
                                 recoveredValue609 = (long)(recoveredValue601);
                                 break joinrecoveredValue597;
                              } else {
                                 java.lang.String[] recoveredValue603 = recoveredValue12[recoveredValue42];
                                 java.lang.String recoveredValue604 = recoveredValue603[recoveredValue568];
                                 java.lang.Object recoveredValue605 = ((com.spire.presentation.packages.spralq)(arg5)).get((java.lang.Object)(recoveredValue604));
                                 java.lang.Long recoveredValue606 = (java.lang.Long)((java.lang.Object)(recoveredValue605));
                                 long recoveredValue607 = ((java.lang.Long)(recoveredValue606)).longValue();
                                 recoveredValue609 = (long)(recoveredValue607);
                                 break joinrecoveredValue597;
                              }
                              }
                              long recoveredValue610 = recoveredValue609;
                              long[] recoveredValue611 = ((com.spire.presentation.packages.sprsjca)(this)).spr_u201C_;
                              long recoveredValue612 = (recoveredValue45 - recoveredValue610);
                              int recoveredValue613 = recoveredValue563 + (1);
                              long recoveredValue614 = java.lang.Math.abs((long)(recoveredValue612));
                              recoveredValue611[recoveredValue563] = recoveredValue614;
                              long[] recoveredValue615 = ((com.spire.presentation.packages.sprsjca)(this)).spr_u201C_;
                              int recoveredValue616 = recoveredValue613 + (1);
                              long recoveredValue625;
                              joinrecoveredValue617: {
                        if (recoveredValue567 > 4) {
                                 int recoveredValue618 = (recoveredValue567 % 4);
                                 int recoveredValue619 = (recoveredValue618 - 1);
                                 long recoveredValue620 = recoveredValue33[recoveredValue619];
                                 recoveredValue625 = (long)(recoveredValue620);
                                 break joinrecoveredValue617;
                              } else {
                                 int recoveredValue622 = (recoveredValue567 - 1);
                                 long recoveredValue623 = recoveredValue33[recoveredValue622];
                                 recoveredValue625 = (long)(recoveredValue623);
                                 break joinrecoveredValue617;
                              }
                              }
                              recoveredValue615[recoveredValue613] = recoveredValue625;
                              long[] recoveredValue626 = ((com.spire.presentation.packages.sprsjca)(this)).spr_u201C_;
                              int recoveredValue627 = (recoveredValue567 % 2);
                              int recoveredValue628 = recoveredValue616 + (1);
                              long recoveredValue632;
                              joinrecoveredValue629: {
                        if (recoveredValue627 != 0) {
                                 recoveredValue632 = (long)(-5400000L);
                                 break joinrecoveredValue629;
                              } else {
                                 recoveredValue632 = (long)(5400000L);
                                 break joinrecoveredValue629;
                              }
                              }
                              recoveredValue626[recoveredValue616] = recoveredValue632;
                              recoveredValue657 = (int)(recoveredValue562);
                     recoveredValue658 = (int)(recoveredValue628);
                     recoveredValue659 = (long)(recoveredValue564);
                     recoveredValue660 = (long)(recoveredValue610);
                     recoveredValue661 = (int)(recoveredValue567);
                              break joinrecoveredValue596;
                           } else {
                              long recoveredValue646;
                              joinrecoveredValue634: {
                        if (recoveredValue594 == 0) {
                                 java.lang.String[] recoveredValue635 = recoveredValue12[recoveredValue42];
                                 java.lang.String recoveredValue636 = recoveredValue635[recoveredValue568];
                                 int recoveredValue637 = com.spire.presentation.packages.sprpkja.spr_u244A__u06E9__uFEFF__u2014_((java.lang.String)(recoveredValue636));
                                 long recoveredValue638 = (long)(recoveredValue637);
                                 recoveredValue646 = (long)(recoveredValue638);
                                 break joinrecoveredValue634;
                              } else {
                                 java.lang.String[] recoveredValue640 = recoveredValue12[recoveredValue42];
                                 java.lang.String recoveredValue641 = recoveredValue640[recoveredValue568];
                                 java.lang.Object recoveredValue642 = ((com.spire.presentation.packages.spralq)(arg5)).get((java.lang.Object)(recoveredValue641));
                                 java.lang.Long recoveredValue643 = (java.lang.Long)((java.lang.Object)(recoveredValue642));
                                 long recoveredValue644 = ((java.lang.Long)(recoveredValue643)).longValue();
                                 recoveredValue646 = (long)(recoveredValue644);
                                 break joinrecoveredValue634;
                              }
                              }
                              long recoveredValue647 = recoveredValue646;
                              com.spire.presentation.packages.sprwica[] recoveredValue648 = ((com.spire.presentation.packages.sprsjca)(this)).spr_u2031_;
                              com.spire.presentation.packages.sprwica recoveredValue649 = com.spire.presentation.packages.sprwica.spr_u2026_;
                              int recoveredValue650 = recoveredValue562 + (1);
                              int recoveredValue651 = recoveredValue567 + (1);
                              ((java.lang.Object[])(recoveredValue648))[recoveredValue562] = recoveredValue649;
                              long[] recoveredValue652 = ((com.spire.presentation.packages.sprsjca)(this)).spr_u201C_;
                              long recoveredValue653 = (recoveredValue46 - recoveredValue647);
                              int recoveredValue654 = recoveredValue563 + (1);
                              long recoveredValue655 = java.lang.Math.abs((long)(recoveredValue653));
                              recoveredValue652[recoveredValue563] = recoveredValue655;
                              recoveredValue657 = (int)(recoveredValue650);
                     recoveredValue658 = (int)(recoveredValue654);
                     recoveredValue659 = (long)(recoveredValue647);
                     recoveredValue660 = (long)(recoveredValue565);
                     recoveredValue661 = (int)(recoveredValue651);
                              break joinrecoveredValue596;
                           }
                           }
                           int recoveredValue662 = recoveredValue568 + (1);
                           int recoveredValue663 = (int)(recoveredValue657);
                           int recoveredValue664 = (int)(recoveredValue658);
                           long recoveredValue665 = (long)(recoveredValue659);
                           long recoveredValue666 = (long)(recoveredValue660);
                           int recoveredValue667 = (int)(recoveredValue594);
                           int recoveredValue668 = (int)(recoveredValue661);
                           int recoveredValue669 = (int)(recoveredValue662);
                           int recoveredValue670 = (int)(recoveredValue662);
                           recoveredValue562 = recoveredValue663;
                           recoveredValue563 = recoveredValue664;
                           recoveredValue564 = recoveredValue665;
                           recoveredValue565 = recoveredValue666;
                           recoveredValue566 = recoveredValue667;
                           recoveredValue567 = recoveredValue668;
                           recoveredValue568 = recoveredValue669;
                           recoveredValue569 = recoveredValue670;
                           continue looprecoveredValue570;
                        }
                     }
                     }
                     case 89: {
                     int recoveredValue671 = 0;
                     int recoveredValue672 = (int)(recoveredValue40);
                     int recoveredValue673 = (int)(recoveredValue41);
                     long recoveredValue674 = (long)(recoveredValue43);
                     long recoveredValue675 = (long)(recoveredValue44);
                     int recoveredValue676 = (int)(recoveredValue47);
                     int recoveredValue677 = (int)(recoveredValue48);
                     int recoveredValue678 = (int)(recoveredValue49);
                     int recoveredValue679 = (int)(recoveredValue671);
                     int recoveredValue680 = (int)(0);
                     looprecoveredValue681: while (true) {
                        java.lang.String[] recoveredValue682 = recoveredValue12[recoveredValue42];
                        int recoveredValue683 = recoveredValue682.length;
                        if (recoveredValue680 >= recoveredValue683) {
                           int recoveredValue684 = recoveredValue42 + (1);
                           int recoveredValue685 = (int)(recoveredValue672);
                           int recoveredValue686 = (int)(recoveredValue673);
                           int recoveredValue687 = (int)(recoveredValue684);
                           long recoveredValue688 = (long)(recoveredValue674);
                           long recoveredValue689 = (long)(recoveredValue675);
                           long recoveredValue690 = (long)(recoveredValue45);
                           long recoveredValue691 = (long)(recoveredValue46);
                           int recoveredValue692 = (int)(recoveredValue676);
                           int recoveredValue693 = (int)(recoveredValue677);
                           int recoveredValue694 = (int)(recoveredValue678);
                           int recoveredValue695 = (int)(recoveredValue684);
                           recoveredValue40 = recoveredValue685;
                           recoveredValue41 = recoveredValue686;
                           recoveredValue42 = recoveredValue687;
                           recoveredValue43 = recoveredValue688;
                           recoveredValue44 = recoveredValue689;
                           recoveredValue45 = recoveredValue690;
                           recoveredValue46 = recoveredValue691;
                           recoveredValue47 = recoveredValue692;
                           recoveredValue48 = recoveredValue693;
                           recoveredValue49 = recoveredValue694;
                           recoveredValue50 = recoveredValue695;
                           continue looprecoveredValue51;
                        } else {
                           java.lang.String[] recoveredValue696 = recoveredValue12[recoveredValue42];
                           java.lang.String recoveredValue697 = recoveredValue696[recoveredValue679];
                           char recoveredValue698 = ((java.lang.String)(recoveredValue697)).charAt((int)(0));
                           char recoveredValue699 = recoveredValue698;
                           int recoveredValue704;
                           joinrecoveredValue700: {
                     if (recoveredValue698 < 48) {
                              recoveredValue704 = (int)(1);
                              break joinrecoveredValue700;
                           } else {
                              if (recoveredValue699 <= 57) {
                                 recoveredValue704 = (int)(0);
                                 break joinrecoveredValue700;
                              } else {
                                 recoveredValue704 = (int)(1);
                                 break joinrecoveredValue700;
                              }
                           }
                           }
                           int recoveredValue705 = recoveredValue704;
                           int recoveredValue706 = (recoveredValue679 % 2);
                           int recoveredValue774;
                           int recoveredValue775;
                           long recoveredValue776;
                           long recoveredValue777;
                           int recoveredValue778;
                           int recoveredValue779;
                           joinrecoveredValue707: {
                     if (recoveredValue706 != 0) {
                              long recoveredValue720;
                              joinrecoveredValue708: {
                        if (recoveredValue705 == 0) {
                                 java.lang.String[] recoveredValue709 = recoveredValue12[recoveredValue42];
                                 java.lang.String recoveredValue710 = recoveredValue709[recoveredValue679];
                                 int recoveredValue711 = com.spire.presentation.packages.sprpkja.spr_u244A__u06E9__uFEFF__u2014_((java.lang.String)(recoveredValue710));
                                 long recoveredValue712 = (long)(recoveredValue711);
                                 recoveredValue720 = (long)(recoveredValue712);
                                 break joinrecoveredValue708;
                              } else {
                                 java.lang.String[] recoveredValue714 = recoveredValue12[recoveredValue42];
                                 java.lang.String recoveredValue715 = recoveredValue714[recoveredValue679];
                                 java.lang.Object recoveredValue716 = ((com.spire.presentation.packages.spralq)(arg5)).get((java.lang.Object)(recoveredValue715));
                                 java.lang.Long recoveredValue717 = (java.lang.Long)((java.lang.Object)(recoveredValue716));
                                 long recoveredValue718 = ((java.lang.Long)(recoveredValue717)).longValue();
                                 recoveredValue720 = (long)(recoveredValue718);
                                 break joinrecoveredValue708;
                              }
                              }
                              long recoveredValue721 = recoveredValue720;
                              long[] recoveredValue722 = ((com.spire.presentation.packages.sprsjca)(this)).spr_u201C_;
                              long recoveredValue723 = (recoveredValue45 - recoveredValue721);
                              int recoveredValue724 = recoveredValue673 + (1);
                              long recoveredValue725 = java.lang.Math.abs((long)(recoveredValue723));
                              recoveredValue722[recoveredValue673] = recoveredValue725;
                              long[] recoveredValue726 = ((com.spire.presentation.packages.sprsjca)(this)).spr_u201C_;
                              int recoveredValue727 = recoveredValue724 + (1);
                              long recoveredValue736;
                              joinrecoveredValue728: {
                        if (recoveredValue678 > 4) {
                                 int recoveredValue729 = (recoveredValue678 % 4);
                                 int recoveredValue730 = (recoveredValue729 - 1);
                                 long recoveredValue731 = recoveredValue35[recoveredValue730];
                                 recoveredValue736 = (long)(recoveredValue731);
                                 break joinrecoveredValue728;
                              } else {
                                 int recoveredValue733 = (recoveredValue678 - 1);
                                 long recoveredValue734 = recoveredValue35[recoveredValue733];
                                 recoveredValue736 = (long)(recoveredValue734);
                                 break joinrecoveredValue728;
                              }
                              }
                              recoveredValue726[recoveredValue724] = recoveredValue736;
                              long[] recoveredValue737 = ((com.spire.presentation.packages.sprsjca)(this)).spr_u201C_;
                              int recoveredValue738 = (recoveredValue678 % 2);
                              int recoveredValue739 = recoveredValue727 + (1);
                              long recoveredValue743;
                              joinrecoveredValue740: {
                        if (recoveredValue738 != 0) {
                                 recoveredValue743 = (long)(5400000L);
                                 break joinrecoveredValue740;
                              } else {
                                 recoveredValue743 = (long)(-5400000L);
                                 break joinrecoveredValue740;
                              }
                              }
                              recoveredValue737[recoveredValue727] = recoveredValue743;
                              recoveredValue774 = (int)(recoveredValue672);
                     recoveredValue775 = (int)(recoveredValue739);
                     recoveredValue776 = (long)(recoveredValue674);
                     recoveredValue777 = (long)(recoveredValue721);
                     recoveredValue778 = (int)(recoveredValue677);
                     recoveredValue779 = (int)(recoveredValue678);
                              break joinrecoveredValue707;
                           } else {
                              long recoveredValue757;
                              joinrecoveredValue745: {
                        if (recoveredValue705 == 0) {
                                 java.lang.String[] recoveredValue746 = recoveredValue12[recoveredValue42];
                                 java.lang.String recoveredValue747 = recoveredValue746[recoveredValue679];
                                 int recoveredValue748 = com.spire.presentation.packages.sprpkja.spr_u244A__u06E9__uFEFF__u2014_((java.lang.String)(recoveredValue747));
                                 long recoveredValue749 = (long)(recoveredValue748);
                                 recoveredValue757 = (long)(recoveredValue749);
                                 break joinrecoveredValue745;
                              } else {
                                 java.lang.String[] recoveredValue751 = recoveredValue12[recoveredValue42];
                                 java.lang.String recoveredValue752 = recoveredValue751[recoveredValue679];
                                 java.lang.Object recoveredValue753 = ((com.spire.presentation.packages.spralq)(arg5)).get((java.lang.Object)(recoveredValue752));
                                 java.lang.Long recoveredValue754 = (java.lang.Long)((java.lang.Object)(recoveredValue753));
                                 long recoveredValue755 = ((java.lang.Long)(recoveredValue754)).longValue();
                                 recoveredValue757 = (long)(recoveredValue755);
                                 break joinrecoveredValue745;
                              }
                              }
                              long recoveredValue758 = recoveredValue757;
                              com.spire.presentation.packages.sprwica[] recoveredValue759 = ((com.spire.presentation.packages.sprsjca)(this)).spr_u2031_;
                              com.spire.presentation.packages.sprwica recoveredValue760 = com.spire.presentation.packages.sprwica.spr_u2026_;
                              int recoveredValue761 = recoveredValue672 + (1);
                              int recoveredValue762 = recoveredValue678 + (1);
                              ((java.lang.Object[])(recoveredValue759))[recoveredValue672] = recoveredValue760;
                              long[] recoveredValue763 = ((com.spire.presentation.packages.sprsjca)(this)).spr_u201C_;
                              long recoveredValue764 = (recoveredValue46 - recoveredValue758);
                              int recoveredValue765 = recoveredValue673 + (1);
                              long recoveredValue766 = java.lang.Math.abs((long)(recoveredValue764));
                              recoveredValue763[recoveredValue673] = recoveredValue766;
                              int recoveredValue767 = (recoveredValue758 > recoveredValue46 ? 1 : recoveredValue758 == recoveredValue46 ? 0 : -1);
                              int recoveredValue771;
                              joinrecoveredValue768: {
                        if (recoveredValue767 >= 0) {
                                 recoveredValue771 = (int)(0);
                                 break joinrecoveredValue768;
                              } else {
                                 recoveredValue771 = (int)(1);
                                 break joinrecoveredValue768;
                              }
                              }
                              int recoveredValue772 = recoveredValue771;
                              recoveredValue774 = (int)(recoveredValue761);
                     recoveredValue775 = (int)(recoveredValue765);
                     recoveredValue776 = (long)(recoveredValue758);
                     recoveredValue777 = (long)(recoveredValue675);
                     recoveredValue778 = (int)(recoveredValue772);
                     recoveredValue779 = (int)(recoveredValue762);
                              break joinrecoveredValue707;
                           }
                           }
                           int recoveredValue780 = recoveredValue679 + (1);
                           int recoveredValue781 = (int)(recoveredValue774);
                           int recoveredValue782 = (int)(recoveredValue775);
                           long recoveredValue783 = (long)(recoveredValue776);
                           long recoveredValue784 = (long)(recoveredValue777);
                           int recoveredValue785 = (int)(recoveredValue705);
                           int recoveredValue786 = (int)(recoveredValue778);
                           int recoveredValue787 = (int)(recoveredValue779);
                           int recoveredValue788 = (int)(recoveredValue780);
                           int recoveredValue789 = (int)(recoveredValue780);
                           recoveredValue672 = recoveredValue781;
                           recoveredValue673 = recoveredValue782;
                           recoveredValue674 = recoveredValue783;
                           recoveredValue675 = recoveredValue784;
                           recoveredValue676 = recoveredValue785;
                           recoveredValue677 = recoveredValue786;
                           recoveredValue678 = recoveredValue787;
                           recoveredValue679 = recoveredValue788;
                           recoveredValue680 = recoveredValue789;
                           continue looprecoveredValue681;
                        }
                     }
                     }
                     case 90: {
                     com.spire.presentation.packages.sprwica[] recoveredValue790 = ((com.spire.presentation.packages.sprsjca)(this)).spr_u2031_;
                     com.spire.presentation.packages.sprwica recoveredValue791 = com.spire.presentation.packages.sprwica.spr_u2031_;
                     int recoveredValue792 = recoveredValue40 + (1);
                     ((java.lang.Object[])(recoveredValue790))[recoveredValue40] = recoveredValue791;
                     int recoveredValue793 = recoveredValue42 + (1);
                     int recoveredValue794 = (int)(recoveredValue792);
                     int recoveredValue795 = (int)(recoveredValue41);
                     int recoveredValue796 = (int)(recoveredValue793);
                     long recoveredValue797 = (long)(recoveredValue43);
                     long recoveredValue798 = (long)(recoveredValue44);
                     long recoveredValue799 = (long)(recoveredValue45);
                     long recoveredValue800 = (long)(recoveredValue46);
                     int recoveredValue801 = (int)(recoveredValue47);
                     int recoveredValue802 = (int)(recoveredValue48);
                     int recoveredValue803 = (int)(recoveredValue49);
                     int recoveredValue804 = (int)(recoveredValue793);
                     recoveredValue40 = recoveredValue794;
                     recoveredValue41 = recoveredValue795;
                     recoveredValue42 = recoveredValue796;
                     recoveredValue43 = recoveredValue797;
                     recoveredValue44 = recoveredValue798;
                     recoveredValue45 = recoveredValue799;
                     recoveredValue46 = recoveredValue800;
                     recoveredValue47 = recoveredValue801;
                     recoveredValue48 = recoveredValue802;
                     recoveredValue49 = recoveredValue803;
                     recoveredValue50 = recoveredValue804;
                     continue looprecoveredValue51;
                     }
                  }
               }
            }
         } else {
            com.spire.presentation.packages.sprxwha recoveredValue805 = ((com.spire.presentation.packages.sprawha)(recoveredValue4)).spr_u2534_((int)(recoveredValue18));
            java.lang.String recoveredValue806 = ((com.spire.presentation.packages.sprxwha)(recoveredValue805)).spr_u2540_();
            char recoveredValue807 = ((java.lang.String)(recoveredValue806)).charAt((int)(0));
            recoveredValue9[recoveredValue18] = recoveredValue807;
            com.spire.presentation.packages.sprxwha recoveredValue808 = ((com.spire.presentation.packages.sprawha)(recoveredValue4)).spr_u2534_((int)(recoveredValue18));
            java.lang.String recoveredValue809 = ((com.spire.presentation.packages.sprxwha)(recoveredValue808)).spr_u2540_();
            java.lang.String recoveredValue810 = ((java.lang.String)(recoveredValue809)).substring((int)(1));
            java.lang.String recoveredValue811 = com.spire.presentation.packages.sprraia.spr_u2542__u222B__uFEFF__u2014_((java.lang.String)(recoveredValue810));
            java.lang.String[] recoveredValue812 = com.spire.presentation.packages.sprraia.spr_u257C__u222B__uFEFF__u2014_((java.lang.String)(recoveredValue811), (char[])(recoveredValue6));
            ((java.lang.Object[])(recoveredValue12))[recoveredValue18] = recoveredValue812;
            char recoveredValue813 = recoveredValue9[recoveredValue18];
            switch ((int)(recoveredValue813)) {
               case 65: {
               int recoveredValue814 = (int)(recoveredValue16);
               int recoveredValue815 = (int)(recoveredValue17);
               int recoveredValue816 = (int)(recoveredValue16);
               looprecoveredValue817: while (true) {
                  if (0 != 0) {
                     int recoveredValue818 = (int)(recoveredValue814);
                     int recoveredValue819 = (int)(recoveredValue815);
                     int recoveredValue820 = (int)(recoveredValue816);
                     recoveredValue814 = recoveredValue818;
                     recoveredValue815 = recoveredValue819;
                     recoveredValue816 = recoveredValue820;
                     continue looprecoveredValue817;
                  } else {
                     java.lang.String[] recoveredValue821 = recoveredValue12[recoveredValue18];
                     int recoveredValue822 = recoveredValue821.length;
                     int recoveredValue823 = (recoveredValue822 / 8);
                     int recoveredValue824 = (recoveredValue816 + recoveredValue823);
                     int recoveredValue825 = recoveredValue824;
                     java.lang.String[] recoveredValue826 = recoveredValue12[recoveredValue18];
                     int recoveredValue827 = recoveredValue826.length;
                     int recoveredValue828 = (recoveredValue827 / 2);
                     int recoveredValue829 = (recoveredValue815 + recoveredValue828);
                     int recoveredValue830 = recoveredValue829;
                     int recoveredValue831 = recoveredValue18 + (1);
                     int recoveredValue832 = (int)(recoveredValue825);
                     int recoveredValue833 = (int)(recoveredValue830);
                     int recoveredValue834 = (int)(recoveredValue831);
                     int recoveredValue835 = (int)(recoveredValue831);
                     recoveredValue16 = recoveredValue832;
                     recoveredValue17 = recoveredValue833;
                     recoveredValue18 = recoveredValue834;
                     recoveredValue19 = recoveredValue835;
                     continue looprecoveredValue20;
                  }
               }
               }
               case 66: {
               java.lang.String[] recoveredValue836 = recoveredValue12[recoveredValue18];
               int recoveredValue837 = recoveredValue836.length;
               int recoveredValue838 = (recoveredValue837 / 8);
               int recoveredValue839 = (recoveredValue16 + recoveredValue838);
               int recoveredValue840 = recoveredValue839;
               java.lang.String[] recoveredValue841 = recoveredValue12[recoveredValue18];
               int recoveredValue842 = recoveredValue841.length;
               int recoveredValue843 = (recoveredValue842 / 2);
               int recoveredValue844 = (recoveredValue17 + recoveredValue843);
               int recoveredValue845 = recoveredValue844;
               int recoveredValue846 = recoveredValue18 + (1);
               int recoveredValue847 = (int)(recoveredValue840);
               int recoveredValue848 = (int)(recoveredValue845);
               int recoveredValue849 = (int)(recoveredValue846);
               int recoveredValue850 = (int)(recoveredValue846);
               recoveredValue16 = recoveredValue847;
               recoveredValue17 = recoveredValue848;
               recoveredValue18 = recoveredValue849;
               recoveredValue19 = recoveredValue850;
               continue looprecoveredValue20;
               }
               case 67: {
               java.lang.String[] recoveredValue851 = recoveredValue12[recoveredValue18];
               int recoveredValue852 = recoveredValue851.length;
               int recoveredValue853 = (recoveredValue852 / 6);
               int recoveredValue854 = (recoveredValue16 + recoveredValue853);
               int recoveredValue855 = recoveredValue854;
               java.lang.String[] recoveredValue856 = recoveredValue12[recoveredValue18];
               int recoveredValue857 = recoveredValue856.length;
               int recoveredValue858 = (recoveredValue17 + recoveredValue857);
               int recoveredValue859 = recoveredValue858;
               int recoveredValue860 = recoveredValue18 + (1);
               int recoveredValue861 = (int)(recoveredValue855);
               int recoveredValue862 = (int)(recoveredValue859);
               int recoveredValue863 = (int)(recoveredValue860);
               int recoveredValue864 = (int)(recoveredValue860);
               recoveredValue16 = recoveredValue861;
               recoveredValue17 = recoveredValue862;
               recoveredValue18 = recoveredValue863;
               recoveredValue19 = recoveredValue864;
               continue looprecoveredValue20;
               }
               case 68: case 69: case 71: case 72: case 73: case 74: case 75: case 79: case 80: case 82: default: {
               int recoveredValue865 = recoveredValue18 + (1);
               int recoveredValue866 = (int)(recoveredValue16);
               int recoveredValue867 = (int)(recoveredValue17);
               int recoveredValue868 = (int)(recoveredValue865);
               int recoveredValue869 = (int)(recoveredValue865);
               recoveredValue16 = recoveredValue866;
               recoveredValue17 = recoveredValue867;
               recoveredValue18 = recoveredValue868;
               recoveredValue19 = recoveredValue869;
               continue looprecoveredValue20;
               }
               case 70: {
               int recoveredValue870 = recoveredValue18 + (1);
               int recoveredValue871 = (int)(recoveredValue16);
               int recoveredValue872 = (int)(recoveredValue17);
               int recoveredValue873 = (int)(recoveredValue870);
               int recoveredValue874 = (int)(recoveredValue870);
               recoveredValue16 = recoveredValue871;
               recoveredValue17 = recoveredValue872;
               recoveredValue18 = recoveredValue873;
               recoveredValue19 = recoveredValue874;
               continue looprecoveredValue20;
               }
               case 76: {
               java.lang.String[] recoveredValue875 = recoveredValue12[recoveredValue18];
               int recoveredValue876 = recoveredValue875.length;
               int recoveredValue877 = (recoveredValue876 / 2);
               int recoveredValue878 = (recoveredValue16 + recoveredValue877);
               int recoveredValue879 = recoveredValue878;
               java.lang.String[] recoveredValue880 = recoveredValue12[recoveredValue18];
               int recoveredValue881 = recoveredValue880.length;
               int recoveredValue882 = (recoveredValue17 + recoveredValue881);
               int recoveredValue883 = recoveredValue882;
               int recoveredValue884 = recoveredValue18 + (1);
               int recoveredValue885 = (int)(recoveredValue879);
               int recoveredValue886 = (int)(recoveredValue883);
               int recoveredValue887 = (int)(recoveredValue884);
               int recoveredValue888 = (int)(recoveredValue884);
               recoveredValue16 = recoveredValue885;
               recoveredValue17 = recoveredValue886;
               recoveredValue18 = recoveredValue887;
               recoveredValue19 = recoveredValue888;
               continue looprecoveredValue20;
               }
               case 77: {
               java.lang.String[] recoveredValue889 = recoveredValue12[recoveredValue18];
               int recoveredValue890 = recoveredValue889.length;
               int recoveredValue891 = (recoveredValue890 / 2);
               int recoveredValue892 = (recoveredValue16 + recoveredValue891);
               int recoveredValue893 = recoveredValue892;
               java.lang.String[] recoveredValue894 = recoveredValue12[recoveredValue18];
               int recoveredValue895 = recoveredValue894.length;
               int recoveredValue896 = (recoveredValue17 + recoveredValue895);
               int recoveredValue897 = recoveredValue896;
               int recoveredValue898 = recoveredValue18 + (1);
               int recoveredValue899 = (int)(recoveredValue893);
               int recoveredValue900 = (int)(recoveredValue897);
               int recoveredValue901 = (int)(recoveredValue898);
               int recoveredValue902 = (int)(recoveredValue898);
               recoveredValue16 = recoveredValue899;
               recoveredValue17 = recoveredValue900;
               recoveredValue18 = recoveredValue901;
               recoveredValue19 = recoveredValue902;
               continue looprecoveredValue20;
               }
               case 78: {
               int recoveredValue903 = recoveredValue18 + (1);
               int recoveredValue904 = (int)(recoveredValue16);
               int recoveredValue905 = (int)(recoveredValue17);
               int recoveredValue906 = (int)(recoveredValue903);
               int recoveredValue907 = (int)(recoveredValue903);
               recoveredValue16 = recoveredValue904;
               recoveredValue17 = recoveredValue905;
               recoveredValue18 = recoveredValue906;
               recoveredValue19 = recoveredValue907;
               continue looprecoveredValue20;
               }
               case 81: {
               java.lang.String[] recoveredValue908 = recoveredValue12[recoveredValue18];
               int recoveredValue909 = recoveredValue908.length;
               int recoveredValue910 = (recoveredValue909 / 2);
               int recoveredValue911 = (recoveredValue16 + recoveredValue910);
               int recoveredValue912 = recoveredValue911;
               java.lang.String[] recoveredValue913 = recoveredValue12[recoveredValue18];
               int recoveredValue914 = recoveredValue913.length;
               int recoveredValue915 = (recoveredValue17 + recoveredValue914);
               int recoveredValue916 = recoveredValue915;
               int recoveredValue917 = recoveredValue18 + (1);
               int recoveredValue918 = (int)(recoveredValue912);
               int recoveredValue919 = (int)(recoveredValue916);
               int recoveredValue920 = (int)(recoveredValue917);
               int recoveredValue921 = (int)(recoveredValue917);
               recoveredValue16 = recoveredValue918;
               recoveredValue17 = recoveredValue919;
               recoveredValue18 = recoveredValue920;
               recoveredValue19 = recoveredValue921;
               continue looprecoveredValue20;
               }
               case 83: {
               int recoveredValue922 = recoveredValue18 + (1);
               int recoveredValue923 = (int)(recoveredValue16);
               int recoveredValue924 = (int)(recoveredValue17);
               int recoveredValue925 = (int)(recoveredValue922);
               int recoveredValue926 = (int)(recoveredValue922);
               recoveredValue16 = recoveredValue923;
               recoveredValue17 = recoveredValue924;
               recoveredValue18 = recoveredValue925;
               recoveredValue19 = recoveredValue926;
               continue looprecoveredValue20;
               }
               case 84: {
               java.lang.String[] recoveredValue927 = recoveredValue12[recoveredValue18];
               int recoveredValue928 = recoveredValue927.length;
               int recoveredValue929 = (recoveredValue928 / 6);
               int recoveredValue930 = (recoveredValue16 + recoveredValue929);
               int recoveredValue931 = recoveredValue930;
               java.lang.String[] recoveredValue932 = recoveredValue12[recoveredValue18];
               int recoveredValue933 = recoveredValue932.length;
               int recoveredValue934 = (recoveredValue933 - 2);
               int recoveredValue935 = (recoveredValue17 + recoveredValue934);
               int recoveredValue936 = recoveredValue935;
               int recoveredValue937 = recoveredValue18 + (1);
               int recoveredValue938 = (int)(recoveredValue931);
               int recoveredValue939 = (int)(recoveredValue936);
               int recoveredValue940 = (int)(recoveredValue937);
               int recoveredValue941 = (int)(recoveredValue937);
               recoveredValue16 = recoveredValue938;
               recoveredValue17 = recoveredValue939;
               recoveredValue18 = recoveredValue940;
               recoveredValue19 = recoveredValue941;
               continue looprecoveredValue20;
               }
               case 85: {
               java.lang.String[] recoveredValue942 = recoveredValue12[recoveredValue18];
               int recoveredValue943 = recoveredValue942.length;
               int recoveredValue944 = (recoveredValue943 / 6);
               int recoveredValue945 = (recoveredValue16 + recoveredValue944);
               int recoveredValue946 = recoveredValue945;
               java.lang.String[] recoveredValue947 = recoveredValue12[recoveredValue18];
               int recoveredValue948 = recoveredValue947.length;
               int recoveredValue949 = (recoveredValue948 - 2);
               int recoveredValue950 = (recoveredValue17 + recoveredValue949);
               int recoveredValue951 = recoveredValue950;
               int recoveredValue952 = recoveredValue18 + (1);
               int recoveredValue953 = (int)(recoveredValue946);
               int recoveredValue954 = (int)(recoveredValue951);
               int recoveredValue955 = (int)(recoveredValue952);
               int recoveredValue956 = (int)(recoveredValue952);
               recoveredValue16 = recoveredValue953;
               recoveredValue17 = recoveredValue954;
               recoveredValue18 = recoveredValue955;
               recoveredValue19 = recoveredValue956;
               continue looprecoveredValue20;
               }
               case 86: {
               java.lang.String[] recoveredValue957 = recoveredValue12[recoveredValue18];
               int recoveredValue958 = recoveredValue957.length;
               int recoveredValue959 = (recoveredValue958 / 8);
               int recoveredValue960 = (recoveredValue16 + recoveredValue959);
               int recoveredValue961 = recoveredValue960;
               java.lang.String[] recoveredValue962 = recoveredValue12[recoveredValue18];
               int recoveredValue963 = recoveredValue962.length;
               int recoveredValue964 = (recoveredValue963 / 2);
               int recoveredValue965 = (recoveredValue17 + recoveredValue964);
               int recoveredValue966 = recoveredValue965;
               int recoveredValue967 = recoveredValue18 + (1);
               int recoveredValue968 = (int)(recoveredValue961);
               int recoveredValue969 = (int)(recoveredValue966);
               int recoveredValue970 = (int)(recoveredValue967);
               int recoveredValue971 = (int)(recoveredValue967);
               recoveredValue16 = recoveredValue968;
               recoveredValue17 = recoveredValue969;
               recoveredValue18 = recoveredValue970;
               recoveredValue19 = recoveredValue971;
               continue looprecoveredValue20;
               }
               case 87: {
               java.lang.String[] recoveredValue972 = recoveredValue12[recoveredValue18];
               int recoveredValue973 = recoveredValue972.length;
               int recoveredValue974 = (recoveredValue973 / 8);
               int recoveredValue975 = (recoveredValue16 + recoveredValue974);
               int recoveredValue976 = recoveredValue975;
               java.lang.String[] recoveredValue977 = recoveredValue12[recoveredValue18];
               int recoveredValue978 = recoveredValue977.length;
               int recoveredValue979 = (recoveredValue978 / 2);
               int recoveredValue980 = (recoveredValue17 + recoveredValue979);
               int recoveredValue981 = recoveredValue980;
               int recoveredValue982 = recoveredValue18 + (1);
               int recoveredValue983 = (int)(recoveredValue976);
               int recoveredValue984 = (int)(recoveredValue981);
               int recoveredValue985 = (int)(recoveredValue982);
               int recoveredValue986 = (int)(recoveredValue982);
               recoveredValue16 = recoveredValue983;
               recoveredValue17 = recoveredValue984;
               recoveredValue18 = recoveredValue985;
               recoveredValue19 = recoveredValue986;
               continue looprecoveredValue20;
               }
               case 88: {
               java.lang.String[] recoveredValue987 = recoveredValue12[recoveredValue18];
               int recoveredValue988 = recoveredValue987.length;
               int recoveredValue989 = (recoveredValue988 / 2);
               int recoveredValue990 = (recoveredValue16 + recoveredValue989);
               int recoveredValue991 = recoveredValue990;
               java.lang.String[] recoveredValue992 = recoveredValue12[recoveredValue18];
               int recoveredValue993 = recoveredValue992.length;
               int recoveredValue994 = (recoveredValue993 * 2);
               int recoveredValue995 = (recoveredValue17 + recoveredValue994);
               int recoveredValue996 = recoveredValue995;
               int recoveredValue997 = recoveredValue18 + (1);
               int recoveredValue998 = (int)(recoveredValue991);
               int recoveredValue999 = (int)(recoveredValue996);
               int recoveredValue1000 = (int)(recoveredValue997);
               int recoveredValue1001 = (int)(recoveredValue997);
               recoveredValue16 = recoveredValue998;
               recoveredValue17 = recoveredValue999;
               recoveredValue18 = recoveredValue1000;
               recoveredValue19 = recoveredValue1001;
               continue looprecoveredValue20;
               }
               case 89: {
               java.lang.String[] recoveredValue1002 = recoveredValue12[recoveredValue18];
               int recoveredValue1003 = recoveredValue1002.length;
               int recoveredValue1004 = (recoveredValue1003 / 2);
               int recoveredValue1005 = (recoveredValue16 + recoveredValue1004);
               int recoveredValue1006 = recoveredValue1005;
               java.lang.String[] recoveredValue1007 = recoveredValue12[recoveredValue18];
               int recoveredValue1008 = recoveredValue1007.length;
               int recoveredValue1009 = (recoveredValue1008 * 2);
               int recoveredValue1010 = (recoveredValue17 + recoveredValue1009);
               int recoveredValue1011 = recoveredValue1010;
               int recoveredValue1012 = recoveredValue18 + (1);
               int recoveredValue1013 = (int)(recoveredValue1006);
               int recoveredValue1014 = (int)(recoveredValue1011);
               int recoveredValue1015 = (int)(recoveredValue1012);
               int recoveredValue1016 = (int)(recoveredValue1012);
               recoveredValue16 = recoveredValue1013;
               recoveredValue17 = recoveredValue1014;
               recoveredValue18 = recoveredValue1015;
               recoveredValue19 = recoveredValue1016;
               continue looprecoveredValue20;
               }
               case 90: {
               int recoveredValue1017 = recoveredValue16 + (1);
               int recoveredValue1018 = recoveredValue18 + (1);
               int recoveredValue1019 = (int)(recoveredValue1017);
               int recoveredValue1020 = (int)(recoveredValue17);
               int recoveredValue1021 = (int)(recoveredValue1018);
               int recoveredValue1022 = (int)(recoveredValue1018);
               recoveredValue16 = recoveredValue1019;
               recoveredValue17 = recoveredValue1020;
               recoveredValue18 = recoveredValue1021;
               recoveredValue19 = recoveredValue1022;
               continue looprecoveredValue20;
               }
            }
         }
      }
   }

   public sprsjca(com.spire.presentation.packages.sprwica[] arg0, com.spire.presentation.packages.sprwvn arg1, int arg2, int arg3, long arg4, long arg5, com.spire.presentation.packages.sprlpca arg6, boolean arg7, boolean arg8) {
      super();
      this.spr_u203C_ = 0L;
      this.spr_u2026_ = 0L;
      com.spire.presentation.packages.sprlpca recoveredValue0 = com.spire.presentation.packages.sprlpca.spr_u203C_;
      this.spr_u2018_ = recoveredValue0;
      this.spr_u00B6_ = ((1 & 1) != 0);
      this.spr_u00A9_ = ((1 & 1) != 0);
      this.spr_u203C_ = arg4;
      this.spr_u2026_ = arg5;
      this.spr_u2031_ = arg0;
      long[] recoveredValue1 = new long[arg3];
      this.spr_u201C_ = recoveredValue1;
      long[] recoveredValue2 = ((com.spire.presentation.packages.sprsjca)(this)).spr_u201C_;
      com.spire.presentation.packages.sprvvja recoveredValue3 = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_((java.lang.Object)(recoveredValue2));
      ((com.spire.presentation.packages.sprwvn)(arg1)).spr_u2023__u2510_((int)(arg2), (com.spire.presentation.packages.sprvvja)(recoveredValue3), (int)(0), (int)(arg3));
      this.spr_u2018_ = arg6;
      this.spr_u00B6_ = arg7;
      this.spr_u00A9_ = arg8;
      return;
   }

   public sprsjca(java.lang.String arg0, long arg1, long arg2) {
      java.lang.String recoveredValue0 = "W\u001bA,v:`>d z5o%\u007f'}\"x7m+WV<[5Ij[Q\\";
      super();
      this.spr_u203C_ = 0L;
      this.spr_u2026_ = 0L;
      com.spire.presentation.packages.sprlpca recoveredValue1 = com.spire.presentation.packages.sprlpca.spr_u203C_;
      this.spr_u2018_ = recoveredValue1;
      this.spr_u00B6_ = ((1 & 1) != 0);
      this.spr_u00A9_ = ((1 & 1) != 0);
      java.lang.String recoveredValue2 = com.spire.presentation.packages.spradda.spr_u2156__u201C_((java.lang.String)(recoveredValue0));
      com.spire.presentation.packages.sprawha recoveredValue3 = com.spire.presentation.packages.sprruha.spr_u2540__u21C6__uFEFF__u2014_((java.lang.String)(arg0), (java.lang.String)(recoveredValue2));
      com.spire.presentation.packages.sprawha recoveredValue4 = recoveredValue3;
      char[] recoveredValue5 = new char[2];
      recoveredValue5[0] = (char)(32);
      recoveredValue5[1] = (char)(44);
      char[] recoveredValue6 = recoveredValue5;
      int recoveredValue7 = ((com.spire.presentation.packages.sprawha)(recoveredValue4)).spr_u2593__u00AC_();
      char[] recoveredValue8 = new char[recoveredValue7];
      char[] recoveredValue9 = recoveredValue8;
      int recoveredValue10 = ((com.spire.presentation.packages.sprawha)(recoveredValue4)).spr_u2593__u00AC_();
      java.lang.String[][] recoveredValue11 = new java.lang.String[recoveredValue10][];
      java.lang.String[][] recoveredValue12 = recoveredValue11;
      int recoveredValue13 = 0;
      int recoveredValue14 = 0;
      int recoveredValue15 = 0;
      int recoveredValue16 = (int)(recoveredValue13);
      int recoveredValue17 = (int)(recoveredValue14);
      int recoveredValue18 = (int)(recoveredValue15);
      int recoveredValue19 = (int)(0);
      looprecoveredValue20: while (true) {
         int recoveredValue21 = ((com.spire.presentation.packages.sprawha)(recoveredValue4)).spr_u2593__u00AC_();
         if (recoveredValue19 >= recoveredValue21) {
            long[] recoveredValue22 = new long[recoveredValue17];
            this.spr_u201C_ = recoveredValue22;
            com.spire.presentation.packages.sprwica[] recoveredValue23 = new com.spire.presentation.packages.sprwica[recoveredValue16];
            this.spr_u2031_ = recoveredValue23;
            int recoveredValue24 = 0;
            int recoveredValue25 = 0;
            long recoveredValue26 = 0L;
            long recoveredValue27 = 0L;
            int recoveredValue28 = 0;
            int recoveredValue29 = (int)(recoveredValue25);
            int recoveredValue30 = (int)(recoveredValue24);
            int recoveredValue31 = (int)(recoveredValue28);
            long recoveredValue32 = (long)(recoveredValue26);
            long recoveredValue33 = (long)(recoveredValue27);
            int recoveredValue34 = (int)(0);
            looprecoveredValue35: while (true) {
               int recoveredValue36 = ((com.spire.presentation.packages.sprawha)(recoveredValue4)).spr_u2593__u00AC_();
               if (recoveredValue34 >= recoveredValue36) {
                  this.spr_u203C_ = arg1;
                  this.spr_u2026_ = arg2;
                  return;
               } else {
                  com.spire.presentation.packages.sprxwha recoveredValue37 = ((com.spire.presentation.packages.sprawha)(recoveredValue4)).spr_u2534_((int)(recoveredValue31));
                  java.lang.String recoveredValue38 = ((com.spire.presentation.packages.sprxwha)(recoveredValue37)).spr_u2540_();
                  char recoveredValue39 = ((java.lang.String)(recoveredValue38)).charAt((int)(0));
                  recoveredValue9[recoveredValue31] = recoveredValue39;
                  com.spire.presentation.packages.sprxwha recoveredValue40 = ((com.spire.presentation.packages.sprawha)(recoveredValue4)).spr_u2534_((int)(recoveredValue31));
                  java.lang.String recoveredValue41 = ((com.spire.presentation.packages.sprxwha)(recoveredValue40)).spr_u2540_();
                  java.lang.String recoveredValue42 = com.spire.presentation.packages.sprraia.spr_u00A7__u222B__uFEFF__u2014_((java.lang.String)(recoveredValue41), (int)(0), (int)(1));
                  java.lang.String recoveredValue43 = "-";
                  java.lang.String recoveredValue44 = ",[";
                  java.lang.String recoveredValue45 = com.spire.presentation.packages.spradda.spr_u2156__u201C_((java.lang.String)(recoveredValue44));
                  java.lang.String recoveredValue46 = ((java.lang.String)(recoveredValue42)).replace((java.lang.CharSequence)(recoveredValue43), (java.lang.CharSequence)(recoveredValue45));
                  java.lang.String recoveredValue47 = com.spire.presentation.packages.sprraia.spr_u2542__u222B__uFEFF__u2014_((java.lang.String)(recoveredValue46));
                  java.lang.String recoveredValue48 = recoveredValue47;
                  java.lang.String[] recoveredValue49 = com.spire.presentation.packages.sprraia.spr_u257C__u222B__uFEFF__u2014_((java.lang.String)(recoveredValue48), (char[])(recoveredValue6));
                  ((java.lang.Object[])(recoveredValue12))[recoveredValue31] = recoveredValue49;
                  char recoveredValue50 = recoveredValue9[recoveredValue31];
                  switch ((int)(recoveredValue50)) {
                     case 65: case 97: {
                     int recoveredValue51 = recoveredValue31 + (1);
                     int recoveredValue52 = (int)(recoveredValue29);
                     int recoveredValue53 = (int)(recoveredValue30);
                     int recoveredValue54 = (int)(recoveredValue51);
                     long recoveredValue55 = (long)(recoveredValue32);
                     long recoveredValue56 = (long)(recoveredValue33);
                     int recoveredValue57 = (int)(recoveredValue51);
                     recoveredValue29 = recoveredValue52;
                     recoveredValue30 = recoveredValue53;
                     recoveredValue31 = recoveredValue54;
                     recoveredValue32 = recoveredValue55;
                     recoveredValue33 = recoveredValue56;
                     recoveredValue34 = recoveredValue57;
                     continue looprecoveredValue35;
                     }
                     case 66: case 68: case 69: case 70: case 71: case 73: case 74: case 75: case 78: case 79: case 80: case 82: case 85: case 87: case 88: case 89: case 91: case 92: case 93: case 94: case 95: case 96: case 98: case 100: case 101: case 102: case 103: case 105: case 106: case 107: case 110: case 111: case 112: case 114: case 117: case 119: case 120: case 121: default: {
                     int recoveredValue58 = recoveredValue31 + (1);
                     int recoveredValue59 = (int)(recoveredValue29);
                     int recoveredValue60 = (int)(recoveredValue30);
                     int recoveredValue61 = (int)(recoveredValue58);
                     long recoveredValue62 = (long)(recoveredValue32);
                     long recoveredValue63 = (long)(recoveredValue33);
                     int recoveredValue64 = (int)(recoveredValue58);
                     recoveredValue29 = recoveredValue59;
                     recoveredValue30 = recoveredValue60;
                     recoveredValue31 = recoveredValue61;
                     recoveredValue32 = recoveredValue62;
                     recoveredValue33 = recoveredValue63;
                     recoveredValue34 = recoveredValue64;
                     continue looprecoveredValue35;
                     }
                     case 67: case 99: {
                     int recoveredValue65 = (int)(recoveredValue29);
                     int recoveredValue66 = (int)(recoveredValue30);
                     long recoveredValue67 = (long)(recoveredValue32);
                     long recoveredValue68 = (long)(recoveredValue33);
                     int recoveredValue69 = (int)(0);
                     looprecoveredValue70: while (true) {
                        if (0 != 0) {
                           int recoveredValue71 = (int)(recoveredValue65);
                           int recoveredValue72 = (int)(recoveredValue66);
                           long recoveredValue73 = (long)(recoveredValue67);
                           long recoveredValue74 = (long)(recoveredValue68);
                           int recoveredValue75 = (int)(recoveredValue69);
                           recoveredValue65 = recoveredValue71;
                           recoveredValue66 = recoveredValue72;
                           recoveredValue67 = recoveredValue73;
                           recoveredValue68 = recoveredValue74;
                           recoveredValue69 = recoveredValue75;
                           continue looprecoveredValue70;
                        } else {
                           int recoveredValue76 = recoveredValue69;
                           int recoveredValue77 = (int)(recoveredValue65);
                           int recoveredValue78 = (int)(recoveredValue66);
                           long recoveredValue79 = (long)(recoveredValue67);
                           long recoveredValue80 = (long)(recoveredValue68);
                           int recoveredValue81 = (int)(recoveredValue76);
                           int recoveredValue82 = (int)(recoveredValue69);
                           looprecoveredValue83: while (true) {
                              java.lang.String[] recoveredValue84 = recoveredValue12[recoveredValue31];
                              int recoveredValue85 = recoveredValue84.length;
                              if (recoveredValue82 >= recoveredValue85) {
                                 long[] recoveredValue86 = ((com.spire.presentation.packages.sprsjca)(this)).spr_u201C_;
                                 int recoveredValue87 = (recoveredValue78 - 2);
                                 long recoveredValue88 = recoveredValue86[recoveredValue87];
                                 long recoveredValue89 = recoveredValue88;
                                 long[] recoveredValue90 = ((com.spire.presentation.packages.sprsjca)(this)).spr_u201C_;
                                 int recoveredValue91 = (recoveredValue78 - 1);
                                 long recoveredValue92 = recoveredValue90[recoveredValue91];
                                 long recoveredValue93 = recoveredValue92;
                                 int recoveredValue94 = recoveredValue31 + (1);
                                 int recoveredValue95 = (int)(recoveredValue77);
                                 int recoveredValue96 = (int)(recoveredValue78);
                                 int recoveredValue97 = (int)(recoveredValue94);
                                 long recoveredValue98 = (long)(recoveredValue89);
                                 long recoveredValue99 = (long)(recoveredValue93);
                                 int recoveredValue100 = (int)(recoveredValue94);
                                 recoveredValue29 = recoveredValue95;
                                 recoveredValue30 = recoveredValue96;
                                 recoveredValue31 = recoveredValue97;
                                 recoveredValue32 = recoveredValue98;
                                 recoveredValue33 = recoveredValue99;
                                 recoveredValue34 = recoveredValue100;
                                 continue looprecoveredValue35;
                              } else {
                                 int recoveredValue101 = (recoveredValue81 % 6);
                                 int recoveredValue117;
                                 long recoveredValue118;
                                 long recoveredValue119;
                                 joinrecoveredValue102: {
                           if (recoveredValue101 != 0) {
                                    recoveredValue117 = (int)(recoveredValue77);
                           recoveredValue118 = (long)(recoveredValue79);
                           recoveredValue119 = (long)(recoveredValue80);
                                    break joinrecoveredValue102;
                                 } else {
                                    com.spire.presentation.packages.sprwica[] recoveredValue104 = ((com.spire.presentation.packages.sprsjca)(this)).spr_u2031_;
                                    com.spire.presentation.packages.sprwica recoveredValue105 = com.spire.presentation.packages.sprwica.spr_u201C_;
                                    int recoveredValue106 = recoveredValue77 + (1);
                                    ((java.lang.Object[])(recoveredValue104))[recoveredValue77] = recoveredValue105;
                                    if (recoveredValue81 == 0) {
                                       recoveredValue117 = (int)(recoveredValue106);
                           recoveredValue118 = (long)(recoveredValue79);
                           recoveredValue119 = (long)(recoveredValue80);
                                       break joinrecoveredValue102;
                                    } else {
                                       long[] recoveredValue108 = ((com.spire.presentation.packages.sprsjca)(this)).spr_u201C_;
                                       int recoveredValue109 = (recoveredValue78 - 2);
                                       long recoveredValue110 = recoveredValue108[recoveredValue109];
                                       long recoveredValue111 = recoveredValue110;
                                       long[] recoveredValue112 = ((com.spire.presentation.packages.sprsjca)(this)).spr_u201C_;
                                       int recoveredValue113 = (recoveredValue78 - 1);
                                       long recoveredValue114 = recoveredValue112[recoveredValue113];
                                       long recoveredValue115 = recoveredValue114;
                                       recoveredValue117 = (int)(recoveredValue106);
                           recoveredValue118 = (long)(recoveredValue111);
                           recoveredValue119 = (long)(recoveredValue115);
                                       break joinrecoveredValue102;
                                    }
                                 }
                                 }
                                 int recoveredValue120 = (recoveredValue81 % 2);
                                 int recoveredValue146;
                                 joinrecoveredValue121: {
                           if (recoveredValue120 != 0) {
                                    long[] recoveredValue122 = ((com.spire.presentation.packages.sprsjca)(this)).spr_u201C_;
                                    int recoveredValue123 = recoveredValue78 + (1);
                                    java.lang.String[] recoveredValue124 = recoveredValue12[recoveredValue31];
                                    java.lang.String recoveredValue125 = recoveredValue124[recoveredValue81];
                                    long recoveredValue126 = com.spire.presentation.packages.sprpkja.spr_u25A9__u06E9__uFEFF__u2014_((java.lang.String)(recoveredValue125));
                                    char recoveredValue127 = recoveredValue9[recoveredValue31];
                                    long recoveredValue131;
                                    joinrecoveredValue128: {
                              if (recoveredValue127 != 67) {
                                       recoveredValue131 = (long)(recoveredValue119);
                                       break joinrecoveredValue128;
                                    } else {
                                       recoveredValue131 = (long)(0L);
                                       break joinrecoveredValue128;
                                    }
                                    }
                                    long recoveredValue132 = (recoveredValue126 + recoveredValue131);
                                    recoveredValue122[recoveredValue78] = recoveredValue132;
                                    recoveredValue146 = (int)(recoveredValue123);
                                    break joinrecoveredValue121;
                                 } else {
                                    long[] recoveredValue134 = ((com.spire.presentation.packages.sprsjca)(this)).spr_u201C_;
                                    int recoveredValue135 = recoveredValue78 + (1);
                                    java.lang.String[] recoveredValue136 = recoveredValue12[recoveredValue31];
                                    java.lang.String recoveredValue137 = recoveredValue136[recoveredValue81];
                                    long recoveredValue138 = com.spire.presentation.packages.sprpkja.spr_u25A9__u06E9__uFEFF__u2014_((java.lang.String)(recoveredValue137));
                                    char recoveredValue139 = recoveredValue9[recoveredValue31];
                                    long recoveredValue143;
                                    joinrecoveredValue140: {
                              if (recoveredValue139 != 67) {
                                       recoveredValue143 = (long)(recoveredValue118);
                                       break joinrecoveredValue140;
                                    } else {
                                       recoveredValue143 = (long)(0L);
                                       break joinrecoveredValue140;
                                    }
                                    }
                                    long recoveredValue144 = (recoveredValue138 + recoveredValue143);
                                    recoveredValue134[recoveredValue78] = recoveredValue144;
                                    recoveredValue146 = (int)(recoveredValue135);
                                    break joinrecoveredValue121;
                                 }
                                 }
                                 int recoveredValue147 = recoveredValue81 + (1);
                                 int recoveredValue148 = (int)(recoveredValue117);
                                 int recoveredValue149 = (int)(recoveredValue146);
                                 long recoveredValue150 = (long)(recoveredValue118);
                                 long recoveredValue151 = (long)(recoveredValue119);
                                 int recoveredValue152 = (int)(recoveredValue147);
                                 int recoveredValue153 = (int)(recoveredValue147);
                                 recoveredValue77 = recoveredValue148;
                                 recoveredValue78 = recoveredValue149;
                                 recoveredValue79 = recoveredValue150;
                                 recoveredValue80 = recoveredValue151;
                                 recoveredValue81 = recoveredValue152;
                                 recoveredValue82 = recoveredValue153;
                                 continue looprecoveredValue83;
                              }
                           }
                        }
                     }
                     }
                     case 72: case 104: {
                     int recoveredValue154 = 0;
                     int recoveredValue155 = (int)(recoveredValue29);
                     int recoveredValue156 = (int)(recoveredValue30);
                     long recoveredValue157 = (long)(recoveredValue32);
                     int recoveredValue158 = (int)(recoveredValue154);
                     int recoveredValue159 = (int)(0);
                     looprecoveredValue160: while (true) {
                        java.lang.String[] recoveredValue161 = recoveredValue12[recoveredValue31];
                        int recoveredValue162 = recoveredValue161.length;
                        if (recoveredValue159 >= recoveredValue162) {
                           int recoveredValue163 = recoveredValue31 + (1);
                           int recoveredValue164 = (int)(recoveredValue155);
                           int recoveredValue165 = (int)(recoveredValue156);
                           int recoveredValue166 = (int)(recoveredValue163);
                           long recoveredValue167 = (long)(recoveredValue157);
                           long recoveredValue168 = (long)(recoveredValue33);
                           int recoveredValue169 = (int)(recoveredValue163);
                           recoveredValue29 = recoveredValue164;
                           recoveredValue30 = recoveredValue165;
                           recoveredValue31 = recoveredValue166;
                           recoveredValue32 = recoveredValue167;
                           recoveredValue33 = recoveredValue168;
                           recoveredValue34 = recoveredValue169;
                           continue looprecoveredValue35;
                        } else {
                           com.spire.presentation.packages.sprwica[] recoveredValue170 = ((com.spire.presentation.packages.sprsjca)(this)).spr_u2031_;
                           com.spire.presentation.packages.sprwica recoveredValue171 = com.spire.presentation.packages.sprwica.spr_u201D_;
                           int recoveredValue172 = recoveredValue155 + (1);
                           ((java.lang.Object[])(recoveredValue170))[recoveredValue155] = recoveredValue171;
                           long[] recoveredValue173 = ((com.spire.presentation.packages.sprsjca)(this)).spr_u201C_;
                           int recoveredValue174 = recoveredValue156 + (1);
                           java.lang.String[] recoveredValue175 = recoveredValue12[recoveredValue31];
                           java.lang.String recoveredValue176 = recoveredValue175[recoveredValue158];
                           long recoveredValue177 = com.spire.presentation.packages.sprpkja.spr_u25A9__u06E9__uFEFF__u2014_((java.lang.String)(recoveredValue176));
                           char recoveredValue178 = recoveredValue9[recoveredValue31];
                           long recoveredValue182;
                           joinrecoveredValue179: {
                     if (recoveredValue178 != 72) {
                              recoveredValue182 = (long)(recoveredValue157);
                              break joinrecoveredValue179;
                           } else {
                              recoveredValue182 = (long)(0L);
                              break joinrecoveredValue179;
                           }
                           }
                           long recoveredValue183 = (recoveredValue177 + recoveredValue182);
                           recoveredValue173[recoveredValue156] = recoveredValue183;
                           long[] recoveredValue184 = ((com.spire.presentation.packages.sprsjca)(this)).spr_u201C_;
                           int recoveredValue185 = (recoveredValue174 - 1);
                           long recoveredValue186 = recoveredValue184[recoveredValue185];
                           long recoveredValue187 = recoveredValue186;
                           long[] recoveredValue188 = ((com.spire.presentation.packages.sprsjca)(this)).spr_u201C_;
                           int recoveredValue189 = recoveredValue174 + (1);
                           int recoveredValue190 = recoveredValue158 + (1);
                           recoveredValue188[recoveredValue174] = recoveredValue33;
                           int recoveredValue191 = (int)(recoveredValue172);
                           int recoveredValue192 = (int)(recoveredValue189);
                           long recoveredValue193 = (long)(recoveredValue187);
                           int recoveredValue194 = (int)(recoveredValue190);
                           int recoveredValue195 = (int)(recoveredValue190);
                           recoveredValue155 = recoveredValue191;
                           recoveredValue156 = recoveredValue192;
                           recoveredValue157 = recoveredValue193;
                           recoveredValue158 = recoveredValue194;
                           recoveredValue159 = recoveredValue195;
                           continue looprecoveredValue160;
                        }
                     }
                     }
                     case 76: case 108: {
                     int recoveredValue196 = 0;
                     int recoveredValue197 = (int)(recoveredValue29);
                     int recoveredValue198 = (int)(recoveredValue30);
                     long recoveredValue199 = (long)(recoveredValue32);
                     long recoveredValue200 = (long)(recoveredValue33);
                     int recoveredValue201 = (int)(recoveredValue196);
                     int recoveredValue202 = (int)(0);
                     looprecoveredValue203: while (true) {
                        java.lang.String[] recoveredValue204 = recoveredValue12[recoveredValue31];
                        int recoveredValue205 = recoveredValue204.length;
                        if (recoveredValue202 >= recoveredValue205) {
                           int recoveredValue206 = recoveredValue31 + (1);
                           int recoveredValue207 = (int)(recoveredValue197);
                           int recoveredValue208 = (int)(recoveredValue198);
                           int recoveredValue209 = (int)(recoveredValue206);
                           long recoveredValue210 = (long)(recoveredValue199);
                           long recoveredValue211 = (long)(recoveredValue200);
                           int recoveredValue212 = (int)(recoveredValue206);
                           recoveredValue29 = recoveredValue207;
                           recoveredValue30 = recoveredValue208;
                           recoveredValue31 = recoveredValue209;
                           recoveredValue32 = recoveredValue210;
                           recoveredValue33 = recoveredValue211;
                           recoveredValue34 = recoveredValue212;
                           continue looprecoveredValue35;
                        } else {
                           int recoveredValue213 = (recoveredValue201 % 2);
                           int recoveredValue251;
                           int recoveredValue252;
                           long recoveredValue253;
                           long recoveredValue254;
                           joinrecoveredValue214: {
                     if (recoveredValue213 != 0) {
                              long[] recoveredValue215 = ((com.spire.presentation.packages.sprsjca)(this)).spr_u201C_;
                              int recoveredValue216 = recoveredValue198 + (1);
                              java.lang.String[] recoveredValue217 = recoveredValue12[recoveredValue31];
                              java.lang.String recoveredValue218 = recoveredValue217[recoveredValue201];
                              long recoveredValue219 = com.spire.presentation.packages.sprpkja.spr_u25A9__u06E9__uFEFF__u2014_((java.lang.String)(recoveredValue218));
                              char recoveredValue220 = recoveredValue9[recoveredValue31];
                              long recoveredValue224;
                              joinrecoveredValue221: {
                        if (recoveredValue220 != 76) {
                                 recoveredValue224 = (long)(recoveredValue200);
                                 break joinrecoveredValue221;
                              } else {
                                 recoveredValue224 = (long)(0L);
                                 break joinrecoveredValue221;
                              }
                              }
                              long recoveredValue225 = (recoveredValue219 + recoveredValue224);
                              recoveredValue215[recoveredValue198] = recoveredValue225;
                              java.lang.String[] recoveredValue226 = recoveredValue12[recoveredValue31];
                              java.lang.String recoveredValue227 = recoveredValue226[recoveredValue201];
                              long recoveredValue228 = com.spire.presentation.packages.sprpkja.spr_u25A9__u06E9__uFEFF__u2014_((java.lang.String)(recoveredValue227));
                              long recoveredValue229 = (recoveredValue200 + recoveredValue228);
                              long recoveredValue230 = recoveredValue229;
                              recoveredValue251 = (int)(recoveredValue197);
                     recoveredValue252 = (int)(recoveredValue216);
                     recoveredValue253 = (long)(recoveredValue199);
                     recoveredValue254 = (long)(recoveredValue230);
                              break joinrecoveredValue214;
                           } else {
                              com.spire.presentation.packages.sprwica[] recoveredValue232 = ((com.spire.presentation.packages.sprsjca)(this)).spr_u2031_;
                              com.spire.presentation.packages.sprwica recoveredValue233 = com.spire.presentation.packages.sprwica.spr_u201D_;
                              int recoveredValue234 = recoveredValue197 + (1);
                              ((java.lang.Object[])(recoveredValue232))[recoveredValue197] = recoveredValue233;
                              long[] recoveredValue235 = ((com.spire.presentation.packages.sprsjca)(this)).spr_u201C_;
                              int recoveredValue236 = recoveredValue198 + (1);
                              java.lang.String[] recoveredValue237 = recoveredValue12[recoveredValue31];
                              java.lang.String recoveredValue238 = recoveredValue237[recoveredValue201];
                              long recoveredValue239 = com.spire.presentation.packages.sprpkja.spr_u25A9__u06E9__uFEFF__u2014_((java.lang.String)(recoveredValue238));
                              char recoveredValue240 = recoveredValue9[recoveredValue31];
                              long recoveredValue244;
                              joinrecoveredValue241: {
                        if (recoveredValue240 != 76) {
                                 recoveredValue244 = (long)(recoveredValue199);
                                 break joinrecoveredValue241;
                              } else {
                                 recoveredValue244 = (long)(0L);
                                 break joinrecoveredValue241;
                              }
                              }
                              long recoveredValue245 = (recoveredValue239 + recoveredValue244);
                              recoveredValue235[recoveredValue198] = recoveredValue245;
                              long[] recoveredValue246 = ((com.spire.presentation.packages.sprsjca)(this)).spr_u201C_;
                              int recoveredValue247 = (recoveredValue236 - 1);
                              long recoveredValue248 = recoveredValue246[recoveredValue247];
                              long recoveredValue249 = recoveredValue248;
                              recoveredValue251 = (int)(recoveredValue234);
                     recoveredValue252 = (int)(recoveredValue236);
                     recoveredValue253 = (long)(recoveredValue249);
                     recoveredValue254 = (long)(recoveredValue200);
                              break joinrecoveredValue214;
                           }
                           }
                           int recoveredValue255 = recoveredValue201 + (1);
                           int recoveredValue256 = (int)(recoveredValue251);
                           int recoveredValue257 = (int)(recoveredValue252);
                           long recoveredValue258 = (long)(recoveredValue253);
                           long recoveredValue259 = (long)(recoveredValue254);
                           int recoveredValue260 = (int)(recoveredValue255);
                           int recoveredValue261 = (int)(recoveredValue255);
                           recoveredValue197 = recoveredValue256;
                           recoveredValue198 = recoveredValue257;
                           recoveredValue199 = recoveredValue258;
                           recoveredValue200 = recoveredValue259;
                           recoveredValue201 = recoveredValue260;
                           recoveredValue202 = recoveredValue261;
                           continue looprecoveredValue203;
                        }
                     }
                     }
                     case 77: case 109: {
                     int recoveredValue262 = 0;
                     int recoveredValue263 = (int)(recoveredValue29);
                     int recoveredValue264 = (int)(recoveredValue30);
                     long recoveredValue265 = (long)(recoveredValue32);
                     long recoveredValue266 = (long)(recoveredValue33);
                     int recoveredValue267 = (int)(recoveredValue262);
                     int recoveredValue268 = (int)(0);
                     looprecoveredValue269: while (true) {
                        java.lang.String[] recoveredValue270 = recoveredValue12[recoveredValue31];
                        int recoveredValue271 = recoveredValue270.length;
                        if (recoveredValue268 >= recoveredValue271) {
                           int recoveredValue272 = recoveredValue31 + (1);
                           int recoveredValue273 = (int)(recoveredValue263);
                           int recoveredValue274 = (int)(recoveredValue264);
                           int recoveredValue275 = (int)(recoveredValue272);
                           long recoveredValue276 = (long)(recoveredValue265);
                           long recoveredValue277 = (long)(recoveredValue266);
                           int recoveredValue278 = (int)(recoveredValue272);
                           recoveredValue29 = recoveredValue273;
                           recoveredValue30 = recoveredValue274;
                           recoveredValue31 = recoveredValue275;
                           recoveredValue32 = recoveredValue276;
                           recoveredValue33 = recoveredValue277;
                           recoveredValue34 = recoveredValue278;
                           continue looprecoveredValue35;
                        } else {
                           int recoveredValue279 = (recoveredValue267 % 2);
                           int recoveredValue317;
                           int recoveredValue318;
                           long recoveredValue319;
                           long recoveredValue320;
                           joinrecoveredValue280: {
                     if (recoveredValue279 != 0) {
                              long[] recoveredValue281 = ((com.spire.presentation.packages.sprsjca)(this)).spr_u201C_;
                              int recoveredValue282 = recoveredValue264 + (1);
                              java.lang.String[] recoveredValue283 = recoveredValue12[recoveredValue31];
                              java.lang.String recoveredValue284 = recoveredValue283[recoveredValue267];
                              long recoveredValue285 = com.spire.presentation.packages.sprpkja.spr_u25A9__u06E9__uFEFF__u2014_((java.lang.String)(recoveredValue284));
                              char recoveredValue286 = recoveredValue9[recoveredValue31];
                              long recoveredValue290;
                              joinrecoveredValue287: {
                        if (recoveredValue286 != 77) {
                                 recoveredValue290 = (long)(recoveredValue266);
                                 break joinrecoveredValue287;
                              } else {
                                 recoveredValue290 = (long)(0L);
                                 break joinrecoveredValue287;
                              }
                              }
                              long recoveredValue291 = (recoveredValue285 + recoveredValue290);
                              recoveredValue281[recoveredValue264] = recoveredValue291;
                              java.lang.String[] recoveredValue292 = recoveredValue12[recoveredValue31];
                              java.lang.String recoveredValue293 = recoveredValue292[recoveredValue267];
                              long recoveredValue294 = com.spire.presentation.packages.sprpkja.spr_u25A9__u06E9__uFEFF__u2014_((java.lang.String)(recoveredValue293));
                              long recoveredValue295 = (recoveredValue266 + recoveredValue294);
                              long recoveredValue296 = recoveredValue295;
                              recoveredValue317 = (int)(recoveredValue263);
                     recoveredValue318 = (int)(recoveredValue282);
                     recoveredValue319 = (long)(recoveredValue265);
                     recoveredValue320 = (long)(recoveredValue296);
                              break joinrecoveredValue280;
                           } else {
                              com.spire.presentation.packages.sprwica[] recoveredValue298 = ((com.spire.presentation.packages.sprsjca)(this)).spr_u2031_;
                              com.spire.presentation.packages.sprwica recoveredValue299 = com.spire.presentation.packages.sprwica.spr_u2019_;
                              int recoveredValue300 = recoveredValue263 + (1);
                              ((java.lang.Object[])(recoveredValue298))[recoveredValue263] = recoveredValue299;
                              long[] recoveredValue301 = ((com.spire.presentation.packages.sprsjca)(this)).spr_u201C_;
                              int recoveredValue302 = recoveredValue264 + (1);
                              java.lang.String[] recoveredValue303 = recoveredValue12[recoveredValue31];
                              java.lang.String recoveredValue304 = recoveredValue303[recoveredValue267];
                              long recoveredValue305 = com.spire.presentation.packages.sprpkja.spr_u25A9__u06E9__uFEFF__u2014_((java.lang.String)(recoveredValue304));
                              char recoveredValue306 = recoveredValue9[recoveredValue31];
                              long recoveredValue310;
                              joinrecoveredValue307: {
                        if (recoveredValue306 != 77) {
                                 recoveredValue310 = (long)(recoveredValue265);
                                 break joinrecoveredValue307;
                              } else {
                                 recoveredValue310 = (long)(0L);
                                 break joinrecoveredValue307;
                              }
                              }
                              long recoveredValue311 = (recoveredValue305 + recoveredValue310);
                              recoveredValue301[recoveredValue264] = recoveredValue311;
                              long[] recoveredValue312 = ((com.spire.presentation.packages.sprsjca)(this)).spr_u201C_;
                              int recoveredValue313 = (recoveredValue302 - 1);
                              long recoveredValue314 = recoveredValue312[recoveredValue313];
                              long recoveredValue315 = recoveredValue314;
                              recoveredValue317 = (int)(recoveredValue300);
                     recoveredValue318 = (int)(recoveredValue302);
                     recoveredValue319 = (long)(recoveredValue315);
                     recoveredValue320 = (long)(recoveredValue266);
                              break joinrecoveredValue280;
                           }
                           }
                           int recoveredValue321 = recoveredValue267 + (1);
                           int recoveredValue322 = (int)(recoveredValue317);
                           int recoveredValue323 = (int)(recoveredValue318);
                           long recoveredValue324 = (long)(recoveredValue319);
                           long recoveredValue325 = (long)(recoveredValue320);
                           int recoveredValue326 = (int)(recoveredValue321);
                           int recoveredValue327 = (int)(recoveredValue321);
                           recoveredValue263 = recoveredValue322;
                           recoveredValue264 = recoveredValue323;
                           recoveredValue265 = recoveredValue324;
                           recoveredValue266 = recoveredValue325;
                           recoveredValue267 = recoveredValue326;
                           recoveredValue268 = recoveredValue327;
                           continue looprecoveredValue269;
                        }
                     }
                     }
                     case 81: case 113: {
                     int recoveredValue328 = 0;
                     int recoveredValue329 = (int)(recoveredValue29);
                     int recoveredValue330 = (int)(recoveredValue30);
                     long recoveredValue331 = (long)(recoveredValue32);
                     long recoveredValue332 = (long)(recoveredValue33);
                     int recoveredValue333 = (int)(recoveredValue328);
                     int recoveredValue334 = (int)(0);
                     looprecoveredValue335: while (true) {
                        java.lang.String[] recoveredValue336 = recoveredValue12[recoveredValue31];
                        int recoveredValue337 = recoveredValue336.length;
                        if (recoveredValue334 >= recoveredValue337) {
                           long[] recoveredValue338 = ((com.spire.presentation.packages.sprsjca)(this)).spr_u201C_;
                           int recoveredValue339 = (recoveredValue330 - 2);
                           long recoveredValue340 = recoveredValue338[recoveredValue339];
                           long recoveredValue341 = recoveredValue340;
                           long[] recoveredValue342 = ((com.spire.presentation.packages.sprsjca)(this)).spr_u201C_;
                           int recoveredValue343 = (recoveredValue330 - 1);
                           long recoveredValue344 = recoveredValue342[recoveredValue343];
                           long recoveredValue345 = recoveredValue344;
                           int recoveredValue346 = recoveredValue31 + (1);
                           int recoveredValue347 = (int)(recoveredValue329);
                           int recoveredValue348 = (int)(recoveredValue330);
                           int recoveredValue349 = (int)(recoveredValue346);
                           long recoveredValue350 = (long)(recoveredValue341);
                           long recoveredValue351 = (long)(recoveredValue345);
                           int recoveredValue352 = (int)(recoveredValue346);
                           recoveredValue29 = recoveredValue347;
                           recoveredValue30 = recoveredValue348;
                           recoveredValue31 = recoveredValue349;
                           recoveredValue32 = recoveredValue350;
                           recoveredValue33 = recoveredValue351;
                           recoveredValue34 = recoveredValue352;
                           continue looprecoveredValue35;
                        } else {
                           int recoveredValue353 = (recoveredValue333 % 4);
                           int recoveredValue369;
                           long recoveredValue370;
                           long recoveredValue371;
                           joinrecoveredValue354: {
                     if (recoveredValue353 != 0) {
                              recoveredValue369 = (int)(recoveredValue329);
                     recoveredValue370 = (long)(recoveredValue331);
                     recoveredValue371 = (long)(recoveredValue332);
                              break joinrecoveredValue354;
                           } else {
                              com.spire.presentation.packages.sprwica[] recoveredValue356 = ((com.spire.presentation.packages.sprsjca)(this)).spr_u2031_;
                              com.spire.presentation.packages.sprwica recoveredValue357 = com.spire.presentation.packages.sprwica.spr_u203C_;
                              int recoveredValue358 = recoveredValue329 + (1);
                              ((java.lang.Object[])(recoveredValue356))[recoveredValue329] = recoveredValue357;
                              if (recoveredValue333 == 0) {
                                 recoveredValue369 = (int)(recoveredValue358);
                     recoveredValue370 = (long)(recoveredValue331);
                     recoveredValue371 = (long)(recoveredValue332);
                                 break joinrecoveredValue354;
                              } else {
                                 long[] recoveredValue360 = ((com.spire.presentation.packages.sprsjca)(this)).spr_u201C_;
                                 int recoveredValue361 = (recoveredValue330 - 2);
                                 long recoveredValue362 = recoveredValue360[recoveredValue361];
                                 long recoveredValue363 = recoveredValue362;
                                 long[] recoveredValue364 = ((com.spire.presentation.packages.sprsjca)(this)).spr_u201C_;
                                 int recoveredValue365 = (recoveredValue330 - 1);
                                 long recoveredValue366 = recoveredValue364[recoveredValue365];
                                 long recoveredValue367 = recoveredValue366;
                                 recoveredValue369 = (int)(recoveredValue358);
                     recoveredValue370 = (long)(recoveredValue363);
                     recoveredValue371 = (long)(recoveredValue367);
                                 break joinrecoveredValue354;
                              }
                           }
                           }
                           int recoveredValue372 = (recoveredValue333 % 2);
                           int recoveredValue398;
                           joinrecoveredValue373: {
                     if (recoveredValue372 != 0) {
                              long[] recoveredValue374 = ((com.spire.presentation.packages.sprsjca)(this)).spr_u201C_;
                              int recoveredValue375 = recoveredValue330 + (1);
                              java.lang.String[] recoveredValue376 = recoveredValue12[recoveredValue31];
                              java.lang.String recoveredValue377 = recoveredValue376[recoveredValue333];
                              long recoveredValue378 = com.spire.presentation.packages.sprpkja.spr_u25A9__u06E9__uFEFF__u2014_((java.lang.String)(recoveredValue377));
                              char recoveredValue379 = recoveredValue9[recoveredValue31];
                              long recoveredValue383;
                              joinrecoveredValue380: {
                        if (recoveredValue379 != 81) {
                                 recoveredValue383 = (long)(recoveredValue371);
                                 break joinrecoveredValue380;
                              } else {
                                 recoveredValue383 = (long)(0L);
                                 break joinrecoveredValue380;
                              }
                              }
                              long recoveredValue384 = (recoveredValue378 + recoveredValue383);
                              recoveredValue374[recoveredValue330] = recoveredValue384;
                              recoveredValue398 = (int)(recoveredValue375);
                              break joinrecoveredValue373;
                           } else {
                              long[] recoveredValue386 = ((com.spire.presentation.packages.sprsjca)(this)).spr_u201C_;
                              int recoveredValue387 = recoveredValue330 + (1);
                              java.lang.String[] recoveredValue388 = recoveredValue12[recoveredValue31];
                              java.lang.String recoveredValue389 = recoveredValue388[recoveredValue333];
                              long recoveredValue390 = com.spire.presentation.packages.sprpkja.spr_u25A9__u06E9__uFEFF__u2014_((java.lang.String)(recoveredValue389));
                              char recoveredValue391 = recoveredValue9[recoveredValue31];
                              long recoveredValue395;
                              joinrecoveredValue392: {
                        if (recoveredValue391 != 81) {
                                 recoveredValue395 = (long)(recoveredValue370);
                                 break joinrecoveredValue392;
                              } else {
                                 recoveredValue395 = (long)(0L);
                                 break joinrecoveredValue392;
                              }
                              }
                              long recoveredValue396 = (recoveredValue390 + recoveredValue395);
                              recoveredValue386[recoveredValue330] = recoveredValue396;
                              recoveredValue398 = (int)(recoveredValue387);
                              break joinrecoveredValue373;
                           }
                           }
                           int recoveredValue399 = recoveredValue333 + (1);
                           int recoveredValue400 = (int)(recoveredValue369);
                           int recoveredValue401 = (int)(recoveredValue398);
                           long recoveredValue402 = (long)(recoveredValue370);
                           long recoveredValue403 = (long)(recoveredValue371);
                           int recoveredValue404 = (int)(recoveredValue399);
                           int recoveredValue405 = (int)(recoveredValue399);
                           recoveredValue329 = recoveredValue400;
                           recoveredValue330 = recoveredValue401;
                           recoveredValue331 = recoveredValue402;
                           recoveredValue332 = recoveredValue403;
                           recoveredValue333 = recoveredValue404;
                           recoveredValue334 = recoveredValue405;
                           continue looprecoveredValue335;
                        }
                     }
                     }
                     case 83: case 115: {
                     int recoveredValue406 = 0;
                     int recoveredValue407 = (int)(recoveredValue29);
                     int recoveredValue408 = (int)(recoveredValue30);
                     long recoveredValue409 = (long)(recoveredValue32);
                     long recoveredValue410 = (long)(recoveredValue33);
                     int recoveredValue411 = (int)(recoveredValue406);
                     int recoveredValue412 = (int)(0);
                     looprecoveredValue413: while (true) {
                        java.lang.String[] recoveredValue414 = recoveredValue12[recoveredValue31];
                        int recoveredValue415 = recoveredValue414.length;
                        if (recoveredValue412 >= recoveredValue415) {
                           long[] recoveredValue416 = ((com.spire.presentation.packages.sprsjca)(this)).spr_u201C_;
                           int recoveredValue417 = (recoveredValue408 - 2);
                           long recoveredValue418 = recoveredValue416[recoveredValue417];
                           long recoveredValue419 = recoveredValue418;
                           long[] recoveredValue420 = ((com.spire.presentation.packages.sprsjca)(this)).spr_u201C_;
                           int recoveredValue421 = (recoveredValue408 - 1);
                           long recoveredValue422 = recoveredValue420[recoveredValue421];
                           long recoveredValue423 = recoveredValue422;
                           int recoveredValue424 = recoveredValue31 + (1);
                           int recoveredValue425 = (int)(recoveredValue407);
                           int recoveredValue426 = (int)(recoveredValue408);
                           int recoveredValue427 = (int)(recoveredValue424);
                           long recoveredValue428 = (long)(recoveredValue419);
                           long recoveredValue429 = (long)(recoveredValue423);
                           int recoveredValue430 = (int)(recoveredValue424);
                           recoveredValue29 = recoveredValue425;
                           recoveredValue30 = recoveredValue426;
                           recoveredValue31 = recoveredValue427;
                           recoveredValue32 = recoveredValue428;
                           recoveredValue33 = recoveredValue429;
                           recoveredValue34 = recoveredValue430;
                           continue looprecoveredValue35;
                        } else {
                           int recoveredValue431 = (recoveredValue411 % 4);
                           int recoveredValue451;
                           int recoveredValue452;
                           long recoveredValue453;
                           long recoveredValue454;
                           joinrecoveredValue432: {
                     if (recoveredValue431 != 0) {
                              recoveredValue451 = (int)(recoveredValue407);
                     recoveredValue452 = (int)(recoveredValue408);
                     recoveredValue453 = (long)(recoveredValue409);
                     recoveredValue454 = (long)(recoveredValue410);
                              break joinrecoveredValue432;
                           } else {
                              com.spire.presentation.packages.sprwica[] recoveredValue434 = ((com.spire.presentation.packages.sprsjca)(this)).spr_u2031_;
                              com.spire.presentation.packages.sprwica recoveredValue435 = com.spire.presentation.packages.sprwica.spr_u201C_;
                              int recoveredValue436 = recoveredValue407 + (1);
                              ((java.lang.Object[])(recoveredValue434))[recoveredValue407] = recoveredValue435;
                              long[] recoveredValue437 = ((com.spire.presentation.packages.sprsjca)(this)).spr_u201C_;
                              int recoveredValue438 = recoveredValue408 + (1);
                              recoveredValue437[recoveredValue408] = recoveredValue409;
                              long[] recoveredValue439 = ((com.spire.presentation.packages.sprsjca)(this)).spr_u201C_;
                              int recoveredValue440 = recoveredValue438 + (1);
                              recoveredValue439[recoveredValue438] = recoveredValue410;
                              if (recoveredValue411 == 0) {
                                 recoveredValue451 = (int)(recoveredValue436);
                     recoveredValue452 = (int)(recoveredValue440);
                     recoveredValue453 = (long)(recoveredValue409);
                     recoveredValue454 = (long)(recoveredValue410);
                                 break joinrecoveredValue432;
                              } else {
                                 long[] recoveredValue442 = ((com.spire.presentation.packages.sprsjca)(this)).spr_u201C_;
                                 int recoveredValue443 = (recoveredValue440 - 2);
                                 long recoveredValue444 = recoveredValue442[recoveredValue443];
                                 long recoveredValue445 = recoveredValue444;
                                 long[] recoveredValue446 = ((com.spire.presentation.packages.sprsjca)(this)).spr_u201C_;
                                 int recoveredValue447 = (recoveredValue440 - 1);
                                 long recoveredValue448 = recoveredValue446[recoveredValue447];
                                 long recoveredValue449 = recoveredValue448;
                                 recoveredValue451 = (int)(recoveredValue436);
                     recoveredValue452 = (int)(recoveredValue440);
                     recoveredValue453 = (long)(recoveredValue445);
                     recoveredValue454 = (long)(recoveredValue449);
                                 break joinrecoveredValue432;
                              }
                           }
                           }
                           int recoveredValue455 = (recoveredValue411 % 2);
                           int recoveredValue481;
                           joinrecoveredValue456: {
                     if (recoveredValue455 != 0) {
                              long[] recoveredValue457 = ((com.spire.presentation.packages.sprsjca)(this)).spr_u201C_;
                              int recoveredValue458 = recoveredValue452 + (1);
                              java.lang.String[] recoveredValue459 = recoveredValue12[recoveredValue31];
                              java.lang.String recoveredValue460 = recoveredValue459[recoveredValue411];
                              long recoveredValue461 = com.spire.presentation.packages.sprpkja.spr_u25A9__u06E9__uFEFF__u2014_((java.lang.String)(recoveredValue460));
                              char recoveredValue462 = recoveredValue9[recoveredValue31];
                              long recoveredValue466;
                              joinrecoveredValue463: {
                        if (recoveredValue462 != 83) {
                                 recoveredValue466 = (long)(recoveredValue454);
                                 break joinrecoveredValue463;
                              } else {
                                 recoveredValue466 = (long)(0L);
                                 break joinrecoveredValue463;
                              }
                              }
                              long recoveredValue467 = (recoveredValue461 + recoveredValue466);
                              recoveredValue457[recoveredValue452] = recoveredValue467;
                              recoveredValue481 = (int)(recoveredValue458);
                              break joinrecoveredValue456;
                           } else {
                              long[] recoveredValue469 = ((com.spire.presentation.packages.sprsjca)(this)).spr_u201C_;
                              int recoveredValue470 = recoveredValue452 + (1);
                              java.lang.String[] recoveredValue471 = recoveredValue12[recoveredValue31];
                              java.lang.String recoveredValue472 = recoveredValue471[recoveredValue411];
                              long recoveredValue473 = com.spire.presentation.packages.sprpkja.spr_u25A9__u06E9__uFEFF__u2014_((java.lang.String)(recoveredValue472));
                              char recoveredValue474 = recoveredValue9[recoveredValue31];
                              long recoveredValue478;
                              joinrecoveredValue475: {
                        if (recoveredValue474 != 83) {
                                 recoveredValue478 = (long)(recoveredValue453);
                                 break joinrecoveredValue475;
                              } else {
                                 recoveredValue478 = (long)(0L);
                                 break joinrecoveredValue475;
                              }
                              }
                              long recoveredValue479 = (recoveredValue473 + recoveredValue478);
                              recoveredValue469[recoveredValue452] = recoveredValue479;
                              recoveredValue481 = (int)(recoveredValue470);
                              break joinrecoveredValue456;
                           }
                           }
                           int recoveredValue482 = recoveredValue411 + (1);
                           int recoveredValue483 = (int)(recoveredValue451);
                           int recoveredValue484 = (int)(recoveredValue481);
                           long recoveredValue485 = (long)(recoveredValue453);
                           long recoveredValue486 = (long)(recoveredValue454);
                           int recoveredValue487 = (int)(recoveredValue482);
                           int recoveredValue488 = (int)(recoveredValue482);
                           recoveredValue407 = recoveredValue483;
                           recoveredValue408 = recoveredValue484;
                           recoveredValue409 = recoveredValue485;
                           recoveredValue410 = recoveredValue486;
                           recoveredValue411 = recoveredValue487;
                           recoveredValue412 = recoveredValue488;
                           continue looprecoveredValue413;
                        }
                     }
                     }
                     case 84: case 116: {
                     int recoveredValue489 = 0;
                     int recoveredValue490 = (int)(recoveredValue29);
                     int recoveredValue491 = (int)(recoveredValue30);
                     long recoveredValue492 = (long)(recoveredValue32);
                     long recoveredValue493 = (long)(recoveredValue33);
                     int recoveredValue494 = (int)(recoveredValue489);
                     int recoveredValue495 = (int)(0);
                     looprecoveredValue496: while (true) {
                        java.lang.String[] recoveredValue497 = recoveredValue12[recoveredValue31];
                        int recoveredValue498 = recoveredValue497.length;
                        if (recoveredValue495 >= recoveredValue498) {
                           long[] recoveredValue499 = ((com.spire.presentation.packages.sprsjca)(this)).spr_u201C_;
                           int recoveredValue500 = (recoveredValue491 - 2);
                           long recoveredValue501 = recoveredValue499[recoveredValue500];
                           long recoveredValue502 = recoveredValue501;
                           long[] recoveredValue503 = ((com.spire.presentation.packages.sprsjca)(this)).spr_u201C_;
                           int recoveredValue504 = (recoveredValue491 - 1);
                           long recoveredValue505 = recoveredValue503[recoveredValue504];
                           long recoveredValue506 = recoveredValue505;
                           int recoveredValue507 = recoveredValue31 + (1);
                           int recoveredValue508 = (int)(recoveredValue490);
                           int recoveredValue509 = (int)(recoveredValue491);
                           int recoveredValue510 = (int)(recoveredValue507);
                           long recoveredValue511 = (long)(recoveredValue502);
                           long recoveredValue512 = (long)(recoveredValue506);
                           int recoveredValue513 = (int)(recoveredValue507);
                           recoveredValue29 = recoveredValue508;
                           recoveredValue30 = recoveredValue509;
                           recoveredValue31 = recoveredValue510;
                           recoveredValue32 = recoveredValue511;
                           recoveredValue33 = recoveredValue512;
                           recoveredValue34 = recoveredValue513;
                           continue looprecoveredValue35;
                        } else {
                           int recoveredValue514 = (recoveredValue494 % 2);
                           int recoveredValue560;
                           int recoveredValue561;
                           long recoveredValue562;
                           long recoveredValue563;
                           joinrecoveredValue515: {
                     if (recoveredValue514 != 0) {
                              long[] recoveredValue516 = ((com.spire.presentation.packages.sprsjca)(this)).spr_u201C_;
                              int recoveredValue517 = recoveredValue491 + (1);
                              java.lang.String[] recoveredValue518 = recoveredValue12[recoveredValue31];
                              java.lang.String recoveredValue519 = recoveredValue518[recoveredValue494];
                              long recoveredValue520 = com.spire.presentation.packages.sprpkja.spr_u25A9__u06E9__uFEFF__u2014_((java.lang.String)(recoveredValue519));
                              char recoveredValue521 = recoveredValue9[recoveredValue31];
                              long recoveredValue525;
                              joinrecoveredValue522: {
                        if (recoveredValue521 != 84) {
                                 recoveredValue525 = (long)(recoveredValue493);
                                 break joinrecoveredValue522;
                              } else {
                                 recoveredValue525 = (long)(0L);
                                 break joinrecoveredValue522;
                              }
                              }
                              long recoveredValue526 = (recoveredValue520 + recoveredValue525);
                              recoveredValue516[recoveredValue491] = recoveredValue526;
                              recoveredValue560 = (int)(recoveredValue490);
                     recoveredValue561 = (int)(recoveredValue517);
                     recoveredValue562 = (long)(recoveredValue492);
                     recoveredValue563 = (long)(recoveredValue493);
                              break joinrecoveredValue515;
                           } else {
                              com.spire.presentation.packages.sprwica[] recoveredValue528 = ((com.spire.presentation.packages.sprsjca)(this)).spr_u2031_;
                              com.spire.presentation.packages.sprwica recoveredValue529 = com.spire.presentation.packages.sprwica.spr_u203C_;
                              int recoveredValue530 = recoveredValue490 + (1);
                              ((java.lang.Object[])(recoveredValue528))[recoveredValue490] = recoveredValue529;
                              long[] recoveredValue531 = ((com.spire.presentation.packages.sprsjca)(this)).spr_u201C_;
                              int recoveredValue532 = recoveredValue491 + (1);
                              recoveredValue531[recoveredValue491] = recoveredValue492;
                              long[] recoveredValue533 = ((com.spire.presentation.packages.sprsjca)(this)).spr_u201C_;
                              int recoveredValue534 = recoveredValue532 + (1);
                              recoveredValue533[recoveredValue532] = recoveredValue493;
                              long recoveredValue546;
                              long recoveredValue547;
                              joinrecoveredValue535: {
                        if (recoveredValue494 == 0) {
                                 recoveredValue546 = (long)(recoveredValue492);
                        recoveredValue547 = (long)(recoveredValue493);
                                 break joinrecoveredValue535;
                              } else {
                                 long[] recoveredValue537 = ((com.spire.presentation.packages.sprsjca)(this)).spr_u201C_;
                                 int recoveredValue538 = (recoveredValue534 - 2);
                                 long recoveredValue539 = recoveredValue537[recoveredValue538];
                                 long recoveredValue540 = recoveredValue539;
                                 long[] recoveredValue541 = ((com.spire.presentation.packages.sprsjca)(this)).spr_u201C_;
                                 int recoveredValue542 = (recoveredValue534 - 1);
                                 long recoveredValue543 = recoveredValue541[recoveredValue542];
                                 long recoveredValue544 = recoveredValue543;
                                 recoveredValue546 = (long)(recoveredValue540);
                        recoveredValue547 = (long)(recoveredValue544);
                                 break joinrecoveredValue535;
                              }
                              }
                              long[] recoveredValue548 = ((com.spire.presentation.packages.sprsjca)(this)).spr_u201C_;
                              int recoveredValue549 = recoveredValue534 + (1);
                              java.lang.String[] recoveredValue550 = recoveredValue12[recoveredValue31];
                              java.lang.String recoveredValue551 = recoveredValue550[recoveredValue494];
                              long recoveredValue552 = com.spire.presentation.packages.sprpkja.spr_u25A9__u06E9__uFEFF__u2014_((java.lang.String)(recoveredValue551));
                              char recoveredValue553 = recoveredValue9[recoveredValue31];
                              long recoveredValue557;
                              joinrecoveredValue554: {
                        if (recoveredValue553 != 84) {
                                 recoveredValue557 = (long)(recoveredValue546);
                                 break joinrecoveredValue554;
                              } else {
                                 recoveredValue557 = (long)(0L);
                                 break joinrecoveredValue554;
                              }
                              }
                              long recoveredValue558 = (recoveredValue552 + recoveredValue557);
                              recoveredValue548[recoveredValue534] = recoveredValue558;
                              recoveredValue560 = (int)(recoveredValue530);
                     recoveredValue561 = (int)(recoveredValue549);
                     recoveredValue562 = (long)(recoveredValue546);
                     recoveredValue563 = (long)(recoveredValue547);
                              break joinrecoveredValue515;
                           }
                           }
                           int recoveredValue564 = recoveredValue494 + (1);
                           int recoveredValue565 = (int)(recoveredValue560);
                           int recoveredValue566 = (int)(recoveredValue561);
                           long recoveredValue567 = (long)(recoveredValue562);
                           long recoveredValue568 = (long)(recoveredValue563);
                           int recoveredValue569 = (int)(recoveredValue564);
                           int recoveredValue570 = (int)(recoveredValue564);
                           recoveredValue490 = recoveredValue565;
                           recoveredValue491 = recoveredValue566;
                           recoveredValue492 = recoveredValue567;
                           recoveredValue493 = recoveredValue568;
                           recoveredValue494 = recoveredValue569;
                           recoveredValue495 = recoveredValue570;
                           continue looprecoveredValue496;
                        }
                     }
                     }
                     case 86: case 118: {
                     int recoveredValue571 = 0;
                     int recoveredValue572 = (int)(recoveredValue29);
                     int recoveredValue573 = (int)(recoveredValue30);
                     long recoveredValue574 = (long)(recoveredValue33);
                     int recoveredValue575 = (int)(recoveredValue571);
                     int recoveredValue576 = (int)(0);
                     looprecoveredValue577: while (true) {
                        java.lang.String[] recoveredValue578 = recoveredValue12[recoveredValue31];
                        int recoveredValue579 = recoveredValue578.length;
                        if (recoveredValue576 >= recoveredValue579) {
                           int recoveredValue580 = recoveredValue31 + (1);
                           int recoveredValue581 = (int)(recoveredValue572);
                           int recoveredValue582 = (int)(recoveredValue573);
                           int recoveredValue583 = (int)(recoveredValue580);
                           long recoveredValue584 = (long)(recoveredValue32);
                           long recoveredValue585 = (long)(recoveredValue574);
                           int recoveredValue586 = (int)(recoveredValue580);
                           recoveredValue29 = recoveredValue581;
                           recoveredValue30 = recoveredValue582;
                           recoveredValue31 = recoveredValue583;
                           recoveredValue32 = recoveredValue584;
                           recoveredValue33 = recoveredValue585;
                           recoveredValue34 = recoveredValue586;
                           continue looprecoveredValue35;
                        } else {
                           com.spire.presentation.packages.sprwica[] recoveredValue587 = ((com.spire.presentation.packages.sprsjca)(this)).spr_u2031_;
                           com.spire.presentation.packages.sprwica recoveredValue588 = com.spire.presentation.packages.sprwica.spr_u201D_;
                           int recoveredValue589 = recoveredValue572 + (1);
                           ((java.lang.Object[])(recoveredValue587))[recoveredValue572] = recoveredValue588;
                           long[] recoveredValue590 = ((com.spire.presentation.packages.sprsjca)(this)).spr_u201C_;
                           int recoveredValue591 = recoveredValue573 + (1);
                           recoveredValue590[recoveredValue573] = recoveredValue32;
                           long[] recoveredValue592 = ((com.spire.presentation.packages.sprsjca)(this)).spr_u201C_;
                           int recoveredValue593 = recoveredValue591 + (1);
                           java.lang.String[] recoveredValue594 = recoveredValue12[recoveredValue31];
                           java.lang.String recoveredValue595 = recoveredValue594[recoveredValue575];
                           long recoveredValue596 = com.spire.presentation.packages.sprpkja.spr_u25A9__u06E9__uFEFF__u2014_((java.lang.String)(recoveredValue595));
                           char recoveredValue597 = recoveredValue9[recoveredValue31];
                           long recoveredValue601;
                           joinrecoveredValue598: {
                     if (recoveredValue597 != 86) {
                              recoveredValue601 = (long)(recoveredValue574);
                              break joinrecoveredValue598;
                           } else {
                              recoveredValue601 = (long)(0L);
                              break joinrecoveredValue598;
                           }
                           }
                           long recoveredValue602 = (recoveredValue596 + recoveredValue601);
                           recoveredValue592[recoveredValue591] = recoveredValue602;
                           java.lang.String[] recoveredValue603 = recoveredValue12[recoveredValue31];
                           java.lang.String recoveredValue604 = recoveredValue603[recoveredValue575];
                           int recoveredValue605 = recoveredValue575 + (1);
                           long recoveredValue606 = com.spire.presentation.packages.sprpkja.spr_u25A9__u06E9__uFEFF__u2014_((java.lang.String)(recoveredValue604));
                           long recoveredValue607 = (recoveredValue574 + recoveredValue606);
                           long recoveredValue608 = recoveredValue607;
                           int recoveredValue609 = (int)(recoveredValue589);
                           int recoveredValue610 = (int)(recoveredValue593);
                           long recoveredValue611 = (long)(recoveredValue608);
                           int recoveredValue612 = (int)(recoveredValue605);
                           int recoveredValue613 = (int)(recoveredValue605);
                           recoveredValue572 = recoveredValue609;
                           recoveredValue573 = recoveredValue610;
                           recoveredValue574 = recoveredValue611;
                           recoveredValue575 = recoveredValue612;
                           recoveredValue576 = recoveredValue613;
                           continue looprecoveredValue577;
                        }
                     }
                     }
                     case 90: case 122: {
                     int recoveredValue614 = recoveredValue29 + (1);
                     int recoveredValue615 = recoveredValue31 + (1);
                     int recoveredValue616 = (int)(recoveredValue614);
                     int recoveredValue617 = (int)(recoveredValue30);
                     int recoveredValue618 = (int)(recoveredValue615);
                     long recoveredValue619 = (long)(recoveredValue32);
                     long recoveredValue620 = (long)(recoveredValue33);
                     int recoveredValue621 = (int)(recoveredValue615);
                     recoveredValue29 = recoveredValue616;
                     recoveredValue30 = recoveredValue617;
                     recoveredValue31 = recoveredValue618;
                     recoveredValue32 = recoveredValue619;
                     recoveredValue33 = recoveredValue620;
                     recoveredValue34 = recoveredValue621;
                     continue looprecoveredValue35;
                     }
                  }
               }
            }
         } else {
            com.spire.presentation.packages.sprxwha recoveredValue622 = ((com.spire.presentation.packages.sprawha)(recoveredValue4)).spr_u2534_((int)(recoveredValue18));
            java.lang.String recoveredValue623 = ((com.spire.presentation.packages.sprxwha)(recoveredValue622)).spr_u2540_();
            char recoveredValue624 = ((java.lang.String)(recoveredValue623)).charAt((int)(0));
            recoveredValue9[recoveredValue18] = recoveredValue624;
            com.spire.presentation.packages.sprxwha recoveredValue625 = ((com.spire.presentation.packages.sprawha)(recoveredValue4)).spr_u2534_((int)(recoveredValue18));
            java.lang.String recoveredValue626 = ((com.spire.presentation.packages.sprxwha)(recoveredValue625)).spr_u2540_();
            java.lang.String recoveredValue627 = com.spire.presentation.packages.sprraia.spr_u00A7__u222B__uFEFF__u2014_((java.lang.String)(recoveredValue626), (int)(0), (int)(1));
            java.lang.String recoveredValue628 = "-";
            java.lang.String recoveredValue629 = "s\t";
            java.lang.String recoveredValue630 = com.spire.presentation.packages.spragj.spr_u2156__u201C_((java.lang.String)(recoveredValue629));
            java.lang.String recoveredValue631 = ((java.lang.String)(recoveredValue627)).replace((java.lang.CharSequence)(recoveredValue628), (java.lang.CharSequence)(recoveredValue630));
            java.lang.String recoveredValue632 = com.spire.presentation.packages.sprraia.spr_u2542__u222B__uFEFF__u2014_((java.lang.String)(recoveredValue631));
            java.lang.String recoveredValue633 = recoveredValue632;
            java.lang.String[] recoveredValue634 = com.spire.presentation.packages.sprraia.spr_u257C__u222B__uFEFF__u2014_((java.lang.String)(recoveredValue633), (char[])(recoveredValue6));
            ((java.lang.Object[])(recoveredValue12))[recoveredValue18] = recoveredValue634;
            char recoveredValue635 = recoveredValue9[recoveredValue18];
            switch ((int)(recoveredValue635)) {
               case 65: case 97: {
               int recoveredValue636 = (int)(recoveredValue16);
               int recoveredValue637 = (int)(recoveredValue17);
               int recoveredValue638 = (int)(recoveredValue16);
               looprecoveredValue639: while (true) {
                  if (0 != 0) {
                     int recoveredValue640 = (int)(recoveredValue636);
                     int recoveredValue641 = (int)(recoveredValue637);
                     int recoveredValue642 = (int)(recoveredValue638);
                     recoveredValue636 = recoveredValue640;
                     recoveredValue637 = recoveredValue641;
                     recoveredValue638 = recoveredValue642;
                     continue looprecoveredValue639;
                  } else {
                     java.lang.String[] recoveredValue643 = recoveredValue12[recoveredValue18];
                     int recoveredValue644 = recoveredValue643.length;
                     int recoveredValue645 = (recoveredValue644 / 6);
                     int recoveredValue646 = (recoveredValue638 + recoveredValue645);
                     int recoveredValue647 = recoveredValue646;
                     java.lang.String[] recoveredValue648 = recoveredValue12[recoveredValue18];
                     int recoveredValue649 = recoveredValue648.length;
                     int recoveredValue650 = (recoveredValue649 / 3);
                     int recoveredValue651 = (recoveredValue637 + recoveredValue650);
                     int recoveredValue652 = recoveredValue651;
                     int recoveredValue653 = recoveredValue18 + (1);
                     int recoveredValue654 = (int)(recoveredValue647);
                     int recoveredValue655 = (int)(recoveredValue652);
                     int recoveredValue656 = (int)(recoveredValue653);
                     int recoveredValue657 = (int)(recoveredValue653);
                     recoveredValue16 = recoveredValue654;
                     recoveredValue17 = recoveredValue655;
                     recoveredValue18 = recoveredValue656;
                     recoveredValue19 = recoveredValue657;
                     continue looprecoveredValue20;
                  }
               }
               }
               case 66: case 68: case 69: case 70: case 71: case 73: case 74: case 75: case 78: case 79: case 80: case 82: case 85: case 87: case 88: case 89: case 91: case 92: case 93: case 94: case 95: case 96: case 98: case 100: case 101: case 102: case 103: case 105: case 106: case 107: case 110: case 111: case 112: case 114: case 117: case 119: case 120: case 121: default: {
               int recoveredValue658 = recoveredValue18 + (1);
               int recoveredValue659 = (int)(recoveredValue16);
               int recoveredValue660 = (int)(recoveredValue17);
               int recoveredValue661 = (int)(recoveredValue658);
               int recoveredValue662 = (int)(recoveredValue658);
               recoveredValue16 = recoveredValue659;
               recoveredValue17 = recoveredValue660;
               recoveredValue18 = recoveredValue661;
               recoveredValue19 = recoveredValue662;
               continue looprecoveredValue20;
               }
               case 67: case 99: {
               java.lang.String[] recoveredValue663 = recoveredValue12[recoveredValue18];
               int recoveredValue664 = recoveredValue663.length;
               int recoveredValue665 = (recoveredValue664 / 6);
               int recoveredValue666 = (recoveredValue16 + recoveredValue665);
               int recoveredValue667 = recoveredValue666;
               java.lang.String[] recoveredValue668 = recoveredValue12[recoveredValue18];
               int recoveredValue669 = recoveredValue668.length;
               int recoveredValue670 = (recoveredValue17 + recoveredValue669);
               int recoveredValue671 = recoveredValue670;
               int recoveredValue672 = recoveredValue18 + (1);
               int recoveredValue673 = (int)(recoveredValue667);
               int recoveredValue674 = (int)(recoveredValue671);
               int recoveredValue675 = (int)(recoveredValue672);
               int recoveredValue676 = (int)(recoveredValue672);
               recoveredValue16 = recoveredValue673;
               recoveredValue17 = recoveredValue674;
               recoveredValue18 = recoveredValue675;
               recoveredValue19 = recoveredValue676;
               continue looprecoveredValue20;
               }
               case 72: case 104: {
               java.lang.String[] recoveredValue677 = recoveredValue12[recoveredValue18];
               int recoveredValue678 = recoveredValue677.length;
               int recoveredValue679 = (recoveredValue16 + recoveredValue678);
               int recoveredValue680 = recoveredValue679;
               java.lang.String[] recoveredValue681 = recoveredValue12[recoveredValue18];
               int recoveredValue682 = recoveredValue681.length;
               int recoveredValue683 = (recoveredValue682 * 2);
               int recoveredValue684 = (recoveredValue17 + recoveredValue683);
               int recoveredValue685 = recoveredValue684;
               int recoveredValue686 = recoveredValue18 + (1);
               int recoveredValue687 = (int)(recoveredValue680);
               int recoveredValue688 = (int)(recoveredValue685);
               int recoveredValue689 = (int)(recoveredValue686);
               int recoveredValue690 = (int)(recoveredValue686);
               recoveredValue16 = recoveredValue687;
               recoveredValue17 = recoveredValue688;
               recoveredValue18 = recoveredValue689;
               recoveredValue19 = recoveredValue690;
               continue looprecoveredValue20;
               }
               case 76: case 108: {
               java.lang.String[] recoveredValue691 = recoveredValue12[recoveredValue18];
               int recoveredValue692 = recoveredValue691.length;
               int recoveredValue693 = (recoveredValue692 / 2);
               int recoveredValue694 = (recoveredValue16 + recoveredValue693);
               int recoveredValue695 = recoveredValue694;
               java.lang.String[] recoveredValue696 = recoveredValue12[recoveredValue18];
               int recoveredValue697 = recoveredValue696.length;
               int recoveredValue698 = (recoveredValue17 + recoveredValue697);
               int recoveredValue699 = recoveredValue698;
               int recoveredValue700 = recoveredValue18 + (1);
               int recoveredValue701 = (int)(recoveredValue695);
               int recoveredValue702 = (int)(recoveredValue699);
               int recoveredValue703 = (int)(recoveredValue700);
               int recoveredValue704 = (int)(recoveredValue700);
               recoveredValue16 = recoveredValue701;
               recoveredValue17 = recoveredValue702;
               recoveredValue18 = recoveredValue703;
               recoveredValue19 = recoveredValue704;
               continue looprecoveredValue20;
               }
               case 77: case 109: {
               java.lang.String[] recoveredValue705 = recoveredValue12[recoveredValue18];
               int recoveredValue706 = recoveredValue705.length;
               int recoveredValue707 = (recoveredValue706 / 2);
               int recoveredValue708 = (recoveredValue16 + recoveredValue707);
               int recoveredValue709 = recoveredValue708;
               java.lang.String[] recoveredValue710 = recoveredValue12[recoveredValue18];
               int recoveredValue711 = recoveredValue710.length;
               int recoveredValue712 = (recoveredValue17 + recoveredValue711);
               int recoveredValue713 = recoveredValue712;
               int recoveredValue714 = recoveredValue18 + (1);
               int recoveredValue715 = (int)(recoveredValue709);
               int recoveredValue716 = (int)(recoveredValue713);
               int recoveredValue717 = (int)(recoveredValue714);
               int recoveredValue718 = (int)(recoveredValue714);
               recoveredValue16 = recoveredValue715;
               recoveredValue17 = recoveredValue716;
               recoveredValue18 = recoveredValue717;
               recoveredValue19 = recoveredValue718;
               continue looprecoveredValue20;
               }
               case 81: case 113: {
               java.lang.String[] recoveredValue719 = recoveredValue12[recoveredValue18];
               int recoveredValue720 = recoveredValue719.length;
               int recoveredValue721 = (recoveredValue720 / 4);
               int recoveredValue722 = (recoveredValue16 + recoveredValue721);
               int recoveredValue723 = recoveredValue722;
               java.lang.String[] recoveredValue724 = recoveredValue12[recoveredValue18];
               int recoveredValue725 = recoveredValue724.length;
               int recoveredValue726 = (recoveredValue17 + recoveredValue725);
               int recoveredValue727 = recoveredValue726;
               int recoveredValue728 = recoveredValue18 + (1);
               int recoveredValue729 = (int)(recoveredValue723);
               int recoveredValue730 = (int)(recoveredValue727);
               int recoveredValue731 = (int)(recoveredValue728);
               int recoveredValue732 = (int)(recoveredValue728);
               recoveredValue16 = recoveredValue729;
               recoveredValue17 = recoveredValue730;
               recoveredValue18 = recoveredValue731;
               recoveredValue19 = recoveredValue732;
               continue looprecoveredValue20;
               }
               case 83: case 115: {
               java.lang.String[] recoveredValue733 = recoveredValue12[recoveredValue18];
               int recoveredValue734 = recoveredValue733.length;
               int recoveredValue735 = (recoveredValue734 / 4);
               int recoveredValue736 = (recoveredValue16 + recoveredValue735);
               int recoveredValue737 = recoveredValue736;
               java.lang.String[] recoveredValue738 = recoveredValue12[recoveredValue18];
               int recoveredValue739 = recoveredValue738.length;
               int recoveredValue740 = (recoveredValue739 + 2);
               int recoveredValue741 = (recoveredValue17 + recoveredValue740);
               int recoveredValue742 = recoveredValue741;
               int recoveredValue743 = recoveredValue18 + (1);
               int recoveredValue744 = (int)(recoveredValue737);
               int recoveredValue745 = (int)(recoveredValue742);
               int recoveredValue746 = (int)(recoveredValue743);
               int recoveredValue747 = (int)(recoveredValue743);
               recoveredValue16 = recoveredValue744;
               recoveredValue17 = recoveredValue745;
               recoveredValue18 = recoveredValue746;
               recoveredValue19 = recoveredValue747;
               continue looprecoveredValue20;
               }
               case 84: case 116: {
               java.lang.String[] recoveredValue748 = recoveredValue12[recoveredValue18];
               int recoveredValue749 = recoveredValue748.length;
               int recoveredValue750 = (recoveredValue749 / 2);
               int recoveredValue751 = (recoveredValue16 + recoveredValue750);
               int recoveredValue752 = recoveredValue751;
               java.lang.String[] recoveredValue753 = recoveredValue12[recoveredValue18];
               int recoveredValue754 = recoveredValue753.length;
               int recoveredValue755 = (recoveredValue754 + 2);
               int recoveredValue756 = (recoveredValue17 + recoveredValue755);
               int recoveredValue757 = recoveredValue756;
               int recoveredValue758 = recoveredValue18 + (1);
               int recoveredValue759 = (int)(recoveredValue752);
               int recoveredValue760 = (int)(recoveredValue757);
               int recoveredValue761 = (int)(recoveredValue758);
               int recoveredValue762 = (int)(recoveredValue758);
               recoveredValue16 = recoveredValue759;
               recoveredValue17 = recoveredValue760;
               recoveredValue18 = recoveredValue761;
               recoveredValue19 = recoveredValue762;
               continue looprecoveredValue20;
               }
               case 86: case 118: {
               java.lang.String[] recoveredValue763 = recoveredValue12[recoveredValue18];
               int recoveredValue764 = recoveredValue763.length;
               int recoveredValue765 = (recoveredValue16 + recoveredValue764);
               int recoveredValue766 = recoveredValue765;
               java.lang.String[] recoveredValue767 = recoveredValue12[recoveredValue18];
               int recoveredValue768 = recoveredValue767.length;
               int recoveredValue769 = (recoveredValue768 * 2);
               int recoveredValue770 = (recoveredValue17 + recoveredValue769);
               int recoveredValue771 = recoveredValue770;
               int recoveredValue772 = recoveredValue18 + (1);
               int recoveredValue773 = (int)(recoveredValue766);
               int recoveredValue774 = (int)(recoveredValue771);
               int recoveredValue775 = (int)(recoveredValue772);
               int recoveredValue776 = (int)(recoveredValue772);
               recoveredValue16 = recoveredValue773;
               recoveredValue17 = recoveredValue774;
               recoveredValue18 = recoveredValue775;
               recoveredValue19 = recoveredValue776;
               continue looprecoveredValue20;
               }
               case 90: case 122: {
               int recoveredValue777 = recoveredValue16 + (1);
               int recoveredValue778 = recoveredValue18 + (1);
               int recoveredValue779 = (int)(recoveredValue777);
               int recoveredValue780 = (int)(recoveredValue17);
               int recoveredValue781 = (int)(recoveredValue778);
               int recoveredValue782 = (int)(recoveredValue778);
               recoveredValue16 = recoveredValue779;
               recoveredValue17 = recoveredValue780;
               recoveredValue18 = recoveredValue781;
               recoveredValue19 = recoveredValue782;
               continue looprecoveredValue20;
               }
            }
         }
      }
   }
}
