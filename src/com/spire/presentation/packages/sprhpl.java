package com.spire.presentation.packages;

import java.io.IOException;
import java.io.OutputStream;

public class sprhpl {
   public static final String spr_u201D_ = sprgz.spr_u00B6_.spr_u2539__u2018_/* $VF was: spr┹‘ */();
   private int spr_u2031_;

   public void spr_u253B__u21A1_/* $VF was: spr┻↡ */(int i) {
      this.spr_u2031_ = i;
   }

   public OutputStream spr_u2021__u246B_/* $VF was: spr‡⑫ */(OutputStream outputstream, sprzt sprzt) throws IOException {
      return this.spr_u2584__u244A_/* $VF was: spr▄⑊ */(sprgz.spr_u201D_, outputstream, sprzt);
   }

   public OutputStream spr_u2584__u244A_/* $VF was: spr▄⑊ */(sprlem sprlem, OutputStream outputstream, sprzt sprzt) throws IOException {
      sprien sprienxxx;
      (sprienxxx = new sprien(outputstream)).spr_u258D__u2502_/* $VF was: spr▍│ */(sprgz.spr_u2018_);
      sprien sprienx = new sprien(sprienxxx.spr_u2578__u21C6_/* $VF was: spr╸⇆ */(), 0, true);
      sprienx.spr_u258D__u2502_/* $VF was: spr▍│ */(new sprktm(0L));
      sprienx.spr_u2013__u2502_/* $VF was: spr–│ */(sprzt.spr_u250C_/* $VF was: spr┌ */());
      sprien sprienxx;
      sprien sprienxxx__local25_14 = sprienxx = new sprien(sprienx.spr_u2578__u21C6_/* $VF was: spr╸⇆ */());
      sprienxxx__local25_14.spr_u258D__u2502_/* $VF was: spr▍│ */(sprlem);
      OutputStream outputstream1 = spreul.spr_u251F__u21A0_/* $VF was: spr┟↠ */(sprienxxx__local25_14.spr_u2578__u21C6_/* $VF was: spr╸⇆ */(), 0, true, this.spr_u2031_);
      return new sprrxl(sprzt.spr_u2440_/* $VF was: spr⑀ */(outputstream1), sprienxxx__local25_14, sprienx, sprienxx);
   }
}
