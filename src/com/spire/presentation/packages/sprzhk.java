package com.spire.presentation.packages;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;

public class sprzhk {
   private final sprfih spr_u201D_;
   private static final sprvlh spr_u2031_ = sprrqg.spr_u2031_.spr_u2535__u2013_/* $VF was: spr┵– */();

   public sprug<sprshk> spr_u222D__u21A0_/* $VF was: spr∭↠ */() {
      ArrayList arraylist = new ArrayList();
      Iterator iterator;
      Iterator iterator1 = iterator = this.spr_u201D_.spr_u222D__u21A0_/* $VF was: spr∭↠ */().spr_u06E9__u21A0_/* $VF was: spr۩↠ */().iterator();

      while (iterator1.hasNext()) {
         sprlfh sprlfh = (sprlfh)iterator.next();
         iterator1 = iterator;
         arraylist.add(new sprshk(this.spr_u201D_, sprlfh));
      }

      return new sprtul<>(arraylist);
   }

   public byte[] spr_u2018_/* $VF was: spr‘ */() {
      return sprrih.spr_u2242__u2339_/* $VF was: spr≂⌹ */(new sprreh(sprmjh.spr_u00A9__u232D_/* $VF was: spr©⌭ */(this.spr_u201D_)), spr_u2031_);
   }

   public sprzhk(InputStream inputstream) throws IOException {
      sprnfh sprnfh;
      sprmjh sprmjh;
      if ((sprmjh = sprreh.spr_u2531__u201C_/* $VF was: spr┱“ */(
                  (inputstream instanceof sprnfh ? (sprnfh = (sprnfh)inputstream) : new sprnfh(inputstream)).spr_u2120__u232E_/* $VF was: spr℠⌮ */(spr_u2031_)
               )
               .spr_uFE34__uFEFF__u2014_/* $VF was: spr︴﻿— */())
            .spr_u2530__u232C_/* $VF was: spr┰⌬ */()
         != 2) {
         throw new IllegalStateException(
            sprmnja.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "#,\u001512+WhUh_o\"9\u00129K\u001d\b;\u0014!\u0016,\u0003<F<\u000f<F6\t,F0\u0007.\u0003x\u00036\u0005*\u001f(\u0012=\u0002x\u00029\u00129F;\t6\u0012=\b,"
            )
         );
      }

      this.spr_u201D_ = sprfih.spr_u2531__u201C_/* $VF was: spr┱“ */(sprmjh.spr_u258D__u232D_/* $VF was: spr▍⌭ */());
   }

   public sprzhk(byte[] abyte) throws IOException {
      this(new ByteArrayInputStream(abyte));
   }

   public sprzhk(sprfih sprfih) {
      this.spr_u201D_ = sprfih;
   }

   public sprfih spr_u06E9__u21C6_/* $VF was: spr۩⇆ */() {
      return this.spr_u201D_;
   }
}
