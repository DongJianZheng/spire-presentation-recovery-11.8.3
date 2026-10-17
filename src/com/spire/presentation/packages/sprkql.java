package com.spire.presentation.packages;

public class sprkql {
   private final sprmrl spr_u2031_;

   public sprkql(sprjj sprjj) {
      this.spr_u2031_ = new sprmrl(sprjj);
   }

   public sprbtl spr_u2022__u2500_/* $VF was: spr•─ */(String s, int i, sprtpl sprtpl) throws sprixl {
      if (i >= 0 && i <= 3) {
         sprnvl sprnvl = this.spr_u2031_.spr_u2500__u2476_/* $VF was: spr─⑶ */(s);
         byte[] abyte1 = new byte[3];
         boolean flag = true;
         byte[] abyte = abyte1;
         abyte[0] = (byte)i;
         abyte[1] = 0;
         abyte[2] = 0;
         return new sprbtl(sprnvl.spr_u2019__u2500_/* $VF was: spr’─ */(), abyte, sprtpl);
      } else {
         throw new sprixl(new StringBuilder().insert(0, sprdxn.spr_u2156__u201C_/* $VF was: spr⅖“ */("<N\"N&W'\u0000*E;T F C(T,\u0000<S(G,\u001ai")).append(i).toString());
      }
   }

   public sprbtl spr_u2546__u2476_/* $VF was: spr╆⑶ */(String s, sprtpl sprtpl) throws sprixl {
      return this.spr_u2022__u2500_/* $VF was: spr•─ */(s, 3, sprtpl);
   }
}
