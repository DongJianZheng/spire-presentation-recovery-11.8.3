package com.spire.presentation.packages;

import java.io.IOException;
import java.security.GeneralSecurityException;
import javax.crypto.KeyAgreement;

import java.security.InvalidKeyException;
import java.security.Key;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.Provider;
import java.security.PublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.X509EncodedKeySpec;
import java.util.HashSet;
import java.util.Set;
import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;

public abstract class sprrhl implements spruz {
   private static sprzw spr_u2019_ = new sprfhl();
   private PrivateKey spr_u00B6_;
   private sprddm spr_u201C_;
   private sprni spr_u2018_;
   private static final Set spr_u2020_ = new HashSet();
   private static sprzw spr_u2026_ = new sproil();
   private static sprzw spr_u203C_ = new sprojl();
   public sprdul spr_u201D_;
   public sprdul spr_u2031_ = new sprdul(new sprjrl());

      public java.security.Key spr_u2449__u246B_(com.spire.presentation.packages.sprlem arg0, javax.crypto.SecretKey arg1, com.spire.presentation.packages.sprlem arg2, byte[] arg3) throws com.spire.presentation.packages.sprlyl, java.security.InvalidKeyException, java.security.NoSuchAlgorithmException {
      com.spire.presentation.packages.sprdul recoveredValue0 = ((com.spire.presentation.packages.sprrhl)(this)).spr_u2031_;
      javax.crypto.Cipher recoveredValue1 = ((com.spire.presentation.packages.sprdul)(recoveredValue0)).spr_u253C__u2327_((com.spire.presentation.packages.sprlem)(arg0));
      javax.crypto.Cipher recoveredValue2 = recoveredValue1;
      ((javax.crypto.Cipher)(recoveredValue2)).init((int)(4), (java.security.Key)(arg1));
      com.spire.presentation.packages.sprdul recoveredValue3 = ((com.spire.presentation.packages.sprrhl)(this)).spr_u2031_;
      java.lang.String recoveredValue4 = ((com.spire.presentation.packages.sprdul)(recoveredValue3)).spr_u2541__u246B_((com.spire.presentation.packages.sprlem)(arg2));
      java.security.Key recoveredValue5 = ((javax.crypto.Cipher)(recoveredValue2)).unwrap((byte[])(arg3), (java.lang.String)(recoveredValue4), (int)(3));
      return (java.security.Key)(recoveredValue5);
   }


   static {
      spr_u2020_.add(sprbr.spr_u222F_);
      spr_u2020_.add(sprbr.spr_uFE3B_);
   }

   @Override
   public sprddm spr_u253F__uFEFF__u2014_/* $VF was: spr┿﻿— */() {
      if (this.spr_u201C_ == null) {
         this.spr_u201C_ = sprcom.spr_u2531__u201C_/* $VF was: spr┱“ */(this.spr_u00B6_.getEncoded()).spr_u25D1__u21C7_/* $VF was: spr◑⇇ */();
      }

      return this.spr_u201C_;
   }

   public sprrhl spr_u2440__u246B_/* $VF was: spr⑀⑫ */(sprddm sprddm) {
      this.spr_u201C_ = sprddm;
      return this;
   }

   public sprrhl(PrivateKey privatekey) {
      this.spr_u201D_ = this.spr_u2031_;
      this.spr_u2018_ = new sprlgg();
      this.spr_u201C_ = null;
      this.spr_u00B6_ = sproul.spr_u2550__u244A_/* $VF was: spr═⑊ */(privatekey);
   }

      public java.security.Key spr_u257E__u246B_(com.spire.presentation.packages.sprddm arg0, com.spire.presentation.packages.sprddm arg1, com.spire.presentation.packages.sprvhm arg2, com.spire.presentation.packages.sproug arg3, byte[] arg4) throws com.spire.presentation.packages.sprlyl {
      try {
         com.spire.presentation.packages.sprco recoveredValue0 = ((com.spire.presentation.packages.sprddm)(arg0)).spr_u25D1_();
         com.spire.presentation.packages.sprddm recoveredValue1 = com.spire.presentation.packages.sprddm.spr_u2531__u201C_((java.lang.Object)(recoveredValue0));
         com.spire.presentation.packages.sprddm recoveredValue2 = recoveredValue1;
         java.security.spec.X509EncodedKeySpec recoveredValue5 = new java.security.spec.X509EncodedKeySpec((byte[])((((com.spire.presentation.packages.sprvhm)(arg2)).spr_u2018_())));
         java.security.spec.X509EncodedKeySpec recoveredValue6 = recoveredValue5;
         com.spire.presentation.packages.sprdul recoveredValue7 = ((com.spire.presentation.packages.sprrhl)(this)).spr_u2031_;
         com.spire.presentation.packages.sprddm recoveredValue8 = ((com.spire.presentation.packages.sprvhm)(arg2)).spr_u250F_();
         com.spire.presentation.packages.sprlem recoveredValue9 = ((com.spire.presentation.packages.sprddm)(recoveredValue8)).spr_u250F_();
         java.security.KeyFactory recoveredValue10 = ((com.spire.presentation.packages.sprdul)(recoveredValue7)).spr_u2158__u246B_((com.spire.presentation.packages.sprlem)(recoveredValue9));
         java.security.PublicKey recoveredValue11 = ((java.security.KeyFactory)(recoveredValue10)).generatePublic((java.security.spec.KeySpec)(recoveredValue6));
         java.security.PublicKey recoveredValue12 = recoveredValue11;
         try {
            java.security.PrivateKey recoveredValue13 = ((com.spire.presentation.packages.sprrhl)(this)).spr_u00B6_;
            com.spire.presentation.packages.sprzw recoveredValue14 = com.spire.presentation.packages.sprrhl.spr_u2019_;
            javax.crypto.SecretKey recoveredValue15 = this.spr_u222D__u246B_((com.spire.presentation.packages.sprddm)(arg0), (com.spire.presentation.packages.sprddm)(recoveredValue2), (java.security.PublicKey)(recoveredValue12), (com.spire.presentation.packages.sproug)(arg3), (java.security.PrivateKey)(recoveredValue13), (com.spire.presentation.packages.sprzw)(recoveredValue14));
            javax.crypto.SecretKey recoveredValue16 = recoveredValue15;
            com.spire.presentation.packages.sprlem recoveredValue17 = ((com.spire.presentation.packages.sprddm)(recoveredValue2)).spr_u250F_();
            com.spire.presentation.packages.sprlem recoveredValue18 = com.spire.presentation.packages.sprqo.spr_u201C_;
            boolean recoveredValue19 = ((com.spire.presentation.packages.sprlem)(recoveredValue17)).spr_u2327__u222E_((com.spire.presentation.packages.sprxgf)(recoveredValue18));
            if ((recoveredValue19 ? 1 : 0) != 0) {
               com.spire.presentation.packages.sprymm recoveredValue20 = com.spire.presentation.packages.sprymm.spr_u2531__u201C_((java.lang.Object)(arg4));
               com.spire.presentation.packages.sprymm recoveredValue21 = recoveredValue20;
               com.spire.presentation.packages.sprco recoveredValue22 = ((com.spire.presentation.packages.sprddm)(recoveredValue2)).spr_u25D1_();
               com.spire.presentation.packages.sprekm recoveredValue23 = com.spire.presentation.packages.sprekm.spr_u2531__u201C_((java.lang.Object)(recoveredValue22));
               com.spire.presentation.packages.sprekm recoveredValue24 = recoveredValue23;
               com.spire.presentation.packages.sprdul recoveredValue25 = ((com.spire.presentation.packages.sprrhl)(this)).spr_u2031_;
               com.spire.presentation.packages.sprlem recoveredValue26 = ((com.spire.presentation.packages.sprddm)(recoveredValue2)).spr_u250F_();
               javax.crypto.Cipher recoveredValue27 = ((com.spire.presentation.packages.sprdul)(recoveredValue25)).spr_u253C__u2327_((com.spire.presentation.packages.sprlem)(recoveredValue26));
               javax.crypto.Cipher recoveredValue28 = recoveredValue27;
               com.spire.presentation.packages.sprwci recoveredValue32 = new com.spire.presentation.packages.sprwci((com.spire.presentation.packages.sprlem)((((com.spire.presentation.packages.sprekm)(recoveredValue24)).spr_u2153__u21C6_())), (byte[])((((com.spire.presentation.packages.sproug)(arg3)).spr_u222D__u21C6_())));
               ((javax.crypto.Cipher)(recoveredValue28)).init((int)(4), (java.security.Key)(recoveredValue16), (java.security.spec.AlgorithmParameterSpec)(recoveredValue32));
               byte[] recoveredValue33 = ((com.spire.presentation.packages.sprymm)(recoveredValue21)).spr_u3180__u21C6_();
               byte[] recoveredValue34 = ((com.spire.presentation.packages.sprymm)(recoveredValue21)).spr_u3028__u2500_();
               byte[] recoveredValue35 = com.spire.presentation.packages.sproze.spr_u2339__u2021_((byte[])(recoveredValue33), (byte[])(recoveredValue34));
               com.spire.presentation.packages.sprdul recoveredValue36 = ((com.spire.presentation.packages.sprrhl)(this)).spr_u2031_;
               com.spire.presentation.packages.sprlem recoveredValue37 = ((com.spire.presentation.packages.sprddm)(arg1)).spr_u250F_();
               java.lang.String recoveredValue38 = ((com.spire.presentation.packages.sprdul)(recoveredValue36)).spr_u2541__u246B_((com.spire.presentation.packages.sprlem)(recoveredValue37));
               java.security.Key recoveredValue39 = ((javax.crypto.Cipher)(recoveredValue28)).unwrap((byte[])(recoveredValue35), (java.lang.String)(recoveredValue38), (int)(3));
               return (java.security.Key)(recoveredValue39);
            } else {
               com.spire.presentation.packages.sprlem recoveredValue40 = ((com.spire.presentation.packages.sprddm)(recoveredValue2)).spr_u250F_();
               com.spire.presentation.packages.sprlem recoveredValue41 = com.spire.presentation.packages.sprqo.spr_u201D_;
               boolean recoveredValue42 = ((com.spire.presentation.packages.sprlem)(recoveredValue40)).spr_u2327__u222E_((com.spire.presentation.packages.sprxgf)(recoveredValue41));
               if (!((recoveredValue42 ? 1 : 0) == 0)) {
                  com.spire.presentation.packages.sprymm recoveredValue43 = com.spire.presentation.packages.sprymm.spr_u2531__u201C_((java.lang.Object)(arg4));
                  com.spire.presentation.packages.sprymm recoveredValue44 = recoveredValue43;
                  com.spire.presentation.packages.sprco recoveredValue45 = ((com.spire.presentation.packages.sprddm)(recoveredValue2)).spr_u25D1_();
                  com.spire.presentation.packages.sprekm recoveredValue46 = com.spire.presentation.packages.sprekm.spr_u2531__u201C_((java.lang.Object)(recoveredValue45));
                  com.spire.presentation.packages.sprekm recoveredValue47 = recoveredValue46;
                  com.spire.presentation.packages.sprdul recoveredValue48 = ((com.spire.presentation.packages.sprrhl)(this)).spr_u2031_;
                  com.spire.presentation.packages.sprlem recoveredValue49 = ((com.spire.presentation.packages.sprddm)(recoveredValue2)).spr_u250F_();
                  javax.crypto.Cipher recoveredValue50 = ((com.spire.presentation.packages.sprdul)(recoveredValue48)).spr_u253C__u2327_((com.spire.presentation.packages.sprlem)(recoveredValue49));
                  javax.crypto.Cipher recoveredValue51 = recoveredValue50;
                  com.spire.presentation.packages.sprwci recoveredValue55 = new com.spire.presentation.packages.sprwci((com.spire.presentation.packages.sprlem)((((com.spire.presentation.packages.sprekm)(recoveredValue47)).spr_u2153__u21C6_())), (byte[])((((com.spire.presentation.packages.sproug)(arg3)).spr_u222D__u21C6_())));
                  ((javax.crypto.Cipher)(recoveredValue51)).init((int)(4), (java.security.Key)(recoveredValue16), (java.security.spec.AlgorithmParameterSpec)(recoveredValue55));
                  byte[] recoveredValue56 = ((com.spire.presentation.packages.sprymm)(recoveredValue44)).spr_u3180__u21C6_();
                  byte[] recoveredValue57 = ((com.spire.presentation.packages.sprymm)(recoveredValue44)).spr_u3028__u2500_();
                  byte[] recoveredValue58 = com.spire.presentation.packages.sproze.spr_u2339__u2021_((byte[])(recoveredValue56), (byte[])(recoveredValue57));
                  com.spire.presentation.packages.sprdul recoveredValue59 = ((com.spire.presentation.packages.sprrhl)(this)).spr_u2031_;
                  com.spire.presentation.packages.sprlem recoveredValue60 = ((com.spire.presentation.packages.sprddm)(arg1)).spr_u250F_();
                  java.lang.String recoveredValue61 = ((com.spire.presentation.packages.sprdul)(recoveredValue59)).spr_u2541__u246B_((com.spire.presentation.packages.sprlem)(recoveredValue60));
                  java.security.Key recoveredValue62 = ((javax.crypto.Cipher)(recoveredValue51)).unwrap((byte[])(recoveredValue58), (java.lang.String)(recoveredValue61), (int)(3));
                  return (java.security.Key)(recoveredValue62);
               }
               com.spire.presentation.packages.sprlem recoveredValue63 = ((com.spire.presentation.packages.sprddm)(recoveredValue2)).spr_u250F_();
               com.spire.presentation.packages.sprlem recoveredValue64 = ((com.spire.presentation.packages.sprddm)(arg1)).spr_u250F_();
               java.security.Key recoveredValue65 = ((com.spire.presentation.packages.sprrhl)(this)).spr_u2449__u246B_((com.spire.presentation.packages.sprlem)(recoveredValue63), (javax.crypto.SecretKey)(recoveredValue16), (com.spire.presentation.packages.sprlem)(recoveredValue64), (byte[])(arg4));
               return (java.security.Key)(recoveredValue65);
            }
         } catch (java.security.InvalidKeyException recoveredValue66) {
            java.util.Set recoveredValue67 = com.spire.presentation.packages.sprrhl.spr_u2020_;
            com.spire.presentation.packages.sprlem recoveredValue68 = ((com.spire.presentation.packages.sprddm)(arg0)).spr_u250F_();
            boolean recoveredValue69 = ((java.util.Set)(recoveredValue67)).contains((java.lang.Object)(recoveredValue68));
            if (!((recoveredValue69 ? 1 : 0) == 0)) {
               java.security.PrivateKey recoveredValue70 = ((com.spire.presentation.packages.sprrhl)(this)).spr_u00B6_;
               com.spire.presentation.packages.sprzw recoveredValue71 = com.spire.presentation.packages.sprrhl.spr_u203C_;
               javax.crypto.SecretKey recoveredValue72 = this.spr_u222D__u246B_((com.spire.presentation.packages.sprddm)(arg0), (com.spire.presentation.packages.sprddm)(recoveredValue2), (java.security.PublicKey)(recoveredValue12), (com.spire.presentation.packages.sproug)(arg3), (java.security.PrivateKey)(recoveredValue70), (com.spire.presentation.packages.sprzw)(recoveredValue71));
               javax.crypto.SecretKey recoveredValue73 = recoveredValue72;
               com.spire.presentation.packages.sprlem recoveredValue74 = ((com.spire.presentation.packages.sprddm)(recoveredValue2)).spr_u250F_();
               com.spire.presentation.packages.sprlem recoveredValue75 = ((com.spire.presentation.packages.sprddm)(arg1)).spr_u250F_();
               java.security.Key recoveredValue76 = ((com.spire.presentation.packages.sprrhl)(this)).spr_u2449__u246B_((com.spire.presentation.packages.sprlem)(recoveredValue74), (javax.crypto.SecretKey)(recoveredValue73), (com.spire.presentation.packages.sprlem)(recoveredValue75), (byte[])(arg4));
               return (java.security.Key)(recoveredValue76);
            }
            if (!(arg3 == null)) {
               try {
                  java.security.PrivateKey recoveredValue77 = ((com.spire.presentation.packages.sprrhl)(this)).spr_u00B6_;
                  com.spire.presentation.packages.sprzw recoveredValue78 = com.spire.presentation.packages.sprrhl.spr_u2026_;
                  javax.crypto.SecretKey recoveredValue79 = this.spr_u222D__u246B_((com.spire.presentation.packages.sprddm)(arg0), (com.spire.presentation.packages.sprddm)(recoveredValue2), (java.security.PublicKey)(recoveredValue12), (com.spire.presentation.packages.sproug)(arg3), (java.security.PrivateKey)(recoveredValue77), (com.spire.presentation.packages.sprzw)(recoveredValue78));
                  javax.crypto.SecretKey recoveredValue80 = recoveredValue79;
                  com.spire.presentation.packages.sprlem recoveredValue81 = ((com.spire.presentation.packages.sprddm)(recoveredValue2)).spr_u250F_();
                  com.spire.presentation.packages.sprlem recoveredValue82 = ((com.spire.presentation.packages.sprddm)(arg1)).spr_u250F_();
                  java.security.Key recoveredValue83 = ((com.spire.presentation.packages.sprrhl)(this)).spr_u2449__u246B_((com.spire.presentation.packages.sprlem)(recoveredValue81), (javax.crypto.SecretKey)(recoveredValue80), (com.spire.presentation.packages.sprlem)(recoveredValue82), (byte[])(arg4));
                  return (java.security.Key)(recoveredValue83);
               } catch (java.security.InvalidKeyException recoveredValue84) {
                  throw recoveredValue66;
               }
            }
            throw recoveredValue66;
         }
      } catch (java.security.NoSuchAlgorithmException recoveredValue85) {
         com.spire.presentation.packages.sprlyl recoveredValue89 = new com.spire.presentation.packages.sprlyl((java.lang.String)((com.spire.presentation.packages.sprazo.spr_u2156__u201C_((java.lang.String)(("CuN3T4F}Np\u0000uLsOfI`Hy\u000e"))))), (java.lang.Exception)(recoveredValue85));
         throw recoveredValue89;
      } catch (java.security.InvalidKeyException recoveredValue90) {
         com.spire.presentation.packages.sprlyl recoveredValue94 = new com.spire.presentation.packages.sprlyl((java.lang.String)((com.spire.presentation.packages.sprzvm.spr_u2156__u201C_((java.lang.String)(("hEz\u0000jNuAoIg\u0000jN#MfSpAdE-"))))), (java.lang.Exception)(recoveredValue90));
         throw recoveredValue94;
      } catch (java.security.spec.InvalidKeySpecException recoveredValue95) {
         com.spire.presentation.packages.sprlyl recoveredValue99 = new com.spire.presentation.packages.sprlyl((java.lang.String)((com.spire.presentation.packages.sprazo.spr_u2156__u201C_((java.lang.String)(("{R}G}NuT{R4KqY4SdEw\u0000}NbAxIp\u000e"))))), (java.lang.Exception)(recoveredValue95));
         throw recoveredValue99;
      } catch (javax.crypto.NoSuchPaddingException recoveredValue100) {
         com.spire.presentation.packages.sprlyl recoveredValue104 = new com.spire.presentation.packages.sprlyl((java.lang.String)((com.spire.presentation.packages.sprzvm.spr_u2156__u201C_((java.lang.String)(("qErUjRfD#PbDgImG#NlT#SvPsOqTfD-"))))), (java.lang.Exception)(recoveredValue100));
         throw recoveredValue104;
      } catch (java.lang.Exception recoveredValue105) {
         com.spire.presentation.packages.sprlyl recoveredValue109 = new com.spire.presentation.packages.sprlyl((java.lang.String)((com.spire.presentation.packages.sprazo.spr_u2156__u201C_((java.lang.String)(("OfIsIzA`Of\u0000\u007fEm\u0000}NbAxIp\u000e"))))), (java.lang.Exception)(recoveredValue105));
         throw recoveredValue109;
      }
   }


   public sprrhl spr_u253B__u2042_/* $VF was: spr┻⁂ */(String s) {
      this.spr_u2031_ = new sprdul(new sprpfl(s));
      this.spr_u201D_ = this.spr_u2031_;
      return this;
   }

   public sprrhl spr_u252A__u21A0_/* $VF was: spr┪↠ */(Provider provider) {
      this.spr_u201D_ = sproul.spr_u2326__u21A0_/* $VF was: spr⌦↠ */(provider);
      return this;
   }

   public sprrhl spr_u253E__u21A1_/* $VF was: spr┾↡ */(String s) {
      this.spr_u201D_ = sproul.spr_u215C__u21A1_/* $VF was: spr⅜↡ */(s);
      return this;
   }

   public sprrhl spr_u3180__u2042_/* $VF was: sprㆀ⁂ */(Provider provider) {
      this.spr_u2031_ = new sprdul(new sprdhl(provider));
      this.spr_u201D_ = this.spr_u2031_;
      return this;
   }

   private SecretKey spr_u222D__u246B_(sprddm arg0, sprddm arg1, PublicKey arg2, sproug arg3, PrivateKey arg4, sprzw arg5) throws sprlyl, GeneralSecurityException, IOException {
      arg4 = sproul.spr_u2550__u244A_(arg4);
      if (sproul.spr_u258C__u246B_(arg0.spr_u250F_())) {
         sprenm var15 = sprenm.spr_u2531__u201C_(arg3.spr_u222D__u21C6_());
         sprvhm var16 = new sprvhm(this.spr_u253F__uFEFF__u2014_(), var15.spr_u2541__uFEFF__u2014_().spr_u2157_().spr_u00A7__u00AC_());
         X509EncodedKeySpec var18 = new X509EncodedKeySpec(var16.spr_u2018_());
         PublicKey var11 = this.spr_u2031_.spr_u2158__u246B_(arg0.spr_u250F_()).generatePublic(var18);
         KeyAgreement var12 = this.spr_u2031_.spr_u2554__u2327_(arg0.spr_u250F_());
         byte[] var13 = var15.spr_u3180__u222B_() != null ? var15.spr_u3180__u222B_().spr_u222D__u21C6_() : null;
         if (arg5 == spr_u203C_) {
            var13 = spr_u203C_.spr_u2500__u2013_(arg1, this.spr_u2018_.spr_u258A__u2013_(arg1), var13);
         }

         var12.init(arg4, new sprgei(arg4, var11, var13));
         var12.doPhase(arg2, true);
         return var12.generateSecret(arg1.spr_u250F_().spr_u2539__u2018_());
      } else {
         KeyAgreement var7 = this.spr_u2031_.spr_u2554__u2327_(arg0.spr_u250F_());
         sprobi var8 = null;
         KeyAgreement var10000;
         if (sproul.spr_u222E__u246B_(arg0.spr_u250F_())) {
            if (arg3 != null) {
               byte[] var9 = arg5.spr_u2500__u2013_(arg1, this.spr_u2018_.spr_u258A__u2013_(arg1), arg3.spr_u222D__u21C6_());
               var8 = new sprobi(var9);
               var10000 = var7;
            } else {
               byte[] var17 = arg5.spr_u2500__u2013_(arg1, this.spr_u2018_.spr_u258A__u2013_(arg1), (byte[])null);
               var8 = new sprobi(var17);
               var10000 = var7;
            }
         } else {
            label38: {
               if (sproul.spr_u257A__u246B_(arg0.spr_u250F_())) {
                  if (arg3 != null) {
                     var8 = new sprobi(arg3.spr_u222D__u21C6_());
                     var10000 = var7;
                     break label38;
                  }
               } else {
                  if (!sproul.spr_u3181__u2327_(arg0.spr_u250F_())) {
                     throw new sprlyl((new StringBuilder()).insert(0, sprzvm.spr_u2156__u201C_("VNhNlWm\u0000hEz\u0000bGqEfMfNw\u0000bLdOqIwHn\u001a#")).append(arg0.spr_u250F_()).toString());
                  }

                  if (arg3 != null) {
                     var8 = new sprobi(arg3.spr_u222D__u21C6_());
                     var10000 = var7;
                     break label38;
                  }
               }

               var10000 = var7;
            }
         }

         var10000.init(arg4, var8);
         var7.doPhase(arg2, true);
         return var7.generateSecret(arg1.spr_u250F_().spr_u2539__u2018_());
      }
   }
}
