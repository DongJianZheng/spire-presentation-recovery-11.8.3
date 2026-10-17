package com.spire.presentation.packages;

import java.io.IOException;
import java.io.OutputStream;

public class sprmxd {
   public static final String spr_u201D_ = "1.2.840.113549.1.9.16.3.8";
   private int spr_u2031_;

   public OutputStream spr_u2523__u21A1_/* $VF was: spr┣↡ */(sprtzd sprtzd, OutputStream outputstream, sprmk sprmk) throws IOException {
      sprhoe sprhoexxx;
      (sprhoexxx = new sprhoe(outputstream)).spr_u2585__u21C6_/* $VF was: spr▅⇆ */(sprgl.spr_u00B6_);
      sprhoe sprhoex = new sprhoe(sprhoexxx.spr_u2578__u21C6_/* $VF was: spr╸⇆ */(), 0, true);
      sprhoex.spr_u2585__u21C6_/* $VF was: spr▅⇆ */(new sprooe(0L));
      sprhoex.spr_u2585__u21C6_/* $VF was: spr▅⇆ */(sprmk.spr_u250C_/* $VF was: spr┌ */());
      sprhoe sprhoexx;
      sprhoe sprhoexxx__local17_14 = sprhoexx = new sprhoe(sprhoex.spr_u2578__u21C6_/* $VF was: spr╸⇆ */());
      sprhoexxx__local17_14.spr_u2585__u21C6_/* $VF was: spr▅⇆ */(sprtzd);
      OutputStream outputstream1 = sprerd.spr_u251F__u21A0_/* $VF was: spr┟↠ */(sprhoexxx__local17_14.spr_u2578__u21C6_/* $VF was: spr╸⇆ */(), 0, true, this.spr_u2031_);
      return new sprhpd(this, sprmk.spr_u2440_/* $VF was: spr⑀ */(outputstream1), sprhoexxx__local17_14, sprhoex, sprhoexx);
   }

   public OutputStream spr_u233A__u21A0_/* $VF was: spr⌺↠ */(OutputStream outputstream, sprmk sprmk) throws IOException {
      return this.spr_u2523__u21A1_/* $VF was: spr┣↡ */(sprgl.spr_u2019_, outputstream, sprmk);
   }

   public void spr_u253B__u21A1_/* $VF was: spr┻↡ */(int i) {
      this.spr_u2031_ = i;
   }
}
