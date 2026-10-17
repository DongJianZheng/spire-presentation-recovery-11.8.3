package com.spire.presentation.packages;

public abstract class sprvgg extends sprnng {
   private spryye spr_u2031_;

   @Override
   public sprnfg spr_u2326__u2013_/* $VF was: spr⌦– */(sprddm sprddm, byte[] abyte) throws spryhg {
      sprwn sprwn;
      (sprwn = this.spr_u2502__u2326_/* $VF was: spr│⌦ */(this.spr_u250C_/* $VF was: spr┌ */().spr_u250F_/* $VF was: spr┏ */())).spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(false, this.spr_u2031_);

      try {
         byte[] abyte1 = sprwn.spr_u250A_/* $VF was: spr┊ */(abyte, 0, abyte.length);
         return sprddm.spr_u250F_/* $VF was: spr┏ */().spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprdl.spr_u252F_) ? new sprnfg(sprddm, abyte1) : new sprnfg(sprddm, abyte1);
      } catch (sprull sprull) {
         throw new spryhg(
            new StringBuilder()
               .insert(0, sprxrc.spr_u2156__u201C_/* $VF was: spr⅖“ */("JZ^VSQ\u001f@P\u0014MQ\\[IQM\u0014LQ\\FZ@\u001f_ZM\u0005\u0014"))
               .append(sprull.getMessage())
               .toString(),
            sprull
         );
      }
   }

   public sprvgg(sprddm sprddm, spryye spryye) {
      super(sprddm);
      this.spr_u2031_ = spryye;
   }

   public abstract sprwn spr_u2502__u2326_/* $VF was: spr│⌦ */(sprlem sprlem);
}
