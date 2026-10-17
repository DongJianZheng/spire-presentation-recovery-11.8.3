package com.spire.presentation.packages;

import java.io.IOException;

public class sprvai {
   public static byte[] spr_u253C__u233E_/* $VF was: spr┼⌾ */(byte[] abyte, char[] achar, String s) throws IOException {
      sprysm sprysm = com.spire.presentation.packages.sprysm.spr_u2531__u201C_/* $VF was: spr┱“ */(abyte);
      spruom spruom;
      byte[] abyte1 = sprxgf.spr_u25D1__u2019_/* $VF was: spr◑’ */(
            sproug.spr_u2531__u201C_/* $VF was: spr┱“ */((spruom = sprysm.spr_u250B__u21C7_/* $VF was: spr┋⇇ */()).spr_uFE34__uFEFF__u2014_/* $VF was: spr︴﻿— */()).spr_u222D__u21C6_/* $VF was: spr∭⇆ */()
         )
         .spr_u2339__u201C_/* $VF was: spr⌹“ */("DER");
      spruom = new spruom(spruom.spr_u322C__u20DD__uFEFF__u2014_/* $VF was: spr㈬⃝﻿— */(), new sprfvg(abyte1));
      sprcpm sprcpm = sprysm.spr_u25A0__u21C7_/* $VF was: spr■⇇ */();

      try {
         int i = sprcpm.spr_u25A7__u2030_/* $VF was: spr▧‰ */().intValue();
         byte[] abyte2 = sproug.spr_u2531__u201C_/* $VF was: spr┱“ */(spruom.spr_uFE34__uFEFF__u2014_/* $VF was: spr︴﻿— */()).spr_u222D__u21C6_/* $VF was: spr∭⇆ */();
         byte[] abyte3 = spr_u2527__u233E_/* $VF was: spr┧⌾ */(
            sprcpm.spr_u2444_/* $VF was: spr⑄ */().spr_u203B__u21AE_/* $VF was: spr※↮ */().spr_u250F_/* $VF was: spr┏ */(), sprcpm.spr_u2501__u2031_/* $VF was: spr━‱ */(), i, achar, abyte2, s
         );
         sprddm sprddm = new sprddm(sprcpm.spr_u2444_/* $VF was: spr⑄ */().spr_u203B__u21AE_/* $VF was: spr※↮ */().spr_u250F_/* $VF was: spr┏ */(), sprpen.spr_u2031_);
         sprdim sprdim = new sprdim(sprddm, abyte3);
         sprcpm = new sprcpm(sprdim, sprcpm.spr_u2501__u2031_/* $VF was: spr━‱ */(), i);
      } catch (Exception exception) {
         throw new IOException(
            new StringBuilder()
               .insert(0, sprqpb.spr_u2156__u201C_/* $VF was: spr⅖“ */("y\u0000n\u001dnR\u007f\u001dr\u0001h\u0000i\u0011h\u001br\u0015<?]1&R"))
               .append(exception.toString())
               .toString()
         );
      }

      return new sprysm(spruom, sprcpm).spr_u2339__u201C_/* $VF was: spr⌹“ */("DER");
   }

   public static byte[] spr_u2554__u233C_/* $VF was: spr╔⌼ */(byte[] abyte) throws IOException {
      return sprysm.spr_u2531__u201C_/* $VF was: spr┱“ */(abyte).spr_u2339__u201C_/* $VF was: spr⌹“ */("DER");
   }

   private static byte[] spr_u2527__u233E_(com.spire.presentation.packages.sprlem arg0, byte[] arg1, int arg2, char[] arg3, byte[] arg4, java.lang.String arg5) throws java.lang.Exception {
      java.lang.String recoveredValue0 = ((com.spire.presentation.packages.sprlem)(arg0)).spr_u2539__u2018_();
      javax.crypto.SecretKeyFactory recoveredValue1 = javax.crypto.SecretKeyFactory.getInstance((java.lang.String)(recoveredValue0), (java.lang.String)(arg5));
      javax.crypto.SecretKeyFactory recoveredValue2 = recoveredValue1;
      javax.crypto.spec.PBEParameterSpec recoveredValue4 = new javax.crypto.spec.PBEParameterSpec((byte[])(arg1), (int)(arg2));
      javax.crypto.spec.PBEParameterSpec recoveredValue5 = recoveredValue4;
      javax.crypto.spec.PBEKeySpec recoveredValue7 = new javax.crypto.spec.PBEKeySpec((char[])(arg3));
      javax.crypto.spec.PBEKeySpec recoveredValue8 = recoveredValue7;
      javax.crypto.SecretKey recoveredValue9 = ((javax.crypto.SecretKeyFactory)(recoveredValue2)).generateSecret((java.security.spec.KeySpec)(recoveredValue8));
      javax.crypto.SecretKey recoveredValue10 = recoveredValue9;
      java.lang.String recoveredValue11 = ((com.spire.presentation.packages.sprlem)(arg0)).spr_u2539__u2018_();
      javax.crypto.Mac recoveredValue12 = javax.crypto.Mac.getInstance((java.lang.String)(recoveredValue11), (java.lang.String)(arg5));
      javax.crypto.Mac recoveredValue13 = recoveredValue12;
      ((javax.crypto.Mac)(recoveredValue13)).init((java.security.Key)(recoveredValue10), (java.security.spec.AlgorithmParameterSpec)(recoveredValue5));
      ((javax.crypto.Mac)(recoveredValue13)).update((byte[])(arg4));
      byte[] recoveredValue14 = ((javax.crypto.Mac)(recoveredValue13)).doFinal();
      return (byte[])(recoveredValue14);
   }
}
