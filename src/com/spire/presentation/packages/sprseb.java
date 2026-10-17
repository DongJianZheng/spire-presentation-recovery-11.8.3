package com.spire.presentation.packages;

import java.security.SecureRandom;

public class sprseb implements sprc {
   private SecureRandom spr_u00B6_;
   public static final String spr_u201C_ = "1.3.6.1.4.1.8301.3.1.3.4.1";
   public sprfbb spr_u2018_;
   public int spr_u2020_;
   public int spr_u2026_;
   private int spr_u203C_;
   private int spr_u201D_;
   private int spr_u2031_;

   @Override
   public byte[] spr_u250B_/* $VF was: spr┋ */(byte[] abyte) {
      sprsma sprsmax = this.spr_u2510__u203B_/* $VF was: spr┐※ */(abyte);
      sprsma sprsmax__local18_14 = new sprsma(this.spr_u203C_, this.spr_u201D_, this.spr_u00B6_);
      return ((sprsma)((sprgeb)this.spr_u2018_).spr_u2584__u2020_/* $VF was: spr▄† */().spr_u203C__u2046_/* $VF was: spr‼⁆ */(sprsmax__local18_14).spr_u2122__u2046_/* $VF was: spr™⁆ */(sprsmax__local18_14))
         .spr_u2018_/* $VF was: spr‘ */();
   }

   @Override
   public void spr_u2510_/* $VF was: spr┐ */(boolean i, sprt sprt) {
      if (i) {
         if (sprt instanceof spraed) {
            spraed spraedx;
            spraed spraedx__local28_20 = spraedx = (spraed)sprt;
            this.spr_u00B6_ = spraedx__local28_20.spr_u257D__u2046_/* $VF was: spr╽⁆ */();
            this.spr_u2018_ = (sprgeb)spraedx__local28_20.spr_u25D1_/* $VF was: spr◑ */();
            this.spr_u253F__u203B_/* $VF was: spr┿※ */((sprgeb)this.spr_u2018_);
         } else {
            this.spr_u00B6_ = new SecureRandom();
            this.spr_u2018_ = (sprgeb)sprt;
            this.spr_u253F__u203B_/* $VF was: spr┿※ */((sprgeb)this.spr_u2018_);
         }
      } else {
         this.spr_u2018_ = (spruhb)sprt;
         this.spr_u2579__u2042_/* $VF was: spr╹⁂ */((spruhb)this.spr_u2018_);
      }
   }

   public void spr_u253F__u203B_/* $VF was: spr┿※ */(sprgeb sprgeb) {
      this.spr_u00B6_ = this.spr_u00B6_ != null ? this.spr_u00B6_ : new SecureRandom();
      this.spr_u203C_ = sprgeb.spr_u2444__u00AC_/* $VF was: spr⑄¬ */();
      this.spr_u2031_ = sprgeb.spr_u2522__u2046_/* $VF was: spr┢⁆ */();
      this.spr_u201D_ = sprgeb.spr_u2449__u2046_/* $VF was: spr⑉⁆ */();
      this.spr_u2020_ = this.spr_u203C_ >> 3;
      this.spr_u2026_ = this.spr_u2031_ >> 3;
   }

   public void spr_u2579__u2042_/* $VF was: spr╹⁂ */(spruhb spruhb) {
      this.spr_u203C_ = spruhb.spr_u2444__u00AC_/* $VF was: spr⑄¬ */();
      this.spr_u2031_ = spruhb.spr_u2522__u2046_/* $VF was: spr┢⁆ */();
      this.spr_u2026_ = this.spr_u2031_ >> 3;
      this.spr_u2020_ = this.spr_u203C_ >> 3;
   }

   public int spr_u232B__u203B_/* $VF was: spr⌫※ */(sprfbb sprfbb) {
      if (sprfbb instanceof sprgeb) {
         return ((sprgeb)sprfbb).spr_u2444__u00AC_/* $VF was: spr⑄¬ */();
      } else if (sprfbb instanceof spruhb) {
         return ((spruhb)sprfbb).spr_u2444__u00AC_/* $VF was: spr⑄¬ */();
      } else {
         throw new IllegalArgumentException(sprazy.spr_u2156__u201C_/* $VF was: spr⅖“ */("i6o-l(s*h=xxh!l="));
      }
   }

   @Override
   public byte[] spr_u2509_(byte[] arg0) throws java.lang.Exception {
      int recoveredValue0 = this.spr_u203C_;
      com.spire.presentation.packages.sprsma recoveredValue1 = com.spire.presentation.packages.sprsma.spr_u25A6__u2046_((int)(recoveredValue0), (byte[])(arg0));
      com.spire.presentation.packages.sprsma recoveredValue2 = recoveredValue1;
      com.spire.presentation.packages.sprfbb recoveredValue3 = this.spr_u2018_;
      com.spire.presentation.packages.spruhb recoveredValue4 = (com.spire.presentation.packages.spruhb)(recoveredValue3);
      com.spire.presentation.packages.sprmpa recoveredValue5 = ((com.spire.presentation.packages.spruhb)(recoveredValue4)).spr_u2580__u2020_();
      com.spire.presentation.packages.sprmpa recoveredValue6 = recoveredValue5;
      com.spire.presentation.packages.sprxta recoveredValue7 = ((com.spire.presentation.packages.spruhb)(recoveredValue4)).spr_u2242__u2042_();
      com.spire.presentation.packages.sprxta recoveredValue8 = recoveredValue7;
      com.spire.presentation.packages.sprjta recoveredValue9 = ((com.spire.presentation.packages.spruhb)(recoveredValue4)).spr_u322F__u20E0__u2046_();
      com.spire.presentation.packages.sprjta recoveredValue10 = recoveredValue9;
      com.spire.presentation.packages.sprkqa recoveredValue11 = ((com.spire.presentation.packages.spruhb)(recoveredValue4)).spr_u2534__u2046_();
      com.spire.presentation.packages.sprkqa recoveredValue12 = recoveredValue11;
      com.spire.presentation.packages.sprkqa recoveredValue13 = ((com.spire.presentation.packages.spruhb)(recoveredValue4)).spr_u2326__u2046_();
      com.spire.presentation.packages.sprkqa recoveredValue14 = recoveredValue13;
      com.spire.presentation.packages.sprjta recoveredValue15 = ((com.spire.presentation.packages.spruhb)(recoveredValue4)).spr_u2507__u2046_();
      com.spire.presentation.packages.sprjta recoveredValue16 = recoveredValue15;
      com.spire.presentation.packages.sprxta[] recoveredValue17 = ((com.spire.presentation.packages.spruhb)(recoveredValue4)).spr_u2542__u2046_();
      com.spire.presentation.packages.sprxta[] recoveredValue18 = recoveredValue17;
      com.spire.presentation.packages.sprkqa recoveredValue19 = ((com.spire.presentation.packages.sprkqa)(recoveredValue12)).spr_u2590__u2020_((com.spire.presentation.packages.sprkqa)(recoveredValue14));
      com.spire.presentation.packages.sprkqa recoveredValue20 = recoveredValue19;
      com.spire.presentation.packages.sprkqa recoveredValue21 = ((com.spire.presentation.packages.sprkqa)(recoveredValue19)).spr_u2586__u2021_();
      com.spire.presentation.packages.sprkqa recoveredValue22 = recoveredValue21;
      com.spire.presentation.packages.sprula recoveredValue23 = ((com.spire.presentation.packages.sprsma)(recoveredValue2)).spr_u2153__u2046_((com.spire.presentation.packages.sprkqa)(recoveredValue22));
      com.spire.presentation.packages.sprsma recoveredValue24 = (com.spire.presentation.packages.sprsma)(recoveredValue23);
      com.spire.presentation.packages.sprsma recoveredValue25 = recoveredValue24;
      com.spire.presentation.packages.sprula recoveredValue26 = ((com.spire.presentation.packages.sprjta)(recoveredValue16)).spr_u2553__u2046_((com.spire.presentation.packages.sprula)(recoveredValue25));
      com.spire.presentation.packages.sprsma recoveredValue27 = (com.spire.presentation.packages.sprsma)(recoveredValue26);
      com.spire.presentation.packages.sprsma recoveredValue28 = com.spire.presentation.packages.sprqra.spr_u2583__u2021_((com.spire.presentation.packages.sprsma)(recoveredValue27), (com.spire.presentation.packages.sprmpa)(recoveredValue6), (com.spire.presentation.packages.sprxta)(recoveredValue8), (com.spire.presentation.packages.sprxta[])(recoveredValue18));
      com.spire.presentation.packages.sprsma recoveredValue29 = recoveredValue28;
      com.spire.presentation.packages.sprula recoveredValue30 = ((com.spire.presentation.packages.sprsma)(recoveredValue25)).spr_u2122__u2046_((com.spire.presentation.packages.sprula)(recoveredValue29));
      com.spire.presentation.packages.sprsma recoveredValue31 = (com.spire.presentation.packages.sprsma)(recoveredValue30);
      com.spire.presentation.packages.sprsma recoveredValue32 = recoveredValue31;
      com.spire.presentation.packages.sprula recoveredValue33 = ((com.spire.presentation.packages.sprsma)(recoveredValue31)).spr_u2153__u2046_((com.spire.presentation.packages.sprkqa)(recoveredValue12));
      com.spire.presentation.packages.sprsma recoveredValue34 = (com.spire.presentation.packages.sprsma)(recoveredValue33);
      com.spire.presentation.packages.sprsma recoveredValue35 = recoveredValue34;
      com.spire.presentation.packages.sprula recoveredValue36 = ((com.spire.presentation.packages.sprsma)(recoveredValue29)).spr_u2153__u2046_((com.spire.presentation.packages.sprkqa)(recoveredValue20));
      com.spire.presentation.packages.sprsma recoveredValue37 = (com.spire.presentation.packages.sprsma)(recoveredValue36);
      com.spire.presentation.packages.sprsma recoveredValue38 = recoveredValue37;
      int recoveredValue39 = this.spr_u2031_;
      com.spire.presentation.packages.sprsma recoveredValue40 = ((com.spire.presentation.packages.sprsma)(recoveredValue35)).spr_u2587__u2046_((int)(recoveredValue39));
      com.spire.presentation.packages.sprsma recoveredValue41 = recoveredValue40;
      com.spire.presentation.packages.sprula recoveredValue42 = ((com.spire.presentation.packages.sprjta)(recoveredValue10)).spr_u203C__u2046_((com.spire.presentation.packages.sprula)(recoveredValue41));
      com.spire.presentation.packages.sprsma recoveredValue43 = (com.spire.presentation.packages.sprsma)(recoveredValue42);
      com.spire.presentation.packages.sprsma recoveredValue44 = recoveredValue43;
      byte[] recoveredValue45 = this.spr_u2551__u2042_((com.spire.presentation.packages.sprsma)(recoveredValue44));
      return (byte[])(recoveredValue45);
   }

   private com.spire.presentation.packages.sprsma spr_u2510__u203B_(byte[] arg0) {
      int recoveredValue0 = this.spr_u2026_;
      int recoveredValue1 = this.spr_u2031_;
      int recoveredValue2 = (recoveredValue1 & 7);
      if (recoveredValue2 == 0) {
         int recoveredValue3 = (recoveredValue0 + 0);
         byte[] recoveredValue4 = new byte[recoveredValue3];
         byte[] recoveredValue5 = recoveredValue4;
         int recoveredValue6 = arg0.length;
         java.lang.System.arraycopy((java.lang.Object)(arg0), (int)(0), (java.lang.Object)(recoveredValue5), (int)(0), (int)(recoveredValue6));
         int recoveredValue7 = arg0.length;
         recoveredValue5[recoveredValue7] = (byte)1;
         int recoveredValue8 = this.spr_u2031_;
         com.spire.presentation.packages.sprsma recoveredValue9 = com.spire.presentation.packages.sprsma.spr_u25A6__u2046_((int)(recoveredValue8), (byte[])(recoveredValue5));
         return (com.spire.presentation.packages.sprsma)(recoveredValue9);
      } else {
         int recoveredValue10 = (recoveredValue0 + 1);
         byte[] recoveredValue11 = new byte[recoveredValue10];
         byte[] recoveredValue12 = recoveredValue11;
         int recoveredValue13 = arg0.length;
         java.lang.System.arraycopy((java.lang.Object)(arg0), (int)(0), (java.lang.Object)(recoveredValue12), (int)(0), (int)(recoveredValue13));
         int recoveredValue14 = arg0.length;
         recoveredValue12[recoveredValue14] = (byte)1;
         int recoveredValue15 = this.spr_u2031_;
         com.spire.presentation.packages.sprsma recoveredValue16 = com.spire.presentation.packages.sprsma.spr_u25A6__u2046_((int)(recoveredValue15), (byte[])(recoveredValue12));
         return (com.spire.presentation.packages.sprsma)(recoveredValue16);
      }
   }

   private byte[] spr_u2551__u2042_(com.spire.presentation.packages.sprsma arg0) throws java.lang.Exception {
      byte[] recoveredValue0 = ((com.spire.presentation.packages.sprsma)(arg0)).spr_u2018_();
      byte[] recoveredValue1 = recoveredValue0;
      int recoveredValue2 = recoveredValue0.length;
      int recoveredValue3 = (recoveredValue2 - 1);
      int recoveredValue4 = recoveredValue3;
      int recoveredValue5 = (int)(recoveredValue4);
      int recoveredValue6 = (int)(recoveredValue3);
      looprecoveredValue7: while (true) {
         if (recoveredValue6 < 0) {
            byte recoveredValue8 = recoveredValue1[recoveredValue5];
            if (!(recoveredValue8 == 1)) {
               java.lang.Exception recoveredValue12 = new java.lang.Exception((java.lang.String)((com.spire.presentation.packages.sprqvn.spr_u2156__u201C_((java.lang.String)(("Woq.Eoqj|`r45g{xtb|j5m|~}kgzpva"))))));
               throw recoveredValue12;
            }
            byte[] recoveredValue13 = new byte[recoveredValue5];
            byte[] recoveredValue14 = recoveredValue13;
            java.lang.System.arraycopy((java.lang.Object)(recoveredValue1), (int)(0), (java.lang.Object)(recoveredValue14), (int)(0), (int)(recoveredValue5));
            return (byte[])(recoveredValue14);
         } else {
            byte recoveredValue15 = recoveredValue1[recoveredValue5];
            if (recoveredValue15 != 0) {
               byte recoveredValue16 = recoveredValue1[recoveredValue5];
               if (!(recoveredValue16 == 1)) {
                  java.lang.Exception recoveredValue20 = new java.lang.Exception((java.lang.String)((com.spire.presentation.packages.sprqvn.spr_u2156__u201C_((java.lang.String)(("Woq.Eoqj|`r45g{xtb|j5m|~}kgzpva"))))));
                  throw recoveredValue20;
               }
               byte[] recoveredValue21 = new byte[recoveredValue5];
               byte[] recoveredValue22 = recoveredValue21;
               java.lang.System.arraycopy((java.lang.Object)(recoveredValue1), (int)(0), (java.lang.Object)(recoveredValue22), (int)(0), (int)(recoveredValue5));
               return (byte[])(recoveredValue22);
            } else {
               int recoveredValue23 = recoveredValue5 + (-1);
               int recoveredValue24 = (int)(recoveredValue23);
               int recoveredValue25 = (int)(recoveredValue23);
               recoveredValue5 = recoveredValue24;
               recoveredValue6 = recoveredValue25;
               continue looprecoveredValue7;
            }
         }
      }
   }
}
