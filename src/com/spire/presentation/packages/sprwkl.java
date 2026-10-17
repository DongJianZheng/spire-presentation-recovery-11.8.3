package com.spire.presentation.packages;

public abstract class sprwkl implements sprfz {
   private sprvhm spr_u203C_;
   private sprlem spr_u201D_;
   private sprlem spr_u2031_;

      public sprwkl(com.spire.presentation.packages.sprlem arg0, com.spire.presentation.packages.sprvhm arg1, com.spire.presentation.packages.sprlem arg2) {
      super();
      this.spr_u203C_ = arg1;
      this.spr_u201D_ = arg0;
      this.spr_u2031_ = arg2;
      return;
   }


   @Override
   public sprbpm spr_u233A__u2013_/* $VF was: spr⌺– */(sprnfg sprnfg) throws sprlyl {
      sprkum sprkum = new sprkum(this.spr_u2157__u244A_/* $VF was: spr⅗⑊ */(this.spr_u203C_));
      sprddm sprddmx;
      if (spreul.spr_u322B__u20E1__u233E_/* $VF was: spr㈫⃡⌾ */(this.spr_u2031_.spr_u2539__u2018_/* $VF was: spr┹‘ */()) || this.spr_u2031_.spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprdl.spr_u2519_)) {
         sprddmx = new sprddm(this.spr_u2031_, sprpen.spr_u2031_);
      } else if (spreul.spr_u3181__u2327_/* $VF was: sprㆁ⌧ */(this.spr_u201D_)) {
         sprddmx = new sprddm(this.spr_u2031_, new sprekm(sprqo.spr_uFEFF__u2014_));
      } else {
         sprddmx = new sprddm(this.spr_u2031_);
      }

      sprddm sprddmx__local26_14 = new sprddm(this.spr_u201D_, sprddmx);
      sprszm sprszm = this.spr_u2589__u244A_/* $VF was: spr▉⑊ */(sprddmx__local26_14, sprddmx__local26_14, sprnfg);
      byte[] abyte;
      return (abyte = this.spr_u232D__u246B_/* $VF was: spr⌭⑫ */(sprddmx__local26_14)) != null
         ? new sprbpm(new sprnlm(sprkum, new sprfvg(abyte), sprddmx__local26_14, sprszm))
         : new sprbpm(new sprnlm(sprkum, null, sprddmx__local26_14, sprszm));
   }

   public spriom spr_u2157__u244A_/* $VF was: spr⅗⑊ */(sprvhm sprvhm) {
      return new spriom(sprvhm.spr_u250F_/* $VF was: spr┏ */(), sprvhm.spr_u2153__u21A0_/* $VF was: spr⅓↠ */().spr_u00A7__u00AC_/* $VF was: spr§¬ */());
   }

   public abstract sprszm spr_u2589__u244A_/* $VF was: spr▉⑊ */(sprddm sprddm, sprddm sprddm2, sprnfg sprnfg) throws sprlyl;

   public abstract byte[] spr_u232D__u246B_/* $VF was: spr⌭⑫ */(sprddm sprddm) throws sprlyl;
}
