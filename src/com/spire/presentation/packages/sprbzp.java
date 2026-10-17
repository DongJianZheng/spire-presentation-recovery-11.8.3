package com.spire.presentation.packages;

import java.io.IOException;
import java.util.BitSet;

public final class sprbzp extends sprhfq {
   public void spr_u222F__u2531_/* $VF was: spr∯┱ */(sprwzp sprwzp, BitSet bitset) throws IOException {
      sprwzp.spr_u2554__u2532_/* $VF was: spr╔┲ */();
      int i = 0;
      int j = bitset.length();

      for (int l = i; l < j; l = i) {
         int k = bitset.get(i) ? 1 : 0;
         i++;
         sprwzp.spr_u2521__u2532_/* $VF was: spr┡┲ */(k);
      }

      sprwzp.spr_u2444__u2531_/* $VF was: spr⑄┱ */();
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public BitSet spr_u2242__u2531_/* $VF was: spr≂┱ */(sprndq sprndq) throws IOException {
      BitSet bitset = new BitSet();
      sprndq.spr_u2554__u2532_/* $VF was: spr╔┲ */();
      int i = 0;

      sprijq sprijqx;
      for (sprijq sprijqx__local29_19 = sprijqx = sprndq.spr_u2579__u2506_/* $VF was: spr╹┆ */(); sprijqx__local29_19 != sprijq.spr_u2020_; sprijqx__local29_19 = sprijqx__local29_19 = sprndq.spr_u2579__u2506_/* $VF was: spr╹┆ */()) {
         boolean flag2;
         switch (sprsiq.spr_u2031_[sprijqx__local29_19.ordinal()]) {
            case 1:

               boolean flag1 = sprndq.spr_uFE3B__u2532_/* $VF was: spr︻┲ */() != 0;
               flag2 = flag1;
               break;
            case 2:
               flag2 = sprndq.spr_u215B__u2532_/* $VF was: spr⅛┲ */();
               break;
            case 3:
               String s = sprndq.spr_u222E__u2532_/* $VF was: spr∮┲ */();

               boolean flag;
               try {
                  flag = Integer.parseInt(s) != 0;
               } catch (NumberFormatException numberformatexception) {
                  throw new spricq(
                     new StringBuilder()
                        .insert(
                           0,
                           sprxbc.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                              "\u000b\u001f<\u0002<Wn(6\u001d+\u000e:\u0004 \ntM,\u0004:\u001e+\u0019n\u0003;\u0000,\b<M8\f\"\u0018+Mf\\bM~DbM\b\u0002;\u0003*Wn"
                           )
                        )
                        .append(s)
                        .toString()
                  );
               }

               flag2 = flag;
               break;
            default:
               throw new spricq(
                  new StringBuilder().insert(0, spriko.spr_u2156__u201C_/* $VF was: spr⅖“ */("`I_FENM\u0007KN]TLS\tQHK\\B\tSPWL\u001d\t")).append(sprijqx__local29_19).toString()
               );
         }

         if (flag2) {
            bitset.set(i);
         }

         i++;
      }

      sprndq.spr_u2444__u2531_/* $VF was: spr⑄┱ */();
      return bitset;
   }

   public void spr_u21C6__u2532_(com.spire.presentation.packages.sprwzp arg0, java.lang.Object arg1) throws java.io.IOException {
      java.util.BitSet recoveredValue0 = (java.util.BitSet)((java.lang.Object)(arg1));
      ((com.spire.presentation.packages.sprbzp)(this)).spr_u222F__u2531_((com.spire.presentation.packages.sprwzp)(arg0), (java.util.BitSet)(recoveredValue0));
      return;
   }

}
