package com.spire.presentation.packages;

@sprtea
public class sprgao extends sprtsn {
   private int spr_u2031_ = 0;

   public sprnko spr_u258C__u233C_/* $VF was: spr▌⌼ */() throws Exception {
      sprnco sprnco;
      return (sprnco = this.spr_u232E__u250E_/* $VF was: spr⌮┎ */("Annotations.xml")) == null ? null : new sprnko(new sprnco(sprnco));
   }

   public sprgao spr_u25A9__u2511_/* $VF was: spr▩┑ */(sprnko sprnko) {
      this.spr_u3181__u2511_/* $VF was: sprㆁ┑ */("Annotations.xml", sprnko);
      return this;
   }

   public sprjao spr_u2018__u2512_/* $VF was: spr‘┒ */() {
      sprjao sprjao = new sprjao("Pages", this);
      return (sprjao)this.spr_u257D__u250E_/* $VF was: spr╽┎ */("Pages", sprjao);
   }

   public sprsoo spr_u232B__u2122_/* $VF was: spr⌫™ */() throws Exception {
      sprnco sprnco = this.spr_u232E__u250E_/* $VF was: spr⌮┎ */("Document.xml");
      return new sprsoo(new sprnco(sprnco));
   }

   public sprhzn spr_uFEFF__u2014__u2512_/* $VF was: spr﻿—┒ */() {
      sprhzn sprhzn = new sprhzn("Res", this);
      return (sprhzn)this.spr_u257D__u250E_/* $VF was: spr╽┎ */("Res", sprhzn);
   }

   public sprmlo spr_u25A4__u2511_/* $VF was: spr▤┑ */() throws Exception {
      sprnco sprnco = this.spr_u232E__u250E_/* $VF was: spr⌮┎ */("PublicRes.xml");
      return new sprmlo(new sprnco(sprnco));
   }

   public sprmlo spr_u2013__u2512_/* $VF was: spr–┒ */() throws Exception {
      sprnco sprnco;
      return (sprnco = this.spr_u232E__u250E_/* $VF was: spr⌮┎ */("DocumentRes.xml")) == null ? null : new sprmlo(new sprnco(sprnco));
   }

   public sprgao spr_u2440__u250E_/* $VF was: spr⑀┎ */(sprmlo sprmlo) {
      this.spr_u3181__u2511_/* $VF was: sprㆁ┑ */("DocumentRes.xml", sprmlo);
      return this;
   }

   public sprgao spr_u258A__u2511_/* $VF was: spr▊┑ */(byte[] abyte, String s) {
      this.spr_uFEFF__u2014__u2512_/* $VF was: spr﻿—┒ */().spr_u2519__u250E_/* $VF was: spr┙┎ */(abyte, s);
      return this;
   }

   public Integer spr_u250D__uFEFF__u2014_/* $VF was: spr┍﻿— */() {
      return this.spr_u2031_;
   }

   public sprgao(String s, sprtsn sprtsn) {
      super(s, sprtsn);
      String s1 = this.spr_u3027__u250E_/* $VF was: spr〧┎ */().replace("Doc_", "");

      try {
         this.spr_u2031_ = Integer.parseInt(s1);
      } catch (NumberFormatException numberformatexception) {
         this.spr_u222D_/* $VF was: spr∭ */();
         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(0, sprxxda.spr_u2156__u201C_/* $VF was: spr⅖“ */("乙呩沁盥旓亗皺弴呙禑ｎ"))
               .append(this.spr_u3027__u250E_/* $VF was: spr〧┎ */())
               .append(sprrgo.spr_u2156__u201C_/* $VF was: spr⅖“ */("［盈形含秇庲不\u0006sITyy"))
               .toString()
         );
      }
   }

   public sprjao spr_u258D__u250D_/* $VF was: spr▍┍ */() {
      sprjao sprjao = new sprjao("Pages", this);
      return (sprjao)this.spr_u2536__u250E_/* $VF was: spr┶┎ */("Pages", sprjao);
   }

   public sprcxn spr_u250B__u250E_/* $VF was: spr┋┎ */() {
      sprcxn sprcxn;
      return (sprcxn = new sprcxn("Signs", this)) == null ? null : (sprcxn)this.spr_u2536__u250E_/* $VF was: spr┶┎ */("Signs", sprcxn);
   }

   @Override
   public String spr_u2546__u250E_/* $VF was: spr╆┎ */(String s) {
      return new StringBuilder().insert(0, this.spr_u3027__u250E_/* $VF was: spr〧┎ */()).append('/').append(s).toString();
   }

   public sprgao spr_u2512__u250E_/* $VF was: spr┒┎ */(sprmlo sprmlo) {
      this.spr_u3181__u2511_/* $VF was: sprㆁ┑ */("PublicRes.xml", sprmlo);
      return this;
   }

   @Override
   public String spr_u250E__u250E_/* $VF was: spr┎┎ */(String s) {
      return new StringBuilder().insert(0, this.spr_u3027__u250E_/* $VF was: spr〧┎ */()).append('/').append(s).toString();
   }

   public sprhzn spr_u252F__u250E_/* $VF was: spr┯┎ */() {
      sprhzn sprhzn;
      return (sprhzn = new sprhzn("Res", this)) == null ? null : (sprhzn)this.spr_u2536__u250E_/* $VF was: spr┶┎ */("Res", sprhzn);
   }

   public sprcxn spr_u258F__u250E_/* $VF was: spr▏┎ */() {
      sprcxn sprcxn = new sprcxn("Signs", this);
      return (sprcxn)this.spr_u257D__u250E_/* $VF was: spr╽┎ */("Signs", sprcxn);
   }

   public sprgao spr_uFE3B__u250E_/* $VF was: spr︻┎ */(sprsoo sprsoo) {
      this.spr_u3181__u2511_/* $VF was: sprㆁ┑ */("Document.xml", sprsoo);
      return this;
   }
}
