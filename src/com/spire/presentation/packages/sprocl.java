package com.spire.presentation.packages;

public class sprocl extends sprtcl {
   private static final int spr_static_spr_u2031_ = 64;

   @Override
   public sprhx spr_u2030__uFEFF__u2014_/* $VF was: spr‰﻿— */() {
      return new sprocl(this);
   }

   @Override
   public byte[] spr_u322D__u20DF__uFEFF__u2014_/* $VF was: spr㈭⃟﻿— */() {
      byte[] abyte1 = new byte[this.spr_u2502__u06E9_/* $VF was: spr│۩ */() + 1];
      boolean flag = true;
      byte[] abyte = abyte1;
      super.spr_u2153__u06E9_/* $VF was: spr⅓۩ */(abyte1);
      abyte[abyte.length - 1] = (byte)this.spr_u00A9_.ordinal();
      return abyte;
   }

   public sprocl(byte[] abyte) {
      super(spriil.values()[abyte[abyte.length - 1]]);
      this.spr_u258C__u06E9_/* $VF was: spr▌۩ */(abyte);
      sprybl.spr_u322C__u20DD__u246B_/* $VF was: spr㈬⃝⑫ */(this.spr_u2013__u244A_/* $VF was: spr–⑊ */());
   }

   @Override
   public int spr_u257E_/* $VF was: spr╾ */(byte[] abyte, int i) {
      this.spr_u2547__uFE34_/* $VF was: spr╇︴ */();
      sprpxe.spr_u232B__u201D_/* $VF was: spr⌫” */(this.spr_u2021_, abyte, i);
      sprpxe.spr_u232B__u201D_/* $VF was: spr⌫” */(this.spr_u2019_, abyte, i + 8);
      sprpxe.spr_u232B__u201D_/* $VF was: spr⌫” */(this.spr_u00A7_, abyte, i + 16);
      sprpxe.spr_u232B__u201D_/* $VF was: spr⌫” */(this.spr_u2026_, abyte, i + 24);
      sprpxe.spr_u232B__u201D_/* $VF was: spr⌫” */(this.spr_u2022_, abyte, i + 32);
      sprpxe.spr_u232B__u201D_/* $VF was: spr⌫” */(this.spr_u2122_, abyte, i + 40);
      sprpxe.spr_u232B__u201D_/* $VF was: spr⌫” */(this.spr_u2031_, abyte, i + 48);
      sprpxe.spr_u232B__u201D_/* $VF was: spr⌫” */(this.spr_u2046_, abyte, i + 56);
      this.spr_u2504_/* $VF was: spr┄ */();
      return 64;
   }

   @Override
   public void spr_u224C__u00AC_/* $VF was: spr≌¬ */(sprhx sprhx) {
      sprocl sprocl = (sprocl)sprhx;
      this.spr_u2533__u244A_/* $VF was: spr┳⑊ */(sprocl);
   }

   public sprocl(spriil spriil) {
      super(spriil);
      sprybl.spr_u322C__u20DD__u246B_/* $VF was: spr㈬⃝⑫ */(this.spr_u2013__u244A_/* $VF was: spr–⑊ */());
      this.spr_u2504_/* $VF was: spr┄ */();
   }

   @Override
   public String spr_u2589_/* $VF was: spr▉ */() {
      return "SHA-512";
   }

   @Override
   public int spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */() {
      return 64;
   }

   @Override
   public sprxq spr_u2013__u244A_/* $VF was: spr–⑊ */() {
      return sprhel.spr_u2546__u2449_/* $VF was: spr╆⑉ */(this, 256, this.spr_u00A9_);
   }

   public sprocl(sprocl sprocl) {
      super(sprocl);
      sprybl.spr_u322C__u20DD__u246B_/* $VF was: spr㈬⃝⑫ */(this.spr_u2013__u244A_/* $VF was: spr–⑊ */());
   }

   public sprocl() {
      this(spriil.spr_u2020_);
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      super.spr_u2504_/* $VF was: spr┄ */();
      this.spr_u2021_ = 7640891576956012808L;
      this.spr_u2019_ = -4942790177534073029L;
      this.spr_u00A7_ = 4354685564936845355L;
      this.spr_u2026_ = -6534734903238641935L;
      this.spr_u2022_ = 5840696475078001361L;
      this.spr_u2122_ = -7276294671716946913L;
      this.spr_u2031_ = 2270897969802886507L;
      this.spr_u2046_ = 6620516959819538809L;
   }
}
