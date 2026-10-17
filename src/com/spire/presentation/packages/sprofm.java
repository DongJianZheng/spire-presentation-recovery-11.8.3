package com.spire.presentation.packages;


import com.spire.presentation.packages.sprcen;
import com.spire.presentation.packages.sprco;
import com.spire.presentation.packages.sprfvg;
import com.spire.presentation.packages.sprgbf;
import com.spire.presentation.packages.sprhdf;
import com.spire.presentation.packages.sprktm;
import com.spire.presentation.packages.sprnvm;
import com.spire.presentation.packages.sproug;
import com.spire.presentation.packages.sprqqe;
import com.spire.presentation.packages.sprrvm;
import com.spire.presentation.packages.sprszm;
import com.spire.presentation.packages.sprxgf;
import com.spire.presentation.packages.sprycn;
import java.util.Enumeration;
import java.math.BigInteger;

/** @deprecated */
public class sprofm extends sprqqe {
   private sprszm spr_u2031_;

   public sprofm(sprszm sprszm) {
      this.spr_u2031_ = sprszm;
   }

   public sprxgf spr_u25D1_/* $VF was: spr◑ */() {
      return this.spr_u201C__u21C6_/* $VF was: spr“⇆ */(0);
   }

   public sprofm(BigInteger biginteger) {
      byte[] abyte = sprhdf.spr_u2508__u201D_/* $VF was: spr┈” */(biginteger);
      sprrvm sprrvm = new sprrvm(2);
      sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(new sprktm(1L));
      sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(new sprfvg(abyte));
      this.spr_u2031_ = new sprcen(sprrvm);
   }

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      return this.spr_u2031_;
   }

   public sprofm(BigInteger biginteger, sprco sprco) {
      this(biginteger, null, sprco);
   }

   public sprofm(BigInteger biginteger, sprgbf sprgbf, sprco sprco) {
      byte[] abyte = sprhdf.spr_u2508__u201D_/* $VF was: spr┈” */(biginteger);
      sprrvm sprrvm = new sprrvm(4);
      sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(new sprktm(1L));
      sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(new sprfvg(abyte));
      if (sprco != null) {
         sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(new sprycn(true, 0, sprco));
      }

      if (sprgbf != null) {
         sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(new sprycn(true, 1, sprgbf));
      }

      this.spr_u2031_ = new sprcen(sprrvm);
   }

   public sprgbf spr_u2157_/* $VF was: spr⅗ */() {
      return (sprgbf)this.spr_u201C__u21C6_/* $VF was: spr“⇆ */(1);
   }

   public BigInteger spr_u2447_/* $VF was: spr⑇ */() {
      sproug sproug = (sproug)this.spr_u2031_.spr_u2026__u222B_/* $VF was: spr…∫ */(1);
      return new BigInteger(1, sproug.spr_u222D__u21C6_/* $VF was: spr∭⇆ */());
   }

   private /* synthetic */ sprxgf spr_u201C__u21C6_(int arg0) {
        Enumeration enumeration = this.spr_u2031_.spr_u2532__u222B_();
        while (enumeration.hasMoreElements()) {
            sprnvm sprnvm2;
            sprco sprco2 = (sprco)enumeration.nextElement();
            if (!(sprco2 instanceof sprnvm) || (sprnvm2 = (sprnvm)sprco2).spr_u2502__uFEFF__u2014_() != arg0) continue;
            return sprnvm2.spr_u2525__u2502_().spr_u201C_();
        }
        return null;
    }
}
