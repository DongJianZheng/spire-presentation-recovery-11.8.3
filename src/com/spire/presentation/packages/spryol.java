package com.spire.presentation.packages;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;

public class spryol {
   private List<sprktm> spr_u2026_;
   private sprve spr_u203C_;
   private List<sprxpm> spr_u201D_ = new ArrayList<>();
   private List<sprddm> spr_u2031_ = new ArrayList<>();

   public spryol() {
      this(new sprcog());
   }

   public spryol spr_u233A__u2500_/* $VF was: spr⌺─ */(sprtpl sprtpl, BigInteger biginteger) {
      return this.spr_u3020__u2476_/* $VF was: spr〠⑶ */(sprtpl, new sprktm(biginteger));
   }

   public spryol spr_u233C__u2500_/* $VF was: spr⌼─ */(sprxpm sprxpm, sprddm sprddm, sprktm sprktm) {
      this.spr_u201D_.add(sprxpm);
      this.spr_u2031_.add(sprddm);
      this.spr_u2026_.add(sprktm);
      return this;
   }

   public sproxl spr_u2507__u2500_/* $VF was: spr┇─ */(sprlj sprlj) throws sprpwl {
      sprrvm sprrvm = new sprrvm();

      int i;
      for (int j = i = 0; j != this.spr_u201D_.size(); j = i) {
         sprxpm sprxpm = this.spr_u201D_.get(i);
         sprktm sprktm = this.spr_u2026_.get(i);
         sprddm sprddm;
         if ((sprddm = this.spr_u203C_.spr_u2588__u2013_/* $VF was: spr█– */(this.spr_u2031_.get(i))) == null) {
            throw new sprpwl(sprgkj.spr_u2156__u201C_/* $VF was: spr⅖“ */("\"t/{.aas({%5 y&z3|5},5'z35%|&p2aas3z,52|&{ a4g$"));
         }

         sprjj sprjj;
         try {
            sprjj = sprlj.spr_u2013__u00AC_/* $VF was: spr–¬ */(sprddm);
         } catch (sprhjg sprhjg) {
            throw new sprpwl(
               new StringBuilder().insert(0, sprzqh.spr_u2156__u201C_/* $VF was: spr⅖“ */("qBeNhI$Xk\fg^aMpI$HmKa_p\u0016$")).append(sprhjg.getMessage()).toString(),
               sprhjg
            );
         }

         sprpul.spr_u2243__u2500_/* $VF was: spr≃─ */(sprxpm, sprjj.spr_u233C_/* $VF was: spr⌼ */());
         byte[] abyte = sprjj.spr_u2525_/* $VF was: spr┥ */();
         i++;
         sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(new spromm(abyte, sprktm));
      }

      return new sproxl(sprgvm.spr_u2531__u201C_/* $VF was: spr┱“ */(new sprcen(sprrvm)), this.spr_u203C_);
   }

   public spryol(sprve sprve) {
      this.spr_u2026_ = new ArrayList<>();
      this.spr_u203C_ = sprve;
   }

   public spryol spr_u3020__u2476_/* $VF was: spr〠⑶ */(sprtpl sprtpl, sprktm sprktm) {
      return this.spr_u233C__u2500_/* $VF was: spr⌼─ */(new sprxpm(sprtpl.spr_u2509__u201D_/* $VF was: spr┉” */()), sprtpl.spr_u2518__u203B_/* $VF was: spr┘※ */(), sprktm);
   }
}
