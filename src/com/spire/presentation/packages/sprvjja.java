package com.spire.presentation.packages;

public final class sprvjja implements sprxt, sprkq, Cloneable {
   private float spr_u2022_;
   private int spr_u00AE_;
   private int spr_u00A9_;
   private int spr_u2019_;
   private int spr_u00B6_;
   private int spr_u201C_;
   private boolean spr_u2018_ = false;
   private int spr_u2020_;
   private boolean spr_u2026_ = false;
   private int spr_u203C_;
   private float[] spr_u201D_;
   private sprqkja[] spr_u2031_;

   public sprvjja() {
      this(0, 0);
   }

   public boolean spr_u25A6__u2514_/* $VF was: spr▦└ */() {
      return (this.spr_u25D0__u2514_/* $VF was: spr◐└ */() & 8192) != 0;
   }

   public void spr_u2550__u232D__uFEFF__u2014_/* $VF was: spr═⌭﻿— */(int i) {
      if (i >= 0 && i <= 2) {
         this.spr_u222C__u215C_/* $VF was: spr∬⅜ */();
         this.spr_u2019_ = i;
      } else {
         throw new sprutja("value");
      }
   }

   public void spr_u25CF__u232D__uFEFF__u2014_/* $VF was: spr●⌭﻿— */(int i) {
      this.spr_u222C__u215C_/* $VF was: spr∬⅜ */();
      this.spr_u203C_ = i;
   }

   public boolean spr_u21C6__u2514_/* $VF was: spr⇆└ */() {
      return (this.spr_u25D0__u2514_/* $VF was: spr◐└ */() & 4096) != 0;
   }

   public void spr_uFEFF__u2014__u232D__uFEFF__u2014_/* $VF was: spr﻿—⌭﻿— */(int i, int j) {
      this.spr_u201C_ = j;
      this.spr_u2020_ = i;
   }

   @Override
   public void dispose() {
      this.spr_u2026_ = true;
   }

   public int spr_u25A9__u232D__uFEFF__u2014_/* $VF was: spr▩⌭﻿— */() {
      this.spr_u222C__u215C_/* $VF was: spr∬⅜ */();
      return this.spr_u2019_;
   }

   public void spr_u2449__u232D__uFEFF__u2014_(float arg0, float[] arg1) {
      if (!(arg1 != null)) {
         com.spire.presentation.packages.sprdmia recoveredValue3 = new com.spire.presentation.packages.sprdmia((java.lang.String)((com.spire.presentation.packages.sprzhn.spr_u2156__u201C_((java.lang.String)(("$$\u001e0\u0017e\u001d#Rb\u0006$\u0010\u0016\u0006*\u00026Ue\u0011$\u001c+\u001d1R'\u0017e\u001c0\u001e)"))))));
         throw recoveredValue3;
      }
      int recoveredValue4 = (arg0 < 0.0F ? -1 : arg0 == 0.0F ? 0 : 1);
      if (!(recoveredValue4 >= 0)) {
         com.spire.presentation.packages.sprquha recoveredValue8 = new com.spire.presentation.packages.sprquha((java.lang.String)((com.spire.presentation.packages.sprraz.spr_u2156__u201C_((java.lang.String)(("9C\u0003W\n\u0002\u0000DO\u0005\tK\u001dQ\u001bv\u000e@ D\tQ\nVH\u0002\u0006QOK\u0001T\u000eN\u0006F"))))));
         throw recoveredValue8;
      }
      this.spr_u322D__u20DF__u232C__uFEFF__u2014_((float)(arg0), (float[])(arg1));
      return;
   }

   public void spr_u00B6__u232D__uFEFF__u2014_/* $VF was: spr¶⌭﻿— */(sprqkja[] asprqkja) {
      if (asprqkja == null) {
         throw new sprdmia(sprzhn.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0013\u0013)\u0007 R*\u0014eU7\u0013+\u0015 Ue\u0011$\u001c+\u001d1R'\u0017e\u001c0\u001e)"));
      }

      if (asprqkja.length > 32) {
         throw new sprskia(
            sprraz.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "9C\u0003W\n\u0002\u0000DO\u0005\u001dC\u0001E\n\f\u0003G\u0001E\u001bJH\u0002\u001cJ\u0000W\u0003FO@\n\u0002\u0003G\u001cQOV\u0007C\u0001\u0002\\\u0010"
            )
         );
      }

      if (asprqkja.length != 0) {
         this.spr_u2031_ = (sprqkja[])asprqkja.clone();
      }
   }

   public float[] spr_u224B__u232D__uFEFF__u2014_/* $VF was: spr≋⌭﻿— */(float[] afloat) {
      if (afloat == null) {
         throw new sprkyja(
            sprzhn.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "$$\u001e0\u0017e\u001d#Rb\u0014,\u00006\u0006\u0011\u0013'=#\u00146\u00171Ue\u0011$\u001c+\u001d1R'\u0017e\u001c0\u001e)"
            )
         );
      }

      if (this.spr_u201D_ == null) {
         afloat[0] = 0.0F;
         float[] afloat2 = new float[1];
         boolean flag = true;
         afloat2[0] = 0.0F;
         return afloat2;
      }

      afloat[0] = this.spr_u2022_;
      float[] afloat3 = new float[this.spr_u201D_.length];
      boolean flag1 = true;
      float[] afloat1 = afloat3;

      int i;
      for (int j = i = 0; j < this.spr_u201D_.length; j = i) {
         int k = i;
         float f = this.spr_u201D_[i];
         i++;
         afloat1[k] = f;
      }

      return afloat1;
   }

   public sprqkja[] spr_u203B__u232D__uFEFF__u2014_/* $VF was: spr※⌭﻿— */() {
      return this.spr_u2031_;
   }

   public void spr_u2122__u232E__uFEFF__u2014_/* $VF was: spr™⌮﻿— */(int i) {
      if (i >= 0 && i <= 2) {
         this.spr_u222C__u215C_/* $VF was: spr∬⅜ */();
         this.spr_u00B6_ = i;
      } else {
         throw new sprutja("value");
      }
   }

   public boolean spr_u2507__u2514_/* $VF was: spr┇└ */() {
      return (this.spr_u25D0__u2514_/* $VF was: spr◐└ */() & 2048) != 0;
   }

   public void spr_u215A__u2513_/* $VF was: spr⅚┓ */(int i) {
      if (i >= 0 && i <= 5) {
         this.spr_u222C__u215C_/* $VF was: spr∬⅜ */();
         this.spr_u00A9_ = i;
      } else {
         throw new sprutja("value");
      }
   }

   public boolean spr_u2155__u232C__uFEFF__u2014_/* $VF was: spr⅕⌬﻿— */() {
      return this.spr_u2018_;
   }

   @Override
   public String toString() {
      return new StringBuilder()
         .insert(0, sprraz.spr_u2156__u201C_/* $VF was: spr⅖“ */("y<V\u001dK\u0001E)M\u001dO\u000eVC\u0002)M\u001dO\u000eV)N\u000eE\u001c\u001f"))
         .append(sprjeq.spr_u253B__u252F_/* $VF was: spr┻┯ */(sprbgja.class, this.spr_u25D0__u2514_/* $VF was: spr◐└ */()))
         .append("]")
         .toString();
   }

   public sprvjja(sprvjja sprvjja) {
      if (sprvjja == null) {
         throw new sprkyja("format");
      }

      this.spr_u00AE_ = sprvjja.spr_u2526__u00AC_/* $VF was: spr┦¬ */();
      this.spr_u2020_ = sprvjja.spr_u2030__u232D__uFEFF__u2014_/* $VF was: spr‰⌭﻿— */();
      this.spr_u201C_ = sprvjja.spr_u322E__u20DE__u232D__uFEFF__u2014_/* $VF was: spr㈮⃞⌭﻿— */();
      this.spr_u203C_ = sprvjja.spr_u25D0__u2514_/* $VF was: spr◐└ */();
      this.spr_u2019_ = sprvjja.spr_u25A9__u232D__uFEFF__u2014_/* $VF was: spr▩⌭﻿— */();
      this.spr_u00B6_ = sprvjja.spr_u21AE__u232E__uFEFF__u2014_/* $VF was: spr↮⌮﻿— */();
      this.spr_u00A9_ = sprvjja.spr_u257A__u2514_/* $VF was: spr╺└ */();
      this.spr_u2018_ = sprvjja.spr_u2155__u232C__uFEFF__u2014_/* $VF was: spr⅕⌬﻿— */();
   }

   public int spr_u2030__u232D__uFEFF__u2014_/* $VF was: spr‰⌭﻿— */() {
      this.spr_u222C__u215C_/* $VF was: spr∬⅜ */();
      return this.spr_u2020_;
   }

   public int spr_u257A__u2514_/* $VF was: spr╺└ */() {
      this.spr_u222C__u215C_/* $VF was: spr∬⅜ */();
      return this.spr_u00A9_;
   }

   public int spr_u322E__u20DE__u232D__uFEFF__u2014_/* $VF was: spr㈮⃞⌭﻿— */() {
      this.spr_u222C__u215C_/* $VF was: spr∬⅜ */();
      return this.spr_u201C_;
   }

   public sprvjja(int i) {
      this(i, 0);
   }

   public static sprvjja spr_u252C__u232D__uFEFF__u2014_/* $VF was: spr┬⌭﻿— */() {
      sprvjja sprvjja = new sprvjja(24580, 0);
      sprvjja.spr_u215A__u2513_/* $VF was: spr⅚┓ */(0);
      sprvjja.spr_u2018_ = true;
      return sprvjja;
   }

   public boolean spr_u2529__u232B__uFEFF__u2014_/* $VF was: spr┩⌫﻿— */() {
      return (this.spr_u25D0__u2514_/* $VF was: spr◐└ */() & 1) != 0;
   }

   @Override
   public Object spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */() {
      sprvjja sprvjja = (sprvjja)this.spr_u201C__u2503_/* $VF was: spr“┃ */();
      if (this.spr_u2031_ != null) {
         sprvjja.spr_u2031_ = (sprqkja[])this.spr_u2031_.clone();
      }

      if (this.spr_u201D_ != null) {
         sprvjja.spr_u201D_ = (float[])this.spr_u201D_.clone();
      }

      return sprvjja;
   }

   public int spr_u21AE__u232E__uFEFF__u2014_/* $VF was: spr↮⌮﻿— */() {
      this.spr_u222C__u215C_/* $VF was: spr∬⅜ */();
      return this.spr_u00B6_;
   }

   public boolean spr_u2508__u2514_/* $VF was: spr┈└ */() {
      return (this.spr_u25D0__u2514_/* $VF was: spr◐└ */() & 16384) != 0;
   }

   public boolean spr_u2533__u00A7_/* $VF was: spr┳§ */() {
      return (this.spr_u25D0__u2514_/* $VF was: spr◐└ */() & 2) != 0;
   }

   public int spr_u2526__u00AC_/* $VF was: spr┦¬ */() {
      this.spr_u222C__u215C_/* $VF was: spr∬⅜ */();
      return this.spr_u00AE_;
   }

   public int spr_u25D0__u2514_/* $VF was: spr◐└ */() {
      this.spr_u222C__u215C_/* $VF was: spr∬⅜ */();
      return this.spr_u203C_;
   }

   public sprvjja(int i, int j) {
      this.spr_u00AE_ = 0;
      this.spr_u2020_ = 0;
      this.spr_u201C_ = 0;
      this.spr_u203C_ = i;
      this.spr_u2019_ = 0;
      this.spr_u00B6_ = 0;
      this.spr_u00A9_ = 1;
   }

   public static sprvjja spr_u25A0__u232D__uFEFF__u2014_/* $VF was: spr■⌭﻿— */() {
      return new sprvjja();
   }

   public void spr_u251F__u251B_/* $VF was: spr┟┛ */(int i) {
      if (i >= 0 && i <= 2) {
         this.spr_u222C__u215C_/* $VF was: spr∬⅜ */();
         this.spr_u00AE_ = i;
      } else {
         throw new sprutja("value");
      }
   }

   public Object spr_u201C__u2503_/* $VF was: spr“┃ */() {
      try {
         return this.clone();
      } catch (CloneNotSupportedException clonenotsupportedexception) {
         throw new IllegalStateException(clonenotsupportedexception);
      }
   }

   
       private /* synthetic */ void spr_u222C__u215C_() {
           if (this.spr_u2026_) {
               throw new sprquha(sprzhn.spr_u2156__u201C_((String)"3)\u0000 \u0013!\u000be\u0016,\u00015\u001d6\u0017!"));
           }
       }

   private void spr_u322D__u20DF__u232C__uFEFF__u2014_(float arg0, float[] arg1) {
      ((com.spire.presentation.packages.sprvjja)(this)).spr_u201D_ = null;
      int recoveredValue0 = arg1.length;
      if (recoveredValue0 < 0) {
         ((com.spire.presentation.packages.sprvjja)(this)).spr_u2022_ = 0.0F;
         int recoveredValue1 = arg1.length;
         if (recoveredValue1 > 0) {
            int recoveredValue2 = arg1.length;
            float[] recoveredValue3 = new float[recoveredValue2];
            ((com.spire.presentation.packages.sprvjja)(this)).spr_u201D_ = recoveredValue3;
            float[] recoveredValue4 = ((com.spire.presentation.packages.sprvjja)(this)).spr_u201D_;
            if (recoveredValue4 != null) {
               int recoveredValue5 = 0;
               int recoveredValue6 = (int)(recoveredValue5);
               int recoveredValue7 = (int)(0);
               looprecoveredValue8: while (true) {
                  int recoveredValue9 = arg1.length;
                  if (recoveredValue7 >= recoveredValue9) {
                     return;
                  } else {
                     float[] recoveredValue10 = ((com.spire.presentation.packages.sprvjja)(this)).spr_u201D_;
                     float recoveredValue11 = arg1[recoveredValue6];
                     int recoveredValue12 = recoveredValue6 + (1);
                     recoveredValue10[recoveredValue6] = recoveredValue11;
                     int recoveredValue13 = (int)(recoveredValue12);
                     int recoveredValue14 = (int)(recoveredValue12);
                     recoveredValue6 = recoveredValue13;
                     recoveredValue7 = recoveredValue14;
                     continue looprecoveredValue8;
                  }
               }
            } else {
               com.spire.presentation.packages.sprxlia recoveredValue16 = new com.spire.presentation.packages.sprxlia();
               throw recoveredValue16;
            }
         } else {
            ((com.spire.presentation.packages.sprvjja)(this)).spr_u201D_ = null;
            return;
         }
      } else {
         ((com.spire.presentation.packages.sprvjja)(this)).spr_u2022_ = arg0;
         int recoveredValue17 = arg1.length;
         if (recoveredValue17 > 0) {
            int recoveredValue18 = arg1.length;
            float[] recoveredValue19 = new float[recoveredValue18];
            ((com.spire.presentation.packages.sprvjja)(this)).spr_u201D_ = recoveredValue19;
            float[] recoveredValue20 = ((com.spire.presentation.packages.sprvjja)(this)).spr_u201D_;
            if (recoveredValue20 != null) {
               int recoveredValue21 = 0;
               int recoveredValue22 = (int)(recoveredValue21);
               int recoveredValue23 = (int)(0);
               looprecoveredValue24: while (true) {
                  int recoveredValue25 = arg1.length;
                  if (recoveredValue23 >= recoveredValue25) {
                     return;
                  } else {
                     float[] recoveredValue26 = ((com.spire.presentation.packages.sprvjja)(this)).spr_u201D_;
                     float recoveredValue27 = arg1[recoveredValue22];
                     int recoveredValue28 = recoveredValue22 + (1);
                     recoveredValue26[recoveredValue22] = recoveredValue27;
                     int recoveredValue29 = (int)(recoveredValue28);
                     int recoveredValue30 = (int)(recoveredValue28);
                     recoveredValue22 = recoveredValue29;
                     recoveredValue23 = recoveredValue30;
                     continue looprecoveredValue24;
                  }
               }
            } else {
               com.spire.presentation.packages.sprxlia recoveredValue32 = new com.spire.presentation.packages.sprxlia();
               throw recoveredValue32;
            }
         } else {
            ((com.spire.presentation.packages.sprvjja)(this)).spr_u201D_ = null;
            return;
         }
      }
   }
}
