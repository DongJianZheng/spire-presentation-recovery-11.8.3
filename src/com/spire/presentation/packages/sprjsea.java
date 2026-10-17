package com.spire.presentation.packages;

import java.util.Iterator;

public class sprjsea {
   private float[] spr_u2018_;
   private float[] spr_u2020_;
   private int spr_u2026_;
   private sprwvn spr_u203C_;
   private boolean spr_u201D_;
   private float[] spr_u2031_;

   public void spr_u21A0__u00A7__uFEFF__u2014_/* $VF was: spr↠§﻿— */(sprguea sprguea) {
      if (sprguea == null) {
         throw new sprkyja(sprfke.spr_u2156__u201C_/* $VF was: spr⅖“ */(";H$\\\"V."));
      }

      int i;
      if ((i = sprguea.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u00AE_) != 1935896178 && i != 1835955314 && i != 1886549106) {
         String s = sprukq.spr_u2156__u201C_/* $VF was: spr⅖“ */("qBU^\u0005TC\u001bUIJ]LW@\u001b^\u000bX\u001bLH\u0005UJO\u0005HPKUTWO@_");
         Object[] aobject = new Object[1];
         boolean flag3 = true;
         aobject[0] = sprzeea.spr_u257D__u222B_/* $VF was: spr╽∫ */(i);
         throw new sprmmia(sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s, aobject));
      }

      int j;
      int k;
      sprjsea sprjsea;
      if (this.spr_u201D_) {
         sprjsea = this;
         j = sprguea.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u201D_;
         k = sprguea.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u00A7_;
      } else {
         j = sprguea.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u00A7_;
         k = sprguea.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u201D_;
         sprjsea = this;
      }

      if (sprjsea.spr_u2026_ == 1061109567) {
         if (this.spr_u201D_) {
            this.spr_u2026_ = sprguea.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u2019_;
         }

         if (this.spr_u2026_ == 1061109567) {
            this.spr_u2026_ = 0;
         }
      }

      if (this.spr_u203C_.size() > 0
         && !sprzeea.spr_u21A0__u00AE__uFEFF__u2014_/* $VF was: spr↠®﻿— */(((sprvkea)this.spr_u203C_.spr_u232C__u00A9_/* $VF was: spr⌬© */(this.spr_u203C_.size() - 1)).spr_u257E__u00A9__uFEFF__u2014_/* $VF was: spr╾©﻿— */(), j)) {
         throw new spratea();
      }

      if (this.spr_u203C_.size() == 0 && this.spr_u2020_.length != (sprzeea.spr_u2446__u00AE__uFEFF__u2014_/* $VF was: spr⑆®﻿— */(j) & 255)) {
         float[] afloat2 = new float[sprzeea.spr_u2446__u00AE__uFEFF__u2014_/* $VF was: spr⑆®﻿— */(j) & 0xFF];
         boolean flag2 = true;
         this.spr_u2020_ = afloat2;
      }

      if (this.spr_u2031_.length != (sprzeea.spr_u2446__u00AE__uFEFF__u2014_/* $VF was: spr⑆®﻿— */(k) & 255)) {
         float[] afloat = new float[sprzeea.spr_u2446__u00AE__uFEFF__u2014_/* $VF was: spr⑆®﻿— */(k) & 0xFF];
         boolean flag = true;
         this.spr_u2031_ = afloat;
      }

      if (this.spr_u2018_.length < sprrgga.spr_u2042__u2022_/* $VF was: spr⁂• */(this.spr_u2020_.length, this.spr_u2031_.length)) {
         float[] afloat1 = new float[sprrgga.spr_u2042__u2022_/* $VF was: spr⁂• */(this.spr_u2020_.length, this.spr_u2031_.length)];
         boolean flag1 = true;
         this.spr_u2018_ = afloat1;
      }

      sprvkea sprvkea = com.spire.presentation.packages.sprvkea.spr_u21AE__u00AE__uFEFF__u2014_/* $VF was: spr↮®﻿— */(sprguea, this.spr_u201D_, this.spr_u2026_);
      sprvkea.spr_u2531__u00AE__uFEFF__u2014_/* $VF was: spr┱®﻿— */();
      this.spr_u203C_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(sprvkea);
      this.spr_u201D_ = !this.spr_u201D_;
   }

   public void spr_u2509__u00A9_/* $VF was: spr┉© */(int i) {
      if (this.spr_u203C_.size() != 0) {
         throw new sprrvea(sprfke.spr_u2156__u201C_/* $VF was: spr⅖“ */("i.NkN#S8\u001a=['O.\u001a)_-U9_k[/^\"T,\u001a;H$\\\"V.Ie"));
      }

      this.spr_u2026_ = i;
   }

   public void spr_u2155__u2122__uFEFF__u2014_/* $VF was: spr⅕™﻿— */(spreen spreen) {
      if (spreen == null) {
         throw new sprkyja("stream");
      }

      sprguea sprguea = new sprguea();
      sprguea.spr_u322C__u20DD__u00A9__uFEFF__u2014_/* $VF was: spr㈬⃝©﻿— */(spreen);
      this.spr_u21A0__u00A7__uFEFF__u2014_/* $VF was: spr↠§﻿— */(sprguea);
      sprguea.spr_u2121__u203B_/* $VF was: spr℡※ */();
   }

   public void spr_u203C__u2122__uFEFF__u2014_/* $VF was: spr‼™﻿— */(float[] afloat, float[] afloat1) {
      if (afloat == null) {
         throw new sprkyja(sprukq.spr_u2156__u201C_/* $VF was: spr⅖“ */("VIFkLC@W"));
      }

      if (afloat1 == null) {
         throw new sprkyja(sprfke.spr_u2156__u201C_/* $VF was: spr⅖“ */("^8N\u001bS3_'"));
      }

      if (this.spr_u203C_.size() == 0) {
         int j;
         for (int i1 = j = 0; i1 < afloat.length; i1 = j) {
            int k1 = j;
            float f1 = afloat[j];
            j++;
            afloat1[k1] = f1;
         }
      } else {
         if (afloat.length != this.spr_u2020_.length) {
            throw new sprmvea();
         }

         if (afloat1.length != this.spr_u2031_.length) {
            throw new sprmvea();
         }

         int i;
         for (int l1 = i = 0; l1 < afloat.length; l1 = i) {
            int i2 = i;
            float f2 = afloat[i];
            i++;
            this.spr_u2018_[i2] = f2;
         }

         sprvkea sprvkea = null;

         Iterator iterator;
         for (Iterator iterator1 = iterator = this.spr_u203C_.iterator(); iterator1.hasNext(); iterator1 = iterator) {
            sprvkea sprvkeax = (sprvkea)iterator.next();
            sprapea.spr_u25CD__u00AE__uFEFF__u2014_/* $VF was: spr◍®﻿— */(this.spr_u2018_, sprvkea, sprvkeax);
            sprvkeax.spr_u25A9__u00AE__uFEFF__u2014_/* $VF was: spr▩®﻿— */(this.spr_u2018_);
            sprvkea = sprvkeax;
         }

         sprapea.spr_u2502__u00AE__uFEFF__u2014_/* $VF was: spr│®﻿— */(this.spr_u2018_, sprvkea);

         for (int k = 0; k < afloat1.length; ) {
            int j1 = k;
            float f = this.spr_u2018_[k];
            k++;
            afloat1[j1] = f;
         }
      }
   }

   public void spr_u2542__u2122__uFEFF__u2014_/* $VF was: spr╂™﻿— */(String s) {
      sprgfja sprgfja = sprbhja.spr_u203C__u2326__uFEFF__u2014_/* $VF was: spr‼⌦﻿— */(s);

      try {
         sprguea sprguea = new sprguea();
         sprguea.spr_u322C__u20DD__u00A9__uFEFF__u2014_/* $VF was: spr㈬⃝©﻿— */(sprgfja);
         this.spr_u21A0__u00A7__uFEFF__u2014_/* $VF was: spr↠§﻿— */(sprguea);
         sprguea.spr_u2121__u203B_/* $VF was: spr℡※ */();
      } finally {
         if (sprgfja != null) {
            sprgfja.dispose();
         }
      }
   }

   public boolean spr_u25A7__u2122__uFEFF__u2014_/* $VF was: spr▧™﻿— */() {
      return this.spr_u201D_;
   }

      public sprjsea() {
      this((boolean)(((1 & 1) != 0)), (int)(1061109567));
      return;
   }


   public int spr_u25A8__u00AC_/* $VF was: spr▨¬ */() {
      return this.spr_u2026_;
   }

      public sprjsea(boolean arg0, int arg1) {
      super();
      this.spr_u201D_ = arg0;
      this.spr_u2026_ = arg1;
      com.spire.presentation.packages.sprwvn recoveredValue1 = new com.spire.presentation.packages.sprwvn();
      this.spr_u203C_ = recoveredValue1;
      float[] recoveredValue2 = new float[3];
      this.spr_u2018_ = recoveredValue2;
      float[] recoveredValue3 = new float[3];
      this.spr_u2020_ = recoveredValue3;
      float[] recoveredValue4 = new float[3];
      this.spr_u2031_ = recoveredValue4;
      return;
   }


   public void spr_u201D__u00A7__uFEFF__u2014_/* $VF was: spr”§﻿— */(double[] adouble, double[] adouble1) {
      if (adouble == null) {
         throw new sprkyja(sprukq.spr_u2156__u201C_/* $VF was: spr⅖“ */("VIFkLC@W"));
      }

      if (adouble1 == null) {
         throw new sprkyja(sprfke.spr_u2156__u201C_/* $VF was: spr⅖“ */("^8N\u001bS3_'"));
      }

      if (this.spr_u203C_.size() == 0) {
         int j;
         for (int l = j = 0; l < adouble.length; l = j) {
            int j1 = j;
            double d1 = adouble[j];
            j++;
            adouble1[j1] = d1;
         }
      } else {
         if (adouble.length != this.spr_u2020_.length) {
            throw new sprmvea();
         }

         if (adouble1.length != this.spr_u2031_.length) {
            throw new sprmvea();
         }

         int i;
         for (int k1 = i = 0; k1 < adouble.length; k1 = i) {
            int l1 = i;
            float f = (float)adouble[i];
            i++;
            this.spr_u2020_[l1] = f;
         }

         this.spr_u203C__u2122__uFEFF__u2014_/* $VF was: spr‼™﻿— */(this.spr_u2020_, this.spr_u2031_);

         for (int k = i = 0; k < adouble1.length; k = i) {
            int i1 = i;
            double d0 = this.spr_u2031_[i];
            i++;
            adouble1[i1] = d0;
         }
      }
   }

   public void spr_u2159__u00AE__uFEFF__u2014_/* $VF was: spr⅙®﻿— */() {
      this.spr_u203C_.clear();
   }

      public sprjsea(com.spire.presentation.packages.spreen arg0, com.spire.presentation.packages.spreen arg1) {
      this((boolean)(((1 & 1) != 0)), (int)(1061109567));
      ((com.spire.presentation.packages.sprjsea)(this)).spr_u2155__u2122__uFEFF__u2014_((com.spire.presentation.packages.spreen)(arg0));
      ((com.spire.presentation.packages.sprjsea)(this)).spr_u2155__u2122__uFEFF__u2014_((com.spire.presentation.packages.spreen)(arg1));
      return;
   }


   public void spr_u252D__u2122__uFEFF__u2014_/* $VF was: spr┭™﻿— */(boolean i) {
      if (this.spr_u203C_.size() != 0) {
         throw new sprrvea(sprukq.spr_u2156__u201C_/* $VF was: spr⅖“ */("v^Q\u001bQSLH\u0005MDWP^\u0005Y@]JI@\u001bD_ARK\\\u0005KWTCRI^V\u0015"));
      }

      this.spr_u201D_ = (boolean)i;
   }

      public sprjsea(boolean arg0) {
      this((boolean)(arg0), (int)(1061109567));
      return;
   }


      public sprjsea(java.lang.String arg0, java.lang.String arg1) {
      this((boolean)(((1 & 1) != 0)), (int)(1061109567));
      ((com.spire.presentation.packages.sprjsea)(this)).spr_u2542__u2122__uFEFF__u2014_((java.lang.String)(arg0));
      ((com.spire.presentation.packages.sprjsea)(this)).spr_u2542__u2122__uFEFF__u2014_((java.lang.String)(arg1));
      return;
   }

}
