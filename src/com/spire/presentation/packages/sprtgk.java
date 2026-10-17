package com.spire.presentation.packages;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

public class sprtgk {
   private final spredh spr_u201D_;
   private static final sprvlh spr_u2031_ = sprrqg.spr_u2019_.spr_u2535__u2013_/* $VF was: spr┵– */();

   public sprtgk(spredh spredh) {
      this.spr_u201D_ = spredh;
   }

   public byte[] spr_u2018_/* $VF was: spr‘ */() {
      return sprrih.spr_u2242__u2339_/* $VF was: spr≂⌹ */(new sprwjh(sprmjh.spr_u244A__u232E_/* $VF was: spr⑊⌮ */(this.spr_u201D_)), sprrqg.spr_u2019_.spr_u2535__u2013_/* $VF was: spr┵– */());
   }

   public sprtgk(sprzdh sprzdh) throws IOException {
      this(sprzdh.spr_u2530__uFEFF__u2014_/* $VF was: spr┰﻿— */());
   }

   public sprtgk(byte[] abyte) throws IOException {
      this(new ByteArrayInputStream(abyte));
   }

   public sprtgk(InputStream inputstream) throws IOException {
      sprnfh sprnfh;
      sprmjh sprmjh;
      if ((sprmjh = sprwjh.spr_u2531__u201C_/* $VF was: spr┱“ */(
                  (inputstream instanceof sprnfh ? (sprnfh = (sprnfh)inputstream) : new sprnfh(inputstream)).spr_u2120__u232E_/* $VF was: spr℠⌮ */(spr_u2031_)
               )
               .spr_uFE34__uFEFF__u2014_/* $VF was: spr︴﻿— */())
            .spr_u2530__u232C_/* $VF was: spr┰⌬ */()
         != 1) {
         throw new IllegalStateException(
            sprkgka.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "7\u0001\u0001\u001c&\u0006CEAEKB6\u0014\u0006\u0014_&\u001b\u0012\u001c\u0010\u0016U\u0016\u001c\u0016U\u001c\u001a\u0006U\u001a\u0014\u0004\u0010R\u0006\u001b\u0012\u001c\u0010\u0016U\u0016\u0014\u0006\u0014R\u0016\u001d\u001b\u0006\u0010\u001c\u0001"
            )
         );
      }

      this.spr_u201D_ = spredh.spr_u2531__u201C_/* $VF was: spr┱“ */(sprmjh.spr_u258D__u232D_/* $VF was: spr▍⌭ */());
   }

   public sprtgk(sprwjh sprwjh) {
      if (sprwjh.spr_uFE34__uFEFF__u2014_/* $VF was: spr︴﻿— */().spr_u2530__u232C_/* $VF was: spr┰⌬ */() != 1) {
         throw new IllegalStateException(
            sprpnja.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "'6\u0011+61SrQr[u&#\u0016#O\u0011\u000b%\f'\u0006b\u0006+\u0006b\f-\u0016b\n#\u0014'B1\u000b%\f'\u0006b\u0006#\u0016#B!\r,\u0016'\f6"
            )
         );
      }

      this.spr_u201D_ = spredh.spr_u2531__u201C_/* $VF was: spr┱“ */(sprwjh.spr_uFE34__uFEFF__u2014_/* $VF was: spr︴﻿— */());
   }

   public spredh spr_u322F__u20E0__u21A1_/* $VF was: spr㈯⃠↡ */() {
      return this.spr_u201D_;
   }

   public boolean spr_u2506__u2444_/* $VF was: spr┆⑄ */(sprsp sprsp) throws Exception {
      sprvwg sprvwg = this.spr_u201D_.spr_u2046_/* $VF was: spr⁆ */();
      sprge sprge = sprsp.spr_u2534_/* $VF was: spr┴ */(sprvwg.spr_u2530__u232C_/* $VF was: spr┰⌬ */());
      OutputStream outputstream = sprge.spr_u233C_/* $VF was: spr⌼ */();
      outputstream.write(sprrih.spr_u2242__u2339_/* $VF was: spr≂⌹ */(this.spr_u201D_.spr_u222B__u232E_/* $VF was: spr∫⌮ */(), sprlrg.spr_u232B_.spr_u2535__u2013_/* $VF was: spr┵– */()));
      outputstream.close();
      return sprge.spr_u2519_/* $VF was: spr┙ */(sprowj.spr_u2579__u2440_/* $VF was: spr╹⑀ */(this.spr_u201D_.spr_u2046_/* $VF was: spr⁆ */()));
   }
}
