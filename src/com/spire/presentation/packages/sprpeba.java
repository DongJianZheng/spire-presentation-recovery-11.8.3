package com.spire.presentation.packages;


import com.spire.presentation.packages.sprcgba;
import com.spire.presentation.packages.sprctba;
import com.spire.presentation.packages.sprdjba;
import com.spire.presentation.packages.sprdrja;
import com.spire.presentation.packages.spresca;
import com.spire.presentation.packages.sprfvja;
import com.spire.presentation.packages.sprgeja;
import com.spire.presentation.packages.sprgvja;
import com.spire.presentation.packages.sprhbja;
import com.spire.presentation.packages.sprhhp;
import com.spire.presentation.packages.sprilba;
import com.spire.presentation.packages.sprkgba;
import com.spire.presentation.packages.sprlfja;
import com.spire.presentation.packages.sprlmba;
import com.spire.presentation.packages.sprloba;
import com.spire.presentation.packages.sprmdba;
import com.spire.presentation.packages.sprmfba;
import com.spire.presentation.packages.sprmqja;
import com.spire.presentation.packages.sprovja;
import com.spire.presentation.packages.sproyia;
import com.spire.presentation.packages.sprpbba;
import com.spire.presentation.packages.sprpeja;
import com.spire.presentation.packages.sprphja;
import com.spire.presentation.packages.sprqrba;
import com.spire.presentation.packages.sprqzaa;
import com.spire.presentation.packages.sprscba;
import com.spire.presentation.packages.sprsnba;
import com.spire.presentation.packages.sprsuja;
import com.spire.presentation.packages.sprtkba;
import com.spire.presentation.packages.sprtyo;
import com.spire.presentation.packages.sprumba;
import com.spire.presentation.packages.sprveca;
import com.spire.presentation.packages.sprvjja;
import com.spire.presentation.packages.sprvuba;
import com.spire.presentation.packages.sprwcca;
import com.spire.presentation.packages.sprwvn;
import com.spire.presentation.packages.sprxaa;
import com.spire.presentation.packages.sprxkba;
import java.util.ArrayList;

public class sprpeba {
   public sprqzaa[] spr_u2013_;
   public double[] spr_uFEFF__u2014_;
   public int spr_u00AC_;
   public sprwvn spr_uFE3B_;
   public sprmqja[] spr_u203B_;
   public float spr_u00A7_;
   public sprcgba spr_u2046_;
   public float spr_u2122_;
   public float spr_u2021_ = 0.0F;
   public float[] spr_u2022_;
   public float spr_u00AE_;
   public boolean spr_u00A9_;
   public String[] spr_u2019_;
   public sprvuba spr_u00B6_;
   public float spr_u201C_;
   public float spr_u2018_;
   private boolean spr_u2020_;
   public sprxkba spr_u2026_;
   public float spr_u203C_ = 0.0F;
   public sprmqja spr_u201D_;
   public sprhhp spr_u2031_;

   public void spr_u2581__u2539_/* $VF was: spr▁┹ */(float f) {
      this.spr_u00AE_ = f;
   }

   public void spr_u2535__u322B__u20E1_/* $VF was: spr┵㈫⃡ */(sprvuba sprvuba) {
      this.spr_u00B6_ = sprvuba;
   }

   public sprpeba(float f, float f1, float f2, float f3, double[] adouble, float f4, String[] astring) {
      this(f, f1, f2, f3, adouble, f4);
      this.spr_u2019_ = astring;
   }

   public void spr_u2507__u322B__u20E1_/* $VF was: spr┇㈫⃡ */(sprxaa sprxaa) {
      sprwvn a = new sprwvn();
      a.spr_u2512__u2510_/* $VF was: spr┒┐ */(this.spr_u2013_);
      sprqzaa sprqzaa = null;
      if (this.spr_u2013_[0].spr_u00A9__u250B_/* $VF was: spr©┋ */() > 90.0F
         && this.spr_u2013_[0].spr_u00A9__u250B_/* $VF was: spr©┋ */() <= 270.0F
         && this.spr_u2013_[0].spr_u00A9__u250B_/* $VF was: spr©┋ */() + this.spr_u2013_[0].spr_u2533__u250B_/* $VF was: spr┳┋ */() > 450.0F) {
         sprqzaa[] asprqzaa1;
         sprqzaa[] asprqzaa2 = asprqzaa1 = ((sprqzaa)a.get(0)).spr_u2103__u322B__u20E1_/* $VF was: spr℃㈫⃡ */(0.0F);
         a.set(0, asprqzaa1[0]);
         if (asprqzaa2[1].spr_u2533__u250B_/* $VF was: spr┳┋ */() > 0.0F) {
            a.add(1, asprqzaa1[1]);
         }
      } else if (this.spr_u2013_[0].spr_u00A9__u250B_/* $VF was: spr©┋ */() > 270.0F
            && this.spr_u2013_[0].spr_u00A9__u250B_/* $VF was: spr©┋ */() + this.spr_u2013_[0].spr_u2533__u250B_/* $VF was: spr┳┋ */() > 450.0F
         || this.spr_u2013_[0].spr_u00A9__u250B_/* $VF was: spr©┋ */() < 90.0F && this.spr_u2013_[0].spr_u00A9__u250B_/* $VF was: spr©┋ */() + this.spr_u2013_[0].spr_u2533__u250B_/* $VF was: spr┳┋ */() > 270.0F) {
         sprqzaa[] ax;
         sprqzaa[] asprqzaa3 = ax = ((sprqzaa)a.get(0)).spr_u2103__u322B__u20E1_/* $VF was: spr℃㈫⃡ */(180.0F);
         a.set(0, ax[1]);
         if (asprqzaa3[1].spr_u2533__u250B_/* $VF was: spr┳┋ */() > 0.0F) {
            sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(a, ax[0]);
         }
      }

      sprqzaa = (sprqzaa)a.get(0);
      sprqzaa.spr_u2510__u322B__u20E1_/* $VF was: spr┐㈫⃡ */(sprxaa);
      int j = 1;
      int i = a.size() - 1;

      while (j < i) {
         sprqzaa ax;
         float axx;
         if ((axx = (ax = (sprqzaa)a.get(i)).spr_u00A9__u250B_/* $VF was: spr©┋ */() - 90.0F) > 180.0F || axx < 0.0F) {
            axx = 0.0F;
         }

         sprqzaa sprqzaax = (sprqzaa)a.get(j);
         float axxx;
         if ((axxx = (450.0F - sprqzaax.spr_u2013__u253E_/* $VF was: spr–┾ */()) % 360.0F) > 180.0F || axxx < 0.0F) {
            axxx = 0.0F;
         }

         if (axxx >= axx) {
            j++;
            sprqzaax.spr_u2510__u322B__u20E1_/* $VF was: spr┐㈫⃡ */(sprxaa);
         } else if (axxx < axx) {
            i--;
            ax.spr_u2510__u322B__u20E1_/* $VF was: spr┐㈫⃡ */(sprxaa);
         }
      }

      ((sprqzaa)a.get(i)).spr_u2510__u322B__u20E1_/* $VF was: spr┐㈫⃡ */(sprxaa);
   }

   public void spr_u257A__u2502_/* $VF was: spr╺│ */(boolean i) {
      if (!this.spr_u2020_) {
         if (i) {
            sprqzaa[] a = this.spr_u2013_;
            int j = this.spr_u2013_.length;

            int ax;
            for (int l = ax = 0; l < j; l = ax) {
               a[ax++].spr_u215D__u2122_/* $VF was: spr⅝™ */();
            }
         }

         this.spr_u2020_ = true;
      }
   }

   public void spr_u254B__u322B__u20E1_/* $VF was: spr╋㈫⃡ */(sprqrba sprqrba) {
      sprvuba a = sprqrba.spr_u2550__u2109_/* $VF was: spr═℉ */();
      int ax = sprqrba.spr_u252C__u2103_/* $VF was: spr┬℃ */().spr_u250C__u00B6_/* $VF was: spr┌¶ */();
      this.spr_u258B__u322F__u20E0_/* $VF was: spr▋㈯⃠ */(ax - 90);
      float[] afloat1 = new float[a.spr_u2593__u00AC_/* $VF was: spr▓¬ */()];
      boolean flag = true;
      float[] afloat = afloat1;

      int axx;
      for (int l = axx = 0; l < a.spr_u2593__u00AC_/* $VF was: spr▓¬ */(); l = axx) {
         int j1 = axx;
         float f = a.spr_u2534_/* $VF was: spr┴ */(axx).spr_u253A__u2026_/* $VF was: spr┺… */() / 100.0F;
         axx++;
         afloat[j1] = f;
      }

      this.spr_u254B__u322F__u20E0_/* $VF was: spr╋㈯⃠ */(afloat);
      sprctba sprctba;
      this.spr_u215E__u00A7_/* $VF was: spr⅞§ */((sprctba = sprqrba.spr_u251E__u2109_/* $VF was: spr┞℉ */()).spr_u2503__u2109_/* $VF was: spr┃℉ */().spr_u224B__u2018_/* $VF was: spr≋‘ */());
      this.spr_u2504__u322D__u20DF_/* $VF was: spr┄㈭⃟ */(sprctba.spr_u2503__u2109_/* $VF was: spr┃℉ */().spr_u2592__u00A7_/* $VF was: spr▒§ */());
      this.spr_u2547__u322B__u20E1_/* $VF was: spr╇㈫⃡ */();

      int axxx;
      for (int i1 = axxx = 0; i1 < this.spr_u2013_.length; i1 = ++axxx) {
         if (sprqrba.spr_u2593__u00A7_/* $VF was: spr▓§ */().spr_u2534_/* $VF was: spr┴ */(axxx).spr_u00A7__u2018_/* $VF was: spr§‘ */()) {
            this.spr_u2013_[axxx].spr_u252D__u322F__u20E0_/* $VF was: spr┭㈯⃠ */(sprxkba.spr_u203C_);
         }
      }

      if (this.spr_u00A9_) {
         this.spr_u2109__u322F__u20E0_/* $VF was: spr℉㈯⃠ */(this.spr_u252F__u322F__u20E0_/* $VF was: spr┯㈯⃠ */());
      }
   }

   public void spr_u2527__u322B__u20E1_/* $VF was: spr┧㈫⃡ */(sprxaa sprxaa) {
      this.spr_u250F__u322B__u20E1_/* $VF was: spr┏㈫⃡ */(sprxaa);
      if (this.spr_u2021_ > 0.0F) {
         this.spr_u2507__u322B__u20E1_/* $VF was: spr┇㈫⃡ */(sprxaa);
      }

      this.spr_u2103__u322F__u20E0_/* $VF was: spr℃㈯⃠ */(sprxaa);
   }

   public sprmqja spr_u25A9__u322D__u20DF_/* $VF was: spr▩㈭⃟ */() {
      return this.spr_u201D_;
   }

   public void spr_u2540__u322B__u20E1_/* $VF was: spr╀㈫⃡ */(float f) {
      float[] afloat = new float[1];
      boolean flag = true;
      afloat[0] = f;
      this.spr_u2022_ = afloat;
   }

   public sprqzaa spr_u233B__u322B__u20E1_/* $VF was: spr⌻㈫⃡ */(
      float f, float f1, float f2, float f3, float f4, float f5, float f6, sprmqja sprmqja, sprxkba sprxkba, sprcgba sprcgba, float f7
   ) {
      sprmqja sprmqjax = sprscba.spr_u251B__u322B__u20E1_/* $VF was: spr┛㈫⃡ */(sprmqja, sprscba.spr_u2031_);
      return new sprqzaa(f, f1, f2, f3, f4, f5 % 360.0F, f6, sprmqjax, sprxkba, sprcgba, f7);
   }

   public sprhhp spr_u250B__u00AC_/* $VF was: spr┋¬ */() {
      return this.spr_u2031_;
   }

   public sprgeja spr_u252F__u322F__u20E0_/* $VF was: spr┯㈯⃠ */() {
      sprgeja sprgeja = this.spr_u2013_[0].spr_u252F__u322F__u20E0_/* $VF was: spr┯㈯⃠ */();

      int a;
      for (int j = a = 1; j < this.spr_u2013_.length; j = a) {
         sprqzaa sprqzaa = this.spr_u2013_[a];
         a++;
         sprgeja = sprgeja.spr_u3180__u232E__uFEFF__u2014_/* $VF was: sprㆀ⌮﻿— */(sprgeja, sprqzaa.spr_u252F__u322F__u20E0_/* $VF was: spr┯㈯⃠ */());
      }

      return sprgeja;
   }

   public float spr_u232B__u322B__u20E1_/* $VF was: spr⌫㈫⃡ */() {
      return this.spr_u00AE_ / (1.0F + this.spr_u258D__u322F__u20E0_/* $VF was: spr▍㈯⃠ */()) * this.spr_u2021_;
   }

   public double[] spr_u2551__u00AC_/* $VF was: spr║¬ */() {
      return this.spr_uFEFF__u2014_;
   }

   public sprpeba(int i, int j, int k, int l, double[] adouble, sprmqja[] asprmqja, float f, String[] astring, sprvuba sprvuba) {
      this(i, j, k, l, adouble, asprmqja, f, astring);
      this.spr_u00B6_ = sprvuba;
   }

   public sprphja spr_u252E__u322B__u20E1_/* $VF was: spr┮㈫⃡ */() {
      float f = 1.0F + this.spr_u258D__u322F__u20E0_/* $VF was: spr▍㈯⃠ */();
      float a = this.spr_u00A7_ / f;
      float f2 = this.spr_u00AE_ / f * (1.0F - this.spr_u2021_);
      return new sprphja(a, f2);
   }

   public sprpeba() {
      this.spr_uFE3B_ = new sprwvn();
      double[] adouble = new double[0];
      boolean flag1 = true;
      this.spr_uFEFF__u2014_ = adouble;
      this.spr_u00B6_ = null;
      sprmqja[] asprmqja = new sprmqja[12];
      boolean flag = true;
      asprmqja[0] = sprmqja.spr_u2586__u2547_/* $VF was: spr▆╇ */();
      asprmqja[1] = sprmqja.spr_u2536__u2557_/* $VF was: spr┶╗ */();
      asprmqja[2] = sprmqja.spr_u2519__u2547_/* $VF was: spr┙╇ */();
      asprmqja[3] = sprmqja.spr_u2588__u25A0_/* $VF was: spr█■ */();
      asprmqja[4] = sprmqja.spr_u2543__u2339__uFEFF__u2014_/* $VF was: spr╃⌹﻿— */();
      asprmqja[5] = sprmqja.spr_u252B__u233A__uFEFF__u2014_/* $VF was: spr┫⌺﻿— */();
      asprmqja[6] = sprmqja.spr_u2522__u233A__uFEFF__u2014_/* $VF was: spr┢⌺﻿— */();
      asprmqja[7] = sprmqja.spr_u00A9__u233A__uFEFF__u2014_/* $VF was: spr©⌺﻿— */();
      asprmqja[8] = sprmqja.spr_u2504__u233A__uFEFF__u2014_/* $VF was: spr┄⌺﻿— */();
      asprmqja[9] = sprmqja.spr_u222D__u233A__uFEFF__u2014_/* $VF was: spr∭⌺﻿— */();
      asprmqja[10] = sprmqja.spr_u2553__u2339__uFEFF__u2014_/* $VF was: spr╓⌹﻿— */();
      asprmqja[11] = sprmqja.spr_u2502__u233A__uFEFF__u2014_/* $VF was: spr│⌺﻿— */();
      this.spr_u203B_ = asprmqja;
      this.spr_u201D_ = sproyia.spr_u257D__u232D__uFEFF__u2014_/* $VF was: spr╽⌭﻿— */();
      float[] afloat = new float[1];
      boolean flag2 = true;
      afloat[0] = 0.0F;
      this.spr_u2022_ = afloat;
      this.spr_u2046_ = sprcgba.spr_u00A9_;
      this.spr_u2122_ = 1.0F;
      this.spr_u2026_ = sprxkba.spr_u2020_;
      this.spr_u00A9_ = true;
      this.spr_u00AC_ = -1;
      this.spr_u2020_ = false;
   }

   public void spr_u2578__u322F__u20E0_/* $VF was: spr╸㈯⃠ */(int i) {
      this.spr_u00AC_ = i;
   }

   public sprpeba(float f, float f1, float f2, float f3, double[] adouble) {
      this();
      this.spr_u2018_ = f;
      this.spr_u201C_ = f1;
      this.spr_u00A7_ = f2;
      this.spr_u00AE_ = f3;
      this.spr_u2556__u322B__u20E1_/* $VF was: spr╖㈫⃡ */(adouble);
   }

   public sprqzaa spr_u253E__u322F__u20E0_/* $VF was: spr┾㈯⃠ */(
      float f, float f1, float f2, float f3, float f4, float f5, float f6, sprmqja sprmqja, sprxkba sprxkba, sprcgba sprcgba, float f7, sprloba sprloba
   ) {
      return new sprqzaa(f, f1, f2, f3, f4, f5 % 360.0F, f6, sprmqja, sprxkba, sprcgba, f7, sprloba);
   }

   public void spr_u258B__u322F__u20E0_/* $VF was: spr▋㈯⃠ */(float f) {
      this.spr_u203C_ = f % 360.0F;
      if (this.spr_u203C_ < 0.0F) {
         this.spr_u203C_ += 360.0F;
      }
   }

   public void spr_u2547__u322B__u20E1_() {
      double recoveredValue0 = 0.0D;
      double[] recoveredValue1 = ((com.spire.presentation.packages.sprpeba)(this)).spr_uFEFF__u2014_;
      double[] recoveredValue2 = recoveredValue1;
      int recoveredValue3 = recoveredValue1.length;
      int recoveredValue4 = recoveredValue3;
      int recoveredValue5 = 0;
      double recoveredValue6 = (double)(recoveredValue0);
      int recoveredValue7 = (int)(recoveredValue5);
      int recoveredValue8 = (int)(0);
      looprecoveredValue9: while (true) {
         if (recoveredValue8 >= recoveredValue4) {
            com.spire.presentation.packages.sprphja recoveredValue10 = ((com.spire.presentation.packages.sprpeba)(this)).spr_u252E__u322B__u20E1_();
            com.spire.presentation.packages.sprphja recoveredValue11 = recoveredValue10;
            com.spire.presentation.packages.sprphja recoveredValue12 = ((com.spire.presentation.packages.sprpeba)(this)).spr_u3027__u322F__u20E0_();
            com.spire.presentation.packages.sprphja recoveredValue13 = recoveredValue12;
            float[] recoveredValue14 = ((com.spire.presentation.packages.sprpeba)(this)).spr_u2022_;
            int recoveredValue15 = recoveredValue14.length;
            int recoveredValue16 = (recoveredValue15 - 1);
            int recoveredValue17 = recoveredValue16;
            float recoveredValue18 = ((com.spire.presentation.packages.sprpeba)(this)).spr_u258D__u322F__u20E0_();
            float recoveredValue19 = recoveredValue18;
            java.util.ArrayList recoveredValue21 = new java.util.ArrayList();
            java.util.ArrayList recoveredValue22 = recoveredValue21;
            com.spire.presentation.packages.sprwvn recoveredValue23 = ((com.spire.presentation.packages.sprpeba)(this)).spr_uFE3B_;
            ((com.spire.presentation.packages.sprwvn)(recoveredValue23)).clear();
            int recoveredValue24 = 0;
            int recoveredValue25 = -1;
            int recoveredValue26 = 0;
            float recoveredValue27 = ((com.spire.presentation.packages.sprpeba)(this)).spr_u203C_;
            double recoveredValue28 = (double)(recoveredValue27);
            double recoveredValue29 = recoveredValue28;
            int recoveredValue30 = 0;
            int recoveredValue31 = (int)(recoveredValue24);
            int recoveredValue32 = (int)(recoveredValue25);
            int recoveredValue33 = (int)(recoveredValue26);
            double recoveredValue34 = (double)(recoveredValue29);
            int recoveredValue35 = (int)(recoveredValue30);
            int recoveredValue36 = (int)(0);
            looprecoveredValue37: while (true) {
               double[] recoveredValue38 = ((com.spire.presentation.packages.sprpeba)(this)).spr_uFEFF__u2014_;
               int recoveredValue39 = recoveredValue38.length;
               if (recoveredValue36 >= recoveredValue39) {
                  com.spire.presentation.packages.sprqzaa[] recoveredValue40 = new com.spire.presentation.packages.sprqzaa[0];
                  java.lang.Object[] recoveredValue41 = ((java.util.ArrayList)(recoveredValue22)).toArray((java.lang.Object[])(recoveredValue40));
                  com.spire.presentation.packages.sprqzaa[] recoveredValue42 = (com.spire.presentation.packages.sprqzaa[])((java.lang.Object)(recoveredValue41));
                  com.spire.presentation.packages.sprqzaa[] recoveredValue43 = (com.spire.presentation.packages.sprqzaa[])((java.lang.Object)(recoveredValue42));
                  ((com.spire.presentation.packages.sprpeba)(this)).spr_u2013_ = recoveredValue43;
                  return;
               } else {
                  double[] recoveredValue44 = ((com.spire.presentation.packages.sprpeba)(this)).spr_uFEFF__u2014_;
                  double recoveredValue45 = recoveredValue44[recoveredValue35];
                  double recoveredValue46 = (recoveredValue45 / recoveredValue6);
                  double recoveredValue47 = (recoveredValue46 * 360.0D);
                  double recoveredValue48 = recoveredValue47;
                  float[] recoveredValue49 = ((com.spire.presentation.packages.sprpeba)(this)).spr_u2022_;
                  float recoveredValue50 = recoveredValue49[recoveredValue33];
                  float recoveredValue51 = recoveredValue50;
                  float[] recoveredValue52 = ((com.spire.presentation.packages.sprpeba)(this)).spr_u2022_;
                  float recoveredValue53 = recoveredValue52[recoveredValue33];
                  float recoveredValue54 = recoveredValue53;
                  int recoveredValue55 = (recoveredValue51 > 0.0F ? 1 : recoveredValue51 == 0.0F ? 0 : -1);
                  float recoveredValue70;
                  float recoveredValue71;
                  joinrecoveredValue56: {
            if (recoveredValue55 <= 0) {
                     recoveredValue70 = (float)(recoveredValue51);
            recoveredValue71 = (float)(recoveredValue54);
                     break joinrecoveredValue56;
                  } else {
                     double recoveredValue58 = (recoveredValue48 / 2.0D);
                     double recoveredValue59 = (recoveredValue34 + recoveredValue58);
                     float recoveredValue60 = (float)(recoveredValue59);
                     float[] recoveredValue61 = ((com.spire.presentation.packages.sprpeba)(this)).spr_u2022_;
                     float recoveredValue62 = recoveredValue61[recoveredValue33];
                     com.spire.presentation.packages.sprphja recoveredValue63 = ((com.spire.presentation.packages.sprpeba)(this)).spr_u253C__u322B__u20E1_((float)(recoveredValue60), (float)(recoveredValue62));
                     com.spire.presentation.packages.sprphja recoveredValue64 = recoveredValue63;
                     float recoveredValue65 = ((com.spire.presentation.packages.sprphja)(recoveredValue63)).spr_u222B__u00AC_();
                     float recoveredValue66 = recoveredValue65;
                     float recoveredValue67 = ((com.spire.presentation.packages.sprphja)(recoveredValue63)).spr_u2525__uFEFF__u2014_();
                     float recoveredValue68 = recoveredValue67;
                     recoveredValue70 = (float)(recoveredValue66);
            recoveredValue71 = (float)(recoveredValue68);
                     break joinrecoveredValue56;
                  }
                  }
                  java.lang.Object recoveredValue72 = null;
                  int recoveredValue73 = ((com.spire.presentation.packages.sprpeba)(this)).spr_u00AC_;
                  com.spire.presentation.packages.sprqzaa recoveredValue134;
                  com.spire.presentation.packages.sprqzaa recoveredValue135;
                  joinrecoveredValue74: {
            if (recoveredValue35 != recoveredValue73) {
                     com.spire.presentation.packages.sprvuba recoveredValue75 = ((com.spire.presentation.packages.sprpeba)(this)).spr_u00B6_;
                     com.spire.presentation.packages.sprloba recoveredValue84;
                     joinrecoveredValue76: {
               if (recoveredValue75 == null) {
                        recoveredValue84 = (com.spire.presentation.packages.sprloba)(null);
                        break joinrecoveredValue76;
                     } else {
                        com.spire.presentation.packages.sprvuba recoveredValue78 = ((com.spire.presentation.packages.sprpeba)(this)).spr_u00B6_;
                        int recoveredValue79 = ((com.spire.presentation.packages.sprvuba)(recoveredValue78)).spr_u2593__u00AC_();
                        if (recoveredValue35 >= recoveredValue79) {
                           recoveredValue84 = (com.spire.presentation.packages.sprloba)(null);
                           break joinrecoveredValue76;
                        } else {
                           com.spire.presentation.packages.sprvuba recoveredValue81 = ((com.spire.presentation.packages.sprpeba)(this)).spr_u00B6_;
                           com.spire.presentation.packages.sprloba recoveredValue82 = ((com.spire.presentation.packages.sprvuba)(recoveredValue81)).spr_u258A__u2109_((int)(recoveredValue35));
                           recoveredValue84 = (com.spire.presentation.packages.sprloba)(recoveredValue82);
                           break joinrecoveredValue76;
                        }
                     }
                     }
                     com.spire.presentation.packages.sprloba recoveredValue85 = recoveredValue84;
                     float recoveredValue86 = ((com.spire.presentation.packages.sprpeba)(this)).spr_u2018_;
                     float recoveredValue87 = ((com.spire.presentation.packages.sprphja)(recoveredValue13)).spr_u222B__u00AC_();
                     float recoveredValue88 = (recoveredValue87 / 2.0F);
                     float recoveredValue89 = (recoveredValue86 + recoveredValue88);
                     float recoveredValue90 = (recoveredValue89 + recoveredValue70);
                     float recoveredValue91 = ((com.spire.presentation.packages.sprpeba)(this)).spr_u201C_;
                     float recoveredValue92 = ((com.spire.presentation.packages.sprphja)(recoveredValue13)).spr_u2525__uFEFF__u2014_();
                     float recoveredValue93 = (recoveredValue92 / 2.0F);
                     float recoveredValue94 = (recoveredValue91 + recoveredValue93);
                     float recoveredValue95 = (recoveredValue94 + recoveredValue71);
                     float recoveredValue96 = ((com.spire.presentation.packages.sprphja)(recoveredValue11)).spr_u222B__u00AC_();
                     float recoveredValue97 = ((com.spire.presentation.packages.sprphja)(recoveredValue11)).spr_u2525__uFEFF__u2014_();
                     float recoveredValue98 = ((com.spire.presentation.packages.sprpeba)(this)).spr_u232B__u322B__u20E1_();
                     double recoveredValue99 = (recoveredValue34 % 360.0D);
                     float recoveredValue100 = (float)(recoveredValue99);
                     float recoveredValue101 = (float)(recoveredValue48);
                     com.spire.presentation.packages.sprmqja[] recoveredValue102 = ((com.spire.presentation.packages.sprpeba)(this)).spr_u203B_;
                     com.spire.presentation.packages.sprmqja recoveredValue103 = recoveredValue102[recoveredValue31];
                     com.spire.presentation.packages.sprxkba recoveredValue104 = ((com.spire.presentation.packages.sprpeba)(this)).spr_u2026_;
                     com.spire.presentation.packages.sprcgba recoveredValue105 = ((com.spire.presentation.packages.sprpeba)(this)).spr_u2046_;
                     float recoveredValue106 = ((com.spire.presentation.packages.sprpeba)(this)).spr_u2122_;
                     com.spire.presentation.packages.sprqzaa recoveredValue107 = ((com.spire.presentation.packages.sprpeba)(this)).spr_u253E__u322F__u20E0_((float)(recoveredValue90), (float)(recoveredValue95), (float)(recoveredValue96), (float)(recoveredValue97), (float)(recoveredValue98), (float)(recoveredValue100), (float)(recoveredValue101), (com.spire.presentation.packages.sprmqja)(recoveredValue103), (com.spire.presentation.packages.sprxkba)(recoveredValue104), (com.spire.presentation.packages.sprcgba)(recoveredValue105), (float)(recoveredValue106), (com.spire.presentation.packages.sprloba)(recoveredValue85));
                     com.spire.presentation.packages.sprqzaa recoveredValue108 = recoveredValue107;
                     recoveredValue134 = (com.spire.presentation.packages.sprqzaa)(recoveredValue108);
            recoveredValue135 = (com.spire.presentation.packages.sprqzaa)(recoveredValue107);
                     break joinrecoveredValue74;
                  } else {
                     float recoveredValue110 = ((com.spire.presentation.packages.sprpeba)(this)).spr_u2018_;
                     float recoveredValue111 = ((com.spire.presentation.packages.sprphja)(recoveredValue13)).spr_u222B__u00AC_();
                     float recoveredValue112 = (recoveredValue111 / 2.0F);
                     float recoveredValue113 = (recoveredValue110 + recoveredValue112);
                     float recoveredValue114 = (recoveredValue113 + recoveredValue70);
                     float recoveredValue115 = ((com.spire.presentation.packages.sprpeba)(this)).spr_u201C_;
                     float recoveredValue116 = ((com.spire.presentation.packages.sprphja)(recoveredValue13)).spr_u2525__uFEFF__u2014_();
                     float recoveredValue117 = (recoveredValue116 / 2.0F);
                     float recoveredValue118 = (recoveredValue115 + recoveredValue117);
                     float recoveredValue119 = (recoveredValue118 + recoveredValue71);
                     float recoveredValue120 = ((com.spire.presentation.packages.sprphja)(recoveredValue11)).spr_u222B__u00AC_();
                     float recoveredValue121 = ((com.spire.presentation.packages.sprphja)(recoveredValue11)).spr_u2525__uFEFF__u2014_();
                     float recoveredValue122 = ((com.spire.presentation.packages.sprpeba)(this)).spr_u232B__u322B__u20E1_();
                     double recoveredValue123 = (recoveredValue34 % 360.0D);
                     float recoveredValue124 = (float)(recoveredValue123);
                     float recoveredValue125 = (float)(recoveredValue48);
                     com.spire.presentation.packages.sprmqja[] recoveredValue126 = ((com.spire.presentation.packages.sprpeba)(this)).spr_u203B_;
                     com.spire.presentation.packages.sprmqja recoveredValue127 = recoveredValue126[recoveredValue31];
                     com.spire.presentation.packages.sprxkba recoveredValue128 = ((com.spire.presentation.packages.sprpeba)(this)).spr_u2026_;
                     com.spire.presentation.packages.sprcgba recoveredValue129 = ((com.spire.presentation.packages.sprpeba)(this)).spr_u2046_;
                     float recoveredValue130 = ((com.spire.presentation.packages.sprpeba)(this)).spr_u2122_;
                     com.spire.presentation.packages.sprqzaa recoveredValue131 = ((com.spire.presentation.packages.sprpeba)(this)).spr_u233B__u322B__u20E1_((float)(recoveredValue114), (float)(recoveredValue119), (float)(recoveredValue120), (float)(recoveredValue121), (float)(recoveredValue122), (float)(recoveredValue124), (float)(recoveredValue125), (com.spire.presentation.packages.sprmqja)(recoveredValue127), (com.spire.presentation.packages.sprxkba)(recoveredValue128), (com.spire.presentation.packages.sprcgba)(recoveredValue129), (float)(recoveredValue130));
                     com.spire.presentation.packages.sprqzaa recoveredValue132 = recoveredValue131;
                     recoveredValue134 = (com.spire.presentation.packages.sprqzaa)(recoveredValue132);
            recoveredValue135 = (com.spire.presentation.packages.sprqzaa)(recoveredValue131);
                     break joinrecoveredValue74;
                  }
                  }
                  java.lang.String[] recoveredValue136 = ((com.spire.presentation.packages.sprpeba)(this)).spr_u2019_;
                  java.lang.String recoveredValue137 = recoveredValue136[recoveredValue35];
                  ((com.spire.presentation.packages.sprqzaa)(recoveredValue135)).spr_u2511__u00A7_((java.lang.String)(recoveredValue137));
                  int recoveredValue184;
                  joinrecoveredValue138: {
            if (recoveredValue32 > -1) {
                     int recoveredValue139 = recoveredValue32 + (1);
                     ((java.util.ArrayList)(recoveredValue22)).add((int)(recoveredValue139), (java.lang.Object)(recoveredValue134));
                     com.spire.presentation.packages.sprwvn recoveredValue140 = ((com.spire.presentation.packages.sprpeba)(this)).spr_uFE3B_;
                     java.lang.Integer recoveredValue141 = java.lang.Integer.valueOf((int)(recoveredValue35));
                     ((com.spire.presentation.packages.sprwvn)(recoveredValue140)).add((int)(recoveredValue139), (java.lang.Object)(recoveredValue141));
                     recoveredValue184 = (int)(recoveredValue139);
                     break joinrecoveredValue138;
                  } else {
                     int recoveredValue143 = (recoveredValue34 < 270.0D ? -1 : recoveredValue34 == 270.0D ? 0 : 1);
                     if (recoveredValue143 > 0) {
                        int recoveredValue144 = (recoveredValue34 > 270.0D ? 1 : recoveredValue34 == 270.0D ? 0 : -1);
                        if (recoveredValue144 < 0) {
                           int recoveredValue145 = com.spire.presentation.packages.sprovja.spr_u25D0__u2444__uFEFF__u2014_((java.util.ArrayList)(recoveredValue22), (java.lang.Object)(recoveredValue134));
                           com.spire.presentation.packages.sprwvn recoveredValue146 = ((com.spire.presentation.packages.sprpeba)(this)).spr_uFE3B_;
                           java.lang.Integer recoveredValue147 = java.lang.Integer.valueOf((int)(recoveredValue35));
                           int recoveredValue148 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue146), (java.lang.Object)(recoveredValue147));
                           recoveredValue184 = (int)(recoveredValue32);
                           break joinrecoveredValue138;
                        } else {
                           double recoveredValue150 = (recoveredValue34 + recoveredValue48);
                           int recoveredValue151 = (recoveredValue150 > 630.0D ? 1 : recoveredValue150 == 630.0D ? 0 : -1);
                           if (recoveredValue151 <= 0) {
                              int recoveredValue152 = com.spire.presentation.packages.sprovja.spr_u25D0__u2444__uFEFF__u2014_((java.util.ArrayList)(recoveredValue22), (java.lang.Object)(recoveredValue134));
                              com.spire.presentation.packages.sprwvn recoveredValue153 = ((com.spire.presentation.packages.sprpeba)(this)).spr_uFE3B_;
                              java.lang.Integer recoveredValue154 = java.lang.Integer.valueOf((int)(recoveredValue35));
                              int recoveredValue155 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue153), (java.lang.Object)(recoveredValue154));
                              recoveredValue184 = (int)(recoveredValue32);
                              break joinrecoveredValue138;
                           } else {
                              int recoveredValue157 = recoveredValue32 + (1);
                              ((java.util.ArrayList)(recoveredValue22)).add((int)(recoveredValue157), (java.lang.Object)(recoveredValue134));
                              com.spire.presentation.packages.sprwvn recoveredValue158 = ((com.spire.presentation.packages.sprpeba)(this)).spr_uFE3B_;
                              java.lang.Integer recoveredValue159 = java.lang.Integer.valueOf((int)(recoveredValue35));
                              ((com.spire.presentation.packages.sprwvn)(recoveredValue158)).add((int)(recoveredValue157), (java.lang.Object)(recoveredValue159));
                              recoveredValue184 = (int)(recoveredValue157);
                              break joinrecoveredValue138;
                           }
                        }
                     } else {
                        double recoveredValue161 = (recoveredValue34 + recoveredValue48);
                        int recoveredValue162 = (recoveredValue161 > 270.0D ? 1 : recoveredValue161 == 270.0D ? 0 : -1);
                        if (recoveredValue162 > 0) {
                           int recoveredValue163 = recoveredValue32 + (1);
                           ((java.util.ArrayList)(recoveredValue22)).add((int)(recoveredValue163), (java.lang.Object)(recoveredValue134));
                           com.spire.presentation.packages.sprwvn recoveredValue164 = ((com.spire.presentation.packages.sprpeba)(this)).spr_uFE3B_;
                           java.lang.Integer recoveredValue165 = java.lang.Integer.valueOf((int)(recoveredValue35));
                           ((com.spire.presentation.packages.sprwvn)(recoveredValue164)).add((int)(recoveredValue163), (java.lang.Object)(recoveredValue165));
                           recoveredValue184 = (int)(recoveredValue163);
                           break joinrecoveredValue138;
                        } else {
                           int recoveredValue167 = (recoveredValue34 > 270.0D ? 1 : recoveredValue34 == 270.0D ? 0 : -1);
                           if (recoveredValue167 < 0) {
                              int recoveredValue168 = com.spire.presentation.packages.sprovja.spr_u25D0__u2444__uFEFF__u2014_((java.util.ArrayList)(recoveredValue22), (java.lang.Object)(recoveredValue134));
                              com.spire.presentation.packages.sprwvn recoveredValue169 = ((com.spire.presentation.packages.sprpeba)(this)).spr_uFE3B_;
                              java.lang.Integer recoveredValue170 = java.lang.Integer.valueOf((int)(recoveredValue35));
                              int recoveredValue171 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue169), (java.lang.Object)(recoveredValue170));
                              recoveredValue184 = (int)(recoveredValue32);
                              break joinrecoveredValue138;
                           } else {
                              double recoveredValue173 = (recoveredValue34 + recoveredValue48);
                              int recoveredValue174 = (recoveredValue173 > 630.0D ? 1 : recoveredValue173 == 630.0D ? 0 : -1);
                              if (recoveredValue174 <= 0) {
                                 int recoveredValue175 = com.spire.presentation.packages.sprovja.spr_u25D0__u2444__uFEFF__u2014_((java.util.ArrayList)(recoveredValue22), (java.lang.Object)(recoveredValue134));
                                 com.spire.presentation.packages.sprwvn recoveredValue176 = ((com.spire.presentation.packages.sprpeba)(this)).spr_uFE3B_;
                                 java.lang.Integer recoveredValue177 = java.lang.Integer.valueOf((int)(recoveredValue35));
                                 int recoveredValue178 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue176), (java.lang.Object)(recoveredValue177));
                                 recoveredValue184 = (int)(recoveredValue32);
                                 break joinrecoveredValue138;
                              } else {
                                 int recoveredValue180 = recoveredValue32 + (1);
                                 ((java.util.ArrayList)(recoveredValue22)).add((int)(recoveredValue180), (java.lang.Object)(recoveredValue134));
                                 com.spire.presentation.packages.sprwvn recoveredValue181 = ((com.spire.presentation.packages.sprpeba)(this)).spr_uFE3B_;
                                 java.lang.Integer recoveredValue182 = java.lang.Integer.valueOf((int)(recoveredValue35));
                                 ((com.spire.presentation.packages.sprwvn)(recoveredValue181)).add((int)(recoveredValue180), (java.lang.Object)(recoveredValue182));
                                 recoveredValue184 = (int)(recoveredValue180);
                                 break joinrecoveredValue138;
                              }
                           }
                        }
                     }
                  }
                  }
                  int recoveredValue189;
                  joinrecoveredValue185: {
            if (recoveredValue33 >= recoveredValue17) {
                     recoveredValue189 = (int)(recoveredValue33);
                     break joinrecoveredValue185;
                  } else {
                     int recoveredValue187 = recoveredValue33 + (1);
                     recoveredValue189 = (int)(recoveredValue187);
                     break joinrecoveredValue185;
                  }
                  }
                  int recoveredValue190 = recoveredValue31 + (1);
                  com.spire.presentation.packages.sprmqja[] recoveredValue191 = ((com.spire.presentation.packages.sprpeba)(this)).spr_u203B_;
                  int recoveredValue192 = recoveredValue191.length;
                  int recoveredValue197;
                  joinrecoveredValue193: {
            if (recoveredValue190 < recoveredValue192) {
                     recoveredValue197 = (int)(recoveredValue190);
                     break joinrecoveredValue193;
                  } else {
                     int recoveredValue195 = 0;
                     recoveredValue197 = (int)(recoveredValue195);
                     break joinrecoveredValue193;
                  }
                  }
                  double recoveredValue198 = (recoveredValue34 + recoveredValue48);
                  double recoveredValue199 = recoveredValue198;
                  int recoveredValue200 = (recoveredValue198 > 360.0D ? 1 : recoveredValue198 == 360.0D ? 0 : -1);
                  double recoveredValue206;
                  joinrecoveredValue201: {
            if (recoveredValue200 <= 0) {
                     recoveredValue206 = (double)(recoveredValue199);
                     break joinrecoveredValue201;
                  } else {
                     double recoveredValue203 = (recoveredValue199 - 360.0D);
                     double recoveredValue204 = recoveredValue203;
                     recoveredValue206 = (double)(recoveredValue204);
                     break joinrecoveredValue201;
                  }
                  }
                  int recoveredValue207 = recoveredValue35 + (1);
                  int recoveredValue208 = (int)(recoveredValue197);
                  int recoveredValue209 = (int)(recoveredValue184);
                  int recoveredValue210 = (int)(recoveredValue189);
                  double recoveredValue211 = (double)(recoveredValue206);
                  int recoveredValue212 = (int)(recoveredValue207);
                  int recoveredValue213 = (int)(recoveredValue207);
                  recoveredValue31 = recoveredValue208;
                  recoveredValue32 = recoveredValue209;
                  recoveredValue33 = recoveredValue210;
                  recoveredValue34 = recoveredValue211;
                  recoveredValue35 = recoveredValue212;
                  recoveredValue36 = recoveredValue213;
                  continue looprecoveredValue37;
               }
            }
         } else {
            double recoveredValue214 = recoveredValue2[recoveredValue7];
            double recoveredValue215 = recoveredValue214;
            int recoveredValue216 = recoveredValue7 + (1);
            double recoveredValue217 = (recoveredValue6 + recoveredValue215);
            double recoveredValue218 = recoveredValue217;
            double recoveredValue219 = (double)(recoveredValue218);
            int recoveredValue220 = (int)(recoveredValue216);
            int recoveredValue221 = (int)(recoveredValue216);
            recoveredValue6 = recoveredValue219;
            recoveredValue7 = recoveredValue220;
            recoveredValue8 = recoveredValue221;
            continue looprecoveredValue9;
         }
      }
   }

   public void spr_u2514__u253F_/* $VF was: spr└┿ */(float f) {
      this.spr_u201C_ = f;
   }

   public void spr_u2102__u322F__u20E0_/* $VF was: sprℂ㈯⃠ */(float f) {
      this.spr_u2021_ = f;
   }

   public void spr_u233E__u322B__u20E1_/* $VF was: spr⌾㈫⃡ */(sprmqja[] asprmqja) {
      this.spr_u203B_ = asprmqja;
   }

   public void spr_u25A0__u253F_/* $VF was: spr■┿ */(float f) {
      this.spr_u2018_ = f;
   }

   public void spr_u250F__u322B__u20E1_/* $VF was: spr┏㈫⃡ */(sprxaa sprxaa) {
      sprqzaa[] a = this.spr_u2013_;
      int i = this.spr_u2013_.length;

      int ax;
      for (int k = ax = 0; k < i; k = ax) {
         a[ax++].spr_u2508__u322B__u20E1_/* $VF was: spr┈㈫⃡ */(sprxaa);
      }
   }

   public sprpeba(sprgeja sprgeja, double[] adouble, float f) {
      this(sprgeja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), sprgeja.spr_u3181_(), sprgeja.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), sprgeja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */(), adouble, f);
   }

   public float spr_u250E__u250A_/* $VF was: spr┎┊ */() {
      return this.spr_u201C_;
   }

   public float spr_u2518__u250A_/* $VF was: spr┘┊ */() {
      return this.spr_u201C_ + this.spr_u00AE_;
   }

   public float spr_u258D__u322F__u20E0_/* $VF was: spr▍㈯⃠ */() {
      float f = 0.0F;

      int a;
      for (int j = a = 0; j < this.spr_u2022_.length && a < this.spr_uFEFF__u2014_.length; j = ++a) {
         if (this.spr_u2022_[a] > f) {
            f = this.spr_u2022_[a];
         }
      }

      return f;
   }

   public void spr_u2103__u322F__u20E0_/* $VF was: spr℃㈯⃠ */(sprxaa sprxaa) {
      sprqzaa[] a = this.spr_u2013_;
      int i = this.spr_u2013_.length;

      int ax;
      for (int k = ax = 0; k < i; k = ax) {
         a[ax++].spr_u258A__u322B__u20E1_/* $VF was: spr▊㈫⃡ */(sprxaa);
      }
   }

   public float spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() {
      return this.spr_u2018_;
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void spr_u2519__u322B__u20E1_/* $VF was: spr┙㈫⃡ */(sprxaa sprxaa) throws CloneNotSupportedException {
      sprvjja a = new sprvjja();
      a.spr_u251F__u251B_/* $VF was: spr┟┛ */(1);
      a.spr_u2122__u232E__uFEFF__u2014_/* $VF was: spr™⌮﻿— */(1);
      sprlmba sprlmba = this.spr_u00B6_.spr_u252C__u2103_/* $VF was: spr┬℃ */();
      double ax = 0.0;
      double[] axx = this.spr_uFEFF__u2014_;
      int i = this.spr_uFEFF__u2014_.length;

      int axxx;
      for (int j2 = axxx = 0; j2 < i; j2 = axxx) {
         double d1 = axx[axxx];
         axxx++;
         ax += d1;
      }

      double d3 = this.spr_u00B6_.spr_u2530__u00A7_/* $VF was: spr┰§ */().spr_u25D1__u00A7_/* $VF was: spr◑§ */() - 90.0F;
      double d4 = 0.0;
      sprwvn sprwvn = new sprwvn();

      try {
         sprqzaa[] axxxx = this.spr_u2013_;
         int k = this.spr_u2013_.length;

         int axxxxx;
         for (int l1 = axxxxx = 0; l1 < k; l1 = ++axxxxx) {
            sprqzaa axxxxxx;
            if ((axxxxxx = axxxx[axxxxx]) != null && axxxxxx.spr_u2523__u00AC_/* $VF was: spr┣¬ */().length() >= 1) {
               sprloba axxxxxxx;
               sprloba sprlobax = axxxxxxx = axxxxxx.spr_u21A1__u322B__u20E1_/* $VF was: spr↡㈫⃡ */();
               sprqrba axxxxxxxx = sprlobax.spr_u21AE__u322B__u20E1_/* $VF was: spr↮㈫⃡ */().spr_u2530__u00A7_/* $VF was: spr┰§ */();
               sprctba axxxxxxxxx;
               if ((axxxxxxxxx = sprlobax.spr_u251E__u2109_/* $VF was: spr┞℉ */()).spr_u253F__u2026_/* $VF was: spr┿… */()) {
                  double d2;
                  double d5;
                  sprctba sprctbax;
                  if (ax == 0.0) {
                     d2 = 0.01;
                     d5 = 0.0;
                     sprctbax = axxxxxxxxx;
                  } else {
                     d2 = Math.abs(axxxxxxx.spr_u215F__u2026_/* $VF was: spr⅟… */()) / ax;
                     d5 = Math.abs(axxxxxxx.spr_u215F__u2026_/* $VF was: spr⅟… */()) / ax * 360.0;
                     sprctbax = axxxxxxxxx;
                  }

                  float f;
                  sprlmba sprlmbax;
                  if (sprctbax.spr_u2503__u2109_/* $VF was: spr┃℉ */().spr_u251C__u2109_/* $VF was: spr├℉ */().spr_u2557__u00AC_/* $VF was: spr╗¬ */()) {
                     f = sprlmba.spr_u222B__u00AC_/* $VF was: spr∫¬ */() * 0.195F;
                     sprlmbax = sprlmba;
                  } else {
                     f = sprlmba.spr_u222B__u00AC_/* $VF was: spr∫¬ */() * 0.2F;
                     sprlmbax = sprlmba;
                  }

                  float f1 = sprlmbax.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */();
                  sprphja sprphja = sprmfba.spr_u2535__u2102_/* $VF was: spr┵ℂ */(
                     sprxaa,
                     sprlmba.spr_u2026__u3004_/* $VF was: spr…〄 */(),
                     axxxxxxxx.spr_u250D__uFEFF__u2014_/* $VF was: spr┍﻿— */(),
                     axxxxxxx.spr_u250D__uFEFF__u2014_/* $VF was: spr┍﻿— */(),
                     d2,
                     f,
                     f1,
                     0.0
                  );
                  if (axxxxxxxxx.spr_u233C__u2018_/* $VF was: spr⌼‘ */() != null
                     && axxxxxxxxx.spr_u233C__u2018_/* $VF was: spr⌼‘ */().get("width") > 0.0F
                     && axxxxxxxxx.spr_u233C__u2018_/* $VF was: spr⌼‘ */().get("height") > 0.0F) {
                     sprphja = new sprphja(
                        sprlmba.spr_u222B__u00AC_/* $VF was: spr∫¬ */() * axxxxxxxxx.spr_u233C__u2018_/* $VF was: spr⌼‘ */().get("width"),
                        sprlmba.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() * axxxxxxxxx.spr_u233C__u2018_/* $VF was: spr⌼‘ */().get("height")
                     );
                  }

                  sprgeja sprgeja = com.spire.presentation.packages.sprgeja.spr_u2031_;
                  float f2 = 0.0F;
                  sprsuja sprsuja = com.spire.presentation.packages.sprsuja.spr_u2518__u25A0_/* $VF was: spr┘■ */();
                  int i1 = 0;
                  sprdjba axxxxxxxxxx;
                  if ((axxxxxxxxxx = axxxxxxxxx.spr_u258B__u2026_/* $VF was: spr▋… */()).spr_u2540_/* $VF was: spr╀ */() == -1
                     && (
                        axxxxxxxxx.spr_u2540__u00A7_/* $VF was: spr╀§ */().spr_u2534__u2026_/* $VF was: spr┴… */().spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() != 0
                           || axxxxxxxxx.spr_u2540__u00A7_/* $VF was: spr╀§ */().spr_u2534__u2026_/* $VF was: spr┴… */().spr_u3181_() != 0
                     )) {
                     axxxxxxxxxx = sprdjba.spr_u2020_;
                  }

                  while (i1 == 0) {
                     switch (sprmdba.spr_u2031_[axxxxxxxxxx.ordinal()]) {
                        case 1:

                           float[] afloat10 = new float[1];
                           boolean flag4 = true;
                           afloat10[0] = f2;
                           float[] afloat3 = afloat10;
                           sprsuja = axxxxxx.spr_u2243__u322B__u20E1_/* $VF was: spr≃㈫⃡ */(0.25F, afloat3);
                           f2 = afloat3[0];
                           sprsuja.spr_u25A0__u253F_/* $VF was: spr■┿ */(sprsuja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() - sprphja.spr_u222B__u00AC_/* $VF was: spr∫¬ */() / 2.0F);
                           sprsuja.spr_u2514__u253F_/* $VF was: spr└┿ */(sprsuja.spr_u3181_() - sprphja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() / 2.0F);
                           i1 = 1;
                           break;
                        case 2:
                           float f3 = 0.485F;
                           float[] afloat9 = new float[1];
                           boolean flag3 = true;
                           afloat9[0] = f2;
                           float[] afloat5 = afloat9;
                           sprsuja = axxxxxx.spr_u2243__u322B__u20E1_/* $VF was: spr≃㈫⃡ */(f3, afloat5);
                           f2 = afloat5[0];
                           sprsuja[] asprsuja7 = new sprsuja[1];
                           flag3 = true;
                           asprsuja7[0] = sprsuja;
                           sprsuja[] asprsuja2 = asprsuja7;
                           this.spr_u25A5__u322B__u20E1_/* $VF was: spr▥㈫⃡ */(axxxxxx, asprsuja2, f2, sprphja);
                           sprsuja = asprsuja7[0];
                           i1 = 1;
                           break;
                        case 3:
                           float[] afloat8 = new float[1];
                           boolean flag2 = true;
                           afloat8[0] = f2;
                           float[] afloat4 = afloat8;
                           sprsuja = axxxxxx.spr_u2243__u322B__u20E1_/* $VF was: spr≃㈫⃡ */(0.5F, afloat4);
                           f2 = afloat4[0];
                           sprsuja[] asprsuja6 = new sprsuja[1];
                           flag2 = true;
                           asprsuja6[0] = sprsuja;
                           sprsuja[] asprsuja1 = asprsuja6;
                           this.spr_u00AE__u322B__u20E1_/* $VF was: spr®㈫⃡ */(axxxxxx, asprsuja1, f2, sprphja);
                           sprsuja = asprsuja6[0];
                           i1 = 1;
                           break;
                        case 4:
                           float[] afloat7 = new float[1];
                           boolean flag1 = true;
                           afloat7[0] = f2;
                           float[] afloat = afloat7;
                           sprsuja = axxxxxx.spr_u2243__u322B__u20E1_/* $VF was: spr≃㈫⃡ */(0.5F, afloat);
                           f2 = afloat[0];
                           sprsuja[] asprsuja5 = new sprsuja[1];
                           flag1 = true;
                           asprsuja5[0] = sprsuja;
                           sprsuja[] asprsuja = asprsuja5;
                           this.spr_u00AE__u322B__u20E1_/* $VF was: spr®㈫⃡ */(axxxxxx, asprsuja, f2, sprphja);
                           sprsuja = asprsuja5[0];
                           sprgeja sprgejax = new sprgeja(
                              sprtkba.spr_uFE34__u322B__u20E1_/* $VF was: spr︴㈫⃡ */(sprsuja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */()),
                              sprtkba.spr_uFE34__u322B__u20E1_/* $VF was: spr︴㈫⃡ */(sprsuja.spr_u3181_()),
                              sprtkba.spr_uFE34__u322B__u20E1_/* $VF was: spr︴㈫⃡ */(sprphja.spr_u222B__u00AC_/* $VF was: spr∫¬ */()),
                              sprtkba.spr_uFE34__u322B__u20E1_/* $VF was: spr︴㈫⃡ */(sprphja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */())
                           );
                           sprgeja[] asprgeja2 = new sprgeja[1];
                           flag1 = true;
                           asprgeja2[0] = sprgejax;
                           sprgeja[] asprgeja1 = asprgeja2;
                           sprlmba.spr_u2582__u3004_/* $VF was: spr▂〄 */(asprgeja1);
                           sprgeja sprgejaxx = asprgeja1[0];
                           axxxxxxxxx.spr_u2503__u2109_/* $VF was: spr┃℉ */().spr_u00AE_ = sprtkba.spr_u2585__u322F__u20E0_/* $VF was: spr▅㈯⃠ */(sprpeja.spr_u252C__u232E__uFEFF__u2014_/* $VF was: spr┬⌮﻿— */(sprgejaxx));
                           axxxxxxxxx.spr_u2503__u2109_/* $VF was: spr┃℉ */().spr_u258A__u3004_/* $VF was: spr▊〄 */();
                           sprsuja = new sprsuja(
                              axxxxxxxxx.spr_u2503__u2109_/* $VF was: spr┃℉ */().spr_uFE3C_.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), axxxxxxxxx.spr_u2503__u2109_/* $VF was: spr┃℉ */().spr_uFE3C_.spr_u3181_()
                           );
                           i1 = 1;
                           break;
                        default:
                           float f4 = 0.47F;
                           float[] afloat6 = new float[1];
                           boolean flag7 = true;
                           afloat6[0] = f2;
                           float[] afloat1 = afloat6;
                           sprsuja = axxxxxx.spr_u2243__u322B__u20E1_/* $VF was: spr≃㈫⃡ */(f4, afloat1);
                           f2 = afloat1[0];
                           sprsuja[] asprsuja4 = new sprsuja[1];
                           flag7 = true;
                           asprsuja4[0] = sprsuja;
                           sprsuja[] asprsuja3 = asprsuja4;
                           this.spr_u25A5__u322B__u20E1_/* $VF was: spr▥㈫⃡ */(axxxxxx, asprsuja3, f2, sprphja);
                           sprsuja = asprsuja4[0];
                           if (this.spr_u258F__u322B__u20E1_/* $VF was: spr▏㈫⃡ */(sprxaa, axxxxxx, new sprgeja(sprsuja, sprphja))) {
                              i1 = 1;
                           } else {
                              sprsuja axxxxxxxxxxx;
                              if ((axxxxxxxxxxx = this.spr_u2579__u322B__u20E1_/* $VF was: spr╹㈫⃡ */(sprxaa, axxxxxx, sprphja, f2)).spr_u250A__u2013_/* $VF was: spr┊– */()) {
                                 i1 = 0;
                                 axxxxxxxxxx = sprdjba.spr_u203C_;
                              } else {
                                 sprsuja = axxxxxxxxxxx;
                                 i1 = 1;
                              }
                           }
                     }
                  }

                  sprgeja = new sprgeja(sprsuja, sprphja);
                  axxxxxx.spr_u21A1__u322B__u20E1_/* $VF was: spr↡㈫⃡ */()
                     .spr_u252A__u00B6_/* $VF was: spr┪¶ */()
                     .spr_u2540__u00A7_/* $VF was: spr╀§ */()
                     .spr_u257E__u2026_/* $VF was: spr╾… */(
                        new sprpeja(
                           (int)sprgeja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(),
                           (int)sprgeja.spr_u3181_(),
                           (int)sprgeja.spr_u222B__u00AC_/* $VF was: spr∫¬ */(),
                           (int)sprgeja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */()
                        )
                     );
                  sprgeja[] asprgeja3 = new sprgeja[1];
                  boolean flag5 = true;
                  asprgeja3[0] = sprgeja;
                  sprgeja[] asprgeja = asprgeja3;
                  sprlmba.spr_u2582__u3004_/* $VF was: spr▂〄 */(asprgeja);
                  sprgeja = asprgeja[0];
                  sprveca sprveca = new sprveca(sprgeja, sprgeja.spr_u2122__u2339__uFEFF__u2014_/* $VF was: spr™⌹﻿— */(sprlmba.spr_u25CD__u3004_/* $VF was: spr◍〄 */().spr_uFE3C_), d3, d5, true);
                  sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(sprwvn, sprveca);
                  d3 += d5;
               }
            }
         }

         sprtyo sprtyo = new sprtyo();

         for (int i2 = k = 0; i2 < this.spr_u2013_.length; i2 = ++k) {
            sprqzaa sprqzaa;
            if ((sprqzaa = this.spr_u2013_[k]) != null && sprqzaa.spr_u2523__u00AC_/* $VF was: spr┣¬ */().length() >= 1) {
               sprctba sprctba = sprqzaa.spr_u21A1__u322B__u20E1_/* $VF was: spr↡㈫⃡ */().spr_u251E__u2109_/* $VF was: spr┞℉ */();
               new sprpeja();
               if (sprctba.spr_u258B__u2026_/* $VF was: spr▋… */() == sprdjba.spr_u201D_) {
                  sprpeja sprpeja = sprtkba.spr_u2585__u322F__u20E0_/* $VF was: spr▅㈯⃠ */(sprctba.spr_u2540__u00A7_/* $VF was: spr╀§ */().spr_u2534__u2026_/* $VF was: spr┴… */());
                  sprtyo.spr_u2545__u00AC_/* $VF was: spr╅¬ */(k, sprpeja);
               }
            }
         }

         sprwcca.spr_u252D__u3020_/* $VF was: spr┭〠 */(sprwvn);

         for (int j1 = 0; j1 < this.spr_u2013_.length; j1++) {
            sprqzaa sprqzaa = this.spr_u2013_[j1];
            float f5 = 0.0F;
            if (sprqzaa != null && sprqzaa.spr_u2523__u00AC_/* $VF was: spr┣¬ */().length() >= 1) {
               sprloba sprlobaxx;
               sprloba sprlobax = sprlobaxx = sprqzaa.spr_u21A1__u322B__u20E1_/* $VF was: spr↡㈫⃡ */();
               sprqrba sprqrba = sprlobax.spr_u21AE__u322B__u20E1_/* $VF was: spr↮㈫⃡ */().spr_u2530__u00A7_/* $VF was: spr┰§ */();
               sprctba sprctba;
               if ((sprctba = sprlobax.spr_u251E__u2109_/* $VF was: spr┞℉ */()).spr_u253F__u2026_/* $VF was: spr┿… */()) {
                  double d6;
                  if (ax == 0.0) {
                     d6 = 0.01;
                  } else {
                     d6 = Math.abs(sprlobaxx.spr_u215F__u2026_/* $VF was: spr⅟… */()) / ax;
                  }

                  sprgeja sprgeja = new sprgeja(
                     sprgvja.spr_u2580__u2339__uFEFF__u2014_/* $VF was: spr▀⌹﻿— */(
                        sprqzaa.spr_u21A1__u322B__u20E1_/* $VF was: spr↡㈫⃡ */()
                           .spr_u252A__u00B6_/* $VF was: spr┪¶ */()
                           .spr_u2540__u00A7_/* $VF was: spr╀§ */()
                           .spr_u2534__u2026_/* $VF was: spr┴… */()
                           .spr_u2528__u2502_/* $VF was: spr┨│ */()
                     ),
                     sprtkba.spr_u25A9__u322B__u20E1_/* $VF was: spr▩㈫⃡ */(
                        sprqzaa.spr_u21A1__u322B__u20E1_/* $VF was: spr↡㈫⃡ */()
                           .spr_u252A__u00B6_/* $VF was: spr┪¶ */()
                           .spr_u2540__u00A7_/* $VF was: spr╀§ */()
                           .spr_u2534__u2026_/* $VF was: spr┴… */()
                           .spr_u252F__u2013_/* $VF was: spr┯– */()
                     )
                  );
                  int k1 = 0;
                  sprveca sprveca;
                  if (j1 < sprwvn.size()
                     && sprwvn.get(j1) != null
                     && (sprveca = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(sprwvn.get(j1), sprveca.class)) != null
                     && sprveca.spr_u252A__u3020_/* $VF was: spr┪〠 */()) {
                     boolean flag = true;
                     sprgeja = sprveca.spr_u222D__u3020_/* $VF was: spr∭〠 */();
                     if (sprctba.spr_u258B__u2026_/* $VF was: spr▋… */() == sprdjba.spr_u201D_ && sprtyo.size() > 0) {
                        sprgeja = new sprgeja(
                           sprgvja.spr_u2580__u2339__uFEFF__u2014_/* $VF was: spr▀⌹﻿— */(((sprpeja)sprtyo.spr_u2447__u00A9_/* $VF was: spr⑇© */(j1)).spr_u2528__u2502_/* $VF was: spr┨│ */()),
                           sprtkba.spr_u25A9__u322B__u20E1_/* $VF was: spr▩㈫⃡ */(((sprpeja)sprtyo.spr_u2447__u00A9_/* $VF was: spr⑇© */(j1)).spr_u252F__u2013_/* $VF was: spr┯– */())
                        );
                     }
                  }

                  sprmfba.spr_u257D__u2102_/* $VF was: spr╽ℂ */(
                     sprxaa, sprlmba, sprqrba.spr_u250D__uFEFF__u2014_/* $VF was: spr┍﻿— */(), sprlobaxx.spr_u250D__uFEFF__u2014_/* $VF was: spr┍﻿— */(), d6, sprgeja, 0.0
                  );
                  if (sprlobaxx.spr_u21AE__u322B__u20E1_/* $VF was: spr↮㈫⃡ */().spr_u2530__u00A7_/* $VF was: spr┰§ */().spr_u254B__u00B6_/* $VF was: spr╋¶ */()
                     && (!sprctba.spr_u2503__u2109_/* $VF was: spr┃℉ */().spr_u2580__u2026_/* $VF was: spr▀… */() || !sprctba.spr_u2503__u2109_/* $VF was: spr┃℉ */().spr_u250B__u2026_/* $VF was: spr┋… */())) {
                     float[] afloat11 = new float[1];
                     boolean flag6 = true;
                     afloat11[0] = f5;
                     float[] afloat2 = afloat11;
                     sprsuja sprsuja = sprqzaa.spr_u2243__u322B__u20E1_/* $VF was: spr≃㈫⃡ */(0.5F, afloat2);
                     if ((f5 = afloat2[0]) >= 0.0F && f5 <= 180.0F) {
                        sprsuja.spr_u2514__u253F_/* $VF was: spr└┿ */(sprsuja.spr_u3181_() + sprqzaa.spr_u2021__u322B__u20E1_/* $VF was: spr‡㈫⃡ */());
                     }

                     this.spr_u215E__u322F__u20E0_/* $VF was: spr⅞㈯⃠ */(
                        sprxaa, sprqzaa, sprlobaxx.spr_u21AE__u322B__u20E1_/* $VF was: spr↮㈫⃡ */().spr_u2530__u00A7_/* $VF was: spr┰§ */().spr_u2546__u2109_/* $VF was: spr╆℉ */(), sprgeja, sprsuja
                     );
                  }
               }
            }
         }
      } finally {
         ;
      }
   }

   public void spr_u252D__u322F__u20E0_/* $VF was: spr┭㈯⃠ */(sprxkba sprxkba) {
      this.spr_u2026_ = sprxkba;
   }

   public sprqzaa[] spr_u2121__u322F__u20E0_/* $VF was: spr℡㈯⃠ */() {
      return this.spr_u2013_;
   }

   @Override
   public void finalize() {
      this.spr_u257A__u2502_/* $VF was: spr╺│ */(false);
   }

   public sprphja spr_u253C__u322B__u20E1_/* $VF was: spr┼㈫⃡ */(float f, float f1) {
      if (f1 == 0.0F) {
         return sprphja.spr_u2031_;
      }

      float a = (float)(this.spr_u252E__u322B__u20E1_/* $VF was: spr┮㈫⃡ */().spr_u222B__u00AC_/* $VF was: spr∫¬ */() * f1 / 2.0F * Math.cos(f * Math.PI / 180.0));
      float f3 = (float)(this.spr_u252E__u322B__u20E1_/* $VF was: spr┮㈫⃡ */().spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() * f1 / 2.0F * Math.sin(f * Math.PI / 180.0));
      return new sprphja(a, f3);
   }

   public int spr_u252B__u322B__u20E1_/* $VF was: spr┫㈫⃡ */(sprsuja sprsuja) {
      int a;
      for (int k2 = a = 0; k2 < this.spr_u2013_.length; k2 = ++a) {
         sprqzaa ax;
         if ((ax = this.spr_u2013_[a]).spr_u2154__u322F__u20E0_/* $VF was: spr⅔㈯⃠ */(sprsuja)) {
            return (Integer)this.spr_uFE3B_.get(a);
         }
      }

      sprwvn sprwvn;
      (sprwvn = new sprwvn()).spr_u2512__u2510_/* $VF was: spr┒┐ */(this.spr_u2013_);
      sprqzaa[] asprqzaa1;
      if ((asprqzaa1 = this.spr_u2013_[0].spr_u2103__u322B__u20E1_/* $VF was: spr℃㈫⃡ */(270.0F)).length > 1) {
         sprwvn.set(0, asprqzaa1[1]);
         if (asprqzaa1[0].spr_u2533__u250B_/* $VF was: spr┳┋ */() > 0.0F) {
            sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(sprwvn, asprqzaa1[0]);
         }
      }

      sprqzaa[] asprqzaa = (sprqzaa[])sprovja.spr_u2509__u2444__uFEFF__u2014_/* $VF was: spr┉⑄﻿— */((ArrayList)sprwvn.spr_u233C__u2510_/* $VF was: spr⌼┐ */(sprwvn), sprqzaa.class);
      int j = -1;
      int k = 0;
      int l = asprqzaa.length - 1;

      while (k <= l) {
         sprqzaa sprqzaa = asprqzaa[l];
         float ax = 270.0F - sprqzaa.spr_u00A9__u250B_/* $VF was: spr©┋ */();
         sprqzaa axx;
         if (((axx = asprqzaa[k]).spr_u2013__u253E_/* $VF was: spr–┾ */() + 90.0F) % 360.0F < ax) {
            if (axx.spr_u25D0__u322F__u20E0_/* $VF was: spr◐㈯⃠ */(sprsuja)) {
               j = k;
            }

            k++;
         } else {
            if (sprqzaa.spr_u25D0__u322F__u20E0_/* $VF was: spr◐㈯⃠ */(sprsuja)) {
               j = l;
            }

            l--;
         }
      }

      int i2;
      label85: {
         if (j < 0) {
            int i1;
            int k1 = i1 = this.spr_u3180__u322B__u20E1_/* $VF was: sprㆀ㈫⃡ */(asprqzaa);
            i2 = k1;

            while (true) {
               if (i2 >= asprqzaa.length) {
                  i2 = j;
                  break;
               }

               sprqzaa sprqzaa;
               if ((sprqzaa = asprqzaa[k1]).spr_u322F__u20E0__u322F__u20E0_/* $VF was: spr㈯⃠㈯⃠ */(sprsuja)) {
                  i2 = j = k1;
                  break;
               }

               i2 = ++k1;
            }

            if (i2 < 0) {
               for (int l1 = k1 = i1; l1 >= 0; l1 = --k1) {
                  sprqzaa sprqzaaxx;
                  if ((sprqzaaxx = asprqzaa[k1]).spr_u222E__u322B__u20E1_/* $VF was: spr∮㈫⃡ */(sprsuja)) {
                     i2 = j = k1;
                     break label85;
                  }
               }
            }
         }

         i2 = j;
      }

      int j1;
      if (i2 < 0) {
         for (int j2 = j1 = 0; j2 < this.spr_u2013_.length; j2 = ++j1) {
            sprqzaa sprqzaaxxx;
            if ((sprqzaaxxx = this.spr_u2013_[j1]).spr_u2500__u322B__u20E1_/* $VF was: spr─㈫⃡ */(sprsuja)) {
               return (Integer)this.spr_uFE3B_.get(j1);
            }
         }
      }

      if (j > -1) {
         j %= this.spr_uFE3B_.size();
         return (Integer)this.spr_uFE3B_.get(j);
      } else {
         return -1;
      }
   }

   public void spr_u2532__u322B__u20E1_/* $VF was: spr┲㈫⃡ */(sprphja sprphja) {
      this.spr_u00A7_ = sprphja.spr_u222B__u00AC_/* $VF was: spr∫¬ */();
      this.spr_u00AE_ = sprphja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */();
   }

   public sprphja spr_u3027__u322F__u20E0_/* $VF was: spr〧㈯⃠ */() {
      float a = this.spr_u258D__u322F__u20E0_/* $VF was: spr▍㈯⃠ */();
      float ax = this.spr_u252E__u322B__u20E1_/* $VF was: spr┮㈫⃡ */().spr_u222B__u00AC_/* $VF was: spr∫¬ */() * a;
      float f2 = this.spr_u252E__u322B__u20E1_/* $VF was: spr┮㈫⃡ */().spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() * a;
      return new sprphja(ax, f2);
   }

   public sprpeba(float f, float f1, float f2, float f3, double[] adouble, sprmqja[] asprmqja, float f4, String[] astring) {
      this(f, f1, f2, f3, adouble, asprmqja, f4);
      this.spr_u2019_ = astring;
   }

   public void spr_u2556__u322B__u20E1_/* $VF was: spr╖㈫⃡ */(double[] adouble) {
      this.spr_uFEFF__u2014_ = adouble;
   }

   public void spr_u2122__u322B__u20E1_/* $VF was: spr™㈫⃡ */(String[] astring) {
      this.spr_u2019_ = astring;
   }

   public void spr_u2553__u322F__u20E0_/* $VF was: spr╓㈯⃠ */(sprcgba sprcgba) {
      this.spr_u2046_ = sprcgba;
   }

   public void spr_u2109__u322F__u20E0_/* $VF was: spr℉㈯⃠ */(sprgeja sprgeja) {
      float a = this.spr_u00A7_ / sprgeja.spr_u222B__u00AC_/* $VF was: spr∫¬ */();
      float ax = this.spr_u00AE_ / sprgeja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */();
      float axx = sprgeja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() - this.spr_u2018_;
      float axxx = sprgeja.spr_u3181_() - this.spr_u201C_;
      sprqzaa[] axxxx = this.spr_u2013_;
      int i = this.spr_u2013_.length;

      int axxxxx;
      for (int k = axxxxx = 0; k < i; k = axxxxx) {
         sprqzaa sprqzaax = axxxx[axxxxx];
         sprqzaa sprqzaax__local904_18 = axxxx[axxxxx];
         float axxxxxx = axxxx[axxxxx].spr_u21C6__u322B__u20E1_/* $VF was: spr⇆㈫⃡ */().spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() - axx;
         float axxxxxxx = sprqzaax__local904_18.spr_u21C6__u322B__u20E1_/* $VF was: spr⇆㈫⃡ */().spr_u3181_() - axxx;
         float axxxxxxxx = sprqzaax__local904_18.spr_u21C6__u322B__u20E1_/* $VF was: spr⇆㈫⃡ */().spr_u222B__u00AC_/* $VF was: spr∫¬ */() * a;
         float axxxxxxxxx = sprqzaax__local904_18.spr_u21C6__u322B__u20E1_/* $VF was: spr⇆㈫⃡ */().spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() * ax;
         float axxxxxxxxxx = sprqzaax__local904_18.spr_u2021__u322B__u20E1_/* $VF was: spr‡㈫⃡ */() * ax;
         axxxxx++;
         sprqzaax__local904_18.spr_u2476__u322B__u20E1_/* $VF was: spr⑶㈫⃡ */(axxxxxx, axxxxxxx, axxxxxxxx, axxxxxxxxx, axxxxxxxxxx);
      }
   }

   public void spr_u215D__u2122_/* $VF was: spr⅝™ */() {
      this.spr_u257A__u2502_/* $VF was: spr╺│ */(true);
   }

   public void spr_u215E__u00A7_/* $VF was: spr⅞§ */(sprhhp sprhhp) {
      this.spr_u2031_ = sprhhp;
   }

   public float spr_u222B__u00AC_/* $VF was: spr∫¬ */() {
      return this.spr_u00A7_;
   }

   public sprpeba(float f, float f1, float f2, float f3, double[] adouble, sprmqja[] asprmqja, float f4) {
      this(f, f1, f2, f3, adouble, f4);
      this.spr_u203B_ = asprmqja;
   }

   public sprpeba(float f, float f1, float f2, float f3, double[] adouble, float f4) {
      this(f, f1, f2, f3, adouble);
      this.spr_u2021_ = f4;
   }

   public void spr_u2504__u322D__u20DF_/* $VF was: spr┄㈭⃟ */(sprmqja sprmqja) {
      this.spr_u201D_ = sprmqja;
   }

   public void spr_u254B__u322F__u20E0_/* $VF was: spr╋㈯⃠ */(float[] afloat) {
      this.spr_u2022_ = afloat;
   }

   public float spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() {
      return this.spr_u00AE_;
   }

   public float spr_u3181_() {
      return this.spr_u201C_;
   }

   public void spr_u21A0__u322B__u20E1_/* $VF was: spr↠㈫⃡ */(boolean i) {
      this.spr_u00A9_ = (boolean)i;
   }

   public void spr_u2339__u00AC_/* $VF was: spr⌹¬ */(float f) {
      this.spr_u00A7_ = f;
   }

   public float spr_u2580__u2509_/* $VF was: spr▀┉ */() {
      return this.spr_u2018_;
   }

   public void spr_u215F__u322F__u20E0_/* $VF was: spr⅟㈯⃠ */(float f) {
      this.spr_u2122_ = f;
   }

   public sprvuba spr_u21AE__u322B__u20E1_/* $VF was: spr↮㈫⃡ */() {
      return this.spr_u00B6_;
   }

   public sprpeba(sprgeja sprgeja, double[] adouble, sprmqja[] asprmqja, float f) {
      this(sprgeja, adouble, f);
      this.spr_u203B_ = asprmqja;
   }

   public float spr_u2109__u2513_/* $VF was: spr℉┓ */() {
      return this.spr_u2018_ + this.spr_u00A7_;
   }

   private /* synthetic */ void spr_u25A5__u322B__u20E1_(sprqzaa slice, sprsuja[] point, float dlAngle, sprphja dataLabelsSize) {
        float f;
        if ((double)dlAngle > 67.5 && (double)dlAngle < 112.5) {
            f = dlAngle;
            point[0].spr_u25A0__u253F_((float)((double)point[0].spr_u2546__uFEFF__u2014_() - (112.5 - (double)dlAngle) * (double)dataLabelsSize.spr_u222B__u00AC_() / 45.0));
        } else if ((double)dlAngle > 247.5 && (double)dlAngle < 292.5) {
            f = dlAngle;
            point[0].spr_u25A0__u253F_((float)((double)point[0].spr_u2546__uFEFF__u2014_() - ((double)dlAngle - 247.5) * (double)dataLabelsSize.spr_u222B__u00AC_() / 45.0));
        } else {
            if ((double)dlAngle <= 67.5 || (double)dlAngle >= 292.5) {
                point[0].spr_u25A0__u253F_(point[0].spr_u2546__uFEFF__u2014_() - dataLabelsSize.spr_u222B__u00AC_());
            }
            f = dlAngle;
        }
        if ((double)f < 22.5) {
            point[0].spr_u2514__u253F_(point[0].spr_u3181_() - dataLabelsSize.spr_u2525__uFEFF__u2014_() / 2.0f - dlAngle * dataLabelsSize.spr_u2525__uFEFF__u2014_() / 45.0f);
            return;
        }
        if ((double)dlAngle > 337.5) {
            point[0].spr_u2514__u253F_(point[0].spr_u3181_() - dataLabelsSize.spr_u2525__uFEFF__u2014_() / 2.0f + (360.0f - dlAngle) * dataLabelsSize.spr_u2525__uFEFF__u2014_() / 45.0f);
            return;
        }
        if ((double)dlAngle > 157.5 && (double)dlAngle < 202.5) {
            point[0].spr_u2514__u253F_((float)((double)point[0].spr_u3181_() - (202.5 - (double)dlAngle) * (double)dataLabelsSize.spr_u2525__uFEFF__u2014_() / 45.0));
            return;
        }
        if ((double)dlAngle <= 157.5 && (double)dlAngle >= 22.5) {
            point[0].spr_u2514__u253F_(point[0].spr_u3181_() - dataLabelsSize.spr_u2525__uFEFF__u2014_());
        }
    }

   private /* synthetic */ void spr_u00AE__u322B__u20E1_(sprqzaa slice, sprsuja[] point, float dlAngle, sprphja dataLabelsSize) {
        float a;
        if ((double)dlAngle > 67.5 && (double)dlAngle < 112.5) {
            point[0].spr_u25A0__u253F_((float)((double)point[0].spr_u2546__uFEFF__u2014_() - ((double)dlAngle - 67.5) * (double)dataLabelsSize.spr_u222B__u00AC_() / 45.0));
        } else if ((double)dlAngle >= 112.5 && (double)dlAngle <= 247.5) {
            point[0].spr_u25A0__u253F_(point[0].spr_u2546__uFEFF__u2014_() - dataLabelsSize.spr_u222B__u00AC_());
        } else if ((double)dlAngle > 247.5 && (double)dlAngle < 292.5) {
            point[0].spr_u25A0__u253F_((float)((double)(point[0].spr_u2546__uFEFF__u2014_() - dataLabelsSize.spr_u222B__u00AC_()) + ((double)dlAngle - 247.5) * (double)dataLabelsSize.spr_u222B__u00AC_() / 45.0));
        }
        boolean a2 = false;
        if (slice.spr_u21A1__u322B__u20E1_().spr_u252A__u00B6_().spr_u258B__u2026_().spr_u2540_() == -1 && (slice.spr_u21A1__u322B__u20E1_().spr_u252A__u00B6_().spr_u2540__u00A7_().spr_u2546__uFEFF__u2014_() != 0 || slice.spr_u21A1__u322B__u20E1_().spr_u252A__u00B6_().spr_u2540__u00A7_().spr_u3181_() != 0)) {
            a2 = true;
        }
        if (dlAngle > 0.0f && dlAngle < 90.0f && a2) {
            a = (float)Math.sin((double)(dlAngle / 180.0f) * Math.PI * 2.0);
            point[0].spr_u25A0__u253F_(point[0].spr_u2546__uFEFF__u2014_() + slice.spr_u2021__u322B__u20E1_() * a);
        }
        if (dlAngle >= 0.0f && dlAngle <= 180.0f) {
            a = (float)Math.sin((double)(dlAngle / 180.0f) * Math.PI);
            if ((double)Math.abs(dlAngle - 90.0f) > 22.5 && a2) {
                point[0].spr_u2514__u253F_(point[0].spr_u3181_() + slice.spr_u2021__u322B__u20E1_() - dataLabelsSize.spr_u2525__uFEFF__u2014_() / 2.0f);
                return;
            }
            point[0].spr_u2514__u253F_(point[0].spr_u3181_() + slice.spr_u2021__u322B__u20E1_());
            return;
        }
        if (dlAngle < 225.0f && dlAngle > 180.0f) {
            point[0].spr_u2514__u253F_(point[0].spr_u3181_() - (dlAngle - 135.0f) * dataLabelsSize.spr_u2525__uFEFF__u2014_() / 90.0f);
            return;
        }
        if (dlAngle >= 225.0f && dlAngle <= 315.0f) {
            point[0].spr_u2514__u253F_(point[0].spr_u3181_() - dataLabelsSize.spr_u2525__uFEFF__u2014_());
            return;
        }
        if (dlAngle > 315.0f && dlAngle <= 360.0f) {
            point[0].spr_u2514__u253F_(point[0].spr_u3181_() - dataLabelsSize.spr_u2525__uFEFF__u2014_() + (dlAngle - 315.0f) * dataLabelsSize.spr_u2525__uFEFF__u2014_() / 90.0f);
        }
    }

   private int spr_u3180__u322B__u20E1_(com.spire.presentation.packages.sprqzaa[] arg0) {
      int recoveredValue0 = 0;
      int recoveredValue1 = (int)(recoveredValue0);
      int recoveredValue2 = (int)(0);
      looprecoveredValue3: while (true) {
         int recoveredValue4 = arg0.length;
         if (recoveredValue2 >= recoveredValue4) {
            return (int)(-1);
         } else {
            com.spire.presentation.packages.sprqzaa recoveredValue5 = arg0[recoveredValue1];
            com.spire.presentation.packages.sprqzaa recoveredValue6 = recoveredValue5;
            float recoveredValue7 = ((com.spire.presentation.packages.sprqzaa)(recoveredValue5)).spr_u00A9__u250B_();
            int recoveredValue8 = (recoveredValue7 < 90.0F ? -1 : recoveredValue7 == 90.0F ? 0 : 1);
            if (recoveredValue8 > 0) {
               float recoveredValue9 = ((com.spire.presentation.packages.sprqzaa)(recoveredValue6)).spr_u00A9__u250B_();
               float recoveredValue10 = ((com.spire.presentation.packages.sprqzaa)(recoveredValue6)).spr_u2533__u250B_();
               float recoveredValue11 = (recoveredValue9 + recoveredValue10);
               int recoveredValue12 = (recoveredValue11 > 360.0F ? 1 : recoveredValue11 == 360.0F ? 0 : -1);
               if (recoveredValue12 <= 0) {
                  int recoveredValue13 = recoveredValue1 + (1);
                  int recoveredValue14 = (int)(recoveredValue13);
                  int recoveredValue15 = (int)(recoveredValue13);
                  recoveredValue1 = recoveredValue14;
                  recoveredValue2 = recoveredValue15;
                  continue looprecoveredValue3;
               } else {
                  float recoveredValue16 = ((com.spire.presentation.packages.sprqzaa)(recoveredValue6)).spr_u00A9__u250B_();
                  int recoveredValue17 = (recoveredValue16 < 450.0F ? -1 : recoveredValue16 == 450.0F ? 0 : 1);
                  if (recoveredValue17 > 0) {
                     int recoveredValue18 = recoveredValue1 + (1);
                     int recoveredValue19 = (int)(recoveredValue18);
                     int recoveredValue20 = (int)(recoveredValue18);
                     recoveredValue1 = recoveredValue19;
                     recoveredValue2 = recoveredValue20;
                     continue looprecoveredValue3;
                  } else {
                     float recoveredValue21 = ((com.spire.presentation.packages.sprqzaa)(recoveredValue6)).spr_u00A9__u250B_();
                     float recoveredValue22 = ((com.spire.presentation.packages.sprqzaa)(recoveredValue6)).spr_u2533__u250B_();
                     float recoveredValue23 = (recoveredValue21 + recoveredValue22);
                     int recoveredValue24 = (recoveredValue23 > 450.0F ? 1 : recoveredValue23 == 450.0F ? 0 : -1);
                     if (recoveredValue24 < 0) {
                        int recoveredValue25 = recoveredValue1 + (1);
                        int recoveredValue26 = (int)(recoveredValue25);
                        int recoveredValue27 = (int)(recoveredValue25);
                        recoveredValue1 = recoveredValue26;
                        recoveredValue2 = recoveredValue27;
                        continue looprecoveredValue3;
                     } else {
                        return (int)(recoveredValue1);
                     }
                  }
               }
            } else {
               float recoveredValue28 = ((com.spire.presentation.packages.sprqzaa)(recoveredValue6)).spr_u00A9__u250B_();
               float recoveredValue29 = ((com.spire.presentation.packages.sprqzaa)(recoveredValue6)).spr_u2533__u250B_();
               float recoveredValue30 = (recoveredValue28 + recoveredValue29);
               int recoveredValue31 = (recoveredValue30 > 90.0F ? 1 : recoveredValue30 == 90.0F ? 0 : -1);
               if (recoveredValue31 >= 0) {
                  return (int)(recoveredValue1);
               } else {
                  float recoveredValue32 = ((com.spire.presentation.packages.sprqzaa)(recoveredValue6)).spr_u00A9__u250B_();
                  float recoveredValue33 = ((com.spire.presentation.packages.sprqzaa)(recoveredValue6)).spr_u2533__u250B_();
                  float recoveredValue34 = (recoveredValue32 + recoveredValue33);
                  int recoveredValue35 = (recoveredValue34 > 360.0F ? 1 : recoveredValue34 == 360.0F ? 0 : -1);
                  if (recoveredValue35 <= 0) {
                     int recoveredValue36 = recoveredValue1 + (1);
                     int recoveredValue37 = (int)(recoveredValue36);
                     int recoveredValue38 = (int)(recoveredValue36);
                     recoveredValue1 = recoveredValue37;
                     recoveredValue2 = recoveredValue38;
                     continue looprecoveredValue3;
                  } else {
                     float recoveredValue39 = ((com.spire.presentation.packages.sprqzaa)(recoveredValue6)).spr_u00A9__u250B_();
                     int recoveredValue40 = (recoveredValue39 < 450.0F ? -1 : recoveredValue39 == 450.0F ? 0 : 1);
                     if (recoveredValue40 > 0) {
                        int recoveredValue41 = recoveredValue1 + (1);
                        int recoveredValue42 = (int)(recoveredValue41);
                        int recoveredValue43 = (int)(recoveredValue41);
                        recoveredValue1 = recoveredValue42;
                        recoveredValue2 = recoveredValue43;
                        continue looprecoveredValue3;
                     } else {
                        float recoveredValue44 = ((com.spire.presentation.packages.sprqzaa)(recoveredValue6)).spr_u00A9__u250B_();
                        float recoveredValue45 = ((com.spire.presentation.packages.sprqzaa)(recoveredValue6)).spr_u2533__u250B_();
                        float recoveredValue46 = (recoveredValue44 + recoveredValue45);
                        int recoveredValue47 = (recoveredValue46 > 450.0F ? 1 : recoveredValue46 == 450.0F ? 0 : -1);
                        if (recoveredValue47 < 0) {
                           int recoveredValue48 = recoveredValue1 + (1);
                           int recoveredValue49 = (int)(recoveredValue48);
                           int recoveredValue50 = (int)(recoveredValue48);
                           recoveredValue1 = recoveredValue49;
                           recoveredValue2 = recoveredValue50;
                           continue looprecoveredValue3;
                        } else {
                           return (int)(recoveredValue1);
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private boolean spr_u258F__u322B__u20E1_(com.spire.presentation.packages.sprxaa arg0, com.spire.presentation.packages.sprqzaa arg1, com.spire.presentation.packages.sprgeja arg2) {
      com.spire.presentation.packages.sprgeja recoveredValue5 = new com.spire.presentation.packages.sprgeja((float)((((com.spire.presentation.packages.sprgeja)(arg2)).spr_u2546__uFEFF__u2014_())), (float)((((com.spire.presentation.packages.sprgeja)(arg2)).spr_u3181_())), (float)((((com.spire.presentation.packages.sprgeja)(arg2)).spr_u222B__u00AC_())), (float)((((com.spire.presentation.packages.sprgeja)(arg2)).spr_u2525__uFEFF__u2014_())));
      com.spire.presentation.packages.sprgeja recoveredValue6 = recoveredValue5;
      com.spire.presentation.packages.sprdrja recoveredValue8 = new com.spire.presentation.packages.sprdrja();
      com.spire.presentation.packages.sprdrja recoveredValue9 = recoveredValue8;
      com.spire.presentation.packages.sprgeja recoveredValue15 = new com.spire.presentation.packages.sprgeja((float)((((com.spire.presentation.packages.sprpeba)(this)).spr_u2018_)), (float)((((com.spire.presentation.packages.sprpeba)(this)).spr_u201C_)), (float)((((com.spire.presentation.packages.sprpeba)(this)).spr_u00A7_)), (float)((((com.spire.presentation.packages.sprpeba)(this)).spr_u00AE_)));
      ((com.spire.presentation.packages.sprdrja)(recoveredValue9)).spr_u2023__u250A_((com.spire.presentation.packages.sprgeja)(recoveredValue15));
      com.spire.presentation.packages.sprdrja recoveredValue17 = new com.spire.presentation.packages.sprdrja();
      com.spire.presentation.packages.sprdrja recoveredValue18 = recoveredValue17;
      com.spire.presentation.packages.sprgeja recoveredValue19 = ((com.spire.presentation.packages.sprqzaa)(arg1)).spr_u21C6__u322B__u20E1_();
      float recoveredValue20 = ((com.spire.presentation.packages.sprgeja)(recoveredValue19)).spr_u2546__uFEFF__u2014_();
      com.spire.presentation.packages.sprgeja recoveredValue21 = ((com.spire.presentation.packages.sprqzaa)(arg1)).spr_u21C6__u322B__u20E1_();
      float recoveredValue22 = ((com.spire.presentation.packages.sprgeja)(recoveredValue21)).spr_u3181_();
      com.spire.presentation.packages.sprgeja recoveredValue23 = ((com.spire.presentation.packages.sprqzaa)(arg1)).spr_u21C6__u322B__u20E1_();
      float recoveredValue24 = ((com.spire.presentation.packages.sprgeja)(recoveredValue23)).spr_u222B__u00AC_();
      com.spire.presentation.packages.sprgeja recoveredValue25 = ((com.spire.presentation.packages.sprqzaa)(arg1)).spr_u21C6__u322B__u20E1_();
      float recoveredValue26 = ((com.spire.presentation.packages.sprgeja)(recoveredValue25)).spr_u2525__uFEFF__u2014_();
      float recoveredValue27 = ((com.spire.presentation.packages.sprqzaa)(arg1)).spr_u00A9__u250B_();
      float recoveredValue28 = ((com.spire.presentation.packages.sprqzaa)(arg1)).spr_u2533__u250B_();
      ((com.spire.presentation.packages.sprdrja)(recoveredValue17)).spr_u2595__u2515_((float)(recoveredValue20), (float)(recoveredValue22), (float)(recoveredValue24), (float)(recoveredValue26), (float)(recoveredValue27), (float)(recoveredValue28));
      com.spire.presentation.packages.sprhbja recoveredValue30 = new com.spire.presentation.packages.sprhbja((com.spire.presentation.packages.sprdrja)(recoveredValue9));
      com.spire.presentation.packages.sprhbja recoveredValue31 = recoveredValue30;
      ((com.spire.presentation.packages.sprhbja)(recoveredValue31)).spr_u2546__u232D__uFEFF__u2014_((com.spire.presentation.packages.sprdrja)(recoveredValue18));
      com.spire.presentation.packages.sprloba recoveredValue32 = ((com.spire.presentation.packages.sprqzaa)(arg1)).spr_u21A1__u322B__u20E1_();
      com.spire.presentation.packages.sprctba recoveredValue33 = ((com.spire.presentation.packages.sprloba)(recoveredValue32)).spr_u251E__u2109_();
      com.spire.presentation.packages.sprtmba recoveredValue34 = ((com.spire.presentation.packages.sprctba)(recoveredValue33)).spr_u2503__u2109_();
      com.spire.presentation.packages.sprsnba recoveredValue35 = ((com.spire.presentation.packages.sprtmba)(recoveredValue34)).spr_u251C__u2109_();
      com.spire.presentation.packages.sprpbba recoveredValue36 = ((com.spire.presentation.packages.sprsnba)(recoveredValue35)).spr_u2584__u00B6_();
      com.spire.presentation.packages.sprpbba recoveredValue37 = com.spire.presentation.packages.sprpbba.spr_u00B6_;
      if (((java.lang.Object)(recoveredValue36)) == ((java.lang.Object)(recoveredValue37))) {
         int recoveredValue38 = com.spire.presentation.packages.sprilba.spr_u2031_;
         int recoveredValue39 = -(recoveredValue38);
         float recoveredValue40 = (float)(recoveredValue39);
         int recoveredValue41 = com.spire.presentation.packages.sprilba.spr_u2031_;
         int recoveredValue42 = -(recoveredValue41);
         float recoveredValue43 = (float)(recoveredValue42);
         ((com.spire.presentation.packages.sprgeja)(recoveredValue6)).spr_u252D__u2019__uFEFF__u2014_((float)(recoveredValue40), (float)(recoveredValue43));
         ((com.spire.presentation.packages.sprhbja)(recoveredValue31)).spr_u250C__u232D__uFEFF__u2014_((com.spire.presentation.packages.sprgeja)(recoveredValue6));
         com.spire.presentation.packages.sprcaa recoveredValue44 = ((com.spire.presentation.packages.sprxaa)(arg0)).spr_u2501__u00B6_();
         boolean recoveredValue45 = ((com.spire.presentation.packages.sprcaa)(recoveredValue44)).spr_u322E__u20DE__u2122_((com.spire.presentation.packages.sprhbja)(recoveredValue31));
         if ((recoveredValue45 ? 1 : 0) == 0) {
            return ((0 & 1) != 0);
         } else {
            return ((1 & 1) != 0);
         }
      } else {
         com.spire.presentation.packages.sprloba recoveredValue46 = ((com.spire.presentation.packages.sprqzaa)(arg1)).spr_u21A1__u322B__u20E1_();
         com.spire.presentation.packages.sprctba recoveredValue47 = ((com.spire.presentation.packages.sprloba)(recoveredValue46)).spr_u251E__u2109_();
         com.spire.presentation.packages.sprtmba recoveredValue48 = ((com.spire.presentation.packages.sprctba)(recoveredValue47)).spr_u2503__u2109_();
         com.spire.presentation.packages.sprsnba recoveredValue49 = ((com.spire.presentation.packages.sprtmba)(recoveredValue48)).spr_u251C__u2109_();
         com.spire.presentation.packages.sprmqja recoveredValue50 = ((com.spire.presentation.packages.sprsnba)(recoveredValue49)).spr_u224C__u00B6_();
         boolean recoveredValue51 = ((com.spire.presentation.packages.sprmqja)(recoveredValue50)).spr_u250A__u2013_();
         if ((recoveredValue51 ? 1 : 0) == 0) {
            ((com.spire.presentation.packages.sprhbja)(recoveredValue31)).spr_u250C__u232D__uFEFF__u2014_((com.spire.presentation.packages.sprgeja)(recoveredValue6));
            com.spire.presentation.packages.sprcaa recoveredValue52 = ((com.spire.presentation.packages.sprxaa)(arg0)).spr_u2501__u00B6_();
            boolean recoveredValue53 = ((com.spire.presentation.packages.sprcaa)(recoveredValue52)).spr_u322E__u20DE__u2122_((com.spire.presentation.packages.sprhbja)(recoveredValue31));
            if ((recoveredValue53 ? 1 : 0) == 0) {
               return ((0 & 1) != 0);
            } else {
               return ((1 & 1) != 0);
            }
         } else {
            int recoveredValue54 = com.spire.presentation.packages.sprilba.spr_u2031_;
            int recoveredValue55 = -(recoveredValue54);
            float recoveredValue56 = (float)(recoveredValue55);
            int recoveredValue57 = com.spire.presentation.packages.sprilba.spr_u2031_;
            int recoveredValue58 = -(recoveredValue57);
            float recoveredValue59 = (float)(recoveredValue58);
            ((com.spire.presentation.packages.sprgeja)(recoveredValue6)).spr_u252D__u2019__uFEFF__u2014_((float)(recoveredValue56), (float)(recoveredValue59));
            ((com.spire.presentation.packages.sprhbja)(recoveredValue31)).spr_u250C__u232D__uFEFF__u2014_((com.spire.presentation.packages.sprgeja)(recoveredValue6));
            com.spire.presentation.packages.sprcaa recoveredValue60 = ((com.spire.presentation.packages.sprxaa)(arg0)).spr_u2501__u00B6_();
            boolean recoveredValue61 = ((com.spire.presentation.packages.sprcaa)(recoveredValue60)).spr_u322E__u20DE__u2122_((com.spire.presentation.packages.sprhbja)(recoveredValue31));
            if ((recoveredValue61 ? 1 : 0) == 0) {
               return ((0 & 1) != 0);
            } else {
               return ((1 & 1) != 0);
            }
         }
      }
   }

   private com.spire.presentation.packages.sprsuja spr_u2579__u322B__u20E1_(com.spire.presentation.packages.sprxaa arg0, com.spire.presentation.packages.sprqzaa arg1, com.spire.presentation.packages.sprphja arg2, float arg3) {
      float recoveredValue0 = 0.0F;
      float recoveredValue1 = 0.0F;
      float recoveredValue2 = 0.5F;
      int recoveredValue3 = 0;
      int recoveredValue4 = (arg3 < 90.0F ? -1 : arg3 == 90.0F ? 0 : 1);
      if (recoveredValue4 < 0) {
         com.spire.presentation.packages.sprqzaa recoveredValue5 = this.spr_u257E__u322F__u20E0_((com.spire.presentation.packages.sprqzaa)(arg1), (float)(0.0F));
         com.spire.presentation.packages.sprqzaa recoveredValue6 = recoveredValue5;
         int recoveredValue7 = 0;
         float recoveredValue8 = (float)(recoveredValue0);
         float recoveredValue9 = (float)(recoveredValue1);
         int recoveredValue10 = (int)(recoveredValue7);
         com.spire.presentation.packages.sprqzaa recoveredValue11 = (com.spire.presentation.packages.sprqzaa)(recoveredValue6);
         looprecoveredValue12: while (true) {
            float recoveredValue13 = ((com.spire.presentation.packages.sprqzaa)(recoveredValue11)).spr_u2545__u322F__u20E0_();
            float recoveredValue14 = ((com.spire.presentation.packages.sprqzaa)(arg1)).spr_u2545__u322F__u20E0_();
            float recoveredValue15 = ((com.spire.presentation.packages.sprqzaa)(arg1)).spr_u2022__u322B__u20E1_();
            float recoveredValue16 = (recoveredValue15 / 2.0F);
            float recoveredValue17 = (recoveredValue14 + recoveredValue16);
            int recoveredValue18 = (recoveredValue13 < recoveredValue17 ? -1 : recoveredValue13 == recoveredValue17 ? 0 : 1);
            if (recoveredValue18 >= 0) {
               com.spire.presentation.packages.sprqzaa recoveredValue19 = this.spr_u257E__u322F__u20E0_((com.spire.presentation.packages.sprqzaa)(arg1), (float)(0.0F));
               com.spire.presentation.packages.sprqzaa recoveredValue20 = recoveredValue19;
               int recoveredValue21 = 0;
               float recoveredValue22 = (float)(recoveredValue8);
               float recoveredValue23 = (float)(recoveredValue9);
               int recoveredValue24 = (int)(recoveredValue21);
               com.spire.presentation.packages.sprqzaa recoveredValue25 = (com.spire.presentation.packages.sprqzaa)(recoveredValue20);
               looprecoveredValue26: while (true) {
                  float recoveredValue27 = ((com.spire.presentation.packages.sprqzaa)(recoveredValue25)).spr_u2545__u322F__u20E0_();
                  float recoveredValue28 = ((com.spire.presentation.packages.sprqzaa)(arg1)).spr_u2545__u322F__u20E0_();
                  float recoveredValue29 = ((com.spire.presentation.packages.sprqzaa)(arg1)).spr_u2022__u322B__u20E1_();
                  float recoveredValue30 = (recoveredValue29 / 2.0F);
                  float recoveredValue31 = (recoveredValue28 - recoveredValue30);
                  int recoveredValue32 = (recoveredValue27 > recoveredValue31 ? 1 : recoveredValue27 == recoveredValue31 ? 0 : -1);
                  if (recoveredValue32 <= 0) {
                     com.spire.presentation.packages.sprsuja recoveredValue33 = com.spire.presentation.packages.sprsuja.spr_u2518__u25A0_();
                     return (com.spire.presentation.packages.sprsuja)(recoveredValue33);
                  } else {
                     float recoveredValue34 = -(recoveredValue2);
                     com.spire.presentation.packages.sprqzaa recoveredValue35 = this.spr_u257E__u322F__u20E0_((com.spire.presentation.packages.sprqzaa)(recoveredValue25), (float)(recoveredValue34));
                     com.spire.presentation.packages.sprqzaa recoveredValue36 = recoveredValue35;
                     com.spire.presentation.packages.sprgeja recoveredValue37 = this.spr_u00B6__u322B__u20E1_((com.spire.presentation.packages.sprqzaa)(recoveredValue35), (com.spire.presentation.packages.sprphja)(arg2));
                     com.spire.presentation.packages.sprgeja recoveredValue38 = recoveredValue37;
                     float recoveredValue39 = (recoveredValue22 - recoveredValue2);
                     float recoveredValue40 = recoveredValue39;
                     boolean recoveredValue41 = this.spr_u258F__u322B__u20E1_((com.spire.presentation.packages.sprxaa)(arg0), (com.spire.presentation.packages.sprqzaa)(arg1), (com.spire.presentation.packages.sprgeja)(recoveredValue38));
                     if ((recoveredValue41 ? 1 : 0) == 0) {
                        if (recoveredValue24 == 0) {
                           float recoveredValue42 = (float)(recoveredValue40);
                           float recoveredValue43 = (float)(recoveredValue23);
                           int recoveredValue44 = (int)(recoveredValue24);
                           com.spire.presentation.packages.sprqzaa recoveredValue45 = (com.spire.presentation.packages.sprqzaa)(recoveredValue36);
                           recoveredValue22 = recoveredValue42;
                           recoveredValue23 = recoveredValue43;
                           recoveredValue24 = recoveredValue44;
                           recoveredValue25 = recoveredValue45;
                           continue looprecoveredValue26;
                        } else {
                           com.spire.presentation.packages.sprqzaa recoveredValue46 = this.spr_u257E__u322F__u20E0_((com.spire.presentation.packages.sprqzaa)(arg1), (float)(0.0F));
                           com.spire.presentation.packages.sprqzaa recoveredValue47 = recoveredValue46;
                           float recoveredValue48 = (recoveredValue23 / 2.0F);
                           float recoveredValue49 = (recoveredValue40 - recoveredValue48);
                           com.spire.presentation.packages.sprqzaa recoveredValue50 = this.spr_u257E__u322F__u20E0_((com.spire.presentation.packages.sprqzaa)(recoveredValue46), (float)(recoveredValue49));
                           com.spire.presentation.packages.sprqzaa recoveredValue51 = recoveredValue50;
                           com.spire.presentation.packages.sprgeja recoveredValue52 = this.spr_u00B6__u322B__u20E1_((com.spire.presentation.packages.sprqzaa)(recoveredValue50), (com.spire.presentation.packages.sprphja)(arg2));
                           com.spire.presentation.packages.sprgeja recoveredValue53 = recoveredValue52;
                           com.spire.presentation.packages.sprsuja recoveredValue54 = ((com.spire.presentation.packages.sprgeja)(recoveredValue52)).spr_u2528__u2502_();
                           return (com.spire.presentation.packages.sprsuja)(recoveredValue54);
                        }
                     } else {
                        float recoveredValue55 = (recoveredValue23 - recoveredValue2);
                        float recoveredValue56 = recoveredValue55;
                        if (recoveredValue24 != 0) {
                           float recoveredValue57 = (float)(recoveredValue40);
                           float recoveredValue58 = (float)(recoveredValue56);
                           int recoveredValue59 = (int)(recoveredValue24);
                           com.spire.presentation.packages.sprqzaa recoveredValue60 = (com.spire.presentation.packages.sprqzaa)(recoveredValue36);
                           recoveredValue22 = recoveredValue57;
                           recoveredValue23 = recoveredValue58;
                           recoveredValue24 = recoveredValue59;
                           recoveredValue25 = recoveredValue60;
                           continue looprecoveredValue26;
                        } else {
                           int recoveredValue61 = 1;
                           float recoveredValue62 = (float)(recoveredValue40);
                           float recoveredValue63 = (float)(recoveredValue56);
                           int recoveredValue64 = (int)(recoveredValue61);
                           com.spire.presentation.packages.sprqzaa recoveredValue65 = (com.spire.presentation.packages.sprqzaa)(recoveredValue36);
                           recoveredValue22 = recoveredValue62;
                           recoveredValue23 = recoveredValue63;
                           recoveredValue24 = recoveredValue64;
                           recoveredValue25 = recoveredValue65;
                           continue looprecoveredValue26;
                        }
                     }
                  }
               }
            } else {
               com.spire.presentation.packages.sprqzaa recoveredValue66 = this.spr_u257E__u322F__u20E0_((com.spire.presentation.packages.sprqzaa)(recoveredValue11), (float)(recoveredValue2));
               com.spire.presentation.packages.sprqzaa recoveredValue67 = recoveredValue66;
               com.spire.presentation.packages.sprgeja recoveredValue68 = this.spr_u00B6__u322B__u20E1_((com.spire.presentation.packages.sprqzaa)(recoveredValue66), (com.spire.presentation.packages.sprphja)(arg2));
               com.spire.presentation.packages.sprgeja recoveredValue69 = recoveredValue68;
               float recoveredValue70 = (recoveredValue8 + recoveredValue2);
               float recoveredValue71 = recoveredValue70;
               boolean recoveredValue72 = this.spr_u258F__u322B__u20E1_((com.spire.presentation.packages.sprxaa)(arg0), (com.spire.presentation.packages.sprqzaa)(arg1), (com.spire.presentation.packages.sprgeja)(recoveredValue69));
               if ((recoveredValue72 ? 1 : 0) == 0) {
                  if (recoveredValue10 == 0) {
                     float recoveredValue73 = (float)(recoveredValue71);
                     float recoveredValue74 = (float)(recoveredValue9);
                     int recoveredValue75 = (int)(recoveredValue10);
                     com.spire.presentation.packages.sprqzaa recoveredValue76 = (com.spire.presentation.packages.sprqzaa)(recoveredValue67);
                     recoveredValue8 = recoveredValue73;
                     recoveredValue9 = recoveredValue74;
                     recoveredValue10 = recoveredValue75;
                     recoveredValue11 = recoveredValue76;
                     continue looprecoveredValue12;
                  } else {
                     com.spire.presentation.packages.sprqzaa recoveredValue77 = this.spr_u257E__u322F__u20E0_((com.spire.presentation.packages.sprqzaa)(arg1), (float)(0.0F));
                     com.spire.presentation.packages.sprqzaa recoveredValue78 = recoveredValue77;
                     float recoveredValue79 = (recoveredValue9 / 2.0F);
                     float recoveredValue80 = (recoveredValue71 - recoveredValue79);
                     com.spire.presentation.packages.sprqzaa recoveredValue81 = this.spr_u257E__u322F__u20E0_((com.spire.presentation.packages.sprqzaa)(recoveredValue77), (float)(recoveredValue80));
                     com.spire.presentation.packages.sprqzaa recoveredValue82 = recoveredValue81;
                     com.spire.presentation.packages.sprgeja recoveredValue83 = this.spr_u00B6__u322B__u20E1_((com.spire.presentation.packages.sprqzaa)(recoveredValue81), (com.spire.presentation.packages.sprphja)(arg2));
                     com.spire.presentation.packages.sprgeja recoveredValue84 = recoveredValue83;
                     com.spire.presentation.packages.sprsuja recoveredValue85 = ((com.spire.presentation.packages.sprgeja)(recoveredValue83)).spr_u2528__u2502_();
                     return (com.spire.presentation.packages.sprsuja)(recoveredValue85);
                  }
               } else {
                  float recoveredValue86 = (recoveredValue9 + recoveredValue2);
                  float recoveredValue87 = recoveredValue86;
                  if (recoveredValue10 != 0) {
                     float recoveredValue88 = (float)(recoveredValue71);
                     float recoveredValue89 = (float)(recoveredValue87);
                     int recoveredValue90 = (int)(recoveredValue10);
                     com.spire.presentation.packages.sprqzaa recoveredValue91 = (com.spire.presentation.packages.sprqzaa)(recoveredValue67);
                     recoveredValue8 = recoveredValue88;
                     recoveredValue9 = recoveredValue89;
                     recoveredValue10 = recoveredValue90;
                     recoveredValue11 = recoveredValue91;
                     continue looprecoveredValue12;
                  } else {
                     int recoveredValue92 = 1;
                     float recoveredValue93 = (float)(recoveredValue71);
                     float recoveredValue94 = (float)(recoveredValue87);
                     int recoveredValue95 = (int)(recoveredValue92);
                     com.spire.presentation.packages.sprqzaa recoveredValue96 = (com.spire.presentation.packages.sprqzaa)(recoveredValue67);
                     recoveredValue8 = recoveredValue93;
                     recoveredValue9 = recoveredValue94;
                     recoveredValue10 = recoveredValue95;
                     recoveredValue11 = recoveredValue96;
                     continue looprecoveredValue12;
                  }
               }
            }
         }
      } else {
         int recoveredValue97 = (arg3 > 180.0F ? 1 : arg3 == 180.0F ? 0 : -1);
         if (recoveredValue97 < 0) {
            com.spire.presentation.packages.sprqzaa recoveredValue98 = this.spr_u257E__u322F__u20E0_((com.spire.presentation.packages.sprqzaa)(arg1), (float)(0.0F));
            com.spire.presentation.packages.sprqzaa recoveredValue99 = recoveredValue98;
            int recoveredValue100 = 0;
            float recoveredValue101 = (float)(recoveredValue0);
            float recoveredValue102 = (float)(recoveredValue1);
            int recoveredValue103 = (int)(recoveredValue100);
            com.spire.presentation.packages.sprqzaa recoveredValue104 = (com.spire.presentation.packages.sprqzaa)(recoveredValue99);
            looprecoveredValue105: while (true) {
               float recoveredValue106 = ((com.spire.presentation.packages.sprqzaa)(recoveredValue104)).spr_u2545__u322F__u20E0_();
               float recoveredValue107 = ((com.spire.presentation.packages.sprqzaa)(arg1)).spr_u2545__u322F__u20E0_();
               float recoveredValue108 = ((com.spire.presentation.packages.sprqzaa)(arg1)).spr_u2022__u322B__u20E1_();
               float recoveredValue109 = (recoveredValue108 / 2.0F);
               float recoveredValue110 = (recoveredValue107 - recoveredValue109);
               int recoveredValue111 = (recoveredValue106 > recoveredValue110 ? 1 : recoveredValue106 == recoveredValue110 ? 0 : -1);
               if (recoveredValue111 <= 0) {
                  com.spire.presentation.packages.sprqzaa recoveredValue112 = this.spr_u257E__u322F__u20E0_((com.spire.presentation.packages.sprqzaa)(arg1), (float)(0.0F));
                  com.spire.presentation.packages.sprqzaa recoveredValue113 = recoveredValue112;
                  int recoveredValue114 = 0;
                  float recoveredValue115 = (float)(recoveredValue101);
                  float recoveredValue116 = (float)(recoveredValue102);
                  int recoveredValue117 = (int)(recoveredValue114);
                  com.spire.presentation.packages.sprqzaa recoveredValue118 = (com.spire.presentation.packages.sprqzaa)(recoveredValue113);
                  looprecoveredValue119: while (true) {
                     float recoveredValue120 = ((com.spire.presentation.packages.sprqzaa)(recoveredValue118)).spr_u2545__u322F__u20E0_();
                     float recoveredValue121 = ((com.spire.presentation.packages.sprqzaa)(arg1)).spr_u2545__u322F__u20E0_();
                     float recoveredValue122 = ((com.spire.presentation.packages.sprqzaa)(arg1)).spr_u2022__u322B__u20E1_();
                     float recoveredValue123 = (recoveredValue122 / 2.0F);
                     float recoveredValue124 = (recoveredValue121 + recoveredValue123);
                     int recoveredValue125 = (recoveredValue120 < recoveredValue124 ? -1 : recoveredValue120 == recoveredValue124 ? 0 : 1);
                     if (recoveredValue125 >= 0) {
                        com.spire.presentation.packages.sprsuja recoveredValue126 = com.spire.presentation.packages.sprsuja.spr_u2518__u25A0_();
                        return (com.spire.presentation.packages.sprsuja)(recoveredValue126);
                     } else {
                        com.spire.presentation.packages.sprqzaa recoveredValue127 = this.spr_u257E__u322F__u20E0_((com.spire.presentation.packages.sprqzaa)(recoveredValue118), (float)(recoveredValue2));
                        com.spire.presentation.packages.sprqzaa recoveredValue128 = recoveredValue127;
                        com.spire.presentation.packages.sprgeja recoveredValue129 = this.spr_u00B6__u322B__u20E1_((com.spire.presentation.packages.sprqzaa)(recoveredValue127), (com.spire.presentation.packages.sprphja)(arg2));
                        com.spire.presentation.packages.sprgeja recoveredValue130 = recoveredValue129;
                        float recoveredValue131 = (recoveredValue115 + recoveredValue2);
                        float recoveredValue132 = recoveredValue131;
                        boolean recoveredValue133 = this.spr_u258F__u322B__u20E1_((com.spire.presentation.packages.sprxaa)(arg0), (com.spire.presentation.packages.sprqzaa)(arg1), (com.spire.presentation.packages.sprgeja)(recoveredValue130));
                        if ((recoveredValue133 ? 1 : 0) == 0) {
                           if (recoveredValue117 == 0) {
                              float recoveredValue134 = (float)(recoveredValue132);
                              float recoveredValue135 = (float)(recoveredValue116);
                              int recoveredValue136 = (int)(recoveredValue117);
                              com.spire.presentation.packages.sprqzaa recoveredValue137 = (com.spire.presentation.packages.sprqzaa)(recoveredValue128);
                              recoveredValue115 = recoveredValue134;
                              recoveredValue116 = recoveredValue135;
                              recoveredValue117 = recoveredValue136;
                              recoveredValue118 = recoveredValue137;
                              continue looprecoveredValue119;
                           } else {
                              com.spire.presentation.packages.sprqzaa recoveredValue138 = this.spr_u257E__u322F__u20E0_((com.spire.presentation.packages.sprqzaa)(arg1), (float)(0.0F));
                              com.spire.presentation.packages.sprqzaa recoveredValue139 = recoveredValue138;
                              float recoveredValue140 = (recoveredValue116 / 2.0F);
                              float recoveredValue141 = (recoveredValue132 - recoveredValue140);
                              com.spire.presentation.packages.sprqzaa recoveredValue142 = this.spr_u257E__u322F__u20E0_((com.spire.presentation.packages.sprqzaa)(recoveredValue138), (float)(recoveredValue141));
                              com.spire.presentation.packages.sprqzaa recoveredValue143 = recoveredValue142;
                              com.spire.presentation.packages.sprgeja recoveredValue144 = this.spr_u00B6__u322B__u20E1_((com.spire.presentation.packages.sprqzaa)(recoveredValue142), (com.spire.presentation.packages.sprphja)(arg2));
                              com.spire.presentation.packages.sprgeja recoveredValue145 = recoveredValue144;
                              com.spire.presentation.packages.sprsuja recoveredValue146 = ((com.spire.presentation.packages.sprgeja)(recoveredValue144)).spr_u2528__u2502_();
                              return (com.spire.presentation.packages.sprsuja)(recoveredValue146);
                           }
                        } else {
                           float recoveredValue147 = (recoveredValue116 + recoveredValue2);
                           float recoveredValue148 = recoveredValue147;
                           if (recoveredValue117 != 0) {
                              float recoveredValue149 = (float)(recoveredValue132);
                              float recoveredValue150 = (float)(recoveredValue148);
                              int recoveredValue151 = (int)(recoveredValue117);
                              com.spire.presentation.packages.sprqzaa recoveredValue152 = (com.spire.presentation.packages.sprqzaa)(recoveredValue128);
                              recoveredValue115 = recoveredValue149;
                              recoveredValue116 = recoveredValue150;
                              recoveredValue117 = recoveredValue151;
                              recoveredValue118 = recoveredValue152;
                              continue looprecoveredValue119;
                           } else {
                              int recoveredValue153 = 1;
                              float recoveredValue154 = (float)(recoveredValue132);
                              float recoveredValue155 = (float)(recoveredValue148);
                              int recoveredValue156 = (int)(recoveredValue153);
                              com.spire.presentation.packages.sprqzaa recoveredValue157 = (com.spire.presentation.packages.sprqzaa)(recoveredValue128);
                              recoveredValue115 = recoveredValue154;
                              recoveredValue116 = recoveredValue155;
                              recoveredValue117 = recoveredValue156;
                              recoveredValue118 = recoveredValue157;
                              continue looprecoveredValue119;
                           }
                        }
                     }
                  }
               } else {
                  float recoveredValue158 = -(recoveredValue2);
                  com.spire.presentation.packages.sprqzaa recoveredValue159 = this.spr_u257E__u322F__u20E0_((com.spire.presentation.packages.sprqzaa)(recoveredValue104), (float)(recoveredValue158));
                  com.spire.presentation.packages.sprqzaa recoveredValue160 = recoveredValue159;
                  com.spire.presentation.packages.sprgeja recoveredValue161 = this.spr_u00B6__u322B__u20E1_((com.spire.presentation.packages.sprqzaa)(recoveredValue159), (com.spire.presentation.packages.sprphja)(arg2));
                  com.spire.presentation.packages.sprgeja recoveredValue162 = recoveredValue161;
                  float recoveredValue163 = (recoveredValue101 - recoveredValue2);
                  float recoveredValue164 = recoveredValue163;
                  boolean recoveredValue165 = this.spr_u258F__u322B__u20E1_((com.spire.presentation.packages.sprxaa)(arg0), (com.spire.presentation.packages.sprqzaa)(arg1), (com.spire.presentation.packages.sprgeja)(recoveredValue162));
                  if ((recoveredValue165 ? 1 : 0) == 0) {
                     if (recoveredValue103 == 0) {
                        float recoveredValue166 = (float)(recoveredValue164);
                        float recoveredValue167 = (float)(recoveredValue102);
                        int recoveredValue168 = (int)(recoveredValue103);
                        com.spire.presentation.packages.sprqzaa recoveredValue169 = (com.spire.presentation.packages.sprqzaa)(recoveredValue160);
                        recoveredValue101 = recoveredValue166;
                        recoveredValue102 = recoveredValue167;
                        recoveredValue103 = recoveredValue168;
                        recoveredValue104 = recoveredValue169;
                        continue looprecoveredValue105;
                     } else {
                        com.spire.presentation.packages.sprqzaa recoveredValue170 = this.spr_u257E__u322F__u20E0_((com.spire.presentation.packages.sprqzaa)(arg1), (float)(0.0F));
                        com.spire.presentation.packages.sprqzaa recoveredValue171 = recoveredValue170;
                        float recoveredValue172 = (recoveredValue102 / 2.0F);
                        float recoveredValue173 = (recoveredValue164 - recoveredValue172);
                        com.spire.presentation.packages.sprqzaa recoveredValue174 = this.spr_u257E__u322F__u20E0_((com.spire.presentation.packages.sprqzaa)(recoveredValue170), (float)(recoveredValue173));
                        com.spire.presentation.packages.sprqzaa recoveredValue175 = recoveredValue174;
                        com.spire.presentation.packages.sprgeja recoveredValue176 = this.spr_u00B6__u322B__u20E1_((com.spire.presentation.packages.sprqzaa)(recoveredValue174), (com.spire.presentation.packages.sprphja)(arg2));
                        com.spire.presentation.packages.sprgeja recoveredValue177 = recoveredValue176;
                        com.spire.presentation.packages.sprsuja recoveredValue178 = ((com.spire.presentation.packages.sprgeja)(recoveredValue176)).spr_u2528__u2502_();
                        return (com.spire.presentation.packages.sprsuja)(recoveredValue178);
                     }
                  } else {
                     float recoveredValue179 = (recoveredValue102 - recoveredValue2);
                     float recoveredValue180 = recoveredValue179;
                     if (recoveredValue103 != 0) {
                        float recoveredValue181 = (float)(recoveredValue164);
                        float recoveredValue182 = (float)(recoveredValue180);
                        int recoveredValue183 = (int)(recoveredValue103);
                        com.spire.presentation.packages.sprqzaa recoveredValue184 = (com.spire.presentation.packages.sprqzaa)(recoveredValue160);
                        recoveredValue101 = recoveredValue181;
                        recoveredValue102 = recoveredValue182;
                        recoveredValue103 = recoveredValue183;
                        recoveredValue104 = recoveredValue184;
                        continue looprecoveredValue105;
                     } else {
                        int recoveredValue185 = 1;
                        float recoveredValue186 = (float)(recoveredValue164);
                        float recoveredValue187 = (float)(recoveredValue180);
                        int recoveredValue188 = (int)(recoveredValue185);
                        com.spire.presentation.packages.sprqzaa recoveredValue189 = (com.spire.presentation.packages.sprqzaa)(recoveredValue160);
                        recoveredValue101 = recoveredValue186;
                        recoveredValue102 = recoveredValue187;
                        recoveredValue103 = recoveredValue188;
                        recoveredValue104 = recoveredValue189;
                        continue looprecoveredValue105;
                     }
                  }
               }
            }
         } else {
            int recoveredValue190 = (arg3 < 270.0F ? -1 : arg3 == 270.0F ? 0 : 1);
            if (recoveredValue190 >= 0) {
               com.spire.presentation.packages.sprqzaa recoveredValue191 = this.spr_u257E__u322F__u20E0_((com.spire.presentation.packages.sprqzaa)(arg1), (float)(0.0F));
               com.spire.presentation.packages.sprqzaa recoveredValue192 = recoveredValue191;
               int recoveredValue193 = 0;
               float recoveredValue194 = (float)(recoveredValue0);
               float recoveredValue195 = (float)(recoveredValue1);
               int recoveredValue196 = (int)(recoveredValue193);
               com.spire.presentation.packages.sprqzaa recoveredValue197 = (com.spire.presentation.packages.sprqzaa)(recoveredValue192);
               looprecoveredValue198: while (true) {
                  float recoveredValue199 = ((com.spire.presentation.packages.sprqzaa)(recoveredValue197)).spr_u2545__u322F__u20E0_();
                  float recoveredValue200 = ((com.spire.presentation.packages.sprqzaa)(arg1)).spr_u2545__u322F__u20E0_();
                  float recoveredValue201 = ((com.spire.presentation.packages.sprqzaa)(arg1)).spr_u2022__u322B__u20E1_();
                  float recoveredValue202 = (recoveredValue201 / 2.0F);
                  float recoveredValue203 = (recoveredValue200 - recoveredValue202);
                  int recoveredValue204 = (recoveredValue199 > recoveredValue203 ? 1 : recoveredValue199 == recoveredValue203 ? 0 : -1);
                  if (recoveredValue204 <= 0) {
                     com.spire.presentation.packages.sprqzaa recoveredValue205 = this.spr_u257E__u322F__u20E0_((com.spire.presentation.packages.sprqzaa)(arg1), (float)(0.0F));
                     com.spire.presentation.packages.sprqzaa recoveredValue206 = recoveredValue205;
                     int recoveredValue207 = 0;
                     float recoveredValue208 = (float)(recoveredValue194);
                     float recoveredValue209 = (float)(recoveredValue195);
                     int recoveredValue210 = (int)(recoveredValue207);
                     com.spire.presentation.packages.sprqzaa recoveredValue211 = (com.spire.presentation.packages.sprqzaa)(recoveredValue206);
                     looprecoveredValue212: while (true) {
                        float recoveredValue213 = ((com.spire.presentation.packages.sprqzaa)(recoveredValue211)).spr_u2545__u322F__u20E0_();
                        float recoveredValue214 = ((com.spire.presentation.packages.sprqzaa)(arg1)).spr_u2545__u322F__u20E0_();
                        float recoveredValue215 = ((com.spire.presentation.packages.sprqzaa)(arg1)).spr_u2022__u322B__u20E1_();
                        float recoveredValue216 = (recoveredValue215 / 2.0F);
                        float recoveredValue217 = (recoveredValue214 + recoveredValue216);
                        int recoveredValue218 = (recoveredValue213 < recoveredValue217 ? -1 : recoveredValue213 == recoveredValue217 ? 0 : 1);
                        if (recoveredValue218 >= 0) {
                           com.spire.presentation.packages.sprsuja recoveredValue219 = com.spire.presentation.packages.sprsuja.spr_u2518__u25A0_();
                           return (com.spire.presentation.packages.sprsuja)(recoveredValue219);
                        } else {
                           com.spire.presentation.packages.sprqzaa recoveredValue220 = this.spr_u257E__u322F__u20E0_((com.spire.presentation.packages.sprqzaa)(recoveredValue211), (float)(recoveredValue2));
                           com.spire.presentation.packages.sprqzaa recoveredValue221 = recoveredValue220;
                           com.spire.presentation.packages.sprgeja recoveredValue222 = this.spr_u00B6__u322B__u20E1_((com.spire.presentation.packages.sprqzaa)(recoveredValue220), (com.spire.presentation.packages.sprphja)(arg2));
                           com.spire.presentation.packages.sprgeja recoveredValue223 = recoveredValue222;
                           float recoveredValue224 = (recoveredValue208 + recoveredValue2);
                           float recoveredValue225 = recoveredValue224;
                           boolean recoveredValue226 = this.spr_u258F__u322B__u20E1_((com.spire.presentation.packages.sprxaa)(arg0), (com.spire.presentation.packages.sprqzaa)(arg1), (com.spire.presentation.packages.sprgeja)(recoveredValue223));
                           if ((recoveredValue226 ? 1 : 0) == 0) {
                              if (recoveredValue210 == 0) {
                                 float recoveredValue227 = (float)(recoveredValue225);
                                 float recoveredValue228 = (float)(recoveredValue209);
                                 int recoveredValue229 = (int)(recoveredValue210);
                                 com.spire.presentation.packages.sprqzaa recoveredValue230 = (com.spire.presentation.packages.sprqzaa)(recoveredValue221);
                                 recoveredValue208 = recoveredValue227;
                                 recoveredValue209 = recoveredValue228;
                                 recoveredValue210 = recoveredValue229;
                                 recoveredValue211 = recoveredValue230;
                                 continue looprecoveredValue212;
                              } else {
                                 com.spire.presentation.packages.sprqzaa recoveredValue231 = this.spr_u257E__u322F__u20E0_((com.spire.presentation.packages.sprqzaa)(arg1), (float)(0.0F));
                                 com.spire.presentation.packages.sprqzaa recoveredValue232 = recoveredValue231;
                                 float recoveredValue233 = (recoveredValue209 / 2.0F);
                                 float recoveredValue234 = (recoveredValue225 - recoveredValue233);
                                 com.spire.presentation.packages.sprqzaa recoveredValue235 = this.spr_u257E__u322F__u20E0_((com.spire.presentation.packages.sprqzaa)(recoveredValue231), (float)(recoveredValue234));
                                 com.spire.presentation.packages.sprqzaa recoveredValue236 = recoveredValue235;
                                 com.spire.presentation.packages.sprgeja recoveredValue237 = this.spr_u00B6__u322B__u20E1_((com.spire.presentation.packages.sprqzaa)(recoveredValue235), (com.spire.presentation.packages.sprphja)(arg2));
                                 com.spire.presentation.packages.sprgeja recoveredValue238 = recoveredValue237;
                                 com.spire.presentation.packages.sprsuja recoveredValue239 = ((com.spire.presentation.packages.sprgeja)(recoveredValue237)).spr_u2528__u2502_();
                                 return (com.spire.presentation.packages.sprsuja)(recoveredValue239);
                              }
                           } else {
                              float recoveredValue240 = (recoveredValue209 + recoveredValue2);
                              float recoveredValue241 = recoveredValue240;
                              if (recoveredValue210 != 0) {
                                 float recoveredValue242 = (float)(recoveredValue225);
                                 float recoveredValue243 = (float)(recoveredValue241);
                                 int recoveredValue244 = (int)(recoveredValue210);
                                 com.spire.presentation.packages.sprqzaa recoveredValue245 = (com.spire.presentation.packages.sprqzaa)(recoveredValue221);
                                 recoveredValue208 = recoveredValue242;
                                 recoveredValue209 = recoveredValue243;
                                 recoveredValue210 = recoveredValue244;
                                 recoveredValue211 = recoveredValue245;
                                 continue looprecoveredValue212;
                              } else {
                                 int recoveredValue246 = 1;
                                 float recoveredValue247 = (float)(recoveredValue225);
                                 float recoveredValue248 = (float)(recoveredValue241);
                                 int recoveredValue249 = (int)(recoveredValue246);
                                 com.spire.presentation.packages.sprqzaa recoveredValue250 = (com.spire.presentation.packages.sprqzaa)(recoveredValue221);
                                 recoveredValue208 = recoveredValue247;
                                 recoveredValue209 = recoveredValue248;
                                 recoveredValue210 = recoveredValue249;
                                 recoveredValue211 = recoveredValue250;
                                 continue looprecoveredValue212;
                              }
                           }
                        }
                     }
                  } else {
                     float recoveredValue251 = -(recoveredValue2);
                     com.spire.presentation.packages.sprqzaa recoveredValue252 = this.spr_u257E__u322F__u20E0_((com.spire.presentation.packages.sprqzaa)(recoveredValue197), (float)(recoveredValue251));
                     com.spire.presentation.packages.sprqzaa recoveredValue253 = recoveredValue252;
                     com.spire.presentation.packages.sprgeja recoveredValue254 = this.spr_u00B6__u322B__u20E1_((com.spire.presentation.packages.sprqzaa)(recoveredValue252), (com.spire.presentation.packages.sprphja)(arg2));
                     com.spire.presentation.packages.sprgeja recoveredValue255 = recoveredValue254;
                     float recoveredValue256 = (recoveredValue194 - recoveredValue2);
                     float recoveredValue257 = recoveredValue256;
                     boolean recoveredValue258 = this.spr_u258F__u322B__u20E1_((com.spire.presentation.packages.sprxaa)(arg0), (com.spire.presentation.packages.sprqzaa)(arg1), (com.spire.presentation.packages.sprgeja)(recoveredValue255));
                     if ((recoveredValue258 ? 1 : 0) == 0) {
                        if (recoveredValue196 == 0) {
                           float recoveredValue259 = (float)(recoveredValue257);
                           float recoveredValue260 = (float)(recoveredValue195);
                           int recoveredValue261 = (int)(recoveredValue196);
                           com.spire.presentation.packages.sprqzaa recoveredValue262 = (com.spire.presentation.packages.sprqzaa)(recoveredValue253);
                           recoveredValue194 = recoveredValue259;
                           recoveredValue195 = recoveredValue260;
                           recoveredValue196 = recoveredValue261;
                           recoveredValue197 = recoveredValue262;
                           continue looprecoveredValue198;
                        } else {
                           com.spire.presentation.packages.sprqzaa recoveredValue263 = this.spr_u257E__u322F__u20E0_((com.spire.presentation.packages.sprqzaa)(arg1), (float)(0.0F));
                           com.spire.presentation.packages.sprqzaa recoveredValue264 = recoveredValue263;
                           float recoveredValue265 = (recoveredValue195 / 2.0F);
                           float recoveredValue266 = (recoveredValue257 - recoveredValue265);
                           com.spire.presentation.packages.sprqzaa recoveredValue267 = this.spr_u257E__u322F__u20E0_((com.spire.presentation.packages.sprqzaa)(recoveredValue263), (float)(recoveredValue266));
                           com.spire.presentation.packages.sprqzaa recoveredValue268 = recoveredValue267;
                           com.spire.presentation.packages.sprgeja recoveredValue269 = this.spr_u00B6__u322B__u20E1_((com.spire.presentation.packages.sprqzaa)(recoveredValue267), (com.spire.presentation.packages.sprphja)(arg2));
                           com.spire.presentation.packages.sprgeja recoveredValue270 = recoveredValue269;
                           com.spire.presentation.packages.sprsuja recoveredValue271 = ((com.spire.presentation.packages.sprgeja)(recoveredValue269)).spr_u2528__u2502_();
                           return (com.spire.presentation.packages.sprsuja)(recoveredValue271);
                        }
                     } else {
                        float recoveredValue272 = (recoveredValue195 - recoveredValue2);
                        float recoveredValue273 = recoveredValue272;
                        if (recoveredValue196 != 0) {
                           float recoveredValue274 = (float)(recoveredValue257);
                           float recoveredValue275 = (float)(recoveredValue273);
                           int recoveredValue276 = (int)(recoveredValue196);
                           com.spire.presentation.packages.sprqzaa recoveredValue277 = (com.spire.presentation.packages.sprqzaa)(recoveredValue253);
                           recoveredValue194 = recoveredValue274;
                           recoveredValue195 = recoveredValue275;
                           recoveredValue196 = recoveredValue276;
                           recoveredValue197 = recoveredValue277;
                           continue looprecoveredValue198;
                        } else {
                           int recoveredValue278 = 1;
                           float recoveredValue279 = (float)(recoveredValue257);
                           float recoveredValue280 = (float)(recoveredValue273);
                           int recoveredValue281 = (int)(recoveredValue278);
                           com.spire.presentation.packages.sprqzaa recoveredValue282 = (com.spire.presentation.packages.sprqzaa)(recoveredValue253);
                           recoveredValue194 = recoveredValue279;
                           recoveredValue195 = recoveredValue280;
                           recoveredValue196 = recoveredValue281;
                           recoveredValue197 = recoveredValue282;
                           continue looprecoveredValue198;
                        }
                     }
                  }
               }
            } else {
               com.spire.presentation.packages.sprqzaa recoveredValue283 = this.spr_u257E__u322F__u20E0_((com.spire.presentation.packages.sprqzaa)(arg1), (float)(0.0F));
               com.spire.presentation.packages.sprqzaa recoveredValue284 = recoveredValue283;
               int recoveredValue285 = 0;
               float recoveredValue286 = (float)(recoveredValue0);
               float recoveredValue287 = (float)(recoveredValue1);
               int recoveredValue288 = (int)(recoveredValue285);
               com.spire.presentation.packages.sprqzaa recoveredValue289 = (com.spire.presentation.packages.sprqzaa)(recoveredValue284);
               looprecoveredValue290: while (true) {
                  float recoveredValue291 = ((com.spire.presentation.packages.sprqzaa)(recoveredValue289)).spr_u2545__u322F__u20E0_();
                  float recoveredValue292 = ((com.spire.presentation.packages.sprqzaa)(arg1)).spr_u2545__u322F__u20E0_();
                  float recoveredValue293 = ((com.spire.presentation.packages.sprqzaa)(arg1)).spr_u2022__u322B__u20E1_();
                  float recoveredValue294 = (recoveredValue293 / 2.0F);
                  float recoveredValue295 = (recoveredValue292 + recoveredValue294);
                  int recoveredValue296 = (recoveredValue291 < recoveredValue295 ? -1 : recoveredValue291 == recoveredValue295 ? 0 : 1);
                  if (recoveredValue296 >= 0) {
                     com.spire.presentation.packages.sprqzaa recoveredValue297 = this.spr_u257E__u322F__u20E0_((com.spire.presentation.packages.sprqzaa)(arg1), (float)(0.0F));
                     com.spire.presentation.packages.sprqzaa recoveredValue298 = recoveredValue297;
                     int recoveredValue299 = 0;
                     float recoveredValue300 = (float)(recoveredValue286);
                     float recoveredValue301 = (float)(recoveredValue287);
                     int recoveredValue302 = (int)(recoveredValue299);
                     com.spire.presentation.packages.sprqzaa recoveredValue303 = (com.spire.presentation.packages.sprqzaa)(recoveredValue298);
                     looprecoveredValue304: while (true) {
                        float recoveredValue305 = ((com.spire.presentation.packages.sprqzaa)(recoveredValue303)).spr_u2545__u322F__u20E0_();
                        float recoveredValue306 = ((com.spire.presentation.packages.sprqzaa)(arg1)).spr_u2545__u322F__u20E0_();
                        float recoveredValue307 = ((com.spire.presentation.packages.sprqzaa)(arg1)).spr_u2022__u322B__u20E1_();
                        float recoveredValue308 = (recoveredValue307 / 2.0F);
                        float recoveredValue309 = (recoveredValue306 - recoveredValue308);
                        int recoveredValue310 = (recoveredValue305 > recoveredValue309 ? 1 : recoveredValue305 == recoveredValue309 ? 0 : -1);
                        if (recoveredValue310 <= 0) {
                           com.spire.presentation.packages.sprsuja recoveredValue311 = com.spire.presentation.packages.sprsuja.spr_u2518__u25A0_();
                           return (com.spire.presentation.packages.sprsuja)(recoveredValue311);
                        } else {
                           float recoveredValue312 = -(recoveredValue2);
                           com.spire.presentation.packages.sprqzaa recoveredValue313 = this.spr_u257E__u322F__u20E0_((com.spire.presentation.packages.sprqzaa)(recoveredValue303), (float)(recoveredValue312));
                           com.spire.presentation.packages.sprqzaa recoveredValue314 = recoveredValue313;
                           com.spire.presentation.packages.sprgeja recoveredValue315 = this.spr_u00B6__u322B__u20E1_((com.spire.presentation.packages.sprqzaa)(recoveredValue313), (com.spire.presentation.packages.sprphja)(arg2));
                           com.spire.presentation.packages.sprgeja recoveredValue316 = recoveredValue315;
                           float recoveredValue317 = (recoveredValue300 - recoveredValue2);
                           float recoveredValue318 = recoveredValue317;
                           boolean recoveredValue319 = this.spr_u258F__u322B__u20E1_((com.spire.presentation.packages.sprxaa)(arg0), (com.spire.presentation.packages.sprqzaa)(arg1), (com.spire.presentation.packages.sprgeja)(recoveredValue316));
                           if ((recoveredValue319 ? 1 : 0) == 0) {
                              if (recoveredValue302 == 0) {
                                 float recoveredValue320 = (float)(recoveredValue318);
                                 float recoveredValue321 = (float)(recoveredValue301);
                                 int recoveredValue322 = (int)(recoveredValue302);
                                 com.spire.presentation.packages.sprqzaa recoveredValue323 = (com.spire.presentation.packages.sprqzaa)(recoveredValue314);
                                 recoveredValue300 = recoveredValue320;
                                 recoveredValue301 = recoveredValue321;
                                 recoveredValue302 = recoveredValue322;
                                 recoveredValue303 = recoveredValue323;
                                 continue looprecoveredValue304;
                              } else {
                                 com.spire.presentation.packages.sprqzaa recoveredValue324 = this.spr_u257E__u322F__u20E0_((com.spire.presentation.packages.sprqzaa)(arg1), (float)(0.0F));
                                 com.spire.presentation.packages.sprqzaa recoveredValue325 = recoveredValue324;
                                 float recoveredValue326 = (recoveredValue301 / 2.0F);
                                 float recoveredValue327 = (recoveredValue318 - recoveredValue326);
                                 com.spire.presentation.packages.sprqzaa recoveredValue328 = this.spr_u257E__u322F__u20E0_((com.spire.presentation.packages.sprqzaa)(recoveredValue324), (float)(recoveredValue327));
                                 com.spire.presentation.packages.sprqzaa recoveredValue329 = recoveredValue328;
                                 com.spire.presentation.packages.sprgeja recoveredValue330 = this.spr_u00B6__u322B__u20E1_((com.spire.presentation.packages.sprqzaa)(recoveredValue328), (com.spire.presentation.packages.sprphja)(arg2));
                                 com.spire.presentation.packages.sprgeja recoveredValue331 = recoveredValue330;
                                 com.spire.presentation.packages.sprsuja recoveredValue332 = ((com.spire.presentation.packages.sprgeja)(recoveredValue330)).spr_u2528__u2502_();
                                 return (com.spire.presentation.packages.sprsuja)(recoveredValue332);
                              }
                           } else {
                              float recoveredValue333 = (recoveredValue301 - recoveredValue2);
                              float recoveredValue334 = recoveredValue333;
                              if (recoveredValue302 != 0) {
                                 float recoveredValue335 = (float)(recoveredValue318);
                                 float recoveredValue336 = (float)(recoveredValue334);
                                 int recoveredValue337 = (int)(recoveredValue302);
                                 com.spire.presentation.packages.sprqzaa recoveredValue338 = (com.spire.presentation.packages.sprqzaa)(recoveredValue314);
                                 recoveredValue300 = recoveredValue335;
                                 recoveredValue301 = recoveredValue336;
                                 recoveredValue302 = recoveredValue337;
                                 recoveredValue303 = recoveredValue338;
                                 continue looprecoveredValue304;
                              } else {
                                 int recoveredValue339 = 1;
                                 float recoveredValue340 = (float)(recoveredValue318);
                                 float recoveredValue341 = (float)(recoveredValue334);
                                 int recoveredValue342 = (int)(recoveredValue339);
                                 com.spire.presentation.packages.sprqzaa recoveredValue343 = (com.spire.presentation.packages.sprqzaa)(recoveredValue314);
                                 recoveredValue300 = recoveredValue340;
                                 recoveredValue301 = recoveredValue341;
                                 recoveredValue302 = recoveredValue342;
                                 recoveredValue303 = recoveredValue343;
                                 continue looprecoveredValue304;
                              }
                           }
                        }
                     }
                  } else {
                     com.spire.presentation.packages.sprqzaa recoveredValue344 = this.spr_u257E__u322F__u20E0_((com.spire.presentation.packages.sprqzaa)(recoveredValue289), (float)(recoveredValue2));
                     com.spire.presentation.packages.sprqzaa recoveredValue345 = recoveredValue344;
                     com.spire.presentation.packages.sprgeja recoveredValue346 = this.spr_u00B6__u322B__u20E1_((com.spire.presentation.packages.sprqzaa)(recoveredValue344), (com.spire.presentation.packages.sprphja)(arg2));
                     com.spire.presentation.packages.sprgeja recoveredValue347 = recoveredValue346;
                     float recoveredValue348 = (recoveredValue286 + recoveredValue2);
                     float recoveredValue349 = recoveredValue348;
                     boolean recoveredValue350 = this.spr_u258F__u322B__u20E1_((com.spire.presentation.packages.sprxaa)(arg0), (com.spire.presentation.packages.sprqzaa)(arg1), (com.spire.presentation.packages.sprgeja)(recoveredValue347));
                     if ((recoveredValue350 ? 1 : 0) == 0) {
                        if (recoveredValue288 == 0) {
                           float recoveredValue351 = (float)(recoveredValue349);
                           float recoveredValue352 = (float)(recoveredValue287);
                           int recoveredValue353 = (int)(recoveredValue288);
                           com.spire.presentation.packages.sprqzaa recoveredValue354 = (com.spire.presentation.packages.sprqzaa)(recoveredValue345);
                           recoveredValue286 = recoveredValue351;
                           recoveredValue287 = recoveredValue352;
                           recoveredValue288 = recoveredValue353;
                           recoveredValue289 = recoveredValue354;
                           continue looprecoveredValue290;
                        } else {
                           com.spire.presentation.packages.sprqzaa recoveredValue355 = this.spr_u257E__u322F__u20E0_((com.spire.presentation.packages.sprqzaa)(arg1), (float)(0.0F));
                           com.spire.presentation.packages.sprqzaa recoveredValue356 = recoveredValue355;
                           float recoveredValue357 = (recoveredValue287 / 2.0F);
                           float recoveredValue358 = (recoveredValue349 - recoveredValue357);
                           com.spire.presentation.packages.sprqzaa recoveredValue359 = this.spr_u257E__u322F__u20E0_((com.spire.presentation.packages.sprqzaa)(recoveredValue355), (float)(recoveredValue358));
                           com.spire.presentation.packages.sprqzaa recoveredValue360 = recoveredValue359;
                           com.spire.presentation.packages.sprgeja recoveredValue361 = this.spr_u00B6__u322B__u20E1_((com.spire.presentation.packages.sprqzaa)(recoveredValue359), (com.spire.presentation.packages.sprphja)(arg2));
                           com.spire.presentation.packages.sprgeja recoveredValue362 = recoveredValue361;
                           com.spire.presentation.packages.sprsuja recoveredValue363 = ((com.spire.presentation.packages.sprgeja)(recoveredValue361)).spr_u2528__u2502_();
                           return (com.spire.presentation.packages.sprsuja)(recoveredValue363);
                        }
                     } else {
                        float recoveredValue364 = (recoveredValue287 + recoveredValue2);
                        float recoveredValue365 = recoveredValue364;
                        if (recoveredValue288 != 0) {
                           float recoveredValue366 = (float)(recoveredValue349);
                           float recoveredValue367 = (float)(recoveredValue365);
                           int recoveredValue368 = (int)(recoveredValue288);
                           com.spire.presentation.packages.sprqzaa recoveredValue369 = (com.spire.presentation.packages.sprqzaa)(recoveredValue345);
                           recoveredValue286 = recoveredValue366;
                           recoveredValue287 = recoveredValue367;
                           recoveredValue288 = recoveredValue368;
                           recoveredValue289 = recoveredValue369;
                           continue looprecoveredValue290;
                        } else {
                           int recoveredValue370 = 1;
                           float recoveredValue371 = (float)(recoveredValue349);
                           float recoveredValue372 = (float)(recoveredValue365);
                           int recoveredValue373 = (int)(recoveredValue370);
                           com.spire.presentation.packages.sprqzaa recoveredValue374 = (com.spire.presentation.packages.sprqzaa)(recoveredValue345);
                           recoveredValue286 = recoveredValue371;
                           recoveredValue287 = recoveredValue372;
                           recoveredValue288 = recoveredValue373;
                           recoveredValue289 = recoveredValue374;
                           continue looprecoveredValue290;
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private com.spire.presentation.packages.sprqzaa spr_u257E__u322F__u20E0_(com.spire.presentation.packages.sprqzaa arg0, float arg1) {
      com.spire.presentation.packages.sprqzaa recoveredValue0 = ((com.spire.presentation.packages.sprqzaa)(arg0)).spr_u2541__u322F__u20E0_((float)(arg1));
      return (com.spire.presentation.packages.sprqzaa)(recoveredValue0);
   }

   private com.spire.presentation.packages.sprgeja spr_u00B6__u322B__u20E1_(com.spire.presentation.packages.sprqzaa arg0, com.spire.presentation.packages.sprphja arg1) {
      float recoveredValue0 = 0.48500001430511475F;
      float recoveredValue1 = 0.0F;
      float[] recoveredValue2 = new float[1];
      recoveredValue2[0] = recoveredValue1;
      float[] recoveredValue3 = recoveredValue2;
      com.spire.presentation.packages.sprsuja recoveredValue4 = ((com.spire.presentation.packages.sprqzaa)(arg0)).spr_u2243__u322B__u20E1_((float)(recoveredValue0), (float[])(recoveredValue3));
      com.spire.presentation.packages.sprsuja recoveredValue5 = recoveredValue4;
      float recoveredValue6 = recoveredValue3[0];
      float recoveredValue7 = recoveredValue6;
      int recoveredValue8 = (recoveredValue6 < 90.0F ? -1 : recoveredValue6 == 90.0F ? 0 : 1);
      if (recoveredValue8 <= 0) {
         float recoveredValue9 = ((com.spire.presentation.packages.sprsuja)(recoveredValue5)).spr_u2546__uFEFF__u2014_();
         float recoveredValue10 = ((com.spire.presentation.packages.sprphja)(arg1)).spr_u222B__u00AC_();
         float recoveredValue11 = (recoveredValue9 - recoveredValue10);
         ((com.spire.presentation.packages.sprsuja)(recoveredValue5)).spr_u25A0__u253F_((float)(recoveredValue11));
         int recoveredValue12 = (recoveredValue7 > 0.0F ? 1 : recoveredValue7 == 0.0F ? 0 : -1);
         if (recoveredValue12 < 0) {
            com.spire.presentation.packages.sprgeja recoveredValue14 = new com.spire.presentation.packages.sprgeja((com.spire.presentation.packages.sprsuja)(recoveredValue5), (com.spire.presentation.packages.sprphja)(arg1));
            return (com.spire.presentation.packages.sprgeja)(recoveredValue14);
         } else {
            int recoveredValue15 = (recoveredValue7 < 180.0F ? -1 : recoveredValue7 == 180.0F ? 0 : 1);
            if (recoveredValue15 > 0) {
               com.spire.presentation.packages.sprgeja recoveredValue17 = new com.spire.presentation.packages.sprgeja((com.spire.presentation.packages.sprsuja)(recoveredValue5), (com.spire.presentation.packages.sprphja)(arg1));
               return (com.spire.presentation.packages.sprgeja)(recoveredValue17);
            } else {
               float recoveredValue18 = ((com.spire.presentation.packages.sprsuja)(recoveredValue5)).spr_u3181_();
               float recoveredValue19 = ((com.spire.presentation.packages.sprphja)(arg1)).spr_u2525__uFEFF__u2014_();
               float recoveredValue20 = (recoveredValue18 - recoveredValue19);
               ((com.spire.presentation.packages.sprsuja)(recoveredValue5)).spr_u2514__u253F_((float)(recoveredValue20));
               com.spire.presentation.packages.sprgeja recoveredValue22 = new com.spire.presentation.packages.sprgeja((com.spire.presentation.packages.sprsuja)(recoveredValue5), (com.spire.presentation.packages.sprphja)(arg1));
               return (com.spire.presentation.packages.sprgeja)(recoveredValue22);
            }
         }
      } else {
         int recoveredValue23 = (recoveredValue7 > 270.0F ? 1 : recoveredValue7 == 270.0F ? 0 : -1);
         if (recoveredValue23 < 0) {
            int recoveredValue24 = (recoveredValue7 > 0.0F ? 1 : recoveredValue7 == 0.0F ? 0 : -1);
            if (recoveredValue24 < 0) {
               com.spire.presentation.packages.sprgeja recoveredValue26 = new com.spire.presentation.packages.sprgeja((com.spire.presentation.packages.sprsuja)(recoveredValue5), (com.spire.presentation.packages.sprphja)(arg1));
               return (com.spire.presentation.packages.sprgeja)(recoveredValue26);
            } else {
               int recoveredValue27 = (recoveredValue7 < 180.0F ? -1 : recoveredValue7 == 180.0F ? 0 : 1);
               if (recoveredValue27 > 0) {
                  com.spire.presentation.packages.sprgeja recoveredValue29 = new com.spire.presentation.packages.sprgeja((com.spire.presentation.packages.sprsuja)(recoveredValue5), (com.spire.presentation.packages.sprphja)(arg1));
                  return (com.spire.presentation.packages.sprgeja)(recoveredValue29);
               } else {
                  float recoveredValue30 = ((com.spire.presentation.packages.sprsuja)(recoveredValue5)).spr_u3181_();
                  float recoveredValue31 = ((com.spire.presentation.packages.sprphja)(arg1)).spr_u2525__uFEFF__u2014_();
                  float recoveredValue32 = (recoveredValue30 - recoveredValue31);
                  ((com.spire.presentation.packages.sprsuja)(recoveredValue5)).spr_u2514__u253F_((float)(recoveredValue32));
                  com.spire.presentation.packages.sprgeja recoveredValue34 = new com.spire.presentation.packages.sprgeja((com.spire.presentation.packages.sprsuja)(recoveredValue5), (com.spire.presentation.packages.sprphja)(arg1));
                  return (com.spire.presentation.packages.sprgeja)(recoveredValue34);
               }
            }
         } else {
            float recoveredValue35 = ((com.spire.presentation.packages.sprsuja)(recoveredValue5)).spr_u2546__uFEFF__u2014_();
            float recoveredValue36 = ((com.spire.presentation.packages.sprphja)(arg1)).spr_u222B__u00AC_();
            float recoveredValue37 = (recoveredValue35 - recoveredValue36);
            ((com.spire.presentation.packages.sprsuja)(recoveredValue5)).spr_u25A0__u253F_((float)(recoveredValue37));
            int recoveredValue38 = (recoveredValue7 > 0.0F ? 1 : recoveredValue7 == 0.0F ? 0 : -1);
            if (recoveredValue38 < 0) {
               com.spire.presentation.packages.sprgeja recoveredValue40 = new com.spire.presentation.packages.sprgeja((com.spire.presentation.packages.sprsuja)(recoveredValue5), (com.spire.presentation.packages.sprphja)(arg1));
               return (com.spire.presentation.packages.sprgeja)(recoveredValue40);
            } else {
               int recoveredValue41 = (recoveredValue7 < 180.0F ? -1 : recoveredValue7 == 180.0F ? 0 : 1);
               if (recoveredValue41 > 0) {
                  com.spire.presentation.packages.sprgeja recoveredValue43 = new com.spire.presentation.packages.sprgeja((com.spire.presentation.packages.sprsuja)(recoveredValue5), (com.spire.presentation.packages.sprphja)(arg1));
                  return (com.spire.presentation.packages.sprgeja)(recoveredValue43);
               } else {
                  float recoveredValue44 = ((com.spire.presentation.packages.sprsuja)(recoveredValue5)).spr_u3181_();
                  float recoveredValue45 = ((com.spire.presentation.packages.sprphja)(arg1)).spr_u2525__uFEFF__u2014_();
                  float recoveredValue46 = (recoveredValue44 - recoveredValue45);
                  ((com.spire.presentation.packages.sprsuja)(recoveredValue5)).spr_u2514__u253F_((float)(recoveredValue46));
                  com.spire.presentation.packages.sprgeja recoveredValue48 = new com.spire.presentation.packages.sprgeja((com.spire.presentation.packages.sprsuja)(recoveredValue5), (com.spire.presentation.packages.sprphja)(arg1));
                  return (com.spire.presentation.packages.sprgeja)(recoveredValue48);
               }
            }
         }
      }
   }

   private void spr_u215E__u322F__u20E0_(com.spire.presentation.packages.sprxaa arg0, com.spire.presentation.packages.sprqzaa arg1, com.spire.presentation.packages.sprsnba arg2, com.spire.presentation.packages.sprgeja arg3, com.spire.presentation.packages.sprsuja arg4) {
      com.spire.presentation.packages.sprdrja recoveredValue0 = this.spr_u2532__u322F__u20E0_();
      com.spire.presentation.packages.sprdrja recoveredValue1 = recoveredValue0;
      com.spire.presentation.packages.sprgeja recoveredValue2 = ((com.spire.presentation.packages.sprqzaa)(arg1)).spr_u21C6__u322B__u20E1_();
      float recoveredValue3 = ((com.spire.presentation.packages.sprgeja)(recoveredValue2)).spr_u222B__u00AC_();
      float recoveredValue4 = (recoveredValue3 / 2.0F);
      float recoveredValue5 = (recoveredValue4 * 0.05000000074505806F);
      float recoveredValue6 = recoveredValue5;
      com.spire.presentation.packages.sprgeja recoveredValue7 = com.spire.presentation.packages.sprkgba.spr_u2153__u322F__u20E0_((com.spire.presentation.packages.sprdrja)(recoveredValue0));
      com.spire.presentation.packages.sprgeja recoveredValue8 = recoveredValue7;
      com.spire.presentation.packages.sprsuja recoveredValue18 = new com.spire.presentation.packages.sprsuja((float)((((((com.spire.presentation.packages.sprgeja)(recoveredValue8)).spr_u2546__uFEFF__u2014_()) + (((((com.spire.presentation.packages.sprgeja)(recoveredValue8)).spr_u222B__u00AC_()) / 2.0F))))), (float)((((((com.spire.presentation.packages.sprgeja)(recoveredValue8)).spr_u3181_()) + (((((com.spire.presentation.packages.sprgeja)(recoveredValue8)).spr_u2525__uFEFF__u2014_()) / 2.0F))))));
      com.spire.presentation.packages.sprsuja recoveredValue19 = recoveredValue18;
      com.spire.presentation.packages.sprsuja recoveredValue20 = arg4;
      float recoveredValue21 = ((com.spire.presentation.packages.sprsuja)(arg4)).spr_u2546__uFEFF__u2014_();
      float recoveredValue22 = ((com.spire.presentation.packages.sprsuja)(recoveredValue19)).spr_u2546__uFEFF__u2014_();
      int recoveredValue23 = (recoveredValue21 < recoveredValue22 ? -1 : recoveredValue21 == recoveredValue22 ? 0 : 1);
      joinrecoveredValue24: {
if (recoveredValue23 >= 0) {
         float recoveredValue25 = ((com.spire.presentation.packages.sprsuja)(recoveredValue20)).spr_u2546__uFEFF__u2014_();
         float recoveredValue26 = (recoveredValue25 + 1.0F);
         ((com.spire.presentation.packages.sprsuja)(recoveredValue20)).spr_u25A0__u253F_((float)(recoveredValue26));
         
         break joinrecoveredValue24;
      } else {
         float recoveredValue28 = ((com.spire.presentation.packages.sprsuja)(recoveredValue20)).spr_u2546__uFEFF__u2014_();
         float recoveredValue29 = (recoveredValue28 - 1.0F);
         ((com.spire.presentation.packages.sprsuja)(recoveredValue20)).spr_u25A0__u253F_((float)(recoveredValue29));
         
         break joinrecoveredValue24;
      }
      }
      float recoveredValue31 = ((com.spire.presentation.packages.sprsuja)(arg4)).spr_u3181_();
      float recoveredValue32 = ((com.spire.presentation.packages.sprsuja)(recoveredValue19)).spr_u3181_();
      int recoveredValue33 = (recoveredValue31 < recoveredValue32 ? -1 : recoveredValue31 == recoveredValue32 ? 0 : 1);
      joinrecoveredValue34: {
if (recoveredValue33 >= 0) {
         float recoveredValue35 = ((com.spire.presentation.packages.sprsuja)(recoveredValue20)).spr_u3181_();
         float recoveredValue36 = (recoveredValue35 + 1.0F);
         ((com.spire.presentation.packages.sprsuja)(recoveredValue20)).spr_u2514__u253F_((float)(recoveredValue36));
         
         break joinrecoveredValue34;
      } else {
         float recoveredValue38 = ((com.spire.presentation.packages.sprsuja)(recoveredValue20)).spr_u3181_();
         float recoveredValue39 = (recoveredValue38 - 1.0F);
         ((com.spire.presentation.packages.sprsuja)(recoveredValue20)).spr_u2514__u253F_((float)(recoveredValue39));
         
         break joinrecoveredValue34;
      }
      }
      com.spire.presentation.packages.sprsuja recoveredValue47 = new com.spire.presentation.packages.sprsuja((float)((((com.spire.presentation.packages.sprgeja)(arg3)).spr_u2580__u2509_())), (float)((((((com.spire.presentation.packages.sprgeja)(arg3)).spr_u250E__u250A_()) + (((((com.spire.presentation.packages.sprgeja)(arg3)).spr_u2525__uFEFF__u2014_()) / 3.0F))))));
      com.spire.presentation.packages.sprsuja recoveredValue48 = recoveredValue47;
      com.spire.presentation.packages.sprsuja recoveredValue55 = new com.spire.presentation.packages.sprsuja((float)((((((com.spire.presentation.packages.sprgeja)(arg3)).spr_u2580__u2509_()) + (((((com.spire.presentation.packages.sprgeja)(arg3)).spr_u222B__u00AC_()) / 3.0F))))), (float)((((com.spire.presentation.packages.sprgeja)(arg3)).spr_u250E__u250A_())));
      com.spire.presentation.packages.sprsuja recoveredValue56 = recoveredValue55;
      com.spire.presentation.packages.sprsuja recoveredValue63 = new com.spire.presentation.packages.sprsuja((float)((((com.spire.presentation.packages.sprgeja)(arg3)).spr_u2109__u2513_())), (float)((((((com.spire.presentation.packages.sprgeja)(arg3)).spr_u250E__u250A_()) + (((((com.spire.presentation.packages.sprgeja)(arg3)).spr_u2525__uFEFF__u2014_()) / 3.0F))))));
      com.spire.presentation.packages.sprsuja recoveredValue64 = recoveredValue63;
      com.spire.presentation.packages.sprsuja recoveredValue71 = new com.spire.presentation.packages.sprsuja((float)((((((com.spire.presentation.packages.sprgeja)(arg3)).spr_u2580__u2509_()) + (((((com.spire.presentation.packages.sprgeja)(arg3)).spr_u222B__u00AC_()) / 3.0F))))), (float)((((com.spire.presentation.packages.sprgeja)(arg3)).spr_u2518__u250A_())));
      com.spire.presentation.packages.sprsuja recoveredValue72 = recoveredValue71;
      int recoveredValue73 = this.spr_u257F__u322B__u20E1_((com.spire.presentation.packages.sprsuja)(arg4), (com.spire.presentation.packages.sprgeja)(arg3));
      int recoveredValue74 = recoveredValue73;
      com.spire.presentation.packages.sprdrja recoveredValue76 = new com.spire.presentation.packages.sprdrja();
      com.spire.presentation.packages.sprdrja recoveredValue77 = recoveredValue76;
      java.lang.Object recoveredValue78 = null;
      com.spire.presentation.packages.sprsuja recoveredValue79 = com.spire.presentation.packages.sprsuja.spr_u2518__u25A0_();
      com.spire.presentation.packages.sprsuja recoveredValue80 = recoveredValue79;
      switch (recoveredValue74) {
         case 1: {
         com.spire.presentation.packages.sprsuja recoveredValue85 = new com.spire.presentation.packages.sprsuja((float)((((((com.spire.presentation.packages.sprsuja)(recoveredValue64)).spr_u2546__uFEFF__u2014_()) + recoveredValue6))), (float)((((com.spire.presentation.packages.sprsuja)(recoveredValue64)).spr_u3181_())));
         com.spire.presentation.packages.sprsuja recoveredValue86 = recoveredValue85;
         ((com.spire.presentation.packages.sprdrja)(recoveredValue77)).spr_u2157__u2508_((com.spire.presentation.packages.sprsuja)(recoveredValue64), (com.spire.presentation.packages.sprsuja)(recoveredValue86));
         ((com.spire.presentation.packages.sprdrja)(recoveredValue77)).spr_u2157__u2508_((com.spire.presentation.packages.sprsuja)(recoveredValue86), (com.spire.presentation.packages.sprsuja)(recoveredValue20));
         com.spire.presentation.packages.sprfvja recoveredValue87 = ((com.spire.presentation.packages.sprsnba)(arg2)).spr_u2154__u3004_((com.spire.presentation.packages.sprdrja)(recoveredValue77));
         com.spire.presentation.packages.sprfvja recoveredValue88 = recoveredValue87;
         ((com.spire.presentation.packages.sprdrja)(recoveredValue77)).spr_u251B__u233C__uFEFF__u2014_((com.spire.presentation.packages.sprfvja)(recoveredValue87));
         com.spire.presentation.packages.sprhbja recoveredValue90 = new com.spire.presentation.packages.sprhbja((com.spire.presentation.packages.sprdrja)(recoveredValue77));
         com.spire.presentation.packages.sprhbja recoveredValue91 = recoveredValue90;
         ((com.spire.presentation.packages.sprhbja)(recoveredValue91)).spr_u2505__u232D__uFEFF__u2014_((com.spire.presentation.packages.sprdrja)(recoveredValue1));
         com.spire.presentation.packages.sprcaa recoveredValue92 = ((com.spire.presentation.packages.sprxaa)(arg0)).spr_u2501__u00B6_();
         boolean recoveredValue93 = ((com.spire.presentation.packages.sprcaa)(recoveredValue92)).spr_u322E__u20DE__u2122_((com.spire.presentation.packages.sprhbja)(recoveredValue91));
         if ((recoveredValue93 ? 1 : 0) == 0) {
            return;
         } else {
            float recoveredValue94 = ((com.spire.presentation.packages.sprsuja)(recoveredValue86)).spr_u2546__uFEFF__u2014_();
            float recoveredValue95 = ((com.spire.presentation.packages.sprsuja)(arg4)).spr_u2546__uFEFF__u2014_();
            int recoveredValue96 = (recoveredValue94 < recoveredValue95 ? -1 : recoveredValue94 == recoveredValue95 ? 0 : 1);
            if (!(recoveredValue96 > 0)) {
               com.spire.presentation.packages.sprdrja recoveredValue98 = new com.spire.presentation.packages.sprdrja();
               com.spire.presentation.packages.sprdrja recoveredValue99 = recoveredValue98;
               ((com.spire.presentation.packages.sprdrja)(recoveredValue99)).spr_u2157__u2508_((com.spire.presentation.packages.sprsuja)(recoveredValue64), (com.spire.presentation.packages.sprsuja)(recoveredValue86));
               ((com.spire.presentation.packages.sprdrja)(recoveredValue99)).spr_u2157__u2508_((com.spire.presentation.packages.sprsuja)(recoveredValue86), (com.spire.presentation.packages.sprsuja)(arg4));
               com.spire.presentation.packages.sprfvja recoveredValue100 = ((com.spire.presentation.packages.sprsnba)(arg2)).spr_u2154__u3004_((com.spire.presentation.packages.sprdrja)(recoveredValue77));
               com.spire.presentation.packages.sprfvja recoveredValue101 = recoveredValue100;
               ((com.spire.presentation.packages.sprxaa)(arg0)).spr_u2446__u00B6_((com.spire.presentation.packages.sprfvja)(recoveredValue101), (com.spire.presentation.packages.sprdrja)(recoveredValue99));
               return;
            }
            return;
         }
         }
         case 2: {
         com.spire.presentation.packages.sprsuja recoveredValue106 = new com.spire.presentation.packages.sprsuja((float)((((((com.spire.presentation.packages.sprsuja)(recoveredValue64)).spr_u2546__uFEFF__u2014_()) + recoveredValue6))), (float)((((com.spire.presentation.packages.sprsuja)(recoveredValue64)).spr_u3181_())));
         com.spire.presentation.packages.sprsuja recoveredValue107 = recoveredValue106;
         ((com.spire.presentation.packages.sprdrja)(recoveredValue77)).spr_u2157__u2508_((com.spire.presentation.packages.sprsuja)(recoveredValue64), (com.spire.presentation.packages.sprsuja)(recoveredValue107));
         ((com.spire.presentation.packages.sprdrja)(recoveredValue77)).spr_u2157__u2508_((com.spire.presentation.packages.sprsuja)(recoveredValue107), (com.spire.presentation.packages.sprsuja)(recoveredValue20));
         com.spire.presentation.packages.sprfvja recoveredValue108 = ((com.spire.presentation.packages.sprsnba)(arg2)).spr_u2154__u3004_((com.spire.presentation.packages.sprdrja)(recoveredValue77));
         com.spire.presentation.packages.sprfvja recoveredValue109 = recoveredValue108;
         ((com.spire.presentation.packages.sprdrja)(recoveredValue77)).spr_u251B__u233C__uFEFF__u2014_((com.spire.presentation.packages.sprfvja)(recoveredValue108));
         com.spire.presentation.packages.sprhbja recoveredValue111 = new com.spire.presentation.packages.sprhbja((com.spire.presentation.packages.sprdrja)(recoveredValue77));
         com.spire.presentation.packages.sprhbja recoveredValue112 = recoveredValue111;
         ((com.spire.presentation.packages.sprhbja)(recoveredValue112)).spr_u2505__u232D__uFEFF__u2014_((com.spire.presentation.packages.sprdrja)(recoveredValue1));
         com.spire.presentation.packages.sprcaa recoveredValue113 = ((com.spire.presentation.packages.sprxaa)(arg0)).spr_u2501__u00B6_();
         boolean recoveredValue114 = ((com.spire.presentation.packages.sprcaa)(recoveredValue113)).spr_u322E__u20DE__u2122_((com.spire.presentation.packages.sprhbja)(recoveredValue112));
         if ((recoveredValue114 ? 1 : 0) == 0) {
            com.spire.presentation.packages.sprdrja recoveredValue116 = new com.spire.presentation.packages.sprdrja();
            com.spire.presentation.packages.sprdrja recoveredValue117 = recoveredValue116;
            com.spire.presentation.packages.sprsuja recoveredValue122 = new com.spire.presentation.packages.sprsuja((float)((((com.spire.presentation.packages.sprsuja)(recoveredValue72)).spr_u2546__uFEFF__u2014_())), (float)((((((com.spire.presentation.packages.sprsuja)(recoveredValue72)).spr_u3181_()) + recoveredValue6))));
            com.spire.presentation.packages.sprsuja recoveredValue123 = recoveredValue122;
            ((com.spire.presentation.packages.sprdrja)(recoveredValue117)).spr_u2157__u2508_((com.spire.presentation.packages.sprsuja)(recoveredValue72), (com.spire.presentation.packages.sprsuja)(recoveredValue123));
            ((com.spire.presentation.packages.sprdrja)(recoveredValue117)).spr_u2157__u2508_((com.spire.presentation.packages.sprsuja)(recoveredValue123), (com.spire.presentation.packages.sprsuja)(recoveredValue20));
            com.spire.presentation.packages.sprfvja recoveredValue124 = ((com.spire.presentation.packages.sprsnba)(arg2)).spr_u2154__u3004_((com.spire.presentation.packages.sprdrja)(recoveredValue117));
            com.spire.presentation.packages.sprfvja recoveredValue125 = recoveredValue124;
            ((com.spire.presentation.packages.sprdrja)(recoveredValue117)).spr_u251B__u233C__uFEFF__u2014_((com.spire.presentation.packages.sprfvja)(recoveredValue124));
            com.spire.presentation.packages.sprhbja recoveredValue127 = new com.spire.presentation.packages.sprhbja((com.spire.presentation.packages.sprdrja)(recoveredValue117));
            com.spire.presentation.packages.sprhbja recoveredValue128 = recoveredValue127;
            ((com.spire.presentation.packages.sprhbja)(recoveredValue128)).spr_u2505__u232D__uFEFF__u2014_((com.spire.presentation.packages.sprdrja)(recoveredValue1));
            com.spire.presentation.packages.sprcaa recoveredValue129 = ((com.spire.presentation.packages.sprxaa)(arg0)).spr_u2501__u00B6_();
            boolean recoveredValue130 = ((com.spire.presentation.packages.sprcaa)(recoveredValue129)).spr_u322E__u20DE__u2122_((com.spire.presentation.packages.sprhbja)(recoveredValue128));
            if ((recoveredValue130 ? 1 : 0) == 0) {
               return;
            } else {
               float recoveredValue131 = ((com.spire.presentation.packages.sprsuja)(recoveredValue123)).spr_u3181_();
               float recoveredValue132 = ((com.spire.presentation.packages.sprsuja)(arg4)).spr_u3181_();
               int recoveredValue133 = (recoveredValue131 < recoveredValue132 ? -1 : recoveredValue131 == recoveredValue132 ? 0 : 1);
               if (!(recoveredValue133 > 0)) {
                  com.spire.presentation.packages.sprdrja recoveredValue135 = new com.spire.presentation.packages.sprdrja();
                  com.spire.presentation.packages.sprdrja recoveredValue136 = recoveredValue135;
                  ((com.spire.presentation.packages.sprdrja)(recoveredValue136)).spr_u2157__u2508_((com.spire.presentation.packages.sprsuja)(recoveredValue72), (com.spire.presentation.packages.sprsuja)(recoveredValue123));
                  ((com.spire.presentation.packages.sprdrja)(recoveredValue136)).spr_u2157__u2508_((com.spire.presentation.packages.sprsuja)(recoveredValue123), (com.spire.presentation.packages.sprsuja)(arg4));
                  com.spire.presentation.packages.sprfvja recoveredValue137 = ((com.spire.presentation.packages.sprsnba)(arg2)).spr_u2154__u3004_((com.spire.presentation.packages.sprdrja)(recoveredValue117));
                  com.spire.presentation.packages.sprfvja recoveredValue138 = recoveredValue137;
                  ((com.spire.presentation.packages.sprxaa)(arg0)).spr_u2446__u00B6_((com.spire.presentation.packages.sprfvja)(recoveredValue138), (com.spire.presentation.packages.sprdrja)(recoveredValue136));
                  return;
               }
               return;
            }
         } else {
            float recoveredValue139 = ((com.spire.presentation.packages.sprsuja)(recoveredValue107)).spr_u2546__uFEFF__u2014_();
            float recoveredValue140 = ((com.spire.presentation.packages.sprsuja)(arg4)).spr_u2546__uFEFF__u2014_();
            int recoveredValue141 = (recoveredValue139 < recoveredValue140 ? -1 : recoveredValue139 == recoveredValue140 ? 0 : 1);
            if (!(recoveredValue141 > 0)) {
               com.spire.presentation.packages.sprdrja recoveredValue143 = new com.spire.presentation.packages.sprdrja();
               com.spire.presentation.packages.sprdrja recoveredValue144 = recoveredValue143;
               ((com.spire.presentation.packages.sprdrja)(recoveredValue144)).spr_u2157__u2508_((com.spire.presentation.packages.sprsuja)(recoveredValue64), (com.spire.presentation.packages.sprsuja)(recoveredValue107));
               ((com.spire.presentation.packages.sprdrja)(recoveredValue144)).spr_u2157__u2508_((com.spire.presentation.packages.sprsuja)(recoveredValue107), (com.spire.presentation.packages.sprsuja)(arg4));
               com.spire.presentation.packages.sprfvja recoveredValue145 = ((com.spire.presentation.packages.sprsnba)(arg2)).spr_u2154__u3004_((com.spire.presentation.packages.sprdrja)(recoveredValue77));
               com.spire.presentation.packages.sprfvja recoveredValue146 = recoveredValue145;
               ((com.spire.presentation.packages.sprxaa)(arg0)).spr_u2446__u00B6_((com.spire.presentation.packages.sprfvja)(recoveredValue146), (com.spire.presentation.packages.sprdrja)(recoveredValue144));
               return;
            }
            com.spire.presentation.packages.sprdrja recoveredValue148 = new com.spire.presentation.packages.sprdrja();
            com.spire.presentation.packages.sprdrja recoveredValue149 = recoveredValue148;
            com.spire.presentation.packages.sprsuja recoveredValue154 = new com.spire.presentation.packages.sprsuja((float)((((com.spire.presentation.packages.sprsuja)(recoveredValue72)).spr_u2546__uFEFF__u2014_())), (float)((((((com.spire.presentation.packages.sprsuja)(recoveredValue72)).spr_u3181_()) + recoveredValue6))));
            com.spire.presentation.packages.sprsuja recoveredValue155 = recoveredValue154;
            ((com.spire.presentation.packages.sprdrja)(recoveredValue149)).spr_u2157__u2508_((com.spire.presentation.packages.sprsuja)(recoveredValue72), (com.spire.presentation.packages.sprsuja)(recoveredValue155));
            ((com.spire.presentation.packages.sprdrja)(recoveredValue149)).spr_u2157__u2508_((com.spire.presentation.packages.sprsuja)(recoveredValue155), (com.spire.presentation.packages.sprsuja)(recoveredValue20));
            com.spire.presentation.packages.sprfvja recoveredValue156 = ((com.spire.presentation.packages.sprsnba)(arg2)).spr_u2154__u3004_((com.spire.presentation.packages.sprdrja)(recoveredValue149));
            com.spire.presentation.packages.sprfvja recoveredValue157 = recoveredValue156;
            ((com.spire.presentation.packages.sprdrja)(recoveredValue149)).spr_u251B__u233C__uFEFF__u2014_((com.spire.presentation.packages.sprfvja)(recoveredValue156));
            com.spire.presentation.packages.sprhbja recoveredValue159 = new com.spire.presentation.packages.sprhbja((com.spire.presentation.packages.sprdrja)(recoveredValue149));
            com.spire.presentation.packages.sprhbja recoveredValue160 = recoveredValue159;
            ((com.spire.presentation.packages.sprhbja)(recoveredValue160)).spr_u2505__u232D__uFEFF__u2014_((com.spire.presentation.packages.sprdrja)(recoveredValue1));
            com.spire.presentation.packages.sprcaa recoveredValue161 = ((com.spire.presentation.packages.sprxaa)(arg0)).spr_u2501__u00B6_();
            boolean recoveredValue162 = ((com.spire.presentation.packages.sprcaa)(recoveredValue161)).spr_u322E__u20DE__u2122_((com.spire.presentation.packages.sprhbja)(recoveredValue160));
            if ((recoveredValue162 ? 1 : 0) == 0) {
               return;
            } else {
               float recoveredValue163 = ((com.spire.presentation.packages.sprsuja)(recoveredValue155)).spr_u3181_();
               float recoveredValue164 = ((com.spire.presentation.packages.sprsuja)(arg4)).spr_u3181_();
               int recoveredValue165 = (recoveredValue163 < recoveredValue164 ? -1 : recoveredValue163 == recoveredValue164 ? 0 : 1);
               if (!(recoveredValue165 > 0)) {
                  com.spire.presentation.packages.sprdrja recoveredValue167 = new com.spire.presentation.packages.sprdrja();
                  com.spire.presentation.packages.sprdrja recoveredValue168 = recoveredValue167;
                  ((com.spire.presentation.packages.sprdrja)(recoveredValue168)).spr_u2157__u2508_((com.spire.presentation.packages.sprsuja)(recoveredValue72), (com.spire.presentation.packages.sprsuja)(recoveredValue155));
                  ((com.spire.presentation.packages.sprdrja)(recoveredValue168)).spr_u2157__u2508_((com.spire.presentation.packages.sprsuja)(recoveredValue155), (com.spire.presentation.packages.sprsuja)(arg4));
                  com.spire.presentation.packages.sprfvja recoveredValue169 = ((com.spire.presentation.packages.sprsnba)(arg2)).spr_u2154__u3004_((com.spire.presentation.packages.sprdrja)(recoveredValue149));
                  com.spire.presentation.packages.sprfvja recoveredValue170 = recoveredValue169;
                  ((com.spire.presentation.packages.sprxaa)(arg0)).spr_u2446__u00B6_((com.spire.presentation.packages.sprfvja)(recoveredValue170), (com.spire.presentation.packages.sprdrja)(recoveredValue168));
                  return;
               }
               return;
            }
         }
         }
         case 3: {
         com.spire.presentation.packages.sprdrja recoveredValue172 = new com.spire.presentation.packages.sprdrja();
         com.spire.presentation.packages.sprdrja recoveredValue173 = recoveredValue172;
         com.spire.presentation.packages.sprsuja recoveredValue178 = new com.spire.presentation.packages.sprsuja((float)((((com.spire.presentation.packages.sprsuja)(recoveredValue72)).spr_u2546__uFEFF__u2014_())), (float)((((((com.spire.presentation.packages.sprsuja)(recoveredValue72)).spr_u3181_()) + recoveredValue6))));
         com.spire.presentation.packages.sprsuja recoveredValue179 = recoveredValue178;
         ((com.spire.presentation.packages.sprdrja)(recoveredValue173)).spr_u2157__u2508_((com.spire.presentation.packages.sprsuja)(recoveredValue72), (com.spire.presentation.packages.sprsuja)(recoveredValue179));
         ((com.spire.presentation.packages.sprdrja)(recoveredValue173)).spr_u2157__u2508_((com.spire.presentation.packages.sprsuja)(recoveredValue179), (com.spire.presentation.packages.sprsuja)(recoveredValue20));
         com.spire.presentation.packages.sprfvja recoveredValue180 = ((com.spire.presentation.packages.sprsnba)(arg2)).spr_u2154__u3004_((com.spire.presentation.packages.sprdrja)(recoveredValue173));
         com.spire.presentation.packages.sprfvja recoveredValue181 = recoveredValue180;
         ((com.spire.presentation.packages.sprdrja)(recoveredValue173)).spr_u251B__u233C__uFEFF__u2014_((com.spire.presentation.packages.sprfvja)(recoveredValue180));
         com.spire.presentation.packages.sprhbja recoveredValue183 = new com.spire.presentation.packages.sprhbja((com.spire.presentation.packages.sprdrja)(recoveredValue173));
         com.spire.presentation.packages.sprhbja recoveredValue184 = recoveredValue183;
         ((com.spire.presentation.packages.sprhbja)(recoveredValue184)).spr_u2505__u232D__uFEFF__u2014_((com.spire.presentation.packages.sprdrja)(recoveredValue1));
         com.spire.presentation.packages.sprcaa recoveredValue185 = ((com.spire.presentation.packages.sprxaa)(arg0)).spr_u2501__u00B6_();
         boolean recoveredValue186 = ((com.spire.presentation.packages.sprcaa)(recoveredValue185)).spr_u322E__u20DE__u2122_((com.spire.presentation.packages.sprhbja)(recoveredValue184));
         if ((recoveredValue186 ? 1 : 0) == 0) {
            return;
         } else {
            float recoveredValue187 = ((com.spire.presentation.packages.sprsuja)(recoveredValue179)).spr_u3181_();
            float recoveredValue188 = ((com.spire.presentation.packages.sprsuja)(arg4)).spr_u3181_();
            int recoveredValue189 = (recoveredValue187 < recoveredValue188 ? -1 : recoveredValue187 == recoveredValue188 ? 0 : 1);
            if (!(recoveredValue189 > 0)) {
               com.spire.presentation.packages.sprdrja recoveredValue191 = new com.spire.presentation.packages.sprdrja();
               com.spire.presentation.packages.sprdrja recoveredValue192 = recoveredValue191;
               ((com.spire.presentation.packages.sprdrja)(recoveredValue192)).spr_u2157__u2508_((com.spire.presentation.packages.sprsuja)(recoveredValue72), (com.spire.presentation.packages.sprsuja)(recoveredValue179));
               ((com.spire.presentation.packages.sprdrja)(recoveredValue192)).spr_u2157__u2508_((com.spire.presentation.packages.sprsuja)(recoveredValue179), (com.spire.presentation.packages.sprsuja)(arg4));
               com.spire.presentation.packages.sprfvja recoveredValue193 = ((com.spire.presentation.packages.sprsnba)(arg2)).spr_u2154__u3004_((com.spire.presentation.packages.sprdrja)(recoveredValue173));
               com.spire.presentation.packages.sprfvja recoveredValue194 = recoveredValue193;
               ((com.spire.presentation.packages.sprxaa)(arg0)).spr_u2446__u00B6_((com.spire.presentation.packages.sprfvja)(recoveredValue194), (com.spire.presentation.packages.sprdrja)(recoveredValue192));
               return;
            }
            return;
         }
         }
         case 4: {
         com.spire.presentation.packages.sprdrja recoveredValue196 = new com.spire.presentation.packages.sprdrja();
         com.spire.presentation.packages.sprdrja recoveredValue197 = recoveredValue196;
         com.spire.presentation.packages.sprsuja recoveredValue202 = new com.spire.presentation.packages.sprsuja((float)((((((com.spire.presentation.packages.sprsuja)(recoveredValue48)).spr_u2546__uFEFF__u2014_()) - recoveredValue6))), (float)((((com.spire.presentation.packages.sprsuja)(recoveredValue48)).spr_u3181_())));
         com.spire.presentation.packages.sprsuja recoveredValue203 = recoveredValue202;
         ((com.spire.presentation.packages.sprdrja)(recoveredValue197)).spr_u2157__u2508_((com.spire.presentation.packages.sprsuja)(recoveredValue48), (com.spire.presentation.packages.sprsuja)(recoveredValue203));
         ((com.spire.presentation.packages.sprdrja)(recoveredValue197)).spr_u2157__u2508_((com.spire.presentation.packages.sprsuja)(recoveredValue203), (com.spire.presentation.packages.sprsuja)(recoveredValue20));
         com.spire.presentation.packages.sprfvja recoveredValue204 = ((com.spire.presentation.packages.sprsnba)(arg2)).spr_u2154__u3004_((com.spire.presentation.packages.sprdrja)(recoveredValue197));
         com.spire.presentation.packages.sprfvja recoveredValue205 = recoveredValue204;
         ((com.spire.presentation.packages.sprdrja)(recoveredValue197)).spr_u251B__u233C__uFEFF__u2014_((com.spire.presentation.packages.sprfvja)(recoveredValue204));
         com.spire.presentation.packages.sprhbja recoveredValue207 = new com.spire.presentation.packages.sprhbja((com.spire.presentation.packages.sprdrja)(recoveredValue197));
         com.spire.presentation.packages.sprhbja recoveredValue208 = recoveredValue207;
         ((com.spire.presentation.packages.sprhbja)(recoveredValue208)).spr_u2505__u232D__uFEFF__u2014_((com.spire.presentation.packages.sprdrja)(recoveredValue1));
         com.spire.presentation.packages.sprcaa recoveredValue209 = ((com.spire.presentation.packages.sprxaa)(arg0)).spr_u2501__u00B6_();
         boolean recoveredValue210 = ((com.spire.presentation.packages.sprcaa)(recoveredValue209)).spr_u322E__u20DE__u2122_((com.spire.presentation.packages.sprhbja)(recoveredValue208));
         if ((recoveredValue210 ? 1 : 0) == 0) {
            com.spire.presentation.packages.sprdrja recoveredValue212 = new com.spire.presentation.packages.sprdrja();
            com.spire.presentation.packages.sprdrja recoveredValue213 = recoveredValue212;
            com.spire.presentation.packages.sprsuja recoveredValue218 = new com.spire.presentation.packages.sprsuja((float)((((com.spire.presentation.packages.sprsuja)(recoveredValue72)).spr_u2546__uFEFF__u2014_())), (float)((((((com.spire.presentation.packages.sprsuja)(recoveredValue72)).spr_u3181_()) + recoveredValue6))));
            com.spire.presentation.packages.sprsuja recoveredValue219 = recoveredValue218;
            ((com.spire.presentation.packages.sprdrja)(recoveredValue213)).spr_u2157__u2508_((com.spire.presentation.packages.sprsuja)(recoveredValue72), (com.spire.presentation.packages.sprsuja)(recoveredValue219));
            ((com.spire.presentation.packages.sprdrja)(recoveredValue213)).spr_u2157__u2508_((com.spire.presentation.packages.sprsuja)(recoveredValue219), (com.spire.presentation.packages.sprsuja)(recoveredValue20));
            com.spire.presentation.packages.sprfvja recoveredValue220 = ((com.spire.presentation.packages.sprsnba)(arg2)).spr_u2154__u3004_((com.spire.presentation.packages.sprdrja)(recoveredValue213));
            com.spire.presentation.packages.sprfvja recoveredValue221 = recoveredValue220;
            ((com.spire.presentation.packages.sprdrja)(recoveredValue213)).spr_u251B__u233C__uFEFF__u2014_((com.spire.presentation.packages.sprfvja)(recoveredValue220));
            com.spire.presentation.packages.sprhbja recoveredValue223 = new com.spire.presentation.packages.sprhbja((com.spire.presentation.packages.sprdrja)(recoveredValue213));
            com.spire.presentation.packages.sprhbja recoveredValue224 = recoveredValue223;
            ((com.spire.presentation.packages.sprhbja)(recoveredValue224)).spr_u2505__u232D__uFEFF__u2014_((com.spire.presentation.packages.sprdrja)(recoveredValue1));
            com.spire.presentation.packages.sprcaa recoveredValue225 = ((com.spire.presentation.packages.sprxaa)(arg0)).spr_u2501__u00B6_();
            boolean recoveredValue226 = ((com.spire.presentation.packages.sprcaa)(recoveredValue225)).spr_u322E__u20DE__u2122_((com.spire.presentation.packages.sprhbja)(recoveredValue224));
            if ((recoveredValue226 ? 1 : 0) == 0) {
               return;
            } else {
               float recoveredValue227 = ((com.spire.presentation.packages.sprsuja)(recoveredValue219)).spr_u3181_();
               float recoveredValue228 = ((com.spire.presentation.packages.sprsuja)(arg4)).spr_u3181_();
               int recoveredValue229 = (recoveredValue227 < recoveredValue228 ? -1 : recoveredValue227 == recoveredValue228 ? 0 : 1);
               if (!(recoveredValue229 > 0)) {
                  com.spire.presentation.packages.sprdrja recoveredValue231 = new com.spire.presentation.packages.sprdrja();
                  com.spire.presentation.packages.sprdrja recoveredValue232 = recoveredValue231;
                  ((com.spire.presentation.packages.sprdrja)(recoveredValue232)).spr_u2157__u2508_((com.spire.presentation.packages.sprsuja)(recoveredValue72), (com.spire.presentation.packages.sprsuja)(recoveredValue219));
                  ((com.spire.presentation.packages.sprdrja)(recoveredValue232)).spr_u2157__u2508_((com.spire.presentation.packages.sprsuja)(recoveredValue219), (com.spire.presentation.packages.sprsuja)(arg4));
                  com.spire.presentation.packages.sprfvja recoveredValue233 = ((com.spire.presentation.packages.sprsnba)(arg2)).spr_u2154__u3004_((com.spire.presentation.packages.sprdrja)(recoveredValue213));
                  com.spire.presentation.packages.sprfvja recoveredValue234 = recoveredValue233;
                  ((com.spire.presentation.packages.sprxaa)(arg0)).spr_u2446__u00B6_((com.spire.presentation.packages.sprfvja)(recoveredValue234), (com.spire.presentation.packages.sprdrja)(recoveredValue232));
                  return;
               }
               return;
            }
         } else {
            float recoveredValue235 = ((com.spire.presentation.packages.sprsuja)(recoveredValue203)).spr_u2546__uFEFF__u2014_();
            float recoveredValue236 = ((com.spire.presentation.packages.sprsuja)(arg4)).spr_u2546__uFEFF__u2014_();
            int recoveredValue237 = (recoveredValue235 > recoveredValue236 ? 1 : recoveredValue235 == recoveredValue236 ? 0 : -1);
            if (!(recoveredValue237 < 0)) {
               com.spire.presentation.packages.sprdrja recoveredValue239 = new com.spire.presentation.packages.sprdrja();
               com.spire.presentation.packages.sprdrja recoveredValue240 = recoveredValue239;
               ((com.spire.presentation.packages.sprdrja)(recoveredValue240)).spr_u2157__u2508_((com.spire.presentation.packages.sprsuja)(recoveredValue48), (com.spire.presentation.packages.sprsuja)(recoveredValue203));
               ((com.spire.presentation.packages.sprdrja)(recoveredValue240)).spr_u2157__u2508_((com.spire.presentation.packages.sprsuja)(recoveredValue203), (com.spire.presentation.packages.sprsuja)(arg4));
               com.spire.presentation.packages.sprfvja recoveredValue241 = ((com.spire.presentation.packages.sprsnba)(arg2)).spr_u2154__u3004_((com.spire.presentation.packages.sprdrja)(recoveredValue197));
               com.spire.presentation.packages.sprfvja recoveredValue242 = recoveredValue241;
               ((com.spire.presentation.packages.sprxaa)(arg0)).spr_u2446__u00B6_((com.spire.presentation.packages.sprfvja)(recoveredValue242), (com.spire.presentation.packages.sprdrja)(recoveredValue240));
               return;
            }
            com.spire.presentation.packages.sprdrja recoveredValue244 = new com.spire.presentation.packages.sprdrja();
            com.spire.presentation.packages.sprdrja recoveredValue245 = recoveredValue244;
            com.spire.presentation.packages.sprsuja recoveredValue250 = new com.spire.presentation.packages.sprsuja((float)((((com.spire.presentation.packages.sprsuja)(recoveredValue72)).spr_u2546__uFEFF__u2014_())), (float)((((((com.spire.presentation.packages.sprsuja)(recoveredValue72)).spr_u3181_()) + recoveredValue6))));
            com.spire.presentation.packages.sprsuja recoveredValue251 = recoveredValue250;
            ((com.spire.presentation.packages.sprdrja)(recoveredValue245)).spr_u2157__u2508_((com.spire.presentation.packages.sprsuja)(recoveredValue72), (com.spire.presentation.packages.sprsuja)(recoveredValue251));
            ((com.spire.presentation.packages.sprdrja)(recoveredValue245)).spr_u2157__u2508_((com.spire.presentation.packages.sprsuja)(recoveredValue251), (com.spire.presentation.packages.sprsuja)(recoveredValue20));
            com.spire.presentation.packages.sprfvja recoveredValue252 = ((com.spire.presentation.packages.sprsnba)(arg2)).spr_u2154__u3004_((com.spire.presentation.packages.sprdrja)(recoveredValue245));
            com.spire.presentation.packages.sprfvja recoveredValue253 = recoveredValue252;
            ((com.spire.presentation.packages.sprdrja)(recoveredValue245)).spr_u251B__u233C__uFEFF__u2014_((com.spire.presentation.packages.sprfvja)(recoveredValue252));
            com.spire.presentation.packages.sprhbja recoveredValue255 = new com.spire.presentation.packages.sprhbja((com.spire.presentation.packages.sprdrja)(recoveredValue245));
            com.spire.presentation.packages.sprhbja recoveredValue256 = recoveredValue255;
            ((com.spire.presentation.packages.sprhbja)(recoveredValue256)).spr_u2505__u232D__uFEFF__u2014_((com.spire.presentation.packages.sprdrja)(recoveredValue1));
            com.spire.presentation.packages.sprcaa recoveredValue257 = ((com.spire.presentation.packages.sprxaa)(arg0)).spr_u2501__u00B6_();
            boolean recoveredValue258 = ((com.spire.presentation.packages.sprcaa)(recoveredValue257)).spr_u322E__u20DE__u2122_((com.spire.presentation.packages.sprhbja)(recoveredValue256));
            if ((recoveredValue258 ? 1 : 0) == 0) {
               return;
            } else {
               float recoveredValue259 = ((com.spire.presentation.packages.sprsuja)(recoveredValue251)).spr_u3181_();
               float recoveredValue260 = ((com.spire.presentation.packages.sprsuja)(arg4)).spr_u3181_();
               int recoveredValue261 = (recoveredValue259 < recoveredValue260 ? -1 : recoveredValue259 == recoveredValue260 ? 0 : 1);
               if (!(recoveredValue261 > 0)) {
                  com.spire.presentation.packages.sprdrja recoveredValue263 = new com.spire.presentation.packages.sprdrja();
                  com.spire.presentation.packages.sprdrja recoveredValue264 = recoveredValue263;
                  ((com.spire.presentation.packages.sprdrja)(recoveredValue264)).spr_u2157__u2508_((com.spire.presentation.packages.sprsuja)(recoveredValue72), (com.spire.presentation.packages.sprsuja)(recoveredValue251));
                  ((com.spire.presentation.packages.sprdrja)(recoveredValue264)).spr_u2157__u2508_((com.spire.presentation.packages.sprsuja)(recoveredValue251), (com.spire.presentation.packages.sprsuja)(arg4));
                  com.spire.presentation.packages.sprfvja recoveredValue265 = ((com.spire.presentation.packages.sprsnba)(arg2)).spr_u2154__u3004_((com.spire.presentation.packages.sprdrja)(recoveredValue245));
                  com.spire.presentation.packages.sprfvja recoveredValue266 = recoveredValue265;
                  ((com.spire.presentation.packages.sprxaa)(arg0)).spr_u2446__u00B6_((com.spire.presentation.packages.sprfvja)(recoveredValue266), (com.spire.presentation.packages.sprdrja)(recoveredValue264));
                  return;
               }
               return;
            }
         }
         }
         case 5: {
         com.spire.presentation.packages.sprdrja recoveredValue268 = new com.spire.presentation.packages.sprdrja();
         com.spire.presentation.packages.sprdrja recoveredValue269 = recoveredValue268;
         com.spire.presentation.packages.sprsuja recoveredValue274 = new com.spire.presentation.packages.sprsuja((float)((((((com.spire.presentation.packages.sprsuja)(recoveredValue48)).spr_u2546__uFEFF__u2014_()) - recoveredValue6))), (float)((((com.spire.presentation.packages.sprsuja)(recoveredValue48)).spr_u3181_())));
         com.spire.presentation.packages.sprsuja recoveredValue275 = recoveredValue274;
         ((com.spire.presentation.packages.sprdrja)(recoveredValue269)).spr_u2157__u2508_((com.spire.presentation.packages.sprsuja)(recoveredValue48), (com.spire.presentation.packages.sprsuja)(recoveredValue275));
         ((com.spire.presentation.packages.sprdrja)(recoveredValue269)).spr_u2157__u2508_((com.spire.presentation.packages.sprsuja)(recoveredValue275), (com.spire.presentation.packages.sprsuja)(recoveredValue20));
         com.spire.presentation.packages.sprfvja recoveredValue276 = ((com.spire.presentation.packages.sprsnba)(arg2)).spr_u2154__u3004_((com.spire.presentation.packages.sprdrja)(recoveredValue269));
         com.spire.presentation.packages.sprfvja recoveredValue277 = recoveredValue276;
         ((com.spire.presentation.packages.sprdrja)(recoveredValue269)).spr_u251B__u233C__uFEFF__u2014_((com.spire.presentation.packages.sprfvja)(recoveredValue276));
         com.spire.presentation.packages.sprhbja recoveredValue279 = new com.spire.presentation.packages.sprhbja((com.spire.presentation.packages.sprdrja)(recoveredValue269));
         com.spire.presentation.packages.sprhbja recoveredValue280 = recoveredValue279;
         ((com.spire.presentation.packages.sprhbja)(recoveredValue280)).spr_u2505__u232D__uFEFF__u2014_((com.spire.presentation.packages.sprdrja)(recoveredValue1));
         com.spire.presentation.packages.sprcaa recoveredValue281 = ((com.spire.presentation.packages.sprxaa)(arg0)).spr_u2501__u00B6_();
         boolean recoveredValue282 = ((com.spire.presentation.packages.sprcaa)(recoveredValue281)).spr_u322E__u20DE__u2122_((com.spire.presentation.packages.sprhbja)(recoveredValue280));
         if ((recoveredValue282 ? 1 : 0) == 0) {
            return;
         } else {
            float recoveredValue283 = ((com.spire.presentation.packages.sprsuja)(recoveredValue275)).spr_u2546__uFEFF__u2014_();
            float recoveredValue284 = ((com.spire.presentation.packages.sprsuja)(arg4)).spr_u2546__uFEFF__u2014_();
            int recoveredValue285 = (recoveredValue283 > recoveredValue284 ? 1 : recoveredValue283 == recoveredValue284 ? 0 : -1);
            if (!(recoveredValue285 < 0)) {
               com.spire.presentation.packages.sprdrja recoveredValue287 = new com.spire.presentation.packages.sprdrja();
               com.spire.presentation.packages.sprdrja recoveredValue288 = recoveredValue287;
               ((com.spire.presentation.packages.sprdrja)(recoveredValue288)).spr_u2157__u2508_((com.spire.presentation.packages.sprsuja)(recoveredValue48), (com.spire.presentation.packages.sprsuja)(recoveredValue275));
               ((com.spire.presentation.packages.sprdrja)(recoveredValue288)).spr_u2157__u2508_((com.spire.presentation.packages.sprsuja)(recoveredValue275), (com.spire.presentation.packages.sprsuja)(arg4));
               com.spire.presentation.packages.sprfvja recoveredValue289 = ((com.spire.presentation.packages.sprsnba)(arg2)).spr_u2154__u3004_((com.spire.presentation.packages.sprdrja)(recoveredValue269));
               com.spire.presentation.packages.sprfvja recoveredValue290 = recoveredValue289;
               ((com.spire.presentation.packages.sprxaa)(arg0)).spr_u2446__u00B6_((com.spire.presentation.packages.sprfvja)(recoveredValue290), (com.spire.presentation.packages.sprdrja)(recoveredValue288));
               return;
            }
            return;
         }
         }
         case 6: {
         com.spire.presentation.packages.sprdrja recoveredValue292 = new com.spire.presentation.packages.sprdrja();
         com.spire.presentation.packages.sprdrja recoveredValue293 = recoveredValue292;
         com.spire.presentation.packages.sprsuja recoveredValue298 = new com.spire.presentation.packages.sprsuja((float)((((((com.spire.presentation.packages.sprsuja)(recoveredValue48)).spr_u2546__uFEFF__u2014_()) - recoveredValue6))), (float)((((com.spire.presentation.packages.sprsuja)(recoveredValue48)).spr_u3181_())));
         com.spire.presentation.packages.sprsuja recoveredValue299 = recoveredValue298;
         ((com.spire.presentation.packages.sprdrja)(recoveredValue293)).spr_u2157__u2508_((com.spire.presentation.packages.sprsuja)(recoveredValue48), (com.spire.presentation.packages.sprsuja)(recoveredValue299));
         ((com.spire.presentation.packages.sprdrja)(recoveredValue293)).spr_u2157__u2508_((com.spire.presentation.packages.sprsuja)(recoveredValue299), (com.spire.presentation.packages.sprsuja)(recoveredValue20));
         com.spire.presentation.packages.sprfvja recoveredValue300 = ((com.spire.presentation.packages.sprsnba)(arg2)).spr_u2154__u3004_((com.spire.presentation.packages.sprdrja)(recoveredValue293));
         com.spire.presentation.packages.sprfvja recoveredValue301 = recoveredValue300;
         ((com.spire.presentation.packages.sprdrja)(recoveredValue293)).spr_u251B__u233C__uFEFF__u2014_((com.spire.presentation.packages.sprfvja)(recoveredValue300));
         com.spire.presentation.packages.sprhbja recoveredValue303 = new com.spire.presentation.packages.sprhbja((com.spire.presentation.packages.sprdrja)(recoveredValue293));
         com.spire.presentation.packages.sprhbja recoveredValue304 = recoveredValue303;
         ((com.spire.presentation.packages.sprhbja)(recoveredValue304)).spr_u2505__u232D__uFEFF__u2014_((com.spire.presentation.packages.sprdrja)(recoveredValue1));
         com.spire.presentation.packages.sprcaa recoveredValue305 = ((com.spire.presentation.packages.sprxaa)(arg0)).spr_u2501__u00B6_();
         boolean recoveredValue306 = ((com.spire.presentation.packages.sprcaa)(recoveredValue305)).spr_u322E__u20DE__u2122_((com.spire.presentation.packages.sprhbja)(recoveredValue304));
         if ((recoveredValue306 ? 1 : 0) == 0) {
            com.spire.presentation.packages.sprdrja recoveredValue308 = new com.spire.presentation.packages.sprdrja();
            com.spire.presentation.packages.sprdrja recoveredValue309 = recoveredValue308;
            com.spire.presentation.packages.sprsuja recoveredValue314 = new com.spire.presentation.packages.sprsuja((float)((((com.spire.presentation.packages.sprsuja)(recoveredValue56)).spr_u2546__uFEFF__u2014_())), (float)((((((com.spire.presentation.packages.sprsuja)(recoveredValue56)).spr_u3181_()) - recoveredValue6))));
            com.spire.presentation.packages.sprsuja recoveredValue315 = recoveredValue314;
            ((com.spire.presentation.packages.sprdrja)(recoveredValue309)).spr_u2157__u2508_((com.spire.presentation.packages.sprsuja)(recoveredValue56), (com.spire.presentation.packages.sprsuja)(recoveredValue315));
            ((com.spire.presentation.packages.sprdrja)(recoveredValue309)).spr_u2157__u2508_((com.spire.presentation.packages.sprsuja)(recoveredValue315), (com.spire.presentation.packages.sprsuja)(recoveredValue20));
            com.spire.presentation.packages.sprfvja recoveredValue316 = ((com.spire.presentation.packages.sprsnba)(arg2)).spr_u2154__u3004_((com.spire.presentation.packages.sprdrja)(recoveredValue309));
            com.spire.presentation.packages.sprfvja recoveredValue317 = recoveredValue316;
            ((com.spire.presentation.packages.sprdrja)(recoveredValue309)).spr_u251B__u233C__uFEFF__u2014_((com.spire.presentation.packages.sprfvja)(recoveredValue316));
            com.spire.presentation.packages.sprhbja recoveredValue319 = new com.spire.presentation.packages.sprhbja((com.spire.presentation.packages.sprdrja)(recoveredValue309));
            com.spire.presentation.packages.sprhbja recoveredValue320 = recoveredValue319;
            ((com.spire.presentation.packages.sprhbja)(recoveredValue320)).spr_u2505__u232D__uFEFF__u2014_((com.spire.presentation.packages.sprdrja)(recoveredValue1));
            com.spire.presentation.packages.sprcaa recoveredValue321 = ((com.spire.presentation.packages.sprxaa)(arg0)).spr_u2501__u00B6_();
            boolean recoveredValue322 = ((com.spire.presentation.packages.sprcaa)(recoveredValue321)).spr_u322E__u20DE__u2122_((com.spire.presentation.packages.sprhbja)(recoveredValue320));
            if ((recoveredValue322 ? 1 : 0) == 0) {
               return;
            } else {
               float recoveredValue323 = ((com.spire.presentation.packages.sprsuja)(recoveredValue315)).spr_u3181_();
               float recoveredValue324 = ((com.spire.presentation.packages.sprsuja)(arg4)).spr_u3181_();
               int recoveredValue325 = (recoveredValue323 > recoveredValue324 ? 1 : recoveredValue323 == recoveredValue324 ? 0 : -1);
               if (!(recoveredValue325 < 0)) {
                  com.spire.presentation.packages.sprdrja recoveredValue327 = new com.spire.presentation.packages.sprdrja();
                  com.spire.presentation.packages.sprdrja recoveredValue328 = recoveredValue327;
                  ((com.spire.presentation.packages.sprdrja)(recoveredValue328)).spr_u2157__u2508_((com.spire.presentation.packages.sprsuja)(recoveredValue56), (com.spire.presentation.packages.sprsuja)(recoveredValue315));
                  ((com.spire.presentation.packages.sprdrja)(recoveredValue328)).spr_u2157__u2508_((com.spire.presentation.packages.sprsuja)(recoveredValue315), (com.spire.presentation.packages.sprsuja)(arg4));
                  com.spire.presentation.packages.sprfvja recoveredValue329 = ((com.spire.presentation.packages.sprsnba)(arg2)).spr_u2154__u3004_((com.spire.presentation.packages.sprdrja)(recoveredValue309));
                  com.spire.presentation.packages.sprfvja recoveredValue330 = recoveredValue329;
                  ((com.spire.presentation.packages.sprxaa)(arg0)).spr_u2446__u00B6_((com.spire.presentation.packages.sprfvja)(recoveredValue330), (com.spire.presentation.packages.sprdrja)(recoveredValue328));
                  return;
               }
               return;
            }
         } else {
            float recoveredValue331 = ((com.spire.presentation.packages.sprsuja)(recoveredValue299)).spr_u2546__uFEFF__u2014_();
            float recoveredValue332 = ((com.spire.presentation.packages.sprsuja)(arg4)).spr_u2546__uFEFF__u2014_();
            int recoveredValue333 = (recoveredValue331 > recoveredValue332 ? 1 : recoveredValue331 == recoveredValue332 ? 0 : -1);
            if (!(recoveredValue333 < 0)) {
               com.spire.presentation.packages.sprdrja recoveredValue335 = new com.spire.presentation.packages.sprdrja();
               com.spire.presentation.packages.sprdrja recoveredValue336 = recoveredValue335;
               ((com.spire.presentation.packages.sprdrja)(recoveredValue336)).spr_u2157__u2508_((com.spire.presentation.packages.sprsuja)(recoveredValue48), (com.spire.presentation.packages.sprsuja)(recoveredValue299));
               ((com.spire.presentation.packages.sprdrja)(recoveredValue336)).spr_u2157__u2508_((com.spire.presentation.packages.sprsuja)(recoveredValue299), (com.spire.presentation.packages.sprsuja)(arg4));
               com.spire.presentation.packages.sprfvja recoveredValue337 = ((com.spire.presentation.packages.sprsnba)(arg2)).spr_u2154__u3004_((com.spire.presentation.packages.sprdrja)(recoveredValue293));
               com.spire.presentation.packages.sprfvja recoveredValue338 = recoveredValue337;
               ((com.spire.presentation.packages.sprxaa)(arg0)).spr_u2446__u00B6_((com.spire.presentation.packages.sprfvja)(recoveredValue338), (com.spire.presentation.packages.sprdrja)(recoveredValue336));
               return;
            }
            com.spire.presentation.packages.sprdrja recoveredValue340 = new com.spire.presentation.packages.sprdrja();
            com.spire.presentation.packages.sprdrja recoveredValue341 = recoveredValue340;
            com.spire.presentation.packages.sprsuja recoveredValue346 = new com.spire.presentation.packages.sprsuja((float)((((com.spire.presentation.packages.sprsuja)(recoveredValue56)).spr_u2546__uFEFF__u2014_())), (float)((((((com.spire.presentation.packages.sprsuja)(recoveredValue56)).spr_u3181_()) - recoveredValue6))));
            com.spire.presentation.packages.sprsuja recoveredValue347 = recoveredValue346;
            ((com.spire.presentation.packages.sprdrja)(recoveredValue341)).spr_u2157__u2508_((com.spire.presentation.packages.sprsuja)(recoveredValue56), (com.spire.presentation.packages.sprsuja)(recoveredValue347));
            ((com.spire.presentation.packages.sprdrja)(recoveredValue341)).spr_u2157__u2508_((com.spire.presentation.packages.sprsuja)(recoveredValue347), (com.spire.presentation.packages.sprsuja)(recoveredValue20));
            com.spire.presentation.packages.sprfvja recoveredValue348 = ((com.spire.presentation.packages.sprsnba)(arg2)).spr_u2154__u3004_((com.spire.presentation.packages.sprdrja)(recoveredValue341));
            com.spire.presentation.packages.sprfvja recoveredValue349 = recoveredValue348;
            ((com.spire.presentation.packages.sprdrja)(recoveredValue341)).spr_u251B__u233C__uFEFF__u2014_((com.spire.presentation.packages.sprfvja)(recoveredValue348));
            com.spire.presentation.packages.sprhbja recoveredValue351 = new com.spire.presentation.packages.sprhbja((com.spire.presentation.packages.sprdrja)(recoveredValue341));
            com.spire.presentation.packages.sprhbja recoveredValue352 = recoveredValue351;
            ((com.spire.presentation.packages.sprhbja)(recoveredValue352)).spr_u2505__u232D__uFEFF__u2014_((com.spire.presentation.packages.sprdrja)(recoveredValue1));
            com.spire.presentation.packages.sprcaa recoveredValue353 = ((com.spire.presentation.packages.sprxaa)(arg0)).spr_u2501__u00B6_();
            boolean recoveredValue354 = ((com.spire.presentation.packages.sprcaa)(recoveredValue353)).spr_u322E__u20DE__u2122_((com.spire.presentation.packages.sprhbja)(recoveredValue352));
            if ((recoveredValue354 ? 1 : 0) == 0) {
               return;
            } else {
               float recoveredValue355 = ((com.spire.presentation.packages.sprsuja)(recoveredValue347)).spr_u3181_();
               float recoveredValue356 = ((com.spire.presentation.packages.sprsuja)(arg4)).spr_u3181_();
               int recoveredValue357 = (recoveredValue355 > recoveredValue356 ? 1 : recoveredValue355 == recoveredValue356 ? 0 : -1);
               if (!(recoveredValue357 < 0)) {
                  com.spire.presentation.packages.sprdrja recoveredValue359 = new com.spire.presentation.packages.sprdrja();
                  com.spire.presentation.packages.sprdrja recoveredValue360 = recoveredValue359;
                  ((com.spire.presentation.packages.sprdrja)(recoveredValue360)).spr_u2157__u2508_((com.spire.presentation.packages.sprsuja)(recoveredValue56), (com.spire.presentation.packages.sprsuja)(recoveredValue347));
                  ((com.spire.presentation.packages.sprdrja)(recoveredValue360)).spr_u2157__u2508_((com.spire.presentation.packages.sprsuja)(recoveredValue347), (com.spire.presentation.packages.sprsuja)(arg4));
                  com.spire.presentation.packages.sprfvja recoveredValue361 = ((com.spire.presentation.packages.sprsnba)(arg2)).spr_u2154__u3004_((com.spire.presentation.packages.sprdrja)(recoveredValue341));
                  com.spire.presentation.packages.sprfvja recoveredValue362 = recoveredValue361;
                  ((com.spire.presentation.packages.sprxaa)(arg0)).spr_u2446__u00B6_((com.spire.presentation.packages.sprfvja)(recoveredValue362), (com.spire.presentation.packages.sprdrja)(recoveredValue360));
                  return;
               }
               return;
            }
         }
         }
         case 7: {
         com.spire.presentation.packages.sprdrja recoveredValue364 = new com.spire.presentation.packages.sprdrja();
         com.spire.presentation.packages.sprdrja recoveredValue365 = recoveredValue364;
         com.spire.presentation.packages.sprsuja recoveredValue370 = new com.spire.presentation.packages.sprsuja((float)((((com.spire.presentation.packages.sprsuja)(recoveredValue56)).spr_u2546__uFEFF__u2014_())), (float)((((((com.spire.presentation.packages.sprsuja)(recoveredValue56)).spr_u3181_()) - recoveredValue6))));
         com.spire.presentation.packages.sprsuja recoveredValue371 = recoveredValue370;
         ((com.spire.presentation.packages.sprdrja)(recoveredValue365)).spr_u2157__u2508_((com.spire.presentation.packages.sprsuja)(recoveredValue56), (com.spire.presentation.packages.sprsuja)(recoveredValue371));
         ((com.spire.presentation.packages.sprdrja)(recoveredValue365)).spr_u2157__u2508_((com.spire.presentation.packages.sprsuja)(recoveredValue371), (com.spire.presentation.packages.sprsuja)(recoveredValue20));
         com.spire.presentation.packages.sprfvja recoveredValue372 = ((com.spire.presentation.packages.sprsnba)(arg2)).spr_u2154__u3004_((com.spire.presentation.packages.sprdrja)(recoveredValue365));
         com.spire.presentation.packages.sprfvja recoveredValue373 = recoveredValue372;
         ((com.spire.presentation.packages.sprdrja)(recoveredValue365)).spr_u251B__u233C__uFEFF__u2014_((com.spire.presentation.packages.sprfvja)(recoveredValue372));
         com.spire.presentation.packages.sprhbja recoveredValue375 = new com.spire.presentation.packages.sprhbja((com.spire.presentation.packages.sprdrja)(recoveredValue365));
         com.spire.presentation.packages.sprhbja recoveredValue376 = recoveredValue375;
         ((com.spire.presentation.packages.sprhbja)(recoveredValue376)).spr_u2505__u232D__uFEFF__u2014_((com.spire.presentation.packages.sprdrja)(recoveredValue1));
         com.spire.presentation.packages.sprcaa recoveredValue377 = ((com.spire.presentation.packages.sprxaa)(arg0)).spr_u2501__u00B6_();
         boolean recoveredValue378 = ((com.spire.presentation.packages.sprcaa)(recoveredValue377)).spr_u322E__u20DE__u2122_((com.spire.presentation.packages.sprhbja)(recoveredValue376));
         if ((recoveredValue378 ? 1 : 0) == 0) {
            return;
         } else {
            float recoveredValue379 = ((com.spire.presentation.packages.sprsuja)(recoveredValue371)).spr_u3181_();
            float recoveredValue380 = ((com.spire.presentation.packages.sprsuja)(arg4)).spr_u3181_();
            int recoveredValue381 = (recoveredValue379 > recoveredValue380 ? 1 : recoveredValue379 == recoveredValue380 ? 0 : -1);
            if (!(recoveredValue381 < 0)) {
               com.spire.presentation.packages.sprdrja recoveredValue383 = new com.spire.presentation.packages.sprdrja();
               com.spire.presentation.packages.sprdrja recoveredValue384 = recoveredValue383;
               ((com.spire.presentation.packages.sprdrja)(recoveredValue384)).spr_u2157__u2508_((com.spire.presentation.packages.sprsuja)(recoveredValue56), (com.spire.presentation.packages.sprsuja)(recoveredValue371));
               ((com.spire.presentation.packages.sprdrja)(recoveredValue384)).spr_u2157__u2508_((com.spire.presentation.packages.sprsuja)(recoveredValue371), (com.spire.presentation.packages.sprsuja)(arg4));
               com.spire.presentation.packages.sprfvja recoveredValue385 = ((com.spire.presentation.packages.sprsnba)(arg2)).spr_u2154__u3004_((com.spire.presentation.packages.sprdrja)(recoveredValue365));
               com.spire.presentation.packages.sprfvja recoveredValue386 = recoveredValue385;
               ((com.spire.presentation.packages.sprxaa)(arg0)).spr_u2446__u00B6_((com.spire.presentation.packages.sprfvja)(recoveredValue386), (com.spire.presentation.packages.sprdrja)(recoveredValue384));
               return;
            }
            return;
         }
         }
         case 8: {
         com.spire.presentation.packages.sprdrja recoveredValue388 = new com.spire.presentation.packages.sprdrja();
         com.spire.presentation.packages.sprdrja recoveredValue389 = recoveredValue388;
         com.spire.presentation.packages.sprsuja recoveredValue394 = new com.spire.presentation.packages.sprsuja((float)((((((com.spire.presentation.packages.sprsuja)(recoveredValue64)).spr_u2546__uFEFF__u2014_()) + recoveredValue6))), (float)((((com.spire.presentation.packages.sprsuja)(recoveredValue64)).spr_u3181_())));
         com.spire.presentation.packages.sprsuja recoveredValue395 = recoveredValue394;
         ((com.spire.presentation.packages.sprdrja)(recoveredValue389)).spr_u2157__u2508_((com.spire.presentation.packages.sprsuja)(recoveredValue64), (com.spire.presentation.packages.sprsuja)(recoveredValue395));
         ((com.spire.presentation.packages.sprdrja)(recoveredValue389)).spr_u2157__u2508_((com.spire.presentation.packages.sprsuja)(recoveredValue395), (com.spire.presentation.packages.sprsuja)(recoveredValue20));
         com.spire.presentation.packages.sprfvja recoveredValue396 = ((com.spire.presentation.packages.sprsnba)(arg2)).spr_u2154__u3004_((com.spire.presentation.packages.sprdrja)(recoveredValue389));
         com.spire.presentation.packages.sprfvja recoveredValue397 = recoveredValue396;
         ((com.spire.presentation.packages.sprdrja)(recoveredValue389)).spr_u251B__u233C__uFEFF__u2014_((com.spire.presentation.packages.sprfvja)(recoveredValue396));
         com.spire.presentation.packages.sprhbja recoveredValue399 = new com.spire.presentation.packages.sprhbja((com.spire.presentation.packages.sprdrja)(recoveredValue389));
         com.spire.presentation.packages.sprhbja recoveredValue400 = recoveredValue399;
         ((com.spire.presentation.packages.sprhbja)(recoveredValue400)).spr_u2505__u232D__uFEFF__u2014_((com.spire.presentation.packages.sprdrja)(recoveredValue1));
         com.spire.presentation.packages.sprcaa recoveredValue401 = ((com.spire.presentation.packages.sprxaa)(arg0)).spr_u2501__u00B6_();
         boolean recoveredValue402 = ((com.spire.presentation.packages.sprcaa)(recoveredValue401)).spr_u322E__u20DE__u2122_((com.spire.presentation.packages.sprhbja)(recoveredValue400));
         if ((recoveredValue402 ? 1 : 0) == 0) {
            com.spire.presentation.packages.sprdrja recoveredValue404 = new com.spire.presentation.packages.sprdrja();
            com.spire.presentation.packages.sprdrja recoveredValue405 = recoveredValue404;
            com.spire.presentation.packages.sprsuja recoveredValue410 = new com.spire.presentation.packages.sprsuja((float)((((com.spire.presentation.packages.sprsuja)(recoveredValue56)).spr_u2546__uFEFF__u2014_())), (float)((((((com.spire.presentation.packages.sprsuja)(recoveredValue56)).spr_u3181_()) - recoveredValue6))));
            com.spire.presentation.packages.sprsuja recoveredValue411 = recoveredValue410;
            ((com.spire.presentation.packages.sprdrja)(recoveredValue405)).spr_u2157__u2508_((com.spire.presentation.packages.sprsuja)(recoveredValue56), (com.spire.presentation.packages.sprsuja)(recoveredValue411));
            ((com.spire.presentation.packages.sprdrja)(recoveredValue405)).spr_u2157__u2508_((com.spire.presentation.packages.sprsuja)(recoveredValue411), (com.spire.presentation.packages.sprsuja)(recoveredValue20));
            com.spire.presentation.packages.sprfvja recoveredValue412 = ((com.spire.presentation.packages.sprsnba)(arg2)).spr_u2154__u3004_((com.spire.presentation.packages.sprdrja)(recoveredValue405));
            com.spire.presentation.packages.sprfvja recoveredValue413 = recoveredValue412;
            ((com.spire.presentation.packages.sprdrja)(recoveredValue405)).spr_u251B__u233C__uFEFF__u2014_((com.spire.presentation.packages.sprfvja)(recoveredValue412));
            com.spire.presentation.packages.sprhbja recoveredValue415 = new com.spire.presentation.packages.sprhbja((com.spire.presentation.packages.sprdrja)(recoveredValue405));
            com.spire.presentation.packages.sprhbja recoveredValue416 = recoveredValue415;
            ((com.spire.presentation.packages.sprhbja)(recoveredValue416)).spr_u2505__u232D__uFEFF__u2014_((com.spire.presentation.packages.sprdrja)(recoveredValue1));
            com.spire.presentation.packages.sprcaa recoveredValue417 = ((com.spire.presentation.packages.sprxaa)(arg0)).spr_u2501__u00B6_();
            boolean recoveredValue418 = ((com.spire.presentation.packages.sprcaa)(recoveredValue417)).spr_u322E__u20DE__u2122_((com.spire.presentation.packages.sprhbja)(recoveredValue416));
            joinrecoveredValue419: {
      if ((recoveredValue418 ? 1 : 0) == 0) {
               
               break joinrecoveredValue419;
            } else {
               float recoveredValue421 = ((com.spire.presentation.packages.sprsuja)(recoveredValue411)).spr_u3181_();
               float recoveredValue422 = ((com.spire.presentation.packages.sprsuja)(arg4)).spr_u3181_();
               int recoveredValue423 = (recoveredValue421 > recoveredValue422 ? 1 : recoveredValue421 == recoveredValue422 ? 0 : -1);
               if (recoveredValue423 < 0) {
                  
                  break joinrecoveredValue419;
               } else {
                  com.spire.presentation.packages.sprdrja recoveredValue426 = new com.spire.presentation.packages.sprdrja();
                  com.spire.presentation.packages.sprdrja recoveredValue427 = recoveredValue426;
                  ((com.spire.presentation.packages.sprdrja)(recoveredValue427)).spr_u2157__u2508_((com.spire.presentation.packages.sprsuja)(recoveredValue56), (com.spire.presentation.packages.sprsuja)(recoveredValue411));
                  ((com.spire.presentation.packages.sprdrja)(recoveredValue427)).spr_u2157__u2508_((com.spire.presentation.packages.sprsuja)(recoveredValue411), (com.spire.presentation.packages.sprsuja)(arg4));
                  com.spire.presentation.packages.sprfvja recoveredValue428 = ((com.spire.presentation.packages.sprsnba)(arg2)).spr_u2154__u3004_((com.spire.presentation.packages.sprdrja)(recoveredValue405));
                  com.spire.presentation.packages.sprfvja recoveredValue429 = recoveredValue428;
                  ((com.spire.presentation.packages.sprxaa)(arg0)).spr_u2446__u00B6_((com.spire.presentation.packages.sprfvja)(recoveredValue429), (com.spire.presentation.packages.sprdrja)(recoveredValue427));
                  
                  break joinrecoveredValue419;
               }
            }
            }
            return;
         } else {
            float recoveredValue431 = ((com.spire.presentation.packages.sprsuja)(recoveredValue395)).spr_u2546__uFEFF__u2014_();
            float recoveredValue432 = ((com.spire.presentation.packages.sprsuja)(arg4)).spr_u2546__uFEFF__u2014_();
            int recoveredValue433 = (recoveredValue431 < recoveredValue432 ? -1 : recoveredValue431 == recoveredValue432 ? 0 : 1);
            if (!(recoveredValue433 > 0)) {
               com.spire.presentation.packages.sprdrja recoveredValue435 = new com.spire.presentation.packages.sprdrja();
               com.spire.presentation.packages.sprdrja recoveredValue436 = recoveredValue435;
               ((com.spire.presentation.packages.sprdrja)(recoveredValue436)).spr_u2157__u2508_((com.spire.presentation.packages.sprsuja)(recoveredValue64), (com.spire.presentation.packages.sprsuja)(recoveredValue395));
               ((com.spire.presentation.packages.sprdrja)(recoveredValue436)).spr_u2157__u2508_((com.spire.presentation.packages.sprsuja)(recoveredValue395), (com.spire.presentation.packages.sprsuja)(arg4));
               com.spire.presentation.packages.sprfvja recoveredValue437 = ((com.spire.presentation.packages.sprsnba)(arg2)).spr_u2154__u3004_((com.spire.presentation.packages.sprdrja)(recoveredValue389));
               com.spire.presentation.packages.sprfvja recoveredValue438 = recoveredValue437;
               ((com.spire.presentation.packages.sprxaa)(arg0)).spr_u2446__u00B6_((com.spire.presentation.packages.sprfvja)(recoveredValue438), (com.spire.presentation.packages.sprdrja)(recoveredValue436));
               return;
            }
            com.spire.presentation.packages.sprdrja recoveredValue440 = new com.spire.presentation.packages.sprdrja();
            com.spire.presentation.packages.sprdrja recoveredValue441 = recoveredValue440;
            com.spire.presentation.packages.sprsuja recoveredValue446 = new com.spire.presentation.packages.sprsuja((float)((((com.spire.presentation.packages.sprsuja)(recoveredValue56)).spr_u2546__uFEFF__u2014_())), (float)((((((com.spire.presentation.packages.sprsuja)(recoveredValue56)).spr_u3181_()) - recoveredValue6))));
            com.spire.presentation.packages.sprsuja recoveredValue447 = recoveredValue446;
            ((com.spire.presentation.packages.sprdrja)(recoveredValue441)).spr_u2157__u2508_((com.spire.presentation.packages.sprsuja)(recoveredValue56), (com.spire.presentation.packages.sprsuja)(recoveredValue447));
            ((com.spire.presentation.packages.sprdrja)(recoveredValue441)).spr_u2157__u2508_((com.spire.presentation.packages.sprsuja)(recoveredValue447), (com.spire.presentation.packages.sprsuja)(recoveredValue20));
            com.spire.presentation.packages.sprfvja recoveredValue448 = ((com.spire.presentation.packages.sprsnba)(arg2)).spr_u2154__u3004_((com.spire.presentation.packages.sprdrja)(recoveredValue441));
            com.spire.presentation.packages.sprfvja recoveredValue449 = recoveredValue448;
            ((com.spire.presentation.packages.sprdrja)(recoveredValue441)).spr_u251B__u233C__uFEFF__u2014_((com.spire.presentation.packages.sprfvja)(recoveredValue448));
            com.spire.presentation.packages.sprhbja recoveredValue451 = new com.spire.presentation.packages.sprhbja((com.spire.presentation.packages.sprdrja)(recoveredValue441));
            com.spire.presentation.packages.sprhbja recoveredValue452 = recoveredValue451;
            ((com.spire.presentation.packages.sprhbja)(recoveredValue452)).spr_u2505__u232D__uFEFF__u2014_((com.spire.presentation.packages.sprdrja)(recoveredValue1));
            com.spire.presentation.packages.sprcaa recoveredValue453 = ((com.spire.presentation.packages.sprxaa)(arg0)).spr_u2501__u00B6_();
            boolean recoveredValue454 = ((com.spire.presentation.packages.sprcaa)(recoveredValue453)).spr_u322E__u20DE__u2122_((com.spire.presentation.packages.sprhbja)(recoveredValue452));
            joinrecoveredValue455: {
      if ((recoveredValue454 ? 1 : 0) == 0) {
               
               break joinrecoveredValue455;
            } else {
               float recoveredValue457 = ((com.spire.presentation.packages.sprsuja)(recoveredValue447)).spr_u3181_();
               float recoveredValue458 = ((com.spire.presentation.packages.sprsuja)(arg4)).spr_u3181_();
               int recoveredValue459 = (recoveredValue457 > recoveredValue458 ? 1 : recoveredValue457 == recoveredValue458 ? 0 : -1);
               if (recoveredValue459 < 0) {
                  
                  break joinrecoveredValue455;
               } else {
                  com.spire.presentation.packages.sprdrja recoveredValue462 = new com.spire.presentation.packages.sprdrja();
                  com.spire.presentation.packages.sprdrja recoveredValue463 = recoveredValue462;
                  ((com.spire.presentation.packages.sprdrja)(recoveredValue463)).spr_u2157__u2508_((com.spire.presentation.packages.sprsuja)(recoveredValue56), (com.spire.presentation.packages.sprsuja)(recoveredValue447));
                  ((com.spire.presentation.packages.sprdrja)(recoveredValue463)).spr_u2157__u2508_((com.spire.presentation.packages.sprsuja)(recoveredValue447), (com.spire.presentation.packages.sprsuja)(arg4));
                  com.spire.presentation.packages.sprfvja recoveredValue464 = ((com.spire.presentation.packages.sprsnba)(arg2)).spr_u2154__u3004_((com.spire.presentation.packages.sprdrja)(recoveredValue441));
                  com.spire.presentation.packages.sprfvja recoveredValue465 = recoveredValue464;
                  ((com.spire.presentation.packages.sprxaa)(arg0)).spr_u2446__u00B6_((com.spire.presentation.packages.sprfvja)(recoveredValue465), (com.spire.presentation.packages.sprdrja)(recoveredValue463));
                  
                  break joinrecoveredValue455;
               }
            }
            }
            return;
         }
         }
         default: {
         return;
         }
      }
   }

   private int spr_u257F__u322B__u20E1_(com.spire.presentation.packages.sprsuja arg0, com.spire.presentation.packages.sprgeja arg1) {
      int recoveredValue0 = 0;
      float recoveredValue1 = ((com.spire.presentation.packages.sprgeja)(arg1)).spr_u2109__u2513_();
      float recoveredValue2 = ((com.spire.presentation.packages.sprsuja)(arg0)).spr_u2546__uFEFF__u2014_();
      int recoveredValue3 = (recoveredValue1 < recoveredValue2 ? -1 : recoveredValue1 == recoveredValue2 ? 0 : 1);
      if (!(recoveredValue3 >= 0)) {
         float recoveredValue4 = ((com.spire.presentation.packages.sprgeja)(arg1)).spr_u2518__u250A_();
         float recoveredValue5 = ((com.spire.presentation.packages.sprsuja)(arg0)).spr_u3181_();
         int recoveredValue6 = (recoveredValue4 < recoveredValue5 ? -1 : recoveredValue4 == recoveredValue5 ? 0 : 1);
         if (!(recoveredValue6 >= 0)) {
            int recoveredValue7 = 2;
            return (int)(2);
         }
         float recoveredValue8 = ((com.spire.presentation.packages.sprgeja)(arg1)).spr_u250E__u250A_();
         float recoveredValue9 = ((com.spire.presentation.packages.sprsuja)(arg0)).spr_u3181_();
         int recoveredValue10 = (recoveredValue8 > recoveredValue9 ? 1 : recoveredValue8 == recoveredValue9 ? 0 : -1);
         if (!(recoveredValue10 <= 0)) {
            int recoveredValue11 = 8;
            return (int)(8);
         }
         int recoveredValue12 = 1;
         return (int)(1);
      }
      float recoveredValue13 = ((com.spire.presentation.packages.sprgeja)(arg1)).spr_u2580__u2509_();
      float recoveredValue14 = ((com.spire.presentation.packages.sprsuja)(arg0)).spr_u2546__uFEFF__u2014_();
      int recoveredValue15 = (recoveredValue13 > recoveredValue14 ? 1 : recoveredValue13 == recoveredValue14 ? 0 : -1);
      if (!(recoveredValue15 <= 0)) {
         float recoveredValue16 = ((com.spire.presentation.packages.sprgeja)(arg1)).spr_u2518__u250A_();
         float recoveredValue17 = ((com.spire.presentation.packages.sprsuja)(arg0)).spr_u3181_();
         int recoveredValue18 = (recoveredValue16 < recoveredValue17 ? -1 : recoveredValue16 == recoveredValue17 ? 0 : 1);
         if (!(recoveredValue18 >= 0)) {
            int recoveredValue19 = 4;
            return (int)(4);
         }
         float recoveredValue20 = ((com.spire.presentation.packages.sprgeja)(arg1)).spr_u250E__u250A_();
         float recoveredValue21 = ((com.spire.presentation.packages.sprsuja)(arg0)).spr_u3181_();
         int recoveredValue22 = (recoveredValue20 > recoveredValue21 ? 1 : recoveredValue20 == recoveredValue21 ? 0 : -1);
         if (!(recoveredValue22 <= 0)) {
            int recoveredValue23 = 6;
            return (int)(6);
         }
         int recoveredValue24 = 5;
         return (int)(5);
      }
      float recoveredValue25 = ((com.spire.presentation.packages.sprgeja)(arg1)).spr_u2518__u250A_();
      float recoveredValue26 = ((com.spire.presentation.packages.sprsuja)(arg0)).spr_u3181_();
      int recoveredValue27 = (recoveredValue25 < recoveredValue26 ? -1 : recoveredValue25 == recoveredValue26 ? 0 : 1);
      if (!(recoveredValue27 >= 0)) {
         int recoveredValue28 = 3;
         return (int)(3);
      }
      float recoveredValue29 = ((com.spire.presentation.packages.sprgeja)(arg1)).spr_u250E__u250A_();
      float recoveredValue30 = ((com.spire.presentation.packages.sprsuja)(arg0)).spr_u3181_();
      int recoveredValue31 = (recoveredValue29 > recoveredValue30 ? 1 : recoveredValue29 == recoveredValue30 ? 0 : -1);
      if (!(recoveredValue31 <= 0)) {
         int recoveredValue32 = 7;
         return (int)(7);
      }
      int recoveredValue33 = 0;
      return (int)(0);
   }

   private com.spire.presentation.packages.sprdrja spr_u2532__u322F__u20E0_() {
      com.spire.presentation.packages.sprdrja recoveredValue1 = new com.spire.presentation.packages.sprdrja();
      com.spire.presentation.packages.sprdrja recoveredValue2 = recoveredValue1;
      com.spire.presentation.packages.sprqzaa[] recoveredValue3 = ((com.spire.presentation.packages.sprpeba)(this)).spr_u2013_;
      com.spire.presentation.packages.sprqzaa[] recoveredValue4 = recoveredValue3;
      int recoveredValue5 = recoveredValue3.length;
      int recoveredValue6 = recoveredValue5;
      int recoveredValue7 = 0;
      int recoveredValue8 = (int)(recoveredValue7);
      int recoveredValue9 = (int)(0);
      looprecoveredValue10: while (true) {
         if (recoveredValue9 >= recoveredValue6) {
            return (com.spire.presentation.packages.sprdrja)(recoveredValue2);
         } else {
            com.spire.presentation.packages.sprqzaa recoveredValue11 = recoveredValue4[recoveredValue8];
            com.spire.presentation.packages.sprqzaa recoveredValue12 = recoveredValue11;
            com.spire.presentation.packages.sprgeja recoveredValue13 = ((com.spire.presentation.packages.sprqzaa)(recoveredValue12)).spr_u21C6__u322B__u20E1_();
            float recoveredValue14 = ((com.spire.presentation.packages.sprgeja)(recoveredValue13)).spr_u2546__uFEFF__u2014_();
            com.spire.presentation.packages.sprgeja recoveredValue15 = ((com.spire.presentation.packages.sprqzaa)(recoveredValue12)).spr_u21C6__u322B__u20E1_();
            float recoveredValue16 = ((com.spire.presentation.packages.sprgeja)(recoveredValue15)).spr_u3181_();
            com.spire.presentation.packages.sprgeja recoveredValue17 = ((com.spire.presentation.packages.sprqzaa)(recoveredValue12)).spr_u21C6__u322B__u20E1_();
            float recoveredValue18 = ((com.spire.presentation.packages.sprgeja)(recoveredValue17)).spr_u222B__u00AC_();
            com.spire.presentation.packages.sprgeja recoveredValue19 = ((com.spire.presentation.packages.sprqzaa)(recoveredValue12)).spr_u21C6__u322B__u20E1_();
            float recoveredValue20 = ((com.spire.presentation.packages.sprgeja)(recoveredValue19)).spr_u2525__uFEFF__u2014_();
            float recoveredValue21 = ((com.spire.presentation.packages.sprqzaa)(recoveredValue12)).spr_u00A9__u250B_();
            float recoveredValue22 = ((com.spire.presentation.packages.sprqzaa)(recoveredValue12)).spr_u2533__u250B_();
            ((com.spire.presentation.packages.sprdrja)(recoveredValue2)).spr_u2595__u2515_((float)(recoveredValue14), (float)(recoveredValue16), (float)(recoveredValue18), (float)(recoveredValue20), (float)(recoveredValue21), (float)(recoveredValue22));
            com.spire.presentation.packages.sprgeja recoveredValue23 = ((com.spire.presentation.packages.sprqzaa)(recoveredValue11)).spr_u21C6__u322B__u20E1_();
            float recoveredValue24 = ((com.spire.presentation.packages.sprgeja)(recoveredValue23)).spr_u2546__uFEFF__u2014_();
            com.spire.presentation.packages.sprgeja recoveredValue25 = ((com.spire.presentation.packages.sprqzaa)(recoveredValue12)).spr_u21C6__u322B__u20E1_();
            float recoveredValue26 = ((com.spire.presentation.packages.sprgeja)(recoveredValue25)).spr_u3181_();
            float recoveredValue27 = ((com.spire.presentation.packages.sprqzaa)(recoveredValue12)).spr_u2021__u322B__u20E1_();
            float recoveredValue28 = (recoveredValue26 + recoveredValue27);
            com.spire.presentation.packages.sprgeja recoveredValue29 = ((com.spire.presentation.packages.sprqzaa)(recoveredValue12)).spr_u21C6__u322B__u20E1_();
            float recoveredValue30 = ((com.spire.presentation.packages.sprgeja)(recoveredValue29)).spr_u222B__u00AC_();
            com.spire.presentation.packages.sprgeja recoveredValue31 = ((com.spire.presentation.packages.sprqzaa)(recoveredValue12)).spr_u21C6__u322B__u20E1_();
            float recoveredValue32 = ((com.spire.presentation.packages.sprgeja)(recoveredValue31)).spr_u2525__uFEFF__u2014_();
            float recoveredValue33 = ((com.spire.presentation.packages.sprqzaa)(recoveredValue12)).spr_u00A9__u250B_();
            int recoveredValue34 = recoveredValue8 + (1);
            float recoveredValue35 = ((com.spire.presentation.packages.sprqzaa)(recoveredValue12)).spr_u2533__u250B_();
            ((com.spire.presentation.packages.sprdrja)(recoveredValue2)).spr_u2595__u2515_((float)(recoveredValue24), (float)(recoveredValue28), (float)(recoveredValue30), (float)(recoveredValue32), (float)(recoveredValue33), (float)(recoveredValue35));
            int recoveredValue36 = (int)(recoveredValue34);
            int recoveredValue37 = (int)(recoveredValue34);
            recoveredValue8 = recoveredValue36;
            recoveredValue9 = recoveredValue37;
            continue looprecoveredValue10;
         }
      }
   }
}
