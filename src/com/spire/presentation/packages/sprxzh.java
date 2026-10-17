package com.spire.presentation.packages;

import java.io.IOException;
import java.security.interfaces.ECPublicKey;
import java.security.spec.ECParameterSpec;
import java.security.spec.ECPoint;

public class sprxzh implements ECPublicKey {
   private final ECPublicKey spr_u2031_;

   @Override
   public String getFormat() {
      return this.spr_u2031_.getFormat();
   }

   @Override
   public ECParameterSpec getParams() {
      return this.spr_u2031_.getParams();
   }

   public sprxzh(ECPublicKey ecpublickey) {
      this.spr_u2031_ = ecpublickey;
   }

   @Override
   public byte[] getEncoded() {
      sprvhm sprvhm;
      sprcgm sprcgm;
      sprgxh sprgxh;
      if ((sprcgm = com.spire.presentation.packages.sprcgm.spr_u2531__u201C_/* $VF was: spr┱“ */(
            (sprvhm = com.spire.presentation.packages.sprvhm.spr_u2531__u201C_/* $VF was: spr┱“ */(this.spr_u2031_.getEncoded())).spr_u250F_/* $VF was: spr┏ */().spr_u25D1_/* $VF was: spr◑ */()
         ))
         .spr_u258C__u21AE_/* $VF was: spr▌↮ */()) {
         sprlem sprlem;
         sprzkl sprzkl;
         if ((sprzkl = sprchl.spr_u2539__u244A_/* $VF was: spr┹⑊ */(sprlem = (sprlem)sprcgm.spr_u25D1_/* $VF was: spr◑ */())) == null) {
            sprzkl = sprnhm.spr_u2539__u244A_/* $VF was: spr┹⑊ */(sprlem);
         }

         sprgxh = sprzkl.spr_u00AC__u203C_/* $VF was: spr¬‼ */();
      } else {
         if (sprcgm.spr_u2544__u21AE_/* $VF was: spr╄↮ */()) {
            throw new IllegalStateException(
               sprqufa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u00191\r=\u0000:L+\u0003\u007f\u0005;\t1\u00186\n&L6\u0001/\u00006\u000f+\u0000&/\u001e")
            );
         }

         sprgxh = sprhfm.spr_u2531__u201C_/* $VF was: spr┱“ */(sprcgm.spr_u25D1_/* $VF was: spr◑ */()).spr_u00AC__u203C_/* $VF was: spr¬‼ */();
      }

      spreuh spreuh = sprgxh.spr_u322B__u20E1__u203C_/* $VF was: spr㈫⃡‼ */(sprvhm.spr_u2153__u21A0_/* $VF was: spr⅓↠ */().spr_u222D__u21C6_/* $VF was: spr∭⇆ */());
      sproug sproug = com.spire.presentation.packages.sproug.spr_u2531__u201C_/* $VF was: spr┱“ */(new sprfim(spreuh, true).spr_u201C_/* $VF was: spr“ */());

      try {
         return new sprvhm(sprvhm.spr_u250F_/* $VF was: spr┏ */(), sproug.spr_u222D__u21C6_/* $VF was: spr∭⇆ */()).spr_u2018_/* $VF was: spr‘ */();
      } catch (IOException ioexception) {
         throw new IllegalStateException(
            new StringBuilder()
               .insert(0, sprhzz.spr_u2156__u201C_/* $VF was: spr⅖“ */("jR~^sY?Hp\u001czR|S{Y?y\\\u001coI}Pv_?WzE%\u001c"))
               .append(ioexception.getMessage())
               .toString()
         );
      }
   }

   @Override
   public String getAlgorithm() {
      return this.spr_u2031_.getAlgorithm();
   }

   @Override
   public ECPoint getW() {
      return this.spr_u2031_.getW();
   }
}
