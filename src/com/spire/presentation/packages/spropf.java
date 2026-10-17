package com.spire.presentation.packages;

public final class spropf {
   private final sprgf spr_u201D_;
   private final int spr_u2031_;

   public byte[] spr_u2529__u222F_/* $VF was: spr┩∯ */(byte[] abyte, byte[] abyte1) {
      if (abyte.length != this.spr_u2031_) {
         throw new IllegalArgumentException(sprgyj.spr_u2156__u201C_/* $VF was: spr⅖“ */(")y1e9+5n'+2n0l*c"));
      } else if (abyte1.length != 2 * this.spr_u2031_) {
         throw new IllegalArgumentException(sprlbd.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u00016\u0019*\u0011d\u001f*V(\u0013*\u00110\u001e"));
      } else {
         return this.spr_u322C__u20DD__u222E_/* $VF was: spr㈬⃝∮ */(1, abyte, abyte1);
      }
   }

   public byte[] spr_u25A4__u222E_/* $VF was: spr▤∮ */(byte[] abyte, byte[] abyte1) {
      if (abyte.length != this.spr_u2031_) {
         throw new IllegalArgumentException(sprgyj.spr_u2156__u201C_/* $VF was: spr⅖“ */(")y1e9+5n'+2n0l*c"));
      } else if (abyte1.length != 32) {
         throw new IllegalArgumentException(sprlbd.spr_u2156__u201C_/* $VF was: spr⅖“ */("3\u0004+\u0018#V%\u0012 \u0004!\u00057V(\u0013*\u00110\u001e"));
      } else {
         return this.spr_u322C__u20DD__u222E_/* $VF was: spr㈬⃝∮ */(3, abyte, abyte1);
      }
   }

   public byte[] spr_u3180__u222E_/* $VF was: sprㆀ∮ */(byte[] abyte, byte[] abyte1) {
      if (abyte.length != 3 * this.spr_u2031_) {
         throw new IllegalArgumentException(sprgyj.spr_u2156__u201C_/* $VF was: spr⅖“ */(")y1e9+5n'+2n0l*c"));
      } else {
         return this.spr_u322C__u20DD__u222E_/* $VF was: spr㈬⃝∮ */(2, abyte, abyte1);
      }
   }

   public byte[] spr_u21C7__u2242_/* $VF was: spr⇇≂ */(byte[] abyte, byte[] abyte1) {
      if (abyte.length != this.spr_u2031_) {
         throw new IllegalArgumentException(sprlbd.spr_u2156__u201C_/* $VF was: spr⅖“ */("3\u0004+\u0018#V/\u0013=V(\u0013*\u00110\u001e"));
      } else if (abyte1.length != this.spr_u2031_) {
         throw new IllegalArgumentException(sprgyj.spr_u2156__u201C_/* $VF was: spr⅖“ */("|,d0l~b0+2n0l*c"));
      } else {
         return this.spr_u322C__u20DD__u222E_/* $VF was: spr㈬⃝∮ */(0, abyte, abyte1);
      }
   }

   public spropf(sprlem sprlem, int i) {
      if (sprlem == null) {
         throw new NullPointerException(sprlbd.spr_u2156__u201C_/* $VF was: spr⅖“ */(" \u001f#\u00137\u0002dKyV*\u0003(\u001a"));
      }

      this.spr_u201D_ = sprljf.spr_u2121__u222F_/* $VF was: spr℡∯ */(sprlem);
      this.spr_u2031_ = i;
   }

   private byte[] spr_u322C__u20DD__u222E_(int arg0, byte[] arg1, byte[] arg2) {
      byte[] var4 = sprvof.spr_u3028__u222E_((long)arg0, this.spr_u2031_);
      this.spr_u201D_.spr_u2449_(var4, 0, var4.length);
      this.spr_u201D_.spr_u2449_(arg1, 0, arg1.length);
      this.spr_u201D_.spr_u2449_(arg2, 0, arg2.length);
      byte[] var10001 = new byte[this.spr_u2031_];
      boolean var10003 = true;
      byte[] var5 = var10001;
      if (this.spr_u201D_ instanceof sprud) {
         ((sprud)this.spr_u201D_).spr_u2543__u2013_(var5, 0, this.spr_u2031_);
         return var5;
      } else {
         this.spr_u201D_.spr_u257E_(var5, 0);
         return var5;
      }
   }
}
