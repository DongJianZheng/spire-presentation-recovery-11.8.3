package com.spire.presentation.packages;

import javax.crypto.Mac;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.spec.PBEParameterSpec;

public class sprrza implements sprca {
   public final sprjdb spr_u201D_;
   public final sprije spr_u2031_;

   @Override
   public sprha spr_u2513_/* $VF was: spr┓ */(char[] achar) throws sprfya {
      sprfbe sprfbe = com.spire.presentation.packages.sprfbe.spr_u2531__u201C_/* $VF was: spr┱“ */(this.spr_u2031_.spr_u25D1_/* $VF was: spr◑ */());

      try {
         sprtzd sprtzd = this.spr_u2031_.spr_u250F_/* $VF was: spr┏ */();
         Mac mac = sprjdb.spr_u2582__u2042_/* $VF was: spr▂⁂ */(this.spr_u201D_).spr_u2516__uFEFF__u2014_/* $VF was: spr┖﻿— */(sprtzd.spr_u2539__u2018_/* $VF was: spr┹‘ */());
         SecretKeyFactory secretkeyfactory = sprjdb.spr_u2582__u2042_/* $VF was: spr▂⁂ */(this.spr_u201D_).spr_u25CD__uFEFF__u2014_/* $VF was: spr◍﻿— */(sprtzd.spr_u2539__u2018_/* $VF was: spr┹‘ */());
         PBEParameterSpec pbeparameterspec = new PBEParameterSpec(sprfbe.spr_u252A_/* $VF was: spr┪ */(), sprfbe.spr_u2243__u21C6_/* $VF was: spr≃⇆ */().intValue());
         PBEKeySpec pbekeyspec = new PBEKeySpec(achar);
         SecretKey secretkey = secretkeyfactory.generateSecret(pbekeyspec);
         mac.init(secretkey, pbeparameterspec);
         return new sprdya(this, sprtzd, sprfbe, mac, achar);
      } catch (Exception exception) {
         throw new sprfya(
            new StringBuilder()
               .insert(0, sprpjc.spr_u2156__u201C_/* $VF was: spr⅖“ */("\rK\u0019G\u0014@XQ\u0017\u0005\u001bW\u001dD\f@Xh9fXF\u0019I\u001bP\u0014D\fJ\n\u001fX"))
               .append(exception.getMessage())
               .toString(),
            exception
         );
      }
   }

   @Override
   public sprije spr_u251F_/* $VF was: spr┟ */() {
      return new sprije(this.spr_u2031_.spr_u250F_/* $VF was: spr┏ */(), sprume.spr_u201D_);
   }

   public sprrza(sprjdb sprjdb, sprije sprije) {
      this.spr_u201D_ = sprjdb;
      this.spr_u2031_ = sprije;
   }
}
