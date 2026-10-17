package com.spire.presentation.packages;

import java.awt.image.BufferedImage;

public class sprtky extends sprzsy {
   private byte[] spr_u2020_;
   private BufferedImage spr_u2026_;
   private static final String spr_u203C_ = "Spire.Presentation.PptBinaryFile.resources.";
   public static final int spr_u201D_ = 61468;
   public sprlzia spr_u2031_;

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public byte[] spr_u2013__u2508_/* $VF was: spr–┈ */() throws Exception {
      if (this.spr_u2020_ == null) {
         spreen spreen = sprllia.spr_u2532__u2242__uFEFF__u2014_/* $VF was: spr┲≂﻿— */()
            .spr_u232C__u2243__uFEFF__u2014_/* $VF was: spr⌬≃﻿— */(
               spravz.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "\r\u00057\u0007;[\u000e\u0007;\u0006;\u001b*\u0014*\u001c1\u001bp%.\u0001\u001c\u001c0\u0014,\f\u0018\u001c2\u0010p\u0007;\u00061\u0000,\u0016;\u0006p;1\u0001\r\u0000.\u00051\u0007*\u0010:[;\u00188"
               )
            );
         sprpdja sprpdja = new sprpdja();
         boolean flag = false /* VF: Semaphore variable */;

         try {
            flag = true;
            byte[] abyte1 = new byte[4096];
            boolean flag1 = true;
            byte[] a = abyte1;
            spreen spreenx = spreen;

            int ax;
            while ((ax = spreenx.spr_u2586__u00AC_/* $VF was: spr▆¬ */(a, 0, a.length)) > 0) {
               spreenx = spreen;
               sprpdja.spr_u215F__u00A9_/* $VF was: spr⅟© */(a, 0, ax);
            }

            this.spr_u2020_ = sprpdja.spr_u2584__u222B_/* $VF was: spr▄∫ */();
            flag = false;
         } finally {
            if (flag) {
               if (sprpdja != null) {
                  sprpdja.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
               }
            }
         }

         if (sprpdja != null) {
            sprpdja.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
            return this.spr_u2020_;
         }
      }

      return this.spr_u2020_;
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public BufferedImage spr_u322E__u20DE__u258A_/* $VF was: spr㈮⃞▊ */(sprphja sprphja) throws Exception {
      if (this.spr_u2026_ == null) {
         sprpdja sprpdja = new sprpdja(this.spr_u2013__u2508_/* $VF was: spr–┈ */());
         boolean flag = false /* VF: Semaphore variable */;

         try {
            flag = true;
            this.spr_u2026_ = sprgmja.spr_u21C7__u201C_/* $VF was: spr⇇“ */(sprpdja).spr_u2593__u233A__uFEFF__u2014_/* $VF was: spr▓⌺﻿— */();
            flag = false;
         } finally {
            if (flag) {
               if (sprpdja != null) {
                  sprpdja.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
               }
            }
         }

         if (sprpdja != null) {
            sprpdja.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
            return this.spr_u2026_;
         }
      }

      return this.spr_u2026_;
   }

   public sprtky() {
      super(61468, (byte)0);
   }

   @Override
   public void spr_u257A__u258A_/* $VF was: spr╺▊ */(spreen spreen) throws Exception {
      spreen.spr_u215F__u00A9_/* $VF was: spr⅟© */(this.spr_u215C__u2589_/* $VF was: spr⅜▉ */(), 0, this.spr_u215C__u2589_/* $VF was: spr⅜▉ */().length);
   }

   @Override
   public int spr_u222B__u2518_/* $VF was: spr∫┘ */() {
      int i = 16 + this.spr_u215C__u2589_/* $VF was: spr⅜▉ */().length;
      if ((this.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u232C__u2527_/* $VF was: spr⌬┧ */() & 1) > 0) {
         i += 16;
      }

      return i;
   }

   @Override
   public void spr_u232C__u2585_/* $VF was: spr⌬▅ */(sprfgja sprfgja) throws Exception {
      sprfgja.spr_u2551__u2444_/* $VF was: spr║⑄ */(this.spr_u2103__u2589_/* $VF was: spr℃▉ */().spr_u21C7_/* $VF was: spr⇇ */());
      if ((this.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u232C__u2527_/* $VF was: spr⌬┧ */() & 1) > 0) {
         sprfgja.spr_u2551__u2444_/* $VF was: spr║⑄ */(this.spr_u2031_.spr_u21C7_/* $VF was: spr⇇ */());
      }

      sprfgja.spr_u2551__u2444_/* $VF was: spr║⑄ */(this.spr_u215C__u2589_/* $VF was: spr⅜▉ */());
   }

   public sprtky(sprtky sprtky) {
      super(61468, (byte)0);
      this.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u2585__u06E9_/* $VF was: spr▅۩ */(sprtky.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u2583_/* $VF was: spr▃ */());
      this.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u244A__u2544_/* $VF was: spr⑊╄ */(sprtky.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u232C__u2527_/* $VF was: spr⌬┧ */());
      byte[] abyte1 = new byte[sprtky.spr_u215C__u2589_/* $VF was: spr⅜▉ */().length];
      boolean flag = true;
      byte[] abyte = abyte1;
      System.arraycopy(sprtky.spr_u215C__u2589_/* $VF was: spr⅜▉ */(), 0, abyte, 0, abyte.length);
      this.spr_u00A9__u258A_/* $VF was: spr©▊ */(abyte);
      this.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u215B__u2505_/* $VF was: spr⅛┅ */(this.spr_u2103__u2589_/* $VF was: spr℃▉ */().spr_u21C7_/* $VF was: spr⇇ */().length + abyte.length);
      this.spr_u232B__u258A_/* $VF was: spr⌫▊ */(new sprlzia(sprtky.spr_u2103__u2589_/* $VF was: spr℃▉ */().spr_u21C7_/* $VF was: spr⇇ */()));
      if ((this.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u232C__u2527_/* $VF was: spr⌬┧ */() & 1) > 0) {
         this.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u215B__u2505_/* $VF was: spr⅛┅ */(this.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u2031__u2013_/* $VF was: spr‱– */() + 16);
         this.spr_u2031_ = new sprlzia(sprtky.spr_u2031_.spr_u21C7_/* $VF was: spr⇇ */());
      }
   }

   @Override
   public void spr_u2590__u2584_/* $VF was: spr▐▄ */(sprujo sprujo) throws Exception {
      this.spr_u232B__u258A_/* $VF was: spr⌫▊ */(spr_u2026__u258A_/* $VF was: spr…▊ */(sprujo));
      int a = this.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u2031__u2013_/* $VF was: spr‱– */() - 16;
      if ((this.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u232C__u2527_/* $VF was: spr⌬┧ */() & 1) > 0) {
         a -= 16;
         this.spr_u2031_ = spr_u2026__u258A_/* $VF was: spr…▊ */(sprujo);
      }

      this.spr_u00A9__u258A_/* $VF was: spr©▊ */(sprujo.spr_u2046__u2514_/* $VF was: spr⁆└ */(a));
   }
}
