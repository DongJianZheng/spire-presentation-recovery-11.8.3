package com.spire.presentation.packages;

import java.io.IOException;

public final class sprgsf extends sprbsf implements sprnl, sprjn {
   private final int spr_u201D_;
   private final byte[] spr_u2031_;

   public byte[] spr_u257D__u2046_/* $VF was: spr╽⁆ */() {
      return sprvof.spr_uFEFF__u2014__u222F_/* $VF was: spr﻿—∯ */(this.spr_u2031_);
   }

   public int spr_u250D__uFEFF__u2014_/* $VF was: spr┍﻿— */() {
      return this.spr_u201D_;
   }

   /** @deprecated */
   @Override
   public byte[] spr_u21C7_/* $VF was: spr⇇ */() {
      int i = this.spr_u253E__u2013_/* $VF was: spr┾– */().spr_u3027__u222E_/* $VF was: spr〧∮ */();
      byte b0 = 4;
      int j = i;
      int k = this.spr_u253E__u2013_/* $VF was: spr┾– */().spr_u21AE__u2242_/* $VF was: spr↮≂ */().spr_u253E__u2013_/* $VF was: spr┾– */().spr_u251A__u222F_/* $VF was: spr┚∯ */() * i;
      int l = this.spr_u253E__u2013_/* $VF was: spr┾– */().spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() * i;
      byte[] abyte3 = new byte[b0 + j + k + l];
      boolean flag = true;
      byte[] abyte = abyte3;
      int i1 = 0;
      sprpxe.spr_u2503__u2021_/* $VF was: spr┃‡ */(this.spr_u201D_, abyte, i1);
      i1 += b0;
      sprvof.spr_u2042__u222F_/* $VF was: spr⁂∯ */(abyte, this.spr_u2031_, i1);
      i1 += j;
      byte[][] abyte1 = this.spr_u322B__u20E1__u222E_/* $VF was: spr㈫⃡∮ */().spr_u21C7_/* $VF was: spr⇇ */();

      int j1;
      for (int l1 = j1 = 0; l1 < abyte1.length; l1 = j1) {
         sprvof.spr_u2042__u222F_/* $VF was: spr⁂∯ */(abyte, abyte1[j1], i1);
         j1++;
         i1 += i;
      }

      for (int k1 = j1 = 0; k1 < this.spr_u2526__u203B_/* $VF was: spr┦※ */().size(); k1 = j1) {
         byte[] abyte2 = this.spr_u2526__u203B_/* $VF was: spr┦※ */().get(j1).spr_u2540_/* $VF was: spr╀ */();
         sprvof.spr_u2042__u222F_/* $VF was: spr⁂∯ */(abyte, abyte2, i1);
         j1++;
         i1 += i;
      }

      return abyte;
   }

   @Override
   public byte[] spr_u2018_/* $VF was: spr‘ */() throws IOException {
      return this.spr_u21C7_/* $VF was: spr⇇ */();
   }


   public sprgsf(com.spire.presentation.packages.sprvsf arg0, com.spire.presentation.packages.sprgof arg1) {
      this((com.spire.presentation.packages.sprvsf)(arg0));
      return;
   }

   private sprgsf(com.spire.presentation.packages.sprvsf arg0) {
      super((com.spire.presentation.packages.sprwqf)(arg0));
      int recoveredValue0 = com.spire.presentation.packages.sprvsf.spr_u2586__u222F_((com.spire.presentation.packages.sprvsf)(arg0));
      this.spr_u201D_ = recoveredValue0;
      com.spire.presentation.packages.sprlpf recoveredValue1 = ((com.spire.presentation.packages.sprgsf)(this)).spr_u253E__u2013_();
      int recoveredValue2 = ((com.spire.presentation.packages.sprlpf)(recoveredValue1)).spr_u3027__u222E_();
      int recoveredValue3 = recoveredValue2;
      byte[] recoveredValue4 = com.spire.presentation.packages.sprvsf.spr_uFE3B__u222F_((com.spire.presentation.packages.sprvsf)(arg0));
      byte[] recoveredValue5 = recoveredValue4;
      if (!(recoveredValue4 == null)) {
         int recoveredValue6 = recoveredValue5.length;
         if (!(recoveredValue6 == recoveredValue3)) {
            java.lang.IllegalArgumentException recoveredValue10 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprokk.spr_u2156__u201C_((java.lang.String)(("t\u0003}\u000f'\u0005aJu\u000bi\u000eh\u0007'\u0004b\u000fc\u0019'\u001ehJe\u000f'\u000fv\u001ff\u0006'\u001ehJt\u0003}\u000f'\u0005aJc\u0003`\u000ft\u001e"))))));
            throw recoveredValue10;
         }
         this.spr_u2031_ = recoveredValue5;
         return;
      }
      byte[] recoveredValue11 = new byte[recoveredValue3];
      this.spr_u2031_ = recoveredValue11;
      return;
   }
}
