package com.spire.presentation.packages;


import com.spire.presentation.packages.sprfgja;
import com.spire.presentation.packages.sprjjo;
import com.spire.presentation.packages.sprliy;
import com.spire.presentation.packages.sprlzia;
import com.spire.presentation.packages.sprraia;
import com.spire.presentation.packages.sprszca;
import com.spire.presentation.packages.sprujo;
import com.spire.presentation.packages.sprvgy;
public final class sprpcy extends sprliy {
   private String spr_u2018_;
   private long spr_u2020_;
   private String spr_u2026_;
   private String spr_u203C_;
   private String spr_u201D_;
   private long spr_u2031_;

   public String spr_u257D__u2588_/* $VF was: spr╽█ */() {
      return this.spr_u201D_;
   }

   public long spr_u251F__u2589_/* $VF was: spr┟▉ */() {
      return (this.spr_u257D__u2588_/* $VF was: spr╽█ */().length() & 4294967295L) + 1L;
   }

   public long spr_u233A__u2589_/* $VF was: spr⌺▉ */() {
      return (this.spr_u2544__u2588_/* $VF was: spr╄█ */().length() & 4294967295L) + 1L;
   }

   @Override
   public sprlzia spr_u257B__u2588_/* $VF was: spr╻█ */() {
      return sprvgy.spr_u2026_;
   }

   @Override
   public void spr_u00A9__u251B_/* $VF was: spr©┛ */(sprfgja sprfgja) throws Exception {
      sprfgja.spr_u2121__u251A_/* $VF was: spr℡┚ */(this.spr_u251F__u2589_/* $VF was: spr┟▉ */());
      if ((this.spr_u251F__u2589_/* $VF was: spr┟▉ */() & 4294967295L) > 1L) {
         sprfgja.spr_u2551__u2444_/* $VF was: spr║⑄ */(sprszca.spr_u2592__u2534_/* $VF was: spr▒┴ */().spr_u2557__u2513_/* $VF was: spr╗┓ */(this.spr_u257D__u2588_/* $VF was: spr╽█ */()));
      }

      sprfgja.spr_u00AE__u2503_/* $VF was: spr®┃ */((byte)0);
      if (!sprraia.spr_u2551__u2540_/* $VF was: spr║╀ */(this.spr_u2590__u2588_/* $VF was: spr▐█ */())) {
         sprfgja.spr_u2551__u2444_/* $VF was: spr║⑄ */(sprszca.spr_u2542__u00A9_/* $VF was: spr╂© */().spr_u2557__u2513_/* $VF was: spr╗┓ */(this.spr_u2590__u2588_/* $VF was: spr▐█ */()));
      }

      sprfgja.spr_u2121__u251A_/* $VF was: spr℡┚ */(this.spr_u233A__u2589_/* $VF was: spr⌺▉ */());
      if ((this.spr_u233A__u2589_/* $VF was: spr⌺▉ */() & 4294967295L) > 1L) {
         sprfgja.spr_u2551__u2444_/* $VF was: spr║⑄ */(sprszca.spr_u2592__u2534_/* $VF was: spr▒┴ */().spr_u2557__u2513_/* $VF was: spr╗┓ */(this.spr_u2544__u2588_/* $VF was: spr╄█ */()));
      }

      sprfgja.spr_u00AE__u2503_/* $VF was: spr®┃ */((byte)0);
      if (!sprraia.spr_u2551__u2540_/* $VF was: spr║╀ */(this.spr_u250C__u2589_/* $VF was: spr┌▉ */())) {
         sprfgja.spr_u2551__u2444_/* $VF was: spr║⑄ */(sprszca.spr_u2542__u00A9_/* $VF was: spr╂© */().spr_u2557__u2513_/* $VF was: spr╗┓ */(this.spr_u250C__u2589_/* $VF was: spr┌▉ */()));
      }
   }

   public String spr_u250C__u2589_/* $VF was: spr┌▉ */() {
      return this.spr_u2026_;
   }

   public void spr_u253C__u2588_/* $VF was: spr┼█ */(String s) {
      this.spr_u2018_ = s;
   }

   @Override
   public long spr_u252F__u2013_/* $VF was: spr┯– */() {
      return 4
         + this.spr_u257D__u2588_/* $VF was: spr╽█ */().length()
         + 1
         + (this.spr_u2590__u2588_/* $VF was: spr▐█ */() == null ? 0 : this.spr_u2590__u2588_/* $VF was: spr▐█ */().length() * 2)
         + 4
         + this.spr_u2544__u2588_/* $VF was: spr╄█ */().length()
         + 1
         + (this.spr_u250C__u2589_/* $VF was: spr┌▉ */() == null ? 0 : this.spr_u250C__u2589_/* $VF was: spr┌▉ */().length() * 2);
   }

   @Override
   public String spr_u2022__u2506_/* $VF was: spr•┆ */() {
      String s = sprjjo.spr_u2156__u201C_/* $VF was: spr⅖“ */("]Q[\u001a\u0017\u001c");
      Object[] aobject = new Object[2];
      boolean flag = true;
      aobject[0] = this.spr_u257D__u2588_/* $VF was: spr╽█ */();
      aobject[1] = this.spr_u2544__u2588_/* $VF was: spr╄█ */();
      return sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s, aobject);
   }

   public String spr_u2544__u2588_/* $VF was: spr╄█ */() {
      return this.spr_u203C_;
   }

   public String spr_u2590__u2588_/* $VF was: spr▐█ */() {
      return this.spr_u2018_;
   }

   @Override
   public void spr_u322B__u20E1__u2515_/* $VF was: spr㈫⃡┕ */(sprujo sprujo) throws Exception {
      this.spr_u2031_ = sprujo.spr_u00AC__u2518_/* $VF was: spr¬┘ */();
      this.spr_u2154__u2588_/* $VF was: spr⅔█ */(this.spr_u2247__u2589_/* $VF was: spr≇▉ */(sprujo));
      if ((this.spr_u2031_ & 4294967295L) > this.spr_u257D__u2588_/* $VF was: spr╽█ */().length() + 1) {
         byte[] a = sprujo.spr_u2046__u2514_/* $VF was: spr⁆└ */(
            (int)(((this.spr_u2031_ & 4294967295L) - this.spr_u257D__u2588_/* $VF was: spr╽█ */().length()) / 2L & 4294967295L & 4294967295L)
         );
         this.spr_u253C__u2588_/* $VF was: spr┼█ */(sprszca.spr_u2542__u00A9_/* $VF was: spr╂© */().spr_u2532__u2518_/* $VF was: spr┲┘ */(a));
      }

      this.spr_u2020_ = sprujo.spr_u00AC__u2518_/* $VF was: spr¬┘ */();
      this.spr_u2121__u2588_/* $VF was: spr℡█ */(this.spr_u2247__u2589_/* $VF was: spr≇▉ */(sprujo));
      if ((this.spr_u2020_ & 4294967295L) > this.spr_u2544__u2588_/* $VF was: spr╄█ */().length() + 1) {
         byte[] abyte1 = sprujo.spr_u2046__u2514_/* $VF was: spr⁆└ */(
            (int)(((this.spr_u2020_ & 4294967295L) - this.spr_u2544__u2588_/* $VF was: spr╄█ */().length()) / 2L & 4294967295L & 4294967295L)
         );
         this.spr_u215A__u2588_/* $VF was: spr⅚█ */(sprszca.spr_u2542__u00A9_/* $VF was: spr╂© */().spr_u2532__u2518_/* $VF was: spr┲┘ */(abyte1));
      }
   }

   private /* synthetic */ String spr_u2247__u2589_(sprujo reader) throws Exception {
        StringBuilder a = new StringBuilder();
        int a2 = reader.spr_u2501__u00A9_() & 0xFF;
        do {
            a.append((char)(a2 & 0xFF));
            a2 = reader.spr_u2501__u00A9_();
        } while (a2 != 0);
        return a.toString();
    }

   private void spr_u2121__u2588_(java.lang.String arg0) {
      this.spr_u203C_ = arg0;
      return;
   }

   private void spr_u215A__u2588_(java.lang.String arg0) {
      this.spr_u2026_ = arg0;
      return;
   }

   private void spr_u2154__u2588_(java.lang.String arg0) {
      this.spr_u201D_ = arg0;
      return;
   }
}
