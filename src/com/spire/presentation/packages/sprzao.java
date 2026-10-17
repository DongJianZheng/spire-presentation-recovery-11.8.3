package com.spire.presentation.packages;

import com.spire.presentation.SaveToPdfOption;

@sprtea
public class sprzao extends sprtsn {
   private Integer spr_u2031_ = 0;

   public sprzao spr_u251B__u250E_/* $VF was: spr┛┎ */(sprxao sprxao) {
      this.spr_u3181__u2511_/* $VF was: sprㆁ┑ */("Signature.xml", sprxao);
      return this;
   }

   public sprxao spr_u2046_/* $VF was: spr⁆ */() throws Exception {
      sprnco sprnco = this.spr_u232E__u250E_/* $VF was: spr⌮┎ */("Signature.xml");
      return new sprxao(sprnco);
   }

   public spreen spr_u2594__u250E_/* $VF was: spr▔┎ */() throws Exception {
      return this.spr_u2042__u2512_/* $VF was: spr⁂┒ */(this.spr_u2546__u250E_/* $VF was: spr╆┎ */("Seal.esl"));
   }

   public Integer spr_u250D__uFEFF__u2014_/* $VF was: spr┍﻿— */() {
      return this.spr_u2031_;
   }

   public spreen spr_u21C6__u250E_/* $VF was: spr⇆┎ */() throws Exception {
      return this.spr_u2042__u2512_/* $VF was: spr⁂┒ */(this.spr_u2546__u250E_/* $VF was: spr╆┎ */("SignedValue.dat"));
   }

   public sprzao spr_u25D1__u250E_/* $VF was: spr◑┎ */(byte[] abyte, String s) {
      this.spr_u2031__u250E_/* $VF was: spr‱┎ */(abyte, s);
      return this;
   }

   public sprzao(String s, sprtsn sprtsn) throws Exception {
      super(s, sprtsn);
      String s1 = this.spr_u3027__u250E_/* $VF was: spr〧┎ */().replace("Sign_", "");

      try {
         this.spr_u2031_ = Integer.parseInt(s1);
      } catch (NumberFormatException numberformatexception) {
         this.spr_u222D_/* $VF was: spr∭ */();
         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(0, SaveToPdfOption.spr_u2156__u201C_/* $VF was: spr⅖“ */("乣呍治盁早亳皀弐呣禵ｴ"))
               .append(this.spr_u3027__u250E_/* $VF was: spr〧┎ */())
               .append(sprbtaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("ｄ盬弝吏禸庖乲\"\u001bk/l\u0017L"))
               .toString()
         );
      }
   }
}
