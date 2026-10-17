package com.spire.presentation.packages;


import com.spire.presentation.packages.sprbnr;
import com.spire.presentation.packages.sprdpn;
import com.spire.presentation.packages.sprfpn;
import com.spire.presentation.packages.sprfqn;
import com.spire.presentation.packages.sprgdp;
import com.spire.presentation.packages.sprgeja;
import com.spire.presentation.packages.sprghp;
import com.spire.presentation.packages.sprgs;
import com.spire.presentation.packages.sprhhp;
import com.spire.presentation.packages.sprkkn;
import com.spire.presentation.packages.sprkmn;
import com.spire.presentation.packages.sprlsn;
import com.spire.presentation.packages.sprlvd;
import com.spire.presentation.packages.sprlyx;
import com.spire.presentation.packages.sprmmr;
import com.spire.presentation.packages.sprmon;
import com.spire.presentation.packages.sprmqja;
import com.spire.presentation.packages.sprmrn;
import com.spire.presentation.packages.sprnfka;
import com.spire.presentation.packages.sprphja;
import com.spire.presentation.packages.sprpip;
import com.spire.presentation.packages.sprqgp;
import com.spire.presentation.packages.sprqq;
import com.spire.presentation.packages.sprquha;
import com.spire.presentation.packages.sprsmn;
import com.spire.presentation.packages.sprson;
import com.spire.presentation.packages.sprsqn;
import com.spire.presentation.packages.sprsqr;
import com.spire.presentation.packages.sprsuja;
import com.spire.presentation.packages.sprtbp;
import com.spire.presentation.packages.sprthn;
import com.spire.presentation.packages.sprtnr;
import com.spire.presentation.packages.sprtqo;
import com.spire.presentation.packages.sprvjn;
import com.spire.presentation.packages.sprvrx;
import com.spire.presentation.packages.sprwbp;
import com.spire.presentation.packages.sprxir;
import com.spire.presentation.packages.sprxln;
import com.spire.presentation.packages.sprxnn;
import java.util.ArrayList;
import java.util.List;
import java.util.Iterator;

public class sprxnr extends sprsmn {
   private sprnfka<sprqgp> spr_u00A9_;
   private sprvrx<sprbnr> spr_u2019_;
   private boolean spr_u00B6_;
   private sprnfka<sprgeja> spr_u201C_;
   private sprnfka<sprgeja> spr_u2018_;
   private sprvrx<sprsqr> spr_u2020_;
   private sprkkn spr_u2026_;
   private float spr_u203C_ = 0.0F;
   private float spr_u201D_;
   private sprvrx<sprvrx<sprsqr>> spr_u2031_;

   @Override
   public void spr_u25A5__u2507_/* $VF was: spr▥┇ */(sprmrn sprmrn) {
      if (this.spr_u2018_.size() > 0) {
         this.spr_u2018_.spr_u2153__u2506_/* $VF was: spr⅓┆ */();
      }

      if (this.spr_u201C_.size() > 0) {
         this.spr_u201C_.spr_u2153__u2506_/* $VF was: spr⅓┆ */();
      }

      if (this.spr_u00A9_.size() > 0 && sprmrn.spr_u322B__u20E1__u00AC_/* $VF was: spr㈫⃡¬ */() != null) {
         this.spr_u00A9_.spr_u2153__u2506_/* $VF was: spr⅓┆ */();
      }
   }

   public sprvrx<sprbnr> spr_u2540__u2540_/* $VF was: spr╀╀ */() {
      return this.spr_u2019_;
   }

   public static boolean spr_u2524__u2509_/* $VF was: spr┤┉ */(sprgs sprgs) {
      return sprgs.spr_u2500__u00A9_/* $VF was: spr─© */() != null && sprgs.spr_u2500__u00A9_/* $VF was: spr─© */().spr_u2593__u00AC_/* $VF was: spr▓¬ */() != 0;
   }

   @Override
   public void spr_u2510__u2508_/* $VF was: spr┐┈ */(sprxnn sprxnn) {
      this.spr_u2020_.add(new sprsqr(sprxnn.spr_u215C__u250A_/* $VF was: spr⅜┊ */(), "PsBezierSegment"));
      this.spr_u2020_.add(new sprsqr(sprxnn.spr_u00B6__u250B_/* $VF was: spr¶┋ */(), "PsBezierSegment"));
      this.spr_u2020_.add(new sprsqr(sprxnn.spr_u2525__u250A_/* $VF was: spr┥┊ */(), "PsBezierSegment"));
   }

   @Override
   public void spr_u2593__u2507_/* $VF was: spr▓┇ */(sprxln sprxln) {
      sprwbp sprwbp = com.spire.presentation.packages.sprwbp.spr_u2508_;
      sprmqja sprmqja = com.spire.presentation.packages.sprmqja.spr_u2031_;
      float f = 0.0F;
      if (sprxln.spr_u253F__u2509_/* $VF was: spr┿┉ */() instanceof sprtbp) {
         sprwbp = sprxln.spr_u253F__u2509_/* $VF was: spr┿┉ */().spr_u224C__u00B6_/* $VF was: spr≌¶ */();
         f = sprxln.spr_u253F__u2509_/* $VF was: spr┿┉ */().spr_u222B__u00AC_/* $VF was: spr∫¬ */();
      }

      if (sprxln.spr_u2120__u2013_/* $VF was: spr℠– */() instanceof sprghp) {
         sprmqja = ((sprghp)sprxln.spr_u2120__u2013_/* $VF was: spr℠– */()).spr_u224C__u00B6_/* $VF was: spr≌¶ */().spr_u2031__u2520_/* $VF was: spr‱┠ */();
      }

      int i = 0;
      sprxir sprxir = new sprxir();
      sprvrx sprvrx = new sprvrx();
      Iterator iterator = this.spr_u2031_.iterator();

      while (iterator.hasNext()) {
         sprvrx sprvrxx;
         if ((sprvrxx = (sprvrx)iterator.next()).size() == 0) {
            return;
         }

         if (this.spr_u00A9_.size() > 0) {
            sprsqr[] asprsqr1 = new sprsqr[sprvrxx.size()];
            boolean flag = true;
            sprsqr[] asprsqr = asprsqr1;

            int ax;
            for (int l = ax = 0; l < sprvrxx.size(); l = ax) {
               sprsqr axx = (sprsqr)sprvrxx.get(ax);
               float axxx = axx.spr_u25A8__u21A0_/* $VF was: spr▨↠ */().spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */();
               float f2 = axx.spr_u25A8__u21A0_/* $VF was: spr▨↠ */().spr_u3181_();
               float f3 = 0.0F;
               float axxxx = 0.0F;
               Iterator axxxxx;
               if (this.spr_u00A9_.size() > 0) {
                  for (Iterator iterator5 = axxxxx = this.spr_u00A9_.iterator(); iterator5.hasNext(); iterator5 = axxxxx) {
                     sprqgp sprqgp = (sprqgp)axxxxx.next();
                     if (sprxln.spr_u322B__u20E1__u00AC_/* $VF was: spr㈫⃡¬ */() != null && sprqgp != sprxln.spr_u322B__u20E1__u00AC_/* $VF was: spr㈫⃡¬ */() && i == 0) {
                        sprxir.spr_u2587__u2540_/* $VF was: spr▇╀ */(sprxln.spr_u322B__u20E1__u00AC_/* $VF was: spr㈫⃡¬ */());
                        f3 = sprxln.spr_u322B__u20E1__u00AC_/* $VF was: spr㈫⃡¬ */().spr_u254B__u2527_/* $VF was: spr╋┧ */() * axxx
                           + sprxln.spr_u322B__u20E1__u00AC_/* $VF was: spr㈫⃡¬ */().spr_u2578__u2520_/* $VF was: spr╸┠ */() * f2
                           + sprxln.spr_u322B__u20E1__u00AC_/* $VF was: spr㈫⃡¬ */().spr_u251F__u2520_/* $VF was: spr┟┠ */();
                        axxxx = sprxln.spr_u322B__u20E1__u00AC_/* $VF was: spr㈫⃡¬ */().spr_u2534__u2520_/* $VF was: spr┴┠ */() * axxx
                           + sprxln.spr_u322B__u20E1__u00AC_/* $VF was: spr㈫⃡¬ */().spr_u2539__u2527_/* $VF was: spr┹┧ */() * f2
                           + sprxln.spr_u322B__u20E1__u00AC_/* $VF was: spr㈫⃡¬ */().spr_u2505__u2527_/* $VF was: spr┅┧ */();
                        axxx = f3;
                        f2 = axxxx;
                     }

                     f3 = sprqgp.spr_u254B__u2527_/* $VF was: spr╋┧ */() * axxx + sprqgp.spr_u2578__u2520_/* $VF was: spr╸┠ */() * f2 + sprqgp.spr_u251F__u2520_/* $VF was: spr┟┠ */();
                     axxxx = sprqgp.spr_u2534__u2520_/* $VF was: spr┴┠ */() * axxx + sprqgp.spr_u2539__u2527_/* $VF was: spr┹┧ */() * f2 + sprqgp.spr_u2505__u2527_/* $VF was: spr┅┧ */();
                     i++;
                     axxx = f3;
                     f2 = axxxx;
                  }
               }

               i = 0;
               int j1 = ax;
               sprsqr sprsqrx = new sprsqr(new sprsuja(f3, axxxx), ((sprsqr)sprvrxx.get(ax)).spr_u2031_);
               ax++;
               asprsqr[j1] = sprsqrx;
            }

            sprvrxx.clear();
            sprvrxx.spr_u2512__u2510_/* $VF was: spr┒┐ */(asprsqr);
         }

         float f5 = Float.MIN_VALUE;
         float f6 = Float.MIN_VALUE;
         sprxir sprxirx;
         if (sprvrxx.size() > 4 || !this.spr_u253E__u2541_/* $VF was: spr┾╁ */(sprvrxx) && sprvrxx.size() > 2) {
            sprxir.spr_u257D__u2509_/* $VF was: spr╽┉ */(new sprsuja(0.0F, 0.0F));
            if (sprxln.spr_u2500__u00A9_/* $VF was: spr─© */() != null) {
               sprvrx sprvrxx__local125_23 = new sprvrx();

               int k;
               for (int i1 = k = 0;
                  i1 < ((sprkmn)sprxln.spr_u2500__u00A9_/* $VF was: spr─© */().spr_u21C7__u2018_/* $VF was: spr⇇‘ */().get(0)).spr_u21C7__u2018_/* $VF was: spr⇇‘ */().size();
                  i1 = k
               ) {
                  sprsuja sprsuja = ((sprfqn)((sprkmn)sprxln.spr_u2500__u00A9_/* $VF was: spr─© */().spr_u21C7__u2018_/* $VF was: spr⇇‘ */().get(0)).spr_u21C7__u2018_/* $VF was: spr⇇‘ */().get(k))
                     .spr_u2593__u00A7_/* $VF was: spr▓§ */()
                     .spr_u2534_/* $VF was: spr┴ */(0);
                  float f7 = sprsuja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */();
                  float f8 = sprsuja.spr_u3181_();
                  if (this.spr_u00A9_.size() > 0) {
                     Iterator iterator4;
                     Iterator iterator7 = iterator4 = this.spr_u00A9_.iterator();

                     while (iterator7.hasNext()) {
                        sprqgp ax = (sprqgp)iterator4.next();
                        iterator7 = iterator4;
                        f7 = ax.spr_u254B__u2527_/* $VF was: spr╋┧ */() * f7 + ax.spr_u2578__u2520_/* $VF was: spr╸┠ */() * f8 + ax.spr_u251F__u2520_/* $VF was: spr┟┠ */();
                        f8 = ax.spr_u2534__u2520_/* $VF was: spr┴┠ */() * f7 + ax.spr_u2539__u2527_/* $VF was: spr┹┧ */() * f8 + ax.spr_u2505__u2527_/* $VF was: spr┅┧ */();
                     }
                  }

                  k++;
                  sprvrxx__local125_23.add(new sprsuja(f7, f8));
               }

               sprgeja sprgeja = spr_u06E9__u2541_/* $VF was: spr۩╁ */(sprvrxx__local125_23);
               sprxir.spr_u2583__u00B6_/* $VF was: spr▃¶ */(sprgeja);
            }

            Iterator iterator2 = sprvrxx.iterator();

            while (iterator2.hasNext()) {
               sprsqr sprsqrx;
               if ((sprsqrx = (sprsqr)iterator2.next()).spr_u25A8__u21A0_/* $VF was: spr▨↠ */().spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() > f5) {
                  f5 = sprsqrx.spr_u25A8__u21A0_/* $VF was: spr▨↠ */().spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */();
               }
            }

            iterator2 = sprvrxx.iterator();

            while (iterator2.hasNext()) {
               sprsqr sprsqrxx;
               if ((sprsqrxx = (sprsqr)iterator2.next()).spr_u25A8__u21A0_/* $VF was: spr▨↠ */().spr_u3181_() > f6) {
                  f6 = sprsqrxx.spr_u25A8__u21A0_/* $VF was: spr▨↠ */().spr_u3181_();
               }
            }

            sprxirx = sprxir;
            sprxir.spr_u2339__u00AC_/* $VF was: spr⌹¬ */(f5);
            sprxir.spr_u2581__u2539_/* $VF was: spr▁┹ */(f6);
            sprxir.spr_u2527__u2540_/* $VF was: spr┧╀ */(true);
         } else {
            if (this.spr_u25A8__u2540_/* $VF was: spr▨╀ */(sprvrxx)) {
               sprxir.spr_u2514__u2541_/* $VF was: spr└╁ */(true);
            }

            sprvrx sprvrxx__local184_20 = new sprvrx();
            Iterator iterator3;
            Iterator iterator6 = iterator3 = sprvrxx__local184_20.iterator();

            while (iterator6.hasNext()) {
               sprsqr sprsqrxxx = (sprsqr)iterator3.next();
               iterator6 = iterator3;
               sprvrxx__local184_20.add(sprsqrxxx.spr_u25A8__u21A0_/* $VF was: spr▨↠ */());
            }

            sprgeja sprgeja;
            sprgeja sprgejax = sprgeja = spr_u06E9__u2541_/* $VF was: spr۩╁ */(sprvrxx__local184_20);
            sprxirx = sprxir;
            sprxir.spr_u257D__u2509_/* $VF was: spr╽┉ */(new sprsuja(sprgeja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), sprgeja.spr_u3181_()));
            sprxir.spr_u2339__u00AC_/* $VF was: spr⌹¬ */(sprgeja.spr_u222B__u00AC_/* $VF was: spr∫¬ */());
            sprxir.spr_u2581__u2539_/* $VF was: spr▁┹ */(sprgejax.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */());
         }

         sprxirx.spr_u253A__u2541_/* $VF was: spr┺╁ */(sprwbp);
         sprxir.spr_u2536__u00A9_/* $VF was: spr┶© */(f);
         sprxir.spr_u2103__u00B6_/* $VF was: spr℃¶ */(sprmqja);
         if (sprxln.spr_u2120__u2013_/* $VF was: spr℠– */() instanceof sprgdp) {
            sprxir.spr_u250C__u2540_/* $VF was: spr┌╀ */(true);
            sprxir.spr_u201D__u2541_/* $VF was: spr”╁ */(((sprgdp)sprxln.spr_u2120__u2013_/* $VF was: spr℠– */()).spr_u2026__u250B_/* $VF was: spr…┋ */());
            sprxir.spr_u257B__u2540_/* $VF was: spr╻╀ */((float)((sprgdp)sprxln.spr_u2120__u2013_/* $VF was: spr℠– */()).spr_u2447__u00B6_/* $VF was: spr⑇¶ */());
         }

         if (sprxln.spr_u2120__u2013_/* $VF was: spr℠– */() instanceof sprpip) {
            sprxir.spr_u2541__u2540_/* $VF was: spr╁╀ */((sprpip)sprxln.spr_u2120__u2013_/* $VF was: spr℠– */());
         }

         if (!this.spr_u25A1__u2540_/* $VF was: spr□╀ */().equals(sprgeja.spr_u2031_)) {
            sprxir.spr_u2583__u00B6_/* $VF was: spr▃¶ */(this.spr_u25A1__u2540_/* $VF was: spr□╀ */());
         }

         sprxln sprxlnx;
         if (this.spr_u2031_.size() > 1) {
            sprvrx.spr_u2500__u2584_/* $VF was: spr─▄ */(sprvrxx);
            if (sprxln.spr_u2018__u2509_/* $VF was: spr‘┉ */()) {
               sprvrx.add(new sprsqr(((sprsqr)sprvrxx.get(sprvrxx.size() - 1)).spr_u25A8__u21A0_/* $VF was: spr▨↠ */(), "Close"));
               sprxlnx = sprxln;
            } else {
               sprvrx.add(new sprsqr(((sprsqr)sprvrxx.get(sprvrxx.size() - 1)).spr_u25A8__u21A0_/* $VF was: spr▨↠ */(), "Close1"));
               sprxlnx = sprxln;
            }
         } else {
            sprvrx = sprvrxx;
            sprxlnx = sprxln;
         }

         if (sprxlnx.spr_u253F__u2509_/* $VF was: spr┿┉ */() != null) {
            sprxir.spr_u232D__u2520_/* $VF was: spr⌭┠ */(sprxln.spr_u253F__u2509_/* $VF was: spr┿┉ */().spr_u2500__u250F_/* $VF was: spr─┏ */());
         }
      }

      sprxir.spr_u2013__u2541_/* $VF was: spr–╁ */(sprvrx);
      this.spr_u2019_.add(sprxir);
   }

   @Override
   public void spr_u253E__u2507_/* $VF was: spr┾┇ */(sprlsn sprlsn) {
      this.spr_u2020_ = new sprvrx<>();
   }

   @Override
   public void spr_u2021__u2508_/* $VF was: spr‡┈ */(sprsqn sprsqn) {
      this.spr_u203C_ = sprsqn.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */();
   }

   public sprgeja spr_u25A1__u2540_/* $VF was: spr□╀ */() {
      return this.spr_u2018_.size() > 0 ? this.spr_u2018_.spr_u2579__u2506_/* $VF was: spr╹┆ */() : sprgeja.spr_u2031_;
   }

   @Override
   public void spr_u251C__u2508_/* $VF was: spr├┈ */(sprfqn sprfqn) {
      int a;
      for (int j = a = 0; j < sprfqn.spr_u2593__u00A7_/* $VF was: spr▓§ */().spr_u2593__u00AC_/* $VF was: spr▓¬ */(); j = a) {
         sprvrx sprvrx = this.spr_u2020_;
         sprsuja sprsuja = sprfqn.spr_u2593__u00A7_/* $VF was: spr▓§ */().spr_u2534_/* $VF was: spr┴ */(a);
         a++;
         sprvrx.add(new sprsqr(sprsuja, "PsPolyLineSegment"));
      }
   }

   @Override
   public void spr_u232B__u2508_/* $VF was: spr⌫┈ */(sprlsn sprlsn) {
      if (sprlsn.spr_u2593__u00AC_/* $VF was: spr▓¬ */() > 4 && sprlsn.spr_u21C6__u2509_/* $VF was: spr⇆┉ */()
         || sprlsn.spr_u2593__u00AC_/* $VF was: spr▓¬ */() == 4 && sprlsn.spr_u21C6__u2509_/* $VF was: spr⇆┉ */() && !this.spr_u253E__u2541_/* $VF was: spr┾╁ */(this.spr_u2020_)
         || sprlsn.spr_u2593__u00AC_/* $VF was: spr▓¬ */() == 3 && sprlsn.spr_u21C6__u2509_/* $VF was: spr⇆┉ */()) {
         this.spr_u2020_.add(this.spr_u2020_.get(0));
      }

      this.spr_u2031_.add(this.spr_u2020_);
   }

   @Override
   public void spr_u2449__u2508_/* $VF was: spr⑉┈ */(sprxln sprxln) {
      this.spr_u2031_ = new sprvrx<>();
   }

   @Override
   public void spr_u224C__u2508_/* $VF was: spr≌┈ */(sprthn sprthn) {
      if (sprthn.spr_u2523__u00AC_/* $VF was: spr┣¬ */() != null) {
         sprtnr a = new sprtnr();
         a.spr_u2511__u00A7_/* $VF was: spr┑§ */(sprthn.spr_u2523__u00AC_/* $VF was: spr┣¬ */());
         float f = 1.0F;
         float ax = 1.0F;
         float axx = sprthn.spr_u2505__u2509_/* $VF was: spr┅┉ */().spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */();
         float f3 = sprthn.spr_u2505__u2509_/* $VF was: spr┅┉ */().spr_u3181_();
         float f4 = 0.0F;
         float f5 = 0.0F;
         float axxx = 0.0F;
         if (this.spr_u00A9_.size() > 0) {
            if (this.spr_u00A9_.size() > 0) {
               Iterator axxxx;
               for (Iterator iterator1 = axxxx = this.spr_u00A9_.iterator(); iterator1.hasNext(); f3 = f5) {
                  sprqgp axxxxx;
                  sprqgp sprqgpx = axxxxx = (sprqgp)axxxx.next();
                  sprqgpx.spr_u2530__u2527_/* $VF was: spr┰┧ */(Math.abs(sprqgpx.spr_u254B__u2527_/* $VF was: spr╋┧ */()) > 1.0E-4F ? axxxxx.spr_u254B__u2527_/* $VF was: spr╋┧ */() : 0.0F);
                  axxxxx.spr_u251E__u2527_/* $VF was: spr┞┧ */(Math.abs(axxxxx.spr_u2539__u2527_/* $VF was: spr┹┧ */()) > 1.0E-4F ? axxxxx.spr_u2539__u2527_/* $VF was: spr┹┧ */() : 0.0F);
                  iterator1 = axxxx;
                  double d0 = Math.atan2(axxxxx.spr_u2534__u2520_/* $VF was: spr┴┠ */(), axxxxx.spr_u254B__u2527_/* $VF was: spr╋┧ */()) * (180.0 / Math.PI);
                  axxx += (float)d0;
                  f *= (float)Math.sqrt(
                     axxxxx.spr_u254B__u2527_/* $VF was: spr╋┧ */() * axxxxx.spr_u254B__u2527_/* $VF was: spr╋┧ */()
                        + axxxxx.spr_u2534__u2520_/* $VF was: spr┴┠ */() * axxxxx.spr_u2534__u2520_/* $VF was: spr┴┠ */()
                  );
                  ax *= (float)Math.sqrt(
                     axxxxx.spr_u2578__u2520_/* $VF was: spr╸┠ */() * axxxxx.spr_u2578__u2520_/* $VF was: spr╸┠ */()
                        + axxxxx.spr_u2539__u2527_/* $VF was: spr┹┧ */() * axxxxx.spr_u2539__u2527_/* $VF was: spr┹┧ */()
                  );
                  f4 = axxxxx.spr_u254B__u2527_/* $VF was: spr╋┧ */() * axx + axxxxx.spr_u2578__u2520_/* $VF was: spr╸┠ */() * f3 + axxxxx.spr_u251F__u2520_/* $VF was: spr┟┠ */();
                  f5 = axxxxx.spr_u2534__u2520_/* $VF was: spr┴┠ */() * axx + axxxxx.spr_u2539__u2527_/* $VF was: spr┹┧ */() * f3 + axxxxx.spr_u2505__u2527_/* $VF was: spr┅┧ */();
                  axx = f4;
               }
            }

            a.spr_u257D__u2509_/* $VF was: spr╽┉ */(new sprsuja(f4, f5));
            a.spr_u257B__u2540_/* $VF was: spr╻╀ */(axxx);
         }

         a.spr_u2511__u00A7_/* $VF was: spr┑§ */(sprthn.spr_u2523__u00AC_/* $VF was: spr┣¬ */());
         int i1;
         if (sprthn.spr_u2530__u2509_/* $VF was: spr┰┉ */() != null) {
            sprdpn sprdpn = new sprdpn(sprthn.spr_u2530__u2509_/* $VF was: spr┰┉ */());

            int j1;
            for (int i2 = j1 = 0; i2 < sprthn.spr_u2523__u00AC_/* $VF was: spr┣¬ */().length(); i2 = j1) {
               a.spr_u232C__u2509_/* $VF was: spr⌬┉ */().spr_u2545__u00AC_/* $VF was: spr╅¬ */(j1, sprdpn.spr_u2525__u2507_/* $VF was: spr┥┇ */(j1++));
            }
         } else {
            for (int j2 = i1 = 0; j2 < sprthn.spr_u2523__u00AC_/* $VF was: spr┣¬ */().length(); j2 = i1) {
               sprtyo sprtyo = a.spr_u232C__u2509_/* $VF was: spr⌬┉ */();
               Integer integer = i1;
               float f7 = sprthn.spr_u250B__u00AC_/* $VF was: spr┋¬ */()
                  .spr_u2517__u2527_/* $VF was: spr┗┧ */(Character.toString(a.spr_u2523__u00AC_/* $VF was: spr┣¬ */().charAt(i1)))
                  .spr_u222B__u00AC_/* $VF was: spr∫¬ */();
               i1++;
               sprtyo.spr_u2545__u00AC_/* $VF was: spr╅¬ */(integer, f7 * f);
            }
         }

         String s1 = "";
         int k1 = 0;
         int i = 0;
         int j = 0;
         if (sprthn.spr_u250B__u00AC_/* $VF was: spr┋¬ */() != null && !this.spr_u2551__u2540_/* $VF was: spr║╀ */(sprthn.spr_u250B__u00AC_/* $VF was: spr┋¬ */().spr_u2543__u250E_/* $VF was: spr╃┎ */())) {
            String s2 = spr_u2021__u2541_/* $VF was: spr‡╁ */(sprthn.spr_u250B__u00AC_/* $VF was: spr┋¬ */().spr_u2543__u250E_/* $VF was: spr╃┎ */());
            if (this.spr_u2551__u2540_/* $VF was: spr║╀ */(s2)) {
               a.spr_u2553__u250E_/* $VF was: spr╓┎ */(sprlyx.spr_u2156__u201C_/* $VF was: spr⅖“ */("J7e?k$`"));
               a.spr_u2243__u2513_/* $VF was: spr≃┓ */(sprthn.spr_u250B__u00AC_/* $VF was: spr┋¬ */().spr_u2156__u00AE_/* $VF was: spr⅖® */());
            } else {
               a.spr_u2553__u250E_/* $VF was: spr╓┎ */(s2);
               if (sprthn.spr_u250B__u00AC_/* $VF was: spr┋¬ */().spr_u2543__u250E_/* $VF was: spr╃┎ */().contains("Bold")) {
                  a.spr_u2243__u2513_/* $VF was: spr≃┓ */(a.spr_u2156__u00AE_/* $VF was: spr⅖® */() | 1);
                  i = 1;
               }

               if (sprthn.spr_u2533__u250A_/* $VF was: spr┳┊ */() != null && sprthn.spr_u2533__u250A_/* $VF was: spr┳┊ */().contains("Bold")) {
                  a.spr_u2243__u2513_/* $VF was: spr≃┓ */(a.spr_u2156__u00AE_/* $VF was: spr⅖® */() | 1);
                  k1 = 1;
               }

               if (sprthn.spr_u250B__u00AC_/* $VF was: spr┋¬ */().spr_u2543__u250E_/* $VF was: spr╃┎ */().contains("Italic")) {
                  a.spr_u2243__u2513_/* $VF was: spr≃┓ */(a.spr_u2156__u00AE_/* $VF was: spr⅖® */() | 2);
                  j = 1;
               }

               a.spr_u2243__u2513_/* $VF was: spr≃┓ */(a.spr_u2156__u00AE_/* $VF was: spr⅖® */() | sprthn.spr_u250B__u00AC_/* $VF was: spr┋¬ */().spr_u2156__u00AE_/* $VF was: spr⅖® */());
            }
         } else {
            a.spr_u2553__u250E_/* $VF was: spr╓┎ */(sprlvd.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0002\u000f-\u0007#\u001c("));
            a.spr_u2243__u2513_/* $VF was: spr≃┓ */(0);
         }

         int l1;
         for (int k2 = l1 = 0; k2 < a.spr_u2523__u00AC_/* $VF was: spr┣¬ */().length(); k2 = ++l1) {
            String axxxx = Character.toString(a.spr_u2523__u00AC_/* $VF was: spr┣¬ */().charAt(l1));
            if (!a.spr_u257A__u2540_/* $VF was: spr╺╀ */().spr_u215F__u00AC_/* $VF was: spr⅟¬ */(axxxx)) {
               sprphja sprphja = sprthn.spr_u250B__u00AC_/* $VF was: spr┋¬ */().spr_u2517__u2527_/* $VF was: spr┗┧ */(axxxx);
               sprphja = new sprphja(sprphja.spr_u222B__u00AC_/* $VF was: spr∫¬ */() * f, sprphja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() * ax);
               a.spr_u257A__u2540_/* $VF was: spr╺╀ */().spr_u2545__u00AC_/* $VF was: spr╅¬ */(axxxx, sprphja);
            }
         }

         if (!a.spr_u257A__u2540_/* $VF was: spr╺╀ */().spr_u215F__u00AC_/* $VF was: spr⅟¬ */(Character.toString(' '))) {
            sprphja sprphja = sprthn.spr_u250B__u00AC_/* $VF was: spr┋¬ */().spr_u2517__u2527_/* $VF was: spr┗┧ */(Character.toString(' '));
            sprphja sprphjax = new sprphja(sprphja.spr_u222B__u00AC_/* $VF was: spr∫¬ */() * f, sprphja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() * ax);
            a.spr_u257A__u2540_/* $VF was: spr╺╀ */().spr_u2545__u00AC_/* $VF was: spr╅¬ */(Character.toString(' '), sprphjax);
         }

         if (!this.spr_u25A1__u2540_/* $VF was: spr□╀ */().equals(sprgeja.spr_u2031_)) {
            a.spr_u2583__u00B6_/* $VF was: spr▃¶ */(this.spr_u25A1__u2540_/* $VF was: spr□╀ */());
         }

         sprtnr sprtnrx;
         if (sprthn.spr_u250B__u00AC_/* $VF was: spr┋¬ */().spr_u00AC__u2519_/* $VF was: spr¬┙ */() * f < 1.0F) {
            a.spr_u2586__u2540_/* $VF was: spr▆╀ */(1.0F);
            sprtnrx = a;
         } else {
            a.spr_u2586__u2540_/* $VF was: spr▆╀ */(sprthn.spr_u250B__u00AC_/* $VF was: spr┋¬ */().spr_u00AC__u2519_/* $VF was: spr¬┙ */() * f);
            sprtnrx = a;
         }

         sprtnrx.spr_u250D__u00A9_/* $VF was: spr┍© */(sprthn.spr_u250B__u00AC_/* $VF was: spr┋¬ */().spr_u2535__u00AC_/* $VF was: spr┵¬ */());
         sprphja sprphja = sprthn.spr_u250B__u00AC_/* $VF was: spr┋¬ */().spr_u2517__u2527_/* $VF was: spr┗┧ */(a.spr_u2523__u00AC_/* $VF was: spr┣¬ */());
         String[] astring1 = new String[6];
         boolean flag = true;
         astring1[0] = "r";
         astring1[1] = "t";
         astring1[2] = "l";
         astring1[3] = "i";
         astring1[4] = "f";
         astring1[5] = sprlvd.spr_u2156__u201C_/* $VF was: spr⅖“ */("\b");
         String[] astring = astring1;
         int k = astring.length;

         int axxxx;
         for (int l2 = axxxx = 0; l2 < k; l2 = ++axxxx) {
            if (astring[axxxx] == sprthn.spr_u2523__u00AC_/* $VF was: spr┣¬ */()) {
               sprphja.spr_u2339__u00AC_/* $VF was: spr⌹¬ */(sprphja.spr_u222B__u00AC_/* $VF was: spr∫¬ */() * 2.0F);
            }
         }

         a.spr_u232B__u2509_/* $VF was: spr⌫┉ */(new sprphja(sprphja.spr_u222B__u00AC_/* $VF was: spr∫¬ */() * f, sprphja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() * ax));
         a.spr_u246B__u2541_/* $VF was: spr⑫╁ */(sprthn.spr_u250B__u00AC_/* $VF was: spr┋¬ */().spr_u25A7__u2527_/* $VF was: spr▧┧ */(32) * f);
         a.spr_u2545__u2541_/* $VF was: spr╅╁ */(sprthn.spr_u00AE__u2509_/* $VF was: spr®┉ */());
         a.spr_u2518__u2541_/* $VF was: spr┘╁ */(true);
         if (this.spr_u2500__u2541_/* $VF was: spr─╁ */()) {
            a.spr_u257D__u2509_/* $VF was: spr╽┉ */(
               new sprsuja(
                  a.spr_u2505__u2509_/* $VF was: spr┅┉ */().spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(),
                  a.spr_u2505__u2509_/* $VF was: spr┅┉ */().spr_u3181_() - (int)Math.floor(a.spr_u3004__u2013_/* $VF was: spr〄– */()) * ax
               )
            );
         }

         a.spr_u25A9__u00A7_/* $VF was: spr▩§ */(sprmqja.spr_u251E__u2019__uFEFF__u2014_/* $VF was: spr┞’﻿— */(sprthn.spr_u224C__u00B6_/* $VF was: spr≌¶ */().spr_u2447__u2528_/* $VF was: spr⑇┨ */()));
         sprxnr sprxnr;
         if (k1 == 0 && i == 0 && j == 0) {
            a.spr_u215E__u00A7_/* $VF was: spr⅞§ */(sprthn.spr_u250B__u00AC_/* $VF was: spr┋¬ */());
            sprxnr = this;
         } else {
            a.spr_u215E__u00A7_/* $VF was: spr⅞§ */(
               new sprhhp(
                  sprthn.spr_u250B__u00AC_/* $VF was: spr┋¬ */().spr_u00AC__u2519_/* $VF was: spr¬┙ */(),
                  a.spr_u2156__u00AE_/* $VF was: spr⅖® */(),
                  sprthn.spr_u250B__u00AC_/* $VF was: spr┋¬ */().spr_u251E__u2510_/* $VF was: spr┞┐ */()
               )
            );
            sprxnr = this;
         }

         sprxnr.spr_u2019_.add(a);
      }
   }

   public sprgeja spr_u215B__u2540_/* $VF was: spr⅛╀ */() {
      return this.spr_u201C_.size() > 0 ? this.spr_u201C_.spr_u2579__u2506_/* $VF was: spr╹┆ */() : sprgeja.spr_u2031_;
   }

   public static String spr_u2021__u2541_/* $VF was: spr‡╁ */(String s) {
      String a;
      String[] ax;
      if (((ax = s.split(",")[0].split(sprlyx.spr_u2156__u201C_/* $VF was: spr⅖“ */("\n\""))).length > 1 ? (a = ax[1]) : (a = ax[0])).indexOf(40) > 0) {
         a = a.substring(0, 0 + a.indexOf(40));
      }

      if (a.contains(sprlvd.spr_u2156__u201C_/* $VF was: spr⅖“ */("#\u0015"))) {
         a = a.replace(sprlyx.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001b]"), "");
      }

      if (a.contains("-")) {
         a = a.split("-")[0];
      }

      return a;
   }

   public static sprgeja spr_u2449__u2540_/* $VF was: spr⑉╀ */(sprxln sprxln) {
      sprgeja sprgeja = com.spire.presentation.packages.sprgeja.spr_u2031_;
      String s = "";
      s = new sprfpn().spr_u222C__u250B_/* $VF was: spr∬┋ */(sprxln);
      sprmon a;
      (a = new sprmon(s)).spr_u252A__u2508_/* $VF was: spr┪┈ */(0);
      sprsuja sprsuja = com.spire.presentation.packages.sprsuja.spr_u2518__u25A0_/* $VF was: spr┘■ */();
      sprsuja sprsujax = sprsuja.spr_u2518__u25A0_/* $VF was: spr┘■ */();
      sprvrx sprvrx = new sprvrx();
      int i = 0;
      sprsuja sprsujaxx = sprsuja.spr_u2518__u25A0_/* $VF was: spr┘■ */();

      label169:
      while (true) {
         sprmon sprmonx = a;

         int j;
         while ((j = sprmonx.spr_u257F__u2508_/* $VF was: spr╿┈ */()) != 0) {
            switch (j) {
               case 65:
               case 97:

                  sprsuja[] asprsuja8 = new sprsuja[1];
                  boolean flag5 = true;
                  sprsuja[] asprsuja4 = asprsuja8;
                  if (a.spr_u2587__u2508_/* $VF was: spr▇┈ */(asprsuja4)) {
                     float[] afloat11 = new float[1];
                     flag5 = true;
                     float[] afloat4 = afloat11;
                     float[] afloat12 = new float[1];
                     flag5 = true;
                     float[] afloat5 = afloat12;
                     float[] afloat13 = new float[1];
                     flag5 = true;
                     float[] afloat6 = afloat13;
                     sprsuja[] asprsuja9 = new sprsuja[1];
                     flag5 = true;
                     sprsuja[] asprsuja5 = asprsuja9;
                     a.spr_u251D__u2508_/* $VF was: spr┝┈ */(afloat4);
                     a.spr_u251D__u2508_/* $VF was: spr┝┈ */(afloat5);
                     a.spr_u251D__u2508_/* $VF was: spr┝┈ */(afloat6);
                     a.spr_u2587__u2508_/* $VF was: spr▇┈ */(asprsuja5);
                     sprvrx sprvrxx;
                     sprvrx sprvrxxx;
                     if (j == 97) {
                        asprsuja5[0] = new sprsuja(
                           sprsuja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + asprsuja5[0].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), sprsuja.spr_u3181_() + asprsuja5[0].spr_u3181_()
                        );
                        sprsuja sprsujaxxx = asprsuja5[0];
                        float f = asprsuja4[0].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */();
                        float f3 = asprsuja4[0].spr_u3181_();
                        double d0 = afloat4[0];
                        boolean flag9;
                        float[] afloat15;
                        if (afloat5[0] == 1.0) {
                           flag9 = true;
                           afloat15 = afloat6;
                        } else {
                           flag9 = false;
                           afloat15 = afloat6;
                        }

                        sprvrxxx = sprvrxx = spr_u2159__u2540_/* $VF was: spr⅙╀ */(sprsuja, sprsujaxxx, f, f3, d0, flag9, afloat15[0] != 1.0);
                     } else {
                        sprsuja sprsujaxxx = asprsuja5[0];
                        float f1 = asprsuja4[0].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */();
                        float f2 = asprsuja4[0].spr_u3181_();
                        double d1 = afloat4[0];
                        boolean flag6;
                        float[] afloat14;
                        if (afloat5[0] == 1.0) {
                           flag6 = true;
                           afloat14 = afloat6;
                        } else {
                           flag6 = false;
                           afloat14 = afloat6;
                        }

                        sprvrxxx = sprvrxx = spr_u2159__u2540_/* $VF was: spr⅙╀ */(sprsuja, sprsujaxxx, f1, f2, d1, flag6, afloat14[0] != 1.0);
                     }

                     sprvrx sprvrxxxx;
                     if (sprvrxxx.size() == 0) {
                        sprvrx.add(sprsuja);
                        sprvrx.add(asprsuja5[0]);
                        sprsuja = asprsuja5[0];
                        sprvrxxxx = sprvrxx;
                     } else {
                        if (sprvrxx.size() < 0) {
                           i = j;
                           sprmonx = a;
                           break;
                        }

                        sprvrxxxx = sprvrxx;
                     }

                     sprsuja = (sprsuja)sprvrxxxx.get(sprvrxx.size() - 1);
                     sprvrxx.clear();
                  }

                  i = j;
                  sprmonx = a;
                  break;
               case 66:
               case 68:
               case 69:
               case 71:
               case 73:
               case 74:
               case 75:
               case 78:
               case 79:
               case 80:
               case 81:
               case 82:
               case 84:
               case 85:
               case 87:
               case 88:
               case 89:
               case 91:
               case 92:
               case 93:
               case 94:
               case 95:
               case 96:
               case 98:
               case 100:
               case 101:
               case 102:
               case 103:
               case 105:
               case 106:
               case 107:
               case 110:
               case 111:
               case 112:
               case 113:
               case 114:
               case 116:
               case 117:
               case 119:
               case 120:
               case 121:
               default:
                  continue label169;
               case 67:
               case 99:
                  sprvrx sprvrxx;
                  (sprvrxx = new sprvrx()).add(sprsuja);
                  sprsuja[] ax = a.spr_u2521__u2508_/* $VF was: spr┡┈ */();
                  int k = ax.length;

                  int axx;
                  for (int j1 = axx = 0; j1 < k; j1 = ++axx) {
                     sprsuja sprsujaxxx = ax[axx];
                     if (j == 99) {
                        sprvrxx.add(
                           new sprsuja(sprsuja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + sprsujaxxx.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), sprsuja.spr_u3181_() + sprsujaxxx.spr_u3181_())
                        );
                     } else {
                        sprvrxx.add(sprsujaxxx);
                     }
                  }

                  sprvrx sprvrxxx;
                  if ((sprvrxx.size() - 1) % 3 == 0) {
                     sprvrxxx = sprvrxx;
                  } else {
                     sprvrx.spr_u2500__u2584_/* $VF was: spr─▄ */(sprvrxx);
                     sprvrxxx = sprvrxx;
                  }

                  sprsuja = (sprsuja)sprvrxxx.get(sprvrxx.size() - 1);
                  sprsujaxx = (sprsuja)sprvrxx.get(sprvrxx.size() - 2);
                  sprmonx = a;
                  sprvrxx.clear();
                  i = j;
                  break;
               case 70:
                  i = j;
                  sprmonx = a;
                  break;
               case 72:
                  float[] afloat10 = new float[1];
                  boolean flag4 = true;
                  float[] afloat3 = afloat10;
                  if (a.spr_u251D__u2508_/* $VF was: spr┝┈ */(afloat3) && sprsuja != null) {
                     sprvrx.add(sprsuja);
                     sprvrx.add(new sprsuja(afloat3[0], sprsuja.spr_u3181_()));
                     sprsuja = new sprsuja(afloat3[0], sprsuja.spr_u3181_());
                  }

                  i = j;
                  sprmonx = a;
                  break;
               case 76:
               case 108:
                  sprsuja[] asprsuja7 = new sprsuja[1];
                  boolean flag3 = true;
                  sprsuja[] asprsuja3 = asprsuja7;

                  for (sprmon sprmonxx = a; sprmonxx.spr_u2587__u2508_/* $VF was: spr▇┈ */(asprsuja3); sprmonxx = a) {
                     if (j == 108) {
                        asprsuja3[0] = new sprsuja(
                           sprsuja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + asprsuja3[0].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), sprsuja.spr_u3181_() + asprsuja3[0].spr_u3181_()
                        );
                     }

                     sprvrx.add(sprsuja);
                     sprvrx.add(asprsuja3[0]);
                     sprsuja = asprsuja3[0];
                  }

                  i = j;
                  sprmonx = a;
                  break;
               case 77:
               case 109:
                  sprsuja[] asprsuja6 = new sprsuja[1];
                  boolean flag2 = true;
                  sprsuja[] asprsuja2 = asprsuja6;
                  if (a.spr_u2587__u2508_/* $VF was: spr▇┈ */(asprsuja2)) {
                     if (j == 109) {
                        boolean flag8 = false;
                        asprsuja2[0] = new sprsuja(
                           sprsuja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + asprsuja2[0].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), sprsuja.spr_u3181_() + asprsuja2[0].spr_u3181_()
                        );
                     }

                     sprsujax = sprsuja = asprsuja2[0];
                  }

                  i = j;
                  sprmonx = a;
                  break;
               case 83:
               case 115:
                  sprvrx sprvrxx__local722_26;
                  (sprvrxx__local722_26 = new sprvrx()).add(sprsuja);
                  sprsuja[] ax__local724_29 = a.spr_u2521__u2508_/* $VF was: spr┡┈ */();
                  if (ax__local724_29.length == 2) {
                     int i1;
                     if (i != 115 && i != 83 && i != 67 && i != 99) {
                        sprvrxx__local722_26.add(sprsuja);
                        i1 = j;
                     } else {
                        sprvrxx__local722_26.add(
                           new sprsuja(
                              sprsuja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() - sprsujaxx.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + sprsuja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(),
                              sprsuja.spr_u3181_() - sprsujaxx.spr_u3181_() + sprsuja.spr_u3181_()
                           )
                        );
                        i1 = j;
                     }

                     sprvrx sprvrxxx__local740_29;
                     if (i1 == 115) {
                        sprvrxx__local722_26.add(new sprsuja(ax__local724_29[0].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + sprsuja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), ax__local724_29[0].spr_u3181_() + sprsuja.spr_u3181_()));
                        sprvrxxx__local740_29 = sprvrxx__local722_26;
                        sprvrxx__local722_26.add(new sprsuja(ax__local724_29[1].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + sprsuja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), ax__local724_29[1].spr_u3181_() + sprsuja.spr_u3181_()));
                     } else {
                        sprvrxxx__local740_29 = sprvrxx__local722_26;
                        sprvrxx__local722_26.add(new sprsuja(ax__local724_29[0].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), ax__local724_29[0].spr_u3181_()));
                        sprvrxx__local722_26.add(new sprsuja(ax__local724_29[1].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), ax__local724_29[1].spr_u3181_()));
                     }

                     sprsuja = (sprsuja)sprvrxxx__local740_29.get(sprvrxx__local722_26.size() - 1);
                     sprsujaxx = (sprsuja)sprvrxx__local722_26.get(sprvrxx__local722_26.size() - 2);
                     sprvrxx__local722_26.clear();
                     i = j;
                  }
                  continue label169;
               case 86:
                  float[] afloat9 = new float[1];
                  boolean flag1 = true;
                  float[] afloat2 = afloat9;
                  if (a.spr_u251D__u2508_/* $VF was: spr┝┈ */(afloat2) && sprsuja != null) {
                     sprvrx.add(sprsuja);
                     sprvrx.add(new sprsuja(sprsuja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), afloat2[0]));
                     sprsuja = new sprsuja(sprsuja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), afloat2[0]);
                  }

                  i = j;
                  sprmonx = a;
                  break;
               case 90:
               case 122:
                  if (a.spr_u244A__u2508_/* $VF was: spr⑊┈ */()) {
                     sprmonx = a;
                  } else {
                     sprsuja = sprsujax;
                     i = j;
                     sprmonx = a;
                  }
                  break;
               case 104:
                  float[] afloat8 = new float[1];
                  boolean flag = true;
                  float[] afloat1 = afloat8;
                  if (a.spr_u251D__u2508_/* $VF was: spr┝┈ */(afloat1)) {
                     sprvrx.add(sprsuja);
                     sprvrx.add(new sprsuja(sprsuja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + afloat1[0], sprsuja.spr_u3181_()));
                     sprsuja = new sprsuja(sprsuja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + afloat1[0], sprsuja.spr_u3181_());
                  }

                  i = j;
                  sprmonx = a;
                  break;
               case 118:
                  float[] afloat7 = new float[1];
                  boolean flag7 = true;
                  float[] afloat = afloat7;
                  if (a.spr_u251D__u2508_/* $VF was: spr┝┈ */(afloat)) {
                     sprvrx.add(sprsuja);
                     sprvrx.add(new sprsuja(sprsuja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), sprsuja.spr_u3181_() + afloat[0]));
                     sprsuja = new sprsuja(sprsuja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), sprsuja.spr_u3181_() + afloat[0]);
                  }

                  i = j;
                  sprmonx = a;
            }
         }

         if (sprvrx.size() > 0) {
            sprgeja = spr_u06E9__u2541_/* $VF was: spr۩╁ */(sprvrx);
         }

         return sprgeja;
      }
   }

   @Override
   public void spr_u3180__u2507_/* $VF was: sprㆀ┇ */(sprsqn sprsqn) {
   }

   public boolean spr_u2500__u2541_/* $VF was: spr─╁ */() {
      return this.spr_u00B6_;
   }

   @Override
   public void spr_u2580__u2507_/* $VF was: spr▀┇ */(sprvjn sprvjn) {
      sprvjn.spr_u2591__u2509_/* $VF was: spr░┉ */(this);
   }

   public void spr_u215E__u2540_/* $VF was: spr⅞╀ */(boolean i) {
      this.spr_u00B6_ = (boolean)i;
   }

   @Override
   public void spr_u2512__u2507_/* $VF was: spr┒┇ */(sprson sprson) {
      sprson sprsonx = (sprson)sprson.spr_u2547__u2509_/* $VF was: spr╇┉ */();
      sprmmr sprmmr = new sprmmr();
      sprtqo sprtqo = sprsonx.spr_u222C__u2509_/* $VF was: spr∬┉ */();
      sprgeja sprgeja = new sprgeja(
         sprson.spr_u2122__u2013_/* $VF was: spr™– */().spr_u2580__u2509_/* $VF was: spr▀┉ */(),
         sprson.spr_u2122__u2013_/* $VF was: spr™– */().spr_u250E__u250A_/* $VF was: spr┎┊ */(),
         sprson.spr_u2122__u2013_/* $VF was: spr™– */().spr_u222B__u00AC_/* $VF was: spr∫¬ */(),
         sprson.spr_u2122__u2013_/* $VF was: spr™– */().spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */()
      );
      if (!sprtqo.spr_u2501__u251C_/* $VF was: spr━├ */(sprtqo)) {
         sprgeja = sprtqo.spr_u2551__u251B_/* $VF was: spr║┛ */(sprgeja);
      }

      sprgeja sprgejax = sprsonx.spr_u2122__u2013_/* $VF was: spr™– */();
      sprvrx a = new sprvrx();
      a.add(new sprsuja(sprgejax.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), sprgejax.spr_u3181_()));
      a.add(new sprsuja(sprgejax.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + sprgejax.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), sprgejax.spr_u3181_()));
      a.add(new sprsuja(sprgejax.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), sprgejax.spr_u3181_() + sprgejax.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */()));
      a.add(
         new sprsuja(sprgejax.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + sprgejax.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), sprgejax.spr_u3181_() + sprgejax.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */())
      );
      sprsuja[] asprsuja1 = new sprsuja[a.size()];
      boolean flag = true;
      sprsuja[] asprsuja = asprsuja1;

      int ax;
      for (int j = ax = 0; j < a.size(); j = ax) {
         sprsuja axx = (sprsuja)a.get(ax);
         float axxx = axx.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */();
         float f1 = axx.spr_u3181_();
         float f2 = 0.0F;
         float axxxx = 0.0F;
         Iterator axxxxx;
         if (this.spr_u00A9_.size() > 0) {
            for (Iterator iterator1 = axxxxx = this.spr_u00A9_.iterator(); iterator1.hasNext(); iterator1 = axxxxx) {
               sprqgp axxxxxx;
               if (Math.atan2((axxxxxx = (sprqgp)axxxxx.next()).spr_u2534__u2520_/* $VF was: spr┴┠ */(), axxxxxx.spr_u254B__u2527_/* $VF was: spr╋┧ */()) * (180.0 / Math.PI) != 0.0) {
                  sprmmr.spr_u2587__u2540_/* $VF was: spr▇╀ */(axxxxxx);
               }

               f2 = axxxxxx.spr_u254B__u2527_/* $VF was: spr╋┧ */() * axxx + axxxxxx.spr_u2578__u2520_/* $VF was: spr╸┠ */() * f1 + axxxxxx.spr_u251F__u2520_/* $VF was: spr┟┠ */();
               axxxx = axxxxxx.spr_u2534__u2520_/* $VF was: spr┴┠ */() * axxx + axxxxxx.spr_u2539__u2527_/* $VF was: spr┹┧ */() * f1 + axxxxxx.spr_u2505__u2527_/* $VF was: spr┅┧ */();
               axxx = f2;
               f1 = axxxx;
            }
         }

         int k = ax;
         sprsuja sprsujax = new sprsuja(f2, axxxx);
         ax++;
         asprsuja[k] = sprsujax;
      }

      a.clear();
      a.spr_u2512__u2510_/* $VF was: spr┒┐ */(asprsuja);
      sprgeja sprgejaxx = spr_u06E9__u2541_/* $VF was: spr۩╁ */(a);
      sprmmr.spr_u257D__u2509_/* $VF was: spr╽┉ */(new sprsuja(sprgejaxx.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), sprgejaxx.spr_u3181_()));
      sprmmr.spr_u2339__u00AC_/* $VF was: spr⌹¬ */(sprgejaxx.spr_u222B__u00AC_/* $VF was: spr∫¬ */());
      sprmmr.spr_u2581__u2539_/* $VF was: spr▁┹ */(sprgejaxx.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */());
      sprmmr.spr_u2594__u2540_/* $VF was: spr▔╀ */(sprsonx.spr_u2013__u2508_/* $VF was: spr–┈ */());
      this.spr_u2019_.add(sprmmr);
   }

   public boolean spr_u2551__u2540_/* $VF was: spr║╀ */(String s) {
      return s != null ? s.length() == 0 : true;
   }

   public sprxnr() {
      this.spr_u2019_ = null;
      this.spr_u2020_ = new sprvrx<>();
      this.spr_u2031_ = new sprvrx<>();
      this.spr_u00B6_ = false;
      this.spr_u201C_ = new sprnfka<>();
      this.spr_u2018_ = new sprnfka<>();
      this.spr_u00A9_ = new sprnfka<>();
      this.spr_u201D_ = 1.0E-5F;
      this.spr_u2019_ = new sprvrx<>();
   }

   @Override
   public void spr_u258F__u2507_/* $VF was: spr▏┇ */(sprmrn sprmrn) {
      if (!this.spr_u2500__u2541_/* $VF was: spr─╁ */() && sprmrn.spr_u322B__u20E1__u00AC_/* $VF was: spr㈫⃡¬ */() != null) {
         this.spr_u00A9_.spr_u252A__u2522_/* $VF was: spr┪┢ */(sprmrn.spr_u322B__u20E1__u00AC_/* $VF was: spr㈫⃡¬ */());
      }

      if (spr_u2524__u2509_/* $VF was: spr┤┉ */(sprmrn)) {
         sprlsn a;
         if (sprmrn.spr_u2500__u00A9_/* $VF was: spr─© */() != null
            && sprmrn.spr_u2500__u00A9_/* $VF was: spr─© */().spr_u21C7__u2018_/* $VF was: spr⇇‘ */().size() > 0
            && (
               Math.abs(
                        (a = (sprlsn)sprmrn.spr_u2500__u00A9_/* $VF was: spr─© */().spr_u21C7__u2018_/* $VF was: spr⇇‘ */().get(0))
                           .spr_u3004__u2509_/* $VF was: spr〄┉ */()
                           .spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */()
                     )
                     > 1.0E7
                  || Math.abs(a.spr_u3004__u2509_/* $VF was: spr〄┉ */().spr_u3181_()) > 1.0E7
            )) {
            return;
         }

         sprgeja sprgeja = spr_u2449__u2540_/* $VF was: spr⑉╀ */(sprmrn.spr_u2500__u00A9_/* $VF was: spr─© */());
         sprgeja sprgejax = new sprgeja(
            sprgeja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), sprgeja.spr_u3181_(), sprgeja.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), sprgeja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */()
         );
         this.spr_u201C_.spr_u252A__u2522_/* $VF was: spr┪┢ */(sprgeja);
         this.spr_u2018_.spr_u252A__u2522_/* $VF was: spr┪┢ */(sprgejax);
      }
   }

   private static com.spire.presentation.packages.sprgeja spr_u06E9__u2541_(com.spire.presentation.packages.sprvrx<com.spire.presentation.packages.sprsuja> arg0) {
      if (arg0 == null) {
         com.spire.presentation.packages.sprquha recoveredValue3 = new com.spire.presentation.packages.sprquha((java.lang.String)((com.spire.presentation.packages.sprlyx.spr_u2156__u201C_((java.lang.String)(("\u0002a3)&f?g\")5f:e3j\"`9gvj7g8f\")4lvg#e:)9{vl;y\"p"))))));
         throw recoveredValue3;
      } else {
         int recoveredValue4 = ((com.spire.presentation.packages.sprvrx)(arg0)).size();
         if (!(recoveredValue4 != 0)) {
            com.spire.presentation.packages.sprquha recoveredValue8 = new com.spire.presentation.packages.sprquha((java.lang.String)((com.spire.presentation.packages.sprlyx.spr_u2156__u201C_((java.lang.String)(("\u0002a3)&f?g\")5f:e3j\"`9gvj7g8f\")4lvg#e:)9{vl;y\"p"))))));
            throw recoveredValue8;
         }
         float recoveredValue9 = 3.4028234663852886e+38F;
         float recoveredValue10 = 1.401298464324817e-45F;
         float recoveredValue11 = 3.4028234663852886e+38F;
         float recoveredValue12 = 1.401298464324817e-45F;
         java.util.Iterator recoveredValue13 = ((com.spire.presentation.packages.sprvrx)(arg0)).iterator();
         java.util.Iterator recoveredValue14 = recoveredValue13;
         float recoveredValue15 = (float)(recoveredValue9);
         float recoveredValue16 = (float)(recoveredValue10);
         float recoveredValue17 = (float)(recoveredValue11);
         float recoveredValue18 = (float)(recoveredValue12);
         looprecoveredValue19: while (true) {
            boolean recoveredValue20 = ((java.util.Iterator)(recoveredValue14)).hasNext();
            if ((recoveredValue20 ? 1 : 0) == 0) {
               float recoveredValue21 = (recoveredValue16 - recoveredValue15);
               float recoveredValue22 = recoveredValue21;
               float recoveredValue23 = (recoveredValue18 - recoveredValue17);
               float recoveredValue24 = recoveredValue23;
               com.spire.presentation.packages.sprgeja recoveredValue26 = new com.spire.presentation.packages.sprgeja((float)(recoveredValue15), (float)(recoveredValue17), (float)(recoveredValue22), (float)(recoveredValue24));
               return (com.spire.presentation.packages.sprgeja)(recoveredValue26);
            } else {
               java.lang.Object recoveredValue27 = ((java.util.Iterator)(recoveredValue14)).next();
               com.spire.presentation.packages.sprsuja recoveredValue28 = (com.spire.presentation.packages.sprsuja)((java.lang.Object)(recoveredValue27));
               com.spire.presentation.packages.sprsuja recoveredValue29 = recoveredValue28;
               float recoveredValue30 = ((com.spire.presentation.packages.sprsuja)(recoveredValue28)).spr_u2546__uFEFF__u2014_();
               int recoveredValue31 = (recoveredValue30 < recoveredValue15 ? -1 : recoveredValue30 == recoveredValue15 ? 0 : 1);
               if (recoveredValue31 >= 0) {
                  float recoveredValue32 = ((com.spire.presentation.packages.sprsuja)(recoveredValue29)).spr_u2546__uFEFF__u2014_();
                  int recoveredValue33 = (recoveredValue32 > recoveredValue16 ? 1 : recoveredValue32 == recoveredValue16 ? 0 : -1);
                  if (recoveredValue33 <= 0) {
                     float recoveredValue34 = ((com.spire.presentation.packages.sprsuja)(recoveredValue29)).spr_u3181_();
                     int recoveredValue35 = (recoveredValue34 < recoveredValue17 ? -1 : recoveredValue34 == recoveredValue17 ? 0 : 1);
                     if (recoveredValue35 >= 0) {
                        float recoveredValue36 = ((com.spire.presentation.packages.sprsuja)(recoveredValue29)).spr_u3181_();
                        int recoveredValue37 = (recoveredValue36 > recoveredValue18 ? 1 : recoveredValue36 == recoveredValue18 ? 0 : -1);
                        if (recoveredValue37 <= 0) {
                           float recoveredValue38 = (float)(recoveredValue15);
                           float recoveredValue39 = (float)(recoveredValue16);
                           float recoveredValue40 = (float)(recoveredValue17);
                           float recoveredValue41 = (float)(recoveredValue18);
                           recoveredValue15 = recoveredValue38;
                           recoveredValue16 = recoveredValue39;
                           recoveredValue17 = recoveredValue40;
                           recoveredValue18 = recoveredValue41;
                           continue looprecoveredValue19;
                        } else {
                           float recoveredValue42 = ((com.spire.presentation.packages.sprsuja)(recoveredValue29)).spr_u3181_();
                           float recoveredValue43 = recoveredValue42;
                           float recoveredValue44 = (float)(recoveredValue15);
                           float recoveredValue45 = (float)(recoveredValue16);
                           float recoveredValue46 = (float)(recoveredValue17);
                           float recoveredValue47 = (float)(recoveredValue43);
                           recoveredValue15 = recoveredValue44;
                           recoveredValue16 = recoveredValue45;
                           recoveredValue17 = recoveredValue46;
                           recoveredValue18 = recoveredValue47;
                           continue looprecoveredValue19;
                        }
                     } else {
                        float recoveredValue48 = ((com.spire.presentation.packages.sprsuja)(recoveredValue29)).spr_u3181_();
                        float recoveredValue49 = recoveredValue48;
                        float recoveredValue50 = ((com.spire.presentation.packages.sprsuja)(recoveredValue29)).spr_u3181_();
                        int recoveredValue51 = (recoveredValue50 > recoveredValue18 ? 1 : recoveredValue50 == recoveredValue18 ? 0 : -1);
                        if (recoveredValue51 <= 0) {
                           float recoveredValue52 = (float)(recoveredValue15);
                           float recoveredValue53 = (float)(recoveredValue16);
                           float recoveredValue54 = (float)(recoveredValue49);
                           float recoveredValue55 = (float)(recoveredValue18);
                           recoveredValue15 = recoveredValue52;
                           recoveredValue16 = recoveredValue53;
                           recoveredValue17 = recoveredValue54;
                           recoveredValue18 = recoveredValue55;
                           continue looprecoveredValue19;
                        } else {
                           float recoveredValue56 = ((com.spire.presentation.packages.sprsuja)(recoveredValue29)).spr_u3181_();
                           float recoveredValue57 = recoveredValue56;
                           float recoveredValue58 = (float)(recoveredValue15);
                           float recoveredValue59 = (float)(recoveredValue16);
                           float recoveredValue60 = (float)(recoveredValue49);
                           float recoveredValue61 = (float)(recoveredValue57);
                           recoveredValue15 = recoveredValue58;
                           recoveredValue16 = recoveredValue59;
                           recoveredValue17 = recoveredValue60;
                           recoveredValue18 = recoveredValue61;
                           continue looprecoveredValue19;
                        }
                     }
                  } else {
                     float recoveredValue62 = ((com.spire.presentation.packages.sprsuja)(recoveredValue29)).spr_u2546__uFEFF__u2014_();
                     float recoveredValue63 = recoveredValue62;
                     float recoveredValue64 = ((com.spire.presentation.packages.sprsuja)(recoveredValue29)).spr_u3181_();
                     int recoveredValue65 = (recoveredValue64 < recoveredValue17 ? -1 : recoveredValue64 == recoveredValue17 ? 0 : 1);
                     if (recoveredValue65 >= 0) {
                        float recoveredValue66 = ((com.spire.presentation.packages.sprsuja)(recoveredValue29)).spr_u3181_();
                        int recoveredValue67 = (recoveredValue66 > recoveredValue18 ? 1 : recoveredValue66 == recoveredValue18 ? 0 : -1);
                        if (recoveredValue67 <= 0) {
                           float recoveredValue68 = (float)(recoveredValue15);
                           float recoveredValue69 = (float)(recoveredValue63);
                           float recoveredValue70 = (float)(recoveredValue17);
                           float recoveredValue71 = (float)(recoveredValue18);
                           recoveredValue15 = recoveredValue68;
                           recoveredValue16 = recoveredValue69;
                           recoveredValue17 = recoveredValue70;
                           recoveredValue18 = recoveredValue71;
                           continue looprecoveredValue19;
                        } else {
                           float recoveredValue72 = ((com.spire.presentation.packages.sprsuja)(recoveredValue29)).spr_u3181_();
                           float recoveredValue73 = recoveredValue72;
                           float recoveredValue74 = (float)(recoveredValue15);
                           float recoveredValue75 = (float)(recoveredValue63);
                           float recoveredValue76 = (float)(recoveredValue17);
                           float recoveredValue77 = (float)(recoveredValue73);
                           recoveredValue15 = recoveredValue74;
                           recoveredValue16 = recoveredValue75;
                           recoveredValue17 = recoveredValue76;
                           recoveredValue18 = recoveredValue77;
                           continue looprecoveredValue19;
                        }
                     } else {
                        float recoveredValue78 = ((com.spire.presentation.packages.sprsuja)(recoveredValue29)).spr_u3181_();
                        float recoveredValue79 = recoveredValue78;
                        float recoveredValue80 = ((com.spire.presentation.packages.sprsuja)(recoveredValue29)).spr_u3181_();
                        int recoveredValue81 = (recoveredValue80 > recoveredValue18 ? 1 : recoveredValue80 == recoveredValue18 ? 0 : -1);
                        if (recoveredValue81 <= 0) {
                           float recoveredValue82 = (float)(recoveredValue15);
                           float recoveredValue83 = (float)(recoveredValue63);
                           float recoveredValue84 = (float)(recoveredValue79);
                           float recoveredValue85 = (float)(recoveredValue18);
                           recoveredValue15 = recoveredValue82;
                           recoveredValue16 = recoveredValue83;
                           recoveredValue17 = recoveredValue84;
                           recoveredValue18 = recoveredValue85;
                           continue looprecoveredValue19;
                        } else {
                           float recoveredValue86 = ((com.spire.presentation.packages.sprsuja)(recoveredValue29)).spr_u3181_();
                           float recoveredValue87 = recoveredValue86;
                           float recoveredValue88 = (float)(recoveredValue15);
                           float recoveredValue89 = (float)(recoveredValue63);
                           float recoveredValue90 = (float)(recoveredValue79);
                           float recoveredValue91 = (float)(recoveredValue87);
                           recoveredValue15 = recoveredValue88;
                           recoveredValue16 = recoveredValue89;
                           recoveredValue17 = recoveredValue90;
                           recoveredValue18 = recoveredValue91;
                           continue looprecoveredValue19;
                        }
                     }
                  }
               } else {
                  float recoveredValue92 = ((com.spire.presentation.packages.sprsuja)(recoveredValue29)).spr_u2546__uFEFF__u2014_();
                  float recoveredValue93 = recoveredValue92;
                  float recoveredValue94 = ((com.spire.presentation.packages.sprsuja)(recoveredValue29)).spr_u2546__uFEFF__u2014_();
                  int recoveredValue95 = (recoveredValue94 > recoveredValue16 ? 1 : recoveredValue94 == recoveredValue16 ? 0 : -1);
                  if (recoveredValue95 <= 0) {
                     float recoveredValue96 = ((com.spire.presentation.packages.sprsuja)(recoveredValue29)).spr_u3181_();
                     int recoveredValue97 = (recoveredValue96 < recoveredValue17 ? -1 : recoveredValue96 == recoveredValue17 ? 0 : 1);
                     if (recoveredValue97 >= 0) {
                        float recoveredValue98 = ((com.spire.presentation.packages.sprsuja)(recoveredValue29)).spr_u3181_();
                        int recoveredValue99 = (recoveredValue98 > recoveredValue18 ? 1 : recoveredValue98 == recoveredValue18 ? 0 : -1);
                        if (recoveredValue99 <= 0) {
                           float recoveredValue100 = (float)(recoveredValue93);
                           float recoveredValue101 = (float)(recoveredValue16);
                           float recoveredValue102 = (float)(recoveredValue17);
                           float recoveredValue103 = (float)(recoveredValue18);
                           recoveredValue15 = recoveredValue100;
                           recoveredValue16 = recoveredValue101;
                           recoveredValue17 = recoveredValue102;
                           recoveredValue18 = recoveredValue103;
                           continue looprecoveredValue19;
                        } else {
                           float recoveredValue104 = ((com.spire.presentation.packages.sprsuja)(recoveredValue29)).spr_u3181_();
                           float recoveredValue105 = recoveredValue104;
                           float recoveredValue106 = (float)(recoveredValue93);
                           float recoveredValue107 = (float)(recoveredValue16);
                           float recoveredValue108 = (float)(recoveredValue17);
                           float recoveredValue109 = (float)(recoveredValue105);
                           recoveredValue15 = recoveredValue106;
                           recoveredValue16 = recoveredValue107;
                           recoveredValue17 = recoveredValue108;
                           recoveredValue18 = recoveredValue109;
                           continue looprecoveredValue19;
                        }
                     } else {
                        float recoveredValue110 = ((com.spire.presentation.packages.sprsuja)(recoveredValue29)).spr_u3181_();
                        float recoveredValue111 = recoveredValue110;
                        float recoveredValue112 = ((com.spire.presentation.packages.sprsuja)(recoveredValue29)).spr_u3181_();
                        int recoveredValue113 = (recoveredValue112 > recoveredValue18 ? 1 : recoveredValue112 == recoveredValue18 ? 0 : -1);
                        if (recoveredValue113 <= 0) {
                           float recoveredValue114 = (float)(recoveredValue93);
                           float recoveredValue115 = (float)(recoveredValue16);
                           float recoveredValue116 = (float)(recoveredValue111);
                           float recoveredValue117 = (float)(recoveredValue18);
                           recoveredValue15 = recoveredValue114;
                           recoveredValue16 = recoveredValue115;
                           recoveredValue17 = recoveredValue116;
                           recoveredValue18 = recoveredValue117;
                           continue looprecoveredValue19;
                        } else {
                           float recoveredValue118 = ((com.spire.presentation.packages.sprsuja)(recoveredValue29)).spr_u3181_();
                           float recoveredValue119 = recoveredValue118;
                           float recoveredValue120 = (float)(recoveredValue93);
                           float recoveredValue121 = (float)(recoveredValue16);
                           float recoveredValue122 = (float)(recoveredValue111);
                           float recoveredValue123 = (float)(recoveredValue119);
                           recoveredValue15 = recoveredValue120;
                           recoveredValue16 = recoveredValue121;
                           recoveredValue17 = recoveredValue122;
                           recoveredValue18 = recoveredValue123;
                           continue looprecoveredValue19;
                        }
                     }
                  } else {
                     float recoveredValue124 = ((com.spire.presentation.packages.sprsuja)(recoveredValue29)).spr_u2546__uFEFF__u2014_();
                     float recoveredValue125 = recoveredValue124;
                     float recoveredValue126 = ((com.spire.presentation.packages.sprsuja)(recoveredValue29)).spr_u3181_();
                     int recoveredValue127 = (recoveredValue126 < recoveredValue17 ? -1 : recoveredValue126 == recoveredValue17 ? 0 : 1);
                     if (recoveredValue127 >= 0) {
                        float recoveredValue128 = ((com.spire.presentation.packages.sprsuja)(recoveredValue29)).spr_u3181_();
                        int recoveredValue129 = (recoveredValue128 > recoveredValue18 ? 1 : recoveredValue128 == recoveredValue18 ? 0 : -1);
                        if (recoveredValue129 <= 0) {
                           float recoveredValue130 = (float)(recoveredValue93);
                           float recoveredValue131 = (float)(recoveredValue125);
                           float recoveredValue132 = (float)(recoveredValue17);
                           float recoveredValue133 = (float)(recoveredValue18);
                           recoveredValue15 = recoveredValue130;
                           recoveredValue16 = recoveredValue131;
                           recoveredValue17 = recoveredValue132;
                           recoveredValue18 = recoveredValue133;
                           continue looprecoveredValue19;
                        } else {
                           float recoveredValue134 = ((com.spire.presentation.packages.sprsuja)(recoveredValue29)).spr_u3181_();
                           float recoveredValue135 = recoveredValue134;
                           float recoveredValue136 = (float)(recoveredValue93);
                           float recoveredValue137 = (float)(recoveredValue125);
                           float recoveredValue138 = (float)(recoveredValue17);
                           float recoveredValue139 = (float)(recoveredValue135);
                           recoveredValue15 = recoveredValue136;
                           recoveredValue16 = recoveredValue137;
                           recoveredValue17 = recoveredValue138;
                           recoveredValue18 = recoveredValue139;
                           continue looprecoveredValue19;
                        }
                     } else {
                        float recoveredValue140 = ((com.spire.presentation.packages.sprsuja)(recoveredValue29)).spr_u3181_();
                        float recoveredValue141 = recoveredValue140;
                        float recoveredValue142 = ((com.spire.presentation.packages.sprsuja)(recoveredValue29)).spr_u3181_();
                        int recoveredValue143 = (recoveredValue142 > recoveredValue18 ? 1 : recoveredValue142 == recoveredValue18 ? 0 : -1);
                        if (recoveredValue143 <= 0) {
                           float recoveredValue144 = (float)(recoveredValue93);
                           float recoveredValue145 = (float)(recoveredValue125);
                           float recoveredValue146 = (float)(recoveredValue141);
                           float recoveredValue147 = (float)(recoveredValue18);
                           recoveredValue15 = recoveredValue144;
                           recoveredValue16 = recoveredValue145;
                           recoveredValue17 = recoveredValue146;
                           recoveredValue18 = recoveredValue147;
                           continue looprecoveredValue19;
                        } else {
                           float recoveredValue148 = ((com.spire.presentation.packages.sprsuja)(recoveredValue29)).spr_u3181_();
                           float recoveredValue149 = recoveredValue148;
                           float recoveredValue150 = (float)(recoveredValue93);
                           float recoveredValue151 = (float)(recoveredValue125);
                           float recoveredValue152 = (float)(recoveredValue141);
                           float recoveredValue153 = (float)(recoveredValue149);
                           recoveredValue15 = recoveredValue150;
                           recoveredValue16 = recoveredValue151;
                           recoveredValue17 = recoveredValue152;
                           recoveredValue18 = recoveredValue153;
                           continue looprecoveredValue19;
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private /* synthetic */ boolean spr_u253E__u2541_(sprvrx<sprsqr> points) {
        if (points == null || points.size() != 4) {
            return false;
        }
        if (this.spr_u2509__u2540_(points)) {
            return false;
        }
        for (int[] a : this.spr_u2339__u2541_()) {
            sprsuja a2;
            sprsuja a3;
            sprsuja a4;
            sprsuja a5 = ((sprsqr)points.get(a[0])).spr_u25A8__u21A0_();
            if (!this.spr_u2476__u2540_(a5, a4 = ((sprsqr)points.get(a[1])).spr_u25A8__u21A0_(), a3 = ((sprsqr)points.get(a[2])).spr_u25A8__u21A0_(), a2 = ((sprsqr)points.get(a[3])).spr_u25A8__u21A0_())) continue;
            return true;
        }
        return false;
    }


   private boolean spr_u2476__u2540_(com.spire.presentation.packages.sprsuja arg0, com.spire.presentation.packages.sprsuja arg1, com.spire.presentation.packages.sprsuja arg2, com.spire.presentation.packages.sprsuja arg3) {
      float recoveredValue0 = ((com.spire.presentation.packages.sprsuja)(arg1)).spr_u2546__uFEFF__u2014_();
      float recoveredValue1 = ((com.spire.presentation.packages.sprsuja)(arg0)).spr_u2546__uFEFF__u2014_();
      float recoveredValue2 = (recoveredValue0 - recoveredValue1);
      float recoveredValue3 = recoveredValue2;
      float recoveredValue4 = ((com.spire.presentation.packages.sprsuja)(arg1)).spr_u3181_();
      float recoveredValue5 = ((com.spire.presentation.packages.sprsuja)(arg0)).spr_u3181_();
      float recoveredValue6 = (recoveredValue4 - recoveredValue5);
      float recoveredValue7 = recoveredValue6;
      float recoveredValue8 = ((com.spire.presentation.packages.sprsuja)(arg2)).spr_u2546__uFEFF__u2014_();
      float recoveredValue9 = ((com.spire.presentation.packages.sprsuja)(arg1)).spr_u2546__uFEFF__u2014_();
      float recoveredValue10 = (recoveredValue8 - recoveredValue9);
      float recoveredValue11 = recoveredValue10;
      float recoveredValue12 = ((com.spire.presentation.packages.sprsuja)(arg2)).spr_u3181_();
      float recoveredValue13 = ((com.spire.presentation.packages.sprsuja)(arg1)).spr_u3181_();
      float recoveredValue14 = (recoveredValue12 - recoveredValue13);
      float recoveredValue15 = recoveredValue14;
      float recoveredValue16 = ((com.spire.presentation.packages.sprsuja)(arg3)).spr_u2546__uFEFF__u2014_();
      float recoveredValue17 = ((com.spire.presentation.packages.sprsuja)(arg2)).spr_u2546__uFEFF__u2014_();
      float recoveredValue18 = (recoveredValue16 - recoveredValue17);
      float recoveredValue19 = recoveredValue18;
      float recoveredValue20 = ((com.spire.presentation.packages.sprsuja)(arg3)).spr_u3181_();
      float recoveredValue21 = ((com.spire.presentation.packages.sprsuja)(arg2)).spr_u3181_();
      float recoveredValue22 = (recoveredValue20 - recoveredValue21);
      float recoveredValue23 = recoveredValue22;
      float recoveredValue24 = ((com.spire.presentation.packages.sprsuja)(arg0)).spr_u2546__uFEFF__u2014_();
      float recoveredValue25 = ((com.spire.presentation.packages.sprsuja)(arg3)).spr_u2546__uFEFF__u2014_();
      float recoveredValue26 = (recoveredValue24 - recoveredValue25);
      float recoveredValue27 = recoveredValue26;
      float recoveredValue28 = ((com.spire.presentation.packages.sprsuja)(arg0)).spr_u3181_();
      float recoveredValue29 = ((com.spire.presentation.packages.sprsuja)(arg3)).spr_u3181_();
      float recoveredValue30 = (recoveredValue28 - recoveredValue29);
      float recoveredValue31 = recoveredValue30;
      boolean recoveredValue32 = this.spr_u2531__u2540_((float)(recoveredValue3), (float)(recoveredValue7), (float)(recoveredValue11), (float)(recoveredValue15));
      if ((recoveredValue32 ? 1 : 0) != 0) {
         boolean recoveredValue33 = this.spr_u2531__u2540_((float)(recoveredValue11), (float)(recoveredValue15), (float)(recoveredValue19), (float)(recoveredValue23));
         if ((recoveredValue33 ? 1 : 0) != 0) {
            boolean recoveredValue34 = this.spr_u2531__u2540_((float)(recoveredValue19), (float)(recoveredValue23), (float)(recoveredValue27), (float)(recoveredValue31));
            if ((recoveredValue34 ? 1 : 0) != 0) {
               boolean recoveredValue35 = this.spr_u2531__u2540_((float)(recoveredValue27), (float)(recoveredValue31), (float)(recoveredValue3), (float)(recoveredValue7));
               if ((recoveredValue35 ? 1 : 0) != 0) {
                  float recoveredValue36 = this.spr_u2534__u2541_((com.spire.presentation.packages.sprsuja)(arg0), (com.spire.presentation.packages.sprsuja)(arg2));
                  float recoveredValue37 = this.spr_u2534__u2541_((com.spire.presentation.packages.sprsuja)(arg1), (com.spire.presentation.packages.sprsuja)(arg3));
                  float recoveredValue38 = (recoveredValue36 - recoveredValue37);
                  float recoveredValue39 = java.lang.Math.abs((float)(recoveredValue38));
                  float recoveredValue40 = this.spr_u201D_;
                  int recoveredValue41 = (recoveredValue39 < recoveredValue40 ? -1 : recoveredValue39 == recoveredValue40 ? 0 : 1);
                  if (recoveredValue41 >= 0) {
                     return ((0 & 1) != 0);
                  } else {
                     return ((1 & 1) != 0);
                  }
               } else {
                  return ((0 & 1) != 0);
               }
            } else {
               return ((0 & 1) != 0);
            }
         } else {
            return ((0 & 1) != 0);
         }
      } else {
         return ((0 & 1) != 0);
      }
   }

   private boolean spr_u2531__u2540_(float arg0, float arg1, float arg2, float arg3) {
      float recoveredValue0 = (arg0 * arg2);
      float recoveredValue1 = (arg1 * arg3);
      float recoveredValue2 = (recoveredValue0 + recoveredValue1);
      float recoveredValue3 = java.lang.Math.abs((float)(recoveredValue2));
      float recoveredValue4 = this.spr_u201D_;
      int recoveredValue5 = (recoveredValue3 < recoveredValue4 ? -1 : recoveredValue3 == recoveredValue4 ? 0 : 1);
      if (recoveredValue5 >= 0) {
         return ((0 & 1) != 0);
      } else {
         return ((1 & 1) != 0);
      }
   }

   private java.util.List<int[]> spr_u2339__u2541_() {
      java.util.ArrayList recoveredValue1 = new java.util.ArrayList();
      java.util.ArrayList recoveredValue2 = recoveredValue1;
      int[] recoveredValue3 = new int[4];
      recoveredValue3[0] = 0;
      recoveredValue3[1] = 1;
      recoveredValue3[2] = 2;
      recoveredValue3[3] = 3;
      boolean recoveredValue4 = ((java.util.List)(recoveredValue1)).add((java.lang.Object)(recoveredValue3));
      int[] recoveredValue5 = new int[4];
      recoveredValue5[0] = 0;
      recoveredValue5[1] = 1;
      recoveredValue5[2] = 3;
      recoveredValue5[3] = 2;
      boolean recoveredValue6 = ((java.util.List)(recoveredValue2)).add((java.lang.Object)(recoveredValue5));
      int[] recoveredValue7 = new int[4];
      recoveredValue7[0] = 0;
      recoveredValue7[1] = 2;
      recoveredValue7[2] = 1;
      recoveredValue7[3] = 3;
      boolean recoveredValue8 = ((java.util.List)(recoveredValue2)).add((java.lang.Object)(recoveredValue7));
      int[] recoveredValue9 = new int[4];
      recoveredValue9[0] = 0;
      recoveredValue9[1] = 3;
      recoveredValue9[2] = 1;
      recoveredValue9[3] = 2;
      boolean recoveredValue10 = ((java.util.List)(recoveredValue2)).add((java.lang.Object)(recoveredValue9));
      int[] recoveredValue11 = new int[4];
      recoveredValue11[0] = 0;
      recoveredValue11[1] = 2;
      recoveredValue11[2] = 3;
      recoveredValue11[3] = 1;
      boolean recoveredValue12 = ((java.util.List)(recoveredValue2)).add((java.lang.Object)(recoveredValue11));
      int[] recoveredValue13 = new int[4];
      recoveredValue13[0] = 0;
      recoveredValue13[1] = 3;
      recoveredValue13[2] = 2;
      recoveredValue13[3] = 1;
      boolean recoveredValue14 = ((java.util.List)(recoveredValue2)).add((java.lang.Object)(recoveredValue13));
      return (java.util.List<int[]>)((java.util.List)(recoveredValue2));
   }

   private float spr_u2534__u2541_(com.spire.presentation.packages.sprsuja arg0, com.spire.presentation.packages.sprsuja arg1) {
      float recoveredValue0 = ((com.spire.presentation.packages.sprsuja)(arg0)).spr_u2546__uFEFF__u2014_();
      float recoveredValue1 = ((com.spire.presentation.packages.sprsuja)(arg1)).spr_u2546__uFEFF__u2014_();
      float recoveredValue2 = (recoveredValue0 - recoveredValue1);
      float recoveredValue3 = ((com.spire.presentation.packages.sprsuja)(arg0)).spr_u2546__uFEFF__u2014_();
      float recoveredValue4 = ((com.spire.presentation.packages.sprsuja)(arg1)).spr_u2546__uFEFF__u2014_();
      float recoveredValue5 = (recoveredValue3 - recoveredValue4);
      float recoveredValue6 = (recoveredValue2 * recoveredValue5);
      float recoveredValue7 = ((com.spire.presentation.packages.sprsuja)(arg0)).spr_u3181_();
      float recoveredValue8 = ((com.spire.presentation.packages.sprsuja)(arg1)).spr_u3181_();
      float recoveredValue9 = (recoveredValue7 - recoveredValue8);
      float recoveredValue10 = ((com.spire.presentation.packages.sprsuja)(arg0)).spr_u3181_();
      float recoveredValue11 = ((com.spire.presentation.packages.sprsuja)(arg1)).spr_u3181_();
      float recoveredValue12 = (recoveredValue10 - recoveredValue11);
      float recoveredValue13 = (recoveredValue9 * recoveredValue12);
      float recoveredValue14 = (recoveredValue6 + recoveredValue13);
      return (float)(recoveredValue14);
   }

   private boolean spr_u2509__u2540_(com.spire.presentation.packages.sprvrx<com.spire.presentation.packages.sprsqr> arg0) {
      int recoveredValue0 = 0;
      int recoveredValue1 = (int)(recoveredValue0);
      int recoveredValue2 = (int)(0);
      looprecoveredValue3: while (true) {
         int recoveredValue4 = ((com.spire.presentation.packages.sprvrx)(arg0)).size();
         if (recoveredValue2 >= recoveredValue4) {
            return ((0 & 1) != 0);
         } else {
            int recoveredValue5 = (recoveredValue1 + 1);
            int recoveredValue6 = recoveredValue5;
            int recoveredValue7 = (int)(recoveredValue6);
            int recoveredValue8 = (int)(recoveredValue5);
            looprecoveredValue9: while (true) {
               int recoveredValue10 = ((com.spire.presentation.packages.sprvrx)(arg0)).size();
               if (recoveredValue8 >= recoveredValue10) {
                  int recoveredValue11 = recoveredValue1 + (1);
                  int recoveredValue12 = (int)(recoveredValue11);
                  int recoveredValue13 = (int)(recoveredValue11);
                  recoveredValue1 = recoveredValue12;
                  recoveredValue2 = recoveredValue13;
                  continue looprecoveredValue3;
               } else {
                  java.lang.Object recoveredValue14 = ((com.spire.presentation.packages.sprvrx)(arg0)).get((int)(recoveredValue1));
                  com.spire.presentation.packages.sprsqr recoveredValue15 = (com.spire.presentation.packages.sprsqr)(recoveredValue14);
                  com.spire.presentation.packages.sprsuja recoveredValue16 = ((com.spire.presentation.packages.sprsqr)(recoveredValue15)).spr_u25A8__u21A0_();
                  java.lang.Object recoveredValue17 = ((com.spire.presentation.packages.sprvrx)(arg0)).get((int)(recoveredValue7));
                  com.spire.presentation.packages.sprsqr recoveredValue18 = (com.spire.presentation.packages.sprsqr)(recoveredValue17);
                  com.spire.presentation.packages.sprsuja recoveredValue19 = ((com.spire.presentation.packages.sprsqr)(recoveredValue18)).spr_u25A8__u21A0_();
                  boolean recoveredValue20 = this.spr_u244A__u2540_((com.spire.presentation.packages.sprsuja)(recoveredValue16), (com.spire.presentation.packages.sprsuja)(recoveredValue19));
                  if ((recoveredValue20 ? 1 : 0) == 0) {
                     int recoveredValue21 = recoveredValue7 + (1);
                     int recoveredValue22 = (int)(recoveredValue21);
                     int recoveredValue23 = (int)(recoveredValue21);
                     recoveredValue7 = recoveredValue22;
                     recoveredValue8 = recoveredValue23;
                     continue looprecoveredValue9;
                  } else {
                     return ((1 & 1) != 0);
                  }
               }
            }
         }
      }
   }

   private boolean spr_u25A8__u2540_(com.spire.presentation.packages.sprvrx<com.spire.presentation.packages.sprsqr> arg0) {
      if (arg0 == null) {
         return ((0 & 1) != 0);
      } else {
         int recoveredValue0 = ((com.spire.presentation.packages.sprvrx)(arg0)).size();
         if (recoveredValue0 == 4) {
            boolean recoveredValue1 = this.spr_u2509__u2540_((com.spire.presentation.packages.sprvrx<com.spire.presentation.packages.sprsqr>)(arg0));
            if ((recoveredValue1 ? 1 : 0) == 0) {
               java.util.List recoveredValue2 = this.spr_u2339__u2541_();
               java.util.Iterator recoveredValue3 = ((java.util.List)(recoveredValue2)).iterator();
               java.util.Iterator recoveredValue4 = recoveredValue3;
               looprecoveredValue5: while (true) {
                  java.util.Iterator recoveredValue6 = (java.util.Iterator)(recoveredValue4);
                  looprecoveredValue7: while (true) {
                     boolean recoveredValue8 = ((java.util.Iterator)(recoveredValue6)).hasNext();
                     if ((recoveredValue8 ? 1 : 0) == 0) {
                        return ((0 & 1) != 0);
                     } else {
                        java.lang.Object recoveredValue9 = ((java.util.Iterator)(recoveredValue4)).next();
                        int[] recoveredValue10 = (int[])(recoveredValue9);
                        int[] recoveredValue11 = recoveredValue10;
                        int recoveredValue12 = recoveredValue11[0];
                        java.lang.Object recoveredValue13 = ((com.spire.presentation.packages.sprvrx)(arg0)).get((int)(recoveredValue12));
                        com.spire.presentation.packages.sprsqr recoveredValue14 = (com.spire.presentation.packages.sprsqr)(recoveredValue13);
                        com.spire.presentation.packages.sprsuja recoveredValue15 = ((com.spire.presentation.packages.sprsqr)(recoveredValue14)).spr_u25A8__u21A0_();
                        com.spire.presentation.packages.sprsuja recoveredValue16 = recoveredValue15;
                        int recoveredValue17 = recoveredValue11[1];
                        java.lang.Object recoveredValue18 = ((com.spire.presentation.packages.sprvrx)(arg0)).get((int)(recoveredValue17));
                        com.spire.presentation.packages.sprsqr recoveredValue19 = (com.spire.presentation.packages.sprsqr)(recoveredValue18);
                        com.spire.presentation.packages.sprsuja recoveredValue20 = ((com.spire.presentation.packages.sprsqr)(recoveredValue19)).spr_u25A8__u21A0_();
                        com.spire.presentation.packages.sprsuja recoveredValue21 = recoveredValue20;
                        int recoveredValue22 = recoveredValue11[2];
                        java.lang.Object recoveredValue23 = ((com.spire.presentation.packages.sprvrx)(arg0)).get((int)(recoveredValue22));
                        com.spire.presentation.packages.sprsqr recoveredValue24 = (com.spire.presentation.packages.sprsqr)(recoveredValue23);
                        com.spire.presentation.packages.sprsuja recoveredValue25 = ((com.spire.presentation.packages.sprsqr)(recoveredValue24)).spr_u25A8__u21A0_();
                        com.spire.presentation.packages.sprsuja recoveredValue26 = recoveredValue25;
                        int recoveredValue27 = recoveredValue11[3];
                        java.lang.Object recoveredValue28 = ((com.spire.presentation.packages.sprvrx)(arg0)).get((int)(recoveredValue27));
                        com.spire.presentation.packages.sprsqr recoveredValue29 = (com.spire.presentation.packages.sprsqr)(recoveredValue28);
                        com.spire.presentation.packages.sprsuja recoveredValue30 = ((com.spire.presentation.packages.sprsqr)(recoveredValue29)).spr_u25A8__u21A0_();
                        com.spire.presentation.packages.sprsuja recoveredValue31 = recoveredValue30;
                        boolean recoveredValue32 = this.spr_u2536__u2541_((com.spire.presentation.packages.sprsuja)(recoveredValue16), (com.spire.presentation.packages.sprsuja)(recoveredValue21), (com.spire.presentation.packages.sprsuja)(recoveredValue26), (com.spire.presentation.packages.sprsuja)(recoveredValue31));
                        if ((recoveredValue32 ? 1 : 0) != 0) {
                           boolean recoveredValue33 = this.spr_u2556__u2541_((com.spire.presentation.packages.sprsuja)(recoveredValue16), (com.spire.presentation.packages.sprsuja)(recoveredValue21), (com.spire.presentation.packages.sprsuja)(recoveredValue26));
                           if ((recoveredValue33 ? 1 : 0) == 0) {
                              continue looprecoveredValue5;
                           } else {
                              return ((1 & 1) != 0);
                           }
                        } else {
                           java.util.Iterator recoveredValue34 = (java.util.Iterator)(recoveredValue4);
                           recoveredValue6 = recoveredValue34;
                           continue looprecoveredValue7;
                        }
                     }
                  }
               }
            } else {
               return ((0 & 1) != 0);
            }
         } else {
            return ((0 & 1) != 0);
         }
      }
   }

   private boolean spr_u2536__u2541_(com.spire.presentation.packages.sprsuja arg0, com.spire.presentation.packages.sprsuja arg1, com.spire.presentation.packages.sprsuja arg2, com.spire.presentation.packages.sprsuja arg3) {
      boolean recoveredValue0 = this.spr_u203B__u2541_((com.spire.presentation.packages.sprsuja)(arg0), (com.spire.presentation.packages.sprsuja)(arg1), (com.spire.presentation.packages.sprsuja)(arg2), (com.spire.presentation.packages.sprsuja)(arg3));
      boolean recoveredValue1 = recoveredValue0;
      boolean recoveredValue2 = this.spr_u203B__u2541_((com.spire.presentation.packages.sprsuja)(arg1), (com.spire.presentation.packages.sprsuja)(arg2), (com.spire.presentation.packages.sprsuja)(arg3), (com.spire.presentation.packages.sprsuja)(arg0));
      boolean recoveredValue3 = recoveredValue2;
      if ((recoveredValue1 ? 1 : 0) == 0) {
         return ((0 & 1) != 0);
      } else {
         if ((recoveredValue3 ? 1 : 0) == 0) {
            return ((0 & 1) != 0);
         } else {
            return ((1 & 1) != 0);
         }
      }
   }

   private boolean spr_u2556__u2541_(com.spire.presentation.packages.sprsuja arg0, com.spire.presentation.packages.sprsuja arg1, com.spire.presentation.packages.sprsuja arg2) {
      float recoveredValue0 = this.spr_u2534__u2541_((com.spire.presentation.packages.sprsuja)(arg0), (com.spire.presentation.packages.sprsuja)(arg1));
      float recoveredValue1 = recoveredValue0;
      float recoveredValue2 = this.spr_u2534__u2541_((com.spire.presentation.packages.sprsuja)(arg1), (com.spire.presentation.packages.sprsuja)(arg2));
      float recoveredValue3 = recoveredValue2;
      boolean recoveredValue4 = this.spr_u250D__u2541_((float)(recoveredValue1), (float)(recoveredValue3));
      return recoveredValue4;
   }

   private boolean spr_u244A__u2540_(com.spire.presentation.packages.sprsuja arg0, com.spire.presentation.packages.sprsuja arg1) {
      float recoveredValue0 = ((com.spire.presentation.packages.sprsuja)(arg0)).spr_u2546__uFEFF__u2014_();
      float recoveredValue1 = ((com.spire.presentation.packages.sprsuja)(arg1)).spr_u2546__uFEFF__u2014_();
      float recoveredValue2 = (recoveredValue0 - recoveredValue1);
      float recoveredValue3 = java.lang.Math.abs((float)(recoveredValue2));
      float recoveredValue4 = ((com.spire.presentation.packages.sprxnr)(this)).spr_u201D_;
      int recoveredValue5 = (recoveredValue3 < recoveredValue4 ? -1 : recoveredValue3 == recoveredValue4 ? 0 : 1);
      if (recoveredValue5 >= 0) {
         return ((0 & 1) != 0);
      } else {
         float recoveredValue6 = ((com.spire.presentation.packages.sprsuja)(arg0)).spr_u3181_();
         float recoveredValue7 = ((com.spire.presentation.packages.sprsuja)(arg1)).spr_u3181_();
         float recoveredValue8 = (recoveredValue6 - recoveredValue7);
         float recoveredValue9 = java.lang.Math.abs((float)(recoveredValue8));
         float recoveredValue10 = ((com.spire.presentation.packages.sprxnr)(this)).spr_u201D_;
         int recoveredValue11 = (recoveredValue9 < recoveredValue10 ? -1 : recoveredValue9 == recoveredValue10 ? 0 : 1);
         if (recoveredValue11 >= 0) {
            return ((0 & 1) != 0);
         } else {
            return ((1 & 1) != 0);
         }
      }
   }

   private boolean spr_u203B__u2541_(com.spire.presentation.packages.sprsuja arg0, com.spire.presentation.packages.sprsuja arg1, com.spire.presentation.packages.sprsuja arg2, com.spire.presentation.packages.sprsuja arg3) {
      float recoveredValue0 = ((com.spire.presentation.packages.sprsuja)(arg1)).spr_u2546__uFEFF__u2014_();
      float recoveredValue1 = ((com.spire.presentation.packages.sprsuja)(arg0)).spr_u2546__uFEFF__u2014_();
      float recoveredValue2 = (recoveredValue0 - recoveredValue1);
      float recoveredValue3 = recoveredValue2;
      float recoveredValue4 = ((com.spire.presentation.packages.sprsuja)(arg1)).spr_u3181_();
      float recoveredValue5 = ((com.spire.presentation.packages.sprsuja)(arg0)).spr_u3181_();
      float recoveredValue6 = (recoveredValue4 - recoveredValue5);
      float recoveredValue7 = recoveredValue6;
      float recoveredValue8 = ((com.spire.presentation.packages.sprsuja)(arg3)).spr_u2546__uFEFF__u2014_();
      float recoveredValue9 = ((com.spire.presentation.packages.sprsuja)(arg2)).spr_u2546__uFEFF__u2014_();
      float recoveredValue10 = (recoveredValue8 - recoveredValue9);
      float recoveredValue11 = recoveredValue10;
      float recoveredValue12 = ((com.spire.presentation.packages.sprsuja)(arg3)).spr_u3181_();
      float recoveredValue13 = ((com.spire.presentation.packages.sprsuja)(arg2)).spr_u3181_();
      float recoveredValue14 = (recoveredValue12 - recoveredValue13);
      float recoveredValue15 = recoveredValue14;
      boolean recoveredValue16 = this.spr_u250D__u2541_((float)(recoveredValue3), (float)(recoveredValue11));
      if ((recoveredValue16 ? 1 : 0) == 0) {
         float recoveredValue17 = -(recoveredValue11);
         boolean recoveredValue18 = this.spr_u250D__u2541_((float)(recoveredValue3), (float)(recoveredValue17));
         if ((recoveredValue18 ? 1 : 0) == 0) {
            return ((0 & 1) != 0);
         } else {
            float recoveredValue19 = -(recoveredValue15);
            boolean recoveredValue20 = this.spr_u250D__u2541_((float)(recoveredValue7), (float)(recoveredValue19));
            if ((recoveredValue20 ? 1 : 0) == 0) {
               return ((0 & 1) != 0);
            } else {
               return ((1 & 1) != 0);
            }
         }
      } else {
         boolean recoveredValue21 = this.spr_u250D__u2541_((float)(recoveredValue7), (float)(recoveredValue15));
         if ((recoveredValue21 ? 1 : 0) != 0) {
            return ((1 & 1) != 0);
         } else {
            float recoveredValue22 = -(recoveredValue11);
            boolean recoveredValue23 = this.spr_u250D__u2541_((float)(recoveredValue3), (float)(recoveredValue22));
            if ((recoveredValue23 ? 1 : 0) == 0) {
               return ((0 & 1) != 0);
            } else {
               float recoveredValue24 = -(recoveredValue15);
               boolean recoveredValue25 = this.spr_u250D__u2541_((float)(recoveredValue7), (float)(recoveredValue24));
               if ((recoveredValue25 ? 1 : 0) == 0) {
                  return ((0 & 1) != 0);
               } else {
                  return ((1 & 1) != 0);
               }
            }
         }
      }
   }

   private boolean spr_u250D__u2541_(float arg0, float arg1) {
      float recoveredValue0 = (arg0 - arg1);
      float recoveredValue1 = java.lang.Math.abs((float)(recoveredValue0));
      float recoveredValue2 = ((com.spire.presentation.packages.sprxnr)(this)).spr_u201D_;
      int recoveredValue3 = (recoveredValue1 < recoveredValue2 ? -1 : recoveredValue1 == recoveredValue2 ? 0 : 1);
      if (recoveredValue3 >= 0) {
         return ((0 & 1) != 0);
      } else {
         return ((1 & 1) != 0);
      }
   }

   private static com.spire.presentation.packages.sprvrx<com.spire.presentation.packages.sprsuja> spr_u2159__u2540_(com.spire.presentation.packages.sprsuja arg0, com.spire.presentation.packages.sprsuja arg1, float arg2, float arg3, double arg4, boolean arg5, boolean arg6) {
      com.spire.presentation.packages.sprvrx recoveredValue1 = new com.spire.presentation.packages.sprvrx();
      com.spire.presentation.packages.sprvrx recoveredValue2 = recoveredValue1;
      boolean recoveredValue3 = ((com.spire.presentation.packages.sprvrx)(recoveredValue1)).add((java.lang.Object)(arg0));
      int recoveredValue4 = 0;
      float recoveredValue5 = ((com.spire.presentation.packages.sprsuja)(arg1)).spr_u2546__uFEFF__u2014_();
      float recoveredValue6 = ((com.spire.presentation.packages.sprsuja)(arg0)).spr_u2546__uFEFF__u2014_();
      float recoveredValue7 = (recoveredValue5 - recoveredValue6);
      float recoveredValue8 = (recoveredValue7 / 2.0F);
      double recoveredValue9 = (double)(recoveredValue8);
      double recoveredValue10 = recoveredValue9;
      float recoveredValue11 = ((com.spire.presentation.packages.sprsuja)(arg1)).spr_u3181_();
      float recoveredValue12 = ((com.spire.presentation.packages.sprsuja)(arg0)).spr_u3181_();
      float recoveredValue13 = (recoveredValue11 - recoveredValue12);
      float recoveredValue14 = (recoveredValue13 / 2.0F);
      double recoveredValue15 = (double)(recoveredValue14);
      double recoveredValue16 = recoveredValue15;
      com.spire.presentation.packages.sprsuja recoveredValue24 = new com.spire.presentation.packages.sprsuja((float)((((((com.spire.presentation.packages.sprsuja)(arg1)).spr_u2546__uFEFF__u2014_()) - (((com.spire.presentation.packages.sprsuja)(arg0)).spr_u2546__uFEFF__u2014_())))), (float)((((((com.spire.presentation.packages.sprsuja)(arg1)).spr_u3181_()) - (((com.spire.presentation.packages.sprsuja)(arg0)).spr_u3181_())))));
      com.spire.presentation.packages.sprsuja recoveredValue25 = recoveredValue24;
      float recoveredValue26 = ((com.spire.presentation.packages.sprsuja)(recoveredValue24)).spr_u2546__uFEFF__u2014_();
      float recoveredValue27 = ((com.spire.presentation.packages.sprsuja)(recoveredValue25)).spr_u2546__uFEFF__u2014_();
      float recoveredValue28 = (recoveredValue26 * recoveredValue27);
      float recoveredValue29 = ((com.spire.presentation.packages.sprsuja)(recoveredValue25)).spr_u3181_();
      float recoveredValue30 = ((com.spire.presentation.packages.sprsuja)(recoveredValue25)).spr_u3181_();
      float recoveredValue31 = (recoveredValue29 * recoveredValue30);
      float recoveredValue32 = (recoveredValue28 + recoveredValue31);
      double recoveredValue33 = (double)(recoveredValue32);
      double recoveredValue34 = java.lang.Math.sqrt((double)(recoveredValue33));
      double recoveredValue35 = (recoveredValue34 / 2.0D);
      double recoveredValue36 = recoveredValue35;
      double recoveredValue37 = -(arg4);
      double recoveredValue38 = (recoveredValue37 * 0.017453292519943295D);
      double recoveredValue39 = recoveredValue38;
      double recoveredValue40 = java.lang.Math.cos((double)(recoveredValue38));
      double recoveredValue41 = recoveredValue40;
      double recoveredValue42 = java.lang.Math.sin((double)(recoveredValue39));
      double recoveredValue43 = recoveredValue42;
      double recoveredValue44 = (recoveredValue10 * recoveredValue41);
      double recoveredValue45 = (recoveredValue16 * recoveredValue43);
      double recoveredValue46 = (recoveredValue44 - recoveredValue45);
      double recoveredValue47 = recoveredValue46;
      double recoveredValue48 = (recoveredValue10 * recoveredValue43);
      double recoveredValue49 = (recoveredValue16 * recoveredValue41);
      double recoveredValue50 = (recoveredValue48 + recoveredValue49);
      double recoveredValue51 = recoveredValue50;
      double recoveredValue52 = recoveredValue47;
      double recoveredValue53 = (double)(arg2);
      double recoveredValue54 = (recoveredValue47 / recoveredValue53);
      double recoveredValue55 = recoveredValue54;
      double recoveredValue56 = (double)(arg3);
      double recoveredValue57 = (recoveredValue51 / recoveredValue56);
      double recoveredValue58 = recoveredValue57;
      double recoveredValue59 = (recoveredValue55 * recoveredValue55);
      double recoveredValue60 = (recoveredValue58 * recoveredValue58);
      double recoveredValue61 = (recoveredValue59 + recoveredValue60);
      double recoveredValue62 = recoveredValue61;
      int recoveredValue63 = (recoveredValue62 > 1.0D ? 1 : recoveredValue62 == 1.0D ? 0 : -1);
      float recoveredValue97;
      float recoveredValue98;
      double recoveredValue99;
      double recoveredValue100;
      int recoveredValue101;
      double recoveredValue102;
      double recoveredValue103;
      double recoveredValue104;
      joinrecoveredValue64: {
if (recoveredValue63 <= 0) {
         double recoveredValue65 = (1.0D - recoveredValue62);
         double recoveredValue66 = (recoveredValue65 / recoveredValue62);
         double recoveredValue67 = java.lang.Math.sqrt((double)(recoveredValue66));
         double recoveredValue68 = recoveredValue67;
         if ((arg5 ? 1 : 0) != (arg6 ? 1 : 0)) {
            double recoveredValue69 = (recoveredValue68 * recoveredValue58);
            double recoveredValue70 = recoveredValue69;
            double recoveredValue71 = -(recoveredValue68);
            double recoveredValue72 = (recoveredValue71 * recoveredValue55);
            double recoveredValue73 = recoveredValue72;
            recoveredValue97 = (float)(arg2);
recoveredValue98 = (float)(arg3);
recoveredValue99 = (double)(recoveredValue70);
recoveredValue100 = (double)(recoveredValue73);
recoveredValue101 = (int)(recoveredValue4);
recoveredValue102 = (double)(recoveredValue55);
recoveredValue103 = (double)(recoveredValue58);
recoveredValue104 = (double)(recoveredValue68);
            break joinrecoveredValue64;
         } else {
            double recoveredValue75 = -(recoveredValue68);
            double recoveredValue76 = (recoveredValue75 * recoveredValue58);
            double recoveredValue77 = recoveredValue76;
            double recoveredValue78 = (recoveredValue68 * recoveredValue55);
            double recoveredValue79 = recoveredValue78;
            recoveredValue97 = (float)(arg2);
recoveredValue98 = (float)(arg3);
recoveredValue99 = (double)(recoveredValue77);
recoveredValue100 = (double)(recoveredValue79);
recoveredValue101 = (int)(recoveredValue4);
recoveredValue102 = (double)(recoveredValue55);
recoveredValue103 = (double)(recoveredValue58);
recoveredValue104 = (double)(recoveredValue68);
            break joinrecoveredValue64;
         }
      } else {
         double recoveredValue81 = java.lang.Math.sqrt((double)(recoveredValue62));
         double recoveredValue82 = recoveredValue81;
         float recoveredValue83 = (float)(recoveredValue82);
         float recoveredValue84 = (arg2 * recoveredValue83);
         float recoveredValue85 = recoveredValue84;
         float recoveredValue86 = (float)(recoveredValue82);
         float recoveredValue87 = (arg3 * recoveredValue86);
         float recoveredValue88 = recoveredValue87;
         double recoveredValue89 = 0.0D;
         double recoveredValue90 = 0.0D;
         int recoveredValue91 = 1;
         double recoveredValue92 = (recoveredValue55 / recoveredValue82);
         double recoveredValue93 = recoveredValue92;
         double recoveredValue94 = (recoveredValue58 / recoveredValue82);
         double recoveredValue95 = recoveredValue94;
         recoveredValue97 = (float)(recoveredValue85);
recoveredValue98 = (float)(recoveredValue88);
recoveredValue99 = (double)(recoveredValue90);
recoveredValue100 = (double)(recoveredValue89);
recoveredValue101 = (int)(recoveredValue91);
recoveredValue102 = (double)(recoveredValue93);
recoveredValue103 = (double)(recoveredValue95);
recoveredValue104 = (double)(recoveredValue82);
         break joinrecoveredValue64;
      }
      }
      com.spire.presentation.packages.sprsuja recoveredValue112 = new com.spire.presentation.packages.sprsuja((float)(((float)((((-(recoveredValue102)) - recoveredValue99))))), (float)(((float)((((-(recoveredValue103)) - recoveredValue100))))));
      com.spire.presentation.packages.sprsuja recoveredValue113 = recoveredValue112;
      com.spire.presentation.packages.sprsuja recoveredValue119 = new com.spire.presentation.packages.sprsuja((float)(((float)(((recoveredValue102 - recoveredValue99))))), (float)(((float)(((recoveredValue103 - recoveredValue100))))));
      com.spire.presentation.packages.sprsuja recoveredValue120 = recoveredValue119;
      double recoveredValue131;
      joinrecoveredValue121: {
if (recoveredValue101 != 0) {
         recoveredValue131 = (double)(0.0D);
         break joinrecoveredValue121;
      } else {
         double recoveredValue123 = (double)(recoveredValue97);
         double recoveredValue124 = (recoveredValue41 * recoveredValue123);
         double recoveredValue125 = (recoveredValue124 * recoveredValue99);
         double recoveredValue126 = (double)(recoveredValue97);
         double recoveredValue127 = (recoveredValue43 * recoveredValue126);
         double recoveredValue128 = (recoveredValue127 * recoveredValue100);
         double recoveredValue129 = (recoveredValue125 + recoveredValue128);
         recoveredValue131 = (double)(recoveredValue129);
         break joinrecoveredValue121;
      }
      }
      double recoveredValue132 = recoveredValue131;
      double recoveredValue144;
      joinrecoveredValue133: {
if (recoveredValue101 != 0) {
         recoveredValue144 = (double)(0.0D);
         break joinrecoveredValue133;
      } else {
         double recoveredValue135 = -(recoveredValue43);
         double recoveredValue136 = (double)(recoveredValue98);
         double recoveredValue137 = (recoveredValue135 * recoveredValue136);
         double recoveredValue138 = (recoveredValue137 * recoveredValue99);
         double recoveredValue139 = (double)(recoveredValue98);
         double recoveredValue140 = (recoveredValue41 * recoveredValue139);
         double recoveredValue141 = (recoveredValue140 * recoveredValue100);
         double recoveredValue142 = (recoveredValue138 + recoveredValue141);
         recoveredValue144 = (double)(recoveredValue142);
         break joinrecoveredValue133;
      }
      }
      double recoveredValue145 = recoveredValue144;
      com.spire.presentation.packages.sprqgp recoveredValue168 = new com.spire.presentation.packages.sprqgp((float)(((((float)(recoveredValue41)) * recoveredValue97))), (float)(((((float)((-(recoveredValue43)))) * recoveredValue97))), (float)(((((float)(recoveredValue43)) * recoveredValue98))), (float)(((((float)(recoveredValue41)) * recoveredValue98))), (float)(((((float)(recoveredValue132)) + (((((((com.spire.presentation.packages.sprsuja)(arg1)).spr_u2546__uFEFF__u2014_()) + (((com.spire.presentation.packages.sprsuja)(arg0)).spr_u2546__uFEFF__u2014_()))) / 2.0F))))), (float)(((((float)(recoveredValue145)) + (((((((com.spire.presentation.packages.sprsuja)(arg1)).spr_u3181_()) + (((com.spire.presentation.packages.sprsuja)(arg0)).spr_u3181_()))) / 2.0F))))));
      com.spire.presentation.packages.sprqgp recoveredValue169 = recoveredValue168;
      double recoveredValue170 = 0.0D;
      double recoveredValue171 = 0.0D;
      int recoveredValue172 = 0;
      double[] recoveredValue173 = new double[1];
      recoveredValue173[0] = recoveredValue170;
      double[] recoveredValue174 = recoveredValue173;
      double[] recoveredValue175 = new double[1];
      recoveredValue175[0] = recoveredValue171;
      double[] recoveredValue176 = recoveredValue175;
      int[] recoveredValue177 = new int[1];
      recoveredValue177[0] = recoveredValue172;
      int[] recoveredValue178 = recoveredValue177;
      com.spire.presentation.packages.sprxnr.spr_u232D__u2541_((com.spire.presentation.packages.sprsuja)(arg0), (com.spire.presentation.packages.sprsuja)(arg1), (boolean)(arg5), (boolean)(arg6), (double[])(recoveredValue174), (double[])(recoveredValue176), (int[])(recoveredValue178));
      double recoveredValue179 = recoveredValue174[0];
      double recoveredValue180 = recoveredValue179;
      double recoveredValue181 = recoveredValue176[0];
      double recoveredValue182 = recoveredValue181;
      int recoveredValue183 = recoveredValue177[0];
      int recoveredValue184 = recoveredValue183;
      double recoveredValue185 = com.spire.presentation.packages.sprxnr.spr_u2444__u2541_((double)(recoveredValue180), (double)(1.0D));
      double recoveredValue186 = recoveredValue185;
      double recoveredValue192;
      joinrecoveredValue187: {
if ((arg6 ? 1 : 0) == 0) {
         recoveredValue192 = (double)(recoveredValue186);
         break joinrecoveredValue187;
      } else {
         double recoveredValue189 = -(recoveredValue186);
         double recoveredValue190 = recoveredValue189;
         recoveredValue192 = (double)(recoveredValue190);
         break joinrecoveredValue187;
      }
      }
      com.spire.presentation.packages.sprsuja recoveredValue201 = new com.spire.presentation.packages.sprsuja((float)(((((float)((-(recoveredValue192)))) * (((com.spire.presentation.packages.sprsuja)(recoveredValue113)).spr_u3181_())))), (float)(((((float)(recoveredValue192)) * (((com.spire.presentation.packages.sprsuja)(recoveredValue113)).spr_u2546__uFEFF__u2014_())))));
      com.spire.presentation.packages.sprsuja recoveredValue202 = recoveredValue201;
      com.spire.presentation.packages.sprsuja recoveredValue203 = com.spire.presentation.packages.sprsuja.spr_u2518__u25A0_();
      com.spire.presentation.packages.sprsuja recoveredValue204 = recoveredValue203;
      com.spire.presentation.packages.sprsuja recoveredValue205 = com.spire.presentation.packages.sprsuja.spr_u2518__u25A0_();
      com.spire.presentation.packages.sprsuja recoveredValue206 = recoveredValue205;
      boolean recoveredValue207 = java.lang.Double.isNaN((double)(recoveredValue99));
      if ((recoveredValue207 ? 1 : 0) == 0) {
         int recoveredValue208 = 1;
         com.spire.presentation.packages.sprsuja recoveredValue209 = (com.spire.presentation.packages.sprsuja)(recoveredValue113);
         com.spire.presentation.packages.sprsuja recoveredValue210 = (com.spire.presentation.packages.sprsuja)(recoveredValue202);
         com.spire.presentation.packages.sprsuja recoveredValue211 = (com.spire.presentation.packages.sprsuja)(recoveredValue204);
         com.spire.presentation.packages.sprsuja recoveredValue212 = (com.spire.presentation.packages.sprsuja)(recoveredValue206);
         int recoveredValue213 = (int)(recoveredValue208);
         int recoveredValue214 = (int)(1);
         looprecoveredValue215: while (true) {
            if (recoveredValue214 >= recoveredValue184) {
               com.spire.presentation.packages.sprsuja recoveredValue224 = new com.spire.presentation.packages.sprsuja((float)(((((float)((-(recoveredValue192)))) * (((com.spire.presentation.packages.sprsuja)(recoveredValue120)).spr_u3181_())))), (float)(((((float)(recoveredValue192)) * (((com.spire.presentation.packages.sprsuja)(recoveredValue120)).spr_u2546__uFEFF__u2014_())))));
               com.spire.presentation.packages.sprsuja recoveredValue225 = recoveredValue224;
               com.spire.presentation.packages.sprsuja recoveredValue233 = new com.spire.presentation.packages.sprsuja((float)((((((com.spire.presentation.packages.sprsuja)(recoveredValue209)).spr_u2546__uFEFF__u2014_()) + (((com.spire.presentation.packages.sprsuja)(recoveredValue210)).spr_u2546__uFEFF__u2014_())))), (float)((((((com.spire.presentation.packages.sprsuja)(recoveredValue209)).spr_u3181_()) + (((com.spire.presentation.packages.sprsuja)(recoveredValue210)).spr_u3181_())))));
               com.spire.presentation.packages.sprsuja recoveredValue234 = recoveredValue233;
               com.spire.presentation.packages.sprsuja recoveredValue242 = new com.spire.presentation.packages.sprsuja((float)((((((com.spire.presentation.packages.sprsuja)(recoveredValue120)).spr_u2546__uFEFF__u2014_()) - (((com.spire.presentation.packages.sprsuja)(recoveredValue225)).spr_u2546__uFEFF__u2014_())))), (float)((((((com.spire.presentation.packages.sprsuja)(recoveredValue120)).spr_u3181_()) - (((com.spire.presentation.packages.sprsuja)(recoveredValue225)).spr_u3181_())))));
               com.spire.presentation.packages.sprsuja recoveredValue243 = recoveredValue242;
               com.spire.presentation.packages.sprsuja[] recoveredValue244 = new com.spire.presentation.packages.sprsuja[2];
               ((java.lang.Object[])(recoveredValue244))[0] = recoveredValue234;
               ((java.lang.Object[])(recoveredValue244))[1] = recoveredValue243;
               com.spire.presentation.packages.sprsuja[] recoveredValue245 = recoveredValue244;
               ((com.spire.presentation.packages.sprqgp)(recoveredValue169)).spr_u2525__u2515_((com.spire.presentation.packages.sprsuja[])(recoveredValue245));
               ((com.spire.presentation.packages.sprvrx)(recoveredValue2)).spr_u2512__u2510_((java.lang.Object[])(recoveredValue245));
               com.spire.presentation.packages.sprsuja recoveredValue249 = new com.spire.presentation.packages.sprsuja((float)((((com.spire.presentation.packages.sprsuja)(arg1)).spr_u2546__uFEFF__u2014_())), (float)((((com.spire.presentation.packages.sprsuja)(arg1)).spr_u3181_())));
               boolean recoveredValue250 = ((com.spire.presentation.packages.sprvrx)(recoveredValue2)).add((java.lang.Object)(recoveredValue249));
               return (com.spire.presentation.packages.sprvrx<com.spire.presentation.packages.sprsuja>)((com.spire.presentation.packages.sprvrx)(recoveredValue2));
            } else {
               com.spire.presentation.packages.sprsuja recoveredValue268 = new com.spire.presentation.packages.sprsuja((float)(((float)(((((((double)((((com.spire.presentation.packages.sprsuja)(recoveredValue209)).spr_u2546__uFEFF__u2014_()))) * recoveredValue180)) - ((((double)((((com.spire.presentation.packages.sprsuja)(recoveredValue209)).spr_u3181_()))) * recoveredValue182))))))), (float)(((float)(((((((double)((((com.spire.presentation.packages.sprsuja)(recoveredValue209)).spr_u2546__uFEFF__u2014_()))) * recoveredValue182)) + ((((double)((((com.spire.presentation.packages.sprsuja)(recoveredValue209)).spr_u3181_()))) * recoveredValue180))))))));
               com.spire.presentation.packages.sprsuja recoveredValue269 = recoveredValue268;
               com.spire.presentation.packages.sprsuja recoveredValue278 = new com.spire.presentation.packages.sprsuja((float)(((((float)((-(recoveredValue192)))) * (((com.spire.presentation.packages.sprsuja)(recoveredValue269)).spr_u3181_())))), (float)(((((float)(recoveredValue192)) * (((com.spire.presentation.packages.sprsuja)(recoveredValue269)).spr_u2546__uFEFF__u2014_())))));
               com.spire.presentation.packages.sprsuja recoveredValue279 = recoveredValue278;
               com.spire.presentation.packages.sprsuja recoveredValue287 = new com.spire.presentation.packages.sprsuja((float)((((((com.spire.presentation.packages.sprsuja)(recoveredValue209)).spr_u2546__uFEFF__u2014_()) + (((com.spire.presentation.packages.sprsuja)(recoveredValue210)).spr_u2546__uFEFF__u2014_())))), (float)((((((com.spire.presentation.packages.sprsuja)(recoveredValue209)).spr_u3181_()) + (((com.spire.presentation.packages.sprsuja)(recoveredValue210)).spr_u3181_())))));
               com.spire.presentation.packages.sprsuja recoveredValue288 = recoveredValue287;
               com.spire.presentation.packages.sprsuja recoveredValue296 = new com.spire.presentation.packages.sprsuja((float)((((((com.spire.presentation.packages.sprsuja)(recoveredValue269)).spr_u2546__uFEFF__u2014_()) - (((com.spire.presentation.packages.sprsuja)(recoveredValue279)).spr_u2546__uFEFF__u2014_())))), (float)((((((com.spire.presentation.packages.sprsuja)(recoveredValue269)).spr_u3181_()) - (((com.spire.presentation.packages.sprsuja)(recoveredValue279)).spr_u3181_())))));
               com.spire.presentation.packages.sprsuja recoveredValue297 = recoveredValue296;
               com.spire.presentation.packages.sprsuja[] recoveredValue298 = new com.spire.presentation.packages.sprsuja[3];
               ((java.lang.Object[])(recoveredValue298))[0] = recoveredValue288;
               ((java.lang.Object[])(recoveredValue298))[1] = recoveredValue297;
               ((java.lang.Object[])(recoveredValue298))[2] = recoveredValue269;
               com.spire.presentation.packages.sprsuja[] recoveredValue299 = recoveredValue298;
               ((com.spire.presentation.packages.sprqgp)(recoveredValue169)).spr_u2525__u2515_((com.spire.presentation.packages.sprsuja[])(recoveredValue299));
               ((com.spire.presentation.packages.sprvrx)(recoveredValue2)).spr_u2512__u2510_((java.lang.Object[])(recoveredValue299));
               int recoveredValue300 = recoveredValue213 + (1);
               com.spire.presentation.packages.sprsuja recoveredValue301 = recoveredValue269;
               com.spire.presentation.packages.sprsuja recoveredValue302 = recoveredValue279;
               com.spire.presentation.packages.sprsuja recoveredValue303 = (com.spire.presentation.packages.sprsuja)(recoveredValue301);
               com.spire.presentation.packages.sprsuja recoveredValue304 = (com.spire.presentation.packages.sprsuja)(recoveredValue302);
               com.spire.presentation.packages.sprsuja recoveredValue305 = (com.spire.presentation.packages.sprsuja)(recoveredValue288);
               com.spire.presentation.packages.sprsuja recoveredValue306 = (com.spire.presentation.packages.sprsuja)(recoveredValue297);
               int recoveredValue307 = (int)(recoveredValue300);
               int recoveredValue308 = (int)(recoveredValue300);
               recoveredValue209 = recoveredValue303;
               recoveredValue210 = recoveredValue304;
               recoveredValue211 = recoveredValue305;
               recoveredValue212 = recoveredValue306;
               recoveredValue213 = recoveredValue307;
               recoveredValue214 = recoveredValue308;
               continue looprecoveredValue215;
            }
         }
      } else {
         boolean recoveredValue309 = java.lang.Double.isNaN((double)(recoveredValue100));
         if ((recoveredValue309 ? 1 : 0) != 0) {
            com.spire.presentation.packages.sprsuja recoveredValue313 = new com.spire.presentation.packages.sprsuja((float)((((com.spire.presentation.packages.sprsuja)(arg1)).spr_u2546__uFEFF__u2014_())), (float)((((com.spire.presentation.packages.sprsuja)(arg1)).spr_u3181_())));
            boolean recoveredValue314 = ((com.spire.presentation.packages.sprvrx)(recoveredValue2)).add((java.lang.Object)(recoveredValue313));
            return (com.spire.presentation.packages.sprvrx<com.spire.presentation.packages.sprsuja>)((com.spire.presentation.packages.sprvrx)(recoveredValue2));
         } else {
            int recoveredValue315 = 1;
            com.spire.presentation.packages.sprsuja recoveredValue316 = (com.spire.presentation.packages.sprsuja)(recoveredValue113);
            com.spire.presentation.packages.sprsuja recoveredValue317 = (com.spire.presentation.packages.sprsuja)(recoveredValue202);
            com.spire.presentation.packages.sprsuja recoveredValue318 = (com.spire.presentation.packages.sprsuja)(recoveredValue204);
            com.spire.presentation.packages.sprsuja recoveredValue319 = (com.spire.presentation.packages.sprsuja)(recoveredValue206);
            int recoveredValue320 = (int)(recoveredValue315);
            int recoveredValue321 = (int)(1);
            looprecoveredValue322: while (true) {
               if (recoveredValue321 >= recoveredValue184) {
                  com.spire.presentation.packages.sprsuja recoveredValue331 = new com.spire.presentation.packages.sprsuja((float)(((((float)((-(recoveredValue192)))) * (((com.spire.presentation.packages.sprsuja)(recoveredValue120)).spr_u3181_())))), (float)(((((float)(recoveredValue192)) * (((com.spire.presentation.packages.sprsuja)(recoveredValue120)).spr_u2546__uFEFF__u2014_())))));
                  com.spire.presentation.packages.sprsuja recoveredValue332 = recoveredValue331;
                  com.spire.presentation.packages.sprsuja recoveredValue340 = new com.spire.presentation.packages.sprsuja((float)((((((com.spire.presentation.packages.sprsuja)(recoveredValue316)).spr_u2546__uFEFF__u2014_()) + (((com.spire.presentation.packages.sprsuja)(recoveredValue317)).spr_u2546__uFEFF__u2014_())))), (float)((((((com.spire.presentation.packages.sprsuja)(recoveredValue316)).spr_u3181_()) + (((com.spire.presentation.packages.sprsuja)(recoveredValue317)).spr_u3181_())))));
                  com.spire.presentation.packages.sprsuja recoveredValue341 = recoveredValue340;
                  com.spire.presentation.packages.sprsuja recoveredValue349 = new com.spire.presentation.packages.sprsuja((float)((((((com.spire.presentation.packages.sprsuja)(recoveredValue120)).spr_u2546__uFEFF__u2014_()) - (((com.spire.presentation.packages.sprsuja)(recoveredValue332)).spr_u2546__uFEFF__u2014_())))), (float)((((((com.spire.presentation.packages.sprsuja)(recoveredValue120)).spr_u3181_()) - (((com.spire.presentation.packages.sprsuja)(recoveredValue332)).spr_u3181_())))));
                  com.spire.presentation.packages.sprsuja recoveredValue350 = recoveredValue349;
                  com.spire.presentation.packages.sprsuja[] recoveredValue351 = new com.spire.presentation.packages.sprsuja[2];
                  ((java.lang.Object[])(recoveredValue351))[0] = recoveredValue341;
                  ((java.lang.Object[])(recoveredValue351))[1] = recoveredValue350;
                  com.spire.presentation.packages.sprsuja[] recoveredValue352 = recoveredValue351;
                  ((com.spire.presentation.packages.sprqgp)(recoveredValue169)).spr_u2525__u2515_((com.spire.presentation.packages.sprsuja[])(recoveredValue352));
                  ((com.spire.presentation.packages.sprvrx)(recoveredValue2)).spr_u2512__u2510_((java.lang.Object[])(recoveredValue352));
                  com.spire.presentation.packages.sprsuja recoveredValue356 = new com.spire.presentation.packages.sprsuja((float)((((com.spire.presentation.packages.sprsuja)(arg1)).spr_u2546__uFEFF__u2014_())), (float)((((com.spire.presentation.packages.sprsuja)(arg1)).spr_u3181_())));
                  boolean recoveredValue357 = ((com.spire.presentation.packages.sprvrx)(recoveredValue2)).add((java.lang.Object)(recoveredValue356));
                  return (com.spire.presentation.packages.sprvrx<com.spire.presentation.packages.sprsuja>)((com.spire.presentation.packages.sprvrx)(recoveredValue2));
               } else {
                  com.spire.presentation.packages.sprsuja recoveredValue375 = new com.spire.presentation.packages.sprsuja((float)(((float)(((((((double)((((com.spire.presentation.packages.sprsuja)(recoveredValue316)).spr_u2546__uFEFF__u2014_()))) * recoveredValue180)) - ((((double)((((com.spire.presentation.packages.sprsuja)(recoveredValue316)).spr_u3181_()))) * recoveredValue182))))))), (float)(((float)(((((((double)((((com.spire.presentation.packages.sprsuja)(recoveredValue316)).spr_u2546__uFEFF__u2014_()))) * recoveredValue182)) + ((((double)((((com.spire.presentation.packages.sprsuja)(recoveredValue316)).spr_u3181_()))) * recoveredValue180))))))));
                  com.spire.presentation.packages.sprsuja recoveredValue376 = recoveredValue375;
                  com.spire.presentation.packages.sprsuja recoveredValue385 = new com.spire.presentation.packages.sprsuja((float)(((((float)((-(recoveredValue192)))) * (((com.spire.presentation.packages.sprsuja)(recoveredValue376)).spr_u3181_())))), (float)(((((float)(recoveredValue192)) * (((com.spire.presentation.packages.sprsuja)(recoveredValue376)).spr_u2546__uFEFF__u2014_())))));
                  com.spire.presentation.packages.sprsuja recoveredValue386 = recoveredValue385;
                  com.spire.presentation.packages.sprsuja recoveredValue394 = new com.spire.presentation.packages.sprsuja((float)((((((com.spire.presentation.packages.sprsuja)(recoveredValue316)).spr_u2546__uFEFF__u2014_()) + (((com.spire.presentation.packages.sprsuja)(recoveredValue317)).spr_u2546__uFEFF__u2014_())))), (float)((((((com.spire.presentation.packages.sprsuja)(recoveredValue316)).spr_u3181_()) + (((com.spire.presentation.packages.sprsuja)(recoveredValue317)).spr_u3181_())))));
                  com.spire.presentation.packages.sprsuja recoveredValue395 = recoveredValue394;
                  com.spire.presentation.packages.sprsuja recoveredValue403 = new com.spire.presentation.packages.sprsuja((float)((((((com.spire.presentation.packages.sprsuja)(recoveredValue376)).spr_u2546__uFEFF__u2014_()) - (((com.spire.presentation.packages.sprsuja)(recoveredValue386)).spr_u2546__uFEFF__u2014_())))), (float)((((((com.spire.presentation.packages.sprsuja)(recoveredValue376)).spr_u3181_()) - (((com.spire.presentation.packages.sprsuja)(recoveredValue386)).spr_u3181_())))));
                  com.spire.presentation.packages.sprsuja recoveredValue404 = recoveredValue403;
                  com.spire.presentation.packages.sprsuja[] recoveredValue405 = new com.spire.presentation.packages.sprsuja[3];
                  ((java.lang.Object[])(recoveredValue405))[0] = recoveredValue395;
                  ((java.lang.Object[])(recoveredValue405))[1] = recoveredValue404;
                  ((java.lang.Object[])(recoveredValue405))[2] = recoveredValue376;
                  com.spire.presentation.packages.sprsuja[] recoveredValue406 = recoveredValue405;
                  ((com.spire.presentation.packages.sprqgp)(recoveredValue169)).spr_u2525__u2515_((com.spire.presentation.packages.sprsuja[])(recoveredValue406));
                  ((com.spire.presentation.packages.sprvrx)(recoveredValue2)).spr_u2512__u2510_((java.lang.Object[])(recoveredValue406));
                  int recoveredValue407 = recoveredValue320 + (1);
                  com.spire.presentation.packages.sprsuja recoveredValue408 = recoveredValue376;
                  com.spire.presentation.packages.sprsuja recoveredValue409 = recoveredValue386;
                  com.spire.presentation.packages.sprsuja recoveredValue410 = (com.spire.presentation.packages.sprsuja)(recoveredValue408);
                  com.spire.presentation.packages.sprsuja recoveredValue411 = (com.spire.presentation.packages.sprsuja)(recoveredValue409);
                  com.spire.presentation.packages.sprsuja recoveredValue412 = (com.spire.presentation.packages.sprsuja)(recoveredValue395);
                  com.spire.presentation.packages.sprsuja recoveredValue413 = (com.spire.presentation.packages.sprsuja)(recoveredValue404);
                  int recoveredValue414 = (int)(recoveredValue407);
                  int recoveredValue415 = (int)(recoveredValue407);
                  recoveredValue316 = recoveredValue410;
                  recoveredValue317 = recoveredValue411;
                  recoveredValue318 = recoveredValue412;
                  recoveredValue319 = recoveredValue413;
                  recoveredValue320 = recoveredValue414;
                  recoveredValue321 = recoveredValue415;
                  continue looprecoveredValue322;
               }
            }
         }
      }
   }

   private static double spr_u2444__u2541_(double arg0, double arg1) {
      double recoveredValue0 = (arg1 * arg1);
      double recoveredValue1 = recoveredValue0;
      double recoveredValue2 = 0.0D;
      double recoveredValue3 = (recoveredValue1 + arg0);
      double recoveredValue4 = (recoveredValue3 / 2.0D);
      double recoveredValue5 = recoveredValue4;
      int recoveredValue6 = (recoveredValue4 < 0.0D ? -1 : recoveredValue4 == 0.0D ? 0 : 1);
      if (!(recoveredValue6 >= 0)) {
         return (double)(recoveredValue2);
      }
      double recoveredValue7 = (recoveredValue1 - recoveredValue5);
      double recoveredValue8 = recoveredValue7;
      int recoveredValue9 = (recoveredValue7 < 0.0D ? -1 : recoveredValue7 == 0.0D ? 0 : 1);
      if (!(recoveredValue9 > 0)) {
         return (double)(recoveredValue2);
      }
      double recoveredValue10 = java.lang.Math.sqrt((double)(recoveredValue8));
      double recoveredValue11 = recoveredValue10;
      double recoveredValue12 = java.lang.Math.sqrt((double)(recoveredValue5));
      double recoveredValue13 = recoveredValue12;
      double recoveredValue14 = (arg1 - recoveredValue13);
      double recoveredValue15 = (4.0D * recoveredValue14);
      double recoveredValue16 = (recoveredValue15 / 3.0D);
      double recoveredValue17 = recoveredValue16;
      double recoveredValue18 = (recoveredValue11 * 1e-06D);
      int recoveredValue19 = (recoveredValue16 < recoveredValue18 ? -1 : recoveredValue16 == recoveredValue18 ? 0 : 1);
      if (!(recoveredValue19 > 0)) {
         double recoveredValue20 = 0.0D;
         return (double)(0.0D);
      }
      double recoveredValue21 = (arg1 - recoveredValue13);
      double recoveredValue22 = (4.0D * recoveredValue21);
      double recoveredValue23 = (recoveredValue22 / recoveredValue11);
      double recoveredValue24 = (recoveredValue23 / 3.0D);
      double recoveredValue25 = recoveredValue24;
      return (double)(recoveredValue24);
   }

   private static void spr_u232D__u2541_(com.spire.presentation.packages.sprsuja arg0, com.spire.presentation.packages.sprsuja arg1, boolean arg2, boolean arg3, double[] arg4, double[] arg5, int[] arg6) {
      double[] recoveredValue0 = new double[1];
      double[] recoveredValue1 = recoveredValue0;
      double[] recoveredValue2 = new double[1];
      double[] recoveredValue3 = recoveredValue2;
      int[] recoveredValue4 = new int[1];
      int[] recoveredValue5 = recoveredValue4;
      float recoveredValue6 = ((com.spire.presentation.packages.sprsuja)(arg0)).spr_u2546__uFEFF__u2014_();
      float recoveredValue7 = ((com.spire.presentation.packages.sprsuja)(arg1)).spr_u2546__uFEFF__u2014_();
      float recoveredValue8 = (recoveredValue6 * recoveredValue7);
      float recoveredValue9 = ((com.spire.presentation.packages.sprsuja)(arg0)).spr_u3181_();
      float recoveredValue10 = ((com.spire.presentation.packages.sprsuja)(arg1)).spr_u3181_();
      float recoveredValue11 = (recoveredValue9 * recoveredValue10);
      float recoveredValue12 = (recoveredValue8 + recoveredValue11);
      double recoveredValue13 = (double)(recoveredValue12);
      recoveredValue1[0] = recoveredValue13;
      float recoveredValue14 = ((com.spire.presentation.packages.sprsuja)(arg0)).spr_u2546__uFEFF__u2014_();
      float recoveredValue15 = ((com.spire.presentation.packages.sprsuja)(arg1)).spr_u3181_();
      float recoveredValue16 = (recoveredValue14 * recoveredValue15);
      float recoveredValue17 = ((com.spire.presentation.packages.sprsuja)(arg0)).spr_u3181_();
      float recoveredValue18 = ((com.spire.presentation.packages.sprsuja)(arg1)).spr_u2546__uFEFF__u2014_();
      float recoveredValue19 = (recoveredValue17 * recoveredValue18);
      float recoveredValue20 = (recoveredValue16 - recoveredValue19);
      double recoveredValue21 = (double)(recoveredValue20);
      recoveredValue3[0] = recoveredValue21;
      double recoveredValue22 = recoveredValue1[0];
      int recoveredValue23 = (recoveredValue22 > 0.0D ? 1 : recoveredValue22 == 0.0D ? 0 : -1);
      if (recoveredValue23 < 0) {
         if ((arg2 ? 1 : 0) == 0) {
            recoveredValue5[0] = 2;
            double recoveredValue24 = recoveredValue3[0];
            double recoveredValue25 = recoveredValue1[0];
            double recoveredValue26 = java.lang.Math.atan2((double)(recoveredValue24), (double)(recoveredValue25));
            double recoveredValue27 = recoveredValue26;
            if ((arg3 ? 1 : 0) != 0) {
               int recoveredValue28 = (recoveredValue27 > 0.0D ? 1 : recoveredValue27 == 0.0D ? 0 : -1);
               if (recoveredValue28 <= 0) {
                  int recoveredValue29 = recoveredValue5[0];
                  double recoveredValue30 = (double)(recoveredValue29);
                  double recoveredValue31 = (recoveredValue27 / recoveredValue30);
                  double recoveredValue32 = recoveredValue31;
                  double recoveredValue33 = java.lang.Math.cos((double)(recoveredValue32));
                  recoveredValue1[0] = recoveredValue33;
                  double recoveredValue34 = java.lang.Math.sin((double)(recoveredValue32));
                  recoveredValue3[0] = recoveredValue34;
                  return;
               } else {
                  double recoveredValue35 = (recoveredValue27 - 6.283185307179586D);
                  double recoveredValue36 = recoveredValue35;
                  int recoveredValue37 = recoveredValue5[0];
                  double recoveredValue38 = (double)(recoveredValue37);
                  double recoveredValue39 = (recoveredValue36 / recoveredValue38);
                  double recoveredValue40 = recoveredValue39;
                  double recoveredValue41 = java.lang.Math.cos((double)(recoveredValue40));
                  recoveredValue1[0] = recoveredValue41;
                  double recoveredValue42 = java.lang.Math.sin((double)(recoveredValue40));
                  recoveredValue3[0] = recoveredValue42;
                  return;
               }
            } else {
               int recoveredValue43 = (recoveredValue27 < 0.0D ? -1 : recoveredValue27 == 0.0D ? 0 : 1);
               if (recoveredValue43 >= 0) {
                  int recoveredValue44 = recoveredValue5[0];
                  double recoveredValue45 = (double)(recoveredValue44);
                  double recoveredValue46 = (recoveredValue27 / recoveredValue45);
                  double recoveredValue47 = recoveredValue46;
                  double recoveredValue48 = java.lang.Math.cos((double)(recoveredValue47));
                  recoveredValue1[0] = recoveredValue48;
                  double recoveredValue49 = java.lang.Math.sin((double)(recoveredValue47));
                  recoveredValue3[0] = recoveredValue49;
                  return;
               } else {
                  double recoveredValue50 = (recoveredValue27 + 6.283185307179586D);
                  double recoveredValue51 = recoveredValue50;
                  int recoveredValue52 = recoveredValue5[0];
                  double recoveredValue53 = (double)(recoveredValue52);
                  double recoveredValue54 = (recoveredValue50 / recoveredValue53);
                  double recoveredValue55 = recoveredValue54;
                  double recoveredValue56 = java.lang.Math.cos((double)(recoveredValue55));
                  recoveredValue1[0] = recoveredValue56;
                  double recoveredValue57 = java.lang.Math.sin((double)(recoveredValue55));
                  recoveredValue3[0] = recoveredValue57;
                  return;
               }
            }
         } else {
            recoveredValue5[0] = 3;
            double recoveredValue58 = recoveredValue3[0];
            double recoveredValue59 = recoveredValue1[0];
            double recoveredValue60 = java.lang.Math.atan2((double)(recoveredValue58), (double)(recoveredValue59));
            double recoveredValue61 = recoveredValue60;
            if ((arg3 ? 1 : 0) != 0) {
               int recoveredValue62 = (recoveredValue61 > 0.0D ? 1 : recoveredValue61 == 0.0D ? 0 : -1);
               if (recoveredValue62 <= 0) {
                  int recoveredValue63 = recoveredValue5[0];
                  double recoveredValue64 = (double)(recoveredValue63);
                  double recoveredValue65 = (recoveredValue61 / recoveredValue64);
                  double recoveredValue66 = recoveredValue65;
                  double recoveredValue67 = java.lang.Math.cos((double)(recoveredValue66));
                  recoveredValue1[0] = recoveredValue67;
                  double recoveredValue68 = java.lang.Math.sin((double)(recoveredValue66));
                  recoveredValue3[0] = recoveredValue68;
                  return;
               } else {
                  double recoveredValue69 = (recoveredValue61 - 6.283185307179586D);
                  double recoveredValue70 = recoveredValue69;
                  int recoveredValue71 = recoveredValue5[0];
                  double recoveredValue72 = (double)(recoveredValue71);
                  double recoveredValue73 = (recoveredValue70 / recoveredValue72);
                  double recoveredValue74 = recoveredValue73;
                  double recoveredValue75 = java.lang.Math.cos((double)(recoveredValue74));
                  recoveredValue1[0] = recoveredValue75;
                  double recoveredValue76 = java.lang.Math.sin((double)(recoveredValue74));
                  recoveredValue3[0] = recoveredValue76;
                  return;
               }
            } else {
               int recoveredValue77 = (recoveredValue61 < 0.0D ? -1 : recoveredValue61 == 0.0D ? 0 : 1);
               if (recoveredValue77 >= 0) {
                  int recoveredValue78 = recoveredValue5[0];
                  double recoveredValue79 = (double)(recoveredValue78);
                  double recoveredValue80 = (recoveredValue61 / recoveredValue79);
                  double recoveredValue81 = recoveredValue80;
                  double recoveredValue82 = java.lang.Math.cos((double)(recoveredValue81));
                  recoveredValue1[0] = recoveredValue82;
                  double recoveredValue83 = java.lang.Math.sin((double)(recoveredValue81));
                  recoveredValue3[0] = recoveredValue83;
                  return;
               } else {
                  double recoveredValue84 = (recoveredValue61 + 6.283185307179586D);
                  double recoveredValue85 = recoveredValue84;
                  int recoveredValue86 = recoveredValue5[0];
                  double recoveredValue87 = (double)(recoveredValue86);
                  double recoveredValue88 = (recoveredValue84 / recoveredValue87);
                  double recoveredValue89 = recoveredValue88;
                  double recoveredValue90 = java.lang.Math.cos((double)(recoveredValue89));
                  recoveredValue1[0] = recoveredValue90;
                  double recoveredValue91 = java.lang.Math.sin((double)(recoveredValue89));
                  recoveredValue3[0] = recoveredValue91;
                  return;
               }
            }
         }
      } else {
         if ((arg2 ? 1 : 0) == 0) {
            recoveredValue5[0] = 1;
            return;
         } else {
            recoveredValue5[0] = 4;
            double recoveredValue92 = recoveredValue3[0];
            double recoveredValue93 = recoveredValue1[0];
            double recoveredValue94 = java.lang.Math.atan2((double)(recoveredValue92), (double)(recoveredValue93));
            double recoveredValue95 = recoveredValue94;
            if ((arg3 ? 1 : 0) != 0) {
               int recoveredValue96 = (recoveredValue95 > 0.0D ? 1 : recoveredValue95 == 0.0D ? 0 : -1);
               if (recoveredValue96 <= 0) {
                  int recoveredValue97 = recoveredValue5[0];
                  double recoveredValue98 = (double)(recoveredValue97);
                  double recoveredValue99 = (recoveredValue95 / recoveredValue98);
                  double recoveredValue100 = recoveredValue99;
                  double recoveredValue101 = java.lang.Math.cos((double)(recoveredValue100));
                  recoveredValue1[0] = recoveredValue101;
                  double recoveredValue102 = java.lang.Math.sin((double)(recoveredValue100));
                  recoveredValue3[0] = recoveredValue102;
                  return;
               } else {
                  double recoveredValue103 = (recoveredValue95 - 6.283185307179586D);
                  double recoveredValue104 = recoveredValue103;
                  int recoveredValue105 = recoveredValue5[0];
                  double recoveredValue106 = (double)(recoveredValue105);
                  double recoveredValue107 = (recoveredValue104 / recoveredValue106);
                  double recoveredValue108 = recoveredValue107;
                  double recoveredValue109 = java.lang.Math.cos((double)(recoveredValue108));
                  recoveredValue1[0] = recoveredValue109;
                  double recoveredValue110 = java.lang.Math.sin((double)(recoveredValue108));
                  recoveredValue3[0] = recoveredValue110;
                  return;
               }
            } else {
               int recoveredValue111 = (recoveredValue95 < 0.0D ? -1 : recoveredValue95 == 0.0D ? 0 : 1);
               if (recoveredValue111 >= 0) {
                  int recoveredValue112 = recoveredValue5[0];
                  double recoveredValue113 = (double)(recoveredValue112);
                  double recoveredValue114 = (recoveredValue95 / recoveredValue113);
                  double recoveredValue115 = recoveredValue114;
                  double recoveredValue116 = java.lang.Math.cos((double)(recoveredValue115));
                  recoveredValue1[0] = recoveredValue116;
                  double recoveredValue117 = java.lang.Math.sin((double)(recoveredValue115));
                  recoveredValue3[0] = recoveredValue117;
                  return;
               } else {
                  double recoveredValue118 = (recoveredValue95 + 6.283185307179586D);
                  double recoveredValue119 = recoveredValue118;
                  int recoveredValue120 = recoveredValue5[0];
                  double recoveredValue121 = (double)(recoveredValue120);
                  double recoveredValue122 = (recoveredValue118 / recoveredValue121);
                  double recoveredValue123 = recoveredValue122;
                  double recoveredValue124 = java.lang.Math.cos((double)(recoveredValue123));
                  recoveredValue1[0] = recoveredValue124;
                  double recoveredValue125 = java.lang.Math.sin((double)(recoveredValue123));
                  recoveredValue3[0] = recoveredValue125;
                  return;
               }
            }
         }
      }
   }
}
