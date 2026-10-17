package com.spire.presentation.packages;

import java.io.IOException;
import java.io.OutputStream;

public final class sprfuz {
   private final sprlsz spr_u2031_;

   public synchronized void spr_u06E9__u25A1_/* $VF was: spr۩□ */(sprabaa sprabaa, byte[] abyte, OutputStream outputstream) throws IOException {
      try {
         sprtuz sprtuz = new sprtuz(outputstream);
         sprfcaa a;
         sprfcaa sprfcaax = a = sprabaa.spr_u2031_;
         sprntz ax = spr_u2556__u25A0_/* $VF was: spr╖■ */(sprabaa.spr_u2031_);
         spr_u3020__u25A0_/* $VF was: spr〠■ */(sprfcaax, sprtuz);
         sprntz sprntzx;
         if (abyte.length == 0) {
            sprntzx = ax;
            spr_u2536__u25A1_/* $VF was: spr┶□ */(sprtuz, true);
         } else {
            int axx;
            int k = axx = 0;

            while (k < abyte.length) {
               int axxx;
               boolean axxxx = (axxx = Math.min(axx + this.spr_u2031_.spr_u00AE_, abyte.length)) == abyte.length;
               k = axxx;
               sprpuz.spr_u2543__u25A1_/* $VF was: spr╃□ */(this.spr_u2031_, sprabaa, abyte, axx, axxx, axxxx, sprtuz);
               axx = axxx;
            }

            sprntzx = ax;
         }

         sprntzx.spr_u2449_/* $VF was: spr⑉ */(abyte, 0, abyte.length);
         spr_u322E__u20DE__u25A0_/* $VF was: spr㈮⃞■ */(a, sprtuz, ax);
      } catch (sproaaa sproaaa) {
         throw new IOException(sproaaa);
      }
   }

   public static void spr_u2536__u25A1_/* $VF was: spr┶□ */(sprtuz sprtuz, boolean i) throws IOException {
      try {
         sprtuz.spr_u2544__u25A0_/* $VF was: spr╄■ */(i ? 1 : 0, 1);
         sprtuz.spr_u2544__u25A0_/* $VF was: spr╄■ */(1, 2);
         sprtuz.spr_u2544__u25A0_/* $VF was: spr╄■ */(0, 7);
      } catch (sproaaa sproaaa) {
         throw new IOException(sproaaa);
      }
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static void spr_u3020__u25A0_/* $VF was: spr〠■ */(sprfcaa sprfcaa, sprtuz sprtuz) throws IOException {
      try {
         switch (spriuz.spr_u2031_[sprfcaa.ordinal()]) {
            case 1:

               sprtuz.spr_u2544__u25A0_/* $VF was: spr╄■ */(35615, 16);
               sprtuz.spr_u2544__u25A0_/* $VF was: spr╄■ */(8, 16);
               sprtuz.spr_u2544__u25A0_/* $VF was: spr╄■ */(0, 16);
               sprtuz.spr_u2544__u25A0_/* $VF was: spr╄■ */(0, 16);
               sprtuz.spr_u2544__u25A0_/* $VF was: spr╄■ */(770, 16);
               return;
            case 2:
               sprtuz.spr_u2544__u25A0_/* $VF was: spr╄■ */(55928, 16);
               return;
            case 3:
               return;
            default:
               throw new IllegalArgumentException();
         }
      } catch (sproaaa sproaaa) {
         throw new IOException(sproaaa);
      }
   }

   public sprfuz(int i) {
      this.spr_u2031_ = new sprlsz(i);
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static sprntz spr_u2556__u25A0_/* $VF was: spr╖■ */(sprfcaa sprfcaa) {
      switch (spriuz.spr_u2031_[sprfcaa.ordinal()]) {
         case 1:
            return new sprfaaa();
         case 2:
            return new sprcyz();
         case 3:
            return new sprntz();
         default:
            throw new IllegalArgumentException();
      }
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static void spr_u322E__u20DE__u25A0_/* $VF was: spr㈮⃞■ */(sprfcaa sprfcaa, sprtuz sprtuz, sprntz sprntz) throws IOException {
      try {
         sprtuz.spr_u251A__u25A0_/* $VF was: spr┚■ */();
         int a = sprntz.spr_u00AC__u25A1_/* $VF was: spr¬□ */();
         int j = sprntz.spr_u2339_/* $VF was: spr⌹ */();
         sprtuz sprtuzx;
         switch (spriuz.spr_u2031_[sprfcaa.ordinal()]) {
            case 1:
               sprtuzx = sprtuz;


               sprtuz.spr_u2544__u25A0_/* $VF was: spr╄■ */(a & 65535, 16);
               sprtuz.spr_u2544__u25A0_/* $VF was: spr╄■ */(a >> 16 & 65535, 16);
               sprtuz.spr_u2544__u25A0_/* $VF was: spr╄■ */(j & 65535, 16);
               sprtuz.spr_u2544__u25A0_/* $VF was: spr╄■ */(j >> 16 & 65535, 16);
               break;
            case 2:
               sprtuzx = sprtuz;
               sprtuz.spr_u2544__u25A0_/* $VF was: spr╄■ */(a >> 24 & 0xFF, 8);
               sprtuz.spr_u2544__u25A0_/* $VF was: spr╄■ */(a >> 16 & 0xFF, 8);
               sprtuz.spr_u2544__u25A0_/* $VF was: spr╄■ */(a >> 8 & 0xFF, 8);
               sprtuz.spr_u2544__u25A0_/* $VF was: spr╄■ */(a & 0xFF, 8);
               break;
            case 3:
               sprtuzx = sprtuz;
               break;
            default:
               throw new IllegalArgumentException();
         }

         sprtuzx.spr_u222D__u00AE_/* $VF was: spr∭® */();
      } catch (sproaaa sproaaa) {
         throw new IOException(sproaaa);
      }
   }
}
