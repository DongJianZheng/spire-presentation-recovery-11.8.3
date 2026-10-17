package com.spire.presentation.packages;

public class sprfim extends sprqqe {
   private final sproug spr_u203C_;
   private sprgxh spr_u201D_;
   private spreuh spr_u2031_;

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      return this.spr_u203C_;
   }

   public sprfim(sprgxh sprgxh, byte[] abyte) {
      this.spr_u201D_ = sprgxh;
      this.spr_u203C_ = new sprfvg(sproze.spr_u2592__u201D_/* $VF was: spr▒” */(abyte));
   }

   public sprfim(sprgxh sprgxh, sproug sproug) {
      this(sprgxh, sproug.spr_u222D__u21C6_/* $VF was: spr∭⇆ */());
   }

   public synchronized spreuh spr_u25A8__u21A0_/* $VF was: spr▨↠ */() {
      if (this.spr_u2031_ == null) {
         this.spr_u2031_ = this.spr_u201D_.spr_u322B__u20E1__u203C_/* $VF was: spr㈫⃡‼ */(this.spr_u203C_.spr_u222D__u21C6_/* $VF was: spr∭⇆ */()).spr_u253D__u203C_/* $VF was: spr┽‼ */();
      }

      return this.spr_u2031_;
   }

   public boolean spr_u25A4__u2500_/* $VF was: spr▤─ */() {
      byte[] abyte;
      return (abyte = this.spr_u203C_.spr_u222D__u21C6_/* $VF was: spr∭⇆ */()) != null && abyte.length > 0 && (abyte[0] == 2 || abyte[0] == 3);
   }

   public byte[] spr_u3181__u2013_/* $VF was: sprㆁ– */() {
      return sproze.spr_u2592__u201D_/* $VF was: spr▒” */(this.spr_u203C_.spr_u222D__u21C6_/* $VF was: spr∭⇆ */());
   }

   public sprfim(spreuh spreuh, boolean i) {
      this.spr_u2031_ = spreuh.spr_u253D__u203C_/* $VF was: spr┽‼ */();
      this.spr_u203C_ = new sprfvg(spreuh.spr_u2593__u203B_/* $VF was: spr▓※ */((boolean)i));
   }
}
