package com.spire.presentation.packages;


import com.spire.presentation.packages.sprhd;
import com.spire.presentation.packages.spriue;
import com.spire.presentation.packages.sprjan;
import com.spire.presentation.packages.sprmte;
import com.spire.presentation.packages.sprqld;
import com.spire.presentation.packages.sprque;
import com.spire.presentation.packages.sprsvh;
import com.spire.presentation.packages.sprug;
import com.spire.presentation.packages.sprxi;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.Provider;
import java.util.Collection;

/** @deprecated */
public class sprile implements sprug {
   private Provider spr_u201D_;
   private sprsvh spr_u2031_;

   public static sprile spr_u2019__u222D_/* $VF was: spr’∭ */(String s, sprxi sprxi, String s1) throws sprmte, NoSuchProviderException {
      return spr_u2440__u222D_/* $VF was: spr⑀∭ */(s, sprxi, spriue.spr_u252C__u201C_/* $VF was: spr┬“ */(s1));
   }

   public static sprile spr_uFE34__u222D_/* $VF was: spr︴∭ */(String s, sprxi sprxi) throws sprmte {
      try {
         return spr_u2021__u222C_/* $VF was: spr‡∬ */(spriue.spr_u2517__u201C_/* $VF was: spr┗“ */(sprjan.spr_u2156__u201C_/* $VF was: spr⅖“ */("#7K;(v\u0014p\u001e"), s), sprxi);
      } catch (NoSuchAlgorithmException nosuchalgorithmexception) {
         throw new sprmte(nosuchalgorithmexception.getMessage());
      }
   }

   public Provider spr_u250F__u201C_/* $VF was: spr┏“ */() {
      return this.spr_u201D_;
   }

   public static sprile spr_u2440__u222D_/* $VF was: spr⑀∭ */(String s, sprxi sprxi, Provider provider) throws sprmte {
      try {
         return spr_u2021__u222C_/* $VF was: spr‡∬ */(spriue.spr_u25A9__u201C_/* $VF was: spr▩“ */(sprqld.spr_u2156__u201C_/* $VF was: spr⅖“ */("?!W-4`\bf\u0002"), s, provider), sprxi);
      } catch (NoSuchAlgorithmException nosuchalgorithmexception) {
         throw new sprmte(nosuchalgorithmexception.getMessage());
      }
   }

   @Override
   public Collection spr_u2159_/* $VF was: spr⅙ */(sprhd sprhd) {
      return this.spr_u2031_.spr_u257A__u233B_/* $VF was: spr╺⌻ */(sprhd);
   }

   private static /* synthetic */ sprile spr_u2021__u222C_(sprque arg0, sprxi arg1) {
        sprsvh sprsvh2 = (sprsvh)arg0.spr_u2541__u201C_();
        sprsvh2.spr_u253A__u233C_(arg1);
        return new sprile(arg0.spr_u250F__u201C_(), sprsvh2);
    }

   private sprile(java.security.Provider arg0, com.spire.presentation.packages.sprsvh arg1) {
      super();
      this.spr_u201D_ = arg0;
      this.spr_u2031_ = arg1;
   }
}
