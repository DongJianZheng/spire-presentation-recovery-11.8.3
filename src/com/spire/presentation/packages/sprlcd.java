package com.spire.presentation.packages;

import java.io.IOException;
import java.security.AlgorithmParametersSpi;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.DSAParameterSpec;
import java.security.spec.InvalidParameterSpecException;

public class sprlcd extends AlgorithmParametersSpi {
   public DSAParameterSpec spr_u2031_;

   @Override
   public String engineToString() {
      return spryrh.spr_u2156__u201C_/* $VF was: spr⅖“ */("4%1V \u0017\u0002\u0017\u001d\u0013\u0004\u0013\u0002\u0005");
   }

   @Override
   public AlgorithmParameterSpec engineGetParameterSpec(Class oclass) throws InvalidParameterSpecException {
      if (oclass == null) {
         throw new NullPointerException(sprabl.spr_u2156__u201C_/* $VF was: spr⅖“ */("J.L)F9E(\u000b(D|L9_\fJ.J1N(N.x,N?\u000b1^/_|E3_|I9\u000b2^0G"));
      } else {
         return this.spr_u2556__u2022_/* $VF was: spr╖• */(oclass);
      }
   }

   @Override
   public void engineInit(byte[] abyte) throws IOException {
      try {
         sprzde sprzde = com.spire.presentation.packages.sprzde.spr_u2531__u201C_/* $VF was: spr┱“ */(sprvva.spr_u25D1__u2019_/* $VF was: spr◑’ */(abyte));
         this.spr_u2031_ = new DSAParameterSpec(sprzde.spr_u2523__u2046_/* $VF was: spr┣⁆ */(), sprzde.spr_u322C__u20DD_/* $VF was: spr㈬⃝ */(), sprzde.spr_u2584__u2020_/* $VF was: spr▄† */());
      } catch (ClassCastException classcastexception) {
         throw new IOException(
            spryrh.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "8\u001f\u0002P\u0017P\u0000\u0011\u001a\u0019\u0012P2#7P&\u0011\u0004\u0011\u001b\u0015\u0002\u0015\u0004P\u0013\u001e\u0015\u001f\u0012\u0019\u0018\u0017X"
            )
         );
      } catch (ArrayIndexOutOfBoundsException arrayindexoutofboundsexception) {
         throw new IOException(sprabl.spr_u2156__u201C_/* $VF was: spr⅖“ */("e3_|J|]=G5O|o\u000fj|{=Y=F9_9Y|N2H3O5E;\u0005"));
      }
   }

   @Override
   public byte[] engineGetEncoded(String s) {
      return this.spr_u2520__u2031_/* $VF was: spr┠‱ */(s) ? this.engineGetEncoded() : null;
   }

   public boolean spr_u2520__u2031_/* $VF was: spr┠‱ */(String s) {
      return s == null || s.equals("ASN.1");
   }

   @Override
   public byte[] engineGetEncoded() {
      sprzde sprzde = new sprzde(this.spr_u2031_.getP(), this.spr_u2031_.getQ(), this.spr_u2031_.getG());

      try {
         return sprzde.spr_u2339__u201C_/* $VF was: spr⌹“ */("DER");
      } catch (IOException ioexception) {
         throw new RuntimeException(
            spryrh.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "5\u0004\u0002\u0019\u0002V\u0015\u0018\u0013\u0019\u0014\u001f\u001e\u0011P2#7 \u0017\u0002\u0017\u001d\u0013\u0004\u0013\u0002\u0005"
            )
         );
      }
   }

   @Override
   public void engineInit(AlgorithmParameterSpec algorithmparameterspec) throws InvalidParameterSpecException {
      if (!(algorithmparameterspec instanceof DSAParameterSpec)) {
         throw new InvalidParameterSpecException(
            sprabl.spr_u2156__u201C_/* $VF was: spr⅖“ */("o\u000fj\fJ.J1N(N.x,N?\u000b.N-^5Y9O|_3\u000b5E5_5J0B/N|J|o\u000fj|J0L3Y5_4F|[=Y=F9_9Y/\u000b3I6N?_")
         );
      }

      this.spr_u2031_ = (DSAParameterSpec)algorithmparameterspec;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = (2 ^ 5) << 4 ^ 2 << 2 ^ 1;
      int k1 = 5 << 4 ^ 3;
      int l1 = (2 ^ 5) << 4 ^ (3 ^ 5) << 1;
      int i2 = s.length();
      char[] achar1 = new char[i2];
      boolean flag = true;
      int j;
      int l = j = i2 - 1;
      char[] achar = achar1;
      int k = l1;
      j1 = l;
      int i = k1;

      while (j1 >= 0) {
         k1 = j;
         int i1 = s.charAt(j);
         j--;
         achar[k1] = (char)(i1 ^ i);
         if (j < 0) {
            break;
         }

         i1 = j--;
         achar[i1] = (char)(s.charAt(i1) ^ k);
         j1 = j;
      }

      return new String(achar);
   }

   public AlgorithmParameterSpec spr_u2556__u2022_/* $VF was: spr╖• */(Class oclass) throws InvalidParameterSpecException {
      if (oclass == DSAParameterSpec.class) {
         return this.spr_u2031_;
      } else {
         throw new InvalidParameterSpecException(
            spryrh.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\u0003\u001e\u001d\u001e\u0019\u0007\u0018P\u0006\u0011\u0004\u0011\u001b\u0015\u0002\u0015\u0004P\u0005\u0000\u0013\u0013V\u0000\u0017\u0003\u0005\u0015\u0012P\u0002\u001fV4%1V\u0000\u0017\u0002\u0017\u001d\u0013\u0004\u0013\u0002\u0005P\u0019\u0012\u001c\u0015\u0015\u0004X"
            )
         );
      }
   }

   @Override
   public void engineInit(byte[] abyte, String s) throws IOException {
      if (!this.spr_u2520__u2031_/* $VF was: spr┠‱ */(s) && !s.equalsIgnoreCase(sprabl.spr_u2156__u201C_/* $VF was: spr⅖“ */("sr\u001el\u0012"))) {
         throw new IOException(
            new StringBuilder()
               .insert(
                  0,
                  spryrh.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                     "#\u001e\u001d\u001e\u0019\u0007\u0018P\u0006\u0011\u0004\u0011\u001b\u0015\u0002\u0015\u0004P\u0010\u001f\u0004\u001d\u0017\u0004V"
                  )
               )
               .append(s)
               .toString()
         );
      }

      this.engineInit(abyte);
   }
}
