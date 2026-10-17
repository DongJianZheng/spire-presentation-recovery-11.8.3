package com.spire.presentation.packages;

import java.util.Iterator;

@sprtea
public class sprvio extends sprmgo implements sprkq {
   private sprdz spr_u2031_ ;

   

   @sprtea
   public sprvio spr_u2518__uFEFF__u2014_/* $VF was: spr┘﻿— */(String s) {
      this.spr_u2031_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(s);
      return this;
   }

   @sprtea
   public void spr_u2553__u2512_/* $VF was: spr╓┒ */() {
      double[][] adouble = this.spr_u2525__u2512_/* $VF was: spr┥┒ */();

      int i;
      for (int l = i = 0; l < adouble.length; l = ++i) {
         int j;
         for (int k = j = 0; k < adouble[i].length; k = j) {
            StringBuilder stringbuilder = new StringBuilder().insert(0, spr_u222D__u250F_/* $VF was: spr∭┏ */(adouble[i][j]));
            String s = spryeo.spr_u2156__u201C_/* $VF was: spr⅖“ */("/");
            j++;
            sprgpja.spr_u251D__u250B_/* $VF was: spr┝┋ */(stringbuilder.append(s).toString());
         }

         sprgpja.spr_u2157__u250A_/* $VF was: spr⅗┊ */();
      }
   }

   @sprtea
   public Double[] spr_u252E__u2512_/* $VF was: spr┮┒ */() {
      Double[] adouble1 = new Double[this.spr_u2031_.size()];
      int j = 1;
      Double[] adouble = adouble1;
      int i = 0;
      Iterator iterator;
      Iterator iterator1 = iterator = this.spr_u2031_.iterator();

      while (iterator1.hasNext()) {
         String s = (String)iterator.next();
         iterator1 = iterator;
         j = i;
         Double d0 = spr_u2502__u2512_/* $VF was: spr│┒ */(s);
         i++;
         adouble[j] = d0;
      }

      return adouble;
   }

   @sprtea
   public sprvio spr_u2554__u2512_/* $VF was: spr╔┒ */(sprdz sprdz) {
      this.spr_u2031_ = sprdz;
      return this;
   }

   @sprtea
   public double[][] spr_u2525__u2512_/* $VF was: spr┥┒ */() {
      if (this.spr_u2339_/* $VF was: spr⌹ */() != 6) {
         throw new IllegalArgumentException(sprdpo.spr_u2156__u201C_/* $VF was: spr⅖“ */("矏阨敖给忣顦术=\u001f丷入紽"));
      }

      double[][] adouble1 = new double[3][];
      boolean flag = true;
      double[] adouble2 = new double[3];
      boolean flag1 = true;
      adouble1[0] = adouble2;
      adouble2 = new double[3];
      flag1 = true;
      adouble1[1] = adouble2;
      adouble2 = new double[3];
      flag1 = true;
      adouble1[2] = adouble2;
      double[][] adouble = adouble1;
      adouble1[0][0] = spr_u2502__u2512_/* $VF was: spr│┒ */((String)this.spr_u2031_.spr_u232C__u00A9_/* $VF was: spr⌬© */(0));
      adouble[0][1] = spr_u2502__u2512_/* $VF was: spr│┒ */((String)this.spr_u2031_.spr_u232C__u00A9_/* $VF was: spr⌬© */(1));
      adouble[0][2] = 0.0;
      adouble[1][0] = spr_u2502__u2512_/* $VF was: spr│┒ */((String)this.spr_u2031_.spr_u232C__u00A9_/* $VF was: spr⌬© */(2));
      adouble[1][1] = spr_u2502__u2512_/* $VF was: spr│┒ */((String)this.spr_u2031_.spr_u232C__u00A9_/* $VF was: spr⌬© */(3));
      adouble[1][2] = 0.0;
      adouble[2][0] = spr_u2502__u2512_/* $VF was: spr│┒ */((String)this.spr_u2031_.spr_u232C__u00A9_/* $VF was: spr⌬© */(4));
      adouble[2][1] = spr_u2502__u2512_/* $VF was: spr│┒ */((String)this.spr_u2031_.spr_u232C__u00A9_/* $VF was: spr⌬© */(5));
      adouble[2][2] = 1.0;
      return adouble;
   }

   @Override
   public Object spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */() {
      sprvio sprvio = new sprvio();
      Iterator iterator;
      Iterator iterator1 = iterator = this.spr_u2031_.iterator();

      while (iterator1.hasNext()) {
         String s = (String)iterator.next();
         iterator1 = iterator;
         sprvio.spr_u2518__uFEFF__u2014_/* $VF was: spr┘﻿— */(s);
      }

      return sprvio;
   }

   @sprtea
   public Integer[] spr_u2515__u2512_/* $VF was: spr┕┒ */() {
      Integer[] ainteger1 = new Integer[this.spr_u2031_.size()];
      int j = 1;
      Integer[] ainteger = ainteger1;
      int i = 0;
      Iterator iterator;
      Iterator iterator1 = iterator = this.spr_u2031_.iterator();

      while (iterator1.hasNext()) {
         String s = (String)iterator.next();
         iterator1 = iterator;
         j = i;
         Integer integer = Integer.parseInt(s);
         i++;
         ainteger[j] = integer;
      }

      return ainteger;
   }

   @Override
   public String toString() {
      StringBuilder stringbuilder = new StringBuilder();
      Iterator iterator;
      Iterator iterator1 = iterator = this.spr_u2031_.iterator();

      while (iterator1.hasNext()) {
         String s = (String)iterator.next();
         iterator1 = iterator;
         sprghha.spr_u2018__u21C6__uFEFF__u2014_/* $VF was: spr‘⇆﻿— */(stringbuilder.append(' '), s);
      }

      return sprraia.spr_u2542__u222B__uFEFF__u2014_/* $VF was: spr╂∫﻿— */(stringbuilder.toString());
   }

   

   @sprtea
   public sprvio spr_u201C__u250F_/* $VF was: spr“┏ */(sprvio sprvio) {
      if (this.spr_u2031_.size() == 6 && sprvio.spr_u2339_/* $VF was: spr⌹ */() == 6) {
         double[][] adouble = this.spr_u2525__u2512_/* $VF was: spr┥┒ */();
         double[][] adouble1 = sprvio.spr_u2525__u2512_/* $VF was: spr┥┒ */();
         double[][] adouble4 = new double[3][];
         boolean flag = true;
         double[] adouble5 = new double[3];
         boolean flag2 = true;
         adouble4[0] = adouble5;
         adouble5 = new double[3];
         flag2 = true;
         adouble4[1] = adouble5;
         adouble5 = new double[3];
         flag2 = true;
         adouble4[2] = adouble5;
         double[][] adouble2 = adouble4;

         int i;
         int j;
         for (int l = i = 0; l < 3; l = ++i) {
            int k;
            for (int i1 = j = 0; i1 < 3; i1 = ++j) {
               for (int j1 = k = 0; j1 < 3; j1 = k) {
                  double[] adouble3 = adouble2[j];
                  int k1 = k;
                  double d0 = adouble3[k] + adouble[j][i] * adouble1[i][k];
                  k++;
                  adouble3[k1] = d0;
               }
            }
         }

         Object[] aobject = new Object[6];
         boolean flag1 = true;
         aobject[0] = spr_u222D__u250F_/* $VF was: spr∭┏ */(adouble2[0][0]);
         aobject[1] = spr_u222D__u250F_/* $VF was: spr∭┏ */(adouble2[0][1]);
         aobject[2] = spr_u222D__u250F_/* $VF was: spr∭┏ */(adouble2[1][0]);
         aobject[3] = spr_u222D__u250F_/* $VF was: spr∭┏ */(adouble2[1][1]);
         aobject[4] = spr_u222D__u250F_/* $VF was: spr∭┏ */(adouble2[2][0]);
         aobject[5] = spr_u222D__u250F_/* $VF was: spr∭┏ */(adouble2[2][1]);
         return new sprvio(aobject);
      } else {
         throw new IllegalArgumentException(sprdpo.spr_u2156__u201C_/* $VF was: spr⅖“ */("矴阓久泳敭绢觙樇忘顝=\u0010兞紆5G=D=E=B=C=@4"));
      }
   }

   @sprtea
   public static sprvio spr_u2544__u201C_/* $VF was: spr╄“ */(String s) {
      return !sprriia.spr_u250F__u2242__uFEFF__u2014_/* $VF was: spr┏≂﻿— */(s, null) && sprraia.spr_u2542__u222B__uFEFF__u2014_/* $VF was: spr╂∫﻿— */(s).length() != 0
         ? new sprvio(sprqio.spr_u2512__u2513_/* $VF was: spr┒┓ */(sprraia.spr_u2542__u222B__uFEFF__u2014_/* $VF was: spr╂∫﻿— */(s), spryeo.spr_u2156__u201C_/* $VF was: spr⅖“ */("z\u0007\r"), true))
         : null;
   }

   @sprtea
   public int spr_u2339_/* $VF was: spr⌹ */() {
      return this.spr_u2031_.size();
   }

   @sprtea
   public static sprvio spr_u251D__u2512_/* $VF was: spr┝┒ */() {
      Object[] aobject = new Object[6];
      boolean flag = true;
      aobject[0] = "1";
      aobject[1] = "0";
      aobject[2] = "0";
      aobject[3] = "1";
      aobject[4] = "0";
      aobject[5] = "0";
      return new sprvio(aobject);
   }

   @sprtea
   public sprdz spr_u2339__u224C_/* $VF was: spr⌹≌ */() {
      return this.spr_u2031_;
   }


   @sprtea
   public sprvio() {
      super();
      com.spire.presentation.packages.sprvrx recoveredValue1 = new com.spire.presentation.packages.sprvrx();
      this.spr_u2031_ = recoveredValue1;
      com.spire.presentation.packages.sprvrx recoveredValue3 = new com.spire.presentation.packages.sprvrx();
      this.spr_u2031_ = recoveredValue3;
      return;
   }

   @sprtea
   public sprvio(java.lang.Object... arg0) {
      super();
      com.spire.presentation.packages.sprvrx recoveredValue1 = new com.spire.presentation.packages.sprvrx();
      this.spr_u2031_ = recoveredValue1;
      if (arg0 == null) {
         java.lang.IllegalArgumentException recoveredValue5 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.spryeo.spr_u2156__u201C_((java.lang.String)(("\u53b6\u6556\u4e79\u80db\u4e4e\u7a5c"))))));
         throw recoveredValue5;
      } else {
         int recoveredValue6 = arg0.length;
         if (!(recoveredValue6 != 0)) {
            java.lang.IllegalArgumentException recoveredValue10 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.spryeo.spr_u2156__u201C_((java.lang.String)(("\u53b6\u6556\u4e79\u80db\u4e4e\u7a5c"))))));
            throw recoveredValue10;
         }
         java.lang.Object[] recoveredValue11 = arg0;
         java.lang.Object recoveredValue12 = arg0[0];
         boolean recoveredValue13 = ((java.lang.Object)(recoveredValue12) instanceof java.lang.Object[]);
         java.lang.Object[] recoveredValue22;
         joinrecoveredValue14: {
   if ((recoveredValue13 ? 1 : 0) == 0) {
            recoveredValue22 = (java.lang.Object[])(recoveredValue11);
            break joinrecoveredValue14;
         } else {
            java.lang.Object recoveredValue16 = arg0[0];
            java.lang.Class recoveredValue17 = java.lang.Object[].class;
            java.lang.Object recoveredValue18 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue16), (java.lang.Class)(recoveredValue17));
            java.lang.Object[] recoveredValue19 = (java.lang.Object[])((java.lang.Object)(recoveredValue18));
            java.lang.Object[] recoveredValue20 = recoveredValue19;
            recoveredValue22 = (java.lang.Object[])(recoveredValue20);
            break joinrecoveredValue14;
         }
         }
         com.spire.presentation.packages.sprvrx recoveredValue25 = new com.spire.presentation.packages.sprvrx((int)((recoveredValue22.length)));
         this.spr_u2031_ = recoveredValue25;
         java.lang.Object[] recoveredValue26 = recoveredValue22;
         int recoveredValue27 = recoveredValue22.length;
         int recoveredValue28 = recoveredValue27;
         int recoveredValue29 = 0;
         int recoveredValue30 = (int)(recoveredValue29);
         int recoveredValue31 = (int)(0);
         looprecoveredValue32: while (true) {
            if (recoveredValue31 >= recoveredValue28) {
               return;
            } else {
               java.lang.Object recoveredValue33 = recoveredValue26[recoveredValue30];
               java.lang.Object recoveredValue34 = recoveredValue33;
               boolean recoveredValue35 = ((java.lang.Object)(recoveredValue33) instanceof java.lang.String);
               java.lang.String recoveredValue75;
               joinrecoveredValue36: {
         if ((recoveredValue35 ? 1 : 0) != 0) {
                  java.lang.String recoveredValue37 = (java.lang.String)((java.lang.Object)(recoveredValue34));
                  java.lang.String recoveredValue38 = recoveredValue37;
                  if (recoveredValue34 == null) {
                     recoveredValue75 = (java.lang.String)(recoveredValue38);
                     break joinrecoveredValue36;
                  } else {
                     java.lang.String recoveredValue40 = com.spire.presentation.packages.sprraia.spr_u2542__u222B__uFEFF__u2014_((java.lang.String)(recoveredValue38));
                     int recoveredValue41 = ((java.lang.String)(recoveredValue40)).length();
                     if (recoveredValue41 != 0) {
                        com.spire.presentation.packages.sprdz recoveredValue42 = ((com.spire.presentation.packages.sprvio)(this)).spr_u2031_;
                        ((com.spire.presentation.packages.sprdz)(recoveredValue42)).spr_u3028__u00AC_((java.lang.Object)(recoveredValue38));
                        recoveredValue75 = (java.lang.String)(recoveredValue38);
                        break joinrecoveredValue36;
                     } else {
                        recoveredValue75 = (java.lang.String)(recoveredValue38);
                        break joinrecoveredValue36;
                     }
                  }
               } else {
                  if (recoveredValue34 != null) {
                     boolean recoveredValue45 = ((java.lang.Object)(recoveredValue34) instanceof java.lang.Double);
                     java.lang.String recoveredValue64;
                     joinrecoveredValue46: {
               if ((recoveredValue45 ? 1 : 0) == 0) {
                        boolean recoveredValue47 = ((java.lang.Object)(recoveredValue34) instanceof java.lang.Float);
                        if ((recoveredValue47 ? 1 : 0) == 0) {
                           java.lang.String recoveredValue48 = ((java.lang.Object)(recoveredValue34)).toString();
                           double recoveredValue49 = com.spire.presentation.packages.sprvio.spr_u2502__u2512_((java.lang.String)(recoveredValue48));
                           java.lang.String recoveredValue50 = com.spire.presentation.packages.sprmgo.spr_u222D__u250F_((double)(recoveredValue49));
                           java.lang.String recoveredValue51 = recoveredValue50;
                           recoveredValue64 = (java.lang.String)(recoveredValue51);
                           break joinrecoveredValue46;
                        } else {
                           java.lang.Float recoveredValue53 = (java.lang.Float)((java.lang.Object)(recoveredValue34));
                           float recoveredValue54 = ((java.lang.Float)(recoveredValue53)).floatValue();
                           double recoveredValue55 = (double)(recoveredValue54);
                           java.lang.String recoveredValue56 = com.spire.presentation.packages.sprmgo.spr_u222D__u250F_((double)(recoveredValue55));
                           java.lang.String recoveredValue57 = recoveredValue56;
                           recoveredValue64 = (java.lang.String)(recoveredValue57);
                           break joinrecoveredValue46;
                        }
                     } else {
                        java.lang.Double recoveredValue59 = (java.lang.Double)((java.lang.Object)(recoveredValue34));
                        double recoveredValue60 = ((java.lang.Double)(recoveredValue59)).doubleValue();
                        java.lang.String recoveredValue61 = com.spire.presentation.packages.sprmgo.spr_u222D__u250F_((double)(recoveredValue60));
                        java.lang.String recoveredValue62 = recoveredValue61;
                        recoveredValue64 = (java.lang.String)(recoveredValue62);
                        break joinrecoveredValue46;
                     }
                     }
                     com.spire.presentation.packages.sprdz recoveredValue65 = ((com.spire.presentation.packages.sprvio)(this)).spr_u2031_;
                     ((com.spire.presentation.packages.sprdz)(recoveredValue65)).spr_u3028__u00AC_((java.lang.Object)(recoveredValue64));
                     recoveredValue75 = (java.lang.String)(recoveredValue64);
                     break joinrecoveredValue36;
                  } else {
                     java.lang.String recoveredValue67 = (java.lang.String)((java.lang.Object)(recoveredValue34));
                     java.lang.String recoveredValue68 = recoveredValue67;
                     if (recoveredValue34 == null) {
                        recoveredValue75 = (java.lang.String)(recoveredValue68);
                        break joinrecoveredValue36;
                     } else {
                        java.lang.String recoveredValue70 = com.spire.presentation.packages.sprraia.spr_u2542__u222B__uFEFF__u2014_((java.lang.String)(recoveredValue68));
                        int recoveredValue71 = ((java.lang.String)(recoveredValue70)).length();
                        if (recoveredValue71 != 0) {
                           com.spire.presentation.packages.sprdz recoveredValue72 = ((com.spire.presentation.packages.sprvio)(this)).spr_u2031_;
                           ((com.spire.presentation.packages.sprdz)(recoveredValue72)).spr_u3028__u00AC_((java.lang.Object)(recoveredValue68));
                           recoveredValue75 = (java.lang.String)(recoveredValue68);
                           break joinrecoveredValue36;
                        } else {
                           recoveredValue75 = (java.lang.String)(recoveredValue68);
                           break joinrecoveredValue36;
                        }
                     }
                  }
               }
               }
               int recoveredValue76 = recoveredValue30 + (1);
               int recoveredValue77 = (int)(recoveredValue76);
               int recoveredValue78 = (int)(recoveredValue76);
               recoveredValue30 = recoveredValue77;
               recoveredValue31 = recoveredValue78;
               continue looprecoveredValue32;
            }
         }
      }
   }
}
