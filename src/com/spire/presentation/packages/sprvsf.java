package com.spire.presentation.packages;

public class sprvsf extends sprwqf {
   private byte[] spr_u203C_;
   private int spr_u201D_ = 0;
   private final sprlpf spr_u2031_;

   public sprvsf spr_u2547__u222F_/* $VF was: spr╇∯ */(byte[] abyte) {
      if (abyte == null) {
         throw new NullPointerException(sprdtq.spr_u2156__u201C_/* $VF was: spr⅖“ */("B&V!P;D=To\fr\u0011!D#]"));
      }

      int i = this.spr_u2031_.spr_u3027__u222E_/* $VF was: spr〧∮ */();
      int j = this.spr_u2031_.spr_u21AE__u2242_/* $VF was: spr↮≂ */().spr_u253E__u2013_/* $VF was: spr┾– */().spr_u251A__u222F_/* $VF was: spr┚∯ */();
      int k = this.spr_u2031_.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */();
      byte b0 = 4;
      int l = i;
      int i1 = j * i;
      int j1 = k * i;
      int k1 = 0;
      this.spr_u201D_ = sprpxe.spr_u246B__u201D_/* $VF was: spr⑫” */(abyte, 0);
      int l1;
      this.spr_u203C_ = sprvof.spr_u322D__u20DF__u222F_/* $VF was: spr㈭⃟∯ */(abyte, l1 = k1 + b0, l);
      this.spr_u3027__u222F_/* $VF was: spr〧∯ */(sprvof.spr_u322D__u20DF__u222F_/* $VF was: spr㈭⃟∯ */(abyte, k1 = l1 + l, i1 + j1));
      return this;
   }

   public sprvsf spr_u2021__u222F_/* $VF was: spr‡∯ */(int i) {
      this.spr_u201D_ = i;
      return this;
   }

   public sprvsf spr_u2587__u222F_/* $VF was: spr▇∯ */(byte[] abyte) {
      this.spr_u203C_ = sprvof.spr_uFEFF__u2014__u222F_/* $VF was: spr﻿—∯ */(abyte);
      return this;
   }

   public sprgsf spr_u2535__u2013_/* $VF was: spr┵– */() {
      return new sprgsf(this, null);
   }

   public sprvsf(sprlpf sprlpf) {
      super(sprlpf);
      this.spr_u203C_ = null;
      this.spr_u2031_ = sprlpf;
   }

   public static int spr_u2586__u222F_(com.spire.presentation.packages.sprvsf arg0) {
      int recoveredValue0 = ((com.spire.presentation.packages.sprvsf)(arg0)).spr_u201D_;
      return (int)(recoveredValue0);
   }

   public static byte[] spr_uFE3B__u222F_(com.spire.presentation.packages.sprvsf arg0) {
      byte[] recoveredValue0 = ((com.spire.presentation.packages.sprvsf)(arg0)).spr_u203C_;
      return (byte[])(recoveredValue0);
   }
}
