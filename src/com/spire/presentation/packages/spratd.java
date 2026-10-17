package com.spire.presentation.packages;

import java.security.AlgorithmParameters;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.Provider;
import java.security.SecureRandom;

public class spratd {
   private SecureRandom spr_u201D_;
   private sprzxd spr_u2031_ = new sprzxd(new sprypd());

   public AlgorithmParameters spr_u252E__u21A0_/* $VF was: spr┮↠ */(sprije sprije) throws sprlqd {
      if (sprije.spr_u25D1_/* $VF was: spr◑ */() == null) {
         return null;
      }

      try {
         AlgorithmParameters algorithmparameters;
         sprwrd.spr_u203C__u2022_/* $VF was: spr‼• */(
            algorithmparameters = this.spr_u2031_.spr_u253C__u21A0_/* $VF was: spr┼↠ */(sprije.spr_u250F_/* $VF was: spr┏ */()), sprije.spr_u25D1_/* $VF was: spr◑ */()
         );
         return algorithmparameters;
      } catch (NoSuchAlgorithmException nosuchalgorithmexception) {
         throw new sprlqd(sprhtc.spr_u2156__u201C_/* $VF was: spr⅖“ */("v!{ga`s){$50t2t-p4p2f`s/g`t,r/g)a(x"), nosuchalgorithmexception);
      } catch (NoSuchProviderException nosuchproviderexception) {
         throw new sprlqd(
            sprzro.spr_u2156__u201C_/* $VF was: spr⅖“ */("j\tgO}Ho\u0001g\f)\u0018{\u0007\u007f\u0001m\r{Ho\u0007{Hh\u0004n\u0007{\u0001}\u0000d"), nosuchproviderexception
         );
      }
   }

   public spratd spr_u3180__u2042_/* $VF was: sprㆀ⁂ */(Provider provider) {
      this.spr_u2031_ = new sprzxd(new sprqrd(provider));
      return this;
   }

   public spratd spr_u253B__u2042_/* $VF was: spr┻⁂ */(String s) {
      this.spr_u2031_ = new sprzxd(new sprbqd(s));
      return this;
   }
}
