package com.spire.presentation.packages;

import java.util.Iterator;

@sprtea
public class sprdux extends sprvrx {
   private spraja spr_u2031_;

   public sprdux(spraja spraja) throws Exception {
      this.spr_u2031_ = spraja;
      this.spr_u2555__u2584_/* $VF was: spr╕▄ */();
   }

   public void spr_u233A__u00AE_/* $VF was: spr⌺® */(byte[] abyte) throws Exception {
      this.spr_u2031_.spr_u233A__u00AE_/* $VF was: spr⌺® */(abyte);
   }

   public byte[] spr_u2534__u00AE_/* $VF was: spr┴® */() {
      return this.spr_u2031_.spr_u2534__u00AE_/* $VF was: spr┴® */();
   }

   public void spr_u2555__u2584_/* $VF was: spr╕▄ */() throws Exception {
      this.clear();
      Iterator iterator = sprhdn.spr_u253A__u2503_/* $VF was: spr┺┃ */(new sprpdja(this.spr_u2031_.spr_u2534__u00AE_/* $VF was: spr┴® */())).iterator();

      while (iterator.hasNext()) {
         sprvzm a;
         if (!(a = (sprvzm)iterator.next()).spr_u25CD__u2505_/* $VF was: spr◍┅ */()) {
            this.add(a);
         }
      }
   }
}
