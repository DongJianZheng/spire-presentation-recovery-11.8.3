package com.spire.presentation.packages;

public class sprmdl extends sprtcl {
   private static final int spr_static_spr_u2031_ = 48;

   @Override
   public String spr_u2589_/* $VF was: spr▉ */() {
      return "SHA-384";
   }

   public sprmdl(byte[] abyte) {
      super(spriil.values()[abyte[abyte.length - 1]]);
      this.spr_u258C__u06E9_/* $VF was: spr▌۩ */(abyte);
      sprybl.spr_u322C__u20DD__u246B_/* $VF was: spr㈬⃝⑫ */(this.spr_u2013__u244A_/* $VF was: spr–⑊ */());
   }

   public sprmdl(sprmdl sprmdl) {
      super(sprmdl);
      sprybl.spr_u322C__u20DD__u246B_/* $VF was: spr㈬⃝⑫ */(this.spr_u2013__u244A_/* $VF was: spr–⑊ */());
   }

   @Override
   public sprhx spr_u2030__uFEFF__u2014_/* $VF was: spr‰﻿— */() {
      return new sprmdl(this);
   }

   @Override
   public void spr_u224C__u00AC_/* $VF was: spr≌¬ */(sprhx sprhx) {
      sprmdl sprmdl = (sprmdl)sprhx;
      super.spr_u2533__u244A_/* $VF was: spr┳⑊ */(sprmdl);
   }

   public sprmdl(spriil spriil) {
      super(spriil);
      sprybl.spr_u322C__u20DD__u246B_/* $VF was: spr㈬⃝⑫ */(this.spr_u2013__u244A_/* $VF was: spr–⑊ */());
      this.spr_u2504_/* $VF was: spr┄ */();
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      super.spr_u2504_/* $VF was: spr┄ */();
      this.spr_u2021_ = -3766243637369397544L;
      this.spr_u2019_ = 7105036623409894663L;
      this.spr_u00A7_ = -7973340178411365097L;
      this.spr_u2026_ = 1526699215303891257L;
      this.spr_u2022_ = 7436329637833083697L;
      this.spr_u2122_ = -8163818279084223215L;
      this.spr_u2031_ = -2662702644619276377L;
      this.spr_u2046_ = 5167115440072839076L;
   }

   @Override
   public sprxq spr_u2013__u244A_/* $VF was: spr–⑊ */() {
      return sprhel.spr_u2546__u2449_/* $VF was: spr╆⑉ */(this, 256, this.spr_u00A9_);
   }

   public sprmdl() {
      this(spriil.spr_u2020_);
   }

   @Override
   public int spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */() {
      return 48;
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

   @Override
   public int spr_u257E_/* $VF was: spr╾ */(byte[] abyte, int i) {
      this.spr_u2547__uFE34_/* $VF was: spr╇︴ */();
      sprpxe.spr_u232B__u201D_/* $VF was: spr⌫” */(this.spr_u2021_, abyte, i);
      sprpxe.spr_u232B__u201D_/* $VF was: spr⌫” */(this.spr_u2019_, abyte, i + 8);
      sprpxe.spr_u232B__u201D_/* $VF was: spr⌫” */(this.spr_u00A7_, abyte, i + 16);
      sprpxe.spr_u232B__u201D_/* $VF was: spr⌫” */(this.spr_u2026_, abyte, i + 24);
      sprpxe.spr_u232B__u201D_/* $VF was: spr⌫” */(this.spr_u2022_, abyte, i + 32);
      sprpxe.spr_u232B__u201D_/* $VF was: spr⌫” */(this.spr_u2122_, abyte, i + 40);
      this.spr_u2504_/* $VF was: spr┄ */();
      return 48;
   }
}
