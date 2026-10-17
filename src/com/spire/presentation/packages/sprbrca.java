package com.spire.presentation.packages;

import java.util.Iterator;
import sun.security.x509.X509CertImpl;

public class sprbrca extends sprtica {
   private sprhdn spr_u2031_;

   @Override
   public Boolean spr_u00A7_/* $VF was: spr§ */() {
      sprvzm sprvzm = this.spr_u2031_.spr_u232E__u2504_/* $VF was: spr⌮┄ */("[Content_Types].xml");
      spreen spreen = null;

      try {
         spreen = this.spr_u2031_.spr_u252C__u2504_/* $VF was: spr┬┄ */(sprvzm);
      } catch (Exception exception1) {
         exception1.printStackTrace();
      }

      spridja spridja = new spridja(spreen);
      String a = spridja.spr_u232C__u2590_/* $VF was: spr⌬▐ */();
      spridja.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
      sprywq sprywq = new sprywq();
      sprywq.spr_u224B__u253B_/* $VF was: spr≋┻ */(a);
      sprqwq ax;
      if ((ax = sprywq.spr_u252F__u253B_/* $VF was: spr┯┻ */()) != null) {
         Iterator iterator = ax.spr_u25CF__u253A_/* $VF was: spr●┺ */().iterator();

         while (iterator.hasNext()) {
            sprkgr axx;
            if (sprglca.spr_u2518__u2157_/* $VF was: spr┘⅗ */(axx = (sprkgr)iterator.next(), "ContentType")
               .endsWith(sprjth.spr_u2156__u201C_/* $VF was: spr⅖“ */("oDlD\u007fLg\u0000xDlCjY~_n\u0000s@g^bJeL\u007fXyH UfA"))) {
               X509CertImpl[] ax509certimpl1 = new X509CertImpl[1];
               boolean flag = true;
               X509CertImpl[] ax509certimpl = ax509certimpl1;
               Boolean obool = true;
               String axxx;
               if ((axxx = this.spr_u2154__u2157_/* $VF was: spr⅔⅗ */(sprglca.spr_u2518__u2157_/* $VF was: spr┘⅗ */(axx, "PartName"))) != null) {
                  if (!this.spr_u2586__u2157_/* $VF was: spr▆⅗ */(axxx, ax509certimpl)) {
                     obool = false;
                  }

                  String[] astring1 = new String[1];
                  flag = true;
                  astring1[0] = "";
                  String[] astring = astring1;
                  sprgtja[] asprgtja1 = new sprgtja[1];
                  flag = true;
                  asprgtja1[0] = sprgtja.spr_u250E__u2523_/* $VF was: spr┎┣ */();
                  sprgtja[] asprgtja = asprgtja1;

                  try {
                     if (!this.spr_u2447__u2157_/* $VF was: spr⑇⅗ */(axxx, astring, asprgtja)) {
                        obool = false;
                     }
                  } catch (Exception exception) {
                     obool = false;
                  }

                  sprppca sprppca = new sprppca(ax509certimpl[0], null, astring[0], sprgtja.spr_u2503__u2440__uFEFF__u2014_/* $VF was: spr┃⑀﻿— */(asprgtja[0]), obool);
                  this.spr_u2524__u2157_/* $VF was: spr┤⅗ */().spr_u2031_.add(sprppca);
               }
            }
         }
      }

      this.spr_u2031_ = null;
      return true;
   }

   @Override
   public Boolean spr_u2326__u2157_/* $VF was: spr⌦⅗ */(sprkgr sprkgr) {
      Iterator iterator = sprkgr.spr_u25CF__u253A_/* $VF was: spr●┺ */().iterator();

      while (iterator.hasNext()) {
         sprqwq a;
         if ((a = (sprqwq)iterator.next()).spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */().equals(sprigk.spr_u2156__u201C_/* $VF was: spr⅖“ */(".z\u001az\u000ez\u0012|\u0019"))
            && !sprglca.spr_u2518__u2157_/* $VF was: spr┘⅗ */(a, sprjth.spr_u2156__u201C_/* $VF was: spr⅖“ */("xYd"))
               .endsWith(sprigk.spr_u2156__u201C_/* $VF was: spr⅖“ */("1\u000ez\u0010~\bv\u0013q\u000fw\u0015o\u000f4\u0004r\u0010"))) {
            try {
               if (!this.spr_u2339__u2158_/* $VF was: spr⌹⅘ */(
                  sprdkca.spr_u257E__u2157_/* $VF was: spr╾⅗ */(
                     this.spr_u2505__u2158_/* $VF was: spr┅⅘ */(a.spr_u251B__u253B_/* $VF was: spr┛┻ */(sprjth.spr_u2156__u201C_/* $VF was: spr⅖“ */("xYd"))), this.spr_u201D_
                  ),
                  sprpkja.spr_u2550__u2444__uFEFF__u2014_/* $VF was: spr═⑄﻿— */(
                     a.spr_u2243__u253B_/* $VF was: spr≃┻ */(sprigk.spr_u2156__u201C_/* $VF was: spr⅖“ */("8v\u001bz\u000fk*~\u0010j\u0019")).spr_u201D__u253B_/* $VF was: spr”┻ */()
                  )
               )) {
                  return false;
               }
            } catch (Exception exception) {
            }
         }
      }

      return true;
   }

   public sprbrca(sprhdn sprhdn) {
      this.spr_u2031_ = sprhdn;
      this.spr_u00A7_/* $VF was: spr§ */();
   }

   private java.lang.String spr_u2154__u2157_(java.lang.String arg0) {
      char recoveredValue0 = ((java.lang.String)(arg0)).charAt((int)(0));
      if (recoveredValue0 != 47) {
         int recoveredValue1 = 0;
         int recoveredValue2 = ((java.lang.String)(arg0)).indexOf((int)(63));
         int recoveredValue3 = recoveredValue2;
         if (recoveredValue2 != -1) {
            int recoveredValue4 = (recoveredValue3 - recoveredValue1);
            int recoveredValue5 = recoveredValue4;
            com.spire.presentation.packages.sprhdn recoveredValue6 = ((com.spire.presentation.packages.sprbrca)(this)).spr_u2031_;
            int recoveredValue7 = (recoveredValue1 + recoveredValue5);
            java.lang.String recoveredValue8 = ((java.lang.String)(arg0)).substring((int)(recoveredValue1), (int)(recoveredValue7));
            com.spire.presentation.packages.sprvzm recoveredValue9 = ((com.spire.presentation.packages.sprhdn)(recoveredValue6)).spr_u232E__u2504_((java.lang.String)(recoveredValue8));
            com.spire.presentation.packages.sprvzm recoveredValue10 = recoveredValue9;
            if (!(recoveredValue9 != null)) {
               return (java.lang.String)(null);
            }
            java.lang.Object recoveredValue11 = null;
            java.lang.Object recoveredValue12 = (java.lang.Object)((java.lang.Object)(recoveredValue11));
            com.spire.presentation.packages.spridja recoveredValue24;
            tryExitrecoveredValue13: {
      try {
               com.spire.presentation.packages.spridja recoveredValue17 = new com.spire.presentation.packages.spridja((com.spire.presentation.packages.spreen)((((com.spire.presentation.packages.sprhdn)((((com.spire.presentation.packages.sprbrca)(this)).spr_u2031_))).spr_u252C__u2504_((com.spire.presentation.packages.sprvzm)(recoveredValue10)))));
               com.spire.presentation.packages.spridja recoveredValue18 = recoveredValue17;
               recoveredValue12 = (java.lang.Object)(recoveredValue18);
               recoveredValue24 = (com.spire.presentation.packages.spridja)(recoveredValue18);
               break tryExitrecoveredValue13;
            } catch (java.lang.Exception recoveredValue20) {
               java.lang.Object recoveredValue21 = recoveredValue12;
               ((java.lang.Exception)(recoveredValue20)).printStackTrace();
               java.lang.String recoveredValue22 = ((com.spire.presentation.packages.spridja)(recoveredValue21)).spr_u232C__u2590_();
               java.lang.String recoveredValue23 = recoveredValue22;
               ((com.spire.presentation.packages.spridja)(recoveredValue21)).spr_u222C__uFEFF__u2014_();
               return (java.lang.String)(recoveredValue22);
            }
            }
            java.lang.String recoveredValue25 = ((com.spire.presentation.packages.spridja)(recoveredValue24)).spr_u232C__u2590_();
            java.lang.String recoveredValue26 = recoveredValue25;
            ((com.spire.presentation.packages.spridja)(recoveredValue24)).spr_u222C__uFEFF__u2014_();
            return (java.lang.String)(recoveredValue25);
         } else {
            int recoveredValue27 = ((java.lang.String)(arg0)).length();
            int recoveredValue28 = (recoveredValue27 - recoveredValue1);
            int recoveredValue29 = recoveredValue28;
            com.spire.presentation.packages.sprhdn recoveredValue30 = ((com.spire.presentation.packages.sprbrca)(this)).spr_u2031_;
            int recoveredValue31 = (recoveredValue1 + recoveredValue29);
            java.lang.String recoveredValue32 = ((java.lang.String)(arg0)).substring((int)(recoveredValue1), (int)(recoveredValue31));
            com.spire.presentation.packages.sprvzm recoveredValue33 = ((com.spire.presentation.packages.sprhdn)(recoveredValue30)).spr_u232E__u2504_((java.lang.String)(recoveredValue32));
            com.spire.presentation.packages.sprvzm recoveredValue34 = recoveredValue33;
            if (!(recoveredValue33 != null)) {
               return (java.lang.String)(null);
            }
            java.lang.Object recoveredValue35 = null;
            java.lang.Object recoveredValue36 = (java.lang.Object)((java.lang.Object)(recoveredValue35));
            com.spire.presentation.packages.spridja recoveredValue48;
            tryExitrecoveredValue37: {
      try {
               com.spire.presentation.packages.spridja recoveredValue41 = new com.spire.presentation.packages.spridja((com.spire.presentation.packages.spreen)((((com.spire.presentation.packages.sprhdn)((((com.spire.presentation.packages.sprbrca)(this)).spr_u2031_))).spr_u252C__u2504_((com.spire.presentation.packages.sprvzm)(recoveredValue34)))));
               com.spire.presentation.packages.spridja recoveredValue42 = recoveredValue41;
               recoveredValue36 = (java.lang.Object)(recoveredValue42);
               recoveredValue48 = (com.spire.presentation.packages.spridja)(recoveredValue42);
               break tryExitrecoveredValue37;
            } catch (java.lang.Exception recoveredValue44) {
               java.lang.Object recoveredValue45 = recoveredValue36;
               ((java.lang.Exception)(recoveredValue44)).printStackTrace();
               java.lang.String recoveredValue46 = ((com.spire.presentation.packages.spridja)(recoveredValue45)).spr_u232C__u2590_();
               java.lang.String recoveredValue47 = recoveredValue46;
               ((com.spire.presentation.packages.spridja)(recoveredValue45)).spr_u222C__uFEFF__u2014_();
               return (java.lang.String)(recoveredValue46);
            }
            }
            java.lang.String recoveredValue49 = ((com.spire.presentation.packages.spridja)(recoveredValue48)).spr_u232C__u2590_();
            java.lang.String recoveredValue50 = recoveredValue49;
            ((com.spire.presentation.packages.spridja)(recoveredValue48)).spr_u222C__uFEFF__u2014_();
            return (java.lang.String)(recoveredValue49);
         }
      } else {
         int recoveredValue51 = 1;
         int recoveredValue52 = ((java.lang.String)(arg0)).indexOf((int)(63));
         int recoveredValue53 = recoveredValue52;
         if (recoveredValue52 != -1) {
            int recoveredValue54 = (recoveredValue53 - recoveredValue51);
            int recoveredValue55 = recoveredValue54;
            com.spire.presentation.packages.sprhdn recoveredValue56 = ((com.spire.presentation.packages.sprbrca)(this)).spr_u2031_;
            int recoveredValue57 = (recoveredValue51 + recoveredValue55);
            java.lang.String recoveredValue58 = ((java.lang.String)(arg0)).substring((int)(recoveredValue51), (int)(recoveredValue57));
            com.spire.presentation.packages.sprvzm recoveredValue59 = ((com.spire.presentation.packages.sprhdn)(recoveredValue56)).spr_u232E__u2504_((java.lang.String)(recoveredValue58));
            com.spire.presentation.packages.sprvzm recoveredValue60 = recoveredValue59;
            if (!(recoveredValue59 != null)) {
               return (java.lang.String)(null);
            }
            java.lang.Object recoveredValue61 = null;
            java.lang.Object recoveredValue62 = (java.lang.Object)((java.lang.Object)(recoveredValue61));
            com.spire.presentation.packages.spridja recoveredValue74;
            tryExitrecoveredValue63: {
      try {
               com.spire.presentation.packages.spridja recoveredValue67 = new com.spire.presentation.packages.spridja((com.spire.presentation.packages.spreen)((((com.spire.presentation.packages.sprhdn)((((com.spire.presentation.packages.sprbrca)(this)).spr_u2031_))).spr_u252C__u2504_((com.spire.presentation.packages.sprvzm)(recoveredValue60)))));
               com.spire.presentation.packages.spridja recoveredValue68 = recoveredValue67;
               recoveredValue62 = (java.lang.Object)(recoveredValue68);
               recoveredValue74 = (com.spire.presentation.packages.spridja)(recoveredValue68);
               break tryExitrecoveredValue63;
            } catch (java.lang.Exception recoveredValue70) {
               java.lang.Object recoveredValue71 = recoveredValue62;
               ((java.lang.Exception)(recoveredValue70)).printStackTrace();
               java.lang.String recoveredValue72 = ((com.spire.presentation.packages.spridja)(recoveredValue71)).spr_u232C__u2590_();
               java.lang.String recoveredValue73 = recoveredValue72;
               ((com.spire.presentation.packages.spridja)(recoveredValue71)).spr_u222C__uFEFF__u2014_();
               return (java.lang.String)(recoveredValue72);
            }
            }
            java.lang.String recoveredValue75 = ((com.spire.presentation.packages.spridja)(recoveredValue74)).spr_u232C__u2590_();
            java.lang.String recoveredValue76 = recoveredValue75;
            ((com.spire.presentation.packages.spridja)(recoveredValue74)).spr_u222C__uFEFF__u2014_();
            return (java.lang.String)(recoveredValue75);
         } else {
            int recoveredValue77 = ((java.lang.String)(arg0)).length();
            int recoveredValue78 = (recoveredValue77 - recoveredValue51);
            int recoveredValue79 = recoveredValue78;
            com.spire.presentation.packages.sprhdn recoveredValue80 = ((com.spire.presentation.packages.sprbrca)(this)).spr_u2031_;
            int recoveredValue81 = (recoveredValue51 + recoveredValue79);
            java.lang.String recoveredValue82 = ((java.lang.String)(arg0)).substring((int)(recoveredValue51), (int)(recoveredValue81));
            com.spire.presentation.packages.sprvzm recoveredValue83 = ((com.spire.presentation.packages.sprhdn)(recoveredValue80)).spr_u232E__u2504_((java.lang.String)(recoveredValue82));
            com.spire.presentation.packages.sprvzm recoveredValue84 = recoveredValue83;
            if (!(recoveredValue83 != null)) {
               return (java.lang.String)(null);
            }
            java.lang.Object recoveredValue85 = null;
            java.lang.Object recoveredValue86 = (java.lang.Object)((java.lang.Object)(recoveredValue85));
            com.spire.presentation.packages.spridja recoveredValue98;
            tryExitrecoveredValue87: {
      try {
               com.spire.presentation.packages.spridja recoveredValue91 = new com.spire.presentation.packages.spridja((com.spire.presentation.packages.spreen)((((com.spire.presentation.packages.sprhdn)((((com.spire.presentation.packages.sprbrca)(this)).spr_u2031_))).spr_u252C__u2504_((com.spire.presentation.packages.sprvzm)(recoveredValue84)))));
               com.spire.presentation.packages.spridja recoveredValue92 = recoveredValue91;
               recoveredValue86 = (java.lang.Object)(recoveredValue92);
               recoveredValue98 = (com.spire.presentation.packages.spridja)(recoveredValue92);
               break tryExitrecoveredValue87;
            } catch (java.lang.Exception recoveredValue94) {
               java.lang.Object recoveredValue95 = recoveredValue86;
               ((java.lang.Exception)(recoveredValue94)).printStackTrace();
               java.lang.String recoveredValue96 = ((com.spire.presentation.packages.spridja)(recoveredValue95)).spr_u232C__u2590_();
               java.lang.String recoveredValue97 = recoveredValue96;
               ((com.spire.presentation.packages.spridja)(recoveredValue95)).spr_u222C__uFEFF__u2014_();
               return (java.lang.String)(recoveredValue96);
            }
            }
            java.lang.String recoveredValue99 = ((com.spire.presentation.packages.spridja)(recoveredValue98)).spr_u232C__u2590_();
            java.lang.String recoveredValue100 = recoveredValue99;
            ((com.spire.presentation.packages.spridja)(recoveredValue98)).spr_u222C__uFEFF__u2014_();
            return (java.lang.String)(recoveredValue99);
         }
      }
   }

   private byte[] spr_u2505__u2158_(java.lang.String arg0) {
      char recoveredValue0 = ((java.lang.String)(arg0)).charAt((int)(0));
      if (recoveredValue0 != 47) {
         int recoveredValue1 = 0;
         int recoveredValue2 = ((java.lang.String)(arg0)).indexOf((int)(63));
         int recoveredValue3 = recoveredValue2;
         if (recoveredValue2 != -1) {
            int recoveredValue4 = (recoveredValue3 - recoveredValue1);
            int recoveredValue5 = recoveredValue4;
            com.spire.presentation.packages.sprhdn recoveredValue6 = ((com.spire.presentation.packages.sprbrca)(this)).spr_u2031_;
            int recoveredValue7 = (recoveredValue1 + recoveredValue5);
            java.lang.String recoveredValue8 = ((java.lang.String)(arg0)).substring((int)(recoveredValue1), (int)(recoveredValue7));
            com.spire.presentation.packages.sprvzm recoveredValue9 = ((com.spire.presentation.packages.sprhdn)(recoveredValue6)).spr_u232E__u2504_((java.lang.String)(recoveredValue8));
            com.spire.presentation.packages.sprvzm recoveredValue10 = recoveredValue9;
            java.lang.Object recoveredValue11 = null;
            java.lang.Object recoveredValue12 = (java.lang.Object)((java.lang.Object)(recoveredValue11));
            com.spire.presentation.packages.spreen recoveredValue26;
            tryExitrecoveredValue13: {
      try {
               com.spire.presentation.packages.sprhdn recoveredValue14 = ((com.spire.presentation.packages.sprbrca)(this)).spr_u2031_;
               com.spire.presentation.packages.spreen recoveredValue15 = ((com.spire.presentation.packages.sprhdn)(recoveredValue14)).spr_u252C__u2504_((com.spire.presentation.packages.sprvzm)(recoveredValue10));
               com.spire.presentation.packages.spreen recoveredValue16 = recoveredValue15;
               recoveredValue12 = (java.lang.Object)(recoveredValue16);
               recoveredValue26 = (com.spire.presentation.packages.spreen)(recoveredValue16);
               break tryExitrecoveredValue13;
            } catch (java.lang.Exception recoveredValue18) {
               java.lang.Object recoveredValue19 = recoveredValue12;
               ((java.lang.Exception)(recoveredValue18)).printStackTrace();
               long recoveredValue20 = ((com.spire.presentation.packages.sprvzm)(recoveredValue10)).spr_u2546__u2504_();
               int recoveredValue21 = (int)(recoveredValue20);
               byte[] recoveredValue22 = new byte[recoveredValue21];
               byte[] recoveredValue23 = recoveredValue22;
               int recoveredValue24 = recoveredValue23.length;
               int recoveredValue25 = ((com.spire.presentation.packages.spreen)(recoveredValue19)).spr_u2586__u00AC_((byte[])(recoveredValue23), (int)(0), (int)(recoveredValue24));
               ((com.spire.presentation.packages.spreen)(recoveredValue19)).spr_u222C__uFEFF__u2014_();
               return (byte[])(recoveredValue23);
            }
            }
            long recoveredValue27 = ((com.spire.presentation.packages.sprvzm)(recoveredValue10)).spr_u2546__u2504_();
            int recoveredValue28 = (int)(recoveredValue27);
            byte[] recoveredValue29 = new byte[recoveredValue28];
            byte[] recoveredValue30 = recoveredValue29;
            int recoveredValue31 = recoveredValue30.length;
            int recoveredValue32 = ((com.spire.presentation.packages.spreen)(recoveredValue26)).spr_u2586__u00AC_((byte[])(recoveredValue30), (int)(0), (int)(recoveredValue31));
            ((com.spire.presentation.packages.spreen)(recoveredValue26)).spr_u222C__uFEFF__u2014_();
            return (byte[])(recoveredValue30);
         } else {
            int recoveredValue33 = ((java.lang.String)(arg0)).length();
            int recoveredValue34 = (recoveredValue33 - recoveredValue1);
            int recoveredValue35 = recoveredValue34;
            com.spire.presentation.packages.sprhdn recoveredValue36 = ((com.spire.presentation.packages.sprbrca)(this)).spr_u2031_;
            int recoveredValue37 = (recoveredValue1 + recoveredValue35);
            java.lang.String recoveredValue38 = ((java.lang.String)(arg0)).substring((int)(recoveredValue1), (int)(recoveredValue37));
            com.spire.presentation.packages.sprvzm recoveredValue39 = ((com.spire.presentation.packages.sprhdn)(recoveredValue36)).spr_u232E__u2504_((java.lang.String)(recoveredValue38));
            com.spire.presentation.packages.sprvzm recoveredValue40 = recoveredValue39;
            java.lang.Object recoveredValue41 = null;
            java.lang.Object recoveredValue42 = (java.lang.Object)((java.lang.Object)(recoveredValue41));
            com.spire.presentation.packages.spreen recoveredValue56;
            tryExitrecoveredValue43: {
      try {
               com.spire.presentation.packages.sprhdn recoveredValue44 = ((com.spire.presentation.packages.sprbrca)(this)).spr_u2031_;
               com.spire.presentation.packages.spreen recoveredValue45 = ((com.spire.presentation.packages.sprhdn)(recoveredValue44)).spr_u252C__u2504_((com.spire.presentation.packages.sprvzm)(recoveredValue40));
               com.spire.presentation.packages.spreen recoveredValue46 = recoveredValue45;
               recoveredValue42 = (java.lang.Object)(recoveredValue46);
               recoveredValue56 = (com.spire.presentation.packages.spreen)(recoveredValue46);
               break tryExitrecoveredValue43;
            } catch (java.lang.Exception recoveredValue48) {
               java.lang.Object recoveredValue49 = recoveredValue42;
               ((java.lang.Exception)(recoveredValue48)).printStackTrace();
               long recoveredValue50 = ((com.spire.presentation.packages.sprvzm)(recoveredValue40)).spr_u2546__u2504_();
               int recoveredValue51 = (int)(recoveredValue50);
               byte[] recoveredValue52 = new byte[recoveredValue51];
               byte[] recoveredValue53 = recoveredValue52;
               int recoveredValue54 = recoveredValue53.length;
               int recoveredValue55 = ((com.spire.presentation.packages.spreen)(recoveredValue49)).spr_u2586__u00AC_((byte[])(recoveredValue53), (int)(0), (int)(recoveredValue54));
               ((com.spire.presentation.packages.spreen)(recoveredValue49)).spr_u222C__uFEFF__u2014_();
               return (byte[])(recoveredValue53);
            }
            }
            long recoveredValue57 = ((com.spire.presentation.packages.sprvzm)(recoveredValue40)).spr_u2546__u2504_();
            int recoveredValue58 = (int)(recoveredValue57);
            byte[] recoveredValue59 = new byte[recoveredValue58];
            byte[] recoveredValue60 = recoveredValue59;
            int recoveredValue61 = recoveredValue60.length;
            int recoveredValue62 = ((com.spire.presentation.packages.spreen)(recoveredValue56)).spr_u2586__u00AC_((byte[])(recoveredValue60), (int)(0), (int)(recoveredValue61));
            ((com.spire.presentation.packages.spreen)(recoveredValue56)).spr_u222C__uFEFF__u2014_();
            return (byte[])(recoveredValue60);
         }
      } else {
         int recoveredValue63 = 1;
         int recoveredValue64 = ((java.lang.String)(arg0)).indexOf((int)(63));
         int recoveredValue65 = recoveredValue64;
         if (recoveredValue64 != -1) {
            int recoveredValue66 = (recoveredValue65 - recoveredValue63);
            int recoveredValue67 = recoveredValue66;
            com.spire.presentation.packages.sprhdn recoveredValue68 = ((com.spire.presentation.packages.sprbrca)(this)).spr_u2031_;
            int recoveredValue69 = (recoveredValue63 + recoveredValue67);
            java.lang.String recoveredValue70 = ((java.lang.String)(arg0)).substring((int)(recoveredValue63), (int)(recoveredValue69));
            com.spire.presentation.packages.sprvzm recoveredValue71 = ((com.spire.presentation.packages.sprhdn)(recoveredValue68)).spr_u232E__u2504_((java.lang.String)(recoveredValue70));
            com.spire.presentation.packages.sprvzm recoveredValue72 = recoveredValue71;
            java.lang.Object recoveredValue73 = null;
            java.lang.Object recoveredValue74 = (java.lang.Object)((java.lang.Object)(recoveredValue73));
            com.spire.presentation.packages.spreen recoveredValue88;
            tryExitrecoveredValue75: {
      try {
               com.spire.presentation.packages.sprhdn recoveredValue76 = ((com.spire.presentation.packages.sprbrca)(this)).spr_u2031_;
               com.spire.presentation.packages.spreen recoveredValue77 = ((com.spire.presentation.packages.sprhdn)(recoveredValue76)).spr_u252C__u2504_((com.spire.presentation.packages.sprvzm)(recoveredValue72));
               com.spire.presentation.packages.spreen recoveredValue78 = recoveredValue77;
               recoveredValue74 = (java.lang.Object)(recoveredValue78);
               recoveredValue88 = (com.spire.presentation.packages.spreen)(recoveredValue78);
               break tryExitrecoveredValue75;
            } catch (java.lang.Exception recoveredValue80) {
               java.lang.Object recoveredValue81 = recoveredValue74;
               ((java.lang.Exception)(recoveredValue80)).printStackTrace();
               long recoveredValue82 = ((com.spire.presentation.packages.sprvzm)(recoveredValue72)).spr_u2546__u2504_();
               int recoveredValue83 = (int)(recoveredValue82);
               byte[] recoveredValue84 = new byte[recoveredValue83];
               byte[] recoveredValue85 = recoveredValue84;
               int recoveredValue86 = recoveredValue85.length;
               int recoveredValue87 = ((com.spire.presentation.packages.spreen)(recoveredValue81)).spr_u2586__u00AC_((byte[])(recoveredValue85), (int)(0), (int)(recoveredValue86));
               ((com.spire.presentation.packages.spreen)(recoveredValue81)).spr_u222C__uFEFF__u2014_();
               return (byte[])(recoveredValue85);
            }
            }
            long recoveredValue89 = ((com.spire.presentation.packages.sprvzm)(recoveredValue72)).spr_u2546__u2504_();
            int recoveredValue90 = (int)(recoveredValue89);
            byte[] recoveredValue91 = new byte[recoveredValue90];
            byte[] recoveredValue92 = recoveredValue91;
            int recoveredValue93 = recoveredValue92.length;
            int recoveredValue94 = ((com.spire.presentation.packages.spreen)(recoveredValue88)).spr_u2586__u00AC_((byte[])(recoveredValue92), (int)(0), (int)(recoveredValue93));
            ((com.spire.presentation.packages.spreen)(recoveredValue88)).spr_u222C__uFEFF__u2014_();
            return (byte[])(recoveredValue92);
         } else {
            int recoveredValue95 = ((java.lang.String)(arg0)).length();
            int recoveredValue96 = (recoveredValue95 - recoveredValue63);
            int recoveredValue97 = recoveredValue96;
            com.spire.presentation.packages.sprhdn recoveredValue98 = ((com.spire.presentation.packages.sprbrca)(this)).spr_u2031_;
            int recoveredValue99 = (recoveredValue63 + recoveredValue97);
            java.lang.String recoveredValue100 = ((java.lang.String)(arg0)).substring((int)(recoveredValue63), (int)(recoveredValue99));
            com.spire.presentation.packages.sprvzm recoveredValue101 = ((com.spire.presentation.packages.sprhdn)(recoveredValue98)).spr_u232E__u2504_((java.lang.String)(recoveredValue100));
            com.spire.presentation.packages.sprvzm recoveredValue102 = recoveredValue101;
            java.lang.Object recoveredValue103 = null;
            java.lang.Object recoveredValue104 = (java.lang.Object)((java.lang.Object)(recoveredValue103));
            com.spire.presentation.packages.spreen recoveredValue118;
            tryExitrecoveredValue105: {
      try {
               com.spire.presentation.packages.sprhdn recoveredValue106 = ((com.spire.presentation.packages.sprbrca)(this)).spr_u2031_;
               com.spire.presentation.packages.spreen recoveredValue107 = ((com.spire.presentation.packages.sprhdn)(recoveredValue106)).spr_u252C__u2504_((com.spire.presentation.packages.sprvzm)(recoveredValue102));
               com.spire.presentation.packages.spreen recoveredValue108 = recoveredValue107;
               recoveredValue104 = (java.lang.Object)(recoveredValue108);
               recoveredValue118 = (com.spire.presentation.packages.spreen)(recoveredValue108);
               break tryExitrecoveredValue105;
            } catch (java.lang.Exception recoveredValue110) {
               java.lang.Object recoveredValue111 = recoveredValue104;
               ((java.lang.Exception)(recoveredValue110)).printStackTrace();
               long recoveredValue112 = ((com.spire.presentation.packages.sprvzm)(recoveredValue102)).spr_u2546__u2504_();
               int recoveredValue113 = (int)(recoveredValue112);
               byte[] recoveredValue114 = new byte[recoveredValue113];
               byte[] recoveredValue115 = recoveredValue114;
               int recoveredValue116 = recoveredValue115.length;
               int recoveredValue117 = ((com.spire.presentation.packages.spreen)(recoveredValue111)).spr_u2586__u00AC_((byte[])(recoveredValue115), (int)(0), (int)(recoveredValue116));
               ((com.spire.presentation.packages.spreen)(recoveredValue111)).spr_u222C__uFEFF__u2014_();
               return (byte[])(recoveredValue115);
            }
            }
            long recoveredValue119 = ((com.spire.presentation.packages.sprvzm)(recoveredValue102)).spr_u2546__u2504_();
            int recoveredValue120 = (int)(recoveredValue119);
            byte[] recoveredValue121 = new byte[recoveredValue120];
            byte[] recoveredValue122 = recoveredValue121;
            int recoveredValue123 = recoveredValue122.length;
            int recoveredValue124 = ((com.spire.presentation.packages.spreen)(recoveredValue118)).spr_u2586__u00AC_((byte[])(recoveredValue122), (int)(0), (int)(recoveredValue123));
            ((com.spire.presentation.packages.spreen)(recoveredValue118)).spr_u222C__uFEFF__u2014_();
            return (byte[])(recoveredValue122);
         }
      }
   }
}
