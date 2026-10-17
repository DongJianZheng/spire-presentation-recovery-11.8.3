package com.spire.presentation.packages;

@sprtea
public class spribo extends sprtsn {
   private int spr_u2031_ = 0;

   public spribo spr_u2155__u2511_/* $VF was: spr⅕┑ */(sprzlo sprzlo) {
      this.spr_u3181__u2511_/* $VF was: sprㆁ┑ */("Content.xml", sprzlo);
      return this;
   }

   public spribo spr_u25A8__u2511_/* $VF was: spr▨┑ */(spryko spryko) {
      this.spr_u3181__u2511_/* $VF was: sprㆁ┑ */("Annotation.xml", spryko);
      return this;
   }

   public spribo spr_u2513__u250E_/* $VF was: spr┓┎ */(sprmlo sprmlo) {
      this.spr_u3181__u2511_/* $VF was: sprㆁ┑ */("PageRes.xml", sprmlo);
      return this;
   }

   public sprhzn spr_u2021__u250E_/* $VF was: spr‡┎ */() {
      sprhzn sprhzn = new sprhzn("Res", this);
      return (sprhzn)this.spr_u2536__u250E_/* $VF was: spr┶┎ */("Res", sprhzn);
   }

   public spribo(String s, sprtsn sprtsn) throws Exception {
      super(s, sprtsn);
      String s1 = this.spr_u3027__u250E_/* $VF was: spr〧┎ */().replace("Page_", "");

      try {
         this.spr_u2031_ = Integer.parseInt(s1);
      } catch (NumberFormatException numberformatexception) {
         this.spr_u222D_/* $VF was: spr∭ */();
         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(0, sprjuy.spr_u2156__u201C_/* $VF was: spr⅖“ */("乒名沊皁旘仳皱彐呒秵ｅ"))
               .append(this.spr_u3027__u250E_/* $VF was: spr〧┎ */())
               .append(sprizda.spr_u2156__u201C_/* $VF was: spr⅖“ */("．皮彗呍秲廔丸`R!e%]\u000e"))
               .toString()
         );
      }
   }

   public sprzlo spr_uFE34__uFEFF__u2014_/* $VF was: spr︴﻿— */() throws Exception {
      sprnco sprnco = this.spr_u232E__u250E_/* $VF was: spr⌮┎ */("Content.xml");
      return new sprzlo(new sprnco(sprnco));
   }

   public spribo spr_u258A__u2511_/* $VF was: spr▊┑ */(byte[] abyte, String s) {
      this.spr_uFEFF__u2014__u2512_/* $VF was: spr﻿—┒ */().spr_u2519__u250E_/* $VF was: spr┙┎ */(abyte, s);
      return this;
   }

   public spryko spr_u2109__u250E_/* $VF was: spr℉┎ */() throws Exception {
      sprnco sprnco = this.spr_u232E__u250E_/* $VF was: spr⌮┎ */("Annotation.xml");
      return new spryko(new sprnco(sprnco));
   }

   public sprmlo spr_u2579__u250E_/* $VF was: spr╹┎ */() throws Exception {
      sprnco sprnco;
      return (sprnco = this.spr_u232E__u250E_/* $VF was: spr⌮┎ */("PageRes.xml")) == null ? null : new sprmlo(new sprnco(sprnco));
   }

   public Integer spr_u250D__uFEFF__u2014_/* $VF was: spr┍﻿— */() {
      return this.spr_u2031_;
   }

   public sprhzn spr_uFEFF__u2014__u2512_/* $VF was: spr﻿—┒ */() {
      sprhzn sprhzn = new sprhzn("Res", this);
      return (sprhzn)this.spr_u257D__u250E_/* $VF was: spr╽┎ */("Res", sprhzn);
   }
}
