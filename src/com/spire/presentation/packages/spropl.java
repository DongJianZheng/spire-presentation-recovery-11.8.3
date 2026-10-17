package com.spire.presentation.packages;

import java.security.Key;
import java.security.PrivateKey;
import java.security.Provider;
import javax.crypto.Cipher;

public class spropl implements sprax {
   private PrivateKey spr_u2026_;
   private Provider spr_u203C_;
   private sprpvl spr_u201D_ = new sprpvl(new sprrul());
   private String spr_u2031_;

   @Override
   public com.spire.presentation.packages.sprfj spr_u21A1__u00AC_(com.spire.presentation.packages.sprddm arg0, com.spire.presentation.packages.sprddm arg1, byte[] arg2) throws com.spire.presentation.packages.sprcsl {
      java.security.Key recoveredValue0 = this.spr_u2519__u246B_((com.spire.presentation.packages.sprddm)(arg0), (com.spire.presentation.packages.sprddm)(arg1), (byte[])(arg2));
      java.security.Key recoveredValue1 = recoveredValue0;
      com.spire.presentation.packages.sprpvl recoveredValue2 = this.spr_u201D_;
      javax.crypto.Cipher recoveredValue3 = ((com.spire.presentation.packages.sprpvl)(recoveredValue2)).spr_u2553__u246B_((java.security.Key)(recoveredValue1), (com.spire.presentation.packages.sprddm)(arg1));
      javax.crypto.Cipher recoveredValue4 = recoveredValue3;
      com.spire.presentation.packages.sprmyl recoveredValue6 = new com.spire.presentation.packages.sprmyl((com.spire.presentation.packages.spropl)(this), (com.spire.presentation.packages.sprddm)(arg1), (javax.crypto.Cipher)(recoveredValue4));
      return (com.spire.presentation.packages.sprfj)(recoveredValue6);
   }

   public spropl spr_u3180__u2042_/* $VF was: sprㆀ⁂ */(Provider provider) {
      this.spr_u201D_ = new sprpvl(new sprkhi(provider));
      this.spr_u203C_ = provider;
      this.spr_u2031_ = null;
      return this;
   }

   public spropl spr_u253B__u2042_/* $VF was: spr┻⁂ */(String s) {
      this.spr_u201D_ = new sprpvl(new sprxil(s));
      this.spr_u203C_ = null;
      this.spr_u2031_ = s;
      return this;
   }

   public spropl(PrivateKey privatekey) {
      this.spr_u203C_ = null;
      this.spr_u2031_ = null;
      this.spr_u2026_ = privatekey;
   }

   private java.security.Key spr_u2519__u246B_(com.spire.presentation.packages.sprddm arg0, com.spire.presentation.packages.sprddm arg1, byte[] arg2) throws com.spire.presentation.packages.sprcsl {
      try {
         com.spire.presentation.packages.sprajg recoveredValue2 = new com.spire.presentation.packages.sprajg((com.spire.presentation.packages.sprddm)(arg0), (java.security.PrivateKey)((((com.spire.presentation.packages.spropl)(this)).spr_u2026_)));
         com.spire.presentation.packages.sprajg recoveredValue3 = recoveredValue2;
         java.security.Provider recoveredValue4 = ((com.spire.presentation.packages.spropl)(this)).spr_u203C_;
         if (recoveredValue4 == null) {
            java.lang.String recoveredValue5 = ((com.spire.presentation.packages.spropl)(this)).spr_u2031_;
            if (recoveredValue5 == null) {
               javax.crypto.spec.SecretKeySpec recoveredValue13 = new javax.crypto.spec.SecretKeySpec((byte[])(((byte[])((java.lang.Object)(((byte[])((java.lang.Object)((((com.spire.presentation.packages.sprnfg)((((com.spire.presentation.packages.sprajg)(recoveredValue3)).spr_u2326__u2013_((com.spire.presentation.packages.sprddm)(arg1), (byte[])(arg2))))).spr_u2046__u203B_())))))))), (java.lang.String)((((com.spire.presentation.packages.sprlem)((((com.spire.presentation.packages.sprddm)(arg1)).spr_u250F_()))).spr_u2539__u2018_())));
               return (java.security.Key)(recoveredValue13);
            } else {
               java.lang.String recoveredValue14 = ((com.spire.presentation.packages.spropl)(this)).spr_u2031_;
               com.spire.presentation.packages.sprajg recoveredValue15 = ((com.spire.presentation.packages.sprajg)(recoveredValue3)).spr_u253B__u2042_((java.lang.String)(recoveredValue14));
               javax.crypto.spec.SecretKeySpec recoveredValue23 = new javax.crypto.spec.SecretKeySpec((byte[])(((byte[])((java.lang.Object)(((byte[])((java.lang.Object)((((com.spire.presentation.packages.sprnfg)((((com.spire.presentation.packages.sprajg)(recoveredValue3)).spr_u2326__u2013_((com.spire.presentation.packages.sprddm)(arg1), (byte[])(arg2))))).spr_u2046__u203B_())))))))), (java.lang.String)((((com.spire.presentation.packages.sprlem)((((com.spire.presentation.packages.sprddm)(arg1)).spr_u250F_()))).spr_u2539__u2018_())));
               return (java.security.Key)(recoveredValue23);
            }
         } else {
            java.security.Provider recoveredValue24 = ((com.spire.presentation.packages.spropl)(this)).spr_u203C_;
            com.spire.presentation.packages.sprajg recoveredValue25 = ((com.spire.presentation.packages.sprajg)(recoveredValue3)).spr_u3180__u2042_((java.security.Provider)(recoveredValue24));
            java.lang.String recoveredValue26 = ((com.spire.presentation.packages.spropl)(this)).spr_u2031_;
            if (recoveredValue26 == null) {
               javax.crypto.spec.SecretKeySpec recoveredValue34 = new javax.crypto.spec.SecretKeySpec((byte[])(((byte[])((java.lang.Object)(((byte[])((java.lang.Object)((((com.spire.presentation.packages.sprnfg)((((com.spire.presentation.packages.sprajg)(recoveredValue3)).spr_u2326__u2013_((com.spire.presentation.packages.sprddm)(arg1), (byte[])(arg2))))).spr_u2046__u203B_())))))))), (java.lang.String)((((com.spire.presentation.packages.sprlem)((((com.spire.presentation.packages.sprddm)(arg1)).spr_u250F_()))).spr_u2539__u2018_())));
               return (java.security.Key)(recoveredValue34);
            } else {
               java.lang.String recoveredValue35 = ((com.spire.presentation.packages.spropl)(this)).spr_u2031_;
               com.spire.presentation.packages.sprajg recoveredValue36 = ((com.spire.presentation.packages.sprajg)(recoveredValue3)).spr_u253B__u2042_((java.lang.String)(recoveredValue35));
               javax.crypto.spec.SecretKeySpec recoveredValue44 = new javax.crypto.spec.SecretKeySpec((byte[])(((byte[])((java.lang.Object)(((byte[])((java.lang.Object)((((com.spire.presentation.packages.sprnfg)((((com.spire.presentation.packages.sprajg)(recoveredValue3)).spr_u2326__u2013_((com.spire.presentation.packages.sprddm)(arg1), (byte[])(arg2))))).spr_u2046__u203B_())))))))), (java.lang.String)((((com.spire.presentation.packages.sprlem)((((com.spire.presentation.packages.sprddm)(arg1)).spr_u250F_()))).spr_u2539__u2018_())));
               return (java.security.Key)(recoveredValue44);
            }
         }
      } catch (com.spire.presentation.packages.spryhg recoveredValue45) {
         com.spire.presentation.packages.sprcsl recoveredValue55 = new com.spire.presentation.packages.sprcsl((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.spretz.spr_u2156__u201C_((java.lang.String)(("%K7\u000e'@8O\"G*\u000e'@nC+]=O)Kt\u000e"))))))))).append((java.lang.String)((((com.spire.presentation.packages.spryhg)(recoveredValue45)).getMessage())))))).toString())), (java.lang.Throwable)(recoveredValue45));
         throw recoveredValue55;
      }
   }
}
