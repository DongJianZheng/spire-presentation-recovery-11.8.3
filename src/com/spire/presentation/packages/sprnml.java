package com.spire.presentation.packages;


import com.spire.presentation.packages.sprdiaa;
import com.spire.presentation.packages.sprgf;
import com.spire.presentation.packages.sprhel;
import com.spire.presentation.packages.sprhx;
import com.spire.presentation.packages.spridc;
import com.spire.presentation.packages.spriil;
import com.spire.presentation.packages.sprpxe;
import com.spire.presentation.packages.sprtcl;
import com.spire.presentation.packages.sprxq;
import com.spire.presentation.packages.sprybl;
import com.spire.presentation.packages.sprzxe;
public class sprnml extends sprtcl {
   private long spr_u203B_;
   private long spr_u00AE_;
   private long spr_u00A9_;
   private int spr_u00B6_;
   private long spr_u201C_;
   private long spr_u2018_;
   private long spr_u2020_;
   private long spr_u203C_;
   private long spr_u201D_;

   @Override
   public byte[] spr_u322D__u20DF__uFEFF__u2014_/* $VF was: spr㈭⃟﻿— */() {
      int i;
      byte[] abyte1 = new byte[(i = this.spr_u2502__u06E9_/* $VF was: spr│۩ */()) + 4 + 1];
      boolean flag = true;
      byte[] abyte = abyte1;
      this.spr_u2153__u06E9_/* $VF was: spr⅓۩ */(abyte1);
      sprpxe.spr_u2503__u2021_/* $VF was: spr┃‡ */(this.spr_u00B6_ * 8, abyte, i);
      abyte[abyte.length - 1] = (byte)((sprtcl)this).spr_u00A9_.ordinal();
      return abyte;
   }

   @Override
   public sprhx spr_u2030__uFEFF__u2014_/* $VF was: spr‰﻿— */() {
      return new sprnml(this);
   }

   @Override
   public String spr_u2589_/* $VF was: spr▉ */() {
      return new StringBuilder().insert(0, sprdiaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("  2EFYAG")).append(Integer.toString(this.spr_u00B6_ * 8)).toString();
   }

   public sprnml(sprnml sprnml) {
      super(sprnml);
      this.spr_u00B6_ = sprnml.spr_u00B6_;
      sprybl.spr_u322C__u20DD__u246B_/* $VF was: spr㈬⃝⑫ */(this.spr_u2013__u244A_/* $VF was: spr–⑊ */());
      this.spr_u224C__u00AC_/* $VF was: spr≌¬ */(sprnml);
   }

   @Override
   public com.spire.presentation.packages.sprxq spr_u2013__u244A_() {
      int recoveredValue0 = ((com.spire.presentation.packages.sprnml)(this)).spr_u2522__uFEFF__u2014_();
      int recoveredValue1 = (recoveredValue0 * 8);
      com.spire.presentation.packages.spriil recoveredValue2 = ((com.spire.presentation.packages.sprtcl)(this)).spr_u00A9_;
      com.spire.presentation.packages.sprxq recoveredValue3 = com.spire.presentation.packages.sprhel.spr_u2546__u2449_((com.spire.presentation.packages.sprgf)(this), (int)(recoveredValue1), (com.spire.presentation.packages.spriil)(recoveredValue2));
      return (com.spire.presentation.packages.sprxq)(recoveredValue3);
   }

   public sprnml(int i, spriil spriil) {
      if (i >= 512) {
         throw new IllegalArgumentException(spridc.spr_u2156__u201C_/* $VF was: spr⅖“ */("+C=f,D.^!\n*K'D&^iH,\nw\u0017i\u001fx\u0018"));
      }

      if (i % 8 != 0) {
         throw new IllegalArgumentException(
            sprdiaa.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\n\u001a\u001c?\r\u001d\u000f\u0007\u0000S\u0006\u0016\r\u0017\u001bS\u001c\u001cH\u0011\rS\tS\u0005\u0006\u0004\u0007\u0001\u0003\u0004\u0016H\u001c\u000eSP"
            )
         );
      }

      if (i == 384) {
         throw new IllegalArgumentException(spridc.spr_u2156__u201C_/* $VF was: spr⅖“ */("+C=f,D.^!\n*K'D&^iH,\nz\u0012}\n<Y,\n\u001ab\b\u0019q\u001eiC'Y=O(N"));
      }

      this.spr_u00B6_ = i / 8;
      sprybl.spr_u322C__u20DD__u246B_/* $VF was: spr㈬⃝⑫ */(this.spr_u2013__u244A_/* $VF was: spr–⑊ */());
      this.spr_u257F__u06E9_/* $VF was: spr╿۩ */(this.spr_u00B6_ * 8);
      this.spr_u2504_/* $VF was: spr┄ */();
   }

   @Override
   public int spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */() {
      return this.spr_u00B6_;
   }

   @Override
   public int spr_u257E_/* $VF was: spr╾ */(byte[] abyte, int i) {
      this.spr_u2547__uFE34_/* $VF was: spr╇︴ */();
      spr_u2476__u06E9_/* $VF was: spr⑶۩ */(this.spr_u2021_, abyte, i, this.spr_u00B6_);
      spr_u2476__u06E9_/* $VF was: spr⑶۩ */(this.spr_u2019_, abyte, i + 8, this.spr_u00B6_ - 8);
      spr_u2476__u06E9_/* $VF was: spr⑶۩ */(this.spr_u00A7_, abyte, i + 16, this.spr_u00B6_ - 16);
      spr_u2476__u06E9_/* $VF was: spr⑶۩ */(this.spr_u2026_, abyte, i + 24, this.spr_u00B6_ - 24);
      spr_u2476__u06E9_/* $VF was: spr⑶۩ */(this.spr_u2022_, abyte, i + 32, this.spr_u00B6_ - 32);
      spr_u2476__u06E9_/* $VF was: spr⑶۩ */(this.spr_u2122_, abyte, i + 40, this.spr_u00B6_ - 40);
      spr_u2476__u06E9_/* $VF was: spr⑶۩ */(this.spr_u2031_, abyte, i + 48, this.spr_u00B6_ - 48);
      spr_u2476__u06E9_/* $VF was: spr⑶۩ */(this.spr_u2046_, abyte, i + 56, this.spr_u00B6_ - 56);
      this.spr_u2504_/* $VF was: spr┄ */();
      return this.spr_u00B6_;
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      super.spr_u2504_/* $VF was: spr┄ */();
      this.spr_u2021_ = this.spr_u201D_;
      this.spr_u2019_ = this.spr_u203C_;
      this.spr_u00A7_ = this.spr_u00AE_;
      this.spr_u2026_ = this.spr_u203B_;
      this.spr_u2022_ = this.spr_u201C_;
      this.spr_u2122_ = this.spr_u00A9_;
      this.spr_u2031_ = this.spr_u2018_;
      this.spr_u2046_ = this.spr_u2020_;
   }

   public sprnml(byte[] abyte) {
      this(spr_uFEFF__u2014__u21A1_/* $VF was: spr﻿—↡ */(abyte), spriil.values()[abyte[abyte.length - 1]]);
      sprybl.spr_u322C__u20DD__u246B_/* $VF was: spr㈬⃝⑫ */(this.spr_u2013__u244A_/* $VF was: spr–⑊ */());
      this.spr_u258C__u06E9_/* $VF was: spr▌۩ */(abyte);
   }

   public sprnml(int i) {
      this(i, spriil.spr_u2020_);
   }

   @Override
   public void spr_u224C__u00AC_/* $VF was: spr≌¬ */(sprhx sprhx) {
      sprnml sprnml = (sprnml)sprhx;
      if (this.spr_u00B6_ != sprnml.spr_u00B6_) {
         throw new sprzxe(
            sprdiaa.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\f\u001a\u000f\u0016\u001b\u0007$\u0016\u0006\u0014\u001c\u001bH\u001a\u0006\u0012\u0018\u0003\u001a\u001c\u0018\u0001\u0001\u0012\u001c\u0016H\u001a\u0006S\u0007\u0007\u0000\u0016\u001a"
            )
         );
      }

      super.spr_u2533__u244A_/* $VF was: spr┳⑊ */(sprnml);
      this.spr_u201D_ = sprnml.spr_u201D_;
      this.spr_u203C_ = sprnml.spr_u203C_;
      this.spr_u00AE_ = sprnml.spr_u00AE_;
      this.spr_u203B_ = sprnml.spr_u203B_;
      this.spr_u201C_ = sprnml.spr_u201C_;
      this.spr_u00A9_ = sprnml.spr_u00A9_;
      this.spr_u2018_ = sprnml.spr_u2018_;
      this.spr_u2020_ = sprnml.spr_u2020_;
   }

   private static void spr_u2476__u06E9_(long arg0, byte[] arg1, int arg2, int arg3) {
      if (arg3 > 0) {
         spr_u25A9__u06E9_((int)(arg0 >>> 32), arg1, arg2, arg3);
         if (arg3 > 4) {
            spr_u25A9__u06E9_((int)(arg0 & 4294967295L), arg1, arg2 + 4, arg3 - 4);
         }
      }

   }

   private static /* synthetic */ void spr_u25A9__u06E9_(int arg0, byte[] arg1, int arg2, int arg3) {
        int n = Math.min(4, arg3);
        while (--n >= 0) {
            int n2 = 8 * (3 - n);
            arg1[arg2 + n] = (byte)(arg0 >>> n2);
        }
    }

   private static int spr_uFEFF__u2014__u21A1_(byte[] arg0) {
      int recoveredValue0 = arg0.length;
      int recoveredValue1 = (recoveredValue0 - 5);
      int recoveredValue2 = com.spire.presentation.packages.sprpxe.spr_u246B__u201D_((byte[])(arg0), (int)(recoveredValue1));
      return (int)(recoveredValue2);
   }

   private void spr_u257F__u06E9_(int arg0) {
      ((com.spire.presentation.packages.sprtcl)(this)).spr_u2021_ = -3482333909917012819L;
      ((com.spire.presentation.packages.sprtcl)(this)).spr_u2019_ = 2216346199247487646L;
      ((com.spire.presentation.packages.sprtcl)(this)).spr_u00A7_ = -7364697282686394994L;
      ((com.spire.presentation.packages.sprtcl)(this)).spr_u2026_ = 65953792586715988L;
      ((com.spire.presentation.packages.sprtcl)(this)).spr_u2022_ = -816286391624063116L;
      ((com.spire.presentation.packages.sprtcl)(this)).spr_u2122_ = 4512832404995164602L;
      ((com.spire.presentation.packages.sprtcl)(this)).spr_u2031_ = -5033199132376557362L;
      ((com.spire.presentation.packages.sprtcl)(this)).spr_u2046_ = -124578254951840548L;
      ((com.spire.presentation.packages.sprnml)(this)).spr_u244A_((byte)((byte)(83)));
      ((com.spire.presentation.packages.sprnml)(this)).spr_u244A_((byte)((byte)(72)));
      ((com.spire.presentation.packages.sprnml)(this)).spr_u244A_((byte)((byte)(65)));
      ((com.spire.presentation.packages.sprnml)(this)).spr_u244A_((byte)((byte)(45)));
      ((com.spire.presentation.packages.sprnml)(this)).spr_u244A_((byte)((byte)(53)));
      ((com.spire.presentation.packages.sprnml)(this)).spr_u244A_((byte)((byte)(49)));
      ((com.spire.presentation.packages.sprnml)(this)).spr_u244A_((byte)((byte)(50)));
      ((com.spire.presentation.packages.sprnml)(this)).spr_u244A_((byte)((byte)(47)));
      if (arg0 <= 100) {
         if (arg0 <= 10) {
            int recoveredValue0 = (arg0 + 48);
            byte recoveredValue1 = (byte)(recoveredValue0);
            ((com.spire.presentation.packages.sprnml)(this)).spr_u244A_((byte)(recoveredValue1));
            ((com.spire.presentation.packages.sprnml)(this)).spr_u2547__uFE34_();
            long recoveredValue2 = ((com.spire.presentation.packages.sprtcl)(this)).spr_u2021_;
            ((com.spire.presentation.packages.sprnml)(this)).spr_u201D_ = recoveredValue2;
            long recoveredValue3 = ((com.spire.presentation.packages.sprtcl)(this)).spr_u2019_;
            ((com.spire.presentation.packages.sprnml)(this)).spr_u203C_ = recoveredValue3;
            long recoveredValue4 = ((com.spire.presentation.packages.sprtcl)(this)).spr_u00A7_;
            ((com.spire.presentation.packages.sprnml)(this)).spr_u00AE_ = recoveredValue4;
            long recoveredValue5 = ((com.spire.presentation.packages.sprtcl)(this)).spr_u2026_;
            ((com.spire.presentation.packages.sprnml)(this)).spr_u203B_ = recoveredValue5;
            long recoveredValue6 = ((com.spire.presentation.packages.sprtcl)(this)).spr_u2022_;
            ((com.spire.presentation.packages.sprnml)(this)).spr_u201C_ = recoveredValue6;
            long recoveredValue7 = ((com.spire.presentation.packages.sprtcl)(this)).spr_u2122_;
            ((com.spire.presentation.packages.sprnml)(this)).spr_u00A9_ = recoveredValue7;
            long recoveredValue8 = ((com.spire.presentation.packages.sprtcl)(this)).spr_u2031_;
            ((com.spire.presentation.packages.sprnml)(this)).spr_u2018_ = recoveredValue8;
            long recoveredValue9 = ((com.spire.presentation.packages.sprtcl)(this)).spr_u2046_;
            ((com.spire.presentation.packages.sprnml)(this)).spr_u2020_ = recoveredValue9;
            return;
         } else {
            int recoveredValue10 = (arg0 / 10);
            int recoveredValue11 = (recoveredValue10 + 48);
            byte recoveredValue12 = (byte)(recoveredValue11);
            ((com.spire.presentation.packages.sprnml)(this)).spr_u244A_((byte)(recoveredValue12));
            int recoveredValue13 = (arg0 % 10);
            int recoveredValue14 = recoveredValue13;
            int recoveredValue15 = (recoveredValue13 + 48);
            byte recoveredValue16 = (byte)(recoveredValue15);
            ((com.spire.presentation.packages.sprnml)(this)).spr_u244A_((byte)(recoveredValue16));
            ((com.spire.presentation.packages.sprnml)(this)).spr_u2547__uFE34_();
            long recoveredValue17 = ((com.spire.presentation.packages.sprtcl)(this)).spr_u2021_;
            ((com.spire.presentation.packages.sprnml)(this)).spr_u201D_ = recoveredValue17;
            long recoveredValue18 = ((com.spire.presentation.packages.sprtcl)(this)).spr_u2019_;
            ((com.spire.presentation.packages.sprnml)(this)).spr_u203C_ = recoveredValue18;
            long recoveredValue19 = ((com.spire.presentation.packages.sprtcl)(this)).spr_u00A7_;
            ((com.spire.presentation.packages.sprnml)(this)).spr_u00AE_ = recoveredValue19;
            long recoveredValue20 = ((com.spire.presentation.packages.sprtcl)(this)).spr_u2026_;
            ((com.spire.presentation.packages.sprnml)(this)).spr_u203B_ = recoveredValue20;
            long recoveredValue21 = ((com.spire.presentation.packages.sprtcl)(this)).spr_u2022_;
            ((com.spire.presentation.packages.sprnml)(this)).spr_u201C_ = recoveredValue21;
            long recoveredValue22 = ((com.spire.presentation.packages.sprtcl)(this)).spr_u2122_;
            ((com.spire.presentation.packages.sprnml)(this)).spr_u00A9_ = recoveredValue22;
            long recoveredValue23 = ((com.spire.presentation.packages.sprtcl)(this)).spr_u2031_;
            ((com.spire.presentation.packages.sprnml)(this)).spr_u2018_ = recoveredValue23;
            long recoveredValue24 = ((com.spire.presentation.packages.sprtcl)(this)).spr_u2046_;
            ((com.spire.presentation.packages.sprnml)(this)).spr_u2020_ = recoveredValue24;
            return;
         }
      } else {
         int recoveredValue25 = (arg0 / 100);
         int recoveredValue26 = (recoveredValue25 + 48);
         byte recoveredValue27 = (byte)(recoveredValue26);
         ((com.spire.presentation.packages.sprnml)(this)).spr_u244A_((byte)(recoveredValue27));
         int recoveredValue28 = (arg0 % 100);
         int recoveredValue29 = recoveredValue28;
         int recoveredValue30 = (recoveredValue28 / 10);
         int recoveredValue31 = (recoveredValue30 + 48);
         byte recoveredValue32 = (byte)(recoveredValue31);
         ((com.spire.presentation.packages.sprnml)(this)).spr_u244A_((byte)(recoveredValue32));
         int recoveredValue33 = (recoveredValue29 % 10);
         int recoveredValue34 = recoveredValue33;
         int recoveredValue35 = (recoveredValue33 + 48);
         byte recoveredValue36 = (byte)(recoveredValue35);
         ((com.spire.presentation.packages.sprnml)(this)).spr_u244A_((byte)(recoveredValue36));
         ((com.spire.presentation.packages.sprnml)(this)).spr_u2547__uFE34_();
         long recoveredValue37 = ((com.spire.presentation.packages.sprtcl)(this)).spr_u2021_;
         ((com.spire.presentation.packages.sprnml)(this)).spr_u201D_ = recoveredValue37;
         long recoveredValue38 = ((com.spire.presentation.packages.sprtcl)(this)).spr_u2019_;
         ((com.spire.presentation.packages.sprnml)(this)).spr_u203C_ = recoveredValue38;
         long recoveredValue39 = ((com.spire.presentation.packages.sprtcl)(this)).spr_u00A7_;
         ((com.spire.presentation.packages.sprnml)(this)).spr_u00AE_ = recoveredValue39;
         long recoveredValue40 = ((com.spire.presentation.packages.sprtcl)(this)).spr_u2026_;
         ((com.spire.presentation.packages.sprnml)(this)).spr_u203B_ = recoveredValue40;
         long recoveredValue41 = ((com.spire.presentation.packages.sprtcl)(this)).spr_u2022_;
         ((com.spire.presentation.packages.sprnml)(this)).spr_u201C_ = recoveredValue41;
         long recoveredValue42 = ((com.spire.presentation.packages.sprtcl)(this)).spr_u2122_;
         ((com.spire.presentation.packages.sprnml)(this)).spr_u00A9_ = recoveredValue42;
         long recoveredValue43 = ((com.spire.presentation.packages.sprtcl)(this)).spr_u2031_;
         ((com.spire.presentation.packages.sprnml)(this)).spr_u2018_ = recoveredValue43;
         long recoveredValue44 = ((com.spire.presentation.packages.sprtcl)(this)).spr_u2046_;
         ((com.spire.presentation.packages.sprnml)(this)).spr_u2020_ = recoveredValue44;
         return;
      }
   }
}
