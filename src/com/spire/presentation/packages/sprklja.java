package com.spire.presentation.packages;

import java.awt.Font;
import java.awt.font.TextAttribute;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.Map;

public final class sprklja implements sprkq, sprxt, Cloneable {
   private static final char spr_u233B_ = '\u0086';
   private static final char spr_u224C_ = '±';
   private float spr_u232D_;
   private static final char spr_u222E_ = 'ÿ';
   private static final char spr_u232C_ = '\u0080';
   private static final char spr_u224B_ = '\u0082';
   private String spr_uFE34_;
   private String spr_u2042_;
   private static final char spr_u2030_ = '\u0081';
   private static final char spr_uFE3C_ = 'M';
   private boolean spr_u2023_;
   private static final char spr_u2013_ = '\u0088';
   private static final char spr_uFEFF__u2014_ = 'Ì';
   private char spr_u00AC_;
   private static final char spr_uFE3B_ = '\u0081';
   private int spr_u203B_ ;
   private static final char spr_u00A7_ = '\u0000';
   private static final char spr_u2046_ = '£';
   private final sprlsja spr_u2122_;
   private boolean spr_u2021_;
   private static final char spr_u2022_ = 'º';
   private static final char spr_u00AE_ = 'î';
   private String spr_u00A9_ ;
   public static float[] spr_u2019_;
   private static final char spr_u00B6_ = '¡';
   private static final char spr_u201C_ = '²';
   private final Map<TextAttribute, Object> spr_u2018_;
   private Font spr_u2020_;
   private static final char spr_u2026_ = '\u0002';
   private static final char spr_u203C_ = '\u0001';
   private static final char spr_u201D_ = 'Þ';
   private static final char spr_u2031_ = '¢';

   

   public Font spr_u21A0__u00AC_/* $VF was: spr↠¬ */() {
      if (this.spr_u2021_) {
         throw new sprquha(sprrhq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001f\u0006=\u0006\"\u0002;\u0002=G&\u0014o\u000e!\u0011.\u000b&\u0003"));
      } else {
         return this.spr_u2020_;
      }
   }

   

   @sprgta(spr_u25A5__u2019_ = false)
   public boolean spr_u222B__u233C__uFEFF__u2014_/* $VF was: spr∫⌼﻿— */() {
      return !sprraia.spr_u2551__u2540_/* $VF was: spr║╀ */(this.spr_uFE34_);
   }

   

   public float spr_u252F__u2013_/* $VF was: spr┯– */() {
      return this.spr_u232D_;
   }

   public static com.spire.presentation.packages.sprklja spr_u232C__u233B__uFEFF__u2014_(java.awt.Font arg0) {
      if (arg0 != null) {
         com.spire.presentation.packages.sprklja recoveredValue1 = new com.spire.presentation.packages.sprklja((java.awt.Font)(arg0));
         return (com.spire.presentation.packages.sprklja)(recoveredValue1);
      } else {
         return (com.spire.presentation.packages.sprklja)(null);
      }
   }

   

   public sprlsja spr_u25A2__u00A9_/* $VF was: spr▢© */() {
      return this.spr_u2122_;
   }

   public int spr_u322D__u20DF__u233B__uFEFF__u2014_/* $VF was: spr㈭⃟⌻﻿— */() {
      this.spr_u25A2__u00A9_/* $VF was: spr▢© */();
      return sprlsja.spr_uFE3B_.getFontMetrics(this.spr_u21A0__u00AC_/* $VF was: spr↠¬ */()).getHeight();
   }

   @Override
   public int hashCode() {
      return this.spr_u21A0__u00AC_/* $VF was: spr↠¬ */().hashCode();
   }

   public static sprklja spr_u00B6__u233C__uFEFF__u2014_/* $VF was: spr¶⌼﻿— */(sprklja sprklja, int i, float f) {
      sprklja sprkljax = (sprklja)sprklja.spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */();
      double d0 = 0.0;
      sprklja sprkljaxx;
      if (sprqbga.spr_u2157__u2046__uFEFF__u2014_/* $VF was: spr⅗⁆﻿— */(i)) {
         sprkljaxx = sprkljax;
         sprkljax.spr_u232D_ = sprqbga.spr_u322B__u20E1__u2046__uFEFF__u2014_/* $VF was: spr㈫⃡⁆﻿— */(2, sprklja.spr_u252B__u00A7__uFEFF__u2014_/* $VF was: spr┫§﻿— */(), f, sprkljax.spr_u2020_.getSize());
         d0 = sprkljax.spr_u232D_;
      } else if (i == 3) {
         if (sprqbga.spr_u2157__u2046__uFEFF__u2014_/* $VF was: spr⅗⁆﻿— */(sprklja.spr_u252B__u00A7__uFEFF__u2014_/* $VF was: spr┫§﻿— */())) {
            d0 = sprqbga.spr_u322B__u20E1__u2046__uFEFF__u2014_/* $VF was: spr㈫⃡⁆﻿— */(2, i, f, sprkljax.spr_u2020_.getSize());
            sprkljaxx = sprkljax;
            sprkljax.spr_u232D_ = (float)d0;
         } else {
            sprklja sprkljaxxx = new sprklja(sprkljax.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */(), sprkljax.spr_u252F__u2013_/* $VF was: spr┯– */(), 0);
            sprkljaxx = sprkljax;
            d0 = sprqbga.spr_u322B__u20E1__u2046__uFEFF__u2014_/* $VF was: spr㈫⃡⁆﻿— */(sprklja.spr_u252B__u00A7__uFEFF__u2014_/* $VF was: spr┫§﻿— */(), 2, f, sprkljaxxx.spr_u2583__u25A5_/* $VF was: spr▃▥ */());
            sprkljax.spr_u232D_ = (float)d0;
         }
      } else {
         label43: {
            if (i == 6) {
               if (sprqbga.spr_u2157__u2046__uFEFF__u2014_/* $VF was: spr⅗⁆﻿— */(sprklja.spr_u252B__u00A7__uFEFF__u2014_/* $VF was: spr┫§﻿— */())) {
                  d0 = sprqbga.spr_u322B__u20E1__u2046__uFEFF__u2014_/* $VF was: spr㈫⃡⁆﻿— */(2, i, f, sprkljax.spr_u2020_.getSize());
                  sprkljaxx = sprkljax;
                  sprkljax.spr_u232D_ = (float)d0;
                  break label43;
               }

               if (sprklja.spr_u252B__u00A7__uFEFF__u2014_/* $VF was: spr┫§﻿— */() == 6) {
                  d0 = sprqbga.spr_u322B__u20E1__u2046__uFEFF__u2014_/* $VF was: spr㈫⃡⁆﻿— */(2, i, f, sprkljax.spr_u252F__u2013_/* $VF was: spr┯– */());
                  sprkljaxx = sprkljax;
                  sprkljax.spr_u232D_ = (float)d0;
                  break label43;
               }

               if (sprklja.spr_u252B__u00A7__uFEFF__u2014_/* $VF was: spr┫§﻿— */() == 3) {
                  sprklja sprkljaxxx = new sprklja(sprkljax.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */(), sprkljax.spr_u252F__u2013_/* $VF was: spr┯– */(), 0);
                  d0 = sprqbga.spr_u322B__u20E1__u2046__uFEFF__u2014_/* $VF was: spr㈫⃡⁆﻿— */(2, 3, sprqbga.spr_u250E__u2046__uFEFF__u2014_/* $VF was: spr┎⁆﻿— */(), sprkljaxxx.spr_u2583__u25A5_/* $VF was: spr▃▥ */());
                  sprkljaxx = sprkljax;
                  sprkljax.spr_u232D_ = (float)d0;
                  break label43;
               }
            } else if (i == 5) {
               if (sprqbga.spr_u2157__u2046__uFEFF__u2014_/* $VF was: spr⅗⁆﻿— */(sprklja.spr_u252B__u00A7__uFEFF__u2014_/* $VF was: spr┫§﻿— */())) {
                  d0 = sprqbga.spr_u322B__u20E1__u2046__uFEFF__u2014_/* $VF was: spr㈫⃡⁆﻿— */(2, i, f, sprkljax.spr_u2020_.getSize());
                  sprkljaxx = sprkljax;
                  sprkljax.spr_u232D_ = (float)d0;
                  break label43;
               }

               if (sprklja.spr_u252B__u00A7__uFEFF__u2014_/* $VF was: spr┫§﻿— */() == 3) {
                  new sprklja(sprkljax.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */(), sprkljax.spr_u252F__u2013_/* $VF was: spr┯– */(), 0);
                  d0 = sprqbga.spr_u322B__u20E1__u2046__uFEFF__u2014_/* $VF was: spr㈫⃡⁆﻿— */(6, i, f, sprkljax.spr_u252F__u2013_/* $VF was: spr┯– */());
                  sprkljaxx = sprkljax;
                  sprkljax.spr_u232D_ = (float)d0;
                  break label43;
               }

               if (sprklja.spr_u252B__u00A7__uFEFF__u2014_/* $VF was: spr┫§﻿— */() == 6) {
                  sprklja sprkljaxxx = new sprklja(sprkljax.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */(), sprkljax.spr_u252F__u2013_/* $VF was: spr┯– */(), 0);
                  sprkljaxx = sprkljax;
                  sprkljax.spr_u232D_ = sprqbga.spr_u251A__u2046__uFEFF__u2014_/* $VF was: spr┚⁆﻿— */(2, 6, sprkljaxxx.spr_u2583__u25A5_/* $VF was: spr▃▥ */() * sprqbga.spr_u250E__u2046__uFEFF__u2014_/* $VF was: spr┎⁆﻿— */());
                  break label43;
               }
            } else {
               d0 = sprqbga.spr_u251A__u2046__uFEFF__u2014_/* $VF was: spr┚⁆﻿— */(2, i, sprkljax.spr_u2020_.getSize());
               sprkljax.spr_u232D_ = sprqbga.spr_u251A__u2046__uFEFF__u2014_/* $VF was: spr┚⁆﻿— */(2, sprklja.spr_u252B__u00A7__uFEFF__u2014_/* $VF was: spr┫§﻿— */(), (float)d0);
            }

            sprkljaxx = sprkljax;
         }
      }

      sprkljaxx.spr_u2018_.put(TextAttribute.SIZE, new Float(d0));
      sprkljax.spr_u2020_ = sprkljax.spr_u2122_.spr_u215F__u233B__uFEFF__u2014_/* $VF was: spr⅟⌻﻿— */().deriveFont(sprkljax.spr_u2018_);
      return sprkljax;
   }

   public static Font spr_u2542__u233B__uFEFF__u2014_/* $VF was: spr╂⌻﻿— */(sprklja sprklja) {
      return sprklja == null ? null : sprklja.spr_u21A0__u00AC_/* $VF was: spr↠¬ */();
   }

   public boolean spr_u215F__u2527_/* $VF was: spr⅟┧ */() {
      try {
         if (TextAttribute.UNDERLINE_ON.equals((Integer)this.spr_u21A0__u00AC_/* $VF was: spr↠¬ */().getAttributes().get(TextAttribute.UNDERLINE))) {
            return true;
         }
      } catch (Exception exception) {
      }

      return false;
   }

   public boolean spr_u2339__u233C__uFEFF__u2014_/* $VF was: spr⌹⌼﻿— */() {
      try {
         if (TextAttribute.STRIKETHROUGH_ON.equals((Boolean)this.spr_u21A0__u00AC_/* $VF was: spr↠¬ */().getAttributes().get(TextAttribute.STRIKETHROUGH))) {
            return true;
         }
      } catch (Exception exception) {
      }

      return false;
   }

   @sprgta(spr_u25A5__u2019_ = false)
   public String spr_u215C__u233B__uFEFF__u2014_/* $VF was: spr⅜⌻﻿— */() {
      return this.spr_uFE34_;
   }

   public static sprlsja spr_u2529__u233B__uFEFF__u2014_/* $VF was: spr┩⌻﻿— */(String s) {
      try {
         return new sprlsja(s);
      } catch (Exception exception) {
         return sprlsja.spr_u2326__u233C__uFEFF__u2014_/* $VF was: spr⌦⌼﻿— */();
      }
   }

   public float spr_u2594__u233B__uFEFF__u2014_/* $VF was: spr▔⌻﻿— */(float f) {
      return this.spr_u252C__u233B_/* $VF was: spr┬⌻ */() * sprqbga.spr_u251A__u2046__uFEFF__u2014_/* $VF was: spr┚⁆﻿— */(this.spr_u203B_, 4, this.spr_u232D_) * f;
   }

   @Override
   public String toString() {
      return new StringBuilder()
         .insert(0, sprdcka.spr_u2156__u201C_/* $VF was: spr⅖“ */("}\u000fI'Rs\u0006\u0007G$Ct"))
         .append(this.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */())
         .append(sprrhq.spr_u2156__u201C_/* $VF was: spr⅖“ */("Ko4&\u001d*Z"))
         .append(this.spr_u252F__u2013_/* $VF was: spr┯– */())
         .append(sprdcka.spr_u2156__u201C_/* $VF was: spr⅖“ */("\niu=_%Ct"))
         .append(this.spr_u2156__u00AE_/* $VF was: spr⅖® */())
         .append(sprrhq.spr_u2156__u201C_/* $VF was: spr⅖“ */("cG\u001a\t&\u0013<Z"))
         .append(this.spr_u252B__u00A7__uFEFF__u2014_/* $VF was: spr┫§﻿— */())
         .append("]")
         .toString();
   }

   public float spr_u2018__u233B__uFEFF__u2014_/* $VF was: spr‘⌻﻿— */() {
      if (this.spr_u203B_ == 6) {
         return this.spr_u252F__u2013_/* $VF was: spr┯– */();
      }

      float f = sprqbga.spr_u251A__u2046__uFEFF__u2014_/* $VF was: spr┚⁆﻿— */(6, 4, sprqbga.spr_u250E__u2046__uFEFF__u2014_/* $VF was: spr┎⁆﻿— */());
      return (float)((double)this.spr_u2594__u233B__uFEFF__u2014_/* $VF was: spr▔⌻﻿— */(sprqbga.spr_u250E__u2046__uFEFF__u2014_/* $VF was: spr┎⁆﻿— */()) / this.spr_u252C__u233B_/* $VF was: spr┬⌻ */()) / f;
   }

   

   public static java.awt.Font spr_u258D__u233B__uFEFF__u2014_(java.lang.String arg0, float arg1, com.spire.presentation.packages.sprtjja arg2) {
      java.awt.Font recoveredValue0 = ((com.spire.presentation.packages.sprtjja)(arg2)).spr_u250B__u232D__uFEFF__u2014_((java.lang.String)(arg0));
      java.awt.Font recoveredValue1 = recoveredValue0;
      if (recoveredValue0 != null) {
         int[] recoveredValue2 = new int[1];
         recoveredValue2[0] = 3;
         int[] recoveredValue3 = recoveredValue2;
         char[] recoveredValue4 = new char[1];
         recoveredValue4[0] = (char)(1);
         char[] recoveredValue5 = recoveredValue4;
         boolean[] recoveredValue6 = new boolean[1];
         recoveredValue6[0] = ((0 & 1) != 0);
         boolean[] recoveredValue7 = recoveredValue6;
         java.util.HashMap[] recoveredValue8 = new java.util.HashMap[1];
         ((java.lang.Object[])(recoveredValue8))[0] = null;
         java.util.HashMap[] recoveredValue9 = recoveredValue8;
         float[] recoveredValue10 = new float[1];
         recoveredValue10[0] = arg1;
         float[] recoveredValue11 = recoveredValue10;
         java.awt.Font[] recoveredValue12 = new java.awt.Font[1];
         ((java.lang.Object[])(recoveredValue12))[0] = null;
         java.awt.Font[] recoveredValue13 = recoveredValue12;
         java.lang.String[] recoveredValue14 = new java.lang.String[1];
         ((java.lang.Object[])(recoveredValue14))[0] = arg0;
         java.lang.String[] recoveredValue15 = recoveredValue14;
         com.spire.presentation.packages.sprklja.spr_u2026__u233B__uFEFF__u2014_((java.lang.String)(arg0), (java.awt.Font)(recoveredValue1), (float)(arg1), (int)(0), (int)(3), (char)((char)(1)), (boolean)(((0 & 1) != 0)), (int[])(recoveredValue3), (char[])(recoveredValue5), (boolean[])(recoveredValue7), (java.util.Map[])(recoveredValue9), (float[])(recoveredValue11), (java.awt.Font[])(recoveredValue13), (java.lang.String[])(recoveredValue15));
         java.awt.Font recoveredValue16 = recoveredValue13[0];
         return (java.awt.Font)(recoveredValue16);
      } else {
         java.lang.String recoveredValue17 = com.spire.presentation.packages.sprlsja.spr_u2013__u233C__uFEFF__u2014_((int)(1));
         java.lang.String recoveredValue18 = recoveredValue17;
         com.spire.presentation.packages.sprjija recoveredValue20 = new com.spire.presentation.packages.sprjija();
         java.awt.Font recoveredValue21 = ((com.spire.presentation.packages.sprjija)(recoveredValue20)).spr_u250B__u232D__uFEFF__u2014_((java.lang.String)(recoveredValue18));
         java.awt.Font recoveredValue22 = recoveredValue21;
         java.lang.String recoveredValue23 = recoveredValue18;
         int[] recoveredValue24 = new int[1];
         recoveredValue24[0] = 3;
         int[] recoveredValue25 = recoveredValue24;
         char[] recoveredValue26 = new char[1];
         recoveredValue26[0] = (char)(1);
         char[] recoveredValue27 = recoveredValue26;
         boolean[] recoveredValue28 = new boolean[1];
         recoveredValue28[0] = ((0 & 1) != 0);
         boolean[] recoveredValue29 = recoveredValue28;
         java.util.HashMap[] recoveredValue30 = new java.util.HashMap[1];
         ((java.lang.Object[])(recoveredValue30))[0] = null;
         java.util.HashMap[] recoveredValue31 = recoveredValue30;
         float[] recoveredValue32 = new float[1];
         recoveredValue32[0] = arg1;
         float[] recoveredValue33 = recoveredValue32;
         java.awt.Font[] recoveredValue34 = new java.awt.Font[1];
         ((java.lang.Object[])(recoveredValue34))[0] = null;
         java.awt.Font[] recoveredValue35 = recoveredValue34;
         java.lang.String[] recoveredValue36 = new java.lang.String[1];
         ((java.lang.Object[])(recoveredValue36))[0] = recoveredValue23;
         java.lang.String[] recoveredValue37 = recoveredValue36;
         com.spire.presentation.packages.sprklja.spr_u2026__u233B__uFEFF__u2014_((java.lang.String)(recoveredValue23), (java.awt.Font)(recoveredValue22), (float)(arg1), (int)(0), (int)(3), (char)((char)(1)), (boolean)(((0 & 1) != 0)), (int[])(recoveredValue25), (char[])(recoveredValue27), (boolean[])(recoveredValue29), (java.util.Map[])(recoveredValue31), (float[])(recoveredValue33), (java.awt.Font[])(recoveredValue35), (java.lang.String[])(recoveredValue37));
         java.awt.Font recoveredValue38 = recoveredValue35[0];
         return (java.awt.Font)(recoveredValue38);
      }
   }

   

   

   public float spr_u2583__u25A5_/* $VF was: spr▃▥ */() {
      if (this.spr_u203B_ == 3) {
         return this.spr_u252F__u2013_/* $VF was: spr┯– */();
      }

      float f = sprqbga.spr_u251A__u2046__uFEFF__u2014_/* $VF was: spr┚⁆﻿— */(3, 4, sprqbga.spr_u250E__u2046__uFEFF__u2014_/* $VF was: spr┎⁆﻿— */());
      return (float)((double)this.spr_u2594__u233B__uFEFF__u2014_/* $VF was: spr▔⌻﻿— */(sprqbga.spr_u250E__u2046__uFEFF__u2014_/* $VF was: spr┎⁆﻿— */()) / this.spr_u252C__u233B_/* $VF was: spr┬⌻ */()) / f;
   }

   static {
      float[] afloat = new float[7];
      boolean flag = true;
      afloat[0] = 1.0F;
      afloat[1] = 1.0F;
      afloat[2] = 1.0F;
      afloat[3] = sprqbga.spr_u322E__u20DE__u2046__uFEFF__u2014_/* $VF was: spr㈮⃞⁆﻿— */();
      afloat[4] = sprqbga.spr_u322E__u20DE__u2046__uFEFF__u2014_/* $VF was: spr㈮⃞⁆﻿— */();
      afloat[5] = sprqbga.spr_u322E__u20DE__u2046__uFEFF__u2014_/* $VF was: spr㈮⃞⁆﻿— */();
      afloat[6] = sprqbga.spr_u322E__u20DE__u2046__uFEFF__u2014_/* $VF was: spr㈮⃞⁆﻿— */();
      spr_u2019_ = afloat;
   }

   public char spr_u232E__u233B__uFEFF__u2014_/* $VF was: spr⌮⌻﻿— */() {
      return this.spr_u00AC_;
   }

   @Override
   public void dispose() {
      this.spr_u2020_ = null;
      this.spr_u2021_ = true;
   }

   public Object spr_u201C__u2503_/* $VF was: spr“┃ */() {
      try {
         return this.clone();
      } catch (CloneNotSupportedException clonenotsupportedexception) {
         throw new IllegalStateException(clonenotsupportedexception);
      }
   }

   

   @Override
   public boolean equals(Object object) {
      sprklja sprklja = object instanceof sprklja ? (sprklja)object : null;
      return sprklja != null && this.spr_u21A0__u00AC_/* $VF was: spr↠¬ */().equals(sprklja.spr_u21A0__u00AC_/* $VF was: spr↠¬ */());
   }

   

   public String spr_u254B__u233B__uFEFF__u2014_/* $VF was: spr╋⌻﻿— */() {
      return this.spr_u2042_;
   }

   

   

   public float spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() {
      return this.spr_u2594__u233B__uFEFF__u2014_/* $VF was: spr▔⌻﻿— */(sprqbga.spr_u250E__u2046__uFEFF__u2014_/* $VF was: spr┎⁆﻿— */());
   }

   public int spr_u2156__u00AE_/* $VF was: spr⅖® */() {
      byte b0 = 0;
      if (this.spr_u322B__u20E1__u2511_/* $VF was: spr㈫⃡┑ */()) {
         b0 |= 1;
      }

      if (this.spr_u322D__u20DF__u2511_/* $VF was: spr㈭⃟┑ */()) {
         b0 |= 2;
      }

      if (this.spr_u215F__u2527_/* $VF was: spr⅟┧ */()) {
         b0 |= 4;
      }

      if (this.spr_u2339__u233C__uFEFF__u2014_/* $VF was: spr⌹⌼﻿— */()) {
         b0 |= 8;
      }

      return b0;
   }

   public boolean spr_u3180__u233B__uFEFF__u2014_/* $VF was: sprㆀ⌻﻿— */() {
      return this.spr_u2023_;
   }

   public static Map spr_u2109__u233B__uFEFF__u2014_/* $VF was: spr℉⌻﻿— */(Map map, int i, boolean j) {
      Map map1;
      if (j) {
         map1 = new Hashtable(map.size());

         for (Object object : map.keySet()) {
            Object object1;
            if ((object1 = map.get(object)) != null) {
               map1.put(object, object1);
            }
         }
      } else {
         map1 = map;
      }

      int k;
      if ((i & 1) == 1) {
         k = i;
         map1.put(TextAttribute.WEIGHT, TextAttribute.WEIGHT_BOLD);
      } else {
         map1.put(TextAttribute.WEIGHT, TextAttribute.WEIGHT_REGULAR);
         k = i;
      }

      if ((k & 2) == 2) {
         k = i;
         map1.put(TextAttribute.POSTURE, TextAttribute.POSTURE_OBLIQUE);
      } else {
         map1.put(TextAttribute.POSTURE, TextAttribute.POSTURE_REGULAR);
         k = i;
      }

      if ((k & 4) == 4) {
         k = i;
         map1.put(TextAttribute.UNDERLINE, TextAttribute.UNDERLINE_ON);
      } else {
         map1.remove(TextAttribute.UNDERLINE);
         k = i;
      }

      if ((k & 8) == 8) {
         map1.put(TextAttribute.STRIKETHROUGH, TextAttribute.STRIKETHROUGH_ON);
         return map1;
      } else {
         map1.remove(TextAttribute.STRIKETHROUGH);
         return map1;
      }
   }

   @Override
   public Object spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */() {
      return this.spr_u201C__u2503_/* $VF was: spr“┃ */();
   }

   

   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return this.spr_u00A9_;
   }

   public float spr_u2243__u233C__uFEFF__u2014_(com.spire.presentation.packages.sprfrja arg0) {
      if (!(arg0 != null)) {
         com.spire.presentation.packages.sprkyja recoveredValue3 = new com.spire.presentation.packages.sprkyja((java.lang.String)((com.spire.presentation.packages.sprrhq.spr_u2156__u201C_((java.lang.String)(("(\u0015.\u0017'\u000e,\u0014"))))));
         throw recoveredValue3;
      }
      float recoveredValue4 = ((com.spire.presentation.packages.sprfrja)(arg0)).spr_u233A__u00B6_();
      float recoveredValue5 = recoveredValue4;
      int recoveredValue6 = ((com.spire.presentation.packages.sprfrja)(arg0)).spr_u222B__u00A7_();
      int recoveredValue7 = recoveredValue6;
      if (recoveredValue6 == 2) {
         float recoveredValue8 = ((com.spire.presentation.packages.sprklja)(this)).spr_u2594__u233B__uFEFF__u2014_((float)(recoveredValue5));
         return (float)(recoveredValue8);
      } else {
         if (recoveredValue7 == 1) {
            float recoveredValue9 = ((com.spire.presentation.packages.sprklja)(this)).spr_u2594__u233B__uFEFF__u2014_((float)(recoveredValue5));
            return (float)(recoveredValue9);
         } else {
            int recoveredValue10 = ((com.spire.presentation.packages.sprklja)(this)).spr_u203B_;
            if (recoveredValue10 == 2) {
               float recoveredValue11 = ((com.spire.presentation.packages.sprklja)(this)).spr_u2594__u233B__uFEFF__u2014_((float)(recoveredValue5));
               return (float)(recoveredValue11);
            } else {
               int recoveredValue12 = ((com.spire.presentation.packages.sprklja)(this)).spr_u203B_;
               if (recoveredValue12 == 0) {
                  float recoveredValue13 = ((com.spire.presentation.packages.sprklja)(this)).spr_u2594__u233B__uFEFF__u2014_((float)(recoveredValue5));
                  return (float)(recoveredValue13);
               } else {
                  int recoveredValue14 = ((com.spire.presentation.packages.sprfrja)(arg0)).spr_u222B__u00A7_();
                  float recoveredValue15 = ((com.spire.presentation.packages.sprfrja)(arg0)).spr_u233A__u00B6_();
                  float recoveredValue16 = com.spire.presentation.packages.sprqbga.spr_u251A__u2046__uFEFF__u2014_((int)(2), (int)(recoveredValue14), (float)(recoveredValue15));
                  float recoveredValue17 = recoveredValue16;
                  float recoveredValue18 = ((com.spire.presentation.packages.sprklja)(this)).spr_u2594__u233B__uFEFF__u2014_((float)(recoveredValue17));
                  return (float)(recoveredValue18);
               }
            }
         }
      }
   }

   public void spr_u2512__u233B__uFEFF__u2014_/* $VF was: spr┒⌻﻿— */(String s) {
      this.spr_u2042_ = s;
   }

   public static sprklja spr_u2021__u233C__uFEFF__u2014_/* $VF was: spr‡⌼﻿— */(sprfrja sprfrja, sprklja sprklja, int i) {
      sprklja sprkljax = (sprklja)sprklja.spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */();
      float f = sprkljax.spr_u232D_;
      int j = sprklja.spr_u252B__u00A7__uFEFF__u2014_/* $VF was: spr┫§﻿— */();
      int k = i;
      double d0 = f;
      float f1 = (float)sprqbga.spr_u25CF__u2046__uFEFF__u2014_/* $VF was: spr●⁆﻿— */(j, k, sprfrja.spr_u233A__u00B6_/* $VF was: spr⌺¶ */(), f);
      sprkljax.spr_u2018_.put(TextAttribute.SIZE, new Float(f1));
      sprkljax.spr_u2020_ = sprkljax.spr_u2122_.spr_u215F__u233B__uFEFF__u2014_/* $VF was: spr⅟⌻﻿— */().deriveFont(sprkljax.spr_u2018_);
      sprkljax.spr_u232D_ = f1;
      sprkljax.spr_u203B_ = sprfrja.spr_u222B__u00A7_/* $VF was: spr∫§ */();
      return sprkljax;
   }

   public static sprklja spr_u244A__u233B__uFEFF__u2014_/* $VF was: spr⑊⌻﻿— */(sprfrja sprfrja, sprklja sprklja) {
      return spr_u2021__u233C__uFEFF__u2014_/* $VF was: spr‡⌼﻿— */(sprfrja, sprklja, sprfrja.spr_u222B__u00A7_/* $VF was: spr∫§ */());
   }

   public boolean spr_u322D__u20DF__u2511_/* $VF was: spr㈭⃟┑ */() {
      return this.spr_u21A0__u00AC_/* $VF was: spr↠¬ */().isItalic();
   }

   public boolean spr_u322B__u20E1__u2511_/* $VF was: spr㈫⃡┑ */() {
      return this.spr_u21A0__u00AC_/* $VF was: spr↠¬ */().isBold();
   }

   public int spr_u252B__u00A7__uFEFF__u2014_/* $VF was: spr┫§﻿— */() {
      return this.spr_u203B_;
   }

   private float spr_u252C__u233B_() {
      return (float)((double)this.spr_u25A2__u00A9_().spr_u2243__u233B__uFEFF__u2014_(this.spr_u2156__u00AE_()) / (double)this.spr_u25A2__u00A9_().spr_u25CD__u233B__uFEFF__u2014_(this.spr_u2156__u00AE_()));
   }

   private void spr_u2587__u233B__uFEFF__u2014_(String arg0, Font arg1, float arg2, int arg3, int arg4, char arg5, boolean arg6, boolean arg7) {
        sprklja sprklja2;
        if (Float.isNaN(arg2) || Float.isInfinite(arg2) || arg2 <= 0.0f) {
            throw new sprquha(new StringBuilder().insert(0, sprdcka.spr_u2156__u201C_((String)"\u0019G;G$C=C;\u0006nC$u \\,\u0001i")).append(arg2).append(sprrhq.spr_u2156__u201C_((String)"G&\u0014o\u000e!\u0011.\u000b&\u0003")).toString());
        }
        if (arg4 == 1) {
            throw new sprquha(sprdcka.spr_u2156__u201C_((String)"\u0019G;G$C=C;\u0006nS'O=\u0001iE(H'I=\u0006+Cia;G9N E:\b\rO:V%G0"));
        }
        if (!sprlsja.spr_u2503__u233C__uFEFF__u2014_((String)arg0, (Font)arg1, (int)arg3)) {
            throw new sprquha(new StringBuilder().insert(0, sprrhq.spr_u2156__u201C_((String)"\t\b!\u0013o@")).append(arg0).append(sprdcka.spr_u2156__u201C_((String)"\u0001iB&C:\u0006'I=\u0006:S9V&T=\u0006:R0J,\u0006n")).append(sprjeq.spr_u253B__u252F_(sprrtja.class, arg3)).append(sprrhq.spr_u2156__u201C_((String)"@")).toString());
        }
        this.spr_u203B_ = arg4;
        this.spr_u00AC_ = arg5;
        this.spr_u2023_ = arg6;
        this.spr_u2018_.put(TextAttribute.FAMILY, arg0);
        this.spr_u2018_.put(TextAttribute.POSTURE, TextAttribute.POSTURE_REGULAR);
        this.spr_u2018_.put(TextAttribute.WEIGHT, TextAttribute.WEIGHT_REGULAR);
        this.spr_u232D_ = arg2;
        double d = this.spr_u232D_;
        if (this.spr_u203B_ == 2) {
            sprklja2 = this;
        } else {
            sprklja sprklja3 = this;
            sprklja2 = sprklja3;
            d = sprqbga.spr_u251A__u2046__uFEFF__u2014_((int)sprklja3.spr_u203B_, (int)2, (float)this.spr_u232D_);
        }
        sprklja2.spr_u2018_.put(TextAttribute.SIZE, new Float(d));
        sprklja.spr_u2109__u233B__uFEFF__u2014_(this.spr_u2018_, arg3, false);
        this.spr_u2020_ = arg1.deriveFont(this.spr_u2018_);
        if (!this.spr_u2020_.getFamily().equals(this.spr_u2122_.spr_u232D__uFEFF__u2014_())) {
            this.spr_u2018_.remove(TextAttribute.FAMILY);
            this.spr_u2020_ = arg1.deriveFont((float)d).deriveFont(this.spr_u2018_);
        }
        this.spr_u00A9_ = this.spr_u2020_.getName();
    }

   private static boolean spr_u215D__u233A__uFEFF__u2014_(java.lang.String arg0) {
      if (arg0 == null) {
         return ((0 & 1) != 0);
      } else {
         int recoveredValue0 = ((java.lang.String)(arg0)).length();
         if (recoveredValue0 <= 0) {
            return ((0 & 1) != 0);
         } else {
            char recoveredValue1 = ((java.lang.String)(arg0)).charAt((int)(0));
            if (recoveredValue1 != 64) {
               return ((0 & 1) != 0);
            } else {
               return ((1 & 1) != 0);
            }
         }
      }
   }

   private static void spr_u2026__u233B__uFEFF__u2014_(java.lang.String arg0, java.awt.Font arg1, float arg2, int arg3, int arg4, char arg5, boolean arg6, int[] arg7, char[] arg8, boolean[] arg9, java.util.Map<java.awt.font.TextAttribute, java.lang.Object>[] arg10, float[] arg11, java.awt.Font[] arg12, java.lang.String[] arg13) {
      boolean recoveredValue0 = java.lang.Float.isNaN((float)(arg2));
      if ((recoveredValue0 ? 1 : 0) != 0) {
         com.spire.presentation.packages.sprquha recoveredValue4 = new com.spire.presentation.packages.sprquha((java.lang.String)((com.spire.presentation.packages.sprdcka.spr_u2156__u201C_((java.lang.String)(("\u0019G;G$C=C;\u0006nC$u \\,\u0001iO:\u0006 H?G%O-"))))));
         throw recoveredValue4;
      } else {
         boolean recoveredValue5 = java.lang.Float.isInfinite((float)(arg2));
         if ((recoveredValue5 ? 1 : 0) != 0) {
            com.spire.presentation.packages.sprquha recoveredValue9 = new com.spire.presentation.packages.sprquha((java.lang.String)((com.spire.presentation.packages.sprdcka.spr_u2156__u201C_((java.lang.String)(("\u0019G;G$C=C;\u0006nC$u \\,\u0001iO:\u0006 H?G%O-"))))));
            throw recoveredValue9;
         } else {
            int recoveredValue10 = (arg2 < 0.0F ? -1 : arg2 == 0.0F ? 0 : 1);
            if (!(recoveredValue10 > 0)) {
               com.spire.presentation.packages.sprquha recoveredValue14 = new com.spire.presentation.packages.sprquha((java.lang.String)((com.spire.presentation.packages.sprdcka.spr_u2156__u201C_((java.lang.String)(("\u0019G;G$C=C;\u0006nC$u \\,\u0001iO:\u0006 H?G%O-"))))));
               throw recoveredValue14;
            }
            if (!(arg4 != 1)) {
               com.spire.presentation.packages.sprquha recoveredValue18 = new com.spire.presentation.packages.sprquha((java.lang.String)((com.spire.presentation.packages.sprrhq.spr_u2156__u201C_((java.lang.String)(("7.\u0015.\n*\u0013*\u0015o@:\t&\u0013hG,\u0006!\t \u0013o\u0005*G\b\u0015.\u0017'\u000e,\u0014a#&\u0014?\u000b.\u001e"))))));
               throw recoveredValue18;
            }
            boolean recoveredValue19 = com.spire.presentation.packages.sprlsja.spr_u2503__u233C__uFEFF__u2014_((java.lang.String)(arg0), (java.awt.Font)(arg1), (int)(arg3));
            if (!((recoveredValue19 ? 1 : 0) != 0)) {
               com.spire.presentation.packages.sprquha recoveredValue38 = new com.spire.presentation.packages.sprquha((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprdcka.spr_u2156__u201C_((java.lang.String)(("`&H=\u0006n"))))))))).append((java.lang.String)(arg0))))).append((java.lang.String)((com.spire.presentation.packages.sprrhq.spr_u2156__u201C_((java.lang.String)(("hG+\b*\u0014o\t \u0013o\u0014:\u0017?\b=\u0013o\u0014;\u001e#\u0002o@"))))))))).append((java.lang.String)((com.spire.presentation.packages.sprjeq.spr_u253B__u252F_((java.lang.Class)((com.spire.presentation.packages.sprrtja.class)), (long)(((long)(arg3)))))))))).append((java.lang.String)((com.spire.presentation.packages.sprdcka.spr_u2156__u201C_((java.lang.String)(("n"))))))))).toString())));
               throw recoveredValue38;
            }
            arg7[0] = arg4;
            arg8[0] = arg5;
            arg9[0] = arg6;
            java.util.HashMap recoveredValue40 = new java.util.HashMap();
            ((java.lang.Object[])(arg10))[0] = recoveredValue40;
            java.util.Map recoveredValue41 = arg10[0];
            java.awt.font.TextAttribute recoveredValue42 = java.awt.font.TextAttribute.FAMILY;
            java.lang.Object recoveredValue43 = ((java.util.Map)(recoveredValue41)).put((java.lang.Object)(recoveredValue42), (java.lang.Object)(arg0));
            java.util.Map recoveredValue44 = arg10[0];
            java.awt.font.TextAttribute recoveredValue45 = java.awt.font.TextAttribute.POSTURE;
            java.lang.Float recoveredValue46 = java.awt.font.TextAttribute.POSTURE_REGULAR;
            java.lang.Object recoveredValue47 = ((java.util.Map)(recoveredValue44)).put((java.lang.Object)(recoveredValue45), (java.lang.Object)(recoveredValue46));
            java.util.Map recoveredValue48 = arg10[0];
            java.awt.font.TextAttribute recoveredValue49 = java.awt.font.TextAttribute.WEIGHT;
            java.lang.Float recoveredValue50 = java.awt.font.TextAttribute.WEIGHT_REGULAR;
            java.lang.Object recoveredValue51 = ((java.util.Map)(recoveredValue48)).put((java.lang.Object)(recoveredValue49), (java.lang.Object)(recoveredValue50));
            arg11[0] = arg2;
            float recoveredValue52 = arg11[0];
            double recoveredValue53 = (double)(recoveredValue52);
            double recoveredValue54 = recoveredValue53;
            int recoveredValue55 = arg7[0];
            if (recoveredValue55 != 2) {
               int recoveredValue56 = arg7[0];
               float recoveredValue57 = arg11[0];
               float recoveredValue58 = com.spire.presentation.packages.sprqbga.spr_u251A__u2046__uFEFF__u2014_((int)(recoveredValue56), (int)(2), (float)(recoveredValue57));
               double recoveredValue59 = (double)(recoveredValue58);
               double recoveredValue60 = recoveredValue59;
               java.util.Map recoveredValue61 = arg10[0];
               java.awt.font.TextAttribute recoveredValue62 = java.awt.font.TextAttribute.SIZE;
               java.lang.Float recoveredValue64 = new java.lang.Float((double)(recoveredValue60));
               java.lang.Object recoveredValue65 = ((java.util.Map)(recoveredValue61)).put((java.lang.Object)(recoveredValue62), (java.lang.Object)(recoveredValue64));
               java.util.Map recoveredValue66 = arg10[0];
               java.util.Map recoveredValue67 = com.spire.presentation.packages.sprklja.spr_u2109__u233B__uFEFF__u2014_((java.util.Map)(recoveredValue66), (int)(arg3), (boolean)(((0 & 1) != 0)));
               java.util.Map recoveredValue68 = arg10[0];
               java.awt.Font recoveredValue69 = ((java.awt.Font)(arg1)).deriveFont((java.util.Map)(recoveredValue68));
               ((java.lang.Object[])(arg12))[0] = recoveredValue69;
               java.awt.Font recoveredValue70 = arg12[0];
               java.lang.String recoveredValue71 = ((java.awt.Font)(recoveredValue70)).getFamily();
               boolean recoveredValue72 = ((java.lang.String)(recoveredValue71)).matches((java.lang.String)(arg0));
               if ((recoveredValue72 ? 1 : 0) != 0) {
                  java.awt.Font recoveredValue73 = arg12[0];
                  java.lang.String recoveredValue74 = ((java.awt.Font)(recoveredValue73)).getName();
                  ((java.lang.Object[])(arg13))[0] = recoveredValue74;
                  return;
               } else {
                  java.util.Map recoveredValue75 = arg10[0];
                  java.awt.font.TextAttribute recoveredValue76 = java.awt.font.TextAttribute.FAMILY;
                  java.lang.Object recoveredValue77 = ((java.util.Map)(recoveredValue75)).remove((java.lang.Object)(recoveredValue76));
                  float recoveredValue78 = (float)(recoveredValue60);
                  java.awt.Font recoveredValue79 = ((java.awt.Font)(arg1)).deriveFont((float)(recoveredValue78));
                  java.awt.Font recoveredValue80 = recoveredValue79;
                  java.util.Map recoveredValue81 = arg10[0];
                  java.awt.Font recoveredValue82 = ((java.awt.Font)(recoveredValue80)).deriveFont((java.util.Map)(recoveredValue81));
                  ((java.lang.Object[])(arg12))[0] = recoveredValue82;
                  java.awt.Font recoveredValue83 = arg12[0];
                  java.lang.String recoveredValue84 = ((java.awt.Font)(recoveredValue83)).getName();
                  ((java.lang.Object[])(arg13))[0] = recoveredValue84;
                  return;
               }
            } else {
               java.util.Map recoveredValue85 = arg10[0];
               java.awt.font.TextAttribute recoveredValue86 = java.awt.font.TextAttribute.SIZE;
               java.lang.Float recoveredValue88 = new java.lang.Float((double)(recoveredValue54));
               java.lang.Object recoveredValue89 = ((java.util.Map)(recoveredValue85)).put((java.lang.Object)(recoveredValue86), (java.lang.Object)(recoveredValue88));
               java.util.Map recoveredValue90 = arg10[0];
               java.util.Map recoveredValue91 = com.spire.presentation.packages.sprklja.spr_u2109__u233B__uFEFF__u2014_((java.util.Map)(recoveredValue90), (int)(arg3), (boolean)(((0 & 1) != 0)));
               java.util.Map recoveredValue92 = arg10[0];
               java.awt.Font recoveredValue93 = ((java.awt.Font)(arg1)).deriveFont((java.util.Map)(recoveredValue92));
               ((java.lang.Object[])(arg12))[0] = recoveredValue93;
               java.awt.Font recoveredValue94 = arg12[0];
               java.lang.String recoveredValue95 = ((java.awt.Font)(recoveredValue94)).getFamily();
               boolean recoveredValue96 = ((java.lang.String)(recoveredValue95)).matches((java.lang.String)(arg0));
               if ((recoveredValue96 ? 1 : 0) != 0) {
                  java.awt.Font recoveredValue97 = arg12[0];
                  java.lang.String recoveredValue98 = ((java.awt.Font)(recoveredValue97)).getName();
                  ((java.lang.Object[])(arg13))[0] = recoveredValue98;
                  return;
               } else {
                  java.util.Map recoveredValue99 = arg10[0];
                  java.awt.font.TextAttribute recoveredValue100 = java.awt.font.TextAttribute.FAMILY;
                  java.lang.Object recoveredValue101 = ((java.util.Map)(recoveredValue99)).remove((java.lang.Object)(recoveredValue100));
                  float recoveredValue102 = (float)(recoveredValue54);
                  java.awt.Font recoveredValue103 = ((java.awt.Font)(arg1)).deriveFont((float)(recoveredValue102));
                  java.awt.Font recoveredValue104 = recoveredValue103;
                  java.util.Map recoveredValue105 = arg10[0];
                  java.awt.Font recoveredValue106 = ((java.awt.Font)(recoveredValue104)).deriveFont((java.util.Map)(recoveredValue105));
                  ((java.lang.Object[])(arg12))[0] = recoveredValue106;
                  java.awt.Font recoveredValue107 = arg12[0];
                  java.lang.String recoveredValue108 = ((java.awt.Font)(recoveredValue107)).getName();
                  ((java.lang.Object[])(arg13))[0] = recoveredValue108;
                  return;
               }
            }
         }
      }
   }


   public sprklja(java.lang.String arg0, float arg1) {
      this((java.lang.String)(arg0), (float)(arg1), (int)(0), (int)(3), (char)((char)(1)), (boolean)(((0 & 1) != 0)));
      return;
   }

   public sprklja(com.spire.presentation.packages.sprlsja arg0, float arg1, int arg2, int arg3, char arg4, boolean arg5) {
      java.lang.String recoveredValue0 = "";
      super();
      this.spr_u203B_ = 3;
      this.spr_u00A9_ = null;
      this.spr_u232D_ = 0.0F;
      this.spr_u00AC_ = (char)(1);
      this.spr_u2023_ = ((0 & 1) != 0);
      java.util.HashMap recoveredValue2 = new java.util.HashMap();
      this.spr_u2018_ = (java.util.Map<java.awt.font.TextAttribute, java.lang.Object>)(recoveredValue2);
      this.spr_u2021_ = ((0 & 1) != 0);
      this.spr_u2042_ = recoveredValue0;
      if (!(arg0 != null)) {
         com.spire.presentation.packages.sprkyja recoveredValue5 = new com.spire.presentation.packages.sprkyja((java.lang.String)(("family")));
         throw recoveredValue5;
      }
      this.spr_u2122_ = arg0;
      com.spire.presentation.packages.sprlsja recoveredValue6 = ((com.spire.presentation.packages.sprklja)(this)).spr_u2122_;
      java.lang.String recoveredValue7 = ((com.spire.presentation.packages.sprlsja)(recoveredValue6)).spr_u232D__uFEFF__u2014_();
      com.spire.presentation.packages.sprlsja recoveredValue8 = ((com.spire.presentation.packages.sprklja)(this)).spr_u2122_;
      java.awt.Font recoveredValue9 = ((com.spire.presentation.packages.sprlsja)(recoveredValue8)).spr_u215F__u233B__uFEFF__u2014_();
      this.spr_u2587__u233B__uFEFF__u2014_((java.lang.String)(recoveredValue7), (java.awt.Font)(recoveredValue9), (float)(arg1), (int)(arg2), (int)(arg3), (char)(arg4), (boolean)(arg5), (boolean)(((0 & 1) != 0)));
      return;
   }

   private sprklja(com.spire.presentation.packages.sprlsja arg0, float arg1, com.spire.presentation.packages.sprtnca<java.lang.Integer> arg2) {
      java.lang.Object recoveredValue0 = ((com.spire.presentation.packages.sprtnca)(arg2)).spr_u2031_;
      java.lang.Integer recoveredValue1 = (java.lang.Integer)((java.lang.Object)(recoveredValue0));
      int recoveredValue2 = ((java.lang.Integer)(recoveredValue1)).intValue();
      this((com.spire.presentation.packages.sprlsja)(arg0), (float)(arg1), (int)(recoveredValue2), (int)(3), (char)((char)(1)), (boolean)(((0 & 1) != 0)));
      return;
   }

   public sprklja(com.spire.presentation.packages.sprlsja arg0, float arg1, int arg2, int arg3, char arg4) {
      this((com.spire.presentation.packages.sprlsja)(arg0), (float)(arg1), (int)(arg2), (int)(arg3), (char)(arg4), (boolean)(((0 & 1) != 0)));
      return;
   }

   public sprklja(java.lang.String arg0, float arg1, com.spire.presentation.packages.sprtnca<java.lang.Integer> arg2) {
      java.lang.Object recoveredValue0 = ((com.spire.presentation.packages.sprtnca)(arg2)).spr_u2031_;
      java.lang.Integer recoveredValue1 = (java.lang.Integer)((java.lang.Object)(recoveredValue0));
      int recoveredValue2 = ((java.lang.Integer)(recoveredValue1)).intValue();
      this((java.lang.String)(arg0), (float)(arg1), (int)(recoveredValue2), (int)(3), (char)((char)(1)), (boolean)(((0 & 1) != 0)));
      return;
   }

   private sprklja(java.awt.Font arg0) {
      java.lang.String recoveredValue0 = "";
      super();
      this.spr_u203B_ = 3;
      this.spr_u00A9_ = null;
      this.spr_u232D_ = 0.0F;
      this.spr_u00AC_ = (char)(1);
      this.spr_u2023_ = ((0 & 1) != 0);
      java.util.HashMap recoveredValue2 = new java.util.HashMap();
      this.spr_u2018_ = (java.util.Map<java.awt.font.TextAttribute, java.lang.Object>)(recoveredValue2);
      this.spr_u2021_ = ((0 & 1) != 0);
      this.spr_u2042_ = recoveredValue0;
      this.spr_u2020_ = arg0;
      java.lang.String recoveredValue3 = ((java.awt.Font)(arg0)).getFamily();
      com.spire.presentation.packages.sprlsja recoveredValue4 = com.spire.presentation.packages.sprklja.spr_u2529__u233B__uFEFF__u2014_((java.lang.String)(recoveredValue3));
      this.spr_u2122_ = recoveredValue4;
      int recoveredValue5 = ((java.awt.Font)(arg0)).getSize();
      float recoveredValue6 = (float)(recoveredValue5);
      float recoveredValue7 = com.spire.presentation.packages.sprqbga.spr_u251A__u2046__uFEFF__u2014_((int)(2), (int)(3), (float)(recoveredValue6));
      this.spr_u232D_ = recoveredValue7;
      java.awt.Font recoveredValue8 = ((com.spire.presentation.packages.sprklja)(this)).spr_u2020_;
      java.lang.String recoveredValue9 = ((java.awt.Font)(recoveredValue8)).getName();
      this.spr_u00A9_ = recoveredValue9;
      return;
   }

   public sprklja(java.lang.String arg0, float arg1, int arg2, int arg3, char arg4, boolean arg5) {
      com.spire.presentation.packages.sprlsja recoveredValue0 = com.spire.presentation.packages.sprklja.spr_u2529__u233B__uFEFF__u2014_((java.lang.String)(arg0));
      this((com.spire.presentation.packages.sprlsja)(recoveredValue0), (float)(arg1), (int)(arg2), (int)(arg3), (char)(arg4), (boolean)(arg5));
      return;
   }

   public sprklja(com.spire.presentation.packages.sprlsja arg0, float arg1, int arg2, int arg3) {
      this((com.spire.presentation.packages.sprlsja)(arg0), (float)(arg1), (int)(arg2), (int)(arg3), (char)((char)(1)), (boolean)(((0 & 1) != 0)));
      return;
   }

   public sprklja(com.spire.presentation.packages.sprlsja arg0, float arg1) {
      this((com.spire.presentation.packages.sprlsja)(arg0), (float)(arg1), (int)(0), (int)(3), (char)((char)(1)), (boolean)(((0 & 1) != 0)));
      return;
   }

   private sprklja(com.spire.presentation.packages.sprlsja arg0, float arg1, int arg2) {
      this((com.spire.presentation.packages.sprlsja)(arg0), (float)(arg1), (int)(0), (int)(arg2), (char)((char)(1)), (boolean)(((0 & 1) != 0)));
      return;
   }

   public sprklja(java.lang.String arg0, float arg1, java.lang.String arg2) {
      com.spire.presentation.packages.sprtnca recoveredValue3 = new com.spire.presentation.packages.sprtnca((java.lang.Object)((java.lang.Integer.valueOf((int)((com.spire.presentation.packages.sprrtja.spr_u2502__u2019_((java.lang.String)(arg2))))))));
      this((java.lang.String)(arg0), (float)(arg1), (com.spire.presentation.packages.sprtnca)(recoveredValue3));
      this.spr_uFE34_ = arg2;
      return;
   }

   public sprklja(java.lang.String arg0, float arg1, int arg2, int arg3, char arg4) {
      this((java.lang.String)(arg0), (float)(arg1), (int)(arg2), (int)(arg3), (char)(arg4), (boolean)(((0 & 1) != 0)));
      return;
   }

   public sprklja(java.lang.String arg0, float arg1, int arg2, int arg3) {
      this((java.lang.String)(arg0), (float)(arg1), (int)(arg2), (int)(arg3), (char)((char)(1)), (boolean)(((0 & 1) != 0)));
      return;
   }

   public sprklja(com.spire.presentation.packages.sprklja arg0, int arg1) {
      java.lang.String recoveredValue0 = "";
      super();
      this.spr_u203B_ = 3;
      this.spr_u00A9_ = null;
      this.spr_u232D_ = 0.0F;
      this.spr_u00AC_ = (char)(1);
      this.spr_u2023_ = ((0 & 1) != 0);
      java.util.HashMap recoveredValue2 = new java.util.HashMap();
      this.spr_u2018_ = (java.util.Map<java.awt.font.TextAttribute, java.lang.Object>)(recoveredValue2);
      this.spr_u2021_ = ((0 & 1) != 0);
      this.spr_u2042_ = recoveredValue0;
      java.awt.Font recoveredValue3 = ((com.spire.presentation.packages.sprklja)(arg0)).spr_u21A0__u00AC_();
      java.awt.Font recoveredValue4 = ((com.spire.presentation.packages.sprklja)(arg0)).spr_u21A0__u00AC_();
      java.util.Map recoveredValue5 = ((java.awt.Font)(recoveredValue4)).getAttributes();
      java.util.Map recoveredValue6 = com.spire.presentation.packages.sprklja.spr_u2109__u233B__uFEFF__u2014_((java.util.Map)(recoveredValue5), (int)(arg1), (boolean)(((1 & 1) != 0)));
      java.awt.Font recoveredValue7 = ((java.awt.Font)(recoveredValue3)).deriveFont((java.util.Map)(recoveredValue6));
      this.spr_u2020_ = recoveredValue7;
      int recoveredValue8 = ((com.spire.presentation.packages.sprklja)(arg0)).spr_u203B_;
      this.spr_u203B_ = recoveredValue8;
      com.spire.presentation.packages.sprlsja recoveredValue9 = ((com.spire.presentation.packages.sprklja)(arg0)).spr_u2122_;
      this.spr_u2122_ = recoveredValue9;
      char recoveredValue10 = ((com.spire.presentation.packages.sprklja)(arg0)).spr_u00AC_;
      this.spr_u00AC_ = recoveredValue10;
      java.lang.String recoveredValue11 = ((com.spire.presentation.packages.sprklja)(arg0)).spr_u232D__uFEFF__u2014_();
      this.spr_u00A9_ = recoveredValue11;
      boolean recoveredValue12 = ((com.spire.presentation.packages.sprklja)(arg0)).spr_u3180__u233B__uFEFF__u2014_();
      this.spr_u2023_ = recoveredValue12;
      float recoveredValue13 = ((com.spire.presentation.packages.sprklja)(arg0)).spr_u232D_;
      this.spr_u232D_ = recoveredValue13;
      java.lang.String recoveredValue14 = ((com.spire.presentation.packages.sprklja)(arg0)).spr_u2042_;
      this.spr_u2042_ = recoveredValue14;
      return;
   }

   public sprklja(java.lang.String arg0, float arg1, int arg2) {
      boolean recoveredValue0 = com.spire.presentation.packages.sprklja.spr_u215D__u233A__uFEFF__u2014_((java.lang.String)(arg0));
      this((java.lang.String)(arg0), (float)(arg1), (int)(0), (int)(arg2), (char)((char)(1)), (boolean)(recoveredValue0));
      return;
   }
}
