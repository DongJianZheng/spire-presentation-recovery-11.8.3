package com.spire.presentation.packages;

public class sprdvea implements sprwfa {
   private sprvjfa spr_u2026_;
   private sprpdja spr_u203C_;
   private final sprgpea spr_u201D_;
   private static final int spr_u2031_ = 32767;

   @Override
   public void spr_u2527__u2018_/* $VF was: spr┧‘ */(sprcrfa sprcrfa, byte[] abyte, sprkrfa sprkrfa, sprkrfa sprkrfa2) {
      this.spr_u2026_.spr_u215F__u00A9_/* $VF was: spr⅟© */(abyte, 0, abyte.length);
   }

   @Override
   public void spr_u2026__u2019_/* $VF was: spr…’ */(sprcrfa sprcrfa, byte[] abyte, sprkrfa sprkrfa, sprkrfa sprkrfa2, sprofea sprofea) {
      throw new sprrdia();
   }

   public sprdvea(sprgpea sprgpea, int i) {
      this.spr_u201D_ = sprgpea;
      this.spr_u203C_ = new sprpdja();
      this.spr_u2026_ = new sprvjfa(this.spr_u203C_, i, true, true);
   }

   public void spr_u222D__u00AE_/* $VF was: spr∭® */() {
      sprdvea sprdvea = this;
      this.spr_u2026_.dispose();
      this.spr_u203C_.spr_u2509__u2502_/* $VF was: spr┉│ */(0L, 0);
      byte[] abyte = sprgvfa.spr_u2588__u2019__uFEFF__u2014_/* $VF was: spr█’﻿— */(32767L);

      int i;
      while ((i = sprdvea.spr_u203C_.spr_u2586__u00AC_/* $VF was: spr▆¬ */(abyte, 0, abyte.length)) > 0) {
         byte[] abyte2 = new byte[i];
         boolean flag = true;
         byte[] abyte1 = abyte2;
         System.arraycopy(abyte, 0, abyte1, 0, i);
         sprjxea sprjxeax;
         sprjxea sprjxeax__local38_18 = sprjxeax = new sprjxea();
         sprdvea = this;
         sprjxeax__local38_18.spr_u233A__u00AE_/* $VF was: spr⌺® */(abyte1);
         sprjxeax__local38_18.spr_u222E__u00B6__uFEFF__u2014_/* $VF was: spr∮¶﻿— */(this.spr_u201D_);
      }

      this.spr_u203C_.dispose();
   }
}
