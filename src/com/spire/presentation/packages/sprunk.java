package com.spire.presentation.packages;

import java.io.IOException;

public class sprunk implements sprsp {
   private final spryhk spr_u2020_;
   private final sprnzk spr_u2026_;
   private final byte[] spr_u203C_;
   private final sprddm spr_u201D_;
   private final int spr_u2031_;

   @Override
   public sprge spr_u2534_/* $VF was: spr┴ */(int i) throws sprhjg {
      if (this.spr_u2031_ != i) {
         throw new sprhjg(
            new StringBuilder()
               .insert(0, sprkki.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0018!\u0000=\bs\u00196\u001d:\t:\n!O5\u0000!O2\u00034\u0000!\u0006'\u0007>Us"))
               .append(i)
               .toString()
         );
      }

      sprpl sprplx;
      sprpl sprplx__local24_13 = sprplx = sprifg.spr_u201D_.spr_u2013__u00AC_/* $VF was: spr–¬ */(this.spr_u201D_);
      byte[] abyte4 = new byte[sprplx__local24_13.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */()];
      boolean flag1 = true;
      byte[] abyte = abyte4;
      sprplx__local24_13.spr_u2449_/* $VF was: spr⑉ */(this.spr_u203C_, 0, this.spr_u203C_.length);
      sprplx__local24_13.spr_u257E_/* $VF was: spr╾ */(abyte, 0);
      byte[] abyte3;
      if (this.spr_u2020_.spr_u2022_/* $VF was: spr• */().spr_u00A7__u232E_/* $VF was: spr§⌮ */()) {
         abyte3 = new byte[sprplx__local24_13.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */()];
         boolean flag = true;
      } else {
         abyte3 = null;
      }

      byte[] abyte1 = abyte3;
      if (abyte1 != null) {
         byte[] abyte2 = sprrih.spr_u2242__u2339_/* $VF was: spr≂⌹ */(
            this.spr_u2020_.spr_u2509__u201D_/* $VF was: spr┉” */().spr_u222D__u232E_/* $VF was: spr∭⌮ */(), sprlrg.spr_u21C6_.spr_u2535__u2013_/* $VF was: spr┵– */()
         );
         sprplx__local24_13.spr_u2449_/* $VF was: spr⑉ */(abyte2, 0, abyte2.length);
         sprplx__local24_13.spr_u257E_/* $VF was: spr╾ */(abyte1, 0);
      }

      sprqhk sprqhk = new sprqhk(this, sprplx__local24_13);
      return new sprgjk(this, sprqhk, sprplx__local24_13, abyte1, abyte);
   }

   public sprunk(spryhk spryhk) throws IOException {
      this.spr_u2020_ = spryhk;
      this.spr_u203C_ = spryhk.spr_u2018_/* $VF was: spr‘ */();
      sprzeh sprzeh;
      if (!((sprzeh = spryhk.spr_u2509__u201D_/* $VF was: spr┉” */().spr_u222D__u232E_/* $VF was: spr∭⌮ */().spr_u2159__u232D_/* $VF was: spr⅙⌭ */()).spr_u2502__u232D_/* $VF was: spr│⌭ */() instanceof sprctg)
         )
       {
         throw new IllegalStateException(sprkki.spr_u2156__u201C_/* $VF was: spr⅖“ */("=\u0000'O#\u001a1\u0003:\fs\u00196\u001d:\t:\f2\u001b:\u0000=O8\n*"));
      }

      sprctg sprctg = com.spire.presentation.packages.sprctg.spr_u2531__u201C_/* $VF was: spr┱“ */(sprzeh.spr_u2502__u232D_/* $VF was: spr│⌭ */());
      this.spr_u2031_ = sprctg.spr_u2530__u232C_/* $VF was: spr┰⌬ */();
      sprunk sprunk;
      switch (sprctg.spr_u2530__u232C_/* $VF was: spr┰⌬ */()) {
         case 0:
            sprunk = this;


            this.spr_u201D_ = new sprddm(sprwr.spr_u233B_);
            break;
         case 1:
            sprunk = this;
            this.spr_u201D_ = new sprddm(sprwr.spr_u233B_);
            break;
         case 2:
            sprunk = this;
            this.spr_u201D_ = new sprddm(sprwr.spr_u00B6_);
            break;
         default:
            throw new IllegalStateException(spravr.spr_u2156__u201C_/* $VF was: spr⅖“ */("L(R(V1WfR#@fM?I#"));
      }

      this.spr_u2026_ = (sprnzk)new sprgck(sprctg).spr_u2447_/* $VF was: spr⑇ */();
   }

   @Override
   public spryhk spr_u2514_/* $VF was: spr└ */() {
      return this.spr_u2020_;
   }

   @Override
   public boolean spr_u251E_/* $VF was: spr┞ */() {
      return this.spr_u2020_ != null;
   }

   public static com.spire.presentation.packages.sprddm spr_u25A2__u2440_(com.spire.presentation.packages.sprunk arg0) {
      com.spire.presentation.packages.sprddm recoveredValue0 = arg0.spr_u201D_;
      return recoveredValue0;
   }

   public static com.spire.presentation.packages.sprnzk spr_u00A7__u2444_(com.spire.presentation.packages.sprunk arg0) {
      com.spire.presentation.packages.sprnzk recoveredValue0 = arg0.spr_u2026_;
      return recoveredValue0;
   }
}
