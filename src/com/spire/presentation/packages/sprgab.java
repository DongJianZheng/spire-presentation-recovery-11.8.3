package com.spire.presentation.packages;

import java.io.IOException;
import java.io.Reader;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.StringTokenizer;

public class sprgab extends sprnab {
   private final Map spr_u2031_ ;

   public Object spr_u2500__uFEFF__u2014_/* $VF was: spr─﻿— */() throws IOException {
      sprpva sprpva;
      if ((sprpva = this.spr_u06E9__u203B_/* $VF was: spr۩※ */()) != null) {
         String s = sprpva.spr_u2583_/* $VF was: spr▃ */();
         if (this.spr_u2031_.containsKey(s)) {
            return ((sprea)this.spr_u2031_.get(s)).spr_u2527_/* $VF was: spr┧ */(sprpva);
         } else {
            throw new IOException(new StringBuilder().insert(0, sprccb.spr_u2156__u201C_/* $VF was: spr⅖“ */("\"k%`4j0k>v2awj5o2f#?w")).append(s).toString());
         }
      } else {
         return null;
      }
   }

   


   public sprgab(java.io.Reader arg0) {
      super((java.io.Reader)(arg0));
      java.util.HashMap recoveredValue1 = new java.util.HashMap();
      this.spr_u2031_ = recoveredValue1;
      java.util.Map recoveredValue2 = ((com.spire.presentation.packages.sprgab)(this)).spr_u2031_;
      java.lang.String recoveredValue3 = "CERTIFICATE REQUEST";
      com.spire.presentation.packages.sprieb recoveredValue5 = new com.spire.presentation.packages.sprieb((com.spire.presentation.packages.sprgab)(this), (com.spire.presentation.packages.sprbdb)(null));
      java.lang.Object recoveredValue6 = ((java.util.Map)(recoveredValue2)).put((java.lang.Object)(recoveredValue3), (java.lang.Object)(recoveredValue5));
      java.util.Map recoveredValue7 = ((com.spire.presentation.packages.sprgab)(this)).spr_u2031_;
      java.lang.String recoveredValue8 = "NEW CERTIFICATE REQUEST";
      com.spire.presentation.packages.sprieb recoveredValue10 = new com.spire.presentation.packages.sprieb((com.spire.presentation.packages.sprgab)(this), (com.spire.presentation.packages.sprbdb)(null));
      java.lang.Object recoveredValue11 = ((java.util.Map)(recoveredValue7)).put((java.lang.Object)(recoveredValue8), (java.lang.Object)(recoveredValue10));
      java.util.Map recoveredValue12 = ((com.spire.presentation.packages.sprgab)(this)).spr_u2031_;
      java.lang.String recoveredValue13 = "CERTIFICATE";
      com.spire.presentation.packages.sprbya recoveredValue15 = new com.spire.presentation.packages.sprbya((com.spire.presentation.packages.sprgab)(this), (com.spire.presentation.packages.sprbdb)(null));
      java.lang.Object recoveredValue16 = ((java.util.Map)(recoveredValue12)).put((java.lang.Object)(recoveredValue13), (java.lang.Object)(recoveredValue15));
      java.util.Map recoveredValue17 = ((com.spire.presentation.packages.sprgab)(this)).spr_u2031_;
      java.lang.String recoveredValue18 = "TRUSTED CERTIFICATE";
      com.spire.presentation.packages.sprbya recoveredValue20 = new com.spire.presentation.packages.sprbya((com.spire.presentation.packages.sprgab)(this), (com.spire.presentation.packages.sprbdb)(null));
      java.lang.Object recoveredValue21 = ((java.util.Map)(recoveredValue17)).put((java.lang.Object)(recoveredValue18), (java.lang.Object)(recoveredValue20));
      java.util.Map recoveredValue22 = ((com.spire.presentation.packages.sprgab)(this)).spr_u2031_;
      java.lang.String recoveredValue23 = "X509 CERTIFICATE";
      com.spire.presentation.packages.sprbya recoveredValue25 = new com.spire.presentation.packages.sprbya((com.spire.presentation.packages.sprgab)(this), (com.spire.presentation.packages.sprbdb)(null));
      java.lang.Object recoveredValue26 = ((java.util.Map)(recoveredValue22)).put((java.lang.Object)(recoveredValue23), (java.lang.Object)(recoveredValue25));
      java.util.Map recoveredValue27 = ((com.spire.presentation.packages.sprgab)(this)).spr_u2031_;
      java.lang.String recoveredValue28 = "X509 CRL";
      com.spire.presentation.packages.sprixa recoveredValue30 = new com.spire.presentation.packages.sprixa((com.spire.presentation.packages.sprgab)(this), (com.spire.presentation.packages.sprbdb)(null));
      java.lang.Object recoveredValue31 = ((java.util.Map)(recoveredValue27)).put((java.lang.Object)(recoveredValue28), (java.lang.Object)(recoveredValue30));
      java.util.Map recoveredValue32 = ((com.spire.presentation.packages.sprgab)(this)).spr_u2031_;
      java.lang.String recoveredValue33 = "PKCS7";
      com.spire.presentation.packages.sprmxa recoveredValue35 = new com.spire.presentation.packages.sprmxa((com.spire.presentation.packages.sprgab)(this), (com.spire.presentation.packages.sprbdb)(null));
      java.lang.Object recoveredValue36 = ((java.util.Map)(recoveredValue32)).put((java.lang.Object)(recoveredValue33), (java.lang.Object)(recoveredValue35));
      java.util.Map recoveredValue37 = ((com.spire.presentation.packages.sprgab)(this)).spr_u2031_;
      java.lang.String recoveredValue38 = "ATTRIBUTE CERTIFICATE";
      com.spire.presentation.packages.sprgya recoveredValue40 = new com.spire.presentation.packages.sprgya((com.spire.presentation.packages.sprgab)(this), (com.spire.presentation.packages.sprbdb)(null));
      java.lang.Object recoveredValue41 = ((java.util.Map)(recoveredValue37)).put((java.lang.Object)(recoveredValue38), (java.lang.Object)(recoveredValue40));
      java.util.Map recoveredValue42 = ((com.spire.presentation.packages.sprgab)(this)).spr_u2031_;
      java.lang.String recoveredValue43 = "EC PARAMETERS";
      com.spire.presentation.packages.sprpeb recoveredValue45 = new com.spire.presentation.packages.sprpeb((com.spire.presentation.packages.sprgab)(this), (com.spire.presentation.packages.sprbdb)(null));
      java.lang.Object recoveredValue46 = ((java.util.Map)(recoveredValue42)).put((java.lang.Object)(recoveredValue43), (java.lang.Object)(recoveredValue45));
      java.util.Map recoveredValue47 = ((com.spire.presentation.packages.sprgab)(this)).spr_u2031_;
      java.lang.String recoveredValue48 = "PUBLIC KEY";
      com.spire.presentation.packages.sprwcb recoveredValue50 = new com.spire.presentation.packages.sprwcb((com.spire.presentation.packages.sprgab)(this));
      java.lang.Object recoveredValue51 = ((java.util.Map)(recoveredValue47)).put((java.lang.Object)(recoveredValue48), (java.lang.Object)(recoveredValue50));
      java.util.Map recoveredValue52 = ((com.spire.presentation.packages.sprgab)(this)).spr_u2031_;
      java.lang.String recoveredValue53 = "RSA PUBLIC KEY";
      com.spire.presentation.packages.sprucb recoveredValue55 = new com.spire.presentation.packages.sprucb((com.spire.presentation.packages.sprgab)(this));
      java.lang.Object recoveredValue56 = ((java.util.Map)(recoveredValue52)).put((java.lang.Object)(recoveredValue53), (java.lang.Object)(recoveredValue55));
      java.util.Map recoveredValue57 = ((com.spire.presentation.packages.sprgab)(this)).spr_u2031_;
      java.lang.String recoveredValue58 = "RSA PRIVATE KEY";
      com.spire.presentation.packages.sprgbb recoveredValue62 = new com.spire.presentation.packages.sprgbb((com.spire.presentation.packages.sprgab)(this), (com.spire.presentation.packages.sprnb)((new com.spire.presentation.packages.sprxza((com.spire.presentation.packages.sprgab)(this), (com.spire.presentation.packages.sprbdb)(null)))));
      java.lang.Object recoveredValue63 = ((java.util.Map)(recoveredValue57)).put((java.lang.Object)(recoveredValue58), (java.lang.Object)(recoveredValue62));
      java.util.Map recoveredValue64 = ((com.spire.presentation.packages.sprgab)(this)).spr_u2031_;
      java.lang.String recoveredValue65 = "DSA PRIVATE KEY";
      com.spire.presentation.packages.sprgbb recoveredValue69 = new com.spire.presentation.packages.sprgbb((com.spire.presentation.packages.sprgab)(this), (com.spire.presentation.packages.sprnb)((new com.spire.presentation.packages.spreeb((com.spire.presentation.packages.sprgab)(this), (com.spire.presentation.packages.sprbdb)(null)))));
      java.lang.Object recoveredValue70 = ((java.util.Map)(recoveredValue64)).put((java.lang.Object)(recoveredValue65), (java.lang.Object)(recoveredValue69));
      java.util.Map recoveredValue71 = ((com.spire.presentation.packages.sprgab)(this)).spr_u2031_;
      java.lang.String recoveredValue72 = "EC PRIVATE KEY";
      com.spire.presentation.packages.sprgbb recoveredValue76 = new com.spire.presentation.packages.sprgbb((com.spire.presentation.packages.sprgab)(this), (com.spire.presentation.packages.sprnb)((new com.spire.presentation.packages.sprxfb((com.spire.presentation.packages.sprgab)(this), (com.spire.presentation.packages.sprbdb)(null)))));
      java.lang.Object recoveredValue77 = ((java.util.Map)(recoveredValue71)).put((java.lang.Object)(recoveredValue72), (java.lang.Object)(recoveredValue76));
      java.util.Map recoveredValue78 = ((com.spire.presentation.packages.sprgab)(this)).spr_u2031_;
      java.lang.String recoveredValue79 = "ENCRYPTED PRIVATE KEY";
      com.spire.presentation.packages.sprbib recoveredValue81 = new com.spire.presentation.packages.sprbib((com.spire.presentation.packages.sprgab)(this));
      java.lang.Object recoveredValue82 = ((java.util.Map)(recoveredValue78)).put((java.lang.Object)(recoveredValue79), (java.lang.Object)(recoveredValue81));
      java.util.Map recoveredValue83 = ((com.spire.presentation.packages.sprgab)(this)).spr_u2031_;
      java.lang.String recoveredValue84 = "PRIVATE KEY";
      com.spire.presentation.packages.sprmeb recoveredValue86 = new com.spire.presentation.packages.sprmeb((com.spire.presentation.packages.sprgab)(this));
      java.lang.Object recoveredValue87 = ((java.util.Map)(recoveredValue83)).put((java.lang.Object)(recoveredValue84), (java.lang.Object)(recoveredValue86));
      return;
   }
}
