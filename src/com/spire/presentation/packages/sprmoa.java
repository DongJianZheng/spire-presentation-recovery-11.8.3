package com.spire.presentation.packages;


import com.spire.presentation.packages.sprb;
import com.spire.presentation.packages.sprjra;
import com.spire.presentation.packages.sprnla;
import com.spire.presentation.packages.spro;
import com.spire.presentation.packages.sprraja;
import com.spire.presentation.packages.sprw;
import com.spire.presentation.packages.sprwlb;
import com.spire.presentation.packages.sprxra;
import com.spire.presentation.packages.sprzsr;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.Provider;
import java.util.Collection;

/** @deprecated */
public class sprmoa implements spro {
   private sprwlb spr_u201D_;
   private Provider spr_u2031_;

   @Override
   public Collection spr_u2019_/* $VF was: spr’ */(sprb sprb) {
      return this.spr_u201D_.spr_u2159__u2030_/* $VF was: spr⅙‰ */(sprb);
   }

   public Provider spr_u250F__u201C_/* $VF was: spr┏“ */() {
      return this.spr_u2031_;
   }

   public static sprmoa spr_u257A__u2019_/* $VF was: spr╺’ */(String s, sprw sprw) throws sprxra {
      try {
         return spr_u2159__u201C_/* $VF was: spr⅙“ */(sprjra.spr_u2517__u201C_/* $VF was: spr┗“ */(sprzsr.spr_u2156__u201C_/* $VF was: spr⅖“ */("T:<6_{c}i"), s), sprw);
      } catch (NoSuchAlgorithmException nosuchalgorithmexception) {
         throw new sprxra(nosuchalgorithmexception.getMessage());
      }
   }

   public static sprmoa spr_u258D__u2019_/* $VF was: spr▍’ */(String s, sprw sprw, Provider provider) throws sprxra {
      try {
         return spr_u2159__u201C_/* $VF was: spr⅙“ */(sprjra.spr_u25A9__u201C_/* $VF was: spr▩“ */(sprraja.spr_u2156__u201C_/* $VF was: spr⅖“ */("vd\u001eh}%A#K"), s, provider), sprw);
      } catch (NoSuchAlgorithmException nosuchalgorithmexception) {
         throw new sprxra(nosuchalgorithmexception.getMessage());
      }
   }

   public static sprmoa spr_u322D__u20DF__u201C_/* $VF was: spr㈭⃟“ */(String s, sprw sprw, String s1) throws sprxra, NoSuchProviderException {
      return spr_u258D__u2019_/* $VF was: spr▍’ */(s, sprw, sprjra.spr_u252C__u201C_/* $VF was: spr┬“ */(s1));
   }

   private static /* synthetic */ sprmoa spr_u2159__u201C_(sprnla arg0, sprw arg1) {
        sprwlb sprwlb2 = (sprwlb)arg0.spr_u2541__u201C_();
        sprwlb2.spr_u2510__u2031_(arg1);
        return new sprmoa(arg0.spr_u250F__u201C_(), sprwlb2);
    }

   private sprmoa(java.security.Provider arg0, com.spire.presentation.packages.sprwlb arg1) {
      super();
      this.spr_u2031_ = arg0;
      this.spr_u201D_ = arg1;
   }
}
